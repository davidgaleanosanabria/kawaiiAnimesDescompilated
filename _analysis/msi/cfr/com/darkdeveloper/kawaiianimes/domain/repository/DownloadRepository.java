/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.SharedFlow
 */
package com.darkdeveloper.kawaiianimes.domain.repository;

import com.darkdeveloper.kawaiianimes.domain.model.DownloadEvent;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadRequest;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH&J\u001c\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\f\u001a\u00020\rH&J\u0014\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH&J\u0014\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH&J\u000e\u0010\u0010\u001a\u00020\u0011H\u00a6@\u00a2\u0006\u0002\u0010\u0012J&\u0010\u0013\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u0016J(\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u00a6@\u00a2\u0006\u0002\u0010\u0016J\u000e\u0010\u0019\u001a\u00020\u001aH\u00a6@\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u001b\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0002\u0010\u0012J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u00a6@\u00a2\u0006\u0004\b \u0010!JH\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010%\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u00a6@\u00a2\u0006\u0004\b&\u0010'J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u001d2\u0006\u0010*\u001a\u00020\u0018H\u00a6@\u00a2\u0006\u0004\b+\u0010,J\u001e\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d2\u0006\u0010*\u001a\u00020\u0018H\u00a6@\u00a2\u0006\u0004\b.\u0010,J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00020)0\u001d2\u0006\u0010*\u001a\u00020\u0018H\u00a6@\u00a2\u0006\u0004\b0\u0010,J\u001e\u00101\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d2\u0006\u0010*\u001a\u00020\u0018H\u00a6@\u00a2\u0006\u0004\b2\u0010,J\b\u00103\u001a\u00020)H&J\b\u00104\u001a\u00020)H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u00a8\u00065\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "", "downloadEvents", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;", "getDownloadEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "getAllDownloads", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "getDownloadsByAnime", "animeId", "", "getActiveDownloads", "getCompletedDownloads", "canDownloadMore", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isEpisodeDownloaded", "episodeNumber", "language", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompletedDownloadPath", "", "getTotalDownloadedBytes", "", "getAvailableDiskSpaceBytes", "startDownload", "Lkotlin/Result;", "request", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;", "startDownload-gIAlu-s", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queueDownload", "animeName", "animePoster", "episodeId", "queueDownload-bMdYcbs", "(ILjava/lang/String;Ljava/lang/String;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pauseDownload", "", "downloadId", "pauseDownload-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeDownload", "resumeDownload-gIAlu-s", "deleteDownload", "deleteDownload-gIAlu-s", "refreshStreamUrl", "refreshStreamUrl-gIAlu-s", "startTracking", "stopTracking", "KawaiiAnimesKMP:composeApp"})
public interface DownloadRepository {
    public SharedFlow<DownloadEvent> getDownloadEvents();

    public Flow<List<DownloadedEpisode>> getAllDownloads();

    public Flow<List<DownloadedEpisode>> getDownloadsByAnime(int var1);

    public Flow<List<DownloadedEpisode>> getActiveDownloads();

    public Flow<List<DownloadedEpisode>> getCompletedDownloads();

    public Object canDownloadMore(Continuation<? super Boolean> var1);

    public Object isEpisodeDownloaded(int var1, int var2, int var3, Continuation<? super Boolean> var4);

    public Object getCompletedDownloadPath(int var1, int var2, int var3, Continuation<? super String> var4);

    public Object getTotalDownloadedBytes(Continuation<? super Long> var1);

    default public Object getAvailableDiskSpaceBytes(Continuation<? super Long> $completion) {
        return DownloadRepository.getAvailableDiskSpaceBytes$suspendImpl$640a9cd9();
    }

    public static /* synthetic */ Object getAvailableDiskSpaceBytes$suspendImpl$640a9cd9() {
        return Boxing.boxLong((long)-1L);
    }

    public Object startDownload-gIAlu-s(DownloadRequest var1, Continuation<? super Result<String>> var2);

    public Object queueDownload-bMdYcbs(int var1, String var2, String var3, int var4, int var5, int var6, Continuation<? super Result<String>> var7);

    public Object pauseDownload-gIAlu-s(String var1, Continuation<? super Result<Unit>> var2);

    public Object resumeDownload-gIAlu-s(String var1, Continuation<? super Result<String>> var2);

    public Object deleteDownload-gIAlu-s(String var1, Continuation<? super Result<Unit>> var2);

    public Object refreshStreamUrl-gIAlu-s(String var1, Continuation<? super Result<String>> var2);

    public void startTracking();

    public void stopTracking();

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ Object access$getAvailableDiskSpaceBytes$jd(DownloadRepository $this, Continuation $completion) {
        void var1_1;
        return $this.getAvailableDiskSpaceBytes((Continuation<? super Long>)var1_1);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=816)
    public static final class DefaultImpls {
        /*
         * WARNING - void declaration
         */
        @Deprecated
        private static Object getAvailableDiskSpaceBytes(DownloadRepository $this, Continuation<? super Long> $completion) {
            void var1_1;
            return DownloadRepository.access$getAvailableDiskSpaceBytes$jd($this, (Continuation)var1_1);
        }
    }
}

