package com.multibahana.myapps.models

import com.google.gson.annotations.SerializedName

data class AlbumItem(
    @SerializedName("userId")
    var userId : Int,

    @SerializedName("id")
    var id : Int,
    @SerializedName("title")
    var title : String
)
