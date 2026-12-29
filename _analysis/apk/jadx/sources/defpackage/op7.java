package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class op7 extends p1a implements Parcelable, u17, sv9 {
    public static final Parcelable.Creator<op7> CREATOR = new m1c(15);
    public pv9 E;

    public op7(float f) {
        iv9 iv9VarH = nv9.h();
        pv9 pv9Var = new pv9(f, iv9VarH.g());
        if (!(iv9VarH instanceof gk4)) {
            pv9Var.b = new pv9(f, 1L);
        }
        this.E = pv9Var;
    }

    @Override // defpackage.sv9
    public final uv9 c() {
        return zf7.I;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.o1a
    public final q1a e() {
        return this.E;
    }

    @Override // defpackage.o1a
    public final q1a f(q1a q1aVar, q1a q1aVar2, q1a q1aVar3) {
        if (((pv9) q1aVar2).c == ((pv9) q1aVar3).c) {
            return q1aVar2;
        }
        return null;
    }

    public final float g() {
        return ((pv9) nv9.s(this.E, this)).c;
    }

    @Override // defpackage.o1a
    public final void h(q1a q1aVar) {
        this.E = (pv9) q1aVar;
    }

    public final void i(float f) {
        iv9 iv9VarH;
        pv9 pv9Var = (pv9) nv9.g(this.E, this);
        if (pv9Var.c == f) {
            return;
        }
        pv9 pv9Var2 = this.E;
        synchronized (nv9.d) {
            iv9VarH = nv9.h();
            ((pv9) nv9.n(pv9Var2, this, iv9VarH, pv9Var)).c = f;
        }
        nv9.l(iv9VarH, this);
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((pv9) nv9.g(this.E, this)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(g());
    }
}
