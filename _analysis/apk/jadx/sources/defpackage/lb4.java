package defpackage;

import androidx.work.impl.Scheduler;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class lb4 implements Comparable {
    public static final lb4 E;
    public static final lb4 F;
    public static final lb4 G;
    public static final lb4 H;
    public static final lb4 I;
    public static final lb4 J;
    public static final lb4 K;
    public static final lb4 L;
    public static final lb4 M;
    public static final lb4 N;
    public final int D;

    static {
        lb4 lb4Var = new lb4(100);
        lb4 lb4Var2 = new lb4(Scheduler.MAX_GREEDY_SCHEDULER_LIMIT);
        lb4 lb4Var3 = new lb4(300);
        lb4 lb4Var4 = new lb4(400);
        E = lb4Var4;
        lb4 lb4Var5 = new lb4(500);
        F = lb4Var5;
        lb4 lb4Var6 = new lb4(600);
        G = lb4Var6;
        lb4 lb4Var7 = new lb4(700);
        lb4 lb4Var8 = new lb4(800);
        lb4 lb4Var9 = new lb4(900);
        H = lb4Var3;
        I = lb4Var4;
        J = lb4Var5;
        K = lb4Var6;
        L = lb4Var7;
        M = lb4Var8;
        N = lb4Var9;
        vec.H(lb4Var, lb4Var2, lb4Var3, lb4Var4, lb4Var5, lb4Var6, lb4Var7, lb4Var8, lb4Var9);
    }

    public lb4(int i) {
        this.D = i;
        boolean z = false;
        if (1 <= i && i < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        n75.a("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(lb4 lb4Var) {
        return vc5.f(this.D, lb4Var.D);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof lb4) {
            return this.D == ((lb4) obj).D;
        }
        return false;
    }

    public final int hashCode() {
        return this.D;
    }

    public final String toString() {
        return dl4.h(this.D, "FontWeight(weight=", ")");
    }
}
