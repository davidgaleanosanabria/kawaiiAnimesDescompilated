package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimeIcon.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/AnimeIconKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"AnimeIcon", "", "imageVector", "Landroidx/compose/ui/graphics/vector/ImageVector;", "tint", "Landroidx/compose/ui/graphics/Color;", "text", "", "modifier", "Landroidx/compose/ui/Modifier;", "compact", "", "AnimeIcon-8V94_ZQ", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/lang/String;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nAnimeIcon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeIcon.kt\ncom/darkdeveloper/kawaiianimes/ui/components/AnimeIconKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,68:1\n142#2:69\n142#2:70\n142#2,7:71\n142#2:106\n99#3,6:78\n106#3:110\n81#4,6:84\n88#4,6:99\n96#4:109\n402#5,9:90\n411#5:105\n412#5,2:107\n*S KotlinDebug\n*F\n+ 1 AnimeIcon.kt\ncom/darkdeveloper/kawaiianimes/ui/components/AnimeIconKt\n*L\n45#1:69\n48#1:70\n51#1:71,7\n57#1:106\n44#1:78,6\n44#1:110\n44#1:84,6\n44#1:99,6\n44#1:109\n44#1:90,9\n44#1:105\n44#1:107,2\n*E\n"})
public final class AnimeIconKt {
    private static final Unit AnimeIcon_8V94_ZQ$lambda$1(ImageVector $imageVector, long $tint, String $text, Modifier $modifier, boolean $compact, int $$changed, int $$default, Composer $composer, int $force) {
        m944AnimeIcon8V94_ZQ($imageVector, $tint, $text, $modifier, $compact, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106  */
    /* JADX WARN: Code duplicated, block: B:54:0x0116  */
    /* JADX WARN: Code duplicated, block: B:57:0x011f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0131  */
    /* JADX WARN: Code duplicated, block: B:61:0x0138  */
    /* JADX WARN: Code duplicated, block: B:64:0x0151  */
    /* JADX WARN: Code duplicated, block: B:65:0x0158  */
    /* JADX WARN: Code duplicated, block: B:68:0x017c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0184  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:75:0x0203  */
    /* JADX WARN: Code duplicated, block: B:76:0x020f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0278  */
    /* JADX WARN: Code duplicated, block: B:80:0x0280  */
    /* JADX WARN: Code duplicated, block: B:84:0x0301  */
    /* JADX WARN: Code duplicated, block: B:87:0x0313  */
    /* JADX WARN: Code duplicated, block: B:90:0x032a A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -651480283, startOffset = 1412, endOffset = 2378)
    @Composable
    /* JADX INFO: renamed from: AnimeIcon-8V94_ZQ, reason: not valid java name */
    public static final void m944AnimeIcon8V94_ZQ(ImageVector imageVector, long tint, String text, Modifier modifier, boolean compact, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float f;
        float f2;
        float f3;
        Function0 factory$iv$iv$iv;
        float f4;
        Intrinsics.checkNotNullParameter(imageVector, "imageVector");
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer2 = $composer.startRestartGroup(-651480283);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(imageVector) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(tint) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(text) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(compact)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if (($dirty & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        compact = false;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-651480283, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeIcon (AnimeIcon.kt:42)");
                    }
                    Arrangement arrangement = Arrangement.INSTANCE;
                    if (compact) {
                        f = Dp.constructor-impl(2.0f);
                    } else {
                        f = Dp.constructor-impl(3.0f);
                    }
                    Arrangement.Horizontal horizontal = arrangement.spacedBy-0680j_4(f);
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                    Modifier modifier2 = modifier;
                    if (compact) {
                        f2 = Dp.constructor-impl(2.0f);
                    } else {
                        f2 = Dp.constructor-impl(5.0f);
                    }
                    Modifier modifier3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-3ABfNKs(modifier2, f2), RoundedCornerShapeKt.RoundedCornerShape(30)), ColorKt.Color(2936012800L), (Shape) null, 2, (Object) null);
                    if (compact) {
                        f3 = Dp.constructor-impl(3.0f);
                    } else {
                        f3 = Dp.constructor-impl(5.0f);
                    }
                    Modifier modifier$iv = PaddingKt.padding-VpY3zN4(modifier3, f3, Dp.constructor-impl(1.5f));
                    Arrangement.Horizontal horizontalArrangement$iv = horizontal;
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 48);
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
                    Modifier modifier4 = Modifier.Companion;
                    if (compact) {
                        f4 = Dp.constructor-impl(13.0f);
                    } else {
                        f4 = Dp.constructor-impl(19.0f);
                    }
                    IconKt.Icon-ww6aTOc(imageVector, (String) null, SizeKt.size-3ABfNKs(modifier4, f4), tint, $composer2, 48 | (14 & $dirty) | (7168 & ($dirty << 6)), 0);
                    TextKt.Text-Nvy7gAk(text, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), $composer2, 384 | (14 & ($dirty >> 6)), 24960, 110586);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier5 = modifier;
                    boolean z2 = compact;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return AnimeIcon_8V94_ZQ$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                }
            }
            i4 = $dirty;
            i5 = 24576;
            $dirty = i4 | i5;
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    compact = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-651480283, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeIcon (AnimeIcon.kt:42)");
                }
                Arrangement arrangement2 = Arrangement.INSTANCE;
                if (compact) {
                    f = Dp.constructor-impl(2.0f);
                } else {
                    f = Dp.constructor-impl(3.0f);
                }
                Arrangement.Horizontal horizontal2 = arrangement2.spacedBy-0680j_4(f);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                Modifier modifier6 = modifier;
                if (compact) {
                    f2 = Dp.constructor-impl(2.0f);
                } else {
                    f2 = Dp.constructor-impl(5.0f);
                }
                Modifier modifier7 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-3ABfNKs(modifier6, f2), RoundedCornerShapeKt.RoundedCornerShape(30)), ColorKt.Color(2936012800L), (Shape) null, 2, (Object) null);
                if (compact) {
                    f3 = Dp.constructor-impl(3.0f);
                } else {
                    f3 = Dp.constructor-impl(5.0f);
                }
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(modifier7, f3, Dp.constructor-impl(1.5f));
                Arrangement.Horizontal horizontalArrangement$iv2 = horizontal2;
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 48);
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
                Modifier modifier8 = Modifier.Companion;
                if (compact) {
                    f4 = Dp.constructor-impl(13.0f);
                } else {
                    f4 = Dp.constructor-impl(19.0f);
                }
                IconKt.Icon-ww6aTOc(imageVector, (String) null, SizeKt.size-3ABfNKs(modifier8, f4), tint, $composer2, 48 | (14 & $dirty) | (7168 & ($dirty << 6)), 0);
                TextKt.Text-Nvy7gAk(text, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), $composer2, 384 | (14 & ($dirty >> 6)), 24960, 110586);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier9 = modifier;
                boolean z3 = compact;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return AnimeIcon_8V94_ZQ$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i4 = $dirty;
                if ($composer2.changed(compact)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    compact = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-651480283, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeIcon (AnimeIcon.kt:42)");
                }
                Arrangement arrangement3 = Arrangement.INSTANCE;
                if (compact) {
                    f = Dp.constructor-impl(2.0f);
                } else {
                    f = Dp.constructor-impl(3.0f);
                }
                Arrangement.Horizontal horizontal3 = arrangement3.spacedBy-0680j_4(f);
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                Modifier modifier10 = modifier;
                if (compact) {
                    f2 = Dp.constructor-impl(2.0f);
                } else {
                    f2 = Dp.constructor-impl(5.0f);
                }
                Modifier modifier11 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-3ABfNKs(modifier10, f2), RoundedCornerShapeKt.RoundedCornerShape(30)), ColorKt.Color(2936012800L), (Shape) null, 2, (Object) null);
                if (compact) {
                    f3 = Dp.constructor-impl(3.0f);
                } else {
                    f3 = Dp.constructor-impl(5.0f);
                }
                Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(modifier11, f3, Dp.constructor-impl(1.5f));
                Arrangement.Horizontal horizontalArrangement$iv3 = horizontal3;
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 48);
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
                Modifier modifier12 = Modifier.Companion;
                if (compact) {
                    f4 = Dp.constructor-impl(13.0f);
                } else {
                    f4 = Dp.constructor-impl(19.0f);
                }
                IconKt.Icon-ww6aTOc(imageVector, (String) null, SizeKt.size-3ABfNKs(modifier12, f4), tint, $composer2, 48 | (14 & $dirty) | (7168 & ($dirty << 6)), 0);
                TextKt.Text-Nvy7gAk(text, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), $composer2, 384 | (14 & ($dirty >> 6)), 24960, 110586);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier13 = modifier;
                boolean z4 = compact;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return AnimeIcon_8V94_ZQ$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i4 = $dirty;
        i5 = 24576;
        $dirty = i4 | i5;
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 16) != 0) {
                compact = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-651480283, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.AnimeIcon (AnimeIcon.kt:42)");
            }
            Arrangement arrangement4 = Arrangement.INSTANCE;
            if (compact) {
                f = Dp.constructor-impl(2.0f);
            } else {
                f = Dp.constructor-impl(3.0f);
            }
            Arrangement.Horizontal horizontal4 = arrangement4.spacedBy-0680j_4(f);
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
            Modifier modifier14 = modifier;
            if (compact) {
                f2 = Dp.constructor-impl(2.0f);
            } else {
                f2 = Dp.constructor-impl(5.0f);
            }
            Modifier modifier15 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-3ABfNKs(modifier14, f2), RoundedCornerShapeKt.RoundedCornerShape(30)), ColorKt.Color(2936012800L), (Shape) null, 2, (Object) null);
            if (compact) {
                f3 = Dp.constructor-impl(3.0f);
            } else {
                f3 = Dp.constructor-impl(5.0f);
            }
            Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4(modifier15, f3, Dp.constructor-impl(1.5f));
            Arrangement.Horizontal horizontalArrangement$iv4 = horizontal4;
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 48);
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
            Modifier modifier16 = Modifier.Companion;
            if (compact) {
                f4 = Dp.constructor-impl(13.0f);
            } else {
                f4 = Dp.constructor-impl(19.0f);
            }
            IconKt.Icon-ww6aTOc(imageVector, (String) null, SizeKt.size-3ABfNKs(modifier16, f4), tint, $composer2, 48 | (14 & $dirty) | (7168 & ($dirty << 6)), 0);
            TextKt.Text-Nvy7gAk(text, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), $composer2, 384 | (14 & ($dirty >> 6)), 24960, 110586);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier17 = modifier;
            boolean z5 = compact;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return AnimeIcon_8V94_ZQ$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }
}
