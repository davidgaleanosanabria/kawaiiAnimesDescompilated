package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jh {
    public Object a;
    public Object b;
    public float c = Float.NaN;
    public final /* synthetic */ kh d;

    public jh(kh khVar) {
        this.d = khVar;
    }

    public final void a(float f, float f2) {
        kh khVar = this.d;
        sp7 sp7Var = khVar.g;
        op7 op7Var = khVar.j;
        float fG = op7Var.g();
        op7Var.i(f);
        khVar.k.i(f2);
        if (Float.isNaN(fG)) {
            return;
        }
        boolean z = f >= fG;
        if (op7Var.g() == khVar.c().f(sp7Var.getValue())) {
            Object objB = khVar.c().b(op7Var.g() + (z ? 1.0f : -1.0f), z);
            if (objB == null) {
                objB = sp7Var.getValue();
            }
            if (z) {
                this.a = sp7Var.getValue();
                this.b = objB;
            } else {
                this.a = objB;
                this.b = sp7Var.getValue();
            }
        } else {
            Object objB2 = khVar.c().b(op7Var.g(), false);
            if (objB2 == null) {
                objB2 = sp7Var.getValue();
            }
            Object objB3 = khVar.c().b(op7Var.g(), true);
            if (objB3 == null) {
                objB3 = sp7Var.getValue();
            }
            this.a = objB2;
            this.b = objB3;
        }
        mu2 mu2VarC = khVar.c();
        Object obj = this.a;
        obj.getClass();
        float f3 = mu2VarC.f(obj);
        mu2 mu2VarC2 = khVar.c();
        Object obj2 = this.b;
        obj2.getClass();
        this.c = Math.abs(f3 - mu2VarC2.f(obj2));
        if (Math.abs(op7Var.g() - khVar.c().f(sp7Var.getValue())) >= this.c / 2.0f) {
            Object value = z ? this.b : this.a;
            if (value == null) {
                value = sp7Var.getValue();
            }
            if (((Boolean) khVar.a.invoke(value)).booleanValue()) {
                sp7Var.setValue(value);
            }
        }
    }
}
