package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PlayerViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$refreshCacheSilently$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "PlayerViewModel.kt", l = {1527, 1558, 1560, 1562}, nl = {1530, 1559, 1562, 1566}, i = {0, 0, 0, 0, 1, 1, 2, 2, 2, 3, 3}, s = {"L$0", "L$2", "I$0", "I$2", "L$0", "I$0", "L$0", "L$2", "I$0", "L$0", "I$0"}, n = {"resolvedServersList", "server", "successIndex", "index", "resolvedServersList", "successIndex", "resolvedServersList", "resolved", "successIndex", "resolvedServersList", "successIndex"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$refreshCacheSilently$2", v = 2)
@SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$refreshCacheSilently$2\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,2831:1\n71#2,2:2832\n73#2:2843\n71#2,2:2844\n73#2:2855\n133#2,2:2856\n135#2:2867\n31#3,9:2834\n31#3,9:2846\n31#3,9:2858\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$refreshCacheSilently$2\n*L\n1555#1:2832,2\n1555#1:2843\n1569#1:2844,2\n1569#1:2855\n1573#1:2856,2\n1573#1:2867\n1555#1:2834,9\n1569#1:2846,9\n1573#1:2858,9\n*E\n"})
final class PlayerViewModel$refreshCacheSilently$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int I$0;
    private int I$1;
    private int I$2;
    private Object L$0;
    private Object L$1;
    private Object L$2;
    private int label;
    private /* synthetic */ List<ServerPlayer> $servers;
    private /* synthetic */ long $generation;
    private /* synthetic */ PlayerViewModel this$0;
    private /* synthetic */ PlayerUiState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PlayerViewModel$refreshCacheSilently$2(List<ServerPlayer> list, long $generation, PlayerViewModel $receiver, PlayerUiState $state, Continuation<? super PlayerViewModel$refreshCacheSilently$2> continuation) {
        super(2, continuation);
        this.$servers = list;
        this.$generation = $generation;
        this.this$0 = $receiver;
        this.$state = $state;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new PlayerViewModel$refreshCacheSilently$2(this.$servers, this.$generation, this.this$0, this.$state, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0089  */
    /* JADX WARN: Code duplicated, block: B:12:0x008d  */
    /* JADX WARN: Code duplicated, block: B:17:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:29:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0229  */
    /* JADX WARN: Code duplicated, block: B:62:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0058  */
    /* JADX WARN: Code duplicated, block: B:80:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x026f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:? A[LOOP:1: B:52:0x021f->B:89:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x007d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v156, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v171 */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v66, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v75, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0158 -> B:5:0x004e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0181 -> B:5:0x004e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0184 -> B:5:0x004e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:22:0x0114
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 871
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$refreshCacheSilently$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
