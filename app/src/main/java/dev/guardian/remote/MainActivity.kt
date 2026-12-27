package dev.guardian.remote

import android.app.Activity
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import dev.guardian.remote.capture.ScreenCaptureService
import java.security.SecureRandom

class MainActivity : Activity() {
    private lateinit var status: TextView
    private val captureRequest = 4101
    private val fileRequest = 4102

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 28)
        }
        val scroll = ScrollView(this).apply { addView(page) }
        page.addView(TextView(this).apply {
            text = "GUARDIAN"
            textSize = 30f
            gravity = Gravity.CENTER
        })
        page.addView(TextView(this).apply {
            text = "Assistência remota Android"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 24)
        })
        status = TextView(this).apply {
            text = "Estado: sem sessão remota"
            textSize = 15f
            setPadding(0, 8, 0, 20)
        }
        page.addView(status)
        page.addView(section("1 · Preparar assistência"))
        page.addView(action("Gerar código temporário local") {
            val pin = (SecureRandom().nextInt(900000) + 100000).toString()
            status.text = "Código local: $pin · não publicado num servidor"
            Toast.makeText(this, "Código local de demonstração; ainda não emparelha pela Internet.", Toast.LENGTH_LONG).show()
        })
        page.addView(action("Partilhar ecrã (com autorização Android)") {
            val manager = getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
            startActivityForResult(manager.createScreenCaptureIntent(), captureRequest)
        })
        page.addView(action("Parar partilha de ecrã") {
            stopService(Intent(this, ScreenCaptureService::class.java))
            status.text = "Estado: captura parada"
        })
        page.addView(section("2 · Controlo remoto"))
        page.addView(action("Abrir definições de Acessibilidade") {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        })
        page.addView(TextView(this).apply {
            text = "O controlo remoto requer uma sessão autenticada e ativação manual do serviço pelo proprietário."
            textSize = 13f
            setPadding(0, 4, 0, 16)
        })
        page.addView(section("3 · Ficheiros"))
        page.addView(action("Escolher ficheiro") {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "*/*"
            }
            startActivityForResult(intent, fileRequest)
        })
        page.addView(TextView(this).apply {
            text = "O seletor Android limita o acesso ao ficheiro escolhido. A transferência remota será ligada ao motor remoto."
            textSize = 13f
            setPadding(0, 4, 0, 16)
        })
        page.addView(section("Privacidade"))
        page.addView(TextView(this).apply {
            text = "Sem captura escondida. O Android pede autorização explícita para partilhar o ecrã. A partilha pode ser interrompida a qualquer momento."
            textSize = 13f
        })
        setContentView(scroll)
    }

    private fun section(value: String) = TextView(this).apply {
        text = value
        textSize = 18f
        setPadding(0, 18, 0, 8)
    }

    private fun action(label: String, onClick: () -> Unit) = Button(this).apply {
        text = label
        setOnClickListener { onClick() }
    }

    @Deprecated("Deprecated in Android API; retained for broad IDE compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        when (requestCode) {
            captureRequest -> {
                if (resultCode == RESULT_OK && data != null) {
                    val service = Intent(this, ScreenCaptureService::class.java).apply {
                        putExtra(ScreenCaptureService.EXTRA_RESULT_CODE, resultCode)
                        putExtra(ScreenCaptureService.EXTRA_RESULT_DATA, data)
                    }
                    ContextCompat.startForegroundService(this, service)
                    status.text = "Estado: captura autorizada e ativa neste dispositivo"
                } else status.text = "Estado: autorização recusada"
            }
            fileRequest -> {
                val uri: Uri? = data?.data
                if (uri != null) {
                    status.text = "Ficheiro selecionado: " + (uri.lastPathSegment ?: "documento") + " · ainda não enviado"
                }
            }
        }
    }
}