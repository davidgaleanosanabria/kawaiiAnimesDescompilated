package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class z62 implements mj2 {
    public static final z62 E = new z62(0);
    public static final z62 F = new z62(1);
    public final /* synthetic */ byte D;

    public /* synthetic */ z62(byte b) {
        this.D = b;
    }

    @Override // defpackage.mj2
    public final xk2 getContext() {
        byte b = this.D;
        fm3 fm3Var = fm3.D;
        switch (b) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            case 1:
            default:
                return fm3Var;
        }
    }

    @Override // defpackage.mj2
    public final void resumeWith(Object obj) {
        switch (this.D) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            case 1:
            default:
                return;
        }
    }

    public final String toString() {
        switch (this.D) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void b(Object obj) {
    }

    private final void c(Object obj) {
    }
}
