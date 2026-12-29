package defpackage;

import androidx.work.impl.model.RawWorkInfoDao_Impl;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rl8 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ RawWorkInfoDao_Impl E;
    public final /* synthetic */ e29 F;

    public /* synthetic */ rl8(RawWorkInfoDao_Impl rawWorkInfoDao_Impl, e29 e29Var, byte b) {
        this.D = b;
        this.E = rawWorkInfoDao_Impl;
        this.F = e29Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        e29 e29Var = this.F;
        RawWorkInfoDao_Impl rawWorkInfoDao_Impl = this.E;
        ij0 ij0Var = (ij0) obj;
        switch (b) {
            case 0:
                return RawWorkInfoDao_Impl.__fetchRelationshipWorkProgressAsandroidxWorkData$lambda$0(rawWorkInfoDao_Impl, e29Var, ij0Var);
            default:
                return RawWorkInfoDao_Impl.__fetchRelationshipWorkTagAsjavaLangString$lambda$0(rawWorkInfoDao_Impl, e29Var, ij0Var);
        }
    }
}
