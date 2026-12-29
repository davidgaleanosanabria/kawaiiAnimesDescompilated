package defpackage;

import android.os.ProfilingResult;
import android.util.Log;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xl2 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ProfilingResult profilingResult = (ProfilingResult) obj;
        if (profilingResult.getErrorCode() != 0) {
            profilingResult.getErrorCode();
            Log.isLoggable("FirebaseCrashlytics", 3);
        } else {
            String.format("Got trigger %d, path: %s", Integer.valueOf(profilingResult.getTriggerType()), profilingResult.getResultFilePath());
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
    }
}
