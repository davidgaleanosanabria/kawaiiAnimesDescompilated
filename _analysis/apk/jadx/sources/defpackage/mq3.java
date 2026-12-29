package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mq3 implements ie4 {
    public final /* synthetic */ byte D = 1;
    public final /* synthetic */ List E;
    public final /* synthetic */ h37 F;
    public final /* synthetic */ vd4 G;

    public /* synthetic */ mq3(List list, vd4 vd4Var, h37 h37Var) {
        this.E = list;
        this.G = vd4Var;
        this.F = h37Var;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return uq3.PaginationControls$lambda$4$0$0$3(this.E, this.G, this.F, (h12) obj, (ae2) obj2, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj3).intValue();
                return n99.GenreFilterGrid$lambda$4$1(this.E, this.F, this.G, (h84) obj, (ae2) obj2, iIntValue2);
        }
    }

    public /* synthetic */ mq3(List list, h37 h37Var, vd4 vd4Var) {
        this.E = list;
        this.F = h37Var;
        this.G = vd4Var;
    }
}
