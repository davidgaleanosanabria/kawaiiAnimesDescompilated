package defpackage;

import java.util.List;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class kj2 extends lj2 {
    public final vd4 a;

    public kj2(vd4 vd4Var) {
        this.a = vd4Var;
    }

    @Override // defpackage.lj2
    public final KSerializer a(List list) {
        return (KSerializer) this.a.invoke(list);
    }
}
