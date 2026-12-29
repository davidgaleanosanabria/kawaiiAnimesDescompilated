package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class apa extends qz1 {
    public final ie5 d;
    public String e;
    public boolean f;
    public rm0 g;
    public final ie5 h;
    public final ie5 i;
    public boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public apa(bpa bpaVar, wt4 wt4Var) {
        super(bpaVar);
        wt4Var.getClass();
        byte b = 28;
        boolean z = false;
        this.d = new ie5(b, z);
        this.h = new ie5(b, z);
        this.i = new ie5(b, z);
    }

    public final void n0(char c, int i, int i2) {
        this.h.d1(c);
    }

    public final void o0(char c, int i, int i2) {
        this.i.d1(c);
    }

    public final void p0(int[] iArr, int i, int i2) {
        for (int i3 : iArr) {
            ie5 ie5Var = this.i;
            StringBuilder sb = (StringBuilder) ie5Var.F;
            if (sb != null) {
                sb.appendCodePoint(i3);
            } else if (((String) ie5Var.E) != null) {
                ie5Var.k1();
                StringBuilder sb2 = (StringBuilder) ie5Var.F;
                sb2.getClass();
                sb2.appendCodePoint(i3);
            } else {
                ie5Var.E = new String(is2.D(i3));
            }
        }
    }

    public final void q0(String str) {
        str.getClass();
        String strReplace = str.replace((char) 0, (char) 65533);
        strReplace.getClass();
        ie5 ie5Var = this.d;
        ie5Var.e1(strReplace);
        String strA1 = ie5Var.A1();
        int length = strA1.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = vc5.f(strA1.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        this.e = w57.w(strA1.subSequence(i, length + 1).toString());
    }

    public final boolean r0(String str) {
        rm0 rm0Var = this.g;
        return rm0Var != null && rm0Var.s(str);
    }

    public final void s0(String str) {
        str.getClass();
        ie5 ie5Var = this.d;
        ie5Var.w1();
        ie5Var.E = str;
        String strA1 = ie5Var.A1();
        int length = strA1.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = vc5.f(strA1.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        this.e = w57.w(strA1.subSequence(i, length + 1).toString());
    }

    public final void t0() {
        String strA1;
        if (this.g == null) {
            this.g = new rm0();
        }
        ie5 ie5Var = this.h;
        boolean zP1 = ie5Var.p1();
        ie5 ie5Var2 = this.i;
        if (zP1) {
            rm0 rm0Var = this.g;
            rm0Var.getClass();
            if (rm0Var.size() < 512) {
                String strA2 = ie5Var.A1();
                int length = strA2.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = vc5.f(strA2.charAt(!z ? i : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                String string = strA2.subSequence(i, length + 1).toString();
                if (string.length() != 0) {
                    if (ie5Var2.p1()) {
                        strA1 = ie5Var2.A1();
                    } else {
                        strA1 = this.j ? "" : null;
                    }
                    rm0 rm0Var2 = this.g;
                    rm0Var2.getClass();
                    rm0Var2.f(strA1, string);
                }
            }
        }
        ie5Var.w1();
        ie5Var2.w1();
        this.j = false;
    }

    @Override // defpackage.qz1
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public apa C() {
        this.a = -1;
        this.b = -1;
        this.d.w1();
        this.e = null;
        this.f = false;
        this.g = null;
        this.h.w1();
        this.i.w1();
        this.j = false;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public final String v0() {
        boolean z;
        String str = this.e;
        if (str != null) {
            str.getClass();
            if (str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        if (z) {
            rj6.n("Must be false");
            return null;
        }
        String str2 = this.e;
        return str2 == null ? "" : str2;
    }

    public final String w0() {
        String strA1 = this.d.A1();
        return strA1.length() == 0 ? "[unset]" : strA1;
    }
}
