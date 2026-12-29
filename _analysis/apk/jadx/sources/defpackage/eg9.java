package defpackage;

import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eg9 {
    public static KSerializer b(eg9 eg9Var, ql5 ql5Var) {
        nf9 nf9Var = (nf9) eg9Var;
        nf9Var.getClass();
        ql5Var.getClass();
        lj2 lj2Var = (lj2) nf9Var.a.get(ql5Var);
        KSerializer kSerializerA = lj2Var != null ? lj2Var.a(im3.D) : null;
        if (kSerializerA instanceof KSerializer) {
            return kSerializerA;
        }
        return null;
    }

    public abstract void a(gg9 gg9Var);
}
