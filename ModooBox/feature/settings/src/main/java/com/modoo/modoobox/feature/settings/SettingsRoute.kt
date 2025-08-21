package com.modoo.modoobox.feature.settings

import kotlinx.serialization.Serializable

interface SettingsRoute {

    @Serializable
    data object Graph : SettingsRoute

    @Serializable
    data object Mypage : SettingsRoute

    @Serializable
    data object TeamHistory : SettingsRoute

    @Serializable
    data object Payback : SettingsRoute

    @Serializable
    data object InterestArea : SettingsRoute

    @Serializable
    data object Alert : SettingsRoute

    @Serializable
    data object Policy : SettingsRoute


}