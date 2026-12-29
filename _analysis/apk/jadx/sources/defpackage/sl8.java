package defpackage;

import androidx.room.RoomRawQuery;
import androidx.work.impl.model.RawWorkInfoDao_Impl;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sl8 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ String E;
    public final /* synthetic */ RoomRawQuery F;
    public final /* synthetic */ RawWorkInfoDao_Impl G;

    public /* synthetic */ sl8(String str, RoomRawQuery roomRawQuery, RawWorkInfoDao_Impl rawWorkInfoDao_Impl, byte b) {
        this.D = b;
        this.E = str;
        this.F = roomRawQuery;
        this.G = rawWorkInfoDao_Impl;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        RawWorkInfoDao_Impl rawWorkInfoDao_Impl = this.G;
        RoomRawQuery roomRawQuery = this.F;
        String str = this.E;
        e29 e29Var = (e29) obj;
        switch (b) {
            case 0:
                return RawWorkInfoDao_Impl.getWorkInfoPojos$lambda$0(str, roomRawQuery, rawWorkInfoDao_Impl, e29Var);
            case 1:
                return RawWorkInfoDao_Impl.getWorkInfoPojosFlow$lambda$0(str, roomRawQuery, rawWorkInfoDao_Impl, e29Var);
            default:
                return RawWorkInfoDao_Impl.getWorkInfoPojosLiveData$lambda$0(str, roomRawQuery, rawWorkInfoDao_Impl, e29Var);
        }
    }
}
