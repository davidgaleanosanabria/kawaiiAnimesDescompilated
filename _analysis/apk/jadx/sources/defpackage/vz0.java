package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vz0 implements co0 {
    public yn0 b;
    public yn0 c;
    public yn0 d;
    public yn0 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public vz0() {
        ByteBuffer byteBuffer = co0.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        yn0 yn0Var = yn0.e;
        this.d = yn0Var;
        this.e = yn0Var;
        this.b = yn0Var;
        this.c = yn0Var;
    }

    public yn0 a(yn0 yn0Var) throws bo0 {
        if (yn0Var.c == 2) {
            return yn0Var.a == -1 ? yn0.e : yn0Var;
        }
        throw new bo0(yn0Var);
    }

    @Override // defpackage.co0
    public boolean e() {
        return this.e != yn0.e;
    }

    @Override // defpackage.co0
    public boolean f() {
        return this.h && this.g == co0.a;
    }

    @Override // defpackage.co0
    public ByteBuffer g() {
        ByteBuffer byteBuffer = this.g;
        this.g = co0.a;
        return byteBuffer;
    }

    @Override // defpackage.co0
    public final void h(ao0 ao0Var) {
        this.g = co0.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override // defpackage.co0
    public final yn0 j(yn0 yn0Var) {
        this.d = yn0Var;
        this.e = a(yn0Var);
        return e() ? this.e : yn0.e;
    }

    @Override // defpackage.co0
    public final void k() {
        this.h = true;
        c();
    }

    public final ByteBuffer m(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // defpackage.co0
    public final void reset() {
        ByteBuffer byteBuffer = co0.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        yn0 yn0Var = yn0.e;
        this.d = yn0Var;
        this.e = yn0Var;
        this.b = yn0Var;
        this.c = yn0Var;
        d();
    }

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }
}
