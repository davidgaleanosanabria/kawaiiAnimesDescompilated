package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class m40 implements t54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ t54 E;

    public /* synthetic */ m40(t54 t54Var, byte b) {
        this.D = b;
        this.E = t54Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004d  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d2  */
    @Override // defpackage.t54
    public final Object collect(u54 u54Var, mj2 mj2Var) {
        if0 if0Var;
        s64 s64Var;
        Object obj;
        g e;
        byte b = this.D;
        oab oabVar = oab.a;
        il2 il2Var = il2.D;
        t54 t54Var = this.E;
        switch (b) {
            case 0:
                Object objCollect = t54Var.collect(new gn(u54Var, (byte) 16), mj2Var);
                return objCollect == il2Var ? objCollect : oabVar;
            case 1:
                if (mj2Var instanceof if0) {
                    if0Var = (if0) mj2Var;
                    int i = if0Var.E;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        if0Var.E = i - Integer.MIN_VALUE;
                    } else {
                        if0Var = new if0(this, mj2Var);
                    }
                } else {
                    if0Var = new if0(this, mj2Var);
                }
                Object obj2 = if0Var.D;
                int i2 = if0Var.E;
                if (i2 == 0) {
                    jy0.F(obj2);
                    gn gnVar = new gn(u54Var, (byte) 21);
                    if0Var.E = 1;
                    if (t54Var.collect(gnVar, if0Var) == il2Var) {
                        return il2Var;
                    }
                } else {
                    if (i2 != 1) {
                        fi3.n("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jy0.F(obj2);
                }
                return oabVar;
            case 2:
                Object objCollect2 = t54Var.collect(new gn(u54Var, (byte) 25), mj2Var);
                return objCollect2 == il2Var ? objCollect2 : oabVar;
            case 3:
                Object objCollect3 = t54Var.collect(new gn(u54Var, (byte) 27), mj2Var);
                return objCollect3 == il2Var ? objCollect3 : oabVar;
            case 4:
                Object objCollect4 = t54Var.collect(new iq((Object) new wo8(), u54Var, (byte) 6), mj2Var);
                return objCollect4 == il2Var ? objCollect4 : oabVar;
            case 5:
                if (mj2Var instanceof s64) {
                    s64Var = (s64) mj2Var;
                    int i3 = s64Var.E;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        s64Var.E = i3 - Integer.MIN_VALUE;
                    } else {
                        s64Var = new s64(this, mj2Var);
                    }
                } else {
                    s64Var = new s64(this, mj2Var);
                }
                Object obj3 = s64Var.D;
                int i4 = s64Var.E;
                if (i4 != 0) {
                    if (i4 != 1) {
                        fi3.n("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = s64Var.G;
                    try {
                        jy0.F(obj3);
                    } catch (g e2) {
                        e = e2;
                        if (e.D != obj) {
                            throw e;
                        }
                    }
                    break;
                } else {
                    jy0.F(obj3);
                    Object obj4 = new Object();
                    try {
                        zg zgVar = new zg(new wo8(), u54Var, obj4, (byte) 4);
                        s64Var.G = obj4;
                        s64Var.E = 1;
                        if (t54Var.collect(zgVar, s64Var) == il2Var) {
                            return il2Var;
                        }
                    } catch (g e3) {
                        obj = obj4;
                        e = e3;
                        if (e.D != obj) {
                            throw e;
                        }
                    }
                }
                return oabVar;
            case 6:
                Object objCollect5 = t54Var.collect(new sp3(u54Var, (byte) 2), mj2Var);
                return objCollect5 == il2Var ? objCollect5 : oabVar;
            case 7:
                Object objCollect6 = t54Var.collect(new sp3(u54Var, (byte) 3), mj2Var);
                return objCollect6 == il2Var ? objCollect6 : oabVar;
            default:
                Object objCollect7 = t54Var.collect(new sp3(u54Var, (byte) 8), mj2Var);
                return objCollect7 == il2Var ? objCollect7 : oabVar;
        }
    }
}
