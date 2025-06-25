package com.shmbles.web.models

import com.shmbles.web.util.Res

enum class Achievement(
    val icon: String,
    val number: Int,
    val description: String
) {
    Completed(
        icon = Res.Icon.checkmark,
        number = 60,
        description = "Completed Projects"
    ),
    Active(
        icon = Res.Icon.shield,
        number = 6,
        description = "Active Projects"
    ),
    Satisfied(
        icon = Res.Icon.happy,
        number = 24,
        description = "Satisfied Clients"
    ),
    Team(
        icon = Res.Icon.user,
        number = 10,
        description = "Team Members"
    )
}