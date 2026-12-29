package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jlb {
    public final ij0 a;
    public final ij0 b;
    public final ij0 c;

    public jlb(ij0 ij0Var, ij0 ij0Var2, ij0 ij0Var3) {
        this.a = ij0Var;
        this.b = ij0Var2;
        this.c = ij0Var3;
    }

    public abstract klb a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        ij0 ij0Var = this.c;
        Class cls2 = (Class) ij0Var.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        ij0Var.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        ij0 ij0Var = this.a;
        Method method = (Method) ij0Var.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, jlb.class.getClassLoader()).getDeclaredMethod("read", jlb.class);
        ij0Var.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        ij0 ij0Var = this.b;
        Method method = (Method) ij0Var.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, jlb.class);
        ij0Var.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((klb) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((klb) this).e.readParcelable(klb.class.getClassLoader());
    }

    public final llb h() {
        String string = ((klb) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (llb) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            l24.o("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            l24.o("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            l24.o("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            l24.o("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((klb) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((klb) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(llb llbVar) {
        if (llbVar == null) {
            ((klb) this).e.writeString(null);
            return;
        }
        try {
            ((klb) this).e.writeString(b(llbVar.getClass()).getName());
            klb klbVarA = a();
            try {
                d(llbVar.getClass()).invoke(null, llbVar, klbVarA);
                Parcel parcel = klbVarA.e;
                int i = klbVarA.i;
                if (i >= 0) {
                    int i2 = klbVarA.d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                l24.o("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                l24.o("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                l24.o("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                l24.o("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            l24.o(llbVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
