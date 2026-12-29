package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class z78 implements q03 {
    public final /* synthetic */ q03 D;
    public boolean E;
    public boolean F;
    public final c47 G = new c47();

    public z78(q03 q03Var) {
        this.D = q03Var;
    }

    @Override // defpackage.q03
    public final float F(long j) {
        return this.D.F(j);
    }

    @Override // defpackage.q03
    public final int G0(float f) {
        return this.D.G0(f);
    }

    @Override // defpackage.q03
    public final long O0(long j) {
        return this.D.O0(j);
    }

    @Override // defpackage.q03
    public final long Q(float f) {
        return this.D.Q(f);
    }

    @Override // defpackage.q03
    public final float R0(long j) {
        return this.D.R0(j);
    }

    @Override // defpackage.q03
    public final float X(int i) {
        return this.D.X(i);
    }

    public final void a() {
        this.F = true;
        c47 c47Var = this.G;
        if (c47Var.isLocked()) {
            c47Var.unlock(null);
        }
    }

    @Override // defpackage.q03
    public final float a0(float f) {
        return this.D.a0(f);
    }

    @Override // defpackage.q03
    public final float b() {
        return this.D.b();
    }

    public final void c() {
        this.E = true;
        c47 c47Var = this.G;
        if (c47Var.isLocked()) {
            c47Var.unlock(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(oj2 oj2Var) {
        x78 x78Var;
        if (oj2Var instanceof x78) {
            x78Var = (x78) oj2Var;
            int i = x78Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                x78Var.F = i - Integer.MIN_VALUE;
            } else {
                x78Var = new x78(this, oj2Var);
            }
        } else {
            x78Var = new x78(this, oj2Var);
        }
        Object obj = x78Var.D;
        int i2 = x78Var.F;
        if (i2 == 0) {
            jy0.F(obj);
            x78Var.F = 1;
            Object objLock = this.G.lock(null, x78Var);
            il2 il2Var = il2.D;
            if (objLock == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj);
        }
        this.E = false;
        this.F = false;
        return oab.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(oj2 oj2Var) {
        y78 y78Var;
        if (oj2Var instanceof y78) {
            y78Var = (y78) oj2Var;
            int i = y78Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                y78Var.F = i - Integer.MIN_VALUE;
            } else {
                y78Var = new y78(this, oj2Var);
            }
        } else {
            y78Var = new y78(this, oj2Var);
        }
        Object obj = y78Var.D;
        int i2 = y78Var.F;
        c47 c47Var = this.G;
        if (i2 == 0) {
            jy0.F(obj);
            if (!this.E && !this.F) {
                y78Var.F = 1;
                Object objLock = c47Var.lock(null, y78Var);
                il2 il2Var = il2.D;
                if (objLock == il2Var) {
                    return il2Var;
                }
            }
            return Boolean.valueOf(this.E);
        }
        if (i2 != 1) {
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        c47Var.unlock(null);
        return Boolean.valueOf(this.E);
    }

    @Override // defpackage.q03
    public final float k0() {
        return this.D.k0();
    }

    @Override // defpackage.q03
    public final float s0(float f) {
        return this.D.s0(f);
    }

    @Override // defpackage.q03
    public final long u(float f) {
        return this.D.u(f);
    }

    @Override // defpackage.q03
    public final long v(long j) {
        return this.D.v(j);
    }
}
