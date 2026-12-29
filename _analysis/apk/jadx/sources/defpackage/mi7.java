package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mi7 implements rqb {
    public final /* synthetic */ byte a = 0;
    public final String b;
    public final Object[] c;

    public mi7(wg7 wg7Var) {
        wg7Var.getClass();
        this.b = wg7Var.name();
        this.c = new Object[0];
    }

    @Override // defpackage.rqb
    public final String a() {
        switch (this.a) {
            case 0:
                return "ADVIEWER";
            default:
                return "OFFERWALL";
        }
    }

    @Override // defpackage.rqb
    public final String getName() {
        byte b = this.a;
        return this.b;
    }

    @Override // defpackage.rqb
    public final Object[] getParameters() {
        byte b = this.a;
        return this.c;
    }

    public mi7(String str, String str2) {
        this.b = str;
        this.c = new Object[]{str2};
    }
}
