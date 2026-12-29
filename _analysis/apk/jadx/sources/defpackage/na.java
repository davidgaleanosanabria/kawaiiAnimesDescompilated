package defpackage;

import android.app.UiModeManager;
import android.os.Build;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class na {
    public final String a;
    public bg7 c;
    public long e = System.nanoTime();
    public int d = 1;
    public tpb b = new tpb(null);

    public na(String str) {
        this.a = str;
    }

    public void a(pyb pybVar, la laVar) {
        b(pybVar, laVar, null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0064  */
    public final void b(pyb pybVar, la laVar, JSONObject jSONObject) {
        char c;
        String str;
        String str2 = pybVar.h;
        JSONObject jSONObject2 = new JSONObject();
        vyb.b(jSONObject2, "environment", "app");
        vyb.b(jSONObject2, "adSessionType", (ma) laVar.I);
        JSONObject jSONObject3 = new JSONObject();
        vyb.b(jSONObject3, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        vyb.b(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        vyb.b(jSONObject3, "os", "Android");
        vyb.b(jSONObject2, "deviceInfo", jSONObject3);
        UiModeManager uiModeManager = ol.i;
        if (uiModeManager == null) {
            c = 3;
        } else {
            int currentModeType = uiModeManager.getCurrentModeType();
            if (currentModeType == 1) {
                c = 2;
            } else if (currentModeType == 4) {
                c = 1;
            } else {
                c = 3;
            }
        }
        if (c == 1) {
            str = "ctv";
        } else if (c == 2) {
            str = "mobile";
        } else {
            if (c != 3) {
                throw null;
            }
            str = "other";
        }
        vyb.b(jSONObject2, "deviceCategory", str);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        vyb.b(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        vyb.b(jSONObject4, "partnerName", "Unity3d");
        vyb.b(jSONObject4, "partnerVersion", "4.22.0");
        vyb.b(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        vyb.b(jSONObject5, "libraryVersion", "1.4.9-Unity3d");
        vyb.b(jSONObject5, "appId", czb.b.a.getApplicationContext().getPackageName());
        vyb.b(jSONObject2, "app", jSONObject5);
        String str3 = (String) laVar.E;
        if (str3 != null) {
            vyb.b(jSONObject2, "customReferenceData", str3);
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = Collections.unmodifiableList((ArrayList) laVar.G).iterator();
        if (it.hasNext()) {
            throw dl4.f(it);
        }
        fj4.I.e(e(), "startSession", str2, jSONObject2, jSONObject6, jSONObject);
    }

    public final void c(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        vyb.b(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        fj4.I.e(e(), "setLastActivity", jSONObject);
    }

    public void d() {
        this.b.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView e() {
        return (WebView) this.b.get();
    }

    public void f() {
    }
}
