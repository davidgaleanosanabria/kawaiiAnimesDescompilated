package defpackage;

import com.darkdeveloper.kawaiianimes.ui.navigation.KawaiiPointsKey;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v25 implements sd4 {
    public final /* synthetic */ byte D;

    public /* synthetic */ v25(byte b) {
        this.D = b;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        switch (this.D) {
            case 0:
                return (w15) z25.a.getValue();
            case 1:
                return gyb.a(1, 1, 0, 28);
            case 2:
                return new d35("emptyImageVector", 1.0f, 1.0f, 1.0f, 1.0f, 0L, 0, false, 224).e();
            case 3:
                return new d41((w15) z25.a.getValue());
            case 4:
                return (jo7) z25.c.getValue();
            case 5:
                return (f35) z25.b.getValue();
            case 6:
                pj3 pj3Var = f55.a;
                return ju2.a;
            case 7:
                return null;
            case 8:
                return new bj0(ka5.a, (byte) 0);
            case 9:
                return Boolean.valueOf(ua5.b());
            case 10:
                return new ke3(48.0f);
            case 11:
                return dh5.descriptor$lambda$0$0();
            case 12:
                return dh5.descriptor$lambda$0$1();
            case 13:
                return dh5.descriptor$lambda$0$2();
            case 14:
                return dh5.descriptor$lambda$0$3();
            case 15:
                return dh5.descriptor$lambda$0$4();
            case 16:
                return KawaiiPointsKey._init_$_anonymous_();
            case 17:
                return zt5.a();
            case 18:
                return zt5.a();
            case 19:
                return zt5.b();
            case 20:
                return zt5.a();
            case 21:
                return zt5.b();
            case 22:
                return zt5.a();
            case 23:
                return zt5.b();
            case 24:
                return zt5.b();
            case 25:
                return zt5.b();
            case 26:
                return zt5.a();
            case 27:
                throw new IllegalStateException("should not be used in favor of LocalKoinScopeContext");
            case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                throw new IllegalStateException("should not be used in favor of getKoin()");
            default:
                return new yc2(zt5.b(), new v25((byte) 25));
        }
    }
}
