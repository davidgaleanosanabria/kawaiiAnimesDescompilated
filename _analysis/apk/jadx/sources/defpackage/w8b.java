package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class w8b extends j88 {
    public byte[] a;
    public int b;

    public w8b(int i, byte[] bArr) {
        this.a = bArr;
        this.b = i;
    }

    @Override // defpackage.j88
    public final Object a() {
        return new v8b(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.j88
    public final void b(int i) {
        byte[] bArr = this.a;
        if (bArr.length < i) {
            int length = bArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(bArr, i);
        }
    }

    @Override // defpackage.j88
    public final int d() {
        return this.b;
    }
}
