package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pi4 implements f1a {
    public final tda a;

    public pi4(tda tdaVar) {
        this.a = tdaVar;
    }

    @Override // defpackage.f1a
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // defpackage.f1a
    public final boolean b(zv0 zv0Var) {
        int i = zv0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.c(zv0Var.a);
        return true;
    }
}
