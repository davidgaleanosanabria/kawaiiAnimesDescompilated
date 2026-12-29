package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sq8 implements vd4 {
    public final boolean D;

    public sq8(boolean z) {
        this.D = z;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        rn5 rn5Var = (rn5) obj;
        rn5Var.getClass();
        return (this.D ? "(raw) " : "") + rn5Var;
    }
}
