package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qg implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ jh E;

    public /* synthetic */ qg(jh jhVar, byte b) {
        this.D = b;
        this.E = jhVar;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        jh jhVar = this.E;
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        switch (b) {
            case 0:
                jhVar.a(fFloatValue, fFloatValue2);
                break;
            default:
                jhVar.a(fFloatValue, fFloatValue2);
                break;
        }
        return oabVar;
    }
}
