package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l64 extends oj2 {
    public /* synthetic */ Object D;
    public int E;
    public final /* synthetic */ i64 F;
    public u54 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l64(i64 i64Var, mj2 mj2Var) {
        super(mj2Var);
        this.F = i64Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.E |= Integer.MIN_VALUE;
        return this.F.collect(null, this);
    }
}
