package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class fub {
    public static final iub b;
    public final iub a;

    static {
        vtb ptbVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            ptbVar = new utb();
        } else if (i >= 35) {
            ptbVar = new ttb();
        } else if (i >= 34) {
            ptbVar = new stb();
        } else if (i >= 31) {
            ptbVar = new rtb();
        } else if (i >= 30) {
            ptbVar = new qtb();
        } else {
            ptbVar = i >= 29 ? new ptb() : new otb();
        }
        b = ptbVar.b().a.a().a.b().a.c();
    }

    public fub(iub iubVar) {
        this.a = iubVar;
    }

    public iub a() {
        return this.a;
    }

    public iub b() {
        return this.a;
    }

    public iub c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fub)) {
            return false;
        }
        fub fubVar = (fub) obj;
        return t() == fubVar.t() && s() == fubVar.s() && Objects.equals(n(), fubVar.n()) && Objects.equals(l(), fubVar.l()) && Objects.equals(h(), fubVar.h());
    }

    public List<Rect> f(int i) {
        return Collections.EMPTY_LIST;
    }

    public List<Rect> g(int i) {
        return Collections.EMPTY_LIST;
    }

    public r73 h() {
        return null;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(t()), Boolean.valueOf(s()), n(), l(), h());
    }

    public p85 i(int i) {
        return p85.e;
    }

    public p85 j(int i) {
        if ((i & 8) == 0) {
            return p85.e;
        }
        fi3.j("Unable to query the maximum insets for IME");
        return null;
    }

    public p85 k() {
        return n();
    }

    public p85 l() {
        return p85.e;
    }

    public p85 m() {
        return n();
    }

    public p85 n() {
        return p85.e;
    }

    public p85 o() {
        return n();
    }

    public iub r(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean s() {
        return false;
    }

    public boolean t() {
        return false;
    }

    public boolean u(int i) {
        return true;
    }

    public void q() {
    }

    public void A(int i) {
    }

    public void B(Rect[][] rectArr) {
    }

    public void C(Rect[][] rectArr) {
    }

    public void d(View view) {
    }

    public void e(iub iubVar) {
    }

    public void p(View view) {
    }

    public void v(o83 o83Var) {
    }

    public void w(p85[] p85VarArr) {
    }

    public void x(p85 p85Var) {
    }

    public void y(iub iubVar) {
    }

    public void z(p85 p85Var) {
    }
}
