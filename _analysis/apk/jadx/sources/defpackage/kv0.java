package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kv0 extends sv3 {
    public final byte[] a;
    public final ArrayList b;

    public kv0(byte[] bArr, ArrayList arrayList) {
        this.a = bArr;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sv3)) {
            return false;
        }
        sv3 sv3Var = (sv3) obj;
        boolean z = sv3Var instanceof kv0;
        if (!Arrays.equals(this.a, ((kv0) sv3Var).a)) {
            return false;
        }
        ArrayList arrayList = this.b;
        kv0 kv0Var = (kv0) sv3Var;
        if (arrayList == null) {
            return kv0Var.b == null;
        }
        return arrayList.equals(kv0Var.b);
    }

    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.a) ^ 1000003) * 1000003;
        ArrayList arrayList = this.b;
        return iHashCode ^ (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.a) + ", encryptedBlob=" + this.b + "}";
    }
}
