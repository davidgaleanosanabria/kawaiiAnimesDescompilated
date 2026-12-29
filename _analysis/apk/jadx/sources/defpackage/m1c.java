package defpackage;

import android.accounts.Account;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import defpackage.m1c;
import defpackage.s1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class m1c implements Parcelable.Creator {
    public static final m1c b = new m1c(0);
    public final /* synthetic */ byte a;

    public /* synthetic */ m1c(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        boolean zL = false;
        int iQ = 0;
        int iQ2 = 0;
        int iQ3 = 0;
        f72 f72Var = null;
        Intent intent = null;
        ArrayList arrayListQ = null;
        i05 i05Var = null;
        Bundle bundleG = null;
        switch (this.a) {
            case 0:
                int iDataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(iDataPosition - 4);
                    return ub0.H;
                }
                int iZ = sb7.Z(parcel);
                rx9 rx9Var = null;
                while (parcel.dataPosition() < iZ) {
                    int i = parcel.readInt();
                    char c = (char) i;
                    if (c == 1) {
                        f72Var = (f72) sb7.m(parcel, i, f72.CREATOR);
                    } else if (c == 2) {
                        zL = sb7.L(parcel, i);
                    } else if (c != 3) {
                        sb7.V(parcel, i);
                    } else {
                        rx9Var = (rx9) sb7.m(parcel, i, rx9.CREATOR);
                    }
                }
                sb7.t(parcel, iZ);
                return new ub0(f72Var, zL, rx9Var);
            case 1:
                parcel.getClass();
                return new l6(parcel.readInt(), parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null);
            case 2:
                return new aw2(parcel.readInt());
            case 3:
                return new ic3(parcel);
            case 4:
                return new gc3(parcel);
            case 5:
                return new hc3(parcel);
            case 6:
                return new zh3(parcel);
            case 7:
                return new yh3(parcel);
            case 8:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new wa5((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 9:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new m1c(9);
                    public final int D;
                    public final MediaDescriptionCompat E;

                    {
                        this.D = parcel.readInt();
                        this.E = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.D + ", mDescription=" + this.E + s1.END_OBJ;
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i2) {
                        parcel2.writeInt(this.D);
                        this.E.writeToParcel(parcel2, i2);
                    }
                };
            case 10:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                String strG = ro6.g(mediaDescription);
                CharSequence charSequenceI = ro6.i(mediaDescription);
                CharSequence charSequenceH = ro6.h(mediaDescription);
                CharSequence charSequenceC = ro6.c(mediaDescription);
                Bitmap bitmapE = ro6.e(mediaDescription);
                Uri uriF = ro6.f(mediaDescription);
                Bundle bundleD = ro6.d(mediaDescription);
                if (bundleD != null) {
                    jr6.r(bundleD);
                    try {
                        bundleD.isEmpty();
                    } catch (BadParcelableException unused) {
                        bundleD = null;
                    }
                    break;
                }
                Uri uriA = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
                if (uriA == null) {
                    bundle = bundleD;
                } else if (bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleD.size() == 2) {
                    bundle = null;
                } else {
                    bundleD.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle = bundleD;
                }
                if (uriA == null) {
                    uriA = so6.a(mediaDescription);
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(strG, charSequenceI, charSequenceH, charSequenceC, bitmapE, uriF, bundle, uriA);
                mediaDescriptionCompat.L = mediaDescription;
                return mediaDescriptionCompat;
            case 11:
                return new MediaMetadataCompat(parcel);
            case 12:
                return new MediaSessionCompat$QueueItem(parcel);
            case 13:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 14:
                return new ParcelImpl(parcel);
            case 15:
                return new op7(parcel.readFloat());
            case 16:
                return new pp7(parcel.readInt());
            case 17:
                return new qp7(parcel.readLong());
            case 18:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.D = parcel.readInt();
                parcelableVolumeInfo.F = parcel.readInt();
                parcelableVolumeInfo.G = parcel.readInt();
                parcelableVolumeInfo.H = parcel.readInt();
                parcelableVolumeInfo.E = parcel.readInt();
                return parcelableVolumeInfo;
            case 19:
                return new PlaybackStateCompat(parcel);
            case 20:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 21:
                int iZ2 = sb7.Z(parcel);
                while (parcel.dataPosition() < iZ2) {
                    int i2 = parcel.readInt();
                    if (((char) i2) != 2) {
                        sb7.V(parcel, i2);
                    } else {
                        bundleG = sb7.g(parcel, i2);
                    }
                }
                sb7.t(parcel, iZ2);
                return new dt8(bundleG);
            case 22:
                return new tu8(parcel.readInt());
            case 23:
                xw8 xw8Var = new xw8();
                IBinder strongBinder = parcel.readStrongBinder();
                int i3 = ww8.c;
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(i05.a);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof i05)) {
                        h05 h05Var = new h05();
                        h05Var.b = strongBinder;
                        i05Var = h05Var;
                    } else {
                        i05Var = (i05) iInterfaceQueryLocalInterface;
                    }
                }
                xw8Var.D = i05Var;
                return xw8Var;
            case 24:
                return new j3a(parcel);
            case 25:
                int iZ3 = sb7.Z(parcel);
                Account account = null;
                GoogleSignInAccount googleSignInAccount = null;
                int iQ4 = 0;
                while (parcel.dataPosition() < iZ3) {
                    int i4 = parcel.readInt();
                    char c2 = (char) i4;
                    if (c2 == 1) {
                        iQ3 = sb7.Q(parcel, i4);
                    } else if (c2 == 2) {
                        account = (Account) sb7.m(parcel, i4, Account.CREATOR);
                    } else if (c2 == 3) {
                        iQ4 = sb7.Q(parcel, i4);
                    } else if (c2 != 4) {
                        sb7.V(parcel, i4);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) sb7.m(parcel, i4, GoogleSignInAccount.CREATOR);
                    }
                }
                sb7.t(parcel, iZ3);
                return new kzb(iQ3, account, iQ4, googleSignInAccount);
            case 26:
                int iZ4 = sb7.Z(parcel);
                int iQ5 = 0;
                boolean zL2 = false;
                boolean zL3 = false;
                IBinder iBinderP = null;
                bg2 bg2Var = null;
                while (parcel.dataPosition() < iZ4) {
                    int i5 = parcel.readInt();
                    char c3 = (char) i5;
                    if (c3 == 1) {
                        iQ5 = sb7.Q(parcel, i5);
                    } else if (c3 == 2) {
                        iBinderP = sb7.P(parcel, i5);
                    } else if (c3 == 3) {
                        bg2Var = (bg2) sb7.m(parcel, i5, bg2.CREATOR);
                    } else if (c3 == 4) {
                        zL2 = sb7.L(parcel, i5);
                    } else if (c3 != 5) {
                        sb7.V(parcel, i5);
                    } else {
                        zL3 = sb7.L(parcel, i5);
                    }
                }
                sb7.t(parcel, iZ4);
                return new mzb(iQ5, iBinderP, bg2Var, zL2, zL3);
            case 27:
                int iZ5 = sb7.Z(parcel);
                while (parcel.dataPosition() < iZ5) {
                    int i6 = parcel.readInt();
                    char c4 = (char) i6;
                    if (c4 == 1) {
                        iQ2 = sb7.Q(parcel, i6);
                    } else if (c4 != 2) {
                        sb7.V(parcel, i6);
                    } else {
                        arrayListQ = sb7.q(parcel, i6, ov6.CREATOR);
                    }
                }
                sb7.t(parcel, iZ5);
                return new bea(iQ2, arrayListQ);
            case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                int iZ6 = sb7.Z(parcel);
                int iQ6 = 0;
                while (parcel.dataPosition() < iZ6) {
                    int i7 = parcel.readInt();
                    char c5 = (char) i7;
                    if (c5 == 1) {
                        iQ = sb7.Q(parcel, i7);
                    } else if (c5 == 2) {
                        iQ6 = sb7.Q(parcel, i7);
                    } else if (c5 != 3) {
                        sb7.V(parcel, i7);
                    } else {
                        intent = (Intent) sb7.m(parcel, i7, Intent.CREATOR);
                    }
                }
                sb7.t(parcel, iZ6);
                return new ezb(iQ, iQ6, intent);
            default:
                int iZ7 = sb7.Z(parcel);
                long jS = 0;
                String strN = null;
                String strN2 = null;
                String strN3 = null;
                String strN4 = null;
                Uri uri = null;
                String strN5 = null;
                String strN6 = null;
                ArrayList arrayListQ2 = null;
                String strN7 = null;
                String strN8 = null;
                while (parcel.dataPosition() < iZ7) {
                    int i8 = parcel.readInt();
                    switch ((char) i8) {
                        case 2:
                            strN = sb7.n(parcel, i8);
                            break;
                        case 3:
                            strN2 = sb7.n(parcel, i8);
                            break;
                        case 4:
                            strN3 = sb7.n(parcel, i8);
                            break;
                        case 5:
                            strN4 = sb7.n(parcel, i8);
                            break;
                        case 6:
                            uri = (Uri) sb7.m(parcel, i8, Uri.CREATOR);
                            break;
                        case 7:
                            strN5 = sb7.n(parcel, i8);
                            break;
                        case '\b':
                            jS = sb7.S(parcel, i8);
                            break;
                        case '\t':
                            strN6 = sb7.n(parcel, i8);
                            break;
                        case '\n':
                            arrayListQ2 = sb7.q(parcel, i8, Scope.CREATOR);
                            break;
                        case 11:
                            strN7 = sb7.n(parcel, i8);
                            break;
                        case '\f':
                            strN8 = sb7.n(parcel, i8);
                            break;
                        default:
                            sb7.V(parcel, i8);
                            break;
                    }
                }
                sb7.t(parcel, iZ7);
                return new GoogleSignInAccount(strN, strN2, strN3, strN4, uri, strN5, jS, strN6, arrayListQ2, strN7, strN8);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ub0[i];
            case 1:
                return new l6[i];
            case 2:
                return new aw2[i];
            case 3:
                return new ic3[i];
            case 4:
                return new gc3[i];
            case 5:
                return new hc3[i];
            case 6:
                return new zh3[i];
            case 7:
                return new yh3[i];
            case 8:
                return new wa5[i];
            case 9:
                return new MediaBrowserCompat$MediaItem[i];
            case 10:
                return new MediaDescriptionCompat[i];
            case 11:
                return new MediaMetadataCompat[i];
            case 12:
                return new MediaSessionCompat$QueueItem[i];
            case 13:
                return new MediaSessionCompat$Token[i];
            case 14:
                return new ParcelImpl[i];
            case 15:
                return new op7[i];
            case 16:
                return new pp7[i];
            case 17:
                return new qp7[i];
            case 18:
                return new ParcelableVolumeInfo[i];
            case 19:
                return new PlaybackStateCompat[i];
            case 20:
                return new RatingCompat[i];
            case 21:
                return new dt8[i];
            case 22:
                return new tu8[i];
            case 23:
                return new xw8[i];
            case 24:
                return new j3a[i];
            case 25:
                return new kzb[i];
            case 26:
                return new mzb[i];
            case 27:
                return new bea[i];
            case i57.RETRY_SHOW_WITH_CURRENT_ACTIVITY_FIELD_NUMBER /* 28 */:
                return new ezb[i];
            default:
                return new GoogleSignInAccount[i];
        }
    }
}
