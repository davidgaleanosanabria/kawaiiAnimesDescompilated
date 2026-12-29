package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tr2 extends jaa implements vd4 {
    public wo8 D;
    public byte E;
    public final /* synthetic */ wo8 F;
    public final /* synthetic */ vr2 G;
    public final /* synthetic */ z04 H;
    public final /* synthetic */ Object I;
    public final /* synthetic */ boolean J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr2(wo8 wo8Var, vr2 vr2Var, z04 z04Var, Object obj, boolean z, mj2 mj2Var) {
        super(1, mj2Var);
        this.F = wo8Var;
        this.G = vr2Var;
        this.H = z04Var;
        this.I = obj;
        this.J = z;
    }

    @Override // defpackage.wz0
    public final mj2 create(mj2 mj2Var) {
        return new tr2(this.F, this.G, this.H, this.I, this.J, mj2Var);
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        return ((tr2) create((mj2) obj)).invokeSuspend(oab.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        if (r10 == r8) goto L19;
     */
    @Override // defpackage.wz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.io.IOException {
        /*
            r9 = this;
            byte r0 = r9.E
            oab r1 = defpackage.oab.a
            r2 = 0
            java.lang.Object r3 = r9.I
            vr2 r4 = r9.G
            wo8 r5 = r9.F
            r6 = 2
            r7 = 1
            il2 r8 = defpackage.il2.D
            if (r0 == 0) goto L25
            if (r0 == r7) goto L1f
            if (r0 != r6) goto L19
            defpackage.jy0.F(r10)
            goto L5e
        L19:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.fi3.n(r9)
            return r2
        L1f:
            wo8 r0 = r9.D
            defpackage.jy0.F(r10)
            goto L37
        L25:
            defpackage.jy0.F(r10)
            xa5 r10 = r4.c()
            r9.D = r5
            r9.E = r7
            java.lang.Object r10 = r10.c(r9)
            if (r10 == r8) goto L5d
            r0 = r5
        L37:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            r0.D = r10
            r9.D = r2
            r9.E = r6
            z04 r10 = r9.H
            java.util.concurrent.atomic.AtomicBoolean r0 = r10.c
            boolean r0 = r0.get()
            if (r0 != 0) goto L77
            java.io.File r0 = r10.a
            fl3 r6 = new fl3
            r6.<init>(r10, r3, r2)
            java.lang.Object r10 = defpackage.ol.a0(r0, r6, r9)
            if (r10 == r8) goto L5b
            r10 = r1
        L5b:
            if (r10 != r8) goto L5e
        L5d:
            return r8
        L5e:
            boolean r9 = r9.J
            if (r9 == 0) goto L76
            vj4 r9 = r4.h
            cq2 r10 = new cq2
            if (r3 == 0) goto L6d
            int r0 = r3.hashCode()
            goto L6e
        L6d:
            r0 = 0
        L6e:
            int r2 = r5.D
            r10.<init>(r0, r2, r3)
            r9.J(r10)
        L76:
            return r1
        L77:
            java.lang.String r9 = "This scope has already been closed."
            defpackage.fi3.n(r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tr2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
