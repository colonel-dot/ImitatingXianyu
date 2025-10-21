package com.example.mybusyfish.model

data class Goods(val name: String,
                 val price: Float,
                 val peopleWant: Int,
                 val imageName: String,
                 val userName: String,
                 val avatarName: String,
                 val credict: Boolean = false,
                 val addition: String = "",
                 val baoyou: Boolean = false,
                 val type: String = "recommend",
                 val dianzanCnt: Int = -1)