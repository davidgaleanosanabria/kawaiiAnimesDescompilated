package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class jm8 implements e91 {
    public final gr9 D;
    public final o81 E;
    public boolean F;

    public jm8(gr9 gr9Var) {
        gr9Var.getClass();
        this.D = gr9Var;
        this.E = new o81();
    }

    @Override // defpackage.e91
    public final e91 B(int i, byte[] bArr) {
        bArr.getClass();
        if (this.F) {
            fi3.n("closed");
            return null;
        }
        this.E.write(bArr, 0, i);
        b();
        return this;
    }

    @Override // defpackage.e91
    public final e91 C(String str) {
        str.getClass();
        if (this.F) {
            fi3.n("closed");
            return null;
        }
        this.E.N(str);
        b();
        return this;
    }

    @Override // defpackage.gr9
    public final void H(long j, o81 o81Var) {
        o81Var.getClass();
        if (this.F) {
            fi3.n("closed");
        } else {
            this.E.H(j, o81Var);
            b();
        }
    }

    public final e91 b() {
        if (this.F) {
            fi3.n("closed");
            return null;
        }
        o81 o81Var = this.E;
        long j = o81Var.E;
        if (j == 0) {
            j = 0;
        } else {
            pb9 pb9Var = o81Var.D;
            pb9Var.getClass();
            pb9 pb9Var2 = pb9Var.g;
            pb9Var2.getClass();
            int i = pb9Var2.c;
            if (i < 8192 && pb9Var2.e) {
                j -= (long) (i - pb9Var2.b);
            }
        }
        if (j > 0) {
            this.D.H(j, o81Var);
        }
        return this;
    }

    @Override // defpackage.gr9, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        gr9 gr9Var = this.D;
        if (this.F) {
            return;
        }
        o81 o81Var = this.E;
        long j = o81Var.E;
        if (j > 0) {
            gr9Var.H(j, o81Var);
        }
        th = null;
        try {
            gr9Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.F = true;
        if (th != null) {
            throw th;
        }
    }

    public final e91 d(byte[] bArr) {
        bArr.getClass();
        if (this.F) {
            fi3.n("closed");
            return null;
        }
        this.E.write(bArr, 0, bArr.length);
        b();
        return this;
    }

    public final e91 e(long j) {
        if (this.F) {
            fi3.n("closed");
            return null;
        }
        this.E.z(j);
        b();
        return this;
    }

    @Override // defpackage.e91, defpackage.gr9, java.io.Flushable
    public final void flush() {
        if (this.F) {
            fi3.n("closed");
            return;
        }
        o81 o81Var = this.E;
        long j = o81Var.E;
        gr9 gr9Var = this.D;
        if (j > 0) {
            gr9Var.H(j, o81Var);
        }
        gr9Var.flush();
    }

    @Override // defpackage.gr9
    public final tna h() {
        return this.D.h();
    }

    public final e91 i(int i) {
        if (this.F) {
            fi3.n("closed");
            return null;
        }
        this.E.F(i);
        b();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.F;
    }

    public final String toString() {
        return "buffer(" + this.D + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.F) {
            fi3.n("closed");
            return 0;
        }
        int iWrite = this.E.write(byteBuffer);
        b();
        return iWrite;
    }

    @Override // defpackage.e91
    public final e91 writeByte(int i) {
        if (this.F) {
            fi3.n("closed");
            return null;
        }
        this.E.y(i);
        b();
        return this;
    }
}
