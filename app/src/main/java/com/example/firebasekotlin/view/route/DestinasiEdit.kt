package com.example.firebasekotlin.view.route

import com.example.firebasekotlin.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes: Int = R.string.edit_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}
