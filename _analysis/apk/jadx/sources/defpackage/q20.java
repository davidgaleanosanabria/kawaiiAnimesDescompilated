package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class q20 implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ r20 D;

    public q20(r20 r20Var) {
        this.D = r20Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.D.E.removeCallbacks(this);
        this.D.i();
        r20 r20Var = this.D;
        synchronized (r20Var.F) {
            if (r20Var.K) {
                r20Var.K = false;
                ArrayList arrayList = r20Var.H;
                r20Var.H = r20Var.I;
                r20Var.I = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.D.i();
        r20 r20Var = this.D;
        synchronized (r20Var.F) {
            if (r20Var.H.isEmpty()) {
                r20Var.D.removeFrameCallback(this);
                r20Var.K = false;
            }
        }
    }
}
