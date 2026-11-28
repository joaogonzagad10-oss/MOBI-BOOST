package com.mobiboost.app

import android.app.Activity
import android.app.ActivityManager
import android.os.Bundle
import android.os.Build
import android.os.Environment
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.content.Context
import android.os.StatFs
import org.json.JSONObject
import java.util.Locale

class MainActivity : Activity() {
    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        webView = WebView(this)
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.allowFileAccess = true
        webView.webViewClient = WebViewClient()
        webView.webChromeClient = WebChromeClient()
        webView.addJavascriptInterface(DeviceBridge(this), "MobiAndroid")
        setContentView(webView)
        webView.loadUrl("file:///android_asset/index.html")
    }

    override fun onBackPressed() {
        if (::webView.isInitialized && webView.canGoBack()) webView.goBack()
        else super.onBackPressed()
    }

    class DeviceBridge(private val context: Context) {
        @JavascriptInterface
        fun getDeviceInfo(): String {
            val out = JSONObject()
            try {
                val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
                val mi = ActivityManager.MemoryInfo()
                am.getMemoryInfo(mi)
                val stat = StatFs(Environment.getDataDirectory().path)
                val block = stat.blockSizeLong
                val totalStorage = stat.blockCountLong * block
                val freeStorage = stat.availableBlocksLong * block

                out.put("model", Build.MODEL ?: "Android")
                out.put("android", Build.VERSION.RELEASE ?: "desconhecido")
                out.put("sdk", Build.VERSION.SDK_INT)
                out.put("ramTotal", mi.totalMem)
                out.put("ramAvailable", mi.availMem)
                out.put("lowMemory", mi.lowMemory)
                out.put("storageTotal", totalStorage)
                out.put("storageFree", freeStorage)
                out.put("status", "ok")
            } catch (e: Exception) {
                out.put("status", "error")
                out.put("message", e.message ?: "Não foi possível ler os dados")
            }
            return out.toString()
        }

        @JavascriptInterface
        fun clearOwnWebCache(): String {
            // Limpa somente o cache interno desta tela WebView; não mexe no Minecraft
            // nem encerra aplicativos do usuário.
            return try {
                // A limpeza real da WebView é chamada pela interface principal.
                JSONObject().put("status", "ok")
                    .put("message", "Diagnóstico atualizado. Nenhum app externo foi encerrado.")
                    .toString()
            } catch (e: Exception) {
                JSONObject().put("status", "error").toString()
            }
        }
    }
}
