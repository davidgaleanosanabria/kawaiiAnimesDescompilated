package androidx.work;

import defpackage.mj2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\t\u0010\nJ \u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Landroidx/work/ExecutionEventListener;", "", "Landroidx/work/WorkInfo;", "workInfo", "Loab;", "onStarted", "(Landroidx/work/WorkInfo;Lmj2;)Ljava/lang/Object;", "", "stopReason", "onStopped", "(ILandroidx/work/WorkInfo;Lmj2;)Ljava/lang/Object;", "Landroidx/work/ListenableWorker$Result;", "result", "onFinished", "(Landroidx/work/ListenableWorker$Result;Landroidx/work/WorkInfo;Lmj2;)Ljava/lang/Object;", "", "throwable", "onException", "(Ljava/lang/Throwable;Landroidx/work/WorkInfo;Lmj2;)Ljava/lang/Object;", "work-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ExecutionEventListener {
    Object onException(Throwable th, WorkInfo workInfo, mj2 mj2Var);

    Object onFinished(ListenableWorker.Result result, WorkInfo workInfo, mj2 mj2Var);

    Object onStarted(WorkInfo workInfo, mj2 mj2Var);

    Object onStopped(int i, WorkInfo workInfo, mj2 mj2Var);
}
