import bcrypt from "bcryptjs";
import jwt from "jsonwebtoken";
import { z } from "zod";
import { env } from "../config/env.js";
import { User } from "../models/User.js";

const registerSchema = z.object({
  fullName: z.string().min(2),
  email: z.string().email(),
  phone: z.string().min(7).optional(),
  password: z.string().min(8)
});

const loginSchema = z.object({
  email: z.string().email(),
  password: z.string().min(8)
});

function createToken(user) {
  return jwt.sign({ role: user.role }, env.JWT_SECRET, {
    subject: user.id,
    expiresIn: "7d"
  });
}

export async function registerCustomer(request, response) {
  const payload = registerSchema.parse(request.body);
  const existingUser = await User.findOne({ email: payload.email.toLowerCase() });

  if (existingUser) {
    return response.status(409).json({ message: "An account already exists for this email" });
  }

  const passwordHash = await bcrypt.hash(payload.password, 10);
  const user = await User.create({
    fullName: payload.fullName,
    email: payload.email,
    phone: payload.phone,
    passwordHash,
    role: "customer"
  });

  return response.status(201).json({
    token: createToken(user),
    user: {
      id: user.id,
      fullName: user.fullName,
      email: user.email,
      role: user.role
    }
  });
}

export async function login(request, response) {
  const payload = loginSchema.parse(request.body);
  const user = await User.findOne({ email: payload.email.toLowerCase() });

  if (!user) {
    return response.status(401).json({ message: "Invalid email or password" });
  }

  const passwordMatches = await bcrypt.compare(payload.password, user.passwordHash);

  if (!passwordMatches) {
    return response.status(401).json({ message: "Invalid email or password" });
  }

  return response.json({
    token: createToken(user),
    user: {
      id: user.id,
      fullName: user.fullName,
      email: user.email,
      role: user.role
    }
  });
}

export async function me(request, response) {
  return response.json({
    id: request.user.id,
    fullName: request.user.fullName,
    email: request.user.email,
    role: request.user.role,
    phone: request.user.phone
  });
}
