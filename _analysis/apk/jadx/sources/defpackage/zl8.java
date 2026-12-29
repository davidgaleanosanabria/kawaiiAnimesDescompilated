package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class zl8 implements gp1 {
    public final sy1 a;
    public final zz9 b;

    public zl8(sy1 sy1Var, zz9 zz9Var) {
        this.a = sy1Var;
        this.b = zz9Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008d, code lost:
    
        if (r6.a.f(r0) == r5) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.oj2 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.yl8
            if (r0 == 0) goto L13
            r0 = r7
            yl8 r0 = (defpackage.yl8) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            yl8 r0 = new yl8
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.E
            int r1 = r0.G
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L35
            if (r1 == r3) goto L2f
            if (r1 != r2) goto L29
            defpackage.jy0.F(r7)
            goto L90
        L29:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.fi3.n(r6)
            return r4
        L2f:
            java.util.Iterator r1 = r0.D
            defpackage.jy0.F(r7)
            goto L67
        L35:
            defpackage.jy0.F(r7)
            zz9 r7 = r6.b
            ye9 r1 = r7.U()
            rj0 r1 = (defpackage.rj0) r1
            java.lang.Object r1 = r1.b
            ge4 r1 = (defpackage.ge4) r1
            ze9 r1 = defpackage.m61.v(r1)
        L48:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L58
            java.lang.Object r5 = r1.next()
            xf5 r5 = (defpackage.xf5) r5
            r5.m(r4)
            goto L48
        L58:
            ye9 r7 = r7.U()
            rj0 r7 = (defpackage.rj0) r7
            java.lang.Object r7 = r7.b
            ge4 r7 = (defpackage.ge4) r7
            ze9 r7 = defpackage.m61.v(r7)
            r1 = r7
        L67:
            boolean r7 = r1.hasNext()
            il2 r5 = defpackage.il2.D
            if (r7 == 0) goto L83
            java.lang.Object r7 = r1.next()
            xf5 r7 = (defpackage.xf5) r7
            r7.m(r4)
            r0.D = r1
            r0.G = r3
            java.lang.Object r7 = r7.v(r0)
            if (r7 != r5) goto L67
            goto L8f
        L83:
            r0.D = r4
            r0.G = r2
            sy1 r6 = r6.a
            java.lang.Object r6 = r6.f(r0)
            if (r6 != r5) goto L90
        L8f:
            return r5
        L90:
            oab r6 = defpackage.oab.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl8.a(oj2):java.lang.Object");
    }

    @Override // defpackage.gp1
    public final xf5 b() {
        return this.b;
    }
}
