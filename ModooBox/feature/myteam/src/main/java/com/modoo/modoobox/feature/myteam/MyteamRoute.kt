package com.modoo.modoobox.feature.myteam

import kotlinx.serialization.Serializable

interface MyteamRoute {

    @Serializable
    data object Graph : MyteamRoute

    @Serializable
    data object MyteamList : MyteamRoute
}