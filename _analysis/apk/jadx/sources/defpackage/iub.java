package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class iub {
    public static final iub b;
    public final fub a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = dub.x;
        } else if (i >= 30) {
            b = bub.w;
        } else {
            b = fub.b;
        }
    }

    public iub(iub iubVar) {
        if (iubVar == null) {
            this.a = new fub(this);
            return;
        }
        fub fubVar = iubVar.a;
        int i = Build.VERSION.SDK_INT;
        if (i >= 35 && (fubVar instanceof eub)) {
            this.a = new eub(this, (eub) fubVar);
        } else if (i >= 34 && (fubVar instanceof dub)) {
            this.a = new dub(this, (dub) fubVar);
        } else if (i >= 31 && (fubVar instanceof cub)) {
            this.a = new cub(this, (cub) fubVar);
        } else if (i >= 30 && (fubVar instanceof bub)) {
            this.a = new bub(this, (bub) fubVar);
        } else if (i >= 29 && (fubVar instanceof aub)) {
            this.a = new aub(this, (aub) fubVar);
        } else if (i >= 28 && (fubVar instanceof ytb)) {
            this.a = new ytb(this, (ytb) fubVar);
        } else if (fubVar instanceof xtb) {
            this.a = new xtb(this, (xtb) fubVar);
        } else if (fubVar instanceof wtb) {
            this.a = new wtb(this, (wtb) fubVar);
        } else {
            this.a = new fub(this);
        }
        fubVar.e(this);
    }

    public static p85 a(p85 p85Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, p85Var.a - i);
        int iMax2 = Math.max(0, p85Var.b - i2);
        int iMax3 = Math.max(0, p85Var.c - i3);
        int iMax4 = Math.max(0, p85Var.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? p85Var : p85.c(iMax, iMax2, iMax3, iMax4);
    }

    public static iub c(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        iub iubVar = new iub(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i = pmb.a;
            iub iubVarA = lmb.a(view);
            fub fubVar = iubVar.a;
            fubVar.y(iubVarA);
            View rootView = view.getRootView();
            fubVar.d(rootView);
            fubVar.p(rootView);
            fubVar.q();
            fubVar.A(view.getWindowSystemUiVisibility());
        }
        return iubVar;
    }

    public final WindowInsets b() {
        fub fubVar = this.a;
        if (fubVar instanceof wtb) {
            return ((wtb) fubVar).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iub) {
            return Objects.equals(this.a, ((iub) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        fub fubVar = this.a;
        if (fubVar == null) {
            return 0;
        }
        return fubVar.hashCode();
    }

    public iub(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new eub(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.a = new dub(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.a = new cub(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new bub(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new aub(this, windowInsets);
        } else if (i >= 28) {
            this.a = new ytb(this, windowInsets);
        } else {
            this.a = new xtb(this, windowInsets);
        }
    }
}
