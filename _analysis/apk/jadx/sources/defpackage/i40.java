package defpackage;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i40 extends WebViewClient {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ w62 b;

    public i40(AtomicReference atomicReference, w62 w62Var) {
        this.a = atomicReference;
        this.b = w62Var;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        webView.getClass();
        webResourceRequest.getClass();
        webResourceError.getClass();
        if (webResourceRequest.isForMainFrame()) {
            String string = webResourceError.getDescription().toString();
            this.a.set(string);
            this.b.t0(new RuntimeException(string));
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        webView.getClass();
        renderProcessGoneDetail.getClass();
        this.a.set("render_process_gone");
        this.b.t0(new RuntimeException("render_process_gone"));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        webView.getClass();
        str.getClass();
        str2.getClass();
        this.a.set(str);
        this.b.t0(new RuntimeException(str));
    }
}
