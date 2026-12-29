package defpackage;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class zq7 implements Comparable {
    public static final String E;
    public final td1 D;

    static {
        String str = File.separator;
        str.getClass();
        E = str;
    }

    public zq7(td1 td1Var) {
        td1Var.getClass();
        this.D = td1Var;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iC = c.c(this);
        td1 td1Var = this.D;
        if (iC == -1) {
            iC = 0;
        } else if (iC < td1Var.e() && td1Var.j(iC) == 92) {
            iC++;
        }
        int iE = td1Var.e();
        int i = iC;
        while (iC < iE) {
            if (td1Var.j(iC) == 47 || td1Var.j(iC) == 92) {
                arrayList.add(td1Var.p(i, iC));
                i = iC + 1;
            }
            iC++;
        }
        if (i < td1Var.e()) {
            arrayList.add(td1Var.p(i, td1Var.e()));
        }
        return arrayList;
    }

    public final String b() {
        td1 td1Var = c.a;
        td1 td1VarQ = this.D;
        int iL = td1.l(td1VarQ, td1Var);
        if (iL == -1) {
            iL = td1.l(td1VarQ, c.b);
        }
        if (iL != -1) {
            td1VarQ = td1.q(td1VarQ, iL + 1, 0, 2);
        } else if (f() != null && td1VarQ.e() == 2) {
            td1VarQ = td1.G;
        }
        return td1VarQ.t();
    }

    public final zq7 c() {
        td1 td1Var = c.d;
        td1 td1Var2 = this.D;
        if (vc5.c(td1Var2, td1Var)) {
            return null;
        }
        td1 td1Var3 = c.a;
        if (vc5.c(td1Var2, td1Var3)) {
            return null;
        }
        td1 td1Var4 = c.b;
        if (vc5.c(td1Var2, td1Var4)) {
            return null;
        }
        td1 td1Var5 = c.e;
        td1Var2.getClass();
        td1Var5.getClass();
        int iE = td1Var2.e();
        byte[] bArr = td1Var5.D;
        if (td1Var2.n(iE - bArr.length, td1Var5, bArr.length) && (td1Var2.e() == 2 || td1Var2.n(td1Var2.e() - 3, td1Var3, 1) || td1Var2.n(td1Var2.e() - 3, td1Var4, 1))) {
            return null;
        }
        int iL = td1.l(td1Var2, td1Var3);
        if (iL == -1) {
            iL = td1.l(td1Var2, td1Var4);
        }
        if (iL == 2 && f() != null) {
            if (td1Var2.e() != 3) {
                return new zq7(td1.q(td1Var2, 0, 3, 1));
            }
            return null;
        }
        if (iL == 1) {
            td1Var4.getClass();
            if (td1Var2.n(0, td1Var4, td1Var4.e())) {
                return null;
            }
        }
        if (iL != -1) {
            return iL == 0 ? new zq7(td1.q(td1Var2, 0, 1, 1)) : new zq7(td1.q(td1Var2, 0, iL, 1));
        }
        if (f() == null) {
            return new zq7(td1Var);
        }
        if (td1Var2.e() != 2) {
            return new zq7(td1.q(td1Var2, 0, 2, 1));
        }
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        zq7 zq7Var = (zq7) obj;
        zq7Var.getClass();
        return this.D.compareTo(zq7Var.D);
    }

    public final zq7 d(zq7 zq7Var) {
        zq7Var.getClass();
        td1 td1Var = zq7Var.D;
        int iC = c.c(this);
        td1 td1Var2 = this.D;
        zq7 zq7Var2 = iC == -1 ? null : new zq7(td1Var2.p(0, iC));
        int iC2 = c.c(zq7Var);
        if (!vc5.c(zq7Var2, iC2 == -1 ? null : new zq7(td1Var.p(0, iC2)))) {
            rj6.p("Paths of different roots cannot be relative to each other: ", this, " and ", zq7Var);
            return null;
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = zq7Var.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i = 0;
        while (i < iMin && vc5.c(arrayListA.get(i), arrayListA2.get(i))) {
            i++;
        }
        if (i == iMin && td1Var2.e() == td1Var.e()) {
            return ui4.f(".");
        }
        if (arrayListA2.subList(i, arrayListA2.size()).indexOf(c.e) != -1) {
            rj6.p("Impossible relative path to resolve: ", this, " and ", zq7Var);
            return null;
        }
        if (vc5.c(td1Var, c.d)) {
            return this;
        }
        o81 o81Var = new o81();
        td1 td1VarB = c.b(zq7Var);
        if (td1VarB == null && (td1VarB = c.b(this)) == null) {
            td1VarB = c.f(E);
        }
        int size = arrayListA2.size();
        for (int i2 = i; i2 < size; i2++) {
            o81Var.w(c.e);
            o81Var.w(td1VarB);
        }
        int size2 = arrayListA.size();
        while (i < size2) {
            o81Var.w((td1) arrayListA.get(i));
            o81Var.w(td1VarB);
            i++;
        }
        return c.d(o81Var, false);
    }

    public final zq7 e(String str) {
        str.getClass();
        o81 o81Var = new o81();
        o81Var.N(str);
        return c.a(this, c.d(o81Var, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zq7) && vc5.c(((zq7) obj).D, this.D);
    }

    public final Character f() {
        td1 td1Var = c.a;
        td1 td1Var2 = this.D;
        if (td1.h(td1Var2, td1Var) != -1 || td1Var2.e() < 2 || td1Var2.j(1) != 58) {
            return null;
        }
        char cJ = (char) td1Var2.j(0);
        if (('a' > cJ || cJ >= '{') && ('A' > cJ || cJ >= '[')) {
            return null;
        }
        return Character.valueOf(cJ);
    }

    public final int hashCode() {
        return this.D.hashCode();
    }

    public final File toFile() {
        return new File(this.D.t());
    }

    public final String toString() {
        return this.D.t();
    }
}
