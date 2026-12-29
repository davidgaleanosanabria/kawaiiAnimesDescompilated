package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nu9 {
    public final c47 a = new c47();
    public final sp7 b = bw9.a(null);

    public static Object b(nu9 nu9Var, String str, mj2 mj2Var) {
        nu9Var.getClass();
        return nu9Var.a(new lu9(str, gu9.D), mj2Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        if (r9 == r6) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [nu9] */
    /* JADX WARN: Type inference failed for: r7v1, types: [x37] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v5, types: [x37] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.lu9 r8, defpackage.mj2 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.mu9
            if (r0 == 0) goto L13
            r0 = r9
            mu9 r0 = (defpackage.mu9) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            mu9 r0 = new mu9
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.F
            int r1 = r0.H
            sp7 r2 = r7.b
            r3 = 2
            r4 = 1
            r5 = 0
            il2 r6 = defpackage.il2.D
            if (r1 == 0) goto L3d
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2f
            c47 r7 = r0.E
            defpackage.jy0.F(r9)     // Catch: java.lang.Throwable -> L76
            goto L6f
        L2f:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.fi3.n(r7)
            return r5
        L35:
            c47 r7 = r0.E
            lu9 r8 = r0.D
            defpackage.jy0.F(r9)
            goto L4e
        L3d:
            defpackage.jy0.F(r9)
            r0.D = r8
            c47 r7 = r7.a
            r0.E = r7
            r0.H = r4
            java.lang.Object r9 = r7.lock(r5, r0)
            if (r9 == r6) goto L6e
        L4e:
            r0.D = r8     // Catch: java.lang.Throwable -> L76
            r0.E = r7     // Catch: java.lang.Throwable -> L76
            r0.H = r3     // Catch: java.lang.Throwable -> L76
            rj1 r9 = new rj1     // Catch: java.lang.Throwable -> L76
            mj2 r0 = defpackage.rk3.y(r0)     // Catch: java.lang.Throwable -> L76
            r9.<init>(r4, r0)     // Catch: java.lang.Throwable -> L76
            r9.u()     // Catch: java.lang.Throwable -> L76
            ku9 r0 = new ku9     // Catch: java.lang.Throwable -> L76
            r0.<init>(r8, r9)     // Catch: java.lang.Throwable -> L76
            r2.setValue(r0)     // Catch: java.lang.Throwable -> L76
            java.lang.Object r9 = r9.s()     // Catch: java.lang.Throwable -> L76
            if (r9 != r6) goto L6f
        L6e:
            return r6
        L6f:
            r2.setValue(r5)     // Catch: java.lang.Throwable -> L7b
            r7.unlock(r5)
            return r9
        L76:
            r8 = move-exception
            r2.setValue(r5)     // Catch: java.lang.Throwable -> L7b
            throw r8     // Catch: java.lang.Throwable -> L7b
        L7b:
            r8 = move-exception
            r7.unlock(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu9.a(lu9, mj2):java.lang.Object");
    }
}
