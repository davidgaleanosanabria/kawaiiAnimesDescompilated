package defpackage;

import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class n22 implements gw3 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ dj9 E;

    public n22(d9 d9Var, dj9 dj9Var) {
        this.D = (byte) 4;
        this.E = dj9Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    public final Object a(Object[] objArr, mj2 mj2Var) {
        m22 m22Var;
        o22 o22Var;
        c32 c32Var;
        d32 d32Var;
        byte b = this.D;
        oab oabVar = oab.a;
        dj9 dj9Var = this.E;
        Object obj = il2.D;
        switch (b) {
            case 0:
                if (mj2Var instanceof m22) {
                    m22Var = (m22) mj2Var;
                    int i = m22Var.F;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        m22Var.F = i - Integer.MIN_VALUE;
                    } else {
                        m22Var = new m22(this, mj2Var);
                    }
                } else {
                    m22Var = new m22(this, mj2Var);
                }
                Object objE = m22Var.D;
                int i2 = m22Var.F;
                if (i2 == 0) {
                    jy0.F(objE);
                    m22Var.F = 1;
                    objE = ((u00) dj9Var).e(m22Var);
                    if (objE == obj) {
                        return obj;
                    }
                } else {
                    if (i2 != 1) {
                        fi3.n("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jy0.F(objE);
                }
                return kg2.I((qd1) objE);
            case 1:
                if (mj2Var instanceof o22) {
                    o22Var = (o22) mj2Var;
                    int i3 = o22Var.F;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        o22Var.F = i3 - Integer.MIN_VALUE;
                    } else {
                        o22Var = new o22(this, mj2Var);
                    }
                } else {
                    o22Var = new o22(this, mj2Var);
                }
                Object objF = o22Var.D;
                int i4 = o22Var.F;
                if (i4 == 0) {
                    jy0.F(objF);
                    o22Var.F = 1;
                    objF = ((u00) dj9Var).f(o22Var);
                    if (objF == obj) {
                        return obj;
                    }
                } else {
                    if (i4 != 1) {
                        fi3.n("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jy0.F(objF);
                }
                return kg2.I((qd1) objF);
            case 7:
                if (mj2Var instanceof c32) {
                    c32Var = (c32) mj2Var;
                    int i5 = c32Var.F;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        c32Var.F = i5 - Integer.MIN_VALUE;
                    } else {
                        c32Var = new c32(this, mj2Var);
                    }
                } else {
                    c32Var = new c32(this, mj2Var);
                }
                Object obj2 = c32Var.D;
                int i6 = c32Var.F;
                if (i6 != 0) {
                    if (i6 == 1) {
                        jy0.F(obj2);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj2);
                Object obj3 = objArr[0];
                obj3.getClass();
                byte[] bArrDecode = Base64.decode((String) obj3, 2);
                bArrDecode.getClass();
                nd1 nd1VarH = qd1.h(bArrDecode, 0, bArrDecode.length);
                c32Var.F = 1;
                return ((u00) dj9Var).i(nd1VarH, c32Var) == obj ? obj : oabVar;
            default:
                if (mj2Var instanceof d32) {
                    d32Var = (d32) mj2Var;
                    int i7 = d32Var.F;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        d32Var.F = i7 - Integer.MIN_VALUE;
                    } else {
                        d32Var = new d32(this, mj2Var);
                    }
                } else {
                    d32Var = new d32(this, mj2Var);
                }
                Object obj4 = d32Var.D;
                int i8 = d32Var.F;
                if (i8 != 0) {
                    if (i8 == 1) {
                        jy0.F(obj4);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj4);
                Object obj5 = objArr[0];
                obj5.getClass();
                byte[] bArrDecode2 = Base64.decode((String) obj5, 2);
                bArrDecode2.getClass();
                nd1 nd1VarH2 = qd1.h(bArrDecode2, 0, bArrDecode2.length);
                d32Var.F = 1;
                return ((u00) dj9Var).j(nd1VarH2, d32Var) == obj ? obj : oabVar;
        }
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        Object value;
        dpa dpaVar;
        Object value2;
        dpa dpaVar2;
        Object value3;
        Object value4;
        th9 th9Var;
        byte b = this.D;
        oab oabVar = oab.a;
        dj9 dj9Var = this.E;
        switch (b) {
            case 0:
                return a((Object[]) obj, (mj2) obj2);
            case 1:
                return a((Object[]) obj, (mj2) obj2);
            case 2:
                return kg2.I(((u00) dj9Var).g());
            case 3:
                b1a b1aVar = ((u00) dj9Var).o;
                do {
                    value = b1aVar.getValue();
                    dpaVar = (dpa) value;
                } while (!b1aVar.j(value, dpa.a(dpaVar, 0, 0, dpaVar.c + 1, 3)));
                return oabVar;
            case 4:
                b1a b1aVar2 = ((u00) dj9Var).o;
                do {
                    value2 = b1aVar2.getValue();
                    dpaVar2 = (dpa) value2;
                } while (!b1aVar2.j(value2, dpa.a(dpaVar2, 0, dpaVar2.b + 1, 0, 5)));
                return oabVar;
            case 5:
                b1a b1aVar3 = ((u00) dj9Var).o;
                do {
                    value3 = b1aVar3.getValue();
                } while (!b1aVar3.j(value3, new dpa(0, 0, 0)));
                return oabVar;
            case 6:
                b1a b1aVar4 = ((u00) dj9Var).n;
                do {
                    value4 = b1aVar4.getValue();
                    th9Var = (th9) ((uh9) value4).w();
                    int iY = ((uh9) th9Var.E).y() + 1;
                    th9Var.d();
                    ((uh9) th9Var.E).L(iY);
                } while (!b1aVar4.j(value4, (uh9) th9Var.b()));
                return oabVar;
            case 7:
                return a((Object[]) obj, (mj2) obj2);
            default:
                return a((Object[]) obj, (mj2) obj2);
        }
    }

    public /* synthetic */ n22(dj9 dj9Var, byte b) {
        this.D = b;
        this.E = dj9Var;
    }
}
