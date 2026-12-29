package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gt0 implements of7 {
    public static final gt0 a = new gt0();
    public static final xy3 b = xy3.a("packageName");
    public static final xy3 c = xy3.a("versionName");
    public static final xy3 d = xy3.a("appBuildVersion");
    public static final xy3 e = xy3.a("deviceManufacturer");
    public static final xy3 f = xy3.a("currentProcessDetails");
    public static final xy3 g = xy3.a("appProcessDetails");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        gi giVar = (gi) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, giVar.a);
        pf7Var.a(c, giVar.b);
        pf7Var.a(d, giVar.c);
        pf7Var.a(e, Build.MANUFACTURER);
        pf7Var.a(f, giVar.d);
        pf7Var.a(g, giVar.e);
    }
}
