import { z } from "zod";
import { Rating } from "../models/Rating.js";

const ratingSchema = z.object({
  orderId: z.string().min(1),
  stars: z.number().min(1).max(5),
  comment: z.string().max(500).optional()
});

export async function createRating(request, response) {
  const payload = ratingSchema.parse(request.body);
  const rating = await Rating.create({
    customer: request.user.id,
    order: payload.orderId,
    stars: payload.stars,
    comment: payload.comment ?? ""
  });

  return response.status(201).json(rating);
}

export async function listRatings(request, response) {
  const ratings = await Rating.find()
    .populate("customer", "fullName email")
    .populate("order", "serviceCategory status")
    .sort({ createdAt: -1 });

  return response.json(ratings);
}
