package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ab6 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ vd4 E;
    public final /* synthetic */ List F;

    public /* synthetic */ ab6(byte b, vd4 vd4Var, List list) {
        this.D = b;
        this.E = vd4Var;
        this.F = list;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        List list = this.F;
        vd4 vd4Var = this.E;
        switch (b) {
            case 0:
                break;
        }
        return vd4Var.invoke(list.get(((Number) obj).intValue()));
    }
}
