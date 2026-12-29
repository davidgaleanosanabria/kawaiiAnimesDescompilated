package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class me9 {
    public static final pc b;
    public static final pc c;
    public static final pc d;
    public static final pc e;
    public static final int a = d3b.a0(100, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");
    public static final int f = d3b.a0(16, 12, "kotlinx.coroutines.semaphore.segmentSize");

    static {
        byte b2 = 6;
        b = new pc("PERMIT", b2);
        c = new pc("TAKEN", b2);
        d = new pc("BROKEN", b2);
        e = new pc("CANCELLED", b2);
    }
}
