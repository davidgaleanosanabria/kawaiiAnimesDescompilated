package androidx.work;

import defpackage.mj2;
import defpackage.oab;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u000b\u0010\u0006J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\f\u0010\u0006J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\r\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Landroidx/work/ScheduleEventListener;", "", "Landroidx/work/WorkInfo;", "workInfo", "Loab;", "onEnqueued", "(Landroidx/work/WorkInfo;Lmj2;)Ljava/lang/Object;", "oldWorkInfo", "updatedWorkInfo", "onUpdated", "(Landroidx/work/WorkInfo;Landroidx/work/WorkInfo;Lmj2;)Ljava/lang/Object;", "onUnblocked", "onCancelled", "onPrerequisiteFailed", "work-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ScheduleEventListener {
    static /* synthetic */ Object onCancelled$suspendImpl(ScheduleEventListener scheduleEventListener, WorkInfo workInfo, mj2 mj2Var) {
        return oab.a;
    }

    static /* synthetic */ Object onEnqueued$suspendImpl(ScheduleEventListener scheduleEventListener, WorkInfo workInfo, mj2 mj2Var) {
        return oab.a;
    }

    static /* synthetic */ Object onPrerequisiteFailed$suspendImpl(ScheduleEventListener scheduleEventListener, WorkInfo workInfo, mj2 mj2Var) {
        return oab.a;
    }

    static /* synthetic */ Object onUnblocked$suspendImpl(ScheduleEventListener scheduleEventListener, WorkInfo workInfo, mj2 mj2Var) {
        return oab.a;
    }

    static /* synthetic */ Object onUpdated$suspendImpl(ScheduleEventListener scheduleEventListener, WorkInfo workInfo, WorkInfo workInfo2, mj2 mj2Var) {
        return oab.a;
    }

    default Object onCancelled(WorkInfo workInfo, mj2 mj2Var) {
        return onCancelled$suspendImpl(this, workInfo, mj2Var);
    }

    default Object onEnqueued(WorkInfo workInfo, mj2 mj2Var) {
        return onEnqueued$suspendImpl(this, workInfo, mj2Var);
    }

    default Object onPrerequisiteFailed(WorkInfo workInfo, mj2 mj2Var) {
        return onPrerequisiteFailed$suspendImpl(this, workInfo, mj2Var);
    }

    default Object onUnblocked(WorkInfo workInfo, mj2 mj2Var) {
        return onUnblocked$suspendImpl(this, workInfo, mj2Var);
    }

    default Object onUpdated(WorkInfo workInfo, WorkInfo workInfo2, mj2 mj2Var) {
        return onUpdated$suspendImpl(this, workInfo, workInfo2, mj2Var);
    }
}
