package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a74 extends oj2 {
    public /* synthetic */ Object D;
    public int E;
    public final /* synthetic */ b74 F;
    public Object G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a74(b74 b74Var, mj2 mj2Var) {
        super(mj2Var);
        this.F = b74Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.E |= Integer.MIN_VALUE;
        return this.F.emit(null, this);
    }
}
