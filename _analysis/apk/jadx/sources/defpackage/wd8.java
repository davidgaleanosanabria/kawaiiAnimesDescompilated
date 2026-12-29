package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wd8 {
    public final long a;
    public final qp7 b;
    public final qp7 c;
    public final qp7 d;
    public final h53 e;

    public wd8(dy7 dy7Var, long j, hl2 hl2Var) {
        dy7 dy7Var2;
        h53 h53Var;
        hl2Var.getClass();
        this.a = j;
        this.b = new qp7(0L);
        this.c = new qp7(0L);
        this.d = new qp7(-9223372036854775807L);
        if (dy7Var != null) {
            dy7Var2 = dy7Var;
            h53Var = new h53(dy7Var2, hl2Var, new sd8(this, dy7Var, (byte) 0), new m97(dy7Var, (byte) 10), new sd8(this, dy7Var, (byte) 1));
        } else {
            dy7Var2 = dy7Var;
            h53Var = null;
        }
        this.e = h53Var;
        if (j < 0) {
            fi3.j("Failed requirement.");
            throw null;
        }
        if (dy7Var2 != null) {
            c(dy7Var2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final il2 a(oj2 oj2Var) {
        td8 td8Var;
        if (oj2Var instanceof td8) {
            td8Var = (td8) oj2Var;
            int i = td8Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                td8Var.F = i - Integer.MIN_VALUE;
            } else {
                td8Var = new td8(this, oj2Var);
            }
        } else {
            td8Var = new td8(this, oj2Var);
        }
        Object obj = td8Var.D;
        int i2 = td8Var.F;
        if (i2 != 0) {
            if (i2 == 1) {
                throw hb6.d(obj);
            }
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        h53 h53Var = this.e;
        if (h53Var == null) {
            return null;
        }
        td8Var.F = 1;
        h53Var.c(td8Var);
        return il2.D;
    }

    public final long b(dy7 dy7Var, vd4 vd4Var) {
        long jLongValue = ((Number) vd4Var.invoke(dy7Var)).longValue();
        long j = this.a;
        return (j == 0 || jLongValue % j == 0) ? jLongValue : ((jLongValue + 10) / j) * j;
    }

    public final void c(dy7 dy7Var) {
        this.b.i(b(dy7Var, ud8.D));
        this.c.i(b(dy7Var, vd8.D));
        dy7Var.getClass();
        ev3 ev3Var = (ev3) dy7Var;
        this.d.i(ev3Var.s(16) ? ev3Var.o() : -9223372036854775807L);
    }
}
