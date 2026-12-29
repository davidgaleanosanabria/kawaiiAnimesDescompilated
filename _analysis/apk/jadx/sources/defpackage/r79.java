package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class r79 implements f89 {
    public static final i95 l = new i95(new l59(17), new m59(19), 23);
    public final pp7 a;
    public float g;
    public final g13 j;
    public final g13 k;
    public final pp7 b = new pp7(0);
    public final pp7 c = new pp7(0);
    public final sp7 d = bw9.a(Boolean.FALSE);
    public final b27 e = new b27();
    public final pp7 f = new pp7(Integer.MAX_VALUE);
    public final hx2 h = new hx2(new dc7(this, 23));
    public final fj7 i = new fj7(this, 7);

    public r79(int i) {
        this.a = new pp7(i);
        final byte b = 0;
        this.j = wv9.a(new sd4(this) { // from class: q79
            public final /* synthetic */ r79 E;

            {
                this.E = this;
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0020  */
            @Override // defpackage.sd4
            public final Object invoke() {
                byte b2 = b;
                boolean z = false;
                r79 r79Var = this.E;
                switch (b2) {
                    case 0:
                        if (r79Var.a.g() < r79Var.f.g()) {
                            z = true;
                        }
                        break;
                    default:
                        if (r79Var.a.g() > 0) {
                            z = true;
                        }
                        break;
                }
                return Boolean.valueOf(z);
            }
        });
        final byte b2 = 1;
        this.k = wv9.a(new sd4(this) { // from class: q79
            public final /* synthetic */ r79 E;

            {
                this.E = this;
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0020  */
            @Override // defpackage.sd4
            public final Object invoke() {
                byte b3 = b2;
                boolean z = false;
                r79 r79Var = this.E;
                switch (b3) {
                    case 0:
                        if (r79Var.a.g() < r79Var.f.g()) {
                            z = true;
                        }
                        break;
                    default:
                        if (r79Var.a.g() > 0) {
                            z = true;
                        }
                        break;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    @Override // defpackage.f89
    public final boolean a() {
        return this.h.a();
    }

    @Override // defpackage.f89
    public final Object b(p37 p37Var, ge4 ge4Var, oj2 oj2Var) {
        Object objB = this.h.b(p37Var, ge4Var, oj2Var);
        return objB == il2.D ? objB : oab.a;
    }

    @Override // defpackage.f89
    public final boolean c() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    @Override // defpackage.f89
    public final boolean d() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    @Override // defpackage.f89
    public final float e(float f) {
        return this.h.e(f);
    }

    @Override // defpackage.f89
    public final k79 f() {
        return this.i;
    }

    public final void g(int i) {
        pp7 pp7Var = this.a;
        this.f.i(i);
        iv9 iv9VarB = ql6.B();
        vd4 vd4VarE = iv9VarB != null ? iv9VarB.e() : null;
        iv9 iv9VarN0 = ql6.n0(iv9VarB);
        try {
            if (pp7Var.g() > i) {
                pp7Var.i(i);
            }
        } finally {
            ql6.y0(iv9VarB, iv9VarN0, vd4VarE);
        }
    }
}
