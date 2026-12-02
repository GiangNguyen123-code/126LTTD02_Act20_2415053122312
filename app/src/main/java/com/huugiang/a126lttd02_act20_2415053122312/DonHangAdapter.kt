package com.huugiang.a126lttd02_act20_2415053122312

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class DonHangAdapter(
    private val dsDon: List<DonHang>,
    private val onClickItem:(String) -> Unit
) : RecyclerView.Adapter<DonHangAdapter.VH>(){
    class VH(v: View) : RecyclerView.ViewHolder(v){
        val txtChinh: TextView = v.findViewById(R.id.txtDongChinh)
        val txtPhu: TextView = v.findViewById(R.id.txtDongPhu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_don_hang,parent,false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        fun onBlindViewHolder(holder: VH, position: Int){
            val item = dsDon[position]
            val tien = NumberFormat.getInstance(Locale("vi","VN")).format(item.soLuong_2312*10000L)
            holder.txtChinh.text = "${item.maDon_2312} . ${item.tenKhach_2312} . ${item.soLuong_2312}"
            holder.txtPhu.text = "Viết tắt: ${item.tenVietTat_2312} | Nhóm : ${item.nhomDon_2312}"
            holder.itemView.setOnClickListener { onClickItem(item.maDon_2312) }
        }
    }

    override fun getItemCount(): Int {
        TODO("Not yet implemented")
    }
}