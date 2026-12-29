package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ap6 {
    public static final /* synthetic */ int g = 0;
    public final String a;
    public final xo6 b;
    public final wo6 c;
    public final hp6 d;
    public final uo6 e;
    public final yo6 f;

    static {
        ty tyVar = new ty();
        new ag7();
        List list = Collections.EMPTY_LIST;
        a45 a45Var = g45.E;
        tr8 tr8Var = tr8.H;
        vo6 vo6Var = new vo6();
        yo6 yo6Var = yo6.a;
        new uo6(tyVar);
        new wo6(vo6Var);
        hp6 hp6Var = hp6.C;
        String str = iib.a;
    }

    public ap6(String str, uo6 uo6Var, xo6 xo6Var, wo6 wo6Var, hp6 hp6Var, yo6 yo6Var) {
        this.a = str;
        this.b = xo6Var;
        this.c = wo6Var;
        this.d = hp6Var;
        this.e = uo6Var;
        this.f = yo6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ap6)) {
            return false;
        }
        ap6 ap6Var = (ap6) obj;
        return Objects.equals(this.a, ap6Var.a) && this.e.equals(ap6Var.e) && Objects.equals(this.b, ap6Var.b) && this.c.equals(ap6Var.c) && Objects.equals(this.d, ap6Var.d) && Objects.equals(this.f, ap6Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        xo6 xo6Var = this.b;
        int iHashCode2 = (this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((iHashCode + (xo6Var != null ? xo6Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31;
        this.f.getClass();
        return iHashCode2;
    }
}
