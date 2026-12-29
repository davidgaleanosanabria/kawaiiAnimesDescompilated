package com.darkdeveloper.kawaiianimes.ui.home.component;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HomeSkeleton.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/component/HomeSkeletonKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00004\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u001a)\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001a1\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0004\b\u0010\u0010\u0011\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"HOME_SKELETON_TAG", "", "HomeSkeleton", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SkeletonSection", "itemWidth", "Landroidx/compose/ui/unit/Dp;", "aspectRatio", "", "SkeletonSection-kHDZbjc", "(FFLandroidx/compose/runtime/Composer;I)V", "SKELETON_ITEMS", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nHomeSkeleton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeSkeleton.kt\ncom/darkdeveloper/kawaiianimes/ui/home/component/HomeSkeletonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,62:1\n1047#2,6:63\n87#3:69\n84#3,9:70\n94#3:104\n81#4,6:79\n88#4,6:94\n96#4:103\n81#4,6:117\n88#4,6:132\n96#4:141\n402#5,9:85\n411#5,3:100\n402#5,9:123\n411#5,3:138\n142#6:105\n142#6:106\n142#6:107\n99#7:108\n97#7,8:109\n106#7:142\n*S KotlinDebug\n*F\n+ 1 HomeSkeleton.kt\ncom/darkdeveloper/kawaiianimes/ui/home/component/HomeSkeletonKt\n*L\n36#1:63,6\n32#1:69\n32#1:70,9\n32#1:104\n32#1:79,6\n32#1:94,6\n32#1:103\n51#1:117,6\n51#1:132,6\n51#1:141\n32#1:85,9\n32#1:100,3\n51#1:123,9\n51#1:138,3\n46#1:105\n49#1:106\n50#1:107\n51#1:108\n51#1:109,8\n51#1:142\n*E\n"})
public final class HomeSkeletonKt {
    private static String HOME_SKELETON_TAG = "home-skeleton";
    private static final int SKELETON_ITEMS = 4;

    private static final Unit HomeSkeleton$lambda$2(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        HomeSkeleton($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SkeletonSection_kHDZbjc$lambda$1(float $itemWidth, float $aspectRatio, int $$changed, Composer $composer, int $force) {
        m1276SkeletonSectionkHDZbjc($itemWidth, $aspectRatio, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x008e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:30:0x011a  */
    /* JADX WARN: Code duplicated, block: B:33:0x012e  */
    /* JADX WARN: Code duplicated, block: B:34:0x013a  */
    /* JADX WARN: Code duplicated, block: B:38:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:41:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:44:0x0200 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1565329087, startOffset = 1235, endOffset = 1733)
    @Composable
    public static final void HomeSkeleton(Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifierTestTag;
        boolean z2;
        Object it$iv;
        Object obj;
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(-1565329087);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 4 : 2;
            }
            if (($dirty & 3) != 2) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 1) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1565329087, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.component.HomeSkeleton (HomeSkeleton.kt:30)");
                }
                modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), "home-skeleton");
                z2 = false;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = HomeSkeletonKt::HomeSkeleton$lambda$0$0;
                    modifierTestTag = modifierTestTag;
                    z2 = false;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Modifier modifier$iv = SemanticsModifierKt.semantics$default(modifierTestTag, z2, (Function1) obj, 1, (Object) null);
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
                m1276SkeletonSectionkHDZbjc(Dimens.INSTANCE.m1843episodeItemWidthchRvn1I($composer2, 6), 1.7777778f, $composer2, 48);
                m1276SkeletonSectionkHDZbjc(Dimens.INSTANCE.m1842animeItemWidthchRvn1I($composer2, 6), 0.6666667f, $composer2, 48);
                m1276SkeletonSectionkHDZbjc(Dimens.INSTANCE.m1842animeItemWidthchRvn1I($composer2, 6), 0.6666667f, $composer2, 48);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                    return HomeSkeleton$lambda$2(r1, r2, r3, v3, v4);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if (($dirty & 3) != 2) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 1) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1565329087, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.component.HomeSkeleton (HomeSkeleton.kt:30)");
            }
            modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), "home-skeleton");
            z2 = false;
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = HomeSkeletonKt::HomeSkeleton$lambda$0$0;
                modifierTestTag = modifierTestTag;
                z2 = false;
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv2 = SemanticsModifierKt.semantics$default(modifierTestTag, z2, (Function1) obj, 1, (Object) null);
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
            m1276SkeletonSectionkHDZbjc(Dimens.INSTANCE.m1843episodeItemWidthchRvn1I($composer2, 6), 1.7777778f, $composer2, 48);
            m1276SkeletonSectionkHDZbjc(Dimens.INSTANCE.m1842animeItemWidthchRvn1I($composer2, 6), 0.6666667f, $composer2, 48);
            m1276SkeletonSectionkHDZbjc(Dimens.INSTANCE.m1842animeItemWidthchRvn1I($composer2, 6), 0.6666667f, $composer2, 48);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return HomeSkeleton$lambda$2(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final Unit HomeSkeleton$lambda$0$0(SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, "Cargando contenido");
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1840647732, startOffset = 1755, endOffset = 2389)
    @Composable
    /* JADX INFO: renamed from: SkeletonSection-kHDZbjc, reason: not valid java name */
    private static final void m1276SkeletonSectionkHDZbjc(float itemWidth, float aspectRatio, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1840647732);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(itemWidth) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(aspectRatio) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1840647732, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.home.component.SkeletonSection (HomeSkeleton.kt:44)");
            }
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
            long color = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dimens.INSTANCE.m1854sectionSpacingchRvn1I($composer2, 6)), $composer2, 0);
            SpacerKt.Spacer(BackgroundKt.background-bw27NRU(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(160.0f)), Dp.constructor-impl(22.0f)), color, shape), $composer2, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), $composer2, 6);
            Modifier modifier$iv = ClipKt.clipToBounds(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dimens.INSTANCE.m1853itemSpacingchRvn1I($composer2, 6));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 0);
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
            $composer2.startReplaceGroup(693804786);
            for (int i = 0; i < 4; i++) {
                SpacerKt.Spacer(BackgroundKt.background-bw27NRU(AspectRatioKt.aspectRatio$default(SizeKt.width-3ABfNKs(Modifier.Companion, itemWidth), aspectRatio, false, 2, (Object) null), color, shape), $composer2, 0);
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return SkeletonSection_kHDZbjc$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }
}
