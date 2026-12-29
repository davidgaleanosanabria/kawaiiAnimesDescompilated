package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class kq7 extends jaa implements vd4 {
    public final /* synthetic */ byte D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kq7(int i, mj2 mj2Var, byte b) {
        super(i, mj2Var);
        this.D = b;
    }

    @Override // defpackage.wz0
    public final mj2 create(mj2 mj2Var) {
        switch (this.D) {
            case 0:
                return new kq7(1, mj2Var, (byte) 0);
            default:
                return new kq7(1, mj2Var, (byte) 1);
        }
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        mj2 mj2Var = (mj2) obj;
        switch (b) {
            case 0:
                ((kq7) create(mj2Var)).invokeSuspend(oabVar);
                break;
            default:
                ((kq7) create(mj2Var)).invokeSuspend(oabVar);
                break;
        }
        return oabVar;
    }

    @Override // defpackage.wz0
    public final Object invokeSuspend(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        switch (b) {
            case 0:
                jy0.F(obj);
                break;
            default:
                jy0.F(obj);
                break;
        }
        return oabVar;
    }
}
