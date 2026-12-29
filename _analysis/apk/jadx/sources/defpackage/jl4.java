package defpackage;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jl4 {
    public boolean A;
    public RectF B;
    public final ml4 a;
    public Outline f;
    public float j;
    public pe0 k;
    public kw l;
    public kw m;
    public boolean n;
    public yj1 o;
    public cw p;
    public int q;
    public boolean s;
    public long t;
    public long u;
    public int v;
    public int w;
    public int x;
    public int y;
    public long z;
    public q03 b = sbc.c;
    public ny5 c = ny5.D;
    public vd4 d = new i94(12);
    public final il4 e = new il4(this, 0);
    public boolean g = true;
    public long h = 0;
    public long i = 9205357640488583168L;
    public final ca1 r = new ca1();

    static {
        vc5.c(Build.FINGERPRINT, "robolectric");
    }

    public jl4(ml4 ml4Var) {
        this.a = ml4Var;
        ml4Var.E(false);
        this.t = 0L;
        this.u = 0L;
        this.z = 9205357640488583168L;
    }

    public final void a() {
        Outline outline;
        if (this.g) {
            boolean z = this.A;
            Outline outline2 = null;
            ml4 ml4Var = this.a;
            if (z || ml4Var.L() > 0.0f) {
                kw kwVar = this.l;
                if (kwVar != null) {
                    Path path = kwVar.a;
                    RectF rectF = this.B;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.B = rectF;
                    }
                    path.computeBounds(rectF, false);
                    int i = Build.VERSION.SDK_INT;
                    if (i > 28 || path.isConvex()) {
                        outline = this.f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f = outline;
                        }
                        if (i >= 30) {
                            outline.setPath(path);
                        } else {
                            outline.setConvexPath(path);
                        }
                        outline.offset(this.v, this.w);
                        this.n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.n = true;
                        outline = null;
                    }
                    this.l = kwVar;
                    if (outline != null) {
                        outline.setAlpha(ml4Var.a());
                        outline2 = outline;
                    }
                    ml4Var.f(outline2, (((long) Math.round(rectF.width())) << 32) | (((long) Math.round(rectF.height())) & 4294967295L));
                    if (this.n && this.A) {
                        ml4Var.E(false);
                        ml4Var.h();
                    } else {
                        ml4Var.E(this.A);
                    }
                } else {
                    ml4Var.E(this.A);
                    Outline outline4 = this.f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f = outline4;
                    }
                    Outline outline5 = outline4;
                    long jK = no2.K(this.u);
                    long j = this.h;
                    long j2 = this.i;
                    long j3 = j2 == 9205357640488583168L ? jK : j2;
                    int i2 = (int) (j >> 32);
                    int i3 = (int) (j & 4294967295L);
                    outline5.setRoundRect(Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i3)), Math.round(Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i3)), this.j);
                    outline5.setAlpha(ml4Var.a());
                    ml4Var.f(outline5, no2.I(j3));
                }
            } else {
                ml4Var.E(false);
                ml4Var.f(null, 0L);
            }
        }
        this.g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:0: B:14:0x002d->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:0: B:14:0x002d->B:24:0x006a], SYNTHETIC] */
    public final void b() {
        if (this.s && this.q == 0) {
            ca1 ca1Var = this.r;
            jl4 jl4Var = (jl4) ca1Var.E;
            if (jl4Var != null) {
                jl4Var.q--;
                jl4Var.b();
                ca1Var.E = null;
            }
            a37 a37Var = (a37) ca1Var.G;
            if (a37Var != null) {
                Object[] objArr = a37Var.b;
                long[] jArr = a37Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    jl4 jl4Var2 = (jl4) objArr[(i << 3) + i3];
                                    jl4Var2.q--;
                                    jl4Var2.b();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                a37Var.b();
            }
            this.a.h();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[LOOP:0: B:20:0x0059->B:30:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[EDGE_INSN: B:34:0x0099->B:31:0x0099 BREAK  A[LOOP:0: B:20:0x0059->B:30:0x0096], SYNTHETIC] */
    public final void c(zg3 zg3Var) {
        ca1 ca1Var = this.r;
        ca1Var.F = (jl4) ca1Var.E;
        a37 a37Var = (a37) ca1Var.G;
        if (a37Var != null && a37Var.h()) {
            a37 a37Var2 = (a37) ca1Var.H;
            if (a37Var2 == null) {
                a37 a37Var3 = z59.a;
                a37Var2 = new a37();
                ca1Var.H = a37Var2;
            }
            a37Var2.j(a37Var);
            a37Var.b();
        }
        ca1Var.D = true;
        this.d.invoke(zg3Var);
        ca1Var.D = false;
        jl4 jl4Var = (jl4) ca1Var.F;
        if (jl4Var != null) {
            jl4Var.q--;
            jl4Var.b();
        }
        a37 a37Var4 = (a37) ca1Var.H;
        if (a37Var4 == null || !a37Var4.h()) {
            return;
        }
        Object[] objArr = a37Var4.b;
        long[] jArr = a37Var4.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            jl4 jl4Var2 = (jl4) objArr[(i << 3) + i3];
                            jl4Var2.q--;
                            jl4Var2.b();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        a37Var4.b();
    }

    public final pe0 d() {
        pe0 gm7Var;
        pe0 pe0Var = this.k;
        kw kwVar = this.l;
        if (pe0Var != null) {
            return pe0Var;
        }
        if (kwVar != null) {
            fm7 fm7Var = new fm7(kwVar);
            this.k = fm7Var;
            return fm7Var;
        }
        long jK = no2.K(this.u);
        long j = this.h;
        long j2 = this.i;
        if (j2 != 9205357640488583168L) {
            jK = j2;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jK >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jK & 4294967295L)) + fIntBitsToFloat2;
        float f = this.j;
        if (f > 0.0f) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
            float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat6)) & 4294967295L);
            gm7Var = new hm7(new qz8(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, jFloatToRawIntBits2, jFloatToRawIntBits2, jFloatToRawIntBits2, jFloatToRawIntBits2));
        } else {
            gm7Var = new gm7(new qo8(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.k = gm7Var;
        return gm7Var;
    }

    public final void e(q03 q03Var, ny5 ny5Var, long j, vd4 vd4Var) {
        boolean zB = ma5.b(this.u, j);
        ml4 ml4Var = this.a;
        if (!zB) {
            this.u = j;
            long j2 = this.t;
            ml4Var.i((int) (j2 >> 32), j, (int) (j2 & 4294967295L));
            if (this.i == 9205357640488583168L) {
                this.g = true;
                a();
            }
        }
        this.b = q03Var;
        this.c = ny5Var;
        this.d = vd4Var;
        ml4Var.n(q03Var, ny5Var, this, this.e);
    }

    public final void f(long j, long j2, float f) {
        long jF = zg7.f(j, (((long) Float.floatToRawIntBits(this.v)) << 32) | (((long) Float.floatToRawIntBits(this.w)) & 4294967295L));
        if (zg7.b(this.h, jF) && jr9.b(this.i, j2) && this.j == f && this.l == null) {
            return;
        }
        this.k = null;
        this.l = null;
        this.g = true;
        this.n = false;
        this.h = jF;
        this.i = j2;
        this.j = f;
        a();
    }
}
