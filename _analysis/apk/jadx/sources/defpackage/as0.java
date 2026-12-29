package defpackage;

import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class as0 implements of7 {
    public static final as0 a = new as0();
    public static final xy3 b = xy3.a("identifier");
    public static final xy3 c = xy3.a(MediationMetaData.KEY_VERSION);
    public static final xy3 d = xy3.a("displayVersion");
    public static final xy3 e = xy3.a("organization");
    public static final xy3 f = xy3.a("installationUuid");
    public static final xy3 g = xy3.a("developmentPlatform");
    public static final xy3 h = xy3.a("developmentPlatformVersion");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        tm2 tm2Var = (tm2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, ((gu0) tm2Var).a);
        gu0 gu0Var = (gu0) tm2Var;
        pf7Var.a(c, gu0Var.b);
        pf7Var.a(d, gu0Var.c);
        pf7Var.a(e, null);
        pf7Var.a(f, gu0Var.d);
        pf7Var.a(g, gu0Var.e);
        pf7Var.a(h, gu0Var.f);
    }
}
