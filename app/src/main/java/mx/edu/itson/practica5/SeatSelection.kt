package mx.edu.itson.practica5

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SeatSelection : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_seat_selection)

        val title: TextView = findViewById(R.id.titleSeats)
        var nombrePelicula = ""

        val bundle = intent.extras
        if (bundle != null) {
            nombrePelicula = bundle.getString("name") ?: ""
            title.text = nombrePelicula
        }

        // 1. BUSCAMOS LA PELÍCULA EN LAS LISTAS GLOBALES
        val pelicula = Catalogo.peliculas.find { it.nombre == nombrePelicula }
            ?: Catalogo.series.find { it.nombre == nombrePelicula }

        val row1: RadioGroup = findViewById(R.id.row1)
        val row2: RadioGroup = findViewById(R.id.row2)
        val row3: RadioGroup = findViewById(R.id.row3)
        val row4: RadioGroup = findViewById(R.id.row4)
        val rows = listOf(row1, row2, row3, row4)

        // 2. BLOQUEAR ASIENTOS YA COMPRADOS (Poner en gris)
        pelicula?.seats?.forEach { cliente ->
            val seatView = findViewById<RadioButton>(cliente.asiento)
            seatView?.let {
                it.isEnabled = false // No permite volver a seleccionarlo
                it.alpha = 0.4f     // Lo pone transparente/gris
            }
        }

        // Lógica de selección única
        rows.forEach { currentGroup ->
            currentGroup.setOnCheckedChangeListener { group, checkedId ->
                if (checkedId != -1) {
                    rows.filter { it != group }.forEach { it.clearCheck() }
                }
            }
        }

        val confirm: Button = findViewById(R.id.confirm)
        confirm.setOnClickListener {
            // Buscamos cuál ID de RadioButton fue seleccionado
            val selectedId = rows.map { it.checkedRadioButtonId }.find { it != -1 }

            if (selectedId != null && selectedId != -1) {
                // 3. GUARDAR EL ASIENTO EN LA LISTA DE LA PELÍCULA
                pelicula?.seats?.add(Cliente("Nombre Cliente", "Tipo Pago", selectedId))
                
                Toast.makeText(this, "Ticket confirmed!", Toast.LENGTH_SHORT).show()
                finish() // Regresa automáticamente a la pantalla anterior
            } else {
                Toast.makeText(this, "Please select a seat", Toast.LENGTH_SHORT).show()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}