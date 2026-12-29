package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRightKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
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
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.RevealWhenFocusedKt;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopFranchiseSection.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aq\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\r\"\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014\"\u000e\u0010\u0015\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"DesktopFranchiseSection", "", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "currentAnimeId", "", "focusedIndex", "onFocusIndex", "Lkotlin/Function1;", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;ILjava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CARD_WIDTH", "Landroidx/compose/ui/unit/Dp;", "F", "REVEAL_MARGIN_DP", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDesktopFranchiseSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopFranchiseSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,113:1\n75#2:114\n1#3:115\n142#4:116\n142#4:155\n142#4:156\n142#4:157\n142#4:181\n1047#5,6:117\n1047#5,6:158\n87#6:123\n84#6,9:124\n94#6:167\n81#7,6:133\n88#7,6:148\n96#7:166\n402#8,9:139\n411#8:154\n412#8,2:164\n205#9,13:168\n*S KotlinDebug\n*F\n+ 1 DesktopFranchiseSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt\n*L\n46#1:114\n46#1:116\n57#1:155\n61#1:156\n63#1:157\n111#1:181\n48#1:117,6\n64#1:158,6\n51#1:123\n51#1:124,9\n51#1:167\n51#1:133,6\n51#1:148,6\n51#1:166\n51#1:139,9\n51#1:154\n51#1:164,2\n65#1:168,13\n*E\n"})
public final class DesktopFranchiseSectionKt {
    private static final float CARD_WIDTH = Dp.constructor-impl(150.0f);
    private static final int REVEAL_MARGIN_DP = 24;

    private static final Unit DesktopFranchiseSection$lambda$3(List $animes, int $currentAnimeId, Integer $focusedIndex, Function1 $onFocusIndex, Function1 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        DesktopFranchiseSection($animes, $currentAnimeId, $focusedIndex, $onFocusIndex, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:102:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:105:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:106:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:112:0x0400  */
    /* JADX WARN: Code duplicated, block: B:117:0x045c  */
    /* JADX WARN: Code duplicated, block: B:120:0x046e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0486 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0113  */
    /* JADX WARN: Code duplicated, block: B:53:0x0117  */
    /* JADX WARN: Code duplicated, block: B:56:0x0124  */
    /* JADX WARN: Code duplicated, block: B:58:0x012c  */
    /* JADX WARN: Code duplicated, block: B:61:0x013a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0198  */
    /* JADX WARN: Code duplicated, block: B:65:0x019c  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x0200  */
    /* JADX WARN: Code duplicated, block: B:75:0x0204  */
    /* JADX WARN: Code duplicated, block: B:78:0x026c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0280  */
    /* JADX WARN: Code duplicated, block: B:82:0x028c  */
    /* JADX WARN: Code duplicated, block: B:89:0x038d  */
    /* JADX WARN: Code duplicated, block: B:93:0x039c  */
    /* JADX WARN: Code duplicated, block: B:94:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:97:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:98:0x03b2  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1962697569, startOffset = 1672, endOffset = 4992)
    @Composable
    public static final void DesktopFranchiseSection(List<Anime> list, int currentAnimeId, Integer focusedIndex, Function1<? super Integer, Unit> function1, Function1<? super Anime, Unit> function2, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        LazyListState listState;
        long accent;
        Object it$iv;
        boolean z2;
        boolean invalid$iv;
        Object obj;
        boolean z3;
        Function0 factory$iv$iv$iv;
        Modifier modifier2;
        LazyListState lazyListState;
        PaddingValues paddingValues;
        boolean z4;
        Arrangement.Horizontal horizontal;
        Alignment.Vertical vertical;
        FlingBehavior flingBehavior;
        boolean z5;
        OverscrollEffect overscrollEffect;
        LazyLayoutCacheWindow lazyLayoutCacheWindow;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean invalid$iv2;
        Object obj2;
        Intrinsics.checkNotNullParameter(list, "animes");
        Intrinsics.checkNotNullParameter(function1, "onFocusIndex");
        Intrinsics.checkNotNullParameter(function2, "onClick");
        Composer $composer2 = $composer.startRestartGroup(1962697569);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(currentAnimeId) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(focusedIndex) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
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
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1962697569, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSection (DesktopFranchiseSection.kt:43)");
                }
                listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
                float margin = ((Density) $composer2.consume(this_$iv)).toPx-0680j_4(Dp.constructor-impl(24.0f));
                accent = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU();
                it$iv = focusedIndex;
                if (($dirty & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2 | $composer2.changed(listState);
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function2) new DesktopFranchiseSectionKt$DesktopFranchiseSection$1$1(focusedIndex, listState, null);
                    it$iv = it$iv;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv2;
                }
                EffectsKt.LaunchedEffect(it$iv, (Function2) obj, $composer2, 14 & ($dirty >> 6));
                Modifier modifier3 = modifier;
                if (focusedIndex != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                Modifier modifier$iv = RevealWhenFocusedKt.revealWhenFocused(modifier3, z3, margin);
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
                TextKt.Text-Nvy7gAk("Orden de la franquicia", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(4.0f), 7, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597878, 0, 262056);
                Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                modifier2 = null;
                lazyListState = listState;
                paddingValues = PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(8.0f), Dp.constructor-impl(16.0f));
                z4 = false;
                horizontal = horizontal2;
                vertical = centerVertically;
                flingBehavior = null;
                z5 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(list))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (($dirty & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z11 = z6 | z7;
                if (($dirty & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z12 = z11 | z8;
                if (($dirty & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z13 = z12 | z9;
                if (($dirty & 57344) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                invalid$iv2 = z13 | z10 | $composer2.changed(accent);
                Object it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (v6) -> {
                        return DesktopFranchiseSection$lambda$2$0$0(r0, r1, r2, r3, r4, r5, v6);
                    };
                    modifier2 = null;
                    lazyListState = lazyListState;
                    paddingValues = paddingValues;
                    z4 = false;
                    horizontal = horizontal;
                    vertical = vertical;
                    flingBehavior = null;
                    z5 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv3;
                }
                LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z4, horizontal, vertical, flingBehavior, z5, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, $composer2, 221568, 0, 969);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return DesktopFranchiseSection$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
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
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1962697569, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSection (DesktopFranchiseSection.kt:43)");
            }
            listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalDensity();
            float margin2 = ((Density) $composer2.consume(this_$iv2)).toPx-0680j_4(Dp.constructor-impl(24.0f));
            accent = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU();
            it$iv = focusedIndex;
            if (($dirty & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = z2 | $composer2.changed(listState);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv3 = (Function2) new DesktopFranchiseSectionKt$DesktopFranchiseSection$1$1(focusedIndex, listState, null);
                it$iv = it$iv;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            } else {
                Object value$iv4 = (Function2) new DesktopFranchiseSectionKt$DesktopFranchiseSection$1$1(focusedIndex, listState, null);
                it$iv = it$iv;
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            }
            EffectsKt.LaunchedEffect(it$iv, (Function2) obj, $composer2, 14 & ($dirty >> 6));
            Modifier modifier5 = modifier;
            if (focusedIndex != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            Modifier modifier$iv2 = RevealWhenFocusedKt.revealWhenFocused(modifier5, z3, margin2);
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
            TextKt.Text-Nvy7gAk("Orden de la franquicia", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(4.0f), 7, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597878, 0, 262056);
            Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            modifier2 = null;
            lazyListState = listState;
            paddingValues = PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(8.0f), Dp.constructor-impl(16.0f));
            z4 = false;
            horizontal = horizontal3;
            vertical = centerVertically2;
            flingBehavior = null;
            z5 = false;
            overscrollEffect = null;
            lazyLayoutCacheWindow = null;
            if (($dirty & 14) != 4) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (($dirty & 112) == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z14 = z6 | z7;
            if (($dirty & 896) == 256) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z15 = z14 | z8;
            if (($dirty & 7168) == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z16 = z15 | z9;
            if (($dirty & 57344) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            invalid$iv2 = z16 | z10 | $composer2.changed(accent);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv5 = (v6) -> {
                    return DesktopFranchiseSection$lambda$2$0$0(r0, r1, r2, r3, r4, r5, v6);
                };
                modifier2 = null;
                lazyListState = lazyListState;
                paddingValues = paddingValues;
                z4 = false;
                horizontal = horizontal;
                vertical = vertical;
                flingBehavior = null;
                z5 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                Object value$iv6 = (v6) -> {
                    return DesktopFranchiseSection$lambda$2$0$0(r0, r1, r2, r3, r4, r5, v6);
                };
                modifier2 = null;
                lazyListState = lazyListState;
                paddingValues = paddingValues;
                z4 = false;
                horizontal = horizontal;
                vertical = vertical;
                flingBehavior = null;
                z5 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv6);
                obj2 = value$iv6;
            }
            LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z4, horizontal, vertical, flingBehavior, z5, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, $composer2, 221568, 0, 969);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier6 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return DesktopFranchiseSection$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Object DesktopFranchiseSection$lambda$2$0$0$0(int i, Anime anime) {
        Intrinsics.checkNotNullParameter(anime, "anime");
        return Integer.valueOf(anime.getId());
    }

    private static final Unit DesktopFranchiseSection$lambda$2$0$0(final List $animes, final int $currentAnimeId, final Integer $focusedIndex, final Function1 $onFocusIndex, final Function1 $onClick, final long $accent, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function2 key$iv = (v0, v1) -> {
            return DesktopFranchiseSection$lambda$2$0$0$0(v0, v1);
        };
        $this$LazyRow.items($animes.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSectionKt$DesktopFranchiseSection$lambda$2$0$0$$inlined$itemsIndexed$default$1
            private Object invoke(int index) {
                return key$iv.invoke(Integer.valueOf(index), $animes.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                int iIntValue = ((Number) p1).intValue();
                return key$iv.invoke(Integer.valueOf(iIntValue), $animes.get(iIntValue));
            }
        } : null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSectionKt$DesktopFranchiseSection$lambda$2$0$0$$inlined$itemsIndexed$default$2
            private Object invoke(int index) {
                $animes.get(index);
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                $animes.get(((Number) p1).intValue());
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSectionKt$DesktopFranchiseSection$lambda$2$0$0$$inlined$itemsIndexed$default$3
            @FunctionKeyMeta(key = 2039820996, startOffset = 10821, endOffset = 10863)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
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
                Anime anime = (Anime) $animes.get(it);
                $composer.startReplaceGroup(-1726410636);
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
                    $composer.startReplaceGroup(-442008567);
                    IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Rounded.INSTANCE), (String) null, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 3120, 4);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-441728916);
                    $composer.endReplaceGroup();
                }
                boolean isCurrent = anime.getId() == $currentAnimeId;
                ProvidableCompositionLocal<Boolean> localCardFocused = CardFocusKt.getLocalCardFocused();
                Integer num = $focusedIndex;
                CompositionLocalKt.CompositionLocalProvider(localCardFocused.provides(Boolean.valueOf(num != null && num.intValue() == it)), ComposableLambdaKt.rememberComposableLambda(231412630, true, new DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1(anime, $onFocusIndex, it, $onClick, isCurrent, $accent), $composer, 54), $composer, 48 | ProvidedValue.$stable);
                $composer.endNode();
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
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
                    Anime anime = (Anime) $animes.get(iIntValue);
                    composer.startReplaceGroup(-1726410636);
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
                        composer.startReplaceGroup(-442008567);
                        IconKt.Icon-ww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Rounded.INSTANCE), (String) null, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composer, 3120, 4);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(-441728916);
                        composer.endReplaceGroup();
                    }
                    boolean z = anime.getId() == $currentAnimeId;
                    ProvidableCompositionLocal<Boolean> localCardFocused = CardFocusKt.getLocalCardFocused();
                    Integer num = $focusedIndex;
                    CompositionLocalKt.CompositionLocalProvider(localCardFocused.provides(Boolean.valueOf(num != null && num.intValue() == iIntValue)), ComposableLambdaKt.rememberComposableLambda(231412630, true, new DesktopFranchiseSectionKt$DesktopFranchiseSection$2$1$1$2$1$1(anime, $onFocusIndex, iIntValue, $onClick, z, $accent), composer, 54), composer, 48 | ProvidedValue.$stable);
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
