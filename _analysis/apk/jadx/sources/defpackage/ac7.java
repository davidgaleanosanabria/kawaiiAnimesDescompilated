package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ac7 {
    public static final ArrayList F = new ArrayList();
    public uk3 D;
    public int E;

    public final uk3 A() {
        do {
            this = this.B();
            if (this == null) {
                return null;
            }
        } while (!(this instanceof uk3));
        return (uk3) this;
    }

    public final ac7 B() {
        uk3 uk3Var = this.D;
        if (uk3Var == null) {
            return null;
        }
        List listU = uk3Var.u();
        int iN = N() + 1;
        if (((sk3) listU).E.size() > iN) {
            return ((sk3) listU).get(iN);
        }
        return null;
    }

    public String C() {
        return "#comment";
    }

    public abstract String D();

    public String E() {
        return C();
    }

    public String F() {
        ia3 ia3Var;
        StringBuilder sbB = f5a.b();
        sbB.getClass();
        tk3 tk3Var = new tk3(sbB, (byte) 1);
        ka3 ka3VarH = H();
        if (ka3VarH == null || (ia3Var = ka3VarH.Q) == null) {
            ia3Var = new ka3("http://www.w3.org/1999/xhtml", "").Q;
        }
        ia3Var.getClass();
        (ia3Var.c ? new c98(this, tk3Var, ia3Var) : new pq7(this, tk3Var, ia3Var, (byte) 3)).E(this);
        String string = sbB.toString();
        f5a.m(sbB);
        return string;
    }

    public abstract void G(tk3 tk3Var, ia3 ia3Var);

    public final ka3 H() {
        while (this != null) {
            if (this instanceof ka3) {
                return (ka3) this;
            }
            this = this.D;
        }
        return null;
    }

    public uk3 I() {
        uk3 uk3Var = this.D;
        if (uk3Var != null) {
            return uk3Var;
        }
        return null;
    }

    public final ac7 J() {
        if (this.D == null || N() <= 0) {
            return null;
        }
        uk3 uk3Var = this.D;
        uk3Var.getClass();
        return ((sk3) uk3Var.u()).get(this.E - 1);
    }

    public final void K() {
        uk3 uk3Var = this.D;
        if (uk3Var != null) {
            uk3Var.L(this);
        }
    }

    public void L(ac7 ac7Var) {
        ac7Var.getClass();
        if (ac7Var.D != this) {
            rj6.n("Must be true");
            return;
        }
        uk3 uk3Var = (uk3) this;
        if (uk3Var.J.D) {
            ((sk3) uk3Var.u()).remove(ac7Var.E);
        } else {
            ((sk3) uk3Var.u()).remove(ac7Var);
        }
        uk3Var.J.D = false;
        ac7Var.D = null;
    }

    public final void M(ac7 ac7Var) {
        uk3 uk3Var = this.D;
        if (uk3Var == null) {
            uk3Var = ac7Var.D;
            this.D = uk3Var;
        }
        uk3Var.getClass();
        if (this.D != uk3Var) {
            rj6.n("Must be true");
            return;
        }
        if (this == ac7Var) {
            return;
        }
        uk3 uk3Var2 = ac7Var.D;
        if (uk3Var2 != null) {
            uk3Var2.L(ac7Var);
        }
        int iN = N();
        ((sk3) uk3Var.u()).set(iN, ac7Var);
        ac7Var.D = uk3Var;
        ac7Var.E = iN;
        this.D = null;
        uk3Var.J.F++;
    }

    public final int N() {
        sk3 sk3Var;
        uk3 uk3Var = this.D;
        if (uk3Var != null && !uk3Var.J.D) {
            uk3Var.getClass();
            int size = uk3Var.J.E.size();
            int i = 0;
            while (true) {
                sk3Var = uk3Var.J;
                if (i >= size) {
                    break;
                }
                sk3Var.get(i).E = i;
                i++;
            }
            sk3Var.D = true;
        }
        return this.E;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c4 A[PHI: r17
  0x00c4: PHI (r17v6 java.lang.Integer) = (r17v5 java.lang.Integer), (r17v8 java.lang.Integer), (r17v10 java.lang.Integer) binds: [B:36:0x00a6, B:40:0x00b4, B:44:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    public String e(String str) {
        String strSubstring;
        String str2;
        int iIntValue;
        String strSubstring2;
        String strSubstring3;
        if (str.length() == 0) {
            rj6.n("String must not be empty");
            return null;
        }
        if (y() && h().s(str)) {
            String[] strArr = f5a.a;
            String strJ = j();
            String strN = h().n(str);
            zq8 zq8Var = f5a.b;
            String strH = zq8Var.h(strJ, "");
            String strH2 = zq8Var.h(strN, "");
            if (strH2.length() == 0) {
                return strH;
            }
            int i = 0;
            if (strH2.length() > 2 && r5a.G0(strH2, ":", false)) {
                return strH2;
            }
            if (strH.length() > 2 && r5a.G0(strH, ":", false)) {
                int iR0 = r5a.R0(strH, ":", 0, false, 6);
                if (iR0 != -1) {
                    str2 = r5a.R0(strH, "://", 0, false, 6) != -1 ? "//" : r5a.R0(strH, ":/", 0, false, 6) != -1 ? "/" : "";
                    strSubstring = strH.substring(0, iR0);
                    strH = strH.substring(str2.length() + iR0 + 1);
                } else {
                    strSubstring = "https";
                    str2 = "//";
                }
                if (str2.equals("/")) {
                    iIntValue = -1;
                } else {
                    int iQ0 = r5a.Q0(strH, '/', 0, 6);
                    Integer numValueOf = Integer.valueOf(iQ0);
                    if (iQ0 == -1) {
                        numValueOf = null;
                    }
                    if (numValueOf == null) {
                        int iQ1 = r5a.Q0(strH, '?', 0, 6);
                        numValueOf = Integer.valueOf(iQ1);
                        if (iQ1 == -1) {
                            numValueOf = null;
                        }
                        if (numValueOf == null) {
                            int iQ2 = r5a.Q0(strH, '#', 0, 6);
                            numValueOf = Integer.valueOf(iQ2);
                            if (iQ2 == -1) {
                                numValueOf = null;
                            }
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                iIntValue = strH.length();
                            }
                        } else {
                            iIntValue = numValueOf.intValue();
                        }
                    } else {
                        iIntValue = numValueOf.intValue();
                    }
                }
                if (iIntValue != -1) {
                    strSubstring2 = strH.substring(0, iIntValue);
                    strH = strH.substring(iIntValue);
                } else {
                    strSubstring2 = null;
                }
                int iT0 = r5a.T0(strH, new char[]{'?', '#'}, 0, 6);
                Integer numValueOf2 = Integer.valueOf(iT0);
                if (iT0 == -1) {
                    numValueOf2 = null;
                }
                String strSubstring4 = strH.substring(0, numValueOf2 != null ? numValueOf2.intValue() : strH.length());
                int iQ3 = r5a.Q0(strH, '?', 0, 6);
                Integer numValueOf3 = Integer.valueOf(iQ3);
                if (iQ3 == -1) {
                    numValueOf3 = null;
                }
                int iIntValue2 = numValueOf3 != null ? numValueOf3.intValue() : strH.length();
                int iQ4 = r5a.Q0(strH, '#', 0, 6);
                Integer numValueOf4 = Integer.valueOf(iQ4);
                if (iQ4 == -1) {
                    numValueOf4 = null;
                }
                int iIntValue3 = numValueOf4 != null ? numValueOf4.intValue() : strH.length();
                String strSubstring5 = iIntValue2 != strH.length() ? strH.substring(iIntValue2, iIntValue3) : null;
                if (iIntValue3 != strH.length()) {
                    strH.substring(iIntValue3);
                }
                String str3 = strSubstring2 == null ? "" : strSubstring2;
                if (y5a.B0(strH2, "//", false)) {
                    return dl4.n(strSubstring, ":", strH2);
                }
                if (y5a.B0(strH2, "?", false)) {
                    StringBuilder sbS = rz1.s(strSubstring, ":", str2, str3, strSubstring4);
                    sbS.append(strH2);
                    return sbS.toString();
                }
                if (y5a.B0(strH2, "#", false)) {
                    return rz1.o(rz1.s(strSubstring, ":", str2, str3, strSubstring4), strSubstring5 != null ? strSubstring5 : "", strH2);
                }
                if (!y5a.B0(strH2, "/", false)) {
                    int iQ5 = r5a.Q0(strSubstring4, '?', 0, 6);
                    int iQ6 = r5a.Q0(strSubstring4, '#', 0, 6);
                    if (iQ5 != -1) {
                        strSubstring4 = strSubstring4.substring(0, iQ5);
                    } else if (iQ6 != -1) {
                        strSubstring4 = strSubstring4.substring(0, iQ6);
                    }
                    if (!y5a.t0(strSubstring4, "/", false)) {
                        strSubstring4 = strSubstring4.substring(0, r5a.X0(strSubstring4, '/', 0, 6) + 1);
                    }
                    strH2 = strSubstring4.concat(strH2);
                }
                int iR1 = r5a.R0(strH2, "?", 0, false, 6);
                int iR2 = r5a.R0(strH2, "#", 0, false, 6);
                if (iR1 != -1 && iR2 != -1) {
                    iR1 = Math.min(iR1, iR2);
                } else if (iR2 != -1) {
                    iR1 = iR2;
                }
                if (iR1 != -1) {
                    strSubstring3 = strH2.substring(iR1);
                    strH2 = strH2.substring(0, iR1);
                } else {
                    strSubstring3 = null;
                }
                boolean z = str3.length() > 0;
                ArrayList arrayList = new ArrayList(r5a.j1(strH2, new String[]{"/"}, 6));
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        vec.V();
                        throw null;
                    }
                    String str4 = (String) obj;
                    if (str4.length() == 0 || str4.equals(".")) {
                        if (i == arrayList.size() - 1) {
                            arrayList2.add("");
                        }
                    } else if (!str4.equals("..")) {
                        arrayList2.add(str4);
                    } else if (!arrayList2.isEmpty()) {
                        arrayList2.remove(arrayList2.size() - 1);
                    }
                    i = i2;
                }
                String strConcat = (z ? "/" : "").concat(e02.z0(arrayList2, "/", null, null, null, 62));
                if (strSubstring3 != null) {
                    strConcat = strConcat.concat(strSubstring3);
                }
                return dl4.p(strSubstring, ":", str2, str3, strConcat);
            }
        }
        return "";
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public String f(String str) {
        str.getClass();
        if (!y()) {
            return "";
        }
        String strN = h().n(str);
        if (strN.length() > 0) {
            return strN;
        }
        return y5a.B0(str, "abs:", false) ? e(str.substring(4)) : "";
    }

    public abstract rm0 h();

    public String j() {
        uk3 uk3Var = this.D;
        if (uk3Var == null) {
            return "";
        }
        uk3Var.getClass();
        return uk3Var.j();
    }

    public int l() {
        return 0;
    }

    @Override // 
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ac7 clone() {
        ac7 ac7VarS = s(null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(ac7VarS);
        while (!arrayList.isEmpty()) {
            ac7 ac7Var = (ac7) arrayList.remove(0);
            int iL = ac7Var.l();
            for (int i = 0; i < iL; i++) {
                List listU = ac7Var.u();
                ac7 ac7VarS2 = ((ac7) listU.get(i)).s(ac7Var);
                listU.set(i, ac7VarS2);
                arrayList.add(ac7VarS2);
            }
        }
        return ac7VarS;
    }

    public abstract ac7 q();

    public ac7 s(ac7 ac7Var) {
        ka3 ka3VarH;
        ac7 ac7VarQ = q();
        ac7VarQ.D = ac7Var instanceof uk3 ? (uk3) ac7Var : null;
        ac7VarQ.E = ac7Var == null ? 0 : N();
        if (ac7Var == null && !(this instanceof ka3) && (ka3VarH = H()) != null) {
            ka3 ka3Var = new ka3(ka3VarH.H.c, ka3VarH.j(), ka3VarH.P);
            rm0 rm0Var = ka3VarH.K;
            ka3Var.K = rm0Var != null ? rm0Var.clone() : null;
            ka3Var.Q = ka3VarH.Q.clone();
            ac7VarQ.D = ka3Var;
            sk3 sk3Var = (sk3) ka3Var.u();
            sk3Var.getClass();
            sk3Var.F++;
            sk3Var.E.add(ac7VarQ);
        }
        return ac7VarQ;
    }

    public String toString() {
        return F();
    }

    public List u() {
        return F;
    }

    public final ac7 w() {
        if (l() == 0) {
            return null;
        }
        return ((sk3) u()).get(0);
    }

    public final boolean x(String str) {
        str.getClass();
        if (!y()) {
            return false;
        }
        if (y5a.B0(str, "abs:", false)) {
            String strSubstring = str.substring(4);
            if (h().s(strSubstring) && e(strSubstring).length() > 0) {
                return true;
            }
        }
        return h().s(str);
    }

    public abstract boolean y();

    public final boolean z(String str) {
        return vc5.c(E(), str);
    }
}
