package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t31 {
    public final int[] a;
    public final int b;
    public final int c;
    public final int d;
    public final List e;

    public t31(int... iArr) {
        List listA1;
        this.a = iArr;
        Integer numM0 = oj0.m0(iArr, 0);
        this.b = numM0 != null ? numM0.intValue() : -1;
        Integer numM1 = oj0.m0(iArr, 1);
        this.c = numM1 != null ? numM1.intValue() : -1;
        Integer numM2 = oj0.m0(iArr, 2);
        this.d = numM2 != null ? numM2.intValue() : -1;
        if (iArr.length <= 3) {
            listA1 = im3.D;
        } else {
            if (iArr.length > 1024) {
                fi3.j(dl4.q(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), iArr.length, '.'));
                throw null;
            }
            listA1 = e02.a1(new z1(new pj0(iArr), 3, iArr.length));
        }
        this.e = listA1;
    }

    public final boolean a(int i, int i2, int i3) {
        int i4 = this.b;
        if (i4 > i) {
            return true;
        }
        if (i4 < i) {
            return false;
        }
        int i5 = this.c;
        if (i5 > i2) {
            return true;
        }
        return i5 >= i2 && this.d >= i3;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        t31 t31Var = (t31) obj;
        return this.b == t31Var.b && this.c == t31Var.c && this.d == t31Var.d && this.e.equals(t31Var.e);
    }

    public final int hashCode() {
        int i = this.b;
        int i2 = (i * 31) + this.c + i;
        int i3 = (i2 * 31) + this.d + i2;
        return this.e.hashCode() + (i3 * 31) + i3;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i : this.a) {
            if (i == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList.isEmpty() ? "unknown" : e02.z0(arrayList, ".", null, null, null, 62);
    }
}
