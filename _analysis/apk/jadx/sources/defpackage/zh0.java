package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class zh0 extends st7 {
    public static final yt7 K = new yt7("Before");
    public static final yt7 L = new yt7("Transform");
    public static final yt7 M = new yt7("After");
    public static final yt7 N = new yt7("Before");
    public static final yt7 O = new yt7("Transform");
    public static final yt7 P = new yt7("Render");
    public static final yt7 Q = new yt7("ContentEncoding");
    public static final yt7 R = new yt7("TransferEncoding");
    public static final yt7 S = new yt7("After");
    public static final yt7 T = new yt7("Engine");
    public final /* synthetic */ byte I;
    public final boolean J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh0(byte b, boolean z) {
        super(K, L, M);
        this.I = b;
        switch (b) {
            case 1:
                super(N, O, P, Q, R, S, T);
                this.J = z;
                break;
            default:
                this.J = z;
                break;
        }
    }

    @Override // defpackage.st7
    public final boolean h() {
        switch (this.I) {
            case 0:
                break;
        }
        return this.J;
    }
}
