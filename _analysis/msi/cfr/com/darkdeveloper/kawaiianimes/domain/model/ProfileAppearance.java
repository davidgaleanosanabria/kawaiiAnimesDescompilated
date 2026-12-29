/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.JvmStatic
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.Serializable
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.descriptors.SerialDescriptor
 *  kotlinx.serialization.encoding.CompositeEncoder
 *  kotlinx.serialization.internal.ArrayListSerializer
 *  kotlinx.serialization.internal.PluginExceptionsKt
 *  kotlinx.serialization.internal.StringSerializer
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance$;
import com.darkdeveloper.kawaiianimes.domain.model.RemoteProfileFrameIdsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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

@Serializable
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002<=B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bBQ\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\n\u0010\u0010J\u0006\u0010&\u001a\u00020\u0000J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\tJ\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\tH\u00c6\u0003JA\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0014\u0010/\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u00101\u001a\u00020\rH\u00d6\u0081\u0004J\n\u00102\u001a\u00020\u0003H\u00d6\u0081\u0004J)\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001b\u0002\b;\u00a2\u0006\u0002\b:R*\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R0\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001e\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u001dR*\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(!\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0014R*\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004r\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(%\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010\u0012\u001a\u0004\b#\u0010$\u00ca\u0001\u0002\b?\u00ca\u0001\f\b@\u0012\b\bA\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006>"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "", "avatarFrameId", "", "nameStyleId", "nameColors", "", "nameEffectId", "animationsEnabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAvatarFrameId$annotations", "()V", "getAvatarFrameId", "()Ljava/lang/String;", "Lkotlinx/serialization/SerialName;", "value", "avatar_frame_id", "getNameStyleId$annotations", "getNameStyleId", "name_style_id", "getNameColors$annotations", "getNameColors", "()Ljava/util/List;", "name_colors", "getNameEffectId$annotations", "getNameEffectId", "name_effect_id", "getAnimationsEnabled$annotations", "getAnimationsEnabled", "()Z", "animations_enabled", "normalized", "forMembership", "premium", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$KawaiiAnimesKMP_composeApp", "Lkotlin/jvm/JvmStatic;", "Companion", "$serializer", "KawaiiAnimesKMP:composeApp", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nProfileAppearance.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileAppearance.kt\ncom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1#2:49\n777#3:50\n873#3,2:51\n1745#3:53\n1820#3,3:54\n*S KotlinDebug\n*F\n+ 1 ProfileAppearance.kt\ncom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance\n*L\n17#1:50\n17#1:51,2\n17#1:53\n17#1:54,3\n*E\n"})
public final class ProfileAppearance {
    public static final Companion Companion = new Companion(0);
    private final String avatarFrameId;
    private final String nameStyleId;
    private final List<String> nameColors;
    private final String nameEffectId;
    private final boolean animationsEnabled;
    @JvmField
    public static final int $stable = 8;
    @JvmField
    private static final Lazy<KSerializer<Object>>[] $childSerializers;
    private static final List<String> FREE_FRAME_IDS;
    private static final List<String> FRAME_IDS;
    private static final List<String> NAME_STYLES;
    private static final List<String> NAME_EFFECTS;
    private static final Regex COLOR;

    /*
     * WARNING - void declaration
     */
    private ProfileAppearance(String avatarFrameId, String nameStyleId, List<String> nameColors, String nameEffectId, boolean animationsEnabled) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)avatarFrameId, (String)"avatarFrameId");
        Intrinsics.checkNotNullParameter((Object)nameStyleId, (String)"nameStyleId");
        Intrinsics.checkNotNullParameter(nameColors, (String)"nameColors");
        Intrinsics.checkNotNullParameter((Object)nameEffectId, (String)"nameEffectId");
        this.avatarFrameId = var1_1;
        this.nameStyleId = var2_2;
        this.nameColors = var3_3;
        this.nameEffectId = nameEffectId;
        this.animationsEnabled = animationsEnabled;
    }

    public /* synthetic */ ProfileAppearance(String string2, String string3, List list, String string4, boolean bl, int n) {
        if ((n & 1) != 0) {
            string2 = "gold";
        }
        if ((n & 2) != 0) {
            string3 = "solid";
        }
        if ((n & 4) != 0) {
            list = CollectionsKt.listOf((Object)"#FFFFFF");
        }
        if ((n & 8) != 0) {
            string4 = "none";
        }
        if ((n & 0x10) != 0) {
            bl = true;
        }
        this(string2, string3, list, string4, bl);
    }

    public final String getAvatarFrameId() {
        return this.avatarFrameId;
    }

    private static /* synthetic */ void getAvatarFrameId$annotations() {
    }

    public final String getNameStyleId() {
        return this.nameStyleId;
    }

    private static /* synthetic */ void getNameStyleId$annotations() {
    }

    public final List<String> getNameColors() {
        return this.nameColors;
    }

    private static /* synthetic */ void getNameColors$annotations() {
    }

    public final String getNameEffectId() {
        return this.nameEffectId;
    }

    private static /* synthetic */ void getNameEffectId$annotations() {
    }

    public final boolean getAnimationsEnabled() {
        return this.animationsEnabled;
    }

    private static /* synthetic */ void getAnimationsEnabled$annotations() {
    }

    /*
     * WARNING - void declaration
     */
    public final ProfileAppearance normalized() {
        void var1_3;
        String it;
        List list;
        Object object;
        Object object2;
        void $this$mapTo$iv$iv;
        String it2;
        Object element$iv$iv;
        void $this$filterTo$iv$iv;
        Object object3 = this.nameStyleId;
        Iterator it3 = object3;
        Object object4 = NAME_STYLES.contains(it3) ? object3 : null;
        if (object4 == null) {
            object4 = "solid";
        }
        String style = object4;
        object3 = this.nameColors;
        it3 = object3;
        Object destination$iv$iv = new ArrayList();
        object3 = $this$filterTo$iv$iv.iterator();
        while (object3.hasNext()) {
            element$iv$iv = object3.next();
            it2 = (String)element$iv$iv;
            if (!COLOR.matches((CharSequence)it2)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$map$iv = CollectionsKt.take((Iterable)((List)destination$iv$iv), (int)3);
        element$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void p0;
            it2 = (String)object2;
            object = destination$iv$iv;
            String string2 = p0.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toUpperCase(...)");
            object.add(string2);
        }
        List valid = (List)destination$iv$iv;
        if (Intrinsics.areEqual((Object)style, (Object)"solid")) {
            String string3 = (String)CollectionsKt.firstOrNull((List)valid);
            if (string3 == null) {
                string3 = "#FFFFFF";
            }
            list = CollectionsKt.listOf((Object)string3);
        } else if (valid.size() >= 2) {
            list = valid;
        } else {
            String[] stringArray = new String[2];
            object2 = stringArray;
            stringArray[0] = "#F48FB1";
            object2[1] = "#B39DDB";
            list = CollectionsKt.listOf((Object[])object2);
        }
        List colors = list;
        ProfileAppearance profileAppearance = this;
        object2 = profileAppearance.avatarFrameId;
        destination$iv$iv = object2;
        object = profileAppearance;
        boolean bl = FRAME_IDS.contains(it) || RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(it);
        Object object5 = bl ? object2 : null;
        if (object5 == null) {
            object5 = "gold";
        }
        object2 = this.nameEffectId;
        it = object2;
        Object object6 = object5;
        boolean bl2 = NAME_EFFECTS.contains(it);
        Object object7 = bl2 ? object2 : null;
        if (object7 == null) {
            object7 = "none";
        }
        return ProfileAppearance.copy$default$42ed7c4f((ProfileAppearance)object, (String)object6, (String)var1_3, object3, (String)object7, false, 16);
    }

    /*
     * WARNING - void declaration
     */
    public final ProfileAppearance forMembership(boolean premium) {
        String string2;
        void var3_4;
        void var1_1;
        ProfileAppearance choice = this.normalized();
        if (var1_1 != false) {
            return choice;
        }
        Object object = choice.avatarFrameId;
        String it = object;
        Object object2 = FREE_FRAME_IDS.contains(var3_4) ? object : null;
        if (object2 == null) {
            object2 = "none";
        }
        object = CollectionsKt.listOf((Object)CollectionsKt.first(((ProfileAppearance)((Object)string2)).nameColors));
        string2 = object2;
        return new ProfileAppearance(string2, null, (List)object, null, false, 10);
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

    /*
     * WARNING - void declaration
     */
    private static ProfileAppearance copy(String avatarFrameId, String nameStyleId, List<String> nameColors, String nameEffectId, boolean animationsEnabled) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)avatarFrameId, (String)"avatarFrameId");
        Intrinsics.checkNotNullParameter((Object)nameStyleId, (String)"nameStyleId");
        Intrinsics.checkNotNullParameter(nameColors, (String)"nameColors");
        Intrinsics.checkNotNullParameter((Object)nameEffectId, (String)"nameEffectId");
        return new ProfileAppearance(string2, (String)var1_1, (List<String>)var2_2, (String)var3_3, animationsEnabled);
    }

    public static /* synthetic */ ProfileAppearance copy$default$42ed7c4f(ProfileAppearance profileAppearance, String string2, String string3, List list, String string4, boolean bl, int n) {
        if ((n & 1) != 0) {
            string2 = profileAppearance.avatarFrameId;
        }
        if ((n & 2) != 0) {
            string3 = profileAppearance.nameStyleId;
        }
        if ((n & 4) != 0) {
            list = profileAppearance.nameColors;
        }
        if ((n & 8) != 0) {
            string4 = profileAppearance.nameEffectId;
        }
        if ((n & 0x10) != 0) {
            bl = profileAppearance.animationsEnabled;
        }
        return ProfileAppearance.copy(string2, string3, list, string4, bl);
    }

    public final String toString() {
        return "ProfileAppearance(avatarFrameId=" + this.avatarFrameId + ", nameStyleId=" + this.nameStyleId + ", nameColors=" + this.nameColors + ", nameEffectId=" + this.nameEffectId + ", animationsEnabled=" + this.animationsEnabled + ")";
    }

    public final int hashCode() {
        int n = this.avatarFrameId.hashCode();
        n = n * 31 + this.nameStyleId.hashCode();
        n = n * 31 + ((Object)this.nameColors).hashCode();
        n = n * 31 + this.nameEffectId.hashCode();
        n = n * 31 + Boolean.hashCode(this.animationsEnabled);
        return n;
    }

    public final boolean equals(Object other) {
        ProfileAppearance profileAppearance;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileAppearance)) {
            return false;
        }
        profileAppearance = profileAppearance;
        if (!Intrinsics.areEqual((Object)this.avatarFrameId, (Object)profileAppearance.avatarFrameId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.nameStyleId, (Object)profileAppearance.nameStyleId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.nameColors, profileAppearance.nameColors)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.nameEffectId, (Object)profileAppearance.nameEffectId)) {
            return false;
        }
        return this.animationsEnabled == profileAppearance.animationsEnabled;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    public static final /* synthetic */ void write$Self$KawaiiAnimesKMP_composeApp(ProfileAppearance self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArray = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) ? true : !Intrinsics.areEqual((Object)self.avatarFrameId, (Object)"gold")) {
            output.encodeStringElement(serialDesc, 0, self.avatarFrameId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) ? true : !Intrinsics.areEqual((Object)self.nameStyleId, (Object)"solid")) {
            output.encodeStringElement(serialDesc, 1, self.nameStyleId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) ? true : !Intrinsics.areEqual(self.nameColors, (Object)CollectionsKt.listOf((Object)"#FFFFFF"))) {
            output.encodeSerializableElement(serialDesc, 2, (SerializationStrategy)lazyArray[2].getValue(), self.nameColors);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) ? true : !Intrinsics.areEqual((Object)self.nameEffectId, (Object)"none")) {
            output.encodeStringElement(serialDesc, 3, self.nameEffectId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) ? true : !self.animationsEnabled) {
            ProfileAppearance profileAppearance;
            void var2_2;
            void var1_1;
            var1_1.encodeBooleanElement((SerialDescriptor)var2_2, 4, profileAppearance.animationsEnabled);
        }
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ ProfileAppearance(int seen0, String avatarFrameId, String nameStyleId, List nameColors, String nameEffectId, boolean animationsEnabled) {
        void var1_1;
        void var3_3;
        void var2_2;
        if ((0 & seen0) != 0) {
            PluginExceptionsKt.throwMissingFieldException((int)seen0, (int)0, (SerialDescriptor)$serializer.INSTANCE.getDescriptor());
        }
        this.avatarFrameId = (seen0 & 1) == 0 ? "gold" : var2_2;
        this.nameStyleId = (seen0 & 2) == 0 ? "solid" : var3_3;
        this.nameColors = (seen0 & 4) == 0 ? CollectionsKt.listOf((Object)"#FFFFFF") : nameColors;
        this.nameEffectId = (seen0 & 8) == 0 ? "none" : nameEffectId;
        if ((var1_1 & 0x10) == 0) {
            this.animationsEnabled = true;
            return;
        }
        this.animationsEnabled = animationsEnabled;
    }

    public ProfileAppearance() {
        this(null, null, null, null, false, 31);
    }

    public static final /* synthetic */ Lazy[] access$get$childSerializers$cp() {
        return $childSerializers;
    }

    static {
        Lazy[] lazyArray = new Lazy[5];
        Object[] objectArray = lazyArray;
        lazyArray[0] = null;
        objectArray[1] = null;
        objectArray[2] = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)StringSerializer.INSTANCE));
        objectArray[3] = null;
        objectArray[4] = null;
        $childSerializers = objectArray;
        String[] stringArray = new String[11];
        objectArray = stringArray;
        stringArray[0] = "none";
        objectArray[1] = "basic_sakura";
        objectArray[2] = "basic_stars";
        objectArray[3] = "basic_leaf";
        objectArray[4] = "basic_fire";
        objectArray[5] = "basic_wave";
        objectArray[6] = "basic_orbit";
        objectArray[7] = "basic_air";
        objectArray[8] = "basic_earth";
        objectArray[9] = "basic_electro";
        objectArray[10] = "basic_light";
        FREE_FRAME_IDS = CollectionsKt.listOf((Object[])objectArray);
        String[] stringArray2 = new String[22];
        objectArray = stringArray2;
        stringArray2[0] = "none";
        objectArray[1] = "gold";
        objectArray[2] = "slime";
        objectArray[3] = "sakura";
        objectArray[4] = "wistoria";
        objectArray[5] = "black_clover";
        objectArray[6] = "shield_hero";
        objectArray[7] = "dragon";
        objectArray[8] = "phoenix";
        objectArray[9] = "archangel";
        objectArray[10] = "tonikawa";
        objectArray[11] = "mushoku_tensei";
        objectArray[12] = "naruto";
        objectArray[13] = "one_piece";
        objectArray[14] = "dragon_ball";
        objectArray[15] = "kimetsu_no_yaiba";
        objectArray[16] = "gojo";
        objectArray[17] = "bleach";
        objectArray[18] = "eminence_in_shadow";
        objectArray[19] = "attack_on_titan";
        objectArray[20] = "solo_leveling";
        objectArray[21] = "sailor_moon";
        FRAME_IDS = CollectionsKt.plus((Collection)CollectionsKt.listOf((Object[])objectArray), (Iterable)CollectionsKt.drop((Iterable)FREE_FRAME_IDS, (int)1));
        String[] stringArray3 = new String[2];
        objectArray = stringArray3;
        stringArray3[0] = "solid";
        objectArray[1] = "gradient";
        NAME_STYLES = CollectionsKt.listOf((Object[])objectArray);
        String[] stringArray4 = new String[4];
        objectArray = stringArray4;
        stringArray4[0] = "none";
        objectArray[1] = "shimmer";
        objectArray[2] = "flow";
        objectArray[3] = "pulse";
        NAME_EFFECTS = CollectionsKt.listOf((Object[])objectArray);
        COLOR = new Regex("^#[0-9a-fA-F]{6}$");
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance$Companion;", "", "<init>", "()V", "FREE_FRAME_IDS", "", "", "getFREE_FRAME_IDS", "()Ljava/util/List;", "FRAME_IDS", "getFRAME_IDS", "NAME_STYLES", "getNAME_STYLES", "NAME_EFFECTS", "getNAME_EFFECTS", "COLOR", "Lkotlin/text/Regex;", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public static List<String> getFREE_FRAME_IDS() {
            return FREE_FRAME_IDS;
        }

        public static List<String> getFRAME_IDS() {
            return FRAME_IDS;
        }

        private static List<String> getNAME_STYLES() {
            return NAME_STYLES;
        }

        private static List<String> getNAME_EFFECTS() {
            return NAME_EFFECTS;
        }

        public final KSerializer<ProfileAppearance> serializer() {
            return (KSerializer)$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

