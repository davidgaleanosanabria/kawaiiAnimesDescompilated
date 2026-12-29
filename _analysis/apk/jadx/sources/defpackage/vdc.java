package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vdc extends fzb implements ydc {
    @Override // defpackage.ydc
    public final void beginAdUnitExposure(String str, long j) {
        Parcel parcelE = E();
        parcelE.writeString(str);
        parcelE.writeLong(j);
        G(parcelE, 23);
    }

    @Override // defpackage.ydc
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelE = E();
        parcelE.writeString(str);
        parcelE.writeString(str2);
        tcc.b(parcelE, bundle);
        G(parcelE, 9);
    }

    @Override // defpackage.ydc
    public final void endAdUnitExposure(String str, long j) {
        Parcel parcelE = E();
        parcelE.writeString(str);
        parcelE.writeLong(j);
        G(parcelE, 24);
    }

    @Override // defpackage.ydc
    public final void generateEventId(dec decVar) {
        Parcel parcelE = E();
        tcc.c(parcelE, decVar);
        G(parcelE, 22);
    }

    @Override // defpackage.ydc
    public final void getCachedAppInstanceId(dec decVar) {
        Parcel parcelE = E();
        tcc.c(parcelE, decVar);
        G(parcelE, 19);
    }

    @Override // defpackage.ydc
    public final void getConditionalUserProperties(String str, String str2, dec decVar) {
        Parcel parcelE = E();
        parcelE.writeString(str);
        parcelE.writeString(str2);
        tcc.c(parcelE, decVar);
        G(parcelE, 10);
    }

    @Override // defpackage.ydc
    public final void getCurrentScreenClass(dec decVar) {
        Parcel parcelE = E();
        tcc.c(parcelE, decVar);
        G(parcelE, 17);
    }

    @Override // defpackage.ydc
    public final void getCurrentScreenName(dec decVar) {
        Parcel parcelE = E();
        tcc.c(parcelE, decVar);
        G(parcelE, 16);
    }

    @Override // defpackage.ydc
    public final void getGmpAppId(dec decVar) {
        Parcel parcelE = E();
        tcc.c(parcelE, decVar);
        G(parcelE, 21);
    }

    @Override // defpackage.ydc
    public final void getMaxUserProperties(String str, dec decVar) {
        Parcel parcelE = E();
        parcelE.writeString(str);
        tcc.c(parcelE, decVar);
        G(parcelE, 6);
    }

    @Override // defpackage.ydc
    public final void getUserProperties(String str, String str2, boolean z, dec decVar) {
        Parcel parcelE = E();
        parcelE.writeString(str);
        parcelE.writeString(str2);
        ClassLoader classLoader = tcc.a;
        parcelE.writeInt(z ? 1 : 0);
        tcc.c(parcelE, decVar);
        G(parcelE, 5);
    }

    @Override // defpackage.ydc
    public final void initialize(g05 g05Var, afc afcVar, long j) {
        Parcel parcelE = E();
        tcc.c(parcelE, g05Var);
        tcc.b(parcelE, afcVar);
        parcelE.writeLong(j);
        G(parcelE, 1);
    }

    @Override // defpackage.ydc
    public final void initializeWithElapsedTime(g05 g05Var, afc afcVar, long j, long j2) {
        Parcel parcelE = E();
        tcc.c(parcelE, g05Var);
        tcc.b(parcelE, afcVar);
        parcelE.writeLong(j);
        parcelE.writeLong(j2);
        G(parcelE, 60);
    }

    @Override // defpackage.ydc
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel parcelE = E();
        parcelE.writeString(str);
        parcelE.writeString(str2);
        tcc.b(parcelE, bundle);
        parcelE.writeInt(1);
        parcelE.writeInt(1);
        parcelE.writeLong(j);
        G(parcelE, 2);
    }

    @Override // defpackage.ydc
    public final void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z, boolean z2, long j, long j2) {
        Parcel parcelE = E();
        parcelE.writeString(str);
        parcelE.writeString(str2);
        tcc.b(parcelE, bundle);
        parcelE.writeInt(1);
        parcelE.writeInt(1);
        parcelE.writeLong(j);
        parcelE.writeLong(j2);
        G(parcelE, 59);
    }

    @Override // defpackage.ydc
    public final void logHealthData(int i, String str, g05 g05Var, g05 g05Var2, g05 g05Var3) {
        Parcel parcelE = E();
        parcelE.writeInt(5);
        parcelE.writeString("Error with data collection. Data lost.");
        tcc.c(parcelE, g05Var);
        tcc.c(parcelE, g05Var2);
        tcc.c(parcelE, g05Var3);
        G(parcelE, 33);
    }

    @Override // defpackage.ydc
    public final void onActivityCreatedByScionActivityInfo(bfc bfcVar, Bundle bundle, long j) {
        Parcel parcelE = E();
        tcc.b(parcelE, bfcVar);
        tcc.b(parcelE, bundle);
        parcelE.writeLong(j);
        G(parcelE, 53);
    }

    @Override // defpackage.ydc
    public final void onActivityDestroyedByScionActivityInfo(bfc bfcVar, long j) {
        Parcel parcelE = E();
        tcc.b(parcelE, bfcVar);
        parcelE.writeLong(j);
        G(parcelE, 54);
    }

    @Override // defpackage.ydc
    public final void onActivityPausedByScionActivityInfo(bfc bfcVar, long j) {
        Parcel parcelE = E();
        tcc.b(parcelE, bfcVar);
        parcelE.writeLong(j);
        G(parcelE, 55);
    }

    @Override // defpackage.ydc
    public final void onActivityResumedByScionActivityInfo(bfc bfcVar, long j) {
        Parcel parcelE = E();
        tcc.b(parcelE, bfcVar);
        parcelE.writeLong(j);
        G(parcelE, 56);
    }

    @Override // defpackage.ydc
    public final void onActivitySaveInstanceStateByScionActivityInfo(bfc bfcVar, dec decVar, long j) {
        Parcel parcelE = E();
        tcc.b(parcelE, bfcVar);
        tcc.c(parcelE, decVar);
        parcelE.writeLong(j);
        G(parcelE, 57);
    }

    @Override // defpackage.ydc
    public final void onActivityStartedByScionActivityInfo(bfc bfcVar, long j) {
        Parcel parcelE = E();
        tcc.b(parcelE, bfcVar);
        parcelE.writeLong(j);
        G(parcelE, 51);
    }

    @Override // defpackage.ydc
    public final void onActivityStoppedByScionActivityInfo(bfc bfcVar, long j) {
        Parcel parcelE = E();
        tcc.b(parcelE, bfcVar);
        parcelE.writeLong(j);
        G(parcelE, 52);
    }

    @Override // defpackage.ydc
    public final void registerOnMeasurementEventListener(iec iecVar) {
        Parcel parcelE = E();
        tcc.c(parcelE, iecVar);
        G(parcelE, 35);
    }

    @Override // defpackage.ydc
    public final void retrieveAndUploadBatches(gec gecVar) {
        Parcel parcelE = E();
        tcc.c(parcelE, gecVar);
        G(parcelE, 58);
    }

    @Override // defpackage.ydc
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel parcelE = E();
        tcc.b(parcelE, bundle);
        parcelE.writeLong(j);
        G(parcelE, 8);
    }

    @Override // defpackage.ydc
    public final void setCurrentScreenByScionActivityInfo(bfc bfcVar, String str, String str2, long j) {
        Parcel parcelE = E();
        tcc.b(parcelE, bfcVar);
        parcelE.writeString(str);
        parcelE.writeString(str2);
        parcelE.writeLong(j);
        G(parcelE, 50);
    }

    @Override // defpackage.ydc
    public final void setDataCollectionEnabled(boolean z) {
        throw null;
    }

    @Override // defpackage.ydc
    public final void setUserProperty(String str, String str2, g05 g05Var, boolean z, long j) {
        Parcel parcelE = E();
        parcelE.writeString("fcm");
        parcelE.writeString("_ln");
        tcc.c(parcelE, g05Var);
        parcelE.writeInt(1);
        parcelE.writeLong(j);
        G(parcelE, 4);
    }
}
