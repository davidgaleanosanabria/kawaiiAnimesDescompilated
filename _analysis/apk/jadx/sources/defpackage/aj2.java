package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class aj2 implements yz5 {
    public final ph0 D;
    public final sd4 E;
    public final rba F;

    public aj2(ph0 ph0Var, sd4 sd4Var) {
        ph0Var.getClass();
        this.D = ph0Var;
        this.E = sd4Var;
        this.F = new rba(sd4Var);
    }

    @Override // defpackage.yz5
    public final boolean a() {
        return this.F.a();
    }

    @Override // defpackage.yz5
    public final Object getValue() {
        rba rbaVar = this.F;
        if (!rbaVar.a()) {
            this.D.getClass();
            if (by1.b == null) {
                return this.E.invoke();
            }
        }
        return rbaVar.getValue();
    }
}
