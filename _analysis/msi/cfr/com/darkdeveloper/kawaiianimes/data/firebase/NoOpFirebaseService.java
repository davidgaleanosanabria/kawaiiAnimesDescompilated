/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.data.firebase;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.service.FirebaseService;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096@\u00a2\u0006\u0002\u0010\rJ \u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096@\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0016J$\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u0018\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/firebase/NoOpFirebaseService;", "Lcom/darkdeveloper/kawaiianimes/domain/service/FirebaseService;", "<init>", "()V", "initialize", "", "log", "Lco/touchlab/kermit/Logger;", "subscribeToTopic", "topic", "", "userId", "", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unsubscribeFromTopic", "isTopicSyncNeeded", "", "markTopicsSynced", "isTopicOwnedByUser", "logEvent", "name", "params", "", "", "setUserProperty", "key", "value", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nNoOpFirebaseService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoOpFirebaseService.kt\ncom/darkdeveloper/kawaiianimes/data/firebase/NoOpFirebaseService\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,29:1\n71#2,2:30\n73#2:41\n71#2,2:42\n73#2:53\n31#3,9:32\n31#3,9:44\n*S KotlinDebug\n*F\n+ 1 NoOpFirebaseService.kt\ncom/darkdeveloper/kawaiianimes/data/firebase/NoOpFirebaseService\n*L\n14#1:30,2\n14#1:41\n18#1:42,2\n18#1:53\n14#1:32,9\n18#1:44,9\n*E\n"})
public final class NoOpFirebaseService
implements FirebaseService {
    private final Logger log = Logger.Companion.withTag("Firebase:NoOp");
    @JvmField
    private static int $stable;

    @Override
    public final void initialize() {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object subscribeToTopic$7089f908$6ba04fe9(String topic) {
        void var3_3;
        void var2_2;
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3) <= 0) {
            void var1_1;
            String cfr_ignored_0 = "subscribeToTopic(" + (String)var1_1 + ") \u2014 no-op";
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object unsubscribeFromTopic$7089f908$6ba04fe9(String topic) {
        void var3_3;
        void var2_2;
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3) <= 0) {
            void var1_1;
            String cfr_ignored_0 = "unsubscribeFromTopic(" + (String)var1_1 + ") \u2014 no-op";
        }
        return Unit.INSTANCE;
    }

    @Override
    public final boolean isTopicSyncNeeded$134632() {
        return false;
    }

    @Override
    public final void markTopicsSynced$13462e() {
    }

    @Override
    public final boolean isTopicOwnedByUser$4f70807c(String topic) {
        Intrinsics.checkNotNullParameter((Object)topic, (String)"topic");
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void logEvent(String name, Map<String, ? extends Object> params) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"params");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void setUserProperty(String key, String value) {
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"value");
    }
}

