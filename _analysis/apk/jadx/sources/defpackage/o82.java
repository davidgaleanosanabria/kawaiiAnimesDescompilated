package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class o82 implements h82 {
    public final int D;
    public final boolean E;
    public Object F;
    public yn8 G;
    public ArrayList H;

    public o82(int i, boolean z, Object obj) {
        this.D = i;
        this.E = z;
        this.F = obj;
    }

    public final Object a(ae2 ae2Var, int i) {
        yf4 yf4Var = (yf4) ae2Var;
        yf4Var.o0(this.D);
        l(yf4Var);
        int iA = i | (yf4Var.h(this) ? p82.a(2, 0) : p82.a(1, 0));
        Object obj = this.F;
        obj.getClass();
        t6b.g(2, obj);
        Object objInvoke = ((ge4) obj).invoke(yf4Var, Integer.valueOf(iA));
        yn8 yn8VarY = yf4Var.y();
        if (yn8VarY != null) {
            yn8VarY.d = new tq(2, this, o82.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8, (byte) 1);
        }
        return objInvoke;
    }

    public final Object b(final Integer num, final Integer num2, final Integer num3, final Long l, final Long l2, final Boolean bool, final String str, final String str2, final String str3, ae2 ae2Var, final int i) {
        yf4 yf4Var = (yf4) ae2Var;
        yf4Var.o0(this.D);
        l(yf4Var);
        int iA = yf4Var.h(this) ? p82.a(2, 9) : p82.a(1, 9);
        Object obj = this.F;
        obj.getClass();
        t6b.g(11, obj);
        Object objInvoke = ((ud4) obj).invoke(num, num2, num3, l, l2, bool, str, str2, str3, yf4Var, Integer.valueOf(i | iA));
        yn8 yn8VarY = yf4Var.y();
        if (yn8VarY != null) {
            yn8VarY.d = new ge4() { // from class: j82
                @Override // defpackage.ge4
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    this.D.b(num, num2, num3, l, l2, bool, str, str2, str3, (ae2) obj2, sb7.Y(i) | 1);
                    return oab.a;
                }
            };
        }
        return objInvoke;
    }

    public final Object c(Integer num, Integer num2, Integer num3, String str, Boolean bool, String str2, String str3, ae2 ae2Var, int i) {
        yf4 yf4Var = (yf4) ae2Var;
        yf4Var.o0(this.D);
        l(yf4Var);
        int iA = yf4Var.h(this) ? p82.a(2, 7) : p82.a(1, 7);
        Object obj = this.F;
        obj.getClass();
        t6b.g(9, obj);
        Object objInvoke = ((oe4) obj).invoke(num, num2, num3, str, bool, str2, str3, yf4Var, Integer.valueOf(i | iA));
        yn8 yn8VarY = yf4Var.y();
        if (yn8VarY != null) {
            yn8VarY.d = new ql1(this, num, num2, num3, str, bool, str2, str3, i);
        }
        return objInvoke;
    }

    public final Object d(final Integer num, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final Integer num2, final String str8, final String str9, final Double d, final String str10, final Integer num3, final Integer num4, final Integer num5, final String str11, ae2 ae2Var, final int i, final int i2) {
        yf4 yf4Var = (yf4) ae2Var;
        yf4Var.o0(this.D);
        l(yf4Var);
        int iA = yf4Var.h(this) ? p82.a(2, 17) : p82.a(1, 17);
        Object obj = this.F;
        obj.getClass();
        t6b.g(20, obj);
        Object objInvoke = ((ee4) obj).invoke(num, str, str2, str3, str4, str5, str6, str7, num2, str8, str9, d, str10, num3, num4, num5, str11, yf4Var, Integer.valueOf(i), Integer.valueOf(i2 | iA));
        yn8 yn8VarY = yf4Var.y();
        if (yn8VarY != null) {
            yn8VarY.d = new ge4() { // from class: m82
                @Override // defpackage.ge4
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iY = sb7.Y(i) | 1;
                    int iY2 = sb7.Y(i2);
                    this.D.d(num, str, str2, str3, str4, str5, str6, str7, num2, str8, str9, d, str10, num3, num4, num5, str11, (ae2) obj2, iY, iY2);
                    return oab.a;
                }
            };
        }
        return objInvoke;
    }

    public final Object e(Object obj, ae2 ae2Var, int i) {
        yf4 yf4Var = (yf4) ae2Var;
        yf4Var.o0(this.D);
        l(yf4Var);
        int iA = yf4Var.h(this) ? p82.a(2, 1) : p82.a(1, 1);
        Object obj2 = this.F;
        obj2.getClass();
        t6b.g(3, obj2);
        Object objInvoke = ((ie4) obj2).invoke(obj, yf4Var, Integer.valueOf(iA | i));
        yn8 yn8VarY = yf4Var.y();
        if (yn8VarY != null) {
            yn8VarY.d = new iy((Object) this, obj, i, (byte) 7);
        }
        return objInvoke;
    }

    public final Object f(Object obj, Object obj2, ae2 ae2Var, int i) {
        yf4 yf4Var = (yf4) ae2Var;
        yf4Var.o0(this.D);
        l(yf4Var);
        int iA = yf4Var.h(this) ? p82.a(2, 2) : p82.a(1, 2);
        Object obj3 = this.F;
        obj3.getClass();
        t6b.g(4, obj3);
        Object objInvoke = ((je4) obj3).invoke(obj, obj2, yf4Var, Integer.valueOf(iA | i));
        yn8 yn8VarY = yf4Var.y();
        if (yn8VarY != null) {
            yn8VarY.d = new xz(this, obj, obj2, i, (byte) 4);
        }
        return objInvoke;
    }

    public final Object g(Object obj, Object obj2, Object obj3, ae2 ae2Var, int i) {
        yf4 yf4Var = (yf4) ae2Var;
        yf4Var.o0(this.D);
        l(yf4Var);
        int iA = yf4Var.h(this) ? p82.a(2, 3) : p82.a(1, 3);
        Object obj4 = this.F;
        obj4.getClass();
        t6b.g(5, obj4);
        Object objInvoke = ((ke4) obj4).invoke(obj, obj2, obj3, yf4Var, Integer.valueOf(iA | i));
        yn8 yn8VarY = yf4Var.y();
        if (yn8VarY != null) {
            yn8VarY.d = new xu((Object) this, i, obj, obj2, obj3, (byte) 4);
        }
        return objInvoke;
    }

    public final Object h(Object obj, Object obj2, Object obj3, Object obj4, ae2 ae2Var, int i) {
        yf4 yf4Var = (yf4) ae2Var;
        yf4Var.o0(this.D);
        l(yf4Var);
        int iA = yf4Var.h(this) ? p82.a(2, 4) : p82.a(1, 4);
        Object obj5 = this.F;
        obj5.getClass();
        t6b.g(6, obj5);
        Object objInvoke = ((le4) obj5).invoke(obj, obj2, obj3, obj4, yf4Var, Integer.valueOf(i | iA));
        yn8 yn8VarY = yf4Var.y();
        if (yn8VarY != null) {
            yn8VarY.d = new l82(this, obj, obj2, obj3, obj4, i, (byte) 0);
        }
        return objInvoke;
    }

    public final Object i(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, ae2 ae2Var, int i) {
        yf4 yf4Var = (yf4) ae2Var;
        yf4Var.o0(this.D);
        l(yf4Var);
        int iA = yf4Var.h(this) ? p82.a(2, 6) : p82.a(1, 6);
        Object obj7 = this.F;
        obj7.getClass();
        t6b.g(8, obj7);
        Object objInvoke = ((ne4) obj7).invoke(obj, obj2, obj3, obj4, obj5, obj6, yf4Var, Integer.valueOf(i | iA));
        yn8 yn8VarY = yf4Var.y();
        if (yn8VarY != null) {
            yn8VarY.d = new n82(this, obj, obj2, obj3, obj4, obj5, obj6, i);
        }
        return objInvoke;
    }

    @Override // defpackage.ee4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19, Object obj20) {
        return d((Integer) obj, (String) obj2, (String) obj3, (String) obj4, (String) obj5, (String) obj6, (String) obj7, (String) obj8, (Integer) obj9, (String) obj10, (String) obj11, (Double) obj12, (String) obj13, (Integer) obj14, (Integer) obj15, (Integer) obj16, (String) obj17, (ae2) obj18, ((Number) obj19).intValue(), ((Number) obj20).intValue());
    }

    public final Object j(Object obj, Object obj2, String str, Object obj3, Object obj4, ae2 ae2Var, int i) {
        yf4 yf4Var = (yf4) ae2Var;
        yf4Var.o0(this.D);
        l(yf4Var);
        int iA = yf4Var.h(this) ? p82.a(2, 5) : p82.a(1, 5);
        Object obj5 = this.F;
        obj5.getClass();
        t6b.g(7, obj5);
        Object objInvoke = ((me4) obj5).invoke(obj, obj2, str, obj3, obj4, yf4Var, Integer.valueOf(i | iA));
        yn8 yn8VarY = yf4Var.y();
        if (yn8VarY != null) {
            yn8VarY.d = new i82(this, obj, obj2, str, obj3, obj4, i);
        }
        return objInvoke;
    }

    public final Object k(final Object obj, final Object obj2, final String str, final String str2, final Object obj3, final Object obj4, final Object obj5, final String str3, final Integer num, final Object obj6, final Object obj7, final Number number, final Object obj8, final Object obj9, final Object obj10, final Object obj11, ae2 ae2Var, final int i, final int i2) {
        yf4 yf4Var = (yf4) ae2Var;
        yf4Var.o0(this.D);
        l(yf4Var);
        int iA = yf4Var.h(this) ? p82.a(2, 16) : p82.a(1, 16);
        Object obj12 = this.F;
        obj12.getClass();
        t6b.g(19, obj12);
        Object objInvoke = ((ce4) obj12).invoke(obj, obj2, str, str2, obj3, obj4, obj5, str3, num, obj6, obj7, number, obj8, obj9, obj10, obj11, yf4Var, Integer.valueOf(i), Integer.valueOf(i2 | iA));
        yn8 yn8VarY = yf4Var.y();
        if (yn8VarY != null) {
            yn8VarY.d = new ge4() { // from class: k82
                @Override // defpackage.ge4
                public final Object invoke(Object obj13, Object obj14) {
                    ((Integer) obj14).getClass();
                    int iY = sb7.Y(i) | 1;
                    int iY2 = sb7.Y(i2);
                    this.D.k(obj, obj2, str, str2, obj3, obj4, obj5, str3, num, obj6, obj7, number, obj8, obj9, obj10, obj11, (ae2) obj13, iY, iY2);
                    return oab.a;
                }
            };
        }
        return objInvoke;
    }

    public final void l(ae2 ae2Var) {
        yn8 yn8VarF;
        if (!this.E || (yn8VarF = ((yf4) ae2Var).F()) == null) {
            return;
        }
        yn8VarF.f();
        if (p82.b(this.G, yn8VarF)) {
            this.G = yn8VarF;
            return;
        }
        ArrayList arrayList = this.H;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.H = arrayList2;
            arrayList2.add(yn8VarF);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (p82.b((xn8) arrayList.get(i), yn8VarF)) {
                arrayList.set(i, yn8VarF);
                return;
            }
        }
        arrayList.add(yn8VarF);
    }

    @Override // defpackage.ie4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return e(obj, (ae2) obj2, ((Number) obj3).intValue());
    }

    @Override // defpackage.je4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return f(obj, obj2, (ae2) obj3, ((Number) obj4).intValue());
    }

    @Override // defpackage.ke4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return g(obj, obj2, obj3, (ae2) obj4, ((Number) obj5).intValue());
    }

    @Override // defpackage.le4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return h(obj, obj2, obj3, obj4, (ae2) obj5, ((Number) obj6).intValue());
    }

    @Override // defpackage.me4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return j(obj, obj2, (String) obj3, obj4, obj5, (ae2) obj6, ((Number) obj7).intValue());
    }

    @Override // defpackage.ne4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        return i(obj, obj2, obj3, obj4, obj5, obj6, (ae2) obj7, ((Number) obj8).intValue());
    }

    @Override // defpackage.oe4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9) {
        return c((Integer) obj, (Integer) obj2, (Integer) obj3, (String) obj4, (Boolean) obj5, (String) obj6, (String) obj7, (ae2) obj8, ((Number) obj9).intValue());
    }

    @Override // defpackage.ud4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11) {
        return b((Integer) obj, (Integer) obj2, (Integer) obj3, (Long) obj4, (Long) obj5, (Boolean) obj6, (String) obj7, (String) obj8, (String) obj9, (ae2) obj10, ((Number) obj11).intValue());
    }

    @Override // defpackage.ce4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object obj13, Object obj14, Object obj15, Object obj16, Object obj17, Object obj18, Object obj19) {
        return k(obj, obj2, (String) obj3, (String) obj4, obj5, obj6, obj7, (String) obj8, (Integer) obj9, obj10, obj11, (Number) obj12, obj13, obj14, obj15, obj16, (ae2) obj17, ((Number) obj18).intValue(), ((Number) obj19).intValue());
    }

    @Override // defpackage.ge4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a((ae2) obj, ((Number) obj2).intValue());
    }
}
