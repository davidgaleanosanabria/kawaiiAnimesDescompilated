package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class yz9 implements jl2, mj2 {
    public static final yz9 D = new yz9();

    @Override // defpackage.jl2
    public final jl2 getCallerFrame() {
        return null;
    }

    @Override // defpackage.mj2
    public final xk2 getContext() {
        return fm3.D;
    }

    @Override // defpackage.mj2
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("Failed to capture stack frame. This is usually happens when a coroutine is running so the frame stack is changing quickly and the coroutine debug agent is unable to capture it concurrently. You may retry running your test to see this particular trace.");
    }
}
