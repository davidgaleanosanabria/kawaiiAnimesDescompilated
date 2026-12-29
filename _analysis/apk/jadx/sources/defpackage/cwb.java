package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class cwb {
    public static final cwb D;
    public static final cwb E;
    public static final cwb F;
    public static final cwb G;
    public static final cwb H;
    public static final cwb I;
    public static final cwb J;
    public static final cwb K;
    public static final cwb L;
    public static final /* synthetic */ cwb[] M;

    static {
        cwb cwbVar = new cwb("INT", 0);
        D = cwbVar;
        cwb cwbVar2 = new cwb("LONG", 1);
        E = cwbVar2;
        cwb cwbVar3 = new cwb("FLOAT", 2);
        F = cwbVar3;
        cwb cwbVar4 = new cwb("DOUBLE", 3);
        G = cwbVar4;
        cwb cwbVar5 = new cwb("BOOLEAN", 4);
        H = cwbVar5;
        cwb cwbVar6 = new cwb("STRING", 5);
        I = cwbVar6;
        od1 od1Var = ld1.E;
        cwb cwbVar7 = new cwb("BYTE_STRING", 6);
        J = cwbVar7;
        cwb cwbVar8 = new cwb("ENUM", 7);
        K = cwbVar8;
        cwb cwbVar9 = new cwb("MESSAGE", 8);
        L = cwbVar9;
        M = new cwb[]{cwbVar, cwbVar2, cwbVar3, cwbVar4, cwbVar5, cwbVar6, cwbVar7, cwbVar8, cwbVar9};
    }

    public static cwb valueOf(String str) {
        return (cwb) Enum.valueOf(cwb.class, str);
    }

    public static cwb[] values() {
        return (cwb[]) M.clone();
    }
}
