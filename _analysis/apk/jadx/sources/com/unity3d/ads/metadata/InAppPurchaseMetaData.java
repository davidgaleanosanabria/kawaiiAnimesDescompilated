package com.unity3d.ads.metadata;

import android.content.Context;
import defpackage.e53;
import defpackage.s2a;
import defpackage.w2a;
import defpackage.x2a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class InAppPurchaseMetaData extends MetaData {
    public static final String IAP_KEY = "iap";
    public static final String KEY_CURRENCY = "currency";
    public static final String KEY_PRICE = "price";
    public static final String KEY_PRODUCT_ID = "productId";
    public static final String KEY_RECEIPT_PURCHASE_DATA = "receiptPurchaseData";
    public static final String KEY_SIGNATURE = "signature";

    public InAppPurchaseMetaData(Context context) {
        super(context);
    }

    @Override // com.unity3d.ads.metadata.MetaData
    public void commit() {
        JSONArray jSONArray;
        if (!x2a.c(this.b)) {
            e53.c("Unity Ads could not commit metadata due to storage error or the data is null");
            return;
        }
        s2a s2aVarA = x2a.a(w2a.E);
        if (getData() == null || s2aVarA == null) {
            return;
        }
        Object obj = s2aVarA.get("iap.purchases");
        if (obj != null) {
            try {
                jSONArray = (JSONArray) obj;
            } catch (Exception unused) {
                e53.c("Invalid object type for purchases");
                jSONArray = null;
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        JSONObject data = getData();
        try {
            data.put("ts", System.currentTimeMillis());
            jSONArray.put(data);
            s2aVarA.set("iap.purchases", jSONArray);
            s2aVarA.h();
            s2aVarA.g(s2aVarA.get("iap.purchases"));
        } catch (JSONException unused2) {
            e53.c("Error constructing purchase object");
        }
    }

    @Override // com.unity3d.ads.metadata.MetaData, defpackage.ji5
    public synchronized boolean set(String str, Object obj) {
        return e(obj, str);
    }

    public void setCurrency(String str) {
        set(KEY_CURRENCY, str);
    }

    public void setPrice(Double d) {
        set(KEY_PRICE, d);
    }

    public void setProductId(String str) {
        set(KEY_PRODUCT_ID, str);
    }

    public void setReceiptPurchaseData(String str) {
        set(KEY_RECEIPT_PURCHASE_DATA, str);
    }

    public void setSignature(String str) {
        set(KEY_SIGNATURE, str);
    }
}
