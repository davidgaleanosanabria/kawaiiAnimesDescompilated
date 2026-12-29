package defpackage;

import java.io.Closeable;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class orc {
    public static final orc c = new orc(grc.b, erc.A());
    public final grc a;
    public final erc b;

    public orc(grc grcVar, erc ercVar) {
        grcVar.getClass();
        this.a = grcVar;
        this.b = ercVar;
    }

    public static orc a(qz1 qz1Var) throws s6c {
        grc grcVarA;
        int iG0 = qz1Var.g0();
        if (iG0 > 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(iG0).length() + 44);
            sb.append("Unsupported version: ");
            sb.append(iG0);
            sb.append(". Current version is: 1");
            throw new s6c(sb.toString());
        }
        qz1Var.g0();
        int iM0 = qz1Var.m0(qz1Var.e0());
        z5c z5cVar = z5c.a;
        int i = l5c.a;
        erc ercVarZ = erc.z(qz1Var, z5c.b);
        qz1Var.F(iM0);
        ku2 ku2Var = new ku2();
        Inflater inflater = (Inflater) ku2Var.E;
        try {
            int iE0 = qz1Var.e0();
            if (iE0 > 12288) {
                int iM1 = qz1Var.m0(iE0);
                try {
                    grcVarA = grc.a(qz1.M(new InflaterInputStream(new m81(ku2Var, qz1Var), inflater, 4096)));
                    inflater.reset();
                    int iG = qz1Var.G();
                    if (iG > 0) {
                        qz1Var.L(iG);
                    }
                    qz1Var.F(iM1);
                } catch (Throwable th) {
                    inflater.reset();
                    throw th;
                }
            } else {
                inflater.setInput(qz1Var.J(iE0));
                try {
                    grcVarA = grc.a(qz1.M(new m81((Closeable) ku2Var, (byte) 2)));
                    inflater.reset();
                } catch (Throwable th2) {
                    inflater.reset();
                    throw th2;
                }
            }
            ku2Var.close();
            return new orc(grcVarA, ercVarZ);
        } catch (Throwable th3) {
            try {
                ku2Var.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
