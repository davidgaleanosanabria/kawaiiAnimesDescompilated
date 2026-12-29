package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ec0 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ata E;

    public /* synthetic */ ec0(ata ataVar, byte b) {
        this.D = b;
        this.E = ataVar;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        ata ataVar = this.E;
        float fFloatValue = ((Float) obj).floatValue();
        switch (b) {
            case 0:
                bta state = ataVar.getState();
                state.c(state.d.g() + fFloatValue);
                break;
            default:
                bta state2 = ataVar.getState();
                state2.c(state2.d.g() + fFloatValue);
                break;
        }
        return oabVar;
    }
}
