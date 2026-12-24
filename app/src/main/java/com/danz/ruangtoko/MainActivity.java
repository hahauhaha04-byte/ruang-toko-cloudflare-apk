package com.danz.ruangtoko;
import android.app.Activity;import android.os.Bundle;import android.webkit.*;
public class MainActivity extends Activity{
  WebView w;
  protected void onCreate(Bundle b){super.onCreate(b);w=new WebView(this);
    WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);
    w.setWebViewClient(new WebViewClient());
    w.setWebChromeClient(new WebChromeClient());
    setContentView(w);
    if(b==null)w.loadUrl("https://ruang-toko.danzqkun99.workers.dev");else w.restoreState(b);}
  protected void onSaveInstanceState(Bundle b){super.onSaveInstanceState(b);w.saveState(b);}
  public void onBackPressed(){if(w.canGoBack())w.goBack();else super.onBackPressed();}
}
