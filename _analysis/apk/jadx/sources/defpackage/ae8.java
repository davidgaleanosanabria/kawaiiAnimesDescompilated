package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ae8 implements vc3 {
    public final ExecutorService a;
    public final tq2 b;
    public final wf1 c;
    public final vg1 d;
    public zb3 e;
    public volatile zd8 f;
    public volatile boolean g;

    public ae8(ap6 ap6Var, uf1 uf1Var, ExecutorService executorService, long j, long j2) {
        this.a = executorService;
        xo6 xo6Var = ap6Var.b;
        xo6Var.getClass();
        Map map = Collections.EMPTY_MAP;
        Uri uri = xo6Var.a;
        String str = xo6Var.d;
        i6c.v(uri, "The uri must be set.");
        tq2 tq2Var = new tq2(uri, 0L, 1, null, map, j, j2, str, 4);
        this.b = tq2Var;
        wf1 wf1VarA = uf1Var.a();
        this.c = wf1VarA;
        this.d = new vg1(wf1VarA, tq2Var, null, new mk4((Object) this, (byte) 8));
    }

    @Override // defpackage.vc3
    public final void a(zb3 zb3Var) {
        this.e = zb3Var;
        try {
            if (!this.g) {
                this.f = new zd8(this);
                this.a.execute(this.f);
                try {
                    this.f.get();
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    cause.getClass();
                    if (cause instanceof IOException) {
                        throw ((IOException) cause);
                    }
                    String str = iib.a;
                    throw cause;
                }
            }
            zd8 zd8Var = this.f;
            zd8Var.getClass();
            zd8Var.a();
        } catch (Throwable th) {
            zd8 zd8Var2 = this.f;
            zd8Var2.getClass();
            zd8Var2.a();
            throw th;
        }
    }

    @Override // defpackage.vc3
    public final void cancel() {
        this.g = true;
        zd8 zd8Var = this.f;
        if (zd8Var != null) {
            zd8Var.cancel(true);
        }
    }

    @Override // defpackage.vc3
    public final void remove() {
        wf1 wf1Var = this.c;
        wf1Var.D.n(wf1Var.H.b(this.b));
    }
}
