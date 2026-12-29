package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class tl2 implements jc1 {
    public final jc1 b;
    public final n81 c = new n81();
    public long d;
    public long e;

    public tl2(jc1 jc1Var) {
        this.b = jc1Var;
    }

    @Override // defpackage.jc1
    public final void a(Throwable th) {
        this.b.a(th);
    }

    @Override // defpackage.jc1
    public final Throwable b() {
        return this.b.b();
    }

    public final void c() {
        d();
        this.d += this.c.n(this.b.g());
    }

    public final void d() {
        long j = this.e;
        long j2 = this.d;
        long j3 = this.c.F;
        this.e = (j2 - j3) + j;
        this.d = j3;
    }

    @Override // defpackage.jc1
    public final n81 g() {
        c();
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.jc1
    public final Object h(int i, mj2 mj2Var) {
        sl2 sl2Var;
        if (mj2Var instanceof sl2) {
            sl2Var = (sl2) mj2Var;
            int i2 = sl2Var.F;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sl2Var.F = i2 - Integer.MIN_VALUE;
            } else {
                sl2Var = new sl2(this, mj2Var);
            }
        } else {
            sl2Var = new sl2(this, mj2Var);
        }
        Object objH = sl2Var.D;
        int i3 = sl2Var.F;
        if (i3 == 0) {
            jy0.F(objH);
            c();
            if (this.c.F >= i) {
                return Boolean.TRUE;
            }
            sl2Var.F = 1;
            objH = this.b.h(i, sl2Var);
            il2 il2Var = il2.D;
            if (objH == il2Var) {
                return il2Var;
            }
        } else {
            if (i3 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(objH);
        }
        if (!((Boolean) objH).booleanValue()) {
            return Boolean.FALSE;
        }
        c();
        return Boolean.TRUE;
    }

    @Override // defpackage.jc1
    public final boolean i() {
        return this.c.g() && this.b.i();
    }
}
