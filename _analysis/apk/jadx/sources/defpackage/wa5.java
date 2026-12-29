package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wa5 implements Parcelable {
    public static final Parcelable.Creator<wa5> CREATOR = new m1c((byte) 8);
    public final IntentSender D;
    public final Intent E;
    public final int F;
    public final int G;

    public wa5(IntentSender intentSender, Intent intent, int i, int i2) {
        this.D = intentSender;
        this.E = intent;
        this.F = i;
        this.G = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.D, i);
        parcel.writeParcelable(this.E, i);
        parcel.writeInt(this.F);
        parcel.writeInt(this.G);
    }
}
