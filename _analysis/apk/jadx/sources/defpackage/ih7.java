package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ih7 implements g71, ei0, ch7, rkb {
    public static final byte[] G = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};
    public static final byte[] H = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};
    public int D;
    public int E;
    public Object F;

    public ih7(int i, int i2, wj3 wj3Var) {
        this.D = i;
        this.E = i2;
        this.F = new rh0(new y44(i, i2, wj3Var));
    }

    public static void h(ByteBuffer byteBuffer, long j, int i, int i2, boolean z) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i);
        byteBuffer.putInt(0);
        byteBuffer.put(w57.d(i2));
    }

    @Override // defpackage.ei0
    public final void A(int i, Object obj) {
        ((ei0) this.F).A(i + (this.E == 0 ? this.D : 0), obj);
    }

    @Override // defpackage.ei0
    public final Object C() {
        return ((ei0) this.F).C();
    }

    @Override // defpackage.ei0
    public final void G(Object obj, ge4 ge4Var) {
        ((ei0) this.F).G(obj, ge4Var);
    }

    @Override // defpackage.g71
    public final int b() {
        return this.D;
    }

    @Override // defpackage.ch7
    public final int c(int i) {
        int iC = ((ch7) this.F).c(i);
        if (i >= 0 && i <= this.E) {
            gjb.c(iC, this.D, i);
        }
        return iC;
    }

    @Override // defpackage.g71
    public final int d() {
        return this.E;
    }

    @Override // defpackage.g71
    public final int f() {
        int i = this.D;
        return i == -1 ? ((yp7) this.F).D() : i;
    }

    @Override // defpackage.pkb
    public final l60 g(long j, l60 l60Var, l60 l60Var2, l60 l60Var3) {
        return ((rh0) this.F).g(j, l60Var, l60Var2, l60Var3);
    }

    @Override // defpackage.ei0
    public final void j(int i, Object obj) {
        ((ei0) this.F).j(i + (this.E == 0 ? this.D : 0), obj);
    }

    @Override // defpackage.ei0
    public final void k(Object obj) {
        this.E++;
        ((ei0) this.F).k(obj);
    }

    @Override // defpackage.ei0
    public final void l() {
        ((ei0) this.F).l();
    }

    @Override // defpackage.rkb
    public final int o() {
        return this.E;
    }

    @Override // defpackage.ei0
    public final void p(int i, int i2, int i3) {
        int i4 = this.E == 0 ? this.D : 0;
        ((ei0) this.F).p(i + i4, i2 + i4, i3);
    }

    @Override // defpackage.ei0
    public final void q(int i, int i2) {
        ((ei0) this.F).q(i + (this.E == 0 ? this.D : 0), i2);
    }

    @Override // defpackage.rkb
    public final int r() {
        return this.D;
    }

    @Override // defpackage.pkb
    public final l60 s(long j, l60 l60Var, l60 l60Var2, l60 l60Var3) {
        return ((rh0) this.F).s(j, l60Var, l60Var2, l60Var3);
    }

    @Override // defpackage.ch7
    public final int t(int i) {
        int iT = ((ch7) this.F).t(i);
        if (i >= 0 && i <= this.D) {
            gjb.b(iT, this.E, i);
        }
        return iT;
    }

    @Override // defpackage.ei0
    public final void v() {
        if (this.E <= 0) {
            ee2.a("OffsetApplier up called with no corresponding down");
        }
        this.E--;
        ((ei0) this.F).v();
    }

    public ih7(ch7 ch7Var, int i, int i2) {
        this.F = ch7Var;
        this.D = i;
        this.E = i2;
    }

    public ih7() {
        this.F = new ih7[256];
        this.D = 0;
        this.E = 0;
    }

    public /* synthetic */ ih7(int i, int i2, Object obj) {
        this.D = i;
        this.E = i2;
        this.F = obj;
    }
}
