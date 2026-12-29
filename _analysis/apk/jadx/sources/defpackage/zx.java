package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zx implements t83 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x0a b;

    public /* synthetic */ zx(x0a x0aVar, byte b) {
        this.a = b;
        this.b = x0aVar;
    }

    @Override // defpackage.t83
    public final void a() {
        byte b = this.a;
        x0a x0aVar = this.b;
        switch (b) {
            case 0:
                ((vd4) x0aVar.getValue()).invoke(Boolean.FALSE);
                break;
            case 1:
                ((vd4) x0aVar.getValue()).invoke(null);
                break;
            default:
                ((sd4) x0aVar.getValue()).invoke();
                break;
        }
    }
}
