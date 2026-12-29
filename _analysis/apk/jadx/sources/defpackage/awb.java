package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class awb {
    public static final awb D;
    public static final awb E;
    public static final awb F;
    public static final awb G;
    public static final awb H;
    public static final awb I;
    public static final awb J;
    public static final awb K;
    public static final awb L;
    public static final /* synthetic */ awb[] M;

    static {
        awb awbVar = new awb("INT", 0);
        D = awbVar;
        awb awbVar2 = new awb("LONG", 1);
        E = awbVar2;
        awb awbVar3 = new awb("FLOAT", 2);
        F = awbVar3;
        awb awbVar4 = new awb("DOUBLE", 3);
        G = awbVar4;
        awb awbVar5 = new awb("BOOLEAN", 4);
        H = awbVar5;
        awb awbVar6 = new awb("STRING", 5);
        I = awbVar6;
        nd1 nd1Var = qd1.E;
        awb awbVar7 = new awb("BYTE_STRING", 6);
        J = awbVar7;
        awb awbVar8 = new awb("ENUM", 7);
        K = awbVar8;
        awb awbVar9 = new awb("MESSAGE", 8);
        L = awbVar9;
        M = new awb[]{awbVar, awbVar2, awbVar3, awbVar4, awbVar5, awbVar6, awbVar7, awbVar8, awbVar9};
    }

    public static awb valueOf(String str) {
        return (awb) Enum.valueOf(awb.class, str);
    }

    public static awb[] values() {
        return (awb[]) M.clone();
    }
}
