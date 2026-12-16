package id.ac.polbeng.sarishafika

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class ProdukAdapter : RecyclerView.Adapter<ProdukAdapter.ViewHolder>() {

    private val data = mutableListOf<Produk>()

    fun setData(baru: List<Produk>) {
        data.clear()
        data.addAll(baru)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_produk, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val produk = data[position]
        holder.nama.text = produk.nama
        holder.harga.text = produk.harga
        holder.deskripsi.text = produk.deskripsi
        Glide.with(holder.gambar).load(produk.gambar).into(holder.gambar)
    }

    override fun getItemCount(): Int = data.size

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val gambar: ImageView = view.findViewById(R.id.image_produk)
        val nama: TextView = view.findViewById(R.id.text_nama)
        val harga: TextView = view.findViewById(R.id.text_harga)
        val deskripsi: TextView = view.findViewById(R.id.text_deskripsi)
    }
}
