package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ve3 implements u54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ArrayList E;
    public final /* synthetic */ h37 F;

    public /* synthetic */ ve3(ArrayList arrayList, h37 h37Var, byte b) {
        this.D = b;
        this.E = arrayList;
        this.F = h37Var;
    }

    @Override // defpackage.u54
    public final Object emit(Object obj, mj2 mj2Var) {
        byte b = this.D;
        oab oabVar = oab.a;
        h37 h37Var = this.F;
        ArrayList arrayList = this.E;
        switch (b) {
            case 0:
                ya5 ya5Var = (ya5) obj;
                if (ya5Var instanceof te3) {
                    arrayList.add(ya5Var);
                } else if (ya5Var instanceof ue3) {
                    arrayList.remove(((ue3) ya5Var).a);
                }
                h37Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            case 1:
                ya5 ya5Var2 = (ya5) obj;
                if (ya5Var2 instanceof v84) {
                    arrayList.add(ya5Var2);
                } else if (ya5Var2 instanceof w84) {
                    arrayList.remove(((w84) ya5Var2).a);
                }
                h37Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            case 2:
                ya5 ya5Var3 = (ya5) obj;
                if (ya5Var3 instanceof lt4) {
                    arrayList.add(ya5Var3);
                } else if (ya5Var3 instanceof mt4) {
                    arrayList.remove(((mt4) ya5Var3).a);
                }
                h37Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            default:
                ya5 ya5Var4 = (ya5) obj;
                if (ya5Var4 instanceof b88) {
                    arrayList.add(ya5Var4);
                } else if (ya5Var4 instanceof c88) {
                    arrayList.remove(((c88) ya5Var4).a);
                } else if (ya5Var4 instanceof a88) {
                    arrayList.remove(((a88) ya5Var4).a);
                }
                h37Var.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
        }
        return oabVar;
    }
}
