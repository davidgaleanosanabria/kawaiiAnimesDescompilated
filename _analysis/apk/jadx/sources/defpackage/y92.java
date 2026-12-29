package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y92 {
    public static final o82 a = new o82(-1571120048, false, new x92());
    public static final o82 b = new o82(-1455401925, false, new q92(7));

    /* JADX INFO: Access modifiers changed from: private */
    public static final oab lambda__1455401925$lambda$0(bj2 bj2Var, ae2 ae2Var, int i) {
        if ((i & 6) == 0) {
            i |= ((yf4) ae2Var).h(bj2Var) ? 4 : 2;
        }
        yf4 yf4Var = (yf4) ae2Var;
        if (yf4Var.c0(i & 1, (i & 19) != 18)) {
            b71.Box(rk3.g(mr9.g(mr9.e(ck1.Q(ww6.D, 0.0f, dj2.g, 1), 1.0f), dj2.f), bj2Var.c, sb7.c), yf4Var, 0);
        } else {
            yf4Var.f0();
        }
        return oab.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oab lambda__1571120048$lambda$0(zw6 zw6Var, String str, boolean z, bj2 bj2Var, ie4 ie4Var, sd4 sd4Var, ae2 ae2Var, int i) {
        int i2;
        sd4 sd4Var2;
        if ((i & 6) == 0) {
            i2 = (((yf4) ae2Var).h(zw6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ((yf4) ae2Var).h(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ((yf4) ae2Var).i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ((yf4) ae2Var).h(bj2Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ((yf4) ae2Var).j(ie4Var) ? c91.BATCH_SIZE : 8192;
        }
        if ((i & 196608) == 0) {
            sd4Var2 = sd4Var;
            i2 |= ((yf4) ae2Var).j(sd4Var2) ? 131072 : 65536;
        } else {
            sd4Var2 = sd4Var;
        }
        yf4 yf4Var = (yf4) ae2Var;
        if (yf4Var.c0(i2 & 1, (599187 & i2) != 599186)) {
            fj2.ContextMenuItem(str, z, bj2Var, zw6Var, ie4Var, sd4Var2, yf4Var, ((i2 >> 3) & 1022) | ((i2 << 9) & 7168) | (57344 & i2) | (i2 & 458752), 0);
        } else {
            yf4Var.f0();
        }
        return oab.a;
    }
}
