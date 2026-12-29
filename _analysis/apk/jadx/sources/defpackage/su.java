package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class su {
    public final ru a;
    public final t42 b;

    public su(ru ruVar, t42 t42Var) {
        ruVar.getClass();
        t42Var.getClass();
        this.a = ruVar;
        this.b = t42Var;
    }

    public final String a() {
        Object obj = this.a.a.get("mediation.name.value");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String b() {
        Object obj = this.a.a.get("mediation.version.value");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
