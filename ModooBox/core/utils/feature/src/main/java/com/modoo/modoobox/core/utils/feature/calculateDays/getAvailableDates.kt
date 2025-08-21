package com.modoo.modoobox.core.utils.feature.calculateDays

import java.time.ZoneId
import java.time.ZonedDateTime

fun getAvailableDates(): List<Pair<Int, Int>> {
    val now = ZonedDateTime.now(ZoneId.of("Asia/Seoul"))
    val dates = mutableListOf<Pair<Int, Int>>()

    repeat(7) { i ->
        val future = now.plusDays(i.toLong())
        dates.add(future.monthValue to future.dayOfMonth)
    }

    return dates
}
