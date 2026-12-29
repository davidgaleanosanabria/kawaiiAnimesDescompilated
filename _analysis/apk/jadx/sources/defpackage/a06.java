package defpackage;

import com.unity3d.ads.metadata.MediationMetaData;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class a06 extends rs2 implements wo7 {
    public final /* synthetic */ byte F = 0;
    public final qs2 G;
    public final wn8 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a06(qs2 qs2Var, y5c y5cVar, ia0 ia0Var, p47 p47Var) {
        super(ia0Var, p47Var);
        if (qs2Var == null) {
            g0(3);
            throw null;
        }
        if (ia0Var == null) {
            g0(5);
            throw null;
        }
        if (p47Var == null) {
            g0(6);
            throw null;
        }
        this.G = qs2Var;
        this.H = y5cVar;
    }

    public static /* synthetic */ void g0(int i) {
        String str = (i == 7 || i == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 7 || i == 8) ? 2 : 3];
        switch (i) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = MediationMetaData.KEY_NAME;
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i == 7) {
            objArr[1] = "getValue";
        } else if (i != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 7 && i != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static /* synthetic */ void h1(int i) {
        String str;
        int i2;
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 2:
                objArr[0] = MediationMetaData.KEY_NAME;
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // defpackage.qs2
    public final Object B(us2 us2Var, Object obj) {
        return us2Var.h(this, obj);
    }

    @Override // defpackage.vh1
    public final List D() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        h1(7);
        throw null;
    }

    @Override // defpackage.vh1
    public final a06 L() {
        return null;
    }

    @Override // defpackage.ss2
    public final mx9 d() {
        return mx9.n;
    }

    @Override // defpackage.vh1
    public final bw5 getReturnType() {
        return getType();
    }

    @Override // defpackage.y5c, defpackage.wn8, defpackage.kjb
    public final bw5 getType() {
        bw5 type = i1().getType();
        if (type != null) {
            return type;
        }
        h1(6);
        throw null;
    }

    @Override // defpackage.vh1
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        h1(5);
        throw null;
    }

    @Override // defpackage.vs2
    public final l33 getVisibility() {
        l33 l33Var = m33.f;
        if (l33Var != null) {
            return l33Var;
        }
        h1(9);
        throw null;
    }

    @Override // defpackage.qs2
    public final qs2 h() {
        byte b = this.F;
        qs2 qs2Var = this.G;
        switch (b) {
            case 0:
                return (fx6) qs2Var;
            default:
                if (qs2Var != null) {
                    return qs2Var;
                }
                g0(8);
                throw null;
        }
    }

    @Override // defpackage.vh1
    public final Collection i() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        h1(8);
        throw null;
    }

    public final wn8 i1() {
        byte b = this.F;
        wn8 wn8Var = this.H;
        switch (b) {
            case 0:
                return (o45) wn8Var;
            default:
                y5c y5cVar = (y5c) wn8Var;
                if (y5cVar != null) {
                    return y5cVar;
                }
                g0(7);
                throw null;
        }
    }

    @Override // defpackage.w7a
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public final a06 b(m7b m7bVar) {
        if (m7bVar == null) {
            h1(3);
            throw null;
        }
        if (!m7bVar.a.e()) {
            bw5 bw5VarJ = h() instanceof fx6 ? m7bVar.j(getType(), vjb.OUT_VARIANCE) : m7bVar.j(getType(), vjb.INVARIANT);
            if (bw5VarJ == null) {
                return null;
            }
            if (bw5VarJ != getType()) {
                return new a06(h(), new rva(bw5VarJ), getAnnotations());
            }
        }
        return this;
    }

    @Override // defpackage.vh1
    public final boolean r() {
        return false;
    }

    @Override // defpackage.rs2
    public final String toString() {
        switch (this.F) {
            case 0:
                return "class " + ((fx6) this.G).getName() + "::this";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.rs2, defpackage.qs2
    /* JADX INFO: renamed from: a */
    public final qs2 h1() {
        return this;
    }

    public a06(fx6 fx6Var) {
        super(no4.E, ly9.d);
        this.G = fx6Var;
        this.H = new o45(fx6Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a06(qs2 qs2Var, y5c y5cVar, ia0 ia0Var) {
        this(qs2Var, y5cVar, ia0Var, ly9.d);
        if (qs2Var == null) {
            g0(0);
            throw null;
        }
        if (ia0Var != null) {
        } else {
            g0(2);
            throw null;
        }
    }

    @Override // defpackage.rs2, defpackage.qs2
    /* JADX INFO: renamed from: a */
    public final vh1 h1() {
        return this;
    }
}
