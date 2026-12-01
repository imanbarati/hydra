package org.windscribe.hydra.android

import android.app.Activity
import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import android.widget.ScrollView
import android.widget.EditText
import android.view.ViewGroup

class MainActivity : Activity() {
    private lateinit var profileText: EditText
    private val vpnConsentRequest = 1001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(32,32,32,32) }
        layout.addView(TextView(this).apply { text = "Hydra · Android prototype"; textSize = 24f })
        layout.addView(TextView(this).apply {
            text = "Prototype only — no tunnel or traffic forwarding is implemented. Import profile text for UI testing."
            textSize = 16f
        })
        profileText = EditText(this).apply {
            hint = "Paste profile/config text here"
            minLines = 6
            gravity = 0x00800003
        }
        layout.addView(profileText, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
        layout.addView(Button(this).apply { text = "Import profile text"; setOnClickListener { importText() } })
        layout.addView(Button(this).apply {
            text = "Request Android VPN permission (placeholder)"
            setOnClickListener {
                val intent = VpnService.prepare(this@MainActivity)
                if (intent == null) showPrototypeNotice() else startActivityForResult(intent, vpnConsentRequest)
            }
        })
        setContentView(ScrollView(this).apply { addView(layout) })
    }

    private fun importText() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE); type = "text/*"
        }
        startActivityForResult(intent, 1002)
    }

    @Deprecated("Legacy result callback used for this prototype")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1002 && resultCode == RESULT_OK) {
            data?.data?.let { uri ->
                contentResolver.openInputStream(uri)?.bufferedReader()?.use { profileText.setText(it.readText()) }
            }
        } else if (requestCode == vpnConsentRequest && resultCode == RESULT_OK) showPrototypeNotice()
    }

    private fun showPrototypeNotice() {
        Toast.makeText(this, "Permission flow demo only. No VPN tunnel is implemented.", Toast.LENGTH_LONG).show()
    }
}
