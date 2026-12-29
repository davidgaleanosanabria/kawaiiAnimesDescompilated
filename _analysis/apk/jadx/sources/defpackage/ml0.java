package defpackage;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ml0 implements un6 {
    public final MediaCodec D;
    public final ql0 E;
    public final xn6 F;
    public final cj6 G;
    public boolean H;
    public byte I = 0;

    public ml0(MediaCodec mediaCodec, HandlerThread handlerThread, xn6 xn6Var, cj6 cj6Var) {
        this.D = mediaCodec;
        this.E = new ql0(handlerThread);
        this.F = xn6Var;
        this.G = cj6Var;
    }

    public static String a(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // defpackage.un6
    public final void A0(Surface surface) {
        this.D.setOutputSurface(surface);
    }

    @Override // defpackage.un6
    public final MediaFormat G() {
        MediaFormat mediaFormat;
        ql0 ql0Var = this.E;
        synchronized (ql0Var.a) {
            mediaFormat = ql0Var.h;
            if (mediaFormat == null) {
                throw new IllegalStateException();
            }
        }
        return mediaFormat;
    }

    @Override // defpackage.un6
    public final ByteBuffer G0(int i) {
        return this.D.getOutputBuffer(i);
    }

    @Override // defpackage.un6
    public final void L() {
        this.D.detachOutputSurface();
    }

    @Override // defpackage.un6
    public final void R0(ArrayList arrayList) {
        this.D.subscribeToVendorParameters(arrayList);
    }

    @Override // defpackage.un6
    public final void U(int i, long j) {
        this.D.releaseOutputBuffer(i, j);
    }

    @Override // defpackage.un6
    public final void U0(mo6 mo6Var, Handler handler) {
        this.D.setOnFrameRenderedListener(new jl0(this, mo6Var, (byte) 0), handler);
    }

    @Override // defpackage.un6
    public final int V() {
        this.F.g();
        ql0 ql0Var = this.E;
        synchronized (ql0Var.a) {
            ql0Var.b();
            int i = -1;
            if (ql0Var.l > 0 || ql0Var.m) {
                return -1;
            }
            lv1 lv1Var = ql0Var.d;
            int i2 = lv1Var.E;
            int i3 = lv1Var.F;
            if (!(i2 == i3)) {
                if (i2 == i3) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                i = ((int[]) lv1Var.H)[i2];
                lv1Var.E = (i2 + 1) & lv1Var.G;
            }
            return i;
        }
    }

    @Override // defpackage.un6
    public final boolean W0(vj4 vj4Var) {
        ql0 ql0Var = this.E;
        synchronized (ql0Var.a) {
            ql0Var.o = vj4Var;
        }
        return true;
    }

    public final void b(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        cj6 cj6Var;
        LoudnessCodecController loudnessCodecController;
        ql0 ql0Var = this.E;
        HandlerThread handlerThread = ql0Var.b;
        i6c.z(ql0Var.c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = this.D;
        mediaCodec.setCallback(ql0Var, handler);
        ql0Var.c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i);
        Trace.endSection();
        this.F.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (cj6Var = this.G) != null && ((loudnessCodecController = cj6Var.b) == null || loudnessCodecController.addMediaCodec(mediaCodec))) {
            i6c.z(cj6Var.a.add(mediaCodec));
        }
        this.I = (byte) 1;
    }

    @Override // defpackage.un6
    public final int b0(MediaCodec.BufferInfo bufferInfo) {
        this.F.g();
        ql0 ql0Var = this.E;
        synchronized (ql0Var.a) {
            ql0Var.b();
            if (ql0Var.l > 0 || ql0Var.m) {
                return -1;
            }
            lv1 lv1Var = ql0Var.e;
            int i = lv1Var.E;
            int i2 = lv1Var.F;
            if (i == i2) {
                return -1;
            }
            if (i == i2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = ((int[]) lv1Var.H)[i];
            lv1Var.E = (i + 1) & lv1Var.G;
            if (i3 >= 0) {
                ql0Var.h.getClass();
                MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) ql0Var.f.remove();
                bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
            } else if (i3 == -2) {
                ql0Var.h = (MediaFormat) ql0Var.g.remove();
            }
            return i3;
        }
    }

    @Override // defpackage.un6
    public final void c1(ArrayList arrayList) {
        this.D.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // defpackage.un6
    public final void d(Bundle bundle) {
        this.F.d(bundle);
    }

    @Override // defpackage.un6
    public final void e(int i, bp2 bp2Var, long j, int i2) {
        this.F.e(i, bp2Var, j, i2);
    }

    @Override // defpackage.un6
    public final void f(int i, int i2, int i3, long j) {
        this.F.f(i, i2, i3, j);
    }

    @Override // defpackage.un6
    public final void flush() {
        this.F.flush();
        this.D.flush();
        ql0 ql0Var = this.E;
        synchronized (ql0Var.a) {
            ql0Var.l++;
            Handler handler = ql0Var.c;
            String str = iib.a;
            handler.post(new j0((Object) ql0Var, (byte) 9));
        }
        this.D.start();
    }

    @Override // defpackage.un6
    public final void j(int i) {
        this.D.releaseOutputBuffer(i, false);
    }

    @Override // defpackage.un6
    public final void j0(wma wmaVar) {
        ql0 ql0Var = this.E;
        synchronized (ql0Var.a) {
            ql0Var.b();
            this.F.g();
            wmaVar.run();
        }
    }

    @Override // defpackage.un6
    public final void n0(int i) {
        this.D.setVideoScalingMode(i);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0081 A[PHI: r0 r1
  0x0081: PHI (r0v6 'th' java.lang.Throwable) = (r0v1 'th' java.lang.Throwable), (r0v7 'th' java.lang.Throwable) binds: [B:50:0x007f, B:31:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x0081: PHI (r1v5 cj6) = (r1v2 cj6), (r1v7 cj6) binds: [B:50:0x007f, B:31:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.un6
    public final void release() {
        cj6 cj6Var;
        cj6 cj6Var2;
        cj6 cj6Var3;
        try {
            if (this.I == 1) {
                this.F.shutdown();
                ql0 ql0Var = this.E;
                synchronized (ql0Var.a) {
                    try {
                        ql0Var.m = true;
                        ql0Var.b.quit();
                        ql0Var.a();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.I = (byte) 2;
            if (this.H) {
                return;
            }
            try {
                int i = Build.VERSION.SDK_INT;
                if (i >= 30 && i < 33) {
                    this.D.stop();
                }
                if (i >= 35 && (cj6Var3 = this.G) != null) {
                    cj6Var3.a(this.D);
                }
                this.D.release();
                this.H = true;
            } catch (Throwable th2) {
                th = th2;
                if (Build.VERSION.SDK_INT >= 35 && (cj6Var = this.G) != null) {
                    cj6Var.a(this.D);
                }
                this.D.release();
                this.H = true;
                throw th;
            }
        } catch (Throwable th3) {
            if (!this.H) {
                try {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 30 && i2 < 33) {
                        this.D.stop();
                    }
                    if (i2 >= 35 && (cj6Var2 = this.G) != null) {
                        cj6Var2.a(this.D);
                    }
                    this.D.release();
                    this.H = true;
                } catch (Throwable th4) {
                    th = th4;
                    if (Build.VERSION.SDK_INT >= 35 && (cj6Var = this.G) != null) {
                        cj6Var.a(this.D);
                    }
                    this.D.release();
                    this.H = true;
                    throw th;
                }
            }
            throw th3;
        }
    }

    @Override // defpackage.un6
    public final ByteBuffer z0(int i) {
        return this.D.getInputBuffer(i);
    }
}
