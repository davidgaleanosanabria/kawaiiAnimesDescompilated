package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class bpa {
    public static final bpa D;
    public static final bpa E;
    public static final bpa F;
    public static final bpa G;
    public static final bpa H;
    public static final bpa I;
    public static final bpa J;
    public static final /* synthetic */ bpa[] K;

    static {
        bpa bpaVar = new bpa("Doctype", 0);
        D = bpaVar;
        bpa bpaVar2 = new bpa("StartTag", 1);
        E = bpaVar2;
        bpa bpaVar3 = new bpa("EndTag", 2);
        F = bpaVar3;
        bpa bpaVar4 = new bpa("Comment", 3);
        G = bpaVar4;
        bpa bpaVar5 = new bpa("Character", 4);
        H = bpaVar5;
        bpa bpaVar6 = new bpa("XmlDecl", 5);
        I = bpaVar6;
        bpa bpaVar7 = new bpa("EOF", 6);
        J = bpaVar7;
        K = new bpa[]{bpaVar, bpaVar2, bpaVar3, bpaVar4, bpaVar5, bpaVar6, bpaVar7};
    }

    public static bpa valueOf(String str) {
        return (bpa) Enum.valueOf(bpa.class, str);
    }

    public static bpa[] values() {
        return (bpa[]) K.clone();
    }
}
