package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class hn implements t54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ hm8 E;

    public /* synthetic */ hn(hm8 hm8Var, byte b) {
        this.D = b;
        this.E = hm8Var;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Code duplicated, block: B:121:0x0205  */
    /* JADX WARN: Code duplicated, block: B:134:0x023c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:63:0x010d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0143  */
    /* JADX WARN: Code duplicated, block: B:89:0x0179  */
    @Override // defpackage.t54
    public final Object collect(u54 u54Var, mj2 mj2Var) {
        en enVar;
        qo qoVar;
        so soVar;
        g70 g70Var;
        fn1 fn1Var;
        rs4 rs4Var;
        zo5 zo5Var;
        f28 f28Var;
        oi9 oi9Var;
        lhb lhbVar;
        byte b = this.D;
        byte b2 = 5;
        byte b3 = 13;
        byte b4 = 23;
        oab oabVar = oab.a;
        il2 il2Var = il2.D;
        hm8 hm8Var = this.E;
        switch (b) {
            case 0:
                if (mj2Var instanceof en) {
                    enVar = (en) mj2Var;
                    int i = enVar.E;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        enVar.E = i - Integer.MIN_VALUE;
                    } else {
                        enVar = new en(this, mj2Var);
                    }
                } else {
                    enVar = new en(this, mj2Var);
                }
                Object obj = enVar.D;
                int i2 = enVar.E;
                if (i2 != 0) {
                    if (i2 == 1) {
                        jy0.F(obj);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj);
                gn gnVar = new gn(u54Var, (byte) 0);
                enVar.E = 1;
                hm8Var.collect(gnVar, enVar);
                return il2Var;
            case 1:
                if (mj2Var instanceof qo) {
                    qoVar = (qo) mj2Var;
                    int i3 = qoVar.E;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        qoVar.E = i3 - Integer.MIN_VALUE;
                    } else {
                        qoVar = new qo(this, mj2Var);
                    }
                } else {
                    qoVar = new qo(this, mj2Var);
                }
                Object obj2 = qoVar.D;
                int i4 = qoVar.E;
                if (i4 != 0) {
                    if (i4 == 1) {
                        jy0.F(obj2);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj2);
                gn gnVar2 = new gn(u54Var, (byte) 4);
                qoVar.E = 1;
                hm8Var.collect(gnVar2, qoVar);
                return il2Var;
            case 2:
                if (mj2Var instanceof so) {
                    soVar = (so) mj2Var;
                    int i5 = soVar.E;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        soVar.E = i5 - Integer.MIN_VALUE;
                    } else {
                        soVar = new so(this, mj2Var);
                    }
                } else {
                    soVar = new so(this, mj2Var);
                }
                Object obj3 = soVar.D;
                int i6 = soVar.E;
                if (i6 != 0) {
                    if (i6 == 1) {
                        jy0.F(obj3);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj3);
                gn gnVar3 = new gn(u54Var, b2);
                soVar.E = 1;
                hm8Var.collect(gnVar3, soVar);
                return il2Var;
            case 3:
                hm8Var.collect(new gn(u54Var, (byte) 7), mj2Var);
                return il2Var;
            case 4:
                hm8Var.collect(new gn(u54Var, b3), mj2Var);
                return il2Var;
            case 5:
                hm8Var.collect(new gn(u54Var, (byte) 15), mj2Var);
                return il2Var;
            case 6:
                if (mj2Var instanceof g70) {
                    g70Var = (g70) mj2Var;
                    int i7 = g70Var.E;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        g70Var.E = i7 - Integer.MIN_VALUE;
                    } else {
                        g70Var = new g70(this, mj2Var);
                    }
                } else {
                    g70Var = new g70(this, mj2Var);
                }
                Object obj4 = g70Var.D;
                int i8 = g70Var.E;
                if (i8 != 0) {
                    if (i8 == 1) {
                        jy0.F(obj4);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj4);
                gn gnVar4 = new gn(u54Var, (byte) 17);
                g70Var.E = 1;
                hm8Var.collect(gnVar4, g70Var);
                return il2Var;
            case 7:
                if (mj2Var instanceof fn1) {
                    fn1Var = (fn1) mj2Var;
                    int i9 = fn1Var.E;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        fn1Var.E = i9 - Integer.MIN_VALUE;
                    } else {
                        fn1Var = new fn1(this, mj2Var);
                    }
                } else {
                    fn1Var = new fn1(this, mj2Var);
                }
                Object obj5 = fn1Var.D;
                int i10 = fn1Var.E;
                if (i10 != 0) {
                    if (i10 == 1) {
                        jy0.F(obj5);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj5);
                gn gnVar5 = new gn(u54Var, b4);
                fn1Var.E = 1;
                hm8Var.collect(gnVar5, fn1Var);
                return il2Var;
            case 8:
                if (mj2Var instanceof rs4) {
                    rs4Var = (rs4) mj2Var;
                    int i11 = rs4Var.E;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        rs4Var.E = i11 - Integer.MIN_VALUE;
                    } else {
                        rs4Var = new rs4(this, mj2Var);
                    }
                } else {
                    rs4Var = new rs4(this, mj2Var);
                }
                Object obj6 = rs4Var.D;
                int i12 = rs4Var.E;
                if (i12 != 0) {
                    if (i12 == 1) {
                        jy0.F(obj6);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj6);
                sp3 sp3Var = new sp3(u54Var, b2);
                rs4Var.E = 1;
                hm8Var.collect(sp3Var, rs4Var);
                return il2Var;
            case 9:
                if (mj2Var instanceof zo5) {
                    zo5Var = (zo5) mj2Var;
                    int i13 = zo5Var.E;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        zo5Var.E = i13 - Integer.MIN_VALUE;
                    } else {
                        zo5Var = new zo5(this, mj2Var);
                    }
                } else {
                    zo5Var = new zo5(this, mj2Var);
                }
                Object obj7 = zo5Var.D;
                int i14 = zo5Var.E;
                if (i14 != 0) {
                    if (i14 == 1) {
                        jy0.F(obj7);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj7);
                sp3 sp3Var2 = new sp3(u54Var, (byte) 6);
                zo5Var.E = 1;
                hm8Var.collect(sp3Var2, zo5Var);
                return il2Var;
            case 10:
                if (mj2Var instanceof f28) {
                    f28Var = (f28) mj2Var;
                    int i15 = f28Var.E;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        f28Var.E = i15 - Integer.MIN_VALUE;
                    } else {
                        f28Var = new f28(this, mj2Var);
                    }
                } else {
                    f28Var = new f28(this, mj2Var);
                }
                Object obj8 = f28Var.D;
                int i16 = f28Var.E;
                if (i16 != 0) {
                    if (i16 == 1) {
                        jy0.F(obj8);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj8);
                sp3 sp3Var3 = new sp3(u54Var, (byte) 11);
                f28Var.E = 1;
                hm8Var.collect(sp3Var3, f28Var);
                return il2Var;
            case 11:
                if (mj2Var instanceof oi9) {
                    oi9Var = (oi9) mj2Var;
                    int i17 = oi9Var.E;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        oi9Var.E = i17 - Integer.MIN_VALUE;
                    } else {
                        oi9Var = new oi9(this, mj2Var);
                    }
                } else {
                    oi9Var = new oi9(this, mj2Var);
                }
                Object obj9 = oi9Var.D;
                int i18 = oi9Var.E;
                if (i18 != 0) {
                    if (i18 == 1) {
                        jy0.F(obj9);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj9);
                sp3 sp3Var4 = new sp3(u54Var, b3);
                oi9Var.E = 1;
                hm8Var.collect(sp3Var4, oi9Var);
                return il2Var;
            case 12:
                if (mj2Var instanceof lhb) {
                    lhbVar = (lhb) mj2Var;
                    int i19 = lhbVar.E;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        lhbVar.E = i19 - Integer.MIN_VALUE;
                    } else {
                        lhbVar = new lhb(this, mj2Var);
                    }
                } else {
                    lhbVar = new lhb(this, mj2Var);
                }
                Object obj10 = lhbVar.D;
                int i20 = lhbVar.E;
                if (i20 != 0) {
                    if (i20 == 1) {
                        jy0.F(obj10);
                        return oabVar;
                    }
                    fi3.n("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jy0.F(obj10);
                sp3 sp3Var5 = new sp3(u54Var, b4);
                lhbVar.E = 1;
                hm8Var.collect(sp3Var5, lhbVar);
                return il2Var;
            default:
                hm8Var.collect(new sp3(u54Var, (byte) 28), mj2Var);
                return il2Var;
        }
    }
}
