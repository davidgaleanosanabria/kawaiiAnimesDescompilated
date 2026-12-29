package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class wp1 {
    private final aj0 arrays = new aj0();
    private int charsTotal;

    public final void releaseImpl(char[] cArr) {
        cArr.getClass();
        synchronized (this) {
            if (this.charsTotal + cArr.length < lj0.MAX_CHARS_IN_POOL) {
                this.charsTotal += cArr.length;
                this.arrays.addLast(cArr);
            }
        }
    }

    public final char[] take(int i) {
        char[] cArr;
        synchronized (this) {
            aj0 aj0Var = this.arrays;
            cArr = null;
            char[] cArr2 = (char[]) (aj0Var.isEmpty() ? null : aj0Var.removeLast());
            if (cArr2 != null) {
                this.charsTotal -= cArr2.length;
                cArr = cArr2;
            }
        }
        return cArr == null ? new char[i] : cArr;
    }
}
