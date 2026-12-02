package com.huugiang.a126lttd02_act20_2415053122312

fun String.chuanHoaTen_2312():String=this.trim()
fun String.vietTatTen_2312(): String {
    val words = this.trim().split(Regex("\\s+")).filter{it.isNotEmpty()}
    if (words.isEmpty()) return ""
    return words.joinToString ("") { it.first().uppercaseChar().toString()}
}
object QuyTacDon_2312{
    fun taoMaDon_2312(soThuTu: Int): String = "D$soThuTu"
    fun phanLoai_2312(soLuong: Int): String = when (soLuong){
        in 1..3 -> "Đơn nhỏ"
        in 4..6 -> "Đơn vừa"
        in 7..9 ->"Đơn lớn"
        else ->"Không hợp lệ"
    }
}