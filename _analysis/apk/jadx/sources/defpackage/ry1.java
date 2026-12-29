package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ry1 extends oj2 {
    public /* synthetic */ Object D;
    public final /* synthetic */ sy1 E;
    public int F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry1(sy1 sy1Var, mj2 mj2Var) {
        super(mj2Var);
        this.E = sy1Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.f(this);
    }
}
