package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class d84 extends oj2 {
    public /* synthetic */ Object D;
    public int E;
    public u54 F;
    public final /* synthetic */ e84 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d84(e84 e84Var, mj2 mj2Var) {
        super(mj2Var);
        this.G = e84Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.E |= Integer.MIN_VALUE;
        return this.G.emit(null, this);
    }
}
