package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j5c {
    protected transient int zza;

    public final byte[] a() {
        try {
            int iC = ((f6c) this).c(null);
            if (iC == 0) {
                return n6c.a;
            }
            byte[] bArr = new byte[iC];
            s5c s5cVar = new s5c(iC, bArr);
            ((f6c) this).f(s5cVar);
            s5cVar.E0();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            rz1.z(sb, "Serializing ", name, " to a ", "byte array");
            sb.append(" threw an IOException (should never happen).");
            l24.o(sb.toString(), e);
            return null;
        }
    }

    public final void b(OutputStream outputStream) throws IOException {
        f6c f6cVar = (f6c) this;
        int iC = f6cVar.c(null);
        if (iC > 4096) {
            iC = 4096;
        }
        x5c x5cVar = new x5c(outputStream, iC);
        f6cVar.f(x5cVar);
        if (x5cVar.G > 0) {
            x5cVar.l1();
        }
    }

    public abstract int c(i7c i7cVar);
}
