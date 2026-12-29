package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gy implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ k48 E;

    public /* synthetic */ gy(k48 k48Var, byte b) {
        this.D = b;
        this.E = k48Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        k48 k48Var = this.E;
        switch (b) {
            case 0:
                my5 my5VarJ = ((my5) obj).J();
                my5VarJ.getClass();
                k48Var.q(my5VarJ);
                break;
            case 1:
                k48Var.m175setPopupContentSizefhxjrPA((ma5) obj);
                k48Var.r();
                break;
            case 2:
                k48Var.h0 = (ei7) obj;
                break;
            default:
                sd4 sd4Var = (sd4) obj;
                Handler handler = k48Var.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = k48Var.getHandler();
                    if (handler2 != null) {
                        handler2.post(new o8(sd4Var, (byte) 4));
                    }
                } else {
                    sd4Var.invoke();
                }
                break;
        }
        return oabVar;
    }
}
