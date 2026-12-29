package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p80 extends oj2 {
    public /* synthetic */ Object D;
    public int E;
    public final /* synthetic */ h80 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p80(h80 h80Var, mj2 mj2Var) {
        super(mj2Var);
        this.F = h80Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.E |= Integer.MIN_VALUE;
        return this.F.collect(null, this);
    }
}
