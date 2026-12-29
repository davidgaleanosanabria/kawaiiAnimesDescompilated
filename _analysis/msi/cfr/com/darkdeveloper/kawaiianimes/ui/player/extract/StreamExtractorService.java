/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  io.ktor.client.HttpClient
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 */
package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.model.ServerAccessPolicy;
import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionErrorType;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionResult;
import com.darkdeveloper.kawaiianimes.ui.player.extract.FilemoonExtractor;
import com.darkdeveloper.kawaiianimes.ui.player.extract.LinkDecoder;
import com.darkdeveloper.kawaiianimes.ui.player.extract.LuluStreamExtractor;
import com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractor;
import com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractorService;
import com.darkdeveloper.kawaiianimes.ui.player.extract.StreamWishExtractor;
import com.darkdeveloper.kawaiianimes.ui.player.extract.VoeSXExtractor;
import io.ktor.client.HttpClient;
import java.lang.runtime.SwitchBootstraps;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u001e\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0002\u0010\u0013J>\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00172\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001a0\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001c"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractorService;", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor;", "httpClient", "Lio/ktor/client/HttpClient;", "canUsePremiumServer", "Lkotlin/Function0;", "", "<init>", "(Lio/ktor/client/HttpClient;Lkotlin/jvm/functions/Function0;)V", "log", "Lco/touchlab/kermit/Logger;", "extractStream", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "server", "Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractPlaybackFallback", "extractInternal", "allowPlaybackFallback", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractFirst", "Lkotlin/Pair;", "servers", "", "onServerAttempt", "Lkotlin/Function1;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nStreamExtractorService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamExtractorService.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractorService\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,154:1\n133#2,2:155\n135#2:166\n71#2,2:167\n73#2:178\n71#2,2:179\n73#2:190\n71#2,2:191\n73#2:202\n133#2,2:203\n135#2:214\n164#2,2:215\n166#2:226\n31#3,9:157\n31#3,9:169\n31#3,9:181\n31#3,9:193\n31#3,9:205\n31#3,9:217\n*S KotlinDebug\n*F\n+ 1 StreamExtractorService.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractorService\n*L\n57#1:155,2\n57#1:166\n75#1:167,2\n75#1:178\n133#1:179,2\n133#1:190\n140#1:191,2\n140#1:202\n144#1:203,2\n144#1:214\n150#1:215,2\n150#1:226\n57#1:157,9\n75#1:169,9\n133#1:181,9\n140#1:193,9\n144#1:205,9\n150#1:217,9\n*E\n"})
public final class StreamExtractorService
implements StreamExtractor {
    private final HttpClient httpClient;
    private final Function0<Boolean> canUsePremiumServer;
    private final Logger log;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public StreamExtractorService(HttpClient httpClient, Function0<Boolean> canUsePremiumServer) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)httpClient, (String)"httpClient");
        Intrinsics.checkNotNullParameter(canUsePremiumServer, (String)"canUsePremiumServer");
        this.httpClient = var1_1;
        this.canUsePremiumServer = var2_2;
        this.log = Logger.Companion.withTag("StreamExtractorService");
    }

    private /* synthetic */ StreamExtractorService(HttpClient httpClient, Function0 function0, int n) {
        if ((n & 2) != 0) {
            function0 = StreamExtractorService::_init_$lambda$0;
        }
        this(httpClient, (Function0<Boolean>)function0);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object extractStream(ServerPlayer server, Continuation<? super ExtractionResult> $completion) {
        void var2_2;
        void var1_1;
        return this.extractInternal((ServerPlayer)var1_1, false, (Continuation<? super ExtractionResult>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final Object extractPlaybackFallback(ServerPlayer server, Continuation<? super ExtractionResult> $completion) {
        void var2_2;
        void var1_1;
        return this.extractInternal((ServerPlayer)var1_1, true, (Continuation<? super ExtractionResult>)var2_2);
    }

    /*
     * Unable to fully structure code
     */
    private final Object extractInternal(ServerPlayer server, boolean allowPlaybackFallback, Continuation<? super ExtractionResult> $completion) {
        if (!($completion instanceof extractInternal.1)) ** GOTO lbl-1000
        var7_5 = $completion;
        if ((var7_5.label & -2147483648) != 0) {
            var7_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                boolean Z$0;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ StreamExtractorService this$0;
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
                    return StreamExtractorService.access$extractInternal(this.this$0, null, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!allowPlaybackFallback) ** GOTO lbl-1000
                if (ServerAccessPolicy.isFallbackOnly(server.getServerName())) {
                    v0 = 1;
                } else lbl-1000:
                // 2 sources

                {
                    v0 = playbackFallback = 0;
                }
                if (v0 != 0) ** GOTO lbl30
                if (!ServerAccessPolicy.INSTANCE.isServerEnabled(server.getServerName())) ** GOTO lbl22
                if (!ServerAccessPolicy.isPremiumServer(server.getServerName()) || ((Boolean)this.canUsePremiumServer.invoke()).booleanValue()) ** GOTO lbl30
lbl22:
                // 2 sources

                $this$iv = this.log;
                $this$iv.getTag();
                server = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Warn;
                var1_1.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                return new ExtractionResult.Error(ExtractionErrorType.SERVER_ERROR, "Servidor no disponible para esta cuenta");
lbl30:
                // 2 sources

                $continuation.L$0 = var1_1;
                $continuation.Z$0 = allowPlaybackFallback;
                $continuation.I$0 = playbackFallback;
                $continuation.label = 1;
                v1 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super String>, Object>(var1_1, null){
                    private int label;
                    private /* synthetic */ ServerPlayer $server;
                    {
                        void var2_2;
                        void var1_1;
                        this.$server = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var1_1;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        ResultKt.throwOnFailure((Object)var1_1);
                        return LinkDecoder.buildEmbedUrl(this.$server.getServerEmbed(), this.$server.getLink());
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
                    private Object invoke(CoroutineScope p1, Continuation<? super String> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v1 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl44
            }
            case 1: {
                playbackFallback = $continuation.I$0;
                allowPlaybackFallback = $continuation.Z$0;
                var1_1 = (ServerPlayer)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$this$iv);
                v1 = $this$iv;
lbl44:
                // 2 sources

                if (StringsKt.isBlank((CharSequence)(embedUrl = (String)v1))) {
                    return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Invalid embed URL");
                }
                $this$iv = this.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    "Extracting " + var1_1.getServerName();
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)embedUrl);
                $continuation.Z$0 = var2_2;
                $continuation.I$0 = var3_4;
                $continuation.label = 2;
                v2 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getDefault()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super ExtractionResult>, Object>(var1_1, embedUrl, this, null){
                    private int label;
                    private /* synthetic */ ServerPlayer $server;
                    private /* synthetic */ String $embedUrl;
                    private /* synthetic */ StreamExtractorService this$0;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$server = var1_1;
                        this.$embedUrl = var2_2;
                        this.this$0 = var3_3;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object $result) {
                        void var3_3;
                        void var1_1;
                        BaseLogger $this$iv;
                        Object object;
                        block12: {
                            Object object2;
                            block11: {
                                Object object3;
                                block10: {
                                    Object object4;
                                    object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            String string2 = ((Object)StringsKt.trim((CharSequence)this.$server.getServerName())).toString().toLowerCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
                                            $result = string2;
                                            String string3 = "Alpha".toLowerCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
                                            if (!Intrinsics.areEqual((Object)string2, (Object)string3)) break;
                                            this.label = 1;
                                            Object object5 = StreamWishExtractor.INSTANCE.extract(this.$embedUrl, StreamExtractorService.access$getHttpClient$p(this.this$0), (Continuation<? super ExtractionResult>)((Continuation)this));
                                            if (object5 != object) return (ExtractionResult)object5;
                                            return object;
                                        }
                                        case 1: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            Object object5 = $result;
                                            return (ExtractionResult)object5;
                                        }
                                    }
                                    String string4 = "Gamma".toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toLowerCase(...)");
                                    if (Intrinsics.areEqual((Object)$result, (Object)string4)) {
                                        this.label = 2;
                                        object4 = VoeSXExtractor.INSTANCE.extract(this.$embedUrl, StreamExtractorService.access$getHttpClient$p(this.this$0), (Continuation<? super ExtractionResult>)((Continuation)this));
                                        if (object4 != object) return (ExtractionResult)object4;
                                        return object;
                                    }
                                    break block10;
                                    {
                                        case 2: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            object4 = $result;
                                            return (ExtractionResult)object4;
                                        }
                                    }
                                }
                                String string5 = "Delta".toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"toLowerCase(...)");
                                if (Intrinsics.areEqual((Object)$result, (Object)string5)) {
                                    this.$server.getServerEmbed();
                                    this.label = 3;
                                    object3 = FilemoonExtractor.INSTANCE.extract$3b97e5(this.$embedUrl, StreamExtractorService.access$getHttpClient$p(this.this$0), (Continuation<? super ExtractionResult>)((Continuation)this));
                                    if (object3 != object) return (ExtractionResult)object3;
                                    return object;
                                }
                                break block11;
                                {
                                    case 3: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        object3 = $result;
                                        return (ExtractionResult)object3;
                                    }
                                }
                            }
                            String string6 = "Epsilon".toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"toLowerCase(...)");
                            if (Intrinsics.areEqual((Object)$result, (Object)string6)) {
                                this.label = 4;
                                object2 = LuluStreamExtractor.INSTANCE.extract(this.$embedUrl, StreamExtractorService.access$getHttpClient$p(this.this$0), (Continuation<? super ExtractionResult>)((Continuation)this));
                                if (object2 != object) return (ExtractionResult)object2;
                                return object;
                            }
                            break block12;
                            {
                                case 4: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    object2 = $result;
                                    return (ExtractionResult)object2;
                                }
                            }
                        }
                        $result = StreamExtractorService.access$getLog$p(this.this$0);
                        object = this.$server;
                        $this$iv.getTag();
                        $this$iv = $this$iv;
                        Severity severity$iv$iv = Severity.Warn;
                        if (var1_1.getConfig().getMinSeverity().compareTo((Enum)var3_3) > 0) return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Extractor no disponible para servidor: " + this.$server.getServerName());
                        String cfr_ignored_0 = "Unknown server: " + ((ServerPlayer)object).getServerName();
                        return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Extractor no disponible para servidor: " + this.$server.getServerName());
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
                    private Object invoke(CoroutineScope p1, Continuation<? super ExtractionResult> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v2 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl74
            }
            case 2: {
                $continuation.I$0;
                $continuation.Z$0;
                (String)$continuation.L$1;
                (ServerPlayer)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var4_6);
                v2 = var4_6;
lbl74:
                // 2 sources

                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object extractFirst(List<ServerPlayer> servers, Function1<? super ServerPlayer, Unit> onServerAttempt, Continuation<? super Pair<ServerPlayer, ? extends ExtractionResult>> $completion) {
        if (!($completion instanceof extractFirst.1)) ** GOTO lbl-1000
        var10_4 = $completion;
        if ((var10_4.label & -2147483648) != 0) {
            var10_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Function1 L$1$5f790d9c;
                Object L$2;
                ServerPlayer L$3$5f790d9c;
                Object L$4;
                ServerPlayer L$5$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ StreamExtractorService this$0;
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
                    return this.this$0.extractFirst(null, null, (Continuation<? super Pair<ServerPlayer, ? extends ExtractionResult>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (servers.isEmpty()) {
                    $result = new ServerPlayer(-1, "None", 0, null, "", "", 0, 0);
                    return TuplesKt.to((Object)$result, (Object)new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No servers available"));
                }
                lastResult = new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No servers attempted");
                lastServer = (ServerPlayer)CollectionsKt.first(servers);
                var5_7 = servers.iterator();
lbl18:
                // 3 sources

                while (var5_7.hasNext()) {
                    server = var5_7.next();
                    onServerAttempt.invoke((Object)server);
                    lastServer = server;
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv /* !! */  = Severity.Debug;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv /* !! */ ) <= 0) {
                        "Trying server: " + server.getServerName() + " (position=" + server.getServerPosition() + ")";
                    }
                    $continuation.L$0 = servers;
                    $continuation.L$1$5f790d9c = onServerAttempt;
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)lastResult);
                    $continuation.L$3$5f790d9c = lastServer;
                    $continuation.L$4 = var5_7;
                    $continuation.L$5$5f790d9c = server;
                    $continuation.label = 1;
                    lastResult = this;
                    this_$iv$iv = server;
                    severity$iv$iv /* !! */  = $continuation;
                    v0 = lastResult.extractInternal(this_$iv$iv, false, (Continuation<? super ExtractionResult>)severity$iv$iv /* !! */ );
                    if (v0 == var11_5) {
                        return var11_5;
                    }
                    ** GOTO lbl56
                }
                break;
            }
            case 1: {
                server = $continuation.L$5$5f790d9c;
                var5_7 = (Iterator<ServerPlayer>)$continuation.L$4;
                lastServer = $continuation.L$3$5f790d9c;
                (ExtractionResult)$continuation.L$2;
                onServerAttempt = $continuation.L$1$5f790d9c;
                servers = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)lastResult);
                v0 = lastResult;
lbl56:
                // 2 sources

                result = v0;
                lastResult = v0;
                switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{ExtractionResult.Success.class, ExtractionResult.Error.class}, (Object)result, 0)) {
                    case 0: {
                        $this$iv = this.log;
                        $this$iv.getTag();
                        $this$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Debug;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "Success with " + server.getServerName();
                        }
                        return TuplesKt.to((Object)server, (Object)result);
                    }
                    case 1: {
                        $this$iv = this.log;
                        $this$iv.getTag();
                        $this$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Warn;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) > 0) ** GOTO lbl18
                        "Failed " + server.getServerName() + ": " + ((ExtractionResult.Error)result).getType() + " - " + ((ExtractionResult.Error)result).getMessage();
                        ** GOTO lbl18
                    }
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        $this$iv = this.log;
        $this$iv.getTag();
        onServerAttempt = (BaseLogger)$this$iv;
        severity$iv$iv /* !! */  = Severity.Error;
        if (var2_2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv /* !! */ ) <= 0) {
            "All " + var1_1.size() + " servers failed";
        }
        return TuplesKt.to((Object)lastServer, (Object)var3_3);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static /* synthetic */ Object extractFirst$default$45f57d0f(StreamExtractorService streamExtractorService, List list, Function1 function1, Continuation continuation, int n) {
        if ((n & 2) != 0) {
            function1 = StreamExtractorService::extractFirst$lambda$0;
        }
        return streamExtractorService.extractFirst(list, (Function1<? super ServerPlayer, Unit>)function1, (Continuation<? super Pair<ServerPlayer, ? extends ExtractionResult>>)continuation);
    }

    private static final boolean _init_$lambda$0() {
        return false;
    }

    private static final Unit extractFirst$lambda$0(ServerPlayer it) {
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$extractInternal(StreamExtractorService $this, ServerPlayer server, boolean allowPlaybackFallback, Continuation $completion) {
        void var3_3;
        return $this.extractInternal(null, false, (Continuation<? super ExtractionResult>)var3_3);
    }

    public static final /* synthetic */ HttpClient access$getHttpClient$p(StreamExtractorService $this) {
        return $this.httpClient;
    }

    public static final /* synthetic */ Logger access$getLog$p(StreamExtractorService $this) {
        return $this.log;
    }
}

