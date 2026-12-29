package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class k31 extends bh4 {
    public final /* synthetic */ byte f;
    public Object g;

    public k31(Object obj, byte b) {
        this.f = b;
        switch (b) {
            case 2:
                Map mapSingletonMap = Collections.singletonMap("getAppInstanceId", new Class[0]);
                mapSingletonMap.getClass();
                super(mapSingletonMap, false);
                this.g = obj;
                break;
            case 3:
                super(pl6.T0(new no7("newBuilder", new Class[0])), true);
                this.g = obj;
                break;
            case 4:
                super(pl6.T0(new no7("enableOneTimeProducts", new Class[0]), new no7("build", new Class[0])), true);
                this.g = obj;
                break;
            case 5:
            case 7:
            default:
                j31 j31Var = new j31();
                j31Var.put("getResponseCode", new Class[0]);
                super(j31Var, true);
                this.g = obj;
                break;
            case 6:
                super(pl6.T0(new no7("newBuilder", new Class[0])), true);
                this.g = obj;
                break;
            case 8:
                Map mapSingletonMap2 = Collections.singletonMap("getProductDetailsList", new Class[0]);
                mapSingletonMap2.getClass();
                super(mapSingletonMap2, true);
                this.g = obj;
                break;
        }
    }

    @Override // defpackage.bh4
    public final String d() {
        switch (this.f) {
            case 0:
                return "com.android.billingclient.api.BillingClient$Builder";
            case 1:
                return "com.android.billingclient.api.BillingResult";
            case 2:
                return "com.google.firebase.analytics.FirebaseAnalytics";
            case 3:
                return "com.android.billingclient.api.PendingPurchasesParams";
            case 4:
                return "com.android.billingclient.api.PendingPurchasesParams$Builder";
            case 5:
                return "com.android.billingclient.api.QueryProductDetailsParams$Product$Builder";
            case 6:
                return "com.android.billingclient.api.QueryProductDetailsParams";
            case 7:
                return "com.android.billingclient.api.QueryProductDetailsParams$Builder";
            case 8:
                return "com.android.billingclient.api.QueryProductDetailsResult";
            default:
                return "com.android.billingclient.api.QueryPurchasesParams$Builder";
        }
    }

    public final int f() {
        int iIntValue = ((Integer) b("getResponseCode", this.g, new Object[0])).intValue();
        int[] iArrB = hb6.B(14);
        int length = iArrB.length;
        int i = 0;
        while (true) {
            int i2 = 1;
            if (i >= length) {
                return 1;
            }
            int i3 = iArrB[i];
            switch (i3) {
                case 1:
                    i2 = -100;
                    break;
                case 2:
                    i2 = -3;
                    break;
                case 3:
                    i2 = -2;
                    break;
                case 4:
                    i2 = -1;
                    break;
                case 5:
                    i2 = 0;
                    break;
                case 6:
                    break;
                case 7:
                    i2 = 2;
                    break;
                case 8:
                    i2 = 3;
                    break;
                case 9:
                    i2 = 4;
                    break;
                case 10:
                    i2 = 5;
                    break;
                case 11:
                    i2 = 6;
                    break;
                case 12:
                    i2 = 7;
                    break;
                case 13:
                    i2 = 8;
                    break;
                case 14:
                    i2 = 12;
                    break;
                default:
                    throw null;
            }
            if (i2 == iIntValue) {
                return i3;
            }
            i++;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k31(Map map, boolean z, byte b) {
        super(map, z);
        this.f = b;
    }
}
