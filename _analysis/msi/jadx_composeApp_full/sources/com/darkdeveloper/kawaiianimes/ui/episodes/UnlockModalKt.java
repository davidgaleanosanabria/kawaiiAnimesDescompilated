package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.StarsKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopShapes;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UnlockModal.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/UnlockModalKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000e0\u0016H\u0001b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010\u0018\u001a\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\u001a\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0014H\u0002\u001a'\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0014H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010!\u001a\u001f\u0010\"\u001a\u00020\u000eH\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010#\u001aU\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u00102\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0)H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010*\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007\"\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+²\u0006\n\u0010,\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2 = {"Gold", "Landroidx/compose/ui/graphics/Color;", "J", "Danger", "GoldText", "PanelWidth", "Landroidx/compose/ui/unit/Dp;", "F", "ButtonShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "EarnSteps", "", "", "UnlockModal", "", "visible", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;", "focused", "", "onAction", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/episodes/UnlockAction;", "(ZLcom/darkdeveloper/kawaiianimes/ui/episodes/LanguageSelectionViewModel$LanguageUiState;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "subject", "detail", "points", "PointsChip", "(ILandroidx/compose/runtime/Composer;I)V", "EarnGuide", "(Landroidx/compose/runtime/Composer;I)V", "UnlockButton", "action", "primary", "loading", "onClick", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/episodes/UnlockAction;IZZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "ring"})
@SourceDebugExtension({"SMAP\nUnlockModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnlockModal.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/UnlockModalKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,171:1\n1047#2,6:172\n1047#2,6:294\n1047#2,6:338\n1047#2,6:445\n142#3:178\n142#3:179\n142#3:180\n142#3:214\n142#3:248\n142#3:293\n142#3:300\n142#3:301\n142#3:330\n142#3:336\n142#3:337\n142#3:344\n142#3:345\n142#3:374\n142#3:406\n142#3:411\n142#3:460\n142#3:461\n87#4:181\n85#4,8:182\n94#4:292\n87#4,6:346\n87#4:412\n85#4,8:413\n94#4:455\n94#4:459\n81#5,6:190\n88#5,6:205\n81#5,6:226\n88#5,6:241\n81#5,6:258\n88#5,6:273\n96#5:282\n96#5:286\n96#5:291\n81#5,6:308\n88#5,6:323\n96#5:333\n81#5,6:352\n88#5,6:367\n81#5,6:384\n88#5,6:399\n96#5:409\n81#5,6:421\n88#5,6:436\n96#5:454\n96#5:458\n402#6,9:196\n411#6:211\n402#6,9:232\n411#6:247\n402#6,9:264\n411#6,3:279\n412#6,2:284\n412#6,2:289\n402#6,9:314\n411#6:329\n412#6,2:331\n402#6,9:358\n411#6:373\n402#6,9:390\n411#6:405\n412#6,2:407\n402#6,9:427\n411#6:442\n412#6,2:452\n412#6,2:456\n2208#7,2:212\n2210#7:288\n2208#7,2:443\n2210#7:451\n99#8:215\n95#8,10:216\n106#8:287\n99#8,6:302\n106#8:334\n70#9:249\n68#9,8:250\n77#9:283\n70#9:375\n68#9,8:376\n77#9:410\n85#10:335\n*S KotlinDebug\n*F\n+ 1 UnlockModal.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/UnlockModalKt\n*L\n62#1:172,6\n162#1:294,6\n72#1:338,6\n96#1:445,6\n123#1:178\n130#1:179\n131#1:180\n135#1:214\n136#1:248\n161#1:293\n163#1:300\n164#1:301\n167#1:330\n68#1:336\n71#1:337\n73#1:344\n75#1:345\n77#1:374\n78#1:406\n94#1:411\n46#1:460\n47#1:461\n129#1:181\n129#1:182,8\n129#1:292\n65#1:346,6\n94#1:412\n94#1:413,8\n94#1:455\n65#1:459\n129#1:190,6\n129#1:205,6\n135#1:226,6\n135#1:241,6\n136#1:258,6\n136#1:273,6\n136#1:282\n135#1:286\n129#1:291\n156#1:308,6\n156#1:323,6\n156#1:333\n65#1:352,6\n65#1:367,6\n77#1:384,6\n77#1:399,6\n77#1:409\n94#1:421,6\n94#1:436,6\n94#1:454\n65#1:458\n129#1:196,9\n129#1:211\n135#1:232,9\n135#1:247\n136#1:264,9\n136#1:279,3\n135#1:284,2\n129#1:289,2\n156#1:314,9\n156#1:329\n156#1:331,2\n65#1:358,9\n65#1:373\n77#1:390,9\n77#1:405\n77#1:407,2\n94#1:427,9\n94#1:442\n94#1:452,2\n65#1:456,2\n134#1:212,2\n134#1:288\n95#1:443,2\n95#1:451\n135#1:215\n135#1:216,10\n135#1:287\n156#1:302,6\n156#1:334\n136#1:249\n136#1:250,8\n136#1:283\n77#1:375\n77#1:376,8\n77#1:410\n148#1:335\n*E\n"})
public final class UnlockModalKt {
    private static final long Gold = ColorKt.Color(4294951175L);
    private static final long Danger = ColorKt.Color(4293874512L);
    private static final long GoldText = ColorKt.Color(4279898624L);
    private static final float PanelWidth = Dp.constructor-impl(460.0f);
    private static final RoundedCornerShape ButtonShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f));
    private static final List<String> EarnSteps = CollectionsKt.listOf(new String[]{"Abre Kawaii Animes en tu móvil Android", "Mira un anuncio con recompensa y suma 1 punto", "Vuelve aquí: el saldo se sincroniza con tu cuenta"});

    /* JADX INFO: compiled from: UnlockModal.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/UnlockModalKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UnlockAction.values().length];
            try {
                iArr[UnlockAction.SpendPoint.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UnlockAction.OpenPoints.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UnlockAction.Dismiss.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Unit UnlockModal$lambda$2(boolean $visible, LanguageSelectionViewModel.LanguageUiState $state, int $focused, Function1 $onAction, int $$changed, Composer $composer, int $force) {
        UnlockModal($visible, $state, $focused, $onAction, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PointsChip$lambda$0(int $points, int $$changed, Composer $composer, int $force) {
        PointsChip($points, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit EarnGuide$lambda$1(int $$changed, Composer $composer, int $force) {
        EarnGuide($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit UnlockButton$lambda$3(UnlockAction $action, int $points, boolean $primary, boolean $focused, boolean $loading, Function0 $onClick, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        UnlockButton($action, $points, $primary, $focused, $loading, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 147703425, startOffset = 2338, endOffset = 4724)
    @Composable
    public static final void UnlockModal(boolean visible, LanguageSelectionViewModel.LanguageUiState state, int focused, Function1<? super UnlockAction, Unit> function1, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(function1, "onAction");
        Composer $composer2 = $composer.startRestartGroup(147703425);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(visible) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(focused) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(147703425, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.UnlockModal (UnlockModal.kt:60)");
            }
            boolean z = visible;
            boolean invalid$iv = ($dirty & 7168) == 2048;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object it$iv2 = () -> {
                    return UnlockModal$lambda$0$0(r0);
                };
                z = z;
                $composer2.updateRememberedValue(it$iv2);
                obj = it$iv2;
            } else {
                obj = it$iv;
            }
            DesktopScreenModalKt.ModalScrim(z, (Function0) obj, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), ComposableLambdaKt.rememberComposableLambda(-1960972950, true, (v3, v4) -> {
                return UnlockModal$lambda$1(r5, r6, r7, v3, v4);
            }, $composer2, 54), $composer2, 3456 | (14 & $dirty), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return UnlockModal$lambda$2(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final Unit UnlockModal$lambda$0$0(Function1 $onAction) {
        $onAction.invoke(UnlockAction.Dismiss);
        return Unit.INSTANCE;
    }

    private static final Unit UnlockModal$lambda$1$1$0() {
        return Unit.INSTANCE;
    }

    private static final Unit UnlockModal$lambda$1$2$1$0$0$0(Function1 $onAction, UnlockAction $action) {
        $onAction.invoke($action);
        return Unit.INSTANCE;
    }

    private static final String subject(LanguageSelectionViewModel.LanguageUiState state) {
        String animeName = state.getAnimeName();
        if (animeName == null) {
            animeName = "";
        }
        String name = animeName;
        return StringsKt.isBlank(animeName) ? "Episodio " + state.getEpisodeNumber() : "Episodio " + state.getEpisodeNumber() + " · " + name;
    }

    private static final String detail(int points) {
        if (points > 0) {
            UnlockLogic unlockLogic = UnlockLogic.INSTANCE;
            String str = UnlockLogic.remaining(points) == 1 ? "quedará" : "quedarán";
            UnlockLogic unlockLogic2 = UnlockLogic.INSTANCE;
            return "Gasta 1 punto para verlo ahora. Te " + str + " " + UnlockLogic.remaining(points) + ".";
        }
        return "Desbloquear un capítulo cuesta 1 punto y todavía no tienes ninguno.";
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1386127519, startOffset = 5293, endOffset = 5670)
    @Composable
    private static final void PointsChip(int points, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1386127519);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(points) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1386127519, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.PointsChip (UnlockModal.kt:115)");
            }
            long color = points > 0 ? Gold : Danger;
            UnlockLogic unlockLogic = UnlockLogic.INSTANCE;
            TextKt.Text-Nvy7gAk("Tienes " + UnlockLogic.pointsLabel(points), PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(color, 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(14.0f), Dp.constructor-impl(6.0f)), color, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597440, 0, 262056);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return PointsChip$lambda$0(r1, r2, v2, v3);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -703475697, startOffset = 5692, endOffset = 6692)
    @Composable
    private static final void EarnGuide(Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-703475697);
        if (!$composer2.shouldExecute($changed != 0, $changed & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-703475697, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.EarnGuide (UnlockModal.kt:127)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f))), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.05f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(16.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
            TextKt.Text-Nvy7gAk("Cómo conseguir puntos", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            $composer2.startReplaceGroup(-167867905);
            Iterable $this$forEachIndexed$iv = EarnSteps;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index = index$iv;
                index$iv++;
                if (index < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String step = (String) item$iv;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv2 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Gold, 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(String.valueOf(index + 1), (Modifier) null, Gold, (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
                $composer2.endNode();
                TextKt.Text-Nvy7gAk(step, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 0, 262122);
                $composer2.endNode();
            }
            $composer2.endReplaceGroup();
            TextKt.Text-Nvy7gAk("O con Premium no hay anuncios ni bloqueos.", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v1, v2) -> {
                return EarnGuide$lambda$1(r1, v1, v2);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 2105706718, startOffset = 6714, endOffset = 8210)
    @Composable
    private static final void UnlockButton(UnlockAction action, int points, boolean primary, boolean focused, boolean loading, Function0<Unit> function0, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        String str;
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(2105706718);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(action.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(points) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(primary) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(focused) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(loading) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        if ($composer2.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2105706718, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.UnlockButton (UnlockModal.kt:146)");
            }
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU(), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "unlockRing", (Function1) null, $composer2, 432, 8);
            boolean spending = action == UnlockAction.SpendPoint && loading;
            switch (WhenMappings.$EnumSwitchMapping$0[action.ordinal()]) {
                case 1:
                    str = "Usar 1 punto";
                    break;
                case 2:
                    str = points <= 0 ? "Ver cómo ganar puntos" : "Cómo gano más puntos";
                    break;
                case 3:
                    str = points <= 0 ? "Cerrar" : "Cancelar";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            String label = str;
            long contentColor = primary ? GoldText : Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), ButtonShape), primary ? Gold : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), action == UnlockAction.Dismiss ? 0.06f : 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), ((Color) ring$delegate.getValue()).unbox-impl(), ButtonShape);
            boolean z = !spending;
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, z, (String) null, (Role) null, function0, 24, (Object) null), 0.0f, Dp.constructor-impl(13.0f), 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(10.0f), Alignment.Companion.getCenterHorizontally());
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            if (spending) {
                $composer2.startReplaceGroup(-1915278554);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), contentColor, Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer2, 390, 56);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(756003072);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(label, (Modifier) null, contentColor, (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440, 24576, 245674);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return UnlockButton$lambda$3(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1960972950, startOffset = 2609, endOffset = 4722)
    @Composable
    private static final Unit UnlockModal$lambda$1(LanguageSelectionViewModel.LanguageUiState $state, int $focused, Function1 $onAction, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        String str;
        String str2;
        Object obj3;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1960972950, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.UnlockModal.<anonymous> (UnlockModal.kt:62)");
            }
            int points = $state.getPointKawaii();
            UnlockLogic unlockLogic = UnlockLogic.INSTANCE;
            Iterable iterableActions = UnlockLogic.actions(points);
            Modifier modifier = SizeKt.width-3ABfNKs(Modifier.Companion, PanelWidth);
            float f = Dp.constructor-impl(36.0f);
            DesktopShapes desktopShapes = DesktopShapes.INSTANCE;
            Modifier modifier2 = ShadowKt.shadow-s4CzXII$default(modifier, f, DesktopShapes.getModal(), false, Color.Companion.getBlack-0d7_KjU(), Gold, 4, (Object) null);
            DesktopShapes desktopShapes2 = DesktopShapes.INSTANCE;
            Modifier modifierBackground$default = BackgroundKt.background$default(ClipKt.clip(modifier2, DesktopShapes.getModal()), Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4280557330L)), Color.box-impl(ColorKt.Color(4279308568L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            float f2 = Dp.constructor-impl(1.0f);
            long j = Color.copy-wmQWz5c$default(Gold, 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            DesktopShapes desktopShapes3 = DesktopShapes.INSTANCE;
            Modifier modifier3 = BorderKt.border-xT4_qwU(modifierBackground$default, f2, j, DesktopShapes.getModal());
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                modifier3 = modifier3;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj;
            Indication indication = null;
            boolean z = false;
            String str3 = null;
            Role role = null;
            Object it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Modifier modifier4 = modifier3;
                Object value$iv2 = UnlockModalKt::UnlockModal$lambda$1$1$0;
                modifier3 = modifier4;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z = false;
                str3 = null;
                role = null;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-O2vRcR0$default(modifier3, mutableInteractionSource, indication, z, str3, role, (Function0) obj2, 28, (Object) null), Dp.constructor-impl(28.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 54);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(64.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Gold, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(StarsKt.getStars(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), Gold, $composer, 3504, 0);
            $composer.endNode();
            TextKt.Text-Nvy7gAk("Capítulo bloqueado", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(21), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1597830, 0, 261034);
            String animeName = $state.getAnimeName();
            if (animeName == null) {
                animeName = "";
            }
            String str4 = animeName;
            if (StringsKt.isBlank(animeName)) {
                str = "Episodio " + $state.getEpisodeNumber();
            } else {
                str = "Episodio " + $state.getEpisodeNumber() + " · " + str4;
            }
            TextKt.Text-Nvy7gAk(str, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer, 1597872, 24960, 240552);
            PointsChip(points, $composer, 0);
            if (points > 0) {
                UnlockLogic unlockLogic2 = UnlockLogic.INSTANCE;
                String str5 = UnlockLogic.remaining(points) == 1 ? "quedará" : "quedarán";
                UnlockLogic unlockLogic3 = UnlockLogic.INSTANCE;
                str2 = "Gasta 1 punto para verlo ahora. Te " + str5 + " " + UnlockLogic.remaining(points) + ".";
            } else {
                str2 = "Desbloquear un capítulo cuesta 1 punto y todavía no tienes ninguno.";
            }
            TextKt.Text-Nvy7gAk(str2, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.62f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 261098);
            if (points == 0) {
                $composer.startReplaceGroup(329537803);
                EarnGuide($composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1625747874);
                $composer.endReplaceGroup();
            }
            Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(6.0f), 0.0f, 0.0f, 13, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, 6);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv3);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            $composer.startReplaceGroup(-325017630);
            Iterable $this$forEachIndexed$iv = iterableActions;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index = index$iv;
                index$iv++;
                if (index < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                UnlockAction action = (UnlockAction) item$iv;
                UnlockAction unlockAction = action;
                int i = points;
                boolean z2 = index == 0;
                boolean z3 = index == $focused;
                boolean zIsSpendingPoint = $state.isSpendingPoint();
                boolean invalid$iv = $composer.changed($onAction) | $composer.changed(action.ordinal());
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = () -> {
                        return UnlockModal$lambda$1$2$1$0$0$0(r0, r1);
                    };
                    unlockAction = unlockAction;
                    i = i;
                    z2 = z2;
                    z3 = z3;
                    zIsSpendingPoint = zIsSpendingPoint;
                    $composer.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                UnlockButton(unlockAction, i, z2, z3, zIsSpendingPoint, (Function0) obj3, $composer, 0);
            }
            $composer.endReplaceGroup();
            $composer.endNode();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
