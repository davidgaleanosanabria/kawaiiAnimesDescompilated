package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sda {
    public ws8 a;
    public boolean b;
    public boolean c;
    public qy3[] d;
    public char e;

    public final h0c a() {
        boolean z = true;
        c6c.e("execute parameter required", this.a != null);
        if (!this.c) {
            qy3[] qy3VarArr = this.d;
            if (qy3VarArr == null || (qy3VarArr.length) == 0) {
                z = false;
                break;
            }
            for (qy3 qy3Var : qy3VarArr) {
                if (!qy3Var.G) {
                    z = false;
                    break;
                }
            }
            this.b = z;
        }
        return new h0c(this, this.d, this.b, this.e);
    }
}
