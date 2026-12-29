package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xf4 implements y55 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xf4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.y55
    public final void a(g13 g13Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yf4) obj).A++;
                break;
            default:
                ((hw9) obj).l++;
                break;
        }
    }

    @Override // defpackage.y55
    public final void b(g13 g13Var, Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((yf4) obj2).A--;
                break;
            default:
                ((hw9) obj2).l--;
                break;
        }
    }
}
