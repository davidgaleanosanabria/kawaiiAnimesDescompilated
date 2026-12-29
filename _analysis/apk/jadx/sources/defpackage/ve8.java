package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ve8 extends zh1 implements kn5 {
    private final boolean syntheticJavaProperty;

    public ve8(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.syntheticJavaProperty = (i & 2) == 2;
    }

    @Override // defpackage.zh1
    public nl5 compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ve8) {
            ve8 ve8Var = (ve8) obj;
            return getOwner().equals(ve8Var.getOwner()) && getName().equals(ve8Var.getName()) && getSignature().equals(ve8Var.getSignature()) && vc5.c(getBoundReceiver(), ve8Var.getBoundReceiver());
        }
        if (obj instanceof kn5) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.zh1
    public kn5 getReflected() {
        if (this.syntheticJavaProperty) {
            rj6.u("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return null;
        }
        nl5 nl5VarCompute = compute();
        if (nl5VarCompute != this) {
            return (kn5) nl5VarCompute;
        }
        throw new ll2();
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.kn5
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // defpackage.kn5
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        nl5 nl5VarCompute = compute();
        if (nl5VarCompute != this) {
            return nl5VarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
