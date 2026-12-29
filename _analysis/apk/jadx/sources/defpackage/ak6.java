package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ak6 implements iu6 {
    public iu6[] a;

    @Override // defpackage.iu6
    public final hl8 a(Class cls) {
        for (iu6 iu6Var : this.a) {
            if (iu6Var.b(cls)) {
                return iu6Var.a(cls);
            }
        }
        rj6.u("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.iu6
    public final boolean b(Class cls) {
        for (iu6 iu6Var : this.a) {
            if (iu6Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
