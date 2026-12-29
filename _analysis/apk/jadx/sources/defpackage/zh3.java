package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class zh3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<zh3> CREATOR = new m1c(6);
    public final yh3[] D;
    public int E;
    public final String F;
    public final int G;

    public zh3(Parcel parcel) {
        this.F = parcel.readString();
        yh3[] yh3VarArr = (yh3[]) parcel.createTypedArray(yh3.CREATOR);
        String str = iib.a;
        this.D = yh3VarArr;
        this.G = yh3VarArr.length;
    }

    public final zh3 a(String str) {
        return Objects.equals(this.F, str) ? this : new zh3(str, false, this.D);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        yh3 yh3Var = (yh3) obj;
        yh3 yh3Var2 = (yh3) obj2;
        UUID uuid = be1.a;
        if (uuid.equals(yh3Var.E)) {
            return uuid.equals(yh3Var2.E) ? 0 : 1;
        }
        return yh3Var.E.compareTo(yh3Var2.E);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zh3.class == obj.getClass()) {
            zh3 zh3Var = (zh3) obj;
            if (Objects.equals(this.F, zh3Var.F) && Arrays.equals(this.D, zh3Var.D)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.E;
        if (i != 0) {
            return i;
        }
        String str = this.F;
        int iHashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.D);
        this.E = iHashCode;
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.F);
        parcel.writeTypedArray(this.D, 0);
    }

    public zh3(String str, boolean z, yh3... yh3VarArr) {
        this.F = str;
        yh3VarArr = z ? (yh3[]) yh3VarArr.clone() : yh3VarArr;
        this.D = yh3VarArr;
        this.G = yh3VarArr.length;
        Arrays.sort(yh3VarArr, this);
    }
}
