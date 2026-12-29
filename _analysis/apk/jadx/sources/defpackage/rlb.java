package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
import androidx.work.WorkRequest;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rlb {
    public final no6 a;
    public final wlb b;
    public final short c;
    public boolean d;
    public long g;
    public boolean i;
    public boolean l;
    public boolean m;
    public int e = 0;
    public long f = -9223372036854775807L;
    public long h = -9223372036854775807L;
    public float j = 1.0f;
    public zba k = zba.a;

    /* JADX WARN: Type inference failed for: r2v1, types: [int, short] */
    public rlb(Context context, no6 no6Var, long j) {
        this.a = no6Var;
        this.c = (int) j;
        this.b = new wlb(context);
    }

    public final int a(long j, long j2, long j3, long j4, boolean z, boolean z2, long j5, long j6, uj0 uj0Var) {
        long j7;
        boolean z3;
        long j8;
        long j9;
        long j10;
        long j11;
        float f;
        float f2;
        uj0Var.a = -9223372036854775807L;
        uj0Var.b = -9223372036854775807L;
        boolean z4 = this.d;
        if (z4 && this.f == -9223372036854775807L) {
            this.f = j2;
        }
        long jM = (long) ((j - j2) / ((double) this.j));
        if (z4) {
            this.k.getClass();
            jM -= iib.M(SystemClock.elapsedRealtime()) - j3;
        }
        uj0Var.a = jM;
        if (!z || z2) {
            if (this.l) {
                if (this.h == -9223372036854775807L || this.i) {
                    int i = this.e;
                    if (i != 0) {
                        if (i == 1) {
                            j7 = -9223372036854775807L;
                        } else if (i == 2) {
                            j7 = -9223372036854775807L;
                            if (j2 < j4) {
                                z3 = false;
                            }
                        } else {
                            if (i != 3) {
                                nb9.p();
                                return 0;
                            }
                            this.k.getClass();
                            j7 = -9223372036854775807L;
                            long jM2 = iib.M(SystemClock.elapsedRealtime()) - this.g;
                            if (this.d) {
                                long j12 = this.f;
                                if (j12 == -9223372036854775807L || j12 == j2 || jM >= -30000 || jM2 <= 100000) {
                                }
                            }
                            z3 = false;
                        }
                        z3 = true;
                    } else {
                        j7 = -9223372036854775807L;
                        z3 = this.d;
                    }
                } else {
                    z3 = false;
                    j7 = -9223372036854775807L;
                }
                if (z3) {
                    return 0;
                }
                if (!this.d || j2 == this.f) {
                    return 5;
                }
                this.k.getClass();
                long jNanoTime = System.nanoTime();
                wlb wlbVar = this.b;
                long j13 = (uj0Var.a * 1000) + jNanoTime;
                long j14 = wlbVar.n;
                if (j != j14) {
                    wlbVar.o = wlbVar.l;
                    wlbVar.p = wlbVar.m;
                    wlbVar.q = j14;
                    wlbVar.j = wlbVar.k;
                }
                long j15 = wlbVar.o;
                if (j15 != -1) {
                    if (j5 != j7) {
                        f = (j6 - j15) * j5;
                        f2 = wlbVar.h;
                    } else {
                        f = (j - wlbVar.q) * 1000;
                        f2 = wlbVar.h;
                    }
                    long j16 = wlbVar.p + ((long) (f / f2));
                    if (Math.abs(j13 - j16) <= 20000000) {
                        j13 = j16;
                    } else {
                        wlbVar.b();
                    }
                }
                wlbVar.l = j6;
                wlbVar.m = j13;
                wlbVar.n = j;
                tlb tlbVar = wlbVar.c;
                if (tlbVar != null) {
                    long j17 = tlbVar.F;
                    long j18 = wlbVar.c.G;
                    if (j17 != j7 && j18 != j7) {
                        long j19 = (((j13 - j17) / j18) * j18) + j17;
                        if (j13 <= j19) {
                            j8 = j19 - j18;
                        } else {
                            j19 += j18;
                            j8 = j19;
                        }
                        long j20 = j19 - j13;
                        long j21 = j13 - j8;
                        long jAbs = Math.abs(j20 - j21);
                        if (jAbs < j18 / 2) {
                            j10 = j18;
                            long j22 = j10 / 4;
                            j9 = j8;
                            if (jAbs < j22) {
                                j11 = wlbVar.j;
                                if (j11 != 0) {
                                    wlbVar.k = j11;
                                } else {
                                    if (j20 < j21) {
                                        j22 = -j22;
                                    }
                                    wlbVar.k = j22;
                                    j11 = j22;
                                }
                            } else {
                                j11 = 0;
                                wlbVar.k = 0L;
                            }
                        } else {
                            j9 = j8;
                            j10 = j18;
                            j11 = wlbVar.j;
                            wlbVar.k = j11;
                        }
                        if (j20 + j11 >= j21) {
                            j19 = j9;
                        }
                        j13 = j19 - ((j10 * 80) / 100);
                    }
                }
                uj0Var.b = j13;
                long j23 = (j13 - jNanoTime) / 1000;
                uj0Var.a = j23;
                boolean z5 = (this.h == j7 || this.i) ? false : true;
                if (this.a.R0(j23, j2, z2, z5)) {
                    return 4;
                }
                long j24 = uj0Var.a;
                if (j24 >= -30000 || z2) {
                    return j24 <= 50000 ? 1 : 5;
                }
                return z5 ? 3 : 2;
            }
            if (this.a.R0(jM, j2, z2, true)) {
                return 4;
            }
            if (!this.d || uj0Var.a >= WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                this.m = true;
                return 5;
            }
        }
        return 3;
    }

    public final boolean b(boolean z) {
        if (z && (this.e == 3 || (this.m && !this.l))) {
            this.h = -9223372036854775807L;
            return true;
        }
        if (this.h == -9223372036854775807L) {
            return false;
        }
        this.k.getClass();
        if (SystemClock.elapsedRealtime() < this.h) {
            return true;
        }
        this.h = -9223372036854775807L;
        return false;
    }

    public final void c(boolean z) {
        long jElapsedRealtime;
        this.i = z;
        long j = this.c;
        if (j > 0) {
            this.k.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        } else {
            jElapsedRealtime = -9223372036854775807L;
        }
        this.h = jElapsedRealtime;
    }

    public final void d() {
        this.d = true;
        this.k.getClass();
        this.g = iib.M(SystemClock.elapsedRealtime());
        wlb wlbVar = this.b;
        wlbVar.d = true;
        wlbVar.b();
        if (!wlbVar.b) {
            DisplayManager displayManager = (DisplayManager) wlbVar.a.getSystemService("display");
            tlb vlbVar = null;
            if (displayManager != null) {
                try {
                    Choreographer choreographer = Choreographer.getInstance();
                    vlbVar = Build.VERSION.SDK_INT >= 33 ? new vlb(choreographer, displayManager) : new ulb(choreographer, displayManager);
                } catch (RuntimeException e) {
                    c6c.S("Vsync sampling disabled due to platform error", e);
                }
            }
            wlbVar.c = vlbVar;
            wlbVar.b = true;
        }
        tlb tlbVar = wlbVar.c;
        if (tlbVar != null) {
            tlbVar.a();
        }
        wlbVar.c(false);
    }

    public final void e(int i) {
        if (i == 0) {
            this.e = 1;
        } else if (i == 1) {
            this.e = 0;
        } else {
            if (i != 2) {
                nb9.p();
                return;
            }
            this.e = Math.min(this.e, 2);
        }
        this.b.b();
    }

    public final void f(Surface surface) {
        this.l = surface != null;
        this.m = false;
        wlb wlbVar = this.b;
        if (wlbVar.e != surface) {
            wlbVar.a();
            wlbVar.e = surface;
            wlbVar.c(true);
        }
        this.e = Math.min(this.e, 1);
    }

    public final void g(float f) {
        i6c.p(f > 0.0f);
        if (f == this.j) {
            return;
        }
        this.j = f;
        wlb wlbVar = this.b;
        wlbVar.h = f;
        wlbVar.c(false);
    }
}
