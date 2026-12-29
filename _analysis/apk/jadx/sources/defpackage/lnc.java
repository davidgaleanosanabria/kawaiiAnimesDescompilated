package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lnc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(vw8 vw8Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tp6 tp6Var = (tp6) obj;
                Status statusE = ((mbc) vw8Var).e();
                int i = statusE.D;
                if (i != 0) {
                    tp6Var.a.c("Error fetching queue items, statusCode=" + i + ", statusMessage=" + statusE.E, new Object[0]);
                }
                tp6Var.n = null;
                tp6Var.b();
                break;
            case 1:
                tp6 tp6Var2 = (tp6) obj;
                Status statusE2 = ((mbc) vw8Var).e();
                int i2 = statusE2.D;
                if (i2 != 0) {
                    tp6Var2.a.c("Error fetching queue item ids, statusCode=" + i2 + ", statusMessage=" + statusE2.E, new Object[0]);
                }
                tp6Var2.o = null;
                tp6Var2.b();
                break;
            default:
                mbc mbcVar = (mbc) vw8Var;
                mbcVar.getClass();
                ((tu1) obj).invoke(Integer.valueOf(mbcVar.e().D));
                break;
        }
    }
}
