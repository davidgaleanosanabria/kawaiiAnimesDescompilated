package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ox implements ge4 {
    public final /* synthetic */ byte D = 1;
    public final /* synthetic */ float E;
    public final /* synthetic */ Object F;

    public /* synthetic */ ox(float f, ge4 ge4Var) {
        this.E = f;
        this.F = ge4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return ay.ControlsBottomBar$lambda$0$0((cmb) this.F, this.E, (ae2) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return lsb.ModalWideNavigationRail_xKBSf_U$lambda$17$1$2(this.E, (ge4) this.F, (ae2) obj, iIntValue2);
        }
    }

    public /* synthetic */ ox(cmb cmbVar, float f) {
        this.F = cmbVar;
        this.E = f;
    }
}
