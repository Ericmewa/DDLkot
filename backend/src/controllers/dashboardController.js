import { Order } from "../models/Order.js";
import { Rating } from "../models/Rating.js";
import { User } from "../models/User.js";

export async function getDashboardSummary(request, response) {
  const [
    totalCustomers,
    totalAdmins,
    totalOrders,
    pendingOrders,
    completedOrders,
    revenueAggregate,
    totalRatings
  ] = await Promise.all([
    User.countDocuments({ role: "customer" }),
    User.countDocuments({ role: "admin" }),
    Order.countDocuments(),
    Order.countDocuments({
      status: {
        $in: ["requested", "picked_up", "received_at_shop", "invoiced", "paid", "cleaning_in_progress"]
      }
    }),
    Order.countDocuments({ status: "completed" }),
    Order.aggregate([
      {
        $group: {
          _id: null,
          total: { $sum: "$invoiceAmount" }
        }
      }
    ]),
    Rating.countDocuments()
  ]);

  return response.json({
    totalCustomers,
    totalAdmins,
    totalOrders,
    pendingOrders,
    completedOrders,
    totalRevenue: revenueAggregate[0]?.total ?? 0,
    totalRatings
  });
}
