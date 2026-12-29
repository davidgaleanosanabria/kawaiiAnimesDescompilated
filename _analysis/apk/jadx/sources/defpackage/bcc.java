package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bcc extends l3 {
    public static final Parcelable.Creator<bcc> CREATOR = new zzb(26);
    public final String D;
    public final qbc E;
    public final String F;
    public final long G;
    public final long H;

    public bcc(bcc bccVar, long j, long j2) {
        c6c.l(bccVar);
        this.D = bccVar.D;
        this.E = bccVar.E;
        this.F = bccVar.F;
        this.G = j;
        this.H = j2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.E);
        String str = this.F;
        int length = String.valueOf(str).length();
        String str2 = this.D;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        rz1.z(sb, "origin=", str, ",name=", str2);
        return rz1.o(sb, ",params=", strValueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.Z(parcel, 2, this.D);
        od7.Y(parcel, 3, this.E, i);
        od7.Z(parcel, 4, this.F);
        od7.W(parcel, 5, this.G);
        od7.W(parcel, 6, this.H);
        od7.h0(parcel, iD0);
    }

    public bcc(String str, qbc qbcVar, String str2, long j, long j2) {
        this.D = str;
        this.E = qbcVar;
        this.F = str2;
        this.G = j;
        this.H = j2;
    }
}
