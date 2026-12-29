package android.support.v4.media.session;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.dl4;
import defpackage.jr6;
import defpackage.m1c;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new m1c(19);
    public final int D;
    public final long E;
    public final long F;
    public final float G;
    public final long H;
    public final int I;
    public final CharSequence J;
    public final long K;
    public final ArrayList L;
    public final long M;
    public final Bundle N;
    public PlaybackState O;

    public PlaybackStateCompat(Parcel parcel) {
        this.D = parcel.readInt();
        this.E = parcel.readLong();
        this.G = parcel.readFloat();
        this.K = parcel.readLong();
        this.F = parcel.readLong();
        this.H = parcel.readLong();
        this.J = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.L = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.M = parcel.readLong();
        this.N = parcel.readBundle(jr6.class.getClassLoader());
        this.I = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.D);
        sb.append(", position=");
        sb.append(this.E);
        sb.append(", buffered position=");
        sb.append(this.F);
        sb.append(", speed=");
        sb.append(this.G);
        sb.append(", updated=");
        sb.append(this.K);
        sb.append(", actions=");
        sb.append(this.H);
        sb.append(", error code=");
        sb.append(this.I);
        sb.append(", error message=");
        sb.append(this.J);
        sb.append(", custom actions=");
        sb.append(this.L);
        sb.append(", active item id=");
        return dl4.j(this.M, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.D);
        parcel.writeLong(this.E);
        parcel.writeFloat(this.G);
        parcel.writeLong(this.K);
        parcel.writeLong(this.F);
        parcel.writeLong(this.H);
        TextUtils.writeToParcel(this.J, parcel, i);
        parcel.writeTypedList(this.L);
        parcel.writeLong(this.M);
        parcel.writeBundle(this.N);
        parcel.writeInt(this.I);
    }

    /* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new e();
        public final String D;
        public final CharSequence E;
        public final int F;
        public final Bundle G;

        public CustomAction(Parcel parcel) {
            this.D = parcel.readString();
            this.E = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.F = parcel.readInt();
            this.G = parcel.readBundle(jr6.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.E) + ", mIcon=" + this.F + ", mExtras=" + this.G;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.D);
            TextUtils.writeToParcel(this.E, parcel, i);
            parcel.writeInt(this.F);
            parcel.writeBundle(this.G);
        }

        public CustomAction(String str, CharSequence charSequence, int i) {
            this.D = str;
            this.E = charSequence;
            this.F = i;
            this.G = null;
        }
    }

    public PlaybackStateCompat(int i, long j, long j2, float f, long j3, int i2, CharSequence charSequence, long j4, ArrayList arrayList, long j5, Bundle bundle) {
        this.D = i;
        this.E = j;
        this.F = j2;
        this.G = f;
        this.H = j3;
        this.I = i2;
        this.J = charSequence;
        this.K = j4;
        this.L = new ArrayList(arrayList);
        this.M = j5;
        this.N = bundle;
    }
}
