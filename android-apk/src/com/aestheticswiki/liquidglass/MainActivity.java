package com.aestheticswiki.liquidglass;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.parseColor("#07070d"));
        getWindow().setNavigationBarColor(Color.parseColor("#07070d"));

        webView = new WebView(this);
        webView.setBackgroundColor(Color.parseColor("#07070d"));

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                String host = uri.getHost();
                if (host != null && host.contains("aesthetics.fandom.com")) {
                    // Open Aesthetics Wiki articles directly inside the app
                    return false;
                }
                String scheme = uri.getScheme();
                if ("http".equals(scheme) || "https".equals(scheme)) {
                    Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                    startActivity(intent);
                    return true;
                }
                return false;
            }
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                if (url != null && url.contains("aesthetics.fandom.com")) {
                    String css =
                        "html, body, .mw-page-container, .page, .page__main, .main-container { " +
                        "  background: #0a0a14 !important; color: #eef0f6 !important; font-family: -apple-system, Roboto, sans-serif !important; } " +
                        "body { padding-top: 28px !important; } " +
                        "a { color: #a78bfa !important; } " +
                        ".portable-infobox, .pi-item, .pi-data, .pi-group, .mw-parser-output table { " +
                        "  background: rgba(255,255,255,0.06) !important; color: #eef0f6 !important; " +
                        "  border: 1px solid rgba(255,255,255,0.14) !important; border-radius: 16px !important; } " +
                        ".portable-infobox .pi-title, .portable-infobox .pi-header { " +
                        "  background: rgba(167,139,250,0.18) !important; color: #fff !important; border-radius: 12px !important; } " +
                        "img { border-radius: 14px !important; } " +
                        ".fandom-sticky-header, .global-navigation, .mobile-global-navigation, .global-explore-navigation, " +
                        ".top_leaderboard, .ad-slot, .gpt-ad, [id*='google_ads'], [class*='ad-slot'], [class*='Ad'], " +
                        "#featured-video__player, .featured-video, .jwplayer, .video-player, .fandom-video, " +
                        ".bottom-ads-container, .page-side-tools, .page-footer, .global-footer, .notifications-placeholder, " +
                        ".mobile-sticky-nav, .mobile-top-bar, .smartbanner, [data-tracking*='ad'] { " +
                        "  display: none !important; visibility: hidden !important; height: 0 !important; max-height: 0 !important; overflow: hidden !important; }";
                    String js = "(function(){var s=document.createElement('style');s.innerHTML=\"" + css.replace("\"", "\\\"") + "\";document.head.appendChild(s);})();";
                    view.evaluateJavascript(js, null);
                }
            }
        });

        setContentView(webView);
        webView.loadUrl("file:///android_asset/index.html");
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
