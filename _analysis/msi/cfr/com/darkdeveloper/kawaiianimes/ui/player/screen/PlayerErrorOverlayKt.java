/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.LockKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.CardColors
 *  androidx.compose.material3.CardDefaults
 *  androidx.compose.material3.CardKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.foundation.BackgroundKt;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.LockKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.data.remote.api.TechnicalErrorPolicyKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.player.error.PlayerError;
import com.darkdeveloper.kawaiianimes.ui.player.screen.ComposableSingletons$PlayerErrorOverlayKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a[\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tH\u0007b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u00a2\u0006\u0002\u0010\n\u001a\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0011H\u0000\u00a8\u0006\u0012"}, d2={"PlayerErrorOverlay", "", "error", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;", "onRetry", "Lkotlin/Function0;", "onDismiss", "onNavigateBack", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "playbackFailureTitle", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/error/PlayerError$PlaybackFailed;", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nPlayerErrorOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerErrorOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerErrorOverlayKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,146:1\n70#2:147\n68#2,8:148\n77#2:183\n81#3,6:156\n88#3,6:171\n96#3:182\n81#3,6:191\n88#3,6:206\n81#3,6:227\n88#3,6:242\n96#3:251\n96#3:255\n402#4,9:162\n411#4:177\n412#4,2:180\n402#4,9:197\n411#4:212\n402#4,9:233\n411#4,3:248\n412#4,2:253\n142#5:178\n142#5:179\n142#5:184\n142#5:214\n142#5:215\n87#6,6:185\n94#6:256\n85#7:213\n99#8:216\n95#8,10:217\n106#8:252\n*S KotlinDebug\n*F\n+ 1 PlayerErrorOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerErrorOverlayKt\n*L\n49#1:147\n49#1:148,8\n49#1:183\n49#1:156,6\n49#1:171,6\n49#1:182\n64#1:191,6\n64#1:206,6\n112#1:227,6\n112#1:242,6\n112#1:251\n64#1:255\n49#1:162,9\n49#1:177\n49#1:180,2\n64#1:197,9\n64#1:212\n112#1:233,9\n112#1:248,3\n64#1:253,2\n58#1:178\n59#1:179\n67#1:184\n110#1:214\n113#1:215\n64#1:185,6\n64#1:256\n77#1:213\n112#1:216\n112#1:217,10\n112#1:252\n*E\n"})
public final class PlayerErrorOverlayKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-214386671, startOffset=1855, endOffset=6060)
    public static final void PlayerErrorOverlay(PlayerError error, Function0<Unit> onRetry, Function0<Unit> onDismiss, Function0<Unit> onNavigateBack, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty2;
        block18: {
            int n2;
            int n3;
            block17: {
                block16: {
                    Intrinsics.checkNotNullParameter((Object)error, (String)"error");
                    Intrinsics.checkNotNullParameter(onRetry, (String)"onRetry");
                    Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
                    Intrinsics.checkNotNullParameter(onNavigateBack, (String)"onNavigateBack");
                    $composer = $composer.startRestartGroup(-214386671);
                    $dirty2 = $changed;
                    if (($changed & 6) == 0) {
                        $dirty2 |= (($changed & 8) == 0 ? $composer.changed((Object)error) : $composer.changedInstance((Object)error)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty2 |= $composer.changedInstance(onRetry) ? 32 : 16;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty2 |= $composer.changedInstance(onNavigateBack) ? 2048 : 1024;
                    }
                    if ((n & 0x10) == 0) break block16;
                    n3 = $dirty2;
                    n2 = 24576;
                    break block17;
                }
                if (($changed & 0x6000) != 0) break block18;
                n3 = $dirty2;
                n2 = $composer.changed((Object)modifier) ? 16384 : 8192;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x2413) != 9234, $dirty2 & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            if ((n & 0x10) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-214386671, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerErrorOverlay (PlayerErrorOverlay.kt:47)");
            }
            Modifier $dirty2 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Alignment alignment = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            CardKt.Card((Modifier)PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxWidth((Modifier)((Modifier)Modifier.Companion), (float)Dimens.INSTANCE.overlayCardWidthFraction((Composer)$composer2, 6)), (float)Dp.constructor-impl((float)16.0f)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f))), (CardColors)CardDefaults.INSTANCE.cardColors-ro_MJ88(ColorKt.Color((long)0xFF1E1E1EL), 0L, 0L, 0L, (Composer)$composer2, 24582, 14), null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)395203849, (boolean)true, (arg_0, arg_1, arg_2) -> PlayerErrorOverlayKt.PlayerErrorOverlay$lambda$0$0(error, onNavigateBack, onRetry, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)196608, (int)24);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            PlayerError playerError;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PlayerErrorOverlayKt.PlayerErrorOverlay$lambda$1(playerError, (Function0)var1_1, (Function0)var2_2, (Function0)var3_3, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static String playbackFailureTitle(PlayerError.PlaybackFailed error) {
        PlayerError.PlaybackFailed playbackFailed;
        Intrinsics.checkNotNullParameter((Object)error, (String)"error");
        if (error.getCode() != -8) {
            return "Error de reproducci\u00f3n";
        }
        if (StringsKt.contains((CharSequence)playbackFailed.getMessage(), (CharSequence)"contexto gr\u00e1fico", (boolean)true)) {
            return "Error gr\u00e1fico";
        }
        return "Error de decodificaci\u00f3n";
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=395203849, startOffset=2515, endOffset=6052)
    private static final Unit PlayerErrorOverlay$lambda$0$0(PlayerError $error, Function0 $onNavigateBack, Function0 $onRetry, ColumnScope $this$Card, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$Card, (String)"$this$Card");
        if ($composer.shouldExecute(($changed2 & 0x11) != 16, $changed2 & 1)) {
            void var3_3;
            PlayerError playerError;
            void $composer2;
            void var1_1;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            MeasurePolicy horizontalArrangement$iv;
            MeasurePolicy measurePolicy$iv;
            Object measurePolicy$iv$iv222;
            String string2;
            void $composer3;
            void measurePolicy$iv$iv222;
            void modifier$iv$iv2;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)395203849, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerErrorOverlay.<anonymous>.<anonymous> (PlayerErrorOverlay.kt:63)");
            }
            $this$Card = KeyboardScrollKt.verticalScrollWithKeyboard(PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dimens.INSTANCE.overlayPadding-chRvn1I($composer, 6)), false, null, false, $composer, 0, 7);
            Alignment.Horizontal $changed2 = Alignment.Companion.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            horizontalOrVertical = (Arrangement.Vertical)horizontalOrVertical;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv322 = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv222, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv322, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            if (Intrinsics.areEqual((Object)$error, (Object)PlayerError.OfflineVipRequired.INSTANCE)) {
                $composer3.startReplaceGroup(73104007);
                IconKt.Icon-ww6aTOc((ImageVector)LockKt.getLock((Icons.Rounded)Icons.Rounded.INSTANCE), null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dimens.INSTANCE.overlayIconSize-chRvn1I((Composer)$composer3, 6)), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer3, 6).getError-0d7_KjU(), (Composer)$composer3, (int)48, (int)0);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(73417076);
                float measurePolicy$iv$iv222 = Dimens.INSTANCE.overlayIconSize-chRvn1I((Composer)$composer3, 6);
                StateMascotKt.StateMascot-6a0pyJM(StateMascotPose.Error, null, Dp.constructor-impl((float)(measurePolicy$iv$iv222 * 2.0f + 0.0f)), (Composer)$composer3, 6, 2);
                $composer3.endReplaceGroup();
            }
            PlayerError compositeKeyHash$iv$iv22 = $error;
            if (compositeKeyHash$iv$iv22 instanceof PlayerError.AllServersFailed) {
                string2 = "Sin servidores disponibles";
            } else if (compositeKeyHash$iv$iv22 instanceof PlayerError.NoInternet) {
                string2 = "Sin conexi\u00f3n a internet";
            } else if (compositeKeyHash$iv$iv22 instanceof PlayerError.PlaybackFailed) {
                measurePolicy$iv$iv222 = (PlayerError.PlaybackFailed)$error;
                Intrinsics.checkNotNullParameter((Object)measurePolicy$iv$iv222, (String)"error");
                string2 = ((PlayerError.PlaybackFailed)measurePolicy$iv$iv222).getCode() != -8 ? "Error de reproducci\u00f3n" : (StringsKt.contains((CharSequence)((PlayerError.PlaybackFailed)measurePolicy$iv$iv222).getMessage(), (CharSequence)"contexto gr\u00e1fico", (boolean)true) ? "Error gr\u00e1fico" : "Error de decodificaci\u00f3n");
            } else {
                string2 = Intrinsics.areEqual((Object)compositeKeyHash$iv$iv22, (Object)PlayerError.OfflineVipRequired.INSTANCE) ? "Descarga disponible para VIP" : "Error";
            }
            measurePolicy$iv$iv222 = string2;
            compositeKeyHash$iv$iv22 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            long l = Dimens.INSTANCE.dialogTitleSize-5XXgJZs((Composer)$composer3, 6);
            long l2 = Color.Companion.getWhite-0d7_KjU();
            int localMap$iv$iv322 = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)measurePolicy$iv$iv222, (Modifier)compositeKeyHash$iv$iv22, (long)l2, null, (long)l, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)localMap$iv$iv322), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)432, (int)0, (int)261096);
            compositeKeyHash$iv$iv22 = $error;
            measurePolicy$iv$iv222 = compositeKeyHash$iv$iv22 instanceof PlayerError.AllServersFailed ? TechnicalErrorPolicyKt.sanitizePlaybackErrorMessage(((PlayerError.AllServersFailed)$error).getLastErrorMessage()) : (compositeKeyHash$iv$iv22 instanceof PlayerError.NoInternet ? "Verifica tu conexi\u00f3n e intenta nuevamente" : (compositeKeyHash$iv$iv22 instanceof PlayerError.PlaybackFailed ? TechnicalErrorPolicyKt.sanitizePlaybackErrorMessage(((PlayerError.PlaybackFailed)$error).getMessage()) : (Intrinsics.areEqual((Object)compositeKeyHash$iv$iv22, (Object)PlayerError.OfflineVipRequired.INSTANCE) ? "Tu cuenta necesita VIP para reproducir episodios descargados." : "Intenta nuevamente")));
            compositeKeyHash$iv$iv22 = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            l = Dimens.INSTANCE.overlayDescSize-5XXgJZs((Composer)$composer3, 6);
            l2 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            localMap$iv$iv322 = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)measurePolicy$iv$iv222, (Modifier)compositeKeyHash$iv$iv22, (long)l2, null, (long)l, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)localMap$iv$iv322), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)432, (int)0, (int)261096);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer3, (int)6);
            compositeKeyHash$iv$iv22 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Alignment.Vertical localMap$iv$iv322 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            horizontalArrangement$iv = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv2, (int)54);
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            ButtonKt.TextButton((Function0)var1_1, null, (boolean)false, null, null, null, null, null, null, ComposableSingletons$PlayerErrorOverlayKt.INSTANCE.getLambda$693288160$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)0x30000000, (int)510);
            if (!Intrinsics.areEqual((Object)playerError, (Object)PlayerError.OfflineVipRequired.INSTANCE)) {
                void var2_2;
                $composer2.startReplaceGroup(-824443611);
                ButtonKt.Button((Function0)var2_2, null, (boolean)false, null, null, null, null, null, null, ComposableSingletons$PlayerErrorOverlayKt.INSTANCE.getLambda$-1678059922$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)0x30000000, (int)510);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(212576543);
                $composer2.endReplaceGroup();
            }
            var3_3.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var4_4;
            var4_4.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayerErrorOverlay$lambda$1(PlayerError $error, Function0 $onRetry, Function0 $onDismiss, Function0 $onNavigateBack, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PlayerErrorOverlayKt.PlayerErrorOverlay($error, (Function0<Unit>)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

