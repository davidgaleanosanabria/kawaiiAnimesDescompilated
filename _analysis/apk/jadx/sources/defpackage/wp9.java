package defpackage;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class wp9 {
    public int[] D;
    public Object[] E;
    public int F;

    public wp9(int i) {
        this.D = i == 0 ? ql6.a : new int[i];
        this.E = i == 0 ? ql6.c : new Object[i << 1];
    }

    public final int a(Object obj) {
        int i = this.F << 1;
        Object[] objArr = this.E;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i, Object obj) {
        int i2 = this.F;
        if (i2 == 0) {
            return -1;
        }
        int iL = ql6.l(this.D, i2, i);
        if (iL < 0 || vc5.c(obj, this.E[iL << 1])) {
            return iL;
        }
        int i3 = iL + 1;
        while (i3 < i2 && this.D[i3] == i) {
            if (vc5.c(obj, this.E[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iL - 1; i4 >= 0 && this.D[i4] == i; i4--) {
            if (vc5.c(obj, this.E[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int c(Object obj) {
        return obj == null ? d() : b(obj.hashCode(), obj);
    }

    public final void clear() {
        int i = this.F;
        if (i > 0) {
            this.D = ql6.a;
            this.E = ql6.c;
            i = 0;
            this.F = 0;
        }
        if (i <= 0) {
            return;
        }
        fi3.e();
    }

    public final boolean containsKey(Object obj) {
        return c(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d() {
        int i = this.F;
        if (i == 0) {
            return -1;
        }
        int iL = ql6.l(this.D, i, 0);
        if (iL < 0 || this.E[iL << 1] == null) {
            return iL;
        }
        int i2 = iL + 1;
        while (i2 < i && this.D[i2] == 0) {
            if (this.E[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iL - 1; i3 >= 0 && this.D[i3] == 0; i3--) {
            if (this.E[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final Object e(int i) {
        boolean z = false;
        if (i >= 0 && i < this.F) {
            z = true;
        }
        if (z) {
            return this.E[i << 1];
        }
        fi3.j(dl4.g(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof wp9) {
                int i = this.F;
                if (i != ((wp9) obj).F) {
                    return false;
                }
                wp9 wp9Var = (wp9) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object objE = e(i2);
                    Object objH = h(i2);
                    Object obj2 = wp9Var.get(objE);
                    if (objH == null) {
                        if (obj2 != null || !wp9Var.containsKey(objE)) {
                            return false;
                        }
                    } else if (!objH.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.F != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.F;
            for (int i4 = 0; i4 < i3; i4++) {
                Object objE2 = e(i4);
                Object objH2 = h(i4);
                Object obj3 = ((Map) obj).get(objE2);
                if (objH2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objE2)) {
                        return false;
                    }
                } else if (!objH2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.F)) {
            fi3.j(dl4.g(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        Object[] objArr = this.E;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.D;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                oj0.U(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.E;
                oj0.V(i3, i5 << 1, i2 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.E;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.D = Arrays.copyOf(iArr, i7);
            this.E = Arrays.copyOf(this.E, i7 << 1);
            if (i2 != this.F) {
                fi3.e();
                return null;
            }
            if (i > 0) {
                oj0.U(0, 0, i, iArr, this.D);
                oj0.V(0, 0, i3, objArr, this.E);
            }
            if (i < i4) {
                int i8 = i + 1;
                oj0.U(i, i8, i2, iArr, this.D);
                oj0.V(i3, i8 << 1, i2 << 1, objArr, this.E);
            }
        }
        if (i2 == this.F) {
            this.F = i4;
            return obj;
        }
        fi3.e();
        return null;
    }

    public final Object g(int i, Object obj) {
        boolean z = false;
        if (i >= 0 && i < this.F) {
            z = true;
        }
        if (!z) {
            fi3.j(dl4.g(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.E;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final Object get(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return this.E[(iC << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iC = c(obj);
        return iC >= 0 ? this.E[(iC << 1) + 1] : obj2;
    }

    public final Object h(int i) {
        boolean z = false;
        if (i >= 0 && i < this.F) {
            z = true;
        }
        if (z) {
            return this.E[(i << 1) + 1];
        }
        fi3.j(dl4.g(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public final int hashCode() {
        int[] iArr = this.D;
        Object[] objArr = this.E;
        int i = this.F;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += iArr[i3] ^ (obj != null ? obj.hashCode() : 0);
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.F <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int iD;
        int iHashCode;
        int i = this.F;
        if (obj != null) {
            iHashCode = obj.hashCode();
            iD = b(iHashCode, obj);
        } else {
            iD = d();
            iHashCode = 0;
        }
        if (iD >= 0) {
            int i2 = (iD << 1) + 1;
            Object[] objArr = this.E;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~iD;
        int[] iArr = this.D;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.D = Arrays.copyOf(iArr, i4);
            this.E = Arrays.copyOf(this.E, i4 << 1);
            if (i != this.F) {
                fi3.e();
                return null;
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.D;
            int i5 = i3 + 1;
            oj0.U(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.E;
            oj0.V(i5 << 1, i3 << 1, this.F << 1, objArr2, objArr2);
        }
        int i6 = this.F;
        if (i == i6) {
            int[] iArr3 = this.D;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.E;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.F = i6 + 1;
                return null;
            }
        }
        fi3.e();
        return null;
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC < 0 || !vc5.c(obj2, h(iC))) {
            return false;
        }
        f(iC);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iC = c(obj);
        if (iC < 0 || !vc5.c(obj2, h(iC))) {
            return false;
        }
        g(iC, obj3);
        return true;
    }

    public final int size() {
        return this.F;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.F * 28);
        sb.append(s1.BEGIN_OBJ);
        int i = this.F;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objE = e(i2);
            if (objE != sb) {
                sb.append(objE);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objH = h(i2);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append(s1.END_OBJ);
        return sb.toString();
    }

    public final Object remove(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return f(iC);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC >= 0) {
            return g(iC, obj2);
        }
        return null;
    }

    public wp9() {
        this(0);
    }
}
