package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {
    public static final t0 c;
    public static final t0 d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (k1.G) {
            d = null;
            c = null;
        } else {
            d = new t0(false, null);
            c = new t0(true, null);
        }
    }

    public t0(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
