package com.darkdeveloper.kawaiianimes.data.repository;

import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.download.HlsDownloader;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementRequiredException;
import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeEntity;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: DesktopDownloadRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$resumeDownload$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopDownloadRepository.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$resumeDownload$2", v = 2)
@SourceDebugExtension({"SMAP\nDesktopDownloadRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$resumeDownload$2\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,732:1\n71#2,2:733\n73#2:744\n164#2,2:745\n166#2:756\n31#3,9:735\n31#3,9:747\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$resumeDownload$2\n*L\n381#1:733,2\n381#1:744\n387#1:745,2\n387#1:756\n381#1:735,9\n387#1:747,9\n*E\n"})
final class DesktopDownloadRepository$resumeDownload$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object> {
    private int label;
    private /* synthetic */ DesktopDownloadRepository this$0;
    private /* synthetic */ String $downloadId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopDownloadRepository$resumeDownload$2(DesktopDownloadRepository $receiver, String $downloadId, Continuation<? super DesktopDownloadRepository$resumeDownload$2> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$downloadId = $downloadId;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopDownloadRepository$resumeDownload$2(this.this$0, this.$downloadId, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Result<String>> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00e2  */
    public final Object invokeSuspend(Object $result) {
        Object obj;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        if (!this.this$0.premiumEntitlement.hasValidEntitlement()) {
            Result.Companion companion = Result.Companion;
            return Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new PremiumEntitlementRequiredException())));
        }
        try {
            int ownerUserId = DesktopDownloadRepository.access$requireCurrentOwnerUserId(this.this$0);
            DownloadedEpisodeEntity entity = (DownloadedEpisodeEntity) this.this$0.queries.selectById(this.$downloadId, ownerUserId).executeAsOneOrNull();
            if (entity != null) {
                Job job = (Job) this.this$0.activeJobs.remove(this.$downloadId);
                if (job != null) {
                    Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                Map mapEmptyMap = (Map) this.this$0.downloadHeaders.get(this.$downloadId);
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                Map cachedHeaders = mapEmptyMap;
                if (entity.getDownload_status() == DownloadStatus.FAILED.getValue()) {
                    z = true;
                } else {
                    String stream_url = entity.getStream_url();
                    if ((stream_url == null || StringsKt.isBlank(stream_url)) || cachedHeaders.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    if (!StringsKt.isBlank(entity.getServer_name())) {
                        this.this$0.failedServersFor(this.$downloadId).add(entity.getServer_name());
                    }
                }
                this.this$0.queries.markQueued(this.$downloadId);
                this.this$0.retryCount.remove(this.$downloadId);
                HlsDownloader unused = this.this$0.hlsDownloader;
                int lastSegment = HlsDownloader.countDownloadedSegments(this.$downloadId);
                BaseLogger baseLogger = this.this$0.log;
                String str = this.$downloadId;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                    String str2 = "resumeDownload: " + str + " from segment " + lastSegment;
                }
                DesktopDownloadRepository.access$triggerQueueProcessing(this.this$0);
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(this.$downloadId);
                return Result.box-impl(obj);
            }
            Result.Companion companion3 = Result.Companion;
            return Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new IllegalStateException("Descarga no encontrada: " + this.$downloadId))));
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
