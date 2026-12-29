package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pna {
    public static final Object p = new Object();
    public static final ap6 q;
    public Object a = p;
    public ap6 b = q;
    public no4 c;
    public long d;
    public long e;
    public long f;
    public boolean g;
    public boolean h;
    public wo6 i;
    public boolean j;
    public long k;
    public long l;
    public int m;
    public int n;
    public long o;

    static {
        ty tyVar = new ty();
        new ag7();
        List list = Collections.EMPTY_LIST;
        a45 a45Var = g45.E;
        tr8 tr8Var = tr8.H;
        vo6 vo6Var = new vo6();
        yo6 yo6Var = yo6.a;
        Uri uri = Uri.EMPTY;
        q = new ap6("androidx.media3.common.Timeline", new uo6(tyVar), uri != null ? new xo6(uri, null, null, list, null, tr8Var, -9223372036854775807L) : null, new wo6(vo6Var), hp6.C, yo6Var);
        String str = iib.a;
    }

    public final boolean a() {
        return this.i != null;
    }

    public final void b(ap6 ap6Var, no4 no4Var, long j, long j2, long j3, boolean z, boolean z2, wo6 wo6Var, long j4, long j5, long j6) {
        this.a = p;
        if (ap6Var == null) {
            ap6Var = q;
        }
        this.b = ap6Var;
        this.c = no4Var;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = z;
        this.h = z2;
        this.i = wo6Var;
        this.k = j4;
        this.l = j5;
        this.m = 0;
        this.n = 0;
        this.o = j6;
        this.j = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pna.class.equals(obj.getClass())) {
            pna pnaVar = (pna) obj;
            if (Objects.equals(this.a, pnaVar.a) && Objects.equals(this.b, pnaVar.b) && this.c == pnaVar.c && Objects.equals(this.i, pnaVar.i) && this.d == pnaVar.d && this.e == pnaVar.e && this.f == pnaVar.f && this.g == pnaVar.g && this.h == pnaVar.h && this.j == pnaVar.j && this.k == pnaVar.k && this.l == pnaVar.l && this.m == pnaVar.m && this.n == pnaVar.n && this.o == pnaVar.o) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + ((this.a.hashCode() + 217) * 31)) * 31;
        no4 no4Var = this.c;
        int iHashCode2 = (iHashCode + (no4Var == null ? 0 : no4Var.hashCode())) * 31;
        wo6 wo6Var = this.i;
        int iHashCode3 = (iHashCode2 + (wo6Var != null ? wo6Var.hashCode() : 0)) * 31;
        long j = this.d;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31;
        long j4 = this.k;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.l;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.m) * 31) + this.n) * 31;
        long j6 = this.o;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
