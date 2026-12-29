package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bg2 extends l3 {
    public final int D;
    public final int E;
    public final PendingIntent F;
    public final String G;
    public final Integer H;
    public final Bundle I;
    public static final bg2 J = new bg2(0, null, null);
    public static final Parcelable.Creator<bg2> CREATOR = new zzb(11);

    public bg2(int i, int i2, PendingIntent pendingIntent, String str, Integer num, Bundle bundle) {
        this.D = i;
        this.E = i2;
        this.F = pendingIntent;
        this.G = str;
        this.H = num;
        this.I = bundle;
    }

    public static String j(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    case 26:
                        return "FEATURE_MISSING_OR_NEEDS_UPDATE";
                    default:
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bg2) {
            bg2 bg2Var = (bg2) obj;
            if (this.E == bg2Var.E && Objects.equals(this.F, bg2Var.F) && Objects.equals(this.G, bg2Var.G) && Objects.equals(this.H, bg2Var.H) && rd8.a(this.I, bg2Var.I)) {
                return true;
            }
        }
        return false;
    }

    public final PendingIntent f() {
        Bundle bundle = this.I;
        PendingIntent pendingIntent = bundle != null ? (PendingIntent) eq2.j(bundle, "pendingIntent", PendingIntent.class) : null;
        return pendingIntent == null ? this.F : pendingIntent;
    }

    public final boolean h() {
        return (this.E == 0 || f() == null) ? false : true;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.E), this.F, this.G, this.H, Boolean.valueOf(this.I != null));
    }

    public final String toString() {
        i95 i95Var = new i95(this, (byte) 11);
        i95Var.H(j(this.E), "statusCode");
        i95Var.H(this.F, "resolution");
        i95Var.H(this.G, "message");
        i95Var.H(this.H, "clientMethodKey");
        i95Var.H(this.I, "errorResolutionInfo");
        return i95Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.S(parcel, 1, this.D);
        od7.S(parcel, 2, this.E);
        od7.Y(parcel, 3, f(), i);
        od7.Z(parcel, 4, this.G);
        od7.V(parcel, 5, this.H);
        od7.N(parcel, 6, this.I);
        od7.h0(parcel, iD0);
    }

    public bg2(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str, null, null);
    }
}
