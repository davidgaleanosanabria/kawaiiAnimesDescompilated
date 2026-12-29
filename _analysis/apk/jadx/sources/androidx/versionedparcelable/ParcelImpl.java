package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.klb;
import defpackage.llb;
import defpackage.m1c;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new m1c((byte) 14);
    public final llb D;

    public ParcelImpl(Parcel parcel) {
        this.D = new klb(parcel).h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new klb(parcel).l(this.D);
    }

    public ParcelImpl(llb llbVar) {
        this.D = llbVar;
    }
}
