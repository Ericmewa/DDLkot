package com.diplomatsdrycleaners.laundry.data

import com.diplomatsdrycleaners.laundry.model.DrawerDestination
import com.diplomatsdrycleaners.laundry.model.MetricCard
import com.diplomatsdrycleaners.laundry.model.OnboardingSlide
import com.diplomatsdrycleaners.laundry.model.ServiceCard
import com.diplomatsdrycleaners.laundry.model.UserRole

val onboardingSlides = listOf(
    OnboardingSlide(
        title = "Pickup and return without friction",
        caption = "Customers schedule collections, track progress, and receive updates in one elegant flow.",
        accent = 0xFFD9A441
    ),
    OnboardingSlide(
        title = "Professional garment care",
        caption = "Dry cleaning, wash and fold, ironing, carpets, shoe cleaning, and special-care items.",
        accent = 0xFF6A8A82
    ),
    OnboardingSlide(
        title = "Built for shop operations",
        caption = "Admins invoice orders, manage delivery readiness, and super admins view shop performance.",
        accent = 0xFF1E4E5F
    )
)

val customerDestinations = listOf(
    DrawerDestination("Dashboard", "Overview of current orders and account activity"),
    DrawerDestination("Services", "Browse the laundromat service catalog"),
    DrawerDestination("My Orders", "Review pickup status, invoice state, and delivery time"),
    DrawerDestination("Payments", "Track invoice status and manual payment updates"),
    DrawerDestination("Ratings", "Rate completed jobs with stars and comments")
)

val adminDestinations = listOf(
    DrawerDestination("Dashboard", "Daily workload and pending invoices"),
    DrawerDestination("Orders Queue", "Orders awaiting pickup, intake, or delivery updates"),
    DrawerDestination("Invoices", "Assess pricing and send invoice emails"),
    DrawerDestination("Delivery", "Mark items ready for pickup or handoff")
)

val superAdminDestinations = listOf(
    DrawerDestination("Dashboard", "Revenue, order counts, and operational totals"),
    DrawerDestination("Admin Accounts", "Create and delete laundromat admin accounts"),
    DrawerDestination("Customer Ratings", "Review stars and customer comments"),
    DrawerDestination("Reports", "Revenue, pending orders, and customer growth")
)

val customerMetrics = listOf(
    MetricCard("04", "Orders in progress"),
    MetricCard("02", "Invoices pending"),
    MetricCard("Today", "Next pickup slot")
)

val adminMetrics = listOf(
    MetricCard("18", "Orders to process"),
    MetricCard("07", "Invoices to send"),
    MetricCard("05", "Ready for pickup")
)

val superAdminMetrics = listOf(
    MetricCard("KES 82,400", "Revenue this month"),
    MetricCard("146", "Customer orders"),
    MetricCard("4.8/5", "Average rating")
)

val customerServices = listOf(
    ServiceCard("Dry cleaning", "Premium garment treatment for formal and delicate wear"),
    ServiceCard("Wash and fold", "Fast everyday laundry packed and organized"),
    ServiceCard("Ironing services", "Crisp finishing for office wear and uniforms"),
    ServiceCard("Shoe cleaning", "Restore sneakers, leather pairs, and dress shoes"),
    ServiceCard("Carpet cleaning", "Deep fibre cleaning for rugs and carpets"),
    ServiceCard("Deep cleaning", "Bulk fabric care and intensive stain handling"),
    ServiceCard("Special care", "Curtains, sofas, duvets, and other delicate household items"),
    ServiceCard("Alterations", "Hemming, resizing, and garment adjustments")
)

fun destinationsForRole(role: UserRole): List<DrawerDestination> = when (role) {
    UserRole.CUSTOMER -> customerDestinations
    UserRole.ADMIN -> adminDestinations
    UserRole.SUPER_ADMIN -> superAdminDestinations
}

fun metricsForRole(role: UserRole): List<MetricCard> = when (role) {
    UserRole.CUSTOMER -> customerMetrics
    UserRole.ADMIN -> adminMetrics
    UserRole.SUPER_ADMIN -> superAdminMetrics
}
