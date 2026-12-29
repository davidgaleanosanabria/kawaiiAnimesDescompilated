package defpackage;

import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class js0 implements of7 {
    public static final js0 a = new js0();
    public static final xy3 b = xy3.a(MediationMetaData.KEY_NAME);
    public static final xy3 c = xy3.a("importance");
    public static final xy3 d = xy3.a("frames");

    @Override // defpackage.tm3
    public final void a(Object obj, Object obj2) {
        zm2 zm2Var = (zm2) obj;
        pf7 pf7Var = (pf7) obj2;
        pf7Var.a(b, ((su0) zm2Var).a);
        su0 su0Var = (su0) zm2Var;
        pf7Var.e(c, su0Var.b);
        pf7Var.a(d, su0Var.c);
    }
}
