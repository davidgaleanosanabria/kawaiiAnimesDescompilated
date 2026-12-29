package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zj6 implements hu6 {
    public hu6[] a;

    @Override // defpackage.hu6
    public final il8 a(Class cls) {
        for (hu6 hu6Var : this.a) {
            if (hu6Var.b(cls)) {
                return hu6Var.a(cls);
            }
        }
        rj6.u("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.hu6
    public final boolean b(Class cls) {
        for (hu6 hu6Var : this.a) {
            if (hu6Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
