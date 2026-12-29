package com.unity3d.ads.metadata;

import android.content.Context;
import defpackage.w2a;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class MediationMetaData extends MetaData {
    public static final String KEY_MISSED_IMPRESSION_ORDINAL = "missedImpressionOrdinal";
    public static final String KEY_NAME = "name";
    public static final String KEY_ORDINAL = "ordinal";
    public static final String KEY_VERSION = "version";

    @Deprecated
    public MediationMetaData(Context context) {
        super(context);
        setCategory("mediation");
    }

    @Override // com.unity3d.ads.metadata.MetaData
    public w2a getStorageType() {
        return w2a.F;
    }

    public void setMissedImpressionOrdinal(int i) {
        set(KEY_MISSED_IMPRESSION_ORDINAL, Integer.valueOf(i));
    }

    @Deprecated
    public void setName(String str) {
        set(KEY_NAME, str);
    }

    public void setOrdinal(int i) {
        set(KEY_ORDINAL, Integer.valueOf(i));
    }

    @Deprecated
    public void setVersion(String str) {
        set(KEY_VERSION, str);
    }
}
