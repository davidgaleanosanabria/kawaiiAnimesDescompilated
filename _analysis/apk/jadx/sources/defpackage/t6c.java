package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public enum t6c {
    VOID(Void.class),
    INT(Integer.class),
    LONG(Long.class),
    FLOAT(Float.class),
    DOUBLE(Double.class),
    BOOLEAN(Boolean.class),
    STRING(String.class),
    BYTE_STRING(p5c.class),
    ENUM(Integer.class),
    MESSAGE(Object.class);

    public final Class D;

    static {
        o5c o5cVar = p5c.E;
    }

    t6c(Class cls) {
        this.D = cls;
    }
}
