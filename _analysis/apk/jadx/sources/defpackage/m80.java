package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m80 extends oj2 {
    public /* synthetic */ Object D;
    public int E;
    public u54 F;
    public final /* synthetic */ g80 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m80(g80 g80Var, mj2 mj2Var) {
        super(mj2Var);
        this.G = g80Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.E |= Integer.MIN_VALUE;
        return this.G.emit(null, this);
    }
}
