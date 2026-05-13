package br.unisanta.appfirebase.dev

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.firestore.firestore

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val db = Firebase.firestore
        val registro = Timestamp.now()
        val produto = hashMapOf(
            "codigo" to 2000,
            "nome" to "Celular",
            "preco" to 3850.30,
            "registro" to registro
        )

        db.collection("produtos").document("produto2")
            .set(produto).addOnSuccessListener { Log.i("CADASTRO", "SUCESSO!") }
            .addOnFailureListener{ Log.i("CADASTRO", "FALHA")}
    }
}