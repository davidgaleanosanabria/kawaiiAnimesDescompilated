package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class q09 implements r09 {
    public final LinkedHashMap a;
    public final l09 b;
    public final c19 c;
    public final LinkedHashMap d;

    public q09(LinkedHashMap linkedHashMap, l09 l09Var, c19 c19Var, LinkedHashMap linkedHashMap2) {
        this.a = linkedHashMap;
        this.b = l09Var;
        this.c = c19Var;
        this.d = linkedHashMap2;
    }

    public final c19 a(qx4 qx4Var) {
        qx4Var.getClass();
        LinkedHashMap linkedHashMap = this.d;
        c19 c19Var = (c19) linkedHashMap.get(qx4Var);
        if (c19Var != null) {
            return c19Var;
        }
        if (this.b.W.isEmpty() || !linkedHashMap.isEmpty()) {
            return null;
        }
        return this.c;
    }
}
