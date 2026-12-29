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
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.coroutines.jvm.internal.SuspendFunction
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$IntRef
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.NonCancellable
 *  kotlinx.coroutines.TimeoutCancellationException
 *  kotlinx.coroutines.TimeoutKt
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableSharedFlow
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharedFlow
 *  kotlinx.coroutines.flow.SharedFlowKt
 *  kotlinx.coroutines.flow.SharingStarted
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.ads.AdFailure;
import com.darkdeveloper.kawaiianimes.data.ads.AdManager;
import com.darkdeveloper.kawaiianimes.data.ads.AdRetryPolicy;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate;
import com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdDecision;
import com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdGateManager;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.data.security.AdBlockDetector_desktopKt;
import com.darkdeveloper.kawaiianimes.data.security.PremiumEntitlementAuthorizer;
import com.darkdeveloper.kawaiianimes.data.session.SessionManager;
import com.darkdeveloper.kawaiianimes.data.session.SessionState;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller_desktopKt;
import com.darkdeveloper.kawaiianimes.data.update.UpdatePlatform;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackState;
import com.darkdeveloper.kawaiianimes.domain.cast.CastProgressCheckpoint;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadedEpisode;
import com.darkdeveloper.kawaiianimes.domain.model.Episode;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeAdFrequency;
import com.darkdeveloper.kawaiianimes.domain.model.ServerAccessPolicy;
import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.domain.model.WatchProgress;
import com.darkdeveloper.kawaiianimes.domain.repository.AnimeRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.AuthRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.DownloadRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.EpisodeRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.PlayerRepository;
import com.darkdeveloper.kawaiianimes.domain.repository.UserListsRepository;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkMonitor;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkState;
import com.darkdeveloper.kawaiianimes.domain.service.NetworkTransport;
import com.darkdeveloper.kawaiianimes.ui.navigation.PlayerKey;
import com.darkdeveloper.kawaiianimes.ui.player.error.PlayerError;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionErrorType;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionResult;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionResultKt;
import com.darkdeveloper.kawaiianimes.ui.player.extract.StreamExtractor;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackError;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.AdNetworkPollingKt;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.EpisodeCompletionWriteGate;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerEvent;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerSessionPreferences;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerUiState;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeDownloadedLanguages$1$invokeSuspend$;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeLanguagesFromDownload$1$invokeSuspend$;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModelKt;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.ResolvedServer;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.StreamCache;
import com.darkdeveloper.kawaiianimes.ui.player.viewmodel.VideoScaleMode;
import com.darkdeveloper.kawaiianimes.utils.LanguageMapper;
import java.lang.runtime.SwitchBootstraps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u00dc\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\"\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u0087\u00022\u00020\u0001:\b\u0084\u0002\u0085\u0002\u0086\u0002\u0087\u0002B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\b\b\u0002\u0010\"\u001a\u00020#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u00a2\u0006\u0004\b&\u0010'J\b\u0010y\u001a\u00020AH\u0002J\b\u0010z\u001a\u00020{H\u0002J\u0010\u0010|\u001a\u00020A2\u0006\u0010}\u001a\u00020.H\u0002J\u0010\u0010~\u001a\u00020A2\u0006\u0010}\u001a\u00020.H\u0002J\u001d\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020V0`2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020V0`H\u0002J\u001c\u0010\u0081\u0001\u001a\u00020A2\u0006\u0010}\u001a\u00020.2\t\b\u0002\u0010\u0082\u0001\u001a\u00020.H\u0002J \u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010`2\u000e\u0010\u0080\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010`H\u0002J\u001a\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020VH\u0082@\u00a2\u0006\u0003\u0010\u0088\u0001J\u0010\u0010\u0089\u0001\u001a\u00020{2\u0007\u0010\u008a\u0001\u001a\u00020+J$\u0010\u008b\u0001\u001a\u00020{2\u0007\u0010\u008a\u0001\u001a\u00020+2\t\b\u0002\u0010\u008c\u0001\u001a\u00020ZH\u0082@\u00a2\u0006\u0003\u0010\u008d\u0001J\u0010\u0010\u008e\u0001\u001a\u00020{2\u0007\u0010\u008a\u0001\u001a\u00020+J\"\u0010\u0091\u0001\u001a\u00020{2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0094\u0001\u001a\u00020.J5\u0010\u0091\u0001\u001a\u00020{2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0094\u0001\u001a\u00020.2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010ZH\u0002\u00a2\u0006\u0003\u0010\u0096\u0001J?\u0010\u0097\u0001\u001a\u00020A2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0094\u0001\u001a\u00020.2\u0007\u0010\u0098\u0001\u001a\u00020Z2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010ZH\u0082@\u00a2\u0006\u0003\u0010\u0099\u0001J$\u0010\u009a\u0001\u001a\u00020{2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0098\u0001\u001a\u00020ZH\u0002J+\u0010\u009b\u0001\u001a\u00020A2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0098\u0001\u001a\u00020ZH\u0082@\u00a2\u0006\u0003\u0010\u009c\u0001JB\u0010\u009d\u0001\u001a\u00020{2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0094\u0001\u001a\u00020.2\t\b\u0002\u0010\u009e\u0001\u001a\u00020.2\u000b\b\u0002\u0010\u0095\u0001\u001a\u0004\u0018\u00010ZH\u0002\u00a2\u0006\u0003\u0010\u009f\u0001J\t\u0010\u00a0\u0001\u001a\u00020{H\u0002J4\u0010\u00a1\u0001\u001a\u00020{2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0098\u0001\u001a\u00020Z2\u000e\u0010\u00a2\u0001\u001a\t\u0012\u0004\u0012\u00020.0\u00a3\u0001H\u0002J\u0012\u0010\u00a4\u0001\u001a\u00020A2\u0007\u0010\u00a5\u0001\u001a\u000204H\u0002JK\u0010\u00a6\u0001\u001a\u00020{2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020V0`2\u0007\u0010\u0082\u0001\u001a\u00020.2\t\b\u0002\u0010\u00a7\u0001\u001a\u00020A2\t\b\u0002\u0010\u00a8\u0001\u001a\u00020A2\u000b\b\u0002\u0010\u0095\u0001\u001a\u0004\u0018\u00010ZH\u0082@\u00a2\u0006\u0003\u0010\u00a9\u0001J!\u0010\u00aa\u0001\u001a\u00020{2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020V0`2\u0007\u0010\u0082\u0001\u001a\u00020.H\u0002J\u001b\u0010\u00ab\u0001\u001a\u00020{2\u0007\u0010\u00ac\u0001\u001a\u00020+2\u0007\u0010\u00ad\u0001\u001a\u00020.H\u0002J\u0013\u0010\u00ae\u0001\u001a\u00020A2\b\u0010\u0087\u0001\u001a\u00030\u0084\u0001H\u0002J+\u0010\u00af\u0001\u001a\u00020{2\u0007\u0010\u00b0\u0001\u001a\u00020+2\u0007\u0010\u00b1\u0001\u001a\u00020+2\u0007\u0010\u0082\u0001\u001a\u00020.H\u0082@\u00a2\u0006\u0003\u0010\u00b2\u0001J!\u0010\u00b3\u0001\u001a\u00020{2\u0007\u0010\u00b4\u0001\u001a\u00020P2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020V0`H\u0002J\u0012\u0010\u00b5\u0001\u001a\u00020{2\u0007\u0010\u00b4\u0001\u001a\u00020PH\u0002J*\u0010\u00b6\u0001\u001a\u00020{2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\r\u0010\u00b7\u0001\u001a\b\u0012\u0004\u0012\u00020.0`H\u0002J\u0011\u0010\u00b8\u0001\u001a\u00020{2\b\u0010\u0087\u0001\u001a\u00030\u0084\u0001J\u0013\u0010\u00b9\u0001\u001a\u00020{2\b\u0010\u0087\u0001\u001a\u00030\u0084\u0001H\u0002J\u0007\u0010\u00ba\u0001\u001a\u00020{J\u0015\u0010\u00ba\u0001\u001a\u00020{2\n\u0010\u00bb\u0001\u001a\u0005\u0018\u00010\u00bc\u0001H\u0002J\u0010\u0010\u00bd\u0001\u001a\u00020{H\u0082@\u00a2\u0006\u0003\u0010\u00be\u0001J\u0010\u0010\u00bf\u0001\u001a\u00020{2\u0007\u0010\u00c0\u0001\u001a\u00020.J\u0019\u0010\u00c1\u0001\u001a\u00020{2\u0007\u0010\u00c2\u0001\u001a\u00020.2\u0007\u0010\u00c3\u0001\u001a\u00020.J\u0007\u0010\u00c4\u0001\u001a\u00020{J\u0019\u0010\u00c5\u0001\u001a\u00020{2\u0007\u0010\u00ac\u0001\u001a\u00020+2\u0007\u0010\u00ad\u0001\u001a\u00020.J\u0007\u0010\u00c6\u0001\u001a\u00020{J\u0007\u0010\u00c7\u0001\u001a\u00020{J\u0007\u0010\u00c8\u0001\u001a\u00020{J\u000f\u0010\u00c9\u0001\u001a\u00020{H\u0000\u00a2\u0006\u0003\b\u00ca\u0001J(\u0010\u00cb\u0001\u001a\u00020{2\u0007\u0010\u00cc\u0001\u001a\u00020Z2\t\b\u0002\u0010\u00cd\u0001\u001a\u00020Z2\t\b\u0002\u0010\u00ce\u0001\u001a\u00020AH\u0002J(\u0010\u00cf\u0001\u001a\u00020{2\u0007\u0010\u00cc\u0001\u001a\u00020Z2\t\b\u0002\u0010\u00cd\u0001\u001a\u00020Z2\t\b\u0002\u0010\u00ce\u0001\u001a\u00020AH\u0002J\u0007\u0010\u00d0\u0001\u001a\u00020{J\u0010\u0010\u00d1\u0001\u001a\u00020ZH\u0082@\u00a2\u0006\u0003\u0010\u00be\u0001J\t\u0010\u00d2\u0001\u001a\u00020{H\u0002J\u0007\u0010\u00d3\u0001\u001a\u00020{J\u0007\u0010\u00d4\u0001\u001a\u00020{J\u0007\u0010\u00d5\u0001\u001a\u00020{J\u0016\u0010\u00d6\u0001\u001a\u00020{2\r\u0010\u00d7\u0001\u001a\b\u0012\u0004\u0012\u00020s06J\u0010\u0010\u00de\u0001\u001a\u00020{2\u0007\u0010\u00d7\u0001\u001a\u00020sJ\u0007\u0010\u00df\u0001\u001a\u00020{J\u0007\u0010\u00e0\u0001\u001a\u00020{J\u0007\u0010\u00e1\u0001\u001a\u00020{J\u0011\u0010\u00e2\u0001\u001a\u00020{2\b\u0010\u00e3\u0001\u001a\u00030\u00e4\u0001J\u0007\u0010\u00e7\u0001\u001a\u00020{J\u0007\u0010\u00e8\u0001\u001a\u00020{J\t\u0010\u00e9\u0001\u001a\u00020{H\u0002J\u0010\u0010\u00ea\u0001\u001a\u00020{2\u0007\u0010\u00eb\u0001\u001a\u00020.J\u0010\u0010\u00ec\u0001\u001a\u00020{2\u0007\u0010\u00cc\u0001\u001a\u00020ZJ\u0012\u0010\u00ed\u0001\u001a\u0004\u0018\u00010ZH\u0086@\u00a2\u0006\u0003\u0010\u00be\u0001J\t\u0010\u00ee\u0001\u001a\u00020{H\u0014J\u0012\u0010\u00ef\u0001\u001a\u00020A2\u0007\u0010\u00f0\u0001\u001a\u00020eH\u0002J\u0012\u0010\u00f1\u0001\u001a\u00020{2\u0007\u0010\u00f0\u0001\u001a\u00020eH\u0002J\u0012\u0010\u00f2\u0001\u001a\u00020{2\u0007\u0010\u00f0\u0001\u001a\u00020eH\u0002J\u000f\u0010\u00f3\u0001\u001a\u00020{H\u0000\u00a2\u0006\u0003\b\u00f4\u0001J\u0012\u0010\u00f5\u0001\u001a\u00020{2\u0007\u0010\u00f6\u0001\u001a\u00020+H\u0002J\u0010\u0010\u00f7\u0001\u001a\u00020{H\u0082@\u00a2\u0006\u0003\u0010\u00be\u0001J\t\u0010\u00f8\u0001\u001a\u00020{H\u0002J\u001b\u0010\u00f9\u0001\u001a\u00020{2\u0007\u0010\u00fa\u0001\u001a\u00020+2\u0007\u0010\u00fb\u0001\u001a\u00020+H\u0002J\u0007\u0010\u00fc\u0001\u001a\u00020{J\t\u0010\u00fd\u0001\u001a\u00020{H\u0002J'\u0010\u00fe\u0001\u001a\u0004\u0018\u00010.2\u0007\u0010\u00ff\u0001\u001a\u00020D2\u0007\u0010\u0080\u0002\u001a\u0002042\b\u0010\u0081\u0002\u001a\u00030\u0082\u0002H\u0002J\t\u0010\u0083\u0002\u001a\u00020{H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\"\u001a\u00020#\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020403X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020406\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020;0:X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020;0=\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020A06\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u00108R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020D06\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u00108R\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010GX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010GX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010GX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010GX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010GX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010GX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010GX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u000e\u00a2\u0006\u0002\n\u0000R \u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0S0RX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010T\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0S0RX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010U\u001a\u0004\u0018\u00010VX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010W\u001a\u0004\u0018\u00010GX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010GX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020ZX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020AX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020AX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020AX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020AX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010_\u001a\b\u0012\u0004\u0012\u00020V0`X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020AX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020+X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020+X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010f\u001a\b\u0012\u0004\u0012\u00020e03X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020e06\u00a2\u0006\b\n\u0000\u001a\u0004\bh\u00108R\u000e\u0010i\u001a\u00020jX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010k\u001a\u0004\u0018\u00010GX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010l\u001a\u0004\u0018\u00010.X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020+X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010n\u001a\u0004\u0018\u00010oX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020AX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020sX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020uX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010v\u001a\u0004\u0018\u00010GX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010w\u001a\u00020A8F\u00a2\u0006\u0006\u001a\u0004\bw\u0010xR\u0016\u0010\u008f\u0001\u001a\u00020A8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010xR\u0016\u0010\u00d8\u0001\u001a\u00020A8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00d8\u0001\u0010xR\u0017\u0010\u00d9\u0001\u001a\u00020Z8BX\u0082\u0004\u00a2\u0006\b\u001a\u0006\b\u00da\u0001\u0010\u00db\u0001R\u0017\u0010\u00dc\u0001\u001a\u00020Z8BX\u0082\u0004\u00a2\u0006\b\u001a\u0006\b\u00dd\u0001\u0010\u00db\u0001R\u0010\u0010\u00e5\u0001\u001a\u00030\u00e6\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\u000e\b\u0089\u0002\u0012\t\b\u008a\u0002\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0088\u0002"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "playerRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;", "animeRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;", "episodeRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "appSettingsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "downloadRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "extractorService", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor;", "platformPlayer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;", "adManager", "Lcom/darkdeveloper/kawaiianimes/data/ads/AdManager;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "episodeAdGateManager", "Lcom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "networkMonitor", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;", "streamCache", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache;", "christmasGift", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;Lcom/darkdeveloper/kawaiianimes/data/ads/AdManager;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;Lcom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache;Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate;)V", "getStreamCache", "()Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache;", "initialAnimeId", "", "initialEpisodeNumber", "initialLanguageCode", "", "offlineLocalPath", "log", "Lco/touchlab/kermit/Logger;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_events", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent;", "events", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "canSpendPoints", "", "getCanSpendPoints", "playbackState", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;", "getPlaybackState", "extractionJob", "Lkotlinx/coroutines/Job;", "backgroundExtractionJob", "offlineLanguagesJob", "downloadedLanguagesJob", "adBlockMonitorJob", "languageChangeJob", "sameLanguageBackgroundExtractionJob", "fallbackExtractionJob", "pendingServerFallback", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$PendingServerFallback;", "failedPlaybackSources", "", "Lkotlin/Pair;", "prematureEofRetriedSources", "activeSourceServer", "Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;", "linkRecoveryJob", "countdownJob", "countdownGeneration", "", "automaticAdvanceRequested", "countdownCancelled", "isCleared", "savedProgressBeforeDesktopStop", "rawServers", "", "hasMarkedViewed", "linkExpirationRetryCount", "manifestRecoveryRetryCount", "cachedSettings", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "_appSettings", "appSettings", "getAppSettings", "adState", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$AdState;", "pendingAdStart", "adSessionToken", "adRetryCount", "playbackErrorDuringAd", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$DeferredPlaybackError;", "maxAdLoadAttempts", "localSeekWasRequested", "castPlayback", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "castCheckpoint", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastProgressCheckpoint;", "castObservation", "isPremium", "()Z", "isExemptFromEpisodeAds", "discardPendingAdIfExempt", "", "isServerAllowed", "serverName", "isPlaybackServerAllowed", "allowedPlayerServers", "servers", "hasPlaybackFailed", "language", "allowedResolvedServers", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "extractForPlayback", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "server", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestEpisodeChangeTarget", "targetEpisode", "requestEpisodeChangeTargetInternal", "expectedGeneration", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spendPointForTargetEpisode", "requiresDesktopUnlock", "getRequiresDesktopUnlock", "loadEpisode", "animeId", "episodeNumber", "languageCode", "resumePositionMs", "(IILjava/lang/String;Ljava/lang/Long;)V", "validateOnlineAdNetwork", "generation", "(IILjava/lang/String;JLjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeDownloadedLanguages", "loadEpisodeMetadata", "(IIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadOfflineEpisode", "localPath", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "stopUnauthorizedDownload", "observeLanguagesFromDownload", "downloadedLanguages", "", "canStreamFromDownload", "state", "extractAndPlay", "showLoading", "bypassPlaybackCache", "(Ljava/util/List;Ljava/lang/String;ZZLjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchBackgroundExtractionForServers", "recoverFromServerPlaybackFailure", "code", "message", "completePendingServerFallback", "finishPendingServerFallbackIfExhausted", "expectedAnimeId", "expectedEpisodeNumber", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchLastResortFallback", "pending", "showExhaustedServerError", "launchBackgroundExtractionForLanguages", "languages", "switchToServer", "switchToPlaybackServer", "retryAll", "triggerError", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "refreshCacheSilently", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changeLanguage", "newLanguage", "onNetworkChanged", "fromNetwork", "toNetwork", "onNoInternet", "onPlaybackError", "dismissError", "onNetworkRestored", "saveProgress", "saveProgressBeforeDesktopStop", "saveProgressBeforeDesktopStop$KawaiiAnimesKMP_composeApp", "saveProgressAtPosition", "positionMs", "fallbackDurationMs", "completed", "saveProgressInternal", "saveProgressAndPause", "restoreProgress", "markAsViewed", "toggleVideoScale", "toggleControlsLock", "playOrReplay", "bindCastPlayback", "remote", "isCastingActive", "castPositionMs", "getCastPositionMs", "()J", "castDurationMs", "getCastDurationMs", "updateCastState", "play", "pause", "cancelPendingAdOnExit", "setPlaybackSpeed", "speed", "", "speedBoostToken", "", "beginTemporarySpeedBoost", "endTemporarySpeedBoost", "restoreSessionPlaybackSpeed", "setAnime4KQuality", "qualityKey", "seekTo", "castStartPositionMs", "onCleared", "shouldLoadAd", "settings", "loadAdIfNeeded", "startAdIfRequired", "resumeAfterAd", "resumeAfterAd$KawaiiAnimesKMP_composeApp", "markEpisodeAdRewarded", "episodeId", "updateCachedState", "startProgressTracking", "startCountdown", "durationSeconds", "nextEpisode", "cancelCountdown", "observeEpsilonRebuffering", "stalledEpsilonUrl", "playback", "ui", "network", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;", "observePlaybackErrors", "PendingServerFallback", "AdState", "DeferredPlaybackError", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2831:1\n102#2,2:2832\n104#2:2843\n71#2,2:2844\n73#2:2855\n71#2,2:2869\n73#2:2880\n71#2,2:2897\n73#2:2908\n71#2,2:2929\n73#2:2940\n133#2,2:2941\n135#2:2952\n133#2,2:2958\n135#2:2969\n133#2,2:2980\n135#2:2991\n71#2,2:2992\n73#2:3003\n71#2,2:3011\n73#2:3022\n133#2,2:3023\n135#2:3034\n71#2,2:3040\n73#2:3051\n71#2,2:3052\n73#2:3063\n71#2,2:3064\n73#2:3075\n71#2,2:3076\n73#2:3087\n71#2,2:3093\n73#2:3104\n71#2,2:3105\n73#2:3116\n71#2,2:3117\n73#2:3128\n71#2,2:3129\n73#2:3140\n71#2,2:3141\n73#2:3152\n71#2,2:3158\n73#2:3169\n164#2,2:3170\n166#2:3181\n164#2,2:3182\n166#2:3193\n71#2,2:3199\n73#2:3210\n71#2,2:3211\n73#2:3222\n133#2,2:3228\n135#2:3239\n164#2,2:3240\n166#2:3251\n164#2,2:3259\n166#2:3270\n133#2,2:3271\n135#2:3282\n71#2,2:3295\n73#2:3306\n71#2,2:3312\n73#2:3323\n71#2,2:3327\n73#2:3338\n71#2,2:3344\n73#2:3355\n102#2,2:3383\n104#2:3394\n71#2,2:3395\n73#2:3406\n71#2,2:3407\n73#2:3418\n71#2,2:3419\n73#2:3430\n71#2,2:3431\n73#2:3442\n71#2,2:3443\n73#2:3454\n71#2,2:3455\n73#2:3466\n71#2,2:3467\n73#2:3478\n71#2,2:3479\n73#2:3490\n71#2,2:3491\n73#2:3502\n71#2,2:3503\n73#2:3514\n71#2,2:3515\n73#2:3526\n71#2,2:3527\n73#2:3538\n71#2,2:3539\n73#2:3550\n71#2,2:3551\n73#2:3562\n71#2,2:3573\n73#2:3584\n71#2,2:3590\n73#2:3601\n71#2,2:3625\n73#2:3636\n71#2,2:3642\n73#2:3653\n71#2,2:3654\n73#2:3665\n133#2,2:3666\n135#2:3677\n164#2,2:3683\n166#2:3694\n133#2,2:3695\n135#2:3706\n71#2,2:3712\n73#2:3723\n164#2,2:3729\n166#2:3740\n164#2,2:3741\n166#2:3752\n31#3,9:2834\n31#3,9:2846\n31#3,9:2871\n31#3,9:2899\n31#3,9:2931\n31#3,9:2943\n31#3,9:2960\n31#3,9:2982\n31#3,9:2994\n31#3,9:3013\n31#3,9:3025\n31#3,9:3042\n31#3,9:3054\n31#3,9:3066\n31#3,9:3078\n31#3,9:3095\n31#3,9:3107\n31#3,9:3119\n31#3,9:3131\n31#3,9:3143\n31#3,9:3160\n31#3,9:3172\n31#3,9:3184\n31#3,9:3201\n31#3,9:3213\n31#3,9:3230\n31#3,9:3242\n31#3,9:3261\n31#3,9:3273\n31#3,9:3297\n31#3,9:3314\n31#3,9:3329\n31#3,9:3346\n31#3,9:3385\n31#3,9:3397\n31#3,9:3409\n31#3,9:3421\n31#3,9:3433\n31#3,9:3445\n31#3,9:3457\n31#3,9:3469\n31#3,9:3481\n31#3,9:3493\n31#3,9:3505\n31#3,9:3517\n31#3,9:3529\n31#3,9:3541\n31#3,9:3553\n31#3,9:3575\n31#3,9:3592\n31#3,9:3627\n31#3,9:3644\n31#3,9:3656\n31#3,9:3668\n31#3,9:3685\n31#3,9:3697\n31#3,9:3714\n31#3,9:3731\n31#3,9:3743\n777#4:2856\n873#4,2:2857\n1227#4:2859\n777#4:2860\n873#4,2:2861\n1227#4:2863\n296#4,2:2970\n777#4:2972\n873#4,2:2973\n296#4,2:3009\n296#4,2:3252\n296#4,2:3283\n832#4:3615\n862#4,2:3616\n230#5,5:2864\n230#5,5:2881\n230#5,5:2886\n230#5,5:2892\n230#5,5:2909\n230#5,5:2914\n230#5,5:2919\n230#5,5:2924\n230#5,5:2953\n230#5,5:2975\n230#5,5:3004\n230#5,5:3035\n230#5,5:3088\n230#5,5:3153\n230#5,5:3194\n230#5,5:3223\n230#5,5:3254\n230#5,5:3285\n230#5,5:3290\n230#5,5:3307\n230#5,3:3324\n233#5,2:3339\n230#5,3:3341\n233#5,2:3356\n230#5,5:3358\n230#5,5:3363\n230#5,5:3368\n230#5,5:3373\n230#5,5:3378\n230#5,5:3563\n230#5,5:3568\n230#5,5:3585\n230#5,5:3602\n230#5,5:3607\n230#5,3:3612\n233#5,2:3618\n230#5,5:3620\n230#5,5:3637\n230#5,5:3678\n230#5,5:3707\n230#5,5:3724\n230#5,5:3753\n1#6:2891\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel\n*L\n302#1:2832,2\n302#1:2843\n389#1:2844,2\n389#1:2855\n527#1:2869,2\n527#1:2880\n798#1:2897,2\n798#1:2908\n1198#1:2929,2\n1198#1:2940\n1205#1:2941,2\n1205#1:2952\n1275#1:2958,2\n1275#1:2969\n1406#1:2980,2\n1406#1:2991\n1415#1:2992,2\n1415#1:3003\n1442#1:3011,2\n1442#1:3022\n1447#1:3023,2\n1447#1:3034\n1586#1:3040,2\n1586#1:3051\n1670#1:3052,2\n1670#1:3063\n1674#1:3064,2\n1674#1:3075\n1681#1:3076,2\n1681#1:3087\n1708#1:3093,2\n1708#1:3104\n1714#1:3105,2\n1714#1:3116\n1728#1:3117,2\n1728#1:3128\n1734#1:3129,2\n1734#1:3140\n1739#1:3141,2\n1739#1:3152\n1758#1:3158,2\n1758#1:3169\n1772#1:3170,2\n1772#1:3181\n1784#1:3182,2\n1784#1:3193\n1802#1:3199,2\n1802#1:3210\n1811#1:3211,2\n1811#1:3222\n1827#1:3228,2\n1827#1:3239\n1850#1:3240,2\n1850#1:3251\n1900#1:3259,2\n1900#1:3270\n1909#1:3271,2\n1909#1:3282\n1970#1:3295,2\n1970#1:3306\n2109#1:3312,2\n2109#1:3323\n2158#1:3327,2\n2158#1:3338\n2176#1:3344,2\n2176#1:3355\n2317#1:3383,2\n2317#1:3394\n2356#1:3395,2\n2356#1:3406\n2357#1:3407,2\n2357#1:3418\n2358#1:3419,2\n2358#1:3430\n2359#1:3431,2\n2359#1:3442\n2360#1:3443,2\n2360#1:3454\n2361#1:3455,2\n2361#1:3466\n2362#1:3467,2\n2362#1:3478\n2363#1:3479,2\n2363#1:3490\n2364#1:3491,2\n2364#1:3502\n2375#1:3503,2\n2375#1:3514\n2390#1:3515,2\n2390#1:3526\n2394#1:3527,2\n2394#1:3538\n2400#1:3539,2\n2400#1:3550\n2403#1:3551,2\n2403#1:3562\n2422#1:3573,2\n2422#1:3584\n2432#1:3590,2\n2432#1:3601\n2444#1:3625,2\n2444#1:3636\n2450#1:3642,2\n2450#1:3653\n2454#1:3654,2\n2454#1:3665\n2459#1:3666,2\n2459#1:3677\n2481#1:3683,2\n2481#1:3694\n2488#1:3695,2\n2488#1:3706\n2497#1:3712,2\n2497#1:3723\n2505#1:3729,2\n2505#1:3740\n2512#1:3741,2\n2512#1:3752\n302#1:2834,9\n389#1:2846,9\n527#1:2871,9\n798#1:2899,9\n1198#1:2931,9\n1205#1:2943,9\n1275#1:2960,9\n1406#1:2982,9\n1415#1:2994,9\n1442#1:3013,9\n1447#1:3025,9\n1586#1:3042,9\n1670#1:3054,9\n1674#1:3066,9\n1681#1:3078,9\n1708#1:3095,9\n1714#1:3107,9\n1728#1:3119,9\n1734#1:3131,9\n1739#1:3143,9\n1758#1:3160,9\n1772#1:3172,9\n1784#1:3184,9\n1802#1:3201,9\n1811#1:3213,9\n1827#1:3230,9\n1850#1:3242,9\n1900#1:3261,9\n1909#1:3273,9\n1970#1:3297,9\n2109#1:3314,9\n2158#1:3329,9\n2176#1:3346,9\n2317#1:3385,9\n2356#1:3397,9\n2357#1:3409,9\n2358#1:3421,9\n2359#1:3433,9\n2360#1:3445,9\n2361#1:3457,9\n2362#1:3469,9\n2363#1:3481,9\n2364#1:3493,9\n2375#1:3505,9\n2390#1:3517,9\n2394#1:3529,9\n2400#1:3541,9\n2403#1:3553,9\n2422#1:3575,9\n2432#1:3592,9\n2444#1:3627,9\n2450#1:3644,9\n2454#1:3656,9\n2459#1:3668,9\n2481#1:3685,9\n2488#1:3697,9\n2497#1:3714,9\n2505#1:3731,9\n2512#1:3743,9\n285#1:2856\n285#1:2857,2\n286#1:2859\n292#1:2860\n292#1:2861,2\n293#1:2863\n1297#1:2970,2\n1304#1:2972\n1304#1:2973,2\n1432#1:3009,2\n1856#1:3252,2\n1915#1:3283,2\n2573#1:3615\n2573#1:3616,2\n466#1:2864,5\n562#1:2881,5\n699#1:2886,5\n761#1:2892,5\n819#1:2909,5\n894#1:2914,5\n963#1:2919,5\n976#1:2924,5\n1215#1:2953,5\n1347#1:2975,5\n1419#1:3004,5\n1472#1:3035,5\n1686#1:3088,5\n1741#1:3153,5\n1785#1:3194,5\n1813#1:3223,5\n1885#1:3254,5\n1944#1:3285,5\n1954#1:3290,5\n1978#1:3307,5\n2156#1:3324,3\n2156#1:3339,2\n2174#1:3341,3\n2174#1:3356,2\n2254#1:3358,5\n2261#1:3363,5\n2274#1:3368,5\n2280#1:3373,5\n2298#1:3378,5\n2404#1:3563,5\n2421#1:3568,5\n2430#1:3585,5\n2533#1:3602,5\n2551#1:3607,5\n2571#1:3612,3\n2571#1:3618,2\n2727#1:3620,5\n2446#1:3637,5\n2469#1:3678,5\n2491#1:3707,5\n2500#1:3724,5\n2516#1:3753,5\n*E\n"})
public final class PlayerViewModel
extends ViewModel {
    private static Companion Companion;
    private final PlayerKey route;
    private final PlayerRepository playerRepository;
    private final AnimeRepository animeRepository;
    private final EpisodeRepository episodeRepository;
    private final UserListsRepository userListsRepository;
    private final AppSettingsRepository appSettingsRepository;
    private final DownloadRepository downloadRepository;
    private final StreamExtractor extractorService;
    private final PlatformPlayer platformPlayer;
    private final AdManager adManager;
    private final SessionManager sessionManager;
    private final PremiumEntitlementAuthorizer premiumEntitlement;
    private final AuthRepository authRepository;
    private final EpisodeAdGateManager episodeAdGateManager;
    private final ApplicationScope applicationScope;
    private final NetworkMonitor networkMonitor;
    private final StreamCache streamCache;
    private final ChristmasGiftGate christmasGift;
    private final int initialAnimeId;
    private final int initialEpisodeNumber;
    private final String initialLanguageCode;
    private final String offlineLocalPath;
    private final Logger log;
    private final MutableStateFlow<PlayerUiState> _uiState;
    private final StateFlow<PlayerUiState> uiState;
    private final MutableSharedFlow<PlayerEvent> _events;
    private final SharedFlow<PlayerEvent> events;
    private final StateFlow<Boolean> canSpendPoints;
    private final StateFlow<PlaybackState> playbackState;
    private Job extractionJob;
    private Job backgroundExtractionJob;
    private Job offlineLanguagesJob;
    private Job downloadedLanguagesJob;
    private Job adBlockMonitorJob;
    private Job languageChangeJob;
    private Job sameLanguageBackgroundExtractionJob;
    private Job fallbackExtractionJob;
    private PendingServerFallback pendingServerFallback;
    private final Set<Pair<String, String>> failedPlaybackSources;
    private final Set<Pair<String, String>> prematureEofRetriedSources;
    private ServerPlayer activeSourceServer;
    private Job linkRecoveryJob;
    private Job countdownJob;
    private long countdownGeneration;
    private boolean automaticAdvanceRequested;
    private boolean countdownCancelled;
    private boolean isCleared;
    private boolean savedProgressBeforeDesktopStop;
    private List<ServerPlayer> rawServers;
    private boolean hasMarkedViewed;
    private int linkExpirationRetryCount;
    private int manifestRecoveryRetryCount;
    private AppSettings cachedSettings;
    private final MutableStateFlow<AppSettings> _appSettings;
    private final StateFlow<AppSettings> appSettings;
    private AdState adState;
    private Job pendingAdStart;
    private String adSessionToken;
    private int adRetryCount;
    private DeferredPlaybackError playbackErrorDuringAd;
    private final int maxAdLoadAttempts;
    private boolean localSeekWasRequested;
    private CastPlaybackState castPlayback;
    private final CastProgressCheckpoint castCheckpoint;
    private Job castObservation;
    private final Object speedBoostToken;
    @JvmField
    public static final int $stable;
    private static Object temporarySpeedOwner;
    private static long BACKGROUND_EXTRACTION_DELAY_MS = 300L;
    private static long PER_SERVER_TIMEOUT_MS = 15000L;
    private static final float PROGRESS_THRESHOLD = 97.0f;
    private static final int MAX_LINK_EXPIRATION_RECOVERY_ATTEMPTS = 2;
    private static final int MAX_MANIFEST_RECOVERY_ATTEMPTS = 1;

    /*
     * WARNING - void declaration
     */
    public PlayerViewModel(PlayerKey route2, PlayerRepository playerRepository, AnimeRepository animeRepository, EpisodeRepository episodeRepository, UserListsRepository userListsRepository, AppSettingsRepository appSettingsRepository, DownloadRepository downloadRepository, StreamExtractor extractorService, PlatformPlayer platformPlayer, AdManager adManager, SessionManager sessionManager, PremiumEntitlementAuthorizer premiumEntitlement, AuthRepository authRepository, EpisodeAdGateManager episodeAdGateManager, ApplicationScope applicationScope, NetworkMonitor networkMonitor, StreamCache streamCache, ChristmasGiftGate christmasGift2) {
        int n;
        void this_$iv$iv;
        Intrinsics.checkNotNullParameter((Object)route2, (String)"route");
        Intrinsics.checkNotNullParameter((Object)playerRepository, (String)"playerRepository");
        Intrinsics.checkNotNullParameter((Object)animeRepository, (String)"animeRepository");
        Intrinsics.checkNotNullParameter((Object)episodeRepository, (String)"episodeRepository");
        Intrinsics.checkNotNullParameter((Object)userListsRepository, (String)"userListsRepository");
        Intrinsics.checkNotNullParameter((Object)appSettingsRepository, (String)"appSettingsRepository");
        Intrinsics.checkNotNullParameter((Object)downloadRepository, (String)"downloadRepository");
        Intrinsics.checkNotNullParameter((Object)extractorService, (String)"extractorService");
        Intrinsics.checkNotNullParameter((Object)platformPlayer, (String)"platformPlayer");
        Intrinsics.checkNotNullParameter((Object)adManager, (String)"adManager");
        Intrinsics.checkNotNullParameter((Object)sessionManager, (String)"sessionManager");
        Intrinsics.checkNotNullParameter((Object)premiumEntitlement, (String)"premiumEntitlement");
        Intrinsics.checkNotNullParameter((Object)authRepository, (String)"authRepository");
        Intrinsics.checkNotNullParameter((Object)episodeAdGateManager, (String)"episodeAdGateManager");
        Intrinsics.checkNotNullParameter((Object)applicationScope, (String)"applicationScope");
        Intrinsics.checkNotNullParameter((Object)networkMonitor, (String)"networkMonitor");
        Intrinsics.checkNotNullParameter((Object)streamCache, (String)"streamCache");
        this.route = route2;
        this.playerRepository = playerRepository;
        this.animeRepository = animeRepository;
        this.episodeRepository = episodeRepository;
        this.userListsRepository = userListsRepository;
        this.appSettingsRepository = appSettingsRepository;
        this.downloadRepository = downloadRepository;
        this.extractorService = extractorService;
        this.platformPlayer = platformPlayer;
        this.adManager = adManager;
        this.sessionManager = sessionManager;
        this.premiumEntitlement = premiumEntitlement;
        this.authRepository = authRepository;
        this.episodeAdGateManager = episodeAdGateManager;
        this.applicationScope = applicationScope;
        this.networkMonitor = networkMonitor;
        this.streamCache = streamCache;
        this.christmasGift = christmasGift2;
        this.initialAnimeId = this.route.getAnimeId();
        this.initialEpisodeNumber = this.route.getEpisodeNumber();
        this.initialLanguageCode = LanguageMapper.toDbCode(this.route.getLanguageCode());
        String string2 = this.route.getOfflineLocalPath();
        if (string2 == null) {
            string2 = "";
        }
        this.offlineLocalPath = string2;
        this.log = Logger.Companion.withTag("PlayerViewModel");
        playerRepository = this.route.getOfflineLocalPath();
        boolean route2 = !(playerRepository == null || playerRepository.length() == 0);
        playerRepository = this.initialLanguageCode;
        animeRepository = PlayerSessionPreferences.INSTANCE.getVideoScaleMode();
        float f = PlayerSessionPreferences.INSTANCE.getPlaybackSpeed();
        this._uiState = StateFlowKt.MutableStateFlow((Object)new PlayerUiState(false, null, null, null, null, null, (String)playerRepository, null, null, null, 0, 0, 0, null, null, null, null, (VideoScaleMode)((Object)animeRepository), false, null, null, null, f, false, false, false, false, false, false, null, false, route2, 2143158207));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this._events = SharedFlowKt.MutableSharedFlow$default((int)0, (int)5, null, (int)5, null);
        this.events = FlowKt.asSharedFlow(this._events);
        this.canSpendPoints = FlowKt.stateIn((Flow)FlowKt.combine((Flow)((Flow)this.sessionManager.getSessionState()), (Flow)((Flow)this.premiumEntitlement.isPremium()), (Function3)((Function3)new Function3<SessionState, Boolean, Continuation<? super Boolean>, Object>(null){
            private int label;
            private /* synthetic */ SessionState L$0$5f790d9c;
            private /* synthetic */ boolean Z$0;
            {
                void var1_1;
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                Object object;
                void session;
                void var1_1;
                SessionState sessionState = this.L$0$5f790d9c;
                boolean bl = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                return Boxing.boxBoolean((!(session instanceof SessionState.Loading) && ((object = session instanceof SessionState.LoggedIn ? (SessionState.LoggedIn)sessionState : null) != null && (object = ((SessionState.LoggedIn)object).getUser()) != null ? ((User)object).isPremium() : 0) <= 0 && !bl ? 1 : 0) != 0);
            }

            /*
             * WARNING - void declaration
             */
            private static Object invoke(SessionState p1, boolean p2, Continuation<? super Boolean> p3) {
                void var1_1;
                SessionState sessionState;
                var var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0$5f790d9c = sessionState;
                var2_2.Z$0 = var1_1;
                return var2_2.invokeSuspend(Unit.INSTANCE);
            }
        })), (CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), (SharingStarted)SharingStarted.Companion.getEagerly(), (Object)Boolean.FALSE);
        this.playbackState = this.platformPlayer.getState();
        this.failedPlaybackSources = new LinkedHashSet();
        this.prematureEofRetriedSources = new LinkedHashSet();
        this.rawServers = CollectionsKt.emptyList();
        this._appSettings = StateFlowKt.MutableStateFlow((Object)AppSettings.Companion.getDEFAULT());
        this.appSettings = FlowKt.asStateFlow(this._appSettings);
        this.adState = AdState.IDLE;
        PlayerViewModel playerViewModel = this;
        this.maxAdLoadAttempts = playerViewModel.adManager.maxLoadAttempts();
        this.castPlayback = new CastPlaybackState(null, null, false, null, 0L, 0L, null, null, null, null, 1023);
        this.castCheckpoint = new CastProgressCheckpoint(null, 1);
        this.networkMonitor.startMonitoring();
        boolean isInitiallyOffline = ((CharSequence)this.offlineLocalPath).length() > 0;
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "\u2705 CREATED \u2014 route=" + this.route + " (anime=" + this.initialAnimeId + ", ep=" + this.initialEpisodeNumber + ", lang=" + this.initialLanguageCode + ", offline=" + isInitiallyOffline + ")";
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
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
                        if (this.this$0.appSettingsRepository.observeSettings().collect(new FlowCollector(this.this$0){
                            private /* synthetic */ PlayerViewModel this$0;
                            {
                                void var1_1;
                                this.this$0 = var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object emit$43d7240e$212626dd(AppSettings settings) {
                                void var1_1;
                                PlayerViewModel.access$setCachedSettings$p(this.this$0, settings);
                                this.this$0._appSettings.setValue((Object)var1_1);
                                return Unit.INSTANCE;
                            }
                        }, (Continuation)this) != object) return Unit.INSTANCE;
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
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private Object L$0;
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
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
                        Ref.ObjectRef previous = new Ref.ObjectRef();
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        this.label = 1;
                        if (this.this$0.networkMonitor.getState().collect(new FlowCollector((Ref.ObjectRef<NetworkState>)previous, this.this$0){
                            private /* synthetic */ Ref.ObjectRef<NetworkState> $previous;
                            private /* synthetic */ PlayerViewModel this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.$previous = var1_1;
                                this.this$0 = var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object emit$163519bd$60e92dec(NetworkState current) {
                                if (!current.isDetermined()) {
                                    return Unit.INSTANCE;
                                }
                                NetworkState old = (NetworkState)this.$previous.element;
                                this.$previous.element = current;
                                if (old == null || !current.isAvailable()) {
                                    return Unit.INSTANCE;
                                }
                                if (!old.isAvailable()) {
                                    this.this$0.onNetworkRestored();
                                } else if (old.getTransport() != current.getTransport() || !Intrinsics.areEqual((Object)old.getIdentity(), (Object)current.getIdentity())) {
                                    void var1_1;
                                    void var2_2;
                                    this.this$0.onNetworkChanged(var2_2.getTransport().name(), var1_1.getTransport().name());
                                }
                                return Unit.INSTANCE;
                            }
                        }, (Continuation)this) != object) throw new KotlinNothingValueException();
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        Ref.ObjectRef cfr_ignored_0 = (Ref.ObjectRef)this.L$0;
                        ResultKt.throwOnFailure((Object)var1_1);
                        throw new KotlinNothingValueException();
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
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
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
                        if (this.this$0.premiumEntitlement.isPremium().collect(new FlowCollector(this.this$0){
                            private /* synthetic */ PlayerViewModel this$0;
                            {
                                void var1_1;
                                this.this$0 = var1_1;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object emit(boolean isEntitled, Continuation<? super Unit> $completion) {
                                block17: {
                                    if (!($completion instanceof emit.1)) ** GOTO lbl-1000
                                    var5_4 /* !! */  = $completion;
                                    if ((var5_4 /* !! */ .label & -2147483648) != 0) {
                                        var5_4 /* !! */ .label -= -2147483648;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        $continuation = new ContinuationImpl(this, $completion){
                                            boolean Z$0;
                                            Object L$0;
                                            Object L$1;
                                            /* synthetic */ Object result;
                                            private /* synthetic */ 1<T> this$0;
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
                                                return this.this$0.emit(false, (Continuation<Unit>)((Continuation)this));
                                            }
                                        };
                                    }
                                    $result = $continuation.result;
                                    var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch ($continuation.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            if (isEntitled) {
                                                PlayerViewModel.access$discardPendingAdIfExempt(this.this$0);
                                            }
                                            if (PlayerViewModel.access$getSessionManager$p(this.this$0).isLoggedIn() && isEntitled) break block17;
                                            PlayerViewModel.access$setRawServers$p(this.this$0, PlayerViewModel.access$allowedPlayerServers(this.this$0, PlayerViewModel.access$getRawServers$p(this.this$0)));
                                            if (!PlayerViewModel.access$isPlaybackServerAllowed(this.this$0, "Gamma")) {
                                                $continuation.Z$0 = isEntitled;
                                                $continuation.label = 1;
                                                if (this.this$0.getStreamCache().removeServer("Gamma", (Continuation<? super Unit>)$continuation) == var6_6) {
                                                    return var6_6;
                                                }
                                            }
                                            ** GOTO lbl25
                                        }
                                        case 1: {
                                            isEntitled = $continuation.Z$0;
                                            ResultKt.throwOnFailure((Object)$result);
lbl25:
                                            // 2 sources

                                            $continuation.Z$0 = isEntitled;
                                            $continuation.label = 2;
                                            if (PlayerViewModel.access$updateCachedState(this.this$0, (Continuation)$continuation) == var6_6) {
                                                return var6_6;
                                            }
                                            ** GOTO lbl33
                                        }
                                        case 2: {
                                            isEntitled = $continuation.Z$0;
                                            ResultKt.throwOnFailure((Object)$result);
lbl33:
                                            // 2 sources

                                            v0 = ((PlayerUiState)PlayerViewModel.access$get_uiState$p(this.this$0).getValue()).getCurrentServer();
                                            v1 = v0 != null ? v0.getServerName() : null;
                                            if (v1 == null) {
                                                v1 = "";
                                            }
                                            if (PlayerViewModel.access$isPlaybackServerAllowed(this.this$0, v1)) break block17;
                                            state = (PlayerUiState)PlayerViewModel.access$get_uiState$p(this.this$0).getValue();
                                            var3_7 = this.this$0;
                                            $continuation.L$0 = state;
                                            $continuation.L$1 = var3_7;
                                            $continuation.Z$0 = isEntitled;
                                            $continuation.label = 3;
                                            v2 = this.this$0.getStreamCache().getServers(state.getSelectedLanguage(), (Continuation<? super List<ResolvedServer>>)$continuation);
                                            if (v2 == var6_6) {
                                                return var6_6;
                                            }
                                            ** GOTO lbl54
                                        }
                                        case 3: {
                                            isEntitled = $continuation.Z$0;
                                            var3_7 = (PlayerViewModel)$continuation.L$1;
                                            state = (PlayerUiState)$continuation.L$0;
                                            ResultKt.throwOnFailure((Object)$result);
                                            v2 = $result;
lbl54:
                                            // 2 sources

                                            if ((fallback = (ResolvedServer)CollectionsKt.firstOrNull((List)PlayerViewModel.access$allowedResolvedServers(var3_7, (List)v2))) == null) ** GOTO lbl57
                                            PlayerViewModel.access$switchToPlaybackServer(this.this$0, fallback);
                                            break block17;
lbl57:
                                            // 1 sources

                                            if (!(((Collection)PlayerViewModel.access$getRawServers$p(this.this$0)).isEmpty() == false)) break;
                                            $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)state);
                                            $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)fallback);
                                            $continuation.Z$0 = isEntitled;
                                            $continuation.label = 4;
                                            if (PlayerViewModel.extractAndPlay$default$37b2d285(this.this$0, PlayerViewModel.access$getRawServers$p(this.this$0), state.getSelectedLanguage(), false, false, null, (Continuation)$continuation, 24) == var6_6) {
                                                return var6_6;
                                            }
                                            ** GOTO lbl73
                                        }
                                        case 4: {
                                            $continuation.Z$0;
                                            (ResolvedServer)$continuation.L$1;
                                            (PlayerUiState)$continuation.L$0;
                                            ResultKt.throwOnFailure((Object)$result);
lbl73:
                                            // 2 sources

                                            return Unit.INSTANCE;
                                        }
                                    }
                                    PlayerViewModel.access$getPlatformPlayer$p(this.this$0).stop();
                                    $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                                    do {
                                        prevValue$iv = $this$update$iv.getValue();
                                        current = (PlayerUiState)prevValue$iv;
                                        var4_5 = MapsKt.emptyMap();
                                        var5_4 /* !! */  = new PlayerError.AllServersFailed("No hay servidores disponibles para esta cuenta");
                                        nextValue$iv = PlayerUiState.copy$default$d738bed(current, false, null, null, var4_5, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, (PlayerError)var5_4 /* !! */ , null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524318);
                                    } while (!$this$update$iv.compareAndSet((Object)var2_3, (Object)var3_7));
                                }
                                return Unit.INSTANCE;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }, (Continuation)this) != object) throw new KotlinNothingValueException();
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        throw new KotlinNothingValueException();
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
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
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
                        if (this.this$0.sessionManager.getSessionState().collect(new FlowCollector(this.this$0){
                            private /* synthetic */ PlayerViewModel this$0;
                            {
                                void var1_1;
                                this.this$0 = var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object emit$1a7ade52$768bd783(SessionState session) {
                                void var1_1;
                                PlayerViewModel.access$discardPendingAdIfExempt(this.this$0);
                                if (!(var1_1 instanceof SessionState.Loading) && !this.this$0.sessionManager.isPremium() && ((PlayerUiState)this.this$0._uiState.getValue()).isOfflineMode() && ((PlayerUiState)this.this$0._uiState.getValue()).getStreamUrl() != null) {
                                    this.this$0.saveProgress();
                                    PlayerViewModel.access$stopUnauthorizedDownload(this.this$0);
                                }
                                return Unit.INSTANCE;
                            }
                        }, (Continuation)this) != object) throw new KotlinNothingValueException();
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        throw new KotlinNothingValueException();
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
        if (n != 0) {
            void var3_7;
            void var2_5;
            $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Debug;
            if (var2_5.getConfig().getMinSeverity().compareTo((Enum)var3_7) <= 0) {
                String cfr_ignored_1 = "\ud83d\udd07 Offline mode: " + this.offlineLocalPath;
            }
            PlayerViewModel playerViewModel2 = this;
            n = 16;
            PlayerViewModel playerViewModel3 = null;
            String string3 = this.offlineLocalPath;
            String string4 = this.initialLanguageCode;
            int n2 = this.initialEpisodeNumber;
            int n3 = playerViewModel2.initialAnimeId;
            playerViewModel3 = playerViewModel2;
            playerViewModel2.loadOfflineEpisode(n3, n2, string4, string3, null);
        } else {
            PlayerViewModel playerViewModel4 = this;
            playerViewModel4.loadEpisode(playerViewModel4.initialAnimeId, this.initialEpisodeNumber, this.initialLanguageCode);
        }
        PlayerViewModel playerViewModel5 = this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)playerViewModel5), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(playerViewModel5, null){
            private int I$0;
            private EpisodeCompletionWriteGate L$0$5f790d9c;
            private Object L$1;
            private Object L$2;
            private Object L$3;
            private boolean Z$0;
            private boolean Z$1;
            private long J$0;
            private long J$1;
            private float F$0;
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                block16: {
                    block17: {
                        block15: {
                            block14: {
                                block13: {
                                    var15_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            logCounter = 0;
                                            completionWriteGate = new EpisodeCompletionWriteGate();
lbl7:
                                            // 17 sources

                                            while (true) {
                                                this.L$0$5f790d9c = completionWriteGate;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.L$3 = null;
                                                this.I$0 = logCounter;
                                                this.label = 1;
                                                if (DelayKt.delay((long)1000L, (Continuation)((Continuation)this)) == var15_2) {
                                                    return var15_2;
                                                }
                                                ** GOTO lbl21
                                                break;
                                            }
                                        }
                                        case 1: {
                                            logCounter = this.I$0;
                                            completionWriteGate = this.L$0$5f790d9c;
                                            ResultKt.throwOnFailure((Object)$result);
lbl21:
                                            // 2 sources

                                            if ((ui = (PlayerUiState)PlayerViewModel.access$get_uiState$p(this.this$0).getValue()).isLoading() || ui.getStreamUrl() == null || ui.getError() != null) ** GOTO lbl7
                                            if (!PlayerViewModel.access$isCastingActive(this.this$0)) ** GOTO lbl30
                                            fallbackDuration = ((PlaybackState)PlayerViewModel.access$getPlatformPlayer$p(this.this$0).getState().getValue()).getDurationMs();
                                            currentDuration = PlayerViewModel.access$getCastDurationMs(this.this$0) > 0L ? PlayerViewModel.access$getCastDurationMs(this.this$0) : fallbackDuration;
                                            if (currentDuration <= 0L) ** GOTO lbl7
                                            currentPosition = PlayerViewModel.access$getCastPositionMs(this.this$0);
                                            isPlayingFlag = PlayerViewModel.access$getCastPlayback$p(this.this$0).isPlaying();
                                            isEndedFlag = PlayerViewModel.access$getCastPlayback$p(this.this$0).isFinished();
                                            ** GOTO lbl36
lbl30:
                                            // 1 sources

                                            state = (PlaybackState)PlayerViewModel.access$getPlatformPlayer$p(this.this$0).getState().getValue();
                                            if (state.getDurationMs() <= 0L) ** GOTO lbl7
                                            currentPosition = state.getPositionMs();
                                            currentDuration = state.getDurationMs();
                                            isPlayingFlag = state.isPlaying();
                                            isEndedFlag = state.isEnded();
lbl36:
                                            // 2 sources

                                            progress = (float)currentPosition / (float)currentDuration * 100.0f;
                                            if (logCounter++ % 5 == 0) {
                                                var12_14 = PlayerViewModel.access$getLog$p(this.this$0);
                                                var6_7 = this.this$0;
                                                $this$iv.getTag();
                                                $this$iv = $this$iv;
                                                severity$iv$iv = Severity.Debug;
                                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                                    "\ud83d\udcca Progress: " + (int)progress + "% (" + currentPosition / 1000L + "s/" + currentDuration / 1000L + "s) isEnded=" + (isEndedFlag != false) + " isPlaying=" + (isPlayingFlag != false) + " countdownCancelled=" + PlayerViewModel.access$getCountdownCancelled$p(var6_7) + " hasNext=" + ui.getHasNextEpisode() + " countdown=" + ui.getCountdownSeconds() + " isCasting=" + PlayerViewModel.access$isCastingActive(var6_7);
                                                }
                                            }
                                            if (PlayerViewModel.access$getCachedSettings$p(this.this$0) == null) ** GOTO lbl7
                                            if (!isEndedFlag) break block13;
                                            if (completionWriteGate.shouldWrite(ui.getAnimeId(), ui.getEpisodeNumber(), true)) {
                                                PlayerViewModel.access$saveProgressAtPosition(this.this$0, 0L, currentDuration, true);
                                            }
                                            nextEpisode = ui.getNextEpisodeNumber();
                                            if (!settings.getAutoPlayNextEpisode() || nextEpisode == null || ui.getCountdownSeconds() != null || PlayerViewModel.access$getAutomaticAdvanceRequested$p(this.this$0)) break;
                                            $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                                            $this$iv.getTag();
                                            $this$iv = (BaseLogger)$this$iv;
                                            severity$iv$iv = Severity.Debug;
                                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                            this.this$0.cancelCountdown();
                                            PlayerViewModel.access$setAutomaticAdvanceRequested$p(this.this$0, true);
                                            this.L$0$5f790d9c = completionWriteGate;
                                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)ui);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable((Object)settings);
                                            this.L$3 = SpillingKt.nullOutSpilledVariable((Object)nextEpisode);
                                            this.I$0 = logCounter;
                                            this.Z$0 = isEndedFlag;
                                            this.Z$1 = isPlayingFlag;
                                            this.J$0 = currentPosition;
                                            this.J$1 = currentDuration;
                                            this.F$0 = progress;
                                            this.label = 2;
                                            if (PlayerViewModel.requestEpisodeChangeTargetInternal$default$1f1cd5d4(this.this$0, nextEpisode, 0L, (Continuation)this, 2) == var15_2) {
                                                return var15_2;
                                            }
                                            ** GOTO lbl7
                                        }
                                        case 2: {
                                            logCounter = this.I$0;
                                            (Integer)this.L$3;
                                            (AppSettings)this.L$2;
                                            (PlayerUiState)this.L$1;
                                            completionWriteGate = this.L$0$5f790d9c;
                                            ResultKt.throwOnFailure((Object)ui);
                                            ** GOTO lbl7
                                        }
                                    }
                                    $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                                    $this$iv.getTag();
                                    $this$iv = (BaseLogger)$this$iv;
                                    severity$iv$iv = Severity.Debug;
                                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) > 0) ** GOTO lbl7
                                    "\ud83d\udd1a isEnded \u2192 progress reset to 0, autoPlay=" + settings.getAutoPlayNextEpisode() + ", hasNext=" + ui.getHasNextEpisode();
                                    ** GOTO lbl7
                                }
                                completionWriteGate.shouldWrite(ui.getAnimeId(), ui.getEpisodeNumber(), false);
                                v0 = ui.getNextEpisodeNumber();
                                if (v0 != null) break block14;
                                ** GOTO lbl7
                            }
                            nextEpisode = v0;
                            if (!settings.getAutoPlayNextEpisode()) ** GOTO lbl7
                            if (PlayerViewModel.access$isCastingActive(this.this$0) || isPlayingFlag) break block15;
                            if (PlayerViewModel.access$getCountdownJob$p(this.this$0) != null) {
                                this.this$0.cancelCountdown();
                                PlayerViewModel.access$setCountdownCancelled$p(this.this$0, false);
                            }
                            ** GOTO lbl7
                        }
                        if (!(progress >= 97.0f) || PlayerViewModel.access$isCastingActive(this.this$0) && !PlayerViewModel.access$getCastPlayback$p(this.this$0).getCanStartCountdown() || ui.getCountdownSeconds() != null || PlayerViewModel.access$getCountdownJob$p(this.this$0) != null || PlayerViewModel.access$getCountdownCancelled$p(this.this$0) || PlayerViewModel.access$getAutomaticAdvanceRequested$p(this.this$0)) break block16;
                        if (!settings.getShowCountdownOverlay()) break block17;
                        $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                        $this$iv.getTag();
                        $this$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Debug;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "\u23f1 Starting countdown (" + settings.getCountdownDurationSeconds() + "s) at " + (int)progress + "%";
                        }
                        PlayerViewModel.access$startCountdown(this.this$0, settings.getCountdownDurationSeconds(), nextEpisode);
                        ** GOTO lbl7
                    }
                    $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                    ** GOTO lbl7
                }
                if (!(progress < 97.0f)) ** GOTO lbl7
                PlayerViewModel.access$setCountdownCancelled$p(this.this$0, false);
                if (var1_1.getCountdownSeconds() == null) ** GOTO lbl7
                this.this$0.cancelCountdown();
                ** while (true)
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
        playerViewModel5 = this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)playerViewModel5), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(playerViewModel5, null){
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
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
                        if (PlayerViewModel.access$getPlatformPlayer$p(this.this$0).getState().collect(new FlowCollector(this.this$0){
                            private /* synthetic */ PlayerViewModel this$0;
                            {
                                void var1_1;
                                this.this$0 = var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object emit$5f148b98$da8c777(PlaybackState state2) {
                                void var2_2;
                                void var1_1;
                                if (state2.isPlaying() && state2.getError() == null) {
                                    Object prevValue$iv;
                                    PlayerUiState ui;
                                    PlayerUiState nextValue$iv;
                                    void var3_3;
                                    MutableStateFlow $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                                    while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = (ui = (PlayerUiState)(prevValue$iv = $this$update$iv.getValue())).isLoading() && ui.getStreamUrl() != null ? PlayerUiState.copy$default$d738bed(ui, false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -4) : ui))) {
                                    }
                                    PlayerViewModel.access$setLinkExpirationRetryCount$p(this.this$0, 0);
                                    PlayerViewModel.access$setManifestRecoveryRetryCount$p(this.this$0, 0);
                                }
                                PlaybackError playbackError = var1_1.getError();
                                if (playbackError == null) {
                                    return Unit.INSTANCE;
                                }
                                PlaybackError err = playbackError;
                                PlayerViewModel.access$getPlatformPlayer$p(this.this$0).clearError();
                                this.this$0.onPlaybackError(err.getCode(), var2_2.getMessage());
                                return Unit.INSTANCE;
                            }
                        }, (Continuation)this) != object) throw new KotlinNothingValueException();
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        throw new KotlinNothingValueException();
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
        playerViewModel5 = this;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)playerViewModel5), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(playerViewModel5, null){
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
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
                        if (FlowKt.collectLatest((Flow)FlowKt.distinctUntilChanged((Flow)FlowKt.combine((Flow)((Flow)this.this$0.getPlaybackState()), (Flow)((Flow)this.this$0.getUiState()), (Flow)((Flow)PlayerViewModel.access$getNetworkMonitor$p(this.this$0).getState()), (Function4)((Function4)new SuspendFunction(this.this$0){
                            {
                                super(4, (Object)var1_1, PlayerViewModel.class, "stalledEpsilonUrl", "stalledEpsilonUrl(Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;)Ljava/lang/String;", 4);
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke$3ec871c2(PlaybackState p0, PlayerUiState p1, NetworkState p2) {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                return PlayerViewModel.access$stalledEpsilonUrl((PlayerViewModel)((Object)this.receiver), (PlaybackState)var1_1, (PlayerUiState)var2_2, (NetworkState)var3_3);
                            }
                        }))), (Function2)((Function2)new Function2<String, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ PlayerViewModel this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                super(2, (Continuation)var2_2);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object $result) {
                                var2_2 = (String)this.L$0;
                                var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        if (url == null) {
                                            return Unit.INSTANCE;
                                        }
                                        this.L$0 = url;
                                        this.label = 1;
                                        if (DelayKt.delay((long)20000L, (Continuation)((Continuation)this)) == var3_3) {
                                            return var3_3;
                                        }
                                        ** GOTO lbl15
                                    }
                                    case 1: {
                                        ResultKt.throwOnFailure((Object)var1_1);
lbl15:
                                        // 2 sources

                                        if (!Intrinsics.areEqual((Object)PlayerViewModel.access$stalledEpsilonUrl(this.this$0, (PlaybackState)this.this$0.getPlaybackState().getValue(), (PlayerUiState)this.this$0.getUiState().getValue(), (NetworkState)PlayerViewModel.access$getNetworkMonitor$p(this.this$0).getState().getValue()), (Object)var2_2) || PlayerViewModel.access$getPendingServerFallback$p(this.this$0) != null || PlayerViewModel.access$isCastingActive(this.this$0)) {
                                            return Unit.INSTANCE;
                                        }
                                        PlayerViewModel.access$getAdManager$p(this.this$0);
                                        PlayerViewModel.access$getPlatformPlayer$p(this.this$0).pause();
                                        this.this$0.onPlaybackError(-3, "\u00c9psilon lleva 20 segundos sin poder continuar el v\u00eddeo.");
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                observeEpsilonRebuffering.2 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(String p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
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
        this.speedBoostToken = new Object();
    }

    private /* synthetic */ PlayerViewModel(PlayerKey playerKey, PlayerRepository playerRepository, AnimeRepository animeRepository, EpisodeRepository episodeRepository, UserListsRepository userListsRepository, AppSettingsRepository appSettingsRepository, DownloadRepository downloadRepository, StreamExtractor streamExtractor, PlatformPlayer platformPlayer, AdManager adManager, SessionManager sessionManager, PremiumEntitlementAuthorizer premiumEntitlementAuthorizer, AuthRepository authRepository, EpisodeAdGateManager episodeAdGateManager, ApplicationScope applicationScope, NetworkMonitor networkMonitor, StreamCache streamCache, ChristmasGiftGate christmasGiftGate, int n) {
        if ((n & 0x10000) != 0) {
            streamCache = new StreamCache();
        }
        if ((n & 0x20000) != 0) {
            christmasGiftGate = null;
        }
        this(playerKey, playerRepository, animeRepository, episodeRepository, userListsRepository, appSettingsRepository, downloadRepository, streamExtractor, platformPlayer, adManager, sessionManager, premiumEntitlementAuthorizer, authRepository, episodeAdGateManager, applicationScope, networkMonitor, streamCache, christmasGiftGate);
    }

    public final StreamCache getStreamCache() {
        return this.streamCache;
    }

    public final StateFlow<PlayerUiState> getUiState() {
        return this.uiState;
    }

    public final SharedFlow<PlayerEvent> getEvents() {
        return this.events;
    }

    public final StateFlow<Boolean> getCanSpendPoints() {
        return this.canSpendPoints;
    }

    public final StateFlow<PlaybackState> getPlaybackState() {
        return this.playbackState;
    }

    private StateFlow<AppSettings> getAppSettings() {
        return this.appSettings;
    }

    private boolean isPremium() {
        return this.premiumEntitlement.hasValidEntitlement();
    }

    private final boolean isExemptFromEpisodeAds() {
        block4: {
            block3: {
                if (this.sessionManager.isExemptFromEpisodeAds() || this.premiumEntitlement.hasValidEntitlement()) break block3;
                ChristmasGiftGate christmasGiftGate = this.christmasGift;
                boolean bl = christmasGiftGate != null ? christmasGiftGate.isActive() : false;
                if (!bl) break block4;
            }
            return true;
        }
        return false;
    }

    private final void discardPendingAdIfExempt() {
        if (this.adState == AdState.LOADING && !((PlayerUiState)this._uiState.getValue()).getAdInProgress() && this.isExemptFromEpisodeAds()) {
            this.cancelPendingAdOnExit();
            this.resumeAfterAd$KawaiiAnimesKMP_composeApp();
        }
    }

    /*
     * WARNING - void declaration
     */
    private final boolean isServerAllowed(String serverName) {
        void var1_1;
        return ServerAccessPolicy.INSTANCE.isServerAllowed((String)var1_1, this.sessionManager.isLoggedIn(), this.premiumEntitlement.hasValidEntitlement());
    }

    /*
     * WARNING - void declaration
     */
    private final boolean isPlaybackServerAllowed(String serverName) {
        void var1_1;
        return ServerAccessPolicy.INSTANCE.isPlaybackServerAllowed((String)var1_1, this.sessionManager.isLoggedIn(), this.premiumEntitlement.hasValidEntitlement());
    }

    /*
     * WARNING - void declaration
     */
    private final List<ServerPlayer> allowedPlayerServers(List<ServerPlayer> servers) {
        void var2_2;
        Object object;
        servers = servers;
        Collection destination$iv$iv = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            void var3_3;
            Object element$iv$iv = object.next();
            ServerPlayer it = (ServerPlayer)element$iv$iv;
            if (!this.isPlaybackServerAllowed(it.getServerName())) continue;
            destination$iv$iv.add(var3_3);
        }
        object = (List)var2_2;
        return CollectionsKt.sortedWith((Iterable)object, (Comparator)new Comparator(){

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var1_1;
                Comparable comparable;
                ServerPlayer it = (ServerPlayer)a;
                Comparable comparable2 = Boolean.valueOf(ServerAccessPolicy.isFallbackOnly(it.getServerName()));
                it = (ServerPlayer)((Object)comparable);
                comparable = comparable2;
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Boolean.valueOf(ServerAccessPolicy.isFallbackOnly(var1_1.getServerName())));
            }
        });
    }

    /*
     * WARNING - void declaration
     */
    private final boolean hasPlaybackFailed(String serverName, String language) {
        void var2_2;
        void var1_1;
        String string2 = var1_1.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        return this.failedPlaybackSources.contains(TuplesKt.to((Object)var2_2, (Object)string2));
    }

    private static /* synthetic */ boolean hasPlaybackFailed$default$9ee99f7(PlayerViewModel playerViewModel, String string2, String string3, int n) {
        string3 = ((PlayerUiState)playerViewModel._uiState.getValue()).getSelectedLanguage();
        return playerViewModel.hasPlaybackFailed(string2, string3);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final List<ResolvedServer> allowedResolvedServers(List<ResolvedServer> servers) {
        servers /* !! */  = servers /* !! */ ;
        destination$iv$iv = new ArrayList<E>();
        var1_1 = var1_1.iterator();
        while (var1_1.hasNext()) {
            element$iv$iv = var1_1.next();
            it = (ResolvedServer)element$iv$iv;
            if (!this.isPlaybackServerAllowed(it.getServerName())) ** GOTO lbl-1000
            var4_5 = 2;
            var6_7 = null;
            var4_4 = this;
            var5_6 = it.getServerName();
            if (!var4_4.hasPlaybackFailed(var5_6, var6_7 = ((PlayerUiState)var4_4._uiState.getValue()).getSelectedLanguage())) {
                v0 = true;
            } else lbl-1000:
            // 2 sources

            {
                v0 = false;
            }
            if (!v0) continue;
            destination$iv$iv.add(var3_3);
        }
        var1_1 = (List)var2_2;
        return CollectionsKt.sortedWith((Iterable)var1_1, (Comparator)new Comparator(){

            /*
             * WARNING - void declaration
             */
            public final int compare(T a, T b) {
                void var1_1;
                Comparable comparable;
                ResolvedServer it = (ResolvedServer)a;
                Comparable comparable2 = Boolean.valueOf(ServerAccessPolicy.isFallbackOnly(it.getServerName()));
                it = (ResolvedServer)((Object)comparable);
                comparable = comparable2;
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Boolean.valueOf(ServerAccessPolicy.isFallbackOnly(var1_1.getServerName())));
            }
        });
    }

    /*
     * WARNING - void declaration
     */
    private final Object extractForPlayback(ServerPlayer server, Continuation<? super ExtractionResult> $completion) {
        void var2_2;
        void var1_1;
        if (ServerAccessPolicy.isFallbackOnly(server.getServerName())) {
            return this.extractorService.extractPlaybackFallback(server, $completion);
        }
        return this.extractorService.extractStream((ServerPlayer)var1_1, (Continuation<? super ExtractionResult>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public final void requestEpisodeChangeTarget(int targetEpisode) {
        void var1_1;
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (int)var1_1, null){
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ int $targetEpisode;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$targetEpisode = var2_2;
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
                        if (PlayerViewModel.requestEpisodeChangeTargetInternal$default$1f1cd5d4(this.this$0, this.$targetEpisode, 0L, (Continuation)this, 2) != object) return Unit.INSTANCE;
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
    }

    /*
     * Unable to fully structure code
     */
    private final Object requestEpisodeChangeTargetInternal(int targetEpisode, long expectedGeneration, Continuation<? super Unit> $completion) {
        block30: {
            block29: {
                block28: {
                    block27: {
                        if (!($completion instanceof requestEpisodeChangeTargetInternal.1)) ** GOTO lbl-1000
                        var11_5 = $completion;
                        if ((var11_5.label & -2147483648) != 0) {
                            var11_5.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, $completion){
                                int I$0;
                                int I$1;
                                int I$2;
                                long J$0;
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                Object L$4;
                                /* synthetic */ Object result;
                                private /* synthetic */ PlayerViewModel this$0;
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
                                    return PlayerViewModel.access$requestEpisodeChangeTargetInternal(this.this$0, 0, 0L, (Continuation)this);
                                }
                            };
                        }
                        $result = $continuation.result;
                        var12_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch ($continuation.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                animeId = ((PlayerUiState)this._uiState.getValue()).getAnimeId();
                                break;
                            }
                            case 1: {
                                $continuation.I$1;
                                $continuation.J$0;
                                $continuation.I$0;
                                ResultKt.throwOnFailure((Object)$result);
                                return Unit.INSTANCE;
                            }
                        }
                        session = (SessionState)this.sessionManager.getSessionState().getValue();
                        if (this.premiumEntitlement.hasValidEntitlement()) break block27;
                        v0 = this.christmasGift;
                        v1 = v0 != null ? v0.isActive() : false;
                        if (!v1) break block28;
                    }
                    if (expectedGeneration == this.countdownGeneration) {
                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)session);
                        $continuation.I$0 = targetEpisode;
                        $continuation.J$0 = expectedGeneration;
                        $continuation.I$1 = animeId;
                        $continuation.label = 2;
                        if (this._events.emit((Object)new PlayerEvent.ProceedEpisodeChange(targetEpisode), (Continuation)$continuation) == var12_7) {
                            return var12_7;
                        }
                    }
                    ** GOTO lbl48
                    {
                        case 2: {
                            $continuation.I$1;
                            $continuation.J$0;
                            $continuation.I$0;
                            (SessionState)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
lbl48:
                            // 2 sources

                            return Unit.INSTANCE;
                        }
                    }
                }
                if (expectedGeneration != this.countdownGeneration) {
                    return Unit.INSTANCE;
                }
                downloadedLanguage = LanguageMapper.toDownloadInt(((PlayerUiState)this._uiState.getValue()).getSelectedLanguage());
                if (!this.sessionManager.isPremium() || downloadedLanguage == null) break block29;
                $continuation.L$0 = session;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)downloadedLanguage);
                $continuation.I$0 = targetEpisode;
                $continuation.J$0 = expectedGeneration;
                $continuation.I$1 = animeId;
                $continuation.label = 3;
                v2 = this.downloadRepository.getCompletedDownloadPath(animeId, targetEpisode, downloadedLanguage, (Continuation<? super String>)$continuation);
                if (v2 == var12_7) {
                    return var12_7;
                }
                ** GOTO lbl72
                {
                    case 3: {
                        animeId = $continuation.I$1;
                        expectedGeneration = $continuation.J$0;
                        targetEpisode = $continuation.I$0;
                        downloadedLanguage = (Integer)$continuation.L$1;
                        session = (SessionState)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl72:
                        // 2 sources

                        if (v2 == null || expectedGeneration != this.countdownGeneration || !this.sessionManager.isPremium()) break;
                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)session);
                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)downloadedLanguage);
                        $continuation.I$0 = targetEpisode;
                        $continuation.J$0 = expectedGeneration;
                        $continuation.I$1 = animeId;
                        $continuation.label = 4;
                        if (this._events.emit((Object)new PlayerEvent.ProceedEpisodeChange(targetEpisode), (Continuation)$continuation) == var12_7) {
                            return var12_7;
                        }
                        ** GOTO lbl94
                    }
                    case 4: {
                        $continuation.I$1;
                        $continuation.J$0;
                        $continuation.I$0;
                        (Integer)$continuation.L$1;
                        (SessionState)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
lbl94:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
            }
            if (expectedGeneration != this.countdownGeneration) {
                return Unit.INSTANCE;
            }
            current = (SessionState)this.sessionManager.getSessionState().getValue();
            if (!(!(session instanceof SessionState.LoggedIn) || current instanceof SessionState.LoggedIn && Intrinsics.areEqual((Object)((SessionState.LoggedIn)current).getToken(), (Object)((SessionState.LoggedIn)session).getToken()))) {
                return Unit.INSTANCE;
            }
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)session);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)downloadedLanguage);
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)current);
            $continuation.I$0 = targetEpisode;
            $continuation.J$0 = expectedGeneration;
            $continuation.I$1 = animeId;
            $continuation.label = 5;
            v3 = this.episodeRepository.getEpisode(animeId, targetEpisode, (Continuation<? super Episode>)$continuation);
            if (v3 == var12_7) {
                return var12_7;
            }
            ** GOTO lbl121
            {
                case 5: {
                    animeId = $continuation.I$1;
                    expectedGeneration = $continuation.J$0;
                    targetEpisode = $continuation.I$0;
                    current = (SessionState)$continuation.L$2;
                    downloadedLanguage = (Integer)$continuation.L$1;
                    session = (SessionState)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl121:
                    // 2 sources

                    if ((episode = (Episode)v3) == null) break;
                    $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)session);
                    $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)downloadedLanguage);
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)current);
                    $continuation.L$3 = episode;
                    $continuation.I$0 = targetEpisode;
                    $continuation.J$0 = expectedGeneration;
                    $continuation.I$1 = animeId;
                    $continuation.label = 6;
                    v4 = this.episodeRepository.isPointUnlocked$7899b44e(episode.getId(), $continuation);
                    if (v4 == var12_7) {
                        return var12_7;
                    }
                    ** GOTO lbl144
                }
                case 6: {
                    animeId = $continuation.I$1;
                    expectedGeneration = $continuation.J$0;
                    targetEpisode = $continuation.I$0;
                    episode = (Episode)$continuation.L$3;
                    current = (SessionState)$continuation.L$2;
                    downloadedLanguage = (Integer)$continuation.L$1;
                    session = (SessionState)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl144:
                    // 2 sources

                    if (!((Boolean)v4).booleanValue() && (PlayerViewModel.getRequiresDesktopUnlock() || !episode.getAdRewarded())) break;
                    if (expectedGeneration == this.countdownGeneration) {
                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)session);
                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)downloadedLanguage);
                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)current);
                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)episode);
                        $continuation.I$0 = targetEpisode;
                        $continuation.J$0 = expectedGeneration;
                        $continuation.I$1 = animeId;
                        $continuation.label = 7;
                        if (this._events.emit((Object)new PlayerEvent.ProceedEpisodeChange(targetEpisode), (Continuation)$continuation) == var12_7) {
                            return var12_7;
                        }
                    }
                    ** GOTO lbl173
                }
                case 7: {
                    $continuation.I$1;
                    $continuation.J$0;
                    $continuation.I$0;
                    (Episode)$continuation.L$3;
                    (SessionState)$continuation.L$2;
                    (Integer)$continuation.L$1;
                    (SessionState)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
lbl173:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
            if (expectedGeneration != this.countdownGeneration) {
                return Unit.INSTANCE;
            }
            if (this.sessionManager.isPremium() || this.sessionManager.getSessionState().getValue() instanceof SessionState.Loading) {
                this.cancelCountdown();
                return Unit.INSTANCE;
            }
            $result = this.sessionManager.getSessionState().getValue();
            v5 = $result instanceof SessionState.LoggedIn != false ? (SessionState.LoggedIn)$result : null;
            user = v5 != null ? v5.getUser() : null;
            v6 = points = user != null ? user.getPointKawaii() : 0;
            if (expectedGeneration != this.countdownGeneration) break block30;
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)session);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)downloadedLanguage);
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)current);
            $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)episode);
            $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)user);
            $continuation.I$0 = var1_1;
            $continuation.J$0 = var2_2;
            $continuation.I$1 = animeId;
            $continuation.I$2 = points;
            $continuation.label = 8;
            if (this._events.emit((Object)new PlayerEvent.ShowPointsDialog(targetEpisode, points), (Continuation)$continuation) == var12_7) {
                return var12_7;
            }
            ** GOTO lbl217
            {
                case 8: {
                    $continuation.I$2;
                    $continuation.I$1;
                    $continuation.J$0;
                    $continuation.I$0;
                    (User)$continuation.L$4;
                    (Episode)$continuation.L$3;
                    (SessionState)$continuation.L$2;
                    (Integer)$continuation.L$1;
                    (SessionState)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)var9_6);
lbl217:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object requestEpisodeChangeTargetInternal$default$1f1cd5d4(PlayerViewModel playerViewModel, int n, long l, Continuation continuation, int n2) {
        l = playerViewModel.countdownGeneration;
        return playerViewModel.requestEpisodeChangeTargetInternal(n, l, (Continuation<? super Unit>)continuation);
    }

    /*
     * WARNING - void declaration
     */
    public final void spendPointForTargetEpisode(int targetEpisode) {
        void var1_1;
        Object prevValue$iv;
        PlayerUiState playerUiState;
        PlayerUiState nextValue$iv;
        void var3_3;
        block6: {
            block5: {
                if (((PlayerUiState)this._uiState.getValue()).isSpendingPoint()) {
                    return;
                }
                if (this.sessionManager.isPremium() || this.premiumEntitlement.hasValidEntitlement()) break block5;
                ChristmasGiftGate christmasGiftGate = this.christmasGift;
                boolean bl = christmasGiftGate != null ? christmasGiftGate.isActive() : false;
                if (!bl) break block6;
            }
            this.requestEpisodeChangeTarget(targetEpisode);
            return;
        }
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState = (PlayerUiState)(prevValue$iv = $this$update$iv.getValue()), false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, true, false, -1073741825)))) {
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (int)var1_1, null){
            private Object L$0;
            private Object L$1;
            private PlayerViewModel L$2$5f790d9c;
            private Object L$3;
            private int I$0;
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ int $targetEpisode;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$targetEpisode = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                block23: {
                    var9_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            this.label = 1;
                            v0 = PlayerViewModel.access$getEpisodeRepository$p(this.this$0).getEpisode(((PlayerUiState)PlayerViewModel.access$get_uiState$p(this.this$0).getValue()).getAnimeId(), this.$targetEpisode, (Continuation<? super Episode>)((Continuation)this));
                            if (v0 == var9_2) {
                                return var9_2;
                            }
                            ** GOTO lbl13
                        }
                        case 1: {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl13:
                            // 2 sources

                            episode = (Episode)v0;
                            if (!PlayerViewModel.access$getSessionManager$p(this.this$0).isPremium() && !PlayerViewModel.access$getPremiumEntitlement$p(this.this$0).hasValidEntitlement()) {
                                v1 = PlayerViewModel.access$getChristmasGift$p(this.this$0);
                                v2 = v1 != null ? v1.isActive() : false;
                                if (!v2) break;
                            }
                            $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(var6_11 = (PlayerUiState)prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825)))) {
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)episode);
                            this.label = 2;
                            if (PlayerViewModel.requestEpisodeChangeTargetInternal$default$1f1cd5d4(this.this$0, this.$targetEpisode, 0L, (Continuation)this, 2) == var9_2) {
                                return var9_2;
                            }
                            ** GOTO lbl30
                        }
                        case 2: {
                            (Episode)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
lbl30:
                            // 2 sources

                            return Unit.INSTANCE;
                        }
                    }
                    if (episode != null) break block23;
                    $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = (PlayerUiState)prevValue$iv;
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(nextValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825))));
                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object)episode);
                    this.label = 3;
                    if (PlayerViewModel.access$get_events$p(this.this$0).emit((Object)new PlayerEvent.ShowSnackbar("No se encontr\u00f3 el episodio"), (Continuation)this) == var9_2) {
                        return var9_2;
                    }
                    ** GOTO lbl46
                    {
                        case 3: {
                            (Episode)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
lbl46:
                            // 2 sources

                            return Unit.INSTANCE;
                        }
                    }
                }
                this.L$0 = episode;
                this.label = 4;
                v3 = PlayerViewModel.access$getAuthRepository$p(this.this$0).spendPoint-IoAF18A((Continuation<? super Result<User>>)((Continuation)this));
                if (v3 == var9_2) {
                    return var9_2;
                }
                ** GOTO lbl58
                {
                    case 4: {
                        episode = (Episode)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = ((Result)$result).unbox-impl();
lbl58:
                        // 2 sources

                        var3_6 = v3;
                        var4_14 = this.this$0;
                        var5_9 = this.$targetEpisode;
                        if (!Result.isSuccess-impl((Object)var3_6)) ** GOTO lbl108
                        user = (User)var3_6;
                        PlayerViewModel.access$getSessionManager$p(var4_14).updateCurrentUser(user);
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)episode);
                        this.L$1 = var3_6;
                        this.L$2$5f790d9c = var4_14;
                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)user);
                        this.I$0 = var5_9;
                        this.label = 5;
                        if (PlayerViewModel.access$getEpisodeRepository$p(var4_14).markPointUnlocked(episode.getId(), (Continuation<? super Unit>)this) == var9_2) {
                            return var9_2;
                        }
                        ** GOTO lbl80
                    }
                    case 5: {
                        var5_9 = this.I$0;
                        user = (User)this.L$3;
                        var4_14 = this.L$2$5f790d9c;
                        var3_6 = this.L$1;
                        episode = (Episode)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
lbl80:
                        // 2 sources

                        $this$update$iv = PlayerViewModel.access$get_uiState$p(var4_14);
                        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(var8_16 = (PlayerUiState)prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825)))) {
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)episode);
                        this.L$1 = var3_6;
                        this.L$2$5f790d9c = var4_14;
                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)user);
                        this.I$0 = var5_9;
                        this.label = 6;
                        if (PlayerViewModel.access$get_events$p(var4_14).emit((Object)new PlayerEvent.ProceedEpisodeChange(var5_9), (Continuation)this) == var9_2) {
                            return var9_2;
                        }
                        ** GOTO lbl100
                    }
                    case 6: {
                        var5_9 = this.I$0;
                        (User)this.L$3;
                        var4_14 = this.L$2$5f790d9c;
                        var3_6 = this.L$1;
                        episode = (Episode)this.L$0;
                        ResultKt.throwOnFailure((Object)$this$update$iv);
lbl100:
                        // 2 sources

                        $this$iv = PlayerViewModel.access$getLog$p(var4_14);
                        $this$iv.getTag();
                        $this$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Info;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "\u2705 Punto gastado para ep " + var5_9 + " \u2014 avanzando";
                        }
lbl108:
                        // 4 sources

                        severity$iv$iv = this.this$0;
                        v4 = Result.exceptionOrNull-impl((Object)var3_6);
                        if (v4 == null) break;
                        var5_10 = v4;
                        error = v4;
                        $this$update$iv = PlayerViewModel.access$get_uiState$p(severity$iv$iv);
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = (PlayerUiState)prevValue$iv;
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(nextValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825))));
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                        this.L$1 = var3_6;
                        this.L$2$5f790d9c = severity$iv$iv;
                        this.L$3 = error;
                        this.label = 7;
                        if (PlayerViewModel.access$get_events$p(severity$iv$iv).emit((Object)new PlayerEvent.ShowSnackbar(ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo desbloquear el cap\u00edtulo")), (Continuation)this) == var9_2) {
                            return var9_2;
                        }
                        ** GOTO lbl134
                    }
                    case 7: {
                        (Throwable)this.L$3;
                        severity$iv$iv = this.L$2$5f790d9c;
                        (Episode)this.L$0;
                        ResultKt.throwOnFailure((Object)$this$update$iv);
lbl134:
                        // 2 sources

                        $this$iv = PlayerViewModel.access$getLog$p(severity$iv$iv);
                        $this$iv.getTag();
                        $this$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Error;
                        var1_1.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                        break;
                    }
                }
                return Unit.INSTANCE;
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

    private static boolean getRequiresDesktopUnlock() {
        switch (WhenMappings.$EnumSwitchMapping$0[UpdateInstaller_desktopKt.getUpdatePlatform().ordinal()]) {
            case 1: 
            case 2: 
            case 3: {
                return true;
            }
            case 4: 
            case 5: {
                return false;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    /*
     * WARNING - void declaration
     */
    private void loadEpisode(int animeId, int episodeNumber, String languageCode) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)languageCode, (String)"languageCode");
        this.loadEpisode((int)var1_1, (int)var2_2, (String)var3_3, null);
    }

    /*
     * WARNING - void declaration
     */
    private final void loadEpisode(int animeId, int episodeNumber, String languageCode, Long resumePositionMs) {
        void var2_2;
        void var1_1;
        void var3_3;
        Set set;
        Set set2;
        List list;
        PlayerUiState it;
        PlayerUiState nextValue$iv;
        Object prevValue$iv;
        void this_$iv$iv;
        this.endTemporarySpeedBoost();
        temporarySpeedOwner = null;
        this.castPlayback = new CastPlaybackState(null, null, false, null, 0L, 0L, null, null, null, null, 1023);
        this.localSeekWasRequested = false;
        long l = this.countdownGeneration;
        long generation = this.countdownGeneration = l + 1L;
        this.automaticAdvanceRequested = false;
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "loadEpisode: anime=" + animeId + ", ep=" + episodeNumber + ", lang=" + languageCode;
        }
        this.pendingServerFallback = null;
        Job job2 = this.offlineLanguagesJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Job job3 = this.downloadedLanguagesJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        Job job4 = this.adBlockMonitorJob;
        if (job4 != null) {
            Job.cancel$default((Job)job4, null, (int)1, null);
        }
        Job job5 = this.extractionJob;
        if (job5 != null) {
            Job.cancel$default((Job)job5, null, (int)1, null);
        }
        Job job6 = this.backgroundExtractionJob;
        if (job6 != null) {
            Job.cancel$default((Job)job6, null, (int)1, null);
        }
        Job job7 = this.sameLanguageBackgroundExtractionJob;
        if (job7 != null) {
            Job.cancel$default((Job)job7, null, (int)1, null);
        }
        Job job8 = this.fallbackExtractionJob;
        if (job8 != null) {
            Job.cancel$default((Job)job8, null, (int)1, null);
        }
        Job job9 = this.linkRecoveryJob;
        if (job9 != null) {
            Job.cancel$default((Job)job9, null, (int)1, null);
        }
        this.activeSourceServer = null;
        this.hasMarkedViewed = false;
        this.platformPlayer.stop();
        Job job10 = this.countdownJob;
        if (job10 != null) {
            Job.cancel$default((Job)job10, null, (int)1, null);
        }
        this.countdownJob = null;
        this.countdownCancelled = false;
        this.cancelPendingAdOnExit();
        this.adState = AdState.IDLE;
        this.adRetryCount = 0;
        this.linkExpirationRetryCount = 0;
        this.manifestRecoveryRetryCount = 0;
        this.failedPlaybackSources.clear();
        this.prematureEofRetriedSources.clear();
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(it = (PlayerUiState)prevValue$iv, true, "Cargando servidores...", null, null, null, list = CollectionsKt.emptyList(), languageCode, null, set2 = SetsKt.emptySet(), set = SetsKt.emptySet(), animeId, episodeNumber, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, 1876320392)))) {
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (String)var3_3, (int)var1_1, (int)var2_2, generation, resumePositionMs, null){
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private Object L$5;
            private Ref.ObjectRef L$6$5f790d9c;
            private Object L$7;
            private Object L$8;
            private Object L$9;
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ String $languageCode;
            private /* synthetic */ int $animeId;
            private /* synthetic */ int $episodeNumber;
            private /* synthetic */ long $generation;
            private /* synthetic */ Long $resumePositionMs;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$languageCode = var2_2;
                this.$animeId = var3_3;
                this.$episodeNumber = $episodeNumber;
                this.$generation = $generation;
                this.$resumePositionMs = $resumePositionMs;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                block46: {
                    var14_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            this.label = 1;
                            if (this.this$0.getStreamCache().clear((Continuation<? super Unit>)((Continuation)this)) == var14_2) {
                                return var14_2;
                            }
                            ** GOTO lbl12
                        }
                        case 1: {
                            ResultKt.throwOnFailure((Object)$result);
lbl12:
                            // 2 sources

                            if ((langInt = LanguageMapper.toDownloadInt(this.$languageCode)) == null || !PlayerViewModel.access$getSessionManager$p(this.this$0).isPremium()) ** GOTO lbl37
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)langInt);
                            this.label = 2;
                            v0 = PlayerViewModel.access$getDownloadRepository$p(this.this$0).getCompletedDownloadPath(this.$animeId, this.$episodeNumber, langInt, (Continuation<? super String>)((Continuation)this));
                            if (v0 == var14_2) {
                                return var14_2;
                            }
                            ** GOTO lbl23
                        }
                        case 2: {
                            langInt = (Integer)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl23:
                            // 2 sources

                            downloadedPath = (String)v0;
                            if (this.$generation != PlayerViewModel.access$getCountdownGeneration$p(this.this$0)) {
                                return Unit.INSTANCE;
                            }
                            if (downloadedPath != null) {
                                $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                                $this$iv.getTag();
                                var8_7 = (BaseLogger)$this$iv;
                                severity$iv$iv = Severity.Debug;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                    "\ud83d\udce5 Downloaded file found \u2192 offline playback: " + downloadedPath;
                                }
                                PlayerViewModel.access$loadOfflineEpisode(this.this$0, this.$animeId, this.$episodeNumber, this.$languageCode, downloadedPath, this.$resumePositionMs);
                                return Unit.INSTANCE;
                            }
lbl37:
                            // 3 sources

                            if (PlayerViewModel.access$getNetworkMonitor$p(this.this$0).isOfflineBeforePlayback()) {
                                $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                                while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(var6_15 = (PlayerUiState)prevValue$iv, false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.NoInternet(false), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572868)))) {
                                }
                                return Unit.INSTANCE;
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)langInt);
                            this.label = 3;
                            v1 = PlayerViewModel.access$validateOnlineAdNetwork(this.this$0, this.$animeId, this.$episodeNumber, this.$languageCode, this.$generation, this.$resumePositionMs, (Continuation)this);
                            if (v1 == var14_2) {
                                return var14_2;
                            }
                            ** GOTO lbl52
                        }
                        case 3: {
                            langInt = (Integer)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v1 = $result;
lbl52:
                            // 2 sources

                            if (!((Boolean)v1).booleanValue()) {
                                return Unit.INSTANCE;
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)langInt);
                            this.label = 4;
                            v2 = PlayerViewModel.access$loadEpisodeMetadata(this.this$0, this.$animeId, this.$episodeNumber, this.$generation, (Continuation)this);
                            if (v2 == var14_2) {
                                return var14_2;
                            }
                            ** GOTO lbl64
                        }
                        case 4: {
                            langInt = (Integer)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v2 = $result;
lbl64:
                            // 2 sources

                            if (!((Boolean)v2).booleanValue()) {
                                return Unit.INSTANCE;
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)langInt);
                            this.label = 5;
                            v3 = PlayerViewModel.access$getPlayerRepository$p(this.this$0).getAvailableLanguagesByAnimeNumber(this.$animeId, this.$episodeNumber, (Continuation<? super List<String>>)((Continuation)this));
                            if (v3 == var14_2) {
                                return var14_2;
                            }
                            ** GOTO lbl76
                        }
                        case 5: {
                            langInt = (Integer)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v3 = $result;
lbl76:
                            // 2 sources

                            languages = (List)v3;
                            if (this.$generation != PlayerViewModel.access$getCountdownGeneration$p(this.this$0)) {
                                return Unit.INSTANCE;
                            }
                            $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), nextValue$iv = PlayerUiState.copy$default$d738bed(var7_17 = (PlayerUiState)prevValue$iv, false, null, null, null, null, null, null, languages, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -129))) {
                            }
                            PlayerViewModel.access$observeDownloadedLanguages(this.this$0, this.$animeId, this.$episodeNumber, this.$generation);
                            requested = LanguageMapper.toDbCode(this.$languageCode);
                            prevValue$iv = languages;
                            severity$iv$iv = $this$map$iv;
                            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                            $result = $this$mapTo$iv$iv.iterator();
                            while ($result.hasNext()) {
                                item$iv$iv /* !! */  = $result.next();
                                var13_23 = (String)item$iv$iv /* !! */ ;
                                prevValue$iv = destination$iv$iv;
                                prevValue$iv.add(LanguageMapper.toDbCode((String)p0));
                            }
                            availableCodes = (List)destination$iv$iv;
                            if (availableCodes.contains(requested) || !(((Collection)availableCodes).isEmpty() == false)) break;
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)langInt);
                            this.L$1 = languages;
                            this.L$2 = requested;
                            this.L$3 = availableCodes;
                            this.label = 6;
                            v4 = PlayerViewModel.access$getAppSettingsRepository$p(this.this$0).getPreferredLanguageForAnime(this.$animeId, (Continuation<? super String>)((Continuation)this));
                            ** if (v4 != var14_2) goto lbl108
lbl107:
                            // 1 sources

                            return var14_2;
lbl108:
                            // 1 sources

                            ** GOTO lbl117
                        }
                        case 6: {
                            availableCodes = (List)this.L$3;
                            requested = (String)this.L$2;
                            languages = (List)this.L$1;
                            langInt = (Integer)this.L$0;
                            try {
                                ResultKt.throwOnFailure((Object)$result);
                                v4 = $result;
lbl117:
                                // 2 sources

                                if ((nextValue$iv = (String)v4) != null && (this_$iv$iv = availableCodes.contains(it = ($this$mapTo$iv$iv = nextValue$iv)) != false ? $this$mapTo$iv$iv : null) != null) {
                                    v5 = this_$iv$iv;
                                } else {
                                    v6 = PlayerViewModel.access$getCachedSettings$p(this.this$0);
                                    v5 = v6 != null ? v6.getPreferredLanguage() : null;
                                }
                                nextValue$iv = v5;
                            }
                            catch (CancellationException v7) {
                                this_$iv$iv = v7;
                                throw v7;
                            }
                            catch (Exception e) {
                                $this$mapTo$iv$iv = PlayerViewModel.access$getLog$p(this.this$0);
                                (Throwable)e;
                                $this$iv.getTag();
                                item$iv$iv /* !! */  = (BaseLogger)$this$iv;
                                severity$iv$iv /* !! */  = Severity.Warn;
                                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv /* !! */ );
                                v8 = PlayerViewModel.access$getCachedSettings$p(this.this$0);
                                nextValue$iv = v8 != null ? v8.getPreferredLanguage() : null;
                            }
                            v9 = nextValue$iv;
                            break block46;
                        }
                    }
                    v9 = preferred = null;
                }
                if (this.$generation != PlayerViewModel.access$getCountdownGeneration$p(this.this$0)) {
                    return Unit.INSTANCE;
                }
                languageCandidates = PlayerViewModelKt.buildLanguageFallbackOrder(requested, availableCodes, preferred);
                actualLanguage = new Ref.ObjectRef();
                new Ref.ObjectRef().element = LanguageMapper.toDbCode(this.$languageCode);
                servers = new Ref.ObjectRef();
                new Ref.ObjectRef().element = CollectionsKt.emptyList();
                it = languageCandidates.iterator();
lbl152:
                // 2 sources

                while (it.hasNext()) {
                    candidate = (String)it.next();
                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object)langInt);
                    this.L$1 = languages;
                    this.L$2 = SpillingKt.nullOutSpilledVariable((Object)requested);
                    this.L$3 = SpillingKt.nullOutSpilledVariable((Object)availableCodes);
                    this.L$4 = SpillingKt.nullOutSpilledVariable((Object)preferred);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(languageCandidates);
                    this.L$6$5f790d9c = actualLanguage;
                    this.L$7 = servers;
                    this.L$8 = it;
                    this.L$9 = candidate;
                    this.label = 7;
                    v10 = FlowKt.first(PlayerViewModel.access$getPlayerRepository$p(this.this$0).getPlaybackServersForPlayer(this.$animeId, this.$episodeNumber, candidate), (Continuation)((Continuation)this));
                    if (v10 == var14_2) {
                        return var14_2;
                    }
                    ** GOTO lbl183
                }
                {
                    ** break;
                    case 7: {
                        candidate = (String)this.L$9;
                        it = (Iterator)this.L$8;
                        servers = (Ref.ObjectRef)this.L$7;
                        actualLanguage = this.L$6$5f790d9c;
                        languageCandidates = (List<String>)this.L$5;
                        preferred = (String)this.L$4;
                        availableCodes = (List)this.L$3;
                        requested = (String)this.L$2;
                        languages = (List)this.L$1;
                        langInt = (Integer)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl183:
                        // 2 sources

                        if (!(((Collection)(candidateServers = PlayerViewModel.access$allowedPlayerServers((PlayerViewModel)(severity$iv$iv /* !! */  = this.this$0), p0 = (List)(this_$iv$iv = v10)))).isEmpty() == false)) ** GOTO lbl152
                        actualLanguage.element = candidate;
                        servers.element = candidateServers;
lbl186:
                        // 2 sources

                        PlayerViewModel.access$setRawServers$p(this.this$0, (List)servers.element);
                        if (((List)servers.element).isEmpty()) {
                            $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState)(this_$iv$iv = (PlayerUiState)prevValue$iv), false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.AllServersFailed("No hay servidores disponibles"), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524290))) {
                            }
                            return Unit.INSTANCE;
                        }
                        if (!Intrinsics.areEqual((Object)actualLanguage.element, (Object)LanguageMapper.toDbCode(this.$languageCode))) {
                            $this$update$iv = PlayerViewModel.access$getLog$p(this.this$0);
                            nextValue$iv = this.$languageCode;
                            severity$iv$iv = this.$episodeNumber;
                            $this$iv.getTag();
                            prevValue$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Warn;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "Idioma " + (String)nextValue$iv + " no disponible en ep" + severity$iv$iv + "; fallback autom\u00e1tico a " + actualLanguage.element;
                            }
                        }
                        $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = (PlayerUiState)prevValue$iv;
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState)nextValue$iv, false, null, null, null, null, null, (String)actualLanguage.element, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -65)));
                        $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                        $this$iv.getTag();
                        severity$iv$iv = (BaseLogger)$this$iv;
                        severity$iv$iv /* !! */  = Severity.Debug;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv /* !! */ ) <= 0) {
                            severity$iv$iv /* !! */  = (Iterable)servers.element;
                            $this$iv = ((List)servers.element).size();
                            candidate = $this$map$iv;
                            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                            for (BaseLogger item$iv$iv : $this$mapTo$iv$iv) {
                                item$iv$iv /* !! */  = (ServerPlayer)item$iv$iv /* !! */ ;
                                this_$iv$iv = destination$iv$iv;
                                this_$iv$iv.add(it.getServerName());
                            }
                            this_$iv$iv = (List)var1_1;
                            "Found " + $this$iv + " servers: " + (List)this_$iv$iv;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_3);
                        this.L$1 = languages;
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)requested);
                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)availableCodes);
                        this.L$4 = SpillingKt.nullOutSpilledVariable((Object)preferred);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(languageCandidates);
                        this.L$6$5f790d9c = actualLanguage;
                        this.L$7 = SpillingKt.nullOutSpilledVariable((Object)servers);
                        this.L$8 = null;
                        this.L$9 = null;
                        this.label = 8;
                        if (PlayerViewModel.extractAndPlay$default$37b2d285(this.this$0, (List)servers.element, (String)actualLanguage.element, false, false, this.$resumePositionMs, (Continuation)this, 12) == var14_2) {
                            return var14_2;
                        }
                        ** GOTO lbl257
                    }
                    case 8: {
                        (Ref.ObjectRef)this.L$7;
                        actualLanguage = this.L$6$5f790d9c;
                        (List)this.L$5;
                        (String)this.L$4;
                        (List)this.L$3;
                        (String)this.L$2;
                        languages = (List)this.L$1;
                        (Integer)this.L$0;
                        ResultKt.throwOnFailure((Object)var1_1);
lbl257:
                        // 2 sources

                        var11_26 = (Iterable)var3_4;
                        it = var11_26;
                        destination$iv$iv = new ArrayList<E>();
                        for (T element$iv$iv : $this$filterTo$iv$iv) {
                            var2_3 = (String)element$iv$iv;
                            if (!(Intrinsics.areEqual((Object)var2_3, (Object)actualLanguage.element) == false)) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        otherLanguages = (List)destination$iv$iv;
                        if (((Collection)otherLanguages).isEmpty() == false) {
                            PlayerViewModel.access$launchBackgroundExtractionForLanguages(this.this$0, this.$animeId, this.$episodeNumber, otherLanguages);
                        }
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
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object validateOnlineAdNetwork(int var1_1, int var2_4, String var3_5, long var4_6, Long var6_7, Continuation<? super Boolean> $completion) {
        if (!($completion instanceof validateOnlineAdNetwork.1)) ** GOTO lbl-1000
        var3_5 /* !! */  = $completion;
        if ((var3_5 /* !! */ .label & -2147483648) != 0) {
            var3_5 /* !! */ .label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                long J$0;
                /* synthetic */ Object result;
                private /* synthetic */ PlayerViewModel this$0;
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
                    return PlayerViewModel.access$validateOnlineAdNetwork(this.this$0, 0, 0, null, 0L, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var1_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                return Boxing.boxBoolean((boolean)true);
            }
            case 1: {
                generation = $continuation.J$0;
                episodeNumber = $continuation.I$1;
                animeId = $continuation.I$0;
                resumePositionMs = (Long)$continuation.L$1;
                languageCode = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                initiallyBlocked = (Boolean)$result;
                if (generation != this.countdownGeneration) {
                    return Boxing.boxBoolean((boolean)false);
                }
                if (this.isExemptFromEpisodeAds()) {
                    return Boxing.boxBoolean((boolean)true);
                }
                if (initiallyBlocked) {
                    $this$update$iv = this._uiState;
                    while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(var10_12 = (PlayerUiState)prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, true, null, false, false, -268435458)))) {
                    }
                }
                this.adBlockMonitorJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, generation, initiallyBlocked != false, (int)var1_3, var2_4, var3_5 /* !! */ , resumePositionMs, null){
                    private int label;
                    private /* synthetic */ PlayerViewModel this$0;
                    private /* synthetic */ long $generation;
                    private /* synthetic */ boolean $initiallyBlocked;
                    private /* synthetic */ int $animeId;
                    private /* synthetic */ int $episodeNumber;
                    private /* synthetic */ String $languageCode;
                    private /* synthetic */ Long $resumePositionMs;
                    {
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$generation = var2_2;
                        this.$initiallyBlocked = $initiallyBlocked;
                        this.$animeId = $animeId;
                        this.$episodeNumber = $episodeNumber;
                        this.$languageCode = $languageCode;
                        this.$resumePositionMs = $resumePositionMs;
                        super(2, $completion);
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
                                if (AdNetworkPollingKt.pollAdNetwork((Function0<Boolean>)((Function0)() -> validateOnlineAdNetwork.3.invokeSuspend$lambda$0(this.this$0, this.$generation)), (Function1<? super Continuation<? super Boolean>, ? extends Object>)((Function1)new Function1<Continuation<? super Boolean>, Object>(this.this$0, null){
                                    private int label;
                                    private /* synthetic */ PlayerViewModel this$0;
                                    {
                                        void var2_2;
                                        void var1_1;
                                        this.this$0 = var1_1;
                                        super(1, (Continuation)var2_2);
                                    }

                                    /*
                                     * Unable to fully structure code
                                     */
                                    public final Object invokeSuspend(Object $result) {
                                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure((Object)$result);
                                                if (PlayerViewModel.access$isExemptFromEpisodeAds(this.this$0)) ** GOTO lbl-1000
                                                (Continuation)this;
                                                this.label = 1;
                                                v0 = AdBlockDetector_desktopKt.isDomainBlocked$72b156b5();
                                                if (v0 == var2_2) {
                                                    return var2_2;
                                                }
                                                ** GOTO lbl16
                                            }
                                            case 1: {
                                                ResultKt.throwOnFailure((Object)$result);
                                                v0 = var1_1;
lbl16:
                                                // 2 sources

                                                if (((Boolean)v0).booleanValue() && !PlayerViewModel.access$isExemptFromEpisodeAds(this.this$0)) {
                                                    v1 = true;
                                                } else lbl-1000:
                                                // 2 sources

                                                {
                                                    v1 = false;
                                                }
                                                return Boxing.boxBoolean((boolean)v1);
                                            }
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final Continuation<Unit> create(Continuation<?> $completion) {
                                        void var1_1;
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    private Object invoke(Continuation<? super Boolean> p1) {
                                        void var1_1;
                                        return (this.create((Continuation)var1_1)).invokeSuspend(Unit.INSTANCE);
                                    }
                                }), (Function2<? super Boolean, ? super Continuation<? super Boolean>, ? extends Object>)((Function2)new Function2<Boolean, Continuation<? super Boolean>, Object>(this.this$0, this.$initiallyBlocked, this.$generation, this.$animeId, this.$episodeNumber, this.$languageCode, this.$resumePositionMs, null){
                                    private int label;
                                    private /* synthetic */ boolean Z$0;
                                    private /* synthetic */ PlayerViewModel this$0;
                                    private /* synthetic */ boolean $initiallyBlocked;
                                    private /* synthetic */ long $generation;
                                    private /* synthetic */ int $animeId;
                                    private /* synthetic */ int $episodeNumber;
                                    private /* synthetic */ String $languageCode;
                                    private /* synthetic */ Long $resumePositionMs;
                                    {
                                        void var3_3;
                                        void var2_2;
                                        void var1_1;
                                        this.this$0 = var1_1;
                                        this.$initiallyBlocked = var2_2;
                                        this.$generation = var3_3;
                                        this.$animeId = $animeId;
                                        this.$episodeNumber = $episodeNumber;
                                        this.$languageCode = $languageCode;
                                        this.$resumePositionMs = $resumePositionMs;
                                        super(2, $completion);
                                    }

                                    /*
                                     * Unable to fully structure code
                                     */
                                    public final Object invokeSuspend(Object $result) {
                                        var2_2 = this.Z$0;
                                        var5_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure((Object)$result);
                                                $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                                                while (!$this$update$iv.compareAndSet((Object)var3_4, (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(var4_5 = (PlayerUiState)(prevValue$iv = $this$update$iv.getValue()), false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, blocked != false, null, false, false, -268435457)))) {
                                                }
                                                if (blocked != false && ((PlaybackState)PlayerViewModel.access$getPlatformPlayer$p(this.this$0).getState().getValue()).isPlaying()) {
                                                    PlayerViewModel.access$getPlatformPlayer$p(this.this$0).pause();
                                                }
                                                if (!this.$initiallyBlocked || blocked != false) break;
                                                this.Z$0 = var2_2;
                                                this.label = 1;
                                                if (DelayKt.delay((long)1500L, (Continuation)((Continuation)this)) == var5_3) {
                                                    return var5_3;
                                                }
                                                ** GOTO lbl19
                                            }
                                            case 1: {
                                                ResultKt.throwOnFailure((Object)var1_1);
lbl19:
                                                // 2 sources

                                                if (this.$generation == PlayerViewModel.access$getCountdownGeneration$p(this.this$0)) {
                                                    PlayerViewModel.access$loadEpisode(this.this$0, this.$animeId, this.$episodeNumber, this.$languageCode, this.$resumePositionMs);
                                                }
                                                return Boxing.boxBoolean((boolean)false);
                                            }
                                        }
                                        return Boxing.boxBoolean((boolean)true);
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                        void var1_1;
                                        validateOnlineAdNetwork.3 var2_2;
                                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                                        v0.Z$0 = (Boolean)var1_1;
                                        return (Continuation)var2_2;
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    private Object invoke(boolean p1, Continuation<? super Boolean> p2) {
                                        void var2_2;
                                        void var1_1;
                                        return (this.create((boolean)var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                    }
                                }), (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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

                    /*
                     * WARNING - void declaration
                     */
                    private static final boolean invokeSuspend$lambda$0(PlayerViewModel this$0, long $generation) {
                        PlayerViewModel playerViewModel;
                        void var3_2;
                        void var1_1;
                        PlayerUiState state2 = (PlayerUiState)PlayerViewModel.access$get_uiState$p(this$0).getValue();
                        return var1_1 == PlayerViewModel.access$getCountdownGeneration$p(this$0) && !state2.isOfflineMode() && (var3_2.isAdBlockerDetected() || PlayerViewModel.access$getAdState$p(this$0) != AdState.DONE && !PlayerViewModel.access$isExemptFromEpisodeAds(playerViewModel));
                    }
                }), (int)3, null);
                return Boxing.boxBoolean((boolean)(initiallyBlocked == false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final void observeDownloadedLanguages(int animeId, int episodeNumber, long generation) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.downloadedLanguagesJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (int)var1_1, (int)var2_2, (long)var3_3, null){
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ int $animeId;
            private /* synthetic */ int $episodeNumber;
            private /* synthetic */ long $generation;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animeId = var2_2;
                this.$episodeNumber = var3_3;
                this.$generation = $generation;
                super(2, $completion);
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
                        ResultKt.throwOnFailure($result);
                        $result = PlayerViewModel.access$getDownloadRepository$p(this.this$0).getDownloadsByAnime(this.$animeId);
                        int n = this.$episodeNumber;
                        this.label = 1;
                        if (FlowKt.collectLatest((Flow)FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<List<? extends DownloadedEpisode>>((Flow)var1_1, n){
                            private /* synthetic */ Flow $this_unsafeTransform$inlined;
                            private /* synthetic */ int $episodeNumber$inlined;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                                this.$episodeNumber$inlined = n;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object collect(FlowCollector collector, Continuation $completion) {
                                if (!($completion instanceof observeDownloadedLanguages$1$invokeSuspend$$inlined$map$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        private /* synthetic */ observeDownloadedLanguages$1$invokeSuspend$$inlined$map$1 this$0;
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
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
                                            return this.this$0.collect(null, (Continuation)this);
                                        }
                                    };
                                }
                                $result /* !! */  = $continuation.result;
                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                        $result /* !! */  = $continuation;
                                        $this$unsafeTransform_u24lambda_u240 = collector;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$unsafeTransform_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240, this.$episodeNumber$inlined){
                                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                                            private /* synthetic */ int $episodeNumber$inlined;
                                            {
                                                void var1_1;
                                                this.$this_unsafeFlow = var1_1;
                                                this.$episodeNumber$inlined = n;
                                            }

                                            /*
                                             * Unable to fully structure code
                                             * Could not resolve type clashes
                                             */
                                            public final Object emit(Object value, Continuation $completion) {
                                                if (!($completion instanceof observeDownloadedLanguages$1$invokeSuspend$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                                var3_3 = $completion;
                                                if ((var3_3.label & -2147483648) != 0) {
                                                    var3_3.label -= -2147483648;
                                                } else lbl-1000:
                                                // 2 sources

                                                {
                                                    $continuation = new ContinuationImpl(this, $completion){
                                                        Object L$0;
                                                        /* synthetic */ Object result;
                                                        int label;
                                                        Object L$1;
                                                        Object L$2;
                                                        Object L$3;
                                                        private Object L$4;
                                                        private int I$0;
                                                        private /* synthetic */ observeDownloadedLanguages$1$invokeSuspend$$inlined$map$1$2 this$0;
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
                                                            return this.this$0.emit(null, (Continuation)this);
                                                        }
                                                    };
                                                }
                                                $result /* !! */  = $continuation.result;
                                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch ($continuation.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                                        $result /* !! */  = $continuation;
                                                        var5_5 = value;
                                                        var7_7 = $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                                                        (Continuation)$continuation;
                                                        var8_8 = (List)value;
                                                        var8_8 = (Iterable)var8_8;
                                                        destination$iv$iv = new ArrayList<E>();
                                                        for (E element$iv$iv : $this$filterTo$iv$iv) {
                                                            it = (DownloadedEpisode)element$iv$iv;
                                                            if (!(it.getEpisodeNumber() == this.$episodeNumber$inlined && it.getDownloadStatus() == DownloadStatus.COMPLETED)) continue;
                                                            destination$iv$iv.add(element$iv$iv);
                                                        }
                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                        $continuation.label = 1;
                                                        if (var7_7.emit((Object)((List)destination$iv$iv), (Continuation)$continuation) == var4_4) {
                                                            return var4_4;
                                                        }
                                                        ** GOTO lbl44
                                                    }
                                                    case 1: {
                                                        (FlowCollector)$continuation.L$3;
                                                        $continuation.L$2;
                                                        $continuation.L$1;
                                                        var3_3.L$0;
                                                        ResultKt.throwOnFailure((Object)var2_2);
lbl44:
                                                        // 2 sources

                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                        }, (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl29
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$2;
                                        $continuation.L$1;
                                        (FlowCollector)var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl29:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        })), (Function2)((Function2)new Function2<List<? extends DownloadedEpisode>, Continuation<? super Unit>, Object>(this.$generation, this.this$0, this.$animeId, this.$episodeNumber, null){
                            private Object L$1;
                            private PlayerViewModel L$2$5f790d9c;
                            private Object L$3;
                            private Object L$4;
                            private Object L$5;
                            private Object L$6;
                            private int I$0;
                            private int I$1;
                            private int I$2;
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ long $generation;
                            private /* synthetic */ PlayerViewModel this$0;
                            private /* synthetic */ int $animeId;
                            private /* synthetic */ int $episodeNumber;
                            {
                                void var3_2;
                                void var1_1;
                                this.$generation = var1_1;
                                this.this$0 = var3_2;
                                this.$animeId = $animeId;
                                this.$episodeNumber = $episodeNumber;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object $result) {
                                var2_4 = (List)this.L$0;
                                var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        var5_7 = $this$map$iv = (Iterable)downloads;
                                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                                            it = (DownloadedEpisode)item$iv$iv;
                                            $this$map$iv = destination$iv$iv;
                                            $this$map$iv.add(Boxing.boxInt((int)it.getLanguage()));
                                        }
                                        $this$map$iv = CollectionsKt.distinct((Iterable)((List)destination$iv$iv));
                                        var4_15 = this.this$0;
                                        $this$mapTo$iv$iv = this.$animeId;
                                        destination$iv$iv = this.$episodeNumber;
                                        var7_13 = $this$filter$iv;
                                        destination$iv$iv = new ArrayList<E>();
                                        var9_16 = $this$filterTo$iv$iv.iterator();
lbl21:
                                        // 3 sources

                                        while (var9_16.hasNext()) {
                                            element$iv$iv = var9_16.next();
                                            it = ((Number)element$iv$iv).intValue();
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)downloads);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)$this$filter$iv);
                                            this.L$2$5f790d9c = var4_15;
                                            this.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$filterTo$iv$iv);
                                            this.L$4 = destination$iv$iv;
                                            this.L$5 = var9_16;
                                            this.L$6 = element$iv$iv;
                                            this.I$0 = $this$mapTo$iv$iv;
                                            this.I$1 = destination$iv$iv;
                                            this.I$2 = it;
                                            this.label = 1;
                                            v0 = PlayerViewModel.access$getDownloadRepository$p(var4_15).getCompletedDownloadPath($this$mapTo$iv$iv, destination$iv$iv, it, (Continuation<? super String>)this);
                                            if (v0 == var11_5) {
                                                return var11_5;
                                            }
                                            ** GOTO lbl52
                                        }
                                        break;
                                    }
                                    case 1: {
                                        destination$iv$iv = this.I$1;
                                        $this$mapTo$iv$iv = this.I$0;
                                        element$iv$iv = this.L$6;
                                        var9_16 = (Iterator<T>)this.L$5;
                                        destination$iv$iv = (Collection)this.L$4;
                                        $this$filterTo$iv$iv = (Iterable)this.L$3;
                                        var4_15 = this.L$2$5f790d9c;
                                        $this$filter$iv = (Iterable)this.L$1;
                                        ResultKt.throwOnFailure((Object)it);
                                        v0 = it;
lbl52:
                                        // 2 sources

                                        if (!(v0 != null)) ** GOTO lbl21
                                        destination$iv$iv.add(element$iv$iv);
                                        ** GOTO lbl21
                                    }
                                }
                                $this$mapTo$iv$iv = $this$map$iv = (Iterable)((List)destination$iv$iv);
                                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                for (T item$iv$iv : $this$mapTo$iv$iv) {
                                    it = ((Number)item$iv$iv).intValue();
                                    $this$map$iv = destination$iv$iv;
                                    $this$map$iv.add(String.valueOf(it));
                                }
                                available = CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
                                if (this.$generation == PlayerViewModel.access$getCountdownGeneration$p(this.this$0)) {
                                    $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                                    while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState)(destination$iv$iv = (PlayerUiState)prevValue$iv), false, null, null, null, null, null, null, null, null, available, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -513)))) {
                                    }
                                }
                                return Unit.INSTANCE;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                observeDownloadedLanguages.2 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(List<DownloadedEpisode> p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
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
    }

    /*
     * Unable to fully structure code
     */
    private final Object loadEpisodeMetadata(int animeId, int episodeNumber, long generation, Continuation<? super Boolean> $completion) {
        block23: {
            if (!($completion instanceof loadEpisodeMetadata.1)) ** GOTO lbl-1000
            var12_8 = $completion;
            if ((var12_8.label & -2147483648) != 0) {
                var12_8.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    int I$0;
                    int I$1;
                    int I$2;
                    int I$3;
                    long J$0;
                    Anime L$0$5f790d9c;
                    Episode L$1$5f790d9c;
                    Object L$2;
                    /* synthetic */ Object result;
                    private /* synthetic */ PlayerViewModel this$0;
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
                        return PlayerViewModel.access$loadEpisodeMetadata(this.this$0, 0, 0, 0L, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var13_11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.I$0 = animeId;
                    $continuation.I$1 = episodeNumber;
                    $continuation.J$0 = generation;
                    $continuation.label = 1;
                    v0 = FlowKt.first(this.animeRepository.getAnimeById(animeId), (Continuation)$continuation);
                    if (v0 == var13_11) {
                        return var13_11;
                    }
                    ** GOTO lbl26
                }
                case 1: {
                    generation = $continuation.J$0;
                    episodeNumber = $continuation.I$1;
                    animeId = $continuation.I$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl26:
                    // 2 sources

                    $continuation.L$0$5f790d9c = anime = (Anime)v0;
                    $continuation.I$0 = animeId;
                    $continuation.I$1 = episodeNumber;
                    $continuation.J$0 = generation;
                    $continuation.label = 2;
                    v1 = this.episodeRepository.getEpisode(animeId, episodeNumber, (Continuation<? super Episode>)$continuation);
                    if (v1 == var13_11) {
                        return var13_11;
                    }
                    ** GOTO lbl42
                }
                case 2: {
                    generation = $continuation.J$0;
                    episodeNumber = $continuation.I$1;
                    animeId = $continuation.I$0;
                    anime = $continuation.L$0$5f790d9c;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl42:
                    // 2 sources

                    if ((var7_13 = (Episode)v1) != null) {
                        it = var8_15 = var7_13;
                        v2 = var8_15.getAnimeId() == animeId && it.getNumber() == episodeNumber ? var8_15 : null;
                    } else {
                        v2 = episode = null;
                    }
                    if (v2 != null) {
                        it = v2;
                        v3 = (int)this.episodeAdGateManager.isAdRewarded(it.getId());
                    } else {
                        v3 = 0;
                    }
                    isGateRewarded = v3;
                    v4 = episode;
                    if (v4 == null) break;
                    it = v4;
                    $continuation.L$0$5f790d9c = anime;
                    $continuation.L$1$5f790d9c = episode;
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)it);
                    $continuation.I$0 = animeId;
                    $continuation.I$1 = episodeNumber;
                    $continuation.J$0 = generation;
                    $continuation.I$2 = isGateRewarded;
                    $continuation.label = 3;
                    v5 = this.episodeRepository.isPointUnlocked$7899b44e(it.getId(), $continuation);
                    if (v5 == var13_11) {
                        return var13_11;
                    }
                    ** GOTO lbl79
                }
                case 3: {
                    isGateRewarded = $continuation.I$2;
                    generation = $continuation.J$0;
                    episodeNumber = $continuation.I$1;
                    animeId = $continuation.I$0;
                    (Episode)$continuation.L$2;
                    episode = $continuation.L$1$5f790d9c;
                    anime = $continuation.L$0$5f790d9c;
                    ResultKt.throwOnFailure((Object)it);
                    v5 = it;
lbl79:
                    // 2 sources

                    v6 = (Boolean)v5;
                    break block23;
                }
            }
            v6 = false;
        }
        pointUnlocked = (int)v6;
        $continuation.L$0$5f790d9c = anime;
        $continuation.L$1$5f790d9c = episode;
        $continuation.L$2 = null;
        $continuation.I$0 = animeId;
        $continuation.I$1 = episodeNumber;
        $continuation.J$0 = generation;
        $continuation.I$2 = isGateRewarded;
        $continuation.I$3 = pointUnlocked;
        $continuation.label = 4;
        v7 = this.episodeRepository.getNextEpisode(animeId, episodeNumber, (Continuation<? super Episode>)$continuation);
        if (v7 == var13_11) {
            return var13_11;
        }
        ** GOTO lbl107
        {
            case 4: {
                pointUnlocked = $continuation.I$3;
                isGateRewarded = $continuation.I$2;
                generation = $continuation.J$0;
                episodeNumber = $continuation.I$1;
                animeId = $continuation.I$0;
                episode = $continuation.L$1$5f790d9c;
                anime = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)it);
                v7 = it;
lbl107:
                // 2 sources

                nextEp = (Episode)v7;
                $continuation.L$0$5f790d9c = anime;
                $continuation.L$1$5f790d9c = episode;
                $continuation.L$2 = nextEp;
                $continuation.I$0 = animeId;
                $continuation.I$1 = episodeNumber;
                $continuation.J$0 = generation;
                $continuation.I$2 = isGateRewarded;
                $continuation.I$3 = pointUnlocked;
                $continuation.label = 5;
                v8 = this.episodeRepository.getPreviousEpisode(animeId, episodeNumber, (Continuation<? super Episode>)$continuation);
                if (v8 == var13_11) {
                    return var13_11;
                }
                ** GOTO lbl132
            }
            case 5: {
                pointUnlocked = $continuation.I$3;
                isGateRewarded = $continuation.I$2;
                generation = $continuation.J$0;
                episodeNumber = $continuation.I$1;
                animeId = $continuation.I$0;
                nextEp = (Episode)$continuation.L$2;
                episode = $continuation.L$1$5f790d9c;
                anime = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure(it);
                v8 = prevEp = it;
lbl132:
                // 2 sources

                if (var3_5 != this.countdownGeneration || ((PlayerUiState)this._uiState.getValue()).getAnimeId() != animeId || ((PlayerUiState)this._uiState.getValue()).getEpisodeNumber() != episodeNumber) {
                    return Boxing.boxBoolean((boolean)false);
                }
                $this$update$iv = this._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    it = (PlayerUiState)prevValue$iv;
                    v9 = anime;
                    v10 = v9 != null ? v9.getName() : null;
                    if (v10 == null) {
                        v10 = "";
                    }
                    var3_6 = v10;
                    v11 = anime;
                    v12 = v11 != null ? v11.getPoster() : null;
                    if (v12 == null) {
                        v12 = "";
                    }
                    var4_20 = v12;
                    v13 = episode;
                    var12_9 = v13 != null ? v13.getId() : 0;
                    v14 = episode;
                    var13_12 = (v14 != null ? v14.getAdRewarded() : false) != false || isGateRewarded != 0;
                    v15 = nextEp;
                    var14_21 = v15 != null ? Boxing.boxInt((int)v15.getNumber()) : null;
                    v16 = prevEp;
                    var15_22 = v16 != null ? Boxing.boxInt((int)v16.getNumber()) : null;
                    nextValue$iv = PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, null, null, null, 0, 0, var12_9, var3_6, var4_20, var14_21, var15_22, null, false, null, null, null, 0.0f, false, false, false, var13_12 != false, pointUnlocked != 0, false, null, false, false, -201453569);
                } while (!$this$update$iv.compareAndSet((Object)var1_2, (Object)var2_4));
                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final void loadOfflineEpisode(int animeId, int episodeNumber, String languageCode, String localPath, Long resumePositionMs) {
        void var3_3;
        void var2_2;
        void var1_1;
        Set set;
        Set set2;
        List list;
        PlayerUiState it;
        PlayerUiState nextValue$iv;
        Object prevValue$iv;
        void this_$iv$iv;
        if (((CharSequence)localPath).length() == 0) {
            return;
        }
        this.endTemporarySpeedBoost();
        temporarySpeedOwner = null;
        this.castPlayback = new CastPlaybackState(null, null, false, null, 0L, 0L, null, null, null, null, 1023);
        this.localSeekWasRequested = false;
        Logger $this$iv22 = this.log;
        $this$iv22.getTag();
        BaseLogger baseLogger = (BaseLogger)$this$iv22;
        Severity severity$iv$iv = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "loadOfflineEpisode: anime=" + animeId + ", ep=" + episodeNumber + ", path=" + localPath;
        }
        long $this$iv22 = this.countdownGeneration;
        long generation = this.countdownGeneration = $this$iv22 + 1L;
        this.automaticAdvanceRequested = false;
        this.hasMarkedViewed = false;
        this.pendingServerFallback = null;
        Job job2 = this.offlineLanguagesJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Job job3 = this.downloadedLanguagesJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        Job job4 = this.adBlockMonitorJob;
        if (job4 != null) {
            Job.cancel$default((Job)job4, null, (int)1, null);
        }
        this.cancelPendingAdOnExit();
        Job job5 = this.extractionJob;
        if (job5 != null) {
            Job.cancel$default((Job)job5, null, (int)1, null);
        }
        Job job6 = this.backgroundExtractionJob;
        if (job6 != null) {
            Job.cancel$default((Job)job6, null, (int)1, null);
        }
        Job job7 = this.sameLanguageBackgroundExtractionJob;
        if (job7 != null) {
            Job.cancel$default((Job)job7, null, (int)1, null);
        }
        Job job8 = this.fallbackExtractionJob;
        if (job8 != null) {
            Job.cancel$default((Job)job8, null, (int)1, null);
        }
        Job job9 = this.linkRecoveryJob;
        if (job9 != null) {
            Job.cancel$default((Job)job9, null, (int)1, null);
        }
        this.platformPlayer.stop();
        Job job10 = this.countdownJob;
        if (job10 != null) {
            Job.cancel$default((Job)job10, null, (int)1, null);
        }
        this.countdownJob = null;
        this.countdownCancelled = false;
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(it = (PlayerUiState)prevValue$iv, true, "Cargando episodio offline...", null, null, null, list = CollectionsKt.emptyList(), languageCode, null, set2 = SetsKt.emptySet(), set = SetsKt.emptySet(), animeId, episodeNumber, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, true, 1876320392)))) {
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, generation, (int)var1_1, (int)var2_2, (String)var3_3, resumePositionMs, localPath, null){
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private Object L$5;
            private int I$0;
            private int I$1;
            private int I$2;
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ long $generation;
            private /* synthetic */ int $animeId;
            private /* synthetic */ int $episodeNumber;
            private /* synthetic */ String $languageCode;
            private /* synthetic */ Long $resumePositionMs;
            private /* synthetic */ String $localPath;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$generation = var2_2;
                this.$animeId = $animeId;
                this.$episodeNumber = $episodeNumber;
                this.$languageCode = $languageCode;
                this.$resumePositionMs = $resumePositionMs;
                this.$localPath = $localPath;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                block20: {
                    var11_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            this.label = 1;
                            if (FlowKt.first((Flow)((Flow)PlayerViewModel.access$getSessionManager$p(this.this$0).getSessionState()), (Function2)((Function2)new Function2<SessionState, Continuation<? super Boolean>, Object>(null){
                                private int label;
                                private /* synthetic */ Object L$0;
                                {
                                    super(2, (Continuation)var1_1);
                                    void var1_1;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                public final Object invokeSuspend(Object $result) {
                                    void var1_1;
                                    SessionState sessionState = (SessionState)this.L$0;
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    return Boxing.boxBoolean((!(sessionState instanceof SessionState.Loading) ? 1 : 0) != 0);
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    void var1_1;
                                    loadOfflineEpisode.1 var2_2;
                                    var2_2 = new /* invalid duplicate definition of identical inner class */;
                                    v0.L$0 = var1_1;
                                    return (Continuation)var2_2;
                                }

                                /*
                                 * WARNING - void declaration
                                 */
                                private Object invoke(SessionState p1, Continuation<? super Boolean> p2) {
                                    void var2_2;
                                    void var1_1;
                                    return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (Continuation)((Continuation)this)) == var11_2) {
                                return var11_2;
                            }
                            ** GOTO lbl11
                        }
                        case 1: {
                            ResultKt.throwOnFailure((Object)$result);
lbl11:
                            // 2 sources

                            if (this.$generation != PlayerViewModel.access$getCountdownGeneration$p(this.this$0)) {
                                return Unit.INSTANCE;
                            }
                            if (!PlayerViewModel.access$getSessionManager$p(this.this$0).isPremium()) {
                                PlayerViewModel.access$stopUnauthorizedDownload(this.this$0);
                                return Unit.INSTANCE;
                            }
                            this.label = 2;
                            v0 = PlayerViewModel.access$loadEpisodeMetadata(this.this$0, this.$animeId, this.$episodeNumber, this.$generation, (Continuation)this);
                            if (v0 == var11_2) {
                                return var11_2;
                            }
                            ** GOTO lbl24
                        }
                        case 2: {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl24:
                            // 2 sources

                            if (!((Boolean)v0).booleanValue()) {
                                return Unit.INSTANCE;
                            }
                            v1 = new Integer[3];
                            var2_3 /* !! */  = v1;
                            v1[0] = Boxing.boxInt((int)0);
                            var2_3 /* !! */ [1] = Boxing.boxInt((int)1);
                            var2_3 /* !! */ [2] = Boxing.boxInt((int)2);
                            var2_3 /* !! */  = CollectionsKt.listOf((Object[])var2_3 /* !! */ );
                            var4_4 = this.this$0;
                            var5_6 = this.$animeId;
                            var3_8 = this.$episodeNumber;
                            var6_10 = $this$filter$iv;
                            destination$iv$iv = new ArrayList<E>();
                            var8_12 = $this$filterTo$iv$iv.iterator();
lbl38:
                            // 3 sources

                            while (var8_12.hasNext()) {
                                element$iv$iv = var8_12.next();
                                codeInt = ((Number)element$iv$iv).intValue();
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)$this$filter$iv);
                                this.L$1 = var4_4;
                                this.L$2 = SpillingKt.nullOutSpilledVariable($this$filterTo$iv$iv);
                                this.L$3 = destination$iv$iv;
                                this.L$4 = var8_12;
                                this.L$5 = element$iv$iv;
                                this.I$0 = var5_6;
                                this.I$1 = var3_8;
                                this.I$2 = codeInt;
                                this.label = 3;
                                v2 = PlayerViewModel.access$getDownloadRepository$p(var4_4).getCompletedDownloadPath(var5_6, var3_8, codeInt, (Continuation<? super String>)this);
                                if (v2 == var11_2) {
                                    return var11_2;
                                }
                                ** GOTO lbl68
                            }
                            break;
                        }
                        case 3: {
                            var3_8 = this.I$1;
                            var5_6 = this.I$0;
                            element$iv$iv = this.L$5;
                            var8_12 = (Iterator<T>)this.L$4;
                            destination$iv$iv = (Collection)this.L$3;
                            $this$filterTo$iv$iv = (Iterable)this.L$2;
                            var4_4 = (PlayerViewModel)this.L$1;
                            $this$filter$iv = (Iterable)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v2 = $result;
lbl68:
                            // 2 sources

                            if (!(v2 != null)) ** GOTO lbl38
                            destination$iv$iv.add(element$iv$iv);
                            ** GOTO lbl38
                        }
                    }
                    var5_7 = $this$map$iv = (Iterable)((List)destination$iv$iv);
                    destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $this$filterTo$iv$iv = $this$mapTo$iv$iv.iterator();
                    while ($this$filterTo$iv$iv.hasNext()) {
                        item$iv$iv = $this$filterTo$iv$iv.next();
                        var8_13 = ((Number)item$iv$iv).intValue();
                        $result = destination$iv$iv /* !! */ ;
                        $result.add(String.valueOf((int)it));
                    }
                    otherDownloads = (List)destination$iv$iv /* !! */ ;
                    downloadedLanguages = CollectionsKt.toSet((Iterable)CollectionsKt.plus((Collection)CollectionsKt.listOf((Object)this.$languageCode), (Iterable)otherDownloads));
                    v3 = this.$resumePositionMs;
                    if (v3 == null) break block20;
                    v4 = v3;
                    ** GOTO lbl107
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                this.L$1 = downloadedLanguages;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.L$5 = null;
                this.label = 4;
                v5 = PlayerViewModel.access$restoreProgress(this.this$0, (Continuation)this);
                if (v5 == var11_2) {
                    return var11_2;
                }
                ** GOTO lbl106
                {
                    case 4: {
                        downloadedLanguages = (Set)this.L$1;
                        (List)this.L$0;
                        ResultKt.throwOnFailure((Object)var1_1);
                        v5 = var1_1;
lbl106:
                        // 2 sources

                        v4 = startPos = ((Number)v5).longValue();
lbl107:
                        // 2 sources

                        if (this.$generation != PlayerViewModel.access$getCountdownGeneration$p(this.this$0)) {
                            return Unit.INSTANCE;
                        }
                        if (!PlayerViewModel.access$getSessionManager$p(this.this$0).isPremium()) {
                            PlayerViewModel.access$stopUnauthorizedDownload(this.this$0);
                            return Unit.INSTANCE;
                        }
                        destination$iv$iv /* !! */  = PlayerViewModel.access$get_uiState$p(this.this$0);
                        var1_1 = this.$localPath;
                        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(it = (PlayerUiState)prevValue$iv, false, null, var1_1, (Map)(element$iv$iv = MapsKt.emptyMap()), $this$filterTo$iv$iv = new ResolvedServer("Offline", var1_1, null, 4), null, null, var10_16 = CollectionsKt.toList((Iterable)downloadedLanguages), null, downloadedLanguages, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524958)))) {
                        }
                        PlatformPlayer.prepare$default$77cc72c8(PlayerViewModel.access$getPlatformPlayer$p(this.this$0), this.$localPath, MapsKt.emptyMap(), true, startPos, false, 16);
                        PlayerViewModel.access$restoreSessionPlaybackSpeed(this.this$0);
                        PlayerViewModel.access$markAsViewed(this.this$0);
                        $this$update$iv = PlayerViewModel.access$getLog$p(this.this$0);
                        var7_11 = this.$localPath;
                        $this$iv.getTag();
                        it = (BaseLogger)var3_9;
                        severity$iv$iv = Severity.Debug;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "\u25b6 Playing offline from " + var7_11;
                        }
                        PlayerViewModel.access$observeLanguagesFromDownload(this.this$0, this.$animeId, this.$episodeNumber, this.$generation, (Set)var2_3 /* !! */ );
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

    private static /* synthetic */ void loadOfflineEpisode$default$2d14e086(PlayerViewModel playerViewModel, int n, int n2, String string2, String string3, Long l, int n3) {
        playerViewModel.loadOfflineEpisode(n, n2, string2, string3, null);
    }

    /*
     * WARNING - void declaration
     */
    private final void stopUnauthorizedDownload() {
        void var3_4;
        void var2_3;
        long l = this.countdownGeneration;
        this.countdownGeneration = l + 1L;
        Job job2 = this.countdownJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Job job3 = this.offlineLanguagesJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        this.platformPlayer.stop();
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            PlayerUiState it = (PlayerUiState)prevValue$iv;
            List list = CollectionsKt.emptyList();
            Set set = SetsKt.emptySet();
            PlayerError.OfflineVipRequired offlineVipRequired = PlayerError.OfflineVipRequired.INSTANCE;
            PlayerUiState nextValue$iv = PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, list, null, set, 0, 0, 0, null, null, null, null, null, false, offlineVipRequired, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -2622102);
        } while (!$this$update$iv.compareAndSet((Object)var2_3, (Object)var3_4));
    }

    /*
     * WARNING - void declaration
     */
    private final void observeLanguagesFromDownload(int animeId, int episodeNumber, long generation, Set<String> downloadedLanguages) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.offlineLanguagesJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (int)var1_1, (int)var2_2, (long)var3_3, downloadedLanguages, null){
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ int $animeId;
            private /* synthetic */ int $episodeNumber;
            private /* synthetic */ long $generation;
            private /* synthetic */ Set<String> $downloadedLanguages;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$animeId = var2_2;
                this.$episodeNumber = var3_3;
                this.$generation = $generation;
                this.$downloadedLanguages = $downloadedLanguages;
                super(2, $completion);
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
                        Flow $this$unsafeTransform$iv$iv = (Flow)PlayerViewModel.access$getNetworkMonitor$p(this.this$0).getState();
                        this.label = 1;
                        if (FlowKt.collectLatest((Flow)FlowKt.distinctUntilChanged((Flow)FlowKt.combine((Flow)FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<Boolean>((Flow)var1_1){
                            private /* synthetic */ Flow $this_unsafeTransform$inlined;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object collect(FlowCollector collector, Continuation $completion) {
                                if (!($completion instanceof observeLanguagesFromDownload$1$invokeSuspend$$inlined$map$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        private /* synthetic */ observeLanguagesFromDownload$1$invokeSuspend$$inlined$map$1 this$0;
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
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
                                            return this.this$0.collect(null, (Continuation)this);
                                        }
                                    };
                                }
                                $result /* !! */  = $continuation.result;
                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                        $result /* !! */  = $continuation;
                                        $this$unsafeTransform_u24lambda_u240 = collector;
                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$unsafeTransform_u24lambda_u240);
                                        $continuation.label = 1;
                                        if (this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240){
                                            private /* synthetic */ FlowCollector $this_unsafeFlow;
                                            {
                                                void var1_1;
                                                this.$this_unsafeFlow = var1_1;
                                            }

                                            /*
                                             * Unable to fully structure code
                                             * Could not resolve type clashes
                                             */
                                            public final Object emit(Object value, Continuation $completion) {
                                                if (!($completion instanceof observeLanguagesFromDownload$1$invokeSuspend$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                                var3_3 = $completion;
                                                if ((var3_3.label & -2147483648) != 0) {
                                                    var3_3.label -= -2147483648;
                                                } else lbl-1000:
                                                // 2 sources

                                                {
                                                    $continuation = new ContinuationImpl(this, $completion){
                                                        Object L$0;
                                                        /* synthetic */ Object result;
                                                        int label;
                                                        Object L$1;
                                                        Object L$2;
                                                        Object L$3;
                                                        private Object L$4;
                                                        private int I$0;
                                                        private /* synthetic */ observeLanguagesFromDownload$1$invokeSuspend$$inlined$map$1$2 this$0;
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
                                                            return this.this$0.emit(null, (Continuation)this);
                                                        }
                                                    };
                                                }
                                                $result /* !! */  = $continuation.result;
                                                var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch ($continuation.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                                                        $result /* !! */  = $continuation;
                                                        var5_5 = value;
                                                        var7_7 = $this$map_u24lambda_u240 = this.$this_unsafeFlow;
                                                        (Continuation)$continuation;
                                                        it = (NetworkState)value;
                                                        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                                        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                                                        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)value);
                                                        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$map_u24lambda_u240);
                                                        $continuation.label = 1;
                                                        if (var7_7.emit((Object)Boxing.boxBoolean((boolean)(it.isDetermined() != false && it.isAvailable() != false)), (Continuation)$continuation) == var4_4) {
                                                            return var4_4;
                                                        }
                                                        ** GOTO lbl36
                                                    }
                                                    case 1: {
                                                        (FlowCollector)$continuation.L$3;
                                                        $continuation.L$2;
                                                        $continuation.L$1;
                                                        var3_3.L$0;
                                                        ResultKt.throwOnFailure((Object)var2_2);
lbl36:
                                                        // 2 sources

                                                        return Unit.INSTANCE;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                        }, (Continuation)$continuation) == var4_4) {
                                            return var4_4;
                                        }
                                        ** GOTO lbl29
                                    }
                                    case 1: {
                                        (FlowCollector)$continuation.L$2;
                                        $continuation.L$1;
                                        (FlowCollector)var3_3.L$0;
                                        ResultKt.throwOnFailure((Object)var2_2);
lbl29:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        })), (Flow)((Flow)PlayerViewModel.access$getPremiumEntitlement$p(this.this$0).isPremium()), (Function3)((Function3)new Function3<Boolean, Boolean, Continuation<? super Boolean>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ boolean Z$0;
                            private /* synthetic */ PlayerViewModel this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                super(3, (Continuation)var2_2);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var1_1;
                                boolean bl = this.Z$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                return Boxing.boxBoolean((bl && PlayerViewModel.access$canStreamFromDownload(this.this$0, (PlayerUiState)PlayerViewModel.access$get_uiState$p(this.this$0).getValue()) ? 1 : 0) != 0);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke$3c8b000b(boolean p1, Continuation<? super Boolean> p3) {
                                void var1_1;
                                var var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.Z$0 = var1_1;
                                return var2_2.invokeSuspend(Unit.INSTANCE);
                            }
                        }))), (Function2)((Function2)new Function2<Boolean, Continuation<? super Unit>, Object>(this.this$0, this.$animeId, this.$episodeNumber, this.$generation, this.$downloadedLanguages, null){
                            private int label;
                            private /* synthetic */ boolean Z$0;
                            private /* synthetic */ PlayerViewModel this$0;
                            private /* synthetic */ int $animeId;
                            private /* synthetic */ int $episodeNumber;
                            private /* synthetic */ long $generation;
                            private /* synthetic */ Set<String> $downloadedLanguages;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$animeId = var2_2;
                                this.$episodeNumber = var3_3;
                                this.$generation = $generation;
                                this.$downloadedLanguages = $downloadedLanguages;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object invokeSuspend(Object $result) {
                                block12: {
                                    var2_2 = this.Z$0;
                                    var3_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            if (canStream == false) break;
                                            this.Z$0 = canStream;
                                            this.label = 1;
                                            v0 = PlayerViewModel.access$getPlayerRepository$p(this.this$0).getAvailableLanguagesByAnimeNumber(this.$animeId, this.$episodeNumber, (Continuation<? super List<String>>)((Continuation)this));
                                            ** if (v0 != var3_5) goto lbl13
lbl12:
                                            // 1 sources

                                            return var3_5;
lbl13:
                                            // 1 sources

                                            ** GOTO lbl18
                                        }
                                        case 1: {
                                            try {
                                                ResultKt.throwOnFailure((Object)$result);
                                                v0 = $result;
lbl18:
                                                // 2 sources

                                                canStream = (Iterable)v0;
                                                var4_7 = $this$map$iv;
                                                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                                for (E item$iv$iv : $this$mapTo$iv$iv) {
                                                    p0 /* !! */  = (String)item$iv$iv;
                                                    $this$map$iv = destination$iv$iv;
                                                    $this$map$iv.add(LanguageMapper.toDbCode((String)p0 /* !! */ ));
                                                }
                                                $this$map$iv = (List)destination$iv$iv;
                                            }
                                            catch (CancellationException v1) {
                                                var3_5 = v1;
                                                throw v1;
                                            }
                                            catch (Exception e) {
                                                p0 /* !! */  = PlayerViewModel.access$getLog$p(this.this$0);
                                                (Throwable)var3_6;
                                                $this$iv.getTag();
                                                var6_9 = (BaseLogger)$this$iv;
                                                severity$iv$iv = Severity.Warn;
                                                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                                $this$map$iv = CollectionsKt.emptyList();
                                            }
                                            v2 = $this$map$iv;
                                            break block12;
                                        }
                                    }
                                    v2 = streamingLanguages = CollectionsKt.emptyList();
                                }
                                if (this.$generation == PlayerViewModel.access$getCountdownGeneration$p(this.this$0)) {
                                    $this$map$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                                    var3_5 = this.$downloadedLanguages;
                                    while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(var5_8 = (PlayerUiState)prevValue$iv, false, null, null, null, null, null, null, CollectionsKt.toList((Iterable)SetsKt.plus(var3_5, (Iterable)streamingLanguages)), null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -129)))) {
                                    }
                                }
                                return Unit.INSTANCE;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                observeLanguagesFromDownload.3 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.Z$0 = (Boolean)var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(boolean p1, Continuation<? super Unit> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create((boolean)var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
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
    }

    /*
     * WARNING - void declaration
     */
    private final boolean canStreamFromDownload(PlayerUiState state2) {
        void var1_1;
        return this.premiumEntitlement.hasValidEntitlement() || state2.getPointUnlocked() || !PlayerViewModel.getRequiresDesktopUnlock() && var1_1.getAdRewarded();
    }

    /*
     * WARNING - void declaration
     */
    private final Object extractAndPlay$63639e91$49b598c0(List<ServerPlayer> servers, String language, boolean showLoading, boolean bypassPlaybackCache, Long resumePositionMs) {
        void var1_1;
        void var3_3;
        void var2_2;
        Object prevValue$iv;
        MutableStateFlow<PlayerUiState> $this$update$iv;
        if (this.networkMonitor.isOfflineBeforePlayback()) {
            PlayerUiState nextValue$iv;
            $this$update$iv = this._uiState;
            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(showLoading = (PlayerUiState)prevValue$iv, false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.NoInternet(false), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572868)))) {
            }
            return Unit.INSTANCE;
        }
        List<ServerPlayer> eligibleServers = this.allowedPlayerServers((List<ServerPlayer>)$this$update$iv);
        if (eligibleServers.isEmpty()) {
            void var3_5;
            $this$update$iv = this._uiState;
            do {
                Object prevValue$iv2 = $this$update$iv.getValue();
                prevValue$iv = (PlayerUiState)prevValue$iv2;
                PlayerUiState nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState)prevValue$iv, false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.AllServersFailed("No hay servidores disponibles para esta cuenta"), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524292);
            } while (!$this$update$iv.compareAndSet((Object)var3_5, (Object)var2_2));
            return Unit.INSTANCE;
        }
        Job job2 = this.extractionJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.extractionJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((boolean)var3_3, this, (List<ServerPlayer>)var1_1, (String)var2_2, resumePositionMs, bypassPlaybackCache, null){
            private AppSettings L$0$5f790d9c;
            private Object L$1;
            private Object L$2;
            private Ref.IntRef L$3$5f790d9c;
            private Object L$4;
            private Object L$5;
            private Object L$6;
            private int I$0;
            private int I$1;
            private int label;
            private /* synthetic */ boolean $showLoading;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ List<ServerPlayer> $eligibleServers;
            private /* synthetic */ String $language;
            private /* synthetic */ Long $resumePositionMs;
            private /* synthetic */ boolean $bypassPlaybackCache;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$showLoading = var1_1;
                this.this$0 = var2_2;
                this.$eligibleServers = var3_3;
                this.$language = $language;
                this.$resumePositionMs = $resumePositionMs;
                this.$bypassPlaybackCache = $bypassPlaybackCache;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                block41: {
                    block40: {
                        block39: {
                            var15_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    if (this.$showLoading) {
                                        $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                                        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv /* !! */  = PlayerUiState.copy$default$d738bed(var5_7 = (PlayerUiState)prevValue$iv, true, "Extrayendo enlace...", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524292)))) {
                                        }
                                    } else {
                                        $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                                        do {
                                            prevValue$iv = $this$update$iv.getValue();
                                            nextValue$iv /* !! */  = (PlayerUiState)prevValue$iv;
                                        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv /* !! */  = PlayerUiState.copy$default$d738bed((PlayerUiState)nextValue$iv /* !! */ , false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524289))));
                                    }
                                    this.label = 1;
                                    v0 = FlowKt.first(PlayerViewModel.access$getAppSettingsRepository$p(this.this$0).observeSettings(), (Continuation)((Continuation)this));
                                    if (v0 == var15_3) {
                                        return var15_3;
                                    }
                                    ** GOTO lbl23
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
lbl23:
                                    // 2 sources

                                    if ((v1 = PlayerViewModel.access$isServerAllowed(nextValue$iv /* !! */  = this.this$0, (String)(p0 = (prevValue$iv = (settings = (AppSettings)v0).getPreferredServer()))) != false ? prevValue$iv : null) == null) {
                                        v1 = preferredServer = "";
                                    }
                                    if (((CharSequence)v1).length() > 0) {
                                        p0 = this.$eligibleServers;
                                        var8_11 = p0;
                                        destination$iv$iv = new ArrayList<E>();
                                        for (T element$iv$iv : $this$filterTo$iv$iv) {
                                            var13_20 = (ServerPlayer)element$iv$iv /* !! */ ;
                                            if (!StringsKt.equals((String)var13_20.getServerName(), (String)preferredServer, (boolean)true)) continue;
                                            destination$iv$iv.add(element$iv$iv /* !! */ );
                                        }
                                        preferred = (List)destination$iv$iv;
                                        var7_21 = this.$eligibleServers;
                                        destination$iv$iv = var7_21;
                                        destination$iv$iv = new ArrayList<E>();
                                        for (PlayerUiState element$iv$iv : $this$filterTo$iv$iv) {
                                            $result = (ServerPlayer)element$iv$iv /* !! */ ;
                                            if (!(StringsKt.equals((String)$result.getServerName(), (String)preferredServer, (boolean)true) == false)) continue;
                                            destination$iv$iv.add(element$iv$iv /* !! */ );
                                        }
                                        rest = (List)destination$iv$iv;
                                        if (((Collection)preferred).isEmpty() == false) {
                                            $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                                            $this$iv.getTag();
                                            var11_15 = (BaseLogger)$this$iv;
                                            severity$iv$iv = Severity.Debug;
                                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                                "\u2b50 Preferred server '" + (String)preferredServer + "' found \u2192 prioritized";
                                            }
                                        }
                                        v2 = CollectionsKt.plus((Collection)preferred, (Iterable)((Iterable)rest));
                                    } else {
                                        v2 = this.$eligibleServers;
                                    }
                                    orderedServers = v2;
                                    successIndex = new Ref.IntRef();
                                    new Ref.IntRef().element = -1;
                                    rest = ((Iterable)orderedServers).iterator();
                                    var7_22 = 0;
lbl63:
                                    // 6 sources

                                    while (rest.hasNext()) {
                                        index = var7_22++;
                                        server = (ServerPlayer)rest.next();
                                        $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                                        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(element$iv$iv /* !! */  = (PlayerUiState)prevValue$iv, false, "Intentando " + server.getServerName() + "...", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -3)))) {
                                        }
                                        this.L$0$5f790d9c = settings;
                                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)preferredServer);
                                        this.L$2 = orderedServers;
                                        this.L$3$5f790d9c = successIndex;
                                        this.L$4 = rest;
                                        this.L$5 = server;
                                        this.I$0 = var7_22;
                                        this.I$1 = index;
                                        this.label = 2;
                                        v3 = TimeoutKt.withTimeout((long)15000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super ExtractionResult>, Object>(this.this$0, (ServerPlayer)server, null){
                                            private int label;
                                            private /* synthetic */ PlayerViewModel this$0;
                                            private /* synthetic */ ServerPlayer $server;
                                            {
                                                void var3_3;
                                                void var2_2;
                                                void var1_1;
                                                this.this$0 = var1_1;
                                                this.$server = var2_2;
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
                                                        Object object2 = PlayerViewModel.access$extractForPlayback(this.this$0, this.$server, (Continuation)this);
                                                        if (object2 != object) return object2;
                                                        return object;
                                                    }
                                                    case 1: {
                                                        void var1_1;
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        Object object2 = var1_1;
                                                        return object2;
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
                                            private Object invoke(CoroutineScope p1, Continuation<? super ExtractionResult> p2) {
                                                void var2_2;
                                                void var1_1;
                                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                            }
                                        }), (Continuation)((Continuation)this));
                                        ** if (v3 != var15_3) goto lbl82
lbl81:
                                        // 1 sources

                                        return var15_3;
lbl82:
                                        // 1 sources

                                        ** GOTO lbl96
                                    }
                                    break block39;
                                }
                                case 2: {
                                    index = this.I$1;
                                    var7_22 = this.I$0;
                                    server = (ServerPlayer)this.L$5;
                                    rest = (Iterator<T>)this.L$4;
                                    successIndex = this.L$3$5f790d9c;
                                    orderedServers = (List)this.L$2;
                                    preferredServer = (String)this.L$1;
                                    settings = this.L$0$5f790d9c;
                                    try {
                                        ResultKt.throwOnFailure((Object)$result);
                                        v3 = $result;
lbl96:
                                        // 2 sources

                                        this_$iv$iv = (ExtractionResult)v3;
                                    }
                                    catch (TimeoutCancellationException v4) {
                                        $this$iv /* !! */  = PlayerViewModel.access$getLog$p(this.this$0);
                                        $this$iv /* !! */ .getTag();
                                        var14_25 = (BaseLogger)$this$iv /* !! */ ;
                                        severity$iv$iv = Severity.Warn;
                                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) > 0) ** GOTO lbl63
                                        "\u2717 " + server.getServerName() + ": timeout (15000ms) \u2192 fallback";
                                        ** GOTO lbl63
                                    }
                                    result = severity$iv$iv;
                                    if (!(result instanceof ExtractionResult.Success)) break;
                                    resolved = new ResolvedServer(server.getServerName(), ((ExtractionResult.Success)result).getStreamUrl(), ((ExtractionResult.Success)result).getHeaders());
                                    this.L$0$5f790d9c = settings;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable((Object)preferredServer);
                                    this.L$2 = orderedServers;
                                    this.L$3$5f790d9c = successIndex;
                                    this.L$4 = server;
                                    this.L$5 = result;
                                    this.L$6 = resolved;
                                    this.I$0 = index;
                                    this.label = 3;
                                    if (this.this$0.getStreamCache().put(this.$language, resolved, (Continuation<? super Unit>)((Continuation)this)) == var15_3) {
                                        return var15_3;
                                    }
                                    ** GOTO lbl133
                                }
                                case 3: {
                                    index = this.I$0;
                                    resolved = (ResolvedServer)this.L$6;
                                    result = (ExtractionResult)this.L$5;
                                    server = (ServerPlayer)this.L$4;
                                    successIndex = this.L$3$5f790d9c;
                                    orderedServers = (List)this.L$2;
                                    preferredServer = (String)this.L$1;
                                    settings = this.L$0$5f790d9c;
                                    ResultKt.throwOnFailure((Object)$result);
lbl133:
                                    // 2 sources

                                    this.L$0$5f790d9c = settings;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable((Object)preferredServer);
                                    this.L$2 = orderedServers;
                                    this.L$3$5f790d9c = successIndex;
                                    this.L$4 = server;
                                    this.L$5 = result;
                                    this.L$6 = resolved;
                                    this.I$0 = index;
                                    this.label = 4;
                                    if (PlayerViewModel.access$updateCachedState(this.this$0, (Continuation)this) == var15_3) {
                                        return var15_3;
                                    }
                                    ** GOTO lbl155
                                }
                                case 4: {
                                    index = this.I$0;
                                    resolved = (ResolvedServer)this.L$6;
                                    result = (ExtractionResult)this.L$5;
                                    server = (ServerPlayer)this.L$4;
                                    successIndex = this.L$3$5f790d9c;
                                    orderedServers = (List)this.L$2;
                                    preferredServer = (String)this.L$1;
                                    settings = this.L$0$5f790d9c;
                                    ResultKt.throwOnFailure((Object)$result);
lbl155:
                                    // 2 sources

                                    $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                                    while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState)($this$iv /* !! */  = (PlayerUiState)prevValue$iv), false, "", ((ExtractionResult.Success)result).getStreamUrl(), ((ExtractionResult.Success)result).getHeaders(), resolved, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572896)))) {
                                    }
                                    v5 = this.$resumePositionMs;
                                    if (v5 == null) ** GOTO lbl162
                                    v6 = v5;
                                    ** GOTO lbl189
lbl162:
                                    // 1 sources

                                    this.L$0$5f790d9c = settings;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable((Object)preferredServer);
                                    this.L$2 = orderedServers;
                                    this.L$3$5f790d9c = successIndex;
                                    this.L$4 = server;
                                    this.L$5 = result;
                                    this.L$6 = SpillingKt.nullOutSpilledVariable((Object)resolved);
                                    this.I$0 = index;
                                    this.label = 5;
                                    v7 = PlayerViewModel.access$restoreProgress(this.this$0, (Continuation)this);
                                    if (v7 == var15_3) {
                                        return var15_3;
                                    }
                                    ** GOTO lbl188
                                }
                                case 5: {
                                    index = this.I$0;
                                    (ResolvedServer)this.L$6;
                                    result = (ExtractionResult)this.L$5;
                                    server = (ServerPlayer)this.L$4;
                                    successIndex = this.L$3$5f790d9c;
                                    orderedServers = (List)this.L$2;
                                    (String)this.L$1;
                                    settings = this.L$0$5f790d9c;
                                    ResultKt.throwOnFailure((Object)prevValue$iv);
                                    v7 = prevValue$iv;
lbl188:
                                    // 2 sources

                                    v6 = ((Number)v7).longValue();
lbl189:
                                    // 2 sources

                                    startPos = v6;
                                    PlatformPlayer.prepare$default$77cc72c8(PlayerViewModel.access$getPlatformPlayer$p(this.this$0), ((ExtractionResult.Success)result).getStreamUrl(), ((ExtractionResult.Success)result).getHeaders(), false, startPos, this.$bypassPlaybackCache, 4);
                                    PlayerViewModel.access$restoreSessionPlaybackSpeed(this.this$0);
                                    PlayerViewModel.access$setActiveSourceServer$p(this.this$0, (ServerPlayer)server);
                                    PlayerViewModel.access$loadAdIfNeeded(this.this$0, settings);
                                    PlayerViewModel.access$markAsViewed(this.this$0);
                                    $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                                    $this$iv.getTag();
                                    resolved = (BaseLogger)$this$iv;
                                    severity$iv$iv = Severity.Debug;
                                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                        "\u25b6 Playing from " + server.getServerName() + " (index " + index + ")";
                                    }
                                    successIndex.element = index;
                                    break block39;
                                }
                            }
                            if (!(result instanceof ExtractionResult.Error)) ** GOTO lbl63
                            $this$iv /* !! */  = PlayerViewModel.access$getLog$p(this.this$0);
                            $this$iv /* !! */ .getTag();
                            $this$iv /* !! */  = (BaseLogger)$this$iv /* !! */ ;
                            severity$iv$iv = Severity.Warn;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) > 0) ** GOTO lbl63
                            "\u2717 " + server.getServerName() + ": [" + ((ExtractionResult.Error)result).getType() + "] " + ((ExtractionResult.Error)result).getMessage() + " \u2192 fallback";
                            ** GOTO lbl63
                        }
                        if (successIndex.element < 0) {
                            $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                            while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState)(server = (PlayerUiState)prevValue$iv), false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.AllServersFailed("Ning\u00fan servidor disponible"), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524290)))) {
                            }
                            $this$update$iv = PlayerViewModel.access$getLog$p(this.this$0);
                            nextValue$iv = this.$eligibleServers;
                            result = this.$language;
                            $this$iv.getTag();
                            startPos = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Error;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "All " + nextValue$iv.size() + " eligible servers failed for " + (String)result;
                            }
                            return Unit.INSTANCE;
                        }
                        if (!ServerAccessPolicy.isFallbackOnly(orderedServers.get(successIndex.element).getServerName())) break block40;
                        v8 = CollectionsKt.emptyList();
                        break block41;
                    }
                    var7_23 = orderedServers;
                    nextValue$iv = var7_23;
                    destination$iv$iv = new ArrayList<E>();
                    $this$forEachIndexed$iv$iv$iv = $this$filterIndexedTo$iv$iv;
                    index$iv$iv$iv = 0;
                    for (E item$iv$iv$iv : $this$forEachIndexed$iv$iv$iv) {
                        if ((var14_26 = index$iv$iv$iv++) < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        $this$iv /* !! */  = item$iv$iv$iv;
                        severity$iv$iv = var14_26;
                        server = (ServerPlayer)element$iv$iv;
                        var3_10 = severity$iv$iv;
                        if (severity$iv$iv == successIndex.element) ** GOTO lbl-1000
                        if (!ServerAccessPolicy.isFallbackOnly(var2_4.getServerName())) {
                            v9 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v9 = false;
                        }
                        if (!v9) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    v8 = remaining = (List)destination$iv$iv;
                }
                if (((Collection)v8).isEmpty() == false) {
                    PlayerViewModel.access$launchBackgroundExtractionForServers(this.this$0, remaining, this.$language);
                }
                return Unit.INSTANCE;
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
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object extractAndPlay$default$37b2d285(PlayerViewModel playerViewModel, List list, String string2, boolean bl, boolean bl2, Long l, Continuation continuation, int n) {
        if ((n & 4) != 0) {
            bl = true;
        }
        if ((n & 0x10) != 0) {
            l = null;
        }
        return playerViewModel.extractAndPlay$63639e91$49b598c0(list, string2, bl, false, l);
    }

    /*
     * WARNING - void declaration
     */
    private final void launchBackgroundExtractionForServers(List<ServerPlayer> servers, String language) {
        void var2_2;
        void var3_3;
        void var1_1;
        int expectedAnimeId = ((PlayerUiState)this._uiState.getValue()).getAnimeId();
        int expectedEpisodeNumber = ((PlayerUiState)this._uiState.getValue()).getEpisodeNumber();
        Job job2 = this.sameLanguageBackgroundExtractionJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Job job3 = this.fallbackExtractionJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        this.sameLanguageBackgroundExtractionJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (List<ServerPlayer>)var1_1, (int)var3_3, expectedEpisodeNumber, (String)var2_2, null){
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private ResolvedServer L$5$5f790d9c;
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ List<ServerPlayer> $servers;
            private /* synthetic */ int $expectedAnimeId;
            private /* synthetic */ int $expectedEpisodeNumber;
            private /* synthetic */ String $language;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$servers = var2_2;
                this.$expectedAnimeId = var3_3;
                this.$expectedEpisodeNumber = $expectedEpisodeNumber;
                this.$language = $language;
                super(2, $completion);
            }

            /*
             * Exception decompiling
             */
            public final Object invokeSuspend(Object $result) {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[SWITCH], 15[CASE]], but top level block is 7[TRYBLOCK]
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
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredAssignment.dump(StructuredAssignment.java:69)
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
    private final void recoverFromServerPlaybackFailure(int code2, String message) {
        void var3_6;
        void var2_4;
        void var1_3;
        void this_$iv$iv3;
        void this_$iv$iv2;
        Object severity$iv$iv;
        if (this.pendingServerFallback != null) {
            void this_$iv$iv3;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            BaseLogger code2 = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Debug;
            this_$iv$iv3.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            return;
        }
        PlayerUiState state2 = (PlayerUiState)this._uiState.getValue();
        Object object = state2.getCurrentServer();
        if (object == null || (object = ((ResolvedServer)object).getServerName()) == null) {
            object = "desconocido";
        }
        Object failedServerName = object;
        Collection collection = this.failedPlaybackSources;
        String string2 = state2.getSelectedLanguage();
        String string3 = ((String)failedServerName).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
        collection.add(TuplesKt.to((Object)string2, (Object)string3));
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv2 = Severity.Warn;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2) <= 0) {
            String cfr_ignored_0 = "HLS playback failed on " + (String)failedServerName + "; looking for fallback: " + (String)severity$iv$iv;
        }
        this.pendingServerFallback = new PendingServerFallback(state2.getAnimeId(), state2.getEpisodeNumber(), state2.getSelectedLanguage(), (String)failedServerName, (int)this_$iv$iv3);
        this.saveProgress();
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            severity$iv$iv = (PlayerUiState)prevValue$iv;
            PlayerUiState nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState)severity$iv$iv, false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, (String)failedServerName + " no responde. Buscando otro servidor...", null, 0.0f, false, false, false, false, false, false, null, false, false, -1572868);
        } while (!$this$update$iv.compareAndSet((Object)var1_3, (Object)var2_4));
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (PlayerUiState)var3_6, (String)failedServerName, null){
            private Object L$0;
            private Object L$1;
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ PlayerUiState $state;
            private /* synthetic */ String $failedServerName;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$state = var2_2;
                this.$failedServerName = var3_3;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (PlayerViewModel.access$updateCachedState(this.this$0, (Continuation)this) == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl11
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
lbl11:
                        // 2 sources

                        this.L$0 = var3_3 = this.this$0;
                        this.label = 2;
                        v0 = this.this$0.getStreamCache().getServers(this.$state.getSelectedLanguage(), (Continuation<? super List<ResolvedServer>>)((Continuation)this));
                        if (v0 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl21
                    }
                    case 2: {
                        var3_3 = (PlayerViewModel)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl21:
                        // 2 sources

                        $result = PlayerViewModel.access$allowedResolvedServers((PlayerViewModel)var3_3, (List)v0);
                        var3_3 = this.$failedServerName;
                        $this$firstOrNull$iv = $this$firstOrNull$iv.iterator();
                        while ($this$firstOrNull$iv.hasNext()) {
                            element$iv = $this$firstOrNull$iv.next();
                            it = (ResolvedServer)element$iv;
                            if (!(ServerAccessPolicy.isFallbackOnly(it.getServerName()) == false && StringsKt.equals((String)it.getServerName(), (String)var3_3, (boolean)true) == false)) continue;
                            v1 = element$iv;
                            ** GOTO lbl32
                        }
                        v1 = null;
lbl32:
                        // 2 sources

                        cachedAlternative = v1;
                        if (cachedAlternative != null) {
                            PlayerViewModel.access$completePendingServerFallback(this.this$0, cachedAlternative);
                            return Unit.INSTANCE;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)cachedAlternative);
                        this.label = 3;
                        if (DelayKt.delay((long)350L, (Continuation)((Continuation)this)) == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl45
                    }
                    case 3: {
                        cachedAlternative = (ResolvedServer)this.L$0;
                        ResultKt.throwOnFailure((Object)$this$firstOrNull$iv);
lbl45:
                        // 2 sources

                        var3_3 = this.this$0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)cachedAlternative);
                        this.L$1 = var3_3;
                        this.label = 4;
                        v2 = this.this$0.getStreamCache().getServers(this.$state.getSelectedLanguage(), (Continuation<? super List<ResolvedServer>>)((Continuation)this));
                        if (v2 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl58
                    }
                    case 4: {
                        var3_3 = (PlayerViewModel)this.L$1;
                        cachedAlternative = (ResolvedServer)this.L$0;
                        ResultKt.throwOnFailure((Object)$this$firstOrNull$iv);
                        v2 = $this$firstOrNull$iv;
lbl58:
                        // 2 sources

                        var3_3 = PlayerViewModel.access$allowedResolvedServers((PlayerViewModel)var3_3, (List)v2);
                        $this$firstOrNull$iv = this.$failedServerName;
                        for (T element$iv : $this$firstOrNull$iv) {
                            it = (ResolvedServer)element$iv;
                            if (!(ServerAccessPolicy.isFallbackOnly(it.getServerName()) == false && StringsKt.equals((String)var3_3.getServerName(), (String)$this$firstOrNull$iv, (boolean)true) == false)) continue;
                            v3 = element$iv;
                            ** GOTO lbl67
                        }
                        v3 = null;
lbl67:
                        // 2 sources

                        racedAlternative = v3;
                        if (racedAlternative != null) {
                            PlayerViewModel.access$completePendingServerFallback(this.this$0, racedAlternative);
                            return Unit.INSTANCE;
                        }
                        v4 = PlayerViewModel.access$getSameLanguageBackgroundExtractionJob$p(this.this$0);
                        if (!(v4 != null ? v4.isActive() : false)) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_6);
                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                            this.label = 5;
                            if (PlayerViewModel.access$finishPendingServerFallbackIfExhausted(this.this$0, this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$state.getSelectedLanguage(), (Continuation)this) == var6_2) {
                                return var6_2;
                            }
                        }
                        ** GOTO lbl86
                    }
                    case 5: {
                        (ResolvedServer)this.L$1;
                        (ResolvedServer)this.L$0;
                        ResultKt.throwOnFailure((Object)var1_1);
lbl86:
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
    private final boolean completePendingServerFallback(ResolvedServer server) {
        void var1_1;
        void var3_3;
        PendingServerFallback pendingServerFallback = this.pendingServerFallback;
        if (pendingServerFallback == null) {
            return false;
        }
        PendingServerFallback pending = pendingServerFallback;
        PlayerUiState state2 = (PlayerUiState)this._uiState.getValue();
        if (state2.getAnimeId() != pending.getAnimeId() || state2.getEpisodeNumber() != pending.getEpisodeNumber() || !Intrinsics.areEqual((Object)state2.getSelectedLanguage(), (Object)pending.getLanguage()) || StringsKt.equals((String)server.getServerName(), (String)pending.getFailedServerName(), (boolean)true) || this.hasPlaybackFailed(server.getServerName(), pending.getLanguage()) || !this.isPlaybackServerAllowed(server.getServerName())) {
            return false;
        }
        this.pendingServerFallback = null;
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Warn;
        if (var3_3.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            void var2_2;
            String cfr_ignored_0 = "\u26a0\ufe0f HLS failed on " + var2_2.getFailedServerName() + "; switching automatically to " + server.getServerName();
        }
        this.switchToPlaybackServer((ResolvedServer)var1_1);
        return true;
    }

    /*
     * Unable to fully structure code
     */
    private final Object finishPendingServerFallbackIfExhausted(int expectedAnimeId, int expectedEpisodeNumber, String language, Continuation<? super Unit> $completion) {
        if (!($completion instanceof finishPendingServerFallbackIfExhausted.1)) ** GOTO lbl-1000
        var7_8 = $completion;
        if ((var7_8.label & -2147483648) != 0) {
            var7_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                int I$1;
                Object L$0;
                PendingServerFallback L$1$5f790d9c;
                PlayerViewModel L$2$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ PlayerViewModel this$0;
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
                    return PlayerViewModel.access$finishPendingServerFallbackIfExhausted(this.this$0, 0, 0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.pendingServerFallback;
                if (v0 == null) {
                    return Unit.INSTANCE;
                }
                pending = v0;
                if (v0.getAnimeId() != expectedAnimeId || pending.getEpisodeNumber() != expectedEpisodeNumber || !Intrinsics.areEqual((Object)pending.getLanguage(), (Object)language)) {
                    return Unit.INSTANCE;
                }
                var5_11 = this;
                $continuation.L$0 = language;
                $continuation.L$1$5f790d9c = pending;
                $continuation.L$2$5f790d9c = var5_11;
                $continuation.I$0 = expectedAnimeId;
                $continuation.I$1 = expectedEpisodeNumber;
                $continuation.label = 1;
                v1 = this.streamCache.getServers(language, (Continuation<? super List<ResolvedServer>>)$continuation);
                if (v1 == var8_10) {
                    return var8_10;
                }
                ** GOTO lbl39
            }
            case 1: {
                $continuation.I$1;
                $continuation.I$0;
                var5_11 = $continuation.L$2$5f790d9c;
                pending = $continuation.L$1$5f790d9c;
                language = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                expectedAnimeId = var5_11.allowedResolvedServers((List)v1);
                expectedAnimeId = expectedAnimeId.iterator();
                while (expectedAnimeId.hasNext()) {
                    element$iv = expectedAnimeId.next();
                    it = (ResolvedServer)element$iv;
                    if (!(ServerAccessPolicy.isFallbackOnly(it.getServerName()) == false && StringsKt.equals((String)it.getServerName(), (String)pending.getFailedServerName(), (boolean)true) == false)) continue;
                    v2 = element$iv;
                    ** GOTO lbl49
                }
                v2 = null;
lbl49:
                // 2 sources

                normalAlternative = v2;
                if (normalAlternative != null) {
                    this.completePendingServerFallback((ResolvedServer)normalAlternative);
                    return Unit.INSTANCE;
                }
                v3 = this;
                normalAlternative = v3.allowedPlayerServers(v3.rawServers);
                element$iv = normalAlternative;
                destination$iv$iv = new ArrayList<E>();
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (ServerPlayer)element$iv$iv;
                    if (!(ServerAccessPolicy.isFallbackOnly(it.getServerName()) != false && this.hasPlaybackFailed(it.getServerName(), language) == false)) continue;
                    destination$iv$iv.add(var2_5);
                }
                fallbackServers = (List)destination$iv$iv;
                if (((Collection)fallbackServers).isEmpty() == false) {
                    var3_6 = var1_2;
                    var2_5 = pending;
                    var1_2 = this;
                    v4 = var1_2.fallbackExtractionJob;
                    if (!(v4 != null ? v4.isActive() : false)) {
                        var22_12 = var1_2.countdownGeneration;
                        var1_2.fallbackExtractionJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)var1_2), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((List<ServerPlayer>)var3_6, var1_2, var2_5, var22_12, null){
                            private Object L$0;
                            private Object L$1;
                            private Object L$2;
                            private ResolvedServer L$3$5f790d9c;
                            private int label;
                            private /* synthetic */ List<ServerPlayer> $servers;
                            private /* synthetic */ PlayerViewModel this$0;
                            private /* synthetic */ PendingServerFallback $pending;
                            private /* synthetic */ long $generation;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.$servers = var1_1;
                                this.this$0 = var2_2;
                                this.$pending = var3_3;
                                this.$generation = $generation;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             * Could not resolve type clashes
                             */
                            public final Object invokeSuspend(Object $result) {
                                block17: {
                                    var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            var2_3 = this.$servers.iterator();
lbl6:
                                            // 2 sources

                                            while (var2_3.hasNext()) {
                                                server = (ServerPlayer)var2_3.next();
                                                this.L$0 = var2_3;
                                                this.L$1 = server;
                                                this.label = 1;
                                                v0 = TimeoutKt.withTimeout((long)15000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super ExtractionResult>, Object>(this.this$0, server, null){
                                                    private int label;
                                                    private /* synthetic */ PlayerViewModel this$0;
                                                    private /* synthetic */ ServerPlayer $server;
                                                    {
                                                        void var3_3;
                                                        void var2_2;
                                                        void var1_1;
                                                        this.this$0 = var1_1;
                                                        this.$server = var2_2;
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
                                                                Object object2 = PlayerViewModel.access$extractForPlayback(this.this$0, this.$server, (Continuation)this);
                                                                if (object2 != object) return object2;
                                                                return object;
                                                            }
                                                            case 1: {
                                                                void var1_1;
                                                                ResultKt.throwOnFailure((Object)$result);
                                                                Object object2 = var1_1;
                                                                return object2;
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
                                                    private Object invoke(CoroutineScope p1, Continuation<? super ExtractionResult> p2) {
                                                        void var2_2;
                                                        void var1_1;
                                                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                                    }
                                                }), (Continuation)((Continuation)this));
                                                ** if (v0 != var7_2) goto lbl15
lbl14:
                                                // 1 sources

                                                return var7_2;
lbl15:
                                                // 1 sources

                                                ** GOTO lbl23
                                            }
                                            break block17;
                                        }
                                        case 1: {
                                            server = (ServerPlayer)this.L$1;
                                            var2_3 = (Iterator)this.L$0;
                                            try {
                                                ResultKt.throwOnFailure((Object)$result);
                                                v0 = $result;
lbl23:
                                                // 2 sources

                                                var5_6 = (ExtractionResult)v0;
                                            }
                                            catch (TimeoutCancellationException v1) {
                                                var5_6 = new ExtractionResult.Error(ExtractionErrorType.TIMEOUT, "Timeout del respaldo");
                                            }
                                            catch (CancellationException v2) {
                                                var6_7 /* !! */  = v2;
                                                throw v2;
                                            }
                                            catch (Exception v3) {
                                                var6_7 /* !! */  = v3;
                                                var5_6 = ExtractionResultKt.classifyNetworkError(v3);
                                            }
                                            result = var5_6;
                                            state = (PlayerUiState)PlayerViewModel.access$get_uiState$p(this.this$0).getValue();
                                            if (PlayerViewModel.access$getPendingServerFallback$p(this.this$0) != this.$pending || this.$generation != PlayerViewModel.access$getCountdownGeneration$p(this.this$0) || state.getAnimeId() != this.$pending.getAnimeId() || state.getEpisodeNumber() != this.$pending.getEpisodeNumber() || !Intrinsics.areEqual((Object)state.getSelectedLanguage(), (Object)this.$pending.getLanguage())) {
                                                return Unit.INSTANCE;
                                            }
                                            if (!(result instanceof ExtractionResult.Success)) break;
                                            resolved = new ResolvedServer(server.getServerName(), ((ExtractionResult.Success)result).getStreamUrl(), ((ExtractionResult.Success)result).getHeaders());
                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)server);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)result);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable((Object)state);
                                            this.L$3$5f790d9c = resolved;
                                            this.label = 2;
                                            if (this.this$0.getStreamCache().put(this.$pending.getLanguage(), resolved, (Continuation<? super Unit>)((Continuation)this)) == var7_2) {
                                                return var7_2;
                                            }
                                            ** GOTO lbl54
                                        }
                                        case 2: {
                                            resolved = this.L$3$5f790d9c;
                                            state = (PlayerUiState)this.L$2;
                                            result = (ExtractionResult)this.L$1;
                                            server = (ServerPlayer)this.L$0;
                                            ResultKt.throwOnFailure((Object)$result);
lbl54:
                                            // 2 sources

                                            this.L$0 = SpillingKt.nullOutSpilledVariable((Object)server);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable((Object)result);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable((Object)state);
                                            this.L$3$5f790d9c = resolved;
                                            this.label = 3;
                                            if (PlayerViewModel.access$updateCachedState(this.this$0, (Continuation)this) == var7_2) {
                                                return var7_2;
                                            }
                                            ** GOTO lbl71
                                        }
                                        case 3: {
                                            resolved = this.L$3$5f790d9c;
                                            (PlayerUiState)this.L$2;
                                            (ExtractionResult)this.L$1;
                                            (ServerPlayer)this.L$0;
                                            ResultKt.throwOnFailure((Object)var1_1);
lbl71:
                                            // 2 sources

                                            PlayerViewModel.access$completePendingServerFallback(this.this$0, resolved);
                                            return Unit.INSTANCE;
                                        }
                                    }
                                    v4 = PlayerViewModel.access$getFailedPlaybackSources$p(this.this$0);
                                    v5 = this.$pending.getLanguage();
                                    v6 = var3_4.getServerName().toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"toLowerCase(...)");
                                    v4.add(TuplesKt.to((Object)v5, (Object)v6));
                                    ** GOTO lbl6
                                }
                                if (PlayerViewModel.access$getPendingServerFallback$p(this.this$0) == this.$pending) {
                                    PlayerViewModel.access$showExhaustedServerError(this.this$0, this.$pending);
                                }
                                return Unit.INSTANCE;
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
                    return Unit.INSTANCE;
                }
                this.showExhaustedServerError(pending);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final void launchLastResortFallback(PendingServerFallback pending, List<ServerPlayer> servers) {
        void var3_3;
        void var1_1;
        void var2_2;
        Job job2 = this.fallbackExtractionJob;
        boolean bl = job2 != null ? job2.isActive() : false;
        if (bl) {
            return;
        }
        long generation = this.countdownGeneration;
        this.fallbackExtractionJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    private final void showExhaustedServerError(PendingServerFallback pending) {
        PlayerError.PlaybackFailed playbackFailed;
        Object prevValue$iv;
        PlayerUiState it;
        PlayerUiState nextValue$iv;
        void var3_3;
        this.pendingServerFallback = null;
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(it = (PlayerUiState)(prevValue$iv = $this$update$iv.getValue()), false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, playbackFailed = new PlayerError.PlaybackFailed(pending.getErrorCode(), "El servidor " + pending.getFailedServerName() + " no est\u00e1 respondiendo y no se encontr\u00f3 otro servidor disponible."), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572868)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void launchBackgroundExtractionForLanguages(int animeId, int episodeNumber, List<String> languages) {
        void var2_2;
        void var1_1;
        void var3_3;
        Job job2 = this.backgroundExtractionJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.backgroundExtractionJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (List<String>)var3_3, (int)var1_1, (int)var2_2, null){
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private Object L$5;
            private Object L$6;
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ List<String> $languages;
            private /* synthetic */ int $animeId;
            private /* synthetic */ int $episodeNumber;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$languages = var2_2;
                this.$animeId = var3_3;
                this.$episodeNumber = $episodeNumber;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var9_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = PlayerViewModel.access$getExtractionJob$p(this.this$0);
                        if (v0 == null) break;
                        this.label = 1;
                        if (v0.join((Continuation)this) != var9_2) break;
                        return var9_2;
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        break;
                    }
                }
                var2_3 = this.$languages.iterator();
lbl14:
                // 3 sources

                while (var2_3.hasNext()) {
                    language = (String)var2_3.next();
                    this.L$0 = var2_3;
                    this.L$1 = language;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.label = 2;
                    if (DelayKt.delay((long)300L, (Continuation)((Continuation)this)) == var9_2) {
                        return var9_2;
                    }
                    ** GOTO lbl31
                }
                {
                    break;
                    case 2: {
                        language = (String)this.L$1;
                        var2_3 = (Iterator)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
lbl31:
                        // 2 sources

                        var4_5 = this.this$0;
                        this.L$0 = var2_3;
                        this.L$1 = language;
                        this.L$2 = var4_5;
                        this.label = 3;
                        v1 = FlowKt.first(PlayerViewModel.access$getPlayerRepository$p(this.this$0).getServersForPlayer(this.$animeId, this.$episodeNumber, language), (Continuation)((Continuation)this));
                        if (v1 == var9_2) {
                            return var9_2;
                        }
                        ** GOTO lbl46
                    }
                    case 3: {
                        var4_5 = (PlayerViewModel)this.L$2;
                        language = (String)this.L$1;
                        var2_3 = (Iterator)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl46:
                        // 2 sources

                        var5_6 = PlayerViewModel.access$allowedPlayerServers(var4_5, (List)v1);
                        var7_8 = var5_6;
                        destination$iv$iv = new ArrayList<E>();
                        for (T element$iv$iv : $this$filterNotTo$iv$iv) {
                            it = (ServerPlayer)element$iv$iv;
                            if (ServerAccessPolicy.isFallbackOnly(it.getServerName())) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        servers = (List)destination$iv$iv;
                        if (servers.isEmpty()) ** GOTO lbl14
                        var5_6 = servers.iterator();
lbl59:
                        // 3 sources

                        while (var5_6.hasNext()) {
                            server = (ServerPlayer)var5_6.next();
                            this.L$0 = var2_3;
                            this.L$1 = language;
                            this.L$2 = SpillingKt.nullOutSpilledVariable((Object)servers);
                            this.L$3 = var5_6;
                            this.L$4 = server;
                            this.L$5 = null;
                            this.label = 4;
                            v2 = PlayerViewModel.access$getExtractorService$p(this.this$0).extractStream(server, (Continuation<? super ExtractionResult>)((Continuation)this));
                            if (v2 == var9_2) {
                                return var9_2;
                            }
                            ** GOTO lbl81
                        }
                        ** GOTO lbl14
                    }
                    case 4: {
                        server = (ServerPlayer)this.L$4;
                        var5_6 = (Iterator)this.L$3;
                        servers = (List)this.L$2;
                        language = (String)this.L$1;
                        var2_3 = (Iterator)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl81:
                        // 2 sources

                        if (!((result = (ExtractionResult)v2) instanceof ExtractionResult.Success)) ** GOTO lbl132
                        resolved = new ResolvedServer(server.getServerName(), ((ExtractionResult.Success)result).getStreamUrl(), ((ExtractionResult.Success)result).getHeaders());
                        this.L$0 = var2_3;
                        this.L$1 = language;
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)servers);
                        this.L$3 = var5_6;
                        this.L$4 = server;
                        this.L$5 = SpillingKt.nullOutSpilledVariable((Object)result);
                        this.L$6 = SpillingKt.nullOutSpilledVariable((Object)resolved);
                        this.label = 5;
                        if (this.this$0.getStreamCache().put(language, resolved, (Continuation<? super Unit>)((Continuation)this)) == var9_2) {
                            return var9_2;
                        }
                        ** GOTO lbl103
                    }
                    case 5: {
                        resolved = (ResolvedServer)this.L$6;
                        result = (ExtractionResult)this.L$5;
                        server = (ServerPlayer)this.L$4;
                        var5_6 = (Iterator)this.L$3;
                        servers = (List)this.L$2;
                        language = (String)this.L$1;
                        var2_3 = (Iterator)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
lbl103:
                        // 2 sources

                        this.L$0 = var2_3;
                        this.L$1 = language;
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)servers);
                        this.L$3 = var5_6;
                        this.L$4 = server;
                        this.L$5 = SpillingKt.nullOutSpilledVariable((Object)result);
                        this.L$6 = SpillingKt.nullOutSpilledVariable((Object)resolved);
                        this.label = 6;
                        if (PlayerViewModel.access$updateCachedState(this.this$0, (Continuation)this) == var9_2) {
                            return var9_2;
                        }
                        ** GOTO lbl124
                    }
                    case 6: {
                        (ResolvedServer)this.L$6;
                        result = (ExtractionResult)this.L$5;
                        server = (ServerPlayer)this.L$4;
                        var5_6 = (Iterator)this.L$3;
                        servers = (List)this.L$2;
                        language = (String)this.L$1;
                        var2_3 = (Iterator)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
lbl124:
                        // 2 sources

                        $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                        $this$iv.getTag();
                        $this$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Debug;
                        if (var1_1.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "Background cached " + server.getServerName() + " for " + language;
                        }
lbl132:
                        // 4 sources

                        this.L$0 = var2_3;
                        this.L$1 = language;
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)servers);
                        this.L$3 = var5_6;
                        this.L$4 = SpillingKt.nullOutSpilledVariable((Object)server);
                        this.L$5 = SpillingKt.nullOutSpilledVariable((Object)result);
                        this.L$6 = null;
                        this.label = 7;
                        if (DelayKt.delay((long)300L, (Continuation)((Continuation)this)) != var9_2) ** GOTO lbl59
                        return var9_2;
                    }
                    case 7: {
                        (ExtractionResult)this.L$5;
                        (ServerPlayer)this.L$4;
                        var5_6 = (Iterator)this.L$3;
                        servers = (List)this.L$2;
                        language = (String)this.L$1;
                        var2_3 = (Iterator)this.L$0;
                        ResultKt.throwOnFailure((Object)var1_1);
                        ** GOTO lbl59
                    }
                }
                var2_3 = PlayerViewModel.access$getLog$p(this.this$0);
                var5_6 = this.$languages;
                $this$iv.getTag();
                result = (BaseLogger)var2_3;
                severity$iv$iv = Severity.Debug;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    "Background extraction completed for " + var5_6.size() + " languages";
                }
                return Unit.INSTANCE;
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
    public final void switchToServer(ResolvedServer server) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)server, (String)"server");
        if (!this.isServerAllowed(server.getServerName())) {
            void var2_2;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
            return;
        }
        Job job2 = this.fallbackExtractionJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.switchToPlaybackServer((ResolvedServer)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private final void switchToPlaybackServer(ResolvedServer server) {
        Object v1;
        block4: {
            ServerPlayer serverPlayer;
            Map<String, String> map2;
            Object object;
            Object prevValue$iv;
            PlayerUiState it;
            PlayerUiState nextValue$iv;
            Iterator iterator;
            void this_$iv$iv;
            if (!this.isPlaybackServerAllowed(server.getServerName())) {
                return;
            }
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Debug;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_0 = "switchToServer: " + server.getServerName() + " (" + server.getHeaders().size() + " headers)";
            }
            this.pendingServerFallback = null;
            Object $this$update$iv = this._uiState;
            while (!$this$update$iv.compareAndSet((Object)iterator, (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(it = (PlayerUiState)(prevValue$iv = $this$update$iv.getValue()), false, "", object = server.getStreamUrl(), map2 = server.getHeaders(), server, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572896)))) {
            }
            PlatformPlayer.swapUrl$default$5b19468(this.platformPlayer, server.getStreamUrl(), server.getHeaders(), false, 4);
            PlayerViewModel playerViewModel = this;
            $this$update$iv = playerViewModel.rawServers;
            object = playerViewModel;
            iterator = serverPlayer.iterator();
            while (iterator.hasNext()) {
                Object element$iv = iterator.next();
                serverPlayer = (ServerPlayer)element$iv;
                if (!Intrinsics.areEqual((Object)serverPlayer.getServerName(), (Object)server.getServerName())) continue;
                v1 = element$iv;
                break block4;
            }
            v1 = null;
        }
        ((PlayerViewModel)((Object)object)).activeSourceServer = v1;
    }

    public final void retryAll() {
        PlayerViewModel playerViewModel = this;
        playerViewModel.retryAll(((PlayerUiState)playerViewModel._uiState.getValue()).getError());
    }

    /*
     * WARNING - void declaration
     */
    private final void retryAll(PlayerError triggerError) {
        void var3_4;
        void var2_2;
        PlayerUiState severity$iv$iv3;
        PlayerUiState nextValue$iv;
        Object prevValue$iv;
        void this_$iv$iv;
        Logger $this$iv = this.log;
        $this$iv.getTag();
        BaseLogger baseLogger = (BaseLogger)$this$iv;
        Severity severity$iv$iv2 = Severity.Debug;
        this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2);
        PlayerViewModel playerViewModel = this;
        List<ServerPlayer> servers = playerViewModel.allowedPlayerServers(playerViewModel.rawServers);
        PlayerUiState state2 = (PlayerUiState)this._uiState.getValue();
        if (servers.isEmpty()) {
            void var1_1;
            void this_$iv$iv2;
            Logger $this$iv2 = this.log;
            $this$iv2.getTag();
            BaseLogger baseLogger2 = (BaseLogger)$this$iv2;
            Severity severity$iv$iv3 = Severity.Warn;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv3);
            if (!state2.isOfflineMode() && state2.getAnimeId() > 0 && (triggerError instanceof PlayerError.NoInternet || var1_1 instanceof PlayerError.AllServersFailed)) {
                this.loadEpisode(state2.getAnimeId(), state2.getEpisodeNumber(), state2.getSelectedLanguage());
            }
            return;
        }
        this.pendingServerFallback = null;
        Job job2 = this.backgroundExtractionJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Job job3 = this.sameLanguageBackgroundExtractionJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        Job job4 = this.fallbackExtractionJob;
        if (job4 != null) {
            Job.cancel$default((Job)job4, null, (int)1, null);
        }
        Job job5 = this.linkRecoveryJob;
        if (job5 != null) {
            Job.cancel$default((Job)job5, null, (int)1, null);
        }
        this.activeSourceServer = null;
        this.failedPlaybackSources.clear();
        this.prematureEofRetriedSources.clear();
        this.linkExpirationRetryCount = 0;
        this.manifestRecoveryRetryCount = 0;
        long resumePositionMs = RangesKt.coerceAtLeast((long)this.platformPlayer.snapshotPositionMs(), (long)0L);
        this.saveProgress();
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(severity$iv$iv3 = (PlayerUiState)prevValue$iv, false, null, null, null, null, CollectionsKt.emptyList(), null, null, SetsKt.emptySet(), null, 0, 0, 0, null, null, null, null, null, false, null, state2.getStreamUrl() != null ? "Recuperando reproducci\u00f3n con otro servidor..." : null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1048865)))) {
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (List<ServerPlayer>)var2_2, (PlayerUiState)var3_4, resumePositionMs, null){
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ List<ServerPlayer> $servers;
            private /* synthetic */ PlayerUiState $state;
            private /* synthetic */ long $resumePositionMs;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$servers = var2_2;
                this.$state = var3_3;
                this.$resumePositionMs = $resumePositionMs;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (this.this$0.getStreamCache().clear((Continuation<? super Unit>)((Continuation)this)) == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl11
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
lbl11:
                        // 2 sources

                        this.label = 2;
                        if (PlayerViewModel.access$extractAndPlay(this.this$0, this.$servers, this.$state.getSelectedLanguage(), this.$state.getStreamUrl() == null, this.$state.isOfflineMode() == false, Boxing.boxLong((long)this.$resumePositionMs), (Continuation)this) == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl17
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
lbl17:
                        // 2 sources

                        $result = this.$state.getAvailableLanguages();
                        var2_2 = this.$state;
                        destination$iv$iv = new ArrayList<E>();
                        $this$filterTo$iv$iv = $this$filterTo$iv$iv.iterator();
                        while ($this$filterTo$iv$iv.hasNext()) {
                            element$iv$iv = $this$filterTo$iv$iv.next();
                            var5_5 = (String)element$iv$iv;
                            if (!(Intrinsics.areEqual((Object)var5_5, (Object)var2_2.getSelectedLanguage()) == false)) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        otherLanguages = (List)var3_3;
                        if (((Collection)otherLanguages).isEmpty() == false) {
                            PlayerViewModel.access$launchBackgroundExtractionForLanguages(this.this$0, this.$state.getAnimeId(), this.$state.getEpisodeNumber(), (List)var1_1);
                        }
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
    private final Object refreshCacheSilently$72b156b5$6b16be3a() {
        void var2_2;
        void var3_3;
        void var1_1;
        PlayerViewModel playerViewModel = this;
        List<ServerPlayer> servers = playerViewModel.allowedPlayerServers(playerViewModel.rawServers);
        PlayerUiState state2 = (PlayerUiState)this._uiState.getValue();
        long generation = this.countdownGeneration;
        if (servers.isEmpty()) {
            return Unit.INSTANCE;
        }
        Job job2 = this.backgroundExtractionJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.backgroundExtractionJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((List<ServerPlayer>)var1_1, (long)var3_3, this, (PlayerUiState)var2_2, null){
            private int I$0;
            private int I$1;
            private int I$2;
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private int label;
            private /* synthetic */ List<ServerPlayer> $servers;
            private /* synthetic */ long $generation;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ PlayerUiState $state;
            {
                void var2_2;
                void var1_1;
                this.$servers = var1_1;
                this.$generation = var2_2;
                this.this$0 = $receiver;
                this.$state = $state;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                block21: {
                    block20: {
                        var9_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        block2 : switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                successIndex = -1;
                                resolvedServersList = new ArrayList<E>();
                                var4_6 = ((Iterable)this.$servers).iterator();
                                var5_8 = 0;
lbl9:
                                // 6 sources

                                while (var4_6.hasNext()) {
                                    index = var5_8++;
                                    server = (ServerPlayer)var4_6.next();
                                    if (ServerAccessPolicy.isFallbackOnly(server.getServerName()) && ((Collection)resolvedServersList).isEmpty() == false) break block2;
                                    this.L$0 = resolvedServersList;
                                    this.L$1 = var4_6;
                                    this.L$2 = server;
                                    this.I$0 = successIndex;
                                    this.I$1 = var5_8;
                                    this.I$2 = index;
                                    this.label = 1;
                                    v0 = TimeoutKt.withTimeout((long)15000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super ExtractionResult>, Object>(this.this$0, server, null){
                                        private int label;
                                        private /* synthetic */ PlayerViewModel this$0;
                                        private /* synthetic */ ServerPlayer $server;
                                        {
                                            void var3_3;
                                            void var2_2;
                                            void var1_1;
                                            this.this$0 = var1_1;
                                            this.$server = var2_2;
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
                                                    Object object2 = PlayerViewModel.access$extractForPlayback(this.this$0, this.$server, (Continuation)this);
                                                    if (object2 != object) return object2;
                                                    return object;
                                                }
                                                case 1: {
                                                    void var1_1;
                                                    ResultKt.throwOnFailure((Object)$result);
                                                    Object object2 = var1_1;
                                                    return object2;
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
                                        private Object invoke(CoroutineScope p1, Continuation<? super ExtractionResult> p2) {
                                            void var2_2;
                                            void var1_1;
                                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                        }
                                    }), (Continuation)((Continuation)this));
                                    ** if (v0 != var9_2) goto lbl25
lbl24:
                                    // 1 sources

                                    return var9_2;
lbl25:
                                    // 1 sources

                                    ** GOTO lbl37
                                }
                                break;
                            }
                            case 1: {
                                index = this.I$2;
                                var5_8 = this.I$1;
                                successIndex = this.I$0;
                                server = (ServerPlayer)this.L$2;
                                var4_6 = (Iterator)this.L$1;
                                resolvedServersList = (List)this.L$0;
                                try {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
lbl37:
                                    // 2 sources

                                    var8_14 = (ExtractionResult)v0;
                                }
                                catch (TimeoutCancellationException v1) {
                                    ** GOTO lbl9
                                }
                                catch (CancellationException v2) {
                                    $result = v2;
                                    throw v2;
                                }
                                catch (Exception v3) {
                                    ** GOTO lbl9
                                }
                                result = var8_14;
                                if (this.$generation != PlayerViewModel.access$getCountdownGeneration$p(this.this$0) || !Intrinsics.areEqual((Object)((PlayerUiState)PlayerViewModel.access$get_uiState$p(this.this$0).getValue()).getSelectedLanguage(), (Object)this.$state.getSelectedLanguage())) {
                                    return Unit.INSTANCE;
                                }
                                if (!(result instanceof ExtractionResult.Success)) ** GOTO lbl9
                                resolved = new ResolvedServer(server.getServerName(), ((ExtractionResult.Success)result).getStreamUrl(), ((ExtractionResult.Success)result).getHeaders());
                                resolvedServersList.add(resolved);
                                if (successIndex >= 0) ** GOTO lbl9
                                successIndex = index;
                                ** GOTO lbl9
                            }
                        }
                        if (!(((Collection)resolvedServersList).isEmpty() == false)) break block20;
                        $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                        $this$iv.getTag();
                        result = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Debug;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "\ud83d\udd04 refreshCacheSilently: " + resolvedServersList.size() + " servers extracted silently";
                        }
                        this.L$0 = resolvedServersList;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.I$0 = successIndex;
                        this.label = 2;
                        if (this.this$0.getStreamCache().clear((Continuation<? super Unit>)((Continuation)this)) == var9_2) {
                            return var9_2;
                        }
                        ** GOTO lbl77
                        {
                            case 2: {
                                successIndex = this.I$0;
                                resolvedServersList = (List)this.L$0;
                                ResultKt.throwOnFailure((Object)this_$iv$iv);
lbl77:
                                // 2 sources

                                $this$iv = resolvedServersList.iterator();
lbl78:
                                // 3 sources

                                while ($this$iv.hasNext()) {
                                    resolved = (ResolvedServer)$this$iv.next();
                                    this.L$0 = resolvedServersList;
                                    this.L$1 = $this$iv;
                                    this.L$2 = SpillingKt.nullOutSpilledVariable((Object)resolved);
                                    this.I$0 = successIndex;
                                    this.label = 3;
                                    if (this.this$0.getStreamCache().put(this.$state.getSelectedLanguage(), resolved, (Continuation<? super Unit>)((Continuation)this)) != var9_2) continue;
                                    return var9_2;
                                }
                                break;
                            }
                            case 3: {
                                successIndex = this.I$0;
                                (ResolvedServer)this.L$2;
                                $this$iv = (Logger)this.L$1;
                                resolvedServersList = (List)this.L$0;
                                ResultKt.throwOnFailure((Object)this_$iv$iv);
                                ** GOTO lbl78
                            }
                        }
                        this.L$0 = resolvedServersList;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.I$0 = successIndex;
                        this.label = 4;
                        if (PlayerViewModel.access$updateCachedState(this.this$0, (Continuation)this) == var9_2) {
                            return var9_2;
                        }
                        ** GOTO lbl108
                        {
                            case 4: {
                                successIndex = this.I$0;
                                resolvedServersList = (List)this.L$0;
                                ResultKt.throwOnFailure((Object)this_$iv$iv);
lbl108:
                                // 2 sources

                                if (($this$iv = ((PlaybackState)this.this$0.getPlaybackState().getValue()).isBuffering()) && successIndex >= 0) {
                                    bestServer = (ResolvedServer)CollectionsKt.first((List)var3_5);
                                    $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                                    $this$iv.getTag();
                                    this_$iv$iv = (BaseLogger)$this$iv;
                                    severity$iv$iv = Severity.Debug;
                                    this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var2_4);
                                    PlayerViewModel.access$switchToPlaybackServer(this.this$0, bestServer);
                                }
                                break block21;
                            }
                        }
                    }
                    $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                    $this$iv.getTag();
                    this_$iv$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Warn;
                    var1_1.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                }
                return Unit.INSTANCE;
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
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public final void changeLanguage(String newLanguage) {
        void var3_3;
        void var2_2;
        void this_$iv$iv;
        Intrinsics.checkNotNullParameter((Object)newLanguage, (String)"newLanguage");
        String canonicalLanguage = LanguageMapper.toDbCode(newLanguage);
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            void var1_1;
            String cfr_ignored_0 = "changeLanguage: " + (String)var1_1 + " -> " + canonicalLanguage;
        }
        PlayerUiState state2 = (PlayerUiState)this._uiState.getValue();
        Job job2 = this.languageChangeJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        if (Intrinsics.areEqual((Object)canonicalLanguage, (Object)state2.getSelectedLanguage())) {
            return;
        }
        long generation = this.countdownGeneration;
        this.languageChangeJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((String)var2_2, generation, this, (PlayerUiState)var3_3, null){
            private int I$0;
            private Object L$0;
            private Object L$1;
            private Object L$2;
            private Object L$3;
            private Object L$4;
            private int label;
            private /* synthetic */ String $canonicalLanguage;
            private /* synthetic */ long $generation;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ PlayerUiState $state;
            {
                void var2_2;
                void var1_1;
                this.$canonicalLanguage = var1_1;
                this.$generation = var2_2;
                this.this$0 = $receiver;
                this.$state = $state;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                block25: {
                    var13_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result /* !! */ );
                            v0 = LanguageMapper.toDownloadInt(this.$canonicalLanguage);
                            if (v0 == null) break;
                            var4_3 = v0;
                            var5_4 /* !! */  = this.this$0;
                            $result /* !! */  = this.$state;
                            this.I$0 = code = ((Number)var4_3).intValue();
                            this.label = 1;
                            v1 = PlayerViewModel.access$getDownloadRepository$p(var5_4 /* !! */ ).getCompletedDownloadPath($result /* !! */ .getAnimeId(), $result /* !! */ .getEpisodeNumber(), code, (Continuation<? super String>)this);
                            if (v1 == var13_2) {
                                return var13_2;
                            }
                            ** GOTO lbl21
                        }
                        case 1: {
                            ResultKt.throwOnFailure((Object)$result /* !! */ );
                            v1 = $result /* !! */ ;
lbl21:
                            // 2 sources

                            v2 = (String)v1;
                            break block25;
                        }
                    }
                    v2 = downloadedPath = null;
                }
                if (this.$generation != PlayerViewModel.access$getCountdownGeneration$p(this.this$0)) {
                    return Unit.INSTANCE;
                }
                current = (PlayerUiState)PlayerViewModel.access$get_uiState$p(this.this$0).getValue();
                if (current.isOfflineMode() && downloadedPath == null) {
                    network = (NetworkState)PlayerViewModel.access$getNetworkMonitor$p(this.this$0).getState().getValue();
                    if (!network.isDetermined() || !network.isAvailable()) {
                        PlayerViewModel.access$get_events$p(this.this$0).tryEmit((Object)new PlayerEvent.ShowSnackbar("Sin conexi\u00f3n"));
                        return Unit.INSTANCE;
                    }
                    if (!PlayerViewModel.access$canStreamFromDownload(this.this$0, current)) {
                        return Unit.INSTANCE;
                    }
                }
                BuildersKt.launch$default((CoroutineScope)PlayerViewModel.access$getApplicationScope$p(this.this$0), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, this.$state, this.$canonicalLanguage, null){
                    private int label;
                    private /* synthetic */ PlayerViewModel this$0;
                    private /* synthetic */ PlayerUiState $state;
                    private /* synthetic */ String $canonicalLanguage;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$state = var2_2;
                        this.$canonicalLanguage = var3_3;
                        super(2, $completion);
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
                                if (PlayerViewModel.access$getAppSettingsRepository$p(this.this$0).setPreferredLanguageForAnime(this.$state.getAnimeId(), this.$canonicalLanguage, (Continuation<? super Unit>)((Continuation)this)) != object) return Unit.INSTANCE;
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
                PlayerViewModel.access$setPendingServerFallback$p(this.this$0, null);
                v3 = PlayerViewModel.access$getFallbackExtractionJob$p(this.this$0);
                if (v3 != null) {
                    Job.cancel$default((Job)v3, null, (int)1, null);
                }
                var5_4 /* !! */  = Boxing.boxLong((long)PlayerViewModel.access$getPlatformPlayer$p(this.this$0).snapshotPositionMs());
                $result /* !! */  = this.this$0;
                code = ((Number)var5_4 /* !! */ ).longValue();
                resumePositionMs /* !! */  = (code > 0L || PlayerViewModel.access$getLocalSeekWasRequested$p((PlayerViewModel)$result /* !! */ ) != false) != false ? var5_4 /* !! */  : null;
                this.this$0.saveProgress();
                if (downloadedPath != null) {
                    PlayerViewModel.access$loadOfflineEpisode(this.this$0, this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage, downloadedPath, resumePositionMs /* !! */ );
                    return Unit.INSTANCE;
                }
                if (current.isOfflineMode()) {
                    PlayerViewModel.access$loadEpisode(this.this$0, this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage, resumePositionMs /* !! */ );
                    return Unit.INSTANCE;
                }
                var5_4 /* !! */  = PlayerViewModel.access$get_uiState$p(this.this$0);
                $result /* !! */  = this.$canonicalLanguage;
                while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv /* !! */  = PlayerUiState.copy$default$d738bed((PlayerUiState)(var6_11 /* !! */  = (PlayerUiState)prevValue$iv), false, null, null, null, null, null, (String)$result /* !! */ , null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -65)))) {
                }
                nextValue$iv /* !! */  = this.this$0;
                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)downloadedPath);
                this.L$1 = SpillingKt.nullOutSpilledVariable((Object)current);
                this.L$2 = resumePositionMs /* !! */ ;
                this.L$3 = nextValue$iv /* !! */ ;
                this.label = 2;
                v4 = this.this$0.getStreamCache().getServers(this.$canonicalLanguage, (Continuation<? super List<ResolvedServer>>)((Continuation)this));
                if (v4 == var13_2) {
                    return var13_2;
                }
                ** GOTO lbl74
                {
                    case 2: {
                        nextValue$iv /* !! */  = (PlayerViewModel)this.L$3;
                        resumePositionMs /* !! */  = (Long)this.L$2;
                        current = (PlayerUiState)this.L$1;
                        downloadedPath = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result /* !! */ );
                        v4 = $result /* !! */ ;
lbl74:
                        // 2 sources

                        $result /* !! */  = PlayerViewModel.access$allowedResolvedServers(nextValue$iv /* !! */ , (List)v4);
                        prevValue$iv = $result /* !! */ .iterator();
                        while (prevValue$iv.hasNext()) {
                            element$iv = prevValue$iv.next();
                            it = (ResolvedServer)element$iv;
                            if (!(ServerAccessPolicy.isFallbackOnly(it.getServerName()) == false)) continue;
                            v5 = element$iv;
                            ** GOTO lbl84
                        }
                        v5 = null;
lbl84:
                        // 2 sources

                        cachedServer = v5;
                        if (cachedServer == null) break;
                        $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                        $this$iv.getTag();
                        it = (BaseLogger)$this$iv;
                        severity$iv$iv /* !! */  = Severity.Debug;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv /* !! */ ) <= 0) {
                            "changeLanguage: cache hit \u2192 " + cachedServer.getServerName();
                        }
                        $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            it = (PlayerUiState)prevValue$iv;
                            severity$iv$iv /* !! */  = cachedServer;
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv /* !! */  = PlayerUiState.copy$default$d738bed(it, false, null, (String)(this_$iv$iv = cachedServer.getStreamUrl()), var10_14 = cachedServer.getHeaders(), (ResolvedServer)severity$iv$iv /* !! */ , null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, 2146959331))));
                        PlatformPlayer.swapUrl$default$5b19468(PlayerViewModel.access$getPlatformPlayer$p(this.this$0), cachedServer.getStreamUrl(), cachedServer.getHeaders(), false, 4);
                        nextValue$iv /* !! */  = this.this$0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)downloadedPath);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)current);
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)resumePositionMs /* !! */ );
                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)cachedServer);
                        this.L$4 = nextValue$iv /* !! */ ;
                        this.label = 3;
                        v6 = this.this$0.getStreamCache().getServers(this.$canonicalLanguage, (Continuation<? super List<ResolvedServer>>)((Continuation)this));
                        if (v6 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl120
                    }
                    case 3: {
                        nextValue$iv /* !! */  = (PlayerViewModel)this.L$4;
                        cachedServer = (ResolvedServer)this.L$3;
                        resumePositionMs /* !! */  = (Long)this.L$2;
                        current = (PlayerUiState)this.L$1;
                        downloadedPath = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$this$update$iv);
                        v6 = $this$update$iv;
lbl120:
                        // 2 sources

                        cachedServers = PlayerViewModel.access$allowedResolvedServers(nextValue$iv /* !! */ , (List)v6);
                        $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            v7 = (PlayerUiState)prevValue$iv;
                            this_$iv$iv = v7;
                            this_$iv$iv = cachedServers;
                            var8_12 = v7;
                            destination$iv$iv = new ArrayList<E>();
                            $this$filterNotTo$iv$iv = $this$filterNotTo$iv$iv.iterator();
                            while ($this$filterNotTo$iv$iv.hasNext()) {
                                element$iv$iv = $this$filterNotTo$iv$iv.next();
                                server = (ResolvedServer)element$iv$iv;
                                if (ServerAccessPolicy.isFallbackOnly(server.getServerName())) continue;
                                destination$iv$iv.add(element$iv$iv);
                            }
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(var8_12, false, null, null, null, null, (List)($this$filterNotTo$iv$iv = (List)destination$iv$iv), null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -33))));
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_9);
                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var3_10);
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)resumePositionMs /* !! */ );
                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)cachedServer);
                        this.L$4 = SpillingKt.nullOutSpilledVariable((Object)cachedServers);
                        this.label = 4;
                        v8 = FlowKt.first(PlayerViewModel.access$getPlayerRepository$p(this.this$0).getPlaybackServersForPlayer(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage), (Continuation)((Continuation)this));
                        if (v8 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl162
                    }
                    case 4: {
                        (List)this.L$4;
                        (ResolvedServer)this.L$3;
                        (Long)this.L$2;
                        (PlayerUiState)this.L$1;
                        (String)this.L$0;
                        ResultKt.throwOnFailure((Object)cachedServers);
                        v8 = cachedServers;
lbl162:
                        // 2 sources

                        var8_12 = v8;
                        var6_11 /* !! */  = this.this$0;
                        p0 = (List)var8_12;
                        servers = PlayerViewModel.access$allowedPlayerServers(var6_11 /* !! */ , p0);
                        if (this.$generation == PlayerViewModel.access$getCountdownGeneration$p(this.this$0)) {
                            PlayerViewModel.access$setRawServers$p(this.this$0, servers);
                        }
                        return Unit.INSTANCE;
                    }
                }
                $this$iv = PlayerViewModel.access$getLog$p(this.this$0);
                $this$iv.getTag();
                p0 = (BaseLogger)var1_1;
                severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                PlayerViewModel.access$loadEpisode(this.this$0, this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage, resumePositionMs /* !! */ );
                return Unit.INSTANCE;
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
    public final void onNetworkChanged(String fromNetwork, String toNetwork) {
        void var1_1;
        BaseLogger this_$iv$iv;
        Severity severity$iv$iv;
        Logger $this$iv;
        void var2_2;
        Object prevValue$iv;
        void this_$iv$iv2;
        Intrinsics.checkNotNullParameter((Object)fromNetwork, (String)"fromNetwork");
        Intrinsics.checkNotNullParameter((Object)toNetwork, (String)"toNetwork");
        Logger $this$iv2 = this.log;
        $this$iv2.getTag();
        $this$iv2 = (BaseLogger)$this$iv2;
        Severity severity$iv$iv2 = Severity.Debug;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2) <= 0) {
            String cfr_ignored_0 = "Network changed: " + fromNetwork + " -> " + (String)toNetwork;
        }
        if (((PlayerUiState)this._uiState.getValue()).isOfflineMode()) {
            $this$iv2 = this.log;
            $this$iv2.getTag();
            $this$iv2 = (BaseLogger)$this$iv2;
            severity$iv$iv2 = Severity.Debug;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2);
            return;
        }
        if (((PlayerUiState)this._uiState.getValue()).getAdInProgress()) {
            $this$iv2 = this.log;
            $this$iv2.getTag();
            $this$iv2 = (BaseLogger)$this$iv2;
            severity$iv$iv2 = Severity.Debug;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2);
            this._events.tryEmit((Object)new PlayerEvent.ShowSnackbar("Cambio de red detectado"));
            return;
        }
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        do {
            prevValue$iv = $this$update$iv.getValue();
            toNetwork = (PlayerUiState)prevValue$iv;
            PlayerUiState nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState)toNetwork, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, "Red cambiada, actualizando enlaces...", null, 0.0f, false, false, false, false, false, false, null, false, false, -1048577);
        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)var2_2));
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (DelayKt.delay((long)3000L, (Continuation)((Continuation)this)) == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl11
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
lbl11:
                        // 2 sources

                        $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                        do {
                            v0 /* !! */  = nextValue$iv = Intrinsics.areEqual((Object)(it = (PlayerUiState)(prevValue$iv = $this$update$iv.getValue())).getNetworkBanner(), (Object)"Red cambiada, actualizando enlaces...") != false ? PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1048577) : nextValue$iv;
                        } while (!$this$update$iv.compareAndSet(var2_2, (Object)var3_3));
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
        this.saveProgress();
        boolean bl = ((PlaybackState)this.playbackState.getValue()).getBufferedPositionMs() > ((PlaybackState)this.playbackState.getValue()).getPositionMs();
        if (bl) {
            $this$iv = this.log;
            $this$iv.getTag();
            severity$iv$iv2 = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Debug;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                private int label;
                private /* synthetic */ PlayerViewModel this$0;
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
                            if (PlayerViewModel.access$refreshCacheSilently(this.this$0, (Continuation)this) != object) return Unit.INSTANCE;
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
            return;
        }
        $this$iv = this.log;
        $this$iv.getTag();
        this_$iv$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var1_1);
        this.retryAll();
    }

    /*
     * WARNING - void declaration
     */
    private void onNoInternet() {
        void var3_10;
        void var2_9;
        void var1_3;
        PlayerUiState this_$iv$iv;
        PlayerUiState nextValue$iv;
        Object prevValue$iv;
        void this_$iv$iv2;
        if (((PlayerUiState)this._uiState.getValue()).isOfflineMode()) {
            void this_$iv$iv3;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            BaseLogger baseLogger = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Debug;
            this_$iv$iv3.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            return;
        }
        if (((PlayerUiState)this._uiState.getValue()).getAdInProgress()) {
            Logger $this$iv = this.log;
            $this$iv.getTag();
            BaseLogger this_$iv$iv3 = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Debug;
            this_$iv$iv3.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            return;
        }
        boolean hasBuffer = ((PlaybackState)this.playbackState.getValue()).getBufferedPositionMs() > ((PlaybackState)this.playbackState.getValue()).getPositionMs();
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "onNoInternet: hasBuffer=" + hasBuffer;
        }
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(this_$iv$iv = (PlayerUiState)prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.NoInternet(hasBuffer), hasBuffer ? "Sin conexi\u00f3n a internet" : null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572865)))) {
        }
        if (var1_3 != false) {
            BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                private int label;
                private /* synthetic */ PlayerViewModel this$0;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super(2, (Continuation)var2_2);
                }

                /*
                 * Unable to fully structure code
                 * Could not resolve type clashes
                 */
                public final Object invokeSuspend(Object $result) {
                    var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            this.label = 1;
                            if (DelayKt.delay((long)3000L, (Continuation)((Continuation)this)) == var2_2) {
                                return var2_2;
                            }
                            ** GOTO lbl11
                        }
                        case 1: {
                            ResultKt.throwOnFailure((Object)$result);
lbl11:
                            // 2 sources

                            $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                            do {
                                v0 /* !! */  = nextValue$iv = Intrinsics.areEqual((Object)(it = (PlayerUiState)(prevValue$iv = $this$update$iv.getValue())).getNetworkBanner(), (Object)"Sin conexi\u00f3n a internet") != false ? PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1048577) : nextValue$iv;
                            } while (!$this$update$iv.compareAndSet(var2_2, (Object)var3_3));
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
            return;
        }
        $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        if (var2_9.getConfig().getMinSeverity().compareTo((Enum)var3_10) <= 0) {
            String cfr_ignored_1 = "onNoInternet: sin buffer \u2192 guardando posici\u00f3n actual: " + ((PlaybackState)this.playbackState.getValue()).getPositionMs() / 1000L + "s y pausando";
        }
        this.saveProgress();
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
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
                void var1_1;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)var1_1);
                this.this$0.pause();
                return Unit.INSTANCE;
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
     * Unable to fully structure code
     */
    public final void onPlaybackError(int code, String message) {
        block42: {
            block39: {
                block41: {
                    block40: {
                        block38: {
                            block37: {
                                Intrinsics.checkNotNullParameter((Object)message, (String)"message");
                                $this$iv = this.log;
                                $this$iv.getTag();
                                var5_8 = (BaseLogger)$this$iv;
                                severity$iv$iv = Severity.Error;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                    "PlaybackError: code=" + code + " msg=" + (String)message;
                                }
                                if (!((PlayerUiState)this._uiState.getValue()).isOfflineMode()) break block37;
                                if (StringsKt.contains((CharSequence)((CharSequence)message), (CharSequence)"INTERNET_DISCONNECTED", (boolean)true) || StringsKt.contains((CharSequence)((CharSequence)message), (CharSequence)"ERR_CONNECTION", (boolean)true) || StringsKt.contains((CharSequence)((CharSequence)message), (CharSequence)"ERR_NAME_NOT_RESOLVED", (boolean)true) || StringsKt.contains((CharSequence)((CharSequence)message), (CharSequence)"net::", (boolean)true) || StringsKt.contains((CharSequence)((CharSequence)message), (CharSequence)"Unable to resolve host", (boolean)true)) ** GOTO lbl-1000
                                v0 = 2000 <= code ? code < 2003 : false;
                                if (v0) lbl-1000:
                                // 2 sources

                                {
                                    v1 = true;
                                } else {
                                    v1 = $this$iv = false;
                                }
                                if (v1) {
                                    $this$iv = this.log;
                                    $this$iv.getTag();
                                    severity$iv$iv = (BaseLogger)$this$iv;
                                    severity$iv$iv = Severity.Error;
                                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                        "\u26a0\ufe0f Offline Playback Error: Missing segments or decryption key in cache! code=" + code + " msg=" + (String)message;
                                    }
                                    $this$update$iv = this._uiState;
                                    while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(this_$iv$iv = (PlayerUiState)prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.PlaybackFailed(code, "Debes cargar el capitulo, asi sea un segundo con internet para que sea reconocido y ya luego podras verlo cuando quieras sin internet (Bug sera corregido si es posible, despues)."), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524290)))) {
                                    }
                                    return;
                                }
                            }
                            if ((stateDuringAd = (PlayerUiState)this._uiState.getValue()).getAdInProgress()) {
                                if (stateDuringAd.getAdInProgress() || this.adSessionToken != null) {
                                    v2 = stateDuringAd.getStreamUrl();
                                    if (v2 != null) {
                                        url = v2;
                                        this.playbackErrorDuringAd = new DeferredPlaybackError(url, new PlaybackError(code, (String)message));
                                    }
                                    $this$iv = this.log;
                                    $this$iv.getTag();
                                    this_$iv$iv = (BaseLogger)$this$iv;
                                    severity$iv$iv = Severity.Debug;
                                    this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                }
                                return;
                            }
                            if (PlayerViewModelKt.isExplicitInternetDisconnected((String)message) && !((PlayerUiState)this._uiState.getValue()).isOfflineMode()) {
                                this.pendingServerFallback = null;
                                $this$iv = this.log;
                                $this$iv.getTag();
                                this_$iv$iv = (BaseLogger)$this$iv;
                                severity$iv$iv = Severity.Debug;
                                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                this.saveProgress();
                                $this$update$iv = this._uiState;
                                do {
                                    prevValue$iv = $this$update$iv.getValue();
                                    nextValue$iv = (PlayerUiState)prevValue$iv;
                                } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(nextValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.NoInternet(false), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572866))));
                                BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                                    private int label;
                                    private /* synthetic */ PlayerViewModel this$0;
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
                                        void var1_1;
                                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        this.this$0.pause();
                                        return Unit.INSTANCE;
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
                                return;
                            }
                            $this$update$iv = message;
                            Intrinsics.checkNotNullParameter((Object)$this$update$iv, (String)"message");
                            v3 = $this$update$iv.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"toLowerCase(...)");
                            prevValue$iv = v3;
                            if ((StringsKt.contains$default((CharSequence)v3, (CharSequence)"response code: 502", (boolean)false, (int)2, null) != false || StringsKt.contains$default((CharSequence)prevValue$iv, (CharSequence)"http 502", (boolean)false, (int)2, null) != false || StringsKt.contains$default((CharSequence)prevValue$iv, (CharSequence)"502 bad gateway", (boolean)false, (int)2, null) != false || StringsKt.contains$default((CharSequence)prevValue$iv, (CharSequence)"502 \u2013", (boolean)false, (int)2, null) != false || StringsKt.contains$default((CharSequence)prevValue$iv, (CharSequence)"502 -", (boolean)false, (int)2, null) != false) && !((PlayerUiState)this._uiState.getValue()).isOfflineMode()) {
                                $this$iv = this.log;
                                $this$iv.getTag();
                                this_$iv$iv = (BaseLogger)$this$iv;
                                severity$iv$iv = Severity.Warn;
                                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                this.recoverFromServerPlaybackFailure(code, (String)message);
                                return;
                            }
                            $this$iv = code == -3 || code == 2002 || StringsKt.contains((CharSequence)((CharSequence)message), (CharSequence)"Timeout en segmento", (boolean)true) != false || StringsKt.contains((CharSequence)((CharSequence)message), (CharSequence)"timeout", (boolean)true) != false || StringsKt.contains((CharSequence)((CharSequence)message), (CharSequence)"IO_NETWORK_CONNECTION_TIMEOUT", (boolean)true) != false;
                            if ($this$iv && !((PlayerUiState)this._uiState.getValue()).isOfflineMode()) {
                                this.recoverFromServerPlaybackFailure(code, (String)message);
                                return;
                            }
                            prematureHlsEof = code == -100;
                            if (prematureHlsEof) break block38;
                            v4 = 3001 <= code ? code < 3004 : false;
                            if (!v4 && code != -13 && code != -17) break block39;
                        }
                        if (((PlayerUiState)this._uiState.getValue()).isOfflineMode()) break block39;
                        $this$iv = this.log;
                        $this$iv.getTag();
                        var10_29 = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Error;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "Invalid HLS data detected: code=" + code + " msg=" + message;
                        }
                        v5 = this.linkRecoveryJob;
                        v6 = v5 != null ? v5.isActive() : false;
                        if (v6) {
                            return;
                        }
                        if (prematureHlsEof && ((PlayerUiState)this._uiState.getValue()).getCountdownSeconds() != null) {
                            this.cancelCountdown();
                        }
                        state = (PlayerUiState)this._uiState.getValue();
                        v7 = this.activeSourceServer;
                        if (v7 == null) {
                            block35: {
                                severity$iv$iv = this.rawServers;
                                for (E element$iv : severity$iv$iv) {
                                    var7_31 = (ServerPlayer)element$iv;
                                    v8 = state.getCurrentServer();
                                    if (!Intrinsics.areEqual((Object)var7_31.getServerName(), (Object)(v8 != null ? v8.getServerName() : null))) continue;
                                    v9 = element$iv;
                                    break block35;
                                }
                                v9 = null;
                            }
                            v7 = sourceServer = (ServerPlayer)v9;
                        }
                        if (!prematureHlsEof) break block40;
                        if (sourceServer == null) ** GOTO lbl-1000
                        v10 = state.getSelectedLanguage();
                        v11 = sourceServer.getServerName().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue((Object)v11, (String)"toLowerCase(...)");
                        if (this.prematureEofRetriedSources.add((Pair<String, String>)TuplesKt.to((Object)v10, (Object)v11))) {
                            v12 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v12 = false;
                        }
                        break block41;
                    }
                    v12 = canRetrySource = this.manifestRecoveryRetryCount <= 0;
                }
                if (sourceServer != null && canRetrySource) {
                    if (var3_6 == 0) {
                        severity$iv$iv = this.manifestRecoveryRetryCount;
                        this.manifestRecoveryRetryCount = severity$iv$iv + 1;
                    }
                    this.saveProgress();
                    resumePositionMs = RangesKt.coerceAtLeast((long)this.platformPlayer.snapshotPositionMs(), (long)0L);
                    this.linkRecoveryJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, sourceServer, state, resumePositionMs, code, message, null){
                        private int label;
                        private /* synthetic */ PlayerViewModel this$0;
                        private /* synthetic */ ServerPlayer $sourceServer;
                        private /* synthetic */ PlayerUiState $state;
                        private /* synthetic */ long $resumePositionMs;
                        private /* synthetic */ int $code;
                        private /* synthetic */ String $message;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.this$0 = var1_1;
                            this.$sourceServer = var2_2;
                            this.$state = var3_3;
                            this.$resumePositionMs = $resumePositionMs;
                            this.$code = $code;
                            this.$message = $message;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object $result) {
                            var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    this.label = 1;
                                    if (PlayerViewModel.access$extractAndPlay(this.this$0, CollectionsKt.listOf((Object)this.$sourceServer), this.$state.getSelectedLanguage(), false, true, Boxing.boxLong((long)this.$resumePositionMs), (Continuation)this) == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl11
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)$result);
lbl11:
                                    // 2 sources

                                    v0 = PlayerViewModel.access$getExtractionJob$p(this.this$0);
                                    if (v0 == null) break;
                                    this.label = 2;
                                    if (v0.join((Continuation)this) != var2_2) break;
                                    return var2_2;
                                }
                                case 2: {
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    break;
                                }
                            }
                            if (((PlayerUiState)PlayerViewModel.access$get_uiState$p(this.this$0).getValue()).getError() instanceof PlayerError.AllServersFailed) {
                                PlayerViewModel.access$recoverFromServerPlaybackFailure(this.this$0, this.$code, this.$message);
                            }
                            return Unit.INSTANCE;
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
                    return;
                }
                $this$update$iv = this._uiState;
                while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(canRetrySource = (PlayerUiState)prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524289)))) {
                }
                this.recoverFromServerPlaybackFailure(code, (String)message);
                return;
            }
            if (!((PlayerUiState)this._uiState.getValue()).isOfflineMode() && (state = code == 2004 || StringsKt.contains((CharSequence)((CharSequence)message), (CharSequence)"404", (boolean)true) != false || StringsKt.contains((CharSequence)((CharSequence)message), (CharSequence)"403", (boolean)true) != false)) {
                $this$iv = this.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Error;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    "\u26a0\ufe0f Expired stream link or 404/403 detected: code=" + code + " msg=" + message;
                }
                v13 = this.linkRecoveryJob;
                v14 = v13 != null ? v13.isActive() : false;
                if (v14) {
                    return;
                }
                if (this.linkExpirationRetryCount < 2) {
                    this_$iv$iv = this.linkExpirationRetryCount;
                    this.linkExpirationRetryCount = this_$iv$iv + 1;
                    this.saveProgress();
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Warn;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "\ud83d\udd04 Renewing only the active expired stream (" + this.linkExpirationRetryCount + "/2)";
                    }
                    state = (PlayerUiState)this._uiState.getValue();
                    v15 = this.activeSourceServer;
                    if (v15 == null) {
                        block36: {
                            var10_30 = this.rawServers;
                            for (E element$iv : var10_30) {
                                var3_7 = (ServerPlayer)element$iv;
                                v16 = state.getCurrentServer();
                                if (!Intrinsics.areEqual((Object)var3_7.getServerName(), (Object)(v16 != null ? v16.getServerName() : null))) continue;
                                v17 = element$iv;
                                break block36;
                            }
                            v17 = null;
                        }
                        v15 = sourceServer = (ServerPlayer)v17;
                    }
                    if (v15 != null) {
                        this.linkRecoveryJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, sourceServer, state, code, message, null){
                            private int label;
                            private /* synthetic */ PlayerViewModel this$0;
                            private /* synthetic */ ServerPlayer $sourceServer;
                            private /* synthetic */ PlayerUiState $state;
                            private /* synthetic */ int $code;
                            private /* synthetic */ String $message;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$sourceServer = var2_2;
                                this.$state = var3_3;
                                this.$code = $code;
                                this.$message = $message;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object $result) {
                                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        this.label = 1;
                                        if (PlayerViewModel.extractAndPlay$default$37b2d285(this.this$0, CollectionsKt.listOf((Object)this.$sourceServer), this.$state.getSelectedLanguage(), false, false, null, (Continuation)this, 24) == var2_2) {
                                            return var2_2;
                                        }
                                        ** GOTO lbl11
                                    }
                                    case 1: {
                                        ResultKt.throwOnFailure((Object)$result);
lbl11:
                                        // 2 sources

                                        v0 = PlayerViewModel.access$getExtractionJob$p(this.this$0);
                                        if (v0 == null) break;
                                        this.label = 2;
                                        if (v0.join((Continuation)this) != var2_2) break;
                                        return var2_2;
                                    }
                                    case 2: {
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        break;
                                    }
                                }
                                if (((PlayerUiState)PlayerViewModel.access$get_uiState$p(this.this$0).getValue()).getError() instanceof PlayerError.AllServersFailed) {
                                    PlayerViewModel.access$recoverFromServerPlaybackFailure(this.this$0, this.$code, this.$message);
                                }
                                return Unit.INSTANCE;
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
                        return;
                    }
                }
                this.recoverFromServerPlaybackFailure(code, (String)message);
                return;
            }
            if (((PlayerUiState)this._uiState.getValue()).isOfflineMode()) break block42;
            state = message;
            var3_6 = code;
            Intrinsics.checkNotNullParameter(state, (String)"message");
            if (PlayerViewModelKt.isExplicitInternetDisconnected(state)) ** GOTO lbl-1000
            if (var3_6 == -3 || var3_6 == -12668) ** GOTO lbl-1000
            v18 = 2000 <= var3_6 ? var3_6 < 2005 : false;
            if (v18 || StringsKt.contains((CharSequence)((CharSequence)state), (CharSequence)"ERR_CONNECTION", (boolean)true) || StringsKt.contains((CharSequence)((CharSequence)state), (CharSequence)"ERR_NAME_NOT_RESOLVED", (boolean)true) || StringsKt.contains((CharSequence)((CharSequence)state), (CharSequence)"Unable to resolve host", (boolean)true)) lbl-1000:
            // 2 sources

            {
                v19 = true;
            } else lbl-1000:
            // 2 sources

            {
                v19 = false;
            }
            if (v19) {
                this.recoverFromServerPlaybackFailure(code, (String)message);
                return;
            }
        }
        $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(var9_21 = (PlayerUiState)prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.PlaybackFailed(code, (String)message), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524289)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void dismissError() {
        PlayerUiState playerUiState;
        void var2_2;
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            playerUiState = (PlayerUiState)prevValue$iv;
            PlayerUiState nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572865);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)playerUiState));
    }

    /*
     * WARNING - void declaration
     */
    public final void onNetworkRestored() {
        PlayerError currentError = ((PlayerUiState)this._uiState.getValue()).getError();
        switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{PlayerError.NoInternet.class, PlayerError.PlaybackFailed.class, PlayerError.AllServersFailed.class}, (Object)currentError, 0)) {
            case 0: 
            case 1: 
            case 2: {
                void var2_3;
                PlayerUiState nextValue$iv;
                Object prevValue$iv;
                PlayerUiState this_$iv$iv;
                Logger $this$iv = this.log;
                $this$iv.getTag();
                BaseLogger baseLogger = (BaseLogger)$this$iv;
                Severity severity$iv$iv = Severity.Debug;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    String cfr_ignored_0 = "Network restored \u2014 recovering from " + Reflection.getOrCreateKotlinClass(currentError.getClass()).getSimpleName();
                }
                boolean needsResume = switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{PlayerError.NoInternet.class, PlayerError.PlaybackFailed.class, PlayerError.AllServersFailed.class}, (Object)currentError, 0)) {
                    case 0 -> {
                        if (!((PlayerError.NoInternet)currentError).getHasBuffer()) {
                            yield true;
                        }
                        yield false;
                    }
                    case 1 -> true;
                    case 2 -> true;
                    default -> throw new NoWhenBranchMatchedException();
                };
                MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
                while (!$this$update$iv.compareAndSet(prevValue$iv = $this$update$iv.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(this_$iv$iv = (PlayerUiState)prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, "Conexi\u00f3n restaurada", null, 0.0f, false, false, false, false, false, false, null, false, false, -1572865)))) {
                }
                if (var2_3 != false) {
                    void var1_1;
                    this.retryAll((PlayerError)var1_1);
                }
                BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                    private int label;
                    private /* synthetic */ PlayerViewModel this$0;
                    {
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * Unable to fully structure code
                     * Could not resolve type clashes
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                this.label = 1;
                                if (DelayKt.delay((long)3000L, (Continuation)((Continuation)this)) == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl11
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
lbl11:
                                // 2 sources

                                $this$update$iv = PlayerViewModel.access$get_uiState$p(this.this$0);
                                do {
                                    v0 /* !! */  = nextValue$iv = Intrinsics.areEqual((Object)(it = (PlayerUiState)(prevValue$iv = $this$update$iv.getValue())).getNetworkBanner(), (Object)"Conexi\u00f3n restaurada") != false ? PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1048577) : nextValue$iv;
                                } while (!$this$update$iv.compareAndSet(var2_2, (Object)var3_3));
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
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void saveProgress() {
        void var1_1;
        boolean completedByCountdown;
        Integer n = ((PlayerUiState)this._uiState.getValue()).getCountdownSeconds();
        boolean bl = completedByCountdown = n != null && n == 0;
        if (this.isCastingActive()) {
            PlayerViewModel playerViewModel = this;
            if (playerViewModel.castPlayback.getDurationMs() > 0L) {
                PlayerViewModel playerViewModel2 = this;
                playerViewModel = playerViewModel2;
                playerViewModel = this;
                playerViewModel2.saveProgressInternal(playerViewModel2.castPlayback.getPositionMs(), playerViewModel.castPlayback.getDurationMs(), this.castPlayback.isFinished() || completedByCountdown);
            }
            return;
        }
        PlayerViewModel playerViewModel = this;
        playerViewModel.saveProgressInternal(playerViewModel.platformPlayer.snapshotPositionMs(), this.platformPlayer.snapshotDurationMs(), ((PlaybackState)this.platformPlayer.getState().getValue()).isEnded() || var1_1 != false);
    }

    public final void saveProgressBeforeDesktopStop$KawaiiAnimesKMP_composeApp() {
        if (this.savedProgressBeforeDesktopStop) {
            return;
        }
        this.saveProgress();
        this.savedProgressBeforeDesktopStop = true;
    }

    /*
     * WARNING - void declaration
     */
    private final void saveProgressAtPosition(long positionMs, long fallbackDurationMs, boolean completed) {
        void var3_2;
        void var1_1;
        this.saveProgressInternal((long)var1_1, (long)var3_2, completed);
    }

    private static /* synthetic */ void saveProgressAtPosition$default$f0dfd6f(PlayerViewModel playerViewModel, long l, long l2, boolean bl, int n) {
        playerViewModel.saveProgressAtPosition(l, l2, false);
    }

    /*
     * WARNING - void declaration
     */
    private final void saveProgressInternal(long positionMs, long fallbackDurationMs, boolean completed) {
        void var1_1;
        void var3_2;
        void duration;
        PlayerUiState state2 = (PlayerUiState)this._uiState.getValue();
        long l = duration = (!this.isCastingActive() || fallbackDurationMs <= 0L) && ((PlaybackState)this.playbackState.getValue()).getDurationMs() > 0L ? ((PlaybackState)this.playbackState.getValue()).getDurationMs() : var3_2;
        if (state2.getEpisodeId() <= 0 || state2.getStreamUrl() == null || duration <= 0L) {
            return;
        }
        void maxPosition = duration * 99L / 100L;
        long clampedPosition = completed ? 0L : RangesKt.coerceAtMost((long)var1_1, (long)maxPosition);
        BuildersKt.launch$default((CoroutineScope)this.applicationScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(state2, clampedPosition, (long)duration, completed, this, null){
            private int label;
            private /* synthetic */ PlayerUiState $state;
            private /* synthetic */ long $clampedPosition;
            private /* synthetic */ long $duration;
            private /* synthetic */ boolean $completed;
            private /* synthetic */ PlayerViewModel this$0;
            {
                void var2_2;
                void var1_1;
                this.$state = var1_1;
                this.$clampedPosition = var2_2;
                this.$duration = $duration;
                this.$completed = $completed;
                this.this$0 = $receiver;
                super(2, $completion);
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
                        if (BuildersKt.withContext((CoroutineContext)((CoroutineContext)NonCancellable.INSTANCE), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$state, this.$clampedPosition, this.$duration, this.$completed, this.this$0, null){
                            private Object L$0;
                            private Object L$1;
                            private int label;
                            private /* synthetic */ PlayerUiState $state;
                            private /* synthetic */ long $clampedPosition;
                            private /* synthetic */ long $duration;
                            private /* synthetic */ boolean $completed;
                            private /* synthetic */ PlayerViewModel this$0;
                            {
                                void var2_2;
                                void var1_1;
                                this.$state = var1_1;
                                this.$clampedPosition = var2_2;
                                this.$duration = $duration;
                                this.$completed = $completed;
                                this.this$0 = $receiver;
                                super(2, $completion);
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object invokeSuspend(Object $result) {
                                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        progress = new WatchProgress(this.$state.getEpisodeId(), this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$clampedPosition, this.$duration, this.$completed, "");
                                        networkState = (NetworkState)PlayerViewModel.access$getNetworkMonitor$p(this.this$0).getState().getValue();
                                        if (!networkState.isDetermined() || networkState.isAvailable()) break;
                                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)progress);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable((Object)networkState);
                                        this.label = 1;
                                        v0 = PlayerViewModel.access$getUserListsRepository$p(this.this$0).updateProgressLocally-gIAlu-s((WatchProgress)progress, (Continuation<? super Result<Unit>>)((Continuation)this));
                                        if (v0 == var3_2) {
                                            return var3_2;
                                        }
                                        ** GOTO lbl37
                                    }
                                    case 1: {
                                        (NetworkState)this.L$1;
                                        (WatchProgress)this.L$0;
                                        ResultKt.throwOnFailure((Object)progress);
                                        v0 = ((Result)progress).unbox-impl();
                                        ** GOTO lbl37
                                    }
                                }
                                this.L$0 = SpillingKt.nullOutSpilledVariable((Object)progress);
                                this.L$1 = SpillingKt.nullOutSpilledVariable((Object)networkState);
                                this.label = 2;
                                v0 = PlayerViewModel.access$getUserListsRepository$p(this.this$0).updateProgress-gIAlu-s((WatchProgress)progress, (Continuation<? super Result<Unit>>)((Continuation)this));
                                if (v0 == var3_2) {
                                    return var3_2;
                                }
                                ** GOTO lbl37
                                {
                                    case 2: {
                                        (NetworkState)this.L$1;
                                        (WatchProgress)this.L$0;
                                        ResultKt.throwOnFailure((Object)progress);
                                        v0 = ((Result)progress).unbox-impl();
lbl37:
                                        // 4 sources

                                        progress = v0;
                                        progress = v0;
                                        networkState = this.this$0;
                                        var3_2 = this.$state;
                                        var8_4 = this.$clampedPosition;
                                        var10_6 = this.$duration;
                                        var4_8 = this.$completed;
                                        if (Result.isSuccess-impl((Object)progress)) {
                                            (Unit)progress;
                                            $this$iv = PlayerViewModel.access$getLog$p((PlayerViewModel)networkState);
                                            $this$iv.getTag();
                                            $this$iv = (BaseLogger)$this$iv;
                                            severity$iv$iv = Severity.Debug;
                                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                                "\ud83d\udcbe Progress saved: ep" + var3_2.getEpisodeNumber() + " @ " + var8_4 / 1000L + "s / " + var10_6 / 1000L + "s, completed=" + (var4_8 != false);
                                            }
                                        }
                                        this_$iv$iv = this.this$0;
                                        v1 = Result.exceptionOrNull-impl((Object)progress);
                                        if (v1 != null) {
                                            var3_2 = v1;
                                            e = v1;
                                            $this$iv = PlayerViewModel.access$getLog$p(this_$iv$iv);
                                            $this$iv.getTag();
                                            progress = (BaseLogger)$this$iv;
                                            severity$iv$iv = Severity.Error;
                                            if (var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_3) <= 0) {
                                                "\u26a0\ufe0f Error saving progress: " + e.getMessage();
                                            }
                                        }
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
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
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
    }

    private static /* synthetic */ void saveProgressInternal$default$f0dfd6f(PlayerViewModel playerViewModel, long l, long l2, boolean bl, int n) {
        if ((n & 2) != 0) {
            l2 = 0L;
        }
        if ((n & 4) != 0) {
            bl = false;
        }
        playerViewModel.saveProgressInternal(l, l2, bl);
    }

    private void saveProgressAndPause() {
        this.endTemporarySpeedBoost();
        this.platformPlayer.pause();
        this.saveProgress();
    }

    /*
     * Unable to fully structure code
     */
    private final Object restoreProgress(Continuation<? super Long> $completion) {
        if (!($completion instanceof restoreProgress.1)) ** GOTO lbl-1000
        var2_4 = $completion;
        if ((var2_4.label & -2147483648) != 0) {
            var2_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ PlayerViewModel this$0;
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
                    return PlayerViewModel.access$restoreProgress(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var3_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                episodeId = ((PlayerUiState)this._uiState.getValue()).getEpisodeId();
                if (episodeId <= 0) {
                    return Boxing.boxLong((long)0L);
                }
                $continuation.I$0 = episodeId;
                $continuation.label = 1;
                v0 = this.userListsRepository.getProgressForEpisode(episodeId, (Continuation<? super WatchProgress>)$continuation);
                if (v0 == var3_6) {
                    return var3_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                $continuation.I$0;
                ResultKt.throwOnFailure((Object)episodeId);
                v0 = episodeId;
lbl26:
                // 2 sources

                if ((saved = (WatchProgress)v0) != null && !saved.getCompleted() && saved.getPositionMs() > 0L) {
                    savedProgress = saved.getDurationMs() > 0L ? (float)saved.getPositionMs() / (float)saved.getDurationMs() * 100.0f : 0.0f;
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    if (var3_6.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "Restoring position from DB: " + saved.getPositionMs() / 1000L + "s (" + (int)var2_5 + "%)";
                    }
                    return Boxing.boxLong((long)var1_3.getPositionMs());
                }
                return Boxing.boxLong((long)0L);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final void markAsViewed() {
        void var1_1;
        if (this.hasMarkedViewed) {
            return;
        }
        this.hasMarkedViewed = true;
        PlayerUiState state2 = (PlayerUiState)this._uiState.getValue();
        if (state2.getEpisodeId() <= 0 || state2.getAnimeId() <= 0) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((PlayerUiState)var1_1, this, null){
            private PlayerViewModel L$1$5f790d9c;
            private PlayerUiState L$2$5f790d9c;
            private Object L$3;
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ PlayerUiState $state;
            private /* synthetic */ PlayerViewModel this$0;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$state = var1_1;
                this.this$0 = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_4 = (CoroutineScope)this.L$0;
                var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $result = $this$launch;
                        var3_6 = this.this$0;
                        var4_7 = this.$state;
                        this.L$0 = $this$launch;
                        this.L$1$5f790d9c = var3_6;
                        this.L$2$5f790d9c = var4_7;
                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$invokeSuspend_u24lambda_u240);
                        this.label = 1;
                        if (PlayerViewModel.access$getUserListsRepository$p(var3_6).markEpisodeViewed(var4_7.getEpisodeId(), var4_7.getAnimeId(), (Continuation<? super Unit>)this) == var5_5) {
                            return var5_5;
                        }
                        ** GOTO lbl26
                    }
                    case 1: {
                        (CoroutineScope)this.L$3;
                        var4_7 = this.L$2$5f790d9c;
                        var3_6 = this.L$1$5f790d9c;
                        try {
                            ResultKt.throwOnFailure((Object)$this$invokeSuspend_u24lambda_u240);
lbl26:
                            // 2 sources

                            $this$iv = PlayerViewModel.access$getLog$p(var3_6);
                            $this$iv.getTag();
                            $this$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Debug;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "\ud83d\udc41 Episode marked as viewed: ep" + var4_7.getEpisodeNumber();
                            }
                            this_$iv$iv = Result.constructor-impl((Object)Unit.INSTANCE);
                        }
                        catch (Throwable this_$iv$iv) {
                            this_$iv$iv = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)this_$iv$iv));
                        }
                        severity$iv$iv = this.this$0;
                        if (Result.exceptionOrNull-impl((Object)this_$iv$iv) != null) {
                            $this$iv = PlayerViewModel.access$getLog$p(severity$iv$iv);
                            $this$iv.getTag();
                            $this$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Error;
                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                        }
                        if (this.$state.isOfflineMode()) ** GOTO lbl93
                        this_$iv$iv = $this$launch;
                        severity$iv$iv = this.this$0;
                        var4_7 = this.$state;
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_4);
                        this.L$1$5f790d9c = severity$iv$iv;
                        this.L$2$5f790d9c = var4_7;
                        this.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$invokeSuspend_u24lambda_u242);
                        this.label = 2;
                        if (PlayerViewModel.access$getAnimeRepository$p(severity$iv$iv).setViewsAnime(var4_7.getAnimeId(), var4_7.getEpisodeId(), (Continuation<? super Unit>)this) == var5_5) {
                            return var5_5;
                        }
                        ** GOTO lbl69
                    }
                    case 2: {
                        (CoroutineScope)this.L$3;
                        var4_7 = this.L$2$5f790d9c;
                        severity$iv$iv = this.L$1$5f790d9c;
                        try {
                            ResultKt.throwOnFailure((Object)$this$invokeSuspend_u24lambda_u242);
lbl69:
                            // 2 sources

                            $this$iv = PlayerViewModel.access$getLog$p(severity$iv$iv);
                            $this$iv.getTag();
                            $this$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Debug;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "\ud83d\udc41 Public view reported: anime=" + var4_7.getAnimeId() + ", episode=" + var4_7.getEpisodeId();
                            }
                            this_$iv$iv = Result.constructor-impl((Object)Unit.INSTANCE);
                        }
                        catch (Throwable this_$iv$iv) {
                            this_$iv$iv = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)this_$iv$iv));
                        }
                        severity$iv$iv = this.this$0;
                        var4_7 = this.$state;
                        if (Result.exceptionOrNull-impl((Object)this_$iv$iv) != null) {
                            $this$iv = PlayerViewModel.access$getLog$p(severity$iv$iv);
                            $this$iv.getTag();
                            severity$iv$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Warn;
                            if (var3_6.getConfig().getMinSeverity().compareTo((Enum)var1_1) <= 0) {
                                "Could not report public view: anime=" + var4_7.getAnimeId() + ", episode=" + var4_7.getEpisodeId();
                            }
                        }
lbl93:
                        // 6 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                markAsViewed.1 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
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
    private void toggleVideoScale() {
        void var3_3;
        void var2_2;
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        do {
            void this_$iv$iv;
            Object prevValue$iv = $this$update$iv.getValue();
            PlayerUiState it = (PlayerUiState)prevValue$iv;
            VideoScaleMode videoScaleMode = it.getVideoScaleMode();
            EnumEntries<VideoScaleMode> enumEntries = VideoScaleMode.getEntries();
            VideoScaleMode next = (VideoScaleMode)((Object)enumEntries.get((videoScaleMode.ordinal() + 1) % enumEntries.size()));
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Debug;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_0 = "Video scale: " + it.getVideoScaleMode().getLabel() + " \u2192 " + next.getLabel();
            }
            PlayerSessionPreferences.retainVideoScaleMode(next);
            PlayerUiState nextValue$iv = PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, next, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -131073);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
    }

    /*
     * WARNING - void declaration
     */
    public final void toggleControlsLock() {
        void var3_3;
        void var2_2;
        this.endTemporarySpeedBoost();
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        do {
            void this_$iv$iv;
            Object prevValue$iv;
            PlayerUiState it;
            boolean newLocked = !(it = (PlayerUiState)(prevValue$iv = $this$update$iv.getValue())).isControlsLocked();
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Debug;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_0 = "Controls lock: " + newLocked;
            }
            PlayerUiState nextValue$iv = PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, newLocked, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -262145);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
    }

    public final void playOrReplay() {
        if (((PlaybackState)this.platformPlayer.getState().getValue()).isEnded()) {
            this.cancelCountdown();
            this.automaticAdvanceRequested = false;
            this.countdownCancelled = false;
            this.platformPlayer.seekTo(0L);
        }
        this.platformPlayer.play();
    }

    /*
     * WARNING - void declaration
     */
    public final void bindCastPlayback(StateFlow<CastPlaybackState> remote) {
        void var1_1;
        Intrinsics.checkNotNullParameter(remote, (String)"remote");
        Job job2 = this.castObservation;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.castObservation = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((StateFlow<CastPlaybackState>)var1_1, this, null){
            private int label;
            private /* synthetic */ StateFlow<CastPlaybackState> $remote;
            private /* synthetic */ PlayerViewModel this$0;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$remote = var1_1;
                this.this$0 = var2_2;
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
                        if (this.$remote.collect(new FlowCollector(this.this$0){
                            private /* synthetic */ PlayerViewModel this$0;
                            {
                                void var1_1;
                                this.this$0 = var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object emit$1ee3e1c7$7e265436(CastPlaybackState it) {
                                void var1_1;
                                this.this$0.updateCastState((CastPlaybackState)var1_1);
                                return Unit.INSTANCE;
                            }
                        }, (Continuation)this) != object) throw new KotlinNothingValueException();
                        return object;
                    }
                    case 1: {
                        void var1_1;
                        ResultKt.throwOnFailure((Object)var1_1);
                        throw new KotlinNothingValueException();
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

    private final boolean isCastingActive() {
        return this.castPlayback.getPhase().getOwnsPlayback();
    }

    private final long getCastPositionMs() {
        return this.castPlayback.getPositionMs();
    }

    private final long getCastDurationMs() {
        return this.castPlayback.getDurationMs();
    }

    /*
     * WARNING - void declaration
     */
    public final void updateCastState(CastPlaybackState remote) {
        void var1_1;
        void var2_2;
        long l;
        long l2;
        Intrinsics.checkNotNullParameter((Object)remote, (String)"remote");
        PlayerUiState ui = (PlayerUiState)this._uiState.getValue();
        if (!remote.matchesMedia(ui.getAnimeId(), ui.getEpisodeNumber(), ui.getSelectedLanguage())) {
            return;
        }
        CastPlaybackState previous = this.castPlayback;
        if (previous.getPhase().getOwnsPlayback() && !remote.getPhase().getOwnsPlayback()) {
            if (previous.isFinished()) {
                this.saveProgressAtPosition(0L, previous.getDurationMs(), true);
            } else if (remote.getPositionMs() > 0L) {
                this.platformPlayer.seekTo(remote.getPositionMs());
                int n = 4;
                n = 0;
                l2 = remote.getDurationMs();
                l = remote.getPositionMs();
                PlayerViewModel playerViewModel = this;
                playerViewModel.saveProgressAtPosition(l, l2, false);
            }
        }
        this.castPlayback = remote;
        if (remote.getPhase().getOwnsPlayback()) {
            this.endTemporarySpeedBoost();
            this.platformPlayer.pause();
        }
        if (this.castCheckpoint.shouldSave((CastPlaybackState)var2_2, remote)) {
            int n = 4;
            n = 0;
            l2 = remote.getDurationMs();
            l = remote.getPositionMs();
            PlayerViewModel playerViewModel = this;
            playerViewModel.saveProgressAtPosition(l, l2, false);
        }
        if (remote.getPhase().getOwnsPlayback() && !remote.getCanStartCountdown() && !var1_1.isFinished() && this.countdownJob != null) {
            this.cancelCountdown();
            this.countdownCancelled = false;
        }
    }

    public final void play() {
        this.platformPlayer.play();
    }

    public final void pause() {
        this.endTemporarySpeedBoost();
        this.platformPlayer.pause();
    }

    /*
     * WARNING - void declaration
     */
    public final void cancelPendingAdOnExit() {
        PlayerUiState playerUiState;
        void var2_2;
        this.playbackErrorDuringAd = null;
        Job job2 = this.pendingAdStart;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.pendingAdStart = null;
        if (this.adSessionToken != null) {
        }
        this.adSessionToken = null;
        this.adState = AdState.DONE;
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            playerUiState = (PlayerUiState)prevValue$iv;
            PlayerUiState nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -50331649);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)playerUiState));
    }

    /*
     * WARNING - void declaration
     */
    public final void setPlaybackSpeed(float speed) {
        Object prevValue$iv;
        PlayerUiState playerUiState;
        PlayerUiState nextValue$iv;
        void var3_3;
        this.endTemporarySpeedBoost();
        PlayerSessionPreferences.retainPlaybackSpeed(speed);
        this.platformPlayer.setPlaybackSpeed(speed);
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState = (PlayerUiState)(prevValue$iv = $this$update$iv.getValue()), false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, speed, false, false, false, false, false, false, null, false, false, -4194305)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    private void beginTemporarySpeedBoost() {
        PlayerUiState playerUiState;
        void var2_2;
        PlayerUiState ui = (PlayerUiState)this._uiState.getValue();
        PlaybackState playback = (PlaybackState)this.platformPlayer.getState().getValue();
        if (this.isCleared || ui.isSpeedBoostActive() || ui.isControlsLocked() || ui.isLoading() || ui.getStreamUrl() == null || ui.getError() != null || ui.isAdPending() || ui.getAdInProgress() || ui.isAdBlockerDetected() || this.isCastingActive() || !playback.isPlaying() || playback.isEnded()) {
            return;
        }
        temporarySpeedOwner = this.speedBoostToken;
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            playerUiState = (PlayerUiState)prevValue$iv;
            PlayerUiState nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, true, false, false, false, false, false, null, false, false, -8388609);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)playerUiState));
        this.platformPlayer.setPlaybackSpeed(2.0f);
    }

    /*
     * WARNING - void declaration
     */
    private void endTemporarySpeedBoost() {
        PlayerUiState playerUiState;
        void var2_2;
        if (!((PlayerUiState)this._uiState.getValue()).isSpeedBoostActive()) {
            return;
        }
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            playerUiState = (PlayerUiState)prevValue$iv;
            PlayerUiState nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -8388609);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)playerUiState));
        if (temporarySpeedOwner == this.speedBoostToken) {
            temporarySpeedOwner = null;
            this.platformPlayer.setPlaybackSpeed(((PlayerUiState)this._uiState.getValue()).getPlaybackSpeed());
        }
    }

    private final void restoreSessionPlaybackSpeed() {
        this.setPlaybackSpeed(PlayerSessionPreferences.INSTANCE.getPlaybackSpeed());
    }

    /*
     * WARNING - void declaration
     */
    public final void setAnime4KQuality(String qualityKey) {
        Object prevValue$iv;
        PlayerUiState playerUiState;
        PlayerUiState nextValue$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)qualityKey, (String)"qualityKey");
        this.platformPlayer.setAnime4KQuality(qualityKey);
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState = (PlayerUiState)(prevValue$iv = $this$update$iv.getValue()), false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, qualityKey, false, false, -536870913)))) {
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void seekTo(long positionMs) {
        void var1_1;
        this.localSeekWasRequested = true;
        this.platformPlayer.seekTo((long)var1_1);
    }

    /*
     * Unable to fully structure code
     */
    public final Object castStartPositionMs(Continuation<? super Long> $completion) {
        if (!($completion instanceof castStartPositionMs.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                PlayerUiState L$0$5f790d9c;
                long J$0;
                /* synthetic */ Object result;
                private /* synthetic */ PlayerViewModel this$0;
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
                    return this.this$0.castStartPositionMs((Continuation<? super Long>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                identity = (PlayerUiState)this._uiState.getValue();
                position = RangesKt.coerceAtLeast((long)this.platformPlayer.snapshotPositionMs(), (long)0L);
                if (position <= 0L && !this.localSeekWasRequested && !((PlaybackState)this.platformPlayer.getState().getValue()).isEnded()) ** GOTO lbl17
                v0 = position;
                ** GOTO lbl31
lbl17:
                // 1 sources

                $continuation.L$0$5f790d9c = identity;
                $continuation.J$0 = var3_6;
                $continuation.label = 1;
                v1 = this.restoreProgress((Continuation<? super Long>)$continuation);
                if (v1 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl30
            }
            case 1: {
                $continuation.J$0;
                identity = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl30:
                // 2 sources

                v0 = ((Number)v1).longValue();
lbl31:
                // 2 sources

                start = v0;
                current = (PlayerUiState)this._uiState.getValue();
                var3_7 = Boxing.boxLong((long)start);
                ((Number)var3_7).longValue();
                if (current.getAnimeId() == identity.getAnimeId() && current.getEpisodeNumber() == identity.getEpisodeNumber() && Intrinsics.areEqual((Object)var2_4.getSelectedLanguage(), (Object)var1_1.getSelectedLanguage()) != false) {
                    return var3_7;
                }
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    protected final void onCleared() {
        void var2_2;
        void var1_1;
        this.endTemporarySpeedBoost();
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        if (var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2) <= 0) {
            String cfr_ignored_0 = "\u274c DESTROYED \u2014 route=" + this.route + " (anime=" + this.initialAnimeId + ", ep=" + this.initialEpisodeNumber + ", lang=" + this.initialLanguageCode + ")";
        }
        this.isCleared = true;
        this.networkMonitor.stopMonitoring();
        super.onCleared();
        if (!this.savedProgressBeforeDesktopStop) {
            this.saveProgress();
        }
        this.platformPlayer.setAnime4KQuality("OFF");
        this.cancelPendingAdOnExit();
        this.pendingServerFallback = null;
        Job job2 = this.extractionJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Job job3 = this.backgroundExtractionJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        Job job4 = this.sameLanguageBackgroundExtractionJob;
        if (job4 != null) {
            Job.cancel$default((Job)job4, null, (int)1, null);
        }
        Job job5 = this.fallbackExtractionJob;
        if (job5 != null) {
            Job.cancel$default((Job)job5, null, (int)1, null);
        }
        Job job6 = this.linkRecoveryJob;
        if (job6 != null) {
            Job.cancel$default((Job)job6, null, (int)1, null);
        }
        Job job7 = this.countdownJob;
        if (job7 != null) {
            Job.cancel$default((Job)job7, null, (int)1, null);
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private final boolean shouldLoadAd(AppSettings settings) {
        void var2_3;
        void this_$iv$iv;
        boolean bl;
        void this_$iv$iv2;
        boolean isAdExempt22 = this.isExemptFromEpisodeAds();
        boolean adRewarded = ((PlayerUiState)this._uiState.getValue()).getAdRewarded();
        boolean pointUnlocked = ((PlayerUiState)this._uiState.getValue()).getPointUnlocked();
        boolean adBlockerDetected = ((PlayerUiState)this._uiState.getValue()).isAdBlockerDetected();
        int episodeId = ((PlayerUiState)this._uiState.getValue()).getEpisodeId();
        boolean isGateRewarded = this.episodeAdGateManager.isAdRewarded(episodeId);
        boolean showAdNext = this.episodeAdGateManager.shouldShowAdNext(settings.getShowAdNext());
        EpisodeAdFrequency adFrequency = settings.getEpisodeAdFrequency();
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
        $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "  isAdExempt=" + isAdExempt22;
        }
        $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_1 = "  adRewarded(UiState from DB)=" + adRewarded;
        }
        $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_2 = "  isGateRewarded=" + isGateRewarded;
        }
        $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_3 = "  pointUnlocked(local DB)=" + pointUnlocked;
        }
        $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_4 = "  showAdNext=" + showAdNext;
        }
        $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_5 = "  episodeAdFrequency=" + adFrequency;
        }
        $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_6 = "  adBlockerDetected=" + adBlockerDetected;
        }
        $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_7 = "  episodeId=" + episodeId;
        }
        boolean bl2 = showAdNext;
        boolean bl3 = pointUnlocked;
        boolean bl4 = isGateRewarded;
        void var5_6 = bl;
        boolean bl5 = isAdExempt22;
        bl = adBlockerDetected;
        EpisodeAdFrequency isAdExempt22 = adFrequency;
        Intrinsics.checkNotNullParameter((Object)((Object)isAdExempt22), (String)"frequency");
        EpisodeAdDecision decision2 = !(bl = !bl && !bl5 && var5_6 == false && !bl4 && !bl3) ? EpisodeAdDecision.EXEMPT : (isAdExempt22 == EpisodeAdFrequency.EVERY_EPISODE ? EpisodeAdDecision.SHOW : (bl2 ? EpisodeAdDecision.SHOW : EpisodeAdDecision.SKIP_ALTERNATE_TURN));
        Logger $this$iv2 = this.log;
        $this$iv2.getTag();
        severity$iv$iv = (BaseLogger)$this$iv2;
        Severity severity$iv$iv2 = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var2_3) <= 0) {
            void var1_1;
            String cfr_ignored_8 = "  \u2192 adDecision=" + decision2 + " (frequency=" + (EpisodeAdFrequency)var1_1 + ")";
        }
        if (decision2 == EpisodeAdDecision.SKIP_ALTERNATE_TURN) {
            this.episodeAdGateManager.markAlternateTurnSkipped();
        }
        return decision2 == EpisodeAdDecision.SHOW;
    }

    /*
     * WARNING - void declaration
     */
    private final void loadAdIfNeeded(AppSettings settings) {
        void var1_1;
        void var3_3;
        void var2_2;
        void this_$iv$iv;
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "loadAdIfNeeded() \u2014 adState=" + this.adState;
        }
        if (this.adState != AdState.IDLE) {
            $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Debug;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_1 = "  \u23ed\ufe0f Ignorando \u2014 adState=" + this.adState + " (no es IDLE)";
            }
            return;
        }
        this.adState = AdState.LOADING;
        $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3);
        this.startAdIfRequired((AppSettings)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private final void startAdIfRequired(AppSettings settings) {
        void var1_1;
        void var2_4;
        void var3_6;
        void this_$iv$iv;
        PlayerUiState nextValue$iv2;
        Object prevValue$iv;
        if (!this.shouldLoadAd(settings)) {
            void this_$iv$iv2;
            PlayerUiState playerUiState;
            PlayerUiState nextValue$iv2;
            Object prevValue$iv2;
            this.adState = AdState.DONE;
            MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
            while (!$this$update$iv.compareAndSet(prevValue$iv2 = $this$update$iv.getValue(), (Object)(nextValue$iv2 = PlayerUiState.copy$default$d738bed(playerUiState = (PlayerUiState)prevValue$iv2, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -16777217)))) {
            }
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Debug;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            if (this.playbackErrorDuringAd != null) {
                this.resumeAfterAd$KawaiiAnimesKMP_composeApp();
            }
            return;
        }
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        do {
            prevValue$iv = $this$update$iv.getValue();
            nextValue$iv2 = (PlayerUiState)prevValue$iv;
        } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv2 = PlayerUiState.copy$default$d738bed(nextValue$iv2, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, true, false, false, false, false, null, false, false, -16777217))));
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var3_6) <= 0) {
            String cfr_ignored_0 = "  \ud83d\ude80 Cargando anuncio con AdManager (intento " + (this.adRetryCount + 1) + "/" + this.maxAdLoadAttempts + ")...";
        }
        int episodeId = ((PlayerUiState)this._uiState.getValue()).getEpisodeId();
        String token = AdManager.loadAd$default$1c12f386(this.adManager, null, () -> PlayerViewModel.startAdIfRequired$lambda$4(this), () -> PlayerViewModel.startAdIfRequired$lambda$5(this, episodeId), () -> PlayerViewModel.startAdIfRequired$lambda$6(this, (int)var2_4), arg_0 -> PlayerViewModel.startAdIfRequired$lambda$7(this, settings, arg_0), null, () -> PlayerViewModel.startAdIfRequired$lambda$8(this), 33);
        this.adSessionToken = var1_1;
    }

    /*
     * Unable to fully structure code
     */
    private void resumeAfterAd$KawaiiAnimesKMP_composeApp() {
        var1_1 = this.playbackErrorDuringAd;
        if (var1_1 == null) ** GOTO lbl-1000
        var3_3 = var2_2 = var1_1;
        var1_1 = Intrinsics.areEqual((Object)var2_2.getStreamUrl(), (Object)((PlayerUiState)this._uiState.getValue()).getStreamUrl()) != false ? var2_2 : null;
        if (var1_1 != null) {
            v0 = var1_1.getError();
        } else lbl-1000:
        // 2 sources

        {
            v0 = null;
        }
        deferredError = v0;
        this.playbackErrorDuringAd = null;
        if (this.networkMonitor.isOfflineBeforePlayback()) {
            $this$update$iv = this._uiState;
            do {
                prevValue$iv = $this$update$iv.getValue();
                it = (PlayerUiState)prevValue$iv;
                var4_4 = new PlayerError.NoInternet(false);
                nextValue$iv = PlayerUiState.copy$default$d738bed(it, false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, var4_4, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572868);
            } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)var3_3));
            this.platformPlayer.pause();
            this.saveProgress();
            return;
        }
        if (var1_1 != null) {
            this.onPlaybackError(var1_1.getCode(), var1_1.getMessage());
            return;
        }
        this.platformPlayer.play();
    }

    /*
     * WARNING - void declaration
     */
    private final void markEpisodeAdRewarded(int episodeId) {
        Object prevValue$iv;
        PlayerUiState it;
        PlayerUiState nextValue$iv;
        void var3_3;
        if (episodeId <= 0) {
            return;
        }
        this.episodeAdGateManager.markAdRewarded(episodeId);
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        while (!$this$update$iv.compareAndSet((Object)var3_3, (Object)(nextValue$iv = (it = (PlayerUiState)(prevValue$iv = $this$update$iv.getValue())).getEpisodeId() == episodeId ? PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, true, false, false, null, false, false, -67108865) : it))) {
        }
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateCachedState(Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateCachedState.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ PlayerViewModel this$0;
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
                    return PlayerViewModel.access$updateCachedState(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                currentLang = ((PlayerUiState)this._uiState.getValue()).getSelectedLanguage();
                var2_5 = this;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)currentLang);
                $continuation.L$1 = var2_5;
                $continuation.label = 1;
                v0 = this.streamCache.getServers(currentLang, (Continuation<? super List<ResolvedServer>>)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl26
            }
            case 1: {
                var2_5 = (PlayerViewModel)$continuation.L$1;
                currentLang = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                cachedServers = var2_5.allowedResolvedServers((List)v0);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)currentLang);
                $continuation.L$1 = cachedServers;
                $continuation.label = 2;
                v1 = this.streamCache.cachedLanguages((Continuation<? super Set<String>>)$continuation);
                if (v1 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl40
            }
            case 2: {
                cachedServers = (List<ResolvedServer>)$continuation.L$1;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl40:
                // 2 sources

                allCachedLangs = (Set)v1;
                $this$update$iv = this._uiState;
                do {
                    prevValue$iv = $this$update$iv.getValue();
                    v2 = (PlayerUiState)prevValue$iv;
                    var5_4 = v2;
                    var5_4 = cachedServers;
                    var6_6 = v2;
                    destination$iv$iv = new ArrayList<E>();
                    $this$filterNotTo$iv$iv = $this$filterNotTo$iv$iv.iterator();
                    while ($this$filterNotTo$iv$iv.hasNext()) {
                        element$iv$iv = $this$filterNotTo$iv$iv.next();
                        server = (ResolvedServer)element$iv$iv;
                        if (ServerAccessPolicy.isFallbackOnly(server.getServerName())) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                } while (!$this$update$iv.compareAndSet(prevValue$iv, (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(var6_6, false, null, null, null, null, (List)($this$filterNotTo$iv$iv = (List)destination$iv$iv), null, null, allCachedLangs, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -289))));
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void startProgressTracking() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    private final void startCountdown(int durationSeconds, int nextEpisode) {
        void var2_2;
        void var3_3;
        void var1_1;
        long generation = this.countdownGeneration;
        this.countdownCancelled = false;
        Job job2 = this.countdownJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.countdownJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((int)var1_1, (long)var3_3, this, (int)var2_2, null){
            private int I$0;
            private Object L$0;
            private int label;
            private /* synthetic */ int $durationSeconds;
            private /* synthetic */ long $generation;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ int $nextEpisode;
            {
                void var2_2;
                void var1_1;
                this.$durationSeconds = var1_1;
                this.$generation = var2_2;
                this.this$0 = $receiver;
                this.$nextEpisode = $nextEpisode;
                super(2, $completion);
            }

            /*
             * Exception decompiling
             */
            public final Object invokeSuspend(Object $result) {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[SWITCH], 8[CASE]], but top level block is 0[TRYBLOCK]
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
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredAssignment.dump(StructuredAssignment.java:69)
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
    public final void cancelCountdown() {
        PlayerUiState playerUiState;
        void var2_2;
        Job job2 = this.countdownJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.countdownJob = null;
        this.countdownCancelled = true;
        MutableStateFlow<PlayerUiState> $this$update$iv = this._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            playerUiState = (PlayerUiState)prevValue$iv;
            PlayerUiState nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -2097153);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)playerUiState));
    }

    private final void observeEpsilonRebuffering() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    private static String stalledEpsilonUrl(PlaybackState playback, PlayerUiState ui, NetworkState network) {
        void var2_2;
        String string2;
        if (!playback.isWaitingForMedia() || !playback.isBuffering() || playback.isPlaying() || playback.getError() != null || ((PlaybackState)((Object)string2)).isEnded() || ui.isOfflineMode() || ui.getError() != null || ui.isLoading() || ui.isAdPending() || ui.getAdInProgress() || ui.isAdBlockerDetected() || network.isDetermined() && !network.isAvailable() && var2_2.getTransport() == NetworkTransport.NONE) {
            return null;
        }
        String string3 = ui.getStreamUrl();
        if (string3 != null) {
            void var1_1;
            string2 = string3;
            ResolvedServer resolvedServer = var1_1.getCurrentServer();
            if (StringsKt.equals((String)(resolvedServer != null ? resolvedServer.getServerName() : null), (String)"Epsilon", (boolean)true)) {
                return string2;
            }
            return null;
        }
        return null;
    }

    private final void observePlaybackErrors() {
        BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)this), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit startAdIfRequired$lambda$4(PlayerViewModel this$0) {
        PlayerViewModel playerViewModel;
        PlayerUiState playerUiState;
        void var2_2;
        void this_$iv$iv;
        if (this$0.isCleared || ((PlayerUiState)this$0._uiState.getValue()).isOfflineMode()) {
            return Unit.INSTANCE;
        }
        this$0.endTemporarySpeedBoost();
        Logger $this$iv = this$0.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "Ad iniciado (token=" + this$0.adSessionToken + ") \u2014 pausando player";
        }
        this$0.adState = AdState.SHOWING;
        MutableStateFlow<PlayerUiState> $this$update$iv = this$0._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            playerUiState = (PlayerUiState)prevValue$iv;
            PlayerUiState nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, true, true, false, false, false, null, false, false, -50331649);
        } while (!$this$update$iv.compareAndSet((Object)var2_2, (Object)playerUiState));
        playerViewModel.platformPlayer.pause();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit startAdIfRequired$lambda$5(PlayerViewModel this$0, int $episodeId) {
        void var1_1;
        PlayerUiState playerUiState;
        Object object;
        Logger $this$iv = this$0.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (object.getConfig().getMinSeverity().compareTo((Enum)((Object)playerUiState)) <= 0) {
            String cfr_ignored_0 = "Recompensa confirmada (token=" + this$0.adSessionToken + ") \u2014 guardando adRewarded=true";
        }
        if (var1_1 > 0) {
            MutableStateFlow<PlayerUiState> mutableStateFlow;
            mutableStateFlow.episodeAdGateManager.markAdRewarded((int)var1_1);
            mutableStateFlow = mutableStateFlow._uiState;
            while (!mutableStateFlow.compareAndSet(object, (Object)(playerUiState = (playerUiState = (PlayerUiState)(object = mutableStateFlow.getValue())).getEpisodeId() == var1_1 ? PlayerUiState.copy$default$d738bed(playerUiState, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, true, false, false, null, false, false, -67108865) : playerUiState))) {
            }
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit startAdIfRequired$lambda$6(PlayerViewModel this$0, int $episodeId) {
        PlayerViewModel playerViewModel;
        void var3_4;
        void var1_2;
        void this_$iv$iv;
        Logger $this$iv = this$0.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Object severity$iv$iv = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "Ad recompensado cerrado (token=" + this$0.adSessionToken + ")";
        }
        if (this$0.isCleared || ((PlayerUiState)this$0._uiState.getValue()).isOfflineMode()) {
            return Unit.INSTANCE;
        }
        if (((PlayerUiState)this$0._uiState.getValue()).getEpisodeId() != $episodeId) {
            $this$iv = this$0.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Warn;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_1 = "Ad completado para episodeId=" + $episodeId + ", pero el VM est\u00e1 en episodeId=" + ((PlayerUiState)this$0._uiState.getValue()).getEpisodeId() + ". No toco UI/player.";
            }
            return Unit.INSTANCE;
        }
        this$0.adState = AdState.DONE;
        this$0.adSessionToken = null;
        this$0.adRetryCount = 0;
        MutableStateFlow<PlayerUiState> $this$update$iv = this$0._uiState;
        do {
            Object prevValue$iv = $this$update$iv.getValue();
            severity$iv$iv = (PlayerUiState)prevValue$iv;
            PlayerUiState nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState)severity$iv$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, true, false, false, null, false, false, -117440513);
        } while (!$this$update$iv.compareAndSet((Object)var1_2, (Object)var3_4));
        playerViewModel.resumeAfterAd$KawaiiAnimesKMP_composeApp();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit startAdIfRequired$lambda$7(PlayerViewModel this$0, AppSettings $settings, AdFailure failure2) {
        int $this$update$iv2;
        PlayerUiState nextValue$iv;
        Object prevValue$iv;
        Severity severity$iv$iv;
        void this_$iv$iv;
        Intrinsics.checkNotNullParameter((Object)((Object)failure2), (String)"failure");
        if (this$0.isCleared || ((PlayerUiState)this$0._uiState.getValue()).isOfflineMode()) {
            return Unit.INSTANCE;
        }
        Logger $this$iv = this$0.log;
        $this$iv.getTag();
        BaseLogger baseLogger = (BaseLogger)$this$iv;
        Object severity$iv$iv2 = Severity.Error;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2) <= 0) {
            String cfr_ignored_0 = "Ad finaliz\u00f3 sin recompensa: " + failure2 + " (token=" + this$0.adSessionToken + ")";
        }
        boolean wasShowing = this$0.adState == AdState.SHOWING;
        this$0.adSessionToken = null;
        boolean retryableLoadFailure = AdRetryPolicy.isRetryableLoadFailure(failure2, wasShowing);
        if (retryableLoadFailure && this$0.networkMonitor.isOfflineBeforePlayback()) {
            void this_$iv$iv2;
            $this$iv = this$0.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Warn;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            this$0.adState = AdState.IDLE;
            this$0.adRetryCount = 0;
            MutableStateFlow<PlayerUiState> $this$update$iv2 = this$0._uiState;
            while (!$this$update$iv2.compareAndSet(prevValue$iv = $this$update$iv2.getValue(), (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState)(severity$iv$iv2 = (PlayerUiState)prevValue$iv), false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -50331649)))) {
            }
            this$0.resumeAfterAd$KawaiiAnimesKMP_composeApp();
            return Unit.INSTANCE;
        }
        if ($this$update$iv2 == 0) {
            void this_$iv$iv3;
            $this$iv = this$0.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Debug;
            if (this_$iv$iv3.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                void var2_2;
                String cfr_ignored_1 = "Terminal de anuncio (" + (AdFailure)var2_2 + "). Continuando al video sin encadenar otra carga.";
            }
            this$0.adState = AdState.DONE;
            this$0.adRetryCount = 0;
            MutableStateFlow<PlayerUiState> $this$update$iv3 = this$0._uiState;
            do {
                prevValue$iv = $this$update$iv3.getValue();
                nextValue$iv = (PlayerUiState)prevValue$iv;
            } while (!$this$update$iv3.compareAndSet(prevValue$iv, (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(nextValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -50331649))));
            this$0.resumeAfterAd$KawaiiAnimesKMP_composeApp();
        } else {
            $this$update$iv2 = this$0.adRetryCount;
            this$0.adRetryCount = $this$update$iv2 + 1;
            if (AdRetryPolicy.shouldRetry(this$0.adRetryCount, this$0.maxAdLoadAttempts)) {
                void var1_1;
                void this_$iv$iv4;
                $this$iv = this$0.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Error;
                if (this_$iv$iv4.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    String cfr_ignored_2 = "Ad error en carga \u2014 intento " + this$0.adRetryCount + "/" + this$0.maxAdLoadAttempts + " fall\u00f3; reintentando";
                }
                this$0.adState = AdState.IDLE;
                AdManager cfr_ignored_3 = this$0.adManager;
                this$0.loadAdIfNeeded((AppSettings)var1_1);
            } else {
                PlayerViewModel playerViewModel;
                void this_$iv$iv5;
                $this$iv = this$0.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Error;
                if (this_$iv$iv5.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    String cfr_ignored_4 = "M\u00e1ximo de intentos (" + this$0.maxAdLoadAttempts + ") alcanzado \u2014 continuando sin ad";
                }
                this$0.adState = AdState.DONE;
                MutableStateFlow<PlayerUiState> $this$update$iv4 = this$0._uiState;
                do {
                    prevValue$iv = $this$update$iv4.getValue();
                    nextValue$iv = (PlayerUiState)prevValue$iv;
                } while (!$this$update$iv4.compareAndSet(prevValue$iv, (Object)(nextValue$iv = PlayerUiState.copy$default$d738bed(nextValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -50331649))));
                playerViewModel.resumeAfterAd$KawaiiAnimesKMP_composeApp();
            }
        }
        return Unit.INSTANCE;
    }

    private static final boolean startAdIfRequired$lambda$8(PlayerViewModel this$0) {
        return !this$0.isExemptFromEpisodeAds();
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$extractForPlayback(PlayerViewModel $this, ServerPlayer server, Continuation $completion) {
        void var2_2;
        void var1_1;
        PlayerViewModel playerViewModel = $this;
        if (ServerAccessPolicy.isFallbackOnly(var1_1.getServerName())) {
            return playerViewModel.extractorService.extractPlaybackFallback((ServerPlayer)var1_1, (Continuation<? super ExtractionResult>)var2_2);
        }
        return playerViewModel.extractorService.extractStream((ServerPlayer)var1_1, (Continuation<? super ExtractionResult>)var2_2);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$requestEpisodeChangeTargetInternal(PlayerViewModel $this, int targetEpisode, long expectedGeneration, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.requestEpisodeChangeTargetInternal((int)var1_1, (long)var2_2, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ EpisodeRepository access$getEpisodeRepository$p(PlayerViewModel $this) {
        return $this.episodeRepository;
    }

    public static final /* synthetic */ ChristmasGiftGate access$getChristmasGift$p(PlayerViewModel $this) {
        return $this.christmasGift;
    }

    public static final /* synthetic */ MutableSharedFlow access$get_events$p(PlayerViewModel $this) {
        return $this._events;
    }

    public static final /* synthetic */ AuthRepository access$getAuthRepository$p(PlayerViewModel $this) {
        return $this.authRepository;
    }

    public static final /* synthetic */ Logger access$getLog$p(PlayerViewModel $this) {
        return $this.log;
    }

    public static final /* synthetic */ DownloadRepository access$getDownloadRepository$p(PlayerViewModel $this) {
        return $this.downloadRepository;
    }

    public static final /* synthetic */ long access$getCountdownGeneration$p(PlayerViewModel $this) {
        return $this.countdownGeneration;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$loadOfflineEpisode(PlayerViewModel $this, int animeId, int episodeNumber, String languageCode, String localPath, Long resumePositionMs) {
        void var3_3;
        void var2_2;
        void var1_1;
        $this.loadOfflineEpisode((int)var1_1, (int)var2_2, (String)var3_3, localPath, resumePositionMs);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$validateOnlineAdNetwork(PlayerViewModel $this, int animeId, int episodeNumber, String languageCode, long generation, Long resumePositionMs, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.validateOnlineAdNetwork((int)var1_1, (int)var2_2, (String)var3_3, generation, resumePositionMs, (Continuation<? super Boolean>)$completion);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$loadEpisodeMetadata(PlayerViewModel $this, int animeId, int episodeNumber, long generation, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.loadEpisodeMetadata((int)var1_1, (int)var2_2, (long)var3_3, (Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ PlayerRepository access$getPlayerRepository$p(PlayerViewModel $this) {
        return $this.playerRepository;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$observeDownloadedLanguages(PlayerViewModel $this, int animeId, int episodeNumber, long generation) {
        void var2_2;
        void var1_1;
        void var3_3;
        void var8_4 = var3_3;
        PlayerViewModel playerViewModel = $this;
        $this.downloadedLanguagesJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)playerViewModel), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    public static final /* synthetic */ AppSettings access$getCachedSettings$p(PlayerViewModel $this) {
        return $this.cachedSettings;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ List access$allowedPlayerServers(PlayerViewModel $this, List servers) {
        void var1_1;
        return $this.allowedPlayerServers((List<ServerPlayer>)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setRawServers$p(PlayerViewModel $this, List list) {
        void var1_1;
        $this.rawServers = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$launchBackgroundExtractionForLanguages(PlayerViewModel $this, int animeId, int episodeNumber, List languages) {
        void var2_2;
        void var1_1;
        void var3_3;
        PlayerViewModel playerViewModel = $this;
        Job job2 = playerViewModel.backgroundExtractionJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        playerViewModel.backgroundExtractionJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)playerViewModel), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    public static final /* synthetic */ boolean access$isExemptFromEpisodeAds(PlayerViewModel $this) {
        return $this.isExemptFromEpisodeAds();
    }

    public static final /* synthetic */ PlatformPlayer access$getPlatformPlayer$p(PlayerViewModel $this) {
        return $this.platformPlayer;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$loadEpisode(PlayerViewModel $this, int animeId, int episodeNumber, String languageCode, Long resumePositionMs) {
        void var3_3;
        void var2_2;
        void var1_1;
        $this.loadEpisode((int)var1_1, (int)var2_2, (String)var3_3, resumePositionMs);
    }

    public static final /* synthetic */ AdState access$getAdState$p(PlayerViewModel $this) {
        return $this.adState;
    }

    public static final /* synthetic */ void access$stopUnauthorizedDownload(PlayerViewModel $this) {
        PlayerError.OfflineVipRequired offlineVipRequired;
        Set set;
        List list;
        PlayerUiState playerUiState;
        Object object = $this;
        long l = object.countdownGeneration;
        object.countdownGeneration = l + 1L;
        Job job2 = object.countdownJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Job job3 = object.offlineLanguagesJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        object.platformPlayer.stop();
        MutableStateFlow<PlayerUiState> mutableStateFlow = object._uiState;
        do {
            object = mutableStateFlow.getValue();
            playerUiState = (PlayerUiState)object;
        } while (!mutableStateFlow.compareAndSet(object, (Object)(playerUiState = PlayerUiState.copy$default$d738bed(playerUiState, false, null, null, null, null, null, null, list = CollectionsKt.emptyList(), null, set = SetsKt.emptySet(), 0, 0, 0, null, null, null, null, null, false, offlineVipRequired = PlayerError.OfflineVipRequired.INSTANCE, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -2622102))));
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$restoreProgress(PlayerViewModel $this, Continuation $completion) {
        void var1_1;
        return $this.restoreProgress((Continuation<? super Long>)var1_1);
    }

    public static final /* synthetic */ void access$restoreSessionPlaybackSpeed(PlayerViewModel $this) {
        PlayerViewModel playerViewModel = $this;
        playerViewModel.setPlaybackSpeed(PlayerSessionPreferences.INSTANCE.getPlaybackSpeed());
    }

    public static final /* synthetic */ void access$markAsViewed(PlayerViewModel $this) {
        PlayerViewModel playerViewModel = $this;
        if (!playerViewModel.hasMarkedViewed) {
            playerViewModel.hasMarkedViewed = true;
            PlayerUiState playerUiState = (PlayerUiState)playerViewModel._uiState.getValue();
            if (playerUiState.getEpisodeId() <= 0 || playerUiState.getAnimeId() <= 0) {
                return;
            }
            BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)playerViewModel), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$observeLanguagesFromDownload(PlayerViewModel $this, int animeId, int episodeNumber, long generation, Set downloadedLanguages) {
        void var2_2;
        void var1_1;
        void var3_3;
        Set set = downloadedLanguages;
        void var9_6 = var3_3;
        PlayerViewModel playerViewModel = $this;
        $this.offlineLanguagesJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)playerViewModel), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$canStreamFromDownload(PlayerViewModel $this, PlayerUiState state2) {
        void var1_1;
        PlayerViewModel playerViewModel = $this;
        return playerViewModel.premiumEntitlement.hasValidEntitlement() || var1_1.getPointUnlocked() || !PlayerViewModel.getRequiresDesktopUnlock() && var1_1.getAdRewarded();
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$extractAndPlay(PlayerViewModel $this, List servers, String language, boolean showLoading, boolean bypassPlaybackCache, Long resumePositionMs, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.extractAndPlay$63639e91$49b598c0((List)var1_1, (String)var2_2, (boolean)var3_3, bypassPlaybackCache, resumePositionMs);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$isServerAllowed(PlayerViewModel $this, String serverName) {
        void var1_1;
        return $this.isServerAllowed((String)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$updateCachedState(PlayerViewModel $this, Continuation $completion) {
        void var1_1;
        return $this.updateCachedState((Continuation<? super Unit>)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setActiveSourceServer$p(PlayerViewModel $this, ServerPlayer serverPlayer) {
        void var1_1;
        $this.activeSourceServer = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$loadAdIfNeeded(PlayerViewModel $this, AppSettings settings) {
        void var1_1;
        $this.loadAdIfNeeded((AppSettings)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$launchBackgroundExtractionForServers(PlayerViewModel $this, List servers, String language) {
        void var2_2;
        void var1_1;
        PlayerViewModel playerViewModel = $this;
        int n = ((PlayerUiState)playerViewModel._uiState.getValue()).getAnimeId();
        int n2 = ((PlayerUiState)playerViewModel._uiState.getValue()).getEpisodeNumber();
        Job job2 = playerViewModel.sameLanguageBackgroundExtractionJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Job job3 = playerViewModel.fallbackExtractionJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        playerViewModel.sameLanguageBackgroundExtractionJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)playerViewModel), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    public static final /* synthetic */ StreamExtractor access$getExtractorService$p(PlayerViewModel $this) {
        return $this.extractorService;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$completePendingServerFallback(PlayerViewModel $this, ResolvedServer server) {
        void var1_1;
        return $this.completePendingServerFallback((ResolvedServer)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$finishPendingServerFallbackIfExhausted(PlayerViewModel $this, int expectedAnimeId, int expectedEpisodeNumber, String language, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.finishPendingServerFallbackIfExhausted((int)var1_1, (int)var2_2, (String)var3_3, (Continuation<? super Unit>)$completion);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ List access$allowedResolvedServers(PlayerViewModel $this, List servers) {
        void var1_1;
        return $this.allowedResolvedServers((List<ResolvedServer>)var1_1);
    }

    public static final /* synthetic */ Job access$getSameLanguageBackgroundExtractionJob$p(PlayerViewModel $this) {
        return $this.sameLanguageBackgroundExtractionJob;
    }

    public static final /* synthetic */ PendingServerFallback access$getPendingServerFallback$p(PlayerViewModel $this) {
        return $this.pendingServerFallback;
    }

    public static final /* synthetic */ Set access$getFailedPlaybackSources$p(PlayerViewModel $this) {
        return $this.failedPlaybackSources;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$showExhaustedServerError(PlayerViewModel $this, PendingServerFallback pending) {
        void var1_1;
        $this.showExhaustedServerError((PendingServerFallback)var1_1);
    }

    public static final /* synthetic */ Job access$getExtractionJob$p(PlayerViewModel $this) {
        return $this.extractionJob;
    }

    public static final /* synthetic */ Object access$refreshCacheSilently(PlayerViewModel $this, Continuation $completion) {
        PlayerViewModel playerViewModel = $this;
        List<ServerPlayer> list = playerViewModel.allowedPlayerServers(playerViewModel.rawServers);
        PlayerUiState playerUiState = (PlayerUiState)playerViewModel._uiState.getValue();
        long l = playerViewModel.countdownGeneration;
        if (list.isEmpty()) {
            return Unit.INSTANCE;
        }
        Job job2 = playerViewModel.backgroundExtractionJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        playerViewModel.backgroundExtractionJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)playerViewModel), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$switchToPlaybackServer(PlayerViewModel $this, ResolvedServer server) {
        void var1_1;
        $this.switchToPlaybackServer((ResolvedServer)var1_1);
    }

    public static final /* synthetic */ ApplicationScope access$getApplicationScope$p(PlayerViewModel $this) {
        return $this.applicationScope;
    }

    public static final /* synthetic */ void access$setPendingServerFallback$p(PlayerViewModel $this, PendingServerFallback pendingServerFallback) {
        $this.pendingServerFallback = null;
    }

    public static final /* synthetic */ Job access$getFallbackExtractionJob$p(PlayerViewModel $this) {
        return $this.fallbackExtractionJob;
    }

    public static final /* synthetic */ boolean access$getLocalSeekWasRequested$p(PlayerViewModel $this) {
        return $this.localSeekWasRequested;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$recoverFromServerPlaybackFailure(PlayerViewModel $this, int code, String message) {
        void var2_2;
        void var1_1;
        $this.recoverFromServerPlaybackFailure((int)var1_1, (String)var2_2);
    }

    public static final /* synthetic */ UserListsRepository access$getUserListsRepository$p(PlayerViewModel $this) {
        return $this.userListsRepository;
    }

    public static final /* synthetic */ AnimeRepository access$getAnimeRepository$p(PlayerViewModel $this) {
        return $this.animeRepository;
    }

    public static final /* synthetic */ AdManager access$getAdManager$p(PlayerViewModel $this) {
        return $this.adManager;
    }

    public static final /* synthetic */ void access$setPendingAdStart$p(PlayerViewModel $this, Job job2) {
        $this.pendingAdStart = null;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$startAdIfRequired(PlayerViewModel $this, AppSettings settings) {
        void var1_1;
        $this.startAdIfRequired((AppSettings)var1_1);
    }

    public static final /* synthetic */ boolean access$isCastingActive(PlayerViewModel $this) {
        return $this.isCastingActive();
    }

    public static final /* synthetic */ long access$getCastDurationMs(PlayerViewModel $this) {
        PlayerViewModel playerViewModel = $this;
        return playerViewModel.castPlayback.getDurationMs();
    }

    public static final /* synthetic */ long access$getCastPositionMs(PlayerViewModel $this) {
        PlayerViewModel playerViewModel = $this;
        return playerViewModel.castPlayback.getPositionMs();
    }

    public static final /* synthetic */ CastPlaybackState access$getCastPlayback$p(PlayerViewModel $this) {
        return $this.castPlayback;
    }

    public static final /* synthetic */ boolean access$getCountdownCancelled$p(PlayerViewModel $this) {
        return $this.countdownCancelled;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$saveProgressAtPosition(PlayerViewModel $this, long positionMs, long fallbackDurationMs, boolean completed) {
        void var3_2;
        $this.saveProgressAtPosition(0L, (long)var3_2, true);
    }

    public static final /* synthetic */ boolean access$getAutomaticAdvanceRequested$p(PlayerViewModel $this) {
        return $this.automaticAdvanceRequested;
    }

    public static final /* synthetic */ void access$setAutomaticAdvanceRequested$p(PlayerViewModel $this, boolean bl) {
        $this.automaticAdvanceRequested = true;
    }

    public static final /* synthetic */ Job access$getCountdownJob$p(PlayerViewModel $this) {
        return $this.countdownJob;
    }

    public static final /* synthetic */ void access$setCountdownCancelled$p(PlayerViewModel $this, boolean bl) {
        $this.countdownCancelled = false;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$startCountdown(PlayerViewModel $this, int durationSeconds, int nextEpisode) {
        void var2_2;
        void var1_1;
        PlayerViewModel playerViewModel = $this;
        long l = playerViewModel.countdownGeneration;
        playerViewModel.countdownCancelled = false;
        Job job2 = playerViewModel.countdownJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        playerViewModel.countdownJob = BuildersKt.launch$default((CoroutineScope)ViewModelKt.getViewModelScope((ViewModel)playerViewModel), null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    public static final /* synthetic */ void access$setCountdownJob$p(PlayerViewModel $this, Job job2) {
        $this.countdownJob = null;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ String access$stalledEpsilonUrl(PlayerViewModel $this, PlaybackState playback, PlayerUiState ui, NetworkState network) {
        void var3_3;
        void var2_2;
        void v0 = var2_2;
        var2_2 = var3_3;
        void var1_1 = v0;
        Object object = playback;
        if (!((PlaybackState)object).isWaitingForMedia() || !((PlaybackState)object).isBuffering() || ((PlaybackState)object).isPlaying() || ((PlaybackState)object).getError() != null || ((PlaybackState)object).isEnded() || var1_1.isOfflineMode() || var1_1.getError() != null || var1_1.isLoading() || var1_1.isAdPending() || var1_1.getAdInProgress() || var1_1.isAdBlockerDetected() || var2_2.isDetermined() && !var2_2.isAvailable() && var2_2.getTransport() == NetworkTransport.NONE) {
            return null;
        }
        String string2 = var1_1.getStreamUrl();
        if (string2 != null) {
            object = string2;
            ResolvedServer resolvedServer = var1_1.getCurrentServer();
            if (StringsKt.equals((String)(resolvedServer != null ? resolvedServer.getServerName() : null), (String)"Epsilon", (boolean)true)) {
                return object;
            }
            return null;
        }
        return null;
    }

    public static final /* synthetic */ void access$setLinkExpirationRetryCount$p(PlayerViewModel $this, int n) {
        $this.linkExpirationRetryCount = 0;
    }

    public static final /* synthetic */ void access$setManifestRecoveryRetryCount$p(PlayerViewModel $this, int n) {
        $this.manifestRecoveryRetryCount = 0;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setCachedSettings$p(PlayerViewModel $this, AppSettings appSettings) {
        void var1_1;
        $this.cachedSettings = var1_1;
    }

    public static final /* synthetic */ void access$discardPendingAdIfExempt(PlayerViewModel $this) {
        PlayerViewModel playerViewModel = $this;
        if (playerViewModel.adState == AdState.LOADING && !((PlayerUiState)playerViewModel._uiState.getValue()).getAdInProgress() && playerViewModel.isExemptFromEpisodeAds()) {
            playerViewModel.cancelPendingAdOnExit();
            playerViewModel.resumeAfterAd$KawaiiAnimesKMP_composeApp();
        }
    }

    public static final /* synthetic */ List access$getRawServers$p(PlayerViewModel $this) {
        return $this.rawServers;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$isPlaybackServerAllowed(PlayerViewModel $this, String serverName) {
        void var1_1;
        return $this.isPlaybackServerAllowed((String)var1_1);
    }

    static {
        new Companion(0);
        $stable = 8;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$AdState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "LOADING", "SHOWING", "DONE", "KawaiiAnimesKMP:composeApp"})
    private static final class AdState
    extends Enum<AdState> {
        public static final /* enum */ AdState IDLE = new AdState();
        public static final /* enum */ AdState LOADING = new AdState();
        public static final /* enum */ AdState SHOWING = new AdState();
        public static final /* enum */ AdState DONE = new AdState();
        private static final /* synthetic */ AdState[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        /*
         * WARNING - void declaration
         */
        private AdState() {
            void var2_2;
            void var1_1;
        }

        public static AdState[] values() {
            return (AdState[])$VALUES.clone();
        }

        public static AdState valueOf(String value) {
            String string2;
            return Enum.valueOf(AdState.class, string2);
        }

        private static EnumEntries<AdState> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ AdState[] $values() {
            AdState[] adStateArray = new AdState[4];
            AdState[] adStateArray2 = adStateArray;
            adStateArray[0] = IDLE;
            adStateArray2[1] = LOADING;
            adStateArray2[2] = SHOWING;
            adStateArray2[3] = DONE;
            return adStateArray2;
        }

        static {
            AdState[] adStateArray = new AdState[4];
            AdState[] adStateArray2 = adStateArray;
            adStateArray[0] = IDLE;
            adStateArray2[1] = LOADING;
            adStateArray2[2] = SHOWING;
            adStateArray2[3] = DONE;
            $VALUES = adStateArray2;
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])adStateArray2);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$Companion;", "", "<init>", "()V", "temporarySpeedOwner", "BACKGROUND_EXTRACTION_DELAY_MS", "", "PER_SERVER_TIMEOUT_MS", "PROGRESS_THRESHOLD", "", "MAX_LINK_EXPIRATION_RECOVERY_ATTEMPTS", "", "MAX_MANIFEST_RECOVERY_ATTEMPTS", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$DeferredPlaybackError;", "", "streamUrl", "", "error", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackError;", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackError;)V", "getStreamUrl", "()Ljava/lang/String;", "getError", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackError;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class DeferredPlaybackError {
        private final String streamUrl;
        private final PlaybackError error;

        /*
         * WARNING - void declaration
         */
        public DeferredPlaybackError(String streamUrl, PlaybackError error) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
            Intrinsics.checkNotNullParameter((Object)error, (String)"error");
            this.streamUrl = var1_1;
            this.error = var2_2;
        }

        public final String getStreamUrl() {
            return this.streamUrl;
        }

        public final PlaybackError getError() {
            return this.error;
        }

        private String component1() {
            return this.streamUrl;
        }

        private PlaybackError component2() {
            return this.error;
        }

        /*
         * WARNING - void declaration
         */
        private static DeferredPlaybackError copy(String streamUrl, PlaybackError error) {
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
            Intrinsics.checkNotNullParameter((Object)error, (String)"error");
            return new DeferredPlaybackError(string2, (PlaybackError)var1_1);
        }

        private static /* synthetic */ DeferredPlaybackError copy$default$1ecf114e(DeferredPlaybackError object, String object2, PlaybackError playbackError, int n) {
            if ((n & 1) != 0) {
                object2 = ((DeferredPlaybackError)object).streamUrl;
            }
            if ((n & 2) != 0) {
                playbackError = ((DeferredPlaybackError)object).error;
            }
            String string2 = object2;
            object2 = playbackError;
            object = string2;
            Intrinsics.checkNotNullParameter((Object)string2, (String)"streamUrl");
            Intrinsics.checkNotNullParameter((Object)object2, (String)"error");
            return new DeferredPlaybackError((String)object, (PlaybackError)object2);
        }

        public final String toString() {
            return "DeferredPlaybackError(streamUrl=" + this.streamUrl + ", error=" + this.error + ")";
        }

        public final int hashCode() {
            int n = this.streamUrl.hashCode();
            n = n * 31 + this.error.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            DeferredPlaybackError deferredPlaybackError;
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeferredPlaybackError)) {
                return false;
            }
            deferredPlaybackError = deferredPlaybackError;
            if (!Intrinsics.areEqual((Object)this.streamUrl, (Object)deferredPlaybackError.streamUrl)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.error, (Object)deferredPlaybackError.error);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0006H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$PendingServerFallback;", "", "animeId", "", "episodeNumber", "language", "", "failedServerName", "errorCode", "<init>", "(IILjava/lang/String;Ljava/lang/String;I)V", "getAnimeId", "()I", "getEpisodeNumber", "getLanguage", "()Ljava/lang/String;", "getFailedServerName", "getErrorCode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class PendingServerFallback {
        private final int animeId;
        private final int episodeNumber;
        private final String language;
        private final String failedServerName;
        private final int errorCode;

        /*
         * WARNING - void declaration
         */
        public PendingServerFallback(int animeId, int episodeNumber, String language, String failedServerName, int errorCode) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)language, (String)"language");
            Intrinsics.checkNotNullParameter((Object)failedServerName, (String)"failedServerName");
            this.animeId = var1_1;
            this.episodeNumber = var2_2;
            this.language = var3_3;
            this.failedServerName = failedServerName;
            this.errorCode = errorCode;
        }

        public final int getAnimeId() {
            return this.animeId;
        }

        public final int getEpisodeNumber() {
            return this.episodeNumber;
        }

        public final String getLanguage() {
            return this.language;
        }

        public final String getFailedServerName() {
            return this.failedServerName;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        private int component1() {
            return this.animeId;
        }

        private int component2() {
            return this.episodeNumber;
        }

        private String component3() {
            return this.language;
        }

        private String component4() {
            return this.failedServerName;
        }

        private int component5() {
            return this.errorCode;
        }

        /*
         * WARNING - void declaration
         */
        private static PendingServerFallback copy(int animeId, int episodeNumber, String language, String failedServerName, int errorCode) {
            void var3_3;
            void var2_2;
            void var1_1;
            int n;
            Intrinsics.checkNotNullParameter((Object)language, (String)"language");
            Intrinsics.checkNotNullParameter((Object)failedServerName, (String)"failedServerName");
            return new PendingServerFallback(n, (int)var1_1, (String)var2_2, (String)var3_3, errorCode);
        }

        private static /* synthetic */ PendingServerFallback copy$default$59adf80f(PendingServerFallback pendingServerFallback, int n, int n2, String string2, String string3, int n3, int n4) {
            if ((n4 & 1) != 0) {
                n = pendingServerFallback.animeId;
            }
            if ((n4 & 2) != 0) {
                n2 = pendingServerFallback.episodeNumber;
            }
            if ((n4 & 4) != 0) {
                string2 = pendingServerFallback.language;
            }
            if ((n4 & 8) != 0) {
                string3 = pendingServerFallback.failedServerName;
            }
            if ((n4 & 0x10) != 0) {
                n3 = pendingServerFallback.errorCode;
            }
            int n5 = n;
            String string4 = string2;
            int n6 = n3;
            string2 = string3;
            String string5 = string4;
            n = n2;
            int n7 = n5;
            Intrinsics.checkNotNullParameter((Object)string5, (String)"language");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"failedServerName");
            return new PendingServerFallback(n7, n, string5, string2, n6);
        }

        public final String toString() {
            return "PendingServerFallback(animeId=" + this.animeId + ", episodeNumber=" + this.episodeNumber + ", language=" + this.language + ", failedServerName=" + this.failedServerName + ", errorCode=" + this.errorCode + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.animeId);
            n = n * 31 + Integer.hashCode(this.episodeNumber);
            n = n * 31 + this.language.hashCode();
            n = n * 31 + this.failedServerName.hashCode();
            n = n * 31 + Integer.hashCode(this.errorCode);
            return n;
        }

        public final boolean equals(Object other) {
            PendingServerFallback pendingServerFallback;
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingServerFallback)) {
                return false;
            }
            pendingServerFallback = pendingServerFallback;
            if (this.animeId != pendingServerFallback.animeId) {
                return false;
            }
            if (this.episodeNumber != pendingServerFallback.episodeNumber) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.language, (Object)pendingServerFallback.language)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.failedServerName, (Object)pendingServerFallback.failedServerName)) {
                return false;
            }
            return this.errorCode == pendingServerFallback.errorCode;
        }
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[UpdatePlatform.values().length];
            try {
                nArray[UpdatePlatform.WINDOWS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[UpdatePlatform.MACOS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[UpdatePlatform.LINUX.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[UpdatePlatform.ANDROID.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[UpdatePlatform.IOS.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

