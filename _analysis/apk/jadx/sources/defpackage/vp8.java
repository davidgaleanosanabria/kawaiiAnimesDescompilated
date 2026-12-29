package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class vp8 extends up8 implements pf5 {
    public final Method M;

    public vp8(Method method) {
        super((byte) 19);
        this.M = method;
    }

    @Override // defpackage.up8
    public final Member f0() {
        return this.M;
    }

    @Override // defpackage.pf5
    public final ArrayList getTypeParameters() {
        TypeVariable<Method>[] typeParameters = this.M.getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new aq8(typeVariable));
        }
        return arrayList;
    }

    public final zp8 j0() {
        Type genericReturnType = this.M.getGenericReturnType();
        genericReturnType.getClass();
        boolean z = genericReturnType instanceof Class;
        if (z) {
            Class cls = (Class) genericReturnType;
            if (cls.isPrimitive()) {
                return new xp8(cls);
            }
        }
        if ((genericReturnType instanceof GenericArrayType) || (z && ((Class) genericReturnType).isArray())) {
            return new hp8(genericReturnType);
        }
        return genericReturnType instanceof WildcardType ? new cq8((WildcardType) genericReturnType) : new pp8(genericReturnType);
    }

    public final List k0() {
        Method method = this.M;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        genericParameterTypes.getClass();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        parameterAnnotations.getClass();
        return h0(genericParameterTypes, parameterAnnotations, method.isVarArgs());
    }
}
