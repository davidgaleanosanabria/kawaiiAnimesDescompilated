package defpackage;

import android.os.Handler;
import android.webkit.WebView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class syb extends na {
    public WebView f;
    public Long g;
    public final Map h;

    public syb(String str, Map map) {
        super(str);
        this.g = null;
        this.h = map;
    }

    @Override // defpackage.na
    public final void a(pyb pybVar, la laVar) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = Collections.unmodifiableMap((HashMap) laVar.H);
        Iterator it = mapUnmodifiableMap.keySet().iterator();
        if (!it.hasNext()) {
            b(pybVar, laVar, jSONObject);
        } else {
            mapUnmodifiableMap.get((String) it.next()).getClass();
            rj6.h();
        }
    }

    @Override // defpackage.na
    public final void d() {
        super.d();
        new Handler().postDelayed(new cc6(this), Math.max(4000 - (this.g == null ? 4000L : (System.nanoTime() - this.g.longValue()) / 1000000), 2000L));
        this.f = null;
    }

    @Override // defpackage.na
    public final void f() {
        WebView webView = new WebView(czb.b.a);
        this.f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f.getSettings().setAllowContentAccess(false);
        this.f.getSettings().setAllowFileAccess(false);
        this.f.setWebViewClient(new qyb(this));
        this.b = new tpb(this.f);
        Map map = this.h;
        Iterator it = map.keySet().iterator();
        if (!it.hasNext()) {
            this.g = Long.valueOf(System.nanoTime());
        } else {
            map.get((String) it.next()).getClass();
            rj6.h();
        }
    }
}
