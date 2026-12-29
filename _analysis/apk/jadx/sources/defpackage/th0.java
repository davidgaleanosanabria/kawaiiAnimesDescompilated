package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class th0 extends l3 {
    public static final Parcelable.Creator<th0> CREATOR = new adc(12);
    public final String D;
    public final String E;
    public final ArrayList F;
    public final String G;
    public final Uri H;
    public final String I;
    public final String J;
    public final Boolean K;
    public final Boolean L;
    public final int M;

    public th0(String str, String str2, ArrayList arrayList, String str3, Uri uri, String str4, String str5, Boolean bool, Boolean bool2, int i) {
        this.D = str;
        this.E = str2;
        this.F = arrayList;
        this.G = str3;
        this.H = uri;
        this.I = str4;
        this.J = str5;
        this.K = bool;
        this.L = bool2;
        this.M = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof th0)) {
            return false;
        }
        th0 th0Var = (th0) obj;
        return bn1.c(this.D, th0Var.D) && bn1.c(this.E, th0Var.E) && bn1.c(this.F, th0Var.F) && bn1.c(this.G, th0Var.G) && bn1.c(this.H, th0Var.H) && bn1.c(this.I, th0Var.I) && bn1.c(this.J, th0Var.J) && this.M == th0Var.M;
    }

    public final int hashCode() {
        return Objects.hash(this.D, this.E, this.F, this.G, this.H, this.I, Integer.valueOf(this.M));
    }

    public final String toString() {
        ArrayList arrayList = this.F;
        int size = arrayList == null ? 0 : arrayList.size();
        String strValueOf = String.valueOf(this.H);
        String str = this.D;
        int length = String.valueOf(str).length();
        String str2 = this.E;
        int length2 = String.valueOf(str2).length() + length + 23;
        int length3 = String.valueOf(size).length();
        String str3 = this.G;
        int length4 = String.valueOf(str3).length() + length2 + 20 + length3 + 23 + 22;
        int length5 = strValueOf.length();
        String str4 = this.I;
        int i = length4 + length5 + 11;
        int length6 = String.valueOf(str4).length();
        String str5 = this.J;
        StringBuilder sb = new StringBuilder(i + length6 + 8 + String.valueOf(str5).length());
        rz1.z(sb, "applicationId: ", str, ", name: ", str2);
        sb.append(", namespaces.count: ");
        sb.append(size);
        sb.append(", senderAppIdentifier: ");
        sb.append(str3);
        rz1.z(sb, ", senderAppLaunchUrl: ", strValueOf, ", iconUrl: ", str4);
        return rz1.o(sb, ", type: ", str5);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.Z(parcel, 2, this.D);
        od7.Z(parcel, 3, this.E);
        od7.a0(parcel, 5, Collections.unmodifiableList(this.F));
        od7.Z(parcel, 6, this.G);
        od7.Y(parcel, 7, this.H, i);
        od7.Z(parcel, 8, this.I);
        od7.Z(parcel, 9, this.J);
        od7.M(parcel, 10, this.K);
        od7.M(parcel, 11, this.L);
        od7.S(parcel, 12, this.M);
        od7.h0(parcel, iD0);
    }
}
