import bcrypt from "bcryptjs";
import { z } from "zod";
import { User } from "../models/User.js";

const adminSchema = z.object({
  fullName: z.string().min(2),
  email: z.string().email(),
  phone: z.string().min(7),
  password: z.string().min(8)
});

export async function listAdmins(request, response) {
  const admins = await User.find({ role: "admin" }).select("fullName email phone isActive createdAt");
  return response.json(admins);
}

export async function createAdmin(request, response) {
  const payload = adminSchema.parse(request.body);
  const existingAdmin = await User.findOne({ email: payload.email.toLowerCase() });

  if (existingAdmin) {
    return response.status(409).json({ message: "An account already exists for this email" });
  }

  const passwordHash = await bcrypt.hash(payload.password, 10);
  const admin = await User.create({
    fullName: payload.fullName,
    email: payload.email,
    phone: payload.phone,
    passwordHash,
    role: "admin"
  });

  return response.status(201).json(admin);
}

export async function deleteAdmin(request, response) {
  const admin = await User.findOneAndDelete({
    _id: request.params.adminId,
    role: "admin"
  });

  if (!admin) {
    return response.status(404).json({ message: "Admin account not found" });
  }

  return response.json({ message: "Admin account deleted" });
}
