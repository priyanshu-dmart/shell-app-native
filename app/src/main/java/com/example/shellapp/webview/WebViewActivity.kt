//package com.example.shellapp.webview
//
//import android.os.Bundle
//import android.webkit.WebView
//import android.webkit.WebViewClient
//import androidx.appcompat.app.AppCompatActivity
//import com.example.shellapp.R
//
//class WebViewActivity : AppCompatActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_webview)
//
//        val webView: WebView = findViewById(R.id.webView)
//        val url = intent.getStringExtra("url") ?: "https://example.com"
//
//        webView.settings.javaScriptEnabled = true
//        webView.webViewClient = WebViewClient()
//        webView.addJavascriptInterface(WebAppInterface(this), "Android")
//        webView.loadUrl(url)
//    }
//}


package com.example.shellapp.webview

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class WebViewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Create a LinearLayout to hold the WebView
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        // Create a WebView instance
        val webView = WebView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT
            )
            settings.javaScriptEnabled = true
            webViewClient = WebViewClient()  // Set the WebView client to handle links in the WebView
            addJavascriptInterface(WebAppInterface(this@WebViewActivity), "Android") // Add JS interface
        }

        // Get the URL from the intent (or set a default one)
        val url = intent.getStringExtra("url") ?: "https://example.com"
        webView.loadUrl(url)

        // Add WebView to the layout
        layout.addView(webView)

        // Set the layout as the content view
        setContentView(layout)
    }
}
