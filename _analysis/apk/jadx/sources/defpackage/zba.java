package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zba {
    public static final zba a = new zba();

    public final eca a(Looper looper, Handler.Callback callback) {
        return new eca(new Handler(looper, callback));
    }
}
