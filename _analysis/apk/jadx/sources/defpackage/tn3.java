package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tn3 implements da7 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ata E;

    public /* synthetic */ tn3(ata ataVar, byte b) {
        this.D = b;
        this.E = ataVar;
    }

    @Override // defpackage.da7
    public final long A0(int i, long j, long j2) {
        int iFloatToRawIntBits;
        byte b = this.D;
        ata ataVar = this.E;
        switch (b) {
            case 0:
                un3 un3Var = (un3) ataVar;
                if (((Boolean) un3Var.d.invoke()).booleanValue()) {
                    bta btaVar = un3Var.a;
                    btaVar.b(Float.intBitsToFloat((int) (j & 4294967295L)) + btaVar.b.g());
                }
                return 0L;
            case 1:
                mu3 mu3Var = (mu3) ataVar;
                bta btaVar2 = mu3Var.a;
                if (!((Boolean) mu3Var.d.invoke()).booleanValue()) {
                    return 0L;
                }
                int i2 = (int) (j & 4294967295L);
                btaVar2.b(Float.intBitsToFloat(i2) + btaVar2.b.g());
                int i3 = (int) (j2 & 4294967295L);
                if (Float.intBitsToFloat(i3) < 0.0f || Float.intBitsToFloat(i2) < 0.0f) {
                    float fG = btaVar2.d.g();
                    btaVar2.c(Float.intBitsToFloat(i2) + btaVar2.d.g());
                    iFloatToRawIntBits = Float.floatToRawIntBits(btaVar2.d.g() - fG);
                } else {
                    if (Float.intBitsToFloat(i3) <= 0.0f) {
                        return 0L;
                    }
                    float fG2 = btaVar2.d.g();
                    btaVar2.c(Float.intBitsToFloat(i3) + btaVar2.d.g());
                    iFloatToRawIntBits = Float.floatToRawIntBits(btaVar2.d.g() - fG2);
                }
                return ((long) iFloatToRawIntBits) & 4294967295L;
            default:
                n66 n66Var = (n66) ataVar;
                bta btaVar3 = n66Var.a;
                if (((Boolean) n66Var.d.invoke()).booleanValue()) {
                    int i4 = (int) (j & 4294967295L);
                    btaVar3.b(Float.intBitsToFloat(i4) + btaVar3.b.g());
                    if (!n66Var.e) {
                        btaVar3.c(Float.intBitsToFloat(i4) + btaVar3.d.g());
                    }
                }
                return 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:64:0x0157  */
    @Override // defpackage.da7
    public final Object H(long j, long j2, mj2 mj2Var) {
        sn3 sn3Var;
        long j3;
        long j4;
        long j5;
        lu3 lu3Var;
        long j6;
        m66 m66Var;
        long j7;
        long j8 = j;
        long j9 = j2;
        byte b = this.D;
        Object obj = il2.D;
        ata ataVar = this.E;
        switch (b) {
            case 0:
                un3 un3Var = (un3) ataVar;
                bta btaVar = un3Var.a;
                if (mj2Var instanceof sn3) {
                    sn3Var = (sn3) mj2Var;
                    int i = sn3Var.I;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        sn3Var.I = i - Integer.MIN_VALUE;
                    } else {
                        sn3Var = new sn3(this, (oj2) mj2Var);
                    }
                } else {
                    sn3Var = new sn3(this, (oj2) mj2Var);
                }
                sn3 sn3Var2 = sn3Var;
                Object objH = sn3Var2.G;
                int i2 = sn3Var2.I;
                if (i2 != 0) {
                    if (i2 == 1) {
                        j4 = sn3Var2.E;
                        j3 = sn3Var2.D;
                        jy0.F(objH);
                    } else {
                        if (i2 != 2) {
                            fi3.n("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j5 = sn3Var2.F;
                        jy0.F(objH);
                    }
                    return new zkb(zkb.e(j5, ((zkb) objH).a));
                }
                jy0.F(objH);
                if (zkb.c(j9) > 0.0f) {
                    btaVar.b(0.0f);
                }
                sn3Var2.D = j8;
                sn3Var2.E = j9;
                sn3Var2.I = 1;
                objH = super.H(j8, j9, sn3Var2);
                if (objH != obj) {
                    j3 = j;
                    j4 = j2;
                }
                return obj;
                long j10 = ((zkb) objH).a;
                float fC = zkb.c(j4);
                os2 os2Var = un3Var.c;
                f60 f60Var = un3Var.b;
                sn3Var2.D = j3;
                sn3Var2.E = j4;
                sn3Var2.F = j10;
                sn3Var2.I = 2;
                Object objM = tc0.m(btaVar, fC, os2Var, f60Var, sn3Var2);
                if (objM != obj) {
                    objH = objM;
                    j5 = j10;
                    return new zkb(zkb.e(j5, ((zkb) objH).a));
                }
                return obj;
            case 1:
                mu3 mu3Var = (mu3) ataVar;
                bta btaVar2 = mu3Var.a;
                if (mj2Var instanceof lu3) {
                    lu3Var = (lu3) mj2Var;
                    int i3 = lu3Var.I;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        lu3Var.I = i3 - Integer.MIN_VALUE;
                    } else {
                        lu3Var = new lu3(this, (oj2) mj2Var);
                    }
                } else {
                    lu3Var = new lu3(this, (oj2) mj2Var);
                }
                lu3 lu3Var2 = lu3Var;
                Object objH2 = lu3Var2.G;
                int i4 = lu3Var2.I;
                if (i4 == 0) {
                    jy0.F(objH2);
                    if (zkb.c(j9) > 0.0f) {
                        btaVar2.b(0.0f);
                    }
                    lu3Var2.D = j8;
                    lu3Var2.E = j9;
                    lu3Var2.I = 1;
                    objH2 = super.H(j8, j9, lu3Var2);
                    if (objH2 != obj) {
                    }
                    return obj;
                }
                if (i4 == 1) {
                    long j11 = lu3Var2.E;
                    long j12 = lu3Var2.D;
                    jy0.F(objH2);
                    j9 = j11;
                    j8 = j12;
                } else {
                    if (i4 != 2) {
                        fi3.n("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j6 = lu3Var2.F;
                    jy0.F(objH2);
                }
                return new zkb(zkb.e(j6, ((zkb) objH2).a));
                long j13 = ((zkb) objH2).a;
                float fC2 = zkb.c(j9);
                os2 os2Var2 = mu3Var.c;
                f60 f60Var2 = mu3Var.b;
                lu3Var2.D = j8;
                lu3Var2.E = j9;
                lu3Var2.F = j13;
                lu3Var2.I = 2;
                Object objM2 = tc0.m(btaVar2, fC2, os2Var2, f60Var2, lu3Var2);
                if (objM2 != obj) {
                    objH2 = objM2;
                    j6 = j13;
                    return new zkb(zkb.e(j6, ((zkb) objH2).a));
                }
                return obj;
            default:
                n66 n66Var = (n66) ataVar;
                bta btaVar3 = n66Var.a;
                if (mj2Var instanceof m66) {
                    m66Var = (m66) mj2Var;
                    int i5 = m66Var.I;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        m66Var.I = i5 - Integer.MIN_VALUE;
                    } else {
                        m66Var = new m66(this, (oj2) mj2Var);
                    }
                } else {
                    m66Var = new m66(this, (oj2) mj2Var);
                }
                m66 m66Var2 = m66Var;
                Object objH3 = m66Var2.G;
                int i6 = m66Var2.I;
                if (i6 == 0) {
                    jy0.F(objH3);
                    if (zkb.c(j9) > 0.0f && (btaVar3.d.g() == 0.0f || btaVar3.d.g() == btaVar3.a)) {
                        btaVar3.b(0.0f);
                    }
                    m66Var2.D = j8;
                    m66Var2.E = j9;
                    m66Var2.I = 1;
                    objH3 = super.H(j8, j9, m66Var2);
                    if (objH3 != obj) {
                    }
                    return obj;
                }
                if (i6 == 1) {
                    long j14 = m66Var2.E;
                    long j15 = m66Var2.D;
                    jy0.F(objH3);
                    j9 = j14;
                    j8 = j15;
                } else {
                    if (i6 != 2) {
                        fi3.n("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j7 = m66Var2.F;
                    jy0.F(objH3);
                }
                return new zkb(zkb.e(j7, ((zkb) objH3).a));
                long j16 = ((zkb) objH3).a;
                float fC3 = zkb.c(j9);
                os2 os2Var3 = n66Var.c;
                f60 f60Var3 = n66Var.b;
                m66Var2.D = j8;
                m66Var2.E = j9;
                m66Var2.F = j16;
                m66Var2.I = 2;
                Object objM3 = tc0.m(btaVar3, fC3, os2Var3, f60Var3, m66Var2);
                if (objM3 != obj) {
                    objH3 = objM3;
                    j7 = j16;
                    return new zkb(zkb.e(j7, ((zkb) objH3).a));
                }
                return obj;
        }
    }

    @Override // defpackage.da7
    public final long S(int i, long j) {
        byte b = this.D;
        ata ataVar = this.E;
        switch (b) {
            case 0:
                un3 un3Var = (un3) ataVar;
                bta btaVar = un3Var.a;
                if (!((Boolean) un3Var.d.invoke()).booleanValue()) {
                    return 0L;
                }
                float fG = btaVar.d.g();
                btaVar.c(Float.intBitsToFloat((int) (4294967295L & j)) + btaVar.d.g());
                if (fG != btaVar.d.g()) {
                    return zg7.a(j, 0.0f, 2);
                }
                return 0L;
            case 1:
                mu3 mu3Var = (mu3) ataVar;
                bta btaVar2 = mu3Var.a;
                if (!((Boolean) mu3Var.d.invoke()).booleanValue()) {
                    return 0L;
                }
                int i2 = (int) (4294967295L & j);
                if (Float.intBitsToFloat(i2) > 0.0f) {
                    return 0L;
                }
                float fG2 = btaVar2.d.g();
                btaVar2.c(Float.intBitsToFloat(i2) + btaVar2.d.g());
                if (fG2 != btaVar2.d.g()) {
                    return zg7.a(j, 0.0f, 2);
                }
                return 0L;
            default:
                n66 n66Var = (n66) ataVar;
                bta btaVar3 = n66Var.a;
                if (!((Boolean) n66Var.d.invoke()).booleanValue()) {
                    return 0L;
                }
                float fG3 = btaVar3.d.g();
                btaVar3.c(Float.intBitsToFloat((int) (4294967295L & j)) + btaVar3.d.g());
                if (n66Var.e || fG3 == btaVar3.d.g()) {
                    return 0L;
                }
                return zg7.a(j, 0.0f, 2);
        }
    }
}
