package com.darkdeveloper.kawaiianimes.data.repository;

import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementRequiredException;
import com.darkdeveloper.kawaiianimes.data.util.TimeProviderKt;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.uuid.Uuid;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopDownloadRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$queueDownload$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopDownloadRepository.kt", l = {299}, nl = {300}, i = {0}, s = {"I$0"}, n = {"ownerUserId"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$queueDownload$2", v = 2)
@SourceDebugExtension({"SMAP\nDesktopDownloadRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$queueDownload$2\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,732:1\n102#2,2:733\n104#2:744\n164#2,2:745\n166#2:756\n31#3,9:735\n31#3,9:747\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$queueDownload$2\n*L\n330#1:733,2\n330#1:744\n337#1:745,2\n337#1:756\n330#1:735,9\n337#1:747,9\n*E\n"})
final class DesktopDownloadRepository$queueDownload$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object> {
    private int I$0;
    private int label;
    private /* synthetic */ DesktopDownloadRepository this$0;
    private /* synthetic */ int $animeId;
    private /* synthetic */ int $episodeNumber;
    private /* synthetic */ int $language;
    private /* synthetic */ String $animeName;
    private /* synthetic */ String $animePoster;
    private /* synthetic */ int $episodeId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopDownloadRepository$queueDownload$2(DesktopDownloadRepository $receiver, int $animeId, int $episodeNumber, int $language, String $animeName, String $animePoster, int $episodeId, Continuation<? super DesktopDownloadRepository$queueDownload$2> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$animeId = $animeId;
        this.$episodeNumber = $episodeNumber;
        this.$language = $language;
        this.$animeName = $animeName;
        this.$animePoster = $animePoster;
        this.$episodeId = $episodeId;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopDownloadRepository$queueDownload$2(this.this$0, this.$animeId, this.$episodeNumber, this.$language, this.$animeName, this.$animePoster, this.$episodeId, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Result<String>> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object obj;
        int ownerUserId;
        Object objCanDownloadMore;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!this.this$0.premiumEntitlement.hasValidEntitlement()) {
                        Result.Companion companion = Result.Companion;
                        return Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new PremiumEntitlementRequiredException())));
                    }
                    ownerUserId = DesktopDownloadRepository.access$requireCurrentOwnerUserId(this.this$0);
                    this.I$0 = ownerUserId;
                    this.label = 1;
                    objCanDownloadMore = this.this$0.canDownloadMore((Continuation) this);
                    if (objCanDownloadMore == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ownerUserId = this.I$0;
                    ResultKt.throwOnFailure($result);
                    objCanDownloadMore = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (!((Boolean) objCanDownloadMore).booleanValue()) {
                Result.Companion companion2 = Result.Companion;
                return Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new IllegalStateException("Límite de descargas alcanzado"))));
            }
            String downloadId = "dl_" + this.$animeId + "_" + this.$episodeNumber + "_" + this.$language + "_" + Uuid.Companion.random();
            String now = TimeProviderKt.getUtcNow();
            this.this$0.queries.insert(downloadId, ownerUserId, this.$animeId, this.$animeName, this.$animePoster, this.$episodeNumber, this.$episodeId, this.$language, "", 0, DownloadStatus.QUEUED.getValue(), 0.0d, 0L, 0L, null, null, now, null, null);
            BaseLogger baseLogger = this.this$0.log;
            int i = this.$animeId;
            int i2 = this.$episodeNumber;
            int i3 = this.$language;
            DesktopDownloadRepository desktopDownloadRepository = this.this$0;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                String str = "📥 queueDownload: " + downloadId + " queued (anime=" + i + " ep=" + i2 + " lang=" + i3 + ") waiting for semaphore (available=" + desktopDownloadRepository.downloadSemaphore.getAvailablePermits() + ")";
            }
            DesktopDownloadRepository.access$triggerQueueProcessing(this.this$0);
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(downloadId);
            return Result.box-impl(obj);
        } catch (Exception e) {
            BaseLogger baseLogger2 = this.this$0.log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error);
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(e));
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
