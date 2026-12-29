package com.darkdeveloper.kawaiianimes.data.repository;

import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeEntity;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: DesktopDownloadRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$deleteDownload$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopDownloadRepository.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$deleteDownload$2", v = 2)
@SourceDebugExtension({"SMAP\nDesktopDownloadRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$deleteDownload$2\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,732:1\n71#2,2:733\n73#2:744\n31#3,9:735\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$deleteDownload$2\n*L\n410#1:733,2\n410#1:744\n410#1:735,9\n*E\n"})
final class DesktopDownloadRepository$deleteDownload$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    private int label;
    private /* synthetic */ DesktopDownloadRepository this$0;
    private /* synthetic */ String $downloadId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopDownloadRepository$deleteDownload$2(DesktopDownloadRepository $receiver, String $downloadId, Continuation<? super DesktopDownloadRepository$deleteDownload$2> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$downloadId = $downloadId;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopDownloadRepository$deleteDownload$2(this.this$0, this.$downloadId, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Result<Unit>> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object obj;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ResultKt.throwOnFailure($result);
        try {
            int ownerUserId = DesktopDownloadRepository.access$requireCurrentOwnerUserId(this.this$0);
            if (((DownloadedEpisodeEntity) this.this$0.queries.selectById(this.$downloadId, ownerUserId).executeAsOneOrNull()) != null) {
                Job job = (Job) this.this$0.activeJobs.get(this.$downloadId);
                if (job != null) {
                    Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.this$0.activeJobs.remove(this.$downloadId);
                DesktopAppDirs.INSTANCE.deleteDownloadFiles(this.$downloadId);
                this.this$0.queries.deleteById(this.$downloadId, ownerUserId);
                this.this$0.retryCount.remove(this.$downloadId);
                this.this$0.failedServersByDownload.remove(this.$downloadId);
                this.this$0.downloadHeaders.remove(this.$downloadId);
                BaseLogger baseLogger = this.this$0.log;
                String str = this.$downloadId;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                    String str2 = "deleteDownload: " + str;
                }
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(Unit.INSTANCE);
                return Result.box-impl(obj);
            }
            Result.Companion companion2 = Result.Companion;
            return Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new IllegalStateException("Descarga no encontrada"))));
        } catch (Exception e) {
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(e));
        }
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
