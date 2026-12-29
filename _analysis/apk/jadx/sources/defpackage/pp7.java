package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pp7 extends p1a implements Parcelable, z17, sv9 {
    public static final Parcelable.Creator<pp7> CREATOR = new m1c(16);
    public qv9 E;

    public pp7(int i) {
        iv9 iv9VarH = nv9.h();
        qv9 qv9Var = new qv9(iv9VarH.g(), i);
        if (!(iv9VarH instanceof gk4)) {
            qv9Var.b = new qv9(1L, i);
        }
        this.E = qv9Var;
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
        if (((qv9) q1aVar2).c == ((qv9) q1aVar3).c) {
            return q1aVar2;
        }
        return null;
    }

    public final int g() {
        return ((qv9) nv9.s(this.E, this)).c;
    }

    @Override // defpackage.o1a
    public final void h(q1a q1aVar) {
        this.E = (qv9) q1aVar;
    }

    public final void i(int i) {
        iv9 iv9VarH;
        qv9 qv9Var = (qv9) nv9.g(this.E, this);
        if (qv9Var.c != i) {
            qv9 qv9Var2 = this.E;
            synchronized (nv9.d) {
                iv9VarH = nv9.h();
                ((qv9) nv9.n(qv9Var2, this, iv9VarH, qv9Var)).c = i;
            }
            nv9.l(iv9VarH, this);
        }
    }

    public final String toString() {
        return ll7.i(((qv9) nv9.g(this.E, this)).c, hashCode(), "MutableIntState(value=", ")@");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(g());
    }
}
