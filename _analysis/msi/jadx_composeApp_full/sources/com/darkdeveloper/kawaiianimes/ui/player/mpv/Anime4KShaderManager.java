package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Anime4KShaderManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003./0B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0000¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00112\u0006\u0010\u001b\u001a\u00020\u00102\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010$J\u0015\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#H\u0000¢\u0006\u0002\b'J\u0010\u0010(\u001a\u00020\t2\u0006\u0010&\u001a\u00020\tH\u0002J\u0010\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001dH\u0002J\u0006\u0010+\u001a\u00020\u001fJ\u0016\u0010,\u001a\u00020\u001f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR \u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0016\u0010\u0017Ê\u0001\f\b2\u0012\b\b3\u0012\u0004\b\u0003\u0010\u0002¨\u00061"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "bundledShaders", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/BundledAnime4KShaderStore;", "shaderDir", "Ljava/io/File;", "getShaderDir", "()Ljava/io/File;", "shaderDir$delegate", "Lkotlin/Lazy;", "macPresets", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderFile;", "nativePresets", "allShaders", "", "getAllShaders", "()Ljava/util/Set;", "allShaders$delegate", "planFor", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderPlan;", "quality", "sourceHeight", "", "isMacOS", "", "planFor$KawaiiAnimesKMP_composeApp", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;Ljava/lang/Integer;Z)Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderPlan;", "getShaderPaths", "", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;Ljava/lang/Integer;)Ljava/util/List;", "forceUpscaleConditions", "source", "forceUpscaleConditions$KawaiiAnimesKMP_composeApp", "createForcedUpscaleShader", "createPreScaleShader", "targetHeight", "isReady", "ensureShadersAvailable", "shaders", "Quality", "ShaderPlan", "ShaderFile", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAnime4KShaderManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Anime4KShaderManager.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,279:1\n1#2:280\n1745#3:281\n1820#3,3:282\n1745#3:285\n1820#3,3:286\n832#3:289\n862#3,2:290\n1745#3:292\n1820#3,3:293\n1745#3:296\n1820#3,3:297\n1379#3,2:300\n1408#3,4:302\n2199#3,2:306\n1745#3:308\n1820#3,3:309\n133#4,2:312\n135#4:323\n31#5,9:314\n*S KotlinDebug\n*F\n+ 1 Anime4KShaderManager.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager\n*L\n152#1:281\n152#1:282,3\n163#1:285\n163#1:286,3\n180#1:289\n180#1:290,2\n180#1:292\n180#1:293,3\n190#1:296\n190#1:297,3\n204#1:300,2\n204#1:302,4\n208#1:306,2\n272#1:308\n272#1:309,3\n275#1:312,2\n275#1:323\n275#1:314,9\n*E\n"})
public final class Anime4KShaderManager {
    public static final Anime4KShaderManager INSTANCE = new Anime4KShaderManager();
    private static final Logger log = Logger.Companion.withTag("Anime4K-Shaders");
    private static final BundledAnime4KShaderStore bundledShaders = new BundledAnime4KShaderStore(null, 1, null);

    /* JADX INFO: renamed from: shaderDir$delegate, reason: from kotlin metadata */
    private static final Lazy shaderDir = LazyKt.lazy(Anime4KShaderManager::shaderDir_delegate$lambda$0);
    private static final Map<Quality, List<ShaderFile>> macPresets = MapsKt.mapOf(new Pair[]{TuplesKt.to(Quality.PERFORMANCE, CollectionsKt.listOf(new ShaderFile("Anime4K_Upscale_Denoise_CNN_x2_S.glsl", "Upscale+Denoise/Anime4K_Upscale_Denoise_CNN_x2_S.glsl"))), TuplesKt.to(Quality.FAST, CollectionsKt.listOf(new ShaderFile[]{new ShaderFile("Anime4K_Clamp_Highlights.glsl", "Restore/Anime4K_Clamp_Highlights.glsl"), new ShaderFile("Anime4K_Restore_CNN_S.glsl", "Restore/Anime4K_Restore_CNN_S.glsl"), new ShaderFile("Anime4K_Upscale_CNN_x2_S.glsl", "Upscale/Anime4K_Upscale_CNN_x2_S.glsl")})), TuplesKt.to(Quality.BALANCED, CollectionsKt.listOf(new ShaderFile[]{new ShaderFile("Anime4K_Clamp_Highlights.glsl", "Restore/Anime4K_Clamp_Highlights.glsl"), new ShaderFile("Anime4K_Restore_CNN_Soft_M.glsl", "Restore/Anime4K_Restore_CNN_Soft_M.glsl"), new ShaderFile("Anime4K_Upscale_CNN_x2_M.glsl", "Upscale/Anime4K_Upscale_CNN_x2_M.glsl")})), TuplesKt.to(Quality.HIGH_QUALITY, CollectionsKt.listOf(new ShaderFile[]{new ShaderFile("Anime4K_Clamp_Highlights.glsl", "Restore/Anime4K_Clamp_Highlights.glsl"), new ShaderFile("Anime4K_Restore_CNN_L.glsl", "Restore/Anime4K_Restore_CNN_L.glsl"), new ShaderFile("Anime4K_Upscale_CNN_x2_L.glsl", "Upscale/Anime4K_Upscale_CNN_x2_L.glsl")}))});
    private static final Map<Quality, List<ShaderFile>> nativePresets = MapsKt.mapOf(new Pair[]{TuplesKt.to(Quality.PERFORMANCE, CollectionsKt.listOf(new ShaderFile("Anime4K_Upscale_Denoise_CNN_x2_S.glsl", "Upscale+Denoise/Anime4K_Upscale_Denoise_CNN_x2_S.glsl"))), TuplesKt.to(Quality.FAST, CollectionsKt.listOf(new ShaderFile[]{new ShaderFile("Anime4K_Clamp_Highlights.glsl", "Restore/Anime4K_Clamp_Highlights.glsl"), new ShaderFile("Anime4K_Restore_CNN_S.glsl", "Restore/Anime4K_Restore_CNN_S.glsl"), new ShaderFile("Anime4K_Upscale_CNN_x2_S.glsl", "Upscale/Anime4K_Upscale_CNN_x2_S.glsl")})), TuplesKt.to(Quality.BALANCED, CollectionsKt.listOf(new ShaderFile[]{new ShaderFile("Anime4K_Clamp_Highlights.glsl", "Restore/Anime4K_Clamp_Highlights.glsl"), new ShaderFile("Anime4K_Restore_CNN_Soft_M.glsl", "Restore/Anime4K_Restore_CNN_Soft_M.glsl"), new ShaderFile("Anime4K_Upscale_CNN_x2_M.glsl", "Upscale/Anime4K_Upscale_CNN_x2_M.glsl")})), TuplesKt.to(Quality.HIGH_QUALITY, CollectionsKt.listOf(new ShaderFile[]{new ShaderFile("Anime4K_Clamp_Highlights.glsl", "Restore/Anime4K_Clamp_Highlights.glsl"), new ShaderFile("Anime4K_Restore_CNN_L.glsl", "Restore/Anime4K_Restore_CNN_L.glsl"), new ShaderFile("Anime4K_Upscale_CNN_x2_L.glsl", "Upscale/Anime4K_Upscale_CNN_x2_L.glsl")}))});

    /* JADX INFO: renamed from: allShaders$delegate, reason: from kotlin metadata */
    private static final Lazy allShaders = LazyKt.lazy(Anime4KShaderManager::allShaders_delegate$lambda$0);

    @JvmField
    public static final int $stable = 0;

    private Anime4KShaderManager() {
    }

    private final File getShaderDir() {
        return (File) shaderDir.getValue();
    }

    private static final File shaderDir_delegate$lambda$0() {
        DesktopAppDirs desktopAppDirs = DesktopAppDirs.INSTANCE;
        return new File(DesktopAppDirs.getAppDir(), "shaders/anime4k/7684e9586f8dcc738af08a1cdceb024cc184f426");
    }

    /* JADX INFO: compiled from: Anime4KShaderManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "OFF", "PERFORMANCE", "FAST", "BALANCED", "HIGH_QUALITY", "KawaiiAnimesKMP:composeApp"})
    public enum Quality {
        OFF("Desactivado"),
        PERFORMANCE("Rendimiento"),
        FAST("Rápido"),
        BALANCED("Balanceado"),
        HIGH_QUALITY("Alta Calidad");

        private final String label;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Quality> getEntries() {
            return $ENTRIES;
        }

        Quality(String label) {
            this.label = label;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* JADX INFO: compiled from: Anime4KShaderManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderPlan.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u001a\u001a\u00020\nHÆ\u0003JL\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015Ê\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0000¨\u0006!"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderPlan;", "", "shaderNames", "", "", "sourceHeight", "", "targetHeight", "preScaleHeight", "forceUpscale", "", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "getShaderNames", "()Ljava/util/List;", "getSourceHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTargetHeight", "getPreScaleHeight", "getForceUpscale", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderPlan;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class ShaderPlan {
        private final List<String> shaderNames;
        private final Integer sourceHeight;
        private final Integer targetHeight;
        private final Integer preScaleHeight;
        private final boolean forceUpscale;

        @JvmField
        public static final int $stable = 8;

        public final List<String> component1() {
            return this.shaderNames;
        }

        public final Integer component2() {
            return this.sourceHeight;
        }

        public final Integer component3() {
            return this.targetHeight;
        }

        public final Integer component4() {
            return this.preScaleHeight;
        }

        public final boolean component5() {
            return this.forceUpscale;
        }

        public final ShaderPlan copy(List<String> shaderNames, Integer sourceHeight, Integer targetHeight, Integer preScaleHeight, boolean forceUpscale) {
            Intrinsics.checkNotNullParameter(shaderNames, "shaderNames");
            return new ShaderPlan(shaderNames, sourceHeight, targetHeight, preScaleHeight, forceUpscale);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShaderPlan copy$default(ShaderPlan shaderPlan, List list, Integer num, Integer num2, Integer num3, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = shaderPlan.shaderNames;
            }
            if ((i & 2) != 0) {
                num = shaderPlan.sourceHeight;
            }
            if ((i & 4) != 0) {
                num2 = shaderPlan.targetHeight;
            }
            if ((i & 8) != 0) {
                num3 = shaderPlan.preScaleHeight;
            }
            if ((i & 16) != 0) {
                z = shaderPlan.forceUpscale;
            }
            return shaderPlan.copy(list, num, num2, num3, z);
        }

        public final String toString() {
            return "ShaderPlan(shaderNames=" + this.shaderNames + ", sourceHeight=" + this.sourceHeight + ", targetHeight=" + this.targetHeight + ", preScaleHeight=" + this.preScaleHeight + ", forceUpscale=" + this.forceUpscale + ")";
        }

        public final int hashCode() {
            return (((((((this.shaderNames.hashCode() * 31) + (this.sourceHeight == null ? 0 : this.sourceHeight.hashCode())) * 31) + (this.targetHeight == null ? 0 : this.targetHeight.hashCode())) * 31) + (this.preScaleHeight == null ? 0 : this.preScaleHeight.hashCode())) * 31) + Boolean.hashCode(this.forceUpscale);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShaderPlan)) {
                return false;
            }
            ShaderPlan shaderPlan = (ShaderPlan) other;
            return Intrinsics.areEqual(this.shaderNames, shaderPlan.shaderNames) && Intrinsics.areEqual(this.sourceHeight, shaderPlan.sourceHeight) && Intrinsics.areEqual(this.targetHeight, shaderPlan.targetHeight) && Intrinsics.areEqual(this.preScaleHeight, shaderPlan.preScaleHeight) && this.forceUpscale == shaderPlan.forceUpscale;
        }

        public ShaderPlan(List<String> list, Integer sourceHeight, Integer targetHeight, Integer preScaleHeight, boolean forceUpscale) {
            Intrinsics.checkNotNullParameter(list, "shaderNames");
            this.shaderNames = list;
            this.sourceHeight = sourceHeight;
            this.targetHeight = targetHeight;
            this.preScaleHeight = preScaleHeight;
            this.forceUpscale = forceUpscale;
        }

        public final List<String> getShaderNames() {
            return this.shaderNames;
        }

        public final Integer getSourceHeight() {
            return this.sourceHeight;
        }

        public final Integer getTargetHeight() {
            return this.targetHeight;
        }

        public final Integer getPreScaleHeight() {
            return this.preScaleHeight;
        }

        public final boolean getForceUpscale() {
            return this.forceUpscale;
        }
    }

    /* JADX INFO: compiled from: Anime4KShaderManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderFile.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderFile;", "", "localName", "", "repoPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLocalName", "()Ljava/lang/String;", "getRepoPath", "isUpscaler", "", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final /* data */ class ShaderFile {
        private final String localName;
        private final String repoPath;

        public final String component1() {
            return this.localName;
        }

        public final String component2() {
            return this.repoPath;
        }

        public final ShaderFile copy(String localName, String repoPath) {
            Intrinsics.checkNotNullParameter(localName, "localName");
            Intrinsics.checkNotNullParameter(repoPath, "repoPath");
            return new ShaderFile(localName, repoPath);
        }

        public static /* synthetic */ ShaderFile copy$default(ShaderFile shaderFile, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = shaderFile.localName;
            }
            if ((i & 2) != 0) {
                str2 = shaderFile.repoPath;
            }
            return shaderFile.copy(str, str2);
        }

        public final String toString() {
            return "ShaderFile(localName=" + this.localName + ", repoPath=" + this.repoPath + ")";
        }

        public final int hashCode() {
            return (this.localName.hashCode() * 31) + this.repoPath.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShaderFile)) {
                return false;
            }
            ShaderFile shaderFile = (ShaderFile) other;
            return Intrinsics.areEqual(this.localName, shaderFile.localName) && Intrinsics.areEqual(this.repoPath, shaderFile.repoPath);
        }

        public ShaderFile(String localName, String repoPath) {
            Intrinsics.checkNotNullParameter(localName, "localName");
            Intrinsics.checkNotNullParameter(repoPath, "repoPath");
            this.localName = localName;
            this.repoPath = repoPath;
        }

        public final String getLocalName() {
            return this.localName;
        }

        public final String getRepoPath() {
            return this.repoPath;
        }

        public final boolean isUpscaler() {
            return StringsKt.contains(this.localName, "Upscale", true);
        }
    }

    private final Set<ShaderFile> getAllShaders() {
        return (Set) allShaders.getValue();
    }

    private static final Set allShaders_delegate$lambda$0() {
        return CollectionsKt.toSet(CollectionsKt.plus(CollectionsKt.flatten(macPresets.values()), CollectionsKt.flatten(nativePresets.values())));
    }

    public final ShaderPlan planFor$KawaiiAnimesKMP_composeApp(Quality quality, Integer sourceHeight, boolean isMacOS) {
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(quality, "quality");
        if (quality == Quality.OFF) {
            return new ShaderPlan(CollectionsKt.emptyList(), sourceHeight, null, null, false);
        }
        Iterable iterableEmptyList = (List) (isMacOS ? macPresets : nativePresets).get(quality);
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        Iterable iterable = iterableEmptyList;
        if (sourceHeight != null) {
            num = sourceHeight.intValue() > 0 ? sourceHeight : null;
        } else {
            num = null;
        }
        Integer validSourceHeight = num;
        if (isMacOS) {
            Iterable $this$map$iv = iterable;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ShaderFile p0 = (ShaderFile) item$iv$iv;
                destination$iv$iv.add(p0.getLocalName());
            }
            return new ShaderPlan((List) destination$iv$iv, validSourceHeight, null, null, false);
        }
        if (validSourceHeight == null) {
            Iterable $this$map$iv2 = iterable;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                ShaderFile p1 = (ShaderFile) item$iv$iv2;
                destination$iv$iv2.add(p1.getLocalName());
            }
            return new ShaderPlan((List) destination$iv$iv2, null, null, null, false);
        }
        if (validSourceHeight.intValue() <= 576) {
            num2 = 1080;
        } else {
            num2 = validSourceHeight.intValue() <= 720 ? 1440 : null;
        }
        Integer targetHeight = num2;
        if (num2 == null) {
            Iterable $this$filterNotTo$iv$iv = iterable;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
                if (!((ShaderFile) element$iv$iv).isUpscaler()) {
                    destination$iv$iv3.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv3 = (List) destination$iv$iv3;
            Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
            for (Object item$iv$iv3 : $this$map$iv3) {
                ShaderFile p2 = (ShaderFile) item$iv$iv3;
                destination$iv$iv4.add(p2.getLocalName());
            }
            return new ShaderPlan((List) destination$iv$iv4, validSourceHeight, null, null, false);
        }
        int halfTargetHeight = targetHeight.intValue() / 2;
        Iterable $this$map$iv4 = iterable;
        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
        for (Object item$iv$iv4 : $this$map$iv4) {
            ShaderFile p3 = (ShaderFile) item$iv$iv4;
            destination$iv$iv5.add(p3.getLocalName());
        }
        ArrayList arrayList = (List) destination$iv$iv5;
        Integer numValueOf = Integer.valueOf(halfTargetHeight);
        int it = numValueOf.intValue();
        return new ShaderPlan(arrayList, validSourceHeight, targetHeight, it != validSourceHeight.intValue() ? numValueOf : null, true);
    }

    public static /* synthetic */ List getShaderPaths$default(Anime4KShaderManager anime4KShaderManager, Quality quality, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return anime4KShaderManager.getShaderPaths(quality, num);
    }

    public final List<String> getShaderPaths(Quality quality, Integer sourceHeight) {
        File fileCreateForcedUpscaleShader;
        Intrinsics.checkNotNullParameter(quality, "quality");
        if (quality == Quality.OFF) {
            return CollectionsKt.emptyList();
        }
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        List<ShaderFile> list = (DesktopPlatform.isMacOS() ? macPresets : nativePresets).get(quality);
        if (list != null && ensureShadersAvailable(list)) {
            List<ShaderFile> $this$associateBy$iv = list;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv : $this$associateBy$iv) {
                ShaderFile p0 = (ShaderFile) element$iv$iv;
                destination$iv$iv.put(p0.getLocalName(), element$iv$iv);
            }
            DesktopPlatform desktopPlatform2 = DesktopPlatform.INSTANCE;
            ShaderPlan plan = planFor$KawaiiAnimesKMP_composeApp(quality, sourceHeight, DesktopPlatform.isMacOS());
            ArrayList result = new ArrayList(plan.getShaderNames().size() + 1);
            for (String shaderName : plan.getShaderNames()) {
                ShaderFile shader = (ShaderFile) destination$iv$iv.get(shaderName);
                if (shader != null) {
                    if (shader.isUpscaler() && plan.getPreScaleHeight() != null) {
                        result.add(INSTANCE.createPreScaleShader(plan.getPreScaleHeight().intValue()).getAbsolutePath());
                    }
                    File source = new File(INSTANCE.getShaderDir(), shader.getLocalName());
                    if (shader.isUpscaler() && plan.getForceUpscale() && source.exists()) {
                        fileCreateForcedUpscaleShader = INSTANCE.createForcedUpscaleShader(source);
                    } else {
                        fileCreateForcedUpscaleShader = source;
                    }
                    File selected = fileCreateForcedUpscaleShader;
                    if (fileCreateForcedUpscaleShader.exists() && selected.length() > 0) {
                        result.add(selected.getAbsolutePath());
                    }
                }
            }
            return result;
        }
        return CollectionsKt.emptyList();
    }

    public final String forceUpscaleConditions$KawaiiAnimesKMP_composeApp(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return SequencesKt.joinToString$default(StringsKt.lineSequence(source), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, Anime4KShaderManager::forceUpscaleConditions$lambda$0, 30, (Object) null);
    }

    private static final CharSequence forceUpscaleConditions$lambda$0(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        return StringsKt.startsWith$default(line, "//!WHEN ", false, 2, (Object) null) ? "//!WHEN 1" : line;
    }

    private final File createForcedUpscaleShader(File source) {
        File generatedDir = new File(getShaderDir(), "kawaii-managed");
        generatedDir.mkdirs();
        File output = new File(generatedDir, "Kawaii_Forced_" + source.getName());
        String generated = forceUpscaleConditions$KawaiiAnimesKMP_composeApp(FilesKt.readText$default(source, (Charset) null, 1, (Object) null));
        if (!output.exists() || !Intrinsics.areEqual(FilesKt.readText$default(output, (Charset) null, 1, (Object) null), generated)) {
            FilesKt.writeText$default(output, generated, (Charset) null, 2, (Object) null);
        }
        return output;
    }

    private final File createPreScaleShader(int targetHeight) {
        File generatedDir = new File(getShaderDir(), "kawaii-managed");
        generatedDir.mkdirs();
        File output = new File(generatedDir, "Kawaii_PreScale_" + targetHeight + "p.glsl");
        String generated = StringsKt.trimIndent("\n            //!DESC Kawaii Anime4K target preparation (" + targetHeight + "p)\n            //!HOOK MAIN\n            //!BIND HOOKED\n            //!WIDTH NATIVE.w NATIVE.h / " + targetHeight + " *\n            //!HEIGHT " + targetHeight + "\n\n            vec4 hook() {\n                return HOOKED_tex(HOOKED_pos);\n            }\n        ") + "\n";
        if (!output.exists() || !Intrinsics.areEqual(FilesKt.readText$default(output, (Charset) null, 1, (Object) null), generated)) {
            FilesKt.writeText$default(output, generated, (Charset) null, 2, (Object) null);
        }
        return output;
    }

    public final boolean isReady() {
        return ensureShadersAvailable(CollectionsKt.toList(getAllShaders()));
    }

    private final boolean ensureShadersAvailable(List<ShaderFile> shaders) {
        boolean z;
        try {
            BundledAnime4KShaderStore bundledAnime4KShaderStore = bundledShaders;
            File shaderDir2 = getShaderDir();
            List<ShaderFile> $this$map$iv = shaders;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ShaderFile p0 = (ShaderFile) item$iv$iv;
                destination$iv$iv.add(p0.getLocalName());
            }
            bundledAnime4KShaderStore.install(shaderDir2, (List) destination$iv$iv);
            z = true;
        } catch (Exception error) {
            BaseLogger baseLogger = log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
            z = false;
        }
        return z;
    }
}
