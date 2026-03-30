import cors from "cors";
import express from "express";
import morgan from "morgan";
import { ZodError } from "zod";
import { authRouter } from "./routes/authRoutes.js";
import { orderRouter } from "./routes/orderRoutes.js";
import { adminRouter } from "./routes/adminRoutes.js";
import { dashboardRouter } from "./routes/dashboardRoutes.js";
import { ratingRouter } from "./routes/ratingRoutes.js";

export const app = express();

app.use(cors());
app.use(express.json());
app.use(morgan("dev"));

app.get("/health", (request, response) => {
  response.json({ status: "ok", service: "diplomats-laundry-api" });
});

app.use("/api/auth", authRouter);
app.use("/api/orders", orderRouter);
app.use("/api/admins", adminRouter);
app.use("/api/dashboard", dashboardRouter);
app.use("/api/ratings", ratingRouter);

app.use((error, request, response, next) => {
  if (error instanceof ZodError) {
    return response.status(400).json({
      message: "Validation failed",
      issues: error.issues
    });
  }

  console.error(error);
  return response.status(500).json({ message: "Unexpected server error" });
});
