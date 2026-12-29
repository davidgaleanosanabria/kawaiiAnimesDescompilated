package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface ydc extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(dec decVar);

    void getAppInstanceId(dec decVar);

    void getCachedAppInstanceId(dec decVar);

    void getConditionalUserProperties(String str, String str2, dec decVar);

    void getCurrentScreenClass(dec decVar);

    void getCurrentScreenName(dec decVar);

    void getGmpAppId(dec decVar);

    void getMaxUserProperties(String str, dec decVar);

    void getSessionId(dec decVar);

    void getTestFlag(dec decVar, int i);

    void getUserProperties(String str, String str2, boolean z, dec decVar);

    void initForTests(Map map);

    void initialize(g05 g05Var, afc afcVar, long j);

    void initializeWithElapsedTime(g05 g05Var, afc afcVar, long j, long j2);

    void isDataCollectionEnabled(dec decVar);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, dec decVar, long j);

    void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z, boolean z2, long j, long j2);

    void logHealthData(int i, String str, g05 g05Var, g05 g05Var2, g05 g05Var3);

    void onActivityCreated(g05 g05Var, Bundle bundle, long j);

    void onActivityCreatedByScionActivityInfo(bfc bfcVar, Bundle bundle, long j);

    void onActivityDestroyed(g05 g05Var, long j);

    void onActivityDestroyedByScionActivityInfo(bfc bfcVar, long j);

    void onActivityPaused(g05 g05Var, long j);

    void onActivityPausedByScionActivityInfo(bfc bfcVar, long j);

    void onActivityResumed(g05 g05Var, long j);

    void onActivityResumedByScionActivityInfo(bfc bfcVar, long j);

    void onActivitySaveInstanceState(g05 g05Var, dec decVar, long j);

    void onActivitySaveInstanceStateByScionActivityInfo(bfc bfcVar, dec decVar, long j);

    void onActivityStarted(g05 g05Var, long j);

    void onActivityStartedByScionActivityInfo(bfc bfcVar, long j);

    void onActivityStopped(g05 g05Var, long j);

    void onActivityStoppedByScionActivityInfo(bfc bfcVar, long j);

    void performAction(Bundle bundle, dec decVar, long j);

    void registerOnMeasurementEventListener(iec iecVar);

    void resetAnalyticsData(long j);

    void resetAnalyticsDataWithElapsedTime(long j, long j2);

    void retrieveAndUploadBatches(gec gecVar);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(g05 g05Var, String str, String str2, long j);

    void setCurrentScreenByScionActivityInfo(bfc bfcVar, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(iec iecVar);

    void setInstanceIdProvider(zec zecVar);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, g05 g05Var, boolean z, long j);

    void unregisterOnMeasurementEventListener(iec iecVar);
}
