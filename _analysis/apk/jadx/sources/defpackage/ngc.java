package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ngc {
    public static final tr8 p = g45.D("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");
    public final yr8 a;
    public final yr8 b;
    public final er9 c;
    public final char[] d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final String j;
    public final String k;
    public final String l;
    public final boolean m;
    public final boolean n;
    public final boolean o;

    public ngc(SharedPreferences sharedPreferences) {
        int i;
        int i2;
        int i3;
        int i4;
        ht htVarA;
        ecb it;
        a5c a5cVar = a5c.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
        mgc mgcVar = mgc.D;
        a5c a5cVar2 = a5c.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
        mgc mgcVar2 = mgc.E;
        yr8 yr8VarC = yr8.c(7, new Object[]{a5cVar, mgcVar, a5cVar2, mgcVar2, a5c.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE, mgcVar, a5c.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS, mgcVar, a5c.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE, mgcVar2, a5c.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, mgcVar2, a5c.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, mgcVar2}, null);
        int i5 = k45.F;
        er9 er9Var = new er9("CH");
        this.d = new char[5];
        this.a = yr8VarC;
        this.c = er9Var;
        this.o = sharedPreferences.contains("IABTCF_TCString");
        int i6 = -1;
        try {
            i = sharedPreferences.getInt("IABTCF_CmpSdkID", -1);
        } catch (ClassCastException unused) {
            i = -1;
        }
        this.e = i;
        try {
            try {
                try {
                    try {
                        i2 = sharedPreferences.getInt("IABTCF_PolicyVersion", -1);
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            a5c a5cVar3 = (a5c) it.next();
                            int iA = a5cVar3.a();
                            StringBuilder sb = new StringBuilder(String.valueOf(iA).length() + 28);
                            sb.append("IABTCF_PublisherRestrictions");
                            sb.append(iA);
                            String strB = b(sharedPreferences, sb.toString());
                            boolean zIsEmpty = TextUtils.isEmpty(strB);
                            b5c b5cVar = b5c.PURPOSE_RESTRICTION_UNDEFINED;
                            if (!zIsEmpty && strB.length() >= 755) {
                                int iDigit = Character.digit(strB.charAt(754), 10);
                                b5c b5cVar2 = b5c.PURPOSE_RESTRICTION_NOT_ALLOWED;
                                if (iDigit < 0 || iDigit > b5c.values().length || iDigit == 0) {
                                    b5cVar = b5cVar2;
                                } else if (iDigit == 1) {
                                    b5cVar = b5c.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                                } else if (iDigit == 2) {
                                    b5cVar = b5c.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                                }
                            }
                            htVarA.h(a5cVar3, b5cVar);
                        }
                    } catch (ClassCastException unused2) {
                        i2 = -1;
                    }
                    i6 = sharedPreferences.getInt("IABTCF_EnableAdvertiserConsentMode", -1);
                } catch (ClassCastException unused3) {
                }
                i3 = sharedPreferences.getInt("IABTCF_gdprApplies", -1);
            } catch (ClassCastException unused4) {
                i3 = -1;
            }
            i4 = sharedPreferences.getInt("IABTCF_PurposeOneTreatment", -1);
        } catch (ClassCastException unused5) {
            i4 = -1;
        }
        this.h = i2;
        this.g = i3;
        this.i = i4;
        this.f = i6;
        this.j = b(sharedPreferences, "IABTCF_PublisherCC");
        htVarA = yr8.a();
        it = yr8VarC.keySet().iterator();
        this.b = htVarA.b(true);
        this.k = b(sharedPreferences, "IABTCF_PurposeConsents");
        String strB2 = b(sharedPreferences, "IABTCF_VendorConsents");
        if (TextUtils.isEmpty(strB2) || strB2.length() < 755) {
            this.m = false;
        } else {
            this.m = strB2.charAt(754) == '1';
        }
        this.l = b(sharedPreferences, "IABTCF_PurposeLegitimateInterests");
        String strB3 = b(sharedPreferences, "IABTCF_VendorLegitimateInterests");
        if (TextUtils.isEmpty(strB3) || strB3.length() < 755) {
            this.n = false;
        } else {
            this.n = strB3.charAt(754) == '1';
        }
        this.d[0] = '2';
    }

    public static String b(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static final int g(a5c a5cVar) {
        if (a5cVar == a5c.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (a5cVar == a5c.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (a5cVar == a5c.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return a5cVar == a5c.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    public final boolean a(a5c a5cVar) {
        char c;
        mgc mgcVar;
        int iG = g(a5cVar);
        char[] cArr = this.d;
        if (iG > 0 && (this.g != 1 || this.f != 1)) {
            cArr[iG] = '2';
        }
        if (f(a5cVar) == b5c.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c = '3';
        } else {
            if (a5cVar == a5c.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE && this.i == 1) {
                if (this.c.G.equals(this.j)) {
                    if (iG > 0 && cArr[iG] != '2') {
                        cArr[iG] = '1';
                    }
                    return true;
                }
            }
            yr8 yr8Var = this.a;
            if (!yr8Var.containsKey(a5cVar) || (mgcVar = (mgc) yr8Var.get(a5cVar)) == null) {
                c = '0';
            } else {
                int iOrdinal = mgcVar.ordinal();
                b5c b5cVar = b5c.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                if (iOrdinal != 0) {
                    b5c b5cVar2 = b5c.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return f(a5cVar) == b5cVar ? e(a5cVar) : d(a5cVar);
                        }
                        if (iOrdinal == 3) {
                            return f(a5cVar) == b5cVar2 ? d(a5cVar) : e(a5cVar);
                        }
                        c = '0';
                    } else if (f(a5cVar) != b5cVar2) {
                        return e(a5cVar);
                    }
                } else if (f(a5cVar) != b5cVar) {
                    return d(a5cVar);
                }
                c = '8';
            }
        }
        if (iG <= 0 || cArr[iG] == '2') {
            return false;
        }
        cArr[iG] = c;
        return false;
    }

    public final String c(a5c a5cVar) {
        String str = this.k;
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str) || str.length() < a5cVar.a()) ? "0" : String.valueOf(str.charAt(a5cVar.a() - 1));
        String str2 = this.l;
        if (!TextUtils.isEmpty(str2) && str2.length() >= a5cVar.a()) {
            strValueOf = String.valueOf(str2.charAt(a5cVar.a() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    public final boolean d(a5c a5cVar) {
        char c;
        int iG = g(a5cVar);
        char[] cArr = this.d;
        if (this.m) {
            String str = this.k;
            if (str.length() >= a5cVar.a()) {
                char cCharAt = str.charAt(a5cVar.a() - 1);
                boolean z = cCharAt == '1';
                if (iG > 0 && cArr[iG] != '2') {
                    cArr[iG] = cCharAt != '1' ? '6' : '1';
                }
                return z;
            }
            c = '0';
        } else {
            c = '4';
        }
        if (iG > 0 && cArr[iG] != '2') {
            cArr[iG] = c;
        }
        return false;
    }

    public final boolean e(a5c a5cVar) {
        char c;
        int iG = g(a5cVar);
        char[] cArr = this.d;
        if (this.n) {
            String str = this.l;
            if (str.length() >= a5cVar.a()) {
                char cCharAt = str.charAt(a5cVar.a() - 1);
                boolean z = cCharAt == '1';
                if (iG > 0 && cArr[iG] != '2') {
                    cArr[iG] = cCharAt != '1' ? '7' : '1';
                }
                return z;
            }
            c = '0';
        } else {
            c = '5';
        }
        if (iG > 0 && cArr[iG] != '2') {
            cArr[iG] = c;
        }
        return false;
    }

    public final b5c f(a5c a5cVar) {
        Object obj = this.b.get(a5cVar);
        if (obj == null) {
            obj = b5c.PURPOSE_RESTRICTION_UNDEFINED;
        }
        return (b5c) obj;
    }
}
