package id.ac.polbeng.sarishafika

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.Executors

class ProdukFragment : Fragment(R.layout.fragment_produk) {

    private val executor = Executors.newSingleThreadExecutor()
    private val handler = Handler(Looper.getMainLooper())
    private val adapter = ProdukAdapter()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val recycler = view.findViewById<RecyclerView>(R.id.recycler)
        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        view.findViewById<View>(R.id.button_ulang).setOnClickListener { muatData(view) }
        muatData(view)
    }

    private fun muatData(halaman: View) {
        val progress = halaman.findViewById<View>(R.id.progress)
        val layoutPesan = halaman.findViewById<View>(R.id.layout_pesan)
        val textPesan = halaman.findViewById<TextView>(R.id.text_pesan)
        val alamat = getString(R.string.api_url)

        progress.visibility = View.VISIBLE
        layoutPesan.visibility = View.GONE

        executor.execute {
            val produk = try {
                ProdukParser.parse(unduh(alamat))
            } catch (e: Exception) {
                e.printStackTrace()
                null
            }
            handler.post {
                // Abaikan hasil jika pengguna sudah pindah halaman
                if (view !== halaman) return@post
                progress.visibility = View.GONE
                if (produk.isNullOrEmpty()) {
                    textPesan.setText(if (produk == null) R.string.gagal_memuat else R.string.data_kosong)
                    layoutPesan.visibility = View.VISIBLE
                } else {
                    adapter.setData(produk)
                }
            }
        }
    }

    private fun unduh(alamat: String): String {
        val koneksi = URL(alamat).openConnection() as HttpURLConnection
        koneksi.connectTimeout = 15000
        koneksi.readTimeout = 15000
        try {
            val kode = koneksi.responseCode
            if (kode != HttpURLConnection.HTTP_OK) throw IOException("HTTP $kode")
            return koneksi.inputStream.bufferedReader().use { it.readText() }
        } finally {
            koneksi.disconnect()
        }
    }

    override fun onDestroy() {
        executor.shutdownNow()
        super.onDestroy()
    }
}
