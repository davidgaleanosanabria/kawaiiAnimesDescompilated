package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sb6 {
    public final Object a;
    public xyc b = new xyc();
    public boolean c;
    public boolean d;

    public sb6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sb6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((sb6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
