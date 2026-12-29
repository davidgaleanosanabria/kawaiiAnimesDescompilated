package com.darkdeveloper.kawaiianimes.data.session;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: SavedAccountsManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000f0\u0016J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010\u001dJ$\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010 J\u000e\u0010\"\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010#J\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010%\u001a\u0004\u0018\u00010\u001bH\u0002J\u000e\u0010&\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010#J\f\u0010'\u001a\u00020\u0017*\u00020\u0010H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b*\u0012\b\b+\u0012\u0004\b\u0003\u0010\u0000¨\u0006)"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager;", "", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "secureTokenStore", "Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;", "<init>", "(Landroidx/datastore/core/DataStore;Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;)V", "log", "Lco/touchlab/kermit/Logger;", "json", "Lkotlinx/serialization/json/Json;", "accountsState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/darkdeveloper/kawaiianimes/data/session/StoredAccount;", "accountsMutex", "Lkotlinx/coroutines/sync/Mutex;", "accountsLoaded", "", "observeSavedAccounts", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccount;", "saveAccount", "", "email", "", "password", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCredentials", "Lkotlin/Pair;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAccount", "clearAllAccounts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decodeAccounts", "raw", "ensureAccountsLoaded", "toPublic", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nSavedAccountsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedAccountsManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 5 Json.kt\nkotlinx/serialization/json/Json\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n133#2,2:213\n135#2:224\n102#2,2:233\n104#2:244\n164#2,2:247\n166#2:258\n71#2,2:268\n73#2:279\n71#2,2:292\n73#2:303\n133#2,2:305\n135#2:316\n102#2,2:325\n104#2:336\n31#3,9:215\n31#3,9:235\n31#3,9:249\n31#3,9:270\n31#3,9:294\n31#3,9:307\n31#3,9:327\n117#4,7:225\n125#4,2:245\n117#4,7:260\n125#4,2:280\n117#4,10:282\n117#4,7:317\n125#4,2:337\n205#5:232\n205#5:267\n222#5:304\n205#5:324\n1#6:259\n*S KotlinDebug\n*F\n+ 1 SavedAccountsManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager\n*L\n94#1:213,2\n94#1:224\n115#1:233,2\n115#1:244\n118#1:247,2\n118#1:258\n143#1:268,2\n143#1:279\n157#1:292,2\n157#1:303\n171#1:305,2\n171#1:316\n198#1:325,2\n198#1:336\n94#1:215,9\n115#1:235,9\n118#1:249,9\n143#1:270,9\n157#1:294,9\n171#1:307,9\n198#1:327,9\n100#1:225,7\n100#1:245,2\n138#1:260,7\n138#1:280,2\n152#1:282,10\n179#1:317,7\n179#1:337,2\n112#1:232\n141#1:267\n169#1:304\n192#1:324\n*E\n"})
public final class SavedAccountsManager {
    private static Companion Companion;
    private final DataStore<Preferences> dataStore;
    private final SecureTokenStore secureTokenStore;
    private final Logger log;
    private final Json json;
    private final MutableStateFlow<List<StoredAccount>> accountsState;
    private final Mutex accountsMutex;
    private boolean accountsLoaded;

    @JvmField
    private static int $stable;
    private static final Preferences.Key<String> KEY_SAVED_ACCOUNTS;
    private static final String SECURE_ACCOUNTS_KEY = "quick_login_accounts";
    private static final int MAX_SAVED_ACCOUNTS = 5;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$clearAllAccounts$1, reason: invalid class name */
    /* JADX INFO: compiled from: SavedAccountsManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$clearAllAccounts$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "SavedAccountsManager.kt", l = {151, 217, 153, 154}, nl = {152, 218, 154, 155}, i = {1, 2, 3}, s = {"L$0", "L$0", "L$0"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m = "clearAllAccounts", c = "com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Mutex L$0$5f790d9c;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return SavedAccountsManager.this.clearAllAccounts((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$ensureAccountsLoaded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SavedAccountsManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$ensureAccountsLoaded$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "SavedAccountsManager.kt", l = {217, 183, 185, 190, 197}, nl = {218, 182, 186, 194, 198}, i = {0, 1, 1, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$ensureAccountsLoaded_u24lambda_u240_u240", "$this$withLock_u24default$iv", "secureRaw", "$this$withLock_u24default$iv", "legacyRaw", "accounts", "secureRaw", "$this$ensureAccountsLoaded_u24lambda_u240_u241", "$this$withLock_u24default$iv", "legacyRaw", "accounts", "secureRaw"}, m = "ensureAccountsLoaded", c = "com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager", v = 2)
    static final class C02791 extends ContinuationImpl {
        Mutex L$0$5f790d9c;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        /* synthetic */ Object result;
        int label;

        C02791(Continuation<? super C02791> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return SavedAccountsManager.this.ensureAccountsLoaded((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$getCredentials$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SavedAccountsManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$getCredentials$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "SavedAccountsManager.kt", l = {127}, nl = {128}, i = {0}, s = {"L$0"}, n = {"email"}, m = "getCredentials", c = "com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager", v = 2)
    static final class C02801 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C02801(Continuation<? super C02801> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return SavedAccountsManager.this.getCredentials(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$removeAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SavedAccountsManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$removeAccount$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "SavedAccountsManager.kt", l = {137, 217, 141}, nl = {138, 218, 142}, i = {0, 1, 1, 2, 2, 2}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2"}, n = {"email", "email", "$this$withLock_u24default$iv", "email", "$this$withLock_u24default$iv", "accounts"}, m = "removeAccount", c = "com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager", v = 2)
    static final class C02821 extends ContinuationImpl {
        Object L$0;
        Mutex L$1$5f790d9c;
        Object L$2;
        /* synthetic */ Object result;
        int label;

        C02821(Continuation<? super C02821> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return SavedAccountsManager.this.removeAccount(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$saveAccount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SavedAccountsManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$saveAccount$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "SavedAccountsManager.kt", l = {99, 229, 113}, nl = {100, 230, 114}, i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, n = {"email", "password", "email", "password", "$this$withLock_u24default$iv", "email", "password", "$this$withLock_u24default$iv", "accounts", "trimmed", "jsonStr"}, m = "saveAccount", c = "com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager", v = 2)
    static final class C02831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Mutex L$2$5f790d9c;
        Object L$3;
        Object L$4;
        Object L$5;
        /* synthetic */ Object result;
        int label;

        C02831(Continuation<? super C02831> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return SavedAccountsManager.this.saveAccount(null, null, (Continuation) this);
        }
    }

    public SavedAccountsManager(DataStore<Preferences> dataStore, SecureTokenStore secureTokenStore) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        Intrinsics.checkNotNullParameter(secureTokenStore, "secureTokenStore");
        this.dataStore = dataStore;
        this.secureTokenStore = secureTokenStore;
        this.log = Logger.Companion.withTag("QuickLogin");
        this.json = JsonKt.Json$default((Json) null, SavedAccountsManager::json$lambda$0, 1, (Object) null);
        this.accountsState = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.accountsMutex = MutexKt.Mutex$default(false, 1, (Object) null);
    }

    private static final Unit json$lambda$0(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: SavedAccountsManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$Companion;", "", "<init>", "()V", "KEY_SAVED_ACCOUNTS", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "SECURE_ACCOUNTS_KEY", "MAX_SAVED_ACCOUNTS", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion((byte) 0);
        KEY_SAVED_ACCOUNTS = PreferencesKeys.stringKey("saved_accounts_json");
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$observeSavedAccounts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SavedAccountsManager.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$observeSavedAccounts$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccount;"})
    @DebugMetadata(f = "SavedAccountsManager.kt", l = {80, 81}, nl = {81, 86}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"$this$flow", "$this$flow"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$observeSavedAccounts$1", v = 2)
    @SourceDebugExtension({"SMAP\nSavedAccountsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedAccountsManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$observeSavedAccounts$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,212:1\n49#2:213\n51#2:217\n45#3:214\n49#3:216\n105#4:215\n*S KotlinDebug\n*F\n+ 1 SavedAccountsManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$observeSavedAccounts$1\n*L\n81#1:213\n81#1:217\n81#1:214\n81#1:216\n81#1:215\n*E\n"})
    static final class C02811 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends SavedAccount>>, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        C02811(Continuation<? super C02811> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c02811 = SavedAccountsManager.this.new C02811(continuation);
            c02811.L$0 = value;
            return c02811;
        }

        private Object invoke(FlowCollector<? super List<SavedAccount>> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0089  */
        public final Object invokeSuspend(Object $result) {
            Flow $this$map$iv;
            FlowCollector $this$flow = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.L$0 = $this$flow;
                    this.label = 1;
                    if (SavedAccountsManager.this.ensureAccountsLoaded((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$map$iv = SavedAccountsManager.this.accountsState;
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$flow);
                    this.label = 2;
                    if (FlowKt.emitAll($this$flow, new SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1($this$map$iv, SavedAccountsManager.this), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    $this$map$iv = SavedAccountsManager.this.accountsState;
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$flow);
                    this.label = 2;
                    if (FlowKt.emitAll($this$flow, new SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$$inlined$map$1($this$map$iv, SavedAccountsManager.this), (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((FlowCollector) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Flow<List<SavedAccount>> observeSavedAccounts() {
        return FlowKt.flow(new C02811(null));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0105  */
    /* JADX WARN: Code duplicated, block: B:30:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:36:0x0245 A[Catch: all -> 0x026e, Exception -> 0x0278, TryCatch #1 {all -> 0x026e, blocks: (B:28:0x0128, B:34:0x0210, B:36:0x0245, B:37:0x0260, B:33:0x020b), top: B:48:0x0042, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object saveAccount(String email, String password, Continuation<? super Unit> continuation) {
        C02831 c02831;
        String jsonStr;
        List trimmed;
        BaseLogger this_$iv$iv;
        SecureTokenStore secureTokenStore;
        C02831 c02832;
        Continuation<? super Unit> continuation2;
        C02831 c02833;
        if (continuation instanceof C02831) {
            C02831 c02834 = (C02831) continuation;
            c02831 = c02834;
            if ((c02834.label & Integer.MIN_VALUE) != 0) {
                c02831.label -= Integer.MIN_VALUE;
            } else {
                c02831 = new C02831(continuation);
            }
        } else {
            c02831 = new C02831(continuation);
        }
        Object $result = c02831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (c02831.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        if (StringsKt.isBlank(email) || StringsKt.isBlank(password)) {
                            BaseLogger baseLogger = this.log;
                            baseLogger.getTag();
                            BaseLogger this_$iv$iv2 = baseLogger;
                            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn);
                            return Unit.INSTANCE;
                        }
                        C02831 c02835 = c02831;
                        c02835.L$0 = email;
                        c02831.L$1 = password;
                        c02831.label = 1;
                        if (ensureAccountsLoaded(c02835) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        continuation2 = this.accountsMutex;
                        continuation = continuation2;
                        c02833 = c02831;
                        c02833.L$0 = email;
                        c02831.L$1 = password;
                        c02831.L$2$5f790d9c = continuation;
                        c02831.label = 2;
                        if (continuation2.lock((Object) null, c02833) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        List accounts = CollectionsKt.toMutableList((Collection) this.accountsState.getValue());
                        String str = email;
                        CollectionsKt.removeAll(accounts, (v1) -> {
                            return saveAccount$lambda$1$0(r1, v1);
                        });
                        accounts.add(0, new StoredAccount(email, password, (String) null, 4));
                        trimmed = CollectionsKt.take(accounts, 5);
                        Json this_$iv = this.json;
                        this_$iv.getSerializersModule();
                        jsonStr = this_$iv.encodeToString(new ArrayListSerializer(StoredAccount.INSTANCE.serializer()), trimmed);
                        secureTokenStore = this.secureTokenStore;
                        c02832 = c02831;
                        c02832.L$0 = email;
                        c02831.L$1 = SpillingKt.nullOutSpilledVariable(password);
                        c02831.L$2$5f790d9c = continuation;
                        c02831.L$3 = SpillingKt.nullOutSpilledVariable(accounts);
                        c02831.L$4 = trimmed;
                        c02831.L$5 = jsonStr;
                        c02831.label = 3;
                        if (secureTokenStore.saveSecret(SECURE_ACCOUNTS_KEY, jsonStr, c02832) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.accountsState.setValue(trimmed);
                        BaseLogger baseLogger2 = this.log;
                        baseLogger2.getTag();
                        this_$iv$iv = baseLogger2;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str2 = "Cuenta guardada: " + StringsKt.substringBefore$default(email, "@", (String) null, 2, (Object) null) + "*** (total: " + trimmed.size() + ", json=" + jsonStr.length() + " chars)";
                        }
                        Unit unit = Unit.INSTANCE;
                        continuation.unlock((Object) null);
                        return Unit.INSTANCE;
                    case 1:
                        password = (String) c02831.L$1;
                        email = (String) c02831.L$0;
                        ResultKt.throwOnFailure($result);
                        continuation2 = this.accountsMutex;
                        continuation = continuation2;
                        c02833 = c02831;
                        c02833.L$0 = email;
                        c02831.L$1 = password;
                        c02831.L$2$5f790d9c = continuation;
                        c02831.label = 2;
                        if (continuation2.lock((Object) null, c02833) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        List accounts2 = CollectionsKt.toMutableList((Collection) this.accountsState.getValue());
                        String str3 = email;
                        CollectionsKt.removeAll(accounts2, (v1) -> {
                            return saveAccount$lambda$1$0(r1, v1);
                        });
                        accounts2.add(0, new StoredAccount(email, password, (String) null, 4));
                        trimmed = CollectionsKt.take(accounts2, 5);
                        Json this_$iv2 = this.json;
                        this_$iv2.getSerializersModule();
                        jsonStr = this_$iv2.encodeToString(new ArrayListSerializer(StoredAccount.INSTANCE.serializer()), trimmed);
                        secureTokenStore = this.secureTokenStore;
                        c02832 = c02831;
                        c02832.L$0 = email;
                        c02831.L$1 = SpillingKt.nullOutSpilledVariable(password);
                        c02831.L$2$5f790d9c = continuation;
                        c02831.L$3 = SpillingKt.nullOutSpilledVariable(accounts2);
                        c02831.L$4 = trimmed;
                        c02831.L$5 = jsonStr;
                        c02831.label = 3;
                        if (secureTokenStore.saveSecret(SECURE_ACCOUNTS_KEY, jsonStr, c02832) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.accountsState.setValue(trimmed);
                        BaseLogger baseLogger3 = this.log;
                        baseLogger3.getTag();
                        this_$iv$iv = baseLogger3;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str4 = "Cuenta guardada: " + StringsKt.substringBefore$default(email, "@", (String) null, 2, (Object) null) + "*** (total: " + trimmed.size() + ", json=" + jsonStr.length() + " chars)";
                        }
                        Unit unit2 = Unit.INSTANCE;
                        continuation.unlock((Object) null);
                        return Unit.INSTANCE;
                    case 2:
                        continuation = c02831.L$2$5f790d9c;
                        password = (String) c02831.L$1;
                        email = (String) c02831.L$0;
                        ResultKt.throwOnFailure($result);
                        List accounts3 = CollectionsKt.toMutableList((Collection) this.accountsState.getValue());
                        String str5 = email;
                        CollectionsKt.removeAll(accounts3, (v1) -> {
                            return saveAccount$lambda$1$0(r1, v1);
                        });
                        accounts3.add(0, new StoredAccount(email, password, (String) null, 4));
                        trimmed = CollectionsKt.take(accounts3, 5);
                        Json this_$iv3 = this.json;
                        this_$iv3.getSerializersModule();
                        jsonStr = this_$iv3.encodeToString(new ArrayListSerializer(StoredAccount.INSTANCE.serializer()), trimmed);
                        secureTokenStore = this.secureTokenStore;
                        c02832 = c02831;
                        c02832.L$0 = email;
                        c02831.L$1 = SpillingKt.nullOutSpilledVariable(password);
                        c02831.L$2$5f790d9c = continuation;
                        c02831.L$3 = SpillingKt.nullOutSpilledVariable(accounts3);
                        c02831.L$4 = trimmed;
                        c02831.L$5 = jsonStr;
                        c02831.label = 3;
                        if (secureTokenStore.saveSecret(SECURE_ACCOUNTS_KEY, jsonStr, c02832) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.accountsState.setValue(trimmed);
                        BaseLogger baseLogger4 = this.log;
                        baseLogger4.getTag();
                        this_$iv$iv = baseLogger4;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str6 = "Cuenta guardada: " + StringsKt.substringBefore$default(email, "@", (String) null, 2, (Object) null) + "*** (total: " + trimmed.size() + ", json=" + jsonStr.length() + " chars)";
                        }
                        Unit unit3 = Unit.INSTANCE;
                        continuation.unlock((Object) null);
                        return Unit.INSTANCE;
                    case 3:
                        jsonStr = (String) c02831.L$5;
                        trimmed = (List) c02831.L$4;
                        continuation = c02831.L$2$5f790d9c;
                        email = (String) c02831.L$0;
                        ResultKt.throwOnFailure($result);
                        this.accountsState.setValue(trimmed);
                        BaseLogger baseLogger5 = this.log;
                        baseLogger5.getTag();
                        this_$iv$iv = baseLogger5;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str7 = "Cuenta guardada: " + StringsKt.substringBefore$default(email, "@", (String) null, 2, (Object) null) + "*** (total: " + trimmed.size() + ", json=" + jsonStr.length() + " chars)";
                        }
                        Unit unit4 = Unit.INSTANCE;
                        continuation.unlock((Object) null);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                continuation.unlock((Object) null);
                throw th;
            }
        } catch (Exception e) {
            BaseLogger baseLogger6 = this.log;
            baseLogger6.getTag();
            BaseLogger this_$iv$iv3 = baseLogger6;
            this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Error);
        }
    }

    private static final boolean saveAccount$lambda$1$0(String $email, StoredAccount it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.equals(it.getEmail(), $email, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object getCredentials(String email, Continuation<? super Pair<String, String>> continuation) {
        C02801 c02801;
        Object obj;
        if (continuation instanceof C02801) {
            C02801 c02802 = (C02801) continuation;
            c02801 = c02802;
            if ((c02802.label & Integer.MIN_VALUE) != 0) {
                c02801.label -= Integer.MIN_VALUE;
            } else {
                c02801 = new C02801(continuation);
            }
        } else {
            c02801 = new C02801(continuation);
        }
        Object $result = c02801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c02801.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                C02801 c02803 = c02801;
                c02803.L$0 = email;
                c02801.label = 1;
                if (ensureAccountsLoaded(c02803) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                email = (String) c02801.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Iterator it = ((List) this.accountsState.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if (StringsKt.equals(((StoredAccount) next).getEmail(), email, true)) {
                    obj = next;
                }
            } else {
                obj = null;
            }
        }
        StoredAccount it2 = (StoredAccount) obj;
        if (it2 != null) {
            return TuplesKt.to(it2.getEmail(), it2.getPassword());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:22:0x0133  */
    /* JADX WARN: Code duplicated, block: B:28:0x018a A[Catch: all -> 0x01a7, TryCatch #0 {all -> 0x01a7, blocks: (B:20:0x00ca, B:26:0x0156, B:28:0x018a, B:29:0x0199, B:25:0x0151), top: B:38:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object removeAccount(String email, Continuation<? super Unit> continuation) {
        C02821 c02821;
        List accounts;
        BaseLogger this_$iv$iv;
        SecureTokenStore secureTokenStore;
        String strEncodeToString;
        C02821 c02822;
        Continuation<? super Unit> continuation2;
        C02821 c02823;
        if (continuation instanceof C02821) {
            C02821 c02824 = (C02821) continuation;
            c02821 = c02824;
            if ((c02824.label & Integer.MIN_VALUE) != 0) {
                c02821.label -= Integer.MIN_VALUE;
            } else {
                c02821 = new C02821(continuation);
            }
        } else {
            c02821 = new C02821(continuation);
        }
        Object $result = c02821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c02821.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    C02821 c02825 = c02821;
                    c02825.L$0 = email;
                    c02821.label = 1;
                    if (ensureAccountsLoaded(c02825) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    continuation2 = this.accountsMutex;
                    continuation = continuation2;
                    c02823 = c02821;
                    c02823.L$0 = email;
                    c02821.L$1$5f790d9c = continuation;
                    c02821.label = 2;
                    if (continuation2.lock((Object) null, c02823) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    List mutableList = CollectionsKt.toMutableList((Collection) this.accountsState.getValue());
                    accounts = mutableList;
                    String str = email;
                    CollectionsKt.removeAll(mutableList, (v1) -> {
                        return removeAccount$lambda$0$0(r1, v1);
                    });
                    secureTokenStore = this.secureTokenStore;
                    Json this_$iv = this.json;
                    this_$iv.getSerializersModule();
                    strEncodeToString = this_$iv.encodeToString(new ArrayListSerializer(StoredAccount.INSTANCE.serializer()), accounts);
                    c02822 = c02821;
                    c02822.L$0 = email;
                    c02821.L$1$5f790d9c = continuation;
                    c02821.L$2 = accounts;
                    c02821.label = 3;
                    if (secureTokenStore.saveSecret(SECURE_ACCOUNTS_KEY, strEncodeToString, c02822) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.accountsState.setValue(accounts);
                    BaseLogger baseLogger = this.log;
                    baseLogger.getTag();
                    this_$iv$iv = baseLogger;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        String str2 = "Cuenta eliminada: " + StringsKt.substringBefore$default(email, "@", (String) null, 2, (Object) null) + "***";
                    }
                    Unit unit = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                case 1:
                    email = (String) c02821.L$0;
                    ResultKt.throwOnFailure($result);
                    continuation2 = this.accountsMutex;
                    continuation = continuation2;
                    c02823 = c02821;
                    c02823.L$0 = email;
                    c02821.L$1$5f790d9c = continuation;
                    c02821.label = 2;
                    if (continuation2.lock((Object) null, c02823) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    List mutableList2 = CollectionsKt.toMutableList((Collection) this.accountsState.getValue());
                    accounts = mutableList2;
                    String str3 = email;
                    CollectionsKt.removeAll(mutableList2, (v1) -> {
                        return removeAccount$lambda$0$0(r1, v1);
                    });
                    secureTokenStore = this.secureTokenStore;
                    Json this_$iv2 = this.json;
                    this_$iv2.getSerializersModule();
                    strEncodeToString = this_$iv2.encodeToString(new ArrayListSerializer(StoredAccount.INSTANCE.serializer()), accounts);
                    c02822 = c02821;
                    c02822.L$0 = email;
                    c02821.L$1$5f790d9c = continuation;
                    c02821.L$2 = accounts;
                    c02821.label = 3;
                    if (secureTokenStore.saveSecret(SECURE_ACCOUNTS_KEY, strEncodeToString, c02822) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.accountsState.setValue(accounts);
                    BaseLogger baseLogger2 = this.log;
                    baseLogger2.getTag();
                    this_$iv$iv = baseLogger2;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        String str4 = "Cuenta eliminada: " + StringsKt.substringBefore$default(email, "@", (String) null, 2, (Object) null) + "***";
                    }
                    Unit unit2 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                case 2:
                    continuation = c02821.L$1$5f790d9c;
                    email = (String) c02821.L$0;
                    ResultKt.throwOnFailure($result);
                    List mutableList3 = CollectionsKt.toMutableList((Collection) this.accountsState.getValue());
                    accounts = mutableList3;
                    String str5 = email;
                    CollectionsKt.removeAll(mutableList3, (v1) -> {
                        return removeAccount$lambda$0$0(r1, v1);
                    });
                    secureTokenStore = this.secureTokenStore;
                    Json this_$iv3 = this.json;
                    this_$iv3.getSerializersModule();
                    strEncodeToString = this_$iv3.encodeToString(new ArrayListSerializer(StoredAccount.INSTANCE.serializer()), accounts);
                    c02822 = c02821;
                    c02822.L$0 = email;
                    c02821.L$1$5f790d9c = continuation;
                    c02821.L$2 = accounts;
                    c02821.label = 3;
                    if (secureTokenStore.saveSecret(SECURE_ACCOUNTS_KEY, strEncodeToString, c02822) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.accountsState.setValue(accounts);
                    BaseLogger baseLogger3 = this.log;
                    baseLogger3.getTag();
                    this_$iv$iv = baseLogger3;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        String str6 = "Cuenta eliminada: " + StringsKt.substringBefore$default(email, "@", (String) null, 2, (Object) null) + "***";
                    }
                    Unit unit3 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                case 3:
                    accounts = (List) c02821.L$2;
                    continuation = c02821.L$1$5f790d9c;
                    email = (String) c02821.L$0;
                    ResultKt.throwOnFailure($result);
                    this.accountsState.setValue(accounts);
                    BaseLogger baseLogger4 = this.log;
                    baseLogger4.getTag();
                    this_$iv$iv = baseLogger4;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        String str7 = "Cuenta eliminada: " + StringsKt.substringBefore$default(email, "@", (String) null, 2, (Object) null) + "***";
                    }
                    Unit unit4 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    private static final boolean removeAccount$lambda$0$0(String $email, StoredAccount it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.equals(it.getEmail(), $email, true);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0096  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object clearAllAccounts(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        DataStore<Preferences> dataStore;
        SavedAccountsManager$clearAllAccounts$2$1 savedAccountsManager$clearAllAccounts$2$1;
        AnonymousClass1 anonymousClass2;
        SecureTokenStore secureTokenStore;
        AnonymousClass1 anonymousClass3;
        Continuation<? super Unit> continuation2;
        AnonymousClass1 anonymousClass4;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass5 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass5;
            if ((anonymousClass5.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    AnonymousClass1 anonymousClass6 = anonymousClass1;
                    anonymousClass6.label = 1;
                    if (ensureAccountsLoaded(anonymousClass6) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    continuation2 = this.accountsMutex;
                    continuation = continuation2;
                    anonymousClass4 = anonymousClass1;
                    anonymousClass4.L$0$5f790d9c = continuation;
                    anonymousClass1.label = 2;
                    if (continuation2.lock((Object) null, anonymousClass4) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    secureTokenStore = this.secureTokenStore;
                    anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0$5f790d9c = continuation;
                    anonymousClass1.label = 3;
                    if (secureTokenStore.clearSecret$176a1fff(SECURE_ACCOUNTS_KEY, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dataStore = this.dataStore;
                    savedAccountsManager$clearAllAccounts$2$1 = new SavedAccountsManager$clearAllAccounts$2$1(null);
                    anonymousClass2 = anonymousClass1;
                    anonymousClass2.L$0$5f790d9c = continuation;
                    anonymousClass1.label = 4;
                    if (PreferencesKt.edit(dataStore, savedAccountsManager$clearAllAccounts$2$1, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.accountsState.setValue(CollectionsKt.emptyList());
                    Unit unit = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    BaseLogger baseLogger = this.log;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    continuation2 = this.accountsMutex;
                    continuation = continuation2;
                    anonymousClass4 = anonymousClass1;
                    anonymousClass4.L$0$5f790d9c = continuation;
                    anonymousClass1.label = 2;
                    if (continuation2.lock((Object) null, anonymousClass4) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    secureTokenStore = this.secureTokenStore;
                    anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0$5f790d9c = continuation;
                    anonymousClass1.label = 3;
                    if (secureTokenStore.clearSecret$176a1fff(SECURE_ACCOUNTS_KEY, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dataStore = this.dataStore;
                    savedAccountsManager$clearAllAccounts$2$1 = new SavedAccountsManager$clearAllAccounts$2$1(null);
                    anonymousClass2 = anonymousClass1;
                    anonymousClass2.L$0$5f790d9c = continuation;
                    anonymousClass1.label = 4;
                    if (PreferencesKt.edit(dataStore, savedAccountsManager$clearAllAccounts$2$1, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.accountsState.setValue(CollectionsKt.emptyList());
                    Unit unit2 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    BaseLogger baseLogger2 = this.log;
                    baseLogger2.getTag();
                    BaseLogger this_$iv$iv2 = baseLogger2;
                    this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    return Unit.INSTANCE;
                case 2:
                    continuation = anonymousClass1.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    secureTokenStore = this.secureTokenStore;
                    anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0$5f790d9c = continuation;
                    anonymousClass1.label = 3;
                    if (secureTokenStore.clearSecret$176a1fff(SECURE_ACCOUNTS_KEY, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dataStore = this.dataStore;
                    savedAccountsManager$clearAllAccounts$2$1 = new SavedAccountsManager$clearAllAccounts$2$1(null);
                    anonymousClass2 = anonymousClass1;
                    anonymousClass2.L$0$5f790d9c = continuation;
                    anonymousClass1.label = 4;
                    if (PreferencesKt.edit(dataStore, savedAccountsManager$clearAllAccounts$2$1, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.accountsState.setValue(CollectionsKt.emptyList());
                    Unit unit3 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    BaseLogger baseLogger3 = this.log;
                    baseLogger3.getTag();
                    BaseLogger this_$iv$iv3 = baseLogger3;
                    this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    return Unit.INSTANCE;
                case 3:
                    continuation = anonymousClass1.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    dataStore = this.dataStore;
                    savedAccountsManager$clearAllAccounts$2$1 = new SavedAccountsManager$clearAllAccounts$2$1(null);
                    anonymousClass2 = anonymousClass1;
                    anonymousClass2.L$0$5f790d9c = continuation;
                    anonymousClass1.label = 4;
                    if (PreferencesKt.edit(dataStore, savedAccountsManager$clearAllAccounts$2$1, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.accountsState.setValue(CollectionsKt.emptyList());
                    Unit unit4 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    BaseLogger baseLogger4 = this.log;
                    baseLogger4.getTag();
                    BaseLogger this_$iv$iv4 = baseLogger4;
                    this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    return Unit.INSTANCE;
                case 4:
                    continuation = anonymousClass1.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    this.accountsState.setValue(CollectionsKt.emptyList());
                    Unit unit5 = Unit.INSTANCE;
                    continuation.unlock((Object) null);
                    BaseLogger baseLogger5 = this.log;
                    baseLogger5.getTag();
                    BaseLogger this_$iv$iv5 = baseLogger5;
                    this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    private final List<StoredAccount> decodeAccounts(String raw) {
        List<StoredAccount> listEmptyList;
        String str = raw;
        if (str == null || StringsKt.isBlank(str)) {
            return CollectionsKt.emptyList();
        }
        try {
            Json this_$iv = this.json;
            this_$iv.getSerializersModule();
            listEmptyList = (List) this_$iv.decodeFromString(new ArrayListSerializer(StoredAccount.INSTANCE.serializer()), raw);
        } catch (SerializationException unused) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
            listEmptyList = CollectionsKt.emptyList();
        }
        return listEmptyList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:34:0x011e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0122  */
    /* JADX WARN: Code duplicated, block: B:39:0x014e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0180  */
    /* JADX WARN: Code duplicated, block: B:48:0x018a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0252 A[Catch: all -> 0x0306, TRY_LEAVE, TryCatch #1 {all -> 0x0306, blocks: (B:19:0x00a7, B:22:0x00b0, B:29:0x00fc, B:32:0x0115, B:36:0x0123, B:43:0x016b, B:46:0x0181, B:51:0x0191, B:57:0x0235, B:59:0x0241, B:62:0x0252, B:68:0x02c1, B:69:0x02e9, B:31:0x0108, B:70:0x02f8, B:28:0x00f5, B:42:0x0164, B:56:0x0230, B:67:0x02bc), top: B:79:0x0042, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0295  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object ensureAccountsLoaded(Continuation<? super Unit> continuation) {
        C02791 c02791;
        Object obj;
        List<StoredAccount> listDecodeAccounts;
        String secureRaw;
        String legacyRaw;
        DataStore<Preferences> dataStore;
        SavedAccountsManager$ensureAccountsLoaded$2$2 savedAccountsManager$ensureAccountsLoaded$2$2;
        C02791 c02792;
        Object objFirst;
        String str;
        Object obj2;
        Object obj3;
        Object secret$176a1fff;
        if (continuation instanceof C02791) {
            C02791 c02793 = (C02791) continuation;
            c02791 = c02793;
            if ((c02793.label & Integer.MIN_VALUE) != 0) {
                c02791.label -= Integer.MIN_VALUE;
            } else {
                c02791 = new C02791(continuation);
            }
        } else {
            c02791 = new C02791(continuation);
        }
        Object $result = c02791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    switch (c02791.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            if (this.accountsLoaded) {
                                return Unit.INSTANCE;
                            }
                            Continuation<? super Unit> continuation2 = this.accountsMutex;
                            continuation = continuation2;
                            C02791 c02794 = c02791;
                            c02794.L$0$5f790d9c = continuation;
                            c02791.label = 1;
                            if (continuation2.lock((Object) null, c02794) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (!this.accountsLoaded) {
                                Result.Companion companion = Result.Companion;
                                SavedAccountsManager $this$ensureAccountsLoaded_u24lambda_u240_u240 = this;
                                SecureTokenStore secureTokenStore = $this$ensureAccountsLoaded_u24lambda_u240_u240.secureTokenStore;
                                C02791 c02795 = c02791;
                                c02795.L$0$5f790d9c = continuation;
                                c02791.L$1 = SpillingKt.nullOutSpilledVariable($this$ensureAccountsLoaded_u24lambda_u240_u240);
                                c02791.label = 2;
                                secret$176a1fff = secureTokenStore.getSecret$176a1fff(SECURE_ACCOUNTS_KEY, c02795);
                                if (secret$176a1fff == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                obj = Result.constructor-impl((String) secret$176a1fff);
                                obj2 = obj;
                                if (Result.isFailure-impl(obj2)) {
                                    obj3 = null;
                                } else {
                                    obj3 = obj2;
                                }
                                secureRaw = (String) obj3;
                                Flow data = this.dataStore.getData();
                                C02791 c02796 = c02791;
                                c02796.L$0$5f790d9c = continuation;
                                c02791.L$1 = secureRaw;
                                c02791.label = 3;
                                objFirst = FlowKt.first(data, c02796);
                                if (objFirst == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                legacyRaw = (String) ((Preferences) objFirst).get(KEY_SAVED_ACCOUNTS);
                                str = secureRaw;
                                if (str == null) {
                                    str = legacyRaw;
                                }
                                listDecodeAccounts = decodeAccounts(str);
                                if (secureRaw != null && legacyRaw != null) {
                                    Result.Companion companion2 = Result.Companion;
                                    SavedAccountsManager $this$ensureAccountsLoaded_u24lambda_u240_u241 = this;
                                    SecureTokenStore secureTokenStore2 = $this$ensureAccountsLoaded_u24lambda_u240_u241.secureTokenStore;
                                    Json this_$iv = $this$ensureAccountsLoaded_u24lambda_u240_u241.json;
                                    this_$iv.getSerializersModule();
                                    String strEncodeToString = this_$iv.encodeToString(new ArrayListSerializer(StoredAccount.INSTANCE.serializer()), listDecodeAccounts);
                                    C02791 c02797 = c02791;
                                    c02797.L$0$5f790d9c = continuation;
                                    c02791.L$1 = legacyRaw;
                                    c02791.L$2 = listDecodeAccounts;
                                    c02791.L$3 = SpillingKt.nullOutSpilledVariable(secureRaw);
                                    c02791.L$4 = SpillingKt.nullOutSpilledVariable($this$ensureAccountsLoaded_u24lambda_u240_u241);
                                    c02791.label = 4;
                                    if (secureTokenStore2.saveSecret(SECURE_ACCOUNTS_KEY, strEncodeToString, c02797) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    Result.constructor-impl(Unit.INSTANCE);
                                    if (legacyRaw != null) {
                                        dataStore = this.dataStore;
                                        savedAccountsManager$ensureAccountsLoaded$2$2 = new SavedAccountsManager$ensureAccountsLoaded$2$2(null);
                                        c02792 = c02791;
                                        c02792.L$0$5f790d9c = continuation;
                                        c02791.L$1 = SpillingKt.nullOutSpilledVariable(legacyRaw);
                                        c02791.L$2 = listDecodeAccounts;
                                        c02791.L$3 = SpillingKt.nullOutSpilledVariable(secureRaw);
                                        c02791.L$4 = null;
                                        c02791.label = 5;
                                        if (PreferencesKt.edit(dataStore, savedAccountsManager$ensureAccountsLoaded$2$2, c02792) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        BaseLogger baseLogger = this.log;
                                        baseLogger.getTag();
                                        BaseLogger this_$iv$iv = baseLogger;
                                        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
                                    }
                                } else if (legacyRaw != null) {
                                    dataStore = this.dataStore;
                                    savedAccountsManager$ensureAccountsLoaded$2$2 = new SavedAccountsManager$ensureAccountsLoaded$2$2(null);
                                    c02792 = c02791;
                                    c02792.L$0$5f790d9c = continuation;
                                    c02791.L$1 = SpillingKt.nullOutSpilledVariable(legacyRaw);
                                    c02791.L$2 = listDecodeAccounts;
                                    c02791.L$3 = SpillingKt.nullOutSpilledVariable(secureRaw);
                                    c02791.L$4 = null;
                                    c02791.label = 5;
                                    if (PreferencesKt.edit(dataStore, savedAccountsManager$ensureAccountsLoaded$2$2, c02792) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    BaseLogger baseLogger2 = this.log;
                                    baseLogger2.getTag();
                                    BaseLogger this_$iv$iv2 = baseLogger2;
                                    this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Info);
                                }
                                this.accountsState.setValue(listDecodeAccounts);
                                this.accountsLoaded = true;
                            }
                            Unit unit = Unit.INSTANCE;
                            continuation.unlock((Object) null);
                            return Unit.INSTANCE;
                        case 1:
                            continuation = c02791.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            if (!this.accountsLoaded) {
                                Result.Companion companion3 = Result.Companion;
                                SavedAccountsManager $this$ensureAccountsLoaded_u24lambda_u240_u242 = this;
                                SecureTokenStore secureTokenStore3 = $this$ensureAccountsLoaded_u24lambda_u240_u242.secureTokenStore;
                                C02791 c02798 = c02791;
                                c02798.L$0$5f790d9c = continuation;
                                c02791.L$1 = SpillingKt.nullOutSpilledVariable($this$ensureAccountsLoaded_u24lambda_u240_u242);
                                c02791.label = 2;
                                secret$176a1fff = secureTokenStore3.getSecret$176a1fff(SECURE_ACCOUNTS_KEY, c02798);
                                if (secret$176a1fff == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                obj = Result.constructor-impl((String) secret$176a1fff);
                                obj2 = obj;
                                if (Result.isFailure-impl(obj2)) {
                                    obj3 = null;
                                } else {
                                    obj3 = obj2;
                                }
                                secureRaw = (String) obj3;
                                Flow data2 = this.dataStore.getData();
                                C02791 c02799 = c02791;
                                c02799.L$0$5f790d9c = continuation;
                                c02791.L$1 = secureRaw;
                                c02791.label = 3;
                                objFirst = FlowKt.first(data2, c02799);
                                if (objFirst == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                legacyRaw = (String) ((Preferences) objFirst).get(KEY_SAVED_ACCOUNTS);
                                str = secureRaw;
                                if (str == null) {
                                    str = legacyRaw;
                                }
                                listDecodeAccounts = decodeAccounts(str);
                                if (secureRaw != null) {
                                }
                                if (legacyRaw != null) {
                                    dataStore = this.dataStore;
                                    savedAccountsManager$ensureAccountsLoaded$2$2 = new SavedAccountsManager$ensureAccountsLoaded$2$2(null);
                                    c02792 = c02791;
                                    c02792.L$0$5f790d9c = continuation;
                                    c02791.L$1 = SpillingKt.nullOutSpilledVariable(legacyRaw);
                                    c02791.L$2 = listDecodeAccounts;
                                    c02791.L$3 = SpillingKt.nullOutSpilledVariable(secureRaw);
                                    c02791.L$4 = null;
                                    c02791.label = 5;
                                    if (PreferencesKt.edit(dataStore, savedAccountsManager$ensureAccountsLoaded$2$2, c02792) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    BaseLogger baseLogger3 = this.log;
                                    baseLogger3.getTag();
                                    BaseLogger this_$iv$iv3 = baseLogger3;
                                    this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info);
                                }
                                this.accountsState.setValue(listDecodeAccounts);
                                this.accountsLoaded = true;
                                break;
                            }
                            Unit unit2 = Unit.INSTANCE;
                            continuation.unlock((Object) null);
                            return Unit.INSTANCE;
                        case 2:
                            continuation = c02791.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            secret$176a1fff = $result;
                            obj = Result.constructor-impl((String) secret$176a1fff);
                            obj2 = obj;
                            if (Result.isFailure-impl(obj2)) {
                                obj3 = null;
                            } else {
                                obj3 = obj2;
                            }
                            secureRaw = (String) obj3;
                            Flow data3 = this.dataStore.getData();
                            C02791 c027910 = c02791;
                            c027910.L$0$5f790d9c = continuation;
                            c02791.L$1 = secureRaw;
                            c02791.label = 3;
                            objFirst = FlowKt.first(data3, c027910);
                            if (objFirst == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            legacyRaw = (String) ((Preferences) objFirst).get(KEY_SAVED_ACCOUNTS);
                            str = secureRaw;
                            if (str == null) {
                                str = legacyRaw;
                            }
                            listDecodeAccounts = decodeAccounts(str);
                            if (secureRaw != null) {
                                break;
                            }
                            if (legacyRaw != null) {
                                dataStore = this.dataStore;
                                savedAccountsManager$ensureAccountsLoaded$2$2 = new SavedAccountsManager$ensureAccountsLoaded$2$2(null);
                                c02792 = c02791;
                                c02792.L$0$5f790d9c = continuation;
                                c02791.L$1 = SpillingKt.nullOutSpilledVariable(legacyRaw);
                                c02791.L$2 = listDecodeAccounts;
                                c02791.L$3 = SpillingKt.nullOutSpilledVariable(secureRaw);
                                c02791.L$4 = null;
                                c02791.label = 5;
                                if (PreferencesKt.edit(dataStore, savedAccountsManager$ensureAccountsLoaded$2$2, c02792) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                BaseLogger baseLogger4 = this.log;
                                baseLogger4.getTag();
                                BaseLogger this_$iv$iv4 = baseLogger4;
                                this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Info);
                            }
                            this.accountsState.setValue(listDecodeAccounts);
                            this.accountsLoaded = true;
                            Unit unit3 = Unit.INSTANCE;
                            continuation.unlock((Object) null);
                            return Unit.INSTANCE;
                        case 3:
                            secureRaw = (String) c02791.L$1;
                            continuation = c02791.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            objFirst = $result;
                            legacyRaw = (String) ((Preferences) objFirst).get(KEY_SAVED_ACCOUNTS);
                            str = secureRaw;
                            if (str == null) {
                                str = legacyRaw;
                            }
                            listDecodeAccounts = decodeAccounts(str);
                            if (secureRaw != null) {
                                break;
                            }
                            if (legacyRaw != null) {
                                dataStore = this.dataStore;
                                savedAccountsManager$ensureAccountsLoaded$2$2 = new SavedAccountsManager$ensureAccountsLoaded$2$2(null);
                                c02792 = c02791;
                                c02792.L$0$5f790d9c = continuation;
                                c02791.L$1 = SpillingKt.nullOutSpilledVariable(legacyRaw);
                                c02791.L$2 = listDecodeAccounts;
                                c02791.L$3 = SpillingKt.nullOutSpilledVariable(secureRaw);
                                c02791.L$4 = null;
                                c02791.label = 5;
                                if (PreferencesKt.edit(dataStore, savedAccountsManager$ensureAccountsLoaded$2$2, c02792) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                BaseLogger baseLogger5 = this.log;
                                baseLogger5.getTag();
                                BaseLogger this_$iv$iv5 = baseLogger5;
                                this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Info);
                            }
                            this.accountsState.setValue(listDecodeAccounts);
                            this.accountsLoaded = true;
                            Unit unit4 = Unit.INSTANCE;
                            continuation.unlock((Object) null);
                            return Unit.INSTANCE;
                        case 4:
                            secureRaw = (String) c02791.L$3;
                            listDecodeAccounts = (List) c02791.L$2;
                            legacyRaw = (String) c02791.L$1;
                            continuation = c02791.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            Result.constructor-impl(Unit.INSTANCE);
                            if (legacyRaw != null) {
                                dataStore = this.dataStore;
                                savedAccountsManager$ensureAccountsLoaded$2$2 = new SavedAccountsManager$ensureAccountsLoaded$2$2(null);
                                c02792 = c02791;
                                c02792.L$0$5f790d9c = continuation;
                                c02791.L$1 = SpillingKt.nullOutSpilledVariable(legacyRaw);
                                c02791.L$2 = listDecodeAccounts;
                                c02791.L$3 = SpillingKt.nullOutSpilledVariable(secureRaw);
                                c02791.L$4 = null;
                                c02791.label = 5;
                                if (PreferencesKt.edit(dataStore, savedAccountsManager$ensureAccountsLoaded$2$2, c02792) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                BaseLogger baseLogger6 = this.log;
                                baseLogger6.getTag();
                                BaseLogger this_$iv$iv6 = baseLogger6;
                                this_$iv$iv6.getConfig().getMinSeverity().compareTo(Severity.Info);
                            }
                            this.accountsState.setValue(listDecodeAccounts);
                            this.accountsLoaded = true;
                            Unit unit5 = Unit.INSTANCE;
                            continuation.unlock((Object) null);
                            return Unit.INSTANCE;
                        case 5:
                            listDecodeAccounts = (List) c02791.L$2;
                            continuation = c02791.L$0$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            BaseLogger baseLogger7 = this.log;
                            baseLogger7.getTag();
                            BaseLogger this_$iv$iv7 = baseLogger7;
                            this_$iv$iv7.getConfig().getMinSeverity().compareTo(Severity.Info);
                            this.accountsState.setValue(listDecodeAccounts);
                            this.accountsLoaded = true;
                            Unit unit6 = Unit.INSTANCE;
                            continuation.unlock((Object) null);
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                Result.Companion companion5 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
        } catch (Throwable th3) {
            continuation.unlock((Object) null);
            throw th3;
        }
    }

    private static SavedAccount toPublic(StoredAccount $this$toPublic) {
        return new SavedAccount($this$toPublic.getEmail(), $this$toPublic.getDisplayName());
    }

    public static final /* synthetic */ SavedAccount access$toPublic(SavedAccountsManager $this, StoredAccount $receiver) {
        return new SavedAccount($receiver.getEmail(), $receiver.getDisplayName());
    }
}
