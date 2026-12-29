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
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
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
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DownloadsViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0005FGHIJBC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u000e\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u001cH\u0002J\u000e\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"J\u000e\u0010$\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"J\u0006\u0010%\u001a\u00020\u001cJ\u0006\u0010&\u001a\u00020\u001cJ\u0006\u0010'\u001a\u00020\u001cJ\u0006\u0010(\u001a\u00020\u001cJ\u000e\u0010)\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"J\u000e\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\u001cJ\u0006\u0010.\u001a\u00020\u001cJ\u0006\u0010/\u001a\u00020\u001cJ\u0006\u00100\u001a\u00020\u001cJ\u0006\u00101\u001a\u00020\u001cJ\u000e\u00102\u001a\u00020\u001c2\u0006\u00103\u001a\u000204J\u000e\u00105\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020,J\u0016\u00106\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020,2\u0006\u00107\u001a\u00020,J \u00108\u001a\b\u0012\u0004\u0012\u00020:09*\b\u0012\u0004\u0012\u00020:092\u0006\u00103\u001a\u000204H\u0002J\u0018\u0010;\u001a\b\u0012\u0004\u0012\u00020<09*\b\u0012\u0004\u0012\u00020:09H\u0002J+\u0010A\u001a\b\u0012\u0004\u0012\u0002HC0B\"\u0004\b\u0000\u0010C*\b\u0012\u0004\u0012\u0002HC0B2\u0006\u0010D\u001a\u0002HCH\u0002¢\u0006\u0002\u0010ER\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010=\u001a\u00020,*\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@Ê\u0001\f\bL\u0012\b\bM\u0012\u0004\b\u0003\u0010\u0000¨\u0006K"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel;", "Landroidx/lifecycle/ViewModel;", "observeAllDownloads", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/ObserveAllDownloadsUseCase;", "pauseDownload", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/PauseDownloadUseCase;", "resumeDownload", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/ResumeDownloadUseCase;", "deleteDownload", "Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/DeleteDownloadUseCase;", "downloadRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/ObserveAllDownloadsUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/PauseDownloadUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/ResumeDownloadUseCase;Lcom/darkdeveloper/kawaiianimes/domain/usecase/download/DeleteDownloadUseCase;Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;)V", "log", "Lco/touchlab/kermit/Logger;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadsUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadDownloads", "", "refreshAvailableDiskSpace", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeEvents", "onPauseDownload", "downloadId", "", "onResumeDownload", "onDeleteDownload", "enterSelectionMode", "selectAllDownloads", "selectWatchedDownloads", "exitSelectionMode", "toggleDownloadSelection", "toggleAnimeSelection", "animeId", "", "requestDeleteSelected", "dismissDeleteSelectionConfirmation", "confirmDeleteSelected", "dismissError", "dismissLowSpaceWarning", "selectFilter", "filter", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "toggleAnimeGroup", "toggleLanguageGroup", "language", "filterBy", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "toDownloadGroups", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadAnimeGroup;", "sortOrder", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "getSortOrder", "(Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;)I", "toggle", "", "T", "value", "(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;", "DownloadFilter", "DownloadLanguageGroup", "DownloadAnimeGroup", "DownloadLanguageKey", "DownloadsUiState", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDownloadsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 8 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,415:1\n102#2,2:416\n104#2:427\n31#3,9:418\n1#4:428\n230#5,5:429\n230#5,5:434\n230#5,3:439\n233#5,2:445\n230#5,5:447\n230#5,5:452\n230#5,5:457\n230#5,3:462\n233#5,2:468\n230#5,5:470\n230#5,5:475\n230#5,5:480\n230#5,5:485\n230#5,5:490\n230#5,5:495\n230#5,5:500\n230#5,5:505\n1820#6,3:442\n1945#6,3:465\n777#6:510\n873#6,2:511\n1671#6:513\n1697#6,3:514\n1700#6,3:524\n1671#6:530\n1697#6,3:531\n1700#6,3:541\n460#7,7:517\n460#7,7:534\n129#8:527\n158#8,2:528\n129#8:544\n158#8,3:545\n160#8:548\n*S KotlinDebug\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel\n*L\n49#1:416,2\n49#1:427\n49#1:418,9\n111#1:429,5\n164#1:434,5\n169#1:439,3\n169#1:445,2\n182#1:447,5\n192#1:452,5\n202#1:457,5\n212#1:462,3\n212#1:468,2\n232#1:470,5\n239#1:475,5\n246#1:480,5\n272#1:485,5\n276#1:490,5\n280#1:495,5\n289#1:500,5\n298#1:505,5\n172#1:442,3\n219#1:465,3\n355#1:510\n355#1:511,2\n370#1:513\n370#1:514,3\n370#1:524,3\n377#1:530\n377#1:531,3\n377#1:541,3\n370#1:517,7\n377#1:534,7\n370#1:527\n370#1:528,2\n378#1:544\n378#1:545,3\n370#1:548\n*E\n"})
public final class DownloadsViewModel extends ViewModel {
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

    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DownloadFilter.values().length];
            try {
                iArr[DownloadFilter.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DownloadFilter.ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DownloadFilter.QUEUED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DownloadFilter.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DownloadFilter.COMPLETED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DownloadFilter.FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DownloadStatus.values().length];
            try {
                iArr2[DownloadStatus.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[DownloadStatus.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[DownloadStatus.QUEUED.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[DownloadStatus.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[DownloadStatus.FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[DownloadStatus.COMPLETED.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$refreshAvailableDiskSpace$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$refreshAvailableDiskSpace$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "DownloadsViewModel.kt", l = {110}, nl = {416}, i = {}, s = {}, n = {}, m = "refreshAvailableDiskSpace", c = "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel", v = 2)
    static final class C03811 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C03811(Continuation<? super C03811> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return DownloadsViewModel.this.refreshAvailableDiskSpace((Continuation) this);
        }
    }

    private /* synthetic */ DownloadsViewModel(ObserveAllDownloadsUseCase observeAllDownloadsUseCase, PauseDownloadUseCase pauseDownloadUseCase, ResumeDownloadUseCase resumeDownloadUseCase, DeleteDownloadUseCase deleteDownloadUseCase, DownloadRepository downloadRepository, SessionManager sessionManager, UserListsRepository userListsRepository, int i) {
        this(observeAllDownloadsUseCase, pauseDownloadUseCase, resumeDownloadUseCase, deleteDownloadUseCase, downloadRepository, sessionManager, (i & 64) != 0 ? null : userListsRepository);
    }

    public static final /* synthetic */ List access$filterBy(DownloadsViewModel $this, List $receiver, DownloadFilter filter) {
        return filterBy($receiver, filter);
    }

    public final StateFlow<DownloadsUiState> getUiState() {
        return this.uiState;
    }

    public DownloadsViewModel(ObserveAllDownloadsUseCase observeAllDownloads, PauseDownloadUseCase pauseDownload, ResumeDownloadUseCase resumeDownload, DeleteDownloadUseCase deleteDownload, DownloadRepository downloadRepository, SessionManager sessionManager, UserListsRepository userListsRepository) {
        Intrinsics.checkNotNullParameter(observeAllDownloads, "observeAllDownloads");
        Intrinsics.checkNotNullParameter(pauseDownload, "pauseDownload");
        Intrinsics.checkNotNullParameter(resumeDownload, "resumeDownload");
        Intrinsics.checkNotNullParameter(deleteDownload, "deleteDownload");
        Intrinsics.checkNotNullParameter(downloadRepository, "downloadRepository");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        this.observeAllDownloads = observeAllDownloads;
        this.pauseDownload = pauseDownload;
        this.resumeDownload = resumeDownload;
        this.deleteDownload = deleteDownload;
        this.downloadRepository = downloadRepository;
        this.sessionManager = sessionManager;
        this.userListsRepository = userListsRepository;
        this.log = Logger.Companion.withTag("DownloadsVM");
        this._uiState = StateFlowKt.MutableStateFlow(new DownloadsUiState(false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, null, false, 524287));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03762(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03771(null), 3, (Object) null);
        this.downloadRepository.startTracking();
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$loadDownloads$1, reason: invalid class name */
    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$loadDownloads$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DownloadsViewModel.kt", l = {59}, nl = {60}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$loadDownloads$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DownloadsViewModel.this.new AnonymousClass1(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DownloadsViewModel.this.refreshAvailableDiskSpace((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void loadDownloads() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03762(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$loadDownloads$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$loadDownloads$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DownloadsViewModel.kt", l = {65}, nl = {106}, i = {0}, s = {"L$0"}, n = {"watchedIds"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$loadDownloads$2", v = 2)
    static final class C03762 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private int label;

        C03762(Continuation<? super C03762> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DownloadsViewModel.this.new C03762(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0039  */
        public final Object invokeSuspend(Object $result) {
            Flow<Set<String>> flowFlowOf;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    UserListsRepository userListsRepository = DownloadsViewModel.this.userListsRepository;
                    if (userListsRepository != null) {
                        flowFlowOf = userListsRepository.observeWatchedDownloadIds();
                        if (flowFlowOf == null) {
                            flowFlowOf = FlowKt.flowOf(SetsKt.emptySet());
                        }
                    } else {
                        flowFlowOf = FlowKt.flowOf(SetsKt.emptySet());
                    }
                    Flow<Set<String>> flow = flowFlowOf;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flow);
                    this.label = 1;
                    if (FlowKt.collectLatest(FlowKt.combine(DownloadsViewModel.this.observeAllDownloads.invoke(), flow, DownloadsViewModel.this.sessionManager.getSessionState(), new AnonymousClass1(null)), new C00192(DownloadsViewModel.this, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$loadDownloads$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: DownloadsViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$loadDownloads$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lkotlin/Triple;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "", "", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;", "saved", "ids", "session"})
        @DebugMetadata(f = "DownloadsViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$loadDownloads$2$1", v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function4<List<? extends DownloadedEpisode>, Set<? extends String>, SessionState, Continuation<? super Triple<? extends List<? extends DownloadedEpisode>, ? extends Set<? extends String>, ? extends SessionState>>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ Object L$1;
            private /* synthetic */ SessionState L$2$5f790d9c;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(4, continuation);
            }

            private static Object invoke(List<DownloadedEpisode> list, Set<String> set, SessionState p3, Continuation<? super Triple<? extends List<DownloadedEpisode>, ? extends Set<String>, ? extends SessionState>> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = list;
                anonymousClass1.L$1 = set;
                anonymousClass1.L$2$5f790d9c = p3;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                List saved = (List) this.L$0;
                Set ids = (Set) this.L$1;
                SessionState session = this.L$2$5f790d9c;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                return new Triple(saved, ids, session);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1((Continuation) p4);
                anonymousClass1.L$0 = (List) p1;
                anonymousClass1.L$1 = (Set) p2;
                anonymousClass1.L$2$5f790d9c = (SessionState) p3;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$loadDownloads$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DownloadsViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$loadDownloads$2$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012$\u0010\u0002\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\b0\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Triple;", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "", "", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;"})
        @DebugMetadata(f = "DownloadsViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$loadDownloads$2$2", v = 2)
        @SourceDebugExtension({"SMAP\nDownloadsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$loadDownloads$2$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,415:1\n2118#2,4:416\n2118#2,4:420\n777#2:424\n873#2,2:425\n1820#2,3:427\n1820#2,3:434\n1#3:430\n230#4,3:431\n233#4,2:437\n*S KotlinDebug\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$loadDownloads$2$2\n*L\n68#1:416,4\n69#1:420,4\n82#1:424\n82#1:425,2\n86#1:427,3\n91#1:434,3\n89#1:431,3\n89#1:437,2\n*E\n"})
        static final class C00192 extends SuspendLambda implements Function2<Triple<? extends List<? extends DownloadedEpisode>, ? extends Set<? extends String>, ? extends SessionState>, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ DownloadsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00192(DownloadsViewModel $receiver, Continuation<? super C00192> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00192 = new C00192(this.this$0, continuation);
                c00192.L$0 = value;
                return c00192;
            }

            private Object invoke(Triple<? extends List<DownloadedEpisode>, ? extends Set<String>, ? extends SessionState> triple, Continuation<? super Unit> continuation) {
                return create(triple, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                int i;
                int i2;
                Object prevValue$iv;
                Object nextValue$iv;
                Triple triple = (Triple) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i3 = this.label;
                ResultKt.throwOnFailure($result);
                List saved = (List) triple.component1();
                Set watchedIdsForAccount = (Set) triple.component2();
                SessionState session = (SessionState) triple.component3();
                SessionState.LoggedIn loggedIn = session instanceof SessionState.LoggedIn ? (SessionState.LoggedIn) session : null;
                User user = loggedIn != null ? loggedIn.getUser() : null;
                User account = user;
                List listEmptyList = (user == null || account.isPremium() <= 0) ? CollectionsKt.emptyList() : saved;
                List<DownloadedEpisode> downloads = listEmptyList;
                List $this$count$iv = listEmptyList;
                if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                    i = 0;
                } else {
                    int count$iv = 0;
                    Iterator it = $this$count$iv.iterator();
                    while (it.hasNext()) {
                        if (((DownloadedEpisode) it.next()).getDownloadStatus() == DownloadStatus.COMPLETED) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    i = count$iv;
                }
                int completed = i;
                List<DownloadedEpisode> $this$count$iv2 = downloads;
                if (($this$count$iv2 instanceof Collection) && $this$count$iv2.isEmpty()) {
                    i2 = 0;
                } else {
                    int count$iv2 = 0;
                    for (DownloadedEpisode it2 : $this$count$iv2) {
                        if (it2.getDownloadStatus() == DownloadStatus.DOWNLOADING || it2.getDownloadStatus() == DownloadStatus.QUEUED || it2.getDownloadStatus() == DownloadStatus.PENDING) {
                            count$iv2++;
                            if (count$iv2 < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    i2 = count$iv2;
                }
                int active = i2;
                long totalBytes = 0;
                for (DownloadedEpisode download : downloads) {
                    totalBytes += download.getDownloadStatus() == DownloadStatus.COMPLETED ? download.getTotalBytes() : download.getDownloadedBytes();
                }
                long totalBytes2 = totalBytes;
                List $this$filterTo$iv$iv = downloads;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    DownloadedEpisode download2 = (DownloadedEpisode) element$iv$iv;
                    if (download2.getDownloadStatus() == DownloadStatus.COMPLETED && watchedIdsForAccount.contains(download2.getId())) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable<DownloadedEpisode> watchedDownloads = (List) destination$iv$iv;
                Iterable $this$mapTo$iv = watchedDownloads;
                Collection destination$iv = (Set) new LinkedHashSet();
                for (Object item$iv : $this$mapTo$iv) {
                    DownloadedEpisode p0 = (DownloadedEpisode) item$iv;
                    destination$iv.add(p0.getId());
                }
                Set watchedIds = (Set) destination$iv;
                long totalBytes3 = 0;
                for (DownloadedEpisode p1 : watchedDownloads) {
                    totalBytes3 += p1.getTotalBytes();
                }
                long watchedBytes = totalBytes3;
                MutableStateFlow $this$update$iv = this.this$0._uiState;
                DownloadsViewModel downloadsViewModel = this.this$0;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    DownloadsUiState it3 = (DownloadsUiState) prevValue$iv;
                    List filtered = DownloadsViewModel.access$filterBy(downloadsViewModel, downloads, it3.getSelectedFilter());
                    List $this$mapTo$iv2 = downloads;
                    Collection destination$iv2 = (Set) new LinkedHashSet();
                    for (Object item$iv2 : $this$mapTo$iv2) {
                        DownloadedEpisode p2 = (DownloadedEpisode) item$iv2;
                        destination$iv2.add(p2.getId());
                    }
                    Set availableIds = (Set) destination$iv2;
                    nextValue$iv = DownloadsUiState.copy$default$2a9c1191(it3, session instanceof SessionState.Loading, account != null && account.isPremium() <= 0, downloads, downloadsViewModel.toDownloadGroups(filtered), null, completed, active, totalBytes2, null, watchedIds, watchedBytes, null, null, false, CollectionsKt.intersect(it3.getSelectedDownloadIds(), availableIds), false, false, null, false, 506128);
                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((Triple) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object refreshAvailableDiskSpace(Continuation<? super Unit> continuation) {
        C03811 c03811;
        Object availableDiskSpaceBytes;
        Object prevValue$iv;
        Object nextValue$iv;
        if (continuation instanceof C03811) {
            C03811 c03812 = (C03811) continuation;
            c03811 = c03812;
            if ((c03812.label & Integer.MIN_VALUE) != 0) {
                c03811.label -= Integer.MIN_VALUE;
            } else {
                c03811 = new C03811(continuation);
            }
        } else {
            c03811 = new C03811(continuation);
        }
        Object $result = c03811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c03811.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                DownloadRepository downloadRepository = this.downloadRepository;
                C03811 c03813 = c03811;
                c03813.label = 1;
                availableDiskSpaceBytes = downloadRepository.getAvailableDiskSpaceBytes(c03813);
                if (availableDiskSpaceBytes == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                availableDiskSpaceBytes = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Long freeBytes = (Long) ((((Number) availableDiskSpaceBytes).longValue() > 0L ? 1 : (((Number) availableDiskSpaceBytes).longValue() == 0L ? 0 : -1)) >= 0 ? availableDiskSpaceBytes : null);
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = DownloadsUiState.copy$default$2a9c1191((DownloadsUiState) prevValue$iv, false, false, null, null, null, 0, 0, 0L, freeBytes, null, 0L, null, null, false, null, false, false, null, false, 524031);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$observeEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$observeEvents$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DownloadsViewModel.kt", l = {416}, nl = {417}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$collectLatest$iv", "action$iv"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$observeEvents$1", v = 2)
    @SourceDebugExtension({"SMAP\nDownloadsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$observeEvents$1\n+ 2 Collect.kt\nkotlinx/coroutines/flow/FlowKt__CollectKt\n*L\n1#1,415:1\n129#2,2:416\n*S KotlinDebug\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$observeEvents$1\n*L\n116#1:416,2\n*E\n"})
    static final class C03771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private int label;

        C03771(Continuation<? super C03771> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DownloadsViewModel.this.new C03771(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$observeEvents$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: DownloadsViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$observeEvents$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadEvent;"})
        @DebugMetadata(f = "DownloadsViewModel.kt", l = {120, 122}, nl = {122, 124}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"event", "event"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$observeEvents$1$1", v = 2)
        @SourceDebugExtension({"SMAP\nDownloadsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$observeEvents$1$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,415:1\n230#2,5:416\n230#2,5:421\n230#2,5:426\n*S KotlinDebug\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$observeEvents$1$1\n*L\n119#1:416,5\n124#1:421,5\n131#1:426,5\n*E\n"})
        static final class C00201 extends SuspendLambda implements Function2<DownloadEvent, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ DownloadsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00201(DownloadsViewModel $receiver, Continuation<? super C00201> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00201 = new C00201(this.this$0, continuation);
                c00201.L$0 = value;
                return c00201;
            }

            private Object invoke(DownloadEvent p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
                Object prevValue$iv;
                Object nextValue$iv;
                Object prevValue$iv2;
                Object nextValue$iv2;
                Object prevValue$iv3;
                Object nextValue$iv3;
                DownloadEvent event = (DownloadEvent) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), DownloadEvent.LowDiskSpace.class, DownloadEvent.DownloadCompleted.class, DownloadEvent.DownloadFailed.class, DownloadEvent.NetworkError.class).dynamicInvoker().invoke(event, 0) /* invoke-custom */) {
                            case 0:
                                MutableStateFlow $this$update$iv = this.this$0._uiState;
                                do {
                                    prevValue$iv3 = $this$update$iv.getValue();
                                    nextValue$iv3 = DownloadsUiState.copy$default$2a9c1191((DownloadsUiState) prevValue$iv3, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, null, true, 262143);
                                } while (!$this$update$iv.compareAndSet(prevValue$iv3, nextValue$iv3));
                                this.L$0 = SpillingKt.nullOutSpilledVariable(event);
                                this.label = 1;
                                if (this.this$0.refreshAvailableDiskSpace((Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            case 1:
                                this.L$0 = SpillingKt.nullOutSpilledVariable(event);
                                this.label = 2;
                                if (this.this$0.refreshAvailableDiskSpace((Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            case 2:
                                MutableStateFlow $this$update$iv2 = this.this$0._uiState;
                                do {
                                    prevValue$iv2 = $this$update$iv2.getValue();
                                    nextValue$iv2 = DownloadsUiState.copy$default$2a9c1191((DownloadsUiState) prevValue$iv2, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, TechnicalErrorPolicyKt.sanitizeDownloadErrorMessage(((DownloadEvent.DownloadFailed) event).getReason()), false, 393215);
                                } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                                break;
                            case 3:
                                MutableStateFlow $this$update$iv3 = this.this$0._uiState;
                                do {
                                    prevValue$iv = $this$update$iv3.getValue();
                                    nextValue$iv = DownloadsUiState.copy$default$2a9c1191((DownloadsUiState) prevValue$iv, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, TechnicalErrorPolicyKt.sanitizeDownloadErrorMessage(((DownloadEvent.NetworkError) event).getMessage()), false, 393215);
                                } while (!$this$update$iv3.compareAndSet(prevValue$iv, nextValue$iv));
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((DownloadEvent) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow downloadEvents = DownloadsViewModel.this.downloadRepository.getDownloadEvents();
                    Function2 action$iv = new C00201(DownloadsViewModel.this, null);
                    Intrinsics.checkNotNull(downloadEvents, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.FlowKt__CollectKt.collectLatest>");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(downloadEvents);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(action$iv);
                    this.label = 1;
                    if (FlowKt.collectLatest(downloadEvents, action$iv, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new IllegalStateException("SharedFlow never completes, this call should never return.");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void observeEvents() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03771(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$onPauseDownload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$onPauseDownload$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DownloadsViewModel.kt", l = {144}, nl = {145}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$onPauseDownload$1", v = 2)
    static final class C03791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $downloadId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03791(String $downloadId, Continuation<? super C03791> continuation) {
            super(2, continuation);
            this.$downloadId = $downloadId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DownloadsViewModel.this.new C03791(this.$downloadId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DownloadsViewModel.this.pauseDownload.m672invokegIAlus(this.$downloadId, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void onPauseDownload(String downloadId) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03791(downloadId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$onResumeDownload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$onResumeDownload$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DownloadsViewModel.kt", l = {150}, nl = {151}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$onResumeDownload$1", v = 2)
    static final class C03801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $downloadId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03801(String $downloadId, Continuation<? super C03801> continuation) {
            super(2, continuation);
            this.$downloadId = $downloadId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DownloadsViewModel.this.new C03801(this.$downloadId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DownloadsViewModel.this.resumeDownload.m676invokegIAlus(this.$downloadId, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    ((Result) $result).unbox-impl();
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void onResumeDownload(String downloadId) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03801(downloadId, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$onDeleteDownload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$onDeleteDownload$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DownloadsViewModel.kt", l = {156, 159}, nl = {157, 160}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$onDeleteDownload$1", v = 2)
    @SourceDebugExtension({"SMAP\nDownloadsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$onDeleteDownload$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,415:1\n230#2,5:416\n*S KotlinDebug\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$onDeleteDownload$1\n*L\n157#1:416,5\n*E\n"})
    static final class C03781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ String $downloadId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03781(String $downloadId, Continuation<? super C03781> continuation) {
            super(2, continuation);
            this.$downloadId = $downloadId;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return DownloadsViewModel.this.new C03781(this.$downloadId, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0061  */
        /* JADX WARN: Code duplicated, block: B:18:0x00bc  */
        public final Object invokeSuspend(Object $result) {
            Object objM664invokegIAlus;
            DownloadsViewModel downloadsViewModel;
            Throwable error;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objM664invokegIAlus = DownloadsViewModel.this.deleteDownload.m664invokegIAlus(this.$downloadId, (Continuation) this);
                    if (objM664invokegIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Object $result2 = objM664invokegIAlus;
                    downloadsViewModel = DownloadsViewModel.this;
                    error = Result.exceptionOrNull-impl($result2);
                    if (error != null) {
                        $this$update$iv = downloadsViewModel._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = DownloadsUiState.copy$default$2a9c1191((DownloadsUiState) prevValue$iv, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, TechnicalErrorPolicyKt.sanitizeDownloadErrorMessage(error.getMessage()), false, 393215);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    }
                    this.label = 2;
                    if (DownloadsViewModel.this.refreshAvailableDiskSpace((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objM664invokegIAlus = ((Result) $result).unbox-impl();
                    Object $result3 = objM664invokegIAlus;
                    downloadsViewModel = DownloadsViewModel.this;
                    error = Result.exceptionOrNull-impl($result3);
                    if (error != null) {
                        $this$update$iv = downloadsViewModel._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = DownloadsUiState.copy$default$2a9c1191((DownloadsUiState) prevValue$iv, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, TechnicalErrorPolicyKt.sanitizeDownloadErrorMessage(error.getMessage()), false, 393215);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    }
                    this.label = 2;
                    if (DownloadsViewModel.this.refreshAvailableDiskSpace((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void onDeleteDownload(String downloadId) {
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C03781(downloadId, null), 3, (Object) null);
    }

    public final void enterSelectionMode() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = DownloadsUiState.copy$default$2a9c1191((DownloadsUiState) prevValue$iv, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, true, null, false, false, null, false, 516095);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void selectAllDownloads() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            DownloadsUiState state = (DownloadsUiState) prevValue$iv;
            Iterable $this$mapTo$iv = state.getDownloads();
            Collection destination$iv = (Set) new LinkedHashSet();
            for (Object item$iv : $this$mapTo$iv) {
                DownloadedEpisode p0 = (DownloadedEpisode) item$iv;
                destination$iv.add(p0.getId());
            }
            nextValue$iv = DownloadsUiState.copy$default$2a9c1191(state, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, true, (Set) destination$iv, false, false, null, false, 499711);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void selectWatchedDownloads() {
        Object prevValue$iv;
        Object objCopy$default$2a9c1191;
        Object nextValue$iv;
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            DownloadsUiState state = (DownloadsUiState) prevValue$iv;
            if (state.getWatchedDownloadIds().isEmpty()) {
                objCopy$default$2a9c1191 = state;
            } else {
                objCopy$default$2a9c1191 = DownloadsUiState.copy$default$2a9c1191(state, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, true, state.getWatchedDownloadIds(), false, false, null, false, 499711);
            }
            nextValue$iv = objCopy$default$2a9c1191;
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void exitSelectionMode() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = DownloadsUiState.copy$default$2a9c1191((DownloadsUiState) prevValue$iv, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, SetsKt.emptySet(), false, false, null, false, 466943);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void toggleDownloadSelection(String downloadId) {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            DownloadsUiState state = (DownloadsUiState) prevValue$iv;
            nextValue$iv = DownloadsUiState.copy$default$2a9c1191(state, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, true, toggle(state.getSelectedDownloadIds(), downloadId), false, false, null, false, 499711);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a4  */
    public final void toggleAnimeSelection(int animeId) {
        Object prevValue$iv;
        boolean z;
        Object nextValue$iv;
        boolean z2;
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            DownloadsUiState state = (DownloadsUiState) prevValue$iv;
            Iterable animeDownloadIds = SequencesKt.toSet(SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(state.getDownloads()), (v1) -> {
                return toggleAnimeSelection$lambda$0$0(r1, v1);
            }), new PropertyReference1Impl() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$toggleAnimeSelection$1$animeDownloadIds$2
                public final Object get(Object receiver0) {
                    return ((DownloadedEpisode) receiver0).getId();
                }
            }));
            if (!((Collection) animeDownloadIds).isEmpty()) {
                Iterable $this$all$iv = animeDownloadIds;
                Set<String> selectedDownloadIds = state.getSelectedDownloadIds();
                if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                    Iterator it = $this$all$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String p0 = (String) it.next();
                            if (!selectedDownloadIds.contains(p0)) {
                                z2 = false;
                                break;
                            }
                        } else {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = true;
                    break;
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            boolean allSelected = z;
            nextValue$iv = DownloadsUiState.copy$default$2a9c1191(state, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, true, allSelected ? SetsKt.minus(state.getSelectedDownloadIds(), animeDownloadIds) : SetsKt.plus(state.getSelectedDownloadIds(), animeDownloadIds), false, false, null, false, 499711);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    private static final boolean toggleAnimeSelection$lambda$0$0(int $animeId, DownloadedEpisode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getAnimeId() == $animeId;
    }

    public final void requestDeleteSelected() {
        Object prevValue$iv;
        Object objCopy$default$2a9c1191;
        Object nextValue$iv;
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            DownloadsUiState state = (DownloadsUiState) prevValue$iv;
            if (state.getSelectedDownloadIds().isEmpty()) {
                objCopy$default$2a9c1191 = state;
            } else {
                objCopy$default$2a9c1191 = DownloadsUiState.copy$default$2a9c1191(state, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, true, false, null, false, 491519);
            }
            nextValue$iv = objCopy$default$2a9c1191;
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void dismissDeleteSelectionConfirmation() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = DownloadsUiState.copy$default$2a9c1191((DownloadsUiState) prevValue$iv, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, null, false, 491519);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void confirmDeleteSelected() {
        Object prevValue$iv;
        Object nextValue$iv;
        Set<String> selectedDownloadIds = ((DownloadsUiState) this._uiState.getValue()).getSelectedDownloadIds();
        if (selectedDownloadIds.isEmpty()) {
            return;
        }
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = DownloadsUiState.copy$default$2a9c1191((DownloadsUiState) prevValue$iv, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, true, null, false, 425983);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(selectedDownloadIds, this, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$confirmDeleteSelected$2, reason: invalid class name */
    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$confirmDeleteSelected$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "DownloadsViewModel.kt", l = {253, 254}, nl = {418, 420}, i = {0, 0, 0, 0, 1}, s = {"L$0", "L$3", "L$4", "I$0", "I$0"}, n = {"$this$count$iv", "element$iv", "downloadId", "count$iv", "failedCount"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$confirmDeleteSelected$2", v = 2)
    @SourceDebugExtension({"SMAP\nDownloadsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$confirmDeleteSelected$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,415:1\n2118#2,4:416\n1#3:420\n230#4,5:421\n*S KotlinDebug\n*F\n+ 1 DownloadsViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$confirmDeleteSelected$2\n*L\n253#1:416,4\n255#1:421,5\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private DownloadsViewModel L$1$5f790d9c;
        private Object L$2;
        private Object L$3;
        private Object L$4;
        private int I$0;
        private int label;
        private /* synthetic */ Set<String> $ids;
        private /* synthetic */ DownloadsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Set<String> set, DownloadsViewModel $receiver, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ids = set;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass2(this.$ids, this.this$0, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0062  */
        /* JADX WARN: Code duplicated, block: B:14:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:19:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:21:0x00fa  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00ef -> B:10:0x0058). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00f7 -> B:10:0x0058). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00fa -> B:10:0x0058). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 467
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void dismissError() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = DownloadsUiState.copy$default$2a9c1191((DownloadsUiState) prevValue$iv, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, null, false, 393215);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void dismissLowSpaceWarning() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = DownloadsUiState.copy$default$2a9c1191((DownloadsUiState) prevValue$iv, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, null, false, 262143);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void selectFilter(DownloadFilter filter) {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(filter, "filter");
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            DownloadsUiState it = (DownloadsUiState) prevValue$iv;
            nextValue$iv = DownloadsUiState.copy$default$2a9c1191(it, false, false, null, toDownloadGroups(filterBy(it.getDownloads(), filter)), filter, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, null, false, 524263);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void toggleAnimeGroup(int animeId) {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            DownloadsUiState state = (DownloadsUiState) prevValue$iv;
            nextValue$iv = DownloadsUiState.copy$default$2a9c1191(state, false, false, null, null, null, 0, 0, 0L, null, null, 0L, toggle(state.getCollapsedAnimeIds(), Integer.valueOf(animeId)), null, false, null, false, false, null, false, 522239);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void toggleLanguageGroup(int animeId, int language) {
        Object prevValue$iv;
        Object nextValue$iv;
        DownloadLanguageKey key = new DownloadLanguageKey(animeId, language);
        MutableStateFlow<DownloadsUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            DownloadsUiState state = (DownloadsUiState) prevValue$iv;
            nextValue$iv = DownloadsUiState.copy$default$2a9c1191(state, false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, toggle(state.getCollapsedLanguageKeys(), key), false, null, false, false, null, false, 520191);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$DownloadFilter[], still in use, count: 1, list:
  (r0v7 com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$DownloadFilter[]) from 0x008c: INVOKE (r0v7 com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$DownloadFilter[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "ALL", "ACTIVE", "QUEUED", "PAUSED", "COMPLETED", "FAILED", "KawaiiAnimesKMP:composeApp"})
    public static final class DownloadFilter {
        ALL("Todas"),
        ACTIVE("Descargando"),
        QUEUED("En cola"),
        PAUSED("Pausadas"),
        COMPLETED("Completadas"),
        FAILED("Fallidas");

        private final String label;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new DownloadFilter[]{ALL, ACTIVE, QUEUED, PAUSED, COMPLETED, FAILED});

        public static DownloadFilter[] values() {
            return (DownloadFilter[]) $VALUES.clone();
        }

        public static DownloadFilter valueOf(String value) {
            return (DownloadFilter) Enum.valueOf(DownloadFilter.class, value);
        }

        public static EnumEntries<DownloadFilter> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ DownloadFilter[] $values() {
            return new DownloadFilter[]{ALL, ACTIVE, QUEUED, PAUSED, COMPLETED, FAILED};
        }

        private DownloadFilter(String label) {
            super($enum$name, $enum$ordinal);
            this.label = label;
        }

        public final String getLabel() {
            return this.label;
        }

        static {
        }
    }

    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadLanguageGroup.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010Ê\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001a"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadLanguageGroup;", "", "language", "", "languageName", "", "episodes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "getLanguage", "()I", "getLanguageName", "()Ljava/lang/String;", "getEpisodes", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class DownloadLanguageGroup {
        private final int language;
        private final String languageName;
        private final List<DownloadedEpisode> episodes;

        @JvmField
        private static int $stable;

        private int component1() {
            return this.language;
        }

        private String component2() {
            return this.languageName;
        }

        private List<DownloadedEpisode> component3() {
            return this.episodes;
        }

        private static DownloadLanguageGroup copy(int language, String languageName, List<DownloadedEpisode> episodes) {
            Intrinsics.checkNotNullParameter(languageName, "languageName");
            Intrinsics.checkNotNullParameter(episodes, "episodes");
            return new DownloadLanguageGroup(language, languageName, episodes);
        }

        public final String toString() {
            return "DownloadLanguageGroup(language=" + this.language + ", languageName=" + this.languageName + ", episodes=" + this.episodes + ")";
        }

        public final int hashCode() {
            return (((Integer.hashCode(this.language) * 31) + this.languageName.hashCode()) * 31) + this.episodes.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadLanguageGroup)) {
                return false;
            }
            DownloadLanguageGroup downloadLanguageGroup = (DownloadLanguageGroup) other;
            return this.language == downloadLanguageGroup.language && Intrinsics.areEqual(this.languageName, downloadLanguageGroup.languageName) && Intrinsics.areEqual(this.episodes, downloadLanguageGroup.episodes);
        }

        public DownloadLanguageGroup(int language, String languageName, List<DownloadedEpisode> list) {
            Intrinsics.checkNotNullParameter(languageName, "languageName");
            Intrinsics.checkNotNullParameter(list, "episodes");
            this.language = language;
            this.languageName = languageName;
            this.episodes = list;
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

        private static /* synthetic */ DownloadLanguageGroup copy$default$4f7c1ce0(DownloadLanguageGroup downloadLanguageGroup, int i, String str, List list, int i2) {
            if ((i2 & 1) != 0) {
                i = downloadLanguageGroup.language;
            }
            if ((i2 & 2) != 0) {
                str = downloadLanguageGroup.languageName;
            }
            if ((i2 & 4) != 0) {
                list = downloadLanguageGroup.episodes;
            }
            String str2 = str;
            List list2 = list;
            Intrinsics.checkNotNullParameter(str2, "languageName");
            Intrinsics.checkNotNullParameter(list2, "episodes");
            return new DownloadLanguageGroup(i, str2, list2);
        }
    }

    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadAnimeGroup.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadAnimeGroup;", "", "animeId", "", "animeName", "", "animePoster", "languages", "", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadLanguageGroup;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAnimeId", "()I", "getAnimeName", "()Ljava/lang/String;", "getAnimePoster", "getLanguages", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class DownloadAnimeGroup {
        private final int animeId;
        private final String animeName;
        private final String animePoster;
        private final List<DownloadLanguageGroup> languages;

        @JvmField
        private static int $stable;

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

        private static DownloadAnimeGroup copy(int animeId, String animeName, String animePoster, List<DownloadLanguageGroup> languages) {
            Intrinsics.checkNotNullParameter(animeName, "animeName");
            Intrinsics.checkNotNullParameter(languages, "languages");
            return new DownloadAnimeGroup(animeId, animeName, animePoster, languages);
        }

        public final String toString() {
            return "DownloadAnimeGroup(animeId=" + this.animeId + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", languages=" + this.languages + ")";
        }

        public final int hashCode() {
            return (((((Integer.hashCode(this.animeId) * 31) + this.animeName.hashCode()) * 31) + (this.animePoster == null ? 0 : this.animePoster.hashCode())) * 31) + this.languages.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadAnimeGroup)) {
                return false;
            }
            DownloadAnimeGroup downloadAnimeGroup = (DownloadAnimeGroup) other;
            return this.animeId == downloadAnimeGroup.animeId && Intrinsics.areEqual(this.animeName, downloadAnimeGroup.animeName) && Intrinsics.areEqual(this.animePoster, downloadAnimeGroup.animePoster) && Intrinsics.areEqual(this.languages, downloadAnimeGroup.languages);
        }

        public DownloadAnimeGroup(int animeId, String animeName, String animePoster, List<DownloadLanguageGroup> list) {
            Intrinsics.checkNotNullParameter(animeName, "animeName");
            Intrinsics.checkNotNullParameter(list, "languages");
            this.animeId = animeId;
            this.animeName = animeName;
            this.animePoster = animePoster;
            this.languages = list;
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

        private static /* synthetic */ DownloadAnimeGroup copy$default$675a4228(DownloadAnimeGroup downloadAnimeGroup, int i, String str, String str2, List list, int i2) {
            if ((i2 & 1) != 0) {
                i = downloadAnimeGroup.animeId;
            }
            if ((i2 & 2) != 0) {
                str = downloadAnimeGroup.animeName;
            }
            if ((i2 & 4) != 0) {
                str2 = downloadAnimeGroup.animePoster;
            }
            if ((i2 & 8) != 0) {
                list = downloadAnimeGroup.languages;
            }
            String str3 = str;
            List list2 = list;
            Intrinsics.checkNotNullParameter(str3, "animeName");
            Intrinsics.checkNotNullParameter(list2, "languages");
            return new DownloadAnimeGroup(i, str3, str2, list2);
        }
    }

    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadLanguageKey.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0013"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadLanguageKey;", "", "animeId", "", "language", "<init>", "(II)V", "getAnimeId", "()I", "getLanguage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class DownloadLanguageKey {
        private final int animeId;
        private final int language;

        @JvmField
        private static int $stable;

        private int component1() {
            return this.animeId;
        }

        private int component2() {
            return this.language;
        }

        private static DownloadLanguageKey copy(int animeId, int language) {
            return new DownloadLanguageKey(animeId, language);
        }

        public final String toString() {
            return "DownloadLanguageKey(animeId=" + this.animeId + ", language=" + this.language + ")";
        }

        public final int hashCode() {
            return (Integer.hashCode(this.animeId) * 31) + Integer.hashCode(this.language);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadLanguageKey)) {
                return false;
            }
            DownloadLanguageKey downloadLanguageKey = (DownloadLanguageKey) other;
            return this.animeId == downloadLanguageKey.animeId && this.language == downloadLanguageKey.language;
        }

        public DownloadLanguageKey(int animeId, int language) {
            this.animeId = animeId;
            this.language = language;
        }

        private int getAnimeId() {
            return this.animeId;
        }

        private int getLanguage() {
            return this.language;
        }

        private static /* synthetic */ DownloadLanguageKey copy$default$1d2d570e(DownloadLanguageKey downloadLanguageKey, int i, int i2, int i3) {
            if ((i3 & 1) != 0) {
                i = downloadLanguageKey.animeId;
            }
            if ((i3 & 2) != 0) {
                i2 = downloadLanguageKey.language;
            }
            return new DownloadLanguageKey(i, i2);
        }
    }

    /* JADX INFO: compiled from: DownloadsViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadsUiState.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bí\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0013\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010 J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003J\t\u0010>\u001a\u00020\u000bHÆ\u0003J\t\u0010?\u001a\u00020\rHÆ\u0003J\t\u0010@\u001a\u00020\rHÆ\u0003J\t\u0010A\u001a\u00020\u0010HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010.J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J\t\u0010D\u001a\u00020\u0010HÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\r0\u0013HÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003Jô\u0001\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00102\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u00032\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u001e\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010NJ\u0014\u0010O\u001a\u00020\u00032\b\u0010P\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010Q\u001a\u00020\rHÖ\u0081\u0004J\n\u0010R\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010!R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0015\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b2\u0010,R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0013¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\b\n\u0000\u001a\u0004\b4\u00101R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010!R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b5\u00101R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010!R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010!Ê\u0001\f\bT\u0012\b\bU\u0012\u0004\b\u0003\u0010\u0002¨\u0006S"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadsUiState;", "", "isLoading", "", "showVipNotice", "downloads", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "groups", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadAnimeGroup;", "selectedFilter", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "completedCount", "", "activeCount", "totalUsedBytes", "", "availableFreeBytes", "watchedDownloadIds", "", "", "watchedDownloadsBytes", "collapsedAnimeIds", "collapsedLanguageKeys", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadLanguageKey;", "isSelectionMode", "selectedDownloadIds", "showDeleteSelectionConfirmation", "isDeletingSelection", "errorMessage", "showLowSpaceWarning", "<init>", "(ZZLjava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;IIJLjava/lang/Long;Ljava/util/Set;JLjava/util/Set;Ljava/util/Set;ZLjava/util/Set;ZZLjava/lang/String;Z)V", "()Z", "getShowVipNotice", "getDownloads", "()Ljava/util/List;", "getGroups", "getSelectedFilter", "()Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "getCompletedCount", "()I", "getActiveCount", "getTotalUsedBytes", "()J", "getAvailableFreeBytes", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getWatchedDownloadIds", "()Ljava/util/Set;", "getWatchedDownloadsBytes", "getCollapsedAnimeIds", "getCollapsedLanguageKeys", "getSelectedDownloadIds", "getShowDeleteSelectionConfirmation", "getErrorMessage", "()Ljava/lang/String;", "getShowLowSpaceWarning", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(ZZLjava/util/List;Ljava/util/List;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;IIJLjava/lang/Long;Ljava/util/Set;JLjava/util/Set;Ljava/util/Set;ZLjava/util/Set;ZZLjava/lang/String;Z)Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadsUiState;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final /* data */ class DownloadsUiState {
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

        private static DownloadsUiState copy(boolean isLoading, boolean showVipNotice, List<DownloadedEpisode> downloads, List<DownloadAnimeGroup> groups, DownloadFilter selectedFilter, int completedCount, int activeCount, long totalUsedBytes, Long availableFreeBytes, Set<String> watchedDownloadIds, long watchedDownloadsBytes, Set<Integer> collapsedAnimeIds, Set<DownloadLanguageKey> collapsedLanguageKeys, boolean isSelectionMode, Set<String> selectedDownloadIds, boolean showDeleteSelectionConfirmation, boolean isDeletingSelection, String errorMessage, boolean showLowSpaceWarning) {
            Intrinsics.checkNotNullParameter(downloads, "downloads");
            Intrinsics.checkNotNullParameter(groups, "groups");
            Intrinsics.checkNotNullParameter(selectedFilter, "selectedFilter");
            Intrinsics.checkNotNullParameter(watchedDownloadIds, "watchedDownloadIds");
            Intrinsics.checkNotNullParameter(collapsedAnimeIds, "collapsedAnimeIds");
            Intrinsics.checkNotNullParameter(collapsedLanguageKeys, "collapsedLanguageKeys");
            Intrinsics.checkNotNullParameter(selectedDownloadIds, "selectedDownloadIds");
            return new DownloadsUiState(isLoading, showVipNotice, downloads, groups, selectedFilter, completedCount, activeCount, totalUsedBytes, availableFreeBytes, watchedDownloadIds, watchedDownloadsBytes, collapsedAnimeIds, collapsedLanguageKeys, isSelectionMode, selectedDownloadIds, showDeleteSelectionConfirmation, isDeletingSelection, errorMessage, showLowSpaceWarning);
        }

        public final String toString() {
            boolean z = this.isLoading;
            boolean z2 = this.showVipNotice;
            List<DownloadedEpisode> list = this.downloads;
            List<DownloadAnimeGroup> list2 = this.groups;
            DownloadFilter downloadFilter = this.selectedFilter;
            int i = this.completedCount;
            int i2 = this.activeCount;
            long j = this.totalUsedBytes;
            Long l = this.availableFreeBytes;
            Set<String> set = this.watchedDownloadIds;
            long j2 = this.watchedDownloadsBytes;
            Set<Integer> set2 = this.collapsedAnimeIds;
            Set<DownloadLanguageKey> set3 = this.collapsedLanguageKeys;
            boolean z3 = this.isSelectionMode;
            Set<String> set4 = this.selectedDownloadIds;
            boolean z4 = this.showDeleteSelectionConfirmation;
            boolean z5 = this.isDeletingSelection;
            String str = this.errorMessage;
            boolean z6 = this.showLowSpaceWarning;
            return "DownloadsUiState(isLoading=" + z + ", showVipNotice=" + z2 + ", downloads=" + list + ", groups=" + list2 + ", selectedFilter=" + downloadFilter + ", completedCount=" + i + ", activeCount=" + i2 + ", totalUsedBytes=" + j + ", availableFreeBytes=" + z + ", watchedDownloadIds=" + l + ", watchedDownloadsBytes=" + set + ", collapsedAnimeIds=" + j2 + ", collapsedLanguageKeys=" + z + ", isSelectionMode=" + set2 + ", selectedDownloadIds=" + set3 + ", showDeleteSelectionConfirmation=" + z3 + ", isDeletingSelection=" + set4 + ", errorMessage=" + z4 + ", showLowSpaceWarning=" + z5 + ")";
        }

        public final int hashCode() {
            return (((((((((((((((((((((((((((((((((((Boolean.hashCode(this.isLoading) * 31) + Boolean.hashCode(this.showVipNotice)) * 31) + this.downloads.hashCode()) * 31) + this.groups.hashCode()) * 31) + this.selectedFilter.hashCode()) * 31) + Integer.hashCode(this.completedCount)) * 31) + Integer.hashCode(this.activeCount)) * 31) + Long.hashCode(this.totalUsedBytes)) * 31) + (this.availableFreeBytes == null ? 0 : this.availableFreeBytes.hashCode())) * 31) + this.watchedDownloadIds.hashCode()) * 31) + Long.hashCode(this.watchedDownloadsBytes)) * 31) + this.collapsedAnimeIds.hashCode()) * 31) + this.collapsedLanguageKeys.hashCode()) * 31) + Boolean.hashCode(this.isSelectionMode)) * 31) + this.selectedDownloadIds.hashCode()) * 31) + Boolean.hashCode(this.showDeleteSelectionConfirmation)) * 31) + Boolean.hashCode(this.isDeletingSelection)) * 31) + (this.errorMessage == null ? 0 : this.errorMessage.hashCode())) * 31) + Boolean.hashCode(this.showLowSpaceWarning);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DownloadsUiState)) {
                return false;
            }
            DownloadsUiState downloadsUiState = (DownloadsUiState) other;
            return this.isLoading == downloadsUiState.isLoading && this.showVipNotice == downloadsUiState.showVipNotice && Intrinsics.areEqual(this.downloads, downloadsUiState.downloads) && Intrinsics.areEqual(this.groups, downloadsUiState.groups) && this.selectedFilter == downloadsUiState.selectedFilter && this.completedCount == downloadsUiState.completedCount && this.activeCount == downloadsUiState.activeCount && this.totalUsedBytes == downloadsUiState.totalUsedBytes && Intrinsics.areEqual(this.availableFreeBytes, downloadsUiState.availableFreeBytes) && Intrinsics.areEqual(this.watchedDownloadIds, downloadsUiState.watchedDownloadIds) && this.watchedDownloadsBytes == downloadsUiState.watchedDownloadsBytes && Intrinsics.areEqual(this.collapsedAnimeIds, downloadsUiState.collapsedAnimeIds) && Intrinsics.areEqual(this.collapsedLanguageKeys, downloadsUiState.collapsedLanguageKeys) && this.isSelectionMode == downloadsUiState.isSelectionMode && Intrinsics.areEqual(this.selectedDownloadIds, downloadsUiState.selectedDownloadIds) && this.showDeleteSelectionConfirmation == downloadsUiState.showDeleteSelectionConfirmation && this.isDeletingSelection == downloadsUiState.isDeletingSelection && Intrinsics.areEqual(this.errorMessage, downloadsUiState.errorMessage) && this.showLowSpaceWarning == downloadsUiState.showLowSpaceWarning;
        }

        public DownloadsUiState() {
            this(false, false, null, null, null, 0, 0, 0L, null, null, 0L, null, null, false, null, false, false, null, false, 524287);
        }

        private DownloadsUiState(boolean isLoading, boolean showVipNotice, List<DownloadedEpisode> list, List<DownloadAnimeGroup> list2, DownloadFilter selectedFilter, int completedCount, int activeCount, long totalUsedBytes, Long availableFreeBytes, Set<String> set, long watchedDownloadsBytes, Set<Integer> set2, Set<DownloadLanguageKey> set3, boolean isSelectionMode, Set<String> set4, boolean showDeleteSelectionConfirmation, boolean isDeletingSelection, String errorMessage, boolean showLowSpaceWarning) {
            Intrinsics.checkNotNullParameter(list, "downloads");
            Intrinsics.checkNotNullParameter(list2, "groups");
            Intrinsics.checkNotNullParameter(selectedFilter, "selectedFilter");
            Intrinsics.checkNotNullParameter(set, "watchedDownloadIds");
            Intrinsics.checkNotNullParameter(set2, "collapsedAnimeIds");
            Intrinsics.checkNotNullParameter(set3, "collapsedLanguageKeys");
            Intrinsics.checkNotNullParameter(set4, "selectedDownloadIds");
            this.isLoading = isLoading;
            this.showVipNotice = showVipNotice;
            this.downloads = list;
            this.groups = list2;
            this.selectedFilter = selectedFilter;
            this.completedCount = completedCount;
            this.activeCount = activeCount;
            this.totalUsedBytes = totalUsedBytes;
            this.availableFreeBytes = availableFreeBytes;
            this.watchedDownloadIds = set;
            this.watchedDownloadsBytes = watchedDownloadsBytes;
            this.collapsedAnimeIds = set2;
            this.collapsedLanguageKeys = set3;
            this.isSelectionMode = isSelectionMode;
            this.selectedDownloadIds = set4;
            this.showDeleteSelectionConfirmation = showDeleteSelectionConfirmation;
            this.isDeletingSelection = isDeletingSelection;
            this.errorMessage = errorMessage;
            this.showLowSpaceWarning = showLowSpaceWarning;
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        public final boolean getShowVipNotice() {
            return this.showVipNotice;
        }

        public /* synthetic */ DownloadsUiState(boolean z, boolean z2, List list, List list2, DownloadFilter downloadFilter, int i, int i2, long j, Long l, Set set, long j2, Set set2, Set set3, boolean z3, Set set4, boolean z4, boolean z5, String str, boolean z6, int i3) {
            this(true, false, CollectionsKt.emptyList(), CollectionsKt.emptyList(), DownloadFilter.ALL, 0, 0, 0L, null, SetsKt.emptySet(), 0L, SetsKt.emptySet(), SetsKt.emptySet(), false, SetsKt.emptySet(), false, false, null, false);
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

        public static /* synthetic */ DownloadsUiState copy$default$2a9c1191(DownloadsUiState downloadsUiState, boolean z, boolean z2, List list, List list2, DownloadFilter downloadFilter, int i, int i2, long j, Long l, Set set, long j2, Set set2, Set set3, boolean z3, Set set4, boolean z4, boolean z5, String str, boolean z6, int i3) {
            if ((i3 & 1) != 0) {
                z = downloadsUiState.isLoading;
            }
            if ((i3 & 2) != 0) {
                z2 = downloadsUiState.showVipNotice;
            }
            if ((i3 & 4) != 0) {
                list = downloadsUiState.downloads;
            }
            if ((i3 & 8) != 0) {
                list2 = downloadsUiState.groups;
            }
            if ((i3 & 16) != 0) {
                downloadFilter = downloadsUiState.selectedFilter;
            }
            if ((i3 & 32) != 0) {
                i = downloadsUiState.completedCount;
            }
            if ((i3 & 64) != 0) {
                i2 = downloadsUiState.activeCount;
            }
            if ((i3 & 128) != 0) {
                j = downloadsUiState.totalUsedBytes;
            }
            if ((i3 & 256) != 0) {
                l = downloadsUiState.availableFreeBytes;
            }
            if ((i3 & 512) != 0) {
                set = downloadsUiState.watchedDownloadIds;
            }
            if ((i3 & 1024) != 0) {
                j2 = downloadsUiState.watchedDownloadsBytes;
            }
            if ((i3 & 2048) != 0) {
                set2 = downloadsUiState.collapsedAnimeIds;
            }
            if ((i3 & 4096) != 0) {
                set3 = downloadsUiState.collapsedLanguageKeys;
            }
            if ((i3 & 8192) != 0) {
                z3 = downloadsUiState.isSelectionMode;
            }
            if ((i3 & 16384) != 0) {
                set4 = downloadsUiState.selectedDownloadIds;
            }
            if ((i3 & 32768) != 0) {
                z4 = downloadsUiState.showDeleteSelectionConfirmation;
            }
            if ((i3 & 65536) != 0) {
                z5 = downloadsUiState.isDeletingSelection;
            }
            if ((i3 & 131072) != 0) {
                str = downloadsUiState.errorMessage;
            }
            if ((i3 & User32.WS_THICKFRAME) != 0) {
                z6 = downloadsUiState.showLowSpaceWarning;
            }
            List list3 = list;
            List list4 = list2;
            DownloadFilter downloadFilter2 = downloadFilter;
            Set set5 = set;
            Set set6 = set2;
            Set set7 = set3;
            Set set8 = set4;
            Intrinsics.checkNotNullParameter(list3, "downloads");
            Intrinsics.checkNotNullParameter(list4, "groups");
            Intrinsics.checkNotNullParameter(downloadFilter2, "selectedFilter");
            Intrinsics.checkNotNullParameter(set5, "watchedDownloadIds");
            Intrinsics.checkNotNullParameter(set6, "collapsedAnimeIds");
            Intrinsics.checkNotNullParameter(set7, "collapsedLanguageKeys");
            Intrinsics.checkNotNullParameter(set8, "selectedDownloadIds");
            return new DownloadsUiState(z, z2, list3, list4, downloadFilter2, i, i2, j, l, set5, j2, set6, set7, z3, set8, z4, z5, str, z6);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static List<DownloadedEpisode> filterBy(List<DownloadedEpisode> list, DownloadFilter filter) throws NoWhenBranchMatchedException {
        boolean zContains;
        List<DownloadedEpisode> $this$filterTo$iv$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            DownloadedEpisode download = (DownloadedEpisode) element$iv$iv;
            switch (WhenMappings.$EnumSwitchMapping$0[filter.ordinal()]) {
                case 1:
                    zContains = true;
                    break;
                case 2:
                    zContains = SetsKt.setOf(new DownloadStatus[]{DownloadStatus.PENDING, DownloadStatus.DOWNLOADING}).contains(download.getDownloadStatus());
                    break;
                case 3:
                    zContains = download.getDownloadStatus() == DownloadStatus.QUEUED;
                    break;
                case 4:
                    zContains = download.getDownloadStatus() == DownloadStatus.PAUSED;
                    break;
                case 5:
                    zContains = download.getDownloadStatus() == DownloadStatus.COMPLETED;
                    break;
                case 6:
                    zContains = download.getDownloadStatus() == DownloadStatus.FAILED;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (zContains) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DownloadAnimeGroup> toDownloadGroups(List<DownloadedEpisode> list) {
        Object obj;
        List<DownloadedEpisode> $this$groupByTo$iv$iv = list;
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupByTo$iv$iv) {
            Integer numValueOf = Integer.valueOf(((DownloadedEpisode) element$iv$iv).getAnimeId());
            Object value$iv$iv$iv = destination$iv$iv.get(numValueOf);
            if (value$iv$iv$iv == null) {
                ArrayList arrayList = new ArrayList();
                destination$iv$iv.put(numValueOf, arrayList);
                obj = arrayList;
            } else {
                obj = value$iv$iv$iv;
            }
            ((List) obj).add(element$iv$iv);
        }
        Collection destination$iv$iv2 = new ArrayList(destination$iv$iv.size());
        for (Map.Entry item$iv$iv : destination$iv$iv.entrySet()) {
            int animeId = ((Number) item$iv$iv.getKey()).intValue();
            List animeDownloads = (List) item$iv$iv.getValue();
            DownloadedEpisode first = (DownloadedEpisode) CollectionsKt.first(animeDownloads);
            String animeName = first.getAnimeName();
            String animePoster = first.getAnimePoster();
            List $this$groupBy$iv = animeDownloads;
            Map destination$iv$iv3 = new LinkedHashMap();
            for (Object element$iv$iv2 : $this$groupBy$iv) {
                Integer numValueOf2 = Integer.valueOf(((DownloadedEpisode) element$iv$iv2).getLanguage());
                Object obj2 = destination$iv$iv3.get(numValueOf2);
                Object value$iv$iv$iv2 = obj2;
                if (obj2 == null) {
                    value$iv$iv$iv2 = new ArrayList();
                    destination$iv$iv3.put(numValueOf2, value$iv$iv$iv2);
                }
                ((List) value$iv$iv$iv2).add(element$iv$iv2);
            }
            Collection destination$iv$iv4 = new ArrayList(destination$iv$iv3.size());
            for (Map.Entry item$iv$iv2 : destination$iv$iv3.entrySet()) {
                int language = ((Number) item$iv$iv2.getKey()).intValue();
                List episodes = (List) item$iv$iv2.getValue();
                String languageName = ((DownloadedEpisode) CollectionsKt.first(episodes)).getLanguageName();
                final Comparator comparator = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$toDownloadGroups$lambda$1$1$$inlined$compareBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        DownloadedEpisode it = (DownloadedEpisode) t;
                        DownloadedEpisode it2 = (DownloadedEpisode) t2;
                        return ComparisonsKt.compareValues(Integer.valueOf(DownloadsViewModel.access$getSortOrder(this.this$0, it.getDownloadStatus())), Integer.valueOf(DownloadsViewModel.access$getSortOrder(this.this$0, it2.getDownloadStatus())));
                    }
                };
                destination$iv$iv4.add(new DownloadLanguageGroup(language, languageName, CollectionsKt.sortedWith(episodes, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$toDownloadGroups$lambda$1$1$$inlined$thenBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int previousCompare = comparator.compare(t, t2);
                        if (previousCompare != 0) {
                            return previousCompare;
                        }
                        DownloadedEpisode p0 = (DownloadedEpisode) t2;
                        return ComparisonsKt.compareValues(Integer.valueOf(((DownloadedEpisode) t).getEpisodeNumber()), Integer.valueOf(p0.getEpisodeNumber()));
                    }
                })));
            }
            final Comparator comparator2 = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$toDownloadGroups$lambda$1$$inlined$compareBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Iterator<T> it = ((DownloadsViewModel.DownloadLanguageGroup) t).getEpisodes().iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    Integer numValueOf3 = Integer.valueOf(DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode) it.next()).getDownloadStatus()));
                    while (it.hasNext()) {
                        Integer numValueOf4 = Integer.valueOf(DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode) it.next()).getDownloadStatus()));
                        if (numValueOf3.compareTo(numValueOf4) > 0) {
                            numValueOf3 = numValueOf4;
                        }
                    }
                    Integer num = numValueOf3;
                    Iterator<T> it2 = ((DownloadsViewModel.DownloadLanguageGroup) t2).getEpisodes().iterator();
                    if (!it2.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    Integer numValueOf5 = Integer.valueOf(DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode) it2.next()).getDownloadStatus()));
                    while (it2.hasNext()) {
                        Integer numValueOf6 = Integer.valueOf(DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode) it2.next()).getDownloadStatus()));
                        if (numValueOf5.compareTo(numValueOf6) > 0) {
                            numValueOf5 = numValueOf6;
                        }
                    }
                    return ComparisonsKt.compareValues(num, numValueOf5);
                }
            };
            destination$iv$iv2.add(new DownloadAnimeGroup(animeId, animeName, animePoster, CollectionsKt.sortedWith((List) destination$iv$iv4, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$toDownloadGroups$lambda$1$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int previousCompare = comparator2.compare(t, t2);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    DownloadsViewModel.DownloadLanguageGroup p0 = (DownloadsViewModel.DownloadLanguageGroup) t2;
                    return ComparisonsKt.compareValues(Integer.valueOf(((DownloadsViewModel.DownloadLanguageGroup) t).getLanguage()), Integer.valueOf(p0.getLanguage()));
                }
            })));
        }
        final Comparator comparator3 = new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$toDownloadGroups$$inlined$compareBy$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) throws NoWhenBranchMatchedException {
                Iterator<T> it = ((DownloadsViewModel.DownloadAnimeGroup) t).getLanguages().iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                Iterator<T> it2 = ((DownloadsViewModel.DownloadLanguageGroup) it.next()).getEpisodes().iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                int iAccess$getSortOrder = DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode) it2.next()).getDownloadStatus());
                while (it2.hasNext()) {
                    int iAccess$getSortOrder2 = DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode) it2.next()).getDownloadStatus());
                    if (iAccess$getSortOrder > iAccess$getSortOrder2) {
                        iAccess$getSortOrder = iAccess$getSortOrder2;
                    }
                }
                Integer numValueOf3 = Integer.valueOf(iAccess$getSortOrder);
                while (it.hasNext()) {
                    Iterator<T> it3 = ((DownloadsViewModel.DownloadLanguageGroup) it.next()).getEpisodes().iterator();
                    if (!it3.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int iAccess$getSortOrder3 = DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode) it3.next()).getDownloadStatus());
                    while (it3.hasNext()) {
                        int iAccess$getSortOrder4 = DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode) it3.next()).getDownloadStatus());
                        if (iAccess$getSortOrder3 > iAccess$getSortOrder4) {
                            iAccess$getSortOrder3 = iAccess$getSortOrder4;
                        }
                    }
                    Integer numValueOf4 = Integer.valueOf(iAccess$getSortOrder3);
                    if (numValueOf3.compareTo(numValueOf4) > 0) {
                        numValueOf3 = numValueOf4;
                    }
                }
                Integer num = numValueOf3;
                Iterator<T> it4 = ((DownloadsViewModel.DownloadAnimeGroup) t2).getLanguages().iterator();
                if (!it4.hasNext()) {
                    throw new NoSuchElementException();
                }
                Iterator<T> it5 = ((DownloadsViewModel.DownloadLanguageGroup) it4.next()).getEpisodes().iterator();
                if (!it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                int iAccess$getSortOrder5 = DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode) it5.next()).getDownloadStatus());
                while (it5.hasNext()) {
                    int iAccess$getSortOrder6 = DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode) it5.next()).getDownloadStatus());
                    if (iAccess$getSortOrder5 > iAccess$getSortOrder6) {
                        iAccess$getSortOrder5 = iAccess$getSortOrder6;
                    }
                }
                Integer numValueOf5 = Integer.valueOf(iAccess$getSortOrder5);
                while (it4.hasNext()) {
                    Iterator<T> it6 = ((DownloadsViewModel.DownloadLanguageGroup) it4.next()).getEpisodes().iterator();
                    if (!it6.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int iAccess$getSortOrder7 = DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode) it6.next()).getDownloadStatus());
                    while (it6.hasNext()) {
                        int iAccess$getSortOrder8 = DownloadsViewModel.access$getSortOrder(this.this$0, ((DownloadedEpisode) it6.next()).getDownloadStatus());
                        if (iAccess$getSortOrder7 > iAccess$getSortOrder8) {
                            iAccess$getSortOrder7 = iAccess$getSortOrder8;
                        }
                    }
                    Integer numValueOf6 = Integer.valueOf(iAccess$getSortOrder7);
                    if (numValueOf5.compareTo(numValueOf6) > 0) {
                        numValueOf5 = numValueOf6;
                    }
                }
                return ComparisonsKt.compareValues(num, numValueOf5);
            }
        };
        return CollectionsKt.sortedWith((List) destination$iv$iv2, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsViewModel$toDownloadGroups$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator3.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                DownloadsViewModel.DownloadAnimeGroup p0 = (DownloadsViewModel.DownloadAnimeGroup) t2;
                return ComparisonsKt.compareValues(((DownloadsViewModel.DownloadAnimeGroup) t).getAnimeName(), p0.getAnimeName());
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static int getSortOrder(DownloadStatus $this$sortOrder) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$1[$this$sortOrder.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static <T> Set<T> toggle(Set<? extends T> set, T t) {
        return set.contains(t) ? SetsKt.minus(set, t) : SetsKt.plus(set, t);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final /* synthetic */ int access$getSortOrder(DownloadsViewModel $this, DownloadStatus $receiver) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$1[$receiver.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
