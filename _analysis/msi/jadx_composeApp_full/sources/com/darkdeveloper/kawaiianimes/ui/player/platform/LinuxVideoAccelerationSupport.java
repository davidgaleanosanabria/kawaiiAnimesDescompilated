package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Platform;
import java.io.File;
import java.nio.charset.Charset;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LinuxVideoAccelerationSupport.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010.\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010/\u001a\u0002002\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000'2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u0002000'2\b\b\u0002\u00103\u001a\u00020\u0005H\u0000¢\u0006\u0002\b4JA\u00105\u001a\u00020\u00132\b\b\u0002\u0010/\u001a\u0002002\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000'2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u0002000'2\b\b\u0002\u00103\u001a\u00020\u0005H\u0000¢\u0006\u0002\b6J\u0015\u00107\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u0005H\u0000¢\u0006\u0002\b9J\u0015\u0010:\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u0005H\u0000¢\u0006\u0002\b;J\u001d\u0010<\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u0005H\u0000¢\u0006\u0002\b>J\u001b\u0010?\u001a\u00020\u00052\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0000¢\u0006\u0002\bAJ\u001b\u0010B\u001a\u00020\u001e2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0000¢\u0006\u0002\bCJ\u0019\u0010D\u001a\u0004\u0018\u00010\u00052\b\u0010E\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\bFJ\u000f\u0010G\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\bHJ\u000f\u0010I\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\bJJ'\u0010K\u001a\u0004\u0018\u00010\u00052\b\u0010L\u001a\u0004\u0018\u00010\u00052\f\u00101\u001a\b\u0012\u0004\u0012\u0002000'H\u0000¢\u0006\u0002\bMJ\u001f\u0010N\u001a\u0004\u0018\u00010\u00052\u0006\u0010/\u001a\u0002002\u0006\u0010O\u001a\u000200H\u0000¢\u0006\u0002\bPJ#\u0010Q\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010/\u001a\u0002002\u0006\u0010O\u001a\u000200H\u0000¢\u0006\u0002\bRJ\u0017\u0010S\u001a\u0004\u0018\u00010\u00052\u0006\u0010T\u001a\u00020\u0005H\u0000¢\u0006\u0002\bUJ\u0017\u0010V\u001a\u0004\u0018\u00010\u00052\u0006\u0010T\u001a\u00020\u0005H\u0000¢\u0006\u0002\bWJE\u0010X\u001a\u0004\u0018\u00010Y2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050[2\b\u0010\\\u001a\u0004\u0018\u00010\u00052\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u000e\b\u0002\u0010^\u001a\b\u0012\u0004\u0012\u00020(0'H\u0000¢\u0006\u0002\b_J\u0012\u0010`\u001a\u0004\u0018\u00010a2\u0006\u0010b\u001a\u00020\u0005H\u0002J\u0016\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010/\u001a\u000200H\u0002J/\u0010d\u001a\u00020\u000f2\f\u0010e\u001a\b\u0012\u0004\u0012\u0002000'2\u0012\u0010f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050g\"\u00020\u0005H\u0002¢\u0006\u0002\u0010hJ\u0016\u0010i\u001a\u00020\u000f2\f\u0010e\u001a\b\u0012\u0004\u0012\u0002000'H\u0002J\u000e\u0010j\u001a\b\u0012\u0004\u0012\u0002000'H\u0002J\u000e\u0010k\u001a\b\u0012\u0004\u0012\u0002000'H\u0002J\u000e\u0010l\u001a\b\u0012\u0004\u0012\u0002000'H\u0002J(\u0010m\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u00052\u0006\u0010n\u001a\u00020\u00052\u0006\u0010o\u001a\u00020\u00052\u0006\u0010p\u001a\u00020\u0005H\u0002J\u0010\u0010q\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u001b\u0010\u001d\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b\u001f\u0010 R\u001b\u0010\"\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b#\u0010$R!\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\r\u001a\u0004\b)\u0010*R\u0013\u0010,\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010$Ê\u0001\f\bt\u0012\b\bu\u0012\u0004\b\u0003\u0010\u0002¨\u0006s"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport;", "", "<init>", "()V", "AMD_VENDOR", "", "INTEL_VENDOR", "NVIDIA_VENDOR", "gpuVendors", "", "getGpuVendors", "()Ljava/util/Set;", "gpuVendors$delegate", "Lkotlin/Lazy;", "hasMultipleGpuVendors", "", "getHasMultipleGpuVendors", "()Z", "driverAssessment", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverAssessment;", "getDriverAssessment", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverAssessment;", "driverAssessment$delegate", "missingDriverIssue", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverIssue;", "getMissingDriverIssue", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoDriverIssue;", "recommendedDriverIssue", "getRecommendedDriverIssue", "preferredGpuRenderer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuRenderer;", "getPreferredGpuRenderer", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuRenderer;", "preferredGpuRenderer$delegate", "preferredHardwareDecoder", "getPreferredHardwareDecoder", "()Ljava/lang/String;", "preferredHardwareDecoder$delegate", "vaapiRenderNodes", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVaapiRenderNode;", "getVaapiRenderNodes", "()Ljava/util/List;", "vaapiRenderNodes$delegate", "preferredVaapiDevice", "getPreferredVaapiDevice", "detectMissingDriver", "drmRoot", "Ljava/io/File;", "driverDirectories", "nvidiaLibraryDirectories", "osRelease", "detectMissingDriver$KawaiiAnimesKMP_composeApp", "detectDriverAssessment", "detectDriverAssessment$KawaiiAnimesKMP_composeApp", "isDirectHardwareDecoder", "hwdec", "isDirectHardwareDecoder$KawaiiAnimesKMP_composeApp", "isHardwareDecoder", "isHardwareDecoder$KawaiiAnimesKMP_composeApp", "fallbackWarning", "requestedBackend", "fallbackWarning$KawaiiAnimesKMP_composeApp", "choosePreferredHardwareDecoder", "vendors", "choosePreferredHardwareDecoder$KawaiiAnimesKMP_composeApp", "choosePreferredGpuRenderer", "choosePreferredGpuRenderer$KawaiiAnimesKMP_composeApp", "configureVulkanDiagnosticsEnvironment", "environment", "configureVulkanDiagnosticsEnvironment$KawaiiAnimesKMP_composeApp", "configureLibvaDriverEnvironment", "configureLibvaDriverEnvironment$KawaiiAnimesKMP_composeApp", "configureLibvaDriversPathEnvironment", "configureLibvaDriversPathEnvironment$KawaiiAnimesKMP_composeApp", "chooseLibvaDriversPath", "environmentPath", "chooseLibvaDriversPath$KawaiiAnimesKMP_composeApp", "detectPreferredVaapiDevice", "deviceRoot", "detectPreferredVaapiDevice$KawaiiAnimesKMP_composeApp", "detectVaapiRenderNodes", "detectVaapiRenderNodes$KawaiiAnimesKMP_composeApp", "parseVulkanDeviceName", "message", "parseVulkanDeviceName$KawaiiAnimesKMP_composeApp", "parseSelectedVulkanDeviceName", "parseSelectedVulkanDeviceName$KawaiiAnimesKMP_composeApp", "chooseNextHybridPlaybackRoute", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuPlaybackRoute;", "vulkanDeviceNames", "", "selectedDeviceName", "attemptedDeviceNames", "renderNodes", "chooseNextHybridPlaybackRoute$KawaiiAnimesKMP_composeApp", "vendorFromVulkanDeviceName", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuVendor;", "deviceName", "readGpuVendors", "driverExists", "directories", "libraryNames", "", "(Ljava/util/List;[Ljava/lang/String;)Z", "nvidiaDecodeBackendExists", "defaultDriverDirectories", "knownLibvaDriverDirectories", "defaultNvidiaLibraryDirectories", "installCommand", "debianPackage", "fedoraPackage", "archPackage", "nvidiaInstallCommand", "LibC", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nLinuxVideoAccelerationSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinuxVideoAccelerationSupport.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,518:1\n1#2:519\n832#3:520\n862#3,2:521\n1745#3:523\n1820#3,3:524\n1227#3:527\n2091#3,3:528\n2091#3,2:535\n2093#3:539\n1855#3,8:540\n777#3:548\n873#3,2:549\n1745#3:551\n1820#3,3:552\n1855#3,8:555\n2091#3,2:563\n2093#3:567\n296#3,2:568\n18#4:531\n18#4:534\n783#5:532\n783#5:533\n1578#5,2:565\n15309#6,2:537\n*S KotlinDebug\n*F\n+ 1 LinuxVideoAccelerationSupport.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport\n*L\n181#1:520\n181#1:521,2\n182#1:523\n182#1:524,3\n183#1:527\n184#1:528,3\n437#1:535,2\n437#1:539\n440#1:540,8\n455#1:548\n455#1:549,2\n456#1:551\n456#1:552,3\n458#1:555,8\n441#1:563,2\n441#1:567\n378#1:568,2\n324#1:531\n428#1:534\n327#1:532\n405#1:533\n445#1:565,2\n437#1:537,2\n*E\n"})
public final class LinuxVideoAccelerationSupport {
    private static final String AMD_VENDOR = "0x1002";
    private static final String INTEL_VENDOR = "0x8086";
    private static final String NVIDIA_VENDOR = "0x10de";

    @JvmField
    private static int $stable;
    public static final LinuxVideoAccelerationSupport INSTANCE = new LinuxVideoAccelerationSupport();

    /* JADX INFO: renamed from: gpuVendors$delegate, reason: from kotlin metadata */
    private static final Lazy gpuVendors = LazyKt.lazy(LinuxVideoAccelerationSupport::gpuVendors_delegate$lambda$0);

    /* JADX INFO: renamed from: driverAssessment$delegate, reason: from kotlin metadata */
    private static final Lazy driverAssessment = LazyKt.lazy(LinuxVideoAccelerationSupport::driverAssessment_delegate$lambda$0);

    /* JADX INFO: renamed from: preferredGpuRenderer$delegate, reason: from kotlin metadata */
    private static final Lazy preferredGpuRenderer = LazyKt.lazy(LinuxVideoAccelerationSupport::preferredGpuRenderer_delegate$lambda$0);

    /* JADX INFO: renamed from: preferredHardwareDecoder$delegate, reason: from kotlin metadata */
    private static final Lazy preferredHardwareDecoder = LazyKt.lazy(LinuxVideoAccelerationSupport::preferredHardwareDecoder_delegate$lambda$0);

    /* JADX INFO: renamed from: vaapiRenderNodes$delegate, reason: from kotlin metadata */
    private static final Lazy vaapiRenderNodes = LazyKt.lazy(LinuxVideoAccelerationSupport::vaapiRenderNodes_delegate$lambda$0);

    private LinuxVideoAccelerationSupport() {
    }

    private static Set<String> getGpuVendors() {
        return (Set) gpuVendors.getValue();
    }

    private static final Set gpuVendors_delegate$lambda$0() {
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        return DesktopPlatform.isLinux() ? readGpuVendors(new File("/sys/class/drm")) : SetsKt.emptySet();
    }

    public final boolean getHasMultipleGpuVendors() {
        return getGpuVendors().size() > 1;
    }

    private static LinuxVideoDriverAssessment getDriverAssessment() {
        return (LinuxVideoDriverAssessment) driverAssessment.getValue();
    }

    private static final LinuxVideoDriverAssessment driverAssessment_delegate$lambda$0() {
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        if (DesktopPlatform.isLinux()) {
            return detectDriverAssessment$KawaiiAnimesKMP_composeApp$default$5e313ee4(INSTANCE, null, null, null, null, 15);
        }
        return new LinuxVideoDriverAssessment(null, null);
    }

    public final LinuxVideoDriverIssue getMissingDriverIssue() {
        return getDriverAssessment().getBlockingIssue();
    }

    public final LinuxVideoDriverIssue getRecommendedDriverIssue() {
        return getDriverAssessment().getRecommendedIssue();
    }

    public static LinuxGpuRenderer getPreferredGpuRenderer() {
        return (LinuxGpuRenderer) preferredGpuRenderer.getValue();
    }

    public static String getPreferredHardwareDecoder() {
        return (String) preferredHardwareDecoder.getValue();
    }

    private static List<LinuxVaapiRenderNode> getVaapiRenderNodes() {
        return (List) vaapiRenderNodes.getValue();
    }

    private static final List vaapiRenderNodes_delegate$lambda$0() {
        return detectVaapiRenderNodes$KawaiiAnimesKMP_composeApp(new File("/sys/class/drm"), new File("/dev/dri"));
    }

    public final String getPreferredVaapiDevice() {
        LinuxVaapiRenderNode linuxVaapiRenderNode = (LinuxVaapiRenderNode) CollectionsKt.firstOrNull(getVaapiRenderNodes());
        if (linuxVaapiRenderNode != null) {
            return linuxVaapiRenderNode.getDevicePath();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ LinuxVideoDriverIssue detectMissingDriver$KawaiiAnimesKMP_composeApp$default$949013f(LinuxVideoAccelerationSupport linuxVideoAccelerationSupport, File file, List list, List list2, String str, int i) {
        Object obj;
        if ((i & 1) != 0) {
            file = new File("/sys/class/drm");
        }
        if ((i & 2) != 0) {
            list = linuxVideoAccelerationSupport.defaultDriverDirectories();
        }
        if ((i & 4) != 0) {
            list2 = defaultNvidiaLibraryDirectories();
        }
        if ((i & 8) != 0) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(FilesKt.readText$default(new File("/etc/os-release"), (Charset) null, 1, (Object) null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Object obj2 = obj;
            str = (String) (Result.isFailure-impl(obj2) ? "" : obj2);
        }
        File file2 = file;
        List list3 = list;
        List list4 = list2;
        String str2 = str;
        Intrinsics.checkNotNullParameter(file2, "drmRoot");
        Intrinsics.checkNotNullParameter(list3, "driverDirectories");
        Intrinsics.checkNotNullParameter(list4, "nvidiaLibraryDirectories");
        Intrinsics.checkNotNullParameter(str2, "osRelease");
        return linuxVideoAccelerationSupport.detectDriverAssessment$KawaiiAnimesKMP_composeApp(file2, list3, list4, str2).getBlockingIssue();
    }

    private LinuxVideoDriverIssue detectMissingDriver$KawaiiAnimesKMP_composeApp(File drmRoot, List<? extends File> driverDirectories, List<? extends File> nvidiaLibraryDirectories, String osRelease) {
        Intrinsics.checkNotNullParameter(drmRoot, "drmRoot");
        Intrinsics.checkNotNullParameter(driverDirectories, "driverDirectories");
        Intrinsics.checkNotNullParameter(nvidiaLibraryDirectories, "nvidiaLibraryDirectories");
        Intrinsics.checkNotNullParameter(osRelease, "osRelease");
        return detectDriverAssessment$KawaiiAnimesKMP_composeApp(drmRoot, driverDirectories, nvidiaLibraryDirectories, osRelease).getBlockingIssue();
    }

    private static /* synthetic */ LinuxVideoDriverAssessment detectDriverAssessment$KawaiiAnimesKMP_composeApp$default$5e313ee4(LinuxVideoAccelerationSupport linuxVideoAccelerationSupport, File file, List list, List list2, String str, int i) {
        Object obj;
        File file2 = new File("/sys/class/drm");
        List<File> listDefaultDriverDirectories = linuxVideoAccelerationSupport.defaultDriverDirectories();
        List<File> listDefaultNvidiaLibraryDirectories = defaultNvidiaLibraryDirectories();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(FilesKt.readText$default(new File("/etc/os-release"), (Charset) null, 1, (Object) null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        return linuxVideoAccelerationSupport.detectDriverAssessment$KawaiiAnimesKMP_composeApp(file2, listDefaultDriverDirectories, listDefaultNvidiaLibraryDirectories, (String) (Result.isFailure-impl(obj2) ? "" : obj2));
    }

    private LinuxVideoDriverAssessment detectDriverAssessment$KawaiiAnimesKMP_composeApp(File drmRoot, List<? extends File> driverDirectories, List<? extends File> nvidiaLibraryDirectories, String osRelease) {
        boolean z;
        Intrinsics.checkNotNullParameter(drmRoot, "drmRoot");
        Intrinsics.checkNotNullParameter(driverDirectories, "driverDirectories");
        Intrinsics.checkNotNullParameter(nvidiaLibraryDirectories, "nvidiaLibraryDirectories");
        Intrinsics.checkNotNullParameter(osRelease, "osRelease");
        Set<String> gpuVendors2 = readGpuVendors(drmRoot);
        List $this$detectDriverAssessment_u24lambda_u241 = CollectionsKt.createListBuilder();
        if (gpuVendors2.contains(AMD_VENDOR)) {
            $this$detectDriverAssessment_u24lambda_u241.add(TuplesKt.to(Boolean.valueOf(driverExists(driverDirectories, "radeonsi_drv_video.so")), new LinuxVideoDriverIssue("AMD", "radeonsi_drv_video.so (VA-API)", installCommand(osRelease, "mesa-va-drivers", "mesa-va-drivers-freeworld", "mesa"))));
        }
        if (gpuVendors2.contains(INTEL_VENDOR)) {
            $this$detectDriverAssessment_u24lambda_u241.add(TuplesKt.to(Boolean.valueOf(driverExists(driverDirectories, "iHD_drv_video.so", "i965_drv_video.so")), new LinuxVideoDriverIssue("Intel", "iHD_drv_video.so o i965_drv_video.so (VA-API)", installCommand(osRelease, "intel-media-va-driver", "intel-media-driver", "intel-media-driver"))));
        }
        if (gpuVendors2.contains(NVIDIA_VENDOR)) {
            $this$detectDriverAssessment_u24lambda_u241.add(TuplesKt.to(Boolean.valueOf(nvidiaDecodeBackendExists(CollectionsKt.plus(driverDirectories, nvidiaLibraryDirectories))), new LinuxVideoDriverIssue("NVIDIA", "NVDEC (libcuda/libnvcuvid) o VDPAU (libvdpau_nvidia)", nvidiaInstallCommand(osRelease))));
        }
        Iterable detectedDrivers = CollectionsKt.build($this$detectDriverAssessment_u24lambda_u241);
        Iterable $this$filterNotTo$iv$iv = detectedDrivers;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
            if (!((Boolean) ((Pair) element$iv$iv).component1()).booleanValue()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv2.add((LinuxVideoDriverIssue) ((Pair) item$iv$iv).component2());
        }
        List missingIssues = CollectionsKt.sortedWith((List) destination$iv$iv2, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxVideoAccelerationSupport$detectDriverAssessment$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                LinuxVideoDriverIssue issue = (LinuxVideoDriverIssue) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(Intrinsics.areEqual(((LinuxVideoDriverIssue) t).getGpuName(), "NVIDIA") ? 0 : 1), Integer.valueOf(Intrinsics.areEqual(issue.getGpuName(), "NVIDIA") ? 0 : 1));
            }
        });
        Iterable $this$any$iv = detectedDrivers;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((Boolean) ((Pair) it.next()).component1()).booleanValue()) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (z) {
            return new LinuxVideoDriverAssessment(null, (LinuxVideoDriverIssue) CollectionsKt.firstOrNull(missingIssues));
        }
        return new LinuxVideoDriverAssessment((LinuxVideoDriverIssue) CollectionsKt.firstOrNull(missingIssues), null);
    }

    public final boolean isDirectHardwareDecoder$KawaiiAnimesKMP_composeApp(String hwdec) {
        Intrinsics.checkNotNullParameter(hwdec, "hwdec");
        String normalized = StringsKt.trim(hwdec).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalized, "toLowerCase(...)");
        return isHardwareDecoder$KawaiiAnimesKMP_composeApp(normalized) && !StringsKt.endsWith$default(normalized, "-copy", false, 2, (Object) null);
    }

    private static boolean isHardwareDecoder$KawaiiAnimesKMP_composeApp(String hwdec) {
        Intrinsics.checkNotNullParameter(hwdec, "hwdec");
        String normalized = StringsKt.trim(hwdec).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalized, "toLowerCase(...)");
        return (!(normalized.length() > 0) || Intrinsics.areEqual(normalized, "no") || Intrinsics.areEqual(normalized, "unknown")) ? false : true;
    }

    public final String fallbackWarning$KawaiiAnimesKMP_composeApp(String hwdec, String requestedBackend) {
        Intrinsics.checkNotNullParameter(hwdec, "hwdec");
        Intrinsics.checkNotNullParameter(requestedBackend, "requestedBackend");
        if (isHardwareDecoder$KawaiiAnimesKMP_composeApp(hwdec)) {
            return "Decodificación por hardware activa con hwdec=" + hwdec + ", pero esta ruta copia los fotogramas y no es zero-copy. Se solicitó " + requestedBackend + ".";
        }
        return "La decodificación directa por GPU falló: mpv solicitó " + requestedBackend + " y terminó usando hwdec=" + hwdec + ". La reproducción continúa por CPU como último recurso.";
    }

    private static String choosePreferredHardwareDecoder$KawaiiAnimesKMP_composeApp(Set<String> vendors) {
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        if (vendors.contains(NVIDIA_VENDOR) && (vendors.contains(AMD_VENDOR) || vendors.contains(INTEL_VENDOR))) {
            return "vulkan,nvdec,vaapi,vdpau,vulkan-copy,nvdec-copy,vaapi-copy,vdpau-copy";
        }
        if (vendors.contains(NVIDIA_VENDOR)) {
            return "vulkan,nvdec,vdpau,vulkan-copy,nvdec-copy,vdpau-copy";
        }
        return (vendors.contains(AMD_VENDOR) || vendors.contains(INTEL_VENDOR)) ? "vaapi,vaapi-copy" : "auto";
    }

    private static LinuxGpuRenderer choosePreferredGpuRenderer$KawaiiAnimesKMP_composeApp(Set<String> vendors) {
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        if (vendors.contains(NVIDIA_VENDOR) && (vendors.contains(AMD_VENDOR) || vendors.contains(INTEL_VENDOR))) {
            return new LinuxGpuRenderer("vulkan,opengl", "x11vk,x11egl,x11");
        }
        if (vendors.contains(NVIDIA_VENDOR)) {
            return new LinuxGpuRenderer("vulkan,opengl", "x11vk,x11");
        }
        if (vendors.size() > 1) {
            return new LinuxGpuRenderer("vulkan,opengl", "x11vk,x11egl,x11");
        }
        return new LinuxGpuRenderer("opengl", "x11egl,x11");
    }

    public static String configureVulkanDiagnosticsEnvironment$KawaiiAnimesKMP_composeApp(String environment) {
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        if (!DesktopPlatform.isLinux() || !Intrinsics.areEqual(environment, "testing")) {
            return null;
        }
        String str = System.getenv("VK_LOADER_DEBUG");
        if (str != null) {
            String str2 = !StringsKt.isBlank(str) ? str : null;
            String str3 = str2;
            if (str2 != null) {
                return str3;
            }
        }
        LibC.Companion companion = LibC.INSTANCE;
        if (LibC.Companion.getINSTANCE().setenv("VK_LOADER_DEBUG", "error,warn,driver", 0) == 0) {
            return "error,warn,driver";
        }
        throw new IllegalStateException("No se pudo configurar VK_LOADER_DEBUG".toString());
    }

    public static String configureLibvaDriverEnvironment$KawaiiAnimesKMP_composeApp() {
        String str;
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        if (!DesktopPlatform.isLinux() || (str = System.getenv("LIBVA_DRIVER_NAME")) == null) {
            return null;
        }
        if (!StringsKt.isBlank(str)) {
            return str;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0079  */
    /* JADX WARN: Code duplicated, block: B:21:0x007d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    public final String configureLibvaDriversPathEnvironment$KawaiiAnimesKMP_composeApp() {
        List list;
        boolean z;
        List list2;
        List list3;
        String strJoinToString$default;
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        if (!DesktopPlatform.isLinux()) {
            return null;
        }
        String existingPath = System.getenv("LIBVA_DRIVERS_PATH");
        List<File> listKnownLibvaDriverDirectories = knownLibvaDriverDirectories();
        Intrinsics.checkNotNullParameter(listKnownLibvaDriverDirectories, "driverDirectories");
        if (existingPath == null) {
            list = SequencesKt.toList(SequencesKt.distinct(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(listKnownLibvaDriverDirectories), LinuxVideoAccelerationSupport$chooseLibvaDriversPath$3.INSTANCE), LinuxVideoAccelerationSupport$chooseLibvaDriversPath$4.INSTANCE)));
            if (list.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                list2 = list;
            } else {
                list2 = null;
            }
            list3 = list2;
            if (list2 != null) {
                List list4 = list3;
                String str = File.pathSeparator;
                Intrinsics.checkNotNullExpressionValue(str, "pathSeparator");
                strJoinToString$default = CollectionsKt.joinToString$default(list4, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            } else {
                strJoinToString$default = null;
            }
        } else {
            String str2 = !StringsKt.isBlank(existingPath) ? existingPath : null;
            String str3 = str2;
            if (str2 != null) {
                strJoinToString$default = str3;
            } else {
                list = SequencesKt.toList(SequencesKt.distinct(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(listKnownLibvaDriverDirectories), LinuxVideoAccelerationSupport$chooseLibvaDriversPath$3.INSTANCE), LinuxVideoAccelerationSupport$chooseLibvaDriversPath$4.INSTANCE)));
                if (list.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    list2 = list;
                } else {
                    list2 = null;
                }
                list3 = list2;
                if (list2 != null) {
                    List list5 = list3;
                    String str4 = File.pathSeparator;
                    Intrinsics.checkNotNullExpressionValue(str4, "pathSeparator");
                    strJoinToString$default = CollectionsKt.joinToString$default(list5, str4, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                } else {
                    strJoinToString$default = null;
                }
            }
        }
        if (strJoinToString$default == null) {
            return null;
        }
        String selectedPath = strJoinToString$default;
        String str5 = existingPath;
        if (str5 == null || StringsKt.isBlank(str5)) {
            LibC.Companion companion = LibC.INSTANCE;
            if (!(LibC.Companion.getINSTANCE().setenv("LIBVA_DRIVERS_PATH", selectedPath, 0) == 0)) {
                throw new IllegalStateException("No se pudo configurar LIBVA_DRIVERS_PATH".toString());
            }
        }
        return selectedPath;
    }

    private static String chooseLibvaDriversPath$KawaiiAnimesKMP_composeApp(String environmentPath, List<? extends File> driverDirectories) {
        Intrinsics.checkNotNullParameter(driverDirectories, "driverDirectories");
        if (environmentPath != null) {
            String str = !StringsKt.isBlank(environmentPath) ? environmentPath : null;
            String str2 = str;
            if (str != null) {
                return str2;
            }
        }
        List list = SequencesKt.toList(SequencesKt.distinct(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(driverDirectories), LinuxVideoAccelerationSupport$chooseLibvaDriversPath$3.INSTANCE), LinuxVideoAccelerationSupport$chooseLibvaDriversPath$4.INSTANCE)));
        List list2 = !list.isEmpty() ? list : null;
        List list3 = list2;
        if (list2 == null) {
            return null;
        }
        List list4 = list3;
        String str3 = File.pathSeparator;
        Intrinsics.checkNotNullExpressionValue(str3, "pathSeparator");
        return CollectionsKt.joinToString$default(list4, str3, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private String detectPreferredVaapiDevice$KawaiiAnimesKMP_composeApp(File drmRoot, File deviceRoot) {
        Intrinsics.checkNotNullParameter(drmRoot, "drmRoot");
        Intrinsics.checkNotNullParameter(deviceRoot, "deviceRoot");
        LinuxVaapiRenderNode linuxVaapiRenderNode = (LinuxVaapiRenderNode) CollectionsKt.firstOrNull(detectVaapiRenderNodes$KawaiiAnimesKMP_composeApp(drmRoot, deviceRoot));
        if (linuxVaapiRenderNode != null) {
            return linuxVaapiRenderNode.getDevicePath();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<LinuxVaapiRenderNode> detectVaapiRenderNodes$KawaiiAnimesKMP_composeApp(File drmRoot, File deviceRoot) {
        Intrinsics.checkNotNullParameter(drmRoot, "drmRoot");
        Intrinsics.checkNotNullParameter(deviceRoot, "deviceRoot");
        File[] fileArrListFiles = drmRoot.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        return SequencesKt.toList(SequencesKt.mapNotNull(SequencesKt.sortedWith(SequencesKt.filter(ArraysKt.asSequence(fileArrListFiles), LinuxVideoAccelerationSupport::detectVaapiRenderNodes$lambda$0), new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxVideoAccelerationSupport$detectVaapiRenderNodes$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it = (File) t2;
                return ComparisonsKt.compareValues(((File) t).getName(), it.getName());
            }
        }), (v1) -> {
            return detectVaapiRenderNodes$lambda$2(r1, v1);
        }));
    }

    private static final boolean detectVaapiRenderNodes$lambda$0(File it) {
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return new Regex("renderD\\d+").matches(name);
    }

    private static final LinuxVaapiRenderNode detectVaapiRenderNodes$lambda$2(File $deviceRoot, File renderNode) {
        Object obj;
        LinuxGpuVendor linuxGpuVendor;
        try {
            Result.Companion companion = Result.Companion;
            String lowerCase = StringsKt.trim(FilesKt.readText$default(new File(renderNode, "device/vendor"), (Charset) null, 1, (Object) null)).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            obj = Result.constructor-impl(lowerCase);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        String str = (String) (Result.isFailure-impl(obj2) ? null : obj2);
        if (Intrinsics.areEqual(str, AMD_VENDOR)) {
            linuxGpuVendor = LinuxGpuVendor.AMD;
        } else {
            linuxGpuVendor = Intrinsics.areEqual(str, INTEL_VENDOR) ? LinuxGpuVendor.INTEL : null;
        }
        if (linuxGpuVendor != null) {
            LinuxGpuVendor knownVendor = linuxGpuVendor;
            String name = renderNode.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            File fileResolve = FilesKt.resolve($deviceRoot, name);
            File file = fileResolve.exists() ? fileResolve : null;
            if (file != null) {
                File device = file;
                String absolutePath = device.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                return new LinuxVaapiRenderNode(knownVendor, absolutePath);
            }
            return null;
        }
        return null;
    }

    public static String parseVulkanDeviceName$KawaiiAnimesKMP_composeApp(String message) {
        String str;
        String string;
        Intrinsics.checkNotNullParameter(message, "message");
        MatchResult matchResultMatchEntire = new Regex("^GPU \\d+: (.+) v\\d+(?:\\.\\d+)+ \\([^)]+\\)$").matchEntire(StringsKt.trim(message).toString());
        if (matchResultMatchEntire == null) {
            return null;
        }
        List groupValues = matchResultMatchEntire.getGroupValues();
        if (groupValues == null || (str = (String) groupValues.get(1)) == null || (string = StringsKt.trim(str).toString()) == null) {
            return null;
        }
        if (string.length() > 0) {
            return string;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0051  */
    public static String parseSelectedVulkanDeviceName$KawaiiAnimesKMP_composeApp(String message) {
        boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        String it = StringsKt.trim(StringsKt.removePrefix(StringsKt.trim(message).toString(), "Device Name:")).toString();
        if (StringsKt.startsWith$default(StringsKt.trim(message).toString(), "Device Name:", false, 2, (Object) null)) {
            if (it.length() > 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            return it;
        }
        return null;
    }

    public static /* synthetic */ LinuxGpuPlaybackRoute chooseNextHybridPlaybackRoute$KawaiiAnimesKMP_composeApp$default$40fc4433(LinuxVideoAccelerationSupport linuxVideoAccelerationSupport, Collection collection, String str, Set set, List list, int i) {
        List<LinuxVaapiRenderNode> vaapiRenderNodes2 = getVaapiRenderNodes();
        Intrinsics.checkNotNullParameter(collection, "vulkanDeviceNames");
        Intrinsics.checkNotNullParameter(set, "attemptedDeviceNames");
        Intrinsics.checkNotNullParameter(vaapiRenderNodes2, "renderNodes");
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        setCreateSetBuilder.addAll(set);
        if (str != null) {
            setCreateSetBuilder.add(str);
        }
        return (LinuxGpuPlaybackRoute) SequencesKt.firstOrNull(SequencesKt.sortedWith(SequencesKt.mapNotNull(SequencesKt.filterNot(SequencesKt.distinct(CollectionsKt.asSequence(collection)), new LinuxVideoAccelerationSupport$chooseNextHybridPlaybackRoute$1(SetsKt.build(setCreateSetBuilder))), (v1) -> {
            return chooseNextHybridPlaybackRoute$lambda$1(r1, v1);
        }), new LinuxVideoAccelerationSupport$chooseNextHybridPlaybackRoute$$inlined$sortedBy$1()));
    }

    private static LinuxGpuPlaybackRoute chooseNextHybridPlaybackRoute$KawaiiAnimesKMP_composeApp(Collection<String> vulkanDeviceNames, String selectedDeviceName, Set<String> attemptedDeviceNames, List<LinuxVaapiRenderNode> renderNodes) {
        Intrinsics.checkNotNullParameter(vulkanDeviceNames, "vulkanDeviceNames");
        Intrinsics.checkNotNullParameter(attemptedDeviceNames, "attemptedDeviceNames");
        Intrinsics.checkNotNullParameter(renderNodes, "renderNodes");
        Set $this$chooseNextHybridPlaybackRoute_u24lambda_u240 = SetsKt.createSetBuilder();
        $this$chooseNextHybridPlaybackRoute_u24lambda_u240.addAll(attemptedDeviceNames);
        if (selectedDeviceName != null) {
            $this$chooseNextHybridPlaybackRoute_u24lambda_u240.add(selectedDeviceName);
        }
        Set unavailable = SetsKt.build($this$chooseNextHybridPlaybackRoute_u24lambda_u240);
        return (LinuxGpuPlaybackRoute) SequencesKt.firstOrNull(SequencesKt.sortedWith(SequencesKt.mapNotNull(SequencesKt.filterNot(SequencesKt.distinct(CollectionsKt.asSequence(vulkanDeviceNames)), new LinuxVideoAccelerationSupport$chooseNextHybridPlaybackRoute$1(unavailable)), (v1) -> {
            return chooseNextHybridPlaybackRoute$lambda$1(r1, v1);
        }), new LinuxVideoAccelerationSupport$chooseNextHybridPlaybackRoute$$inlined$sortedBy$1()));
    }

    private static LinuxGpuVendor vendorFromVulkanDeviceName(String deviceName) {
        String normalized = deviceName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalized, "toLowerCase(...)");
        if (StringsKt.contains$default(normalized, "nvidia", false, 2, (Object) null)) {
            return LinuxGpuVendor.NVIDIA;
        }
        if (StringsKt.contains$default(normalized, "intel", false, 2, (Object) null)) {
            return LinuxGpuVendor.INTEL;
        }
        if (StringsKt.contains$default(normalized, "amd", false, 2, (Object) null) || StringsKt.contains$default(normalized, "radeon", false, 2, (Object) null)) {
            return LinuxGpuVendor.AMD;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LinuxVideoAccelerationSupport.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$LibC.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bb\u0018\u0000 \b2\u00020\u0001:\u0001\bJ \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$LibC;", "Lcom/sun/jna/Library;", "setenv", "", "name", "", "value", "overwrite", "Companion", "KawaiiAnimesKMP:composeApp"})
    interface LibC extends Library {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        int setenv(String name, String value, int overwrite);

        /* JADX INFO: compiled from: LinuxVideoAccelerationSupport.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$LibC$Companion.class */
        @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$LibC$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$LibC;", "getINSTANCE", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxVideoAccelerationSupport$LibC;", "KawaiiAnimesKMP:composeApp"})
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final LibC INSTANCE;

            private Companion() {
            }

            public static LibC getINSTANCE() {
                return INSTANCE;
            }

            static {
                Library libraryLoad = Native.load(Platform.C_LIBRARY_NAME, LibC.class);
                Intrinsics.checkNotNullExpressionValue(libraryLoad, "load(...)");
                INSTANCE = (LibC) libraryLoad;
            }
        }
    }

    private static Set<String> readGpuVendors(File drmRoot) {
        File[] fileArrListFiles = drmRoot.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        return SequencesKt.toSet(SequencesKt.mapNotNull(SequencesKt.filter(ArraysKt.asSequence(fileArrListFiles), LinuxVideoAccelerationSupport::readGpuVendors$lambda$0), LinuxVideoAccelerationSupport::readGpuVendors$lambda$1));
    }

    private static final boolean readGpuVendors$lambda$0(File it) {
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (!StringsKt.startsWith$default(name, "card", false, 2, (Object) null)) {
            return false;
        }
        String name2 = it.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        return !StringsKt.contains$default(name2, '-', false, 2, (Object) null);
    }

    private static final String readGpuVendors$lambda$1(File card) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            String lowerCase = StringsKt.trim(FilesKt.readText$default(new File(card, "device/vendor"), (Charset) null, 1, (Object) null)).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            obj = Result.constructor-impl(lowerCase);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        return (String) (Result.isFailure-impl(obj2) ? null : obj2);
    }

    private static boolean driverExists(List<? extends File> directories, String... libraryNames) {
        boolean z;
        List<? extends File> $this$any$iv = directories;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            return false;
        }
        for (File directory : $this$any$iv) {
            int i = 0;
            int length = libraryNames.length;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                String it = libraryNames[i];
                if (new File(directory, it).exists()) {
                    z = true;
                    break;
                }
                i++;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    private static boolean nvidiaDecodeBackendExists(List<? extends File> directories) {
        List<? extends File> $this$distinctBy$iv = directories;
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            if (set$iv.add(((File) e$iv).getAbsolutePath())) {
                list$iv.add(e$iv);
            }
        }
        ArrayList roots = list$iv;
        return (nvidiaDecodeBackendExists$exists(roots, "libcuda.so") && nvidiaDecodeBackendExists$exists(roots, "libnvcuvid.so")) || nvidiaDecodeBackendExists$exists(roots, "libvdpau_nvidia.so");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0080  */
    private static final boolean nvidiaDecodeBackendExists$exists(List<? extends File> list, String namePrefix) {
        boolean z;
        boolean z2;
        List<? extends File> $this$any$iv = list;
        if (!$this$any$iv.isEmpty()) {
            for (File root : $this$any$iv) {
                if (root.isDirectory()) {
                    Iterator it = FilesKt.walkTopDown(root).maxDepth(2).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            File it2 = (File) it.next();
                            if (Intrinsics.areEqual(it2.getName(), namePrefix)) {
                                z2 = true;
                            } else {
                                String name = it2.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                if (StringsKt.startsWith$default(name, namePrefix + ".", false, 2, (Object) null)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            if (z2) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                    break;
                }
                if (z) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private final List<File> defaultDriverDirectories() {
        String str = System.getenv("LIBVA_DRIVERS_PATH");
        if (str == null) {
            str = "";
        }
        Iterable $this$filterTo$iv$iv = StringsKt.split$default(str, new char[]{File.pathSeparatorChar}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (!StringsKt.isBlank((String) element$iv$iv)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv2.add(new File(p0));
        }
        Iterable $this$distinctBy$iv = CollectionsKt.plus((List) destination$iv$iv2, knownLibvaDriverDirectories());
        HashSet set$iv = new HashSet();
        ArrayList list$iv = new ArrayList();
        for (Object e$iv : $this$distinctBy$iv) {
            if (set$iv.add(((File) e$iv).getAbsolutePath())) {
                list$iv.add(e$iv);
            }
        }
        return list$iv;
    }

    private static List<File> knownLibvaDriverDirectories() {
        return CollectionsKt.listOf(new File[]{new File("/usr/lib64/dri-nonfree"), new File("/usr/lib64/dri-freeworld"), new File("/usr/lib/x86_64-linux-gnu/dri-nonfree"), new File("/usr/lib/x86_64-linux-gnu/dri-freeworld"), new File("/usr/lib/aarch64-linux-gnu/dri-nonfree"), new File("/usr/lib/aarch64-linux-gnu/dri-freeworld"), new File("/run/opengl-driver/lib/dri"), new File("/usr/local/lib64/dri"), new File("/usr/local/lib/dri"), new File("/usr/lib/x86_64-linux-gnu/dri"), new File("/usr/lib/aarch64-linux-gnu/dri"), new File("/usr/lib64/dri"), new File("/usr/lib/dri")});
    }

    private static List<File> defaultNvidiaLibraryDirectories() {
        return CollectionsKt.listOf(new File[]{new File("/usr/lib/x86_64-linux-gnu"), new File("/usr/lib64")});
    }

    private static String installCommand(String osRelease, String debianPackage, String fedoraPackage, String archPackage) {
        String normalized = osRelease.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalized, "toLowerCase(...)");
        if (StringsKt.contains$default(normalized, "ubuntu", false, 2, (Object) null) || StringsKt.contains$default(normalized, "debian", false, 2, (Object) null)) {
            return "sudo apt install " + debianPackage;
        }
        if (StringsKt.contains$default(normalized, "fedora", false, 2, (Object) null)) {
            return "sudo dnf install " + fedoraPackage;
        }
        if (StringsKt.contains$default(normalized, "arch", false, 2, (Object) null) || StringsKt.contains$default(normalized, "manjaro", false, 2, (Object) null)) {
            return "sudo pacman -S " + archPackage;
        }
        return "Instala el paquete VA-API de Mesa/Intel desde el gestor de paquetes de tu distribución.";
    }

    private static String nvidiaInstallCommand(String osRelease) {
        String normalized = osRelease.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(normalized, "toLowerCase(...)");
        if (StringsKt.contains$default(normalized, "ubuntu", false, 2, (Object) null)) {
            return "sudo ubuntu-drivers install  # después reinicia el equipo";
        }
        if (StringsKt.contains$default(normalized, "debian", false, 2, (Object) null)) {
            return "Instala el controlador NVIDIA propietario y su biblioteca NVDEC desde tu gestor de paquetes.";
        }
        if (!StringsKt.contains$default(normalized, "fedora", false, 2, (Object) null)) {
            if (StringsKt.contains$default(normalized, "arch", false, 2, (Object) null) || StringsKt.contains$default(normalized, "manjaro", false, 2, (Object) null)) {
                return "sudo pacman -S nvidia-utils  # después reinicia el equipo";
            }
            return "Instala el controlador NVIDIA propietario con soporte CUDA/NVDEC y reinicia el equipo.";
        }
        return "Instala el controlador NVIDIA propietario con soporte CUDA/NVDEC y reinicia el equipo.";
    }

    private static final LinuxGpuRenderer preferredGpuRenderer_delegate$lambda$0() {
        Set<String> gpuVendors2 = getGpuVendors();
        Intrinsics.checkNotNullParameter(gpuVendors2, "vendors");
        if (gpuVendors2.contains(NVIDIA_VENDOR) && (gpuVendors2.contains(AMD_VENDOR) || gpuVendors2.contains(INTEL_VENDOR))) {
            return new LinuxGpuRenderer("vulkan,opengl", "x11vk,x11egl,x11");
        }
        if (gpuVendors2.contains(NVIDIA_VENDOR)) {
            return new LinuxGpuRenderer("vulkan,opengl", "x11vk,x11");
        }
        if (gpuVendors2.size() > 1) {
            return new LinuxGpuRenderer("vulkan,opengl", "x11vk,x11egl,x11");
        }
        return new LinuxGpuRenderer("opengl", "x11egl,x11");
    }

    private static final String preferredHardwareDecoder_delegate$lambda$0() {
        Set<String> gpuVendors2 = getGpuVendors();
        Intrinsics.checkNotNullParameter(gpuVendors2, "vendors");
        if (gpuVendors2.contains(NVIDIA_VENDOR) && (gpuVendors2.contains(AMD_VENDOR) || gpuVendors2.contains(INTEL_VENDOR))) {
            return "vulkan,nvdec,vaapi,vdpau,vulkan-copy,nvdec-copy,vaapi-copy,vdpau-copy";
        }
        if (gpuVendors2.contains(NVIDIA_VENDOR)) {
            return "vulkan,nvdec,vdpau,vulkan-copy,nvdec-copy,vdpau-copy";
        }
        return (gpuVendors2.contains(AMD_VENDOR) || gpuVendors2.contains(INTEL_VENDOR)) ? "vaapi,vaapi-copy" : "auto";
    }

    private static final LinuxGpuPlaybackRoute chooseNextHybridPlaybackRoute$lambda$1(List $renderNodes, String deviceName) {
        LinuxGpuVendor linuxGpuVendor;
        Object obj;
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        String lowerCase = deviceName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.contains$default(lowerCase, "nvidia", false, 2, (Object) null)) {
            linuxGpuVendor = LinuxGpuVendor.NVIDIA;
        } else if (StringsKt.contains$default(lowerCase, "intel", false, 2, (Object) null)) {
            linuxGpuVendor = LinuxGpuVendor.INTEL;
        } else {
            linuxGpuVendor = (StringsKt.contains$default(lowerCase, "amd", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "radeon", false, 2, (Object) null)) ? LinuxGpuVendor.AMD : null;
        }
        if (linuxGpuVendor == null) {
            return null;
        }
        LinuxGpuVendor vendor = linuxGpuVendor;
        Iterator it = $renderNodes.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object element$iv = it.next();
            if (((LinuxVaapiRenderNode) element$iv).getVendor() == vendor) {
                obj = element$iv;
                break;
            }
        }
        LinuxVaapiRenderNode linuxVaapiRenderNode = (LinuxVaapiRenderNode) obj;
        String vaapiDevice = linuxVaapiRenderNode != null ? linuxVaapiRenderNode.getDevicePath() : null;
        if (vendor != LinuxGpuVendor.NVIDIA && vaapiDevice == null) {
            return null;
        }
        LinuxGpuRenderer renderer = new LinuxGpuRenderer("vulkan,opengl", vendor == LinuxGpuVendor.NVIDIA ? "x11vk,x11" : "x11vk,x11egl,x11");
        return new LinuxGpuPlaybackRoute(deviceName, vendor, renderer, vendor == LinuxGpuVendor.NVIDIA ? "vulkan,nvdec,vdpau,vulkan-copy,nvdec-copy,vdpau-copy" : "vulkan,vaapi,vulkan-copy,vaapi-copy", vaapiDevice);
    }
}
