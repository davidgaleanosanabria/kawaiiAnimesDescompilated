package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qz7 extends oj2 {
    public /* synthetic */ Object D;
    public int E;
    public final /* synthetic */ pz7 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz7(pz7 pz7Var, mj2 mj2Var) {
        super(mj2Var);
        this.F = pz7Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.E |= Integer.MIN_VALUE;
        return this.F.collect(null, this);
    }
}
