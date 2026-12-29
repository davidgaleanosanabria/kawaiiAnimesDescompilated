package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ec4 {
    public static final p47 e = p47.g("<root>");
    public final String a;
    public transient dc4 b;
    public transient ec4 c;
    public transient p47 d;

    static {
        Pattern.compile("\\.").getClass();
    }

    public ec4(dc4 dc4Var, String str) {
        str.getClass();
        this.a = str;
        this.b = dc4Var;
    }

    public static final List f(ec4 ec4Var) {
        if (ec4Var.c()) {
            return new ArrayList();
        }
        List listF = f(ec4Var.e());
        listF.add(ec4Var.g());
        return listF;
    }

    public final ec4 a(p47 p47Var) {
        String strB;
        p47Var.getClass();
        if (c()) {
            strB = p47Var.b();
        } else {
            strB = this.a + '.' + p47Var.b();
        }
        strB.getClass();
        return new ec4(strB, this, p47Var);
    }

    public final void b() {
        String str = this.a;
        int length = str.length() - 1;
        boolean z = false;
        while (true) {
            if (length < 0) {
                length = -1;
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt == '.' && !z) {
                break;
            }
            if (cCharAt == '`') {
                z = !z;
            } else if (cCharAt == '\\') {
                length--;
            }
            length--;
        }
        if (length >= 0) {
            this.d = p47.d(str.substring(length + 1));
            this.c = new ec4(str.substring(0, length));
        } else {
            this.d = p47.d(str);
            this.c = dc4.c.a;
        }
    }

    public final boolean c() {
        return this.a.length() == 0;
    }

    public final boolean d() {
        return this.b != null || r5a.Q0(this.a, '<', 0, 6) < 0;
    }

    public final ec4 e() {
        ec4 ec4Var = this.c;
        if (ec4Var != null) {
            return ec4Var;
        }
        if (c()) {
            fi3.n("root");
            return null;
        }
        b();
        ec4 ec4Var2 = this.c;
        ec4Var2.getClass();
        return ec4Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ec4) {
            return vc5.c(this.a, ((ec4) obj).a);
        }
        return false;
    }

    public final p47 g() {
        p47 p47Var = this.d;
        if (p47Var != null) {
            return p47Var;
        }
        if (c()) {
            fi3.n("root");
            return null;
        }
        b();
        p47 p47Var2 = this.d;
        p47Var2.getClass();
        return p47Var2;
    }

    public final boolean h(p47 p47Var) {
        p47Var.getClass();
        if (!c()) {
            String str = this.a;
            int iQ0 = r5a.Q0(str, '.', 0, 6);
            if (iQ0 == -1) {
                iQ0 = str.length();
            }
            int i = iQ0;
            String strB = p47Var.b();
            strB.getClass();
            if (i == strB.length() && y5a.x0(0, 0, i, this.a, false, strB)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final dc4 i() {
        dc4 dc4Var = this.b;
        if (dc4Var != null) {
            return dc4Var;
        }
        dc4 dc4Var2 = new dc4(this);
        this.b = dc4Var2;
        return dc4Var2;
    }

    public final String toString() {
        if (!c()) {
            return this.a;
        }
        String strB = e.b();
        strB.getClass();
        return strB;
    }

    public ec4(String str) {
        this.a = str;
    }

    public ec4(String str, ec4 ec4Var, p47 p47Var) {
        this.a = str;
        this.c = ec4Var;
        this.d = p47Var;
    }
}
