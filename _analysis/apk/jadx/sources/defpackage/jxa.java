package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jxa extends vz0 {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m;
    public int n;
    public long o;

    @Override // defpackage.vz0
    public final yn0 a(yn0 yn0Var) throws bo0 {
        if (!iib.H(yn0Var.c)) {
            throw new bo0(yn0Var);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? yn0.e : yn0Var;
    }

    @Override // defpackage.vz0
    public final void b() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override // defpackage.vz0
    public final void c() {
        if (this.k) {
            int i = this.n;
            if (i > 0) {
                this.o += (long) (i / this.b.d);
            }
            this.n = 0;
        }
    }

    @Override // defpackage.vz0
    public final void d() {
        this.m = iib.b;
    }

    @Override // defpackage.vz0, defpackage.co0
    public final boolean f() {
        return super.f() && this.n == 0;
    }

    @Override // defpackage.vz0, defpackage.co0
    public final ByteBuffer g() {
        int i;
        if (super.f() && (i = this.n) > 0) {
            m(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.g();
    }

    @Override // defpackage.co0
    public final void i(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i != 0) {
            int iMin = Math.min(i, this.l);
            this.o += (long) (iMin / this.b.d);
            this.l -= iMin;
            byteBuffer.position(iPosition + iMin);
            if (this.l > 0) {
                return;
            }
            int i2 = i - iMin;
            int length = (this.n + i2) - this.m.length;
            ByteBuffer byteBufferM = m(length);
            int iJ = iib.j(length, 0, this.n);
            byteBufferM.put(this.m, 0, iJ);
            int iJ2 = iib.j(length - iJ, 0, i2);
            byteBuffer.limit(byteBuffer.position() + iJ2);
            byteBufferM.put(byteBuffer);
            byteBuffer.limit(iLimit);
            int i3 = i2 - iJ2;
            int i4 = this.n - iJ;
            this.n = i4;
            byte[] bArr = this.m;
            System.arraycopy(bArr, iJ, bArr, 0, i4);
            byteBuffer.get(this.m, this.n, i3);
            this.n += i3;
            byteBufferM.flip();
        }
    }

    @Override // defpackage.co0
    public final long l(long j) {
        return Math.max(0L, j - iib.T(this.b.a, this.j + this.i));
    }
}
