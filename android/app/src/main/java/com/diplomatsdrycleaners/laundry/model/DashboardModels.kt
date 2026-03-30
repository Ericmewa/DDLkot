package com.diplomatsdrycleaners.laundry.model

data class DrawerDestination(
    val label: String,
    val detail: String
)

data class MetricCard(
    val value: String,
    val label: String
)

data class ServiceCard(
    val title: String,
    val caption: String
)

data class OnboardingSlide(
    val title: String,
    val caption: String,
    val accent: Long
)
