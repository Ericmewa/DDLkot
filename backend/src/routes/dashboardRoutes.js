import { Router } from "express";
import { getDashboardSummary } from "../controllers/dashboardController.js";
import { requireAuth, requireRole } from "../middleware/auth.js";

export const dashboardRouter = Router();

dashboardRouter.use(requireAuth, requireRole("admin", "super_admin"));
dashboardRouter.get("/summary", getDashboardSummary);
