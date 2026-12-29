package defpackage;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class el0 extends Thread {
    public final /* synthetic */ byte D = 0;

    public /* synthetic */ el0(String str) {
        super(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.D) {
            case 0:
                break;
            default:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
                break;
        }
        while (true) {
            try {
                ReentrantLock reentrantLock = fl0.j;
                reentrantLock.lock();
                try {
                    fl0 fl0VarB = kp7.b();
                    if (fl0VarB == fl0.i) {
                        fl0.i = null;
                        return;
                    } else {
                        reentrantLock.unlock();
                        if (fl0VarB != null) {
                            fl0VarB.j();
                        }
                    }
                } finally {
                    reentrantLock.unlock();
                }
            } catch (InterruptedException unused2) {
            }
        }
    }

    public /* synthetic */ el0(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
