package com.shmbles.web.models

import com.shmbles.web.util.Res

enum class Portfolio(
    val image: String,
    val title: String,
    val description: String
) {
    One(
        image = Res.Image.todo_app,
        title = "ToDo Compose",
        description = "Android App"
    ),
    Two(
        image = Res.Image.currency_app,
        title = "Currency App",
        description = "Android/iOS App"
    ),
    Three(
        image = Res.Image.splitwise_app,
        title = "Split Wise",
        description = "Android/iOS App"
    ),
    Four(
        image = Res.Image.spendtrack_app,
        title = "Spend Track",
        description = "Android/iOS App"
    )
}