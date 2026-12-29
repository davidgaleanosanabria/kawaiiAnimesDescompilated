package com.darkdeveloper.kawaiianimes.p000native;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DesktopNativeRuntime.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001:\u000212B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000f\u001a\u00020\u000bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0011\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u000bH\u0002J+\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aH\u0000¢\u0006\u0002\b\u001bJ\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u0018\u0010!\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\f\u0010\"\u001a\u00020\u001d*\u00020\u0016H\u0002J\f\u0010#\u001a\u00020\u0005*\u00020\u0016H\u0002J\u000e\u0010$\u001a\u0004\u0018\u00010\u0005*\u00020\u0016H\u0002J\f\u0010%\u001a\u00020\u0016*\u00020\u0016H\u0002J(\u0010&\u001a\u00020 *\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050'2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u000e\u0010*\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b4\u0012\b\b5\u0012\u0004\b\u0003\u0010\u0002¨\u00063"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime;", "", "<init>", "()V", "platformDirectoryName", "", "getPlatformDirectoryName", "()Ljava/lang/String;", "platformDirectoryName$delegate", "Lkotlin/Lazy;", "payload", "Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$Payload;", "getPayload", "()Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$Payload;", "payload$delegate", "requirePayload", "linuxDependencyDiagnostic", "nativeLoadFailureMessage", "error", "", "resolvePayload", "materializeRuntime", "Ljava/io/File;", "source", "cacheRoot", "executableNames", "", "materializeRuntime$KawaiiAnimesKMP_composeApp", "hasEveryManifestFile", "", "destination", "copyRuntimeTree", "", "verifyCopiedRuntime", "isMachO", "sha256", "readTextOrNull", "requireExecutable", "prependPath", "", "name", "value", "CHECKSUM_MANIFEST", "READY_MARKER", "RUNTIME_CACHE_LAYOUT_VERSION", "", "CHECKSUM_LINE", "Lkotlin/text/Regex;", "MACH_O_MAGICS", "CpuArchitecture", "Payload", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopNativeRuntime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopNativeRuntime.kt\ncom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 FileReadWrite.kt\nkotlin/io/FilesKt__FileReadWriteKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,402:1\n1#2:403\n1#2:428\n1745#3:404\n1820#3,3:405\n1855#3,8:408\n296#3,2:416\n1945#3,3:418\n2199#3,2:421\n777#3:433\n873#3,2:434\n2199#3,2:436\n288#4,5:423\n1422#5,2:429\n1644#5,2:431\n*S KotlinDebug\n*F\n+ 1 DesktopNativeRuntime.kt\ncom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime\n*L\n273#1:428\n146#1:404\n146#1:405,3\n146#1:408,8\n157#1:416,2\n232#1:418,3\n247#1:421,2\n316#1:433\n316#1:434,2\n316#1:436,2\n273#1:423,5\n274#1:429,2\n288#1:431,2\n*E\n"})
public final class DesktopNativeRuntime {
    public static final DesktopNativeRuntime INSTANCE = new DesktopNativeRuntime();

    /* JADX INFO: renamed from: platformDirectoryName$delegate, reason: from kotlin metadata */
    private static final Lazy platformDirectoryName = LazyKt.lazy(DesktopNativeRuntime::platformDirectoryName_delegate$lambda$0);

    /* JADX INFO: renamed from: payload$delegate, reason: from kotlin metadata */
    private static final Lazy payload = LazyKt.lazy(DesktopNativeRuntime::payload_delegate$lambda$0);
    private static final Regex CHECKSUM_LINE = new Regex("^([A-Fa-f0-9]{64})\\s+(.+)$");
    private static final Set<String> MACH_O_MAGICS = SetsKt.setOf(new String[]{"feedface", "cefaedfe", "feedfacf", "cffaedfe", "cafebabe", "bebafeca", "cafebabf", "bfbafeca"});

    /* JADX INFO: compiled from: DesktopNativeRuntime.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DesktopOperatingSystem.values().length];
            try {
                iArr[DesktopOperatingSystem.MACOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DesktopOperatingSystem.WINDOWS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DesktopOperatingSystem.LINUX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DesktopOperatingSystem.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DesktopNativeRuntime() {
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime$CpuArchitecture[], still in use, count: 1, list:
  (r0v3 com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime$CpuArchitecture[]) from 0x0033: INVOKE (r0v3 com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime$CpuArchitecture[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: DesktopNativeRuntime.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$CpuArchitecture.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$CpuArchitecture;", "", "<init>", "(Ljava/lang/String;I)V", "ARM64", "X64", "Companion", "KawaiiAnimesKMP:composeApp"})
    public static final class CpuArchitecture {
        ARM64,
        X64;


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;

        public static CpuArchitecture[] values() {
            return (CpuArchitecture[]) $VALUES.clone();
        }

        public static CpuArchitecture valueOf(String value) {
            return (CpuArchitecture) Enum.valueOf(CpuArchitecture.class, value);
        }

        private CpuArchitecture() {
            super($enum$name, $enum$ordinal);
        }

        /* JADX INFO: compiled from: DesktopNativeRuntime.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$CpuArchitecture$Companion.class */
        @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$CpuArchitecture$Companion;", "", "<init>", "()V", "current", "Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$CpuArchitecture;", "rawArch", "", "KawaiiAnimesKMP:composeApp"})
        public static final class Companion {
            public /* synthetic */ Companion(byte b) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:11:0x0072, code lost:
            
                if (r0.equals("arm64") == false) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x007e, code lost:
            
                if (r0.equals("x64") == false) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x008a, code lost:
            
                if (r0.equals("amd64") == false) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x0093, code lost:
            
                return com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime.CpuArchitecture.ARM64;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0097, code lost:
            
                return com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime.CpuArchitecture.X64;
             */
            /* JADX WARN: Code restructure failed: missing block: B:5:0x005a, code lost:
            
                if (r0.equals("aarch64") == false) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:8:0x0066, code lost:
            
                if (r0.equals("x86_64") == false) goto L23;
             */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime.CpuArchitecture current(java.lang.String r4) {
                /*
                    r0 = r4
                    java.lang.String r1 = "rawArch"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                    r0 = r4
                    r5 = r0
                    java.util.Locale r0 = java.util.Locale.ROOT
                    r1 = r0
                    java.lang.String r2 = "ROOT"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                    r1 = r5
                    r2 = r0; r0 = r1; r1 = r2; 
                    java.lang.String r0 = r0.toLowerCase(r1)
                    r1 = r0
                    java.lang.String r2 = "toLowerCase(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                    r1 = r0
                    r5 = r1
                    int r0 = r0.hashCode()
                    switch(r0) {
                        case -1221096139: goto L54;
                        case -806050265: goto L60;
                        case 117046: goto L78;
                        case 92926582: goto L84;
                        case 93084186: goto L6c;
                        default: goto L98;
                    }
                L54:
                    r0 = r5
                    java.lang.String r1 = "aarch64"
                    boolean r0 = r0.equals(r1)
                    if (r0 != 0) goto L90
                    goto L98
                L60:
                    r0 = r5
                    java.lang.String r1 = "x86_64"
                    boolean r0 = r0.equals(r1)
                    if (r0 != 0) goto L94
                    goto L98
                L6c:
                    r0 = r5
                    java.lang.String r1 = "arm64"
                    boolean r0 = r0.equals(r1)
                    if (r0 != 0) goto L90
                    goto L98
                L78:
                    r0 = r5
                    java.lang.String r1 = "x64"
                    boolean r0 = r0.equals(r1)
                    if (r0 != 0) goto L94
                    goto L98
                L84:
                    r0 = r5
                    java.lang.String r1 = "amd64"
                    boolean r0 = r0.equals(r1)
                    if (r0 != 0) goto L94
                    goto L98
                L90:
                    com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime$CpuArchitecture r0 = com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime.CpuArchitecture.ARM64
                    return r0
                L94:
                    com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime$CpuArchitecture r0 = com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime.CpuArchitecture.X64
                    return r0
                L98:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    r1 = r0
                    r2 = r4
                    java.lang.String r2 = "Arquitectura Desktop no soportada: " + r2
                    java.lang.String r2 = r2.toString()
                    r1.<init>(r2)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime.CpuArchitecture.Companion.current(java.lang.String):com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime$CpuArchitecture");
            }
        }

        static {
            EnumEntriesKt.enumEntries(new CpuArchitecture[]{ARM64, X64});
            INSTANCE = new Companion((byte) 0);
        }
    }

    /* JADX INFO: compiled from: DesktopNativeRuntime.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$Payload.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nÊ\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$Payload;", "", "directory", "Ljava/io/File;", "libMpv", "ffmpeg", "ffprobe", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;Ljava/io/File;)V", "getDirectory", "()Ljava/io/File;", "getLibMpv", "getFfmpeg", "getFfprobe", "configureProcessEnvironment", "", "environment", "", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class Payload {
        private final File directory;
        private final File libMpv;
        private final File ffmpeg;
        private final File ffprobe;

        /* JADX INFO: compiled from: DesktopNativeRuntime.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$Payload$WhenMappings.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DesktopOperatingSystem.values().length];
                try {
                    iArr[DesktopOperatingSystem.MACOS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DesktopOperatingSystem.LINUX.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DesktopOperatingSystem.WINDOWS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DesktopOperatingSystem.UNKNOWN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public final String toString() {
            return "Payload(directory=" + this.directory + ", libMpv=" + this.libMpv + ", ffmpeg=" + this.ffmpeg + ", ffprobe=" + this.ffprobe + ")";
        }

        public final int hashCode() {
            return (((((this.directory.hashCode() * 31) + this.libMpv.hashCode()) * 31) + this.ffmpeg.hashCode()) * 31) + this.ffprobe.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payload)) {
                return false;
            }
            Payload payload = (Payload) other;
            return Intrinsics.areEqual(this.directory, payload.directory) && Intrinsics.areEqual(this.libMpv, payload.libMpv) && Intrinsics.areEqual(this.ffmpeg, payload.ffmpeg) && Intrinsics.areEqual(this.ffprobe, payload.ffprobe);
        }

        public Payload(File directory, File libMpv, File ffmpeg, File ffprobe) {
            Intrinsics.checkNotNullParameter(directory, "directory");
            Intrinsics.checkNotNullParameter(libMpv, "libMpv");
            Intrinsics.checkNotNullParameter(ffmpeg, "ffmpeg");
            Intrinsics.checkNotNullParameter(ffprobe, "ffprobe");
            this.directory = directory;
            this.libMpv = libMpv;
            this.ffmpeg = ffmpeg;
            this.ffprobe = ffprobe;
        }

        public final File getDirectory() {
            return this.directory;
        }

        public final File getLibMpv() {
            return this.libMpv;
        }

        public final File getFfmpeg() {
            return this.ffmpeg;
        }

        public final File getFfprobe() {
            return this.ffprobe;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void configureProcessEnvironment(Map<String, String> environment) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(environment, "environment");
            String nativePath = this.directory.getAbsolutePath();
            DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
            switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.getOperatingSystem().ordinal()]) {
                case 1:
                    DesktopNativeRuntime desktopNativeRuntime = DesktopNativeRuntime.INSTANCE;
                    Intrinsics.checkNotNull(nativePath);
                    DesktopNativeRuntime.access$prependPath(desktopNativeRuntime, environment, "DYLD_LIBRARY_PATH", nativePath);
                    return;
                case 2:
                    DesktopNativeRuntime desktopNativeRuntime2 = DesktopNativeRuntime.INSTANCE;
                    Intrinsics.checkNotNull(nativePath);
                    DesktopNativeRuntime.access$prependPath(desktopNativeRuntime2, environment, "LD_LIBRARY_PATH", nativePath);
                    return;
                case 3:
                    DesktopNativeRuntime desktopNativeRuntime3 = DesktopNativeRuntime.INSTANCE;
                    Intrinsics.checkNotNull(nativePath);
                    DesktopNativeRuntime.access$prependPath(desktopNativeRuntime3, environment, "PATH", nativePath);
                    return;
                case 4:
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    private static String getPlatformDirectoryName() {
        return (String) platformDirectoryName.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final String platformDirectoryName_delegate$lambda$0() throws NoWhenBranchMatchedException {
        CpuArchitecture.Companion companion = CpuArchitecture.INSTANCE;
        String property = System.getProperty("os.arch");
        if (property == null) {
            property = "";
        }
        CpuArchitecture architecture = CpuArchitecture.Companion.current(property);
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.getOperatingSystem().ordinal()]) {
            case 1:
                return architecture == CpuArchitecture.ARM64 ? "macos-arm64" : "macos-x64";
            case 2:
                if (architecture == CpuArchitecture.X64) {
                    return "windows-x64";
                }
                throw new IllegalStateException("Windows ARM64 todavía no tiene runtime multimedia soportado".toString());
            case 3:
                if (architecture == CpuArchitecture.X64) {
                    return "linux-x64";
                }
                throw new IllegalStateException("Linux ARM64 todavía no tiene runtime multimedia soportado".toString());
            case 4:
                throw new IllegalStateException("Sistema Desktop no soportado".toString());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0141  */
    private String linuxDependencyDiagnostic(Payload payload2) {
        Object obj;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(payload2, "payload");
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        if (DesktopPlatform.getOperatingSystem() != DesktopOperatingSystem.LINUX) {
            return null;
        }
        File checker = new File(payload2.getDirectory(), "check-system-libraries.sh");
        if (!checker.isFile()) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            DesktopNativeRuntime desktopNativeRuntime = this;
            ProcessBuilder builder = new ProcessBuilder("/bin/sh", checker.getAbsolutePath(), payload2.getLibMpv().getAbsolutePath(), payload2.getFfmpeg().getAbsolutePath(), payload2.getFfprobe().getAbsolutePath()).redirectErrorStream(true);
            Map<String, String> mapEnvironment = builder.environment();
            Intrinsics.checkNotNullExpressionValue(mapEnvironment, "environment(...)");
            mapEnvironment.put("KAWAII_NO_GUI_DIAGNOSTIC", "1");
            Map<String, String> mapEnvironment2 = builder.environment();
            Intrinsics.checkNotNullExpressionValue(mapEnvironment2, "environment(...)");
            payload2.configureProcessEnvironment(mapEnvironment2);
            Process process = builder.start();
            if (process.waitFor(10L, TimeUnit.SECONDS)) {
                InputStream inputStream = process.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    String it = StringsKt.trim(text).toString();
                    if (process.exitValue() == 0) {
                        z = false;
                    } else {
                        if (it.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    str = z ? it : null;
                } catch (Throwable th) {
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    throw th;
                }
            } else {
                process.destroyForcibly();
                str = null;
            }
            obj = Result.constructor-impl(str);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Object obj2 = obj;
        return (String) (Result.isFailure-impl(obj2) ? null : obj2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    public final String nativeLoadFailureMessage(Payload payload2, Throwable error) {
        String simpleName;
        String strLinuxDependencyDiagnostic;
        Intrinsics.checkNotNullParameter(error, "error");
        if (payload2 != null && (strLinuxDependencyDiagnostic = linuxDependencyDiagnostic(payload2)) != null) {
            return strLinuxDependencyDiagnostic;
        }
        String message = error.getMessage();
        if (message == null) {
            simpleName = error.getClass().getSimpleName();
        } else {
            simpleName = !StringsKt.isBlank(message) ? message : null;
            if (simpleName == null) {
                simpleName = error.getClass().getSimpleName();
            }
        }
        String detail = simpleName;
        StringBuilder $this$nativeLoadFailureMessage_u24lambda_u241 = new StringBuilder();
        $this$nativeLoadFailureMessage_u24lambda_u241.append("No se pudo iniciar el runtime multimedia incluido");
        Intrinsics.checkNotNull(detail);
        if (!StringsKt.isBlank(detail)) {
            $this$nativeLoadFailureMessage_u24lambda_u241.append(": " + detail);
        }
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        if (DesktopPlatform.getOperatingSystem() == DesktopOperatingSystem.LINUX) {
            $this$nativeLoadFailureMessage_u24lambda_u241.append("\nComprueba las bibliotecas del sistema indicadas en la guía de Linux; ");
            $this$nativeLoadFailureMessage_u24lambda_u241.append("no reemplaces glibc ni los controladores gráficos manualmente.");
        }
        return $this$nativeLoadFailureMessage_u24lambda_u241.toString();
    }

    private static final CharSequence resolvePayload$lambda$2$0(File it) {
        String path = it.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    private File materializeRuntime$KawaiiAnimesKMP_composeApp(File source, File cacheRoot, Set<String> executableNames) throws NoSuchAlgorithmException, IOException {
        boolean z;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(cacheRoot, "cacheRoot");
        Intrinsics.checkNotNullParameter(executableNames, "executableNames");
        File manifest = new File(source, "SHA256SUMS.txt");
        if (!manifest.isFile()) {
            throw new IllegalStateException(("El runtime empacado no incluye SHA256SUMS.txt: " + source.getAbsolutePath()).toString());
        }
        String manifestDigest = sha256(manifest);
        File target = new File(cacheRoot, getPlatformDirectoryName() + "-v2-" + StringsKt.take(manifestDigest, 16));
        File readyMarker = new File(target, ".kawaii-runtime-ready");
        cacheRoot.mkdirs();
        if (!cacheRoot.isDirectory()) {
            throw new IllegalStateException(("No se pudo crear el caché nativo: " + cacheRoot.getAbsolutePath()).toString());
        }
        FileChannel fileChannelOpen = FileChannel.open(new File(cacheRoot, "." + getPlatformDirectoryName() + ".lock").toPath(), StandardOpenOption.CREATE, StandardOpenOption.WRITE);
        try {
            FileLock fileLockLock = fileChannelOpen.lock();
            try {
                FileLock fileLock = fileLockLock;
                if (Intrinsics.areEqual(readTextOrNull(readyMarker), manifestDigest)) {
                    Set<String> $this$all$iv = executableNames;
                    if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                        Iterator it = $this$all$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = true;
                                break;
                            }
                            String it2 = (String) it.next();
                            if (!new File(target, it2).canExecute()) {
                                z = false;
                                break;
                            }
                        }
                    } else {
                        z = true;
                        break;
                    }
                    if (z && INSTANCE.hasEveryManifestFile(source, target)) {
                        AutoCloseableKt.closeFinally(fileLockLock, (Throwable) null);
                        CloseableKt.closeFinally(fileChannelOpen, (Throwable) null);
                        return target;
                    }
                }
                if (target.exists()) {
                    FilesKt.deleteRecursively(target);
                }
                File temporary = new File(cacheRoot, "." + target.getName() + ".part-" + ProcessHandle.current().pid());
                if (temporary.exists()) {
                    FilesKt.deleteRecursively(temporary);
                }
                temporary.mkdirs();
                if (!temporary.isDirectory()) {
                    throw new IllegalStateException(("No se pudo preparar " + temporary.getAbsolutePath()).toString());
                }
                try {
                    for (File file : FilesKt.walkTopDown(source)) {
                        String path = FilesKt.relativeTo(file, source).getPath();
                        Intrinsics.checkNotNull(path);
                        if (!(path.length() == 0)) {
                            if (!(!Files.isSymbolicLink(file.toPath()))) {
                                throw new IllegalStateException(("El payload no debe contener enlaces simbólicos: " + file.getAbsolutePath()).toString());
                            }
                            File file2 = new File(temporary, path);
                            if (file.isDirectory()) {
                                Boolean.valueOf(file2.mkdirs());
                            } else {
                                File parentFile = file2.getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                }
                                Files.copy(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
                            }
                        }
                    }
                    List lines$default = FilesKt.readLines$default(new File(source, "SHA256SUMS.txt"), (Charset) null, 1, (Object) null);
                    if (!(!lines$default.isEmpty())) {
                        throw new IllegalStateException("SHA256SUMS.txt está vacío".toString());
                    }
                    List list = lines$default;
                    ArrayList<String> arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (!StringsKt.isBlank((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    for (String str : arrayList) {
                        MatchResult matchResultMatchEntire = CHECKSUM_LINE.matchEntire(str);
                        if (matchResultMatchEntire == null) {
                            throw new IllegalStateException(("Entrada SHA-256 inválida: " + str).toString());
                        }
                        String str2 = (String) matchResultMatchEntire.getGroupValues().get(1);
                        Locale locale = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                        String lowerCase = str2.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String strReplace$default = StringsKt.replace$default(StringsKt.removePrefix(StringsKt.removePrefix((String) matchResultMatchEntire.getGroupValues().get(2), "*"), "./"), '/', File.separatorChar, false, 4, (Object) null);
                        File canonicalFile = new File(source, strReplace$default).getCanonicalFile();
                        File canonicalFile2 = new File(temporary, strReplace$default).getCanonicalFile();
                        if (!canonicalFile.toPath().startsWith(source.getCanonicalFile().toPath())) {
                            throw new IllegalStateException(("Ruta fuera del runtime en SHA256SUMS.txt: " + strReplace$default).toString());
                        }
                        if (!canonicalFile2.toPath().startsWith(temporary.getCanonicalFile().toPath())) {
                            throw new IllegalStateException(("Destino fuera del runtime: " + strReplace$default).toString());
                        }
                        if (!(canonicalFile.isFile() && canonicalFile2.isFile())) {
                            throw new IllegalStateException(("Falta un archivo declarado por SHA256SUMS.txt: " + strReplace$default).toString());
                        }
                        Intrinsics.checkNotNull(canonicalFile);
                        String strSha256 = sha256(canonicalFile);
                        Intrinsics.checkNotNull(canonicalFile2);
                        if (!Intrinsics.areEqual(strSha256, sha256(canonicalFile2))) {
                            throw new IllegalStateException(("La copia nativa quedó corrupta: " + strReplace$default).toString());
                        }
                        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
                        if (!(Intrinsics.areEqual(strSha256, lowerCase) || (DesktopPlatform.isMacOS() && isMachO(canonicalFile)))) {
                            throw new IllegalStateException(("SHA-256 incorrecto para " + strReplace$default).toString());
                        }
                    }
                    for (String name : executableNames) {
                        File executable = new File(temporary, name);
                        if (!(executable.isFile() && executable.setExecutable(true, false) && executable.canExecute())) {
                            throw new IllegalStateException(("No se pudo habilitar el ejecutable nativo: " + executable.getAbsolutePath()).toString());
                        }
                    }
                    FilesKt.writeText$default(new File(temporary, ".kawaii-runtime-ready"), manifestDigest, (Charset) null, 2, (Object) null);
                    try {
                        Files.move(temporary.toPath(), target.toPath(), StandardCopyOption.ATOMIC_MOVE);
                    } catch (AtomicMoveNotSupportedException unused) {
                        Files.move(temporary.toPath(), target.toPath(), new CopyOption[0]);
                    }
                    if (temporary.exists()) {
                        FilesKt.deleteRecursively(temporary);
                    }
                    AutoCloseableKt.closeFinally(fileLockLock, (Throwable) null);
                    CloseableKt.closeFinally(fileChannelOpen, (Throwable) null);
                    return target;
                } catch (Throwable th) {
                    if (temporary.exists()) {
                        FilesKt.deleteRecursively(temporary);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(fileLockLock, (Throwable) null);
                throw th2;
            }
        } catch (Throwable th3) {
            CloseableKt.closeFinally(fileChannelOpen, (Throwable) null);
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:5:0x006d->B:45:?, LOOP_END, SYNTHETIC] */
    private final boolean hasEveryManifestFile(File source, File destination) {
        Object obj;
        boolean z;
        boolean z2;
        boolean z3;
        try {
            Result.Companion companion = Result.Companion;
            DesktopNativeRuntime desktopNativeRuntime = this;
            File $this$useLines_u24default$iv = new File(source, "SHA256SUMS.txt");
            Charset charset$iv = Charsets.UTF_8;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream($this$useLines_u24default$iv), charset$iv), 8192);
            boolean z4 = 0;
            try {
                try {
                    Iterator it = SequencesKt.filter(TextStreamsKt.lineSequence(bufferedReader), DesktopNativeRuntime$hasEveryManifestFile$1$1$1.INSTANCE).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String line = (String) it.next();
                            MatchResult matchResultMatchEntire = CHECKSUM_LINE.matchEntire(line);
                            if (matchResultMatchEntire != null) {
                                String relative = StringsKt.replace$default(StringsKt.removePrefix(StringsKt.removePrefix((String) matchResultMatchEntire.getGroupValues().get(2), "*"), "./"), '/', File.separatorChar, false, 4, (Object) null);
                                File sourceFile = new File(source, relative);
                                File destinationFile = new File(destination, relative);
                                if (sourceFile.isFile() && destinationFile.isFile()) {
                                    z4 = (sourceFile.length() > destinationFile.length() ? 1 : (sourceFile.length() == destinationFile.length() ? 0 : -1));
                                    z3 = z4 == 0;
                                }
                                if (!z3) {
                                    z2 = false;
                                    break;
                                }
                            }
                            if (!z3) {
                                z2 = false;
                                break;
                            }
                        } else {
                            z2 = true;
                            break;
                        }
                    }
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    obj = Result.constructor-impl(Boolean.valueOf(z));
                    Object obj2 = obj;
                    return ((Boolean) (Result.isFailure-impl(obj2) ? Boolean.FALSE : obj2)).booleanValue();
                } catch (Throwable th) {
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    throw th;
                }
            } finally {
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    private static boolean isMachO(File $this$isMachO) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream($this$isMachO), 8192);
        try {
            BufferedInputStream input = bufferedInputStream;
            byte[] bytes = new byte[4];
            if (input.read(bytes) != bytes.length) {
                CloseableKt.closeFinally(bufferedInputStream, (Throwable) null);
                return false;
            }
            String magic = ArraysKt.joinToString$default(bytes, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (v0) -> {
                return isMachO$lambda$0$0(v0);
            }, 30, (Object) null);
            CloseableKt.closeFinally(bufferedInputStream, (Throwable) null);
            return MACH_O_MAGICS.contains(magic);
        } catch (Throwable th) {
            CloseableKt.closeFinally(bufferedInputStream, (Throwable) null);
            throw th;
        }
    }

    private static final CharSequence isMachO$lambda$0$0(byte it) {
        Object[] objArr = {Integer.valueOf(it & 255)};
        String str = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static String sha256(File $this$sha256) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream($this$sha256), 8192);
        try {
            BufferedInputStream input = bufferedInputStream;
            byte[] buffer = new byte[8192];
            while (true) {
                int count = input.read(buffer);
                if (count >= 0) {
                    digest.update(buffer, 0, count);
                } else {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedInputStream, (Throwable) null);
                    byte[] bArrDigest = digest.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    return ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (v0) -> {
                        return sha256$lambda$1(v0);
                    }, 30, (Object) null);
                }
            }
        } catch (Throwable th) {
            CloseableKt.closeFinally(bufferedInputStream, (Throwable) null);
            throw th;
        }
    }

    private static final CharSequence sha256$lambda$1(byte b) {
        Object[] objArr = {Integer.valueOf(b & 255)};
        String str = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static String readTextOrNull(File $this$readTextOrNull) {
        Object obj;
        if ($this$readTextOrNull.isFile()) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(FilesKt.readText$default($this$readTextOrNull, (Charset) null, 1, (Object) null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Object obj2 = obj;
            return (String) (Result.isFailure-impl(obj2) ? null : obj2);
        }
        return null;
    }

    private static File requireExecutable(File $this$requireExecutable) {
        if (!$this$requireExecutable.isFile()) {
            throw new IllegalStateException(("No existe el binario nativo: " + $this$requireExecutable.getAbsolutePath()).toString());
        }
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        if (!DesktopPlatform.isWindows() && !$this$requireExecutable.canExecute()) {
            throw new IllegalStateException(("El binario no tiene permiso de ejecución: " + $this$requireExecutable.getAbsolutePath()).toString());
        }
        return $this$requireExecutable;
    }

    public final Payload requirePayload() {
        return (Payload) payload.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:89:0x032b  */
    private static final Payload payload_delegate$lambda$0() throws NoWhenBranchMatchedException, NoSuchAlgorithmException, IOException {
        String str;
        Object obj;
        File fileMaterializeRuntime$KawaiiAnimesKMP_composeApp;
        File file;
        DesktopNativeRuntime desktopNativeRuntime = INSTANCE;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        String property = System.getProperty("kawaii.native.dir");
        if (property != null) {
            String str2 = !StringsKt.isBlank(property) ? property : null;
            String str3 = str2;
            if (str2 != null) {
                listCreateListBuilder.add(new File(str3));
            }
        }
        String property2 = System.getProperty("compose.application.resources.dir");
        if (property2 != null) {
            String str4 = !StringsKt.isBlank(property2) ? property2 : null;
            String str5 = str4;
            if (str4 != null) {
                File file2 = new File(str5);
                listCreateListBuilder.add(new File(file2, getPlatformDirectoryName()));
                listCreateListBuilder.add(file2);
            }
        }
        listCreateListBuilder.add(new File("composeApp/native-libs/" + getPlatformDirectoryName()));
        listCreateListBuilder.add(new File("native-libs/" + getPlatformDirectoryName()));
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listBuild, 10));
        Iterator it = listBuild.iterator();
        while (it.hasNext()) {
            arrayList.add(((File) it.next()).getAbsoluteFile());
        }
        ArrayList arrayList2 = arrayList;
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (hashSet.add(((File) obj2).getPath())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.getOperatingSystem().ordinal()]) {
            case 1:
                str = "libmpv.dylib";
                break;
            case 2:
                str = "libmpv-2.dll";
                break;
            case 3:
                str = "libmpv.so";
                break;
            case 4:
                throw new IllegalStateException("Sistema Desktop no soportado".toString());
            default:
                throw new NoWhenBranchMatchedException();
        }
        String str6 = str;
        DesktopPlatform desktopPlatform2 = DesktopPlatform.INSTANCE;
        String str7 = DesktopPlatform.isWindows() ? "ffmpeg.exe" : "ffmpeg";
        DesktopPlatform desktopPlatform3 = DesktopPlatform.INSTANCE;
        String str8 = DesktopPlatform.isWindows() ? "ffprobe.exe" : "ffprobe";
        Iterator it2 = arrayList4.iterator();
        while (true) {
            if (it2.hasNext()) {
                Object next = it2.next();
                File file3 = (File) next;
                if (new File(file3, str6).isFile() && new File(file3, str7).isFile() && new File(file3, str8).isFile()) {
                    obj = next;
                }
            } else {
                obj = null;
            }
        }
        File file4 = (File) obj;
        if (file4 == null) {
            throw new IllegalStateException(("Runtime multimedia incompleto para " + getPlatformDirectoryName() + (". Se requieren: " + str6 + ", " + str7 + ", " + str8) + ". Rutas revisadas: " + CollectionsKt.joinToString$default(arrayList4, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, DesktopNativeRuntime::resolvePayload$lambda$2$0, 31, (Object) null)).toString());
        }
        DesktopPlatform desktopPlatform4 = DesktopPlatform.INSTANCE;
        if (DesktopPlatform.isWindows() || (new File(file4, str7).canExecute() && new File(file4, str8).canExecute())) {
            fileMaterializeRuntime$KawaiiAnimesKMP_composeApp = file4;
        } else {
            String property3 = System.getProperty("kawaii.native.cache.dir");
            if (property3 == null) {
                DesktopAppDirs desktopAppDirs = DesktopAppDirs.INSTANCE;
                file = new File(DesktopAppDirs.getAppDir(), "native-runtime");
            } else {
                String str9 = !StringsKt.isBlank(property3) ? property3 : null;
                String str10 = str9;
                if (str9 != null) {
                    file = new File(str10);
                } else {
                    DesktopAppDirs desktopAppDirs2 = DesktopAppDirs.INSTANCE;
                    file = new File(DesktopAppDirs.getAppDir(), "native-runtime");
                }
            }
            fileMaterializeRuntime$KawaiiAnimesKMP_composeApp = desktopNativeRuntime.materializeRuntime$KawaiiAnimesKMP_composeApp(file4, file, SetsKt.setOf(new String[]{str7, str8}));
        }
        File file5 = fileMaterializeRuntime$KawaiiAnimesKMP_composeApp;
        return new Payload(file5, new File(file5, str6), requireExecutable(new File(file5, str7)), requireExecutable(new File(file5, str8)));
    }

    public static final /* synthetic */ void access$prependPath(DesktopNativeRuntime $this, Map $receiver, String name, String value) {
        String str = File.pathSeparator;
        String str2 = (String) $receiver.get(name);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        $receiver.put(name, StringsKt.isBlank(str3) ? value : value + str + str3);
    }
}
