package com.animia.mvp.data.device

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.animia.mvp.domain.port.NetworkStatus

/** Adaptateur : le téléphone a-t-il un accès à internet en ce moment ? */
class AndroidNetworkStatus(context: Context) : NetworkStatus {

    private val connectivity = context.getSystemService(ConnectivityManager::class.java)

    override fun isOnline(): Boolean {
        val capabilities = connectivity?.getNetworkCapabilities(connectivity.activeNetwork) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}
