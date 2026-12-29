package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class elb {
    public static final elb D;
    public static final /* synthetic */ elb[] E;

    /* JADX INFO: Fake field, exist only in values array */
    elb EF0;

    static {
        elb elbVar = new elb("STRICT", 0);
        elb elbVar2 = new elb("LOG", 1);
        elb elbVar3 = new elb("QUIET", 2);
        D = elbVar3;
        E = new elb[]{elbVar, elbVar2, elbVar3};
    }

    public static elb valueOf(String str) {
        return (elb) Enum.valueOf(elb.class, str);
    }

    public static elb[] values() {
        return (elb[]) E.clone();
    }
}
