package defpackage;

import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class af5 extends bq9 implements ne5 {
    public static final b43 i0 = new b43();
    public static final b43 j0 = new b43();
    public int g0;
    public final boolean h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af5(qs2 qs2Var, bq9 bq9Var, ia0 ia0Var, p47 p47Var, int i, mx9 mx9Var, boolean z) {
        super(qs2Var, bq9Var, ia0Var, p47Var, i, mx9Var);
        if (qs2Var == null) {
            g0(0);
            throw null;
        }
        if (ia0Var == null) {
            g0(1);
            throw null;
        }
        if (p47Var == null) {
            g0(2);
            throw null;
        }
        if (i == 0) {
            g0(3);
            throw null;
        }
        this.g0 = 0;
        this.h0 = z;
    }

    public static /* synthetic */ void g0(int i) {
        String str = (i == 13 || i == 18 || i == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 13 || i == 18 || i == 21) ? 2 : 3];
        switch (i) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = MediationMetaData.KEY_NAME;
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 13) {
            objArr[1] = "initialize";
        } else if (i == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 13 && i != 18 && i != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static af5 x1(qs2 qs2Var, b26 b26Var, p47 p47Var, z19 z19Var, boolean z) {
        if (qs2Var == null) {
            g0(5);
            throw null;
        }
        if (p47Var != null) {
            return new af5(qs2Var, null, b26Var, p47Var, 1, z19Var, z);
        }
        g0(7);
        throw null;
    }

    @Override // defpackage.ne5
    public final ne5 d0(bw5 bw5Var, ArrayList arrayList, bw5 bw5Var2, no7 no7Var) {
        ArrayList arrayListO = c6c.o(arrayList, D(), this);
        a06 a06VarX = bw5Var == null ? null : uc5.x(this, bw5Var, no4.E);
        ye4 ye4VarN1 = n1(m7b.b);
        ye4VarN1.J = arrayListO;
        ye4VarN1.N = bw5Var2;
        ye4VarN1.L = a06VarX;
        ye4VarN1.S = true;
        ye4VarN1.R = true;
        af5 af5Var = (af5) ye4VarN1.a0.k1(ye4VarN1);
        if (no7Var != null) {
            af5Var.o1((b43) no7Var.D, no7Var.E);
        }
        if (af5Var != null) {
            return af5Var;
        }
        g0(21);
        throw null;
    }

    @Override // defpackage.bq9, defpackage.ze4
    public final ze4 j1(int i, ia0 ia0Var, qs2 qs2Var, xe4 xe4Var, p47 p47Var, mx9 mx9Var) {
        if (qs2Var == null) {
            g0(14);
            throw null;
        }
        if (i == 0) {
            g0(15);
            throw null;
        }
        if (ia0Var == null) {
            g0(16);
            throw null;
        }
        bq9 bq9Var = (bq9) xe4Var;
        if (p47Var == null) {
            p47Var = getName();
        }
        af5 af5Var = new af5(qs2Var, bq9Var, ia0Var, p47Var, i, mx9Var, this.h0);
        int i2 = this.g0;
        boolean z = false;
        if (i2 != 1) {
            if (i2 == 2) {
                z = true;
            } else if (i2 != 3) {
                if (i2 != 4) {
                    throw null;
                }
                z = true;
            }
        }
        af5Var.y1(z, dl4.a(i2));
        return af5Var;
    }

    @Override // defpackage.ze4, defpackage.vh1
    public final boolean r() {
        return dl4.a(this.g0);
    }

    @Override // defpackage.bq9
    public final bq9 w1(a06 a06Var, a06 a06Var2, List list, List list2, List list3, bw5 bw5Var, vw6 vw6Var, l33 l33Var, Map map) {
        or1 or1Var;
        if (list == null) {
            g0(9);
            throw null;
        }
        if (list2 == null) {
            g0(10);
            throw null;
        }
        if (list3 == null) {
            g0(11);
            throw null;
        }
        if (l33Var == null) {
            g0(12);
            throw null;
        }
        super.w1(a06Var, a06Var2, list, list2, list3, bw5Var, vw6Var, l33Var, map);
        for (yr1 yr1Var : hl7.a) {
            zq8 zq8Var = yr1Var.b;
            p47 p47Var = yr1Var.a;
            if (p47Var == null || vc5.c(getName(), p47Var)) {
                if (zq8Var != null) {
                    String strB = getName().b();
                    strB.getClass();
                    if (!zq8Var.f(strB)) {
                        continue;
                    }
                }
                Collection collection = yr1Var.c;
                if (collection == null || collection.contains(getName())) {
                    for (mr1 mr1Var : yr1Var.e) {
                        if (mr1Var.b(this) != null) {
                            or1Var = new or1(false);
                            this.P = or1Var.a;
                            return this;
                        }
                    }
                    or1Var = ((String) yr1Var.d.invoke(this)) != null ? new or1(false) : or1.c;
                    this.P = or1Var.a;
                    return this;
                }
            }
        }
        or1Var = or1.b;
        this.P = or1Var.a;
        return this;
    }

    public final void y1(boolean z, boolean z2) {
        int i;
        if (z) {
            i = z2 ? 4 : 2;
        } else {
            i = z2 ? 3 : 1;
        }
        this.g0 = i;
    }
}
