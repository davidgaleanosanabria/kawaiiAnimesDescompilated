/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.io.FilesKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.BundledAnime4KShaderStore;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0003./0B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0000\u00a2\u0006\u0004\b \u0010!J%\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00112\u0006\u0010\u001b\u001a\u00020\u00102\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\u0002\u0010$J\u0015\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#H\u0000\u00a2\u0006\u0002\b'J\u0010\u0010(\u001a\u00020\t2\u0006\u0010&\u001a\u00020\tH\u0002J\u0010\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001dH\u0002J\u0006\u0010+\u001a\u00020\u001fJ\u0016\u0010,\u001a\u00020\u001f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR \u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0016\u0010\u0017\u00ca\u0001\f\b2\u0012\b\b3\u0012\u0004\b\u0003\u0010\u0002\u00a8\u00061"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "bundledShaders", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/BundledAnime4KShaderStore;", "shaderDir", "Ljava/io/File;", "getShaderDir", "()Ljava/io/File;", "shaderDir$delegate", "Lkotlin/Lazy;", "macPresets", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderFile;", "nativePresets", "allShaders", "", "getAllShaders", "()Ljava/util/Set;", "allShaders$delegate", "planFor", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderPlan;", "quality", "sourceHeight", "", "isMacOS", "", "planFor$KawaiiAnimesKMP_composeApp", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;Ljava/lang/Integer;Z)Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderPlan;", "getShaderPaths", "", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;Ljava/lang/Integer;)Ljava/util/List;", "forceUpscaleConditions", "source", "forceUpscaleConditions$KawaiiAnimesKMP_composeApp", "createForcedUpscaleShader", "createPreScaleShader", "targetHeight", "isReady", "ensureShadersAvailable", "shaders", "Quality", "ShaderPlan", "ShaderFile", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nAnime4KShaderManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Anime4KShaderManager.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,279:1\n1#2:280\n1745#3:281\n1820#3,3:282\n1745#3:285\n1820#3,3:286\n832#3:289\n862#3,2:290\n1745#3:292\n1820#3,3:293\n1745#3:296\n1820#3,3:297\n1379#3,2:300\n1408#3,4:302\n2199#3,2:306\n1745#3:308\n1820#3,3:309\n133#4,2:312\n135#4:323\n31#5,9:314\n*S KotlinDebug\n*F\n+ 1 Anime4KShaderManager.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager\n*L\n152#1:281\n152#1:282,3\n163#1:285\n163#1:286,3\n180#1:289\n180#1:290,2\n180#1:292\n180#1:293,3\n190#1:296\n190#1:297,3\n204#1:300,2\n204#1:302,4\n208#1:306,2\n272#1:308\n272#1:309,3\n275#1:312,2\n275#1:323\n275#1:314,9\n*E\n"})
public final class Anime4KShaderManager {
    public static final Anime4KShaderManager INSTANCE = new Anime4KShaderManager();
    private static final Logger log = Logger.Companion.withTag("Anime4K-Shaders");
    private static final BundledAnime4KShaderStore bundledShaders = new BundledAnime4KShaderStore(null, 1, null);
    private static final Lazy shaderDir$delegate = LazyKt.lazy(Anime4KShaderManager::shaderDir_delegate$lambda$0);
    private static final Map<Quality, List<ShaderFile>> macPresets;
    private static final Map<Quality, List<ShaderFile>> nativePresets;
    private static final Lazy allShaders$delegate;
    @JvmField
    public static final int $stable;

    private Anime4KShaderManager() {
    }

    private final File getShaderDir() {
        Lazy lazy = shaderDir$delegate;
        return (File)lazy.getValue();
    }

    private final Set<ShaderFile> getAllShaders() {
        Lazy lazy = allShaders$delegate;
        return (Set)lazy.getValue();
    }

    /*
     * WARNING - void declaration
     */
    public final ShaderPlan planFor$KawaiiAnimesKMP_composeApp(Quality quality, Integer sourceHeight, boolean isMacOS) {
        void var2_2;
        void var3_5;
        Integer n;
        Collection collection;
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv;
        Iterator targetHeight;
        Object item$iv$iv;
        Object $this$mapTo$iv$iv2;
        Iterable $this$map$iv2;
        Object validSourceHeight;
        Intrinsics.checkNotNullParameter((Object)((Object)quality), (String)"quality");
        if (quality == Quality.OFF) {
            return new ShaderPlan(CollectionsKt.emptyList(), sourceHeight, null, null, false);
        }
        Map<Quality, List<ShaderFile>> map2 = isMacOS ? macPresets : nativePresets;
        List list = map2.get((Object)quality);
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        Iterable shaders = list;
        Integer n2 = sourceHeight;
        if (n2 != null) {
            map2 = n2;
            int n3 = ((Number)n2).intValue();
            v2 = n3 > 0 ? map2 : null;
        } else {
            v2 = validSourceHeight = null;
        }
        if (isMacOS) {
            $this$map$iv2 = shaders;
            shaders = $this$map$iv2;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
            $this$mapTo$iv$iv2 = $this$mapTo$iv$iv2.iterator();
            while ($this$mapTo$iv$iv2.hasNext()) {
                void p0;
                item$iv$iv = $this$mapTo$iv$iv2.next();
                ShaderFile shaderFile = (ShaderFile)item$iv$iv;
                Collection collection2 = destination$iv$iv;
                collection2.add(p0.getLocalName());
            }
            $this$mapTo$iv$iv2 = validSourceHeight;
            validSourceHeight = (List)destination$iv$iv;
            return new ShaderPlan((List<String>)validSourceHeight, (Integer)$this$mapTo$iv$iv2, null, null, false);
        }
        if (validSourceHeight == null) {
            $this$map$iv2 = (Iterable)$this$mapTo$iv$iv2;
            $this$mapTo$iv$iv2 = $this$map$iv2;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
            $this$mapTo$iv$iv2 = $this$mapTo$iv$iv2.iterator();
            while ($this$mapTo$iv$iv2.hasNext()) {
                item$iv$iv = $this$mapTo$iv$iv2.next();
                ShaderFile p0 = (ShaderFile)item$iv$iv;
                Collection collection3 = destination$iv$iv;
                collection3.add(p0.getLocalName());
            }
            $this$mapTo$iv$iv2 = (List)destination$iv$iv;
            return new ShaderPlan((List<String>)$this$mapTo$iv$iv2, null, null, null, false);
        }
        if (((Integer)validSourceHeight <= 576 ? Integer.valueOf(1080) : (targetHeight = (Integer)validSourceHeight <= 720 ? Integer.valueOf(1440) : null)) == null) {
            ShaderFile $this$mapTo$iv$iv3;
            Object $this$filterNotTo$iv$iv;
            Iterable iterable;
            Iterable destination$iv$iv = iterable = $this$mapTo$iv$iv2;
            Collection destination$iv$iv2 = new ArrayList();
            targetHeight = $this$filterNotTo$iv$iv.iterator();
            while (targetHeight.hasNext()) {
                Object element$iv$iv = targetHeight.next();
                $this$filterNotTo$iv$iv = (ShaderFile)element$iv$iv;
                if (((ShaderFile)$this$filterNotTo$iv$iv).isUpscaler()) continue;
                destination$iv$iv2.add(element$iv$iv);
            }
            Iterable $this$map$iv3 = (List)destination$iv$iv2;
            $this$filterNotTo$iv$iv = $this$map$iv3;
            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv3, (int)10));
            targetHeight = $this$mapTo$iv$iv3.iterator();
            while (targetHeight.hasNext()) {
                void p0;
                Object item$iv$iv2 = targetHeight.next();
                $this$mapTo$iv$iv3 = (ShaderFile)item$iv$iv2;
                Collection collection4 = destination$iv$iv2;
                collection4.add(p0.getLocalName());
            }
            $this$mapTo$iv$iv2 = validSourceHeight;
            validSourceHeight = (List)destination$iv$iv2;
            return new ShaderPlan((List<String>)validSourceHeight, (Integer)$this$mapTo$iv$iv2, null, null, false);
        }
        int halfTargetHeight = (Integer)((Object)targetHeight) / 2;
        Iterable destination$iv$iv = $this$map$iv = (Iterable)$this$mapTo$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        for (Object item$iv$iv3 : $this$mapTo$iv$iv) {
            void p0;
            item$iv$iv3 = (ShaderFile)item$iv$iv3;
            collection = destination$iv$iv3;
            collection.add(p0.getLocalName());
        }
        List list2 = (List)((Object)n);
        n = halfTargetHeight;
        int p0 = ((Number)n).intValue();
        Iterator iterator = targetHeight;
        map2 = validSourceHeight;
        collection = list2;
        boolean bl = var3_5 != var2_2.intValue();
        n = bl ? n : null;
        Iterator iterator2 = iterator;
        Map<Quality, List<ShaderFile>> map3 = map2;
        map2 = collection;
        return new ShaderPlan((List<String>)((Object)map2), (Integer)((Object)map3), (Integer)((Object)iterator2), n, true);
    }

    /*
     * WARNING - void declaration
     */
    public final List<String> getShaderPaths(Quality quality, Integer sourceHeight) {
        void var1_1;
        void $this$associateByTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)((Object)quality), (String)"quality");
        if (quality == Quality.OFF) {
            return CollectionsKt.emptyList();
        }
        Map<Quality, List<ShaderFile>> map2 = DesktopPlatform.INSTANCE.isMacOS() ? macPresets : nativePresets;
        List<ShaderFile> list = map2.get((Object)quality);
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        Iterable<ShaderFile> shaders = list;
        if (!this.ensureShadersAvailable((List<ShaderFile>)shaders)) {
            return CollectionsKt.emptyList();
        }
        Object $this$associateBy$iv = shaders;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
        shaders = $this$associateBy$iv;
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateByTo$iv$iv) {
            void p0;
            ShaderFile shaderFile = (ShaderFile)element$iv$iv;
            $this$associateBy$iv = destination$iv$iv;
            $this$associateBy$iv.put(p0.getLocalName(), element$iv$iv);
        }
        Map shadersByName = destination$iv$iv;
        ShaderPlan plan = this.planFor$KawaiiAnimesKMP_composeApp(quality, sourceHeight, DesktopPlatform.INSTANCE.isMacOS());
        ArrayList result2 = new ArrayList(plan.getShaderNames().size() + 1);
        Object object = plan.getShaderNames();
        object = object.iterator();
        while (object.hasNext()) {
            void var2_2;
            ShaderFile shader;
            sourceHeight = object.next();
            String shaderName = (String)((Object)sourceHeight);
            if ((ShaderFile)shadersByName.get(shaderName) == null) continue;
            if (shader.isUpscaler() && plan.getPreScaleHeight() != null) {
                ((Collection)result2).add(INSTANCE.createPreScaleShader(plan.getPreScaleHeight()).getAbsolutePath());
            }
            File source = new File(INSTANCE.getShaderDir(), shader.getLocalName());
            File selected = shader.isUpscaler() && plan.getForceUpscale() && source.exists() ? INSTANCE.createForcedUpscaleShader(source) : source;
            if (!selected.exists() || selected.length() <= 0L) continue;
            ((Collection)result2).add(var2_2.getAbsolutePath());
        }
        return (List)var1_1;
    }

    public static /* synthetic */ List getShaderPaths$default(Anime4KShaderManager anime4KShaderManager, Quality quality, Integer n, int n2, Object object) {
        if ((n2 & 2) != 0) {
            n = null;
        }
        return anime4KShaderManager.getShaderPaths(quality, n);
    }

    /*
     * WARNING - void declaration
     */
    public final String forceUpscaleConditions$KawaiiAnimesKMP_composeApp(String source) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)source, (String)"source");
        return SequencesKt.joinToString$default((Sequence)StringsKt.lineSequence((CharSequence)((CharSequence)var1_1)), (CharSequence)"\n", null, null, (int)0, null, Anime4KShaderManager::forceUpscaleConditions$lambda$0, (int)30, null);
    }

    /*
     * WARNING - void declaration
     */
    private final File createForcedUpscaleShader(File source) {
        void var1_1;
        void generatedDir;
        File file;
        File file2 = file = new File(this.getShaderDir(), "kawaii-managed");
        file.mkdirs();
        File output = new File((File)generatedDir, "Kawaii_Forced_" + source.getName());
        String generated = this.forceUpscaleConditions$KawaiiAnimesKMP_composeApp(FilesKt.readText$default((File)var1_1, null, (int)1, null));
        if (!output.exists() || !Intrinsics.areEqual((Object)FilesKt.readText$default((File)output, null, (int)1, null), (Object)generated)) {
            FilesKt.writeText$default((File)output, (String)((Object)file2), null, (int)2, null);
        }
        return file;
    }

    /*
     * WARNING - void declaration
     */
    private final File createPreScaleShader(int targetHeight) {
        void var1_1;
        void generatedDir;
        File file;
        File file2 = file = new File(this.getShaderDir(), "kawaii-managed");
        file.mkdirs();
        File output = new File((File)generatedDir, "Kawaii_PreScale_" + targetHeight + "p.glsl");
        int n = targetHeight;
        String generated = StringsKt.trimIndent((String)("\n            //!DESC Kawaii Anime4K target preparation (" + n + "p)\n            //!HOOK MAIN\n            //!BIND HOOKED\n            //!WIDTH NATIVE.w NATIVE.h / " + n + " *\n            //!HEIGHT " + (int)var1_1 + "\n\n            vec4 hook() {\n                return HOOKED_tex(HOOKED_pos);\n            }\n        ")) + "\n";
        if (!output.exists() || !Intrinsics.areEqual((Object)FilesKt.readText$default((File)output, null, (int)1, null), (Object)generated)) {
            FilesKt.writeText$default((File)output, (String)((Object)file2), null, (int)2, null);
        }
        return file;
    }

    public final boolean isReady() {
        Anime4KShaderManager anime4KShaderManager = this;
        return anime4KShaderManager.ensureShadersAvailable(CollectionsKt.toList((Iterable)anime4KShaderManager.getAllShaders()));
    }

    /*
     * WARNING - void declaration
     */
    private final boolean ensureShadersAvailable(List<ShaderFile> shaders) {
        boolean bl;
        try {
            Object item$iv$iv;
            Iterator $this$mapTo$iv$iv;
            void $this$map$iv;
            shaders = shaders;
            File file = this.getShaderDir();
            BundledAnime4KShaderStore bundledAnime4KShaderStore = bundledShaders;
            void var2_6 = $this$map$iv;
            Collection destination$iv$iv22 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
            while ($this$mapTo$iv$iv.hasNext()) {
                void p0;
                item$iv$iv = $this$mapTo$iv$iv.next();
                ShaderFile shaderFile = (ShaderFile)item$iv$iv;
                item$iv$iv = destination$iv$iv22;
                item$iv$iv.add((String)p0.getLocalName());
            }
            item$iv$iv = (List)destination$iv$iv22;
            bundledAnime4KShaderStore.install(file, (Collection)item$iv$iv);
            boolean destination$iv$iv22 = true;
        }
        catch (Exception error) {
            void var3_9;
            void var2_7;
            void $this$iv;
            void var1_3;
            Logger $this$mapTo$iv$iv = log;
            Throwable cfr_ignored_0 = (Throwable)var1_3;
            $this$iv.getTag();
            BaseLogger item$iv$iv = (BaseLogger)var2_7;
            Severity severity$iv$iv = Severity.Warn;
            var3_9.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            bl = false;
        }
        return bl;
    }

    private static final File shaderDir_delegate$lambda$0() {
        return new File(DesktopAppDirs.INSTANCE.getAppDir(), "shaders/anime4k/7684e9586f8dcc738af08a1cdceb024cc184f426");
    }

    private static final Set allShaders_delegate$lambda$0() {
        return CollectionsKt.toSet((Iterable)CollectionsKt.plus((Collection)CollectionsKt.flatten((Iterable)macPresets.values()), (Iterable)CollectionsKt.flatten((Iterable)nativePresets.values())));
    }

    private static final CharSequence forceUpscaleConditions$lambda$0(String line) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)line, (String)"line");
        if (StringsKt.startsWith$default((String)line, (String)"//!WHEN ", (boolean)false, (int)2, null)) {
            return "//!WHEN 1";
        }
        return string2;
    }

    static {
        Pair[] pairArray = new Pair[4];
        Pair[] pairArray2 = pairArray;
        pairArray[0] = TuplesKt.to((Object)((Object)Quality.PERFORMANCE), (Object)CollectionsKt.listOf((Object)new ShaderFile("Anime4K_Upscale_Denoise_CNN_x2_S.glsl", "Upscale+Denoise/Anime4K_Upscale_Denoise_CNN_x2_S.glsl")));
        Object[] objectArray = new ShaderFile[3];
        Object[] objectArray2 = objectArray;
        objectArray[0] = new ShaderFile("Anime4K_Clamp_Highlights.glsl", "Restore/Anime4K_Clamp_Highlights.glsl");
        objectArray2[1] = new ShaderFile("Anime4K_Restore_CNN_S.glsl", "Restore/Anime4K_Restore_CNN_S.glsl");
        objectArray2[2] = new ShaderFile("Anime4K_Upscale_CNN_x2_S.glsl", "Upscale/Anime4K_Upscale_CNN_x2_S.glsl");
        pairArray2[1] = TuplesKt.to((Object)((Object)Quality.FAST), (Object)CollectionsKt.listOf((Object[])objectArray2));
        ShaderFile[] shaderFileArray = new ShaderFile[3];
        objectArray2 = shaderFileArray;
        shaderFileArray[0] = new ShaderFile("Anime4K_Clamp_Highlights.glsl", "Restore/Anime4K_Clamp_Highlights.glsl");
        objectArray2[1] = new ShaderFile("Anime4K_Restore_CNN_Soft_M.glsl", "Restore/Anime4K_Restore_CNN_Soft_M.glsl");
        objectArray2[2] = new ShaderFile("Anime4K_Upscale_CNN_x2_M.glsl", "Upscale/Anime4K_Upscale_CNN_x2_M.glsl");
        pairArray2[2] = TuplesKt.to((Object)((Object)Quality.BALANCED), (Object)CollectionsKt.listOf((Object[])objectArray2));
        ShaderFile[] shaderFileArray2 = new ShaderFile[3];
        objectArray2 = shaderFileArray2;
        shaderFileArray2[0] = new ShaderFile("Anime4K_Clamp_Highlights.glsl", "Restore/Anime4K_Clamp_Highlights.glsl");
        objectArray2[1] = new ShaderFile("Anime4K_Restore_CNN_L.glsl", "Restore/Anime4K_Restore_CNN_L.glsl");
        objectArray2[2] = new ShaderFile("Anime4K_Upscale_CNN_x2_L.glsl", "Upscale/Anime4K_Upscale_CNN_x2_L.glsl");
        pairArray2[3] = TuplesKt.to((Object)((Object)Quality.HIGH_QUALITY), (Object)CollectionsKt.listOf((Object[])objectArray2));
        macPresets = MapsKt.mapOf((Pair[])pairArray2);
        Pair[] pairArray3 = new Pair[4];
        pairArray2 = pairArray3;
        pairArray3[0] = TuplesKt.to((Object)((Object)Quality.PERFORMANCE), (Object)CollectionsKt.listOf((Object)new ShaderFile("Anime4K_Upscale_Denoise_CNN_x2_S.glsl", "Upscale+Denoise/Anime4K_Upscale_Denoise_CNN_x2_S.glsl")));
        ShaderFile[] shaderFileArray3 = new ShaderFile[3];
        objectArray2 = shaderFileArray3;
        shaderFileArray3[0] = new ShaderFile("Anime4K_Clamp_Highlights.glsl", "Restore/Anime4K_Clamp_Highlights.glsl");
        objectArray2[1] = new ShaderFile("Anime4K_Restore_CNN_S.glsl", "Restore/Anime4K_Restore_CNN_S.glsl");
        objectArray2[2] = new ShaderFile("Anime4K_Upscale_CNN_x2_S.glsl", "Upscale/Anime4K_Upscale_CNN_x2_S.glsl");
        pairArray2[1] = TuplesKt.to((Object)((Object)Quality.FAST), (Object)CollectionsKt.listOf((Object[])objectArray2));
        ShaderFile[] shaderFileArray4 = new ShaderFile[3];
        objectArray2 = shaderFileArray4;
        shaderFileArray4[0] = new ShaderFile("Anime4K_Clamp_Highlights.glsl", "Restore/Anime4K_Clamp_Highlights.glsl");
        objectArray2[1] = new ShaderFile("Anime4K_Restore_CNN_Soft_M.glsl", "Restore/Anime4K_Restore_CNN_Soft_M.glsl");
        objectArray2[2] = new ShaderFile("Anime4K_Upscale_CNN_x2_M.glsl", "Upscale/Anime4K_Upscale_CNN_x2_M.glsl");
        pairArray2[2] = TuplesKt.to((Object)((Object)Quality.BALANCED), (Object)CollectionsKt.listOf((Object[])objectArray2));
        ShaderFile[] shaderFileArray5 = new ShaderFile[3];
        objectArray2 = shaderFileArray5;
        shaderFileArray5[0] = new ShaderFile("Anime4K_Clamp_Highlights.glsl", "Restore/Anime4K_Clamp_Highlights.glsl");
        objectArray2[1] = new ShaderFile("Anime4K_Restore_CNN_L.glsl", "Restore/Anime4K_Restore_CNN_L.glsl");
        objectArray2[2] = new ShaderFile("Anime4K_Upscale_CNN_x2_L.glsl", "Upscale/Anime4K_Upscale_CNN_x2_L.glsl");
        pairArray2[3] = TuplesKt.to((Object)((Object)Quality.HIGH_QUALITY), (Object)CollectionsKt.listOf((Object[])objectArray2));
        nativePresets = MapsKt.mapOf((Pair[])pairArray2);
        allShaders$delegate = LazyKt.lazy(Anime4KShaderManager::allShaders_delegate$lambda$0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "OFF", "PERFORMANCE", "FAST", "BALANCED", "HIGH_QUALITY", "KawaiiAnimesKMP:composeApp"})
    public static final class Quality
    extends Enum<Quality> {
        private final String label;
        public static final /* enum */ Quality OFF = new Quality("Desactivado");
        public static final /* enum */ Quality PERFORMANCE = new Quality("Rendimiento");
        public static final /* enum */ Quality FAST = new Quality("R\u00e1pido");
        public static final /* enum */ Quality BALANCED = new Quality("Balanceado");
        public static final /* enum */ Quality HIGH_QUALITY = new Quality("Alta Calidad");
        private static final /* synthetic */ Quality[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        /*
         * WARNING - void declaration
         */
        private Quality(String label) {
            void var3_3;
            void var2_2;
            void var1_1;
            this.label = var3_3;
        }

        public final String getLabel() {
            return this.label;
        }

        public static Quality[] values() {
            return (Quality[])$VALUES.clone();
        }

        public static Quality valueOf(String value) {
            String string2;
            return Enum.valueOf(Quality.class, string2);
        }

        public static EnumEntries<Quality> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ Quality[] $values() {
            Quality[] qualityArray = new Quality[5];
            Quality[] qualityArray2 = qualityArray;
            qualityArray[0] = OFF;
            qualityArray2[1] = PERFORMANCE;
            qualityArray2[2] = FAST;
            qualityArray2[3] = BALANCED;
            qualityArray2[4] = HIGH_QUALITY;
            return qualityArray2;
        }

        static {
            $VALUES = Quality.$values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\f\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderFile;", "", "localName", "", "repoPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLocalName", "()Ljava/lang/String;", "getRepoPath", "isUpscaler", "", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class ShaderFile {
        private final String localName;
        private final String repoPath;

        /*
         * WARNING - void declaration
         */
        public ShaderFile(String localName, String repoPath) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)localName, (String)"localName");
            Intrinsics.checkNotNullParameter((Object)repoPath, (String)"repoPath");
            this.localName = var1_1;
            this.repoPath = var2_2;
        }

        public final String getLocalName() {
            return this.localName;
        }

        public final String getRepoPath() {
            return this.repoPath;
        }

        public final boolean isUpscaler() {
            return StringsKt.contains((CharSequence)this.localName, (CharSequence)"Upscale", (boolean)true);
        }

        public final String component1() {
            return this.localName;
        }

        public final String component2() {
            return this.repoPath;
        }

        /*
         * WARNING - void declaration
         */
        public final ShaderFile copy(String localName, String repoPath) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)localName, (String)"localName");
            Intrinsics.checkNotNullParameter((Object)repoPath, (String)"repoPath");
            return new ShaderFile((String)var1_1, (String)var2_2);
        }

        public static /* synthetic */ ShaderFile copy$default(ShaderFile shaderFile, String string2, String string3, int n, Object object) {
            if ((n & 1) != 0) {
                string2 = shaderFile.localName;
            }
            if ((n & 2) != 0) {
                string3 = shaderFile.repoPath;
            }
            return shaderFile.copy(string2, string3);
        }

        public final String toString() {
            return "ShaderFile(localName=" + this.localName + ", repoPath=" + this.repoPath + ")";
        }

        public final int hashCode() {
            int n = this.localName.hashCode();
            n = n * 31 + this.repoPath.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            ShaderFile shaderFile;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShaderFile)) {
                return false;
            }
            shaderFile = shaderFile;
            if (!Intrinsics.areEqual((Object)this.localName, (Object)shaderFile.localName)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.repoPath, (Object)shaderFile.repoPath);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\t\u0010\u001a\u001a\u00020\nH\u00c6\u0003JL\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0006H\u00d6\u0081\u0004J\n\u0010 \u001a\u00020\u0004H\u00d6\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00ca\u0001\f\b\"\u0012\b\b#\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006!"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderPlan;", "", "shaderNames", "", "", "sourceHeight", "", "targetHeight", "preScaleHeight", "forceUpscale", "", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "getShaderNames", "()Ljava/util/List;", "getSourceHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTargetHeight", "getPreScaleHeight", "getForceUpscale", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$ShaderPlan;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class ShaderPlan {
        private final List<String> shaderNames;
        private final Integer sourceHeight;
        private final Integer targetHeight;
        private final Integer preScaleHeight;
        private final boolean forceUpscale;
        @JvmField
        public static final int $stable = 8;

        /*
         * WARNING - void declaration
         */
        public ShaderPlan(List<String> shaderNames, Integer sourceHeight, Integer targetHeight, Integer preScaleHeight, boolean forceUpscale) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(shaderNames, (String)"shaderNames");
            this.shaderNames = var1_1;
            this.sourceHeight = var2_2;
            this.targetHeight = var3_3;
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

        /*
         * WARNING - void declaration
         */
        public final ShaderPlan copy(List<String> shaderNames, Integer sourceHeight, Integer targetHeight, Integer preScaleHeight, boolean forceUpscale) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(shaderNames, (String)"shaderNames");
            return new ShaderPlan((List<String>)var1_1, (Integer)var2_2, (Integer)var3_3, preScaleHeight, forceUpscale);
        }

        public static /* synthetic */ ShaderPlan copy$default(ShaderPlan shaderPlan, List list, Integer n, Integer n2, Integer n3, boolean bl, int n4, Object object) {
            if ((n4 & 1) != 0) {
                list = shaderPlan.shaderNames;
            }
            if ((n4 & 2) != 0) {
                n = shaderPlan.sourceHeight;
            }
            if ((n4 & 4) != 0) {
                n2 = shaderPlan.targetHeight;
            }
            if ((n4 & 8) != 0) {
                n3 = shaderPlan.preScaleHeight;
            }
            if ((n4 & 0x10) != 0) {
                bl = shaderPlan.forceUpscale;
            }
            return shaderPlan.copy(list, n, n2, n3, bl);
        }

        public final String toString() {
            return "ShaderPlan(shaderNames=" + this.shaderNames + ", sourceHeight=" + this.sourceHeight + ", targetHeight=" + this.targetHeight + ", preScaleHeight=" + this.preScaleHeight + ", forceUpscale=" + this.forceUpscale + ")";
        }

        public final int hashCode() {
            int n = ((Object)this.shaderNames).hashCode();
            n = n * 31 + (this.sourceHeight == null ? 0 : ((Object)this.sourceHeight).hashCode());
            n = n * 31 + (this.targetHeight == null ? 0 : ((Object)this.targetHeight).hashCode());
            n = n * 31 + (this.preScaleHeight == null ? 0 : ((Object)this.preScaleHeight).hashCode());
            n = n * 31 + Boolean.hashCode(this.forceUpscale);
            return n;
        }

        public final boolean equals(Object other) {
            ShaderPlan shaderPlan;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShaderPlan)) {
                return false;
            }
            shaderPlan = shaderPlan;
            if (!Intrinsics.areEqual(this.shaderNames, shaderPlan.shaderNames)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.sourceHeight, (Object)shaderPlan.sourceHeight)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.targetHeight, (Object)shaderPlan.targetHeight)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.preScaleHeight, (Object)shaderPlan.preScaleHeight)) {
                return false;
            }
            return this.forceUpscale == shaderPlan.forceUpscale;
        }
    }
}

