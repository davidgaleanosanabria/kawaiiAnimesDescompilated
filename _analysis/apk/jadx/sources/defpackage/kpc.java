package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kpc {
    public final Context a;
    public final r8a b;

    public kpc(Context context, r8a r8aVar) {
        this.a = context;
        this.b = r8aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kpc)) {
            return false;
        }
        kpc kpcVar = (kpc) obj;
        if (!this.a.equals(kpcVar.a)) {
            return false;
        }
        r8a r8aVar = kpcVar.b;
        r8a r8aVar2 = this.b;
        if (r8aVar2 == null) {
            return r8aVar == null;
        }
        return r8aVar2.equals(r8aVar);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        r8a r8aVar = this.b;
        return (iHashCode * 1000003) ^ (r8aVar == null ? 0 : r8aVar.hashCode());
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.b);
        StringBuilder sb = new StringBuilder(length + 45 + strValueOf.length() + 1);
        rz1.z(sb, "FlagsContext{context=", string, ", hermeticFileOverrides=", strValueOf);
        sb.append(s1.END_OBJ);
        return sb.toString();
    }
}
