package com.darkdeveloper.kawaiianimes.ui.downloads;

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
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CheckCircleKt;
import androidx.compose.material.icons.rounded.DownloadKt;
import androidx.compose.material.icons.rounded.ErrorOutlineKt;
import androidx.compose.material.icons.rounded.HourglassTopKt;
import androidx.compose.material.icons.rounded.PauseCircleKt;
import androidx.compose.material.icons.rounded.ViewListKt;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DownloadsFilterBar.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsFilterBarKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ai\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0001j\u0002`\u00052\n\u0010\u0006\u001a\u00060\u0001j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0016\u0010\u000b\u001a\u0012\u0012\b\u0012\u00060\u0001j\u0002`\u0005\u0012\u0004\u0012\u00020\u00030\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0001b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\u0002\u0010\u000f\u001aQ\u0010\u0014\u001a\u00020\u00032\n\u0010\u0015\u001a\u00060\u0001j\u0002`\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u001aH\u0003b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\u0002\u0010\u001b\u001a\u0014\u0010\u001c\u001a\u00020\u001d2\n\u0010\u0015\u001a\u00060\u0001j\u0002`\u0005H\u0002\u001a\u0019\u0010\u001e\u001a\u00020\u001f2\n\u0010\u0015\u001a\u00060\u0001j\u0002`\u0005H\u0002¢\u0006\u0002\u0010 *\f\b\u0002\u0010\u0000\"\u00020\u00012\u00020\u0001¨\u0006!²\u0006\n\u0010\"\u001a\u00020\u001fX\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020\u001fX\u008a\u0084\u0002"}, d2 = {"Filter", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;", "DownloadsFilterBar", "", "selected", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/Filter;", "cursor", "summary", "Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;", "keyboardFocused", "", "onSelect", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsSummary;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "FilterSegment", "filter", "count", "", "focused", "onClick", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;IZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "filterIcon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "filterColor", "Landroidx/compose/ui/graphics/Color;", "(Lcom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsViewModel$DownloadFilter;)J", "KawaiiAnimesKMP:composeApp", "background", "ring"})
@SourceDebugExtension({"SMAP\nDownloadsFilterBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadsFilterBar.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsFilterBarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,119:1\n142#2:120\n142#2:153\n142#2:154\n142#2:155\n142#2:203\n142#2:210\n142#2:211\n142#2:240\n142#2:241\n99#3:121\n96#3,9:122\n99#3:156\n97#3,8:157\n106#3:198\n106#3:202\n99#3,6:212\n106#3:245\n81#4,6:131\n88#4,6:146\n81#4,6:165\n88#4,6:180\n96#4:197\n96#4:201\n81#4,6:218\n88#4,6:233\n96#4:244\n402#5,9:137\n411#5:152\n402#5,9:171\n411#5:186\n412#5,2:195\n412#5,2:199\n402#5,9:224\n411#5:239\n412#5,2:242\n2199#6:187\n2200#6:194\n1047#7,6:188\n1047#7,6:204\n85#8:246\n85#8:247\n*S KotlinDebug\n*F\n+ 1 DownloadsFilterBar.kt\ncom/darkdeveloper/kawaiianimes/ui/downloads/DownloadsFilterBarKt\n*L\n49#1:120\n56#1:153\n57#1:154\n58#1:155\n84#1:203\n86#1:210\n87#1:211\n90#1:240\n97#1:241\n48#1:121\n48#1:122,9\n52#1:156\n52#1:157,8\n52#1:198\n48#1:202\n80#1:212,6\n80#1:245\n48#1:131,6\n48#1:146,6\n52#1:165,6\n52#1:180,6\n52#1:197\n48#1:201\n80#1:218,6\n80#1:233,6\n80#1:244\n48#1:137,9\n48#1:152\n52#1:171,9\n52#1:186\n52#1:195,2\n48#1:199,2\n80#1:224,9\n80#1:239\n80#1:242,2\n60#1:187\n60#1:194\n66#1:188,6\n85#1:204,6\n77#1:246\n78#1:247\n*E\n"})
public final class DownloadsFilterBarKt {

    /* JADX INFO: compiled from: DownloadsFilterBar.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/downloads/DownloadsFilterBarKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DownloadsViewModel.DownloadFilter.values().length];
            try {
                iArr[DownloadsViewModel.DownloadFilter.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DownloadsViewModel.DownloadFilter.ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DownloadsViewModel.DownloadFilter.QUEUED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DownloadsViewModel.DownloadFilter.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DownloadsViewModel.DownloadFilter.COMPLETED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DownloadsViewModel.DownloadFilter.FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Unit DownloadsFilterBar$lambda$1(DownloadsViewModel.DownloadFilter $selected, DownloadsViewModel.DownloadFilter $cursor, DownloadsSummary $summary, boolean $keyboardFocused, Function1 $onSelect, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        DownloadsFilterBar($selected, $cursor, $summary, $keyboardFocused, $onSelect, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit FilterSegment$lambda$4(DownloadsViewModel.DownloadFilter $filter, int $count, boolean $selected, boolean $focused, Function0 $onClick, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        FilterSegment($filter, $count, $selected, $focused, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0477  */
    /* JADX WARN: Code duplicated, block: B:106:0x0489  */
    /* JADX WARN: Code duplicated, block: B:109:0x04a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0126  */
    /* JADX WARN: Code duplicated, block: B:53:0x012a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0137  */
    /* JADX WARN: Code duplicated, block: B:58:0x013f  */
    /* JADX WARN: Code duplicated, block: B:61:0x014d  */
    /* JADX WARN: Code duplicated, block: B:64:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:71:0x0301  */
    /* JADX WARN: Code duplicated, block: B:74:0x0315  */
    /* JADX WARN: Code duplicated, block: B:75:0x0321  */
    /* JADX WARN: Code duplicated, block: B:79:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:81:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:82:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:88:0x03db  */
    /* JADX WARN: Code duplicated, block: B:91:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:92:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:97:0x041b  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -310571036, startOffset = 1687, endOffset = 2823)
    @Composable
    public static final void DownloadsFilterBar(DownloadsViewModel.DownloadFilter selected, DownloadsViewModel.DownloadFilter cursor, DownloadsSummary summary, boolean keyboardFocused, Function1<? super DownloadsViewModel.DownloadFilter, Unit> function1, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        int iCount;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean invalid$iv;
        Object obj;
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(function1, "onSelect");
        Composer $composer2 = $composer.startRestartGroup(-310571036);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(selected.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(cursor.ordinal()) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(summary) : $composer2.changedInstance(summary) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(keyboardFocused) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if (($changed & 196608) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 131072 : 65536;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-310571036, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsFilterBar (DownloadsFilterBar.kt:45)");
                }
                Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(modifier, Dp.constructor-impl(40.0f), Dp.constructor-impl(14.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
                Modifier modifier$iv2 = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, shapeRoundedCornerShape), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.06f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shapeRoundedCornerShape), Dp.constructor-impl(4.0f));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer2, 6);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                $composer2.startReplaceGroup(-738066651);
                DownloadFilterCycle downloadFilterCycle = DownloadFilterCycle.INSTANCE;
                for (DownloadsViewModel.DownloadFilter filter : DownloadFilterCycle.visible(selected, summary)) {
                    DownloadFilterCycle downloadFilterCycle2 = DownloadFilterCycle.INSTANCE;
                    iCount = DownloadFilterCycle.count(filter, summary);
                    if (filter == selected) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (keyboardFocused || filter != cursor) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (($dirty & 57344) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z4 | $composer2.changed(filter.ordinal());
                    Object it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = () -> {
                            return DownloadsFilterBar$lambda$0$0$0$0$0(r0, r1);
                        };
                        filter = filter;
                        iCount = iCount;
                        z2 = z2;
                        z3 = z3;
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    FilterSegment(filter, iCount, z2, z3, (Function0) obj, $composer2, 0);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DownloadsFilterBar$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 196608;
        $dirty = i2 | i3;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-310571036, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.DownloadsFilterBar (DownloadsFilterBar.kt:45)");
            }
            Shape shapeRoundedCornerShape2 = RoundedCornerShapeKt.RoundedCornerShape(50);
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(modifier, Dp.constructor-impl(40.0f), Dp.constructor-impl(14.0f));
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv3, $composer2, 48);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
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
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope3 = RowScopeInstance.INSTANCE;
            Modifier modifier$iv4 = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, shapeRoundedCornerShape2), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.06f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shapeRoundedCornerShape2), Dp.constructor-impl(4.0f));
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv4, $composer2, 6);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(-738066651);
            DownloadFilterCycle downloadFilterCycle3 = DownloadFilterCycle.INSTANCE;
            while (r0.hasNext()) {
                DownloadFilterCycle downloadFilterCycle4 = DownloadFilterCycle.INSTANCE;
                iCount = DownloadFilterCycle.count(filter, summary);
                if (filter == selected) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (keyboardFocused) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (($dirty & 57344) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z4 | $composer2.changed(filter.ordinal());
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv2 = () -> {
                        return DownloadsFilterBar$lambda$0$0$0$0$0(r0, r1);
                    };
                    filter = filter;
                    iCount = iCount;
                    z2 = z2;
                    z3 = z3;
                    $composer2.updateRememberedValue(value$iv2);
                    obj = value$iv2;
                } else {
                    Object value$iv3 = () -> {
                        return DownloadsFilterBar$lambda$0$0$0$0$0(r0, r1);
                    };
                    filter = filter;
                    iCount = iCount;
                    z2 = z2;
                    z3 = z3;
                    $composer2.updateRememberedValue(value$iv3);
                    obj = value$iv3;
                }
                FilterSegment(filter, iCount, z2, z3, (Function0) obj, $composer2, 0);
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return DownloadsFilterBar$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Unit DownloadsFilterBar$lambda$0$0$0$0$0(Function1 $onSelect, DownloadsViewModel.DownloadFilter $filter) {
        $onSelect.invoke($filter);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1215316623, startOffset = 2845, endOffset = 4519)
    @Composable
    private static final void FilterSegment(DownloadsViewModel.DownloadFilter filter, int count, boolean selected, boolean focused, Function0<Unit> function0, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        long j;
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-1215316623);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(filter.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(count) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(selected) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(focused) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (!$composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1215316623, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.downloads.FilterSegment (DownloadsFilterBar.kt:73)");
            }
            Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
            long accent = filterColor(filter);
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(selected ? Color.copy-wmQWz5c$default(accent, 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.Companion.getTransparent-0d7_KjU(), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "segmentBackground", (Function1) null, $composer2, 432, 8);
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU(), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "segmentRing", (Function1) null, $composer2, 432, 8);
            if (selected) {
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), focused ? 0.95f : 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            long content = j;
            Modifier modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, shapeRoundedCornerShape), FilterSegment$lambda$0(background$delegate), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), FilterSegment$lambda$1(ring$delegate), shapeRoundedCornerShape);
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(14.0f), Dp.constructor-impl(8.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(7.0f));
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
            IconKt.Icon-ww6aTOc(filterIcon(filter), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), content, $composer2, 432, 0);
            TextKt.Text-Nvy7gAk(filter.getLabel(), (Modifier) null, content, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, selected ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24576, 27648, 237482);
            TextKt.Text-Nvy7gAk(String.valueOf(count), PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), selected ? 0.22f : 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(7.0f), Dp.constructor-impl(1.0f)), selected ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597440, 0, 262056);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return FilterSegment$lambda$4(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final long FilterSegment$lambda$0(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final long FilterSegment$lambda$1(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final ImageVector filterIcon(DownloadsViewModel.DownloadFilter filter) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[filter.ordinal()]) {
            case 1:
                return ViewListKt.getViewList(Icons.Rounded.INSTANCE);
            case 2:
                return DownloadKt.getDownload(Icons.Rounded.INSTANCE);
            case 3:
                return HourglassTopKt.getHourglassTop(Icons.Rounded.INSTANCE);
            case 4:
                return PauseCircleKt.getPauseCircle(Icons.Rounded.INSTANCE);
            case 5:
                return CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE);
            case 6:
                return ErrorOutlineKt.getErrorOutline(Icons.Rounded.INSTANCE);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final long filterColor(DownloadsViewModel.DownloadFilter filter) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[filter.ordinal()]) {
            case 1:
                return ColorKt.Color(4284246976L);
            case 2:
                DownloadsPalette downloadsPalette = DownloadsPalette.INSTANCE;
                return DownloadsPalette.m1109getRunning0d7_KjU();
            case 3:
                DownloadsPalette downloadsPalette2 = DownloadsPalette.INSTANCE;
                return DownloadsPalette.m1110getQueued0d7_KjU();
            case 4:
                DownloadsPalette downloadsPalette3 = DownloadsPalette.INSTANCE;
                return DownloadsPalette.m1111getPaused0d7_KjU();
            case 5:
                DownloadsPalette downloadsPalette4 = DownloadsPalette.INSTANCE;
                return DownloadsPalette.m1113getDone0d7_KjU();
            case 6:
                DownloadsPalette downloadsPalette5 = DownloadsPalette.INSTANCE;
                return DownloadsPalette.m1112getFailed0d7_KjU();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
