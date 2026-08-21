package com.example.performance_test;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class WebviewActivity extends AppCompatActivity {
    private WebView m_webView;
    private WebSettings m_webSettings;
    private String m_strUrl = "https://begonia-design.com.tw/work/branding";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i("TimeLog","Third Start");
        setContentView(R.layout.activity_webview);
        m_webView = findViewById(R.id.webview);
        m_webSettings = m_webView.getSettings();
        m_webSettings.setJavaScriptEnabled(true);
        m_webView.loadUrl(m_strUrl);
        m_webView.setWebViewClient(new WebViewClient(){
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                //加上這行判斷是因為onPageFinished會被call兩次，但其中一次progress並不是100
                if (m_webView.getProgress() == 100)
                {
                    Log.i("TimeLog","Third End");
                }
            }
        });
    }
}