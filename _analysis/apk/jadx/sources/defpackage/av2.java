package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class av2 implements ox3 {
    public final lq2 E;
    public final long F;
    public long G;
    public int I;
    public int J;
    public byte[] H = new byte[65536];
    public final byte[] D = new byte[4096];

    static {
        bp6.a("media3.extractor");
    }

    public av2(lq2 lq2Var, long j, long j2) {
        this.E = lq2Var;
        this.G = j;
        this.F = j2;
    }

    @Override // defpackage.ox3
    public final boolean C(int i, boolean z) throws EOFException, InterruptedIOException {
        a(i);
        int iB = this.J - this.I;
        while (iB < i) {
            av2 av2Var = this;
            int i2 = i;
            boolean z2 = z;
            iB = av2Var.b(this.H, this.I, i2, iB, z2);
            if (iB == -1) {
                return false;
            }
            av2Var.J = av2Var.I + iB;
            this = av2Var;
            i = i2;
            z = z2;
        }
        this.I += i;
        return true;
    }

    @Override // defpackage.ox3
    public final void G(byte[] bArr, int i, int i2) {
        k(bArr, i, i2, false);
    }

    public final void a(int i) {
        int i2 = this.I + i;
        byte[] bArr = this.H;
        if (i2 > bArr.length) {
            this.H = Arrays.copyOf(this.H, iib.j(bArr.length << 1, 65536 + i2, i2 + 524288));
        }
    }

    public final int b(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.E.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    public final void d(int i) {
        int i2 = this.J - i;
        this.J = i2;
        this.I = 0;
        byte[] bArr = this.H;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.H = bArr2;
    }

    @Override // defpackage.ox3
    public final boolean e(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = this.J;
        if (i3 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i3, i2);
            System.arraycopy(this.H, 0, bArr, i, iMin);
            d(iMin);
        }
        int iB = iMin;
        while (iB < i2 && iB != -1) {
            iB = b(bArr, i, i2, iB, z);
        }
        if (iB != -1) {
            this.G += (long) iB;
        }
        return iB != -1;
    }

    @Override // defpackage.ox3
    public final long getLength() {
        return this.F;
    }

    @Override // defpackage.ox3
    public final long getPosition() {
        return this.G;
    }

    @Override // defpackage.ox3
    public final boolean j(int i, boolean z) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.J, i);
        d(iMin);
        int iB = iMin;
        while (iB < i && iB != -1) {
            byte[] bArr = this.D;
            iB = b(bArr, -iB, Math.min(i, bArr.length + iB), iB, z);
        }
        if (iB != -1) {
            this.G += (long) iB;
        }
        return iB != -1;
    }

    @Override // defpackage.ox3
    public final boolean k(byte[] bArr, int i, int i2, boolean z) {
        if (!C(i2, z)) {
            return false;
        }
        System.arraycopy(this.H, this.I - i2, bArr, i, i2);
        return true;
    }

    @Override // defpackage.ox3
    public final long l() {
        return this.G + ((long) this.I);
    }

    @Override // defpackage.ox3
    public final void p(int i) throws EOFException, InterruptedIOException {
        C(i, false);
    }

    @Override // defpackage.lq2
    public final int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        av2 av2Var;
        int i3 = this.J;
        int iB = 0;
        if (i3 != 0) {
            int iMin = Math.min(i3, i2);
            System.arraycopy(this.H, 0, bArr, i, iMin);
            d(iMin);
            iB = iMin;
        }
        if (iB == 0) {
            av2Var = this;
            iB = av2Var.b(bArr, i, i2, 0, true);
        } else {
            av2Var = this;
        }
        if (iB != -1) {
            av2Var.G += (long) iB;
        }
        return iB;
    }

    @Override // defpackage.ox3
    public final void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        e(bArr, i, i2, false);
    }

    @Override // defpackage.ox3
    public final int u(int i) throws EOFException, InterruptedIOException {
        av2 av2Var;
        int iMin = Math.min(this.J, i);
        d(iMin);
        if (iMin == 0) {
            byte[] bArr = this.D;
            av2Var = this;
            iMin = av2Var.b(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            av2Var = this;
        }
        if (iMin != -1) {
            av2Var.G += (long) iMin;
        }
        return iMin;
    }

    @Override // defpackage.ox3
    public final int v(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        av2 av2Var;
        int iMin;
        a(i2);
        int i3 = this.J;
        int i4 = this.I;
        int i5 = i3 - i4;
        if (i5 == 0) {
            av2Var = this;
            iMin = av2Var.b(this.H, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            av2Var.J += iMin;
        } else {
            av2Var = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(av2Var.H, av2Var.I, bArr, i, iMin);
        av2Var.I += iMin;
        return iMin;
    }

    @Override // defpackage.ox3
    public final void x() {
        this.I = 0;
    }

    @Override // defpackage.ox3
    public final void y(int i) throws EOFException, InterruptedIOException {
        j(i, false);
    }
}
