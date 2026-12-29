package androidx.work.impl.utils.taskexecutor;

import defpackage.hl2;
import defpackage.s98;
import defpackage.zk2;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface TaskExecutor {
    default void executeOnTaskThread(Runnable runnable) {
        getSerialTaskExecutor().execute(runnable);
    }

    hl2 getCoroutineScope();

    default zk2 getEventListenerDispatcher() {
        return getTaskCoroutineDispatcher();
    }

    Executor getMainThreadExecutor();

    SerialExecutor getSerialTaskExecutor();

    default zk2 getTaskCoroutineDispatcher() {
        return s98.l(getSerialTaskExecutor());
    }
}
