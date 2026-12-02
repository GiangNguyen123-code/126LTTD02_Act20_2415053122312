package com.huugiang.a126lttd02_act20_2415053122312
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var edtMaQuay: EditText
    private lateinit var edtTenKhach: EditText
    private lateinit var edtSoLuong: EditText
    private lateinit var btnThem: Button
    private lateinit var txtDangChon: TextView
    private lateinit var rvDon: RecyclerView

    private val dsDon = mutableListOf<DonHang>()
    private lateinit var adapter: DonHangAdapter
    private var demMa = 0
    private var maDangChon: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        edtMaQuay  = findViewById(R.id.edtMaQuay)
        edtTenKhach = findViewById(R.id.edtTenKhach)
        edtSoLuong = findViewById(R.id.edtSoLuong)
        btnThem = findViewById(R.id.btnThem)
        txtDangChon = findViewById(R.id.txtDangChon)
        rvDon = findViewById(R.id.rvDon)
        adapter = DonHangAdapter(dsDon){ maDon ->
            xuLyChonDon(maDon)
        }
        rvDon.layoutManager = LinearLayoutManager(this)
        rvDon.adapter = adapter
        btnThem.setOnClickListener { themDon_2312() }
    }
    private fun themDon_2312(){
        edtTenKhach.error = null
        edtSoLuong.error = null
        val ten = edtTenKhach.text.toString().chuanHoaTen_2312()
        if(ten.length !in 2..40){
            edtTenKhach.error = "Tên phải từ 2 - 40 ký tự"
            return
        }
        val sl = edtSoLuong.text.toString().trim().toIntOrNull()
        val nhom  = if ( sl != null ) QuyTacDon_2312.phanLoai_2312(sl) else "Không hợp lệ"
        if(sl == null || nhom == "Không hợp lệ"){
            edtSoLuong.error = "Số ly phải là số nguyên từ 1 đến 9"
            return
        }
        demMa++
        val ma = QuyTacDon_2312.taoMaDon_2312(demMa)
        val vietTat = ten.vietTatTen_2312()
        dsDon.add(DonHang(ma, ten, sl, vietTat, nhom))
        adapter.notifyItemInserted(dsDon.size - 1)
        edtTenKhach.text.clear()
        edtSoLuong.text.clear()
    }
    private fun xuLyChonDon(maDon:String){
        val don = dsDon.find{it.maDon_2312 == maDon} ?: return
        maDangChon = don.maDon_2312

        val tien = NumberFormat.getInstance(Locale("vi","VN")).format(don.soLuong_2312*10000L)
        txtDangChon.text = "Đang chọn: ${don.maDon_2312} . ${don.tenKhach_2312} . ${don.soLuong_2312} ly . ${tien}đ"

        val noiDung = """
            Mã đơn: ${don.maDon_2312}
            Tên đầy đủ: ${don.tenKhach_2312}
            Tên viết tắt: ${don.tenVietTat_2312}
            Số lượng ban đầu: ${don.soLuong_2312} ly
            Nhóm phân loại: ${don.nhomDon_2312}
            Tiền gốc: ${tien}s
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Chi tiết đơn hàng")
            .setMessage(noiDung)
            .setPositiveButton("Đóng", null)
            .show()
    }
}