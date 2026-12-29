/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  com.sun.jna.Library
 *  com.sun.jna.Native
 *  com.sun.jna.Platform
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.io.FilesKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxGpuPlaybackRoute;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxGpuRenderer;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxGpuVendor;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxVaapiRenderNode;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxVideoAccelerationSupport;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxVideoDriverAssessment;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxVideoDriverIssue;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Platform;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001:\u0001rB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003JC\u0010.\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010/\u001a\u0002002\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000'2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u0002000'2\b\b\u0002\u00103\u001a\u00020\u0005H\u0000\u00a2\u0006\u0002\b4JA\u00105\u001a\u00020\u00132\b\b\u0002\u0010/\u001a\u0002002\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000'2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u0002000'2\b\b\u0002\u00103\u001a\u00020\u0005H\u0000\u00a2\u0006\u0002\b6J\u0015\u00107\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u0005H\u0000\u00a2\u0006\u0002\b9J\u0015\u0010:\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u0005H\u0000\u00a2\u0006\u0002\b;J\u001d\u0010<\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u0005H\u0000\u00a2\u0006\u0002\b>J\u001b\u0010?\u001a\u00020\u00052\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0000\u00a2\u0006\u0002\bAJ\u001b\u0010B\u001a\u00020\u001e2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0000\u00a2\u0006\u0002\bCJ\u0019\u0010D\u001a\u0004\u0018\u00010\u00052\b\u0010E\u001a\u0004\u0018\u00010\u0005H\u0000\u00a2\u0006\u0002\bFJ\u000f\u0010G\u001a\u0004\u0018\u00010\u0005H\u0000\u00a2\u0006\u0002\bHJ\u000f\u0010I\u001a\u0004\u0018\u00010\u0005H\u0000\u00a2\u0006\u0002\bJJ'\u0010K\u001a\u0004\u0018\u00010\u00052\b\u0010L\u001a\u0004\u0018\u00010\u00052\f\u00101\u001a\b\u0012\u0004\u0012\u0002000'H\u0000\u00a2\u0006\u0002\bMJ\u001f\u0010N\u001a\u0004\u0018\u00010\u00052\u0006\u0010/\u001a\u0002002\u0006\u0010O\u001a\u000200H\u0000\u00a2\u0006\u0002\bPJ#\u0010Q\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010/\u001a\u0002002\u0006\u0010O\u001a\u000200H\u0000\u00a2\u0006\u0002\bRJ\u0017\u0010S\u001a\u0004\u0018\u00010\u00052\u0006\u0010T\u001a\u00020\u0005H\u0000\u00a2\u0006\u0002\bUJ\u0017\u0010V\u001a\u0004\u0018\u00010\u00052\u0006\u0010T\u001a\u00020\u0005H\u0000\u00a2\u0006\u0002\bWJE\u0010X\u001a\u0004\u0018\u00010Y2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050[2\b\u0010\\\u001a\u0004\u0018\u00010\u00052\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u000e\b\u0002\u0010^\u001a\b\u0012\u0004\u0012\u00020(0'H\u0000\u00a2\u0006\u0002\b_J\u0012\u0010`\u001a\u0004\u0018\u00010a2\u0006\u0010b\u001a\u00020\u0005H\u0002J\u0016\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010/\u001a\u000200H\u0002J/\u0010d\u001a\u00020\u000f2\f\u0010e\u001a\b\u0012\u0004\u0012\u0002000'2\u0012\u0010f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050g\"\u00020\u0005H\u0002\u00a2\u0006\u0002\u0010hJ\u0016\u0010i\u001a\u00020\u000f2\f\u0010e\u001a\b\u0012\u0004\u0012\u0002000'H\u0002J\u000e\u0010j\u001a\b\u0012\u0004\u0012\u0002000'H\u0002J\u000e\u0010k\u001a\b\u0012\u0004\u0012\u0002000'H\u0002J\u000e\u0010l\u001a\b\u0012\u0004\u0012\u0002000'H\u0002J(\u0010m\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u00052\u0006\u0010n\u001a\u00020\u00052\u0006\u0010o\u001a\u00020\u00052\u0006\u0010p\u001a\u00020\u0005H\u0002J\u0010\u0010q\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00188F\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00188F\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u001b\u0010\u001d\u001a\u00020\u001e8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b\u001f\u0010 R\u001b\u0010\"\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b#\u0010$R!\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010\r\u001a\u0004\b)\u0010*R\u0013\u0010,\u001a\u0004\u0018\u00010\u00058F\u00a2\u0006\u0006\u001a\u0004\b-\u0010$\u00ca\u0001\f\bt\u0012\b\bu\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006s"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport;", "", "<init>", "()V", "AMD_VENDOR", "", "INTEL_VENDOR", "NVIDIA_VENDOR", "gpuVendors", "", "getGpuVendors", "()Ljava/util/Set;", "gpuVendors$delegate", "Lkotlin/Lazy;", "hasMultipleGpuVendors", "", "getHasMultipleGpuVendors", "()Z", "driverAssessment", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverAssessment;", "getDriverAssessment", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverAssessment;", "driverAssessment$delegate", "missingDriverIssue", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverIssue;", "getMissingDriverIssue", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverIssue;", "recommendedDriverIssue", "getRecommendedDriverIssue", "preferredGpuRenderer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuRenderer;", "getPreferredGpuRenderer", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuRenderer;", "preferredGpuRenderer$delegate", "preferredHardwareDecoder", "getPreferredHardwareDecoder", "()Ljava/lang/String;", "preferredHardwareDecoder$delegate", "vaapiRenderNodes", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVaapiRenderNode;", "getVaapiRenderNodes", "()Ljava/util/List;", "vaapiRenderNodes$delegate", "preferredVaapiDevice", "getPreferredVaapiDevice", "detectMissingDriver", "drmRoot", "Ljava/io/File;", "driverDirectories", "nvidiaLibraryDirectories", "osRelease", "detectMissingDriver$KawaiiAnimesKMP_composeApp", "detectDriverAssessment", "detectDriverAssessment$KawaiiAnimesKMP_composeApp", "isDirectHardwareDecoder", "hwdec", "isDirectHardwareDecoder$KawaiiAnimesKMP_composeApp", "isHardwareDecoder", "isHardwareDecoder$KawaiiAnimesKMP_composeApp", "fallbackWarning", "requestedBackend", "fallbackWarning$KawaiiAnimesKMP_composeApp", "choosePreferredHardwareDecoder", "vendors", "choosePreferredHardwareDecoder$KawaiiAnimesKMP_composeApp", "choosePreferredGpuRenderer", "choosePreferredGpuRenderer$KawaiiAnimesKMP_composeApp", "configureVulkanDiagnosticsEnvironment", "environment", "configureVulkanDiagnosticsEnvironment$KawaiiAnimesKMP_composeApp", "configureLibvaDriverEnvironment", "configureLibvaDriverEnvironment$KawaiiAnimesKMP_composeApp", "configureLibvaDriversPathEnvironment", "configureLibvaDriversPathEnvironment$KawaiiAnimesKMP_composeApp", "chooseLibvaDriversPath", "environmentPath", "chooseLibvaDriversPath$KawaiiAnimesKMP_composeApp", "detectPreferredVaapiDevice", "deviceRoot", "detectPreferredVaapiDevice$KawaiiAnimesKMP_composeApp", "detectVaapiRenderNodes", "detectVaapiRenderNodes$KawaiiAnimesKMP_composeApp", "parseVulkanDeviceName", "message", "parseVulkanDeviceName$KawaiiAnimesKMP_composeApp", "parseSelectedVulkanDeviceName", "parseSelectedVulkanDeviceName$KawaiiAnimesKMP_composeApp", "chooseNextHybridPlaybackRoute", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuPlaybackRoute;", "vulkanDeviceNames", "", "selectedDeviceName", "attemptedDeviceNames", "renderNodes", "chooseNextHybridPlaybackRoute$KawaiiAnimesKMP_composeApp", "vendorFromVulkanDeviceName", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;", "deviceName", "readGpuVendors", "driverExists", "directories", "libraryNames", "", "(Ljava/util/List;[Ljava/lang/String;)Z", "nvidiaDecodeBackendExists", "defaultDriverDirectories", "knownLibvaDriverDirectories", "defaultNvidiaLibraryDirectories", "installCommand", "debianPackage", "fedoraPackage", "archPackage", "nvidiaInstallCommand", "LibC", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nLinuxVideoAccelerationSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinuxVideoAccelerationSupport.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,518:1\n1#2:519\n832#3:520\n862#3,2:521\n1745#3:523\n1820#3,3:524\n1227#3:527\n2091#3,3:528\n2091#3,2:535\n2093#3:539\n1855#3,8:540\n777#3:548\n873#3,2:549\n1745#3:551\n1820#3,3:552\n1855#3,8:555\n2091#3,2:563\n2093#3:567\n296#3,2:568\n18#4:531\n18#4:534\n783#5:532\n783#5:533\n1578#5,2:565\n15309#6,2:537\n*S KotlinDebug\n*F\n+ 1 LinuxVideoAccelerationSupport.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport\n*L\n181#1:520\n181#1:521,2\n182#1:523\n182#1:524,3\n183#1:527\n184#1:528,3\n437#1:535,2\n437#1:539\n440#1:540,8\n455#1:548\n455#1:549,2\n456#1:551\n456#1:552,3\n458#1:555,8\n441#1:563,2\n441#1:567\n378#1:568,2\n324#1:531\n428#1:534\n327#1:532\n405#1:533\n445#1:565,2\n437#1:537,2\n*E\n"})
public final class LinuxVideoAccelerationSupport {
    public static final LinuxVideoAccelerationSupport INSTANCE = new LinuxVideoAccelerationSupport();
    private static final String AMD_VENDOR = "0x1002";
    private static final String INTEL_VENDOR = "0x8086";
    private static final String NVIDIA_VENDOR = "0x10de";
    private static final Lazy gpuVendors$delegate = LazyKt.lazy(LinuxVideoAccelerationSupport::gpuVendors_delegate$lambda$0);
    private static final Lazy driverAssessment$delegate = LazyKt.lazy(LinuxVideoAccelerationSupport::driverAssessment_delegate$lambda$0);
    private static final Lazy preferredGpuRenderer$delegate = LazyKt.lazy(LinuxVideoAccelerationSupport::preferredGpuRenderer_delegate$lambda$0);
    private static final Lazy preferredHardwareDecoder$delegate = LazyKt.lazy(LinuxVideoAccelerationSupport::preferredHardwareDecoder_delegate$lambda$0);
    private static final Lazy vaapiRenderNodes$delegate = LazyKt.lazy(LinuxVideoAccelerationSupport::vaapiRenderNodes_delegate$lambda$0);
    @JvmField
    private static int $stable;

    private LinuxVideoAccelerationSupport() {
    }

    private static Set<String> getGpuVendors() {
        Lazy lazy = gpuVendors$delegate;
        return (Set)lazy.getValue();
    }

    public final boolean getHasMultipleGpuVendors() {
        return LinuxVideoAccelerationSupport.getGpuVendors().size() > 1;
    }

    private static LinuxVideoDriverAssessment getDriverAssessment() {
        Lazy lazy = driverAssessment$delegate;
        return (LinuxVideoDriverAssessment)lazy.getValue();
    }

    public final LinuxVideoDriverIssue getMissingDriverIssue() {
        return LinuxVideoAccelerationSupport.getDriverAssessment().getBlockingIssue();
    }

    public final LinuxVideoDriverIssue getRecommendedDriverIssue() {
        return LinuxVideoAccelerationSupport.getDriverAssessment().getRecommendedIssue();
    }

    public static LinuxGpuRenderer getPreferredGpuRenderer() {
        Lazy lazy = preferredGpuRenderer$delegate;
        return (LinuxGpuRenderer)lazy.getValue();
    }

    public static String getPreferredHardwareDecoder() {
        Lazy lazy = preferredHardwareDecoder$delegate;
        return (String)lazy.getValue();
    }

    private static List<LinuxVaapiRenderNode> getVaapiRenderNodes() {
        Lazy lazy = vaapiRenderNodes$delegate;
        return (List)lazy.getValue();
    }

    public final String getPreferredVaapiDevice() {
        LinuxVaapiRenderNode linuxVaapiRenderNode = (LinuxVaapiRenderNode)CollectionsKt.firstOrNull(LinuxVideoAccelerationSupport.getVaapiRenderNodes());
        if (linuxVaapiRenderNode != null) {
            return linuxVaapiRenderNode.getDevicePath();
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private LinuxVideoDriverIssue detectMissingDriver$KawaiiAnimesKMP_composeApp(File drmRoot, List<? extends File> driverDirectories, List<? extends File> nvidiaLibraryDirectories, String osRelease) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)drmRoot, (String)"drmRoot");
        Intrinsics.checkNotNullParameter(driverDirectories, (String)"driverDirectories");
        Intrinsics.checkNotNullParameter(nvidiaLibraryDirectories, (String)"nvidiaLibraryDirectories");
        Intrinsics.checkNotNullParameter((Object)osRelease, (String)"osRelease");
        return this.detectDriverAssessment$KawaiiAnimesKMP_composeApp((File)var1_1, (List<? extends File>)var2_2, (List<? extends File>)var3_3, osRelease).getBlockingIssue();
    }

    private static /* synthetic */ LinuxVideoDriverIssue detectMissingDriver$KawaiiAnimesKMP_composeApp$default$949013f(LinuxVideoAccelerationSupport linuxVideoAccelerationSupport, File file, List list, List list2, String object, int n) {
        if ((n & 1) != 0) {
            file = new File("/sys/class/drm");
        }
        if ((n & 2) != 0) {
            list = linuxVideoAccelerationSupport.defaultDriverDirectories();
        }
        if ((n & 4) != 0) {
            list2 = LinuxVideoAccelerationSupport.defaultNvidiaLibraryDirectories();
        }
        if ((n & 8) != 0) {
            Object object2;
            try {
                object2 = Result.constructor-impl((Object)FilesKt.readText$default((File)new File("/etc/os-release"), null, (int)1, null));
            }
            catch (Throwable throwable) {
                object2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            }
            object = object2;
            object2 = "";
            object = (String)(Result.isFailure-impl((Object)object) ? object2 : object);
        }
        Intrinsics.checkNotNullParameter((Object)file, (String)"drmRoot");
        Intrinsics.checkNotNullParameter(list, (String)"driverDirectories");
        Intrinsics.checkNotNullParameter(list2, (String)"nvidiaLibraryDirectories");
        Intrinsics.checkNotNullParameter((Object)object, (String)"osRelease");
        return linuxVideoAccelerationSupport.detectDriverAssessment$KawaiiAnimesKMP_composeApp(file, list, list2, (String)object).getBlockingIssue();
    }

    /*
     * WARNING - void declaration
     */
    private LinuxVideoDriverAssessment detectDriverAssessment$KawaiiAnimesKMP_composeApp(File drmRoot, List<? extends File> driverDirectories, List<? extends File> nvidiaLibraryDirectories, String osRelease) {
        boolean bl;
        Iterator iterator;
        Iterable iterable;
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv;
        Iterable $this$filterNotTo$iv$iv;
        Pair pair;
        String[] stringArray;
        Intrinsics.checkNotNullParameter((Object)drmRoot, (String)"drmRoot");
        Intrinsics.checkNotNullParameter(driverDirectories, (String)"driverDirectories");
        Intrinsics.checkNotNullParameter(nvidiaLibraryDirectories, (String)"nvidiaLibraryDirectories");
        Intrinsics.checkNotNullParameter((Object)osRelease, (String)"osRelease");
        Set<String> vendors = LinuxVideoAccelerationSupport.readGpuVendors(drmRoot);
        Object object = CollectionsKt.createListBuilder();
        Iterable $this$detectDriverAssessment_u24lambda_u241 = object;
        if (vendors.contains(AMD_VENDOR)) {
            String[] stringArray2 = new String[1];
            stringArray = stringArray2;
            stringArray2[0] = "radeonsi_drv_video.so";
            $this$detectDriverAssessment_u24lambda_u241.add(TuplesKt.to((Object)LinuxVideoAccelerationSupport.driverExists(driverDirectories, stringArray), (Object)new LinuxVideoDriverIssue("AMD", "radeonsi_drv_video.so (VA-API)", LinuxVideoAccelerationSupport.installCommand(osRelease, "mesa-va-drivers", "mesa-va-drivers-freeworld", "mesa"))));
        }
        if (vendors.contains(INTEL_VENDOR)) {
            String[] stringArray3 = new String[2];
            stringArray = stringArray3;
            stringArray3[0] = "iHD_drv_video.so";
            stringArray[1] = "i965_drv_video.so";
            $this$detectDriverAssessment_u24lambda_u241.add(TuplesKt.to((Object)LinuxVideoAccelerationSupport.driverExists(driverDirectories, stringArray), (Object)new LinuxVideoDriverIssue("Intel", "iHD_drv_video.so o i965_drv_video.so (VA-API)", LinuxVideoAccelerationSupport.installCommand(osRelease, "intel-media-va-driver", "intel-media-driver", "intel-media-driver"))));
        }
        if (vendors.contains(NVIDIA_VENDOR)) {
            $this$detectDriverAssessment_u24lambda_u241.add(TuplesKt.to((Object)LinuxVideoAccelerationSupport.nvidiaDecodeBackendExists(CollectionsKt.plus((Collection)driverDirectories, (Iterable)((Iterable)pair))), (Object)new LinuxVideoDriverIssue("NVIDIA", "NVDEC (libcuda/libnvcuvid) o VDPAU (libvdpau_nvidia)", LinuxVideoAccelerationSupport.nvidiaInstallCommand(osRelease))));
        }
        List detectedDrivers = CollectionsKt.build((List)object);
        $this$detectDriverAssessment_u24lambda_u241 = detectedDrivers;
        stringArray = $this$detectDriverAssessment_u24lambda_u241;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
            $this$detectDriverAssessment_u24lambda_u241 = (Pair)element$iv$iv;
            boolean bl2 = (Boolean)$this$detectDriverAssessment_u24lambda_u241.component1();
            if (bl2) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filterNotTo$iv$iv = $this$map$iv = (Iterable)((List)destination$iv$iv);
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            iterable = (Pair)item$iv$iv;
            Collection collection = destination$iv$iv;
            object = (LinuxVideoDriverIssue)iterable.component2();
            collection.add(object);
        }
        iterable = (List)((Object)iterator);
        List missingIssues = CollectionsKt.sortedWith((Iterable)iterable, (Comparator)new Comparator(){

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var1_1;
                Comparable comparable;
                int n = Intrinsics.areEqual((Object)((LinuxVideoDriverIssue)(a = (LinuxVideoDriverIssue)a)).getGpuName(), (Object)"NVIDIA") ? 0 : 1;
                LinuxVideoDriverIssue issue = (LinuxVideoDriverIssue)((Object)comparable);
                comparable = Integer.valueOf(n);
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(Intrinsics.areEqual((Object)var1_1.getGpuName(), (Object)"NVIDIA") ? 0 : 1));
            }
        });
        Iterable $this$any$iv = detectedDrivers;
        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
            for (Object t : t) {
                pair = (Pair)t;
                boolean bl3 = (Boolean)pair.component1();
                if (!bl3) continue;
                bl = true;
                break;
            }
        } else {
            boolean bl4;
            bl = bl4 = false;
        }
        if (bl) {
            return new LinuxVideoDriverAssessment(null, (LinuxVideoDriverIssue)CollectionsKt.firstOrNull((List)missingIssues));
        }
        return new LinuxVideoDriverAssessment((LinuxVideoDriverIssue)CollectionsKt.firstOrNull((List)missingIssues), null);
    }

    private static /* synthetic */ LinuxVideoDriverAssessment detectDriverAssessment$KawaiiAnimesKMP_composeApp$default$5e313ee4(LinuxVideoAccelerationSupport linuxVideoAccelerationSupport, File file, List list, List list2, String object, int n) {
        Object object2;
        file = new File("/sys/class/drm");
        list = linuxVideoAccelerationSupport.defaultDriverDirectories();
        list2 = LinuxVideoAccelerationSupport.defaultNvidiaLibraryDirectories();
        try {
            object2 = Result.constructor-impl((Object)FilesKt.readText$default((File)new File("/etc/os-release"), null, (int)1, null));
        }
        catch (Throwable throwable) {
            object2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object = object2;
        object2 = "";
        object = (String)(Result.isFailure-impl((Object)object) ? object2 : object);
        return linuxVideoAccelerationSupport.detectDriverAssessment$KawaiiAnimesKMP_composeApp(file, list, list2, (String)object);
    }

    /*
     * WARNING - void declaration
     */
    public final boolean isDirectHardwareDecoder$KawaiiAnimesKMP_composeApp(String hwdec) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)hwdec, (String)"hwdec");
        String string2 = ((Object)StringsKt.trim((CharSequence)hwdec)).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        String normalized = string2;
        return LinuxVideoAccelerationSupport.isHardwareDecoder$KawaiiAnimesKMP_composeApp(string2) && !StringsKt.endsWith$default((String)var1_1, (String)"-copy", (boolean)false, (int)2, null);
    }

    private static boolean isHardwareDecoder$KawaiiAnimesKMP_composeApp(String hwdec) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)hwdec, (String)"hwdec");
        String string3 = ((Object)StringsKt.trim((CharSequence)hwdec)).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
        String normalized = string3;
        return ((CharSequence)string3).length() > 0 && !Intrinsics.areEqual((Object)normalized, (Object)"no") && !Intrinsics.areEqual((Object)string2, (Object)"unknown");
    }

    /*
     * WARNING - void declaration
     */
    public final String fallbackWarning$KawaiiAnimesKMP_composeApp(String hwdec, String requestedBackend) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)hwdec, (String)"hwdec");
        Intrinsics.checkNotNullParameter((Object)requestedBackend, (String)"requestedBackend");
        if (LinuxVideoAccelerationSupport.isHardwareDecoder$KawaiiAnimesKMP_composeApp(hwdec)) {
            return "Decodificaci\u00f3n por hardware activa con hwdec=" + hwdec + ", pero esta ruta copia los fotogramas y no es zero-copy. Se solicit\u00f3 " + requestedBackend + ".";
        }
        return "La decodificaci\u00f3n directa por GPU fall\u00f3: mpv solicit\u00f3 " + (String)var2_2 + " y termin\u00f3 usando hwdec=" + (String)var1_1 + ". La reproducci\u00f3n contin\u00faa por CPU como \u00faltimo recurso.";
    }

    private static String choosePreferredHardwareDecoder$KawaiiAnimesKMP_composeApp(Set<String> vendors) {
        Set<String> set;
        Intrinsics.checkNotNullParameter(vendors, (String)"vendors");
        if (vendors.contains(NVIDIA_VENDOR) && (vendors.contains(AMD_VENDOR) || vendors.contains(INTEL_VENDOR))) {
            return "vulkan,nvdec,vaapi,vdpau,vulkan-copy,nvdec-copy,vaapi-copy,vdpau-copy";
        }
        if (vendors.contains(NVIDIA_VENDOR)) {
            return "vulkan,nvdec,vdpau,vulkan-copy,nvdec-copy,vdpau-copy";
        }
        if (vendors.contains(AMD_VENDOR) || set.contains(INTEL_VENDOR)) {
            return "vaapi,vaapi-copy";
        }
        return "auto";
    }

    private static LinuxGpuRenderer choosePreferredGpuRenderer$KawaiiAnimesKMP_composeApp(Set<String> vendors) {
        Set<String> set;
        Intrinsics.checkNotNullParameter(vendors, (String)"vendors");
        if (vendors.contains(NVIDIA_VENDOR) && (vendors.contains(AMD_VENDOR) || vendors.contains(INTEL_VENDOR))) {
            return new LinuxGpuRenderer("vulkan,opengl", "x11vk,x11egl,x11");
        }
        if (vendors.contains(NVIDIA_VENDOR)) {
            return new LinuxGpuRenderer("vulkan,opengl", "x11vk,x11");
        }
        if (set.size() > 1) {
            return new LinuxGpuRenderer("vulkan,opengl", "x11vk,x11egl,x11");
        }
        return new LinuxGpuRenderer("opengl", "x11egl,x11");
    }

    public static String configureVulkanDiagnosticsEnvironment$KawaiiAnimesKMP_composeApp(String environment) {
        String string2;
        if (!DesktopPlatform.INSTANCE.isLinux() || !Intrinsics.areEqual((Object)environment, (Object)"testing")) {
            return null;
        }
        environment = System.getenv("VK_LOADER_DEBUG");
        if (environment != null) {
            String string3 = environment;
            if ((environment = !StringsKt.isBlank((CharSequence)environment) ? environment : null) != null) {
                string3 = environment;
                return string3;
            }
        }
        String value = "error,warn,driver";
        if (!(LibC.Companion.getINSTANCE().setenv("VK_LOADER_DEBUG", value, 0) == 0)) {
            value = "No se pudo configurar VK_LOADER_DEBUG";
            throw new IllegalStateException(value.toString());
        }
        return string2;
    }

    public static String configureLibvaDriverEnvironment$KawaiiAnimesKMP_composeApp() {
        if (!DesktopPlatform.INSTANCE.isLinux()) {
            return null;
        }
        String string2 = System.getenv("LIBVA_DRIVER_NAME");
        if (string2 != null) {
            String string3 = string2;
            String string4 = string2;
            if (!StringsKt.isBlank((CharSequence)string2)) {
                return string3;
            }
            return null;
        }
        return null;
    }

    /*
     * Unable to fully structure code
     */
    public final String configureLibvaDriversPathEnvironment$KawaiiAnimesKMP_composeApp() {
        if (!DesktopPlatform.INSTANCE.isLinux()) {
            return null;
        }
        existingPath = System.getenv("LIBVA_DRIVERS_PATH");
        var3_2 = LinuxVideoAccelerationSupport.knownLibvaDriverDirectories();
        var2_3 = existingPath;
        Intrinsics.checkNotNullParameter(var3_2, (String)"driverDirectories");
        if (var2_3 == null) ** GOTO lbl-1000
        var4_4 = var2_3;
        if ((var2_3 = StringsKt.isBlank((CharSequence)((CharSequence)var2_3)) == false != false ? var2_3 : null) != null) {
            v0 = var4_4 = var2_3;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = var2_3 = SequencesKt.toList((Sequence)SequencesKt.distinct((Sequence)SequencesKt.map((Sequence)SequencesKt.filter((Sequence)CollectionsKt.asSequence((Iterable)var3_2), (Function1)chooseLibvaDriversPath.3.INSTANCE), (Function1)chooseLibvaDriversPath.4.INSTANCE)));
            if ((var2_3 = ((Collection)var2_3).isEmpty() == false != false ? var2_3 : null) != null) {
                v1 = (Iterable)var2_3;
                v2 = File.pathSeparator;
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"pathSeparator");
                v0 = CollectionsKt.joinToString$default((Iterable)v1, (CharSequence)v2, null, null, (int)0, null, null, (int)62, null);
            } else {
                v0 = null;
            }
        }
        if (v0 == null) {
            return null;
        }
        selectedPath = v0;
        if ((var1_1 = (CharSequence)var1_1) == null || StringsKt.isBlank((CharSequence)var1_1) != false) {
            if (!(LibC.Companion.getINSTANCE().setenv("LIBVA_DRIVERS_PATH", (String)selectedPath, 0) == 0)) {
                var1_1 = "No se pudo configurar LIBVA_DRIVERS_PATH";
                throw new IllegalStateException(var1_1.toString());
            }
        }
        return var2_3;
    }

    /*
     * WARNING - void declaration
     */
    private static String chooseLibvaDriversPath$KawaiiAnimesKMP_composeApp(String environmentPath, List<? extends File> driverDirectories) {
        void var1_1;
        Object object;
        Object object2;
        Intrinsics.checkNotNullParameter(driverDirectories, (String)"driverDirectories");
        if (environmentPath != null) {
            object = object2;
            if ((object2 = !StringsKt.isBlank((CharSequence)((CharSequence)object2)) ? object2 : null) != null) {
                object = object2;
                return object;
            }
        }
        object = object2 = SequencesKt.toList((Sequence)SequencesKt.distinct((Sequence)SequencesKt.map((Sequence)SequencesKt.filter((Sequence)CollectionsKt.asSequence((Iterable)((Iterable)var1_1)), (Function1)chooseLibvaDriversPath.3.INSTANCE), (Function1)chooseLibvaDriversPath.4.INSTANCE)));
        if ((object2 = !((Collection)object2).isEmpty() ? object2 : null) != null) {
            Iterable iterable = (Iterable)object2;
            String string2 = File.pathSeparator;
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"pathSeparator");
            return CollectionsKt.joinToString$default((Iterable)iterable, (CharSequence)string2, null, null, (int)0, null, null, (int)62, null);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private String detectPreferredVaapiDevice$KawaiiAnimesKMP_composeApp(File drmRoot, File deviceRoot) {
        void var2_2;
        LinuxVaapiRenderNode linuxVaapiRenderNode;
        Intrinsics.checkNotNullParameter((Object)drmRoot, (String)"drmRoot");
        Intrinsics.checkNotNullParameter((Object)deviceRoot, (String)"deviceRoot");
        linuxVaapiRenderNode = (LinuxVaapiRenderNode)CollectionsKt.firstOrNull(LinuxVideoAccelerationSupport.detectVaapiRenderNodes$KawaiiAnimesKMP_composeApp((File)((Object)linuxVaapiRenderNode), (File)var2_2));
        if (linuxVaapiRenderNode != null) {
            return linuxVaapiRenderNode.getDevicePath();
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static List<LinuxVaapiRenderNode> detectVaapiRenderNodes$KawaiiAnimesKMP_composeApp(File drmRoot, File deviceRoot) {
        void var1_1;
        File[] fileArray;
        Intrinsics.checkNotNullParameter((Object)drmRoot, (String)"drmRoot");
        Intrinsics.checkNotNullParameter((Object)deviceRoot, (String)"deviceRoot");
        File[] fileArray2 = fileArray = fileArray.listFiles();
        if (fileArray == null) {
            fileArray2 = new File[]{};
        }
        fileArray = SequencesKt.filter((Sequence)ArraysKt.asSequence((Object[])fileArray2), LinuxVideoAccelerationSupport::detectVaapiRenderNodes$lambda$0);
        return SequencesKt.toList((Sequence)SequencesKt.mapNotNull((Sequence)SequencesKt.sortedWith((Sequence)fileArray, (Comparator)new Comparator(){

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var1_1;
                Comparable comparable;
                a = (File)a;
                File it = (File)comparable;
                comparable = (Comparable)((Object)((File)a).getName());
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)var1_1.getName())));
            }
        }), arg_0 -> LinuxVideoAccelerationSupport.detectVaapiRenderNodes$lambda$2((File)var1_1, arg_0)));
    }

    public static String parseVulkanDeviceName$KawaiiAnimesKMP_composeApp(String message) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        Object object2 = object = new Regex("^GPU \\d+: (.+) v\\d+(?:\\.\\d+)+ \\([^)]+\\)$").matchEntire((CharSequence)((Object)StringsKt.trim((CharSequence)((CharSequence)object))).toString());
        if (object != null && (object2 = object2.getGroupValues()) != null && (object2 = (String)object2.get(1)) != null && (object2 = ((Object)StringsKt.trim((CharSequence)((CharSequence)object2))).toString()) != null) {
            object = object2;
            Object object3 = object2;
            if (((CharSequence)object2).length() > 0) {
                return object;
            }
            return null;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public static String parseSelectedVulkanDeviceName$KawaiiAnimesKMP_composeApp(String message) {
        void var2_2;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        String it = string3 = ((Object)StringsKt.trim((CharSequence)StringsKt.removePrefix((String)((Object)StringsKt.trim((CharSequence)message)).toString(), (CharSequence)"Device Name:"))).toString();
        if (StringsKt.startsWith$default((String)((Object)StringsKt.trim((CharSequence)string2)).toString(), (String)"Device Name:", (boolean)false, (int)2, null) && ((CharSequence)var2_2).length() > 0) {
            return string3;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static LinuxGpuPlaybackRoute chooseNextHybridPlaybackRoute$KawaiiAnimesKMP_composeApp(Collection<String> vulkanDeviceNames, String selectedDeviceName, Set<String> attemptedDeviceNames, List<LinuxVaapiRenderNode> renderNodes) {
        void var3_3;
        void var1_1;
        Collection<String> collection;
        void var2_2;
        Set set;
        Intrinsics.checkNotNullParameter(vulkanDeviceNames, (String)"vulkanDeviceNames");
        Intrinsics.checkNotNullParameter(attemptedDeviceNames, (String)"attemptedDeviceNames");
        Intrinsics.checkNotNullParameter(renderNodes, (String)"renderNodes");
        Set $this$chooseNextHybridPlaybackRoute_u24lambda_u240 = set = SetsKt.createSetBuilder();
        set.addAll((Collection)var2_2);
        String string2 = selectedDeviceName;
        if (string2 != null) {
            String p0 = string2;
            $this$chooseNextHybridPlaybackRoute_u24lambda_u240.add(p0);
        }
        Set unavailable = SetsKt.build((Set)set);
        set = SequencesKt.mapNotNull((Sequence)SequencesKt.filterNot((Sequence)SequencesKt.distinct((Sequence)CollectionsKt.asSequence((Iterable)collection)), (Function1)((Function1)new Function1<String, Boolean>((Object)var1_1){
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            private Boolean invoke(String p0) {
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                return ((Set)((CallableReference)this).receiver).contains(var1_1);
            }
        })), arg_0 -> LinuxVideoAccelerationSupport.chooseNextHybridPlaybackRoute$lambda$1((List)var3_3, arg_0));
        return (LinuxGpuPlaybackRoute)SequencesKt.firstOrNull((Sequence)SequencesKt.sortedWith((Sequence)set, (Comparator)new Comparator(){

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var1_1;
                Comparable comparable;
                int n = ((LinuxGpuPlaybackRoute)(a = (LinuxGpuPlaybackRoute)a)).getVendor() == LinuxGpuVendor.NVIDIA ? 1 : 0;
                LinuxGpuPlaybackRoute route = (LinuxGpuPlaybackRoute)((Object)comparable);
                comparable = Integer.valueOf(n);
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var1_1.getVendor() == LinuxGpuVendor.NVIDIA ? 1 : 0));
            }
        }));
    }

    public static /* synthetic */ LinuxGpuPlaybackRoute chooseNextHybridPlaybackRoute$KawaiiAnimesKMP_composeApp$default$40fc4433(LinuxVideoAccelerationSupport object, Collection object2, String object3, Set collection, List sequence, int n) {
        sequence = LinuxVideoAccelerationSupport.getVaapiRenderNodes();
        Collection collection2 = object2;
        String string2 = object3;
        Set set = collection;
        collection = sequence;
        object3 = set;
        object2 = string2;
        object = collection2;
        Intrinsics.checkNotNullParameter((Object)collection2, (String)"vulkanDeviceNames");
        Intrinsics.checkNotNullParameter((Object)object3, (String)"attemptedDeviceNames");
        Intrinsics.checkNotNullParameter((Object)collection, (String)"renderNodes");
        sequence = SetsKt.createSetBuilder();
        Set set2 = sequence;
        sequence.addAll((Collection)object3);
        Object object4 = object2;
        if (object4 != null) {
            object2 = object4;
            set2.add(object2);
        }
        object2 = SetsKt.build(sequence);
        sequence = SequencesKt.mapNotNull((Sequence)SequencesKt.filterNot((Sequence)SequencesKt.distinct((Sequence)CollectionsKt.asSequence((Iterable)((Iterable)object))), (Function1)((Function1)new /* invalid duplicate definition of identical inner class */)), arg_0 -> LinuxVideoAccelerationSupport.chooseNextHybridPlaybackRoute$lambda$1((List)collection, arg_0));
        return (LinuxGpuPlaybackRoute)SequencesKt.firstOrNull((Sequence)SequencesKt.sortedWith((Sequence)sequence, (Comparator)new /* invalid duplicate definition of identical inner class */));
    }

    private static LinuxGpuVendor vendorFromVulkanDeviceName(String deviceName) {
        String string2;
        String string3 = deviceName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
        String normalized = string3;
        if (StringsKt.contains$default((CharSequence)string3, (CharSequence)"nvidia", (boolean)false, (int)2, null)) {
            return LinuxGpuVendor.NVIDIA;
        }
        if (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"intel", (boolean)false, (int)2, null)) {
            return LinuxGpuVendor.INTEL;
        }
        if (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"amd", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"radeon", (boolean)false, (int)2, null)) {
            return LinuxGpuVendor.AMD;
        }
        return null;
    }

    private static Set<String> readGpuVendors(File drmRoot) {
        Object[] objectArray;
        Object[] objectArray2 = objectArray = drmRoot.listFiles();
        if (objectArray == null) {
            objectArray2 = new File[]{};
        }
        return SequencesKt.toSet((Sequence)SequencesKt.mapNotNull((Sequence)SequencesKt.filter((Sequence)ArraysKt.asSequence((Object[])objectArray2), LinuxVideoAccelerationSupport::readGpuVendors$lambda$0), LinuxVideoAccelerationSupport::readGpuVendors$lambda$1));
    }

    private static boolean driverExists(List<? extends File> directories, String ... libraryNames) {
        Iterable $this$any$iv = directories;
        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
            Iterable iterable;
            iterable = iterable.iterator();
            while (iterable.hasNext()) {
                boolean bl;
                block3: {
                    Object e = iterable.next();
                    File directory = (File)e;
                    for (String string2 : libraryNames) {
                        String it = string2;
                        if (!new File(directory, it).exists()) continue;
                        bl = true;
                        break block3;
                    }
                    bl = false;
                }
                if (!bl) continue;
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private static boolean nvidiaDecodeBackendExists(List<? extends File> directories) {
        List list;
        void var2_2;
        List $this$distinctBy$iv = directories;
        HashSet<String> set$iv = new HashSet<String>();
        ArrayList<void> list$iv = new ArrayList<void>();
        $this$distinctBy$iv = $this$distinctBy$iv.iterator();
        while ($this$distinctBy$iv.hasNext()) {
            void var3_3;
            Object e$iv = $this$distinctBy$iv.next();
            File file = (File)e$iv;
            String key$iv = file.getAbsolutePath();
            if (!set$iv.add(key$iv)) continue;
            list$iv.add(var3_3);
        }
        List roots = (List)var2_2;
        return LinuxVideoAccelerationSupport.nvidiaDecodeBackendExists$exists(roots, "libcuda.so") && LinuxVideoAccelerationSupport.nvidiaDecodeBackendExists$exists(roots, "libnvcuvid.so") || LinuxVideoAccelerationSupport.nvidiaDecodeBackendExists$exists(list, "libvdpau_nvidia.so");
    }

    /*
     * WARNING - void declaration
     */
    private final List<File> defaultDriverDirectories() {
        void var3_3;
        Object p0;
        Collection $this$mapTo$iv$iv;
        Iterable $this$map$iv;
        Iterable $this$filterTo$iv$iv;
        String string2 = System.getenv("LIBVA_DRIVERS_PATH");
        if (string2 == null) {
            string2 = "";
        }
        char[] cArray = new char[1];
        Object object = cArray;
        cArray[0] = File.pathSeparatorChar;
        Iterable iterable = StringsKt.split$default((CharSequence)string2, (char[])object, (boolean)false, (int)0, (int)6, null);
        object = iterable;
        Iterable iterable2 = iterable;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            String string3 = (String)element$iv$iv;
            object = string3;
            if (!(!StringsKt.isBlank((CharSequence)string3))) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filterTo$iv$iv = $this$map$iv = (Iterable)((List)destination$iv$iv);
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            p0 = (String)item$iv$iv;
            $this$mapTo$iv$iv = destination$iv$iv;
            $this$mapTo$iv$iv.add(new File((String)p0));
        }
        p0 = (List)destination$iv$iv;
        Iterable $this$distinctBy$iv = CollectionsKt.plus((Collection)((Collection)p0), (Iterable)LinuxVideoAccelerationSupport.knownLibvaDriverDirectories());
        HashSet<String> set$iv = new HashSet<String>();
        ArrayList list$iv = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            Object item$iv$iv;
            Object e$iv = object.next();
            item$iv$iv = (File)e$iv;
            String key$iv = ((File)item$iv$iv).getAbsolutePath();
            if (!set$iv.add(key$iv)) continue;
            list$iv.add(e$iv);
        }
        return (List)var3_3;
    }

    private static List<File> knownLibvaDriverDirectories() {
        Object[] objectArray = new File[13];
        Object[] objectArray2 = objectArray;
        objectArray[0] = new File("/usr/lib64/dri-nonfree");
        objectArray2[1] = new File("/usr/lib64/dri-freeworld");
        objectArray2[2] = new File("/usr/lib/x86_64-linux-gnu/dri-nonfree");
        objectArray2[3] = new File("/usr/lib/x86_64-linux-gnu/dri-freeworld");
        objectArray2[4] = new File("/usr/lib/aarch64-linux-gnu/dri-nonfree");
        objectArray2[5] = new File("/usr/lib/aarch64-linux-gnu/dri-freeworld");
        objectArray2[6] = new File("/run/opengl-driver/lib/dri");
        objectArray2[7] = new File("/usr/local/lib64/dri");
        objectArray2[8] = new File("/usr/local/lib/dri");
        objectArray2[9] = new File("/usr/lib/x86_64-linux-gnu/dri");
        objectArray2[10] = new File("/usr/lib/aarch64-linux-gnu/dri");
        objectArray2[11] = new File("/usr/lib64/dri");
        objectArray2[12] = new File("/usr/lib/dri");
        return CollectionsKt.listOf((Object[])objectArray2);
    }

    private static List<File> defaultNvidiaLibraryDirectories() {
        Object[] objectArray = new File[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = new File("/usr/lib/x86_64-linux-gnu");
        objectArray2[1] = new File("/usr/lib64");
        return CollectionsKt.listOf((Object[])objectArray2);
    }

    /*
     * WARNING - void declaration
     */
    private static String installCommand(String osRelease, String debianPackage, String fedoraPackage, String archPackage) {
        String string2;
        String string3 = osRelease.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
        String normalized = string3;
        if (StringsKt.contains$default((CharSequence)string3, (CharSequence)"ubuntu", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)normalized, (CharSequence)"debian", (boolean)false, (int)2, null)) {
            void var1_1;
            return "sudo apt install " + (String)var1_1;
        }
        if (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"fedora", (boolean)false, (int)2, null)) {
            void var2_2;
            return "sudo dnf install " + (String)var2_2;
        }
        if (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"arch", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"manjaro", (boolean)false, (int)2, null)) {
            void var3_3;
            return "sudo pacman -S " + (String)var3_3;
        }
        return "Instala el paquete VA-API de Mesa/Intel desde el gestor de paquetes de tu distribuci\u00f3n.";
    }

    private static String nvidiaInstallCommand(String osRelease) {
        String string2;
        String string3 = osRelease.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
        String normalized = string3;
        if (StringsKt.contains$default((CharSequence)string3, (CharSequence)"ubuntu", (boolean)false, (int)2, null)) {
            return "sudo ubuntu-drivers install  # despu\u00e9s reinicia el equipo";
        }
        if (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"debian", (boolean)false, (int)2, null)) {
            return "Instala el controlador NVIDIA propietario y su biblioteca NVDEC desde tu gestor de paquetes.";
        }
        if (!StringsKt.contains$default((CharSequence)normalized, (CharSequence)"fedora", (boolean)false, (int)2, null) && (StringsKt.contains$default((CharSequence)normalized, (CharSequence)"arch", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"manjaro", (boolean)false, (int)2, null))) {
            return "sudo pacman -S nvidia-utils  # despu\u00e9s reinicia el equipo";
        }
        return "Instala el controlador NVIDIA propietario con soporte CUDA/NVDEC y reinicia el equipo.";
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean nvidiaDecodeBackendExists$exists(List<? extends File> roots, String namePrefix) {
        boolean bl;
        Iterable iterable;
        Iterable $this$any$iv = roots;
        if (((Collection)$this$any$iv).isEmpty()) return false;
        iterable = iterable.iterator();
        do {
            if (!iterable.hasNext()) return false;
            Object e = iterable.next();
            File file = (File)e;
            if (file.isDirectory()) {
                Sequence sequence = (Sequence)FilesKt.walkTopDown((File)file).maxDepth(2);
                for (Object e2 : sequence) {
                    File it = (File)e2;
                    if (Intrinsics.areEqual((Object)it.getName(), (Object)namePrefix)) return true;
                    String string2 = ((File)e2).getName();
                    Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getName(...)");
                    if (StringsKt.startsWith$default((String)string2, (String)(namePrefix + "."), (boolean)false, (int)2, null)) {
                        return true;
                    }
                    boolean bl2 = false;
                    if (!bl2) continue;
                    return true;
                }
            }
            bl = false;
        } while (!bl);
        return true;
    }

    private static final Set gpuVendors_delegate$lambda$0() {
        if (DesktopPlatform.INSTANCE.isLinux()) {
            return LinuxVideoAccelerationSupport.readGpuVendors(new File("/sys/class/drm"));
        }
        return SetsKt.emptySet();
    }

    private static final LinuxVideoDriverAssessment driverAssessment_delegate$lambda$0() {
        if (DesktopPlatform.INSTANCE.isLinux()) {
            return LinuxVideoAccelerationSupport.detectDriverAssessment$KawaiiAnimesKMP_composeApp$default$5e313ee4(INSTANCE, null, null, null, null, 15);
        }
        return new LinuxVideoDriverAssessment(null, null);
    }

    private static final LinuxGpuRenderer preferredGpuRenderer_delegate$lambda$0() {
        Set<String> set = LinuxVideoAccelerationSupport.getGpuVendors();
        Intrinsics.checkNotNullParameter(set, (String)"vendors");
        if (set.contains(NVIDIA_VENDOR) && (set.contains(AMD_VENDOR) || set.contains(INTEL_VENDOR))) {
            return new LinuxGpuRenderer("vulkan,opengl", "x11vk,x11egl,x11");
        }
        if (set.contains(NVIDIA_VENDOR)) {
            return new LinuxGpuRenderer("vulkan,opengl", "x11vk,x11");
        }
        if (set.size() > 1) {
            return new LinuxGpuRenderer("vulkan,opengl", "x11vk,x11egl,x11");
        }
        return new LinuxGpuRenderer("opengl", "x11egl,x11");
    }

    private static final String preferredHardwareDecoder_delegate$lambda$0() {
        Set<String> set = LinuxVideoAccelerationSupport.getGpuVendors();
        Intrinsics.checkNotNullParameter(set, (String)"vendors");
        if (set.contains(NVIDIA_VENDOR) && (set.contains(AMD_VENDOR) || set.contains(INTEL_VENDOR))) {
            return "vulkan,nvdec,vaapi,vdpau,vulkan-copy,nvdec-copy,vaapi-copy,vdpau-copy";
        }
        if (set.contains(NVIDIA_VENDOR)) {
            return "vulkan,nvdec,vdpau,vulkan-copy,nvdec-copy,vdpau-copy";
        }
        if (set.contains(AMD_VENDOR) || set.contains(INTEL_VENDOR)) {
            return "vaapi,vaapi-copy";
        }
        return "auto";
    }

    private static final List vaapiRenderNodes_delegate$lambda$0() {
        return LinuxVideoAccelerationSupport.detectVaapiRenderNodes$KawaiiAnimesKMP_composeApp(new File("/sys/class/drm"), new File("/dev/dri"));
    }

    private static final boolean detectVaapiRenderNodes$lambda$0(File it) {
        String string2 = it.getName();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getName(...)");
        CharSequence charSequence = string2;
        return new Regex("renderD\\d+").matches(charSequence);
    }

    private static final LinuxVaapiRenderNode detectVaapiRenderNodes$lambda$2(File $deviceRoot, File renderNode) {
        File file;
        File file2;
        Object object;
        try {
            String string2 = ((Object)StringsKt.trim((CharSequence)FilesKt.readText$default((File)new File(renderNode, "device/vendor"), null, (int)1, null))).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
            object = Result.constructor-impl((Object)string2);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        Object object2 = object;
        String string3 = (String)(Result.isFailure-impl((Object)object2) ? null : object2);
        object2 = string3;
        object2 = string3;
        LinuxGpuVendor linuxGpuVendor = Intrinsics.areEqual((Object)string3, (Object)AMD_VENDOR) ? LinuxGpuVendor.AMD : (Intrinsics.areEqual((Object)object2, (Object)INTEL_VENDOR) ? LinuxGpuVendor.INTEL : null);
        if (linuxGpuVendor == null) {
            return null;
        }
        LinuxGpuVendor knownVendor = linuxGpuVendor;
        String string4 = file2.getName();
        Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"getName(...)");
        file2 = file = FilesKt.resolve((File)file, (String)string4);
        File file3 = file.exists() ? file : null;
        if (file3 == null) {
            return null;
        }
        File device = file3;
        String string5 = ((File)object).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"getAbsolutePath(...)");
        return new LinuxVaapiRenderNode((LinuxGpuVendor)((Object)object2), string5);
    }

    /*
     * WARNING - void declaration
     */
    private static final LinuxGpuPlaybackRoute chooseNextHybridPlaybackRoute$lambda$1(List $renderNodes, String deviceName) {
        Object object;
        void var3_3;
        void var1_1;
        Object vaapiDevice;
        Object object2;
        Object element$iv;
        LinuxGpuVendor vendor;
        String string2;
        block3: {
            Intrinsics.checkNotNullParameter((Object)deviceName, (String)"deviceName");
            string2 = deviceName;
            String string3 = string2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
            string2 = string3;
            LinuxGpuVendor linuxGpuVendor = StringsKt.contains$default((CharSequence)string3, (CharSequence)"nvidia", (boolean)false, (int)2, null) ? LinuxGpuVendor.NVIDIA : (StringsKt.contains$default((CharSequence)string2, (CharSequence)"intel", (boolean)false, (int)2, null) ? LinuxGpuVendor.INTEL : (StringsKt.contains$default((CharSequence)string2, (CharSequence)"amd", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"radeon", (boolean)false, (int)2, null) ? LinuxGpuVendor.AMD : null));
            if (linuxGpuVendor == null) {
                return null;
            }
            vendor = linuxGpuVendor;
            $renderNodes = (Iterable)$renderNodes;
            $renderNodes = $renderNodes.iterator();
            while ($renderNodes.hasNext()) {
                element$iv = $renderNodes.next();
                LinuxVaapiRenderNode linuxVaapiRenderNode = (LinuxVaapiRenderNode)element$iv;
                if (!(linuxVaapiRenderNode.getVendor() == vendor)) continue;
                object2 = element$iv;
                break block3;
            }
            object2 = null;
        }
        element$iv = (LinuxVaapiRenderNode)object2;
        Object object3 = vaapiDevice = element$iv != null ? ((LinuxVaapiRenderNode)element$iv).getDevicePath() : null;
        if (vendor != LinuxGpuVendor.NVIDIA && vaapiDevice == null) {
            return null;
        }
        LinuxGpuRenderer renderer = new LinuxGpuRenderer("vulkan,opengl", vendor == LinuxGpuVendor.NVIDIA ? "x11vk,x11" : "x11vk,x11egl,x11");
        return new LinuxGpuPlaybackRoute((String)var1_1, vendor, (LinuxGpuRenderer)var3_3, string2 == LinuxGpuVendor.NVIDIA ? "vulkan,nvdec,vdpau,vulkan-copy,nvdec-copy,vdpau-copy" : "vulkan,vaapi,vulkan-copy,vaapi-copy", (String)object);
    }

    private static final boolean readGpuVendors$lambda$0(File it) {
        String string2 = it.getName();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getName(...)");
        if (StringsKt.startsWith$default((String)string2, (String)"card", (boolean)false, (int)2, null)) {
            File file;
            String string3 = file.getName();
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"getName(...)");
            if (!StringsKt.contains$default((CharSequence)string3, (char)'-', (boolean)false, (int)2, null)) {
                return true;
            }
        }
        return false;
    }

    private static final String readGpuVendors$lambda$1(File card) {
        Object object;
        try {
            String string2 = ((Object)StringsKt.trim((CharSequence)FilesKt.readText$default((File)new File((File)object, "device/vendor"), null, (int)1, null))).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
            object = Result.constructor-impl((Object)string2);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        return (String)(Result.isFailure-impl((Object)object) ? null : object);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bb\u0018\u0000 \b2\u00020\u0001:\u0001\bJ \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H&\u00a8\u0006\t\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$LibC;", "Lcom/sun/jna/Library;", "setenv", "", "name", "", "value", "overwrite", "Companion", "KawaiiAnimesKMP:composeApp"})
    private static interface LibC
    extends Library {
        public static final Companion Companion = Companion.$$INSTANCE;

        public int setenv(String var1, String var2, int var3);

        @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$LibC$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$LibC;", "getINSTANCE", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$LibC;", "KawaiiAnimesKMP:composeApp"})
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE;
            private static final LibC INSTANCE;

            private Companion() {
            }

            public static LibC getINSTANCE() {
                return INSTANCE;
            }

            static {
                $$INSTANCE = new Companion();
                Library library = Native.load((String)Platform.C_LIBRARY_NAME, LibC.class);
                Intrinsics.checkNotNullExpressionValue((Object)library, (String)"load(...)");
                INSTANCE = (LibC)library;
            }
        }
    }
}

