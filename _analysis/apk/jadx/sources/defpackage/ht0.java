package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ht0 implements of7 {
    public static final ht0 a = new ht0();
    public static final xy3 b = xy3.a("appId");
    public static final xy3 c = xy3.a("deviceModel");
    public static final xy3 d = xy3.a("sessionSdkVersion");
    public static final xy3 e = xy3.a("osVersion");
    public static final xy3 f = xy3.a("logEnvironment");
    public static final xy3 g = xy3.a("androidAppInfo");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        sh0 sh0Var = (sh0) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, sh0Var.a);
        pf7Var.a(c, Build.MODEL);
        pf7Var.a(d, "4.0.2");
        pf7Var.a(e, Build.VERSION.RELEASE);
        pf7Var.a(f, hf6.LOG_ENVIRONMENT_PROD);
        pf7Var.a(g, sh0Var.b);
    }
}
