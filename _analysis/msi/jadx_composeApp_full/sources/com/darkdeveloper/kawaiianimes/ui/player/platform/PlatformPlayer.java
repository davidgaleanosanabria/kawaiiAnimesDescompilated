package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.network.StreamingClientProfile;
import com.darkdeveloper.kawaiianimes.data.network.StreamingRequestPolicy;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.Anime4KAdaptivePolicy;
import com.darkdeveloper.kawaiianimes.ui.player.mpv.Anime4KPerformanceEvaluation;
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
import com.darkdeveloper.kawaiianimes.utils.DesktopOperatingSystem;
import com.darkdeveloper.kawaiianimes.utils.DesktopPlatform;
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
import java.awt.event.ComponentListener;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.awt.image.ImageObserver;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.YieldKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000ª\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ\u0010\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(H\u0002J\u0015\u0010h\u001a\u00020\u001b2\u0006\u0010i\u001a\u00020\u000eH\u0000¢\u0006\u0002\bjJ\u001b\u0010\u0089\u0001\u001a\u00020\u00192\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u0018\u0010\u008c\u0001\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(H\u0082@¢\u0006\u0003\u0010\u008d\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u00192\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u001f\u0010\u008f\u0001\u001a\u00020\u001b2\r\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0@H\u0082@¢\u0006\u0003\u0010\u0091\u0001J\u001b\u0010\u0092\u0001\u001a\u00020\u00192\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u0010\u0010\u0093\u0001\u001a\u00020\u001bH\u0082@¢\u0006\u0003\u0010\u0094\u0001J\u0012\u0010\u0095\u0001\u001a\u00020\u001b2\u0007\u0010\u0096\u0001\u001a\u00020lH\u0002J\t\u0010\u0097\u0001\u001a\u00020\u001bH\u0002J\u0012\u0010\u0098\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.H\u0002J\u001b\u0010\u0099\u0001\u001a\u00020\u001b2\u0007\u0010\u009a\u0001\u001a\u00020\u000e2\u0007\u0010\u009b\u0001\u001a\u00020\u000eH\u0002J%\u0010\u009c\u0001\u001a\u00020\u00192\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\b\u0010\u009d\u0001\u001a\u00030\u009e\u0001H\u0002J\u001b\u0010\u009f\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u001c\u0010 \u0001\u001a\u00030\u009e\u00012\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J#\u0010¡\u0001\u001a\u0004\u0018\u00010(2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002¢\u0006\u0003\u0010¢\u0001J,\u0010£\u0001\u001a\u0004\u0018\u00010O2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\u0007\u0010¤\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0003\u0010¥\u0001J\u001b\u0010¦\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u001b\u0010§\u0001\u001a\u00020\u00192\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u001b\u0010¨\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J$\u0010©\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\u0007\u0010ª\u0001\u001a\u000200H\u0002J\u0012\u0010«\u0001\u001a\u00020\u00192\u0007\u0010¬\u0001\u001a\u00020\u0019H\u0002J:\u0010\u00ad\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\u0007\u0010®\u0001\u001a\u00020\u000e2\u0014\u0010¯\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0°\u0001H\u0002J\t\u0010±\u0001\u001a\u00020\u0019H\u0002J\u0011\u0010²\u0001\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(H\u0002JI\u0010³\u0001\u001a\u00020\u001b2\u0007\u0010´\u0001\u001a\u00020\u000e2\u0016\b\u0002\u0010¯\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0°\u00012\t\b\u0002\u0010µ\u0001\u001a\u00020\u00192\t\b\u0002\u0010¶\u0001\u001a\u00020(2\t\b\u0002\u0010·\u0001\u001a\u00020\u0019JL\u0010¸\u0001\u001a\u00020\u001b2\u0007\u0010´\u0001\u001a\u00020\u000e2\u0014\u0010¯\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0°\u00012\u0007\u0010µ\u0001\u001a\u00020\u00192\u0007\u0010¶\u0001\u001a\u00020(2\u0007\u0010·\u0001\u001a\u00020\u00192\u0007\u0010¹\u0001\u001a\u00020\u0019H\u0002J3\u0010º\u0001\u001a\u00020\u001b2\u0007\u0010´\u0001\u001a\u00020\u000e2\u0016\b\u0002\u0010¯\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0°\u00012\t\b\u0002\u0010µ\u0001\u001a\u00020\u0019J7\u0010»\u0001\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(2\u0007\u0010µ\u0001\u001a\u00020\u00192\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\t\b\u0002\u0010¼\u0001\u001a\u00020\u0019H\u0002J7\u0010½\u0001\u001a\u0005\u0018\u0001H¾\u0001\"\u0005\b\u0000\u0010¾\u00012\u001b\u0010¿\u0001\u001a\u0016\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u000200\u0012\u0005\u0012\u0003H¾\u00010À\u0001H\u0082\b¢\u0006\u0003\u0010Á\u0001J\u0007\u0010Â\u0001\u001a\u00020\u001bJ\u0007\u0010Ã\u0001\u001a\u00020\u001bJ\u0007\u0010Ä\u0001\u001a\u00020(J\u0007\u0010Å\u0001\u001a\u00020(J\u0010\u0010Æ\u0001\u001a\u00030Ç\u0001H\u0000¢\u0006\u0003\bÈ\u0001J*\u0010É\u0001\u001a\u00020\u00192\u0007\u0010Ê\u0001\u001a\u00020n2\u0007\u0010Ë\u0001\u001a\u00020p2\u0007\u0010Ì\u0001\u001a\u00020pH\u0000¢\u0006\u0003\bÍ\u0001J\u000f\u0010Î\u0001\u001a\u00020\u0019H\u0000¢\u0006\u0003\bÏ\u0001J\u0010\u0010Ð\u0001\u001a\u00020\u001b2\u0007\u0010Ñ\u0001\u001a\u00020(J\u0010\u0010Ò\u0001\u001a\u00020\u001b2\u0007\u0010Ó\u0001\u001a\u00020UJ\u0010\u0010Ô\u0001\u001a\u00020p2\u0007\u0010Õ\u0001\u001a\u00020pJ\u0007\u0010Ö\u0001\u001a\u00020\u0019J\u0010\u0010×\u0001\u001a\u00020\u001b2\u0007\u0010Ø\u0001\u001a\u00020\u000eJ\t\u0010Ù\u0001\u001a\u00020\u001bH\u0002J\u0012\u0010Ú\u0001\u001a\u00020\u001b2\u0007\u0010Û\u0001\u001a\u00020xH\u0002J?\u0010Ü\u0001\u001a\u00020\u001b2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\u0007\u0010Û\u0001\u001a\u00020x2\u0007\u0010Ý\u0001\u001a\u00020(2\u0007\u0010Þ\u0001\u001a\u00020(2\u0007\u0010ß\u0001\u001a\u00020\u0019H\u0002J-\u0010à\u0001\u001a\u00020\u00192\u0007\u0010Ý\u0001\u001a\u00020(2\u0007\u0010Þ\u0001\u001a\u00020(2\u0007\u0010Û\u0001\u001a\u00020x2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J-\u0010á\u0001\u001a\u00020\u00192\u0007\u0010Ý\u0001\u001a\u00020(2\u0007\u0010Þ\u0001\u001a\u00020(2\u0007\u0010Û\u0001\u001a\u00020x2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J,\u0010â\u0001\u001a\u0004\u0018\u00010(2\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u0002002\u0007\u0010¤\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0003\u0010ã\u0001J\u001e\u0010ä\u0001\u001a\u0005\u0018\u00010å\u00012\u0007\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u008b\u0001\u001a\u000200H\u0002J\u0014\u0010æ\u0001\u001a\u00020\u00192\t\b\u0002\u0010ç\u0001\u001a\u00020\u0019H\u0002J\u0007\u0010è\u0001\u001a\u00020\u001bJ\u0012\u0010é\u0001\u001a\u00020\u001b2\u0007\u0010ê\u0001\u001a\u00020\u0019H\u0002J\u0007\u0010ë\u0001\u001a\u00020\u001bJ\u0007\u0010ì\u0001\u001a\u00020\u001bJ\u000f\u0010í\u0001\u001a\u00020\u001bH\u0000¢\u0006\u0003\bî\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\fR\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010?\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001b0MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020OX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010W\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010XR\u000e\u0010Y\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\\\u001a\u0012\u0012\u0004\u0012\u00020\u000e0]j\b\u0012\u0004\u0012\u00020\u000e`^X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010_\u001a\u0012\u0012\u0004\u0012\u00020\u000e0]j\b\u0012\u0004\u0012\u00020\u000e`^X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010a\u001a\u0004\u0018\u00010bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010e\u001a\u0004\u0018\u00010fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010k\u001a\u0004\u0018\u00010lX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010m\u001a\u0004\u0018\u00010nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020pX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020pX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010s\u001a\u0004\u0018\u00010nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010t\u001a\u0004\u0018\u00010nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010u\u001a\u0004\u0018\u00010nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010v\u001a\u0004\u0018\u00010nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020xX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020xX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010z\u001a\u0004\u0018\u00010pX\u0082\u000e¢\u0006\u0004\n\u0002\u0010{R\u0012\u0010|\u001a\u0004\u0018\u00010pX\u0082\u000e¢\u0006\u0004\n\u0002\u0010{R\u000e\u0010}\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010~\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020pX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0081\u0001\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0085\u0001\u001a\u00030\u0086\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001Ê\u0001\u000e\bð\u0001\u0012\t\bñ\u0001\u0012\u0004\b\u0003\u0010\u0000¨\u0006ï\u0001"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_warning", "", "warning", "getWarning$KawaiiAnimesKMP_composeApp", "_effectiveAnime4KQuality", "effectiveAnime4KQuality", "getEffectiveAnime4KQuality$KawaiiAnimesKMP_composeApp", "_anime4KMeasuredPerformance", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/Anime4KMeasuredPerformance;", "anime4KMeasuredPerformance", "getAnime4KMeasuredPerformance$KawaiiAnimesKMP_composeApp", "nativePlaybackDisabledForTests", "", "disableNativePlaybackForTests", "", "disableNativePlaybackForTests$KawaiiAnimesKMP_composeApp", "scope", "Lkotlinx/coroutines/CoroutineScope;", "lifecycleLock", "eventWaitLock", "playbackGeneration", "Ljava/util/concurrent/atomic/AtomicLong;", "prepareJob", "Lkotlinx/coroutines/Job;", "swapJob", "isPlaybackGenerationCurrent", "generation", "", "isMac", "isWindows", "isLinux", "useWidEmbedding", "lib", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;", "mpvHandle", "Lcom/sun/jna/Pointer;", "renderContext", "glContext", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GlContextBridge;", "glCallbackRef", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/GetProcAddressCallback;", "eventJob", "renderJob", "glExecutor", "Ljava/util/concurrent/ExecutorService;", "isInitialized", "renderActive", "pendingSeekMs", "updateCallbackRef", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/MpvRenderUpdateCallback;", "renderFrameSignal", "Lkotlinx/coroutines/channels/Channel;", "pendingRestoreSeekMs", "activeRestoreTargetMs", "playbackPhase", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopPlaybackPhase;", "pausedForCache", "seekingInProgress", "restoreSeekEventReceived", "restoreUsedPreviousKeyframe", "loadingTimeoutJob", "hlsProxy", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy;", "mpvReady", "Lkotlinx/coroutines/CompletableDeferred;", "currentCacheDurationSec", "", "lastPositionStatePublishNs", "lastLoggedPlaybackBackend", "recommendedDriverWarningShown", "Ljava/util/concurrent/atomic/AtomicBoolean;", "requestedPlaybackSpeed", "", "diagnosticPresentationMode", "diagnosticPresentationAccelerated", "Ljava/lang/Boolean;", "diagnosticPresentationInfo", "diagnosticDecoderBackend", "configuredHwdec", "discoveredLinuxVulkanDevices", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "attemptedLinuxVulkanDevices", "selectedLinuxVulkanDevice", "linuxPlaybackRouteOverride", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/LinuxGpuPlaybackRoute;", "linuxGpuFallbackInProgress", "linuxGpuFallbackJob", "activePlaybackRequest", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopPlaybackRequest;", "currentWid", "recordDiagnosticSnapshot", "reason", "recordDiagnosticSnapshot$KawaiiAnimesKMP_composeApp", "videoImage", "Ljava/awt/image/BufferedImage;", "pixelBufMem", "Lcom/sun/jna/Memory;", "lastBufW", "", "lastBufH", "paintPending", "renderParamsMem", "sizeDataMem", "fmtStrMem", "strideDataMem", "currentQuality", "Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/Anime4KShaderManager$Quality;", "requestedAnime4KQuality", "currentVideoHeight", "Ljava/lang/Integer;", "appliedAnime4KSourceHeight", "anime4KAdaptationGeneration", "anime4KAdaptationJob", "anime4KPausedForWarmup", "currentVolume", "isMuted", "glFboData", "glFlipData", "glRenderParams", "videoPanel", "Ljava/awt/Component;", "getVideoPanel", "()Ljava/awt/Component;", "attachMacPresentation", "mpv", "ctx", "ensureInitialized", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createGlRenderContext", "renderLoopGl", "frameSignal", "(Lkotlinx/coroutines/channels/Channel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSwRenderContext", "renderLoopSw", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishVideoFrame", "image", "requestVideoRepaint", "destroyFallbackRenderer", "captureLinuxVulkanDevice", "messagePrefix", "message", "scheduleLinuxGpuFallback", "backend", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopPlaybackBackend;", "eventLoop", "logPlaybackBackend", "readPositionMs", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;Lcom/sun/jna/Pointer;)Ljava/lang/Long;", "readDoubleProperty", "name", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;Lcom/sun/jna/Pointer;Ljava/lang/String;)Ljava/lang/Double;", "destroyNativeSession", "isNativePlaying", "handlePlaybackEof", "handlePropertyChange", "propPtr", "isRebufferingOnline", "playbackRequested", "applyNetworkHeaders", "streamUrl", "headers", "", "hasFailedHlsSource", "installProxyFailureHandler", "prepare", "url", "isOffline", "startPositionMs", "bypassCache", "prepareInternal", "resetLinuxGpuRoutes", "swapUrl", "armLoadingTimeout", "offlineRestore", "withNativePlayer", "T", "block", "Lkotlin/Function2;", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "play", "pause", "snapshotPositionMs", "snapshotDurationMs", "desktopMediaDiagnostics", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopMediaDiagnostics;", "desktopMediaDiagnostics$KawaiiAnimesKMP_composeApp", "updateLinuxBitmapOverlay", "pixels", "width", "height", "updateLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp", "clearLinuxBitmapOverlay", "clearLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp", "seekTo", "positionMs", "setPlaybackSpeed", "speed", "changeVolumeBy", "delta", "toggleMute", "setAnime4KQuality", "qualityKey", "applyRequestedAnime4KForLoadedVideo", "applyAnime4KQuality", "quality", "startAnime4KPerformanceMeasurement", "adaptationToken", "playbackToken", "resumeAfterWarmup", "isAnime4KMeasurementCurrent", "isAnime4KPlaybackHealthy", "readLongProperty", "(Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/LibMpv;Lcom/sun/jna/Pointer;Ljava/lang/String;)Ljava/lang/Long;", "readFreshVoPasses", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/Anime4KVoPassSummary;", "cancelAnime4KPerformanceMeasurement", "resumePlayback", "stop", "stopInternal", "cancelGpuFallback", "release", "clearError", "clearWarning", "clearWarning$KawaiiAnimesKMP_composeApp", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nPlatformPlayer.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformPlayer.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2613:1\n2081#1,6:2694\n2081#1,6:2700\n2081#1,6:2706\n2081#1,6:2712\n2081#1,6:2730\n2081#1,6:2736\n2081#1,6:2742\n1#2:2614\n1#2:2778\n1#2:2792\n1#2:2806\n102#3,2:2615\n104#3:2626\n164#3,2:2627\n166#3:2638\n164#3,2:2639\n166#3:2650\n102#3,2:2651\n104#3:2662\n164#3,2:2665\n166#3:2676\n71#3,2:2682\n73#3:2693\n133#3,2:2718\n135#3:2729\n164#3,2:2748\n166#3:2759\n71#3,2:2809\n73#3:2820\n31#4,9:2617\n31#4,9:2629\n31#4,9:2641\n31#4,9:2653\n31#4,9:2667\n31#4,9:2684\n31#4,9:2720\n31#4,9:2750\n31#4,9:2811\n221#5,2:2663\n221#5,2:2677\n3076#6,3:2679\n1745#6:2760\n1820#6,3:2761\n1945#6,3:2764\n1801#6,10:2767\n2199#6:2777\n2200#6:2779\n1811#6:2780\n1801#6,10:2781\n2199#6:2791\n2200#6:2793\n1811#6:2794\n1801#6,10:2795\n2199#6:2805\n2200#6:2807\n1811#6:2808\n*S KotlinDebug\n*F\n+ 1 PlatformPlayer.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer\n*L\n2089#1:2694,6\n2093#1:2700,6\n2105#1:2706,6\n2108#1:2712,6\n2196#1:2730,6\n2202#1:2736,6\n2215#1:2742,6\n2460#1:2778\n2461#1:2792\n2464#1:2806\n517#1:2615,2\n517#1:2626\n529#1:2627,2\n529#1:2638\n548#1:2639,2\n548#1:2650\n605#1:2651,2\n605#1:2662\n721#1:2665,2\n721#1:2676\n1830#1:2682,2\n1830#1:2693\n2152#1:2718,2\n2152#1:2729\n2261#1:2748,2\n2261#1:2759\n2564#1:2809,2\n2564#1:2820\n517#1:2617,9\n529#1:2629,9\n548#1:2641,9\n605#1:2653,9\n721#1:2667,9\n1830#1:2684,9\n2152#1:2720,9\n2261#1:2750,9\n2564#1:2811,9\n700#1:2663,2\n1697#1:2677,2\n1707#1:2679,3\n2286#1:2760\n2286#1:2761,3\n2289#1:2764,3\n2460#1:2767,10\n2460#1:2777\n2460#1:2779\n2460#1:2780\n2461#1:2781,10\n2461#1:2791\n2461#1:2793\n2461#1:2794\n2464#1:2795,10\n2464#1:2805\n2464#1:2807\n2464#1:2808\n*E\n"})
public final class PlatformPlayer {
    private volatile boolean nativePlaybackDisabledForTests;
    private volatile Job prepareJob;
    private volatile Job swapJob;
    private final boolean isMac;
    private final boolean isWindows;
    private final boolean isLinux;
    private final boolean useWidEmbedding;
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
    private long pendingSeekMs;
    private MpvRenderUpdateCallback updateCallbackRef;
    private volatile Channel<Unit> renderFrameSignal;
    private volatile long pendingRestoreSeekMs;
    private volatile long activeRestoreTargetMs;
    private volatile DesktopPlaybackPhase playbackPhase;
    private volatile boolean pausedForCache;
    private volatile boolean seekingInProgress;
    private volatile boolean restoreSeekEventReceived;
    private volatile boolean restoreUsedPreviousKeyframe;
    private Job loadingTimeoutJob;
    private final DesktopHlsProxy hlsProxy;
    private CompletableDeferred<Unit> mpvReady;
    private volatile double currentCacheDurationSec;
    private volatile long lastPositionStatePublishNs;
    private String lastLoggedPlaybackBackend;
    private final AtomicBoolean recommendedDriverWarningShown;
    private volatile float requestedPlaybackSpeed;
    private volatile String diagnosticPresentationMode;
    private volatile Boolean diagnosticPresentationAccelerated;
    private volatile String diagnosticPresentationInfo;
    private volatile String diagnosticDecoderBackend;
    private volatile String configuredHwdec;
    private final LinkedHashSet<String> discoveredLinuxVulkanDevices;
    private final LinkedHashSet<String> attemptedLinuxVulkanDevices;
    private volatile String selectedLinuxVulkanDevice;
    private volatile LinuxGpuPlaybackRoute linuxPlaybackRouteOverride;
    private final AtomicBoolean linuxGpuFallbackInProgress;
    private volatile Job linuxGpuFallbackJob;
    private volatile DesktopPlaybackRequest activePlaybackRequest;
    private MutableStateFlow<String> currentWid;
    private volatile BufferedImage videoImage;
    private Memory pixelBufMem;
    private int lastBufW;
    private int lastBufH;
    private final AtomicBoolean paintPending;
    private Memory renderParamsMem;
    private Memory sizeDataMem;
    private Memory fmtStrMem;
    private Memory strideDataMem;
    private volatile Anime4KShaderManager.Quality currentQuality;
    private volatile Anime4KShaderManager.Quality requestedAnime4KQuality;
    private volatile Integer currentVideoHeight;
    private volatile Integer appliedAnime4KSourceHeight;
    private final AtomicLong anime4KAdaptationGeneration;
    private volatile Job anime4KAdaptationJob;
    private volatile boolean anime4KPausedForWarmup;
    private int currentVolume;
    private boolean isMuted;
    private final Memory glFboData;
    private final Memory glFlipData;
    private final Memory glRenderParams;
    private final Component videoPanel;

    @JvmField
    public static final int $stable = 8;
    private final Logger log = Logger.Companion.withTag("PlatformPlayer.Desktop");
    private final MutableStateFlow<PlaybackState> _state = StateFlowKt.MutableStateFlow(new PlaybackState(false, false, false, 0, 0, 0, null, false, 255));
    private final StateFlow<PlaybackState> state = FlowKt.asStateFlow(this._state);
    private final MutableStateFlow<String> _warning = StateFlowKt.MutableStateFlow((Object) null);
    private final StateFlow<String> warning = FlowKt.asStateFlow(this._warning);
    private final MutableStateFlow<String> _effectiveAnime4KQuality = StateFlowKt.MutableStateFlow("OFF");
    private final StateFlow<String> effectiveAnime4KQuality = FlowKt.asStateFlow(this._effectiveAnime4KQuality);
    private final MutableStateFlow<Anime4KMeasuredPerformance> _anime4KMeasuredPerformance = StateFlowKt.MutableStateFlow((Object) null);
    private final StateFlow<Anime4KMeasuredPerformance> anime4KMeasuredPerformance = FlowKt.asStateFlow(this._anime4KMeasuredPerformance);
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
    private final Object lifecycleLock = new Object();
    private final Object eventWaitLock = new Object();
    private final AtomicLong playbackGeneration = new AtomicLong(0);

    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DesktopOperatingSystem.values().length];
            try {
                iArr[DesktopOperatingSystem.MACOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DesktopOperatingSystem.WINDOWS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DesktopOperatingSystem.LINUX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DesktopOperatingSystem.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$ensureInitialized$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$ensureInitialized$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {496}, nl = {498}, i = {0}, s = {"J$0"}, n = {"generation"}, m = "ensureInitialized", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer", v = 2)
    static final class C04021 extends ContinuationImpl {
        long J$0;
        /* synthetic */ Object result;
        int label;

        C04021(Continuation<? super C04021> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return PlatformPlayer.this.ensureInitialized(0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$renderLoopGl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$renderLoopGl$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {879}, nl = {881}, i = {0, 0, 0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0"}, n = {"frameSignal", "mpv", "rc", "cgl", "hasPendingPbo", "renderImage", "usePbo", "iteration"}, m = "renderLoopGl", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer", v = 2)
    static final class C04031 extends ContinuationImpl {
        Channel L$0$5f790d9c;
        LibMpv L$1$5f790d9c;
        Pointer L$2$5f790d9c;
        GlContextBridge L$3$5f790d9c;
        Ref.BooleanRef L$4$5f790d9c;
        Object L$5;
        boolean Z$0;
        int I$0;
        /* synthetic */ Object result;
        int label;

        C04031(Continuation<? super C04031> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return PlatformPlayer.this.renderLoopGl(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$renderLoopSw$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$renderLoopSw$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {1010}, nl = {1011}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "I$0"}, n = {"mpv", "rc", "renderImage", "iteration"}, m = "renderLoopSw", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer", v = 2)
    static final class C04041 extends ContinuationImpl {
        LibMpv L$0$5f790d9c;
        Pointer L$1$5f790d9c;
        Object L$2;
        int I$0;
        /* synthetic */ Object result;
        int label;

        C04041(Continuation<? super C04041> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return PlatformPlayer.access$renderLoopSw(PlatformPlayer.this, (Continuation) this);
        }
    }

    public PlatformPlayer() {
        Component component;
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        this.isMac = DesktopPlatform.isMacOS();
        DesktopPlatform desktopPlatform2 = DesktopPlatform.INSTANCE;
        this.isWindows = DesktopPlatform.isWindows();
        DesktopPlatform desktopPlatform3 = DesktopPlatform.INSTANCE;
        this.isLinux = DesktopPlatform.getOperatingSystem() == DesktopOperatingSystem.LINUX;
        this.useWidEmbedding = !this.isMac;
        this.pendingSeekMs = -1L;
        this.pendingRestoreSeekMs = -1L;
        this.activeRestoreTargetMs = -1L;
        this.playbackPhase = DesktopPlaybackPhase.IDLE;
        this.hlsProxy = new DesktopHlsProxy();
        this.mpvReady = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
        this.recommendedDriverWarningShown = new AtomicBoolean(false);
        this.requestedPlaybackSpeed = 1.0f;
        this.diagnosticPresentationMode = "uninitialized";
        this.diagnosticPresentationInfo = "unavailable";
        this.diagnosticDecoderBackend = "unknown";
        this.configuredHwdec = "unknown";
        this.discoveredLinuxVulkanDevices = new LinkedHashSet<>();
        this.attemptedLinuxVulkanDevices = new LinkedHashSet<>();
        this.linuxGpuFallbackInProgress = new AtomicBoolean(false);
        this.currentWid = StateFlowKt.MutableStateFlow((Object) null);
        this.paintPending = new AtomicBoolean(false);
        this.currentQuality = Anime4KShaderManager.Quality.OFF;
        this.requestedAnime4KQuality = Anime4KShaderManager.Quality.OFF;
        this.anime4KAdaptationGeneration = new AtomicLong(0L);
        this.currentVolume = 100;
        Memory it = new Memory(16L);
        it.setInt(12L, 0);
        this.glFboData = it;
        Memory it2 = new Memory(4L);
        it2.setInt(0L, 0);
        this.glFlipData = it2;
        this.glRenderParams = new Memory(48L);
        if (this.useWidEmbedding) {
            component = (Component) new Canvas() { // from class: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$videoPanel$1
                {
                    setBackground(Color.BLACK);
                    setEnabled(true);
                    setFocusable(this.this$0.isLinux);
                    setIgnoreRepaint(true);
                }

                public final Dimension getPreferredSize() {
                    return new Dimension(RangesKt.coerceAtLeast(getWidth(), 1), RangesKt.coerceAtLeast(getHeight(), 1));
                }

                public final void paint(Graphics g) {
                    Intrinsics.checkNotNullParameter(g, "g");
                    g.setColor(Color.BLACK);
                    g.fillRect(0, 0, getWidth(), getHeight());
                }

                public final void update(Graphics g) {
                    Intrinsics.checkNotNullParameter(g, "g");
                    paint(g);
                }

                public final void addNotify() {
                    super.addNotify();
                    if (this.this$0.isLinux) {
                        setIgnoreRepaint(false);
                        Graphics graphics = getGraphics();
                        if (graphics != null) {
                            try {
                                paint(graphics);
                                graphics.dispose();
                            } catch (Throwable th) {
                                graphics.dispose();
                                throw th;
                            }
                        }
                        Toolkit.getDefaultToolkit().sync();
                        setIgnoreRepaint(true);
                    }
                    String id = String.valueOf(Native.getComponentID((Component) this));
                    String str = "[MPV-WID] AWT Canvas attached; native id=" + id;
                    PrintStream printStream = System.out;
                    this.this$0.currentWid.setValue(id);
                }

                public final void removeNotify() {
                    this.this$0.currentWid.setValue((Object) null);
                    super.removeNotify();
                }
            };
        } else {
            component = new JPanel() { // from class: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$videoPanel$2
                {
                    setBackground(Color.BLACK);
                    setOpaque(true);
                    setDoubleBuffered(true);
                    addComponentListener((ComponentListener) new ComponentAdapter() { // from class: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$videoPanel$2.1
                        public final void componentResized(ComponentEvent event) {
                            Intrinsics.checkNotNullParameter(event, "event");
                            Channel channel = $receiver.renderFrameSignal;
                            if (channel != null) {
                                ChannelResult.box-impl(channel.trySend-JP2dKIU(Unit.INSTANCE));
                            }
                        }
                    });
                }

                public final Dimension getPreferredSize() {
                    return new Dimension(RangesKt.coerceAtLeast(getWidth(), 1), RangesKt.coerceAtLeast(getHeight(), 1));
                }

                protected final void paintComponent(Graphics g) {
                    Intrinsics.checkNotNullParameter(g, "g");
                    super.paintComponent(g);
                    try {
                        Image image = this.this$0.videoImage;
                        if (image == null) {
                            return;
                        }
                        if (image.getWidth() == getWidth() && image.getHeight() == getHeight()) {
                            g.drawImage(image, 0, 0, (ImageObserver) null);
                        } else {
                            Graphics2D g2 = (Graphics2D) g;
                            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                            double scale = Math.min(((double) getWidth()) / ((double) image.getWidth()), ((double) getHeight()) / ((double) image.getHeight()));
                            int drawWidth = (int) (((double) image.getWidth()) * scale);
                            int drawHeight = (int) (((double) image.getHeight()) * scale);
                            g2.drawImage(image, (getWidth() - drawWidth) / 2, (getHeight() - drawHeight) / 2, drawWidth, drawHeight, (ImageObserver) null);
                        }
                    } finally {
                        this.this$0.paintPending.set(false);
                    }
                }
            };
        }
        this.videoPanel = component;
    }

    public static final /* synthetic */ Long access$readLongProperty(PlatformPlayer $this, LibMpv mpv, Pointer ctx, String name) {
        return readLongProperty(mpv, ctx, name);
    }

    public static final /* synthetic */ Double access$readDoubleProperty(PlatformPlayer $this, LibMpv mpv, Pointer ctx, String name) {
        return readDoubleProperty(mpv, ctx, name);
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
            throw new IllegalStateException("El backend nativo ya fue inicializado".toString());
        }
        this.nativePlaybackDisabledForTests = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isPlaybackGenerationCurrent(long generation) {
        return this.playbackGeneration.get() == generation;
    }

    public final void recordDiagnosticSnapshot$KawaiiAnimesKMP_composeApp(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        synchronized (this.lifecycleLock) {
            LibMpv mpv = this.lib;
            Pointer ctx = this.mpvHandle;
            if (mpv == null || ctx == null) {
                String str = "[MPV-QA] event=" + reason + " player=inactive";
            } else {
                Object positionMs = readPositionMs(mpv, ctx);
                Object droppedFrames = readLongProperty(mpv, ctx, "frame-drop-count");
                Object obj = positionMs;
                if (obj == null) {
                    obj = "unknown";
                }
                Object obj2 = droppedFrames;
                if (obj2 == null) {
                    obj2 = "unknown";
                }
                String str2 = "[MPV-QA] event=" + reason + " position-ms=" + obj + " frame-drop-count=" + obj2;
            }
        }
        PrintStream printStream = System.out;
    }

    public final Component getVideoPanel() {
        return this.videoPanel;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:16:0x0044 A[Catch: Exception -> 0x024e, TryCatch #0 {Exception -> 0x024e, blocks: (B:12:0x0023, B:14:0x0033, B:17:0x004c, B:18:0x005b, B:19:0x0078, B:24:0x00a7, B:27:0x00b6, B:31:0x0108, B:33:0x01b2, B:34:0x01bd, B:20:0x0085, B:21:0x0092, B:22:0x009f, B:23:0x00a6, B:16:0x0044), top: B:58:0x0023 }] */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, java.lang.Exception] */
    private final boolean attachMacPresentation(LibMpv mpv, Pointer ctx) throws NoWhenBranchMatchedException {
        boolean z;
        boolean z2;
        GlxContext glxContext;
        boolean z3;
        boolean z4;
        if (this.renderContext != null) {
            return true;
        }
        String property = System.getProperty("kawaii.mpv.mac.renderer");
        if (property == null) {
            property = "";
        }
        ?? AreEqual = Intrinsics.areEqual(property, "software");
        if (AreEqual != 0) {
            z2 = false;
        } else {
            try {
                if (this.glExecutor != null) {
                    ExecutorService executorService = this.glExecutor;
                    Intrinsics.checkNotNull(executorService);
                    if (executorService.isShutdown()) {
                        this.glExecutor = Executors.newSingleThreadExecutor();
                    }
                } else {
                    this.glExecutor = Executors.newSingleThreadExecutor();
                }
                DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
                switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.getOperatingSystem().ordinal()]) {
                    case 1:
                        glxContext = new CglContext();
                        break;
                    case 2:
                        glxContext = new WglContext();
                        break;
                    case 3:
                    case 4:
                        glxContext = new GlxContext();
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                GlContextBridge glContextBridge = glxContext;
                if (glxContext.init()) {
                    glContextBridge.makeCurrent();
                    Pointer memory = new Memory(16L);
                    GetProcAddressCallback getProcAddress = glContextBridge.getGetProcAddress();
                    memory.setPointer(0L, CallbackReference.getFunctionPointer(getProcAddress));
                    memory.setPointer(8L, (Pointer) null);
                    Pointer memory2 = new Memory(4L);
                    memory2.setInt(0L, this.isMac ? 1 : 0);
                    Memory memory3 = new Memory(64L);
                    Pointer memory4 = new Memory(7L);
                    memory4.setString(0L, "opengl");
                    memory3.setInt(0L, 1);
                    memory3.setPointer(8L, memory4);
                    memory3.setInt(16L, 2);
                    memory3.setPointer(24L, memory);
                    memory3.setInt(32L, 10);
                    memory3.setPointer(40L, memory2);
                    memory3.setInt(48L, 0);
                    memory3.setPointer(56L, (Pointer) null);
                    PointerByReference pointerByReference = new PointerByReference();
                    int iMpv_render_context_create = mpv.mpv_render_context_create(pointerByReference, ctx, (Pointer) memory3);
                    glContextBridge.detachCurrent();
                    String str = "[MPV-GL] mpv_render_context_create result: " + iMpv_render_context_create;
                    PrintStream printStream = System.out;
                    if (iMpv_render_context_create < 0) {
                        glContextBridge.destroy();
                        z3 = false;
                    } else {
                        this.renderContext = pointerByReference.getValue();
                        this.glContext = glContextBridge;
                        PrintStream printStream2 = System.out;
                        this.glCallbackRef = getProcAddress;
                        Channel<Unit> channelChannel$default = ChannelKt.Channel$default(-1, (BufferOverflow) null, (Function1) null, 6, (Object) null);
                        this.renderFrameSignal = channelChannel$default;
                        PlatformPlayer$createGlRenderContext$updateCb$1 platformPlayer$createGlRenderContext$updateCb$1 = new PlatformPlayer$createGlRenderContext$updateCb$1(channelChannel$default);
                        this.updateCallbackRef = platformPlayer$createGlRenderContext$updateCb$1;
                        Pointer value = pointerByReference.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        mpv.mpv_render_context_set_update_callback(value, platformPlayer$createGlRenderContext$updateCb$1, null);
                        this.renderActive = true;
                        CoroutineScope coroutineScope = this.scope;
                        ExecutorService executorService2 = this.glExecutor;
                        Intrinsics.checkNotNull(executorService2);
                        this.renderJob = BuildersKt.launch$default(coroutineScope, ExecutorsKt.from(executorService2), (CoroutineStart) null, new C04001(channelChannel$default, null), 2, (Object) null);
                        z3 = true;
                    }
                } else {
                    z3 = false;
                }
                z = z3;
            } catch (Exception e) {
                String str2 = "[MPV-MAC] OpenGL readback init failed: " + AreEqual.getMessage();
                PrintStream printStream3 = System.out;
                z = false;
            }
            z2 = z;
        }
        boolean useGl = z2;
        if (!z2) {
            Memory memory5 = new Memory(32L);
            Pointer memory6 = new Memory(3L);
            memory6.setString(0L, "sw");
            memory5.setInt(0L, 1);
            memory5.setPointer(8L, memory6);
            memory5.setInt(16L, 0);
            memory5.setPointer(24L, (Pointer) null);
            PointerByReference pointerByReference2 = new PointerByReference();
            int iMpv_render_context_create2 = mpv.mpv_render_context_create(pointerByReference2, ctx, (Pointer) memory5);
            String str3 = "[MPV-SW] mpv_render_context_create result: " + iMpv_render_context_create2;
            PrintStream printStream4 = System.out;
            if (iMpv_render_context_create2 < 0) {
                z4 = false;
            } else {
                this.renderContext = pointerByReference2.getValue();
                this.renderParamsMem = new Memory(80L);
                this.sizeDataMem = new Memory(8L);
                Memory memory7 = new Memory(5L);
                memory7.setString(0L, "bgr0");
                this.fmtStrMem = memory7;
                this.strideDataMem = new Memory(8L);
                this.renderActive = true;
                this.renderJob = BuildersKt.launch$default(this.scope, Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass2(null), 2, (Object) null);
                z4 = true;
            }
            if (!z4) {
                return false;
            }
        }
        this.diagnosticPresentationMode = useGl ? "cpu-readback-opengl" : "cpu-readback-software";
        this.diagnosticPresentationAccelerated = Boolean.FALSE;
        this.diagnosticPresentationInfo = useGl ? "OpenGL FBO -> PBO/readback -> BufferedImage -> JPanel" : "libmpv software render -> BufferedImage -> JPanel";
        String str4 = "[MPV-MAC] Stable CPU-copy presentation: " + this.diagnosticPresentationInfo;
        PrintStream printStream5 = System.out;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:102:0x02af A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02b7 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0306  */
    /* JADX WARN: Code duplicated, block: B:119:0x0349 A[PHI: r0 r1 r2 r3
  0x0349: PHI (r0v315 java.lang.String) = (r0v314 java.lang.String), (r0v314 java.lang.String), (r0v322 java.lang.String) binds: [B:113:0x031b, B:115:0x0322, B:117:0x0345] A[DONT_GENERATE, DONT_INLINE]
  0x0349: PHI (r1v129 int) = (r1v128 int), (r1v128 int), (r1v132 int) binds: [B:113:0x031b, B:115:0x0322, B:117:0x0345] A[DONT_GENERATE, DONT_INLINE]
  0x0349: PHI (r2v74 java.lang.String) = (r2v73 java.lang.String), (r2v73 java.lang.String), (r2v76 java.lang.String) binds: [B:113:0x031b, B:115:0x0322, B:117:0x0345] A[DONT_GENERATE, DONT_INLINE]
  0x0349: PHI (r3v56 int) = (r3v55 int), (r3v55 int), (r3v58 int) binds: [B:113:0x031b, B:115:0x0322, B:117:0x0345] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:121:0x035c A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0372 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:125:0x03a5 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:128:0x03e8 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:130:0x043b A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:132:0x045c A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:134:0x046f A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:138:0x048a A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0498 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:141:0x04b3 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:143:0x04ba A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:144:0x050f A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0516 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0547 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0564  */
    /* JADX WARN: Code duplicated, block: B:151:0x0569  */
    /* JADX WARN: Code duplicated, block: B:152:0x056d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0576  */
    /* JADX WARN: Code duplicated, block: B:157:0x057c A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0582  */
    /* JADX WARN: Code duplicated, block: B:161:0x0589 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0590  */
    /* JADX WARN: Code duplicated, block: B:164:0x0595 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:166:0x059c A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:167:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:174:0x05e4 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:176:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:177:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:179:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:180:0x0602  */
    /* JADX WARN: Code duplicated, block: B:183:0x0608  */
    /* JADX WARN: Code duplicated, block: B:184:0x060c  */
    /* JADX WARN: Code duplicated, block: B:186:0x0612 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0618  */
    /* JADX WARN: Code duplicated, block: B:190:0x061f A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:193:0x062b A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:198:0x0656  */
    /* JADX WARN: Code duplicated, block: B:202:0x0666  */
    /* JADX WARN: Code duplicated, block: B:203:0x066b  */
    /* JADX WARN: Code duplicated, block: B:206:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:207:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:209:0x06d1 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:211:0x06db A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0743 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:216:0x0778  */
    /* JADX WARN: Code duplicated, block: B:217:0x077c  */
    /* JADX WARN: Code duplicated, block: B:221:0x0795 A[LOOP:0: B:212:0x0739->B:221:0x0795, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:224:0x07ec A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:226:0x0818 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0836 A[Catch: all -> 0x0999, TRY_ENTER, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:233:0x0871  */
    /* JADX WARN: Code duplicated, block: B:234:0x0876  */
    /* JADX WARN: Code duplicated, block: B:237:0x088f A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:239:0x0898 A[Catch: all -> 0x0999, TRY_LEAVE, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:243:0x08ae A[Catch: all -> 0x0999, TRY_ENTER, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:245:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:246:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:256:0x097b  */
    /* JADX WARN: Code duplicated, block: B:257:0x0980  */
    /* JADX WARN: Code duplicated, block: B:269:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x0780 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c3 A[Catch: all -> 0x0999, TRY_LEAVE, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd A[Catch: all -> 0x0999, TRY_ENTER, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d4 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00db A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4 A[Catch: all -> 0x0999, TRY_LEAVE, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ee A[Catch: all -> 0x0999, TRY_ENTER, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8 A[Catch: all -> 0x0999, TRY_LEAVE, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0102 A[Catch: all -> 0x0999, TRY_ENTER, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0116 A[Catch: all -> 0x0999, TRY_ENTER, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:59:0x011d A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0158  */
    /* JADX WARN: Code duplicated, block: B:63:0x015e  */
    /* JADX WARN: Code duplicated, block: B:67:0x017a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0181 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0192 A[PHI: r0
  0x0192: PHI (r0v425 java.lang.String) = (r0v424 java.lang.String), (r0v431 java.lang.String) binds: [B:69:0x017e, B:71:0x018e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x019b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b2 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0201  */
    /* JADX WARN: Code duplicated, block: B:87:0x021c A[Catch: all -> 0x0999, TRY_ENTER, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0237 A[Catch: all -> 0x0999, TRY_LEAVE, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:93:0x026b A[Catch: all -> 0x0999, TRY_ENTER, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:95:0x027d A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0290 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:98:0x02a2 A[Catch: all -> 0x0999, TryCatch #0 {, blocks: (B:29:0x00bb, B:31:0x00c3, B:35:0x00cd, B:37:0x00d4, B:39:0x00db, B:41:0x00e4, B:45:0x00ee, B:47:0x00f8, B:51:0x0102, B:53:0x010d, B:57:0x0116, B:59:0x011d, B:64:0x0160, B:65:0x0166, B:70:0x0181, B:77:0x019d, B:78:0x01a7, B:80:0x01b2, B:83:0x0203, B:87:0x021c, B:89:0x0237, B:93:0x026b, B:95:0x027d, B:97:0x0290, B:122:0x036b, B:124:0x0372, B:126:0x03b1, B:128:0x03e8, B:130:0x043b, B:131:0x0447, B:136:0x047f, B:138:0x048a, B:140:0x0498, B:148:0x055a, B:157:0x057c, B:161:0x0589, B:164:0x0595, B:166:0x059c, B:168:0x05a8, B:170:0x05d2, B:172:0x05d9, B:174:0x05e4, B:193:0x062b, B:186:0x0612, B:190:0x061f, B:194:0x0646, B:196:0x064d, B:204:0x066d, B:209:0x06d1, B:210:0x06da, B:211:0x06db, B:212:0x0739, B:214:0x0743, B:219:0x0780, B:220:0x0794, B:222:0x0798, B:224:0x07ec, B:226:0x0818, B:227:0x0820, B:231:0x0836, B:235:0x0878, B:237:0x088f, B:239:0x0898, B:248:0x08ce, B:258:0x0982, B:251:0x0968, B:254:0x0974, B:243:0x08ae, B:247:0x08bd, B:141:0x04b3, B:143:0x04ba, B:144:0x050f, B:146:0x0516, B:147:0x0547, B:125:0x03a5, B:98:0x02a2, B:102:0x02af, B:106:0x02be, B:108:0x02e6, B:110:0x02ed, B:112:0x0308, B:114:0x031e, B:116:0x0325, B:120:0x034b, B:105:0x02b7, B:121:0x035c, B:132:0x045c, B:134:0x046f, B:135:0x047b), top: B:269:0x00bb }] */
    public final Object ensureInitialized(long generation, Continuation<? super Boolean> continuation) {
        C04021 c04021;
        Object objFirst;
        String str;
        String windowId;
        LibMpv mpv;
        Pointer ctx;
        LinuxGpuPlaybackRoute linuxRoute;
        String it;
        String preferredHardwareDecoder;
        boolean z;
        boolean allowSoftwareFallback;
        String str2;
        boolean z2;
        int err;
        String str3;
        String str4;
        String str5;
        BaseLogger this_$iv$iv;
        String name;
        int result;
        boolean z3;
        String property;
        String preferredVaapiDevice;
        String vaapiDevice;
        boolean z4;
        String str6;
        String str7;
        Set of;
        LinuxGpuRenderer preferredGpuRenderer;
        Integer numBoxInt;
        String str8;
        String deviceName;
        String deviceName2;
        int passthroughResult;
        int focusResult;
        int titleResult;
        BaseLogger this_$iv$iv2;
        String lastLoadFailureMessage;
        String libvaDriver;
        String libvaDriversPath;
        BaseLogger this_$iv$iv3;
        String str9;
        String str10;
        String str11;
        String str12;
        boolean zAttachMacPresentation;
        LibMpv activeMpv;
        Pointer activeCtx;
        if (continuation instanceof C04021) {
            C04021 c04022 = (C04021) continuation;
            c04021 = c04022;
            if ((c04022.label & Integer.MIN_VALUE) != 0) {
                c04021.label -= Integer.MIN_VALUE;
            } else {
                c04021 = new C04021(continuation);
            }
        } else {
            c04021 = new C04021(continuation);
        }
        Object $result = c04021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04021.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.isInitialized && (!this.isMac || this.renderContext != null)) {
                    return Boxing.boxBoolean(true);
                }
                if (this.useWidEmbedding) {
                    Flow flowFilterNotNull = FlowKt.filterNotNull(this.currentWid);
                    C04021 c04023 = c04021;
                    c04023.J$0 = generation;
                    c04021.label = 1;
                    objFirst = FlowKt.first(flowFilterNotNull, c04023);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = (String) objFirst;
                } else {
                    str = null;
                }
                windowId = str;
                synchronized (this.lifecycleLock) {
                    if (!isPlaybackGenerationCurrent(generation)) {
                        return Boxing.boxBoolean(false);
                    }
                    if (this.isInitialized) {
                        if (this.isMac) {
                            activeMpv = this.lib;
                            if (activeMpv == null) {
                                return Boxing.boxBoolean(false);
                            }
                            activeCtx = this.mpvHandle;
                            if (activeCtx == null) {
                                return Boxing.boxBoolean(false);
                            }
                            zAttachMacPresentation = attachMacPresentation(activeMpv, activeCtx);
                        } else {
                            zAttachMacPresentation = true;
                        }
                        return Boxing.boxBoolean(zAttachMacPresentation);
                    }
                    if (this.isLinux) {
                        LinuxVideoAccelerationSupport linuxVideoAccelerationSupport = LinuxVideoAccelerationSupport.INSTANCE;
                        libvaDriver = LinuxVideoAccelerationSupport.configureLibvaDriverEnvironment$KawaiiAnimesKMP_composeApp();
                        libvaDriversPath = LinuxVideoAccelerationSupport.INSTANCE.configureLibvaDriversPathEnvironment$KawaiiAnimesKMP_composeApp();
                        BaseLogger baseLogger = this.log;
                        baseLogger.getTag();
                        this_$iv$iv3 = baseLogger;
                        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            str12 = libvaDriver;
                            if (str12 == null) {
                                str12 = "automatic";
                            }
                            String str13 = "Linux libva driver configured: " + str12;
                        }
                        LinuxVideoAccelerationSupport linuxVideoAccelerationSupport2 = LinuxVideoAccelerationSupport.INSTANCE;
                        String vulkanDiagnostics = LinuxVideoAccelerationSupport.configureVulkanDiagnosticsEnvironment$KawaiiAnimesKMP_composeApp(System.getProperty("kawaii.env"));
                        str9 = libvaDriver;
                        if (str9 == null) {
                            str9 = "automatic";
                        }
                        if (libvaDriversPath != null) {
                            String str14 = str9;
                            String strSanitizeDesktopMpvLog = PlatformPlayer_desktopKt.sanitizeDesktopMpvLog(libvaDriversPath);
                            str9 = str14;
                            str10 = strSanitizeDesktopMpvLog;
                            if (str10 == null) {
                                str10 = "system-default";
                            }
                        } else {
                            str10 = "system-default";
                        }
                        str11 = vulkanDiagnostics;
                        if (str11 == null) {
                            str11 = "disabled";
                        }
                        String str15 = "[MPV-CONFIG] LIBVA_DRIVER_NAME=" + str9 + "; LIBVA_DRIVERS_PATH=" + str10 + "; VK_LOADER_DEBUG=" + str11;
                        PrintStream printStream = System.out;
                    }
                    mpv = LibMpv.INSTANCE.load();
                    if (mpv == null) {
                        BaseLogger baseLogger2 = this.log;
                        baseLogger2.getTag();
                        BaseLogger this_$iv$iv4 = baseLogger2;
                        this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Error);
                        MutableStateFlow<PlaybackState> mutableStateFlow = this._state;
                        PlaybackState playbackState = (PlaybackState) this._state.getValue();
                        lastLoadFailureMessage = LibMpv.INSTANCE.getLastLoadFailureMessage();
                        if (lastLoadFailureMessage == null) {
                            lastLoadFailureMessage = "El runtime multimedia incluido está incompleto";
                        }
                        mutableStateFlow.setValue(PlaybackState.copy$default$5b8a5aa(playbackState, false, false, false, 0L, 0L, 0L, new PlaybackError(-2, lastLoadFailureMessage), false, 191));
                        return Boxing.boxBoolean(false);
                    }
                    this.lib = mpv;
                    this.diagnosticDecoderBackend = "unknown";
                    this.lastLoggedPlaybackBackend = null;
                    ctx = mpv.mpv_create();
                    if (ctx == null) {
                        BaseLogger baseLogger3 = this.log;
                        baseLogger3.getTag();
                        BaseLogger this_$iv$iv5 = baseLogger3;
                        this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Error);
                        return Boxing.boxBoolean(false);
                    }
                    this.mpvHandle = ctx;
                    linuxRoute = this.linuxPlaybackRouteOverride;
                    if (this.useWidEmbedding) {
                        mpv.mpv_set_option_string(ctx, "vo", "gpu-next");
                        if (this.isWindows) {
                            Boxing.boxInt(mpv.mpv_set_option_string(ctx, "gpu-api", "d3d11"));
                        } else if (this.isLinux) {
                            if (linuxRoute != null) {
                                preferredGpuRenderer = linuxRoute.getRenderer();
                                if (preferredGpuRenderer == null) {
                                    LinuxVideoAccelerationSupport linuxVideoAccelerationSupport3 = LinuxVideoAccelerationSupport.INSTANCE;
                                    preferredGpuRenderer = LinuxVideoAccelerationSupport.getPreferredGpuRenderer();
                                }
                            } else {
                                LinuxVideoAccelerationSupport linuxVideoAccelerationSupport4 = LinuxVideoAccelerationSupport.INSTANCE;
                                preferredGpuRenderer = LinuxVideoAccelerationSupport.getPreferredGpuRenderer();
                            }
                            LinuxGpuRenderer renderer = preferredGpuRenderer;
                            int apiResult = mpv.mpv_set_option_string(ctx, "gpu-api", renderer.getApi());
                            int contextResult = mpv.mpv_set_option_string(ctx, "gpu-context", renderer.getContext());
                            if (linuxRoute != null || (deviceName2 = linuxRoute.getVulkanDeviceName()) == null) {
                                numBoxInt = null;
                            } else {
                                this.selectedLinuxVulkanDevice = deviceName2;
                                numBoxInt = Boxing.boxInt(mpv.mpv_set_option_string(ctx, "vulkan-device", deviceName2));
                            }
                            Integer deviceResult = numBoxInt;
                            String api = renderer.getApi();
                            int i = apiResult;
                            String context = renderer.getContext();
                            int i2 = contextResult;
                            if (linuxRoute != null || (deviceName = linuxRoute.getVulkanDeviceName()) == null) {
                                str8 = "";
                            } else {
                                api = api;
                                i = i;
                                context = context;
                                i2 = i2;
                                str8 = "; vulkan-device=" + deviceName + " result=" + deviceResult;
                                if (str8 == null) {
                                    str8 = "";
                                }
                            }
                            String str16 = "[MPV-CONFIG] gpu-api=" + api + " result=" + i + "; gpu-context=" + context + " result=" + i2 + str8;
                            PrintStream printStream2 = System.out;
                            Unit unit = Unit.INSTANCE;
                        } else {
                            Boxing.boxInt(mpv.mpv_set_option_string(ctx, "gpu-api", "opengl"));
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
                            BaseLogger baseLogger4 = this.log;
                            baseLogger4.getTag();
                            this_$iv$iv2 = baseLogger4;
                            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str17 = "Linux WID input configured: passthrough=" + passthroughResult + ", focus=" + focusResult + ", title=" + titleResult;
                            }
                        }
                        Intrinsics.checkNotNull(windowId);
                        Boxing.boxInt(mpv.mpv_set_option_string(ctx, "wid", windowId));
                    } else {
                        mpv.mpv_set_option_string(ctx, "vo", "libmpv");
                        if (this.isMac) {
                            mpv.mpv_set_option_string(ctx, "vd-lavc-dr", "no");
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                    it = System.getProperty("kawaii.mpv.hwdec");
                    if (it != null) {
                        if (this.isMac) {
                            of = SetsKt.setOf(new String[]{"videotoolbox-copy", "auto", "no"});
                        } else if (this.isLinux) {
                            of = SetsKt.setOf(new String[]{"auto", "auto-safe", "vaapi", "vaapi-copy", "nvdec", "nvdec-copy", "vdpau", "vdpau-copy", "cuda", "cuda-copy", "vulkan", "vulkan-copy", "no"});
                        } else if (this.isWindows) {
                            of = SetsKt.setOf(new String[]{"auto", "no"});
                        } else {
                            of = SetsKt.setOf(new String[]{"auto", "auto-safe", "vaapi", "vaapi-copy", "vdpau", "vdpau-copy", "no"});
                        }
                        if (of.contains(it)) {
                            preferredHardwareDecoder = it;
                        } else {
                            preferredHardwareDecoder = null;
                        }
                    } else {
                        preferredHardwareDecoder = null;
                    }
                    if (preferredHardwareDecoder == null) {
                        if (linuxRoute != null) {
                            preferredHardwareDecoder = linuxRoute.getHardwareDecoder();
                        } else {
                            preferredHardwareDecoder = null;
                        }
                        if (preferredHardwareDecoder == null) {
                            if (this.isMac) {
                                preferredHardwareDecoder = "videotoolbox-copy";
                            } else if (this.isLinux) {
                                LinuxVideoAccelerationSupport linuxVideoAccelerationSupport5 = LinuxVideoAccelerationSupport.INSTANCE;
                                preferredHardwareDecoder = LinuxVideoAccelerationSupport.getPreferredHardwareDecoder();
                            } else {
                                preferredHardwareDecoder = "auto";
                            }
                        }
                    }
                    String requestedHwdec = preferredHardwareDecoder;
                    this.configuredHwdec = requestedHwdec;
                    int hwdecResult = mpv.mpv_set_option_string(ctx, "hwdec", requestedHwdec);
                    String str18 = "[MPV-CONFIG] hwdec=" + requestedHwdec + " result=" + hwdecResult;
                    PrintStream printStream3 = System.out;
                    if (!this.isMac && !this.isWindows) {
                        property = System.getProperty("kawaii.mpv.vaapiDevice");
                        if (property == null) {
                            if (linuxRoute != null) {
                                preferredVaapiDevice = linuxRoute.getVaapiDevice();
                            } else {
                                preferredVaapiDevice = null;
                            }
                            if (preferredVaapiDevice == null) {
                                preferredVaapiDevice = LinuxVideoAccelerationSupport.INSTANCE.getPreferredVaapiDevice();
                            }
                        } else {
                            if (StringsKt.isBlank(property)) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            if (z4) {
                                str6 = property;
                            } else {
                                str6 = null;
                            }
                            str7 = str6;
                            if (str6 != null) {
                                preferredVaapiDevice = str7;
                            } else {
                                if (linuxRoute != null) {
                                    preferredVaapiDevice = linuxRoute.getVaapiDevice();
                                } else {
                                    preferredVaapiDevice = null;
                                }
                                if (preferredVaapiDevice == null) {
                                    preferredVaapiDevice = LinuxVideoAccelerationSupport.INSTANCE.getPreferredVaapiDevice();
                                }
                            }
                        }
                        vaapiDevice = preferredVaapiDevice;
                        if (preferredVaapiDevice != null) {
                            int vaapiDeviceResult = mpv.mpv_set_option_string(ctx, "vaapi-device", vaapiDevice);
                            String str19 = "[MPV-CONFIG] vaapi-device=" + vaapiDevice + " result=" + vaapiDeviceResult;
                            PrintStream printStream4 = System.out;
                        }
                    }
                    if (this.isLinux || LinuxVideoAccelerationSupport.INSTANCE.getMissingDriverIssue() == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    allowSoftwareFallback = z;
                    if (allowSoftwareFallback) {
                        str2 = "1";
                    } else {
                        str2 = "no";
                    }
                    mpv.mpv_set_option_string(ctx, "hwdec-software-fallback", str2);
                    mpv.mpv_set_option_string(ctx, "hr-seek", "always");
                    mpv.mpv_set_option_string(ctx, "hr-seek-framedrop", "no");
                    mpv.mpv_set_option_string(ctx, "hr-seek-demuxer-offset", "20");
                    mpv.mpv_set_option_string(ctx, "tls-verify", "no");
                    mpv.mpv_set_option_string(ctx, "keep-open", "yes");
                    mpv.mpv_set_option_string(ctx, "idle", "yes");
                    if (mpv.mpv_set_option_string(ctx, "network-timeout", "95") >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        throw new IllegalStateException("Check failed.");
                    }
                    mpv.mpv_set_option_string(ctx, "osd-level", "0");
                    mpv.mpv_set_option_string(ctx, "volume-max", "130");
                    mpv.mpv_set_option_string(ctx, "ytdl", "no");
                    mpv.mpv_set_option_string(ctx, "video-sync", "audio");
                    mpv.mpv_set_option_string(ctx, "framedrop", "vo");
                    mpv.mpv_set_option_string(ctx, "audio-pitch-correction", "yes");
                    DesktopBufferPolicy desktopBufferPolicy = DesktopBufferPolicy.INSTANCE;
                    for (Map.Entry<String, String> entry : DesktopBufferPolicy.getOptions().entrySet()) {
                        name = entry.getKey();
                        String value = entry.getValue();
                        result = mpv.mpv_set_option_string(ctx, name, value);
                        if (result >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (!z3) {
                            throw new IllegalStateException(("Unsupported mpv buffer option: " + name + " (" + result + ")").toString());
                        }
                    }
                    mpv.mpv_set_option_string(ctx, "msg-level", "all=v");
                    String cleanUa = StringsKt.replace$default("Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1", ",", "", false, 4, (Object) null);
                    mpv.mpv_set_option_string(ctx, "user-agent", cleanUa);
                    mpv.mpv_set_option_string(ctx, "demuxer-lavf-o", "user_agent=" + cleanUa);
                    mpv.mpv_set_option_string(ctx, "stream-lavf-o", "user_agent=" + cleanUa);
                    err = mpv.mpv_initialize(ctx);
                    if (err < 0) {
                        BaseLogger baseLogger5 = this.log;
                        baseLogger5.getTag();
                        this_$iv$iv = baseLogger5;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                            String str20 = "mpv_initialize() failed: " + err;
                        }
                        mpv.mpv_terminate_destroy(ctx);
                        this.mpvHandle = null;
                        return Boxing.boxBoolean(false);
                    }
                    mpv.mpv_set_property_string(ctx, "speed", String.valueOf(this.requestedPlaybackSpeed));
                    String str21 = "[MPV] Playback speed restored: " + this.requestedPlaybackSpeed + "x";
                    PrintStream printStream5 = System.out;
                    mpv.mpv_set_property_string(ctx, "volume", String.valueOf(this.currentVolume));
                    if (this.isMuted) {
                        str3 = "yes";
                    } else {
                        str3 = "no";
                    }
                    mpv.mpv_set_property_string(ctx, "mute", str3);
                    mpv.mpv_request_log_messages(ctx, "v");
                    if (this.isMac) {
                        if (this.isWindows) {
                            str4 = "wid-d3d11";
                        } else {
                            str4 = "wid-opengl";
                        }
                        this.diagnosticPresentationMode = str4;
                        this.diagnosticPresentationAccelerated = Boxing.boxBoolean(true);
                        this.diagnosticPresentationInfo = "libmpv native window embedding";
                    } else if (!attachMacPresentation(mpv, ctx)) {
                        mpv.mpv_terminate_destroy(ctx);
                        this.mpvHandle = null;
                        return Boxing.boxBoolean(false);
                    }
                    mpv.mpv_observe_property(ctx, 1L, "pause", 3);
                    mpv.mpv_observe_property(ctx, 2L, "duration", 5);
                    mpv.mpv_observe_property(ctx, 3L, "playback-time", 5);
                    mpv.mpv_observe_property(ctx, 4L, "eof-reached", 3);
                    mpv.mpv_observe_property(ctx, 5L, "demuxer-cache-duration", 5);
                    mpv.mpv_observe_property(ctx, 6L, "paused-for-cache", 3);
                    mpv.mpv_observe_property(ctx, 7L, "seeking", 3);
                    Anime4KShaderManager.INSTANCE.isReady();
                    this.isInitialized = true;
                    this.eventJob = BuildersKt.launch$default(this.scope, Dispatchers.getIO(), (CoroutineStart) null, new PlatformPlayer$ensureInitialized$2$9(this, mpv, ctx, null), 2, (Object) null);
                    if (!this.isLinux || this.useWidEmbedding) {
                        str5 = "WID native GPU presentation (decoder pending verification)";
                    } else if (this.glContext != null) {
                        str5 = "macOS CPU copy (OpenGL FBO readback)";
                    } else {
                        str5 = "macOS CPU copy (software render)";
                    }
                    String str22 = "[MPV] Initialized: " + str5;
                    PrintStream printStream6 = System.out;
                    return Boxing.boxBoolean(true);
                }
            case 1:
                generation = c04021.J$0;
                ResultKt.throwOnFailure($result);
                objFirst = $result;
                str = (String) objFirst;
                windowId = str;
                synchronized (this.lifecycleLock) {
                    if (!isPlaybackGenerationCurrent(generation)) {
                        return Boxing.boxBoolean(false);
                    }
                    if (this.isInitialized) {
                        if (this.isMac) {
                            activeMpv = this.lib;
                            if (activeMpv == null) {
                                return Boxing.boxBoolean(false);
                            }
                            activeCtx = this.mpvHandle;
                            if (activeCtx == null) {
                                return Boxing.boxBoolean(false);
                            }
                            zAttachMacPresentation = attachMacPresentation(activeMpv, activeCtx);
                        } else {
                            zAttachMacPresentation = true;
                        }
                        return Boxing.boxBoolean(zAttachMacPresentation);
                    }
                    if (this.isLinux) {
                        LinuxVideoAccelerationSupport linuxVideoAccelerationSupport6 = LinuxVideoAccelerationSupport.INSTANCE;
                        libvaDriver = LinuxVideoAccelerationSupport.configureLibvaDriverEnvironment$KawaiiAnimesKMP_composeApp();
                        libvaDriversPath = LinuxVideoAccelerationSupport.INSTANCE.configureLibvaDriversPathEnvironment$KawaiiAnimesKMP_composeApp();
                        BaseLogger baseLogger6 = this.log;
                        baseLogger6.getTag();
                        this_$iv$iv3 = baseLogger6;
                        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                            str12 = libvaDriver;
                            if (str12 == null) {
                                str12 = "automatic";
                            }
                            String str110 = "Linux libva driver configured: " + str12;
                        }
                        LinuxVideoAccelerationSupport linuxVideoAccelerationSupport7 = LinuxVideoAccelerationSupport.INSTANCE;
                        String vulkanDiagnostics2 = LinuxVideoAccelerationSupport.configureVulkanDiagnosticsEnvironment$KawaiiAnimesKMP_composeApp(System.getProperty("kawaii.env"));
                        str9 = libvaDriver;
                        if (str9 == null) {
                            str9 = "automatic";
                        }
                        if (libvaDriversPath != null) {
                            String str111 = str9;
                            String strSanitizeDesktopMpvLog2 = PlatformPlayer_desktopKt.sanitizeDesktopMpvLog(libvaDriversPath);
                            str9 = str111;
                            str10 = strSanitizeDesktopMpvLog2;
                            if (str10 == null) {
                                str10 = "system-default";
                            }
                        } else {
                            str10 = "system-default";
                        }
                        str11 = vulkanDiagnostics2;
                        if (str11 == null) {
                            str11 = "disabled";
                        }
                        String str112 = "[MPV-CONFIG] LIBVA_DRIVER_NAME=" + str9 + "; LIBVA_DRIVERS_PATH=" + str10 + "; VK_LOADER_DEBUG=" + str11;
                        PrintStream printStream7 = System.out;
                    }
                    mpv = LibMpv.INSTANCE.load();
                    if (mpv == null) {
                        BaseLogger baseLogger7 = this.log;
                        baseLogger7.getTag();
                        BaseLogger this_$iv$iv6 = baseLogger7;
                        this_$iv$iv6.getConfig().getMinSeverity().compareTo(Severity.Error);
                        MutableStateFlow<PlaybackState> mutableStateFlow2 = this._state;
                        PlaybackState playbackState2 = (PlaybackState) this._state.getValue();
                        lastLoadFailureMessage = LibMpv.INSTANCE.getLastLoadFailureMessage();
                        if (lastLoadFailureMessage == null) {
                            lastLoadFailureMessage = "El runtime multimedia incluido está incompleto";
                        }
                        mutableStateFlow2.setValue(PlaybackState.copy$default$5b8a5aa(playbackState2, false, false, false, 0L, 0L, 0L, new PlaybackError(-2, lastLoadFailureMessage), false, 191));
                        return Boxing.boxBoolean(false);
                    }
                    this.lib = mpv;
                    this.diagnosticDecoderBackend = "unknown";
                    this.lastLoggedPlaybackBackend = null;
                    ctx = mpv.mpv_create();
                    if (ctx == null) {
                        BaseLogger baseLogger8 = this.log;
                        baseLogger8.getTag();
                        BaseLogger this_$iv$iv7 = baseLogger8;
                        this_$iv$iv7.getConfig().getMinSeverity().compareTo(Severity.Error);
                        return Boxing.boxBoolean(false);
                    }
                    this.mpvHandle = ctx;
                    linuxRoute = this.linuxPlaybackRouteOverride;
                    if (this.useWidEmbedding) {
                        mpv.mpv_set_option_string(ctx, "vo", "gpu-next");
                        if (this.isWindows) {
                            Boxing.boxInt(mpv.mpv_set_option_string(ctx, "gpu-api", "d3d11"));
                        } else if (this.isLinux) {
                            if (linuxRoute != null) {
                                preferredGpuRenderer = linuxRoute.getRenderer();
                                if (preferredGpuRenderer == null) {
                                    LinuxVideoAccelerationSupport linuxVideoAccelerationSupport8 = LinuxVideoAccelerationSupport.INSTANCE;
                                    preferredGpuRenderer = LinuxVideoAccelerationSupport.getPreferredGpuRenderer();
                                }
                            } else {
                                LinuxVideoAccelerationSupport linuxVideoAccelerationSupport9 = LinuxVideoAccelerationSupport.INSTANCE;
                                preferredGpuRenderer = LinuxVideoAccelerationSupport.getPreferredGpuRenderer();
                            }
                            LinuxGpuRenderer renderer2 = preferredGpuRenderer;
                            int apiResult2 = mpv.mpv_set_option_string(ctx, "gpu-api", renderer2.getApi());
                            int contextResult2 = mpv.mpv_set_option_string(ctx, "gpu-context", renderer2.getContext());
                            if (linuxRoute != null) {
                                numBoxInt = null;
                            } else {
                                numBoxInt = null;
                            }
                            Integer deviceResult2 = numBoxInt;
                            String api2 = renderer2.getApi();
                            int i3 = apiResult2;
                            String context2 = renderer2.getContext();
                            int i4 = contextResult2;
                            if (linuxRoute != null) {
                                str8 = "";
                            } else {
                                str8 = "";
                            }
                            String str113 = "[MPV-CONFIG] gpu-api=" + api2 + " result=" + i3 + "; gpu-context=" + context2 + " result=" + i4 + str8;
                            PrintStream printStream8 = System.out;
                            Unit unit3 = Unit.INSTANCE;
                        } else {
                            Boxing.boxInt(mpv.mpv_set_option_string(ctx, "gpu-api", "opengl"));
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
                            BaseLogger baseLogger9 = this.log;
                            baseLogger9.getTag();
                            this_$iv$iv2 = baseLogger9;
                            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                                String str114 = "Linux WID input configured: passthrough=" + passthroughResult + ", focus=" + focusResult + ", title=" + titleResult;
                            }
                        }
                        Intrinsics.checkNotNull(windowId);
                        Boxing.boxInt(mpv.mpv_set_option_string(ctx, "wid", windowId));
                    } else {
                        mpv.mpv_set_option_string(ctx, "vo", "libmpv");
                        if (this.isMac) {
                            mpv.mpv_set_option_string(ctx, "vd-lavc-dr", "no");
                        }
                        Unit unit4 = Unit.INSTANCE;
                    }
                    it = System.getProperty("kawaii.mpv.hwdec");
                    if (it != null) {
                        if (this.isMac) {
                            of = SetsKt.setOf(new String[]{"videotoolbox-copy", "auto", "no"});
                        } else if (this.isLinux) {
                            of = SetsKt.setOf(new String[]{"auto", "auto-safe", "vaapi", "vaapi-copy", "nvdec", "nvdec-copy", "vdpau", "vdpau-copy", "cuda", "cuda-copy", "vulkan", "vulkan-copy", "no"});
                        } else if (this.isWindows) {
                            of = SetsKt.setOf(new String[]{"auto", "auto-safe", "vaapi", "vaapi-copy", "vdpau", "vdpau-copy", "no"});
                        } else {
                            of = SetsKt.setOf(new String[]{"auto", "no"});
                        }
                        if (of.contains(it)) {
                            preferredHardwareDecoder = it;
                        } else {
                            preferredHardwareDecoder = null;
                        }
                    } else {
                        preferredHardwareDecoder = null;
                    }
                    if (preferredHardwareDecoder == null) {
                        if (linuxRoute != null) {
                            preferredHardwareDecoder = linuxRoute.getHardwareDecoder();
                        } else {
                            preferredHardwareDecoder = null;
                        }
                        if (preferredHardwareDecoder == null) {
                            if (this.isMac) {
                                preferredHardwareDecoder = "videotoolbox-copy";
                            } else if (this.isLinux) {
                                LinuxVideoAccelerationSupport linuxVideoAccelerationSupport10 = LinuxVideoAccelerationSupport.INSTANCE;
                                preferredHardwareDecoder = LinuxVideoAccelerationSupport.getPreferredHardwareDecoder();
                            } else {
                                preferredHardwareDecoder = "auto";
                            }
                        }
                    }
                    String requestedHwdec2 = preferredHardwareDecoder;
                    this.configuredHwdec = requestedHwdec2;
                    int hwdecResult2 = mpv.mpv_set_option_string(ctx, "hwdec", requestedHwdec2);
                    String str115 = "[MPV-CONFIG] hwdec=" + requestedHwdec2 + " result=" + hwdecResult2;
                    PrintStream printStream9 = System.out;
                    if (!this.isMac) {
                        property = System.getProperty("kawaii.mpv.vaapiDevice");
                        if (property == null) {
                            if (linuxRoute != null) {
                                preferredVaapiDevice = linuxRoute.getVaapiDevice();
                            } else {
                                preferredVaapiDevice = null;
                            }
                            if (preferredVaapiDevice == null) {
                                preferredVaapiDevice = LinuxVideoAccelerationSupport.INSTANCE.getPreferredVaapiDevice();
                            }
                        } else {
                            if (StringsKt.isBlank(property)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                str6 = property;
                            } else {
                                str6 = null;
                            }
                            str7 = str6;
                            if (str6 != null) {
                                preferredVaapiDevice = str7;
                            } else {
                                if (linuxRoute != null) {
                                    preferredVaapiDevice = linuxRoute.getVaapiDevice();
                                } else {
                                    preferredVaapiDevice = null;
                                }
                                if (preferredVaapiDevice == null) {
                                    preferredVaapiDevice = LinuxVideoAccelerationSupport.INSTANCE.getPreferredVaapiDevice();
                                }
                            }
                        }
                        vaapiDevice = preferredVaapiDevice;
                        if (preferredVaapiDevice != null) {
                            int vaapiDeviceResult2 = mpv.mpv_set_option_string(ctx, "vaapi-device", vaapiDevice);
                            String str116 = "[MPV-CONFIG] vaapi-device=" + vaapiDevice + " result=" + vaapiDeviceResult2;
                            PrintStream printStream10 = System.out;
                        }
                    }
                    if (this.isLinux) {
                        z = true;
                    } else {
                        z = true;
                    }
                    allowSoftwareFallback = z;
                    if (allowSoftwareFallback) {
                        str2 = "1";
                    } else {
                        str2 = "no";
                    }
                    mpv.mpv_set_option_string(ctx, "hwdec-software-fallback", str2);
                    mpv.mpv_set_option_string(ctx, "hr-seek", "always");
                    mpv.mpv_set_option_string(ctx, "hr-seek-framedrop", "no");
                    mpv.mpv_set_option_string(ctx, "hr-seek-demuxer-offset", "20");
                    mpv.mpv_set_option_string(ctx, "tls-verify", "no");
                    mpv.mpv_set_option_string(ctx, "keep-open", "yes");
                    mpv.mpv_set_option_string(ctx, "idle", "yes");
                    if (mpv.mpv_set_option_string(ctx, "network-timeout", "95") >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        throw new IllegalStateException("Check failed.");
                    }
                    mpv.mpv_set_option_string(ctx, "osd-level", "0");
                    mpv.mpv_set_option_string(ctx, "volume-max", "130");
                    mpv.mpv_set_option_string(ctx, "ytdl", "no");
                    mpv.mpv_set_option_string(ctx, "video-sync", "audio");
                    mpv.mpv_set_option_string(ctx, "framedrop", "vo");
                    mpv.mpv_set_option_string(ctx, "audio-pitch-correction", "yes");
                    DesktopBufferPolicy desktopBufferPolicy2 = DesktopBufferPolicy.INSTANCE;
                    while (r0.hasNext()) {
                        name = entry.getKey();
                        String value2 = entry.getValue();
                        result = mpv.mpv_set_option_string(ctx, name, value2);
                        if (result >= 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (!z3) {
                            throw new IllegalStateException(("Unsupported mpv buffer option: " + name + " (" + result + ")").toString());
                        }
                    }
                    mpv.mpv_set_option_string(ctx, "msg-level", "all=v");
                    String cleanUa2 = StringsKt.replace$default("Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1", ",", "", false, 4, (Object) null);
                    mpv.mpv_set_option_string(ctx, "user-agent", cleanUa2);
                    mpv.mpv_set_option_string(ctx, "demuxer-lavf-o", "user_agent=" + cleanUa2);
                    mpv.mpv_set_option_string(ctx, "stream-lavf-o", "user_agent=" + cleanUa2);
                    err = mpv.mpv_initialize(ctx);
                    if (err < 0) {
                        BaseLogger baseLogger10 = this.log;
                        baseLogger10.getTag();
                        this_$iv$iv = baseLogger10;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                            String str23 = "mpv_initialize() failed: " + err;
                        }
                        mpv.mpv_terminate_destroy(ctx);
                        this.mpvHandle = null;
                        return Boxing.boxBoolean(false);
                    }
                    mpv.mpv_set_property_string(ctx, "speed", String.valueOf(this.requestedPlaybackSpeed));
                    String str24 = "[MPV] Playback speed restored: " + this.requestedPlaybackSpeed + "x";
                    PrintStream printStream11 = System.out;
                    mpv.mpv_set_property_string(ctx, "volume", String.valueOf(this.currentVolume));
                    if (this.isMuted) {
                        str3 = "yes";
                    } else {
                        str3 = "no";
                    }
                    mpv.mpv_set_property_string(ctx, "mute", str3);
                    mpv.mpv_request_log_messages(ctx, "v");
                    if (this.isMac) {
                        if (this.isWindows) {
                            str4 = "wid-d3d11";
                        } else {
                            str4 = "wid-opengl";
                        }
                        this.diagnosticPresentationMode = str4;
                        this.diagnosticPresentationAccelerated = Boxing.boxBoolean(true);
                        this.diagnosticPresentationInfo = "libmpv native window embedding";
                    } else if (!attachMacPresentation(mpv, ctx)) {
                        mpv.mpv_terminate_destroy(ctx);
                        this.mpvHandle = null;
                        return Boxing.boxBoolean(false);
                    }
                    mpv.mpv_observe_property(ctx, 1L, "pause", 3);
                    mpv.mpv_observe_property(ctx, 2L, "duration", 5);
                    mpv.mpv_observe_property(ctx, 3L, "playback-time", 5);
                    mpv.mpv_observe_property(ctx, 4L, "eof-reached", 3);
                    mpv.mpv_observe_property(ctx, 5L, "demuxer-cache-duration", 5);
                    mpv.mpv_observe_property(ctx, 6L, "paused-for-cache", 3);
                    mpv.mpv_observe_property(ctx, 7L, "seeking", 3);
                    Anime4KShaderManager.INSTANCE.isReady();
                    this.isInitialized = true;
                    this.eventJob = BuildersKt.launch$default(this.scope, Dispatchers.getIO(), (CoroutineStart) null, new PlatformPlayer$ensureInitialized$2$9(this, mpv, ctx, null), 2, (Object) null);
                    if (!this.isLinux) {
                        str5 = "WID native GPU presentation (decoder pending verification)";
                    } else if (this.glContext != null) {
                        str5 = "macOS CPU copy (OpenGL FBO readback)";
                    } else {
                        str5 = "macOS CPU copy (software render)";
                    }
                    String str25 = "[MPV] Initialized: " + str5;
                    PrintStream printStream12 = System.out;
                    return Boxing.boxBoolean(true);
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:6:0x0017  */
    private final boolean createGlRenderContext(LibMpv mpv, Pointer ctx) throws NoWhenBranchMatchedException {
        GlxContext glxContext;
        if (this.glExecutor != null) {
            ExecutorService executorService = this.glExecutor;
            Intrinsics.checkNotNull(executorService);
            if (executorService.isShutdown()) {
                this.glExecutor = Executors.newSingleThreadExecutor();
            }
        } else {
            this.glExecutor = Executors.newSingleThreadExecutor();
        }
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        switch (WhenMappings.$EnumSwitchMapping$0[DesktopPlatform.getOperatingSystem().ordinal()]) {
            case 1:
                glxContext = new CglContext();
                break;
            case 2:
                glxContext = new WglContext();
                break;
            case 3:
            case 4:
                glxContext = new GlxContext();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        GlContextBridge cgl = glxContext;
        if (!glxContext.init()) {
            return false;
        }
        cgl.makeCurrent();
        Pointer memory = new Memory(16L);
        GetProcAddressCallback procAddrCallback = cgl.getGetProcAddress();
        memory.setPointer(0L, CallbackReference.getFunctionPointer(procAddrCallback));
        memory.setPointer(8L, (Pointer) null);
        Pointer memory2 = new Memory(4L);
        memory2.setInt(0L, this.isMac ? 1 : 0);
        Memory params = new Memory(64L);
        Pointer memory3 = new Memory(7L);
        memory3.setString(0L, "opengl");
        params.setInt(0L, 1);
        params.setPointer(8L, memory3);
        params.setInt(16L, 2);
        params.setPointer(24L, memory);
        params.setInt(32L, 10);
        params.setPointer(40L, memory2);
        params.setInt(48L, 0);
        params.setPointer(56L, (Pointer) null);
        PointerByReference renderCtxRef = new PointerByReference();
        int err = mpv.mpv_render_context_create(renderCtxRef, ctx, (Pointer) params);
        cgl.detachCurrent();
        String str = "[MPV-GL] mpv_render_context_create result: " + err;
        PrintStream printStream = System.out;
        if (err < 0) {
            cgl.destroy();
            return false;
        }
        this.renderContext = renderCtxRef.getValue();
        this.glContext = cgl;
        PrintStream printStream2 = System.out;
        this.glCallbackRef = procAddrCallback;
        Channel<Unit> channelChannel$default = ChannelKt.Channel$default(-1, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        this.renderFrameSignal = channelChannel$default;
        PlatformPlayer$createGlRenderContext$updateCb$1 updateCb = new PlatformPlayer$createGlRenderContext$updateCb$1(channelChannel$default);
        this.updateCallbackRef = updateCb;
        Pointer value = renderCtxRef.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        mpv.mpv_render_context_set_update_callback(value, updateCb, null);
        this.renderActive = true;
        CoroutineScope coroutineScope = this.scope;
        ExecutorService executorService2 = this.glExecutor;
        Intrinsics.checkNotNull(executorService2);
        this.renderJob = BuildersKt.launch$default(coroutineScope, ExecutorsKt.from(executorService2), (CoroutineStart) null, new C04001(channelChannel$default, null), 2, (Object) null);
        return true;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$createGlRenderContext$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$createGlRenderContext$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {856}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$createGlRenderContext$1", v = 2)
    static final class C04001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Channel<Unit> $frameSignal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04001(Channel<Unit> channel, Continuation<? super C04001> continuation) {
            super(2, continuation);
            this.$frameSignal = channel;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlatformPlayer.this.new C04001(this.$frameSignal, continuation);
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
                    if (PlatformPlayer.this.renderLoopGl(this.$frameSignal, (Continuation) this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:101:0x03de  */
    /* JADX WARN: Code duplicated, block: B:104:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:31:0x0103  */
    /* JADX WARN: Code duplicated, block: B:36:0x0160  */
    /* JADX WARN: Code duplicated, block: B:38:0x016a  */
    /* JADX WARN: Code duplicated, block: B:42:0x019f  */
    /* JADX WARN: Code duplicated, block: B:45:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:48:0x020d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0216  */
    /* JADX WARN: Code duplicated, block: B:54:0x0226  */
    /* JADX WARN: Code duplicated, block: B:55:0x022a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0231  */
    /* JADX WARN: Code duplicated, block: B:69:0x025e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0265  */
    /* JADX WARN: Code duplicated, block: B:74:0x027b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0280  */
    /* JADX WARN: Code duplicated, block: B:78:0x0285  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:80:0x0299  */
    /* JADX WARN: Code duplicated, block: B:81:0x029d  */
    /* JADX WARN: Code duplicated, block: B:84:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:87:0x0377  */
    /* JADX WARN: Code duplicated, block: B:89:0x0380  */
    /* JADX WARN: Code duplicated, block: B:91:0x0394  */
    /* JADX WARN: Code duplicated, block: B:92:0x0398  */
    /* JADX WARN: Code duplicated, block: B:96:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:98:0x03ad  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x03d1 -> B:27:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x03e3 -> B:27:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x03ea -> B:27:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0240 -> B:27:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x024a -> B:27:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x024d -> B:27:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0278 -> B:27:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x03a5 -> B:27:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x03ce -> B:27:0x00b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:89:0x0380
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object renderLoopGl(kotlinx.coroutines.channels.Channel<kotlin.Unit> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instruction units count: 1081
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer.renderLoopGl(kotlinx.coroutines.channels.Channel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void renderLoopGl$readPendingFrame(Ref.BooleanRef hasPendingPbo, GlContextBridge cgl, PlatformPlayer this$0, BufferedImage image) {
        if (hasPendingPbo.element) {
            hasPendingPbo.element = false;
            DataBufferInt dataBuffer = image.getRaster().getDataBuffer();
            Intrinsics.checkNotNull(dataBuffer, "null cannot be cast to non-null type java.awt.image.DataBufferInt");
            int[] pixels = dataBuffer.getData();
            Intrinsics.checkNotNull(pixels);
            if (cgl.readAsyncResult(pixels)) {
                this$0.publishVideoFrame(image);
            }
        }
    }

    private final boolean createSwRenderContext(LibMpv mpv, Pointer ctx) {
        Memory params = new Memory(32L);
        Pointer memory = new Memory(3L);
        memory.setString(0L, "sw");
        params.setInt(0L, 1);
        params.setPointer(8L, memory);
        params.setInt(16L, 0);
        params.setPointer(24L, (Pointer) null);
        PointerByReference renderCtxRef = new PointerByReference();
        int err = mpv.mpv_render_context_create(renderCtxRef, ctx, (Pointer) params);
        String str = "[MPV-SW] mpv_render_context_create result: " + err;
        PrintStream printStream = System.out;
        if (err < 0) {
            return false;
        }
        this.renderContext = renderCtxRef.getValue();
        this.renderParamsMem = new Memory(80L);
        this.sizeDataMem = new Memory(8L);
        Memory it = new Memory(5L);
        it.setString(0L, "bgr0");
        this.fmtStrMem = it;
        this.strideDataMem = new Memory(8L);
        this.renderActive = true;
        this.renderJob = BuildersKt.launch$default(this.scope, Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass2(null), 2, (Object) null);
        return true;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$createSwRenderContext$2, reason: invalid class name */
    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$createSwRenderContext$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {998}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$createSwRenderContext$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlatformPlayer.this.new AnonymousClass2(continuation);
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
                    if (PlatformPlayer.access$renderLoopSw(PlatformPlayer.this, (Continuation) this) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    /* JADX WARN: Code duplicated, block: B:23:0x00be  */
    /* JADX WARN: Code duplicated, block: B:28:0x0114  */
    /* JADX WARN: Code duplicated, block: B:32:0x0122  */
    /* JADX WARN: Code duplicated, block: B:36:0x016e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0243  */
    /* JADX WARN: Code duplicated, block: B:52:0x024b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0261  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0167 -> B:19:0x008c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0175 -> B:19:0x008c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0183 -> B:19:0x008c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0191 -> B:19:0x008c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x019f -> B:19:0x008c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x025e -> B:19:0x008c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0261 -> B:19:0x008c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:28:0x0114
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object renderLoopSw(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            Method dump skipped, instruction units count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer.renderLoopSw(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void publishVideoFrame(BufferedImage image) {
        if (this.videoImage != image) {
            this.videoImage = image;
            this.videoPanel.repaint();
        } else {
            requestVideoRepaint();
        }
    }

    private final void requestVideoRepaint() {
        if (this.paintPending.compareAndSet(false, true)) {
            this.videoPanel.repaint();
        }
    }

    private final void destroyFallbackRenderer(LibMpv mpv) throws ExecutionException, InterruptedException {
        this.renderActive = false;
        SendChannel sendChannel = this.renderFrameSignal;
        if (sendChannel != null) {
            SendChannel.close$default(sendChannel, (Throwable) null, 1, (Object) null);
        }
        this.renderFrameSignal = null;
        Job activeRenderJob = this.renderJob;
        this.renderJob = null;
        if (activeRenderJob != null) {
            BuildersKt.runBlockingK$default((CoroutineContext) null, new C04011(activeRenderJob, null), 1, (Object) null);
        }
        Pointer activeRenderContext = this.renderContext;
        GlContextBridge activeGlContext = this.glContext;
        ExecutorService activeExecutor = this.glExecutor;
        if (activeRenderContext != null && activeGlContext != null && activeExecutor != null) {
            activeExecutor.submit(() -> {
                destroyFallbackRenderer$lambda$0(r1, r2, r3);
            }).get();
        } else {
            if (activeRenderContext != null) {
                mpv.mpv_render_context_free(activeRenderContext);
            }
            if (activeGlContext != null) {
                activeGlContext.destroy();
            }
        }
        if (activeExecutor != null) {
            activeExecutor.shutdown();
        }
        this.renderContext = null;
        this.glContext = null;
        this.glExecutor = null;
        this.glCallbackRef = null;
        this.updateCallbackRef = null;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$destroyFallbackRenderer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$destroyFallbackRenderer$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {1097}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$destroyFallbackRenderer$1", v = 2)
    static final class C04011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Job $activeRenderJob;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04011(Job $activeRenderJob, Continuation<? super C04011> continuation) {
            super(2, continuation);
            this.$activeRenderJob = $activeRenderJob;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C04011(this.$activeRenderJob, continuation);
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
                    if (this.$activeRenderJob.join((Continuation) this) == coroutine_suspended) {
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

    private static final void destroyFallbackRenderer$lambda$0(GlContextBridge $activeGlContext, LibMpv $mpv, Pointer $activeRenderContext) {
        if (!$activeGlContext.makeCurrent()) {
            throw new IllegalStateException("No se pudo activar el contexto GL para cerrarlo".toString());
        }
        $mpv.mpv_render_context_set_update_callback($activeRenderContext, null, null);
        $activeGlContext.finishPendingWork();
        $mpv.mpv_render_context_free($activeRenderContext);
        $activeGlContext.finishPendingWork();
        $activeGlContext.destroy();
    }

    private final void captureLinuxVulkanDevice(String messagePrefix, String message) {
        if (this.isLinux && StringsKt.contains$default(messagePrefix, "libplacebo", false, 2, (Object) null)) {
            LinuxVideoAccelerationSupport linuxVideoAccelerationSupport = LinuxVideoAccelerationSupport.INSTANCE;
            String deviceName = LinuxVideoAccelerationSupport.parseVulkanDeviceName$KawaiiAnimesKMP_composeApp(message);
            if (deviceName != null) {
                synchronized (this.lifecycleLock) {
                    this.discoveredLinuxVulkanDevices.add(deviceName);
                    Unit unit = Unit.INSTANCE;
                }
            }
            LinuxVideoAccelerationSupport linuxVideoAccelerationSupport2 = LinuxVideoAccelerationSupport.INSTANCE;
            String deviceName2 = LinuxVideoAccelerationSupport.parseSelectedVulkanDeviceName$KawaiiAnimesKMP_composeApp(message);
            if (deviceName2 != null) {
                synchronized (this.lifecycleLock) {
                    this.selectedLinuxVulkanDevice = deviceName2;
                    this.discoveredLinuxVulkanDevices.add(deviceName2);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
    }

    private final boolean scheduleLinuxGpuFallback(LibMpv mpv, Pointer ctx, DesktopPlaybackBackend backend) {
        DesktopPlaybackRequest request;
        LinuxGpuPlaybackRoute linuxGpuPlaybackRoute;
        LinuxGpuPlaybackRoute route;
        String p0;
        if (!this.isLinux || !LinuxVideoAccelerationSupport.INSTANCE.getHasMultipleGpuVendors() || LinuxVideoAccelerationSupport.INSTANCE.isDirectHardwareDecoder$KawaiiAnimesKMP_composeApp(backend.getHwdec()) || System.getProperty("kawaii.mpv.hwdec") != null || System.getProperty("kawaii.mpv.vaapiDevice") != null || (request = this.activePlaybackRequest) == null) {
            return false;
        }
        synchronized (this.lifecycleLock) {
            String p1 = this.selectedLinuxVulkanDevice;
            if (p1 != null) {
                this.attemptedLinuxVulkanDevices.add(p1);
            }
            LinuxGpuPlaybackRoute linuxGpuPlaybackRoute2 = this.linuxPlaybackRouteOverride;
            if (linuxGpuPlaybackRoute2 != null && (p0 = linuxGpuPlaybackRoute2.getVulkanDeviceName()) != null) {
                this.attemptedLinuxVulkanDevices.add(p0);
            }
            LinuxGpuPlaybackRoute it = LinuxVideoAccelerationSupport.chooseNextHybridPlaybackRoute$KawaiiAnimesKMP_composeApp$default$40fc4433(LinuxVideoAccelerationSupport.INSTANCE, this.discoveredLinuxVulkanDevices, this.selectedLinuxVulkanDevice, this.attemptedLinuxVulkanDevices, null, 8);
            if (it != null) {
                this.attemptedLinuxVulkanDevices.add(it.getVulkanDeviceName());
                linuxGpuPlaybackRoute = it;
            } else {
                linuxGpuPlaybackRoute = null;
            }
            route = linuxGpuPlaybackRoute;
        }
        if (route == null) {
            return false;
        }
        if (!this.linuxGpuFallbackInProgress.compareAndSet(false, true)) {
            return true;
        }
        Long positionMs = readPositionMs(mpv, ctx);
        long resumePositionMs = positionMs != null ? positionMs.longValue() : request.getStartPositionMs();
        Anime4KShaderManager.Quality preservedAnime4KQuality = this.requestedAnime4KQuality;
        this.playbackPhase = DesktopPlaybackPhase.PREPARING;
        this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 188));
        String hwdec = backend.getHwdec();
        LinuxGpuVendor vendor = route.getVendor();
        String vulkanDeviceName = route.getVulkanDeviceName();
        String vaapiDevice = route.getVaapiDevice();
        if (vaapiDevice == null) {
            vaapiDevice = "n/a";
        }
        String str = "[MPV-GPU-FAILOVER] hwdec=" + hwdec + "; switching renderer+decoder to " + vendor + " device='" + vulkanDeviceName + "' vaapi=" + vaapiDevice;
        PrintStream printStream = System.out;
        long fallbackGeneration = this.playbackGeneration.get();
        this.linuxGpuFallbackJob = BuildersKt.launch$default(this.scope, Dispatchers.getIO(), (CoroutineStart) null, new C04051(fallbackGeneration, route, preservedAnime4KQuality, request, resumePositionMs, null), 2, (Object) null);
        return true;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$scheduleLinuxGpuFallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$scheduleLinuxGpuFallback$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {1190}, nl = {1191}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$scheduleLinuxGpuFallback$1", v = 2)
    @SourceDebugExtension({"SMAP\nPlatformPlayer.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformPlayer.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$scheduleLinuxGpuFallback$1\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,2613:1\n164#2,2:2614\n166#2:2625\n31#3,9:2616\n*S KotlinDebug\n*F\n+ 1 PlatformPlayer.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$scheduleLinuxGpuFallback$1\n*L\n1205#1:2614,2\n1205#1:2625\n1205#1:2616,9\n*E\n"})
    static final class C04051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ long $fallbackGeneration;
        private /* synthetic */ LinuxGpuPlaybackRoute $route;
        private /* synthetic */ Anime4KShaderManager.Quality $preservedAnime4KQuality;
        private /* synthetic */ DesktopPlaybackRequest $request;
        private /* synthetic */ long $resumePositionMs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04051(long $fallbackGeneration, LinuxGpuPlaybackRoute $route, Anime4KShaderManager.Quality $preservedAnime4KQuality, DesktopPlaybackRequest $request, long $resumePositionMs, Continuation<? super C04051> continuation) {
            super(2, continuation);
            this.$fallbackGeneration = $fallbackGeneration;
            this.$route = $route;
            this.$preservedAnime4KQuality = $preservedAnime4KQuality;
            this.$request = $request;
            this.$resumePositionMs = $resumePositionMs;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlatformPlayer.this.new C04051(this.$fallbackGeneration, this.$route, this.$preservedAnime4KQuality, this.$request, this.$resumePositionMs, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [int, java.lang.Throwable] */
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r0 = this.label;
            try {
                try {
                    switch (r0) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$fallbackGeneration)) {
                                Object $result2 = Unit.INSTANCE;
                                PlatformPlayer.this.linuxGpuFallbackInProgress.set(false);
                                PlatformPlayer.this.linuxGpuFallbackJob = null;
                                return $result2;
                            }
                            PlatformPlayer.this.stopInternal(false);
                            this.label = 1;
                            if (YieldKt.yield((Continuation) this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    if (PlatformPlayer.this.playbackGeneration.get() != this.$fallbackGeneration + 1) {
                        Unit unit = Unit.INSTANCE;
                        PlatformPlayer.this.linuxGpuFallbackInProgress.set(false);
                        PlatformPlayer.this.linuxGpuFallbackJob = null;
                        return unit;
                    }
                    PlatformPlayer.this.linuxPlaybackRouteOverride = this.$route;
                    PlatformPlayer.this.requestedAnime4KQuality = this.$preservedAnime4KQuality;
                    PlatformPlayer.this.prepareInternal(this.$request.getUrl(), this.$request.getHeaders(), this.$request.isOffline(), RangesKt.coerceAtLeast(this.$resumePositionMs, 0L), this.$request.getBypassCache(), false);
                    PlatformPlayer.this.linuxGpuFallbackInProgress.set(false);
                    PlatformPlayer.this.linuxGpuFallbackJob = null;
                    return Unit.INSTANCE;
                } catch (CancellationException e) {
                    throw r0;
                } catch (Throwable unused) {
                    BaseLogger baseLogger = PlatformPlayer.this.log;
                    LinuxGpuPlaybackRoute linuxGpuPlaybackRoute = this.$route;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                        String str = "No se pudo reiniciar mpv sobre " + linuxGpuPlaybackRoute.getVendor();
                    }
                    PlatformPlayer.this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) PlatformPlayer.this._state.getValue(), false, false, false, 0L, 0L, 0L, new PlaybackError(-8, "No se pudo inicializar una GPU compatible para el video."), false, 188));
                    PlatformPlayer.this.linuxGpuFallbackInProgress.set(false);
                    PlatformPlayer.this.linuxGpuFallbackJob = null;
                }
            } catch (Throwable th) {
                PlatformPlayer.this.linuxGpuFallbackInProgress.set(false);
                PlatformPlayer.this.linuxGpuFallbackJob = null;
                throw th;
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:170:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:297:0x01c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x011e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:78:0x01be A[Catch: all -> 0x0958, TryCatch #2 {, blocks: (B:22:0x0049, B:24:0x0050, B:29:0x005e, B:30:0x0069, B:34:0x00ca, B:36:0x00da, B:282:0x094b, B:37:0x00ee, B:39:0x00fc, B:41:0x0108, B:43:0x0110, B:47:0x0120, B:49:0x012c, B:53:0x0137, B:58:0x014e, B:60:0x0160, B:63:0x0176, B:65:0x0183, B:66:0x018d, B:67:0x018e, B:68:0x01a4, B:72:0x01ac, B:74:0x01af, B:76:0x01b1, B:78:0x01be, B:79:0x01c8, B:80:0x01c9, B:81:0x01e6, B:85:0x01ee, B:87:0x01f1, B:89:0x01f3, B:90:0x0207, B:91:0x0241, B:93:0x024b, B:96:0x0255, B:98:0x0269, B:99:0x02c0, B:101:0x02c8, B:107:0x02dc, B:109:0x02e5, B:110:0x02f4, B:111:0x031a, B:113:0x0351, B:114:0x035d, B:116:0x036b, B:119:0x0375, B:121:0x03ec, B:130:0x0417, B:132:0x0429, B:134:0x0433, B:135:0x044b, B:137:0x0482, B:138:0x04a7, B:140:0x04cb, B:142:0x04d3, B:144:0x04db, B:146:0x04e5, B:149:0x0567, B:154:0x057f, B:156:0x0586, B:158:0x0591, B:160:0x05a1, B:164:0x05af, B:166:0x05bb, B:168:0x05c5, B:171:0x05cd, B:173:0x05e4, B:175:0x05eb, B:180:0x05fc, B:184:0x0608, B:189:0x0619, B:193:0x0625, B:195:0x0634, B:197:0x063b, B:202:0x0695, B:206:0x06a1, B:208:0x06b0, B:211:0x06f7, B:213:0x0706, B:215:0x0710, B:217:0x0724, B:220:0x073a, B:223:0x0786, B:225:0x0796, B:227:0x07a0, B:232:0x07bb, B:241:0x07df, B:242:0x07e4, B:244:0x07ed, B:230:0x07b3, B:219:0x072e, B:246:0x080c, B:248:0x081b, B:250:0x0824, B:256:0x0840, B:257:0x085c, B:259:0x0874, B:260:0x087e, B:262:0x0886, B:266:0x0896, B:268:0x08a1, B:269:0x08e9, B:270:0x090f, B:275:0x0922, B:276:0x092f, B:281:0x093f), top: B:296:0x0049, inners: #1, #3 }] */
    private final void eventLoop(LibMpv mpv, Pointer ctx) {
        Integer num;
        String recommendation;
        String string;
        String string2;
        String selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp;
        String string3;
        PrintStream printStream = System.out;
        int eventCount = 0;
        while (true) {
            synchronized (this.eventWaitLock) {
                if (this.isInitialized && this.mpvHandle == ctx) {
                    Pointer event = mpv.mpv_wait_event(ctx, 0.1d);
                    synchronized (this.lifecycleLock) {
                        if (this.isInitialized && this.mpvHandle == ctx) {
                            int eventId = MpvEvent.INSTANCE.getEventId(event);
                            switch (eventId) {
                                case 0:
                                    break;
                                case 1:
                                    PrintStream printStream2 = System.out;
                                    break;
                                case 2:
                                    Pointer data = MpvEvent.INSTANCE.getData(event);
                                    if (data != null) {
                                        Pointer pointer = data.getPointer(16L);
                                        if (pointer == null || (string3 = pointer.getString(0L)) == null) {
                                            string = "";
                                        } else {
                                            string = StringsKt.trim(string3).toString();
                                            if (string == null) {
                                                string = "";
                                            }
                                        }
                                        String text = string;
                                        Pointer pointer2 = data.getPointer(0L);
                                        if (pointer2 != null) {
                                            string2 = pointer2.getString(0L);
                                            if (string2 == null) {
                                                string2 = "?";
                                            }
                                        } else {
                                            string2 = "?";
                                        }
                                        String prefix = string2;
                                        if (text.length() > 0) {
                                            if (this.isLinux && StringsKt.contains$default(prefix, "libplacebo", false, 2, (Object) null)) {
                                                LinuxVideoAccelerationSupport linuxVideoAccelerationSupport = LinuxVideoAccelerationSupport.INSTANCE;
                                                String vulkanDeviceName$KawaiiAnimesKMP_composeApp = LinuxVideoAccelerationSupport.parseVulkanDeviceName$KawaiiAnimesKMP_composeApp(text);
                                                if (vulkanDeviceName$KawaiiAnimesKMP_composeApp != null) {
                                                    synchronized (this.lifecycleLock) {
                                                        this.discoveredLinuxVulkanDevices.add(vulkanDeviceName$KawaiiAnimesKMP_composeApp);
                                                        Unit unit = Unit.INSTANCE;
                                                    }
                                                    LinuxVideoAccelerationSupport linuxVideoAccelerationSupport2 = LinuxVideoAccelerationSupport.INSTANCE;
                                                    selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp = LinuxVideoAccelerationSupport.parseSelectedVulkanDeviceName$KawaiiAnimesKMP_composeApp(text);
                                                    if (selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp != null) {
                                                        synchronized (this.lifecycleLock) {
                                                            this.selectedLinuxVulkanDevice = selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp;
                                                            this.discoveredLinuxVulkanDevices.add(selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp);
                                                            Unit unit2 = Unit.INSTANCE;
                                                        }
                                                    }
                                                } else {
                                                    LinuxVideoAccelerationSupport linuxVideoAccelerationSupport3 = LinuxVideoAccelerationSupport.INSTANCE;
                                                    selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp = LinuxVideoAccelerationSupport.parseSelectedVulkanDeviceName$KawaiiAnimesKMP_composeApp(text);
                                                    if (selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp != null) {
                                                        synchronized (this.lifecycleLock) {
                                                            this.selectedLinuxVulkanDevice = selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp;
                                                            this.discoveredLinuxVulkanDevices.add(selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp);
                                                            Unit unit3 = Unit.INSTANCE;
                                                        }
                                                    }
                                                }
                                            }
                                            String str = "[MPV-LOG] [" + prefix + "] " + PlatformPlayer_desktopKt.sanitizeDesktopMpvLog(text);
                                            PrintStream printStream3 = System.out;
                                        }
                                    }
                                    eventCount++;
                                    break;
                                case 6:
                                    PrintStream printStream4 = System.out;
                                    this.playbackPhase = DesktopPlaybackPhase.PREPARING;
                                    this.pausedForCache = false;
                                    this.seekingInProgress = false;
                                    this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 125));
                                    eventCount++;
                                    break;
                                case 7:
                                    Pointer endData = MpvEvent.INSTANCE.getData(event);
                                    int i = endData != null ? endData.getInt(0L) : -1;
                                    int reason = i;
                                    String str2 = "[MPV-EVT] END_FILE reason=" + i;
                                    PrintStream printStream5 = System.out;
                                    if (!hasFailedHlsSource()) {
                                        switch (reason) {
                                            case 0:
                                                handlePlaybackEof(mpv, ctx);
                                                if (((PlaybackState) this._state.getValue()).isEnded()) {
                                                    this.playbackPhase = DesktopPlaybackPhase.IDLE;
                                                }
                                                break;
                                            case 4:
                                                Job job = this.loadingTimeoutJob;
                                                if (job != null) {
                                                    Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                                }
                                                int i2 = endData != null ? endData.getInt(4L) : -1;
                                                int errCode = i2;
                                                String str3 = "[MPV-EVT] END_FILE error, mpv_error=" + i2;
                                                PrintStream printStream6 = System.out;
                                                this.playbackPhase = DesktopPlaybackPhase.ERROR;
                                                this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, false, false, 0L, 0L, 0L, new PlaybackError(errCode, "Error de reproducción (mpv: " + errCode + ")"), false, 188));
                                                break;
                                            default:
                                                this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, false, false, 0L, 0L, 0L, null, false, 254));
                                                break;
                                        }
                                        eventCount++;
                                    }
                                    break;
                                case 8:
                                    if (this.playbackPhase != DesktopPlaybackPhase.ERROR) {
                                        PrintStream printStream7 = System.out;
                                        this.playbackPhase = DesktopPlaybackPhase.LOADED;
                                        if (this.pendingRestoreSeekMs >= 0) {
                                            long target = this.pendingRestoreSeekMs;
                                            this.pendingRestoreSeekMs = -1L;
                                            this.activeRestoreTargetMs = target;
                                            this.restoreSeekEventReceived = false;
                                            this.restoreUsedPreviousKeyframe = false;
                                            this.playbackPhase = DesktopPlaybackPhase.SEEKING;
                                            String str4 = "[MPV-EVT] Restoring position: " + target + "ms";
                                            PrintStream printStream8 = System.out;
                                            LibMpvKt.command(mpv, ctx, "seek", String.valueOf(target / 1000.0d), "absolute+exact");
                                        }
                                        DesktopPlaybackRequest desktopPlaybackRequest = this.activePlaybackRequest;
                                        boolean z = desktopPlaybackRequest != null && desktopPlaybackRequest.isOffline();
                                        if (z && this.activeRestoreTargetMs >= 0) {
                                            armLoadingTimeout(this.playbackGeneration.get(), true, mpv, ctx, true);
                                        }
                                        this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 188));
                                        eventCount++;
                                    } else {
                                        PrintStream printStream9 = System.out;
                                    }
                                    break;
                                case 11:
                                    PrintStream printStream10 = System.out;
                                    if (!this.mpvReady.isCompleted()) {
                                        PrintStream printStream11 = System.out;
                                        this.mpvReady.complete(Unit.INSTANCE);
                                    }
                                    eventCount++;
                                    break;
                                case 20:
                                    this.seekingInProgress = true;
                                    this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 125));
                                    recordDiagnosticSnapshot$KawaiiAnimesKMP_composeApp("seek");
                                    if (this.playbackPhase == DesktopPlaybackPhase.SEEKING) {
                                        this.restoreSeekEventReceived = true;
                                        PrintStream printStream12 = System.out;
                                    }
                                    eventCount++;
                                    break;
                                case 21:
                                    PrintStream printStream13 = System.out;
                                    if (this.playbackPhase != DesktopPlaybackPhase.ERROR) {
                                        String strLogPlaybackBackend$property = logPlaybackBackend$property(mpv, ctx, "video-codec");
                                        String strLogPlaybackBackend$property2 = logPlaybackBackend$property(mpv, ctx, "hwdec-current");
                                        String strLogPlaybackBackend$property3 = logPlaybackBackend$property(mpv, ctx, "hwdec-interop");
                                        String strLogPlaybackBackend$property4 = logPlaybackBackend$property(mpv, ctx, "current-gpu-context");
                                        String strLogPlaybackBackend$property5 = logPlaybackBackend$property(mpv, ctx, "current-tracks/video/codec-profile");
                                        String strLogPlaybackBackend$property6 = logPlaybackBackend$property(mpv, ctx, "video-params/pixelformat");
                                        String strLogPlaybackBackend$property7 = logPlaybackBackend$property(mpv, ctx, "video-params/hw-pixelformat");
                                        String strLogPlaybackBackend$property8 = logPlaybackBackend$property(mpv, ctx, "video-params/w");
                                        String strLogPlaybackBackend$property9 = logPlaybackBackend$property(mpv, ctx, "video-params/h");
                                        PlatformPlayer platformPlayer = this;
                                        Integer intOrNull = StringsKt.toIntOrNull(strLogPlaybackBackend$property9);
                                        if (intOrNull != null) {
                                            platformPlayer = platformPlayer;
                                            num = intOrNull.intValue() > 0 ? intOrNull : null;
                                        } else {
                                            num = null;
                                        }
                                        platformPlayer.currentVideoHeight = num;
                                        this.diagnosticDecoderBackend = strLogPlaybackBackend$property2;
                                        if (this.isLinux && !Intrinsics.areEqual(strLogPlaybackBackend$property4, "unknown")) {
                                            this.diagnosticPresentationMode = "wid-" + strLogPlaybackBackend$property4;
                                            this.diagnosticPresentationInfo = "libmpv native window embedding (" + strLogPlaybackBackend$property4 + ")";
                                        }
                                        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
                                        boolean zDesktopPlaybackUsesZeroCopy = PlatformPlayer_desktopKt.desktopPlaybackUsesZeroCopy(DesktopPlatform.getOperatingSystem(), strLogPlaybackBackend$property4, strLogPlaybackBackend$property2);
                                        String str5 = strLogPlaybackBackend$property4 + "|" + strLogPlaybackBackend$property + "|" + strLogPlaybackBackend$property5 + "|" + strLogPlaybackBackend$property8 + "|" + strLogPlaybackBackend$property9 + "|" + strLogPlaybackBackend$property2 + "|" + strLogPlaybackBackend$property3 + "|" + strLogPlaybackBackend$property6 + "|" + strLogPlaybackBackend$property7 + "|" + zDesktopPlaybackUsesZeroCopy;
                                        if (!Intrinsics.areEqual(str5, this.lastLoggedPlaybackBackend)) {
                                            this.lastLoggedPlaybackBackend = str5;
                                            String str6 = "[MPV-DECODER] context=" + strLogPlaybackBackend$property4 + " codec=" + strLogPlaybackBackend$property + " profile=" + strLogPlaybackBackend$property5 + " size=" + strLogPlaybackBackend$property8 + "x" + strLogPlaybackBackend$property9 + " pixfmt=" + strLogPlaybackBackend$property6 + " hw-pixfmt=" + strLogPlaybackBackend$property7 + " hwdec=" + strLogPlaybackBackend$property2 + " interop=" + strLogPlaybackBackend$property3 + " zero-copy=" + zDesktopPlaybackUsesZeroCopy;
                                            PrintStream printStream14 = System.out;
                                        }
                                        DesktopPlaybackBackend backend = new DesktopPlaybackBackend(strLogPlaybackBackend$property, strLogPlaybackBackend$property2, strLogPlaybackBackend$property4, strLogPlaybackBackend$property6, strLogPlaybackBackend$property5, strLogPlaybackBackend$property7, strLogPlaybackBackend$property3, strLogPlaybackBackend$property8, strLogPlaybackBackend$property9, zDesktopPlaybackUsesZeroCopy);
                                        if (this.isLinux && !backend.getHasUsableLinuxVideoOutput()) {
                                            Job job2 = this.loadingTimeoutJob;
                                            if (job2 != null) {
                                                Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                                            }
                                            this.activeRestoreTargetMs = -1L;
                                            this.restoreSeekEventReceived = false;
                                            this.restoreUsedPreviousKeyframe = false;
                                            this.playbackPhase = DesktopPlaybackPhase.ERROR;
                                            LibMpvKt.command(mpv, ctx, "stop");
                                            this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, false, false, 0L, 0L, 0L, new PlaybackError(-8, backend.getLinuxFailureMessage()), false, 188));
                                            String str7 = "[MPV-EVT] Rejected PLAYBACK_RESTART without usable video output: context=" + backend.getGpuContext() + " codec=" + backend.getCodec() + " pixfmt=" + backend.getPixelFormat();
                                            PrintStream printStream15 = System.out;
                                        } else {
                                            String hwdec = backend.getHwdec();
                                            if (!scheduleLinuxGpuFallback(mpv, ctx, backend)) {
                                                String accelerationWarning = (!this.isLinux || LinuxVideoAccelerationSupport.INSTANCE.isDirectHardwareDecoder$KawaiiAnimesKMP_composeApp(hwdec)) ? null : LinuxVideoAccelerationSupport.INSTANCE.fallbackWarning$KawaiiAnimesKMP_composeApp(hwdec, this.configuredHwdec);
                                                if (this.isLinux && accelerationWarning == null && this.recommendedDriverWarningShown.compareAndSet(false, true)) {
                                                    LinuxVideoDriverIssue recommendedDriverIssue = LinuxVideoAccelerationSupport.INSTANCE.getRecommendedDriverIssue();
                                                    if (recommendedDriverIssue != null) {
                                                        recommendation = recommendedDriverIssue.getRecommendation();
                                                    } else {
                                                        recommendation = null;
                                                    }
                                                } else {
                                                    recommendation = null;
                                                }
                                                String driverRecommendation = recommendation;
                                                long target2 = this.activeRestoreTargetMs;
                                                Long actual = readPositionMs(mpv, ctx);
                                                if (target2 >= 0 && !this.restoreSeekEventReceived) {
                                                    PrintStream printStream16 = System.out;
                                                } else if (target2 >= 0 && this.restoreSeekEventReceived && actual == null) {
                                                    PrintStream printStream17 = System.out;
                                                } else if (target2 >= 0 && this.restoreSeekEventReceived && actual != null && actual.longValue() > target2 + 500 && !this.restoreUsedPreviousKeyframe) {
                                                    this.restoreUsedPreviousKeyframe = true;
                                                    this.restoreSeekEventReceived = false;
                                                    long safeAnchorMs = RangesKt.coerceAtLeast(target2 - 40000, 0L);
                                                    String str8 = "[MPV-EVT] Exact restore landed late: target=" + target2 + "ms actual=" + target2 + "ms; retrying from safe anchor=" + actual + "ms";
                                                    PrintStream printStream18 = System.out;
                                                    LibMpvKt.command(mpv, ctx, "seek", String.valueOf(safeAnchorMs / 1000.0d), "absolute+keyframes");
                                                } else if (target2 >= 0 && this.restoreSeekEventReceived && actual != null && actual.longValue() > target2 + 500) {
                                                    this.activeRestoreTargetMs = -1L;
                                                    this.restoreSeekEventReceived = false;
                                                    this.restoreUsedPreviousKeyframe = false;
                                                    this.playbackPhase = DesktopPlaybackPhase.SEEKING;
                                                    PrintStream printStream19 = System.out;
                                                    LibMpvKt.command(mpv, ctx, "seek", String.valueOf(0.0d / 1000.0d), "absolute+keyframes");
                                                } else {
                                                    this.activeRestoreTargetMs = -1L;
                                                    Job job3 = this.loadingTimeoutJob;
                                                    if (job3 != null) {
                                                        Job.cancel$default(job3, (CancellationException) null, 1, (Object) null);
                                                    }
                                                    this.restoreSeekEventReceived = false;
                                                    this.restoreUsedPreviousKeyframe = false;
                                                    if (this.playbackPhase == DesktopPlaybackPhase.LOADED || this.playbackPhase == DesktopPlaybackPhase.SEEKING) {
                                                        mpv.mpv_set_property_string(ctx, "pause", "no");
                                                    }
                                                    this.playbackPhase = DesktopPlaybackPhase.ACTIVE;
                                                    this.pausedForCache = false;
                                                    this.seekingInProgress = false;
                                                    this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), isNativePlaying(mpv, ctx), false, false, 0L, 0L, 0L, null, false, 124));
                                                    MutableStateFlow<String> mutableStateFlow = this._warning;
                                                    String str9 = accelerationWarning;
                                                    if (str9 == null) {
                                                        str9 = driverRecommendation;
                                                    }
                                                    mutableStateFlow.setValue(str9);
                                                    Integer num2 = this.currentVideoHeight;
                                                    if (num2 != null) {
                                                        int iIntValue = num2.intValue();
                                                        Integer num3 = this.appliedAnime4KSourceHeight;
                                                        if (num3 == null || num3.intValue() != iIntValue) {
                                                            Anime4KShaderManager.Quality quality = this.currentQuality;
                                                            Anime4KShaderManager.Quality quality2 = !(quality == Anime4KShaderManager.Quality.OFF) ? quality : null;
                                                            if (quality2 == null) {
                                                                quality2 = this.requestedAnime4KQuality;
                                                            }
                                                            Anime4KShaderManager.Quality quality3 = quality2;
                                                            if (quality2 != Anime4KShaderManager.Quality.OFF) {
                                                                BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(quality3, null), 3, (Object) null);
                                                            }
                                                        }
                                                    }
                                                    eventCount++;
                                                }
                                            }
                                        }
                                    } else {
                                        PrintStream printStream20 = System.out;
                                    }
                                    break;
                                case 22:
                                    Pointer data2 = MpvEvent.INSTANCE.getData(event);
                                    if (data2 != null) {
                                        handlePropertyChange(mpv, ctx, data2);
                                        eventCount++;
                                    }
                                    break;
                                default:
                                    if (eventCount < 20) {
                                        String str10 = "[MPV-EVT] event=" + eventId;
                                        PrintStream printStream21 = System.out;
                                    }
                                    eventCount++;
                                    break;
                            }
                        }
                    }
                }
            }
            String str11 = "[MPV-EVT] Event loop ended, events=" + eventCount;
            PrintStream printStream22 = System.out;
        }
        String str12 = "[MPV-EVT] Event loop ended, events=" + eventCount;
        PrintStream printStream23 = System.out;
    }

    private static final String logPlaybackBackend$property(LibMpv $mpv, Pointer $ctx, String name) {
        Pointer value = $mpv.mpv_get_property_string($ctx, name);
        if (value == null) {
            return "unknown";
        }
        try {
            String string = value.getString(0L);
            Intrinsics.checkNotNull(string);
            return string;
        } finally {
            $mpv.mpv_free(value);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final DesktopPlaybackBackend logPlaybackBackend(LibMpv mpv, Pointer ctx) throws NoWhenBranchMatchedException {
        Integer num;
        String codec = logPlaybackBackend$property(mpv, ctx, "video-codec");
        String hwdec = logPlaybackBackend$property(mpv, ctx, "hwdec-current");
        String hwdecInterop = logPlaybackBackend$property(mpv, ctx, "hwdec-interop");
        String gpuContext = logPlaybackBackend$property(mpv, ctx, "current-gpu-context");
        String codecProfile = logPlaybackBackend$property(mpv, ctx, "current-tracks/video/codec-profile");
        String pixelFormat = logPlaybackBackend$property(mpv, ctx, "video-params/pixelformat");
        String hardwarePixelFormat = logPlaybackBackend$property(mpv, ctx, "video-params/hw-pixelformat");
        String videoWidth = logPlaybackBackend$property(mpv, ctx, "video-params/w");
        String videoHeight = logPlaybackBackend$property(mpv, ctx, "video-params/h");
        PlatformPlayer platformPlayer = this;
        Integer intOrNull = StringsKt.toIntOrNull(videoHeight);
        if (intOrNull != null) {
            int it = intOrNull.intValue();
            platformPlayer = platformPlayer;
            num = it > 0 ? intOrNull : null;
        } else {
            num = null;
        }
        platformPlayer.currentVideoHeight = num;
        this.diagnosticDecoderBackend = hwdec;
        if (this.isLinux && !Intrinsics.areEqual(gpuContext, "unknown")) {
            this.diagnosticPresentationMode = "wid-" + gpuContext;
            this.diagnosticPresentationInfo = "libmpv native window embedding (" + gpuContext + ")";
        }
        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
        boolean zeroCopy = PlatformPlayer_desktopKt.desktopPlaybackUsesZeroCopy(DesktopPlatform.getOperatingSystem(), gpuContext, hwdec);
        String signature = gpuContext + "|" + codec + "|" + codecProfile + "|" + videoWidth + "|" + videoHeight + "|" + hwdec + "|" + hwdecInterop + "|" + pixelFormat + "|" + hardwarePixelFormat + "|" + zeroCopy;
        if (!Intrinsics.areEqual(signature, this.lastLoggedPlaybackBackend)) {
            this.lastLoggedPlaybackBackend = signature;
            String str = "[MPV-DECODER] context=" + gpuContext + " codec=" + codec + " profile=" + codecProfile + " size=" + videoWidth + "x" + videoHeight + " pixfmt=" + pixelFormat + " hw-pixfmt=" + hardwarePixelFormat + " hwdec=" + hwdec + " interop=" + hwdecInterop + " zero-copy=" + zeroCopy;
            PrintStream printStream = System.out;
        }
        return new DesktopPlaybackBackend(codec, hwdec, gpuContext, pixelFormat, codecProfile, hardwarePixelFormat, hwdecInterop, videoWidth, videoHeight, zeroCopy);
    }

    private final Long readPositionMs(LibMpv mpv, Pointer ctx) {
        Double doubleProperty = readDoubleProperty(mpv, ctx, "playback-time");
        if (doubleProperty == null) {
            return null;
        }
        return Long.valueOf((long) (doubleProperty.doubleValue() * 1000.0d));
    }

    private static Double readDoubleProperty(LibMpv mpv, Pointer ctx, String name) {
        Pointer value = mpv.mpv_get_property_string(ctx, name);
        if (value == null) {
            return null;
        }
        try {
            String string = value.getString(0L);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return StringsKt.toDoubleOrNull(string);
        } finally {
            mpv.mpv_free(value);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v52, types: [com.darkdeveloper.kawaiianimes.ui.player.mpv.LibMpv] */
    private final void destroyNativeSession(LibMpv mpv, Pointer ctx) throws ExecutionException, InterruptedException {
        ?? r0 = this;
        r0.isInitialized = false;
        try {
            r0 = mpv;
            r0.mpv_wakeup(ctx);
        } catch (Throwable th) {
            String str = "[MPV] mpv_wakeup failed: " + r0.getMessage();
            PrintStream printStream = System.out;
        }
        synchronized (this.eventWaitLock) {
            Unit unit = Unit.INSTANCE;
        }
        Job job = this.eventJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.eventJob = null;
        if (this.isMac) {
            this.renderActive = false;
            SendChannel sendChannel = this.renderFrameSignal;
            if (sendChannel != null) {
                SendChannel.close$default(sendChannel, (Throwable) null, 1, (Object) null);
            }
            this.renderFrameSignal = null;
            Job job2 = this.renderJob;
            this.renderJob = null;
            if (job2 != null) {
                BuildersKt.runBlockingK$default((CoroutineContext) null, new C04011(job2, null), 1, (Object) null);
            }
            Pointer pointer = this.renderContext;
            GlContextBridge glContextBridge = this.glContext;
            ExecutorService executorService = this.glExecutor;
            if (pointer == null || glContextBridge == null || executorService == null) {
                if (pointer != null) {
                    mpv.mpv_render_context_free(pointer);
                }
                if (glContextBridge != null) {
                    glContextBridge.destroy();
                }
            } else {
                executorService.submit(() -> {
                    destroyFallbackRenderer$lambda$0(r1, r2, r3);
                }).get();
            }
            if (executorService != null) {
                executorService.shutdown();
            }
            this.renderContext = null;
            this.glContext = null;
            this.glExecutor = null;
            this.glCallbackRef = null;
            this.updateCallbackRef = null;
        }
        this.mpvHandle = null;
        this.lib = null;
        mpv.mpv_terminate_destroy(ctx);
    }

    private static boolean isNativePlaying(LibMpv mpv, Pointer ctx) {
        Pointer pause = mpv.mpv_get_property_string(ctx, "pause");
        if (pause == null) {
            return false;
        }
        try {
            return Intrinsics.areEqual(pause.getString(0L), "no");
        } finally {
            mpv.mpv_free(pause);
        }
    }

    private final void handlePlaybackEof(LibMpv mpv, Pointer ctx) {
        PlaybackState playback = (PlaybackState) this._state.getValue();
        if (playback.isEnded() || this.playbackPhase == DesktopPlaybackPhase.ERROR || hasFailedHlsSource()) {
            return;
        }
        Job job = this.loadingTimeoutJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Long positionMs = readPositionMs(mpv, ctx);
        long positionMs2 = positionMs != null ? positionMs.longValue() : playback.getPositionMs();
        Double doubleProperty = readDoubleProperty(mpv, ctx, "duration");
        long nativeDurationMs = doubleProperty != null ? (long) (doubleProperty.doubleValue() * 1000.0d) : 0L;
        long durationMs = Math.max(playback.getDurationMs(), nativeDurationMs);
        DesktopPlaybackRequest desktopPlaybackRequest = this.activePlaybackRequest;
        boolean z = (desktopPlaybackRequest == null || desktopPlaybackRequest.isOffline()) ? false : true;
        if (!(z && durationMs - positionMs2 > 1500)) {
            this._state.setValue(PlaybackState.copy$default$5b8a5aa(playback, false, false, true, 0L, 0L, 0L, null, false, 248));
            return;
        }
        this.playbackPhase = DesktopPlaybackPhase.ERROR;
        String message = "La fuente HLS terminó antes de tiempo (" + positionMs2 + " ms de " + positionMs2 + " ms)";
        String str = "[MPV-EVT] " + message;
        PrintStream printStream = System.out;
        this._state.setValue(PlaybackState.copy$default$5b8a5aa(playback, false, false, false, positionMs2, durationMs, 0L, new PlaybackError(-100, message), false, 160));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void handlePropertyChange(LibMpv mpv, Pointer ctx, Pointer propPtr) {
        String name = MpvEventProperty.INSTANCE.getName(propPtr);
        if (name == null) {
        }
        switch (name.hashCode()) {
            case -2104149808:
                if (name.equals("demuxer-cache-duration")) {
                    Double doubleValue = MpvEventProperty.INSTANCE.getDoubleValue(propPtr);
                    if (doubleValue != null) {
                        double sec = doubleValue.doubleValue();
                        this.currentCacheDurationSec = sec;
                    }
                    break;
                }
                break;
            case -1992012396:
                if (name.equals("duration")) {
                    Double doubleValue2 = MpvEventProperty.INSTANCE.getDoubleValue(propPtr);
                    if (doubleValue2 != null) {
                        double sec2 = doubleValue2.doubleValue();
                        this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, false, false, 0L, (long) (sec2 * 1000.0d), 0L, null, false, 239));
                    }
                    break;
                }
                break;
            case -965265601:
                if (name.equals("playback-time")) {
                    Double doubleValue3 = MpvEventProperty.INSTANCE.getDoubleValue(propPtr);
                    if (doubleValue3 != null) {
                        long posMs = (long) (doubleValue3.doubleValue() * 1000.0d);
                        long nowNs = System.nanoTime();
                        if (nowNs - this.lastPositionStatePublishNs >= 250000000) {
                            this.lastPositionStatePublishNs = nowNs;
                            long bufMs = posMs + ((long) (this.currentCacheDurationSec * 1000.0d));
                            this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, false, false, posMs, 0L, bufMs, null, false, 215));
                            break;
                        }
                    }
                }
                break;
            case 106440182:
                if (name.equals("pause")) {
                    Boolean flagValue = MpvEventProperty.INSTANCE.getFlagValue(propPtr);
                    if (flagValue != null) {
                        boolean paused = flagValue.booleanValue();
                        this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), (paused || this.pausedForCache) ? false : true, false, false, 0L, 0L, 0L, null, isRebufferingOnline(!paused), 126));
                    }
                    break;
                }
                break;
            case 1029320607:
                if (name.equals("paused-for-cache")) {
                    Boolean flagValue2 = MpvEventProperty.INSTANCE.getFlagValue(propPtr);
                    if (flagValue2 != null) {
                        this.pausedForCache = flagValue2.booleanValue();
                        if (this.pausedForCache) {
                            PrintStream printStream = System.out;
                            this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, true, false, 0L, 0L, 0L, null, isRebufferingOnline(isNativePlaying(mpv, ctx)), 124));
                            break;
                        } else if (!this.seekingInProgress && this.playbackPhase == DesktopPlaybackPhase.ACTIVE) {
                            PrintStream printStream2 = System.out;
                            this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), isNativePlaying(mpv, ctx), false, false, 0L, 0L, 0L, null, false, 124));
                            break;
                        }
                    }
                }
                break;
            case 1079051649:
                if (name.equals("eof-reached")) {
                    Boolean flagValue3 = MpvEventProperty.INSTANCE.getFlagValue(propPtr);
                    if (flagValue3 != null && flagValue3.booleanValue()) {
                        handlePlaybackEof(mpv, ctx);
                        break;
                    }
                }
                break;
            case 1971820138:
                if (name.equals("seeking")) {
                    Boolean flagValue4 = MpvEventProperty.INSTANCE.getFlagValue(propPtr);
                    if (flagValue4 != null) {
                        this.seekingInProgress = flagValue4.booleanValue();
                        if (this.seekingInProgress) {
                            this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 125));
                            break;
                        } else if (!this.pausedForCache && this.playbackPhase == DesktopPlaybackPhase.ACTIVE) {
                            this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), isNativePlaying(mpv, ctx), false, false, 0L, 0L, 0L, null, false, 124));
                            break;
                        }
                    }
                }
                break;
        }
    }

    private final boolean isRebufferingOnline(boolean playbackRequested) {
        if (!playbackRequested || !this.pausedForCache || this.seekingInProgress || this.playbackPhase != DesktopPlaybackPhase.ACTIVE) {
            return false;
        }
        DesktopPlaybackRequest desktopPlaybackRequest = this.activePlaybackRequest;
        boolean z = (desktopPlaybackRequest == null || desktopPlaybackRequest.isOffline()) ? false : true;
        return z;
    }

    private static void applyNetworkHeaders(LibMpv mpv, Pointer ctx, String streamUrl, Map<String, String> headers) {
        boolean z;
        Map<String, String> mapPlaybackHeaders = StreamingRequestPolicy.INSTANCE.playbackHeaders(streamUrl, headers, StreamingClientProfile.MOBILE);
        String cleanUa = StringsKt.replace$default("Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1", ",", "", false, 4, (Object) null);
        mpv.mpv_set_property_string(ctx, "user-agent", cleanUa);
        String str = null;
        for (Map.Entry<String, String> entry : mapPlaybackHeaders.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String lowerCase = key.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!Intrinsics.areEqual(lowerCase, "referer")) {
                String lowerCase2 = key.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase2, "referrer")) {
                }
            }
            str = value;
            mpv.mpv_set_property_string(ctx, "referrer", value);
        }
        Map fullMap = MapsKt.toMutableMap(mapPlaybackHeaders);
        Iterable $this$none$iv = fullMap.keySet();
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (StringsKt.equals((String) it.next(), "User-Agent", true)) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        if (z) {
            fullMap.put("User-Agent", cleanUa);
        }
        fullMap.put("Connection", "close");
        if (!fullMap.isEmpty()) {
            String headerFields = CollectionsKt.joinToString$default(fullMap.entrySet(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, PlatformPlayer::applyNetworkHeaders$lambda$2, 30, (Object) null);
            mpv.mpv_set_property_string(ctx, "http-header-fields", headerFields);
        }
        StringBuilder $this$applyNetworkHeaders_u24lambda_u243 = new StringBuilder();
        String ref = str;
        if (ref != null) {
            $this$applyNetworkHeaders_u24lambda_u243.append("Referer: " + StringsKt.replace$default(ref, ",", "%2C", false, 4, (Object) null) + "\r\n");
        }
        $this$applyNetworkHeaders_u24lambda_u243.append("Accept: */*\r\n");
        $this$applyNetworkHeaders_u24lambda_u243.append("Connection: close\r\n");
        String escapedHeaders = StringsKt.replace$default($this$applyNetworkHeaders_u24lambda_u243.toString(), ",", "\\,", false, 4, (Object) null);
        String lavfOptions = "user_agent=" + cleanUa + ",http_persistent=0,headers=" + escapedHeaders;
        mpv.mpv_set_property_string(ctx, "demuxer-lavf-o", lavfOptions);
        mpv.mpv_set_property_string(ctx, "stream-lavf-o", lavfOptions);
        String str2 = "[MPV-NET] Request headers applied (" + fullMap.size() + " fields)";
        PrintStream printStream = System.out;
    }

    private static final CharSequence applyNetworkHeaders$lambda$2(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + ": " + StringsKt.replace$default((String) it.getValue(), ",", "\\,", false, 4, (Object) null);
    }

    private final boolean hasFailedHlsSource() {
        DesktopPlaybackRequest desktopPlaybackRequest = this.activePlaybackRequest;
        boolean z = (desktopPlaybackRequest == null || desktopPlaybackRequest.isOffline()) ? false : true;
        return z && this.hlsProxy.getSourceHasFailed$KawaiiAnimesKMP_composeApp();
    }

    private final void installProxyFailureHandler(long generation) {
        this.hlsProxy.setOnSourceFailed((v2) -> {
            return installProxyFailureHandler$lambda$0(r1, r2, v2);
        });
    }

    private static final Unit installProxyFailureHandler$lambda$0(PlatformPlayer this$0, long $generation, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this$0.isPlaybackGenerationCurrent($generation)) {
            return Unit.INSTANCE;
        }
        BuildersKt.launch$default(this$0.scope, Dispatchers.getIO(), (CoroutineStart) null, new PlatformPlayer$installProxyFailureHandler$1$1(this$0, $generation, message, null), 2, (Object) null);
        return Unit.INSTANCE;
    }

    private void prepare(String url, Map<String, String> headers, boolean isOffline, long startPositionMs, boolean bypassCache) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        prepareInternal(url, headers, isOffline, startPositionMs, bypassCache, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareInternal(String url, Map<String, String> headers, boolean isOffline, long startPositionMs, boolean bypassCache, boolean resetLinuxGpuRoutes) {
        LinuxVideoDriverIssue issue;
        if (this.nativePlaybackDisabledForTests) {
            this._state.setValue(new PlaybackState(false, true, false, 0L, 0L, 0L, null, false, 253));
            return;
        }
        this.activePlaybackRequest = new DesktopPlaybackRequest(url, MapsKt.toMap(headers), isOffline, startPositionMs, bypassCache);
        if (this.isLinux && resetLinuxGpuRoutes) {
            Job job = this.linuxGpuFallbackJob;
            if (job != null) {
                Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.linuxGpuFallbackJob = null;
            synchronized (this.lifecycleLock) {
                this.attemptedLinuxVulkanDevices.clear();
                if (!this.isInitialized) {
                    this.discoveredLinuxVulkanDevices.clear();
                    this.selectedLinuxVulkanDevice = null;
                    this.linuxPlaybackRouteOverride = null;
                }
                Unit unit = Unit.INSTANCE;
            }
            this.linuxGpuFallbackInProgress.set(false);
        }
        if (this.isLinux && (issue = LinuxVideoAccelerationSupport.INSTANCE.getMissingDriverIssue()) != null) {
            this._state.setValue(new PlaybackState(false, false, false, 0L, 0L, 0L, new PlaybackError(-7, issue.getMessage()), false, 189));
            return;
        }
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "prepare: " + url + " (" + headers.size() + " headers)";
        }
        long generation = this.playbackGeneration.incrementAndGet();
        cancelAnime4KPerformanceMeasurement(false);
        this.currentVideoHeight = null;
        this.appliedAnime4KSourceHeight = null;
        Job job2 = this.prepareJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.swapJob;
        if (job3 != null) {
            Job.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        Job job4 = this.loadingTimeoutJob;
        if (job4 != null) {
            Job.cancel$default(job4, (CancellationException) null, 1, (Object) null);
        }
        this._state.setValue(new PlaybackState(false, true, false, 0L, 0L, 0L, null, false, 253));
        this.prepareJob = BuildersKt.launch$default(this.scope, Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass4(generation, isOffline, headers, bypassCache, url, startPositionMs, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$prepareInternal$4, reason: invalid class name */
    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$prepareInternal$4.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {1844, 1850, 1921}, nl = {1845, 1851, 1922}, i = {1, 1, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "I$0", "J$0"}, n = {"mpv", "ctx", "mpv", "ctx", "safeUrl", "isHlsSource", "target"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$prepareInternal$4", v = 2)
    @SourceDebugExtension({"SMAP\nPlatformPlayer.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformPlayer.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$prepareInternal$4\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2613:1\n133#2,2:2614\n135#2:2625\n164#2,2:2627\n166#2:2638\n31#3,9:2616\n31#3,9:2629\n1#4:2626\n*S KotlinDebug\n*F\n+ 1 PlatformPlayer.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$prepareInternal$4\n*L\n1851#1:2614,2\n1851#1:2625\n1932#1:2627,2\n1932#1:2638\n1851#1:2616,9\n1932#1:2629,9\n*E\n"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private LibMpv L$0$5f790d9c;
        private Pointer L$1$5f790d9c;
        private Object L$2;
        private int I$0;
        private long J$0;
        private int label;
        private /* synthetic */ long $generation;
        private /* synthetic */ boolean $isOffline;
        private /* synthetic */ Map<String, String> $headers;
        private /* synthetic */ boolean $bypassCache;
        private /* synthetic */ String $url;
        private /* synthetic */ long $startPositionMs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(long $generation, boolean $isOffline, Map<String, String> map, boolean $bypassCache, String $url, long $startPositionMs, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.$isOffline = $isOffline;
            this.$headers = map;
            this.$bypassCache = $bypassCache;
            this.$url = $url;
            this.$startPositionMs = $startPositionMs;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlatformPlayer.this.new AnonymousClass4(this.$generation, this.$isOffline, this.$headers, this.$bypassCache, this.$url, this.$startPositionMs, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:113:0x0387 A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:115:0x038b A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:117:0x0397 A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:119:0x03dc  */
        /* JADX WARN: Code duplicated, block: B:125:0x0414 A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:127:0x0418 A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:131:0x043d A[Catch: all -> 0x047a, CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #1 {, blocks: (B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470), top: B:151:0x0433, outer: #4 }] */
        /* JADX WARN: Code duplicated, block: B:151:0x0433 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:153:0x0202 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:21:0x0079 A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x007d A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x008a A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x008e A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:36:0x00db A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0116 A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x011a A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x0121 A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:45:0x012e A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0166 A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x017c A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x0191  */
        /* JADX WARN: Code duplicated, block: B:56:0x01a6 A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x01aa A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x01b1 A[Catch: CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #4 {CancellationException -> 0x0482, Exception -> 0x0485, blocks: (B:5:0x002c, B:11:0x004e, B:13:0x0057, B:15:0x005b, B:17:0x0069, B:19:0x006d, B:21:0x0079, B:23:0x007d, B:25:0x008a, B:27:0x008e, B:34:0x00d5, B:36:0x00db, B:37:0x0108, B:39:0x0116, B:41:0x011a, B:43:0x0121, B:45:0x012e, B:46:0x0138, B:48:0x0174, B:50:0x017c, B:54:0x0196, B:56:0x01a6, B:58:0x01aa, B:60:0x01b1, B:62:0x01c5, B:63:0x0201, B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353, B:104:0x0359, B:111:0x0365, B:113:0x0387, B:115:0x038b, B:117:0x0397, B:123:0x0406, B:125:0x0414, B:127:0x0418, B:128:0x0432, B:129:0x0433, B:131:0x043d, B:133:0x0449, B:134:0x0470, B:135:0x0476, B:139:0x047e, B:141:0x0481, B:108:0x0361, B:110:0x0364, B:47:0x0166, B:10:0x0049, B:33:0x00d0, B:122:0x0402), top: B:155:0x0009, inners: #1, #3 }] */
        /* JADX WARN: Code duplicated, block: B:61:0x01c3  */
        /* JADX WARN: Code duplicated, block: B:66:0x020c A[Catch: all -> 0x035d, CancellationException -> 0x0482, Exception -> 0x0485, TryCatch #3 {, blocks: (B:64:0x0202, B:66:0x020c, B:68:0x0218, B:73:0x0229, B:78:0x0244, B:86:0x0262, B:90:0x0294, B:96:0x02aa, B:98:0x02b4, B:102:0x02c7, B:103:0x0353), top: B:153:0x0202, outer: #4 }] */
        /* JADX WARN: Code duplicated, block: B:70:0x0221  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v106 */
        /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v2, types: [int] */
        /* JADX WARN: Type inference failed for: r0v54 */
        public final Object invokeSuspend(Object $result) {
            long target;
            Pointer ctx;
            LibMpv mpv;
            Object objWithTimeoutOrNull;
            Object objEnsureInitialized;
            PlatformPlayer platformPlayer;
            long j;
            Object objReplace$default;
            Object $result2;
            int i;
            int i2;
            String str;
            PlatformPlayer platformPlayer2;
            long j2;
            LibMpv libMpv;
            Pointer pointer;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r0 = this.label;
            try {
                switch (r0) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        objEnsureInitialized = PlatformPlayer.this.ensureInitialized(this.$generation, (Continuation) this);
                        if (objEnsureInitialized == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!((Boolean) objEnsureInitialized).booleanValue() && PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                            libMpv = PlatformPlayer.this.lib;
                            if (libMpv == null) {
                                return Unit.INSTANCE;
                            }
                            mpv = libMpv;
                            pointer = PlatformPlayer.this.mpvHandle;
                            if (pointer == null) {
                                return Unit.INSTANCE;
                            }
                            ctx = pointer;
                            this.L$0$5f790d9c = mpv;
                            this.L$1$5f790d9c = ctx;
                            this.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(1000L, new AnonymousClass1(PlatformPlayer.this, null), (Continuation) this);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (((Unit) objWithTimeoutOrNull) == null) {
                                BaseLogger baseLogger = PlatformPlayer.this.log;
                                baseLogger.getTag();
                                BaseLogger this_$iv$iv = baseLogger;
                                this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn);
                            }
                            if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                                return Unit.INSTANCE;
                            }
                            if (this.$isOffline) {
                                objReplace$default = StringsKt.replace$default(this.$url, "\\", "/", false, 4, (Object) null);
                            } else {
                                if (!PlatformPlayer.this.hlsProxy.isRunning()) {
                                    PlatformPlayer.this.hlsProxy.start();
                                }
                                PlatformPlayer.this.hlsProxy.updateHeaders(this.$headers, this.$bypassCache);
                                PlatformPlayer.access$installProxyFailureHandler(PlatformPlayer.this, this.$generation);
                                objReplace$default = PlatformPlayer.this.hlsProxy.proxyUrl(this.$url);
                            }
                            $result2 = objReplace$default;
                            if (this.$isOffline || StringsKt.endsWith(StringsKt.substringBefore$default(this.$url, '?', (String) null, 2, (Object) null), ".m3u8", true)) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            i2 = i;
                            if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                                return Unit.INSTANCE;
                            }
                            if (this.$isOffline) {
                                str = "local";
                            } else {
                                str = "via proxy :" + PlatformPlayer.this.hlsProxy.getPort();
                            }
                            String str2 = "[MPV] loadfile: " + str;
                            PrintStream printStream = System.out;
                            Object obj = PlatformPlayer.this.lifecycleLock;
                            platformPlayer2 = PlatformPlayer.this;
                            j2 = this.$generation;
                            boolean z = this.$isOffline;
                            String str3 = this.$url;
                            Map<String, String> map = this.$headers;
                            long j3 = this.$startPositionMs;
                            r0 = obj;
                            synchronized (r0) {
                                if (!platformPlayer2.isPlaybackGenerationCurrent(j2) && Intrinsics.areEqual(platformPlayer2.mpvHandle, ctx) && platformPlayer2.lib == mpv) {
                                    if (!z) {
                                        PlatformPlayer.access$applyNetworkHeaders(platformPlayer2, mpv, ctx, str3, map);
                                    }
                                    int seekOffsetResult = mpv.mpv_set_property_string(ctx, "hr-seek-demuxer-offset", i2 != 0 ? "20" : "0");
                                    String str4 = "[MPV] restore demuxer offset=" + (i2 != 0 ? (char) 20 : (char) 0) + "s (result=" + seekOffsetResult + ", hls=" + (i2 != 0) + ")";
                                    PrintStream printStream2 = System.out;
                                    platformPlayer2.pendingRestoreSeekMs = -1L;
                                    Long lBoxLong = Boxing.boxLong(j3);
                                    long it = lBoxLong.longValue();
                                    Long l = Boxing.boxBoolean((it > 0L ? 1 : (it == 0L ? 0 : -1)) > 0).booleanValue() ? lBoxLong : null;
                                    platformPlayer2.activeRestoreTargetMs = l != null ? l.longValue() : -1L;
                                    platformPlayer2.restoreSeekEventReceived = platformPlayer2.activeRestoreTargetMs >= 0;
                                    platformPlayer2.restoreUsedPreviousKeyframe = false;
                                    platformPlayer2.playbackPhase = DesktopPlaybackPhase.PREPARING;
                                    mpv.mpv_set_property_string(ctx, "start", String.valueOf(RangesKt.coerceAtLeast(j3, 0L) / 1000.0d));
                                    mpv.mpv_set_property_string(ctx, "pause", "yes");
                                    LibMpvKt.command(mpv, ctx, "loadfile", $result2, "replace");
                                    LibMpvKt.command(mpv, ctx, "change-list", "glsl-shaders", "clr", "");
                                    platformPlayer2.currentQuality = Anime4KShaderManager.Quality.OFF;
                                    platformPlayer2._effectiveAnime4KQuality.setValue("OFF");
                                }
                                Unit unit = Unit.INSTANCE;
                            }
                            PlatformPlayer.this.armLoadingTimeout(this.$generation, this.$isOffline, mpv, ctx, false);
                            if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                                return Unit.INSTANCE;
                            }
                            if (PlatformPlayer.this.pendingSeekMs >= 0) {
                                target = PlatformPlayer.this.pendingSeekMs;
                                PlatformPlayer.this.pendingSeekMs = -1L;
                                this.L$0$5f790d9c = mpv;
                                this.L$1$5f790d9c = ctx;
                                this.L$2 = SpillingKt.nullOutSpilledVariable($result2);
                                this.I$0 = i2;
                                this.J$0 = target;
                                this.label = 3;
                                if (DelayKt.delay(500L, (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                                    return Unit.INSTANCE;
                                }
                                Object obj2 = PlatformPlayer.this.lifecycleLock;
                                platformPlayer = PlatformPlayer.this;
                                j = this.$generation;
                                r0 = obj2;
                                synchronized (r0) {
                                    if (platformPlayer.isPlaybackGenerationCurrent(j) && Intrinsics.areEqual(platformPlayer.mpvHandle, ctx)) {
                                        LibMpvKt.command(mpv, ctx, "seek", String.valueOf(target / 1000.0d), "absolute+exact");
                                    }
                                    Unit unit2 = Unit.INSTANCE;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        objEnsureInitialized = $result;
                        if (!((Boolean) objEnsureInitialized).booleanValue()) {
                            return Unit.INSTANCE;
                        }
                        libMpv = PlatformPlayer.this.lib;
                        if (libMpv == null) {
                            return Unit.INSTANCE;
                        }
                        mpv = libMpv;
                        pointer = PlatformPlayer.this.mpvHandle;
                        if (pointer == null) {
                            return Unit.INSTANCE;
                        }
                        ctx = pointer;
                        this.L$0$5f790d9c = mpv;
                        this.L$1$5f790d9c = ctx;
                        this.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(1000L, new AnonymousClass1(PlatformPlayer.this, null), (Continuation) this);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Unit) objWithTimeoutOrNull) == null) {
                            BaseLogger baseLogger2 = PlatformPlayer.this.log;
                            baseLogger2.getTag();
                            BaseLogger this_$iv$iv2 = baseLogger2;
                            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn);
                        }
                        if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                            return Unit.INSTANCE;
                        }
                        if (this.$isOffline) {
                            if (!PlatformPlayer.this.hlsProxy.isRunning()) {
                                PlatformPlayer.this.hlsProxy.start();
                            }
                            PlatformPlayer.this.hlsProxy.updateHeaders(this.$headers, this.$bypassCache);
                            PlatformPlayer.access$installProxyFailureHandler(PlatformPlayer.this, this.$generation);
                            objReplace$default = PlatformPlayer.this.hlsProxy.proxyUrl(this.$url);
                        } else {
                            objReplace$default = StringsKt.replace$default(this.$url, "\\", "/", false, 4, (Object) null);
                        }
                        $result2 = objReplace$default;
                        if (this.$isOffline) {
                            i = 1;
                        } else {
                            i = 1;
                        }
                        i2 = i;
                        if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                            return Unit.INSTANCE;
                        }
                        if (this.$isOffline) {
                            str = "via proxy :" + PlatformPlayer.this.hlsProxy.getPort();
                        } else {
                            str = "local";
                        }
                        String str5 = "[MPV] loadfile: " + str;
                        PrintStream printStream3 = System.out;
                        Object obj3 = PlatformPlayer.this.lifecycleLock;
                        platformPlayer2 = PlatformPlayer.this;
                        j2 = this.$generation;
                        boolean z2 = this.$isOffline;
                        String str6 = this.$url;
                        Map<String, String> map2 = this.$headers;
                        long j4 = this.$startPositionMs;
                        r0 = obj3;
                        synchronized (r0) {
                            if (!platformPlayer2.isPlaybackGenerationCurrent(j2)) {
                            }
                            Unit unit3 = Unit.INSTANCE;
                            PlatformPlayer.this.armLoadingTimeout(this.$generation, this.$isOffline, mpv, ctx, false);
                            if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                                return Unit.INSTANCE;
                            }
                            if (PlatformPlayer.this.pendingSeekMs >= 0) {
                                target = PlatformPlayer.this.pendingSeekMs;
                                PlatformPlayer.this.pendingSeekMs = -1L;
                                this.L$0$5f790d9c = mpv;
                                this.L$1$5f790d9c = ctx;
                                this.L$2 = SpillingKt.nullOutSpilledVariable($result2);
                                this.I$0 = i2;
                                this.J$0 = target;
                                this.label = 3;
                                if (DelayKt.delay(500L, (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                                    return Unit.INSTANCE;
                                }
                                Object obj4 = PlatformPlayer.this.lifecycleLock;
                                platformPlayer = PlatformPlayer.this;
                                j = this.$generation;
                                r0 = obj4;
                                synchronized (r0) {
                                    if (platformPlayer.isPlaybackGenerationCurrent(j)) {
                                        LibMpvKt.command(mpv, ctx, "seek", String.valueOf(target / 1000.0d), "absolute+exact");
                                    }
                                    Unit unit4 = Unit.INSTANCE;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    case 2:
                        ctx = this.L$1$5f790d9c;
                        mpv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        objWithTimeoutOrNull = $result;
                        if (((Unit) objWithTimeoutOrNull) == null) {
                            BaseLogger baseLogger3 = PlatformPlayer.this.log;
                            baseLogger3.getTag();
                            BaseLogger this_$iv$iv3 = baseLogger3;
                            this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Warn);
                        }
                        if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                            return Unit.INSTANCE;
                        }
                        if (this.$isOffline) {
                            if (!PlatformPlayer.this.hlsProxy.isRunning()) {
                                PlatformPlayer.this.hlsProxy.start();
                            }
                            PlatformPlayer.this.hlsProxy.updateHeaders(this.$headers, this.$bypassCache);
                            PlatformPlayer.access$installProxyFailureHandler(PlatformPlayer.this, this.$generation);
                            objReplace$default = PlatformPlayer.this.hlsProxy.proxyUrl(this.$url);
                        } else {
                            objReplace$default = StringsKt.replace$default(this.$url, "\\", "/", false, 4, (Object) null);
                        }
                        $result2 = objReplace$default;
                        if (this.$isOffline) {
                            i = 1;
                        } else {
                            i = 1;
                        }
                        i2 = i;
                        if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                            return Unit.INSTANCE;
                        }
                        if (this.$isOffline) {
                            str = "via proxy :" + PlatformPlayer.this.hlsProxy.getPort();
                        } else {
                            str = "local";
                        }
                        String str7 = "[MPV] loadfile: " + str;
                        PrintStream printStream4 = System.out;
                        Object obj5 = PlatformPlayer.this.lifecycleLock;
                        platformPlayer2 = PlatformPlayer.this;
                        j2 = this.$generation;
                        boolean z3 = this.$isOffline;
                        String str8 = this.$url;
                        Map<String, String> map3 = this.$headers;
                        long j5 = this.$startPositionMs;
                        r0 = obj5;
                        synchronized (r0) {
                            if (!platformPlayer2.isPlaybackGenerationCurrent(j2)) {
                            }
                            Unit unit5 = Unit.INSTANCE;
                            PlatformPlayer.this.armLoadingTimeout(this.$generation, this.$isOffline, mpv, ctx, false);
                            if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                                return Unit.INSTANCE;
                            }
                            if (PlatformPlayer.this.pendingSeekMs >= 0) {
                                target = PlatformPlayer.this.pendingSeekMs;
                                PlatformPlayer.this.pendingSeekMs = -1L;
                                this.L$0$5f790d9c = mpv;
                                this.L$1$5f790d9c = ctx;
                                this.L$2 = SpillingKt.nullOutSpilledVariable($result2);
                                this.I$0 = i2;
                                this.J$0 = target;
                                this.label = 3;
                                if (DelayKt.delay(500L, (Continuation) this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                                    return Unit.INSTANCE;
                                }
                                Object obj6 = PlatformPlayer.this.lifecycleLock;
                                platformPlayer = PlatformPlayer.this;
                                j = this.$generation;
                                r0 = obj6;
                                synchronized (r0) {
                                    if (platformPlayer.isPlaybackGenerationCurrent(j)) {
                                        LibMpvKt.command(mpv, ctx, "seek", String.valueOf(target / 1000.0d), "absolute+exact");
                                    }
                                    Unit unit6 = Unit.INSTANCE;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    case 3:
                        target = this.J$0;
                        int i3 = this.I$0;
                        ctx = this.L$1$5f790d9c;
                        mpv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure($result);
                        if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                            return Unit.INSTANCE;
                        }
                        Object obj7 = PlatformPlayer.this.lifecycleLock;
                        platformPlayer = PlatformPlayer.this;
                        j = this.$generation;
                        r0 = obj7;
                        synchronized (r0) {
                            if (platformPlayer.isPlaybackGenerationCurrent(j)) {
                                LibMpvKt.command(mpv, ctx, "seek", String.valueOf(target / 1000.0d), "absolute+exact");
                            }
                            Unit unit7 = Unit.INSTANCE;
                            return Unit.INSTANCE;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e) {
                throw r0;
            } catch (Exception e2) {
                BaseLogger baseLogger4 = PlatformPlayer.this.log;
                baseLogger4.getTag();
                BaseLogger this_$iv$iv4 = baseLogger4;
                this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Error);
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$prepareInternal$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$prepareInternal$4$1.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {1850}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$prepareInternal$4$1", v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            private /* synthetic */ PlatformPlayer this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PlatformPlayer $receiver, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = $receiver;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                        if (this.this$0.mpvReady.await((Continuation) this) == coroutine_suspended) {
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

    public static /* synthetic */ void swapUrl$default$5b19468(PlatformPlayer platformPlayer, String str, Map map, boolean z, int i) {
        Pointer pointer;
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(map, "headers");
        long jIncrementAndGet = platformPlayer.playbackGeneration.incrementAndGet();
        platformPlayer.cancelAnime4KPerformanceMeasurement(false);
        platformPlayer.currentVideoHeight = null;
        platformPlayer.appliedAnime4KSourceHeight = null;
        Job job = platformPlayer.prepareJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = platformPlayer.swapJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        LibMpv libMpv = platformPlayer.lib;
        if (libMpv == null || (pointer = platformPlayer.mpvHandle) == null) {
            return;
        }
        synchronized (platformPlayer.lifecycleLock) {
            if (platformPlayer.isPlaybackGenerationCurrent(jIncrementAndGet) && platformPlayer.mpvHandle == pointer && platformPlayer.lib == libMpv) {
                Long positionMs = platformPlayer.readPositionMs(libMpv, pointer);
                long jLongValue = positionMs != null ? positionMs.longValue() : ((PlaybackState) platformPlayer._state.getValue()).getPositionMs();
                platformPlayer.activePlaybackRequest = new DesktopPlaybackRequest(str, MapsKt.toMap(map), false, jLongValue, false);
                if (platformPlayer.isLinux) {
                    synchronized (platformPlayer.lifecycleLock) {
                        platformPlayer.attemptedLinuxVulkanDevices.clear();
                        Unit unit = Unit.INSTANCE;
                    }
                    platformPlayer.linuxGpuFallbackInProgress.set(false);
                }
                platformPlayer.pendingRestoreSeekMs = -1L;
                Long lValueOf = Long.valueOf(jLongValue);
                Long l = (lValueOf.longValue() > 0L ? 1 : (lValueOf.longValue() == 0L ? 0 : -1)) > 0 ? lValueOf : null;
                platformPlayer.activeRestoreTargetMs = l != null ? l.longValue() : -1L;
                platformPlayer.restoreSeekEventReceived = platformPlayer.activeRestoreTargetMs >= 0;
                platformPlayer.restoreUsedPreviousKeyframe = false;
                platformPlayer.playbackPhase = DesktopPlaybackPhase.PREPARING;
                platformPlayer.pausedForCache = false;
                platformPlayer.seekingInProgress = false;
                platformPlayer._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) platformPlayer._state.getValue(), false, false, false, 0L, 0L, 0L, null, false, 127));
                platformPlayer.swapJob = BuildersKt.launch$default(platformPlayer.scope, Dispatchers.getIO(), (CoroutineStart) null, platformPlayer.new AnonymousClass3(jIncrementAndGet, false, map, str, libMpv, pointer, jLongValue, null), 2, (Object) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$swapUrl$3, reason: invalid class name */
    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$swapUrl$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$swapUrl$3", v = 2)
    @SourceDebugExtension({"SMAP\nPlatformPlayer.desktop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformPlayer.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$swapUrl$3\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,2613:1\n164#2,2:2614\n166#2:2625\n31#3,9:2616\n*S KotlinDebug\n*F\n+ 1 PlatformPlayer.desktop.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$swapUrl$3\n*L\n2038#1:2614,2\n2038#1:2625\n2038#1:2616,9\n*E\n"})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ long $generation;
        private /* synthetic */ boolean $isOffline;
        private /* synthetic */ Map<String, String> $headers;
        private /* synthetic */ String $url;
        private /* synthetic */ LibMpv $mpv;
        private /* synthetic */ Pointer $ctx;
        private /* synthetic */ long $currentPos;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(long $generation, boolean $isOffline, Map<String, String> map, String $url, LibMpv $mpv, Pointer $ctx, long $currentPos, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.$isOffline = $isOffline;
            this.$headers = map;
            this.$url = $url;
            this.$mpv = $mpv;
            this.$ctx = $ctx;
            this.$currentPos = $currentPos;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlatformPlayer.this.new AnonymousClass3(this.$generation, this.$isOffline, this.$headers, this.$url, this.$mpv, this.$ctx, this.$currentPos, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure(obj);
            try {
                if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                    return Unit.INSTANCE;
                }
                PlatformPlayer.this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) PlatformPlayer.this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 188));
                if (this.$isOffline) {
                    Object obj2 = PlatformPlayer.this.lifecycleLock;
                    PlatformPlayer platformPlayer = PlatformPlayer.this;
                    long j = this.$generation;
                    Pointer pointer = this.$ctx;
                    LibMpv libMpv = this.$mpv;
                    long j2 = this.$currentPos;
                    String str = this.$url;
                    synchronized (obj2) {
                        if (platformPlayer.isPlaybackGenerationCurrent(j) && Intrinsics.areEqual(platformPlayer.mpvHandle, pointer) && platformPlayer.lib == libMpv) {
                            libMpv.mpv_set_property_string(pointer, "start", String.valueOf(RangesKt.coerceAtLeast(j2, 0L) / 1000.0d));
                            LibMpvKt.command(libMpv, pointer, "stop");
                            libMpv.mpv_set_property_string(pointer, "pause", "yes");
                            LibMpvKt.command(libMpv, pointer, "loadfile", StringsKt.replace$default(str, "\\", "/", false, 4, (Object) null), "replace");
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                } else {
                    PlatformPlayer.this.hlsProxy.updateHeaders(this.$headers, false);
                    PlatformPlayer.access$installProxyFailureHandler(PlatformPlayer.this, this.$generation);
                    String proxyUrl = PlatformPlayer.this.hlsProxy.proxyUrl(this.$url);
                    Object obj3 = PlatformPlayer.this.lifecycleLock;
                    PlatformPlayer platformPlayer2 = PlatformPlayer.this;
                    long j3 = this.$generation;
                    Pointer pointer2 = this.$ctx;
                    LibMpv libMpv2 = this.$mpv;
                    long j4 = this.$currentPos;
                    synchronized (obj3) {
                        if (platformPlayer2.isPlaybackGenerationCurrent(j3) && Intrinsics.areEqual(platformPlayer2.mpvHandle, pointer2) && platformPlayer2.lib == libMpv2) {
                            libMpv2.mpv_set_property_string(pointer2, "start", String.valueOf(RangesKt.coerceAtLeast(j4, 0L) / 1000.0d));
                            libMpv2.mpv_set_property_string(pointer2, "pause", "yes");
                            LibMpvKt.command(libMpv2, pointer2, "loadfile", proxyUrl, "replace");
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                PlatformPlayer.this.armLoadingTimeout(this.$generation, this.$isOffline, this.$mpv, this.$ctx, false);
                if (!PlatformPlayer.this.isPlaybackGenerationCurrent(this.$generation)) {
                    return Unit.INSTANCE;
                }
                String str2 = "[MPV] swapUrl: loadfile(replace) via proxy, start=" + PlatformPlayer.this.activeRestoreTargetMs + "ms";
                PrintStream printStream = System.out;
                return Unit.INSTANCE;
            } catch (CancellationException e) {
                throw obj;
            } catch (Exception e2) {
                BaseLogger baseLogger = PlatformPlayer.this.log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void armLoadingTimeout(long generation, boolean isOffline, LibMpv mpv, Pointer ctx, boolean offlineRestore) {
        if (!isOffline || offlineRestore) {
            Job job = this.loadingTimeoutJob;
            if (job != null) {
                Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.loadingTimeoutJob = BuildersKt.launch$default(this.scope, Dispatchers.getDefault(), (CoroutineStart) null, new C03991(generation, ctx, mpv, offlineRestore, null), 2, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$armLoadingTimeout$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$armLoadingTimeout$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {2053}, nl = {2054}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$armLoadingTimeout$1", v = 2)
    static final class C03991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ long $generation;
        private /* synthetic */ Pointer $ctx;
        private /* synthetic */ LibMpv $mpv;
        private /* synthetic */ boolean $offlineRestore;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03991(long $generation, Pointer $ctx, LibMpv $mpv, boolean $offlineRestore, Continuation<? super C03991> continuation) {
            super(2, continuation);
            this.$generation = $generation;
            this.$ctx = $ctx;
            this.$mpv = $mpv;
            this.$offlineRestore = $offlineRestore;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlatformPlayer.this.new C03991(this.$generation, this.$ctx, this.$mpv, this.$offlineRestore, continuation);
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
            Object obj = PlatformPlayer.this.lifecycleLock;
            PlatformPlayer platformPlayer = PlatformPlayer.this;
            long j = this.$generation;
            Pointer pointer = this.$ctx;
            LibMpv libMpv = this.$mpv;
            boolean z = this.$offlineRestore;
            synchronized (obj) {
                if (!platformPlayer.isPlaybackGenerationCurrent(j) || !Intrinsics.areEqual(platformPlayer.mpvHandle, pointer) || platformPlayer.lib != libMpv) {
                    return Unit.INSTANCE;
                }
                PlaybackState current = (PlaybackState) platformPlayer._state.getValue();
                if (!(platformPlayer.playbackPhase == DesktopPlaybackPhase.PREPARING || platformPlayer.playbackPhase == DesktopPlaybackPhase.LOADED || platformPlayer.playbackPhase == DesktopPlaybackPhase.SEEKING) || current.getError() != null) {
                    return Unit.INSTANCE;
                }
                platformPlayer.playbackPhase = DesktopPlaybackPhase.ERROR;
                platformPlayer.activeRestoreTargetMs = -1L;
                platformPlayer.restoreSeekEventReceived = false;
                platformPlayer._state.setValue(PlaybackState.copy$default$5b8a5aa(current, false, false, false, 0L, 0L, 0L, z ? new PlaybackError(-5, "El reproductor no pudo confirmar la posición guardada") : new PlaybackError(-3, "El servidor no mostró el vídeo en 20 segundos."), false, 188));
                LibMpvKt.command(libMpv, pointer, "stop");
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final <T> T withNativePlayer(Function2<? super LibMpv, ? super Pointer, ? extends T> block) {
        Pointer pointer;
        T t;
        synchronized (this.lifecycleLock) {
            try {
                LibMpv libMpv = this.lib;
                Object objInvoke = (libMpv == null || (pointer = this.mpvHandle) == null || !this.isInitialized) ? null : block.invoke(libMpv, pointer);
                t = (T) objInvoke;
                InlineMarker.finallyStart(1);
            } finally {
                InlineMarker.finallyStart(1);
                InlineMarker.finallyEnd(1);
            }
        }
        return t;
    }

    public final void play() {
        Pointer ctx$iv;
        synchronized (this.lifecycleLock) {
            LibMpv mpv$iv = this.lib;
            if (mpv$iv != null && (ctx$iv = this.mpvHandle) != null && this.isInitialized) {
                Integer.valueOf(mpv$iv.mpv_set_property_string(ctx$iv, "pause", "no"));
            }
        }
    }

    public final void pause() {
        Pointer ctx$iv;
        synchronized (this.lifecycleLock) {
            LibMpv mpv$iv = this.lib;
            if (mpv$iv != null && (ctx$iv = this.mpvHandle) != null && this.isInitialized) {
                mpv$iv.mpv_set_property_string(ctx$iv, "pause", "yes");
                PlaybackState current = (PlaybackState) this._state.getValue();
                MutableStateFlow<PlaybackState> mutableStateFlow = this._state;
                Long positionMs = readPositionMs(mpv$iv, ctx$iv);
                mutableStateFlow.setValue(PlaybackState.copy$default$5b8a5aa(current, false, false, false, positionMs != null ? positionMs.longValue() : current.getPositionMs(), 0L, 0L, null, false, 118));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final long snapshotPositionMs() {
        Pointer ctx$iv;
        Long l;
        synchronized (this.lifecycleLock) {
            LibMpv mpv$iv = this.lib;
            Long positionMs = (mpv$iv == null || (ctx$iv = this.mpvHandle) == null || !this.isInitialized) ? null : readPositionMs(mpv$iv, ctx$iv);
            l = positionMs;
        }
        return l != null ? l.longValue() : ((PlaybackState) this._state.getValue()).getPositionMs();
    }

    public final long snapshotDurationMs() {
        Pointer ctx$iv;
        Double doubleProperty;
        Long l;
        Long l2;
        synchronized (this.lifecycleLock) {
            LibMpv mpv$iv = this.lib;
            if (mpv$iv != null && (ctx$iv = this.mpvHandle) != null && this.isInitialized && (doubleProperty = readDoubleProperty(mpv$iv, ctx$iv, "duration")) != null) {
                Long lValueOf = Long.valueOf((long) (doubleProperty.doubleValue() * 1000.0d));
                l = (lValueOf.longValue() > 0L ? 1 : (lValueOf.longValue() == 0L ? 0 : -1)) > 0 ? lValueOf : null;
            } else {
                l = null;
            }
            l2 = l;
        }
        return l2 != null ? l2.longValue() : ((PlaybackState) this._state.getValue()).getDurationMs();
    }

    private DesktopMediaDiagnostics desktopMediaDiagnostics$KawaiiAnimesKMP_composeApp() {
        return new DesktopMediaDiagnostics(this.diagnosticPresentationMode, this.diagnosticPresentationAccelerated, this.diagnosticPresentationInfo, this.diagnosticDecoderBackend);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0199 A[Catch: all -> 0x01b2, TryCatch #0 {, blocks: (B:19:0x0050, B:22:0x005c, B:25:0x006a, B:27:0x015c, B:29:0x0184, B:31:0x0190, B:35:0x019d, B:34:0x0199), top: B:49:0x0050 }] */
    public final boolean updateLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp(Memory pixels, int width, int height) {
        Pointer ctx;
        Object objValueOf;
        boolean z;
        Intrinsics.checkNotNullParameter(pixels, "pixels");
        if (!this.isLinux || width <= 0 || height <= 0) {
            return false;
        }
        int stride = width << 2;
        if (!(pixels.size() >= ((long) stride) * ((long) height))) {
            throw new IllegalArgumentException(("Buffer BGRA incompleto para " + width + "x" + height).toString());
        }
        synchronized (this.lifecycleLock) {
            LibMpv mpv = this.lib;
            if (mpv != null && (ctx = this.mpvHandle) != null) {
                int result = LibMpvKt.commandNamed(mpv, ctx, "overlay-add", MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("id", new MpvNamedValue.Integer(42L)), TuplesKt.to("x", new MpvNamedValue.Integer(0L)), TuplesKt.to("y", new MpvNamedValue.Integer(0L)), TuplesKt.to("file", new MpvNamedValue.Text("&" + Pointer.nativeValue((Pointer) pixels))), TuplesKt.to("offset", new MpvNamedValue.Integer(0L)), TuplesKt.to("fmt", new MpvNamedValue.Text("bgra")), TuplesKt.to("w", new MpvNamedValue.Integer(width)), TuplesKt.to("h", new MpvNamedValue.Integer(height)), TuplesKt.to("stride", new MpvNamedValue.Integer(stride)), TuplesKt.to("dw", new MpvNamedValue.Integer(width)), TuplesKt.to("dh", new MpvNamedValue.Integer(height))}));
                if (result < 0) {
                    BaseLogger baseLogger = this.log;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                        Pointer pointerMpv_error_string = mpv.mpv_error_string(result);
                        if (pointerMpv_error_string != null) {
                            objValueOf = pointerMpv_error_string.getString(0L);
                            if (objValueOf == null) {
                                objValueOf = Integer.valueOf(result);
                            }
                        } else {
                            objValueOf = Integer.valueOf(result);
                        }
                        String str = "overlay-add Compose falló: " + objValueOf;
                    }
                }
                boolean z2 = result >= 0;
                z = z2;
            }
            z = z2;
        }
        return z;
    }

    public final boolean clearLinuxBitmapOverlay$KawaiiAnimesKMP_composeApp() {
        Pointer ctx;
        boolean z;
        if (!this.isLinux) {
            return false;
        }
        synchronized (this.lifecycleLock) {
            LibMpv mpv = this.lib;
            z = (mpv == null || (ctx = this.mpvHandle) == null || LibMpvKt.command(mpv, ctx, "overlay-remove", "42") < 0) ? false : true;
        }
        return z;
    }

    public final void seekTo(long positionMs) {
        long safePos = positionMs < 0 ? 0L : positionMs;
        synchronized (this.lifecycleLock) {
            this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, true, false, safePos, 0L, 0L, null, false, 117));
            this.lastPositionStatePublishNs = System.nanoTime();
            Pointer ctx = this.mpvHandle;
            LibMpv mpv = this.lib;
            PlaybackState ps = (PlaybackState) this._state.getValue();
            if (!this.isInitialized || ctx == null || mpv == null || (!ps.isPlaying() && ps.getDurationMs() <= 0)) {
                this.pendingRestoreSeekMs = safePos;
                String str = "[MPV] seekTo pending: " + safePos + "ms (waiting for FILE_LOADED)";
                PrintStream printStream = System.out;
                return;
            }
            LibMpvKt.command(mpv, ctx, "seek", String.valueOf(safePos / 1000.0d), "absolute+exact");
        }
    }

    public final void setPlaybackSpeed(float speed) {
        Pointer ctx$iv;
        if (!(Math.abs(speed) <= Float.MAX_VALUE) || speed <= 0.0f) {
            return;
        }
        this.requestedPlaybackSpeed = speed;
        synchronized (this.lifecycleLock) {
            LibMpv mpv$iv = this.lib;
            if (mpv$iv != null && (ctx$iv = this.mpvHandle) != null && this.isInitialized) {
                Integer.valueOf(mpv$iv.mpv_set_property_string(ctx$iv, "speed", String.valueOf(speed)));
            }
        }
    }

    public final int changeVolumeBy(int delta) {
        Pointer ctx$iv;
        this.currentVolume = RangesKt.coerceIn(this.currentVolume + delta, 0, 130);
        synchronized (this.lifecycleLock) {
            LibMpv mpv$iv = this.lib;
            if (mpv$iv != null && (ctx$iv = this.mpvHandle) != null && this.isInitialized) {
                mpv$iv.mpv_set_property_string(ctx$iv, "volume", String.valueOf(this.currentVolume));
                if (this.isMuted && this.currentVolume > 0) {
                    this.isMuted = false;
                    mpv$iv.mpv_set_property_string(ctx$iv, "mute", "no");
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        return this.currentVolume;
    }

    public final boolean toggleMute() {
        Pointer ctx$iv;
        this.isMuted = !this.isMuted;
        synchronized (this.lifecycleLock) {
            LibMpv mpv$iv = this.lib;
            if (mpv$iv != null && (ctx$iv = this.mpvHandle) != null && this.isInitialized) {
                Integer.valueOf(mpv$iv.mpv_set_property_string(ctx$iv, "mute", this.isMuted ? "yes" : "no"));
            }
        }
        return this.isMuted;
    }

    public final void setAnime4KQuality(String qualityKey) {
        Object obj;
        Intrinsics.checkNotNullParameter(qualityKey, "qualityKey");
        try {
            Result.Companion companion = Result.Companion;
            PlatformPlayer platformPlayer = this;
            obj = Result.constructor-impl(Anime4KShaderManager.Quality.valueOf(qualityKey));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        Anime4KShaderManager.Quality quality = (Anime4KShaderManager.Quality) (Result.isFailure-impl(obj2) ? Anime4KShaderManager.Quality.OFF : obj2);
        this.requestedAnime4KQuality = quality;
        applyAnime4KQuality(quality);
    }

    private final void applyRequestedAnime4KForLoadedVideo() {
        Integer num = this.currentVideoHeight;
        if (num != null) {
            int sourceHeight = num.intValue();
            Integer num2 = this.appliedAnime4KSourceHeight;
            if (num2 != null && num2.intValue() == sourceHeight) {
                return;
            }
            Anime4KShaderManager.Quality quality = this.currentQuality;
            Anime4KShaderManager.Quality quality2 = !(quality == Anime4KShaderManager.Quality.OFF) ? quality : null;
            if (quality2 == null) {
                quality2 = this.requestedAnime4KQuality;
            }
            Anime4KShaderManager.Quality quality3 = quality2;
            if (quality2 == Anime4KShaderManager.Quality.OFF) {
                return;
            }
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(quality3, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$applyRequestedAnime4KForLoadedVideo$1, reason: invalid class name */
    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$applyRequestedAnime4KForLoadedVideo$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$applyRequestedAnime4KForLoadedVideo$1", v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Anime4KShaderManager.Quality $quality;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Anime4KShaderManager.Quality $quality, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$quality = $quality;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlatformPlayer.this.new AnonymousClass1(this.$quality, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            PlatformPlayer.this.applyAnime4KQuality(this.$quality);
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:112:0x0329 A[PHI: r0 r1
  0x0329: PHI (r0v63 java.lang.String) = (r0v62 java.lang.String), (r0v71 java.lang.String) binds: [B:108:0x0308, B:110:0x0325] A[DONT_GENERATE, DONT_INLINE]
  0x0329: PHI (r1v22 java.lang.Object) = (r1v21 java.lang.Object), (r1v25 java.lang.Object) binds: [B:108:0x0308, B:110:0x0325] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x0257  */
    public final void applyAnime4KQuality(Anime4KShaderManager.Quality quality) {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        Integer sourceHeight = this.currentVideoHeight;
        if (quality == this.currentQuality && Intrinsics.areEqual(this.appliedAnime4KSourceHeight, sourceHeight)) {
            return;
        }
        boolean zCancelAnime4KPerformanceMeasurement = cancelAnime4KPerformanceMeasurement(true);
        long adaptationToken = this.anime4KAdaptationGeneration.get();
        Pointer ctx = this.mpvHandle;
        LibMpv mpv = this.lib;
        if (ctx == null || mpv == null) {
            this.currentQuality = quality;
            this.appliedAnime4KSourceHeight = null;
            this._effectiveAnime4KQuality.setValue(quality.name());
            return;
        }
        try {
            List<String> shaderPaths = Anime4KShaderManager.INSTANCE.getShaderPaths(quality, sourceHeight);
            if (quality == Anime4KShaderManager.Quality.OFF) {
                z = false;
            } else if (!shaderPaths.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            boolean shouldMeasure = z;
            boolean resumeAfterWarmup = z && (zCancelAnime4KPerformanceMeasurement || (((PlaybackState) this._state.getValue()).isPlaying() && !((PlaybackState) this._state.getValue()).isBuffering()));
            long playbackToken = this.playbackGeneration.get();
            boolean z4 = false;
            synchronized (this.lifecycleLock) {
                if (Intrinsics.areEqual(this.mpvHandle, ctx) && this.lib == mpv && isPlaybackGenerationCurrent(playbackToken) && this.anime4KAdaptationGeneration.get() == adaptationToken) {
                    if (resumeAfterWarmup) {
                        mpv.mpv_set_property_string(ctx, "pause", "yes");
                        this.anime4KPausedForWarmup = true;
                    }
                    int clearResult = LibMpvKt.command(mpv, ctx, "change-list", "glsl-shaders", "clr", "");
                    List<String> $this$map$iv = shaderPaths;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        String path = (String) item$iv$iv;
                        destination$iv$iv.add(Integer.valueOf(LibMpvKt.command(mpv, ctx, "change-list", "glsl-shaders", "append", StringsKt.replace$default(path, "\\", "/", false, 4, (Object) null))));
                    }
                    Iterable appendResults = (List) destination$iv$iv;
                    if (clearResult >= 0) {
                        Iterable $this$all$iv = appendResults;
                        if (!((Collection) $this$all$iv).isEmpty()) {
                            Iterator it = $this$all$iv.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (!(((Number) it.next()).intValue() >= 0)) {
                                        z3 = false;
                                        break;
                                    }
                                } else {
                                    z3 = true;
                                    break;
                                }
                            }
                        } else {
                            z3 = true;
                            break;
                        }
                        if (z3) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    z4 = z2;
                }
                Unit unit = Unit.INSTANCE;
            }
            if (!z4) {
                if (this.anime4KAdaptationGeneration.get() != adaptationToken) {
                    return;
                }
                if (resumeAfterWarmup) {
                    this.anime4KPausedForWarmup = false;
                    synchronized (this.lifecycleLock) {
                        if (Intrinsics.areEqual(this.mpvHandle, ctx) && this.lib == mpv) {
                            mpv.mpv_set_property_string(ctx, "pause", "no");
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                this._warning.setValue("No se pudieron activar los filtros Anime4K.");
                return;
            }
            this.currentQuality = quality;
            this.appliedAnime4KSourceHeight = sourceHeight;
            this._effectiveAnime4KQuality.setValue(quality.name());
            Anime4KShaderManager.ShaderPlan plan = Anime4KShaderManager.INSTANCE.planFor$KawaiiAnimesKMP_composeApp(quality, sourceHeight, this.isMac);
            String strName = quality.name();
            Object obj = sourceHeight;
            if (obj == null) {
                obj = "unknown";
            }
            Integer targetHeight = plan.getTargetHeight();
            if (targetHeight != null) {
                int it2 = targetHeight.intValue();
                strName = strName;
                obj = obj;
                str = it2 + "p";
                if (str == null) {
                    str = "native";
                }
            } else {
                str = "native";
            }
            String str2 = "[MPV-A4K] quality=" + strName + " source=" + obj + "p target=" + str + " paths=" + shaderPaths.size();
            PrintStream printStream = System.out;
            if (shouldMeasure) {
                startAnime4KPerformanceMeasurement(mpv, ctx, quality, adaptationToken, playbackToken, resumeAfterWarmup);
            }
        } catch (Exception error) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error);
            this._warning.setValue("No se pudieron preparar los filtros Anime4K.");
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$startAnime4KPerformanceMeasurement$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$startAnime4KPerformanceMeasurement$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {2337, 2348, 2354, 2360}, nl = {2338, 2354, 2355, 2361}, i = {3}, s = {"L$0"}, n = {"initialDrops"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$startAnime4KPerformanceMeasurement$1", v = 2)
    static final class C04061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private int label;
        private /* synthetic */ long $adaptationToken;
        private /* synthetic */ long $playbackToken;
        private /* synthetic */ Anime4KShaderManager.Quality $quality;
        private /* synthetic */ Pointer $ctx;
        private /* synthetic */ boolean $resumeAfterWarmup;
        private /* synthetic */ LibMpv $mpv;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04061(long $adaptationToken, long $playbackToken, Anime4KShaderManager.Quality $quality, Pointer $ctx, boolean $resumeAfterWarmup, LibMpv $mpv, Continuation<? super C04061> continuation) {
            super(2, continuation);
            this.$adaptationToken = $adaptationToken;
            this.$playbackToken = $playbackToken;
            this.$quality = $quality;
            this.$ctx = $ctx;
            this.$resumeAfterWarmup = $resumeAfterWarmup;
            this.$mpv = $mpv;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return PlatformPlayer.this.new C04061(this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx, this.$resumeAfterWarmup, this.$mpv, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:113:0x02c4  */
        /* JADX WARN: Code duplicated, block: B:115:0x02c8  */
        /* JADX WARN: Code duplicated, block: B:117:0x02e3  */
        /* JADX WARN: Code duplicated, block: B:119:0x02e7  */
        /* JADX WARN: Code duplicated, block: B:11:0x0065  */
        /* JADX WARN: Code duplicated, block: B:121:0x0345  */
        /* JADX WARN: Code duplicated, block: B:124:0x0355  */
        /* JADX WARN: Code duplicated, block: B:127:0x0360  */
        /* JADX WARN: Code duplicated, block: B:130:0x037d  */
        /* JADX WARN: Code duplicated, block: B:13:0x0069  */
        /* JADX WARN: Code duplicated, block: B:142:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:144:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:146:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:15:0x0070  */
        /* JADX WARN: Code duplicated, block: B:19:0x00ac A[Catch: all -> 0x00c8, TryCatch #1 {, blocks: (B:17:0x009e, B:19:0x00ac, B:20:0x00bf), top: B:144:0x009e }] */
        /* JADX WARN: Code duplicated, block: B:29:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:31:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:36:0x0115  */
        /* JADX WARN: Code duplicated, block: B:41:0x0136  */
        /* JADX WARN: Code duplicated, block: B:43:0x013a  */
        /* JADX WARN: Code duplicated, block: B:47:0x0166 A[Catch: all -> 0x0187, TryCatch #0 {, blocks: (B:45:0x0159, B:47:0x0166, B:49:0x0170), top: B:142:0x0159 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x017e  */
        /* JADX WARN: Code duplicated, block: B:61:0x01a9  */
        /* JADX WARN: Code duplicated, block: B:66:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:68:0x01d6  */
        /* JADX WARN: Code duplicated, block: B:72:0x0209 A[Catch: all -> 0x02b9, TryCatch #2 {, blocks: (B:70:0x01fc, B:72:0x0209, B:75:0x0216, B:79:0x0229, B:81:0x0235, B:83:0x0245, B:85:0x0254, B:90:0x0273, B:92:0x028c, B:96:0x0299, B:100:0x02a6, B:102:0x02ae, B:86:0x025a, B:88:0x0269), top: B:146:0x01fc }] */
        /* JADX WARN: Code duplicated, block: B:74:0x0212  */
        public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
            Long initialDrops;
            Object obj;
            PlatformPlayer platformPlayer;
            Pointer pointer;
            Anime4KMeasuredPerformance anime4KMeasuredPerformance;
            Anime4KMeasuredPerformance metrics;
            Anime4KPerformanceEvaluation evaluation;
            Object droppedFrames;
            Object averageRenderTimeNs;
            Object peakRenderTimeNs;
            double dDoubleValue;
            Object $result2;
            PlatformPlayer platformPlayer2;
            Pointer pointer2;
            Long lAccess$readLongProperty;
            Object obj2;
            PlatformPlayer platformPlayer3;
            long j;
            long j2;
            Anime4KShaderManager.Quality quality;
            Pointer pointer3;
            LibMpv libMpv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(1200L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!PlatformPlayer.this.isAnime4KMeasurementCurrent(this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                        return Unit.INSTANCE;
                    }
                    if (this.$resumeAfterWarmup) {
                        obj2 = PlatformPlayer.this.lifecycleLock;
                        platformPlayer3 = PlatformPlayer.this;
                        j = this.$adaptationToken;
                        j2 = this.$playbackToken;
                        quality = this.$quality;
                        pointer3 = this.$ctx;
                        libMpv = this.$mpv;
                        synchronized (obj2) {
                            if (platformPlayer3.isAnime4KMeasurementCurrent(j, j2, quality, pointer3)) {
                                libMpv.mpv_set_property_string(pointer3, "pause", "no");
                                platformPlayer3.anime4KPausedForWarmup = false;
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                        Unit unit2 = Unit.INSTANCE;
                    } else {
                        this.label = 2;
                        if (FlowKt.first(PlatformPlayer.this.getState(), new AnonymousClass2(null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    this.label = 3;
                    if (DelayKt.delay(1000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!PlatformPlayer.access$isAnime4KPlaybackHealthy(PlatformPlayer.this, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                        return Unit.INSTANCE;
                    }
                    $result2 = PlatformPlayer.this.lifecycleLock;
                    platformPlayer2 = PlatformPlayer.this;
                    pointer2 = this.$ctx;
                    LibMpv libMpv2 = this.$mpv;
                    synchronized ($result2) {
                        if (!Intrinsics.areEqual(platformPlayer2.mpvHandle, pointer2) && platformPlayer2.lib == libMpv2) {
                            lAccess$readLongProperty = PlatformPlayer.access$readLongProperty(platformPlayer2, libMpv2, pointer2, "frame-drop-count");
                        } else {
                            lAccess$readLongProperty = null;
                        }
                        Long l = lAccess$readLongProperty;
                        break;
                    }
                    initialDrops = l;
                    this.L$0 = initialDrops;
                    this.label = 4;
                    if (DelayKt.delay(5000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!PlatformPlayer.access$isAnime4KPlaybackHealthy(PlatformPlayer.this, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                        return Unit.INSTANCE;
                    }
                    obj = PlatformPlayer.this.lifecycleLock;
                    platformPlayer = PlatformPlayer.this;
                    pointer = this.$ctx;
                    LibMpv libMpv3 = this.$mpv;
                    Anime4KShaderManager.Quality quality2 = this.$quality;
                    synchronized (obj) {
                        if (!Intrinsics.areEqual(platformPlayer.mpvHandle, pointer) && platformPlayer.lib == libMpv3) {
                            Long finalDrops = PlatformPlayer.access$readLongProperty(platformPlayer, libMpv3, pointer, "frame-drop-count");
                            Long droppedFrames2 = (initialDrops == null || finalDrops == null || finalDrops.longValue() < initialDrops.longValue()) ? null : Boxing.boxLong(finalDrops.longValue() - initialDrops.longValue());
                            Double dAccess$readDoubleProperty = PlatformPlayer.access$readDoubleProperty(platformPlayer, libMpv3, pointer, "container-fps");
                            if (dAccess$readDoubleProperty != null) {
                                dDoubleValue = dAccess$readDoubleProperty.doubleValue();
                            } else {
                                Double dAccess$readDoubleProperty2 = PlatformPlayer.access$readDoubleProperty(platformPlayer, libMpv3, pointer, "estimated-vf-fps");
                                dDoubleValue = dAccess$readDoubleProperty2 != null ? dAccess$readDoubleProperty2.doubleValue() : 24.0d;
                            }
                            double fps = dDoubleValue;
                            Anime4KVoPassSummary passes = PlatformPlayer.access$readFreshVoPasses(platformPlayer, libMpv3, pointer);
                            anime4KMeasuredPerformance = new Anime4KMeasuredPerformance(quality2, fps, droppedFrames2, passes != null ? passes.getAverageRenderTimeNs() : null, passes != null ? passes.getPeakRenderTimeNs() : null, passes != null ? passes.getPassCount() : 0);
                        } else {
                            anime4KMeasuredPerformance = null;
                        }
                        metrics = anime4KMeasuredPerformance;
                        break;
                    }
                    if (metrics == null) {
                        return Unit.INSTANCE;
                    }
                    if (!PlatformPlayer.this.isAnime4KMeasurementCurrent(this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                        return Unit.INSTANCE;
                    }
                    PlatformPlayer.this._anime4KMeasuredPerformance.setValue(metrics);
                    evaluation = Anime4KAdaptivePolicy.INSTANCE.evaluate(this.$quality, metrics.getFps(), 5.0d, metrics.getDroppedFrames(), metrics.getAverageRenderTimeNs());
                    String strName = this.$quality.name();
                    Object[] objArr = {Boxing.boxDouble(metrics.getFps())};
                    String str = String.format("%.3f", Arrays.copyOf(objArr, objArr.length));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    droppedFrames = metrics.getDroppedFrames();
                    if (droppedFrames == null) {
                        droppedFrames = "unknown";
                    }
                    long allowedDroppedFrames = evaluation.getAllowedDroppedFrames();
                    averageRenderTimeNs = metrics.getAverageRenderTimeNs();
                    if (averageRenderTimeNs == null) {
                        averageRenderTimeNs = "unknown";
                    }
                    peakRenderTimeNs = metrics.getPeakRenderTimeNs();
                    if (peakRenderTimeNs == null) {
                        peakRenderTimeNs = "unknown";
                    }
                    long frameBudgetNs = evaluation.getFrameBudgetNs();
                    metrics.getPassCount();
                    String str2 = "[MPV-A4K] measured quality=" + strName + " fps=" + str + " drops=" + droppedFrames + "/" + allowedDroppedFrames + " avg=" + strName + "ns peak=" + averageRenderTimeNs + "ns budget=" + peakRenderTimeNs + "ns passes=" + frameBudgetNs;
                    PrintStream printStream = System.out;
                    if (evaluation.getOverloaded() || !PlatformPlayer.this.isAnime4KMeasurementCurrent(this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                        return Unit.INSTANCE;
                    }
                    Anime4KShaderManager.Quality nextQuality = evaluation.getNextQuality();
                    if (nextQuality == null) {
                        return Unit.INSTANCE;
                    }
                    PlatformPlayer.this._warning.setValue("Anime4K bajó automáticamente a " + nextQuality.getLabel() + " para evitar cuadros perdidos.");
                    String str3 = "[MPV-A4K] downgrade from=" + this.$quality.name() + " to=" + nextQuality.name() + " reason=overloaded";
                    PlatformPlayer.this.anime4KAdaptationJob = null;
                    PlatformPlayer.this.applyAnime4KQuality(nextQuality);
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    if (!PlatformPlayer.this.isAnime4KMeasurementCurrent(this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                        return Unit.INSTANCE;
                    }
                    if (this.$resumeAfterWarmup) {
                        obj2 = PlatformPlayer.this.lifecycleLock;
                        platformPlayer3 = PlatformPlayer.this;
                        j = this.$adaptationToken;
                        j2 = this.$playbackToken;
                        quality = this.$quality;
                        pointer3 = this.$ctx;
                        libMpv = this.$mpv;
                        synchronized (obj2) {
                            if (platformPlayer3.isAnime4KMeasurementCurrent(j, j2, quality, pointer3)) {
                                libMpv.mpv_set_property_string(pointer3, "pause", "no");
                                platformPlayer3.anime4KPausedForWarmup = false;
                            }
                            Unit unit3 = Unit.INSTANCE;
                            Unit unit4 = Unit.INSTANCE;
                        }
                    } else {
                        this.label = 2;
                        if (FlowKt.first(PlatformPlayer.this.getState(), new AnonymousClass2(null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    this.label = 3;
                    if (DelayKt.delay(1000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!PlatformPlayer.access$isAnime4KPlaybackHealthy(PlatformPlayer.this, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                        return Unit.INSTANCE;
                    }
                    $result2 = PlatformPlayer.this.lifecycleLock;
                    platformPlayer2 = PlatformPlayer.this;
                    pointer2 = this.$ctx;
                    LibMpv libMpv4 = this.$mpv;
                    synchronized ($result2) {
                        if (!Intrinsics.areEqual(platformPlayer2.mpvHandle, pointer2)) {
                            lAccess$readLongProperty = null;
                        } else {
                            lAccess$readLongProperty = null;
                        }
                        Long l2 = lAccess$readLongProperty;
                        initialDrops = l2;
                        this.L$0 = initialDrops;
                        this.label = 4;
                        if (DelayKt.delay(5000L, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!PlatformPlayer.access$isAnime4KPlaybackHealthy(PlatformPlayer.this, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                            return Unit.INSTANCE;
                        }
                        obj = PlatformPlayer.this.lifecycleLock;
                        platformPlayer = PlatformPlayer.this;
                        pointer = this.$ctx;
                        LibMpv libMpv5 = this.$mpv;
                        Anime4KShaderManager.Quality quality3 = this.$quality;
                        synchronized (obj) {
                            if (!Intrinsics.areEqual(platformPlayer.mpvHandle, pointer)) {
                                anime4KMeasuredPerformance = null;
                            } else {
                                anime4KMeasuredPerformance = null;
                            }
                            metrics = anime4KMeasuredPerformance;
                            if (metrics == null) {
                                return Unit.INSTANCE;
                            }
                            if (!PlatformPlayer.this.isAnime4KMeasurementCurrent(this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                                return Unit.INSTANCE;
                            }
                            PlatformPlayer.this._anime4KMeasuredPerformance.setValue(metrics);
                            evaluation = Anime4KAdaptivePolicy.INSTANCE.evaluate(this.$quality, metrics.getFps(), 5.0d, metrics.getDroppedFrames(), metrics.getAverageRenderTimeNs());
                            String strName2 = this.$quality.name();
                            Object[] objArr2 = {Boxing.boxDouble(metrics.getFps())};
                            String str4 = String.format("%.3f", Arrays.copyOf(objArr2, objArr2.length));
                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                            droppedFrames = metrics.getDroppedFrames();
                            if (droppedFrames == null) {
                                droppedFrames = "unknown";
                            }
                            long allowedDroppedFrames2 = evaluation.getAllowedDroppedFrames();
                            averageRenderTimeNs = metrics.getAverageRenderTimeNs();
                            if (averageRenderTimeNs == null) {
                                averageRenderTimeNs = "unknown";
                            }
                            peakRenderTimeNs = metrics.getPeakRenderTimeNs();
                            if (peakRenderTimeNs == null) {
                                peakRenderTimeNs = "unknown";
                            }
                            long frameBudgetNs2 = evaluation.getFrameBudgetNs();
                            metrics.getPassCount();
                            String str5 = "[MPV-A4K] measured quality=" + strName2 + " fps=" + str4 + " drops=" + droppedFrames + "/" + allowedDroppedFrames2 + " avg=" + strName2 + "ns peak=" + averageRenderTimeNs + "ns budget=" + peakRenderTimeNs + "ns passes=" + frameBudgetNs2;
                            PrintStream printStream2 = System.out;
                            if (evaluation.getOverloaded()) {
                                break;
                            }
                            return Unit.INSTANCE;
                        }
                    }
                case 2:
                    ResultKt.throwOnFailure($result);
                    this.label = 3;
                    if (DelayKt.delay(1000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!PlatformPlayer.access$isAnime4KPlaybackHealthy(PlatformPlayer.this, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                        return Unit.INSTANCE;
                    }
                    $result2 = PlatformPlayer.this.lifecycleLock;
                    platformPlayer2 = PlatformPlayer.this;
                    pointer2 = this.$ctx;
                    LibMpv libMpv6 = this.$mpv;
                    synchronized ($result2) {
                        if (!Intrinsics.areEqual(platformPlayer2.mpvHandle, pointer2)) {
                            lAccess$readLongProperty = null;
                        } else {
                            lAccess$readLongProperty = null;
                        }
                        Long l3 = lAccess$readLongProperty;
                        initialDrops = l3;
                        this.L$0 = initialDrops;
                        this.label = 4;
                        if (DelayKt.delay(5000L, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!PlatformPlayer.access$isAnime4KPlaybackHealthy(PlatformPlayer.this, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                            return Unit.INSTANCE;
                        }
                        obj = PlatformPlayer.this.lifecycleLock;
                        platformPlayer = PlatformPlayer.this;
                        pointer = this.$ctx;
                        LibMpv libMpv7 = this.$mpv;
                        Anime4KShaderManager.Quality quality4 = this.$quality;
                        synchronized (obj) {
                            if (!Intrinsics.areEqual(platformPlayer.mpvHandle, pointer)) {
                                anime4KMeasuredPerformance = null;
                            } else {
                                anime4KMeasuredPerformance = null;
                            }
                            metrics = anime4KMeasuredPerformance;
                            if (metrics == null) {
                                return Unit.INSTANCE;
                            }
                            if (!PlatformPlayer.this.isAnime4KMeasurementCurrent(this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                                return Unit.INSTANCE;
                            }
                            PlatformPlayer.this._anime4KMeasuredPerformance.setValue(metrics);
                            evaluation = Anime4KAdaptivePolicy.INSTANCE.evaluate(this.$quality, metrics.getFps(), 5.0d, metrics.getDroppedFrames(), metrics.getAverageRenderTimeNs());
                            String strName3 = this.$quality.name();
                            Object[] objArr3 = {Boxing.boxDouble(metrics.getFps())};
                            String str6 = String.format("%.3f", Arrays.copyOf(objArr3, objArr3.length));
                            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                            droppedFrames = metrics.getDroppedFrames();
                            if (droppedFrames == null) {
                                droppedFrames = "unknown";
                            }
                            long allowedDroppedFrames3 = evaluation.getAllowedDroppedFrames();
                            averageRenderTimeNs = metrics.getAverageRenderTimeNs();
                            if (averageRenderTimeNs == null) {
                                averageRenderTimeNs = "unknown";
                            }
                            peakRenderTimeNs = metrics.getPeakRenderTimeNs();
                            if (peakRenderTimeNs == null) {
                                peakRenderTimeNs = "unknown";
                            }
                            long frameBudgetNs3 = evaluation.getFrameBudgetNs();
                            metrics.getPassCount();
                            String str7 = "[MPV-A4K] measured quality=" + strName3 + " fps=" + str6 + " drops=" + droppedFrames + "/" + allowedDroppedFrames3 + " avg=" + strName3 + "ns peak=" + averageRenderTimeNs + "ns budget=" + peakRenderTimeNs + "ns passes=" + frameBudgetNs3;
                            PrintStream printStream3 = System.out;
                            if (evaluation.getOverloaded()) {
                                break;
                            }
                            return Unit.INSTANCE;
                        }
                    }
                case 3:
                    ResultKt.throwOnFailure($result);
                    if (!PlatformPlayer.access$isAnime4KPlaybackHealthy(PlatformPlayer.this, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                        return Unit.INSTANCE;
                    }
                    $result2 = PlatformPlayer.this.lifecycleLock;
                    platformPlayer2 = PlatformPlayer.this;
                    pointer2 = this.$ctx;
                    LibMpv libMpv8 = this.$mpv;
                    synchronized ($result2) {
                        if (!Intrinsics.areEqual(platformPlayer2.mpvHandle, pointer2)) {
                            lAccess$readLongProperty = null;
                        } else {
                            lAccess$readLongProperty = null;
                        }
                        Long l4 = lAccess$readLongProperty;
                        initialDrops = l4;
                        this.L$0 = initialDrops;
                        this.label = 4;
                        if (DelayKt.delay(5000L, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!PlatformPlayer.access$isAnime4KPlaybackHealthy(PlatformPlayer.this, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                            return Unit.INSTANCE;
                        }
                        obj = PlatformPlayer.this.lifecycleLock;
                        platformPlayer = PlatformPlayer.this;
                        pointer = this.$ctx;
                        LibMpv libMpv9 = this.$mpv;
                        Anime4KShaderManager.Quality quality5 = this.$quality;
                        synchronized (obj) {
                            if (!Intrinsics.areEqual(platformPlayer.mpvHandle, pointer)) {
                                anime4KMeasuredPerformance = null;
                            } else {
                                anime4KMeasuredPerformance = null;
                            }
                            metrics = anime4KMeasuredPerformance;
                            if (metrics == null) {
                                return Unit.INSTANCE;
                            }
                            if (!PlatformPlayer.this.isAnime4KMeasurementCurrent(this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                                return Unit.INSTANCE;
                            }
                            PlatformPlayer.this._anime4KMeasuredPerformance.setValue(metrics);
                            evaluation = Anime4KAdaptivePolicy.INSTANCE.evaluate(this.$quality, metrics.getFps(), 5.0d, metrics.getDroppedFrames(), metrics.getAverageRenderTimeNs());
                            String strName4 = this.$quality.name();
                            Object[] objArr4 = {Boxing.boxDouble(metrics.getFps())};
                            String str8 = String.format("%.3f", Arrays.copyOf(objArr4, objArr4.length));
                            Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                            droppedFrames = metrics.getDroppedFrames();
                            if (droppedFrames == null) {
                                droppedFrames = "unknown";
                            }
                            long allowedDroppedFrames4 = evaluation.getAllowedDroppedFrames();
                            averageRenderTimeNs = metrics.getAverageRenderTimeNs();
                            if (averageRenderTimeNs == null) {
                                averageRenderTimeNs = "unknown";
                            }
                            peakRenderTimeNs = metrics.getPeakRenderTimeNs();
                            if (peakRenderTimeNs == null) {
                                peakRenderTimeNs = "unknown";
                            }
                            long frameBudgetNs4 = evaluation.getFrameBudgetNs();
                            metrics.getPassCount();
                            String str9 = "[MPV-A4K] measured quality=" + strName4 + " fps=" + str8 + " drops=" + droppedFrames + "/" + allowedDroppedFrames4 + " avg=" + strName4 + "ns peak=" + averageRenderTimeNs + "ns budget=" + peakRenderTimeNs + "ns passes=" + frameBudgetNs4;
                            PrintStream printStream4 = System.out;
                            if (evaluation.getOverloaded()) {
                                break;
                            }
                            return Unit.INSTANCE;
                        }
                    }
                case 4:
                    initialDrops = (Long) this.L$0;
                    ResultKt.throwOnFailure($result);
                    if (!PlatformPlayer.access$isAnime4KPlaybackHealthy(PlatformPlayer.this, this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                        return Unit.INSTANCE;
                    }
                    obj = PlatformPlayer.this.lifecycleLock;
                    platformPlayer = PlatformPlayer.this;
                    pointer = this.$ctx;
                    LibMpv libMpv10 = this.$mpv;
                    Anime4KShaderManager.Quality quality6 = this.$quality;
                    synchronized (obj) {
                        if (!Intrinsics.areEqual(platformPlayer.mpvHandle, pointer)) {
                            anime4KMeasuredPerformance = null;
                        } else {
                            anime4KMeasuredPerformance = null;
                        }
                        metrics = anime4KMeasuredPerformance;
                        if (metrics == null) {
                            return Unit.INSTANCE;
                        }
                        if (!PlatformPlayer.this.isAnime4KMeasurementCurrent(this.$adaptationToken, this.$playbackToken, this.$quality, this.$ctx)) {
                            return Unit.INSTANCE;
                        }
                        PlatformPlayer.this._anime4KMeasuredPerformance.setValue(metrics);
                        evaluation = Anime4KAdaptivePolicy.INSTANCE.evaluate(this.$quality, metrics.getFps(), 5.0d, metrics.getDroppedFrames(), metrics.getAverageRenderTimeNs());
                        String strName5 = this.$quality.name();
                        Object[] objArr5 = {Boxing.boxDouble(metrics.getFps())};
                        String str10 = String.format("%.3f", Arrays.copyOf(objArr5, objArr5.length));
                        Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                        droppedFrames = metrics.getDroppedFrames();
                        if (droppedFrames == null) {
                            droppedFrames = "unknown";
                        }
                        long allowedDroppedFrames5 = evaluation.getAllowedDroppedFrames();
                        averageRenderTimeNs = metrics.getAverageRenderTimeNs();
                        if (averageRenderTimeNs == null) {
                            averageRenderTimeNs = "unknown";
                        }
                        peakRenderTimeNs = metrics.getPeakRenderTimeNs();
                        if (peakRenderTimeNs == null) {
                            peakRenderTimeNs = "unknown";
                        }
                        long frameBudgetNs5 = evaluation.getFrameBudgetNs();
                        metrics.getPassCount();
                        String str11 = "[MPV-A4K] measured quality=" + strName5 + " fps=" + str10 + " drops=" + droppedFrames + "/" + allowedDroppedFrames5 + " avg=" + strName5 + "ns peak=" + averageRenderTimeNs + "ns budget=" + peakRenderTimeNs + "ns passes=" + frameBudgetNs5;
                        PrintStream printStream5 = System.out;
                        if (evaluation.getOverloaded()) {
                            break;
                        }
                        return Unit.INSTANCE;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$startAnime4KPerformanceMeasurement$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlatformPlayer$startAnime4KPerformanceMeasurement$1$2.class */
        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "playback", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;"})
        @DebugMetadata(f = "PlatformPlayer.desktop.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer$startAnime4KPerformanceMeasurement$1$2", v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<PlaybackState, Continuation<? super Boolean>, Object> {
            private int label;
            private /* synthetic */ Object L$0;

            AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = value;
                return anonymousClass2;
            }

            private Object invoke(PlaybackState p1, Continuation<? super Boolean> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                PlaybackState playback = (PlaybackState) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                ResultKt.throwOnFailure($result);
                return Boxing.boxBoolean(playback.isPlaying() && !playback.isBuffering() && playback.getError() == null);
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                return create((PlaybackState) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void startAnime4KPerformanceMeasurement(LibMpv mpv, Pointer ctx, Anime4KShaderManager.Quality quality, long adaptationToken, long playbackToken, boolean resumeAfterWarmup) {
        this.anime4KAdaptationJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new C04061(adaptationToken, playbackToken, quality, ctx, resumeAfterWarmup, mpv, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAnime4KMeasurementCurrent(long adaptationToken, long playbackToken, Anime4KShaderManager.Quality quality, Pointer ctx) {
        return this.anime4KAdaptationGeneration.get() == adaptationToken && isPlaybackGenerationCurrent(playbackToken) && this.currentQuality == quality && Intrinsics.areEqual(this.mpvHandle, ctx);
    }

    private final boolean isAnime4KPlaybackHealthy(long adaptationToken, long playbackToken, Anime4KShaderManager.Quality quality, Pointer ctx) {
        PlaybackState playback = (PlaybackState) this._state.getValue();
        return isAnime4KMeasurementCurrent(adaptationToken, playbackToken, quality, ctx) && playback.isPlaying() && !playback.isBuffering() && playback.getError() == null;
    }

    private static Long readLongProperty(LibMpv mpv, Pointer ctx, String name) {
        Pointer value = mpv.mpv_get_property_string(ctx, name);
        if (value == null) {
            return null;
        }
        try {
            String raw = value.getString(0L);
            Intrinsics.checkNotNull(raw);
            Long longOrNull = StringsKt.toLongOrNull(raw);
            if (longOrNull == null) {
                Double doubleOrNull = StringsKt.toDoubleOrNull(raw);
                longOrNull = doubleOrNull != null ? Long.valueOf((long) doubleOrNull.doubleValue()) : null;
            }
            return longOrNull;
        } finally {
            mpv.mpv_free(value);
        }
    }

    private static Anime4KVoPassSummary readFreshVoPasses(LibMpv mpv, Pointer ctx) {
        Long l;
        Long l2;
        MpvNodeValue nodeProperty = LibMpvKt.readNodeProperty(mpv, ctx, "vo-passes");
        MpvNodeValue.MapValue mapValue = nodeProperty instanceof MpvNodeValue.MapValue ? (MpvNodeValue.MapValue) nodeProperty : null;
        if (mapValue == null) {
            return null;
        }
        MpvNodeValue mpvNodeValue = mapValue.getValues().get("fresh");
        MpvNodeValue.ArrayValue arrayValue = mpvNodeValue instanceof MpvNodeValue.ArrayValue ? (MpvNodeValue.ArrayValue) mpvNodeValue : null;
        if (arrayValue == null) {
            return null;
        }
        Iterable<MpvNodeValue> $this$mapNotNullTo$iv$iv = arrayValue.getValues();
        Collection destination$iv$iv = new ArrayList();
        for (MpvNodeValue it : $this$mapNotNullTo$iv$iv) {
            MpvNodeValue.MapValue mapValue2 = it instanceof MpvNodeValue.MapValue ? (MpvNodeValue.MapValue) it : null;
            if (mapValue2 != null) {
                destination$iv$iv.add(mapValue2);
            }
        }
        List passMaps = (List) destination$iv$iv;
        List $this$mapNotNullTo$iv$iv2 = passMaps;
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it2 = $this$mapNotNullTo$iv$iv2.iterator();
        while (it2.hasNext()) {
            MpvNodeValue mpvNodeValue2 = ((MpvNodeValue.MapValue) it2.next()).getValues().get("avg");
            MpvNodeValue.Integer integer = mpvNodeValue2 instanceof MpvNodeValue.Integer ? (MpvNodeValue.Integer) mpvNodeValue2 : null;
            if (integer != null) {
                Long lValueOf = Long.valueOf(integer.getValue());
                l2 = (lValueOf.longValue() > 0L ? 1 : (lValueOf.longValue() == 0L ? 0 : -1)) > 0 ? lValueOf : null;
            } else {
                l2 = null;
            }
            if (l2 != null) {
                destination$iv$iv2.add(l2);
            }
        }
        List averages = (List) destination$iv$iv2;
        List $this$mapNotNullTo$iv$iv3 = passMaps;
        Collection destination$iv$iv3 = new ArrayList();
        Iterator it3 = $this$mapNotNullTo$iv$iv3.iterator();
        while (it3.hasNext()) {
            MpvNodeValue mpvNodeValue3 = ((MpvNodeValue.MapValue) it3.next()).getValues().get("peak");
            MpvNodeValue.Integer integer2 = mpvNodeValue3 instanceof MpvNodeValue.Integer ? (MpvNodeValue.Integer) mpvNodeValue3 : null;
            if (integer2 != null) {
                Long lValueOf2 = Long.valueOf(integer2.getValue());
                l = (lValueOf2.longValue() > 0L ? 1 : (lValueOf2.longValue() == 0L ? 0 : -1)) > 0 ? lValueOf2 : null;
            } else {
                l = null;
            }
            if (l != null) {
                destination$iv$iv3.add(l);
            }
        }
        List peaks = (List) destination$iv$iv3;
        if (averages.isEmpty() && peaks.isEmpty()) {
            return null;
        }
        int size = passMaps.size();
        List list = !averages.isEmpty() ? averages : null;
        Long lValueOf3 = list != null ? Long.valueOf(CollectionsKt.sumOfLong(list)) : null;
        List list2 = !peaks.isEmpty() ? peaks : null;
        return new Anime4KVoPassSummary(size, lValueOf3, list2 != null ? Long.valueOf(CollectionsKt.sumOfLong(list2)) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean cancelAnime4KPerformanceMeasurement(boolean resumePlayback) {
        boolean ownedPause = this.anime4KPausedForWarmup;
        this.anime4KPausedForWarmup = false;
        this.anime4KAdaptationGeneration.incrementAndGet();
        Job job = this.anime4KAdaptationJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.anime4KAdaptationJob = null;
        if (ownedPause && resumePlayback) {
            synchronized (this.lifecycleLock) {
                LibMpv mpv = this.lib;
                Pointer ctx = this.mpvHandle;
                if (mpv != null && ctx != null && this.playbackPhase == DesktopPlaybackPhase.ACTIVE) {
                    mpv.mpv_set_property_string(ctx, "pause", "no");
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        return ownedPause;
    }

    public final void stop() {
        stopInternal(true);
    }

    private void release() {
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
        this.playbackGeneration.incrementAndGet();
        cancelAnime4KPerformanceMeasurement(false);
        this.currentQuality = Anime4KShaderManager.Quality.OFF;
        this.requestedAnime4KQuality = Anime4KShaderManager.Quality.OFF;
        this.currentVideoHeight = null;
        this.appliedAnime4KSourceHeight = null;
        this._effectiveAnime4KQuality.setValue("OFF");
        Job job = this.prepareJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.prepareJob = null;
        Job job2 = this.swapJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.swapJob = null;
        Job job3 = this.loadingTimeoutJob;
        if (job3 != null) {
            Job.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.loadingTimeoutJob = null;
        this.hlsProxy.setOnSourceFailed(null);
        Job job4 = this.linuxGpuFallbackJob;
        if (job4 != null) {
            Job.cancel$default(job4, (CancellationException) null, 1, (Object) null);
        }
        this.linuxGpuFallbackJob = null;
        this.activePlaybackRequest = null;
        this.linuxPlaybackRouteOverride = null;
        this.linuxGpuFallbackInProgress.set(false);
        synchronized (this.lifecycleLock) {
            this.discoveredLinuxVulkanDevices.clear();
            this.attemptedLinuxVulkanDevices.clear();
            this.selectedLinuxVulkanDevice = null;
            LibMpv mpv = this.lib;
            Pointer ctx = this.mpvHandle;
            if (mpv != null && ctx != null) {
                destroyNativeSession(mpv, ctx);
                this.mpvReady = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
            }
            this.videoImage = null;
            this.pixelBufMem = null;
            this.lastBufW = 0;
            this.lastBufH = 0;
            this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, false, false, 0L, 0L, 0L, null, false, 252));
            Unit unit = Unit.INSTANCE;
        }
        this.hlsProxy.release();
        this.currentCacheDurationSec = 0.0d;
    }

    public final void clearError() {
        this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, false, false, 0L, 0L, 0L, null, false, 191));
    }

    public final void clearWarning$KawaiiAnimesKMP_composeApp() {
        this._warning.setValue((Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void prepare$default$77cc72c8(PlatformPlayer platformPlayer, String str, Map map, boolean z, long j, boolean z2, int i) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            j = 0;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        Map map2 = map;
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(map2, "headers");
        platformPlayer.prepareInternal(str, map2, z, j, z2, true);
    }

    private void swapUrl(String url, Map<String, String> headers, boolean isOffline) {
        Pointer ctx;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        long generation = this.playbackGeneration.incrementAndGet();
        cancelAnime4KPerformanceMeasurement(false);
        this.currentVideoHeight = null;
        this.appliedAnime4KSourceHeight = null;
        Job job = this.prepareJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.swapJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        LibMpv mpv = this.lib;
        if (mpv == null || (ctx = this.mpvHandle) == null) {
            return;
        }
        synchronized (this.lifecycleLock) {
            if (isPlaybackGenerationCurrent(generation) && this.mpvHandle == ctx && this.lib == mpv) {
                Long positionMs = readPositionMs(mpv, ctx);
                long currentPos = positionMs != null ? positionMs.longValue() : ((PlaybackState) this._state.getValue()).getPositionMs();
                this.activePlaybackRequest = new DesktopPlaybackRequest(url, MapsKt.toMap(headers), isOffline, currentPos, false);
                if (this.isLinux) {
                    synchronized (this.lifecycleLock) {
                        this.attemptedLinuxVulkanDevices.clear();
                        Unit unit = Unit.INSTANCE;
                    }
                    this.linuxGpuFallbackInProgress.set(false);
                }
                this.pendingRestoreSeekMs = -1L;
                Long lValueOf = Long.valueOf(currentPos);
                long it = lValueOf.longValue();
                Long l = (it > 0L ? 1 : (it == 0L ? 0 : -1)) > 0 ? lValueOf : null;
                this.activeRestoreTargetMs = l != null ? l.longValue() : -1L;
                this.restoreSeekEventReceived = this.activeRestoreTargetMs >= 0;
                this.restoreUsedPreviousKeyframe = false;
                this.playbackPhase = DesktopPlaybackPhase.PREPARING;
                this.pausedForCache = false;
                this.seekingInProgress = false;
                this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) this._state.getValue(), false, false, false, 0L, 0L, 0L, null, false, 127));
                this.swapJob = BuildersKt.launch$default(this.scope, Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass3(generation, isOffline, headers, url, mpv, ctx, currentPos, null), 2, (Object) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopInternal(boolean cancelGpuFallback) {
        if (cancelGpuFallback) {
            Job job = this.linuxGpuFallbackJob;
            if (job != null) {
                Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.linuxGpuFallbackJob = null;
            this.linuxGpuFallbackInProgress.set(false);
        }
        this.playbackGeneration.incrementAndGet();
        cancelAnime4KPerformanceMeasurement(false);
        this.currentQuality = Anime4KShaderManager.Quality.OFF;
        this.requestedAnime4KQuality = Anime4KShaderManager.Quality.OFF;
        this.currentVideoHeight = null;
        this.appliedAnime4KSourceHeight = null;
        this._effectiveAnime4KQuality.setValue("OFF");
        Job job2 = this.prepareJob;
        if (job2 != null) {
            Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.prepareJob = null;
        Job job3 = this.swapJob;
        if (job3 != null) {
            Job.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.swapJob = null;
        Job job4 = this.loadingTimeoutJob;
        if (job4 != null) {
            Job.cancel$default(job4, (CancellationException) null, 1, (Object) null);
        }
        this.loadingTimeoutJob = null;
        this.hlsProxy.setOnSourceFailed(null);
        this.pendingRestoreSeekMs = -1L;
        this.activeRestoreTargetMs = -1L;
        this.restoreSeekEventReceived = false;
        this.restoreUsedPreviousKeyframe = false;
        long retainedPositionMs = ((PlaybackState) this._state.getValue()).getPositionMs();
        long retainedDurationMs = ((PlaybackState) this._state.getValue()).getDurationMs();
        synchronized (this.lifecycleLock) {
            LibMpv mpv = this.lib;
            Pointer ctx = this.mpvHandle;
            if (mpv != null && ctx != null) {
                mpv.mpv_set_property_string(ctx, "pause", "yes");
                Long positionMs = readPositionMs(mpv, ctx);
                retainedPositionMs = positionMs != null ? positionMs.longValue() : retainedPositionMs;
                retainedDurationMs = snapshotDurationMs();
                LibMpvKt.command(mpv, ctx, "change-list", "glsl-shaders", "clr", "");
                LibMpvKt.command(mpv, ctx, "stop");
                PrintStream printStream = System.out;
                destroyNativeSession(mpv, ctx);
                this.mpvReady = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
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
            this._state.setValue(new PlaybackState(false, false, false, retainedPositionMs, retainedDurationMs, retainedPositionMs + ((long) (this.currentCacheDurationSec * 1000.0d)), null, false, 198));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:170:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:297:0x01cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0122  */
    /* JADX WARN: Code duplicated, block: B:52:0x0139  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c2 A[Catch: all -> 0x095c, TryCatch #1 {, blocks: (B:22:0x004f, B:24:0x0056, B:29:0x0064, B:30:0x006f, B:34:0x00ce, B:36:0x00de, B:282:0x094f, B:37:0x00f2, B:39:0x0100, B:41:0x010c, B:43:0x0114, B:47:0x0124, B:49:0x0130, B:53:0x013b, B:58:0x0152, B:60:0x0164, B:63:0x017a, B:65:0x0187, B:66:0x0191, B:67:0x0192, B:68:0x01a8, B:72:0x01b0, B:74:0x01b3, B:76:0x01b5, B:78:0x01c2, B:79:0x01cc, B:80:0x01cd, B:81:0x01ea, B:85:0x01f2, B:87:0x01f5, B:89:0x01f7, B:90:0x020b, B:91:0x0245, B:93:0x024f, B:96:0x0259, B:98:0x026d, B:99:0x02c4, B:101:0x02cc, B:107:0x02e0, B:109:0x02e9, B:110:0x02f8, B:111:0x031e, B:113:0x0355, B:114:0x0361, B:116:0x036f, B:119:0x0379, B:121:0x03f0, B:130:0x041b, B:132:0x042d, B:134:0x0437, B:135:0x044f, B:137:0x0486, B:138:0x04ab, B:140:0x04cf, B:142:0x04d7, B:144:0x04df, B:146:0x04e9, B:149:0x056b, B:154:0x0583, B:156:0x058a, B:158:0x0595, B:160:0x05a5, B:164:0x05b3, B:166:0x05bf, B:168:0x05c9, B:171:0x05d1, B:173:0x05e8, B:175:0x05ef, B:180:0x0600, B:184:0x060c, B:189:0x061d, B:193:0x0629, B:195:0x0638, B:197:0x063f, B:202:0x0699, B:206:0x06a5, B:208:0x06b4, B:211:0x06fb, B:213:0x070a, B:215:0x0714, B:217:0x0728, B:220:0x073e, B:223:0x078a, B:225:0x079a, B:227:0x07a4, B:232:0x07bf, B:241:0x07e3, B:242:0x07e8, B:244:0x07f1, B:230:0x07b7, B:219:0x0732, B:246:0x0810, B:248:0x081f, B:250:0x0828, B:256:0x0844, B:257:0x0860, B:259:0x0878, B:260:0x0882, B:262:0x088a, B:266:0x089a, B:268:0x08a5, B:269:0x08ed, B:270:0x0913, B:275:0x0926, B:276:0x0933, B:281:0x0943), top: B:294:0x004f, inners: #0, #3 }] */
    public static final /* synthetic */ void access$eventLoop(PlatformPlayer $this, LibMpv mpv, Pointer ctx) {
        Integer num;
        String recommendation;
        String string;
        String string2;
        String selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp;
        String string3;
        PrintStream printStream = System.out;
        int i = 0;
        while (true) {
            synchronized ($this.eventWaitLock) {
                if ($this.isInitialized && $this.mpvHandle == ctx) {
                    Pointer pointerMpv_wait_event = mpv.mpv_wait_event(ctx, 0.1d);
                    synchronized ($this.lifecycleLock) {
                        if ($this.isInitialized && $this.mpvHandle == ctx) {
                            int eventId = MpvEvent.INSTANCE.getEventId(pointerMpv_wait_event);
                            switch (eventId) {
                                case 0:
                                    break;
                                case 1:
                                    PrintStream printStream2 = System.out;
                                    break;
                                case 2:
                                    Pointer data = MpvEvent.INSTANCE.getData(pointerMpv_wait_event);
                                    if (data != null) {
                                        Pointer pointer = data.getPointer(16L);
                                        if (pointer == null || (string3 = pointer.getString(0L)) == null) {
                                            string = "";
                                        } else {
                                            string = StringsKt.trim(string3).toString();
                                            if (string == null) {
                                                string = "";
                                            }
                                        }
                                        String str = string;
                                        Pointer pointer2 = data.getPointer(0L);
                                        if (pointer2 != null) {
                                            string2 = pointer2.getString(0L);
                                            if (string2 == null) {
                                                string2 = "?";
                                            }
                                        } else {
                                            string2 = "?";
                                        }
                                        String str2 = string2;
                                        if (str.length() > 0) {
                                            if ($this.isLinux && StringsKt.contains$default(str2, "libplacebo", false, 2, (Object) null)) {
                                                LinuxVideoAccelerationSupport linuxVideoAccelerationSupport = LinuxVideoAccelerationSupport.INSTANCE;
                                                String vulkanDeviceName$KawaiiAnimesKMP_composeApp = LinuxVideoAccelerationSupport.parseVulkanDeviceName$KawaiiAnimesKMP_composeApp(str);
                                                if (vulkanDeviceName$KawaiiAnimesKMP_composeApp != null) {
                                                    synchronized ($this.lifecycleLock) {
                                                        $this.discoveredLinuxVulkanDevices.add(vulkanDeviceName$KawaiiAnimesKMP_composeApp);
                                                        Unit unit = Unit.INSTANCE;
                                                    }
                                                    LinuxVideoAccelerationSupport linuxVideoAccelerationSupport2 = LinuxVideoAccelerationSupport.INSTANCE;
                                                    selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp = LinuxVideoAccelerationSupport.parseSelectedVulkanDeviceName$KawaiiAnimesKMP_composeApp(str);
                                                    if (selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp != null) {
                                                        synchronized ($this.lifecycleLock) {
                                                            $this.selectedLinuxVulkanDevice = selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp;
                                                            $this.discoveredLinuxVulkanDevices.add(selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp);
                                                            Unit unit2 = Unit.INSTANCE;
                                                        }
                                                    }
                                                } else {
                                                    LinuxVideoAccelerationSupport linuxVideoAccelerationSupport3 = LinuxVideoAccelerationSupport.INSTANCE;
                                                    selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp = LinuxVideoAccelerationSupport.parseSelectedVulkanDeviceName$KawaiiAnimesKMP_composeApp(str);
                                                    if (selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp != null) {
                                                        synchronized ($this.lifecycleLock) {
                                                            $this.selectedLinuxVulkanDevice = selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp;
                                                            $this.discoveredLinuxVulkanDevices.add(selectedVulkanDeviceName$KawaiiAnimesKMP_composeApp);
                                                            Unit unit3 = Unit.INSTANCE;
                                                        }
                                                    }
                                                }
                                            }
                                            String str3 = "[MPV-LOG] [" + str2 + "] " + PlatformPlayer_desktopKt.sanitizeDesktopMpvLog(str);
                                            PrintStream printStream3 = System.out;
                                        }
                                    }
                                    i++;
                                    break;
                                case 6:
                                    PrintStream printStream4 = System.out;
                                    $this.playbackPhase = DesktopPlaybackPhase.PREPARING;
                                    $this.pausedForCache = false;
                                    $this.seekingInProgress = false;
                                    $this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) $this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 125));
                                    i++;
                                    break;
                                case 7:
                                    Pointer data2 = MpvEvent.INSTANCE.getData(pointerMpv_wait_event);
                                    int i2 = data2 != null ? data2.getInt(0L) : -1;
                                    int i3 = i2;
                                    String str4 = "[MPV-EVT] END_FILE reason=" + i2;
                                    PrintStream printStream5 = System.out;
                                    if (!$this.hasFailedHlsSource()) {
                                        switch (i3) {
                                            case 0:
                                                $this.handlePlaybackEof(mpv, ctx);
                                                if (((PlaybackState) $this._state.getValue()).isEnded()) {
                                                    $this.playbackPhase = DesktopPlaybackPhase.IDLE;
                                                }
                                                break;
                                            case 4:
                                                Job job = $this.loadingTimeoutJob;
                                                if (job != null) {
                                                    Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                                }
                                                int i4 = data2 != null ? data2.getInt(4L) : -1;
                                                int i5 = i4;
                                                String str5 = "[MPV-EVT] END_FILE error, mpv_error=" + i4;
                                                PrintStream printStream6 = System.out;
                                                $this.playbackPhase = DesktopPlaybackPhase.ERROR;
                                                $this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) $this._state.getValue(), false, false, false, 0L, 0L, 0L, new PlaybackError(i5, "Error de reproducción (mpv: " + i5 + ")"), false, 188));
                                                break;
                                            default:
                                                $this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) $this._state.getValue(), false, false, false, 0L, 0L, 0L, null, false, 254));
                                                break;
                                        }
                                        i++;
                                    }
                                    break;
                                case 8:
                                    if ($this.playbackPhase != DesktopPlaybackPhase.ERROR) {
                                        PrintStream printStream7 = System.out;
                                        $this.playbackPhase = DesktopPlaybackPhase.LOADED;
                                        if ($this.pendingRestoreSeekMs >= 0) {
                                            long j = $this.pendingRestoreSeekMs;
                                            $this.pendingRestoreSeekMs = -1L;
                                            $this.activeRestoreTargetMs = j;
                                            $this.restoreSeekEventReceived = false;
                                            $this.restoreUsedPreviousKeyframe = false;
                                            $this.playbackPhase = DesktopPlaybackPhase.SEEKING;
                                            String str6 = "[MPV-EVT] Restoring position: " + j + "ms";
                                            PrintStream printStream8 = System.out;
                                            LibMpvKt.command(mpv, ctx, "seek", String.valueOf(j / 1000.0d), "absolute+exact");
                                        }
                                        DesktopPlaybackRequest desktopPlaybackRequest = $this.activePlaybackRequest;
                                        boolean z = desktopPlaybackRequest != null && desktopPlaybackRequest.isOffline();
                                        if (z && $this.activeRestoreTargetMs >= 0) {
                                            $this.armLoadingTimeout($this.playbackGeneration.get(), true, mpv, ctx, true);
                                        }
                                        $this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) $this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 188));
                                        i++;
                                    } else {
                                        PrintStream printStream9 = System.out;
                                    }
                                    break;
                                case 11:
                                    PrintStream printStream10 = System.out;
                                    if (!$this.mpvReady.isCompleted()) {
                                        PrintStream printStream11 = System.out;
                                        $this.mpvReady.complete(Unit.INSTANCE);
                                    }
                                    i++;
                                    break;
                                case 20:
                                    $this.seekingInProgress = true;
                                    $this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) $this._state.getValue(), false, true, false, 0L, 0L, 0L, null, false, 125));
                                    $this.recordDiagnosticSnapshot$KawaiiAnimesKMP_composeApp("seek");
                                    if ($this.playbackPhase == DesktopPlaybackPhase.SEEKING) {
                                        $this.restoreSeekEventReceived = true;
                                        PrintStream printStream12 = System.out;
                                    }
                                    i++;
                                    break;
                                case 21:
                                    PrintStream printStream13 = System.out;
                                    if ($this.playbackPhase != DesktopPlaybackPhase.ERROR) {
                                        String strLogPlaybackBackend$property = logPlaybackBackend$property(mpv, ctx, "video-codec");
                                        String strLogPlaybackBackend$property2 = logPlaybackBackend$property(mpv, ctx, "hwdec-current");
                                        String strLogPlaybackBackend$property3 = logPlaybackBackend$property(mpv, ctx, "hwdec-interop");
                                        String strLogPlaybackBackend$property4 = logPlaybackBackend$property(mpv, ctx, "current-gpu-context");
                                        String strLogPlaybackBackend$property5 = logPlaybackBackend$property(mpv, ctx, "current-tracks/video/codec-profile");
                                        String strLogPlaybackBackend$property6 = logPlaybackBackend$property(mpv, ctx, "video-params/pixelformat");
                                        String strLogPlaybackBackend$property7 = logPlaybackBackend$property(mpv, ctx, "video-params/hw-pixelformat");
                                        String strLogPlaybackBackend$property8 = logPlaybackBackend$property(mpv, ctx, "video-params/w");
                                        String strLogPlaybackBackend$property9 = logPlaybackBackend$property(mpv, ctx, "video-params/h");
                                        PlatformPlayer platformPlayer = $this;
                                        Integer intOrNull = StringsKt.toIntOrNull(strLogPlaybackBackend$property9);
                                        if (intOrNull != null) {
                                            platformPlayer = platformPlayer;
                                            num = intOrNull.intValue() > 0 ? intOrNull : null;
                                        } else {
                                            num = null;
                                        }
                                        platformPlayer.currentVideoHeight = num;
                                        $this.diagnosticDecoderBackend = strLogPlaybackBackend$property2;
                                        if ($this.isLinux && !Intrinsics.areEqual(strLogPlaybackBackend$property4, "unknown")) {
                                            $this.diagnosticPresentationMode = "wid-" + strLogPlaybackBackend$property4;
                                            $this.diagnosticPresentationInfo = "libmpv native window embedding (" + strLogPlaybackBackend$property4 + ")";
                                        }
                                        DesktopPlatform desktopPlatform = DesktopPlatform.INSTANCE;
                                        boolean zDesktopPlaybackUsesZeroCopy = PlatformPlayer_desktopKt.desktopPlaybackUsesZeroCopy(DesktopPlatform.getOperatingSystem(), strLogPlaybackBackend$property4, strLogPlaybackBackend$property2);
                                        String str7 = strLogPlaybackBackend$property4 + "|" + strLogPlaybackBackend$property + "|" + strLogPlaybackBackend$property5 + "|" + strLogPlaybackBackend$property8 + "|" + strLogPlaybackBackend$property9 + "|" + strLogPlaybackBackend$property2 + "|" + strLogPlaybackBackend$property3 + "|" + strLogPlaybackBackend$property6 + "|" + strLogPlaybackBackend$property7 + "|" + zDesktopPlaybackUsesZeroCopy;
                                        if (!Intrinsics.areEqual(str7, $this.lastLoggedPlaybackBackend)) {
                                            $this.lastLoggedPlaybackBackend = str7;
                                            String str8 = "[MPV-DECODER] context=" + strLogPlaybackBackend$property4 + " codec=" + strLogPlaybackBackend$property + " profile=" + strLogPlaybackBackend$property5 + " size=" + strLogPlaybackBackend$property8 + "x" + strLogPlaybackBackend$property9 + " pixfmt=" + strLogPlaybackBackend$property6 + " hw-pixfmt=" + strLogPlaybackBackend$property7 + " hwdec=" + strLogPlaybackBackend$property2 + " interop=" + strLogPlaybackBackend$property3 + " zero-copy=" + zDesktopPlaybackUsesZeroCopy;
                                            PrintStream printStream14 = System.out;
                                        }
                                        DesktopPlaybackBackend desktopPlaybackBackend = new DesktopPlaybackBackend(strLogPlaybackBackend$property, strLogPlaybackBackend$property2, strLogPlaybackBackend$property4, strLogPlaybackBackend$property6, strLogPlaybackBackend$property5, strLogPlaybackBackend$property7, strLogPlaybackBackend$property3, strLogPlaybackBackend$property8, strLogPlaybackBackend$property9, zDesktopPlaybackUsesZeroCopy);
                                        if ($this.isLinux && !desktopPlaybackBackend.getHasUsableLinuxVideoOutput()) {
                                            Job job2 = $this.loadingTimeoutJob;
                                            if (job2 != null) {
                                                Job.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                                            }
                                            $this.activeRestoreTargetMs = -1L;
                                            $this.restoreSeekEventReceived = false;
                                            $this.restoreUsedPreviousKeyframe = false;
                                            $this.playbackPhase = DesktopPlaybackPhase.ERROR;
                                            LibMpvKt.command(mpv, ctx, "stop");
                                            $this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) $this._state.getValue(), false, false, false, 0L, 0L, 0L, new PlaybackError(-8, desktopPlaybackBackend.getLinuxFailureMessage()), false, 188));
                                            String str9 = "[MPV-EVT] Rejected PLAYBACK_RESTART without usable video output: context=" + desktopPlaybackBackend.getGpuContext() + " codec=" + desktopPlaybackBackend.getCodec() + " pixfmt=" + desktopPlaybackBackend.getPixelFormat();
                                            PrintStream printStream15 = System.out;
                                        } else {
                                            String hwdec = desktopPlaybackBackend.getHwdec();
                                            if (!$this.scheduleLinuxGpuFallback(mpv, ctx, desktopPlaybackBackend)) {
                                                String strFallbackWarning$KawaiiAnimesKMP_composeApp = (!$this.isLinux || LinuxVideoAccelerationSupport.INSTANCE.isDirectHardwareDecoder$KawaiiAnimesKMP_composeApp(hwdec)) ? null : LinuxVideoAccelerationSupport.INSTANCE.fallbackWarning$KawaiiAnimesKMP_composeApp(hwdec, $this.configuredHwdec);
                                                if ($this.isLinux && strFallbackWarning$KawaiiAnimesKMP_composeApp == null && $this.recommendedDriverWarningShown.compareAndSet(false, true)) {
                                                    LinuxVideoDriverIssue recommendedDriverIssue = LinuxVideoAccelerationSupport.INSTANCE.getRecommendedDriverIssue();
                                                    if (recommendedDriverIssue != null) {
                                                        recommendation = recommendedDriverIssue.getRecommendation();
                                                    } else {
                                                        recommendation = null;
                                                    }
                                                } else {
                                                    recommendation = null;
                                                }
                                                String str10 = recommendation;
                                                long j2 = $this.activeRestoreTargetMs;
                                                Long positionMs = $this.readPositionMs(mpv, ctx);
                                                if (j2 >= 0 && !$this.restoreSeekEventReceived) {
                                                    PrintStream printStream16 = System.out;
                                                } else if (j2 >= 0 && $this.restoreSeekEventReceived && positionMs == null) {
                                                    PrintStream printStream17 = System.out;
                                                } else if (j2 >= 0 && $this.restoreSeekEventReceived && positionMs != null && positionMs.longValue() > j2 + 500 && !$this.restoreUsedPreviousKeyframe) {
                                                    $this.restoreUsedPreviousKeyframe = true;
                                                    $this.restoreSeekEventReceived = false;
                                                    long jCoerceAtLeast = RangesKt.coerceAtLeast(j2 - 40000, 0L);
                                                    String str11 = "[MPV-EVT] Exact restore landed late: target=" + j2 + "ms actual=" + j2 + "ms; retrying from safe anchor=" + positionMs + "ms";
                                                    PrintStream printStream18 = System.out;
                                                    LibMpvKt.command(mpv, ctx, "seek", String.valueOf(jCoerceAtLeast / 1000.0d), "absolute+keyframes");
                                                } else if (j2 >= 0 && $this.restoreSeekEventReceived && positionMs != null && positionMs.longValue() > j2 + 500) {
                                                    $this.activeRestoreTargetMs = -1L;
                                                    $this.restoreSeekEventReceived = false;
                                                    $this.restoreUsedPreviousKeyframe = false;
                                                    $this.playbackPhase = DesktopPlaybackPhase.SEEKING;
                                                    PrintStream printStream19 = System.out;
                                                    LibMpvKt.command(mpv, ctx, "seek", String.valueOf(0.0d / 1000.0d), "absolute+keyframes");
                                                } else {
                                                    $this.activeRestoreTargetMs = -1L;
                                                    Job job3 = $this.loadingTimeoutJob;
                                                    if (job3 != null) {
                                                        Job.cancel$default(job3, (CancellationException) null, 1, (Object) null);
                                                    }
                                                    $this.restoreSeekEventReceived = false;
                                                    $this.restoreUsedPreviousKeyframe = false;
                                                    if ($this.playbackPhase == DesktopPlaybackPhase.LOADED || $this.playbackPhase == DesktopPlaybackPhase.SEEKING) {
                                                        mpv.mpv_set_property_string(ctx, "pause", "no");
                                                    }
                                                    $this.playbackPhase = DesktopPlaybackPhase.ACTIVE;
                                                    $this.pausedForCache = false;
                                                    $this.seekingInProgress = false;
                                                    $this._state.setValue(PlaybackState.copy$default$5b8a5aa((PlaybackState) $this._state.getValue(), isNativePlaying(mpv, ctx), false, false, 0L, 0L, 0L, null, false, 124));
                                                    MutableStateFlow<String> mutableStateFlow = $this._warning;
                                                    String str12 = strFallbackWarning$KawaiiAnimesKMP_composeApp;
                                                    if (str12 == null) {
                                                        str12 = str10;
                                                    }
                                                    mutableStateFlow.setValue(str12);
                                                    Integer num2 = $this.currentVideoHeight;
                                                    if (num2 != null) {
                                                        int iIntValue = num2.intValue();
                                                        Integer num3 = $this.appliedAnime4KSourceHeight;
                                                        if (num3 == null || num3.intValue() != iIntValue) {
                                                            Anime4KShaderManager.Quality quality = $this.currentQuality;
                                                            Anime4KShaderManager.Quality quality2 = !(quality == Anime4KShaderManager.Quality.OFF) ? quality : null;
                                                            if (quality2 == null) {
                                                                quality2 = $this.requestedAnime4KQuality;
                                                            }
                                                            Anime4KShaderManager.Quality quality3 = quality2;
                                                            if (quality2 != Anime4KShaderManager.Quality.OFF) {
                                                                BuildersKt.launch$default($this.scope, (CoroutineContext) null, (CoroutineStart) null, $this.new AnonymousClass1(quality3, null), 3, (Object) null);
                                                            }
                                                        }
                                                    }
                                                    i++;
                                                }
                                            }
                                        }
                                    } else {
                                        PrintStream printStream20 = System.out;
                                    }
                                    break;
                                case 22:
                                    Pointer data3 = MpvEvent.INSTANCE.getData(pointerMpv_wait_event);
                                    if (data3 != null) {
                                        $this.handlePropertyChange(mpv, ctx, data3);
                                        i++;
                                    }
                                    break;
                                default:
                                    if (i < 20) {
                                        String str13 = "[MPV-EVT] event=" + eventId;
                                        PrintStream printStream21 = System.out;
                                    }
                                    i++;
                                    break;
                            }
                        }
                    }
                }
            }
            String str14 = "[MPV-EVT] Event loop ended, events=" + i;
            PrintStream printStream22 = System.out;
        }
        String str15 = "[MPV-EVT] Event loop ended, events=" + i;
        PrintStream printStream23 = System.out;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0097  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:28:0x0118  */
    /* JADX WARN: Code duplicated, block: B:32:0x0126  */
    /* JADX WARN: Code duplicated, block: B:36:0x0172  */
    /* JADX WARN: Code duplicated, block: B:50:0x0247  */
    /* JADX WARN: Code duplicated, block: B:52:0x024f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0265  */
    /* JADX WARN: Code duplicated, block: B:7:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x016b -> B:19:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0179 -> B:19:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0187 -> B:19:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0195 -> B:19:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x01a3 -> B:19:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0262 -> B:19:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0265 -> B:19:0x0090). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:28:0x0118
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final /* synthetic */ java.lang.Object access$renderLoopSw(com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instruction units count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer.access$renderLoopSw(com.darkdeveloper.kawaiianimes.ui.player.platform.PlatformPlayer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final /* synthetic */ void access$installProxyFailureHandler(PlatformPlayer $this, long generation) {
        $this.hlsProxy.setOnSourceFailed((v2) -> {
            return installProxyFailureHandler$lambda$0(r1, r2, v2);
        });
    }

    public static final /* synthetic */ void access$applyNetworkHeaders(PlatformPlayer $this, LibMpv mpv, Pointer ctx, String streamUrl, Map headers) {
        boolean z;
        Map<String, String> mapPlaybackHeaders = StreamingRequestPolicy.INSTANCE.playbackHeaders(streamUrl, headers, StreamingClientProfile.MOBILE);
        String strReplace$default = StringsKt.replace$default("Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1", ",", "", false, 4, (Object) null);
        mpv.mpv_set_property_string(ctx, "user-agent", strReplace$default);
        String str = null;
        for (Map.Entry<String, String> entry : mapPlaybackHeaders.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String lowerCase = key.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!Intrinsics.areEqual(lowerCase, "referer")) {
                String lowerCase2 = key.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase2, "referrer")) {
                }
            }
            str = value;
            mpv.mpv_set_property_string(ctx, "referrer", value);
        }
        Map mutableMap = MapsKt.toMutableMap(mapPlaybackHeaders);
        Set setKeySet = mutableMap.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator it = setKeySet.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (StringsKt.equals((String) it.next(), "User-Agent", true)) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
            break;
        }
        if (z) {
            mutableMap.put("User-Agent", strReplace$default);
        }
        mutableMap.put("Connection", "close");
        if (!mutableMap.isEmpty()) {
            mpv.mpv_set_property_string(ctx, "http-header-fields", CollectionsKt.joinToString$default(mutableMap.entrySet(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, PlatformPlayer::applyNetworkHeaders$lambda$2, 30, (Object) null));
        }
        StringBuilder sb = new StringBuilder();
        String str2 = str;
        if (str2 != null) {
            sb.append("Referer: " + StringsKt.replace$default(str2, ",", "%2C", false, 4, (Object) null) + "\r\n");
        }
        sb.append("Accept: */*\r\n");
        sb.append("Connection: close\r\n");
        String str3 = "user_agent=" + strReplace$default + ",http_persistent=0,headers=" + StringsKt.replace$default(sb.toString(), ",", "\\,", false, 4, (Object) null);
        mpv.mpv_set_property_string(ctx, "demuxer-lavf-o", str3);
        mpv.mpv_set_property_string(ctx, "stream-lavf-o", str3);
        String str4 = "[MPV-NET] Request headers applied (" + mutableMap.size() + " fields)";
        PrintStream printStream = System.out;
    }

    public static final /* synthetic */ boolean access$isAnime4KPlaybackHealthy(PlatformPlayer $this, long adaptationToken, long playbackToken, Anime4KShaderManager.Quality quality, Pointer ctx) {
        PlaybackState playbackState = (PlaybackState) $this._state.getValue();
        return $this.isAnime4KMeasurementCurrent(adaptationToken, playbackToken, quality, ctx) && playbackState.isPlaying() && !playbackState.isBuffering() && playbackState.getError() == null;
    }

    public static final /* synthetic */ Anime4KVoPassSummary access$readFreshVoPasses(PlatformPlayer $this, LibMpv mpv, Pointer ctx) {
        Long l;
        Long l2;
        MpvNodeValue nodeProperty = LibMpvKt.readNodeProperty(mpv, ctx, "vo-passes");
        MpvNodeValue.MapValue mapValue = nodeProperty instanceof MpvNodeValue.MapValue ? (MpvNodeValue.MapValue) nodeProperty : null;
        if (mapValue == null) {
            return null;
        }
        MpvNodeValue mpvNodeValue = mapValue.getValues().get("fresh");
        MpvNodeValue.ArrayValue arrayValue = mpvNodeValue instanceof MpvNodeValue.ArrayValue ? (MpvNodeValue.ArrayValue) mpvNodeValue : null;
        if (arrayValue == null) {
            return null;
        }
        List<MpvNodeValue> values = arrayValue.getValues();
        ArrayList arrayList = new ArrayList();
        for (MpvNodeValue mpvNodeValue2 : values) {
            MpvNodeValue.MapValue mapValue2 = mpvNodeValue2 instanceof MpvNodeValue.MapValue ? (MpvNodeValue.MapValue) mpvNodeValue2 : null;
            if (mapValue2 != null) {
                arrayList.add(mapValue2);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            MpvNodeValue mpvNodeValue3 = ((MpvNodeValue.MapValue) it.next()).getValues().get("avg");
            MpvNodeValue.Integer integer = mpvNodeValue3 instanceof MpvNodeValue.Integer ? (MpvNodeValue.Integer) mpvNodeValue3 : null;
            if (integer != null) {
                Long lValueOf = Long.valueOf(integer.getValue());
                l2 = (lValueOf.longValue() > 0L ? 1 : (lValueOf.longValue() == 0L ? 0 : -1)) > 0 ? lValueOf : null;
            } else {
                l2 = null;
            }
            if (l2 != null) {
                arrayList4.add(l2);
            }
        }
        ArrayList arrayList5 = arrayList4;
        ArrayList arrayList6 = arrayList2;
        ArrayList arrayList7 = new ArrayList();
        Iterator it2 = arrayList6.iterator();
        while (it2.hasNext()) {
            MpvNodeValue mpvNodeValue4 = ((MpvNodeValue.MapValue) it2.next()).getValues().get("peak");
            MpvNodeValue.Integer integer2 = mpvNodeValue4 instanceof MpvNodeValue.Integer ? (MpvNodeValue.Integer) mpvNodeValue4 : null;
            if (integer2 != null) {
                Long lValueOf2 = Long.valueOf(integer2.getValue());
                l = (lValueOf2.longValue() > 0L ? 1 : (lValueOf2.longValue() == 0L ? 0 : -1)) > 0 ? lValueOf2 : null;
            } else {
                l = null;
            }
            if (l != null) {
                arrayList7.add(l);
            }
        }
        ArrayList arrayList8 = arrayList7;
        if (arrayList5.isEmpty() && arrayList8.isEmpty()) {
            return null;
        }
        int size = arrayList2.size();
        ArrayList arrayList9 = !arrayList5.isEmpty() ? arrayList5 : null;
        Long lValueOf3 = arrayList9 != null ? Long.valueOf(CollectionsKt.sumOfLong(arrayList9)) : null;
        ArrayList arrayList10 = !arrayList8.isEmpty() ? arrayList8 : null;
        return new Anime4KVoPassSummary(size, lValueOf3, arrayList10 != null ? Long.valueOf(CollectionsKt.sumOfLong(arrayList10)) : null);
    }
}
