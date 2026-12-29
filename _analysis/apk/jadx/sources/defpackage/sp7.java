package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sp7 extends p1a implements Parcelable, sv9 {
    public static final Parcelable.Creator<sp7> CREATOR = new rp7(0);
    public final uv9 E;
    public tv9 F;

    public sp7(Object obj, uv9 uv9Var) {
        this.E = uv9Var;
        iv9 iv9VarH = nv9.h();
        tv9 tv9Var = new tv9(obj, iv9VarH.g());
        if (!(iv9VarH instanceof gk4)) {
            tv9Var.b = new tv9(obj, 1L);
        }
        this.F = tv9Var;
    }

    @Override // defpackage.sv9
    public final uv9 c() {
        return this.E;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.o1a
    public final q1a e() {
        return this.F;
    }

    @Override // defpackage.o1a
    public final q1a f(q1a q1aVar, q1a q1aVar2, q1a q1aVar3) {
        if (this.E.l(((tv9) q1aVar2).c, ((tv9) q1aVar3).c)) {
            return q1aVar2;
        }
        return null;
    }

    @Override // defpackage.x0a
    public final Object getValue() {
        return ((tv9) nv9.s(this.F, this)).c;
    }

    @Override // defpackage.o1a
    public final void h(q1a q1aVar) {
        this.F = (tv9) q1aVar;
    }

    @Override // defpackage.h37
    public final void setValue(Object obj) {
        iv9 iv9VarH;
        tv9 tv9Var = (tv9) nv9.g(this.F, this);
        if (this.E.l(tv9Var.c, obj)) {
            return;
        }
        tv9 tv9Var2 = this.F;
        synchronized (nv9.d) {
            iv9VarH = nv9.h();
            ((tv9) nv9.n(tv9Var2, this, iv9VarH, tv9Var)).c = obj;
        }
        nv9.l(iv9VarH, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((tv9) nv9.g(this.F, this)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        pob pobVar = pob.G;
        uv9 uv9Var = this.E;
        if (vc5.c(uv9Var, pobVar)) {
            i2 = 0;
        } else if (vc5.c(uv9Var, zf7.I)) {
            i2 = 1;
        } else {
            if (!vc5.c(uv9Var, bg7.G)) {
                fi3.n("Only known types of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
