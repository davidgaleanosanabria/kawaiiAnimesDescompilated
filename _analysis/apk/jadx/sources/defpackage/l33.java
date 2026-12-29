package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class l33 {
    public final n85 a;
    public final /* synthetic */ byte b;

    public l33(n85 n85Var, byte b) {
        this.b = b;
        n85Var.getClass();
        this.a = n85Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x011b A[ADDED_TO_REGION, LOOP:1: B:82:0x011b->B:93:0x014a, LOOP_START, PHI: r8
  0x011b: PHI (r8v1 qs2) = (r8v0 qs2), (r8v2 qs2) binds: [B:81:0x0119, B:93:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x011f  */
    /* JADX WARN: Code duplicated, block: B:93:0x014a A[LOOP:1: B:82:0x011b->B:93:0x014a, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [qs2] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r7v0, types: [qs2, vs2] */
    /* JADX WARN: Type inference failed for: r7v1, types: [qs2] */
    /* JADX WARN: Type inference failed for: r7v2, types: [qs2] */
    /* JADX WARN: Type inference failed for: r7v3, types: [qs2] */
    public final boolean a(fwc fwcVar, vs2 vs2Var, qs2 qs2Var) {
        fx6 fx6Var;
        switch (this.b) {
            case 0:
                if (i33.q(vs2Var) && i33.e(qs2Var) != yf7.I) {
                    return m33.d(vs2Var, qs2Var);
                }
                if (vs2Var instanceof bh2) {
                    ((bh2) vs2Var).h();
                }
                while (vs2Var != 0) {
                    vs2Var = vs2Var.h();
                    if (((vs2Var instanceof fx6) && !i33.k(vs2Var)) || (vs2Var instanceof vn7)) {
                        if (vs2Var != 0) {
                            while (qs2Var != null) {
                                if (vs2Var != qs2Var) {
                                    return true;
                                }
                                if (qs2Var instanceof vn7) {
                                    qs2Var = qs2Var.h();
                                } else if ((vs2Var instanceof vn7) && ((wn7) ((vn7) vs2Var)).H.equals(((wn7) ((vn7) qs2Var)).H) && i33.c(qs2Var).equals(i33.c(vs2Var))) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                }
                if (vs2Var != 0) {
                    while (qs2Var != null) {
                        if (vs2Var != qs2Var) {
                            return true;
                        }
                        if (qs2Var instanceof vn7) {
                            qs2Var = qs2Var.h();
                        } else if (vs2Var instanceof vn7) {
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                if (m33.a.a(fwcVar, vs2Var, qs2Var)) {
                    if (fwcVar == m33.l) {
                        return true;
                    }
                    if (fwcVar != m33.k) {
                        i33.h(vs2Var, fx6.class, true);
                    }
                }
                return false;
            case 2:
                if (qs2Var == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "from", "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3", "isVisible"));
                }
                fx6 fx6Var2 = (fx6) i33.h(vs2Var, fx6.class, true);
                fx6 fx6Var3 = (fx6) i33.h(qs2Var, fx6.class, false);
                if (fx6Var3 != null) {
                    if (fx6Var2 != null && i33.k(fx6Var2) && (fx6Var = (fx6) i33.h(fx6Var2, fx6.class, true)) != null && i33.p(fx6Var3.P(), fx6Var.R())) {
                        return true;
                    }
                    ?? R = vs2Var instanceof xh1 ? i33.r((xh1) vs2Var) : vs2Var;
                    fx6 fx6Var4 = (fx6) i33.h(R, fx6.class, true);
                    if (fx6Var4 != null) {
                        if (i33.p(fx6Var3.P(), fx6Var4.R()) && fwcVar != m33.m) {
                            if (!(R instanceof xh1) || (R instanceof bh2) || fwcVar == m33.l) {
                                return true;
                            }
                            if (fwcVar != m33.k && fwcVar != null) {
                                fwcVar.getType();
                                throw null;
                            }
                        }
                        return a(fwcVar, vs2Var, fx6Var3.h());
                    }
                }
                return false;
            case 3:
                if (!i33.c(qs2Var).s(i33.c(vs2Var))) {
                    return false;
                }
                m33.n.getClass();
                return true;
            case 4:
                return true;
            case 5:
                throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
            case 6:
                throw new IllegalStateException("Visibility is unknown yet");
            case 7:
            case 8:
                return false;
            case 9:
                return xe5.a(vs2Var, qs2Var);
            case 10:
                return xe5.b(fwcVar, vs2Var, qs2Var);
            default:
                return xe5.b(fwcVar, vs2Var, qs2Var);
        }
    }

    public final String toString() {
        return this.a.d();
    }
}
