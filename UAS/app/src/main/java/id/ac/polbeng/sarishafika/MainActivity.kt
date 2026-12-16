package id.ac.polbeng.sarishafika

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var toolbar: MaterialToolbar
    private lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        toolbar = findViewById(R.id.toolbar)
        bottomNav = findViewById(R.id.bottom_nav)

        bottomNav.setOnItemSelectedListener { item ->
            tampilkan(item.itemId)
            true
        }

        if (savedInstanceState == null) tampilkan(R.id.nav_produk)
    }

    override fun onPostCreate(savedInstanceState: Bundle?) {
        super.onPostCreate(savedInstanceState)
        aturJudul(bottomNav.selectedItemId)
    }

    private fun tampilkan(id: Int) {
        val fragment = if (id == R.id.nav_profil) ProfilFragment() else ProdukFragment()
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
        aturJudul(id)
    }

    private fun aturJudul(id: Int) {
        toolbar.setSubtitle(if (id == R.id.nav_profil) R.string.menu_profil else R.string.menu_produk)
    }
}
