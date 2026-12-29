package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vj8 {
    public final Class a;
    public final Class b;

    public vj8(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static vj8 a(Class cls) {
        return new vj8(uj8.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vj8.class != obj.getClass()) {
            return false;
        }
        vj8 vj8Var = (vj8) obj;
        if (this.b.equals(vj8Var.b)) {
            return this.a.equals(vj8Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == uj8.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
