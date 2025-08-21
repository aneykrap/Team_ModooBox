package com.modoo.modoobox.feature.gallery

import kotlinx.serialization.Serializable

sealed interface GalleryRoute {

    @Serializable
    data object Graph : GalleryRoute

    @Serializable
    data class AlbumList(val teamId: Int) : GalleryRoute {
        companion object {
            fun applyDefault() = AlbumList(teamId = 0)
            fun applyTeamInfo(id: Int) = AlbumList(teamId = id)
        }
    }

    @Serializable
    data class GalleryGrid(val albumId: String, val albumName: String, val teamId: Int) : GalleryRoute {
    }

    @Serializable
    data class PhotoEdit(val photoId: String, val teamId: Int) : GalleryRoute

    @Serializable
    data class PhotoCrop(val photoId: String) : GalleryRoute
}