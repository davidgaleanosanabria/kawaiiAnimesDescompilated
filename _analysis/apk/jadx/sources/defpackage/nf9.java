package defpackage;

import java.util.Map;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class nf9 extends eg9 {
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;
    public final Map e;
    public final boolean f;

    public nf9(Map map, Map map2, Map map3, Map map4, Map map5, boolean z) {
        this.a = map;
        this.b = map2;
        this.c = map3;
        this.d = map4;
        this.e = map5;
        this.f = z;
    }

    @Override // defpackage.eg9
    public final void a(gg9 gg9Var) {
        for (Map.Entry entry : this.a.entrySet()) {
            ql5 ql5Var = (ql5) entry.getKey();
            lj2 lj2Var = (lj2) entry.getValue();
            if (lj2Var instanceof jj2) {
                ql5Var.getClass();
                gg9Var.contextual(ql5Var, ((jj2) lj2Var).a);
            } else {
                if (!(lj2Var instanceof kj2)) {
                    z02.a();
                    return;
                }
                gg9Var.contextual(ql5Var, ((kj2) lj2Var).a);
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            ql5 ql5Var2 = (ql5) entry2.getKey();
            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                ql5 ql5Var3 = (ql5) entry3.getKey();
                KSerializer kSerializer = (KSerializer) entry3.getValue();
                ql5Var2.getClass();
                ql5Var3.getClass();
                kSerializer.getClass();
                gg9Var.polymorphic(ql5Var2, ql5Var3, kSerializer);
            }
        }
        for (Map.Entry entry4 : this.c.entrySet()) {
            ql5 ql5Var4 = (ql5) entry4.getKey();
            vd4 vd4Var = (vd4) entry4.getValue();
            ql5Var4.getClass();
            vd4Var.getClass();
            t6b.g(1, vd4Var);
            gg9Var.polymorphicDefaultSerializer(ql5Var4, vd4Var);
        }
        for (Map.Entry entry5 : this.e.entrySet()) {
            ql5 ql5Var5 = (ql5) entry5.getKey();
            vd4 vd4Var2 = (vd4) entry5.getValue();
            ql5Var5.getClass();
            vd4Var2.getClass();
            t6b.g(1, vd4Var2);
            gg9Var.polymorphicDefaultDeserializer(ql5Var5, vd4Var2);
        }
    }
}
