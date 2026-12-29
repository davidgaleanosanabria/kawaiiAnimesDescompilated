/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.lifecycle.ViewModel
 *  androidx.lifecycle.ViewModelKt
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Triple
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharedFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.ui.downloads;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.remote.api.TechnicalErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadEvent;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.DeleteDownloadUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.ObserveAllDownloadsUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.PauseDownloadUseCase;
import com.darkdeveloper.kawaiianimes.domain.usecase.download.ResumeDownloadUseCase;
import com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0005FGHIJBC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u000e\u0010\u001d\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u001cH\u0002J\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"J\u000e\u0010$\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"J\u0006\u0010%\u001a\u00020\u001cJ\u0006\u0010&\u001a\u00020\u001cJ\u0006\u0010'\u001a\u00020\u001cJ\u0006\u0010(\u001a\u00020\u001cJ\u000e\u0010)\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"J\u000e\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\u001cJ\u0006\u0010.\u001a\u00020\u001cJ\u0006\u0010/\u001a\u00020\u001cJ\u0006\u00100\u001a\u00020\u001cJ\u0006\u00101\u001a\u00020\u001cJ\u000e\u00102\u001a\u00020\u001c2\u0006\u00103\u001a\u000204J\u000e\u00105\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020,J\u0016\u00106\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020,2\u0006\u00107\u001a\u00020,J \u00108\u001a\b\u0012\u0004\u0012\u00020:09*\b\u0012\u0004\u0012\u00020:092\u0006\u00103\u001a\u000204H\u0002J\u0018\u0010;\u001a\b\u0012\u0004\u0012\u00020<09*\b\u0012\u0004\u0012\u00020:09H\u0002J+\u0010A\u001a\b\u0012\u0004\u0012\u0002HC0B\"\u0004\b\u0000\u0010C*\b\u0012\u0004\u0012\u0002HC0B2\u0006\u0010D\u001a\u0002HCH\u0002\u00a2\u0006\u0002\u0010ER\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010=\u001a\u00020,*\u00020>8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b?\u0010@\u00ca\u0001\f\bL\u0012\b\bM\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006K"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;", "Landroidx/lifecycle/ViewModel;", "observeAllDownloads", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/ObserveAllDownloadsUseCase;", "pauseDownload", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/PauseDownloadUseCase;", "resumeDownload", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/ResumeDownloadUseCase;", "deleteDownload", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/DeleteDownloadUseCase;", "downloadRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/ObserveAllDownloadsUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/PauseDownloadUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/ResumeDownloadUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/DeleteDownloadUseCase;Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;)V", "log", "Lco/touchlab/kermit/Logger;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadsUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadDownloads", "", "refreshAvailableDiskSpace", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeEvents", "onPauseDownload", "downloadId", "", "onResumeDownload", "onDeleteDownload", "enterSelectionMode", "selectAllDownloads", "selectWatchedDownloads", "exitSelectionMode", "toggleDownloadSelection", "toggleAnimeSelection", "animeId", "", "requestDeleteSelected", "dismissDeleteSelectionConfirmation", "confirmDeleteSelected", "dismissError", "dismissLowSpaceWarning", "selectFilter", "filter", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "toggleAnimeGroup", "toggleLanguageGroup", "language", "filterBy", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "toDownloadGroups", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadAnimeGroup;", "sortOrder", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "getSortOrder", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;)I", "toggle", "", "T", "value", "(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;", "DownloadFilter", "DownloadLanguageGroup", "DownloadAnimeGroup", "DownloadLanguageKey", "DownloadsUiState", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDownloadsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 8 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,415:1\n102#2,2:416\n104#2:427\n31#3,9:418\n1#4:428\n230#5,5:429\n230#5,5:434\n230#5,3:439\n233#5,2:445\n230#5,5:447\n230#5,5:452\n230#5,5:457\n230#5,3:462\n233#5,2:468\n230#5,5:470\n230#5,5:475\n230#5,5:480\n230#5,5:485\n230#5,5:490\n230#5,5:495\n230#5,5:500\n230#5,5:505\n1820#6,3:442\n1945#6,3:465\n777#6:510\n873#6,2:511\n1671#6:513\n1697#6,3:514\n1700#6,3:524\n1671#6:530\n1697#6,3:531\n1700#6,3:541\n460#7,7:517\n460#7,7:534\n129#8:527\n158#8,2:528\n129#8:544\n158#8,3:545\n160#8:548\n*S KotlinDebug\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel\n*L\n49#1:416,2\n49#1:427\n49#1:418,9\n111#1:429,5\n164#1:434,5\n169#1:439,3\n169#1:445,2\n182#1:447,5\n192#1:452,5\n202#1:457,5\n212#1:462,3\n212#1:468,2\n232#1:470,5\n239#1:475,5\n246#1:480,5\n272#1:485,5\n276#1:490,5\n280#1:495,5\n289#1:500,5\n298#1:505,5\n172#1:442,3\n219#1:465,3\n355#1:510\n355#1:511,2\n370#1:513\n370#1:514,3\n370#1:524,3\n377#1:530\n377#1:531,3\n377#1:541,3\n370#1:517,7\n377#1:534,7\n370#1:527\n370#1:528,2\n378#1:544\n378#1:545,3\n370#1:548\n*E\n"})
public final class DownloadsViewModel
extends ViewModel {
    private final ObserveAllDownloadsUseCase observeAllDownloads;
    private final PauseDownloadUseCase pauseDownload;
    private final ResumeDownloadUseCase resumeDownload;
    private final DeleteDownloadUseCase deleteDownload;
    private final DownloadRepository downloadRepository;
    private final SessionManager sessionManager;
    private final UserListsRepository userListsRepository;
    private final Logger log;
    private final MutableStateFlow<DownloadsUiState> _uiState;
    private final StateFlow<DownloadsUiState> uiState;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public DownloadsViewModel(ObserveAllDownloadsUseCase observeAllDownloads, PauseDownloadUseCase pauseDownload2, ResumeDownloadUseCase resumeDownload2, DeleteDownloadUseCase deleteDownload2, DownloadRepository downloadRepository, SessionManager sessionManager, UserListsRepository userListsRepository) {
        void var2_2;
        DownloadsViewModel downloadsViewModel;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)observeAllDownloads, (String)"observeAllDownloads");
        Intrinsics.checkNotNullParameter((Object)pauseDownload2, (String)"pauseDownload");
        Intrinsics.checkNotNullParameter((Object)resumeDownload2, (String)"resumeDownload");
        Intrinsics.checkNotNullParameter((Object)deleteDownload2, (String)"deleteDownload");
        Intrinsics.checkNotNullParameter((Object)downloadRepository, (String)"downloadRepository");
        Intrinsics.checkNotNullParameter((Object)sessionManager, (String)"sessionManager");
        this.observeAllDownloads = observeAllDownloads;
        this.pauseDownload = pauseDownload2;
        this.resumeDownload = var3_3;
        this.deleteDownload = deleteDownload2;
        this.downloadRepository = downloadRepository;
        this.sessionManager = sessionManager;
        this.userListsRepository = userListsRepository;
        this.log = Logger.Companion.withTag("DownloadsVM");
        this._uiState = StateFlowKt.MutableStateFlow((Object)new DownloadsUiState(false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, null, false, 524287));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        downloadsViewModel.getConfig().getMinSeverity().compareTo((Enum)var2_2);
        downloadsViewModel = this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)downloadsViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(downloadsViewModel, null){
            private int label;
            private /* synthetic */ DownloadsViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (DownloadsViewModel.access$refreshAvailableDiskSpace(this.this$0, (Continuation)this) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)downloadsViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(downloadsViewModel, null){
            private Object L$0;
            private int label;
            private /* synthetic */ DownloadsViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)$result);
                        Flow flow = DownloadsViewModel.access$getUserListsRepository$p(this.this$0);
                        if (flow == null || (flow = flow.observeWatchedDownloadIds()) == null) {
                            flow = FlowKt.flowOf((Object)SetsKt.emptySet());
                        }
                        Flow watchedIds = flow;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        this.label = 1;
                        if (FlowKt.collectLatest((Flow)FlowKt.combine(DownloadsViewModel.access$getObserveAllDownloads$p(this.this$0).invoke(), (Flow)watchedIds, (Flow)((Flow)DownloadsViewModel.access$getSessionManager$p(this.this$0).getSessionState()), (Function4)((Function4)new Function4<List<? extends DownloadedEpisode>, Set<? extends String>, SessionState, Continuation<? super Triple<? extends List<? extends DownloadedEpisode>, ? extends Set<? extends String>, ? extends SessionState>>, Object>(null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ Object L$1;
                            private /* synthetic */ SessionState L$2$5f790d9c;
                            {
                                super(4, (Continuation)var1_1);
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void session;
                                void var1_1;
                                List list = (List)this.L$0;
                                Set set = (Set)this.L$1;
                                SessionState sessionState = this.L$2$5f790d9c;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                return new Triple((Object)list, (Object)set, (Object)session);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private static Object invoke(List<DownloadedEpisode> p1, Set<String> p2, SessionState p3, Continuation<? super Triple<? extends List<DownloadedEpisode>, ? extends Set<String>, ? extends SessionState>> p4) {
                                void var2_2;
                                void var1_1;
                                List<DownloadedEpisode> list;
                                var var3_3;
                                var3_3 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = list;
                                var3_3.L$1 = var1_1;
                                var3_3.L$2$5f790d9c = var2_2;
                                return var3_3.invokeSuspend(Unit.INSTANCE);
                            }
                        })), (Function2)((Function2)new Function2<Triple<? extends List<? extends DownloadedEpisode>, ? extends Set<? extends String>, ? extends SessionState>, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ DownloadsViewModel this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                super(2, (Continuation)var2_2);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var3_3;
                                Object prevValue$iv;
                                void $this$update$iv;
                                void $this$mapTo$iv;
                                void $this$filterTo$iv$iv;
                                long l;
                                Object it;
                                int n;
                                Object object3;
                                int n2;
                                void <destruct>;
                                Triple triple = (Triple)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)$result);
                                List saved = (List)<destruct>.component1();
                                Object watchedIdsForAccount = (Set)<destruct>.component2();
                                SessionState session = (SessionState)<destruct>.component3();
                                SessionState.LoggedIn loggedIn = session instanceof SessionState.LoggedIn ? (SessionState.LoggedIn)session : null;
                                User account = loggedIn != null ? loggedIn.getUser() : null;
                                List downloads = account != null && account.isPremium() > 0 ? saved : CollectionsKt.emptyList();
                                Iterable $this$count$iv = downloads;
                                if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                                    n2 = 0;
                                } else {
                                    int count$iv = 0;
                                    for (Object object2 : $this$count$iv) {
                                        object3 = (DownloadedEpisode)object2;
                                        if (!(((DownloadedEpisode)object3).getDownloadStatus() == DownloadStatus.COMPLETED) || ++count$iv >= 0) continue;
                                        CollectionsKt.throwCountOverflow();
                                    }
                                    n2 = count$iv;
                                }
                                int completed = n2;
                                Iterable $this$count$iv2 = downloads;
                                if ($this$count$iv2 instanceof Collection && ((Collection)$this$count$iv2).isEmpty()) {
                                    n = 0;
                                } else {
                                    int count$iv2 = 0;
                                    for (Object object3 : $this$count$iv2) {
                                        it = (DownloadedEpisode)object3;
                                        if (!(((DownloadedEpisode)it).getDownloadStatus() == DownloadStatus.DOWNLOADING || ((DownloadedEpisode)it).getDownloadStatus() == DownloadStatus.QUEUED || ((DownloadedEpisode)it).getDownloadStatus() == DownloadStatus.PENDING) || ++count$iv2 >= 0) continue;
                                        CollectionsKt.throwCountOverflow();
                                    }
                                    n = count$iv2;
                                }
                                int active = n;
                                Iterable<Object> count$iv2 = downloads;
                                long l2 = 0L;
                                for (Iterable<Object> count$iv2 : count$iv2) {
                                    void download2;
                                    DownloadedEpisode downloadedEpisode = (DownloadedEpisode)((Object)count$iv2);
                                    long l3 = l2;
                                    l = download2.getDownloadStatus() == DownloadStatus.COMPLETED ? download2.getTotalBytes() : download2.getDownloadedBytes();
                                    l2 = l3 + l;
                                }
                                long totalBytes = l2;
                                Iterable iterable = downloads;
                                it = iterable;
                                Collection destination$iv$iv = new ArrayList<E>();
                                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                    DownloadedEpisode download3 = (DownloadedEpisode)element$iv$iv;
                                    if (!(download3.getDownloadStatus() == DownloadStatus.COMPLETED && watchedIdsForAccount.contains(download3.getId()))) continue;
                                    destination$iv$iv.add(element$iv$iv);
                                }
                                Iterable<E> watchedDownloads = (List)destination$iv$iv;
                                object3 = watchedDownloads;
                                Collection destination$iv = new LinkedHashSet<E>();
                                for (Object item$iv : $this$mapTo$iv) {
                                    Iterator<E> p0;
                                    Object element$iv$iv;
                                    element$iv$iv = (DownloadedEpisode)item$iv;
                                    Collection collection = destination$iv;
                                    collection.add(((DownloadedEpisode)((Object)p0)).getId());
                                }
                                Set watchedIds = (Set)destination$iv;
                                watchedDownloads = watchedDownloads;
                                long l4 = 0L;
                                for (DownloadedEpisode download3 : watchedDownloads) {
                                    void p0;
                                    watchedIdsForAccount = download3;
                                    long l5 = l4;
                                    l = p0.getTotalBytes();
                                    l4 = l5 + l;
                                }
                                long watchedBytes = l4;
                                watchedDownloads = DownloadsViewModel.access$get_uiState$p(this.this$0);
                                DownloadsViewModel downloadsViewModel = this.this$0;
                                do {
                                    Iterator<T> $this$mapTo$iv2;
                                    prevValue$iv = $this$update$iv.getValue();
                                    DownloadsUiState it2 = (DownloadsUiState)prevValue$iv;
                                    List filtered = DownloadsViewModel.access$filterBy(downloadsViewModel, downloads, it2.getSelectedFilter());
                                    Iterable iterable2 = downloads;
                                    Collection destination$iv2 = new LinkedHashSet<E>();
                                    $this$mapTo$iv2 = $this$mapTo$iv2.iterator();
                                    while ($this$mapTo$iv2.hasNext()) {
                                        void p0;
                                        Object item$iv;
                                        item$iv = $this$mapTo$iv2.next();
                                        item$iv = (DownloadedEpisode)item$iv;
                                        Collection collection = destination$iv2;
                                        collection.add(p0.getId());
                                    }
                                    Set availableIds = (Set)destination$iv2;
                                    DownloadsUiState nextValue$iv = DownloadsUiState.copy$default$2a9c1191(it2, session instanceof SessionState.Loading, account != null && account.isPremium() <= 0, downloads, DownloadsViewModel.access$toDownloadGroups(downloadsViewModel, filtered), null, completed, active, totalBytes, null, watchedIds, watchedBytes, null, null, false, CollectionsKt.intersect((Iterable)it2.getSelectedDownloadIds(), (Iterable)availableIds), false, false, null, false, 506128);
                                } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)var3_3));
                                return Unit.INSTANCE;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                loadDownloads.2 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(Triple<? extends List<DownloadedEpisode>, ? extends Set<String>, ? extends SessionState> p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        Flow cfr_ignored_0 = (Flow)this.L$0;
                        ResultKt.throwOnFailure((Object)var1_1);
                        return Unit.INSTANCE;
                    }
                }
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        downloadsViewModel = this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)downloadsViewModel), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(downloadsViewModel, null){
            private Object L$0;
            private Object L$1;
            private int label;
            private /* synthetic */ DownloadsViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var2_3;
                        void var1_1;
                        void $this$collectLatest$iv;
                        ResultKt.throwOnFailure($result);
                        $result = DownloadsViewModel.access$getDownloadRepository$p(this.this$0).getDownloadEvents();
                        Function2 action$iv = (Function2)new Function2<DownloadEvent, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ DownloadsViewModel this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                super(2, (Continuation)var2_2);
                            }

                            /*
                             * Exception decompiling
                             */
                            public final Object invokeSuspend(Object $result) {
                                /*
                                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                                 * 
                                 * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[CASE]], but top level block is 5[SWITCH]
                                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredAssignment.dump(StructuredAssignment.java:69)
                                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredCase.dump(StructuredCase.java:94)
                                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredSwitch.dump(StructuredSwitch.java:59)
                                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredExpressionStatement.dump(StructuredExpressionStatement.java:29)
                                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                                 *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                                 *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                                 *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                                 *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                                 *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                                 *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                                 *     at org.benf.cfr.reader.Main.main(Main.java:54)
                                 */
                                throw new IllegalStateException("Decompilation failed");
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                observeEvents.1 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(DownloadEvent p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        };
                        Intrinsics.checkNotNull((Object)$this$collectLatest$iv, (String)"null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.FlowKt__CollectKt.collectLatest>");
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                        this.label = 1;
                        if (FlowKt.collectLatest((Flow)((Flow)$this$collectLatest$iv), (Function2)action$iv, (Continuation)((Continuation)this)) != object) throw new IllegalStateException("SharedFlow never completes, this call should never return.");
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        Function2 cfr_ignored_0 = (Function2)this.L$1;
                        SharedFlow cfr_ignored_1 = (SharedFlow)this.L$0;
                        ResultKt.throwOnFailure((Object)var1_1);
                        throw new IllegalStateException("SharedFlow never completes, this call should never return.");
                    }
                }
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        this.downloadRepository.startTracking();
    }

    private /* synthetic */ DownloadsViewModel(ObserveAllDownloadsUseCase observeAllDownloadsUseCase, PauseDownloadUseCase pauseDownloadUseCase, ResumeDownloadUseCase resumeDownloadUseCase, DeleteDownloadUseCase deleteDownloadUseCase, DownloadRepository downloadRepository, SessionManager sessionManager, UserListsRepository userListsRepository, int n) {
        if ((n & 0x40) != 0) {
            userListsRepository = null;
        }
        this(observeAllDownloadsUseCase, pauseDownloadUseCase, resumeDownloadUseCase, deleteDownloadUseCase, downloadRepository, sessionManager, userListsRepository);
    }

    public final StateFlow<DownloadsUiState> getUiState() {
        return this.uiState;
    }

    private final void loadDownloads() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object refreshAvailableDiskSpace(Continuation<? super Unit> $completion) {
        if (!($completion instanceof refreshAvailableDiskSpace.1)) ** GOTO lbl-1000
        var2_2 = $completion;
        if ((var2_2.label & -2147483648) != 0) {
            var2_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation /* !! */  = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                private /* synthetic */ DownloadsViewModel this$0;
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
                    return DownloadsViewModel.access$refreshAvailableDiskSpace(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation /* !! */ .result;
        var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation /* !! */ .label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation /* !! */ .label = 1;
                v0 = this.downloadRepository.getAvailableDiskSpaceBytes((Continuation<? super Long>)$continuation /* !! */ );
                if (v0 == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                $continuation /* !! */  = v0;
                var4_4 = ((Number)v0).longValue();
                freeBytes = (Long)(var4_4 >= 0L != false ? $continuation /* !! */  : null);
                $this$update$iv = this._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    var3_3 = (DownloadsUiState)prevValue$iv;
                    nextValue$iv = DownloadsUiState.copy$default$2a9c1191((DownloadsUiState)var3_3, false, false, null, null, null, 0, 0, 0L, freeBytes, null, 0L, null, null, false, null, false, false, null, false, 524031);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, var3_3));
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void observeEvents() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void onPauseDownload(String downloadId) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, null){
            private int label;
            private /* synthetic */ DownloadsViewModel this$0;
            private /* synthetic */ String $downloadId;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$downloadId = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (DownloadsViewModel.access$getPauseDownload$p(this.this$0).invoke-gIAlu-s(this.$downloadId, (Continuation<? super Result<Unit>>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)$result);
                        ((Result)var1_1).unbox-impl();
                        return Unit.INSTANCE;
                    }
                }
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void onResumeDownload(String downloadId) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, null){
            private int label;
            private /* synthetic */ DownloadsViewModel this$0;
            private /* synthetic */ String $downloadId;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$downloadId = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (DownloadsViewModel.access$getResumeDownload$p(this.this$0).invoke-gIAlu-s(this.$downloadId, (Continuation<? super Result<String>>)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)$result);
                        ((Result)var1_1).unbox-impl();
                        return Unit.INSTANCE;
                    }
                }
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void onDeleteDownload(String downloadId) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var1_1, null){
            private int label;
            private /* synthetic */ DownloadsViewModel this$0;
            private /* synthetic */ String $downloadId;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$downloadId = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        v0 = DownloadsViewModel.access$getDeleteDownload$p(this.this$0).invoke-gIAlu-s(this.$downloadId, (Continuation<? super Result<Unit>>)((Continuation)this));
                        if (v0 == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = ((Result)$result).unbox-impl();
lbl13:
                        // 2 sources

                        $result = v0;
                        var2_3 = this.this$0;
                        v1 = Result.exceptionOrNull-impl((Object)$result);
                        if (v1 != null) {
                            error = v1;
                            error = v1;
                            $this$update$iv = DownloadsViewModel.access$get_uiState$p(var2_3);
                            while (!$this$update$iv.compareAndSet((Object)var3_4, (Object)(nextValue$iv = DownloadsUiState.copy$default$2a9c1191(var4_5 = (DownloadsUiState)(prevValue$iv = $this$update$iv.getValue()), false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, TechnicalErrorPolicyKt.sanitizeDownloadErrorMessage(error.getMessage()), false, 393215)))) {
                            }
                        }
                        this.label = 2;
                        if (DownloadsViewModel.access$refreshAvailableDiskSpace(this.this$0, (Continuation)this) == var5_2) {
                            return var5_2;
                        }
                        ** GOTO lbl28
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl28:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void enterSelectionMode() {
        DownloadsUiState downloadsUiState;
        void var2_2;
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            downloadsUiState = (DownloadsUiState)prevValue$iv;
            DownloadsUiState nextValue$iv = DownloadsUiState.copy$default$2a9c1191(downloadsUiState, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, true, null, false, false, null, false, 516095);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)downloadsUiState));
    }

    /*
     * WARNING - void declaration
     */
    public final void selectAllDownloads() {
        void var3_3;
        void var2_2;
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        do {
            void var7_7;
            void destination$iv;
            Iterator $this$mapTo$iv;
            Object prevValue$iv = $this$update$iv.getValue();
            DownloadsUiState downloadsUiState = (DownloadsUiState)prevValue$iv;
            Object state2 = downloadsUiState;
            state2 = ((DownloadsUiState)state2).getDownloads();
            Collection collection = new LinkedHashSet();
            DownloadsUiState downloadsUiState2 = downloadsUiState;
            $this$mapTo$iv = $this$mapTo$iv.iterator();
            while ($this$mapTo$iv.hasNext()) {
                void p0;
                Object item$iv = $this$mapTo$iv.next();
                item$iv = (DownloadedEpisode)item$iv;
                var7_7 = destination$iv;
                var7_7.add(p0.getId());
            }
            var7_7 = destination$iv;
            DownloadsUiState nextValue$iv = DownloadsUiState.copy$default$2a9c1191(downloadsUiState2, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, true, (Set)var7_7, false, false, null, false, 499711);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
    }

    /*
     * WARNING - void declaration
     */
    public final void selectWatchedDownloads() {
        void var3_3;
        void var2_2;
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv;
            DownloadsUiState state2;
            DownloadsUiState nextValue$iv;
            DownloadsUiState downloadsUiState = nextValue$iv = (state2 = (DownloadsUiState)(prevValue$iv = $this$update$iv.getValue())).getWatchedDownloadIds().isEmpty() ? state2 : DownloadsUiState.copy$default$2a9c1191(state2, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, true, state2.getWatchedDownloadIds(), false, false, null, false, 499711);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
    }

    /*
     * WARNING - void declaration
     */
    public final void exitSelectionMode() {
        DownloadsUiState downloadsUiState;
        void var2_2;
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            downloadsUiState = (DownloadsUiState)prevValue$iv;
            DownloadsUiState nextValue$iv = DownloadsUiState.copy$default$2a9c1191(downloadsUiState, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, SetsKt.emptySet(), false, false, null, false, 466943);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)downloadsUiState));
    }

    /*
     * WARNING - void declaration
     */
    public final void toggleDownloadSelection(String downloadId) {
        Object prevValue$iv;
        DownloadsUiState state2;
        DownloadsUiState nextValue$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = DownloadsUiState.copy$default$2a9c1191(state2 = (DownloadsUiState)(prevValue$iv = $this$update$iv.getValue()), false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, true, DownloadsViewModel.toggle(state2.getSelectedDownloadIds(), downloadId), false, false, null, false, 499711)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void toggleAnimeSelection(int animeId) {
        Set animeDownloadIds2;
        boolean bl;
        boolean allSelected;
        DownloadsUiState state2;
        DownloadsUiState nextValue$iv;
        void var3_3;
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv;
            if (!((Collection)(animeDownloadIds2 = SequencesKt.toSet((Sequence)SequencesKt.map((Sequence)SequencesKt.filter((Sequence)CollectionsKt.asSequence((Iterable)(state2 = (DownloadsUiState)(prevValue$iv = $this$update$iv.getValue())).getDownloads()), arg_0 -> DownloadsViewModel.toggleAnimeSelection$lambda$0$0(animeId, arg_0)), (Function1)((Function1)toggleAnimeSelection.1.animeDownloadIds.2.INSTANCE))))).isEmpty()) {
                boolean bl2;
                Iterator $this$all$iv;
                Iterable iterable = animeDownloadIds2;
                Set<String> set = state2.getSelectedDownloadIds();
                if (!($this$all$iv instanceof Collection) || !((Collection)((Object)$this$all$iv)).isEmpty()) {
                    $this$all$iv = $this$all$iv.iterator();
                    while ($this$all$iv.hasNext()) {
                        Object t = $this$all$iv.next();
                        String p0 = (String)t;
                        if (set.contains(p0)) continue;
                        bl2 = false;
                        break;
                    }
                } else {
                    bl2 = true;
                }
                if (bl2) {
                    bl = true;
                    continue;
                }
            }
            bl = false;
        } while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = DownloadsUiState.copy$default$2a9c1191(state2, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, true, (allSelected = bl) ? SetsKt.minus(state2.getSelectedDownloadIds(), (Iterable)animeDownloadIds2) : SetsKt.plus(state2.getSelectedDownloadIds(), (Iterable)animeDownloadIds2), false, false, null, false, 499711))));
    }

    /*
     * WARNING - void declaration
     */
    public final void requestDeleteSelected() {
        void var3_3;
        void var2_2;
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv;
            DownloadsUiState state2;
            DownloadsUiState nextValue$iv;
            DownloadsUiState downloadsUiState = nextValue$iv = (state2 = (DownloadsUiState)(prevValue$iv = $this$update$iv.getValue())).getSelectedDownloadIds().isEmpty() ? state2 : DownloadsUiState.copy$default$2a9c1191(state2, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, true, false, null, false, 491519);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
    }

    /*
     * WARNING - void declaration
     */
    public final void dismissDeleteSelectionConfirmation() {
        DownloadsUiState downloadsUiState;
        void var2_2;
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            downloadsUiState = (DownloadsUiState)prevValue$iv;
            DownloadsUiState nextValue$iv = DownloadsUiState.copy$default$2a9c1191(downloadsUiState, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, null, false, 491519);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)downloadsUiState));
    }

    /*
     * WARNING - void declaration
     */
    public final void confirmDeleteSelected() {
        void var1_1;
        Object prevValue$iv;
        DownloadsUiState downloadsUiState;
        DownloadsUiState nextValue$iv;
        void var3_3;
        Set<String> ids = ((DownloadsUiState)this._uiState.getValue()).getSelectedDownloadIds();
        if (ids.isEmpty()) {
            return;
        }
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = DownloadsUiState.copy$default$2a9c1191(downloadsUiState = (DownloadsUiState)(prevValue$iv = $this$update$iv.getValue()), false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, true, null, false, 425983)))) {
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Set<String>)var1_1, this, null){
            private Object L$0;
            private DownloadsViewModel L$1$5f790d9c;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private int I$0;
            private int label;
            private /* synthetic */ Set<String> $ids;
            private /* synthetic */ DownloadsViewModel this$0;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$ids = var1_1;
                this.this$0 = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                block9: {
                    var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            var3_3 = this.$ids;
                            var4_4 = this.this$0;
                            if (!($this$count$iv instanceof Collection) || !((Collection)$this$count$iv).isEmpty()) ** GOTO lbl10
                            v0 = 0;
                            break block9;
lbl10:
                            // 1 sources

                            count$iv = 0;
                            var5_7 = $this$count$iv.iterator();
lbl12:
                            // 3 sources

                            while (var5_7.hasNext()) {
                                element$iv /* !! */  = var5_7.next();
                                downloadId = (String)element$iv /* !! */ ;
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$count$iv);
                                this.L$1$5f790d9c = var4_4;
                                this.L$2 = var5_7;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(element$iv /* !! */ );
                                this.L$4 = SpillingKt.nullOutSpilledVariable((Object)downloadId);
                                this.I$0 = count$iv;
                                this.label = 1;
                                v1 = DownloadsViewModel.access$getDeleteDownload$p(var4_4).invoke-gIAlu-s(downloadId, (Continuation<? super Result<Unit>>)this);
                                if (v1 == var8_2) {
                                    return var8_2;
                                }
                                ** GOTO lbl37
                            }
                            break;
                        }
                        case 1: {
                            count$iv = this.I$0;
                            (String)this.L$4;
                            var5_7 = (Iterator<T>)this.L$2;
                            var4_4 = this.L$1$5f790d9c;
                            $this$count$iv = (Iterable)this.L$0;
                            ResultKt.throwOnFailure((Object)element$iv /* !! */ );
                            v1 = ((Result)element$iv /* !! */ ).unbox-impl();
lbl37:
                            // 2 sources

                            if (!Result.isFailure-impl((Object)v1) || ++count$iv >= 0) ** GOTO lbl12
                            CollectionsKt.throwCountOverflow();
                            ** GOTO lbl12
                        }
                    }
                    v0 = count$iv;
                }
                failedCount = v0;
                this.L$0 = null;
                this.L$1$5f790d9c = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.I$0 = failedCount;
                this.label = 2;
                v2 = DownloadsViewModel.access$getDownloadRepository$p(this.this$0).getAvailableDiskSpaceBytes((Continuation<? super Long>)((Continuation)this));
                if (v2 == var8_2) {
                    return var8_2;
                }
                ** GOTO lbl58
                {
                    case 2: {
                        failedCount = this.I$0;
                        ResultKt.throwOnFailure((Object)element$iv /* !! */ );
                        v2 = element$iv /* !! */ ;
lbl58:
                        // 2 sources

                        var4_4 = v2;
                        var5_8 = ((Number)v2).longValue();
                        freeBytes = (Long)(var5_8 >= 0L != false ? var4_4 : null);
                        $this$update$iv = DownloadsViewModel.access$get_uiState$p(this.this$0);
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            it = (DownloadsUiState)prevValue$iv;
                            var7_10 = SetsKt.emptySet();
                            element$iv /* !! */  = failedCount > 0 ? "No se pudieron eliminar " + failedCount + " descargas" : it.getErrorMessage();
                            nextValue$iv = DownloadsUiState.copy$default$2a9c1191(it, false, false, null, null, null, 0, 0, 0L, freeBytes, null, 0L, null, null, false, var7_10, false, false, element$iv /* !! */ , false, 302847);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)var1_1));
                        return Unit.INSTANCE;
                    }
                }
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
            private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public final void dismissError() {
        DownloadsUiState downloadsUiState;
        void var2_2;
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            downloadsUiState = (DownloadsUiState)prevValue$iv;
            DownloadsUiState nextValue$iv = DownloadsUiState.copy$default$2a9c1191(downloadsUiState, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, null, false, 393215);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)downloadsUiState));
    }

    /*
     * WARNING - void declaration
     */
    public final void dismissLowSpaceWarning() {
        DownloadsUiState downloadsUiState;
        void var2_2;
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            downloadsUiState = (DownloadsUiState)prevValue$iv;
            DownloadsUiState nextValue$iv = DownloadsUiState.copy$default$2a9c1191(downloadsUiState, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, null, false, 262143);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)downloadsUiState));
    }

    /*
     * WARNING - void declaration
     */
    public final void selectFilter(DownloadFilter filter) {
        List<DownloadAnimeGroup> list;
        Object prevValue$iv;
        DownloadsUiState it;
        DownloadsUiState nextValue$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)((Object)filter), (String)"filter");
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = DownloadsUiState.copy$default$2a9c1191(it = (DownloadsUiState)(prevValue$iv = $this$update$iv.getValue()), false, false, null, list = this.toDownloadGroups(DownloadsViewModel.filterBy(it.getDownloads(), filter)), filter, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, null, false, 524263)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void toggleAnimeGroup(int animeId) {
        Object prevValue$iv;
        DownloadsUiState state2;
        DownloadsUiState nextValue$iv;
        void var3_3;
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = DownloadsUiState.copy$default$2a9c1191(state2 = (DownloadsUiState)(prevValue$iv = $this$update$iv.getValue()), false, false, null, null, null, 0, 0, 0L, null, null, 0L, DownloadsViewModel.toggle(state2.getCollapsedAnimeIds(), animeId), null, false, null, false, false, null, false, 522239)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void toggleLanguageGroup(int animeId, int language) {
        Object prevValue$iv;
        DownloadsUiState state2;
        DownloadsUiState nextValue$iv;
        void var3_5;
        DownloadLanguageKey key = new DownloadLanguageKey(animeId, language);
        MutableStateFlow<DownloadsUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_5, (Object)(nextValue$iv = DownloadsUiState.copy$default$2a9c1191(state2 = (DownloadsUiState)(prevValue$iv = $this$update$iv.getValue()), false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, DownloadsViewModel.toggle(state2.getCollapsedLanguageKeys(), key), false, null, false, false, null, false, 520191)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    private static List<DownloadedEpisode> filterBy(List<DownloadedEpisode> $this$filterBy, DownloadFilter filter) {
        void var2_2;
        Iterator iterator;
        $this$filterBy = $this$filterBy;
        Collection destination$iv$iv = new ArrayList();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void var3_3;
            Object element$iv$iv = iterator.next();
            DownloadedEpisode download2 = (DownloadedEpisode)element$iv$iv;
            if (!(switch (WhenMappings.$EnumSwitchMapping$0[filter.ordinal()]) {
                case 1 -> true;
                case 2 -> {
                    DownloadStatus[] v1 = new DownloadStatus[2];
                    DownloadStatus[] var5_5 = v1;
                    v1[0] = DownloadStatus.PENDING;
                    var5_5[1] = DownloadStatus.DOWNLOADING;
                    yield SetsKt.setOf((Object[])var5_5).contains((Object)download2.getDownloadStatus());
                }
                case 3 -> {
                    if (download2.getDownloadStatus() == DownloadStatus.QUEUED) {
                        yield true;
                    }
                    yield false;
                }
                case 4 -> {
                    if (download2.getDownloadStatus() == DownloadStatus.PAUSED) {
                        yield true;
                    }
                    yield false;
                }
                case 5 -> {
                    if (download2.getDownloadStatus() == DownloadStatus.COMPLETED) {
                        yield true;
                    }
                    yield false;
                }
                case 6 -> {
                    if (download2.getDownloadStatus() == DownloadStatus.FAILED) {
                        yield true;
                    }
                    yield false;
                }
                default -> throw new NoWhenBranchMatchedException();
            })) continue;
            destination$iv$iv.add(var3_3);
        }
        return (List)var2_2;
    }

    /*
     * WARNING - void declaration
     */
    private final List<DownloadAnimeGroup> toDownloadGroups(List<DownloadedEpisode> $this$toDownloadGroups) {
        Comparator comparator;
        Object $this$getOrPut$iv$iv$iv;
        Object object;
        Object $this$groupByTo$iv$iv;
        $this$toDownloadGroups = $this$toDownloadGroups;
        Object object2 = $this$toDownloadGroups;
        Object destination$iv$iv = new LinkedHashMap();
        $this$groupByTo$iv$iv = $this$groupByTo$iv$iv.iterator();
        while ($this$groupByTo$iv$iv.hasNext()) {
            Object object3;
            Object element$iv$iv = $this$groupByTo$iv$iv.next();
            object = (DownloadedEpisode)element$iv$iv;
            Integer key$iv$iv = ((DownloadedEpisode)object).getAnimeId();
            object = destination$iv$iv;
            Integer key$iv$iv$iv = key$iv$iv;
            Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv$iv);
            if (value$iv$iv$iv == null) {
                List answer$iv$iv$iv = new ArrayList();
                $this$getOrPut$iv$iv$iv.put(key$iv$iv$iv, answer$iv$iv$iv);
                object3 = answer$iv$iv$iv;
            } else {
                object3 = value$iv$iv$iv;
            }
            $this$getOrPut$iv$iv$iv = (List)object3;
            $this$getOrPut$iv$iv$iv.add(element$iv$iv);
        }
        Map $this$map$iv = destination$iv$iv;
        $this$groupByTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList($this$map$iv.size());
        object2 = object2.entrySet().iterator();
        while (object2.hasNext()) {
            Object object4;
            Object object5;
            void $this$mapTo$iv$iv;
            void $this$map$iv2;
            Object $this$getOrPut$iv$iv$iv2;
            Map element$iv$iv;
            Iterator $this$groupByTo$iv$iv2;
            void $this$groupBy$iv;
            Object item$iv$iv;
            $this$getOrPut$iv$iv$iv = item$iv$iv = (Map.Entry)object2.next();
            Object object6 = destination$iv$iv;
            int animeId = ((Number)$this$getOrPut$iv$iv$iv.getKey()).intValue();
            List animeDownloads = (List)$this$getOrPut$iv$iv$iv.getValue();
            DownloadedEpisode first = (DownloadedEpisode)CollectionsKt.first((List)animeDownloads);
            item$iv$iv = animeDownloads;
            String string2 = first.getAnimePoster();
            String string3 = first.getAnimeName();
            int n = animeId;
            first = $this$groupBy$iv;
            Object destination$iv$iv2 = new LinkedHashMap();
            $this$groupByTo$iv$iv2 = $this$groupByTo$iv$iv2.iterator();
            while ($this$groupByTo$iv$iv2.hasNext()) {
                List list;
                element$iv$iv = $this$groupByTo$iv$iv2.next();
                Object object7 = (DownloadedEpisode)((Object)element$iv$iv);
                Integer key$iv$iv = ((DownloadedEpisode)object7).getLanguage();
                object7 = destination$iv$iv2;
                Integer key$iv$iv$iv = key$iv$iv;
                Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv2.get(key$iv$iv$iv);
                if (value$iv$iv$iv == null) {
                    List answer$iv$iv$iv = new ArrayList();
                    $this$getOrPut$iv$iv$iv2.put(key$iv$iv$iv, answer$iv$iv$iv);
                    list = answer$iv$iv$iv;
                } else {
                    void var11_16;
                    list = var11_16;
                }
                $this$getOrPut$iv$iv$iv2 = list;
                $this$getOrPut$iv$iv$iv2.add(element$iv$iv);
            }
            element$iv$iv = destination$iv$iv2;
            destination$iv$iv2 = element$iv$iv;
            $this$groupByTo$iv$iv2 = $this$map$iv2;
            destination$iv$iv2 = new ArrayList($this$map$iv2.size());
            for (Map.Entry item$iv$iv2 : $this$mapTo$iv$iv.entrySet()) {
                $this$getOrPut$iv$iv$iv2 = item$iv$iv2;
                object5 = destination$iv$iv2;
                int language = ((Number)$this$getOrPut$iv$iv$iv2.getKey()).intValue();
                List episodes = (List)$this$getOrPut$iv$iv$iv2.getValue();
                Comparator comparator2 = new Comparator(this){
                    private /* synthetic */ DownloadsViewModel this$0;
                    {
                        this.this$0 = downloadsViewModel;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        DownloadedEpisode it = (DownloadedEpisode)a;
                        Comparable comparable2 = Integer.valueOf(DownloadsViewModel.access$getSortOrder(this.this$0, it.getDownloadStatus()));
                        it = (DownloadedEpisode)((Object)comparable);
                        comparable = comparable2;
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(DownloadsViewModel.access$getSortOrder(this.this$0, var1_1.getDownloadStatus())));
                    }
                };
                object5.add(new DownloadLanguageGroup(language, ((DownloadedEpisode)CollectionsKt.first((List)episodes)).getLanguageName(), CollectionsKt.sortedWith((Iterable)episodes, (Comparator)new Comparator(comparator2){
                    private /* synthetic */ Comparator $this_thenBy;
                    {
                        void var1_1;
                        this.$this_thenBy = var1_1;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final int compare(T a, T b) {
                        void var1_1;
                        Comparable comparable;
                        int previousCompare = this.$this_thenBy.compare(a, b);
                        if (previousCompare != 0) {
                            void var3_3;
                            return (int)var3_3;
                        }
                        a = (DownloadedEpisode)a;
                        DownloadedEpisode p0 = (DownloadedEpisode)((Object)comparable);
                        comparable = Integer.valueOf(((DownloadedEpisode)a).getEpisodeNumber());
                        return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var1_1.getEpisodeNumber()));
                    }
                })));
            }
            object5 = (List)object4;
            object4 = new Comparator(this){
                private /* synthetic */ DownloadsViewModel this$0;
                {
                    this.this$0 = downloadsViewModel;
                }

                public final int compare(T a, T b) {
                    Comparable comparable;
                    Iterator<T> iterator;
                    Object object;
                    Object it;
                    a = (DownloadLanguageGroup)a;
                    if (!(a = ((Iterable)((DownloadLanguageGroup)a).getEpisodes()).iterator()).hasNext()) {
                        throw new NoSuchElementException();
                    }
                    Object it2 = (DownloadedEpisode)a.next();
                    it2 = DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode)it2).getDownloadStatus());
                    while (a.hasNext()) {
                        it = (DownloadedEpisode)a.next();
                        if (it2.compareTo(it = (Comparable)Integer.valueOf(DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode)it).getDownloadStatus()))) <= 0) continue;
                        it2 = it;
                    }
                    DownloadLanguageGroup group = (DownloadLanguageGroup)object;
                    object = it2;
                    if (!(iterator = ((Iterable)((DownloadLanguageGroup)((Object)iterator)).getEpisodes()).iterator()).hasNext()) {
                        throw new NoSuchElementException();
                    }
                    it2 = (DownloadedEpisode)iterator.next();
                    comparable = Integer.valueOf(DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode)((Object)comparable)).getDownloadStatus()));
                    while (iterator.hasNext()) {
                        it = (DownloadedEpisode)iterator.next();
                        Comparable comparable2 = Integer.valueOf(DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode)it).getDownloadStatus()));
                        if (comparable.compareTo(comparable2) <= 0) continue;
                        comparable = comparable2;
                    }
                    return ComparisonsKt.compareValues((Comparable)object, (Comparable)comparable);
                }
            };
            object4 = CollectionsKt.sortedWith((Iterable)((Iterable)object5), (Comparator)new Comparator((Comparator)object4){
                private /* synthetic */ Comparator $this_thenBy;
                {
                    void var1_1;
                    this.$this_thenBy = var1_1;
                }

                /*
                 * WARNING - void declaration
                 */
                public final int compare(T a, T b) {
                    void var1_1;
                    Comparable comparable;
                    int previousCompare = this.$this_thenBy.compare(a, b);
                    if (previousCompare != 0) {
                        void var3_3;
                        return (int)var3_3;
                    }
                    a = (DownloadLanguageGroup)a;
                    DownloadLanguageGroup p0 = (DownloadLanguageGroup)((Object)comparable);
                    comparable = Integer.valueOf(((DownloadLanguageGroup)a).getLanguage());
                    return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Integer.valueOf(var1_1.getLanguage()));
                }
            });
            object = string2;
            string2 = string3;
            int n2 = n;
            object6.add(new DownloadAnimeGroup(n2, string2, (String)object, (List<DownloadLanguageGroup>)object4));
        }
        Iterable iterable = (List)((Object)comparator);
        comparator = new Comparator(this){
            private /* synthetic */ DownloadsViewModel this$0;
            {
                this.this$0 = downloadsViewModel;
            }

            public final int compare(T a, T b) {
                Iterator<T> iterator;
                Iterator<Object> iterator2;
                int it32;
                a = (DownloadAnimeGroup)a;
                if (!(a = ((Iterable)((DownloadAnimeGroup)a).getLanguages()).iterator()).hasNext()) {
                    throw new NoSuchElementException();
                }
                Object object = (DownloadLanguageGroup)a.next();
                if (!(object = ((Iterable)((DownloadLanguageGroup)object).getEpisodes()).iterator()).hasNext()) {
                    throw new NoSuchElementException();
                }
                DownloadedEpisode it222 = (DownloadedEpisode)object.next();
                int it222 = DownloadsViewModel.access$getSortOrder(this.this$0, it222.getDownloadStatus());
                while (object.hasNext()) {
                    DownloadedEpisode it32 = (DownloadedEpisode)object.next();
                    it32 = DownloadsViewModel.access$getSortOrder(this.this$0, it32.getDownloadStatus());
                    if (it222 <= it32) continue;
                    it222 = it32;
                }
                object = it222;
                while (a.hasNext()) {
                    Object it222 = (DownloadLanguageGroup)a.next();
                    if (!(it222 = ((Iterable)((DownloadLanguageGroup)it222).getEpisodes()).iterator()).hasNext()) {
                        throw new NoSuchElementException();
                    }
                    DownloadedEpisode it = (DownloadedEpisode)it222.next();
                    it32 = DownloadsViewModel.access$getSortOrder(this.this$0, it.getDownloadStatus());
                    while (it222.hasNext()) {
                        DownloadedEpisode it42 = (DownloadedEpisode)it222.next();
                        int it42 = DownloadsViewModel.access$getSortOrder(this.this$0, it42.getDownloadStatus());
                        if (it32 <= it42) continue;
                        it32 = it42;
                    }
                    it222 = it32;
                    if (object.compareTo((Object)it222) <= 0) continue;
                    object = it222;
                }
                DownloadAnimeGroup group = (DownloadAnimeGroup)((Object)iterator2);
                iterator2 = object;
                if (!(iterator = ((Iterable)((DownloadAnimeGroup)((Object)iterator)).getLanguages()).iterator()).hasNext()) {
                    throw new NoSuchElementException();
                }
                object = (DownloadLanguageGroup)iterator.next();
                if (!(object = ((Iterable)((DownloadLanguageGroup)object).getEpisodes()).iterator()).hasNext()) {
                    throw new NoSuchElementException();
                }
                DownloadedEpisode it = (DownloadedEpisode)object.next();
                int n = DownloadsViewModel.access$getSortOrder(this.this$0, it.getDownloadStatus());
                while (object.hasNext()) {
                    DownloadedEpisode it4 = (DownloadedEpisode)object.next();
                    it32 = DownloadsViewModel.access$getSortOrder(this.this$0, it4.getDownloadStatus());
                    if (n <= it32) continue;
                    n = it32;
                }
                object = n;
                while (iterator.hasNext()) {
                    Object object2 = (DownloadLanguageGroup)iterator.next();
                    if (!(object2 = ((Iterable)((DownloadLanguageGroup)object2).getEpisodes()).iterator()).hasNext()) {
                        throw new NoSuchElementException();
                    }
                    DownloadedEpisode it5 = (DownloadedEpisode)object2.next();
                    int n2 = DownloadsViewModel.access$getSortOrder(this.this$0, it5.getDownloadStatus());
                    while (object2.hasNext()) {
                        DownloadedEpisode it6 = (DownloadedEpisode)object2.next();
                        int n3 = DownloadsViewModel.access$getSortOrder(this.this$0, it6.getDownloadStatus());
                        if (n2 <= n3) continue;
                        n2 = n3;
                    }
                    object2 = n2;
                    if (object.compareTo(object2) <= 0) continue;
                    object = object2;
                }
                return ComparisonsKt.compareValues(iterator2, (Comparable)object);
            }
        };
        return CollectionsKt.sortedWith((Iterable)iterable, (Comparator)new Comparator(comparator){
            private /* synthetic */ Comparator $this_thenBy;
            {
                void var1_1;
                this.$this_thenBy = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var1_1;
                Comparable comparable;
                int previousCompare = this.$this_thenBy.compare(a, b);
                if (previousCompare != 0) {
                    void var3_3;
                    return (int)var3_3;
                }
                a = (DownloadAnimeGroup)a;
                DownloadAnimeGroup p0 = (DownloadAnimeGroup)((Object)comparable);
                comparable = (Comparable)((Object)((DownloadAnimeGroup)a).getAnimeName());
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Comparable)((Object)var1_1.getAnimeName())));
            }
        });
    }

    private static int getSortOrder(DownloadStatus $this$sortOrder) {
        switch (WhenMappings.$EnumSwitchMapping$1[$this$sortOrder.ordinal()]) {
            case 1: {
                return 0;
            }
            case 2: {
                return 1;
            }
            case 3: {
                return 2;
            }
            case 4: {
                return 3;
            }
            case 5: {
                return 4;
            }
            case 6: {
                return 5;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    private static <T> Set<T> toggle(Set<? extends T> $this$toggle, T value) {
        void var1_1;
        Set<? extends T> set;
        if ($this$toggle.contains(value)) {
            return SetsKt.minus($this$toggle, value);
        }
        return SetsKt.plus(set, (Object)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean toggleAnimeSelection$lambda$0$0(int $animeId, DownloadedEpisode it) {
        int n;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return var1_1.getAnimeId() == n;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$refreshAvailableDiskSpace(DownloadsViewModel $this, Continuation $completion) {
        void var1_1;
        return $this.refreshAvailableDiskSpace((Continuation<? super Unit>)var1_1);
    }

    public static final /* synthetic */ UserListsRepository access$getUserListsRepository$p(DownloadsViewModel $this) {
        return $this.userListsRepository;
    }

    public static final /* synthetic */ ObserveAllDownloadsUseCase access$getObserveAllDownloads$p(DownloadsViewModel $this) {
        return $this.observeAllDownloads;
    }

    public static final /* synthetic */ SessionManager access$getSessionManager$p(DownloadsViewModel $this) {
        return $this.sessionManager;
    }

    public static final /* synthetic */ MutableStateFlow access$get_uiState$p(DownloadsViewModel $this) {
        return $this._uiState;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ List access$filterBy(DownloadsViewModel $this, List $receiver, DownloadFilter filter) {
        void var2_2;
        return DownloadsViewModel.filterBy($receiver, (DownloadFilter)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ List access$toDownloadGroups(DownloadsViewModel $this, List $receiver) {
        void var1_1;
        return $this.toDownloadGroups((List<DownloadedEpisode>)var1_1);
    }

    public static final /* synthetic */ DownloadRepository access$getDownloadRepository$p(DownloadsViewModel $this) {
        return $this.downloadRepository;
    }

    public static final /* synthetic */ PauseDownloadUseCase access$getPauseDownload$p(DownloadsViewModel $this) {
        return $this.pauseDownload;
    }

    public static final /* synthetic */ ResumeDownloadUseCase access$getResumeDownload$p(DownloadsViewModel $this) {
        return $this.resumeDownload;
    }

    public static final /* synthetic */ DeleteDownloadUseCase access$getDeleteDownload$p(DownloadsViewModel $this) {
        return $this.deleteDownload;
    }

    public static final /* synthetic */ int access$getSortOrder(DownloadsViewModel $this, DownloadStatus $receiver) {
        Object object = $receiver;
        switch (WhenMappings.$EnumSwitchMapping$1[((Enum)object).ordinal()]) {
            case 1: {
                return 0;
            }
            case 2: {
                return 1;
            }
            case 3: {
                return 2;
            }
            case 4: {
                return 3;
            }
            case 5: {
                return 4;
            }
            case 6: {
                return 5;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadAnimeGroup;", "", "animeId", "", "animeName", "", "animePoster", "languages", "", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadLanguageGroup;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAnimeId", "()I", "getAnimeName", "()Ljava/lang/String;", "getAnimePoster", "getLanguages", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class DownloadAnimeGroup {
        private final int animeId;
        private final String animeName;
        private final String animePoster;
        private final List<DownloadLanguageGroup> languages;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public DownloadAnimeGroup(int animeId, String animeName, String animePoster, List<DownloadLanguageGroup> languages) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
            Intrinsics.checkNotNullParameter(languages, (String)"languages");
            this.animeId = var1_1;
            this.animeName = var2_2;
            this.animePoster = var3_3;
            this.languages = languages;
        }

        public final int getAnimeId() {
            return this.animeId;
        }

        public final String getAnimeName() {
            return this.animeName;
        }

        public final String getAnimePoster() {
            return this.animePoster;
        }

        public final List<DownloadLanguageGroup> getLanguages() {
            return this.languages;
        }

        private int component1() {
            return this.animeId;
        }

        private String component2() {
            return this.animeName;
        }

        private String component3() {
            return this.animePoster;
        }

        private List<DownloadLanguageGroup> component4() {
            return this.languages;
        }

        /*
         * WARNING - void declaration
         */
        private static DownloadAnimeGroup copy(int animeId, String animeName, String animePoster, List<DownloadLanguageGroup> languages) {
            void var3_3;
            void var2_2;
            void var1_1;
            int n;
            Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
            Intrinsics.checkNotNullParameter(languages, (String)"languages");
            return new DownloadAnimeGroup(n, (String)var1_1, (String)var2_2, (List<DownloadLanguageGroup>)var3_3);
        }

        private static /* synthetic */ DownloadAnimeGroup copy$default$675a4228(DownloadAnimeGroup downloadAnimeGroup, int n, String string2, String object, List list, int n2) {
            if ((n2 & 1) != 0) {
                n = downloadAnimeGroup.animeId;
            }
            if ((n2 & 2) != 0) {
                string2 = downloadAnimeGroup.animeName;
            }
            if ((n2 & 4) != 0) {
                object = downloadAnimeGroup.animePoster;
            }
            if ((n2 & 8) != 0) {
                list = downloadAnimeGroup.languages;
            }
            String string3 = string2;
            String string4 = object;
            object = list;
            string2 = string4;
            String string5 = string3;
            int n3 = n;
            Intrinsics.checkNotNullParameter((Object)string5, (String)"animeName");
            Intrinsics.checkNotNullParameter((Object)object, (String)"languages");
            return new DownloadAnimeGroup(n3, string5, string2, (List<DownloadLanguageGroup>)object);
        }

        public final String toString() {
            return "DownloadAnimeGroup(animeId=" + this.animeId + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", languages=" + this.languages + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.animeId);
            n = n * 31 + this.animeName.hashCode();
            n = n * 31 + (this.animePoster == null ? 0 : this.animePoster.hashCode());
            n = n * 31 + ((Object)this.languages).hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            DownloadAnimeGroup downloadAnimeGroup;
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadAnimeGroup)) {
                return false;
            }
            downloadAnimeGroup = downloadAnimeGroup;
            if (this.animeId != downloadAnimeGroup.animeId) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.animeName, (Object)downloadAnimeGroup.animeName)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.animePoster, (Object)downloadAnimeGroup.animePoster)) {
                return false;
            }
            return Intrinsics.areEqual(this.languages, downloadAnimeGroup.languages);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u00a8\u0006\u000e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "ALL", "ACTIVE", "QUEUED", "PAUSED", "COMPLETED", "FAILED", "KawaiiAnimesKMP:composeApp"})
    public static final class DownloadFilter
    extends Enum<DownloadFilter> {
        private final String label;
        public static final /* enum */ DownloadFilter ALL = new DownloadFilter("Todas");
        public static final /* enum */ DownloadFilter ACTIVE = new DownloadFilter("Descargando");
        public static final /* enum */ DownloadFilter QUEUED = new DownloadFilter("En cola");
        public static final /* enum */ DownloadFilter PAUSED = new DownloadFilter("Pausadas");
        public static final /* enum */ DownloadFilter COMPLETED = new DownloadFilter("Completadas");
        public static final /* enum */ DownloadFilter FAILED = new DownloadFilter("Fallidas");
        private static final /* synthetic */ DownloadFilter[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        /*
         * WARNING - void declaration
         */
        private DownloadFilter(String label) {
            void var3_3;
            void var2_2;
            void var1_1;
            this.label = var3_3;
        }

        public final String getLabel() {
            return this.label;
        }

        public static DownloadFilter[] values() {
            return (DownloadFilter[])$VALUES.clone();
        }

        public static DownloadFilter valueOf(String value) {
            String string2;
            return Enum.valueOf(DownloadFilter.class, string2);
        }

        public static EnumEntries<DownloadFilter> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ DownloadFilter[] $values() {
            DownloadFilter[] downloadFilterArray = new DownloadFilter[6];
            DownloadFilter[] downloadFilterArray2 = downloadFilterArray;
            downloadFilterArray[0] = ALL;
            downloadFilterArray2[1] = ACTIVE;
            downloadFilterArray2[2] = QUEUED;
            downloadFilterArray2[3] = PAUSED;
            downloadFilterArray2[4] = COMPLETED;
            downloadFilterArray2[5] = FAILED;
            return downloadFilterArray2;
        }

        static {
            DownloadFilter[] downloadFilterArray = new DownloadFilter[6];
            DownloadFilter[] downloadFilterArray2 = downloadFilterArray;
            downloadFilterArray[0] = ALL;
            downloadFilterArray2[1] = ACTIVE;
            downloadFilterArray2[2] = QUEUED;
            downloadFilterArray2[3] = PAUSED;
            downloadFilterArray2[4] = COMPLETED;
            downloadFilterArray2[5] = FAILED;
            $VALUES = downloadFilterArray2;
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])downloadFilterArray2);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00ca\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001a"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadLanguageGroup;", "", "language", "", "languageName", "", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "getLanguage", "()I", "getLanguageName", "()Ljava/lang/String;", "getEpisodes", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class DownloadLanguageGroup {
        private final int language;
        private final String languageName;
        private final List<DownloadedEpisode> episodes;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public DownloadLanguageGroup(int language, String languageName, List<DownloadedEpisode> episodes) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)languageName, (String)"languageName");
            Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
            this.language = var1_1;
            this.languageName = var2_2;
            this.episodes = var3_3;
        }

        public final int getLanguage() {
            return this.language;
        }

        public final String getLanguageName() {
            return this.languageName;
        }

        public final List<DownloadedEpisode> getEpisodes() {
            return this.episodes;
        }

        private int component1() {
            return this.language;
        }

        private String component2() {
            return this.languageName;
        }

        private List<DownloadedEpisode> component3() {
            return this.episodes;
        }

        /*
         * WARNING - void declaration
         */
        private static DownloadLanguageGroup copy(int language, String languageName, List<DownloadedEpisode> episodes) {
            void var2_2;
            void var1_1;
            int n;
            Intrinsics.checkNotNullParameter((Object)languageName, (String)"languageName");
            Intrinsics.checkNotNullParameter(episodes, (String)"episodes");
            return new DownloadLanguageGroup(n, (String)var1_1, (List<DownloadedEpisode>)var2_2);
        }

        private static /* synthetic */ DownloadLanguageGroup copy$default$4f7c1ce0(DownloadLanguageGroup downloadLanguageGroup, int n, String object, List list, int n2) {
            if ((n2 & 1) != 0) {
                n = downloadLanguageGroup.language;
            }
            if ((n2 & 2) != 0) {
                object = downloadLanguageGroup.languageName;
            }
            if ((n2 & 4) != 0) {
                list = downloadLanguageGroup.episodes;
            }
            String string2 = object;
            object = list;
            String string3 = string2;
            int n3 = n;
            Intrinsics.checkNotNullParameter((Object)string3, (String)"languageName");
            Intrinsics.checkNotNullParameter((Object)object, (String)"episodes");
            return new DownloadLanguageGroup(n3, string3, (List<DownloadedEpisode>)object);
        }

        public final String toString() {
            return "DownloadLanguageGroup(language=" + this.language + ", languageName=" + this.languageName + ", episodes=" + this.episodes + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.language);
            n = n * 31 + this.languageName.hashCode();
            n = n * 31 + ((Object)this.episodes).hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            DownloadLanguageGroup downloadLanguageGroup;
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadLanguageGroup)) {
                return false;
            }
            downloadLanguageGroup = downloadLanguageGroup;
            if (this.language != downloadLanguageGroup.language) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.languageName, (Object)downloadLanguageGroup.languageName)) {
                return false;
            }
            return Intrinsics.areEqual(this.episodes, downloadLanguageGroup.episodes);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadLanguageKey;", "", "animeId", "", "language", "<init>", "(II)V", "getAnimeId", "()I", "getLanguage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class DownloadLanguageKey {
        private final int animeId;
        private final int language;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public DownloadLanguageKey(int animeId, int language) {
            void var2_2;
            void var1_1;
            this.animeId = var1_1;
            this.language = var2_2;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getLanguage() {
            return this.language;
        }

        private int component1() {
            return this.animeId;
        }

        private int component2() {
            return this.language;
        }

        /*
         * WARNING - void declaration
         */
        private static DownloadLanguageKey copy(int animeId, int language) {
            void var1_1;
            int n;
            return new DownloadLanguageKey(n, (int)var1_1);
        }

        private static /* synthetic */ DownloadLanguageKey copy$default$1d2d570e(DownloadLanguageKey downloadLanguageKey, int n, int n2, int n3) {
            if ((n3 & 1) != 0) {
                n = downloadLanguageKey.animeId;
            }
            if ((n3 & 2) != 0) {
                n2 = downloadLanguageKey.language;
            }
            int n4 = n;
            n = n2;
            int n5 = n4;
            return new DownloadLanguageKey(n5, n);
        }

        public final String toString() {
            return "DownloadLanguageKey(animeId=" + this.animeId + ", language=" + this.language + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.animeId);
            n = n * 31 + Integer.hashCode(this.language);
            return n;
        }

        public final boolean equals(Object other) {
            DownloadLanguageKey downloadLanguageKey;
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadLanguageKey)) {
                return false;
            }
            downloadLanguageKey = downloadLanguageKey;
            if (this.animeId != downloadLanguageKey.animeId) {
                return false;
            }
            return this.language == downloadLanguageKey.language;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u00ed\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0013\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u00a2\u0006\u0004\b\u001f\u0010 J\t\u0010:\u001a\u00020\u0003H\u00c6\u0003J\t\u0010;\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u00c6\u0003J\t\u0010>\u001a\u00020\u000bH\u00c6\u0003J\t\u0010?\u001a\u00020\rH\u00c6\u0003J\t\u0010@\u001a\u00020\rH\u00c6\u0003J\t\u0010A\u001a\u00020\u0010H\u00c6\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u0010.J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u00c6\u0003J\t\u0010D\u001a\u00020\u0010H\u00c6\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\r0\u0013H\u00c6\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013H\u00c6\u0003J\t\u0010G\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u00c6\u0003J\t\u0010I\u001a\u00020\u0003H\u00c6\u0003J\t\u0010J\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0014H\u00c6\u0003J\t\u0010L\u001a\u00020\u0003H\u00c6\u0003J\u00f4\u0001\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00102\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u00032\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u001e\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010NJ\u0014\u0010O\u001a\u00020\u00032\b\u0010P\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010Q\u001a\u00020\rH\u00d6\u0081\u0004J\n\u0010R\u001a\u00020\u0014H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010!R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000e\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0015\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010,R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00101R\u0011\u0010\u0019\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010!R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00101R\u0011\u0010\u001b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0011\u0010\u001c\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010!R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u001e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010!\u00ca\u0001\f\bT\u0012\b\bU\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006S"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadsUiState;", "", "isLoading", "", "showVipNotice", "downloads", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "groups", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadAnimeGroup;", "selectedFilter", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "completedCount", "", "activeCount", "totalUsedBytes", "", "availableFreeBytes", "watchedDownloadIds", "", "", "watchedDownloadsBytes", "collapsedAnimeIds", "collapsedLanguageKeys", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadLanguageKey;", "isSelectionMode", "selectedDownloadIds", "showDeleteSelectionConfirmation", "isDeletingSelection", "errorMessage", "showLowSpaceWarning", "<init>", "(ZZLjava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;IIJLjava/lang/Long;Ljava/util/Set;JLjava/util/Set;Ljava/util/Set;ZLjava/util/Set;ZZLjava/lang/String;Z)V", "()Z", "getShowVipNotice", "getDownloads", "()Ljava/util/List;", "getGroups", "getSelectedFilter", "()Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "getCompletedCount", "()I", "getActiveCount", "getTotalUsedBytes", "()J", "getAvailableFreeBytes", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getWatchedDownloadIds", "()Ljava/util/Set;", "getWatchedDownloadsBytes", "getCollapsedAnimeIds", "getCollapsedLanguageKeys", "getSelectedDownloadIds", "getShowDeleteSelectionConfirmation", "getErrorMessage", "()Ljava/lang/String;", "getShowLowSpaceWarning", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(ZZLjava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;IIJLjava/lang/Long;Ljava/util/Set;JLjava/util/Set;Ljava/util/Set;ZLjava/util/Set;ZZLjava/lang/String;Z)Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadsUiState;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class DownloadsUiState {
        private final boolean isLoading;
        private final boolean showVipNotice;
        private final List<DownloadedEpisode> downloads;
        private final List<DownloadAnimeGroup> groups;
        private final DownloadFilter selectedFilter;
        private final int completedCount;
        private final int activeCount;
        private final long totalUsedBytes;
        private final Long availableFreeBytes;
        private final Set<String> watchedDownloadIds;
        private final long watchedDownloadsBytes;
        private final Set<Integer> collapsedAnimeIds;
        private final Set<DownloadLanguageKey> collapsedLanguageKeys;
        private final boolean isSelectionMode;
        private final Set<String> selectedDownloadIds;
        private final boolean showDeleteSelectionConfirmation;
        private final boolean isDeletingSelection;
        private final String errorMessage;
        private final boolean showLowSpaceWarning;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        private DownloadsUiState(boolean isLoading, boolean showVipNotice, List<DownloadedEpisode> downloads, List<DownloadAnimeGroup> groups, DownloadFilter selectedFilter, int completedCount, int activeCount, long totalUsedBytes, Long availableFreeBytes, Set<String> watchedDownloadIds, long watchedDownloadsBytes, Set<Integer> collapsedAnimeIds, Set<DownloadLanguageKey> collapsedLanguageKeys, boolean isSelectionMode, Set<String> selectedDownloadIds, boolean showDeleteSelectionConfirmation, boolean isDeletingSelection, String errorMessage, boolean showLowSpaceWarning) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(downloads, (String)"downloads");
            Intrinsics.checkNotNullParameter(groups, (String)"groups");
            Intrinsics.checkNotNullParameter((Object)((Object)selectedFilter), (String)"selectedFilter");
            Intrinsics.checkNotNullParameter(watchedDownloadIds, (String)"watchedDownloadIds");
            Intrinsics.checkNotNullParameter(collapsedAnimeIds, (String)"collapsedAnimeIds");
            Intrinsics.checkNotNullParameter(collapsedLanguageKeys, (String)"collapsedLanguageKeys");
            Intrinsics.checkNotNullParameter(selectedDownloadIds, (String)"selectedDownloadIds");
            this.isLoading = var1_1;
            this.showVipNotice = var2_2;
            this.downloads = var3_3;
            this.groups = groups;
            this.selectedFilter = selectedFilter;
            this.completedCount = completedCount;
            this.activeCount = activeCount;
            this.totalUsedBytes = totalUsedBytes;
            this.availableFreeBytes = availableFreeBytes;
            this.watchedDownloadIds = watchedDownloadIds;
            this.watchedDownloadsBytes = watchedDownloadsBytes;
            this.collapsedAnimeIds = collapsedAnimeIds;
            this.collapsedLanguageKeys = collapsedLanguageKeys;
            this.isSelectionMode = isSelectionMode;
            this.selectedDownloadIds = selectedDownloadIds;
            this.showDeleteSelectionConfirmation = showDeleteSelectionConfirmation;
            this.isDeletingSelection = isDeletingSelection;
            this.errorMessage = errorMessage;
            this.showLowSpaceWarning = showLowSpaceWarning;
        }

        public /* synthetic */ DownloadsUiState(boolean bl, boolean bl2, List list, List list2, DownloadFilter downloadFilter, int n, int n2, long l, Long l2, Set set, long l3, Set set2, Set set3, boolean bl3, Set set4, boolean bl4, boolean bl5, String string2, boolean bl6, int n3) {
            list = CollectionsKt.emptyList();
            list2 = CollectionsKt.emptyList();
            downloadFilter = DownloadFilter.ALL;
            set = SetsKt.emptySet();
            set2 = SetsKt.emptySet();
            set3 = SetsKt.emptySet();
            set4 = SetsKt.emptySet();
            this(true, false, list, list2, downloadFilter, 0, 0, 0L, null, set, 0L, set2, set3, false, set4, false, false, null, false);
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        public final boolean getShowVipNotice() {
            return this.showVipNotice;
        }

        public final List<DownloadedEpisode> getDownloads() {
            return this.downloads;
        }

        public final List<DownloadAnimeGroup> getGroups() {
            return this.groups;
        }

        public final DownloadFilter getSelectedFilter() {
            return this.selectedFilter;
        }

        public final int getCompletedCount() {
            return this.completedCount;
        }

        public final int getActiveCount() {
            return this.activeCount;
        }

        public final long getTotalUsedBytes() {
            return this.totalUsedBytes;
        }

        public final Long getAvailableFreeBytes() {
            return this.availableFreeBytes;
        }

        public final Set<String> getWatchedDownloadIds() {
            return this.watchedDownloadIds;
        }

        public final long getWatchedDownloadsBytes() {
            return this.watchedDownloadsBytes;
        }

        public final Set<Integer> getCollapsedAnimeIds() {
            return this.collapsedAnimeIds;
        }

        public final Set<DownloadLanguageKey> getCollapsedLanguageKeys() {
            return this.collapsedLanguageKeys;
        }

        public final boolean isSelectionMode() {
            return this.isSelectionMode;
        }

        public final Set<String> getSelectedDownloadIds() {
            return this.selectedDownloadIds;
        }

        public final boolean getShowDeleteSelectionConfirmation() {
            return this.showDeleteSelectionConfirmation;
        }

        public final boolean isDeletingSelection() {
            return this.isDeletingSelection;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final boolean getShowLowSpaceWarning() {
            return this.showLowSpaceWarning;
        }

        private boolean component1() {
            return this.isLoading;
        }

        private boolean component2() {
            return this.showVipNotice;
        }

        private List<DownloadedEpisode> component3() {
            return this.downloads;
        }

        private List<DownloadAnimeGroup> component4() {
            return this.groups;
        }

        private DownloadFilter component5() {
            return this.selectedFilter;
        }

        private int component6() {
            return this.completedCount;
        }

        private int component7() {
            return this.activeCount;
        }

        private long component8() {
            return this.totalUsedBytes;
        }

        private Long component9() {
            return this.availableFreeBytes;
        }

        private Set<String> component10() {
            return this.watchedDownloadIds;
        }

        private long component11() {
            return this.watchedDownloadsBytes;
        }

        private Set<Integer> component12() {
            return this.collapsedAnimeIds;
        }

        private Set<DownloadLanguageKey> component13() {
            return this.collapsedLanguageKeys;
        }

        private boolean component14() {
            return this.isSelectionMode;
        }

        private Set<String> component15() {
            return this.selectedDownloadIds;
        }

        private boolean component16() {
            return this.showDeleteSelectionConfirmation;
        }

        private boolean component17() {
            return this.isDeletingSelection;
        }

        private String component18() {
            return this.errorMessage;
        }

        private boolean component19() {
            return this.showLowSpaceWarning;
        }

        /*
         * WARNING - void declaration
         */
        private static DownloadsUiState copy(boolean isLoading, boolean showVipNotice, List<DownloadedEpisode> downloads, List<DownloadAnimeGroup> groups, DownloadFilter selectedFilter, int completedCount, int activeCount, long totalUsedBytes, Long availableFreeBytes, Set<String> watchedDownloadIds, long watchedDownloadsBytes, Set<Integer> collapsedAnimeIds, Set<DownloadLanguageKey> collapsedLanguageKeys, boolean isSelectionMode, Set<String> selectedDownloadIds, boolean showDeleteSelectionConfirmation, boolean isDeletingSelection, String errorMessage, boolean showLowSpaceWarning) {
            void var3_3;
            void var2_2;
            void var1_1;
            boolean bl;
            Intrinsics.checkNotNullParameter(downloads, (String)"downloads");
            Intrinsics.checkNotNullParameter(groups, (String)"groups");
            Intrinsics.checkNotNullParameter((Object)((Object)selectedFilter), (String)"selectedFilter");
            Intrinsics.checkNotNullParameter(watchedDownloadIds, (String)"watchedDownloadIds");
            Intrinsics.checkNotNullParameter(collapsedAnimeIds, (String)"collapsedAnimeIds");
            Intrinsics.checkNotNullParameter(collapsedLanguageKeys, (String)"collapsedLanguageKeys");
            Intrinsics.checkNotNullParameter(selectedDownloadIds, (String)"selectedDownloadIds");
            return new DownloadsUiState(bl, (boolean)var1_1, (List<DownloadedEpisode>)var2_2, (List<DownloadAnimeGroup>)var3_3, selectedFilter, completedCount, activeCount, totalUsedBytes, availableFreeBytes, watchedDownloadIds, watchedDownloadsBytes, collapsedAnimeIds, collapsedLanguageKeys, isSelectionMode, selectedDownloadIds, showDeleteSelectionConfirmation, isDeletingSelection, errorMessage, showLowSpaceWarning);
        }

        public static /* synthetic */ DownloadsUiState copy$default$2a9c1191(DownloadsUiState downloadsUiState, boolean bl, boolean bl2, List list, List object, DownloadFilter downloadFilter, int n, int n2, long l, Long object2, Set set, long l2, Set set2, Set object3, boolean bl3, Set set3, boolean bl4, boolean bl5, String string2, boolean bl6, int n3) {
            if ((n3 & 1) != 0) {
                bl = downloadsUiState.isLoading;
            }
            if ((n3 & 2) != 0) {
                bl2 = downloadsUiState.showVipNotice;
            }
            if ((n3 & 4) != 0) {
                list = downloadsUiState.downloads;
            }
            if ((n3 & 8) != 0) {
                object = downloadsUiState.groups;
            }
            if ((n3 & 0x10) != 0) {
                downloadFilter = downloadsUiState.selectedFilter;
            }
            if ((n3 & 0x20) != 0) {
                n = downloadsUiState.completedCount;
            }
            if ((n3 & 0x40) != 0) {
                n2 = downloadsUiState.activeCount;
            }
            if ((n3 & 0x80) != 0) {
                l = downloadsUiState.totalUsedBytes;
            }
            if ((n3 & 0x100) != 0) {
                object2 = downloadsUiState.availableFreeBytes;
            }
            if ((n3 & 0x200) != 0) {
                set = downloadsUiState.watchedDownloadIds;
            }
            if ((n3 & 0x400) != 0) {
                l2 = downloadsUiState.watchedDownloadsBytes;
            }
            if ((n3 & 0x800) != 0) {
                set2 = downloadsUiState.collapsedAnimeIds;
            }
            if ((n3 & 0x1000) != 0) {
                object3 = downloadsUiState.collapsedLanguageKeys;
            }
            if ((n3 & 0x2000) != 0) {
                bl3 = downloadsUiState.isSelectionMode;
            }
            if ((n3 & 0x4000) != 0) {
                set3 = downloadsUiState.selectedDownloadIds;
            }
            if ((n3 & 0x8000) != 0) {
                bl4 = downloadsUiState.showDeleteSelectionConfirmation;
            }
            if ((n3 & 0x10000) != 0) {
                bl5 = downloadsUiState.isDeletingSelection;
            }
            if ((n3 & 0x20000) != 0) {
                string2 = downloadsUiState.errorMessage;
            }
            if ((n3 & 0x40000) != 0) {
                bl6 = downloadsUiState.showLowSpaceWarning;
            }
            boolean bl7 = bl;
            List<DownloadedEpisode> list2 = list;
            List<DownloadAnimeGroup> list3 = object;
            int n4 = n;
            Long l3 = object2;
            Set<DownloadLanguageKey> set4 = object3;
            boolean bl8 = bl3;
            bl3 = bl6;
            object3 = string2;
            boolean bl9 = bl5;
            boolean bl10 = bl4;
            Set<String> set5 = set3;
            boolean bl11 = bl8;
            object2 = set4;
            Set<Integer> set6 = set2;
            long l4 = l2;
            Set<String> set7 = set;
            Long l5 = l3;
            long l6 = l;
            n = n2;
            int n5 = n4;
            object = downloadFilter;
            list = list3;
            List<DownloadedEpisode> list4 = list2;
            bl = bl2;
            boolean bl12 = bl7;
            Intrinsics.checkNotNullParameter(list4, (String)"downloads");
            Intrinsics.checkNotNullParameter(list, (String)"groups");
            Intrinsics.checkNotNullParameter(object, (String)"selectedFilter");
            Intrinsics.checkNotNullParameter(set7, (String)"watchedDownloadIds");
            Intrinsics.checkNotNullParameter(set6, (String)"collapsedAnimeIds");
            Intrinsics.checkNotNullParameter((Object)object2, (String)"collapsedLanguageKeys");
            Intrinsics.checkNotNullParameter(set5, (String)"selectedDownloadIds");
            return new DownloadsUiState(bl12, bl, list4, (List<DownloadAnimeGroup>)list, (DownloadFilter)((Object)object), n5, n, l6, l5, set7, l4, set6, (Set<DownloadLanguageKey>)object2, bl11, set5, bl10, bl9, (String)object3, bl3);
        }

        public final String toString() {
            return "DownloadsUiState(isLoading=" + this.isLoading + ", showVipNotice=" + this.showVipNotice + ", downloads=" + this.downloads + ", groups=" + this.groups + ", selectedFilter=" + this.selectedFilter + ", completedCount=" + this.completedCount + ", activeCount=" + this.activeCount + ", totalUsedBytes=" + this.totalUsedBytes + ", availableFreeBytes=" + this.availableFreeBytes + ", watchedDownloadIds=" + this.watchedDownloadIds + ", watchedDownloadsBytes=" + this.watchedDownloadsBytes + ", collapsedAnimeIds=" + this.collapsedAnimeIds + ", collapsedLanguageKeys=" + this.collapsedLanguageKeys + ", isSelectionMode=" + this.isSelectionMode + ", selectedDownloadIds=" + this.selectedDownloadIds + ", showDeleteSelectionConfirmation=" + this.showDeleteSelectionConfirmation + ", isDeletingSelection=" + this.isDeletingSelection + ", errorMessage=" + this.errorMessage + ", showLowSpaceWarning=" + this.showLowSpaceWarning + ")";
        }

        public final int hashCode() {
            int n = Boolean.hashCode(this.isLoading);
            n = n * 31 + Boolean.hashCode(this.showVipNotice);
            n = n * 31 + ((Object)this.downloads).hashCode();
            n = n * 31 + ((Object)this.groups).hashCode();
            n = n * 31 + this.selectedFilter.hashCode();
            n = n * 31 + Integer.hashCode(this.completedCount);
            n = n * 31 + Integer.hashCode(this.activeCount);
            n = n * 31 + Long.hashCode(this.totalUsedBytes);
            n = n * 31 + (this.availableFreeBytes == null ? 0 : ((Object)this.availableFreeBytes).hashCode());
            n = n * 31 + ((Object)this.watchedDownloadIds).hashCode();
            n = n * 31 + Long.hashCode(this.watchedDownloadsBytes);
            n = n * 31 + ((Object)this.collapsedAnimeIds).hashCode();
            n = n * 31 + ((Object)this.collapsedLanguageKeys).hashCode();
            n = n * 31 + Boolean.hashCode(this.isSelectionMode);
            n = n * 31 + ((Object)this.selectedDownloadIds).hashCode();
            n = n * 31 + Boolean.hashCode(this.showDeleteSelectionConfirmation);
            n = n * 31 + Boolean.hashCode(this.isDeletingSelection);
            n = n * 31 + (this.errorMessage == null ? 0 : this.errorMessage.hashCode());
            n = n * 31 + Boolean.hashCode(this.showLowSpaceWarning);
            return n;
        }

        public final boolean equals(Object other) {
            DownloadsUiState downloadsUiState;
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadsUiState)) {
                return false;
            }
            downloadsUiState = downloadsUiState;
            if (this.isLoading != downloadsUiState.isLoading) {
                return false;
            }
            if (this.showVipNotice != downloadsUiState.showVipNotice) {
                return false;
            }
            if (!Intrinsics.areEqual(this.downloads, downloadsUiState.downloads)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.groups, downloadsUiState.groups)) {
                return false;
            }
            if (this.selectedFilter != downloadsUiState.selectedFilter) {
                return false;
            }
            if (this.completedCount != downloadsUiState.completedCount) {
                return false;
            }
            if (this.activeCount != downloadsUiState.activeCount) {
                return false;
            }
            if (this.totalUsedBytes != downloadsUiState.totalUsedBytes) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.availableFreeBytes, (Object)downloadsUiState.availableFreeBytes)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.watchedDownloadIds, downloadsUiState.watchedDownloadIds)) {
                return false;
            }
            if (this.watchedDownloadsBytes != downloadsUiState.watchedDownloadsBytes) {
                return false;
            }
            if (!Intrinsics.areEqual(this.collapsedAnimeIds, downloadsUiState.collapsedAnimeIds)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.collapsedLanguageKeys, downloadsUiState.collapsedLanguageKeys)) {
                return false;
            }
            if (this.isSelectionMode != downloadsUiState.isSelectionMode) {
                return false;
            }
            if (!Intrinsics.areEqual(this.selectedDownloadIds, downloadsUiState.selectedDownloadIds)) {
                return false;
            }
            if (this.showDeleteSelectionConfirmation != downloadsUiState.showDeleteSelectionConfirmation) {
                return false;
            }
            if (this.isDeletingSelection != downloadsUiState.isDeletingSelection) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.errorMessage, (Object)downloadsUiState.errorMessage)) {
                return false;
            }
            return this.showLowSpaceWarning == downloadsUiState.showLowSpaceWarning;
        }

        public DownloadsUiState() {
            this(false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, null, false, 524287);
        }
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] nArray = new int[DownloadFilter.values().length];
            try {
                nArray[DownloadFilter.ALL.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadFilter.ACTIVE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadFilter.QUEUED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadFilter.PAUSED.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadFilter.COMPLETED.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadFilter.FAILED.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
            nArray = new int[DownloadStatus.values().length];
            try {
                nArray[DownloadStatus.DOWNLOADING.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.PENDING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.QUEUED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.PAUSED.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.FAILED.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DownloadStatus.COMPLETED.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$1 = nArray;
        }
    }
}

