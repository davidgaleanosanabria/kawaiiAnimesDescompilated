package defpackage;

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class d62 {
    public static final d62 D;
    public static final HashMap E;
    public static final /* synthetic */ d62[] F;

    /* JADX INFO: Fake field, exist only in values array */
    d62 EF0;

    static {
        d62 d62Var = new d62("X86_32", 0);
        d62 d62Var2 = new d62("X86_64", 1);
        d62 d62Var3 = new d62("ARM_UNKNOWN", 2);
        d62 d62Var4 = new d62("PPC", 3);
        d62 d62Var5 = new d62("PPC64", 4);
        d62 d62Var6 = new d62("ARMV6", 5);
        d62 d62Var7 = new d62("ARMV7", 6);
        d62 d62Var8 = new d62("UNKNOWN", 7);
        D = d62Var8;
        d62 d62Var9 = new d62("ARMV7S", 8);
        d62 d62Var10 = new d62("ARM64", 9);
        F = new d62[]{d62Var, d62Var2, d62Var3, d62Var4, d62Var5, d62Var6, d62Var7, d62Var8, d62Var9, d62Var10};
        HashMap map = new HashMap(4);
        E = map;
        map.put("armeabi-v7a", d62Var7);
        map.put("armeabi", d62Var6);
        map.put("arm64-v8a", d62Var10);
        map.put("x86", d62Var);
    }

    public static d62 valueOf(String str) {
        return (d62) Enum.valueOf(d62.class, str);
    }

    public static d62[] values() {
        return (d62[]) F.clone();
    }
}
