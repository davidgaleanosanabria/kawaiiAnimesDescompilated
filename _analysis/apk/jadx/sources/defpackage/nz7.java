package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nz7 extends oj2 {
    public /* synthetic */ Object D;
    public int E;
    public final /* synthetic */ oz7 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz7(oz7 oz7Var, mj2 mj2Var) {
        super(mj2Var);
        this.F = oz7Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.E |= Integer.MIN_VALUE;
        return this.F.emit(null, this);
    }
}
