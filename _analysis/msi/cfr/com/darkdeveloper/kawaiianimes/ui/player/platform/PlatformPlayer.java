/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  com.sun.jna.Callback
 *  com.sun.jna.CallbackReference
 *  com.sun.jna.Memory
 *  com.sun.jna.Native
 *  com.sun.jna.Pointer
 *  com.sun.jna.ptr.PointerByReference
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
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.InlineMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$BooleanRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CompletableDeferred
 *  kotlinx.coroutines.CompletableDeferredKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.ExecutorsKt
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.SupervisorKt
 *  kotlinx.coroutines.TimeoutKt
 *  kotlinx.coroutines.YieldKt
 *  kotlinx.coroutines.channels.Channel
 *  kotlinx.coroutines.channels.ChannelKt
 *  kotlinx.coroutines.channels.ChannelResult
 *  kotlinx.coroutines.channels.SendChannel
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.network.StreamingClientProfile;
import com.darkdeveloper.kawaiianimes.data.network.StreamingRequestPolicy;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.Anime4KAdaptivePolicy;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.Anime4KShaderManager;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.CglContext;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.GetProcAddressCallback;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.GlContextBridge;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.GlxContext;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.LibMpv;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.LibMpvKt;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvEvent;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvEventProperty;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvNamedValue;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvNodeValue;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.MpvRenderUpdateCallback;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.WglContext;
import com.darkdeveloper.kawaiianimes.ui.player.platform.Anime4KMeasuredPerformance;
import com.darkdeveloper.kawaiianimes.ui.player.platform.Anime4KVoPassSummary;
import com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopBufferPolicy;
import com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy;
import com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopMediaDiagnostics;
import com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopPlaybackBackend;
import com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopPlaybackPhase;
import com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopPlaybackRequest;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxGpuPlaybackRoute;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxGpuVendor;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxVideoAccelerationSupport;
import com.darkdeveloper.kawaiianimes.ui.player.platform.LinuxVideoDriverIssue;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackError;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackState;
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
import com.sun.jna.Callback;
import com.sun.jna.CallbackReference;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.PointerByReference;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferInt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import javax.swing.JPanel;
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
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.YieldKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u00aa\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u001a\u001a\u00020\u001bH\u0000\u00a2\u0006\u0002\b\u001cJ\u0010\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(H\u0002J\u0015\u0010h\u001a\u00020\u001b2\u0006\u0010i\u001a\u00020\u000eH\u0000\u00a2\u0006\u0002\bjJ\u001b\u0010\u0089\u0001\u001a\u00020\u00192\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u0018\u0010\u008c\u0001\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(H\u0082@\u00a2\u0006\u0003\u0010\u008d\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u00192\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u001f\u0010\u008f\u0001\u001a\u00020\u001b2\r\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0@H\u0082@\u00a2\u0006\u0003\u0010\u0091\u0001J\u001b\u0010\u0092\u0001\u001a\u00020\u00192\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u0010\u0010\u0093\u0001\u001a\u00020\u001bH\u0082@\u00a2\u0006\u0003\u0010\u0094\u0001J\u0012\u0010\u0095\u0001\u001a\u00020\u001b2\u0007\u0010\u0096\u0001\u001a\u00020lH\u0002J\t\u0010\u0097\u0001\u001a\u00020\u001bH\u0002J\u0012\u0010\u0098\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.H\u0002J\u001b\u0010\u0099\u0001\u001a\u00020\u001b2\u0007\u0010\u009a\u0001\u001a\u00020\u000e2\u0007\u0010\u009b\u0001\u001a\u00020\u000eH\u0002J%\u0010\u009c\u0001\u001a\u00020\u00192\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\b\u0010\u009d\u0001\u001a\u00030\u009e\u0001H\u0002J\u001b\u0010\u009f\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u001c\u0010\u00a0\u0001\u001a\u00030\u009e\u00012\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J#\u0010\u00a1\u0001\u001a\u0004\u0018\u00010(2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002\u00a2\u0006\u0003\u0010\u00a2\u0001J,\u0010\u00a3\u0001\u001a\u0004\u0018\u00010O2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\u0007\u0010\u00a4\u0001\u001a\u00020\u000eH\u0002\u00a2\u0006\u0003\u0010\u00a5\u0001J\u001b\u0010\u00a6\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u001b\u0010\u00a7\u0001\u001a\u00020\u00192\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u001b\u0010\u00a8\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J$\u0010\u00a9\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\u0007\u0010\u00aa\u0001\u001a\u000200H\u0002J\u0012\u0010\u00ab\u0001\u001a\u00020\u00192\u0007\u0010\u00ac\u0001\u001a\u00020\u0019H\u0002J:\u0010\u00ad\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\u0007\u0010\u00ae\u0001\u001a\u00020\u000e2\u0014\u0010\u00af\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00b0\u0001H\u0002J\t\u0010\u00b1\u0001\u001a\u00020\u0019H\u0002J\u0011\u0010\u00b2\u0001\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(H\u0002JI\u0010\u00b3\u0001\u001a\u00020\u001b2\u0007\u0010\u00b4\u0001\u001a\u00020\u000e2\u0016\b\u0002\u0010\u00af\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00b0\u00012\t\b\u0002\u0010\u00b5\u0001\u001a\u00020\u00192\t\b\u0002\u0010\u00b6\u0001\u001a\u00020(2\t\b\u0002\u0010\u00b7\u0001\u001a\u00020\u0019JL\u0010\u00b8\u0001\u001a\u00020\u001b2\u0007\u0010\u00b4\u0001\u001a\u00020\u000e2\u0014\u0010\u00af\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00b0\u00012\u0007\u0010\u00b5\u0001\u001a\u00020\u00192\u0007\u0010\u00b6\u0001\u001a\u00020(2\u0007\u0010\u00b7\u0001\u001a\u00020\u00192\u0007\u0010\u00b9\u0001\u001a\u00020\u0019H\u0002J3\u0010\u00ba\u0001\u001a\u00020\u001b2\u0007\u0010\u00b4\u0001\u001a\u00020\u000e2\u0016\b\u0002\u0010\u00af\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00b0\u00012\t\b\u0002\u0010\u00b5\u0001\u001a\u00020\u0019J7\u0010\u00bb\u0001\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(2\u0007\u0010\u00b5\u0001\u001a\u00020\u00192\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\t\b\u0002\u0010\u00bc\u0001\u001a\u00020\u0019H\u0002J7\u0010\u00bd\u0001\u001a\u0005\u0018\u0001H\u00be\u0001\"\u0005\b\u0000\u0010\u00be\u00012\u001b\u0010\u00bf\u0001\u001a\u0016\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u000200\u0012\u0005\u0012\u0003H\u00be\u00010\u00c0\u0001H\u0082\b\u00a2\u0006\u0003\u0010\u00c1\u0001J\u0007\u0010\u00c2\u0001\u001a\u00020\u001bJ\u0007\u0010\u00c3\u0001\u001a\u00020\u001bJ\u0007\u0010\u00c4\u0001\u001a\u00020(J\u0007\u0010\u00c5\u0001\u001a\u00020(J\u0010\u0010\u00c6\u0001\u001a\u00030\u00c7\u0001H\u0000\u00a2\u0006\u0003\b\u00c8\u0001J*\u0010\u00c9\u0001\u001a\u00020\u00192\u0007\u0010\u00ca\u0001\u001a\u00020n2\u0007\u0010\u00cb\u0001\u001a\u00020p2\u0007\u0010\u00cc\u0001\u001a\u00020pH\u0000\u00a2\u0006\u0003\b\u00cd\u0001J\u000f\u0010\u00ce\u0001\u001a\u00020\u0019H\u0000\u00a2\u0006\u0003\b\u00cf\u0001J\u0010\u0010\u00d0\u0001\u001a\u00020\u001b2\u0007\u0010\u00d1\u0001\u001a\u00020(J\u0010\u0010\u00d2\u0001\u001a\u00020\u001b2\u0007\u0010\u00d3\u0001\u001a\u00020UJ\u0010\u0010\u00d4\u0001\u001a\u00020p2\u0007\u0010\u00d5\u0001\u001a\u00020pJ\u0007\u0010\u00d6\u0001\u001a\u00020\u0019J\u0010\u0010\u00d7\u0001\u001a\u00020\u001b2\u0007\u0010\u00d8\u0001\u001a\u00020\u000eJ\t\u0010\u00d9\u0001\u001a\u00020\u001bH\u0002J\u0012\u0010\u00da\u0001\u001a\u00020\u001b2\u0007\u0010\u00db\u0001\u001a\u00020xH\u0002J?\u0010\u00dc\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\u0007\u0010\u00db\u0001\u001a\u00020x2\u0007\u0010\u00dd\u0001\u001a\u00020(2\u0007\u0010\u00de\u0001\u001a\u00020(2\u0007\u0010\u00df\u0001\u001a\u00020\u0019H\u0002J-\u0010\u00e0\u0001\u001a\u00020\u00192\u0007\u0010\u00dd\u0001\u001a\u00020(2\u0007\u0010\u00de\u0001\u001a\u00020(2\u0007\u0010\u00db\u0001\u001a\u00020x2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J-\u0010\u00e1\u0001\u001a\u00020\u00192\u0007\u0010\u00dd\u0001\u001a\u00020(2\u0007\u0010\u00de\u0001\u001a\u00020(2\u0007\u0010\u00db\u0001\u001a\u00020x2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J,\u0010\u00e2\u0001\u001a\u0004\u0018\u00010(2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\u0007\u0010\u00a4\u0001\u001a\u00020\u000eH\u0002\u00a2\u0006\u0003\u0010\u00e3\u0001J\u001e\u0010\u00e4\u0001\u001a\u0005\u0018\u00010\u00e5\u00012\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u0014\u0010\u00e6\u0001\u001a\u00020\u00192\t\b\u0002\u0010\u00e7\u0001\u001a\u00020\u0019H\u0002J\u0007\u0010\u00e8\u0001\u001a\u00020\u001bJ\u0012\u0010\u00e9\u0001\u001a\u00020\u001b2\u0007\u0010\u00ea\u0001\u001a\u00020\u0019H\u0002J\u0007\u0010\u00eb\u0001\u001a\u00020\u001bJ\u0007\u0010\u00ec\u0001\u001a\u00020\u001bJ\u000f\u0010\u00ed\u0001\u001a\u00020\u001bH\u0000\u00a2\u0006\u0003\b\u00ee\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\nX\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\nX\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\nX\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\fR\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000100X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u00010$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020(X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010?\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010@X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020(X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020(X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001b0MX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020OX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020(X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010W\u001a\u0004\u0018\u00010\u0019X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010XR\u000e\u0010Y\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\\\u001a\u0012\u0012\u0004\u0012\u00020\u000e0]j\b\u0012\u0004\u0012\u00020\u000e`^X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010_\u001a\u0012\u0012\u0004\u0012\u00020\u000e0]j\b\u0012\u0004\u0012\u00020\u000e`^X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010a\u001a\u0004\u0018\u00010bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020SX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010e\u001a\u0004\u0018\u00010fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010k\u001a\u0004\u0018\u00010lX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010m\u001a\u0004\u0018\u00010nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020pX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020pX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020SX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010s\u001a\u0004\u0018\u00010nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010t\u001a\u0004\u0018\u00010nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010u\u001a\u0004\u0018\u00010nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010v\u001a\u0004\u0018\u00010nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020xX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020xX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010z\u001a\u0004\u0018\u00010pX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010{R\u0012\u0010|\u001a\u0004\u0018\u00010pX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010{R\u000e\u0010}\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010~\u001a\u0004\u0018\u00010$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020pX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0015\u0010\u0085\u0001\u001a\u00030\u0086\u0001\u00a2\u0006\n\n\u0000\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\u00ca\u0001\u000e\b\u00f0\u0001\u0012\t\b\u00f1\u0001\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u00ef\u0001"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_warning", "", "warning", "getWarning$KawaiiAnimesKMP_composeApp", "_effectiveAnime4KQuality", "effectiveAnime4KQuality", "getEffectiveAnime4KQuality$KawaiiAnimesKMP_composeApp", "_anime4KMeasuredPerformance", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/Anime4KMeasuredPerformance;", "anime4KMeasuredPerformance", "getAnime4KMeasuredPerformance$KawaiiAnimesKMP_composeApp", "nativePlaybackDisabledForTests", "", "disableNativePlaybackForTests", "", "disableNativePlaybackForTests$KawaiiAnimesKMP_composeApp", "scope", "Lkotlinx/coroutines/CoroutineScope;", "lifecycleLock", "eventWaitLock", "playbackGeneration", "Ljava/util/concurrent/atomic/AtomicLong;", "prepareJob", "Lkotlinx/coroutines/Job;", "swapJob", "isPlaybackGenerationCurrent", "generation", "", "isMac", "isWindows", "isLinux", "useWidEmbedding", "lib", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;", "mpvHandle", "Lcom/sun/jna/Pointer;", "renderContext", "glContext", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GlContextBridge;", "glCallbackRef", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "eventJob", "renderJob", "glExecutor", "Ljava/util/concurrent/ExecutorService;", "isInitialized", "renderActive", "pendingSeekMs", "updateCallbackRef", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvRenderUpdateCallback;", "renderFrameSignal", "Lkotlinx/coroutines/channels/Channel;", "pendingRestoreSeekMs", "activeRestoreTargetMs", "playbackPhase", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopPlaybackPhase;", "pausedForCache", "seekingInProgress", "restoreSeekEventReceived", "restoreUsedPreviousKeyframe", "loadingTimeoutJob", "hlsProxy", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy;", "mpvReady", "Lkotlinx/coroutines/CompletableDeferred;", "currentCacheDurationSec", "", "lastPositionStatePublishNs", "lastLoggedPlaybackBackend", "recommendedDriverWarningShown", "Ljava/util/concurrent/atomic/AtomicBoolean;", "requestedPlaybackSpeed", "", "diagnosticPresentationMode", "diagnosticPresentationAccelerated", "Ljava/lang/Boolean;", "diagnosticPresentationInfo", "diagnosticDecoderBackend", "configuredHwdec", "discoveredLinuxVulkanDevices", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "attemptedLinuxVulkanDevices", "selectedLinuxVulkanDevice", "linuxPlaybackRouteOverride", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuPlaybackRoute;", "linuxGpuFallbackInProgress", "linuxGpuFallbackJob", "activePlaybackRequest", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopPlaybackRequest;", "currentWid", "recordDiagnosticSnapshot", "reason", "recordDiagnosticSnapshot$KawaiiAnimesKMP_composeApp", "videoImage", "Ljava/awt/image/BufferedImage;", "pixelBufMem", "Lcom/sun/jna/Memory;", "lastBufW", "", "lastBufH", "paintPending", "renderParamsMem", "sizeDataMem", "fmtStrMem", "strideDataMem", "currentQuality", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "requestedAnime4KQuality", "currentVideoHeight", "Ljava/lang/Integer;", "appliedAnime4KSourceHeight", "anime4KAdaptationGeneration", "anime4KAdaptationJob", "anime4KPausedForWarmup", "currentVolume", "isMuted", "glFboData", "glFlipData", "glRenderParams", "videoPanel", "Ljava/awt/Component;", "getVideoPanel", "()Ljava/awt/Component;", "attachMacPresentation", "mpv", "ctx", "ensureInitialized", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createGlRenderContext", "renderLoopGl", "frameSignal", "(Lkotlinx/coroutines/channels/Channel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSwRenderContext", "renderLoopSw", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishVideoFrame", "image", "requestVideoRepaint", "destroyFallbackRenderer", "captureLinuxVulkanDevice", "messagePrefix", "message", "scheduleLinuxGpuFallback", "backend", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopPlaybackBackend;", "eventLoop", "logPlaybackBackend", "readPositionMs", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;Lcom/sun/jna/Pointer;)Ljava/lang/Long;", "readDoubleProperty", "name", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;Lcom/sun/jna/Pointer;Ljava/lang/String;)Ljava/lang/Double;", "destroyNativeSession", "isNativePlaying", "handlePlaybackEof", "handlePropertyChange", "propPtr", "isRebufferingOnline", "playbackRequested", "applyNetworkHeaders", "streamUrl", "headers", "", "hasFailedHlsSource", "installProxyFailureHandler", "prepare", "url", "isOffline", "startPositionMs", "bypassCache", "prepareInternal", "resetLinuxGpuRoutes", "swapUrl", "armLoadingTimeout", "offlineRestore", "withNativePlayer", "T", "block", "Lkotlin/Function2;", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "play", "pause", "snapshotPositionMs", "snapshotDurationMs", "desktopMediaDiagnostics", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopMediaDiagnostics;", "desktopMediaDiagnostics$KawaiiAnimesKMP_composeApp", "updateLinuxBitmapOverlay", "pixels", "width", "height", "updateLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp", "clearLinuxBitmapOverlay", "clearLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp", "seekTo", "positionMs", "setPlaybackSpeed", "speed", "changeVolumeBy", "delta", "toggleMute", "setAnime4KQuality", "qualityKey", "applyRequestedAnime4KForLoadedVideo", "applyAnime4KQuality", "quality", "startAnime4KPerformanceMeasurement", "adaptationToken", "playbackToken", "resumeAfterWarmup", "isAnime4KMeasurementCurrent", "isAnime4KPlaybackHealthy", "readLongProperty", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;Lcom/sun/jna/Pointer;Ljava/lang/String;)Ljava/lang/Long;", "readFreshVoPasses", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/Anime4KVoPassSummary;", "cancelAnime4KPerformanceMeasurement", "resumePlayback", "stop", "stopInternal", "cancelGpuFallback", "release", "clearError", "clearWarning", "clearWarning$KawaiiAnimesKMP_composeApp", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nPlatformPlayer.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformPlayer.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2613:1\n2081#1,6:2694\n2081#1,6:2700\n2081#1,6:2706\n2081#1,6:2712\n2081#1,6:2730\n2081#1,6:2736\n2081#1,6:2742\n1#2:2614\n1#2:2778\n1#2:2792\n1#2:2806\n102#3,2:2615\n104#3:2626\n164#3,2:2627\n166#3:2638\n164#3,2:2639\n166#3:2650\n102#3,2:2651\n104#3:2662\n164#3,2:2665\n166#3:2676\n71#3,2:2682\n73#3:2693\n133#3,2:2718\n135#3:2729\n164#3,2:2748\n166#3:2759\n71#3,2:2809\n73#3:2820\n31#4,9:2617\n31#4,9:2629\n31#4,9:2641\n31#4,9:2653\n31#4,9:2667\n31#4,9:2684\n31#4,9:2720\n31#4,9:2750\n31#4,9:2811\n221#5,2:2663\n221#5,2:2677\n3076#6,3:2679\n1745#6:2760\n1820#6,3:2761\n1945#6,3:2764\n1801#6,10:2767\n2199#6:2777\n2200#6:2779\n1811#6:2780\n1801#6,10:2781\n2199#6:2791\n2200#6:2793\n1811#6:2794\n1801#6,10:2795\n2199#6:2805\n2200#6:2807\n1811#6:2808\n*S KotlinDebug\n*F\n+ 1 PlatformPlayer.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer\n*L\n2089#1:2694,6\n2093#1:2700,6\n2105#1:2706,6\n2108#1:2712,6\n2196#1:2730,6\n2202#1:2736,6\n2215#1:2742,6\n2460#1:2778\n2461#1:2792\n2464#1:2806\n517#1:2615,2\n517#1:2626\n529#1:2627,2\n529#1:2638\n548#1:2639,2\n548#1:2650\n605#1:2651,2\n605#1:2662\n721#1:2665,2\n721#1:2676\n1830#1:2682,2\n1830#1:2693\n2152#1:2718,2\n2152#1:2729\n2261#1:2748,2\n2261#1:2759\n2564#1:2809,2\n2564#1:2820\n517#1:2617,9\n529#1:2629,9\n548#1:2641,9\n605#1:2653,9\n721#1:2667,9\n1830#1:2684,9\n2152#1:2720,9\n2261#1:2750,9\n2564#1:2811,9\n700#1:2663,2\n1697#1:2677,2\n1707#1:2679,3\n2286#1:2760\n2286#1:2761,3\n2289#1:2764,3\n2460#1:2767,10\n2460#1:2777\n2460#1:2779\n2460#1:2780\n2461#1:2781,10\n2461#1:2791\n2461#1:2793\n2461#1:2794\n2464#1:2795,10\n2464#1:2805\n2464#1:2807\n2464#1:2808\n*E\n"})
public final class PlatformPlayer {
    private final Logger log = Logger.Companion.withTag("PlatformPlayer.Desktop");
    private final MutableStateFlow<PlaybackState> _state = StateFlowKt.MutableStateFlow((Object)new PlaybackState(false, false, false, 0L, 0L, 0L, null, false, 255));
    private final StateFlow<PlaybackState> state = FlowKt.asStateFlow(this._state);
    private final MutableStateFlow<String> _warning = StateFlowKt.MutableStateFlow(null);
    private final StateFlow<String> warning = FlowKt.asStateFlow(this._warning);
    private final MutableStateFlow<String> _effectiveAnime4KQuality = StateFlowKt.MutableStateFlow((Object)"OFF");
    private final StateFlow<String> effectiveAnime4KQuality = FlowKt.asStateFlow(this._effectiveAnime4KQuality);
    private final MutableStateFlow<Anime4KMeasuredPerformance> _anime4KMeasuredPerformance = StateFlowKt.MutableStateFlow(null);
    private final StateFlow<Anime4KMeasuredPerformance> anime4KMeasuredPerformance = FlowKt.asStateFlow(this._anime4KMeasuredPerformance);
    private volatile boolean nativePlaybackDisabledForTests;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope((CoroutineContext)SupervisorKt.SupervisorJob$default(null, (int)1, null).plus((CoroutineContext)Dispatchers.getDefault()));
    private final Object lifecycleLock = new Object();
    private final Object eventWaitLock = new Object();
    private final AtomicLong playbackGeneration = new AtomicLong(0L);
    private volatile Job prepareJob;
    private volatile Job swapJob;
    private final boolean isMac = DesktopPlatform.INSTANCE.isMacOS();
    private final boolean isWindows = DesktopPlatform.INSTANCE.isWindows();
    private final boolean isLinux = DesktopPlatform.INSTANCE.getOperatingSystem() == DesktopOperatingSystem.LINUX;
    private final boolean useWidEmbedding = !this.isMac;
    private volatile LibMpv lib;
    private volatile Pointer mpvHandle;
    private Pointer renderContext;
    private GlContextBridge glContext;
    private GetProcAddressCallback glCallbackRef;
    private Job eventJob;
    private Job renderJob;
    private ExecutorService glExecutor;
    private volatile boolean isInitialized;
    private volatile boolean renderActive;
    private long pendingSeekMs = -1L;
    private MpvRenderUpdateCallback updateCallbackRef;
    private volatile Channel<Unit> renderFrameSignal;
    private volatile long pendingRestoreSeekMs = -1L;
    private volatile long activeRestoreTargetMs = -1L;
    private volatile DesktopPlaybackPhase playbackPhase = DesktopPlaybackPhase.IDLE;
    private volatile boolean pausedForCache;
    private volatile boolean seekingInProgress;
    private volatile boolean restoreSeekEventReceived;
    private volatile boolean restoreUsedPreviousKeyframe;
    private Job loadingTimeoutJob;
    private final DesktopHlsProxy hlsProxy = new DesktopHlsProxy();
    private CompletableDeferred<Unit> mpvReady = CompletableDeferredKt.CompletableDeferred$default(null, (int)1, null);
    private volatile double currentCacheDurationSec;
    private volatile long lastPositionStatePublishNs;
    private String lastLoggedPlaybackBackend;
    private final AtomicBoolean recommendedDriverWarningShown = new AtomicBoolean(false);
    private volatile float requestedPlaybackSpeed = 1.0f;
    private volatile String diagnosticPresentationMode = "uninitialized";
    private volatile Boolean diagnosticPresentationAccelerated;
    private volatile String diagnosticPresentationInfo = "unavailable";
    private volatile String diagnosticDecoderBackend = "unknown";
    private volatile String configuredHwdec = "unknown";
    private final LinkedHashSet<String> discoveredLinuxVulkanDevices = new LinkedHashSet();
    private final LinkedHashSet<String> attemptedLinuxVulkanDevices = new LinkedHashSet();
    private volatile String selectedLinuxVulkanDevice;
    private volatile LinuxGpuPlaybackRoute linuxPlaybackRouteOverride;
    private final AtomicBoolean linuxGpuFallbackInProgress = new AtomicBoolean(false);
    private volatile Job linuxGpuFallbackJob;
    private volatile DesktopPlaybackRequest activePlaybackRequest;
    private MutableStateFlow<String> currentWid = StateFlowKt.MutableStateFlow(null);
    private volatile BufferedImage videoImage;
    private Memory pixelBufMem;
    private int lastBufW;
    private int lastBufH;
    private final AtomicBoolean paintPending = new AtomicBoolean(false);
    private Memory renderParamsMem;
    private Memory sizeDataMem;
    private Memory fmtStrMem;
    private Memory strideDataMem;
    private volatile Anime4KShaderManager.Quality currentQuality = Anime4KShaderManager.Quality.OFF;
    private volatile Anime4KShaderManager.Quality requestedAnime4KQuality = Anime4KShaderManager.Quality.OFF;
    private volatile Integer currentVideoHeight;
    private volatile Integer appliedAnime4KSourceHeight;
    private final AtomicLong anime4KAdaptationGeneration = new AtomicLong(0L);
    private volatile Job anime4KAdaptationJob;
    private volatile boolean anime4KPausedForWarmup;
    private int currentVolume = 100;
    private boolean isMuted;
    private final Memory glFboData;
    private final Memory glFlipData;
    private final Memory glRenderParams;
    private final Component videoPanel;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public PlatformPlayer() {
        void var2_2;
        Memory memory;
        Memory it = memory = new Memory(16L);
        PlatformPlayer platformPlayer = this;
        it.setInt(12L, 0);
        platformPlayer.glFboData = memory;
        it = memory = new Memory(4L);
        platformPlayer = this;
        var2_2.setInt(0L, 0);
        platformPlayer.glFlipData = memory;
        this.glRenderParams = new Memory(48L);
        this.videoPanel = this.useWidEmbedding ? (Component)new Canvas(this){
            private /* synthetic */ PlatformPlayer this$0;
            {
                void var1_1;
                this.this$0 = $receiver;
                this.setBackground(Color.BLACK);
                this.setEnabled(true);
                this.setFocusable(PlatformPlayer.access$isLinux$p((PlatformPlayer)var1_1));
                this.setIgnoreRepaint(true);
            }

            public final Dimension getPreferredSize() {
                return new Dimension(RangesKt.coerceAtLeast((int)this.getWidth(), (int)1), RangesKt.coerceAtLeast((int)this.getHeight(), (int)1));
            }

            /*
             * WARNING - void declaration
             */
            public final void paint(Graphics g) {
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)g, (String)"g");
                g.setColor(Color.BLACK);
                var1_1.fillRect(0, 0, this.getWidth(), this.getHeight());
            }

            /*
             * WARNING - void declaration
             */
            public final void update(Graphics g) {
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)g, (String)"g");
                this.paint((Graphics)var1_1);
            }

            /*
             * WARNING - void declaration
             */
            public final void addNotify() {
                void var1_1;
                super.addNotify();
                if (PlatformPlayer.access$isLinux$p(this.this$0)) {
                    this.setIgnoreRepaint(false);
                    Graphics graphics = this.getGraphics();
                    if (graphics != null) {
                        Graphics graphics2 = graphics;
                        try {
                            this.paint(graphics2);
                        }
                        finally {
                            graphics2.dispose();
                        }
                    }
                    Toolkit.getDefaultToolkit().sync();
                    this.setIgnoreRepaint(true);
                }
                String id = String.valueOf(Native.getComponentID((Component)this));
                String cfr_ignored_0 = "[MPV-WID] AWT Canvas attached; native id=" + id;
                PlatformPlayer.access$getCurrentWid$p(this.this$0).setValue((Object)var1_1);
            }

            public final void removeNotify() {
                PlatformPlayer.access$getCurrentWid$p(this.this$0).setValue(null);
                super.removeNotify();
            }
        } : (Component)new JPanel(this){
            private /* synthetic */ PlatformPlayer this$0;
            {
                void var1_1;
                this.this$0 = $receiver;
                this.setBackground(Color.BLACK);
                this.setOpaque(true);
                this.setDoubleBuffered(true);
                this.addComponentListener(new ComponentAdapter((PlatformPlayer)var1_1){
                    private /* synthetic */ PlatformPlayer this$0;
                    {
                        void var1_1;
                        this.this$0 = var1_1;
                    }

                    public final void componentResized(ComponentEvent event) {
                        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
                        Channel channel = PlatformPlayer.access$getRenderFrameSignal$p(this.this$0);
                        if (channel != null) {
                            ChannelResult.box-impl((Object)channel.trySend-JP2dKIU((Object)Unit.INSTANCE));
                            return;
                        }
                    }
                });
            }

            public final Dimension getPreferredSize() {
                return new Dimension(RangesKt.coerceAtLeast((int)this.getWidth(), (int)1), RangesKt.coerceAtLeast((int)this.getHeight(), (int)1));
            }

            /*
             * WARNING - void declaration
             */
            protected final void paintComponent(Graphics g) {
                Intrinsics.checkNotNullParameter((Object)g, (String)"g");
                super.paintComponent(g);
                try {
                    BufferedImage bufferedImage = PlatformPlayer.access$getVideoImage$p(this.this$0);
                    if (bufferedImage == null) {
                        return;
                    }
                    BufferedImage image = bufferedImage;
                    if (bufferedImage.getWidth() == this.getWidth() && image.getHeight() == this.getHeight()) {
                        g.drawImage(image, 0, 0, null);
                    } else {
                        void var3_6;
                        void var2_3;
                        void var1_1;
                        Graphics2D g2 = (Graphics2D)g;
                        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                        double scale = Math.min((double)this.getWidth() / (double)image.getWidth(), (double)this.getHeight() / (double)image.getHeight());
                        int drawWidth = (int)((double)image.getWidth() * scale);
                        int drawHeight = (int)((double)image.getHeight() * scale);
                        var1_1.drawImage((Image)var2_3, (this.getWidth() - drawWidth) / 2, (this.getHeight() - drawHeight) / 2, (int)var3_6, drawHeight, null);
                    }
                    return;
                }
                finally {
                    PlatformPlayer.access$getPaintPending$p(this.this$0).set(false);
                }
            }
        };
    }

    public final StateFlow<PlaybackState> getState() {
        return this.state;
    }

    public final StateFlow<String> getWarning$KawaiiAnimesKMP_composeApp() {
        return this.warning;
    }

    public final StateFlow<String> getEffectiveAnime4KQuality$KawaiiAnimesKMP_composeApp() {
        return this.effectiveAnime4KQuality;
    }

    private StateFlow<Anime4KMeasuredPerformance> getAnime4KMeasuredPerformance$KawaiiAnimesKMP_composeApp() {
        return this.anime4KMeasuredPerformance;
    }

    private void disableNativePlaybackForTests$KawaiiAnimesKMP_composeApp() {
        if (!(!this.isInitialized && this.mpvHandle == null)) {
            String string2 = "El backend nativo ya fue inicializado";
            throw new IllegalStateException(string2.toString());
        }
        this.nativePlaybackDisabledForTests = true;
    }

    /*
     * WARNING - void declaration
     */
    private final boolean isPlaybackGenerationCurrent(long generation) {
        void var1_1;
        return this.playbackGeneration.get() == var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final void recordDiagnosticSnapshot$KawaiiAnimesKMP_composeApp(String reason) {
        Intrinsics.checkNotNullParameter((Object)reason, (String)"reason");
        Object object = this.lifecycleLock;
        synchronized (object) {
            LibMpv mpv = this.lib;
            Pointer ctx = this.mpvHandle;
            if (mpv == null || ctx == null) {
                String cfr_ignored_0 = "[MPV-QA] event=" + reason + " player=inactive";
            } else {
                void var1_1;
                void var3_3;
                String string2;
                Long positionMs = this.readPositionMs(mpv, ctx);
                Long droppedFrames = PlatformPlayer.readLongProperty(mpv, ctx, "frame-drop-count");
                Object object2 = positionMs;
                if (object2 == null) {
                    object2 = "unknown";
                }
                if ((string2 = var3_3) == null) {
                    string2 = "unknown";
                }
                String cfr_ignored_1 = "[MPV-QA] event=" + (String)var1_1 + " position-ms=" + object2 + " frame-drop-count=" + string2;
            }
        }
    }

    public final Component getVideoPanel() {
        return this.videoPanel;
    }

    /*
     * WARNING - void declaration
     */
    private final boolean attachMacPresentation(LibMpv mpv, Pointer ctx) {
        void var3_5;
        boolean useGl;
        Memory memory;
        Memory memory2;
        GetProcAddressCallback getProcAddressCallback;
        Memory memory3;
        Object object;
        PlatformPlayer platformPlayer;
        LibMpv libMpv;
        Object object2;
        boolean bl;
        block21: {
            boolean bl2;
            Object object3;
            block20: {
                if (this.renderContext != null) {
                    return true;
                }
                Object object4 = System.getProperty("kawaii.mpv.mac.renderer");
                if (object4 == null) {
                    object4 = object3 = "";
                }
                if (!Intrinsics.areEqual((Object)object4, (Object)"software")) break block20;
                bl = false;
                break block21;
            }
            try {
                boolean bl3;
                block23: {
                    block22: {
                        object2 = ctx;
                        libMpv = mpv;
                        platformPlayer = this;
                        if (platformPlayer.glExecutor == null) break block22;
                        ExecutorService executorService = platformPlayer.glExecutor;
                        Intrinsics.checkNotNull((Object)executorService);
                        if (!executorService.isShutdown()) break block23;
                    }
                    platformPlayer.glExecutor = Executors.newSingleThreadExecutor();
                }
                GlContextBridge glContextBridge = switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.INSTANCE.getOperatingSystem().ordinal()]) {
                    case 1 -> new CglContext();
                    case 2 -> new WglContext();
                    case 3, 4 -> new GlxContext();
                    default -> throw new NoWhenBranchMatchedException();
                };
                object = glContextBridge;
                if (!glContextBridge.init()) {
                    bl3 = false;
                } else {
                    object.makeCurrent();
                    memory3 = new Memory(16L);
                    getProcAddressCallback = object.getGetProcAddress();
                    memory3.setPointer(0L, CallbackReference.getFunctionPointer((Callback)getProcAddressCallback));
                    memory3.setPointer(8L, null);
                    memory = memory2 = new Memory(4L);
                    memory2.setInt(0L, platformPlayer.isMac ? 1 : 0);
                    Memory memory4 = memory2;
                    memory2 = new Memory(64L);
                    memory = new Memory(7L);
                    memory.setString(0L, "opengl");
                    memory2.setInt(0L, 1);
                    memory2.setPointer(8L, (Pointer)memory);
                    memory2.setInt(16L, 2);
                    memory2.setPointer(24L, (Pointer)memory3);
                    memory2.setInt(32L, 10);
                    memory2.setPointer(40L, (Pointer)memory4);
                    memory2.setInt(48L, 0);
                    memory2.setPointer(56L, null);
                    object3 = new PointerByReference();
                    int n = libMpv.mpv_render_context_create((PointerByReference)object3, (Pointer)object2, (Pointer)memory2);
                    object.detachCurrent();
                    String cfr_ignored_0 = "[MPV-GL] mpv_render_context_create result: " + n;
                    if (n < 0) {
                        object.destroy();
                        bl3 = false;
                    } else {
                        Channel channel;
                        platformPlayer.renderContext = object3.getValue();
                        platformPlayer.glContext = object;
                        platformPlayer.glCallbackRef = getProcAddressCallback;
                        platformPlayer.renderFrameSignal = channel = ChannelKt.Channel$default((int)-1, null, null, (int)6, null);
                        object = new MpvRenderUpdateCallback((Channel<Unit>)channel){
                            private /* synthetic */ Channel<Unit> $frameSignal;
                            {
                                void var1_1;
                                this.$frameSignal = var1_1;
                            }

                            public final void invoke(Pointer cb_ctx) {
                                this.$frameSignal.trySend-JP2dKIU((Object)Unit.INSTANCE);
                            }
                        };
                        platformPlayer.updateCallbackRef = (MpvRenderUpdateCallback)object;
                        Pointer pointer = object3.getValue();
                        Intrinsics.checkNotNullExpressionValue((Object)pointer, (String)"getValue(...)");
                        libMpv.mpv_render_context_set_update_callback(pointer, (MpvRenderUpdateCallback)object, null);
                        platformPlayer.renderActive = true;
                        CoroutineScope coroutineScope = platformPlayer.scope;
                        ExecutorService executorService = platformPlayer.glExecutor;
                        Intrinsics.checkNotNull((Object)executorService);
                        platformPlayer.renderJob = BuildersKt.launch$default((CoroutineScope)coroutineScope, (CoroutineContext)((CoroutineContext)ExecutorsKt.from((ExecutorService)executorService)), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(platformPlayer, (Channel<Unit>)channel, null){
                            private int label;
                            private /* synthetic */ PlatformPlayer this$0;
                            private /* synthetic */ Channel<Unit> $frameSignal;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$frameSignal = var2_2;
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
                                        if (PlatformPlayer.access$renderLoopGl(this.this$0, this.$frameSignal, (Continuation)this) != object) return Unit.INSTANCE;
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
                        }), (int)2, null);
                        bl3 = true;
                    }
                }
                bl2 = bl3;
            }
            catch (Exception exception) {
                object3 = exception;
                String cfr_ignored_1 = "[MPV-MAC] OpenGL readback init failed: " + exception.getMessage();
                bl2 = false;
            }
            bl = useGl = bl2;
        }
        if (!bl) {
            boolean bl4;
            void var1_1;
            void var2_2;
            object2 = var2_2;
            libMpv = var1_1;
            platformPlayer = this;
            object = new Memory(32L);
            memory3 = new Memory(3L);
            memory3.setString(0L, "sw");
            object.setInt(0L, 1);
            object.setPointer(8L, (Pointer)memory3);
            object.setInt(16L, 0);
            object.setPointer(24L, null);
            getProcAddressCallback = new PointerByReference();
            int n = libMpv.mpv_render_context_create((PointerByReference)getProcAddressCallback, (Pointer)object2, (Pointer)object);
            String cfr_ignored_2 = "[MPV-SW] mpv_render_context_create result: " + n;
            if (n < 0) {
                bl4 = false;
            } else {
                platformPlayer.renderContext = getProcAddressCallback.getValue();
                platformPlayer.renderParamsMem = new Memory(80L);
                platformPlayer.sizeDataMem = new Memory(8L);
                memory = memory2 = new Memory(5L);
                object2 = platformPlayer;
                memory.setString(0L, "bgr0");
                object2.fmtStrMem = memory2;
                platformPlayer.strideDataMem = new Memory(8L);
                platformPlayer.renderActive = true;
                platformPlayer.renderJob = BuildersKt.launch$default((CoroutineScope)platformPlayer.scope, (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(platformPlayer, null){
                    private int label;
                    private /* synthetic */ PlatformPlayer this$0;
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
                                if (PlatformPlayer.access$renderLoopSw(this.this$0, (Continuation)this) != object) return Unit.INSTANCE;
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
                }), (int)2, null);
                bl4 = true;
            }
            if (!bl4) {
                return false;
            }
        }
        this.diagnosticPresentationMode = useGl ? "cpu-readback-opengl" : "cpu-readback-software";
        this.diagnosticPresentationAccelerated = Boolean.FALSE;
        this.diagnosticPresentationInfo = var3_5 != false ? "OpenGL FBO -> PBO/readback -> BufferedImage -> JPanel" : "libmpv software render -> BufferedImage -> JPanel";
        String cfr_ignored_3 = "[MPV-MAC] Stable CPU-copy presentation: " + this.diagnosticPresentationInfo;
        return true;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object ensureInitialized(long generation, Continuation<? super Boolean> $completion) {
        block66: {
            if (!($completion instanceof ensureInitialized.1)) ** GOTO lbl-1000
            var4_10 /* !! */  = $completion;
            if ((var4_10 /* !! */ .label & -2147483648) != 0) {
                var4_10 /* !! */ .label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    long J$0;
                    /* synthetic */ Object result;
                    private /* synthetic */ PlatformPlayer this$0;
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
                        return PlatformPlayer.access$ensureInitialized(this.this$0, 0L, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var5_11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    if (this.isInitialized && (!this.isMac || this.renderContext != null)) {
                        return Boxing.boxBoolean((boolean)true);
                    }
                    if (!this.useWidEmbedding) break;
                    $continuation.J$0 = generation;
                    $continuation.label = 1;
                    v0 = FlowKt.first((Flow)FlowKt.filterNotNull((Flow)((Flow)this.currentWid)), (Continuation)$continuation);
                    if (v0 == var5_11) {
                        return var5_11;
                    }
                    ** GOTO lbl25
                }
                case 1: {
                    generation = $continuation.J$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl25:
                    // 2 sources

                    v1 = (Object[])v0;
                    break block66;
                }
            }
            v1 = null;
        }
        windowId /* !! */  = v1;
        var4_10 /* !! */  = this.lifecycleLock;
        synchronized (var4_10 /* !! */ ) {
            block65: {
                block64: {
                    block78: {
                        block77: {
                            block71: {
                                block73: {
                                    block74: {
                                        block76: {
                                            block75: {
                                                block72: {
                                                    block63: {
                                                        block62: {
                                                            block68: {
                                                                block70: {
                                                                    block69: {
                                                                        block59: {
                                                                            block67: {
                                                                                block61: {
                                                                                    block60: {
                                                                                        block58: {
                                                                                            if (this.isPlaybackGenerationCurrent(generation)) break block58;
                                                                                            generation = Boxing.boxBoolean((boolean)false);
                                                                                            return generation;
                                                                                        }
                                                                                        if (!this.isInitialized) break block59;
                                                                                        if (!this.isMac) ** GOTO lbl54
                                                                                        if (this.lib != null) break block60;
                                                                                        generation = Boxing.boxBoolean((boolean)false);
                                                                                        return generation;
                                                                                    }
                                                                                    activeMpv = v2;
                                                                                    if (this.mpvHandle != null) break block61;
                                                                                    activeMpv = Boxing.boxBoolean((boolean)false);
                                                                                    return activeMpv;
                                                                                }
                                                                                activeCtx = v3;
                                                                                v4 = this.attachMacPresentation((LibMpv)activeMpv, activeCtx);
                                                                                break block67;
lbl54:
                                                                                // 1 sources

                                                                                v4 = true;
                                                                            }
                                                                            activeMpv = Boxing.boxBoolean((boolean)v4);
                                                                            return activeMpv;
                                                                        }
                                                                        if (!this.isLinux) break block68;
                                                                        libvaDriver = LinuxVideoAccelerationSupport.INSTANCE.configureLibvaDriverEnvironment$KawaiiAnimesKMP_composeApp();
                                                                        libvaDriversPath = LinuxVideoAccelerationSupport.INSTANCE.configureLibvaDriversPathEnvironment$KawaiiAnimesKMP_composeApp();
                                                                        $this$iv = this.log;
                                                                        $this$iv.getTag();
                                                                        var9_14 = (BaseLogger)$this$iv;
                                                                        severity$iv$iv = Severity.Info;
                                                                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                                                            v5 = libvaDriver;
                                                                            if (v5 == null) {
                                                                                v5 = "automatic";
                                                                            }
                                                                            "Linux libva driver configured: " + v5;
                                                                        }
                                                                        vulkanDiagnostics = LinuxVideoAccelerationSupport.configureVulkanDiagnosticsEnvironment$KawaiiAnimesKMP_composeApp(System.getProperty("kawaii.env"));
                                                                        v6 = libvaDriver;
                                                                        if (v6 == null) {
                                                                            v6 = "automatic";
                                                                        }
                                                                        if ((v7 = libvaDriversPath) == null) break block69;
                                                                        var8_26 = v7;
                                                                        var11_31 = v6;
                                                                        v8 = PlatformPlayer_desktopKt.sanitizeDesktopMpvLog((String)p0);
                                                                        v6 = var11_31;
                                                                        v7 = v8;
                                                                        if (v8 != null) break block70;
                                                                    }
                                                                    v7 = "system-default";
                                                                }
                                                                if ((v9 = vulkanDiagnostics) == null) {
                                                                    v9 = "disabled";
                                                                }
                                                                "[MPV-CONFIG] LIBVA_DRIVER_NAME=" + v6 + "; LIBVA_DRIVERS_PATH=" + v7 + "; VK_LOADER_DEBUG=" + v9;
                                                            }
                                                            if ((mpv = LibMpv.Companion.load()) != null) break block62;
                                                            $this$iv = this.log;
                                                            $this$iv.getTag();
                                                            p0 = (BaseLogger)$this$iv;
                                                            severity$iv$iv = Severity.Error;
                                                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                                            v10 = (PlaybackState)this._state.getValue();
                                                            v11 = LibMpv.Companion.getLastLoadFailureMessage();
                                                            if (v11 == null) {
                                                                v11 = "El runtime multimedia incluido est\u00e1 incompleto";
                                                            }
                                                            this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa(v10, false, false, false, 0L, 0L, 0L, new PlaybackError(-2, v11), false, 191));
                                                            mpv = Boxing.boxBoolean((boolean)false);
                                                            return mpv;
                                                        }
                                                        this.lib = mpv;
                                                        this.diagnosticDecoderBackend = "unknown";
                                                        this.lastLoggedPlaybackBackend = null;
                                                        ctx = mpv.mpv_create();
                                                        if (ctx != null) break block63;
                                                        $this$iv = this.log;
                                                        $this$iv.getTag();
                                                        severity$iv$iv = (BaseLogger)$this$iv;
                                                        severity$iv$iv = Severity.Error;
                                                        this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                                                        mpv = Boxing.boxBoolean((boolean)false);
                                                        return mpv;
                                                    }
                                                    this.mpvHandle = ctx;
                                                    linuxRoute = this.linuxPlaybackRouteOverride;
                                                    if (!this.useWidEmbedding) break block71;
                                                    mpv.mpv_set_option_string(ctx, "vo", "gpu-next");
                                                    if (!this.isWindows) break block72;
                                                    Boxing.boxInt((int)mpv.mpv_set_option_string(ctx, "gpu-api", "d3d11"));
                                                    break block73;
                                                }
                                                if (!this.isLinux) break block74;
                                                v12 = linuxRoute;
                                                if (v12 == null || (v12 = v12.getRenderer()) == null) {
                                                    v12 = LinuxVideoAccelerationSupport.INSTANCE.getPreferredGpuRenderer();
                                                }
                                                renderer = v12;
                                                apiResult = mpv.mpv_set_option_string(ctx, "gpu-api", renderer.getApi());
                                                contextResult = mpv.mpv_set_option_string(ctx, "gpu-context", renderer.getContext());
                                                v13 = linuxRoute;
                                                if (v13 != null && (v13 = v13.getVulkanDeviceName()) != null) {
                                                    this.selectedLinuxVulkanDevice = deviceName = v13;
                                                    v14 = Boxing.boxInt((int)mpv.mpv_set_option_string(ctx, "vulkan-device", (String)deviceName));
                                                } else {
                                                    v14 = null;
                                                }
                                                deviceResult = v14;
                                                v15 = renderer.getApi();
                                                v16 = apiResult;
                                                v17 = renderer.getContext();
                                                v18 = contextResult;
                                                v19 = linuxRoute;
                                                if (v19 == null || (v19 = v19.getVulkanDeviceName()) == null) break block75;
                                                var10_36 = v19;
                                                renderer = v18;
                                                apiResult = v17;
                                                contextResult = v16;
                                                var11_31 = v15;
                                                deviceResult = "; vulkan-device=" + (String)deviceName + " result=" + (Integer)deviceResult;
                                                v15 = var11_31;
                                                v16 = contextResult;
                                                v17 = apiResult;
                                                v18 = renderer;
                                                v19 = deviceResult;
                                                if (v19 != null) break block76;
                                            }
                                            v19 = "";
                                        }
                                        "[MPV-CONFIG] gpu-api=" + v15 + " result=" + v16 + "; gpu-context=" + v17 + " result=" + v18 + (String)v19;
                                        break block73;
                                    }
                                    Boxing.boxInt((int)mpv.mpv_set_option_string(ctx, "gpu-api", "opengl"));
                                }
                                if (this.isLinux) {
                                    mpv.mpv_set_option_string(ctx, "alpha", "no");
                                    mpv.mpv_set_option_string(ctx, "background", "color");
                                    mpv.mpv_set_option_string(ctx, "background-color", "#000000");
                                    mpv.mpv_set_option_string(ctx, "border-background", "color");
                                } else {
                                    mpv.mpv_set_option_string(ctx, "alpha", "yes");
                                }
                                mpv.mpv_set_option_string(ctx, "input-default-bindings", "no");
                                mpv.mpv_set_option_string(ctx, "input-vo-keyboard", "no");
                                mpv.mpv_set_option_string(ctx, "force-window", "no");
                                mpv.mpv_set_option_string(ctx, "cursor-autohide", "no");
                                if (this.isLinux) {
                                    passthroughResult = mpv.mpv_set_option_string(ctx, "input-cursor-passthrough", "yes");
                                    focusResult = mpv.mpv_set_option_string(ctx, "focus-on", "never");
                                    titleResult = mpv.mpv_set_option_string(ctx, "x11-wid-title", "no");
                                    $this$iv = this.log;
                                    $this$iv.getTag();
                                    deviceName = (BaseLogger)$this$iv;
                                    severity$iv$iv = Severity.Info;
                                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                        "Linux WID input configured: passthrough=" + passthroughResult + ", focus=" + focusResult + ", title=" + titleResult;
                                    }
                                }
                                Intrinsics.checkNotNull((Object)windowId /* !! */ );
                                Boxing.boxInt((int)mpv.mpv_set_option_string(ctx, "wid", (String)windowId /* !! */ ));
                                break block77;
                            }
                            mpv.mpv_set_option_string(ctx, "vo", "libmpv");
                            if (this.isMac) {
                                mpv.mpv_set_option_string(ctx, "vd-lavc-dr", "no");
                            }
                        }
                        focusResult = System.getProperty("kawaii.mpv.hwdec");
                        if (focusResult != null) {
                            it = titleResult = focusResult;
                            if (this.isMac) {
                                v20 = new String[3];
                                windowId /* !! */  = v20;
                                v20[0] = "videotoolbox-copy";
                                windowId /* !! */ [1] = "auto";
                                windowId /* !! */ [2] = "no";
                                v21 = SetsKt.setOf((Object[])windowId /* !! */ );
                            } else if (this.isLinux) {
                                v22 = new String[13];
                                windowId /* !! */  = v22;
                                v22[0] = "auto";
                                windowId /* !! */ [1] = "auto-safe";
                                windowId /* !! */ [2] = "vaapi";
                                windowId /* !! */ [3] = "vaapi-copy";
                                windowId /* !! */ [4] = "nvdec";
                                windowId /* !! */ [5] = "nvdec-copy";
                                windowId /* !! */ [6] = "vdpau";
                                windowId /* !! */ [7] = "vdpau-copy";
                                windowId /* !! */ [8] = "cuda";
                                windowId /* !! */ [9] = "cuda-copy";
                                windowId /* !! */ [10] = "vulkan";
                                windowId /* !! */ [11] = "vulkan-copy";
                                windowId /* !! */ [12] = "no";
                                v21 = SetsKt.setOf((Object[])windowId /* !! */ );
                            } else if (!this.isWindows) {
                                v23 = new String[7];
                                windowId /* !! */  = v23;
                                v23[0] = "auto";
                                windowId /* !! */ [1] = "auto-safe";
                                windowId /* !! */ [2] = "vaapi";
                                windowId /* !! */ [3] = "vaapi-copy";
                                windowId /* !! */ [4] = "vdpau";
                                windowId /* !! */ [5] = "vdpau-copy";
                                windowId /* !! */ [6] = "no";
                                v21 = SetsKt.setOf((Object[])windowId /* !! */ );
                            } else {
                                v24 = new String[2];
                                windowId /* !! */  = v24;
                                v24[0] = "auto";
                                windowId /* !! */ [1] = "no";
                                v21 = SetsKt.setOf((Object[])windowId /* !! */ );
                            }
                            v25 = v21.contains(it) ? titleResult : null;
                        } else {
                            v25 = null;
                        }
                        passthroughResult = v25;
                        v26 = v25;
                        if (v25 == null) {
                            v27 = linuxRoute;
                            v26 = v27 != null ? v27.getHardwareDecoder() : null;
                            if (v26 == null) {
                                v26 = this.isMac ? "videotoolbox-copy" : (this.isLinux ? LinuxVideoAccelerationSupport.INSTANCE.getPreferredHardwareDecoder() : "auto");
                            }
                        }
                        this.configuredHwdec = requestedHwdec = v26;
                        hwdecResult = mpv.mpv_set_option_string(ctx, "hwdec", requestedHwdec);
                        "[MPV-CONFIG] hwdec=" + requestedHwdec + " result=" + hwdecResult;
                        if (this.isMac || this.isWindows) break block78;
                        passthroughResult = System.getProperty("kawaii.mpv.vaapiDevice");
                        if (passthroughResult == null) ** GOTO lbl-1000
                        it = passthroughResult;
                        this_$iv$iv = it;
                        windowId /* !! */  = StringsKt.isBlank((CharSequence)((CharSequence)it)) == false != false ? it : null;
                        if (windowId /* !! */  != null) {
                            v28 /* !! */  = windowId /* !! */ ;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v29 = linuxRoute;
                            v28 /* !! */  = v29 != null ? v29.getVaapiDevice() : null;
                            if (v28 /* !! */  == null) {
                                v28 /* !! */  = vaapiDevice = LinuxVideoAccelerationSupport.INSTANCE.getPreferredVaapiDevice();
                            }
                        }
                        if (v28 /* !! */  != null) {
                            vaapiDeviceResult = mpv.mpv_set_option_string(ctx, "vaapi-device", (String)vaapiDevice);
                            "[MPV-CONFIG] vaapi-device=" + (String)vaapiDevice + " result=" + vaapiDeviceResult;
                        }
                    }
                    allowSoftwareFallback = this.isLinux == false || LinuxVideoAccelerationSupport.INSTANCE.getMissingDriverIssue() == null;
                    mpv.mpv_set_option_string(ctx, "hwdec-software-fallback", allowSoftwareFallback != false ? "1" : "no");
                    mpv.mpv_set_option_string(ctx, "hr-seek", "always");
                    mpv.mpv_set_option_string(ctx, "hr-seek-framedrop", "no");
                    mpv.mpv_set_option_string(ctx, "hr-seek-demuxer-offset", "20");
                    mpv.mpv_set_option_string(ctx, "tls-verify", "no");
                    mpv.mpv_set_option_string(ctx, "keep-open", "yes");
                    mpv.mpv_set_option_string(ctx, "idle", "yes");
                    if (!(mpv.mpv_set_option_string(ctx, "network-timeout", "95") >= 0)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    mpv.mpv_set_option_string(ctx, "osd-level", "0");
                    mpv.mpv_set_option_string(ctx, "volume-max", "130");
                    mpv.mpv_set_option_string(ctx, "ytdl", "no");
                    mpv.mpv_set_option_string(ctx, "video-sync", "audio");
                    mpv.mpv_set_option_string(ctx, "framedrop", "vo");
                    mpv.mpv_set_option_string(ctx, "audio-pitch-correction", "yes");
                    vaapiDeviceResult = DesktopBufferPolicy.INSTANCE.getOptions();
                    allowSoftwareFallback = vaapiDeviceResult.entrySet().iterator();
                    while (allowSoftwareFallback.hasNext()) {
                        var11_31 = this_$iv$iv = allowSoftwareFallback.next();
                        name = this_$iv$iv.getKey();
                        result = mpv.mpv_set_option_string(ctx, name, value = (String)var11_31.getValue());
                        if (result >= 0) continue;
                        mpv = "Unsupported mpv buffer option: " + name + " (" + result + ")";
                        throw new IllegalStateException(mpv.toString());
                    }
                    mpv.mpv_set_option_string(ctx, "msg-level", "all=v");
                    result = "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";
                    cleanUa = StringsKt.replace$default((String)"Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1", (String)",", (String)"", (boolean)false, (int)4, null);
                    mpv.mpv_set_option_string(ctx, "user-agent", cleanUa);
                    mpv.mpv_set_option_string(ctx, "demuxer-lavf-o", "user_agent=" + cleanUa);
                    mpv.mpv_set_option_string(ctx, "stream-lavf-o", "user_agent=" + (String)var3_9);
                    err = mpv.mpv_initialize(ctx);
                    if (err >= 0) break block64;
                    $this$iv = this.log;
                    $this$iv.getTag();
                    value = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Error;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "mpv_initialize() failed: " + err;
                    }
                    mpv.mpv_terminate_destroy(ctx);
                    this.mpvHandle = null;
                    mpv = Boxing.boxBoolean((boolean)false);
                    return mpv;
                }
                mpv.mpv_set_property_string(ctx, "speed", String.valueOf(this.requestedPlaybackSpeed));
                "[MPV] Playback speed restored: " + this.requestedPlaybackSpeed + "x";
                mpv.mpv_set_property_string(ctx, "volume", String.valueOf(this.currentVolume));
                mpv.mpv_set_property_string(ctx, "mute", this.isMuted != false ? "yes" : "no");
                mpv.mpv_request_log_messages(ctx, "v");
                if (!this.isMac) break block65;
                if (!this.attachMacPresentation((LibMpv)mpv, ctx)) {
                    mpv.mpv_terminate_destroy(ctx);
                    this.mpvHandle = null;
                    mpv = Boxing.boxBoolean((boolean)false);
                    return mpv;
                }
                ** GOTO lbl398
            }
            this.diagnosticPresentationMode = this.isWindows != false ? "wid-d3d11" : "wid-opengl";
            this.diagnosticPresentationAccelerated = Boxing.boxBoolean((boolean)true);
            this.diagnosticPresentationInfo = "libmpv native window embedding";
lbl398:
            // 2 sources

            mpv.mpv_observe_property(ctx, 1L, "pause", 3);
            mpv.mpv_observe_property(ctx, 2L, "duration", 5);
            mpv.mpv_observe_property(ctx, 3L, "playback-time", 5);
            mpv.mpv_observe_property(ctx, 4L, "eof-reached", 3);
            mpv.mpv_observe_property(ctx, 5L, "demuxer-cache-duration", 5);
            mpv.mpv_observe_property(ctx, 6L, "paused-for-cache", 3);
            mpv.mpv_observe_property(ctx, 7L, "seeking", 3);
            Anime4KShaderManager.INSTANCE.isReady();
            this.isInitialized = true;
            this.eventJob = BuildersKt.launch$default((CoroutineScope)this.scope, (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (LibMpv)var1_7, (Pointer)var2_13, null){
                private int label;
                private /* synthetic */ PlatformPlayer this$0;
                private /* synthetic */ LibMpv $mpv;
                private /* synthetic */ Pointer $ctx;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    this.$mpv = var2_2;
                    this.$ctx = var3_3;
                    super(2, $completion);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    ResultKt.throwOnFailure((Object)var1_1);
                    PlatformPlayer.access$eventLoop(this.this$0, this.$mpv, this.$ctx);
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
            }), (int)2, null);
            var10_36 = this.isLinux != false ? "WID native GPU presentation (decoder pending verification)" : (this.useWidEmbedding != false ? "WID native GPU presentation (decoder pending verification)" : (this.glContext != null ? "macOS CPU copy (OpenGL FBO readback)" : "macOS CPU copy (software render)"));
            "[MPV] Initialized: " + (String)var10_36;
            var1_7 = Boxing.boxBoolean((boolean)true);
            return var1_7;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final boolean createGlRenderContext(LibMpv mpv, Pointer ctx) {
        void var2_4;
        void var3_5;
        void var1_1;
        Channel frameSignal;
        Memory memory;
        block11: {
            block10: {
                if (this.glExecutor == null) break block10;
                ExecutorService executorService = this.glExecutor;
                Intrinsics.checkNotNull((Object)executorService);
                if (!executorService.isShutdown()) break block11;
            }
            this.glExecutor = Executors.newSingleThreadExecutor();
        }
        GlContextBridge glContextBridge = switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.INSTANCE.getOperatingSystem().ordinal()]) {
            case 1 -> new CglContext();
            case 2 -> new WglContext();
            case 3, 4 -> new GlxContext();
            default -> throw new NoWhenBranchMatchedException();
        };
        GlContextBridge cgl = glContextBridge;
        if (!glContextBridge.init()) {
            return false;
        }
        cgl.makeCurrent();
        Memory initParams = new Memory(16L);
        GetProcAddressCallback procAddrCallback = cgl.getGetProcAddress();
        initParams.setPointer(0L, CallbackReference.getFunctionPointer((Callback)procAddrCallback));
        initParams.setPointer(8L, null);
        Memory memory2 = memory = new Memory(4L);
        memory.setInt(0L, this.isMac ? 1 : 0);
        Memory advancedControl = memory;
        Memory params = new Memory(64L);
        Memory apiStr = new Memory(7L);
        apiStr.setString(0L, "opengl");
        params.setInt(0L, 1);
        params.setPointer(8L, (Pointer)apiStr);
        params.setInt(16L, 2);
        params.setPointer(24L, (Pointer)initParams);
        params.setInt(32L, 10);
        params.setPointer(40L, (Pointer)advancedControl);
        params.setInt(48L, 0);
        params.setPointer(56L, null);
        PointerByReference renderCtxRef = new PointerByReference();
        int err = mpv.mpv_render_context_create(renderCtxRef, ctx, (Pointer)params);
        cgl.detachCurrent();
        String cfr_ignored_0 = "[MPV-GL] mpv_render_context_create result: " + err;
        if (err < 0) {
            cgl.destroy();
            return false;
        }
        this.renderContext = renderCtxRef.getValue();
        this.glContext = cgl;
        this.glCallbackRef = procAddrCallback;
        this.renderFrameSignal = frameSignal = ChannelKt.Channel$default((int)-1, null, null, (int)6, null);
        MpvRenderUpdateCallback updateCb2 = new /* invalid duplicate definition of identical inner class */;
        this.updateCallbackRef = updateCb2;
        Pointer pointer = renderCtxRef.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)pointer, (String)"getValue(...)");
        var1_1.mpv_render_context_set_update_callback(pointer, (MpvRenderUpdateCallback)var3_5, null);
        this.renderActive = true;
        ExecutorService executorService = this.glExecutor;
        Intrinsics.checkNotNull((Object)executorService);
        this.renderJob = BuildersKt.launch$default((CoroutineScope)this.scope, (CoroutineContext)((CoroutineContext)ExecutorsKt.from((ExecutorService)executorService)), null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)2, null);
        return true;
    }

    /*
     * Unable to fully structure code
     */
    private final Object renderLoopGl(Channel<Unit> frameSignal, Continuation<? super Unit> $completion) {
        if (!($completion instanceof renderLoopGl.1)) ** GOTO lbl-1000
        var13_3 = $completion;
        if ((var13_3.label & -2147483648) != 0) {
            var13_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Channel L$0$5f790d9c;
                LibMpv L$1$5f790d9c;
                Pointer L$2$5f790d9c;
                GlContextBridge L$3$5f790d9c;
                Ref.BooleanRef L$4$5f790d9c;
                Object L$5;
                boolean Z$0;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ PlatformPlayer this$0;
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
                    return PlatformPlayer.access$renderLoopGl(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.lib;
                if (v0 == null) {
                    return Unit.INSTANCE;
                }
                mpv = v0;
                v1 = this.renderContext;
                if (v1 == null) {
                    return Unit.INSTANCE;
                }
                rc = v1;
                v2 = this.glContext;
                if (v2 == null) {
                    return Unit.INSTANCE;
                }
                cgl = v2;
                usePbo = v2.supportsPbo();
                "[MPV-GL] Render loop started (callback-driven, PBO=" + (usePbo != false ? "ON" : "OFF") + ")";
                iteration = 0;
                hasPendingPbo = new Ref.BooleanRef();
                renderImage = null;
lbl31:
                // 9 sources

                while (this.renderActive) {
                    $continuation.L$0$5f790d9c = frameSignal;
                    $continuation.L$1$5f790d9c = mpv;
                    $continuation.L$2$5f790d9c = rc;
                    $continuation.L$3$5f790d9c = cgl;
                    $continuation.L$4$5f790d9c = hasPendingPbo;
                    $continuation.L$5 = renderImage;
                    $continuation.Z$0 = usePbo;
                    $continuation.I$0 = iteration;
                    $continuation.label = 1;
                    v3 = frameSignal.receiveCatching-JP2dKIU((Continuation)$continuation);
                    if (v3 == var14_9) {
                        return var14_9;
                    }
                    ** GOTO lbl57
                }
                ** GOTO lbl125
            }
            case 1: {
                iteration = $continuation.I$0;
                usePbo = $continuation.Z$0;
                renderImage = (BufferedImage)$continuation.L$5;
                hasPendingPbo = $continuation.L$4$5f790d9c;
                cgl = $continuation.L$3$5f790d9c;
                rc = $continuation.L$2$5f790d9c;
                mpv = $continuation.L$1$5f790d9c;
                frameSignal = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
                v3 = ((ChannelResult)$result).unbox-impl();
lbl57:
                // 2 sources

                if (ChannelResult.getOrNull-impl((Object)v3) == null) ** GOTO lbl125
                ++iteration;
                if (this.isMac && !cgl.makeCurrent()) ** GOTO lbl125
                flags = mpv.mpv_render_context_update(rc);
                panelW = RangesKt.coerceAtLeast((int)this.videoPanel.getWidth(), (int)2);
                panelH = RangesKt.coerceAtLeast((int)this.videoPanel.getHeight(), (int)2);
                if (panelW <= 1920 && panelH <= 1080) {
                    v4 = TuplesKt.to((Object)Boxing.boxInt((int)panelW), (Object)Boxing.boxInt((int)panelH));
                } else {
                    scale = Math.min(1920.0 / (double)panelW, 1080.0 / (double)panelH);
                    v4 = TuplesKt.to((Object)Boxing.boxInt((int)RangesKt.coerceAtLeast((int)((int)((double)panelW * scale)), (int)2)), (Object)Boxing.boxInt((int)RangesKt.coerceAtLeast((int)((int)((double)panelH * scale)), (int)2)));
                }
                panelW = v4;
                fboW = ((Number)v4.component1()).intValue();
                fboH = ((Number)panelW.component2()).intValue();
                resized = fboW != this.lastBufW || fboH != this.lastBufH;
                flags = (flags & 1L) != 0L;
                if (flags || resized && this.videoImage != null) ** GOTO lbl78
                if (renderImage == null) ** GOTO lbl31
                if (it == this.videoImage) ** GOTO lbl31
                PlatformPlayer.renderLoopGl$readPendingFrame(hasPendingPbo, cgl, this, it);
                ** GOTO lbl31
lbl78:
                // 1 sources

                if (!this.isMac) {
                    cgl.makeCurrent();
                }
                if (!cgl.ensureFbo(fboW, fboH)) ** GOTO lbl31
                if (resized || renderImage == null) {
                    renderImage = new BufferedImage(fboW, fboH, 1);
                    this.pixelBufMem = usePbo != false ? null : new Memory((long)fboW * (long)fboH << 2);
                    this.lastBufW = fboW;
                    this.lastBufH = fboH;
                    hasPendingPbo.element = false;
                    if (iteration > 1) {
                        "[MPV-GL] FBO resized: " + fboW + "x" + fboH + " (shaders=" + this.currentQuality.name() + ")";
                    }
                }
                img = renderImage;
                this.glFboData.setInt(0L, cgl.getFbo());
                this.glFboData.setInt(4L, fboW);
                this.glFboData.setInt(8L, fboH);
                this.glFboData.setInt(12L, 32856);
                this.glRenderParams.setInt(0L, 3);
                this.glRenderParams.setPointer(8L, (Pointer)this.glFboData);
                this.glRenderParams.setInt(16L, 4);
                this.glRenderParams.setPointer(24L, (Pointer)this.glFlipData);
                this.glRenderParams.setInt(32L, 0);
                this.glRenderParams.setPointer(40L, null);
                err = mpv.mpv_render_context_render(rc, (Pointer)this.glRenderParams);
                if (iteration <= 10 || iteration % 200 == 0) {
                    "[MPV-GL] iter=" + iteration + " render=" + err + " fbo=" + fboW + "x" + fboH + " shaders=" + this.currentQuality.name() + " pbo=" + (usePbo != false);
                }
                if (err < 0) ** GOTO lbl31
                if (!usePbo) ** GOTO lbl117
                PlatformPlayer.renderLoopGl$readPendingFrame(hasPendingPbo, cgl, this, img);
                cgl.beginAsyncReadback(fboW, fboH);
                hasPendingPbo.element = true;
                if (img != this.videoImage) {
                    frameSignal.trySend-JP2dKIU((Object)Unit.INSTANCE);
                }
                ** GOTO lbl31
lbl117:
                // 1 sources

                if (this.pixelBufMem == null) ** GOTO lbl31
                cgl.readPixels(fboW, fboH, (Pointer)pixBuf);
                v5 = img.getRaster().getDataBuffer();
                Intrinsics.checkNotNull((Object)v5, (String)"null cannot be cast to non-null type java.awt.image.DataBufferInt");
                pixels = ((DataBufferInt)v5).getData();
                pixBuf.read(0L, pixels, 0, pixels.length);
                this.publishVideoFrame(img);
                ** GOTO lbl31
lbl125:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final boolean createSwRenderContext(LibMpv mpv, Pointer ctx) {
        void var2_4;
        Memory memory;
        void var1_2;
        PlatformPlayer platformPlayer;
        Memory params = new Memory(32L);
        Memory swStr = new Memory(3L);
        swStr.setString(0L, "sw");
        params.setInt(0L, 1);
        params.setPointer(8L, (Pointer)swStr);
        params.setInt(16L, 0);
        params.setPointer(24L, null);
        PointerByReference renderCtxRef = new PointerByReference();
        int err = mpv.mpv_render_context_create(renderCtxRef, ctx, (Pointer)platformPlayer);
        String cfr_ignored_0 = "[MPV-SW] mpv_render_context_create result: " + err;
        if (var1_2 < 0) {
            return false;
        }
        this.renderContext = renderCtxRef.getValue();
        this.renderParamsMem = new Memory(80L);
        this.sizeDataMem = new Memory(8L);
        Memory it = memory = new Memory(5L);
        platformPlayer = this;
        var2_4.setString(0L, "bgr0");
        platformPlayer.fmtStrMem = memory;
        this.strideDataMem = new Memory(8L);
        this.renderActive = true;
        this.renderJob = BuildersKt.launch$default((CoroutineScope)this.scope, (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)2, null);
        return true;
    }

    /*
     * Unable to fully structure code
     */
    private final Object renderLoopSw(Continuation<? super Unit> $completion) {
        if (!($completion instanceof renderLoopSw.1)) ** GOTO lbl-1000
        var14_2 = $completion;
        if ((var14_2.label & -2147483648) != 0) {
            var14_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                LibMpv L$0$5f790d9c;
                Pointer L$1$5f790d9c;
                Object L$2;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ PlatformPlayer this$0;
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
                    return PlatformPlayer.access$renderLoopSw(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var15_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.lib;
                if (v0 == null) {
                    return Unit.INSTANCE;
                }
                mpv = v0;
                v1 = this.renderContext;
                if (v1 == null) {
                    return Unit.INSTANCE;
                }
                rc = v1;
                "[MPV-SW] Render loop started, renderActive=" + this.renderActive;
                iteration = 0;
                renderImage = null;
lbl25:
                // 4 sources

                while (this.renderActive) {
                    $continuation.L$0$5f790d9c = mpv;
                    $continuation.L$1$5f790d9c = rc;
                    $continuation.L$2 = renderImage;
                    $continuation.I$0 = iteration;
                    $continuation.label = 1;
                    if (DelayKt.delay((long)16L, (Continuation)$continuation) == var15_6) {
                        return var15_6;
                    }
                    ** GOTO lbl41
                }
                break;
            }
            case 1: {
                iteration = $continuation.I$0;
                renderImage = (BufferedImage)$continuation.L$2;
                rc = $continuation.L$1$5f790d9c;
                mpv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl41:
                // 2 sources

                ++iteration;
                panelW = RangesKt.coerceAtLeast((int)this.videoPanel.getWidth(), (int)2);
                panelH = RangesKt.coerceAtLeast((int)this.videoPanel.getHeight(), (int)2);
                stride = panelW << 2;
                if (panelW != this.lastBufW || panelH != this.lastBufH || renderImage == null) {
                    renderImage = new BufferedImage(panelW, panelH, 1);
                    this.pixelBufMem = new Memory((long)panelW * (long)panelH << 2);
                    this.lastBufW = panelW;
                    this.lastBufH = panelH;
                    "[MPV-SW] Buffer resized: " + panelW + "x" + panelH;
                }
                img = renderImage;
                if (this.pixelBufMem == null || this.renderParamsMem == null || this.sizeDataMem == null || this.strideDataMem == null || this.fmtStrMem == null) ** GOTO lbl25
                sd.setInt(0L, panelW);
                sd.setInt(4L, panelH);
                rp.setInt(0L, 17);
                rp.setPointer(8L, (Pointer)sd);
                rp.setInt(16L, 18);
                rp.setPointer(24L, (Pointer)fmt);
                strd.setLong(0L, (long)stride);
                rp.setInt(32L, 19);
                rp.setPointer(40L, (Pointer)strd);
                rp.setInt(48L, 20);
                rp.setPointer(56L, (Pointer)pixBuf);
                rp.setInt(64L, 0);
                rp.setPointer(72L, null);
                err = mpv.mpv_render_context_render(rc, (Pointer)rp);
                if (iteration <= 10 || iteration % 200 == 0) {
                    "[MPV-SW] iter=" + iteration + " render=" + err + " size=" + panelW + "x" + panelH;
                }
                if (err < 0) ** GOTO lbl25
                v2 = img.getRaster().getDataBuffer();
                Intrinsics.checkNotNull((Object)v2, (String)"null cannot be cast to non-null type java.awt.image.DataBufferInt");
                pixels = ((DataBufferInt)v2).getData();
                pixBuf.read(0L, pixels, 0, pixels.length);
                this.publishVideoFrame(img);
                ** GOTO lbl25
            }
        }
        "[MPV-SW] Render loop ended, iters=" + (int)var3_8;
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final void publishVideoFrame(BufferedImage image) {
        if (this.videoImage != image) {
            void var1_1;
            this.videoImage = var1_1;
            this.videoPanel.repaint();
            return;
        }
        this.requestVideoRepaint();
    }

    private final void requestVideoRepaint() {
        if (this.paintPending.compareAndSet(false, true)) {
            this.videoPanel.repaint();
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void destroyFallbackRenderer(LibMpv mpv) {
        this.renderActive = false;
        Channel<Unit> channel = this.renderFrameSignal;
        if (channel != null) {
            SendChannel.close$default((SendChannel)((SendChannel)channel), null, (int)1, null);
        }
        this.renderFrameSignal = null;
        Job activeRenderJob = this.renderJob;
        this.renderJob = null;
        if (activeRenderJob != null) {
            BuildersKt.runBlockingK$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(activeRenderJob, null){
                private int label;
                private /* synthetic */ Job $activeRenderJob;
                {
                    void var2_2;
                    void var1_1;
                    this.$activeRenderJob = var1_1;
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
                            if (this.$activeRenderJob.join((Continuation)this) != object) return Unit.INSTANCE;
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
            }), (int)1, null);
        }
        Pointer activeRenderContext = this.renderContext;
        GlContextBridge activeGlContext = this.glContext;
        ExecutorService activeExecutor = this.glExecutor;
        if (activeRenderContext != null && activeGlContext != null && activeExecutor != null) {
            mpv = activeExecutor.submit(() -> PlatformPlayer.destroyFallbackRenderer$lambda$0(activeGlContext, (LibMpv)mpv, activeRenderContext));
            mpv.get();
        } else {
            void var3_3;
            Pointer pointer = activeRenderContext;
            if (pointer != null) {
                void var2_2;
                void var1_1;
                Pointer p0 = pointer;
                var1_1.mpv_render_context_free((Pointer)var2_2);
            }
            void v2 = var3_3;
            if (v2 != null) {
                v2.destroy();
            }
        }
        ExecutorService executorService = activeExecutor;
        if (executorService != null) {
            executorService.shutdown();
        }
        this.renderContext = null;
        this.glContext = null;
        this.glExecutor = null;
        this.glCallbackRef = null;
        this.updateCallbackRef = null;
    }

    /*
     * WARNING - void declaration
     */
    private final void captureLinuxVulkanDevice(String messagePrefix, String message) {
        void var2_4;
        Object object;
        String deviceName;
        if (!this.isLinux || !StringsKt.contains$default((CharSequence)messagePrefix, (CharSequence)"libplacebo", (boolean)false, (int)2, null)) {
            return;
        }
        String string2 = LinuxVideoAccelerationSupport.parseVulkanDeviceName$KawaiiAnimesKMP_composeApp(message);
        if (string2 != null) {
            deviceName = string2;
            object = this.lifecycleLock;
            synchronized (object) {
                ((Collection)this.discoveredLinuxVulkanDevices).add(deviceName);
            }
        }
        String string3 = LinuxVideoAccelerationSupport.parseSelectedVulkanDeviceName$KawaiiAnimesKMP_composeApp((String)var2_4);
        if (string3 != null) {
            deviceName = string3;
            object = this.lifecycleLock;
            synchronized (object) {
                void var1_1;
                this.selectedLinuxVulkanDevice = deviceName;
                ((Collection)this.discoveredLinuxVulkanDevices).add(var1_1);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private final boolean scheduleLinuxGpuFallback(LibMpv mpv, Pointer ctx, DesktopPlaybackBackend backend) {
        void var3_3;
        void var2_2;
        void var1_1;
        Object object;
        if (!this.isLinux || !LinuxVideoAccelerationSupport.INSTANCE.getHasMultipleGpuVendors()) {
            return false;
        }
        if (LinuxVideoAccelerationSupport.INSTANCE.isDirectHardwareDecoder$KawaiiAnimesKMP_composeApp(backend.getHwdec())) {
            return false;
        }
        if (System.getProperty("kawaii.mpv.hwdec") != null || System.getProperty("kawaii.mpv.vaapiDevice") != null) {
            return false;
        }
        DesktopPlaybackRequest desktopPlaybackRequest = this.activePlaybackRequest;
        if (desktopPlaybackRequest == null) {
            return false;
        }
        DesktopPlaybackRequest request2 = desktopPlaybackRequest;
        Object object2 = this.lifecycleLock;
        synchronized (object2) {
            Object object3;
            Object p0;
            Object object4;
            Object p02;
            Object object5;
            Object object6;
            String string2 = this.selectedLinuxVulkanDevice;
            if (string2 != null) {
                object6 = string2;
                object5 = this.attemptedLinuxVulkanDevices;
                p02 = object6;
                ((HashSet)object5).add((String)p02);
            }
            if ((object4 = this.linuxPlaybackRouteOverride) != null && (object4 = ((LinuxGpuPlaybackRoute)object4).getVulkanDeviceName()) != null) {
                object5 = object4;
                p02 = this.attemptedLinuxVulkanDevices;
                p0 = object5;
                ((HashSet)p02).add(p0);
            }
            p0 = LinuxVideoAccelerationSupport.chooseNextHybridPlaybackRoute$KawaiiAnimesKMP_composeApp$default$40fc4433(LinuxVideoAccelerationSupport.INSTANCE, this.discoveredLinuxVulkanDevices, this.selectedLinuxVulkanDevice, this.attemptedLinuxVulkanDevices, null, 8);
            if (p0 != null) {
                Object it = object6 = p0;
                ((Collection)this.attemptedLinuxVulkanDevices).add(((LinuxGpuPlaybackRoute)it).getVulkanDeviceName());
                object3 = object6;
            } else {
                object3 = null;
            }
            Object object7 = object3;
            // MONITOREXIT @DISABLED, blocks:[0, 1] lbl36 : MonitorExitStatement: MONITOREXIT : var8_5
            object = object7;
        }
        if (object == null) {
            return false;
        }
        Object route = object;
        if (!this.linuxGpuFallbackInProgress.compareAndSet(false, true)) {
            return true;
        }
        Long l = this.readPositionMs((LibMpv)var1_1, (Pointer)var2_2);
        long resumePositionMs = l != null ? l.longValue() : request2.getStartPositionMs();
        Anime4KShaderManager.Quality preservedAnime4KQuality = this.requestedAnime4KQuality;
        this.playbackPhase = DesktopPlaybackPhase.PREPARING;
        this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 188));
        String string3 = var3_3.getHwdec();
        LinuxGpuVendor linuxGpuVendor = ((LinuxGpuPlaybackRoute)route).getVendor();
        String string4 = ((LinuxGpuPlaybackRoute)route).getVulkanDeviceName();
        String string5 = ((LinuxGpuPlaybackRoute)route).getVaapiDevice();
        if (string5 == null) {
            string5 = "n/a";
        }
        String cfr_ignored_0 = "[MPV-GPU-FAILOVER] hwdec=" + string3 + "; switching renderer+decoder to " + linuxGpuVendor + " device='" + string4 + "' vaapi=" + string5;
        long fallbackGeneration = this.playbackGeneration.get();
        this.linuxGpuFallbackJob = BuildersKt.launch$default((CoroutineScope)this.scope, (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, fallbackGeneration, (LinuxGpuPlaybackRoute)route, preservedAnime4KQuality, request2, resumePositionMs, null){
            private int label;
            private /* synthetic */ PlatformPlayer this$0;
            private /* synthetic */ long $fallbackGeneration;
            private /* synthetic */ LinuxGpuPlaybackRoute $route;
            private /* synthetic */ Anime4KShaderManager.Quality $preservedAnime4KQuality;
            private /* synthetic */ DesktopPlaybackRequest $request;
            private /* synthetic */ long $resumePositionMs;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$fallbackGeneration = var2_2;
                this.$route = $route;
                this.$preservedAnime4KQuality = $preservedAnime4KQuality;
                this.$request = $request;
                this.$resumePositionMs = $resumePositionMs;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public final Object invokeSuspend(Object $result) {
                var2_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        try {
                            if (!PlatformPlayer.access$isPlaybackGenerationCurrent(this.this$0, this.$fallbackGeneration)) {
                                $result = Unit.INSTANCE;
                                return $result;
                            }
                            PlatformPlayer.access$stopInternal(this.this$0, false);
                            this.label = 1;
                            if (YieldKt.yield((Continuation)((Continuation)this)) == var2_3) {
                                return var2_3;
                            }
lbl13:
                            // 3 sources

                            while (true) {
                                if (PlatformPlayer.access$getPlaybackGeneration$p(this.this$0).get() != this.$fallbackGeneration + 1L) {
                                    $result = Unit.INSTANCE;
                                    return $result;
                                }
                                PlatformPlayer.access$setLinuxPlaybackRouteOverride$p(this.this$0, this.$route);
                                PlatformPlayer.access$setRequestedAnime4KQuality$p(this.this$0, this.$preservedAnime4KQuality);
                                PlatformPlayer.access$prepareInternal(this.this$0, this.$request.getUrl(), this.$request.getHeaders(), this.$request.isOffline(), RangesKt.coerceAtLeast((long)this.$resumePositionMs, (long)0L), this.$request.getBypassCache(), false);
                                return Unit.INSTANCE;
                            }
                        }
                        catch (CancellationException v0) {
                            $result = v0;
                            throw v0;
                        }
                        catch (Throwable v1) {
                            $result = PlatformPlayer.access$getLog$p(this.this$0);
                            var2_3 = this.$route;
                            $this$iv.getTag();
                            $this$iv = $this$iv;
                            severity$iv$iv = Severity.Error;
                            if (var1_1.getConfig().getMinSeverity().compareTo((Enum)var3_4) <= 0) {
                                "No se pudo reiniciar mpv sobre " + var2_3.getVendor();
                            }
                            var1_1 = (PlaybackState)PlatformPlayer.access$get_state$p(this.this$0).getValue();
                            var2_3 = new PlaybackError(-8, "No se pudo inicializar una GPU compatible para el video.");
                            PlatformPlayer.access$get_state$p(this.this$0).setValue((Object)PlaybackState.copy$default$5b8a5aa(var1_1, false, false, false, 0L, 0L, 0L, (PlaybackError)var2_3, false, 188));
                            return Unit.INSTANCE;
                        }
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        ** continue;
                    }
                    default: {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                finally {
                    PlatformPlayer.access$getLinuxGpuFallbackInProgress$p(this.this$0).set(false);
                    PlatformPlayer.access$setLinuxGpuFallbackJob$p(this.this$0, null);
                }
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
        }), (int)2, null);
        return true;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void eventLoop(LibMpv mpv, Pointer ctx) {
        eventCount = 0;
        block28: while (true) {
            var5_6 = this.eventWaitLock;
            synchronized (var5_6) {
                if (!this.isInitialized || this.mpvHandle != ctx) {
                    break;
                }
                var4_4 = mpv.mpv_wait_event(ctx, 0.1);
            }
            event = var4_4;
            var5_6 = this.lifecycleLock;
            synchronized (var5_6) {
                if (!this.isInitialized || this.mpvHandle != ctx) {
                    break;
                }
                eventId = MpvEvent.INSTANCE.getEventId(event);
                block8 : switch (eventId) {
                    case 0: {
                        continue block28;
                    }
                    case 11: {
                        if (this.mpvReady.isCompleted()) break;
                        this.mpvReady.complete((Object)Unit.INSTANCE);
                        break;
                    }
                    case 2: {
                        data /* !! */  = MpvEvent.INSTANCE.getData(event);
                        if (data /* !! */  == null) break;
                        v0 /* !! */  = data /* !! */ .getPointer(16L);
                        if (v0 /* !! */  == null || (v0 /* !! */  = v0 /* !! */ .getString(0L)) == null || (v0 /* !! */  = StringsKt.trim((CharSequence)((CharSequence)v0 /* !! */ )).toString()) == null) {
                            v0 /* !! */  = text /* !! */  = "";
                        }
                        if ((v1 /* !! */  = data /* !! */ .getPointer(0L)) == null || (v1 /* !! */  = v1 /* !! */ .getString(0L)) == null) {
                            v1 /* !! */  = prefix /* !! */  = "?";
                        }
                        if (!(((CharSequence)text /* !! */ ).length() > 0)) break;
                        var9_16 /* !! */  = text /* !! */ ;
                        var8_14 = prefix /* !! */ ;
                        data /* !! */  = this;
                        if (data /* !! */ .isLinux && StringsKt.contains$default((CharSequence)((CharSequence)var8_14), (CharSequence)"libplacebo", (boolean)false, (int)2, null)) {
                            if (LinuxVideoAccelerationSupport.parseVulkanDeviceName$KawaiiAnimesKMP_composeApp((String)var9_16 /* !! */ ) != null) {
                                var11_22 = data /* !! */ .lifecycleLock;
                                synchronized (var11_22) {
                                    ((Collection)data /* !! */ .discoveredLinuxVulkanDevices).add(var10_21 /* !! */ );
                                }
                            }
                            if (LinuxVideoAccelerationSupport.parseSelectedVulkanDeviceName$KawaiiAnimesKMP_composeApp((String)var9_16 /* !! */ ) != null) {
                                var11_22 = data /* !! */ .lifecycleLock;
                                synchronized (var11_22) {
                                    data /* !! */ .selectedLinuxVulkanDevice = var10_21 /* !! */ ;
                                    ((Collection)data /* !! */ .discoveredLinuxVulkanDevices).add(var10_21 /* !! */ );
                                }
                            }
                        }
                        "[MPV-LOG] [" + (String)prefix /* !! */  + "] " + PlatformPlayer_desktopKt.sanitizeDesktopMpvLog((String)text /* !! */ );
                        break;
                    }
                    case 6: {
                        this.playbackPhase = DesktopPlaybackPhase.PREPARING;
                        this.pausedForCache = false;
                        this.seekingInProgress = false;
                        this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 125));
                        break;
                    }
                    case 8: {
                        if (this.playbackPhase == DesktopPlaybackPhase.ERROR) {
                            continue block28;
                        }
                        this.playbackPhase = DesktopPlaybackPhase.LOADED;
                        if (this.pendingRestoreSeekMs >= 0L) {
                            target = this.pendingRestoreSeekMs;
                            this.pendingRestoreSeekMs = -1L;
                            this.activeRestoreTargetMs = target;
                            this.restoreSeekEventReceived = false;
                            this.restoreUsedPreviousKeyframe = false;
                            this.playbackPhase = DesktopPlaybackPhase.SEEKING;
                            "[MPV-EVT] Restoring position: " + target + "ms";
                            v2 = new String[3];
                            prefix /* !! */  = v2;
                            v2[0] = "seek";
                            prefix /* !! */ [1] = String.valueOf((double)target / 1000.0);
                            prefix /* !! */ [2] = "absolute+exact";
                            LibMpvKt.command(mpv, ctx, prefix /* !! */ );
                        }
                        v3 = this.activePlaybackRequest;
                        v4 = v3 != null ? v3.isOffline() : false;
                        if (v4 && this.activeRestoreTargetMs >= 0L) {
                            v5 = this;
                            v5.armLoadingTimeout(v5.playbackGeneration.get(), true, mpv, ctx, true);
                        }
                        this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 188));
                        break;
                    }
                    case 20: {
                        this.seekingInProgress = true;
                        this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 125));
                        this.recordDiagnosticSnapshot$KawaiiAnimesKMP_composeApp("seek");
                        if (this.playbackPhase != DesktopPlaybackPhase.SEEKING) break;
                        this.restoreSeekEventReceived = true;
                        break;
                    }
                    case 21: {
                        if (this.playbackPhase == DesktopPlaybackPhase.ERROR) {
                            continue block28;
                        }
                        var9_17 = ctx;
                        var8_14 = mpv;
                        data /* !! */  = this;
                        var10_21 /* !! */  = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14, var9_17, "video-codec");
                        text /* !! */  = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14, var9_17, "hwdec-current");
                        var11_24 = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14, var9_17, "hwdec-interop");
                        prefix /* !! */  = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14, var9_17, "current-gpu-context");
                        var12_25 = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14, var9_17, "current-tracks/video/codec-profile");
                        var13_28 = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14, var9_17, "video-params/pixelformat");
                        var14_29 = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14, var9_17, "video-params/hw-pixelformat");
                        var15_31 = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14, var9_17, "video-params/w");
                        var8_14 = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14, var9_17, "video-params/h");
                        v6 /* !! */  = data /* !! */ ;
                        v7 = StringsKt.toIntOrNull((String)var8_14);
                        if (v7 != null) {
                            var16_32 = v7;
                            var9_18 = ((Number)v7).intValue();
                            var17_33 /* !! */  = v6 /* !! */ ;
                            var9_18 = var9_18 > 0 ? 1 : 0;
                            v6 /* !! */  = var17_33 /* !! */ ;
                            v8 = var9_18 != 0 ? var16_32 : null;
                        } else {
                            v8 = null;
                        }
                        v6 /* !! */ .currentVideoHeight = v8;
                        data /* !! */ .diagnosticDecoderBackend = text /* !! */ ;
                        if (data /* !! */ .isLinux && !Intrinsics.areEqual((Object)prefix /* !! */ , (Object)"unknown")) {
                            data /* !! */ .diagnosticPresentationMode = "wid-" + (String)prefix /* !! */ ;
                            data /* !! */ .diagnosticPresentationInfo = "libmpv native window embedding (" + (String)prefix /* !! */  + ")";
                        }
                        if (!Intrinsics.areEqual((Object)(var16_32 = (String)prefix /* !! */  + "|" + var10_21 /* !! */  + "|" + var12_25 + "|" + var15_31 + "|" + (String)var8_14 + "|" + (String)text /* !! */  + "|" + var11_24 + "|" + var13_28 + "|" + var14_29 + "|" + (boolean)(var9_19 = PlatformPlayer_desktopKt.desktopPlaybackUsesZeroCopy(DesktopPlatform.INSTANCE.getOperatingSystem(), (String)prefix /* !! */ , (String)text /* !! */ ))), (Object)data /* !! */ .lastLoggedPlaybackBackend)) {
                            data /* !! */ .lastLoggedPlaybackBackend = var16_32;
                            "[MPV-DECODER] context=" + (String)prefix /* !! */  + " codec=" + var10_21 /* !! */  + " profile=" + var12_25 + " size=" + var15_31 + "x" + (String)var8_14 + " pixfmt=" + var13_28 + " hw-pixfmt=" + var14_29 + " hwdec=" + (String)text /* !! */  + " interop=" + var11_24 + " zero-copy=" + (boolean)var9_19;
                        }
                        backend = new DesktopPlaybackBackend(var10_21 /* !! */ , (String)text /* !! */ , (String)prefix /* !! */ , var13_28, var12_25, var14_29, var11_24, var15_31, (String)var8_14, (boolean)var9_19);
                        if (this.isLinux && !backend.getHasUsableLinuxVideoOutput()) {
                            v9 = this.loadingTimeoutJob;
                            if (v9 != null) {
                                Job.cancel$default((Job)v9, null, (int)1, null);
                            }
                            this.activeRestoreTargetMs = -1L;
                            this.restoreSeekEventReceived = false;
                            this.restoreUsedPreviousKeyframe = false;
                            this.playbackPhase = DesktopPlaybackPhase.ERROR;
                            v10 = new String[1];
                            text /* !! */  = v10;
                            v10[0] = "stop";
                            LibMpvKt.command(mpv, ctx, text /* !! */ );
                            text /* !! */  = (PlaybackState)this._state.getValue();
                            prefix /* !! */  = new PlaybackError(-8, backend.getLinuxFailureMessage());
                            this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)text /* !! */ , false, false, false, 0L, 0L, 0L, (PlaybackError)prefix /* !! */ , false, 188));
                            "[MPV-EVT] Rejected PLAYBACK_RESTART without usable video output: context=" + backend.getGpuContext() + " codec=" + backend.getCodec() + " pixfmt=" + backend.getPixelFormat();
                            continue block28;
                        }
                        hwdec = backend.getHwdec();
                        if (this.scheduleLinuxGpuFallback(mpv, ctx, backend)) {
                            continue block28;
                        }
                        v11 = accelerationWarning = this.isLinux != false && LinuxVideoAccelerationSupport.INSTANCE.isDirectHardwareDecoder$KawaiiAnimesKMP_composeApp(hwdec) == false ? LinuxVideoAccelerationSupport.INSTANCE.fallbackWarning$KawaiiAnimesKMP_composeApp(hwdec, this.configuredHwdec) : null;
                        if (!this.isLinux || accelerationWarning != null || !this.recommendedDriverWarningShown.compareAndSet(false, true)) ** GOTO lbl-1000
                        v12 = LinuxVideoAccelerationSupport.INSTANCE.getRecommendedDriverIssue();
                        if (v12 != null) {
                            v13 = v12.getRecommendation();
                        } else lbl-1000:
                        // 2 sources

                        {
                            v13 = null;
                        }
                        driverRecommendation /* !! */  = v13;
                        target = this.activeRestoreTargetMs;
                        actual /* !! */  = this.readPositionMs(mpv, ctx);
                        if (target >= 0L && !this.restoreSeekEventReceived) {
                            continue block28;
                        }
                        if (target >= 0L && this.restoreSeekEventReceived && actual /* !! */  == null) {
                            continue block28;
                        }
                        if (target >= 0L && this.restoreSeekEventReceived && actual /* !! */  != null && actual /* !! */ .longValue() > target + 500L && !this.restoreUsedPreviousKeyframe) {
                            this.restoreUsedPreviousKeyframe = true;
                            this.restoreSeekEventReceived = false;
                            safeAnchorMs = RangesKt.coerceAtLeast((long)(target - 40000L), (long)0L);
                            "[MPV-EVT] Exact restore landed late: target=" + target + "ms actual=" + (Long)actual /* !! */  + "ms; retrying from safe anchor=" + safeAnchorMs + "ms";
                            v14 = new String[3];
                            driverRecommendation /* !! */  = v14;
                            v14[0] = "seek";
                            driverRecommendation /* !! */ [1] = String.valueOf((double)safeAnchorMs / 1000.0);
                            driverRecommendation /* !! */ [2] = "absolute+keyframes";
                            LibMpvKt.command(mpv, ctx, driverRecommendation /* !! */ );
                            continue block28;
                        }
                        if (target >= 0L && this.restoreSeekEventReceived && actual /* !! */  != null && actual /* !! */ .longValue() > target + 500L) {
                            this.activeRestoreTargetMs = -1L;
                            this.restoreSeekEventReceived = false;
                            this.restoreUsedPreviousKeyframe = false;
                            this.playbackPhase = DesktopPlaybackPhase.SEEKING;
                            v15 = new String[3];
                            driverRecommendation /* !! */  = v15;
                            v15[0] = "seek";
                            driverRecommendation /* !! */ [1] = String.valueOf(0.0 / 1000.0);
                            driverRecommendation /* !! */ [2] = "absolute+keyframes";
                            LibMpvKt.command(mpv, ctx, driverRecommendation /* !! */ );
                            continue block28;
                        }
                        this.activeRestoreTargetMs = -1L;
                        v16 = this.loadingTimeoutJob;
                        if (v16 != null) {
                            Job.cancel$default((Job)v16, null, (int)1, null);
                        }
                        this.restoreSeekEventReceived = false;
                        this.restoreUsedPreviousKeyframe = false;
                        if (this.playbackPhase == DesktopPlaybackPhase.LOADED || this.playbackPhase == DesktopPlaybackPhase.SEEKING) {
                            mpv.mpv_set_property_string(ctx, "pause", "no");
                        }
                        this.playbackPhase = DesktopPlaybackPhase.ACTIVE;
                        this.pausedForCache = false;
                        this.seekingInProgress = false;
                        actual /* !! */  = (PlaybackState)this._state.getValue();
                        var8_15 = PlatformPlayer.isNativePlaying(mpv, ctx);
                        this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)actual /* !! */ , (boolean)var8_15, false, false, 0L, 0L, 0L, null, false, 124));
                        v17 = accelerationWarning;
                        if (accelerationWarning == null) {
                            v17 = driverRecommendation /* !! */ ;
                        }
                        this._warning.setValue((Object)v17);
                        driverRecommendation /* !! */  = this;
                        v18 = driverRecommendation /* !! */ .currentVideoHeight;
                        if (v18 == null) {
                            break;
                        }
                        var8_15 = v18;
                        v19 = driverRecommendation /* !! */ .appliedAnime4KSourceHeight;
                        var9_19 = var8_15;
                        if (v19 != null && v19 == var9_19) break;
                        var10_21 /* !! */  = driverRecommendation /* !! */ .currentQuality;
                        actual /* !! */  = var10_21 /* !! */ ;
                        v20 /* !! */  = var10_21 /* !! */  == Anime4KShaderManager.Quality.OFF == false ? var10_21 /* !! */  : null;
                        if (v20 /* !! */  == null) {
                            v20 /* !! */  = var9_20 /* !! */  = driverRecommendation /* !! */ .requestedAnime4KQuality;
                        }
                        if (v20 /* !! */  == Anime4KShaderManager.Quality.OFF) break;
                        BuildersKt.launch$default((CoroutineScope)driverRecommendation /* !! */ .scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((PlatformPlayer)driverRecommendation /* !! */ , (Anime4KShaderManager.Quality)var9_20 /* !! */ , null){
                            private int label;
                            private /* synthetic */ PlatformPlayer this$0;
                            private /* synthetic */ Anime4KShaderManager.Quality $quality;
                            {
                                void var3_3;
                                void var2_2;
                                void var1_1;
                                this.this$0 = var1_1;
                                this.$quality = var2_2;
                                super(2, (Continuation)var3_3);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var1_1;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                PlatformPlayer.access$applyAnime4KQuality(this.this$0, this.$quality);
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
                        break;
                    }
                    case 7: {
                        endData = MpvEvent.INSTANCE.getData((Pointer)driverRecommendation /* !! */ );
                        reason = endData != null ? endData.getInt(0L) : -1;
                        "[MPV-EVT] END_FILE reason=" + reason;
                        if (this.hasFailedHlsSource()) {
                            continue block28;
                        }
                        switch (reason) {
                            case 0: {
                                this.handlePlaybackEof(mpv, ctx);
                                if (!((PlaybackState)this._state.getValue()).isEnded()) break block8;
                                this.playbackPhase = DesktopPlaybackPhase.IDLE;
                                break;
                            }
                            case 4: {
                                v21 = this.loadingTimeoutJob;
                                if (v21 != null) {
                                    Job.cancel$default((Job)v21, null, (int)1, null);
                                }
                                v22 = endData;
                                errCode = v22 != null ? v22.getInt(4L) : -1;
                                "[MPV-EVT] END_FILE error, mpv_error=" + errCode;
                                this.playbackPhase = DesktopPlaybackPhase.ERROR;
                                v23 = errCode;
                                this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), false, false, false, 0L, 0L, 0L, new PlaybackError(v23, "Error de reproducci\u00f3n (mpv: " + v23 + ")"), false, 188));
                                break;
                            }
                            default: {
                                this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), false, false, false, 0L, 0L, 0L, null, false, 254));
                                break;
                            }
                        }
                        break;
                    }
                    case 22: {
                        if (MpvEvent.INSTANCE.getData((Pointer)errCode) == null) {
                            continue block28;
                        }
                        this.handlePropertyChange(mpv, ctx, data /* !! */ );
                        break;
                    }
                    case 1: {
                        break block28;
                    }
                    default: {
                        if (eventCount >= 20) break;
                        "[MPV-EVT] event=" + eventId;
                    }
                }
                var6_11 = eventCount;
                eventCount = var6_11 + 1;
            }
        }
        "[MPV-EVT] Event loop ended, events=" + (int)var3_3;
    }

    /*
     * WARNING - void declaration
     */
    private final DesktopPlaybackBackend logPlaybackBackend(LibMpv mpv, Pointer ctx2) {
        void var2_4;
        void var1_1;
        void var3_5;
        boolean zeroCopy;
        String signature;
        Integer n;
        String codec = PlatformPlayer.logPlaybackBackend$property(mpv, ctx2, "video-codec");
        String hwdec = PlatformPlayer.logPlaybackBackend$property(mpv, ctx2, "hwdec-current");
        String hwdecInterop = PlatformPlayer.logPlaybackBackend$property(mpv, ctx2, "hwdec-interop");
        String gpuContext = PlatformPlayer.logPlaybackBackend$property(mpv, ctx2, "current-gpu-context");
        String codecProfile = PlatformPlayer.logPlaybackBackend$property(mpv, ctx2, "current-tracks/video/codec-profile");
        String pixelFormat = PlatformPlayer.logPlaybackBackend$property(mpv, ctx2, "video-params/pixelformat");
        String hardwarePixelFormat = PlatformPlayer.logPlaybackBackend$property(mpv, ctx2, "video-params/hw-pixelformat");
        String videoWidth = PlatformPlayer.logPlaybackBackend$property(mpv, ctx2, "video-params/w");
        String videoHeight = PlatformPlayer.logPlaybackBackend$property(mpv, ctx2, "video-params/h");
        PlatformPlayer platformPlayer = this;
        Integer n2 = StringsKt.toIntOrNull((String)videoHeight);
        if (n2 != null) {
            int it;
            Integer n3 = n2;
            int ctx2 = ((Number)n2).intValue();
            PlatformPlayer platformPlayer2 = platformPlayer;
            it = it > 0 ? 1 : 0;
            platformPlayer = platformPlayer2;
            n = it != 0 ? n3 : null;
        } else {
            n = null;
        }
        platformPlayer.currentVideoHeight = n;
        this.diagnosticDecoderBackend = hwdec;
        if (this.isLinux && !Intrinsics.areEqual((Object)gpuContext, (Object)"unknown")) {
            this.diagnosticPresentationMode = "wid-" + gpuContext;
            this.diagnosticPresentationInfo = "libmpv native window embedding (" + gpuContext + ")";
        }
        if (!Intrinsics.areEqual((Object)(signature = gpuContext + "|" + codec + "|" + codecProfile + "|" + videoWidth + "|" + videoHeight + "|" + hwdec + "|" + hwdecInterop + "|" + pixelFormat + "|" + hardwarePixelFormat + "|" + (zeroCopy = PlatformPlayer_desktopKt.desktopPlaybackUsesZeroCopy(DesktopPlatform.INSTANCE.getOperatingSystem(), gpuContext, hwdec))), (Object)this.lastLoggedPlaybackBackend)) {
            this.lastLoggedPlaybackBackend = signature;
            String cfr_ignored_0 = "[MPV-DECODER] context=" + gpuContext + " codec=" + codec + " profile=" + codecProfile + " size=" + videoWidth + "x" + videoHeight + " pixfmt=" + pixelFormat + " hw-pixfmt=" + hardwarePixelFormat + " hwdec=" + hwdec + " interop=" + hwdecInterop + " zero-copy=" + zeroCopy;
        }
        return new DesktopPlaybackBackend((String)var3_5, hwdec, gpuContext, pixelFormat, codecProfile, hardwarePixelFormat, hwdecInterop, videoWidth, (String)var1_1, (boolean)var2_4);
    }

    /*
     * WARNING - void declaration
     */
    private final Long readPositionMs(LibMpv mpv, Pointer ctx) {
        void var2_2;
        Double d = PlatformPlayer.readDoubleProperty(mpv, (Pointer)var2_2, "playback-time");
        if (d != null) {
            return (long)(d * 1000.0);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static Double readDoubleProperty(LibMpv mpv, Pointer ctx, String name) {
        Double d;
        Pointer pointer = mpv.mpv_get_property_string(ctx, (String)((Object)d));
        if (pointer == null) {
            return null;
        }
        Pointer value = pointer;
        try {
            String string2 = value.getString(0L);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getString(...)");
            d = StringsKt.toDoubleOrNull((String)string2);
            mpv.mpv_free(value);
        }
        catch (Throwable throwable) {
            void var1_1;
            LibMpv libMpv;
            libMpv.mpv_free((Pointer)var1_1);
            throw throwable;
        }
        return d;
    }

    /*
     * WARNING - void declaration
     */
    private final void destroyNativeSession(LibMpv mpv, Pointer ctx) {
        void var2_3;
        void var1_1;
        Object object;
        this.isInitialized = false;
        try {
            mpv.mpv_wakeup(ctx);
        }
        catch (Throwable throwable) {
            object = throwable;
            String cfr_ignored_0 = "[MPV] mpv_wakeup failed: " + throwable.getMessage();
        }
        object = this.eventWaitLock;
        synchronized (object) {
        }
        Job job2 = this.eventJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.eventJob = null;
        if (this.isMac) {
            Object object2 = mpv;
            object = this;
            this.renderActive = false;
            Channel<Unit> channel = ((PlatformPlayer)object).renderFrameSignal;
            if (channel != null) {
                SendChannel.close$default((SendChannel)((SendChannel)channel), null, (int)1, null);
            }
            ((PlatformPlayer)object).renderFrameSignal = null;
            Job job3 = ((PlatformPlayer)object).renderJob;
            ((PlatformPlayer)object).renderJob = null;
            if (job3 != null) {
                BuildersKt.runBlockingK$default(null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)1, null);
            }
            job3 = ((PlatformPlayer)object).renderContext;
            GlContextBridge glContextBridge = ((PlatformPlayer)object).glContext;
            ExecutorService executorService = ((PlatformPlayer)object).glExecutor;
            if (job3 != null && glContextBridge != null && executorService != null) {
                object2 = executorService.submit(() -> PlatformPlayer.destroyFallbackRenderer$lambda$0(glContextBridge, (LibMpv)object2, (Pointer)job3));
                object2.get();
            } else {
                Job job4 = job3;
                if (job4 != null) {
                    job3 = job4;
                    object2.mpv_render_context_free((Pointer)job3);
                }
                GlContextBridge glContextBridge2 = glContextBridge;
                if (glContextBridge2 != null) {
                    glContextBridge2.destroy();
                }
            }
            ExecutorService executorService2 = executorService;
            if (executorService2 != null) {
                executorService2.shutdown();
            }
            ((PlatformPlayer)object).renderContext = null;
            ((PlatformPlayer)object).glContext = null;
            ((PlatformPlayer)object).glExecutor = null;
            ((PlatformPlayer)object).glCallbackRef = null;
            ((PlatformPlayer)object).updateCallbackRef = null;
        }
        this.mpvHandle = null;
        this.lib = null;
        var1_1.mpv_terminate_destroy((Pointer)var2_3);
    }

    /*
     * WARNING - void declaration
     */
    private static boolean isNativePlaying(LibMpv mpv, Pointer ctx) {
        boolean bl;
        Pointer pointer = mpv.mpv_get_property_string(ctx, "pause");
        if (pointer == null) {
            return false;
        }
        Pointer pause = pointer;
        try {
            bl = Intrinsics.areEqual((Object)pause.getString(0L), (Object)"no");
            mpv.mpv_free(pause);
        }
        catch (Throwable throwable) {
            void var1_1;
            LibMpv libMpv;
            libMpv.mpv_free((Pointer)var1_1);
            throw throwable;
        }
        return bl;
    }

    /*
     * WARNING - void declaration
     */
    private final void handlePlaybackEof(LibMpv mpv2, Pointer ctx) {
        void var3_5;
        void var2_4;
        PlaybackState playback = (PlaybackState)this._state.getValue();
        if (playback.isEnded() || this.playbackPhase == DesktopPlaybackPhase.ERROR || this.hasFailedHlsSource()) {
            return;
        }
        Job job2 = this.loadingTimeoutJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Long l = this.readPositionMs(mpv2, ctx);
        long positionMs = l != null ? l.longValue() : playback.getPositionMs();
        Double d = PlatformPlayer.readDoubleProperty(mpv2, (Pointer)var2_4, "duration");
        long nativeDurationMs = d != null ? (long)(d * 1000.0) : 0L;
        long durationMs = Math.max(playback.getDurationMs(), nativeDurationMs);
        DesktopPlaybackRequest desktopPlaybackRequest = this.activePlaybackRequest;
        boolean bl = desktopPlaybackRequest != null ? !desktopPlaybackRequest.isOffline() : false;
        boolean mpv2 = bl && durationMs - positionMs > 1500L;
        if (mpv2) {
            void var1_3;
            this.playbackPhase = DesktopPlaybackPhase.ERROR;
            String message = "La fuente HLS termin\u00f3 antes de tiempo (" + positionMs + " ms de " + durationMs + " ms)";
            String cfr_ignored_0 = "[MPV-EVT] " + message;
            this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa(playback, false, false, false, positionMs, durationMs, 0L, new PlaybackError(-100, (String)var1_3), false, 160));
            return;
        }
        this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)var3_5, false, false, true, 0L, 0L, 0L, null, false, 248));
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void handlePropertyChange(LibMpv mpv, Pointer ctx, Pointer propPtr) {
        void var2_2;
        void var1_1;
        void var3_3;
        block30: {
            block29: {
                double sec;
                block28: {
                    block27: {
                        block31: {
                            block26: {
                                String string2 = MpvEventProperty.INSTANCE.getName(propPtr);
                                if (string2 == null) {
                                    return;
                                }
                                String string3 = string2;
                                string3 = string2;
                                switch (string2.hashCode()) {
                                    case -1992012396: {
                                        if (!string3.equals("duration")) {
                                            return;
                                        }
                                        break block26;
                                    }
                                    case 1079051649: {
                                        if (!string3.equals("eof-reached")) {
                                            return;
                                        }
                                        break block27;
                                    }
                                    case -2104149808: {
                                        if (!string3.equals("demuxer-cache-duration")) {
                                            return;
                                        }
                                        break block28;
                                    }
                                    case 1029320607: {
                                        if (!string3.equals("paused-for-cache")) {
                                            return;
                                        }
                                        break block29;
                                    }
                                    case -965265601: {
                                        if (string3.equals("playback-time")) break;
                                        return;
                                    }
                                    case 1971820138: {
                                        if (!string3.equals("seeking")) {
                                            return;
                                        }
                                        break block30;
                                    }
                                    case 106440182: {
                                        if (!string3.equals("pause")) {
                                            return;
                                        }
                                        break block31;
                                    }
                                }
                                Double d = MpvEventProperty.INSTANCE.getDoubleValue(propPtr);
                                if (d == null) {
                                    return;
                                }
                                double d2 = d;
                                long posMs = (long)(d2 * 1000.0);
                                long nowNs = System.nanoTime();
                                if (nowNs - this.lastPositionStatePublishNs < 250000000L) {
                                    return;
                                }
                                this.lastPositionStatePublishNs = nowNs;
                                long bufMs = posMs + (long)(this.currentCacheDurationSec * 1000.0);
                                this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), false, false, false, posMs, 0L, bufMs, null, false, 215));
                                return;
                            }
                            Double d = MpvEventProperty.INSTANCE.getDoubleValue(propPtr);
                            if (d == null) {
                                return;
                            }
                            double sec2 = d;
                            this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), false, false, false, 0L, (long)(sec2 * 1000.0), 0L, null, false, 239));
                            return;
                        }
                        Boolean bl = MpvEventProperty.INSTANCE.getFlagValue(propPtr);
                        if (bl == null) {
                            return;
                        }
                        boolean paused = bl;
                        this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), !paused && !this.pausedForCache, false, false, 0L, 0L, 0L, null, this.isRebufferingOnline(!paused), 126));
                        return;
                    }
                    Boolean bl = MpvEventProperty.INSTANCE.getFlagValue(propPtr);
                    if (bl == null) {
                        return;
                    }
                    boolean paused = bl;
                    if (!paused) return;
                    this.handlePlaybackEof(mpv, ctx);
                    return;
                }
                Double d = MpvEventProperty.INSTANCE.getDoubleValue(propPtr);
                if (d == null) {
                    return;
                }
                this.currentCacheDurationSec = sec = d.doubleValue();
                return;
            }
            Boolean bl = MpvEventProperty.INSTANCE.getFlagValue(propPtr);
            if (bl == null) {
                return;
            }
            this.pausedForCache = bl;
            if (this.pausedForCache) {
                PlaybackState playbackState = (PlaybackState)this._state.getValue();
                boolean bl2 = this.isRebufferingOnline(PlatformPlayer.isNativePlaying(mpv, ctx));
                this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa(playbackState, false, true, false, 0L, 0L, 0L, null, bl2, 124));
                return;
            }
            if (this.seekingInProgress || this.playbackPhase != DesktopPlaybackPhase.ACTIVE) return;
            PlaybackState playbackState = (PlaybackState)this._state.getValue();
            boolean bl3 = PlatformPlayer.isNativePlaying(mpv, ctx);
            this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa(playbackState, bl3, false, false, 0L, 0L, 0L, null, false, 124));
            return;
        }
        Boolean bl = MpvEventProperty.INSTANCE.getFlagValue((Pointer)var3_3);
        if (bl == null) {
            return;
        }
        this.seekingInProgress = bl;
        if (this.seekingInProgress) {
            this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 125));
            return;
        }
        if (this.pausedForCache || this.playbackPhase != DesktopPlaybackPhase.ACTIVE) return;
        PlaybackState playbackState = (PlaybackState)this._state.getValue();
        boolean bl4 = PlatformPlayer.isNativePlaying((LibMpv)var1_1, (Pointer)var2_2);
        this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa(playbackState, bl4, false, false, 0L, 0L, 0L, null, false, 124));
    }

    private final boolean isRebufferingOnline(boolean playbackRequested) {
        if (playbackRequested && this.pausedForCache && !this.seekingInProgress && this.playbackPhase == DesktopPlaybackPhase.ACTIVE) {
            DesktopPlaybackRequest desktopPlaybackRequest = this.activePlaybackRequest;
            boolean bl = desktopPlaybackRequest != null ? !desktopPlaybackRequest.isOffline() : false;
            if (bl) {
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private static void applyNetworkHeaders(LibMpv mpv, Pointer ctx, String streamUrl, Map<String, String> headers) {
        void var1_1;
        LibMpv libMpv;
        void var3_3;
        String string2;
        boolean bl;
        Object value;
        Map.Entry<String, String> entry;
        Map<String, String> policyHeaders = StreamingRequestPolicy.INSTANCE.playbackHeaders(streamUrl, headers, StreamingClientProfile.MOBILE);
        String cleanUa = StringsKt.replace$default((String)"Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1", (String)",", (String)"", (boolean)false, (int)4, null);
        mpv.mpv_set_property_string(ctx, "user-agent", cleanUa);
        Object refererValue = null;
        Map<String, String> map2 = policyHeaders;
        Object object = map2.entrySet().iterator();
        while (object.hasNext()) {
            Map.Entry<String, String> entry2;
            entry = entry2 = object.next();
            String key = entry2.getKey();
            value = entry.getValue();
            String string3 = key.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
            if (!Intrinsics.areEqual((Object)string3, (Object)"referer")) {
                String string4 = key.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toLowerCase(...)");
                if (!Intrinsics.areEqual((Object)string4, (Object)"referrer")) continue;
            }
            refererValue = value;
            mpv.mpv_set_property_string(ctx, "referrer", (String)value);
        }
        Map fullMap = MapsKt.toMutableMap(policyHeaders);
        Object $this$none$iv = fullMap.keySet();
        if (!($this$none$iv instanceof Collection) || !((Collection)$this$none$iv).isEmpty()) {
            value = $this$none$iv.iterator();
            while (value.hasNext()) {
                entry = value.next();
                $this$none$iv = (String)((Object)entry);
                if (!StringsKt.equals((String)$this$none$iv, (String)"User-Agent", (boolean)true)) continue;
                bl = false;
                break;
            }
        } else {
            bl = true;
        }
        if (bl) {
            fullMap.put("User-Agent", cleanUa);
        }
        fullMap.put("Connection", "close");
        if (!fullMap.isEmpty()) {
            String headerFields = CollectionsKt.joinToString$default((Iterable)fullMap.entrySet(), (CharSequence)",", null, null, (int)0, null, PlatformPlayer::applyNetworkHeaders$lambda$2, (int)30, null);
            mpv.mpv_set_property_string(ctx, "http-header-fields", headerFields);
        }
        object = new StringBuilder();
        StringBuilder $this$applyNetworkHeaders_u24lambda_u243 = object;
        Object object2 = refererValue;
        if (object2 != null) {
            Object ref = object2;
            $this$applyNetworkHeaders_u24lambda_u243.append("Referer: " + StringsKt.replace$default((String)string2, (String)",", (String)"%2C", (boolean)false, (int)4, null) + "\r\n");
        }
        $this$applyNetworkHeaders_u24lambda_u243.append("Accept: */*\r\n");
        $this$applyNetworkHeaders_u24lambda_u243.append("Connection: close\r\n");
        string2 = ((StringBuilder)object).toString();
        String escapedHeaders = StringsKt.replace$default((String)string2, (String)",", (String)"\\,", (boolean)false, (int)4, null);
        String lavfOptions = "user_agent=" + (String)var3_3 + ",http_persistent=0,headers=" + escapedHeaders;
        mpv.mpv_set_property_string(ctx, "demuxer-lavf-o", lavfOptions);
        libMpv.mpv_set_property_string((Pointer)var1_1, "stream-lavf-o", lavfOptions);
        String cfr_ignored_0 = "[MPV-NET] Request headers applied (" + fullMap.size() + " fields)";
    }

    private final boolean hasFailedHlsSource() {
        DesktopPlaybackRequest desktopPlaybackRequest = this.activePlaybackRequest;
        return (desktopPlaybackRequest != null ? !desktopPlaybackRequest.isOffline() : false) && this.hlsProxy.getSourceHasFailed$KawaiiAnimesKMP_composeApp();
    }

    /*
     * WARNING - void declaration
     */
    private final void installProxyFailureHandler(long generation) {
        void var1_1;
        this.hlsProxy.setOnSourceFailed((Function1<? super String, Unit>)((Function1)arg_0 -> PlatformPlayer.installProxyFailureHandler$lambda$0(this, (long)var1_1, arg_0)));
    }

    /*
     * WARNING - void declaration
     */
    private void prepare(String url, Map<String, String> headers, boolean isOffline, long startPositionMs, boolean bypassCache) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        Intrinsics.checkNotNullParameter(headers, (String)"headers");
        this.prepareInternal((String)var1_1, (Map<String, String>)var2_2, (boolean)var3_3, startPositionMs, bypassCache, true);
    }

    public static /* synthetic */ void prepare$default$77cc72c8(PlatformPlayer platformPlayer, String string2, Map map2, boolean bl, long l, boolean bl2, int n) {
        if ((n & 2) != 0) {
            map2 = MapsKt.emptyMap();
        }
        if ((n & 4) != 0) {
            bl = false;
        }
        if ((n & 8) != 0) {
            l = 0L;
        }
        if ((n & 0x10) != 0) {
            bl2 = false;
        }
        boolean bl3 = bl2;
        long l2 = l;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"url");
        Intrinsics.checkNotNullParameter((Object)map2, (String)"headers");
        platformPlayer.prepareInternal(string2, map2, bl, l2, bl3, true);
    }

    /*
     * WARNING - void declaration
     */
    private final void prepareInternal(String url, Map<String, String> headers, boolean isOffline, long startPositionMs, boolean bypassCache, boolean resetLinuxGpuRoutes2) {
        void var2_3;
        void var3_4;
        void this_$iv$iv;
        void var1_1;
        LinuxVideoDriverIssue linuxVideoDriverIssue;
        if (this.nativePlaybackDisabledForTests) {
            this._state.setValue((Object)new PlaybackState(false, true, false, 0L, 0L, 0L, null, false, 253));
            return;
        }
        this.activePlaybackRequest = new DesktopPlaybackRequest(url, MapsKt.toMap(headers), isOffline, startPositionMs, bypassCache);
        if (this.isLinux && resetLinuxGpuRoutes2) {
            Job job2 = this.linuxGpuFallbackJob;
            if (job2 != null) {
                Job.cancel$default((Job)job2, null, (int)1, null);
            }
            this.linuxGpuFallbackJob = null;
            Object object = this.lifecycleLock;
            synchronized (object) {
                this.attemptedLinuxVulkanDevices.clear();
                if (!this.isInitialized) {
                    this.discoveredLinuxVulkanDevices.clear();
                    this.selectedLinuxVulkanDevice = null;
                    this.linuxPlaybackRouteOverride = null;
                }
            }
            this.linuxGpuFallbackInProgress.set(false);
        }
        if (this.isLinux && (linuxVideoDriverIssue = LinuxVideoAccelerationSupport.INSTANCE.getMissingDriverIssue()) != null) {
            LinuxVideoDriverIssue issue = linuxVideoDriverIssue;
            this._state.setValue((Object)new PlaybackState(false, false, false, 0L, 0L, 0L, new PlaybackError(-7, var1_1.getMessage()), false, 189));
            return;
        }
        Logger $this$iv = this.log;
        $this$iv.getTag();
        BaseLogger resetLinuxGpuRoutes2 = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "prepare: " + (String)var1_1 + " (" + headers.size() + " headers)";
        }
        long generation = this.playbackGeneration.incrementAndGet();
        boolean bl = true;
        bl = false;
        PlatformPlayer platformPlayer = this;
        platformPlayer.cancelAnime4KPerformanceMeasurement(false);
        this.currentVideoHeight = null;
        this.appliedAnime4KSourceHeight = null;
        Job job3 = this.prepareJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        Job job4 = this.swapJob;
        if (job4 != null) {
            Job.cancel$default((Job)job4, null, (int)1, null);
        }
        Job job5 = this.loadingTimeoutJob;
        if (job5 != null) {
            Job.cancel$default((Job)job5, null, (int)1, null);
        }
        this._state.setValue((Object)new PlaybackState(false, true, false, 0L, 0L, 0L, null, false, 253));
        this.prepareJob = BuildersKt.launch$default((CoroutineScope)this.scope, (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, generation, (boolean)var3_4, (Map<String, String>)var2_3, bypassCache, (String)var1_1, startPositionMs, null){
            private LibMpv L$0$5f790d9c;
            private Pointer L$1$5f790d9c;
            private Object L$2;
            private int I$0;
            private long J$0;
            private int label;
            private /* synthetic */ PlatformPlayer this$0;
            private /* synthetic */ long $generation;
            private /* synthetic */ boolean $isOffline;
            private /* synthetic */ Map<String, String> $headers;
            private /* synthetic */ boolean $bypassCache;
            private /* synthetic */ String $url;
            private /* synthetic */ long $startPositionMs;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$generation = var2_2;
                this.$isOffline = $isOffline;
                this.$headers = $headers;
                this.$bypassCache = $bypassCache;
                this.$url = $url;
                this.$startPositionMs = $startPositionMs;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                var12_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        v0 = PlatformPlayer.access$ensureInitialized(this.this$0, this.$generation, (Continuation)this);
                        ** if (v0 != var12_2) goto lbl10
lbl9:
                        // 1 sources

                        return var12_2;
lbl10:
                        // 1 sources

                        ** GOTO lbl15
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl15:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) {
                            return Unit.INSTANCE;
                        }
                        if (!PlatformPlayer.access$isPlaybackGenerationCurrent(this.this$0, this.$generation)) {
                            return Unit.INSTANCE;
                        }
                        v1 = PlatformPlayer.access$getLib$p(this.this$0);
                        if (v1 == null) {
                            return Unit.INSTANCE;
                        }
                        mpv = v1;
                        v2 = PlatformPlayer.access$getMpvHandle$p(this.this$0);
                        if (v2 == null) {
                            return Unit.INSTANCE;
                        }
                        ctx = v2;
                        this.L$0$5f790d9c = mpv;
                        this.L$1$5f790d9c = ctx;
                        this.label = 2;
                        v3 = TimeoutKt.withTimeoutOrNull((long)1000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null){
                            private int label;
                            private /* synthetic */ PlatformPlayer this$0;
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
                                        if (PlatformPlayer.access$getMpvReady$p(this.this$0).await((Continuation)this) != object) return Unit.INSTANCE;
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
                        }), (Continuation)((Continuation)this));
                        ** if (v3 != var12_2) goto lbl33
lbl32:
                        // 1 sources

                        return var12_2;
lbl33:
                        // 1 sources

                        ** GOTO lbl40
                    }
                    case 2: {
                        ctx = this.L$1$5f790d9c;
                        mpv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl40:
                        // 2 sources

                        if ((Unit)v3 == null) {
                            $this$iv = PlatformPlayer.access$getLog$p(this.this$0);
                            $this$iv.getTag();
                            var9_8 /* !! */  = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Warn;
                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                        }
                        if (!PlatformPlayer.access$isPlaybackGenerationCurrent(this.this$0, this.$generation)) {
                            return Unit.INSTANCE;
                        }
                        if (!this.$isOffline) {
                            if (!PlatformPlayer.access$getHlsProxy$p(this.this$0).isRunning()) {
                                PlatformPlayer.access$getHlsProxy$p(this.this$0).start();
                            }
                            PlatformPlayer.access$getHlsProxy$p(this.this$0).updateHeaders(this.$headers, this.$bypassCache);
                            PlatformPlayer.access$installProxyFailureHandler(this.this$0, this.$generation);
                            v4 = PlatformPlayer.access$getHlsProxy$p(this.this$0).proxyUrl(this.$url);
                        } else {
                            v4 = StringsKt.replace$default((String)this.$url, (String)"\\", (String)"/", (boolean)false, (int)4, null);
                        }
                        safeUrl = v4;
                        v5 = isHlsSource = this.$isOffline == false || StringsKt.endsWith((String)StringsKt.substringBefore$default((String)this.$url, (char)'?', null, (int)2, null), (String)".m3u8", (boolean)true) != false ? 1 : 0;
                        if (!PlatformPlayer.access$isPlaybackGenerationCurrent(this.this$0, this.$generation)) {
                            return Unit.INSTANCE;
                        }
                        "[MPV] loadfile: " + (String)(this.$isOffline == false ? "via proxy :" + PlatformPlayer.access$getHlsProxy$p(this.this$0).getPort() : "local");
                        var6_12 = PlatformPlayer.access$getLifecycleLock$p(this.this$0);
                        var7_14 = this.this$0;
                        var8_16 = this.$generation;
                        var10_10 = this.$isOffline;
                        var11_20 = this.$url;
                        var5_21 = this.$headers;
                        var13_24 = this.$startPositionMs;
                        synchronized (var6_12) {
                            if (PlatformPlayer.access$isPlaybackGenerationCurrent(var7_14, var8_16) && Intrinsics.areEqual((Object)PlatformPlayer.access$getMpvHandle$p(var7_14), (Object)ctx) && PlatformPlayer.access$getLib$p(var7_14) == mpv) {
                                if (!var10_10) {
                                    PlatformPlayer.access$applyNetworkHeaders(var7_14, (LibMpv)mpv, ctx, var11_20, var5_21);
                                }
                                seekOffsetResult = mpv.mpv_set_property_string(ctx, "hr-seek-demuxer-offset", isHlsSource != 0 ? "20" : "0");
                                "[MPV] restore demuxer offset=" + (isHlsSource != 0 ? 20 : 0) + "s (result=" + seekOffsetResult + ", hls=" + (isHlsSource != 0) + ")";
                                PlatformPlayer.access$setPendingRestoreSeekMs$p(var7_14, -1L);
                                var5_21 = Boxing.boxLong((long)var13_24);
                                var19_25 = ((Number)var5_21).longValue();
                                var8_17 = var7_14;
                                v6 /* !! */  = Boxing.boxBoolean((boolean)(it > 0L)) != false ? var5_21 : null;
                                PlatformPlayer.access$setActiveRestoreTargetMs$p(var8_17, v6 /* !! */  != null ? v6 /* !! */ .longValue() : -1L);
                                v7 = var7_14;
                                PlatformPlayer.access$setRestoreSeekEventReceived$p(v7, PlatformPlayer.access$getActiveRestoreTargetMs$p(v7) >= 0L);
                                PlatformPlayer.access$setRestoreUsedPreviousKeyframe$p(var7_14, false);
                                PlatformPlayer.access$setPlaybackPhase$p(var7_14, DesktopPlaybackPhase.PREPARING);
                                mpv.mpv_set_property_string(ctx, "start", String.valueOf((double)RangesKt.coerceAtLeast((long)var13_24, (long)0L) / 1000.0));
                                mpv.mpv_set_property_string(ctx, "pause", "yes");
                                v8 = new String[3];
                                var5_21 = v8;
                                v8[0] = "loadfile";
                                var5_21[1] = safeUrl;
                                var5_21[2] = "replace";
                                LibMpvKt.command((LibMpv)mpv, ctx, var5_21);
                                v9 = new String[4];
                                var5_21 = v9;
                                v9[0] = "change-list";
                                var5_21[1] = "glsl-shaders";
                                var5_21[2] = "clr";
                                var5_21[3] = "";
                                LibMpvKt.command((LibMpv)mpv, ctx, var5_21);
                                PlatformPlayer.access$setCurrentQuality$p(var7_14, Anime4KShaderManager.Quality.OFF);
                                PlatformPlayer.access$get_effectiveAnime4KQuality$p(var7_14).setValue((Object)"OFF");
                            }
                        }
                        PlatformPlayer.armLoadingTimeout$default$273aeef3(this.this$0, this.$generation, this.$isOffline, (LibMpv)mpv, ctx, false, 16);
                        if (!PlatformPlayer.access$isPlaybackGenerationCurrent(this.this$0, this.$generation)) {
                            return Unit.INSTANCE;
                        }
                        if (PlatformPlayer.access$getPendingSeekMs$p(this.this$0) < 0L) ** GOTO lbl173
                        target = PlatformPlayer.access$getPendingSeekMs$p(this.this$0);
                        PlatformPlayer.access$setPendingSeekMs$p(this.this$0, -1L);
                        this.L$0$5f790d9c = mpv;
                        this.L$1$5f790d9c = ctx;
                        this.L$2 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                        this.I$0 = isHlsSource;
                        this.J$0 = target;
                        this.label = 3;
                        if (DelayKt.delay((long)500L, (Continuation)((Continuation)this)) == var12_2) {
                            return var12_2;
                        }
                        ** GOTO lbl140
                    }
                    case 3: {
                        target = this.J$0;
                        (String)this.L$2;
                        ctx = this.L$1$5f790d9c;
                        mpv = this.L$0$5f790d9c;
                        try {
                            ResultKt.throwOnFailure((Object)var1_1);
lbl140:
                            // 2 sources

                            if (!PlatformPlayer.access$isPlaybackGenerationCurrent(this.this$0, this.$generation)) {
                                return Unit.INSTANCE;
                            }
                            var8_18 = PlatformPlayer.access$getLifecycleLock$p(this.this$0);
                            var9_8 /* !! */  = this.this$0;
                            var10_11 = this.$generation;
                            var5_21 = var8_18;
                            synchronized (var5_21) {
                                if (PlatformPlayer.access$isPlaybackGenerationCurrent((PlatformPlayer)var9_8 /* !! */ , var10_11) && Intrinsics.areEqual((Object)PlatformPlayer.access$getMpvHandle$p((PlatformPlayer)var9_8 /* !! */ ), (Object)ctx)) {
                                    v10 = new String[3];
                                    var14_26 = v10;
                                    v10[0] = "seek";
                                    var14_26[1] = String.valueOf((double)target / 1000.0);
                                    var14_26[2] = "absolute+exact";
                                    LibMpvKt.command((LibMpv)mpv, ctx, var14_26);
                                }
                            }
                        }
                        catch (CancellationException v11) {
                            mpv = v11;
                            throw v11;
                        }
                        catch (Exception e) {
                            ctx = PlatformPlayer.access$getLog$p(this.this$0);
                            (Throwable)var2_4;
                            $this$iv.getTag();
                            var7_15 = (BaseLogger)var3_5;
                            severity$iv$iv = Severity.Error;
                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                        }
lbl173:
                        // 3 sources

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
        }), (int)2, null);
    }

    /*
     * WARNING - void declaration
     */
    private void swapUrl(String url, Map<String, String> headers, boolean isOffline) {
        void var1_1;
        void var2_3;
        void var3_4;
        void it;
        Object object;
        Long l;
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        Intrinsics.checkNotNullParameter(headers, (String)"headers");
        long generation = this.playbackGeneration.incrementAndGet();
        boolean bl = true;
        bl = false;
        PlatformPlayer platformPlayer = this;
        platformPlayer.cancelAnime4KPerformanceMeasurement(false);
        this.currentVideoHeight = null;
        this.appliedAnime4KSourceHeight = null;
        Job job2 = this.prepareJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Job job3 = this.swapJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        LibMpv libMpv = this.lib;
        if (libMpv == null) {
            return;
        }
        LibMpv mpv = libMpv;
        Pointer pointer = this.mpvHandle;
        if (pointer == null) {
            return;
        }
        Pointer ctx = pointer;
        Object object2 = this.lifecycleLock;
        synchronized (object2) {
            if (!this.isPlaybackGenerationCurrent(generation) || this.mpvHandle != ctx || this.lib != mpv) {
                return;
            }
            Long l2 = this.readPositionMs(mpv, ctx);
            // MONITOREXIT @DISABLED, blocks:[0, 2] lbl32 : MonitorExitStatement: MONITOREXIT : var11_9
            l = l2;
        }
        long currentPos = l != null ? l.longValue() : ((PlaybackState)this._state.getValue()).getPositionMs();
        this.activePlaybackRequest = new DesktopPlaybackRequest(url, MapsKt.toMap(headers), isOffline, currentPos, false);
        if (this.isLinux) {
            object = this.lifecycleLock;
            synchronized (object) {
                this.attemptedLinuxVulkanDevices.clear();
            }
            this.linuxGpuFallbackInProgress.set(false);
        }
        this.pendingRestoreSeekMs = -1L;
        object = currentPos;
        long l3 = ((Number)object).longValue();
        PlatformPlayer platformPlayer2 = this;
        boolean bl2 = it > 0L;
        Object object3 = bl2 ? object : null;
        platformPlayer2.activeRestoreTargetMs = object3 != null ? (Long)object3 : -1L;
        this.restoreSeekEventReceived = this.activeRestoreTargetMs >= 0L;
        this.restoreUsedPreviousKeyframe = false;
        this.playbackPhase = DesktopPlaybackPhase.PREPARING;
        this.pausedForCache = false;
        this.seekingInProgress = false;
        this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), false, false, false, 0L, 0L, 0L, null, false, 127));
        this.swapJob = BuildersKt.launch$default((CoroutineScope)this.scope, (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, generation, (boolean)var3_4, (Map<String, String>)var2_3, (String)var1_1, mpv, ctx, currentPos, null){
            private int label;
            private /* synthetic */ PlatformPlayer this$0;
            private /* synthetic */ long $generation;
            private /* synthetic */ boolean $isOffline;
            private /* synthetic */ Map<String, String> $headers;
            private /* synthetic */ String $url;
            private /* synthetic */ LibMpv $mpv;
            private /* synthetic */ Pointer $ctx;
            private /* synthetic */ long $currentPos;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$generation = var2_2;
                this.$isOffline = $isOffline;
                this.$headers = $headers;
                this.$url = $url;
                this.$mpv = $mpv;
                this.$ctx = $ctx;
                this.$currentPos = $currentPos;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                Object proxyUrl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                try {
                    if (!PlatformPlayer.access$isPlaybackGenerationCurrent(this.this$0, this.$generation)) {
                        return Unit.INSTANCE;
                    }
                    PlatformPlayer.access$get_state$p(this.this$0).setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)PlatformPlayer.access$get_state$p(this.this$0).getValue(), false, true, false, 0L, 0L, 0L, null, false, 188));
                    if (!this.$isOffline) {
                        DesktopHlsProxy.updateHeaders$default$7759189d(PlatformPlayer.access$getHlsProxy$p(this.this$0), this.$headers, false, 2);
                        PlatformPlayer.access$installProxyFailureHandler(this.this$0, this.$generation);
                        proxyUrl = PlatformPlayer.access$getHlsProxy$p(this.this$0).proxyUrl(this.$url);
                        String[] stringArray = PlatformPlayer.access$getLifecycleLock$p(this.this$0);
                        PlatformPlayer platformPlayer = this.this$0;
                        long l = this.$generation;
                        Pointer pointer = this.$ctx;
                        LibMpv libMpv = this.$mpv;
                        long l2 = this.$currentPos;
                        String[] stringArray2 = stringArray;
                        synchronized (stringArray) {
                            if (PlatformPlayer.access$isPlaybackGenerationCurrent(platformPlayer, l) && Intrinsics.areEqual((Object)PlatformPlayer.access$getMpvHandle$p(platformPlayer), (Object)pointer) && PlatformPlayer.access$getLib$p(platformPlayer) == libMpv) {
                                libMpv.mpv_set_property_string(pointer, "start", String.valueOf((double)RangesKt.coerceAtLeast((long)l2, (long)0L) / 1000.0));
                                libMpv.mpv_set_property_string(pointer, "pause", "yes");
                                String[] stringArray3 = new String[3];
                                stringArray = stringArray3;
                                stringArray3[0] = "loadfile";
                                stringArray[1] = proxyUrl;
                                stringArray[2] = "replace";
                                LibMpvKt.command(libMpv, pointer, stringArray);
                            }
                            // ** MonitorExit[var7_18] (shouldn't be in output)
                        }
                    }
                    proxyUrl = PlatformPlayer.access$getLifecycleLock$p(this.this$0);
                    String[] stringArray = this.this$0;
                    long l = this.$generation;
                    Pointer pointer = this.$ctx;
                    LibMpv libMpv = this.$mpv;
                    long l3 = this.$currentPos;
                    String string2 = this.$url;
                    Object object = proxyUrl;
                    synchronized (object) {
                        if (PlatformPlayer.access$isPlaybackGenerationCurrent((PlatformPlayer)stringArray, l) && Intrinsics.areEqual((Object)PlatformPlayer.access$getMpvHandle$p((PlatformPlayer)stringArray), (Object)pointer) && PlatformPlayer.access$getLib$p((PlatformPlayer)stringArray) == libMpv) {
                            libMpv.mpv_set_property_string(pointer, "start", String.valueOf((double)RangesKt.coerceAtLeast((long)l3, (long)0L) / 1000.0));
                            String[] stringArray4 = new String[1];
                            stringArray = stringArray4;
                            stringArray4[0] = "stop";
                            LibMpvKt.command(libMpv, pointer, stringArray);
                            libMpv.mpv_set_property_string(pointer, "pause", "yes");
                            String[] stringArray5 = new String[3];
                            stringArray = stringArray5;
                            stringArray5[0] = "loadfile";
                            stringArray[1] = StringsKt.replace$default((String)string2, (String)"\\", (String)"/", (boolean)false, (int)4, null);
                            stringArray[2] = "replace";
                            LibMpvKt.command(libMpv, pointer, stringArray);
                        }
                    }
                    {
                        PlatformPlayer.armLoadingTimeout$default$273aeef3(this.this$0, this.$generation, this.$isOffline, this.$mpv, this.$ctx, false, 16);
                        if (!PlatformPlayer.access$isPlaybackGenerationCurrent(this.this$0, this.$generation)) {
                            return Unit.INSTANCE;
                        }
                        String cfr_ignored_0 = "[MPV] swapUrl: loadfile(replace) via proxy, start=" + PlatformPlayer.access$getActiveRestoreTargetMs$p(this.this$0) + "ms";
                    }
                }
                catch (CancellationException cancellationException) {
                    proxyUrl = cancellationException;
                    throw cancellationException;
                }
                catch (Exception e) {
                    void $this$iv;
                    void var1_2;
                    Logger logger = PlatformPlayer.access$getLog$p(this.this$0);
                    Throwable cfr_ignored_1 = (Throwable)var1_2;
                    $this$iv.getTag();
                    BaseLogger baseLogger = (BaseLogger)logger;
                    Severity severity$iv$iv = Severity.Error;
                    baseLogger.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                }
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
        }), (int)2, null);
    }

    public static /* synthetic */ void swapUrl$default$5b19468(PlatformPlayer platformPlayer, String string2, Map map2, boolean bl, int n) {
        Object object;
        Long l;
        bl = false;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"url");
        Intrinsics.checkNotNullParameter((Object)map2, (String)"headers");
        long l2 = platformPlayer.playbackGeneration.incrementAndGet();
        n = 1;
        n = 0;
        Object object2 = platformPlayer;
        ((PlatformPlayer)object2).cancelAnime4KPerformanceMeasurement(false);
        platformPlayer.currentVideoHeight = null;
        platformPlayer.appliedAnime4KSourceHeight = null;
        Job job2 = platformPlayer.prepareJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Job job3 = platformPlayer.swapJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        LibMpv libMpv = platformPlayer.lib;
        if (libMpv == null) {
            return;
        }
        object2 = libMpv;
        Pointer pointer = platformPlayer.mpvHandle;
        if (pointer == null) {
            return;
        }
        Pointer pointer2 = pointer;
        Object object3 = platformPlayer.lifecycleLock;
        synchronized (object3) {
            if (!platformPlayer.isPlaybackGenerationCurrent(l2) || platformPlayer.mpvHandle != pointer2 || platformPlayer.lib != object2) {
                return;
            }
            Long l3 = platformPlayer.readPositionMs((LibMpv)object2, pointer2);
            // MONITOREXIT @DISABLED, blocks:[0, 2] lbl33 : MonitorExitStatement: MONITOREXIT : var16_9
            l = l3;
        }
        long l4 = l != null ? l.longValue() : ((PlaybackState)platformPlayer._state.getValue()).getPositionMs();
        platformPlayer.activePlaybackRequest = new DesktopPlaybackRequest(string2, MapsKt.toMap((Map)map2), bl, l4, false);
        if (platformPlayer.isLinux) {
            object = platformPlayer.lifecycleLock;
            synchronized (object) {
                platformPlayer.attemptedLinuxVulkanDevices.clear();
            }
            platformPlayer.linuxGpuFallbackInProgress.set(false);
        }
        platformPlayer.pendingRestoreSeekMs = -1L;
        object = l4;
        long l5 = ((Number)object).longValue();
        PlatformPlayer platformPlayer2 = platformPlayer;
        boolean bl2 = l5 > 0L;
        Object object4 = bl2 ? object : null;
        platformPlayer2.activeRestoreTargetMs = object4 != null ? (Long)object4 : -1L;
        platformPlayer.restoreSeekEventReceived = platformPlayer.activeRestoreTargetMs >= 0L;
        platformPlayer.restoreUsedPreviousKeyframe = false;
        platformPlayer.playbackPhase = DesktopPlaybackPhase.PREPARING;
        platformPlayer.pausedForCache = false;
        platformPlayer.seekingInProgress = false;
        platformPlayer._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)platformPlayer._state.getValue(), false, false, false, 0L, 0L, 0L, null, false, 127));
        platformPlayer.swapJob = BuildersKt.launch$default((CoroutineScope)platformPlayer.scope, (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)2, null);
    }

    /*
     * WARNING - void declaration
     */
    private final void armLoadingTimeout(long generation, boolean isOffline, LibMpv mpv, Pointer ctx, boolean offlineRestore) {
        void var1_1;
        if (isOffline && !offlineRestore) {
            return;
        }
        Job job2 = this.loadingTimeoutJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.loadingTimeoutJob = BuildersKt.launch$default((CoroutineScope)this.scope, (CoroutineContext)((CoroutineContext)Dispatchers.getDefault()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (long)var1_1, ctx, mpv, offlineRestore, null){
            private int label;
            private /* synthetic */ PlatformPlayer this$0;
            private /* synthetic */ long $generation;
            private /* synthetic */ Pointer $ctx;
            private /* synthetic */ LibMpv $mpv;
            private /* synthetic */ boolean $offlineRestore;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$generation = var2_2;
                this.$ctx = $ctx;
                this.$mpv = $mpv;
                this.$offlineRestore = $offlineRestore;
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
                        if (DelayKt.delay((long)20000L, (Continuation)((Continuation)this)) == var2_2) {
                            return var2_2;
                        }
                        ** GOTO lbl11
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)var1_1);
lbl11:
                        // 2 sources

                        var1_1 = PlatformPlayer.access$getLifecycleLock$p(this.this$0);
                        var2_2 = this.this$0;
                        var4_3 = this.$generation;
                        var3_6 = this.$ctx;
                        var6_7 = this.$mpv;
                        var7_8 = this.$offlineRestore;
                        synchronized (var1_1) {
                            if (PlatformPlayer.access$isPlaybackGenerationCurrent((PlatformPlayer)var2_2, var4_3) && Intrinsics.areEqual((Object)PlatformPlayer.access$getMpvHandle$p((PlatformPlayer)var2_2), (Object)var3_6) && PlatformPlayer.access$getLib$p((PlatformPlayer)var2_2) == var6_7) ** GOTO lbl25
                            var2_2 = Unit.INSTANCE;
                            return var2_2;
lbl25:
                            // 2 sources

                            current = (PlaybackState)PlatformPlayer.access$get_state$p((PlatformPlayer)var2_2).getValue();
                            var5_9 = PlatformPlayer.access$getPlaybackPhase$p((PlatformPlayer)var2_2) == DesktopPlaybackPhase.PREPARING || PlatformPlayer.access$getPlaybackPhase$p((PlatformPlayer)var2_2) == DesktopPlaybackPhase.LOADED || PlatformPlayer.access$getPlaybackPhase$p((PlatformPlayer)var2_2) == DesktopPlaybackPhase.SEEKING;
                            if (var5_9 && current.getError() == null) ** GOTO lbl31
                            var2_2 = Unit.INSTANCE;
                            return var2_2;
lbl31:
                            // 2 sources

                            PlatformPlayer.access$setPlaybackPhase$p((PlatformPlayer)var2_2, DesktopPlaybackPhase.ERROR);
                            PlatformPlayer.access$setActiveRestoreTargetMs$p((PlatformPlayer)var2_2, -1L);
                            PlatformPlayer.access$setRestoreSeekEventReceived$p((PlatformPlayer)var2_2, false);
                            v0 = PlatformPlayer.access$get_state$p((PlatformPlayer)var2_2);
                            var2_2 = var7_8 != false ? new PlaybackError(-5, "El reproductor no pudo confirmar la posici\u00f3n guardada") : new PlaybackError(-3, "El servidor no mostr\u00f3 el v\u00eddeo en 20 segundos.");
                            v0.setValue((Object)PlaybackState.copy$default$5b8a5aa(current, false, false, false, 0L, 0L, 0L, (PlaybackError)var2_2, false, 188));
                            v1 = new String[1];
                            var2_2 = v1;
                            v1[0] = "stop";
                            LibMpvKt.command(var6_7, var3_6, var2_2);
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
        }), (int)2, null);
    }

    static /* synthetic */ void armLoadingTimeout$default$273aeef3(PlatformPlayer platformPlayer, long l, boolean bl, LibMpv libMpv, Pointer pointer, boolean bl2, int n) {
        platformPlayer.armLoadingTimeout(l, bl, libMpv, pointer, false);
    }

    /*
     * WARNING - void declaration
     */
    private final <T> T withNativePlayer(Function2<? super LibMpv, ? super Pointer, ? extends T> block) {
        Object object = this.lifecycleLock;
        synchronized (object) {
            try {
                Object object2;
                Object object3;
                LibMpv libMpv = this.lib;
                if (libMpv == null) {
                    object3 = null;
                } else {
                    LibMpv mpv = libMpv;
                    Pointer pointer = this.mpvHandle;
                    if (pointer == null) {
                        object3 = null;
                    } else {
                        void var3_3;
                        Pointer ctx = pointer;
                        object3 = !this.isInitialized ? null : object2.invoke((Object)var3_3, (Object)ctx);
                    }
                }
                object2 = object3;
                return (T)object2;
            }
            finally {
                InlineMarker.finallyStart((int)1);
                // MONITOREXIT @DISABLED, blocks:[1, 3] lbl19 : MonitorExitStatement: MONITOREXIT : var2_2
                InlineMarker.finallyEnd((int)1);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void play() {
        PlatformPlayer this_$iv = this;
        Object object = this_$iv.lifecycleLock;
        synchronized (object) {
            LibMpv libMpv = this_$iv.lib;
            if (libMpv != null) {
                LibMpv mpv$iv = libMpv;
                Pointer pointer = this_$iv.mpvHandle;
                if (pointer != null) {
                    Pointer ctx$iv = pointer;
                    if (this_$iv.isInitialized) {
                        void var1_1;
                        void var3_3;
                        Pointer ctx = ctx$iv;
                        Integer.valueOf(var3_3.mpv_set_property_string((Pointer)var1_1, "pause", "no"));
                    }
                }
            }
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void pause() {
        PlatformPlayer this_$iv = this;
        Object object = this_$iv.lifecycleLock;
        synchronized (object) {
            LibMpv libMpv = this_$iv.lib;
            if (libMpv != null) {
                LibMpv mpv$iv = libMpv;
                Pointer pointer = this_$iv.mpvHandle;
                if (pointer != null) {
                    Pointer ctx$iv = pointer;
                    if (this_$iv.isInitialized) {
                        void var1_1;
                        void var3_3;
                        Pointer ctx = ctx$iv;
                        LibMpv mpv = mpv$iv;
                        mpv.mpv_set_property_string(ctx, "pause", "yes");
                        PlaybackState current = (PlaybackState)this._state.getValue();
                        Long l = this.readPositionMs((LibMpv)var3_3, (Pointer)var1_1);
                        this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa(current, false, false, false, l != null ? l.longValue() : current.getPositionMs(), 0L, 0L, null, false, 118));
                    }
                }
            }
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public final long snapshotPositionMs() {
        Long l;
        PlatformPlayer this_$iv = this;
        Object object = this_$iv.lifecycleLock;
        synchronized (object) {
            Long l2;
            Long l3;
            LibMpv libMpv = this_$iv.lib;
            if (libMpv == null) {
                l3 = null;
            } else {
                LibMpv mpv$iv = libMpv;
                Pointer pointer = this_$iv.mpvHandle;
                if (pointer == null) {
                    l3 = null;
                } else {
                    Pointer ctx$iv = pointer;
                    if (!this_$iv.isInitialized) {
                        l3 = null;
                    } else {
                        void var3_3;
                        Pointer p1 = ctx$iv;
                        LibMpv p0 = mpv$iv;
                        l3 = this.readPositionMs((LibMpv)var3_3, (Pointer)l2);
                    }
                }
            }
            l2 = l3;
            // MONITOREXIT @DISABLED, blocks:[0, 1] lbl22 : MonitorExitStatement: MONITOREXIT : var2_2
            l = l2;
        }
        if (l != null) {
            return l;
        }
        return ((PlaybackState)this._state.getValue()).getPositionMs();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final long snapshotDurationMs() {
        this_$iv = this;
        var2_2 = this_$iv.lifecycleLock;
        synchronized (var2_2) {
            v0 = this_$iv.lib;
            if (v0 == null) ** GOTO lbl-1000
            mpv$iv = v0;
            v1 = this_$iv.mpvHandle;
            if (v1 == null) ** GOTO lbl-1000
            ctx$iv = v1;
            if (!this_$iv.isInitialized) ** GOTO lbl-1000
            ctx = ctx$iv;
            if ((var1_1 = PlatformPlayer.readDoubleProperty((LibMpv)var3_3, (Pointer)var1_1, "duration")) != null) {
                var10_6 = ((Number)(var1_1 = Long.valueOf((long)(var1_1.doubleValue() * 1000.0)))).longValue();
                v2 /* !! */  = var10_6 > 0L ? var1_1 : null;
            } else lbl-1000:
            // 4 sources

            {
                v2 /* !! */  = null;
            }
            var1_1 = v2 /* !! */ ;
            // MONITOREXIT @DISABLED, blocks:[0, 1] lbl19 : MonitorExitStatement: MONITOREXIT : var2_2
            v3 = var1_1;
        }
        if (v3 != null) {
            return v3;
        }
        return ((PlaybackState)this._state.getValue()).getDurationMs();
    }

    private DesktopMediaDiagnostics desktopMediaDiagnostics$KawaiiAnimesKMP_composeApp() {
        return new DesktopMediaDiagnostics(this.diagnosticPresentationMode, this.diagnosticPresentationAccelerated, this.diagnosticPresentationInfo, this.diagnosticDecoderBackend);
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean updateLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp(Memory pixels, int width2, int height) {
        Intrinsics.checkNotNullParameter((Object)pixels, (String)"pixels");
        if (!this.isLinux) return false;
        if (width2 <= 0) return false;
        if (height <= 0) {
            return false;
        }
        int stride = width2 << 2;
        if (!(pixels.size() >= (long)stride * (long)height)) {
            String string2 = "Buffer BGRA incompleto para " + width2 + "x" + height;
            throw new IllegalArgumentException(string2.toString());
        }
        Object object = this.lifecycleLock;
        synchronized (object) {
            int n;
            Pair[] ctx;
            LibMpv libMpv = this.lib;
            if (libMpv == null) return 0 != 0;
            LibMpv mpv = libMpv;
            if (this.mpvHandle == null) return 0 != 0;
            Pair[] pairArray2 = ctx = this.mpvHandle;
            pairArray2 = new Pair[11];
            ctx = pairArray2;
            pairArray2[0] = TuplesKt.to((Object)"id", (Object)new MpvNamedValue.Integer(42L));
            ctx[1] = TuplesKt.to((Object)"x", (Object)new MpvNamedValue.Integer(0L));
            ctx[2] = TuplesKt.to((Object)"y", (Object)new MpvNamedValue.Integer(0L));
            ctx[3] = TuplesKt.to((Object)"file", (Object)new MpvNamedValue.Text("&" + Pointer.nativeValue((Pointer)((Pointer)pixels))));
            ctx[4] = TuplesKt.to((Object)"offset", (Object)new MpvNamedValue.Integer(0L));
            ctx[5] = TuplesKt.to((Object)"fmt", (Object)new MpvNamedValue.Text("bgra"));
            ctx[6] = TuplesKt.to((Object)"w", (Object)new MpvNamedValue.Integer(width2));
            ctx[7] = TuplesKt.to((Object)"h", (Object)new MpvNamedValue.Integer(height));
            ctx[8] = TuplesKt.to((Object)"stride", (Object)new MpvNamedValue.Integer(stride));
            ctx[9] = TuplesKt.to((Object)"dw", (Object)new MpvNamedValue.Integer(width2));
            ctx[10] = TuplesKt.to((Object)"dh", (Object)new MpvNamedValue.Integer(height));
            int result2 = LibMpvKt.commandNamed(mpv, (Pointer)pairArray, "overlay-add", MapsKt.linkedMapOf((Pair[])ctx));
            if (result2 < 0) {
                void var3_6;
                void var2_4;
                Logger $this$iv = this.log;
                $this$iv.getTag();
                BaseLogger width2 = (BaseLogger)$this$iv;
                Severity severity$iv$iv = Severity.Warn;
                if (var2_4.getConfig().getMinSeverity().compareTo((Enum)var3_6) <= 0) {
                    Object object2 = mpv.mpv_error_string(result2);
                    if (object2 == null || (object2 = object2.getString(0L)) == null) {
                        object2 = result2;
                    }
                    String cfr_ignored_0 = "overlay-add Compose fall\u00f3: " + object2;
                }
            }
            if (n < 0) return 0 != 0;
            return 1 != 0;
        }
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean clearLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp() {
        if (!this.isLinux) {
            return false;
        }
        Object object = this.lifecycleLock;
        synchronized (object) {
            void var3_5;
            String[] stringArray;
            LibMpv libMpv = this.lib;
            if (libMpv == null) return false;
            LibMpv mpv = libMpv;
            Pointer pointer = this.mpvHandle;
            if (pointer == null) return false;
            Pointer ctx = pointer;
            void v2 = stringArray;
            String[] stringArray2 = new String[2];
            stringArray = stringArray2;
            stringArray2[0] = "overlay-remove";
            stringArray[1] = "42";
            if (LibMpvKt.command((LibMpv)v2, (Pointer)var3_5, stringArray) < 0) return false;
            return true;
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void seekTo(long positionMs) {
        void var1_1;
        long safePos = positionMs < 0L ? 0L : var1_1;
        Object object = this.lifecycleLock;
        synchronized (object) {
            void var3_3;
            String[] stringArray;
            this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), false, true, false, safePos, 0L, 0L, null, false, 117));
            this.lastPositionStatePublishNs = System.nanoTime();
            Pointer ctx = this.mpvHandle;
            LibMpv mpv = this.lib;
            PlaybackState ps = (PlaybackState)this._state.getValue();
            if (!this.isInitialized || ctx == null || mpv == null || !ps.isPlaying() && ps.getDurationMs() <= 0L) {
                this.pendingRestoreSeekMs = safePos;
                String cfr_ignored_0 = "[MPV] seekTo pending: " + safePos + "ms (waiting for FILE_LOADED)";
                return;
            }
            void v0 = stringArray;
            String[] stringArray2 = new String[3];
            stringArray = stringArray2;
            stringArray2[0] = "seek";
            stringArray[1] = String.valueOf((double)var3_3 / 1000.0);
            stringArray[2] = "absolute+exact";
            LibMpvKt.command(mpv, (Pointer)v0, stringArray);
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void setPlaybackSpeed(float speed) {
        if (!(Math.abs(speed) <= Float.MAX_VALUE) || speed <= 0.0f) {
            return;
        }
        this.requestedPlaybackSpeed = speed;
        PlatformPlayer this_$iv = this;
        Object object = this_$iv.lifecycleLock;
        synchronized (object) {
            LibMpv libMpv = this_$iv.lib;
            if (libMpv != null) {
                LibMpv mpv$iv = libMpv;
                Pointer pointer = this_$iv.mpvHandle;
                if (pointer != null) {
                    Pointer ctx$iv = pointer;
                    if (this_$iv.isInitialized) {
                        void var1_1;
                        void var2_2;
                        Pointer ctx = ctx$iv;
                        LibMpv libMpv2 = mpv$iv;
                        Integer.valueOf(libMpv2.mpv_set_property_string((Pointer)var2_2, "speed", String.valueOf((float)var1_1)));
                    }
                }
            }
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public final int changeVolumeBy(int delta) {
        this.currentVolume = RangesKt.coerceIn((int)(this.currentVolume + delta), (int)0, (int)130);
        PlatformPlayer this_$iv = this;
        Object object = this_$iv.lifecycleLock;
        synchronized (object) {
            LibMpv libMpv = this_$iv.lib;
            if (libMpv != null) {
                LibMpv mpv$iv = libMpv;
                Pointer pointer = this_$iv.mpvHandle;
                if (pointer != null) {
                    Pointer ctx$iv = pointer;
                    if (this_$iv.isInitialized) {
                        Pointer ctx = ctx$iv;
                        LibMpv mpv = mpv$iv;
                        mpv.mpv_set_property_string(ctx, "volume", String.valueOf(this.currentVolume));
                        if (this.isMuted && this.currentVolume > 0) {
                            void var1_2;
                            void var3_4;
                            this.isMuted = false;
                            var3_4.mpv_set_property_string((Pointer)var1_2, "mute", "no");
                        }
                    }
                }
            }
        }
        return this.currentVolume;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean toggleMute() {
        this.isMuted = !this.isMuted;
        PlatformPlayer this_$iv = this;
        Object object = this_$iv.lifecycleLock;
        synchronized (object) {
            LibMpv libMpv = this_$iv.lib;
            if (libMpv != null) {
                LibMpv mpv$iv = libMpv;
                Pointer pointer = this_$iv.mpvHandle;
                if (pointer != null) {
                    Pointer ctx$iv = pointer;
                    if (this_$iv.isInitialized) {
                        void var1_1;
                        void var3_3;
                        Pointer ctx = ctx$iv;
                        Integer.valueOf(var3_3.mpv_set_property_string((Pointer)var1_1, "mute", this.isMuted ? "yes" : "no"));
                    }
                }
            }
        }
        return this.isMuted;
    }

    /*
     * WARNING - void declaration
     */
    public final void setAnime4KQuality(String qualityKey22) {
        void var1_1;
        Anime4KShaderManager.Quality quality;
        Object qualityKey22;
        Intrinsics.checkNotNullParameter((Object)qualityKey22, (String)"qualityKey");
        Object object = this;
        try {
            qualityKey22 = Result.constructor-impl((Object)((Object)Anime4KShaderManager.Quality.valueOf((String)qualityKey22)));
        }
        catch (Throwable qualityKey22) {
            qualityKey22 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)qualityKey22));
        }
        object = qualityKey22;
        qualityKey22 = Anime4KShaderManager.Quality.OFF;
        this.requestedAnime4KQuality = quality = (Anime4KShaderManager.Quality)((Object)(Result.isFailure-impl((Object)object) ? qualityKey22 : object));
        this.applyAnime4KQuality((Anime4KShaderManager.Quality)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private final void applyRequestedAnime4KForLoadedVideo() {
        void var1_2;
        Integer n = this.currentVideoHeight;
        if (n == null) {
            return;
        }
        int sourceHeight = n;
        Integer n2 = this.appliedAnime4KSourceHeight;
        if (n2 != null && n2 == sourceHeight) {
            return;
        }
        Anime4KShaderManager.Quality quality = sourceHeight = this.currentQuality;
        Anime4KShaderManager.Quality quality2 = !(sourceHeight == Anime4KShaderManager.Quality.OFF) ? sourceHeight : null;
        if (quality2 == null) {
            Anime4KShaderManager.Quality quality3;
            quality2 = quality3 = this.requestedAnime4KQuality;
        }
        if (quality2 == Anime4KShaderManager.Quality.OFF) {
            return;
        }
        BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void applyAnime4KQuality(Anime4KShaderManager.Quality quality) {
        block29: {
            block28: {
                block27: {
                    sourceHeight = this.currentVideoHeight;
                    if (quality == this.currentQuality && Intrinsics.areEqual((Object)this.appliedAnime4KSourceHeight, (Object)sourceHeight)) {
                        return;
                    }
                    inheritedWarmupPause = this.cancelAnime4KPerformanceMeasurement(true);
                    adaptationToken = this.anime4KAdaptationGeneration.get();
                    ctx = this.mpvHandle;
                    mpv = this.lib;
                    if (ctx == null || mpv == null) {
                        this.currentQuality = quality;
                        this.appliedAnime4KSourceHeight = null;
                        this._effectiveAnime4KQuality.setValue((Object)quality.name());
                        return;
                    }
                    try {
                        var9_8 = Anime4KShaderManager.INSTANCE.getShaderPaths(quality, sourceHeight);
                    }
                    catch (Exception error) {
                        var11_10 = this.log;
                        (Throwable)error;
                        $this$iv.getTag();
                        var13_12 = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Error;
                        this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var1_1);
                        this._warning.setValue((Object)"No se pudieron preparar los filtros Anime4K.");
                        return;
                    }
                    paths = var9_8;
                    shouldMeasure = var1_1 != Anime4KShaderManager.Quality.OFF && ((Collection)paths).isEmpty() == false != false;
                    resumeAfterWarmup = shouldMeasure != false && (error != false || ((PlaybackState)this._state.getValue()).isPlaying() != false && ((PlaybackState)this._state.getValue()).isBuffering() == false);
                    playbackToken = this.playbackGeneration.get();
                    applied = false;
                    var13_13 = this.lifecycleLock;
                    synchronized (var13_13) {
                        if (!Intrinsics.areEqual((Object)this.mpvHandle, (Object)ctx) || this.lib != mpv || !this.isPlaybackGenerationCurrent(playbackToken) || this.anime4KAdaptationGeneration.get() != adaptationToken) break block27;
                        if (resumeAfterWarmup) {
                            mpv.mpv_set_property_string(ctx, "pause", "yes");
                            this.anime4KPausedForWarmup = true;
                        }
                        v0 = new String[4];
                        applied = v0;
                        v0[0] = "change-list";
                        applied[1] = "glsl-shaders";
                        applied[2] = "clr";
                        applied[3] = "";
                        clearResult = LibMpvKt.command(mpv, ctx, applied);
                        $this$map$iv = paths;
                        var15_25 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        for (E item$iv$iv : $this$mapTo$iv$iv) {
                            item$iv$iv /* !! */  = (String)item$iv$iv /* !! */ ;
                            var17_27 = destination$iv$iv;
                            v1 = new String[4];
                            var18_28 = v1;
                            v1[0] = "change-list";
                            var18_28[1] = "glsl-shaders";
                            var18_28[2] = "append";
                            var18_28[3] = StringsKt.replace$default((String)path, (String)"\\", (String)"/", (boolean)false, (int)4, null);
                            var17_27.add(LibMpvKt.command(mpv, ctx, var18_28));
                        }
                        appendResults = (List)destination$iv$iv;
                        if (clearResult < 0) ** GOTO lbl-1000
                        $this$all$iv = appendResults;
                        if (!((Collection)$this$all$iv).isEmpty()) {
                            for (T $this$all$iv : $this$all$iv) {
                                $this$all$iv = ((Number)$this$all$iv).intValue();
                                if ($this$all$iv >= 0) continue;
                                v2 = false;
                                break;
                            }
                        } else {
                            v2 = true;
                        }
                        if (v2) {
                            v3 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v3 = false;
                        }
                        $this$all$iv = v3;
                    }
                }
                if (!$this$all$iv) {
                    if (this.anime4KAdaptationGeneration.get() != adaptationToken) {
                        return;
                    }
                    if (resumeAfterWarmup) {
                        this.anime4KPausedForWarmup = false;
                        var13_13 = this.lifecycleLock;
                        synchronized (var13_13) {
                            if (Intrinsics.areEqual((Object)this.mpvHandle, (Object)ctx) && this.lib == mpv) {
                                mpv.mpv_set_property_string(ctx, "pause", "no");
                            }
                        }
                    }
                    this._warning.setValue((Object)"No se pudieron activar los filtros Anime4K.");
                    return;
                }
                this.currentQuality = var1_1;
                this.appliedAnime4KSourceHeight = sourceHeight;
                this._effectiveAnime4KQuality.setValue((Object)var1_1.name());
                plan = Anime4KShaderManager.INSTANCE.planFor$KawaiiAnimesKMP_composeApp((Anime4KShaderManager.Quality)var1_1, sourceHeight, this.isMac);
                v4 = var1_1.name();
                v5 = var2_2;
                if (v5 == null) {
                    v5 = "unknown";
                }
                if ((v6 = plan.getTargetHeight()) == null) break block28;
                plan = ((Number)v6).intValue();
                var13_13 = v5;
                var2_2 = v4;
                var10_23 = (int)it + "p";
                v4 = var2_2;
                v5 = var13_13;
                v6 = var10_23;
                if (v6 != null) break block29;
            }
            v6 = "native";
        }
        "[MPV-A4K] quality=" + v4 + " source=" + v5 + "p target=" + (String)v6 + " paths=" + paths.size();
        if (shouldMeasure) {
            this.startAnime4KPerformanceMeasurement(mpv, ctx, (Anime4KShaderManager.Quality)var1_1, adaptationToken, playbackToken, (boolean)var3_3);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void startAnime4KPerformanceMeasurement(LibMpv mpv, Pointer ctx, Anime4KShaderManager.Quality quality, long adaptationToken, long playbackToken, boolean resumeAfterWarmup) {
        void var1_1;
        void var2_2;
        void var3_3;
        this.anime4KAdaptationJob = BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, adaptationToken, playbackToken, (Anime4KShaderManager.Quality)var3_3, (Pointer)var2_2, resumeAfterWarmup, (LibMpv)var1_1, null){
            private Object L$0;
            private int label;
            private /* synthetic */ PlatformPlayer this$0;
            private /* synthetic */ long $adaptationToken;
            private /* synthetic */ long $playbackToken;
            private /* synthetic */ Anime4KShaderManager.Quality $quality;
            private /* synthetic */ Pointer $ctx;
            private /* synthetic */ boolean $resumeAfterWarmup;
            private /* synthetic */ LibMpv $mpv;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$adaptationToken = var2_2;
                this.$playbackToken = $playbackToken;
                this.$quality = $quality;
                this.$ctx = $ctx;
                this.$resumeAfterWarmup = $resumeAfterWarmup;
                this.$mpv = $mpv;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        this.label = 1;
                        if (DelayKt.delay((long)1200L, (Continuation)((Continuation)this)) == var10_4) {
                            return var10_4;
                        }
                        ** GOTO lbl11
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
lbl11:
                        // 2 sources

                        if (!PlatformPlayer.access$isAnime4KMeasurementCurrent(this.this$0, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                            return Unit.INSTANCE;
                        }
                        if (!this.$resumeAfterWarmup) ** GOTO lbl31
                        var2_5 = PlatformPlayer.access$getLifecycleLock$p(this.this$0);
                        $result = this.this$0;
                        var4_6 = this.$adaptationToken;
                        var6_8 = this.$playbackToken;
                        var3_10 /* !! */  = this.$quality;
                        var8_11 = this.$ctx;
                        var9_13 = this.$mpv;
                        synchronized (var2_5) {
                            if (PlatformPlayer.access$isAnime4KMeasurementCurrent((PlatformPlayer)$result, var4_6, var6_8, (Anime4KShaderManager.Quality)var3_10 /* !! */ , (Pointer)var8_11)) {
                                var9_13.mpv_set_property_string((Pointer)var8_11, "pause", "no");
                                PlatformPlayer.access$setAnime4KPausedForWarmup$p((PlatformPlayer)$result, false);
                            }
                            ** GOTO lbl37
                        }
lbl31:
                        // 1 sources

                        this.label = 2;
                        if (FlowKt.first((Flow)((Flow)this.this$0.getState()), (Function2)((Function2)new Function2<PlaybackState, Continuation<? super Boolean>, Object>(null){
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
                                void playback;
                                void var1_1;
                                PlaybackState playbackState = (PlaybackState)this.L$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                return Boxing.boxBoolean((playback.isPlaying() && !playback.isBuffering() && playbackState.getError() == null ? 1 : 0) != 0);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                startAnime4KPerformanceMeasurement.2 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0 = var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(PlaybackState p1, Continuation<? super Boolean> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) == var10_4) {
                            return var10_4;
                        }
                        ** GOTO lbl37
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
lbl37:
                        // 3 sources

                        this.label = 3;
                        if (DelayKt.delay((long)1000L, (Continuation)((Continuation)this)) == var10_4) {
                            return var10_4;
                        }
                        ** GOTO lbl43
                    }
                    case 3: {
                        ResultKt.throwOnFailure((Object)$result);
lbl43:
                        // 2 sources

                        if (!PlatformPlayer.access$isAnime4KPlaybackHealthy(this.this$0, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                            return Unit.INSTANCE;
                        }
                        $result = PlatformPlayer.access$getLifecycleLock$p(this.this$0);
                        var4_7 = this.this$0;
                        var5_14 = this.$ctx;
                        var6_9 = this.$mpv;
                        var7_15 = $result;
                        synchronized (var7_15) {
                            var3_10 /* !! */  = Intrinsics.areEqual((Object)PlatformPlayer.access$getMpvHandle$p(var4_7), (Object)var5_14) != false && PlatformPlayer.access$getLib$p(var4_7) == var6_9 ? PlatformPlayer.access$readLongProperty(var4_7, (LibMpv)var6_9, (Pointer)var5_14, "frame-drop-count") : null;
                        }
                        this.L$0 = initialDrops = var3_10 /* !! */ ;
                        this.label = 4;
                        if (DelayKt.delay((long)5000L, (Continuation)((Continuation)this)) == var10_4) {
                            return var10_4;
                        }
                        ** GOTO lbl64
                    }
                    case 4: {
                        initialDrops = (Long)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
lbl64:
                        // 2 sources

                        if (!PlatformPlayer.access$isAnime4KPlaybackHealthy(this.this$0, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                            return Unit.INSTANCE;
                        }
                        var5_14 = PlatformPlayer.access$getLifecycleLock$p(this.this$0);
                        var6_9 = this.this$0;
                        var7_15 = this.$ctx;
                        var3_10 /* !! */  = this.$mpv;
                        var8_11 = this.$quality;
                        var9_13 = var5_14;
                        synchronized (var9_13) {
                            if (!Intrinsics.areEqual((Object)PlatformPlayer.access$getMpvHandle$p((PlatformPlayer)var6_9), (Object)var7_15) || PlatformPlayer.access$getLib$p((PlatformPlayer)var6_9) != var3_10 /* !! */ ) {
                                v0 = null;
                            } else {
                                finalDrops = PlatformPlayer.access$readLongProperty((PlatformPlayer)var6_9, var3_10 /* !! */ , (Pointer)var7_15, "frame-drop-count");
                                droppedFrames = initialDrops != null && finalDrops != null && finalDrops >= initialDrops.longValue() ? Boxing.boxLong((long)(finalDrops - initialDrops.longValue())) : null;
                                v1 = PlatformPlayer.access$readDoubleProperty((PlatformPlayer)var6_9, var3_10 /* !! */ , (Pointer)var7_15, "container-fps");
                                if (v1 != null) {
                                    v2 = v1;
                                } else {
                                    v3 = PlatformPlayer.access$readDoubleProperty((PlatformPlayer)var6_9, var3_10 /* !! */ , (Pointer)var7_15, "estimated-vf-fps");
                                    v2 = v3 != null ? v3 : 24.0;
                                }
                                fps = v2;
                                v4 = passes = PlatformPlayer.access$readFreshVoPasses((PlatformPlayer)var6_9, var3_10 /* !! */ , (Pointer)var7_15);
                                v5 = passes;
                                v6 = var2_5;
                                v0 = new Anime4KMeasuredPerformance(var8_11, fps, droppedFrames, v4 != null ? v4.getAverageRenderTimeNs() : null, v5 != null ? v5.getPeakRenderTimeNs() : null, v6 != null ? v6.getPassCount() : 0);
                            }
                            var2_5 = v0;
                            // MONITOREXIT @DISABLED, blocks:[2, 4, 6, 11] lbl95 : MonitorExitStatement: MONITOREXIT : var9_13
                            v7 = var2_5;
                        }
                        if (v7 == null) {
                            return Unit.INSTANCE;
                        }
                        metrics = v7;
                        if (!PlatformPlayer.access$isAnime4KMeasurementCurrent(this.this$0, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                            return Unit.INSTANCE;
                        }
                        PlatformPlayer.access$get_anime4KMeasuredPerformance$p(this.this$0).setValue(metrics);
                        evaluation = Anime4KAdaptivePolicy.INSTANCE.evaluate(this.$quality, metrics.getFps(), 5.0, metrics.getDroppedFrames(), metrics.getAverageRenderTimeNs());
                        v8 = this.$quality.name();
                        var6_9 = "%.3f";
                        v9 = new Object[1];
                        var7_15 = v9;
                        v9[0] = Boxing.boxDouble((double)metrics.getFps());
                        v10 = String.format((String)var6_9, Arrays.copyOf(var7_15, var7_15.length));
                        Intrinsics.checkNotNullExpressionValue((Object)v10, (String)"format(...)");
                        v11 = metrics.getDroppedFrames();
                        if (v11 == null) {
                            v11 = "unknown";
                        }
                        v12 = evaluation.getAllowedDroppedFrames();
                        v13 = metrics.getAverageRenderTimeNs();
                        if (v13 == null) {
                            v13 = "unknown";
                        }
                        if ((v14 = metrics.getPeakRenderTimeNs()) == null) {
                            v14 = "unknown";
                        }
                        "[MPV-A4K] measured quality=" + v8 + " fps=" + v10 + " drops=" + v11 + "/" + v12 + " avg=" + v13 + "ns peak=" + v14 + "ns budget=" + evaluation.getFrameBudgetNs() + "ns passes=" + var1_1.getPassCount();
                        if (!evaluation.getOverloaded() || !PlatformPlayer.access$isAnime4KMeasurementCurrent(this.this$0, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                            return Unit.INSTANCE;
                        }
                        v15 = evaluation.getNextQuality();
                        if (v15 == null) {
                            return Unit.INSTANCE;
                        }
                        nextQuality = v15;
                        PlatformPlayer.access$get_warning$p(this.this$0).setValue((Object)("Anime4K baj\u00f3 autom\u00e1ticamente a " + nextQuality.getLabel() + " para evitar cuadros perdidos."));
                        "[MPV-A4K] downgrade from=" + this.$quality.name() + " to=" + nextQuality.name() + " reason=overloaded";
                        PlatformPlayer.access$setAnime4KAdaptationJob$p(this.this$0, null);
                        PlatformPlayer.access$applyAnime4KQuality(this.this$0, nextQuality);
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
    private final boolean isAnime4KMeasurementCurrent(long adaptationToken, long playbackToken, Anime4KShaderManager.Quality quality, Pointer ctx) {
        void var3_2;
        void var1_1;
        return this.anime4KAdaptationGeneration.get() == var1_1 && this.isPlaybackGenerationCurrent((long)var3_2) && this.currentQuality == quality && Intrinsics.areEqual((Object)this.mpvHandle, (Object)ctx);
    }

    /*
     * WARNING - void declaration
     */
    private final boolean isAnime4KPlaybackHealthy(long adaptationToken, long playbackToken, Anime4KShaderManager.Quality quality, Pointer ctx) {
        void var3_2;
        void var1_1;
        PlaybackState playback = (PlaybackState)this._state.getValue();
        return this.isAnime4KMeasurementCurrent((long)var1_1, (long)var3_2, quality, ctx) && playback.isPlaying() && !playback.isBuffering() && playback.getError() == null;
    }

    /*
     * WARNING - void declaration
     */
    private static Long readLongProperty(LibMpv mpv, Pointer ctx, String name) {
        Long l;
        Pointer pointer = mpv.mpv_get_property_string(ctx, name);
        if (pointer == null) {
            return null;
        }
        Pointer value = pointer;
        try {
            String raw = value.getString(0L);
            Intrinsics.checkNotNull((Object)raw);
            Long l2 = StringsKt.toLongOrNull((String)raw);
            if (l2 == null) {
                Double d = StringsKt.toDoubleOrNull((String)((Object)l));
                l2 = d != null ? Long.valueOf((long)d.doubleValue()) : null;
            }
            l = l2;
            mpv.mpv_free(value);
        }
        catch (Throwable throwable) {
            void var1_1;
            LibMpv libMpv;
            libMpv.mpv_free((Pointer)var1_1);
            throw throwable;
        }
        return l;
    }

    /*
     * WARNING - void declaration
     */
    private static Anime4KVoPassSummary readFreshVoPasses(LibMpv mpv, Pointer ctx) {
        List list;
        Object object;
        void $this$mapNotNullTo$iv$iv;
        Object object2;
        MpvNodeValue $this$mapNotNullTo$iv$iv2;
        Object object3;
        Object $this$mapNotNullTo$iv$iv3;
        MpvNodeValue.MapValue mapValue = (mpv = LibMpvKt.readNodeProperty((LibMpv)mpv, ctx, "vo-passes")) instanceof MpvNodeValue.MapValue ? (MpvNodeValue.MapValue)mpv : null;
        if (mapValue == null) {
            return null;
        }
        mpv = mapValue;
        ctx = mapValue.getValues().get("fresh");
        MpvNodeValue.ArrayValue arrayValue = ctx instanceof MpvNodeValue.ArrayValue ? (MpvNodeValue.ArrayValue)ctx : null;
        if (arrayValue == null) {
            return null;
        }
        mpv = arrayValue;
        ctx = arrayValue.getValues();
        Iterable iterable = ctx;
        Iterable<MpvNodeValue.MapValue> destination$iv$iv = new ArrayList();
        Iterator iterator = $this$mapNotNullTo$iv$iv3.iterator();
        while (iterator.hasNext()) {
            MpvNodeValue.MapValue it$iv$iv;
            object3 = $this$mapNotNullTo$iv$iv3 = iterator.next();
            MpvNodeValue it = (MpvNodeValue)$this$mapNotNullTo$iv$iv3;
            if ((it instanceof MpvNodeValue.MapValue ? (MpvNodeValue.MapValue)it : null) == null) continue;
            it$iv$iv = it$iv$iv;
            destination$iv$iv.add(it$iv$iv);
        }
        List passMaps = (List)destination$iv$iv;
        $this$mapNotNullTo$iv$iv3 = passMaps;
        destination$iv$iv = $this$mapNotNullTo$iv$iv3;
        Iterable<Object> destination$iv$iv2 = new ArrayList();
        $this$mapNotNullTo$iv$iv3 = $this$mapNotNullTo$iv$iv2.iterator();
        while ($this$mapNotNullTo$iv$iv3.hasNext()) {
            Object it$iv$iv;
            long l;
            object3 = $this$mapNotNullTo$iv$iv3.next();
            object2 = object3;
            $this$mapNotNullTo$iv$iv2 = (MpvNodeValue.MapValue)object3;
            MpvNodeValue.Integer integer = ($this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv2.getValues().get("avg")) instanceof MpvNodeValue.Integer ? (MpvNodeValue.Integer)$this$mapNotNullTo$iv$iv2 : null;
            if ((integer != null ? ((l = ((Number)(object2 = Long.valueOf(integer.getValue()))).longValue()) > 0L ? object2 : null) : null) == null) continue;
            it$iv$iv = it$iv$iv;
            destination$iv$iv2.add(it$iv$iv);
        }
        List averages = (List)destination$iv$iv2;
        $this$mapNotNullTo$iv$iv3 = passMaps;
        destination$iv$iv2 = $this$mapNotNullTo$iv$iv3;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object e : $this$mapNotNullTo$iv$iv) {
            Long it$iv$iv;
            Long l;
            long l2;
            object2 = e;
            object2 = e;
            object2 = (MpvNodeValue.MapValue)e;
            MpvNodeValue.Integer integer = (object2 = ((MpvNodeValue.MapValue)object2).getValues().get("peak")) instanceof MpvNodeValue.Integer ? (MpvNodeValue.Integer)object2 : null;
            if ((integer != null ? ((l2 = ((Number)(l = Long.valueOf(integer.getValue()))).longValue()) > 0L ? l : null) : null) == null) continue;
            it$iv$iv = it$iv$iv;
            destination$iv$iv3.add(it$iv$iv);
        }
        List peaks = (List)destination$iv$iv3;
        if (averages.isEmpty() && peaks.isEmpty()) {
            return null;
        }
        Iterable it = object;
        int n = list.size();
        boolean bl = !((Collection)it).isEmpty();
        Object object4 = bl ? object : null;
        object = iterable;
        it = object;
        Long l = object4 != null ? Long.valueOf(CollectionsKt.sumOfLong((Iterable)((Iterable)object4))) : null;
        int n2 = !((Collection)((Object)iterator)).isEmpty() ? 1 : 0;
        Object object5 = n2 != 0 ? object : null;
        Long l3 = object5 != null ? Long.valueOf(CollectionsKt.sumOfLong((Iterable)object5)) : null;
        object = l;
        n2 = n;
        return new Anime4KVoPassSummary(n2, (Long)object, l3);
    }

    /*
     * WARNING - void declaration
     */
    private final boolean cancelAnime4KPerformanceMeasurement(boolean resumePlayback) {
        void var2_3;
        void var1_1;
        boolean ownedPause = this.anime4KPausedForWarmup;
        this.anime4KPausedForWarmup = false;
        this.anime4KAdaptationGeneration.incrementAndGet();
        Job job2 = this.anime4KAdaptationJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.anime4KAdaptationJob = null;
        if (ownedPause && var1_1 != false) {
            Object object = this.lifecycleLock;
            synchronized (object) {
                LibMpv mpv = this.lib;
                Pointer ctx = this.mpvHandle;
                if (mpv != null && ctx != null && this.playbackPhase == DesktopPlaybackPhase.ACTIVE) {
                    void var3_4;
                    var3_4.mpv_set_property_string(ctx, "pause", "no");
                }
            }
        }
        return (boolean)var2_3;
    }

    private static /* synthetic */ boolean cancelAnime4KPerformanceMeasurement$default$689ee343(PlatformPlayer platformPlayer, boolean bl, int n) {
        return platformPlayer.cancelAnime4KPerformanceMeasurement(false);
    }

    public final void stop() {
        this.stopInternal(true);
    }

    /*
     * WARNING - void declaration
     */
    private final void stopInternal(boolean cancelGpuFallback) {
        if (cancelGpuFallback) {
            Job job2 = this.linuxGpuFallbackJob;
            if (job2 != null) {
                Job.cancel$default((Job)job2, null, (int)1, null);
            }
            this.linuxGpuFallbackJob = null;
            this.linuxGpuFallbackInProgress.set(false);
        }
        this.playbackGeneration.incrementAndGet();
        boolean bl = true;
        bl = false;
        Object object = this;
        ((PlatformPlayer)object).cancelAnime4KPerformanceMeasurement(false);
        this.currentQuality = Anime4KShaderManager.Quality.OFF;
        this.requestedAnime4KQuality = Anime4KShaderManager.Quality.OFF;
        this.currentVideoHeight = null;
        this.appliedAnime4KSourceHeight = null;
        this._effectiveAnime4KQuality.setValue((Object)"OFF");
        Job job3 = this.prepareJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        this.prepareJob = null;
        Job job4 = this.swapJob;
        if (job4 != null) {
            Job.cancel$default((Job)job4, null, (int)1, null);
        }
        this.swapJob = null;
        Job job5 = this.loadingTimeoutJob;
        if (job5 != null) {
            Job.cancel$default((Job)job5, null, (int)1, null);
        }
        this.loadingTimeoutJob = null;
        this.hlsProxy.setOnSourceFailed(null);
        this.pendingRestoreSeekMs = -1L;
        this.activeRestoreTargetMs = -1L;
        this.restoreSeekEventReceived = false;
        this.restoreUsedPreviousKeyframe = false;
        long retainedPositionMs = ((PlaybackState)this._state.getValue()).getPositionMs();
        long retainedDurationMs = ((PlaybackState)this._state.getValue()).getDurationMs();
        object = this.lifecycleLock;
        synchronized (object) {
            LibMpv mpv = this.lib;
            Pointer ctx = this.mpvHandle;
            if (mpv != null && ctx != null) {
                void var3_7;
                void var2_5;
                mpv.mpv_set_property_string(ctx, "pause", "yes");
                Long l = this.readPositionMs(mpv, ctx);
                retainedPositionMs = l != null ? l : retainedPositionMs;
                retainedDurationMs = this.snapshotDurationMs();
                String[] stringArray = new String[4];
                String[] stringArray2 = stringArray;
                stringArray[0] = "change-list";
                stringArray2[1] = "glsl-shaders";
                stringArray2[2] = "clr";
                stringArray2[3] = "";
                LibMpvKt.command(mpv, ctx, stringArray2);
                String[] stringArray3 = new String[1];
                stringArray2 = stringArray3;
                stringArray3[0] = "stop";
                LibMpvKt.command(mpv, ctx, stringArray2);
                this.destroyNativeSession((LibMpv)var2_5, (Pointer)var3_7);
                this.mpvReady = CompletableDeferredKt.CompletableDeferred$default(null, (int)1, null);
                this.playbackPhase = DesktopPlaybackPhase.IDLE;
                this.pausedForCache = false;
                this.seekingInProgress = false;
            }
            if (this.isMac) {
                this.videoImage = null;
                this.pixelBufMem = null;
                this.videoPanel.repaint();
                this.lastBufW = 0;
                this.lastBufH = 0;
            }
            this._state.setValue((Object)new PlaybackState(false, false, false, retainedPositionMs, retainedDurationMs, retainedPositionMs + (long)(this.currentCacheDurationSec * 1000.0), null, false, 198));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private void release() {
        void var1_1;
        void this_$iv$iv;
        Logger $this$iv = this.log;
        $this$iv.getTag();
        BaseLogger baseLogger = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var1_1);
        this.playbackGeneration.incrementAndGet();
        boolean bl = true;
        bl = false;
        Object object = this;
        ((PlatformPlayer)object).cancelAnime4KPerformanceMeasurement(false);
        this.currentQuality = Anime4KShaderManager.Quality.OFF;
        this.requestedAnime4KQuality = Anime4KShaderManager.Quality.OFF;
        this.currentVideoHeight = null;
        this.appliedAnime4KSourceHeight = null;
        this._effectiveAnime4KQuality.setValue((Object)"OFF");
        Job job2 = this.prepareJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        this.prepareJob = null;
        Job job3 = this.swapJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        this.swapJob = null;
        Job job4 = this.loadingTimeoutJob;
        if (job4 != null) {
            Job.cancel$default((Job)job4, null, (int)1, null);
        }
        this.loadingTimeoutJob = null;
        this.hlsProxy.setOnSourceFailed(null);
        Job job5 = this.linuxGpuFallbackJob;
        if (job5 != null) {
            Job.cancel$default((Job)job5, null, (int)1, null);
        }
        this.linuxGpuFallbackJob = null;
        this.activePlaybackRequest = null;
        this.linuxPlaybackRouteOverride = null;
        this.linuxGpuFallbackInProgress.set(false);
        object = this.lifecycleLock;
        synchronized (object) {
            this.discoveredLinuxVulkanDevices.clear();
            this.attemptedLinuxVulkanDevices.clear();
            this.selectedLinuxVulkanDevice = null;
            LibMpv mpv = this.lib;
            Pointer ctx = this.mpvHandle;
            if (mpv != null && ctx != null) {
                void var2_5;
                this.destroyNativeSession((LibMpv)var2_5, (Pointer)baseLogger);
                this.mpvReady = CompletableDeferredKt.CompletableDeferred$default(null, (int)1, null);
            }
            this.videoImage = null;
            this.pixelBufMem = null;
            this.lastBufW = 0;
            this.lastBufH = 0;
            this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), false, false, false, 0L, 0L, 0L, null, false, 252));
        }
        this.hlsProxy.release();
        this.currentCacheDurationSec = 0.0;
    }

    public final void clearError() {
        this._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)this._state.getValue(), false, false, false, 0L, 0L, 0L, null, false, 191));
    }

    public final void clearWarning$KawaiiAnimesKMP_composeApp() {
        this._warning.setValue(null);
    }

    /*
     * WARNING - void declaration
     */
    private static final void renderLoopGl$readPendingFrame(Ref.BooleanRef hasPendingPbo, GlContextBridge cgl, PlatformPlayer this$0, BufferedImage image) {
        Object object;
        void var1_1;
        if (!hasPendingPbo.element) {
            return;
        }
        hasPendingPbo.element = false;
        DataBuffer dataBuffer = image.getRaster().getDataBuffer();
        Intrinsics.checkNotNull((Object)dataBuffer, (String)"null cannot be cast to non-null type java.awt.image.DataBufferInt");
        Object pixels = ((DataBufferInt)dataBuffer).getData();
        Intrinsics.checkNotNull((Object)pixels);
        if (var1_1.readAsyncResult((int[])object)) {
            void var3_3;
            void var2_2;
            super.publishVideoFrame((BufferedImage)var3_3);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final String logPlaybackBackend$property(LibMpv $mpv, Pointer $ctx, String name) {
        String string2;
        Pointer pointer = $mpv.mpv_get_property_string($ctx, string2);
        if (pointer == null) {
            return "unknown";
        }
        Pointer value = pointer;
        try {
            string2 = value.getString(0L);
            Intrinsics.checkNotNull((Object)string2);
            $mpv.mpv_free(value);
        }
        catch (Throwable throwable) {
            void var1_1;
            LibMpv libMpv;
            libMpv.mpv_free((Pointer)var1_1);
            throw throwable;
        }
        return string2;
    }

    /*
     * WARNING - void declaration
     */
    private static final void destroyFallbackRenderer$lambda$0(GlContextBridge $activeGlContext, LibMpv $mpv, Pointer $activeRenderContext) {
        GlContextBridge glContextBridge;
        void var2_2;
        void var1_1;
        if (!$activeGlContext.makeCurrent()) {
            $activeGlContext = "No se pudo activar el contexto GL para cerrarlo";
            throw new IllegalStateException($activeGlContext.toString());
        }
        $mpv.mpv_render_context_set_update_callback($activeRenderContext, null, null);
        $activeGlContext.finishPendingWork();
        var1_1.mpv_render_context_free((Pointer)var2_2);
        $activeGlContext.finishPendingWork();
        glContextBridge.destroy();
    }

    private static final CharSequence applyNetworkHeaders$lambda$2(Map.Entry it) {
        Map.Entry entry;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return it.getKey() + ": " + StringsKt.replace$default((String)((String)entry.getValue()), (String)",", (String)"\\,", (boolean)false, (int)4, null);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit installProxyFailureHandler$lambda$0(PlatformPlayer this$0, long $generation, String message) {
        void var3_2;
        void var1_1;
        PlatformPlayer platformPlayer;
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        if (!this$0.isPlaybackGenerationCurrent($generation)) {
            return Unit.INSTANCE;
        }
        BuildersKt.launch$default((CoroutineScope)this$0.scope, (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(platformPlayer, (long)var1_1, (String)var3_2, null){
            private int label;
            private /* synthetic */ PlatformPlayer this$0;
            private /* synthetic */ long $generation;
            private /* synthetic */ String $message;
            {
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$generation = var2_2;
                this.$message = $message;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure((Object)$result);
                if (!PlatformPlayer.access$isPlaybackGenerationCurrent(this.this$0, this.$generation)) {
                    return Unit.INSTANCE;
                }
                LibMpv libMpv = PlatformPlayer.access$getLib$p(this.this$0);
                if (libMpv == null) {
                    return Unit.INSTANCE;
                }
                LibMpv mpvInst = libMpv;
                Pointer pointer = PlatformPlayer.access$getMpvHandle$p(this.this$0);
                if (pointer == null) {
                    return Unit.INSTANCE;
                }
                Pointer ctxInst = pointer;
                Job job2 = PlatformPlayer.access$getLoadingTimeoutJob$p(this.this$0);
                if (job2 != null) {
                    Job.cancel$default((Job)job2, null, (int)1, null);
                }
                String cfr_ignored_0 = "[MPV-PROXY] HLS source failure \u2192 stopping mpv: " + this.$message;
                Object object = PlatformPlayer.access$getLifecycleLock$p(this.this$0);
                String[] stringArray = this.this$0;
                long l = this.$generation;
                Object object2 = this.$message;
                synchronized (object) {
                    if (PlatformPlayer.access$isPlaybackGenerationCurrent((PlatformPlayer)stringArray, l) && Intrinsics.areEqual((Object)PlatformPlayer.access$getMpvHandle$p((PlatformPlayer)stringArray), (Object)ctxInst)) {
                        void var2_2;
                        void var1_1;
                        PlatformPlayer.access$setPlaybackPhase$p((PlatformPlayer)stringArray, DesktopPlaybackPhase.ERROR);
                        MutableStateFlow mutableStateFlow = PlatformPlayer.access$get_state$p((PlatformPlayer)stringArray);
                        stringArray = (PlaybackState)PlatformPlayer.access$get_state$p((PlatformPlayer)stringArray).getValue();
                        object2 = new PlaybackError(-3, (String)object2);
                        mutableStateFlow.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)stringArray, false, false, false, 0L, 0L, 0L, (PlaybackError)object2, false, 184));
                        String[] stringArray2 = new String[1];
                        stringArray = stringArray2;
                        stringArray2[0] = "stop";
                        LibMpvKt.command((LibMpv)var1_1, (Pointer)var2_2, stringArray);
                    }
                }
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
        }), (int)2, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$ensureInitialized(PlatformPlayer $this, long generation, Continuation $completion) {
        void var3_2;
        void var1_1;
        return $this.ensureInitialized((long)var1_1, (Continuation<? super Boolean>)var3_2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static final /* synthetic */ void access$eventLoop(PlatformPlayer $this, LibMpv mpv, Pointer ctx) {
        var0 = $this;
        var3_3 = 0;
        block28: while (true) {
            var5_6 = var0.eventWaitLock;
            synchronized (var5_6) {
                if (!var0.isInitialized || var0.mpvHandle != var2_2) {
                    break;
                }
                var4_4 = var1_1.mpv_wait_event((Pointer)var2_2, 0.1);
            }
            var5_6 = var0.lifecycleLock;
            synchronized (var5_6) {
                if (!var0.isInitialized || var0.mpvHandle != var2_2) {
                    break;
                }
                var6_8 = MpvEvent.INSTANCE.getEventId((Pointer)var4_4);
                block8 : switch (var6_8) {
                    case 0: {
                        continue block28;
                    }
                    case 11: {
                        if (var0.mpvReady.isCompleted()) break;
                        var0.mpvReady.complete((Object)Unit.INSTANCE);
                        break;
                    }
                    case 2: {
                        var4_4 = MpvEvent.INSTANCE.getData((Pointer)var4_4);
                        if (var4_4 == null) break;
                        v0 /* !! */  = var4_4.getPointer(16L);
                        if (v0 /* !! */  == null || (v0 /* !! */  = v0 /* !! */ .getString(0L)) == null || (v0 /* !! */  = StringsKt.trim((CharSequence)((CharSequence)v0 /* !! */ )).toString()) == null) {
                            v0 /* !! */  = var6_9 /* !! */  = "";
                        }
                        if ((v1 /* !! */  = var4_4.getPointer(0L)) == null || (v1 /* !! */  = v1 /* !! */ .getString(0L)) == null) {
                            v1 /* !! */  = var7_13 /* !! */  = "?";
                        }
                        if (!(((CharSequence)var6_9 /* !! */ ).length() > 0)) break;
                        var9_16 /* !! */  = var6_9 /* !! */ ;
                        var8_14 /* !! */  = var7_13 /* !! */ ;
                        var4_4 = var0;
                        if (var4_4.isLinux && StringsKt.contains$default((CharSequence)((CharSequence)var8_14 /* !! */ ), (CharSequence)"libplacebo", (boolean)false, (int)2, null)) {
                            if (LinuxVideoAccelerationSupport.parseVulkanDeviceName$KawaiiAnimesKMP_composeApp((String)var9_16 /* !! */ ) != null) {
                                var11_22 = var4_4.lifecycleLock;
                                synchronized (var11_22) {
                                    ((Collection)var4_4.discoveredLinuxVulkanDevices).add(var10_21 /* !! */ );
                                }
                            }
                            if (LinuxVideoAccelerationSupport.parseSelectedVulkanDeviceName$KawaiiAnimesKMP_composeApp((String)var9_16 /* !! */ ) != null) {
                                var11_22 = var4_4.lifecycleLock;
                                synchronized (var11_22) {
                                    var4_4.selectedLinuxVulkanDevice = var10_21 /* !! */ ;
                                    ((Collection)var4_4.discoveredLinuxVulkanDevices).add(var10_21 /* !! */ );
                                }
                            }
                        }
                        "[MPV-LOG] [" + (String)var7_13 /* !! */  + "] " + PlatformPlayer_desktopKt.sanitizeDesktopMpvLog((String)var6_9 /* !! */ );
                        break;
                    }
                    case 6: {
                        var0.playbackPhase = DesktopPlaybackPhase.PREPARING;
                        var0.pausedForCache = false;
                        var0.seekingInProgress = false;
                        var0._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)var0._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 125));
                        break;
                    }
                    case 8: {
                        if (var0.playbackPhase == DesktopPlaybackPhase.ERROR) {
                            continue block28;
                        }
                        var0.playbackPhase = DesktopPlaybackPhase.LOADED;
                        if (var0.pendingRestoreSeekMs >= 0L) {
                            var14_27 = var0.pendingRestoreSeekMs;
                            var0.pendingRestoreSeekMs = -1L;
                            var0.activeRestoreTargetMs = var14_27;
                            var0.restoreSeekEventReceived = false;
                            var0.restoreUsedPreviousKeyframe = false;
                            var0.playbackPhase = DesktopPlaybackPhase.SEEKING;
                            "[MPV-EVT] Restoring position: " + var14_27 + "ms";
                            v2 = new String[3];
                            var7_13 /* !! */  = v2;
                            v2[0] = "seek";
                            var7_13 /* !! */ [1] = String.valueOf((double)var14_27 / 1000.0);
                            var7_13 /* !! */ [2] = "absolute+exact";
                            LibMpvKt.command((LibMpv)var1_1, (Pointer)var2_2, var7_13 /* !! */ );
                        }
                        v3 = var0.activePlaybackRequest;
                        v4 = v3 != null ? v3.isOffline() : false;
                        if (v4 && var0.activeRestoreTargetMs >= 0L) {
                            v5 = var0;
                            v5.armLoadingTimeout(v5.playbackGeneration.get(), true, (LibMpv)var1_1, (Pointer)var2_2, true);
                        }
                        var0._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)var0._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 188));
                        break;
                    }
                    case 20: {
                        var0.seekingInProgress = true;
                        var0._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)var0._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 125));
                        var0.recordDiagnosticSnapshot$KawaiiAnimesKMP_composeApp("seek");
                        if (var0.playbackPhase != DesktopPlaybackPhase.SEEKING) break;
                        var0.restoreSeekEventReceived = true;
                        break;
                    }
                    case 21: {
                        if (var0.playbackPhase == DesktopPlaybackPhase.ERROR) {
                            continue block28;
                        }
                        var9_17 = var2_2;
                        var8_14 /* !! */  = var1_1;
                        var4_4 = var0;
                        var10_21 /* !! */  = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14 /* !! */ , (Pointer)var9_17, "video-codec");
                        var6_10 /* !! */  = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14 /* !! */ , (Pointer)var9_17, "hwdec-current");
                        var11_22 = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14 /* !! */ , (Pointer)var9_17, "hwdec-interop");
                        var7_13 /* !! */  = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14 /* !! */ , (Pointer)var9_17, "current-gpu-context");
                        var12_23 = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14 /* !! */ , (Pointer)var9_17, "current-tracks/video/codec-profile");
                        var13_26 = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14 /* !! */ , (Pointer)var9_17, "video-params/pixelformat");
                        var14_28 = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14 /* !! */ , (Pointer)var9_17, "video-params/hw-pixelformat");
                        var15_29 = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14 /* !! */ , (Pointer)var9_17, "video-params/w");
                        var8_14 /* !! */  = PlatformPlayer.logPlaybackBackend$property((LibMpv)var8_14 /* !! */ , (Pointer)var9_17, "video-params/h");
                        v6 /* !! */  = var4_4;
                        v7 = StringsKt.toIntOrNull((String)var8_14 /* !! */ );
                        if (v7 != null) {
                            var16_30 = v7;
                            var9_18 = ((Number)v7).intValue();
                            var17_31 /* !! */  = v6 /* !! */ ;
                            var9_18 = var9_18 > 0 ? 1 : 0;
                            v6 /* !! */  = var17_31 /* !! */ ;
                            v8 = var9_18 != 0 ? var16_30 : null;
                        } else {
                            v8 = null;
                        }
                        v6 /* !! */ .currentVideoHeight = v8;
                        var4_4.diagnosticDecoderBackend = var6_10 /* !! */ ;
                        if (var4_4.isLinux && !Intrinsics.areEqual((Object)var7_13 /* !! */ , (Object)"unknown")) {
                            var4_4.diagnosticPresentationMode = "wid-" + (String)var7_13 /* !! */ ;
                            var4_4.diagnosticPresentationInfo = "libmpv native window embedding (" + (String)var7_13 /* !! */  + ")";
                        }
                        if (!Intrinsics.areEqual((Object)(var16_30 = (String)var7_13 /* !! */  + "|" + var10_21 /* !! */  + "|" + var12_23 + "|" + var15_29 + "|" + (String)var8_14 /* !! */  + "|" + (String)var6_10 /* !! */  + "|" + (String)var11_22 + "|" + var13_26 + "|" + var14_28 + "|" + (boolean)(var9_19 = PlatformPlayer_desktopKt.desktopPlaybackUsesZeroCopy(DesktopPlatform.INSTANCE.getOperatingSystem(), (String)var7_13 /* !! */ , (String)var6_10 /* !! */ ))), (Object)var4_4.lastLoggedPlaybackBackend)) {
                            var4_4.lastLoggedPlaybackBackend = var16_30;
                            "[MPV-DECODER] context=" + (String)var7_13 /* !! */  + " codec=" + var10_21 /* !! */  + " profile=" + var12_23 + " size=" + var15_29 + "x" + (String)var8_14 /* !! */  + " pixfmt=" + var13_26 + " hw-pixfmt=" + var14_28 + " hwdec=" + (String)var6_10 /* !! */  + " interop=" + (String)var11_22 + " zero-copy=" + (boolean)var9_19;
                        }
                        var4_4 = new DesktopPlaybackBackend(var10_21 /* !! */ , (String)var6_10 /* !! */ , (String)var7_13 /* !! */ , var13_26, var12_23, var14_28, (String)var11_22, var15_29, (String)var8_14 /* !! */ , (boolean)var9_19);
                        if (var0.isLinux && !var4_4.getHasUsableLinuxVideoOutput()) {
                            v9 = var0.loadingTimeoutJob;
                            if (v9 != null) {
                                Job.cancel$default((Job)v9, null, (int)1, null);
                            }
                            var0.activeRestoreTargetMs = -1L;
                            var0.restoreSeekEventReceived = false;
                            var0.restoreUsedPreviousKeyframe = false;
                            var0.playbackPhase = DesktopPlaybackPhase.ERROR;
                            v10 = new String[1];
                            var6_10 /* !! */  = v10;
                            v10[0] = "stop";
                            LibMpvKt.command((LibMpv)var1_1, (Pointer)var2_2, var6_10 /* !! */ );
                            var6_10 /* !! */  = (PlaybackState)var0._state.getValue();
                            var7_13 /* !! */  = new PlaybackError(-8, var4_4.getLinuxFailureMessage());
                            var0._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)var6_10 /* !! */ , false, false, false, 0L, 0L, 0L, (PlaybackError)var7_13 /* !! */ , false, 188));
                            "[MPV-EVT] Rejected PLAYBACK_RESTART without usable video output: context=" + var4_4.getGpuContext() + " codec=" + var4_4.getCodec() + " pixfmt=" + var4_4.getPixelFormat();
                            continue block28;
                        }
                        var6_10 /* !! */  = var4_4.getHwdec();
                        if (var0.scheduleLinuxGpuFallback((LibMpv)var1_1, (Pointer)var2_2, (DesktopPlaybackBackend)var4_4)) {
                            continue block28;
                        }
                        v11 /* !! */  = var7_13 /* !! */  = var0.isLinux != false && LinuxVideoAccelerationSupport.INSTANCE.isDirectHardwareDecoder$KawaiiAnimesKMP_composeApp((String)var6_10 /* !! */ ) == false ? LinuxVideoAccelerationSupport.INSTANCE.fallbackWarning$KawaiiAnimesKMP_composeApp((String)var6_10 /* !! */ , var0.configuredHwdec) : null;
                        if (!var0.isLinux || var7_13 /* !! */  != null || !var0.recommendedDriverWarningShown.compareAndSet(false, true)) ** GOTO lbl-1000
                        v12 = LinuxVideoAccelerationSupport.INSTANCE.getRecommendedDriverIssue();
                        if (v12 != null) {
                            v13 = v12.getRecommendation();
                        } else lbl-1000:
                        // 2 sources

                        {
                            v13 = null;
                        }
                        var4_4 = v13;
                        var17_32 = var0.activeRestoreTargetMs;
                        var6_10 /* !! */  = var0.readPositionMs((LibMpv)var1_1, (Pointer)var2_2);
                        if (var17_32 >= 0L && !var0.restoreSeekEventReceived) {
                            continue block28;
                        }
                        if (var17_32 >= 0L && var0.restoreSeekEventReceived && var6_10 /* !! */  == null) {
                            continue block28;
                        }
                        if (var17_32 >= 0L && var0.restoreSeekEventReceived && var6_10 /* !! */  != null && var6_10 /* !! */ .longValue() > var17_32 + 500L && !var0.restoreUsedPreviousKeyframe) {
                            var0.restoreUsedPreviousKeyframe = true;
                            var0.restoreSeekEventReceived = false;
                            var20_33 = RangesKt.coerceAtLeast((long)(var17_32 - 40000L), (long)0L);
                            "[MPV-EVT] Exact restore landed late: target=" + var17_32 + "ms actual=" + (Long)var6_10 /* !! */  + "ms; retrying from safe anchor=" + var20_33 + "ms";
                            v14 = new String[3];
                            var4_4 = v14;
                            v14[0] = "seek";
                            var4_4[1] = String.valueOf((double)var20_33 / 1000.0);
                            var4_4[2] = "absolute+keyframes";
                            LibMpvKt.command((LibMpv)var1_1, (Pointer)var2_2, (String[])var4_4);
                            continue block28;
                        }
                        if (var17_32 >= 0L && var0.restoreSeekEventReceived && var6_10 /* !! */  != null && var6_10 /* !! */ .longValue() > var17_32 + 500L) {
                            var0.activeRestoreTargetMs = -1L;
                            var0.restoreSeekEventReceived = false;
                            var0.restoreUsedPreviousKeyframe = false;
                            var0.playbackPhase = DesktopPlaybackPhase.SEEKING;
                            v15 = new String[3];
                            var4_4 = v15;
                            v15[0] = "seek";
                            var4_4[1] = String.valueOf(0.0 / 1000.0);
                            var4_4[2] = "absolute+keyframes";
                            LibMpvKt.command((LibMpv)var1_1, (Pointer)var2_2, (String[])var4_4);
                            continue block28;
                        }
                        var0.activeRestoreTargetMs = -1L;
                        v16 = var0.loadingTimeoutJob;
                        if (v16 != null) {
                            Job.cancel$default((Job)v16, null, (int)1, null);
                        }
                        var0.restoreSeekEventReceived = false;
                        var0.restoreUsedPreviousKeyframe = false;
                        if (var0.playbackPhase == DesktopPlaybackPhase.LOADED || var0.playbackPhase == DesktopPlaybackPhase.SEEKING) {
                            var1_1.mpv_set_property_string((Pointer)var2_2, "pause", "no");
                        }
                        var0.playbackPhase = DesktopPlaybackPhase.ACTIVE;
                        var0.pausedForCache = false;
                        var0.seekingInProgress = false;
                        var6_10 /* !! */  = (PlaybackState)var0._state.getValue();
                        var8_15 = PlatformPlayer.isNativePlaying((LibMpv)var1_1, (Pointer)var2_2);
                        var0._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)var6_10 /* !! */ , (boolean)var8_15, false, false, 0L, 0L, 0L, null, false, 124));
                        v17 = var0._warning;
                        v18 /* !! */  = var7_13 /* !! */ ;
                        if (var7_13 /* !! */  == null) {
                            v18 /* !! */  = var4_4;
                        }
                        v17.setValue((Object)v18 /* !! */ );
                        var4_4 = var0;
                        v19 = var4_4.currentVideoHeight;
                        if (v19 == null) {
                            break;
                        }
                        var8_15 = v19;
                        v20 = var4_4.appliedAnime4KSourceHeight;
                        var9_19 = var8_15;
                        if (v20 != null && v20 == var9_19) break;
                        var10_21 /* !! */  = var4_4.currentQuality;
                        var6_10 /* !! */  = var10_21 /* !! */ ;
                        v21 /* !! */  = var10_21 /* !! */  == Anime4KShaderManager.Quality.OFF == false ? var10_21 /* !! */  : null;
                        if (v21 /* !! */  == null) {
                            v21 /* !! */  = var9_20 /* !! */  = var4_4.requestedAnime4KQuality;
                        }
                        if (v21 /* !! */  == Anime4KShaderManager.Quality.OFF) break;
                        BuildersKt.launch$default((CoroutineScope)var4_4.scope, null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null);
                        break;
                    }
                    case 7: {
                        var4_4 = MpvEvent.INSTANCE.getData((Pointer)var4_4);
                        var6_8 = var4_4 != null ? var4_4.getInt(0L) : -1;
                        "[MPV-EVT] END_FILE reason=" + var6_8;
                        if (var0.hasFailedHlsSource()) {
                            continue block28;
                        }
                        switch (var6_8) {
                            case 0: {
                                var0.handlePlaybackEof((LibMpv)var1_1, (Pointer)var2_2);
                                if (!((PlaybackState)var0._state.getValue()).isEnded()) break block8;
                                var0.playbackPhase = DesktopPlaybackPhase.IDLE;
                                break;
                            }
                            case 4: {
                                v22 = var0.loadingTimeoutJob;
                                if (v22 != null) {
                                    Job.cancel$default((Job)v22, null, (int)1, null);
                                }
                                v23 /* !! */  = var4_4;
                                var4_5 = v23 /* !! */  != null ? v23 /* !! */ .getInt(4L) : -1;
                                "[MPV-EVT] END_FILE error, mpv_error=" + var4_5;
                                var0.playbackPhase = DesktopPlaybackPhase.ERROR;
                                v24 = var4_5;
                                var0._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)var0._state.getValue(), false, false, false, 0L, 0L, 0L, new PlaybackError(v24, "Error de reproducci\u00f3n (mpv: " + v24 + ")"), false, 188));
                                break;
                            }
                            default: {
                                var0._state.setValue((Object)PlaybackState.copy$default$5b8a5aa((PlaybackState)var0._state.getValue(), false, false, false, 0L, 0L, 0L, null, false, 254));
                                break;
                            }
                        }
                        break;
                    }
                    case 22: {
                        v25 = MpvEvent.INSTANCE.getData((Pointer)var4_4);
                        if (v25 == null) {
                            continue block28;
                        }
                        var4_4 = v25;
                        var0.handlePropertyChange((LibMpv)var1_1, (Pointer)var2_2, (Pointer)var4_4);
                        break;
                    }
                    case 1: {
                        break block28;
                    }
                    default: {
                        if (var3_3 >= 20) break;
                        "[MPV-EVT] event=" + var6_8;
                    }
                }
                var6_11 = var3_3;
                var3_3 = var6_11 + 1;
            }
        }
        "[MPV-EVT] Event loop ended, events=" + var3_3;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$renderLoopGl(PlatformPlayer $this, Channel frameSignal, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.renderLoopGl((Channel<Unit>)var1_1, (Continuation<? super Unit>)var2_2);
    }

    /*
     * Unable to fully structure code
     */
    public static final /* synthetic */ Object access$renderLoopSw(PlatformPlayer $this, Continuation $completion) {
        var0 = $this;
        if (!(var1_1 instanceof renderLoopSw.1)) ** GOTO lbl-1000
        var14_2 = var1_1;
        if ((var14_2.label & -2147483648) != 0) {
            var14_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            var14_2 = new /* invalid duplicate definition of identical inner class */;
        }
        var5_3 = var14_2.result;
        var15_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (var14_2.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)var5_3);
                v0 = var0.lib;
                if (v0 == null) {
                    return Unit.INSTANCE;
                }
                var1_1 = v0;
                v1 = var0.renderContext;
                if (v1 == null) {
                    return Unit.INSTANCE;
                }
                var2_7 = v1;
                "[MPV-SW] Render loop started, renderActive=" + var0.renderActive;
                var3_8 = 0;
                var4_9 = null;
lbl26:
                // 4 sources

                while (var0.renderActive) {
                    var14_2.L$0$5f790d9c = var1_1;
                    var14_2.L$1$5f790d9c = var2_7;
                    var14_2.L$2 = var4_9;
                    var14_2.I$0 = var3_8;
                    var14_2.label = 1;
                    if (DelayKt.delay((long)16L, (Continuation)var14_2) == var15_6) {
                        return var15_6;
                    }
                    ** GOTO lbl42
                }
                break;
            }
            case 1: {
                var3_8 = var14_2.I$0;
                var4_9 = (BufferedImage)var14_2.L$2;
                var2_7 = var14_2.L$1$5f790d9c;
                var1_1 = var14_2.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)var5_3);
lbl42:
                // 2 sources

                ++var3_8;
                var5_4 = RangesKt.coerceAtLeast((int)var0.videoPanel.getWidth(), (int)2);
                var6_10 = RangesKt.coerceAtLeast((int)var0.videoPanel.getHeight(), (int)2);
                var7_11 = var5_4 << 2;
                if (var5_4 != var0.lastBufW || var6_10 != var0.lastBufH || var4_9 == null) {
                    var4_9 = new BufferedImage(var5_4, var6_10, 1);
                    var0.pixelBufMem = new Memory((long)var5_4 * (long)var6_10 << 2);
                    var0.lastBufW = var5_4;
                    var0.lastBufH = var6_10;
                    "[MPV-SW] Buffer resized: " + var5_4 + "x" + var6_10;
                }
                var8_12 = var4_9;
                if (var0.pixelBufMem == null || var0.renderParamsMem == null || var0.sizeDataMem == null || var0.strideDataMem == null || var0.fmtStrMem == null) ** GOTO lbl26
                var11_15.setInt(0L, var5_4);
                var11_15.setInt(4L, var6_10);
                var10_14.setInt(0L, 17);
                var10_14.setPointer(8L, (Pointer)var11_15);
                var10_14.setInt(16L, 18);
                var10_14.setPointer(24L, (Pointer)var13_17);
                var12_16.setLong(0L, (long)var7_11);
                var10_14.setInt(32L, 19);
                var10_14.setPointer(40L, (Pointer)var12_16);
                var10_14.setInt(48L, 20);
                var10_14.setPointer(56L, (Pointer)var9_13);
                var10_14.setInt(64L, 0);
                var10_14.setPointer(72L, null);
                var7_11 = var1_1.mpv_render_context_render(var2_7, (Pointer)var10_14);
                if (var3_8 <= 10 || var3_8 % 200 == 0) {
                    "[MPV-SW] iter=" + var3_8 + " render=" + var7_11 + " size=" + var5_4 + "x" + var6_10;
                }
                if (var7_11 < 0) ** GOTO lbl26
                v2 = var8_12.getRaster().getDataBuffer();
                Intrinsics.checkNotNull((Object)v2, (String)"null cannot be cast to non-null type java.awt.image.DataBufferInt");
                var5_5 = ((DataBufferInt)v2).getData();
                var9_13.read(0L, var5_5, 0, var5_5.length);
                var0.publishVideoFrame(var8_12);
                ** GOTO lbl26
            }
        }
        "[MPV-SW] Render loop ended, iters=" + var3_8;
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$isPlaybackGenerationCurrent(PlatformPlayer $this, long generation) {
        void var1_1;
        return $this.isPlaybackGenerationCurrent((long)var1_1);
    }

    public static final /* synthetic */ void access$stopInternal(PlatformPlayer $this, boolean cancelGpuFallback) {
        $this.stopInternal(false);
    }

    public static final /* synthetic */ AtomicLong access$getPlaybackGeneration$p(PlatformPlayer $this) {
        return $this.playbackGeneration;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setLinuxPlaybackRouteOverride$p(PlatformPlayer $this, LinuxGpuPlaybackRoute linuxGpuPlaybackRoute) {
        void var1_1;
        $this.linuxPlaybackRouteOverride = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setRequestedAnime4KQuality$p(PlatformPlayer $this, Anime4KShaderManager.Quality quality) {
        void var1_1;
        $this.requestedAnime4KQuality = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$prepareInternal(PlatformPlayer $this, String url, Map headers, boolean isOffline, long startPositionMs, boolean bypassCache, boolean resetLinuxGpuRoutes) {
        void var3_3;
        void var2_2;
        void var1_1;
        $this.prepareInternal((String)var1_1, (Map<String, String>)var2_2, (boolean)var3_3, startPositionMs, bypassCache, false);
    }

    public static final /* synthetic */ Logger access$getLog$p(PlatformPlayer $this) {
        return $this.log;
    }

    public static final /* synthetic */ MutableStateFlow access$get_state$p(PlatformPlayer $this) {
        return $this._state;
    }

    public static final /* synthetic */ AtomicBoolean access$getLinuxGpuFallbackInProgress$p(PlatformPlayer $this) {
        return $this.linuxGpuFallbackInProgress;
    }

    public static final /* synthetic */ void access$setLinuxGpuFallbackJob$p(PlatformPlayer $this, Job job2) {
        $this.linuxGpuFallbackJob = null;
    }

    public static final /* synthetic */ LibMpv access$getLib$p(PlatformPlayer $this) {
        return $this.lib;
    }

    public static final /* synthetic */ Pointer access$getMpvHandle$p(PlatformPlayer $this) {
        return $this.mpvHandle;
    }

    public static final /* synthetic */ CompletableDeferred access$getMpvReady$p(PlatformPlayer $this) {
        return $this.mpvReady;
    }

    public static final /* synthetic */ DesktopHlsProxy access$getHlsProxy$p(PlatformPlayer $this) {
        return $this.hlsProxy;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$installProxyFailureHandler(PlatformPlayer $this, long generation) {
        void var1_1;
        void var4_2 = var1_1;
        PlatformPlayer platformPlayer = $this;
        platformPlayer.hlsProxy.setOnSourceFailed((Function1<? super String, Unit>)((Function1)arg_0 -> PlatformPlayer.installProxyFailureHandler$lambda$0(platformPlayer, (long)var4_2, arg_0)));
    }

    public static final /* synthetic */ Object access$getLifecycleLock$p(PlatformPlayer $this) {
        return $this.lifecycleLock;
    }

    public static final /* synthetic */ void access$applyNetworkHeaders(PlatformPlayer $this, LibMpv mpv, Pointer ctx, String streamUrl, Map headers) {
        boolean bl;
        Map.Entry<String, String> entry;
        Object object;
        Object object2;
        Object object3;
        void v0 = object3;
        void v1 = object2;
        object2 = headers;
        object3 = v1;
        void var1_1 = v0;
        LibMpv libMpv = mpv;
        object3 = StreamingRequestPolicy.INSTANCE.playbackHeaders((String)object3, (Map<String, String>)object2, StreamingClientProfile.MOBILE);
        object2 = StringsKt.replace$default((String)"Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1", (String)",", (String)"", (boolean)false, (int)4, null);
        libMpv.mpv_set_property_string((Pointer)var1_1, "user-agent", (String)object2);
        Object object4 = null;
        Object object5 = object3;
        Object object6 = object5.entrySet().iterator();
        while (object6.hasNext()) {
            object = object6.next();
            entry = object;
            object5 = object.getKey();
            object = entry.getValue();
            String string2 = ((String)object5).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
            if (!Intrinsics.areEqual((Object)string2, (Object)"referer")) {
                String string3 = ((String)object5).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
                if (!Intrinsics.areEqual((Object)string3, (Object)"referrer")) continue;
            }
            object4 = object;
            libMpv.mpv_set_property_string((Pointer)var1_1, "referrer", (String)object);
        }
        object5 = MapsKt.toMutableMap(object3);
        if (!((object3 = (Iterable)object5.keySet()) instanceof Collection) || !((Collection)object3).isEmpty()) {
            object = object3.iterator();
            while (object.hasNext()) {
                entry = object.next();
                object3 = (String)((Object)entry);
                if (!StringsKt.equals((String)object3, (String)"User-Agent", (boolean)true)) continue;
                bl = false;
                break;
            }
        } else {
            bl = true;
        }
        if (bl) {
            object5.put("User-Agent", object2);
        }
        object5.put("Connection", "close");
        if (!object5.isEmpty()) {
            object3 = CollectionsKt.joinToString$default((Iterable)object5.entrySet(), (CharSequence)",", null, null, (int)0, null, PlatformPlayer::applyNetworkHeaders$lambda$2, (int)30, null);
            libMpv.mpv_set_property_string((Pointer)var1_1, "http-header-fields", (String)object3);
        }
        object = object6 = new StringBuilder();
        Object object7 = object4;
        if (object7 != null) {
            object3 = object7;
            ((StringBuilder)object).append("Referer: " + StringsKt.replace$default((String)object3, (String)",", (String)"%2C", (boolean)false, (int)4, null) + "\r\n");
        }
        ((StringBuilder)object).append("Accept: */*\r\n");
        ((StringBuilder)object).append("Connection: close\r\n");
        object3 = ((StringBuilder)object6).toString();
        object6 = StringsKt.replace$default((String)object3, (String)",", (String)"\\,", (boolean)false, (int)4, null);
        object = "user_agent=" + (String)object2 + ",http_persistent=0,headers=" + (String)object6;
        libMpv.mpv_set_property_string((Pointer)var1_1, "demuxer-lavf-o", (String)object);
        libMpv.mpv_set_property_string((Pointer)var1_1, "stream-lavf-o", (String)object);
        String cfr_ignored_0 = "[MPV-NET] Request headers applied (" + object5.size() + " fields)";
    }

    public static final /* synthetic */ void access$setPendingRestoreSeekMs$p(PlatformPlayer $this, long l) {
        $this.pendingRestoreSeekMs = -1L;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setActiveRestoreTargetMs$p(PlatformPlayer $this, long l) {
        void var1_1;
        $this.activeRestoreTargetMs = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setRestoreSeekEventReceived$p(PlatformPlayer $this, boolean bl) {
        void var1_1;
        $this.restoreSeekEventReceived = var1_1;
    }

    public static final /* synthetic */ long access$getActiveRestoreTargetMs$p(PlatformPlayer $this) {
        return $this.activeRestoreTargetMs;
    }

    public static final /* synthetic */ void access$setRestoreUsedPreviousKeyframe$p(PlatformPlayer $this, boolean bl) {
        $this.restoreUsedPreviousKeyframe = false;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setPlaybackPhase$p(PlatformPlayer $this, DesktopPlaybackPhase desktopPlaybackPhase) {
        void var1_1;
        $this.playbackPhase = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setCurrentQuality$p(PlatformPlayer $this, Anime4KShaderManager.Quality quality) {
        void var1_1;
        $this.currentQuality = var1_1;
    }

    public static final /* synthetic */ MutableStateFlow access$get_effectiveAnime4KQuality$p(PlatformPlayer $this) {
        return $this._effectiveAnime4KQuality;
    }

    public static final /* synthetic */ long access$getPendingSeekMs$p(PlatformPlayer $this) {
        return $this.pendingSeekMs;
    }

    public static final /* synthetic */ void access$setPendingSeekMs$p(PlatformPlayer $this, long l) {
        $this.pendingSeekMs = -1L;
    }

    public static final /* synthetic */ DesktopPlaybackPhase access$getPlaybackPhase$p(PlatformPlayer $this) {
        return $this.playbackPhase;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$applyAnime4KQuality(PlatformPlayer $this, Anime4KShaderManager.Quality quality) {
        void var1_1;
        $this.applyAnime4KQuality((Anime4KShaderManager.Quality)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$isAnime4KMeasurementCurrent(PlatformPlayer $this, long adaptationToken, long playbackToken, Anime4KShaderManager.Quality quality, Pointer ctx) {
        void var3_2;
        void var1_1;
        return $this.isAnime4KMeasurementCurrent((long)var1_1, (long)var3_2, quality, ctx);
    }

    public static final /* synthetic */ void access$setAnime4KPausedForWarmup$p(PlatformPlayer $this, boolean bl) {
        $this.anime4KPausedForWarmup = false;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ boolean access$isAnime4KPlaybackHealthy(PlatformPlayer $this, long adaptationToken, long playbackToken, Anime4KShaderManager.Quality quality, Pointer ctx) {
        void var1_1;
        void var3_3;
        Pointer pointer = ctx;
        Anime4KShaderManager.Quality quality2 = quality;
        void var10_8 = var3_3;
        void var8_9 = var1_1;
        PlatformPlayer platformPlayer = $this;
        PlaybackState playbackState = (PlaybackState)platformPlayer._state.getValue();
        return platformPlayer.isAnime4KMeasurementCurrent((long)var8_9, (long)var10_8, quality2, pointer) && playbackState.isPlaying() && !playbackState.isBuffering() && playbackState.getError() == null;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Long access$readLongProperty(PlatformPlayer $this, LibMpv mpv, Pointer ctx, String name) {
        void var3_3;
        void var2_2;
        return PlatformPlayer.readLongProperty(mpv, (Pointer)var2_2, (String)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Double access$readDoubleProperty(PlatformPlayer $this, LibMpv mpv, Pointer ctx, String name) {
        void var3_3;
        void var2_2;
        return PlatformPlayer.readDoubleProperty(mpv, (Pointer)var2_2, (String)var3_3);
    }

    public static final /* synthetic */ Anime4KVoPassSummary access$readFreshVoPasses(PlatformPlayer $this, LibMpv mpv, Pointer ctx) {
        Object object;
        Object object2;
        Object object3;
        Object object4 = object3;
        Object object5 = mpv;
        MpvNodeValue.MapValue mapValue = (object5 = LibMpvKt.readNodeProperty((LibMpv)object5, (Pointer)object4, "vo-passes")) instanceof MpvNodeValue.MapValue ? (MpvNodeValue.MapValue)object5 : null;
        if (mapValue == null) {
            return null;
        }
        object5 = mapValue;
        object4 = mapValue.getValues().get("fresh");
        MpvNodeValue.ArrayValue arrayValue = object4 instanceof MpvNodeValue.ArrayValue ? (MpvNodeValue.ArrayValue)object4 : null;
        if (arrayValue == null) {
            return null;
        }
        object5 = arrayValue;
        object3 = object4 = (Iterable)arrayValue.getValues();
        object4 = new ArrayList();
        Object object6 = object3.iterator();
        while (object6.hasNext()) {
            object2 = object3 = object6.next();
            object = (MpvNodeValue)object3;
            MpvNodeValue.MapValue mapValue2 = object instanceof MpvNodeValue.MapValue ? (MpvNodeValue.MapValue)object : null;
            if (mapValue2 == null) continue;
            object = mapValue2;
            object4.add(object);
        }
        object5 = (List)object4;
        object4 = object3 = (Iterable)object5;
        object6 = new ArrayList();
        object3 = object4.iterator();
        while (object3.hasNext()) {
            long l;
            object = object2 = object3.next();
            object4 = (MpvNodeValue.MapValue)object2;
            MpvNodeValue.Integer integer = (object4 = ((MpvNodeValue.MapValue)object4).getValues().get("avg")) instanceof MpvNodeValue.Integer ? (MpvNodeValue.Integer)object4 : null;
            Object object7 = integer != null ? ((l = ((Number)(object = Long.valueOf(integer.getValue()))).longValue()) > 0L ? object : null) : null;
            if (object7 == null) continue;
            object4 = object7;
            object6.add(object4);
        }
        object4 = (List)object6;
        object6 = object3 = (Iterable)object5;
        object3 = new ArrayList();
        object2 = object6.iterator();
        while (object2.hasNext()) {
            Long l;
            long l2;
            Object e = object2.next();
            object = e;
            object = e;
            object = (MpvNodeValue.MapValue)e;
            MpvNodeValue.Integer integer = (object = ((MpvNodeValue.MapValue)object).getValues().get("peak")) instanceof MpvNodeValue.Integer ? (MpvNodeValue.Integer)object : null;
            if ((integer != null ? ((l2 = ((Number)(l = Long.valueOf(integer.getValue()))).longValue()) > 0L ? l : null) : null) == null) continue;
            object6 = object6;
            object3.add(object6);
        }
        object3 = (List)object3;
        if (object4.isEmpty() && object3.isEmpty()) {
            return null;
        }
        object6 = object4;
        int n = object5.size();
        boolean bl = !((Collection)object6).isEmpty();
        Object object8 = bl ? object4 : null;
        Long l = object8 != null ? Long.valueOf(CollectionsKt.sumOfLong((Iterable)((Iterable)object8))) : null;
        object6 = object4 = object3;
        Long l3 = l;
        int n2 = !((Collection)object6).isEmpty() ? 1 : 0;
        Object object9 = n2 != 0 ? object4 : null;
        Long l4 = object9 != null ? Long.valueOf(CollectionsKt.sumOfLong((Iterable)((Iterable)object9))) : null;
        object4 = l3;
        n2 = n;
        return new Anime4KVoPassSummary(n2, (Long)object4, l4);
    }

    public static final /* synthetic */ MutableStateFlow access$get_anime4KMeasuredPerformance$p(PlatformPlayer $this) {
        return $this._anime4KMeasuredPerformance;
    }

    public static final /* synthetic */ MutableStateFlow access$get_warning$p(PlatformPlayer $this) {
        return $this._warning;
    }

    public static final /* synthetic */ void access$setAnime4KAdaptationJob$p(PlatformPlayer $this, Job job2) {
        $this.anime4KAdaptationJob = null;
    }

    public static final /* synthetic */ boolean access$isLinux$p(PlatformPlayer $this) {
        return $this.isLinux;
    }

    public static final /* synthetic */ MutableStateFlow access$getCurrentWid$p(PlatformPlayer $this) {
        return $this.currentWid;
    }

    public static final /* synthetic */ BufferedImage access$getVideoImage$p(PlatformPlayer $this) {
        return $this.videoImage;
    }

    public static final /* synthetic */ AtomicBoolean access$getPaintPending$p(PlatformPlayer $this) {
        return $this.paintPending;
    }

    public static final /* synthetic */ Channel access$getRenderFrameSignal$p(PlatformPlayer $this) {
        return $this.renderFrameSignal;
    }

    public static final /* synthetic */ Job access$getLoadingTimeoutJob$p(PlatformPlayer $this) {
        return $this.loadingTimeoutJob;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DesktopOperatingSystem.values().length];
            try {
                nArray[DesktopOperatingSystem.MACOS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.WINDOWS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.LINUX.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[DesktopOperatingSystem.UNKNOWN.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

