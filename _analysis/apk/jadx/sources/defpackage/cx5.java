package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class cx5 implements yf6 {
    public final rba D;

    public cx5(String str) {
        this.D = new rba(new s7(str, (byte) 3));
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
        String name = p().getName();
        name.getClass();
        return name;
    }

    @Override // defpackage.yf6
    public final void h(String str, Throwable th) {
        p().h(str, th);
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
    public final void o(Object obj, String str) {
        p().o(obj, str);
    }

    public final yf6 p() {
        return (yf6) this.D.getValue();
    }
}
