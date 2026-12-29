package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class k02 {
    public final long a;

    public /* synthetic */ k02(long j) {
        this.a = j;
    }

    public static final long a(long j, x02 x02Var) {
        ng2 ng2VarQ;
        x02 x02VarE = e(j);
        int i = x02VarE.c;
        int i2 = x02Var.c;
        if ((i | i2) < 0) {
            ng2VarQ = ol.q(x02VarE, x02Var);
        } else {
            x17 x17Var = og2.a;
            int i3 = i | (i2 << 6);
            Object objB = x17Var.b(i3);
            if (objB == null) {
                objB = ol.q(x02VarE, x02Var);
                x17Var.i(i3, objB);
            }
            ng2VarQ = (ng2) objB;
        }
        return ng2VarQ.a(j);
    }

    public static long b(float f, long j) {
        return npc.a(g(j), f(j), d(j), f, e(j));
    }

    public static final float c(long j) {
        float fW;
        float f;
        if ((63 & j) == 0) {
            fW = (float) sb7.W((j >>> 56) & 255);
            f = 255.0f;
        } else {
            fW = (float) sb7.W((j >>> 6) & 1023);
            f = 1023.0f;
        }
        return fW / f;
    }

    public static final float d(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) sb7.W((j >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 16) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - 0.5f;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i4 << 16) | (i3 << 23) | i2);
    }

    public static final x02 e(long j) {
        float[] fArr = a12.a;
        return a12.y[(int) (j & 63)];
    }

    public static final float f(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) sb7.W((j >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 32) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - 0.5f;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i4 << 16) | (i3 << 23) | i2);
    }

    public static final float g(long j) {
        int i;
        int i2;
        int i3;
        long j2 = 63 & j;
        long j3 = j >>> 48;
        if (j2 == 0) {
            return ((float) sb7.W(j3 & 255)) / 255.0f;
        }
        short s = (short) (j3 & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - 0.5f;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i4 << 16) | (i3 << 23) | i2);
    }

    public static String h(long j) {
        float fG = g(j);
        float f = f(j);
        float fD = d(j);
        float fC = c(j);
        String str = e(j).a;
        StringBuilder sbR = rz1.r("Color(", fG, ", ", f, ", ");
        rz1.x(sbR, fD, ", ", fC, ", ");
        return rz1.o(sbR, str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k02) {
            return this.a == ((k02) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return h(this.a);
    }
}
