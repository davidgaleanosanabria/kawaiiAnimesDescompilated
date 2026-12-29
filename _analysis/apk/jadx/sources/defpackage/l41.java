package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class l41 implements nx3 {
    public final /* synthetic */ byte a;
    public final vq9 b;

    public l41(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new vq9(35152, 2, "image/png");
                break;
            default:
                this.b = new vq9(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // defpackage.nx3
    public final void g(px3 px3Var) {
        byte b = this.a;
        vq9 vq9Var = this.b;
        switch (b) {
            case 0:
                vq9Var.g(px3Var);
                break;
            default:
                vq9Var.g(px3Var);
                break;
        }
    }

    @Override // defpackage.nx3
    public final boolean h(ox3 ox3Var) {
        byte b = this.a;
        vq9 vq9Var = this.b;
        switch (b) {
            case 0:
                break;
        }
        return vq9Var.h(ox3Var);
    }

    @Override // defpackage.nx3
    public final int i(ox3 ox3Var, ty tyVar) {
        byte b = this.a;
        vq9 vq9Var = this.b;
        switch (b) {
            case 0:
                break;
        }
        return vq9Var.i(ox3Var, tyVar);
    }

    @Override // defpackage.nx3
    public final void j(long j, long j2) {
        byte b = this.a;
        vq9 vq9Var = this.b;
        switch (b) {
            case 0:
                vq9Var.j(j, j2);
                break;
            default:
                vq9Var.j(j, j2);
                break;
        }
    }

    @Override // defpackage.nx3
    public final void release() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
