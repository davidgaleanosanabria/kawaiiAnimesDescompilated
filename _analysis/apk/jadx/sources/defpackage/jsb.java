package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jsb implements h44 {
    public final /* synthetic */ pda a;
    public final /* synthetic */ vd4 b;

    public jsb(pda pdaVar, vd4 vd4Var) {
        this.a = pdaVar;
        this.b = vd4Var;
    }

    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
    
        if (r2.invoke(r0) != r7) goto L27;
     */
    @Override // defpackage.h44
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.p79 r10, float r11, defpackage.mj2 r12) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.isb
            if (r0 == 0) goto L13
            r0 = r12
            isb r0 = (defpackage.isb) r0
            int r1 = r0.I
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.I = r1
            goto L1a
        L13:
            isb r0 = new isb
            oj2 r12 = (defpackage.oj2) r12
            r0.<init>(r9, r12)
        L1a:
            java.lang.Object r12 = r0.G
            int r1 = r0.I
            vd4 r2 = r9.b
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            il2 r7 = defpackage.il2.D
            if (r1 == 0) goto L4c
            if (r1 == r5) goto L40
            if (r1 == r4) goto L3a
            if (r1 == r3) goto L34
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.fi3.n(r9)
            return r6
        L34:
            java.lang.Throwable r9 = r0.D
            defpackage.jy0.F(r12)
            goto L91
        L3a:
            float r9 = r0.F
            defpackage.jy0.F(r12)
            goto L77
        L40:
            float r9 = r0.F
            float r11 = r0.E
            java.lang.Throwable r10 = r0.D
            pda r10 = (defpackage.pda) r10
            defpackage.jy0.F(r12)     // Catch: java.lang.Throwable -> L7d
            goto L63
        L4c:
            defpackage.jy0.F(r12)
            r12 = 0
            pda r9 = r9.a     // Catch: java.lang.Throwable -> L81
            r0.D = r6     // Catch: java.lang.Throwable -> L81
            r0.E = r11     // Catch: java.lang.Throwable -> L81
            r0.F = r12     // Catch: java.lang.Throwable -> L81
            r0.I = r5     // Catch: java.lang.Throwable -> L81
            java.lang.Object r9 = r9.a(r10, r11, r0)     // Catch: java.lang.Throwable -> L81
            if (r9 == r7) goto L90
            r8 = r12
            r12 = r9
            r9 = r8
        L63:
            java.lang.Number r12 = (java.lang.Number) r12     // Catch: java.lang.Throwable -> L7d
            float r9 = r12.floatValue()     // Catch: java.lang.Throwable -> L7d
            r0.D = r6
            r0.E = r11
            r0.F = r9
            r0.I = r4
            java.lang.Object r10 = r2.invoke(r0)
            if (r10 == r7) goto L90
        L77:
            java.lang.Float r10 = new java.lang.Float
            r10.<init>(r9)
            return r10
        L7d:
            r10 = move-exception
            r12 = r9
            r9 = r10
            goto L82
        L81:
            r9 = move-exception
        L82:
            r0.D = r9
            r0.E = r11
            r0.F = r12
            r0.I = r3
            java.lang.Object r10 = r2.invoke(r0)
            if (r10 != r7) goto L91
        L90:
            return r7
        L91:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jsb.a(p79, float, mj2):java.lang.Object");
    }
}
