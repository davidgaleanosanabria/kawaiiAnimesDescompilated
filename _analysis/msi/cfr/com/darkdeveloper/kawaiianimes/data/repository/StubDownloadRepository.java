/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.JvmField
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableSharedFlow
 *  kotlinx.coroutines.flow.SharedFlow
 *  kotlinx.coroutines.flow.SharedFlowKt
 */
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0016J\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0014\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0016J\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fH\u0016J\u000e\u0010\u0014\u001a\u00020\u0015H\u0096@\u00a2\u0006\u0002\u0010\u0016J&\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u001aJ(\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u001aJ\u000e\u0010\u001d\u001a\u00020\u001eH\u0096@\u00a2\u0006\u0002\u0010\u0016J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0 2\u0006\u0010!\u001a\u00020\"H\u0096@\u00a2\u0006\u0004\b#\u0010$JH\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0 2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u001c2\b\u0010'\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0004\b)\u0010*J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020,0 2\u0006\u0010-\u001a\u00020\u001cH\u0096@\u00a2\u0006\u0004\b.\u0010/J\u001e\u00100\u001a\b\u0012\u0004\u0012\u00020\u001c0 2\u0006\u0010-\u001a\u00020\u001cH\u0096@\u00a2\u0006\u0004\b1\u0010/J\u001e\u00102\u001a\b\u0012\u0004\u0012\u00020,0 2\u0006\u0010-\u001a\u00020\u001cH\u0096@\u00a2\u0006\u0004\b3\u0010/J\u001e\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0 2\u0006\u0010-\u001a\u00020\u001cH\u0096@\u00a2\u0006\u0004\b5\u0010/J\b\u00106\u001a\u00020,H\u0016J\b\u00107\u001a\u00020,H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00ca\u0001\f\b9\u0012\b\b:\u0012\u0004\b\u0003\u0010\u0002\u00a8\u00068"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/StubDownloadRepository;", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "<init>", "()V", "_downloadEvents", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "downloadEvents", "Lkotlinx/coroutines/flow/SharedFlow;", "getDownloadEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "getAllDownloads", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "getDownloadsByAnime", "animeId", "", "getActiveDownloads", "getCompletedDownloads", "canDownloadMore", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isEpisodeDownloaded", "episodeNumber", "language", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompletedDownloadPath", "", "getTotalDownloadedBytes", "", "startDownload", "Lkotlin/Result;", "request", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;", "startDownload-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queueDownload", "animeName", "animePoster", "episodeId", "queueDownload-bMdYcbs", "(ILjava/lang/String;Ljava/lang/String;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pauseDownload", "", "downloadId", "pauseDownload-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeDownload", "resumeDownload-gIAlu-s", "deleteDownload", "deleteDownload-gIAlu-s", "refreshStreamUrl", "refreshStreamUrl-gIAlu-s", "startTracking", "stopTracking", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class StubDownloadRepository
implements DownloadRepository {
    private final MutableSharedFlow<DownloadEvent> _downloadEvents = SharedFlowKt.MutableSharedFlow$default((int)0, (int)0, null, (int)7, null);
    private final SharedFlow<DownloadEvent> downloadEvents = FlowKt.asSharedFlow(this._downloadEvents);
    @JvmField
    private static int $stable;

    @Override
    public final SharedFlow<DownloadEvent> getDownloadEvents() {
        return this.downloadEvents;
    }

    @Override
    public final Flow<List<DownloadedEpisode>> getAllDownloads() {
        return FlowKt.flowOf((Object)CollectionsKt.emptyList());
    }

    @Override
    public final Flow<List<DownloadedEpisode>> getDownloadsByAnime(int animeId) {
        return FlowKt.flowOf((Object)CollectionsKt.emptyList());
    }

    @Override
    public final Flow<List<DownloadedEpisode>> getActiveDownloads() {
        return FlowKt.flowOf((Object)CollectionsKt.emptyList());
    }

    @Override
    public final Flow<List<DownloadedEpisode>> getCompletedDownloads() {
        return FlowKt.flowOf((Object)CollectionsKt.emptyList());
    }

    @Override
    public final Object canDownloadMore(Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)false);
    }

    @Override
    public final Object isEpisodeDownloaded(int animeId, int episodeNumber, int language, Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)false);
    }

    @Override
    public final Object getCompletedDownloadPath(int animeId, int episodeNumber, int language, Continuation<? super String> $completion) {
        return null;
    }

    @Override
    public final Object getTotalDownloadedBytes(Continuation<? super Long> $completion) {
        return Boxing.boxLong((long)0L);
    }

    @Override
    public final Object startDownload-gIAlu-s(DownloadRequest request2, Continuation<? super Result<String>> $completion) {
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new UnsupportedOperationException("Descargas no disponibles en esta plataforma")));
    }

    @Override
    public final Object queueDownload-bMdYcbs(int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, Continuation<? super Result<String>> $completion) {
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new UnsupportedOperationException("Descargas no disponibles en esta plataforma")));
    }

    @Override
    public final Object pauseDownload-gIAlu-s(String downloadId, Continuation<? super Result<Unit>> $completion) {
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new UnsupportedOperationException("Descargas no disponibles en esta plataforma")));
    }

    @Override
    public final Object resumeDownload-gIAlu-s(String downloadId, Continuation<? super Result<String>> $completion) {
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new UnsupportedOperationException("Descargas no disponibles en esta plataforma")));
    }

    @Override
    public final Object deleteDownload-gIAlu-s(String downloadId, Continuation<? super Result<Unit>> $completion) {
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new UnsupportedOperationException("Descargas no disponibles en esta plataforma")));
    }

    @Override
    public final Object refreshStreamUrl-gIAlu-s(String downloadId, Continuation<? super Result<String>> $completion) {
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new UnsupportedOperationException("Descargas no disponibles en esta plataforma")));
    }

    @Override
    public final void startTracking() {
    }

    @Override
    public final void stopTracking() {
    }
}

