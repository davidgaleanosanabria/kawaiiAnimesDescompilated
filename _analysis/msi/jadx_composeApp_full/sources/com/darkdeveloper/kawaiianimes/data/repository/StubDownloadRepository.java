package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadEvent;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadRequest;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: StubDownloadRepository.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/StubDownloadRepository.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0016J\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0014\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0016J\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0016J\u000e\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J&\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u001aJ(\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010\u0016J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0 2\u0006\u0010!\u001a\u00020\"H\u0096@¢\u0006\u0004\b#\u0010$JH\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0 2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u001c2\b\u0010'\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b)\u0010*J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020,0 2\u0006\u0010-\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b.\u0010/J\u001e\u00100\u001a\b\u0012\u0004\u0012\u00020\u001c0 2\u0006\u0010-\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b1\u0010/J\u001e\u00102\u001a\b\u0012\u0004\u0012\u00020,0 2\u0006\u0010-\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b3\u0010/J\u001e\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0 2\u0006\u0010-\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b5\u0010/J\b\u00106\u001a\u00020,H\u0016J\b\u00107\u001a\u00020,H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nÊ\u0001\f\b9\u0012\b\b:\u0012\u0004\b\u0003\u0010\u0002¨\u00068"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/StubDownloadRepository;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "<init>", "()V", "_downloadEvents", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "downloadEvents", "Lkotlinx/coroutines/flow/SharedFlow;", "getDownloadEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "getAllDownloads", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "getDownloadsByAnime", "animeId", "", "getActiveDownloads", "getCompletedDownloads", "canDownloadMore", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isEpisodeDownloaded", "episodeNumber", "language", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompletedDownloadPath", "", "getTotalDownloadedBytes", "", "startDownload", "Lkotlin/Result;", "request", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;", "startDownload-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queueDownload", "animeName", "animePoster", "episodeId", "queueDownload-bMdYcbs", "(ILjava/lang/String;Ljava/lang/String;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pauseDownload", "", "downloadId", "pauseDownload-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeDownload", "resumeDownload-gIAlu-s", "deleteDownload", "deleteDownload-gIAlu-s", "refreshStreamUrl", "refreshStreamUrl-gIAlu-s", "startTracking", "stopTracking", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class StubDownloadRepository implements DownloadRepository {
    private final MutableSharedFlow<DownloadEvent> _downloadEvents = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
    private final SharedFlow<DownloadEvent> downloadEvents = FlowKt.asSharedFlow(this._downloadEvents);

    @JvmField
    private static int $stable;

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final /* bridge */ Object getAvailableDiskSpaceBytes(Continuation<? super Long> continuation) {
        return super.getAvailableDiskSpaceBytes(continuation);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final SharedFlow<DownloadEvent> getDownloadEvents() {
        return this.downloadEvents;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Flow<List<DownloadedEpisode>> getAllDownloads() {
        return FlowKt.flowOf(CollectionsKt.emptyList());
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Flow<List<DownloadedEpisode>> getDownloadsByAnime(int animeId) {
        return FlowKt.flowOf(CollectionsKt.emptyList());
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Flow<List<DownloadedEpisode>> getActiveDownloads() {
        return FlowKt.flowOf(CollectionsKt.emptyList());
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Flow<List<DownloadedEpisode>> getCompletedDownloads() {
        return FlowKt.flowOf(CollectionsKt.emptyList());
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Object canDownloadMore(Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(false);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Object isEpisodeDownloaded(int animeId, int episodeNumber, int language, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(false);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Object getCompletedDownloadPath(int animeId, int episodeNumber, int language, Continuation<? super String> continuation) {
        return null;
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final Object getTotalDownloadedBytes(Continuation<? super Long> continuation) {
        return Boxing.boxLong(0L);
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    /* JADX INFO: renamed from: startDownload-gIAlu-s */
    public final Object mo256startDownloadgIAlus(DownloadRequest request, Continuation<? super Result<String>> continuation) {
        Result.Companion companion = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(new UnsupportedOperationException("Descargas no disponibles en esta plataforma")));
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    /* JADX INFO: renamed from: queueDownload-bMdYcbs */
    public final Object mo257queueDownloadbMdYcbs(int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, Continuation<? super Result<String>> continuation) {
        Result.Companion companion = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(new UnsupportedOperationException("Descargas no disponibles en esta plataforma")));
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    /* JADX INFO: renamed from: pauseDownload-gIAlu-s */
    public final Object mo258pauseDownloadgIAlus(String downloadId, Continuation<? super Result<Unit>> continuation) {
        Result.Companion companion = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(new UnsupportedOperationException("Descargas no disponibles en esta plataforma")));
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    /* JADX INFO: renamed from: resumeDownload-gIAlu-s */
    public final Object mo259resumeDownloadgIAlus(String downloadId, Continuation<? super Result<String>> continuation) {
        Result.Companion companion = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(new UnsupportedOperationException("Descargas no disponibles en esta plataforma")));
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    /* JADX INFO: renamed from: deleteDownload-gIAlu-s */
    public final Object mo260deleteDownloadgIAlus(String downloadId, Continuation<? super Result<Unit>> continuation) {
        Result.Companion companion = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(new UnsupportedOperationException("Descargas no disponibles en esta plataforma")));
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    /* JADX INFO: renamed from: refreshStreamUrl-gIAlu-s */
    public final Object mo261refreshStreamUrlgIAlus(String downloadId, Continuation<? super Result<String>> continuation) {
        Result.Companion companion = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(new UnsupportedOperationException("Descargas no disponibles en esta plataforma")));
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final void startTracking() {
    }

    @Override // com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository
    public final void stopTracking() {
    }
}
