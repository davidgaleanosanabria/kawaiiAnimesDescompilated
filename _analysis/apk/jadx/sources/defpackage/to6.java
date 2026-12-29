package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class to6 {
    public final long a;

    static {
        new to6(new ty());
        String str = iib.a;
    }

    public to6(ty tyVar) {
        tyVar.getClass();
        String str = iib.a;
        this.a = tyVar.a;
    }

    public final ty a() {
        ty tyVar = new ty();
        tyVar.a = this.a;
        return tyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof to6) && this.a == ((to6) obj).a;
    }

    public final int hashCode() {
        long j = this.a;
        return ((int) (j ^ (j >>> 32))) * 923521;
    }
}
