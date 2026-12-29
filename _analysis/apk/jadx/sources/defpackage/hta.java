package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hta extends BroadcastReceiver {
    public ita a;

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        ita itaVar = this.a;
        if (itaVar == null) {
            return;
        }
        if (itaVar.c()) {
            Log.isLoggable("FirebaseMessaging", 3);
            ita itaVar2 = this.a;
            ((gta) itaVar2.I).e.schedule(itaVar2, 0L, TimeUnit.SECONDS);
            context.unregisterReceiver(this);
            this.a = null;
        }
    }
}
