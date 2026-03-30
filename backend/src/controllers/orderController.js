import { z } from "zod";
import { Order } from "../models/Order.js";
import { User } from "../models/User.js";
import { sendInvoiceEmail, sendReadyEmail } from "../services/emailService.js";

const createOrderSchema = z.object({
  serviceCategory: z.string().min(2),
  itemDetails: z.array(z.string().min(1)).min(1),
  pickupAddress: z.string().min(5),
  pickupNotes: z.string().optional(),
  pickupTimeSlot: z.string().min(2)
});

const updateStatusSchema = z.object({
  status: z.enum([
    "requested",
    "picked_up",
    "received_at_shop",
    "invoiced",
    "paid",
    "cleaning_in_progress",
    "ready_for_pickup",
    "completed"
  ]),
  invoiceAmount: z.number().nonnegative().optional(),
  deliveryWindow: z.string().optional()
});

export async function createOrder(request, response) {
  const payload = createOrderSchema.parse(request.body);
  const order = await Order.create({
    ...payload,
    customer: request.user.id
  });

  return response.status(201).json(order);
}

export async function listOrders(request, response) {
  const query = request.user.role === "customer" ? { customer: request.user.id } : {};
  const orders = await Order.find(query)
    .populate("customer", "fullName email phone")
    .populate("assignedAdmin", "fullName email")
    .sort({ createdAt: -1 });

  return response.json(orders);
}

export async function updateOrderStatus(request, response) {
  const payload = updateStatusSchema.parse(request.body);
  const order = await Order.findById(request.params.orderId).populate("customer", "email fullName");

  if (!order) {
    return response.status(404).json({ message: "Order not found" });
  }

  order.status = payload.status;

  if (payload.invoiceAmount !== undefined) {
    order.invoiceAmount = payload.invoiceAmount;
  }

  if (payload.deliveryWindow) {
    order.deliveryWindow = payload.deliveryWindow;
  }

  if (payload.status === "invoiced") {
    order.invoiceSentAt = new Date();
  }

  if (payload.status === "paid") {
    order.paidAt = new Date();
  }

  if (payload.status === "ready_for_pickup") {
    order.readyAt = new Date();
  }

  order.assignedAdmin = request.user.id;
  await order.save();

  return response.json(order);
}

export async function sendInvoice(request, response) {
  const order = await Order.findById(request.params.orderId).populate("customer", "email fullName");

  if (!order) {
    return response.status(404).json({ message: "Order not found" });
  }

  order.status = "invoiced";
  order.invoiceSentAt = new Date();
  order.assignedAdmin = request.user.id;
  await order.save();

  await sendInvoiceEmail({
    customerEmail: order.customer.email,
    order
  });

  return response.json({ message: "Invoice email sent", order });
}

export async function sendReadyNotification(request, response) {
  const order = await Order.findById(request.params.orderId).populate("customer", "email fullName");

  if (!order) {
    return response.status(404).json({ message: "Order not found" });
  }

  order.status = "ready_for_pickup";
  order.readyAt = new Date();
  await order.save();

  await sendReadyEmail({
    customerEmail: order.customer.email,
    order
  });

  return response.json({ message: "Ready email sent", order });
}

export async function seedSuperAdmin(request, response) {
  const totalSuperAdmins = await User.countDocuments({ role: "super_admin" });
  return response.json({ totalSuperAdmins });
}
