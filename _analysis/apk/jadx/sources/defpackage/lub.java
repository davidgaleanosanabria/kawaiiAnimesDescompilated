package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class lub extends d3b {
    public final WindowInsetsController M;
    public final Window N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lub(Window window, qo6 qo6Var) {
        super((byte) 25);
        WindowInsetsController insetsController = window.getInsetsController();
        this.M = insetsController;
        this.N = window;
    }

    @Override // defpackage.d3b
    public void R(boolean z) {
        Window window = this.N;
        if (window != null) {
            if (!z) {
                f0(16);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.M;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // defpackage.d3b
    public void S(boolean z) {
        Window window = this.N;
        if (window != null) {
            if (!z) {
                f0(8192);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.M;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // defpackage.d3b
    public void V() {
        Window window = this.N;
        if (window == null) {
            this.M.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        f0(2048);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 4096);
    }

    @Override // defpackage.d3b
    public final void W() {
        this.M.show(519);
    }

    public final void f0(int i) {
        View decorView = this.N.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~i));
    }

    @Override // defpackage.d3b
    public final void z(int i) {
        this.M.hide(i & (-9));
    }
}
