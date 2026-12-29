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
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 *  kotlinx.serialization.DeserializationStrategy
 *  kotlinx.serialization.SerializationException
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.internal.ArrayListSerializer
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonBuilder
 *  kotlinx.serialization.json.JsonKt
 */
package com.darkdeveloper.kawaiianimes.data.session;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.security.SecureTokenStore;
import com.darkdeveloper.kawaiianimes.data.session.SavedAccount;
import com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager;
import com.darkdeveloper.kawaiianimes.data.session.SavedAccountsManager$observeSavedAccounts$1$invokeSuspend$;
import com.darkdeveloper.kawaiianimes.data.session.StoredAccount;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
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
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000f0\u0016J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0086@\u00a2\u0006\u0002\u0010\u001dJ$\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0086@\u00a2\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0086@\u00a2\u0006\u0002\u0010 J\u000e\u0010\"\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010#J\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010%\u001a\u0004\u0018\u00010\u001bH\u0002J\u000e\u0010&\u001a\u00020\u0019H\u0082@\u00a2\u0006\u0002\u0010#J\f\u0010'\u001a\u00020\u0017*\u00020\u0010H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b*\u0012\b\b+\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006)"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager;", "", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "secureTokenStore", "Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;", "<init>", "(Landroidx/datastore/core/DataStore;Lcom/darkdeveloper/kawaiianimes/data/security/SecureTokenStore;)V", "log", "Lco/touchlab/kermit/Logger;", "json", "Lkotlinx/serialization/json/Json;", "accountsState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/darkdeveloper/kawaiianimes/data/session/StoredAccount;", "accountsMutex", "Lkotlinx/coroutines/sync/Mutex;", "accountsLoaded", "", "observeSavedAccounts", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccount;", "saveAccount", "", "email", "", "password", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCredentials", "Lkotlin/Pair;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAccount", "clearAllAccounts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decodeAccounts", "raw", "ensureAccountsLoaded", "toPublic", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nSavedAccountsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedAccountsManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 5 Json.kt\nkotlinx/serialization/json/Json\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n133#2,2:213\n135#2:224\n102#2,2:233\n104#2:244\n164#2,2:247\n166#2:258\n71#2,2:268\n73#2:279\n71#2,2:292\n73#2:303\n133#2,2:305\n135#2:316\n102#2,2:325\n104#2:336\n31#3,9:215\n31#3,9:235\n31#3,9:249\n31#3,9:270\n31#3,9:294\n31#3,9:307\n31#3,9:327\n117#4,7:225\n125#4,2:245\n117#4,7:260\n125#4,2:280\n117#4,10:282\n117#4,7:317\n125#4,2:337\n205#5:232\n205#5:267\n222#5:304\n205#5:324\n1#6:259\n*S KotlinDebug\n*F\n+ 1 SavedAccountsManager.kt\ncom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager\n*L\n94#1:213,2\n94#1:224\n115#1:233,2\n115#1:244\n118#1:247,2\n118#1:258\n143#1:268,2\n143#1:279\n157#1:292,2\n157#1:303\n171#1:305,2\n171#1:316\n198#1:325,2\n198#1:336\n94#1:215,9\n115#1:235,9\n118#1:249,9\n143#1:270,9\n157#1:294,9\n171#1:307,9\n198#1:327,9\n100#1:225,7\n100#1:245,2\n138#1:260,7\n138#1:280,2\n152#1:282,10\n179#1:317,7\n179#1:337,2\n112#1:232\n141#1:267\n169#1:304\n192#1:324\n*E\n"})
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

    /*
     * WARNING - void declaration
     */
    public SavedAccountsManager(DataStore<Preferences> dataStore, SecureTokenStore secureTokenStore) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(dataStore, (String)"dataStore");
        Intrinsics.checkNotNullParameter((Object)secureTokenStore, (String)"secureTokenStore");
        this.dataStore = var1_1;
        this.secureTokenStore = var2_2;
        this.log = Logger.Companion.withTag("QuickLogin");
        this.json = JsonKt.Json$default(null, SavedAccountsManager::json$lambda$0, (int)1, null);
        this.accountsState = StateFlowKt.MutableStateFlow((Object)CollectionsKt.emptyList());
        this.accountsMutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
    }

    public final Flow<List<SavedAccount>> observeSavedAccounts() {
        return FlowKt.flow((Function2)((Function2)new Function2<FlowCollector<? super List<? extends SavedAccount>>, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ SavedAccountsManager this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = (FlowCollector)this.L$0;
                var4_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.L$0 = $this$flow;
                        this.label = 1;
                        if (SavedAccountsManager.access$ensureAccountsLoaded(this.this$0, (Continuation)this) == var4_3) {
                            return var4_3;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
lbl13:
                        // 2 sources

                        $result = (Flow)SavedAccountsManager.access$getAccountsState$p(this.this$0);
                        var3_4 = this.this$0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                        this.label = 2;
                        if (FlowKt.emitAll((FlowCollector)$this$flow, (Flow)((Flow)new Flow<List<? extends SavedAccount>>((Flow)var1_1, var3_4){
                            private /* synthetic */ Flow $this_unsafeTransform$inlined;
                            private /* synthetic */ SavedAccountsManager this$0;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                                this.this$0 = savedAccountsManager;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object collect(FlowCollector collector, Continuation $completion) {
                                if (!($completion instanceof observeSavedAccounts$1$invokeSuspend$$inlined$map$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        private /* synthetic */ observeSavedAccounts$1$invokeSuspend$$inlined$map$1 this$0;
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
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
                                            return this.this$0.collect(null, (Continuation)this);
                                        }
                                    };
                                }
                                $result /* !! */  = $continuation.result;
                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                        $result /* !! */  = $continuation;
                                        $this$unsafeTransform_u24lambda_u240 = collector;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$unsafeTransform_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.this$0){
                                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                                            private /* synthetic */ SavedAccountsManager this$0;
                                            {
                                                void var1_1;
                                                this.$this_unsafeFlow = var1_1;
                                                this.this$0 = savedAccountsManager;
                                            }

                                            /*
                                             * Unable to fully structure code
                                             * Could not resolve type clashes
                                             */
                                            public final Object emit(Object value, Continuation $completion) {
                                                if (!($completion instanceof observeSavedAccounts$1$invokeSuspend$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                                var3_3 = $completion;
                                                if ((var3_3.label & -2147483648) != 0) {
                                                    var3_3.label -= -2147483648;
                                                } else lbl-1000:
                                                // 2 sources

                                                {
                                                    $continuation = new ContinuationImpl(this, $completion){
                                                        Object L$0;
                                                        /* synthetic */ Object result;
                                                        int label;
                                                        Object L$1;
                                                        Object L$2;
                                                        Object L$3;
                                                        private Object L$4;
                                                        private int I$0;
                                                        private /* synthetic */ observeSavedAccounts$1$invokeSuspend$$inlined$map$1$2 this$0;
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
                                                            return this.this$0.emit(null, (Continuation)this);
                                                        }
                                                    };
                                                }
                                                $result /* !! */  = $continuation.result;
                                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch ($continuation.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                                        $result /* !! */  = $continuation;
                                                        var5_5 = value;
                                                        var7_7 = $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                                                        (Continuation)$continuation;
                                                        var8_8 = (List)value;
                                                        var9_9 = $this$map$iv = (Iterable)var8_8;
                                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                                        $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                                                        while ($this$mapTo$iv$iv.hasNext()) {
                                                            item$iv$iv /* !! */  = $this$mapTo$iv$iv.next();
                                                            item$iv$iv /* !! */  = (StoredAccount)item$iv$iv /* !! */ ;
                                                            var11_11 = destination$iv$iv;
                                                            var11_11.add(SavedAccountsManager.access$toPublic(this.this$0, (StoredAccount)it));
                                                        }
                                                        accounts = (List)destination$iv$iv;
                                                        $this$iv = SavedAccountsManager.access$getLog$p(this.this$0);
                                                        $this$iv.getTag();
                                                        $this$iv = (BaseLogger)$this$iv;
                                                        severity$iv$iv = Severity.Debug;
                                                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                                            "observeSavedAccounts emit: " + accounts.size() + " cuentas";
                                                        }
                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                        $continuation.label = 1;
                                                        if (var7_7.emit((Object)accounts, (Continuation)$continuation) == var4_4) {
                                                            return var4_4;
                                                        }
                                                        ** GOTO lbl55
                                                    }
                                                    case 1: {
                                                        (FlowCollector)$continuation.L$3;
                                                        $continuation.L$2;
                                                        $continuation.L$1;
                                                        var3_3.L$0;
                                                        ResultKt.throwOnFailure((Object)var2_2);
lbl55:
                                                        // 2 sources

                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                        }, (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl29
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$2;
                                        $continuation.L$1;
                                        (FlowCollector)var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl29:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }), (Continuation)((Continuation)this)) == var4_3) {
                            return var4_3;
                        }
                        ** GOTO lbl22
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl22:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                observeSavedAccounts.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector<? super List<SavedAccount>> p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Exception decompiling
     */
    public final Object saveAccount(String email, String password, Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object getCredentials(String email, Continuation<? super Pair<String, String>> $completion) {
        if (!($completion instanceof getCredentials.1)) ** GOTO lbl-1000
        var3_3 /* !! */  = $completion;
        if ((var3_3 /* !! */ .label & -2147483648) != 0) {
            var3_3 /* !! */ .label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ SavedAccountsManager this$0;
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
                    return this.this$0.getCredentials(null, (Continuation<? super Pair<String, String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = email;
                $continuation.label = 1;
                if (this.ensureAccountsLoaded((Continuation<? super Unit>)$continuation) == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                email = (String)var3_3 /* !! */ .L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl20:
                // 2 sources

                $result = (List)this.accountsState.getValue();
                $result = (Iterable)$result;
                $result = $result.iterator();
                while ($result.hasNext()) {
                    var3_3 /* !! */  = $result.next();
                    var4_4 = (StoredAccount)var3_3 /* !! */ ;
                    if (!StringsKt.equals((String)var4_4.getEmail(), (String)email, (boolean)true)) continue;
                    v0 /* !! */  = var3_3 /* !! */ ;
                    ** GOTO lbl30
                }
                v0 /* !! */  = null;
lbl30:
                // 2 sources

                var1_1 = (StoredAccount)v0 /* !! */ ;
                if (var1_1 != null) {
                    it = var1_1;
                    return TuplesKt.to((Object)var1_1.getEmail(), (Object)var2_2.getPassword());
                }
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object removeAccount(String email, Continuation<? super Unit> $completion) {
        if (!($completion instanceof removeAccount.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Mutex L$1$5f790d9c;
                Object L$2;
                /* synthetic */ Object result;
                private /* synthetic */ SavedAccountsManager this$0;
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
                    return this.this$0.removeAccount(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = email;
                $continuation.label = 1;
                if (this.ensureAccountsLoaded((Continuation<? super Unit>)$continuation) == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl20
            }
            case 1: {
                email = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl20:
                // 2 sources

                $this$withLock_u24default$iv = this.accountsMutex;
                $continuation.L$0 = email;
                $continuation.L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 2;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl32
            }
            case 2: {
                $this$withLock_u24default$iv = $continuation.L$1$5f790d9c;
                email = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
lbl32:
                // 3 sources

                accounts = CollectionsKt.toMutableList((Collection)((Collection)this.accountsState.getValue()));
                CollectionsKt.removeAll((List)accounts, (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, removeAccount$lambda$0$0(java.lang.String com.darkdeveloper.kawaiianimes.data.session.StoredAccount ), (Lcom/darkdeveloper/kawaiianimes/data/session/StoredAccount;)Ljava/lang/Boolean;)((String)email));
                $result = this.json;
                value$iv = accounts;
                v0 = this_$iv;
                v0.getSerializersModule();
                $continuation.L$0 = email;
                $continuation.L$1$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$2 = accounts;
                $continuation.label = 3;
                if (this.secureTokenStore.saveSecret("quick_login_accounts", v0.encodeToString((SerializationStrategy)new ArrayListSerializer(StoredAccount.Companion.serializer()), (Object)value$iv), (Continuation<? super Unit>)$continuation) == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl53
            }
            case 3: {
                accounts = (List)$continuation.L$2;
                $this$withLock_u24default$iv = $continuation.L$1$5f790d9c;
                email = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)this_$iv);
lbl53:
                    // 2 sources

                    this.accountsState.setValue((Object)accounts);
                    $this$iv = this.log;
                    $this$iv.getTag();
                    accounts = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    if (var3_7.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "Cuenta eliminada: " + StringsKt.substringBefore$default((String)var1_1, (String)"@", null, (int)2, null) + "***";
                    }
                }
                catch (Throwable var1_2) {
                    var2_3.unlock(null);
                    throw var1_2;
                }
                $this$withLock_u24default$iv.unlock(null);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object clearAllAccounts(Continuation<? super Unit> $completion) {
        if (!($completion instanceof clearAllAccounts.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Mutex L$0$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ SavedAccountsManager this$0;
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
                    return this.this$0.clearAllAccounts((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                if (this.ensureAccountsLoaded((Continuation<? super Unit>)$continuation) == var4_5) {
                    return var4_5;
                }
                ** GOTO lbl18
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
lbl18:
                // 2 sources

                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv = this.accountsMutex;
                $continuation.label = 2;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var4_5) {
                    return var4_5;
                }
                ** GOTO lbl27
            }
            case 2: {
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl27:
                // 3 sources

                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.label = 3;
                if (this.secureTokenStore.clearSecret$176a1fff("quick_login_accounts", $continuation) == var4_5) {
                    return var4_5;
                }
                ** GOTO lbl35
            }
            case 3: {
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                {
                    ResultKt.throwOnFailure((Object)$result);
lbl35:
                    // 2 sources

                    $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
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
                            mutablePreferences.remove(SavedAccountsManager.access$getKEY_SAVED_ACCOUNTS$cp());
                            return Unit.INSTANCE;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            void var1_1;
                            clearAllAccounts.2.1 var2_2;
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
                    }), (Continuation)$continuation) == var4_5) {
                        return var4_5;
                    }
                    ** GOTO lbl43
                }
            }
            case 4: {
                $this$withLock_u24default$iv = var3_2.L$0$5f790d9c;
                {
                    ResultKt.throwOnFailure((Object)$result);
lbl43:
                    // 2 sources

                    this.accountsState.setValue((Object)CollectionsKt.emptyList());
                    ** GOTO lbl-1000
                }
            }
            {
                finally {
                    $this$withLock_u24default$iv.unlock(null);
                }
            }
lbl-1000:
            // 1 sources

            {
                $this$iv = this.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_3);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final List<StoredAccount> decodeAccounts(String raw) {
        Object object = raw;
        if (object == null || StringsKt.isBlank((CharSequence)object)) {
            return CollectionsKt.emptyList();
        }
        try {
            void string$iv;
            List this_$iv;
            object = this.json;
            void v0 = this_$iv;
            v0.getSerializersModule();
            this_$iv = (List)v0.decodeFromString((DeserializationStrategy)new ArrayListSerializer(StoredAccount.Companion.serializer()), (String)string$iv);
        }
        catch (SerializationException serializationException) {
            void var1_1;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            var1_1.getConfig().getMinSeverity().compareTo((Enum)object);
            object = CollectionsKt.emptyList();
        }
        return object;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object ensureAccountsLoaded(Continuation<? super Unit> $completion) {
        if (!($completion instanceof ensureAccountsLoaded.1)) ** GOTO lbl-1000
        var8_2 = $completion;
        if ((var8_2.label & -2147483648) != 0) {
            var8_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Mutex L$0$5f790d9c;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                private /* synthetic */ SavedAccountsManager this$0;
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
                    return SavedAccountsManager.access$ensureAccountsLoaded(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (this.accountsLoaded) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv = this.accountsMutex;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl23:
                // 3 sources

                if (this.accountsLoaded) ** GOTO lbl138
                var2_7 = this;
                $this$ensureAccountsLoaded_u24lambda_u240_u240 = var2_7;
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)$this$ensureAccountsLoaded_u24lambda_u240_u240);
                $continuation.label = 2;
                v0 = $this$ensureAccountsLoaded_u24lambda_u240_u240.secureTokenStore.getSecret$176a1fff("quick_login_accounts", $continuation);
                ** if (v0 != var9_6) goto lbl34
lbl33:
                // 1 sources

                return var9_6;
lbl34:
                // 1 sources

                ** GOTO lbl43
            }
            case 2: {
                (SavedAccountsManager)$continuation.L$1;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl43:
                // 2 sources

                $this$ensureAccountsLoaded_u24lambda_u240_u240 = Result.constructor-impl((Object)((String)v0));
                {
                    catch (Throwable $result) {
                        $this$ensureAccountsLoaded_u24lambda_u240_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$result));
                    }
                }
                var2_7 = $this$ensureAccountsLoaded_u24lambda_u240_u240;
                secureRaw = (String)(Result.isFailure-impl((Object)var2_7) != false ? null : var2_7);
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$1 = secureRaw;
                $continuation.label = 3;
                v1 = FlowKt.first((Flow)this.dataStore.getData(), (Continuation)$continuation);
                ** if (v1 != var9_6) goto lbl56
lbl55:
                // 1 sources

                return var9_6;
lbl56:
                // 1 sources

                ** GOTO lbl63
            }
            case 3: {
                secureRaw = (String)$continuation.L$1;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl63:
                // 2 sources

                legacyRaw = (String)((Preferences)v1).get(SavedAccountsManager.KEY_SAVED_ACCOUNTS);
                v2 = secureRaw;
                if (v2 == null) {
                    v2 = legacyRaw;
                }
                accounts = this.decodeAccounts(v2);
                if (secureRaw != null || legacyRaw == null) ** GOTO lbl105
                $result = this;
                $this$ensureAccountsLoaded_u24lambda_u240_u241 = (SavedAccountsManager)$result;
                v3 = $this$ensureAccountsLoaded_u24lambda_u240_u241.secureTokenStore;
                var6_11 = $this$ensureAccountsLoaded_u24lambda_u240_u241.json;
                value$iv /* !! */  = accounts;
                v4 = this_$iv;
                v4.getSerializersModule();
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$1 = legacyRaw;
                $continuation.L$2 = accounts;
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)secureRaw);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$ensureAccountsLoaded_u24lambda_u240_u241);
                $continuation.label = 4;
                if (v3.saveSecret("quick_login_accounts", v4.encodeToString((SerializationStrategy)new ArrayListSerializer(StoredAccount.Companion.serializer()), (Object)value$iv /* !! */ ), (Continuation<? super Unit>)$continuation) == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl98
            }
            case 4: {
                (SavedAccountsManager)$continuation.L$4;
                secureRaw = (String)$continuation.L$3;
                accounts = (List)$continuation.L$2;
                legacyRaw = (String)$continuation.L$1;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$this$ensureAccountsLoaded_u24lambda_u240_u241);
lbl98:
                // 2 sources

                Result.constructor-impl((Object)Unit.INSTANCE);
                {
                    catch (Throwable $this$ensureAccountsLoaded_u24lambda_u240_u241) {
                        Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$this$ensureAccountsLoaded_u24lambda_u240_u241));
                    }
                }
lbl105:
                // 3 sources

                if (legacyRaw == null) ** GOTO lbl131
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)legacyRaw);
                $continuation.L$2 = accounts;
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)secureRaw);
                $continuation.L$4 = null;
                $continuation.label = 5;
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
                        mutablePreferences.remove(SavedAccountsManager.access$getKEY_SAVED_ACCOUNTS$cp());
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        ensureAccountsLoaded.2.2 var2_2;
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
                }), (Continuation)$continuation) == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl124
            }
            case 5: {
                (String)$continuation.L$3;
                accounts = (List<StoredAccount>)$continuation.L$2;
                (String)$continuation.L$1;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                try {
                    ResultKt.throwOnFailure((Object)$this$ensureAccountsLoaded_u24lambda_u240_u241);
lbl124:
                    // 2 sources

                    $this$iv = this.log;
                    $this$iv.getTag();
                    value$iv /* !! */  = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Info;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var2_7);
lbl131:
                    // 2 sources

                    this.accountsState.setValue((Object)var3_9);
                    this.accountsLoaded = true;
                }
                catch (Throwable var2_8) {
                    var1_1.unlock(null);
                    throw var2_8;
                }
lbl138:
                // 2 sources

                $this$withLock_u24default$iv.unlock(null);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static SavedAccount toPublic(StoredAccount $this$toPublic) {
        StoredAccount storedAccount;
        return new SavedAccount($this$toPublic.getEmail(), storedAccount.getDisplayName());
    }

    private static final Unit json$lambda$0(JsonBuilder $this$Json) {
        JsonBuilder jsonBuilder;
        Intrinsics.checkNotNullParameter((Object)$this$Json, (String)"$this$Json");
        jsonBuilder.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean saveAccount$lambda$1$0(String $email, StoredAccount it) {
        String string2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return StringsKt.equals((String)var1_1.getEmail(), (String)string2, (boolean)true);
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean removeAccount$lambda$0$0(String $email, StoredAccount it) {
        String string2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return StringsKt.equals((String)var1_1.getEmail(), (String)string2, (boolean)true);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$ensureAccountsLoaded(SavedAccountsManager $this, Continuation $completion) {
        void var1_1;
        return $this.ensureAccountsLoaded((Continuation<? super Unit>)var1_1);
    }

    public static final /* synthetic */ MutableStateFlow access$getAccountsState$p(SavedAccountsManager $this) {
        return $this.accountsState;
    }

    public static final /* synthetic */ SavedAccount access$toPublic(SavedAccountsManager $this, StoredAccount $receiver) {
        StoredAccount storedAccount = $receiver;
        return new SavedAccount(storedAccount.getEmail(), storedAccount.getDisplayName());
    }

    public static final /* synthetic */ Logger access$getLog$p(SavedAccountsManager $this) {
        return $this.log;
    }

    public static final /* synthetic */ Preferences.Key access$getKEY_SAVED_ACCOUNTS$cp() {
        return KEY_SAVED_ACCOUNTS;
    }

    static {
        new Companion(0);
        KEY_SAVED_ACCOUNTS = PreferencesKeys.stringKey((String)"saved_accounts_json");
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/session/SavedAccountsManager$Companion;", "", "<init>", "()V", "KEY_SAVED_ACCOUNTS", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "SECURE_ACCOUNTS_KEY", "MAX_SAVED_ACCOUNTS", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

