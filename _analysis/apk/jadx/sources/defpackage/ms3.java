package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class ms3 extends os3 {
    public final int a;
    public final int b;
    public final /* synthetic */ byte c;

    public ms3(int i, int i2, byte b) {
        this.c = b;
        this.a = i;
        this.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a4 A[RETURN] */
    @Override // defpackage.os3
    public final boolean b(uk3 uk3Var, uk3 uk3Var2) {
        int iU;
        uk3 uk3Var3;
        uk3 uk3Var4 = uk3Var2.D;
        if (uk3Var4 == null) {
            uk3Var4 = null;
        }
        if (uk3Var4 != null && !(uk3Var4 instanceof ka3)) {
            switch (this.c) {
                case 0:
                    iU = uk3Var2.U() + 1;
                    break;
                case 1:
                    uk3 uk3Var5 = uk3Var2.D;
                    if ((uk3Var5 != null ? uk3Var5 : null) == null) {
                        iU = 0;
                    } else {
                        uk3Var3 = uk3Var5 != null ? uk3Var5 : null;
                        uk3Var3.getClass();
                        iU = (uk3Var3.l() == 0 ? 0 : uk3Var3.Q().size()) - uk3Var2.U();
                    }
                    break;
                case 2:
                    uk3 uk3Var6 = uk3Var2.D;
                    if ((uk3Var6 != null ? uk3Var6 : null) != null) {
                        int i = 0;
                        for (uk3 uk3VarA = uk3Var2; uk3VarA != null; uk3VarA = uk3VarA.A()) {
                            if (vc5.c(uk3VarA.H.b, uk3Var2.H.b)) {
                                i++;
                            }
                        }
                        iU = i;
                    } else {
                        iU = 0;
                    }
                    break;
                default:
                    uk3 uk3Var7 = uk3Var2.D;
                    uk3Var3 = uk3Var7 != null ? uk3Var7 : null;
                    if (uk3Var3 != null) {
                        int iL = uk3Var3.l();
                        iU = 0;
                        for (int i2 = 0; i2 < iL; i2++) {
                            ac7 ac7Var = (ac7) ((sk3) uk3Var3.u()).get(i2);
                            if (vc5.c(ac7Var.E(), uk3Var2.H.b)) {
                                iU++;
                            }
                            if (ac7Var == uk3Var2) {
                            }
                        }
                    } else {
                        iU = 0;
                    }
                    break;
            }
            int i3 = this.a;
            int i4 = this.b;
            if (i3 != 0) {
                int i5 = iU - i4;
                if (i5 * i3 >= 0 && i5 % i3 == 0) {
                    return true;
                }
            } else if (iU == i4) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        String str;
        switch (this.c) {
            case 0:
                str = "nth-child";
                break;
            case 1:
                str = "nth-last-child";
                break;
            case 2:
                str = "nth-last-of-type";
                break;
            default:
                str = "nth-of-type";
                break;
        }
        int i = this.a;
        int i2 = this.b;
        if (i == 0) {
            return ":" + str + "(" + i2 + ")";
        }
        if (i2 == 0) {
            return ":" + str + "(" + i + "n)";
        }
        String strG = i2 >= 0 ? dl4.g(i2, "+") : String.valueOf(i2);
        StringBuilder sb = new StringBuilder(":");
        sb.append(str);
        sb.append("(");
        sb.append(i);
        sb.append("n");
        return rz1.o(sb, strG, ")");
    }
}
