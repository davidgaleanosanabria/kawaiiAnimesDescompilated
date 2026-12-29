package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class sy1 implements yd1 {
    public final yd1 b;
    public final t21 c;

    public sy1(yd1 yd1Var, t21 t21Var) {
        this.b = yd1Var;
        this.c = t21Var;
    }

    @Override // defpackage.yd1
    public final void a(Throwable th) {
        this.b.a(th);
    }

    @Override // defpackage.yd1
    public final Throwable b() {
        return this.b.b();
    }

    @Override // defpackage.yd1
    public final boolean c() {
        return this.b.c();
    }

    @Override // defpackage.yd1
    public final Object d(mj2 mj2Var) {
        return this.b.d(mj2Var);
    }

    @Override // defpackage.yd1
    public final n81 e() {
        return this.b.e();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r5.c.invoke(r0) == r4) goto L20;
     */
    @Override // defpackage.yd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.mj2 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.ry1
            if (r0 == 0) goto L13
            r0 = r6
            ry1 r0 = (defpackage.ry1) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            ry1 r0 = new ry1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.D
            int r1 = r0.F
            r2 = 2
            r3 = 1
            il2 r4 = defpackage.il2.D
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.jy0.F(r6)
            goto L4d
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.fi3.n(r5)
            r5 = 0
            return r5
        L31:
            defpackage.jy0.F(r6)
            goto L42
        L35:
            defpackage.jy0.F(r6)
            r0.F = r3
            yd1 r6 = r5.b
            java.lang.Object r6 = r6.f(r0)
            if (r6 == r4) goto L4c
        L42:
            r0.F = r2
            t21 r5 = r5.c
            java.lang.Object r5 = r5.invoke(r0)
            if (r5 != r4) goto L4d
        L4c:
            return r4
        L4d:
            oab r5 = defpackage.oab.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sy1.f(mj2):java.lang.Object");
    }

    @Override // defpackage.yd1
    public final boolean j() {
        return this.b.j();
    }
}
