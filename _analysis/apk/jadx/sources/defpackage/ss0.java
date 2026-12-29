package defpackage;

import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ss0 implements of7 {
    public static final ss0 a = new ss0();
    public static final xy3 b = xy3.a("platform");
    public static final xy3 c = xy3.a(MediationMetaData.KEY_VERSION);
    public static final xy3 d = xy3.a("buildVersion");
    public static final xy3 e = xy3.a("jailbroken");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        jn2 jn2Var = (jn2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.e(b, ((ev0) jn2Var).a);
        ev0 ev0Var = (ev0) jn2Var;
        pf7Var.a(c, ev0Var.b);
        pf7Var.a(d, ev0Var.c);
        pf7Var.d(e, ev0Var.d);
    }
}
