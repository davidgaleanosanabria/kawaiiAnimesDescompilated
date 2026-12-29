package defpackage;

import com.unity3d.ads.metadata.MediationMetaData;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ts2 extends rs2 implements ss2 {
    public final qs2 F;
    public final mx9 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts2(qs2 qs2Var, ia0 ia0Var, p47 p47Var, mx9 mx9Var) {
        super(ia0Var, p47Var);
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
        if (mx9Var == null) {
            g0(3);
            throw null;
        }
        this.F = qs2Var;
        this.G = mx9Var;
    }

    public static /* synthetic */ void g0(int i) {
        String str = (i == 4 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5 || i == 6) ? 2 : 3];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = MediationMetaData.KEY_NAME;
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i == 4) {
            objArr[1] = "getOriginal";
        } else if (i == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 4 && i != 5 && i != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 4 && i != 5 && i != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public mx9 d() {
        mx9 mx9Var = this.G;
        if (mx9Var != null) {
            return mx9Var;
        }
        g0(6);
        throw null;
    }

    public qs2 h() {
        qs2 qs2Var = this.F;
        if (qs2Var != null) {
            return qs2Var;
        }
        g0(5);
        throw null;
    }

    @Override // defpackage.rs2, defpackage.qs2
    public ss2 h1() {
        return this;
    }
}
