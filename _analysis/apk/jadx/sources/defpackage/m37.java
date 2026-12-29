package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class m37 implements RandomAccess {
    public Object[] D;
    public m27 E;
    public int F;

    public m37(int i, Object[] objArr) {
        this.D = objArr;
        this.F = i;
    }

    public final void a(int i, Object obj) {
        int i2 = this.F + 1;
        if (this.D.length < i2) {
            o(i2);
        }
        Object[] objArr = this.D;
        int i3 = this.F;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
        }
        objArr[i] = obj;
        this.F++;
    }

    public final void b(Object obj) {
        int i = this.F + 1;
        if (this.D.length < i) {
            o(i);
        }
        Object[] objArr = this.D;
        int i2 = this.F;
        objArr[i2] = obj;
        this.F = i2 + 1;
    }

    public final void c(int i, m37 m37Var) {
        int i2 = m37Var.F;
        if (i2 == 0) {
            return;
        }
        int i3 = this.F + i2;
        if (this.D.length < i3) {
            o(i3);
        }
        Object[] objArr = this.D;
        int i4 = this.F;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + i2, i4 - i);
        }
        System.arraycopy(m37Var.D, 0, objArr, i, i2);
        this.F += i2;
    }

    public final void e(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i2 = this.F + size;
        if (this.D.length < i2) {
            o(i2);
        }
        Object[] objArr = this.D;
        int i3 = this.F;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + size, i3 - i);
        }
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            objArr[i + i4] = list.get(i4);
        }
        this.F += size;
    }

    public final boolean f(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i3 = this.F + size;
        if (this.D.length < i3) {
            o(i3);
        }
        Object[] objArr = this.D;
        int i4 = this.F;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + size, i4 - i);
        }
        for (Object obj : collection) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                vec.V();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i5;
        }
        this.F += size;
        return true;
    }

    public final List g() {
        m27 m27Var = this.E;
        if (m27Var != null) {
            return m27Var;
        }
        m27 m27Var2 = new m27(this, (byte) 1);
        this.E = m27Var2;
        return m27Var2;
    }

    public final void h() {
        Object[] objArr = this.D;
        int i = this.F;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.F = 0;
    }

    public final boolean i(Object obj) {
        int i = this.F - 1;
        if (i >= 0) {
            for (int i2 = 0; !vc5.c(this.D[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final int j(Object obj) {
        Object[] objArr = this.D;
        int i = this.F;
        for (int i2 = 0; i2 < i; i2++) {
            if (vc5.c(obj, objArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final boolean l(Object obj) {
        int iJ = j(obj);
        if (iJ < 0) {
            return false;
        }
        m(iJ);
        return true;
    }

    public final Object m(int i) {
        Object[] objArr = this.D;
        Object obj = objArr[i];
        int i2 = this.F;
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr, i, i2 - i3);
        }
        int i4 = this.F - 1;
        this.F = i4;
        objArr[i4] = null;
        return obj;
    }

    public final void n(int i, int i2) {
        if (i2 > i) {
            int i3 = this.F;
            if (i2 < i3) {
                Object[] objArr = this.D;
                System.arraycopy(objArr, i2, objArr, i, i3 - i2);
            }
            int i4 = this.F;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.D[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.F = i5;
        }
    }

    public final void o(int i) {
        Object[] objArr = this.D;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, length << 1)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.D = objArr2;
    }
}
