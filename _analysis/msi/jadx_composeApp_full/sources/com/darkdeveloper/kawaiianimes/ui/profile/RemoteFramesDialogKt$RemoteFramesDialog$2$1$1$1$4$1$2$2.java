package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import coil3.compose.SingletonAsyncImageKt;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameOption;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RemoteFramesDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/RemoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$2.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
@SourceDebugExtension({"SMAP\nRemoteFramesDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteFramesDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/RemoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$2\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,114:1\n142#2:115\n142#2:148\n87#3:116\n84#3,9:117\n94#3:152\n81#4,6:126\n88#4,6:141\n96#4:151\n402#5,9:132\n411#5:147\n412#5,2:149\n*S KotlinDebug\n*F\n+ 1 RemoteFramesDialog.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/RemoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$2\n*L\n98#1:115\n101#1:148\n97#1:116\n97#1:117,9\n97#1:152\n97#1:126,6\n97#1:141,6\n97#1:151\n97#1:132,9\n97#1:147\n97#1:149,2\n*E\n"})
final class RemoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    private /* synthetic */ RemoteProfileFrames $repository;
    private /* synthetic */ RemoteFrameOption $frame;

    RemoteFramesDialogKt$RemoteFramesDialog$2$1$1$1$4$1$2$2(RemoteProfileFrames $repository, RemoteFrameOption $frame) {
        this.$repository = $repository;
        this.$frame = $frame;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1897397502, startOffset = 4931, endOffset = 5596)
    @Composable
    private void invoke(ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1897397502, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RemoteFramesDialog.kt:96)");
        }
        Modifier modifier$iv = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(8.0f));
        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
        RemoteProfileFrames remoteProfileFrames = this.$repository;
        RemoteFrameOption remoteFrameOption = this.$frame;
        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer, 48);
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
        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
        SingletonAsyncImageKt.AsyncImage-10Xjiaw(RemoteProfileFrames.thumbnail(remoteFrameOption.getId()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(72.0f)), (Function1) null, (Function1) null, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, 0, false, $composer, 432, 0, 2040);
        TextKt.Text-Nvy7gAk(remoteFrameOption.getTitle(), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelMedium(), $composer, 0, 24960, 109566);
        $composer.endNode();
        if (ComposerKt.isTraceInProgress()) {
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        Composer composer = (Composer) p2;
        int iIntValue = ((Number) p3).intValue();
        Intrinsics.checkNotNullParameter((ColumnScope) p1, "$this$Card");
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1897397502, iIntValue, -1, "com.darkdeveloper.kawaiianimes.ui.profile.RemoteFramesDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RemoteFramesDialog.kt:96)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(8.0f));
            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
            RemoteProfileFrames remoteProfileFrames = this.$repository;
            RemoteFrameOption remoteFrameOption = this.$frame;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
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
            Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer2, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            SingletonAsyncImageKt.AsyncImage-10Xjiaw(RemoteProfileFrames.thumbnail(remoteFrameOption.getId()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(72.0f)), (Function1) null, (Function1) null, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, 0, false, composer, 432, 0, 2040);
            TextKt.Text-Nvy7gAk(remoteFrameOption.getTitle(), (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelMedium(), composer, 0, 24960, 109566);
            composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
