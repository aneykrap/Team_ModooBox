package com.modoo.modoobox.feature.signin

import kotlinx.serialization.Serializable

sealed interface SignInRoute {

    @Serializable
    data object Graph : SignInRoute

    @Serializable
    data object SignIn : SignInRoute
}