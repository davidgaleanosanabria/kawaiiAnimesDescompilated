package defpackage;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class qyb extends WebViewClient {
    public final /* synthetic */ syb a;

    public qyb(syb sybVar) {
        this.a = sybVar;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        renderProcessGoneDetail.toString();
        Objects.toString(webView);
        syb sybVar = this.a;
        if (sybVar.e() == webView) {
            sybVar.b = new tpb(null);
        }
        webView.destroy();
        return true;
    }
}
