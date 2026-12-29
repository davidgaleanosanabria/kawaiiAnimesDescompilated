package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class g27 extends gk6 implements pm5 {
    public final vs7 G;
    public Object H;

    public g27(vs7 vs7Var, Object obj, Object obj2) {
        super(obj, obj2, (byte) 0);
        this.G = vs7Var;
        this.H = obj2;
    }

    @Override // defpackage.gk6, java.util.Map.Entry
    public final Object getValue() {
        return this.H;
    }

    @Override // defpackage.gk6, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.H;
        this.H = obj;
        ts7 ts7Var = (ts7) this.G.E;
        ss7 ss7Var = ts7Var.G;
        Object obj3 = this.E;
        if (!ss7Var.containsKey(obj3)) {
            return obj2;
        }
        boolean z = ts7Var.F;
        if (!z) {
            ss7Var.put(obj3, obj);
        } else {
            if (!z) {
                l24.f();
                return null;
            }
            fxa fxaVar = ts7Var.D[ts7Var.E];
            Object obj4 = fxaVar.D[fxaVar.F];
            ss7Var.put(obj3, obj);
            ts7Var.c(obj4 != null ? obj4.hashCode() : 0, ss7Var.F, obj4, 0);
        }
        ts7Var.J = ss7Var.H;
        return obj2;
    }
}
