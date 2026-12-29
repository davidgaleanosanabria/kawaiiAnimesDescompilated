package defpackage;

import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qx5 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ h37 E;
    public final /* synthetic */ h37 F;

    public /* synthetic */ qx5(h37 h37Var, h37 h37Var2, byte b) {
        this.D = b;
        this.E = h37Var;
        this.F = h37Var2;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        int i = 0;
        oab oabVar = oab.a;
        h37 h37Var = this.F;
        h37 h37Var2 = this.E;
        switch (b) {
            case 0:
                h37Var2.setValue(Boolean.FALSE);
                h37Var.setValue(null);
                return oabVar;
            case 1:
                h37Var2.setValue(Boolean.FALSE);
                h37Var.setValue(null);
                return oabVar;
            case 2:
                wx5.s(h37Var2, false);
                h37Var.setValue(null);
                return oabVar;
            case 3:
                h37Var2.setValue(Boolean.FALSE);
                h37Var.setValue(null);
                return oabVar;
            case 4:
                if (((PremiumDevice) h37Var2.getValue()) != null) {
                    h37Var2.setValue(null);
                } else {
                    h37Var.setValue(Boolean.FALSE);
                }
                return oabVar;
            case 5:
                if (h37Var2.getValue() != null && h37Var.getValue() != null) {
                    Object value = h37Var2.getValue();
                    value.getClass();
                    long jA = ((my5) value).A(0L);
                    Object value2 = h37Var.getValue();
                    value2.getClass();
                    long j = ((zg7) value2).a;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                    long j2 = j & 4294967295L;
                    if (fIntBitsToFloat <= Float.intBitsToFloat((int) (jA >> 32))) {
                        i = Float.intBitsToFloat((int) j2) < Float.intBitsToFloat((int) (jA & 4294967295L)) ? 1 : 3;
                    } else {
                        i = Float.intBitsToFloat((int) j2) < Float.intBitsToFloat((int) (jA & 4294967295L)) ? 2 : 4;
                    }
                }
                return Integer.valueOf(i);
            case 6:
                h37Var2.setValue(Boolean.FALSE);
                h37Var.setValue(Boolean.TRUE);
                return oabVar;
            default:
                h37Var2.setValue(null);
                h37Var.setValue(Boolean.TRUE);
                return oabVar;
        }
    }
}
