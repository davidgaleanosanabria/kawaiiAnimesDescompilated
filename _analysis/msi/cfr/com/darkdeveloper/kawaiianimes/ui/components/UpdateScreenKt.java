/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.DownloadKt
 *  androidx.compose.material.icons.filled.WarningKt
 *  androidx.compose.material3.ButtonColors
 *  androidx.compose.material3.ButtonDefaults
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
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
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.platform.CompositionLocalsKt
 *  androidx.compose.ui.platform.UriHandler
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DownloadKt;
import androidx.compose.material.icons.filled.WarningKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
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
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInfo;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstallState;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstallerKt;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller_desktopKt;
import com.darkdeveloper.kawaiianimes.data.update.UpdatePlatform;
import com.darkdeveloper.kawaiianimes.ui.components.ComposableSingletons$UpdateScreenKt;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u000b\u00b2\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002\u00b2\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002"}, d2={"UpdateScreen", "", "updateInfo", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "downloadState", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "webError", ""})
@SourceDebugExtension(value={"SMAP\nUpdateScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/components/UpdateScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,222:1\n75#2:223\n1047#3,6:224\n1047#3,6:381\n1047#3,6:388\n1047#3,6:394\n70#4:230\n68#4,8:231\n77#4:408\n81#5,6:239\n88#5,6:254\n81#5,6:269\n88#5,6:284\n81#5,6:305\n88#5,6:320\n81#5,6:348\n88#5,6:363\n96#5:372\n96#5:377\n96#5:403\n96#5:407\n402#6,9:245\n411#6:260\n402#6,9:275\n411#6:290\n402#6,9:311\n411#6:326\n402#6,9:354\n411#6,3:369\n412#6,2:375\n412#6,2:401\n412#6,2:405\n142#7:261\n142#7:262\n142#7:291\n142#7:292\n142#7:293\n142#7:294\n142#7:295\n142#7:341\n142#7:379\n142#7:387\n142#7:400\n142#7:413\n142#7:414\n87#8,6:263\n87#8:296\n85#8,8:297\n94#8:378\n94#8:404\n1550#9:327\n1639#9,5:328\n1745#9:333\n1820#9,3:334\n777#9:337\n873#9,2:338\n2199#9:340\n2200#9:374\n99#10,6:342\n106#10:373\n1#11:380\n85#12:409\n85#12:410\n117#12,2:411\n*S KotlinDebug\n*F\n+ 1 UpdateScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/components/UpdateScreenKt\n*L\n65#1:223\n68#1:224,6\n174#1:381,6\n179#1:388,6\n203#1:394,6\n73#1:230\n73#1:231,8\n73#1:408\n73#1:239,6\n73#1:254,6\n79#1:269,6\n79#1:284,6\n117#1:305,6\n117#1:320,6\n142#1:348,6\n142#1:363,6\n142#1:372\n117#1:377\n79#1:403\n73#1:407\n73#1:245,9\n73#1:260\n79#1:275,9\n79#1:290\n117#1:311,9\n117#1:326\n142#1:354,9\n142#1:369,3\n117#1:375,2\n79#1:401,2\n73#1:405,2\n83#1:261\n85#1:262\n92#1:291\n116#1:292\n120#1:293\n122#1:294\n123#1:295\n144#1:341\n163#1:379\n182#1:387\n208#1:400\n191#1:413\n193#1:414\n79#1:263,6\n117#1:296\n117#1:297,8\n117#1:378\n79#1:404\n132#1:327\n132#1:328,5\n138#1:333\n138#1:334,3\n139#1:337\n139#1:338,2\n141#1:340\n141#1:374\n142#1:342,6\n142#1:373\n67#1:409\n68#1:410\n68#1:411,2\n*E\n"})
public final class UpdateScreenKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1698093138, startOffset=2746, endOffset=9872)
    public static final void UpdateScreen(UpdateInfo updateInfo, Modifier modifier, Composer $composer, int $changed, int n) {
        void var2_2;
        ScopeUpdateScope scopeUpdateScope;
        int $dirty;
        block55: {
            int n2;
            int n3;
            block54: {
                block53: {
                    Intrinsics.checkNotNullParameter((Object)updateInfo, (String)"updateInfo");
                    $composer = $composer.startRestartGroup(-1698093138);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)updateInfo) : $composer.changedInstance((Object)updateInfo)) ? 4 : 2;
                    }
                    if ((n & 2) == 0) break block53;
                    n3 = $dirty;
                    n2 = 48;
                    break block54;
                }
                if (($changed & 0x30) != 0) break block55;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 32 : 16;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            Function0 function0;
            void $this$cache$iv;
            Function0 value$iv;
            Object it$iv;
            Object message;
            UpdateInstallState verticalArrangement$iv;
            void $composer2;
            void modifier$iv$iv;
            void modifier$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv2;
            void $composer3;
            Alignment.Horizontal measurePolicy$iv$iv;
            void modifier$iv$iv2;
            void contentAlignment$iv;
            MutableState mutableState;
            Object object;
            MutableState value$iv2;
            void this_$iv;
            if ((n & 2) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1698093138, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.UpdateScreen (UpdateScreen.kt:63)");
            }
            CompositionLocal compositionLocal = (CompositionLocal)CompositionLocalsKt.getLocalUriHandler();
            Composer composer = $composer;
            Object object2 = composer.consume((CompositionLocal)this_$iv);
            UriHandler uriHandler = (UriHandler)object2;
            UpdateInstaller installer = UpdateInstaller_desktopKt.rememberUpdateInstaller($composer, 0);
            State downloadState$delegate = SnapshotStateKt.collectAsState(installer.getState(), null, null, (Composer)$composer, (int)0, (int)3);
            Composer $this$cache$iv2 = $composer;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotStateKt.mutableStateOf$default(null, null, (int)2, null);
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv2;
            }
            MutableState webError$delegate = mutableState = (MutableState)object;
            long titleSize222 = Dimens.INSTANCE.sectionTitleSize-5XXgJZs($composer, 6);
            long bodySize = Dimens.INSTANCE.overviewTextSize-5XXgJZs($composer, 6);
            long labelSize = Dimens.INSTANCE.subtitleTextSize-5XXgJZs($composer, 6);
            value$iv2 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (long)MaterialTheme.INSTANCE.getColorScheme($composer, 6).getBackground-0d7_KjU(), null, (int)2, null);
            Alignment alignment = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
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
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            localMap$iv$iv = PaddingKt.padding-VpY3zN4$default((Modifier)KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.fillMaxWidth((Modifier)((Modifier)Modifier.Companion), (float)0.85f), false, null, false, (Composer)$composer3, 6, 7), (float)0.0f, (float)Dp.constructor-impl((float)32.0f), (int)1, null);
            measurePolicy$iv$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.HorizontalOrVertical compositeKeyHash$iv$iv22 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)16.0f));
            compositeKeyHash$iv$iv22 = (Arrangement.Vertical)compositeKeyHash$iv$iv22;
            $composer$iv2 = $composer3;
            measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)54);
            verticalArrangement$iv2 = modifier$iv;
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            ColumnScope $this$UpdateScreen_u24lambda_u244_u240 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            Object compositeKeyHash$iv$iv32 = WarningKt.getWarning((Icons.Filled)Icons.INSTANCE.getDefault());
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getError-0d7_KjU();
            localMap$iv$iv2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)64.0f));
            IconKt.Icon-ww6aTOc((ImageVector)compositeKeyHash$iv$iv32, null, (Modifier)localMap$iv$iv2, (long)l, (Composer)$composer2, (int)432, (int)0);
            compositeKeyHash$iv$iv32 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getHeadlineMedium(), (long)0L, (long)titleSize222, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
            $this$Layout_u24lambda_u240$iv$iv2 = FontWeight.Companion.getBold();
            long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU();
            int titleSize222 = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)"Actualizaci\u00f3n Requerida", null, (long)l2, null, (long)0L, null, (FontWeight)$this$Layout_u24lambda_u240$iv$iv2, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)titleSize222), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)compositeKeyHash$iv$iv32, (Composer)$composer2, (int)1572870, (int)0, (int)129978);
            if (!StringsKt.isBlank((CharSequence)updateInfo.getLatestVersion())) {
                $composer2.startReplaceGroup(678003185);
                compositeKeyHash$iv$iv32 = "Versi\u00f3n " + updateInfo.getLatestVersion() + " disponible";
                $this$Layout_u24lambda_u240$iv$iv2 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodyLarge(), (long)0L, (long)bodySize, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
                l2 = Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                titleSize222 = TextAlign.Companion.getCenter-e0LSkKk();
                TextKt.Text-Nvy7gAk((String)compositeKeyHash$iv$iv32, null, (long)l2, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)titleSize222), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)$this$Layout_u24lambda_u240$iv$iv2, (Composer)$composer2, (int)0, (int)0, (int)130042);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(678331320);
                $composer2.endReplaceGroup();
            }
            if (!((Collection)updateInfo.getChangelogList()).isEmpty()) {
                void $this$filterTo$iv$iv;
                Iterable $this$filter$iv;
                String it;
                Iterable $this$mapTo$iv$iv;
                Iterable $this$map$iv;
                Object list$iv$iv;
                Iterable $this$flatMapTo$iv$iv;
                void $composer4;
                void $composer$iv4;
                void measurePolicy$iv$iv2;
                void modifier$iv$iv3;
                $composer2.startReplaceGroup(678481918);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)4.0f)), (Composer)$composer2, (int)6);
                compositeKeyHash$iv$iv32 = PaddingKt.padding-3ABfNKs((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f)))), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getSurface-0d7_KjU(), null, (int)2, null), (float)Dp.constructor-impl((float)16.0f));
                $this$Layout_u24lambda_u240$iv$iv2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
                void $composer$iv5 = $composer2;
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv5, (int)6);
                void titleSize222 = modifier$iv;
                MeasurePolicy measurePolicy = measurePolicy$iv2;
                void $composer$iv$iv3 = $composer$iv5;
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
                CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv3);
                Function0 function04 = ComposeUiNode.Companion.getConstructor();
                void $composer$iv$iv$iv3 = $composer$iv$iv3;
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
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
                void var73_51 = $composer$iv4 = $composer$iv$iv$iv3;
                ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer4, 6).getTitleSmall(), (long)0L, (long)bodySize, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
                FontWeight fontWeight = FontWeight.Companion.getBold();
                long l3 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer4, 6).getOnSurface-0d7_KjU();
                TextKt.Text-Nvy7gAk((String)"Novedades:", null, (long)l3, null, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer4, (int)1572870, (int)0, (int)131002);
                Iterable $this$flatMap$iv = updateInfo.getChangelogList();
                Iterable iterable = $this$flatMap$iv;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
                    List list;
                    String logText = (String)element$iv$iv;
                    if (StringsKt.contains$default((CharSequence)logText, (CharSequence)"\n", (boolean)false, (int)2, null)) {
                        String[] stringArray = new String[1];
                        String[] stringArray2 = stringArray;
                        stringArray[0] = "\n";
                        list = StringsKt.split$default((CharSequence)logText, (String[])stringArray2, (boolean)false, (int)0, (int)6, null);
                    } else {
                        list = CollectionsKt.listOf((Object)logText);
                    }
                    list$iv$iv = list;
                    CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                }
                $this$flatMapTo$iv$iv = $this$map$iv = (Iterable)((List)destination$iv$iv);
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    list$iv$iv = (String)item$iv$iv;
                    Collection collection = destination$iv$iv;
                    collection.add(((Object)StringsKt.trim((CharSequence)StringsKt.removePrefix((String)StringsKt.removePrefix((String)StringsKt.removePrefix((String)((Object)StringsKt.trim((CharSequence)it)).toString(), (CharSequence)"\u2022"), (CharSequence)"-"), (CharSequence)"*"))).toString());
                }
                $this$mapTo$iv$iv = $this$filter$iv = (Iterable)((List)destination$iv$iv);
                destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    it = (String)element$iv$iv;
                    if (!(((CharSequence)it).length() > 0)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                List items2 = (List)destination$iv$iv;
                $composer4.startReplaceGroup(1896520334);
                Iterable $this$forEach$iv = items2;
                for (Object element$iv : $this$forEach$iv) {
                    void $composer5;
                    void $composer$iv6;
                    void measurePolicy$iv$iv3;
                    void modifier$iv$iv4;
                    void modifier$iv2;
                    void verticalAlignment$iv;
                    void horizontalArrangement$iv;
                    Object element$iv$iv;
                    String item = (String)element$iv;
                    element$iv$iv = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                    it = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
                    Alignment.Vertical vertical = Alignment.Companion.getTop();
                    void $composer$iv7 = $composer4;
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv7, (int)54);
                    void var88_65 = modifier$iv2;
                    MeasurePolicy measurePolicy2 = measurePolicy$iv3;
                    void $composer$iv$iv4 = $composer$iv7;
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
                    CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv4);
                    Function0 function05 = ComposeUiNode.Companion.getConstructor();
                    void $composer$iv$iv$iv4 = $composer$iv$iv4;
                    if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv$iv$iv4.startReusableNode();
                    if ($composer$iv$iv$iv4.getInserting()) {
                        void factory$iv$iv$iv;
                        $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv);
                    } else {
                        $composer$iv$iv$iv4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
                    void var98_75 = $composer$iv6 = $composer$iv$iv$iv4;
                    RowScope cfr_ignored_2 = (RowScope)RowScopeInstance.INSTANCE;
                    TextStyle textStyle2 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer5, 6).getTitleMedium(), (long)0L, (long)labelSize, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
                    FontWeight fontWeight2 = FontWeight.Companion.getBold();
                    long l4 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer5, 6).getPrimary-0d7_KjU();
                    TextKt.Text-Nvy7gAk((String)"\u2022", null, (long)l4, null, (long)0L, null, (FontWeight)fontWeight2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle2, (Composer)$composer5, (int)1572870, (int)0, (int)131002);
                    textStyle2 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer5, 6).getBodyMedium(), (long)0L, (long)labelSize, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFD, null);
                    long l5 = Color.copy-wmQWz5c$default((long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer5, 6).getOnSurface-0d7_KjU(), (float)0.9f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                    TextKt.Text-Nvy7gAk((String)item, null, (long)l5, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle2, (Composer)$composer5, (int)0, (int)0, (int)131066);
                    $composer$iv$iv$iv4.endNode();
                }
                $composer4.endReplaceGroup();
                $composer$iv$iv$iv3.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(680628792);
                $composer2.endReplaceGroup();
            }
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer2, (int)6);
            Object object3 = UpdateInstallerKt.message(UpdateScreenKt.UpdateScreen$lambda$0((State<? extends UpdateInstallState>)downloadState$delegate));
            if (object3 == null) {
                $composer2.startReplaceGroup(680729293);
                $composer2.endReplaceGroup();
            } else {
                long l6;
                $composer2.startReplaceGroup(680729294);
                message = object3;
                int modifier$iv$iv3 = TextAlign.Companion.getCenter-e0LSkKk();
                if (UpdateScreenKt.UpdateScreen$lambda$0((State<? extends UpdateInstallState>)downloadState$delegate) instanceof UpdateInstallState.Error) {
                    $composer2.startReplaceGroup(698623601);
                    var105_80 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getError-0d7_KjU();
                    $composer2.endReplaceGroup();
                    l6 = var105_80;
                } else {
                    $composer2.startReplaceGroup(698625560);
                    var105_80 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU();
                    $composer2.endReplaceGroup();
                    l6 = var105_80;
                }
                long l7 = l6;
                TextKt.Text-Nvy7gAk((String)message, null, (long)l7, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)modifier$iv$iv3), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0, (int)0, (int)261114);
                $composer2.endReplaceGroup();
            }
            MutableState mutableState2 = webError$delegate;
            State state2 = (State)mutableState2;
            object3 = (String)state2.getValue();
            if (object3 == null) {
                $composer2.startReplaceGroup(681010432);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(681010433);
                message = object3;
                TextKt.Text-Nvy7gAk((String)message, null, (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getError-0d7_KjU(), null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)TextAlign.Companion.getCenter-e0LSkKk()), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0, (int)0, (int)261114);
                $composer2.endReplaceGroup();
            }
            verticalArrangement$iv = UpdateScreenKt.UpdateScreen$lambda$0((State<? extends UpdateInstallState>)downloadState$delegate);
            object3 = verticalArrangement$iv instanceof UpdateInstallState.Downloading ? (UpdateInstallState.Downloading)verticalArrangement$iv : null;
            if (object3 == null) {
                $composer2.startReplaceGroup(681167385);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(681167386);
                message = object3;
                Integer progress = ((UpdateInstallState.Downloading)message).getProgress();
                if (progress == null) {
                    $composer2.startReplaceGroup(-422097945);
                    ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)0L, (long)0L, (int)0, (float)0.0f, (Composer)$composer2, (int)6, (int)30);
                    $composer2.endReplaceGroup();
                } else {
                    Object object4;
                    $composer2.startReplaceGroup(-422095662);
                    $this$cache$iv2 = $composer2;
                    boolean invalid$iv = $composer2.changed((Object)progress);
                    it$iv = $this$cache$iv2.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        value$iv = () -> UpdateScreenKt.UpdateScreen$lambda$4$0$3$0$0(progress);
                        $this$cache$iv2.updateRememberedValue((Object)value$iv);
                        object4 = value$iv;
                    } else {
                        object4 = it$iv;
                    }
                    Function0 function06 = (Function0)object4;
                    ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0)function06, (Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (long)0L, (long)0L, (int)0, (float)0.0f, null, (Composer)$composer2, (int)48, (int)124);
                    $composer2.endReplaceGroup();
                }
                $composer2.endReplaceGroup();
            }
            if (!StringsKt.isBlank((CharSequence)updateInfo.getDownloadUrl())) {
                Object object5;
                $composer2.startReplaceGroup(681544842);
                boolean bl = !(UpdateScreenKt.UpdateScreen$lambda$0((State<? extends UpdateInstallState>)downloadState$delegate) instanceof UpdateInstallState.Downloading);
                verticalArrangement$iv = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
                message = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f));
                function02 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getError-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, (Composer)$composer2, 24624, 12);
                $this$cache$iv2 = $composer2;
                boolean invalid$iv = $composer.changedInstance((Object)installer) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)updateInfo));
                it$iv = $this$cache$iv2.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    value$iv = () -> UpdateScreenKt.UpdateScreen$lambda$4$0$4$0(installer, updateInfo, webError$delegate);
                    $this$cache$iv2.updateRememberedValue((Object)value$iv);
                    object5 = value$iv;
                } else {
                    object5 = it$iv;
                }
                Function0 progress = (Function0)object5;
                ButtonKt.Button((Function0)progress, (Modifier)verticalArrangement$iv, (boolean)bl, (Shape)((Shape)message), (ButtonColors)function02, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)381207341, (boolean)true, (arg_0, arg_1, arg_2) -> UpdateScreenKt.UpdateScreen$lambda$4$0$5(downloadState$delegate, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)0x30000030, (int)480);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(682494744);
                $composer2.endReplaceGroup();
            }
            verticalArrangement$iv = $composer2;
            boolean invalid$iv = false | $composer.changedInstance((Object)uriHandler) | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)updateInfo));
            Object it$iv3 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Function0 value$iv3 = () -> UpdateScreenKt.UpdateScreen$lambda$4$0$6$0($this$UpdateScreen_u24lambda_u244_u240, uriHandler, updateInfo, webError$delegate);
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                function0 = value$iv3;
            } else {
                void var10_20;
                function0 = var10_20;
            }
            Function0 function07 = function0;
            ButtonKt.OutlinedButton((Function0)function07, (Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (boolean)false, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f))), null, null, null, null, null, ComposableSingletons$UpdateScreenKt.INSTANCE.getLambda$1632941084$KawaiiAnimesKMP_composeApp(), (Composer)$composer2, (int)0x30000030, (int)500);
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        if ((scopeUpdateScope = var2_2.endRestartGroup()) != null) {
            void var3_3;
            void var1_1;
            UpdateInfo updateInfo2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> UpdateScreenKt.UpdateScreen$lambda$5(updateInfo2, (Modifier)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    private static final UpdateInstallState UpdateScreen$lambda$0(State<? extends UpdateInstallState> $downloadState$delegate) {
        State<? extends UpdateInstallState> state2 = $downloadState$delegate;
        return (UpdateInstallState)state2.getValue();
    }

    private static final String UpdateScreen$lambda$2(MutableState<String> $webError$delegate) {
        State state2 = (State)$webError$delegate;
        return (String)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void UpdateScreen$lambda$3(MutableState<String> $webError$delegate, String string2) {
        void var1_1;
        MutableState<String> mutableState;
        mutableState.setValue((Object)var1_1);
    }

    private static final float UpdateScreen$lambda$4$0$3$0$0(Integer $progress) {
        return (float)$progress.intValue() / 100.0f;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit UpdateScreen$lambda$4$0$4$0(UpdateInstaller $installer, UpdateInfo $updateInfo, MutableState $webError$delegate) {
        void var1_1;
        UpdateInstaller updateInstaller;
        UpdateScreenKt.UpdateScreen$lambda$3((MutableState<String>)$webError$delegate, null);
        updateInstaller.start(var1_1.getDownloadUrl());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=381207341, startOffset=8465, endOffset=8923)
    private static final Unit UpdateScreen$lambda$4$0$5(State $downloadState$delegate, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            String string2;
            Object object;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)381207341, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.UpdateScreen.<anonymous>.<anonymous>.<anonymous> (UpdateScreen.kt:187)");
            }
            IconKt.Icon-ww6aTOc((ImageVector)DownloadKt.getDownload((Icons.Filled)Icons.INSTANCE.getDefault()), null, (Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f)), (long)0L, (Composer)$composer, (int)432, (int)8);
            SpacerKt.Spacer((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer, (int)6);
            object = UpdateScreenKt.UpdateScreen$lambda$0((State<? extends UpdateInstallState>)object);
            Intrinsics.checkNotNullParameter((Object)object, (String)"<this>");
            if (Intrinsics.areEqual((Object)object, (Object)UpdateInstallState.PermissionRequired.INSTANCE)) {
                string2 = "Permitir instalaci\u00f3n";
            } else if (Intrinsics.areEqual((Object)object, (Object)UpdateInstallState.ReadyToInstall.INSTANCE)) {
                string2 = "Instalar actualizaci\u00f3n";
            } else if (Intrinsics.areEqual((Object)object, (Object)UpdateInstallState.InstallerOpened.INSTANCE)) {
                string2 = UpdateInstaller_desktopKt.getUpdatePlatform() == UpdatePlatform.IOS ? "Volver a abrir actualizaci\u00f3n" : "Volver a abrir instalador";
            } else if (object instanceof UpdateInstallState.Downloading) {
                string2 = "Descargando\u2026";
            } else if (object instanceof UpdateInstallState.Error) {
                string2 = "Reintentar descarga";
            } else if (Intrinsics.areEqual((Object)object, (Object)UpdateInstallState.Idle.INSTANCE)) {
                string2 = UpdateInstaller_desktopKt.getUpdatePlatform() == UpdatePlatform.IOS ? "Abrir actualizaci\u00f3n" : "Descargar actualizaci\u00f3n";
            } else {
                throw new NoWhenBranchMatchedException();
            }
            TextKt.Text-Nvy7gAk((String)string2, null, (long)0L, null, (long)0L, null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0x180000, (int)0, (int)262078);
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
    private static final Unit UpdateScreen$lambda$4$0$6$0(ColumnScope $this_Column, UriHandler $uriHandler, UpdateInfo $updateInfo, MutableState $webError$delegate) {
        String string2;
        Object object;
        MutableState mutableState = $webError$delegate;
        try {
            void var1_2;
            var1_2.openUri($updateInfo.getDownloadUrlWeb());
            object = Result.constructor-impl((Object)Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        MutableState mutableState2 = mutableState;
        object = Result.exceptionOrNull-impl((Object)object);
        if (object != null) {
            void var2_3;
            object = mutableState2;
            string2 = "No se pudo abrir la web. Usa un navegador para visitar " + var2_3.getDownloadUrlWeb() + ".";
            mutableState2 = object;
        } else {
            string2 = null;
        }
        UpdateScreenKt.UpdateScreen$lambda$3((MutableState<String>)mutableState2, string2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit UpdateScreen$lambda$5(UpdateInfo $updateInfo, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        UpdateScreenKt.UpdateScreen($updateInfo, (Modifier)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }
}

