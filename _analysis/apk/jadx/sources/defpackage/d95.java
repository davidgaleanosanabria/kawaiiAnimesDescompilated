package defpackage;

import java.util.Arrays;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d95 {
    public final z21 a;

    public d95(z21 z21Var) {
        this.a = z21Var;
    }

    public Object a(la laVar) throws oh0 {
        Iterable iterableG;
        y5c y5cVar = (y5c) laVar.F;
        StringBuilder sb = new StringBuilder("| (+) '");
        z21 z21Var = this.a;
        sb.append(z21Var);
        sb.append('\'');
        String string = sb.toString();
        y5cVar.getClass();
        y5cVar.x0(p76.D, string);
        try {
            ParametersHolder parametersHolderEmptyParametersHolder = (ParametersHolder) laVar.E;
            if (parametersHolderEmptyParametersHolder == null) {
                parametersHolderEmptyParametersHolder = ParametersHolderKt.emptyParametersHolder();
            }
            return z21Var.d.invoke((t69) laVar.G, parametersHolderEmptyParametersHolder);
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e);
            sb2.append("\n\t");
            StackTraceElement[] stackTrace = e.getStackTrace();
            stackTrace.getClass();
            int i = 0;
            while (i < stackTrace.length) {
                String className = stackTrace[i].getClassName();
                className.getClass();
                if (r5a.G0(className, "sun.reflect", false)) {
                    break;
                }
                i++;
            }
            if (i == 0) {
                iterableG = im3.D;
            } else if (i != 1) {
                iterableG = Arrays.asList(oj0.b0(stackTrace, 0, i));
                iterableG.getClass();
            } else {
                iterableG = vec.G(stackTrace[0]);
            }
            sb2.append(e02.z0(iterableG, "\n\t", null, null, null, 62));
            y5cVar.x0(p76.G, "* Instance creation error : could not create instance for '" + z21Var + "': " + sb2.toString());
            throw new oh0("Could not create instance for '" + z21Var + '\'', e, (byte) 8);
        }
    }

    public Object c(la laVar) {
        return a(laVar);
    }

    public void b() {
    }
}
