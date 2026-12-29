package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class t42 {
    public static ux1 a(String str) {
        if (str == null) {
            return ux1.MEDIATION_PROVIDER_UNSPECIFIED;
        }
        if (!y5a.B0(str, "AppLovinSdk", true)) {
            if (str.equalsIgnoreCase("AdMob")) {
                return ux1.MEDIATION_PROVIDER_ADMOB;
            }
            if (!str.equalsIgnoreCase("MAX")) {
                return str.equalsIgnoreCase("ironSource") ? ux1.MEDIATION_PROVIDER_LEVELPLAY : ux1.MEDIATION_PROVIDER_CUSTOM;
            }
        }
        return ux1.MEDIATION_PROVIDER_MAX;
    }
}
