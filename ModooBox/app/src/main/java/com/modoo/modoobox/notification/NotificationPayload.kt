package com.modoo.modoobox.notification

data class NotificationPayload(
    val type: String,          // 예: "new_team", "team_full", "team_opened"
    val teamId: Int?,          // 팀 관련 알림이면 teamId 포함
    val message: String        // 표시할 알림 내용
)
