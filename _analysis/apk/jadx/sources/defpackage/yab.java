package defpackage;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class yab {
    public final dj9 a;
    public mf6 b;
    public final mf6 c;

    public yab(dj9 dj9Var, t32 t32Var) {
        dj9Var.getClass();
        t32Var.getClass();
        this.a = dj9Var;
        this.b = mf6.F;
        try {
            if (new File("/data/local/tmp/UnityAdsForceDebugMode").exists()) {
                this.c = mf6.H;
                a(3);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean a(int i) {
        int i2;
        int iOrdinal = b().ordinal();
        if (iOrdinal == 0) {
            i2 = Integer.MAX_VALUE;
        } else if (iOrdinal != 1) {
            i2 = 4;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    i2 = 3;
                } else {
                    if (iOrdinal != 4) {
                        z02.a();
                        return false;
                    }
                    i2 = 2;
                }
            }
        } else {
            i2 = 6;
        }
        return i >= i2;
    }

    public final mf6 b() {
        u00 u00Var = (u00) this.a;
        if (((Boolean) u00Var.g.getValue()).booleanValue() && u00Var.d().E().z()) {
            return mf6.H;
        }
        mf6 mf6Var = this.c;
        return mf6Var == null ? this.b : mf6Var;
    }
}
