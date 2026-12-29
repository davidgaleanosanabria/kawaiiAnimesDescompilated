package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class dt4 {
    public int a;
    public float b;
    public final Object c;

    public dt4(zka zkaVar) {
        this.c = zkaVar;
        this.a = -1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final float a(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        zka zkaVar = (zka) this.c;
        int i2 = 1;
        if (z) {
            int iQ = od7.q(zkaVar.f, i, z);
            int lineStart = zkaVar.f.getLineStart(iQ);
            int iE = zkaVar.e(iQ);
            if (i == lineStart || i == iE) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        int i3 = i << 2;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.a == i4) {
            return this.b;
        }
        float fH = z3 ? zkaVar.h(i, z) : zkaVar.i(i, z);
        if (z2) {
            this.a = i4;
            this.b = fH;
        }
        return fH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(float f, oj2 oj2Var) {
        es8 es8Var;
        if (oj2Var instanceof es8) {
            es8Var = (es8) oj2Var;
            int i = es8Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                es8Var.F = i - Integer.MIN_VALUE;
            } else {
                es8Var = new es8(this, oj2Var);
            }
        } else {
            es8Var = new es8(this, oj2Var);
        }
        Object objInvoke = es8Var.D;
        int i2 = es8Var.F;
        if (i2 == 0) {
            jy0.F(objInvoke);
            ld2 ld2Var = (ld2) this.c;
            Float f2 = new Float(f);
            es8Var.F = 1;
            objInvoke = ld2Var.invoke(f2, es8Var);
            il2 il2Var = il2.D;
            if (objInvoke == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(objInvoke);
        }
        this.b += ((Number) objInvoke).floatValue();
        return oab.a;
    }

    public dt4(int i, ld2 ld2Var) {
        this.a = i;
        this.c = ld2Var;
    }
}
