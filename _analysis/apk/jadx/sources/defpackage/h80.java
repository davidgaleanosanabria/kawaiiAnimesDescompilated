package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class h80 implements t54 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ jq E;
    public final /* synthetic */ a90 F;

    public /* synthetic */ h80(jq jqVar, a90 a90Var, byte b) {
        this.D = b;
        this.E = jqVar;
        this.F = a90Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0146  */
    /* JADX WARN: Code duplicated, block: B:99:0x017f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.t54
    public final Object collect(u54 u54Var, mj2 mj2Var) {
        e80 e80Var;
        i80 i80Var;
        l80 l80Var;
        n80 n80Var;
        p80 p80Var;
        r80 r80Var;
        t80 t80Var;
        byte b = this.D;
        oab oabVar = oab.a;
        a90 a90Var = this.F;
        jq jqVar = this.E;
        il2 il2Var = il2.D;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (mj2Var instanceof e80) {
                    e80Var = (e80) mj2Var;
                    int i = e80Var.E;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        e80Var.E = i - Integer.MIN_VALUE;
                    } else {
                        e80Var = new e80(this, mj2Var);
                    }
                } else {
                    e80Var = new e80(this, mj2Var);
                }
                Object obj = e80Var.D;
                int i2 = e80Var.E;
                if (i2 == 0) {
                    jy0.F(obj);
                    g80 g80Var = new g80(u54Var, a90Var, (byte) 0);
                    e80Var.E = 1;
                    return jqVar.collect(g80Var, e80Var) == il2Var ? il2Var : oabVar;
                }
                if (i2 == 1) {
                    jy0.F(obj);
                    return oabVar;
                }
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (mj2Var instanceof i80) {
                    i80Var = (i80) mj2Var;
                    int i3 = i80Var.E;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        i80Var.E = i3 - Integer.MIN_VALUE;
                    } else {
                        i80Var = new i80(this, mj2Var);
                    }
                } else {
                    i80Var = new i80(this, mj2Var);
                }
                Object obj2 = i80Var.D;
                int i4 = i80Var.E;
                if (i4 == 0) {
                    jy0.F(obj2);
                    g80 g80Var2 = new g80(u54Var, a90Var, b2);
                    i80Var.E = 1;
                    return jqVar.collect(g80Var2, i80Var) == il2Var ? il2Var : oabVar;
                }
                if (i4 == 1) {
                    jy0.F(obj2);
                    return oabVar;
                }
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (mj2Var instanceof l80) {
                    l80Var = (l80) mj2Var;
                    int i5 = l80Var.E;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        l80Var.E = i5 - Integer.MIN_VALUE;
                    } else {
                        l80Var = new l80(this, mj2Var);
                    }
                } else {
                    l80Var = new l80(this, mj2Var);
                }
                Object obj3 = l80Var.D;
                int i6 = l80Var.E;
                if (i6 == 0) {
                    jy0.F(obj3);
                    g80 g80Var3 = new g80(u54Var, a90Var, (byte) 2);
                    l80Var.E = 1;
                    return jqVar.collect(g80Var3, l80Var) == il2Var ? il2Var : oabVar;
                }
                if (i6 == 1) {
                    jy0.F(obj3);
                    return oabVar;
                }
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (mj2Var instanceof n80) {
                    n80Var = (n80) mj2Var;
                    int i7 = n80Var.E;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        n80Var.E = i7 - Integer.MIN_VALUE;
                    } else {
                        n80Var = new n80(this, mj2Var);
                    }
                } else {
                    n80Var = new n80(this, mj2Var);
                }
                Object obj4 = n80Var.D;
                int i8 = n80Var.E;
                if (i8 == 0) {
                    jy0.F(obj4);
                    g80 g80Var4 = new g80(u54Var, a90Var, (byte) 3);
                    n80Var.E = 1;
                    return jqVar.collect(g80Var4, n80Var) == il2Var ? il2Var : oabVar;
                }
                if (i8 == 1) {
                    jy0.F(obj4);
                    return oabVar;
                }
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (mj2Var instanceof p80) {
                    p80Var = (p80) mj2Var;
                    int i9 = p80Var.E;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        p80Var.E = i9 - Integer.MIN_VALUE;
                    } else {
                        p80Var = new p80(this, mj2Var);
                    }
                } else {
                    p80Var = new p80(this, mj2Var);
                }
                Object obj5 = p80Var.D;
                int i10 = p80Var.E;
                if (i10 == 0) {
                    jy0.F(obj5);
                    g80 g80Var5 = new g80(u54Var, a90Var, (byte) 4);
                    p80Var.E = 1;
                    return jqVar.collect(g80Var5, p80Var) == il2Var ? il2Var : oabVar;
                }
                if (i10 == 1) {
                    jy0.F(obj5);
                    return oabVar;
                }
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (mj2Var instanceof r80) {
                    r80Var = (r80) mj2Var;
                    int i11 = r80Var.E;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        r80Var.E = i11 - Integer.MIN_VALUE;
                    } else {
                        r80Var = new r80(this, mj2Var);
                    }
                } else {
                    r80Var = new r80(this, mj2Var);
                }
                Object obj6 = r80Var.D;
                int i12 = r80Var.E;
                if (i12 == 0) {
                    jy0.F(obj6);
                    g80 g80Var6 = new g80(u54Var, a90Var, (byte) 5);
                    r80Var.E = 1;
                    return jqVar.collect(g80Var6, r80Var) == il2Var ? il2Var : oabVar;
                }
                if (i12 == 1) {
                    jy0.F(obj6);
                    return oabVar;
                }
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (mj2Var instanceof t80) {
                    t80Var = (t80) mj2Var;
                    int i13 = t80Var.E;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        t80Var.E = i13 - Integer.MIN_VALUE;
                    } else {
                        t80Var = new t80(this, mj2Var);
                    }
                } else {
                    t80Var = new t80(this, mj2Var);
                }
                Object obj7 = t80Var.D;
                int i14 = t80Var.E;
                if (i14 == 0) {
                    jy0.F(obj7);
                    g80 g80Var7 = new g80(u54Var, a90Var, (byte) 6);
                    t80Var.E = 1;
                    return jqVar.collect(g80Var7, t80Var) == il2Var ? il2Var : oabVar;
                }
                if (i14 == 1) {
                    jy0.F(obj7);
                    return oabVar;
                }
                fi3.n("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
