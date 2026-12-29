package defpackage;

import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xg1 {
    public final int a;
    public final String b;
    public final TreeSet c = new TreeSet();
    public final ArrayList d = new ArrayList();
    public gu2 e;

    public xg1(int i, String str, gu2 gu2Var) {
        this.a = i;
        this.b = str;
        this.e = gu2Var;
    }

    public final long a(long j, long j2) {
        i6c.p(j >= 0);
        i6c.p(j2 >= 0);
        yp9 yp9VarB = b(j, j2);
        long j3 = yp9VarB.F;
        if (!yp9VarB.G) {
            if (j3 == -1) {
                j3 = Long.MAX_VALUE;
            }
            return -Math.min(j3, j2);
        }
        long j4 = j + j2;
        long j5 = j4 >= 0 ? j4 : Long.MAX_VALUE;
        long jMax = yp9VarB.E + j3;
        if (jMax < j5) {
            for (yp9 yp9Var : this.c.tailSet(yp9VarB, false)) {
                long j6 = yp9Var.E;
                if (j6 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j6 + yp9Var.F);
                if (jMax >= j5) {
                    break;
                }
            }
        }
        return Math.min(jMax - j, j2);
    }

    public final yp9 b(long j, long j2) {
        long jMin = j2;
        yp9 yp9Var = new yp9(this.b, j, -1L, -9223372036854775807L, null);
        TreeSet treeSet = this.c;
        yp9 yp9Var2 = (yp9) treeSet.floor(yp9Var);
        if (yp9Var2 != null && yp9Var2.E + yp9Var2.F > j) {
            return yp9Var2;
        }
        yp9 yp9Var3 = (yp9) treeSet.ceiling(yp9Var);
        if (yp9Var3 != null) {
            long j3 = yp9Var3.E - j;
            jMin = jMin == -1 ? j3 : Math.min(j3, jMin);
        }
        return new yp9(this.b, j, jMin, -9223372036854775807L, null);
    }

    public final boolean c(long j, long j2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return false;
            }
            wg1 wg1Var = (wg1) arrayList.get(i);
            long j3 = wg1Var.a;
            long j4 = wg1Var.b;
            if (j4 == -1) {
                if (j >= j3) {
                    return true;
                }
            } else if (j2 != -1 && j3 <= j && j + j2 <= j3 + j4) {
                return true;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xg1.class != obj.getClass()) {
            return false;
        }
        xg1 xg1Var = (xg1) obj;
        return this.a == xg1Var.a && this.b.equals(xg1Var.b) && this.c.equals(xg1Var.c) && this.e.equals(xg1Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ll7.e(this.a * 31, 31, this.b);
    }
}
