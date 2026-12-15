package com.example.gestorcorreo

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Mensaje(
    val asunto: String
    , val remitente: String
    , val destinatario:String
    , val cuerpo: String
): Parcelable