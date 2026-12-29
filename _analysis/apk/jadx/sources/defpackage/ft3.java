package defpackage;

import java.io.Serializable;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ft3 implements yf6, Serializable {
    public String D;
    public x7a E;
    public LinkedBlockingQueue F;

    @Override // defpackage.yf6
    public final boolean a() {
        return true;
    }

    @Override // defpackage.yf6
    public final boolean b() {
        return true;
    }

    @Override // defpackage.yf6
    public final void c(String str, Throwable th) {
        p(1, null);
    }

    @Override // defpackage.yf6
    public final boolean d() {
        return true;
    }

    @Override // defpackage.yf6
    public final boolean e() {
        return true;
    }

    @Override // defpackage.yf6
    public final void f(String str) {
        p(4, null);
    }

    @Override // defpackage.yf6
    public final boolean g() {
        return true;
    }

    @Override // defpackage.yf6
    public final String getName() {
        return this.D;
    }

    @Override // defpackage.yf6
    public final void h(String str, Throwable th) {
        p(5, null);
    }

    @Override // defpackage.yf6
    public final void i(String str, Throwable th) {
        p(4, null);
    }

    @Override // defpackage.yf6
    public final void j(String str) {
        p(3, null);
    }

    @Override // defpackage.yf6
    public final void k(Exception exc) {
        p(2, null);
    }

    @Override // defpackage.yf6
    public final void l(String str) {
        p(2, null);
    }

    @Override // defpackage.yf6
    public final void m(String str) {
        p(5, null);
    }

    @Override // defpackage.yf6
    public final void o(Object obj, String str) {
        p(4, new Object[]{obj});
    }

    public final void p(int i, Object[] objArr) {
        z7a z7aVar = new z7a();
        System.currentTimeMillis();
        z7aVar.a = i;
        z7aVar.b = this.E;
        Thread.currentThread().getName();
        z7aVar.c = objArr;
        this.F.add(z7aVar);
    }
}
