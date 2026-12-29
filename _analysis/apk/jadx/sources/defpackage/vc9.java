package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vc9 {
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vc9.class != obj.getClass()) {
            return false;
        }
        ik4 ik4Var = ik4.a;
        return ik4Var.equals(ik4Var) && ik4Var.equals(ik4Var) && ik4Var.equals(ik4Var) && ik4Var.equals(ik4Var) && ik4Var.equals(ik4Var) && ik4Var.equals(ik4Var);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectableSurfaceGlow(glow=");
        ik4 ik4Var = ik4.a;
        sb.append(ik4Var);
        sb.append(", focusedGlow=");
        sb.append(ik4Var);
        sb.append(",pressedGlow=");
        sb.append(ik4Var);
        sb.append(", selectedGlow=");
        sb.append(ik4Var);
        sb.append(",focusedSelectedGlow=");
        sb.append(ik4Var);
        sb.append(", pressedSelectedGlow=");
        sb.append(ik4Var);
        sb.append(')');
        return sb.toString();
    }
}
