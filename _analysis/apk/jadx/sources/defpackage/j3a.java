package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class j3a implements Comparable, Parcelable {
    public static final Parcelable.Creator<j3a> CREATOR = new m1c((byte) 24);
    public final int D;
    public final int E;
    public final int F;

    static {
        String str = iib.a;
    }

    public j3a(Parcel parcel) {
        this.D = parcel.readInt();
        this.E = parcel.readInt();
        this.F = parcel.readInt();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        j3a j3aVar = (j3a) obj;
        int i = this.D - j3aVar.D;
        return (i == 0 && (i = this.E - j3aVar.E) == 0) ? this.F - j3aVar.F : i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j3a.class == obj.getClass()) {
            j3a j3aVar = (j3a) obj;
            if (this.D == j3aVar.D && this.E == j3aVar.E && this.F == j3aVar.F) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.D * 31) + this.E) * 31) + this.F;
    }

    public final String toString() {
        return this.D + "." + this.E + "." + this.F;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.D);
        parcel.writeInt(this.E);
        parcel.writeInt(this.F);
    }

    public j3a(int i, int i2, int i3) {
        this.D = i;
        this.E = i2;
        this.F = i3;
    }
}
