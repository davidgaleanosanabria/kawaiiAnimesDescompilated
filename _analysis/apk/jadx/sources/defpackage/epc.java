package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class epc extends q7c {
    public final /* synthetic */ byte F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ epc(String str, byte b) {
        super(str);
        this.F = b;
    }

    @Override // defpackage.q7c
    public final oac a(rh0 rh0Var, List list) {
        byte b = this.F;
        dbc dbcVar = oac.u;
        switch (b) {
            case 0:
                return dbcVar;
            case 1:
            case 2:
                return this;
            case 3:
                return new y6c(Double.valueOf(0.0d));
            default:
                return dbcVar;
        }
    }
}
