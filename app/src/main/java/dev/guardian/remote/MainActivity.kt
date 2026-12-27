package dev.guardian.remote

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        val title = TextView(this).apply {
            text = "GUARDIAN"
            textSize = 30f
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "Assistência remota Android • versão 0.1.0"
            textSize = 15f
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 28)
        }
        val status = TextView(this).apply {
            text = "Estado: ainda não ligado a outro dispositivo"
            textSize = 14f
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 24)
        }
        val pairButton = Button(this).apply {
            text = "Emparelhar dispositivo"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Emparelhamento seguro será implementado no próximo marco.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
        val permissionsButton = Button(this).apply {
            text = "Ver permissões necessárias"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "A captura de ecrã exige consentimento; o controlo remoto exige ativação manual da Acessibilidade.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(pairButton)
        layout.addView(permissionsButton)
        setContentView(layout)
    }
}
