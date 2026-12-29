package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qy3 extends l3 {
    public static final Parcelable.Creator<qy3> CREATOR = new zzb(25);
    public final String D;
    public final int E;
    public final long F;
    public final boolean G;

    public qy3(String str, int i, long j, boolean z) {
        this.D = str;
        this.E = i;
        this.F = j;
        this.G = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qy3) {
            qy3 qy3Var = (qy3) obj;
            if (Objects.equals(this.D, qy3Var.D) && f() == qy3Var.f() && this.G == qy3Var.G) {
                return true;
            }
        }
        return false;
    }

    public final long f() {
        long j = this.F;
        return j == -1 ? this.E : j;
    }

    public final int hashCode() {
        return Objects.hash(this.D, Long.valueOf(f()), Boolean.valueOf(this.G));
    }

    public final String toString() {
        i95 i95Var = new i95(this, (byte) 11);
        i95Var.H(this.D, MediationMetaData.KEY_NAME);
        i95Var.H(Long.valueOf(f()), MediationMetaData.KEY_VERSION);
        i95Var.H(Boolean.valueOf(this.G), "is_fully_rolled_out");
        return i95Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.Z(parcel, 1, this.D);
        od7.S(parcel, 2, this.E);
        od7.W(parcel, 3, f());
        od7.L(parcel, 4, this.G);
        od7.h0(parcel, iD0);
    }
}
