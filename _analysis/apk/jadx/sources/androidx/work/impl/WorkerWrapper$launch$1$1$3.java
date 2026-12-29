package androidx.work.impl;

import androidx.work.ExecutionEventListener;
import androidx.work.WorkInfo;
import defpackage.df4;
import defpackage.je4;
import defpackage.mj2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class WorkerWrapper$launch$1$1$3 extends df4 implements je4 {
    public static final WorkerWrapper$launch$1$1$3 INSTANCE = new WorkerWrapper$launch$1$1$3();

    public WorkerWrapper$launch$1$1$3() {
        super(4, ExecutionEventListener.class, "onStopped", "onStopped(ILandroidx/work/WorkInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // defpackage.je4
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return invoke((ExecutionEventListener) obj, ((Number) obj2).intValue(), (WorkInfo) obj3, (mj2) obj4);
    }

    public final Object invoke(ExecutionEventListener executionEventListener, int i, WorkInfo workInfo, mj2 mj2Var) {
        return executionEventListener.onStopped(i, workInfo, mj2Var);
    }
}
