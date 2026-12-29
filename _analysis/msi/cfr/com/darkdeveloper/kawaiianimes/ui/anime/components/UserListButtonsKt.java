/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.BookmarkKt
 *  androidx.compose.material.icons.filled.FavoriteKt
 *  androidx.compose.material.icons.filled.VisibilityKt
 *  androidx.compose.material.icons.filled.WatchLaterKt
 *  androidx.compose.material3.IconButtonColors
 *  androidx.compose.material3.IconButtonDefaults
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.IconKt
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
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.BookmarkKt;
import androidx.compose.material.icons.filled.FavoriteKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.WatchLaterKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0081\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u00a2\u0006\u0002\u0010\u000e\u001aO\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u00a2\u0006\u0004\b\u001c\u0010\u001d\u00a8\u0006\u001e"}, d2={"UserListButtons", "", "isFavorite", "", "isWatching", "isView", "isWatchLater", "onToggleFavorite", "Lkotlin/Function0;", "onToggleWatching", "onToggleView", "onToggleWatchLater", "modifier", "Landroidx/compose/ui/Modifier;", "(ZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "UserListButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "isActive", "activeColor", "Landroidx/compose/ui/graphics/Color;", "onClick", "UserListButton-ww6aTOc", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZJLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nUserListButtons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserListButtons.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/UserListButtonsKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,118:1\n99#2:119\n97#2,8:120\n106#2:153\n81#3,6:128\n88#3,6:143\n96#3:152\n81#3,6:165\n88#3,6:180\n96#3:191\n402#4,9:134\n411#4,3:149\n402#4,9:171\n411#4:186\n412#4,2:189\n87#5:154\n83#5,10:155\n94#5:192\n142#6:187\n142#6:188\n142#6:193\n*S KotlinDebug\n*F\n+ 1 UserListButtons.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/UserListButtonsKt\n*L\n49#1:119\n49#1:120,8\n49#1:153\n49#1:128,6\n49#1:143,6\n49#1:152\n92#1:165,6\n92#1:180,6\n92#1:191\n49#1:134,9\n49#1:149,3\n92#1:171,9\n92#1:186\n92#1:189,2\n92#1:154\n92#1:155,10\n92#1:192\n99#1:187\n107#1:188\n104#1:193\n*E\n"})
public final class UserListButtonsKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1579035045, startOffset=1587, endOffset=2907)
    private static void UserListButtons(boolean isFavorite2, boolean isWatching2, boolean isView2, boolean isWatchLater2, Function0<Unit> onToggleFavorite, Function0<Unit> onToggleWatching, Function0<Unit> onToggleView, Function0<Unit> onToggleWatchLater, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block23: {
            int n2;
            int n3;
            block22: {
                block21: {
                    Intrinsics.checkNotNullParameter(onToggleFavorite, (String)"onToggleFavorite");
                    Intrinsics.checkNotNullParameter(onToggleWatching, (String)"onToggleWatching");
                    Intrinsics.checkNotNullParameter(onToggleView, (String)"onToggleView");
                    Intrinsics.checkNotNullParameter(onToggleWatchLater, (String)"onToggleWatchLater");
                    $composer = $composer.startRestartGroup(-1579035045);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(isFavorite2) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(isWatching2) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(isView2) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed(isWatchLater2) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changedInstance(onToggleFavorite) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changedInstance(onToggleWatching) ? 131072 : 65536;
                    }
                    if (($changed & 0x180000) == 0) {
                        $dirty |= $composer.changedInstance(onToggleView) ? 0x100000 : 524288;
                    }
                    if (($changed & 0xC00000) == 0) {
                        $dirty |= $composer.changedInstance(onToggleWatchLater) ? 0x800000 : 0x400000;
                    }
                    if ((n & 0x100) == 0) break block21;
                    n3 = $dirty;
                    n2 = 0x6000000;
                    break block22;
                }
                if (($changed & 0x6000000) != 0) break block23;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 0x4000000 : 0x2000000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x2492493) != 0x2492492, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer$iv;
            void horizontalArrangement$iv;
            if ((n & 0x100) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1579035045, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.UserListButtons (UserListButtons.kt:47)");
            }
            Modifier modifier2 = modifier;
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceEvenly();
            Composer composer = $composer;
            int $changed$iv = 0x30 | 0xE & $dirty >> 24;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)(0xE & $changed$iv >> 3 | 0x70 & $changed$iv >> 3));
            void $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv = $composer$iv$iv;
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
            void $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            UserListButtonsKt.UserListButton-ww6aTOc(FavoriteKt.getFavorite((Icons.Filled)Icons.INSTANCE.getDefault()), "Favorito", isFavorite2, ColorKt.Color((long)4293212469L), onToggleFavorite, (Composer)$composer2, 0xC30 | 0x380 & $dirty << 6 | 0xE000 & $dirty);
            UserListButtonsKt.UserListButton-ww6aTOc(VisibilityKt.getVisibility((Icons.Filled)Icons.INSTANCE.getDefault()), "Viendo", isWatching2, ColorKt.Color((long)4283215696L), onToggleWatching, (Composer)$composer2, 0xC30 | 0x380 & $dirty << 3 | 0xE000 & $dirty >> 3);
            UserListButtonsKt.UserListButton-ww6aTOc(BookmarkKt.getBookmark((Icons.Filled)Icons.INSTANCE.getDefault()), "Terminado", isView2, ColorKt.Color((long)4294951175L), onToggleView, (Composer)$composer2, 0xC30 | 0x380 & $dirty | 0xE000 & $dirty >> 6);
            UserListButtonsKt.UserListButton-ww6aTOc(WatchLaterKt.getWatchLater((Icons.Filled)Icons.INSTANCE.getDefault()), "Ver Despu\u00e9s", isWatchLater2, ColorKt.Color((long)4278238420L), onToggleWatchLater, (Composer)$composer2, 0xC30 | 0x380 & $dirty >> 3 | 0xE000 & $dirty >> 9);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> UserListButtonsKt.UserListButtons$lambda$1(bl, (boolean)var1_1, (boolean)var2_2, (boolean)var3_3, onToggleFavorite, onToggleWatching, onToggleView, onToggleWatchLater, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1354086179, startOffset=2929, endOffset=4033)
    private static final void UserListButton-ww6aTOc(ImageVector icon, String label, boolean isActive, long activeColor, Function0<Unit> onClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(1354086179);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)icon) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)label) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(isActive) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(activeColor) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1354086179, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.UserListButton (UserListButtons.kt:90)");
            }
            Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Arrangement.Vertical vertical = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)48);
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
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            vertical = IconButtonDefaults.INSTANCE.iconButtonColors-ro_MJ88(isActive ? activeColor : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), isActive ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), 0L, 0L, (Composer)$composer2, 24576, 12);
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)48.0f));
            IconButtonKt.IconButton(onClick, (Modifier)modifier, (boolean)false, (IconButtonColors)vertical, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1670902199, (boolean)true, (arg_0, arg_1) -> UserListButtonsKt.UserListButton_ww6aTOc$lambda$0$0(icon, label, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x180030 | 0xE & $dirty >> 12), (int)52);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer2, (int)6);
            long l = isActive ? activeColor : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)11);
            vertical = isActive ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal();
            int n = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)label, null, (long)l, null, (long)l2, null, (FontWeight)vertical, null, (long)0L, null, null, (long)0L, (int)n, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x6000 | 0xE & $dirty >> 3), (int)24960, (int)241578);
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
            ImageVector imageVector;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> UserListButtonsKt.UserListButton_ww6aTOc$lambda$1(imageVector, (String)var1_1, (boolean)var2_2, (long)var3_3, onClick, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit UserListButtons$lambda$1(boolean $isFavorite, boolean $isWatching, boolean $isView, boolean $isWatchLater, Function0 $onToggleFavorite, Function0 $onToggleWatching, Function0 $onToggleView, Function0 $onToggleWatchLater, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        block23: {
            void var3_3;
            void var2_2;
            void var1_1;
            int n;
            boolean bl;
            Function0 function0;
            Function0 function02;
            Function0 function03;
            Function0 function04;
            Modifier modifier;
            Composer composer;
            int n2;
            int n3;
            block22: {
                int n4;
                int n5;
                block21: {
                    block20: {
                        n3 = $$default;
                        n2 = RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1));
                        composer = $composer;
                        modifier = $modifier;
                        function04 = $onToggleWatchLater;
                        function03 = $onToggleView;
                        function02 = $onToggleWatching;
                        function0 = $onToggleFavorite;
                        bl = $isFavorite;
                        Intrinsics.checkNotNullParameter((Object)function0, (String)"onToggleFavorite");
                        Intrinsics.checkNotNullParameter((Object)function02, (String)"onToggleWatching");
                        Intrinsics.checkNotNullParameter((Object)function03, (String)"onToggleView");
                        Intrinsics.checkNotNullParameter((Object)function04, (String)"onToggleWatchLater");
                        composer = composer.startRestartGroup(-1579035045);
                        n = n2;
                        if ((n2 & 6) == 0) {
                            n |= composer.changed(bl) ? 4 : 2;
                        }
                        if ((n2 & 0x30) == 0) {
                            n |= composer.changed((boolean)var1_1) ? 32 : 16;
                        }
                        if ((n2 & 0x180) == 0) {
                            n |= composer.changed((boolean)var2_2) ? 256 : 128;
                        }
                        if ((n2 & 0xC00) == 0) {
                            n |= composer.changed((boolean)var3_3) ? 2048 : 1024;
                        }
                        if ((n2 & 0x6000) == 0) {
                            n |= composer.changedInstance((Object)function0) ? 16384 : 8192;
                        }
                        if ((n2 & 0x30000) == 0) {
                            n |= composer.changedInstance((Object)function02) ? 131072 : 65536;
                        }
                        if ((n2 & 0x180000) == 0) {
                            n |= composer.changedInstance((Object)function03) ? 0x100000 : 524288;
                        }
                        if ((n2 & 0xC00000) == 0) {
                            n |= composer.changedInstance((Object)function04) ? 0x800000 : 0x400000;
                        }
                        if ((n3 & 0x100) == 0) break block20;
                        n5 = n;
                        n4 = 0x6000000;
                        break block21;
                    }
                    if ((n2 & 0x6000000) != 0) break block22;
                    n5 = n;
                    n4 = composer.changed((Object)modifier) ? 0x4000000 : 0x2000000;
                }
                n = n5 | n4;
            }
            if (composer.shouldExecute((n & 0x2492493) != 0x2492492, n & 1)) {
                if ((n3 & 0x100) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)-1579035045, (int)n, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.UserListButtons (UserListButtons.kt:47)");
                }
                Modifier modifier2 = modifier;
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceEvenly();
                Composer composer2 = composer;
                int n6 = 0x30 | 0xE & n >> 24;
                Alignment.Vertical vertical = Alignment.Companion.getTop();
                horizontal = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)vertical, (Composer)composer2, (int)(0xE & n6 >> 3 | 0x70 & n6 >> 3));
                vertical = composer2;
                int n7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)vertical, (int)0));
                CompositionLocalMap compositionLocalMap = vertical.getCurrentCompositionLocalMap();
                modifier2 = ComposedModifierKt.materializeModifier((Composer)vertical, (Modifier)modifier2);
                Function0 function05 = ComposeUiNode.Companion.getConstructor();
                if (!(vertical.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                vertical.startReusableNode();
                if (vertical.getInserting()) {
                    vertical.createNode(function05);
                } else {
                    vertical.useNode();
                }
                function05 = Updater.constructor-impl((Composer)vertical);
                Updater.set-impl((Composer)function05, (Object)horizontal, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function05, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function05, (Object)n7, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function05, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function05, (Object)modifier2, (Function2)ComposeUiNode.Companion.getSetModifier());
                modifier2 = vertical;
                RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
                UserListButtonsKt.UserListButton-ww6aTOc(FavoriteKt.getFavorite((Icons.Filled)Icons.INSTANCE.getDefault()), "Favorito", bl, ColorKt.Color((long)4293212469L), (Function0<Unit>)function0, (Composer)modifier2, 0xC30 | 0x380 & n << 6 | 0xE000 & n);
                UserListButtonsKt.UserListButton-ww6aTOc(VisibilityKt.getVisibility((Icons.Filled)Icons.INSTANCE.getDefault()), "Viendo", (boolean)var1_1, ColorKt.Color((long)4283215696L), (Function0<Unit>)function02, (Composer)modifier2, 0xC30 | 0x380 & n << 3 | 0xE000 & n >> 3);
                UserListButtonsKt.UserListButton-ww6aTOc(BookmarkKt.getBookmark((Icons.Filled)Icons.INSTANCE.getDefault()), "Terminado", (boolean)var2_2, ColorKt.Color((long)4294951175L), (Function0<Unit>)function03, (Composer)modifier2, 0xC30 | 0x380 & n | 0xE000 & n >> 6);
                UserListButtonsKt.UserListButton-ww6aTOc(WatchLaterKt.getWatchLater((Icons.Filled)Icons.INSTANCE.getDefault()), "Ver Despu\u00e9s", (boolean)var3_3, ColorKt.Color((long)4278238420L), (Function0<Unit>)function04, (Composer)modifier2, 0xC30 | 0x380 & n >> 3 | 0xE000 & n >> 9);
                vertical.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block23;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> UserListButtonsKt.UserListButtons$lambda$1(bl, (boolean)var1_1, (boolean)var2_2, (boolean)var3_3, function0, function02, function03, function04, modifier, n2, n3, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1670902199, startOffset=3501, endOffset=3673)
    private static final Unit UserListButton_ww6aTOc$lambda$0$0(ImageVector $icon, String $label, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var1_1;
            ImageVector imageVector;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)1670902199, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.UserListButton.<anonymous>.<anonymous> (UserListButtons.kt:100)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)var1_1, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f)), (long)0L, (Composer)$composer, (int)384, (int)8);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var2_2;
            var2_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit UserListButton_ww6aTOc$lambda$1(ImageVector $icon, String $label, boolean $isActive, long $activeColor, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        UserListButtonsKt.UserListButton-ww6aTOc($icon, (String)var1_1, (boolean)var2_2, (long)var3_3, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }
}

