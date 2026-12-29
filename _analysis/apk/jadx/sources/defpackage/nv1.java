package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public class nv1 extends ze4 implements bh2 {
    public final boolean g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv1(fx6 fx6Var, bh2 bh2Var, ia0 ia0Var, boolean z, int i, mx9 mx9Var) {
        super(i, ia0Var, fx6Var, bh2Var, ly9.e, mx9Var);
        if (fx6Var == null) {
            g0(0);
            throw null;
        }
        if (ia0Var == null) {
            g0(1);
            throw null;
        }
        if (i == 0) {
            g0(2);
            throw null;
        }
        if (mx9Var == null) {
            g0(3);
            throw null;
        }
        this.g0 = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    public static /* synthetic */ void g0(int i) {
        String str;
        int i2;
        if (i != 21 && i != 27) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i != 21 && i != 27) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i2 = 2;
                    break;
                default:
                    i2 = 3;
                    break;
            }
        } else {
            i2 = 2;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i != 27) {
            switch (i) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 21 && i != 27) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // defpackage.xh1
    public final xh1 A(qs2 qs2Var, vw6 vw6Var, l33 l33Var) {
        return (nv1) i1(qs2Var, vw6Var, l33Var);
    }

    @Override // defpackage.ze4, defpackage.qs2
    public final Object B(us2 us2Var, Object obj) {
        return us2Var.D(this, obj);
    }

    @Override // defpackage.ze4, defpackage.xh1
    public final void Y(Collection collection) {
        if (collection != null) {
            return;
        }
        g0(22);
        throw null;
    }

    @Override // defpackage.ze4, defpackage.xh1, defpackage.vh1
    public final Collection i() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        g0(21);
        throw null;
    }

    @Override // defpackage.ze4
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] */
    public nv1 j1(int i, ia0 ia0Var, qs2 qs2Var, xe4 xe4Var, p47 p47Var, mx9 mx9Var) {
        if (qs2Var == null) {
            g0(23);
            throw null;
        }
        if (i == 0) {
            g0(24);
            throw null;
        }
        if (ia0Var == null) {
            g0(25);
            throw null;
        }
        if (i == 1 || i == 4) {
            return new nv1((fx6) qs2Var, this, ia0Var, this.g0, 1, mx9Var);
        }
        StringBuilder sb = new StringBuilder("Attempt at creating a constructor that is not a declaration: \ncopy from: ");
        sb.append(this);
        sb.append("\nnewOwner: ");
        sb.append(qs2Var);
        String strA = hb6.A(i);
        sb.append("\nkind: ");
        sb.append(strA);
        throw new IllegalStateException(sb.toString());
    }

    public final fx6 t1() {
        fx6 fx6VarH = h();
        if (fx6VarH != null) {
            return fx6VarH;
        }
        g0(18);
        throw null;
    }

    @Override // defpackage.ts2, defpackage.qs2
    /* JADX INFO: renamed from: u1, reason: merged with bridge method [inline-methods] */
    public final fx6 h() {
        fx6 fx6Var = (fx6) super.h();
        if (fx6Var != null) {
            return fx6Var;
        }
        g0(17);
        throw null;
    }

    @Override // defpackage.ts2
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public final nv1 h1() {
        nv1 nv1Var = (nv1) super.h1();
        if (nv1Var != null) {
            return nv1Var;
        }
        g0(19);
        throw null;
    }

    public final void w1(List list, l33 l33Var) {
        if (list == null) {
            g0(13);
            throw null;
        }
        if (l33Var != null) {
            x1(list, l33Var, h().f0());
        } else {
            g0(14);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public final void x1(List list, l33 l33Var, List list2) {
        a06 a06VarZ;
        List listJ;
        if (list == null) {
            g0(10);
            throw null;
        }
        if (l33Var == null) {
            g0(11);
            throw null;
        }
        if (list2 == null) {
            g0(12);
            throw null;
        }
        fx6 fx6VarH = h();
        if (fx6VarH.g()) {
            qs2 qs2VarH = fx6VarH.h();
            if (qs2VarH instanceof fx6) {
                a06VarZ = ((fx6) qs2VarH).Z();
            } else {
                a06VarZ = null;
            }
        } else {
            a06VarZ = null;
        }
        fx6 fx6VarH2 = h();
        if (fx6VarH2.j().isEmpty()) {
            listJ = Collections.EMPTY_LIST;
            if (listJ == null) {
                g0(16);
                throw null;
            }
        } else {
            listJ = fx6VarH2.j();
            if (listJ == null) {
                g0(15);
                throw null;
            }
        }
        m1(null, a06VarZ, listJ, list2, list, null, vw6.E, l33Var);
    }

    @Override // defpackage.ze4, defpackage.xe4, defpackage.w7a
    /* JADX INFO: renamed from: y1, reason: merged with bridge method [inline-methods] */
    public final nv1 b(m7b m7bVar) {
        if (m7bVar != null) {
            return (nv1) super.b(m7bVar);
        }
        g0(20);
        throw null;
    }
}
