package com.darkdeveloper.kawaiianimes.ui.anime.components;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CalendarMonthKt;
import androidx.compose.material.icons.filled.InsertChartKt;
import androidx.compose.material.icons.filled.StarKt;
import androidx.compose.material.icons.filled.VisibilityKt;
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
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.utils.AnimeFunctionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ButtonsInformation.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/anime/components/ButtonsInformationKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001aK\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002¨\u0006\u0019"}, d2 = {"ButtonsInformation", "", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ButtonInformation", "imageVector", "Landroidx/compose/ui/graphics/vector/ImageVector;", "text", "", "iconSize", "Landroidx/compose/ui/unit/Dp;", "textSize", "Landroidx/compose/ui/unit/TextUnit;", "ButtonInformation-9rvQ_fM", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;FJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "formatViews", "views", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nButtonsInformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ButtonsInformation.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/ButtonsInformationKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,116:1\n99#2:117\n96#2,9:118\n106#2:152\n81#3,6:127\n88#3,6:142\n96#3:151\n81#3,6:163\n88#3,6:178\n96#3:188\n402#4,9:133\n411#4,3:148\n402#4,9:169\n411#4:184\n412#4,2:186\n87#5:153\n84#5,9:154\n94#5:189\n142#6:185\n*S KotlinDebug\n*F\n+ 1 ButtonsInformation.kt\ncom/darkdeveloper/kawaiianimes/ui/anime/components/ButtonsInformationKt\n*L\n46#1:117\n46#1:118,9\n46#1:152\n46#1:127,6\n46#1:142,6\n46#1:151\n92#1:163,6\n92#1:178,6\n92#1:188\n46#1:133,9\n46#1:148,3\n92#1:169,9\n92#1:184\n92#1:186,2\n92#1:153\n92#1:154,9\n92#1:189\n101#1:185\n*E\n"})
public final class ButtonsInformationKt {
    private static final Unit ButtonInformation_9rvQ_fM$lambda$1(ImageVector $imageVector, String $text, float $iconSize, long $textSize, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        m770ButtonInformation9rvQ_fM($imageVector, $text, $iconSize, $textSize, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:54:0x0180  */
    /* JADX WARN: Code duplicated, block: B:57:0x0194  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x0275  */
    /* JADX WARN: Code duplicated, block: B:65:0x0287  */
    /* JADX WARN: Code duplicated, block: B:68:0x029d A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1939886050, startOffset = 2988, endOffset = 3569)
    @Composable
    /* JADX INFO: renamed from: ButtonInformation-9rvQ_fM, reason: not valid java name */
    private static final void m770ButtonInformation9rvQ_fM(ImageVector imageVector, String text, float iconSize, long textSize, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(1939886050);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(imageVector) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(text) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(iconSize) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(textSize) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 16384 : 8192;
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1939886050, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.ButtonInformation (ButtonsInformation.kt:90)");
                }
                Modifier modifier$iv = modifier;
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                int $changed$iv = 384 | (14 & ($dirty >> 12));
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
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
                IconKt.Icon-ww6aTOc(imageVector, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), 0L, $composer2, 48 | (14 & $dirty), 8);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(text, (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, textSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384 | (14 & ($dirty >> 3)) | (57344 & ($dirty << 3)), 0, 262122);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return ButtonInformation_9rvQ_fM$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 16) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1939886050, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.ButtonInformation (ButtonsInformation.kt:90)");
            }
            Modifier modifier$iv2 = modifier;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
            int $changed$iv2 = 384 | (14 & ($dirty >> 12));
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv2, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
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
            IconKt.Icon-ww6aTOc(imageVector, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), 0L, $composer2, 48 | (14 & $dirty), 8);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(text, (Modifier) null, Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, textSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384 | (14 & ($dirty >> 3)) | (57344 & ($dirty << 3)), 0, 262122);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return ButtonInformation_9rvQ_fM$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final String formatViews(long views) {
        if (views >= 1000000) {
            return ((views / 100000) / 10.0d) + "M";
        }
        return views >= 1000 ? ((views / 100) / 10.0d) + "K" : String.valueOf(views);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x0134  */
    /* JADX WARN: Code duplicated, block: B:39:0x0148  */
    /* JADX WARN: Code duplicated, block: B:40:0x0154  */
    /* JADX WARN: Code duplicated, block: B:43:0x0213  */
    /* JADX WARN: Code duplicated, block: B:44:0x021a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0222  */
    /* JADX WARN: Code duplicated, block: B:48:0x0235  */
    /* JADX WARN: Code duplicated, block: B:51:0x027f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0292  */
    /* JADX WARN: Code duplicated, block: B:54:0x029b  */
    /* JADX WARN: Code duplicated, block: B:55:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:62:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:65:0x02fe A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1960580839, startOffset = 1537, endOffset = 2966)
    @Composable
    private static void ButtonsInformation(Anime anime, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float iconSize;
        long textSize;
        Function0 factory$iv$iv$iv;
        RowScope $this$ButtonsInformation_u24lambda_u240;
        long j;
        String aired;
        String strTake;
        String year;
        long j2;
        String strValueOf;
        Intrinsics.checkNotNullParameter(anime, "anime");
        Composer $composer2 = $composer.startRestartGroup(1960580839);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(anime) : $composer2.changedInstance(anime) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 32 : 16;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1960580839, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.ButtonsInformation (ButtonsInformation.kt:40)");
                }
                iconSize = Dimens.INSTANCE.m1864animeStatsIconSizechRvn1I($composer2, 6);
                textSize = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs($composer2, 6);
                float verticalPadding = Dimens.INSTANCE.m1865animeStatsVerticalPaddingchRvn1I($composer2, 6);
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), 0.0f, verticalPadding, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 0);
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
                $this$ButtonsInformation_u24lambda_u240 = RowScopeInstance.INSTANCE;
                m770ButtonInformation9rvQ_fM(StarKt.getStar(Icons.Filled.INSTANCE), String.valueOf(((double) ((int) (anime.getVoteAverage() * 10.0d))) / 10.0d), iconSize, textSize, RowScope.weight$default($this$ButtonsInformation_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0, 0);
                j = textSize;
                m770ButtonInformation9rvQ_fM(InsertChartKt.getInsertChart(Icons.Filled.INSTANCE), AnimeFunctionsKt.getStatusAnime(anime.getStatus()), iconSize, j, RowScope.weight$default($this$ButtonsInformation_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0, 0);
                aired = anime.getAired();
                if (aired != null) {
                    strTake = StringsKt.take(aired, 4);
                } else {
                    strTake = null;
                }
                year = strTake;
                if (strTake == null) {
                    $composer2.startReplaceGroup(-804640119);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-804640118);
                    j = textSize;
                    m770ButtonInformation9rvQ_fM(CalendarMonthKt.getCalendarMonth(Icons.Filled.INSTANCE), year, iconSize, j, RowScope.weight$default($this$ButtonsInformation_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0, 0);
                    $composer2.endReplaceGroup();
                }
                ImageVector visibility = VisibilityKt.getVisibility(Icons.Filled.INSTANCE);
                j2 = j;
                if (anime.getViews() >= 1000000) {
                    strValueOf = ((j2 / 100000) / 10.0d) + "M";
                } else if (j2 >= 1000) {
                    strValueOf = ((j2 / 100) / 10.0d) + "K";
                } else {
                    strValueOf = String.valueOf(j2);
                }
                m770ButtonInformation9rvQ_fM(visibility, strValueOf, iconSize, textSize, RowScope.weight$default($this$ButtonsInformation_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0, 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return ButtonsInformation$lambda$1(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1960580839, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.ButtonsInformation (ButtonsInformation.kt:40)");
            }
            iconSize = Dimens.INSTANCE.m1864animeStatsIconSizechRvn1I($composer2, 6);
            textSize = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs($composer2, 6);
            float verticalPadding2 = Dimens.INSTANCE.m1865animeStatsVerticalPaddingchRvn1I($composer2, 6);
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), 0.0f, verticalPadding2, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 0);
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
            $this$ButtonsInformation_u24lambda_u240 = RowScopeInstance.INSTANCE;
            m770ButtonInformation9rvQ_fM(StarKt.getStar(Icons.Filled.INSTANCE), String.valueOf(((double) ((int) (anime.getVoteAverage() * 10.0d))) / 10.0d), iconSize, textSize, RowScope.weight$default($this$ButtonsInformation_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0, 0);
            j = textSize;
            m770ButtonInformation9rvQ_fM(InsertChartKt.getInsertChart(Icons.Filled.INSTANCE), AnimeFunctionsKt.getStatusAnime(anime.getStatus()), iconSize, j, RowScope.weight$default($this$ButtonsInformation_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0, 0);
            aired = anime.getAired();
            if (aired != null) {
                strTake = StringsKt.take(aired, 4);
            } else {
                strTake = null;
            }
            year = strTake;
            if (strTake == null) {
                $composer2.startReplaceGroup(-804640119);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-804640118);
                j = textSize;
                m770ButtonInformation9rvQ_fM(CalendarMonthKt.getCalendarMonth(Icons.Filled.INSTANCE), year, iconSize, j, RowScope.weight$default($this$ButtonsInformation_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0, 0);
                $composer2.endReplaceGroup();
            }
            ImageVector visibility2 = VisibilityKt.getVisibility(Icons.Filled.INSTANCE);
            j2 = j;
            if (anime.getViews() >= 1000000) {
                strValueOf = ((j2 / 100000) / 10.0d) + "M";
            } else if (j2 >= 1000) {
                strValueOf = ((j2 / 100) / 10.0d) + "K";
            } else {
                strValueOf = String.valueOf(j2);
            }
            m770ButtonInformation9rvQ_fM(visibility2, strValueOf, iconSize, textSize, RowScope.weight$default($this$ButtonsInformation_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0, 0);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return ButtonsInformation$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:25:0x0089  */
    /* JADX WARN: Code duplicated, block: B:28:0x0096  */
    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:36:0x0145  */
    /* JADX WARN: Code duplicated, block: B:39:0x0159  */
    /* JADX WARN: Code duplicated, block: B:40:0x0165  */
    /* JADX WARN: Code duplicated, block: B:43:0x0224  */
    /* JADX WARN: Code duplicated, block: B:44:0x022b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0233  */
    /* JADX WARN: Code duplicated, block: B:48:0x0246  */
    /* JADX WARN: Code duplicated, block: B:51:0x0290  */
    /* JADX WARN: Code duplicated, block: B:52:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:54:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:55:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:62:0x02fe  */
    private static final Unit ButtonsInformation$lambda$1(Anime $anime, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float fM1864animeStatsIconSizechRvn1I;
        long jM1859subtitleTextSize5XXgJZs;
        Function0 constructor;
        RowScope rowScope;
        long j;
        String aired;
        String strTake;
        String str;
        long j2;
        String strValueOf;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        Modifier modifier = $modifier;
        Intrinsics.checkNotNullParameter($anime, "anime");
        Composer composerStartRestartGroup = $composer.startRestartGroup(1960580839);
        int i3 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i3 |= (iUpdateChangedFlags & 8) == 0 ? composerStartRestartGroup.changed($anime) : composerStartRestartGroup.changedInstance($anime) ? 4 : 2;
        }
        if (($$default & 2) == 0) {
            if ((iUpdateChangedFlags & 48) == 0) {
                i = i3;
                i2 = composerStartRestartGroup.changed(modifier) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (($$default & 2) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1960580839, i3, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.ButtonsInformation (ButtonsInformation.kt:40)");
                }
                fM1864animeStatsIconSizechRvn1I = Dimens.INSTANCE.m1864animeStatsIconSizechRvn1I(composerStartRestartGroup, 6);
                jM1859subtitleTextSize5XXgJZs = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs(composerStartRestartGroup, 6);
                Modifier modifier2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), 0.0f, Dimens.INSTANCE.m1865animeStatsVerticalPaddingchRvn1I(composerStartRestartGroup, 6), 1, (Object) null);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), composerStartRestartGroup, 0);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier2);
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
                rowScope = RowScopeInstance.INSTANCE;
                m770ButtonInformation9rvQ_fM(StarKt.getStar(Icons.Filled.INSTANCE), String.valueOf(((double) ((int) ($anime.getVoteAverage() * 10.0d))) / 10.0d), fM1864animeStatsIconSizechRvn1I, jM1859subtitleTextSize5XXgJZs, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, 0, 0);
                j = jM1859subtitleTextSize5XXgJZs;
                m770ButtonInformation9rvQ_fM(InsertChartKt.getInsertChart(Icons.Filled.INSTANCE), AnimeFunctionsKt.getStatusAnime($anime.getStatus()), fM1864animeStatsIconSizechRvn1I, j, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, 0, 0);
                aired = $anime.getAired();
                if (aired != null) {
                    strTake = StringsKt.take(aired, 4);
                } else {
                    strTake = null;
                }
                str = strTake;
                if (strTake == null) {
                    composerStartRestartGroup.startReplaceGroup(-804640119);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-804640118);
                    j = jM1859subtitleTextSize5XXgJZs;
                    m770ButtonInformation9rvQ_fM(CalendarMonthKt.getCalendarMonth(Icons.Filled.INSTANCE), str, fM1864animeStatsIconSizechRvn1I, j, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, 0, 0);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ImageVector visibility = VisibilityKt.getVisibility(Icons.Filled.INSTANCE);
                j2 = j;
                if ($anime.getViews() >= 1000000) {
                    strValueOf = ((j2 / 100000) / 10.0d) + "M";
                } else if (j2 >= 1000) {
                    strValueOf = ((j2 / 100) / 10.0d) + "K";
                } else {
                    strValueOf = String.valueOf(j2);
                }
                m770ButtonInformation9rvQ_fM(visibility, strValueOf, fM1864animeStatsIconSizechRvn1I, jM1859subtitleTextSize5XXgJZs, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return ButtonsInformation$lambda$1(r1, r2, r3, r4, v4, v5);
                });
            }
            return Unit.INSTANCE;
        }
        i = i3;
        i2 = 48;
        i3 = i | i2;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (($$default & 2) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1960580839, i3, -1, "com.darkdeveloper.kawaiianimes.ui.anime.components.ButtonsInformation (ButtonsInformation.kt:40)");
            }
            fM1864animeStatsIconSizechRvn1I = Dimens.INSTANCE.m1864animeStatsIconSizechRvn1I(composerStartRestartGroup, 6);
            jM1859subtitleTextSize5XXgJZs = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs(composerStartRestartGroup, 6);
            Modifier modifier4 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), 0.0f, Dimens.INSTANCE.m1865animeStatsVerticalPaddingchRvn1I(composerStartRestartGroup, 6), 1, (Object) null);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), composerStartRestartGroup, 0);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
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
            rowScope = RowScopeInstance.INSTANCE;
            m770ButtonInformation9rvQ_fM(StarKt.getStar(Icons.Filled.INSTANCE), String.valueOf(((double) ((int) ($anime.getVoteAverage() * 10.0d))) / 10.0d), fM1864animeStatsIconSizechRvn1I, jM1859subtitleTextSize5XXgJZs, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, 0, 0);
            j = jM1859subtitleTextSize5XXgJZs;
            m770ButtonInformation9rvQ_fM(InsertChartKt.getInsertChart(Icons.Filled.INSTANCE), AnimeFunctionsKt.getStatusAnime($anime.getStatus()), fM1864animeStatsIconSizechRvn1I, j, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, 0, 0);
            aired = $anime.getAired();
            if (aired != null) {
                strTake = StringsKt.take(aired, 4);
            } else {
                strTake = null;
            }
            str = strTake;
            if (strTake == null) {
                composerStartRestartGroup.startReplaceGroup(-804640119);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-804640118);
                j = jM1859subtitleTextSize5XXgJZs;
                m770ButtonInformation9rvQ_fM(CalendarMonthKt.getCalendarMonth(Icons.Filled.INSTANCE), str, fM1864animeStatsIconSizechRvn1I, j, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, 0, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            ImageVector visibility2 = VisibilityKt.getVisibility(Icons.Filled.INSTANCE);
            j2 = j;
            if ($anime.getViews() >= 1000000) {
                strValueOf = ((j2 / 100000) / 10.0d) + "M";
            } else if (j2 >= 1000) {
                strValueOf = ((j2 / 100) / 10.0d) + "K";
            } else {
                strValueOf = String.valueOf(j2);
            }
            m770ButtonInformation9rvQ_fM(visibility2, strValueOf, fM1864animeStatsIconSizechRvn1I, jM1859subtitleTextSize5XXgJZs, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composerStartRestartGroup, 0, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return ButtonsInformation$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
        return Unit.INSTANCE;
    }
}
