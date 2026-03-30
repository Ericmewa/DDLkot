import { Router } from "express";
import { createAdmin, deleteAdmin, listAdmins } from "../controllers/adminController.js";
import { requireAuth, requireRole } from "../middleware/auth.js";

export const adminRouter = Router();

adminRouter.use(requireAuth, requireRole("super_admin"));
adminRouter.get("/", listAdmins);
adminRouter.post("/", createAdmin);
adminRouter.delete("/:adminId", deleteAdmin);
