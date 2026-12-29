package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class io3 {
    public static final jo3 a = new jo3(new xn3((xx3) null, (sr9) null, (so1) null, (w59) null, (wkb) null, (LinkedHashMap) null, 127));

    public final io3 a(io3 io3Var) {
        jo3 jo3Var = a;
        if (equals(jo3Var)) {
            return io3Var;
        }
        if (vc5.c(io3Var, jo3Var)) {
            return this;
        }
        xx3 xx3Var = ((jo3) io3Var).b.a;
        if (xx3Var == null) {
            xx3Var = ((jo3) this).b.a;
        }
        xn3 xn3Var = ((jo3) io3Var).b;
        sr9 sr9Var = xn3Var.b;
        if (sr9Var == null) {
            sr9Var = ((jo3) this).b.b;
        }
        so1 so1Var = xn3Var.c;
        if (so1Var == null) {
            so1Var = ((jo3) this).b.c;
        }
        w59 w59Var = xn3Var.d;
        if (w59Var == null) {
            w59Var = ((jo3) this).b.d;
        }
        wkb wkbVar = xn3Var.e;
        if (wkbVar == null) {
            wkbVar = ((jo3) this).b.e;
        }
        return new jo3(new xn3(xx3Var, sr9Var, so1Var, w59Var, wkbVar, pl6.X0(((jo3) this).b.g, xn3Var.g), 32));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof io3) && ((jo3) ((io3) obj)).b.equals(((jo3) this).b);
    }

    public final int hashCode() {
        return ((jo3) this).b.hashCode();
    }

    public final String toString() {
        if (equals(a)) {
            return "EnterTransition.None";
        }
        xn3 xn3Var = ((jo3) this).b;
        xx3 xx3Var = xn3Var.a;
        String string = xx3Var != null ? xx3Var.toString() : null;
        sr9 sr9Var = xn3Var.b;
        String string2 = sr9Var != null ? sr9Var.toString() : null;
        so1 so1Var = xn3Var.c;
        String string3 = so1Var != null ? so1Var.toString() : null;
        w59 w59Var = xn3Var.d;
        String string4 = w59Var != null ? w59Var.toString() : null;
        wkb wkbVar = xn3Var.e;
        String string5 = wkbVar != null ? wkbVar.toString() : null;
        StringBuilder sbS = rz1.s("EnterTransition: Fade - ", string, ", Slide - ", string2, ", Shrink - ");
        rz1.z(sbS, string3, ", Scale - ", string4, ", Veil - ");
        sbS.append(string5);
        return sbS.toString();
    }
}
