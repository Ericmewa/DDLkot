import nodemailer from "nodemailer";
import { env } from "../config/env.js";

const transporter = nodemailer.createTransport({
  host: env.SMTP_HOST,
  port: env.SMTP_PORT,
  secure: env.SMTP_SECURE,
  auth: {
    user: env.SMTP_USER,
    pass: env.SMTP_PASS
  }
});

function invoiceMarkup(order) {
  return `
    <div style="font-family:Arial,sans-serif;max-width:620px;margin:0 auto;padding:24px;background:#f8f4ea;color:#172026;">
      <h1 style="margin:0 0 12px;font-size:28px;">Diplomats Drycleaners and Laundry</h1>
      <p>Your laundry order has been assessed and invoiced.</p>
      <div style="background:#ffffff;border-radius:18px;padding:20px;margin:20px 0;">
        <p><strong>Service:</strong> ${order.serviceCategory}</p>
        <p><strong>Items:</strong> ${order.itemDetails.join(", ")}</p>
        <p><strong>Amount:</strong> KES ${order.invoiceAmount.toFixed(2)}</p>
        <p><strong>Delivery window:</strong> ${order.deliveryWindow || "To be confirmed"}</p>
        <p><strong>Status:</strong> ${order.status}</p>
      </div>
      <p>Pay at your convenience and we will continue processing your order.</p>
      <p>Contacts: 0758953075 / 0720871726</p>
    </div>
  `;
}

function readyMarkup(order) {
  const actionUrl = `${env.CLIENT_APP_URL}`;

  return `
    <div style="font-family:Arial,sans-serif;max-width:620px;margin:0 auto;padding:24px;background:#0d1b2a;color:#ffffff;">
      <h1 style="margin:0 0 12px;font-size:28px;">Your items are ready</h1>
      <p>We have completed your ${order.serviceCategory} order.</p>
      <div style="background:#ffffff;color:#172026;border-radius:18px;padding:20px;margin:20px 0;">
        <p><strong>Order status:</strong> ${order.status}</p>
        <p><strong>Delivery window:</strong> ${order.deliveryWindow || "Please confirm with the shop"}</p>
      </div>
      <a href="${actionUrl}" style="display:inline-block;background:#d9a441;color:#172026;text-decoration:none;padding:14px 20px;border-radius:999px;font-weight:700;">Open app</a>
      <p style="margin-top:18px;">Diplomats Drycleaners and Laundry</p>
    </div>
  `;
}

export async function sendInvoiceEmail({ customerEmail, order }) {
  await transporter.sendMail({
    from: env.MAIL_FROM,
    to: customerEmail,
    subject: `Invoice for your ${order.serviceCategory} order`,
    html: invoiceMarkup(order)
  });
}

export async function sendReadyEmail({ customerEmail, order }) {
  await transporter.sendMail({
    from: env.MAIL_FROM,
    to: customerEmail,
    subject: "Your laundry items are ready for pickup",
    html: readyMarkup(order)
  });
}
