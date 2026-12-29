package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dyc {
    public static final dyc c;
    public static final dyc d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (kyc.I) {
            d = null;
            c = null;
        } else {
            d = new dyc(false, null);
            c = new dyc(true, null);
        }
    }

    public dyc(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
