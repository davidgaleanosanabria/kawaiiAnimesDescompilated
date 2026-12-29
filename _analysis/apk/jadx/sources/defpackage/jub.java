package defpackage;

import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class jub extends d3b {
    public final Window M;
    public final qo6 N;

    public jub(Window window, qo6 qo6Var) {
        super((byte) 25);
        this.M = window;
        this.N = qo6Var;
    }

    @Override // defpackage.d3b
    public final void S(boolean z) {
        if (!z) {
            g0(8192);
            return;
        }
        Window window = this.M;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        f0(8192);
    }

    @Override // defpackage.d3b
    public final void V() {
        this.M.getDecorView().setTag(356039078, 2);
        g0(2048);
        f0(4096);
    }

    @Override // defpackage.d3b
    public final void W() {
        for (int i = 1; i <= 512; i <<= 1) {
            if ((519 & i) != 0) {
                if (i == 1) {
                    g0(4);
                    this.M.clearFlags(1024);
                } else if (i == 2) {
                    g0(2);
                } else if (i == 8) {
                    ((vu7) this.N.E).A();
                }
            }
        }
    }

    public final void f0(int i) {
        View decorView = this.M.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | i);
    }

    public final void g0(int i) {
        View decorView = this.M.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (~i));
    }

    @Override // defpackage.d3b
    public final void z(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    f0(4);
                } else if (i2 == 2) {
                    f0(2);
                } else if (i2 == 8) {
                    ((vu7) this.N.E).s();
                }
            }
        }
    }
}
