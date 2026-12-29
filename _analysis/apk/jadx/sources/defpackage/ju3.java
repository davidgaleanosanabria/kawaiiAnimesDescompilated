package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ju3 {
    public static final ku3 a;
    public static final ku3 b;

    static {
        LinkedHashMap linkedHashMap = null;
        xx3 xx3Var = null;
        sr9 sr9Var = null;
        so1 so1Var = null;
        w59 w59Var = null;
        wkb wkbVar = null;
        a = new ku3(new xn3(xx3Var, sr9Var, so1Var, w59Var, wkbVar, linkedHashMap, 127));
        b = new ku3(new xn3(xx3Var, sr9Var, so1Var, w59Var, wkbVar, linkedHashMap, 95));
    }

    public final ju3 a(ju3 ju3Var) {
        ku3 ku3Var = a;
        if (equals(ku3Var)) {
            return ju3Var;
        }
        if (vc5.c(ju3Var, ku3Var)) {
            return this;
        }
        xx3 xx3Var = ((ku3) ju3Var).c.a;
        if (xx3Var == null) {
            xx3Var = ((ku3) this).c.a;
        }
        xn3 xn3Var = ((ku3) ju3Var).c;
        sr9 sr9Var = xn3Var.b;
        if (sr9Var == null) {
            sr9Var = ((ku3) this).c.b;
        }
        so1 so1Var = xn3Var.c;
        if (so1Var == null) {
            so1Var = ((ku3) this).c.c;
        }
        w59 w59Var = xn3Var.d;
        if (w59Var == null) {
            w59Var = ((ku3) this).c.d;
        }
        wkb wkbVar = xn3Var.e;
        if (wkbVar == null) {
            wkbVar = ((ku3) this).c.e;
        }
        return new ku3(new xn3(xx3Var, sr9Var, so1Var, w59Var, wkbVar, xn3Var.f || ((ku3) this).c.f, pl6.X0(((ku3) this).c.g, xn3Var.g)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ju3) && ((ku3) ((ju3) obj)).c.equals(((ku3) this).c);
    }

    public final int hashCode() {
        return ((ku3) this).c.hashCode();
    }

    public final String toString() {
        if (equals(a)) {
            return "ExitTransition.None";
        }
        if (equals(b)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        xn3 xn3Var = ((ku3) this).c;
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
        boolean z = xn3Var.f;
        StringBuilder sbS = rz1.s("ExitTransition:  Fade - ", string, ",  Slide - ", string2, ",  Shrink - ");
        rz1.z(sbS, string3, ",  Scale - ", string4, ",  Veil - ");
        sbS.append(string5);
        sbS.append(",  KeepUntilTransitionsFinished - ");
        sbS.append(z);
        return sbS.toString();
    }
}
