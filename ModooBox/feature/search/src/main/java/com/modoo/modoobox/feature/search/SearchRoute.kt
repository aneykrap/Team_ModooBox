package com.modoo.modoobox.feature.search

import kotlinx.serialization.Serializable

interface SearchRoute {

    @Serializable
    data object Graph : SearchRoute

    @Serializable
    data object TeamList : SearchRoute

    @Serializable
    data class TeamInfo(val id: Int) : SearchRoute {
        companion object {
            fun applyDefault() = TeamInfo(id = 0)
            fun applyTeamInfo(id: Int) = TeamInfo(id = id)
        }
    }

    @Serializable
    data object CreateTeam : SearchRoute
}