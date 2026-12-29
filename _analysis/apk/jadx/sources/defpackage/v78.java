package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class v78 {
    public final sp7 a = bw9.a(null);
    public final sp7 b = bw9.a(Boolean.TRUE);
    public boolean c;
    public dy7 d;
    public Object e;

    static {
        bp6.a("media3.ui.compose");
    }

    public v78(boolean z) {
        this.c = z;
    }

    public static jr9 a(dy7 dy7Var) {
        if (dy7Var == null) {
            return null;
        }
        ev3 ev3Var = (ev3) dy7Var;
        ev3Var.L();
        float f = ev3Var.a0.a;
        ev3Var.L();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(ev3Var.a0.b)) & 4294967295L);
        int i = (int) (jFloatToRawIntBits >> 32);
        if (Float.intBitsToFloat(i) == 0.0f) {
            return null;
        }
        int i2 = (int) (4294967295L & jFloatToRawIntBits);
        if (Float.intBitsToFloat(i2) == 0.0f) {
            return null;
        }
        ev3Var.L();
        float f2 = ev3Var.a0.c;
        double d = f2;
        if (d < 1.0d) {
            jFloatToRawIntBits = jr9.a(jFloatToRawIntBits, Float.intBitsToFloat(i) * f2, 0.0f, 2);
        } else if (d > 1.0d) {
            jFloatToRawIntBits = jr9.a(jFloatToRawIntBits, 0.0f, Float.intBitsToFloat(i2) / f2, 1);
        }
        return new jr9(jFloatToRawIntBits);
    }

    public final void b(dy7 dy7Var) {
        if (dy7Var == null) {
            d(((Boolean) this.b.getValue()).booleanValue() || !this.c);
            return;
        }
        ev3 ev3Var = (ev3) dy7Var;
        boolean z = ev3Var.s(30) && !ev3Var.m().a.isEmpty();
        if (!this.c && !z) {
            d(true);
        }
        if (z) {
            if (ev3Var.s(30) && ev3Var.m().a(2)) {
                return;
            }
            if (ev3Var.s(30) && ev3Var.m().a(3)) {
                d(false);
            } else {
                d(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(dy7 dy7Var, oj2 oj2Var) {
        u78 u78Var;
        if (oj2Var instanceof u78) {
            u78Var = (u78) oj2Var;
            int i = u78Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                u78Var.F = i - Integer.MIN_VALUE;
            } else {
                u78Var = new u78(this, oj2Var);
            }
        } else {
            u78Var = new u78(this, oj2Var);
        }
        Object obj = u78Var.D;
        il2 il2Var = il2.D;
        int i2 = u78Var.F;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj);
                throw new b72((byte) 4);
            }
            jy0.F(obj);
            e(dy7Var);
            if (dy7Var == null) {
                e(null);
                return oab.a;
            }
            o68 o68Var = new o68(this, dy7Var, (byte) 3);
            u78Var.F = 1;
            rd8.n(dy7Var, o68Var, u78Var);
            return il2Var;
        } catch (Throwable th) {
            e(null);
            throw th;
        }
    }

    public final void d(boolean z) {
        this.b.setValue(Boolean.valueOf(z));
    }

    public final void e(dy7 dy7Var) {
        this.d = dy7Var;
        if (dy7Var != null || !this.c) {
            this.a.setValue(a(dy7Var));
        }
        b(dy7Var);
    }
}
