package com.diplomatsdrycleaners.laundry.model

enum class UserRole(val title: String, val subtitle: String) {
    CUSTOMER("Customer", "Book services, receive invoices, and track your items."),
    ADMIN("Admin", "Update order progress, assess charges, and email invoices."),
    SUPER_ADMIN("Super Admin", "Manage admins, ratings, and shop-wide performance.")
}
