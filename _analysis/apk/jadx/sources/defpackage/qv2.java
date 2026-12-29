package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qv2 implements c58 {
    public final /* synthetic */ byte D;

    @Override // defpackage.c58
    public final boolean apply(Object obj) {
        switch (this.D) {
            case 0:
                return ((Map.Entry) obj).getKey() != null;
            case 1:
                return ((String) obj) != null;
            default:
                xb5 xb5Var = (xb5) obj;
                return xb5Var.b.equals("com.apple.iTunes") && xb5Var.c.equals("iTunSMPB");
        }
    }
}
