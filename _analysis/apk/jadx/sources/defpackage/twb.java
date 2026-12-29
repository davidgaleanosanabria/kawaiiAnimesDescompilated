package defpackage;

import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao_Impl;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class twb implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ WorkSpecDao_Impl E;
    public final /* synthetic */ WorkSpec F;

    public /* synthetic */ twb(WorkSpecDao_Impl workSpecDao_Impl, WorkSpec workSpec, byte b) {
        this.D = b;
        this.E = workSpecDao_Impl;
        this.F = workSpec;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        WorkSpec workSpec = this.F;
        WorkSpecDao_Impl workSpecDao_Impl = this.E;
        e29 e29Var = (e29) obj;
        switch (b) {
            case 0:
                return WorkSpecDao_Impl.updateWorkSpec$lambda$0(workSpecDao_Impl, workSpec, e29Var);
            default:
                return WorkSpecDao_Impl.insertWorkSpec$lambda$0(workSpecDao_Impl, workSpec, e29Var);
        }
    }
}
