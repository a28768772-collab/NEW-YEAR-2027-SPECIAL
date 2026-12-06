package com.newyear2027.special

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.content.Intent
import android.view.ViewGroup
import android.widget.LinearLayout

import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.MobileAds

class MainActivity : Activity() {

    private lateinit var webView: WebView
    private var adView: AdView? = null

    private val websiteUrl =
        "https://a28768772-collab.github.io/NEW-YEAR-2027-SPECIAL/"

    // Your AdMob IDs
    private val liveBannerId =
        "ca-app-pub-3019064938141552/2207872574"

    // Google test banner ID
    private val testBannerId =
        "ca-app-pub-3940256099942544/9214589741"

    // Keep true while testing
    private val useTestAds = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val mainLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        webView = WebView(this)

        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
        }

        webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val uri = request?.url ?: return false

                if (uri.host == "wa.me" ||
                    uri.host == "api.whatsapp.com") {
                    startActivity(
                        Intent(Intent.ACTION_VIEW, uri)
                    )
                    return true
                }

                return false
            }
        }

        webView.webChromeClient = WebChromeClient()
        webView.loadUrl(websiteUrl)

        mainLayout.addView(
            webView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(mainLayout)

        MobileAds.initialize(this) {
            runOnUiThread {
                loadBannerAd(mainLayout)
            }
        }
    }

    private fun loadBannerAd(layout: LinearLayout) {
        val banner = AdView(this)

        banner.adUnitId =
            if (useTestAds) testBannerId else liveBannerId

        val width = (
            resources.displayMetrics.widthPixels /
            resources.displayMetrics.density
        ).toInt()

        banner.setAdSize(
            AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(
                this, width
            )
        )

        adView = banner

        layout.addView(
            banner,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        banner.loadAd(AdRequest.Builder().build())
    }

    override fun onBackPressed() {
        if (::webView.isInitialized && webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        adView?.destroy()
        webView.destroy()
        super.onDestroy()
    }
}
