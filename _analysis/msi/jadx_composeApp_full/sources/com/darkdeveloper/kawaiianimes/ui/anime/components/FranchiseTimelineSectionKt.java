package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.SectionHeaderKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FranchiseTimelineSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/components/FranchiseTimelineSectionKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a_\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"FranchiseTimelineSection", "", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "currentAnimeId", "", "onAnimeClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "itemWidth", "Landroidx/compose/ui/unit/Dp;", "FranchiseTimelineSection-FJfuzF0", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nFranchiseTimelineSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FranchiseTimelineSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/FranchiseTimelineSectionKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,119:1\n87#2:120\n84#2,9:121\n94#2:163\n81#3,6:130\n88#3,6:145\n96#3:162\n402#4,9:136\n411#4:151\n412#4,2:160\n142#5:152\n142#5:153\n1047#6,6:154\n205#7,13:164\n*S KotlinDebug\n*F\n+ 1 FranchiseTimelineSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/FranchiseTimelineSectionKt\n*L\n51#1:120\n51#1:121,9\n51#1:163\n51#1:130,6\n51#1:145,6\n51#1:162\n51#1:136,9\n51#1:151\n51#1:160,2\n66#1:152\n67#1:153\n69#1:154,6\n70#1:164,13\n*E\n"})
public final class FranchiseTimelineSectionKt {
    private static final Unit FranchiseTimelineSection_FJfuzF0$lambda$0(List $animes, int $currentAnimeId, Function1 $onAnimeClick, Modifier $modifier, float $itemWidth, int $$changed, int $$default, Composer $composer, int $force) {
        m780FranchiseTimelineSectionFJfuzF0($animes, $currentAnimeId, $onAnimeClick, $modifier, $itemWidth, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit FranchiseTimelineSection_FJfuzF0$lambda$2(List $animes, int $currentAnimeId, Function1 $onAnimeClick, Modifier $modifier, float $itemWidth, int $$changed, int $$default, Composer $composer, int $force) {
        m780FranchiseTimelineSectionFJfuzF0($animes, $currentAnimeId, $onAnimeClick, $modifier, $itemWidth, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x038e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0402  */
    /* JADX WARN: Code duplicated, block: B:119:0x0414  */
    /* JADX WARN: Code duplicated, block: B:122:0x042a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:51:0x0108  */
    /* JADX WARN: Code duplicated, block: B:55:0x0120  */
    /* JADX WARN: Code duplicated, block: B:57:0x0128  */
    /* JADX WARN: Code duplicated, block: B:60:0x0137  */
    /* JADX WARN: Code duplicated, block: B:66:0x0170  */
    /* JADX WARN: Code duplicated, block: B:69:0x0184  */
    /* JADX WARN: Code duplicated, block: B:71:0x018f  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x021a  */
    /* JADX WARN: Code duplicated, block: B:80:0x022e  */
    /* JADX WARN: Code duplicated, block: B:81:0x023a  */
    /* JADX WARN: Code duplicated, block: B:88:0x031b  */
    /* JADX WARN: Code duplicated, block: B:92:0x032a  */
    /* JADX WARN: Code duplicated, block: B:93:0x032e  */
    /* JADX WARN: Code duplicated, block: B:96:0x033c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0340  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1209538445, startOffset = 1902, endOffset = 5324)
    @Composable
    /* JADX INFO: renamed from: FranchiseTimelineSection-FJfuzF0, reason: not valid java name */
    private static void m780FranchiseTimelineSectionFJfuzF0(List<Anime> list, int currentAnimeId, Function1<? super Anime, Unit> function1, Modifier modifier, float itemWidth, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Modifier modifier2;
        LazyListState lazyListState;
        PaddingValues paddingValues;
        boolean z2;
        Arrangement.Horizontal horizontal;
        Alignment.Vertical centerVertically;
        FlingBehavior flingBehavior;
        boolean z3;
        OverscrollEffect overscrollEffect;
        LazyLayoutCacheWindow lazyLayoutCacheWindow;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean invalid$iv;
        Object obj;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        int i4;
        Intrinsics.checkNotNullParameter(list, "animes");
        Intrinsics.checkNotNullParameter(function1, "onAnimeClick");
        Composer $composer2 = $composer.startRestartGroup(-1209538445);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(currentAnimeId) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if (($changed & 24576) == 0) {
                int i5 = $dirty;
                if ((i & 16) == 0 || !$composer2.changed(itemWidth)) {
                    i4 = 8192;
                } else {
                    i4 = 16384;
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0 || $composer2.getDefaultsInvalid()) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        itemWidth = Dimens.INSTANCE.m1844animeItemSmallWidthchRvn1I($composer2, 6);
                        $dirty &= -57345;
                    }
                } else {
                    $composer2.skipToGroupEnd();
                    if ((i & 16) != 0) {
                        $dirty &= -57345;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1209538445, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.FranchiseTimelineSection (FranchiseTimelineSection.kt:46)");
                }
                if (list.size() <= 1) {
                    LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                    Modifier modifier$iv = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    SectionHeaderKt.SectionHeader("Orden de la franquicia", null, null, $composer2, 6, 6);
                    Modifier modifierDesktopKeyboardScroll = DesktopKeyboardScrollKt.desktopKeyboardScroll(FocusableKt.focusable$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (MutableInteractionSource) null, 3, (Object) null), listState, list.size(), true, false);
                    PaddingValues paddingValues2 = PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                    modifier2 = modifierDesktopKeyboardScroll;
                    lazyListState = listState;
                    paddingValues = paddingValues2;
                    z2 = false;
                    horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    centerVertically = Alignment.Companion.getCenterVertically();
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(list))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (($dirty & 112) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z7 = z4 | z5;
                    if (($dirty & 896) == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    invalid$iv = z7 | z6 | (((($dirty & 57344) ^ 24576) <= 16384 && $composer2.changed(itemWidth)) || ($dirty & 24576) == 16384);
                    Object it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        float f = itemWidth;
                        Object value$iv = (v4) -> {
                            return FranchiseTimelineSection_FJfuzF0$lambda$1$0$0(r0, r1, r2, r3, v4);
                        };
                        modifier2 = modifier2;
                        lazyListState = lazyListState;
                        paddingValues = paddingValues;
                        z2 = false;
                        horizontal = horizontal;
                        centerVertically = centerVertically;
                        flingBehavior = null;
                        z3 = false;
                        overscrollEffect = null;
                        lazyLayoutCacheWindow = null;
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z2, horizontal, centerVertically, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 221568, 0, 968);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dimens.INSTANCE.m1854sectionSpacingchRvn1I($composer2, 6)), $composer2, 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier3 = modifier;
                        float f2 = itemWidth;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                            return FranchiseTimelineSection_FJfuzF0$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                        });
                        return;
                    }
                    return;
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                float f3 = itemWidth;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return FranchiseTimelineSection_FJfuzF0$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if (($changed & 24576) == 0) {
            int i6 = $dirty;
            if ((i & 16) == 0) {
                i4 = 8192;
            } else {
                i4 = 8192;
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            $composer2.startDefaults();
            if (($changed & 1) != 0) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    itemWidth = Dimens.INSTANCE.m1844animeItemSmallWidthchRvn1I($composer2, 6);
                    $dirty &= -57345;
                }
            } else {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    itemWidth = Dimens.INSTANCE.m1844animeItemSmallWidthchRvn1I($composer2, 6);
                    $dirty &= -57345;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1209538445, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.FranchiseTimelineSection (FranchiseTimelineSection.kt:46)");
            }
            if (list.size() <= 1) {
                LazyListState listState2 = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                SectionHeaderKt.SectionHeader("Orden de la franquicia", null, null, $composer2, 6, 6);
                Modifier modifierDesktopKeyboardScroll2 = DesktopKeyboardScrollKt.desktopKeyboardScroll(FocusableKt.focusable$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (MutableInteractionSource) null, 3, (Object) null), listState2, list.size(), true, false);
                PaddingValues paddingValues3 = PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                modifier2 = modifierDesktopKeyboardScroll2;
                lazyListState = listState2;
                paddingValues = paddingValues3;
                z2 = false;
                horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                centerVertically = Alignment.Companion.getCenterVertically();
                flingBehavior = null;
                z3 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                if (($dirty & 14) != 4) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (($dirty & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z8 = z4 | z5;
                if (($dirty & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                invalid$iv = z8 | z6 | (((($dirty & 57344) ^ 24576) <= 16384 && $composer2.changed(itemWidth)) || ($dirty & 24576) == 16384);
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    float f4 = itemWidth;
                    Object value$iv2 = (v4) -> {
                        return FranchiseTimelineSection_FJfuzF0$lambda$1$0$0(r0, r1, r2, r3, v4);
                    };
                    modifier2 = modifier2;
                    lazyListState = lazyListState;
                    paddingValues = paddingValues;
                    z2 = false;
                    horizontal = horizontal;
                    centerVertically = centerVertically;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv2);
                    obj = value$iv2;
                } else {
                    float f5 = itemWidth;
                    Object value$iv3 = (v4) -> {
                        return FranchiseTimelineSection_FJfuzF0$lambda$1$0$0(r0, r1, r2, r3, v4);
                    };
                    modifier2 = modifier2;
                    lazyListState = lazyListState;
                    paddingValues = paddingValues;
                    z2 = false;
                    horizontal = horizontal;
                    centerVertically = centerVertically;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv3);
                    obj = value$iv3;
                }
                LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z2, horizontal, centerVertically, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 221568, 0, 968);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dimens.INSTANCE.m1854sectionSpacingchRvn1I($composer2, 6)), $composer2, 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    Modifier modifier5 = modifier;
                    float f6 = itemWidth;
                    scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                        return FranchiseTimelineSection_FJfuzF0$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                    return;
                }
                return;
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier6 = modifier;
            float f7 = itemWidth;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return FranchiseTimelineSection_FJfuzF0$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final Object FranchiseTimelineSection_FJfuzF0$lambda$1$0$0$0(int i, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        return Integer.valueOf(anime.getId());
    }

    private static final Unit FranchiseTimelineSection_FJfuzF0$lambda$1$0$0(final List $animes, final int $currentAnimeId, final Function1 $onAnimeClick, final float $itemWidth, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function2 key$iv = (v0, v1) -> {
            return FranchiseTimelineSection_FJfuzF0$lambda$1$0$0$0(v0, v1);
        };
        $this$LazyRow.items($animes.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.components.FranchiseTimelineSectionKt$FranchiseTimelineSection_FJfuzF0$lambda$1$0$0$$inlined$itemsIndexed$default$1
            private Object invoke(int index) {
                return key$iv.invoke(Integer.valueOf(index), $animes.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                int iIntValue = ((Number) p1).intValue();
                return key$iv.invoke(Integer.valueOf(iIntValue), $animes.get(iIntValue));
            }
        } : null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.components.FranchiseTimelineSectionKt$FranchiseTimelineSection_FJfuzF0$lambda$1$0$0$$inlined$itemsIndexed$default$2
            private Object invoke(int index) {
                $animes.get(index);
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                $animes.get(((Number) p1).intValue());
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.components.FranchiseTimelineSectionKt$FranchiseTimelineSection_FJfuzF0$lambda$1$0$0$$inlined$itemsIndexed$default$3
            @FunctionKeyMeta(key = 2039820996, startOffset = 10821, endOffset = 10863)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Function3<BoxScope, Composer, Integer, Unit> function3;
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                }
                int $changed2 = (14 & $dirty) | (112 & $dirty);
                Anime anime = (Anime) $animes.get(it);
                $composer.startReplaceGroup(671007671);
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv = Modifier.Companion;
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                if (it > 0) {
                    $composer.startReplaceGroup(-1917935480);
                    IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnBackground-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 48, 4);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer, 6);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1917579910);
                    $composer.endReplaceGroup();
                }
                boolean isCurrent = anime.getId() == $currentAnimeId;
                Function1 function1 = $onAnimeClick;
                Modifier modifier = SizeKt.width-3ABfNKs(Modifier.Companion, $itemWidth);
                if (isCurrent) {
                    ComposableSingletons$FranchiseTimelineSectionKt composableSingletons$FranchiseTimelineSectionKt = ComposableSingletons$FranchiseTimelineSectionKt.INSTANCE;
                    function3 = ComposableSingletons$FranchiseTimelineSectionKt.f5lambda$1074370261;
                } else {
                    function3 = null;
                }
                AnimeCardKt.AnimeCard(anime, function1, modifier, 0.0f, function3, $composer, Anime.$stable | (14 & ($changed2 >> 6)), 8);
                $composer.endNode();
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                Function3<BoxScope, Composer, Integer, Unit> function3;
                LazyItemScope lazyItemScope = (LazyItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2039820996, i, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                    }
                    int i2 = (14 & i) | (112 & i);
                    Anime anime = (Anime) $animes.get(iIntValue);
                    composer.startReplaceGroup(671007671);
                    Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                    Modifier modifier = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifier);
                    Function0 constructor = ComposeUiNode.Companion.getConstructor();
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor);
                    } else {
                        composer.useNode();
                    }
                    Composer composer2 = Updater.constructor-impl(composer);
                    Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl(composer2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    if (iIntValue > 0) {
                        composer.startReplaceGroup(-1917935480);
                        IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnBackground-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composer, 48, 4);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), composer, 6);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-1917579910);
                        composer.endReplaceGroup();
                    }
                    boolean z = anime.getId() == $currentAnimeId;
                    Function1 function1 = $onAnimeClick;
                    Modifier modifier2 = SizeKt.width-3ABfNKs(Modifier.Companion, $itemWidth);
                    if (z) {
                        ComposableSingletons$FranchiseTimelineSectionKt composableSingletons$FranchiseTimelineSectionKt = ComposableSingletons$FranchiseTimelineSectionKt.INSTANCE;
                        function3 = ComposableSingletons$FranchiseTimelineSectionKt.f5lambda$1074370261;
                    } else {
                        function3 = null;
                    }
                    AnimeCardKt.AnimeCard(anime, function1, modifier2, 0.0f, function3, composer, Anime.$stable | (14 & (i2 >> 6)), 8);
                    composer.endNode();
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }
}
