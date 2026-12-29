package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vqb {
    public static final wqb a;

    static {
        wqb x52Var;
        try {
            x52Var = new p69(q61.s(WebViewProviderFactoryBoundaryInterface.class, rd8.f()), (byte) 10);
        } catch (ClassNotFoundException unused) {
            x52Var = new x52((byte) 3);
        } catch (IllegalAccessException e) {
            l24.p(e);
            return;
        } catch (NoSuchMethodException e2) {
            l24.p(e2);
            return;
        } catch (InvocationTargetException e3) {
            l24.p(e3);
            return;
        }
        a = x52Var;
    }
}
