package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class o0a extends zb4 {
    public final /* synthetic */ ta9 b;
    public final /* synthetic */ mo4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0a(mo4 mo4Var, ta9 ta9Var, ta9 ta9Var2) {
        super(ta9Var);
        this.c = mo4Var;
        this.b = ta9Var2;
    }

    @Override // defpackage.zb4, defpackage.ta9
    public final sa9 f(long j) {
        sa9 sa9VarF = this.b.f(j);
        va9 va9Var = sa9VarF.a;
        long j2 = va9Var.a;
        long j3 = va9Var.b;
        long j4 = this.c.E;
        va9 va9Var2 = new va9(j2, j3 + j4);
        va9 va9Var3 = sa9VarF.b;
        return new sa9(va9Var2, new va9(va9Var3.a, va9Var3.b + j4));
    }
}
