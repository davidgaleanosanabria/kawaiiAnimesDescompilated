/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.foundation.lazy.LazyListStateKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRightKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
 *  androidx.compose.runtime.ProvidedValue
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
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Density
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.CoroutineScope
 */
package com.darkdeveloper.kawaiianimes.ui.anime;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.anime.episodes.RevealWhenFocusedKt;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeCardKt;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aq\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\r\"\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0014\"\u000e\u0010\u0015\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"DesktopFranchiseSection", "", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "currentAnimeId", "", "focusedIndex", "onFocusIndex", "Lkotlin/Function1;", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/util/List;ILjava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CARD_WIDTH", "Landroidx/compose/ui/unit/Dp;", "F", "REVEAL_MARGIN_DP", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDesktopFranchiseSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopFranchiseSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,113:1\n75#2:114\n1#3:115\n142#4:116\n142#4:155\n142#4:156\n142#4:157\n142#4:181\n1047#5,6:117\n1047#5,6:158\n87#6:123\n84#6,9:124\n94#6:167\n81#7,6:133\n88#7,6:148\n96#7:166\n402#8,9:139\n411#8:154\n412#8,2:164\n205#9,13:168\n*S KotlinDebug\n*F\n+ 1 DesktopFranchiseSection.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/DesktopFranchiseSectionKt\n*L\n46#1:114\n46#1:116\n57#1:155\n61#1:156\n63#1:157\n111#1:181\n48#1:117,6\n64#1:158,6\n51#1:123\n51#1:124,9\n51#1:167\n51#1:133,6\n51#1:148,6\n51#1:166\n51#1:139,9\n51#1:154\n51#1:164,2\n65#1:168,13\n*E\n"})
public final class DesktopFranchiseSectionKt {
    private static final float CARD_WIDTH = Dp.constructor-impl((float)150.0f);
    private static final int REVEAL_MARGIN_DP = 24;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1962697569, startOffset=1672, endOffset=4992)
    public static final void DesktopFranchiseSection(List<Anime> animes, int currentAnimeId, Integer focusedIndex, Function1<? super Integer, Unit> onFocusIndex, Function1<? super Anime, Unit> onClick, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block24: {
            int n2;
            int n3;
            block23: {
                block22: {
                    Intrinsics.checkNotNullParameter(animes, (String)"animes");
                    Intrinsics.checkNotNullParameter(onFocusIndex, (String)"onFocusIndex");
                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                    $composer = $composer.startRestartGroup(1962697569);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed(animes) : $composer.changedInstance(animes)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(currentAnimeId) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed((Object)focusedIndex) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changedInstance(onFocusIndex) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changedInstance(onClick) ? 16384 : 8192;
                    }
                    if ((n & 0x20) == 0) break block22;
                    n3 = $dirty;
                    n2 = 196608;
                    break block23;
                }
                if (($changed & 0x30000) != 0) break block24;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            Function1 function1;
            Function1 function12;
            void $composer2;
            FontWeight measurePolicy$iv$iv;
            void modifier$iv$iv;
            Function2 function2;
            Function2 value$iv;
            void $this$cache$iv;
            void this_$iv;
            if ((n & 0x20) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1962697569, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSection (DesktopFranchiseSection.kt:43)");
            }
            LazyListState listState = LazyListStateKt.rememberLazyListState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            CompositionLocal compositionLocal = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
            Composer composer = $composer;
            Object object = composer.consume((CompositionLocal)this_$iv);
            composer = (Density)object;
            float margin = composer.toPx-0680j_4(Dp.constructor-impl((float)24.0f));
            long accent = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
            Object object2 = focusedIndex;
            Composer composer2 = $composer;
            boolean invalid$iv = ($dirty & 0x380) == 256 | $composer.changed((Object)listState);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                object2 = it$iv = object2;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(focusedIndex, listState, null){
                    private int I$0;
                    private int label;
                    private /* synthetic */ Integer $focusedIndex;
                    private /* synthetic */ LazyListState $listState;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$focusedIndex = var1_1;
                        this.$listState = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                void var1_2;
                                ResultKt.throwOnFailure((Object)$result);
                                Integer n = this.$focusedIndex;
                                if (n == null) break;
                                $result = n;
                                LazyListState lazyListState = this.$listState;
                                int it = ((Number)$result).intValue();
                                this.I$0 = var1_2;
                                this.label = 1;
                                if (LazyListState.animateScrollToItem$default((LazyListState)lazyListState, (int)RangesKt.coerceAtLeast((int)(it - 1), (int)0), (int)0, (Continuation)this, (int)2, null) != object) break;
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)var1_1);
                                break;
                            }
                        }
                        return Unit.INSTANCE;
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                function2 = value$iv;
            } else {
                function2 = value$iv;
            }
            value$iv = function2;
            EffectsKt.LaunchedEffect((Object)object2, (Function2)value$iv, (Composer)$composer, (int)(0xE & $dirty >> 6));
            value$iv = RevealWhenFocusedKt.revealWhenFocused(modifier, focusedIndex != null, margin);
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)20);
            measurePolicy$iv$iv = FontWeight.Companion.getBold();
            Modifier compositeKeyHash$iv$iv22 = PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)4.0f), (int)7, null);
            TextKt.Text-Nvy7gAk((String)"Orden de la franquicia", (Modifier)compositeKeyHash$iv$iv22, (long)l, null, (long)l2, null, (FontWeight)measurePolicy$iv$iv, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597878, (int)0, (int)262056);
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
            measurePolicy$iv$iv = Alignment.Companion.getCenterVertically();
            compositeKeyHash$iv$iv22 = PaddingKt.PaddingValues-YgX7TsA((float)Dp.constructor-impl((float)8.0f), (float)Dp.constructor-impl((float)16.0f));
            Object v4 = null;
            LazyListState lazyListState = listState;
            Modifier modifier2 = compositeKeyHash$iv$iv22;
            boolean bl = false;
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)horizontalOrVertical;
            Object object3 = measurePolicy$iv$iv;
            Object v10 = null;
            boolean bl2 = false;
            Object v12 = null;
            Object v13 = null;
            measurePolicy$iv$iv = $composer2;
            invalid$iv = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(animes)) | ($dirty & 0x70) == 32 | ($dirty & 0x380) == 256 | ($dirty & 0x1C00) == 2048 | ($dirty & 0xE000) == 16384 | $composer.changed(accent);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object3;
                Arrangement.Horizontal horizontal2 = horizontal;
                Modifier modifier3 = modifier2;
                horizontalOrVertical = lazyListState;
                Function1 function13 = arg_0 -> DesktopFranchiseSectionKt.DesktopFranchiseSection$lambda$2$0$0(animes, currentAnimeId, focusedIndex, onFocusIndex, onClick, accent, arg_0);
                v4 = null;
                lazyListState = horizontalOrVertical;
                modifier2 = modifier3;
                bl = false;
                horizontal = horizontal2;
                object3 = it$iv2;
                v10 = null;
                bl2 = false;
                v12 = null;
                v13 = null;
                Function1 value$iv2 = function13;
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                function12 = value$iv2;
            } else {
                function12 = function1;
            }
            function1 = function12;
            LazyDslKt.LazyRow(v4, (LazyListState)lazyListState, (PaddingValues)modifier2, (boolean)bl, (Arrangement.Horizontal)horizontal, (Alignment.Vertical)object3, v10, (boolean)bl2, v12, v13, (Function1)function1, (Composer)$composer2, (int)221568, (int)0, (int)969);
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
            List<Anime> list;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopFranchiseSectionKt.DesktopFranchiseSection$lambda$3(list, (int)var1_1, (Integer)var2_2, (Function1)var3_3, onClick, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Object DesktopFranchiseSection$lambda$2$0$0$0(int n, Anime anime) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        return var1_1.getId();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopFranchiseSection$lambda$2$0$0(List $animes, int $currentAnimeId, Integer $focusedIndex, Function1 $onFocusIndex, Function1 $onClick, long $accent, LazyListScope $this$LazyRow) {
        void var3_3;
        void var2_2;
        void var1_1;
        List list;
        List items$iv;
        void $this$itemsIndexed_u24default$iv;
        Intrinsics.checkNotNullParameter((Object)$this$LazyRow, (String)"$this$LazyRow");
        Function2 key$iv = DesktopFranchiseSectionKt::DesktopFranchiseSection$lambda$2$0$0$0;
        $this$itemsIndexed_u24default$iv.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>(key$iv, items$iv){
            private /* synthetic */ Function2 $key;
            private /* synthetic */ List $items;
            {
                void var2_2;
                void var1_1;
                this.$key = var1_1;
                this.$items = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                return this.$key.invoke((Object)index, this.$items.get((int)var1_1));
            }
        } : null, (Function1)new Function1<Integer, Object>(items$iv){
            private /* synthetic */ List $items;
            {
                void var1_1;
                this.$items = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                this.$items.get((int)var1_1);
                return null;
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)2039820996, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>(list, (int)var1_1, (Integer)var2_2, (Function1)var3_3, $onClick, $accent){
            private /* synthetic */ List $items;
            private /* synthetic */ int $currentAnimeId$inlined;
            private /* synthetic */ Integer $focusedIndex$inlined;
            private /* synthetic */ Function1 $onFocusIndex$inlined;
            private /* synthetic */ Function1 $onClick$inlined;
            private /* synthetic */ long $accent$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$currentAnimeId$inlined = n;
                this.$focusedIndex$inlined = n2;
                this.$onFocusIndex$inlined = function1;
                this.$onClick$inlined = function12;
                this.$accent$inlined = l;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=2039820996, startOffset=10821, endOffset=10863)
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed2) {
                int $dirty = $changed2;
                if (($changed2 & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items) ? 4 : 2;
                }
                if (($changed2 & 0x30) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var1_1;
                    void var3_5;
                    void var2_3;
                    void $composer2;
                    void measurePolicy$iv$iv;
                    void modifier$iv$iv;
                    void verticalAlignment$iv;
                    void $composer3;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)2039820996, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                    }
                    $this$items = $composer;
                    Anime anime = (Anime)this.$items.get(it);
                    int index = it;
                    $composer3.startReplaceGroup(-1726410636);
                    Alignment.Vertical $changed2 = Alignment.Companion.getCenterVertically();
                    void $composer$iv = $composer3;
                    Modifier modifier$iv = (Modifier)Modifier.Companion;
                    Arrangement.Horizontal horizontal = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontal, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)48);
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
                    if (index > 0) {
                        $composer2.startReplaceGroup(-442008567);
                        IconKt.Icon-ww6aTOc((ImageVector)KeyboardArrowRightKt.getKeyboardArrowRight((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE), null, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.45f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Composer)$composer2, (int)3120, (int)4);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-441728916);
                        $composer2.endReplaceGroup();
                    }
                    boolean isCurrent = anime.getId() == this.$currentAnimeId$inlined;
                    Integer n = this.$focusedIndex$inlined;
                    int n2 = index;
                    CompositionLocalKt.CompositionLocalProvider((ProvidedValue)CardFocusKt.getLocalCardFocused().provides((Object)(n != null && n == n2 ? 1 : 0)), (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)231412630, (boolean)true, (Object)new Function2<Composer, Integer, Unit>((Anime)var2_3, (Function1<? super Integer, Unit>)this.$onFocusIndex$inlined, (int)var3_5, (Function1<? super Anime, Unit>)this.$onClick$inlined, isCurrent, this.$accent$inlined){
                        private /* synthetic */ Anime $anime;
                        private /* synthetic */ Function1<Integer, Unit> $onFocusIndex;
                        private /* synthetic */ int $index;
                        private /* synthetic */ Function1<Anime, Unit> $onClick;
                        private /* synthetic */ boolean $isCurrent;
                        private /* synthetic */ long $accent;
                        {
                            void var3_3;
                            void var2_2;
                            void var1_1;
                            this.$anime = var1_1;
                            this.$onFocusIndex = var2_2;
                            this.$index = var3_3;
                            this.$onClick = $onClick;
                            this.$isCurrent = $isCurrent;
                            this.$accent = $accent;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        @Composable
                        @ComposableTarget(applier="androidx.compose.ui.UiComposable")
                        @FunctionKeyMeta(key=231412630, startOffset=3391, endOffset=4942)
                        private void invoke(Composer $composer, int $changed2) {
                            if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
                                Object object;
                                Function1 function1;
                                void invalid$iv;
                                void $this$cache$iv;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart((int)231412630, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopFranchiseSection.kt:75)");
                                }
                                Anime anime = this.$anime;
                                Composer $changed2 = $composer;
                                boolean bl = $composer.changed(this.$onFocusIndex) | $composer.changed(this.$index) | $composer.changed(this.$onClick);
                                Function1<Integer, Unit> function12 = this.$onFocusIndex;
                                int n = this.$index;
                                Function1<Anime, Unit> function13 = this.$onClick;
                                Object it$iv = $this$cache$iv.rememberedValue();
                                if (invalid$iv != false || it$iv == Composer.Companion.getEmpty()) {
                                    void var3_5;
                                    anime = invalid$iv = anime;
                                    Function1 value$iv = (Function1)new Function1<Anime, Unit>(function12, n, function13){
                                        private /* synthetic */ Function1<Integer, Unit> $onFocusIndex;
                                        private /* synthetic */ int $index;
                                        private /* synthetic */ Function1<Anime, Unit> $onClick;
                                        {
                                            void var3_3;
                                            void var2_2;
                                            void var1_1;
                                            this.$onFocusIndex = var1_1;
                                            this.$index = var2_2;
                                            this.$onClick = var3_3;
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        private void invoke(Anime it) {
                                            void var1_1;
                                            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                                            this.$onFocusIndex.invoke((Object)this.$index);
                                            this.$onClick.invoke((Object)var1_1);
                                        }
                                    };
                                    function1.updateRememberedValue((Object)value$iv);
                                    object = var3_5;
                                } else {
                                    object = it$iv;
                                }
                                function1 = (Function1)object;
                                AnimeCardKt.AnimeCard(anime, (Function1<? super Anime, Unit>)function1, SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)DesktopFranchiseSectionKt.access$getCARD_WIDTH$p()), 0.0f, (Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1476534700, (boolean)true, (Object)new Function3<BoxScope, Composer, Integer, Unit>(this.$isCurrent, this.$accent, this.$index){
                                    private /* synthetic */ boolean $isCurrent;
                                    private /* synthetic */ long $accent;
                                    private /* synthetic */ int $index;
                                    {
                                        void var2_2;
                                        void var1_1;
                                        this.$isCurrent = var1_1;
                                        this.$accent = var2_2;
                                        this.$index = $index;
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    @Composable
                                    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
                                    @FunctionKeyMeta(key=-1476534700, startOffset=3748, endOffset=4893)
                                    private void invoke(BoxScope $this$AnimeCard, Composer $composer, int $changed) {
                                        void var3_3;
                                        Intrinsics.checkNotNullParameter((Object)$this$AnimeCard, (String)"$this$AnimeCard");
                                        int $dirty = $changed;
                                        if ((var3_3 & 6) == 0) {
                                            $dirty |= $composer.changed((Object)$this$AnimeCard) ? 4 : 2;
                                        }
                                        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
                                            Modifier modifier;
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart((int)-1476534700, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.DesktopFranchiseSection.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DesktopFranchiseSection.kt:83)");
                                            }
                                            if (this.$isCurrent) {
                                                $composer.startReplaceGroup(1609856803);
                                                BoxKt.Box((Modifier)BorderKt.border-xT4_qwU((Modifier)$this$AnimeCard.matchParentSize((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)2.0f), (long)this.$accent, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f)))), (Composer)$composer, (int)0);
                                                $composer.endReplaceGroup();
                                            } else {
                                                $composer.startReplaceGroup(1610174894);
                                                $composer.endReplaceGroup();
                                            }
                                            String string2 = this.$isCurrent ? "ACTUAL" : String.valueOf(this.$index + 1);
                                            long l = Color.Companion.getWhite-0d7_KjU();
                                            long l2 = TextUnitKt.getSp((int)10);
                                            FontWeight fontWeight = FontWeight.Companion.getBlack();
                                            modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU((Modifier)PaddingKt.padding-3ABfNKs((Modifier)modifier.align((Modifier)Modifier.Companion, Alignment.Companion.getTopEnd()), (float)Dp.constructor-impl((float)6.0f)), (long)(this.$isCurrent ? this.$accent : Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (float)Dp.constructor-impl((float)8.0f), (float)Dp.constructor-impl((float)3.0f));
                                            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)1597824, (int)0, (int)262056);
                                            if (ComposerKt.isTraceInProgress()) {
                                                return;
                                            }
                                        } else {
                                            void var2_2;
                                            var2_2.skipToGroupEnd();
                                        }
                                    }
                                }, (Composer)$composer, (int)54)), $composer, 24960, 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    return;
                                }
                            } else {
                                void var1_1;
                                var1_1.skipToGroupEnd();
                            }
                        }
                    }, (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x30 | ProvidedValue.$stable));
                    $composer$iv$iv$iv.endNode();
                    var1_1.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    void var3_4;
                    var3_4.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopFranchiseSection$lambda$3(List $animes, int $currentAnimeId, Integer $focusedIndex, Function1 $onFocusIndex, Function1 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopFranchiseSectionKt.DesktopFranchiseSection($animes, (int)var1_1, (Integer)var2_2, (Function1<? super Integer, Unit>)var3_3, (Function1<? super Anime, Unit>)$onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ float access$getCARD_WIDTH$p() {
        return CARD_WIDTH;
    }
}

