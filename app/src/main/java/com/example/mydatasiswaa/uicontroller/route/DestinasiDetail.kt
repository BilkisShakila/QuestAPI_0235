package com.example.mydatasiswaa.uicontroller.route

import com.example.mydatasiswaa.uicontroller.route.DestinasiNavigasi
import com.example.praktikum9.R

object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}