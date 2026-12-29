package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tm implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ArrayList E;

    public /* synthetic */ tm(ArrayList arrayList, byte b) {
        this.D = b;
        this.E = arrayList;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        ArrayList arrayList = this.E;
        switch (b) {
            case 0:
                eu7 eu7Var = (eu7) obj;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    eu7.l(eu7Var, (fu7) arrayList.get(i), 0, 0);
                }
                break;
            case 1:
                eu7 eu7Var2 = (eu7) obj;
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    eu7Var2.h((fu7) arrayList.get(i2), 0, 0, 0.0f);
                }
                break;
            case 2:
                eu7 eu7Var3 = (eu7) obj;
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    eu7.l(eu7Var3, (fu7) arrayList.get(i3), 0, 0);
                }
                break;
            case 3:
                eu7 eu7Var4 = (eu7) obj;
                int size4 = arrayList.size();
                int i4 = 0;
                for (int i5 = 0; i5 < size4; i5++) {
                    fu7 fu7Var = (fu7) arrayList.get(i5);
                    eu7.l(eu7Var4, fu7Var, i4, 0);
                    i4 += fu7Var.D;
                }
                break;
            case 4:
                String str = (String) obj;
                str.getClass();
                arrayList.add(str);
                break;
            case 5:
                eu7 eu7Var5 = (eu7) obj;
                int size5 = arrayList.size();
                for (int i6 = 0; i6 < size5; i6++) {
                    eu7.n(eu7Var5, (fu7) arrayList.get(i6), 0, 0, null, 12);
                }
                break;
            default:
                eu7 eu7Var6 = (eu7) obj;
                int size6 = arrayList.size();
                for (int i7 = 0; i7 < size6; i7++) {
                    eu7Var6.h((fu7) arrayList.get(i7), 0, 0, 0.0f);
                }
                break;
        }
        return oabVar;
    }
}
