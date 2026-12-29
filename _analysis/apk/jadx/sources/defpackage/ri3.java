package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ri3 implements Comparable {
    public static final mj4 E = new mj4(12);
    public static final long F = po2.r(4611686018427387903L);
    public static final long G = po2.r(-4611686018427387903L);
    public static final long H = 9223372036854759646L;
    public final long D;

    public /* synthetic */ ri3(long j) {
        this.D = j;
    }

    public static final long a(long j, long j2) {
        long j3 = j2 / 1000000;
        long jB = po2.b(j, j3);
        if (-4611686018426L > jB || jB >= 4611686018427L) {
            return po2.r(jB);
        }
        return po2.s((jB * 1000000) + (j2 - (j3 * 1000000)));
    }

    public static final void b(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strZ0 = r5a.Z0(i3, String.valueOf(i2));
            int i4 = -1;
            int length = strZ0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strZ0.charAt(length) == '0') {
                        if (i5 < 0) {
                            break;
                        } else {
                            length = i5;
                        }
                    } else {
                        i4 = length;
                        break;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strZ0, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strZ0, 0, i6);
            }
        }
        sb.append(str);
    }

    public static final /* synthetic */ ri3 c(long j) {
        return new ri3(j);
    }

    public static int d(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return vc5.g(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    public static final long e(long j) {
        return ((((int) j) & 1) != 1 || g(j)) ? j(j, vi3.MILLISECONDS) : j >> 1;
    }

    public static final int f(long j) {
        if (g(j)) {
            return 0;
        }
        int i = ((int) j) & 1;
        long j2 = j >> 1;
        return (int) (i == 1 ? (j2 % 1000) * 1000000 : j2 % 1000000000);
    }

    public static final boolean g(long j) {
        return j == F || j == G;
    }

    public static final long h(long j, long j2) {
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? a(j >> 1, j2 >> 1) : a(j2 >> 1, j >> 1);
        }
        long j3 = j >> 1;
        long j4 = j2 >> 1;
        if (i == 0) {
            long j5 = j3 + j4;
            return (-4611686018426999999L > j5 || j5 >= 4611686018427000000L) ? po2.r(j5 / 1000000) : po2.s(j5);
        }
        long jB = po2.b(j3, j4);
        if (jB == 9223372036854759646L) {
            fi3.j("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (jB == 4611686018427387903L || jB == -4611686018427387903L) {
            return po2.r(jB);
        }
        return (-4611686018426L > jB || jB >= 4611686018427L) ? po2.r(uc5.l(jB, -4611686018427387903L, 4611686018427387903L)) : po2.s(jB * 1000000);
    }

    public static final double i(long j) {
        if (j == F) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == G) {
            return Double.NEGATIVE_INFINITY;
        }
        double d = j >> 1;
        TimeUnit timeUnit = ((((int) j) & 1) == 0 ? vi3.NANOSECONDS : vi3.MILLISECONDS).D;
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        long jConvert = timeUnit2.convert(1L, timeUnit);
        return jConvert > 0 ? d * jConvert : d / timeUnit.convert(1L, timeUnit2);
    }

    public static final long j(long j, vi3 vi3Var) {
        if (j == F) {
            return Long.MAX_VALUE;
        }
        if (j == G) {
            return Long.MIN_VALUE;
        }
        return vi3Var.D.convert(j >> 1, ((((int) j) & 1) == 0 ? vi3.NANOSECONDS : vi3.MILLISECONDS).D);
    }

    public static String k(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == F) {
            return "Infinity";
        }
        if (j == G) {
            return "-Infinity";
        }
        int i = 0;
        boolean z = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (j < 0) {
            j = l(j);
        }
        long j2 = j(j, vi3.DAYS);
        int iJ = g(j) ? 0 : (int) (j(j, vi3.HOURS) % 24);
        int iJ2 = g(j) ? 0 : (int) (j(j, vi3.MINUTES) % 60);
        int iJ3 = g(j) ? 0 : (int) (j(j, vi3.SECONDS) % 60);
        int iF = f(j);
        boolean z2 = j2 != 0;
        boolean z3 = iJ != 0;
        boolean z4 = iJ2 != 0;
        boolean z5 = (iJ3 == 0 && iF == 0) ? false : true;
        if (z2) {
            sb.append(j2);
            sb.append('d');
            i = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iJ);
            sb.append('h');
            i = i2;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iJ2);
            sb.append('m');
            i = i3;
        }
        if (z5) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (iJ3 != 0 || z2 || z3 || z4) {
                b(sb, iJ3, iF, 9, "s", false);
            } else if (iF >= 1000000) {
                b(sb, iF / 1000000, iF % 1000000, 6, "ms", false);
            } else if (iF >= 1000) {
                b(sb, iF / 1000, iF % 1000, 3, "us", false);
            } else {
                sb.append(iF);
                sb.append("ns");
            }
            i = i4;
        }
        if (z && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final long l(long j) {
        long j2 = ((-(j >> 1)) << 1) + ((long) (((int) j) & 1));
        int i = ti3.a;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return d(this.D, ((ri3) obj).D);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ri3) {
            return this.D == ((ri3) obj).D;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.D);
    }

    public final String toString() {
        return k(this.D);
    }
}
