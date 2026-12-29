package defpackage;

import java.util.List;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class jj2 extends lj2 {
    public final KSerializer a;

    public jj2(KSerializer kSerializer) {
        this.a = kSerializer;
    }

    @Override // defpackage.lj2
    public final KSerializer a(List list) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof jj2) && ((jj2) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
