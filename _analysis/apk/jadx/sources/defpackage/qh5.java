package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class qh5 extends wp1 {
    public static final qh5 INSTANCE = new qh5();

    private qh5() {
    }

    public final void release(char[] cArr) {
        cArr.getClass();
        if (cArr.length == 16384) {
            releaseImpl(cArr);
            return;
        }
        throw new IllegalArgumentException(("Inconsistent internal invariant: unexpected array size " + cArr.length).toString());
    }

    public final char[] take() {
        return take(c91.BATCH_SIZE);
    }
}
