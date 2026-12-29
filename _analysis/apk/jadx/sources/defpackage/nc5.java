package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nc5 {
    public final int a;
    public final int b;
    public final l36 c;

    public nc5(int i, int i2, l36 l36Var) {
        this.a = i;
        this.b = i2;
        this.c = l36Var;
        if (i < 0) {
            p75.a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        p75.a("size should be > 0");
    }
}
