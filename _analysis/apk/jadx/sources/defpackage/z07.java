package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class z07 extends oj2 {
    public Throwable D;
    public /* synthetic */ Object E;
    public final /* synthetic */ a17 F;
    public int G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z07(a17 a17Var, mj2 mj2Var) {
        super(mj2Var);
        this.F = a17Var;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        this.E = obj;
        this.G |= Integer.MIN_VALUE;
        return this.F.a(this);
    }
}
