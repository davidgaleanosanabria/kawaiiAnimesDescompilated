/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.ArrowDropDownKt
 *  androidx.compose.material.icons.rounded.ArrowDropUpKt
 *  androidx.compose.material3.IconButtonKt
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
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.ArrowDropDownKt;
import androidx.compose.material.icons.rounded.ArrowDropUpKt;
import androidx.compose.material3.IconButtonKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\u001a3\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u000b\u00b2\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002"}, d2={"AnimeOverview", "", "overview", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "expanded", ""})
@SourceDebugExtension(value={"SMAP\nAnimeOverview.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeOverview.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/AnimeOverviewKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,78:1\n1047#2,6:79\n1047#2,6:120\n142#3:85\n142#3:86\n142#3:119\n142#3:133\n70#4:87\n67#4,9:88\n77#4:129\n81#5,6:97\n88#5,6:112\n96#5:128\n402#6,9:103\n411#6:118\n412#6,2:126\n85#7:130\n117#7,2:131\n*S KotlinDebug\n*F\n+ 1 AnimeOverview.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/AnimeOverviewKt\n*L\n44#1:79,6\n66#1:120,6\n49#1:85\n51#1:86\n63#1:119\n73#1:133\n46#1:87\n46#1:88,9\n46#1:129\n46#1:97,6\n46#1:112,6\n46#1:128\n46#1:103,9\n46#1:118\n46#1:126,2\n44#1:130\n44#1:131,2\n*E\n"})
public final class AnimeOverviewKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-296075142, startOffset=1433, endOffset=2771)
    private static void AnimeOverview(String overview, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block22: {
            int n2;
            int n3;
            block21: {
                block20: {
                    $composer = $composer.startRestartGroup(-296075142);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)overview) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block20;
                    n3 = $dirty;
                    n2 = 48;
                    break block21;
                }
                if (($changed & 0x30) != 0) break block22;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Object object;
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            MutableState mutableState;
            Object object2;
            CharSequence charSequence;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-296075142, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeOverview (AnimeOverview.kt:40)");
            }
            if ((charSequence = (CharSequence)overview) == null || StringsKt.isBlank((CharSequence)charSequence)) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeOverviewKt.AnimeOverview$lambda$0(overview, modifier, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            MutableState expanded$delegate = mutableState = (MutableState)object2;
            mutableState = PaddingKt.padding-qDBjuR0((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f)))), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurface-0d7_KjU(), null, (int)2, null), (float)Dp.constructor-impl((float)12.0f), (float)Dp.constructor-impl((float)12.0f), (float)Dp.constructor-impl((float)12.0f), (float)Dp.constructor-impl((float)0.0f));
            Composer $composer$iv = $composer;
            $this$cache$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
            $this$cache$iv = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv22 = $composer$iv$iv.getCurrentCompositionLocalMap();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv22, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope $this$AnimeOverview_u24lambda_u244 = (BoxScope)BoxScopeInstance.INSTANCE;
            String string2 = overview;
            int localMap$iv$iv22 = AnimeOverviewKt.AnimeOverview$lambda$2((MutableState<Boolean>)expanded$delegate) ? Integer.MAX_VALUE : 4;
            int n4 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodyMedium(), (long)0L, (long)Dimens.INSTANCE.overviewTextSize-5XXgJZs((Composer)$composer2, 6), null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
            long l = Color.Companion.getGray-0d7_KjU();
            int n5 = TextAlign.Companion.getJustify-e0LSkKk();
            Modifier modifier2 = PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)0.0f, (float)0.0f, (float)Dp.constructor-impl((float)40.0f), (int)7, null);
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier2, (long)l, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n5), (long)0L, (int)n4, (boolean)false, (int)localMap$iv$iv22, (int)4, null, (TextStyle)textStyle, (Composer)$composer2, (int)(0x1B0 | 0xE & $dirty), (int)196992, (int)76792);
            void $this$cache$iv2 = $composer2;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Function0 value$iv = () -> AnimeOverviewKt.AnimeOverview$lambda$4$0$0(expanded$delegate);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv2;
            }
            string2 = (Function0)object;
            IconButtonKt.IconButton((Function0)string2, (Modifier)$this$AnimeOverview_u24lambda_u244.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomCenter()), (boolean)false, null, null, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)448963614, (boolean)true, (arg_0, arg_1) -> AnimeOverviewKt.AnimeOverview$lambda$4$1(expanded$delegate, arg_0, arg_1), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)1572870, (int)60);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            String string3;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeOverviewKt.AnimeOverview$lambda$5(string3, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    private static final boolean AnimeOverview$lambda$2(MutableState<Boolean> $expanded$delegate) {
        State state2 = (State)$expanded$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void AnimeOverview$lambda$3(MutableState<Boolean> $expanded$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeOverview$lambda$0(String $overview, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AnimeOverviewKt.AnimeOverview($overview, (Modifier)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    private static final Unit AnimeOverview$lambda$4$0$0(MutableState $expanded$delegate) {
        MutableState mutableState = $expanded$delegate;
        boolean bl = !AnimeOverviewKt.AnimeOverview$lambda$2((MutableState<Boolean>)mutableState);
        MutableState mutableState2 = mutableState;
        mutableState2 = mutableState;
        Boolean bl2 = bl;
        mutableState2.setValue((Object)bl2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=448963614, startOffset=2424, endOffset=2763)
    private static final Unit AnimeOverview$lambda$4$1(MutableState $expanded$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Object object;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)448963614, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.anime.components.AnimeOverview.<anonymous>.<anonymous> (AnimeOverview.kt:68)");
            }
            ImageVector imageVector = AnimeOverviewKt.AnimeOverview$lambda$2((MutableState<Boolean>)$expanded$delegate) ? ArrowDropUpKt.getArrowDropUp((Icons.Rounded)Icons.Rounded.INSTANCE) : ArrowDropDownKt.getArrowDropDown((Icons.Rounded)Icons.Rounded.INSTANCE);
            object = AnimeOverviewKt.AnimeOverview$lambda$2((MutableState<Boolean>)object) ? "Mostrar menos" : "Mostrar m\u00e1s";
            long l = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)32.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)object, (Modifier)modifier, (long)l, (Composer)$composer, (int)384, (int)0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeOverview$lambda$5(String $overview, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AnimeOverviewKt.AnimeOverview($overview, (Modifier)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }
}

