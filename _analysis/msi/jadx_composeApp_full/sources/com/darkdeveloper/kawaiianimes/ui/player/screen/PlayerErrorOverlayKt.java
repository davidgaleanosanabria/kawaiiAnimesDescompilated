package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.LockKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.data.remote.api.TechnicalErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.player.error.PlayerError;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PlayerErrorOverlay.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerErrorOverlayKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a[\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tH\u0007b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0002\u0010\n\u001a\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0011H\u0000¨\u0006\u0012"}, d2 = {"PlayerErrorOverlay", "", "error", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "onRetry", "Lkotlin/Function0;", "onDismiss", "onNavigateBack", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "playbackFailureTitle", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$PlaybackFailed;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nPlayerErrorOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerErrorOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerErrorOverlayKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,146:1\n70#2:147\n68#2,8:148\n77#2:183\n81#3,6:156\n88#3,6:171\n96#3:182\n81#3,6:191\n88#3,6:206\n81#3,6:227\n88#3,6:242\n96#3:251\n96#3:255\n402#4,9:162\n411#4:177\n412#4,2:180\n402#4,9:197\n411#4:212\n402#4,9:233\n411#4,3:248\n412#4,2:253\n142#5:178\n142#5:179\n142#5:184\n142#5:214\n142#5:215\n87#6,6:185\n94#6:256\n85#7:213\n99#8:216\n95#8,10:217\n106#8:252\n*S KotlinDebug\n*F\n+ 1 PlayerErrorOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerErrorOverlayKt\n*L\n49#1:147\n49#1:148,8\n49#1:183\n49#1:156,6\n49#1:171,6\n49#1:182\n64#1:191,6\n64#1:206,6\n112#1:227,6\n112#1:242,6\n112#1:251\n64#1:255\n49#1:162,9\n49#1:177\n49#1:180,2\n64#1:197,9\n64#1:212\n112#1:233,9\n112#1:248,3\n64#1:253,2\n58#1:178\n59#1:179\n67#1:184\n110#1:214\n113#1:215\n64#1:185,6\n64#1:256\n77#1:213\n112#1:216\n112#1:217,10\n112#1:252\n*E\n"})
public final class PlayerErrorOverlayKt {
    private static final Unit PlayerErrorOverlay$lambda$1(PlayerError $error, Function0 $onRetry, Function0 $onDismiss, Function0 $onNavigateBack, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        PlayerErrorOverlay($error, $onRetry, $onDismiss, $onNavigateBack, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x017f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0193  */
    /* JADX WARN: Code duplicated, block: B:54:0x019f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0269  */
    /* JADX WARN: Code duplicated, block: B:61:0x027b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0291 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -214386671, startOffset = 1855, endOffset = 6060)
    @Composable
    public static final void PlayerErrorOverlay(PlayerError error, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(function0, "onRetry");
        Intrinsics.checkNotNullParameter(function1, "onDismiss");
        Intrinsics.checkNotNullParameter(function2, "onNavigateBack");
        Composer $composer2 = $composer.startRestartGroup(-214386671);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(error) : $composer2.changedInstance(error) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 16384 : 8192;
            }
            if (($dirty & 9235) != 9234) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-214386671, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerErrorOverlay (PlayerErrorOverlay.kt:47)");
                }
                Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                CardKt.Card(PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth(Modifier.Companion, Dimens.INSTANCE.overlayCardWidthFraction($composer2, 6)), Dp.constructor-impl(16.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(ColorKt.Color(4280163870L), 0L, 0L, 0L, $composer2, 24582, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(395203849, true, (v3, v4, v5) -> {
                    return PlayerErrorOverlay$lambda$0$0(r7, r8, r9, v3, v4, v5);
                }, $composer2, 54), $composer2, 196608, 24);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return PlayerErrorOverlay$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if (($dirty & 9235) != 9234) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 16) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-214386671, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerErrorOverlay (PlayerErrorOverlay.kt:47)");
            }
            Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            CardKt.Card(PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth(Modifier.Companion, Dimens.INSTANCE.overlayCardWidthFraction($composer2, 6)), Dp.constructor-impl(16.0f)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(ColorKt.Color(4280163870L), 0L, 0L, 0L, $composer2, 24582, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(395203849, true, (v3, v4, v5) -> {
                return PlayerErrorOverlay$lambda$0$0(r7, r8, r9, v3, v4, v5);
            }, $composer2, 54), $composer2, 196608, 24);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return PlayerErrorOverlay$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static String playbackFailureTitle(PlayerError.PlaybackFailed error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.getCode() != -8) {
            return "Error de reproducción";
        }
        return StringsKt.contains(error.getMessage(), "contexto gráfico", true) ? "Error gráfico" : "Error de decodificación";
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 395203849, startOffset = 2515, endOffset = 6052)
    @Composable
    private static final Unit PlayerErrorOverlay$lambda$0$0(PlayerError $error, Function0 $onNavigateBack, Function0 $onRetry, ColumnScope $this$Card, Composer $composer, int $changed) {
        String str;
        String strSanitizePlaybackErrorMessage;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(395203849, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerErrorOverlay.<anonymous>.<anonymous> (PlayerErrorOverlay.kt:63)");
            }
            Modifier modifier$iv = KeyboardScrollKt.verticalScrollWithKeyboard(PaddingKt.padding-3ABfNKs(Modifier.Companion, Dimens.INSTANCE.m1889overlayPaddingchRvn1I($composer, 6)), false, null, false, $composer, 0, 7);
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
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
            if (Intrinsics.areEqual($error, PlayerError.OfflineVipRequired.INSTANCE)) {
                $composer.startReplaceGroup(73104007);
                IconKt.Icon-ww6aTOc(LockKt.getLock(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dimens.INSTANCE.m1887overlayIconSizechRvn1I($composer, 6)), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU(), $composer, 48, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(73417076);
                StateMascotKt.m928StateMascot6a0pyJM(StateMascotPose.Error, null, Dp.constructor-impl((Dimens.INSTANCE.m1887overlayIconSizechRvn1I($composer, 6) * 2.0f) + 0.0f), $composer, 6, 2);
                $composer.endReplaceGroup();
            }
            if ($error instanceof PlayerError.AllServersFailed) {
                str = "Sin servidores disponibles";
            } else if ($error instanceof PlayerError.NoInternet) {
                str = "Sin conexión a internet";
            } else if ($error instanceof PlayerError.PlaybackFailed) {
                PlayerError.PlaybackFailed playbackFailed = (PlayerError.PlaybackFailed) $error;
                Intrinsics.checkNotNullParameter(playbackFailed, "error");
                if (playbackFailed.getCode() != -8) {
                    str = "Error de reproducción";
                } else {
                    str = StringsKt.contains(playbackFailed.getMessage(), "contexto gráfico", true) ? "Error gráfico" : "Error de decodificación";
                }
            } else {
                str = Intrinsics.areEqual($error, PlayerError.OfflineVipRequired.INSTANCE) ? "Descarga disponible para VIP" : "Error";
            }
            TextKt.Text-Nvy7gAk(str, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, Dimens.INSTANCE.m1882dialogTitleSize5XXgJZs($composer, 6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 432, 0, 261096);
            if ($error instanceof PlayerError.AllServersFailed) {
                strSanitizePlaybackErrorMessage = TechnicalErrorPolicyKt.sanitizePlaybackErrorMessage(((PlayerError.AllServersFailed) $error).getLastErrorMessage());
            } else if ($error instanceof PlayerError.NoInternet) {
                strSanitizePlaybackErrorMessage = "Verifica tu conexión e intenta nuevamente";
            } else if ($error instanceof PlayerError.PlaybackFailed) {
                strSanitizePlaybackErrorMessage = TechnicalErrorPolicyKt.sanitizePlaybackErrorMessage(((PlayerError.PlaybackFailed) $error).getMessage());
            } else {
                strSanitizePlaybackErrorMessage = Intrinsics.areEqual($error, PlayerError.OfflineVipRequired.INSTANCE) ? "Tu cuenta necesita VIP para reproducir episodios descargados." : "Intenta nuevamente";
            }
            TextKt.Text-Nvy7gAk(strSanitizePlaybackErrorMessage, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, Dimens.INSTANCE.m1888overlayDescSize5XXgJZs($composer, 6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 432, 0, 261096);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 54);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposableSingletons$PlayerErrorOverlayKt composableSingletons$PlayerErrorOverlayKt = ComposableSingletons$PlayerErrorOverlayKt.INSTANCE;
            ButtonKt.TextButton($onNavigateBack, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PlayerErrorOverlayKt.lambda$693288160, $composer, 805306368, 510);
            if (!Intrinsics.areEqual($error, PlayerError.OfflineVipRequired.INSTANCE)) {
                $composer.startReplaceGroup(-824443611);
                ComposableSingletons$PlayerErrorOverlayKt composableSingletons$PlayerErrorOverlayKt2 = ComposableSingletons$PlayerErrorOverlayKt.INSTANCE;
                ButtonKt.Button($onRetry, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$PlayerErrorOverlayKt.f74lambda$1678059922, $composer, 805306368, 510);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(212576543);
                $composer.endReplaceGroup();
            }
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
