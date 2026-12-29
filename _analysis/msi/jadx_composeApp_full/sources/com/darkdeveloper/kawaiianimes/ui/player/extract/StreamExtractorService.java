package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import io.ktor.client.HttpClient;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StreamExtractorService.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractorService.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010\u0013J>\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00172\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001a0\u0019H\u0086@¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001c"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractorService;", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor;", "httpClient", "Lio/ktor/client/HttpClient;", "canUsePremiumServer", "Lkotlin/Function0;", "", "<init>", "(Lio/ktor/client/HttpClient;Lkotlin/jvm/functions/Function0;)V", "log", "Lco/touchlab/kermit/Logger;", "extractStream", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "server", "Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractPlaybackFallback", "extractInternal", "allowPlaybackFallback", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractFirst", "Lkotlin/Pair;", "servers", "", "onServerAttempt", "Lkotlin/Function1;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nStreamExtractorService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamExtractorService.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractorService\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,154:1\n133#2,2:155\n135#2:166\n71#2,2:167\n73#2:178\n71#2,2:179\n73#2:190\n71#2,2:191\n73#2:202\n133#2,2:203\n135#2:214\n164#2,2:215\n166#2:226\n31#3,9:157\n31#3,9:169\n31#3,9:181\n31#3,9:193\n31#3,9:205\n31#3,9:217\n*S KotlinDebug\n*F\n+ 1 StreamExtractorService.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractorService\n*L\n57#1:155,2\n57#1:166\n75#1:167,2\n75#1:178\n133#1:179,2\n133#1:190\n140#1:191,2\n140#1:202\n144#1:203,2\n144#1:214\n150#1:215,2\n150#1:226\n57#1:157,9\n75#1:169,9\n133#1:181,9\n140#1:193,9\n144#1:205,9\n150#1:217,9\n*E\n"})
public final class StreamExtractorService implements StreamExtractor {
    private final HttpClient httpClient;
    private final Function0<Boolean> canUsePremiumServer;
    private final Logger log;

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractorService$extractFirst$1, reason: invalid class name */
    /* JADX INFO: compiled from: StreamExtractorService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractorService$extractFirst$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "StreamExtractorService.kt", l = {135}, nl = {136}, i = {0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$5"}, n = {"servers", "onServerAttempt", "lastResult", "lastServer", "server"}, m = "extractFirst", c = "com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractorService", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Function1 L$1$5f790d9c;
        Object L$2;
        ServerPlayer L$3$5f790d9c;
        Object L$4;
        ServerPlayer L$5$5f790d9c;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return StreamExtractorService.this.extractFirst(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractorService$extractInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StreamExtractorService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractorService$extractInternal$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "StreamExtractorService.kt", l = {64, 77}, nl = {68, -1}, i = {0, 0, 0, 1, 1, 1, 1}, s = {"L$0", "Z$0", "I$0", "L$0", "L$1", "Z$0", "I$0"}, n = {"server", "allowPlaybackFallback", "playbackFallback", "server", "embedUrl", "allowPlaybackFallback", "playbackFallback"}, m = "extractInternal", c = "com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractorService", v = 2)
    static final class C03981 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int I$0;
        /* synthetic */ Object result;
        int label;

        C03981(Continuation<? super C03981> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return StreamExtractorService.access$extractInternal(StreamExtractorService.this, null, false, (Continuation) this);
        }
    }

    public StreamExtractorService(HttpClient httpClient, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(function0, "canUsePremiumServer");
        this.httpClient = httpClient;
        this.canUsePremiumServer = function0;
        this.log = Logger.Companion.withTag("StreamExtractorService");
    }

    private /* synthetic */ StreamExtractorService(HttpClient httpClient, Function0 function0, int i) {
        this(httpClient, (i & 2) != 0 ? StreamExtractorService::_init_$lambda$0 : function0);
    }

    public static final /* synthetic */ Object access$extractInternal(StreamExtractorService $this, ServerPlayer server, boolean allowPlaybackFallback, Continuation $completion) {
        return $this.extractInternal(null, false, $completion);
    }

    private static final boolean _init_$lambda$0() {
        return false;
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractor
    public final Object extractStream(ServerPlayer server, Continuation<? super ExtractionResult> continuation) {
        return extractInternal(server, false, continuation);
    }

    @Override // com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractor
    public final Object extractPlaybackFallback(ServerPlayer server, Continuation<? super ExtractionResult> continuation) {
        return extractInternal(server, true, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a7, code lost:
    
        if (((java.lang.Boolean) r8.canUsePremiumServer.invoke()).booleanValue() == false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object extractInternal(com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer r9, boolean r10, kotlin.coroutines.Continuation<? super com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionResult> r11) {
        /*
            Method dump skipped, instruction units count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractorService.extractInternal(com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractorService$extractInternal$4, reason: invalid class name */
    /* JADX INFO: compiled from: StreamExtractorService.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractorService$extractInternal$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "StreamExtractorService.kt", l = {79, 80, 81, 82}, nl = {80, 81, 82, 84}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractorService$extractInternal$4", v = 2)
    @SourceDebugExtension({"SMAP\nStreamExtractorService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamExtractorService.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractorService$extractInternal$4\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,154:1\n133#2,2:155\n135#2:166\n31#3,9:157\n*S KotlinDebug\n*F\n+ 1 StreamExtractorService.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractorService$extractInternal$4\n*L\n84#1:155,2\n84#1:166\n84#1:157,9\n*E\n"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExtractionResult>, Object> {
        private int label;
        private /* synthetic */ ServerPlayer $server;
        private /* synthetic */ String $embedUrl;
        private /* synthetic */ StreamExtractorService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(ServerPlayer $server, String $embedUrl, StreamExtractorService $receiver, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$server = $server;
            this.$embedUrl = $embedUrl;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass4(this.$server, this.$embedUrl, this.this$0, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super ExtractionResult> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objExtract;
            Object objExtract$3b97e5;
            Object objExtract2;
            Object objExtract3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Object $result2 = StringsKt.trim(this.$server.getServerName()).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue($result2, "toLowerCase(...)");
                    String lowerCase = "Alpha".toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (Intrinsics.areEqual($result2, lowerCase)) {
                        this.label = 1;
                        objExtract3 = StreamWishExtractor.INSTANCE.extract(this.$embedUrl, this.this$0.httpClient, (Continuation) this);
                        if (objExtract3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return (ExtractionResult) objExtract3;
                    }
                    String lowerCase2 = "Gamma".toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (Intrinsics.areEqual($result2, lowerCase2)) {
                        this.label = 2;
                        objExtract2 = VoeSXExtractor.INSTANCE.extract(this.$embedUrl, this.this$0.httpClient, (Continuation) this);
                        if (objExtract2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return (ExtractionResult) objExtract2;
                    }
                    String lowerCase3 = "Delta".toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (Intrinsics.areEqual($result2, lowerCase3)) {
                        FilemoonExtractor filemoonExtractor = FilemoonExtractor.INSTANCE;
                        String str = this.$embedUrl;
                        this.$server.getServerEmbed();
                        this.label = 3;
                        objExtract$3b97e5 = filemoonExtractor.extract$3b97e5(str, this.this$0.httpClient, (Continuation) this);
                        if (objExtract$3b97e5 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return (ExtractionResult) objExtract$3b97e5;
                    }
                    String lowerCase4 = "Epsilon".toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    if (Intrinsics.areEqual($result2, lowerCase4)) {
                        this.label = 4;
                        objExtract = LuluStreamExtractor.INSTANCE.extract(this.$embedUrl, this.this$0.httpClient, (Continuation) this);
                        if (objExtract == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return (ExtractionResult) objExtract;
                    }
                    BaseLogger baseLogger = this.this$0.log;
                    ServerPlayer serverPlayer = this.$server;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                        String str2 = "Unknown server: " + serverPlayer.getServerName();
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Extractor no disponible para servidor: " + this.$server.getServerName());
                case 1:
                    ResultKt.throwOnFailure($result);
                    objExtract3 = $result;
                    return (ExtractionResult) objExtract3;
                case 2:
                    ResultKt.throwOnFailure($result);
                    objExtract2 = $result;
                    return (ExtractionResult) objExtract2;
                case 3:
                    ResultKt.throwOnFailure($result);
                    objExtract$3b97e5 = $result;
                    return (ExtractionResult) objExtract$3b97e5;
                case 4:
                    ResultKt.throwOnFailure($result);
                    objExtract = $result;
                    return (ExtractionResult) objExtract;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Object extractFirst$default$45f57d0f(StreamExtractorService streamExtractorService, List list, Function1 function1, Continuation continuation, int i) {
        if ((i & 2) != 0) {
            function1 = StreamExtractorService::extractFirst$lambda$0;
        }
        return streamExtractorService.extractFirst(list, function1, continuation);
    }

    private static final Unit extractFirst$lambda$0(ServerPlayer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:19:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:22:0x0151  */
    /* JADX WARN: Code duplicated, block: B:27:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:29:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:32:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:34:0x0223  */
    /* JADX WARN: Code duplicated, block: B:36:0x0241  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0220 -> B:15:0x00aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0223 -> B:15:0x00aa). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:17:0x00b4
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object extractFirst(java.util.List<com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer> r12, kotlin.jvm.functions.Function1<? super com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer, kotlin.Unit> r13, kotlin.coroutines.Continuation<? super kotlin.Pair<com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer, ? extends com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionResult>> r14) {
        /*
            Method dump skipped, instruction units count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractorService.extractFirst(java.util.List, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
