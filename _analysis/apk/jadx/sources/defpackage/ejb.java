package defpackage;

import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class ejb {
    public final dj9 a;
    public final qe9 b;

    public ejb(dj9 dj9Var, qe9 qe9Var) {
        dj9Var.getClass();
        qe9Var.getClass();
        this.a = dj9Var;
        this.b = qe9Var;
    }

    public final void a(Map map, String str, d9 d9Var) {
        int iN;
        map.getClass();
        if (map.isEmpty() || (iN = ((u00) this.a).d().N()) <= 0) {
            return;
        }
        int length = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            Charset charset = kr1.a;
            byte[] bytes = str2.getBytes(charset);
            bytes.getClass();
            int length2 = bytes.length;
            byte[] bytes2 = str3.getBytes(charset);
            bytes2.getClass();
            length += length2 + bytes2.length;
        }
        int i = length / 1024;
        if (i >= iN) {
            jy0.r(this.b, v53.DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE, null, pl6.U0(new no7("source", str), new no7("size_kb", String.valueOf(i))), null, d9Var, null, null, null, 234);
        }
    }
}
