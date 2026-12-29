package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.TypeVariable;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class aq8 extends d3b implements le5, pe5 {
    public final TypeVariable M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq8(TypeVariable typeVariable) {
        super((byte) 19);
        typeVariable.getClass();
        this.M = typeVariable;
    }

    @Override // defpackage.le5
    public final dp8 a(dc4 dc4Var) {
        Annotation[] declaredAnnotations;
        dc4Var.getClass();
        TypeVariable typeVariable = this.M;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        if (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) {
            return null;
        }
        return ka9.i(declaredAnnotations, dc4Var);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof aq8) {
            return vc5.c(this.M, ((aq8) obj).M);
        }
        return false;
    }

    @Override // defpackage.le5
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        TypeVariable typeVariable = this.M;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        return (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) ? im3.D : ka9.j(declaredAnnotations);
    }

    public final int hashCode() {
        return this.M.hashCode();
    }

    @Override // defpackage.d3b
    public final String toString() {
        return aq8.class.getName() + ": " + this.M;
    }
}
