package com.shmbles.web.models

import com.shmbles.web.util.Res

enum class Portfolio(
    val image: String,
    val title: String,
    val description: String
) {
    One(
        image = Res.Image.first_project,
        title = "ToDo Compose",
        description = "Android App"
    ),
    Two(
        image = Res.Image.second_project,
        title = "Currency App",
        description = "Android/iOS App"
    ),
    Three(
        image = Res.Image.third_project,
        title = "Split Wise",
        description = "Android/iOS App"
    )
}