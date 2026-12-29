package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class g54 {
    public float a;
    public float b;
    public float c;
    public float d;
    public final s40 e;
    public ya5 f;
    public ya5 g;

    public g54(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = new s40(new ke3(f), eq2.l, (Object) null, 12);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, oab] */
    public final Object a(ya5 ya5Var, oj2 oj2Var) {
        e54 e54Var;
        float f;
        s40 s40Var = this.e;
        if (oj2Var instanceof e54) {
            e54Var = (e54) oj2Var;
            int i = e54Var.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                e54Var.G = i - Integer.MIN_VALUE;
            } else {
                e54Var = new e54(this, oj2Var);
            }
        } else {
            e54Var = new e54(this, oj2Var);
        }
        Object obj = e54Var.E;
        int i2 = e54Var.G;
        try {
            if (i2 == 0) {
                jy0.F(obj);
                if (ya5Var instanceof b88) {
                    f = this.b;
                } else if (ya5Var instanceof lt4) {
                    f = this.c;
                } else {
                    f = ya5Var instanceof v84 ? this.d : this.a;
                }
                this.g = ya5Var;
                if (!ke3.b(((ke3) s40Var.f.getValue()).D, f)) {
                    ya5 ya5Var2 = this.f;
                    e54Var.D = ya5Var;
                    e54Var.G = 1;
                    Object objA = al3.a(s40Var, f, ya5Var2, ya5Var, e54Var);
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
                ya5Var = e54Var.D;
                jy0.F(obj);
            }
            this.f = ya5Var;
            this = oab.a;
            return this;
        } catch (Throwable th) {
            this.f = ya5Var;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(oj2 oj2Var) {
        f54 f54Var;
        float f;
        if (oj2Var instanceof f54) {
            f54Var = (f54) oj2Var;
            int i = f54Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                f54Var.F = i - Integer.MIN_VALUE;
            } else {
                f54Var = new f54(this, oj2Var);
            }
        } else {
            f54Var = new f54(this, oj2Var);
        }
        Object obj = f54Var.D;
        int i2 = f54Var.F;
        try {
            if (i2 == 0) {
                jy0.F(obj);
                ya5 ya5Var = this.g;
                if (ya5Var instanceof b88) {
                    f = this.b;
                } else if (ya5Var instanceof lt4) {
                    f = this.c;
                } else {
                    f = ya5Var instanceof v84 ? this.d : this.a;
                }
                s40 s40Var = this.e;
                if (!ke3.b(((ke3) s40Var.f.getValue()).D, f)) {
                    ke3 ke3Var = new ke3(f);
                    f54Var.F = 1;
                    Object objF = s40Var.f(f54Var, ke3Var);
                    il2 il2Var = il2.D;
                    if (objF == il2Var) {
                        return il2Var;
                    }
                }
                return oab.a;
            }
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj);
            this.f = this.g;
            return oab.a;
        } catch (Throwable th) {
            this.f = this.g;
            throw th;
        }
    }
}
