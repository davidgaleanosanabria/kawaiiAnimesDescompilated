package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.m1c;
import defpackage.ro6;
import defpackage.so6;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new m1c((byte) 10);
    public final String D;
    public final CharSequence E;
    public final CharSequence F;
    public final CharSequence G;
    public final Bitmap H;
    public final Uri I;
    public final Bundle J;
    public final Uri K;
    public MediaDescription L;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.D = str;
        this.E = charSequence;
        this.F = charSequence2;
        this.G = charSequence3;
        this.H = bitmap;
        this.I = uri;
        this.J = bundle;
        this.K = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.E) + ", " + ((Object) this.F) + ", " + ((Object) this.G);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        MediaDescription mediaDescriptionA = this.L;
        if (mediaDescriptionA == null) {
            MediaDescription.Builder builderB = ro6.b();
            ro6.n(builderB, this.D);
            ro6.p(builderB, this.E);
            ro6.o(builderB, this.F);
            ro6.j(builderB, this.G);
            ro6.l(builderB, this.H);
            ro6.m(builderB, this.I);
            ro6.k(builderB, this.J);
            so6.b(builderB, this.K);
            mediaDescriptionA = ro6.a(builderB);
            this.L = mediaDescriptionA;
        }
        mediaDescriptionA.writeToParcel(parcel, i);
    }
}
