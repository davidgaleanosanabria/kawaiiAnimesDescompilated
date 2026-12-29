package defpackage;

import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class is0 implements of7 {
    public static final is0 a = new is0();
    public static final xy3 b = xy3.a(MediationMetaData.KEY_NAME);
    public static final xy3 c = xy3.a("code");
    public static final xy3 d = xy3.a("address");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        xm2 xm2Var = (xm2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, ((ru0) xm2Var).a);
        ru0 ru0Var = (ru0) xm2Var;
        pf7Var.a(c, ru0Var.b);
        pf7Var.g(d, ru0Var.c);
    }
}
