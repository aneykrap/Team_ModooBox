package com.modoo.modoobox.feature.onboarding

import kotlinx.serialization.Serializable

sealed interface OnboardingRoute {

    @Serializable
    data object Graph : OnboardingRoute

    @Serializable
    data object Onboarding : OnboardingRoute
}