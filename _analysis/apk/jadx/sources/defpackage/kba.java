package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class kba {
    public static final kba D;
    public static final kba E;
    public static final kba F;
    public static final kba G;
    public static final kba H;
    public static final kba I;
    public static final /* synthetic */ kba[] J;

    static {
        kba kbaVar = new kba("Connecting", 0);
        D = kbaVar;
        kba kbaVar2 = new kba("FetchingCatalog", 1);
        E = kbaVar2;
        kba kbaVar3 = new kba("SavingAnimes", 2);
        F = kbaVar3;
        kba kbaVar4 = new kba("SavingEpisodes", 3);
        G = kbaVar4;
        kba kbaVar5 = new kba("SavingPlayers", 4);
        H = kbaVar5;
        kba kbaVar6 = new kba("SyncingLists", 5);
        kba kbaVar7 = new kba("SyncingProgress", 6);
        kba kbaVar8 = new kba("Done", 7);
        I = kbaVar8;
        J = new kba[]{kbaVar, kbaVar2, kbaVar3, kbaVar4, kbaVar5, kbaVar6, kbaVar7, kbaVar8};
    }

    public static kba valueOf(String str) {
        return (kba) Enum.valueOf(kba.class, str);
    }

    public static kba[] values() {
        return (kba[]) J.clone();
    }
}
