package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sw5 extends oj2 {
    public /* synthetic */ Object D;
    public int E;
    public final /* synthetic */ tw5 F;
    public Object G;
    public int H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw5(tw5 tw5Var, mj2 mj2Var) {
        super(mj2Var);
        this.F = tw5Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.E |= Integer.MIN_VALUE;
        return this.F.emit(null, this);
    }
}
