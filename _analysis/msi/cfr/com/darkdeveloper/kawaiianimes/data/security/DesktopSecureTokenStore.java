/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.datastore.core.DataStore
 *  androidx.datastore.preferences.core.MutablePreferences
 *  androidx.datastore.preferences.core.Preferences
 *  androidx.datastore.preferences.core.Preferences$Key
 *  androidx.datastore.preferences.core.PreferencesKeys
 *  androidx.datastore.preferences.core.PreferencesKt
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  com.sun.jna.Library
 *  com.sun.jna.Native
 *  com.sun.jna.Pointer
 *  com.sun.jna.platform.win32.Crypt32Util
 *  com.sun.jna.ptr.IntByReference
 *  com.sun.jna.ptr.PointerByReference
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.io.CloseableKt
 *  kotlin.io.FilesKt
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.SupervisorKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.data.security;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore;
import com.darkdeveloper.kawaiianimes.data.security.LinuxSecureStorageStatus;
import com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Crypt32Util;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.nio.charset.Charset;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 [2\u00020\u0001:\u0005[\\]^_B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010/J\u0010\u00100\u001a\u0004\u0018\u00010\bH\u0096@\u00a2\u0006\u0002\u00101J\u000e\u00102\u001a\u00020-H\u0096@\u00a2\u0006\u0002\u00101J\u001e\u00103\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u00106J\u0018\u00107\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010/J\u0016\u00108\u001a\u00020-2\u0006\u00104\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010/J\u0018\u00109\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0002J\u0012\u0010:\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\bH\u0002J\u0018\u0010;\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0002J\u0018\u0010<\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0002J\u0012\u0010=\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010>\u001a\u00020-2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010?\u001a\u00020\u00062\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010@\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010A\u001a\u00020-2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010B\u001a\u00020-2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010C\u001a\u00020\u00062\u0006\u00104\u001a\u00020\bH\u0002J\u0018\u0010D\u001a\u00020-2\u0006\u0010E\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\u001dH\u0002J\b\u0010G\u001a\u00020-H\u0002J\b\u0010H\u001a\u00020\u001dH\u0002J\u0018\u0010I\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0002J\u0012\u0010J\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010K\u001a\u00020\u00062\u0006\u00104\u001a\u00020\bH\u0002J\u0018\u0010L\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0002J\u0012\u0010M\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010N\u001a\u00020-2\u0006\u00104\u001a\u00020\bH\u0002J\u0018\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020RH\u0002J\u0018\u0010T\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0002J\u0012\u0010U\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\bH\u0002J\"\u0010V\u001a\u00020W2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\b0Y2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\bH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000RN\u0010\u001a\u001aB\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\b0\b\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001d0\u001d \u001c* \u0012\f\u0012\n \u001c*\u0004\u0018\u00010\b0\b\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001d0\u001d\u0018\u00010\u001b0\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u001d8F\u00a2\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b*\u0010+\u00ca\u0001\f\ba\u0012\b\bb\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006`"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore;", "Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "appDirectory", "Ljava/io/File;", "secretToolExecutable", "", "operatingSystem", "Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "processTimeoutMillis", "", "<init>", "(Landroidx/datastore/core/DataStore;Ljava/io/File;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;J)V", "log", "Lco/touchlab/kermit/Logger;", "lock", "", "memoryCache", "", "serviceName", "fallbackWarningLogged", "Ljava/util/concurrent/atomic/AtomicBoolean;", "backgroundScope", "Lkotlinx/coroutines/CoroutineScope;", "migrationsInProgress", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "", "secretToolInstalled", "_linuxStorageStatus", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/security/LinuxSecureStorageStatus;", "linuxStorageStatus", "Lkotlinx/coroutines/flow/StateFlow;", "getLinuxStorageStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "shouldSuggestSecretToolInstallation", "getShouldSuggestSecretToolInstallation", "()Z", "localFallbackDirectory", "getLocalFallbackDirectory", "()Ljava/io/File;", "saveToken", "", "token", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearToken", "saveSecret", "key", "value", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSecret", "clearSecret", "saveWithLinuxFallback", "readWithLinuxFallback", "migrateLocalFallbackInBackground", "writeLocalFallback", "readLocalFallback", "clearLocalFallback", "deletionMarkerFile", "hasDeletionMarker", "writeDeletionMarker", "clearDeletionMarker", "localFallbackFile", "applyOwnerOnlyPermissions", "file", "isDirectory", "logFallbackUsage", "isSecretToolAvailable", "saveWithDpapi", "readWithDpapi", "dpapiFile", "saveWithMacKeychain", "readWithMacKeychain", "clearMacKeychain", "findMacKeychainItem", "Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacKeychainItem;", "service", "", "account", "saveWithSecretService", "readWithSecretService", "runProcess", "Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$ProcessResult;", "args", "", "stdin", "Companion", "ProcessResult", "MacKeychainItem", "MacSecurityLibrary", "MacSecurity", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDesktopSecureTokenStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSecureTokenStore.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,576:1\n1#2:577\n102#3,2:578\n104#3:589\n133#3,2:590\n135#3:601\n133#3,2:602\n135#3:613\n31#4,9:580\n31#4,9:592\n31#4,9:604\n1578#5,2:614\n*S KotlinDebug\n*F\n+ 1 DesktopSecureTokenStore.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore\n*L\n111#1:578,2\n111#1:589\n219#1:590,2\n219#1:601\n355#1:602,2\n355#1:613\n111#1:580,9\n219#1:592,9\n355#1:604,9\n374#1:614,2\n*E\n"})
public final class DesktopSecureTokenStore
implements SecureTokenStore {
    private static Companion Companion;
    private final DataStore<Preferences> dataStore;
    private final File appDirectory;
    private final String secretToolExecutable;
    private final DesktopOperatingSystem operatingSystem;
    private final long processTimeoutMillis;
    private final Logger log;
    private final Object lock;
    private final Map<String, String> memoryCache;
    private final String serviceName;
    private final AtomicBoolean fallbackWarningLogged;
    private final CoroutineScope backgroundScope;
    private final ConcurrentHashMap.KeySetView<String, Boolean> migrationsInProgress;
    private final boolean secretToolInstalled;
    private final MutableStateFlow<LinuxSecureStorageStatus> _linuxStorageStatus;
    private final StateFlow<LinuxSecureStorageStatus> linuxStorageStatus;
    @JvmField
    private static int $stable;
    private static final String TOKEN_SECRET = "session_token";
    private static final Preferences.Key<String> LEGACY_TOKEN;
    private static final long PROCESS_TIMEOUT_MILLIS = 500L;
    private static final int ERR_SEC_SUCCESS = 0;
    private static final int ERR_SEC_ITEM_NOT_FOUND = -25300;

    /*
     * Unable to fully structure code
     */
    private DesktopSecureTokenStore(DataStore<Preferences> dataStore, File appDirectory, String secretToolExecutable, DesktopOperatingSystem operatingSystem, long processTimeoutMillis) {
        block5: {
            block6: {
                Intrinsics.checkNotNullParameter(dataStore, (String)"dataStore");
                Intrinsics.checkNotNullParameter((Object)appDirectory, (String)"appDirectory");
                Intrinsics.checkNotNullParameter((Object)secretToolExecutable, (String)"secretToolExecutable");
                Intrinsics.checkNotNullParameter((Object)operatingSystem, (String)"operatingSystem");
                super();
                this.dataStore = var1_1;
                this.appDirectory = var2_2;
                this.secretToolExecutable = var3_3;
                this.operatingSystem = operatingSystem;
                this.processTimeoutMillis = processTimeoutMillis;
                this.log = Logger.Companion.withTag("SecureStore:Desktop");
                this.lock = new Object();
                this.memoryCache = new LinkedHashMap<K, V>();
                this.serviceName = "com.darkdeveloper.kawaiianimes." + this.appDirectory.getName();
                this.fallbackWarningLogged = new AtomicBoolean(false);
                this.backgroundScope = CoroutineScopeKt.CoroutineScope((CoroutineContext)SupervisorKt.SupervisorJob$default(null, (int)1, null).plus((CoroutineContext)Dispatchers.getIO()));
                this.migrationsInProgress = ConcurrentHashMap.newKeySet();
                if (this.operatingSystem != DesktopOperatingSystem.LINUX) ** GOTO lbl-1000
                var1_1 = this;
                var2_2 = new File(var1_1.secretToolExecutable);
                if (!var2_2.isAbsolute() && !StringsKt.contains$default((CharSequence)var1_1.secretToolExecutable, (char)File.separatorChar, (boolean)false, (int)2, null)) break block6;
                v0 = var2_2.isFile() && var2_2.canExecute();
                break block5;
            }
            var2_2 = System.getenv("PATH");
            if (var2_2 == null) ** GOTO lbl-1000
            v1 = (CharSequence)var2_2;
            v2 = new char[1];
            var2_2 = v2;
            v2[0] = File.pathSeparatorChar;
            if ((var2_2 = StringsKt.split$default((CharSequence)v1, (char[])var2_2, (boolean)false, (int)0, (int)6, null)) != null && (var2_2 = CollectionsKt.asSequence((Iterable)((Iterable)var2_2))) != null && (var2_2 = SequencesKt.filter((Sequence)var2_2, (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, isSecretToolAvailable$lambda$0(java.lang.String ), (Ljava/lang/String;)Ljava/lang/Boolean;)())) != null && (var1_1 = SequencesKt.map((Sequence)var2_2, (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, isSecretToolAvailable$lambda$1(com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore java.lang.String ), (Ljava/lang/String;)Ljava/io/File;)((DesktopSecureTokenStore)var1_1))) != null) {
                var1_1 = var1_1.iterator();
                while (var1_1.hasNext()) {
                    var2_2 = var1_1.next();
                    if (!((var2_2 = (File)var2_2).isFile() != false && var2_2.canExecute() != false)) continue;
                    v0 = true;
                    break block5;
                }
                v0 = false;
            } else lbl-1000:
            // 2 sources

            {
                v0 = false;
            }
        }
        if (v0) {
            v3 = true;
        } else lbl-1000:
        // 2 sources

        {
            v3 = this.secretToolInstalled = false;
        }
        this._linuxStorageStatus = StateFlowKt.MutableStateFlow((Object)(this.operatingSystem != DesktopOperatingSystem.LINUX ? LinuxSecureStorageStatus.NOT_APPLICABLE : (this.secretToolInstalled == false ? LinuxSecureStorageStatus.TOOL_MISSING : LinuxSecureStorageStatus.CHECKING)));
        this.linuxStorageStatus = FlowKt.asStateFlow(this._linuxStorageStatus);
    }

    public /* synthetic */ DesktopSecureTokenStore(DataStore dataStore, File file, String string2, DesktopOperatingSystem desktopOperatingSystem, long l, int n) {
        file = DesktopAppDirs.INSTANCE.getAppDir();
        string2 = "secret-tool";
        desktopOperatingSystem = DesktopPlatform.INSTANCE.getOperatingSystem();
        this((DataStore<Preferences>)dataStore, file, string2, desktopOperatingSystem, 500L);
    }

    private StateFlow<LinuxSecureStorageStatus> getLinuxStorageStatus() {
        return this.linuxStorageStatus;
    }

    private boolean getShouldSuggestSecretToolInstallation() {
        return this.operatingSystem == DesktopOperatingSystem.LINUX && !this.secretToolInstalled;
    }

    private File getLocalFallbackDirectory() {
        return new File(this.appDirectory, "secure/local-fallback");
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     * WARNING - void declaration
     */
    @Override
    public final Object saveToken$176a1fff(String token, ContinuationImpl $completion) {
        void var2_2;
        void var1_1;
        Object object = this.saveSecret(TOKEN_SECRET, (String)var1_1, (Continuation<? super Unit>)var2_2);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object getToken(Continuation<? super String> $completion) {
        if (!($completion /* !! */  instanceof getToken.1)) ** GOTO lbl-1000
        var3_2 = $completion /* !! */ ;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion /* !! */ ){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ DesktopSecureTokenStore this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getToken((Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.getSecret$176a1fff("session_token", $continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                v1 = (String)v0;
                if (v1 != null) {
                    $completion /* !! */  = v1;
                    return v1;
                }
                $continuation.label = 2;
                v2 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                if (v2 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl32:
                // 2 sources

                v3 = (String)((Preferences)v2).get(DesktopSecureTokenStore.LEGACY_TOKEN);
                if (v3 == null) {
                    return null;
                }
                legacy = v3;
                $continuation.L$0 = legacy;
                $continuation.label = 3;
                if (this.saveSecret("session_token", legacy, (Continuation<? super Unit>)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl44
            }
            case 3: {
                legacy = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl44:
                // 2 sources

                $continuation.L$0 = legacy;
                $continuation.label = 4;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        mutablePreferences.remove(DesktopSecureTokenStore.access$getLEGACY_TOKEN$cp());
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        getToken.3 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl52
            }
            case 4: {
                legacy = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl52:
                // 2 sources

                $this$iv = this.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Info;
                var2_3.getConfig().getMinSeverity().compareTo((Enum)var3_2);
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object clearToken(Continuation<? super Unit> $completion) {
        if (!($completion instanceof clearToken.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ DesktopSecureTokenStore this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.clearToken((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                if (this.clearSecret$176a1fff("session_token", $continuation) == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl18
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
lbl18:
                // 2 sources

                var2_2.label = 2;
                if (PreferencesKt.edit(this.dataStore, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    {
                        void var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        mutablePreferences.remove(DesktopSecureTokenStore.access$getLEGACY_TOKEN$cp());
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        clearToken.2 var2_2;
                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                        v0.L$0 = var1_1;
                        return (Continuation)var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(MutablePreferences p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)var2_2) == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl24
            }
            case 2: {
                ResultKt.throwOnFailure((Object)var1_1);
lbl24:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object saveSecret(String key, String value, Continuation<? super Unit> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        Object object = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, (String)var2_2, null){
            private int label;
            private /* synthetic */ DesktopSecureTokenStore this$0;
            private /* synthetic */ String $key;
            private /* synthetic */ String $value;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$key = var2_2;
                this.$value = var3_3;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object $result) {
                Object object;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)object);
                switch (saveSecret.WhenMappings.$EnumSwitchMapping$0[DesktopSecureTokenStore.access$getOperatingSystem$p(this.this$0).ordinal()]) {
                    case 1: {
                        DesktopSecureTokenStore.access$saveWithDpapi(this.this$0, this.$key, this.$value);
                        break;
                    }
                    case 2: {
                        DesktopSecureTokenStore.access$saveWithMacKeychain(this.this$0, this.$key, this.$value);
                        break;
                    }
                    case 3: 
                    case 4: {
                        DesktopSecureTokenStore.access$saveWithLinuxFallback(this.this$0, this.$key, this.$value);
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                object = DesktopSecureTokenStore.access$getLock$p(this.this$0);
                DesktopSecureTokenStore desktopSecureTokenStore = this.this$0;
                String string2 = this.$key;
                String string3 = this.$value;
                synchronized (object) {
                    DesktopSecureTokenStore.access$getMemoryCache$p(desktopSecureTokenStore).put(string2, string3);
                }
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var3_3);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     * WARNING - void declaration
     */
    @Override
    public final Object getSecret$176a1fff(String key, ContinuationImpl $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super String>, Object>(this, (String)var1_1, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ DesktopSecureTokenStore this$0;
            private /* synthetic */ String $key;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$key = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                String stored;
                Object object;
                CoroutineScope cfr_ignored_0 = (CoroutineScope)this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                Object object2 = DesktopSecureTokenStore.access$getLock$p(this.this$0);
                Object object3 = this.this$0;
                Object object4 = this.$key;
                synchronized (object2) {
                    $result = (String)DesktopSecureTokenStore.access$getMemoryCache$p((DesktopSecureTokenStore)object3).get(object4);
                    // MONITOREXIT @DISABLED, blocks:[0, 3] lbl13 : MonitorExitStatement: MONITOREXIT : var2_2
                    object = $result;
                }
                if (object != null) {
                    object3 = object;
                    return object;
                }
                if ((switch (getSecret.WhenMappings.$EnumSwitchMapping$0[DesktopSecureTokenStore.access$getOperatingSystem$p(this.this$0).ordinal()]) {
                    case 3, 4 -> DesktopSecureTokenStore.access$readWithLinuxFallback(this.this$0, this.$key);
                    default -> {
                        object2 = this.this$0;
                        $result = this.$key;
                        try {
                            String v2 = switch (getSecret.WhenMappings.$EnumSwitchMapping$0[DesktopSecureTokenStore.access$getOperatingSystem$p((DesktopSecureTokenStore)object2).ordinal()]) {
                                case 1 -> DesktopSecureTokenStore.access$readWithDpapi((DesktopSecureTokenStore)object2, (String)$result);
                                case 2 -> DesktopSecureTokenStore.access$readWithMacKeychain((DesktopSecureTokenStore)object2, (String)$result);
                                case 3, 4 -> null;
                                default -> throw new NoWhenBranchMatchedException();
                            };
                            object3 = Result.constructor-impl((Object)v2);
                        }
                        catch (Throwable var3_5) {
                            object3 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var3_5));
                        }
                        object4 = object3;
                        object2 = this.this$0;
                        $result = this.$key;
                        Throwable v3 = Result.exceptionOrNull-impl((Object)object4);
                        if (v3 != null) {
                            Throwable error = v3;
                            error = v3;
                            Logger $this$iv = DesktopSecureTokenStore.access$getLog$p((DesktopSecureTokenStore)object2);
                            $this$iv.getTag();
                            $this$iv = (BaseLogger)$this$iv;
                            Severity severity$iv$iv = Severity.Warn;
                            if (object2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "No se pudo leer '" + (String)$result + "' del almac\u00e9n seguro: " + ((Throwable)object3).getMessage();
                            }
                        }
                        yield stored = (String)(Result.isFailure-impl((Object)object4) ? null : object4);
                    }
                }) != null) {
                    object2 = DesktopSecureTokenStore.access$getLock$p(this.this$0);
                    object3 = this.this$0;
                    object4 = this.$key;
                    synchronized (object2) {
                        DesktopSecureTokenStore.access$getMemoryCache$p((DesktopSecureTokenStore)object3).put(object4, stored);
                    }
                }
                return var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                getSecret.2 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super String> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var2_2);
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     * WARNING - void declaration
     */
    @Override
    public final Object clearSecret$176a1fff(String key, ContinuationImpl $completion) {
        void var2_2;
        void var1_1;
        Object object = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, null){
            private int label;
            private /* synthetic */ DesktopSecureTokenStore this$0;
            private /* synthetic */ String $key;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$key = var2_2;
                super(2, (Continuation)var3_3);
            }

            public final Object invokeSuspend(Object $result) {
                Object object;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)object);
                object = DesktopSecureTokenStore.access$getLock$p(this.this$0);
                DesktopSecureTokenStore desktopSecureTokenStore = this.this$0;
                String string2 = this.$key;
                synchronized (object) {
                    String cfr_ignored_0 = (String)DesktopSecureTokenStore.access$getMemoryCache$p(desktopSecureTokenStore).remove(string2);
                }
                switch (clearSecret.WhenMappings.$EnumSwitchMapping$0[DesktopSecureTokenStore.access$getOperatingSystem$p(this.this$0).ordinal()]) {
                    case 1: {
                        File file = DesktopSecureTokenStore.access$dpapiFile(this.this$0, this.$key);
                        if (!file.exists() || ((File)((Object)string2)).delete()) break;
                        object = "DPAPI no pudo eliminar el secreto";
                        throw new IllegalStateException(object.toString());
                    }
                    case 2: {
                        DesktopSecureTokenStore.access$clearMacKeychain(this.this$0, this.$key);
                        break;
                    }
                    case 3: 
                    case 4: {
                        DesktopSecureTokenStore.access$writeDeletionMarker(this.this$0, this.$key);
                        DesktopSecureTokenStore.access$clearLocalFallback(this.this$0, this.$key);
                        if (!DesktopSecureTokenStore.access$getSecretToolInstalled$p(this.this$0)) break;
                        BuildersKt.launch$default((CoroutineScope)DesktopSecureTokenStore.access$getBackgroundScope$p(this.this$0), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, this.$key, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ DesktopSecureTokenStore this$0;
                            private /* synthetic */ String $key;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$key = var2_2;
                                super(2, (Continuation)var3_3);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result22) {
                                block5: {
                                    Object $result22;
                                    Object result2;
                                    CoroutineScope cfr_ignored_0 = (CoroutineScope)this.L$0;
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    ResultKt.throwOnFailure((Object)$result22);
                                    DesktopSecureTokenStore desktopSecureTokenStore = this.this$0;
                                    String string2 = this.$key;
                                    try {
                                        String[] stringArray = new String[6];
                                        $result22 = stringArray;
                                        stringArray[0] = DesktopSecureTokenStore.access$getSecretToolExecutable$p(desktopSecureTokenStore);
                                        $result22[1] = "clear";
                                        $result22[2] = "service";
                                        $result22[3] = DesktopSecureTokenStore.access$getServiceName$p(desktopSecureTokenStore);
                                        $result22[4] = "account";
                                        $result22[5] = string2;
                                        result2 = DesktopSecureTokenStore.runProcess$default$315024e9(desktopSecureTokenStore, CollectionsKt.listOf((Object[])$result22), null, 2);
                                        if (!(((ProcessResult)result2).getExitCode() == 0)) {
                                            $result22 = "Secret Service rechaz\u00f3 la eliminaci\u00f3n (" + ((ProcessResult)result2).getExitCode() + ")";
                                            throw new IllegalStateException($result22.toString());
                                        }
                                        $result22 = Result.constructor-impl((Object)Unit.INSTANCE);
                                    }
                                    catch (Throwable $result22) {
                                        $result22 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$result22));
                                    }
                                    result2 = this.this$0;
                                    if (Result.isSuccess-impl((Object)$result22)) {
                                        Unit cfr_ignored_1 = (Unit)$result22;
                                        DesktopSecureTokenStore.access$get_linuxStorageStatus$p((DesktopSecureTokenStore)result2).setValue((Object)((Object)LinuxSecureStorageStatus.KEYRING_AVAILABLE));
                                    }
                                    result2 = this.this$0;
                                    string2 = this.$key;
                                    Throwable throwable = Result.exceptionOrNull-impl((Object)$result22);
                                    if (throwable == null) break block5;
                                    Throwable error = throwable;
                                    error = throwable;
                                    DesktopSecureTokenStore.access$get_linuxStorageStatus$p((DesktopSecureTokenStore)result2).setValue((Object)((Object)LinuxSecureStorageStatus.USING_LOCAL_FALLBACK));
                                    Logger $this$iv = DesktopSecureTokenStore.access$getLog$p((DesktopSecureTokenStore)result2);
                                    $this$iv.getTag();
                                    $this$iv = (BaseLogger)$this$iv;
                                    Severity severity$iv$iv = Severity.Warn;
                                    if (desktopSecureTokenStore.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                        void var1_1;
                                        String cfr_ignored_2 = "No se pudo eliminar '" + string2 + "' de Secret Service: " + var1_1.getMessage();
                                    }
                                }
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                clearSecret.3 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var2_2;
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var2_2);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private final void saveWithLinuxFallback(String key, String value) {
        Object object = this.lock;
        synchronized (object) {
            Object object2;
            String string2 = value;
            CopyOption[] copyOptionArray = key;
            DesktopSecureTokenStore desktopSecureTokenStore = this;
            Object object3 = desktopSecureTokenStore.getLocalFallbackDirectory().toPath();
            Files.createDirectories((Path)object3, new FileAttribute[0]);
            File file = object3.toFile();
            Intrinsics.checkNotNullExpressionValue((Object)file, (String)"toFile(...)");
            desktopSecureTokenStore.applyOwnerOnlyPermissions(file, true);
            try {
                FileAttribute[] fileAttributeArray = new FileAttribute[1];
                object2 = fileAttributeArray;
                fileAttributeArray[0] = PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------"));
                object2 = Files.createTempFile((Path)object3, ".secret-", ".tmp", object2);
            }
            catch (UnsupportedOperationException unsupportedOperationException) {
                object2 = Files.createTempFile((Path)object3, ".secret-", ".tmp", new FileAttribute[0]);
            }
            object3 = object2;
            try {
                File file2 = object3.toFile();
                Intrinsics.checkNotNullExpressionValue((Object)file2, (String)"toFile(...)");
                desktopSecureTokenStore.applyOwnerOnlyPermissions(file2, false);
                OpenOption[] openOptionArray = new OpenOption[2];
                object2 = openOptionArray;
                openOptionArray[0] = StandardOpenOption.TRUNCATE_EXISTING;
                object2[1] = StandardOpenOption.WRITE;
                Files.write((Path)object3, StringsKt.encodeToByteArray((String)string2), (OpenOption[])object2);
                object2 = desktopSecureTokenStore.localFallbackFile((String)copyOptionArray).toPath();
                try {
                    CopyOption[] copyOptionArray2 = new CopyOption[2];
                    copyOptionArray = copyOptionArray2;
                    copyOptionArray2[0] = StandardCopyOption.REPLACE_EXISTING;
                    copyOptionArray[1] = StandardCopyOption.ATOMIC_MOVE;
                    Files.move((Path)object3, (Path)object2, copyOptionArray);
                }
                catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                    CopyOption[] copyOptionArray3 = new CopyOption[1];
                    copyOptionArray = copyOptionArray3;
                    copyOptionArray3[0] = StandardCopyOption.REPLACE_EXISTING;
                    Files.move((Path)object3, (Path)object2, copyOptionArray);
                }
                File file3 = object2.toFile();
                Intrinsics.checkNotNullExpressionValue((Object)file3, (String)"toFile(...)");
                desktopSecureTokenStore.applyOwnerOnlyPermissions(file3, false);
            }
            finally {
                Files.deleteIfExists((Path)object3);
            }
            copyOptionArray = key;
            desktopSecureTokenStore = this;
            Files.deleteIfExists(desktopSecureTokenStore.deletionMarkerFile((String)copyOptionArray).toPath());
        }
        if (this.secretToolInstalled) {
            void var2_3;
            void var1_1;
            this.migrateLocalFallbackInBackground((String)var1_1, (String)var2_3);
            return;
        }
        this._linuxStorageStatus.setValue((Object)LinuxSecureStorageStatus.TOOL_MISSING);
        this.logFallbackUsage();
    }

    /*
     * WARNING - void declaration
     */
    private final String readWithLinuxFallback(String key) {
        Object object;
        block12: {
            String string2;
            object = this;
            Object object2 = key;
            if (((DesktopSecureTokenStore)object).deletionMarkerFile((String)object2).isFile()) {
                return null;
            }
            object2 = this.lock;
            synchronized (object2) {
                string2 = this.readLocalFallback(key);
            }
            String fallback = string2;
            if (fallback != null) {
                if (this.secretToolInstalled) {
                    this.migrateLocalFallbackInBackground(key, fallback);
                } else {
                    this.logFallbackUsage();
                }
                return object;
            }
            if (!this.secretToolInstalled) {
                return null;
            }
            object = this;
            try {
                object2 = object;
                object2 = Result.constructor-impl((Object)((DesktopSecureTokenStore)object2).readWithSecretService(key));
            }
            catch (Throwable throwable) {
                object2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            }
            object = object2;
            if (Result.isSuccess-impl((Object)object)) {
                String cfr_ignored_0 = (String)object;
                this._linuxStorageStatus.setValue((Object)LinuxSecureStorageStatus.KEYRING_AVAILABLE);
            }
            Throwable throwable = Result.exceptionOrNull-impl((Object)object);
            if (throwable == null) break block12;
            object2 = throwable;
            Throwable error = throwable;
            this._linuxStorageStatus.setValue((Object)LinuxSecureStorageStatus.USING_LOCAL_FALLBACK);
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            if (object2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                void var1_1;
                String cfr_ignored_1 = "Secret Service no pudo leer '" + (String)var1_1 + "': " + error.getMessage();
            }
            this.logFallbackUsage();
        }
        return (String)(Result.isFailure-impl((Object)object) ? null : object);
    }

    /*
     * WARNING - void declaration
     */
    private final void migrateLocalFallbackInBackground(String key, String value) {
        void var2_2;
        void var1_1;
        if (!this.migrationsInProgress.add(key)) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)this.backgroundScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, (String)var2_2, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ DesktopSecureTokenStore this$0;
            private /* synthetic */ String $key;
            private /* synthetic */ String $value;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$key = var2_2;
                this.$value = var3_3;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                Object severity$iv$iv2;
                Logger $this$iv;
                CoroutineScope cfr_ignored_0 = (CoroutineScope)this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                DesktopSecureTokenStore desktopSecureTokenStore = this.this$0;
                String string2 = this.$key;
                $result = this.$value;
                try {
                    void this_$iv$iv;
                    String currentFallback;
                    DesktopSecureTokenStore.access$saveWithSecretService(desktopSecureTokenStore, string2, (String)$result);
                    Object stored = DesktopSecureTokenStore.access$readWithSecretService(desktopSecureTokenStore, string2);
                    if (!(stored != null && MessageDigest.isEqual(StringsKt.encodeToByteArray((String)stored), StringsKt.encodeToByteArray((String)$result)))) {
                        stored = "Secret Service no confirm\u00f3 el secreto migrado";
                        throw new IllegalStateException(stored.toString());
                    }
                    stored = DesktopSecureTokenStore.access$getLock$p(desktopSecureTokenStore);
                    synchronized (stored) {
                        currentFallback = DesktopSecureTokenStore.access$readLocalFallback(desktopSecureTokenStore, string2);
                        if (currentFallback != null && MessageDigest.isEqual(StringsKt.encodeToByteArray((String)currentFallback), StringsKt.encodeToByteArray((String)$result))) {
                            DesktopSecureTokenStore.access$clearLocalFallback(desktopSecureTokenStore, string2);
                        }
                    }
                    DesktopSecureTokenStore.access$get_linuxStorageStatus$p(desktopSecureTokenStore).setValue((Object)((Object)LinuxSecureStorageStatus.KEYRING_AVAILABLE));
                    $this$iv = DesktopSecureTokenStore.access$getLog$p(desktopSecureTokenStore);
                    $this$iv.getTag();
                    currentFallback = (BaseLogger)$this$iv;
                    severity$iv$iv2 = Severity.Info;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2) <= 0) {
                        String cfr_ignored_1 = "'" + string2 + "' migrado y verificado en Secret Service";
                    }
                    severity$iv$iv2 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable severity$iv$iv2) {
                    severity$iv$iv2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)severity$iv$iv2));
                }
                desktopSecureTokenStore = this.this$0;
                string2 = this.$key;
                Throwable throwable = Result.exceptionOrNull-impl((Object)severity$iv$iv2);
                if (throwable != null) {
                    void this_$iv$iv;
                    Throwable error = throwable;
                    error = throwable;
                    DesktopSecureTokenStore.access$get_linuxStorageStatus$p(desktopSecureTokenStore).setValue((Object)((Object)LinuxSecureStorageStatus.USING_LOCAL_FALLBACK));
                    $this$iv = DesktopSecureTokenStore.access$getLog$p(desktopSecureTokenStore);
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    Severity severity$iv$iv3 = Severity.Warn;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv3) <= 0) {
                        void var1_1;
                        String cfr_ignored_2 = "No se pudo migrar '" + string2 + "' a Secret Service: " + var1_1.getMessage();
                    }
                    DesktopSecureTokenStore.access$logFallbackUsage(desktopSecureTokenStore);
                }
                DesktopSecureTokenStore.access$getMigrationsInProgress$p(this.this$0).remove(this.$key);
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                migrateLocalFallbackInBackground.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    private final void writeLocalFallback(String key, String value) {
        Object object;
        Path directory = this.getLocalFallbackDirectory().toPath();
        Files.createDirectories(directory, new FileAttribute[0]);
        File file = directory.toFile();
        Intrinsics.checkNotNullExpressionValue((Object)file, (String)"toFile(...)");
        this.applyOwnerOnlyPermissions(file, true);
        try {
            FileAttribute[] fileAttributeArray = new FileAttribute[1];
            object = fileAttributeArray;
            fileAttributeArray[0] = PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------"));
            object = Files.createTempFile(directory, ".secret-", ".tmp", object);
        }
        catch (UnsupportedOperationException unsupportedOperationException) {
            object = Files.createTempFile(directory, ".secret-", ".tmp", new FileAttribute[0]);
        }
        FileAttribute[] temporary = object;
        try {
            CopyOption[] copyOptionArray;
            void var2_2;
            File file2 = temporary.toFile();
            Intrinsics.checkNotNullExpressionValue((Object)file2, (String)"toFile(...)");
            this.applyOwnerOnlyPermissions(file2, false);
            OpenOption[] openOptionArray = new OpenOption[2];
            object = openOptionArray;
            openOptionArray[0] = StandardOpenOption.TRUNCATE_EXISTING;
            object[1] = StandardOpenOption.WRITE;
            Files.write((Path)temporary, StringsKt.encodeToByteArray((String)var2_2), (OpenOption[])object);
            Path target = this.localFallbackFile((String)copyOptionArray).toPath();
            try {
                CopyOption[] copyOptionArray2 = new CopyOption[2];
                copyOptionArray = copyOptionArray2;
                copyOptionArray2[0] = StandardCopyOption.REPLACE_EXISTING;
                copyOptionArray[1] = StandardCopyOption.ATOMIC_MOVE;
                Files.move((Path)temporary, target, copyOptionArray);
            }
            catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                CopyOption[] copyOptionArray3 = new CopyOption[1];
                copyOptionArray = copyOptionArray3;
                copyOptionArray3[0] = StandardCopyOption.REPLACE_EXISTING;
                Files.move((Path)temporary, target, copyOptionArray);
            }
            File file3 = target.toFile();
            Intrinsics.checkNotNullExpressionValue((Object)file3, (String)"toFile(...)");
            this.applyOwnerOnlyPermissions(file3, false);
        }
        catch (Throwable throwable) {
            void var3_3;
            Files.deleteIfExists((Path)var3_3);
            throw throwable;
        }
        Files.deleteIfExists((Path)temporary);
    }

    /*
     * WARNING - void declaration
     */
    private final String readLocalFallback(String key) {
        void var1_1;
        File file = this.localFallbackFile(key);
        if (!file.isFile()) {
            return null;
        }
        this.applyOwnerOnlyPermissions(file, false);
        return FilesKt.readText((File)var1_1, (Charset)Charsets.UTF_8);
    }

    /*
     * WARNING - void declaration
     */
    private final void clearLocalFallback(String key) {
        void var1_1;
        Files.deleteIfExists(this.localFallbackFile((String)var1_1).toPath());
    }

    /*
     * WARNING - void declaration
     */
    private final File deletionMarkerFile(String key) {
        void var1_1;
        return new File(this.getLocalFallbackDirectory(), FilesKt.getNameWithoutExtension((File)this.localFallbackFile((String)var1_1)) + ".deleted");
    }

    /*
     * WARNING - void declaration
     */
    private final boolean hasDeletionMarker(String key) {
        void var1_1;
        return this.deletionMarkerFile((String)var1_1).isFile();
    }

    /*
     * WARNING - void declaration
     */
    private final void writeDeletionMarker(String key) {
        void var1_1;
        void directory;
        File file;
        File file2 = file = this.getLocalFallbackDirectory();
        file.mkdirs();
        this.applyOwnerOnlyPermissions((File)directory, true);
        File marker = this.deletionMarkerFile((String)var1_1);
        FilesKt.writeText((File)marker, (String)"deleted", (Charset)Charsets.UTF_8);
        this.applyOwnerOnlyPermissions(file, false);
    }

    /*
     * WARNING - void declaration
     */
    private final void clearDeletionMarker(String key) {
        void var1_1;
        Files.deleteIfExists(this.deletionMarkerFile((String)var1_1).toPath());
    }

    /*
     * WARNING - void declaration
     */
    private final File localFallbackFile(String key) {
        void var1_1;
        byte[] byArray = MessageDigest.getInstance("SHA-256").digest(StringsKt.encodeToByteArray((String)key));
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"digest(...)");
        String digest = ArraysKt.joinToString$default((byte[])byArray, (CharSequence)"", null, null, (int)0, null, DesktopSecureTokenStore::localFallbackFile$lambda$0, (int)30, null);
        return new File(this.getLocalFallbackDirectory(), (String)var1_1 + ".secret");
    }

    /*
     * WARNING - void declaration
     */
    private final void applyOwnerOnlyPermissions(File file, boolean isDirectory) {
        Object object;
        String permissions = isDirectory ? "rwx------" : "rw-------";
        Object object2 = this;
        try {
            object = Result.constructor-impl((Object)Files.setPosixFilePermissions(file.toPath(), PosixFilePermissions.fromString((String)object)));
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object2 = object;
        if (Result.exceptionOrNull-impl((Object)object2) != null) {
            void var2_2;
            file.setReadable(false, false);
            file.setWritable(false, false);
            file.setExecutable(false, false);
            file.setReadable(true, true);
            file.setWritable(true, true);
            if (var2_2 != false) {
                void var1_1;
                var1_1.setExecutable(true, true);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void logFallbackUsage() {
        if (this.fallbackWarningLogged.compareAndSet(false, true)) {
            void var2_2;
            void var1_1;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            if (var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2) <= 0) {
                String cfr_ignored_0 = "Secret Service no est\u00e1 disponible; la sesi\u00f3n persistir\u00e1 en " + this.getLocalFallbackDirectory().getAbsolutePath() + " con permisos exclusivos del usuario. Se requiere secret-tool y un proveedor freedesktop Secret Service iniciado y desbloqueado para usar el llavero del sistema.";
            }
        }
    }

    private final boolean isSecretToolAvailable() {
        boolean bl;
        block4: {
            Object object;
            File configured = new File(this.secretToolExecutable);
            if (configured.isAbsolute() || StringsKt.contains$default((CharSequence)this.secretToolExecutable, (char)File.separatorChar, (boolean)false, (int)2, null)) {
                return configured.isFile() && ((File)object).canExecute();
            }
            object = System.getenv("PATH");
            if (object != null) {
                CharSequence charSequence = (CharSequence)object;
                char[] cArray = new char[1];
                object = cArray;
                cArray[0] = File.pathSeparatorChar;
                if ((object = StringsKt.split$default((CharSequence)charSequence, (char[])object, (boolean)false, (int)0, (int)6, null)) != null && (object = CollectionsKt.asSequence((Iterable)((Iterable)object))) != null && (object = SequencesKt.filter((Sequence)object, DesktopSecureTokenStore::isSecretToolAvailable$lambda$0)) != null && (object = SequencesKt.map((Sequence)object, arg_0 -> DesktopSecureTokenStore.isSecretToolAvailable$lambda$1(this, arg_0))) != null) {
                    object = object.iterator();
                    while (object.hasNext()) {
                        Object e = object.next();
                        File it = (File)e;
                        if (!(it.isFile() && ((File)e).canExecute())) continue;
                        bl = true;
                        break block4;
                    }
                    return false;
                }
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    private final void saveWithDpapi(String key, String value) {
        void var3_3;
        CopyOption[] copyOptionArray;
        void var2_2;
        byte[] encrypted = Crypt32Util.cryptProtectData((byte[])StringsKt.encodeToByteArray((String)value));
        File target = this.dpapiFile(key);
        File temporary = new File(target.getParentFile(), target.getName() + ".tmp");
        Intrinsics.checkNotNull((Object)encrypted);
        FilesKt.writeBytes((File)temporary, (byte[])var2_2);
        Path path = copyOptionArray.toPath();
        CopyOption[] copyOptionArray2 = new CopyOption[2];
        copyOptionArray = copyOptionArray2;
        copyOptionArray2[0] = StandardCopyOption.REPLACE_EXISTING;
        copyOptionArray[1] = StandardCopyOption.ATOMIC_MOVE;
        Files.move(var3_3.toPath(), path, copyOptionArray);
    }

    /*
     * WARNING - void declaration
     */
    private final String readWithDpapi(String key) {
        void var1_1;
        File file = this.dpapiFile(key);
        if (!file.isFile()) {
            return null;
        }
        byte[] byArray = Crypt32Util.cryptUnprotectData((byte[])FilesKt.readBytes((File)var1_1));
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"cryptUnprotectData(...)");
        return StringsKt.decodeToString((byte[])byArray);
    }

    /*
     * WARNING - void declaration
     */
    private final File dpapiFile(String key) {
        void var1_1;
        File file;
        File file2 = file = new File(this.appDirectory, "secure");
        file.mkdirs();
        File secureDir = file;
        byte[] byArray = MessageDigest.getInstance("SHA-256").digest(StringsKt.encodeToByteArray((String)var1_1));
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"digest(...)");
        String digest = ArraysKt.joinToString$default((byte[])byArray, (CharSequence)"", null, null, (int)0, null, DesktopSecureTokenStore::dpapiFile$lambda$1, (int)30, null);
        return new File(file2, (String)((Object)file) + ".bin");
    }

    /*
     * WARNING - void declaration
     */
    private final void saveWithMacKeychain(String key, String value) {
        void var2_6;
        void var3_7;
        String status22;
        byte[] service = StringsKt.encodeToByteArray((String)this.serviceName);
        byte[] account = StringsKt.encodeToByteArray((String)key);
        byte[] password = StringsKt.encodeToByteArray((String)value);
        MacKeychainItem existing = DesktopSecureTokenStore.findMacKeychainItem(service, account);
        if (existing.getStatus() == 0) {
            Object it;
            Pointer pointer = existing.getPasswordData();
            if (pointer != null) {
                it = pointer;
                MacSecurity.INSTANCE.getApi().SecKeychainItemFreeContent(null, (Pointer)it);
            }
            Pointer pointer2 = existing.getItem();
            if (pointer2 == null) {
                it = "Keychain no devolvi\u00f3 el elemento existente";
                throw new IllegalStateException(it.toString());
            }
            Pointer item = pointer2;
            int status22 = MacSecurity.INSTANCE.getApi().SecKeychainItemModifyAttributesAndData(item, null, password.length, password);
            if (!(status22 == 0)) {
                String status22 = "Keychain rechaz\u00f3 la actualizaci\u00f3n (" + status22 + ")";
                throw new IllegalStateException(status22.toString());
            }
            return;
        }
        if (!(existing.getStatus() == -25300)) {
            status22 = "Keychain rechaz\u00f3 la b\u00fasqueda (" + existing.getStatus() + ")";
            throw new IllegalStateException(status22.toString());
        }
        int status2 = MacSecurity.INSTANCE.getApi().SecKeychainAddGenericPassword(null, service.length, (byte[])var3_7, ((CallSite)status22).length, (byte[])status22, password.length, (byte[])var2_6, null);
        if (!(status2 == 0)) {
            void var1_4;
            String string2 = "Keychain rechaz\u00f3 el guardado (" + (int)var1_4 + ")";
            throw new IllegalStateException(string2.toString());
        }
    }

    /*
     * WARNING - void declaration
     */
    private final String readWithMacKeychain(String key) {
        String string2;
        Object result2 = DesktopSecureTokenStore.findMacKeychainItem(StringsKt.encodeToByteArray((String)this.serviceName), StringsKt.encodeToByteArray((String)key));
        if (((MacKeychainItem)result2).getStatus() == -25300) {
            return null;
        }
        if (!(((MacKeychainItem)result2).getStatus() == 0)) {
            result2 = "Keychain rechaz\u00f3 la lectura (" + ((MacKeychainItem)result2).getStatus() + ")";
            throw new IllegalStateException(result2.toString());
        }
        Pointer pointer = ((MacKeychainItem)result2).getPasswordData();
        if (pointer == null) {
            result2 = "Keychain no devolvi\u00f3 los datos";
            throw new IllegalStateException(result2.toString());
        }
        Pointer data = pointer;
        try {
            byte[] byArray = data.getByteArray(0L, ((MacKeychainItem)((Object)string2)).getPasswordLength());
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getByteArray(...)");
            string2 = StringsKt.decodeToString((byte[])byArray);
        }
        catch (Throwable throwable) {
            void var2_3;
            MacSecurity.INSTANCE.getApi().SecKeychainItemFreeContent(null, (Pointer)var2_3);
            throw throwable;
        }
        MacSecurity.INSTANCE.getApi().SecKeychainItemFreeContent(null, data);
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    private final void clearMacKeychain(String key) {
        String string2;
        Object result2 = DesktopSecureTokenStore.findMacKeychainItem(StringsKt.encodeToByteArray((String)this.serviceName), StringsKt.encodeToByteArray((String)key));
        if (((MacKeychainItem)result2).getStatus() == -25300) {
            return;
        }
        if (!(((MacKeychainItem)result2).getStatus() == 0)) {
            result2 = "Keychain rechaz\u00f3 la b\u00fasqueda (" + ((MacKeychainItem)result2).getStatus() + ")";
            throw new IllegalStateException(result2.toString());
        }
        Pointer pointer = ((MacKeychainItem)result2).getPasswordData();
        if (pointer != null) {
            Pointer it = pointer;
            MacSecurity.INSTANCE.getApi().SecKeychainItemFreeContent(null, (Pointer)string2);
        }
        Pointer pointer2 = ((MacKeychainItem)result2).getItem();
        if (pointer2 == null) {
            string2 = "Keychain no devolvi\u00f3 el elemento a eliminar";
            throw new IllegalStateException(string2.toString());
        }
        Pointer item = pointer2;
        int status = MacSecurity.INSTANCE.getApi().SecKeychainItemDelete(item);
        if (!(status == 0 || status == -25300)) {
            void var1_2;
            String string3 = "Keychain rechaz\u00f3 la eliminaci\u00f3n (" + (int)var1_2 + ")";
            throw new IllegalStateException(string3.toString());
        }
    }

    /*
     * WARNING - void declaration
     */
    private static MacKeychainItem findMacKeychainItem(byte[] service, byte[] account) {
        void var3_4;
        void var2_3;
        void var0_1;
        void var1_2;
        IntByReference passwordLength = new IntByReference();
        PointerByReference passwordData = new PointerByReference();
        PointerByReference item = new PointerByReference();
        int status = MacSecurity.INSTANCE.getApi().SecKeychainFindGenericPassword(null, service.length, service, account.length, (byte[])var1_2, passwordLength, passwordData, item);
        return new MacKeychainItem((int)var0_1, var2_3.getValue(), var3_4.getValue(), item.getValue());
    }

    /*
     * WARNING - void declaration
     */
    private final void saveWithSecretService(String key, String value) {
        void var2_2;
        Object[] objectArray = new String[7];
        Object[] objectArray2 = objectArray;
        objectArray[0] = this.secretToolExecutable;
        objectArray2[1] = "store";
        objectArray2[2] = "--label=Kawaii Animes";
        objectArray2[3] = "service";
        objectArray2[4] = this.serviceName;
        objectArray2[5] = "account";
        objectArray2[6] = key;
        ProcessResult result2 = this.runProcess(CollectionsKt.listOf((Object[])objectArray2), (String)var2_2);
        if (!(result2.getExitCode() == 0)) {
            String string2;
            string2 = "Secret Service rechaz\u00f3 el guardado (" + ((ProcessResult)((Object)string2)).getExitCode() + ")";
            throw new IllegalStateException(string2.toString());
        }
    }

    /*
     * WARNING - void declaration
     */
    private final String readWithSecretService(String key222) {
        Object[] objectArray = new String[6];
        Object object = objectArray;
        objectArray[0] = this.secretToolExecutable;
        object[1] = "lookup";
        object[2] = "service";
        object[3] = this.serviceName;
        object[4] = "account";
        object[5] = key222;
        int key222 = 2;
        DesktopSecureTokenStore key222 = null;
        key222 = this;
        ProcessResult result2 = key222.runProcess((List<String>)(object = CollectionsKt.listOf((Object[])object)), null);
        if (result2.getExitCode() == 0) {
            void var1_3;
            char[] cArray = new char[2];
            object = cArray;
            cArray[0] = 13;
            object[1] = 10;
            object = StringsKt.trimEnd((String)var1_3.getOutput(), (char[])object);
            return (String)(object.length() == 0 ? null : object);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private final ProcessResult runProcess(List<String> args, String stdin) {
        Object object;
        Object process2 = new ProcessBuilder(args).redirectErrorStream(true).start();
        OutputStream outputStream = ((Process)process2).getOutputStream();
        Intrinsics.checkNotNullExpressionValue((Object)outputStream, (String)"getOutputStream(...)");
        Closeable closeable = outputStream;
        Object object2 = Charsets.UTF_8;
        Object object3 = new OutputStreamWriter((OutputStream)closeable, (Charset)object2);
        closeable = new BufferedWriter((Writer)object3, 8192);
        object2 = null;
        try {
            BufferedWriter writer = (BufferedWriter)closeable;
            if (stdin != null) {
                void var2_4;
                writer.write((String)var2_4);
            }
            writer.newLine();
        }
        catch (Throwable throwable) {
            try {
                process2 = throwable;
                object2 = throwable;
                throw process2;
            }
            catch (Throwable process2) {
                CloseableKt.closeFinally((Closeable)closeable, (Throwable)object2);
                throw process2;
            }
        }
        CloseableKt.closeFinally((Closeable)closeable, null);
        boolean bl = ((Process)process2).waitFor(this.processTimeoutMillis, TimeUnit.MILLISECONDS);
        if (!bl) {
            ((Process)process2).destroyForcibly();
            ((Process)process2).waitFor();
            throw new IllegalStateException("El almac\u00e9n seguro no respondi\u00f3".toString());
        }
        int n = ((Process)process2).exitValue();
        InputStream inputStream = ((Process)object).getInputStream();
        Intrinsics.checkNotNullExpressionValue((Object)inputStream, (String)"getInputStream(...)");
        object2 = inputStream;
        object3 = Charsets.UTF_8;
        object = new InputStreamReader((InputStream)object2, (Charset)object3);
        object2 = new BufferedReader((Reader)object, 8192);
        int n2 = n;
        object3 = null;
        try {
            object = (BufferedReader)object2;
            object = TextStreamsKt.readText((Reader)((Reader)object));
        }
        catch (Throwable throwable) {
            try {
                object = throwable;
                object3 = throwable;
                throw object;
            }
            catch (Throwable throwable2) {
                CloseableKt.closeFinally((Closeable)object2, (Throwable)object3);
                throw throwable2;
            }
        }
        CloseableKt.closeFinally((Closeable)object2, null);
        return new ProcessResult(n2, (String)object);
    }

    static /* synthetic */ ProcessResult runProcess$default$315024e9(DesktopSecureTokenStore desktopSecureTokenStore, List list, String string2, int n) {
        return desktopSecureTokenStore.runProcess(list, null);
    }

    private static final CharSequence localFallbackFile$lambda$0(byte it) {
        byte by;
        String string2 = "%02x";
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = by;
        String string3 = String.format(string2, Arrays.copyOf(objectArray2, objectArray2.length));
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"format(...)");
        return string3;
    }

    private static final boolean isSecretToolAvailable$lambda$0(String it) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return !StringsKt.isBlank((CharSequence)string2);
    }

    /*
     * WARNING - void declaration
     */
    private static final File isSecretToolAvailable$lambda$1(DesktopSecureTokenStore this$0, String it) {
        DesktopSecureTokenStore desktopSecureTokenStore;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return new File((String)var1_1, desktopSecureTokenStore.secretToolExecutable);
    }

    private static final CharSequence dpapiFile$lambda$1(byte it) {
        byte by;
        String string2 = "%02x";
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = by;
        String string3 = String.format(string2, Arrays.copyOf(objectArray2, objectArray2.length));
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"format(...)");
        return string3;
    }

    public static final /* synthetic */ Preferences.Key access$getLEGACY_TOKEN$cp() {
        return LEGACY_TOKEN;
    }

    public static final /* synthetic */ DesktopOperatingSystem access$getOperatingSystem$p(DesktopSecureTokenStore $this) {
        return $this.operatingSystem;
    }

    public static final /* synthetic */ void access$saveWithDpapi(DesktopSecureTokenStore $this, String key, String value) {
        File file;
        byte[] byArray;
        CopyOption[] copyOptionArray = $this;
        byArray = Crypt32Util.cryptProtectData((byte[])StringsKt.encodeToByteArray((String)byArray));
        copyOptionArray = copyOptionArray.dpapiFile((String)((Object)file));
        file = new File(copyOptionArray.getParentFile(), copyOptionArray.getName() + ".tmp");
        Intrinsics.checkNotNull((Object)byArray);
        FilesKt.writeBytes((File)file, (byte[])byArray);
        Path path = copyOptionArray.toPath();
        CopyOption[] copyOptionArray2 = new CopyOption[2];
        copyOptionArray = copyOptionArray2;
        copyOptionArray2[0] = StandardCopyOption.REPLACE_EXISTING;
        copyOptionArray[1] = StandardCopyOption.ATOMIC_MOVE;
        Files.move(file.toPath(), path, copyOptionArray);
    }

    public static final /* synthetic */ void access$saveWithMacKeychain(DesktopSecureTokenStore $this, String key, String value) {
        byte[] byArray;
        byte[] byArray2;
        Object object = $this;
        object = StringsKt.encodeToByteArray((String)((DesktopSecureTokenStore)object).serviceName);
        byArray2 = StringsKt.encodeToByteArray((String)byArray2);
        byArray = StringsKt.encodeToByteArray((String)byArray);
        MacKeychainItem macKeychainItem = DesktopSecureTokenStore.findMacKeychainItem((byte[])object, byArray2);
        if (macKeychainItem.getStatus() == 0) {
            Pointer pointer = macKeychainItem.getPasswordData();
            if (pointer != null) {
                object = pointer;
                MacSecurity.INSTANCE.getApi().SecKeychainItemFreeContent(null, (Pointer)object);
            }
            Pointer pointer2 = macKeychainItem.getItem();
            if (pointer2 == null) {
                object = "Keychain no devolvi\u00f3 el elemento existente";
                throw new IllegalStateException(object.toString());
            }
            object = pointer2;
            int n = MacSecurity.INSTANCE.getApi().SecKeychainItemModifyAttributesAndData((Pointer)object, null, byArray.length, byArray);
            if (!(n == 0)) {
                String string2 = "Keychain rechaz\u00f3 la actualizaci\u00f3n (" + n + ")";
                throw new IllegalStateException(string2.toString());
            }
            return;
        }
        if (!(macKeychainItem.getStatus() == -25300)) {
            object = "Keychain rechaz\u00f3 la b\u00fasqueda (" + macKeychainItem.getStatus() + ")";
            throw new IllegalStateException(object.toString());
        }
        int n = MacSecurity.INSTANCE.getApi().SecKeychainAddGenericPassword(null, ((Object)object).length, (byte[])object, byArray2.length, byArray2, byArray.length, byArray, null);
        if (!(n == 0)) {
            String string3 = "Keychain rechaz\u00f3 el guardado (" + n + ")";
            throw new IllegalStateException(string3.toString());
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$saveWithLinuxFallback(DesktopSecureTokenStore $this, String key, String value) {
        void var1_2;
        void var2_3;
        DesktopSecureTokenStore desktopSecureTokenStore = $this;
        Object object = desktopSecureTokenStore.lock;
        synchronized (object) {
            Object object2;
            void var6_5 = var2_3;
            CopyOption[] copyOptionArray = var1_2;
            DesktopSecureTokenStore desktopSecureTokenStore2 = desktopSecureTokenStore;
            Object object3 = desktopSecureTokenStore2.getLocalFallbackDirectory().toPath();
            Files.createDirectories((Path)object3, new FileAttribute[0]);
            File file = object3.toFile();
            Intrinsics.checkNotNullExpressionValue((Object)file, (String)"toFile(...)");
            desktopSecureTokenStore2.applyOwnerOnlyPermissions(file, true);
            try {
                FileAttribute[] fileAttributeArray = new FileAttribute[1];
                object2 = fileAttributeArray;
                fileAttributeArray[0] = PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------"));
                object2 = Files.createTempFile((Path)object3, ".secret-", ".tmp", object2);
            }
            catch (UnsupportedOperationException unsupportedOperationException) {
                object2 = Files.createTempFile((Path)object3, ".secret-", ".tmp", new FileAttribute[0]);
            }
            object3 = object2;
            try {
                File file2 = object3.toFile();
                Intrinsics.checkNotNullExpressionValue((Object)file2, (String)"toFile(...)");
                desktopSecureTokenStore2.applyOwnerOnlyPermissions(file2, false);
                OpenOption[] openOptionArray = new OpenOption[2];
                object2 = openOptionArray;
                openOptionArray[0] = StandardOpenOption.TRUNCATE_EXISTING;
                object2[1] = StandardOpenOption.WRITE;
                Files.write((Path)object3, StringsKt.encodeToByteArray((String)var6_5), (OpenOption[])object2);
                object2 = desktopSecureTokenStore2.localFallbackFile((String)copyOptionArray).toPath();
                try {
                    CopyOption[] copyOptionArray2 = new CopyOption[2];
                    copyOptionArray = copyOptionArray2;
                    copyOptionArray2[0] = StandardCopyOption.REPLACE_EXISTING;
                    copyOptionArray[1] = StandardCopyOption.ATOMIC_MOVE;
                    Files.move((Path)object3, (Path)object2, copyOptionArray);
                }
                catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                    CopyOption[] copyOptionArray3 = new CopyOption[1];
                    copyOptionArray = copyOptionArray3;
                    copyOptionArray3[0] = StandardCopyOption.REPLACE_EXISTING;
                    Files.move((Path)object3, (Path)object2, copyOptionArray);
                }
                File file3 = object2.toFile();
                Intrinsics.checkNotNullExpressionValue((Object)file3, (String)"toFile(...)");
                desktopSecureTokenStore2.applyOwnerOnlyPermissions(file3, false);
            }
            finally {
                Files.deleteIfExists((Path)object3);
            }
            copyOptionArray = var1_2;
            desktopSecureTokenStore2 = desktopSecureTokenStore;
            Files.deleteIfExists(desktopSecureTokenStore2.deletionMarkerFile((String)copyOptionArray).toPath());
        }
        if (desktopSecureTokenStore.secretToolInstalled) {
            desktopSecureTokenStore.migrateLocalFallbackInBackground((String)var1_2, (String)var2_3);
            return;
        }
        desktopSecureTokenStore._linuxStorageStatus.setValue((Object)LinuxSecureStorageStatus.TOOL_MISSING);
        desktopSecureTokenStore.logFallbackUsage();
    }

    public static final /* synthetic */ Object access$getLock$p(DesktopSecureTokenStore $this) {
        return $this.lock;
    }

    public static final /* synthetic */ Map access$getMemoryCache$p(DesktopSecureTokenStore $this) {
        return $this.memoryCache;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ String access$readWithLinuxFallback(DesktopSecureTokenStore $this, String key) {
        void var1_1;
        return $this.readWithLinuxFallback((String)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ String access$readWithDpapi(DesktopSecureTokenStore $this, String key) {
        void var1_1;
        Object object = $this;
        if (!((File)(object = ((DesktopSecureTokenStore)object).dpapiFile((String)var1_1))).isFile()) {
            return null;
        }
        byte[] byArray = Crypt32Util.cryptUnprotectData((byte[])FilesKt.readBytes((File)object));
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"cryptUnprotectData(...)");
        return StringsKt.decodeToString((byte[])byArray);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ String access$readWithMacKeychain(DesktopSecureTokenStore $this, String key) {
        void var1_1;
        return $this.readWithMacKeychain((String)var1_1);
    }

    public static final /* synthetic */ Logger access$getLog$p(DesktopSecureTokenStore $this) {
        return $this.log;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ File access$dpapiFile(DesktopSecureTokenStore $this, String key) {
        void var1_1;
        return $this.dpapiFile((String)var1_1);
    }

    public static final /* synthetic */ void access$clearMacKeychain(DesktopSecureTokenStore $this, String key) {
        Object object;
        Object object2 = $this;
        object2 = DesktopSecureTokenStore.findMacKeychainItem(StringsKt.encodeToByteArray((String)((DesktopSecureTokenStore)object2).serviceName), StringsKt.encodeToByteArray((String)object));
        if (((MacKeychainItem)object2).getStatus() != -25300) {
            if (!(((MacKeychainItem)object2).getStatus() == 0)) {
                object2 = "Keychain rechaz\u00f3 la b\u00fasqueda (" + ((MacKeychainItem)object2).getStatus() + ")";
                throw new IllegalStateException(object2.toString());
            }
            Pointer pointer = ((MacKeychainItem)object2).getPasswordData();
            if (pointer != null) {
                object = pointer;
                MacSecurity.INSTANCE.getApi().SecKeychainItemFreeContent(null, (Pointer)object);
            }
            Pointer pointer2 = ((MacKeychainItem)object2).getItem();
            if (pointer2 == null) {
                object = "Keychain no devolvi\u00f3 el elemento a eliminar";
                throw new IllegalStateException(object.toString());
            }
            object2 = pointer2;
            int n = MacSecurity.INSTANCE.getApi().SecKeychainItemDelete((Pointer)object2);
            if (!(n == 0 || n == -25300)) {
                String string2 = "Keychain rechaz\u00f3 la eliminaci\u00f3n (" + n + ")";
                throw new IllegalStateException(string2.toString());
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$writeDeletionMarker(DesktopSecureTokenStore $this, String key) {
        void var1_1;
        File file;
        DesktopSecureTokenStore desktopSecureTokenStore = $this;
        File file2 = file = desktopSecureTokenStore.getLocalFallbackDirectory();
        file.mkdirs();
        desktopSecureTokenStore.applyOwnerOnlyPermissions(file, true);
        file = desktopSecureTokenStore.deletionMarkerFile((String)var1_1);
        FilesKt.writeText((File)file, (String)"deleted", (Charset)Charsets.UTF_8);
        desktopSecureTokenStore.applyOwnerOnlyPermissions(file, false);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$clearLocalFallback(DesktopSecureTokenStore $this, String key) {
        void var1_1;
        DesktopSecureTokenStore desktopSecureTokenStore = $this;
        Files.deleteIfExists(desktopSecureTokenStore.localFallbackFile((String)var1_1).toPath());
    }

    public static final /* synthetic */ boolean access$getSecretToolInstalled$p(DesktopSecureTokenStore $this) {
        return $this.secretToolInstalled;
    }

    public static final /* synthetic */ CoroutineScope access$getBackgroundScope$p(DesktopSecureTokenStore $this) {
        return $this.backgroundScope;
    }

    public static final /* synthetic */ String access$getSecretToolExecutable$p(DesktopSecureTokenStore $this) {
        return $this.secretToolExecutable;
    }

    public static final /* synthetic */ String access$getServiceName$p(DesktopSecureTokenStore $this) {
        return $this.serviceName;
    }

    public static final /* synthetic */ MutableStateFlow access$get_linuxStorageStatus$p(DesktopSecureTokenStore $this) {
        return $this._linuxStorageStatus;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$saveWithSecretService(DesktopSecureTokenStore $this, String key, String value) {
        void var2_2;
        void var1_1;
        Object object = $this;
        Object[] objectArray = new String[7];
        Object[] objectArray2 = objectArray;
        objectArray[0] = ((DesktopSecureTokenStore)object).secretToolExecutable;
        objectArray2[1] = "store";
        objectArray2[2] = "--label=Kawaii Animes";
        objectArray2[3] = "service";
        objectArray2[4] = ((DesktopSecureTokenStore)object).serviceName;
        objectArray2[5] = "account";
        objectArray2[6] = var1_1;
        if (!(((ProcessResult)(object = ((DesktopSecureTokenStore)object).runProcess(CollectionsKt.listOf((Object[])objectArray2), (String)var2_2))).getExitCode() == 0)) {
            object = "Secret Service rechaz\u00f3 el guardado (" + ((ProcessResult)object).getExitCode() + ")";
            throw new IllegalStateException(object.toString());
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ String access$readWithSecretService(DesktopSecureTokenStore $this, String key) {
        void var1_1;
        return $this.readWithSecretService((String)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ String access$readLocalFallback(DesktopSecureTokenStore $this, String key) {
        void var1_1;
        return $this.readLocalFallback((String)var1_1);
    }

    public static final /* synthetic */ void access$logFallbackUsage(DesktopSecureTokenStore $this) {
        $this.logFallbackUsage();
    }

    public static final /* synthetic */ ConcurrentHashMap.KeySetView access$getMigrationsInProgress$p(DesktopSecureTokenStore $this) {
        return $this.migrationsInProgress;
    }

    static {
        new Companion(0);
        LEGACY_TOKEN = PreferencesKeys.stringKey((String)"auth_token_secure");
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$Companion;", "", "<init>", "()V", "TOKEN_SECRET", "", "LEGACY_TOKEN", "Landroidx/datastore/preferences/core/Preferences$Key;", "PROCESS_TIMEOUT_MILLIS", "", "ERR_SEC_SUCCESS", "", "ERR_SEC_ITEM_NOT_FOUND", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacKeychainItem;", "", "status", "", "passwordLength", "passwordData", "Lcom/sun/jna/Pointer;", "item", "<init>", "(IILcom/sun/jna/Pointer;Lcom/sun/jna/Pointer;)V", "getStatus", "()I", "getPasswordLength", "getPasswordData", "()Lcom/sun/jna/Pointer;", "getItem", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp"})
    private static final class MacKeychainItem {
        private final int status;
        private final int passwordLength;
        private final Pointer passwordData;
        private final Pointer item;

        /*
         * WARNING - void declaration
         */
        public MacKeychainItem(int status, int passwordLength, Pointer passwordData, Pointer item) {
            void var3_3;
            void var2_2;
            void var1_1;
            this.status = var1_1;
            this.passwordLength = var2_2;
            this.passwordData = var3_3;
            this.item = item;
        }

        public final int getStatus() {
            return this.status;
        }

        public final int getPasswordLength() {
            return this.passwordLength;
        }

        public final Pointer getPasswordData() {
            return this.passwordData;
        }

        public final Pointer getItem() {
            return this.item;
        }

        private int component1() {
            return this.status;
        }

        private int component2() {
            return this.passwordLength;
        }

        private Pointer component3() {
            return this.passwordData;
        }

        private Pointer component4() {
            return this.item;
        }

        /*
         * WARNING - void declaration
         */
        private static MacKeychainItem copy(int status, int passwordLength, Pointer passwordData, Pointer item) {
            void var3_3;
            void var2_2;
            void var1_1;
            int n;
            return new MacKeychainItem(n, (int)var1_1, (Pointer)var2_2, (Pointer)var3_3);
        }

        private static /* synthetic */ MacKeychainItem copy$default$610fa496(MacKeychainItem macKeychainItem, int n, int n2, Pointer pointer, Pointer pointer2, int n3) {
            if ((n3 & 1) != 0) {
                n = macKeychainItem.status;
            }
            if ((n3 & 2) != 0) {
                n2 = macKeychainItem.passwordLength;
            }
            if ((n3 & 4) != 0) {
                pointer = macKeychainItem.passwordData;
            }
            if ((n3 & 8) != 0) {
                pointer2 = macKeychainItem.item;
            }
            int n4 = n;
            Pointer pointer3 = pointer;
            pointer = pointer2;
            Pointer pointer4 = pointer3;
            n = n2;
            int n5 = n4;
            return new MacKeychainItem(n5, n, pointer4, pointer);
        }

        public final String toString() {
            return "MacKeychainItem(status=" + this.status + ", passwordLength=" + this.passwordLength + ", passwordData=" + this.passwordData + ", item=" + this.item + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.status);
            n = n * 31 + Integer.hashCode(this.passwordLength);
            n = n * 31 + (this.passwordData == null ? 0 : this.passwordData.hashCode());
            n = n * 31 + (this.item == null ? 0 : this.item.hashCode());
            return n;
        }

        public final boolean equals(Object other) {
            MacKeychainItem macKeychainItem;
            if (this == other) {
                return true;
            }
            if (!(other instanceof MacKeychainItem)) {
                return false;
            }
            macKeychainItem = macKeychainItem;
            if (this.status != macKeychainItem.status) {
                return false;
            }
            if (this.passwordLength != macKeychainItem.passwordLength) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.passwordData, (Object)macKeychainItem.passwordData)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.item, (Object)macKeychainItem.item);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacSecurity;", "", "<init>", "()V", "api", "Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacSecurityLibrary;", "getApi", "()Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacSecurityLibrary;", "api$delegate", "Lkotlin/Lazy;", "KawaiiAnimesKMP:composeApp"})
    private static final class MacSecurity {
        public static final MacSecurity INSTANCE = new MacSecurity();
        private static final Lazy api$delegate = LazyKt.lazy(MacSecurity::api_delegate$lambda$0);

        private MacSecurity() {
        }

        public static MacSecurityLibrary getApi() {
            Lazy lazy = api$delegate;
            Object object = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
            return (MacSecurityLibrary)object;
        }

        private static final MacSecurityLibrary api_delegate$lambda$0() {
            return (MacSecurityLibrary)Native.load((String)"Security", MacSecurityLibrary.class);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bb\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&JJ\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH&J*\u0010\u0012\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\bH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0005H&J\u001a\u0010\u0017\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0005H&\u00a8\u0006\u0018\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacSecurityLibrary;", "Lcom/sun/jna/Library;", "SecKeychainAddGenericPassword", "", "keychain", "Lcom/sun/jna/Pointer;", "serviceNameLength", "serviceName", "", "accountNameLength", "accountName", "passwordLength", "passwordData", "itemRef", "Lcom/sun/jna/ptr/PointerByReference;", "SecKeychainFindGenericPassword", "keychainOrArray", "Lcom/sun/jna/ptr/IntByReference;", "SecKeychainItemModifyAttributesAndData", "attrList", "length", "data", "SecKeychainItemDelete", "SecKeychainItemFreeContent", "KawaiiAnimesKMP:composeApp"})
    private static interface MacSecurityLibrary
    extends Library {
        public int SecKeychainAddGenericPassword(Pointer var1, int var2, byte[] var3, int var4, byte[] var5, int var6, byte[] var7, PointerByReference var8);

        public int SecKeychainFindGenericPassword(Pointer var1, int var2, byte[] var3, int var4, byte[] var5, IntByReference var6, PointerByReference var7, PointerByReference var8);

        public int SecKeychainItemModifyAttributesAndData(Pointer var1, Pointer var2, int var3, byte[] var4);

        public int SecKeychainItemDelete(Pointer var1);

        public int SecKeychainItemFreeContent(Pointer var1, Pointer var2);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$ProcessResult;", "", "exitCode", "", "output", "", "<init>", "(ILjava/lang/String;)V", "getExitCode", "()I", "getOutput", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class ProcessResult {
        private final int exitCode;
        private final String output;

        /*
         * WARNING - void declaration
         */
        public ProcessResult(int exitCode, String output) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)output, (String)"output");
            this.exitCode = var1_1;
            this.output = var2_2;
        }

        public final int getExitCode() {
            return this.exitCode;
        }

        public final String getOutput() {
            return this.output;
        }

        private int component1() {
            return this.exitCode;
        }

        private String component2() {
            return this.output;
        }

        /*
         * WARNING - void declaration
         */
        private static ProcessResult copy(int exitCode, String output) {
            void var1_1;
            int n;
            Intrinsics.checkNotNullParameter((Object)output, (String)"output");
            return new ProcessResult(n, (String)var1_1);
        }

        private static /* synthetic */ ProcessResult copy$default$183cda11(ProcessResult processResult, int n, String string2, int n2) {
            if ((n2 & 1) != 0) {
                n = processResult.exitCode;
            }
            if ((n2 & 2) != 0) {
                string2 = processResult.output;
            }
            String string3 = string2;
            int n3 = n;
            Intrinsics.checkNotNullParameter((Object)string3, (String)"output");
            return new ProcessResult(n3, string3);
        }

        public final String toString() {
            return "ProcessResult(exitCode=" + this.exitCode + ", output=" + this.output + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.exitCode);
            n = n * 31 + this.output.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            ProcessResult processResult;
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProcessResult)) {
                return false;
            }
            processResult = processResult;
            if (this.exitCode != processResult.exitCode) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.output, (Object)processResult.output);
        }
    }
}

