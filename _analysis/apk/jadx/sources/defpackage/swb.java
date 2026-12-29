package defpackage;

import androidx.work.impl.model.WorkSpecDao_Impl;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class swb implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ String E;
    public final /* synthetic */ List F;
    public final /* synthetic */ WorkSpecDao_Impl G;

    public /* synthetic */ swb(String str, List list, WorkSpecDao_Impl workSpecDao_Impl, byte b) {
        this.D = b;
        this.E = str;
        this.F = list;
        this.G = workSpecDao_Impl;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        WorkSpecDao_Impl workSpecDao_Impl = this.G;
        List list = this.F;
        String str = this.E;
        e29 e29Var = (e29) obj;
        switch (b) {
            case 0:
                return WorkSpecDao_Impl.getWorkStatusPojoFlowDataForIds$lambda$0(str, list, workSpecDao_Impl, e29Var);
            case 1:
                return WorkSpecDao_Impl.getWorkStatusPojoLiveDataForIds$lambda$0(str, list, workSpecDao_Impl, e29Var);
            default:
                return WorkSpecDao_Impl.getWorkStatusPojoForIds$lambda$0(str, list, workSpecDao_Impl, e29Var);
        }
    }
}
