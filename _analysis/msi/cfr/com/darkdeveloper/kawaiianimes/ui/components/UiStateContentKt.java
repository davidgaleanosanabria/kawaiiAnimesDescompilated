/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.material3.ButtonKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.TextKt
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
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.semantics.LiveRegionMode
 *  androidx.compose.ui.semantics.SemanticsModifierKt
 *  androidx.compose.ui.semantics.SemanticsPropertiesKt
 *  androidx.compose.ui.semantics.SemanticsPropertyReceiver
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String1_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a3\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0006\u001aI\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0010\u001aK\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00132\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0015\u001a_\u0010\u0016\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0013H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u00a2\u0006\u0002\u0010\u0019\u00a8\u0006\u001a"}, d2={"LoadingStateContent", "", "modifier", "Landroidx/compose/ui/Modifier;", "message", "", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "EmptyStateContent", "title", "description", "mascotPose", "Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;Landroidx/compose/runtime/Composer;II)V", "ErrorStateContent", "onRetry", "Lkotlin/Function0;", "retryLabel", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "MessageStateContent", "actionLabel", "onAction", "(Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nUiStateContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UiStateContent.kt\ncom/darkdeveloper/kawaiianimes/ui/components/UiStateContentKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,139:1\n142#2:140\n142#2:175\n142#2:176\n142#2:181\n142#2:216\n142#2:217\n142#2:218\n142#2:219\n1047#3,6:141\n1047#3,6:182\n87#4,6:147\n94#4:180\n87#4,6:188\n94#4:223\n81#5,6:153\n88#5,6:168\n96#5:179\n81#5,6:194\n88#5,6:209\n96#5:222\n402#6,9:159\n411#6:174\n412#6,2:177\n402#6,9:200\n411#6:215\n412#6,2:220\n*S KotlinDebug\n*F\n+ 1 UiStateContent.kt\ncom/darkdeveloper/kawaiianimes/ui/components/UiStateContentKt\n*L\n46#1:140\n51#1:175\n52#1:176\n106#1:181\n112#1:216\n120#1:217\n129#1:218\n132#1:219\n47#1:141,6\n107#1:182,6\n43#1:147,6\n43#1:180\n103#1:188,6\n103#1:223\n43#1:153,6\n43#1:168,6\n43#1:179\n103#1:194,6\n103#1:209,6\n103#1:222\n43#1:159,9\n43#1:174\n43#1:177,2\n103#1:200,9\n103#1:215\n103#1:220,2\n*E\n"})
public final class UiStateContentKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1438749926, startOffset=1768, endOffset=2495)
    public static final void LoadingStateContent(Modifier modifier, String message, Composer $composer, int $changed, int n) {
        void var2_2;
        int $dirty;
        block22: {
            int n2;
            int n3;
            block21: {
                block20: {
                    $composer = $composer.startRestartGroup(-1438749926);
                    $dirty = $changed;
                    if ((n & 1) == 0) break block20;
                    n3 = $dirty;
                    n2 = 6;
                    break block21;
                }
                if (($changed & 6) != 0) break block22;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 4 : 2;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (n & 2) == 0 && $composer.changed((Object)message) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            Object object;
            Object value$iv;
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 1) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((n & 2) != 0) {
                    message = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getState_loading(Res.string.INSTANCE), (Composer)$composer, (int)0);
                    $dirty &= 0xFFFFFF8F;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 2) != 0) {
                    $dirty &= 0xFFFFFF8F;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1438749926, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.LoadingStateContent (UiStateContent.kt:41)");
            }
            Modifier modifier2 = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)24.0f));
            boolean bl = false;
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Modifier modifier3 = modifier2;
                it$iv = UiStateContentKt::LoadingStateContent$lambda$0$0;
                modifier2 = modifier3;
                bl = false;
                value$iv = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (Function1)object;
            value$iv = SemanticsModifierKt.semantics$default((Modifier)modifier2, (boolean)bl, (Function1)it$iv, (int)1, null);
            it$iv = Alignment.Companion.getCenterHorizontally();
            $this$cache$iv = Arrangement.INSTANCE.getCenter();
            $this$cache$iv = (Arrangement.Vertical)$this$cache$iv;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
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
            ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)40.0f)), (long)0L, (float)0.0f, (long)0L, (int)0, (float)0.0f, (Composer)$composer2, (int)6, (int)62);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (Composer)$composer2, (int)6);
            TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodyLarge();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU();
            int n4 = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)message, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n4), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)(0xE & $dirty >> 3), (int)0, (int)130042);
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
            Modifier modifier4;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> UiStateContentKt.LoadingStateContent$lambda$2(modifier4, (String)var1_1, (int)var3_3, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-407685865, startOffset=2509, endOffset=2923)
    public static final void EmptyStateContent(String title, String description, Modifier modifier, StateMascotPose mascotPose, Composer $composer, int $changed, int n) {
        int $dirty;
        block28: {
            int n2;
            int n3;
            block27: {
                block26: {
                    block25: {
                        int n4;
                        int n5;
                        block24: {
                            block23: {
                                $composer = $composer.startRestartGroup(-407685865);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= (n & 1) == 0 && $composer.changed((Object)title) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= (n & 2) == 0 && $composer.changed((Object)description) ? 32 : 16;
                                }
                                if ((n & 4) == 0) break block23;
                                n5 = $dirty;
                                n4 = 384;
                                break block24;
                            }
                            if (($changed & 0x180) != 0) break block25;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)modifier) ? 256 : 128;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 8) == 0) break block26;
                    n3 = $dirty;
                    n2 = 3072;
                    break block27;
                }
                if (($changed & 0xC00) != 0) break block28;
                n3 = $dirty;
                StateMascotPose stateMascotPose = mascotPose;
                n2 = $composer.changed(stateMascotPose == null ? -1 : ((Enum)stateMascotPose).ordinal()) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 1) != 0) {
                    title = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getState_no_results(Res.string.INSTANCE), (Composer)$composer, (int)0);
                    $dirty &= 0xFFFFFFF1;
                }
                if ((n & 2) != 0) {
                    description = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getState_no_results_hint(Res.string.INSTANCE), (Composer)$composer, (int)0);
                    $dirty &= 0xFFFFFF8F;
                }
                if ((n & 4) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((n & 8) != 0) {
                    mascotPose = StateMascotPose.Search;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 1) != 0) {
                    $dirty &= 0xFFFFFFF1;
                }
                if ((n & 2) != 0) {
                    $dirty &= 0xFFFFFF8F;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-407685865, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.EmptyStateContent (UiStateContent.kt:67)");
            }
            UiStateContentKt.MessageStateContent(title, description, mascotPose, modifier, null, null, $composer, 0xE & $dirty | 0x70 & $dirty | 0x380 & $dirty >> 3 | 0x1C00 & $dirty << 3, 48);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> UiStateContentKt.EmptyStateContent$lambda$0(string2, (String)var1_1, (Modifier)var2_2, (StateMascotPose)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=967213265, startOffset=2937, endOffset=3364)
    public static final void ErrorStateContent(String message, Function0<Unit> onRetry, Modifier modifier, String retryLabel, Composer $composer, int $changed, int n) {
        int $dirty;
        block19: {
            int n2;
            int n3;
            block18: {
                block17: {
                    Intrinsics.checkNotNullParameter((Object)message, (String)"message");
                    $composer = $composer.startRestartGroup(967213265);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)message) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changedInstance(onRetry) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block17;
                    n3 = $dirty;
                    n2 = 384;
                    break block18;
                }
                if (($changed & 0x180) != 0) break block19;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= (n & 8) == 0 && $composer.changed((Object)retryLabel) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            $composer.startDefaults();
            if (($changed & 1) == 0 || $composer.getDefaultsInvalid()) {
                if ((n & 4) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if ((n & 8) != 0) {
                    retryLabel = StringResourcesKt.stringResource((StringResource)String1_commonMainKt.getState_retry(Res.string.INSTANCE), (Composer)$composer, (int)0);
                    $dirty &= 0xFFFFE3FF;
                }
            } else {
                $composer.skipToGroupEnd();
                if ((n & 8) != 0) {
                    $dirty &= 0xFFFFE3FF;
                }
            }
            $composer.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)967213265, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.ErrorStateContent (UiStateContent.kt:82)");
            }
            UiStateContentKt.MessageStateContent(message, null, StateMascotPose.Error, modifier, onRetry != null ? retryLabel : null, onRetry, $composer, 0x1B0 | 0xE & $dirty | 0x1C00 & $dirty << 3 | 0x70000 & $dirty << 12, 0);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> UiStateContentKt.ErrorStateContent$lambda$0(string2, (Function0)var1_1, (Modifier)var2_2, (String)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1966586556, startOffset=3386, endOffset=4798)
    private static final void MessageStateContent(String title, String description, StateMascotPose mascotPose, Modifier modifier, String actionLabel, Function0<Unit> onAction, Composer $composer, int $changed, int n) {
        int $dirty;
        block33: {
            int n2;
            int n3;
            block32: {
                block31: {
                    block30: {
                        int n4;
                        int n5;
                        block29: {
                            block28: {
                                $composer = $composer.startRestartGroup(-1966586556);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= $composer.changed((Object)title) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= $composer.changed((Object)description) ? 32 : 16;
                                }
                                if (($changed & 0x180) == 0) {
                                    $dirty |= $composer.changed(((Enum)mascotPose).ordinal()) ? 256 : 128;
                                }
                                if (($changed & 0xC00) == 0) {
                                    $dirty |= $composer.changed((Object)modifier) ? 2048 : 1024;
                                }
                                if ((n & 0x10) == 0) break block28;
                                n5 = $dirty;
                                n4 = 24576;
                                break block29;
                            }
                            if (($changed & 0x6000) != 0) break block30;
                            n5 = $dirty;
                            n4 = $composer.changed((Object)actionLabel) ? 16384 : 8192;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x20) == 0) break block31;
                    n3 = $dirty;
                    n2 = 196608;
                    break block32;
                }
                if (($changed & 0x30000) != 0) break block33;
                n3 = $dirty;
                n2 = $composer.changedInstance(onAction) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            Object object;
            Object value$iv;
            if ((n & 0x10) != 0) {
                actionLabel = null;
            }
            if ((n & 0x20) != 0) {
                onAction = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1966586556, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.MessageStateContent (UiStateContent.kt:101)");
            }
            Modifier modifier2 = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxSize$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)24.0f));
            boolean bl = false;
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Modifier modifier3 = modifier2;
                it$iv = UiStateContentKt::MessageStateContent$lambda$0$0;
                modifier2 = modifier3;
                bl = false;
                value$iv = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (Function1)object;
            value$iv = SemanticsModifierKt.semantics$default((Modifier)modifier2, (boolean)bl, (Function1)it$iv, (int)1, null);
            it$iv = Alignment.Companion.getCenterHorizontally();
            $this$cache$iv = Arrangement.INSTANCE.getCenter();
            $this$cache$iv = (Arrangement.Vertical)$this$cache$iv;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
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
            StateMascotKt.StateMascot-6a0pyJM(mascotPose, null, 0.0f, (Composer)$composer2, 0xE & $dirty >> 6, 6);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f)), (Composer)$composer2, (int)6);
            Object object2 = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleMedium();
            long l = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnBackground-0d7_KjU();
            int n6 = TextAlign.Companion.getCenter-e0LSkKk();
            TextKt.Text-Nvy7gAk((String)title, null, (long)l, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n6), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)object2, (Composer)$composer2, (int)(0xE & $dirty), (int)0, (int)130042);
            object2 = description;
            if (!(object2 == null || StringsKt.isBlank((CharSequence)object2))) {
                $composer2.startReplaceGroup(301530220);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)8.0f)), (Composer)$composer2, (int)6);
                object2 = description;
                TextStyle textStyle = MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getBodyMedium();
                long l2 = MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getOnSurfaceVariant-0d7_KjU();
                int n7 = TextAlign.Companion.getCenter-e0LSkKk();
                TextKt.Text-Nvy7gAk((String)object2, null, (long)l2, null, (long)0L, null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n7), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)(0xE & $dirty >> 3), (int)0, (int)130042);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(301814676);
                $composer2.endReplaceGroup();
            }
            if (actionLabel != null && onAction != null) {
                $composer2.startReplaceGroup(301876149);
                SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f)), (Composer)$composer2, (int)6);
                ButtonKt.Button(onAction, (Modifier)SizeKt.sizeIn-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)48.0f), (float)Dp.constructor-impl((float)48.0f), (float)0.0f, (float)0.0f, (int)12, null), (boolean)false, null, null, null, null, null, null, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)1693663500, (boolean)true, (arg_0, arg_1, arg_2) -> UiStateContentKt.MessageStateContent$lambda$1$0(actionLabel, arg_0, arg_1, arg_2), (Composer)$composer2, (int)54)), (Composer)$composer2, (int)(0x30000030 | 0xE & $dirty >> 15), (int)508);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(302121204);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> UiStateContentKt.MessageStateContent$lambda$2(string2, (String)var1_1, (StateMascotPose)var2_2, (Modifier)var3_3, actionLabel, onAction, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final Unit LoadingStateContent$lambda$0$0(SemanticsPropertyReceiver $this$semantics) {
        SemanticsPropertyReceiver semanticsPropertyReceiver;
        Intrinsics.checkNotNullParameter((Object)$this$semantics, (String)"$this$semantics");
        SemanticsPropertiesKt.setLiveRegion-hR3wRGc((SemanticsPropertyReceiver)semanticsPropertyReceiver, (int)LiveRegionMode.Companion.getPolite-0phEisY());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LoadingStateContent$lambda$2(Modifier $modifier, String $message, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        UiStateContentKt.LoadingStateContent($modifier, (String)var1_1, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)), (int)var3_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit EmptyStateContent$lambda$0(String $title, String $description, Modifier $modifier, StateMascotPose $mascotPose, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        UiStateContentKt.EmptyStateContent($title, (String)var1_1, (Modifier)var2_2, (StateMascotPose)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ErrorStateContent$lambda$0(String $message, Function0 $onRetry, Modifier $modifier, String $retryLabel, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        UiStateContentKt.ErrorStateContent($message, (Function0<Unit>)var1_1, (Modifier)var2_2, (String)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit MessageStateContent$lambda$0$0(SemanticsPropertyReceiver $this$semantics) {
        SemanticsPropertyReceiver semanticsPropertyReceiver;
        Intrinsics.checkNotNullParameter((Object)$this$semantics, (String)"$this$semantics");
        SemanticsPropertiesKt.setLiveRegion-hR3wRGc((SemanticsPropertyReceiver)semanticsPropertyReceiver, (int)LiveRegionMode.Companion.getPolite-0phEisY());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1693663500, startOffset=4731, endOffset=4780)
    private static final Unit MessageStateContent$lambda$1$0(String $actionLabel, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)$this$Button, (String)"$this$Button");
        if ($composer.shouldExecute(($changed & 0x11) != 16, $changed & 1)) {
            String string2;
            if (ComposerKt.isTraceInProgress()) {
                void var3_3;
                ComposerKt.traceEventStart((int)1693663500, (int)var3_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.MessageStateContent.<anonymous>.<anonymous> (UiStateContent.kt:133)");
            }
            TextKt.Text-Nvy7gAk((String)string2, null, (long)0L, null, (long)0L, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)0, (int)0, (int)262142);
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
    private static final Unit MessageStateContent$lambda$2(String $title, String $description, StateMascotPose $mascotPose, Modifier $modifier, String $actionLabel, Function0 $onAction, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        UiStateContentKt.MessageStateContent($title, (String)var1_1, (StateMascotPose)var2_2, (Modifier)var3_3, $actionLabel, (Function0<Unit>)$onAction, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

