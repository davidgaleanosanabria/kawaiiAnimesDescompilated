package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ek6 implements Map, Serializable, qm5 {
    public static final ek6 Q;
    public Object[] D;
    public Object[] E;
    public int[] F;
    public int[] G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public fk6 M;
    public fl1 N;
    public fk6 O;
    public boolean P;

    static {
        ek6 ek6Var = new ek6(0);
        ek6Var.P = true;
        Q = ek6Var;
    }

    public ek6(int i) {
        if (i < 0) {
            fi3.j("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.D = objArr;
        this.E = null;
        this.F = iArr;
        this.G = new int[iHighestOneBit];
        this.H = 2;
        this.I = 0;
        this.J = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int iJ = j(obj);
            int i = this.H << 1;
            int length = this.G.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.G;
                int i3 = iArr[iJ];
                if (i3 == 0) {
                    int i4 = this.I;
                    Object[] objArr = this.D;
                    if (i4 >= objArr.length) {
                        f(1);
                        break;
                    }
                    int i5 = i4 + 1;
                    this.I = i5;
                    objArr[i4] = obj;
                    this.F[i4] = iJ;
                    iArr[iJ] = i5;
                    this.L++;
                    this.K++;
                    if (i2 > this.H) {
                        this.H = i2;
                    }
                    return i4;
                }
                if (vc5.c(this.D[i3 - 1], obj)) {
                    return -i3;
                }
                i2++;
                if (i2 > i) {
                    k(this.G.length << 1);
                    break;
                }
                iJ = iJ == 0 ? this.G.length - 1 : iJ - 1;
            }
        }
    }

    public final ek6 b() {
        c();
        this.P = true;
        if (this.L > 0) {
            return this;
        }
        ek6 ek6Var = Q;
        ek6Var.getClass();
        return ek6Var;
    }

    public final void c() {
        if (this.P) {
            nb9.r();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i = this.I - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.F;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.G[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        nn0.v(this.D, 0, this.I);
        Object[] objArr = this.E;
        if (objArr != null) {
            nn0.v(objArr, 0, this.I);
        }
        this.L = 0;
        this.I = 0;
        this.K++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    public final void d(boolean z) {
        int i;
        Object[] objArr = this.E;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.I;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.F;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.D;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.G[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        nn0.v(this.D, i3, i);
        if (objArr != null) {
            nn0.v(objArr, i3, this.I);
        }
        this.I = i3;
    }

    public final boolean e(Collection collection) {
        boolean zC;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iG = g(entry.getKey());
                    if (iG < 0) {
                        zC = false;
                    } else {
                        Object[] objArr = this.E;
                        objArr.getClass();
                        zC = vc5.c(objArr[iG], entry.getValue());
                    }
                    if (!zC) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        fk6 fk6Var = this.O;
        if (fk6Var != null) {
            return fk6Var;
        }
        fk6 fk6Var2 = new fk6(this, (byte) 0);
        this.O = fk6Var2;
        return fk6Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.L == map.size() && e(map.entrySet());
    }

    public final void f(int i) {
        Object[] objArr = this.D;
        int length = objArr.length;
        int i2 = this.I;
        int i3 = length - i2;
        int i4 = i2 - this.L;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.D = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.E;
            this.E = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.F = Arrays.copyOf(this.F, i6);
            int iHighestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (iHighestOneBit > this.G.length) {
                k(iHighestOneBit);
            }
        }
    }

    public final int g(Object obj) {
        int iJ = j(obj);
        int i = this.H;
        while (true) {
            int i2 = this.G[iJ];
            if (i2 == 0) {
                return -1;
            }
            int i3 = i2 - 1;
            if (vc5.c(this.D[i3], obj)) {
                return i3;
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iJ = iJ == 0 ? this.G.length - 1 : iJ - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.E;
        objArr.getClass();
        return objArr[iG];
    }

    public final int h(Object obj) {
        int i = this.I;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.F[i] >= 0) {
                Object[] objArr = this.E;
                objArr.getClass();
                if (vc5.c(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        bk6 bk6Var = new bk6(this, (byte) 0);
        int i = 0;
        while (bk6Var.hasNext()) {
            int i2 = bk6Var.D;
            ek6 ek6Var = (ek6) bk6Var.G;
            if (i2 >= ek6Var.I) {
                l24.f();
                return 0;
            }
            bk6Var.D = i2 + 1;
            bk6Var.E = i2;
            Object obj = ek6Var.D[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = ek6Var.E;
            objArr.getClass();
            Object obj2 = objArr[bk6Var.E];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            bk6Var.c();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.L == 0;
    }

    public final int j(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.J;
    }

    public final void k(int i) {
        int[] iArr;
        this.K++;
        int i2 = 0;
        if (this.I > this.L) {
            d(false);
        }
        this.G = new int[i];
        this.J = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.I) {
            int i3 = i2 + 1;
            int iJ = j(this.D[i2]);
            int i4 = this.H;
            while (true) {
                iArr = this.G;
                if (iArr[iJ] == 0) {
                    break;
                }
                i4--;
                if (i4 < 0) {
                    fi3.n("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                iJ = iJ == 0 ? iArr.length - 1 : iJ - 1;
            }
            iArr[iJ] = i3;
            this.F[i2] = iJ;
            i2 = i3;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        fk6 fk6Var = this.M;
        if (fk6Var != null) {
            return fk6Var;
        }
        fk6 fk6Var2 = new fk6(this, (byte) 1);
        this.M = fk6Var2;
        return fk6Var2;
    }

    public final void l(int i) {
        int i2;
        int i3;
        int iJ;
        int[] iArr;
        Object[] objArr = this.D;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.E;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.F[i];
        loop0: while (true) {
            int i4 = length;
            int i5 = 0;
            do {
                length = length == 0 ? this.G.length - 1 : length - 1;
                int[] iArr2 = this.G;
                i2 = iArr2[length];
                i5++;
                if (i5 > this.H) {
                    iArr2[i4] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i4] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    iJ = j(this.D[i3]) - length;
                    iArr = this.G;
                }
            } while ((iJ & (iArr.length - 1)) < i5);
            iArr[i4] = i2;
            this.F[i3] = i4;
        }
        this.F[i] = -1;
        this.L--;
        this.K++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.E;
        if (objArr == null) {
            int length = this.D.length;
            if (length < 0) {
                fi3.j("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.E = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i = (-iA) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        f(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.E;
            if (objArr == null) {
                int length = this.D.length;
                if (length < 0) {
                    fi3.j("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.E = objArr;
                }
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i = (-iA) - 1;
                if (!vc5.c(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.E;
        objArr.getClass();
        Object obj2 = objArr[iG];
        l(iG);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.L;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.L * 3) + 2);
        sb.append("{");
        int i = 0;
        bk6 bk6Var = new bk6(this, (byte) 0);
        while (bk6Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = bk6Var.D;
            ek6 ek6Var = (ek6) bk6Var.G;
            if (i2 >= ek6Var.I) {
                l24.f();
                return null;
            }
            bk6Var.D = i2 + 1;
            bk6Var.E = i2;
            Object obj = ek6Var.D[i2];
            if (obj == ek6Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = ek6Var.E;
            objArr.getClass();
            Object obj2 = objArr[bk6Var.E];
            if (obj2 == ek6Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            bk6Var.c();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        fl1 fl1Var = this.N;
        if (fl1Var != null) {
            return fl1Var;
        }
        fl1 fl1Var2 = new fl1(this, (byte) 1);
        this.N = fl1Var2;
        return fl1Var2;
    }

    public ek6() {
        this(8);
    }
}
