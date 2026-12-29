package defpackage;

import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class uk7 {
    public static final uk7 D;
    public static final uk7 E;
    public static final uk7 F;
    public static final uk7 G;
    public static final uk7 H;
    public static final uk7 I;
    public static final uk7 J;
    public static final uk7 K;
    public static final uk7 L;
    public static final uk7 M;
    public static final uk7 N;
    public static final uk7 O;
    public static final uk7 P;
    public static final uk7 Q;
    public static final uk7 R;
    public static final /* synthetic */ uk7[] S;

    static {
        uk7 uk7Var = new uk7("UNKNOWN", 0);
        D = uk7Var;
        uk7 uk7Var2 = new uk7("INITIALIZATION", 1);
        E = uk7Var2;
        uk7 uk7Var3 = new uk7("LOAD", 2);
        F = uk7Var3;
        uk7 uk7Var4 = new uk7("LOAD_HEADER_BIDDING", 3);
        G = uk7Var4;
        uk7 uk7Var5 = new uk7("SHOW", 4);
        H = uk7Var5;
        uk7 uk7Var6 = new uk7("REFRESH", 5);
        I = uk7Var6;
        uk7 uk7Var7 = new uk7("AD_VIEWER_REQUEST", 6);
        J = uk7Var7;
        uk7 uk7Var8 = new uk7("PRIVACY_UPDATE", 7);
        K = uk7Var8;
        uk7 uk7Var9 = new uk7("INITIALIZATION_COMPLETED", 8);
        L = uk7Var9;
        uk7 uk7Var10 = new uk7("TRANSACTION_EVENT", 9);
        M = uk7Var10;
        uk7 uk7Var11 = new uk7("AD_REVENUE_EVENT", 10);
        N = uk7Var11;
        uk7 uk7Var12 = new uk7("LIFECYCLE_EVENT", 11);
        O = uk7Var12;
        uk7 uk7Var13 = new uk7("GET_TOKEN", 12);
        uk7 uk7Var14 = new uk7("DIAGNOSTIC_EVENT", 13);
        P = uk7Var14;
        uk7 uk7Var15 = new uk7("OPERATIVE_EVENT", 14);
        Q = uk7Var15;
        uk7 uk7Var16 = new uk7("UNIVERSAL_EVENT", 15);
        R = uk7Var16;
        S = new uk7[]{uk7Var, uk7Var2, uk7Var3, uk7Var4, uk7Var5, uk7Var6, uk7Var7, uk7Var8, uk7Var9, uk7Var10, uk7Var11, uk7Var12, uk7Var13, uk7Var14, uk7Var15, uk7Var16};
    }

    public static uk7 valueOf(String str) {
        return (uk7) Enum.valueOf(uk7.class, str);
    }

    public static uk7[] values() {
        return (uk7[]) S.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        String string = super.toString();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        return lowerCase;
    }
}
