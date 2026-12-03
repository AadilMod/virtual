package p000;

import android.app.Activity;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: classes.dex */
public final class ev2 extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f3684a;

    public ev2(Activity activity) {
        this.f3684a = activity;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        webView.getClass();
        webResourceRequest.getClass();
        String string = webResourceRequest.getUrl().toString();
        string.getClass();
        if (!il2.m4153G(string, "http://", false) && !il2.m4153G(string, "https://", false)) {
            return true;
        }
        do0.m2317y(this.f3684a, string);
        return true;
    }
}
