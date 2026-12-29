package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class no9 extends so9 {
    public final to9 a;

    public no9(to9 to9Var) {
        this.a = to9Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof no9) && this.a == ((no9) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 961;
    }

    public final String toString() {
        return "Completed(status=" + this.a + ", reason=null, reasonDebug=null)";
    }
}
