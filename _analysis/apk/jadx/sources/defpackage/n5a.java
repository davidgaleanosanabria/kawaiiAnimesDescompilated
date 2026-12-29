package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n5a implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ y5c E;

    public /* synthetic */ n5a(y5c y5cVar, byte b) {
        this.D = b;
        this.E = y5cVar;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        y5c y5cVar = this.E;
        String str = (String) obj;
        List list = (List) obj2;
        switch (b) {
            case 0:
                str.getClass();
                list.getClass();
                y5cVar.j0(str, list);
                break;
            default:
                str.getClass();
                list.getClass();
                y5cVar.R(str, list);
                break;
        }
        return oabVar;
    }
}
