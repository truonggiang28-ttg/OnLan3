package com.example.onlan3

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onlan3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: DonHangAdapter
    private val danhSachDon = mutableListOf<DonHang>()
    private var Stt = 0

    private fun them_2313(){
        with(binding){
            val tenKhach = edtTenKhach.text.toString().chuanHoaTen_2313()
            val soLuong = edtSoLuong.text.toString().chuanHoaTen_2313().toIntOrNull()

            if (tenKhach.length !in  2..40){
                edtTenKhach.error = "Ten phai thuoc tu khoang 2-40"
                edtTenKhach.requestFocus()
                return
            }
            else{
                edtTenKhach.error = null
            }
            if (soLuong == null || soLuong !in 1..9){
                edtSoLuong.error = "So luong tu 1-9"
                edtSoLuong.requestFocus()
                return
            }
            else{
                edtSoLuong.error = null
            }

            Stt++

            val maDonMoi = QuyTacDon_2313.taoMaDon_2313(Stt)
            val tenVietTat = tenKhach.tenVietTat_2313()
            val phanLoai = QuyTacDon_2313.nhomPhanLoai(soLuong)

            val DonMoi = DonHang(maDonMoi,tenKhach,soLuong,
                tenVietTat,phanLoai)

            danhSachDon.add(DonMoi)

            adapter.notifyItemInserted(danhSachDon.size-1)

        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = DonHangAdapter(danhSachDon){
            maDon ->
            Toast.makeText(this, "Don dang chon la ${maDon}", Toast.LENGTH_SHORT).show()
        }

        binding.rvChon.layoutManager = LinearLayoutManager(this)
        binding.rvChon.adapter = adapter

        binding.btnThem.setOnClickListener{
            them_2313()
        }


    }
}