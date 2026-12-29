package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dq4 extends iq4 {
    public final byte d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;
    public final zh3 q;
    public final g45 r;
    public final g45 s;
    public final yr8 t;
    public final long u;
    public final cq4 v;
    public final g45 w;
    public final aq4 x;

    /* JADX WARN: Multi-variable type inference failed */
    public dq4(int i, String str, List list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, zh3 zh3Var, List list2, List list3, cq4 cq4Var, Map map, List list4, aq4 aq4Var) {
        long j6;
        super(str, z3, list);
        this.d = i;
        this.h = j2;
        this.g = z;
        this.i = z2;
        this.j = i2;
        this.k = j3;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z5;
        this.q = zh3Var;
        this.r = g45.x(list2);
        this.s = g45.x(list3);
        this.t = yr8.b(map);
        this.w = g45.x(list4);
        this.x = aq4Var;
        if (!list3.isEmpty()) {
            yp4 yp4Var = (yp4) vc5.A(list3);
            j6 = yp4Var.H + yp4Var.F;
            this.u = j6;
        } else if (list2.isEmpty()) {
            this.u = 0L;
            j6 = 0;
        } else {
            aq4 aq4Var2 = (aq4) vc5.A(list2);
            j6 = aq4Var2.H + aq4Var2.F;
            this.u = j6;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(j6, j) : Math.max(0L, j6 + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = cq4Var;
    }
}
