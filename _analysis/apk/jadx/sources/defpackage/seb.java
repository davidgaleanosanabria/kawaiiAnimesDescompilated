package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class seb extends l15 {
    public final String b;
    public final String c;

    public seb(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || seb.class != obj.getClass()) {
            return false;
        }
        seb sebVar = (seb) obj;
        return this.a.equals(sebVar.a) && Objects.equals(this.b, sebVar.b) && this.c.equals(sebVar.c);
    }

    public final int hashCode() {
        int iE = ll7.e(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((iE + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.l15
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
