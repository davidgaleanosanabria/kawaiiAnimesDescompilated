package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class x7a implements yf6 {
    public final String D;
    public volatile yf6 E;
    public Boolean F;
    public Method G;
    public ft3 H;
    public final LinkedBlockingQueue I;
    public final boolean J;

    public x7a(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z) {
        this.D = str;
        this.I = linkedBlockingQueue;
        this.J = z;
    }

    @Override // defpackage.yf6
    public final boolean a() {
        return p().a();
    }

    @Override // defpackage.yf6
    public final boolean b() {
        return p().b();
    }

    @Override // defpackage.yf6
    public final void c(String str, Throwable th) {
        p().c(str, th);
    }

    @Override // defpackage.yf6
    public final boolean d() {
        return p().d();
    }

    @Override // defpackage.yf6
    public final boolean e() {
        return p().e();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return obj != null && x7a.class == obj.getClass() && this.D.equals(((x7a) obj).D);
        }
        return true;
    }

    @Override // defpackage.yf6
    public final void f(String str) {
        p().f(str);
    }

    @Override // defpackage.yf6
    public final boolean g() {
        return p().g();
    }

    @Override // defpackage.yf6
    public final String getName() {
        return this.D;
    }

    @Override // defpackage.yf6
    public final void h(String str, Throwable th) {
        p().h(str, th);
    }

    public final int hashCode() {
        return this.D.hashCode();
    }

    @Override // defpackage.yf6
    public final void i(String str, Throwable th) {
        p().i(str, th);
    }

    @Override // defpackage.yf6
    public final void j(String str) {
        p().j(str);
    }

    @Override // defpackage.yf6
    public final void k(Exception exc) {
        p().k(exc);
    }

    @Override // defpackage.yf6
    public final void l(String str) {
        p().l(str);
    }

    @Override // defpackage.yf6
    public final void m(String str) {
        p().m(str);
    }

    @Override // defpackage.yf6
    public final boolean n(int i) {
        return p().n(i);
    }

    @Override // defpackage.yf6
    public final void o(Object obj, String str) {
        p().o(obj, str);
    }

    public final yf6 p() {
        if (this.E != null) {
            return this.E;
        }
        if (this.J) {
            return d47.D;
        }
        ft3 ft3Var = this.H;
        if (ft3Var != null) {
            return ft3Var;
        }
        LinkedBlockingQueue linkedBlockingQueue = this.I;
        ft3 ft3Var2 = new ft3();
        ft3Var2.E = this;
        ft3Var2.D = this.D;
        ft3Var2.F = linkedBlockingQueue;
        this.H = ft3Var2;
        return ft3Var2;
    }

    public final boolean q() {
        Boolean bool;
        Boolean bool2 = this.F;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        try {
            this.G = this.E.getClass().getMethod("log", z7a.class);
            bool = Boolean.TRUE;
            this.F = bool;
        } catch (NoSuchMethodException unused) {
            bool = Boolean.FALSE;
            this.F = bool;
        }
        return bool.booleanValue();
    }
}
