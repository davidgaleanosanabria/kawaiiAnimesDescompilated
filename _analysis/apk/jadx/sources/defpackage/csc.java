package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class csc extends isc {
    public volatile double H;

    @Override // defpackage.isc
    public final /* synthetic */ Object b(String str) {
        return Double.valueOf(Double.parseDouble(str));
    }

    @Override // defpackage.isc
    public final /* synthetic */ Object c(Object obj) {
        return (Double) obj;
    }

    @Override // defpackage.isc
    public final /* synthetic */ Object d() {
        return Double.valueOf(this.H);
    }

    @Override // defpackage.isc
    public final /* synthetic */ void e(Object obj) {
        this.H = ((Double) obj).doubleValue();
    }
}
