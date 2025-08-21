package com.modoo.modoobox.navigation.modooNavbar

import androidx.annotation.DrawableRes

enum class ModooNavType(
    val titleRes: String,
    @DrawableRes val selectedIconRes: Int,
    @DrawableRes val unselectedIconRes: Int
) {

    SEARCH(titleRes = "팀 찾기", selectedIconRes = com.modoo.modoobox.core.designsystem.R.drawable.icon_people_filled, unselectedIconRes = com.modoo.modoobox.core.designsystem.R.drawable.icon_people_outlined),
    MYTEAM(titleRes = "참여 중인 팀", selectedIconRes = com.modoo.modoobox.core.designsystem.R.drawable.icon_flag_filled, unselectedIconRes = com.modoo.modoobox.core.designsystem.R.drawable.icon_flag_outlined),
    SETTINGS(titleRes = "설정", selectedIconRes = com.modoo.modoobox.core.designsystem.R.drawable.icon_wrench_filled, unselectedIconRes = com.modoo.modoobox.core.designsystem.R.drawable.icon_wrench_outlined)
}