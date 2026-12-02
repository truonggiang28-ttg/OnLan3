package com.example.onlan3

object QuyTacDon_2313{
    fun taoMaDon_2313(Stt : Int) : String{
        return "D${Stt}"
    }

    fun nhomPhanLoai(soLuong : Int) : String {
        return when(soLuong){
            in 1..3 -> "it"
            in 4..6 -> "vua"
            in 7..9 -> "nhieu"
            else -> "ko hop le"
        }
    }
}