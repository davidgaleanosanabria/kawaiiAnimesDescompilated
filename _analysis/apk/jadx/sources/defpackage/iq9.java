package defpackage;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class iq9 extends idb implements kq9, v5b {
    @Override // defpackage.idb
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public abstract iq9 h0(boolean z);

    public iq9 l0(x5b x5bVar) {
        x5bVar.getClass();
        return this;
    }

    public String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] strArr = {"[", b33.e.w((w90) it.next(), null), "] "};
            for (int i = 0; i < 3; i++) {
                sb.append(strArr[i]);
            }
        }
        sb.append(W());
        if (!I().isEmpty()) {
            e02.y0(I(), sb, ", ", "<", ">", null, 112);
        }
        if (Z()) {
            sb.append("?");
        }
        return sb.toString();
    }
}
