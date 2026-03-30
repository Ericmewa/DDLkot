import { Router } from "express";
import {
  createOrder,
  listOrders,
  sendInvoice,
  sendReadyNotification,
  updateOrderStatus
} from "../controllers/orderController.js";
import { requireAuth, requireRole } from "../middleware/auth.js";

export const orderRouter = Router();

orderRouter.use(requireAuth);
orderRouter.get("/", listOrders);
orderRouter.post("/", requireRole("customer"), createOrder);
orderRouter.patch("/:orderId/status", requireRole("admin", "super_admin"), updateOrderStatus);
orderRouter.post("/:orderId/send-invoice", requireRole("admin", "super_admin"), sendInvoice);
orderRouter.post("/:orderId/send-ready", requireRole("admin", "super_admin"), sendReadyNotification);
