package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vfc implements Runnable {
    public final long D;
    public final long E;
    public final boolean F;
    public final /* synthetic */ yfc G;

    public vfc(yfc yfcVar, boolean z) {
        Objects.requireNonNull(yfcVar);
        this.G = yfcVar;
        this.D = System.currentTimeMillis();
        this.E = SystemClock.elapsedRealtime();
        this.F = z;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        yfc yfcVar = this.G;
        if (yfcVar.e) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e) {
            yfcVar.b(e, false, this.F);
            b();
        }
    }

    public void b() {
    }
}
