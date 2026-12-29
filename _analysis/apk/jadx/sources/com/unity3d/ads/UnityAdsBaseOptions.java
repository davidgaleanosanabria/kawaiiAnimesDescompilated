package com.unity3d.ads;

import defpackage.e53;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class UnityAdsBaseOptions {
    public final JSONObject a = new JSONObject();

    public JSONObject getData() {
        return this.a;
    }

    public String getObjectId() {
        try {
            return this.a.getString("objectId");
        } catch (JSONException unused) {
            return null;
        }
    }

    public void set(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            this.a.put(str, str2);
        } catch (JSONException e) {
            e53.d("Failed to set Unity Ads options", e);
        }
    }

    public void setObjectId(String str) {
        set("objectId", str);
    }
}
