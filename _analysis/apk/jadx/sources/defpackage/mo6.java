package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mo6 implements Handler.Callback {
    public final Handler D;
    public final /* synthetic */ no6 E;

    public mo6(no6 no6Var, un6 un6Var) {
        this.E = no6Var;
        Handler handlerO = iib.o(this);
        this.D = handlerO;
        un6Var.U0(this, handlerO);
    }

    public final void a(long j) {
        Surface surface;
        no6 no6Var = this.E;
        aca acaVar = no6Var.p1;
        if (this != no6Var.d2 || no6Var.q0 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            no6Var.Z0 = true;
            return;
        }
        try {
            no6Var.F0(j);
            hmb hmbVar = no6Var.Y1;
            if (!hmbVar.equals(hmb.d) && !hmbVar.equals(no6Var.Z1)) {
                no6Var.Z1 = hmbVar;
                acaVar.t(hmbVar);
            }
            no6Var.b1.e++;
            rlb rlbVar = no6Var.s1;
            boolean z = rlbVar.e != 3;
            rlbVar.e = 3;
            rlbVar.k.getClass();
            rlbVar.g = iib.M(SystemClock.elapsedRealtime());
            if (z && (surface = no6Var.I1) != null) {
                Handler handler = (Handler) acaVar.E;
                if (handler != null) {
                    handler.post(new gm2(acaVar, surface, SystemClock.elapsedRealtime()));
                }
                no6Var.L1 = true;
            }
            no6Var.k0(j);
        } catch (ou3 e) {
            no6Var.a1 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = iib.a;
        a(((((long) i) & 4294967295L) << 32) | (((long) i2) & 4294967295L));
        return true;
    }
}
