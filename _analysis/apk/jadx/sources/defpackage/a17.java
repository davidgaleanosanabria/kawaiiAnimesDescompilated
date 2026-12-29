package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class a17 extends c17 {
    public final w62 a;
    public final wb1 b;

    public a17(w62 w62Var, wb1 wb1Var) {
        this.a = w62Var;
        this.b = wb1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (defpackage.vc5.o(r4, Long.MAX_VALUE, r0) != r8) goto L25;
     */
    @Override // defpackage.c17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.mj2 r10) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.z07
            if (r0 == 0) goto L13
            r0 = r10
            z07 r0 = (defpackage.z07) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            z07 r0 = new z07
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.E
            int r1 = r0.G
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            wb1 r4 = r9.b
            r5 = 3
            r6 = 2
            r7 = 1
            il2 r8 = defpackage.il2.D
            if (r1 == 0) goto L45
            if (r1 == r7) goto L41
            if (r1 == r6) goto L3d
            if (r1 == r5) goto L37
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.fi3.n(r9)
            r9 = 0
            return r9
        L37:
            java.lang.Throwable r9 = r0.D
            defpackage.jy0.F(r10)
            goto L6e
        L3d:
            defpackage.jy0.F(r10)
            goto L5f
        L41:
            defpackage.jy0.F(r10)     // Catch: java.lang.Throwable -> L62
            goto L52
        L45:
            defpackage.jy0.F(r10)
            w62 r9 = r9.a     // Catch: java.lang.Throwable -> L62
            r0.G = r7     // Catch: java.lang.Throwable -> L62
            java.lang.Object r10 = r9.G(r0)     // Catch: java.lang.Throwable -> L62
            if (r10 == r8) goto L6d
        L52:
            kx4 r10 = (defpackage.kx4) r10     // Catch: java.lang.Throwable -> L62
            r10.e()     // Catch: java.lang.Throwable -> L62
            r0.G = r6
            java.lang.Object r9 = defpackage.vc5.o(r4, r2, r0)
            if (r9 == r8) goto L6d
        L5f:
            oab r9 = defpackage.oab.a
            return r9
        L62:
            r9 = move-exception
            r0.D = r9
            r0.G = r5
            java.lang.Object r10 = defpackage.vc5.o(r4, r2, r0)
            if (r10 != r8) goto L6e
        L6d:
            return r8
        L6e:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a17.a(mj2):java.lang.Object");
    }
}
