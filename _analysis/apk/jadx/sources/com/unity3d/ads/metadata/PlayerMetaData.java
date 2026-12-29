package com.unity3d.ads.metadata;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PlayerMetaData extends MetaData {
    public static final String KEY_SERVER_ID = "server_id";

    @Deprecated
    public PlayerMetaData(Context context) {
        super(context);
        setCategory("player");
    }

    @Deprecated
    public void setServerId(String str) {
        set(KEY_SERVER_ID, str);
    }
}
