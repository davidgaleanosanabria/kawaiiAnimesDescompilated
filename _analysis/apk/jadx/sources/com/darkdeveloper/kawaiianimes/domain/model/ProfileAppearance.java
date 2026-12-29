package com.darkdeveloper.kawaiianimes.domain.model;

import defpackage.bj0;
import defpackage.c87;
import defpackage.e02;
import defpackage.e5a;
import defpackage.e66;
import defpackage.et8;
import defpackage.f02;
import defpackage.fu2;
import defpackage.hib;
import defpackage.je2;
import defpackage.ll7;
import defpackage.of9;
import defpackage.rz1;
import defpackage.sf9;
import defpackage.vc5;
import defpackage.vec;
import defpackage.yf9;
import defpackage.yz5;
import defpackage.zq8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002>?B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBQ\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0010\u0010\u001c\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJH\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0017J\u0010\u0010!\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%J'\u0010.\u001a\u00020+2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b,\u0010-R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010/\u0012\u0004\b1\u00102\u001a\u0004\b0\u0010\u0017R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010/\u0012\u0004\b4\u00102\u001a\u0004\b3\u0010\u0017R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00105\u0012\u0004\b7\u00102\u001a\u0004\b6\u0010\u001aR \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010/\u0012\u0004\b9\u00102\u001a\u0004\b8\u0010\u0017R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010:\u0012\u0004\b<\u00102\u001a\u0004\b;\u0010\u001d¨\u0006@"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "", "", "avatarFrameId", "nameStyleId", "", "nameColors", "nameEffectId", "", "animationsEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Z)V", "", "seen0", "Lsf9;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLsf9;)V", "normalized", "()Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "premium", "forMembership", "(Z)Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "component5", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Z)Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lje2;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "Loab;", "write$Self$KawaiiAnimesKMP_composeApp", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Lje2;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getAvatarFrameId", "getAvatarFrameId$annotations", "()V", "getNameStyleId", "getNameStyleId$annotations", "Ljava/util/List;", "getNameColors", "getNameColors$annotations", "getNameEffectId", "getNameEffectId$annotations", "Z", "getAnimationsEnabled", "getAnimationsEnabled$annotations", "Companion", "com/darkdeveloper/kawaiianimes/domain/model/b", "$serializer", "KawaiiAnimesKMP:composeApp"}, k = 1, mv = {2, 4, 0}, xi = 48)
@of9
public final /* data */ class ProfileAppearance {
    public static final int $stable = 8;
    private static final zq8 COLOR;
    private static final List<String> FRAME_IDS;
    private static final List<String> FREE_FRAME_IDS;
    private static final List<String> NAME_EFFECTS;
    private static final List<String> NAME_STYLES;
    private final boolean animationsEnabled;
    private final String avatarFrameId;
    private final List<String> nameColors;
    private final String nameEffectId;
    private final String nameStyleId;
    public static final b Companion = new b();
    private static final yz5[] $childSerializers = {null, null, hib.D(e66.E, new c87(22)), null, null};

    static {
        List<String> listH = vec.H("none", "basic_sakura", "basic_stars", "basic_leaf", "basic_fire", "basic_wave", "basic_orbit", "basic_air", "basic_earth", "basic_electro", "basic_light");
        FREE_FRAME_IDS = listH;
        FRAME_IDS = e02.H0(vec.H("none", "gold", "slime", "sakura", "wistoria", "black_clover", "shield_hero", "dragon", "phoenix", "archangel", "tonikawa", "mushoku_tensei", "naruto", "one_piece", "dragon_ball", "kimetsu_no_yaiba", "gojo", "bleach", "eminence_in_shadow", "attack_on_titan", "solo_leveling", "sailor_moon"), e02.n0(listH, 1));
        NAME_STYLES = vec.H("solid", "gradient");
        NAME_EFFECTS = vec.H("none", "shimmer", "flow", "pulse");
        COLOR = new zq8("^#[0-9a-fA-F]{6}$");
    }

    public /* synthetic */ ProfileAppearance(int i, String str, String str2, List list, String str3, boolean z, sf9 sf9Var) {
        this.avatarFrameId = (i & 1) == 0 ? "gold" : str;
        if ((i & 2) == 0) {
            this.nameStyleId = "solid";
        } else {
            this.nameStyleId = str2;
        }
        if ((i & 4) == 0) {
            this.nameColors = vec.G("#FFFFFF");
        } else {
            this.nameColors = list;
        }
        if ((i & 8) == 0) {
            this.nameEffectId = "none";
        } else {
            this.nameEffectId = str3;
        }
        if ((i & 16) == 0) {
            this.animationsEnabled = true;
        } else {
            this.animationsEnabled = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new bj0(e5a.a, (byte) 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileAppearance copy$default(ProfileAppearance profileAppearance, String str, String str2, List list, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = profileAppearance.avatarFrameId;
        }
        if ((i & 2) != 0) {
            str2 = profileAppearance.nameStyleId;
        }
        if ((i & 4) != 0) {
            list = profileAppearance.nameColors;
        }
        if ((i & 8) != 0) {
            str3 = profileAppearance.nameEffectId;
        }
        if ((i & 16) != 0) {
            z = profileAppearance.animationsEnabled;
        }
        boolean z2 = z;
        List list2 = list;
        return profileAppearance.copy(str, str2, list2, str3, z2);
    }

    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ProfileAppearance self, je2 output, SerialDescriptor serialDesc) {
        yz5[] yz5VarArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !vc5.c(self.avatarFrameId, "gold")) {
            output.encodeStringElement(serialDesc, 0, self.avatarFrameId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !vc5.c(self.nameStyleId, "solid")) {
            output.encodeStringElement(serialDesc, 1, self.nameStyleId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !vc5.c(self.nameColors, vec.G("#FFFFFF"))) {
            output.encodeSerializableElement(serialDesc, 2, (yf9) yz5VarArr[2].getValue(), self.nameColors);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !vc5.c(self.nameEffectId, "none")) {
            output.encodeStringElement(serialDesc, 3, self.nameEffectId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !self.animationsEnabled) {
            output.encodeBooleanElement(serialDesc, 4, self.animationsEnabled);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAvatarFrameId() {
        return this.avatarFrameId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNameStyleId() {
        return this.nameStyleId;
    }

    public final List<String> component3() {
        return this.nameColors;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNameEffectId() {
        return this.nameEffectId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAnimationsEnabled() {
        return this.animationsEnabled;
    }

    public final ProfileAppearance copy(String avatarFrameId, String nameStyleId, List<String> nameColors, String nameEffectId, boolean animationsEnabled) {
        avatarFrameId.getClass();
        nameStyleId.getClass();
        nameColors.getClass();
        nameEffectId.getClass();
        return new ProfileAppearance(avatarFrameId, nameStyleId, nameColors, nameEffectId, animationsEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileAppearance)) {
            return false;
        }
        ProfileAppearance profileAppearance = (ProfileAppearance) other;
        return vc5.c(this.avatarFrameId, profileAppearance.avatarFrameId) && vc5.c(this.nameStyleId, profileAppearance.nameStyleId) && vc5.c(this.nameColors, profileAppearance.nameColors) && vc5.c(this.nameEffectId, profileAppearance.nameEffectId) && this.animationsEnabled == profileAppearance.animationsEnabled;
    }

    public final ProfileAppearance forMembership(boolean premium) {
        ProfileAppearance profileAppearanceNormalized = normalized();
        if (premium) {
            return profileAppearanceNormalized;
        }
        String str = profileAppearanceNormalized.avatarFrameId;
        if (!FREE_FRAME_IDS.contains(str)) {
            str = null;
        }
        if (str == null) {
            str = "none";
        }
        return new ProfileAppearance(str, (String) null, vec.G(e02.s0(profileAppearanceNormalized.nameColors)), (String) null, false, 10, (fu2) null);
    }

    public final boolean getAnimationsEnabled() {
        return this.animationsEnabled;
    }

    public final String getAvatarFrameId() {
        return this.avatarFrameId;
    }

    public final List<String> getNameColors() {
        return this.nameColors;
    }

    public final String getNameEffectId() {
        return this.nameEffectId;
    }

    public final String getNameStyleId() {
        return this.nameStyleId;
    }

    public int hashCode() {
        return Boolean.hashCode(this.animationsEnabled) + ll7.e(ll7.g(this.nameColors, ll7.e(this.avatarFrameId.hashCode() * 31, 31, this.nameStyleId), 31), 31, this.nameEffectId);
    }

    public final ProfileAppearance normalized() {
        String str = this.nameStyleId;
        if (!NAME_STYLES.contains(str)) {
            str = null;
        }
        String str2 = str == null ? "solid" : str;
        List<String> list = this.nameColors;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (COLOR.f((String) obj)) {
                arrayList.add(obj);
            }
        }
        List listS0 = e02.S0(arrayList, 3);
        List arrayList2 = new ArrayList(f02.a0(listS0, 10));
        Iterator it = listS0.iterator();
        while (it.hasNext()) {
            String upperCase = ((String) it.next()).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            arrayList2.add(upperCase);
        }
        if (str2.equals("solid")) {
            String str3 = (String) e02.u0(arrayList2);
            if (str3 == null) {
                str3 = "#FFFFFF";
            }
            arrayList2 = vec.G(str3);
        } else if (arrayList2.size() < 2) {
            arrayList2 = vec.H("#F48FB1", "#B39DDB");
        }
        List list2 = arrayList2;
        String str4 = this.avatarFrameId;
        if (!FRAME_IDS.contains(str4) && !et8.a.contains(str4)) {
            str4 = null;
        }
        if (str4 == null) {
            str4 = "gold";
        }
        String str5 = str4;
        String str6 = this.nameEffectId;
        String str7 = NAME_EFFECTS.contains(str6) ? str6 : null;
        if (str7 == null) {
            str7 = "none";
        }
        return copy$default(this, str5, str2, list2, str7, false, 16, null);
    }

    public String toString() {
        String str = this.avatarFrameId;
        String str2 = this.nameStyleId;
        List<String> list = this.nameColors;
        String str3 = this.nameEffectId;
        boolean z = this.animationsEnabled;
        StringBuilder sbS = rz1.s("ProfileAppearance(avatarFrameId=", str, ", nameStyleId=", str2, ", nameColors=");
        sbS.append(list);
        sbS.append(", nameEffectId=");
        sbS.append(str3);
        sbS.append(", animationsEnabled=");
        return ll7.p(")", sbS, z);
    }

    public static /* synthetic */ void getAnimationsEnabled$annotations() {
    }

    public static /* synthetic */ void getAvatarFrameId$annotations() {
    }

    public static /* synthetic */ void getNameColors$annotations() {
    }

    public static /* synthetic */ void getNameEffectId$annotations() {
    }

    public static /* synthetic */ void getNameStyleId$annotations() {
    }

    public ProfileAppearance() {
        this((String) null, (String) null, (List) null, (String) null, false, 31, (fu2) null);
    }

    public ProfileAppearance(String str, String str2, List<String> list, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        list.getClass();
        str3.getClass();
        this.avatarFrameId = str;
        this.nameStyleId = str2;
        this.nameColors = list;
        this.nameEffectId = str3;
        this.animationsEnabled = z;
    }

    public /* synthetic */ ProfileAppearance(String str, String str2, List list, String str3, boolean z, int i, fu2 fu2Var) {
        this((i & 1) != 0 ? "gold" : str, (i & 2) != 0 ? "solid" : str2, (i & 4) != 0 ? vec.G("#FFFFFF") : list, (i & 8) != 0 ? "none" : str3, (i & 16) != 0 ? true : z);
    }
}
