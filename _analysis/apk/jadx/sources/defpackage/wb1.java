package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class wb1 implements jc1, yd1 {
    public static final /* synthetic */ long g;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long i;
    public final boolean b;
    private volatile int flushBufferSize;
    public final n81 c = new n81();
    public final Object d = new Object();
    volatile /* synthetic */ Object suspensionSlot = ob1.b;
    public final n81 e = new n81();
    public final n81 f = new n81();
    volatile /* synthetic */ Object _closedCause = null;
    private volatile /* synthetic */ Object closeHandler = null;

    static {
        Unsafe unsafe = tj0.a;
        i = unsafe.objectFieldOffset(wb1.class.getDeclaredField("suspensionSlot"));
        g = unsafe.objectFieldOffset(wb1.class.getDeclaredField("_closedCause"));
        h = unsafe.objectFieldOffset(wb1.class.getDeclaredField("closeHandler"));
    }

    public wb1(boolean z) {
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jc1
    public final void a(Throwable th) {
        wb1 wb1Var;
        Throwable thA;
        if (this._closedCause != null) {
            return;
        }
        ty1 ty1Var = new ty1(th);
        while (true) {
            Unsafe unsafe = tj0.a;
            long j = g;
            wb1Var = this;
            if (unsafe.compareAndSwapObject(wb1Var, j, (Object) null, ty1Var) || unsafe.getObjectVolatile(wb1Var, j) != null) {
                break;
            } else {
                this = wb1Var;
            }
        }
        Throwable th2 = ty1Var.a;
        if (th2 == 0) {
            thA = null;
        } else if (th2 instanceof yj2) {
            thA = ((yj2) th2).a();
        } else {
            thA = th2 instanceof CancellationException ? kp7.a(((CancellationException) th2).getMessage(), ty1Var.a) : new wy1(th2);
        }
        wb1Var.l(thA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jc1
    public final Throwable b() {
        Throwable th;
        ty1 ty1Var = (ty1) this._closedCause;
        if (ty1Var == null || (th = ty1Var.a) == 0) {
            return null;
        }
        if (th instanceof yj2) {
            return ((yj2) th).a();
        }
        return th instanceof CancellationException ? kp7.a(((CancellationException) th).getMessage(), ty1Var.a) : new wy1(th);
    }

    @Override // defpackage.yd1
    public final boolean c() {
        return this._closedCause != null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008d A[PHI: r13
  0x008d: PHI (r13v5 wb1) = (r13v1 wb1), (r13v1 wb1), (r13v1 wb1), (r13v6 wb1) binds: [B:40:0x00b5, B:48:0x00d4, B:46:0x00cb, B:29:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:0: B:19:0x004e->B:68:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // defpackage.yd1
    public final Object d(mj2 mj2Var) throws Throwable {
        ub1 ub1Var;
        wb1 wb1Var;
        wb1 wb1Var2;
        rj1 rj1Var;
        ob1 ob1Var = ob1.b;
        oab oabVar = oab.a;
        if (mj2Var instanceof ub1) {
            ub1Var = (ub1) mj2Var;
            int i2 = ub1Var.G;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ub1Var.G = i2 - Integer.MIN_VALUE;
            } else {
                ub1Var = new ub1(this, mj2Var);
            }
        } else {
            ub1Var = new ub1(this, mj2Var);
        }
        Object obj = ub1Var.E;
        il2 il2Var = il2.D;
        int i3 = ub1Var.G;
        if (i3 == 0) {
            jy0.F(obj);
            Throwable thB = b();
            if (thB != null) {
                throw thB;
            }
            m();
            if (!n()) {
                wb1Var = this;
            }
            return oabVar;
        }
        if (i3 != 1) {
            fi3.n("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        wb1 wb1Var3 = ub1Var.D;
        jy0.F(obj);
        wb1Var = wb1Var3;
        while (!n() && this._closedCause == null) {
            ub1Var.D = wb1Var;
            ub1Var.G = 1;
            rj1 rj1Var2 = new rj1(1, rk3.y(ub1Var));
            rj1Var2.u();
            rb1 rb1Var = new rb1(rj1Var2);
            sb1 sb1Var = (sb1) wb1Var.suspensionSlot;
            boolean z = sb1Var instanceof nb1;
            if (z) {
                wb1Var2 = wb1Var;
            } else {
                while (true) {
                    Unsafe unsafe = tj0.a;
                    long j = i;
                    wb1Var2 = wb1Var;
                    if (!unsafe.compareAndSwapObject(wb1Var2, j, sb1Var, rb1Var)) {
                        if (unsafe.getObjectVolatile(wb1Var2, j) != sb1Var) {
                            rb1Var.b();
                        } else {
                            wb1Var = wb1Var2;
                        }
                    }
                    rj1Var = rj1Var2;
                    wb1Var = wb1Var2;
                    if (rj1Var.s() == il2Var) {
                        return il2Var;
                    }
                }
            }
            if (sb1Var instanceof rb1) {
                qb1 qb1Var = (qb1) sb1Var;
                qb1Var.a(new ox1("write", qb1Var.c()));
            } else if (sb1Var instanceof qb1) {
                ((qb1) sb1Var).b();
            } else {
                if (z) {
                    rb1Var.a(((nb1) sb1Var).b);
                } else if (!vc5.c(sb1Var, ob1Var)) {
                    z02.a();
                    return null;
                }
                rj1Var = rj1Var2;
                wb1Var = wb1Var2;
                if (rj1Var.s() == il2Var) {
                    return il2Var;
                }
            }
            if (n() || this._closedCause != null) {
                sb1 sb1Var2 = (sb1) wb1Var2.suspensionSlot;
                if (sb1Var2 instanceof rb1) {
                    rj1 rj1Var3 = rj1Var2;
                    while (true) {
                        Unsafe unsafe2 = tj0.a;
                        long j2 = i;
                        rj1Var = rj1Var3;
                        wb1Var = wb1Var2;
                        if (!unsafe2.compareAndSwapObject(wb1Var, j2, sb1Var2, ob1Var)) {
                            if (unsafe2.getObjectVolatile(wb1Var, j2) != sb1Var2) {
                                break;
                            }
                            wb1Var2 = wb1Var;
                            rj1Var3 = rj1Var;
                        } else {
                            ((qb1) sb1Var2).b();
                            break;
                        }
                    }
                } else {
                    rj1Var = rj1Var2;
                    wb1Var = wb1Var2;
                }
            } else {
                rj1Var = rj1Var2;
                wb1Var = wb1Var2;
            }
            if (rj1Var.s() == il2Var) {
                return il2Var;
            }
        }
        return oabVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yd1
    public final n81 e() throws Throwable {
        Throwable thA;
        if (!c()) {
            return this.f;
        }
        ty1 ty1Var = (ty1) this._closedCause;
        if (ty1Var != null) {
            Throwable th = ty1Var.a;
            if (th == 0) {
                thA = null;
            } else if (th instanceof yj2) {
                thA = ((yj2) th).a();
            } else {
                thA = th instanceof CancellationException ? kp7.a(((CancellationException) th).getMessage(), ty1Var.a) : new cz1(th);
            }
            if (thA != null) {
                throw thA;
            }
        }
        throw new cz1(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.yd1
    public final Object f(mj2 mj2Var) {
        vb1 vb1Var;
        ty1 ty1Var;
        if (mj2Var instanceof vb1) {
            vb1Var = (vb1) mj2Var;
            int i2 = vb1Var.F;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vb1Var.F = i2 - Integer.MIN_VALUE;
            } else {
                vb1Var = new vb1(this, mj2Var);
            }
        } else {
            vb1Var = new vb1(this, mj2Var);
        }
        Object obj = vb1Var.D;
        int i3 = vb1Var.F;
        try {
            if (i3 == 0) {
                jy0.F(obj);
                vb1Var.F = 1;
                Object objD = d(vb1Var);
                il2 il2Var = il2.D;
                if (objD == il2Var) {
                    return il2Var;
                }
            } else {
                if (i3 != 1) {
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj);
            }
            while (true) {
                Unsafe unsafe = tj0.a;
                long j = g;
                wb1 wb1Var = this;
                boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(wb1Var, j, (Object) null, ty1Var);
                oab oabVar = oab.a;
                if (zCompareAndSwapObject) {
                    wb1Var.l(null);
                    return oabVar;
                }
                if (unsafe.getObjectVolatile(wb1Var, j) != null) {
                    return oabVar;
                }
                this = wb1Var;
            }
        } catch (Throwable unused) {
        }
        ty1Var = kp7.E;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jc1
    public final n81 g() {
        Throwable thA;
        ty1 ty1Var = (ty1) this._closedCause;
        if (ty1Var != null) {
            Throwable th = ty1Var.a;
            if (th == 0) {
                thA = null;
            } else if (th instanceof yj2) {
                thA = ((yj2) th).a();
            } else {
                thA = th instanceof CancellationException ? kp7.a(((CancellationException) th).getMessage(), ty1Var.a) : new zy1(th);
            }
            if (thA != null) {
                throw thA;
            }
        }
        if (this.e.g()) {
            o();
        }
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af A[LOOP:0: B:28:0x0089->B:34:0x00af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0127 -> B:62:0x012a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:79:0x00a9
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.jc1
    public final java.lang.Object h(int r19, defpackage.mj2 r20) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb1.h(int, mj2):java.lang.Object");
    }

    @Override // defpackage.jc1
    public final boolean i() {
        ty1 ty1Var = (ty1) this._closedCause;
        if (ty1Var == null || ty1Var.a == null) {
            return c() && this.flushBufferSize == 0 && this.e.g();
        }
        return true;
    }

    @Override // defpackage.yd1
    public final boolean j() {
        return this.b;
    }

    public final void k() {
        m();
        ty1 ty1Var = kp7.E;
        while (true) {
            wb1 wb1Var = this;
            if (tj0.a.compareAndSwapObject(wb1Var, g, (Object) null, ty1Var)) {
                wb1Var.l(null);
                return;
            } else if (tj0.a.getObjectVolatile(wb1Var, g) != null) {
                return;
            } else {
                this = wb1Var;
            }
        }
    }

    public final void l(Throwable th) {
        nb1 nb1Var;
        if (th != null) {
            nb1Var = new nb1(th);
        } else {
            sb1.a.getClass();
            nb1Var = cg7.F;
        }
        sb1 sb1Var = (sb1) tj0.a.getAndSetObject(this, i, nb1Var);
        if (sb1Var instanceof qb1) {
            ((qb1) sb1Var).a(th);
        }
        vd4 vd4Var = (vd4) tj0.a.getAndSetObject(this, h, (Object) null);
        if (vd4Var != null) {
            vd4Var.invoke(th);
        }
    }

    public final void m() {
        if (this.f.g()) {
            return;
        }
        synchronized (this.d) {
            n81 n81Var = this.f;
            int i2 = (int) n81Var.F;
            this.c.n(n81Var);
            this.flushBufferSize += i2;
        }
        sb1 sb1Var = (sb1) this.suspensionSlot;
        if (!(sb1Var instanceof pb1)) {
            return;
        }
        ob1 ob1Var = ob1.b;
        while (true) {
            wb1 wb1Var = this;
            if (tj0.a.compareAndSwapObject(wb1Var, i, sb1Var, ob1Var)) {
                ((qb1) sb1Var).b();
                return;
            } else if (tj0.a.getObjectVolatile(wb1Var, i) != sb1Var) {
                return;
            } else {
                this = wb1Var;
            }
        }
    }

    public final boolean n() {
        return this.flushBufferSize < 1048576;
    }

    public final void o() {
        synchronized (this.d) {
            this.c.q(this.e);
            this.flushBufferSize = 0;
        }
        sb1 sb1Var = (sb1) this.suspensionSlot;
        if (!(sb1Var instanceof rb1)) {
            return;
        }
        ob1 ob1Var = ob1.b;
        while (true) {
            wb1 wb1Var = this;
            if (tj0.a.compareAndSwapObject(wb1Var, i, sb1Var, ob1Var)) {
                ((qb1) sb1Var).b();
                return;
            } else if (tj0.a.getObjectVolatile(wb1Var, i) != sb1Var) {
                return;
            } else {
                this = wb1Var;
            }
        }
    }

    public final String toString() {
        return "ByteChannel[" + hashCode() + s1.END_LIST;
    }
}
