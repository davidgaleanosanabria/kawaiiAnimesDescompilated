package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o3 implements vd4 {
    public final /* synthetic */ byte D;

    public /* synthetic */ o3(byte b) {
        this.D = b;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        List<vd4> listA1;
        boolean z = true;
        boolean z2 = false;
        switch (this.D) {
            case 0:
                t38 t38Var = (t38) obj;
                if (t38Var != null && t38Var.a == 2) {
                    z2 = true;
                }
                return Boolean.valueOf(!z2);
            case 1:
                return oab.a;
            case 2:
                return oab.a;
            case 3:
                return oab.a;
            case 4:
                ((i8) obj).getClass();
                return oab.a;
            case 5:
                return Float.valueOf(((Float) obj).floatValue() / 2.0f);
            case 6:
                return Boolean.TRUE;
            case 7:
                ((Integer) obj).getClass();
                return Float.valueOf(Float.NaN);
            case 8:
                return Boolean.TRUE;
            case 9:
                kl1 kl1Var = (kl1) obj;
                synchronized (nj.a) {
                    listA1 = e02.a1(nj.d);
                }
                for (vd4 vd4Var : listA1) {
                    kl1Var.getClass();
                    vd4Var.invoke(kl1Var);
                }
                return oab.a;
            case 10:
                l93 l93Var = (l93) obj;
                l93Var.getClass();
                String str = l93Var.c;
                if (str != null) {
                    if (l93Var.n(str, l93Var.m.concat("#Pause"), l93.q("Pause", "", l93Var.m)) != null) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 11:
                l93 l93Var2 = (l93) obj;
                l93Var2.getClass();
                String str2 = l93Var2.c;
                if (str2 != null) {
                    if (l93Var2.n(str2, l93Var2.m.concat("#Play"), l93.q("Play", "<Speed>1</Speed>", l93Var2.m)) != null) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 12:
                return Boolean.TRUE;
            case 13:
                return Boolean.valueOf(qh0.A((yd9) obj));
            case 14:
                return (ax7) obj;
            case 15:
                ps7 ps7Var = (ps7) obj;
                nf2 nf2Var = pl.b;
                ps7Var.getClass();
                return ((Context) sm2.H(ps7Var, nf2Var)).getResources().getConfiguration();
            case 16:
                ps7 ps7Var2 = (ps7) obj;
                nf2 nf2Var2 = pl.a;
                ps7Var2.getClass();
                sm2.H(ps7Var2, nf2Var2);
                return ((Context) sm2.H(ps7Var2, pl.b)).getResources();
            case 17:
                return Boolean.valueOf(qh0.A((yd9) obj));
            case 18:
                kn5[] kn5VarArr = de9.a;
                ee9 ee9Var = ce9.z;
                oab oabVar = oab.a;
                ((fe9) obj).e(ee9Var, oabVar);
                return oabVar;
            case 19:
                ((String) obj).getClass();
                return ConcurrentHashMap.newKeySet();
            case 20:
                ((Long) obj).getClass();
                return oab.a;
            case 21:
                ((Boolean) obj).getClass();
                return oab.a;
            case 22:
                ((Boolean) obj).getClass();
                return oab.a;
            case 23:
                ((Long) obj).getClass();
                return Boolean.FALSE;
            case 24:
                ((Boolean) obj).getClass();
                return oab.a;
            case 25:
                kn5[] kn5VarArr2 = de9.a;
                ee9 ee9Var2 = ce9.y;
                oab oabVar2 = oab.a;
                ((fe9) obj).e(ee9Var2, oabVar2);
                return oabVar2;
            case 26:
                ((Long) obj).getClass();
                return oab.a;
            case 27:
                return oab.a;
            case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                g10 g10Var = (g10) obj;
                g10Var.getClass();
                return Long.valueOf(g10Var.execute());
            default:
                ((Long) obj).getClass();
                return oab.a;
        }
    }
}
