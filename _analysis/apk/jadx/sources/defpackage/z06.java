package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z06 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ h37 E;
    public final /* synthetic */ ArrayList F;
    public final /* synthetic */ List G;

    public /* synthetic */ z06(h37 h37Var, ArrayList arrayList, List list, boolean z, byte b) {
        this.D = b;
        this.E = h37Var;
        this.F = arrayList;
        this.G = list;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        List list = this.G;
        ArrayList arrayList = this.F;
        h37 h37Var = this.E;
        oab oabVar = oab.a;
        eu7 eu7Var = (eu7) obj;
        switch (b) {
            case 0:
                eu7Var.D = true;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((b16) arrayList.get(i)).l(eu7Var);
                }
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((b16) list.get(i2)).l(eu7Var);
                }
                eu7Var.D = false;
                h37Var.getValue();
                break;
            default:
                eu7Var.D = true;
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((z46) arrayList.get(i3)).l(eu7Var);
                }
                int size4 = list.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((z46) list.get(i4)).l(eu7Var);
                }
                eu7Var.D = false;
                h37Var.getValue();
                break;
        }
        return oabVar;
    }
}
