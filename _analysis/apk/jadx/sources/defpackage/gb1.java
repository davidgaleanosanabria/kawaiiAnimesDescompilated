package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class gb1 {
    private final aj0 arrays = new aj0();
    private int bytesTotal;

    public final void releaseImpl(byte[] bArr) {
        bArr.getClass();
        synchronized (this) {
            if (this.bytesTotal + bArr.length < lj0.MAX_CHARS_IN_POOL) {
                this.bytesTotal += bArr.length / 2;
                this.arrays.addLast(bArr);
            }
        }
    }

    public final byte[] take(int i) {
        byte[] bArr;
        synchronized (this) {
            aj0 aj0Var = this.arrays;
            bArr = null;
            byte[] bArr2 = (byte[]) (aj0Var.isEmpty() ? null : aj0Var.removeLast());
            if (bArr2 != null) {
                this.bytesTotal -= bArr2.length / 2;
                bArr = bArr2;
            }
        }
        return bArr == null ? new byte[i] : bArr;
    }
}
