package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class eca {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public eca(Handler handler) {
        this.a = handler;
    }

    public static dca c() {
        dca dcaVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            dcaVar = arrayList.isEmpty() ? new dca() : (dca) arrayList.remove(arrayList.size() - 1);
        }
        return dcaVar;
    }

    public final dca a(int i) {
        dca dcaVarC = c();
        dcaVarC.a = this.a.obtainMessage(i);
        return dcaVarC;
    }

    public final dca b(int i, Object obj) {
        dca dcaVarC = c();
        dcaVarC.a = this.a.obtainMessage(i, obj);
        return dcaVarC;
    }

    public final void d(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void e() {
        this.a.removeCallbacksAndMessages(null);
    }

    public final void f(int i) {
        i6c.p(i != 0);
        this.a.removeMessages(i);
    }

    public final void g(int i) {
        this.a.sendEmptyMessage(i);
    }
}
