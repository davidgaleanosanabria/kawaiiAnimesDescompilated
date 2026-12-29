package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rm0 implements Iterable, mm5 {
    public int D;
    public String[] E = new String[3];
    public Object[] F = new Object[3];

    public final Map A() {
        int iW = w("/ksoup.userdata");
        if (iW == -1) {
            HashMap map = new HashMap();
            f(map, "/ksoup.userdata");
            return map;
        }
        Object obj = this.F[iW];
        obj.getClass();
        return t6b.e(obj);
    }

    public final void e(rm0 rm0Var) {
        int size = rm0Var.size();
        if (size != 0) {
            h(this.D + size);
            boolean z = this.D != 0;
            zl0 zl0Var = new zl0(rm0Var);
            while (zl0Var.hasNext()) {
                vl0 vl0Var = (vl0) zl0Var.next();
                String str = vl0Var.D;
                if (z) {
                    String str2 = vl0Var.E;
                    y(str, str2 != null ? str2 : "");
                    vl0Var.F = this;
                } else {
                    String str3 = vl0Var.E;
                    f(str3 != null ? str3 : "", str);
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rm0.class == obj.getClass()) {
            rm0 rm0Var = (rm0) obj;
            int i = this.D;
            if (i == rm0Var.D) {
                for (int i2 = 0; i2 < i; i2++) {
                    String str = this.E[i2];
                    str.getClass();
                    int iW = rm0Var.w(str);
                    if (iW != -1 && vc5.c(this.F[i2], rm0Var.F[iW])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(Object obj, String str) {
        h(this.D + 1);
        String[] strArr = this.E;
        int i = this.D;
        strArr[i] = str;
        this.F[i] = obj;
        this.D = i + 1;
    }

    public final void h(int i) {
        int i2 = this.D;
        if (i < i2) {
            rj6.n("Must be true");
            return;
        }
        String[] strArr = this.E;
        int length = strArr.length;
        if (length >= i) {
            return;
        }
        int i3 = length >= 3 ? i2 << 1 : 3;
        if (i <= i3) {
            i = i3;
        }
        this.E = (String[]) Arrays.copyOf(strArr, i);
        this.F = Arrays.copyOf(this.F, i);
    }

    public final int hashCode() {
        return this.F.hashCode() + (((this.D * 31) + this.E.hashCode()) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zl0(this);
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final rm0 clone() {
        rm0 rm0Var = new rm0();
        rm0Var.e(this);
        rm0Var.D = this.D;
        rm0Var.E = (String[]) Arrays.copyOf(this.E, this.D);
        rm0Var.F = Arrays.copyOf(this.F, this.D);
        int iW = w("/ksoup.userdata");
        if (iW != -1) {
            Object[] objArr = this.F;
            Object obj = this.F[iW];
            obj.getClass();
            objArr[iW] = new HashMap(t6b.e(obj));
        }
        return rm0Var;
    }

    public final String l(String str) {
        Object obj;
        str.getClass();
        int iW = w(str);
        return (iW == -1 || (obj = this.F[iW]) == null) ? "" : (String) obj;
    }

    public final String n(String str) {
        Object obj;
        str.getClass();
        int iX = x(str);
        return (iX == -1 || (obj = this.F[iX]) == null) ? "" : (String) obj;
    }

    public final boolean q(String str) {
        str.getClass();
        return w(str) != -1;
    }

    public final boolean s(String str) {
        str.getClass();
        return x(str) != -1;
    }

    public final int size() {
        int i = this.D;
        if (i == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            String str = this.E[i3];
            str.getClass();
            if (str.length() <= 1 || str.charAt(0) != '/') {
                i2++;
            }
        }
        return i2;
    }

    public final String toString() {
        StringBuilder sbB = f5a.b();
        sbB.getClass();
        u(new tk3(sbB, (byte) 1), new ia3());
        String string = sbB.toString();
        f5a.m(sbB);
        return string;
    }

    public final void u(tk3 tk3Var, ia3 ia3Var) {
        int i = this.D;
        for (int i2 = 0; i2 < i; i2++) {
            String str = this.E[i2];
            str.getClass();
            if (str.length() <= 1 || str.charAt(0) != '/') {
                String[] strArr = vl0.G;
                String strR = y28.r(str, ia3Var.f);
                if (strR != null) {
                    String str2 = (String) this.F[i2];
                    tk3Var.a(' ');
                    y28.t(strR, str2, tk3Var, ia3Var);
                }
            }
        }
    }

    public final int w(String str) {
        str.getClass();
        int i = this.D;
        for (int i2 = 0; i2 < i; i2++) {
            if (str.equals(this.E[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final int x(String str) {
        int i = this.D;
        for (int i2 = 0; i2 < i; i2++) {
            if (y5a.v0(str, this.E[i2], true)) {
                return i2;
            }
        }
        return -1;
    }

    public final void y(String str, String str2) {
        str.getClass();
        int iW = w(str);
        if (iW != -1) {
            this.F[iW] = str2;
        } else {
            f(str2, str);
        }
    }

    public final void z(int i) {
        int i2 = this.D;
        if (i >= i2) {
            rj6.n("Must be false");
            return;
        }
        int i3 = (i2 - i) - 1;
        if (i3 > 0) {
            String[] strArr = this.E;
            int i4 = i + 1;
            int i5 = i3 + i4;
            oj0.V(i, i4, i5, strArr, strArr);
            Object[] objArr = this.F;
            oj0.V(i, i4, i5, objArr, objArr);
        }
        int i6 = this.D - 1;
        this.D = i6;
        this.E[i6] = null;
        this.F[i6] = null;
    }
}
