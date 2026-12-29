package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PlayerViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$extractAndPlay$4.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PlayerViewModel.kt", l = {1003, 1029, 1045, 1046, 1062}, nl = {1004, 1032, 1046, 1048, 1064}, i = {1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"}, n = {"settings", "preferredServer", "orderedServers", "successIndex", "server", "index", "settings", "preferredServer", "orderedServers", "successIndex", "server", "result", "resolved", "index", "settings", "preferredServer", "orderedServers", "successIndex", "server", "result", "resolved", "index", "settings", "preferredServer", "orderedServers", "successIndex", "server", "result", "resolved", "index"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$extractAndPlay$4", v = 2)
@SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$extractAndPlay$4\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Logger.kt\nco/touchlab/kermit/Logger\n+ 6 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,2831:1\n230#2,5:2832\n230#2,5:2837\n230#2,5:2861\n230#2,5:2878\n230#2,5:2907\n1#3:2842\n777#4:2843\n873#4,2:2844\n777#4:2846\n873#4,2:2847\n788#4:2924\n800#4:2925\n2208#4,2:2926\n801#4,2:2928\n2210#4:2930\n803#4:2931\n71#5,2:2849\n73#5:2860\n133#5,2:2866\n135#5:2877\n71#5,2:2883\n73#5:2894\n133#5,2:2895\n135#5:2906\n164#5,2:2912\n166#5:2923\n31#6,9:2851\n31#6,9:2868\n31#6,9:2885\n31#6,9:2897\n31#6,9:2914\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$extractAndPlay$4\n*L\n991#1:2832,5\n999#1:2837,5\n1024#1:2861,5\n1048#1:2878,5\n1093#1:2907,5\n1006#1:2843\n1006#1:2844,2\n1009#1:2846\n1009#1:2847,2\n1106#1:2924\n1106#1:2925\n1106#1:2926,2\n1106#1:2928,2\n1106#1:2930\n1106#1:2931\n1013#1:2849,2\n1013#1:2860\n1033#1:2866,2\n1033#1:2877\n1079#1:2883,2\n1079#1:2894\n1087#1:2895,2\n1087#1:2906\n1099#1:2912,2\n1099#1:2923\n1013#1:2851,9\n1033#1:2868,9\n1079#1:2885,9\n1087#1:2897,9\n1099#1:2914,9\n*E\n"})
final class PlayerViewModel$extractAndPlay$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private AppSettings L$0$5f790d9c;
    private Object L$1;
    private Object L$2;
    private Ref.IntRef L$3$5f790d9c;
    private Object L$4;
    private Object L$5;
    private Object L$6;
    private int I$0;
    private int I$1;
    private int label;
    private /* synthetic */ boolean $showLoading;
    private /* synthetic */ PlayerViewModel this$0;
    private /* synthetic */ List<ServerPlayer> $eligibleServers;
    private /* synthetic */ String $language;
    private /* synthetic */ Long $resumePositionMs;
    private /* synthetic */ boolean $bypassPlaybackCache;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlayerViewModel$extractAndPlay$4(boolean $showLoading, PlayerViewModel $receiver, List<ServerPlayer> list, String $language, Long $resumePositionMs, boolean $bypassPlaybackCache, Continuation<? super PlayerViewModel$extractAndPlay$4> continuation) {
        super(2, continuation);
        this.$showLoading = $showLoading;
        this.this$0 = $receiver;
        this.$eligibleServers = list;
        this.$language = $language;
        this.$resumePositionMs = $resumePositionMs;
        this.$bypassPlaybackCache = $bypassPlaybackCache;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PlayerViewModel$extractAndPlay$4(this.$showLoading, this.this$0, this.$eligibleServers, this.$language, this.$resumePositionMs, this.$bypassPlaybackCache, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:103:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:105:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:58:0x027e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0342  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x06b1 -> B:56:0x0274). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x06e0 -> B:56:0x0274). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x06e3 -> B:56:0x0274). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x03bf -> B:56:0x0274). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x03c2 -> B:56:0x0274). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) {
        /*
            Method dump skipped, instruction units count: 2185
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$extractAndPlay$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
