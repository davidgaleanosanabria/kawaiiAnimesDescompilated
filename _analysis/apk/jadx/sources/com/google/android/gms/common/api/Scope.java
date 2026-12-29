package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.adc;
import defpackage.c6c;
import defpackage.l3;
import defpackage.od7;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class Scope extends l3 implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new adc(11);
    public final int D;
    public final String E;

    public Scope(int i, String str) {
        c6c.j(str, "scopeUri must not be null or empty");
        this.D = i;
        this.E = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.E.equals(((Scope) obj).E);
    }

    public final int hashCode() {
        return this.E.hashCode();
    }

    public final String toString() {
        return this.E;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iD0 = od7.d0(parcel, 20293);
        od7.S(parcel, 1, this.D);
        od7.Z(parcel, 2, this.E);
        od7.h0(parcel, iD0);
    }
}
