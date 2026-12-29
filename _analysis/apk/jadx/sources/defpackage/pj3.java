package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pj3 extends ci8 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj3(sd4 sd4Var, byte b) {
        super(sd4Var);
        this.b = b;
    }

    @Override // defpackage.ci8
    public final fi8 c(Object obj) {
        switch (this.b) {
            case 0:
                return new fi8(this, obj, obj == null, zf7.I, null, null, true);
            default:
                return new fi8(this, obj, obj == null, null, null, null, false);
        }
    }
}
