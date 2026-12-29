package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class yp8 extends up8 {
    public final Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp8(Object obj) {
        super((byte) 19);
        obj.getClass();
        this.M = obj;
    }

    @Override // defpackage.up8
    public final Member f0() throws IllegalAccessException, InvocationTargetException {
        Object obj = this.M;
        obj.getClass();
        i95 i95Var = s27.j;
        Method method = null;
        if (i95Var == null) {
            Class<?> cls = obj.getClass();
            byte b = 1;
            try {
                i95Var = new i95(cls.getMethod("getType", null), cls.getMethod("getAccessor", null), b);
            } catch (NoSuchMethodException unused) {
                i95Var = new i95(method, method, b);
            }
            s27.j = i95Var;
        }
        Method method2 = (Method) i95Var.F;
        if (method2 != null) {
            Object objInvoke = method2.invoke(obj, null);
            objInvoke.getClass();
            method = (Method) objInvoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    public final zp8 j0() throws IllegalAccessException, InvocationTargetException {
        Object obj = this.M;
        obj.getClass();
        i95 i95Var = s27.j;
        Class cls = null;
        if (i95Var == null) {
            Class<?> cls2 = obj.getClass();
            byte b = 1;
            try {
                i95Var = new i95(cls2.getMethod("getType", null), cls2.getMethod("getAccessor", null), b);
            } catch (NoSuchMethodException unused) {
                i95Var = new i95(cls, cls, b);
            }
            s27.j = i95Var;
        }
        Method method = (Method) i95Var.E;
        if (method != null) {
            Object objInvoke = method.invoke(obj, null);
            objInvoke.getClass();
            cls = (Class) objInvoke;
        }
        if (cls != null) {
            return new pp8(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
