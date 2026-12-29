package defpackage;

import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vg1 {
    public final wf1 a;
    public final xp9 b;
    public final tq2 c;
    public final String d;
    public final byte[] e;
    public final ug1 f;
    public long g;
    public long h;
    public long i;
    public volatile boolean j;

    public vg1(wf1 wf1Var, tq2 tq2Var, byte[] bArr, ug1 ug1Var) {
        this.a = wf1Var;
        this.b = wf1Var.D;
        this.c = tq2Var;
        this.e = bArr == null ? new byte[131072] : bArr;
        this.f = ug1Var;
        this.d = wf1Var.H.b(tq2Var);
        this.g = tq2Var.f;
    }

    public final void a() throws Exception {
        long j;
        long jH;
        long j2;
        long j3;
        long j4;
        if (this.j) {
            throw new InterruptedIOException();
        }
        xp9 xp9Var = this.b;
        String str = this.d;
        tq2 tq2Var = this.c;
        this.i = xp9Var.e(tq2Var.f, tq2Var.g, str);
        long j5 = tq2Var.g;
        long j6 = -1;
        if (j5 != -1) {
            j = tq2Var.f + j5;
            this.h = j;
        } else {
            long jA = ai2.a(this.b.h(this.d));
            j = jA == -1 ? -1L : jA;
            this.h = j;
        }
        ug1 ug1Var = this.f;
        if (ug1Var != null) {
            ug1Var.a(j == -1 ? -1L : j - this.c.f, this.i, 0L);
        }
        while (true) {
            long j7 = this.h;
            if (j7 != j6 && this.g >= j7) {
                return;
            }
            if (this.j) {
                throw new InterruptedIOException();
            }
            long j8 = this.h;
            long jF = this.b.f(this.g, j8 == j6 ? Long.MAX_VALUE : j8 - this.g, this.d);
            if (jF > 0) {
                this.g += jF;
                j2 = j6;
            } else {
                long j9 = -jF;
                if (j9 == Long.MAX_VALUE) {
                    j9 = j6;
                }
                long j10 = this.g;
                wf1 wf1Var = this.a;
                boolean z = true;
                int i = 0;
                boolean z2 = j10 + j9 == this.h || j9 == j6;
                if (j9 != j6) {
                    sq2 sq2VarA = tq2Var.a();
                    sq2VarA.f = j10;
                    sq2VarA.g = j9;
                    try {
                        jH = wf1Var.h(sq2VarA.a());
                    } catch (Exception unused) {
                        po2.k(wf1Var);
                        jH = j6;
                        z = false;
                    }
                } else {
                    jH = j6;
                    z = false;
                }
                if (!z) {
                    if (this.j) {
                        throw new InterruptedIOException();
                    }
                    sq2 sq2VarA2 = tq2Var.a();
                    sq2VarA2.f = j10;
                    sq2VarA2.g = j6;
                    try {
                        jH = wf1Var.h(sq2VarA2.a());
                    } catch (Exception e) {
                        po2.k(wf1Var);
                        throw e;
                    }
                }
                if (z2 && jH != j6) {
                    long j11 = jH + j10;
                    try {
                        if (this.h != j11) {
                            this.h = j11;
                            ug1 ug1Var2 = this.f;
                            if (ug1Var2 != null) {
                                ug1Var2.a(j11 == j6 ? j6 : j11 - this.c.f, this.i, 0L);
                            }
                        }
                    } catch (Exception e2) {
                        po2.k(wf1Var);
                        throw e2;
                    }
                }
                int i2 = 0;
                int i3 = 0;
                while (i2 != -1) {
                    if (this.j) {
                        throw new InterruptedIOException();
                    }
                    byte[] bArr = this.e;
                    i2 = wf1Var.read(bArr, i, bArr.length);
                    if (i2 != -1) {
                        long j12 = i2;
                        long j13 = this.i + j12;
                        this.i = j13;
                        ug1 ug1Var3 = this.f;
                        if (ug1Var3 != null) {
                            j3 = j6;
                            long j14 = this.h;
                            if (j14 == j3) {
                                j4 = j3;
                            } else {
                                ug1Var3 = ug1Var3;
                                j4 = j14 - this.c.f;
                            }
                            ug1Var3.a(j4, j13, j12);
                        } else {
                            j3 = j6;
                        }
                        i3 += i2;
                        j6 = j3;
                        i = 0;
                    }
                }
                j2 = j6;
                if (z2) {
                    long j15 = ((long) i3) + j10;
                    if (this.h != j15) {
                        this.h = j15;
                        ug1 ug1Var4 = this.f;
                        if (ug1Var4 != null) {
                            ug1Var4.a(j15 == j2 ? j2 : j15 - this.c.f, this.i, 0L);
                        }
                    }
                }
                wf1Var.close();
                this.g = j10 + ((long) i3);
            }
            j6 = j2;
        }
    }
}
