package defpackage;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class kh0 extends mh0 implements hl2 {
    public final vj4 S;
    public final xk2 T;
    public final q8a U;
    public final xk2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh0(rh0 rh0Var, boolean z, vj4 vj4Var, xk2 xk2Var, bl3 bl3Var) {
        super(z, rh0Var);
        xk2Var.getClass();
        this.S = vj4Var;
        this.T = xk2Var;
        q8a q8aVar = new q8a((xf5) xk2Var.get(mj4.U));
        this.U = q8aVar;
        this.V = xk2Var.plus(q8aVar);
    }

    @Override // defpackage.hl2
    public final xk2 k() {
        return this.V;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(oj2 oj2Var) throws Exception {
        jh0 jh0Var;
        Object obj;
        boolean zIsTerminated;
        if (oj2Var instanceof jh0) {
            jh0Var = (jh0) oj2Var;
            int i = jh0Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                jh0Var.F = i - Integer.MIN_VALUE;
            } else {
                jh0Var = new jh0(this, oj2Var);
            }
        } else {
            jh0Var = new jh0(this, oj2Var);
        }
        Object obj2 = jh0Var.D;
        int i2 = jh0Var.F;
        if (i2 == 0) {
            jy0.F(obj2);
            jh0Var.F = 1;
            Object objI = qh8.i(this.U, jh0Var);
            il2 il2Var = il2.D;
            if (objI == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj2);
        }
        for (wl0 wl0Var : xh0.a(this).d()) {
            wl0Var.getClass();
            tf2 tf2Var = (tf2) this.D.f(xh0.a);
            if (tf2Var != null && (obj = tf2Var.e().get(wl0Var)) != null) {
                if (obj instanceof AutoCloseable) {
                    AutoCloseable autoCloseable = (AutoCloseable) obj;
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else if (autoCloseable instanceof ExecutorService) {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else if (autoCloseable instanceof TypedArray) {
                        ((TypedArray) autoCloseable).recycle();
                    } else if (autoCloseable instanceof MediaMetadataRetriever) {
                        ((MediaMetadataRetriever) autoCloseable).release();
                    } else {
                        if (!(autoCloseable instanceof MediaDrm)) {
                            nb9.e();
                            return null;
                        }
                        ((MediaDrm) autoCloseable).release();
                    }
                }
                tf2Var.e().remove(wl0Var);
            }
        }
        return oab.a;
    }
}
