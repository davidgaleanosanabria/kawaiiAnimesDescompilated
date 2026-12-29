package defpackage;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallations;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z72 implements gi8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z72(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.gi8
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new ld5("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    return null;
                } catch (IllegalAccessException e) {
                    throw new ld5(dl4.n("Could not instantiate ", str, "."), e);
                } catch (InstantiationException e2) {
                    throw new ld5(dl4.n("Could not instantiate ", str, "."), e2);
                } catch (NoSuchMethodException e3) {
                    throw new ld5(ll7.n("Could not instantiate ", str), e3);
                } catch (InvocationTargetException e4) {
                    throw new ld5(ll7.n("Could not instantiate ", str), e4);
                }
            case 1:
                return (ComponentRegistrar) obj;
            default:
                Object obj2 = FirebaseInstallations.l;
                return new t15((v14) obj);
        }
    }
}
