package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class w9b implements Executor {
    public static final w9b D;
    public static final Handler E;
    public static final /* synthetic */ w9b[] F;

    static {
        w9b w9bVar = new w9b("INSTANCE", 0);
        D = w9bVar;
        F = new w9b[]{w9bVar};
        E = new Handler(Looper.getMainLooper());
    }

    public static w9b valueOf(String str) {
        return (w9b) Enum.valueOf(w9b.class, str);
    }

    public static w9b[] values() {
        return (w9b[]) F.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        E.post(runnable);
    }
}
