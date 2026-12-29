package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class h9b extends j88 {
    public long[] a;
    public int b;

    public h9b(int i, long[] jArr) {
        this.a = jArr;
        this.b = i;
    }

    @Override // defpackage.j88
    public final Object a() {
        return new g9b(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.j88
    public final void b(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            int length = jArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(jArr, i);
        }
    }

    @Override // defpackage.j88
    public final int d() {
        return this.b;
    }
}
