package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p81 {
    public final /* synthetic */ byte D = 0;
    public int E;

    public p81(int i) {
        this.E = i;
    }

    public static String b(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public final void a(int i) {
        this.E |= i;
    }

    public final boolean c(int i) {
        return (this.E & i) == i;
    }

    public String toString() {
        switch (this.D) {
            case 1:
                return b(this.E);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ p81() {
    }
}
