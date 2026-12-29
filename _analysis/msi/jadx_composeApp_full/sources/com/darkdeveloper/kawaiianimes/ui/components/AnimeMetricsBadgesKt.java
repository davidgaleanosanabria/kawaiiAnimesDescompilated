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
import com.darkdeveloper.kawaiianimes.ui.util.FormatUtilsKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: AnimeMetricsBadges.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/AnimeMetricsBadgesKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\b¨\u0006\r"}, d2 = {"AnimeMetricsBadges", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "modifier", "Landroidx/compose/ui/Modifier;", "adaptiveLayout", "", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nAnimeMetricsBadges.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeMetricsBadges.kt\ncom/darkdeveloper/kawaiianimes/ui/components/AnimeMetricsBadgesKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,55:1\n99#2:56\n97#2,8:57\n106#2:90\n81#3,6:65\n88#3,6:80\n96#3:89\n402#4,9:71\n411#4,3:86\n1047#5,6:91\n1047#5,6:97\n*S KotlinDebug\n*F\n+ 1 AnimeMetricsBadges.kt\ncom/darkdeveloper/kawaiianimes/ui/components/AnimeMetricsBadgesKt\n*L\n52#1:56\n52#1:57,8\n52#1:90\n52#1:65,6\n52#1:80,6\n52#1:89\n52#1:71,9\n52#1:86,3\n37#1:91,6\n44#1:97,6\n*E\n"})
public final class AnimeMetricsBadgesKt {
    private static final Unit AnimeMetricsBadges$lambda$3(Anime $anime, Modifier $modifier, boolean $adaptiveLayout, int $$changed, int $$default, Composer $composer, int $force) {
        AnimeMetricsBadges($anime, $modifier, $adaptiveLayout, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:30:0x0097  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:49:0x0148  */
    /* JADX WARN: Code duplicated, block: B:50:0x0188  */
    /* JADX WARN: Code duplicated, block: B:52:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:55:0x0210  */
    /* JADX WARN: Code duplicated, block: B:56:0x021c  */
    /* JADX WARN: Code duplicated, block: B:61:0x029f  */
    /* JADX WARN: Code duplicated, block: B:64:0x02af  */
    /* JADX WARN: Code duplicated, block: B:67:0x02c2 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1192628549, startOffset = 1035, endOffset = 2409)
    @Composable
    public static final void AnimeMetricsBadges(Anime anime, Modifier modifier, boolean adaptiveLayout, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2 badges;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(anime, "anime");
        Composer $composer2 = $composer.startRestartGroup(1192628549);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(anime) : $composer2.changedInstance(anime) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if ((i & 4) != 0) {
                if (($changed & 384) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(adaptiveLayout)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                }
                if (($dirty & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 4) != 0) {
                        adaptiveLayout = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1192628549, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeMetricsBadges (AnimeMetricsBadges.kt:26)");
                    }
                    String score = String.valueOf(anime.getVoteAverage());
                    String views = FormatUtilsKt.compactDecimalFormat(anime.getViews());
                    String scoreDescription = StringResourcesKt.stringResource(String0_commonMainKt.getAnime_score_badge(Res.string.INSTANCE), new Object[]{score}, $composer2, 0);
                    String viewsDescription = StringResourcesKt.stringResource(String0_commonMainKt.getAnime_views_badge(Res.string.INSTANCE), new Object[]{views}, $composer2, 0);
                    boolean z2 = adaptiveLayout;
                    badges = ComposableLambdaKt.rememberComposableLambda(481366043, true, (v5, v6) -> {
                        return AnimeMetricsBadges$lambda$0(r2, r3, r4, r5, r6, v5, v6);
                    }, $composer2, 54);
                    if (adaptiveLayout) {
                        $composer2.startReplaceGroup(1628684594);
                        FlowLayoutKt.FlowRow(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Arrangement.INSTANCE.getSpaceBetween(), (Arrangement.Vertical) null, (Alignment.Vertical) null, 0, 0, ComposableLambdaKt.rememberComposableLambda(-1752296763, true, (v1, v2, v3) -> {
                            return AnimeMetricsBadges$lambda$1(r8, v1, v2, v3);
                        }, $composer2, 54), $composer2, 1572912, 60);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1628888946);
                        Modifier modifier$iv = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 6);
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
                        badges.invoke($composer2, 6);
                        $composer2.endNode();
                        $composer2.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier2 = modifier;
                    boolean z3 = adaptiveLayout;
                    scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                        return AnimeMetricsBadges$lambda$3(r1, r2, r3, r4, r5, v5, v6);
                    });
                }
            }
            i4 = $dirty;
            i5 = 384;
            $dirty = i4 | i5;
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    adaptiveLayout = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1192628549, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeMetricsBadges (AnimeMetricsBadges.kt:26)");
                }
                String score2 = String.valueOf(anime.getVoteAverage());
                String views2 = FormatUtilsKt.compactDecimalFormat(anime.getViews());
                String scoreDescription2 = StringResourcesKt.stringResource(String0_commonMainKt.getAnime_score_badge(Res.string.INSTANCE), new Object[]{score2}, $composer2, 0);
                String viewsDescription2 = StringResourcesKt.stringResource(String0_commonMainKt.getAnime_views_badge(Res.string.INSTANCE), new Object[]{views2}, $composer2, 0);
                boolean z4 = adaptiveLayout;
                badges = ComposableLambdaKt.rememberComposableLambda(481366043, true, (v5, v6) -> {
                    return AnimeMetricsBadges$lambda$0(r2, r3, r4, r5, r6, v5, v6);
                }, $composer2, 54);
                if (adaptiveLayout) {
                    $composer2.startReplaceGroup(1628684594);
                    FlowLayoutKt.FlowRow(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Arrangement.INSTANCE.getSpaceBetween(), (Arrangement.Vertical) null, (Alignment.Vertical) null, 0, 0, ComposableLambdaKt.rememberComposableLambda(-1752296763, true, (v1, v2, v3) -> {
                        return AnimeMetricsBadges$lambda$1(r8, v1, v2, v3);
                    }, $composer2, 54), $composer2, 1572912, 60);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1628888946);
                    Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 6);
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
                    badges.invoke($composer2, 6);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                boolean z5 = adaptiveLayout;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return AnimeMetricsBadges$lambda$3(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if ((i & 4) != 0) {
            if (($changed & 384) == 0) {
                i4 = $dirty;
                if ($composer2.changed(adaptiveLayout)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 4) != 0) {
                    adaptiveLayout = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1192628549, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeMetricsBadges (AnimeMetricsBadges.kt:26)");
                }
                String score3 = String.valueOf(anime.getVoteAverage());
                String views3 = FormatUtilsKt.compactDecimalFormat(anime.getViews());
                String scoreDescription3 = StringResourcesKt.stringResource(String0_commonMainKt.getAnime_score_badge(Res.string.INSTANCE), new Object[]{score3}, $composer2, 0);
                String viewsDescription3 = StringResourcesKt.stringResource(String0_commonMainKt.getAnime_views_badge(Res.string.INSTANCE), new Object[]{views3}, $composer2, 0);
                boolean z6 = adaptiveLayout;
                badges = ComposableLambdaKt.rememberComposableLambda(481366043, true, (v5, v6) -> {
                    return AnimeMetricsBadges$lambda$0(r2, r3, r4, r5, r6, v5, v6);
                }, $composer2, 54);
                if (adaptiveLayout) {
                    $composer2.startReplaceGroup(1628684594);
                    FlowLayoutKt.FlowRow(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Arrangement.INSTANCE.getSpaceBetween(), (Arrangement.Vertical) null, (Alignment.Vertical) null, 0, 0, ComposableLambdaKt.rememberComposableLambda(-1752296763, true, (v1, v2, v3) -> {
                        return AnimeMetricsBadges$lambda$1(r8, v1, v2, v3);
                    }, $composer2, 54), $composer2, 1572912, 60);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1628888946);
                    Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 6);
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
                    badges.invoke($composer2, 6);
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                boolean z7 = adaptiveLayout;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return AnimeMetricsBadges$lambda$3(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i4 = $dirty;
        i5 = 384;
        $dirty = i4 | i5;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 4) != 0) {
                adaptiveLayout = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1192628549, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeMetricsBadges (AnimeMetricsBadges.kt:26)");
            }
            String score4 = String.valueOf(anime.getVoteAverage());
            String views4 = FormatUtilsKt.compactDecimalFormat(anime.getViews());
            String scoreDescription4 = StringResourcesKt.stringResource(String0_commonMainKt.getAnime_score_badge(Res.string.INSTANCE), new Object[]{score4}, $composer2, 0);
            String viewsDescription4 = StringResourcesKt.stringResource(String0_commonMainKt.getAnime_views_badge(Res.string.INSTANCE), new Object[]{views4}, $composer2, 0);
            boolean z8 = adaptiveLayout;
            badges = ComposableLambdaKt.rememberComposableLambda(481366043, true, (v5, v6) -> {
                return AnimeMetricsBadges$lambda$0(r2, r3, r4, r5, r6, v5, v6);
            }, $composer2, 54);
            if (adaptiveLayout) {
                $composer2.startReplaceGroup(1628684594);
                FlowLayoutKt.FlowRow(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Arrangement.INSTANCE.getSpaceBetween(), (Arrangement.Vertical) null, (Alignment.Vertical) null, 0, 0, ComposableLambdaKt.rememberComposableLambda(-1752296763, true, (v1, v2, v3) -> {
                    return AnimeMetricsBadges$lambda$1(r8, v1, v2, v3);
                }, $composer2, 54), $composer2, 1572912, 60);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1628888946);
                Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 6);
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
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
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope4 = RowScopeInstance.INSTANCE;
                badges.invoke($composer2, 6);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            boolean z9 = adaptiveLayout;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return AnimeMetricsBadges$lambda$3(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 481366043, startOffset = 1447, endOffset = 2066)
    @Composable
    private static final Unit AnimeMetricsBadges$lambda$0(String $score, String $scoreDescription, boolean $adaptiveLayout, String $views, String $viewsDescription, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(481366043, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeMetricsBadges.<anonymous> (AnimeMetricsBadges.kt:32)");
            }
            ImageVector star = StarKt.getStar(Icons.INSTANCE.getDefault());
            long j = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSecondary-0d7_KjU();
            String str = $score;
            Modifier modifier = Modifier.Companion;
            boolean z = true;
            boolean invalid$iv = $composer.changed($scoreDescription);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v1) -> {
                    return AnimeMetricsBadges$lambda$0$0$0(r0, v1);
                };
                star = star;
                j = j;
                str = str;
                modifier = modifier;
                z = true;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            AnimeIconKt.m944AnimeIcon8V94_ZQ(star, j, str, SemanticsModifierKt.semantics(modifier, z, (Function1) obj), $adaptiveLayout, $composer, 0, 0);
            ImageVector visibility = VisibilityKt.getVisibility(Icons.INSTANCE.getDefault());
            long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getError-0d7_KjU();
            String str2 = $views;
            Modifier modifier2 = Modifier.Companion;
            boolean z2 = true;
            boolean invalid$iv2 = $composer.changed($viewsDescription);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v1) -> {
                    return AnimeMetricsBadges$lambda$0$1$0(r0, v1);
                };
                visibility = visibility;
                j2 = j2;
                str2 = str2;
                modifier2 = modifier2;
                z2 = true;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            AnimeIconKt.m944AnimeIcon8V94_ZQ(visibility, j2, str2, SemanticsModifierKt.semantics(modifier2, z2, (Function1) obj2), $adaptiveLayout, $composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit AnimeMetricsBadges$lambda$0$0$0(String $scoreDescription, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $scoreDescription);
        return Unit.INSTANCE;
    }

    private static final Unit AnimeMetricsBadges$lambda$0$1$0(String $viewsDescription, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $viewsDescription);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1752296763, startOffset = 2276, endOffset = 2288)
    @Composable
    private static final Unit AnimeMetricsBadges$lambda$1(Function2 $badges, FlowRowScope $this$FlowRow, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1752296763, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeMetricsBadges.<anonymous> (AnimeMetricsBadges.kt:49)");
            }
            $badges.invoke($composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
