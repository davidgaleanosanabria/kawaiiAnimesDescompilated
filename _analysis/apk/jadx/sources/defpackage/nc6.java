package defpackage;

import com.unity3d.ads.AdFormat;
import com.unity3d.ads.MediationInfo;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class nc6 {
    public final String a;
    public final String b;
    public final String c;
    public final MediationInfo d;
    public final Map e;
    public final ic6 f;
    public final AdFormat g;

    public nc6(String str, String str2, String str3, MediationInfo mediationInfo, Map map, AdFormat adFormat, int i) {
        ic6 ic6Var = (i & 32) != 0 ? ic6.D : ic6.E;
        adFormat = (i & 64) != 0 ? AdFormat.UNSPECIFIED : adFormat;
        str.getClass();
        map.getClass();
        adFormat.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = mediationInfo;
        this.e = map;
        this.f = ic6Var;
        this.g = adFormat;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nc6)) {
            return false;
        }
        nc6 nc6Var = (nc6) obj;
        return vc5.c(this.a, nc6Var.a) && vc5.c(this.b, nc6Var.b) && vc5.c(this.c, nc6Var.c) && vc5.c(this.d, nc6Var.d) && this.e.equals(nc6Var.e) && this.f == nc6Var.f && this.g == nc6Var.g;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MediationInfo mediationInfo = this.d;
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((iHashCode3 + (mediationInfo != null ? mediationInfo.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "LoadConfigurationInternal(placementId=" + this.a + ", adMarkup=" + this.b + ", mediationAdUnitId=" + this.c + ", mediationInfo=" + this.d + ", extras=" + this.e + ", adType=" + this.f + ", adFormat=" + this.g + ')';
    }
}
