package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.Dialog_skikoKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.di.ApplicationScope;
import com.darkdeveloper.kawaiianimes.domain.repository.AppSettingsRepository;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Clock;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: ChristmasGreetingDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreetingDialogKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a \u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003\u001a.\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0011H\u0000\u001a)\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0007b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010\u0018\u001a5\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010 \u001a?\u0010!\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\u00112\b\b\u0002\u0010\"\u001a\u00020#H\u0001b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010$\u001a1\u0010%\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010&\u001a\u00020'H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0004\b(\u0010)\"\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u0010\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u0010\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u0010\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u0010\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006*²\u0006\n\u0010+\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"christmasGreetingForDate", "Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreeting;", "year", "", "month", "dayOfMonth", "DialogSurface", "Landroidx/compose/ui/graphics/Color;", "J", "VerseSurface", "AccentGold", "WarmCream", "SoftBody", "observeGreetingDate", "Lkotlinx/coroutines/flow/Flow;", "Lcom/darkdeveloper/kawaiianimes/ui/branding/LocalCalendarDate;", "readDate", "Lkotlin/Function0;", "nowMillis", "", "ChristmasGreetingHost", "", "enabled", "", "(ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ChristmasGreetingDialog", "greeting", "onDismiss", "(Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreeting;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ChristmasGreetingCard", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreeting;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "GreetingBody", "illustrationHeight", "Landroidx/compose/ui/unit/Dp;", "GreetingBody-ziNgDLE", "(Lcom/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreeting;FLandroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "today", "visible"})
@SourceDebugExtension({"SMAP\nChristmasGreetingDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChristmasGreetingDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreetingDialogKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Inject.kt\norg/koin/compose/InjectKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,333:1\n75#2:334\n75#2:517\n1047#3,6:335\n1047#3,6:341\n1047#3,6:347\n1128#3,3:358\n1131#3,3:362\n1128#3,3:370\n1131#3,3:374\n1047#3,6:377\n1047#3,6:383\n1047#3,6:389\n1047#3,6:395\n1047#3,6:401\n1047#3,6:410\n90#4:353\n88#4,4:354\n92#4:361\n90#4:365\n88#4,4:366\n92#4:373\n142#5:407\n142#5:408\n142#5:409\n142#5:416\n142#5:417\n142#5:418\n142#5:487\n142#5:488\n142#5:518\n142#5:519\n142#5:520\n142#5:609\n142#5:610\n142#5:611\n87#6:419\n84#6,9:420\n87#6,6:489\n87#6,6:521\n94#6:552\n94#6:556\n94#6:560\n87#6:576\n83#6,10:577\n94#6:615\n81#7,6:429\n88#7,6:444\n81#7,6:461\n88#7,6:476\n96#7:485\n81#7,6:495\n88#7,6:510\n81#7,6:527\n88#7,6:542\n96#7:551\n96#7:555\n96#7:559\n81#7,6:587\n88#7,6:602\n96#7:614\n402#8,9:435\n411#8:450\n402#8,9:467\n411#8,3:482\n402#8,9:501\n411#8:516\n402#8,9:533\n411#8,3:548\n412#8,2:553\n412#8,2:557\n402#8,9:593\n411#8:608\n412#8,2:612\n70#9:451\n67#9,9:452\n77#9:486\n85#10:561\n85#10:562\n117#10,2:563\n72#11,11:565\n*S KotlinDebug\n*F\n+ 1 ChristmasGreetingDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreetingDialogKt\n*L\n138#1:334\n295#1:517\n139#1:335,6\n140#1:341,6\n141#1:347,6\n145#1:358,3\n145#1:362,3\n146#1:370,3\n146#1:374,3\n147#1:377,6\n149#1:383,6\n159#1:389,6\n190#1:395,6\n191#1:401,6\n202#1:410,6\n145#1:353\n145#1:354,4\n145#1:361\n146#1:365\n146#1:366,4\n146#1:373\n195#1:407\n199#1:408\n200#1:409\n212#1:416\n213#1:417\n251#1:418\n277#1:487\n279#1:488\n301#1:518\n302#1:519\n304#1:520\n226#1:609\n227#1:610\n229#1:611\n253#1:419\n253#1:420,9\n276#1:489,6\n296#1:521,6\n296#1:552\n276#1:556\n253#1:560\n215#1:576\n215#1:577,10\n215#1:615\n253#1:429,6\n253#1:444,6\n257#1:461,6\n257#1:476,6\n257#1:485\n276#1:495,6\n276#1:510,6\n296#1:527,6\n296#1:542,6\n296#1:551\n276#1:555\n253#1:559\n215#1:587,6\n215#1:602,6\n215#1:614\n253#1:435,9\n253#1:450\n257#1:467,9\n257#1:482,3\n276#1:501,9\n276#1:516\n296#1:533,9\n296#1:548,3\n276#1:553,2\n253#1:557,2\n215#1:593,9\n215#1:608\n215#1:612,2\n257#1:451\n257#1:452,9\n257#1:486\n140#1:561\n147#1:562\n147#1:563,2\n219#1:565,11\n*E\n"})
public final class ChristmasGreetingDialogKt {
    private static final long DialogSurface = ColorKt.Color(4279374618L);
    private static final long VerseSurface = ColorKt.Color(4279901481L);
    private static final long AccentGold = ColorKt.Color(4294956367L);
    private static final long WarmCream = ColorKt.Color(4294374119L);
    private static final long SoftBody = ColorKt.Color(4291152342L);

    /* JADX INFO: compiled from: ChristmasGreetingDialog.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreetingDialogKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChristmasGreetingKind.values().length];
            try {
                iArr[ChristmasGreetingKind.CHRISTMAS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChristmasGreetingKind.NEW_YEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Unit ChristmasGreetingHost$lambda$0(boolean $enabled, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasGreetingHost($enabled, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ChristmasGreetingHost$lambda$5(boolean $enabled, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasGreetingHost($enabled, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ChristmasGreetingHost$lambda$10(boolean $enabled, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasGreetingHost($enabled, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ChristmasGreetingHost$lambda$12(boolean $enabled, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasGreetingHost($enabled, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ChristmasGreetingDialog$lambda$1(ChristmasGreeting $greeting, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        ChristmasGreetingDialog($greeting, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ChristmasGreetingCard$lambda$4(ChristmasGreeting $greeting, Function0 $onDismiss, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        ChristmasGreetingCard($greeting, $onDismiss, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit GreetingBody_ziNgDLE$lambda$1(ChristmasGreeting $greeting, float $illustrationHeight, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        m898GreetingBodyziNgDLE($greeting, $illustrationHeight, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static ChristmasGreeting christmasGreetingForDate(int year, int month, int dayOfMonth) {
        if (month == 12) {
            boolean z = 24 <= dayOfMonth && dayOfMonth < 26;
            if (z) {
                return new ChristmasGreeting(year + "-christmas", dayOfMonth == 24 ? "✦ NOCHEBUENA" : "✦ NAVIDAD", "¡Feliz Navidad! Nació el Salvador", "«Que os ha nacido hoy, en la ciudad de David, un Salvador, que es CRISTO el Señor.»", "Lucas 2:11 (RVR1960)", "Desde KawaiiAnimes te deseamos una Navidad llena de paz, amor y la bendición de Dios junto a los tuyos.", ChristmasGreetingKind.CHRISTMAS);
            }
        }
        if (month == 12 && dayOfMonth == 31) {
            return new ChristmasGreeting(year + "-newyear", "✦ FIN DE AÑO", "Gracias a Dios por este año", "«Dad gracias en todo, porque esta es la voluntad de Dios para con vosotros en Cristo Jesús.»", "1 Tesalonicenses 5:18 (RVR1960)", "Gracias por acompañarnos en KawaiiAnimes. Que Dios guíe y bendiga cada paso tuyo en el año que comienza.", ChristmasGreetingKind.NEW_YEAR);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingDialogKt$observeGreetingDate$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChristmasGreetingDialog.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreetingDialogKt$observeGreetingDate$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<LocalCalendarDate> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, SeasonalBranding_desktopKt.class, "currentLocalCalendarDate", "currentLocalCalendarDate()Lcom/darkdeveloper/kawaiianimes/ui/branding/LocalCalendarDate;", 1);
        }

        private static LocalCalendarDate invoke() {
            return SeasonalBranding_desktopKt.currentLocalCalendarDate();
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final /* bridge */ /* synthetic */ Object m903invoke() {
            return SeasonalBranding_desktopKt.currentLocalCalendarDate();
        }
    }

    private static /* synthetic */ Flow observeGreetingDate$default$49310e56(Function0 function0, Function0 function1, int i) {
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        Function0 function2 = ChristmasGreetingDialogKt::observeGreetingDate$lambda$0;
        Intrinsics.checkNotNullParameter(anonymousClass1, "readDate");
        Intrinsics.checkNotNullParameter(function2, "nowMillis");
        return FlowKt.distinctUntilChanged(FlowKt.flow(new AnonymousClass3(function2, anonymousClass1, null)));
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingDialogKt$observeGreetingDate$3, reason: invalid class name */
    /* JADX INFO: compiled from: ChristmasGreetingDialog.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/ChristmasGreetingDialogKt$observeGreetingDate$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/darkdeveloper/kawaiianimes/ui/branding/LocalCalendarDate;"})
    @DebugMetadata(f = "ChristmasGreetingDialog.kt", l = {125, 126}, nl = {126, -1}, i = {0, 0, 1, 1}, s = {"L$0", "J$0", "L$0", "J$0"}, n = {"$this$flow", "now", "$this$flow", "now"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingDialogKt$observeGreetingDate$3", v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super LocalCalendarDate>, Continuation<? super Unit>, Object> {
        private long J$0;
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ Function0<Long> $nowMillis;
        private /* synthetic */ Function0<LocalCalendarDate> $readDate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Function0<Long> function0, Function0<LocalCalendarDate> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$nowMillis = function0;
            this.$readDate = function1;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass3 = new AnonymousClass3(this.$nowMillis, this.$readDate, continuation);
            anonymousClass3.L$0 = value;
            return anonymousClass3;
        }

        private Object invoke(FlowCollector<? super LocalCalendarDate> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:7:0x0067  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x00ae -> B:5:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x00b1
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 202
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingDialogKt.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((FlowCollector) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private static final long observeGreetingDate$lambda$0() {
        return Clock.System.INSTANCE.now().toEpochMilliseconds();
    }

    private static Flow<LocalCalendarDate> observeGreetingDate(Function0<LocalCalendarDate> function0, Function0<Long> function1) {
        Intrinsics.checkNotNullParameter(function0, "readDate");
        Intrinsics.checkNotNullParameter(function1, "nowMillis");
        return FlowKt.distinctUntilChanged(FlowKt.flow(new AnonymousClass3(function1, function0, null)));
    }

    /* JADX WARN: Code duplicated, block: B:104:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:108:0x042c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0436  */
    /* JADX WARN: Code duplicated, block: B:113:0x0445 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:114:0x0446  */
    /* JADX WARN: Code duplicated, block: B:118:0x0489  */
    /* JADX WARN: Code duplicated, block: B:123:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:126:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:129:0x04e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:42:0x0136  */
    /* JADX WARN: Code duplicated, block: B:45:0x0156  */
    /* JADX WARN: Code duplicated, block: B:46:0x016e  */
    /* JADX WARN: Code duplicated, block: B:51:0x01af  */
    /* JADX WARN: Code duplicated, block: B:53:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:55:0x01db  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ea A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:61:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:63:0x0200  */
    /* JADX WARN: Code duplicated, block: B:64:0x0205  */
    /* JADX WARN: Code duplicated, block: B:66:0x0218  */
    /* JADX WARN: Code duplicated, block: B:68:0x021f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0244  */
    /* JADX WARN: Code duplicated, block: B:76:0x0262  */
    /* JADX WARN: Code duplicated, block: B:78:0x026c  */
    /* JADX WARN: Code duplicated, block: B:81:0x027b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x027c  */
    /* JADX WARN: Code duplicated, block: B:86:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:92:0x031f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0377  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -393312517, startOffset = 5474, endOffset = 6573)
    @Composable
    public static final void ChristmasGreetingHost(boolean enabled, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        CompositionLocal this_$iv;
        boolean z2;
        boolean z3;
        Object it$iv;
        Object obj;
        Flow flow;
        Object it$iv2;
        Object obj2;
        State today$delegate;
        boolean invalid$iv;
        int year;
        int month;
        int dayOfMonth;
        Object christmasGreeting;
        Object obj3;
        boolean z4;
        String str;
        ChristmasGreeting greeting;
        Scope scope$iv;
        boolean invalid$iv$iv;
        Object obj4;
        AppSettingsRepository settingsRepository;
        Scope scope$iv2;
        boolean invalid$iv$iv2;
        Object obj5;
        ApplicationScope applicationScope;
        boolean invalid$iv2;
        Object obj6;
        State state;
        String storageKey;
        AppSettingsRepository appSettingsRepository;
        boolean invalid$iv3;
        Object obj7;
        ChristmasGreeting christmasGreeting2;
        boolean invalid$iv4;
        Object obj8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup4;
        Composer $composer2 = $composer.startRestartGroup(-393312517);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(enabled) ? 4 : 2;
            }
            if (($dirty & 3) != 2) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 1) != 0) {
                    enabled = true;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-393312517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingHost (ChristmasGreetingDialog.kt:136)");
                }
                if (enabled) {
                    $composer2.startReplaceGroup(-16204187);
                    this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                    if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    $composer2.endReplaceGroup();
                    z3 = z2;
                } else {
                    $composer2.startReplaceGroup(-502341524);
                    $composer2.endReplaceGroup();
                    z3 = true;
                }
                if (z3) {
                    scopeUpdateScopeEndRestartGroup4 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup4 != null) {
                        boolean z5 = enabled;
                        scopeUpdateScopeEndRestartGroup4.updateScope((v3, v4) -> {
                            return ChristmasGreetingHost$lambda$0(r1, r2, r3, v3, v4);
                        });
                        return;
                    }
                    return;
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
                    Function0 function0 = ChristmasGreetingDialogKt::observeGreetingDate$lambda$0;
                    Intrinsics.checkNotNullParameter(anonymousClass1, "readDate");
                    Intrinsics.checkNotNullParameter(function0, "nowMillis");
                    Object value$iv = FlowKt.distinctUntilChanged(FlowKt.flow(new AnonymousClass3(function0, anonymousClass1, null)));
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                flow = (Flow) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = SeasonalBranding_desktopKt.currentLocalCalendarDate();
                    flow = flow;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                today$delegate = FlowExtKt.collectAsStateWithLifecycle(flow, (LocalCalendarDate) obj2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 48, 14);
                invalid$iv = $composer2.changed(ChristmasGreetingHost$lambda$3(today$delegate));
                Object it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    year = ChristmasGreetingHost$lambda$3(today$delegate).getYear();
                    month = ChristmasGreetingHost$lambda$3(today$delegate).getMonth();
                    dayOfMonth = ChristmasGreetingHost$lambda$3(today$delegate).getDayOfMonth();
                    if (month == 12) {
                        z4 = 24 > dayOfMonth && dayOfMonth < 26;
                        if (z4) {
                            String str2 = year + "-christmas";
                            if (dayOfMonth == 24) {
                                str = "✦ NOCHEBUENA";
                            } else {
                                str = "✦ NAVIDAD";
                            }
                            christmasGreeting = new ChristmasGreeting(str2, str, "¡Feliz Navidad! Nació el Salvador", "«Que os ha nacido hoy, en la ciudad de David, un Salvador, que es CRISTO el Señor.»", "Lucas 2:11 (RVR1960)", "Desde KawaiiAnimes te deseamos una Navidad llena de paz, amor y la bendición de Dios junto a los tuyos.", ChristmasGreetingKind.CHRISTMAS);
                        } else if (month != 12) {
                            christmasGreeting = null;
                        } else {
                            christmasGreeting = null;
                        }
                    } else if (month != 12 && dayOfMonth == 31) {
                        christmasGreeting = new ChristmasGreeting(year + "-newyear", "✦ FIN DE AÑO", "Gracias a Dios por este año", "«Dad gracias en todo, porque esta es la voluntad de Dios para con vosotros en Cristo Jesús.»", "1 Tesalonicenses 5:18 (RVR1960)", "Gracias por acompañarnos en KawaiiAnimes. Que Dios guíe y bendiga cada paso tuyo en el año que comienza.", ChristmasGreetingKind.NEW_YEAR);
                    } else {
                        christmasGreeting = null;
                    }
                    Object value$iv3 = christmasGreeting;
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                greeting = (ChristmasGreeting) obj3;
                if (greeting == null) {
                    scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup3 != null) {
                        boolean z6 = enabled;
                        scopeUpdateScopeEndRestartGroup3.updateScope((v3, v4) -> {
                            return ChristmasGreetingHost$lambda$5(r1, r2, r3, v3, v4);
                        });
                        return;
                    }
                    return;
                }
                scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                Object it$iv$iv = $composer2.rememberedValue();
                if (!invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                    Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv);
                    obj4 = value$iv$iv;
                } else {
                    obj4 = it$iv$iv;
                }
                settingsRepository = (AppSettingsRepository) obj4;
                scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
                invalid$iv$iv2 = $composer2.changed((Object) null) | $composer2.changed(scope$iv2);
                Object it$iv$iv2 = $composer2.rememberedValue();
                if (!invalid$iv$iv2 || it$iv$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv$iv2 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv2);
                    obj5 = value$iv$iv2;
                } else {
                    obj5 = it$iv$iv2;
                }
                applicationScope = (ApplicationScope) obj5;
                invalid$iv2 = $composer2.changed(greeting.getStorageKey());
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv4);
                    obj6 = value$iv4;
                } else {
                    obj6 = it$iv4;
                }
                state = (MutableState) obj6;
                storageKey = greeting.getStorageKey();
                appSettingsRepository = settingsRepository;
                invalid$iv3 = $composer2.changedInstance(settingsRepository) | $composer2.changed(greeting) | $composer2.changed(state);
                Object it$iv5 = $composer2.rememberedValue();
                if (!invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = (Function2) new ChristmasGreetingDialogKt$ChristmasGreetingHost$2$1(settingsRepository, greeting, state, null);
                    storageKey = storageKey;
                    appSettingsRepository = appSettingsRepository;
                    $composer2.updateRememberedValue(value$iv5);
                    obj7 = value$iv5;
                } else {
                    obj7 = it$iv5;
                }
                EffectsKt.LaunchedEffect(storageKey, appSettingsRepository, (Function2) obj7, $composer2, 0);
                if (!((Boolean) state.getValue()).booleanValue()) {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        boolean z7 = enabled;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v3, v4) -> {
                            return ChristmasGreetingHost$lambda$10(r1, r2, r3, v3, v4);
                        });
                        return;
                    }
                    return;
                }
                christmasGreeting2 = greeting;
                invalid$iv4 = $composer2.changed(state) | $composer2.changedInstance(applicationScope) | $composer2.changedInstance(settingsRepository) | $composer2.changed(greeting);
                Object it$iv6 = $composer2.rememberedValue();
                if (!invalid$iv4 || it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = () -> {
                        return ChristmasGreetingHost$lambda$11$0(r0, r1, r2, r3);
                    };
                    christmasGreeting2 = christmasGreeting2;
                    $composer2.updateRememberedValue(value$iv6);
                    obj8 = value$iv6;
                } else {
                    obj8 = it$iv6;
                }
                ChristmasGreetingDialog(christmasGreeting2, (Function0) obj8, $composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z8 = enabled;
                scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                    return ChristmasGreetingHost$lambda$12(r1, r2, r3, v3, v4);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if (($dirty & 3) != 2) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 1) != 0) {
                enabled = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-393312517, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingHost (ChristmasGreetingDialog.kt:136)");
            }
            if (enabled) {
                $composer2.startReplaceGroup(-502341524);
                $composer2.endReplaceGroup();
                z3 = true;
            } else {
                $composer2.startReplaceGroup(-16204187);
                this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                if (((ChristmasEffects) $composer2.consume(this_$iv)).getDecorations()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                $composer2.endReplaceGroup();
                z3 = z2;
            }
            if (z3) {
                scopeUpdateScopeEndRestartGroup4 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup4 != null) {
                    boolean z9 = enabled;
                    scopeUpdateScopeEndRestartGroup4.updateScope((v3, v4) -> {
                        return ChristmasGreetingHost$lambda$0(r1, r2, r3, v3, v4);
                    });
                    return;
                }
                return;
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                AnonymousClass1 anonymousClass2 = AnonymousClass1.INSTANCE;
                Function0 function1 = ChristmasGreetingDialogKt::observeGreetingDate$lambda$0;
                Intrinsics.checkNotNullParameter(anonymousClass2, "readDate");
                Intrinsics.checkNotNullParameter(function1, "nowMillis");
                Object value$iv7 = FlowKt.distinctUntilChanged(FlowKt.flow(new AnonymousClass3(function1, anonymousClass2, null)));
                $composer2.updateRememberedValue(value$iv7);
                obj = value$iv7;
            } else {
                obj = it$iv;
            }
            flow = (Flow) obj;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SeasonalBranding_desktopKt.currentLocalCalendarDate();
                flow = flow;
                $composer2.updateRememberedValue(value$iv8);
                obj2 = value$iv8;
            } else {
                obj2 = it$iv2;
            }
            today$delegate = FlowExtKt.collectAsStateWithLifecycle(flow, (LocalCalendarDate) obj2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 48, 14);
            invalid$iv = $composer2.changed(ChristmasGreetingHost$lambda$3(today$delegate));
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv) {
                year = ChristmasGreetingHost$lambda$3(today$delegate).getYear();
                month = ChristmasGreetingHost$lambda$3(today$delegate).getMonth();
                dayOfMonth = ChristmasGreetingHost$lambda$3(today$delegate).getDayOfMonth();
                if (month == 12) {
                    if (24 > dayOfMonth) {
                        z4 = false;
                    }
                    if (z4) {
                        String str3 = year + "-christmas";
                        if (dayOfMonth == 24) {
                            str = "✦ NOCHEBUENA";
                        } else {
                            str = "✦ NAVIDAD";
                        }
                        christmasGreeting = new ChristmasGreeting(str3, str, "¡Feliz Navidad! Nació el Salvador", "«Que os ha nacido hoy, en la ciudad de David, un Salvador, que es CRISTO el Señor.»", "Lucas 2:11 (RVR1960)", "Desde KawaiiAnimes te deseamos una Navidad llena de paz, amor y la bendición de Dios junto a los tuyos.", ChristmasGreetingKind.CHRISTMAS);
                    } else if (month != 12) {
                        christmasGreeting = null;
                    } else {
                        christmasGreeting = null;
                    }
                } else if (month != 12) {
                    christmasGreeting = null;
                } else {
                    christmasGreeting = null;
                }
                Object value$iv9 = christmasGreeting;
                $composer2.updateRememberedValue(value$iv9);
                obj3 = value$iv9;
            } else {
                year = ChristmasGreetingHost$lambda$3(today$delegate).getYear();
                month = ChristmasGreetingHost$lambda$3(today$delegate).getMonth();
                dayOfMonth = ChristmasGreetingHost$lambda$3(today$delegate).getDayOfMonth();
                if (month == 12) {
                    if (24 > dayOfMonth) {
                        z4 = false;
                    }
                    if (z4) {
                        String str4 = year + "-christmas";
                        if (dayOfMonth == 24) {
                            str = "✦ NOCHEBUENA";
                        } else {
                            str = "✦ NAVIDAD";
                        }
                        christmasGreeting = new ChristmasGreeting(str4, str, "¡Feliz Navidad! Nació el Salvador", "«Que os ha nacido hoy, en la ciudad de David, un Salvador, que es CRISTO el Señor.»", "Lucas 2:11 (RVR1960)", "Desde KawaiiAnimes te deseamos una Navidad llena de paz, amor y la bendición de Dios junto a los tuyos.", ChristmasGreetingKind.CHRISTMAS);
                    } else if (month != 12) {
                        christmasGreeting = null;
                    } else {
                        christmasGreeting = null;
                    }
                } else if (month != 12) {
                    christmasGreeting = null;
                } else {
                    christmasGreeting = null;
                }
                Object value$iv10 = christmasGreeting;
                $composer2.updateRememberedValue(value$iv10);
                obj3 = value$iv10;
            }
            greeting = (ChristmasGreeting) obj3;
            if (greeting == null) {
                scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup3 != null) {
                    boolean z10 = enabled;
                    scopeUpdateScopeEndRestartGroup3.updateScope((v3, v4) -> {
                        return ChristmasGreetingHost$lambda$5(r1, r2, r3, v3, v4);
                    });
                    return;
                }
                return;
            }
            scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
            invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
            Object it$iv$iv3 = $composer2.rememberedValue();
            if (invalid$iv$iv) {
                Object value$iv$iv3 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv3);
                obj4 = value$iv$iv3;
            } else {
                Object value$iv$iv4 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(AppSettingsRepository.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv4);
                obj4 = value$iv$iv4;
            }
            settingsRepository = (AppSettingsRepository) obj4;
            scope$iv2 = KoinApplicationKt.currentKoinScope($composer2, 0);
            invalid$iv$iv2 = $composer2.changed((Object) null) | $composer2.changed(scope$iv2);
            Object it$iv$iv4 = $composer2.rememberedValue();
            if (invalid$iv$iv2) {
                Object value$iv$iv5 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv5);
                obj5 = value$iv$iv5;
            } else {
                Object value$iv$iv6 = Scope.get$default(scope$iv2, Reflection.getOrCreateKotlinClass(ApplicationScope.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                $composer2.updateRememberedValue(value$iv$iv6);
                obj5 = value$iv$iv6;
            }
            applicationScope = (ApplicationScope) obj5;
            invalid$iv2 = $composer2.changed(greeting.getStorageKey());
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv11 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv11);
                obj6 = value$iv11;
            } else {
                Object value$iv12 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv12);
                obj6 = value$iv12;
            }
            state = (MutableState) obj6;
            storageKey = greeting.getStorageKey();
            appSettingsRepository = settingsRepository;
            invalid$iv3 = $composer2.changedInstance(settingsRepository) | $composer2.changed(greeting) | $composer2.changed(state);
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv3) {
                Object value$iv13 = (Function2) new ChristmasGreetingDialogKt$ChristmasGreetingHost$2$1(settingsRepository, greeting, state, null);
                storageKey = storageKey;
                appSettingsRepository = appSettingsRepository;
                $composer2.updateRememberedValue(value$iv13);
                obj7 = value$iv13;
            } else {
                Object value$iv14 = (Function2) new ChristmasGreetingDialogKt$ChristmasGreetingHost$2$1(settingsRepository, greeting, state, null);
                storageKey = storageKey;
                appSettingsRepository = appSettingsRepository;
                $composer2.updateRememberedValue(value$iv14);
                obj7 = value$iv14;
            }
            EffectsKt.LaunchedEffect(storageKey, appSettingsRepository, (Function2) obj7, $composer2, 0);
            if (!((Boolean) state.getValue()).booleanValue()) {
                scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    boolean z11 = enabled;
                    scopeUpdateScopeEndRestartGroup2.updateScope((v3, v4) -> {
                        return ChristmasGreetingHost$lambda$10(r1, r2, r3, v3, v4);
                    });
                    return;
                }
                return;
            }
            christmasGreeting2 = greeting;
            invalid$iv4 = $composer2.changed(state) | $composer2.changedInstance(applicationScope) | $composer2.changedInstance(settingsRepository) | $composer2.changed(greeting);
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv4) {
                Object value$iv15 = () -> {
                    return ChristmasGreetingHost$lambda$11$0(r0, r1, r2, r3);
                };
                christmasGreeting2 = christmasGreeting2;
                $composer2.updateRememberedValue(value$iv15);
                obj8 = value$iv15;
            } else {
                Object value$iv16 = () -> {
                    return ChristmasGreetingHost$lambda$11$0(r0, r1, r2, r3);
                };
                christmasGreeting2 = christmasGreeting2;
                $composer2.updateRememberedValue(value$iv16);
                obj8 = value$iv16;
            }
            ChristmasGreetingDialog(christmasGreeting2, (Function0) obj8, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z12 = enabled;
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return ChristmasGreetingHost$lambda$12(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final LocalCalendarDate ChristmasGreetingHost$lambda$3(State<LocalCalendarDate> state) {
        return (LocalCalendarDate) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChristmasGreetingHost$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit ChristmasGreetingHost$lambda$11$0(ApplicationScope $applicationScope, MutableState $visible$delegate, AppSettingsRepository $settingsRepository, ChristmasGreeting $greeting) {
        ChristmasGreetingHost$lambda$8($visible$delegate, false);
        BuildersKt.launch$default($applicationScope, (CoroutineContext) null, (CoroutineStart) null, new ChristmasGreetingDialogKt$ChristmasGreetingHost$4$1$1($settingsRepository, $greeting, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2141103578, startOffset = 6595, endOffset = 6934)
    @Composable
    private static final void ChristmasGreetingDialog(ChristmasGreeting greeting, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(2141103578);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(greeting) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2141103578, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingDialog (ChristmasGreetingDialog.kt:171)");
            }
            Dialog_skikoKt.Dialog(function0, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(478111793, true, (v2, v3) -> {
                return ChristmasGreetingDialog$lambda$0(r4, r5, v2, v3);
            }, $composer2, 54), $composer2, 432 | (14 & ($dirty >> 3)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return ChristmasGreetingDialog$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 478111793, startOffset = 6816, endOffset = 6932)
    @Composable
    private static final Unit ChristmasGreetingDialog$lambda$0(ChristmasGreeting $greeting, Function0 $onDismiss, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(478111793, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingDialog.<anonymous> (ChristmasGreetingDialog.kt:176)");
            }
            ChristmasGreetingCard($greeting, $onDismiss, null, $composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x010e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0130  */
    /* JADX WARN: Code duplicated, block: B:48:0x0173  */
    /* JADX WARN: Code duplicated, block: B:49:0x0177  */
    /* JADX WARN: Code duplicated, block: B:54:0x0193  */
    /* JADX WARN: Code duplicated, block: B:59:0x0218  */
    /* JADX WARN: Code duplicated, block: B:62:0x0228  */
    /* JADX WARN: Code duplicated, block: B:65:0x023b A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1743374579, startOffset = 6957, endOffset = 8975)
    @Composable
    private static void ChristmasGreetingCard(ChristmasGreeting greeting, final Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        FocusRequester closeFocusRequester;
        String storageKey;
        Object it$iv2;
        Object obj2;
        Modifier modifierFillMaxWidth$default;
        boolean z2;
        boolean invalid$iv;
        Object obj3;
        Intrinsics.checkNotNullParameter(greeting, "greeting");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-1743374579);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(greeting) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1743374579, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingCard (ChristmasGreetingDialog.kt:188)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new FocusRequester();
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                closeFocusRequester = (FocusRequester) obj;
                storageKey = greeting.getStorageKey();
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (Function2) new ChristmasGreetingDialogKt$ChristmasGreetingCard$1$1(closeFocusRequester, null);
                    storageKey = storageKey;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                EffectsKt.LaunchedEffect(storageKey, (Function2) obj2, $composer2, 0);
                Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24.0f));
                modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(PaddingKt.padding-VpY3zN4(modifier, Dp.constructor-impl(20.0f), Dp.constructor-impl(16.0f)), 0.0f, Dp.constructor-impl(460.0f), 1, (Object) null), 0.0f, 1, (Object) null);
                if (($dirty & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2;
                Object it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingDialogKt$ChristmasGreetingCard$2$1
                        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                        private Boolean m900invokeZmokQxo(Object event) {
                            boolean z3;
                            Intrinsics.checkNotNullParameter(event, "event");
                            if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY()) && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getEscape-EK5gGoQ())) {
                                function0.invoke();
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            return Boolean.valueOf(z3);
                        }

                        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            boolean z3;
                            Object obj4 = ((KeyEvent) p1).unbox-impl();
                            Intrinsics.checkNotNullParameter(obj4, "event");
                            if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj4), KeyEventType.Companion.getKeyDown-CS__XNY()) && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(obj4), Key.Companion.getEscape-EK5gGoQ())) {
                                function0.invoke();
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            return Boolean.valueOf(z3);
                        }
                    };
                    modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                SurfaceKt.Surface-T9BRK9s(KeyInputModifierKt.onPreviewKeyEvent(modifierFillMaxWidth$default, (Function1) obj3), shape, DialogSurface, 0L, 0.0f, Dp.constructor-impl(24.0f), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(AccentGold, 0.32f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(1426587218, true, (v3, v4) -> {
                    return ChristmasGreetingCard$lambda$3(r9, r10, r11, v3, v4);
                }, $composer2, 54), $composer2, 14352768, 24);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return ChristmasGreetingCard$lambda$4(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1743374579, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingCard (ChristmasGreetingDialog.kt:188)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv4 = new FocusRequester();
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            } else {
                obj = it$iv;
            }
            closeFocusRequester = (FocusRequester) obj;
            storageKey = greeting.getStorageKey();
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv5 = (Function2) new ChristmasGreetingDialogKt$ChristmasGreetingCard$1$1(closeFocusRequester, null);
                storageKey = storageKey;
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                obj2 = it$iv2;
            }
            EffectsKt.LaunchedEffect(storageKey, (Function2) obj2, $composer2, 0);
            Shape shape2 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24.0f));
            modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.widthIn-VpY3zN4$default(PaddingKt.padding-VpY3zN4(modifier, Dp.constructor-impl(20.0f), Dp.constructor-impl(16.0f)), 0.0f, Dp.constructor-impl(460.0f), 1, (Object) null), 0.0f, 1, (Object) null);
            if (($dirty & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = z2;
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv6 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingDialogKt$ChristmasGreetingCard$2$1
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m900invokeZmokQxo(Object event) {
                        boolean z3;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY()) && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getEscape-EK5gGoQ())) {
                            function0.invoke();
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        return Boolean.valueOf(z3);
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        boolean z3;
                        Object obj4 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj4, "event");
                        if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj4), KeyEventType.Companion.getKeyDown-CS__XNY()) && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(obj4), Key.Companion.getEscape-EK5gGoQ())) {
                            function0.invoke();
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        return Boolean.valueOf(z3);
                    }
                };
                modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                $composer2.updateRememberedValue(value$iv6);
                obj3 = value$iv6;
            } else {
                Object value$iv7 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingDialogKt$ChristmasGreetingCard$2$1
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m900invokeZmokQxo(Object event) {
                        boolean z3;
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY()) && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(event), Key.Companion.getEscape-EK5gGoQ())) {
                            function0.invoke();
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        return Boolean.valueOf(z3);
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        boolean z3;
                        Object obj4 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj4, "event");
                        if (KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj4), KeyEventType.Companion.getKeyDown-CS__XNY()) && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(obj4), Key.Companion.getEscape-EK5gGoQ())) {
                            function0.invoke();
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        return Boolean.valueOf(z3);
                    }
                };
                modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                $composer2.updateRememberedValue(value$iv7);
                obj3 = value$iv7;
            }
            SurfaceKt.Surface-T9BRK9s(KeyInputModifierKt.onPreviewKeyEvent(modifierFillMaxWidth$default, (Function1) obj3), shape2, DialogSurface, 0L, 0.0f, Dp.constructor-impl(24.0f), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(AccentGold, 0.32f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(1426587218, true, (v3, v4) -> {
                return ChristmasGreetingCard$lambda$3(r9, r10, r11, v3, v4);
            }, $composer2, 54), $composer2, 14352768, 24);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return ChristmasGreetingCard$lambda$4(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1037294306, startOffset = 7999, endOffset = 8193)
    @Composable
    private static final Unit ChristmasGreetingCard$lambda$3$0$0(ChristmasGreeting $greeting, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1037294306, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingCard.<anonymous>.<anonymous>.<anonymous> (ChristmasGreetingDialog.kt:216)");
            }
            m898GreetingBodyziNgDLE($greeting, ComparisonsKt.minOf(Dp.box-impl(Dp.constructor-impl(($this$BoxWithConstraints.getMaxWidth-D9Ej5fM() / 1.7777778f) + 0.0f)), Dp.box-impl(Dp.constructor-impl(($this$BoxWithConstraints.getMaxHeight-D9Ej5fM() * 0.46f) + 0.0f))).unbox-impl(), $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1032423870, startOffset = 8997, endOffset = 12507)
    @Composable
    /* JADX INFO: renamed from: GreetingBody-ziNgDLE, reason: not valid java name */
    private static final void m898GreetingBodyziNgDLE(ChristmasGreeting greeting, float illustrationHeight, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        DrawableResource christmas_newyear_card;
        Composer $composer2 = $composer.startRestartGroup(-1032423870);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(greeting) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(illustrationHeight) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1032423870, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.branding.GreetingBody (ChristmasGreetingDialog.kt:245)");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[greeting.getKind().ordinal()]) {
                case 1:
                    christmas_newyear_card = Drawable0_commonMainKt.getChristmas_bethlehem_card(Res.drawable.INSTANCE);
                    break;
                case 2:
                    christmas_newyear_card = Drawable0_commonMainKt.getChristmas_newyear_card(Res.drawable.INSTANCE);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            DrawableResource cardRes = christmas_newyear_card;
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f));
            Modifier modifier$iv = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer2, 48);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Modifier modifier$iv2 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), illustrationHeight);
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            ImageKt.Image(ImageResourcesKt.painterResource(cardRes, $composer2, 0), (String) null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, $composer2, 25008 | Painter.$stable, 104);
            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(0.58f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(DialogSurface))}, 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 6);
            $composer2.endNode();
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(6.0f));
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv2, $composer2, 54);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(greeting.getBadge(), (Modifier) null, AccentGold, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1.8d), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), $composer2, 102236544, 0, 130746);
            TextKt.Text-Nvy7gAk(greeting.getTitle(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineSmall(), $composer2, 1573248, 0, 129978);
            CompositionLocal this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
            if (((ChristmasEffects) $composer2.consume(this_$iv)).getShowBibleVerses()) {
                $composer2.startReplaceGroup(-1484510040);
                Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), shape), VerseSurface, (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(AccentGold, 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shape), Dp.constructor-impl(16.0f), Dp.constructor-impl(14.0f));
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv3, $composer2, 54);
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(greeting.getVerse(), (Modifier) null, WarmCream, (TextAutoSize) null, 0L, FontStyle.box-impl(FontStyle.Companion.getItalic-_-LCdwA()), (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), TextUnitKt.getSp(22), 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 384, 48, 127962);
                TextKt.Text-Nvy7gAk(greeting.getVerseRef(), (Modifier) null, AccentGold, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), $composer2, 1573248, 0, 129978);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1483346796);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(greeting.getMessage(), (Modifier) null, SoftBody, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), TextUnitKt.getSp(20), 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 384, 48, 127994);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return GreetingBody_ziNgDLE$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1426587218, startOffset = 7899, endOffset = 8973)
    @Composable
    private static final Unit ChristmasGreetingCard$lambda$3(Function0 $onDismiss, FocusRequester $closeFocusRequester, ChristmasGreeting $greeting, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1426587218, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.branding.ChristmasGreetingCard.<anonymous> (ChristmasGreetingDialog.kt:214)");
            }
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(ColumnScopeInstance.INSTANCE.weight(Modifier.Companion, 1.0f, false), 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1037294306, true, (v1, v2, v3) -> {
                return ChristmasGreetingCard$lambda$3$0$0(r5, v1, v2, v3);
            }, $composer, 54), $composer, 3072, 6);
            Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f), Dp.constructor-impl(16.0f), Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f)), Dp.constructor-impl(46.0f)), $closeFocusRequester);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f));
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(AccentGold, ColorKt.Color(4279899143L), 0L, 0L, $composer, 24630, 12);
            ComposableSingletons$ChristmasGreetingDialogKt composableSingletons$ChristmasGreetingDialogKt = ComposableSingletons$ChristmasGreetingDialogKt.INSTANCE;
            ButtonKt.Button($onDismiss, modifierFocusRequester, false, shape, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ChristmasGreetingDialogKt.lambda$298774072, $composer, 805306368, 484);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
