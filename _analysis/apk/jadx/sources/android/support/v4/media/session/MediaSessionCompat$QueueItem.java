package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;
import defpackage.dl4;
import defpackage.m1c;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class MediaSessionCompat$QueueItem implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new m1c((byte) 12);
    public final MediaDescriptionCompat D;
    public final long E;

    public MediaSessionCompat$QueueItem(Parcel parcel) {
        this.D = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        this.E = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
        sb.append(this.D);
        sb.append(", Id=");
        return dl4.j(this.E, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.D.writeToParcel(parcel, i);
        parcel.writeLong(this.E);
    }
}
