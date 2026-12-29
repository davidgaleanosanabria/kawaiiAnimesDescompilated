package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class kz3 implements jx9 {
    public final sj5 D;
    public long E;
    public boolean F;

    public kz3(sj5 sj5Var, long j) {
        this.D = sj5Var;
        this.E = j;
    }

    @Override // defpackage.jx9
    public final long P(long j, o81 o81Var) {
        long j2;
        long j3;
        int i;
        o81Var.getClass();
        if (this.F) {
            fi3.n("closed");
            return 0L;
        }
        sj5 sj5Var = this.D;
        long j4 = this.E;
        if (j < 0) {
            nb9.g(dl4.i(j, "byteCount < 0: "));
            return 0L;
        }
        long j5 = j + j4;
        long j6 = j4;
        while (true) {
            if (j6 < j5) {
                pb9 pb9VarV = o81Var.v(1);
                byte[] bArr = pb9VarV.a;
                int i2 = pb9VarV.c;
                j2 = -1;
                int iMin = (int) Math.min(j5 - j6, 8192 - i2);
                synchronized (sj5Var) {
                    bArr.getClass();
                    sj5Var.G.seek(j6);
                    i = 0;
                    while (true) {
                        if (i < iMin) {
                            int i3 = sj5Var.G.read(bArr, i2, iMin - i);
                            if (i3 != -1) {
                                i += i3;
                            } else if (i == 0) {
                                i = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i == -1) {
                    if (pb9VarV.b == pb9VarV.c) {
                        o81Var.D = pb9VarV.a();
                        xb9.a(pb9VarV);
                    }
                    if (j4 == j6) {
                        j3 = -1;
                        break;
                    }
                } else {
                    pb9VarV.c += i;
                    long j7 = i;
                    j6 += j7;
                    o81Var.E += j7;
                }
            } else {
                j2 = -1;
            }
            j3 = j6 - j4;
            break;
        }
        if (j3 != j2) {
            this.E += j3;
        }
        return j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        sj5 sj5Var = this.D;
        if (this.F) {
            return;
        }
        this.F = true;
        ReentrantLock reentrantLock = sj5Var.F;
        reentrantLock.lock();
        try {
            int i = sj5Var.E - 1;
            sj5Var.E = i;
            if (i == 0 && sj5Var.D) {
                reentrantLock.unlock();
                synchronized (sj5Var) {
                    sj5Var.G.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.jx9
    public final tna h() {
        return tna.d;
    }
}
