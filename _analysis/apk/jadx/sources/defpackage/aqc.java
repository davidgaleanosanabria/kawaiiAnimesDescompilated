package defpackage;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aqc implements r8a {
    public static final /* synthetic */ aqc D = new aqc();

    @Override // defpackage.r8a
    public final Object get() {
        Object obj = spc.i;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(xpc.a);
        return scheduledExecutorServiceNewSingleThreadScheduledExecutor instanceof ey6 ? (ey6) scheduledExecutorServiceNewSingleThreadScheduledExecutor : new ey6(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
    }
}
