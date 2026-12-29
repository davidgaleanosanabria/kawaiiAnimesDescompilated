package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fc4 implements fh2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fc4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.fh2
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ic4) obj2).b(false);
                break;
            case 1:
                ic4 ic4Var = (ic4) obj2;
                if (((Integer) obj).intValue() == 80) {
                    ic4Var.d(false);
                }
                break;
            case 2:
                boolean z = ((s07) obj).a;
                ((ic4) obj2).e(false);
                break;
            case 3:
                boolean z2 = ((kt7) obj).a;
                ((ic4) obj2).h(false);
                break;
            default:
                ((ba8) ((ca8) obj2)).u((yub) obj);
                break;
        }
    }
}
