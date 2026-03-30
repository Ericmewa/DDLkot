import mongoose from "mongoose";

const orderSchema = new mongoose.Schema(
  {
    customer: {
      type: mongoose.Schema.Types.ObjectId,
      ref: "User",
      required: true
    },
    serviceCategory: {
      type: String,
      required: true
    },
    itemDetails: {
      type: [String],
      default: []
    },
    pickupAddress: {
      type: String,
      required: true
    },
    pickupNotes: {
      type: String,
      default: ""
    },
    pickupTimeSlot: {
      type: String,
      required: true
    },
    deliveryWindow: {
      type: String,
      default: ""
    },
    invoiceAmount: {
      type: Number,
      default: 0
    },
    invoiceSentAt: {
      type: Date,
      default: null
    },
    paidAt: {
      type: Date,
      default: null
    },
    readyAt: {
      type: Date,
      default: null
    },
    status: {
      type: String,
      enum: [
        "requested",
        "picked_up",
        "received_at_shop",
        "invoiced",
        "paid",
        "cleaning_in_progress",
        "ready_for_pickup",
        "completed"
      ],
      default: "requested"
    },
    assignedAdmin: {
      type: mongoose.Schema.Types.ObjectId,
      ref: "User",
      default: null
    }
  },
  {
    timestamps: true
  }
);

export const Order = mongoose.model("Order", orderSchema);
