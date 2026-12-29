package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class my8 extends a2 implements RandomAccess {
    public final Object[] D;
    public final int E;
    public int F;
    public int G;

    public my8(int i, Object[] objArr) {
        this.D = objArr;
        if (i < 0) {
            nb9.g(dl4.g(i, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i > objArr.length) {
            nb9.n(dl4.r(i, "ring buffer filled size: ", " cannot be larger than the buffer size: "), objArr.length);
            throw null;
        }
        this.E = objArr.length;
        this.G = i;
    }

    @Override // defpackage.g0
    public final int e() {
        return this.G;
    }

    public final void f(int i) {
        if (i < 0) {
            nb9.g(dl4.g(i, "n shouldn't be negative but it is "));
            return;
        }
        if (i > this.G) {
            nb9.n(dl4.r(i, "n shouldn't be greater than the buffer size: n = ", ", size = "), this.G);
            return;
        }
        if (i > 0) {
            int i2 = this.F;
            int i3 = this.E;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.D;
            if (i2 > i4) {
                Arrays.fill(objArr, i2, i3, (Object) null);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                Arrays.fill(objArr, i2, i4, (Object) null);
            }
            this.F = i4;
            this.G -= i;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.G;
        if (i < 0 || i >= i2) {
            fi3.m(ll7.i(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.D[(this.F + i) % this.E];
    }

    @Override // defpackage.a2, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new ly8(this);
    }

    @Override // defpackage.g0, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        int length = objArr.length;
        int i = this.G;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.G;
        int i3 = this.F;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.D;
            if (i5 >= i2 || i3 >= this.E) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // defpackage.g0, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[e()]);
    }
}
