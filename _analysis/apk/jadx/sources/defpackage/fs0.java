package defpackage;

import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fs0 implements of7 {
    public static final fs0 a = new fs0();
    public static final xy3 b = xy3.a("baseAddress");
    public static final xy3 c = xy3.a("size");
    public static final xy3 d = xy3.a(MediationMetaData.KEY_NAME);
    public static final xy3 e = xy3.a("uuid");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        vm2 vm2Var = (vm2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.g(b, ((pu0) vm2Var).a);
        pu0 pu0Var = (pu0) vm2Var;
        pf7Var.g(c, pu0Var.b);
        pf7Var.a(d, pu0Var.c);
        String str = pu0Var.d;
        pf7Var.a(e, str != null ? str.getBytes(mn2.a) : null);
    }
}
