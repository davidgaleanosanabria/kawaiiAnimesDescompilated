package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {
    public static final s0 c;
    public static final s0 d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (p1.H) {
            d = null;
            c = null;
        } else {
            d = new s0(false, null);
            c = new s0(true, null);
        }
    }

    public s0(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
