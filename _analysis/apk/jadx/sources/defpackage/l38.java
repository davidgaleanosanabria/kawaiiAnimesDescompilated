package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class l38 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final float e;
    public final long f;
    public final long g;
    public final boolean h;
    public final byte i;
    public final long j;
    public final float k;
    public final long l;
    public final List m;
    public final long n;
    public boolean o;
    public boolean p;
    public l38 q;

    /* JADX WARN: Multi-variable type inference failed */
    public l38(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6, float f2, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = f;
        this.f = j4;
        this.g = j5;
        this.h = z2;
        this.i = i;
        this.j = j6;
        this.k = f2;
        this.l = j7;
        this.n = 0L;
        this.o = z3;
        this.p = z3;
    }

    public final void a() {
        l38 l38Var = this.q;
        if (l38Var == null) {
            this.o = true;
            this.p = true;
        } else if (l38Var != null) {
            l38Var.a();
        }
    }

    public final List b() {
        List list = this.m;
        return list == null ? im3.D : list;
    }

    public final boolean c() {
        l38 l38Var = this.q;
        if (l38Var != null) {
            return l38Var.c();
        }
        return this.o || this.p;
    }

    public final String toString() {
        String strB = k38.b(this.a);
        String strH = zg7.h(this.c);
        String strH2 = zg7.h(this.g);
        boolean zC = c();
        String strA = t38.a(this.i);
        List listB = b();
        String strH3 = zg7.h(this.j);
        String strH4 = zg7.h(this.l);
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append(strB);
        sb.append(", uptimeMillis=");
        sb.append(this.b);
        sb.append(", position=");
        sb.append(strH);
        sb.append(", pressed=");
        sb.append(this.d);
        sb.append(", pressure=");
        sb.append(this.e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f);
        sb.append(", previousPosition=");
        sb.append(strH2);
        sb.append(", previousPressed=");
        sb.append(this.h);
        sb.append(", isConsumed=");
        sb.append(zC);
        sb.append(", type=");
        sb.append(strA);
        sb.append(", historical=");
        sb.append(listB);
        sb.append(", scrollDelta=");
        sb.append(strH3);
        sb.append(", scaleFactor=");
        sb.append(this.k);
        return ll7.q(sb, ", panOffset=", strH4, ")");
    }

    public l38(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, List list, long j6, float f2, long j7, long j8) {
        this(j, j2, j3, z, f, j4, j5, z2, z3, i, j6, f2, j7);
        this.m = list;
        this.n = j8;
    }
}
