package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k45 extends v35 implements Set {
    public static final /* synthetic */ int F = 0;
    public transient g45 E;

    public static int s(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            i6c.n("collection too large", iMax < 1073741824);
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static k45 u(int i, Object... objArr) {
        if (i == 0) {
            return as8.M;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new er9(obj);
        }
        int iS = s(i);
        Object[] objArr2 = new Object[iS];
        int i2 = iS - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                l24.r(dl4.g(i5, "at index "));
                return null;
            }
            int iHashCode = obj2.hashCode();
            int iG = kg2.G(iHashCode);
            while (true) {
                int i6 = iG & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iG++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new er9(obj4);
        }
        if (s(i4) < iS / 2) {
            return u(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new as8(i3, i2, i4, objArr, objArr2);
    }

    public static k45 w(Collection collection) {
        if ((collection instanceof k45) && !(collection instanceof SortedSet)) {
            k45 k45Var = (k45) collection;
            if (!k45Var.n()) {
                return k45Var;
            }
        }
        Object[] array = collection.toArray();
        return u(array.length, array);
    }

    public static k45 y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        i6c.n("the total number of elements must fit in an int", objArr.length <= 2147483641);
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return u(length, objArr2);
    }

    @Override // defpackage.v35
    public g45 e() {
        g45 g45Var = this.E;
        if (g45Var != null) {
            return g45Var;
        }
        g45 g45VarX = x();
        this.E = g45VarX;
        return g45VarX;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof k45) && (this instanceof as8) && (((k45) obj) instanceof as8) && ((as8) this).H != obj.hashCode()) {
            return false;
        }
        return eq2.d(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return eq2.r(this);
    }

    public g45 x() {
        Object[] array = toArray(v35.D);
        a45 a45Var = g45.E;
        return g45.s(array.length, array);
    }
}
