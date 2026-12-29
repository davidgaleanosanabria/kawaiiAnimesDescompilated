package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uu8 implements Runnable {
    public final /* synthetic */ byte D;
    public final /* synthetic */ vu8 E;

    public /* synthetic */ uu8(vu8 vu8Var, byte b) {
        this.D = b;
        this.E = vu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        vu8 vu8Var = this.E;
        switch (b) {
            case 0:
                lu5 lu5Var = vu8Var.c;
                if (((vu8) lu5Var.h) != null) {
                    lu5Var.a();
                }
                break;
            default:
                lu5 lu5Var2 = vu8Var.c;
                if (((vu8) lu5Var2.h) != null && (lu5Var2.b & 3) != 0) {
                    lu5Var2.a();
                    break;
                }
                break;
        }
    }
}
