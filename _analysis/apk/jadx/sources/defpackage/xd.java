package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xd {
    public static final xd c;
    public static final xd d;
    public static final xd e;
    public static final xd f;
    public static final xd g;
    public static final xd h;
    public static final xd i;
    public static final xd j;
    public static final xd k;
    public final /* synthetic */ byte a;
    public final String b;

    static {
        byte b = 0;
        c = new xd("TINK", b);
        d = new xd("CRUNCHY", b);
        e = new xd("NO_PREFIX", b);
        byte b2 = 1;
        f = new xd("NONE", b2);
        g = new xd("FULL", b2);
        byte b3 = 2;
        h = new xd("TINK", b3);
        i = new xd("CRUNCHY", b3);
        j = new xd("LEGACY", b3);
        k = new xd("NO_PREFIX", b3);
    }

    public /* synthetic */ xd(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public final String toString() {
        byte b = this.a;
        return this.b;
    }
}
