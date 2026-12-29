package com.unity3d.ads;

import defpackage.uo3;
import defpackage.wo3;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/unity3d/ads/ShowFinishState;", "", "SKIPPED", "COMPLETED", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShowFinishState {
    public static final ShowFinishState COMPLETED;
    public static final /* synthetic */ ShowFinishState[] D;
    public static final /* synthetic */ wo3 E;
    public static final ShowFinishState SKIPPED;

    static {
        ShowFinishState showFinishState = new ShowFinishState("SKIPPED", 0);
        SKIPPED = showFinishState;
        ShowFinishState showFinishState2 = new ShowFinishState("COMPLETED", 1);
        COMPLETED = showFinishState2;
        ShowFinishState[] showFinishStateArr = {showFinishState, showFinishState2};
        D = showFinishStateArr;
        E = new wo3(showFinishStateArr);
    }

    public static uo3 getEntries() {
        return E;
    }

    public static ShowFinishState valueOf(String str) {
        return (ShowFinishState) Enum.valueOf(ShowFinishState.class, str);
    }

    public static ShowFinishState[] values() {
        return (ShowFinishState[]) D.clone();
    }
}
