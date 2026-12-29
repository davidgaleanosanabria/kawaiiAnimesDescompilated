package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class yh6 implements Iterable, mm5 {
    public final long D;
    public final long E;
    public final long F;

    public yh6(long j, long j2, long j3) {
        if (j3 == 0) {
            fi3.j("Step must be non-zero.");
            throw null;
        }
        if (j3 == Long.MIN_VALUE) {
            fi3.j("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.D = j;
        if (j3 > 0) {
            if (j < j2) {
                long j4 = j2 % j3;
                long j5 = j % j3;
                long j6 = ((j4 < 0 ? j4 + j3 : j4) - (j5 < 0 ? j5 + j3 : j5)) % j3;
                j2 -= j6 < 0 ? j6 + j3 : j6;
            }
        } else {
            if (j3 >= 0) {
                fi3.j("Step is zero.");
                throw null;
            }
            if (j > j2) {
                long j7 = -j3;
                long j8 = j % j7;
                long j9 = j2 % j7;
                long j10 = ((j8 < 0 ? j8 + j7 : j8) - (j9 < 0 ? j9 + j7 : j9)) % j7;
                j2 += j10 < 0 ? j10 + j7 : j10;
            }
        }
        this.E = j2;
        this.F = j3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof yh6)) {
            return false;
        }
        if (isEmpty() && ((yh6) obj).isEmpty()) {
            return true;
        }
        yh6 yh6Var = (yh6) obj;
        return this.D == yh6Var.D && this.E == yh6Var.E && this.F == yh6Var.F;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Long.hashCode(this.F) + dl4.d(Long.hashCode(this.D) * 31, this.E, 31);
    }

    public boolean isEmpty() {
        long j = this.F;
        long j2 = this.E;
        long j3 = this.D;
        if (j > 0) {
            return j3 > j2;
        }
        return j3 < j2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zh6(this.D, this.E, this.F);
    }

    public String toString() {
        StringBuilder sb;
        long j = this.F;
        long j2 = this.E;
        long j3 = this.D;
        if (j > 0) {
            sb = new StringBuilder();
            sb.append(j3);
            sb.append("..");
            sb.append(j2);
            sb.append(" step ");
            sb.append(j);
        } else {
            sb = new StringBuilder();
            sb.append(j3);
            sb.append(" downTo ");
            sb.append(j2);
            sb.append(" step ");
            sb.append(-j);
        }
        return sb.toString();
    }
}
