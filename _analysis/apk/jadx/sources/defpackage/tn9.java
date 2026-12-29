package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tn9 implements da7 {
    public final /* synthetic */ xn9 D;
    public final /* synthetic */ j61 E;

    public tn9(xn9 xn9Var, j61 j61Var) {
        this.D = xn9Var;
        this.E = j61Var;
    }

    @Override // defpackage.da7
    public final long A0(int i, long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L));
        if (i != 1 || fIntBitsToFloat == 0.0f) {
            return 0L;
        }
        kh khVar = this.D.e;
        float fE = khVar.e(fIntBitsToFloat);
        float f = fE - khVar.f();
        khVar.n.a(fE, 0.0f);
        return a(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.da7
    public final Object H(long j, long j2, mj2 mj2Var) {
        rn9 rn9Var;
        if (mj2Var instanceof rn9) {
            rn9Var = (rn9) mj2Var;
            int i = rn9Var.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                rn9Var.G = i - Integer.MIN_VALUE;
            } else {
                rn9Var = new rn9(this, (oj2) mj2Var);
            }
        } else {
            rn9Var = new rn9(this, (oj2) mj2Var);
        }
        Object objA = rn9Var.E;
        int i2 = rn9Var.G;
        if (i2 == 0) {
            jy0.F(objA);
            float fC = zkb.c(j2);
            rn9Var.D = j;
            rn9Var.G = 1;
            objA = this.D.a(this.E, fC, rn9Var);
            il2 il2Var = il2.D;
            if (objA == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = rn9Var.D;
            jy0.F(objA);
        }
        return new zkb(ik1.a(zkb.b(j), ((Number) objA).floatValue()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.da7
    public final Object K0(long j, mj2 mj2Var) {
        sn9 sn9Var;
        xn9 xn9Var = this.D;
        kh khVar = xn9Var.e;
        if (mj2Var instanceof sn9) {
            sn9Var = (sn9) mj2Var;
            int i = sn9Var.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                sn9Var.G = i - Integer.MIN_VALUE;
            } else {
                sn9Var = new sn9(this, (oj2) mj2Var);
            }
        } else {
            sn9Var = new sn9(this, (oj2) mj2Var);
        }
        Object obj = sn9Var.E;
        int i2 = sn9Var.G;
        if (i2 == 0) {
            jy0.F(obj);
            float fC = zkb.c(j);
            float f = khVar.f();
            float fE = khVar.c().e();
            if (fC >= 0.0f || f <= fE) {
                j = 0;
            } else {
                sn9Var.D = j;
                sn9Var.G = 1;
                Object objA = xn9Var.a(this.E, fC, sn9Var);
                il2 il2Var = il2.D;
                if (objA == il2Var) {
                    return il2Var;
                }
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = sn9Var.D;
            jy0.F(obj);
        }
        return new zkb(j);
    }

    @Override // defpackage.da7
    public final long S(int i, long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f || i != 1) {
            return 0L;
        }
        kh khVar = this.D.e;
        float fE = khVar.e(fIntBitsToFloat);
        float f = fE - khVar.f();
        khVar.n.a(fE, 0.0f);
        return a(f);
    }

    public final long a(float f) {
        return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
    }
}
