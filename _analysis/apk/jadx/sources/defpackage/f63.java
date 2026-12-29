package defpackage;

import android.content.ComponentCallbacks;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.view.ContextMenu;
import android.view.View;
import java.util.ArrayList;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class f63 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, ComponentCallbacks, View.OnCreateContextMenuListener, b96, jnb, mn4, c59 {
    public static final Object S = new Object();
    public final int D = -1;
    public final String E = UUID.randomUUID().toString();
    public final ic4 F = new ic4((byte) 0);
    public final boolean G = true;
    public yx1 H;
    public final v76 I;
    public e96 J;
    public ie5 K;
    public final ArrayList L;
    public final y47 M;
    public final d63 N;
    public final boolean O;
    public int P;
    public boolean Q;
    public boolean R;

    public f63() {
        byte b = 0;
        new b63(this, (byte) 1);
        this.I = v76.H;
        new c27();
        this.L = new ArrayList();
        this.M = new y47((Object) this, (byte) 21);
        this.J = new e96(this, true);
        this.K = new ie5(new b59(this, new m97(this, (byte) 26)));
        ArrayList arrayList = this.L;
        y47 y47Var = this.M;
        if (!arrayList.contains(y47Var)) {
            if (this.D >= 0) {
                f63 f63Var = (f63) y47Var.E;
                ((b59) f63Var.K.E).a();
                y28.l(f63Var);
                f63Var.K.s1(null);
            } else {
                arrayList.add(y47Var);
            }
        }
        new b63(this, b);
        new c63(this);
        this.N = new d63(this);
        this.O = true;
        this.P = -1;
        new e63(this);
    }

    @Override // defpackage.mn4
    public final bnb a() {
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // defpackage.mn4
    public final yn2 c() {
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @Override // defpackage.jnb
    public final fnb d() {
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public final ic4 e() {
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.c59
    public final i95 f() {
        return (i95) this.K.F;
    }

    @Override // defpackage.b96
    public final w76 getLifecycle() {
        return this.J;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.Q) {
            return;
        }
        if (ic4.l(3)) {
            toString();
        }
        if (this.R) {
            return;
        }
        this.R = true;
        this.Q = true;
        if (this.P >= 0) {
            ic4 ic4VarE = e();
            int i = this.P;
            if (i < 0) {
                fi3.j(dl4.g(i, "Bad id: "));
                return;
            }
            synchronized (ic4VarE.c) {
            }
            this.P = -1;
            return;
        }
        ey0 ey0Var = new ey0(e());
        kc4 kc4Var = new kc4();
        kc4Var.a = 3;
        kc4Var.b = this;
        kc4Var.c = false;
        ey0Var.a.add(kc4Var);
        kc4Var.d = 0;
        kc4Var.e = 0;
        kc4Var.f = 0;
        kc4Var.g = 0;
        ey0Var.a(true);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.E);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
