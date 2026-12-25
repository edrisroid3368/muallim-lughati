package com.idris.muallimlughati;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
  @Override
  public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    final WebView web = getBridge().getWebView();
    WebSettings settings = web.getSettings();
    // واجهة ثابتة المقاس: لا تكبير ولا تصغير مثل صفحات الويب
    settings.setSupportZoom(false);
    settings.setBuiltInZoomControls(false);
    settings.setDisplayZoomControls(false);
    settings.setTextZoom(100);
  }
}
