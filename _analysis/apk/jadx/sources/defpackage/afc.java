package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class afc extends l3 {
    public static final Parcelable.Creator<afc> CREATOR = new adc(13);
    public final long D;
    public final long E;
    public final boolean F;
    public final Bundle G;
    public final String H;

    public afc(long j, long j2, boolean z, Bundle bundle, String str) {
        this.D = j;
        this.E = j2;
        this.F = z;
        this.G = bundle;
        this.H = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.W(parcel, 1, this.D);
        od7.W(parcel, 2, this.E);
        od7.L(parcel, 3, this.F);
        od7.N(parcel, 7, this.G);
        od7.Z(parcel, 8, this.H);
        od7.h0(parcel, iD0);
    }
}
