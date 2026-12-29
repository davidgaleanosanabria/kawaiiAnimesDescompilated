/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.FlowLayoutKt
 *  androidx.compose.foundation.layout.FlowRowScope
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.StarKt
 *  androidx.compose.material.icons.filled.VisibilityKt
 *  androidx.compose.material3.MaterialTheme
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
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.semantics.SemanticsModifierKt
 *  androidx.compose.ui.semantics.SemanticsPropertiesKt
 *  androidx.compose.ui.semantics.SemanticsPropertyReceiver
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.StarKt;
import androidx.compose.material.icons.filled.VisibilityKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.components.AnimeIconKt;
import com.darkdeveloper.kawaiianimes.ui.util.FormatUtilsKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u00a2\u0006\u0002\u0010\b\u00a8\u0006\r"}, d2={"AnimeMetricsBadges", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "modifier", "Landroidx/compose/ui/Modifier;", "adaptiveLayout", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nAnimeMetricsBadges.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeMetricsBadges.kt\ncom/darkdeveloper/kawaiianimes/ui/components/AnimeMetricsBadgesKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,55:1\n99#2:56\n97#2,8:57\n106#2:90\n81#3,6:65\n88#3,6:80\n96#3:89\n402#4,9:71\n411#4,3:86\n1047#5,6:91\n1047#5,6:97\n*S KotlinDebug\n*F\n+ 1 AnimeMetricsBadges.kt\ncom/darkdeveloper/kawaiianimes/ui/components/AnimeMetricsBadgesKt\n*L\n52#1:56\n52#1:57,8\n52#1:90\n52#1:65,6\n52#1:80,6\n52#1:89\n52#1:71,9\n52#1:86,3\n37#1:91,6\n44#1:97,6\n*E\n"})
public final class AnimeMetricsBadgesKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1192628549, startOffset=1035, endOffset=2409)
    public static final void AnimeMetricsBadges(Anime anime, Modifier modifier, boolean adaptiveLayout, Composer $composer, int $changed, int n) {
        void var3_3;
        int $dirty;
        block26: {
            int n2;
            int n3;
            block25: {
                block24: {
                    block23: {
                        int n4;
                        int n5;
                        block22: {
                            block21: {
                                Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
                                $composer = $composer.startRestartGroup(1192628549);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
                                }
                                if ((n & 2) == 0) break block21;
                                n5 = $dirty;
                                n4 = 48;
                                break block22;
                            }
                            if (($changed & 0x30) != 0) break block23;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)modifier) ? 32 : 16;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 4) == 0) break block24;
                    n3 = $dirty;
                    n2 = 384;
                    break block25;
                }
                if (($changed & 0x180) != 0) break block26;
                n3 = $dirty;
                n2 = $composer.changed(adaptiveLayout) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if ((n & 4) != 0) {
                adaptiveLayout = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1192628549, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.AnimeMetricsBadges (AnimeMetricsBadges.kt:26)");
            }
            String score = String.valueOf(anime.getVoteAverage());
            String views = FormatUtilsKt.compactDecimalFormat(anime.getViews());
            Object[] objectArray = new Object[1];
            Object[] objectArray2 = objectArray;
            objectArray[0] = score;
            String scoreDescription = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAnime_score_badge(Res.string.INSTANCE), (Object[])objectArray2, (Composer)$composer, (int)0);
            Object[] objectArray3 = new Object[1];
            objectArray2 = objectArray3;
            objectArray3[0] = views;
            String viewsDescription = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAnime_views_badge(Res.string.INSTANCE), (Object[])objectArray2, (Composer)$composer, (int)0);
            Function2 badges = (Function2)ComposableLambdaKt.rememberComposableLambda((int)481366043, (boolean)true, (arg_0, arg_1) -> AnimeMetricsBadgesKt.AnimeMetricsBadges$lambda$0(score, scoreDescription, adaptiveLayout, views, viewsDescription, arg_0, arg_1), (Composer)$composer, (int)54);
            if (adaptiveLayout) {
                $composer.startReplaceGroup(1628684594);
                FlowLayoutKt.FlowRow((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (Arrangement.Horizontal)((Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween()), null, null, (int)0, (int)0, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1752296763, (boolean)true, (arg_0, arg_1, arg_2) -> AnimeMetricsBadgesKt.AnimeMetricsBadges$lambda$1(badges, arg_0, arg_1, arg_2), (Composer)$composer, (int)54)), (Composer)$composer, (int)1572912, (int)60);
                $composer.endReplaceGroup();
            } else {
                void $composer2;
                void measurePolicy$iv$iv;
                void modifier$iv$iv;
                void horizontalArrangement$iv;
                $composer.startReplaceGroup(1628888946);
                score = SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null);
                views = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                Composer $composer$iv = $composer;
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)6);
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
                RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
                badges.invoke((Object)$composer2, (Object)6);
                $composer$iv$iv$iv.endNode();
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            Anime anime2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AnimeMetricsBadgesKt.AnimeMetricsBadges$lambda$3(anime2, (Modifier)var1_1, (boolean)var2_2, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeMetricsBadges$lambda$0$0$0(String $scoreDescription, SemanticsPropertyReceiver $this$semantics) {
        String string2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$semantics, (String)"$this$semantics");
        SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver)var1_1, (String)string2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit AnimeMetricsBadges$lambda$0$1$0(String $viewsDescription, SemanticsPropertyReceiver $this$semantics) {
        String string2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$semantics, (String)"$this$semantics");
        SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver)var1_1, (String)string2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=481366043, startOffset=1447, endOffset=2066)
    private static final Unit AnimeMetricsBadges$lambda$0(String $score, String $scoreDescription, boolean $adaptiveLayout, String $views, String $viewsDescription, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var2_2;
            Object object;
            String string2;
            void var3_3;
            Object object2;
            Function1 value$iv;
            long l;
            Modifier modifier;
            String $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)481366043, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.AnimeMetricsBadges.<anonymous> (AnimeMetricsBadges.kt:32)");
            }
            ImageVector imageVector = StarKt.getStar((Icons.Filled)Icons.INSTANCE.getDefault());
            long l2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSecondary-0d7_KjU();
            Object object3 = $score;
            Modifier modifier2 = (Modifier)Modifier.Companion;
            boolean bl = true;
            $score = $composer;
            boolean invalid$iv2 = $composer.changed((Object)$scoreDescription);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                modifier = modifier2;
                it$iv = object3;
                l = l2;
                ImageVector invalid$iv2 = imageVector;
                $scoreDescription = arg_0 -> AnimeMetricsBadgesKt.AnimeMetricsBadges$lambda$0$0$0($scoreDescription, arg_0);
                imageVector = invalid$iv2;
                l2 = l;
                object3 = it$iv;
                modifier2 = modifier;
                bl = true;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            $this$cache$iv = (Function1)object2;
            AnimeIconKt.AnimeIcon-8V94_ZQ(imageVector, l2, (String)object3, SemanticsModifierKt.semantics((Modifier)modifier2, (boolean)bl, (Function1)$this$cache$iv), $adaptiveLayout, $composer, 0, 0);
            ImageVector imageVector2 = VisibilityKt.getVisibility((Icons.Filled)Icons.INSTANCE.getDefault());
            long l3 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
            Object object4 = var3_3;
            Modifier modifier3 = (Modifier)Modifier.Companion;
            boolean bl2 = true;
            $this$cache$iv = $composer;
            boolean invalid$iv3 = $composer.changed((Object)$viewsDescription);
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv3 || it$iv == Composer.Companion.getEmpty()) {
                void var1_1;
                modifier = modifier3;
                it$iv = object4;
                l = l3;
                ImageVector imageVector3 = imageVector2;
                value$iv = arg_0 -> AnimeMetricsBadgesKt.AnimeMetricsBadges$lambda$0$1$0($viewsDescription, arg_0);
                imageVector2 = imageVector3;
                l3 = l;
                object4 = it$iv;
                modifier3 = modifier;
                bl2 = true;
                string2.updateRememberedValue((Object)value$iv);
                object = var1_1;
            } else {
                object = it$iv;
            }
            string2 = (Function1)object;
            AnimeIconKt.AnimeIcon-8V94_ZQ(imageVector2, l3, (String)object4, SemanticsModifierKt.semantics((Modifier)modifier3, (boolean)bl2, (Function1)string2), (boolean)var2_2, $composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1752296763, startOffset=2276, endOffset=2288)
    private static final Unit AnimeMetricsBadges$lambda$1(Function2 $badges, FlowRowScope $this$FlowRow, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$FlowRow, (String)"$this$FlowRow");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            Function2 function2;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)-1752296763, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.AnimeMetricsBadges.<anonymous> (AnimeMetricsBadges.kt:49)");
            }
            function2.invoke((Object)$composer, (Object)6);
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
    private static final Unit AnimeMetricsBadges$lambda$3(Anime $anime, Modifier $modifier, boolean $adaptiveLayout, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AnimeMetricsBadgesKt.AnimeMetricsBadges($anime, (Modifier)var1_1, (boolean)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)), $$default);
        return Unit.INSTANCE;
    }
}

