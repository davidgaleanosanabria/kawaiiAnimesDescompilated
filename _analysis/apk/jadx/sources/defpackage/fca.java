package defpackage;

import androidx.work.impl.model.SystemIdInfoDao_Impl;
import androidx.work.impl.model.WorkSpecDao_Impl;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fca implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ String E;
    public final /* synthetic */ int F;

    public /* synthetic */ fca(int i, String str) {
        this.D = (byte) 2;
        this.F = i;
        this.E = str;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        int i = this.F;
        String str = this.E;
        e29 e29Var = (e29) obj;
        switch (b) {
            case 0:
                return SystemIdInfoDao_Impl.removeSystemIdInfo$lambda$0("DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?", str, i, e29Var);
            case 1:
                return SystemIdInfoDao_Impl.getSystemIdInfo$lambda$0("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", str, i, e29Var);
            case 2:
                return WorkSpecDao_Impl.setStopReason$lambda$0("UPDATE workspec SET stop_reason=? WHERE id=?", i, str, e29Var);
            default:
                return WorkSpecDao_Impl.resetWorkSpecNextScheduleTimeOverride$lambda$0("UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)", str, i, e29Var);
        }
    }

    public /* synthetic */ fca(String str, int i, byte b) {
        this.D = b;
        this.E = str;
        this.F = i;
    }
}
