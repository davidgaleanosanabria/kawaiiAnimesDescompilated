package defpackage;

import android.os.Message;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class m01 extends kr8 {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                new StringBuilder(String.valueOf(i).length() + 34);
                return;
            } else {
                ((BasePendingResult) message.obj).c(Status.I);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        try {
            ((lnc) pair.first).a((vw8) pair.second);
        } catch (RuntimeException e) {
            int i2 = BasePendingResult.k;
            throw e;
        }
    }
}
