package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.ads.AdFailure;
import com.darkdeveloper.kawaiianimes.data.ads.AdManager;
import com.darkdeveloper.kawaiianimes.data.ads.AdPlacement;
import com.darkdeveloper.kawaiianimes.data.ads.AdRetryPolicy;
import com.darkdeveloper.kawaiianimes.data.ads.ChristmasGiftGate;
import com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdDecision;
import com.darkdeveloper.kawaiianimes.data.ads.EpisodeAdGateManager;
import com.darkdeveloper.kawaiianimes.data.remote.api.ApiErrorPolicyKt;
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
import com.darkdeveloper.kawaiianimes.utils.LanguageMapper;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.SwitchBootstraps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.BufferOverflow;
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

/* JADX INFO: compiled from: PlayerViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000Ü\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\"\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u0087\u00022\u00020\u0001:\b\u0084\u0002\u0085\u0002\u0086\u0002\u0087\u0002B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\b\b\u0002\u0010\"\u001a\u00020#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%¢\u0006\u0004\b&\u0010'J\b\u0010y\u001a\u00020AH\u0002J\b\u0010z\u001a\u00020{H\u0002J\u0010\u0010|\u001a\u00020A2\u0006\u0010}\u001a\u00020.H\u0002J\u0010\u0010~\u001a\u00020A2\u0006\u0010}\u001a\u00020.H\u0002J\u001d\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020V0`2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020V0`H\u0002J\u001c\u0010\u0081\u0001\u001a\u00020A2\u0006\u0010}\u001a\u00020.2\t\b\u0002\u0010\u0082\u0001\u001a\u00020.H\u0002J \u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010`2\u000e\u0010\u0080\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010`H\u0002J\u001a\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020VH\u0082@¢\u0006\u0003\u0010\u0088\u0001J\u0010\u0010\u0089\u0001\u001a\u00020{2\u0007\u0010\u008a\u0001\u001a\u00020+J$\u0010\u008b\u0001\u001a\u00020{2\u0007\u0010\u008a\u0001\u001a\u00020+2\t\b\u0002\u0010\u008c\u0001\u001a\u00020ZH\u0082@¢\u0006\u0003\u0010\u008d\u0001J\u0010\u0010\u008e\u0001\u001a\u00020{2\u0007\u0010\u008a\u0001\u001a\u00020+J\"\u0010\u0091\u0001\u001a\u00020{2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0094\u0001\u001a\u00020.J5\u0010\u0091\u0001\u001a\u00020{2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0094\u0001\u001a\u00020.2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010ZH\u0002¢\u0006\u0003\u0010\u0096\u0001J?\u0010\u0097\u0001\u001a\u00020A2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0094\u0001\u001a\u00020.2\u0007\u0010\u0098\u0001\u001a\u00020Z2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010ZH\u0082@¢\u0006\u0003\u0010\u0099\u0001J$\u0010\u009a\u0001\u001a\u00020{2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0098\u0001\u001a\u00020ZH\u0002J+\u0010\u009b\u0001\u001a\u00020A2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0098\u0001\u001a\u00020ZH\u0082@¢\u0006\u0003\u0010\u009c\u0001JB\u0010\u009d\u0001\u001a\u00020{2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0094\u0001\u001a\u00020.2\t\b\u0002\u0010\u009e\u0001\u001a\u00020.2\u000b\b\u0002\u0010\u0095\u0001\u001a\u0004\u0018\u00010ZH\u0002¢\u0006\u0003\u0010\u009f\u0001J\t\u0010 \u0001\u001a\u00020{H\u0002J4\u0010¡\u0001\u001a\u00020{2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0098\u0001\u001a\u00020Z2\u000e\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020.0£\u0001H\u0002J\u0012\u0010¤\u0001\u001a\u00020A2\u0007\u0010¥\u0001\u001a\u000204H\u0002JK\u0010¦\u0001\u001a\u00020{2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020V0`2\u0007\u0010\u0082\u0001\u001a\u00020.2\t\b\u0002\u0010§\u0001\u001a\u00020A2\t\b\u0002\u0010¨\u0001\u001a\u00020A2\u000b\b\u0002\u0010\u0095\u0001\u001a\u0004\u0018\u00010ZH\u0082@¢\u0006\u0003\u0010©\u0001J!\u0010ª\u0001\u001a\u00020{2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020V0`2\u0007\u0010\u0082\u0001\u001a\u00020.H\u0002J\u001b\u0010«\u0001\u001a\u00020{2\u0007\u0010¬\u0001\u001a\u00020+2\u0007\u0010\u00ad\u0001\u001a\u00020.H\u0002J\u0013\u0010®\u0001\u001a\u00020A2\b\u0010\u0087\u0001\u001a\u00030\u0084\u0001H\u0002J+\u0010¯\u0001\u001a\u00020{2\u0007\u0010°\u0001\u001a\u00020+2\u0007\u0010±\u0001\u001a\u00020+2\u0007\u0010\u0082\u0001\u001a\u00020.H\u0082@¢\u0006\u0003\u0010²\u0001J!\u0010³\u0001\u001a\u00020{2\u0007\u0010´\u0001\u001a\u00020P2\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020V0`H\u0002J\u0012\u0010µ\u0001\u001a\u00020{2\u0007\u0010´\u0001\u001a\u00020PH\u0002J*\u0010¶\u0001\u001a\u00020{2\u0007\u0010\u0092\u0001\u001a\u00020+2\u0007\u0010\u0093\u0001\u001a\u00020+2\r\u0010·\u0001\u001a\b\u0012\u0004\u0012\u00020.0`H\u0002J\u0011\u0010¸\u0001\u001a\u00020{2\b\u0010\u0087\u0001\u001a\u00030\u0084\u0001J\u0013\u0010¹\u0001\u001a\u00020{2\b\u0010\u0087\u0001\u001a\u00030\u0084\u0001H\u0002J\u0007\u0010º\u0001\u001a\u00020{J\u0015\u0010º\u0001\u001a\u00020{2\n\u0010»\u0001\u001a\u0005\u0018\u00010¼\u0001H\u0002J\u0010\u0010½\u0001\u001a\u00020{H\u0082@¢\u0006\u0003\u0010¾\u0001J\u0010\u0010¿\u0001\u001a\u00020{2\u0007\u0010À\u0001\u001a\u00020.J\u0019\u0010Á\u0001\u001a\u00020{2\u0007\u0010Â\u0001\u001a\u00020.2\u0007\u0010Ã\u0001\u001a\u00020.J\u0007\u0010Ä\u0001\u001a\u00020{J\u0019\u0010Å\u0001\u001a\u00020{2\u0007\u0010¬\u0001\u001a\u00020+2\u0007\u0010\u00ad\u0001\u001a\u00020.J\u0007\u0010Æ\u0001\u001a\u00020{J\u0007\u0010Ç\u0001\u001a\u00020{J\u0007\u0010È\u0001\u001a\u00020{J\u000f\u0010É\u0001\u001a\u00020{H\u0000¢\u0006\u0003\bÊ\u0001J(\u0010Ë\u0001\u001a\u00020{2\u0007\u0010Ì\u0001\u001a\u00020Z2\t\b\u0002\u0010Í\u0001\u001a\u00020Z2\t\b\u0002\u0010Î\u0001\u001a\u00020AH\u0002J(\u0010Ï\u0001\u001a\u00020{2\u0007\u0010Ì\u0001\u001a\u00020Z2\t\b\u0002\u0010Í\u0001\u001a\u00020Z2\t\b\u0002\u0010Î\u0001\u001a\u00020AH\u0002J\u0007\u0010Ð\u0001\u001a\u00020{J\u0010\u0010Ñ\u0001\u001a\u00020ZH\u0082@¢\u0006\u0003\u0010¾\u0001J\t\u0010Ò\u0001\u001a\u00020{H\u0002J\u0007\u0010Ó\u0001\u001a\u00020{J\u0007\u0010Ô\u0001\u001a\u00020{J\u0007\u0010Õ\u0001\u001a\u00020{J\u0016\u0010Ö\u0001\u001a\u00020{2\r\u0010×\u0001\u001a\b\u0012\u0004\u0012\u00020s06J\u0010\u0010Þ\u0001\u001a\u00020{2\u0007\u0010×\u0001\u001a\u00020sJ\u0007\u0010ß\u0001\u001a\u00020{J\u0007\u0010à\u0001\u001a\u00020{J\u0007\u0010á\u0001\u001a\u00020{J\u0011\u0010â\u0001\u001a\u00020{2\b\u0010ã\u0001\u001a\u00030ä\u0001J\u0007\u0010ç\u0001\u001a\u00020{J\u0007\u0010è\u0001\u001a\u00020{J\t\u0010é\u0001\u001a\u00020{H\u0002J\u0010\u0010ê\u0001\u001a\u00020{2\u0007\u0010ë\u0001\u001a\u00020.J\u0010\u0010ì\u0001\u001a\u00020{2\u0007\u0010Ì\u0001\u001a\u00020ZJ\u0012\u0010í\u0001\u001a\u0004\u0018\u00010ZH\u0086@¢\u0006\u0003\u0010¾\u0001J\t\u0010î\u0001\u001a\u00020{H\u0014J\u0012\u0010ï\u0001\u001a\u00020A2\u0007\u0010ð\u0001\u001a\u00020eH\u0002J\u0012\u0010ñ\u0001\u001a\u00020{2\u0007\u0010ð\u0001\u001a\u00020eH\u0002J\u0012\u0010ò\u0001\u001a\u00020{2\u0007\u0010ð\u0001\u001a\u00020eH\u0002J\u000f\u0010ó\u0001\u001a\u00020{H\u0000¢\u0006\u0003\bô\u0001J\u0012\u0010õ\u0001\u001a\u00020{2\u0007\u0010ö\u0001\u001a\u00020+H\u0002J\u0010\u0010÷\u0001\u001a\u00020{H\u0082@¢\u0006\u0003\u0010¾\u0001J\t\u0010ø\u0001\u001a\u00020{H\u0002J\u001b\u0010ù\u0001\u001a\u00020{2\u0007\u0010ú\u0001\u001a\u00020+2\u0007\u0010û\u0001\u001a\u00020+H\u0002J\u0007\u0010ü\u0001\u001a\u00020{J\t\u0010ý\u0001\u001a\u00020{H\u0002J'\u0010þ\u0001\u001a\u0004\u0018\u00010.2\u0007\u0010ÿ\u0001\u001a\u00020D2\u0007\u0010\u0080\u0002\u001a\u0002042\b\u0010\u0081\u0002\u001a\u00030\u0082\u0002H\u0002J\t\u0010\u0083\u0002\u001a\u00020{H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020403X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020406¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020;0:X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020;0=¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020A06¢\u0006\b\n\u0000\u001a\u0004\bB\u00108R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020D06¢\u0006\b\n\u0000\u001a\u0004\bE\u00108R\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0S0RX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010T\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0S0RX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010U\u001a\u0004\u0018\u00010VX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010W\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020ZX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010_\u001a\b\u0012\u0004\u0012\u00020V0`X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010f\u001a\b\u0012\u0004\u0012\u00020e03X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020e06¢\u0006\b\n\u0000\u001a\u0004\bh\u00108R\u000e\u0010i\u001a\u00020jX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010k\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010l\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010n\u001a\u0004\u0018\u00010oX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020sX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020uX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010v\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010w\u001a\u00020A8F¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0016\u0010\u008f\u0001\u001a\u00020A8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010xR\u0016\u0010Ø\u0001\u001a\u00020A8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bØ\u0001\u0010xR\u0017\u0010Ù\u0001\u001a\u00020Z8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÚ\u0001\u0010Û\u0001R\u0017\u0010Ü\u0001\u001a\u00020Z8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÝ\u0001\u0010Û\u0001R\u0010\u0010å\u0001\u001a\u00030æ\u0001X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\u000e\b\u0089\u0002\u0012\t\b\u008a\u0002\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0088\u0002"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel;", "Landroidx/lifecycle/ViewModel;", "route", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;", "playerRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;", "animeRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;", "episodeRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;", "userListsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;", "appSettingsRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;", "downloadRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;", "extractorService", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor;", "platformPlayer", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;", "adManager", "Lcom/darkdeveloper/kawaiianimes/data/ads/AdManager;", "sessionManager", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;", "premiumEntitlement", "Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;", "authRepository", "Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;", "episodeAdGateManager", "Lcom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager;", "applicationScope", "Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;", "networkMonitor", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;", "streamCache", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache;", "christmasGift", "Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate;", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/navigation/PlayerKey;Lcom/darkdeveloper/kawaiianimes/domain/repository/PlayerRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/AnimeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/EpisodeRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/UserListsRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/AppSettingsRepository;Lcom/darkdeveloper/kawaiianimes/domain/repository/DownloadRepository;Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamExtractor;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;Lcom/darkdeveloper/kawaiianimes/data/ads/AdManager;Lcom/darkdeveloper/kawaiianimes/data/session/SessionManager;Lcom/darkdeveloper/kawaiianimes/data/security/PremiumEntitlementAuthorizer;Lcom/darkdeveloper/kawaiianimes/domain/repository/AuthRepository;Lcom/darkdeveloper/kawaiianimes/data/ads/EpisodeAdGateManager;Lcom/darkdeveloper/kawaiianimes/di/ApplicationScope;Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkMonitor;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache;Lcom/darkdeveloper/kawaiianimes/data/ads/ChristmasGiftGate;)V", "getStreamCache", "()Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/StreamCache;", "initialAnimeId", "", "initialEpisodeNumber", "initialLanguageCode", "", "offlineLocalPath", "log", "Lco/touchlab/kermit/Logger;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "_events", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerEvent;", "events", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "canSpendPoints", "", "getCanSpendPoints", "playbackState", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;", "getPlaybackState", "extractionJob", "Lkotlinx/coroutines/Job;", "backgroundExtractionJob", "offlineLanguagesJob", "downloadedLanguagesJob", "adBlockMonitorJob", "languageChangeJob", "sameLanguageBackgroundExtractionJob", "fallbackExtractionJob", "pendingServerFallback", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$PendingServerFallback;", "failedPlaybackSources", "", "Lkotlin/Pair;", "prematureEofRetriedSources", "activeSourceServer", "Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;", "linkRecoveryJob", "countdownJob", "countdownGeneration", "", "automaticAdvanceRequested", "countdownCancelled", "isCleared", "savedProgressBeforeDesktopStop", "rawServers", "", "hasMarkedViewed", "linkExpirationRetryCount", "manifestRecoveryRetryCount", "cachedSettings", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "_appSettings", "appSettings", "getAppSettings", "adState", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$AdState;", "pendingAdStart", "adSessionToken", "adRetryCount", "playbackErrorDuringAd", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$DeferredPlaybackError;", "maxAdLoadAttempts", "localSeekWasRequested", "castPlayback", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "castCheckpoint", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastProgressCheckpoint;", "castObservation", "isPremium", "()Z", "isExemptFromEpisodeAds", "discardPendingAdIfExempt", "", "isServerAllowed", "serverName", "isPlaybackServerAllowed", "allowedPlayerServers", "servers", "hasPlaybackFailed", "language", "allowedResolvedServers", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "extractForPlayback", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "server", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestEpisodeChangeTarget", "targetEpisode", "requestEpisodeChangeTargetInternal", "expectedGeneration", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spendPointForTargetEpisode", "requiresDesktopUnlock", "getRequiresDesktopUnlock", "loadEpisode", "animeId", "episodeNumber", "languageCode", "resumePositionMs", "(IILjava/lang/String;Ljava/lang/Long;)V", "validateOnlineAdNetwork", "generation", "(IILjava/lang/String;JLjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeDownloadedLanguages", "loadEpisodeMetadata", "(IIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadOfflineEpisode", "localPath", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "stopUnauthorizedDownload", "observeLanguagesFromDownload", "downloadedLanguages", "", "canStreamFromDownload", "state", "extractAndPlay", "showLoading", "bypassPlaybackCache", "(Ljava/util/List;Ljava/lang/String;ZZLjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchBackgroundExtractionForServers", "recoverFromServerPlaybackFailure", "code", "message", "completePendingServerFallback", "finishPendingServerFallbackIfExhausted", "expectedAnimeId", "expectedEpisodeNumber", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchLastResortFallback", "pending", "showExhaustedServerError", "launchBackgroundExtractionForLanguages", "languages", "switchToServer", "switchToPlaybackServer", "retryAll", "triggerError", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "refreshCacheSilently", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changeLanguage", "newLanguage", "onNetworkChanged", "fromNetwork", "toNetwork", "onNoInternet", "onPlaybackError", "dismissError", "onNetworkRestored", "saveProgress", "saveProgressBeforeDesktopStop", "saveProgressBeforeDesktopStop$KawaiiAnimesKMP_composeApp", "saveProgressAtPosition", "positionMs", "fallbackDurationMs", "completed", "saveProgressInternal", "saveProgressAndPause", "restoreProgress", "markAsViewed", "toggleVideoScale", "toggleControlsLock", "playOrReplay", "bindCastPlayback", "remote", "isCastingActive", "castPositionMs", "getCastPositionMs", "()J", "castDurationMs", "getCastDurationMs", "updateCastState", "play", "pause", "cancelPendingAdOnExit", "setPlaybackSpeed", "speed", "", "speedBoostToken", "", "beginTemporarySpeedBoost", "endTemporarySpeedBoost", "restoreSessionPlaybackSpeed", "setAnime4KQuality", "qualityKey", "seekTo", "castStartPositionMs", "onCleared", "shouldLoadAd", "settings", "loadAdIfNeeded", "startAdIfRequired", "resumeAfterAd", "resumeAfterAd$KawaiiAnimesKMP_composeApp", "markEpisodeAdRewarded", "episodeId", "updateCachedState", "startProgressTracking", "startCountdown", "durationSeconds", "nextEpisode", "cancelCountdown", "observeEpsilonRebuffering", "stalledEpsilonUrl", "playback", "ui", "network", "Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;", "observePlaybackErrors", "PendingServerFallback", "AdState", "DeferredPlaybackError", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2831:1\n102#2,2:2832\n104#2:2843\n71#2,2:2844\n73#2:2855\n71#2,2:2869\n73#2:2880\n71#2,2:2897\n73#2:2908\n71#2,2:2929\n73#2:2940\n133#2,2:2941\n135#2:2952\n133#2,2:2958\n135#2:2969\n133#2,2:2980\n135#2:2991\n71#2,2:2992\n73#2:3003\n71#2,2:3011\n73#2:3022\n133#2,2:3023\n135#2:3034\n71#2,2:3040\n73#2:3051\n71#2,2:3052\n73#2:3063\n71#2,2:3064\n73#2:3075\n71#2,2:3076\n73#2:3087\n71#2,2:3093\n73#2:3104\n71#2,2:3105\n73#2:3116\n71#2,2:3117\n73#2:3128\n71#2,2:3129\n73#2:3140\n71#2,2:3141\n73#2:3152\n71#2,2:3158\n73#2:3169\n164#2,2:3170\n166#2:3181\n164#2,2:3182\n166#2:3193\n71#2,2:3199\n73#2:3210\n71#2,2:3211\n73#2:3222\n133#2,2:3228\n135#2:3239\n164#2,2:3240\n166#2:3251\n164#2,2:3259\n166#2:3270\n133#2,2:3271\n135#2:3282\n71#2,2:3295\n73#2:3306\n71#2,2:3312\n73#2:3323\n71#2,2:3327\n73#2:3338\n71#2,2:3344\n73#2:3355\n102#2,2:3383\n104#2:3394\n71#2,2:3395\n73#2:3406\n71#2,2:3407\n73#2:3418\n71#2,2:3419\n73#2:3430\n71#2,2:3431\n73#2:3442\n71#2,2:3443\n73#2:3454\n71#2,2:3455\n73#2:3466\n71#2,2:3467\n73#2:3478\n71#2,2:3479\n73#2:3490\n71#2,2:3491\n73#2:3502\n71#2,2:3503\n73#2:3514\n71#2,2:3515\n73#2:3526\n71#2,2:3527\n73#2:3538\n71#2,2:3539\n73#2:3550\n71#2,2:3551\n73#2:3562\n71#2,2:3573\n73#2:3584\n71#2,2:3590\n73#2:3601\n71#2,2:3625\n73#2:3636\n71#2,2:3642\n73#2:3653\n71#2,2:3654\n73#2:3665\n133#2,2:3666\n135#2:3677\n164#2,2:3683\n166#2:3694\n133#2,2:3695\n135#2:3706\n71#2,2:3712\n73#2:3723\n164#2,2:3729\n166#2:3740\n164#2,2:3741\n166#2:3752\n31#3,9:2834\n31#3,9:2846\n31#3,9:2871\n31#3,9:2899\n31#3,9:2931\n31#3,9:2943\n31#3,9:2960\n31#3,9:2982\n31#3,9:2994\n31#3,9:3013\n31#3,9:3025\n31#3,9:3042\n31#3,9:3054\n31#3,9:3066\n31#3,9:3078\n31#3,9:3095\n31#3,9:3107\n31#3,9:3119\n31#3,9:3131\n31#3,9:3143\n31#3,9:3160\n31#3,9:3172\n31#3,9:3184\n31#3,9:3201\n31#3,9:3213\n31#3,9:3230\n31#3,9:3242\n31#3,9:3261\n31#3,9:3273\n31#3,9:3297\n31#3,9:3314\n31#3,9:3329\n31#3,9:3346\n31#3,9:3385\n31#3,9:3397\n31#3,9:3409\n31#3,9:3421\n31#3,9:3433\n31#3,9:3445\n31#3,9:3457\n31#3,9:3469\n31#3,9:3481\n31#3,9:3493\n31#3,9:3505\n31#3,9:3517\n31#3,9:3529\n31#3,9:3541\n31#3,9:3553\n31#3,9:3575\n31#3,9:3592\n31#3,9:3627\n31#3,9:3644\n31#3,9:3656\n31#3,9:3668\n31#3,9:3685\n31#3,9:3697\n31#3,9:3714\n31#3,9:3731\n31#3,9:3743\n777#4:2856\n873#4,2:2857\n1227#4:2859\n777#4:2860\n873#4,2:2861\n1227#4:2863\n296#4,2:2970\n777#4:2972\n873#4,2:2973\n296#4,2:3009\n296#4,2:3252\n296#4,2:3283\n832#4:3615\n862#4,2:3616\n230#5,5:2864\n230#5,5:2881\n230#5,5:2886\n230#5,5:2892\n230#5,5:2909\n230#5,5:2914\n230#5,5:2919\n230#5,5:2924\n230#5,5:2953\n230#5,5:2975\n230#5,5:3004\n230#5,5:3035\n230#5,5:3088\n230#5,5:3153\n230#5,5:3194\n230#5,5:3223\n230#5,5:3254\n230#5,5:3285\n230#5,5:3290\n230#5,5:3307\n230#5,3:3324\n233#5,2:3339\n230#5,3:3341\n233#5,2:3356\n230#5,5:3358\n230#5,5:3363\n230#5,5:3368\n230#5,5:3373\n230#5,5:3378\n230#5,5:3563\n230#5,5:3568\n230#5,5:3585\n230#5,5:3602\n230#5,5:3607\n230#5,3:3612\n233#5,2:3618\n230#5,5:3620\n230#5,5:3637\n230#5,5:3678\n230#5,5:3707\n230#5,5:3724\n230#5,5:3753\n1#6:2891\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel\n*L\n302#1:2832,2\n302#1:2843\n389#1:2844,2\n389#1:2855\n527#1:2869,2\n527#1:2880\n798#1:2897,2\n798#1:2908\n1198#1:2929,2\n1198#1:2940\n1205#1:2941,2\n1205#1:2952\n1275#1:2958,2\n1275#1:2969\n1406#1:2980,2\n1406#1:2991\n1415#1:2992,2\n1415#1:3003\n1442#1:3011,2\n1442#1:3022\n1447#1:3023,2\n1447#1:3034\n1586#1:3040,2\n1586#1:3051\n1670#1:3052,2\n1670#1:3063\n1674#1:3064,2\n1674#1:3075\n1681#1:3076,2\n1681#1:3087\n1708#1:3093,2\n1708#1:3104\n1714#1:3105,2\n1714#1:3116\n1728#1:3117,2\n1728#1:3128\n1734#1:3129,2\n1734#1:3140\n1739#1:3141,2\n1739#1:3152\n1758#1:3158,2\n1758#1:3169\n1772#1:3170,2\n1772#1:3181\n1784#1:3182,2\n1784#1:3193\n1802#1:3199,2\n1802#1:3210\n1811#1:3211,2\n1811#1:3222\n1827#1:3228,2\n1827#1:3239\n1850#1:3240,2\n1850#1:3251\n1900#1:3259,2\n1900#1:3270\n1909#1:3271,2\n1909#1:3282\n1970#1:3295,2\n1970#1:3306\n2109#1:3312,2\n2109#1:3323\n2158#1:3327,2\n2158#1:3338\n2176#1:3344,2\n2176#1:3355\n2317#1:3383,2\n2317#1:3394\n2356#1:3395,2\n2356#1:3406\n2357#1:3407,2\n2357#1:3418\n2358#1:3419,2\n2358#1:3430\n2359#1:3431,2\n2359#1:3442\n2360#1:3443,2\n2360#1:3454\n2361#1:3455,2\n2361#1:3466\n2362#1:3467,2\n2362#1:3478\n2363#1:3479,2\n2363#1:3490\n2364#1:3491,2\n2364#1:3502\n2375#1:3503,2\n2375#1:3514\n2390#1:3515,2\n2390#1:3526\n2394#1:3527,2\n2394#1:3538\n2400#1:3539,2\n2400#1:3550\n2403#1:3551,2\n2403#1:3562\n2422#1:3573,2\n2422#1:3584\n2432#1:3590,2\n2432#1:3601\n2444#1:3625,2\n2444#1:3636\n2450#1:3642,2\n2450#1:3653\n2454#1:3654,2\n2454#1:3665\n2459#1:3666,2\n2459#1:3677\n2481#1:3683,2\n2481#1:3694\n2488#1:3695,2\n2488#1:3706\n2497#1:3712,2\n2497#1:3723\n2505#1:3729,2\n2505#1:3740\n2512#1:3741,2\n2512#1:3752\n302#1:2834,9\n389#1:2846,9\n527#1:2871,9\n798#1:2899,9\n1198#1:2931,9\n1205#1:2943,9\n1275#1:2960,9\n1406#1:2982,9\n1415#1:2994,9\n1442#1:3013,9\n1447#1:3025,9\n1586#1:3042,9\n1670#1:3054,9\n1674#1:3066,9\n1681#1:3078,9\n1708#1:3095,9\n1714#1:3107,9\n1728#1:3119,9\n1734#1:3131,9\n1739#1:3143,9\n1758#1:3160,9\n1772#1:3172,9\n1784#1:3184,9\n1802#1:3201,9\n1811#1:3213,9\n1827#1:3230,9\n1850#1:3242,9\n1900#1:3261,9\n1909#1:3273,9\n1970#1:3297,9\n2109#1:3314,9\n2158#1:3329,9\n2176#1:3346,9\n2317#1:3385,9\n2356#1:3397,9\n2357#1:3409,9\n2358#1:3421,9\n2359#1:3433,9\n2360#1:3445,9\n2361#1:3457,9\n2362#1:3469,9\n2363#1:3481,9\n2364#1:3493,9\n2375#1:3505,9\n2390#1:3517,9\n2394#1:3529,9\n2400#1:3541,9\n2403#1:3553,9\n2422#1:3575,9\n2432#1:3592,9\n2444#1:3627,9\n2450#1:3644,9\n2454#1:3656,9\n2459#1:3668,9\n2481#1:3685,9\n2488#1:3697,9\n2497#1:3714,9\n2505#1:3731,9\n2512#1:3743,9\n285#1:2856\n285#1:2857,2\n286#1:2859\n292#1:2860\n292#1:2861,2\n293#1:2863\n1297#1:2970,2\n1304#1:2972\n1304#1:2973,2\n1432#1:3009,2\n1856#1:3252,2\n1915#1:3283,2\n2573#1:3615\n2573#1:3616,2\n466#1:2864,5\n562#1:2881,5\n699#1:2886,5\n761#1:2892,5\n819#1:2909,5\n894#1:2914,5\n963#1:2919,5\n976#1:2924,5\n1215#1:2953,5\n1347#1:2975,5\n1419#1:3004,5\n1472#1:3035,5\n1686#1:3088,5\n1741#1:3153,5\n1785#1:3194,5\n1813#1:3223,5\n1885#1:3254,5\n1944#1:3285,5\n1954#1:3290,5\n1978#1:3307,5\n2156#1:3324,3\n2156#1:3339,2\n2174#1:3341,3\n2174#1:3356,2\n2254#1:3358,5\n2261#1:3363,5\n2274#1:3368,5\n2280#1:3373,5\n2298#1:3378,5\n2404#1:3563,5\n2421#1:3568,5\n2430#1:3585,5\n2533#1:3602,5\n2551#1:3607,5\n2571#1:3612,3\n2571#1:3618,2\n2727#1:3620,5\n2446#1:3637,5\n2469#1:3678,5\n2491#1:3707,5\n2500#1:3724,5\n2516#1:3753,5\n*E\n"})
public final class PlayerViewModel extends ViewModel {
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
    private static long BACKGROUND_EXTRACTION_DELAY_MS = 300;
    private static long PER_SERVER_TIMEOUT_MS = 15000;
    private static final float PROGRESS_THRESHOLD = 97.0f;
    private static final int MAX_LINK_EXPIRATION_RECOVERY_ATTEMPTS = 2;
    private static final int MAX_MANIFEST_RECOVERY_ATTEMPTS = 1;

    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UpdatePlatform.values().length];
            try {
                iArr[UpdatePlatform.WINDOWS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UpdatePlatform.MACOS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UpdatePlatform.LINUX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UpdatePlatform.ANDROID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UpdatePlatform.IOS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$castStartPositionMs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$castStartPositionMs$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "PlayerViewModel.kt", l = {2309}, nl = {2310}, i = {0, 0}, s = {"L$0", "J$0"}, n = {"identity", "position"}, m = "castStartPositionMs", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel", v = 2)
    static final class C04071 extends ContinuationImpl {
        PlayerUiState L$0$5f790d9c;
        long J$0;
        /* synthetic */ Object result;
        int label;

        C04071(Continuation<? super C04071> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return PlayerViewModel.this.castStartPositionMs((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$finishPendingServerFallbackIfExhausted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$finishPendingServerFallbackIfExhausted$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "PlayerViewModel.kt", l = {1296}, nl = {1297}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "I$0", "I$1"}, n = {"language", "pending", "expectedAnimeId", "expectedEpisodeNumber"}, m = "finishPendingServerFallbackIfExhausted", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel", v = 2)
    static final class C04091 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        PendingServerFallback L$1$5f790d9c;
        PlayerViewModel L$2$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C04091(Continuation<? super C04091> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return PlayerViewModel.this.finishPendingServerFallbackIfExhausted(0, 0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$loadEpisodeMetadata$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$loadEpisodeMetadata$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "PlayerViewModel.kt", l = {751, 752, 755, 756, 757}, nl = {753, 753, 755, 757, 759}, i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4}, s = {"I$0", "I$1", "J$0", "L$0", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "I$2", "L$0", "L$1", "I$0", "I$1", "J$0", "I$2", "I$3", "L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "I$2", "I$3"}, n = {"animeId", "episodeNumber", "generation", "anime", "animeId", "episodeNumber", "generation", "anime", "episode", "it", "animeId", "episodeNumber", "generation", "isGateRewarded", "anime", "episode", "animeId", "episodeNumber", "generation", "isGateRewarded", "pointUnlocked", "anime", "episode", "nextEp", "animeId", "episodeNumber", "generation", "isGateRewarded", "pointUnlocked"}, m = "loadEpisodeMetadata", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel", v = 2)
    static final class C04141 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Anime L$0$5f790d9c;
        Episode L$1$5f790d9c;
        Object L$2;
        /* synthetic */ Object result;
        int label;

        C04141(Continuation<? super C04141> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return PlayerViewModel.this.loadEpisodeMetadata(0, 0, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$requestEpisodeChangeTargetInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$requestEpisodeChangeTargetInternal$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "PlayerViewModel.kt", l = {415, 421, 427, 430, 437, 440, 443, 453}, nl = {416, 422, 428, 431, 438, 441, 444, 454}, i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7}, s = {"I$0", "J$0", "I$1", "L$0", "I$0", "J$0", "I$1", "L$0", "L$1", "I$0", "J$0", "I$1", "L$0", "L$1", "I$0", "J$0", "I$1", "L$0", "L$1", "L$2", "I$0", "J$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "J$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "J$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "I$1", "I$2"}, n = {"targetEpisode", "expectedGeneration", "animeId", "session", "targetEpisode", "expectedGeneration", "animeId", "session", "downloadedLanguage", "targetEpisode", "expectedGeneration", "animeId", "session", "downloadedLanguage", "targetEpisode", "expectedGeneration", "animeId", "session", "downloadedLanguage", "current", "targetEpisode", "expectedGeneration", "animeId", "session", "downloadedLanguage", "current", "episode", "targetEpisode", "expectedGeneration", "animeId", "session", "downloadedLanguage", "current", "episode", "targetEpisode", "expectedGeneration", "animeId", "session", "downloadedLanguage", "current", "episode", "user", "targetEpisode", "expectedGeneration", "animeId", "points"}, m = "requestEpisodeChangeTargetInternal", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel", v = 2)
    static final class C04271 extends ContinuationImpl {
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
        int label;

        C04271(Continuation<? super C04271> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return PlayerViewModel.this.requestEpisodeChangeTargetInternal(0, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$restoreProgress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$restoreProgress$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "PlayerViewModel.kt", l = {2103}, nl = {2104}, i = {0}, s = {"I$0"}, n = {"episodeId"}, m = "restoreProgress", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel", v = 2)
    static final class C04281 extends ContinuationImpl {
        int I$0;
        /* synthetic */ Object result;
        int label;

        C04281(Continuation<? super C04281> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return PlayerViewModel.this.restoreProgress((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$updateCachedState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$updateCachedState$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "PlayerViewModel.kt", l = {2568, 2569}, nl = {2569, 2571}, i = {0, 1, 1}, s = {"L$0", "L$0", "L$1"}, n = {"currentLang", "currentLang", "cachedServers"}, m = "updateCachedState", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel", v = 2)
    static final class C04341 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        /* synthetic */ Object result;
        int label;

        C04341(Continuation<? super C04341> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return PlayerViewModel.this.updateCachedState((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$validateOnlineAdNetwork$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$validateOnlineAdNetwork$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "PlayerViewModel.kt", l = {695}, nl = {696}, i = {0, 0, 0, 0, 0}, s = {"L$0", "L$1", "I$0", "I$1", "J$0"}, n = {"languageCode", "resumePositionMs", "animeId", "episodeNumber", "generation"}, m = "validateOnlineAdNetwork", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel", v = 2)
    static final class C04351 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        long J$0;
        /* synthetic */ Object result;
        int label;

        C04351(Continuation<? super C04351> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return PlayerViewModel.this.validateOnlineAdNetwork(0, 0, null, 0L, null, (Continuation) this);
        }
    }

    static {
        new Companion((byte) 0);
        $stable = 8;
    }

    private /* synthetic */ PlayerViewModel(PlayerKey playerKey, PlayerRepository playerRepository, AnimeRepository animeRepository, EpisodeRepository episodeRepository, UserListsRepository userListsRepository, AppSettingsRepository appSettingsRepository, DownloadRepository downloadRepository, StreamExtractor streamExtractor, PlatformPlayer platformPlayer, AdManager adManager, SessionManager sessionManager, PremiumEntitlementAuthorizer premiumEntitlementAuthorizer, AuthRepository authRepository, EpisodeAdGateManager episodeAdGateManager, ApplicationScope applicationScope, NetworkMonitor networkMonitor, StreamCache streamCache, ChristmasGiftGate christmasGiftGate, int i) {
        this(playerKey, playerRepository, animeRepository, episodeRepository, userListsRepository, appSettingsRepository, downloadRepository, streamExtractor, platformPlayer, adManager, sessionManager, premiumEntitlementAuthorizer, authRepository, episodeAdGateManager, applicationScope, networkMonitor, (i & 65536) != 0 ? new StreamCache() : streamCache, (i & 131072) != 0 ? null : christmasGiftGate);
    }

    public static final /* synthetic */ Object access$extractAndPlay(PlayerViewModel $this, List servers, String language, boolean showLoading, boolean bypassPlaybackCache, Long resumePositionMs, Continuation $completion) {
        return $this.extractAndPlay$63639e91$49b598c0(servers, language, showLoading, bypassPlaybackCache, resumePositionMs);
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

    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$PendingServerFallback.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$PendingServerFallback;", "", "animeId", "", "episodeNumber", "language", "", "failedServerName", "errorCode", "<init>", "(IILjava/lang/String;Ljava/lang/String;I)V", "getAnimeId", "()I", "getEpisodeNumber", "getLanguage", "()Ljava/lang/String;", "getFailedServerName", "getErrorCode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final /* data */ class PendingServerFallback {
        private final int animeId;
        private final int episodeNumber;
        private final String language;
        private final String failedServerName;
        private final int errorCode;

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

        private static PendingServerFallback copy(int animeId, int episodeNumber, String language, String failedServerName, int errorCode) {
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(failedServerName, "failedServerName");
            return new PendingServerFallback(animeId, episodeNumber, language, failedServerName, errorCode);
        }

        public final String toString() {
            return "PendingServerFallback(animeId=" + this.animeId + ", episodeNumber=" + this.episodeNumber + ", language=" + this.language + ", failedServerName=" + this.failedServerName + ", errorCode=" + this.errorCode + ")";
        }

        public final int hashCode() {
            return (((((((Integer.hashCode(this.animeId) * 31) + Integer.hashCode(this.episodeNumber)) * 31) + this.language.hashCode()) * 31) + this.failedServerName.hashCode()) * 31) + Integer.hashCode(this.errorCode);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingServerFallback)) {
                return false;
            }
            PendingServerFallback pendingServerFallback = (PendingServerFallback) other;
            return this.animeId == pendingServerFallback.animeId && this.episodeNumber == pendingServerFallback.episodeNumber && Intrinsics.areEqual(this.language, pendingServerFallback.language) && Intrinsics.areEqual(this.failedServerName, pendingServerFallback.failedServerName) && this.errorCode == pendingServerFallback.errorCode;
        }

        public PendingServerFallback(int animeId, int episodeNumber, String language, String failedServerName, int errorCode) {
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(failedServerName, "failedServerName");
            this.animeId = animeId;
            this.episodeNumber = episodeNumber;
            this.language = language;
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

        private static /* synthetic */ PendingServerFallback copy$default$59adf80f(PendingServerFallback pendingServerFallback, int i, int i2, String str, String str2, int i3, int i4) {
            if ((i4 & 1) != 0) {
                i = pendingServerFallback.animeId;
            }
            if ((i4 & 2) != 0) {
                i2 = pendingServerFallback.episodeNumber;
            }
            if ((i4 & 4) != 0) {
                str = pendingServerFallback.language;
            }
            if ((i4 & 8) != 0) {
                str2 = pendingServerFallback.failedServerName;
            }
            if ((i4 & 16) != 0) {
                i3 = pendingServerFallback.errorCode;
            }
            String str3 = str;
            String str4 = str2;
            Intrinsics.checkNotNullParameter(str3, "language");
            Intrinsics.checkNotNullParameter(str4, "failedServerName");
            return new PendingServerFallback(i, i2, str3, str4, i3);
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$AdState[], still in use, count: 1, list:
  (r0v5 com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$AdState[]) from 0x0059: INVOKE (r0v5 com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$AdState[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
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
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$AdState.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$AdState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "LOADING", "SHOWING", "DONE", "KawaiiAnimesKMP:composeApp"})
    private static final class AdState {
        IDLE,
        LOADING,
        SHOWING,
        DONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new AdState[]{IDLE, LOADING, SHOWING, DONE});

        public static AdState[] values() {
            return (AdState[]) $VALUES.clone();
        }

        public static AdState valueOf(String value) {
            return (AdState) Enum.valueOf(AdState.class, value);
        }

        private static EnumEntries<AdState> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ AdState[] $values() {
            return new AdState[]{IDLE, LOADING, SHOWING, DONE};
        }

        private AdState() {
            super($enum$name, $enum$ordinal);
        }

        static {
        }
    }

    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$DeferredPlaybackError.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$DeferredPlaybackError;", "", "streamUrl", "", "error", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackError;", "<init>", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackError;)V", "getStreamUrl", "()Ljava/lang/String;", "getError", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackError;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final /* data */ class DeferredPlaybackError {
        private final String streamUrl;
        private final PlaybackError error;

        private String component1() {
            return this.streamUrl;
        }

        private PlaybackError component2() {
            return this.error;
        }

        private static DeferredPlaybackError copy(String streamUrl, PlaybackError error) {
            Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
            Intrinsics.checkNotNullParameter(error, "error");
            return new DeferredPlaybackError(streamUrl, error);
        }

        public final String toString() {
            return "DeferredPlaybackError(streamUrl=" + this.streamUrl + ", error=" + this.error + ")";
        }

        public final int hashCode() {
            return (this.streamUrl.hashCode() * 31) + this.error.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeferredPlaybackError)) {
                return false;
            }
            DeferredPlaybackError deferredPlaybackError = (DeferredPlaybackError) other;
            return Intrinsics.areEqual(this.streamUrl, deferredPlaybackError.streamUrl) && Intrinsics.areEqual(this.error, deferredPlaybackError.error);
        }

        public DeferredPlaybackError(String streamUrl, PlaybackError error) {
            Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
            Intrinsics.checkNotNullParameter(error, "error");
            this.streamUrl = streamUrl;
            this.error = error;
        }

        public final String getStreamUrl() {
            return this.streamUrl;
        }

        public final PlaybackError getError() {
            return this.error;
        }

        private static /* synthetic */ DeferredPlaybackError copy$default$1ecf114e(DeferredPlaybackError deferredPlaybackError, String str, PlaybackError playbackError, int i) {
            if ((i & 1) != 0) {
                str = deferredPlaybackError.streamUrl;
            }
            if ((i & 2) != 0) {
                playbackError = deferredPlaybackError.error;
            }
            String str2 = str;
            PlaybackError playbackError2 = playbackError;
            Intrinsics.checkNotNullParameter(str2, "streamUrl");
            Intrinsics.checkNotNullParameter(playbackError2, "error");
            return new DeferredPlaybackError(str2, playbackError2);
        }
    }

    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$Companion;", "", "<init>", "()V", "temporarySpeedOwner", "BACKGROUND_EXTRACTION_DELAY_MS", "", "PER_SERVER_TIMEOUT_MS", "PROGRESS_THRESHOLD", "", "MAX_LINK_EXPIRATION_RECOVERY_ATTEMPTS", "", "MAX_MANIFEST_RECOVERY_ATTEMPTS", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }

    private boolean isPremium() {
        return this.premiumEntitlement.hasValidEntitlement();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isExemptFromEpisodeAds() {
        if (this.sessionManager.isExemptFromEpisodeAds() || this.premiumEntitlement.hasValidEntitlement()) {
            return true;
        }
        ChristmasGiftGate christmasGiftGate = this.christmasGift;
        boolean z = christmasGiftGate != null && christmasGiftGate.isActive();
        return z;
    }

    private final void discardPendingAdIfExempt() {
        if (this.adState == AdState.LOADING && !((PlayerUiState) this._uiState.getValue()).getAdInProgress() && isExemptFromEpisodeAds()) {
            cancelPendingAdOnExit();
            resumeAfterAd$KawaiiAnimesKMP_composeApp();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isServerAllowed(String serverName) {
        return ServerAccessPolicy.INSTANCE.isServerAllowed(serverName, this.sessionManager.isLoggedIn(), this.premiumEntitlement.hasValidEntitlement());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPlaybackServerAllowed(String serverName) {
        return ServerAccessPolicy.INSTANCE.isPlaybackServerAllowed(serverName, this.sessionManager.isLoggedIn(), this.premiumEntitlement.hasValidEntitlement());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ServerPlayer> allowedPlayerServers(List<ServerPlayer> servers) {
        List<ServerPlayer> $this$filterTo$iv$iv = servers;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            ServerPlayer it = (ServerPlayer) element$iv$iv;
            if (isPlaybackServerAllowed(it.getServerName())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return CollectionsKt.sortedWith((List) destination$iv$iv, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$allowedPlayerServers$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                ServerPlayer it2 = (ServerPlayer) t;
                ServerAccessPolicy serverAccessPolicy = ServerAccessPolicy.INSTANCE;
                Boolean boolValueOf = Boolean.valueOf(ServerAccessPolicy.isFallbackOnly(it2.getServerName()));
                ServerPlayer it3 = (ServerPlayer) t2;
                ServerAccessPolicy serverAccessPolicy2 = ServerAccessPolicy.INSTANCE;
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(ServerAccessPolicy.isFallbackOnly(it3.getServerName())));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasPlaybackFailed(String serverName, String language) {
        Set<Pair<String, String>> set = this.failedPlaybackSources;
        String lowerCase = serverName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return set.contains(TuplesKt.to(language, lowerCase));
    }

    private final Object extractForPlayback(ServerPlayer server, Continuation<? super ExtractionResult> continuation) {
        ServerAccessPolicy serverAccessPolicy = ServerAccessPolicy.INSTANCE;
        return ServerAccessPolicy.isFallbackOnly(server.getServerName()) ? this.extractorService.extractPlaybackFallback(server, continuation) : this.extractorService.extractStream(server, continuation);
    }

    public PlayerViewModel(PlayerKey route, PlayerRepository playerRepository, AnimeRepository animeRepository, EpisodeRepository episodeRepository, UserListsRepository userListsRepository, AppSettingsRepository appSettingsRepository, DownloadRepository downloadRepository, StreamExtractor extractorService, PlatformPlayer platformPlayer, AdManager adManager, SessionManager sessionManager, PremiumEntitlementAuthorizer premiumEntitlement, AuthRepository authRepository, EpisodeAdGateManager episodeAdGateManager, ApplicationScope applicationScope, NetworkMonitor networkMonitor, StreamCache streamCache, ChristmasGiftGate christmasGift) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(playerRepository, "playerRepository");
        Intrinsics.checkNotNullParameter(animeRepository, "animeRepository");
        Intrinsics.checkNotNullParameter(episodeRepository, "episodeRepository");
        Intrinsics.checkNotNullParameter(userListsRepository, "userListsRepository");
        Intrinsics.checkNotNullParameter(appSettingsRepository, "appSettingsRepository");
        Intrinsics.checkNotNullParameter(downloadRepository, "downloadRepository");
        Intrinsics.checkNotNullParameter(extractorService, "extractorService");
        Intrinsics.checkNotNullParameter(platformPlayer, "platformPlayer");
        Intrinsics.checkNotNullParameter(adManager, "adManager");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(premiumEntitlement, "premiumEntitlement");
        Intrinsics.checkNotNullParameter(authRepository, "authRepository");
        Intrinsics.checkNotNullParameter(episodeAdGateManager, "episodeAdGateManager");
        Intrinsics.checkNotNullParameter(applicationScope, "applicationScope");
        Intrinsics.checkNotNullParameter(networkMonitor, "networkMonitor");
        Intrinsics.checkNotNullParameter(streamCache, "streamCache");
        this.route = route;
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
        this.christmasGift = christmasGift;
        this.initialAnimeId = this.route.getAnimeId();
        this.initialEpisodeNumber = this.route.getEpisodeNumber();
        LanguageMapper languageMapper = LanguageMapper.INSTANCE;
        this.initialLanguageCode = LanguageMapper.toDbCode(this.route.getLanguageCode());
        String offlineLocalPath = this.route.getOfflineLocalPath();
        this.offlineLocalPath = offlineLocalPath == null ? "" : offlineLocalPath;
        this.log = Logger.Companion.withTag("PlayerViewModel");
        String offlineLocalPath2 = this.route.getOfflineLocalPath();
        boolean z = !(offlineLocalPath2 == null || offlineLocalPath2.length() == 0);
        String str = this.initialLanguageCode;
        PlayerSessionPreferences playerSessionPreferences = PlayerSessionPreferences.INSTANCE;
        VideoScaleMode videoScaleMode = PlayerSessionPreferences.getVideoScaleMode();
        PlayerSessionPreferences playerSessionPreferences2 = PlayerSessionPreferences.INSTANCE;
        this._uiState = StateFlowKt.MutableStateFlow(new PlayerUiState(false, null, null, null, null, null, str, null, null, null, 0, 0, 0, null, null, null, null, videoScaleMode, false, null, null, null, PlayerSessionPreferences.getPlaybackSpeed(), false, false, false, false, false, false, null, false, z, 2143158207));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this._events = SharedFlowKt.MutableSharedFlow$default(0, 5, (BufferOverflow) null, 5, (Object) null);
        this.events = FlowKt.asSharedFlow(this._events);
        this.canSpendPoints = FlowKt.stateIn(FlowKt.combine(this.sessionManager.getSessionState(), this.premiumEntitlement.isPremium(), new PlayerViewModel$canSpendPoints$1(null)), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        this.playbackState = this.platformPlayer.getState();
        this.failedPlaybackSources = new LinkedHashSet();
        this.prematureEofRetriedSources = new LinkedHashSet();
        this.rawServers = CollectionsKt.emptyList();
        AppSettings.Companion companion = AppSettings.INSTANCE;
        this._appSettings = StateFlowKt.MutableStateFlow(AppSettings.Companion.getDEFAULT());
        this.appSettings = FlowKt.asStateFlow(this._appSettings);
        this.adState = AdState.IDLE;
        AdManager adManager2 = this.adManager;
        this.maxAdLoadAttempts = AdManager.maxLoadAttempts();
        this.castPlayback = new CastPlaybackState(null, null, false, null, 0L, 0L, null, null, null, null, 1023);
        this.castCheckpoint = new CastProgressCheckpoint(null, 1);
        this.networkMonitor.startMonitoring();
        boolean isInitiallyOffline = this.offlineLocalPath.length() > 0;
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str2 = "✅ CREATED — route=" + this.route + " (anime=" + this.initialAnimeId + ", ep=" + this.initialEpisodeNumber + ", lang=" + this.initialLanguageCode + ", offline=" + isInitiallyOffline + ")";
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass5(null), 3, (Object) null);
        if (isInitiallyOffline) {
            BaseLogger baseLogger2 = this.log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                String str3 = "🔇 Offline mode: " + this.offlineLocalPath;
            }
            loadOfflineEpisode(this.initialAnimeId, this.initialEpisodeNumber, this.initialLanguageCode, this.offlineLocalPath, null);
        } else {
            loadEpisode(this.initialAnimeId, this.initialEpisodeNumber, this.initialLanguageCode);
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04331(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04201(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04181(null), 3, (Object) null);
        this.speedBoostToken = new Object();
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {305}, nl = {309}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new AnonymousClass2(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow<AppSettings> flowObserveSettings = PlayerViewModel.this.appSettingsRepository.observeSettings();
                    final PlayerViewModel playerViewModel = PlayerViewModel.this;
                    this.label = 1;
                    if (flowObserveSettings.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel.2.1
                        private Object emit$43d7240e$212626dd(AppSettings settings) {
                            playerViewModel.cachedSettings = settings;
                            playerViewModel._appSettings.setValue(settings);
                            return Unit.INSTANCE;
                        }

                        public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            AppSettings appSettings = (AppSettings) value;
                            playerViewModel.cachedSettings = appSettings;
                            playerViewModel._appSettings.setValue(appSettings);
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {316}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"previous"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$3", v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new AnonymousClass3(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    final Ref.ObjectRef previous = new Ref.ObjectRef();
                    StateFlow<NetworkState> state = PlayerViewModel.this.networkMonitor.getState();
                    final PlayerViewModel playerViewModel = PlayerViewModel.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(previous);
                    this.label = 1;
                    if (state.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel.3.1
                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        private Object emit$163519bd$60e92dec(NetworkState current) throws NoWhenBranchMatchedException {
                            if (!current.isDetermined()) {
                                return Unit.INSTANCE;
                            }
                            NetworkState old = (NetworkState) previous.element;
                            previous.element = current;
                            if (old == null || !current.isAvailable()) {
                                return Unit.INSTANCE;
                            }
                            if (!old.isAvailable()) {
                                playerViewModel.onNetworkRestored();
                            } else if (old.getTransport() != current.getTransport() || !Intrinsics.areEqual(old.getIdentity(), current.getIdentity())) {
                                playerViewModel.onNetworkChanged(old.getTransport().name(), current.getTransport().name());
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) throws NoWhenBranchMatchedException {
                            NetworkState networkState = (NetworkState) value;
                            if (networkState.isDetermined()) {
                                NetworkState networkState2 = (NetworkState) previous.element;
                                previous.element = networkState;
                                if (networkState2 == null || !networkState.isAvailable()) {
                                    return Unit.INSTANCE;
                                }
                                if (!networkState2.isAvailable()) {
                                    playerViewModel.onNetworkRestored();
                                } else if (networkState2.getTransport() != networkState.getTransport() || !Intrinsics.areEqual(networkState2.getIdentity(), networkState.getIdentity())) {
                                    playerViewModel.onNetworkChanged(networkState2.getTransport().name(), networkState.getTransport().name());
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$4, reason: invalid class name */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {335}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$4", v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new AnonymousClass4(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: PlayerViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$4$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
        @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$4$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,2831:1\n230#2,5:2832\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$4$1\n*L\n358#1:2832,5\n*E\n"})
        static final class AnonymousClass1<T> implements FlowCollector {
            private /* synthetic */ PlayerViewModel this$0;

            AnonymousClass1(PlayerViewModel $receiver) {
                this.this$0 = $receiver;
            }

            /* JADX WARN: Code duplicated, block: B:26:0x00eb  */
            /* JADX WARN: Code duplicated, block: B:31:0x0113  */
            /* JADX WARN: Code duplicated, block: B:32:0x0119  */
            /* JADX WARN: Code duplicated, block: B:35:0x0120  */
            /* JADX WARN: Code duplicated, block: B:38:0x0128  */
            /* JADX WARN: Code duplicated, block: B:40:0x016a  */
            /* JADX WARN: Code duplicated, block: B:45:0x019f  */
            /* JADX WARN: Code duplicated, block: B:46:0x01aa  */
            /* JADX WARN: Code duplicated, block: B:48:0x01bc  */
            /* JADX WARN: Code duplicated, block: B:49:0x01c0  */
            /* JADX WARN: Code duplicated, block: B:51:0x01c4  */
            /* JADX WARN: Code duplicated, block: B:53:0x0200  */
            /* JADX WARN: Code duplicated, block: B:58:0x0224  */
            /* JADX WARN: Code duplicated, block: B:7:0x0026  */
            public final Object emit(boolean isEntitled, Continuation<? super Unit> continuation) {
                PlayerViewModel$4$1$emit$1 playerViewModel$4$1$emit$1;
                PlayerViewModel playerViewModel;
                PlayerUiState state;
                Object servers;
                ResolvedServer fallback;
                boolean z;
                MutableStateFlow $this$update$iv;
                Object prevValue$iv;
                Object nextValue$iv;
                PlayerViewModel playerViewModel2;
                ResolvedServer currentServer;
                String serverName;
                PlayerViewModel playerViewModel3;
                PlayerViewModel$4$1$emit$1 playerViewModel$4$1$emit$2;
                if (continuation instanceof PlayerViewModel$4$1$emit$1) {
                    PlayerViewModel$4$1$emit$1 playerViewModel$4$1$emit$3 = (PlayerViewModel$4$1$emit$1) continuation;
                    playerViewModel$4$1$emit$1 = playerViewModel$4$1$emit$3;
                    if ((playerViewModel$4$1$emit$3.label & Integer.MIN_VALUE) != 0) {
                        playerViewModel$4$1$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        playerViewModel$4$1$emit$1 = new PlayerViewModel$4$1$emit$1(this, continuation);
                    }
                } else {
                    playerViewModel$4$1$emit$1 = new PlayerViewModel$4$1$emit$1(this, continuation);
                }
                Object $result = playerViewModel$4$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (playerViewModel$4$1$emit$1.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        if (isEntitled) {
                            PlayerViewModel.access$discardPendingAdIfExempt(this.this$0);
                        }
                        if (!this.this$0.sessionManager.isLoggedIn() || !isEntitled) {
                            this.this$0.rawServers = this.this$0.allowedPlayerServers(this.this$0.rawServers);
                            if (!this.this$0.isPlaybackServerAllowed("Gamma")) {
                                StreamCache streamCache = this.this$0.getStreamCache();
                                PlayerViewModel$4$1$emit$1 playerViewModel$4$1$emit$4 = playerViewModel$4$1$emit$1;
                                playerViewModel$4$1$emit$4.Z$0 = isEntitled;
                                playerViewModel$4$1$emit$1.label = 1;
                                if (streamCache.removeServer("Gamma", playerViewModel$4$1$emit$4) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            playerViewModel3 = this.this$0;
                            playerViewModel$4$1$emit$2 = playerViewModel$4$1$emit$1;
                            playerViewModel$4$1$emit$2.Z$0 = isEntitled;
                            playerViewModel$4$1$emit$1.label = 2;
                            if (playerViewModel3.updateCachedState(playerViewModel$4$1$emit$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            playerViewModel2 = this.this$0;
                            currentServer = ((PlayerUiState) this.this$0._uiState.getValue()).getCurrentServer();
                            if (currentServer != null) {
                                serverName = currentServer.getServerName();
                            } else {
                                serverName = null;
                            }
                            if (serverName == null) {
                                serverName = "";
                            }
                            if (!playerViewModel2.isPlaybackServerAllowed(serverName)) {
                                state = (PlayerUiState) this.this$0._uiState.getValue();
                                playerViewModel = this.this$0;
                                StreamCache streamCache2 = this.this$0.getStreamCache();
                                String selectedLanguage = state.getSelectedLanguage();
                                PlayerViewModel$4$1$emit$1 playerViewModel$4$1$emit$5 = playerViewModel$4$1$emit$1;
                                playerViewModel$4$1$emit$5.L$0 = state;
                                playerViewModel$4$1$emit$1.L$1 = playerViewModel;
                                playerViewModel$4$1$emit$1.Z$0 = isEntitled;
                                playerViewModel$4$1$emit$1.label = 3;
                                servers = streamCache2.getServers(selectedLanguage, playerViewModel$4$1$emit$5);
                                if (servers == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                fallback = (ResolvedServer) CollectionsKt.firstOrNull(playerViewModel.allowedResolvedServers((List) servers));
                                if (fallback != null) {
                                    this.this$0.switchToPlaybackServer(fallback);
                                } else {
                                    if (this.this$0.rawServers.isEmpty()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        playerViewModel$4$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(state);
                                        playerViewModel$4$1$emit$1.L$1 = SpillingKt.nullOutSpilledVariable(fallback);
                                        playerViewModel$4$1$emit$1.Z$0 = isEntitled;
                                        playerViewModel$4$1$emit$1.label = 4;
                                        if (PlayerViewModel.extractAndPlay$default$37b2d285(this.this$0, this.this$0.rawServers, state.getSelectedLanguage(), false, false, null, playerViewModel$4$1$emit$1, 24) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    this.this$0.platformPlayer.stop();
                                    $this$update$iv = this.this$0._uiState;
                                    do {
                                        prevValue$iv = $this$update$iv.getValue();
                                        PlayerUiState current = (PlayerUiState) prevValue$iv;
                                        nextValue$iv = PlayerUiState.copy$default$d738bed(current, false, null, null, MapsKt.emptyMap(), null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.AllServersFailed("No hay servidores disponibles para esta cuenta"), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524318);
                                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    case 1:
                        isEntitled = playerViewModel$4$1$emit$1.Z$0;
                        ResultKt.throwOnFailure($result);
                        playerViewModel3 = this.this$0;
                        playerViewModel$4$1$emit$2 = playerViewModel$4$1$emit$1;
                        playerViewModel$4$1$emit$2.Z$0 = isEntitled;
                        playerViewModel$4$1$emit$1.label = 2;
                        if (playerViewModel3.updateCachedState(playerViewModel$4$1$emit$2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        playerViewModel2 = this.this$0;
                        currentServer = ((PlayerUiState) this.this$0._uiState.getValue()).getCurrentServer();
                        if (currentServer != null) {
                            serverName = currentServer.getServerName();
                        } else {
                            serverName = null;
                        }
                        if (serverName == null) {
                            serverName = "";
                        }
                        if (!playerViewModel2.isPlaybackServerAllowed(serverName)) {
                            state = (PlayerUiState) this.this$0._uiState.getValue();
                            playerViewModel = this.this$0;
                            StreamCache streamCache3 = this.this$0.getStreamCache();
                            String selectedLanguage2 = state.getSelectedLanguage();
                            PlayerViewModel$4$1$emit$1 playerViewModel$4$1$emit$6 = playerViewModel$4$1$emit$1;
                            playerViewModel$4$1$emit$6.L$0 = state;
                            playerViewModel$4$1$emit$1.L$1 = playerViewModel;
                            playerViewModel$4$1$emit$1.Z$0 = isEntitled;
                            playerViewModel$4$1$emit$1.label = 3;
                            servers = streamCache3.getServers(selectedLanguage2, playerViewModel$4$1$emit$6);
                            if (servers == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            fallback = (ResolvedServer) CollectionsKt.firstOrNull(playerViewModel.allowedResolvedServers((List) servers));
                            if (fallback != null) {
                                this.this$0.switchToPlaybackServer(fallback);
                            } else {
                                if (this.this$0.rawServers.isEmpty()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    playerViewModel$4$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(state);
                                    playerViewModel$4$1$emit$1.L$1 = SpillingKt.nullOutSpilledVariable(fallback);
                                    playerViewModel$4$1$emit$1.Z$0 = isEntitled;
                                    playerViewModel$4$1$emit$1.label = 4;
                                    if (PlayerViewModel.extractAndPlay$default$37b2d285(this.this$0, this.this$0.rawServers, state.getSelectedLanguage(), false, false, null, playerViewModel$4$1$emit$1, 24) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return Unit.INSTANCE;
                                }
                                this.this$0.platformPlayer.stop();
                                $this$update$iv = this.this$0._uiState;
                                do {
                                    prevValue$iv = $this$update$iv.getValue();
                                    PlayerUiState current2 = (PlayerUiState) prevValue$iv;
                                    nextValue$iv = PlayerUiState.copy$default$d738bed(current2, false, null, null, MapsKt.emptyMap(), null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.AllServersFailed("No hay servidores disponibles para esta cuenta"), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524318);
                                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                            }
                        }
                        return Unit.INSTANCE;
                    case 2:
                        isEntitled = playerViewModel$4$1$emit$1.Z$0;
                        ResultKt.throwOnFailure($result);
                        playerViewModel2 = this.this$0;
                        currentServer = ((PlayerUiState) this.this$0._uiState.getValue()).getCurrentServer();
                        if (currentServer != null) {
                            serverName = currentServer.getServerName();
                        } else {
                            serverName = null;
                        }
                        if (serverName == null) {
                            serverName = "";
                        }
                        if (!playerViewModel2.isPlaybackServerAllowed(serverName)) {
                            state = (PlayerUiState) this.this$0._uiState.getValue();
                            playerViewModel = this.this$0;
                            StreamCache streamCache4 = this.this$0.getStreamCache();
                            String selectedLanguage3 = state.getSelectedLanguage();
                            PlayerViewModel$4$1$emit$1 playerViewModel$4$1$emit$7 = playerViewModel$4$1$emit$1;
                            playerViewModel$4$1$emit$7.L$0 = state;
                            playerViewModel$4$1$emit$1.L$1 = playerViewModel;
                            playerViewModel$4$1$emit$1.Z$0 = isEntitled;
                            playerViewModel$4$1$emit$1.label = 3;
                            servers = streamCache4.getServers(selectedLanguage3, playerViewModel$4$1$emit$7);
                            if (servers == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            fallback = (ResolvedServer) CollectionsKt.firstOrNull(playerViewModel.allowedResolvedServers((List) servers));
                            if (fallback != null) {
                                this.this$0.switchToPlaybackServer(fallback);
                            } else {
                                if (this.this$0.rawServers.isEmpty()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    playerViewModel$4$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(state);
                                    playerViewModel$4$1$emit$1.L$1 = SpillingKt.nullOutSpilledVariable(fallback);
                                    playerViewModel$4$1$emit$1.Z$0 = isEntitled;
                                    playerViewModel$4$1$emit$1.label = 4;
                                    if (PlayerViewModel.extractAndPlay$default$37b2d285(this.this$0, this.this$0.rawServers, state.getSelectedLanguage(), false, false, null, playerViewModel$4$1$emit$1, 24) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return Unit.INSTANCE;
                                }
                                this.this$0.platformPlayer.stop();
                                $this$update$iv = this.this$0._uiState;
                                do {
                                    prevValue$iv = $this$update$iv.getValue();
                                    PlayerUiState current3 = (PlayerUiState) prevValue$iv;
                                    nextValue$iv = PlayerUiState.copy$default$d738bed(current3, false, null, null, MapsKt.emptyMap(), null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.AllServersFailed("No hay servidores disponibles para esta cuenta"), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524318);
                                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                            }
                        }
                        return Unit.INSTANCE;
                    case 3:
                        isEntitled = playerViewModel$4$1$emit$1.Z$0;
                        playerViewModel = (PlayerViewModel) playerViewModel$4$1$emit$1.L$1;
                        state = (PlayerUiState) playerViewModel$4$1$emit$1.L$0;
                        ResultKt.throwOnFailure($result);
                        servers = $result;
                        fallback = (ResolvedServer) CollectionsKt.firstOrNull(playerViewModel.allowedResolvedServers((List) servers));
                        if (fallback != null) {
                            this.this$0.switchToPlaybackServer(fallback);
                        } else {
                            if (this.this$0.rawServers.isEmpty()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                playerViewModel$4$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(state);
                                playerViewModel$4$1$emit$1.L$1 = SpillingKt.nullOutSpilledVariable(fallback);
                                playerViewModel$4$1$emit$1.Z$0 = isEntitled;
                                playerViewModel$4$1$emit$1.label = 4;
                                if (PlayerViewModel.extractAndPlay$default$37b2d285(this.this$0, this.this$0.rawServers, state.getSelectedLanguage(), false, false, null, playerViewModel$4$1$emit$1, 24) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                            this.this$0.platformPlayer.stop();
                            $this$update$iv = this.this$0._uiState;
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                PlayerUiState current4 = (PlayerUiState) prevValue$iv;
                                nextValue$iv = PlayerUiState.copy$default$d738bed(current4, false, null, null, MapsKt.emptyMap(), null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.AllServersFailed("No hay servidores disponibles para esta cuenta"), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524318);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                        }
                        return Unit.INSTANCE;
                    case 4:
                        boolean z2 = playerViewModel$4$1$emit$1.Z$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                return emit(((Boolean) value).booleanValue(), (Continuation<? super Unit>) $completion);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (PlayerViewModel.this.premiumEntitlement.isPremium().collect(new AnonymousClass1(PlayerViewModel.this), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$5, reason: invalid class name */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$5.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {377}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$5", v = 2)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new AnonymousClass5(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    StateFlow<SessionState> sessionState = PlayerViewModel.this.sessionManager.getSessionState();
                    final PlayerViewModel playerViewModel = PlayerViewModel.this;
                    this.label = 1;
                    if (sessionState.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel.5.1
                        private Object emit$1a7ade52$768bd783(SessionState session) {
                            PlayerViewModel.access$discardPendingAdIfExempt(playerViewModel);
                            if (!(session instanceof SessionState.Loading) && !playerViewModel.sessionManager.isPremium() && ((PlayerUiState) playerViewModel._uiState.getValue()).isOfflineMode() && ((PlayerUiState) playerViewModel._uiState.getValue()).getStreamUrl() != null) {
                                playerViewModel.saveProgress();
                                PlayerViewModel.access$stopUnauthorizedDownload(playerViewModel);
                            }
                            return Unit.INSTANCE;
                        }

                        public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            PlayerViewModel.access$discardPendingAdIfExempt(playerViewModel);
                            if (!(((SessionState) value) instanceof SessionState.Loading) && !playerViewModel.sessionManager.isPremium() && ((PlayerUiState) playerViewModel._uiState.getValue()).isOfflineMode() && ((PlayerUiState) playerViewModel._uiState.getValue()).getStreamUrl() != null) {
                                playerViewModel.saveProgress();
                                PlayerViewModel.access$stopUnauthorizedDownload(playerViewModel);
                            }
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$requestEpisodeChangeTarget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$requestEpisodeChangeTarget$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {408}, nl = {409}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$requestEpisodeChangeTarget$1", v = 2)
    static final class C04261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ int $targetEpisode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04261(int $targetEpisode, Continuation<? super C04261> continuation) {
            super(2, continuation);
            this.$targetEpisode = $targetEpisode;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04261(this.$targetEpisode, continuation);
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
                    if (PlayerViewModel.requestEpisodeChangeTargetInternal$default$1f1cd5d4(PlayerViewModel.this, this.$targetEpisode, 0L, (Continuation) this, 2) == coroutine_suspended) {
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

    public final void requestEpisodeChangeTarget(int targetEpisode) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04261(targetEpisode, null), 3, (Object) null);
    }

    static /* synthetic */ Object requestEpisodeChangeTargetInternal$default$1f1cd5d4(PlayerViewModel playerViewModel, int i, long j, Continuation continuation, int i2) {
        return playerViewModel.requestEpisodeChangeTargetInternal(i, playerViewModel.countdownGeneration, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:102:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x0250  */
    /* JADX WARN: Code duplicated, block: B:59:0x0289  */
    /* JADX WARN: Code duplicated, block: B:61:0x028d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0312  */
    /* JADX WARN: Code duplicated, block: B:76:0x0356  */
    /* JADX WARN: Code duplicated, block: B:78:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX WARN: Code duplicated, block: B:83:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:89:0x040f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0468  */
    /* JADX WARN: Code duplicated, block: B:98:0x04b3  */
    public final Object requestEpisodeChangeTargetInternal(int targetEpisode, long expectedGeneration, Continuation<? super Unit> continuation) {
        C04271 c04271;
        int animeId;
        Episode episode;
        SessionState current;
        Integer downloadedLanguage;
        SessionState session;
        Object objIsPointUnlocked$7899b44e;
        Object episode2;
        Object completedDownloadPath;
        MutableSharedFlow<PlayerEvent> mutableSharedFlow;
        PlayerEvent.ProceedEpisodeChange proceedEpisodeChange;
        C04271 c04272;
        Episode episode3;
        MutableSharedFlow<PlayerEvent> mutableSharedFlow2;
        PlayerEvent.ProceedEpisodeChange proceedEpisodeChange2;
        C04271 c04273;
        if (continuation instanceof C04271) {
            C04271 c04274 = (C04271) continuation;
            c04271 = c04274;
            if ((c04274.label & Integer.MIN_VALUE) != 0) {
                c04271.label -= Integer.MIN_VALUE;
            } else {
                c04271 = new C04271(continuation);
            }
        } else {
            c04271 = new C04271(continuation);
        }
        Object $result = c04271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04271.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                animeId = ((PlayerUiState) this._uiState.getValue()).getAnimeId();
                session = (SessionState) this.sessionManager.getSessionState().getValue();
                if (!this.premiumEntitlement.hasValidEntitlement()) {
                    ChristmasGiftGate christmasGiftGate = this.christmasGift;
                    boolean z = christmasGiftGate != null && christmasGiftGate.isActive();
                    if (!z) {
                        if (expectedGeneration != this.countdownGeneration) {
                            return Unit.INSTANCE;
                        }
                        LanguageMapper languageMapper = LanguageMapper.INSTANCE;
                        downloadedLanguage = LanguageMapper.toDownloadInt(((PlayerUiState) this._uiState.getValue()).getSelectedLanguage());
                        if (this.sessionManager.isPremium() && downloadedLanguage != null) {
                            DownloadRepository downloadRepository = this.downloadRepository;
                            int iIntValue = downloadedLanguage.intValue();
                            C04271 c04275 = c04271;
                            c04275.L$0 = session;
                            c04271.L$1 = SpillingKt.nullOutSpilledVariable(downloadedLanguage);
                            c04271.I$0 = targetEpisode;
                            c04271.J$0 = expectedGeneration;
                            c04271.I$1 = animeId;
                            c04271.label = 3;
                            completedDownloadPath = downloadRepository.getCompletedDownloadPath(animeId, targetEpisode, iIntValue, c04275);
                            if (completedDownloadPath == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (completedDownloadPath != null && expectedGeneration == this.countdownGeneration && this.sessionManager.isPremium()) {
                                mutableSharedFlow2 = this._events;
                                proceedEpisodeChange2 = new PlayerEvent.ProceedEpisodeChange(targetEpisode);
                                c04273 = c04271;
                                c04273.L$0 = SpillingKt.nullOutSpilledVariable(session);
                                c04271.L$1 = SpillingKt.nullOutSpilledVariable(downloadedLanguage);
                                c04271.I$0 = targetEpisode;
                                c04271.J$0 = expectedGeneration;
                                c04271.I$1 = animeId;
                                c04271.label = 4;
                                if (mutableSharedFlow2.emit(proceedEpisodeChange2, c04273) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        if (expectedGeneration != this.countdownGeneration) {
                            return Unit.INSTANCE;
                        }
                        current = (SessionState) this.sessionManager.getSessionState().getValue();
                        if (!(session instanceof SessionState.LoggedIn) && (!(current instanceof SessionState.LoggedIn) || !Intrinsics.areEqual(((SessionState.LoggedIn) current).getToken(), ((SessionState.LoggedIn) session).getToken()))) {
                            return Unit.INSTANCE;
                        }
                        C04271 c04276 = c04271;
                        c04276.L$0 = SpillingKt.nullOutSpilledVariable(session);
                        c04271.L$1 = SpillingKt.nullOutSpilledVariable(downloadedLanguage);
                        c04271.L$2 = SpillingKt.nullOutSpilledVariable(current);
                        c04271.I$0 = targetEpisode;
                        c04271.J$0 = expectedGeneration;
                        c04271.I$1 = animeId;
                        c04271.label = 5;
                        episode2 = this.episodeRepository.getEpisode(animeId, targetEpisode, c04276);
                        if (episode2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        episode3 = (Episode) episode2;
                        episode = episode3;
                        if (episode3 != null) {
                            EpisodeRepository episodeRepository = this.episodeRepository;
                            int id = episode.getId();
                            C04271 c04277 = c04271;
                            c04277.L$0 = SpillingKt.nullOutSpilledVariable(session);
                            c04271.L$1 = SpillingKt.nullOutSpilledVariable(downloadedLanguage);
                            c04271.L$2 = SpillingKt.nullOutSpilledVariable(current);
                            c04271.L$3 = episode;
                            c04271.I$0 = targetEpisode;
                            c04271.J$0 = expectedGeneration;
                            c04271.I$1 = animeId;
                            c04271.label = 6;
                            objIsPointUnlocked$7899b44e = episodeRepository.isPointUnlocked$7899b44e(id, c04277);
                            if (objIsPointUnlocked$7899b44e == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (!((Boolean) objIsPointUnlocked$7899b44e).booleanValue() || (!getRequiresDesktopUnlock() && episode.getAdRewarded())) {
                                if (expectedGeneration == this.countdownGeneration) {
                                    mutableSharedFlow = this._events;
                                    proceedEpisodeChange = new PlayerEvent.ProceedEpisodeChange(targetEpisode);
                                    c04272 = c04271;
                                    c04272.L$0 = SpillingKt.nullOutSpilledVariable(session);
                                    c04271.L$1 = SpillingKt.nullOutSpilledVariable(downloadedLanguage);
                                    c04271.L$2 = SpillingKt.nullOutSpilledVariable(current);
                                    c04271.L$3 = SpillingKt.nullOutSpilledVariable(episode);
                                    c04271.I$0 = targetEpisode;
                                    c04271.J$0 = expectedGeneration;
                                    c04271.I$1 = animeId;
                                    c04271.label = 7;
                                    if (mutableSharedFlow.emit(proceedEpisodeChange, c04272) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        if (expectedGeneration != this.countdownGeneration) {
                            return Unit.INSTANCE;
                        }
                        if (!this.sessionManager.isPremium() || (this.sessionManager.getSessionState().getValue() instanceof SessionState.Loading)) {
                            cancelCountdown();
                            return Unit.INSTANCE;
                        }
                        Object $result2 = this.sessionManager.getSessionState().getValue();
                        SessionState.LoggedIn loggedIn = $result2 instanceof SessionState.LoggedIn ? (SessionState.LoggedIn) $result2 : null;
                        User user = loggedIn != null ? loggedIn.getUser() : null;
                        User user2 = user;
                        int points = user != null ? user.getPointKawaii() : 0;
                        if (expectedGeneration != this.countdownGeneration) {
                            return Unit.INSTANCE;
                        }
                        MutableSharedFlow<PlayerEvent> mutableSharedFlow3 = this._events;
                        PlayerEvent.ShowPointsDialog showPointsDialog = new PlayerEvent.ShowPointsDialog(targetEpisode, points);
                        C04271 c04278 = c04271;
                        c04278.L$0 = SpillingKt.nullOutSpilledVariable(session);
                        c04271.L$1 = SpillingKt.nullOutSpilledVariable(downloadedLanguage);
                        c04271.L$2 = SpillingKt.nullOutSpilledVariable(current);
                        c04271.L$3 = SpillingKt.nullOutSpilledVariable(episode);
                        c04271.L$4 = SpillingKt.nullOutSpilledVariable(user2);
                        c04271.I$0 = targetEpisode;
                        c04271.J$0 = expectedGeneration;
                        c04271.I$1 = animeId;
                        c04271.I$2 = points;
                        c04271.label = 8;
                        if (mutableSharedFlow3.emit(showPointsDialog, c04278) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                }
                if (expectedGeneration == this.countdownGeneration) {
                    MutableSharedFlow<PlayerEvent> mutableSharedFlow4 = this._events;
                    PlayerEvent.ProceedEpisodeChange proceedEpisodeChange3 = new PlayerEvent.ProceedEpisodeChange(targetEpisode);
                    C04271 c04279 = c04271;
                    c04279.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c04271.I$0 = targetEpisode;
                    c04271.J$0 = expectedGeneration;
                    c04271.I$1 = animeId;
                    c04271.label = 2;
                    if (mutableSharedFlow4.emit(proceedEpisodeChange3, c04279) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                int i = c04271.I$1;
                long j = c04271.J$0;
                int i2 = c04271.I$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            case 2:
                int i3 = c04271.I$1;
                long j2 = c04271.J$0;
                int i4 = c04271.I$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            case 3:
                animeId = c04271.I$1;
                expectedGeneration = c04271.J$0;
                targetEpisode = c04271.I$0;
                downloadedLanguage = (Integer) c04271.L$1;
                session = (SessionState) c04271.L$0;
                ResultKt.throwOnFailure($result);
                completedDownloadPath = $result;
                if (completedDownloadPath != null) {
                    mutableSharedFlow2 = this._events;
                    proceedEpisodeChange2 = new PlayerEvent.ProceedEpisodeChange(targetEpisode);
                    c04273 = c04271;
                    c04273.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c04271.L$1 = SpillingKt.nullOutSpilledVariable(downloadedLanguage);
                    c04271.I$0 = targetEpisode;
                    c04271.J$0 = expectedGeneration;
                    c04271.I$1 = animeId;
                    c04271.label = 4;
                    if (mutableSharedFlow2.emit(proceedEpisodeChange2, c04273) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (expectedGeneration != this.countdownGeneration) {
                    return Unit.INSTANCE;
                }
                current = (SessionState) this.sessionManager.getSessionState().getValue();
                if (!(session instanceof SessionState.LoggedIn)) {
                    break;
                }
                C04271 c042710 = c04271;
                c042710.L$0 = SpillingKt.nullOutSpilledVariable(session);
                c04271.L$1 = SpillingKt.nullOutSpilledVariable(downloadedLanguage);
                c04271.L$2 = SpillingKt.nullOutSpilledVariable(current);
                c04271.I$0 = targetEpisode;
                c04271.J$0 = expectedGeneration;
                c04271.I$1 = animeId;
                c04271.label = 5;
                episode2 = this.episodeRepository.getEpisode(animeId, targetEpisode, c042710);
                if (episode2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                episode3 = (Episode) episode2;
                episode = episode3;
                if (episode3 != null) {
                    EpisodeRepository episodeRepository2 = this.episodeRepository;
                    int id2 = episode.getId();
                    C04271 c042711 = c04271;
                    c042711.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c04271.L$1 = SpillingKt.nullOutSpilledVariable(downloadedLanguage);
                    c04271.L$2 = SpillingKt.nullOutSpilledVariable(current);
                    c04271.L$3 = episode;
                    c04271.I$0 = targetEpisode;
                    c04271.J$0 = expectedGeneration;
                    c04271.I$1 = animeId;
                    c04271.label = 6;
                    objIsPointUnlocked$7899b44e = episodeRepository2.isPointUnlocked$7899b44e(id2, c042711);
                    if (objIsPointUnlocked$7899b44e == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!((Boolean) objIsPointUnlocked$7899b44e).booleanValue()) {
                        break;
                    }
                    if (expectedGeneration == this.countdownGeneration) {
                        mutableSharedFlow = this._events;
                        proceedEpisodeChange = new PlayerEvent.ProceedEpisodeChange(targetEpisode);
                        c04272 = c04271;
                        c04272.L$0 = SpillingKt.nullOutSpilledVariable(session);
                        c04271.L$1 = SpillingKt.nullOutSpilledVariable(downloadedLanguage);
                        c04271.L$2 = SpillingKt.nullOutSpilledVariable(current);
                        c04271.L$3 = SpillingKt.nullOutSpilledVariable(episode);
                        c04271.I$0 = targetEpisode;
                        c04271.J$0 = expectedGeneration;
                        c04271.I$1 = animeId;
                        c04271.label = 7;
                        if (mutableSharedFlow.emit(proceedEpisodeChange, c04272) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (expectedGeneration != this.countdownGeneration) {
                    return Unit.INSTANCE;
                }
                if (this.sessionManager.isPremium()) {
                    break;
                }
                cancelCountdown();
                return Unit.INSTANCE;
            case 4:
                int i5 = c04271.I$1;
                long j3 = c04271.J$0;
                int i6 = c04271.I$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            case 5:
                animeId = c04271.I$1;
                expectedGeneration = c04271.J$0;
                targetEpisode = c04271.I$0;
                current = (SessionState) c04271.L$2;
                downloadedLanguage = (Integer) c04271.L$1;
                session = (SessionState) c04271.L$0;
                ResultKt.throwOnFailure($result);
                episode2 = $result;
                episode3 = (Episode) episode2;
                episode = episode3;
                if (episode3 != null) {
                    EpisodeRepository episodeRepository3 = this.episodeRepository;
                    int id3 = episode.getId();
                    C04271 c042712 = c04271;
                    c042712.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c04271.L$1 = SpillingKt.nullOutSpilledVariable(downloadedLanguage);
                    c04271.L$2 = SpillingKt.nullOutSpilledVariable(current);
                    c04271.L$3 = episode;
                    c04271.I$0 = targetEpisode;
                    c04271.J$0 = expectedGeneration;
                    c04271.I$1 = animeId;
                    c04271.label = 6;
                    objIsPointUnlocked$7899b44e = episodeRepository3.isPointUnlocked$7899b44e(id3, c042712);
                    if (objIsPointUnlocked$7899b44e == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!((Boolean) objIsPointUnlocked$7899b44e).booleanValue()) {
                        break;
                    }
                    if (expectedGeneration == this.countdownGeneration) {
                        mutableSharedFlow = this._events;
                        proceedEpisodeChange = new PlayerEvent.ProceedEpisodeChange(targetEpisode);
                        c04272 = c04271;
                        c04272.L$0 = SpillingKt.nullOutSpilledVariable(session);
                        c04271.L$1 = SpillingKt.nullOutSpilledVariable(downloadedLanguage);
                        c04271.L$2 = SpillingKt.nullOutSpilledVariable(current);
                        c04271.L$3 = SpillingKt.nullOutSpilledVariable(episode);
                        c04271.I$0 = targetEpisode;
                        c04271.J$0 = expectedGeneration;
                        c04271.I$1 = animeId;
                        c04271.label = 7;
                        if (mutableSharedFlow.emit(proceedEpisodeChange, c04272) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (expectedGeneration != this.countdownGeneration) {
                    return Unit.INSTANCE;
                }
                if (this.sessionManager.isPremium()) {
                    break;
                }
                cancelCountdown();
                return Unit.INSTANCE;
            case 6:
                animeId = c04271.I$1;
                expectedGeneration = c04271.J$0;
                targetEpisode = c04271.I$0;
                episode = (Episode) c04271.L$3;
                current = (SessionState) c04271.L$2;
                downloadedLanguage = (Integer) c04271.L$1;
                session = (SessionState) c04271.L$0;
                ResultKt.throwOnFailure($result);
                objIsPointUnlocked$7899b44e = $result;
                if (!((Boolean) objIsPointUnlocked$7899b44e).booleanValue()) {
                    break;
                }
                if (expectedGeneration == this.countdownGeneration) {
                    mutableSharedFlow = this._events;
                    proceedEpisodeChange = new PlayerEvent.ProceedEpisodeChange(targetEpisode);
                    c04272 = c04271;
                    c04272.L$0 = SpillingKt.nullOutSpilledVariable(session);
                    c04271.L$1 = SpillingKt.nullOutSpilledVariable(downloadedLanguage);
                    c04271.L$2 = SpillingKt.nullOutSpilledVariable(current);
                    c04271.L$3 = SpillingKt.nullOutSpilledVariable(episode);
                    c04271.I$0 = targetEpisode;
                    c04271.J$0 = expectedGeneration;
                    c04271.I$1 = animeId;
                    c04271.label = 7;
                    if (mutableSharedFlow.emit(proceedEpisodeChange, c04272) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 7:
                int i7 = c04271.I$1;
                long j4 = c04271.J$0;
                int i8 = c04271.I$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            case 8:
                int i9 = c04271.I$2;
                int i10 = c04271.I$1;
                long j5 = c04271.J$0;
                int i11 = c04271.I$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void spendPointForTargetEpisode(int targetEpisode) {
        Object prevValue$iv;
        Object nextValue$iv;
        if (((PlayerUiState) this._uiState.getValue()).isSpendingPoint()) {
            return;
        }
        if (!this.sessionManager.isPremium() && !this.premiumEntitlement.hasValidEntitlement()) {
            ChristmasGiftGate christmasGiftGate = this.christmasGift;
            boolean z = christmasGiftGate != null && christmasGiftGate.isActive();
            if (!z) {
                MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
                do {
                    prevValue$iv = mutableStateFlow.getValue();
                    nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, true, false, -1073741825);
                } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04312(targetEpisode, null), 3, (Object) null);
                return;
            }
        }
        requestEpisodeChangeTarget(targetEpisode);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$spendPointForTargetEpisode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$spendPointForTargetEpisode$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {469, 472, 477, 481, 484, 486, 491}, nl = {470, 473, 478, 482, 485, 487, 496}, i = {1, 2, 3, 4, 4, 5, 5, 6, 6}, s = {"L$0", "L$0", "L$0", "L$0", "L$3", "L$0", "L$3", "L$0", "L$3"}, n = {"episode", "episode", "episode", "episode", "user", "episode", "user", "episode", "error"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$spendPointForTargetEpisode$2", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$spendPointForTargetEpisode$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,2831:1\n230#2,5:2832\n230#2,5:2837\n230#2,5:2842\n230#2,5:2859\n102#3,2:2847\n104#3:2858\n164#3,2:2864\n166#3:2875\n31#4,9:2849\n31#4,9:2866\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$spendPointForTargetEpisode$2\n*L\n471#1:2832,5\n476#1:2837,5\n485#1:2842,5\n490#1:2859,5\n487#1:2847,2\n487#1:2858\n496#1:2864,2\n496#1:2875\n487#1:2849,9\n496#1:2866,9\n*E\n"})
    static final class C04312 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private PlayerViewModel L$2$5f790d9c;
        private Object L$3;
        private int I$0;
        private int label;
        private /* synthetic */ int $targetEpisode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04312(int $targetEpisode, Continuation<? super C04312> continuation) {
            super(2, continuation);
            this.$targetEpisode = $targetEpisode;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04312(this.$targetEpisode, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0122  */
        /* JADX WARN: Code duplicated, block: B:31:0x0135  */
        /* JADX WARN: Code duplicated, block: B:33:0x0139  */
        /* JADX WARN: Code duplicated, block: B:38:0x01af  */
        /* JADX WARN: Code duplicated, block: B:43:0x01c2  */
        /* JADX WARN: Code duplicated, block: B:45:0x01e2  */
        /* JADX WARN: Code duplicated, block: B:50:0x020c  */
        /* JADX WARN: Code duplicated, block: B:52:0x0257  */
        /* JADX WARN: Code duplicated, block: B:60:0x030d  */
        /* JADX WARN: Code duplicated, block: B:65:0x0361  */
        /* JADX WARN: Code duplicated, block: B:66:0x0369 A[PHI: r37 r38
  0x0369: PHI (r37v3 'episode' com.darkdeveloper.kawaiianimes.domain.model.Episode) = 
  (r37v4 'episode' com.darkdeveloper.kawaiianimes.domain.model.Episode)
  (r37v4 'episode' com.darkdeveloper.kawaiianimes.domain.model.Episode)
  (r37v6 'episode' com.darkdeveloper.kawaiianimes.domain.model.Episode)
 binds: [B:64:0x035e, B:65:0x0361, B:49:0x0209] A[DONT_GENERATE, DONT_INLINE]
  0x0369: PHI (r38v2 java.lang.Object) = (r38v3 java.lang.Object), (r38v3 java.lang.Object), (r38v5 java.lang.Object) binds: [B:64:0x035e, B:65:0x0361, B:49:0x0209] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:68:0x0377  */
        /* JADX WARN: Code duplicated, block: B:73:0x0402  */
        public final Object invokeSuspend(Object $result) {
            PlayerViewModel playerViewModel;
            int i;
            PlayerViewModel playerViewModel2;
            Object obj;
            Episode episode;
            User user;
            Object objMo244spendPointIoAF18A;
            Object episode2;
            Throwable error;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv;
            Object nextValue$iv;
            MutableSharedFlow mutableSharedFlow;
            PlayerEvent.ShowSnackbar showSnackbar;
            BaseLogger this_$iv$iv;
            MutableStateFlow $this$update$iv2;
            Object prevValue$iv2;
            Object nextValue$iv2;
            MutableSharedFlow mutableSharedFlow2;
            PlayerEvent.ProceedEpisodeChange proceedEpisodeChange;
            EpisodeRepository episodeRepository;
            int id;
            MutableStateFlow $this$update$iv3;
            Object prevValue$iv3;
            Object nextValue$iv3;
            boolean z;
            MutableStateFlow $this$update$iv4;
            Object prevValue$iv4;
            Object nextValue$iv4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    episode2 = PlayerViewModel.this.episodeRepository.getEpisode(((PlayerUiState) PlayerViewModel.this._uiState.getValue()).getAnimeId(), this.$targetEpisode, (Continuation) this);
                    if (episode2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    episode = (Episode) episode2;
                    if (!PlayerViewModel.this.sessionManager.isPremium() && !PlayerViewModel.this.premiumEntitlement.hasValidEntitlement()) {
                        ChristmasGiftGate christmasGiftGate = PlayerViewModel.this.christmasGift;
                        z = christmasGiftGate != null && christmasGiftGate.isActive();
                        if (!z) {
                            if (episode == null) {
                                $this$update$iv4 = PlayerViewModel.this._uiState;
                                do {
                                    prevValue$iv4 = $this$update$iv4.getValue();
                                    nextValue$iv4 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv4, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                                } while (!$this$update$iv4.compareAndSet(prevValue$iv4, nextValue$iv4));
                                this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                                this.label = 3;
                                if (PlayerViewModel.this._events.emit(new PlayerEvent.ShowSnackbar("No se encontró el episodio"), (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                            this.L$0 = episode;
                            this.label = 4;
                            objMo244spendPointIoAF18A = PlayerViewModel.this.authRepository.mo244spendPointIoAF18A((Continuation) this);
                            if (objMo244spendPointIoAF18A == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = objMo244spendPointIoAF18A;
                            playerViewModel2 = PlayerViewModel.this;
                            i = this.$targetEpisode;
                            if (Result.isSuccess-impl(obj)) {
                                user = (User) obj;
                                playerViewModel2.sessionManager.updateCurrentUser(user);
                                episodeRepository = playerViewModel2.episodeRepository;
                                id = episode.getId();
                                this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                                this.L$1 = obj;
                                this.L$2$5f790d9c = playerViewModel2;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(user);
                                this.I$0 = i;
                                this.label = 5;
                                if (episodeRepository.markPointUnlocked(id, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $this$update$iv2 = playerViewModel2._uiState;
                                do {
                                    prevValue$iv2 = $this$update$iv2.getValue();
                                    nextValue$iv2 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv2, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                                } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                                mutableSharedFlow2 = playerViewModel2._events;
                                proceedEpisodeChange = new PlayerEvent.ProceedEpisodeChange(i);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                                this.L$1 = obj;
                                this.L$2$5f790d9c = playerViewModel2;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(user);
                                this.I$0 = i;
                                this.label = 6;
                                if (mutableSharedFlow2.emit(proceedEpisodeChange, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                BaseLogger baseLogger = playerViewModel2.log;
                                baseLogger.getTag();
                                this_$iv$iv = baseLogger;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                    String str = "✅ Punto gastado para ep " + i + " — avanzando";
                                }
                                playerViewModel = PlayerViewModel.this;
                                error = Result.exceptionOrNull-impl(obj);
                                if (error != null) {
                                    $this$update$iv = playerViewModel._uiState;
                                    do {
                                        prevValue$iv = $this$update$iv.getValue();
                                        nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                                    mutableSharedFlow = playerViewModel._events;
                                    showSnackbar = new PlayerEvent.ShowSnackbar(ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo desbloquear el capítulo"));
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                                    this.L$1 = obj;
                                    this.L$2$5f790d9c = playerViewModel;
                                    this.L$3 = error;
                                    this.label = 7;
                                    if (mutableSharedFlow.emit(showSnackbar, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    BaseLogger baseLogger2 = playerViewModel.log;
                                    baseLogger2.getTag();
                                    BaseLogger this_$iv$iv2 = baseLogger2;
                                    this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error);
                                }
                            } else {
                                playerViewModel = PlayerViewModel.this;
                                error = Result.exceptionOrNull-impl(obj);
                                if (error != null) {
                                    $this$update$iv = playerViewModel._uiState;
                                    do {
                                        prevValue$iv = $this$update$iv.getValue();
                                        nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                                    mutableSharedFlow = playerViewModel._events;
                                    showSnackbar = new PlayerEvent.ShowSnackbar(ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo desbloquear el capítulo"));
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                                    this.L$1 = obj;
                                    this.L$2$5f790d9c = playerViewModel;
                                    this.L$3 = error;
                                    this.label = 7;
                                    if (mutableSharedFlow.emit(showSnackbar, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    BaseLogger baseLogger3 = playerViewModel.log;
                                    baseLogger3.getTag();
                                    BaseLogger this_$iv$iv3 = baseLogger3;
                                    this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Error);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    $this$update$iv3 = PlayerViewModel.this._uiState;
                    do {
                        prevValue$iv3 = $this$update$iv3.getValue();
                        nextValue$iv3 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv3, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                    } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                    this.label = 2;
                    if (PlayerViewModel.requestEpisodeChangeTargetInternal$default$1f1cd5d4(PlayerViewModel.this, this.$targetEpisode, 0L, (Continuation) this, 2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    episode2 = $result;
                    episode = (Episode) episode2;
                    if (!PlayerViewModel.this.sessionManager.isPremium()) {
                        ChristmasGiftGate christmasGiftGate2 = PlayerViewModel.this.christmasGift;
                        if (christmasGiftGate2 != null) {
                            z = false;
                        }
                        if (!z) {
                            if (episode == null) {
                                $this$update$iv4 = PlayerViewModel.this._uiState;
                                do {
                                    prevValue$iv4 = $this$update$iv4.getValue();
                                    nextValue$iv4 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv4, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                                } while (!$this$update$iv4.compareAndSet(prevValue$iv4, nextValue$iv4));
                                this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                                this.label = 3;
                                if (PlayerViewModel.this._events.emit(new PlayerEvent.ShowSnackbar("No se encontró el episodio"), (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                            this.L$0 = episode;
                            this.label = 4;
                            objMo244spendPointIoAF18A = PlayerViewModel.this.authRepository.mo244spendPointIoAF18A((Continuation) this);
                            if (objMo244spendPointIoAF18A == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = objMo244spendPointIoAF18A;
                            playerViewModel2 = PlayerViewModel.this;
                            i = this.$targetEpisode;
                            if (Result.isSuccess-impl(obj)) {
                                user = (User) obj;
                                playerViewModel2.sessionManager.updateCurrentUser(user);
                                episodeRepository = playerViewModel2.episodeRepository;
                                id = episode.getId();
                                this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                                this.L$1 = obj;
                                this.L$2$5f790d9c = playerViewModel2;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(user);
                                this.I$0 = i;
                                this.label = 5;
                                if (episodeRepository.markPointUnlocked(id, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $this$update$iv2 = playerViewModel2._uiState;
                                do {
                                    prevValue$iv2 = $this$update$iv2.getValue();
                                    nextValue$iv2 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv2, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                                } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                                mutableSharedFlow2 = playerViewModel2._events;
                                proceedEpisodeChange = new PlayerEvent.ProceedEpisodeChange(i);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                                this.L$1 = obj;
                                this.L$2$5f790d9c = playerViewModel2;
                                this.L$3 = SpillingKt.nullOutSpilledVariable(user);
                                this.I$0 = i;
                                this.label = 6;
                                if (mutableSharedFlow2.emit(proceedEpisodeChange, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                BaseLogger baseLogger4 = playerViewModel2.log;
                                baseLogger4.getTag();
                                this_$iv$iv = baseLogger4;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                    String str2 = "✅ Punto gastado para ep " + i + " — avanzando";
                                }
                                playerViewModel = PlayerViewModel.this;
                                error = Result.exceptionOrNull-impl(obj);
                                if (error != null) {
                                    $this$update$iv = playerViewModel._uiState;
                                    do {
                                        prevValue$iv = $this$update$iv.getValue();
                                        nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                                    mutableSharedFlow = playerViewModel._events;
                                    showSnackbar = new PlayerEvent.ShowSnackbar(ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo desbloquear el capítulo"));
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                                    this.L$1 = obj;
                                    this.L$2$5f790d9c = playerViewModel;
                                    this.L$3 = error;
                                    this.label = 7;
                                    if (mutableSharedFlow.emit(showSnackbar, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    BaseLogger baseLogger5 = playerViewModel.log;
                                    baseLogger5.getTag();
                                    BaseLogger this_$iv$iv4 = baseLogger5;
                                    this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Error);
                                }
                            } else {
                                playerViewModel = PlayerViewModel.this;
                                error = Result.exceptionOrNull-impl(obj);
                                if (error != null) {
                                    $this$update$iv = playerViewModel._uiState;
                                    do {
                                        prevValue$iv = $this$update$iv.getValue();
                                        nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                                    mutableSharedFlow = playerViewModel._events;
                                    showSnackbar = new PlayerEvent.ShowSnackbar(ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo desbloquear el capítulo"));
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                                    this.L$1 = obj;
                                    this.L$2$5f790d9c = playerViewModel;
                                    this.L$3 = error;
                                    this.label = 7;
                                    if (mutableSharedFlow.emit(showSnackbar, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    BaseLogger baseLogger6 = playerViewModel.log;
                                    baseLogger6.getTag();
                                    BaseLogger this_$iv$iv5 = baseLogger6;
                                    this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Error);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    $this$update$iv3 = PlayerViewModel.this._uiState;
                    do {
                        prevValue$iv3 = $this$update$iv3.getValue();
                        nextValue$iv3 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv3, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                    } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                    this.label = 2;
                    if (PlayerViewModel.requestEpisodeChangeTargetInternal$default$1f1cd5d4(PlayerViewModel.this, this.$targetEpisode, 0L, (Continuation) this, 2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                case 3:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                case 4:
                    episode = (Episode) this.L$0;
                    ResultKt.throwOnFailure($result);
                    objMo244spendPointIoAF18A = ((Result) $result).unbox-impl();
                    obj = objMo244spendPointIoAF18A;
                    playerViewModel2 = PlayerViewModel.this;
                    i = this.$targetEpisode;
                    if (Result.isSuccess-impl(obj)) {
                        user = (User) obj;
                        playerViewModel2.sessionManager.updateCurrentUser(user);
                        episodeRepository = playerViewModel2.episodeRepository;
                        id = episode.getId();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                        this.L$1 = obj;
                        this.L$2$5f790d9c = playerViewModel2;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(user);
                        this.I$0 = i;
                        this.label = 5;
                        if (episodeRepository.markPointUnlocked(id, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $this$update$iv2 = playerViewModel2._uiState;
                        do {
                            prevValue$iv2 = $this$update$iv2.getValue();
                            nextValue$iv2 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv2, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                        } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                        mutableSharedFlow2 = playerViewModel2._events;
                        proceedEpisodeChange = new PlayerEvent.ProceedEpisodeChange(i);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                        this.L$1 = obj;
                        this.L$2$5f790d9c = playerViewModel2;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(user);
                        this.I$0 = i;
                        this.label = 6;
                        if (mutableSharedFlow2.emit(proceedEpisodeChange, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        BaseLogger baseLogger7 = playerViewModel2.log;
                        baseLogger7.getTag();
                        this_$iv$iv = baseLogger7;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            String str3 = "✅ Punto gastado para ep " + i + " — avanzando";
                        }
                        playerViewModel = PlayerViewModel.this;
                        error = Result.exceptionOrNull-impl(obj);
                        if (error != null) {
                            $this$update$iv = playerViewModel._uiState;
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                            mutableSharedFlow = playerViewModel._events;
                            showSnackbar = new PlayerEvent.ShowSnackbar(ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo desbloquear el capítulo"));
                            this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                            this.L$1 = obj;
                            this.L$2$5f790d9c = playerViewModel;
                            this.L$3 = error;
                            this.label = 7;
                            if (mutableSharedFlow.emit(showSnackbar, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            BaseLogger baseLogger8 = playerViewModel.log;
                            baseLogger8.getTag();
                            BaseLogger this_$iv$iv6 = baseLogger8;
                            this_$iv$iv6.getConfig().getMinSeverity().compareTo(Severity.Error);
                        }
                    } else {
                        playerViewModel = PlayerViewModel.this;
                        error = Result.exceptionOrNull-impl(obj);
                        if (error != null) {
                            $this$update$iv = playerViewModel._uiState;
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                            mutableSharedFlow = playerViewModel._events;
                            showSnackbar = new PlayerEvent.ShowSnackbar(ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo desbloquear el capítulo"));
                            this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                            this.L$1 = obj;
                            this.L$2$5f790d9c = playerViewModel;
                            this.L$3 = error;
                            this.label = 7;
                            if (mutableSharedFlow.emit(showSnackbar, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            BaseLogger baseLogger9 = playerViewModel.log;
                            baseLogger9.getTag();
                            BaseLogger this_$iv$iv7 = baseLogger9;
                            this_$iv$iv7.getConfig().getMinSeverity().compareTo(Severity.Error);
                        }
                    }
                    return Unit.INSTANCE;
                case 5:
                    i = this.I$0;
                    user = (User) this.L$3;
                    playerViewModel2 = this.L$2$5f790d9c;
                    obj = this.L$1;
                    episode = (Episode) this.L$0;
                    ResultKt.throwOnFailure($result);
                    $this$update$iv2 = playerViewModel2._uiState;
                    do {
                        prevValue$iv2 = $this$update$iv2.getValue();
                        nextValue$iv2 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv2, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                    } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    mutableSharedFlow2 = playerViewModel2._events;
                    proceedEpisodeChange = new PlayerEvent.ProceedEpisodeChange(i);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                    this.L$1 = obj;
                    this.L$2$5f790d9c = playerViewModel2;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(user);
                    this.I$0 = i;
                    this.label = 6;
                    if (mutableSharedFlow2.emit(proceedEpisodeChange, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    BaseLogger baseLogger10 = playerViewModel2.log;
                    baseLogger10.getTag();
                    this_$iv$iv = baseLogger10;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                        String str4 = "✅ Punto gastado para ep " + i + " — avanzando";
                    }
                    playerViewModel = PlayerViewModel.this;
                    error = Result.exceptionOrNull-impl(obj);
                    if (error != null) {
                        $this$update$iv = playerViewModel._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                        mutableSharedFlow = playerViewModel._events;
                        showSnackbar = new PlayerEvent.ShowSnackbar(ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo desbloquear el capítulo"));
                        this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                        this.L$1 = obj;
                        this.L$2$5f790d9c = playerViewModel;
                        this.L$3 = error;
                        this.label = 7;
                        if (mutableSharedFlow.emit(showSnackbar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        BaseLogger baseLogger11 = playerViewModel.log;
                        baseLogger11.getTag();
                        BaseLogger this_$iv$iv8 = baseLogger11;
                        this_$iv$iv8.getConfig().getMinSeverity().compareTo(Severity.Error);
                    }
                    return Unit.INSTANCE;
                case 6:
                    i = this.I$0;
                    playerViewModel2 = this.L$2$5f790d9c;
                    obj = this.L$1;
                    episode = (Episode) this.L$0;
                    ResultKt.throwOnFailure($result);
                    BaseLogger baseLogger12 = playerViewModel2.log;
                    baseLogger12.getTag();
                    this_$iv$iv = baseLogger12;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                        String str5 = "✅ Punto gastado para ep " + i + " — avanzando";
                    }
                    playerViewModel = PlayerViewModel.this;
                    error = Result.exceptionOrNull-impl(obj);
                    if (error != null) {
                        $this$update$iv = playerViewModel._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1073741825);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                        mutableSharedFlow = playerViewModel._events;
                        showSnackbar = new PlayerEvent.ShowSnackbar(ApiErrorPolicyKt.toUserFacingMessage(error, "No se pudo desbloquear el capítulo"));
                        this.L$0 = SpillingKt.nullOutSpilledVariable(episode);
                        this.L$1 = obj;
                        this.L$2$5f790d9c = playerViewModel;
                        this.L$3 = error;
                        this.label = 7;
                        if (mutableSharedFlow.emit(showSnackbar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        BaseLogger baseLogger13 = playerViewModel.log;
                        baseLogger13.getTag();
                        BaseLogger this_$iv$iv9 = baseLogger13;
                        this_$iv$iv9.getConfig().getMinSeverity().compareTo(Severity.Error);
                    }
                    return Unit.INSTANCE;
                case 7:
                    playerViewModel = this.L$2$5f790d9c;
                    Object obj2 = this.L$1;
                    ResultKt.throwOnFailure($result);
                    BaseLogger baseLogger14 = playerViewModel.log;
                    baseLogger14.getTag();
                    BaseLogger this_$iv$iv10 = baseLogger14;
                    this_$iv$iv10.getConfig().getMinSeverity().compareTo(Severity.Error);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static boolean getRequiresDesktopUnlock() throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[UpdateInstaller_desktopKt.getUpdatePlatform().ordinal()]) {
            case 1:
            case 2:
            case 3:
                return true;
            case 4:
            case 5:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private void loadEpisode(int animeId, int episodeNumber, String languageCode) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        loadEpisode(animeId, episodeNumber, languageCode, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadEpisode(int animeId, int episodeNumber, String languageCode, Long resumePositionMs) {
        Object prevValue$iv;
        Object nextValue$iv;
        endTemporarySpeedBoost();
        temporarySpeedOwner = null;
        this.castPlayback = new CastPlaybackState(null, null, false, null, 0L, 0L, null, null, null, null, 1023);
        this.localSeekWasRequested = false;
        this.countdownGeneration++;
        long generation = this.countdownGeneration;
        this.automaticAdvanceRequested = false;
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "loadEpisode: anime=" + animeId + ", ep=" + episodeNumber + ", lang=" + languageCode;
        }
        this.pendingServerFallback = null;
        Job job = this.offlineLanguagesJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.downloadedLanguagesJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.adBlockMonitorJob;
        if (job3 != null) {
            Job.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        Job job4 = this.extractionJob;
        if (job4 != null) {
            Job.cancel$default(job4, (CancellationException) null, 1, (Object) null);
        }
        Job job5 = this.backgroundExtractionJob;
        if (job5 != null) {
            Job.cancel$default(job5, (CancellationException) null, 1, (Object) null);
        }
        Job job6 = this.sameLanguageBackgroundExtractionJob;
        if (job6 != null) {
            Job.cancel$default(job6, (CancellationException) null, 1, (Object) null);
        }
        Job job7 = this.fallbackExtractionJob;
        if (job7 != null) {
            Job.cancel$default(job7, (CancellationException) null, 1, (Object) null);
        }
        Job job8 = this.linkRecoveryJob;
        if (job8 != null) {
            Job.cancel$default(job8, (CancellationException) null, 1, (Object) null);
        }
        this.activeSourceServer = null;
        this.hasMarkedViewed = false;
        this.platformPlayer.stop();
        Job job9 = this.countdownJob;
        if (job9 != null) {
            Job.cancel$default(job9, (CancellationException) null, 1, (Object) null);
        }
        this.countdownJob = null;
        this.countdownCancelled = false;
        cancelPendingAdOnExit();
        this.adState = AdState.IDLE;
        this.adRetryCount = 0;
        this.linkExpirationRetryCount = 0;
        this.manifestRecoveryRetryCount = 0;
        this.failedPlaybackSources.clear();
        this.prematureEofRetriedSources.clear();
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            PlayerUiState it = (PlayerUiState) prevValue$iv;
            nextValue$iv = PlayerUiState.copy$default$d738bed(it, true, "Cargando servidores...", null, null, null, CollectionsKt.emptyList(), languageCode, null, SetsKt.emptySet(), SetsKt.emptySet(), animeId, episodeNumber, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, 1876320392);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04133(languageCode, animeId, episodeNumber, generation, resumePositionMs, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$loadEpisode$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$loadEpisode$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {586, 591, 610, 614, 617, 626, 645, 677}, nl = {589, 594, 611, 617, 618, 627, 646, 680}, i = {1, 2, 3, 4, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"}, n = {"langInt", "langInt", "langInt", "langInt", "langInt", "languages", "requested", "availableCodes", "langInt", "languages", "requested", "availableCodes", "preferred", "languageCandidates", "actualLanguage", "servers", "candidate", "langInt", "languages", "requested", "availableCodes", "preferred", "languageCandidates", "actualLanguage", "servers"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$loadEpisode$3", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$loadEpisode$3\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2831:1\n71#2,2:2832\n73#2:2843\n133#2,2:2859\n135#2:2870\n133#2,2:2876\n135#2:2887\n71#2,2:2893\n73#2:2906\n31#3,9:2834\n31#3,9:2861\n31#3,9:2878\n31#3,6:2895\n39#3:2905\n230#4,5:2844\n230#4,5:2849\n230#4,5:2871\n230#4,5:2888\n1745#5:2854\n1820#5,3:2855\n1745#5:2901\n1820#5,3:2902\n777#5:2907\n873#5,2:2908\n1#6:2858\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$loadEpisode$3\n*L\n596#1:2832,2\n596#1:2843\n632#1:2859,2\n632#1:2870\n666#1:2876,2\n666#1:2887\n674#1:2893,2\n674#1:2906\n596#1:2834,9\n632#1:2861,9\n666#1:2878,9\n674#1:2895,6\n674#1:2905\n603#1:2844,5\n619#1:2849,5\n656#1:2871,5\n672#1:2888,5\n623#1:2854\n623#1:2855,3\n674#1:2901\n674#1:2902,3\n680#1:2907\n680#1:2908,2\n*E\n"})
    static final class C04133 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
        private /* synthetic */ String $languageCode;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $episodeNumber;
        private /* synthetic */ long $generation;
        private /* synthetic */ Long $resumePositionMs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04133(String $languageCode, int $animeId, int $episodeNumber, long $generation, Long $resumePositionMs, Continuation<? super C04133> continuation) {
            super(2, continuation);
            this.$languageCode = $languageCode;
            this.$animeId = $animeId;
            this.$episodeNumber = $episodeNumber;
            this.$generation = $generation;
            this.$resumePositionMs = $resumePositionMs;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04133(this.$languageCode, this.$animeId, this.$episodeNumber, this.$generation, this.$resumePositionMs, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:116:0x04bd  */
        /* JADX WARN: Code duplicated, block: B:118:0x053b  */
        /* JADX WARN: Code duplicated, block: B:123:0x05bc  */
        /* JADX WARN: Code duplicated, block: B:124:0x05c0  */
        /* JADX WARN: Code duplicated, block: B:126:0x05c4  */
        /* JADX WARN: Code duplicated, block: B:93:0x03f5 A[Catch: CancellationException -> 0x040d, Exception -> 0x0411, TryCatch #2 {CancellationException -> 0x040d, Exception -> 0x0411, blocks: (B:77:0x0365, B:84:0x03c8, B:86:0x03d1, B:93:0x03f5, B:95:0x0400, B:83:0x03c3), top: B:173:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:95:0x0400 A[Catch: CancellationException -> 0x040d, Exception -> 0x0411, TryCatch #2 {CancellationException -> 0x040d, Exception -> 0x0411, blocks: (B:77:0x0365, B:84:0x03c8, B:86:0x03d1, B:93:0x03f5, B:95:0x0400, B:83:0x03c3), top: B:173:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:96:0x0406  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v157 */
        /* JADX WARN: Type inference failed for: r0v168 */
        /* JADX WARN: Type inference failed for: r0v2, types: [int] */
        /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v267 */
        /* JADX WARN: Type inference failed for: r0v268, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v269 */
        /* JADX WARN: Type inference failed for: r0v275 */
        /* JADX WARN: Type inference failed for: r0v310 */
        /* JADX WARN: Type inference failed for: r0v401 */
        /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r41v0 */
        /* JADX WARN: Type inference failed for: r41v1 */
        /* JADX WARN: Type inference failed for: r41v2 */
        /* JADX WARN: Type inference failed for: r41v3, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r41v4 */
        /* JADX WARN: Type inference failed for: r41v5 */
        /* JADX WARN: Type inference failed for: r41v6 */
        /* JADX WARN: Type inference failed for: r41v7 */
        /* JADX WARN: Type inference failed for: r42v0 */
        /* JADX WARN: Type inference failed for: r42v5 */
        /* JADX WARN: Type inference failed for: r42v8 */
        /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object] */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r36) {
            /*
                Method dump skipped, instruction units count: 2283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel.C04133.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object validateOnlineAdNetwork(int i, int i2, String str, long j, Long l, Continuation<? super Boolean> continuation) {
        C04351 c04351;
        Object prevValue$iv;
        Object nextValue$iv;
        if (continuation instanceof C04351) {
            C04351 c04352 = (C04351) continuation;
            c04351 = c04352;
            if ((c04352.label & Integer.MIN_VALUE) != 0) {
                c04351.label -= Integer.MIN_VALUE;
            } else {
                c04351 = new C04351(continuation);
            }
        } else {
            c04351 = new C04351(continuation);
        }
        Object $result = c04351.result;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04351.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                return Boxing.boxBoolean(true);
            case 1:
                long generation = c04351.J$0;
                int episodeNumber = c04351.I$1;
                int animeId = c04351.I$0;
                Long resumePositionMs = (Long) c04351.L$1;
                String languageCode = (String) c04351.L$0;
                ResultKt.throwOnFailure($result);
                boolean initiallyBlocked = ((Boolean) $result).booleanValue();
                if (generation != this.countdownGeneration) {
                    return Boxing.boxBoolean(false);
                }
                if (isExemptFromEpisodeAds()) {
                    return Boxing.boxBoolean(true);
                }
                if (initiallyBlocked) {
                    MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
                    do {
                        prevValue$iv = mutableStateFlow.getValue();
                        nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, true, null, false, false, -268435458);
                    } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                }
                this.adBlockMonitorJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04363(generation, initiallyBlocked, animeId, episodeNumber, languageCode, resumePositionMs, null), 3, (Object) null);
                return Boxing.boxBoolean(!initiallyBlocked);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$validateOnlineAdNetwork$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$validateOnlineAdNetwork$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {703}, nl = {724}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$validateOnlineAdNetwork$3", v = 2)
    static final class C04363 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ long $generation;
        private /* synthetic */ boolean $initiallyBlocked;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $episodeNumber;
        private /* synthetic */ String $languageCode;
        private /* synthetic */ Long $resumePositionMs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04363(long $generation, boolean $initiallyBlocked, int $animeId, int $episodeNumber, String $languageCode, Long $resumePositionMs, Continuation<? super C04363> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.$initiallyBlocked = $initiallyBlocked;
            this.$animeId = $animeId;
            this.$episodeNumber = $episodeNumber;
            this.$languageCode = $languageCode;
            this.$resumePositionMs = $resumePositionMs;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04363(this.$generation, this.$initiallyBlocked, this.$animeId, this.$episodeNumber, this.$languageCode, this.$resumePositionMs, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    PlayerViewModel playerViewModel = PlayerViewModel.this;
                    long j = this.$generation;
                    this.label = 1;
                    if (AdNetworkPollingKt.pollAdNetwork(() -> {
                        return invokeSuspend$lambda$0(r0, r1);
                    }, new AnonymousClass2(PlayerViewModel.this, null), new C00533(PlayerViewModel.this, this.$initiallyBlocked, this.$generation, this.$animeId, this.$episodeNumber, this.$languageCode, this.$resumePositionMs, null), (Continuation) this) == coroutine_suspended) {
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

        private static final boolean invokeSuspend$lambda$0(PlayerViewModel this$0, long $generation) {
            PlayerUiState state = (PlayerUiState) this$0._uiState.getValue();
            if ($generation != this$0.countdownGeneration || state.isOfflineMode()) {
                return false;
            }
            if (state.isAdBlockerDetected()) {
                return true;
            }
            return (this$0.adState == AdState.DONE || this$0.isExemptFromEpisodeAds()) ? false : true;
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$validateOnlineAdNetwork$3$2, reason: invalid class name */
        /* JADX INFO: compiled from: PlayerViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$validateOnlineAdNetwork$3$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""})
        @DebugMetadata(f = "PlayerViewModel.kt", l = {710}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$validateOnlineAdNetwork$3$2", v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            private int label;
            private /* synthetic */ PlayerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(PlayerViewModel $receiver, Continuation<? super AnonymousClass2> continuation) {
                super(1, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            private Object invoke(Continuation<? super Boolean> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:16:0x005e  */
            public final Object invokeSuspend(Object $result) {
                Object objBoxBoolean;
                boolean z;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        if (this.this$0.isExemptFromEpisodeAds()) {
                            z = false;
                        } else {
                            this.label = 1;
                            objBoxBoolean = Boxing.boxBoolean(false);
                            if (objBoxBoolean == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (((Boolean) objBoxBoolean).booleanValue() || this.this$0.isExemptFromEpisodeAds()) {
                                z = false;
                            } else {
                                z = true;
                            }
                        }
                        return Boxing.boxBoolean(z);
                    case 1:
                        ResultKt.throwOnFailure($result);
                        objBoxBoolean = $result;
                        if (((Boolean) objBoxBoolean).booleanValue()) {
                            z = false;
                        } else {
                            z = false;
                        }
                        return Boxing.boxBoolean(z);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return create((Continuation) p1).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$validateOnlineAdNetwork$3$3, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PlayerViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$validateOnlineAdNetwork$3$3.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "blocked"})
        @DebugMetadata(f = "PlayerViewModel.kt", l = {716}, nl = {717}, i = {0}, s = {"Z$0"}, n = {"blocked"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$validateOnlineAdNetwork$3$3", v = 2)
        @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$validateOnlineAdNetwork$3$3\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,2831:1\n230#2,5:2832\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$validateOnlineAdNetwork$3$3\n*L\n712#1:2832,5\n*E\n"})
        static final class C00533 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            private int label;
            private /* synthetic */ boolean Z$0;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ boolean $initiallyBlocked;
            private /* synthetic */ long $generation;
            private /* synthetic */ int $animeId;
            private /* synthetic */ int $episodeNumber;
            private /* synthetic */ String $languageCode;
            private /* synthetic */ Long $resumePositionMs;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00533(PlayerViewModel $receiver, boolean $initiallyBlocked, long $generation, int $animeId, int $episodeNumber, String $languageCode, Long $resumePositionMs, Continuation<? super C00533> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
                this.$initiallyBlocked = $initiallyBlocked;
                this.$generation = $generation;
                this.$animeId = $animeId;
                this.$episodeNumber = $episodeNumber;
                this.$languageCode = $languageCode;
                this.$resumePositionMs = $resumePositionMs;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00533 = new C00533(this.this$0, this.$initiallyBlocked, this.$generation, this.$animeId, this.$episodeNumber, this.$languageCode, this.$resumePositionMs, continuation);
                c00533.Z$0 = ((Boolean) value).booleanValue();
                return c00533;
            }

            private Object invoke(boolean p1, Continuation<? super Boolean> continuation) {
                return create(Boolean.valueOf(p1), continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object prevValue$iv;
                Object nextValue$iv;
                boolean blocked = this.Z$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        MutableStateFlow $this$update$iv = this.this$0._uiState;
                        do {
                            prevValue$iv = $this$update$iv.getValue();
                            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, blocked, null, false, false, -268435457);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                        if (blocked && ((PlaybackState) this.this$0.platformPlayer.getState().getValue()).isPlaying()) {
                            this.this$0.platformPlayer.pause();
                        }
                        if (this.$initiallyBlocked && !blocked) {
                            this.Z$0 = blocked;
                            this.label = 1;
                            if (DelayKt.delay(1500L, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            return Boxing.boxBoolean(true);
                        }
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (this.$generation == this.this$0.countdownGeneration) {
                    this.this$0.loadEpisode(this.$animeId, this.$episodeNumber, this.$languageCode, this.$resumePositionMs);
                }
                return Boxing.boxBoolean(false);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create(Boolean.valueOf(((Boolean) p1).booleanValue()), (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeDownloadedLanguages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeDownloadedLanguages$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {739}, nl = {747}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeDownloadedLanguages$1", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeDownloadedLanguages$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,2831:1\n49#2:2832\n51#2:2836\n45#3:2833\n49#3:2835\n105#4:2834\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeDownloadedLanguages$1\n*L\n735#1:2832\n735#1:2836\n735#1:2833\n735#1:2835\n735#1:2834\n*E\n"})
    static final class C04171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $episodeNumber;
        private /* synthetic */ long $generation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04171(int $animeId, int $episodeNumber, long $generation, Continuation<? super C04171> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
            this.$episodeNumber = $episodeNumber;
            this.$generation = $generation;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04171(this.$animeId, this.$episodeNumber, this.$generation, continuation);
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
                    if (FlowKt.collectLatest(FlowKt.distinctUntilChanged(new PlayerViewModel$observeDownloadedLanguages$1$invokeSuspend$$inlined$map$1(PlayerViewModel.this.downloadRepository.getDownloadsByAnime(this.$animeId), this.$episodeNumber)), new AnonymousClass2(this.$generation, PlayerViewModel.this, this.$animeId, this.$episodeNumber, null), (Continuation) this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeDownloadedLanguages$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: PlayerViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeDownloadedLanguages$1$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "downloads", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;"})
        @DebugMetadata(f = "PlayerViewModel.kt", l = {741}, nl = {2837}, i = {0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$3", "L$4", "L$6", "I$2"}, n = {"downloads", "$this$filter$iv", "$this$filterTo$iv$iv", "destination$iv$iv", "element$iv$iv", "it"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeDownloadedLanguages$1$2", v = 2)
        @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeDownloadedLanguages$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,2831:1\n1745#2:2832\n1820#2,3:2833\n777#2:2836\n873#2,2:2837\n1745#2:2839\n1820#2,3:2840\n230#3,5:2843\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeDownloadedLanguages$1$2\n*L\n740#1:2832\n740#1:2833,3\n740#1:2836\n740#1:2837,2\n742#1:2839\n742#1:2840,3\n744#1:2843,5\n*E\n"})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<List<? extends DownloadedEpisode>, Continuation<? super Unit>, Object> {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(long $generation, PlayerViewModel $receiver, int $animeId, int $episodeNumber, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$generation = $generation;
                this.this$0 = $receiver;
                this.$animeId = $animeId;
                this.$episodeNumber = $episodeNumber;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$generation, this.this$0, this.$animeId, this.$episodeNumber, continuation);
                anonymousClass2.L$0 = value;
                return anonymousClass2;
            }

            private Object invoke(List<DownloadedEpisode> list, Continuation<? super Unit> continuation) {
                return create(list, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x00c0  */
            /* JADX WARN: Code duplicated, block: B:13:0x012e  */
            /* JADX WARN: Code duplicated, block: B:17:0x017c  */
            /* JADX WARN: Code duplicated, block: B:18:0x0180  */
            /* JADX WARN: Code duplicated, block: B:20:0x0184  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0184 -> B:9:0x00b6). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r36) {
                /*
                    Method dump skipped, instruction units count: 603
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel.C04171.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((List) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void observeDownloadedLanguages(int animeId, int episodeNumber, long generation) {
        this.downloadedLanguagesJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04171(animeId, episodeNumber, generation, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:22:0x011e  */
    /* JADX WARN: Code duplicated, block: B:24:0x012d  */
    /* JADX WARN: Code duplicated, block: B:27:0x013a  */
    /* JADX WARN: Code duplicated, block: B:29:0x013e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0143  */
    /* JADX WARN: Code duplicated, block: B:31:0x0147  */
    /* JADX WARN: Code duplicated, block: B:34:0x014f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0160  */
    /* JADX WARN: Code duplicated, block: B:38:0x016a  */
    /* JADX WARN: Code duplicated, block: B:40:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:44:0x0201  */
    /* JADX WARN: Code duplicated, block: B:47:0x0251  */
    /* JADX WARN: Code duplicated, block: B:52:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:57:0x0337  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v139 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r42v0 */
    /* JADX WARN: Type inference failed for: r42v1 */
    /* JADX WARN: Type inference failed for: r42v12 */
    /* JADX WARN: Type inference failed for: r42v13 */
    /* JADX WARN: Type inference failed for: r42v14 */
    /* JADX WARN: Type inference failed for: r42v15 */
    /* JADX WARN: Type inference failed for: r42v16 */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r42v3 */
    /* JADX WARN: Type inference failed for: r42v4 */
    /* JADX WARN: Type inference failed for: r42v5 */
    /* JADX WARN: Type inference failed for: r42v6 */
    /* JADX WARN: Type inference failed for: r43v0 */
    /* JADX WARN: Type inference failed for: r43v1 */
    /* JADX WARN: Type inference failed for: r43v2 */
    /* JADX WARN: Type inference failed for: r43v3 */
    /* JADX WARN: Type inference failed for: r43v7 */
    /* JADX WARN: Type inference failed for: r43v8 */
    public final Object loadEpisodeMetadata(int i, int i2, long j, Continuation<? super Boolean> continuation) {
        C04141 c04141;
        ?? r43;
        ?? r42;
        Episode episode;
        Episode episode2;
        Anime anime;
        Object previousEpisode;
        ?? r44;
        ?? r45;
        Object nextEpisode;
        ?? r46;
        Object objIsPointUnlocked$7899b44e;
        Object episode3;
        Object objFirst;
        Object value;
        PlayerUiState playerUiState;
        String str;
        String str2;
        int id;
        boolean z;
        Episode episode4;
        ?? r47;
        boolean zBooleanValue;
        Episode episode5;
        Episode episode6;
        boolean zIsAdRewarded;
        boolean z2;
        boolean z3;
        if (continuation instanceof C04141) {
            C04141 c04142 = (C04141) continuation;
            c04141 = c04142;
            if ((c04142.label & Integer.MIN_VALUE) != 0) {
                c04141.label -= Integer.MIN_VALUE;
            } else {
                c04141 = new C04141(continuation);
            }
        } else {
            c04141 = new C04141(continuation);
        }
        Object obj = c04141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04141.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Flow<Anime> animeById = this.animeRepository.getAnimeById(i);
                C04141 c04143 = c04141;
                c04143.I$0 = i;
                c04141.I$1 = i2;
                c04141.J$0 = j;
                c04141.label = 1;
                objFirst = FlowKt.first(animeById, c04143);
                if (objFirst == coroutine_suspended) {
                    return coroutine_suspended;
                }
                anime = (Anime) objFirst;
                C04141 c04144 = c04141;
                c04144.L$0$5f790d9c = anime;
                c04141.I$0 = i;
                c04141.I$1 = i2;
                c04141.J$0 = j;
                c04141.label = 2;
                episode3 = this.episodeRepository.getEpisode(i, i2, c04144);
                if (episode3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                episode5 = (Episode) episode3;
                if (episode5 != null) {
                    if (episode5.getAnimeId() == i || episode5.getNumber() != i2) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        episode6 = episode5;
                    } else {
                        episode6 = null;
                    }
                } else {
                    episode6 = null;
                }
                episode2 = episode6;
                if (episode6 != null) {
                    zIsAdRewarded = this.episodeAdGateManager.isAdRewarded(episode6.getId());
                } else {
                    zIsAdRewarded = false;
                }
                z2 = zIsAdRewarded;
                if (episode2 != null) {
                    EpisodeRepository episodeRepository = this.episodeRepository;
                    int id2 = episode2.getId();
                    C04141 c04145 = c04141;
                    c04145.L$0$5f790d9c = anime;
                    c04141.L$1$5f790d9c = episode2;
                    c04141.L$2 = SpillingKt.nullOutSpilledVariable(episode2);
                    c04141.I$0 = i;
                    c04141.I$1 = i2;
                    c04141.J$0 = j;
                    c04141.I$2 = z2 ? 1 : 0;
                    c04141.label = 3;
                    objIsPointUnlocked$7899b44e = episodeRepository.isPointUnlocked$7899b44e(id2, c04145);
                    r46 = z2;
                    if (objIsPointUnlocked$7899b44e == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objIsPointUnlocked$7899b44e).booleanValue();
                    r47 = r46;
                } else {
                    zBooleanValue = false;
                    r47 = z2;
                }
                boolean z4 = zBooleanValue;
                C04141 c04146 = c04141;
                c04146.L$0$5f790d9c = anime;
                c04141.L$1$5f790d9c = episode2;
                c04141.L$2 = null;
                c04141.I$0 = i;
                c04141.I$1 = i2;
                c04141.J$0 = j;
                c04141.I$2 = r47 == true ? 1 : 0 ? 1 : 0;
                c04141.I$3 = z4 ? 1 : 0;
                c04141.label = 4;
                nextEpisode = this.episodeRepository.getNextEpisode(i, i2, c04146);
                r45 = r47;
                r44 = z4;
                if (nextEpisode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                episode = (Episode) nextEpisode;
                C04141 c04147 = c04141;
                c04147.L$0$5f790d9c = anime;
                c04141.L$1$5f790d9c = episode2;
                c04141.L$2 = episode;
                c04141.I$0 = i;
                c04141.I$1 = i2;
                c04141.J$0 = j;
                c04141.I$2 = r45 == true ? 1 : 0 ? 1 : 0;
                c04141.I$3 = r44 == true ? 1 : 0 ? 1 : 0;
                c04141.label = 5;
                previousEpisode = this.episodeRepository.getPreviousEpisode(i, i2, c04147);
                r42 = r45;
                r43 = r44;
                if (previousEpisode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Episode episode7 = (Episode) previousEpisode;
                if (j == this.countdownGeneration || ((PlayerUiState) this._uiState.getValue()).getAnimeId() != i || ((PlayerUiState) this._uiState.getValue()).getEpisodeNumber() != i2) {
                    return Boxing.boxBoolean(false);
                }
                MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                    playerUiState = (PlayerUiState) value;
                    Anime anime2 = anime;
                    String name = anime2 != null ? anime2.getName() : null;
                    if (name == null) {
                        name = "";
                    }
                    str = name;
                    Anime anime3 = anime;
                    String poster = anime3 != null ? anime3.getPoster() : null;
                    if (poster == null) {
                        poster = "";
                    }
                    str2 = poster;
                    Episode episode8 = episode2;
                    id = episode8 != null ? episode8.getId() : 0;
                    Episode episode9 = episode2;
                    boolean z5 = episode9 != null && episode9.getAdRewarded();
                    z = z5 || r42 != 0;
                    episode4 = episode;
                } while (!mutableStateFlow.compareAndSet(value, PlayerUiState.copy$default$d738bed(playerUiState, false, null, null, null, null, null, null, null, null, null, 0, 0, id, str, str2, episode4 != null ? Boxing.boxInt(episode4.getNumber()) : null, episode7 != null ? Boxing.boxInt(episode7.getNumber()) : null, null, false, null, null, null, 0.0f, false, false, false, z, r43 != 0, false, null, false, false, -201453569)));
                return Boxing.boxBoolean(true);
            case 1:
                j = c04141.J$0;
                i2 = c04141.I$1;
                i = c04141.I$0;
                ResultKt.throwOnFailure(obj);
                objFirst = obj;
                anime = (Anime) objFirst;
                C04141 c04148 = c04141;
                c04148.L$0$5f790d9c = anime;
                c04141.I$0 = i;
                c04141.I$1 = i2;
                c04141.J$0 = j;
                c04141.label = 2;
                episode3 = this.episodeRepository.getEpisode(i, i2, c04148);
                if (episode3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                episode5 = (Episode) episode3;
                if (episode5 != null) {
                    if (episode5.getAnimeId() == i) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        episode6 = episode5;
                    } else {
                        episode6 = null;
                    }
                } else {
                    episode6 = null;
                }
                episode2 = episode6;
                if (episode6 != null) {
                    zIsAdRewarded = this.episodeAdGateManager.isAdRewarded(episode6.getId());
                } else {
                    zIsAdRewarded = false;
                }
                z2 = zIsAdRewarded;
                if (episode2 != null) {
                    EpisodeRepository episodeRepository2 = this.episodeRepository;
                    int id3 = episode2.getId();
                    C04141 c04149 = c04141;
                    c04149.L$0$5f790d9c = anime;
                    c04141.L$1$5f790d9c = episode2;
                    c04141.L$2 = SpillingKt.nullOutSpilledVariable(episode2);
                    c04141.I$0 = i;
                    c04141.I$1 = i2;
                    c04141.J$0 = j;
                    c04141.I$2 = z2 ? 1 : 0;
                    c04141.label = 3;
                    objIsPointUnlocked$7899b44e = episodeRepository2.isPointUnlocked$7899b44e(id3, c04149);
                    r46 = z2;
                    if (objIsPointUnlocked$7899b44e == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objIsPointUnlocked$7899b44e).booleanValue();
                    r47 = r46;
                } else {
                    zBooleanValue = false;
                    r47 = z2;
                }
                boolean z6 = zBooleanValue;
                C04141 c041410 = c04141;
                c041410.L$0$5f790d9c = anime;
                c04141.L$1$5f790d9c = episode2;
                c04141.L$2 = null;
                c04141.I$0 = i;
                c04141.I$1 = i2;
                c04141.J$0 = j;
                c04141.I$2 = r47 == true ? 1 : 0 ? 1 : 0;
                c04141.I$3 = z6 ? 1 : 0;
                c04141.label = 4;
                nextEpisode = this.episodeRepository.getNextEpisode(i, i2, c041410);
                r45 = r47;
                r44 = z6;
                if (nextEpisode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                episode = (Episode) nextEpisode;
                C04141 c041411 = c04141;
                c041411.L$0$5f790d9c = anime;
                c04141.L$1$5f790d9c = episode2;
                c04141.L$2 = episode;
                c04141.I$0 = i;
                c04141.I$1 = i2;
                c04141.J$0 = j;
                c04141.I$2 = r45 == true ? 1 : 0 ? 1 : 0;
                c04141.I$3 = r44 == true ? 1 : 0 ? 1 : 0;
                c04141.label = 5;
                previousEpisode = this.episodeRepository.getPreviousEpisode(i, i2, c041411);
                r42 = r45;
                r43 = r44;
                if (previousEpisode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Episode episode10 = (Episode) previousEpisode;
                if (j == this.countdownGeneration) {
                    break;
                }
                return Boxing.boxBoolean(false);
            case 2:
                j = c04141.J$0;
                i2 = c04141.I$1;
                i = c04141.I$0;
                anime = c04141.L$0$5f790d9c;
                ResultKt.throwOnFailure(obj);
                episode3 = obj;
                episode5 = (Episode) episode3;
                if (episode5 != null) {
                    if (episode5.getAnimeId() == i) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        episode6 = episode5;
                    } else {
                        episode6 = null;
                    }
                } else {
                    episode6 = null;
                }
                episode2 = episode6;
                if (episode6 != null) {
                    zIsAdRewarded = this.episodeAdGateManager.isAdRewarded(episode6.getId());
                } else {
                    zIsAdRewarded = false;
                }
                z2 = zIsAdRewarded;
                if (episode2 != null) {
                    EpisodeRepository episodeRepository3 = this.episodeRepository;
                    int id4 = episode2.getId();
                    C04141 c041412 = c04141;
                    c041412.L$0$5f790d9c = anime;
                    c04141.L$1$5f790d9c = episode2;
                    c04141.L$2 = SpillingKt.nullOutSpilledVariable(episode2);
                    c04141.I$0 = i;
                    c04141.I$1 = i2;
                    c04141.J$0 = j;
                    c04141.I$2 = z2 ? 1 : 0;
                    c04141.label = 3;
                    objIsPointUnlocked$7899b44e = episodeRepository3.isPointUnlocked$7899b44e(id4, c041412);
                    r46 = z2;
                    if (objIsPointUnlocked$7899b44e == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objIsPointUnlocked$7899b44e).booleanValue();
                    r47 = r46;
                } else {
                    zBooleanValue = false;
                    r47 = z2;
                }
                boolean z7 = zBooleanValue;
                C04141 c041413 = c04141;
                c041413.L$0$5f790d9c = anime;
                c04141.L$1$5f790d9c = episode2;
                c04141.L$2 = null;
                c04141.I$0 = i;
                c04141.I$1 = i2;
                c04141.J$0 = j;
                c04141.I$2 = r47 == true ? 1 : 0 ? 1 : 0;
                c04141.I$3 = z7 ? 1 : 0;
                c04141.label = 4;
                nextEpisode = this.episodeRepository.getNextEpisode(i, i2, c041413);
                r45 = r47;
                r44 = z7;
                if (nextEpisode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                episode = (Episode) nextEpisode;
                C04141 c041414 = c04141;
                c041414.L$0$5f790d9c = anime;
                c04141.L$1$5f790d9c = episode2;
                c04141.L$2 = episode;
                c04141.I$0 = i;
                c04141.I$1 = i2;
                c04141.J$0 = j;
                c04141.I$2 = r45 == true ? 1 : 0 ? 1 : 0;
                c04141.I$3 = r44 == true ? 1 : 0 ? 1 : 0;
                c04141.label = 5;
                previousEpisode = this.episodeRepository.getPreviousEpisode(i, i2, c041414);
                r42 = r45;
                r43 = r44;
                if (previousEpisode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Episode episode11 = (Episode) previousEpisode;
                if (j == this.countdownGeneration) {
                    break;
                }
                return Boxing.boxBoolean(false);
            case 3:
                r46 = c04141.I$2;
                j = c04141.J$0;
                i2 = c04141.I$1;
                i = c04141.I$0;
                episode2 = c04141.L$1$5f790d9c;
                anime = c04141.L$0$5f790d9c;
                ResultKt.throwOnFailure(obj);
                objIsPointUnlocked$7899b44e = obj;
                zBooleanValue = ((Boolean) objIsPointUnlocked$7899b44e).booleanValue();
                r47 = r46;
                boolean z8 = zBooleanValue;
                C04141 c041415 = c04141;
                c041415.L$0$5f790d9c = anime;
                c04141.L$1$5f790d9c = episode2;
                c04141.L$2 = null;
                c04141.I$0 = i;
                c04141.I$1 = i2;
                c04141.J$0 = j;
                c04141.I$2 = r47 == true ? 1 : 0 ? 1 : 0;
                c04141.I$3 = z8 ? 1 : 0;
                c04141.label = 4;
                nextEpisode = this.episodeRepository.getNextEpisode(i, i2, c041415);
                r45 = r47;
                r44 = z8;
                if (nextEpisode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                episode = (Episode) nextEpisode;
                C04141 c041416 = c04141;
                c041416.L$0$5f790d9c = anime;
                c04141.L$1$5f790d9c = episode2;
                c04141.L$2 = episode;
                c04141.I$0 = i;
                c04141.I$1 = i2;
                c04141.J$0 = j;
                c04141.I$2 = r45 == true ? 1 : 0 ? 1 : 0;
                c04141.I$3 = r44 == true ? 1 : 0 ? 1 : 0;
                c04141.label = 5;
                previousEpisode = this.episodeRepository.getPreviousEpisode(i, i2, c041416);
                r42 = r45;
                r43 = r44;
                if (previousEpisode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Episode episode12 = (Episode) previousEpisode;
                if (j == this.countdownGeneration) {
                    break;
                }
                return Boxing.boxBoolean(false);
            case 4:
                r44 = c04141.I$3;
                r45 = c04141.I$2;
                j = c04141.J$0;
                i2 = c04141.I$1;
                i = c04141.I$0;
                episode2 = c04141.L$1$5f790d9c;
                anime = c04141.L$0$5f790d9c;
                ResultKt.throwOnFailure(obj);
                nextEpisode = obj;
                episode = (Episode) nextEpisode;
                C04141 c041417 = c04141;
                c041417.L$0$5f790d9c = anime;
                c04141.L$1$5f790d9c = episode2;
                c04141.L$2 = episode;
                c04141.I$0 = i;
                c04141.I$1 = i2;
                c04141.J$0 = j;
                c04141.I$2 = r45 == true ? 1 : 0 ? 1 : 0;
                c04141.I$3 = r44 == true ? 1 : 0 ? 1 : 0;
                c04141.label = 5;
                previousEpisode = this.episodeRepository.getPreviousEpisode(i, i2, c041417);
                r42 = r45;
                r43 = r44;
                if (previousEpisode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Episode episode13 = (Episode) previousEpisode;
                if (j == this.countdownGeneration) {
                    break;
                }
                return Boxing.boxBoolean(false);
            case 5:
                r43 = c04141.I$3;
                r42 = c04141.I$2;
                j = c04141.J$0;
                i2 = c04141.I$1;
                i = c04141.I$0;
                episode = (Episode) c04141.L$2;
                episode2 = c04141.L$1$5f790d9c;
                anime = c04141.L$0$5f790d9c;
                ResultKt.throwOnFailure(obj);
                previousEpisode = obj;
                Episode episode14 = (Episode) previousEpisode;
                if (j == this.countdownGeneration) {
                    break;
                }
                return Boxing.boxBoolean(false);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadOfflineEpisode(int animeId, int episodeNumber, String languageCode, String localPath, Long resumePositionMs) {
        Object prevValue$iv;
        Object nextValue$iv;
        if (localPath.length() == 0) {
            return;
        }
        endTemporarySpeedBoost();
        temporarySpeedOwner = null;
        this.castPlayback = new CastPlaybackState(null, null, false, null, 0L, 0L, null, null, null, null, 1023);
        this.localSeekWasRequested = false;
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "loadOfflineEpisode: anime=" + animeId + ", ep=" + episodeNumber + ", path=" + localPath;
        }
        this.countdownGeneration++;
        long generation = this.countdownGeneration;
        this.automaticAdvanceRequested = false;
        this.hasMarkedViewed = false;
        this.pendingServerFallback = null;
        Job job = this.offlineLanguagesJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.downloadedLanguagesJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.adBlockMonitorJob;
        if (job3 != null) {
            Job.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        cancelPendingAdOnExit();
        Job job4 = this.extractionJob;
        if (job4 != null) {
            Job.cancel$default(job4, (CancellationException) null, 1, (Object) null);
        }
        Job job5 = this.backgroundExtractionJob;
        if (job5 != null) {
            Job.cancel$default(job5, (CancellationException) null, 1, (Object) null);
        }
        Job job6 = this.sameLanguageBackgroundExtractionJob;
        if (job6 != null) {
            Job.cancel$default(job6, (CancellationException) null, 1, (Object) null);
        }
        Job job7 = this.fallbackExtractionJob;
        if (job7 != null) {
            Job.cancel$default(job7, (CancellationException) null, 1, (Object) null);
        }
        Job job8 = this.linkRecoveryJob;
        if (job8 != null) {
            Job.cancel$default(job8, (CancellationException) null, 1, (Object) null);
        }
        this.platformPlayer.stop();
        Job job9 = this.countdownJob;
        if (job9 != null) {
            Job.cancel$default(job9, (CancellationException) null, 1, (Object) null);
        }
        this.countdownJob = null;
        this.countdownCancelled = false;
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            PlayerUiState it = (PlayerUiState) prevValue$iv;
            nextValue$iv = PlayerUiState.copy$default$d738bed(it, true, "Cargando episodio offline...", null, null, null, CollectionsKt.emptyList(), languageCode, null, SetsKt.emptySet(), SetsKt.emptySet(), animeId, episodeNumber, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, true, 1876320392);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04153(generation, animeId, episodeNumber, languageCode, resumePositionMs, localPath, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$loadOfflineEpisode$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$loadOfflineEpisode$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {842, 849, 852, 855}, nl = {843, 851, 2833, 856}, i = {2, 2, 2, 2, 2, 3, 3}, s = {"L$0", "L$2", "L$3", "L$5", "I$2", "L$0", "L$1"}, n = {"$this$filter$iv", "$this$filterTo$iv$iv", "destination$iv$iv", "element$iv$iv", "codeInt", "otherDownloads", "downloadedLanguages"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$loadOfflineEpisode$3", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$loadOfflineEpisode$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 Logger.kt\nco/touchlab/kermit/Logger\n+ 5 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,2831:1\n777#2:2832\n873#2,2:2833\n1745#2:2835\n1820#2,3:2836\n230#3,5:2839\n71#4,2:2844\n73#4:2855\n31#5,9:2846\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$loadOfflineEpisode$3\n*L\n851#1:2832\n851#1:2833,2\n853#1:2835\n853#1:2836,3\n863#1:2839,5\n883#1:2844,2\n883#1:2855\n883#1:2846,9\n*E\n"})
    static final class C04153 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
        private /* synthetic */ long $generation;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $episodeNumber;
        private /* synthetic */ String $languageCode;
        private /* synthetic */ Long $resumePositionMs;
        private /* synthetic */ String $localPath;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04153(long $generation, int $animeId, int $episodeNumber, String $languageCode, Long $resumePositionMs, String $localPath, Continuation<? super C04153> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.$animeId = $animeId;
            this.$episodeNumber = $episodeNumber;
            this.$languageCode = $languageCode;
            this.$resumePositionMs = $resumePositionMs;
            this.$localPath = $localPath;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04153(this.$generation, this.$animeId, this.$episodeNumber, this.$languageCode, this.$resumePositionMs, this.$localPath, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$loadOfflineEpisode$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: PlayerViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$loadOfflineEpisode$3$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/darkdeveloper/kawaiianimes/data/session/SessionState;"})
        @DebugMetadata(f = "PlayerViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$loadOfflineEpisode$3$1", v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<SessionState, Continuation<? super Boolean>, Object> {
            private int label;
            private /* synthetic */ Object L$0;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = value;
                return anonymousClass1;
            }

            private Object invoke(SessionState p1, Continuation<? super Boolean> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                SessionState it = (SessionState) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                return Boxing.boxBoolean(!(it instanceof SessionState.Loading));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((SessionState) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0117  */
        /* JADX WARN: Code duplicated, block: B:31:0x017e  */
        /* JADX WARN: Code duplicated, block: B:35:0x01cb  */
        /* JADX WARN: Code duplicated, block: B:36:0x01cf  */
        /* JADX WARN: Code duplicated, block: B:38:0x01d3  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x01d3 -> B:27:0x010d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r36) {
            /*
                Method dump skipped, instruction units count: 981
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel.C04153.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void stopUnauthorizedDownload() {
        Object prevValue$iv;
        Object nextValue$iv;
        this.countdownGeneration++;
        Job job = this.countdownJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.offlineLanguagesJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.platformPlayer.stop();
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            PlayerUiState it = (PlayerUiState) prevValue$iv;
            nextValue$iv = PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, CollectionsKt.emptyList(), null, SetsKt.emptySet(), 0, 0, 0, null, null, null, null, null, false, PlayerError.OfflineVipRequired.INSTANCE, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -2622102);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeLanguagesFromDownload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeLanguagesFromDownload$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {919}, nl = {939}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeLanguagesFromDownload$1", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeLanguagesFromDownload$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,2831:1\n49#2:2832\n51#2:2836\n45#3:2833\n49#3:2835\n105#4:2834\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeLanguagesFromDownload$1\n*L\n915#1:2832\n915#1:2836\n915#1:2833\n915#1:2835\n915#1:2834\n*E\n"})
    static final class C04191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $episodeNumber;
        private /* synthetic */ long $generation;
        private /* synthetic */ Set<String> $downloadedLanguages;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04191(int $animeId, int $episodeNumber, long $generation, Set<String> set, Continuation<? super C04191> continuation) {
            super(2, continuation);
            this.$animeId = $animeId;
            this.$episodeNumber = $episodeNumber;
            this.$generation = $generation;
            this.$downloadedLanguages = set;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04191(this.$animeId, this.$episodeNumber, this.$generation, this.$downloadedLanguages, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow $this$unsafeTransform$iv$iv = PlayerViewModel.this.networkMonitor.getState();
                    this.label = 1;
                    if (FlowKt.collectLatest(FlowKt.distinctUntilChanged(FlowKt.combine(FlowKt.distinctUntilChanged(new PlayerViewModel$observeLanguagesFromDownload$1$invokeSuspend$$inlined$map$1($this$unsafeTransform$iv$iv)), PlayerViewModel.this.premiumEntitlement.isPremium(), new AnonymousClass2(PlayerViewModel.this, null))), new AnonymousClass3(PlayerViewModel.this, this.$animeId, this.$episodeNumber, this.$generation, this.$downloadedLanguages, null), (Continuation) this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeLanguagesFromDownload$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: PlayerViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeLanguagesFromDownload$1$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "online", "<unused var>"})
        @DebugMetadata(f = "PlayerViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeLanguagesFromDownload$1$2", v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Boolean>, Object> {
            private int label;
            private /* synthetic */ boolean Z$0;
            private /* synthetic */ PlayerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(PlayerViewModel $receiver, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = $receiver;
            }

            private Object invoke$3c8b000b(boolean p1, Continuation<? super Boolean> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.Z$0 = p1;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                boolean online = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                return Boxing.boxBoolean(online && PlayerViewModel.access$canStreamFromDownload(this.this$0, (PlayerUiState) this.this$0._uiState.getValue()));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                boolean zBooleanValue = ((Boolean) p1).booleanValue();
                ((Boolean) p2).booleanValue();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, (Continuation) p3);
                anonymousClass2.Z$0 = zBooleanValue;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeLanguagesFromDownload$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: PlayerViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeLanguagesFromDownload$1$3.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "canStream", ""})
        @DebugMetadata(f = "PlayerViewModel.kt", l = {922}, nl = {923}, i = {0}, s = {"Z$0"}, n = {"canStream"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeLanguagesFromDownload$1$3", v = 2)
        @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeLanguagesFromDownload$1$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,2831:1\n1745#2:2832\n1820#2,3:2833\n133#3,2:2836\n135#3:2847\n31#4,9:2838\n230#5,5:2848\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeLanguagesFromDownload$1$3\n*L\n923#1:2832\n923#1:2833,3\n927#1:2836,2\n927#1:2847\n927#1:2838,9\n934#1:2848,5\n*E\n"})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ boolean Z$0;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ int $animeId;
            private /* synthetic */ int $episodeNumber;
            private /* synthetic */ long $generation;
            private /* synthetic */ Set<String> $downloadedLanguages;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(PlayerViewModel $receiver, int $animeId, int $episodeNumber, long $generation, Set<String> set, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
                this.$animeId = $animeId;
                this.$episodeNumber = $episodeNumber;
                this.$generation = $generation;
                this.$downloadedLanguages = set;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass3 = new AnonymousClass3(this.this$0, this.$animeId, this.$episodeNumber, this.$generation, this.$downloadedLanguages, continuation);
                anonymousClass3.Z$0 = ((Boolean) value).booleanValue();
                return anonymousClass3;
            }

            private Object invoke(boolean p1, Continuation<? super Unit> continuation) {
                return create(Boolean.valueOf(p1), continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:15:0x008a A[Catch: CancellationException -> 0x00b2, Exception -> 0x00b5, LOOP:0: B:13:0x0080->B:15:0x008a, LOOP_END, TryCatch #2 {CancellationException -> 0x00b2, Exception -> 0x00b5, blocks: (B:6:0x002c, B:12:0x005a, B:13:0x0080, B:15:0x008a, B:16:0x00a9, B:11:0x0055), top: B:33:0x000d }] */
            /* JADX WARN: Code duplicated, block: B:26:0x00ff  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v21 */
            /* JADX WARN: Type inference failed for: r0v37 */
            /* JADX WARN: Type inference failed for: r0v4, types: [int] */
            /* JADX WARN: Type inference failed for: r0v52, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r0v67 */
            /* JADX WARN: Type inference failed for: r36v3 */
            /* JADX WARN: Type inference failed for: r37v1 */
            /* JADX WARN: Type inference failed for: r37v3 */
            /* JADX WARN: Type inference failed for: r37v5 */
            public final Object invokeSuspend(Object obj) {
                ?? EmptyList;
                ?? EmptyList2;
                ?? r36;
                MutableStateFlow mutableStateFlow;
                Set<String> set;
                Object value;
                Object availableLanguagesByAnimeNumber;
                ArrayList arrayList;
                Iterator it;
                boolean z = this.Z$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ArrayList arrayList2 = this.label;
                try {
                    switch (arrayList2) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            if (z) {
                                this.Z$0 = z;
                                this.label = 1;
                                availableLanguagesByAnimeNumber = this.this$0.playerRepository.getAvailableLanguagesByAnimeNumber(this.$animeId, this.$episodeNumber, (Continuation) this);
                                if (availableLanguagesByAnimeNumber == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Iterable iterable = (Iterable) availableLanguagesByAnimeNumber;
                                LanguageMapper languageMapper = LanguageMapper.INSTANCE;
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                                it = iterable.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(LanguageMapper.toDbCode((String) it.next()));
                                }
                                arrayList2 = arrayList;
                                EmptyList = arrayList2;
                                EmptyList2 = EmptyList;
                            } else {
                                EmptyList2 = CollectionsKt.emptyList();
                            }
                            r36 = EmptyList2;
                            if (this.$generation == this.this$0.countdownGeneration) {
                                mutableStateFlow = this.this$0._uiState;
                                set = this.$downloadedLanguages;
                                do {
                                    value = mutableStateFlow.getValue();
                                } while (!mutableStateFlow.compareAndSet(value, PlayerUiState.copy$default$d738bed((PlayerUiState) value, false, null, null, null, null, null, null, CollectionsKt.toList(SetsKt.plus(set, (Iterable) r36)), null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -129)));
                            }
                            return Unit.INSTANCE;
                        case 1:
                            ResultKt.throwOnFailure(obj);
                            availableLanguagesByAnimeNumber = obj;
                            Iterable iterable2 = (Iterable) availableLanguagesByAnimeNumber;
                            LanguageMapper languageMapper2 = LanguageMapper.INSTANCE;
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
                            it = iterable2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(LanguageMapper.toDbCode((String) it.next()));
                            }
                            arrayList2 = arrayList;
                            EmptyList = arrayList2;
                            EmptyList2 = EmptyList;
                            r36 = EmptyList2;
                            if (this.$generation == this.this$0.countdownGeneration) {
                                mutableStateFlow = this.this$0._uiState;
                                set = this.$downloadedLanguages;
                                do {
                                    value = mutableStateFlow.getValue();
                                } while (!mutableStateFlow.compareAndSet(value, PlayerUiState.copy$default$d738bed((PlayerUiState) value, false, null, null, null, null, null, null, CollectionsKt.toList(SetsKt.plus(set, (Iterable) r36)), null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -129)));
                            }
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (CancellationException e) {
                    throw arrayList2;
                } catch (Exception e2) {
                    BaseLogger baseLogger = this.this$0.log;
                    baseLogger.getTag();
                    BaseLogger baseLogger2 = baseLogger;
                    baseLogger2.getConfig().getMinSeverity().compareTo(Severity.Warn);
                    EmptyList = CollectionsKt.emptyList();
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create(Boolean.valueOf(((Boolean) p1).booleanValue()), (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void observeLanguagesFromDownload(int animeId, int episodeNumber, long generation, Set<String> downloadedLanguages) {
        this.offlineLanguagesJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04191(animeId, episodeNumber, generation, downloadedLanguages, null), 3, (Object) null);
    }

    private final boolean canStreamFromDownload(PlayerUiState state) {
        if (this.premiumEntitlement.hasValidEntitlement() || state.getPointUnlocked()) {
            return true;
        }
        return !getRequiresDesktopUnlock() && state.getAdRewarded();
    }

    static /* synthetic */ Object extractAndPlay$default$37b2d285(PlayerViewModel playerViewModel, List list, String str, boolean z, boolean z2, Long l, Continuation continuation, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 16) != 0) {
            l = null;
        }
        return playerViewModel.extractAndPlay$63639e91$49b598c0(list, str, z, false, l);
    }

    private final Object extractAndPlay$63639e91$49b598c0(List<ServerPlayer> list, String language, boolean showLoading, boolean bypassPlaybackCache, Long resumePositionMs) {
        Object prevValue$iv;
        Object nextValue$iv;
        Object prevValue$iv2;
        Object nextValue$iv2;
        if (this.networkMonitor.isOfflineBeforePlayback()) {
            MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv2 = mutableStateFlow.getValue();
                nextValue$iv2 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv2, false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.NoInternet(false), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572868);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv2, nextValue$iv2));
            return Unit.INSTANCE;
        }
        List<ServerPlayer> listAllowedPlayerServers = allowedPlayerServers(list);
        if (listAllowedPlayerServers.isEmpty()) {
            MutableStateFlow<PlayerUiState> mutableStateFlow2 = this._uiState;
            do {
                prevValue$iv = mutableStateFlow2.getValue();
                nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.AllServersFailed("No hay servidores disponibles para esta cuenta"), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524292);
            } while (!mutableStateFlow2.compareAndSet(prevValue$iv, nextValue$iv));
            return Unit.INSTANCE;
        }
        Job job = this.extractionJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.extractionJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new PlayerViewModel$extractAndPlay$4(showLoading, this, listAllowedPlayerServers, language, resumePositionMs, bypassPlaybackCache, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    private final void launchBackgroundExtractionForServers(List<ServerPlayer> servers, String language) {
        int expectedAnimeId = ((PlayerUiState) this._uiState.getValue()).getAnimeId();
        int expectedEpisodeNumber = ((PlayerUiState) this._uiState.getValue()).getEpisodeNumber();
        Job job = this.sameLanguageBackgroundExtractionJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.fallbackExtractionJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.sameLanguageBackgroundExtractionJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04111(servers, expectedAnimeId, expectedEpisodeNumber, language, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$launchBackgroundExtractionForServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$launchBackgroundExtractionForServers$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {1131, 1183, 1144, 1183, 1174, 1175, 1183, 1183}, nl = {1133, 1140, 1147, 1165, 1175, 1176, 1188, 1189}, i = {0, 2, 2, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5}, s = {"L$1", "L$1", "L$2", "L$1", "L$2", "L$3", "L$4", "L$5", "L$1", "L$2", "L$3", "L$4", "L$5"}, n = {"server", "server", "currentBefore", "server", "currentBefore", "result", "currentAfter", "resolved", "server", "currentBefore", "result", "currentAfter", "resolved"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$launchBackgroundExtractionForServers$1", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$launchBackgroundExtractionForServers$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,2831:1\n832#2:2832\n862#2,2:2833\n71#3,2:2835\n73#3:2846\n71#3,2:2847\n73#3:2858\n71#3,2:2859\n73#3:2870\n71#3,2:2871\n73#3:2882\n31#4,9:2837\n31#4,9:2849\n31#4,9:2861\n31#4,9:2873\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$launchBackgroundExtractionForServers$1\n*L\n1130#1:2832\n1130#1:2833,2\n1139#1:2835,2\n1139#1:2846\n1164#1:2847,2\n1164#1:2858\n1176#1:2859,2\n1176#1:2870\n1179#1:2871,2\n1179#1:2882\n1139#1:2837,9\n1164#1:2849,9\n1176#1:2861,9\n1179#1:2873,9\n*E\n"})
    static final class C04111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private Object L$2;
        private Object L$3;
        private Object L$4;
        private ResolvedServer L$5$5f790d9c;
        private int label;
        private /* synthetic */ List<ServerPlayer> $servers;
        private /* synthetic */ int $expectedAnimeId;
        private /* synthetic */ int $expectedEpisodeNumber;
        private /* synthetic */ String $language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04111(List<ServerPlayer> list, int $expectedAnimeId, int $expectedEpisodeNumber, String $language, Continuation<? super C04111> continuation) {
            super(2, continuation);
            this.$servers = list;
            this.$expectedAnimeId = $expectedAnimeId;
            this.$expectedEpisodeNumber = $expectedEpisodeNumber;
            this.$language = $language;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04111(this.$servers, this.$expectedAnimeId, this.$expectedEpisodeNumber, this.$language, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x00ab A[Catch: all -> 0x0527, TRY_LEAVE, TryCatch #2 {all -> 0x0527, blocks: (B:5:0x0040, B:6:0x0066, B:8:0x006f, B:10:0x008b, B:11:0x0097, B:12:0x00a2, B:14:0x00ab, B:20:0x00fe, B:22:0x011a, B:24:0x0126, B:34:0x01c0, B:41:0x0219, B:48:0x024c, B:50:0x026c, B:52:0x0278, B:62:0x0334, B:64:0x033c, B:70:0x03dd, B:76:0x0456, B:78:0x0487, B:79:0x0493, B:80:0x04a3, B:82:0x04d0, B:54:0x0287, B:42:0x0221, B:45:0x0240, B:47:0x0242, B:26:0x0135, B:19:0x00fa, B:40:0x0214, B:69:0x03d9, B:75:0x0452), top: B:103:0x0009, inners: #3, #4 }] */
        /* JADX WARN: Code duplicated, block: B:16:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:22:0x011a A[Catch: all -> 0x0527, TryCatch #2 {all -> 0x0527, blocks: (B:5:0x0040, B:6:0x0066, B:8:0x006f, B:10:0x008b, B:11:0x0097, B:12:0x00a2, B:14:0x00ab, B:20:0x00fe, B:22:0x011a, B:24:0x0126, B:34:0x01c0, B:41:0x0219, B:48:0x024c, B:50:0x026c, B:52:0x0278, B:62:0x0334, B:64:0x033c, B:70:0x03dd, B:76:0x0456, B:78:0x0487, B:79:0x0493, B:80:0x04a3, B:82:0x04d0, B:54:0x0287, B:42:0x0221, B:45:0x0240, B:47:0x0242, B:26:0x0135, B:19:0x00fa, B:40:0x0214, B:69:0x03d9, B:75:0x0452), top: B:103:0x0009, inners: #3, #4 }] */
        /* JADX WARN: Code duplicated, block: B:29:0x019d  */
        /* JADX WARN: Code duplicated, block: B:50:0x026c A[Catch: all -> 0x0527, TryCatch #2 {all -> 0x0527, blocks: (B:5:0x0040, B:6:0x0066, B:8:0x006f, B:10:0x008b, B:11:0x0097, B:12:0x00a2, B:14:0x00ab, B:20:0x00fe, B:22:0x011a, B:24:0x0126, B:34:0x01c0, B:41:0x0219, B:48:0x024c, B:50:0x026c, B:52:0x0278, B:62:0x0334, B:64:0x033c, B:70:0x03dd, B:76:0x0456, B:78:0x0487, B:79:0x0493, B:80:0x04a3, B:82:0x04d0, B:54:0x0287, B:42:0x0221, B:45:0x0240, B:47:0x0242, B:26:0x0135, B:19:0x00fa, B:40:0x0214, B:69:0x03d9, B:75:0x0452), top: B:103:0x0009, inners: #3, #4 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0301  */
        /* JADX WARN: Code duplicated, block: B:72:0x041e  */
        /* JADX WARN: Code duplicated, block: B:78:0x0487 A[Catch: all -> 0x0527, TryCatch #2 {all -> 0x0527, blocks: (B:5:0x0040, B:6:0x0066, B:8:0x006f, B:10:0x008b, B:11:0x0097, B:12:0x00a2, B:14:0x00ab, B:20:0x00fe, B:22:0x011a, B:24:0x0126, B:34:0x01c0, B:41:0x0219, B:48:0x024c, B:50:0x026c, B:52:0x0278, B:62:0x0334, B:64:0x033c, B:70:0x03dd, B:76:0x0456, B:78:0x0487, B:79:0x0493, B:80:0x04a3, B:82:0x04d0, B:54:0x0287, B:42:0x0221, B:45:0x0240, B:47:0x0242, B:26:0x0135, B:19:0x00fa, B:40:0x0214, B:69:0x03d9, B:75:0x0452), top: B:103:0x0009, inners: #3, #4 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x0493 A[Catch: all -> 0x0527, TryCatch #2 {all -> 0x0527, blocks: (B:5:0x0040, B:6:0x0066, B:8:0x006f, B:10:0x008b, B:11:0x0097, B:12:0x00a2, B:14:0x00ab, B:20:0x00fe, B:22:0x011a, B:24:0x0126, B:34:0x01c0, B:41:0x0219, B:48:0x024c, B:50:0x026c, B:52:0x0278, B:62:0x0334, B:64:0x033c, B:70:0x03dd, B:76:0x0456, B:78:0x0487, B:79:0x0493, B:80:0x04a3, B:82:0x04d0, B:54:0x0287, B:42:0x0221, B:45:0x0240, B:47:0x0242, B:26:0x0135, B:19:0x00fa, B:40:0x0214, B:69:0x03d9, B:75:0x0452), top: B:103:0x0009, inners: #3, #4 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x04dd  */
        /* JADX WARN: Code duplicated, block: B:87:0x051d  */
        /* JADX WARN: Code restructure failed: missing block: B:106:0x00a2, code lost:
        
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8.this$0.completePendingServerFallback(r15));
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v100, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v101, types: [java.lang.Exception] */
        /* JADX WARN: Type inference failed for: r0v184 */
        /* JADX WARN: Type inference failed for: r0v214, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v248 */
        /* JADX WARN: Type inference failed for: r0v76, types: [java.util.Iterator] */
        /* JADX WARN: Type inference failed for: r0v78 */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v12 */
        /* JADX WARN: Type inference failed for: r10v13 */
        /* JADX WARN: Type inference failed for: r10v15 */
        /* JADX WARN: Type inference failed for: r10v16 */
        /* JADX WARN: Type inference failed for: r10v23 */
        /* JADX WARN: Type inference failed for: r10v24 */
        /* JADX WARN: Type inference failed for: r10v25 */
        /* JADX WARN: Type inference failed for: r10v26 */
        /* JADX WARN: Type inference failed for: r10v27 */
        /* JADX WARN: Type inference failed for: r10v28 */
        /* JADX WARN: Type inference failed for: r10v29 */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v30 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v6 */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r10v9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 1415
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel.C04111.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0049  */
    public final void recoverFromServerPlaybackFailure(int code, String message) {
        String serverName;
        Object prevValue$iv;
        Object nextValue$iv;
        if (this.pendingServerFallback != null) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
            return;
        }
        PlayerUiState state = (PlayerUiState) this._uiState.getValue();
        ResolvedServer currentServer = state.getCurrentServer();
        if (currentServer != null) {
            serverName = currentServer.getServerName();
            if (serverName == null) {
                serverName = "desconocido";
            }
        } else {
            serverName = "desconocido";
        }
        String failedServerName = serverName;
        Set<Pair<String, String>> set = this.failedPlaybackSources;
        String selectedLanguage = state.getSelectedLanguage();
        String lowerCase = failedServerName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        set.add(TuplesKt.to(selectedLanguage, lowerCase));
        BaseLogger baseLogger2 = this.log;
        baseLogger2.getTag();
        BaseLogger this_$iv$iv2 = baseLogger2;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
            String str = "HLS playback failed on " + failedServerName + "; looking for fallback: " + message;
        }
        this.pendingServerFallback = new PendingServerFallback(state.getAnimeId(), state.getEpisodeNumber(), state.getSelectedLanguage(), failedServerName, code);
        saveProgress();
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, failedServerName + " no responde. Buscando otro servidor...", null, 0.0f, false, false, false, false, false, false, null, false, false, -1572868);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04254(state, failedServerName, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$recoverFromServerPlaybackFailure$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$recoverFromServerPlaybackFailure$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {1227, 1230, 1241, 1242, 1251}, nl = {1230, 1231, 1242, 1243, 1257}, i = {2, 3, 4, 4}, s = {"L$0", "L$0", "L$0", "L$1"}, n = {"cachedAlternative", "cachedAlternative", "cachedAlternative", "racedAlternative"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$recoverFromServerPlaybackFailure$4", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$recoverFromServerPlaybackFailure$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2831:1\n296#2,2:2832\n296#2,2:2834\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$recoverFromServerPlaybackFailure$4\n*L\n1231#1:2832,2\n1243#1:2834,2\n*E\n"})
    static final class C04254 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private int label;
        private /* synthetic */ PlayerUiState $state;
        private /* synthetic */ String $failedServerName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04254(PlayerUiState $state, String $failedServerName, Continuation<? super C04254> continuation) {
            super(2, continuation);
            this.$state = $state;
            this.$failedServerName = $failedServerName;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04254(this.$state, this.$failedServerName, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x007a  */
        /* JADX WARN: Code duplicated, block: B:17:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:19:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:22:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:28:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:30:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:32:0x0114  */
        /* JADX WARN: Code duplicated, block: B:37:0x0155  */
        /* JADX WARN: Code duplicated, block: B:43:0x0190  */
        /* JADX WARN: Code duplicated, block: B:45:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:48:0x01bc  */
        /* JADX WARN: Code duplicated, block: B:54:0x01ce  */
        /* JADX WARN: Code duplicated, block: B:56:0x01db  */
        /* JADX WARN: Code duplicated, block: B:58:0x01e6  */
        /* JADX WARN: Code duplicated, block: B:62:0x01f7 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:64:0x01fc  */
        /* JADX WARN: Code duplicated, block: B:66:0x0236  */
        /* JADX WARN: Code duplicated, block: B:73:0x00e2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:74:0x00dd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:77:? A[LOOP:0: B:15:0x00a2->B:77:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:78:0x01c0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:79:0x01c5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:? A[LOOP:1: B:41:0x0186->B:82:?, LOOP_END, SYNTHETIC] */
        public final Object invokeSuspend(Object $result) {
            PlayerViewModel playerViewModel;
            ResolvedServer cachedAlternative;
            Object servers;
            PlayerViewModel playerViewModel2;
            Object servers2;
            Iterator it;
            Object obj;
            ResolvedServer racedAlternative;
            boolean z;
            Object element$iv;
            ResolvedServer it2;
            boolean z2;
            Iterator it3;
            Object obj2;
            ResolvedServer resolvedServer;
            Object element$iv2;
            ResolvedServer it4;
            boolean z3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (PlayerViewModel.this.updateCachedState((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    playerViewModel2 = PlayerViewModel.this;
                    this.L$0 = playerViewModel2;
                    this.label = 2;
                    servers2 = PlayerViewModel.this.getStreamCache().getServers(this.$state.getSelectedLanguage(), (Continuation) this);
                    if (servers2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable $this$firstOrNull$iv = playerViewModel2.allowedResolvedServers((List) servers2);
                    String str = this.$failedServerName;
                    it3 = $this$firstOrNull$iv.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            element$iv2 = it3.next();
                            it4 = (ResolvedServer) element$iv2;
                            ServerAccessPolicy serverAccessPolicy = ServerAccessPolicy.INSTANCE;
                            if (!ServerAccessPolicy.isFallbackOnly(it4.getServerName()) || StringsKt.equals(it4.getServerName(), str, true)) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (z3) {
                                obj2 = element$iv2;
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    resolvedServer = (ResolvedServer) obj2;
                    cachedAlternative = resolvedServer;
                    if (resolvedServer != null) {
                        PlayerViewModel.this.completePendingServerFallback(cachedAlternative);
                        return Unit.INSTANCE;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(cachedAlternative);
                    this.label = 3;
                    if (DelayKt.delay(350L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    playerViewModel = PlayerViewModel.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(cachedAlternative);
                    this.L$1 = playerViewModel;
                    this.label = 4;
                    servers = PlayerViewModel.this.getStreamCache().getServers(this.$state.getSelectedLanguage(), (Continuation) this);
                    if (servers == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable $this$firstOrNull$iv2 = playerViewModel.allowedResolvedServers((List) servers);
                    String str2 = this.$failedServerName;
                    it = $this$firstOrNull$iv2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (ResolvedServer) element$iv;
                            ServerAccessPolicy serverAccessPolicy2 = ServerAccessPolicy.INSTANCE;
                            if (!ServerAccessPolicy.isFallbackOnly(it2.getServerName()) || StringsKt.equals(it2.getServerName(), str2, true)) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                obj = element$iv;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    racedAlternative = (ResolvedServer) obj;
                    if (racedAlternative != null) {
                        PlayerViewModel.this.completePendingServerFallback(racedAlternative);
                        return Unit.INSTANCE;
                    }
                    Job job = PlayerViewModel.this.sameLanguageBackgroundExtractionJob;
                    z = job == null && job.isActive();
                    if (!z) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(cachedAlternative);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(racedAlternative);
                        this.label = 5;
                        if (PlayerViewModel.this.finishPendingServerFallbackIfExhausted(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$state.getSelectedLanguage(), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    playerViewModel2 = PlayerViewModel.this;
                    this.L$0 = playerViewModel2;
                    this.label = 2;
                    servers2 = PlayerViewModel.this.getStreamCache().getServers(this.$state.getSelectedLanguage(), (Continuation) this);
                    if (servers2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable $this$firstOrNull$iv3 = playerViewModel2.allowedResolvedServers((List) servers2);
                    String str3 = this.$failedServerName;
                    it3 = $this$firstOrNull$iv3.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            element$iv2 = it3.next();
                            it4 = (ResolvedServer) element$iv2;
                            ServerAccessPolicy serverAccessPolicy3 = ServerAccessPolicy.INSTANCE;
                            if (ServerAccessPolicy.isFallbackOnly(it4.getServerName())) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                obj2 = element$iv2;
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    resolvedServer = (ResolvedServer) obj2;
                    cachedAlternative = resolvedServer;
                    if (resolvedServer != null) {
                        PlayerViewModel.this.completePendingServerFallback(cachedAlternative);
                        return Unit.INSTANCE;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(cachedAlternative);
                    this.label = 3;
                    if (DelayKt.delay(350L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    playerViewModel = PlayerViewModel.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(cachedAlternative);
                    this.L$1 = playerViewModel;
                    this.label = 4;
                    servers = PlayerViewModel.this.getStreamCache().getServers(this.$state.getSelectedLanguage(), (Continuation) this);
                    if (servers == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable $this$firstOrNull$iv4 = playerViewModel.allowedResolvedServers((List) servers);
                    String str4 = this.$failedServerName;
                    it = $this$firstOrNull$iv4.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (ResolvedServer) element$iv;
                            ServerAccessPolicy serverAccessPolicy4 = ServerAccessPolicy.INSTANCE;
                            if (ServerAccessPolicy.isFallbackOnly(it2.getServerName())) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                obj = element$iv;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    racedAlternative = (ResolvedServer) obj;
                    if (racedAlternative != null) {
                        PlayerViewModel.this.completePendingServerFallback(racedAlternative);
                        return Unit.INSTANCE;
                    }
                    Job job2 = PlayerViewModel.this.sameLanguageBackgroundExtractionJob;
                    if (job2 == null) {
                        z = false;
                    }
                    if (!z) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(cachedAlternative);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(racedAlternative);
                        this.label = 5;
                        if (PlayerViewModel.this.finishPendingServerFallbackIfExhausted(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$state.getSelectedLanguage(), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 2:
                    playerViewModel2 = (PlayerViewModel) this.L$0;
                    ResultKt.throwOnFailure($result);
                    servers2 = $result;
                    Iterable $this$firstOrNull$iv5 = playerViewModel2.allowedResolvedServers((List) servers2);
                    String str5 = this.$failedServerName;
                    it3 = $this$firstOrNull$iv5.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            element$iv2 = it3.next();
                            it4 = (ResolvedServer) element$iv2;
                            ServerAccessPolicy serverAccessPolicy5 = ServerAccessPolicy.INSTANCE;
                            if (ServerAccessPolicy.isFallbackOnly(it4.getServerName())) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                obj2 = element$iv2;
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    resolvedServer = (ResolvedServer) obj2;
                    cachedAlternative = resolvedServer;
                    if (resolvedServer != null) {
                        PlayerViewModel.this.completePendingServerFallback(cachedAlternative);
                        return Unit.INSTANCE;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(cachedAlternative);
                    this.label = 3;
                    if (DelayKt.delay(350L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    playerViewModel = PlayerViewModel.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(cachedAlternative);
                    this.L$1 = playerViewModel;
                    this.label = 4;
                    servers = PlayerViewModel.this.getStreamCache().getServers(this.$state.getSelectedLanguage(), (Continuation) this);
                    if (servers == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable $this$firstOrNull$iv6 = playerViewModel.allowedResolvedServers((List) servers);
                    String str6 = this.$failedServerName;
                    it = $this$firstOrNull$iv6.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (ResolvedServer) element$iv;
                            ServerAccessPolicy serverAccessPolicy6 = ServerAccessPolicy.INSTANCE;
                            if (ServerAccessPolicy.isFallbackOnly(it2.getServerName())) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                obj = element$iv;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    racedAlternative = (ResolvedServer) obj;
                    if (racedAlternative != null) {
                        PlayerViewModel.this.completePendingServerFallback(racedAlternative);
                        return Unit.INSTANCE;
                    }
                    Job job3 = PlayerViewModel.this.sameLanguageBackgroundExtractionJob;
                    if (job3 == null) {
                        z = false;
                    }
                    if (!z) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(cachedAlternative);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(racedAlternative);
                        this.label = 5;
                        if (PlayerViewModel.this.finishPendingServerFallbackIfExhausted(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$state.getSelectedLanguage(), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 3:
                    cachedAlternative = (ResolvedServer) this.L$0;
                    ResultKt.throwOnFailure($result);
                    playerViewModel = PlayerViewModel.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(cachedAlternative);
                    this.L$1 = playerViewModel;
                    this.label = 4;
                    servers = PlayerViewModel.this.getStreamCache().getServers(this.$state.getSelectedLanguage(), (Continuation) this);
                    if (servers == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable $this$firstOrNull$iv7 = playerViewModel.allowedResolvedServers((List) servers);
                    String str7 = this.$failedServerName;
                    it = $this$firstOrNull$iv7.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (ResolvedServer) element$iv;
                            ServerAccessPolicy serverAccessPolicy7 = ServerAccessPolicy.INSTANCE;
                            if (ServerAccessPolicy.isFallbackOnly(it2.getServerName())) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                obj = element$iv;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    racedAlternative = (ResolvedServer) obj;
                    if (racedAlternative != null) {
                        PlayerViewModel.this.completePendingServerFallback(racedAlternative);
                        return Unit.INSTANCE;
                    }
                    Job job4 = PlayerViewModel.this.sameLanguageBackgroundExtractionJob;
                    if (job4 == null) {
                        z = false;
                    }
                    if (!z) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(cachedAlternative);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(racedAlternative);
                        this.label = 5;
                        if (PlayerViewModel.this.finishPendingServerFallbackIfExhausted(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$state.getSelectedLanguage(), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 4:
                    playerViewModel = (PlayerViewModel) this.L$1;
                    cachedAlternative = (ResolvedServer) this.L$0;
                    ResultKt.throwOnFailure($result);
                    servers = $result;
                    Iterable $this$firstOrNull$iv8 = playerViewModel.allowedResolvedServers((List) servers);
                    String str8 = this.$failedServerName;
                    it = $this$firstOrNull$iv8.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (ResolvedServer) element$iv;
                            ServerAccessPolicy serverAccessPolicy8 = ServerAccessPolicy.INSTANCE;
                            if (ServerAccessPolicy.isFallbackOnly(it2.getServerName())) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                obj = element$iv;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    racedAlternative = (ResolvedServer) obj;
                    if (racedAlternative != null) {
                        PlayerViewModel.this.completePendingServerFallback(racedAlternative);
                        return Unit.INSTANCE;
                    }
                    Job job5 = PlayerViewModel.this.sameLanguageBackgroundExtractionJob;
                    if (job5 == null) {
                        z = false;
                    }
                    if (!z) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(cachedAlternative);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(racedAlternative);
                        this.label = 5;
                        if (PlayerViewModel.this.finishPendingServerFallbackIfExhausted(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$state.getSelectedLanguage(), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 5:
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

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean completePendingServerFallback(ResolvedServer server) {
        PendingServerFallback pending = this.pendingServerFallback;
        if (pending == null) {
            return false;
        }
        PlayerUiState state = (PlayerUiState) this._uiState.getValue();
        if (state.getAnimeId() != pending.getAnimeId() || state.getEpisodeNumber() != pending.getEpisodeNumber() || !Intrinsics.areEqual(state.getSelectedLanguage(), pending.getLanguage()) || StringsKt.equals(server.getServerName(), pending.getFailedServerName(), true) || hasPlaybackFailed(server.getServerName(), pending.getLanguage()) || !isPlaybackServerAllowed(server.getServerName())) {
            return false;
        }
        this.pendingServerFallback = null;
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
            String str = "⚠️ HLS failed on " + pending.getFailedServerName() + "; switching automatically to " + server.getServerName();
        }
        switchToPlaybackServer(server);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final Object finishPendingServerFallbackIfExhausted(int expectedAnimeId, int expectedEpisodeNumber, String language, Continuation<? super Unit> continuation) {
        C04091 c04091;
        PlayerViewModel playerViewModel;
        PendingServerFallback pending;
        Object servers;
        Object obj;
        if (continuation instanceof C04091) {
            C04091 c04092 = (C04091) continuation;
            c04091 = c04092;
            if ((c04092.label & Integer.MIN_VALUE) != 0) {
                c04091.label -= Integer.MIN_VALUE;
            } else {
                c04091 = new C04091(continuation);
            }
        } else {
            c04091 = new C04091(continuation);
        }
        Object $result = c04091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04091.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                PendingServerFallback pendingServerFallback = this.pendingServerFallback;
                if (pendingServerFallback == null) {
                    return Unit.INSTANCE;
                }
                pending = pendingServerFallback;
                if (pendingServerFallback.getAnimeId() != expectedAnimeId || pending.getEpisodeNumber() != expectedEpisodeNumber || !Intrinsics.areEqual(pending.getLanguage(), language)) {
                    return Unit.INSTANCE;
                }
                playerViewModel = this;
                StreamCache streamCache = this.streamCache;
                C04091 c04093 = c04091;
                c04093.L$0 = language;
                c04091.L$1$5f790d9c = pending;
                c04091.L$2$5f790d9c = playerViewModel;
                c04091.I$0 = expectedAnimeId;
                c04091.I$1 = expectedEpisodeNumber;
                c04091.label = 1;
                servers = streamCache.getServers(language, c04093);
                if (servers == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = c04091.I$1;
                int i2 = c04091.I$0;
                playerViewModel = c04091.L$2$5f790d9c;
                pending = c04091.L$1$5f790d9c;
                language = (String) c04091.L$0;
                ResultKt.throwOnFailure($result);
                servers = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Iterator<T> it = playerViewModel.allowedResolvedServers((List) servers).iterator();
        while (true) {
            if (it.hasNext()) {
                Object element$iv = it.next();
                ResolvedServer it2 = (ResolvedServer) element$iv;
                ServerAccessPolicy serverAccessPolicy = ServerAccessPolicy.INSTANCE;
                if ((ServerAccessPolicy.isFallbackOnly(it2.getServerName()) || StringsKt.equals(it2.getServerName(), pending.getFailedServerName(), true)) ? false : true) {
                    obj = element$iv;
                }
            } else {
                obj = null;
            }
        }
        ResolvedServer normalAlternative = (ResolvedServer) obj;
        if (normalAlternative != null) {
            completePendingServerFallback(normalAlternative);
            return Unit.INSTANCE;
        }
        Iterable $this$filterTo$iv$iv = allowedPlayerServers(this.rawServers);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            ServerPlayer it3 = (ServerPlayer) element$iv$iv;
            ServerAccessPolicy serverAccessPolicy2 = ServerAccessPolicy.INSTANCE;
            if (ServerAccessPolicy.isFallbackOnly(it3.getServerName()) && !hasPlaybackFailed(it3.getServerName(), language)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List fallbackServers = (List) destination$iv$iv;
        if (!(!fallbackServers.isEmpty())) {
            showExhaustedServerError(pending);
            return Unit.INSTANCE;
        }
        PendingServerFallback pendingServerFallback2 = pending;
        Job job = this.fallbackExtractionJob;
        boolean z = job != null && job.isActive();
        if (!z) {
            this.fallbackExtractionJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04121(fallbackServers, this, pendingServerFallback2, this.countdownGeneration, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    private final void launchLastResortFallback(PendingServerFallback pending, List<ServerPlayer> servers) {
        Job job = this.fallbackExtractionJob;
        boolean z = job != null && job.isActive();
        if (z) {
            return;
        }
        long generation = this.countdownGeneration;
        this.fallbackExtractionJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04121(servers, this, pending, generation, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$launchLastResortFallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$launchLastResortFallback$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {1320, 1334, 1335}, nl = {1321, 1335, 1336}, i = {0, 1, 1, 1, 1, 2, 2, 2, 2}, s = {"L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, n = {"server", "server", "result", "state", "resolved", "server", "result", "state", "resolved"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$launchLastResortFallback$1", v = 2)
    static final class C04121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private Object L$2;
        private ResolvedServer L$3$5f790d9c;
        private int label;
        private /* synthetic */ List<ServerPlayer> $servers;
        private /* synthetic */ PlayerViewModel this$0;
        private /* synthetic */ PendingServerFallback $pending;
        private /* synthetic */ long $generation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04121(List<ServerPlayer> list, PlayerViewModel $receiver, PendingServerFallback $pending, long $generation, Continuation<? super C04121> continuation) {
            super(2, continuation);
            this.$servers = list;
            this.this$0 = $receiver;
            this.$pending = $pending;
            this.$generation = $generation;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C04121(this.$servers, this.this$0, this.$pending, this.$generation, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0078  */
        /* JADX WARN: Code duplicated, block: B:24:0x00df  */
        /* JADX WARN: Code duplicated, block: B:43:0x01e7  */
        /* JADX WARN: Code duplicated, block: B:49:0x024a  */
        /* JADX WARN: Code duplicated, block: B:51:0x0258  */
        /* JADX WARN: Code duplicated, block: B:7:0x003f  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v104 */
        /* JADX WARN: Type inference failed for: r0v35, types: [java.util.Iterator] */
        /* JADX WARN: Type inference failed for: r0v37 */
        /* JADX WARN: Type inference failed for: r0v40, types: [java.lang.Exception] */
        /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v85 */
        /* JADX WARN: Type inference failed for: r0v99, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v0 */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v12 */
        /* JADX WARN: Type inference failed for: r10v13 */
        /* JADX WARN: Type inference failed for: r10v14 */
        /* JADX WARN: Type inference failed for: r10v15 */
        /* JADX WARN: Type inference failed for: r10v2 */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v6 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x021d -> B:5:0x0036). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object obj) {
            ResolvedServer resolvedServer;
            PlayerUiState playerUiState;
            ExtractionResult extractionResult;
            ServerPlayer serverPlayer;
            ?? WithTimeout;
            ?? it;
            ?? r0;
            ExtractionResult error;
            ?? r10;
            ?? r11;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    it = this.$servers.iterator();
                    if ((it == true ? 1 : 0).hasNext()) {
                        if (this.this$0.pendingServerFallback == this.$pending) {
                            this.this$0.showExhaustedServerError(this.$pending);
                        }
                        return Unit.INSTANCE;
                    }
                    serverPlayer = (ServerPlayer) (it == true ? 1 : 0).next();
                    this.L$0 = it == true ? 1 : 0;
                    this.L$1 = serverPlayer;
                    this.label = 1;
                    WithTimeout = TimeoutKt.withTimeout(15000L, new PlayerViewModel$launchLastResortFallback$1$result$1(this.this$0, serverPlayer, null), (Continuation) this);
                    r0 = WithTimeout;
                    r11 = it;
                    if (WithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    error = (ExtractionResult) r0;
                    r10 = r11;
                    extractionResult = error;
                    playerUiState = (PlayerUiState) this.this$0._uiState.getValue();
                    if (this.this$0.pendingServerFallback == this.$pending || this.$generation != this.this$0.countdownGeneration || playerUiState.getAnimeId() != this.$pending.getAnimeId() || playerUiState.getEpisodeNumber() != this.$pending.getEpisodeNumber() || !Intrinsics.areEqual(playerUiState.getSelectedLanguage(), this.$pending.getLanguage())) {
                        return Unit.INSTANCE;
                    }
                    if (extractionResult instanceof ExtractionResult.Success) {
                        resolvedServer = new ResolvedServer(serverPlayer.getServerName(), ((ExtractionResult.Success) extractionResult).getStreamUrl(), ((ExtractionResult.Success) extractionResult).getHeaders());
                        this.L$0 = SpillingKt.nullOutSpilledVariable(serverPlayer);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(extractionResult);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(playerUiState);
                        this.L$3$5f790d9c = resolvedServer;
                        this.label = 2;
                        if (this.this$0.getStreamCache().put(this.$pending.getLanguage(), resolvedServer, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(serverPlayer);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(extractionResult);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(playerUiState);
                        this.L$3$5f790d9c = resolvedServer;
                        this.label = 3;
                        if (this.this$0.updateCachedState((Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.this$0.completePendingServerFallback(resolvedServer);
                        return Unit.INSTANCE;
                    }
                    Set set = this.this$0.failedPlaybackSources;
                    String language = this.$pending.getLanguage();
                    String lowerCase = serverPlayer.getServerName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    set.add(TuplesKt.to(language, lowerCase));
                    it = r10;
                    if ((it == true ? 1 : 0).hasNext()) {
                        if (this.this$0.pendingServerFallback == this.$pending) {
                            this.this$0.showExhaustedServerError(this.$pending);
                        }
                        return Unit.INSTANCE;
                    }
                    serverPlayer = (ServerPlayer) (it == true ? 1 : 0).next();
                    this.L$0 = it == true ? 1 : 0;
                    this.L$1 = serverPlayer;
                    this.label = 1;
                    WithTimeout = TimeoutKt.withTimeout(15000L, new PlayerViewModel$launchLastResortFallback$1$result$1(this.this$0, serverPlayer, null), (Continuation) this);
                    r0 = WithTimeout;
                    r11 = it;
                    if (WithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    error = (ExtractionResult) r0;
                    r10 = r11;
                    extractionResult = error;
                    playerUiState = (PlayerUiState) this.this$0._uiState.getValue();
                    if (this.this$0.pendingServerFallback == this.$pending) {
                    }
                    return Unit.INSTANCE;
                case 1:
                    serverPlayer = (ServerPlayer) this.L$1;
                    WithTimeout = (Iterator) this.L$0;
                    it = WithTimeout;
                    try {
                        ResultKt.throwOnFailure(obj);
                        r0 = obj;
                        r11 = it;
                    } catch (CancellationException e) {
                        throw WithTimeout;
                    } catch (Exception e2) {
                        error = ExtractionResultKt.classifyNetworkError(WithTimeout);
                        r10 = it;
                        extractionResult = error;
                        playerUiState = (PlayerUiState) this.this$0._uiState.getValue();
                        if (this.this$0.pendingServerFallback == this.$pending) {
                            break;
                        }
                        return Unit.INSTANCE;
                    } catch (TimeoutCancellationException unused) {
                        error = new ExtractionResult.Error(ExtractionErrorType.TIMEOUT, "Timeout del respaldo");
                        r10 = it;
                        extractionResult = error;
                        playerUiState = (PlayerUiState) this.this$0._uiState.getValue();
                        if (this.this$0.pendingServerFallback == this.$pending) {
                            break;
                        }
                        return Unit.INSTANCE;
                    }
                    error = (ExtractionResult) r0;
                    r10 = r11;
                    extractionResult = error;
                    playerUiState = (PlayerUiState) this.this$0._uiState.getValue();
                    if (this.this$0.pendingServerFallback == this.$pending) {
                        break;
                    }
                    return Unit.INSTANCE;
                case 2:
                    resolvedServer = this.L$3$5f790d9c;
                    playerUiState = (PlayerUiState) this.L$2;
                    extractionResult = (ExtractionResult) this.L$1;
                    serverPlayer = (ServerPlayer) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(serverPlayer);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(extractionResult);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(playerUiState);
                    this.L$3$5f790d9c = resolvedServer;
                    this.label = 3;
                    if (this.this$0.updateCachedState((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.this$0.completePendingServerFallback(resolvedServer);
                    return Unit.INSTANCE;
                case 3:
                    resolvedServer = this.L$3$5f790d9c;
                    ResultKt.throwOnFailure(obj);
                    this.this$0.completePendingServerFallback(resolvedServer);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showExhaustedServerError(PendingServerFallback pending) {
        Object prevValue$iv;
        Object nextValue$iv;
        this.pendingServerFallback = null;
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            PlayerUiState it = (PlayerUiState) prevValue$iv;
            nextValue$iv = PlayerUiState.copy$default$d738bed(it, false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.PlaybackFailed(pending.getErrorCode(), "El servidor " + pending.getFailedServerName() + " no está respondiendo y no se encontró otro servidor disponible."), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572868);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$launchBackgroundExtractionForLanguages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$launchBackgroundExtractionForLanguages$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {1372, 1375, 1378, 1383, 1390, 1391, 1394}, nl = {1374, 1377, 1377, 1384, 1391, 1392, 1397}, i = {1, 2, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6}, s = {"L$1", "L$1", "L$1", "L$2", "L$4", "L$1", "L$2", "L$4", "L$5", "L$6", "L$1", "L$2", "L$4", "L$5", "L$6", "L$1", "L$2", "L$4", "L$5"}, n = {"language", "language", "language", "servers", "server", "language", "servers", "server", "result", "resolved", "language", "servers", "server", "result", "resolved", "language", "servers", "server", "result"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$launchBackgroundExtractionForLanguages$1", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$launchBackgroundExtractionForLanguages$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,2831:1\n832#2:2832\n862#2,2:2833\n71#3,2:2835\n73#3:2846\n71#3,2:2847\n73#3:2858\n31#4,9:2837\n31#4,9:2849\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$launchBackgroundExtractionForLanguages$1\n*L\n1379#1:2832\n1379#1:2833,2\n1392#1:2835,2\n1392#1:2846\n1397#1:2847,2\n1397#1:2858\n1392#1:2837,9\n1397#1:2849,9\n*E\n"})
    static final class C04101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private Object L$2;
        private Object L$3;
        private Object L$4;
        private Object L$5;
        private Object L$6;
        private int label;
        private /* synthetic */ List<String> $languages;
        private /* synthetic */ int $animeId;
        private /* synthetic */ int $episodeNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04101(List<String> list, int $animeId, int $episodeNumber, Continuation<? super C04101> continuation) {
            super(2, continuation);
            this.$languages = list;
            this.$animeId = $animeId;
            this.$episodeNumber = $episodeNumber;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04101(this.$languages, this.$animeId, this.$episodeNumber, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x006f A[PHI: r9
  0x006f: PHI (r9v13 java.util.Iterator<java.lang.String>) = 
  (r9v10 java.util.Iterator<java.lang.String>)
  (r9v11 java.util.Iterator<java.lang.String>)
  (r9v15 java.util.Iterator<java.lang.String>)
 binds: [B:36:0x01a1, B:33:0x018e, B:13:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:16:0x0078  */
        /* JADX WARN: Code duplicated, block: B:18:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:23:0x0108  */
        /* JADX WARN: Code duplicated, block: B:29:0x0157  */
        /* JADX WARN: Code duplicated, block: B:34:0x0191  */
        /* JADX WARN: Code duplicated, block: B:71:0x0174 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:73:0x014e A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x018e -> B:14:0x006f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x01a1 -> B:14:0x006f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x03e1 -> B:35:0x019a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 1134
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel.C04101.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void launchBackgroundExtractionForLanguages(int animeId, int episodeNumber, List<String> languages) {
        Job job = this.backgroundExtractionJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.backgroundExtractionJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04101(languages, animeId, episodeNumber, null), 3, (Object) null);
    }

    public final void switchToServer(ResolvedServer server) {
        Intrinsics.checkNotNullParameter(server, "server");
        if (!isServerAllowed(server.getServerName())) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
            return;
        }
        Job job = this.fallbackExtractionJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        switchToPlaybackServer(server);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void switchToPlaybackServer(ResolvedServer server) {
        Object prevValue$iv;
        Object nextValue$iv;
        Object obj;
        if (isPlaybackServerAllowed(server.getServerName())) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                String str = "switchToServer: " + server.getServerName() + " (" + server.getHeaders().size() + " headers)";
            }
            this.pendingServerFallback = null;
            MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                PlayerUiState it = (PlayerUiState) prevValue$iv;
                nextValue$iv = PlayerUiState.copy$default$d738bed(it, false, "", server.getStreamUrl(), server.getHeaders(), server, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572896);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
            PlatformPlayer.swapUrl$default$5b19468(this.platformPlayer, server.getStreamUrl(), server.getHeaders(), false, 4);
            Iterable $this$firstOrNull$iv = this.rawServers;
            for (Object element$iv : $this$firstOrNull$iv) {
                if (Intrinsics.areEqual(((ServerPlayer) element$iv).getServerName(), server.getServerName())) {
                    obj = element$iv;
                    this.activeSourceServer = (ServerPlayer) obj;
                }
            }
            obj = null;
            this.activeSourceServer = (ServerPlayer) obj;
        }
    }

    public final void retryAll() {
        retryAll(((PlayerUiState) this._uiState.getValue()).getError());
    }

    private final void retryAll(PlayerError triggerError) {
        Object prevValue$iv;
        Object nextValue$iv;
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
        List<ServerPlayer> listAllowedPlayerServers = allowedPlayerServers(this.rawServers);
        PlayerUiState state = (PlayerUiState) this._uiState.getValue();
        if (listAllowedPlayerServers.isEmpty()) {
            BaseLogger baseLogger2 = this.log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn);
            if (state.isOfflineMode() || state.getAnimeId() <= 0) {
                return;
            }
            if ((triggerError instanceof PlayerError.NoInternet) || (triggerError instanceof PlayerError.AllServersFailed)) {
                loadEpisode(state.getAnimeId(), state.getEpisodeNumber(), state.getSelectedLanguage());
                return;
            }
            return;
        }
        this.pendingServerFallback = null;
        Job job = this.backgroundExtractionJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.sameLanguageBackgroundExtractionJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.fallbackExtractionJob;
        if (job3 != null) {
            Job.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        Job job4 = this.linkRecoveryJob;
        if (job4 != null) {
            Job.cancel$default(job4, (CancellationException) null, 1, (Object) null);
        }
        this.activeSourceServer = null;
        this.failedPlaybackSources.clear();
        this.prematureEofRetriedSources.clear();
        this.linkExpirationRetryCount = 0;
        this.manifestRecoveryRetryCount = 0;
        long resumePositionMs = RangesKt.coerceAtLeast(this.platformPlayer.snapshotPositionMs(), 0L);
        saveProgress();
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, CollectionsKt.emptyList(), null, null, SetsKt.emptySet(), null, 0, 0, 0, null, null, null, null, null, false, null, state.getStreamUrl() != null ? "Recuperando reproducción con otro servidor..." : null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1048865);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04294(listAllowedPlayerServers, state, resumePositionMs, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$retryAll$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$retryAll$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {1486, 1489}, nl = {1489, 1498}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$retryAll$4", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$retryAll$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2831:1\n777#2:2832\n873#2,2:2833\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$retryAll$4\n*L\n1498#1:2832\n1498#1:2833,2\n*E\n"})
    static final class C04294 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ List<ServerPlayer> $servers;
        private /* synthetic */ PlayerUiState $state;
        private /* synthetic */ long $resumePositionMs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04294(List<ServerPlayer> list, PlayerUiState $state, long $resumePositionMs, Continuation<? super C04294> continuation) {
            super(2, continuation);
            this.$servers = list;
            this.$state = $state;
            this.$resumePositionMs = $resumePositionMs;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04294(this.$servers, this.$state, this.$resumePositionMs, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x005e  */
        /* JADX WARN: Code duplicated, block: B:12:0x0062  */
        /* JADX WARN: Code duplicated, block: B:15:0x006d  */
        /* JADX WARN: Code duplicated, block: B:16:0x0071  */
        /* JADX WARN: Code duplicated, block: B:19:0x0089  */
        /* JADX WARN: Code duplicated, block: B:25:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:27:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:28:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:33:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:34:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:36:0x0102  */
        /* JADX WARN: Code duplicated, block: B:42:0x00dd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x00b3 A[SYNTHETIC] */
        public final Object invokeSuspend(Object $result) {
            PlayerUiState playerUiState;
            Collection destination$iv$iv;
            List otherLanguages;
            boolean z;
            boolean z2;
            PlayerViewModel playerViewModel;
            List<ServerPlayer> list;
            String selectedLanguage;
            boolean z3;
            boolean z4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (PlayerViewModel.this.getStreamCache().clear((Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    playerViewModel = PlayerViewModel.this;
                    list = this.$servers;
                    selectedLanguage = this.$state.getSelectedLanguage();
                    if (this.$state.getStreamUrl() == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (this.$state.isOfflineMode()) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    this.label = 2;
                    if (PlayerViewModel.access$extractAndPlay(playerViewModel, list, selectedLanguage, z3, z4, Boxing.boxLong(this.$resumePositionMs), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable $this$filter$iv = this.$state.getAvailableLanguages();
                    playerUiState = this.$state;
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        if (Intrinsics.areEqual((String) element$iv$iv, playerUiState.getSelectedLanguage())) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    otherLanguages = (List) destination$iv$iv;
                    if (otherLanguages.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        PlayerViewModel.access$launchBackgroundExtractionForLanguages(PlayerViewModel.this, this.$state.getAnimeId(), this.$state.getEpisodeNumber(), otherLanguages);
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    playerViewModel = PlayerViewModel.this;
                    list = this.$servers;
                    selectedLanguage = this.$state.getSelectedLanguage();
                    if (this.$state.getStreamUrl() == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (this.$state.isOfflineMode()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.label = 2;
                    if (PlayerViewModel.access$extractAndPlay(playerViewModel, list, selectedLanguage, z3, z4, Boxing.boxLong(this.$resumePositionMs), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable $this$filter$iv2 = this.$state.getAvailableLanguages();
                    playerUiState = this.$state;
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual((String) element$iv$iv, playerUiState.getSelectedLanguage())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    otherLanguages = (List) destination$iv$iv;
                    if (otherLanguages.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        PlayerViewModel.access$launchBackgroundExtractionForLanguages(PlayerViewModel.this, this.$state.getAnimeId(), this.$state.getEpisodeNumber(), otherLanguages);
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    Iterable $this$filter$iv3 = this.$state.getAvailableLanguages();
                    playerUiState = this.$state;
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        if (Intrinsics.areEqual((String) element$iv$iv, playerUiState.getSelectedLanguage())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    otherLanguages = (List) destination$iv$iv;
                    if (otherLanguages.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        PlayerViewModel.access$launchBackgroundExtractionForLanguages(PlayerViewModel.this, this.$state.getAnimeId(), this.$state.getEpisodeNumber(), otherLanguages);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final Object refreshCacheSilently$72b156b5$6b16be3a() {
        List<ServerPlayer> listAllowedPlayerServers = allowedPlayerServers(this.rawServers);
        PlayerUiState state = (PlayerUiState) this._uiState.getValue();
        long generation = this.countdownGeneration;
        if (listAllowedPlayerServers.isEmpty()) {
            return Unit.INSTANCE;
        }
        Job job = this.backgroundExtractionJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.backgroundExtractionJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new PlayerViewModel$refreshCacheSilently$2(listAllowedPlayerServers, generation, this, state, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public final void changeLanguage(String newLanguage) {
        Intrinsics.checkNotNullParameter(newLanguage, "newLanguage");
        LanguageMapper languageMapper = LanguageMapper.INSTANCE;
        String canonicalLanguage = LanguageMapper.toDbCode(newLanguage);
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "changeLanguage: " + newLanguage + " -> " + canonicalLanguage;
        }
        PlayerUiState state = (PlayerUiState) this._uiState.getValue();
        Job job = this.languageChangeJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (Intrinsics.areEqual(canonicalLanguage, state.getSelectedLanguage())) {
            return;
        }
        long generation = this.countdownGeneration;
        this.languageChangeJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04082(canonicalLanguage, generation, this, state, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$changeLanguage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$changeLanguage$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {1594, 1629, 1645, 1653}, nl = {1593, 1628, 1646, 2832}, i = {0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3}, s = {"I$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, n = {"code", "downloadedPath", "current", "resumePositionMs", "downloadedPath", "current", "resumePositionMs", "cachedServer", "downloadedPath", "current", "resumePositionMs", "cachedServer", "cachedServers"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$changeLanguage$2", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$changeLanguage$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Logger.kt\nco/touchlab/kermit/Logger\n+ 6 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,2831:1\n1#2:2832\n230#3,5:2833\n230#3,5:2852\n230#3,3:2857\n233#3,2:2863\n296#4,2:2838\n832#4:2860\n862#4,2:2861\n71#5,2:2840\n73#5:2851\n71#5,2:2865\n73#5:2876\n31#6,9:2842\n31#6,9:2867\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$changeLanguage$2\n*L\n1626#1:2833,5\n1633#1:2852,5\n1646#1:2857,3\n1646#1:2863,2\n1630#1:2838,2\n1646#1:2860\n1646#1:2861,2\n1632#1:2840,2\n1632#1:2851\n1660#1:2865,2\n1660#1:2876\n1632#1:2842,9\n1660#1:2867,9\n*E\n"})
    static final class C04082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04082(String $canonicalLanguage, long $generation, PlayerViewModel $receiver, PlayerUiState $state, Continuation<? super C04082> continuation) {
            super(2, continuation);
            this.$canonicalLanguage = $canonicalLanguage;
            this.$generation = $generation;
            this.this$0 = $receiver;
            this.$state = $state;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C04082(this.$canonicalLanguage, this.$generation, this.this$0, this.$state, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0593  */
        /* JADX WARN: Code duplicated, block: B:108:0x02e1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:109:0x02e6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:112:? A[LOOP:1: B:61:0x02b1->B:112:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:118:0x0489 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:120:0x0461 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:15:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:17:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:33:0x014a  */
        /* JADX WARN: Code duplicated, block: B:39:0x017f  */
        /* JADX WARN: Code duplicated, block: B:42:0x0187  */
        /* JADX WARN: Code duplicated, block: B:43:0x018c  */
        /* JADX WARN: Code duplicated, block: B:46:0x019a  */
        /* JADX WARN: Code duplicated, block: B:48:0x01ba  */
        /* JADX WARN: Code duplicated, block: B:50:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:52:0x01e0  */
        /* JADX WARN: Code duplicated, block: B:57:0x0272  */
        /* JADX WARN: Code duplicated, block: B:63:0x02bb  */
        /* JADX WARN: Code duplicated, block: B:65:0x02d9  */
        /* JADX WARN: Code duplicated, block: B:66:0x02dd  */
        /* JADX WARN: Code duplicated, block: B:72:0x02f0  */
        /* JADX WARN: Code duplicated, block: B:74:0x031d  */
        /* JADX WARN: Code duplicated, block: B:80:0x03ea  */
        /* JADX WARN: Code duplicated, block: B:87:0x046b  */
        /* JADX WARN: Code duplicated, block: B:94:0x052f  */
        /* JADX WARN: Code duplicated, block: B:99:0x0586  */
        public final Object invokeSuspend(Object $result) {
            Object objFirst;
            PlayerViewModel playerViewModel;
            ResolvedServer cachedServer;
            Long resumePositionMs;
            PlayerUiState current;
            String downloadedPath;
            Object servers;
            PlayerViewModel playerViewModel2;
            Object servers2;
            Object completedDownloadPath;
            List servers3;
            Iterable cachedServers;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv;
            Collection destination$iv$iv;
            Object nextValue$iv;
            ResolvedServer server;
            Iterator it;
            Object obj;
            ResolvedServer resolvedServer;
            BaseLogger this_$iv$iv;
            MutableStateFlow $this$update$iv2;
            Object prevValue$iv2;
            Object nextValue$iv2;
            Object element$iv;
            ResolvedServer it2;
            boolean z;
            String str;
            PlayerUiState playerUiState;
            AnonymousClass1 anonymousClass1;
            Job job;
            Long lBoxLong;
            boolean z2;
            Long l;
            MutableStateFlow $this$update$iv3;
            String str2;
            Object prevValue$iv3;
            Object nextValue$iv3;
            NetworkState network;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    LanguageMapper languageMapper = LanguageMapper.INSTANCE;
                    Integer downloadInt = LanguageMapper.toDownloadInt(this.$canonicalLanguage);
                    if (downloadInt != null) {
                        PlayerViewModel playerViewModel3 = this.this$0;
                        PlayerUiState playerUiState2 = this.$state;
                        int code = downloadInt.intValue();
                        DownloadRepository downloadRepository = playerViewModel3.downloadRepository;
                        int animeId = playerUiState2.getAnimeId();
                        int episodeNumber = playerUiState2.getEpisodeNumber();
                        this.I$0 = code;
                        this.label = 1;
                        completedDownloadPath = downloadRepository.getCompletedDownloadPath(animeId, episodeNumber, code, this);
                        if (completedDownloadPath == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = (String) completedDownloadPath;
                    } else {
                        str = null;
                    }
                    downloadedPath = str;
                    if (this.$generation != this.this$0.countdownGeneration) {
                        return Unit.INSTANCE;
                    }
                    playerUiState = (PlayerUiState) this.this$0._uiState.getValue();
                    current = playerUiState;
                    if (playerUiState.isOfflineMode() && downloadedPath == null) {
                        network = (NetworkState) this.this$0.networkMonitor.getState().getValue();
                        if (network.isDetermined() || !network.isAvailable()) {
                            this.this$0._events.tryEmit(new PlayerEvent.ShowSnackbar("Sin conexión"));
                            return Unit.INSTANCE;
                        }
                        if (!PlayerViewModel.access$canStreamFromDownload(this.this$0, current)) {
                            return Unit.INSTANCE;
                        }
                    }
                    ApplicationScope applicationScope = this.this$0.applicationScope;
                    anonymousClass1 = new AnonymousClass1(this.this$0, this.$state, this.$canonicalLanguage, null);
                    BuildersKt.launch$default(applicationScope, (CoroutineContext) null, (CoroutineStart) null, anonymousClass1, 3, (Object) null);
                    this.this$0.pendingServerFallback = null;
                    job = this.this$0.fallbackExtractionJob;
                    if (job != null) {
                        anonymousClass1 = null;
                        Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    lBoxLong = Boxing.boxLong(this.this$0.platformPlayer.snapshotPositionMs());
                    PlayerViewModel playerViewModel4 = this.this$0;
                    if (lBoxLong.longValue() <= 0 || playerViewModel4.localSeekWasRequested) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        l = lBoxLong;
                    } else {
                        l = null;
                    }
                    resumePositionMs = l;
                    this.this$0.saveProgress();
                    if (downloadedPath != null) {
                        this.this$0.loadOfflineEpisode(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage, downloadedPath, resumePositionMs);
                        return Unit.INSTANCE;
                    }
                    if (current.isOfflineMode()) {
                        this.this$0.loadEpisode(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage, resumePositionMs);
                        return Unit.INSTANCE;
                    }
                    $this$update$iv3 = this.this$0._uiState;
                    str2 = this.$canonicalLanguage;
                    do {
                        prevValue$iv3 = $this$update$iv3.getValue();
                        nextValue$iv3 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv3, false, null, null, null, null, null, str2, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -65);
                    } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                    playerViewModel2 = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(downloadedPath);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(current);
                    this.L$2 = resumePositionMs;
                    this.L$3 = playerViewModel2;
                    this.label = 2;
                    servers2 = this.this$0.getStreamCache().getServers(this.$canonicalLanguage, (Continuation) this);
                    if (servers2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = playerViewModel2.allowedResolvedServers((List) servers2).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (ResolvedServer) element$iv;
                            ServerAccessPolicy serverAccessPolicy = ServerAccessPolicy.INSTANCE;
                            if (ServerAccessPolicy.isFallbackOnly(it2.getServerName())) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                obj = element$iv;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    resolvedServer = (ResolvedServer) obj;
                    cachedServer = resolvedServer;
                    if (resolvedServer == null) {
                        BaseLogger baseLogger = this.this$0.log;
                        baseLogger.getTag();
                        BaseLogger this_$iv$iv2 = baseLogger;
                        this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        this.this$0.loadEpisode(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage, resumePositionMs);
                        return Unit.INSTANCE;
                    }
                    BaseLogger baseLogger2 = this.this$0.log;
                    baseLogger2.getTag();
                    this_$iv$iv = baseLogger2;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        String str3 = "changeLanguage: cache hit → " + cachedServer.getServerName();
                    }
                    $this$update$iv2 = this.this$0._uiState;
                    do {
                        prevValue$iv2 = $this$update$iv2.getValue();
                        PlayerUiState it3 = (PlayerUiState) prevValue$iv2;
                        nextValue$iv2 = PlayerUiState.copy$default$d738bed(it3, false, null, cachedServer.getStreamUrl(), cachedServer.getHeaders(), cachedServer, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, 2146959331);
                    } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    PlatformPlayer.swapUrl$default$5b19468(this.this$0.platformPlayer, cachedServer.getStreamUrl(), cachedServer.getHeaders(), false, 4);
                    playerViewModel = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(downloadedPath);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(current);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(resumePositionMs);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(cachedServer);
                    this.L$4 = playerViewModel;
                    this.label = 3;
                    servers = this.this$0.getStreamCache().getServers(this.$canonicalLanguage, (Continuation) this);
                    if (servers == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    cachedServers = playerViewModel.allowedResolvedServers((List) servers);
                    $this$update$iv = this.this$0._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        PlayerUiState playerUiState3 = (PlayerUiState) prevValue$iv;
                        Iterable $this$filterNot$iv = cachedServers;
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filterNot$iv) {
                            server = (ResolvedServer) element$iv$iv;
                            ServerAccessPolicy serverAccessPolicy2 = ServerAccessPolicy.INSTANCE;
                            if (!ServerAccessPolicy.isFallbackOnly(server.getServerName())) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState3, false, null, null, null, null, (List) destination$iv$iv, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -33);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(downloadedPath);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(current);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(resumePositionMs);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(cachedServer);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(cachedServers);
                    this.label = 4;
                    objFirst = FlowKt.first(this.this$0.playerRepository.getPlaybackServersForPlayer(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage), (Continuation) this);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    List p0 = (List) objFirst;
                    servers3 = this.this$0.allowedPlayerServers(p0);
                    if (this.$generation == this.this$0.countdownGeneration) {
                        this.this$0.rawServers = servers3;
                    }
                    return Unit.INSTANCE;
                case 1:
                    int i = this.I$0;
                    ResultKt.throwOnFailure($result);
                    completedDownloadPath = $result;
                    str = (String) completedDownloadPath;
                    downloadedPath = str;
                    if (this.$generation != this.this$0.countdownGeneration) {
                        return Unit.INSTANCE;
                    }
                    playerUiState = (PlayerUiState) this.this$0._uiState.getValue();
                    current = playerUiState;
                    if (playerUiState.isOfflineMode()) {
                        network = (NetworkState) this.this$0.networkMonitor.getState().getValue();
                        if (network.isDetermined()) {
                            break;
                        }
                        this.this$0._events.tryEmit(new PlayerEvent.ShowSnackbar("Sin conexión"));
                        return Unit.INSTANCE;
                    }
                    ApplicationScope applicationScope2 = this.this$0.applicationScope;
                    anonymousClass1 = new AnonymousClass1(this.this$0, this.$state, this.$canonicalLanguage, null);
                    BuildersKt.launch$default(applicationScope2, (CoroutineContext) null, (CoroutineStart) null, anonymousClass1, 3, (Object) null);
                    this.this$0.pendingServerFallback = null;
                    job = this.this$0.fallbackExtractionJob;
                    if (job != null) {
                        anonymousClass1 = null;
                        Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    lBoxLong = Boxing.boxLong(this.this$0.platformPlayer.snapshotPositionMs());
                    PlayerViewModel playerViewModel5 = this.this$0;
                    if (lBoxLong.longValue() <= 0) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        l = lBoxLong;
                    } else {
                        l = null;
                    }
                    resumePositionMs = l;
                    this.this$0.saveProgress();
                    if (downloadedPath != null) {
                        this.this$0.loadOfflineEpisode(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage, downloadedPath, resumePositionMs);
                        return Unit.INSTANCE;
                    }
                    if (current.isOfflineMode()) {
                        this.this$0.loadEpisode(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage, resumePositionMs);
                        return Unit.INSTANCE;
                    }
                    $this$update$iv3 = this.this$0._uiState;
                    str2 = this.$canonicalLanguage;
                    do {
                        prevValue$iv3 = $this$update$iv3.getValue();
                        nextValue$iv3 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv3, false, null, null, null, null, null, str2, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -65);
                    } while (!$this$update$iv3.compareAndSet(prevValue$iv3, nextValue$iv3));
                    playerViewModel2 = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(downloadedPath);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(current);
                    this.L$2 = resumePositionMs;
                    this.L$3 = playerViewModel2;
                    this.label = 2;
                    servers2 = this.this$0.getStreamCache().getServers(this.$canonicalLanguage, (Continuation) this);
                    if (servers2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = playerViewModel2.allowedResolvedServers((List) servers2).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (ResolvedServer) element$iv;
                            ServerAccessPolicy serverAccessPolicy3 = ServerAccessPolicy.INSTANCE;
                            if (ServerAccessPolicy.isFallbackOnly(it2.getServerName())) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                obj = element$iv;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    resolvedServer = (ResolvedServer) obj;
                    cachedServer = resolvedServer;
                    if (resolvedServer == null) {
                        BaseLogger baseLogger3 = this.this$0.log;
                        baseLogger3.getTag();
                        BaseLogger this_$iv$iv3 = baseLogger3;
                        this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        this.this$0.loadEpisode(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage, resumePositionMs);
                        return Unit.INSTANCE;
                    }
                    BaseLogger baseLogger4 = this.this$0.log;
                    baseLogger4.getTag();
                    this_$iv$iv = baseLogger4;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        String str4 = "changeLanguage: cache hit → " + cachedServer.getServerName();
                    }
                    $this$update$iv2 = this.this$0._uiState;
                    do {
                        prevValue$iv2 = $this$update$iv2.getValue();
                        PlayerUiState it4 = (PlayerUiState) prevValue$iv2;
                        nextValue$iv2 = PlayerUiState.copy$default$d738bed(it4, false, null, cachedServer.getStreamUrl(), cachedServer.getHeaders(), cachedServer, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, 2146959331);
                    } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    PlatformPlayer.swapUrl$default$5b19468(this.this$0.platformPlayer, cachedServer.getStreamUrl(), cachedServer.getHeaders(), false, 4);
                    playerViewModel = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(downloadedPath);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(current);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(resumePositionMs);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(cachedServer);
                    this.L$4 = playerViewModel;
                    this.label = 3;
                    servers = this.this$0.getStreamCache().getServers(this.$canonicalLanguage, (Continuation) this);
                    if (servers == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    cachedServers = playerViewModel.allowedResolvedServers((List) servers);
                    $this$update$iv = this.this$0._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        PlayerUiState playerUiState4 = (PlayerUiState) prevValue$iv;
                        Iterable $this$filterNot$iv2 = cachedServers;
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            server = (ResolvedServer) element$iv$iv;
                            ServerAccessPolicy serverAccessPolicy4 = ServerAccessPolicy.INSTANCE;
                            if (!ServerAccessPolicy.isFallbackOnly(server.getServerName())) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState4, false, null, null, null, null, (List) destination$iv$iv, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -33);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(downloadedPath);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(current);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(resumePositionMs);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(cachedServer);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(cachedServers);
                    this.label = 4;
                    objFirst = FlowKt.first(this.this$0.playerRepository.getPlaybackServersForPlayer(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage), (Continuation) this);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    List p1 = (List) objFirst;
                    servers3 = this.this$0.allowedPlayerServers(p1);
                    if (this.$generation == this.this$0.countdownGeneration) {
                        this.this$0.rawServers = servers3;
                    }
                    return Unit.INSTANCE;
                case 2:
                    playerViewModel2 = (PlayerViewModel) this.L$3;
                    resumePositionMs = (Long) this.L$2;
                    current = (PlayerUiState) this.L$1;
                    downloadedPath = (String) this.L$0;
                    ResultKt.throwOnFailure($result);
                    servers2 = $result;
                    it = playerViewModel2.allowedResolvedServers((List) servers2).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            element$iv = it.next();
                            it2 = (ResolvedServer) element$iv;
                            ServerAccessPolicy serverAccessPolicy5 = ServerAccessPolicy.INSTANCE;
                            if (ServerAccessPolicy.isFallbackOnly(it2.getServerName())) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                obj = element$iv;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    resolvedServer = (ResolvedServer) obj;
                    cachedServer = resolvedServer;
                    if (resolvedServer == null) {
                        BaseLogger baseLogger5 = this.this$0.log;
                        baseLogger5.getTag();
                        BaseLogger this_$iv$iv4 = baseLogger5;
                        this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        this.this$0.loadEpisode(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage, resumePositionMs);
                        return Unit.INSTANCE;
                    }
                    BaseLogger baseLogger6 = this.this$0.log;
                    baseLogger6.getTag();
                    this_$iv$iv = baseLogger6;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        String str5 = "changeLanguage: cache hit → " + cachedServer.getServerName();
                    }
                    $this$update$iv2 = this.this$0._uiState;
                    do {
                        prevValue$iv2 = $this$update$iv2.getValue();
                        PlayerUiState it5 = (PlayerUiState) prevValue$iv2;
                        nextValue$iv2 = PlayerUiState.copy$default$d738bed(it5, false, null, cachedServer.getStreamUrl(), cachedServer.getHeaders(), cachedServer, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, 2146959331);
                    } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                    PlatformPlayer.swapUrl$default$5b19468(this.this$0.platformPlayer, cachedServer.getStreamUrl(), cachedServer.getHeaders(), false, 4);
                    playerViewModel = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(downloadedPath);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(current);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(resumePositionMs);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(cachedServer);
                    this.L$4 = playerViewModel;
                    this.label = 3;
                    servers = this.this$0.getStreamCache().getServers(this.$canonicalLanguage, (Continuation) this);
                    if (servers == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    cachedServers = playerViewModel.allowedResolvedServers((List) servers);
                    $this$update$iv = this.this$0._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        PlayerUiState playerUiState5 = (PlayerUiState) prevValue$iv;
                        Iterable $this$filterNot$iv3 = cachedServers;
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            server = (ResolvedServer) element$iv$iv;
                            ServerAccessPolicy serverAccessPolicy6 = ServerAccessPolicy.INSTANCE;
                            if (!ServerAccessPolicy.isFallbackOnly(server.getServerName())) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState5, false, null, null, null, null, (List) destination$iv$iv, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -33);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(downloadedPath);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(current);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(resumePositionMs);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(cachedServer);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(cachedServers);
                    this.label = 4;
                    objFirst = FlowKt.first(this.this$0.playerRepository.getPlaybackServersForPlayer(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage), (Continuation) this);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    List p2 = (List) objFirst;
                    servers3 = this.this$0.allowedPlayerServers(p2);
                    if (this.$generation == this.this$0.countdownGeneration) {
                        this.this$0.rawServers = servers3;
                    }
                    return Unit.INSTANCE;
                case 3:
                    playerViewModel = (PlayerViewModel) this.L$4;
                    cachedServer = (ResolvedServer) this.L$3;
                    resumePositionMs = (Long) this.L$2;
                    current = (PlayerUiState) this.L$1;
                    downloadedPath = (String) this.L$0;
                    ResultKt.throwOnFailure($result);
                    servers = $result;
                    cachedServers = playerViewModel.allowedResolvedServers((List) servers);
                    $this$update$iv = this.this$0._uiState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        PlayerUiState playerUiState6 = (PlayerUiState) prevValue$iv;
                        Iterable $this$filterNot$iv4 = cachedServers;
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            server = (ResolvedServer) element$iv$iv;
                            ServerAccessPolicy serverAccessPolicy7 = ServerAccessPolicy.INSTANCE;
                            if (!ServerAccessPolicy.isFallbackOnly(server.getServerName())) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState6, false, null, null, null, null, (List) destination$iv$iv, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -33);
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(downloadedPath);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(current);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(resumePositionMs);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(cachedServer);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(cachedServers);
                    this.label = 4;
                    objFirst = FlowKt.first(this.this$0.playerRepository.getPlaybackServersForPlayer(this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$canonicalLanguage), (Continuation) this);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    List p3 = (List) objFirst;
                    servers3 = this.this$0.allowedPlayerServers(p3);
                    if (this.$generation == this.this$0.countdownGeneration) {
                        this.this$0.rawServers = servers3;
                    }
                    return Unit.INSTANCE;
                case 4:
                    ResultKt.throwOnFailure($result);
                    objFirst = $result;
                    List p4 = (List) objFirst;
                    servers3 = this.this$0.allowedPlayerServers(p4);
                    if (this.$generation == this.this$0.countdownGeneration) {
                        this.this$0.rawServers = servers3;
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$changeLanguage$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: PlayerViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$changeLanguage$2$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "PlayerViewModel.kt", l = {1608}, nl = {1609}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$changeLanguage$2$1", v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ PlayerViewModel this$0;
            private /* synthetic */ PlayerUiState $state;
            private /* synthetic */ String $canonicalLanguage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PlayerViewModel $receiver, PlayerUiState $state, String $canonicalLanguage, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
                this.$state = $state;
                this.$canonicalLanguage = $canonicalLanguage;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$state, this.$canonicalLanguage, continuation);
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
                        if (this.this$0.appSettingsRepository.setPreferredLanguageForAnime(this.$state.getAnimeId(), this.$canonicalLanguage, (Continuation) this) == coroutine_suspended) {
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

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void onNetworkChanged(String fromNetwork, String toNetwork) {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(fromNetwork, "fromNetwork");
        Intrinsics.checkNotNullParameter(toNetwork, "toNetwork");
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "Network changed: " + fromNetwork + " -> " + toNetwork;
        }
        if (((PlayerUiState) this._uiState.getValue()).isOfflineMode()) {
            BaseLogger baseLogger2 = this.log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug);
            return;
        }
        if (((PlayerUiState) this._uiState.getValue()).getAdInProgress()) {
            BaseLogger baseLogger3 = this.log;
            baseLogger3.getTag();
            BaseLogger this_$iv$iv3 = baseLogger3;
            this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug);
            this._events.tryEmit(new PlayerEvent.ShowSnackbar("Cambio de red detectado"));
            return;
        }
        AdManager adManager = this.adManager;
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, "Red cambiada, actualizando enlaces...", null, 0.0f, false, false, false, false, false, false, null, false, false, -1048577);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04215(null), 3, (Object) null);
        saveProgress();
        if (((PlaybackState) this.playbackState.getValue()).getBufferedPositionMs() > ((PlaybackState) this.playbackState.getValue()).getPositionMs()) {
            BaseLogger baseLogger4 = this.log;
            baseLogger4.getTag();
            BaseLogger this_$iv$iv4 = baseLogger4;
            this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Debug);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass7(null), 3, (Object) null);
            return;
        }
        BaseLogger baseLogger5 = this.log;
        baseLogger5.getTag();
        BaseLogger this_$iv$iv5 = baseLogger5;
        this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Debug);
        retryAll();
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onNetworkChanged$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onNetworkChanged$5.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {1692}, nl = {1693}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onNetworkChanged$5", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onNetworkChanged$5\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,2831:1\n230#2,5:2832\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onNetworkChanged$5\n*L\n1693#1:2832,5\n*E\n"})
    static final class C04215 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C04215(Continuation<? super C04215> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04215(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(3000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MutableStateFlow $this$update$iv = PlayerViewModel.this._uiState;
            do {
                prevValue$iv = $this$update$iv.getValue();
                PlayerUiState it = (PlayerUiState) prevValue$iv;
                nextValue$iv = Intrinsics.areEqual(it.getNetworkBanner(), "Red cambiada, actualizando enlaces...") ? PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1048577) : it;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onNetworkChanged$7, reason: invalid class name */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onNetworkChanged$7.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {1710}, nl = {1711}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onNetworkChanged$7", v = 2)
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new AnonymousClass7(continuation);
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
                    if (PlayerViewModel.access$refreshCacheSilently(PlayerViewModel.this, (Continuation) this) == coroutine_suspended) {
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

    private void onNoInternet() {
        Object prevValue$iv;
        Object nextValue$iv;
        if (((PlayerUiState) this._uiState.getValue()).isOfflineMode()) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
            return;
        }
        if (((PlayerUiState) this._uiState.getValue()).getAdInProgress()) {
            BaseLogger baseLogger2 = this.log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug);
            return;
        }
        AdManager adManager = this.adManager;
        boolean hasBuffer = ((PlaybackState) this.playbackState.getValue()).getBufferedPositionMs() > ((PlaybackState) this.playbackState.getValue()).getPositionMs();
        BaseLogger baseLogger3 = this.log;
        baseLogger3.getTag();
        BaseLogger this_$iv$iv3 = baseLogger3;
        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "onNoInternet: hasBuffer=" + hasBuffer;
        }
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.NoInternet(hasBuffer), hasBuffer ? "Sin conexión a internet" : null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572865);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        if (hasBuffer) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04235(null), 3, (Object) null);
            return;
        }
        BaseLogger baseLogger4 = this.log;
        baseLogger4.getTag();
        BaseLogger this_$iv$iv4 = baseLogger4;
        if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str2 = "onNoInternet: sin buffer → guardando posición actual: " + (((PlaybackState) this.playbackState.getValue()).getPositionMs() / 1000) + "s y pausando";
        }
        saveProgress();
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04247(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onNoInternet$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onNoInternet$5.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {1751}, nl = {1752}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onNoInternet$5", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onNoInternet$5\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,2831:1\n230#2,5:2832\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onNoInternet$5\n*L\n1752#1:2832,5\n*E\n"})
    static final class C04235 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C04235(Continuation<? super C04235> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04235(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(3000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MutableStateFlow $this$update$iv = PlayerViewModel.this._uiState;
            do {
                prevValue$iv = $this$update$iv.getValue();
                PlayerUiState it = (PlayerUiState) prevValue$iv;
                nextValue$iv = Intrinsics.areEqual(it.getNetworkBanner(), "Sin conexión a internet") ? PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1048577) : it;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onNoInternet$7, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onNoInternet$7.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onNoInternet$7", v = 2)
    static final class C04247 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C04247(Continuation<? super C04247> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04247(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            PlayerViewModel.this.pause();
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:113:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:115:0x040e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0434 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:125:0x0435  */
    /* JADX WARN: Code duplicated, block: B:132:0x0466  */
    /* JADX WARN: Code duplicated, block: B:135:0x0481  */
    /* JADX WARN: Code duplicated, block: B:137:0x049d  */
    /* JADX WARN: Code duplicated, block: B:138:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:146:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:148:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:150:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:151:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:152:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:154:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:155:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:242:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:259:0x04b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:260:0x04ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:? A[LOOP:4: B:133:0x0477->B:261:?, LOOP_END, SYNTHETIC] */
    public final void onPlaybackError(int code, String message) {
        BaseLogger this_$iv$iv;
        boolean z;
        PlayerUiState state;
        ServerPlayer serverPlayer;
        ServerPlayer sourceServer;
        boolean z2;
        MutableStateFlow<PlayerUiState> mutableStateFlow;
        Object prevValue$iv;
        Object nextValue$iv;
        Set<Pair<String, String>> set;
        String selectedLanguage;
        String lowerCase;
        Iterator<T> it;
        Object obj;
        Object element$iv;
        String serverName;
        ResolvedServer currentServer;
        String serverName2;
        Object prevValue$iv2;
        Object nextValue$iv2;
        boolean z3;
        Object obj2;
        Object prevValue$iv3;
        Object nextValue$iv3;
        boolean z4;
        Object prevValue$iv4;
        Object nextValue$iv4;
        Intrinsics.checkNotNullParameter(message, "message");
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv2 = baseLogger;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
            String str = "PlaybackError: code=" + code + " msg=" + message;
        }
        if (((PlayerUiState) this._uiState.getValue()).isOfflineMode()) {
            if (StringsKt.contains(message, "INTERNET_DISCONNECTED", true) || StringsKt.contains(message, "ERR_CONNECTION", true) || StringsKt.contains(message, "ERR_NAME_NOT_RESOLVED", true) || StringsKt.contains(message, "net::", true) || StringsKt.contains(message, "Unable to resolve host", true)) {
                z4 = true;
            } else {
                boolean z5 = 2000 <= code && code < 2003;
                if (z5) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            if (z4) {
                BaseLogger baseLogger2 = this.log;
                baseLogger2.getTag();
                BaseLogger this_$iv$iv3 = baseLogger2;
                if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                    String str2 = "⚠️ Offline Playback Error: Missing segments or decryption key in cache! code=" + code + " msg=" + message;
                }
                MutableStateFlow<PlayerUiState> mutableStateFlow2 = this._uiState;
                do {
                    prevValue$iv4 = mutableStateFlow2.getValue();
                    nextValue$iv4 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv4, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.PlaybackFailed(code, "Debes cargar el capitulo, asi sea un segundo con internet para que sea reconocido y ya luego podras verlo cuando quieras sin internet (Bug sera corregido si es posible, despues)."), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524290);
                } while (!mutableStateFlow2.compareAndSet(prevValue$iv4, nextValue$iv4));
                return;
            }
        }
        PlayerUiState stateDuringAd = (PlayerUiState) this._uiState.getValue();
        if (stateDuringAd.getAdInProgress()) {
            if (stateDuringAd.getAdInProgress() || this.adSessionToken != null) {
                String url = stateDuringAd.getStreamUrl();
                if (url != null) {
                    this.playbackErrorDuringAd = new DeferredPlaybackError(url, new PlaybackError(code, message));
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                BaseLogger baseLogger3 = this.log;
                baseLogger3.getTag();
                BaseLogger this_$iv$iv4 = baseLogger3;
                this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Debug);
                return;
            }
            return;
        }
        AdManager adManager = this.adManager;
        if (PlayerViewModelKt.isExplicitInternetDisconnected(message) && !((PlayerUiState) this._uiState.getValue()).isOfflineMode()) {
            this.pendingServerFallback = null;
            BaseLogger baseLogger4 = this.log;
            baseLogger4.getTag();
            BaseLogger this_$iv$iv5 = baseLogger4;
            this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Debug);
            saveProgress();
            MutableStateFlow<PlayerUiState> mutableStateFlow3 = this._uiState;
            do {
                prevValue$iv3 = mutableStateFlow3.getValue();
                nextValue$iv3 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv3, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.NoInternet(false), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572866);
            } while (!mutableStateFlow3.compareAndSet(prevValue$iv3, nextValue$iv3));
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass8(null), 3, (Object) null);
            return;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        String lowerCase2 = message.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if ((StringsKt.contains$default(lowerCase2, "response code: 502", false, 2, (Object) null) || StringsKt.contains$default(lowerCase2, "http 502", false, 2, (Object) null) || StringsKt.contains$default(lowerCase2, "502 bad gateway", false, 2, (Object) null) || StringsKt.contains$default(lowerCase2, "502 –", false, 2, (Object) null) || StringsKt.contains$default(lowerCase2, "502 -", false, 2, (Object) null)) && !((PlayerUiState) this._uiState.getValue()).isOfflineMode()) {
            BaseLogger baseLogger5 = this.log;
            baseLogger5.getTag();
            BaseLogger this_$iv$iv6 = baseLogger5;
            this_$iv$iv6.getConfig().getMinSeverity().compareTo(Severity.Warn);
            recoverFromServerPlaybackFailure(code, message);
            return;
        }
        if ((code == -3 || code == 2002 || StringsKt.contains(message, "Timeout en segmento", true) || StringsKt.contains(message, "timeout", true) || StringsKt.contains(message, "IO_NETWORK_CONNECTION_TIMEOUT", true)) && !((PlayerUiState) this._uiState.getValue()).isOfflineMode()) {
            recoverFromServerPlaybackFailure(code, message);
            return;
        }
        boolean z6 = code == -100;
        boolean prematureHlsEof = z6;
        if (!z6) {
            boolean z7 = 3001 <= code && code < 3004;
            if (z7 || code == -13 || code == -17) {
                if (!((PlayerUiState) this._uiState.getValue()).isOfflineMode()) {
                    BaseLogger baseLogger6 = this.log;
                    baseLogger6.getTag();
                    this_$iv$iv = baseLogger6;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                        String str3 = "Invalid HLS data detected: code=" + code + " msg=" + message;
                    }
                    Job job = this.linkRecoveryJob;
                    if (job != null) {
                        z = false;
                    }
                    if (z) {
                        return;
                    }
                    if (prematureHlsEof) {
                        cancelCountdown();
                    }
                    state = (PlayerUiState) this._uiState.getValue();
                    serverPlayer = this.activeSourceServer;
                    if (serverPlayer == null) {
                        it = this.rawServers.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj = null;
                                break;
                            }
                            element$iv = it.next();
                            serverName = ((ServerPlayer) element$iv).getServerName();
                            currentServer = state.getCurrentServer();
                            if (currentServer != null) {
                                serverName2 = currentServer.getServerName();
                            } else {
                                serverName2 = null;
                            }
                            if (Intrinsics.areEqual(serverName, serverName2)) {
                                obj = element$iv;
                                break;
                            }
                        }
                        serverPlayer = (ServerPlayer) obj;
                    }
                    sourceServer = serverPlayer;
                    if (prematureHlsEof) {
                        if (sourceServer != null) {
                            set = this.prematureEofRetriedSources;
                            selectedLanguage = state.getSelectedLanguage();
                            lowerCase = sourceServer.getServerName().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (set.add(TuplesKt.to(selectedLanguage, lowerCase))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                    } else if (this.manifestRecoveryRetryCount <= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean canRetrySource = z2;
                    if (sourceServer == null) {
                    }
                    mutableStateFlow = this._uiState;
                    do {
                        prevValue$iv = mutableStateFlow.getValue();
                        nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524289);
                    } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                    recoverFromServerPlaybackFailure(code, message);
                    return;
                }
            }
        } else if (!((PlayerUiState) this._uiState.getValue()).isOfflineMode()) {
            BaseLogger baseLogger7 = this.log;
            baseLogger7.getTag();
            this_$iv$iv = baseLogger7;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                String str4 = "Invalid HLS data detected: code=" + code + " msg=" + message;
            }
            Job job2 = this.linkRecoveryJob;
            z = job2 != null && job2.isActive();
            if (z) {
                return;
            }
            if (prematureHlsEof && ((PlayerUiState) this._uiState.getValue()).getCountdownSeconds() != null) {
                cancelCountdown();
            }
            state = (PlayerUiState) this._uiState.getValue();
            serverPlayer = this.activeSourceServer;
            if (serverPlayer == null) {
                it = this.rawServers.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = null;
                        break;
                    }
                    element$iv = it.next();
                    serverName = ((ServerPlayer) element$iv).getServerName();
                    currentServer = state.getCurrentServer();
                    if (currentServer != null) {
                        serverName2 = currentServer.getServerName();
                    } else {
                        serverName2 = null;
                    }
                    if (Intrinsics.areEqual(serverName, serverName2)) {
                        obj = element$iv;
                        break;
                    }
                }
                serverPlayer = (ServerPlayer) obj;
            }
            sourceServer = serverPlayer;
            if (prematureHlsEof) {
                if (sourceServer != null) {
                    set = this.prematureEofRetriedSources;
                    selectedLanguage = state.getSelectedLanguage();
                    lowerCase = sourceServer.getServerName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (set.add(TuplesKt.to(selectedLanguage, lowerCase))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
            } else if (this.manifestRecoveryRetryCount <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean canRetrySource2 = z2;
            if (sourceServer == null && canRetrySource2) {
                if (!prematureHlsEof) {
                    this.manifestRecoveryRetryCount++;
                }
                saveProgress();
                long resumePositionMs = RangesKt.coerceAtLeast(this.platformPlayer.snapshotPositionMs(), 0L);
                this.linkRecoveryJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass11(sourceServer, state, resumePositionMs, code, message, null), 3, (Object) null);
                return;
            }
            mutableStateFlow = this._uiState;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524289);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
            recoverFromServerPlaybackFailure(code, message);
            return;
        }
        if (!((PlayerUiState) this._uiState.getValue()).isOfflineMode()) {
            if (code == 2004 || StringsKt.contains(message, "404", true) || StringsKt.contains(message, "403", true)) {
                BaseLogger baseLogger8 = this.log;
                baseLogger8.getTag();
                BaseLogger this_$iv$iv7 = baseLogger8;
                if (this_$iv$iv7.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                    String str5 = "⚠️ Expired stream link or 404/403 detected: code=" + code + " msg=" + message;
                }
                Job job3 = this.linkRecoveryJob;
                boolean z8 = job3 != null && job3.isActive();
                if (z8) {
                    return;
                }
                if (this.linkExpirationRetryCount < 2) {
                    this.linkExpirationRetryCount++;
                    saveProgress();
                    BaseLogger baseLogger9 = this.log;
                    baseLogger9.getTag();
                    BaseLogger this_$iv$iv8 = baseLogger9;
                    if (this_$iv$iv8.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                        String str6 = "🔄 Renewing only the active expired stream (" + this.linkExpirationRetryCount + "/2)";
                    }
                    PlayerUiState state2 = (PlayerUiState) this._uiState.getValue();
                    ServerPlayer serverPlayer2 = this.activeSourceServer;
                    if (serverPlayer2 == null) {
                        Iterator<T> it2 = this.rawServers.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            Object element$iv2 = it2.next();
                            String serverName3 = ((ServerPlayer) element$iv2).getServerName();
                            ResolvedServer currentServer2 = state2.getCurrentServer();
                            if (Intrinsics.areEqual(serverName3, currentServer2 != null ? currentServer2.getServerName() : null)) {
                                obj2 = element$iv2;
                                break;
                            }
                        }
                        serverPlayer2 = (ServerPlayer) obj2;
                    }
                    ServerPlayer sourceServer2 = serverPlayer2;
                    if (serverPlayer2 != null) {
                        this.linkRecoveryJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass15(sourceServer2, state2, code, message, null), 3, (Object) null);
                        return;
                    }
                }
                recoverFromServerPlaybackFailure(code, message);
                return;
            }
        }
        if (!((PlayerUiState) this._uiState.getValue()).isOfflineMode()) {
            Intrinsics.checkNotNullParameter(message, "message");
            if (PlayerViewModelKt.isExplicitInternetDisconnected(message)) {
                z3 = false;
            } else {
                if (code != -3 && code != -12668) {
                    boolean z9 = 2000 <= code && code < 2005;
                    if (!z9 && !StringsKt.contains(message, "ERR_CONNECTION", true) && !StringsKt.contains(message, "ERR_NAME_NOT_RESOLVED", true) && !StringsKt.contains(message, "Unable to resolve host", true)) {
                        z3 = false;
                    }
                }
                z3 = true;
            }
            if (z3) {
                recoverFromServerPlaybackFailure(code, message);
                return;
            }
        }
        MutableStateFlow<PlayerUiState> mutableStateFlow4 = this._uiState;
        do {
            prevValue$iv2 = mutableStateFlow4.getValue();
            nextValue$iv2 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv2, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.PlaybackFailed(code, message), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -524289);
        } while (!mutableStateFlow4.compareAndSet(prevValue$iv2, nextValue$iv2));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onPlaybackError$8, reason: invalid class name */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onPlaybackError$8.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onPlaybackError$8", v = 2)
    static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new AnonymousClass8(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            PlayerViewModel.this.pause();
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onPlaybackError$11, reason: invalid class name */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onPlaybackError$11.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {1870, 1877}, nl = {1877, 1878}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onPlaybackError$11", v = 2)
    static final class AnonymousClass11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ ServerPlayer $sourceServer;
        private /* synthetic */ PlayerUiState $state;
        private /* synthetic */ long $resumePositionMs;
        private /* synthetic */ int $code;
        private /* synthetic */ String $message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass11(ServerPlayer $sourceServer, PlayerUiState $state, long $resumePositionMs, int $code, String $message, Continuation<? super AnonymousClass11> continuation) {
            super(2, continuation);
            this.$sourceServer = $sourceServer;
            this.$state = $state;
            this.$resumePositionMs = $resumePositionMs;
            this.$code = $code;
            this.$message = $message;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new AnonymousClass11(this.$sourceServer, this.$state, this.$resumePositionMs, this.$code, this.$message, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0064  */
        /* JADX WARN: Code duplicated, block: B:13:0x0076  */
        /* JADX WARN: Code duplicated, block: B:20:0x0098  */
        public final Object invokeSuspend(Object $result) {
            Job job;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (PlayerViewModel.access$extractAndPlay(PlayerViewModel.this, CollectionsKt.listOf(this.$sourceServer), this.$state.getSelectedLanguage(), false, true, Boxing.boxLong(this.$resumePositionMs), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    job = PlayerViewModel.this.extractionJob;
                    if (job != null) {
                        this.label = 2;
                        if (job.join((Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (((PlayerUiState) PlayerViewModel.this._uiState.getValue()).getError() instanceof PlayerError.AllServersFailed) {
                        PlayerViewModel.this.recoverFromServerPlaybackFailure(this.$code, this.$message);
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    job = PlayerViewModel.this.extractionJob;
                    if (job != null) {
                        this.label = 2;
                        if (job.join((Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (((PlayerUiState) PlayerViewModel.this._uiState.getValue()).getError() instanceof PlayerError.AllServersFailed) {
                        PlayerViewModel.this.recoverFromServerPlaybackFailure(this.$code, this.$message);
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    if (((PlayerUiState) PlayerViewModel.this._uiState.getValue()).getError() instanceof PlayerError.AllServersFailed) {
                        PlayerViewModel.this.recoverFromServerPlaybackFailure(this.$code, this.$message);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onPlaybackError$15, reason: invalid class name */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onPlaybackError$15.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {1920, 1925}, nl = {1925, 1926}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onPlaybackError$15", v = 2)
    static final class AnonymousClass15 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ ServerPlayer $sourceServer;
        private /* synthetic */ PlayerUiState $state;
        private /* synthetic */ int $code;
        private /* synthetic */ String $message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass15(ServerPlayer $sourceServer, PlayerUiState $state, int $code, String $message, Continuation<? super AnonymousClass15> continuation) {
            super(2, continuation);
            this.$sourceServer = $sourceServer;
            this.$state = $state;
            this.$code = $code;
            this.$message = $message;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new AnonymousClass15(this.$sourceServer, this.$state, this.$code, this.$message, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0060  */
        /* JADX WARN: Code duplicated, block: B:13:0x0072  */
        /* JADX WARN: Code duplicated, block: B:20:0x0094  */
        public final Object invokeSuspend(Object $result) {
            Job job;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (PlayerViewModel.extractAndPlay$default$37b2d285(PlayerViewModel.this, CollectionsKt.listOf(this.$sourceServer), this.$state.getSelectedLanguage(), false, false, null, (Continuation) this, 24) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    job = PlayerViewModel.this.extractionJob;
                    if (job != null) {
                        this.label = 2;
                        if (job.join((Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (((PlayerUiState) PlayerViewModel.this._uiState.getValue()).getError() instanceof PlayerError.AllServersFailed) {
                        PlayerViewModel.this.recoverFromServerPlaybackFailure(this.$code, this.$message);
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    job = PlayerViewModel.this.extractionJob;
                    if (job != null) {
                        this.label = 2;
                        if (job.join((Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (((PlayerUiState) PlayerViewModel.this._uiState.getValue()).getError() instanceof PlayerError.AllServersFailed) {
                        PlayerViewModel.this.recoverFromServerPlaybackFailure(this.$code, this.$message);
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    if (((PlayerUiState) PlayerViewModel.this._uiState.getValue()).getError() instanceof PlayerError.AllServersFailed) {
                        PlayerViewModel.this.recoverFromServerPlaybackFailure(this.$code, this.$message);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void dismissError() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572865);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onNetworkRestored() throws NoWhenBranchMatchedException {
        boolean z;
        Object prevValue$iv;
        Object nextValue$iv;
        PlayerError currentError = ((PlayerUiState) this._uiState.getValue()).getError();
        switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), PlayerError.NoInternet.class, PlayerError.PlaybackFailed.class, PlayerError.AllServersFailed.class).dynamicInvoker().invoke(currentError, 0) /* invoke-custom */) {
            case 0:
            case 1:
            case 2:
                BaseLogger baseLogger = this.log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                    String str = "Network restored — recovering from " + Reflection.getOrCreateKotlinClass(currentError.getClass()).getSimpleName();
                }
                switch ((int) SwitchBootstraps.typeSwitch(MethodHandles.lookup(), "typeSwitch", MethodType.methodType(Integer.TYPE, Object.class, Integer.TYPE), PlayerError.NoInternet.class, PlayerError.PlaybackFailed.class, PlayerError.AllServersFailed.class).dynamicInvoker().invoke(currentError, 0) /* invoke-custom */) {
                    case 0:
                        z = !((PlayerError.NoInternet) currentError).getHasBuffer();
                        break;
                    case 1:
                        z = true;
                        break;
                    case 2:
                        z = true;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                boolean needsResume = z;
                MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
                do {
                    prevValue$iv = mutableStateFlow.getValue();
                    nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, "Conexión restaurada", null, 0.0f, false, false, false, false, false, false, null, false, false, -1572865);
                } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                if (needsResume) {
                    retryAll(currentError);
                }
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04223(null), 3, (Object) null);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onNetworkRestored$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onNetworkRestored$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {1988}, nl = {1989}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$onNetworkRestored$3", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onNetworkRestored$3\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,2831:1\n230#2,5:2832\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$onNetworkRestored$3\n*L\n1989#1:2832,5\n*E\n"})
    static final class C04223 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C04223(Continuation<? super C04223> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04223(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(3000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MutableStateFlow $this$update$iv = PlayerViewModel.this._uiState;
            do {
                prevValue$iv = $this$update$iv.getValue();
                PlayerUiState it = (PlayerUiState) prevValue$iv;
                nextValue$iv = Intrinsics.areEqual(it.getNetworkBanner(), "Conexión restaurada") ? PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1048577) : it;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void saveProgressBeforeDesktopStop$KawaiiAnimesKMP_composeApp() {
        if (this.savedProgressBeforeDesktopStop) {
            return;
        }
        saveProgress();
        this.savedProgressBeforeDesktopStop = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveProgressAtPosition(long positionMs, long fallbackDurationMs, boolean completed) {
        saveProgressInternal(positionMs, fallbackDurationMs, completed);
    }

    private static /* synthetic */ void saveProgressInternal$default$f0dfd6f(PlayerViewModel playerViewModel, long j, long j2, boolean z, int i) {
        if ((i & 2) != 0) {
            j2 = 0;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        playerViewModel.saveProgressInternal(j, j2, z);
    }

    private final void saveProgressInternal(long positionMs, long fallbackDurationMs, boolean completed) {
        PlayerUiState state = (PlayerUiState) this._uiState.getValue();
        long duration = ((!isCastingActive() || fallbackDurationMs <= 0) && ((PlaybackState) this.playbackState.getValue()).getDurationMs() > 0) ? ((PlaybackState) this.playbackState.getValue()).getDurationMs() : fallbackDurationMs;
        if (state.getEpisodeId() <= 0 || state.getStreamUrl() == null || duration <= 0) {
            return;
        }
        long maxPosition = (duration * 99) / 100;
        long clampedPosition = completed ? 0L : RangesKt.coerceAtMost(positionMs, maxPosition);
        BuildersKt.launch$default(this.applicationScope, (CoroutineContext) null, (CoroutineStart) null, new C04301(state, clampedPosition, duration, completed, this, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$saveProgressInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$saveProgressInternal$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {2054}, nl = {2081}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$saveProgressInternal$1", v = 2)
    static final class C04301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ PlayerUiState $state;
        private /* synthetic */ long $clampedPosition;
        private /* synthetic */ long $duration;
        private /* synthetic */ boolean $completed;
        private /* synthetic */ PlayerViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04301(PlayerUiState $state, long $clampedPosition, long $duration, boolean $completed, PlayerViewModel $receiver, Continuation<? super C04301> continuation) {
            super(2, continuation);
            this.$state = $state;
            this.$clampedPosition = $clampedPosition;
            this.$duration = $duration;
            this.$completed = $completed;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C04301(this.$state, this.$clampedPosition, this.$duration, this.$completed, this.this$0, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$saveProgressInternal$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PlayerViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$saveProgressInternal$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "PlayerViewModel.kt", l = {2067, 2071}, nl = {2071, 2065}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"progress", "networkState", "progress", "networkState"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$saveProgressInternal$1$1", v = 2)
        @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$saveProgressInternal$1$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,2831:1\n71#2,2:2832\n73#2:2843\n164#2,2:2844\n166#2:2855\n31#3,9:2834\n31#3,9:2846\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$saveProgressInternal$1$1\n*L\n2075#1:2832,2\n2075#1:2843\n2078#1:2844,2\n2078#1:2855\n2075#1:2834,9\n2078#1:2846,9\n*E\n"})
        static final class C00521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private Object L$0;
            private Object L$1;
            private int label;
            private /* synthetic */ PlayerUiState $state;
            private /* synthetic */ long $clampedPosition;
            private /* synthetic */ long $duration;
            private /* synthetic */ boolean $completed;
            private /* synthetic */ PlayerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00521(PlayerUiState $state, long $clampedPosition, long $duration, boolean $completed, PlayerViewModel $receiver, Continuation<? super C00521> continuation) {
                super(2, continuation);
                this.$state = $state;
                this.$clampedPosition = $clampedPosition;
                this.$duration = $duration;
                this.$completed = $completed;
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new C00521(this.$state, this.$clampedPosition, this.$duration, this.$completed, this.this$0, continuation);
            }

            private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object objMo299updateProgressgIAlus;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        WatchProgress progress = new WatchProgress(this.$state.getEpisodeId(), this.$state.getAnimeId(), this.$state.getEpisodeNumber(), this.$clampedPosition, this.$duration, this.$completed, "");
                        NetworkState networkState = (NetworkState) this.this$0.networkMonitor.getState().getValue();
                        if (!networkState.isDetermined() || networkState.isAvailable()) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(progress);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(networkState);
                            this.label = 2;
                            objMo299updateProgressgIAlus = this.this$0.userListsRepository.mo299updateProgressgIAlus(progress, (Continuation) this);
                            if (objMo299updateProgressgIAlus == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(progress);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(networkState);
                            this.label = 1;
                            objMo299updateProgressgIAlus = this.this$0.userListsRepository.mo300updateProgressLocallygIAlus(progress, (Continuation) this);
                            if (objMo299updateProgressgIAlus == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    case 1:
                        ResultKt.throwOnFailure($result);
                        objMo299updateProgressgIAlus = ((Result) $result).unbox-impl();
                        break;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        objMo299updateProgressgIAlus = ((Result) $result).unbox-impl();
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = objMo299updateProgressgIAlus;
                PlayerViewModel playerViewModel = this.this$0;
                PlayerUiState playerUiState = this.$state;
                long j = this.$clampedPosition;
                long j2 = this.$duration;
                boolean z = this.$completed;
                if (Result.isSuccess-impl(obj)) {
                    BaseLogger baseLogger = playerViewModel.log;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                        int episodeNumber = playerUiState.getEpisodeNumber();
                        long j3 = j / 1000;
                        long j4 = j2 / 1000;
                        if (z) {
                        }
                        String str = "💾 Progress saved: ep" + episodeNumber + " @ " + j3 + "s / " + episodeNumber + "s, completed=" + j4;
                    }
                }
                PlayerViewModel playerViewModel2 = this.this$0;
                Throwable e = Result.exceptionOrNull-impl(obj);
                if (e != null) {
                    BaseLogger baseLogger2 = playerViewModel2.log;
                    baseLogger2.getTag();
                    BaseLogger this_$iv$iv2 = baseLogger2;
                    if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                        String str2 = "⚠️ Error saving progress: " + e.getMessage();
                    }
                }
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (BuildersKt.withContext(NonCancellable.INSTANCE, new C00521(this.$state, this.$clampedPosition, this.$duration, this.$completed, this.this$0, null), (Continuation) this) == coroutine_suspended) {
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

    private void saveProgressAndPause() {
        endTemporarySpeedBoost();
        this.platformPlayer.pause();
        saveProgress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final Object restoreProgress(Continuation<? super Long> continuation) {
        C04281 c04281;
        Object progressForEpisode;
        if (continuation instanceof C04281) {
            C04281 c04282 = (C04281) continuation;
            c04281 = c04282;
            if ((c04282.label & Integer.MIN_VALUE) != 0) {
                c04281.label -= Integer.MIN_VALUE;
            } else {
                c04281 = new C04281(continuation);
            }
        } else {
            c04281 = new C04281(continuation);
        }
        Object $result = c04281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04281.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int episodeId = ((PlayerUiState) this._uiState.getValue()).getEpisodeId();
                if (episodeId <= 0) {
                    return Boxing.boxLong(0L);
                }
                UserListsRepository userListsRepository = this.userListsRepository;
                C04281 c04283 = c04281;
                c04283.I$0 = episodeId;
                c04281.label = 1;
                progressForEpisode = userListsRepository.getProgressForEpisode(episodeId, c04283);
                if (progressForEpisode == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = c04281.I$0;
                ResultKt.throwOnFailure($result);
                progressForEpisode = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        WatchProgress saved = (WatchProgress) progressForEpisode;
        if (saved != null && !saved.getCompleted() && saved.getPositionMs() > 0) {
            float savedProgress = saved.getDurationMs() > 0 ? (saved.getPositionMs() / saved.getDurationMs()) * 100.0f : 0.0f;
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                long positionMs = saved.getPositionMs() / 1000;
                String str = "Restoring position from DB: " + positionMs + "s (" + positionMs + "%)";
            }
            return Boxing.boxLong(saved.getPositionMs());
        }
        return Boxing.boxLong(0L);
    }

    private final void markAsViewed() {
        if (this.hasMarkedViewed) {
            return;
        }
        this.hasMarkedViewed = true;
        PlayerUiState state = (PlayerUiState) this._uiState.getValue();
        if (state.getEpisodeId() <= 0 || state.getAnimeId() <= 0) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04161(state, this, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$markAsViewed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$markAsViewed$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {2128, 2136}, nl = {2129, 2137}, i = {0, 0, 1, 1}, s = {"L$0", "L$3", "L$0", "L$3"}, n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$this$launch", "$this$invokeSuspend_u24lambda_u242"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$markAsViewed$1", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$markAsViewed$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,2831:1\n71#2,2:2832\n73#2:2843\n164#2,2:2844\n166#2:2855\n71#2,2:2856\n73#2:2867\n133#2,2:2868\n135#2:2879\n31#3,9:2834\n31#3,9:2846\n31#3,9:2858\n31#3,9:2870\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$markAsViewed$1\n*L\n2129#1:2832,2\n2129#1:2843\n2131#1:2844,2\n2131#1:2855\n2137#1:2856,2\n2137#1:2867\n2140#1:2868,2\n2140#1:2879\n2129#1:2834,9\n2131#1:2846,9\n2137#1:2858,9\n2140#1:2870,9\n*E\n"})
    static final class C04161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private PlayerViewModel L$1$5f790d9c;
        private PlayerUiState L$2$5f790d9c;
        private Object L$3;
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ PlayerUiState $state;
        private /* synthetic */ PlayerViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04161(PlayerUiState $state, PlayerViewModel $receiver, Continuation<? super C04161> continuation) {
            super(2, continuation);
            this.$state = $state;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c04161 = new C04161(this.$state, this.this$0, continuation);
            c04161.L$0 = value;
            return c04161;
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x00bf A[Catch: Throwable -> 0x00d4, TryCatch #0 {Throwable -> 0x00d4, blocks: (B:5:0x003d, B:11:0x0099, B:13:0x00bf, B:14:0x00ca, B:10:0x0095), top: B:44:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:19:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:22:0x011d  */
        /* JADX WARN: Code duplicated, block: B:25:0x0169  */
        /* JADX WARN: Code duplicated, block: B:31:0x01af A[Catch: Throwable -> 0x01c9, TryCatch #1 {Throwable -> 0x01c9, blocks: (B:23:0x012a, B:29:0x0189, B:31:0x01af, B:32:0x01bf, B:28:0x0185), top: B:44:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x01ea  */
        /* JADX WARN: Code duplicated, block: B:39:0x0210  */
        public final Object invokeSuspend(Object $result) {
            Object obj;
            Object obj2;
            PlayerViewModel playerViewModel;
            PlayerUiState playerUiState;
            BaseLogger this_$iv$iv;
            PlayerUiState playerUiState2;
            PlayerViewModel playerViewModel2;
            BaseLogger this_$iv$iv2;
            PlayerViewModel playerViewModel3;
            AnimeRepository animeRepository;
            int animeId;
            int episodeId;
            PlayerUiState playerUiState3;
            PlayerViewModel playerViewModel4;
            BaseLogger this_$iv$iv3;
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            playerViewModel4 = this.this$0;
                            playerUiState3 = this.$state;
                            Result.Companion companion = Result.Companion;
                            UserListsRepository userListsRepository = playerViewModel4.userListsRepository;
                            int episodeId2 = playerUiState3.getEpisodeId();
                            int animeId2 = playerUiState3.getAnimeId();
                            this.L$0 = $this$launch;
                            this.L$1$5f790d9c = playerViewModel4;
                            this.L$2$5f790d9c = playerUiState3;
                            this.L$3 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.label = 1;
                            if (userListsRepository.markEpisodeViewed(episodeId2, animeId2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            BaseLogger baseLogger = playerViewModel4.log;
                            baseLogger.getTag();
                            this_$iv$iv3 = baseLogger;
                            if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                String str = "👁 Episode marked as viewed: ep" + playerUiState3.getEpisodeNumber();
                            }
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            playerViewModel3 = this.this$0;
                            if (Result.exceptionOrNull-impl(obj2) != null) {
                                BaseLogger baseLogger2 = playerViewModel3.log;
                                baseLogger2.getTag();
                                BaseLogger this_$iv$iv4 = baseLogger2;
                                this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Error);
                            }
                            if (!this.$state.isOfflineMode()) {
                                playerViewModel2 = this.this$0;
                                playerUiState2 = this.$state;
                                Result.Companion companion2 = Result.Companion;
                                animeRepository = playerViewModel2.animeRepository;
                                animeId = playerUiState2.getAnimeId();
                                episodeId = playerUiState2.getEpisodeId();
                                this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                                this.L$1$5f790d9c = playerViewModel2;
                                this.L$2$5f790d9c = playerUiState2;
                                this.L$3 = SpillingKt.nullOutSpilledVariable($this$launch);
                                this.label = 2;
                                if (animeRepository.setViewsAnime(animeId, episodeId, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                BaseLogger baseLogger3 = playerViewModel2.log;
                                baseLogger3.getTag();
                                this_$iv$iv2 = baseLogger3;
                                if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                    String str2 = "👁 Public view reported: anime=" + playerUiState2.getAnimeId() + ", episode=" + playerUiState2.getEpisodeId();
                                }
                                obj = Result.constructor-impl(Unit.INSTANCE);
                                playerViewModel = this.this$0;
                                playerUiState = this.$state;
                                if (Result.exceptionOrNull-impl(obj) != null) {
                                    BaseLogger baseLogger4 = playerViewModel.log;
                                    baseLogger4.getTag();
                                    this_$iv$iv = baseLogger4;
                                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                        String str3 = "Could not report public view: anime=" + playerUiState.getAnimeId() + ", episode=" + playerUiState.getEpisodeId();
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        case 1:
                            playerUiState3 = this.L$2$5f790d9c;
                            playerViewModel4 = this.L$1$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            BaseLogger baseLogger5 = playerViewModel4.log;
                            baseLogger5.getTag();
                            this_$iv$iv3 = baseLogger5;
                            if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                String str4 = "👁 Episode marked as viewed: ep" + playerUiState3.getEpisodeNumber();
                            }
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            playerViewModel3 = this.this$0;
                            if (Result.exceptionOrNull-impl(obj2) != null) {
                                BaseLogger baseLogger6 = playerViewModel3.log;
                                baseLogger6.getTag();
                                BaseLogger this_$iv$iv5 = baseLogger6;
                                this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Error);
                            }
                            if (!this.$state.isOfflineMode()) {
                                playerViewModel2 = this.this$0;
                                playerUiState2 = this.$state;
                                Result.Companion companion3 = Result.Companion;
                                animeRepository = playerViewModel2.animeRepository;
                                animeId = playerUiState2.getAnimeId();
                                episodeId = playerUiState2.getEpisodeId();
                                this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                                this.L$1$5f790d9c = playerViewModel2;
                                this.L$2$5f790d9c = playerUiState2;
                                this.L$3 = SpillingKt.nullOutSpilledVariable($this$launch);
                                this.label = 2;
                                if (animeRepository.setViewsAnime(animeId, episodeId, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                BaseLogger baseLogger7 = playerViewModel2.log;
                                baseLogger7.getTag();
                                this_$iv$iv2 = baseLogger7;
                                if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                    String str5 = "👁 Public view reported: anime=" + playerUiState2.getAnimeId() + ", episode=" + playerUiState2.getEpisodeId();
                                }
                                obj = Result.constructor-impl(Unit.INSTANCE);
                                playerViewModel = this.this$0;
                                playerUiState = this.$state;
                                if (Result.exceptionOrNull-impl(obj) != null) {
                                    BaseLogger baseLogger8 = playerViewModel.log;
                                    baseLogger8.getTag();
                                    this_$iv$iv = baseLogger8;
                                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                        String str6 = "Could not report public view: anime=" + playerUiState.getAnimeId() + ", episode=" + playerUiState.getEpisodeId();
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        case 2:
                            playerUiState2 = this.L$2$5f790d9c;
                            playerViewModel2 = this.L$1$5f790d9c;
                            ResultKt.throwOnFailure($result);
                            BaseLogger baseLogger9 = playerViewModel2.log;
                            baseLogger9.getTag();
                            this_$iv$iv2 = baseLogger9;
                            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                String str7 = "👁 Public view reported: anime=" + playerUiState2.getAnimeId() + ", episode=" + playerUiState2.getEpisodeId();
                            }
                            obj = Result.constructor-impl(Unit.INSTANCE);
                            playerViewModel = this.this$0;
                            playerUiState = this.$state;
                            if (Result.exceptionOrNull-impl(obj) != null) {
                                BaseLogger baseLogger10 = playerViewModel.log;
                                baseLogger10.getTag();
                                this_$iv$iv = baseLogger10;
                                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                    String str8 = "Could not report public view: anime=" + playerUiState.getAnimeId() + ", episode=" + playerUiState.getEpisodeId();
                                }
                            }
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                Result.Companion companion5 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void toggleControlsLock() {
        Object prevValue$iv;
        Object nextValue$iv;
        endTemporarySpeedBoost();
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            PlayerUiState it = (PlayerUiState) prevValue$iv;
            boolean newLocked = !it.isControlsLocked();
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                String str = "Controls lock: " + newLocked;
            }
            nextValue$iv = PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, newLocked, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -262145);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void playOrReplay() {
        if (((PlaybackState) this.platformPlayer.getState().getValue()).isEnded()) {
            cancelCountdown();
            this.automaticAdvanceRequested = false;
            this.countdownCancelled = false;
            this.platformPlayer.seekTo(0L);
        }
        this.platformPlayer.play();
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$bindCastPlayback$1, reason: invalid class name */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$bindCastPlayback$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {2202}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$bindCastPlayback$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ StateFlow<CastPlaybackState> $remote;
        private /* synthetic */ PlayerViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(StateFlow<CastPlaybackState> stateFlow, PlayerViewModel $receiver, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$remote = stateFlow;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass1(this.$remote, this.this$0, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    StateFlow<CastPlaybackState> stateFlow = this.$remote;
                    final PlayerViewModel playerViewModel = this.this$0;
                    this.label = 1;
                    if (stateFlow.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel.bindCastPlayback.1.1
                        private Object emit$1ee3e1c7$7e265436(CastPlaybackState it) {
                            playerViewModel.updateCastState(it);
                            return Unit.INSTANCE;
                        }

                        public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            playerViewModel.updateCastState((CastPlaybackState) value);
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void bindCastPlayback(StateFlow<CastPlaybackState> remote) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Job job = this.castObservation;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.castObservation = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(remote, this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCastingActive() {
        return this.castPlayback.getPhase().getOwnsPlayback();
    }

    private final long getCastPositionMs() {
        return this.castPlayback.getPositionMs();
    }

    private final long getCastDurationMs() {
        return this.castPlayback.getDurationMs();
    }

    public final void play() {
        this.platformPlayer.play();
    }

    public final void pause() {
        endTemporarySpeedBoost();
        this.platformPlayer.pause();
    }

    public final void cancelPendingAdOnExit() {
        Object prevValue$iv;
        Object nextValue$iv;
        this.playbackErrorDuringAd = null;
        Job job = this.pendingAdStart;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.pendingAdStart = null;
        if (this.adSessionToken != null) {
            AdManager adManager = this.adManager;
        }
        this.adSessionToken = null;
        this.adState = AdState.DONE;
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -50331649);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void setPlaybackSpeed(float speed) {
        Object prevValue$iv;
        Object nextValue$iv;
        endTemporarySpeedBoost();
        PlayerSessionPreferences playerSessionPreferences = PlayerSessionPreferences.INSTANCE;
        PlayerSessionPreferences.retainPlaybackSpeed(speed);
        this.platformPlayer.setPlaybackSpeed(speed);
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, speed, false, false, false, false, false, false, null, false, false, -4194305);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    private void beginTemporarySpeedBoost() {
        Object prevValue$iv;
        Object nextValue$iv;
        PlayerUiState ui = (PlayerUiState) this._uiState.getValue();
        PlaybackState playback = (PlaybackState) this.platformPlayer.getState().getValue();
        if (this.isCleared || ui.isSpeedBoostActive() || ui.isControlsLocked() || ui.isLoading() || ui.getStreamUrl() == null || ui.getError() != null || ui.isAdPending() || ui.getAdInProgress() || ui.isAdBlockerDetected() || isCastingActive() || !playback.isPlaying() || playback.isEnded()) {
            return;
        }
        temporarySpeedOwner = this.speedBoostToken;
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, true, false, false, false, false, false, null, false, false, -8388609);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        this.platformPlayer.setPlaybackSpeed(2.0f);
    }

    private void endTemporarySpeedBoost() {
        Object prevValue$iv;
        Object nextValue$iv;
        if (((PlayerUiState) this._uiState.getValue()).isSpeedBoostActive()) {
            MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv = mutableStateFlow.getValue();
                nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -8388609);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
            if (temporarySpeedOwner == this.speedBoostToken) {
                temporarySpeedOwner = null;
                this.platformPlayer.setPlaybackSpeed(((PlayerUiState) this._uiState.getValue()).getPlaybackSpeed());
            }
        }
    }

    private final void restoreSessionPlaybackSpeed() {
        PlayerSessionPreferences playerSessionPreferences = PlayerSessionPreferences.INSTANCE;
        setPlaybackSpeed(PlayerSessionPreferences.getPlaybackSpeed());
    }

    public final void setAnime4KQuality(String qualityKey) {
        Object prevValue$iv;
        Object nextValue$iv;
        Intrinsics.checkNotNullParameter(qualityKey, "qualityKey");
        this.platformPlayer.setAnime4KQuality(qualityKey);
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, qualityKey, false, false, -536870913);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    public final void seekTo(long positionMs) {
        this.localSeekWasRequested = true;
        this.platformPlayer.seekTo(positionMs);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x011a  */
    /* JADX WARN: Code duplicated, block: B:32:0x011e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0120 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object castStartPositionMs(Continuation<? super Long> continuation) {
        C04071 c04071;
        PlayerUiState identity;
        Object objRestoreProgress;
        long jLongValue;
        PlayerUiState current;
        Long lBoxLong;
        boolean z;
        if (continuation instanceof C04071) {
            C04071 c04072 = (C04071) continuation;
            c04071 = c04072;
            if ((c04072.label & Integer.MIN_VALUE) != 0) {
                c04071.label -= Integer.MIN_VALUE;
            } else {
                c04071 = new C04071(continuation);
            }
        } else {
            c04071 = new C04071(continuation);
        }
        Object $result = c04071.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04071.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                identity = (PlayerUiState) this._uiState.getValue();
                long position = RangesKt.coerceAtLeast(this.platformPlayer.snapshotPositionMs(), 0L);
                if (position > 0 || this.localSeekWasRequested || ((PlaybackState) this.platformPlayer.getState().getValue()).isEnded()) {
                    jLongValue = position;
                } else {
                    C04071 c04073 = c04071;
                    c04073.L$0$5f790d9c = identity;
                    c04071.J$0 = position;
                    c04071.label = 1;
                    objRestoreProgress = restoreProgress(c04073);
                    if (objRestoreProgress == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    jLongValue = ((Number) objRestoreProgress).longValue();
                }
                long start = jLongValue;
                current = (PlayerUiState) this._uiState.getValue();
                lBoxLong = Boxing.boxLong(start);
                lBoxLong.longValue();
                if (current.getAnimeId() != identity.getAnimeId() && current.getEpisodeNumber() == identity.getEpisodeNumber() && Intrinsics.areEqual(current.getSelectedLanguage(), identity.getSelectedLanguage())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return lBoxLong;
                }
                return null;
            case 1:
                long j = c04071.J$0;
                identity = c04071.L$0$5f790d9c;
                ResultKt.throwOnFailure($result);
                objRestoreProgress = $result;
                jLongValue = ((Number) objRestoreProgress).longValue();
                long start2 = jLongValue;
                current = (PlayerUiState) this._uiState.getValue();
                lBoxLong = Boxing.boxLong(start2);
                lBoxLong.longValue();
                if (current.getAnimeId() != identity.getAnimeId()) {
                    z = false;
                } else {
                    z = false;
                }
                if (z) {
                    return lBoxLong;
                }
                return null;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    protected final void onCleared() {
        endTemporarySpeedBoost();
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
            String str = "❌ DESTROYED — route=" + this.route + " (anime=" + this.initialAnimeId + ", ep=" + this.initialEpisodeNumber + ", lang=" + this.initialLanguageCode + ")";
        }
        this.isCleared = true;
        this.networkMonitor.stopMonitoring();
        super.onCleared();
        if (!this.savedProgressBeforeDesktopStop) {
            saveProgress();
        }
        this.platformPlayer.setAnime4KQuality("OFF");
        cancelPendingAdOnExit();
        this.pendingServerFallback = null;
        Job job = this.extractionJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.backgroundExtractionJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.sameLanguageBackgroundExtractionJob;
        if (job3 != null) {
            Job.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        Job job4 = this.fallbackExtractionJob;
        if (job4 != null) {
            Job.cancel$default(job4, (CancellationException) null, 1, (Object) null);
        }
        Job job5 = this.linkRecoveryJob;
        if (job5 != null) {
            Job.cancel$default(job5, (CancellationException) null, 1, (Object) null);
        }
        Job job6 = this.countdownJob;
        if (job6 != null) {
            Job.cancel$default(job6, (CancellationException) null, 1, (Object) null);
        }
    }

    private final boolean shouldLoadAd(AppSettings settings) {
        EpisodeAdDecision episodeAdDecision;
        boolean isAdExempt = isExemptFromEpisodeAds();
        boolean adRewarded = ((PlayerUiState) this._uiState.getValue()).getAdRewarded();
        boolean pointUnlocked = ((PlayerUiState) this._uiState.getValue()).getPointUnlocked();
        boolean adBlockerDetected = ((PlayerUiState) this._uiState.getValue()).isAdBlockerDetected();
        int episodeId = ((PlayerUiState) this._uiState.getValue()).getEpisodeId();
        boolean isGateRewarded = this.episodeAdGateManager.isAdRewarded(episodeId);
        boolean showAdNext = this.episodeAdGateManager.shouldShowAdNext(settings.getShowAdNext());
        EpisodeAdFrequency adFrequency = settings.getEpisodeAdFrequency();
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
        BaseLogger baseLogger2 = this.log;
        baseLogger2.getTag();
        BaseLogger this_$iv$iv2 = baseLogger2;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "  isAdExempt=" + isAdExempt;
        }
        BaseLogger baseLogger3 = this.log;
        baseLogger3.getTag();
        BaseLogger this_$iv$iv3 = baseLogger3;
        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str2 = "  adRewarded(UiState from DB)=" + adRewarded;
        }
        BaseLogger baseLogger4 = this.log;
        baseLogger4.getTag();
        BaseLogger this_$iv$iv4 = baseLogger4;
        if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str3 = "  isGateRewarded=" + isGateRewarded;
        }
        BaseLogger baseLogger5 = this.log;
        baseLogger5.getTag();
        BaseLogger this_$iv$iv5 = baseLogger5;
        if (this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str4 = "  pointUnlocked(local DB)=" + pointUnlocked;
        }
        BaseLogger baseLogger6 = this.log;
        baseLogger6.getTag();
        BaseLogger this_$iv$iv6 = baseLogger6;
        if (this_$iv$iv6.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str5 = "  showAdNext=" + showAdNext;
        }
        BaseLogger baseLogger7 = this.log;
        baseLogger7.getTag();
        BaseLogger this_$iv$iv7 = baseLogger7;
        if (this_$iv$iv7.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str6 = "  episodeAdFrequency=" + adFrequency;
        }
        BaseLogger baseLogger8 = this.log;
        baseLogger8.getTag();
        BaseLogger this_$iv$iv8 = baseLogger8;
        if (this_$iv$iv8.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str7 = "  adBlockerDetected=" + adBlockerDetected;
        }
        BaseLogger baseLogger9 = this.log;
        baseLogger9.getTag();
        BaseLogger this_$iv$iv9 = baseLogger9;
        if (this_$iv$iv9.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str8 = "  episodeId=" + episodeId;
        }
        Intrinsics.checkNotNullParameter(adFrequency, "frequency");
        if (!((adBlockerDetected || isAdExempt || adRewarded || isGateRewarded || pointUnlocked) ? false : true)) {
            episodeAdDecision = EpisodeAdDecision.EXEMPT;
        } else if (adFrequency == EpisodeAdFrequency.EVERY_EPISODE || showAdNext) {
            episodeAdDecision = EpisodeAdDecision.SHOW;
        } else {
            episodeAdDecision = EpisodeAdDecision.SKIP_ALTERNATE_TURN;
        }
        EpisodeAdDecision decision = episodeAdDecision;
        BaseLogger baseLogger10 = this.log;
        baseLogger10.getTag();
        BaseLogger this_$iv$iv10 = baseLogger10;
        if (this_$iv$iv10.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str9 = "  → adDecision=" + decision + " (frequency=" + adFrequency + ")";
        }
        if (decision == EpisodeAdDecision.SKIP_ALTERNATE_TURN) {
            this.episodeAdGateManager.markAlternateTurnSkipped();
        }
        return decision == EpisodeAdDecision.SHOW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadAdIfNeeded(AppSettings settings) {
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "loadAdIfNeeded() — adState=" + this.adState;
        }
        if (this.adState != AdState.IDLE) {
            BaseLogger baseLogger2 = this.log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                String str2 = "  ⏭️ Ignorando — adState=" + this.adState + " (no es IDLE)";
                return;
            }
            return;
        }
        this.adState = AdState.LOADING;
        BaseLogger baseLogger3 = this.log;
        baseLogger3.getTag();
        BaseLogger this_$iv$iv3 = baseLogger3;
        this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug);
        AdManager adManager = this.adManager;
        startAdIfRequired(settings);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$loadAdIfNeeded$6, reason: invalid class name */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$loadAdIfNeeded$6.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {2407}, nl = {2409}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$loadAdIfNeeded$6", v = 2)
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ AppSettings $settings;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(AppSettings $settings, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$settings = $settings;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new AnonymousClass6(this.$settings, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AdManager unused = PlayerViewModel.this.adManager;
            PlayerViewModel.this.pendingAdStart = null;
            PlayerViewModel playerViewModel = PlayerViewModel.this;
            AppSettings appSettings = PlayerViewModel.this.cachedSettings;
            if (appSettings == null) {
                appSettings = this.$settings;
            }
            playerViewModel.startAdIfRequired(appSettings);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startAdIfRequired(AppSettings settings) {
        Object prevValue$iv;
        Object nextValue$iv;
        Object prevValue$iv2;
        Object nextValue$iv2;
        if (!shouldLoadAd(settings)) {
            this.adState = AdState.DONE;
            MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
            do {
                prevValue$iv2 = mutableStateFlow.getValue();
                nextValue$iv2 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv2, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -16777217);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv2, nextValue$iv2));
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
            if (this.playbackErrorDuringAd != null) {
                resumeAfterAd$KawaiiAnimesKMP_composeApp();
                return;
            }
            return;
        }
        MutableStateFlow<PlayerUiState> mutableStateFlow2 = this._uiState;
        do {
            prevValue$iv = mutableStateFlow2.getValue();
            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, true, false, false, false, false, null, false, false, -16777217);
        } while (!mutableStateFlow2.compareAndSet(prevValue$iv, nextValue$iv));
        BaseLogger baseLogger2 = this.log;
        baseLogger2.getTag();
        BaseLogger this_$iv$iv2 = baseLogger2;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "  🚀 Cargando anuncio con AdManager (intento " + (this.adRetryCount + 1) + "/" + this.maxAdLoadAttempts + ")...";
        }
        int episodeId = ((PlayerUiState) this._uiState.getValue()).getEpisodeId();
        AdManager adManager = this.adManager;
        String token = AdManager.loadAd(AdPlacement.EPISODE, () -> {
            return startAdIfRequired$lambda$4(r2);
        }, () -> {
            return startAdIfRequired$lambda$5(r3, r4);
        }, () -> {
            return startAdIfRequired$lambda$6(r4, r5);
        }, (v2) -> {
            return startAdIfRequired$lambda$7(r5, r6, v2);
        }, AdManager::loadAd$lambda$0, () -> {
            return startAdIfRequired$lambda$8(r7);
        });
        this.adSessionToken = token;
    }

    private static final boolean startAdIfRequired$lambda$8(PlayerViewModel this$0) {
        return !this$0.isExemptFromEpisodeAds();
    }

    private static final Unit startAdIfRequired$lambda$4(PlayerViewModel this$0) {
        Object prevValue$iv;
        Object nextValue$iv;
        if (this$0.isCleared || ((PlayerUiState) this$0._uiState.getValue()).isOfflineMode()) {
            return Unit.INSTANCE;
        }
        this$0.endTemporarySpeedBoost();
        BaseLogger baseLogger = this$0.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "Ad iniciado (token=" + this$0.adSessionToken + ") — pausando player";
        }
        this$0.adState = AdState.SHOWING;
        MutableStateFlow<PlayerUiState> mutableStateFlow = this$0._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, true, true, false, false, false, null, false, false, -50331649);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        this$0.platformPlayer.pause();
        return Unit.INSTANCE;
    }

    private static final Unit startAdIfRequired$lambda$5(PlayerViewModel this$0, int $episodeId) {
        Object value;
        PlayerUiState playerUiStateCopy$default$d738bed;
        BaseLogger baseLogger = this$0.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "Recompensa confirmada (token=" + this$0.adSessionToken + ") — guardando adRewarded=true";
        }
        if ($episodeId > 0) {
            this$0.episodeAdGateManager.markAdRewarded($episodeId);
            MutableStateFlow<PlayerUiState> mutableStateFlow = this$0._uiState;
            do {
                value = mutableStateFlow.getValue();
                PlayerUiState playerUiState = (PlayerUiState) value;
                if (playerUiState.getEpisodeId() == $episodeId) {
                    playerUiStateCopy$default$d738bed = PlayerUiState.copy$default$d738bed(playerUiState, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, true, false, false, null, false, false, -67108865);
                } else {
                    playerUiStateCopy$default$d738bed = playerUiState;
                }
            } while (!mutableStateFlow.compareAndSet(value, playerUiStateCopy$default$d738bed));
        }
        return Unit.INSTANCE;
    }

    private static final Unit startAdIfRequired$lambda$6(PlayerViewModel this$0, int $episodeId) {
        Object prevValue$iv;
        Object nextValue$iv;
        BaseLogger baseLogger = this$0.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "Ad recompensado cerrado (token=" + this$0.adSessionToken + ")";
        }
        if (this$0.isCleared || ((PlayerUiState) this$0._uiState.getValue()).isOfflineMode()) {
            return Unit.INSTANCE;
        }
        if (((PlayerUiState) this$0._uiState.getValue()).getEpisodeId() != $episodeId) {
            BaseLogger baseLogger2 = this$0.log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                String str2 = "Ad completado para episodeId=" + $episodeId + ", pero el VM está en episodeId=" + ((PlayerUiState) this$0._uiState.getValue()).getEpisodeId() + ". No toco UI/player.";
            }
            return Unit.INSTANCE;
        }
        this$0.adState = AdState.DONE;
        this$0.adSessionToken = null;
        this$0.adRetryCount = 0;
        MutableStateFlow<PlayerUiState> mutableStateFlow = this$0._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, true, false, false, null, false, false, -117440513);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        this$0.resumeAfterAd$KawaiiAnimesKMP_composeApp();
        return Unit.INSTANCE;
    }

    private static final Unit startAdIfRequired$lambda$7(PlayerViewModel this$0, AppSettings $settings, AdFailure failure) {
        Object prevValue$iv;
        Object nextValue$iv;
        Object prevValue$iv2;
        Object nextValue$iv2;
        Object prevValue$iv3;
        Object nextValue$iv3;
        Intrinsics.checkNotNullParameter(failure, "failure");
        if (this$0.isCleared || ((PlayerUiState) this$0._uiState.getValue()).isOfflineMode()) {
            return Unit.INSTANCE;
        }
        BaseLogger baseLogger = this$0.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
            String str = "Ad finalizó sin recompensa: " + failure + " (token=" + this$0.adSessionToken + ")";
        }
        boolean wasShowing = this$0.adState == AdState.SHOWING;
        this$0.adSessionToken = null;
        AdRetryPolicy adRetryPolicy = AdRetryPolicy.INSTANCE;
        boolean zIsRetryableLoadFailure = AdRetryPolicy.isRetryableLoadFailure(failure, wasShowing);
        if (zIsRetryableLoadFailure && this$0.networkMonitor.isOfflineBeforePlayback()) {
            BaseLogger baseLogger2 = this$0.log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn);
            this$0.adState = AdState.IDLE;
            this$0.adRetryCount = 0;
            MutableStateFlow<PlayerUiState> mutableStateFlow = this$0._uiState;
            do {
                prevValue$iv3 = mutableStateFlow.getValue();
                nextValue$iv3 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv3, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -50331649);
            } while (!mutableStateFlow.compareAndSet(prevValue$iv3, nextValue$iv3));
            this$0.resumeAfterAd$KawaiiAnimesKMP_composeApp();
            return Unit.INSTANCE;
        }
        if (!zIsRetryableLoadFailure) {
            BaseLogger baseLogger3 = this$0.log;
            baseLogger3.getTag();
            BaseLogger this_$iv$iv3 = baseLogger3;
            if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                String str2 = "Terminal de anuncio (" + failure + "). Continuando al video sin encadenar otra carga.";
            }
            this$0.adState = AdState.DONE;
            this$0.adRetryCount = 0;
            MutableStateFlow<PlayerUiState> mutableStateFlow2 = this$0._uiState;
            do {
                prevValue$iv2 = mutableStateFlow2.getValue();
                nextValue$iv2 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv2, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -50331649);
            } while (!mutableStateFlow2.compareAndSet(prevValue$iv2, nextValue$iv2));
            this$0.resumeAfterAd$KawaiiAnimesKMP_composeApp();
        } else {
            this$0.adRetryCount++;
            AdRetryPolicy adRetryPolicy2 = AdRetryPolicy.INSTANCE;
            if (AdRetryPolicy.shouldRetry(this$0.adRetryCount, this$0.maxAdLoadAttempts)) {
                BaseLogger baseLogger4 = this$0.log;
                baseLogger4.getTag();
                BaseLogger this_$iv$iv4 = baseLogger4;
                if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                    String str3 = "Ad error en carga — intento " + this$0.adRetryCount + "/" + this$0.maxAdLoadAttempts + " falló; reintentando";
                }
                this$0.adState = AdState.IDLE;
                AdManager adManager = this$0.adManager;
                this$0.loadAdIfNeeded($settings);
            } else {
                BaseLogger baseLogger5 = this$0.log;
                baseLogger5.getTag();
                BaseLogger this_$iv$iv5 = baseLogger5;
                if (this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                    String str4 = "Máximo de intentos (" + this$0.maxAdLoadAttempts + ") alcanzado — continuando sin ad";
                }
                this$0.adState = AdState.DONE;
                MutableStateFlow<PlayerUiState> mutableStateFlow3 = this$0._uiState;
                do {
                    prevValue$iv = mutableStateFlow3.getValue();
                    nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -50331649);
                } while (!mutableStateFlow3.compareAndSet(prevValue$iv, nextValue$iv));
                this$0.resumeAfterAd$KawaiiAnimesKMP_composeApp();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037  */
    private void resumeAfterAd$KawaiiAnimesKMP_composeApp() {
        PlaybackError error;
        Object prevValue$iv;
        Object nextValue$iv;
        DeferredPlaybackError deferredPlaybackError = this.playbackErrorDuringAd;
        if (deferredPlaybackError == null) {
            error = null;
        } else {
            DeferredPlaybackError deferredPlaybackError2 = Intrinsics.areEqual(deferredPlaybackError.getStreamUrl(), ((PlayerUiState) this._uiState.getValue()).getStreamUrl()) ? deferredPlaybackError : null;
            DeferredPlaybackError deferredPlaybackError3 = deferredPlaybackError2;
            if (deferredPlaybackError2 != null) {
                error = deferredPlaybackError3.getError();
            } else {
                error = null;
            }
        }
        PlaybackError playbackError = error;
        this.playbackErrorDuringAd = null;
        if (!this.networkMonitor.isOfflineBeforePlayback()) {
            if (playbackError != null) {
                onPlaybackError(playbackError.getCode(), playbackError.getMessage());
                return;
            } else {
                this.platformPlayer.play();
                return;
            }
        }
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            PlayerUiState it = (PlayerUiState) prevValue$iv;
            nextValue$iv = PlayerUiState.copy$default$d738bed(it, false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, new PlayerError.NoInternet(false), null, null, 0.0f, false, false, false, false, false, false, null, false, false, -1572868);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
        this.platformPlayer.pause();
        saveProgress();
    }

    private final void markEpisodeAdRewarded(int episodeId) {
        Object prevValue$iv;
        Object objCopy$default$d738bed;
        Object nextValue$iv;
        if (episodeId <= 0) {
            return;
        }
        this.episodeAdGateManager.markAdRewarded(episodeId);
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            PlayerUiState it = (PlayerUiState) prevValue$iv;
            if (it.getEpisodeId() == episodeId) {
                objCopy$default$d738bed = PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, true, false, false, null, false, false, -67108865);
            } else {
                objCopy$default$d738bed = it;
            }
            nextValue$iv = objCopy$default$d738bed;
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:24:0x0139  */
    /* JADX WARN: Code duplicated, block: B:36:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object updateCachedState(Continuation<? super Unit> continuation) {
        C04341 c04341;
        List cachedServers;
        Object objCachedLanguages;
        PlayerViewModel playerViewModel;
        String currentLang;
        Object servers;
        Set allCachedLangs;
        MutableStateFlow<PlayerUiState> mutableStateFlow;
        Object prevValue$iv;
        Collection destination$iv$iv;
        Object nextValue$iv;
        ResolvedServer server;
        if (continuation instanceof C04341) {
            C04341 c04342 = (C04341) continuation;
            c04341 = c04342;
            if ((c04342.label & Integer.MIN_VALUE) != 0) {
                c04341.label -= Integer.MIN_VALUE;
            } else {
                c04341 = new C04341(continuation);
            }
        } else {
            c04341 = new C04341(continuation);
        }
        Object $result = c04341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04341.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                currentLang = ((PlayerUiState) this._uiState.getValue()).getSelectedLanguage();
                playerViewModel = this;
                StreamCache streamCache = this.streamCache;
                C04341 c04343 = c04341;
                c04343.L$0 = SpillingKt.nullOutSpilledVariable(currentLang);
                c04341.L$1 = playerViewModel;
                c04341.label = 1;
                servers = streamCache.getServers(currentLang, c04343);
                if (servers == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cachedServers = playerViewModel.allowedResolvedServers((List) servers);
                StreamCache streamCache2 = this.streamCache;
                C04341 c04344 = c04341;
                c04344.L$0 = SpillingKt.nullOutSpilledVariable(currentLang);
                c04341.L$1 = cachedServers;
                c04341.label = 2;
                objCachedLanguages = streamCache2.cachedLanguages(c04344);
                if (objCachedLanguages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                allCachedLangs = (Set) objCachedLanguages;
                mutableStateFlow = this._uiState;
                do {
                    prevValue$iv = mutableStateFlow.getValue();
                    PlayerUiState playerUiState = (PlayerUiState) prevValue$iv;
                    List $this$filterNot$iv = cachedServers;
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterNot$iv) {
                        server = (ResolvedServer) element$iv$iv;
                        ServerAccessPolicy serverAccessPolicy = ServerAccessPolicy.INSTANCE;
                        if (!ServerAccessPolicy.isFallbackOnly(server.getServerName())) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState, false, null, null, null, null, (List) destination$iv$iv, null, null, allCachedLangs, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -289);
                } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            case 1:
                playerViewModel = (PlayerViewModel) c04341.L$1;
                currentLang = (String) c04341.L$0;
                ResultKt.throwOnFailure($result);
                servers = $result;
                cachedServers = playerViewModel.allowedResolvedServers((List) servers);
                StreamCache streamCache3 = this.streamCache;
                C04341 c04345 = c04341;
                c04345.L$0 = SpillingKt.nullOutSpilledVariable(currentLang);
                c04341.L$1 = cachedServers;
                c04341.label = 2;
                objCachedLanguages = streamCache3.cachedLanguages(c04345);
                if (objCachedLanguages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                allCachedLangs = (Set) objCachedLanguages;
                mutableStateFlow = this._uiState;
                do {
                    prevValue$iv = mutableStateFlow.getValue();
                    PlayerUiState playerUiState2 = (PlayerUiState) prevValue$iv;
                    List $this$filterNot$iv2 = cachedServers;
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        server = (ResolvedServer) element$iv$iv;
                        ServerAccessPolicy serverAccessPolicy2 = ServerAccessPolicy.INSTANCE;
                        if (!ServerAccessPolicy.isFallbackOnly(server.getServerName())) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState2, false, null, null, null, null, (List) destination$iv$iv, null, null, allCachedLangs, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -289);
                } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            case 2:
                cachedServers = (List) c04341.L$1;
                ResultKt.throwOnFailure($result);
                objCachedLanguages = $result;
                allCachedLangs = (Set) objCachedLanguages;
                mutableStateFlow = this._uiState;
                do {
                    prevValue$iv = mutableStateFlow.getValue();
                    PlayerUiState playerUiState3 = (PlayerUiState) prevValue$iv;
                    List $this$filterNot$iv3 = cachedServers;
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        server = (ResolvedServer) element$iv$iv;
                        ServerAccessPolicy serverAccessPolicy3 = ServerAccessPolicy.INSTANCE;
                        if (!ServerAccessPolicy.isFallbackOnly(server.getServerName())) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    nextValue$iv = PlayerUiState.copy$default$d738bed(playerUiState3, false, null, null, null, null, (List) destination$iv$iv, null, null, allCachedLangs, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -289);
                } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$startProgressTracking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$startProgressTracking$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {2591, 2646}, nl = {2592, 2647}, i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "Z$1", "J$0", "J$1", "F$0"}, n = {"completionWriteGate", "logCounter", "completionWriteGate", "ui", "settings", "nextEpisode", "logCounter", "isEndedFlag", "isPlayingFlag", "currentPosition", "currentDuration", "progress"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$startProgressTracking$1", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$startProgressTracking$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,2831:1\n71#2,2:2832\n73#2:2843\n71#2,2:2844\n73#2:2855\n71#2,2:2856\n73#2:2867\n71#2,2:2868\n73#2:2879\n71#2,2:2880\n73#2:2891\n31#3,9:2834\n31#3,9:2846\n31#3,9:2858\n31#3,9:2870\n31#3,9:2882\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$startProgressTracking$1\n*L\n2623#1:2832,2\n2623#1:2843\n2643#1:2844,2\n2643#1:2855\n2650#1:2856,2\n2650#1:2867\n2674#1:2868,2\n2674#1:2879\n2678#1:2880,2\n2678#1:2891\n2623#1:2834,9\n2643#1:2846,9\n2650#1:2858,9\n2674#1:2870,9\n2678#1:2882,9\n*E\n"})
    static final class C04331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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

        C04331(Continuation<? super C04331> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04331(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0453  */
        /* JADX WARN: Code duplicated, block: B:104:0x045b  */
        /* JADX WARN: Code duplicated, block: B:106:0x046a  */
        /* JADX WARN: Code duplicated, block: B:12:0x008a  */
        /* JADX WARN: Code duplicated, block: B:18:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:20:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:21:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:24:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:25:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:27:0x011a  */
        /* JADX WARN: Code duplicated, block: B:30:0x014b  */
        /* JADX WARN: Code duplicated, block: B:32:0x0181  */
        /* JADX WARN: Code duplicated, block: B:34:0x0195  */
        /* JADX WARN: Code duplicated, block: B:35:0x0199  */
        /* JADX WARN: Code duplicated, block: B:38:0x019f  */
        /* JADX WARN: Code duplicated, block: B:39:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:44:0x01cb  */
        /* JADX WARN: Code duplicated, block: B:46:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:48:0x01e2  */
        /* JADX WARN: Code duplicated, block: B:51:0x01fb  */
        /* JADX WARN: Code duplicated, block: B:63:0x02f3  */
        /* JADX WARN: Code duplicated, block: B:65:0x0322  */
        /* JADX WARN: Code duplicated, block: B:67:0x0334  */
        /* JADX WARN: Code duplicated, block: B:69:0x034a  */
        /* JADX WARN: Code duplicated, block: B:73:0x035e  */
        /* JADX WARN: Code duplicated, block: B:75:0x0368  */
        /* JADX WARN: Code duplicated, block: B:7:0x005f  */
        /* JADX WARN: Code duplicated, block: B:81:0x0389  */
        /* JADX WARN: Code duplicated, block: B:83:0x0391  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x0423 -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0458 -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x0467 -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x046a -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0087 -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x008e -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0095 -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00d6 -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0117 -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x01c4 -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x02a8 -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x031f -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0322 -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0347 -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x035b -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0374 -> B:5:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0377 -> B:5:0x0032). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:69:0x034a
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 1150
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel.C04331.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void startProgressTracking() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04331(null), 3, (Object) null);
    }

    private final void startCountdown(int durationSeconds, int nextEpisode) {
        long generation = this.countdownGeneration;
        this.countdownCancelled = false;
        Job job = this.countdownJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.countdownJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04321(durationSeconds, generation, this, nextEpisode, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$startCountdown$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$startCountdown$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {2699, 2715}, nl = {2696, 2717}, i = {0, 1}, s = {"I$0", "L$0"}, n = {"i", "playback"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$startCountdown$1", v = 2)
    @SourceDebugExtension({"SMAP\nPlayerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$startCountdown$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,2831:1\n230#2,5:2832\n230#2,5:2837\n230#2,5:2842\n*S KotlinDebug\n*F\n+ 1 PlayerViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$startCountdown$1\n*L\n2698#1:2832,5\n2705#1:2837,5\n2708#1:2842,5\n*E\n"})
    static final class C04321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int I$0;
        private Object L$0;
        private int label;
        private /* synthetic */ int $durationSeconds;
        private /* synthetic */ long $generation;
        private /* synthetic */ PlayerViewModel this$0;
        private /* synthetic */ int $nextEpisode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04321(int $durationSeconds, long $generation, PlayerViewModel $receiver, int $nextEpisode, Continuation<? super C04321> continuation) {
            super(2, continuation);
            this.$durationSeconds = $durationSeconds;
            this.$generation = $generation;
            this.this$0 = $receiver;
            this.$nextEpisode = $nextEpisode;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C04321(this.$durationSeconds, this.$generation, this.this$0, this.$nextEpisode, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0053  */
        /* JADX WARN: Code duplicated, block: B:16:0x005d A[Catch: all -> 0x0264, TRY_ENTER, TryCatch #0 {all -> 0x0264, blocks: (B:5:0x0028, B:8:0x0031, B:10:0x0040, B:16:0x005d, B:17:0x0065, B:19:0x00a9, B:25:0x00ce, B:26:0x00d4, B:28:0x00e3, B:36:0x010a, B:38:0x0127, B:40:0x012e, B:42:0x0135, B:43:0x013d, B:45:0x017e, B:51:0x019b, B:52:0x01a3, B:54:0x01e7, B:56:0x01fe, B:58:0x0212, B:57:0x0208, B:30:0x00ed, B:24:0x00ca, B:63:0x0246), top: B:79:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x00ce A[Catch: all -> 0x0264, LOOP:0: B:6:0x002d->B:25:0x00ce, LOOP_END, TryCatch #0 {all -> 0x0264, blocks: (B:5:0x0028, B:8:0x0031, B:10:0x0040, B:16:0x005d, B:17:0x0065, B:19:0x00a9, B:25:0x00ce, B:26:0x00d4, B:28:0x00e3, B:36:0x010a, B:38:0x0127, B:40:0x012e, B:42:0x0135, B:43:0x013d, B:45:0x017e, B:51:0x019b, B:52:0x01a3, B:54:0x01e7, B:56:0x01fe, B:58:0x0212, B:57:0x0208, B:30:0x00ed, B:24:0x00ca, B:63:0x0246), top: B:79:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x0100  */
        /* JADX WARN: Code duplicated, block: B:67:0x0259  */
        /* JADX WARN: Code duplicated, block: B:81:0x00c2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x0040 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:8:0x0031 A[Catch: all -> 0x0264, TryCatch #0 {all -> 0x0264, blocks: (B:5:0x0028, B:8:0x0031, B:10:0x0040, B:16:0x005d, B:17:0x0065, B:19:0x00a9, B:25:0x00ce, B:26:0x00d4, B:28:0x00e3, B:36:0x010a, B:38:0x0127, B:40:0x012e, B:42:0x0135, B:43:0x013d, B:45:0x017e, B:51:0x019b, B:52:0x01a3, B:54:0x01e7, B:56:0x01fe, B:58:0x0212, B:57:0x0208, B:30:0x00ed, B:24:0x00ca, B:63:0x0246), top: B:79:0x0009 }] */
        public final Object invokeSuspend(Object $result) {
            int i;
            Object prevValue$iv;
            Object nextValue$iv;
            Object prevValue$iv2;
            Object nextValue$iv2;
            MutableStateFlow $this$update$iv;
            Object prevValue$iv3;
            Object nextValue$iv3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        i = this.$durationSeconds;
                        while (i > 0) {
                            if (this.$generation != this.this$0.countdownGeneration) {
                                Object $result2 = Unit.INSTANCE;
                                if (this.$generation == this.this$0.countdownGeneration) {
                                    this.this$0.countdownJob = null;
                                }
                                return $result2;
                            }
                            $this$update$iv = this.this$0._uiState;
                            do {
                                prevValue$iv3 = $this$update$iv.getValue();
                                nextValue$iv3 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv3, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, Boxing.boxInt(i), 0.0f, false, false, false, false, false, false, null, false, false, -2097153);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv3, nextValue$iv3));
                            this.I$0 = i;
                            this.label = 1;
                            if (DelayKt.delay(1000L, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i--;
                        }
                        if (this.$generation == this.this$0.countdownGeneration || this.this$0.automaticAdvanceRequested) {
                            Unit unit = Unit.INSTANCE;
                            if (this.$generation == this.this$0.countdownGeneration) {
                                this.this$0.countdownJob = null;
                            }
                            return unit;
                        }
                        PlaybackState playback = (PlaybackState) this.this$0.platformPlayer.getState().getValue();
                        if (!this.this$0.isCastingActive() && !playback.isPlaying() && !playback.isEnded()) {
                            MutableStateFlow $this$update$iv2 = this.this$0._uiState;
                            do {
                                prevValue$iv2 = $this$update$iv2.getValue();
                                nextValue$iv2 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv2, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -2097153);
                            } while (!$this$update$iv2.compareAndSet(prevValue$iv2, nextValue$iv2));
                            Unit unit2 = Unit.INSTANCE;
                            if (this.$generation == this.this$0.countdownGeneration) {
                                this.this$0.countdownJob = null;
                            }
                            return unit2;
                        }
                        MutableStateFlow $this$update$iv3 = this.this$0._uiState;
                        do {
                            prevValue$iv = $this$update$iv3.getValue();
                            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, Boxing.boxInt(0), 0.0f, false, false, false, false, false, false, null, false, false, -2097153);
                        } while (!$this$update$iv3.compareAndSet(prevValue$iv, nextValue$iv));
                        this.this$0.automaticAdvanceRequested = true;
                        this.this$0.saveProgressAtPosition(0L, this.this$0.isCastingActive() ? PlayerViewModel.access$getCastDurationMs(this.this$0) : this.this$0.platformPlayer.snapshotDurationMs(), true);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(playback);
                        this.label = 2;
                        if (this.this$0.requestEpisodeChangeTargetInternal(this.$nextEpisode, this.$generation, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (this.$generation == this.this$0.countdownGeneration) {
                            this.this$0.countdownJob = null;
                        }
                        return Unit.INSTANCE;
                    case 1:
                        int i2 = this.I$0;
                        ResultKt.throwOnFailure($result);
                        i = i2 - 1;
                        while (i > 0) {
                            if (this.$generation != this.this$0.countdownGeneration) {
                                Object $result3 = Unit.INSTANCE;
                                if (this.$generation == this.this$0.countdownGeneration) {
                                    this.this$0.countdownJob = null;
                                }
                                return $result3;
                            }
                            $this$update$iv = this.this$0._uiState;
                            do {
                                prevValue$iv3 = $this$update$iv.getValue();
                                nextValue$iv3 = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv3, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, Boxing.boxInt(i), 0.0f, false, false, false, false, false, false, null, false, false, -2097153);
                            } while (!$this$update$iv.compareAndSet(prevValue$iv3, nextValue$iv3));
                            this.I$0 = i;
                            this.label = 1;
                            if (DelayKt.delay(1000L, (Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i--;
                        }
                        if (this.$generation == this.this$0.countdownGeneration) {
                            break;
                        }
                        Unit unit3 = Unit.INSTANCE;
                        if (this.$generation == this.this$0.countdownGeneration) {
                            this.this$0.countdownJob = null;
                        }
                        return unit3;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        if (this.$generation == this.this$0.countdownGeneration) {
                            this.this$0.countdownJob = null;
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                if (this.$generation == this.this$0.countdownGeneration) {
                    this.this$0.countdownJob = null;
                }
                throw th;
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void cancelCountdown() {
        Object prevValue$iv;
        Object nextValue$iv;
        Job job = this.countdownJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.countdownJob = null;
        this.countdownCancelled = true;
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            nextValue$iv = PlayerUiState.copy$default$d738bed((PlayerUiState) prevValue$iv, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -2097153);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeEpsilonRebuffering$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeEpsilonRebuffering$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {2736}, nl = {2745}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeEpsilonRebuffering$1", v = 2)
    static final class C04181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C04181(Continuation<? super C04181> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04181(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeEpsilonRebuffering$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PlayerViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeEpsilonRebuffering$1$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
        static final /* synthetic */ class C00501 extends AdaptedFunctionReference implements SuspendFunction, Function4<PlaybackState, PlayerUiState, NetworkState, Continuation<? super String>, Object> {
            C00501(PlayerViewModel playerViewModel) {
                super(4, playerViewModel, PlayerViewModel.class, "stalledEpsilonUrl", "stalledEpsilonUrl(Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerUiState;Lcom/darkdeveloper/kawaiianimes/domain/service/NetworkState;)Ljava/lang/String;", 4);
            }

            private Object invoke$3ec871c2(PlaybackState p0, PlayerUiState p1, NetworkState p2) {
                return PlayerViewModel.access$stalledEpsilonUrl((PlayerViewModel) ((AdaptedFunctionReference) this).receiver, p0, p1, p2);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object $completion) {
                return PlayerViewModel.access$stalledEpsilonUrl((PlayerViewModel) ((AdaptedFunctionReference) this).receiver, (PlaybackState) p1, (PlayerUiState) p2, (NetworkState) p3);
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FlowKt.collectLatest(FlowKt.distinctUntilChanged(FlowKt.combine(PlayerViewModel.this.getPlaybackState(), PlayerViewModel.this.getUiState(), PlayerViewModel.this.networkMonitor.getState(), new C00501(PlayerViewModel.this))), new AnonymousClass2(PlayerViewModel.this, null), (Continuation) this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeEpsilonRebuffering$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: PlayerViewModel.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observeEpsilonRebuffering$1$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "url", ""})
        @DebugMetadata(f = "PlayerViewModel.kt", l = {2738}, nl = {2739}, i = {0}, s = {"L$0"}, n = {"url"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observeEpsilonRebuffering$1$2", v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ PlayerViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(PlayerViewModel $receiver, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = value;
                return anonymousClass2;
            }

            private Object invoke(String p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                String url = (String) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        if (url == null) {
                            return Unit.INSTANCE;
                        }
                        this.L$0 = url;
                        this.label = 1;
                        if (DelayKt.delay(20000L, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (Intrinsics.areEqual(PlayerViewModel.access$stalledEpsilonUrl(this.this$0, (PlaybackState) this.this$0.getPlaybackState().getValue(), (PlayerUiState) this.this$0.getUiState().getValue(), (NetworkState) this.this$0.networkMonitor.getState().getValue()), url) && this.this$0.pendingServerFallback == null && !this.this$0.isCastingActive()) {
                    AdManager unused = this.this$0.adManager;
                    this.this$0.platformPlayer.pause();
                    this.this$0.onPlaybackError(-3, "Épsilon lleva 20 segundos sin poder continuar el vídeo.");
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((String) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void observeEpsilonRebuffering() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04181(null), 3, (Object) null);
    }

    private static String stalledEpsilonUrl(PlaybackState playback, PlayerUiState ui, NetworkState network) {
        String streamUrl;
        if (playback.isWaitingForMedia() && playback.isBuffering() && !playback.isPlaying() && playback.getError() == null && !playback.isEnded() && !ui.isOfflineMode() && ui.getError() == null && !ui.isLoading() && !ui.isAdPending() && !ui.getAdInProgress() && !ui.isAdBlockerDetected()) {
            if ((network.isDetermined() && !network.isAvailable() && network.getTransport() == NetworkTransport.NONE) || (streamUrl = ui.getStreamUrl()) == null) {
                return null;
            }
            ResolvedServer currentServer = ui.getCurrentServer();
            if (StringsKt.equals(currentServer != null ? currentServer.getServerName() : null, "Epsilon", true)) {
                return streamUrl;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observePlaybackErrors$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlayerViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerViewModel$observePlaybackErrors$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlayerViewModel.kt", l = {2764}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$observePlaybackErrors$1", v = 2)
    static final class C04201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        C04201(Continuation<? super C04201> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlayerViewModel.this.new C04201(continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    StateFlow<PlaybackState> state = PlayerViewModel.this.platformPlayer.getState();
                    final PlayerViewModel playerViewModel = PlayerViewModel.this;
                    this.label = 1;
                    if (state.collect(new FlowCollector() { // from class: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel.observePlaybackErrors.1.1
                        private Object emit$5f148b98$da8c777(PlaybackState state2) {
                            Object prevValue$iv;
                            Object objCopy$default$d738bed;
                            Object nextValue$iv;
                            if (state2.isPlaying() && state2.getError() == null) {
                                MutableStateFlow $this$update$iv = playerViewModel._uiState;
                                do {
                                    prevValue$iv = $this$update$iv.getValue();
                                    PlayerUiState ui = (PlayerUiState) prevValue$iv;
                                    if (ui.isLoading() && ui.getStreamUrl() != null) {
                                        objCopy$default$d738bed = PlayerUiState.copy$default$d738bed(ui, false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -4);
                                    } else {
                                        objCopy$default$d738bed = ui;
                                    }
                                    nextValue$iv = objCopy$default$d738bed;
                                } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                                playerViewModel.linkExpirationRetryCount = 0;
                                playerViewModel.manifestRecoveryRetryCount = 0;
                            }
                            PlaybackError err = state2.getError();
                            if (err == null) {
                                return Unit.INSTANCE;
                            }
                            playerViewModel.platformPlayer.clearError();
                            playerViewModel.onPlaybackError(err.getCode(), err.getMessage());
                            return Unit.INSTANCE;
                        }

                        public final /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            Object value2;
                            PlayerUiState playerUiStateCopy$default$d738bed;
                            PlaybackState playbackState = (PlaybackState) value;
                            if (playbackState.isPlaying() && playbackState.getError() == null) {
                                MutableStateFlow mutableStateFlow = playerViewModel._uiState;
                                do {
                                    value2 = mutableStateFlow.getValue();
                                    PlayerUiState playerUiState = (PlayerUiState) value2;
                                    if (playerUiState.isLoading() && playerUiState.getStreamUrl() != null) {
                                        playerUiStateCopy$default$d738bed = PlayerUiState.copy$default$d738bed(playerUiState, false, "", null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -4);
                                    } else {
                                        playerUiStateCopy$default$d738bed = playerUiState;
                                    }
                                } while (!mutableStateFlow.compareAndSet(value2, playerUiStateCopy$default$d738bed));
                                playerViewModel.linkExpirationRetryCount = 0;
                                playerViewModel.manifestRecoveryRetryCount = 0;
                            }
                            PlaybackError error = playbackState.getError();
                            if (error == null) {
                                return Unit.INSTANCE;
                            }
                            playerViewModel.platformPlayer.clearError();
                            playerViewModel.onPlaybackError(error.getCode(), error.getMessage());
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void observePlaybackErrors() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new C04201(null), 3, (Object) null);
    }

    private void toggleVideoScale() {
        Object prevValue$iv;
        Object nextValue$iv;
        MutableStateFlow<PlayerUiState> mutableStateFlow = this._uiState;
        do {
            prevValue$iv = mutableStateFlow.getValue();
            PlayerUiState it = (PlayerUiState) prevValue$iv;
            VideoScaleMode videoScaleMode = it.getVideoScaleMode();
            EnumEntries<VideoScaleMode> entries = VideoScaleMode.getEntries();
            VideoScaleMode next = (VideoScaleMode) entries.get((videoScaleMode.ordinal() + 1) % entries.size());
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                String str = "Video scale: " + it.getVideoScaleMode().getLabel() + " → " + next.getLabel();
            }
            PlayerSessionPreferences playerSessionPreferences = PlayerSessionPreferences.INSTANCE;
            PlayerSessionPreferences.retainVideoScaleMode(next);
            nextValue$iv = PlayerUiState.copy$default$d738bed(it, false, null, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, next, false, null, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -131073);
        } while (!mutableStateFlow.compareAndSet(prevValue$iv, nextValue$iv));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ResolvedServer> allowedResolvedServers(List<ResolvedServer> servers) {
        List<ResolvedServer> $this$filterTo$iv$iv = servers;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            ResolvedServer it = (ResolvedServer) element$iv$iv;
            if (isPlaybackServerAllowed(it.getServerName()) && !hasPlaybackFailed(it.getServerName(), ((PlayerUiState) this._uiState.getValue()).getSelectedLanguage())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return CollectionsKt.sortedWith((List) destination$iv$iv, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.player.viewmodel.PlayerViewModel$allowedResolvedServers$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                ResolvedServer it2 = (ResolvedServer) t;
                ServerAccessPolicy serverAccessPolicy = ServerAccessPolicy.INSTANCE;
                Boolean boolValueOf = Boolean.valueOf(ServerAccessPolicy.isFallbackOnly(it2.getServerName()));
                ResolvedServer it3 = (ResolvedServer) t2;
                ServerAccessPolicy serverAccessPolicy2 = ServerAccessPolicy.INSTANCE;
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(ServerAccessPolicy.isFallbackOnly(it3.getServerName())));
            }
        });
    }

    public final void saveProgress() {
        Integer countdownSeconds = ((PlayerUiState) this._uiState.getValue()).getCountdownSeconds();
        boolean completedByCountdown = countdownSeconds != null && countdownSeconds.intValue() == 0;
        if (!isCastingActive()) {
            saveProgressInternal(this.platformPlayer.snapshotPositionMs(), this.platformPlayer.snapshotDurationMs(), ((PlaybackState) this.platformPlayer.getState().getValue()).isEnded() || completedByCountdown);
        } else if (this.castPlayback.getDurationMs() > 0) {
            saveProgressInternal(this.castPlayback.getPositionMs(), this.castPlayback.getDurationMs(), this.castPlayback.isFinished() || completedByCountdown);
        }
    }

    public final void updateCastState(CastPlaybackState remote) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        PlayerUiState ui = (PlayerUiState) this._uiState.getValue();
        if (remote.matchesMedia(ui.getAnimeId(), ui.getEpisodeNumber(), ui.getSelectedLanguage())) {
            CastPlaybackState previous = this.castPlayback;
            if (previous.getPhase().getOwnsPlayback() && !remote.getPhase().getOwnsPlayback()) {
                if (previous.isFinished()) {
                    saveProgressAtPosition(0L, previous.getDurationMs(), true);
                } else if (remote.getPositionMs() > 0) {
                    this.platformPlayer.seekTo(remote.getPositionMs());
                    saveProgressAtPosition(remote.getPositionMs(), remote.getDurationMs(), false);
                }
            }
            this.castPlayback = remote;
            if (remote.getPhase().getOwnsPlayback()) {
                endTemporarySpeedBoost();
                this.platformPlayer.pause();
            }
            if (this.castCheckpoint.shouldSave(previous, remote)) {
                saveProgressAtPosition(remote.getPositionMs(), remote.getDurationMs(), false);
            }
            if (!remote.getPhase().getOwnsPlayback() || remote.getCanStartCountdown() || remote.isFinished() || this.countdownJob == null) {
                return;
            }
            cancelCountdown();
            this.countdownCancelled = false;
        }
    }

    public static final /* synthetic */ Object access$extractForPlayback(PlayerViewModel $this, ServerPlayer server, Continuation $completion) {
        ServerAccessPolicy serverAccessPolicy = ServerAccessPolicy.INSTANCE;
        return ServerAccessPolicy.isFallbackOnly(server.getServerName()) ? $this.extractorService.extractPlaybackFallback(server, $completion) : $this.extractorService.extractStream(server, $completion);
    }

    public static final /* synthetic */ void access$observeDownloadedLanguages(PlayerViewModel $this, int animeId, int episodeNumber, long generation) {
        $this.downloadedLanguagesJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope($this), (CoroutineContext) null, (CoroutineStart) null, $this.new C04171(animeId, episodeNumber, generation, null), 3, (Object) null);
    }

    public static final /* synthetic */ void access$launchBackgroundExtractionForLanguages(PlayerViewModel $this, int animeId, int episodeNumber, List languages) {
        Job job = $this.backgroundExtractionJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        $this.backgroundExtractionJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope($this), (CoroutineContext) null, (CoroutineStart) null, $this.new C04101(languages, animeId, episodeNumber, null), 3, (Object) null);
    }

    public static final /* synthetic */ void access$stopUnauthorizedDownload(PlayerViewModel $this) {
        Object value;
        $this.countdownGeneration++;
        Job job = $this.countdownJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = $this.offlineLanguagesJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        $this.platformPlayer.stop();
        MutableStateFlow<PlayerUiState> mutableStateFlow = $this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, PlayerUiState.copy$default$d738bed((PlayerUiState) value, false, null, null, null, null, null, null, CollectionsKt.emptyList(), null, SetsKt.emptySet(), 0, 0, 0, null, null, null, null, null, false, PlayerError.OfflineVipRequired.INSTANCE, null, null, 0.0f, false, false, false, false, false, false, null, false, false, -2622102)));
    }

    public static final /* synthetic */ void access$restoreSessionPlaybackSpeed(PlayerViewModel $this) {
        PlayerSessionPreferences playerSessionPreferences = PlayerSessionPreferences.INSTANCE;
        $this.setPlaybackSpeed(PlayerSessionPreferences.getPlaybackSpeed());
    }

    public static final /* synthetic */ void access$observeLanguagesFromDownload(PlayerViewModel $this, int animeId, int episodeNumber, long generation, Set downloadedLanguages) {
        $this.offlineLanguagesJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope($this), (CoroutineContext) null, (CoroutineStart) null, $this.new C04191(animeId, episodeNumber, generation, downloadedLanguages, null), 3, (Object) null);
    }

    public static final /* synthetic */ void access$markAsViewed(PlayerViewModel $this) {
        if ($this.hasMarkedViewed) {
            return;
        }
        $this.hasMarkedViewed = true;
        PlayerUiState playerUiState = (PlayerUiState) $this._uiState.getValue();
        if (playerUiState.getEpisodeId() <= 0 || playerUiState.getAnimeId() <= 0) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope($this), (CoroutineContext) null, (CoroutineStart) null, new C04161(playerUiState, $this, null), 3, (Object) null);
    }

    public static final /* synthetic */ boolean access$canStreamFromDownload(PlayerViewModel $this, PlayerUiState state) {
        if ($this.premiumEntitlement.hasValidEntitlement() || state.getPointUnlocked()) {
            return true;
        }
        return !getRequiresDesktopUnlock() && state.getAdRewarded();
    }

    public static final /* synthetic */ void access$launchBackgroundExtractionForServers(PlayerViewModel $this, List servers, String language) {
        int animeId = ((PlayerUiState) $this._uiState.getValue()).getAnimeId();
        int episodeNumber = ((PlayerUiState) $this._uiState.getValue()).getEpisodeNumber();
        Job job = $this.sameLanguageBackgroundExtractionJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = $this.fallbackExtractionJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        $this.sameLanguageBackgroundExtractionJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope($this), (CoroutineContext) null, (CoroutineStart) null, $this.new C04111(servers, animeId, episodeNumber, language, null), 3, (Object) null);
    }

    public static final /* synthetic */ Object access$refreshCacheSilently(PlayerViewModel $this, Continuation $completion) {
        List<ServerPlayer> listAllowedPlayerServers = $this.allowedPlayerServers($this.rawServers);
        PlayerUiState playerUiState = (PlayerUiState) $this._uiState.getValue();
        long j = $this.countdownGeneration;
        if (listAllowedPlayerServers.isEmpty()) {
            return Unit.INSTANCE;
        }
        Job job = $this.backgroundExtractionJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        $this.backgroundExtractionJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope($this), (CoroutineContext) null, (CoroutineStart) null, new PlayerViewModel$refreshCacheSilently$2(listAllowedPlayerServers, j, $this, playerUiState, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ long access$getCastDurationMs(PlayerViewModel $this) {
        return $this.castPlayback.getDurationMs();
    }

    public static final /* synthetic */ long access$getCastPositionMs(PlayerViewModel $this) {
        return $this.castPlayback.getPositionMs();
    }

    public static final /* synthetic */ void access$discardPendingAdIfExempt(PlayerViewModel $this) {
        if ($this.adState != AdState.LOADING || ((PlayerUiState) $this._uiState.getValue()).getAdInProgress() || !$this.isExemptFromEpisodeAds()) {
            return;
        }
        $this.cancelPendingAdOnExit();
        $this.resumeAfterAd$KawaiiAnimesKMP_composeApp();
    }

    public static final /* synthetic */ void access$startCountdown(PlayerViewModel $this, int durationSeconds, int nextEpisode) {
        long j = $this.countdownGeneration;
        $this.countdownCancelled = false;
        Job job = $this.countdownJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        $this.countdownJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope($this), (CoroutineContext) null, (CoroutineStart) null, new C04321(durationSeconds, j, $this, nextEpisode, null), 3, (Object) null);
    }

    public static final /* synthetic */ String access$stalledEpsilonUrl(PlayerViewModel $this, PlaybackState playback, PlayerUiState ui, NetworkState network) {
        String streamUrl;
        if (!playback.isWaitingForMedia() || !playback.isBuffering() || playback.isPlaying() || playback.getError() != null || playback.isEnded() || ui.isOfflineMode() || ui.getError() != null || ui.isLoading() || ui.isAdPending() || ui.getAdInProgress() || ui.isAdBlockerDetected()) {
            return null;
        }
        if ((network.isDetermined() && !network.isAvailable() && network.getTransport() == NetworkTransport.NONE) || (streamUrl = ui.getStreamUrl()) == null) {
            return null;
        }
        ResolvedServer currentServer = ui.getCurrentServer();
        if (StringsKt.equals(currentServer != null ? currentServer.getServerName() : null, "Epsilon", true)) {
            return streamUrl;
        }
        return null;
    }
}
