package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class lj7 {
    public static lj7 c;
    public volatile String a;
    public volatile boolean b;

    public static synchronized lj7 a() {
        lj7 lj7Var;
        lj7Var = c;
        if (lj7Var == null) {
            lj7Var = new lj7();
            lj7Var.a = null;
            lj7Var.b = false;
            c = lj7Var;
        }
        return lj7Var;
    }
}
