package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qy implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ArrayList E;

    public /* synthetic */ qy(ArrayList arrayList, byte b) {
        this.D = b;
        this.E = arrayList;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        ArrayList arrayList = this.E;
        switch (b) {
            case 0:
                eu7 eu7Var = (eu7) obj;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    int i = 0;
                    while (true) {
                        eu7.l(eu7Var, (fu7) arrayList.get(i), 0, 0);
                        if (i != size) {
                            i++;
                        }
                    }
                }
                return oab.a;
            case 1:
                arrayList.get(((Number) obj).intValue());
                return null;
            case 2:
                arrayList.get(((Number) obj).intValue());
                return null;
            default:
                arrayList.get(((Number) obj).intValue());
                return null;
        }
    }
}
