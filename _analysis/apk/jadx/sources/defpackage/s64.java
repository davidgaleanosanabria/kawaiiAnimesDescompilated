package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s64 extends oj2 {
    public /* synthetic */ Object D;
    public int E;
    public final /* synthetic */ m40 F;
    public Object G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s64(m40 m40Var, mj2 mj2Var) {
        super(mj2Var);
        this.F = m40Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.D = obj;
        this.E |= Integer.MIN_VALUE;
        return this.F.collect(null, this);
    }
}
