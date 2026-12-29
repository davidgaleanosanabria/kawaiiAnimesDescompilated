package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class m39 implements os8 {
    public k59 D;
    public t39 E;
    public String F;
    public Object G;
    public Object[] H;
    public s39 I;
    public final m97 J = new m97(this, 23);

    public m39(k59 k59Var, t39 t39Var, String str, Object obj, Object[] objArr) {
        this.D = k59Var;
        this.E = t39Var;
        this.F = str;
        this.G = obj;
        this.H = objArr;
    }

    @Override // defpackage.os8
    public final void a() {
        s39 s39Var = this.I;
        if (s39Var != null) {
            ((b68) s39Var).w();
        }
    }

    public final void b() throws NoSuchMethodException, ClassNotFoundException, IOException {
        String strA;
        t39 t39Var = this.E;
        s39 s39Var = this.I;
        if (s39Var != null) {
            nb9.j("entry(", s39Var, ") is not null");
            return;
        }
        if (t39Var != null) {
            m97 m97Var = this.J;
            Object objInvoke = m97Var.invoke();
            if (objInvoke == null || t39Var.c(objInvoke)) {
                this.I = t39Var.a(this.F, m97Var);
                return;
            }
            if (objInvoke instanceof sv9) {
                sv9 sv9Var = (sv9) objInvoke;
                if (sv9Var.c() == pob.G || sv9Var.c() == zf7.I || sv9Var.c() == bg7.G) {
                    strA = "MutableState containing " + sv9Var.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strA = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strA = qs8.a(objInvoke);
            }
            throw new IllegalArgumentException(strA);
        }
    }

    @Override // defpackage.os8
    public final void c() {
        s39 s39Var = this.I;
        if (s39Var != null) {
            ((b68) s39Var).w();
        }
    }

    @Override // defpackage.os8
    public final void f() throws NoSuchMethodException, ClassNotFoundException, IOException {
        b();
    }
}
