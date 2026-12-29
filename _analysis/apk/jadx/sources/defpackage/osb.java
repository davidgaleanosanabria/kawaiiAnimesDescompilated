package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class osb implements msb {
    public final f60 a;
    public final s40 b;

    public osb(qsb qsbVar, f60 f60Var) {
        this.a = f60Var;
        this.b = new s40(Float.valueOf(qsbVar == qsb.E ? 1.0f : 0.0f), eq2.j, (Object) null, 12);
        wv9.a(new wa9(this, (byte) 27));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.msb
    public final Object a(mj2 mj2Var) {
        nsb nsbVar;
        if (mj2Var instanceof nsb) {
            nsbVar = (nsb) mj2Var;
            int i = nsbVar.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                nsbVar.F = i - Integer.MIN_VALUE;
            } else {
                nsbVar = new nsb(this, (oj2) mj2Var);
            }
        } else {
            nsbVar = new nsb(this, (oj2) mj2Var);
        }
        nsb nsbVar2 = nsbVar;
        Object obj = nsbVar2.D;
        int i2 = nsbVar2.F;
        if (i2 == 0) {
            jy0.F(obj);
            Float f = new Float(0.0f);
            nsbVar2.F = 1;
            Object objA = s40.a(this.b, f, this.a, null, nsbVar2, 12);
            il2 il2Var = il2.D;
            if (objA == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj);
        }
        return oab.a;
    }

    @Override // defpackage.msb
    public final qsb b() {
        return ((Number) this.b.f.getValue()).floatValue() == 1.0f ? qsb.E : qsb.D;
    }
}
