package org.windscribe.hydra.android

import android.net.VpnService
import android.content.Intent

/** Placeholder only. No TUN device is created and no packets are handled. */
class HydraVpnService : VpnService() {
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int = START_NOT_STICKY
}
