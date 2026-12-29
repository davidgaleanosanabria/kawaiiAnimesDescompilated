package defpackage;

import androidx.work.impl.Scheduler;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w02 {
    public static final pj3 a = new pj3(new gh3(29), 1);

    public static final long a(t02 t02Var, long j) {
        long j2 = t02Var.a;
        long j3 = t02Var.U;
        long j4 = t02Var.Q;
        long j5 = t02Var.M;
        long j6 = t02Var.q;
        if (f9b.a(j, j2)) {
            return t02Var.b;
        }
        if (f9b.a(j, t02Var.f)) {
            return t02Var.g;
        }
        if (f9b.a(j, t02Var.j)) {
            return t02Var.k;
        }
        if (f9b.a(j, t02Var.n)) {
            return t02Var.o;
        }
        if (f9b.a(j, t02Var.w)) {
            return t02Var.x;
        }
        if (f9b.a(j, t02Var.c)) {
            return t02Var.d;
        }
        if (f9b.a(j, t02Var.h)) {
            return t02Var.i;
        }
        if (f9b.a(j, t02Var.l)) {
            return t02Var.m;
        }
        if (f9b.a(j, t02Var.y)) {
            return t02Var.z;
        }
        if (f9b.a(j, t02Var.u)) {
            return t02Var.v;
        }
        if (!f9b.a(j, t02Var.p)) {
            if (f9b.a(j, t02Var.r)) {
                return t02Var.s;
            }
            if (!f9b.a(j, t02Var.D) && !f9b.a(j, t02Var.F) && !f9b.a(j, t02Var.G) && !f9b.a(j, t02Var.H) && !f9b.a(j, t02Var.I) && !f9b.a(j, t02Var.J) && !f9b.a(j, t02Var.E)) {
                if (f9b.a(j, t02Var.K) || f9b.a(j, t02Var.L)) {
                    return j5;
                }
                if (f9b.a(j, t02Var.O) || f9b.a(j, t02Var.P)) {
                    return j4;
                }
                return (f9b.a(j, t02Var.S) || f9b.a(j, t02Var.T)) ? j3 : npc.a(0.0f, 0.0f, 0.0f, 0.0f, a12.u);
            }
        }
        return j6;
    }

    /* JADX INFO: renamed from: applyTonalElevation-RFCenO8, reason: not valid java name */
    public static final long m442applyTonalElevationRFCenO8(t02 t02Var, long j, float f, ae2 ae2Var, int i) {
        return (f9b.a(j, t02Var.p) && ((Boolean) ((yf4) ae2Var).l(a)).booleanValue()) ? d(t02Var, f) : j;
    }

    public static final long b(t02 t02Var, int i) {
        if (i == 0) {
            return t02Var.n;
        }
        if (i == 1) {
            return t02Var.w;
        }
        if (i == 2) {
            return t02Var.y;
        }
        if (i == 3) {
            return t02Var.v;
        }
        if (i == 4) {
            return t02Var.e;
        }
        if (i == 5) {
            return t02Var.u;
        }
        if (i == 6) {
            return t02Var.o;
        }
        if (i == 7) {
            return t02Var.x;
        }
        if (i == 8) {
            return t02Var.z;
        }
        if (i == 9) {
            return t02Var.b;
        }
        if (i == 10) {
            return t02Var.d;
        }
        if (i == 13) {
            return t02Var.g;
        }
        if (i == 14) {
            return t02Var.i;
        }
        if (i == 17) {
            return t02Var.q;
        }
        if (i == 18) {
            return t02Var.s;
        }
        if (i == 42) {
            return t02Var.t;
        }
        if (i == 19) {
            return t02Var.k;
        }
        if (i == 20) {
            return t02Var.m;
        }
        if (i == 23) {
            return t02Var.A;
        }
        if (i == 24) {
            return t02Var.B;
        }
        if (i == 25) {
            return t02Var.a;
        }
        if (i == 26) {
            return t02Var.c;
        }
        if (i == 29) {
            return t02Var.C;
        }
        if (i == 30) {
            return t02Var.f;
        }
        if (i == 31) {
            return t02Var.h;
        }
        if (i == 34) {
            return t02Var.p;
        }
        if (i == 43) {
            return t02Var.r;
        }
        if (i == 35) {
            return t02Var.D;
        }
        if (i == 36) {
            return t02Var.F;
        }
        if (i == 37) {
            return t02Var.G;
        }
        if (i == 38) {
            return t02Var.H;
        }
        if (i == 39) {
            return t02Var.I;
        }
        if (i == 40) {
            return t02Var.J;
        }
        if (i == 41) {
            return t02Var.E;
        }
        if (i == 44) {
            return t02Var.j;
        }
        if (i == 45) {
            return t02Var.l;
        }
        if (i == 27) {
            return t02Var.K;
        }
        if (i == 28) {
            return t02Var.L;
        }
        if (i == 11) {
            return t02Var.M;
        }
        if (i == 12) {
            return t02Var.N;
        }
        if (i == 32) {
            return t02Var.O;
        }
        if (i == 33) {
            return t02Var.P;
        }
        if (i == 15) {
            return t02Var.Q;
        }
        if (i == 16) {
            return t02Var.R;
        }
        if (i == 46) {
            return t02Var.S;
        }
        if (i == 47) {
            return t02Var.T;
        }
        if (i == 21) {
            return t02Var.U;
        }
        if (i == 22) {
            return t02Var.V;
        }
        float[] fArr = a12.a;
        return npc.a(0.0f, 0.0f, 0.0f, 0.0f, a12.u);
    }

    public static t02 c(long j, long j2, long j3, long j4, int i) {
        long jC = npc.c(232, 222, 248);
        long jC2 = npc.c(33, 0, 93);
        long jC3 = npc.c(29, 27, 32);
        long jC4 = npc.c(49, 17, 29);
        long jC5 = npc.c(29, 25, 43);
        long jC6 = npc.c(103, 80, 164);
        long jC7 = npc.c(255, ModuleDescriptor.MODULE_VERSION, 228);
        long jC8 = npc.c(208, 188, 255);
        long jC9 = npc.c(254, 247, 255);
        long jC10 = npc.c(255, 255, 255);
        long jC11 = npc.c(234, 221, 255);
        return new t02(jC6, jC10, jC11, (i & 8) != 0 ? jC2 : j, jC8, npc.c(98, 91, 113), jC10, jC, (i & 256) != 0 ? jC5 : j2, npc.c(125, 82, 96), jC10, jC7, (i & 4096) != 0 ? jC4 : j3, jC9, jC3, jC9, jC3, npc.c(231, 224, 236), npc.c(73, 69, 79), jC6, npc.c(50, 47, 53), npc.c(245, 239, 247), npc.c(179, 38, 30), jC10, npc.c(249, 222, 220), (i & 33554432) != 0 ? npc.c(65, 14, 11) : j4, npc.c(121, 116, 126), npc.c(202, 196, 208), npc.c(0, 0, 0), jC9, npc.c(222, ModuleDescriptor.MODULE_VERSION, 225), npc.c(243, 237, 247), npc.c(236, 230, 240), npc.c(230, 224, 233), npc.c(247, 242, 250), jC10, jC11, jC8, jC2, npc.c(79, 55, 139), jC, npc.c(204, 194, 220), jC5, npc.c(74, 68, 88), jC7, npc.c(239, 184, Scheduler.MAX_GREEDY_SCHEDULER_LIMIT), jC4, npc.c(99, 59, 72));
    }

    /* JADX INFO: renamed from: contentColorFor-ek8zF_U, reason: not valid java name */
    public static final long m443contentColorForek8zF_U(long j, ae2 ae2Var, int i) {
        yf4 yf4Var = (yf4) ae2Var;
        yf4Var.n0(89374138);
        long jA = a(km6.a.getColorScheme(yf4Var, 6), j);
        if (jA == 16) {
            jA = ((k02) yf4Var.l(lh2.a)).a;
        }
        yf4Var.t(false);
        return jA;
    }

    public static final long d(t02 t02Var, float f) {
        return ke3.b(f, 0.0f) ? t02Var.p : npc.o(k02.b(((((float) Math.log(f + 1.0f)) * 4.5f) + 2.0f) / 100.0f, t02Var.t), t02Var.p);
    }

    public static final long getValue(int i, ae2 ae2Var, int i2) {
        return b(km6.a.getColorScheme(ae2Var, 6), i);
    }
}
