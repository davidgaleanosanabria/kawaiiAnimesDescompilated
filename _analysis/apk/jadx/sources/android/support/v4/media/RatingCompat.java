package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.m1c;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new m1c((byte) 20);
    public final int D;
    public final float E;

    public RatingCompat(int i, float f) {
        this.D = i;
        this.E = f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.D;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.D);
        sb.append(" rating=");
        float f = this.E;
        sb.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.D);
        parcel.writeFloat(this.E);
    }
}
