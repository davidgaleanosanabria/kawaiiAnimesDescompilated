package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class tp1 extends j88 {
    public char[] a;
    public int b;

    public tp1(char[] cArr, int i) {
        this.a = cArr;
        this.b = i;
    }

    @Override // defpackage.j88
    public final Object a() {
        return Arrays.copyOf(this.a, this.b);
    }

    @Override // defpackage.j88
    public final void b(int i) {
        char[] cArr = this.a;
        if (cArr.length < i) {
            int length = cArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(cArr, i);
        }
    }

    @Override // defpackage.j88
    public final int d() {
        return this.b;
    }
}
