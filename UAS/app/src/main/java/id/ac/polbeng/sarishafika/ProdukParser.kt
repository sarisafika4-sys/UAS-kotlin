package id.ac.polbeng.sarishafika

import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import org.json.JSONTokener

/** Menerima JSON berupa array, atau objek berisi "products" / "data". */
object ProdukParser {

    fun parse(json: String): List<Produk> {
        val array = when (val root = JSONTokener(json).nextValue()) {
            is JSONArray -> root
            is JSONObject -> root.optJSONArray("products") ?: root.optJSONArray("data")
            else -> null
        } ?: throw JSONException("Format JSON tidak dikenali")

        return (0 until array.length()).map { i ->
            val o = array.getJSONObject(i)
            Produk(
                nama = o.ambil("title", "name", "nama", "product_name", "nama_produk"),
                harga = o.ambil("price", "harga"),
                deskripsi = o.ambil("description", "deskripsi"),
                gambar = o.ambil("thumbnail", "image", "gambar", "image_url")
            )
        }
    }

    private fun JSONObject.ambil(vararg kunci: String): String {
        val k = kunci.firstOrNull { has(it) && !isNull(it) } ?: return ""
        return optString(k)
    }
}
