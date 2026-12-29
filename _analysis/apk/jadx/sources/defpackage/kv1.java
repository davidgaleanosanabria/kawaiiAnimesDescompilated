package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kv1 {
    public Object[] a;
    public int b;
    public int c;
    public int d;

    public final void a(Object obj) {
        Object[] objArr = this.a;
        int i = this.c;
        objArr[i] = obj;
        int i2 = (i + 1) & this.d;
        this.c = i2;
        int i3 = this.b;
        if (i2 == i3) {
            int length = objArr.length;
            int i4 = length - i3;
            int i5 = length << 1;
            if (i5 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            Object[] objArr2 = new Object[i5];
            oj0.V(0, i3, length, objArr, objArr2);
            oj0.V(i4, 0, this.b, this.a, objArr2);
            this.a = objArr2;
            this.b = 0;
            this.c = length;
            this.d = i5 - 1;
        }
    }
}
