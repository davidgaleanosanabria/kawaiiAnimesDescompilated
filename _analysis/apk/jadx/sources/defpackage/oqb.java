package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class oqb {
    public final String a;
    public final sr3 b;

    public oqb(String str, sr3 sr3Var) {
        this.a = str;
        this.b = sr3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oqb)) {
            return false;
        }
        oqb oqbVar = (oqb) obj;
        return this.a.equals(oqbVar.a) && this.b == oqbVar.b;
    }

    public final int hashCode() {
        return (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "WebViewClientError(url=" + this.a + ", reason=" + this.b + ", statusCode=null)";
    }
}
