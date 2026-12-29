package defpackage;

import android.os.OutcomeReceiver;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ji implements OutcomeReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r29 b;

    public /* synthetic */ ji(r29 r29Var, byte b) {
        this.a = b;
        this.b = r29Var;
    }

    public final void onError(Throwable th) {
        byte b = this.a;
        r29 r29Var = this.b;
        switch (b) {
            case 0:
                ((Exception) th).getClass();
                r29Var.resumeWith(Boolean.FALSE);
                break;
            case 1:
                ((Exception) th).getClass();
                r29Var.resumeWith(Boolean.FALSE);
                break;
            default:
                ((Exception) th).getClass();
                r29Var.resumeWith(Boolean.FALSE);
                break;
        }
    }

    public final void onResult(Object obj) {
        byte b = this.a;
        r29 r29Var = this.b;
        switch (b) {
            case 0:
                r29Var.resumeWith(Boolean.valueOf(((Number) obj).intValue() == 1));
                break;
            case 1:
                obj.getClass();
                r29Var.resumeWith(Boolean.TRUE);
                break;
            default:
                obj.getClass();
                r29Var.resumeWith(Boolean.TRUE);
                break;
        }
    }
}
