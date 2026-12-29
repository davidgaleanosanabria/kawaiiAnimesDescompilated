package com.unity3d.ads;

import defpackage.nc6;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class UnityAdsLoadOptions extends UnityAdsBaseOptions {
    public final String b = "adMarkup";
    public nc6 loadConfiguration = null;

    public void setAdMarkup(String str) {
        set(this.b, str);
    }
}
