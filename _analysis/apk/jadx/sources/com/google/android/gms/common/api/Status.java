package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.adc;
import defpackage.bg2;
import defpackage.i95;
import defpackage.l3;
import defpackage.od7;
import defpackage.rz1;
import defpackage.vw8;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends l3 implements vw8, ReflectedParcelable {
    public final int D;
    public final String E;
    public final PendingIntent F;
    public final bg2 G;
    public static final Status H = new Status(0, null, null, null);
    public static final Status I = new Status(15, null, null, null);
    public static final Status J = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new adc(19);

    public Status(int i, String str, PendingIntent pendingIntent, bg2 bg2Var) {
        this.D = i;
        this.E = str;
        this.F = pendingIntent;
        this.G = bg2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.D == status.D && Objects.equals(this.E, status.E) && Objects.equals(this.F, status.F) && Objects.equals(this.G, status.G);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.D), this.E, this.F, this.G);
    }

    public final String toString() {
        i95 i95Var = new i95(this, (byte) 11);
        String strN = this.E;
        if (strN == null) {
            int i = this.D;
            switch (i) {
                case -1:
                    strN = "SUCCESS_CACHE";
                    break;
                case 0:
                    strN = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strN = rz1.n(new StringBuilder(String.valueOf(i).length() + 21), "unknown status code: ", i);
                    break;
                case 2:
                    strN = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strN = "SERVICE_DISABLED";
                    break;
                case 4:
                    strN = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strN = "INVALID_ACCOUNT";
                    break;
                case 6:
                    strN = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    strN = "NETWORK_ERROR";
                    break;
                case 8:
                    strN = "INTERNAL_ERROR";
                    break;
                case 10:
                    strN = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strN = "ERROR";
                    break;
                case 14:
                    strN = "INTERRUPTED";
                    break;
                case 15:
                    strN = "TIMEOUT";
                    break;
                case 16:
                    strN = "CANCELED";
                    break;
                case 17:
                    strN = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strN = "DEAD_CLIENT";
                    break;
                case 19:
                    strN = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strN = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strN = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strN = "RECONNECTION_TIMED_OUT";
                    break;
                case 23:
                    strN = "RATE_LIMIT_EXCEEDED";
                    break;
            }
        }
        i95Var.H(strN, "statusCode");
        i95Var.H(this.F, "resolution");
        return i95Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.S(parcel, 1, this.D);
        od7.Z(parcel, 2, this.E);
        od7.Y(parcel, 3, this.F, i);
        od7.Y(parcel, 4, this.G, i);
        od7.h0(parcel, iD0);
    }

    @Override // defpackage.vw8
    public final Status e() {
        return this;
    }
}
