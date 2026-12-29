package androidx.work.impl;

import androidx.work.ScheduleEventListener;
import androidx.work.WorkInfo;
import defpackage.df4;
import defpackage.je4;
import defpackage.mj2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class WorkerUpdater$updateWorkImpl$2$1 extends df4 implements je4 {
    public static final WorkerUpdater$updateWorkImpl$2$1 INSTANCE = new WorkerUpdater$updateWorkImpl$2$1();

    public WorkerUpdater$updateWorkImpl$2$1() {
        super(4, ScheduleEventListener.class, "onUpdated", "onUpdated(Landroidx/work/WorkInfo;Landroidx/work/WorkInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // defpackage.je4
    public final Object invoke(ScheduleEventListener scheduleEventListener, WorkInfo workInfo, WorkInfo workInfo2, mj2 mj2Var) {
        return scheduleEventListener.onUpdated(workInfo, workInfo2, mj2Var);
    }
}
