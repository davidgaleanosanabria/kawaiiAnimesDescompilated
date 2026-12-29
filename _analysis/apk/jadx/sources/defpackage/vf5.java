package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class vf5 extends n85 {
    public static final vf5 d = new vf5("protected_and_package", true);

    @Override // defpackage.n85
    public final Integer b(n85 n85Var) {
        n85Var.getClass();
        if (this == n85Var) {
            return 0;
        }
        if (n85Var == znb.d) {
            return null;
        }
        ek6 ek6Var = hob.a;
        return (n85Var == cob.d || n85Var == dob.d) ? 1 : -1;
    }

    @Override // defpackage.n85
    public final String d() {
        return "protected/*protected and package*/";
    }

    @Override // defpackage.n85
    public final n85 f() {
        return eob.d;
    }
}
