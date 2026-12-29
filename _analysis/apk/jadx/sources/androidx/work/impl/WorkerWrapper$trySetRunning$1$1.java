package androidx.work.impl;

import androidx.work.ExecutionEventListener;
import androidx.work.WorkInfo;
import defpackage.df4;
import defpackage.ie4;
import defpackage.mj2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final /* synthetic */ class WorkerWrapper$trySetRunning$1$1 extends df4 implements ie4 {
    public static final WorkerWrapper$trySetRunning$1$1 INSTANCE = new WorkerWrapper$trySetRunning$1$1();

    public WorkerWrapper$trySetRunning$1$1() {
        super(3, ExecutionEventListener.class, "onStarted", "onStarted(Landroidx/work/WorkInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // defpackage.ie4
    public final Object invoke(ExecutionEventListener executionEventListener, WorkInfo workInfo, mj2 mj2Var) {
        return executionEventListener.onStarted(workInfo, mj2Var);
    }
}
