package dev.guardian.remote

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.core.content.ContextCompat
import dev.guardian.remote.capture.ScreenCaptureService

class MainActivity : Activity() {
    private lateinit var status: TextView
    private lateinit var permissionStatus: TextView

    companion object {
        private const val CAPTURE_REQUEST = 4101
        private const val FILE_REQUEST = 4102
        private const val NOTIFICATION_REQUEST = 4103
    }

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
            text = "Assistência familiar e remota"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 20)
        })

        page.addView(section("Configuração inicial"))
        page.addView(TextView(this).apply {
            text = "Um único botão inicia a configuração. O Android apresenta os pedidos oficiais necessários; a pessoa que utiliza este telemóvel confirma cada autorização. Não existe autorização universal silenciosa."
            textSize = 14f
            setPadding(0, 4, 0, 12)
        })
        page.addView(action("Configurar GUARDIAN · autorizar e preparar") {
            beginSetup()
        })

        permissionStatus = TextView(this).apply {
            textSize = 13f
            setPadding(0, 12, 0, 16)
        }
        page.addView(permissionStatus)

        page.addView(section("Estado da sessão"))
        status = TextView(this).apply {
            text = "Sem partilha de ecrã ativa."
            textSize = 15f
            setPadding(0, 4, 0, 12)
        }
        page.addView(status)

        page.addView(action("Partilhar ecrã nesta sessão") {
            requestScreenCapture()
        })
        page.addView(action("Parar partilha de ecrã") {
            stopService(Intent(this, ScreenCaptureService::class.java))
            status.text = "Partilha parada neste dispositivo."
        })

        page.addView(section("Ficheiros"))
        page.addView(action("Escolher ficheiro") {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "*/*"
            }
            startActivityForResult(intent, FILE_REQUEST)
        })
        page.addView(TextView(this).apply {
            text = "O seletor do Android dá acesso apenas ao ficheiro escolhido. A transferência entre dispositivos ainda depende da integração do motor remoto."
            textSize = 13f
            setPadding(0, 4, 0, 16)
        })

        page.addView(section("O que falta"))
        page.addView(TextView(this).apply {
            text = "O motor de ligação RustDesk, o emparelhamento, o envio do ecrã, o controlo remoto e a transferência pela Internet ainda não estão integrados nesta versão. A ativação de Acessibilidade não é solicitada enquanto não existir uma função real que a utilize."
            textSize = 13f
        })

        page.addView(section("Privacidade e segurança"))
        page.addView(TextView(this).apply {
            text = "A partilha de ecrã exige confirmação do Android em cada nova sessão. Uma notificação persistente indica quando a captura está ativa. A pessoa no dispositivo pode parar a partilha a qualquer momento. Não há captura escondida nem recolha de mensagens."
            textSize = 13f
        })

        setContentView(scroll)
        refreshPermissionStatus()
    }

    private fun beginSetup() {
        if (Build.VERSION.SDK_INT >= 33 &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), NOTIFICATION_REQUEST)
        } else {
            refreshPermissionStatus()
            requestScreenCapture()
        }
    }

    private fun requestScreenCapture() {
        val manager = getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
        startActivityForResult(manager.createScreenCaptureIntent(), CAPTURE_REQUEST)
    }

    private fun refreshPermissionStatus() {
        val notification = if (Build.VERSION.SDK_INT < 33 ||
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
        ) "Notificações: autorizadas" else "Notificações: por autorizar"
        permissionStatus.text = "$notification\nPartilha de ecrã: o Android pede consentimento em cada sessão.\nFicheiros: acesso apenas aos documentos escolhidos."
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == NOTIFICATION_REQUEST) {
            refreshPermissionStatus()
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                requestScreenCapture()
            } else {
                status.text = "Configuração pausada: a autorização de notificações foi recusada. Pode tentar novamente."
            }
        }
    }

    @Deprecated("Deprecated in Android API; retained for broad IDE compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        when (requestCode) {
            CAPTURE_REQUEST -> {
                if (resultCode == RESULT_OK && data != null) {
                    val service = Intent(this, ScreenCaptureService::class.java).apply {
                        putExtra(ScreenCaptureService.EXTRA_RESULT_CODE, resultCode)
                        putExtra(ScreenCaptureService.EXTRA_RESULT_DATA, data)
                    }
                    ContextCompat.startForegroundService(this, service)
                    status.text = "Partilha autorizada e ativa neste dispositivo. A notificação GUARDIAN permanece visível."
                } else {
                    status.text = "Partilha não autorizada. Nenhuma captura foi iniciada."
                }
            }
            FILE_REQUEST -> {
                val uri: Uri? = data?.data
                if (uri != null) {
                    status.text = "Ficheiro selecionado: ${uri.lastPathSegment ?: "documento"} · ainda não transferido."
                }
            }
        }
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
}
