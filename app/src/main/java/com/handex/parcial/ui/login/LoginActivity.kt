package com.handex.parcial.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.handex.parcial.database.DBHelper
import com.handex.parcial.databinding.ActivityLoginBinding
import com.handex.parcial.ui.main.MainActivity
import com.handex.parcial.util.HashUtil

class LoginActivity : AppCompatActivity() {

    // `binding` permite acceder a las vistas del layout `activity_login.xml` de forma segura.
    private lateinit var binding: ActivityLoginBinding
    // `db` es la instancia del gestor de la base de datos.
    private lateinit var db: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater); setContentView(binding.root)

        // Se inicializa la base de datos.
        db = DBHelper(this)

        // Se asegura de que exista un usuario por defecto para poder iniciar sesión.
        val defaultEmail = "alan@gmail.com"
        val defaultPassHash = HashUtil.sha256("handex123")
        // CORRECCIÓN: Se usa el nuevo nombre del método.
        db.insertarUsuarioPorDefecto(defaultEmail, defaultPassHash)

        // Configura la acción que se ejecuta al hacer clic en el botón de login.
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text?.toString()?.trim().orEmpty()
            val pass = binding.etPass.text?.toString().orEmpty()

            // Valida que los campos no estén vacíos antes de continuar.
            if (email.isBlank() || pass.isBlank()) {
                Toast.makeText(this, "Completa email y contraseña", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Compara las credenciales con la base de datos usando un hash de la contraseña.
            val hash = HashUtil.sha256(pass)
            // CORRECCIÓN: Se usa el nuevo nombre del método.
            if (db.verificarUsuario(email, hash)) {
                // Si el login es exitoso, navega a la pantalla principal y cierra esta.
                Toast.makeText(this, "Bienvenido", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                // Si las credenciales son incorrectas, muestra un mensaje de error.
                Toast.makeText(this, "Usuario o contraseña incorrecta", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
