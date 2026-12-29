package defpackage;

import com.unity3d.ads.metadata.MediationMetaData;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h4 extends ts2 implements x6b {
    public final vjb H;
    public final boolean I;
    public final int J;
    public final se6 K;
    public final se6 L;
    public final ue6 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(int i, ia0 ia0Var, qs2 qs2Var, ue6 ue6Var, p47 p47Var, vjb vjbVar, boolean z) {
        super(qs2Var, ia0Var, p47Var, mx9.n);
        byte b = 0;
        if (ue6Var == null) {
            g0(0);
            throw null;
        }
        byte b2 = 1;
        if (qs2Var == null) {
            g0(1);
            throw null;
        }
        if (ia0Var == null) {
            g0(2);
            throw null;
        }
        if (p47Var == null) {
            g0(3);
            throw null;
        }
        if (vjbVar == null) {
            g0(4);
            throw null;
        }
        this.H = vjbVar;
        this.I = z;
        this.J = i;
        this.K = new se6(ue6Var, new f4(this, ue6Var, b));
        this.L = new se6(ue6Var, new f4(this, p47Var, b2));
        this.M = ue6Var;
    }

    public static /* synthetic */ void g0(int i) {
        String str;
        int i2;
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                i2 = 2;
                break;
            case 12:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = MediationMetaData.KEY_NAME;
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // defpackage.qs2
    public final Object B(us2 us2Var, Object obj) {
        return us2Var.f(this, obj);
    }

    @Override // defpackage.x6b
    public final ue6 J() {
        ue6 ue6Var = this.M;
        if (ue6Var != null) {
            return ue6Var;
        }
        g0(14);
        throw null;
    }

    @Override // defpackage.x6b
    public final boolean N() {
        return false;
    }

    @Override // defpackage.rw1
    public final iq9 P() {
        iq9 iq9Var = (iq9) this.L.invoke();
        if (iq9Var != null) {
            return iq9Var;
        }
        g0(10);
        throw null;
    }

    @Override // defpackage.x6b, defpackage.rw1
    public final c6b f() {
        c6b c6bVar = (c6b) this.K.invoke();
        if (c6bVar != null) {
            return c6bVar;
        }
        g0(9);
        throw null;
    }

    @Override // defpackage.x6b
    public final int getIndex() {
        return this.J;
    }

    @Override // defpackage.x6b
    public final List getUpperBounds() {
        return ((g4) f()).b();
    }

    public abstract List j1();

    @Override // defpackage.x6b
    public final boolean q() {
        return this.I;
    }

    @Override // defpackage.x6b
    public final vjb v() {
        vjb vjbVar = this.H;
        if (vjbVar != null) {
            return vjbVar;
        }
        g0(7);
        throw null;
    }

    @Override // defpackage.ts2, defpackage.rs2, defpackage.qs2
    /* JADX INFO: renamed from: a */
    public final qs2 h1() {
        return this;
    }

    @Override // defpackage.ts2, defpackage.rs2, defpackage.qs2
    /* JADX INFO: renamed from: a */
    public final x6b h1() {
        return this;
    }

    @Override // defpackage.ts2, defpackage.rs2, defpackage.qs2
    /* JADX INFO: renamed from: a */
    public final rw1 h1() {
        return this;
    }

    @Override // defpackage.ts2
    public final ss2 h1() {
        return this;
    }

    public List i1(List list) {
        return list;
    }
}
