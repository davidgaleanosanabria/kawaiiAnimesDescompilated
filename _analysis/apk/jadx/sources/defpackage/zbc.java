package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zbc extends Thread {
    public final WeakReference D;
    public final long E;
    public final CountDownLatch F = new CountDownLatch(1);
    public boolean G = false;

    public zbc(zb zbVar, long j) {
        this.D = new WeakReference(zbVar);
        this.E = j;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        zb zbVar;
        WeakReference weakReference = this.D;
        try {
            if (this.F.await(this.E, TimeUnit.MILLISECONDS) || (zbVar = (zb) weakReference.get()) == null) {
                return;
            }
            zbVar.b();
            this.G = true;
        } catch (InterruptedException unused) {
            zb zbVar2 = (zb) weakReference.get();
            if (zbVar2 != null) {
                zbVar2.b();
                this.G = true;
            }
        }
    }
}
