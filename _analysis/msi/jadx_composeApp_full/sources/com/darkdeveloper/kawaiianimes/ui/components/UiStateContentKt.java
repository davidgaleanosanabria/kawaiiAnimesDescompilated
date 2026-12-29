package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: UiStateContent.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/UiStateContentKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a3\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001aI\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0010\u001aK\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00132\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0015\u001a_\u0010\u0016\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0013H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0019¨\u0006\u001a"}, d2 = {"LoadingStateContent", "", "modifier", "Landroidx/compose/ui/Modifier;", "message", "", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "EmptyStateContent", "title", "description", "mascotPose", "Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;Landroidx/compose/runtime/Composer;II)V", "ErrorStateContent", "onRetry", "Lkotlin/Function0;", "retryLabel", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "MessageStateContent", "actionLabel", "onAction", "(Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nUiStateContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UiStateContent.kt\ncom/darkdeveloper/kawaiianimes/ui/components/UiStateContentKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,139:1\n142#2:140\n142#2:175\n142#2:176\n142#2:181\n142#2:216\n142#2:217\n142#2:218\n142#2:219\n1047#3,6:141\n1047#3,6:182\n87#4,6:147\n94#4:180\n87#4,6:188\n94#4:223\n81#5,6:153\n88#5,6:168\n96#5:179\n81#5,6:194\n88#5,6:209\n96#5:222\n402#6,9:159\n411#6:174\n412#6,2:177\n402#6,9:200\n411#6:215\n412#6,2:220\n*S KotlinDebug\n*F\n+ 1 UiStateContent.kt\ncom/darkdeveloper/kawaiianimes/ui/components/UiStateContentKt\n*L\n46#1:140\n51#1:175\n52#1:176\n106#1:181\n112#1:216\n120#1:217\n129#1:218\n132#1:219\n47#1:141,6\n107#1:182,6\n43#1:147,6\n43#1:180\n103#1:188,6\n103#1:223\n43#1:153,6\n43#1:168,6\n43#1:179\n103#1:194,6\n103#1:209,6\n103#1:222\n43#1:159,9\n43#1:174\n43#1:177,2\n103#1:200,9\n103#1:215\n103#1:220,2\n*E\n"})
public final class UiStateContentKt {
    private static final Unit LoadingStateContent$lambda$2(Modifier $modifier, String $message, int $$changed, int $$default, Composer $composer, int $force) {
        LoadingStateContent($modifier, $message, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit EmptyStateContent$lambda$0(String $title, String $description, Modifier $modifier, StateMascotPose $mascotPose, int $$changed, int $$default, Composer $composer, int $force) {
        EmptyStateContent($title, $description, $modifier, $mascotPose, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ErrorStateContent$lambda$0(String $message, Function0 $onRetry, Modifier $modifier, String $retryLabel, int $$changed, int $$default, Composer $composer, int $force) {
        ErrorStateContent($message, $onRetry, $modifier, $retryLabel, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit MessageStateContent$lambda$2(String $title, String $description, StateMascotPose $mascotPose, Modifier $modifier, String $actionLabel, Function0 $onAction, int $$changed, int $$default, Composer $composer, int $force) {
        MessageStateContent($title, $description, $mascotPose, $modifier, $actionLabel, $onAction, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:45:0x0105  */
    /* JADX WARN: Code duplicated, block: B:46:0x0123  */
    /* JADX WARN: Code duplicated, block: B:49:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:53:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:57:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:63:0x02ce A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1438749926, startOffset = 1768, endOffset = 2495)
    @Composable
    public static final void LoadingStateContent(Modifier modifier, String message, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier2;
        boolean z2;
        Object it$iv;
        Object obj;
        Function0 factory$iv$iv$iv;
        int i4;
        Composer $composer2 = $composer.startRestartGroup(-1438749926);
        int $dirty = $changed;
        if ((i & 1) == 0) {
            if (($changed & 6) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 4 : 2;
            }
            if (($changed & 48) == 0) {
                int i5 = $dirty;
                if ((i & 2) == 0 || !$composer2.changed(message)) {
                    i4 = 16;
                } else {
                    i4 = 32;
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.startDefaults();
                if (($changed & 1) != 0 || $composer2.getDefaultsInvalid()) {
                    if ((i & 1) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 2) != 0) {
                        message = StringResourcesKt.stringResource(String1_commonMainKt.getState_loading(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -113;
                    }
                } else {
                    $composer2.skipToGroupEnd();
                    if ((i & 2) != 0) {
                        $dirty &= -113;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1438749926, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.LoadingStateContent (UiStateContent.kt:41)");
                }
                modifier2 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f));
                z2 = false;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object it$iv2 = UiStateContentKt::LoadingStateContent$lambda$0$0;
                    modifier2 = modifier2;
                    z2 = false;
                    $composer2.updateRememberedValue(it$iv2);
                    obj = it$iv2;
                } else {
                    obj = it$iv;
                }
                Modifier modifier$iv = SemanticsModifierKt.semantics$default(modifier2, z2, (Function1) obj, 1, (Object) null);
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getCenter();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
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
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40.0f)), 0L, 0.0f, 0L, 0, 0.0f, $composer2, 6, 62);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(message, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyLarge(), $composer2, 14 & ($dirty >> 3), 0, 130042);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                String str = message;
                scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                    return LoadingStateContent$lambda$2(r1, r2, r3, r4, v4, v5);
                });
            }
        }
        i2 = $dirty;
        i3 = 6;
        $dirty = i2 | i3;
        if (($changed & 48) == 0) {
            int i6 = $dirty;
            if ((i & 2) == 0) {
                i4 = 16;
            } else {
                i4 = 16;
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.startDefaults();
            if (($changed & 1) != 0) {
                if ((i & 1) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 2) != 0) {
                    message = StringResourcesKt.stringResource(String1_commonMainKt.getState_loading(Res.string.INSTANCE), $composer2, 0);
                    $dirty &= -113;
                }
            } else {
                if ((i & 1) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 2) != 0) {
                    message = StringResourcesKt.stringResource(String1_commonMainKt.getState_loading(Res.string.INSTANCE), $composer2, 0);
                    $dirty &= -113;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1438749926, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.LoadingStateContent (UiStateContent.kt:41)");
            }
            modifier2 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f));
            z2 = false;
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object it$iv3 = UiStateContentKt::LoadingStateContent$lambda$0$0;
                modifier2 = modifier2;
                z2 = false;
                $composer2.updateRememberedValue(it$iv3);
                obj = it$iv3;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv2 = SemanticsModifierKt.semantics$default(modifier2, z2, (Function1) obj, 1, (Object) null);
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getCenter();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 54);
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
            ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40.0f)), 0L, 0.0f, 0L, 0, 0.0f, $composer2, 6, 62);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(message, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyLarge(), $composer2, 14 & ($dirty >> 3), 0, 130042);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier4 = modifier;
            String str2 = message;
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return LoadingStateContent$lambda$2(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final Unit LoadingStateContent$lambda$0$0(SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setLiveRegion-hR3wRGc($this$semantics, LiveRegionMode.Companion.getPolite-0phEisY());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:33:0x009a  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:54:0x0102  */
    /* JADX WARN: Code duplicated, block: B:56:0x0109  */
    /* JADX WARN: Code duplicated, block: B:59:0x0124  */
    /* JADX WARN: Code duplicated, block: B:62:0x013f  */
    /* JADX WARN: Code duplicated, block: B:65:0x014e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0185  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e8 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -407685865, startOffset = 2509, endOffset = 2923)
    @Composable
    public static final void EmptyStateContent(String title, String description, Modifier modifier, StateMascotPose mascotPose, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int iOrdinal;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer $composer2 = $composer.startRestartGroup(-407685865);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ((i & 1) == 0 && $composer2.changed(title)) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ((i & 2) == 0 && $composer2.changed(description)) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i4 = $dirty;
                    if (mascotPose == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = mascotPose.ordinal();
                    }
                    if ($composer2.changed(iOrdinal)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                }
                if (($dirty & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0 || $composer2.getDefaultsInvalid()) {
                        if ((i & 1) != 0) {
                            title = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -15;
                        }
                        if ((i & 2) != 0) {
                            description = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results_hint(Res.string.INSTANCE), $composer2, 0);
                            $dirty &= -113;
                        }
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            mascotPose = StateMascotPose.Search;
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                        if ((i & 1) != 0) {
                            $dirty &= -15;
                        }
                        if ((i & 2) != 0) {
                            $dirty &= -113;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-407685865, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.EmptyStateContent (UiStateContent.kt:67)");
                    }
                    MessageStateContent(title, description, mascotPose, modifier, null, null, $composer2, (14 & $dirty) | (112 & $dirty) | (896 & ($dirty >> 3)) | (7168 & ($dirty << 3)), 48);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str = title;
                    String str2 = description;
                    Modifier modifier2 = modifier;
                    StateMascotPose stateMascotPose = mascotPose;
                    scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                        return EmptyStateContent$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                    });
                }
            }
            i4 = $dirty;
            i5 = 3072;
            $dirty = i4 | i5;
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 1) != 0) {
                        title = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -15;
                    }
                    if ((i & 2) != 0) {
                        description = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results_hint(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -113;
                    }
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        mascotPose = StateMascotPose.Search;
                    }
                } else {
                    if ((i & 1) != 0) {
                        title = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -15;
                    }
                    if ((i & 2) != 0) {
                        description = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results_hint(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -113;
                    }
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        mascotPose = StateMascotPose.Search;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-407685865, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.EmptyStateContent (UiStateContent.kt:67)");
                }
                MessageStateContent(title, description, mascotPose, modifier, null, null, $composer2, (14 & $dirty) | (112 & $dirty) | (896 & ($dirty >> 3)) | (7168 & ($dirty << 3)), 48);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str3 = title;
                String str4 = description;
                Modifier modifier3 = modifier;
                StateMascotPose stateMascotPose2 = mascotPose;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return EmptyStateContent$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i4 = $dirty;
                if (mascotPose == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = mascotPose.ordinal();
                }
                if ($composer2.changed(iOrdinal)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 1) != 0) {
                        title = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -15;
                    }
                    if ((i & 2) != 0) {
                        description = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results_hint(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -113;
                    }
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        mascotPose = StateMascotPose.Search;
                    }
                } else {
                    if ((i & 1) != 0) {
                        title = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -15;
                    }
                    if ((i & 2) != 0) {
                        description = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results_hint(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -113;
                    }
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        mascotPose = StateMascotPose.Search;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-407685865, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.EmptyStateContent (UiStateContent.kt:67)");
                }
                MessageStateContent(title, description, mascotPose, modifier, null, null, $composer2, (14 & $dirty) | (112 & $dirty) | (896 & ($dirty >> 3)) | (7168 & ($dirty << 3)), 48);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str5 = title;
                String str6 = description;
                Modifier modifier4 = modifier;
                StateMascotPose stateMascotPose3 = mascotPose;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return EmptyStateContent$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i4 = $dirty;
        i5 = 3072;
        $dirty = i4 | i5;
        if (($dirty & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            $composer2.startDefaults();
            if (($changed & 1) != 0) {
                if ((i & 1) != 0) {
                    title = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results(Res.string.INSTANCE), $composer2, 0);
                    $dirty &= -15;
                }
                if ((i & 2) != 0) {
                    description = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results_hint(Res.string.INSTANCE), $composer2, 0);
                    $dirty &= -113;
                }
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    mascotPose = StateMascotPose.Search;
                }
            } else {
                if ((i & 1) != 0) {
                    title = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results(Res.string.INSTANCE), $composer2, 0);
                    $dirty &= -15;
                }
                if ((i & 2) != 0) {
                    description = StringResourcesKt.stringResource(String1_commonMainKt.getState_no_results_hint(Res.string.INSTANCE), $composer2, 0);
                    $dirty &= -113;
                }
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    mascotPose = StateMascotPose.Search;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-407685865, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.EmptyStateContent (UiStateContent.kt:67)");
            }
            MessageStateContent(title, description, mascotPose, modifier, null, null, $composer2, (14 & $dirty) | (112 & $dirty) | (896 & ($dirty >> 3)) | (7168 & ($dirty << 3)), 48);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            String str7 = title;
            String str8 = description;
            Modifier modifier5 = modifier;
            StateMascotPose stateMascotPose4 = mascotPose;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return EmptyStateContent$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:38:0x00be  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0135  */
    /* JADX WARN: Code duplicated, block: B:59:0x0149  */
    /* JADX WARN: Code duplicated, block: B:60:0x014d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0179  */
    /* JADX WARN: Code duplicated, block: B:67:0x018b  */
    /* JADX WARN: Code duplicated, block: B:70:0x019f A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 967213265, startOffset = 2937, endOffset = 3364)
    @Composable
    public static final void ErrorStateContent(String message, Function0<Unit> function0, Modifier modifier, String retryLabel, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        String str;
        int i4;
        Intrinsics.checkNotNullParameter(message, "message");
        Composer $composer2 = $composer.startRestartGroup(967213265);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(message) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if (($changed & 3072) == 0) {
                int i5 = $dirty;
                if ((i & 8) == 0 || !$composer2.changed(retryLabel)) {
                    i4 = 1024;
                } else {
                    i4 = 2048;
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0 || $composer2.getDefaultsInvalid()) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        retryLabel = StringResourcesKt.stringResource(String1_commonMainKt.getState_retry(Res.string.INSTANCE), $composer2, 0);
                        $dirty &= -7169;
                    }
                } else {
                    $composer2.skipToGroupEnd();
                    if ((i & 8) != 0) {
                        $dirty &= -7169;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(967213265, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ErrorStateContent (UiStateContent.kt:82)");
                }
                StateMascotPose stateMascotPose = StateMascotPose.Error;
                Modifier modifier2 = modifier;
                if (function0 != null) {
                    str = retryLabel;
                } else {
                    str = null;
                }
                MessageStateContent(message, null, stateMascotPose, modifier2, str, function0, $composer2, 432 | (14 & $dirty) | (7168 & ($dirty << 3)) | (458752 & ($dirty << 12)), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                String str2 = retryLabel;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return ErrorStateContent$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($changed & 3072) == 0) {
            int i6 = $dirty;
            if ((i & 8) == 0) {
                i4 = 1024;
            } else {
                i4 = 1024;
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            $composer2.startDefaults();
            if (($changed & 1) != 0) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    retryLabel = StringResourcesKt.stringResource(String1_commonMainKt.getState_retry(Res.string.INSTANCE), $composer2, 0);
                    $dirty &= -7169;
                }
            } else {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    retryLabel = StringResourcesKt.stringResource(String1_commonMainKt.getState_retry(Res.string.INSTANCE), $composer2, 0);
                    $dirty &= -7169;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(967213265, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ErrorStateContent (UiStateContent.kt:82)");
            }
            StateMascotPose stateMascotPose2 = StateMascotPose.Error;
            Modifier modifier4 = modifier;
            if (function0 != null) {
                str = retryLabel;
            } else {
                str = null;
            }
            MessageStateContent(message, null, stateMascotPose2, modifier4, str, function0, $composer2, 432 | (14 & $dirty) | (7168 & ($dirty << 3)) | (458752 & ($dirty << 12)), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            String str3 = retryLabel;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return ErrorStateContent$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0455 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00df  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:52:0x0103  */
    /* JADX WARN: Code duplicated, block: B:53:0x0107  */
    /* JADX WARN: Code duplicated, block: B:56:0x0114  */
    /* JADX WARN: Code duplicated, block: B:58:0x011c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0127  */
    /* JADX WARN: Code duplicated, block: B:64:0x0130  */
    /* JADX WARN: Code duplicated, block: B:67:0x0161  */
    /* JADX WARN: Code duplicated, block: B:68:0x017f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:74:0x0212  */
    /* JADX WARN: Code duplicated, block: B:75:0x021e  */
    /* JADX WARN: Code duplicated, block: B:78:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:80:0x0300  */
    /* JADX WARN: Code duplicated, block: B:83:0x0308  */
    /* JADX WARN: Code duplicated, block: B:84:0x0381  */
    /* JADX WARN: Code duplicated, block: B:87:0x0396  */
    /* JADX WARN: Code duplicated, block: B:90:0x040b  */
    /* JADX WARN: Code duplicated, block: B:94:0x042b  */
    /* JADX WARN: Code duplicated, block: B:97:0x043d  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1966586556, startOffset = 3386, endOffset = 4798)
    @Composable
    private static final void MessageStateContent(String title, String description, StateMascotPose mascotPose, Modifier modifier, String actionLabel, Function0<Unit> function0, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier2;
        boolean z2;
        Object it$iv;
        Object obj;
        Function0 factory$iv$iv$iv;
        String str;
        boolean z3;
        Composer $composer2 = $composer.startRestartGroup(-1966586556);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(description) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(mascotPose.ordinal()) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(actionLabel) ? 16384 : 8192;
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i4 = $dirty;
                    if ($composer2.changedInstance(function0)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 16) != 0) {
                        actionLabel = null;
                    }
                    if ((i & 32) != 0) {
                        function0 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1966586556, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.MessageStateContent (UiStateContent.kt:101)");
                    }
                    modifier2 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f));
                    z2 = false;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object it$iv2 = UiStateContentKt::MessageStateContent$lambda$0$0;
                        modifier2 = modifier2;
                        z2 = false;
                        $composer2.updateRememberedValue(it$iv2);
                        obj = it$iv2;
                    } else {
                        obj = it$iv;
                    }
                    Modifier modifier$iv = SemanticsModifierKt.semantics$default(modifier2, z2, (Function1) obj, 1, (Object) null);
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getCenter();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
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
                    StateMascotKt.m928StateMascot6a0pyJM(mascotPose, null, 0.0f, $composer2, 14 & ($dirty >> 6), 6);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 14 & $dirty, 0, 130042);
                    str = description;
                    if (str != null || StringsKt.isBlank(str)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        $composer2.startReplaceGroup(301814676);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(301530220);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                        TextKt.Text-Nvy7gAk(description, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurfaceVariant-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 14 & ($dirty >> 3), 0, 130042);
                        $composer2.endReplaceGroup();
                    }
                    if (actionLabel != null || function0 == null) {
                        $composer2.startReplaceGroup(302121204);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(301876149);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), $composer2, 6);
                        String str2 = actionLabel;
                        ButtonKt.Button(function0, SizeKt.sizeIn-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(48.0f), Dp.constructor-impl(48.0f), 0.0f, 0.0f, 12, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1693663500, true, (v1, v2, v3) -> {
                            return MessageStateContent$lambda$1$0(r11, v1, v2, v3);
                        }, $composer2, 54), $composer2, 805306416 | (14 & ($dirty >> 15)), 508);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str3 = actionLabel;
                    Function0<Unit> function1 = function0;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return MessageStateContent$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 196608;
            $dirty = i4 | i5;
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 16) != 0) {
                    actionLabel = null;
                }
                if ((i & 32) != 0) {
                    function0 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1966586556, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.MessageStateContent (UiStateContent.kt:101)");
                }
                modifier2 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f));
                z2 = false;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object it$iv3 = UiStateContentKt::MessageStateContent$lambda$0$0;
                    modifier2 = modifier2;
                    z2 = false;
                    $composer2.updateRememberedValue(it$iv3);
                    obj = it$iv3;
                } else {
                    obj = it$iv;
                }
                Modifier modifier$iv2 = SemanticsModifierKt.semantics$default(modifier2, z2, (Function1) obj, 1, (Object) null);
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getCenter();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 54);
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
                StateMascotKt.m928StateMascot6a0pyJM(mascotPose, null, 0.0f, $composer2, 14 & ($dirty >> 6), 6);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 14 & $dirty, 0, 130042);
                str = description;
                if (str != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (z3) {
                    $composer2.startReplaceGroup(301530220);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(description, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurfaceVariant-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 14 & ($dirty >> 3), 0, 130042);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(301814676);
                    $composer2.endReplaceGroup();
                }
                if (actionLabel != null) {
                    $composer2.startReplaceGroup(302121204);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(302121204);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str4 = actionLabel;
                Function0<Unit> function2 = function0;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return MessageStateContent$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i4 = $dirty;
                if ($composer2.changedInstance(function0)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 16) != 0) {
                    actionLabel = null;
                }
                if ((i & 32) != 0) {
                    function0 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1966586556, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.MessageStateContent (UiStateContent.kt:101)");
                }
                modifier2 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f));
                z2 = false;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object it$iv4 = UiStateContentKt::MessageStateContent$lambda$0$0;
                    modifier2 = modifier2;
                    z2 = false;
                    $composer2.updateRememberedValue(it$iv4);
                    obj = it$iv4;
                } else {
                    obj = it$iv;
                }
                Modifier modifier$iv3 = SemanticsModifierKt.semantics$default(modifier2, z2, (Function1) obj, 1, (Object) null);
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getCenter();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 54);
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
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                StateMascotKt.m928StateMascot6a0pyJM(mascotPose, null, 0.0f, $composer2, 14 & ($dirty >> 6), 6);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 14 & $dirty, 0, 130042);
                str = description;
                if (str != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (z3) {
                    $composer2.startReplaceGroup(301530220);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                    TextKt.Text-Nvy7gAk(description, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurfaceVariant-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 14 & ($dirty >> 3), 0, 130042);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(301814676);
                    $composer2.endReplaceGroup();
                }
                if (actionLabel != null) {
                    $composer2.startReplaceGroup(302121204);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(302121204);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                String str5 = actionLabel;
                Function0<Unit> function3 = function0;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return MessageStateContent$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 196608;
        $dirty = i4 | i5;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 16) != 0) {
                actionLabel = null;
            }
            if ((i & 32) != 0) {
                function0 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1966586556, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.MessageStateContent (UiStateContent.kt:101)");
            }
            modifier2 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(24.0f));
            z2 = false;
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object it$iv5 = UiStateContentKt::MessageStateContent$lambda$0$0;
                modifier2 = modifier2;
                z2 = false;
                $composer2.updateRememberedValue(it$iv5);
                obj = it$iv5;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv4 = SemanticsModifierKt.semantics$default(modifier2, z2, (Function1) obj, 1, (Object) null);
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getCenter();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 54);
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
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            StateMascotKt.m928StateMascot6a0pyJM(mascotPose, null, 0.0f, $composer2, 14 & ($dirty >> 6), 6);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(title, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 14 & $dirty, 0, 130042);
            str = description;
            if (str != null) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (z3) {
                $composer2.startReplaceGroup(301530220);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
                TextKt.Text-Nvy7gAk(description, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurfaceVariant-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 14 & ($dirty >> 3), 0, 130042);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(301814676);
                $composer2.endReplaceGroup();
            }
            if (actionLabel != null) {
                $composer2.startReplaceGroup(302121204);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(302121204);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            String str6 = actionLabel;
            Function0<Unit> function4 = function0;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return MessageStateContent$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Unit MessageStateContent$lambda$0$0(SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setLiveRegion-hR3wRGc($this$semantics, LiveRegionMode.Companion.getPolite-0phEisY());
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1693663500, startOffset = 4731, endOffset = 4780)
    @Composable
    private static final Unit MessageStateContent$lambda$1$0(String $actionLabel, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1693663500, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.MessageStateContent.<anonymous>.<anonymous> (UiStateContent.kt:133)");
            }
            TextKt.Text-Nvy7gAk($actionLabel, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }
}
