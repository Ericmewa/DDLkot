import { Router } from "express";
import { createRating, listRatings } from "../controllers/ratingController.js";
import { requireAuth, requireRole } from "../middleware/auth.js";

export const ratingRouter = Router();

ratingRouter.use(requireAuth);
ratingRouter.post("/", requireRole("customer"), createRating);
ratingRouter.get("/", requireRole("super_admin"), listRatings);
