package androidx.work.impl.utils;

import androidx.work.Logger;
import androidx.work.WorkerExceptionInfo;
import defpackage.fh2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lfh2;", "Landroidx/work/WorkerExceptionInfo;", "info", "", "tag", "Loab;", "safeAccept", "(Lfh2;Landroidx/work/WorkerExceptionInfo;Ljava/lang/String;)V", "work-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WorkerExceptionUtilsKt {
    public static final void safeAccept(fh2 fh2Var, WorkerExceptionInfo workerExceptionInfo, String str) {
        fh2Var.getClass();
        workerExceptionInfo.getClass();
        str.getClass();
        try {
            fh2Var.accept(workerExceptionInfo);
        } catch (Throwable th) {
            Logger.get().error(str, "Exception handler threw an exception", th);
        }
    }
}
