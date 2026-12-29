package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DownloadKt;
import androidx.compose.material.icons.filled.WarningKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.UriHandler;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInfo;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstallState;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstallerKt;
import com.darkdeveloper.kawaiianimes.data.update.UpdateInstaller_desktopKt;
import com.darkdeveloper.kawaiianimes.data.update.UpdatePlatform;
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
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UpdateScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/UpdateScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002"}, d2 = {"UpdateScreen", "", "updateInfo", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInfo;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "downloadState", "Lcom/darkdeveloper/kawaiianimes/data/update/UpdateInstallState;", "webError", ""})
@SourceDebugExtension({"SMAP\nUpdateScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/components/UpdateScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,222:1\n75#2:223\n1047#3,6:224\n1047#3,6:381\n1047#3,6:388\n1047#3,6:394\n70#4:230\n68#4,8:231\n77#4:408\n81#5,6:239\n88#5,6:254\n81#5,6:269\n88#5,6:284\n81#5,6:305\n88#5,6:320\n81#5,6:348\n88#5,6:363\n96#5:372\n96#5:377\n96#5:403\n96#5:407\n402#6,9:245\n411#6:260\n402#6,9:275\n411#6:290\n402#6,9:311\n411#6:326\n402#6,9:354\n411#6,3:369\n412#6,2:375\n412#6,2:401\n412#6,2:405\n142#7:261\n142#7:262\n142#7:291\n142#7:292\n142#7:293\n142#7:294\n142#7:295\n142#7:341\n142#7:379\n142#7:387\n142#7:400\n142#7:413\n142#7:414\n87#8,6:263\n87#8:296\n85#8,8:297\n94#8:378\n94#8:404\n1550#9:327\n1639#9,5:328\n1745#9:333\n1820#9,3:334\n777#9:337\n873#9,2:338\n2199#9:340\n2200#9:374\n99#10,6:342\n106#10:373\n1#11:380\n85#12:409\n85#12:410\n117#12,2:411\n*S KotlinDebug\n*F\n+ 1 UpdateScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/components/UpdateScreenKt\n*L\n65#1:223\n68#1:224,6\n174#1:381,6\n179#1:388,6\n203#1:394,6\n73#1:230\n73#1:231,8\n73#1:408\n73#1:239,6\n73#1:254,6\n79#1:269,6\n79#1:284,6\n117#1:305,6\n117#1:320,6\n142#1:348,6\n142#1:363,6\n142#1:372\n117#1:377\n79#1:403\n73#1:407\n73#1:245,9\n73#1:260\n79#1:275,9\n79#1:290\n117#1:311,9\n117#1:326\n142#1:354,9\n142#1:369,3\n117#1:375,2\n79#1:401,2\n73#1:405,2\n83#1:261\n85#1:262\n92#1:291\n116#1:292\n120#1:293\n122#1:294\n123#1:295\n144#1:341\n163#1:379\n182#1:387\n208#1:400\n191#1:413\n193#1:414\n79#1:263,6\n117#1:296\n117#1:297,8\n117#1:378\n79#1:404\n132#1:327\n132#1:328,5\n138#1:333\n138#1:334,3\n139#1:337\n139#1:338,2\n141#1:340\n141#1:374\n142#1:342,6\n142#1:373\n67#1:409\n68#1:410\n68#1:411,2\n*E\n"})
public final class UpdateScreenKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit UpdateScreen$lambda$5(UpdateInfo $updateInfo, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        UpdateScreen($updateInfo, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final UpdateInstallState UpdateScreen$lambda$0(State<? extends UpdateInstallState> state) {
        return (UpdateInstallState) state.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x0864  */
    /* JADX WARN: Code duplicated, block: B:101:0x0870  */
    /* JADX WARN: Code duplicated, block: B:104:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:107:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:108:0x0a01  */
    /* JADX WARN: Code duplicated, block: B:110:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:111:0x0a45  */
    /* JADX WARN: Code duplicated, block: B:115:0x0ab1  */
    /* JADX WARN: Code duplicated, block: B:116:0x0ac4  */
    /* JADX WARN: Code duplicated, block: B:119:0x0b1d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0b25  */
    /* JADX WARN: Code duplicated, block: B:123:0x0b2c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0b3f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0b56  */
    /* JADX WARN: Code duplicated, block: B:127:0x0b82  */
    /* JADX WARN: Code duplicated, block: B:131:0x0bb3  */
    /* JADX WARN: Code duplicated, block: B:137:0x0c0f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0c13  */
    /* JADX WARN: Code duplicated, block: B:140:0x0c17  */
    /* JADX WARN: Code duplicated, block: B:142:0x0c2b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0c2f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0c95  */
    /* JADX WARN: Code duplicated, block: B:156:0x0cb6  */
    /* JADX WARN: Code duplicated, block: B:159:0x0d0f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0d48  */
    /* JADX WARN: Code duplicated, block: B:172:0x0d69  */
    /* JADX WARN: Code duplicated, block: B:177:0x0dd2  */
    /* JADX WARN: Code duplicated, block: B:180:0x0de5  */
    /* JADX WARN: Code duplicated, block: B:183:0x0df6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:189:0x0794 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0767 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:37:0x0101  */
    /* JADX WARN: Code duplicated, block: B:40:0x019a  */
    /* JADX WARN: Code duplicated, block: B:43:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:44:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:47:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:50:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:51:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:57:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:58:0x0480  */
    /* JADX WARN: Code duplicated, block: B:61:0x049f  */
    /* JADX WARN: Code duplicated, block: B:62:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x0565  */
    /* JADX WARN: Code duplicated, block: B:69:0x0579  */
    /* JADX WARN: Code duplicated, block: B:70:0x0585  */
    /* JADX WARN: Code duplicated, block: B:74:0x0673  */
    /* JADX WARN: Code duplicated, block: B:76:0x0694  */
    /* JADX WARN: Code duplicated, block: B:77:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:82:0x06f9 A[LOOP:1: B:80:0x06ef->B:82:0x06f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:86:0x0771  */
    /* JADX WARN: Code duplicated, block: B:88:0x078c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0790  */
    /* JADX WARN: Code duplicated, block: B:95:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:97:0x0850  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1698093138, startOffset = 2746, endOffset = 9872)
    @Composable
    public static final void UpdateScreen(UpdateInfo updateInfo, Modifier modifier, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        UriHandler uriHandler;
        UpdateInstaller installer;
        State downloadState$delegate;
        Object it$iv;
        Object obj;
        State state;
        long bodySize;
        long labelSize;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        ColumnScope $this$UpdateScreen_u24lambda_u244_u240;
        boolean z2;
        boolean z3;
        String message;
        long j;
        String str;
        UpdateInstallState updateInstallStateUpdateScreen$lambda$0;
        UpdateInstallState.Downloading downloading;
        UpdateInstallState.Downloading downloading2;
        Integer progress;
        boolean invalid$iv;
        Object obj2;
        boolean z4;
        boolean z5;
        boolean invalid$iv2;
        Object obj3;
        boolean z6;
        boolean z7;
        boolean invalid$iv3;
        Object obj4;
        Function0 factory$iv$iv$iv3;
        Collection destination$iv$iv;
        Collection destination$iv$iv2;
        Collection destination$iv$iv3;
        Function0 factory$iv$iv$iv4;
        boolean z8;
        Iterable iterableListOf;
        Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
        Composer $composer2 = $composer.startRestartGroup(-1698093138);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(updateInfo) : $composer2.changedInstance(updateInfo) ? 4 : 2;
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
                    ComposerKt.traceEventStart(-1698093138, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.UpdateScreen (UpdateScreen.kt:63)");
                }
                CompositionLocal this_$iv = CompositionLocalsKt.getLocalUriHandler();
                uriHandler = (UriHandler) $composer2.consume(this_$iv);
                installer = UpdateInstaller_desktopKt.rememberUpdateInstaller($composer2, 0);
                downloadState$delegate = SnapshotStateKt.collectAsState(installer.getState(), (CoroutineContext) null, (SnapshotMutationPolicy) null, $composer2, 0, 3);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                state = (MutableState) obj;
                long titleSize = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs($composer2, 6);
                bodySize = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs($composer2, 6);
                labelSize = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs($composer2, 6);
                Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.fillMaxWidth(Modifier.Companion, 0.85f), false, null, false, $composer2, 6, 7), 0.0f, Dp.constructor-impl(32.0f), 1, (Object) null);
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(16.0f));
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                $this$UpdateScreen_u24lambda_u244_u240 = ColumnScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(WarningKt.getWarning(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(64.0f)), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), $composer2, 432, 0);
                TextKt.Text-Nvy7gAk("Actualización Requerida", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), 0L, titleSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 1572870, 0, 129978);
                if (StringsKt.isBlank(updateInfo.getLatestVersion())) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    $composer2.startReplaceGroup(678003185);
                    TextKt.Text-Nvy7gAk("Versión " + updateInfo.getLatestVersion() + " disponible", (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyLarge(), 0L, bodySize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 0, 130042);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(678331320);
                    $composer2.endReplaceGroup();
                }
                if (updateInfo.getChangelogList().isEmpty()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    $composer2.startReplaceGroup(678481918);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                    Modifier modifier$iv3 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(16.0f));
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("Novedades:", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), 0L, bodySize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 1572870, 0, 131002);
                    Iterable<String> $this$flatMapTo$iv$iv = updateInfo.getChangelogList();
                    destination$iv$iv = new ArrayList();
                    for (String logText : $this$flatMapTo$iv$iv) {
                        if (StringsKt.contains$default(logText, "\n", false, 2, (Object) null)) {
                            iterableListOf = StringsKt.split$default(logText, new String[]{"\n"}, false, 0, 6, (Object) null);
                        } else {
                            iterableListOf = CollectionsKt.listOf(logText);
                        }
                        Iterable list$iv$iv = iterableListOf;
                        CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
                    }
                    Iterable $this$map$iv = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        String it = (String) item$iv$iv;
                        destination$iv$iv2.add(StringsKt.trim(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim(it).toString(), "•"), "-"), "*")).toString());
                    }
                    Iterable $this$filterTo$iv$iv = (List) destination$iv$iv2;
                    destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        if (((String) element$iv$iv).length() > 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            destination$iv$iv3.add(element$iv$iv);
                        }
                    }
                    List<String> items = (List) destination$iv$iv3;
                    $composer2.startReplaceGroup(1896520334);
                    for (String item : items) {
                        Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
                        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                        factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv4);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope = RowScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk("•", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), 0L, labelSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 1572870, 0, 131002);
                        TextKt.Text-Nvy7gAk(item, (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, labelSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 0, 131066);
                        $composer2.endNode();
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(680628792);
                    $composer2.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                message = UpdateInstallerKt.message(UpdateScreen$lambda$0(downloadState$delegate));
                if (message == null) {
                    $composer2.startReplaceGroup(680729293);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(680729294);
                    int i4 = TextAlign.Companion.getCenter-e0LSkKk();
                    if (UpdateScreen$lambda$0(downloadState$delegate) instanceof UpdateInstallState.Error) {
                        $composer2.startReplaceGroup(698623601);
                        long j2 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU();
                        $composer2.endReplaceGroup();
                        j = j2;
                    } else {
                        $composer2.startReplaceGroup(698625560);
                        long j3 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU();
                        $composer2.endReplaceGroup();
                        j = j3;
                    }
                    TextKt.Text-Nvy7gAk(message, (Modifier) null, j, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(i4), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 261114);
                    Unit unit = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                str = (String) state.getValue();
                if (str == null) {
                    $composer2.startReplaceGroup(681010432);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(681010433);
                    TextKt.Text-Nvy7gAk(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 261114);
                    Unit unit3 = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                }
                updateInstallStateUpdateScreen$lambda$0 = UpdateScreen$lambda$0(downloadState$delegate);
                if (updateInstallStateUpdateScreen$lambda$0 instanceof UpdateInstallState.Downloading) {
                    downloading = (UpdateInstallState.Downloading) updateInstallStateUpdateScreen$lambda$0;
                } else {
                    downloading = null;
                }
                downloading2 = downloading;
                if (downloading == null) {
                    $composer2.startReplaceGroup(681167385);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(681167386);
                    progress = downloading2.getProgress();
                    if (progress == null) {
                        $composer2.startReplaceGroup(-422097945);
                        ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0L, 0L, 0, 0.0f, $composer2, 6, 30);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-422095662);
                        invalid$iv = $composer2.changed(progress);
                        Object it$iv2 = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv2 = () -> {
                                return UpdateScreen$lambda$4$0$3$0$0(r0);
                            };
                            $composer2.updateRememberedValue(value$iv2);
                            obj2 = value$iv2;
                        } else {
                            obj2 = it$iv2;
                        }
                        ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) obj2, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0L, 0L, 0, 0.0f, (Function1) null, $composer2, 48, 124);
                        $composer2.endReplaceGroup();
                    }
                    Unit unit5 = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                }
                if (StringsKt.isBlank(updateInfo.getDownloadUrl())) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4) {
                    $composer2.startReplaceGroup(681544842);
                    if (UpdateScreen$lambda$0(downloadState$delegate) instanceof UpdateInstallState.Downloading) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    boolean z9 = z6;
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                    ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, $composer2, 24624, 12);
                    boolean zChangedInstance = $composer2.changedInstance(installer);
                    if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(updateInfo))) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    invalid$iv3 = zChangedInstance | z7;
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = () -> {
                            return UpdateScreen$lambda$4$0$4$0(r0, r1, r2);
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        obj4 = value$iv3;
                    } else {
                        obj4 = it$iv3;
                    }
                    ButtonKt.Button((Function0) obj4, modifierFillMaxWidth$default, z9, shape, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(381207341, true, (v1, v2, v3) -> {
                        return UpdateScreen$lambda$4$0$5(r11, v1, v2, v3);
                    }, $composer2, 54), $composer2, 805306416, 480);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(682494744);
                    $composer2.endReplaceGroup();
                }
                boolean zChangedInstance2 = false | $composer2.changedInstance(uriHandler);
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(updateInfo))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv2 = zChangedInstance2 | z5;
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = () -> {
                        return UpdateScreen$lambda$4$0$6$0(r0, r1, r2, r3);
                    };
                    $composer2.updateRememberedValue(value$iv4);
                    obj3 = value$iv4;
                } else {
                    obj3 = it$iv4;
                }
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Shape shape2 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                ComposableSingletons$UpdateScreenKt composableSingletons$UpdateScreenKt = ComposableSingletons$UpdateScreenKt.INSTANCE;
                ButtonKt.OutlinedButton((Function0) obj3, modifierFillMaxWidth$default2, false, shape2, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$UpdateScreenKt.lambda$1632941084, $composer2, 805306416, 500);
                $composer2.endNode();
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
                    return UpdateScreen$lambda$5(r1, r2, r3, r4, v4, v5);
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
                ComposerKt.traceEventStart(-1698093138, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.UpdateScreen (UpdateScreen.kt:63)");
            }
            CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalUriHandler();
            uriHandler = (UriHandler) $composer2.consume(this_$iv2);
            installer = UpdateInstaller_desktopKt.rememberUpdateInstaller($composer2, 0);
            downloadState$delegate = SnapshotStateKt.collectAsState(installer.getState(), (CoroutineContext) null, (SnapshotMutationPolicy) null, $composer2, 0, 3);
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv5);
                obj = value$iv5;
            } else {
                obj = it$iv;
            }
            state = (MutableState) obj;
            long titleSize2 = Dimens.INSTANCE.m1855sectionTitleSize5XXgJZs($composer2, 6);
            bodySize = Dimens.INSTANCE.m1860overviewTextSize5XXgJZs($composer2, 6);
            labelSize = Dimens.INSTANCE.m1859subtitleTextSize5XXgJZs($composer2, 6);
            Modifier modifier$iv5 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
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
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            Modifier modifier$iv6 = PaddingKt.padding-VpY3zN4$default(KeyboardScrollKt.verticalScrollWithKeyboard(SizeKt.fillMaxWidth(Modifier.Companion, 0.85f), false, null, false, $composer2, 6, 7), 0.0f, Dp.constructor-impl(32.0f), 1, (Object) null);
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(16.0f));
            MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 54);
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            $this$UpdateScreen_u24lambda_u244_u240 = ColumnScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(WarningKt.getWarning(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(64.0f)), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), $composer2, 432, 0);
            TextKt.Text-Nvy7gAk("Actualización Requerida", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getHeadlineMedium(), 0L, titleSize2, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 1572870, 0, 129978);
            if (StringsKt.isBlank(updateInfo.getLatestVersion())) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                $composer2.startReplaceGroup(678003185);
                TextKt.Text-Nvy7gAk("Versión " + updateInfo.getLatestVersion() + " disponible", (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyLarge(), 0L, bodySize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 0, 130042);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(678331320);
                $composer2.endReplaceGroup();
            }
            if (updateInfo.getChangelogList().isEmpty()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                $composer2.startReplaceGroup(678481918);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer2, 6);
                Modifier modifier$iv7 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(16.0f));
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 6);
                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Novedades:", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), 0L, bodySize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 1572870, 0, 131002);
                Iterable<String> $this$flatMapTo$iv$iv2 = updateInfo.getChangelogList();
                destination$iv$iv = new ArrayList();
                while (r0.hasNext()) {
                    if (StringsKt.contains$default(logText, "\n", false, 2, (Object) null)) {
                        iterableListOf = StringsKt.split$default(logText, new String[]{"\n"}, false, 0, 6, (Object) null);
                    } else {
                        iterableListOf = CollectionsKt.listOf(logText);
                    }
                    Iterable list$iv$iv2 = iterableListOf;
                    CollectionsKt.addAll(destination$iv$iv, list$iv$iv2);
                }
                Iterable $this$map$iv2 = (List) destination$iv$iv;
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                while (r0.hasNext()) {
                    String it2 = (String) item$iv$iv;
                    destination$iv$iv2.add(StringsKt.trim(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim(it2).toString(), "•"), "-"), "*")).toString());
                }
                Iterable $this$filterTo$iv$iv2 = (List) destination$iv$iv2;
                destination$iv$iv3 = new ArrayList();
                while (r0.hasNext()) {
                    if (((String) element$iv$iv).length() > 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        destination$iv$iv3.add(element$iv$iv);
                    }
                }
                List<String> items2 = (List) destination$iv$iv3;
                $composer2.startReplaceGroup(1896520334);
                while (r0.hasNext()) {
                    Modifier modifier$iv8 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
                    int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk("•", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), 0L, labelSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 1572870, 0, 131002);
                    TextKt.Text-Nvy7gAk(item, (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), 0L, labelSize, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 0, 0, 131066);
                    $composer2.endNode();
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(680628792);
                $composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            message = UpdateInstallerKt.message(UpdateScreen$lambda$0(downloadState$delegate));
            if (message == null) {
                $composer2.startReplaceGroup(680729293);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(680729294);
                int i5 = TextAlign.Companion.getCenter-e0LSkKk();
                if (UpdateScreen$lambda$0(downloadState$delegate) instanceof UpdateInstallState.Error) {
                    $composer2.startReplaceGroup(698623601);
                    long j4 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU();
                    $composer2.endReplaceGroup();
                    j = j4;
                } else {
                    $composer2.startReplaceGroup(698625560);
                    long j5 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU();
                    $composer2.endReplaceGroup();
                    j = j5;
                }
                TextKt.Text-Nvy7gAk(message, (Modifier) null, j, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(i5), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 261114);
                Unit unit7 = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit8 = Unit.INSTANCE;
            }
            str = (String) state.getValue();
            if (str == null) {
                $composer2.startReplaceGroup(681010432);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(681010433);
                TextKt.Text-Nvy7gAk(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 261114);
                Unit unit9 = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit10 = Unit.INSTANCE;
            }
            updateInstallStateUpdateScreen$lambda$0 = UpdateScreen$lambda$0(downloadState$delegate);
            if (updateInstallStateUpdateScreen$lambda$0 instanceof UpdateInstallState.Downloading) {
                downloading = (UpdateInstallState.Downloading) updateInstallStateUpdateScreen$lambda$0;
            } else {
                downloading = null;
            }
            downloading2 = downloading;
            if (downloading == null) {
                $composer2.startReplaceGroup(681167385);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(681167386);
                progress = downloading2.getProgress();
                if (progress == null) {
                    $composer2.startReplaceGroup(-422097945);
                    ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0L, 0L, 0, 0.0f, $composer2, 6, 30);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-422095662);
                    invalid$iv = $composer2.changed(progress);
                    Object it$iv5 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv6 = () -> {
                            return UpdateScreen$lambda$4$0$3$0$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv6);
                        obj2 = value$iv6;
                    } else {
                        Object value$iv7 = () -> {
                            return UpdateScreen$lambda$4$0$3$0$0(r0);
                        };
                        $composer2.updateRememberedValue(value$iv7);
                        obj2 = value$iv7;
                    }
                    ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) obj2, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0L, 0L, 0, 0.0f, (Function1) null, $composer2, 48, 124);
                    $composer2.endReplaceGroup();
                }
                Unit unit11 = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit12 = Unit.INSTANCE;
            }
            if (StringsKt.isBlank(updateInfo.getDownloadUrl())) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                $composer2.startReplaceGroup(681544842);
                if (UpdateScreen$lambda$0(downloadState$delegate) instanceof UpdateInstallState.Downloading) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z10 = z6;
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Shape shape3 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
                ButtonColors buttonColors2 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getError-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, $composer2, 24624, 12);
                boolean zChangedInstance3 = $composer2.changedInstance(installer);
                if (($dirty & 14) != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                invalid$iv3 = zChangedInstance3 | z7;
                Object it$iv6 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv8 = () -> {
                        return UpdateScreen$lambda$4$0$4$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv8);
                    obj4 = value$iv8;
                } else {
                    Object value$iv9 = () -> {
                        return UpdateScreen$lambda$4$0$4$0(r0, r1, r2);
                    };
                    $composer2.updateRememberedValue(value$iv9);
                    obj4 = value$iv9;
                }
                ButtonKt.Button((Function0) obj4, modifierFillMaxWidth$default3, z10, shape3, buttonColors2, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(381207341, true, (v1, v2, v3) -> {
                    return UpdateScreen$lambda$4$0$5(r11, v1, v2, v3);
                }, $composer2, 54), $composer2, 805306416, 480);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(682494744);
                $composer2.endReplaceGroup();
            }
            boolean zChangedInstance4 = false | $composer2.changedInstance(uriHandler);
            if (($dirty & 14) != 4) {
                z5 = true;
            } else {
                z5 = true;
            }
            invalid$iv2 = zChangedInstance4 | z5;
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv10 = () -> {
                    return UpdateScreen$lambda$4$0$6$0(r0, r1, r2, r3);
                };
                $composer2.updateRememberedValue(value$iv10);
                obj3 = value$iv10;
            } else {
                Object value$iv11 = () -> {
                    return UpdateScreen$lambda$4$0$6$0(r0, r1, r2, r3);
                };
                $composer2.updateRememberedValue(value$iv11);
                obj3 = value$iv11;
            }
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Shape shape4 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f));
            ComposableSingletons$UpdateScreenKt composableSingletons$UpdateScreenKt2 = ComposableSingletons$UpdateScreenKt.INSTANCE;
            ButtonKt.OutlinedButton((Function0) obj3, modifierFillMaxWidth$default4, false, shape4, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$UpdateScreenKt.lambda$1632941084, $composer2, 805306416, 500);
            $composer2.endNode();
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
                return UpdateScreen$lambda$5(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final String UpdateScreen$lambda$2(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final float UpdateScreen$lambda$4$0$3$0$0(Integer $progress) {
        return $progress.intValue() / 100.0f;
    }

    private static final Unit UpdateScreen$lambda$4$0$4$0(UpdateInstaller $installer, UpdateInfo $updateInfo, MutableState $webError$delegate) {
        $webError$delegate.setValue(null);
        $installer.start($updateInfo.getDownloadUrl());
        return Unit.INSTANCE;
    }

    private static final Unit UpdateScreen$lambda$4$0$6$0(ColumnScope $this_Column, UriHandler $uriHandler, UpdateInfo $updateInfo, MutableState $webError$delegate) {
        Object obj;
        String str;
        try {
            Result.Companion companion = Result.Companion;
            $uriHandler.openUri($updateInfo.getDownloadUrlWeb());
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        MutableState mutableState = $webError$delegate;
        if (Result.exceptionOrNull-impl(obj) != null) {
            mutableState = mutableState;
            str = "No se pudo abrir la web. Usa un navegador para visitar " + $updateInfo.getDownloadUrlWeb() + ".";
        } else {
            str = null;
        }
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 381207341, startOffset = 8465, endOffset = 8923)
    @Composable
    private static final Unit UpdateScreen$lambda$4$0$5(State $downloadState$delegate, RowScope $this$Button, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(381207341, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.UpdateScreen.<anonymous>.<anonymous>.<anonymous> (UpdateScreen.kt:187)");
            }
            IconKt.Icon-ww6aTOc(DownloadKt.getDownload(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
            UpdateInstallState updateInstallStateUpdateScreen$lambda$0 = UpdateScreen$lambda$0($downloadState$delegate);
            Intrinsics.checkNotNullParameter(updateInstallStateUpdateScreen$lambda$0, "<this>");
            if (Intrinsics.areEqual(updateInstallStateUpdateScreen$lambda$0, UpdateInstallState.PermissionRequired.INSTANCE)) {
                str = "Permitir instalación";
            } else if (Intrinsics.areEqual(updateInstallStateUpdateScreen$lambda$0, UpdateInstallState.ReadyToInstall.INSTANCE)) {
                str = "Instalar actualización";
            } else if (Intrinsics.areEqual(updateInstallStateUpdateScreen$lambda$0, UpdateInstallState.InstallerOpened.INSTANCE)) {
                str = UpdateInstaller_desktopKt.getUpdatePlatform() == UpdatePlatform.IOS ? "Volver a abrir actualización" : "Volver a abrir instalador";
            } else if (updateInstallStateUpdateScreen$lambda$0 instanceof UpdateInstallState.Downloading) {
                str = "Descargando…";
            } else if (updateInstallStateUpdateScreen$lambda$0 instanceof UpdateInstallState.Error) {
                str = "Reintentar descarga";
            } else {
                if (!Intrinsics.areEqual(updateInstallStateUpdateScreen$lambda$0, UpdateInstallState.Idle.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                str = UpdateInstaller_desktopKt.getUpdatePlatform() == UpdatePlatform.IOS ? "Abrir actualización" : "Descargar actualización";
            }
            TextKt.Text-Nvy7gAk(str, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 1572864, 0, 262078);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
