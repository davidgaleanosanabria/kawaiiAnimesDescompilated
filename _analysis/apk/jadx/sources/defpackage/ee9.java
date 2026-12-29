package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ee9 {
    public final String a;
    public final ge4 b;
    public final boolean c;

    public /* synthetic */ ee9(String str) {
        this(str, new be9((byte) 8));
    }

    public final String toString() {
        return ll7.n("AccessibilityKey: ", this.a);
    }

    public ee9(String str, ge4 ge4Var) {
        this.a = str;
        this.b = ge4Var;
    }

    public ee9(String str, int i) {
        this(str);
        this.c = true;
    }

    public ee9(String str, boolean z, ge4 ge4Var) {
        this(str, ge4Var);
        this.c = z;
    }
}
