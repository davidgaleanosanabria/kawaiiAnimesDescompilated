package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class v7a extends xl9 implements z0a {
    @Override // defpackage.z0a
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.K;
            objArr.getClass();
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.L + ((long) ((int) ((p() + ((long) this.N)) - this.L)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void w(int i) {
        synchronized (this) {
            Object[] objArr = this.K;
            objArr.getClass();
            d(Integer.valueOf(((Number) objArr[((int) ((this.L + ((long) ((int) ((p() + ((long) this.N)) - this.L)))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
