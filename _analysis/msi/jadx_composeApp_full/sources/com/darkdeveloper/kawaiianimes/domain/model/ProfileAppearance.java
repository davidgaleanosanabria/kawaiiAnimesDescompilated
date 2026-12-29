package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ProfileAppearance.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance.class */
@StabilityInferred(parameters = 0)
@Serializable
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002<=B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bBQ\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\u0006\u0010&\u001a\u00020\u0000J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\tJ\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003JA\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010/\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u00020\rHÖ\u0081\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004J)\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001b\u0002\b;¢\u0006\u0002\b:R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R0\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001e¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u001dR*\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(!¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0014R*\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(%¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0012\u001a\u0004\b#\u0010$Ê\u0001\u0002\b?Ê\u0001\f\b@\u0012\b\bA\u0012\u0004\b\u0003\u0010\u0000¨\u0006>"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "", "avatarFrameId", "", "nameStyleId", "nameColors", "", "nameEffectId", "animationsEnabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAvatarFrameId$annotations", "()V", "getAvatarFrameId", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "avatar_frame_id", "getNameStyleId$annotations", "getNameStyleId", "name_style_id", "getNameColors$annotations", "getNameColors", "()Ljava/util/List;", "name_colors", "getNameEffectId$annotations", "getNameEffectId", "name_effect_id", "getAnimationsEnabled$annotations", "getAnimationsEnabled", "()Z", "animations_enabled", "normalized", "forMembership", "premium", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "Companion", "$serializer", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nProfileAppearance.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileAppearance.kt\ncom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1#2:49\n777#3:50\n873#3,2:51\n1745#3:53\n1820#3,3:54\n*S KotlinDebug\n*F\n+ 1 ProfileAppearance.kt\ncom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance\n*L\n17#1:50\n17#1:51,2\n17#1:53\n17#1:54,3\n*E\n"})
public final /* data */ class ProfileAppearance {
    private final String avatarFrameId;
    private final String nameStyleId;
    private final List<String> nameColors;
    private final String nameEffectId;
    private final boolean animationsEnabled;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    @JvmField
    public static final int $stable = 8;

    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }), null, null};
    private static final List<String> FREE_FRAME_IDS = CollectionsKt.listOf(new String[]{"none", "basic_sakura", "basic_stars", "basic_leaf", "basic_fire", "basic_wave", "basic_orbit", "basic_air", "basic_earth", "basic_electro", "basic_light"});
    private static final List<String> FRAME_IDS = CollectionsKt.plus(CollectionsKt.listOf(new String[]{"none", "gold", "slime", "sakura", "wistoria", "black_clover", "shield_hero", "dragon", "phoenix", "archangel", "tonikawa", "mushoku_tensei", "naruto", "one_piece", "dragon_ball", "kimetsu_no_yaiba", "gojo", "bleach", "eminence_in_shadow", "attack_on_titan", "solo_leveling", "sailor_moon"}), CollectionsKt.drop(FREE_FRAME_IDS, 1));
    private static final List<String> NAME_STYLES = CollectionsKt.listOf(new String[]{"solid", "gradient"});
    private static final List<String> NAME_EFFECTS = CollectionsKt.listOf(new String[]{"none", "shimmer", "flow", "pulse"});
    private static final Regex COLOR = new Regex("^#[0-9a-fA-F]{6}$");

    private static /* synthetic */ void getAvatarFrameId$annotations() {
    }

    private static /* synthetic */ void getNameStyleId$annotations() {
    }

    private static /* synthetic */ void getNameColors$annotations() {
    }

    private static /* synthetic */ void getNameEffectId$annotations() {
    }

    private static /* synthetic */ void getAnimationsEnabled$annotations() {
    }

    private String component1() {
        return this.avatarFrameId;
    }

    private String component2() {
        return this.nameStyleId;
    }

    private List<String> component3() {
        return this.nameColors;
    }

    private String component4() {
        return this.nameEffectId;
    }

    private boolean component5() {
        return this.animationsEnabled;
    }

    private static ProfileAppearance copy(String avatarFrameId, String nameStyleId, List<String> nameColors, String nameEffectId, boolean animationsEnabled) {
        Intrinsics.checkNotNullParameter(avatarFrameId, "avatarFrameId");
        Intrinsics.checkNotNullParameter(nameStyleId, "nameStyleId");
        Intrinsics.checkNotNullParameter(nameColors, "nameColors");
        Intrinsics.checkNotNullParameter(nameEffectId, "nameEffectId");
        return new ProfileAppearance(avatarFrameId, nameStyleId, nameColors, nameEffectId, animationsEnabled);
    }

    public static /* synthetic */ ProfileAppearance copy$default$42ed7c4f(ProfileAppearance profileAppearance, String str, String str2, List list, String str3, boolean z, int i) {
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
        return copy(str, str2, list, str3, z);
    }

    public final String toString() {
        return "ProfileAppearance(avatarFrameId=" + this.avatarFrameId + ", nameStyleId=" + this.nameStyleId + ", nameColors=" + this.nameColors + ", nameEffectId=" + this.nameEffectId + ", animationsEnabled=" + this.animationsEnabled + ")";
    }

    public final int hashCode() {
        return (((((((this.avatarFrameId.hashCode() * 31) + this.nameStyleId.hashCode()) * 31) + this.nameColors.hashCode()) * 31) + this.nameEffectId.hashCode()) * 31) + Boolean.hashCode(this.animationsEnabled);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileAppearance)) {
            return false;
        }
        ProfileAppearance profileAppearance = (ProfileAppearance) other;
        return Intrinsics.areEqual(this.avatarFrameId, profileAppearance.avatarFrameId) && Intrinsics.areEqual(this.nameStyleId, profileAppearance.nameStyleId) && Intrinsics.areEqual(this.nameColors, profileAppearance.nameColors) && Intrinsics.areEqual(this.nameEffectId, profileAppearance.nameEffectId) && this.animationsEnabled == profileAppearance.animationsEnabled;
    }

    public ProfileAppearance() {
        this((String) null, (String) null, (List) null, (String) null, false, 31);
    }

    private ProfileAppearance(String avatarFrameId, String nameStyleId, List<String> list, String nameEffectId, boolean animationsEnabled) {
        Intrinsics.checkNotNullParameter(avatarFrameId, "avatarFrameId");
        Intrinsics.checkNotNullParameter(nameStyleId, "nameStyleId");
        Intrinsics.checkNotNullParameter(list, "nameColors");
        Intrinsics.checkNotNullParameter(nameEffectId, "nameEffectId");
        this.avatarFrameId = avatarFrameId;
        this.nameStyleId = nameStyleId;
        this.nameColors = list;
        this.nameEffectId = nameEffectId;
        this.animationsEnabled = animationsEnabled;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ProfileAppearance self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        boolean z = output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.avatarFrameId, "gold");
        if (z) {
            output.encodeStringElement(serialDesc, 0, self.avatarFrameId);
        }
        boolean z2 = output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.nameStyleId, "solid");
        if (z2) {
            output.encodeStringElement(serialDesc, 1, self.nameStyleId);
        }
        boolean z3 = output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.nameColors, CollectionsKt.listOf("#FFFFFF"));
        if (z3) {
            output.encodeSerializableElement(serialDesc, 2, (SerializationStrategy) lazyArr[2].getValue(), self.nameColors);
        }
        boolean z4 = output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.nameEffectId, "none");
        if (z4) {
            output.encodeStringElement(serialDesc, 3, self.nameEffectId);
        }
        boolean z5 = output.shouldEncodeElementDefault(serialDesc, 4) || !self.animationsEnabled;
        if (z5) {
            output.encodeBooleanElement(serialDesc, 4, self.animationsEnabled);
        }
    }

    public /* synthetic */ ProfileAppearance(int seen0, String avatarFrameId, String nameStyleId, List nameColors, String nameEffectId, boolean animationsEnabled) {
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 0, ProfileAppearance$$serializer.INSTANCE.getDescriptor());
        }
        if ((seen0 & 1) == 0) {
            this.avatarFrameId = "gold";
        } else {
            this.avatarFrameId = avatarFrameId;
        }
        if ((seen0 & 2) == 0) {
            this.nameStyleId = "solid";
        } else {
            this.nameStyleId = nameStyleId;
        }
        if ((seen0 & 4) == 0) {
            this.nameColors = CollectionsKt.listOf("#FFFFFF");
        } else {
            this.nameColors = nameColors;
        }
        if ((seen0 & 8) == 0) {
            this.nameEffectId = "none";
        } else {
            this.nameEffectId = nameEffectId;
        }
        if ((seen0 & 16) == 0) {
            this.animationsEnabled = true;
        } else {
            this.animationsEnabled = animationsEnabled;
        }
    }

    public /* synthetic */ ProfileAppearance(String str, String str2, List list, String str3, boolean z, int i) {
        this((i & 1) != 0 ? "gold" : str, (i & 2) != 0 ? "solid" : str2, (i & 4) != 0 ? CollectionsKt.listOf("#FFFFFF") : list, (i & 8) != 0 ? "none" : str3, (i & 16) != 0 ? true : z);
    }

    public final String getAvatarFrameId() {
        return this.avatarFrameId;
    }

    public final String getNameStyleId() {
        return this.nameStyleId;
    }

    public final List<String> getNameColors() {
        return this.nameColors;
    }

    public final String getNameEffectId() {
        return this.nameEffectId;
    }

    public final boolean getAnimationsEnabled() {
        return this.animationsEnabled;
    }

    public final ProfileAppearance normalized() {
        List listListOf;
        String it = this.nameStyleId;
        String str = NAME_STYLES.contains(it) ? it : null;
        if (str == null) {
            str = "solid";
        }
        String style = str;
        Iterable $this$filterTo$iv$iv = this.nameColors;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (COLOR.matches((String) element$iv$iv)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = CollectionsKt.take((List) destination$iv$iv, 3);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            String upperCase = p0.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            destination$iv$iv2.add(upperCase);
        }
        List valid = (List) destination$iv$iv2;
        if (Intrinsics.areEqual(style, "solid")) {
            String str2 = (String) CollectionsKt.firstOrNull(valid);
            if (str2 == null) {
                str2 = "#FFFFFF";
            }
            listListOf = CollectionsKt.listOf(str2);
        } else {
            listListOf = valid.size() >= 2 ? valid : CollectionsKt.listOf(new String[]{"#F48FB1", "#B39DDB"});
        }
        List colors = listListOf;
        String it2 = this.avatarFrameId;
        String str3 = FRAME_IDS.contains(it2) || RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(it2) ? it2 : null;
        if (str3 == null) {
            str3 = "gold";
        }
        String it3 = this.nameEffectId;
        String str4 = str3;
        String str5 = NAME_EFFECTS.contains(it3) ? it3 : null;
        if (str5 == null) {
            str5 = "none";
        }
        return copy$default$42ed7c4f(this, str4, style, colors, str5, false, 16);
    }

    public final ProfileAppearance forMembership(boolean premium) {
        ProfileAppearance choice = normalized();
        if (premium) {
            return choice;
        }
        String it = choice.avatarFrameId;
        String str = FREE_FRAME_IDS.contains(it) ? it : null;
        if (str == null) {
            str = "none";
        }
        return new ProfileAppearance(str, (String) null, CollectionsKt.listOf(CollectionsKt.first(choice.nameColors)), (String) null, false, 10);
    }

    /* JADX INFO: compiled from: ProfileAppearance.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance$Companion;", "", "<init>", "()V", "FREE_FRAME_IDS", "", "", "getFREE_FRAME_IDS", "()Ljava/util/List;", "FRAME_IDS", "getFRAME_IDS", "NAME_STYLES", "getNAME_STYLES", "NAME_EFFECTS", "getNAME_EFFECTS", "COLOR", "Lkotlin/text/Regex;", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ProfileAppearance> serializer() {
            return ProfileAppearance$$serializer.INSTANCE;
        }

        public static List<String> getFREE_FRAME_IDS() {
            return ProfileAppearance.FREE_FRAME_IDS;
        }

        public static List<String> getFRAME_IDS() {
            return ProfileAppearance.FRAME_IDS;
        }

        private static List<String> getNAME_STYLES() {
            return ProfileAppearance.NAME_STYLES;
        }

        private static List<String> getNAME_EFFECTS() {
            return ProfileAppearance.NAME_EFFECTS;
        }
    }
}
