package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class c9b extends j88 {
    public int[] a;
    public int b;

    public c9b(int[] iArr, int i) {
        this.a = iArr;
        this.b = i;
    }

    @Override // defpackage.j88
    public final Object a() {
        return new b9b(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.j88
    public final void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            int length = iArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(iArr, i);
        }
    }

    @Override // defpackage.j88
    public final int d() {
        return this.b;
    }
}
