package com.storm.lws;

import android.os.Bundle;
import android.view.View;
import android.webkit.URLUtil;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.net.URL;

public class WebActivity extends AppCompatActivity {
    EditText edtUrl;
    Button btnGo;
    WebView wbVWeb;
    WebSettings webSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web);
        edtUrl = findViewById(R.id.edtUrl);
        btnGo = findViewById(R.id.btnGo);
        wbVWeb = findViewById(R.id.wbVWeb);
        webSettings = wbVWeb.getSettings();
        webSettings.setJavaScriptEnabled(true);
        wbVWeb.setWebViewClient(new WebViewClient());

        btnGo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(!edtUrl.getText().toString().isEmpty()) {
                    wbVWeb.loadUrl(checkURL(edtUrl.getText().toString()));
                }
            }
        });
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if(wbVWeb.canGoBack()){
                    wbVWeb.goBack();
                }else{
                    finish();
                }
            }
        });
    }
    private String checkURL(String url){
        if(URLUtil.isHttpsUrl(url)) return url;
        return URLUtil.isHttpUrl(url) ? "https://"+ url.trim().substring(7)
                : "https://"+url.trim();
    }

}