package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class xrc {
    public final orc a;
    public final zuc b;

    public xrc(orc orcVar, zuc zucVar) {
        this.a = orcVar;
        this.b = zucVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xrc) {
            xrc xrcVar = (xrc) obj;
            orc orcVar = xrcVar.a;
            orc orcVar2 = this.a;
            if (orcVar2 != null ? orcVar2 == orcVar : orcVar == null) {
                return this.b == xrcVar.b;
            }
        }
        return false;
    }

    public final int hashCode() {
        orc orcVar = this.a;
        return (((orcVar == null ? 0 : orcVar.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String string = this.b.toString();
        StringBuilder sb = new StringBuilder(strValueOf.length() + 52 + string.length() + 1);
        rz1.z(sb, "SnapshotBlobAndResult{snapshotBlob=", strValueOf, ", snapshotResult=", string);
        sb.append(s1.END_OBJ);
        return sb.toString();
    }
}
