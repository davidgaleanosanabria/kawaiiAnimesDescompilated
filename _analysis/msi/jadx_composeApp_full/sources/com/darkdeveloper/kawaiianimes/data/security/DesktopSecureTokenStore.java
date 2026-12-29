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
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmField;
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
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 [2\u00020\u0001:\u0005[\\]^_B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010/J\u0010\u00100\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0002\u00101J\u000e\u00102\u001a\u00020-H\u0096@¢\u0006\u0002\u00101J\u001e\u00103\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0096@¢\u0006\u0002\u00106J\u0018\u00107\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010/J\u0016\u00108\u001a\u00020-2\u0006\u00104\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010/J\u0018\u00109\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0002J\u0012\u0010:\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\bH\u0002J\u0018\u0010;\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0002J\u0018\u0010<\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0002J\u0012\u0010=\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010>\u001a\u00020-2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010?\u001a\u00020\u00062\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010@\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010A\u001a\u00020-2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010B\u001a\u00020-2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010C\u001a\u00020\u00062\u0006\u00104\u001a\u00020\bH\u0002J\u0018\u0010D\u001a\u00020-2\u0006\u0010E\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\u001dH\u0002J\b\u0010G\u001a\u00020-H\u0002J\b\u0010H\u001a\u00020\u001dH\u0002J\u0018\u0010I\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0002J\u0012\u0010J\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010K\u001a\u00020\u00062\u0006\u00104\u001a\u00020\bH\u0002J\u0018\u0010L\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0002J\u0012\u0010M\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010N\u001a\u00020-2\u0006\u00104\u001a\u00020\bH\u0002J\u0018\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020RH\u0002J\u0018\u0010T\u001a\u00020-2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0002J\u0012\u0010U\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\bH\u0002J\"\u0010V\u001a\u00020W2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\b0Y2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\bH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010\u001a\u001aB\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\b0\b\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001d0\u001d \u001c* \u0012\f\u0012\n \u001c*\u0004\u0018\u00010\b0\b\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001d0\u001d\u0018\u00010\u001b0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b*\u0010+Ê\u0001\f\ba\u0012\b\bb\u0012\u0004\b\u0003\u0010\u0000¨\u0006`"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore;", "Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "appDirectory", "Ljava/io/File;", "secretToolExecutable", "", "operatingSystem", "Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;", "processTimeoutMillis", "", "<init>", "(Landroidx/datastore/core/DataStore;Ljava/io/File;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/utils/DesktopOperatingSystem;J)V", "log", "Lco/touchlab/kermit/Logger;", "lock", "", "memoryCache", "", "serviceName", "fallbackWarningLogged", "Ljava/util/concurrent/atomic/AtomicBoolean;", "backgroundScope", "Lkotlinx/coroutines/CoroutineScope;", "migrationsInProgress", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "", "secretToolInstalled", "_linuxStorageStatus", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/security/LinuxSecureStorageStatus;", "linuxStorageStatus", "Lkotlinx/coroutines/flow/StateFlow;", "getLinuxStorageStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "shouldSuggestSecretToolInstallation", "getShouldSuggestSecretToolInstallation", "()Z", "localFallbackDirectory", "getLocalFallbackDirectory", "()Ljava/io/File;", "saveToken", "", "token", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearToken", "saveSecret", "key", "value", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSecret", "clearSecret", "saveWithLinuxFallback", "readWithLinuxFallback", "migrateLocalFallbackInBackground", "writeLocalFallback", "readLocalFallback", "clearLocalFallback", "deletionMarkerFile", "hasDeletionMarker", "writeDeletionMarker", "clearDeletionMarker", "localFallbackFile", "applyOwnerOnlyPermissions", "file", "isDirectory", "logFallbackUsage", "isSecretToolAvailable", "saveWithDpapi", "readWithDpapi", "dpapiFile", "saveWithMacKeychain", "readWithMacKeychain", "clearMacKeychain", "findMacKeychainItem", "Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacKeychainItem;", "service", "", "account", "saveWithSecretService", "readWithSecretService", "runProcess", "Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$ProcessResult;", "args", "", "stdin", "Companion", "ProcessResult", "MacKeychainItem", "MacSecurityLibrary", "MacSecurity", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopSecureTokenStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSecureTokenStore.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,576:1\n1#2:577\n102#3,2:578\n104#3:589\n133#3,2:590\n135#3:601\n133#3,2:602\n135#3:613\n31#4,9:580\n31#4,9:592\n31#4,9:604\n1578#5,2:614\n*S KotlinDebug\n*F\n+ 1 DesktopSecureTokenStore.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore\n*L\n111#1:578,2\n111#1:589\n219#1:590,2\n219#1:601\n355#1:602,2\n355#1:613\n111#1:580,9\n219#1:592,9\n355#1:604,9\n374#1:614,2\n*E\n"})
public final class DesktopSecureTokenStore implements SecureTokenStore {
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
    private static final long PROCESS_TIMEOUT_MILLIS = 500;
    private static final int ERR_SEC_SUCCESS = 0;
    private static final int ERR_SEC_ITEM_NOT_FOUND = -25300;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacSecurityLibrary.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bb\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&JJ\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH&J*\u0010\u0012\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\bH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0005H&J\u001a\u0010\u0017\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0005H&¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacSecurityLibrary;", "Lcom/sun/jna/Library;", "SecKeychainAddGenericPassword", "", "keychain", "Lcom/sun/jna/Pointer;", "serviceNameLength", "serviceName", "", "accountNameLength", "accountName", "passwordLength", "passwordData", "itemRef", "Lcom/sun/jna/ptr/PointerByReference;", "SecKeychainFindGenericPassword", "keychainOrArray", "Lcom/sun/jna/ptr/IntByReference;", "SecKeychainItemModifyAttributesAndData", "attrList", "length", "data", "SecKeychainItemDelete", "SecKeychainItemFreeContent", "KawaiiAnimesKMP:composeApp"})
    interface MacSecurityLibrary extends Library {
        int SecKeychainAddGenericPassword(Pointer keychain, int serviceNameLength, byte[] serviceName, int accountNameLength, byte[] accountName, int passwordLength, byte[] passwordData, PointerByReference itemRef);

        int SecKeychainFindGenericPassword(Pointer keychainOrArray, int serviceNameLength, byte[] serviceName, int accountNameLength, byte[] accountName, IntByReference passwordLength, PointerByReference passwordData, PointerByReference itemRef);

        int SecKeychainItemModifyAttributesAndData(Pointer itemRef, Pointer attrList, int length, byte[] data);

        int SecKeychainItemDelete(Pointer itemRef);

        int SecKeychainItemFreeContent(Pointer attrList, Pointer data);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$clearToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$clearToken$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "DesktopSecureTokenStore.kt", l = {116, 117}, nl = {117, 118}, i = {}, s = {}, n = {}, m = "clearToken", c = "com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return DesktopSecureTokenStore.this.clearToken((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$getToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$getToken$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "DesktopSecureTokenStore.kt", l = {105, 108, 109, 110}, nl = {577, 109, 110, 111}, i = {2, 3}, s = {"L$0", "L$0"}, n = {"legacy", "legacy"}, m = "getToken", c = "com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore", v = 2)
    static final class C02751 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C02751(Continuation<? super C02751> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return DesktopSecureTokenStore.this.getToken((Continuation) this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DesktopSecureTokenStore(DataStore dataStore, File file, String str, DesktopOperatingSystem desktopOperatingSystem, long j, int i) {
        DesktopAppDirs desktopAppDirs = DesktopAppDirs.INSTANCE;
        File appDir = DesktopAppDirs.getAppDir();
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        this(dataStore, appDir, "secret-tool", DesktopPlatform.getOperatingSystem(), PROCESS_TIMEOUT_MILLIS);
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

    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$Companion;", "", "<init>", "()V", "TOKEN_SECRET", "", "LEGACY_TOKEN", "Landroidx/datastore/preferences/core/Preferences$Key;", "PROCESS_TIMEOUT_MILLIS", "", "ERR_SEC_SUCCESS", "", "ERR_SEC_ITEM_NOT_FOUND", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion((byte) 0);
        LEGACY_TOKEN = PreferencesKeys.stringKey("auth_token_secure");
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore
    public final Object saveToken$176a1fff(String token, Continuation<? super Unit> continuation) {
        Object objSaveSecret = saveSecret(TOKEN_SECRET, token, continuation);
        return objSaveSecret == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSaveSecret : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0085  */
    /* JADX WARN: Code duplicated, block: B:19:0x0088  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:35:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore
    public final Object getToken(Continuation<? super String> continuation) {
        C02751 c02751;
        String legacy;
        Object objFirst;
        Object secret$176a1fff;
        DataStore<Preferences> dataStore;
        AnonymousClass3 anonymousClass3;
        C02751 c02752;
        String str;
        C02751 c02753;
        String str2;
        if (continuation instanceof C02751) {
            C02751 c02754 = (C02751) continuation;
            c02751 = c02754;
            if ((c02754.label & Integer.MIN_VALUE) != 0) {
                c02751.label -= Integer.MIN_VALUE;
            } else {
                c02751 = new C02751(continuation);
            }
        } else {
            c02751 = new C02751(continuation);
        }
        Object $result = c02751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02751.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                C02751 c02755 = c02751;
                c02755.label = 1;
                secret$176a1fff = getSecret$176a1fff(TOKEN_SECRET, c02755);
                if (secret$176a1fff == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = (String) secret$176a1fff;
                if (str2 != null) {
                    return str2;
                }
                Flow data = this.dataStore.getData();
                C02751 c02756 = c02751;
                c02756.label = 2;
                objFirst = FlowKt.first(data, c02756);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = (String) ((Preferences) objFirst).get(LEGACY_TOKEN);
                if (str == null) {
                    return null;
                }
                legacy = str;
                c02753 = c02751;
                c02753.L$0 = legacy;
                c02751.label = 3;
                if (saveSecret(TOKEN_SECRET, legacy, c02753) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dataStore = this.dataStore;
                anonymousClass3 = new AnonymousClass3(null);
                c02752 = c02751;
                c02752.L$0 = legacy;
                c02751.label = 4;
                if (PreferencesKt.edit(dataStore, anonymousClass3, c02752) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                BaseLogger baseLogger = this.log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
                return legacy;
            case 1:
                ResultKt.throwOnFailure($result);
                secret$176a1fff = $result;
                str2 = (String) secret$176a1fff;
                if (str2 != null) {
                    return str2;
                }
                Flow data2 = this.dataStore.getData();
                C02751 c02757 = c02751;
                c02757.label = 2;
                objFirst = FlowKt.first(data2, c02757);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = (String) ((Preferences) objFirst).get(LEGACY_TOKEN);
                if (str == null) {
                    return null;
                }
                legacy = str;
                c02753 = c02751;
                c02753.L$0 = legacy;
                c02751.label = 3;
                if (saveSecret(TOKEN_SECRET, legacy, c02753) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dataStore = this.dataStore;
                anonymousClass3 = new AnonymousClass3(null);
                c02752 = c02751;
                c02752.L$0 = legacy;
                c02751.label = 4;
                if (PreferencesKt.edit(dataStore, anonymousClass3, c02752) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                BaseLogger baseLogger2 = this.log;
                baseLogger2.getTag();
                BaseLogger this_$iv$iv2 = baseLogger2;
                this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Info);
                return legacy;
            case 2:
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                str = (String) ((Preferences) objFirst).get(LEGACY_TOKEN);
                if (str == null) {
                    return null;
                }
                legacy = str;
                c02753 = c02751;
                c02753.L$0 = legacy;
                c02751.label = 3;
                if (saveSecret(TOKEN_SECRET, legacy, c02753) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dataStore = this.dataStore;
                anonymousClass3 = new AnonymousClass3(null);
                c02752 = c02751;
                c02752.L$0 = legacy;
                c02751.label = 4;
                if (PreferencesKt.edit(dataStore, anonymousClass3, c02752) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                BaseLogger baseLogger3 = this.log;
                baseLogger3.getTag();
                BaseLogger this_$iv$iv3 = baseLogger3;
                this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info);
                return legacy;
            case 3:
                legacy = (String) c02751.L$0;
                ResultKt.throwOnFailure($result);
                dataStore = this.dataStore;
                anonymousClass3 = new AnonymousClass3(null);
                c02752 = c02751;
                c02752.L$0 = legacy;
                c02751.label = 4;
                if (PreferencesKt.edit(dataStore, anonymousClass3, c02752) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                BaseLogger baseLogger4 = this.log;
                baseLogger4.getTag();
                BaseLogger this_$iv$iv4 = baseLogger4;
                this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Info);
                return legacy;
            case 4:
                legacy = (String) c02751.L$0;
                ResultKt.throwOnFailure($result);
                BaseLogger baseLogger5 = this.log;
                baseLogger5.getTag();
                BaseLogger this_$iv$iv5 = baseLogger5;
                this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Info);
                return legacy;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$getToken$3, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$getToken$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "DesktopSecureTokenStore.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$getToken$3", v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = value;
            return anonymousClass3;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            it.remove(DesktopSecureTokenStore.LEGACY_TOKEN);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore
    public final Object clearToken(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        DataStore<Preferences> dataStore;
        AnonymousClass2 anonymousClass2;
        AnonymousClass1 anonymousClass3;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass4 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass4;
            if ((anonymousClass4.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AnonymousClass1 anonymousClass5 = anonymousClass1;
                anonymousClass5.label = 1;
                if (clearSecret$176a1fff(TOKEN_SECRET, anonymousClass5) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dataStore = this.dataStore;
                anonymousClass2 = new AnonymousClass2(null);
                anonymousClass3 = anonymousClass1;
                anonymousClass3.label = 2;
                if (PreferencesKt.edit(dataStore, anonymousClass2, anonymousClass3) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                dataStore = this.dataStore;
                anonymousClass2 = new AnonymousClass2(null);
                anonymousClass3 = anonymousClass1;
                anonymousClass3.label = 2;
                if (PreferencesKt.edit(dataStore, anonymousClass2, anonymousClass3) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$clearToken$2, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$clearToken$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "DesktopSecureTokenStore.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$clearToken$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = value;
            return anonymousClass2;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            it.remove(DesktopSecureTokenStore.LEGACY_TOKEN);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$saveSecret$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$saveSecret$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopSecureTokenStore.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$saveSecret$2", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopSecureTokenStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSecureTokenStore.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$saveSecret$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,576:1\n1#2:577\n*E\n"})
    static final class C02772 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $key;
        private /* synthetic */ String $value;

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$saveSecret$2$WhenMappings */
        /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$saveSecret$2$WhenMappings.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DesktopOperatingSystem.values().length];
                try {
                    iArr[DesktopOperatingSystem.WINDOWS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DesktopOperatingSystem.MACOS.ordinal()] = 2;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02772(String $key, String $value, Continuation<? super C02772> continuation) {
            super(2, continuation);
            this.$key = $key;
            this.$value = $value;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DesktopSecureTokenStore.this.new C02772(this.$key, this.$value, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException, IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            switch (WhenMappings.$EnumSwitchMapping$0[DesktopSecureTokenStore.this.operatingSystem.ordinal()]) {
                case 1:
                    DesktopSecureTokenStore.access$saveWithDpapi(DesktopSecureTokenStore.this, this.$key, this.$value);
                    break;
                case 2:
                    DesktopSecureTokenStore.access$saveWithMacKeychain(DesktopSecureTokenStore.this, this.$key, this.$value);
                    break;
                case 3:
                case 4:
                    DesktopSecureTokenStore.access$saveWithLinuxFallback(DesktopSecureTokenStore.this, this.$key, this.$value);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            Object obj = DesktopSecureTokenStore.this.lock;
            DesktopSecureTokenStore desktopSecureTokenStore = DesktopSecureTokenStore.this;
            String str = this.$key;
            String str2 = this.$value;
            synchronized (obj) {
                desktopSecureTokenStore.memoryCache.put(str, str2);
                Unit unit = Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore
    public final Object saveSecret(String key, String value, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C02772(key, value, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore
    public final Object getSecret$176a1fff(String key, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new DesktopSecureTokenStore$getSecret$2(this, key, null), continuation);
    }

    @Override // com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore
    public final Object clearSecret$176a1fff(String key, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new DesktopSecureTokenStore$clearSecret$2(this, key, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$migrateLocalFallbackInBackground$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$migrateLocalFallbackInBackground$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DesktopSecureTokenStore.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.security.DesktopSecureTokenStore$migrateLocalFallbackInBackground$1", v = 2)
    @SourceDebugExtension({"SMAP\nDesktopSecureTokenStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopSecureTokenStore.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$migrateLocalFallbackInBackground$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,576:1\n102#2,2:577\n104#2:588\n133#2,2:589\n135#2:600\n31#3,9:579\n31#3,9:591\n*S KotlinDebug\n*F\n+ 1 DesktopSecureTokenStore.kt\ncom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$migrateLocalFallbackInBackground$1\n*L\n252#1:577,2\n252#1:588\n255#1:589,2\n255#1:600\n252#1:579,9\n255#1:591,9\n*E\n"})
    static final class C02761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ String $key;
        private /* synthetic */ String $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02761(String $key, String $value, Continuation<? super C02761> continuation) {
            super(2, continuation);
            this.$key = $key;
            this.$value = $value;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c02761 = DesktopSecureTokenStore.this.new C02761(this.$key, this.$value, continuation);
            c02761.L$0 = value;
            return c02761;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object obj;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            DesktopSecureTokenStore desktopSecureTokenStore = DesktopSecureTokenStore.this;
            String str = this.$key;
            String str2 = this.$value;
            try {
                Result.Companion companion = Result.Companion;
                DesktopSecureTokenStore.access$saveWithSecretService(desktopSecureTokenStore, str, str2);
                String stored = desktopSecureTokenStore.readWithSecretService(str);
                if (stored != null && MessageDigest.isEqual(StringsKt.encodeToByteArray(stored), StringsKt.encodeToByteArray(str2))) {
                    synchronized (desktopSecureTokenStore.lock) {
                        String currentFallback = desktopSecureTokenStore.readLocalFallback(str);
                        if (currentFallback != null && MessageDigest.isEqual(StringsKt.encodeToByteArray(currentFallback), StringsKt.encodeToByteArray(str2))) {
                            DesktopSecureTokenStore.access$clearLocalFallback(desktopSecureTokenStore, str);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                    desktopSecureTokenStore._linuxStorageStatus.setValue(LinuxSecureStorageStatus.KEYRING_AVAILABLE);
                    BaseLogger baseLogger = desktopSecureTokenStore.log;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                        String str3 = "'" + str + "' migrado y verificado en Secret Service";
                    }
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } else {
                    throw new IllegalStateException("Secret Service no confirmó el secreto migrado".toString());
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            DesktopSecureTokenStore desktopSecureTokenStore2 = DesktopSecureTokenStore.this;
            String str4 = this.$key;
            Throwable error = Result.exceptionOrNull-impl(obj);
            if (error != null) {
                desktopSecureTokenStore2._linuxStorageStatus.setValue(LinuxSecureStorageStatus.USING_LOCAL_FALLBACK);
                BaseLogger baseLogger2 = desktopSecureTokenStore2.log;
                baseLogger2.getTag();
                BaseLogger this_$iv$iv2 = baseLogger2;
                if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                    String str5 = "No se pudo migrar '" + str4 + "' a Secret Service: " + error.getMessage();
                }
                desktopSecureTokenStore2.logFallbackUsage();
            }
            DesktopSecureTokenStore.this.migrationsInProgress.remove(this.$key);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void migrateLocalFallbackInBackground(String key, String value) {
        if (this.migrationsInProgress.add(key)) {
            BuildersKt.launch$default(this.backgroundScope, (CoroutineContext) null, (CoroutineStart) null, new C02761(key, value, null), 3, (Object) null);
        }
    }

    private final void writeLocalFallback(String key, String value) throws IOException {
        Path pathCreateTempFile;
        Path directory = getLocalFallbackDirectory().toPath();
        Files.createDirectories(directory, new FileAttribute[0]);
        File file = directory.toFile();
        Intrinsics.checkNotNullExpressionValue(file, "toFile(...)");
        applyOwnerOnlyPermissions(file, true);
        try {
            pathCreateTempFile = Files.createTempFile(directory, ".secret-", ".tmp", PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")));
        } catch (UnsupportedOperationException unused) {
            pathCreateTempFile = Files.createTempFile(directory, ".secret-", ".tmp", new FileAttribute[0]);
        }
        Path temporary = pathCreateTempFile;
        try {
            File file2 = temporary.toFile();
            Intrinsics.checkNotNullExpressionValue(file2, "toFile(...)");
            applyOwnerOnlyPermissions(file2, false);
            Files.write(temporary, StringsKt.encodeToByteArray(value), StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
            Path target = localFallbackFile(key).toPath();
            try {
                Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException unused2) {
                Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING);
            }
            File file3 = target.toFile();
            Intrinsics.checkNotNullExpressionValue(file3, "toFile(...)");
            applyOwnerOnlyPermissions(file3, false);
            Files.deleteIfExists(temporary);
        } catch (Throwable th) {
            Files.deleteIfExists(temporary);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String readLocalFallback(String key) {
        File file = localFallbackFile(key);
        if (!file.isFile()) {
            return null;
        }
        applyOwnerOnlyPermissions(file, false);
        return FilesKt.readText(file, Charsets.UTF_8);
    }

    private final void clearLocalFallback(String key) throws IOException {
        Files.deleteIfExists(localFallbackFile(key).toPath());
    }

    private final File deletionMarkerFile(String key) {
        return new File(getLocalFallbackDirectory(), FilesKt.getNameWithoutExtension(localFallbackFile(key)) + ".deleted");
    }

    private final boolean hasDeletionMarker(String key) {
        return deletionMarkerFile(key).isFile();
    }

    private final void writeDeletionMarker(String key) {
        File directory = getLocalFallbackDirectory();
        directory.mkdirs();
        applyOwnerOnlyPermissions(directory, true);
        File marker = deletionMarkerFile(key);
        FilesKt.writeText(marker, "deleted", Charsets.UTF_8);
        applyOwnerOnlyPermissions(marker, false);
    }

    private final void clearDeletionMarker(String key) throws IOException {
        Files.deleteIfExists(deletionMarkerFile(key).toPath());
    }

    private final File localFallbackFile(String key) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(StringsKt.encodeToByteArray(key));
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        String digest = ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (v0) -> {
            return localFallbackFile$lambda$0(v0);
        }, 30, (Object) null);
        return new File(getLocalFallbackDirectory(), digest + ".secret");
    }

    private static final CharSequence localFallbackFile$lambda$0(byte it) {
        Object[] objArr = {Byte.valueOf(it)};
        String str = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void applyOwnerOnlyPermissions(File file, boolean isDirectory) {
        Object obj;
        String permissions = isDirectory ? "rwx------" : "rw-------";
        try {
            Result.Companion companion = Result.Companion;
            DesktopSecureTokenStore desktopSecureTokenStore = this;
            obj = Result.constructor-impl(Files.setPosixFilePermissions(file.toPath(), PosixFilePermissions.fromString(permissions)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            file.setReadable(false, false);
            file.setWritable(false, false);
            file.setExecutable(false, false);
            file.setReadable(true, true);
            file.setWritable(true, true);
            if (isDirectory) {
                file.setExecutable(true, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logFallbackUsage() {
        if (this.fallbackWarningLogged.compareAndSet(false, true)) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                String str = "Secret Service no está disponible; la sesión persistirá en " + getLocalFallbackDirectory().getAbsolutePath() + " con permisos exclusivos del usuario. Se requiere secret-tool y un proveedor freedesktop Secret Service iniciado y desbloqueado para usar el llavero del sistema.";
            }
        }
    }

    private final boolean isSecretToolAvailable() {
        List listSplit$default;
        Sequence sequenceAsSequence;
        Sequence sequenceFilter;
        Sequence<File> map;
        File configured = new File(this.secretToolExecutable);
        if (configured.isAbsolute() || StringsKt.contains$default(this.secretToolExecutable, File.separatorChar, false, 2, (Object) null)) {
            return configured.isFile() && configured.canExecute();
        }
        String str = System.getenv("PATH");
        if (str == null || (listSplit$default = StringsKt.split$default(str, new char[]{File.pathSeparatorChar}, false, 0, 6, (Object) null)) == null || (sequenceAsSequence = CollectionsKt.asSequence(listSplit$default)) == null || (sequenceFilter = SequencesKt.filter(sequenceAsSequence, DesktopSecureTokenStore::isSecretToolAvailable$lambda$0)) == null || (map = SequencesKt.map(sequenceFilter, (v1) -> {
            return isSecretToolAvailable$lambda$1(r1, v1);
        })) == null) {
            return false;
        }
        for (File it : map) {
            if (it.isFile() && it.canExecute()) {
                return true;
            }
        }
        return false;
    }

    private static final boolean isSecretToolAvailable$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !StringsKt.isBlank(it);
    }

    private static final File isSecretToolAvailable$lambda$1(DesktopSecureTokenStore this$0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new File(it, this$0.secretToolExecutable);
    }

    private final void saveWithDpapi(String key, String value) throws IOException {
        byte[] encrypted = Crypt32Util.cryptProtectData(StringsKt.encodeToByteArray(value));
        File target = dpapiFile(key);
        File temporary = new File(target.getParentFile(), target.getName() + ".tmp");
        Intrinsics.checkNotNull(encrypted);
        FilesKt.writeBytes(temporary, encrypted);
        Files.move(temporary.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }

    private final String readWithDpapi(String key) {
        File file = dpapiFile(key);
        if (!file.isFile()) {
            return null;
        }
        byte[] bArrCryptUnprotectData = Crypt32Util.cryptUnprotectData(FilesKt.readBytes(file));
        Intrinsics.checkNotNullExpressionValue(bArrCryptUnprotectData, "cryptUnprotectData(...)");
        return StringsKt.decodeToString(bArrCryptUnprotectData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File dpapiFile(String key) {
        File secureDir = new File(this.appDirectory, "secure");
        secureDir.mkdirs();
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(StringsKt.encodeToByteArray(key));
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        String digest = ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (v0) -> {
            return dpapiFile$lambda$1(v0);
        }, 30, (Object) null);
        return new File(secureDir, digest + ".bin");
    }

    private static final CharSequence dpapiFile$lambda$1(byte it) {
        Object[] objArr = {Byte.valueOf(it)};
        String str = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void saveWithMacKeychain(String key, String value) {
        byte[] service = StringsKt.encodeToByteArray(this.serviceName);
        byte[] account = StringsKt.encodeToByteArray(key);
        byte[] password = StringsKt.encodeToByteArray(value);
        MacKeychainItem existing = findMacKeychainItem(service, account);
        if (existing.getStatus() == 0) {
            Pointer it = existing.getPasswordData();
            if (it != null) {
                MacSecurity macSecurity = MacSecurity.INSTANCE;
                MacSecurity.getApi().SecKeychainItemFreeContent(null, it);
            }
            Pointer item = existing.getItem();
            if (item == null) {
                throw new IllegalStateException("Keychain no devolvió el elemento existente".toString());
            }
            MacSecurity macSecurity2 = MacSecurity.INSTANCE;
            int status = MacSecurity.getApi().SecKeychainItemModifyAttributesAndData(item, null, password.length, password);
            if (!(status == 0)) {
                throw new IllegalStateException(("Keychain rechazó la actualización (" + status + ")").toString());
            }
            return;
        }
        if (!(existing.getStatus() == ERR_SEC_ITEM_NOT_FOUND)) {
            throw new IllegalStateException(("Keychain rechazó la búsqueda (" + existing.getStatus() + ")").toString());
        }
        MacSecurity macSecurity3 = MacSecurity.INSTANCE;
        int status2 = MacSecurity.getApi().SecKeychainAddGenericPassword(null, service.length, service, account.length, account, password.length, password, null);
        if (!(status2 == 0)) {
            throw new IllegalStateException(("Keychain rechazó el guardado (" + status2 + ")").toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String readWithMacKeychain(String key) {
        MacKeychainItem result = findMacKeychainItem(StringsKt.encodeToByteArray(this.serviceName), StringsKt.encodeToByteArray(key));
        if (result.getStatus() == ERR_SEC_ITEM_NOT_FOUND) {
            return null;
        }
        if (!(result.getStatus() == 0)) {
            throw new IllegalStateException(("Keychain rechazó la lectura (" + result.getStatus() + ")").toString());
        }
        Pointer data = result.getPasswordData();
        if (data == null) {
            throw new IllegalStateException("Keychain no devolvió los datos".toString());
        }
        try {
            byte[] byteArray = data.getByteArray(0L, result.getPasswordLength());
            Intrinsics.checkNotNullExpressionValue(byteArray, "getByteArray(...)");
            String strDecodeToString = StringsKt.decodeToString(byteArray);
            MacSecurity macSecurity = MacSecurity.INSTANCE;
            return strDecodeToString;
        } finally {
            MacSecurity macSecurity2 = MacSecurity.INSTANCE;
            MacSecurity.getApi().SecKeychainItemFreeContent(null, data);
        }
    }

    private final void clearMacKeychain(String key) {
        MacKeychainItem result = findMacKeychainItem(StringsKt.encodeToByteArray(this.serviceName), StringsKt.encodeToByteArray(key));
        if (result.getStatus() == ERR_SEC_ITEM_NOT_FOUND) {
            return;
        }
        if (!(result.getStatus() == 0)) {
            throw new IllegalStateException(("Keychain rechazó la búsqueda (" + result.getStatus() + ")").toString());
        }
        Pointer it = result.getPasswordData();
        if (it != null) {
            MacSecurity macSecurity = MacSecurity.INSTANCE;
            MacSecurity.getApi().SecKeychainItemFreeContent(null, it);
        }
        Pointer item = result.getItem();
        if (item == null) {
            throw new IllegalStateException("Keychain no devolvió el elemento a eliminar".toString());
        }
        MacSecurity macSecurity2 = MacSecurity.INSTANCE;
        int status = MacSecurity.getApi().SecKeychainItemDelete(item);
        if (!(status == 0 || status == ERR_SEC_ITEM_NOT_FOUND)) {
            throw new IllegalStateException(("Keychain rechazó la eliminación (" + status + ")").toString());
        }
    }

    private static MacKeychainItem findMacKeychainItem(byte[] service, byte[] account) {
        IntByReference passwordLength = new IntByReference();
        PointerByReference passwordData = new PointerByReference();
        PointerByReference item = new PointerByReference();
        MacSecurity macSecurity = MacSecurity.INSTANCE;
        int status = MacSecurity.getApi().SecKeychainFindGenericPassword(null, service.length, service, account.length, account, passwordLength, passwordData, item);
        return new MacKeychainItem(status, passwordLength.getValue(), passwordData.getValue(), item.getValue());
    }

    private final void saveWithSecretService(String key, String value) throws InterruptedException, IOException {
        ProcessResult result = runProcess(CollectionsKt.listOf(new String[]{this.secretToolExecutable, "store", "--label=Kawaii Animes", "service", this.serviceName, "account", key}), value);
        if (!(result.getExitCode() == 0)) {
            throw new IllegalStateException(("Secret Service rechazó el guardado (" + result.getExitCode() + ")").toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProcessResult runProcess(List<String> args, String stdin) throws InterruptedException, IOException {
        Process process = new ProcessBuilder(args).redirectErrorStream(true).start();
        OutputStream outputStream = process.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, Charsets.UTF_8), 8192);
        Throwable th = null;
        try {
            try {
                BufferedWriter writer = bufferedWriter;
                if (stdin != null) {
                    writer.write(stdin);
                }
                writer.newLine();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedWriter, (Throwable) null);
                if (!process.waitFor(this.processTimeoutMillis, TimeUnit.MILLISECONDS)) {
                    process.destroyForcibly();
                    process.waitFor();
                    throw new IllegalStateException("El almacén seguro no respondió".toString());
                }
                int iExitValue = process.exitValue();
                InputStream inputStream = process.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), 8192);
                Throwable th2 = null;
                try {
                    try {
                        String text = TextStreamsKt.readText(bufferedReader);
                        CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                        return new ProcessResult(iExitValue, text);
                    } catch (Throwable th3) {
                        th2 = null;
                        throw th3;
                    }
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(bufferedReader, th2);
                    throw th4;
                }
            } catch (Throwable th5) {
                th = null;
                throw th5;
            }
        } catch (Throwable th6) {
            CloseableKt.closeFinally(bufferedWriter, th);
            throw th6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$ProcessResult.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$ProcessResult;", "", "exitCode", "", "output", "", "<init>", "(ILjava/lang/String;)V", "getExitCode", "()I", "getOutput", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
    static final /* data */ class ProcessResult {
        private final int exitCode;
        private final String output;

        private int component1() {
            return this.exitCode;
        }

        private String component2() {
            return this.output;
        }

        private static ProcessResult copy(int exitCode, String output) {
            Intrinsics.checkNotNullParameter(output, "output");
            return new ProcessResult(exitCode, output);
        }

        public final String toString() {
            return "ProcessResult(exitCode=" + this.exitCode + ", output=" + this.output + ")";
        }

        public final int hashCode() {
            return (Integer.hashCode(this.exitCode) * 31) + this.output.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProcessResult)) {
                return false;
            }
            ProcessResult processResult = (ProcessResult) other;
            return this.exitCode == processResult.exitCode && Intrinsics.areEqual(this.output, processResult.output);
        }

        public ProcessResult(int exitCode, String output) {
            Intrinsics.checkNotNullParameter(output, "output");
            this.exitCode = exitCode;
            this.output = output;
        }

        public final int getExitCode() {
            return this.exitCode;
        }

        public final String getOutput() {
            return this.output;
        }

        private static /* synthetic */ ProcessResult copy$default$183cda11(ProcessResult processResult, int i, String str, int i2) {
            if ((i2 & 1) != 0) {
                i = processResult.exitCode;
            }
            if ((i2 & 2) != 0) {
                str = processResult.output;
            }
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "output");
            return new ProcessResult(i, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacKeychainItem.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacKeychainItem;", "", "status", "", "passwordLength", "passwordData", "Lcom/sun/jna/Pointer;", "item", "<init>", "(IILcom/sun/jna/Pointer;Lcom/sun/jna/Pointer;)V", "getStatus", "()I", "getPasswordLength", "getPasswordData", "()Lcom/sun/jna/Pointer;", "getItem", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp"})
    static final /* data */ class MacKeychainItem {
        private final int status;
        private final int passwordLength;
        private final Pointer passwordData;
        private final Pointer item;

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

        private static MacKeychainItem copy(int status, int passwordLength, Pointer passwordData, Pointer item) {
            return new MacKeychainItem(status, passwordLength, passwordData, item);
        }

        public final String toString() {
            return "MacKeychainItem(status=" + this.status + ", passwordLength=" + this.passwordLength + ", passwordData=" + this.passwordData + ", item=" + this.item + ")";
        }

        public final int hashCode() {
            return (((((Integer.hashCode(this.status) * 31) + Integer.hashCode(this.passwordLength)) * 31) + (this.passwordData == null ? 0 : this.passwordData.hashCode())) * 31) + (this.item == null ? 0 : this.item.hashCode());
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MacKeychainItem)) {
                return false;
            }
            MacKeychainItem macKeychainItem = (MacKeychainItem) other;
            return this.status == macKeychainItem.status && this.passwordLength == macKeychainItem.passwordLength && Intrinsics.areEqual(this.passwordData, macKeychainItem.passwordData) && Intrinsics.areEqual(this.item, macKeychainItem.item);
        }

        public MacKeychainItem(int status, int passwordLength, Pointer passwordData, Pointer item) {
            this.status = status;
            this.passwordLength = passwordLength;
            this.passwordData = passwordData;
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

        private static /* synthetic */ MacKeychainItem copy$default$610fa496(MacKeychainItem macKeychainItem, int i, int i2, Pointer pointer, Pointer pointer2, int i3) {
            if ((i3 & 1) != 0) {
                i = macKeychainItem.status;
            }
            if ((i3 & 2) != 0) {
                i2 = macKeychainItem.passwordLength;
            }
            if ((i3 & 4) != 0) {
                pointer = macKeychainItem.passwordData;
            }
            if ((i3 & 8) != 0) {
                pointer2 = macKeychainItem.item;
            }
            return new MacKeychainItem(i, i2, pointer, pointer2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DesktopSecureTokenStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacSecurity.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacSecurity;", "", "<init>", "()V", "api", "Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacSecurityLibrary;", "getApi", "()Lcom/darkdeveloper/kawaiianimes/data/security/DesktopSecureTokenStore$MacSecurityLibrary;", "api$delegate", "Lkotlin/Lazy;", "KawaiiAnimesKMP:composeApp"})
    static final class MacSecurity {
        public static final MacSecurity INSTANCE = new MacSecurity();

        /* JADX INFO: renamed from: api$delegate, reason: from kotlin metadata */
        private static final Lazy api = LazyKt.lazy(MacSecurity::api_delegate$lambda$0);

        private MacSecurity() {
        }

        public static MacSecurityLibrary getApi() {
            Object value = api.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (MacSecurityLibrary) value;
        }

        private static final MacSecurityLibrary api_delegate$lambda$0() {
            return (MacSecurityLibrary) Native.load("Security", MacSecurityLibrary.class);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0174  */
    private DesktopSecureTokenStore(DataStore<Preferences> dataStore, File appDirectory, String secretToolExecutable, DesktopOperatingSystem operatingSystem, long processTimeoutMillis) {
        boolean z;
        boolean z2;
        List listSplit$default;
        Sequence sequenceAsSequence;
        Sequence sequenceFilter;
        Sequence map;
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        Intrinsics.checkNotNullParameter(appDirectory, "appDirectory");
        Intrinsics.checkNotNullParameter(secretToolExecutable, "secretToolExecutable");
        Intrinsics.checkNotNullParameter(operatingSystem, "operatingSystem");
        this.dataStore = dataStore;
        this.appDirectory = appDirectory;
        this.secretToolExecutable = secretToolExecutable;
        this.operatingSystem = operatingSystem;
        this.processTimeoutMillis = processTimeoutMillis;
        this.log = Logger.Companion.withTag("SecureStore:Desktop");
        this.lock = new Object();
        this.memoryCache = new LinkedHashMap();
        this.serviceName = "com.darkdeveloper.kawaiianimes." + this.appDirectory.getName();
        this.fallbackWarningLogged = new AtomicBoolean(false);
        this.backgroundScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.migrationsInProgress = ConcurrentHashMap.newKeySet();
        if (this.operatingSystem == DesktopOperatingSystem.LINUX) {
            File file = new File(this.secretToolExecutable);
            if (!file.isAbsolute() && !StringsKt.contains$default(this.secretToolExecutable, File.separatorChar, false, 2, (Object) null)) {
                String str = System.getenv("PATH");
                if (str != null && (listSplit$default = StringsKt.split$default(str, new char[]{File.pathSeparatorChar}, false, 0, 6, (Object) null)) != null && (sequenceAsSequence = CollectionsKt.asSequence(listSplit$default)) != null && (sequenceFilter = SequencesKt.filter(sequenceAsSequence, DesktopSecureTokenStore::isSecretToolAvailable$lambda$0)) != null && (map = SequencesKt.map(sequenceFilter, (v1) -> {
                    return isSecretToolAvailable$lambda$1(r2, v1);
                })) != null) {
                    Iterator it = map.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = false;
                            break;
                        }
                        File file2 = (File) it.next();
                        if (file2.isFile() && file2.canExecute()) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
            } else {
                z2 = file.isFile() && file.canExecute();
            }
            if (z2) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.secretToolInstalled = z;
        this._linuxStorageStatus = StateFlowKt.MutableStateFlow(this.operatingSystem != DesktopOperatingSystem.LINUX ? LinuxSecureStorageStatus.NOT_APPLICABLE : !this.secretToolInstalled ? LinuxSecureStorageStatus.TOOL_MISSING : LinuxSecureStorageStatus.CHECKING);
        this.linuxStorageStatus = FlowKt.asStateFlow(this._linuxStorageStatus);
    }

    private final void saveWithLinuxFallback(String key, String value) {
        Path pathCreateTempFile;
        synchronized (this.lock) {
            Path path = getLocalFallbackDirectory().toPath();
            Files.createDirectories(path, new FileAttribute[0]);
            File file = path.toFile();
            Intrinsics.checkNotNullExpressionValue(file, "toFile(...)");
            applyOwnerOnlyPermissions(file, true);
            try {
                pathCreateTempFile = Files.createTempFile(path, ".secret-", ".tmp", PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")));
            } catch (UnsupportedOperationException unused) {
                pathCreateTempFile = Files.createTempFile(path, ".secret-", ".tmp", new FileAttribute[0]);
            }
            Path path2 = pathCreateTempFile;
            try {
                File file2 = path2.toFile();
                Intrinsics.checkNotNullExpressionValue(file2, "toFile(...)");
                applyOwnerOnlyPermissions(file2, false);
                Files.write(path2, StringsKt.encodeToByteArray(value), StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
                Path path3 = localFallbackFile(key).toPath();
                try {
                    Files.move(path2, path3, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                } catch (AtomicMoveNotSupportedException unused2) {
                    Files.move(path2, path3, StandardCopyOption.REPLACE_EXISTING);
                }
                File file3 = path3.toFile();
                Intrinsics.checkNotNullExpressionValue(file3, "toFile(...)");
                applyOwnerOnlyPermissions(file3, false);
                Files.deleteIfExists(path2);
                Files.deleteIfExists(deletionMarkerFile(key).toPath());
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                Files.deleteIfExists(path2);
                throw th;
            }
        }
        if (this.secretToolInstalled) {
            migrateLocalFallbackInBackground(key, value);
        } else {
            this._linuxStorageStatus.setValue(LinuxSecureStorageStatus.TOOL_MISSING);
            logFallbackUsage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String readWithLinuxFallback(String key) {
        String fallback;
        Object obj;
        if (deletionMarkerFile(key).isFile()) {
            return null;
        }
        synchronized (this.lock) {
            fallback = readLocalFallback(key);
        }
        if (fallback != null) {
            if (this.secretToolInstalled) {
                migrateLocalFallbackInBackground(key, fallback);
            } else {
                logFallbackUsage();
            }
            return fallback;
        }
        if (!this.secretToolInstalled) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(readWithSecretService(key));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        if (Result.isSuccess-impl(obj2)) {
            this._linuxStorageStatus.setValue(LinuxSecureStorageStatus.KEYRING_AVAILABLE);
        }
        Throwable error = Result.exceptionOrNull-impl(obj2);
        if (error != null) {
            this._linuxStorageStatus.setValue(LinuxSecureStorageStatus.USING_LOCAL_FALLBACK);
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                String str = "Secret Service no pudo leer '" + key + "': " + error.getMessage();
            }
            logFallbackUsage();
        }
        return (String) (Result.isFailure-impl(obj2) ? null : obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String readWithSecretService(String key) throws InterruptedException, IOException {
        ProcessResult result = runProcess(CollectionsKt.listOf(new String[]{this.secretToolExecutable, "lookup", "service", this.serviceName, "account", key}), null);
        if (result.getExitCode() != 0) {
            return null;
        }
        String strTrimEnd = StringsKt.trimEnd(result.getOutput(), new char[]{'\r', '\n'});
        return strTrimEnd.length() == 0 ? null : strTrimEnd;
    }

    public static final /* synthetic */ void access$saveWithDpapi(DesktopSecureTokenStore $this, String key, String value) throws IOException {
        byte[] bArrCryptProtectData = Crypt32Util.cryptProtectData(StringsKt.encodeToByteArray(value));
        File fileDpapiFile = $this.dpapiFile(key);
        File file = new File(fileDpapiFile.getParentFile(), fileDpapiFile.getName() + ".tmp");
        Intrinsics.checkNotNull(bArrCryptProtectData);
        FilesKt.writeBytes(file, bArrCryptProtectData);
        Files.move(file.toPath(), fileDpapiFile.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }

    public static final /* synthetic */ void access$saveWithMacKeychain(DesktopSecureTokenStore $this, String key, String value) {
        byte[] bArrEncodeToByteArray = StringsKt.encodeToByteArray($this.serviceName);
        byte[] bArrEncodeToByteArray2 = StringsKt.encodeToByteArray(key);
        byte[] bArrEncodeToByteArray3 = StringsKt.encodeToByteArray(value);
        MacKeychainItem macKeychainItemFindMacKeychainItem = findMacKeychainItem(bArrEncodeToByteArray, bArrEncodeToByteArray2);
        if (macKeychainItemFindMacKeychainItem.getStatus() != 0) {
            if (!(macKeychainItemFindMacKeychainItem.getStatus() == ERR_SEC_ITEM_NOT_FOUND)) {
                throw new IllegalStateException(("Keychain rechazó la búsqueda (" + macKeychainItemFindMacKeychainItem.getStatus() + ")").toString());
            }
            MacSecurity macSecurity = MacSecurity.INSTANCE;
            int iSecKeychainAddGenericPassword = MacSecurity.getApi().SecKeychainAddGenericPassword(null, bArrEncodeToByteArray.length, bArrEncodeToByteArray, bArrEncodeToByteArray2.length, bArrEncodeToByteArray2, bArrEncodeToByteArray3.length, bArrEncodeToByteArray3, null);
            if (!(iSecKeychainAddGenericPassword == 0)) {
                throw new IllegalStateException(("Keychain rechazó el guardado (" + iSecKeychainAddGenericPassword + ")").toString());
            }
            return;
        }
        Pointer passwordData = macKeychainItemFindMacKeychainItem.getPasswordData();
        if (passwordData != null) {
            MacSecurity macSecurity2 = MacSecurity.INSTANCE;
            MacSecurity.getApi().SecKeychainItemFreeContent(null, passwordData);
        }
        Pointer item = macKeychainItemFindMacKeychainItem.getItem();
        if (item == null) {
            throw new IllegalStateException("Keychain no devolvió el elemento existente".toString());
        }
        MacSecurity macSecurity3 = MacSecurity.INSTANCE;
        int iSecKeychainItemModifyAttributesAndData = MacSecurity.getApi().SecKeychainItemModifyAttributesAndData(item, null, bArrEncodeToByteArray3.length, bArrEncodeToByteArray3);
        if (!(iSecKeychainItemModifyAttributesAndData == 0)) {
            throw new IllegalStateException(("Keychain rechazó la actualización (" + iSecKeychainItemModifyAttributesAndData + ")").toString());
        }
    }

    public static final /* synthetic */ void access$saveWithLinuxFallback(DesktopSecureTokenStore $this, String key, String value) {
        Path pathCreateTempFile;
        synchronized ($this.lock) {
            Path path = $this.getLocalFallbackDirectory().toPath();
            Files.createDirectories(path, new FileAttribute[0]);
            File file = path.toFile();
            Intrinsics.checkNotNullExpressionValue(file, "toFile(...)");
            $this.applyOwnerOnlyPermissions(file, true);
            try {
                pathCreateTempFile = Files.createTempFile(path, ".secret-", ".tmp", PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")));
            } catch (UnsupportedOperationException unused) {
                pathCreateTempFile = Files.createTempFile(path, ".secret-", ".tmp", new FileAttribute[0]);
            }
            Path path2 = pathCreateTempFile;
            try {
                File file2 = path2.toFile();
                Intrinsics.checkNotNullExpressionValue(file2, "toFile(...)");
                $this.applyOwnerOnlyPermissions(file2, false);
                Files.write(path2, StringsKt.encodeToByteArray(value), StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
                Path path3 = $this.localFallbackFile(key).toPath();
                try {
                    Files.move(path2, path3, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                } catch (AtomicMoveNotSupportedException unused2) {
                    Files.move(path2, path3, StandardCopyOption.REPLACE_EXISTING);
                }
                File file3 = path3.toFile();
                Intrinsics.checkNotNullExpressionValue(file3, "toFile(...)");
                $this.applyOwnerOnlyPermissions(file3, false);
                Files.deleteIfExists(path2);
                Files.deleteIfExists($this.deletionMarkerFile(key).toPath());
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                Files.deleteIfExists(path2);
                throw th;
            }
        }
        if ($this.secretToolInstalled) {
            $this.migrateLocalFallbackInBackground(key, value);
        } else {
            $this._linuxStorageStatus.setValue(LinuxSecureStorageStatus.TOOL_MISSING);
            $this.logFallbackUsage();
        }
    }

    public static final /* synthetic */ String access$readWithDpapi(DesktopSecureTokenStore $this, String key) {
        File fileDpapiFile = $this.dpapiFile(key);
        if (!fileDpapiFile.isFile()) {
            return null;
        }
        byte[] bArrCryptUnprotectData = Crypt32Util.cryptUnprotectData(FilesKt.readBytes(fileDpapiFile));
        Intrinsics.checkNotNullExpressionValue(bArrCryptUnprotectData, "cryptUnprotectData(...)");
        return StringsKt.decodeToString(bArrCryptUnprotectData);
    }

    public static final /* synthetic */ void access$clearMacKeychain(DesktopSecureTokenStore $this, String key) {
        MacKeychainItem macKeychainItemFindMacKeychainItem = findMacKeychainItem(StringsKt.encodeToByteArray($this.serviceName), StringsKt.encodeToByteArray(key));
        if (macKeychainItemFindMacKeychainItem.getStatus() != ERR_SEC_ITEM_NOT_FOUND) {
            if (!(macKeychainItemFindMacKeychainItem.getStatus() == 0)) {
                throw new IllegalStateException(("Keychain rechazó la búsqueda (" + macKeychainItemFindMacKeychainItem.getStatus() + ")").toString());
            }
            Pointer passwordData = macKeychainItemFindMacKeychainItem.getPasswordData();
            if (passwordData != null) {
                MacSecurity macSecurity = MacSecurity.INSTANCE;
                MacSecurity.getApi().SecKeychainItemFreeContent(null, passwordData);
            }
            Pointer item = macKeychainItemFindMacKeychainItem.getItem();
            if (item == null) {
                throw new IllegalStateException("Keychain no devolvió el elemento a eliminar".toString());
            }
            MacSecurity macSecurity2 = MacSecurity.INSTANCE;
            int iSecKeychainItemDelete = MacSecurity.getApi().SecKeychainItemDelete(item);
            if (!(iSecKeychainItemDelete == 0 || iSecKeychainItemDelete == ERR_SEC_ITEM_NOT_FOUND)) {
                throw new IllegalStateException(("Keychain rechazó la eliminación (" + iSecKeychainItemDelete + ")").toString());
            }
        }
    }

    public static final /* synthetic */ void access$writeDeletionMarker(DesktopSecureTokenStore $this, String key) {
        File localFallbackDirectory = $this.getLocalFallbackDirectory();
        localFallbackDirectory.mkdirs();
        $this.applyOwnerOnlyPermissions(localFallbackDirectory, true);
        File fileDeletionMarkerFile = $this.deletionMarkerFile(key);
        FilesKt.writeText(fileDeletionMarkerFile, "deleted", Charsets.UTF_8);
        $this.applyOwnerOnlyPermissions(fileDeletionMarkerFile, false);
    }

    public static final /* synthetic */ void access$clearLocalFallback(DesktopSecureTokenStore $this, String key) throws IOException {
        Files.deleteIfExists($this.localFallbackFile(key).toPath());
    }

    public static final /* synthetic */ void access$saveWithSecretService(DesktopSecureTokenStore $this, String key, String value) throws InterruptedException, IOException {
        ProcessResult processResultRunProcess = $this.runProcess(CollectionsKt.listOf(new String[]{$this.secretToolExecutable, "store", "--label=Kawaii Animes", "service", $this.serviceName, "account", key}), value);
        if (!(processResultRunProcess.getExitCode() == 0)) {
            throw new IllegalStateException(("Secret Service rechazó el guardado (" + processResultRunProcess.getExitCode() + ")").toString());
        }
    }
}
