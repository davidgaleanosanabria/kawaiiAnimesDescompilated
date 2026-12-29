package androidx.work;

import defpackage.gb6;
import defpackage.gc6;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000eR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/work/OperationImpl;", "Landroidx/work/Operation;", "Lgc6;", "Landroidx/work/Operation$State;", "state", "Lgb6;", "Landroidx/work/Operation$State$SUCCESS;", "future", "<init>", "(Lgc6;Lgb6;)V", "getState", "()Lgc6;", "getResult", "()Lgb6;", "Lgc6;", "Lgb6;", "work-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class OperationImpl implements Operation {
    private final gb6 future;
    private final gc6 state;

    public OperationImpl(gc6 gc6Var, gb6 gb6Var) {
        gc6Var.getClass();
        gb6Var.getClass();
        this.state = gc6Var;
        this.future = gb6Var;
    }

    @Override // androidx.work.Operation
    /* JADX INFO: renamed from: getResult, reason: from getter */
    public gb6 getFuture() {
        return this.future;
    }

    @Override // androidx.work.Operation
    public gc6 getState() {
        return this.state;
    }
}
