package com.example.onlan3

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.onlan3.databinding.ItemDonHangBinding

class DonHangAdapter (
    private var danhSach : List<DonHang>,
    private var khiChon : (String) -> Unit
): RecyclerView.Adapter<DonHangAdapter.DonViewHolder>(){

    class DonViewHolder(
        val binding : ItemDonHangBinding
    ): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DonViewHolder {
        val binding = ItemDonHangBinding.inflate(LayoutInflater.from(parent.context),
            parent,
            false)
        return DonViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return danhSach.size
    }

    override fun onBindViewHolder(holder: DonViewHolder, position: Int) {
        val Don = danhSach[position]
        val tienGoc = Don.soLuong_2313*10000

        holder.binding.txtMaQuay.text = Don.maQuay_2313
        holder.binding.txtTenKhach.text = Don.tenVietTat_2313
        holder.binding.txtSoLuong.text = "${Don.soLuong_2313}"
        holder.binding.txtSoTien.text = "${tienGoc}"

        holder.binding.root.setOnClickListener {
            khiChon(Don.maQuay_2313)
        }
    }
}