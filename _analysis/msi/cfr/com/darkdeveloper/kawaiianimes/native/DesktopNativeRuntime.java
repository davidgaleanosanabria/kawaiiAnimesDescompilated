/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.io.CloseableKt
 *  kotlin.io.FilesKt
 *  kotlin.io.TextStreamsKt
 *  kotlin.jdk7.AutoCloseableKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.Charsets
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.native;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.invoke.LambdaMetafactory;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.security.MessageDigest;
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
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u000212B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000f\u001a\u00020\u000bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0011\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u000bH\u0002J+\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aH\u0000\u00a2\u0006\u0002\b\u001bJ\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u0018\u0010!\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\f\u0010\"\u001a\u00020\u001d*\u00020\u0016H\u0002J\f\u0010#\u001a\u00020\u0005*\u00020\u0016H\u0002J\u000e\u0010$\u001a\u0004\u0018\u00010\u0005*\u00020\u0016H\u0002J\f\u0010%\u001a\u00020\u0016*\u00020\u0016H\u0002J(\u0010&\u001a\u00020 *\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050'2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u000e\u0010*\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b4\u0012\b\b5\u0012\u0004\b\u0003\u0010\u0002\u00a8\u00063"}, d2={"Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime;", "", "<init>", "()V", "platformDirectoryName", "", "getPlatformDirectoryName", "()Ljava/lang/String;", "platformDirectoryName$delegate", "Lkotlin/Lazy;", "payload", "Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$Payload;", "getPayload", "()Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$Payload;", "payload$delegate", "requirePayload", "linuxDependencyDiagnostic", "nativeLoadFailureMessage", "error", "", "resolvePayload", "materializeRuntime", "Ljava/io/File;", "source", "cacheRoot", "executableNames", "", "materializeRuntime$KawaiiAnimesKMP_composeApp", "hasEveryManifestFile", "", "destination", "copyRuntimeTree", "", "verifyCopiedRuntime", "isMachO", "sha256", "readTextOrNull", "requireExecutable", "prependPath", "", "name", "value", "CHECKSUM_MANIFEST", "READY_MARKER", "RUNTIME_CACHE_LAYOUT_VERSION", "", "CHECKSUM_LINE", "Lkotlin/text/Regex;", "MACH_O_MAGICS", "CpuArchitecture", "Payload", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nDesktopNativeRuntime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopNativeRuntime.kt\ncom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 FileReadWrite.kt\nkotlin/io/FilesKt__FileReadWriteKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,402:1\n1#2:403\n1#2:428\n1745#3:404\n1820#3,3:405\n1855#3,8:408\n296#3,2:416\n1945#3,3:418\n2199#3,2:421\n777#3:433\n873#3,2:434\n2199#3,2:436\n288#4,5:423\n1422#5,2:429\n1644#5,2:431\n*S KotlinDebug\n*F\n+ 1 DesktopNativeRuntime.kt\ncom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime\n*L\n273#1:428\n146#1:404\n146#1:405,3\n146#1:408,8\n157#1:416,2\n232#1:418,3\n247#1:421,2\n316#1:433\n316#1:434,2\n316#1:436,2\n273#1:423,5\n274#1:429,2\n288#1:431,2\n*E\n"})
public final class DesktopNativeRuntime {
    public static final DesktopNativeRuntime INSTANCE = new DesktopNativeRuntime();
    private static final Lazy platformDirectoryName$delegate = LazyKt.lazy(DesktopNativeRuntime::platformDirectoryName_delegate$lambda$0);
    private static final Lazy payload$delegate = LazyKt.lazy(DesktopNativeRuntime::payload_delegate$lambda$0);
    private static final Regex CHECKSUM_LINE = new Regex("^([A-Fa-f0-9]{64})\\s+(.+)$");
    private static final Set<String> MACH_O_MAGICS;

    private DesktopNativeRuntime() {
    }

    private static String getPlatformDirectoryName() {
        Lazy lazy = platformDirectoryName$delegate;
        return (String)lazy.getValue();
    }

    public final Payload requirePayload() {
        Lazy lazy = payload$delegate;
        return (Payload)lazy.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private String linuxDependencyDiagnostic(Payload payload) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
        if (DesktopPlatform.INSTANCE.getOperatingSystem() != DesktopOperatingSystem.LINUX) {
            return null;
        }
        File checker = new File(payload.getDirectory(), "check-system-libraries.sh");
        if (!checker.isFile()) {
            return null;
        }
        Object object2 = this;
        try {
            Object object3;
            block9: {
                void var2_3;
                Object process2;
                Object builder;
                block8: {
                    String[] stringArray = new String[5];
                    object2 = stringArray;
                    stringArray[0] = "/bin/sh";
                    object2[1] = checker.getAbsolutePath();
                    object2[2] = payload.getLibMpv().getAbsolutePath();
                    object2[3] = payload.getFfmpeg().getAbsolutePath();
                    object2[4] = payload.getFfprobe().getAbsolutePath();
                    builder = object2 = new ProcessBuilder((String[])object2).redirectErrorStream(true);
                    Map<String, String> map2 = ((ProcessBuilder)object2).environment();
                    Intrinsics.checkNotNullExpressionValue(map2, (String)"environment(...)");
                    Map<String, String> map3 = map2;
                    String string2 = "KAWAII_NO_GUI_DIAGNOSTIC";
                    String string3 = "1";
                    map3.put(string2, string3);
                    Map<String, String> map4 = ((ProcessBuilder)builder).environment();
                    Intrinsics.checkNotNullExpressionValue(map4, (String)"environment(...)");
                    ((Payload)object).configureProcessEnvironment(map4);
                    process2 = ((ProcessBuilder)object2).start();
                    if (((Process)process2).waitFor(10L, TimeUnit.SECONDS)) break block8;
                    ((Process)process2).destroyForcibly();
                    object3 = null;
                    break block9;
                }
                InputStream inputStream = ((Process)process2).getInputStream();
                Intrinsics.checkNotNullExpressionValue((Object)inputStream, (String)"getInputStream(...)");
                object2 = inputStream;
                builder = Charsets.UTF_8;
                object = new InputStreamReader((InputStream)object2, (Charset)builder);
                object2 = new BufferedReader((Reader)object, 8192);
                builder = null;
                try {
                    object = (BufferedReader)object2;
                    object = TextStreamsKt.readText((Reader)((Reader)object));
                }
                catch (Throwable throwable) {
                    try {
                        process2 = throwable;
                        builder = throwable;
                        throw process2;
                    }
                    catch (Throwable process2) {
                        CloseableKt.closeFinally((Closeable)object2, (Throwable)builder);
                        throw process2;
                    }
                }
                CloseableKt.closeFinally((Closeable)object2, null);
                object2 = ((Object)StringsKt.trim((CharSequence)((CharSequence)object))).toString();
                String it = object2;
                object3 = ((Process)process2).exitValue() != 0 && ((CharSequence)var2_3).length() > 0 ? object2 : null;
            }
            object = Result.constructor-impl(object3);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object2 = object;
        return (String)(Result.isFailure-impl((Object)object2) ? null : object2);
    }

    /*
     * WARNING - void declaration
     */
    public final String nativeLoadFailureMessage(Payload payload, Throwable error) {
        StringBuilder stringBuilder;
        Object object;
        block7: {
            block6: {
                Object p0;
                Intrinsics.checkNotNullParameter((Object)error, (String)"error");
                if (payload != null && (payload = this.linuxDependencyDiagnostic((Payload)(p0 = payload))) != null) {
                    p0 = payload;
                    return p0;
                }
                object = error.getMessage();
                if (object == null) break block6;
                payload = object;
                p0 = object;
                if ((object = !StringsKt.isBlank((CharSequence)((CharSequence)object)) ? payload : null) != null) break block7;
            }
            object = stringBuilder.getClass().getSimpleName();
        }
        String detail = object;
        StringBuilder $this$nativeLoadFailureMessage_u24lambda_u241 = stringBuilder = new StringBuilder();
        stringBuilder.append("No se pudo iniciar el runtime multimedia incluido");
        Intrinsics.checkNotNull((Object)detail);
        if (!StringsKt.isBlank((CharSequence)detail)) {
            void var1_1;
            $this$nativeLoadFailureMessage_u24lambda_u241.append(": " + (String)var1_1);
        }
        if (DesktopPlatform.INSTANCE.getOperatingSystem() == DesktopOperatingSystem.LINUX) {
            void var3_3;
            $this$nativeLoadFailureMessage_u24lambda_u241.append("\nComprueba las bibliotecas del sistema indicadas en la gu\u00eda de Linux; ");
            var3_3.append("no reemplaces glibc ni los controladores gr\u00e1ficos manualmente.");
        }
        return stringBuilder.toString();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private File materializeRuntime$KawaiiAnimesKMP_composeApp(File source, File cacheRoot, Set<String> executableNames) {
        CopyOption[] copyOptionArray;
        Intrinsics.checkNotNullParameter((Object)source, (String)"source");
        Intrinsics.checkNotNullParameter((Object)cacheRoot, (String)"cacheRoot");
        Intrinsics.checkNotNullParameter(executableNames, (String)"executableNames");
        File manifest = new File((File)source, "SHA256SUMS.txt");
        if (!manifest.isFile()) {
            String string2 = "El runtime empacado no incluye SHA256SUMS.txt: " + ((File)source).getAbsolutePath();
            throw new IllegalStateException(string2.toString());
        }
        String manifestDigest = DesktopNativeRuntime.sha256(manifest);
        File target = new File(cacheRoot, DesktopNativeRuntime.getPlatformDirectoryName() + "-v2-" + StringsKt.take((String)manifestDigest, (int)16));
        File readyMarker = new File(target, ".kawaii-runtime-ready");
        cacheRoot.mkdirs();
        if (!cacheRoot.isDirectory()) {
            String string3 = "No se pudo crear el cach\u00e9 nativo: " + cacheRoot.getAbsolutePath();
            throw new IllegalStateException(string3.toString());
        }
        OpenOption[] openOptionArray = new File(cacheRoot, "." + DesktopNativeRuntime.getPlatformDirectoryName() + ".lock");
        Object object = openOptionArray;
        OpenOption[] openOptionArray2 = new OpenOption[2];
        object = openOptionArray2;
        openOptionArray2[0] = StandardOpenOption.CREATE;
        object[1] = StandardOpenOption.WRITE;
        object = FileChannel.open(openOptionArray.toPath(), object);
        CopyOption[] copyOptionArray2 = null;
        try {
            Throwable throwable;
            AutoCloseable autoCloseable;
            block37: {
                boolean bl;
                autoCloseable = (FileChannel)object;
                autoCloseable = autoCloseable.lock();
                throwable = null;
                FileLock cfr_ignored_0 = (FileLock)autoCloseable;
                if (!Intrinsics.areEqual((Object)DesktopNativeRuntime.readTextOrNull(readyMarker), (Object)manifestDigest)) break block37;
                Iterable $this$all$iv = executableNames;
                if (!($this$all$iv instanceof Collection) || !((Collection)$this$all$iv).isEmpty()) {
                    for (Object object2 : $this$all$iv) {
                        String it = (String)object2;
                        if (new File(target, it).canExecute()) continue;
                        bl = false;
                        break;
                    }
                } else {
                    bl = true;
                }
                if (!bl || !INSTANCE.hasEveryManifestFile((File)source, target)) break block37;
                source = target;
                AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, null);
                CloseableKt.closeFinally((Closeable)object, null);
                return source;
            }
            try {
                Object object3;
                Object object4;
                File temporary;
                if (target.exists()) {
                    FilesKt.deleteRecursively((File)target);
                }
                if ((temporary = new File((File)object4, "." + target.getName() + ".part-" + ProcessHandle.current().pid())).exists()) {
                    FilesKt.deleteRecursively((File)temporary);
                }
                temporary.mkdirs();
                if (!temporary.isDirectory()) {
                    object3 = "No se pudo preparar " + temporary.getAbsolutePath();
                    throw new IllegalStateException(object3.toString());
                }
                try {
                    void var3_5;
                    Object object5;
                    Object object62222;
                    Object object7;
                    Object object82222;
                    Object object2;
                    object3 = temporary;
                    object4 = source;
                    object2 = (Sequence)FilesKt.walkTopDown((File)object4);
                    for (Object object82222 : object2) {
                        object7 = (File)object82222;
                        object82222 = FilesKt.relativeTo((File)object7, (File)object4).getPath();
                        Intrinsics.checkNotNull((Object)object82222);
                        if (((CharSequence)object82222).length() == 0) continue;
                        if (!(!Files.isSymbolicLink(((File)object7).toPath()))) {
                            object62222 = "El payload no debe contener enlaces simb\u00f3licos: " + ((File)object7).getAbsolutePath();
                            throw new IllegalStateException(object62222.toString());
                        }
                        object5 = new File((File)object3, (String)object82222);
                        if (((File)object7).isDirectory()) {
                            Comparable cfr_ignored_1 = Boolean.valueOf(((File)object5).mkdirs());
                            continue;
                        }
                        File file = ((File)object5).getParentFile();
                        if (file != null) {
                            file.mkdirs();
                        }
                        MatchResult matchResult = new CopyOption[1];
                        object62222 = matchResult;
                        matchResult[0] = StandardCopyOption.REPLACE_EXISTING;
                        Comparable cfr_ignored_2 = Files.copy(((File)object7).toPath(), ((File)object5).toPath(), (CopyOption[])object62222);
                    }
                    object3 = temporary;
                    object4 = source;
                    object2 = FilesKt.readLines$default((File)new File((File)object4, "SHA256SUMS.txt"), null, (int)1, null);
                    if (!(!((Collection)object2).isEmpty())) {
                        object2 = "SHA256SUMS.txt est\u00e1 vac\u00edo";
                        throw new IllegalStateException(object2.toString());
                    }
                    source = (Iterable)object2;
                    object82222 = source;
                    object7 = new ArrayList();
                    for (Object object62222 : object82222) {
                        object5 = (String)object62222;
                        if (!(!StringsKt.isBlank((CharSequence)((CharSequence)object5)))) continue;
                        object7.add(object62222);
                    }
                    source = (List)object7;
                    object82222 = source.iterator();
                    while (object82222.hasNext()) {
                        object7 = object82222.next();
                        source = (String)object7;
                        MatchResult matchResult = CHECKSUM_LINE.matchEntire((CharSequence)source);
                        if (matchResult == null) {
                            throw new IllegalStateException(("Entrada SHA-256 inv\u00e1lida: " + (String)source).toString());
                        }
                        object62222 = matchResult;
                        object5 = (String)matchResult.getGroupValues().get(1);
                        Locale locale = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue((Object)locale, (String)"ROOT");
                        String string2 = ((String)object5).toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
                        source = string2;
                        object5 = StringsKt.replace$default((String)StringsKt.removePrefix((String)StringsKt.removePrefix((String)((String)object62222.getGroupValues().get(2)), (CharSequence)"*"), (CharSequence)"./"), (char)'/', (char)File.separatorChar, (boolean)false, (int)4, null);
                        File file = new File((File)object4, (String)object5).getCanonicalFile();
                        object7 = new File((File)object3, (String)object5).getCanonicalFile();
                        if (!file.toPath().startsWith(((File)object4).getCanonicalFile().toPath())) {
                            object7 = "Ruta fuera del runtime en SHA256SUMS.txt: " + (String)object5;
                            throw new IllegalStateException(object7.toString());
                        }
                        if (!((File)object7).toPath().startsWith(((File)object3).getCanonicalFile().toPath())) {
                            object7 = "Destino fuera del runtime: " + (String)object5;
                            throw new IllegalStateException(object7.toString());
                        }
                        if (!(file.isFile() && ((File)object7).isFile())) {
                            object7 = "Falta un archivo declarado por SHA256SUMS.txt: " + (String)object5;
                            throw new IllegalStateException(object7.toString());
                        }
                        Intrinsics.checkNotNull((Object)file);
                        object62222 = DesktopNativeRuntime.sha256(file);
                        Intrinsics.checkNotNull((Object)object7);
                        object7 = DesktopNativeRuntime.sha256((File)object7);
                        if (!Intrinsics.areEqual((Object)object62222, (Object)object7)) {
                            source = "La copia nativa qued\u00f3 corrupta: " + (String)object5;
                            throw new IllegalStateException(source.toString());
                        }
                        boolean bl = DesktopPlatform.INSTANCE.isMacOS() && DesktopNativeRuntime.isMachO(file);
                        if (Intrinsics.areEqual((Object)object62222, (Object)source) || bl) continue;
                        source = "SHA-256 incorrecto para " + (String)object5;
                        throw new IllegalStateException(source.toString());
                    }
                    source = (Iterable)var3_5;
                    Iterator iterator = source.iterator();
                    while (iterator.hasNext()) {
                        object82222 = iterator.next();
                        String name = (String)object82222;
                        File executable = new File(temporary, name);
                        if (executable.isFile() && executable.setExecutable(true, false) && executable.canExecute()) continue;
                        copyOptionArray = "No se pudo habilitar el ejecutable nativo: " + copyOptionArray.getAbsolutePath();
                        throw new IllegalStateException(copyOptionArray.toString());
                    }
                    FilesKt.writeText$default((File)new File(temporary, ".kawaii-runtime-ready"), (String)manifestDigest, null, (int)2, null);
                    try {
                        CopyOption[] copyOptionArray3 = new CopyOption[1];
                        copyOptionArray = copyOptionArray3;
                        copyOptionArray3[0] = StandardCopyOption.ATOMIC_MOVE;
                        Files.move(temporary.toPath(), target.toPath(), copyOptionArray);
                    }
                    catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                        Files.move(temporary.toPath(), target.toPath(), new CopyOption[0]);
                    }
                }
                finally {
                    if (temporary.exists()) {
                        FilesKt.deleteRecursively((File)temporary);
                    }
                }
            }
            catch (Throwable throwable2) {
                try {
                    copyOptionArray = throwable2;
                    throwable = throwable2;
                    throw copyOptionArray;
                }
                catch (Throwable throwable3) {
                    AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
                    throw throwable3;
                }
            }
            AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, null);
        }
        catch (Throwable copyOptionArray4) {
            try {
                copyOptionArray = copyOptionArray4;
                copyOptionArray2 = copyOptionArray4;
                throw copyOptionArray;
            }
            catch (Throwable throwable4) {
                CloseableKt.closeFinally((Closeable)object, (Throwable)copyOptionArray2);
                throw throwable4;
            }
        }
        CloseableKt.closeFinally((Closeable)object, null);
        return target;
    }

    /*
     * Unable to fully structure code
     */
    private final boolean hasEveryManifestFile(File source, File destination) {
        var3_5 = this;
        try {
            $this$useLines_u24default$iv = new File(source, "SHA256SUMS.txt");
            charset$iv = Charsets.UTF_8;
            var5_7 = var3_5;
            var5_7 = new InputStreamReader((InputStream)new FileInputStream((File)var5_7), charset$iv);
            var3_5 = new BufferedReader((Reader)var5_7, 8192);
            var4_6 = null;
            try {
                block9: {
                    var5_7 = (BufferedReader)var3_5;
                    var5_7 = TextStreamsKt.lineSequence((BufferedReader)var5_7);
                    var5_7 = SequencesKt.filter((Sequence)var5_7, (Function1)hasEveryManifestFile.1.1.1.INSTANCE);
                    var5_7 = var5_7.iterator();
                    while (var5_7.hasNext()) {
                        var6_9 = var5_7.next();
                        line = (String)var6_9;
                        v0 = DesktopNativeRuntime.CHECKSUM_LINE.matchEntire((CharSequence)line);
                        if (v0 == null) ** GOTO lbl-1000
                        line = v0;
                        relative = StringsKt.replace$default((String)StringsKt.removePrefix((String)StringsKt.removePrefix((String)((String)v0.getGroupValues().get(2)), (CharSequence)"*"), (CharSequence)"./"), (char)'/', (char)File.separatorChar, (boolean)false, (int)4, null);
                        sourceFile = new File(source, relative);
                        destinationFile = new File(destination, relative);
                        if (sourceFile.isFile() && destinationFile.isFile() && sourceFile.length() == destinationFile.length()) {
                            v1 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v1 = false;
                        }
                        if (v1) continue;
                        v2 = false;
                        break block9;
                    }
                    v2 = true;
                }
                var5_8 = v2;
            }
            catch (Throwable v3) {
                try {
                    var1_1 = v3;
                    var4_6 = v3;
                    throw var1_1;
                }
                catch (Throwable var1_2) {
                    CloseableKt.closeFinally((Closeable)var3_5, (Throwable)var4_6);
                    throw var1_2;
                }
            }
            CloseableKt.closeFinally((Closeable)var3_5, null);
            var1_1 = Result.constructor-impl((Object)var5_8);
        }
        catch (Throwable var1_3) {
            var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_3));
        }
        var3_5 = var1_1;
        var1_1 = Boolean.FALSE;
        return (Boolean)(Result.isFailure-impl((Object)var3_5) != false ? var1_1 : var3_5);
    }

    /*
     * WARNING - void declaration
     */
    private static boolean isMachO(File $this$isMachO) {
        Object object;
        Object object2;
        Throwable throwable;
        block5: {
            $this$isMachO = new FileInputStream((File)$this$isMachO);
            $this$isMachO = new BufferedInputStream((InputStream)$this$isMachO, 8192);
            throwable = null;
            BufferedInputStream input = (BufferedInputStream)$this$isMachO;
            byte[] bytes = new byte[4];
            if (((FilterInputStream)object2).read(bytes) == bytes.length) break block5;
            CloseableKt.closeFinally((Closeable)$this$isMachO, null);
            return false;
        }
        try {
            void var3_4;
            object2 = ArraysKt.joinToString$default((byte[])var3_4, (CharSequence)"", null, null, (int)0, null, DesktopNativeRuntime::isMachO$lambda$0$0, (int)30, null);
        }
        catch (Throwable throwable2) {
            try {
                object2 = throwable2;
                throwable = throwable2;
                throw object2;
            }
            catch (Throwable throwable3) {
                CloseableKt.closeFinally((Closeable)$this$isMachO, (Throwable)throwable);
                throw throwable3;
            }
        }
        CloseableKt.closeFinally((Closeable)$this$isMachO, null);
        Object magic = object2;
        return MACH_O_MAGICS.contains(object);
    }

    /*
     * WARNING - void declaration
     */
    private static String sha256(File $this$sha256) {
        void var1_1;
        Object object;
        Object digest2 = MessageDigest.getInstance("SHA-256");
        object = new FileInputStream((File)object);
        object = new BufferedInputStream((InputStream)object, 8192);
        Throwable throwable = null;
        try {
            int count;
            BufferedInputStream input = (BufferedInputStream)object;
            byte[] buffer = new byte[8192];
            while ((count = input.read(buffer)) >= 0) {
                ((MessageDigest)digest2).update(buffer, 0, count);
            }
        }
        catch (Throwable throwable2) {
            try {
                digest2 = throwable2;
                throwable = throwable2;
                throw digest2;
            }
            catch (Throwable digest2) {
                CloseableKt.closeFinally((Closeable)object, (Throwable)throwable);
                throw digest2;
            }
        }
        CloseableKt.closeFinally((Closeable)object, null);
        byte[] byArray = var1_1.digest();
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"digest(...)");
        return ArraysKt.joinToString$default((byte[])byArray, (CharSequence)"", null, null, (int)0, null, DesktopNativeRuntime::sha256$lambda$1, (int)30, null);
    }

    private static String readTextOrNull(File $this$readTextOrNull) {
        if ($this$readTextOrNull.isFile()) {
            Object object;
            try {
                object = Result.constructor-impl((Object)FilesKt.readText$default((File)object, null, (int)1, null));
            }
            catch (Throwable throwable) {
                object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            }
            return (String)(Result.isFailure-impl((Object)object) ? null : object);
        }
        return null;
    }

    private static File requireExecutable(File $this$requireExecutable) {
        File file;
        if (!((File)$this$requireExecutable).isFile()) {
            $this$requireExecutable = "No existe el binario nativo: " + ((File)$this$requireExecutable).getAbsolutePath();
            throw new IllegalStateException($this$requireExecutable.toString());
        }
        if (!DesktopPlatform.INSTANCE.isWindows() && !((File)$this$requireExecutable).canExecute()) {
            $this$requireExecutable = "El binario no tiene permiso de ejecuci\u00f3n: " + ((File)$this$requireExecutable).getAbsolutePath();
            throw new IllegalStateException($this$requireExecutable.toString());
        }
        return file;
    }

    private static final String platformDirectoryName_delegate$lambda$0() {
        boolean bl = true;
        Object object = null;
        object = CpuArchitecture.Companion;
        String string2 = System.getProperty("os.arch");
        if (string2 == null) {
            string2 = "";
        }
        object = string2;
        CpuArchitecture architecture = CpuArchitecture.Companion.current(string2);
        switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.INSTANCE.getOperatingSystem().ordinal()]) {
            case 1: {
                if (architecture == CpuArchitecture.ARM64) {
                    return "macos-arm64";
                }
                return "macos-x64";
            }
            case 2: {
                if (architecture == CpuArchitecture.X64) {
                    return "windows-x64";
                }
                throw new IllegalStateException("Windows ARM64 todav\u00eda no tiene runtime multimedia soportado".toString());
            }
            case 3: {
                if (object == CpuArchitecture.X64) {
                    return "linux-x64";
                }
                throw new IllegalStateException("Linux ARM64 todav\u00eda no tiene runtime multimedia soportado".toString());
            }
            case 4: {
                throw new IllegalStateException("Sistema Desktop no soportado".toString());
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * Unable to fully structure code
     */
    private static final Payload payload_delegate$lambda$0() {
        block18: {
            block17: {
                block16: {
                    var0 = DesktopNativeRuntime.INSTANCE;
                    var3_2 = var2_1 = CollectionsKt.createListBuilder();
                    var1_3 = System.getProperty("kawaii.native.dir");
                    if (var1_3 != null) {
                        var6_5 = var5_4 = var1_3;
                        if ((var5_4 = StringsKt.isBlank((CharSequence)((CharSequence)var5_4)) == false != false ? var5_4 : null) != null) {
                            var6_5 = var5_4;
                            var3_2.add(new File((String)var6_5));
                        }
                    }
                    if ((var1_3 = System.getProperty("compose.application.resources.dir")) != null) {
                        var6_5 = var5_4 = var1_3;
                        if ((var5_4 = StringsKt.isBlank((CharSequence)((CharSequence)var5_4)) == false != false ? var5_4 : null) != null) {
                            var6_5 = var5_4;
                            var6_5 = new File((String)var6_5);
                            var3_2.add(new File((File)var6_5, DesktopNativeRuntime.getPlatformDirectoryName()));
                            var3_2.add(var6_5);
                        }
                    }
                    var3_2.add(new File("composeApp/native-libs/" + DesktopNativeRuntime.getPlatformDirectoryName()));
                    var3_2.add(new File("native-libs/" + DesktopNativeRuntime.getPlatformDirectoryName()));
                    var4_6 = var2_1 = (HashSet<T>)CollectionsKt.build((List)var2_1);
                    var1_3 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)var2_1, (int)10));
                    var6_5 = var4_6.iterator();
                    while (var6_5.hasNext()) {
                        var7_7 = var6_5.next();
                        var5_4 = (File)var7_7;
                        var2_1 = var1_3;
                        var2_1.add(var5_4.getAbsoluteFile());
                    }
                    var2_1 = (List)var1_3;
                    var4_6 = new HashSet<T>();
                    var1_3 = new ArrayList<E>();
                    var5_4 = var2_1.iterator();
                    while (var5_4.hasNext()) {
                        var6_5 = var5_4.next();
                        var7_7 = (File)var6_5;
                        if (!var4_6.add(var7_7 = var7_7.getPath())) continue;
                        var1_3.add(var6_5);
                    }
                    var1_3 = (List)var1_3;
                    switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.INSTANCE.getOperatingSystem().ordinal()]) {
                        case 1: {
                            v0 = "libmpv.dylib";
                            break;
                        }
                        case 2: {
                            v0 = "libmpv-2.dll";
                            break;
                        }
                        case 3: {
                            v0 = "libmpv.so";
                            break;
                        }
                        case 4: {
                            throw new IllegalStateException("Sistema Desktop no soportado".toString());
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    var2_1 = v0;
                    var3_2 = DesktopPlatform.INSTANCE.isWindows() != false ? "ffmpeg.exe" : "ffmpeg";
                    var4_6 = DesktopPlatform.INSTANCE.isWindows() != false ? "ffprobe.exe" : "ffprobe";
                    var6_5 = (Iterable)var1_3;
                    var5_4 = var6_5.iterator();
                    while (var5_4.hasNext()) {
                        var6_5 = var5_4.next();
                        var7_7 = (File)var6_5;
                        if (!(new File((File)var7_7, (String)var2_1).isFile() != false && new File((File)var7_7, (String)var3_2).isFile() != false && new File((File)var7_7, (String)var4_6).isFile() != false)) continue;
                        v1 = var6_5;
                        break block16;
                    }
                    v1 = null;
                }
                v2 = (File)v1;
                if (v2 == null) {
                    var7_7 = var6_5 = new StringBuilder();
                    var6_5.append("Runtime multimedia incompleto para ");
                    var7_7.append(DesktopNativeRuntime.getPlatformDirectoryName());
                    var7_7.append(". Se requieren: " + (String)var2_1 + ", " + (String)var3_2 + ", " + (String)var4_6);
                    var7_7.append(". Rutas revisadas: ");
                    var7_7.append(CollectionsKt.joinToString$default((Iterable)((Iterable)var1_3), null, null, null, (int)0, null, (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, resolvePayload$lambda$2$0(java.io.File ), (Ljava/io/File;)Ljava/lang/CharSequence;)(), (int)31, null));
                    var6_5 = var6_5.toString();
                    throw new IllegalStateException(var6_5.toString());
                }
                var1_3 = v2;
                if (DesktopPlatform.INSTANCE.isWindows() || new File((File)var1_3, (String)var3_2).canExecute() && new File((File)var1_3, (String)var4_6).canExecute()) break block17;
                var7_7 = System.getProperty("kawaii.native.cache.dir");
                if (var7_7 == null) ** GOTO lbl-1000
                var7_7 = var6_5 = var7_7;
                var5_4 = StringsKt.isBlank((CharSequence)((CharSequence)var6_5)) == false != false ? var6_5 : null;
                if (var5_4 != null) {
                    v3 = new File((String)var5_4);
                } else lbl-1000:
                // 2 sources

                {
                    v3 = new File(DesktopAppDirs.INSTANCE.getAppDir(), "native-runtime");
                }
                var6_5 = v3;
                v4 = new String[2];
                var7_7 = v4;
                v4[0] = var3_2;
                var7_7[1] = var4_6;
                v5 = var0.materializeRuntime$KawaiiAnimesKMP_composeApp((File)var1_3, (File)var6_5, SetsKt.setOf((Object[])var7_7));
                break block18;
            }
            v5 = var1_3;
        }
        var5_4 = v5;
        return new Payload((File)var5_4, new File((File)var5_4, (String)var2_1), DesktopNativeRuntime.requireExecutable(new File((File)var5_4, (String)var3_2)), DesktopNativeRuntime.requireExecutable(new File((File)var5_4, (String)var4_6)));
    }

    private static final CharSequence resolvePayload$lambda$2$0(File it) {
        String string2 = it.getPath();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getPath(...)");
        return string2;
    }

    private static final CharSequence isMachO$lambda$0$0(byte it) {
        byte by;
        String string2 = "%02x";
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = by & 0xFF;
        String string3 = String.format(string2, Arrays.copyOf(objectArray2, objectArray2.length));
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"format(...)");
        return string3;
    }

    private static final CharSequence sha256$lambda$1(byte by) {
        byte by2;
        String string2 = "%02x";
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = by2 & 0xFF;
        String string3 = String.format(string2, Arrays.copyOf(objectArray2, objectArray2.length));
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"format(...)");
        return string3;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$prependPath(DesktopNativeRuntime $this, Map $receiver, String name, String value) {
        String string2;
        String string3;
        void var2_2;
        void v0 = var2_2;
        var2_2 = string3;
        void var1_1 = v0;
        Map map2 = $receiver;
        string3 = File.pathSeparator;
        String string4 = (String)map2.get(var1_1);
        if (string4 == null) {
            string4 = "";
        }
        map2.put(var1_1, StringsKt.isBlank((CharSequence)(string2 = string4)) ? var2_2 : (String)var2_2 + string3 + string2);
    }

    static {
        Object[] objectArray = new String[8];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "feedface";
        objectArray2[1] = "cefaedfe";
        objectArray2[2] = "feedfacf";
        objectArray2[3] = "cffaedfe";
        objectArray2[4] = "cafebabe";
        objectArray2[5] = "bebafeca";
        objectArray2[6] = "cafebabf";
        objectArray2[7] = "bfbafeca";
        MACH_O_MAGICS = SetsKt.setOf((Object[])objectArray2);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$CpuArchitecture;", "", "<init>", "(Ljava/lang/String;I)V", "ARM64", "X64", "Companion", "KawaiiAnimesKMP:composeApp"})
    public static final class CpuArchitecture
    extends Enum<CpuArchitecture> {
        public static final Companion Companion;
        public static final /* enum */ CpuArchitecture ARM64;
        public static final /* enum */ CpuArchitecture X64;
        private static final /* synthetic */ CpuArchitecture[] $VALUES;

        /*
         * WARNING - void declaration
         */
        private CpuArchitecture() {
            void var2_2;
            void var1_1;
        }

        public static CpuArchitecture[] values() {
            return (CpuArchitecture[])$VALUES.clone();
        }

        public static CpuArchitecture valueOf(String value) {
            String string2;
            return Enum.valueOf(CpuArchitecture.class, string2);
        }

        static {
            ARM64 = new CpuArchitecture();
            X64 = new CpuArchitecture();
            CpuArchitecture[] cpuArchitectureArray = new CpuArchitecture[2];
            CpuArchitecture[] cpuArchitectureArray2 = cpuArchitectureArray;
            cpuArchitectureArray[0] = ARM64;
            cpuArchitectureArray2[1] = X64;
            $VALUES = cpuArchitectureArray2;
            EnumEntriesKt.enumEntries((Enum[])cpuArchitectureArray2);
            Companion = new Companion(0);
        }

        @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$CpuArchitecture$Companion;", "", "<init>", "()V", "current", "Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$CpuArchitecture;", "rawArch", "", "KawaiiAnimesKMP:composeApp"})
        public static final class Companion {
            private Companion() {
            }

            public static CpuArchitecture current(String rawArch) {
                String string2;
                Intrinsics.checkNotNullParameter((Object)rawArch, (String)"rawArch");
                String string3 = rawArch;
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue((Object)locale, (String)"ROOT");
                String string4 = string3.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toLowerCase(...)");
                string3 = string4;
                int n = -1;
                switch (string4.hashCode()) {
                    case -1221096139: {
                        if (string3.equals("aarch64")) {
                            n = 1;
                        }
                        break;
                    }
                    case -806050265: {
                        if (string3.equals("x86_64")) {
                            n = 2;
                        }
                        break;
                    }
                    case 93084186: {
                        if (string3.equals("arm64")) {
                            n = 1;
                        }
                        break;
                    }
                    case 117046: {
                        if (string3.equals("x64")) {
                            n = 2;
                        }
                        break;
                    }
                    case 92926582: {
                        if (string3.equals("amd64")) {
                            n = 2;
                        }
                        break;
                    }
                }
                switch (n) {
                    case 1: {
                        return ARM64;
                    }
                    case 2: {
                        return X64;
                    }
                }
                throw new IllegalStateException(("Arquitectura Desktop no soportada: " + string2).toString());
            }

            public /* synthetic */ Companion(byte by) {
                this();
            }
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u00d6\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0012H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00ca\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001e"}, d2={"Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$Payload;", "", "directory", "Ljava/io/File;", "libMpv", "ffmpeg", "ffprobe", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;Ljava/io/File;)V", "getDirectory", "()Ljava/io/File;", "getLibMpv", "getFfmpeg", "getFfprobe", "configureProcessEnvironment", "", "environment", "", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class Payload {
        private final File directory;
        private final File libMpv;
        private final File ffmpeg;
        private final File ffprobe;

        /*
         * WARNING - void declaration
         */
        public Payload(File directory, File libMpv, File ffmpeg, File ffprobe) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)directory, (String)"directory");
            Intrinsics.checkNotNullParameter((Object)libMpv, (String)"libMpv");
            Intrinsics.checkNotNullParameter((Object)ffmpeg, (String)"ffmpeg");
            Intrinsics.checkNotNullParameter((Object)ffprobe, (String)"ffprobe");
            this.directory = var1_1;
            this.libMpv = var2_2;
            this.ffmpeg = var3_3;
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

        /*
         * WARNING - void declaration
         */
        public final void configureProcessEnvironment(Map<String, String> environment) {
            Intrinsics.checkNotNullParameter(environment, (String)"environment");
            String nativePath = this.directory.getAbsolutePath();
            switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.INSTANCE.getOperatingSystem().ordinal()]) {
                case 1: {
                    Intrinsics.checkNotNull((Object)nativePath);
                    DesktopNativeRuntime.access$prependPath(INSTANCE, environment, "DYLD_LIBRARY_PATH", nativePath);
                    return;
                }
                case 2: {
                    Intrinsics.checkNotNull((Object)nativePath);
                    DesktopNativeRuntime.access$prependPath(INSTANCE, environment, "LD_LIBRARY_PATH", nativePath);
                    return;
                }
                case 3: {
                    void var2_2;
                    void var1_1;
                    Intrinsics.checkNotNull((Object)nativePath);
                    DesktopNativeRuntime.access$prependPath(INSTANCE, (Map)var1_1, "PATH", (String)var2_2);
                    return;
                }
                case 4: {
                    return;
                }
            }
            throw new NoWhenBranchMatchedException();
        }

        public final String toString() {
            return "Payload(directory=" + this.directory + ", libMpv=" + this.libMpv + ", ffmpeg=" + this.ffmpeg + ", ffprobe=" + this.ffprobe + ")";
        }

        public final int hashCode() {
            int n = this.directory.hashCode();
            n = n * 31 + this.libMpv.hashCode();
            n = n * 31 + this.ffmpeg.hashCode();
            n = n * 31 + this.ffprobe.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            Payload payload;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payload)) {
                return false;
            }
            payload = payload;
            if (!Intrinsics.areEqual((Object)this.directory, (Object)payload.directory)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.libMpv, (Object)payload.libMpv)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.ffmpeg, (Object)payload.ffmpeg)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.ffprobe, (Object)payload.ffprobe);
        }

        @Metadata(mv={2, 4, 0}, k=3, xi=1328)
        public static final class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] nArray = new int[DesktopOperatingSystem.values().length];
                try {
                    nArray[DesktopOperatingSystem.MACOS.ordinal()] = 1;
                }
                catch (NoSuchFieldError noSuchFieldError) {}
                try {
                    nArray[DesktopOperatingSystem.LINUX.ordinal()] = 2;
                }
                catch (NoSuchFieldError noSuchFieldError) {}
                try {
                    nArray[DesktopOperatingSystem.WINDOWS.ordinal()] = 3;
                }
                catch (NoSuchFieldError noSuchFieldError) {}
                try {
                    nArray[DesktopOperatingSystem.UNKNOWN.ordinal()] = 4;
                }
                catch (NoSuchFieldError noSuchFieldError) {}
                $EnumSwitchMapping$0 = nArray;
            }
        }
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DesktopOperatingSystem.values().length];
            try {
                nArray[DesktopOperatingSystem.MACOS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.WINDOWS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.LINUX.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.UNKNOWN.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

