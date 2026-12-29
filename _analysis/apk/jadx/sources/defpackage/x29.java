package defpackage;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class x29 implements Runnable {
    public final /* synthetic */ byte D;
    public final Runnable E;

    public /* synthetic */ x29(Runnable runnable, byte b) {
        this.D = b;
        this.E = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.D;
        Runnable runnable = this.E;
        switch (b) {
            case 0:
                try {
                    runnable.run();
                } catch (Exception unused) {
                    eb3.k("Executor");
                    return;
                }
                break;
            case 1:
                runnable.run();
                break;
            default:
                Process.setThreadPriority(0);
                runnable.run();
                break;
        }
    }

    public final String toString() {
        switch (this.D) {
            case 1:
                return this.E.toString();
            default:
                return super.toString();
        }
    }
}
