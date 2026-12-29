package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class a68 implements b46 {
    public final int a;
    public final b68 b;
    public final vd4 c;
    public xg2 d;
    public j7a e;
    public i7a f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Object j;
    public boolean k;
    public z58 l;
    public boolean m;
    public long n;
    public long o;
    public long p = vx6.a();
    public boolean q;
    public final /* synthetic */ ym0 r;

    public a68(ym0 ym0Var, int i, b68 b68Var, vd4 vd4Var) {
        this.r = ym0Var;
        this.a = i;
        this.b = b68Var;
        this.c = vd4Var;
    }

    @Override // defpackage.b46
    public final void a() {
        this.m = true;
    }

    public final void b() {
        i7a i7aVar = this.f;
        if (i7aVar != null) {
            i7aVar.cancel();
        }
        this.f = null;
        j7a j7aVar = this.e;
        if (j7aVar != null) {
            j7aVar.a();
        }
        this.e = null;
        this.l = null;
    }

    public final boolean c(ty tyVar) {
        boolean zD;
        if (!this.r.D) {
            return false;
        }
        if (this.m) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                zD = d(tyVar);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            zD = d(tyVar);
        }
        i6c.V(-1L, "compose:lazy:prefetch:execute:item");
        return zD;
    }

    @Override // defpackage.b46
    public final void cancel() {
        if (this.h) {
            return;
        }
        this.h = true;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:99:0x01cb  */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final boolean d(ty tyVar) {
        ?? r12;
        int i = this.a;
        long j = i;
        i6c.V(j, "compose:lazy:prefetch:execute:item");
        q36 q36Var = (q36) ((o36) this.r.E).b.invoke();
        if (!this.h) {
            int iB = q36Var.b();
            if (i >= 0 && i < iB) {
                Object objA = q36Var.a(i);
                Object obj = this.j;
                if (obj != null && !objA.equals(obj)) {
                    b();
                    return false;
                }
                Object objC = q36Var.c(i);
                b68 b68Var = this.b;
                vw0 vw0Var = (vw0) b68Var.F;
                if (b68Var.E != objC || vw0Var == null) {
                    z27 z27Var = (z27) b68Var.D;
                    Object objG = z27Var.g(objC);
                    Object obj2 = objG;
                    if (objG == null) {
                        vw0 vw0Var2 = new vw0();
                        vw0Var2.e = -1;
                        z27Var.m(objC, vw0Var2);
                        obj2 = vw0Var2;
                    }
                    vw0Var = (vw0) obj2;
                    b68Var.E = objC;
                    b68Var.F = vw0Var;
                }
                e();
                long jA = tyVar.a();
                this.n = jA;
                this.p = vx6.a();
                this.o = 0L;
                i6c.V(jA, "compose:lazy:prefetch:available_time_nanos");
                if (!e()) {
                    if (g(this.n, vw0Var.a + vw0Var.b)) {
                        Trace.beginSection("compose:lazy:prefetch:compose");
                        try {
                            f(objA, objC, vw0Var);
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                    if (!e()) {
                        return true;
                    }
                }
                if (this.f != null) {
                    if (!g(this.n, vw0Var.c)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:apply");
                    try {
                        i7a i7aVar = this.f;
                        if (i7aVar == null) {
                            throw new IllegalArgumentException("Nothing to apply!");
                        }
                        this.e = i7aVar.apply();
                        this.f = null;
                        this.i = true;
                        Trace.endSection();
                        h();
                        vw0Var.c = vw0.a(this.o, vw0Var.c);
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (!this.k) {
                    if (this.n <= r13) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        j7a j7aVar = this.e;
                        if (j7aVar == null) {
                            throw dl4.e("Should precompose before resolving nested prefetch states");
                        }
                        yo8 yo8Var = new yo8();
                        j7aVar.e(new bg(yo8Var, (byte) 5));
                        List list = (List) yo8Var.D;
                        this.l = list != null ? new z58(this, list) : null;
                        this.k = true;
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                z58 z58Var = this.l;
                if (z58Var != null) {
                    int i2 = vw0Var.e;
                    boolean z = this.m;
                    List[] listArr = z58Var.b;
                    int i3 = z58Var.c;
                    List list2 = z58Var.a;
                    if (i3 < list2.size()) {
                        if (z58Var.f.h) {
                            p75.c("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                        try {
                            int size = list2.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                ((c46) list2.get(i4)).d = i2;
                            }
                            Trace.endSection();
                            Trace.beginSection("compose:lazy:prefetch:nested");
                            while (z58Var.c < list2.size()) {
                                try {
                                    if (listArr[z58Var.c] == null) {
                                        if (tyVar.a() <= r13) {
                                            Trace.endSection();
                                            return true;
                                        }
                                        int i5 = z58Var.c;
                                        c46 c46Var = (c46) list2.get(i5);
                                        vd4 vd4Var = c46Var.a;
                                        a46 a46Var = new a46(c46Var, c46Var.d);
                                        vd4Var.invoke(a46Var);
                                        ArrayList arrayList = a46Var.b;
                                        c46Var.f = arrayList.size();
                                        listArr[i5] = arrayList;
                                    }
                                    List list3 = listArr[z58Var.c];
                                    list3.getClass();
                                    while (z58Var.d < list3.size()) {
                                        a68 a68Var = (a68) list3.get(z58Var.d);
                                        if (z) {
                                            a68 a68Var2 = a68Var != null ? a68Var : null;
                                            if (a68Var2 != null) {
                                                r12 = 1;
                                                a68Var2.m = true;
                                            } else {
                                                r12 = 1;
                                            }
                                        } else {
                                            r12 = 1;
                                        }
                                        z58Var.e = r12;
                                        if (a68Var.c(tyVar)) {
                                            Trace.endSection();
                                            return r12;
                                        }
                                        z58Var.d += r12;
                                    }
                                    z58Var.d = 0;
                                    z58Var.c++;
                                } catch (Throwable th4) {
                                    Trace.endSection();
                                    throw th4;
                                }
                            }
                            Trace.endSection();
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                }
                z58 z58Var2 = this.l;
                if (z58Var2 != null && z58Var2.e) {
                    h();
                    i6c.V(j, "compose:lazy:prefetch:execute:item");
                    z58 z58Var3 = this.l;
                    if (z58Var3 != null) {
                        z58Var3.e = false;
                    }
                }
                xg2 xg2Var = this.d;
                if (!this.g && xg2Var != null) {
                    if (!g(this.n, vw0Var.d)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        long j2 = xg2Var.a;
                        if (this.h) {
                            p75.a("Callers should check whether the request is still valid before calling performMeasure()");
                        }
                        if (this.g) {
                            p75.a("Request was already measured!");
                        }
                        this.g = true;
                        j7a j7aVar2 = this.e;
                        if (j7aVar2 == null) {
                            throw dl4.e("performComposition() must be called before performMeasure()");
                        }
                        int iC = j7aVar2.c();
                        for (int i6 = 0; i6 < iC; i6++) {
                            j7aVar2.d(i6, j2);
                        }
                        Trace.endSection();
                        h();
                        vw0Var.d = vw0.a(this.o, vw0Var.d);
                        vd4 vd4Var2 = this.c;
                        if (vd4Var2 != null) {
                            vd4Var2.invoke(this);
                        }
                    } catch (Throwable th6) {
                        Trace.endSection();
                        throw th6;
                    }
                }
                z58 z58Var4 = this.l;
                if (this.g && this.k && z58Var4 != null) {
                    List list4 = z58Var4.a;
                    int size2 = list4.size();
                    int iMin = Integer.MAX_VALUE;
                    for (int i7 = 0; i7 < size2; i7++) {
                        iMin = Math.min(iMin, ((c46) list4.get(i7)).e);
                    }
                    if (iMin == Integer.MAX_VALUE) {
                        iMin = 0;
                    }
                    int i8 = vw0Var.e;
                    vw0Var.e = i8 == -1 ? iMin : ((i8 * 3) + iMin) / 4;
                    int size3 = list4.size();
                    int iMin2 = Integer.MAX_VALUE;
                    for (int i9 = 0; i9 < size3; i9++) {
                        iMin2 = Math.min(iMin2, ((c46) list4.get(i9)).f);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        iMin2 = 0;
                    }
                    if (iMin2 < iMin) {
                        vw0Var.d = 0L;
                    }
                }
                return false;
            }
        }
        b();
        return false;
    }

    public final boolean e() {
        i7a i7aVar;
        return this.i || ((i7aVar = this.f) != null && i7aVar.S0());
    }

    public final void f(Object obj, Object obj2, vw0 vw0Var) {
        i7a i95Var;
        i7a i7aVar = this.f;
        if (i7aVar == null) {
            ym0 ym0Var = this.r;
            ge4 ge4VarA = ((o36) ym0Var.E).a(this.a, obj, obj2);
            uz5 uz5VarA = ((k7a) ym0Var.F).a();
            if (uz5VarA.D.J()) {
                uz5VarA.m(obj, ge4VarA, true);
                i95Var = new i95(uz5VarA, obj, (byte) 3);
            } else {
                i95Var = new ie5(uz5VarA, obj, (byte) 2);
            }
            i7aVar = i95Var;
            this.f = i7aVar;
            this.j = obj;
        }
        this.q = false;
        while (!i7aVar.S0() && !this.q) {
            i7aVar.r(new zp((Object) this, (Object) vw0Var, (byte) 10));
        }
        h();
        boolean z = this.q;
        long j = this.o;
        if (z) {
            vw0Var.b = vw0.a(j, vw0Var.b);
        } else {
            vw0Var.a = vw0.a(j, vw0Var.a);
        }
    }

    public final boolean g(long j, long j2) {
        if (this.m) {
            j2 = 0;
        }
        return j > j2;
    }

    public final void h() {
        long jA = vx6.a();
        long jD = jna.d(jA, this.p);
        long j = jD >> 1;
        mj4 mj4Var = ri3.E;
        if ((((int) jD) & 1) != 0) {
            if (j > 9223372036854L) {
                j = Long.MAX_VALUE;
            } else {
                j = j < -9223372036854L ? Long.MIN_VALUE : j * 1000000;
            }
        }
        this.o = j;
        long j2 = this.n - j;
        this.n = j2;
        this.p = jA;
        i6c.V(j2, "compose:lazy:prefetch:available_time_nanos");
    }

    public final String toString() {
        xg2 xg2Var = this.d;
        boolean zE = e();
        boolean z = this.g;
        boolean z2 = this.h;
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.a);
        sb.append(", constraints = ");
        sb.append(xg2Var);
        sb.append(", isComposed = ");
        ll7.u(sb, zE, ", isMeasured = ", z, ", isCanceled = ");
        return ll7.p(" }", sb, z2);
    }
}
