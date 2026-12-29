package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ga7 {
    public ka7 a;
    public ka7 b;
    public sd4 c = new m97(this, 2);
    public hl2 d;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        if (r0 != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006a, code lost:
    
        if (r0 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r8, long r10, defpackage.oj2 r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof defpackage.ea7
            if (r0 == 0) goto L14
            r0 = r12
            ea7 r0 = (defpackage.ea7) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.F = r1
        L12:
            r12 = r0
            goto L1a
        L14:
            ea7 r0 = new ea7
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r0 = r12.D
            int r1 = r12.F
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L35
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.jy0.F(r0)
            goto L6d
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.fi3.n(r7)
            return r2
        L31:
            defpackage.jy0.F(r0)
            goto L54
        L35:
            defpackage.jy0.F(r0)
            ka7 r0 = r7.a
            if (r0 == 0) goto L41
            ka7 r0 = r0.o1()
            goto L42
        L41:
            r0 = r2
        L42:
            r5 = 0
            il2 r1 = defpackage.il2.D
            if (r0 != 0) goto L59
            ka7 r7 = r7.b
            if (r7 == 0) goto L71
            r12.F = r4
            java.lang.Object r0 = r7.H(r8, r10, r12)
            if (r0 == r1) goto L6c
        L54:
            zkb r0 = (defpackage.zkb) r0
            long r5 = r0.a
            goto L71
        L59:
            ka7 r7 = r7.a
            if (r7 == 0) goto L61
            ka7 r2 = r7.o1()
        L61:
            r7 = r2
            if (r7 == 0) goto L71
            r12.F = r3
            java.lang.Object r0 = r7.H(r8, r10, r12)
            if (r0 != r1) goto L6d
        L6c:
            return r1
        L6d:
            zkb r0 = (defpackage.zkb) r0
            long r5 = r0.a
        L71:
            zkb r7 = new zkb
            r7.<init>(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga7.a(long, long, oj2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, oj2 oj2Var) {
        fa7 fa7Var;
        long j2;
        if (oj2Var instanceof fa7) {
            fa7Var = (fa7) oj2Var;
            int i = fa7Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                fa7Var.F = i - Integer.MIN_VALUE;
            } else {
                fa7Var = new fa7(this, oj2Var);
            }
        } else {
            fa7Var = new fa7(this, oj2Var);
        }
        Object objK0 = fa7Var.D;
        int i2 = fa7Var.F;
        if (i2 == 0) {
            jy0.F(objK0);
            ka7 ka7Var = this.a;
            ka7 ka7VarO1 = ka7Var != null ? ka7Var.o1() : null;
            if (ka7VarO1 != null) {
                fa7Var.F = 1;
                objK0 = ka7VarO1.K0(j, fa7Var);
                il2 il2Var = il2.D;
                if (objK0 == il2Var) {
                    return il2Var;
                }
            } else {
                j2 = 0;
            }
            return new zkb(j2);
        }
        if (i2 != 1) {
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(objK0);
        j2 = ((zkb) objK0).a;
        return new zkb(j2);
    }

    public final hl2 c() {
        hl2 hl2Var = (hl2) this.c.invoke();
        return hl2Var == null ? la7.b : hl2Var;
    }
}
