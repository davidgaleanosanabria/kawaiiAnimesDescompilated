package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.BookmarkKt;
import androidx.compose.material.icons.filled.FavoriteKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.WatchLaterKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: UserListButtons.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/components/UserListButtonsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0081\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012¢\u0006\u0002\u0010\u000e\u001aO\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"UserListButtons", "", "isFavorite", "", "isWatching", "isView", "isWatchLater", "onToggleFavorite", "Lkotlin/Function0;", "onToggleWatching", "onToggleView", "onToggleWatchLater", "modifier", "Landroidx/compose/ui/Modifier;", "(ZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "UserListButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "isActive", "activeColor", "Landroidx/compose/ui/graphics/Color;", "onClick", "UserListButton-ww6aTOc", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZJLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nUserListButtons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserListButtons.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/UserListButtonsKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,118:1\n99#2:119\n97#2,8:120\n106#2:153\n81#3,6:128\n88#3,6:143\n96#3:152\n81#3,6:165\n88#3,6:180\n96#3:191\n402#4,9:134\n411#4,3:149\n402#4,9:171\n411#4:186\n412#4,2:189\n87#5:154\n83#5,10:155\n94#5:192\n142#6:187\n142#6:188\n142#6:193\n*S KotlinDebug\n*F\n+ 1 UserListButtons.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/UserListButtonsKt\n*L\n49#1:119\n49#1:120,8\n49#1:153\n49#1:128,6\n49#1:143,6\n49#1:152\n92#1:165,6\n92#1:180,6\n92#1:191\n49#1:134,9\n49#1:149,3\n92#1:171,9\n92#1:186\n92#1:189,2\n92#1:154\n92#1:155,10\n92#1:192\n99#1:187\n107#1:188\n104#1:193\n*E\n"})
public final class UserListButtonsKt {
    private static final Unit UserListButton_ww6aTOc$lambda$1(ImageVector $icon, String $label, boolean $isActive, long $activeColor, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        m783UserListButtonww6aTOc($icon, $label, $isActive, $activeColor, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:71:0x016e  */
    /* JADX WARN: Code duplicated, block: B:74:0x017b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0184  */
    /* JADX WARN: Code duplicated, block: B:79:0x0192  */
    /* JADX WARN: Code duplicated, block: B:82:0x021e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0232  */
    /* JADX WARN: Code duplicated, block: B:86:0x023e  */
    /* JADX WARN: Code duplicated, block: B:90:0x035f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0371  */
    /* JADX WARN: Code duplicated, block: B:96:0x038f A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1579035045, startOffset = 1587, endOffset = 2907)
    @Composable
    private static void UserListButtons(boolean isFavorite, boolean isWatching, boolean isView, boolean isWatchLater, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function0<Unit> function3, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(function0, "onToggleFavorite");
        Intrinsics.checkNotNullParameter(function1, "onToggleWatching");
        Intrinsics.checkNotNullParameter(function2, "onToggleView");
        Intrinsics.checkNotNullParameter(function3, "onToggleWatchLater");
        Composer $composer2 = $composer.startRestartGroup(-1579035045);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(isFavorite) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isWatching) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(isView) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(isWatchLater) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 8388608 : 4194304;
        }
        if ((i & 256) == 0) {
            if (($changed & 100663296) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 67108864 : 33554432;
            }
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 256) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1579035045, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.UserListButtons (UserListButtons.kt:47)");
                }
                Modifier modifier$iv = modifier;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceEvenly();
                int $changed$iv = 48 | (14 & ($dirty >> 24));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                m783UserListButtonww6aTOc(FavoriteKt.getFavorite(Icons.INSTANCE.getDefault()), "Favorito", isFavorite, ColorKt.Color(4293212469L), function0, $composer2, 3120 | (896 & ($dirty << 6)) | (57344 & $dirty));
                m783UserListButtonww6aTOc(VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), "Viendo", isWatching, ColorKt.Color(4283215696L), function1, $composer2, 3120 | (896 & ($dirty << 3)) | (57344 & ($dirty >> 3)));
                m783UserListButtonww6aTOc(BookmarkKt.getBookmark(Icons.INSTANCE.getDefault()), "Terminado", isView, ColorKt.Color(4294951175L), function2, $composer2, 3120 | (896 & $dirty) | (57344 & ($dirty >> 6)));
                m783UserListButtonww6aTOc(WatchLaterKt.getWatchLater(Icons.INSTANCE.getDefault()), "Ver Después", isWatchLater, ColorKt.Color(4278238420L), function3, $composer2, 3120 | (896 & ($dirty >> 3)) | (57344 & ($dirty >> 9)));
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return UserListButtons$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i2 = $dirty;
        i3 = 100663296;
        $dirty = i2 | i3;
        if (($dirty & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 256) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1579035045, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.UserListButtons (UserListButtons.kt:47)");
            }
            Modifier modifier$iv2 = modifier;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceEvenly();
            int $changed$iv2 = 48 | (14 & ($dirty >> 24));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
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
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            m783UserListButtonww6aTOc(FavoriteKt.getFavorite(Icons.INSTANCE.getDefault()), "Favorito", isFavorite, ColorKt.Color(4293212469L), function0, $composer2, 3120 | (896 & ($dirty << 6)) | (57344 & $dirty));
            m783UserListButtonww6aTOc(VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), "Viendo", isWatching, ColorKt.Color(4283215696L), function1, $composer2, 3120 | (896 & ($dirty << 3)) | (57344 & ($dirty >> 3)));
            m783UserListButtonww6aTOc(BookmarkKt.getBookmark(Icons.INSTANCE.getDefault()), "Terminado", isView, ColorKt.Color(4294951175L), function2, $composer2, 3120 | (896 & $dirty) | (57344 & ($dirty >> 6)));
            m783UserListButtonww6aTOc(WatchLaterKt.getWatchLater(Icons.INSTANCE.getDefault()), "Ver Después", isWatchLater, ColorKt.Color(4278238420L), function3, $composer2, 3120 | (896 & ($dirty >> 3)) | (57344 & ($dirty >> 9)));
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                return UserListButtons$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1354086179, startOffset = 2929, endOffset = 4033)
    @Composable
    /* JADX INFO: renamed from: UserListButton-ww6aTOc, reason: not valid java name */
    private static final void m783UserListButtonww6aTOc(ImageVector icon, String label, boolean isActive, long activeColor, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1354086179);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(isActive) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(activeColor) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (!$composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1354086179, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.UserListButton (UserListButtons.kt:90)");
            }
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Modifier modifier$iv = Modifier.Companion;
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
            IconButtonKt.IconButton(function0, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), false, IconButtonDefaults.INSTANCE.iconButtonColors-ro_MJ88(isActive ? activeColor : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), isActive ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, $composer2, 24576, 12), (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(1670902199, true, (v2, v3) -> {
                return UserListButton_ww6aTOc$lambda$0$0(r8, r9, v2, v3);
            }, $composer2, 54), $composer2, 1572912 | (14 & ($dirty >> 12)), 52);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(label, (Modifier) null, isActive ? activeColor : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, isActive ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & ($dirty >> 3)), 24960, 241578);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return UserListButton_ww6aTOc$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1670902199, startOffset = 3501, endOffset = 3673)
    @Composable
    private static final Unit UserListButton_ww6aTOc$lambda$0$0(ImageVector $icon, String $label, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1670902199, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.UserListButton.<anonymous>.<anonymous> (UserListButtons.kt:100)");
            }
            IconKt.Icon-ww6aTOc($icon, $label, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), 0L, $composer, 384, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0197  */
    /* JADX WARN: Code duplicated, block: B:71:0x019b  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:82:0x024b  */
    /* JADX WARN: Code duplicated, block: B:85:0x025f  */
    /* JADX WARN: Code duplicated, block: B:86:0x026b  */
    /* JADX WARN: Code duplicated, block: B:90:0x038c  */
    /* JADX WARN: Code duplicated, block: B:93:0x039e  */
    private static final Unit UserListButtons$lambda$1(boolean $isFavorite, boolean $isWatching, boolean $isView, boolean $isWatchLater, Function0 $onToggleFavorite, Function0 $onToggleWatching, Function0 $onToggleView, Function0 $onToggleWatchLater, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 constructor;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Modifier modifier = $modifier;
        Intrinsics.checkNotNullParameter($onToggleFavorite, "onToggleFavorite");
        Intrinsics.checkNotNullParameter($onToggleWatching, "onToggleWatching");
        Intrinsics.checkNotNullParameter($onToggleView, "onToggleView");
        Intrinsics.checkNotNullParameter($onToggleWatchLater, "onToggleWatchLater");
        Composer composerStartRestartGroup = $composer.startRestartGroup(-1579035045);
        int i3 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i3 |= composerStartRestartGroup.changed($isFavorite) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i3 |= composerStartRestartGroup.changed($isWatching) ? 32 : 16;
        }
        if ((iUpdateChangedFlags & 384) == 0) {
            i3 |= composerStartRestartGroup.changed($isView) ? 256 : 128;
        }
        if ((iUpdateChangedFlags & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed($isWatchLater) ? 2048 : 1024;
        }
        if ((iUpdateChangedFlags & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onToggleFavorite) ? 16384 : 8192;
        }
        if ((iUpdateChangedFlags & 196608) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onToggleWatching) ? 131072 : 65536;
        }
        if ((iUpdateChangedFlags & 1572864) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onToggleView) ? 1048576 : 524288;
        }
        if ((iUpdateChangedFlags & User32.WS_CAPTION) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onToggleWatchLater) ? 8388608 : 4194304;
        }
        if (($$default & 256) == 0) {
            if ((iUpdateChangedFlags & 100663296) == 0) {
                i = i3;
                i2 = composerStartRestartGroup.changed(modifier) ? 67108864 : 33554432;
            }
            if ((i3 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (($$default & 256) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1579035045, i3, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.UserListButtons (UserListButtons.kt:47)");
                }
                int i4 = 48 | (14 & (i3 >> 24));
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getSpaceEvenly(), Alignment.Companion.getTop(), composerStartRestartGroup, (14 & (i4 >> 3)) | (112 & (i4 >> 3)));
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
                constructor = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope = RowScopeInstance.INSTANCE;
                m783UserListButtonww6aTOc(FavoriteKt.getFavorite(Icons.INSTANCE.getDefault()), "Favorito", $isFavorite, ColorKt.Color(4293212469L), $onToggleFavorite, composerStartRestartGroup, 3120 | (896 & (i3 << 6)) | (57344 & i3));
                m783UserListButtonww6aTOc(VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), "Viendo", $isWatching, ColorKt.Color(4283215696L), $onToggleWatching, composerStartRestartGroup, 3120 | (896 & (i3 << 3)) | (57344 & (i3 >> 3)));
                m783UserListButtonww6aTOc(BookmarkKt.getBookmark(Icons.INSTANCE.getDefault()), "Terminado", $isView, ColorKt.Color(4294951175L), $onToggleView, composerStartRestartGroup, 3120 | (896 & i3) | (57344 & (i3 >> 6)));
                m783UserListButtonww6aTOc(WatchLaterKt.getWatchLater(Icons.INSTANCE.getDefault()), "Ver Después", $isWatchLater, ColorKt.Color(4278238420L), $onToggleWatchLater, composerStartRestartGroup, 3120 | (896 & (i3 >> 3)) | (57344 & (i3 >> 9)));
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return UserListButtons$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
            return Unit.INSTANCE;
        }
        i = i3;
        i2 = 100663296;
        i3 = i | i2;
        if ((i3 & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (($$default & 256) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1579035045, i3, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.UserListButtons (UserListButtons.kt:47)");
            }
            int i5 = 48 | (14 & (i3 >> 24));
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getSpaceEvenly(), Alignment.Companion.getTop(), composerStartRestartGroup, (14 & (i5 >> 3)) | (112 & (i5 >> 3)));
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            constructor = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer2, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            m783UserListButtonww6aTOc(FavoriteKt.getFavorite(Icons.INSTANCE.getDefault()), "Favorito", $isFavorite, ColorKt.Color(4293212469L), $onToggleFavorite, composerStartRestartGroup, 3120 | (896 & (i3 << 6)) | (57344 & i3));
            m783UserListButtonww6aTOc(VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), "Viendo", $isWatching, ColorKt.Color(4283215696L), $onToggleWatching, composerStartRestartGroup, 3120 | (896 & (i3 << 3)) | (57344 & (i3 >> 3)));
            m783UserListButtonww6aTOc(BookmarkKt.getBookmark(Icons.INSTANCE.getDefault()), "Terminado", $isView, ColorKt.Color(4294951175L), $onToggleView, composerStartRestartGroup, 3120 | (896 & i3) | (57344 & (i3 >> 6)));
            m783UserListButtonww6aTOc(WatchLaterKt.getWatchLater(Icons.INSTANCE.getDefault()), "Ver Después", $isWatchLater, ColorKt.Color(4278238420L), $onToggleWatchLater, composerStartRestartGroup, 3120 | (896 & (i3 >> 3)) | (57344 & (i3 >> 9)));
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                return UserListButtons$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
            });
        }
        return Unit.INSTANCE;
    }
}
