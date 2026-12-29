package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class u36 implements kn6 {
    public final o36 D;
    public final l7a E;
    public final q36 F;
    public final x17 G;

    public u36(o36 o36Var, l7a l7aVar) {
        this.D = o36Var;
        this.E = l7aVar;
        this.F = (q36) o36Var.b.invoke();
        da5.a();
        this.G = new x17();
    }

    @Override // defpackage.q03
    public final float F(long j) {
        return this.E.F(j);
    }

    @Override // defpackage.q03
    public final int G0(float f) {
        return this.E.G0(f);
    }

    @Override // defpackage.q03
    public final long O0(long j) {
        return this.E.O0(j);
    }

    @Override // defpackage.q03
    public final long Q(float f) {
        return this.E.Q(f);
    }

    @Override // defpackage.q03
    public final float R0(long j) {
        return this.E.R0(j);
    }

    @Override // defpackage.q03
    public final float X(int i) {
        return this.E.X(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final List a(int i) {
        x17 x17Var = this.G;
        List list = (List) x17Var.b(i);
        if (list != null) {
            return list;
        }
        q36 q36Var = this.F;
        Object objA = q36Var.a(i);
        List listX0 = this.E.X0(objA, this.D.a(i, objA, q36Var.c(i)));
        x17Var.i(i, listX0);
        return listX0;
    }

    @Override // defpackage.q03
    public final float a0(float f) {
        return this.E.a0(f);
    }

    @Override // defpackage.q03
    public final float b() {
        return this.E.b();
    }

    @Override // defpackage.oc5
    public final ny5 getLayoutDirection() {
        return this.E.getLayoutDirection();
    }

    @Override // defpackage.q03
    public final float k0() {
        return this.E.k0();
    }

    @Override // defpackage.oc5
    public final boolean n0() {
        return this.E.n0();
    }

    @Override // defpackage.kn6
    public final hn6 r0(int i, int i2, Map map, vd4 vd4Var) {
        return this.E.r0(i, i2, map, vd4Var);
    }

    @Override // defpackage.q03
    public final float s0(float f) {
        return this.E.s0(f);
    }

    @Override // defpackage.q03
    public final long u(float f) {
        return this.E.u(f);
    }

    @Override // defpackage.q03
    public final long v(long j) {
        return this.E.v(j);
    }

    @Override // defpackage.kn6
    public final hn6 w(int i, int i2, xk xkVar, i0 i0Var, l0 l0Var) {
        return this.E.w(i, i2, xkVar, i0Var, l0Var);
    }

    @Override // defpackage.kn6
    public final hn6 z(int i, int i2, Map map, he0 he0Var, vd4 vd4Var) {
        return this.E.z(i, i2, map, he0Var, vd4Var);
    }
}
