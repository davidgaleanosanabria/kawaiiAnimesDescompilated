package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class u2a {
    public static final u2a D;
    public static final u2a E;
    public static final u2a F;
    public static final u2a G;
    public static final u2a H;
    public static final u2a I;
    public static final /* synthetic */ u2a[] J;

    static {
        u2a u2aVar = new u2a("COULDNT_SET_VALUE", 0);
        D = u2aVar;
        u2a u2aVar2 = new u2a("COULDNT_GET_VALUE", 1);
        E = u2aVar2;
        u2a u2aVar3 = new u2a("COULDNT_WRITE_STORAGE_TO_CACHE", 2);
        F = u2aVar3;
        u2a u2aVar4 = new u2a("COULDNT_CLEAR_STORAGE", 3);
        G = u2aVar4;
        u2a u2aVar5 = new u2a("COULDNT_GET_STORAGE", 4);
        H = u2aVar5;
        u2a u2aVar6 = new u2a("COULDNT_DELETE_VALUE", 5);
        I = u2aVar6;
        J = new u2a[]{u2aVar, u2aVar2, u2aVar3, u2aVar4, u2aVar5, u2aVar6};
    }

    public static u2a valueOf(String str) {
        return (u2a) Enum.valueOf(u2a.class, str);
    }

    public static u2a[] values() {
        return (u2a[]) J.clone();
    }
}
