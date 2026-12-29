package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hba extends iba {
    public final kba a;

    public hba(kba kbaVar) {
        this.a = kbaVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof hba) && this.a == ((hba) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Syncing(step=" + this.a + ")";
    }
}
