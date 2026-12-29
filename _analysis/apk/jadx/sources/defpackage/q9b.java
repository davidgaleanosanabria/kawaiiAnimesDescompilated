package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class q9b extends j88 {
    public short[] a;
    public int b;

    public q9b(short[] sArr, int i) {
        this.a = sArr;
        this.b = i;
    }

    @Override // defpackage.j88
    public final Object a() {
        return new p9b(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.j88
    public final void b(int i) {
        short[] sArr = this.a;
        if (sArr.length < i) {
            int length = sArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(sArr, i);
        }
    }

    @Override // defpackage.j88
    public final int d() {
        return this.b;
    }
}
