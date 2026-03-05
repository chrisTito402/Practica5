package mx.edu.itson.practica5

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class detalle_pelicula : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_pelicula)

        val iv_pelicula_image: ImageView = findViewById(R.id.iv_pelicula_imagen)
        val tv_nombre_pelicula: TextView = findViewById(R.id.tv_nombre_pelicula)
        val tv_pelicula_desc: TextView = findViewById(R.id.tv_pelicula_desc)
        val buyTickets: Button = findViewById(R.id.buyTickets)
        val seatLeft: TextView = findViewById(R.id.seatLeft)

        val bundle = intent.extras
        if (bundle != null) {
            iv_pelicula_image.setImageResource(bundle.getInt("header"))
            tv_nombre_pelicula.setText(bundle.getString("titulo"))
            tv_pelicula_desc.setText(bundle.getString("sinopsis"))
            
            // Actualizamos el contador inicialmente
            updateSeats(bundle.getString("titulo") ?: "", seatLeft)
        }

        buyTickets.setOnClickListener {
            val intent = Intent(this, SeatSelection::class.java)
            intent.putExtra("name", tv_nombre_pelicula.text.toString())
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onResume() {
        super.onResume()
        val tv_nombre_pelicula: TextView = findViewById(R.id.tv_nombre_pelicula)
        val seatLeft: TextView = findViewById(R.id.seatLeft)
        updateSeats(tv_nombre_pelicula.text.toString(), seatLeft)
    }

    private fun updateSeats(nombre: String, textView: TextView) {
        val pelicula = Catalogo.peliculas.find { it.nombre == nombre }
            ?: Catalogo.series.find { it.nombre == nombre }
        
        pelicula?.let {
            val disponibles = 20 - it.seats.size
            textView.text = "$disponibles seats available"
        }
    }
}