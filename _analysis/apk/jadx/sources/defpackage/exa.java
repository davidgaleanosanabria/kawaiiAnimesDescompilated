package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class exa {
    public static final exa e = new exa(0, 0, new Object[0], null);
    public int a;
    public int b;
    public final sj9 c;
    public Object[] d;

    public exa(int i, int i2, Object[] objArr, sj9 sj9Var) {
        this.a = i;
        this.b = i2;
        this.c = sj9Var;
        this.d = objArr;
    }

    public static exa j(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, sj9 sj9Var) {
        if (i3 > 30) {
            return new exa(0, 0, new Object[]{obj, obj2, obj3, obj4}, sj9Var);
        }
        int iC = z3c.C(i, i3);
        int iC2 = z3c.C(i2, i3);
        if (iC != iC2) {
            return new exa((1 << iC) | (1 << iC2), 0, iC < iC2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, sj9Var);
        }
        return new exa(0, 1 << iC, new Object[]{j(i, obj, obj2, i2, obj3, obj4, i3 + 5, sj9Var)}, sj9Var);
    }

    public final Object[] a(int i, int i2, int i3, Object obj, Object obj2, int i4, sj9 sj9Var) {
        Object obj3 = this.d[i];
        exa exaVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i), i3, obj, obj2, i4 + 5, sj9Var);
        int iT = t(i2);
        int i5 = iT + 1;
        Object[] objArr = this.d;
        Object[] objArr2 = new Object[objArr.length - 1];
        oj0.Z(0, i, 6, objArr, objArr2);
        oj0.V(i, i + 2, i5, objArr, objArr2);
        objArr2[iT - 1] = exaVarJ;
        oj0.V(iT, i5, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount << 1; i < length; i++) {
            iBitCount += s(i).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        fa5 fa5VarS = uc5.S(uc5.X(0, this.d.length), 2);
        int i = fa5VarS.D;
        int i2 = fa5VarS.E;
        int i3 = fa5VarS.F;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!vc5.c(obj, this.d[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i, int i2, Object obj) {
        int iC = 1 << z3c.C(i, i2);
        if (h(iC)) {
            return vc5.c(obj, this.d[f(iC)]);
        }
        if (!i(iC)) {
            return false;
        }
        exa exaVarS = s(t(iC));
        return i2 == 30 ? exaVarS.c(obj) : exaVarS.d(i, i2 + 5, obj);
    }

    public final boolean e(exa exaVar) {
        if (this == exaVar) {
            return true;
        }
        if (this.b == exaVar.b && this.a == exaVar.a) {
            int length = this.d.length;
            for (int i = 0; i < length; i++) {
                if (this.d[i] == exaVar.d[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i) {
        return Integer.bitCount(this.a & (i - 1)) << 1;
    }

    public final Object g(int i, int i2, Object obj) {
        int iC = 1 << z3c.C(i, i2);
        if (h(iC)) {
            int iF = f(iC);
            if (vc5.c(obj, this.d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iC)) {
            return null;
        }
        exa exaVarS = s(t(iC));
        if (i2 != 30) {
            return exaVarS.g(i, i2 + 5, obj);
        }
        fa5 fa5VarS = uc5.S(uc5.X(0, exaVarS.d.length), 2);
        int i3 = fa5VarS.D;
        int i4 = fa5VarS.E;
        int i5 = fa5VarS.F;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!vc5.c(obj, exaVarS.d[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return exaVarS.x(i3);
    }

    public final boolean h(int i) {
        return (this.a & i) != 0;
    }

    public final boolean i(int i) {
        return (this.b & i) != 0;
    }

    public final exa k(int i, ss7 ss7Var) {
        ss7Var.c(ss7Var.I - 1);
        ss7Var.G = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != ss7Var.E) {
            return new exa(0, 0, z3c.M(i, objArr), ss7Var.E);
        }
        this.d = z3c.M(i, objArr);
        return this;
    }

    public final exa l(int i, Object obj, Object obj2, int i2, ss7 ss7Var) {
        ss7 ss7Var2;
        exa exaVarL;
        int iC = 1 << z3c.C(i, i2);
        boolean zH = h(iC);
        sj9 sj9Var = this.c;
        if (zH) {
            int iF = f(iC);
            if (!vc5.c(obj, this.d[iF])) {
                ss7Var.c(ss7Var.I + 1);
                sj9 sj9Var2 = ss7Var.E;
                if (sj9Var != sj9Var2) {
                    return new exa(this.a ^ iC, this.b | iC, a(iF, iC, i, obj, obj2, i2, sj9Var2), sj9Var2);
                }
                this.d = a(iF, iC, i, obj, obj2, i2, sj9Var2);
                this.a ^= iC;
                this.b |= iC;
                return this;
            }
            ss7Var.G = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (sj9Var == ss7Var.E) {
                this.d[iF + 1] = obj2;
                return this;
            }
            ss7Var.H++;
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new exa(this.a, this.b, objArrCopyOf, ss7Var.E);
        }
        if (!i(iC)) {
            ss7Var.c(ss7Var.I + 1);
            sj9 sj9Var3 = ss7Var.E;
            int iF2 = f(iC);
            Object[] objArr2 = this.d;
            if (sj9Var != sj9Var3) {
                return new exa(this.a | iC, this.b, z3c.D(objArr2, iF2, obj, obj2), sj9Var3);
            }
            this.d = z3c.D(objArr2, iF2, obj, obj2);
            this.a |= iC;
            return this;
        }
        int iT = t(iC);
        exa exaVarS = s(iT);
        if (i2 == 30) {
            fa5 fa5VarS = uc5.S(uc5.X(0, exaVarS.d.length), 2);
            int i3 = fa5VarS.D;
            int i4 = fa5VarS.E;
            int i5 = fa5VarS.F;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!vc5.c(obj, exaVarS.d[i3])) {
                        if (i3 == i4) {
                            ss7Var.c(ss7Var.I + 1);
                            exaVarL = new exa(0, 0, z3c.D(exaVarS.d, 0, obj, obj2), ss7Var.E);
                            break;
                        }
                        i3 += i5;
                    } else {
                        ss7Var.G = exaVarS.x(i3);
                        if (exaVarS.c != ss7Var.E) {
                            ss7Var.H++;
                            Object[] objArr3 = exaVarS.d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                            objArrCopyOf2[i3 + 1] = obj2;
                            exaVarL = new exa(0, 0, objArrCopyOf2, ss7Var.E);
                            break;
                        }
                        exaVarS.d[i3 + 1] = obj2;
                        exaVarL = exaVarS;
                        break;
                    }
                }
            } else {
                ss7Var.c(ss7Var.I + 1);
                exaVarL = new exa(0, 0, z3c.D(exaVarS.d, 0, obj, obj2), ss7Var.E);
                break;
            }
            ss7Var2 = ss7Var;
        } else {
            ss7Var2 = ss7Var;
            exaVarL = exaVarS.l(i, obj, obj2, i2 + 5, ss7Var2);
        }
        return exaVarS == exaVarL ? this : r(iT, exaVarL, ss7Var2.E);
    }

    public final exa m(exa exaVar, int i, p03 p03Var, ss7 ss7Var) {
        exa exaVar2;
        Object[] objArr;
        exa exaVarJ;
        if (this == exaVar) {
            p03Var.a += b();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            sj9 sj9Var = ss7Var.E;
            int i3 = exaVar.b;
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + exaVar.d.length);
            int length = this.d.length;
            fa5 fa5VarS = uc5.S(uc5.X(0, exaVar.d.length), 2);
            int i4 = fa5VarS.D;
            int i5 = fa5VarS.E;
            int i6 = fa5VarS.F;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (c(exaVar.d[i4])) {
                        p03Var.a++;
                    } else {
                        Object[] objArr3 = exaVar.d;
                        objArrCopyOf[length] = objArr3[i4];
                        objArrCopyOf[length + 1] = objArr3[i4 + 1];
                        length += 2;
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
            if (length != this.d.length) {
                if (length == exaVar.d.length) {
                    return exaVar;
                }
                return length == objArrCopyOf.length ? new exa(0, 0, objArrCopyOf, sj9Var) : new exa(0, 0, Arrays.copyOf(objArrCopyOf, length), sj9Var);
            }
        } else {
            int i7 = this.b | exaVar.b;
            int i8 = this.a;
            int i9 = exaVar.a;
            int i10 = (i8 ^ i9) & (~i7);
            int i11 = i8 & i9;
            int i12 = i10;
            while (i11 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i11);
                if (vc5.c(this.d[f(iLowestOneBit)], exaVar.d[exaVar.f(iLowestOneBit)])) {
                    i12 |= iLowestOneBit;
                } else {
                    i7 |= iLowestOneBit;
                }
                i11 ^= iLowestOneBit;
            }
            if ((i7 & i12) != 0) {
                w48.b("Check failed.");
            }
            if (vc5.c(this.c, ss7Var.E) && this.a == i12 && this.b == i7) {
                exaVar2 = this;
            } else {
                exaVar2 = new exa(i12, i7, new Object[Integer.bitCount(i7) + (Integer.bitCount(i12) << 1)], null);
            }
            int i13 = i7;
            int i14 = 0;
            while (i13 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i13);
                Object[] objArr4 = exaVar2.d;
                int length2 = (objArr4.length - 1) - i14;
                if (i(iLowestOneBit2)) {
                    exaVarJ = s(t(iLowestOneBit2));
                    if (exaVar.i(iLowestOneBit2)) {
                        exaVarJ = exaVarJ.m(exaVar.s(exaVar.t(iLowestOneBit2)), i + 5, p03Var, ss7Var);
                    } else if (exaVar.h(iLowestOneBit2)) {
                        int iF = exaVar.f(iLowestOneBit2);
                        Object obj = exaVar.d[iF];
                        Object objX = exaVar.x(iF);
                        int i15 = ss7Var.I;
                        objArr = objArr4;
                        exaVarJ = exaVarJ.l(obj != null ? obj.hashCode() : i2, obj, objX, i + 5, ss7Var);
                        if (ss7Var.I == i15) {
                            p03Var.a++;
                        }
                    }
                    objArr = objArr4;
                } else {
                    objArr = objArr4;
                    if (exaVar.i(iLowestOneBit2)) {
                        exa exaVarS = exaVar.s(exaVar.t(iLowestOneBit2));
                        if (h(iLowestOneBit2)) {
                            int iF2 = f(iLowestOneBit2);
                            Object obj2 = this.d[iF2];
                            int i16 = i + 5;
                            if (exaVarS.d(obj2 != null ? obj2.hashCode() : 0, i16, obj2)) {
                                p03Var.a++;
                                exaVarJ = exaVarS;
                            } else {
                                exaVarJ = exaVarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i16, ss7Var);
                            }
                        } else {
                            exaVarJ = exaVarS;
                        }
                    } else {
                        int iF3 = f(iLowestOneBit2);
                        Object obj3 = this.d[iF3];
                        Object objX2 = x(iF3);
                        int iF4 = exaVar.f(iLowestOneBit2);
                        Object obj4 = exaVar.d[iF4];
                        exaVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, exaVar.x(iF4), i + 5, ss7Var.E);
                    }
                }
                objArr[length2] = exaVarJ;
                i14++;
                i13 ^= iLowestOneBit2;
                i2 = 0;
            }
            int i17 = 0;
            while (i12 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i12);
                int i18 = i17 << 1;
                boolean zH = exaVar.h(iLowestOneBit3);
                Object[] objArr5 = exaVar2.d;
                if (zH) {
                    int iF5 = exaVar.f(iLowestOneBit3);
                    objArr5[i18] = exaVar.d[iF5];
                    objArr5[i18 + 1] = exaVar.x(iF5);
                    if (h(iLowestOneBit3)) {
                        p03Var.a++;
                    }
                } else {
                    int iF6 = f(iLowestOneBit3);
                    objArr5[i18] = this.d[iF6];
                    objArr5[i18 + 1] = x(iF6);
                }
                i17++;
                i12 ^= iLowestOneBit3;
            }
            if (!e(exaVar2)) {
                return exaVar.e(exaVar2) ? exaVar : exaVar2;
            }
        }
        return this;
    }

    public final exa n(int i, Object obj, int i2, ss7 ss7Var) {
        exa exaVarN;
        int iC = 1 << z3c.C(i, i2);
        if (h(iC)) {
            int iF = f(iC);
            if (vc5.c(obj, this.d[iF])) {
                return p(iF, iC, ss7Var);
            }
        } else if (i(iC)) {
            int iT = t(iC);
            exa exaVarS = s(iT);
            if (i2 == 30) {
                fa5 fa5VarS = uc5.S(uc5.X(0, exaVarS.d.length), 2);
                int i3 = fa5VarS.D;
                int i4 = fa5VarS.E;
                int i5 = fa5VarS.F;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!vc5.c(obj, exaVarS.d[i3])) {
                            if (i3 == i4) {
                                exaVarN = exaVarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            exaVarN = exaVarS.k(i3, ss7Var);
                            break;
                        }
                    }
                } else {
                    exaVarN = exaVarS;
                    break;
                }
            } else {
                exaVarN = exaVarS.n(i, obj, i2 + 5, ss7Var);
            }
            return q(exaVarS, exaVarN, iT, iC, ss7Var.E);
        }
        return this;
    }

    public final exa o(int i, Object obj, Object obj2, int i2, ss7 ss7Var) {
        ss7 ss7Var2;
        exa exaVarO;
        int iC = 1 << z3c.C(i, i2);
        if (h(iC)) {
            int iF = f(iC);
            return (vc5.c(obj, this.d[iF]) && vc5.c(obj2, x(iF))) ? p(iF, iC, ss7Var) : this;
        }
        if (!i(iC)) {
            return this;
        }
        int iT = t(iC);
        exa exaVarS = s(iT);
        if (i2 == 30) {
            fa5 fa5VarS = uc5.S(uc5.X(0, exaVarS.d.length), 2);
            int i3 = fa5VarS.D;
            int i4 = fa5VarS.E;
            int i5 = fa5VarS.F;
            if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                while (true) {
                    if (!vc5.c(obj, exaVarS.d[i3]) || !vc5.c(obj2, exaVarS.x(i3))) {
                        if (i3 == i4) {
                            exaVarO = exaVarS;
                            break;
                        }
                        i3 += i5;
                    } else {
                        exaVarO = exaVarS.k(i3, ss7Var);
                        break;
                    }
                }
            } else {
                exaVarO = exaVarS;
                break;
            }
            ss7Var2 = ss7Var;
        } else {
            ss7Var2 = ss7Var;
            exaVarO = exaVarS.o(i, obj, obj2, i2 + 5, ss7Var2);
        }
        return q(exaVarS, exaVarO, iT, iC, ss7Var2.E);
    }

    public final exa p(int i, int i2, ss7 ss7Var) {
        ss7Var.c(ss7Var.I - 1);
        ss7Var.G = x(i);
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != ss7Var.E) {
            return new exa(this.a ^ i2, this.b, z3c.M(i, objArr), ss7Var.E);
        }
        this.d = z3c.M(i, objArr);
        this.a ^= i2;
        return this;
    }

    public final exa q(exa exaVar, exa exaVar2, int i, int i2, sj9 sj9Var) {
        sj9 sj9Var2 = this.c;
        if (exaVar2 != null) {
            return (sj9Var2 == sj9Var || exaVar != exaVar2) ? r(i, exaVar2, sj9Var) : this;
        }
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (sj9Var2 != sj9Var) {
            return new exa(this.a, this.b ^ i2, z3c.N(i, objArr), sj9Var);
        }
        this.d = z3c.N(i, objArr);
        this.b ^= i2;
        return this;
    }

    public final exa r(int i, exa exaVar, sj9 sj9Var) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && exaVar.d.length == 2 && exaVar.b == 0) {
            exaVar.a = this.b;
            return exaVar;
        }
        if (this.c == sj9Var) {
            objArr[i] = exaVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = exaVar;
        return new exa(this.a, this.b, objArrCopyOf, sj9Var);
    }

    public final exa s(int i) {
        Object obj = this.d[i];
        obj.getClass();
        return (exa) obj;
    }

    public final int t(int i) {
        return (this.d.length - 1) - Integer.bitCount(this.b & (i - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c4, code lost:
    
        if (r13 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cd, code lost:
    
        if (r13 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d0, code lost:
    
        r13.E = w(r11, r4, (defpackage.exa) r13.E);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00da, code lost:
    
        return r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.xyc u(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.exa.u(int, int, java.lang.Object, java.lang.Object):xyc");
    }

    public final exa v(int i, int i2, Object obj) {
        exa exaVarV;
        int iC = 1 << z3c.C(i, i2);
        if (h(iC)) {
            int iF = f(iC);
            if (!vc5.c(obj, this.d[iF])) {
                return this;
            }
            Object[] objArr = this.d;
            if (objArr.length != 2) {
                return new exa(this.a ^ iC, this.b, z3c.M(iF, objArr), null);
            }
        } else {
            if (!i(iC)) {
                return this;
            }
            int iT = t(iC);
            exa exaVarS = s(iT);
            if (i2 == 30) {
                fa5 fa5VarS = uc5.S(uc5.X(0, exaVarS.d.length), 2);
                int i3 = fa5VarS.D;
                int i4 = fa5VarS.E;
                int i5 = fa5VarS.F;
                if ((i5 > 0 && i3 <= i4) || (i5 < 0 && i4 <= i3)) {
                    while (true) {
                        if (!vc5.c(obj, exaVarS.d[i3])) {
                            if (i3 == i4) {
                                exaVarV = exaVarS;
                                break;
                            }
                            i3 += i5;
                        } else {
                            Object[] objArr2 = exaVarS.d;
                            if (objArr2.length != 2) {
                                exaVarV = new exa(0, 0, z3c.M(i3, objArr2), null);
                                break;
                            }
                            exaVarV = null;
                            break;
                        }
                    }
                } else {
                    exaVarV = exaVarS;
                    break;
                }
            } else {
                exaVarV = exaVarS.v(i, i2 + 5, obj);
            }
            if (exaVarV != null) {
                return exaVarS != exaVarV ? w(iT, iC, exaVarV) : this;
            }
            Object[] objArr3 = this.d;
            if (objArr3.length != 1) {
                return new exa(this.a, this.b ^ iC, z3c.N(iT, objArr3), null);
            }
        }
        return null;
    }

    public final exa w(int i, int i2, exa exaVar) {
        Object[] objArr = exaVar.d;
        if (objArr.length != 2 || exaVar.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = exaVar;
            return new exa(this.a, this.b, objArrCopyOf, null);
        }
        if (this.d.length == 1) {
            exaVar.a = this.b;
            return exaVar;
        }
        int iF = f(i2);
        Object[] objArr3 = this.d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        oj0.V(i + 2, i + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        oj0.V(iF + 2, iF, i, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new exa(this.a ^ i2, this.b ^ i2, objArrCopyOf2, null);
    }

    public final Object x(int i) {
        return this.d[i + 1];
    }
}
