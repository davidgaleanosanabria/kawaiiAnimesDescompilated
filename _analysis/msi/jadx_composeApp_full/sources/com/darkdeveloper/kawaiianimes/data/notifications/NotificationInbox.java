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
import com.darkdeveloper.kawaiianimes.db.KawaiiDatabase;
import com.darkdeveloper.kawaiianimes.db.NotificationEntry;
import com.darkdeveloper.kawaiianimes.db.NotificationQueries;
import com.darkdeveloper.kawaiianimes.db.SelectPostersByExactName;
import java.io.IOException;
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
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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

/* JADX INFO: compiled from: NotificationInbox.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0002;<B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00192\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u00192\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\"\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001e0 H\u0082@¢\u0006\u0002\u0010\"J\u001a\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0$2\u0006\u0010\u0016\u001a\u00020\u0017J\u001a\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0%0$2\u0006\u0010\u0016\u001a\u00020\u0017J\u0012\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020&H\u0002J\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170$2\u0006\u0010\u0016\u001a\u00020\u0017JV\u0010-\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u00172\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0015H\u0086@¢\u0006\u0002\u00104J$\u00105\u001a\b\u0012\u0004\u0012\u00020\u0017062\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u00107J\u001e\u00108\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u00107J\u0016\u00109\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010:R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b>\u0012\b\b?\u0012\u0004\b\u0003\u0010\u0000¨\u0006="}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox;", "", "database", "Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;", "preferences", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/KawaiiDatabase;Landroidx/datastore/core/DataStore;)V", "queries", "Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;", "getQueries", "()Lcom/darkdeveloper/kawaiianimes/db/NotificationQueries;", "writes", "Lkotlinx/coroutines/sync/Mutex;", "log", "Lco/touchlab/kermit/Logger;", "episodeTitle", "Lkotlin/text/Regex;", "episodeBody", "posterPrefix", "", "ownerId", "", "posterKey", "Landroidx/datastore/preferences/core/Preferences$Key;", "id", "videoPrefix", "videoKey", "editDetails", "", "update", "Lkotlin/Function1;", "Landroidx/datastore/preferences/core/MutablePreferences;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observe", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;", "observeMessages", "Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$SavedMessage;", "episodeNotice", "Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$EpisodeNotice;", "entry", "unreadCount", "receive", "title", "body", "sentAt", "receivedAt", "posterPath", "videoUrl", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markRead", "Lapp/cash/sqldelight/db/QueryResult;", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "deleteAll", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "EpisodeNotice", "SavedMessage", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nNotificationInbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationInbox.kt\ncom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,140:1\n133#2,2:141\n135#2:152\n31#3,9:143\n*S KotlinDebug\n*F\n+ 1 NotificationInbox.kt\ncom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox\n*L\n56#1:141,2\n56#1:152\n56#1:143,9\n*E\n"})
public final class NotificationInbox {
    private final KawaiiDatabase database;
    private final DataStore<Preferences> preferences;
    private final Mutex writes;
    private final Logger log;
    private final Regex episodeTitle;
    private final Regex episodeBody;

    @JvmField
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$editDetails$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationInbox.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$editDetails$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "NotificationInbox.kt", l = {54}, nl = {55}, i = {0}, s = {"L$0"}, n = {"update"}, m = "editDetails", c = "com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return NotificationInbox.this.editDetails(null, (Continuation) this);
        }
    }

    public NotificationInbox(KawaiiDatabase database, DataStore<Preferences> dataStore) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(dataStore, "preferences");
        this.database = database;
        this.preferences = dataStore;
        this.writes = MutexKt.Mutex$default(false, 1, (Object) null);
        this.log = Logger.Companion.withTag("NotificationInbox");
        this.episodeTitle = new Regex("¡Nuevo capítulo en (?:Subtitulado|Latino|Castellano)!");
        this.episodeBody = new Regex("(.+) - Episodio ([0-9]+)");
    }

    /* JADX INFO: compiled from: NotificationInbox.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$EpisodeNotice.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$EpisodeNotice;", "", "animeName", "", "number", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAnimeName", "()Ljava/lang/String;", "getNumber", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class EpisodeNotice {
        private final String animeName;
        private final String number;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.animeName;
        }

        private String component2() {
            return this.number;
        }

        private static EpisodeNotice copy(String animeName, String number) {
            Intrinsics.checkNotNullParameter(animeName, "animeName");
            Intrinsics.checkNotNullParameter(number, "number");
            return new EpisodeNotice(animeName, number);
        }

        public final String toString() {
            return "EpisodeNotice(animeName=" + this.animeName + ", number=" + this.number + ")";
        }

        public final int hashCode() {
            return (this.animeName.hashCode() * 31) + this.number.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EpisodeNotice)) {
                return false;
            }
            EpisodeNotice episodeNotice = (EpisodeNotice) other;
            return Intrinsics.areEqual(this.animeName, episodeNotice.animeName) && Intrinsics.areEqual(this.number, episodeNotice.number);
        }

        public EpisodeNotice(String animeName, String number) {
            Intrinsics.checkNotNullParameter(animeName, "animeName");
            Intrinsics.checkNotNullParameter(number, "number");
            this.animeName = animeName;
            this.number = number;
        }

        public final String getAnimeName() {
            return this.animeName;
        }

        public final String getNumber() {
            return this.number;
        }

        private static /* synthetic */ EpisodeNotice copy$default$29fad0(EpisodeNotice episodeNotice, String str, String str2, int i) {
            if ((i & 1) != 0) {
                str = episodeNotice.animeName;
            }
            if ((i & 2) != 0) {
                str2 = episodeNotice.number;
            }
            String str3 = str;
            String str4 = str2;
            Intrinsics.checkNotNullParameter(str3, "animeName");
            Intrinsics.checkNotNullParameter(str4, "number");
            return new EpisodeNotice(str3, str4);
        }
    }

    /* JADX INFO: compiled from: NotificationInbox.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$SavedMessage.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eÊ\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$SavedMessage;", "", "entry", "Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;", "posterPath", "", "episode", "Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$EpisodeNotice;", "videoUrl", "<init>", "(Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$EpisodeNotice;Ljava/lang/String;)V", "getEntry", "()Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;", "getPosterPath", "()Ljava/lang/String;", "getEpisode", "()Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$EpisodeNotice;", "getVideoUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class SavedMessage {
        private final NotificationEntry entry;
        private final String posterPath;
        private final EpisodeNotice episode;
        private final String videoUrl;

        @JvmField
        private static int $stable;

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

        private static SavedMessage copy(NotificationEntry entry, String posterPath, EpisodeNotice episode, String videoUrl) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return new SavedMessage(entry, posterPath, episode, videoUrl);
        }

        public final String toString() {
            return "SavedMessage(entry=" + this.entry + ", posterPath=" + this.posterPath + ", episode=" + this.episode + ", videoUrl=" + this.videoUrl + ")";
        }

        public final int hashCode() {
            return (((((this.entry.hashCode() * 31) + (this.posterPath == null ? 0 : this.posterPath.hashCode())) * 31) + (this.episode == null ? 0 : this.episode.hashCode())) * 31) + (this.videoUrl == null ? 0 : this.videoUrl.hashCode());
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SavedMessage)) {
                return false;
            }
            SavedMessage savedMessage = (SavedMessage) other;
            return Intrinsics.areEqual(this.entry, savedMessage.entry) && Intrinsics.areEqual(this.posterPath, savedMessage.posterPath) && Intrinsics.areEqual(this.episode, savedMessage.episode) && Intrinsics.areEqual(this.videoUrl, savedMessage.videoUrl);
        }

        static {
            int i = NotificationEntry.$stable;
        }

        public SavedMessage(NotificationEntry entry, String posterPath, EpisodeNotice episode, String videoUrl) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.entry = entry;
            this.posterPath = posterPath;
            this.episode = episode;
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

        private static /* synthetic */ SavedMessage copy$default$4dda193a(SavedMessage savedMessage, NotificationEntry notificationEntry, String str, EpisodeNotice episodeNotice, String str2, int i) {
            if ((i & 1) != 0) {
                notificationEntry = savedMessage.entry;
            }
            if ((i & 2) != 0) {
                str = savedMessage.posterPath;
            }
            if ((i & 4) != 0) {
                episodeNotice = savedMessage.episode;
            }
            if ((i & 8) != 0) {
                str2 = savedMessage.videoUrl;
            }
            NotificationEntry notificationEntry2 = notificationEntry;
            Intrinsics.checkNotNullParameter(notificationEntry2, "entry");
            return new SavedMessage(notificationEntry2, str, episodeNotice, str2);
        }
    }

    private final NotificationQueries getQueries() {
        return this.database.getNotificationQueries();
    }

    private static String posterPrefix(long ownerId) {
        return "notification_poster_" + ownerId + "_";
    }

    private static String videoPrefix(long ownerId) {
        return "notification_video_" + ownerId + "_";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object editDetails(Function1<? super MutablePreferences, Unit> function1, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) continuation;
            anonymousClass1 = anonymousClass2;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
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
                    DataStore<Preferences> dataStore = this.preferences;
                    C00982 c00982 = new C00982(function1, null);
                    AnonymousClass1 anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.label = 1;
                    if (PreferencesKt.edit(dataStore, c00982, anonymousClass3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (IOException error) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$editDetails$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationInbox.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$editDetails$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"})
    @DebugMetadata(f = "NotificationInbox.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$editDetails$2", v = 2)
    static final class C00982 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Function1<MutablePreferences, Unit> $update;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00982(Function1<? super MutablePreferences, Unit> function1, Continuation<? super C00982> continuation) {
            super(2, continuation);
            this.$update = function1;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c00982 = new C00982(this.$update, continuation);
            c00982.L$0 = value;
            return c00982;
        }

        private Object invoke(MutablePreferences p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            MutablePreferences it = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            this.$update.invoke(it);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((MutablePreferences) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$observe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationInbox.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$observe$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;"})
    @DebugMetadata(f = "NotificationInbox.kt", l = {61}, nl = {62}, i = {0}, s = {"L$0"}, n = {"$this$flow"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$observe$1", v = 2)
    static final class C01001 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends NotificationEntry>>, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ long $ownerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01001(long $ownerId, Continuation<? super C01001> continuation) {
            super(2, continuation);
            this.$ownerId = $ownerId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01001 = NotificationInbox.this.new C01001(this.$ownerId, continuation);
            c01001.L$0 = value;
            return c01001;
        }

        private Object invoke(FlowCollector<? super List<NotificationEntry>> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            FlowCollector $this$flow = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$flow);
                    this.label = 1;
                    if (FlowKt.emitAll($this$flow, FlowQuery.mapToList(FlowQuery.toFlow(NotificationInbox.access$getQueries(NotificationInbox.this).selectVisible(this.$ownerId)), Dispatchers.getIO()), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((FlowCollector) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private Flow<List<NotificationEntry>> observe(long ownerId) {
        return FlowKt.flowOn(FlowKt.flow(new C01001(ownerId, null)), Dispatchers.getIO());
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$observeMessages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationInbox.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$observeMessages$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Landroidx/datastore/preferences/core/Preferences;", "it", ""})
    @DebugMetadata(f = "NotificationInbox.kt", l = {66}, nl = {-1}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$catch", "it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$observeMessages$1", v = 2)
    static final class C01011 extends SuspendLambda implements Function3<FlowCollector<? super Preferences>, Throwable, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Object L$1;

        C01011(Continuation<? super C01011> continuation) {
            super(3, continuation);
        }

        private static Object invoke(FlowCollector<? super Preferences> flowCollector, Throwable p2, Continuation<? super Unit> continuation) {
            C01011 c01011 = new C01011(continuation);
            c01011.L$0 = flowCollector;
            c01011.L$1 = p2;
            return c01011.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) throws Throwable {
            FlowCollector $this$catch = (FlowCollector) this.L$0;
            Throwable it = (Throwable) this.L$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!(it instanceof IOException)) {
                        throw it;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$catch);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(it);
                    this.label = 1;
                    if ($this$catch.emit(PreferencesFactory.createEmpty(), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            C01011 c01011 = new C01011((Continuation) p3);
            c01011.L$0 = (FlowCollector) p1;
            c01011.L$1 = (Throwable) p2;
            return c01011.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$observeMessages$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationInbox.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$observeMessages$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lcom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$SavedMessage;", "messages", "Lcom/darkdeveloper/kawaiianimes/db/NotificationEntry;", "details", "Landroidx/datastore/preferences/core/Preferences;"})
    @DebugMetadata(f = "NotificationInbox.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$observeMessages$2", v = 2)
    @SourceDebugExtension({"SMAP\nNotificationInbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationInbox.kt\ncom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$observeMessages$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1745#2:141\n1820#2,2:142\n1822#2:145\n1#3:144\n*S KotlinDebug\n*F\n+ 1 NotificationInbox.kt\ncom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$observeMessages$2\n*L\n69#1:141\n69#1:142,2\n69#1:145\n*E\n"})
    static final class C01022 extends SuspendLambda implements Function3<List<? extends NotificationEntry>, Preferences, Continuation<? super List<? extends SavedMessage>>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Preferences L$1$5f790d9c;

        C01022(Continuation<? super C01022> continuation) {
            super(3, continuation);
        }

        private Object invoke(List<NotificationEntry> list, Preferences p2, Continuation<? super List<SavedMessage>> continuation) {
            C01022 c01022 = NotificationInbox.this.new C01022(continuation);
            c01022.L$0 = list;
            c01022.L$1$5f790d9c = p2;
            return c01022.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            String name;
            String poster;
            Iterable messages = (List) this.L$0;
            Preferences details = this.L$1$5f790d9c;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            Map catalogPosters = new LinkedHashMap();
            Iterable $this$map$iv = messages;
            NotificationInbox notificationInbox = NotificationInbox.this;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                NotificationEntry entry = (NotificationEntry) item$iv$iv;
                EpisodeNotice episode = NotificationInbox.access$episodeNotice(notificationInbox, entry);
                String str = (String) details.get(NotificationInbox.access$posterKey(notificationInbox, entry.getId(), entry.getOwner_id()));
                if (str == null) {
                    if (episode == null || (name = episode.getAnimeName()) == null) {
                        str = null;
                    } else {
                        if (!catalogPosters.containsKey(name)) {
                            SelectPostersByExactName selectPostersByExactName = (SelectPostersByExactName) CollectionsKt.singleOrNull(notificationInbox.database.getAnimeQueries().selectPostersByExactName(name).executeAsList());
                            catalogPosters.put(name, (selectPostersByExactName == null || (poster = selectPostersByExactName.getPoster()) == null) ? null : !StringsKt.isBlank(poster) ? poster : null);
                        }
                        str = (String) catalogPosters.get(name);
                    }
                }
                String poster2 = str;
                destination$iv$iv.add(new SavedMessage(entry, poster2, episode, (String) details.get(NotificationInbox.access$videoKey(notificationInbox, entry.getId(), entry.getOwner_id()))));
            }
            return (List) destination$iv$iv;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            C01022 c01022 = NotificationInbox.this.new C01022((Continuation) p3);
            c01022.L$0 = (List) p1;
            c01022.L$1$5f790d9c = (Preferences) p2;
            return c01022.invokeSuspend(Unit.INSTANCE);
        }
    }

    private final EpisodeNotice episodeNotice(NotificationEntry entry) {
        if (entry.getOwner_id() > 0 && this.episodeTitle.matches(entry.getTitle())) {
            MatchResult matchResultMatchEntire = this.episodeBody.matchEntire(entry.getBody());
            if (matchResultMatchEntire == null) {
                return null;
            }
            MatchResult.Destructured destructured = matchResultMatchEntire.getDestructured();
            if (destructured != null) {
                String name = (String) destructured.getMatch().getGroupValues().get(1);
                String number = (String) destructured.getMatch().getGroupValues().get(2);
                return new EpisodeNotice(name, number);
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$unreadCount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationInbox.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$unreadCount$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""})
    @DebugMetadata(f = "NotificationInbox.kt", l = {90}, nl = {91}, i = {0}, s = {"L$0"}, n = {"$this$flow"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$unreadCount$1", v = 2)
    static final class C01041 extends SuspendLambda implements Function2<FlowCollector<? super Long>, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ long $ownerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01041(long $ownerId, Continuation<? super C01041> continuation) {
            super(2, continuation);
            this.$ownerId = $ownerId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c01041 = NotificationInbox.this.new C01041(this.$ownerId, continuation);
            c01041.L$0 = value;
            return c01041;
        }

        private Object invoke(FlowCollector<? super Long> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            FlowCollector $this$flow = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$flow);
                    this.label = 1;
                    if (FlowKt.emitAll($this$flow, FlowQuery.mapToOne(FlowQuery.toFlow(NotificationInbox.access$getQueries(NotificationInbox.this).countUnread(this.$ownerId)), Dispatchers.getIO()), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((FlowCollector) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Flow<Long> unreadCount(long ownerId) {
        return FlowKt.flowOn(FlowKt.flow(new C01041(ownerId, null)), Dispatchers.getIO());
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$receive$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationInbox.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$receive$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "NotificationInbox.kt", l = {145, 103}, nl = {146, 110}, i = {0, 1, 1}, s = {"L$0", "L$0", "L$1"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "videoLink"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$receive$2", v = 2)
    @SourceDebugExtension({"SMAP\nNotificationInbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationInbox.kt\ncom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$receive$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n117#2,7:141\n125#2,2:149\n1#3:148\n*S KotlinDebug\n*F\n+ 1 NotificationInbox.kt\ncom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$receive$2\n*L\n98#1:141,7\n98#1:149,2\n*E\n"})
    static final class C01032 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
        private /* synthetic */ String $id;
        private /* synthetic */ long $ownerId;
        private /* synthetic */ String $title;
        private /* synthetic */ String $body;
        private /* synthetic */ long $sentAt;
        private /* synthetic */ long $receivedAt;
        private /* synthetic */ String $videoUrl;
        private /* synthetic */ String $posterPath;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01032(String $id, long $ownerId, String $title, String $body, long $sentAt, long $receivedAt, String $videoUrl, String $posterPath, Continuation<? super C01032> continuation) {
            super(2, continuation);
            this.$id = $id;
            this.$ownerId = $ownerId;
            this.$title = $title;
            this.$body = $body;
            this.$sentAt = $sentAt;
            this.$receivedAt = $receivedAt;
            this.$videoUrl = $videoUrl;
            this.$posterPath = $posterPath;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return NotificationInbox.this.new C01032(this.$id, this.$ownerId, this.$title, this.$body, this.$sentAt, this.$receivedAt, this.$videoUrl, this.$posterPath, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0143 A[Catch: all -> 0x01aa, TRY_LEAVE, TryCatch #0 {all -> 0x01aa, blocks: (B:9:0x010a, B:11:0x0124, B:26:0x019c, B:20:0x0143, B:25:0x0198), top: B:35:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0185  */
        public final Object invokeSuspend(Object $result) {
            Mutex $this$withLock_u24default$iv;
            long j;
            long j2;
            long j3;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            NotificationInbox notificationInbox;
            String str6;
            String videoLink;
            NotificationInbox notificationInbox2;
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        $this$withLock_u24default$iv = NotificationInbox.this.writes;
                        notificationInbox = NotificationInbox.this;
                        str5 = this.$id;
                        j3 = this.$ownerId;
                        str4 = this.$title;
                        str3 = this.$body;
                        j2 = this.$sentAt;
                        j = this.$receivedAt;
                        str2 = this.$videoUrl;
                        str = this.$posterPath;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1 = notificationInbox;
                        this.L$2 = str5;
                        this.L$3 = str4;
                        this.L$4 = str3;
                        this.L$5 = str2;
                        this.L$6 = str;
                        this.J$0 = j3;
                        this.J$1 = j2;
                        this.J$2 = j;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        NotificationInbox.access$getQueries(notificationInbox).insertMessage(str5, j3, str4, str3, j2, j);
                        String str7 = str2;
                        str6 = (str7 == null || !NotificationPolicyKt.isAllowedExternalVideoUrl(str7)) ? null : str7;
                        videoLink = str6;
                        if (str == null || videoLink != null) {
                            notificationInbox2 = notificationInbox;
                            String str8 = str5;
                            long j4 = j3;
                            String str9 = str;
                            function1 = (v5) -> {
                                return invokeSuspend$lambda$0$0(r1, r2, r3, r4, r5, v5);
                            };
                            this.L$0$5f790d9c = $this$withLock_u24default$iv;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(videoLink);
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 2;
                            if (notificationInbox2.editDetails(function1, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    case 1:
                        j = this.J$2;
                        j2 = this.J$1;
                        j3 = this.J$0;
                        str = (String) this.L$6;
                        str2 = (String) this.L$5;
                        str3 = (String) this.L$4;
                        str4 = (String) this.L$3;
                        str5 = (String) this.L$2;
                        notificationInbox = (NotificationInbox) this.L$1;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        NotificationInbox.access$getQueries(notificationInbox).insertMessage(str5, j3, str4, str3, j2, j);
                        String str10 = str2;
                        if (str10 == null) {
                            str6 = null;
                        }
                        videoLink = str6;
                        if (str == null) {
                            notificationInbox2 = notificationInbox;
                            String str11 = str5;
                            long j5 = j3;
                            String str12 = str;
                            function1 = (v5) -> {
                                return invokeSuspend$lambda$0$0(r1, r2, r3, r4, r5, v5);
                            };
                            this.L$0$5f790d9c = $this$withLock_u24default$iv;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(videoLink);
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 2;
                            if (notificationInbox2.editDetails(function1, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            notificationInbox2 = notificationInbox;
                            String str13 = str5;
                            long j6 = j3;
                            String str14 = str;
                            function1 = (v5) -> {
                                return invokeSuspend$lambda$0$0(r1, r2, r3, r4, r5, v5);
                            };
                            this.L$0$5f790d9c = $this$withLock_u24default$iv;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(videoLink);
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 2;
                            if (notificationInbox2.editDetails(function1, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        Unit unit2 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    case 2:
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        Unit unit3 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                $this$withLock_u24default$iv.unlock((Object) null);
                throw th;
            }
        }

        private static final Unit invokeSuspend$lambda$0$0(NotificationInbox this$0, String $id, long $ownerId, String $posterPath, String $videoLink, MutablePreferences details) {
            Preferences.Key poster = NotificationInbox.access$posterKey(this$0, $id, $ownerId);
            Preferences.Key video = NotificationInbox.access$videoKey(this$0, $id, $ownerId);
            if ($posterPath != null && details.get(poster) == null) {
                details.set(poster, $posterPath);
            }
            if ($videoLink != null && details.get(video) == null) {
                details.set(video, $videoLink);
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private Object receive(String id, long ownerId, String title, String body, long sentAt, long receivedAt, String posterPath, String videoUrl, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C01032(id, ownerId, title, body, sentAt, receivedAt, videoUrl, posterPath, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$markRead$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationInbox.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$markRead$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lapp/cash/sqldelight/db/QueryResult;", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "NotificationInbox.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$markRead$2", v = 2)
    static final class C00992 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QueryResult<Long>>, Object> {
        private int label;
        private /* synthetic */ String $id;
        private /* synthetic */ long $ownerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00992(String $id, long $ownerId, Continuation<? super C00992> continuation) {
            super(2, continuation);
            this.$id = $id;
            this.$ownerId = $ownerId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return NotificationInbox.this.new C00992(this.$id, this.$ownerId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super QueryResult<Long>> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            return NotificationInbox.access$getQueries(NotificationInbox.this).markRead(this.$id, this.$ownerId);
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object markRead(String id, long ownerId, Continuation<? super QueryResult<Long>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00992(id, ownerId, null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$delete$2, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationInbox.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$delete$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "NotificationInbox.kt", l = {145, 120}, nl = {146, 126}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$delete$2", v = 2)
    @SourceDebugExtension({"SMAP\nNotificationInbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationInbox.kt\ncom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$delete$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,140:1\n117#2,10:141\n*S KotlinDebug\n*F\n+ 1 NotificationInbox.kt\ncom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$delete$2\n*L\n118#1:141,10\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Mutex L$0$5f790d9c;
        private NotificationInbox L$1$5f790d9c;
        private Object L$2;
        private long J$0;
        private int label;
        private /* synthetic */ String $id;
        private /* synthetic */ long $ownerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String $id, long $ownerId, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$id = $id;
            this.$ownerId = $ownerId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return NotificationInbox.this.new AnonymousClass2(this.$id, this.$ownerId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x00c6  */
        public final Object invokeSuspend(Object $result) {
            Mutex $this$withLock_u24default$iv;
            long j;
            String str;
            NotificationInbox notificationInbox;
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        $this$withLock_u24default$iv = NotificationInbox.this.writes;
                        notificationInbox = NotificationInbox.this;
                        str = this.$id;
                        j = this.$ownerId;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = notificationInbox;
                        this.L$2 = str;
                        this.J$0 = j;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        NotificationInbox.access$getQueries(notificationInbox).deleteMessage(str, j);
                        long j2 = j;
                        NotificationInbox notificationInbox2 = notificationInbox;
                        String str2 = str;
                        function1 = (v3) -> {
                            return invokeSuspend$lambda$0$0(r1, r2, r3, v3);
                        };
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = null;
                        this.L$2 = null;
                        this.label = 2;
                        if (notificationInbox.editDetails(function1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Unit unit = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    case 1:
                        j = this.J$0;
                        str = (String) this.L$2;
                        notificationInbox = this.L$1$5f790d9c;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        NotificationInbox.access$getQueries(notificationInbox).deleteMessage(str, j);
                        long j3 = j;
                        NotificationInbox notificationInbox3 = notificationInbox;
                        String str3 = str;
                        function1 = (v3) -> {
                            return invokeSuspend$lambda$0$0(r1, r2, r3, v3);
                        };
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = null;
                        this.L$2 = null;
                        this.label = 2;
                        if (notificationInbox.editDetails(function1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Unit unit2 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    case 2:
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        Unit unit3 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                $this$withLock_u24default$iv.unlock((Object) null);
                throw th;
            }
        }

        private static final Unit invokeSuspend$lambda$0$0(long $ownerId, NotificationInbox this$0, String $id, MutablePreferences details) {
            Iterator it = SetsKt.setOf(new Long[]{Long.valueOf($ownerId), 0L}).iterator();
            while (it.hasNext()) {
                long owner = ((Number) it.next()).longValue();
                details.remove(NotificationInbox.access$posterKey(this$0, $id, owner));
                details.remove(NotificationInbox.access$videoKey(this$0, $id, owner));
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object delete(String id, long ownerId, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(id, ownerId, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$deleteAll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationInbox.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$deleteAll$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "NotificationInbox.kt", l = {145, 133}, nl = {146, 137}, i = {0, 1, 1}, s = {"L$0", "L$0", "L$1"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "prefixes"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.notifications.NotificationInbox$deleteAll$2", v = 2)
    @SourceDebugExtension({"SMAP\nNotificationInbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationInbox.kt\ncom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$deleteAll$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n117#2,10:141\n777#3:151\n873#3:152\n2091#3,3:153\n874#3:156\n2199#3,2:157\n*S KotlinDebug\n*F\n+ 1 NotificationInbox.kt\ncom/darkdeveloper/kawaiianimes/data/notifications/NotificationInbox$deleteAll$2\n*L\n130#1:141,10\n134#1:151\n134#1:152\n134#1:153,3\n134#1:156\n135#1:157,2\n*E\n"})
    static final class C00972 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Mutex L$0$5f790d9c;
        private Object L$1;
        private long J$0;
        private int label;
        private /* synthetic */ long $ownerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00972(long $ownerId, Continuation<? super C00972> continuation) {
            super(2, continuation);
            this.$ownerId = $ownerId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return NotificationInbox.this.new C00972(this.$ownerId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x00d5  */
        public final Object invokeSuspend(Object $result) {
            Mutex $this$withLock_u24default$iv;
            long j;
            NotificationInbox notificationInbox;
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        $this$withLock_u24default$iv = NotificationInbox.this.writes;
                        notificationInbox = NotificationInbox.this;
                        j = this.$ownerId;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1 = notificationInbox;
                        this.J$0 = j;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock((Object) null, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        NotificationInbox.access$getQueries(notificationInbox).deleteVisible(j);
                        Set prefixes = SetsKt.setOf(new String[]{NotificationInbox.access$posterPrefix(notificationInbox, j), NotificationInbox.access$posterPrefix(notificationInbox, 0L), NotificationInbox.access$videoPrefix(notificationInbox, j), NotificationInbox.access$videoPrefix(notificationInbox, 0L)});
                        function1 = (v1) -> {
                            return invokeSuspend$lambda$0$0(r1, v1);
                        };
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(prefixes);
                        this.label = 2;
                        if (notificationInbox.editDetails(function1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Unit unit = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    case 1:
                        j = this.J$0;
                        notificationInbox = (NotificationInbox) this.L$1;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        NotificationInbox.access$getQueries(notificationInbox).deleteVisible(j);
                        Set prefixes2 = SetsKt.setOf(new String[]{NotificationInbox.access$posterPrefix(notificationInbox, j), NotificationInbox.access$posterPrefix(notificationInbox, 0L), NotificationInbox.access$videoPrefix(notificationInbox, j), NotificationInbox.access$videoPrefix(notificationInbox, 0L)});
                        function1 = (v1) -> {
                            return invokeSuspend$lambda$0$0(r1, v1);
                        };
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(prefixes2);
                        this.label = 2;
                        if (notificationInbox.editDetails(function1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Unit unit2 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    case 2:
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        Unit unit3 = Unit.INSTANCE;
                        $this$withLock_u24default$iv.unlock((Object) null);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                $this$withLock_u24default$iv.unlock((Object) null);
                throw th;
            }
        }

        private static final Unit invokeSuspend$lambda$0$0(Set $prefixes, MutablePreferences details) {
            boolean z;
            Iterable $this$filterTo$iv$iv = details.asMap().keySet();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                Preferences.Key key = (Preferences.Key) element$iv$iv;
                Set $this$any$iv = $prefixes;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String it2 = (String) it.next();
                            if (StringsKt.startsWith$default(key.getName(), it2, false, 2, (Object) null)) {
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
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            for (Preferences.Key it3 : (List) destination$iv$iv) {
                details.remove(it3);
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object deleteAll(long ownerId, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C00972(ownerId, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private final Preferences.Key<String> posterKey(String id, long ownerId) {
        return PreferencesKeys.stringKey(("notification_poster_" + ownerId + "_") + id);
    }

    private final Preferences.Key<String> videoKey(String id, long ownerId) {
        return PreferencesKeys.stringKey(("notification_video_" + ownerId + "_") + id);
    }

    public final Flow<List<SavedMessage>> observeMessages(long ownerId) {
        return FlowKt.flowOn(FlowKt.combine(FlowKt.flowOn(FlowKt.flow(new C01001(ownerId, null)), Dispatchers.getIO()), FlowKt.catch(this.preferences.getData(), new C01011(null)), new C01022(null)), Dispatchers.getIO());
    }

    private static /* synthetic */ Object receive$default$52ebcb4f(NotificationInbox notificationInbox, String str, long j, String str2, String str3, long j2, long j3, String str4, String str5, Continuation continuation, int i) {
        if ((i & 64) != 0) {
            str4 = null;
        }
        if ((i & 128) != 0) {
            str5 = null;
        }
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), notificationInbox.new C01032(str, j, str2, str3, j2, j3, str5, str4, null), continuation);
        return objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED() ? Unit.INSTANCE : objWithContext;
    }

    public static final /* synthetic */ NotificationQueries access$getQueries(NotificationInbox $this) {
        return $this.database.getNotificationQueries();
    }

    public static final /* synthetic */ EpisodeNotice access$episodeNotice(NotificationInbox $this, NotificationEntry entry) {
        if (entry.getOwner_id() > 0 && $this.episodeTitle.matches(entry.getTitle())) {
            MatchResult matchResultMatchEntire = $this.episodeBody.matchEntire(entry.getBody());
            if (matchResultMatchEntire == null) {
                return null;
            }
            MatchResult.Destructured destructured = matchResultMatchEntire.getDestructured();
            if (destructured != null) {
                return new EpisodeNotice((String) destructured.getMatch().getGroupValues().get(1), (String) destructured.getMatch().getGroupValues().get(2));
            }
            return null;
        }
        return null;
    }

    public static final /* synthetic */ Preferences.Key access$posterKey(NotificationInbox $this, String id, long ownerId) {
        return PreferencesKeys.stringKey(("notification_poster_" + ownerId + "_") + id);
    }

    public static final /* synthetic */ Preferences.Key access$videoKey(NotificationInbox $this, String id, long ownerId) {
        return PreferencesKeys.stringKey(("notification_video_" + ownerId + "_") + id);
    }

    public static final /* synthetic */ String access$posterPrefix(NotificationInbox $this, long ownerId) {
        return "notification_poster_" + ownerId + "_";
    }

    public static final /* synthetic */ String access$videoPrefix(NotificationInbox $this, long ownerId) {
        return "notification_video_" + ownerId + "_";
    }
}
