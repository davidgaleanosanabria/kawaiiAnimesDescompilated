/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.datastore.core.DataStore
 *  androidx.datastore.preferences.core.MutablePreferences
 *  androidx.datastore.preferences.core.Preferences
 *  androidx.datastore.preferences.core.Preferences$Key
 *  androidx.datastore.preferences.core.PreferencesFactory
 *  androidx.datastore.preferences.core.PreferencesKeys
 *  androidx.datastore.preferences.core.PreferencesKt
 *  app.cash.sqldelight.coroutines.FlowQuery
 *  app.cash.sqldelight.db.QueryResult
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 */
package com.darkdeveloper.kawaiianimes.data.notifications;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesFactory;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import app.cash.sqldelight.coroutines.FlowQuery;
import app.cash.sqldelight.db.QueryResult;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox;
import com.darkdeveloper.kawaiianimes.data.notifications.NotificationPolicyKt;
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.db.NotificationEntry;
import com.darkdeveloper.kawaiianimes.db.NotificationQueries;
import com.darkdeveloper.kawaiianimes.db.SelectPostersByExactName;
import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0002;<B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00192\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u00192\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\"\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001e0 H\u0082@\u00a2\u0006\u0002\u0010\"J\u001a\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0$2\u0006\u0010\u0016\u001a\u00020\u0017J\u001a\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0%0$2\u0006\u0010\u0016\u001a\u00020\u0017J\u0012\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020&H\u0002J\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170$2\u0006\u0010\u0016\u001a\u00020\u0017JV\u0010-\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u00172\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0015H\u0086@\u00a2\u0006\u0002\u00104J$\u00105\u001a\b\u0012\u0004\u0012\u00020\u0017062\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u00107J\u001e\u00108\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u00107J\u0016\u00109\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010:R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b>\u0012\b\b?\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006="}, d2={"Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox;", "", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "preferences", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;Landroidx/datastore/core/DataStore;)V", "queries", "Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;", "getQueries", "()Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;", "writes", "Lkotlinx/coroutines/sync/Mutex;", "log", "Lco/touchlab/kermit/Logger;", "episodeTitle", "Lkotlin/text/Regex;", "episodeBody", "posterPrefix", "", "ownerId", "", "posterKey", "Landroidx/datastore/preferences/core/Preferences$Key;", "id", "videoPrefix", "videoKey", "editDetails", "", "update", "Lkotlin/Function1;", "Landroidx/datastore/preferences/core/MutablePreferences;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observe", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;", "observeMessages", "Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$SavedMessage;", "episodeNotice", "Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$EpisodeNotice;", "entry", "unreadCount", "receive", "title", "body", "sentAt", "receivedAt", "posterPath", "videoUrl", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markRead", "Lapp/cash/sqldelight/db/QueryResult;", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "deleteAll", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "EpisodeNotice", "SavedMessage", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nNotificationInbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationInbox.kt\ncom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,140:1\n133#2,2:141\n135#2:152\n31#3,9:143\n*S KotlinDebug\n*F\n+ 1 NotificationInbox.kt\ncom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox\n*L\n56#1:141,2\n56#1:152\n56#1:143,9\n*E\n"})
public final class NotificationInbox {
    private final KawaiiDatabase database;
    private final DataStore<Preferences> preferences;
    private final Mutex writes;
    private final Logger log;
    private final Regex episodeTitle;
    private final Regex episodeBody;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public NotificationInbox(KawaiiDatabase database, DataStore<Preferences> preferences) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)database, (String)"database");
        Intrinsics.checkNotNullParameter(preferences, (String)"preferences");
        this.database = var1_1;
        this.preferences = var2_2;
        this.writes = MutexKt.Mutex$default((boolean)false, (int)1, null);
        this.log = Logger.Companion.withTag("NotificationInbox");
        this.episodeTitle = new Regex("\u00a1Nuevo cap\u00edtulo en (?:Subtitulado|Latino|Castellano)!");
        this.episodeBody = new Regex("(.+) - Episodio ([0-9]+)");
    }

    private final NotificationQueries getQueries() {
        return this.database.getNotificationQueries();
    }

    private static String posterPrefix(long ownerId) {
        return "notification_poster_" + ownerId + "_";
    }

    /*
     * WARNING - void declaration
     */
    private final Preferences.Key<String> posterKey(String id, long ownerId) {
        void var1_1;
        long l = ownerId;
        return PreferencesKeys.stringKey((String)("notification_poster_" + l + "_" + (String)var1_1));
    }

    private static String videoPrefix(long ownerId) {
        return "notification_video_" + ownerId + "_";
    }

    /*
     * WARNING - void declaration
     */
    private final Preferences.Key<String> videoKey(String id, long ownerId) {
        void var1_1;
        long l = ownerId;
        return PreferencesKeys.stringKey((String)("notification_video_" + l + "_" + (String)var1_1));
    }

    /*
     * Unable to fully structure code
     */
    private final Object editDetails(Function1<? super MutablePreferences, Unit> update, Continuation<? super Unit> $completion) {
        if (!($completion instanceof editDetails.1)) ** GOTO lbl-1000
        var3_5 = $completion;
        if ((var3_5.label & -2147483648) != 0) {
            var3_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ NotificationInbox this$0;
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
                    return NotificationInbox.access$editDetails(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable(update);
                $continuation.label = 1;
                if (PreferencesKt.edit(this.preferences, (Function2)((Function2)new Function2<MutablePreferences, Continuation<? super Unit>, Object>(update, null){
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ Function1<MutablePreferences, Unit> $update;
                    {
                        void var2_2;
                        void var1_1;
                        this.$update = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        MutablePreferences mutablePreferences = (MutablePreferences)this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.$update.invoke((Object)mutablePreferences);
                        return Unit.INSTANCE;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var1_1;
                        editDetails.2 var2_2;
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
                }), (Continuation)$continuation) == var4_6) {
                    return var4_6;
                }
            }
            case 1: {
                (Function1)var3_5.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                }
                catch (IOException error) {
                    $result = this.log;
                    (Throwable)error;
                    $this$iv.getTag();
                    error = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Warn;
                    var1_3.getConfig().getMinSeverity().compareTo((Enum)var2_4);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private Flow<List<NotificationEntry>> observe(long ownerId) {
        void var1_1;
        return FlowKt.flowOn((Flow)FlowKt.flow((Function2)((Function2)new Function2<FlowCollector<? super List<? extends NotificationEntry>>, Continuation<? super Unit>, Object>(this, (long)var1_1, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ NotificationInbox this$0;
            private /* synthetic */ long $ownerId;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$ownerId = var2_2;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void $this$flow;
                        ResultKt.throwOnFailure((Object)$result);
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$this$flow, (Flow)FlowQuery.mapToList((Flow)FlowQuery.toFlow(NotificationInbox.access$getQueries(this.this$0).selectVisible(this.$ownerId)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO())), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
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
                observe.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector<? super List<NotificationEntry>> p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        })), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
    }

    /*
     * WARNING - void declaration
     */
    public final Flow<List<SavedMessage>> observeMessages(long ownerId) {
        void var1_1;
        void var4_3 = var1_1;
        NotificationInbox notificationInbox = this;
        return FlowKt.flowOn((Flow)FlowKt.combine((Flow)FlowKt.flowOn((Flow)FlowKt.flow((Function2)((Function2)new /* invalid duplicate definition of identical inner class */)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO())), (Flow)FlowKt.catch((Flow)this.preferences.getData(), (Function3)((Function3)new Function3<FlowCollector<? super Preferences>, Throwable, Continuation<? super Unit>, Object>(null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                block5: {
                    FlowCollector flowCollector = (FlowCollector)this.L$0;
                    Throwable throwable = (Throwable)this.L$1;
                    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            void $this$catch;
                            void it;
                            ResultKt.throwOnFailure((Object)$result);
                            if (!(it instanceof IOException)) break;
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)it);
                            this.label = 1;
                            if ($this$catch.emit((Object)PreferencesFactory.createEmpty(), (Continuation)this) == object) {
                                return object;
                            }
                            break block5;
                        }
                        case 1: {
                            void var1_1;
                            ResultKt.throwOnFailure((Object)var1_1);
                            break block5;
                        }
                    }
                    throw throwable;
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            private static Object invoke(FlowCollector<? super Preferences> p1, Throwable p2, Continuation<? super Unit> p3) {
                void var1_1;
                FlowCollector<? super Preferences> flowCollector;
                var var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = flowCollector;
                var2_2.L$1 = var1_1;
                return var2_2.invokeSuspend(Unit.INSTANCE);
            }
        })), (Function3)((Function3)new Function3<List<? extends NotificationEntry>, Preferences, Continuation<? super List<? extends SavedMessage>>, Object>(this, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Preferences L$1$5f790d9c;
            private /* synthetic */ NotificationInbox this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(3, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void $this$mapTo$iv$iv;
                void $this$map$iv;
                Iterable messages;
                List list = (List)this.L$0;
                Preferences preferences = this.L$1$5f790d9c;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                Map catalogPosters = new LinkedHashMap<K, V>();
                messages = messages;
                NotificationInbox notificationInbox = this.this$0;
                Iterator<T> iterator = $this$map$iv;
                Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    void details;
                    void entry;
                    item$iv$iv = (NotificationEntry)item$iv$iv;
                    Collection collection = destination$iv$iv;
                    EpisodeNotice episode = NotificationInbox.access$episodeNotice(notificationInbox, (NotificationEntry)entry);
                    String string2 = (String)details.get(NotificationInbox.access$posterKey(notificationInbox, entry.getId(), entry.getOwner_id()));
                    if (string2 == null) {
                        Object object = episode;
                        if (object != null && (object = ((EpisodeNotice)object).getAnimeName()) != null) {
                            Object name = object;
                            if (!catalogPosters.containsKey(name)) {
                                Object object2;
                                Map map2 = catalogPosters;
                                Object object3 = (SelectPostersByExactName)CollectionsKt.singleOrNull((List)NotificationInbox.access$getDatabase$p(notificationInbox).getAnimeQueries().selectPostersByExactName((String)name).executeAsList());
                                if (object3 != null && (object3 = ((SelectPostersByExactName)object3).getPoster()) != null) {
                                    Object object4 = object3;
                                    object2 = !StringsKt.isBlank((CharSequence)((CharSequence)object3)) ? object3 : null;
                                } else {
                                    object2 = null;
                                }
                                object3 = object2;
                                map2.put(name, object3);
                            }
                            string2 = (String)catalogPosters.get(name);
                        } else {
                            string2 = null;
                        }
                    }
                    String poster = string2;
                    collection.add(new SavedMessage((NotificationEntry)entry, poster, episode, (String)details.get(NotificationInbox.access$videoKey(notificationInbox, entry.getId(), entry.getOwner_id()))));
                }
                return list;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(List<NotificationEntry> p1, Preferences p2, Continuation<? super List<SavedMessage>> p3) {
                void var2_2;
                void var1_1;
                var var3_3;
                var3_3 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                var3_3.L$1$5f790d9c = var2_2;
                return var3_3.invokeSuspend(Unit.INSTANCE);
            }
        })), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
    }

    /*
     * WARNING - void declaration
     */
    private final EpisodeNotice episodeNotice(NotificationEntry entry) {
        MatchResult matchResult;
        if (entry.getOwner_id() > 0L && this.episodeTitle.matches((CharSequence)entry.getTitle()) && (matchResult = this.episodeBody.matchEntire((CharSequence)entry.getBody())) != null && (matchResult = matchResult.getDestructured()) != null) {
            void var1_1;
            void var2_2;
            entry = matchResult;
            String name = (String)matchResult.getMatch().getGroupValues().get(1);
            String number = (String)entry.getMatch().getGroupValues().get(2);
            return new EpisodeNotice((String)var2_2, (String)var1_1);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public final Flow<Long> unreadCount(long ownerId) {
        void var1_1;
        return FlowKt.flowOn((Flow)FlowKt.flow((Function2)((Function2)new Function2<FlowCollector<? super Long>, Continuation<? super Unit>, Object>(this, (long)var1_1, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ NotificationInbox this$0;
            private /* synthetic */ long $ownerId;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$ownerId = var2_2;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                FlowCollector flowCollector = (FlowCollector)this.L$0;
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void $this$flow;
                        ResultKt.throwOnFailure((Object)$result);
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)flowCollector);
                        this.label = 1;
                        if (FlowKt.emitAll((FlowCollector)$this$flow, (Flow)FlowQuery.mapToOne((Flow)FlowQuery.toFlow(NotificationInbox.access$getQueries(this.this$0).countUnread(this.$ownerId)), (CoroutineContext)((CoroutineContext)Dispatchers.getIO())), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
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
                unreadCount.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(FlowCollector<? super Long> p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        })), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()));
    }

    /*
     * WARNING - void declaration
     */
    private Object receive(String id, long ownerId, String title, String body, long sentAt, long receivedAt, String posterPath, String videoUrl, Continuation<? super Unit> $completion) {
        void var2_2;
        void var1_1;
        Object object = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, (long)var2_2, title, body, sentAt, receivedAt, videoUrl, posterPath, null){
            private Mutex L$0$5f790d9c;
            private Object L$1;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private Object L$5;
            private Object L$6;
            private long J$0;
            private long J$1;
            private long J$2;
            private int label;
            private /* synthetic */ NotificationInbox this$0;
            private /* synthetic */ String $id;
            private /* synthetic */ long $ownerId;
            private /* synthetic */ String $title;
            private /* synthetic */ String $body;
            private /* synthetic */ long $sentAt;
            private /* synthetic */ long $receivedAt;
            private /* synthetic */ String $videoUrl;
            private /* synthetic */ String $posterPath;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$id = var2_2;
                this.$ownerId = var3_3;
                this.$title = $title;
                this.$body = $body;
                this.$sentAt = $sentAt;
                this.$receivedAt = $receivedAt;
                this.$videoUrl = $videoUrl;
                this.$posterPath = $posterPath;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var15_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var2_4 = NotificationInbox.access$getWrites$p(this.this$0);
                        var3_5 = this.this$0;
                        var4_6 = this.$id;
                        var5_7 = this.$ownerId;
                        var7_8 = this.$title;
                        var8_9 = this.$body;
                        var9_10 = this.$sentAt;
                        var11_11 = this.$receivedAt;
                        var13_12 = this.$videoUrl;
                        var14_13 = this.$posterPath;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1 = var3_5;
                        this.L$2 = var4_6;
                        this.L$3 = var7_8;
                        this.L$4 = var8_9;
                        this.L$5 = var13_12;
                        this.L$6 = var14_13;
                        this.J$0 = var5_7;
                        this.J$1 = var9_10;
                        this.J$2 = var11_11;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock(null, (Continuation)this) == var15_3) {
                            return var15_3;
                        }
                        ** GOTO lbl42
                    }
                    case 1: {
                        var11_11 = this.J$2;
                        var9_10 = this.J$1;
                        var5_7 = this.J$0;
                        var14_13 = (String)this.L$6;
                        var13_12 = (String)this.L$5;
                        var8_9 = (String)this.L$4;
                        var7_8 = (String)this.L$3;
                        var4_6 = (String)this.L$2;
                        var3_5 = (NotificationInbox)this.L$1;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
lbl42:
                        // 3 sources

                        NotificationInbox.access$getQueries(var3_5).insertMessage(var4_6, var5_7, var7_8, var8_9, var9_10, var11_11);
                        v0 = var13_12;
                        if (v0 != null) {
                            $result = v0;
                            var7_8 = v0;
                            v1 = NotificationPolicyKt.isAllowedExternalVideoUrl(v0) ? $result : null;
                        } else {
                            v1 = videoLink = null;
                        }
                        if (var14_13 != null || videoLink != null) {
                            v2 = var3_5;
                            this.L$0$5f790d9c = $this$withLock_u24default$iv;
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 2;
                            if (NotificationInbox.access$editDetails(v2, (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$0$0(com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox java.lang.String long java.lang.String java.lang.String androidx.datastore.preferences.core.MutablePreferences ), (Landroidx/datastore/preferences/core/MutablePreferences;)Lkotlin/Unit;)((NotificationInbox)v2, (String)var4_6, (long)var5_7, (String)var14_13, (String)videoLink), (Continuation)this) == var15_3) {
                                return var15_3;
                            }
                        }
                    }
                    case 2: {
                        (String)this.L$1;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        try {
                            ResultKt.throwOnFailure((Object)var1_1);
                        }
                        catch (Throwable var1_2) {
                            var2_4.unlock(null);
                            throw var1_2;
                        }
                        $this$withLock_u24default$iv.unlock(null);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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

            /*
             * WARNING - void declaration
             */
            private static final Unit invokeSuspend$lambda$0$0(NotificationInbox this$0, String $id, long $ownerId, String $posterPath, String $videoLink, MutablePreferences details) {
                void var2_2;
                void var1_1;
                Preferences.Key poster = NotificationInbox.access$posterKey(this$0, $id, $ownerId);
                NotificationInbox video = NotificationInbox.access$videoKey(this$0, (String)var1_1, (long)var2_2);
                if ($posterPath != null && details.get(poster) == null) {
                    details.set(poster, (Object)$posterPath);
                }
                if ($videoLink != null && details.get((Preferences.Key)video) == null) {
                    NotificationInbox notificationInbox;
                    details.set((Preferences.Key)notificationInbox, (Object)$videoLink);
                }
                return Unit.INSTANCE;
            }
        }), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object receive$default$52ebcb4f(NotificationInbox notificationInbox, String string2, long l, String string3, String string4, long l2, long l3, String string5, String string6, Continuation continuation, int n) {
        if ((n & 0x40) != 0) {
            string5 = null;
        }
        if ((n & 0x80) != 0) {
            string6 = null;
        }
        String string7 = string3;
        String string8 = string4;
        Continuation continuation2 = continuation;
        string4 = string6;
        string3 = string5;
        long l4 = l3;
        long l5 = l2;
        String string9 = string8;
        String string10 = string7;
        long l6 = l;
        Object object = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (Continuation)continuation2);
        if (object != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            object = Unit.INSTANCE;
        }
        return object;
    }

    /*
     * WARNING - void declaration
     */
    public final Object markRead(String id, long ownerId, Continuation<? super QueryResult<Long>> $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super QueryResult<Long>>, Object>(this, (String)var1_1, (long)var2_2, null){
            private int label;
            private /* synthetic */ NotificationInbox this$0;
            private /* synthetic */ String $id;
            private /* synthetic */ long $ownerId;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$id = var2_2;
                this.$ownerId = var3_3;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                return NotificationInbox.access$getQueries(this.this$0).markRead(this.$id, this.$ownerId);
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
            private Object invoke(CoroutineScope p1, Continuation<? super QueryResult<Long>> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    /*
     * WARNING - void declaration
     */
    public final Object delete(String id, long ownerId, Continuation<? super Unit> $completion) {
        void var2_2;
        void var1_1;
        Object object = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, (long)var2_2, null){
            private Mutex L$0$5f790d9c;
            private NotificationInbox L$1$5f790d9c;
            private Object L$2;
            private long J$0;
            private int label;
            private /* synthetic */ NotificationInbox this$0;
            private /* synthetic */ String $id;
            private /* synthetic */ long $ownerId;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$id = var2_2;
                this.$ownerId = var3_3;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var7_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var2_4 = NotificationInbox.access$getWrites$p(this.this$0);
                        var3_5 = this.this$0;
                        var4_6 = this.$id;
                        var5_7 = this.$ownerId;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = var3_5;
                        this.L$2 = var4_6;
                        this.J$0 = var5_7;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock(null, (Continuation)this) == var7_3) {
                            return var7_3;
                        }
                        ** GOTO lbl24
                    }
                    case 1: {
                        var5_7 = this.J$0;
                        var4_6 = (String)this.L$2;
                        var3_5 = this.L$1$5f790d9c;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
lbl24:
                        // 3 sources

                        NotificationInbox.access$getQueries(var3_5).deleteMessage(var4_6, var5_7);
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = null;
                        this.L$2 = null;
                        this.label = 2;
                        if (NotificationInbox.access$editDetails(var3_5, (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$0$0(long com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox java.lang.String androidx.datastore.preferences.core.MutablePreferences ), (Landroidx/datastore/preferences/core/MutablePreferences;)Lkotlin/Unit;)((long)var5_7, (NotificationInbox)var3_5, (String)var4_6), (Continuation)this) == var7_3) {
                            return var7_3;
                        }
                    }
                    case 2: {
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        try {
                            ResultKt.throwOnFailure((Object)var1_1);
                        }
                        catch (Throwable var1_2) {
                            var2_4.unlock(null);
                            throw var1_2;
                        }
                        $this$withLock_u24default$iv.unlock(null);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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

            private static final Unit invokeSuspend$lambda$0$0(long $ownerId, NotificationInbox this$0, String $id, MutablePreferences details) {
                long l;
                Object[] objectArray = new Long[2];
                Object[] objectArray2 = objectArray;
                objectArray[0] = l;
                objectArray2[1] = 0L;
                Iterator<E> iterator = SetsKt.setOf((Object[])objectArray2).iterator();
                while (iterator.hasNext()) {
                    long owner = ((Number)iterator.next()).longValue();
                    details.remove(NotificationInbox.access$posterKey(this$0, $id, owner));
                    details.remove(NotificationInbox.access$videoKey(this$0, $id, owner));
                }
                return Unit.INSTANCE;
            }
        }), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public final Object deleteAll(long ownerId, Continuation<? super Unit> $completion) {
        void var3_2;
        void var1_1;
        Object object = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (long)var1_1, null){
            private Mutex L$0$5f790d9c;
            private Object L$1;
            private long J$0;
            private int label;
            private /* synthetic */ NotificationInbox this$0;
            private /* synthetic */ long $ownerId;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$ownerId = var2_2;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var6_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var2_4 = NotificationInbox.access$getWrites$p(this.this$0);
                        var3_5 = this.this$0;
                        var4_6 = this.$ownerId;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1 = var3_5;
                        this.J$0 = var4_6;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock(null, (Continuation)this) == var6_3) {
                            return var6_3;
                        }
                        ** GOTO lbl21
                    }
                    case 1: {
                        var4_6 = this.J$0;
                        var3_5 = (NotificationInbox)this.L$1;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
lbl21:
                        // 3 sources

                        NotificationInbox.access$getQueries(var3_5).deleteVisible(var4_6);
                        v0 = new String[4];
                        $result = v0;
                        v0[0] = NotificationInbox.access$posterPrefix(var3_5, var4_6);
                        $result[1] = NotificationInbox.access$posterPrefix(var3_5, 0L);
                        $result[2] = NotificationInbox.access$videoPrefix(var3_5, var4_6);
                        $result[3] = NotificationInbox.access$videoPrefix(var3_5, 0L);
                        prefixes = SetsKt.setOf((Object[])$result);
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        this.label = 2;
                        if (NotificationInbox.access$editDetails(var3_5, (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$0$0(java.util.Set androidx.datastore.preferences.core.MutablePreferences ), (Landroidx/datastore/preferences/core/MutablePreferences;)Lkotlin/Unit;)((Set)prefixes), (Continuation)this) == var6_3) {
                            return var6_3;
                        }
                    }
                    case 2: {
                        (Set)this.L$1;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        try {
                            ResultKt.throwOnFailure((Object)var1_1);
                        }
                        catch (Throwable var1_2) {
                            var2_4.unlock(null);
                            throw var1_2;
                        }
                        $this$withLock_u24default$iv.unlock(null);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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

            private static final Unit invokeSuspend$lambda$0$0(Set $prefixes, MutablePreferences details) {
                T t;
                Iterator<T> iterator = details.asMap().keySet();
                Collection destination$iv$iv = new ArrayList<E>();
                iterator = iterator.iterator();
                while (iterator.hasNext()) {
                    boolean bl;
                    E element$iv$iv = iterator.next();
                    Preferences.Key key = (Preferences.Key)element$iv$iv;
                    Iterable $this$any$iv = $prefixes;
                    if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                        for (T t2 : $this$any$iv) {
                            String it = (String)t2;
                            if (!StringsKt.startsWith$default((String)key.getName(), (String)it, (boolean)false, (int)2, null)) continue;
                            bl = true;
                            break;
                        }
                    } else {
                        bl = false;
                    }
                    if (!bl) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                iterator = (List)t;
                iterator = iterator.iterator();
                while (iterator.hasNext()) {
                    Set set;
                    t = iterator.next();
                    Set it = (Preferences.Key)t;
                    details.remove((Preferences.Key)set);
                }
                return Unit.INSTANCE;
            }
        }), (Continuation)var3_2);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$editDetails(NotificationInbox $this, Function1 update, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.editDetails((Function1<? super MutablePreferences, Unit>)var1_1, (Continuation<? super Unit>)var2_2);
    }

    public static final /* synthetic */ NotificationQueries access$getQueries(NotificationInbox $this) {
        NotificationInbox notificationInbox = $this;
        return notificationInbox.database.getNotificationQueries();
    }

    public static final /* synthetic */ EpisodeNotice access$episodeNotice(NotificationInbox $this, NotificationEntry entry) {
        MatchResult matchResult;
        String string2;
        Object object = $this;
        if (((NotificationEntry)((Object)string2)).getOwner_id() > 0L && ((NotificationInbox)object).episodeTitle.matches((CharSequence)((NotificationEntry)((Object)string2)).getTitle()) && (matchResult = ((NotificationInbox)object).episodeBody.matchEntire((CharSequence)((NotificationEntry)((Object)string2)).getBody())) != null && (matchResult = matchResult.getDestructured()) != null) {
            object = matchResult;
            string2 = (String)matchResult.getMatch().getGroupValues().get(1);
            object = (String)object.getMatch().getGroupValues().get(2);
            return new EpisodeNotice(string2, (String)object);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Preferences.Key access$posterKey(NotificationInbox $this, String id, long ownerId) {
        void var1_1;
        void var2_2;
        void var6_3 = var2_2;
        NotificationInbox notificationInbox = $this;
        void var8_4 = var6_3;
        return PreferencesKeys.stringKey((String)("notification_poster_" + (long)var8_4 + "_" + (String)var1_1));
    }

    public static final /* synthetic */ KawaiiDatabase access$getDatabase$p(NotificationInbox $this) {
        return $this.database;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Preferences.Key access$videoKey(NotificationInbox $this, String id, long ownerId) {
        void var1_1;
        void var2_2;
        void var6_3 = var2_2;
        NotificationInbox notificationInbox = $this;
        void var8_4 = var6_3;
        return PreferencesKeys.stringKey((String)("notification_video_" + (long)var8_4 + "_" + (String)var1_1));
    }

    public static final /* synthetic */ Mutex access$getWrites$p(NotificationInbox $this) {
        return $this.writes;
    }

    public static final /* synthetic */ String access$posterPrefix(NotificationInbox $this, long ownerId) {
        long l = ownerId;
        return "notification_poster_" + l + "_";
    }

    public static final /* synthetic */ String access$videoPrefix(NotificationInbox $this, long ownerId) {
        long l = ownerId;
        return "notification_video_" + l + "_";
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$EpisodeNotice;", "", "animeName", "", "number", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAnimeName", "()Ljava/lang/String;", "getNumber", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class EpisodeNotice {
        private final String animeName;
        private final String number;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public EpisodeNotice(String animeName, String number) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
            Intrinsics.checkNotNullParameter((Object)number, (String)"number");
            this.animeName = var1_1;
            this.number = var2_2;
        }

        public final String getAnimeName() {
            return this.animeName;
        }

        public final String getNumber() {
            return this.number;
        }

        private String component1() {
            return this.animeName;
        }

        private String component2() {
            return this.number;
        }

        /*
         * WARNING - void declaration
         */
        private static EpisodeNotice copy(String animeName, String number) {
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
            Intrinsics.checkNotNullParameter((Object)number, (String)"number");
            return new EpisodeNotice(string2, (String)var1_1);
        }

        private static /* synthetic */ EpisodeNotice copy$default$29fad0(EpisodeNotice object, String string2, String string3, int n) {
            if ((n & 1) != 0) {
                string2 = ((EpisodeNotice)object).animeName;
            }
            if ((n & 2) != 0) {
                string3 = ((EpisodeNotice)object).number;
            }
            String string4 = string2;
            string2 = string3;
            object = string4;
            Intrinsics.checkNotNullParameter((Object)string4, (String)"animeName");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"number");
            return new EpisodeNotice((String)object, string2);
        }

        public final String toString() {
            return "EpisodeNotice(animeName=" + this.animeName + ", number=" + this.number + ")";
        }

        public final int hashCode() {
            int n = this.animeName.hashCode();
            n = n * 31 + this.number.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            EpisodeNotice episodeNotice;
            if (this == other) {
                return true;
            }
            if (!(other instanceof EpisodeNotice)) {
                return false;
            }
            episodeNotice = episodeNotice;
            if (!Intrinsics.areEqual((Object)this.animeName, (Object)episodeNotice.animeName)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.number, (Object)episodeNotice.number);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bH\u00d6\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$SavedMessage;", "", "entry", "Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;", "posterPath", "", "episode", "Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$EpisodeNotice;", "videoUrl", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$EpisodeNotice;Ljava/lang/String;)V", "getEntry", "()Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;", "getPosterPath", "()Ljava/lang/String;", "getEpisode", "()Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$EpisodeNotice;", "getVideoUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class SavedMessage {
        private final NotificationEntry entry;
        private final String posterPath;
        private final EpisodeNotice episode;
        private final String videoUrl;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public SavedMessage(NotificationEntry entry, String posterPath, EpisodeNotice episode, String videoUrl) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)entry, (String)"entry");
            this.entry = var1_1;
            this.posterPath = var2_2;
            this.episode = var3_3;
            this.videoUrl = videoUrl;
        }

        public final NotificationEntry getEntry() {
            return this.entry;
        }

        public final String getPosterPath() {
            return this.posterPath;
        }

        public final EpisodeNotice getEpisode() {
            return this.episode;
        }

        public final String getVideoUrl() {
            return this.videoUrl;
        }

        private NotificationEntry component1() {
            return this.entry;
        }

        private String component2() {
            return this.posterPath;
        }

        private EpisodeNotice component3() {
            return this.episode;
        }

        private String component4() {
            return this.videoUrl;
        }

        /*
         * WARNING - void declaration
         */
        private static SavedMessage copy(NotificationEntry entry, String posterPath, EpisodeNotice episode, String videoUrl) {
            void var3_3;
            void var2_2;
            void var1_1;
            NotificationEntry notificationEntry;
            Intrinsics.checkNotNullParameter((Object)entry, (String)"entry");
            return new SavedMessage(notificationEntry, (String)var1_1, (EpisodeNotice)var2_2, (String)var3_3);
        }

        private static /* synthetic */ SavedMessage copy$default$4dda193a(SavedMessage object, NotificationEntry object2, String object3, EpisodeNotice object4, String string2, int n) {
            if ((n & 1) != 0) {
                object2 = ((SavedMessage)object).entry;
            }
            if ((n & 2) != 0) {
                object3 = ((SavedMessage)object).posterPath;
            }
            if ((n & 4) != 0) {
                object4 = ((SavedMessage)object).episode;
            }
            if ((n & 8) != 0) {
                string2 = ((SavedMessage)object).videoUrl;
            }
            NotificationEntry notificationEntry = object2;
            String string3 = object3;
            EpisodeNotice episodeNotice = object4;
            object4 = string2;
            object3 = episodeNotice;
            object2 = string3;
            object = notificationEntry;
            Intrinsics.checkNotNullParameter((Object)notificationEntry, (String)"entry");
            return new SavedMessage((NotificationEntry)object, (String)object2, (EpisodeNotice)object3, (String)object4);
        }

        public final String toString() {
            return "SavedMessage(entry=" + this.entry + ", posterPath=" + this.posterPath + ", episode=" + this.episode + ", videoUrl=" + this.videoUrl + ")";
        }

        public final int hashCode() {
            int n = this.entry.hashCode();
            n = n * 31 + (this.posterPath == null ? 0 : this.posterPath.hashCode());
            n = n * 31 + (this.episode == null ? 0 : this.episode.hashCode());
            n = n * 31 + (this.videoUrl == null ? 0 : this.videoUrl.hashCode());
            return n;
        }

        public final boolean equals(Object other) {
            SavedMessage savedMessage;
            if (this == other) {
                return true;
            }
            if (!(other instanceof SavedMessage)) {
                return false;
            }
            savedMessage = savedMessage;
            if (!Intrinsics.areEqual((Object)this.entry, (Object)savedMessage.entry)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.posterPath, (Object)savedMessage.posterPath)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.episode, (Object)savedMessage.episode)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.videoUrl, (Object)savedMessage.videoUrl);
        }
    }
}

