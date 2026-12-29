package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class id7 extends yz2 {
    public final /* synthetic */ byte F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ id7(iq9 iq9Var, byte b) {
        super(iq9Var);
        this.F = b;
    }

    @Override // defpackage.xz2, defpackage.bw5
    public final boolean Z() {
        switch (this.F) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override // defpackage.xz2
    public final xz2 o0(iq9 iq9Var) {
        switch (this.F) {
            case 0:
                return new id7(iq9Var, (byte) 0);
            default:
                return new id7(iq9Var, (byte) 1);
        }
    }
}
