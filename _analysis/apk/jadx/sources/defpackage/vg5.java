package defpackage;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vg5 implements um3 {
    public static final tg5 f;
    public static final tg5 g;
    public final HashMap a;
    public final HashMap b;
    public final sg5 c;
    public boolean d;
    public static final sg5 e = new sg5((byte) 0);
    public static final ug5 h = new ug5();

    /* JADX WARN: Type inference failed for: r0v1, types: [tg5] */
    /* JADX WARN: Type inference failed for: r0v2, types: [tg5] */
    static {
        final byte b = 0;
        f = new ljb() { // from class: tg5
            @Override // defpackage.tm3
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((mjb) obj2).b((String) obj);
                        break;
                    default:
                        ((mjb) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new ljb() { // from class: tg5
            @Override // defpackage.tm3
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((mjb) obj2).b((String) obj);
                        break;
                    default:
                        ((mjb) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public vg5() {
        HashMap map = new HashMap();
        this.a = map;
        HashMap map2 = new HashMap();
        this.b = map2;
        this.c = e;
        this.d = false;
        map2.put(String.class, f);
        map.remove(String.class);
        map2.put(Boolean.class, g);
        map.remove(Boolean.class);
        map2.put(Date.class, h);
        map.remove(Date.class);
    }

    public final um3 a(Class cls, of7 of7Var) {
        this.a.put(cls, of7Var);
        this.b.remove(cls);
        return this;
    }
}
