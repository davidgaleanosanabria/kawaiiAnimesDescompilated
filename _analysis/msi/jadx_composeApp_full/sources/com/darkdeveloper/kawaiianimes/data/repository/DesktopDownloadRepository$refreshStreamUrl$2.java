package com.darkdeveloper.kawaiianimes.data.repository;

import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.db.DownloadedEpisodeEntity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DesktopDownloadRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$refreshStreamUrl$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "DesktopDownloadRepository.kt", l = {425}, nl = {430}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"entity", "ownerUserId"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.DesktopDownloadRepository$refreshStreamUrl$2", v = 2)
@SourceDebugExtension({"SMAP\nDesktopDownloadRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$refreshStreamUrl$2\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,732:1\n164#2,2:733\n166#2:744\n31#3,9:735\n*S KotlinDebug\n*F\n+ 1 DesktopDownloadRepository.kt\ncom/darkdeveloper/kawaiianimes/data/repository/DesktopDownloadRepository$refreshStreamUrl$2\n*L\n438#1:733,2\n438#1:744\n438#1:735,9\n*E\n"})
final class DesktopDownloadRepository$refreshStreamUrl$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object> {
    private int I$0;
    private Object L$0;
    private int label;
    private /* synthetic */ DesktopDownloadRepository this$0;
    private /* synthetic */ String $downloadId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DesktopDownloadRepository$refreshStreamUrl$2(DesktopDownloadRepository $receiver, String $downloadId, Continuation<? super DesktopDownloadRepository$refreshStreamUrl$2> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$downloadId = $downloadId;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new DesktopDownloadRepository$refreshStreamUrl$2(this.this$0, this.$downloadId, continuation);
    }

    private Object invoke(CoroutineScope p1, Continuation<? super Result<String>> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object obj;
        Object objM262refreshStreamUrlInternalyxL6bBk;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    int ownerUserId = DesktopDownloadRepository.access$requireCurrentOwnerUserId(this.this$0);
                    DownloadedEpisodeEntity entity = (DownloadedEpisodeEntity) this.this$0.queries.selectById(this.$downloadId, ownerUserId).executeAsOneOrNull();
                    if (entity == null) {
                        Result.Companion companion = Result.Companion;
                        return Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new IllegalStateException("Descarga no encontrada: " + this.$downloadId))));
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(entity);
                    this.I$0 = ownerUserId;
                    this.label = 1;
                    objM262refreshStreamUrlInternalyxL6bBk = this.this$0.m262refreshStreamUrlInternalyxL6bBk(this.$downloadId, entity.getAnime_id(), entity.getEpisode_number(), entity.getLanguage(), (Continuation) this);
                    if (objM262refreshStreamUrlInternalyxL6bBk == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    int i = this.I$0;
                    ResultKt.throwOnFailure($result);
                    objM262refreshStreamUrlInternalyxL6bBk = ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = objM262refreshStreamUrlInternalyxL6bBk;
            DesktopDownloadRepository desktopDownloadRepository = this.this$0;
            String str = this.$downloadId;
            if (Result.isSuccess-impl(obj3)) {
                Result.Companion companion2 = Result.Companion;
                DesktopDownloadRepository.RefreshedStream refreshedStream = (DesktopDownloadRepository.RefreshedStream) obj3;
                String url = refreshedStream.component1();
                Map<String, String> mapComponent2 = refreshedStream.component2();
                if (!mapComponent2.isEmpty()) {
                    desktopDownloadRepository.downloadHeaders.put(str, mapComponent2);
                }
                obj2 = Result.constructor-impl(url);
            } else {
                obj2 = Result.constructor-impl(obj3);
            }
            obj = obj2;
        } catch (Exception e) {
            BaseLogger baseLogger = this.this$0.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error);
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(e));
        }
        return Result.box-impl(obj);
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
    }
}
