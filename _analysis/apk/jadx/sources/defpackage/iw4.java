package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class iw4 {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public final xf6 a;
    public final StringBuilder b = new StringBuilder();
    public final StringBuilder c = new StringBuilder();
    public final zf5 d = qh8.a();
    public final zf5 e = qh8.a();
    private volatile /* synthetic */ int requestLogged = 0;
    private volatile /* synthetic */ int responseLogged = 0;

    static {
        Unsafe unsafe = tj0.a;
        f = unsafe.objectFieldOffset(iw4.class.getDeclaredField("requestLogged"));
        g = unsafe.objectFieldOffset(iw4.class.getDeclaredField("responseLogged"));
    }

    public iw4(xf6 xf6Var) {
        this.a = xf6Var;
    }

    public final void a() {
        zf5 zf5Var = this.d;
        if (tj0.a.compareAndSwapInt(this, f, 0, 1)) {
            try {
                String string = r5a.y1(this.b).toString();
                if (string.length() > 0) {
                    this.a.X(string);
                }
            } finally {
                zf5Var.t0();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(oj2 oj2Var) {
        fw4 fw4Var;
        iw4 iw4Var;
        if (oj2Var instanceof fw4) {
            fw4Var = (fw4) oj2Var;
            int i = fw4Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                fw4Var.F = i - Integer.MIN_VALUE;
            } else {
                fw4Var = new fw4(this, oj2Var);
            }
        } else {
            fw4Var = new fw4(this, oj2Var);
        }
        Object obj = fw4Var.D;
        int i2 = fw4Var.F;
        oab oabVar = oab.a;
        if (i2 == 0) {
            jy0.F(obj);
            iw4Var = this;
            if (tj0.a.compareAndSwapInt(iw4Var, g, 0, 1)) {
                fw4Var.F = 1;
                Object objV = iw4Var.d.v(fw4Var);
                il2 il2Var = il2.D;
                if (objV == il2Var) {
                    return il2Var;
                }
            }
            return oabVar;
        }
        if (i2 != 1) {
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jy0.F(obj);
        iw4Var = this;
        String string = r5a.y1(iw4Var.c).toString();
        if (string.length() > 0) {
            iw4Var.a.X(string);
        }
        return oabVar;
    }

    public final void c(String str) {
        String string = r5a.y1(str).toString();
        StringBuilder sb = this.b;
        sb.append(string);
        sb.append('\n');
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, oj2 oj2Var) {
        gw4 gw4Var;
        if (oj2Var instanceof gw4) {
            gw4Var = (gw4) oj2Var;
            int i = gw4Var.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                gw4Var.G = i - Integer.MIN_VALUE;
            } else {
                gw4Var = new gw4(this, oj2Var);
            }
        } else {
            gw4Var = new gw4(this, oj2Var);
        }
        Object obj = gw4Var.E;
        int i2 = gw4Var.G;
        if (i2 == 0) {
            jy0.F(obj);
            gw4Var.D = str;
            gw4Var.G = 1;
            Object objV = this.e.v(gw4Var);
            il2 il2Var = il2.D;
            if (objV == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = gw4Var.D;
            jy0.F(obj);
        }
        this.c.append(str);
        return oab.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, oj2 oj2Var) {
        hw4 hw4Var;
        if (oj2Var instanceof hw4) {
            hw4Var = (hw4) oj2Var;
            int i = hw4Var.G;
            if ((i & Integer.MIN_VALUE) != 0) {
                hw4Var.G = i - Integer.MIN_VALUE;
            } else {
                hw4Var = new hw4(this, oj2Var);
            }
        } else {
            hw4Var = new hw4(this, oj2Var);
        }
        Object obj = hw4Var.E;
        int i2 = hw4Var.G;
        if (i2 == 0) {
            jy0.F(obj);
            hw4Var.D = str;
            hw4Var.G = 1;
            Object objV = this.d.v(hw4Var);
            il2 il2Var = il2.D;
            if (objV == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = hw4Var.D;
            jy0.F(obj);
        }
        this.a.X(r5a.y1(str).toString());
        return oab.a;
    }
}
