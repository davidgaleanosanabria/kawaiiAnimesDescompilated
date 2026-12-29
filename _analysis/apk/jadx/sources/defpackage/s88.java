package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class s88 {
    public final HashMap a;
    public final HashMap b;

    public s88(u88 u88Var) {
        this.a = new HashMap(u88Var.a);
        this.b = new HashMap(u88Var.b);
    }

    public final void a(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = this.b;
        HashMap map2 = this.a;
        zh8 zh8Var = new zh8(byteArrayOutputStream, map2, map);
        of7 of7Var = (of7) map2.get(obj.getClass());
        if (of7Var != null) {
            of7Var.a(obj, zh8Var);
            return;
        }
        throw new wm3("No encoder for " + obj.getClass());
    }

    public s88() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    public s88(HashMap map, HashMap map2) {
        this.a = map;
        this.b = map2;
    }
}
