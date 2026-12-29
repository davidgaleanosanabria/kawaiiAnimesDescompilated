package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class er6 {
    public boolean a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;

    public er6() {
        this.b = new Object();
        this.c = new dr6(this);
        this.d = new WeakReference(null);
    }

    public final void a(fr6 fr6Var, Handler handler) {
        if (this.a) {
            this.a = false;
            handler.removeMessages(1);
            PlaybackStateCompat playbackStateCompat = fr6Var.f;
            long j = playbackStateCompat == null ? 0L : playbackStateCompat.H;
            boolean z = playbackStateCompat != null && playbackStateCompat.D == 3;
            boolean z2 = (516 & j) != 0;
            boolean z3 = (j & 514) != 0;
            if (z) {
                if (z3) {
                    e();
                }
            } else if (z2) {
                f();
            }
        }
    }

    public boolean b(d38 d38Var) {
        return d38Var.f == 6;
    }

    public boolean d(Intent intent) {
        fr6 fr6Var;
        nl0 nl0Var;
        KeyEvent keyEvent;
        if (Build.VERSION.SDK_INT < 27) {
            synchronized (this.b) {
                fr6Var = (fr6) ((WeakReference) this.d).get();
                nl0Var = (nl0) this.e;
            }
            if (fr6Var != null && nl0Var != null && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() == 0) {
                kr6 kr6VarB = fr6Var.b();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 85) {
                    a(fr6Var, nl0Var);
                    return false;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    a(fr6Var, nl0Var);
                    return true;
                }
                if (!this.a) {
                    this.a = true;
                    nl0Var.sendMessageDelayed(nl0Var.obtainMessage(1, kr6VarB), ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                nl0Var.removeMessages(1);
                this.a = false;
                PlaybackStateCompat playbackStateCompat = fr6Var.f;
                if (((playbackStateCompat == null ? 0L : playbackStateCompat.H) & 32) != 0) {
                    j();
                }
                return true;
            }
        }
        return false;
    }

    public final void g(d38 d38Var, e38 e38Var, long j) {
        List list = d38Var.a;
        List list2 = d38Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((l38) list.get(i)).c()) {
                return;
            }
        }
        if (b(d38Var)) {
            if (e38Var == e38.D && this.a) {
                h(d38Var);
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((l38) list2.get(i2)).a();
                }
            }
            if (e38Var == e38.E && !this.a && h(d38Var)) {
                int size3 = list2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((l38) list2.get(i3)).a();
                }
            }
        }
    }

    public abstract boolean h(d38 d38Var);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(ge4 ge4Var, oj2 oj2Var) throws Throwable {
        xc7 xc7Var;
        if (oj2Var instanceof xc7) {
            xc7Var = (xc7) oj2Var;
            int i = xc7Var.F;
            if ((i & Integer.MIN_VALUE) != 0) {
                xc7Var.F = i - Integer.MIN_VALUE;
            } else {
                xc7Var = new xc7(this, oj2Var);
            }
        } else {
            xc7Var = new xc7(this, oj2Var);
        }
        Object obj = xc7Var.D;
        int i2 = xc7Var.F;
        mj2 mj2Var = null;
        if (i2 == 0) {
            jy0.F(obj);
            this.a = true;
            re5 re5Var = new re5((Object) this, (Object) ge4Var, mj2Var, (byte) 8);
            xc7Var.F = 1;
            p8a p8aVar = new p8a(xc7Var, xc7Var.getContext());
            Object objK = pm6.K(p8aVar, true, p8aVar, re5Var);
            il2 il2Var = il2.D;
            if (objK == il2Var) {
                return il2Var;
            }
        } else {
            if (i2 != 1) {
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jy0.F(obj);
        }
        this.a = false;
        return oab.a;
    }

    public void e() {
    }

    public void f() {
    }

    public void j() {
    }

    public void k() {
    }

    public er6(o89 o89Var, ge4 ge4Var, q03 q03Var) {
        this.b = o89Var;
        this.c = ge4Var;
        this.d = q03Var;
        this.e = new b85((byte) 20);
    }

    public void c(String str) {
    }

    public void i(long j) {
    }
}
