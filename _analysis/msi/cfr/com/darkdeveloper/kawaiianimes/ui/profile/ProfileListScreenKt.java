/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.AspectRatioKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.AppBarKt
 *  androidx.compose.material3.IconButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.material3.TopAppBarColors
 *  androidx.compose.material3.TopAppBarDefaults
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.lifecycle.compose.FlowExtKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.components.ImagePlaceholderKt;
import com.darkdeveloper.kawaiianimes.ui.components.ListGenericWithFiltersKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ComposableSingletons$ProfileListScreenKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListViewModel;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\t\u001a5\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u00a2\u0006\u0002\u0010\u0012\u00a8\u0006\u0013\u00b2\u0006\u0010\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015X\u008a\u0084\u0002"}, d2={"SharedProfileListScreen", "", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel;", "onAnimeClick", "Lkotlin/Function1;", "", "onBack", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ProfileAnimeGridItem", "anime", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "onClick", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "items", ""})
@SourceDebugExtension(value={"SMAP\nProfileListScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileListScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileListScreenKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,199:1\n70#2:200\n67#2,9:201\n70#2:264\n68#2,8:265\n77#2:332\n77#2:406\n81#3,6:210\n88#3,6:225\n81#3,6:242\n88#3,6:257\n81#3,6:273\n88#3,6:288\n81#3,6:303\n88#3,6:318\n96#3:327\n96#3:331\n81#3,6:343\n88#3,6:358\n96#3:397\n96#3:401\n96#3:405\n81#3,6:417\n88#3,6:432\n96#3:442\n402#4,9:216\n411#4:231\n402#4,9:248\n411#4:263\n402#4,9:279\n411#4:294\n402#4,9:309\n411#4,3:324\n412#4,2:329\n402#4,9:349\n411#4:364\n412#4,2:395\n412#4,2:399\n412#4,2:403\n402#4,9:423\n411#4:438\n412#4,2:440\n87#5:232\n84#5,9:233\n87#5,6:297\n94#5:328\n87#5:333\n84#5,9:334\n94#5:398\n94#5:402\n87#5:407\n84#5,9:408\n94#5:443\n142#6:295\n142#6:296\n142#6:439\n1047#7,6:365\n1047#7,6:371\n1047#7,6:377\n1047#7,6:383\n1047#7,6:389\n1047#7,6:445\n85#8:444\n*S KotlinDebug\n*F\n+ 1 ProfileListScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileListScreenKt\n*L\n89#1:200\n89#1:201,9\n120#1:264\n120#1:265,8\n120#1:332\n89#1:406\n89#1:210,6\n89#1:225,6\n94#1:242,6\n94#1:257,6\n120#1:273,6\n120#1:288,6\n125#1:303,6\n125#1:318,6\n125#1:327\n120#1:331\n139#1:343,6\n139#1:358,6\n139#1:397\n94#1:401\n89#1:405\n172#1:417,6\n172#1:432,6\n172#1:442\n89#1:216,9\n89#1:231\n94#1:248,9\n94#1:263\n120#1:279,9\n120#1:294\n125#1:309,9\n125#1:324,3\n120#1:329,2\n139#1:349,9\n139#1:364\n139#1:395,2\n94#1:399,2\n89#1:403,2\n172#1:423,9\n172#1:438\n172#1:440,2\n94#1:232\n94#1:233,9\n125#1:297,6\n125#1:328\n139#1:333\n139#1:334,9\n139#1:398\n94#1:402\n172#1:407\n172#1:408,9\n172#1:443\n127#1:295\n128#1:296\n195#1:439\n145#1:365,6\n146#1:371,6\n147#1:377,6\n148#1:383,6\n149#1:389,6\n154#1:445,6\n86#1:444\n*E\n"})
public final class ProfileListScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1696936700, startOffset=3149, endOffset=6166)
    private static void SharedProfileListScreen(ProfileListViewModel viewModel, Function1<? super Integer, Unit> onAnimeClick, Function0<Unit> onBack, Composer $composer, int $changed) {
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)((Object)viewModel), (String)"viewModel");
        Intrinsics.checkNotNullParameter(onAnimeClick, (String)"onAnimeClick");
        Intrinsics.checkNotNullParameter(onBack, (String)"onBack");
        $composer = $composer.startRestartGroup(1696936700);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)viewModel) : $composer.changedInstance((Object)viewModel)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onAnimeClick) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onBack) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            TopAppBarDefaults measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer3;
            Modifier measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1696936700, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.SharedProfileListScreen (ProfileListScreen.kt:84)");
            }
            State items$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getItems(), null, null, null, (Composer)$composer, (int)0, (int)7);
            ProfileListType listType = viewModel.getType();
            Modifier modifier = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getBackground-0d7_KjU(), null, (int)2, null);
            Composer $composer$iv = $composer;
            Alignment alignment = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = WindowInsetsPadding_skikoKt.systemBarsPadding((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null));
            $composer$iv2 = $composer3;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)0);
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv = TopAppBarDefaults.INSTANCE;
            long l = Color.Companion.getTransparent-0d7_KjU();
            long l2 = Color.Companion.getWhite-0d7_KjU();
            long l3 = Color.Companion.getWhite-0d7_KjU();
            AppBarKt.TopAppBar-gNPyAyM((Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1798654132, (boolean)true, (arg_0, arg_1) -> ProfileListScreenKt.SharedProfileListScreen$lambda$1$0$0(listType, items$delegate, arg_0, arg_1), (Composer)$composer2, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)195195250, (boolean)true, (arg_0, arg_1) -> ProfileListScreenKt.SharedProfileListScreen$lambda$1$0$1(onBack, arg_0, arg_1), (Composer)$composer2, (int)54)), null, (float)0.0f, null, (TopAppBarColors)measurePolicy$iv$iv.topAppBarColors-5tl4gsc(l, 0L, l3, l2, 0L, 0L, (Composer)$composer2, 1576326, 50), null, null, (Composer)$composer2, (int)390, (int)442);
            if (ProfileListScreenKt.SharedProfileListScreen$lambda$0((State<? extends List<ProfileAnimeItem>>)items$delegate).isEmpty()) {
                void $composer4;
                Modifier $composer$iv4;
                void measurePolicy$iv$iv3;
                void modifier$iv$iv3;
                void modifier$iv;
                void horizontalAlignment$iv2;
                void verticalArrangement$iv2;
                Modifier measurePolicy$iv$iv4;
                void contentAlignment$iv;
                $composer2.startReplaceGroup(776105153);
                measurePolicy$iv$iv = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                Alignment compositeKeyHash$iv$iv22 = Alignment.Companion.getCenter();
                $composer$iv = $composer2;
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
                $composer$iv$iv = $composer$iv;
                int compositeKeyHash$iv$iv232 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                Function0 function03 = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv;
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
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv232, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv = $composer$iv$iv$iv;
                BoxScope cfr_ignored_2 = (BoxScope)BoxScopeInstance.INSTANCE;
                items$delegate = Alignment.Companion.getCenterHorizontally();
                Arrangement.HorizontalOrVertical compositeKeyHash$iv$iv232 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
                measurePolicy$iv$iv4 = PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f));
                Arrangement.Vertical vertical = (Arrangement.Vertical)compositeKeyHash$iv$iv232;
                State state2 = items$delegate;
                Modifier $composer$iv5 = $composer;
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv5, (int)54);
                void var70_37 = modifier$iv;
                MeasurePolicy measurePolicy = measurePolicy$iv4;
                Modifier $composer$iv$iv3 = $composer$iv5;
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv3);
                Function0 function04 = ComposeUiNode.Companion.getConstructor();
                Modifier $composer$iv$iv$iv3 = $composer$iv$iv3;
                if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv3.startReusableNode();
                if ($composer$iv$iv$iv3.getInserting()) {
                    void factory$iv$iv$iv;
                    $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
                Modifier modifier2 = $composer$iv4 = $composer$iv$iv$iv3;
                ColumnScope cfr_ignored_3 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                StateMascotKt.StateMascot-6a0pyJM(StateMascotPose.EmptyBox, null, 0.0f, (Composer)$composer4, 6, 6);
                String string2 = listType.getTitle().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
                String string3 = "No tienes animes en " + string2;
                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer4, 6).getBodyLarge();
                long l4 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                TextKt.Text-Nvy7gAk((String)string3, null, (long)l4, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer4, (int)384, (int)0, (int)131066);
                $composer$iv$iv$iv3.endNode();
                $composer$iv$iv$iv.endNode();
                $composer2.endReplaceGroup();
            } else {
                Object object;
                Object object2;
                Function1 function1;
                Object object3;
                Function1 function12;
                Object object4;
                Function1 function13;
                Function1 function14;
                Function1 function15;
                Object object5;
                Function1 value$iv;
                List<ProfileAnimeItem> list;
                void measurePolicy$iv$iv5;
                $composer2.startReplaceGroup(776976191);
                $composer = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                $composer$iv = $composer2;
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv3, (Alignment.Horizontal)horizontalAlignment$iv3, (Composer)$composer$iv, (int)0);
                $composer$iv$iv = $composer$iv;
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                CompositionLocalMap localMap$iv$iv5 = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                Function0 $this$Layout_u24lambda_u240$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv;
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
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv5, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv5, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv = $composer$iv$iv$iv;
                ColumnScope cfr_ignored_4 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                List<ProfileAnimeItem> list2 = ProfileListScreenKt.SharedProfileListScreen$lambda$0((State<? extends List<ProfileAnimeItem>>)items$delegate);
                Modifier $this$cache$iv = $composer;
                Object it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    list2 = list = list2;
                    value$iv = ProfileListScreenKt::SharedProfileListScreen$lambda$1$0$3$0$0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object5 = value$iv;
                } else {
                    object5 = it$iv;
                }
                Function1 function16 = function15 = (Function1)object5;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    function14 = function16;
                    list = list2;
                    function13 = ProfileListScreenKt::SharedProfileListScreen$lambda$1$0$3$1$0;
                    list2 = list;
                    function16 = function14;
                    value$iv = function13;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object4 = value$iv;
                } else {
                    object4 = it$iv;
                }
                Function1 function17 = function15 = (Function1)object4;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    function13 = function17;
                    function14 = function16;
                    list = list2;
                    function12 = ProfileListScreenKt::SharedProfileListScreen$lambda$1$0$3$2$0;
                    list2 = list;
                    function16 = function14;
                    function17 = function13;
                    value$iv = function12;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object3 = value$iv;
                } else {
                    object3 = it$iv;
                }
                Function1 function18 = function15 = (Function1)object3;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    function12 = function18;
                    function13 = function17;
                    function14 = function16;
                    list = list2;
                    function1 = ProfileListScreenKt::SharedProfileListScreen$lambda$1$0$3$3$0;
                    list2 = list;
                    function16 = function14;
                    function17 = function13;
                    function18 = function12;
                    value$iv = function1;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object2 = value$iv;
                } else {
                    object2 = it$iv;
                }
                Function1 function19 = function15 = (Function1)object2;
                Function1 function110 = null;
                Function1 function111 = null;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    function1 = function19;
                    function12 = function18;
                    function13 = function17;
                    function14 = function16;
                    list = list2;
                    Function1 function112 = ProfileListScreenKt::SharedProfileListScreen$lambda$1$0$3$4$0;
                    list2 = list;
                    function16 = function14;
                    function17 = function13;
                    function18 = function12;
                    function19 = function1;
                    function110 = null;
                    function111 = null;
                    value$iv = function112;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv;
                }
                function15 = (Function1)object;
                ListGenericWithFiltersKt.ListGenericWithFilters(list2, function16, function17, function18, function19, function110, function111, function15, null, "Buscar anime...", (Function3)ComposableLambdaKt.rememberComposableLambda((int)-737143728, (boolean)true, (arg_0, arg_1, arg_2) -> ProfileListScreenKt.SharedProfileListScreen$lambda$1$0$3$5(onAnimeClick, arg_0, arg_1, arg_2), (Composer)$composer, (int)54), (Composer)$composer, 817917360, 6, 352);
                $composer$iv$iv$iv.endNode();
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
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
            ProfileListViewModel profileListViewModel;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfileListScreenKt.SharedProfileListScreen$lambda$2(profileListViewModel, (Function1)var1_1, (Function0)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1348944934, startOffset=6336, endOffset=7307)
    private static final void ProfileAnimeGridItem(ProfileAnimeItem anime, Function0<Unit> onClick, Composer $composer, int $changed) {
        void var2_2;
        $composer = $composer.startRestartGroup(-1348944934);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= (($changed & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty2 |= $composer.changedInstance(onClick) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty2 & 0x13) != 18, $dirty2 & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1348944934, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfileAnimeGridItem (ProfileListScreen.kt:170)");
            }
            Modifier $dirty2 = ClickableKt.clickable-oSLSa3U$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dimens.INSTANCE.getCornerRadiusMedium-D9Ej5fM()))), (boolean)false, null, null, null, onClick, (int)15, null);
            Composer $composer$iv = $composer;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)0);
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
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            ImagePlaceholderKt.AnimeImage(anime.getPoster(), anime.getName(), AspectRatioKt.aspectRatio$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dimens.INSTANCE.getCornerRadiusMedium-D9Ej5fM()))), (float)0.0f, (int)1, null), (float)0.66f, (boolean)false, (int)2, null), false, null, (Composer)$composer2, 0, 24);
            String string2 = anime.getName();
            int n = TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU();
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelLarge(), (long)0L, (long)Dimens.INSTANCE.itemTitleSize-5XXgJZs((Composer)$composer2, 6), null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
            function0 = PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)4.0f), (float)0.0f, (float)0.0f, (int)13, null);
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)function0, (long)l, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)n, (boolean)false, (int)1, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)48, (int)28032, (int)102392);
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
            ProfileAnimeItem profileAnimeItem;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfileListScreenKt.ProfileAnimeGridItem$lambda$1(profileAnimeItem, (Function0)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    private static final List<ProfileAnimeItem> SharedProfileListScreen$lambda$0(State<? extends List<ProfileAnimeItem>> $items$delegate) {
        State<? extends List<ProfileAnimeItem>> state2 = $items$delegate;
        return (List)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1798654132, startOffset=3683, endOffset=3923)
    private static final Unit SharedProfileListScreen$lambda$1$0$0(ProfileListType $listType, State $items$delegate, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void var1_1;
            ProfileListType profileListType;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)1798654132, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.SharedProfileListScreen.<anonymous>.<anonymous>.<anonymous> (ProfileListScreen.kt:100)");
            }
            TextKt.Text-Nvy7gAk((String)(profileListType.getTitle() + " (" + ProfileListScreenKt.SharedProfileListScreen$lambda$0((State<? extends List<ProfileAnimeItem>>)var1_1).size() + ")"), null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), (long)0L, (long)0L, (FontWeight)FontWeight.Companion.getBold(), null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFB, null), (Composer)$composer, (int)0, (int)0, (int)131070);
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
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=195195250, startOffset=3958, endOffset=4126)
    private static final Unit SharedProfileListScreen$lambda$1$0$1(Function0 $onBack, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            Function0 function0;
            if (ComposerKt.isTraceInProgress()) {
                void var2_2;
                ComposerKt.traceEventStart((int)195195250, (int)var2_2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.SharedProfileListScreen.<anonymous>.<anonymous>.<anonymous> (ProfileListScreen.kt:106)");
            }
            IconButtonKt.IconButton((Function0)function0, null, (boolean)false, null, null, null, ComposableSingletons$ProfileListScreenKt.INSTANCE.getLambda$-1899039724$KawaiiAnimesKMP_composeApp(), (Composer)$composer, (int)0x180000, (int)62);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_1;
            var1_1.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Object SharedProfileListScreen$lambda$1$0$3$0$0(ProfileAnimeItem it) {
        ProfileAnimeItem profileAnimeItem;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return profileAnimeItem.getAnimeId();
    }

    private static final String SharedProfileListScreen$lambda$1$0$3$1$0(ProfileAnimeItem it) {
        ProfileAnimeItem profileAnimeItem;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return profileAnimeItem.getName();
    }

    private static final String SharedProfileListScreen$lambda$1$0$3$2$0(ProfileAnimeItem it) {
        ProfileAnimeItem profileAnimeItem;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return profileAnimeItem.getNameAlternative();
    }

    private static final String SharedProfileListScreen$lambda$1$0$3$3$0(ProfileAnimeItem it) {
        ProfileAnimeItem profileAnimeItem;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return profileAnimeItem.getUpdatedAt();
    }

    private static final int SharedProfileListScreen$lambda$1$0$3$4$0(ProfileAnimeItem it) {
        ProfileAnimeItem profileAnimeItem;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return profileAnimeItem.getEpisodeCount();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SharedProfileListScreen$lambda$1$0$3$5$0$0(Function1 $onAnimeClick, ProfileAnimeItem $anime) {
        void var1_1;
        $onAnimeClick.invoke((Object)var1_1.getAnimeId());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-737143728, startOffset=5898, endOffset=6116)
    private static final Unit SharedProfileListScreen$lambda$1$0$3$5(Function1 $onAnimeClick, ProfileAnimeItem anime, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)anime, (String)"anime");
        int $dirty = $changed2;
        if (($changed2 & 6) == 0) {
            $dirty |= (($changed2 & 8) == 0 ? $composer.changed((Object)anime) : $composer.changedInstance((Object)anime)) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Object object;
            Function1 function1;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-737143728, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.SharedProfileListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProfileListScreen.kt:151)");
            }
            ProfileAnimeItem profileAnimeItem = anime;
            Composer $changed2 = $composer;
            boolean invalid$iv = $composer.changed((Object)$onAnimeClick) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)anime));
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                void var3_4;
                void var1_1;
                ProfileAnimeItem profileAnimeItem2;
                profileAnimeItem = profileAnimeItem2 = profileAnimeItem;
                Function1 value$iv = () -> ProfileListScreenKt.SharedProfileListScreen$lambda$1$0$3$5$0$0($onAnimeClick, (ProfileAnimeItem)var1_1);
                var3_4.updateRememberedValue((Object)value$iv);
                object = function1;
            } else {
                object = it$iv;
            }
            function1 = (Function0)object;
            ProfileListScreenKt.ProfileAnimeGridItem(profileAnimeItem, (Function0<Unit>)function1, $composer, ProfileAnimeItem.$stable | 0xE & $dirty);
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
    private static final Unit SharedProfileListScreen$lambda$2(ProfileListViewModel $viewModel, Function1 $onAnimeClick, Function0 $onBack, int $$changed, Composer $composer, int $force) {
        block34: {
            void var2_2;
            void var1_1;
            void var3_3;
            int n = RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1));
            Composer composer = $composer;
            ProfileListViewModel profileListViewModel = $viewModel;
            Intrinsics.checkNotNullParameter((Object)((Object)profileListViewModel), (String)"viewModel");
            Intrinsics.checkNotNullParameter((Object)var1_1, (String)"onAnimeClick");
            Intrinsics.checkNotNullParameter((Object)var2_2, (String)"onBack");
            composer = composer.startRestartGroup(1696936700);
            int n2 = n;
            if ((n & 6) == 0) {
                n2 |= ((n & 8) == 0 ? composer.changed((Object)profileListViewModel) : composer.changedInstance((Object)profileListViewModel)) ? 4 : 2;
            }
            if ((n & 0x30) == 0) {
                n2 |= composer.changedInstance((Object)var1_1) ? 32 : 16;
            }
            if ((n & 0x180) == 0) {
                n2 |= composer.changedInstance((Object)var2_2) ? 256 : 128;
            }
            if (composer.shouldExecute((n2 & 0x93) != 146, n2 & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1696936700, (int)n2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.SharedProfileListScreen (ProfileListScreen.kt:84)");
                }
                State state2 = FlowExtKt.collectAsStateWithLifecycle(profileListViewModel.getItems(), null, null, null, (Composer)composer, (int)0, (int)7);
                ProfileListType profileListType = profileListViewModel.getType();
                Modifier modifier = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme(composer, 6).getBackground-0d7_KjU(), null, (int)2, null);
                Composer composer2 = composer;
                Alignment alignment = Alignment.Companion.getTopStart();
                alignment = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment, (boolean)false);
                int n3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)composer2, (int)0));
                CompositionLocalMap compositionLocalMap = composer2.getCurrentCompositionLocalMap();
                modifier = ComposedModifierKt.materializeModifier((Composer)composer2, (Modifier)modifier);
                Function0 function0 = ComposeUiNode.Companion.getConstructor();
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(function0);
                } else {
                    composer2.useNode();
                }
                function0 = Updater.constructor-impl((Composer)composer2);
                Updater.set-impl((Composer)function0, (Object)alignment, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function0, (Object)compositionLocalMap, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function0, (Object)n3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function0, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function0, (Object)modifier, (Function2)ComposeUiNode.Companion.getSetModifier());
                modifier = composer2;
                BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
                alignment = WindowInsetsPadding_skikoKt.systemBarsPadding((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null));
                Arrangement.Vertical vertical = Arrangement.INSTANCE.getTop();
                compositionLocalMap = Alignment.Companion.getStart();
                vertical = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical, (Alignment.Horizontal)compositionLocalMap, (Composer)modifier, (int)0);
                int n4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)modifier, (int)0));
                function0 = modifier.getCurrentCompositionLocalMap();
                alignment = ComposedModifierKt.materializeModifier((Composer)modifier, (Modifier)alignment);
                Function0 function02 = ComposeUiNode.Companion.getConstructor();
                if (!(modifier.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                modifier.startReusableNode();
                if (modifier.getInserting()) {
                    modifier.createNode(function02);
                } else {
                    modifier.useNode();
                }
                function02 = Updater.constructor-impl((Composer)modifier);
                Updater.set-impl((Composer)function02, (Object)vertical, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)function02, (Object)function0, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)function02, (Object)n4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)function02, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)function02, (Object)alignment, (Function2)ComposeUiNode.Companion.getSetModifier());
                alignment = modifier;
                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                vertical = TopAppBarDefaults.INSTANCE;
                long l = Color.Companion.getTransparent-0d7_KjU();
                long l2 = Color.Companion.getWhite-0d7_KjU();
                long l3 = Color.Companion.getWhite-0d7_KjU();
                AppBarKt.TopAppBar-gNPyAyM((Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1798654132, (boolean)true, (arg_0, arg_1) -> ProfileListScreenKt.SharedProfileListScreen$lambda$1$0$0(profileListType, state2, arg_0, arg_1), (Composer)alignment, (int)54)), null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)195195250, (boolean)true, (arg_0, arg_1) -> ProfileListScreenKt.SharedProfileListScreen$lambda$1$0$1((Function0)var2_2, arg_0, arg_1), (Composer)alignment, (int)54)), null, (float)0.0f, null, (TopAppBarColors)vertical.topAppBarColors-5tl4gsc(l, 0L, l3, l2, 0L, 0L, (Composer)alignment, 1576326, 50), null, null, (Composer)alignment, (int)390, (int)442);
                if (ProfileListScreenKt.SharedProfileListScreen$lambda$0((State<? extends List<ProfileAnimeItem>>)state2).isEmpty()) {
                    Function0 function03;
                    Function0 function04;
                    alignment.startReplaceGroup(776105153);
                    vertical = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                    Alignment alignment2 = Alignment.Companion.getCenter();
                    function0 = alignment;
                    alignment2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)alignment2, (boolean)false);
                    int n5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)function0, (int)0));
                    CompositionLocalMap compositionLocalMap2 = function0.getCurrentCompositionLocalMap();
                    vertical = ComposedModifierKt.materializeModifier((Composer)function0, (Modifier)vertical);
                    Function0 function05 = ComposeUiNode.Companion.getConstructor();
                    if (!(function0.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    function0.startReusableNode();
                    if (function0.getInserting()) {
                        function0.createNode(function05);
                    } else {
                        function0.useNode();
                    }
                    Composer composer3 = Updater.constructor-impl((Composer)function0);
                    Updater.set-impl((Composer)composer3, (Object)alignment2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)composer3, (Object)compositionLocalMap2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)composer3, (Object)n5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)composer3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)composer3, (Object)vertical, (Function2)ComposeUiNode.Companion.getSetModifier());
                    Function0 function06 = function04 = function0;
                    BoxScope cfr_ignored_2 = (BoxScope)BoxScopeInstance.INSTANCE;
                    Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
                    Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
                    Modifier modifier2 = PaddingKt.padding-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f));
                    Arrangement.Vertical vertical2 = (Arrangement.Vertical)horizontalOrVertical;
                    Alignment.Horizontal horizontal2 = horizontal;
                    Function0 function07 = function06;
                    MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical2, (Alignment.Horizontal)horizontal2, (Composer)function07, (int)54);
                    Modifier modifier3 = modifier2;
                    MeasurePolicy measurePolicy2 = measurePolicy;
                    Function0 function08 = function07;
                    int n6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)function08, (int)0));
                    CompositionLocalMap compositionLocalMap3 = function08.getCurrentCompositionLocalMap();
                    Modifier modifier4 = ComposedModifierKt.materializeModifier((Composer)function08, (Modifier)modifier3);
                    Function0 function09 = ComposeUiNode.Companion.getConstructor();
                    Function0 function010 = function08;
                    if (!(function010.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    function010.startReusableNode();
                    if (function010.getInserting()) {
                        function010.createNode(function09);
                    } else {
                        function010.useNode();
                    }
                    Composer composer4 = Updater.constructor-impl((Composer)function010);
                    Updater.set-impl((Composer)composer4, (Object)measurePolicy2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)composer4, (Object)compositionLocalMap3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)composer4, (Object)n6, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)composer4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)composer4, (Object)modifier4, (Function2)ComposeUiNode.Companion.getSetModifier());
                    Function0 function011 = function03 = function010;
                    ColumnScope cfr_ignored_3 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                    StateMascotKt.StateMascot-6a0pyJM(StateMascotPose.EmptyBox, null, 0.0f, (Composer)function011, 6, 6);
                    String string2 = profileListType.getTitle().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
                    String string3 = "No tienes animes en " + string2;
                    TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)function011, 6).getBodyLarge();
                    long l4 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                    TextKt.Text-Nvy7gAk((String)string3, null, (long)l4, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)function011, (int)384, (int)0, (int)131066);
                    function010.endNode();
                    function0.endNode();
                    alignment.endReplaceGroup();
                } else {
                    Object object;
                    Object object2;
                    Function1 function1;
                    Object object3;
                    Function1 function12;
                    Object object4;
                    Function1 function13;
                    Function1 function14;
                    Function1 function15;
                    Object object5;
                    Function1 function16;
                    List<ProfileAnimeItem> list;
                    Function0 function012;
                    alignment.startReplaceGroup(776976191);
                    vertical = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                    function0 = alignment;
                    Arrangement.Vertical vertical3 = Arrangement.INSTANCE.getTop();
                    profileListType = Alignment.Companion.getStart();
                    vertical3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)vertical3, (Alignment.Horizontal)profileListType, (Composer)function0, (int)0);
                    int n7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)function0, (int)0));
                    CompositionLocalMap compositionLocalMap4 = function0.getCurrentCompositionLocalMap();
                    vertical = ComposedModifierKt.materializeModifier((Composer)function0, (Modifier)vertical);
                    Function0 function013 = ComposeUiNode.Companion.getConstructor();
                    if (!(function0.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    function0.startReusableNode();
                    if (function0.getInserting()) {
                        function0.createNode(function013);
                    } else {
                        function0.useNode();
                    }
                    Composer composer5 = Updater.constructor-impl((Composer)function0);
                    Updater.set-impl((Composer)composer5, (Object)vertical3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)composer5, (Object)compositionLocalMap4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)composer5, (Object)n7, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)composer5, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)composer5, (Object)vertical, (Function2)ComposeUiNode.Companion.getSetModifier());
                    Function0 function014 = function012 = function0;
                    ColumnScope cfr_ignored_4 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                    List<ProfileAnimeItem> list2 = ProfileListScreenKt.SharedProfileListScreen$lambda$0((State<? extends List<ProfileAnimeItem>>)state2);
                    Function0 function015 = function014;
                    Object object6 = function015.rememberedValue();
                    if (object6 == Composer.Companion.getEmpty()) {
                        list2 = list = list2;
                        function16 = ProfileListScreenKt::SharedProfileListScreen$lambda$1$0$3$0$0;
                        function015.updateRememberedValue((Object)function16);
                        object5 = function16;
                    } else {
                        object5 = object6;
                    }
                    Function1 function17 = function15 = (Function1)object5;
                    function015 = function014;
                    object6 = function015.rememberedValue();
                    if (object6 == Composer.Companion.getEmpty()) {
                        function14 = function17;
                        list = list2;
                        function13 = ProfileListScreenKt::SharedProfileListScreen$lambda$1$0$3$1$0;
                        list2 = list;
                        function17 = function14;
                        function16 = function13;
                        function015.updateRememberedValue((Object)function16);
                        object4 = function16;
                    } else {
                        object4 = object6;
                    }
                    Function1 function18 = function15 = (Function1)object4;
                    function015 = function014;
                    object6 = function015.rememberedValue();
                    if (object6 == Composer.Companion.getEmpty()) {
                        function13 = function18;
                        function14 = function17;
                        list = list2;
                        function12 = ProfileListScreenKt::SharedProfileListScreen$lambda$1$0$3$2$0;
                        list2 = list;
                        function17 = function14;
                        function18 = function13;
                        function16 = function12;
                        function015.updateRememberedValue((Object)function16);
                        object3 = function16;
                    } else {
                        object3 = object6;
                    }
                    Function1 function19 = function15 = (Function1)object3;
                    function015 = function014;
                    object6 = function015.rememberedValue();
                    if (object6 == Composer.Companion.getEmpty()) {
                        function12 = function19;
                        function13 = function18;
                        function14 = function17;
                        list = list2;
                        function1 = ProfileListScreenKt::SharedProfileListScreen$lambda$1$0$3$3$0;
                        list2 = list;
                        function17 = function14;
                        function18 = function13;
                        function19 = function12;
                        function16 = function1;
                        function015.updateRememberedValue((Object)function16);
                        object2 = function16;
                    } else {
                        object2 = object6;
                    }
                    Function1 function110 = function15 = (Function1)object2;
                    Function1 function111 = null;
                    Function1 function112 = null;
                    function015 = function014;
                    object6 = function015.rememberedValue();
                    if (object6 == Composer.Companion.getEmpty()) {
                        function1 = function110;
                        function12 = function19;
                        function13 = function18;
                        function14 = function17;
                        list = list2;
                        Function1 function113 = ProfileListScreenKt::SharedProfileListScreen$lambda$1$0$3$4$0;
                        list2 = list;
                        function17 = function14;
                        function18 = function13;
                        function19 = function12;
                        function110 = function1;
                        function111 = null;
                        function112 = null;
                        function16 = function113;
                        function015.updateRememberedValue((Object)function16);
                        object = function16;
                    } else {
                        object = object6;
                    }
                    function15 = (Function1)object;
                    ListGenericWithFiltersKt.ListGenericWithFilters(list2, function17, function18, function19, function110, function111, function112, function15, null, "Buscar anime...", (Function3)ComposableLambdaKt.rememberComposableLambda((int)-737143728, (boolean)true, (arg_0, arg_1, arg_2) -> ProfileListScreenKt.SharedProfileListScreen$lambda$1$0$3$5((Function1)var1_1, arg_0, arg_1, arg_2), (Composer)function014, (int)54), (Composer)function014, 817917360, 6, 352);
                    function0.endNode();
                    alignment.endReplaceGroup();
                }
                modifier.endNode();
                composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
            } else {
                composer.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
            if (scopeUpdateScope == null) break block34;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfileListScreenKt.SharedProfileListScreen$lambda$2(profileListViewModel, (Function1)var1_1, (Function0)var2_2, n, arg_0, arg_1));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileAnimeGridItem$lambda$1(ProfileAnimeItem $anime, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        ProfileListScreenKt.ProfileAnimeGridItem($anime, (Function0<Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }
}

