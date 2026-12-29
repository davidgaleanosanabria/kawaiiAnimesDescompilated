package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DesktopScreenControls.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/DesktopScreenControlsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\u001aq\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0004\b\u0011\u0010\u0012\u001am\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0001b\u0002\b\u0013b\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020 X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0010X\u008a\u0084\u0002"}, d2 = {"ControlIconButton", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "contentDescription", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "size", "Landroidx/compose/ui/unit/Dp;", "iconSize", "enabled", "", "accent", "Landroidx/compose/ui/graphics/Color;", "ControlIconButton-0DZN8_U", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;FFZJLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ControlChip", "label", "hint", "ControlChip-RFMEUTM", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZJLandroidx/compose/runtime/Composer;II)V", "KawaiiAnimesKMP:composeApp", "hovered", "background", "scale", ""})
@SourceDebugExtension({"SMAP\nDesktopScreenControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopScreenControls.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopScreenControlsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,123:1\n142#2:124\n142#2:125\n142#2:176\n142#2:177\n142#2:206\n1047#3,6:126\n1047#3,6:132\n1047#3,6:170\n99#4,6:138\n106#4:169\n99#4,6:178\n106#4:210\n81#5,6:144\n88#5,6:159\n96#5:168\n81#5,6:184\n88#5,6:199\n96#5:209\n402#6,9:150\n411#6,3:165\n402#6,9:190\n411#6:205\n412#6,2:207\n85#7:211\n85#7:212\n85#7:213\n85#7:214\n85#7:215\n*S KotlinDebug\n*F\n+ 1 DesktopScreenControls.kt\ncom/darkdeveloper/kawaiianimes/ui/components/DesktopScreenControlsKt\n*L\n41#1:124\n42#1:125\n105#1:176\n106#1:177\n110#1:206\n46#1:126,6\n61#1:132,6\n91#1:170,6\n58#1:138,6\n58#1:169\n99#1:178,6\n99#1:210\n58#1:144,6\n58#1:159,6\n58#1:168\n99#1:184,6\n99#1:199,6\n99#1:209\n58#1:150,9\n58#1:165,3\n99#1:190,9\n99#1:205\n99#1:207,2\n47#1:211\n48#1:212\n53#1:213\n92#1:214\n93#1:215\n*E\n"})
public final class DesktopScreenControlsKt {
    private static final Unit ControlIconButton_0DZN8_U$lambda$6(ImageVector $icon, String $contentDescription, Function0 $onClick, Modifier $modifier, float $size, float $iconSize, boolean $enabled, long $accent, int $$changed, int $$default, Composer $composer, int $force) {
        m967ControlIconButton0DZN8_U($icon, $contentDescription, $onClick, $modifier, $size, $iconSize, $enabled, $accent, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ControlChip_RFMEUTM$lambda$4(String $label, Function0 $onClick, Modifier $modifier, ImageVector $icon, String $hint, boolean $enabled, long $accent, int $$changed, int $$default, Composer $composer, int $force) {
        m968ControlChipRFMEUTM($label, $onClick, $modifier, $icon, $hint, $enabled, $accent, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final boolean ControlIconButton_0DZN8_U$lambda$1(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final float ControlIconButton_0DZN8_U$lambda$3(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit ControlIconButton_0DZN8_U$lambda$4$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(ControlIconButton_0DZN8_U$lambda$3($scale$delegate));
        $this$graphicsLayer.setScaleY(ControlIconButton_0DZN8_U$lambda$3($scale$delegate));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0257  */
    /* JADX WARN: Code duplicated, block: B:103:0x025c  */
    /* JADX WARN: Code duplicated, block: B:106:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:107:0x02be  */
    /* JADX WARN: Code duplicated, block: B:110:0x034b  */
    /* JADX WARN: Code duplicated, block: B:113:0x035f  */
    /* JADX WARN: Code duplicated, block: B:114:0x036b  */
    /* JADX WARN: Code duplicated, block: B:117:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:118:0x040c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0457  */
    /* JADX WARN: Code duplicated, block: B:122:0x0481  */
    /* JADX WARN: Code duplicated, block: B:126:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:129:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:132:0x04cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:51:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x0112  */
    /* JADX WARN: Code duplicated, block: B:54:0x0117  */
    /* JADX WARN: Code duplicated, block: B:58:0x0124  */
    /* JADX WARN: Code duplicated, block: B:59:0x012b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0133  */
    /* JADX WARN: Code duplicated, block: B:63:0x0141  */
    /* JADX WARN: Code duplicated, block: B:64:0x0146  */
    /* JADX WARN: Code duplicated, block: B:68:0x0157  */
    /* JADX WARN: Code duplicated, block: B:69:0x015b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0168  */
    /* JADX WARN: Code duplicated, block: B:74:0x016f  */
    /* JADX WARN: Code duplicated, block: B:77:0x017e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0188  */
    /* JADX WARN: Code duplicated, block: B:83:0x0193  */
    /* JADX WARN: Code duplicated, block: B:86:0x019e  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:93:0x01df  */
    /* JADX WARN: Code duplicated, block: B:96:0x020b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0224  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1817760939, startOffset = 3138, endOffset = 4666)
    @Composable
    /* JADX INFO: renamed from: ControlChip-RFMEUTM, reason: not valid java name */
    public static final void m968ControlChipRFMEUTM(String label, Function0<Unit> function0, Modifier modifier, ImageVector icon, String hint, boolean enabled, long accent, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        InteractionSource interactionSource;
        long j;
        long j2;
        long tint;
        float f;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(1817760939);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(icon)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                }
                if ((i & 16) != 0) {
                    if (($changed & 24576) == 0) {
                        i6 = $dirty;
                        if ($composer2.changed(hint)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                    }
                    if ((i & 32) != 0) {
                        if (($changed & 196608) == 0) {
                            i8 = $dirty;
                            if ($composer2.changed(enabled)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                        }
                        if ((i & 64) != 0) {
                            if (($changed & 1572864) == 0) {
                                i10 = $dirty;
                                if ($composer2.changed(accent)) {
                                    i11 = 1048576;
                                } else {
                                    i11 = 524288;
                                }
                            }
                            if (($dirty & 599187) != 599186) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 4) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 8) != 0) {
                                    icon = null;
                                }
                                if ((i & 16) != 0) {
                                    hint = null;
                                }
                                if ((i & 32) != 0) {
                                    enabled = true;
                                }
                                if ((i & 64) != 0) {
                                    accent = Color.Companion.getWhite-0d7_KjU();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                                }
                                it$iv = $composer2.rememberedValue();
                                if (it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                                    $composer2.updateRememberedValue(value$iv);
                                    obj = value$iv;
                                } else {
                                    obj = it$iv;
                                }
                                interactionSource = (MutableInteractionSource) obj;
                                if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue() || !enabled) {
                                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                                } else {
                                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                                }
                                State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                                if (enabled) {
                                    j2 = accent;
                                } else {
                                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                                }
                                tint = j2;
                                Modifier modifier2 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                                float f2 = Dp.constructor-impl(14.0f);
                                if (hint != null) {
                                    f = Dp.constructor-impl(8.0f);
                                } else {
                                    f = Dp.constructor-impl(14.0f);
                                }
                                Modifier modifier$iv = PaddingKt.padding-qDBjuR0(modifier2, f2, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                                if (icon != null) {
                                    $composer2.startReplaceGroup(1250777256);
                                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                                    $composer2.endReplaceGroup();
                                } else {
                                    $composer2.startReplaceGroup(1250866939);
                                    $composer2.endReplaceGroup();
                                }
                                TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                                if (hint != null) {
                                    $composer2.startReplaceGroup(733094755);
                                    KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                                    $composer2.endReplaceGroup();
                                } else {
                                    $composer2.startReplaceGroup(1251127835);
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
                                Modifier modifier3 = modifier;
                                ImageVector imageVector = icon;
                                String str = hint;
                                boolean z2 = enabled;
                                long j3 = accent;
                                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                                    return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                                });
                            }
                        }
                        i10 = $dirty;
                        i11 = 1572864;
                        $dirty = i10 | i11;
                        if (($dirty & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 4) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 8) != 0) {
                                icon = null;
                            }
                            if ((i & 16) != 0) {
                                hint = null;
                            }
                            if ((i & 32) != 0) {
                                enabled = true;
                            }
                            if ((i & 64) != 0) {
                                accent = Color.Companion.getWhite-0d7_KjU();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                            }
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                                $composer2.updateRememberedValue(value$iv2);
                                obj = value$iv2;
                            } else {
                                obj = it$iv;
                            }
                            interactionSource = (MutableInteractionSource) obj;
                            if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            } else {
                                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            State background$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                            if (enabled) {
                                j2 = accent;
                            } else {
                                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            tint = j2;
                            Modifier modifier4 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate2.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                            float f3 = Dp.constructor-impl(14.0f);
                            if (hint != null) {
                                f = Dp.constructor-impl(8.0f);
                            } else {
                                f = Dp.constructor-impl(14.0f);
                            }
                            Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0(modifier4, f3, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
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
                            if (icon != null) {
                                $composer2.startReplaceGroup(1250777256);
                                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1250866939);
                                $composer2.endReplaceGroup();
                            }
                            TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                            if (hint != null) {
                                $composer2.startReplaceGroup(733094755);
                                KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1251127835);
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
                            Modifier modifier5 = modifier;
                            ImageVector imageVector2 = icon;
                            String str2 = hint;
                            boolean z3 = enabled;
                            long j4 = accent;
                            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                                return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                            });
                        }
                    }
                    i8 = $dirty;
                    i9 = 196608;
                    $dirty = i8 | i9;
                    if ((i & 64) != 0) {
                        if (($changed & 1572864) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(accent)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (($dirty & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 4) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 8) != 0) {
                                icon = null;
                            }
                            if ((i & 16) != 0) {
                                hint = null;
                            }
                            if ((i & 32) != 0) {
                                enabled = true;
                            }
                            if ((i & 64) != 0) {
                                accent = Color.Companion.getWhite-0d7_KjU();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                            }
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv3 = InteractionSourceKt.MutableInteractionSource();
                                $composer2.updateRememberedValue(value$iv3);
                                obj = value$iv3;
                            } else {
                                obj = it$iv;
                            }
                            interactionSource = (MutableInteractionSource) obj;
                            if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            } else {
                                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            State background$delegate3 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                            if (enabled) {
                                j2 = accent;
                            } else {
                                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            tint = j2;
                            Modifier modifier6 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate3.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                            float f4 = Dp.constructor-impl(14.0f);
                            if (hint != null) {
                                f = Dp.constructor-impl(8.0f);
                            } else {
                                f = Dp.constructor-impl(14.0f);
                            }
                            Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0(modifier6, f4, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 54);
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
                            if (icon != null) {
                                $composer2.startReplaceGroup(1250777256);
                                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1250866939);
                                $composer2.endReplaceGroup();
                            }
                            TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                            if (hint != null) {
                                $composer2.startReplaceGroup(733094755);
                                KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1251127835);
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
                            Modifier modifier7 = modifier;
                            ImageVector imageVector3 = icon;
                            String str3 = hint;
                            boolean z4 = enabled;
                            long j5 = accent;
                            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                                return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = 1572864;
                    $dirty = i10 | i11;
                    if (($dirty & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            icon = null;
                        }
                        if ((i & 16) != 0) {
                            hint = null;
                        }
                        if ((i & 32) != 0) {
                            enabled = true;
                        }
                        if ((i & 64) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv4 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv4);
                            obj = value$iv4;
                        } else {
                            obj = it$iv;
                        }
                        interactionSource = (MutableInteractionSource) obj;
                        if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        State background$delegate4 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        tint = j2;
                        Modifier modifier8 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate4.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        float f5 = Dp.constructor-impl(14.0f);
                        if (hint != null) {
                            f = Dp.constructor-impl(8.0f);
                        } else {
                            f = Dp.constructor-impl(14.0f);
                        }
                        Modifier modifier$iv4 = PaddingKt.padding-qDBjuR0(modifier8, f5, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 54);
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
                        if (icon != null) {
                            $composer2.startReplaceGroup(1250777256);
                            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1250866939);
                            $composer2.endReplaceGroup();
                        }
                        TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                        if (hint != null) {
                            $composer2.startReplaceGroup(733094755);
                            KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1251127835);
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
                        Modifier modifier9 = modifier;
                        ImageVector imageVector4 = icon;
                        String str4 = hint;
                        boolean z5 = enabled;
                        long j6 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 24576;
                $dirty = i6 | i7;
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(enabled)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                    }
                    if ((i & 64) != 0) {
                        if (($changed & 1572864) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(accent)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (($dirty & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 4) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 8) != 0) {
                                icon = null;
                            }
                            if ((i & 16) != 0) {
                                hint = null;
                            }
                            if ((i & 32) != 0) {
                                enabled = true;
                            }
                            if ((i & 64) != 0) {
                                accent = Color.Companion.getWhite-0d7_KjU();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                            }
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv5 = InteractionSourceKt.MutableInteractionSource();
                                $composer2.updateRememberedValue(value$iv5);
                                obj = value$iv5;
                            } else {
                                obj = it$iv;
                            }
                            interactionSource = (MutableInteractionSource) obj;
                            if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            } else {
                                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            State background$delegate5 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                            if (enabled) {
                                j2 = accent;
                            } else {
                                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            tint = j2;
                            Modifier modifier10 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate5.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                            float f6 = Dp.constructor-impl(14.0f);
                            if (hint != null) {
                                f = Dp.constructor-impl(8.0f);
                            } else {
                                f = Dp.constructor-impl(14.0f);
                            }
                            Modifier modifier$iv5 = PaddingKt.padding-qDBjuR0(modifier10, f6, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                            Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                            Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, 54);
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
                            RowScope rowScope5 = RowScopeInstance.INSTANCE;
                            if (icon != null) {
                                $composer2.startReplaceGroup(1250777256);
                                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1250866939);
                                $composer2.endReplaceGroup();
                            }
                            TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                            if (hint != null) {
                                $composer2.startReplaceGroup(733094755);
                                KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1251127835);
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
                            Modifier modifier11 = modifier;
                            ImageVector imageVector5 = icon;
                            String str5 = hint;
                            boolean z6 = enabled;
                            long j7 = accent;
                            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                                return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = 1572864;
                    $dirty = i10 | i11;
                    if (($dirty & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            icon = null;
                        }
                        if ((i & 16) != 0) {
                            hint = null;
                        }
                        if ((i & 32) != 0) {
                            enabled = true;
                        }
                        if ((i & 64) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv6 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv6);
                            obj = value$iv6;
                        } else {
                            obj = it$iv;
                        }
                        interactionSource = (MutableInteractionSource) obj;
                        if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        State background$delegate6 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        tint = j2;
                        Modifier modifier12 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate6.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        float f7 = Dp.constructor-impl(14.0f);
                        if (hint != null) {
                            f = Dp.constructor-impl(8.0f);
                        } else {
                            f = Dp.constructor-impl(14.0f);
                        }
                        Modifier modifier$iv6 = PaddingKt.padding-qDBjuR0(modifier12, f7, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, 54);
                        int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope6 = RowScopeInstance.INSTANCE;
                        if (icon != null) {
                            $composer2.startReplaceGroup(1250777256);
                            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1250866939);
                            $composer2.endReplaceGroup();
                        }
                        TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                        if (hint != null) {
                            $composer2.startReplaceGroup(733094755);
                            KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1251127835);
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
                        Modifier modifier13 = modifier;
                        ImageVector imageVector6 = icon;
                        String str6 = hint;
                        boolean z7 = enabled;
                        long j8 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 196608;
                $dirty = i8 | i9;
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(accent)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (($dirty & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            icon = null;
                        }
                        if ((i & 16) != 0) {
                            hint = null;
                        }
                        if ((i & 32) != 0) {
                            enabled = true;
                        }
                        if ((i & 64) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv7 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv7);
                            obj = value$iv7;
                        } else {
                            obj = it$iv;
                        }
                        interactionSource = (MutableInteractionSource) obj;
                        if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        State background$delegate7 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        tint = j2;
                        Modifier modifier14 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate7.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        float f8 = Dp.constructor-impl(14.0f);
                        if (hint != null) {
                            f = Dp.constructor-impl(8.0f);
                        } else {
                            f = Dp.constructor-impl(14.0f);
                        }
                        Modifier modifier$iv7 = PaddingKt.padding-qDBjuR0(modifier14, f8, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer2, 54);
                        int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope7 = RowScopeInstance.INSTANCE;
                        if (icon != null) {
                            $composer2.startReplaceGroup(1250777256);
                            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1250866939);
                            $composer2.endReplaceGroup();
                        }
                        TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                        if (hint != null) {
                            $composer2.startReplaceGroup(733094755);
                            KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1251127835);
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
                        Modifier modifier15 = modifier;
                        ImageVector imageVector7 = icon;
                        String str7 = hint;
                        boolean z8 = enabled;
                        long j9 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i10 = $dirty;
                i11 = 1572864;
                $dirty = i10 | i11;
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        icon = null;
                    }
                    if ((i & 16) != 0) {
                        hint = null;
                    }
                    if ((i & 32) != 0) {
                        enabled = true;
                    }
                    if ((i & 64) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv8 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv8);
                        obj = value$iv8;
                    } else {
                        obj = it$iv;
                    }
                    interactionSource = (MutableInteractionSource) obj;
                    if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State background$delegate8 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    tint = j2;
                    Modifier modifier16 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate8.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    float f9 = Dp.constructor-impl(14.0f);
                    if (hint != null) {
                        f = Dp.constructor-impl(8.0f);
                    } else {
                        f = Dp.constructor-impl(14.0f);
                    }
                    Modifier modifier$iv8 = PaddingKt.padding-qDBjuR0(modifier16, f9, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer2, 54);
                    int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope8 = RowScopeInstance.INSTANCE;
                    if (icon != null) {
                        $composer2.startReplaceGroup(1250777256);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1250866939);
                        $composer2.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                    if (hint != null) {
                        $composer2.startReplaceGroup(733094755);
                        KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1251127835);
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
                    Modifier modifier17 = modifier;
                    ImageVector imageVector8 = icon;
                    String str8 = hint;
                    boolean z9 = enabled;
                    long j10 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i4 = $dirty;
            i5 = 3072;
            $dirty = i4 | i5;
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(hint)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(enabled)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                    }
                    if ((i & 64) != 0) {
                        if (($changed & 1572864) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(accent)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (($dirty & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 4) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 8) != 0) {
                                icon = null;
                            }
                            if ((i & 16) != 0) {
                                hint = null;
                            }
                            if ((i & 32) != 0) {
                                enabled = true;
                            }
                            if ((i & 64) != 0) {
                                accent = Color.Companion.getWhite-0d7_KjU();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                            }
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv9 = InteractionSourceKt.MutableInteractionSource();
                                $composer2.updateRememberedValue(value$iv9);
                                obj = value$iv9;
                            } else {
                                obj = it$iv;
                            }
                            interactionSource = (MutableInteractionSource) obj;
                            if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            } else {
                                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            State background$delegate9 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                            if (enabled) {
                                j2 = accent;
                            } else {
                                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            tint = j2;
                            Modifier modifier18 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate9.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                            float f10 = Dp.constructor-impl(14.0f);
                            if (hint != null) {
                                f = Dp.constructor-impl(8.0f);
                            } else {
                                f = Dp.constructor-impl(14.0f);
                            }
                            Modifier modifier$iv9 = PaddingKt.padding-qDBjuR0(modifier18, f10, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                            Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                            Alignment.Vertical verticalAlignment$iv9 = Alignment.Companion.getCenterVertically();
                            MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv9, $composer2, 54);
                            int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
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
                            Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                            RowScope rowScope9 = RowScopeInstance.INSTANCE;
                            if (icon != null) {
                                $composer2.startReplaceGroup(1250777256);
                                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1250866939);
                                $composer2.endReplaceGroup();
                            }
                            TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                            if (hint != null) {
                                $composer2.startReplaceGroup(733094755);
                                KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1251127835);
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
                            Modifier modifier19 = modifier;
                            ImageVector imageVector9 = icon;
                            String str9 = hint;
                            boolean z10 = enabled;
                            long j11 = accent;
                            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                                return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = 1572864;
                    $dirty = i10 | i11;
                    if (($dirty & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            icon = null;
                        }
                        if ((i & 16) != 0) {
                            hint = null;
                        }
                        if ((i & 32) != 0) {
                            enabled = true;
                        }
                        if ((i & 64) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv10 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv10);
                            obj = value$iv10;
                        } else {
                            obj = it$iv;
                        }
                        interactionSource = (MutableInteractionSource) obj;
                        if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        State background$delegate10 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        tint = j2;
                        Modifier modifier110 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate10.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        float f11 = Dp.constructor-impl(14.0f);
                        if (hint != null) {
                            f = Dp.constructor-impl(8.0f);
                        } else {
                            f = Dp.constructor-impl(14.0f);
                        }
                        Modifier modifier$iv10 = PaddingKt.padding-qDBjuR0(modifier110, f11, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv10 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv10, $composer2, 54);
                        int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope10 = RowScopeInstance.INSTANCE;
                        if (icon != null) {
                            $composer2.startReplaceGroup(1250777256);
                            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1250866939);
                            $composer2.endReplaceGroup();
                        }
                        TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                        if (hint != null) {
                            $composer2.startReplaceGroup(733094755);
                            KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1251127835);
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
                        Modifier modifier111 = modifier;
                        ImageVector imageVector10 = icon;
                        String str10 = hint;
                        boolean z11 = enabled;
                        long j12 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 196608;
                $dirty = i8 | i9;
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(accent)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (($dirty & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            icon = null;
                        }
                        if ((i & 16) != 0) {
                            hint = null;
                        }
                        if ((i & 32) != 0) {
                            enabled = true;
                        }
                        if ((i & 64) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv11 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv11);
                            obj = value$iv11;
                        } else {
                            obj = it$iv;
                        }
                        interactionSource = (MutableInteractionSource) obj;
                        if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        State background$delegate11 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        tint = j2;
                        Modifier modifier112 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate11.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        float f12 = Dp.constructor-impl(14.0f);
                        if (hint != null) {
                            f = Dp.constructor-impl(8.0f);
                        } else {
                            f = Dp.constructor-impl(14.0f);
                        }
                        Modifier modifier$iv11 = PaddingKt.padding-qDBjuR0(modifier112, f12, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv11 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, verticalAlignment$iv11, $composer2, 54);
                        int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope11 = RowScopeInstance.INSTANCE;
                        if (icon != null) {
                            $composer2.startReplaceGroup(1250777256);
                            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1250866939);
                            $composer2.endReplaceGroup();
                        }
                        TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                        if (hint != null) {
                            $composer2.startReplaceGroup(733094755);
                            KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1251127835);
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
                        Modifier modifier113 = modifier;
                        ImageVector imageVector11 = icon;
                        String str11 = hint;
                        boolean z12 = enabled;
                        long j13 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i10 = $dirty;
                i11 = 1572864;
                $dirty = i10 | i11;
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        icon = null;
                    }
                    if ((i & 16) != 0) {
                        hint = null;
                    }
                    if ((i & 32) != 0) {
                        enabled = true;
                    }
                    if ((i & 64) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv12 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv12);
                        obj = value$iv12;
                    } else {
                        obj = it$iv;
                    }
                    interactionSource = (MutableInteractionSource) obj;
                    if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State background$delegate12 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    tint = j2;
                    Modifier modifier114 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate12.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    float f13 = Dp.constructor-impl(14.0f);
                    if (hint != null) {
                        f = Dp.constructor-impl(8.0f);
                    } else {
                        f = Dp.constructor-impl(14.0f);
                    }
                    Modifier modifier$iv12 = PaddingKt.padding-qDBjuR0(modifier114, f13, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv12 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv12 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, verticalAlignment$iv12, $composer2, 54);
                    int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope12 = RowScopeInstance.INSTANCE;
                    if (icon != null) {
                        $composer2.startReplaceGroup(1250777256);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1250866939);
                        $composer2.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                    if (hint != null) {
                        $composer2.startReplaceGroup(733094755);
                        KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1251127835);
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
                    Modifier modifier115 = modifier;
                    ImageVector imageVector12 = icon;
                    String str12 = hint;
                    boolean z13 = enabled;
                    long j14 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i6 = $dirty;
            i7 = 24576;
            $dirty = i6 | i7;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(enabled)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                }
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(accent)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (($dirty & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            icon = null;
                        }
                        if ((i & 16) != 0) {
                            hint = null;
                        }
                        if ((i & 32) != 0) {
                            enabled = true;
                        }
                        if ((i & 64) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv13 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv13);
                            obj = value$iv13;
                        } else {
                            obj = it$iv;
                        }
                        interactionSource = (MutableInteractionSource) obj;
                        if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        State background$delegate13 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        tint = j2;
                        Modifier modifier116 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate13.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        float f14 = Dp.constructor-impl(14.0f);
                        if (hint != null) {
                            f = Dp.constructor-impl(8.0f);
                        } else {
                            f = Dp.constructor-impl(14.0f);
                        }
                        Modifier modifier$iv13 = PaddingKt.padding-qDBjuR0(modifier116, f14, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv13 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, verticalAlignment$iv13, $composer2, 54);
                        int compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, Integer.valueOf(compositeKeyHash$iv$iv13), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv13, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope13 = RowScopeInstance.INSTANCE;
                        if (icon != null) {
                            $composer2.startReplaceGroup(1250777256);
                            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1250866939);
                            $composer2.endReplaceGroup();
                        }
                        TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                        if (hint != null) {
                            $composer2.startReplaceGroup(733094755);
                            KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1251127835);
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
                        Modifier modifier117 = modifier;
                        ImageVector imageVector13 = icon;
                        String str13 = hint;
                        boolean z14 = enabled;
                        long j15 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i10 = $dirty;
                i11 = 1572864;
                $dirty = i10 | i11;
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        icon = null;
                    }
                    if ((i & 16) != 0) {
                        hint = null;
                    }
                    if ((i & 32) != 0) {
                        enabled = true;
                    }
                    if ((i & 64) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv14 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv14);
                        obj = value$iv14;
                    } else {
                        obj = it$iv;
                    }
                    interactionSource = (MutableInteractionSource) obj;
                    if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State background$delegate14 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    tint = j2;
                    Modifier modifier118 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate14.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    float f15 = Dp.constructor-impl(14.0f);
                    if (hint != null) {
                        f = Dp.constructor-impl(8.0f);
                    } else {
                        f = Dp.constructor-impl(14.0f);
                    }
                    Modifier modifier$iv14 = PaddingKt.padding-qDBjuR0(modifier118, f15, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv14 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv14 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv14, verticalAlignment$iv14, $composer2, 54);
                    int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, Integer.valueOf(compositeKeyHash$iv$iv14), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope14 = RowScopeInstance.INSTANCE;
                    if (icon != null) {
                        $composer2.startReplaceGroup(1250777256);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1250866939);
                        $composer2.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                    if (hint != null) {
                        $composer2.startReplaceGroup(733094755);
                        KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1251127835);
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
                    Modifier modifier119 = modifier;
                    ImageVector imageVector14 = icon;
                    String str14 = hint;
                    boolean z15 = enabled;
                    long j16 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i8 = $dirty;
            i9 = 196608;
            $dirty = i8 | i9;
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(accent)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                }
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        icon = null;
                    }
                    if ((i & 16) != 0) {
                        hint = null;
                    }
                    if ((i & 32) != 0) {
                        enabled = true;
                    }
                    if ((i & 64) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv15 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv15);
                        obj = value$iv15;
                    } else {
                        obj = it$iv;
                    }
                    interactionSource = (MutableInteractionSource) obj;
                    if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State background$delegate15 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    tint = j2;
                    Modifier modifier1110 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate15.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    float f16 = Dp.constructor-impl(14.0f);
                    if (hint != null) {
                        f = Dp.constructor-impl(8.0f);
                    } else {
                        f = Dp.constructor-impl(14.0f);
                    }
                    Modifier modifier$iv15 = PaddingKt.padding-qDBjuR0(modifier1110, f16, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv15 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv15 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalArrangement$iv15, verticalAlignment$iv15, $composer2, 54);
                    int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, Integer.valueOf(compositeKeyHash$iv$iv15), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv15, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope15 = RowScopeInstance.INSTANCE;
                    if (icon != null) {
                        $composer2.startReplaceGroup(1250777256);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1250866939);
                        $composer2.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                    if (hint != null) {
                        $composer2.startReplaceGroup(733094755);
                        KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1251127835);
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
                    Modifier modifier1111 = modifier;
                    ImageVector imageVector15 = icon;
                    String str15 = hint;
                    boolean z16 = enabled;
                    long j17 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i10 = $dirty;
            i11 = 1572864;
            $dirty = i10 | i11;
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    icon = null;
                }
                if ((i & 16) != 0) {
                    hint = null;
                }
                if ((i & 32) != 0) {
                    enabled = true;
                }
                if ((i & 64) != 0) {
                    accent = Color.Companion.getWhite-0d7_KjU();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv16 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv16);
                    obj = value$iv16;
                } else {
                    obj = it$iv;
                }
                interactionSource = (MutableInteractionSource) obj;
                if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State background$delegate16 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                if (enabled) {
                    j2 = accent;
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                tint = j2;
                Modifier modifier1112 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate16.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                float f17 = Dp.constructor-impl(14.0f);
                if (hint != null) {
                    f = Dp.constructor-impl(8.0f);
                } else {
                    f = Dp.constructor-impl(14.0f);
                }
                Modifier modifier$iv16 = PaddingKt.padding-qDBjuR0(modifier1112, f17, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                Arrangement.Horizontal horizontalArrangement$iv16 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv16 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalArrangement$iv16, verticalAlignment$iv16, $composer2, 54);
                int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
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
                Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, Integer.valueOf(compositeKeyHash$iv$iv16), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope16 = RowScopeInstance.INSTANCE;
                if (icon != null) {
                    $composer2.startReplaceGroup(1250777256);
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1250866939);
                    $composer2.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                if (hint != null) {
                    $composer2.startReplaceGroup(733094755);
                    KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1251127835);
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
                Modifier modifier1113 = modifier;
                ImageVector imageVector16 = icon;
                String str16 = hint;
                boolean z17 = enabled;
                long j18 = accent;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i4 = $dirty;
                if ($composer2.changed(icon)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(hint)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(enabled)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                    }
                    if ((i & 64) != 0) {
                        if (($changed & 1572864) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(accent)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                        }
                        if (($dirty & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 4) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 8) != 0) {
                                icon = null;
                            }
                            if ((i & 16) != 0) {
                                hint = null;
                            }
                            if ((i & 32) != 0) {
                                enabled = true;
                            }
                            if ((i & 64) != 0) {
                                accent = Color.Companion.getWhite-0d7_KjU();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                            }
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv17 = InteractionSourceKt.MutableInteractionSource();
                                $composer2.updateRememberedValue(value$iv17);
                                obj = value$iv17;
                            } else {
                                obj = it$iv;
                            }
                            interactionSource = (MutableInteractionSource) obj;
                            if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            } else {
                                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            State background$delegate17 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                            if (enabled) {
                                j2 = accent;
                            } else {
                                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            tint = j2;
                            Modifier modifier1114 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate17.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                            float f18 = Dp.constructor-impl(14.0f);
                            if (hint != null) {
                                f = Dp.constructor-impl(8.0f);
                            } else {
                                f = Dp.constructor-impl(14.0f);
                            }
                            Modifier modifier$iv17 = PaddingKt.padding-qDBjuR0(modifier1114, f18, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                            Arrangement.Horizontal horizontalArrangement$iv17 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                            Alignment.Vertical verticalAlignment$iv17 = Alignment.Companion.getCenterVertically();
                            MeasurePolicy measurePolicy$iv17 = RowKt.rowMeasurePolicy(horizontalArrangement$iv17, verticalAlignment$iv17, $composer2, 54);
                            int compositeKeyHash$iv$iv17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv17 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer2, modifier$iv17);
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
                            Composer $this$Layout_u24lambda_u240$iv$iv17 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, Integer.valueOf(compositeKeyHash$iv$iv17), ComposeUiNode.Companion.getSetCompositeKeyHash());
                            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv17, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                            RowScope rowScope17 = RowScopeInstance.INSTANCE;
                            if (icon != null) {
                                $composer2.startReplaceGroup(1250777256);
                                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1250866939);
                                $composer2.endReplaceGroup();
                            }
                            TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                            if (hint != null) {
                                $composer2.startReplaceGroup(733094755);
                                KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(1251127835);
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
                            Modifier modifier1115 = modifier;
                            ImageVector imageVector17 = icon;
                            String str17 = hint;
                            boolean z18 = enabled;
                            long j19 = accent;
                            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                                return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = 1572864;
                    $dirty = i10 | i11;
                    if (($dirty & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            icon = null;
                        }
                        if ((i & 16) != 0) {
                            hint = null;
                        }
                        if ((i & 32) != 0) {
                            enabled = true;
                        }
                        if ((i & 64) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv18 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv18);
                            obj = value$iv18;
                        } else {
                            obj = it$iv;
                        }
                        interactionSource = (MutableInteractionSource) obj;
                        if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        State background$delegate18 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        tint = j2;
                        Modifier modifier1116 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate18.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        float f19 = Dp.constructor-impl(14.0f);
                        if (hint != null) {
                            f = Dp.constructor-impl(8.0f);
                        } else {
                            f = Dp.constructor-impl(14.0f);
                        }
                        Modifier modifier$iv18 = PaddingKt.padding-qDBjuR0(modifier1116, f19, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv18 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv18 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv18 = RowKt.rowMeasurePolicy(horizontalArrangement$iv18, verticalAlignment$iv18, $composer2, 54);
                        int compositeKeyHash$iv$iv18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv18 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer2, modifier$iv18);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv18 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, Integer.valueOf(compositeKeyHash$iv$iv18), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv18, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope18 = RowScopeInstance.INSTANCE;
                        if (icon != null) {
                            $composer2.startReplaceGroup(1250777256);
                            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1250866939);
                            $composer2.endReplaceGroup();
                        }
                        TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                        if (hint != null) {
                            $composer2.startReplaceGroup(733094755);
                            KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1251127835);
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
                        Modifier modifier1117 = modifier;
                        ImageVector imageVector18 = icon;
                        String str18 = hint;
                        boolean z19 = enabled;
                        long j110 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 196608;
                $dirty = i8 | i9;
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(accent)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (($dirty & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            icon = null;
                        }
                        if ((i & 16) != 0) {
                            hint = null;
                        }
                        if ((i & 32) != 0) {
                            enabled = true;
                        }
                        if ((i & 64) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv19 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv19);
                            obj = value$iv19;
                        } else {
                            obj = it$iv;
                        }
                        interactionSource = (MutableInteractionSource) obj;
                        if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        State background$delegate19 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        tint = j2;
                        Modifier modifier1118 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate19.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        float f110 = Dp.constructor-impl(14.0f);
                        if (hint != null) {
                            f = Dp.constructor-impl(8.0f);
                        } else {
                            f = Dp.constructor-impl(14.0f);
                        }
                        Modifier modifier$iv19 = PaddingKt.padding-qDBjuR0(modifier1118, f110, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv19 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv19 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv19 = RowKt.rowMeasurePolicy(horizontalArrangement$iv19, verticalAlignment$iv19, $composer2, 54);
                        int compositeKeyHash$iv$iv19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv19 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer2, modifier$iv19);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv19 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, Integer.valueOf(compositeKeyHash$iv$iv19), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv19, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope19 = RowScopeInstance.INSTANCE;
                        if (icon != null) {
                            $composer2.startReplaceGroup(1250777256);
                            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1250866939);
                            $composer2.endReplaceGroup();
                        }
                        TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                        if (hint != null) {
                            $composer2.startReplaceGroup(733094755);
                            KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1251127835);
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
                        Modifier modifier1119 = modifier;
                        ImageVector imageVector19 = icon;
                        String str19 = hint;
                        boolean z110 = enabled;
                        long j111 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i10 = $dirty;
                i11 = 1572864;
                $dirty = i10 | i11;
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        icon = null;
                    }
                    if ((i & 16) != 0) {
                        hint = null;
                    }
                    if ((i & 32) != 0) {
                        enabled = true;
                    }
                    if ((i & 64) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv110 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv110);
                        obj = value$iv110;
                    } else {
                        obj = it$iv;
                    }
                    interactionSource = (MutableInteractionSource) obj;
                    if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State background$delegate110 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    tint = j2;
                    Modifier modifier11110 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate110.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    float f111 = Dp.constructor-impl(14.0f);
                    if (hint != null) {
                        f = Dp.constructor-impl(8.0f);
                    } else {
                        f = Dp.constructor-impl(14.0f);
                    }
                    Modifier modifier$iv110 = PaddingKt.padding-qDBjuR0(modifier11110, f111, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv110 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv110 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv110, verticalAlignment$iv110, $composer2, 54);
                    int compositeKeyHash$iv$iv110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv110 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv110);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv110 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, measurePolicy$iv110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, localMap$iv$iv110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, Integer.valueOf(compositeKeyHash$iv$iv110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope110 = RowScopeInstance.INSTANCE;
                    if (icon != null) {
                        $composer2.startReplaceGroup(1250777256);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1250866939);
                        $composer2.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                    if (hint != null) {
                        $composer2.startReplaceGroup(733094755);
                        KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1251127835);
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
                    Modifier modifier11111 = modifier;
                    ImageVector imageVector110 = icon;
                    String str110 = hint;
                    boolean z111 = enabled;
                    long j112 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i6 = $dirty;
            i7 = 24576;
            $dirty = i6 | i7;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(enabled)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                }
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(accent)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (($dirty & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            icon = null;
                        }
                        if ((i & 16) != 0) {
                            hint = null;
                        }
                        if ((i & 32) != 0) {
                            enabled = true;
                        }
                        if ((i & 64) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv111 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv111);
                            obj = value$iv111;
                        } else {
                            obj = it$iv;
                        }
                        interactionSource = (MutableInteractionSource) obj;
                        if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        State background$delegate111 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        tint = j2;
                        Modifier modifier11112 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate111.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        float f112 = Dp.constructor-impl(14.0f);
                        if (hint != null) {
                            f = Dp.constructor-impl(8.0f);
                        } else {
                            f = Dp.constructor-impl(14.0f);
                        }
                        Modifier modifier$iv111 = PaddingKt.padding-qDBjuR0(modifier11112, f112, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv111 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv111 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv111, verticalAlignment$iv111, $composer2, 54);
                        int compositeKeyHash$iv$iv111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv111 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv111 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, measurePolicy$iv111, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, localMap$iv$iv111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, Integer.valueOf(compositeKeyHash$iv$iv111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope111 = RowScopeInstance.INSTANCE;
                        if (icon != null) {
                            $composer2.startReplaceGroup(1250777256);
                            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1250866939);
                            $composer2.endReplaceGroup();
                        }
                        TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                        if (hint != null) {
                            $composer2.startReplaceGroup(733094755);
                            KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1251127835);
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
                        Modifier modifier11113 = modifier;
                        ImageVector imageVector111 = icon;
                        String str111 = hint;
                        boolean z112 = enabled;
                        long j113 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i10 = $dirty;
                i11 = 1572864;
                $dirty = i10 | i11;
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        icon = null;
                    }
                    if ((i & 16) != 0) {
                        hint = null;
                    }
                    if ((i & 32) != 0) {
                        enabled = true;
                    }
                    if ((i & 64) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv112 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv112);
                        obj = value$iv112;
                    } else {
                        obj = it$iv;
                    }
                    interactionSource = (MutableInteractionSource) obj;
                    if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State background$delegate112 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    tint = j2;
                    Modifier modifier11114 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate112.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    float f113 = Dp.constructor-impl(14.0f);
                    if (hint != null) {
                        f = Dp.constructor-impl(8.0f);
                    } else {
                        f = Dp.constructor-impl(14.0f);
                    }
                    Modifier modifier$iv112 = PaddingKt.padding-qDBjuR0(modifier11114, f113, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv112 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv112 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv112, verticalAlignment$iv112, $composer2, 54);
                    int compositeKeyHash$iv$iv112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv112);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv112 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, Integer.valueOf(compositeKeyHash$iv$iv112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope112 = RowScopeInstance.INSTANCE;
                    if (icon != null) {
                        $composer2.startReplaceGroup(1250777256);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1250866939);
                        $composer2.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                    if (hint != null) {
                        $composer2.startReplaceGroup(733094755);
                        KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1251127835);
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
                    Modifier modifier11115 = modifier;
                    ImageVector imageVector112 = icon;
                    String str112 = hint;
                    boolean z113 = enabled;
                    long j114 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i8 = $dirty;
            i9 = 196608;
            $dirty = i8 | i9;
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(accent)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                }
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        icon = null;
                    }
                    if ((i & 16) != 0) {
                        hint = null;
                    }
                    if ((i & 32) != 0) {
                        enabled = true;
                    }
                    if ((i & 64) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv113 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv113);
                        obj = value$iv113;
                    } else {
                        obj = it$iv;
                    }
                    interactionSource = (MutableInteractionSource) obj;
                    if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State background$delegate113 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    tint = j2;
                    Modifier modifier11116 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate113.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    float f114 = Dp.constructor-impl(14.0f);
                    if (hint != null) {
                        f = Dp.constructor-impl(8.0f);
                    } else {
                        f = Dp.constructor-impl(14.0f);
                    }
                    Modifier modifier$iv113 = PaddingKt.padding-qDBjuR0(modifier11116, f114, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv113 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv113 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv113 = RowKt.rowMeasurePolicy(horizontalArrangement$iv113, verticalAlignment$iv113, $composer2, 54);
                    int compositeKeyHash$iv$iv113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv113 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv113);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv113 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, measurePolicy$iv113, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, localMap$iv$iv113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, Integer.valueOf(compositeKeyHash$iv$iv113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope113 = RowScopeInstance.INSTANCE;
                    if (icon != null) {
                        $composer2.startReplaceGroup(1250777256);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1250866939);
                        $composer2.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                    if (hint != null) {
                        $composer2.startReplaceGroup(733094755);
                        KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1251127835);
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
                    Modifier modifier11117 = modifier;
                    ImageVector imageVector113 = icon;
                    String str113 = hint;
                    boolean z114 = enabled;
                    long j115 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i10 = $dirty;
            i11 = 1572864;
            $dirty = i10 | i11;
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    icon = null;
                }
                if ((i & 16) != 0) {
                    hint = null;
                }
                if ((i & 32) != 0) {
                    enabled = true;
                }
                if ((i & 64) != 0) {
                    accent = Color.Companion.getWhite-0d7_KjU();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv114 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv114);
                    obj = value$iv114;
                } else {
                    obj = it$iv;
                }
                interactionSource = (MutableInteractionSource) obj;
                if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State background$delegate114 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                if (enabled) {
                    j2 = accent;
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                tint = j2;
                Modifier modifier11118 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate114.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                float f115 = Dp.constructor-impl(14.0f);
                if (hint != null) {
                    f = Dp.constructor-impl(8.0f);
                } else {
                    f = Dp.constructor-impl(14.0f);
                }
                Modifier modifier$iv114 = PaddingKt.padding-qDBjuR0(modifier11118, f115, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                Arrangement.Horizontal horizontalArrangement$iv114 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv114 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv114, verticalAlignment$iv114, $composer2, 54);
                int compositeKeyHash$iv$iv114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv114 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv114);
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
                Composer $this$Layout_u24lambda_u240$iv$iv114 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, measurePolicy$iv114, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, localMap$iv$iv114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, Integer.valueOf(compositeKeyHash$iv$iv114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, materialized$iv$iv114, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope114 = RowScopeInstance.INSTANCE;
                if (icon != null) {
                    $composer2.startReplaceGroup(1250777256);
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1250866939);
                    $composer2.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                if (hint != null) {
                    $composer2.startReplaceGroup(733094755);
                    KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1251127835);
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
                Modifier modifier11119 = modifier;
                ImageVector imageVector114 = icon;
                String str114 = hint;
                boolean z115 = enabled;
                long j116 = accent;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i4 = $dirty;
        i5 = 3072;
        $dirty = i4 | i5;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i6 = $dirty;
                if ($composer2.changed(hint)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(enabled)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                }
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(accent)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                    }
                    if (($dirty & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 4) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 8) != 0) {
                            icon = null;
                        }
                        if ((i & 16) != 0) {
                            hint = null;
                        }
                        if ((i & 32) != 0) {
                            enabled = true;
                        }
                        if ((i & 64) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv115 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv115);
                            obj = value$iv115;
                        } else {
                            obj = it$iv;
                        }
                        interactionSource = (MutableInteractionSource) obj;
                        if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        } else {
                            j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        State background$delegate115 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        tint = j2;
                        Modifier modifier111110 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate115.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        float f116 = Dp.constructor-impl(14.0f);
                        if (hint != null) {
                            f = Dp.constructor-impl(8.0f);
                        } else {
                            f = Dp.constructor-impl(14.0f);
                        }
                        Modifier modifier$iv115 = PaddingKt.padding-qDBjuR0(modifier111110, f116, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                        Arrangement.Horizontal horizontalArrangement$iv115 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                        Alignment.Vertical verticalAlignment$iv115 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv115 = RowKt.rowMeasurePolicy(horizontalArrangement$iv115, verticalAlignment$iv115, $composer2, 54);
                        int compositeKeyHash$iv$iv115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv115 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv115);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv115 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, measurePolicy$iv115, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, localMap$iv$iv115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, Integer.valueOf(compositeKeyHash$iv$iv115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope115 = RowScopeInstance.INSTANCE;
                        if (icon != null) {
                            $composer2.startReplaceGroup(1250777256);
                            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1250866939);
                            $composer2.endReplaceGroup();
                        }
                        TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                        if (hint != null) {
                            $composer2.startReplaceGroup(733094755);
                            KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1251127835);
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
                        Modifier modifier111111 = modifier;
                        ImageVector imageVector115 = icon;
                        String str115 = hint;
                        boolean z116 = enabled;
                        long j117 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                            return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                        });
                    }
                }
                i10 = $dirty;
                i11 = 1572864;
                $dirty = i10 | i11;
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        icon = null;
                    }
                    if ((i & 16) != 0) {
                        hint = null;
                    }
                    if ((i & 32) != 0) {
                        enabled = true;
                    }
                    if ((i & 64) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv116 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv116);
                        obj = value$iv116;
                    } else {
                        obj = it$iv;
                    }
                    interactionSource = (MutableInteractionSource) obj;
                    if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State background$delegate116 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    tint = j2;
                    Modifier modifier111112 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate116.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    float f117 = Dp.constructor-impl(14.0f);
                    if (hint != null) {
                        f = Dp.constructor-impl(8.0f);
                    } else {
                        f = Dp.constructor-impl(14.0f);
                    }
                    Modifier modifier$iv116 = PaddingKt.padding-qDBjuR0(modifier111112, f117, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv116 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv116 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv116 = RowKt.rowMeasurePolicy(horizontalArrangement$iv116, verticalAlignment$iv116, $composer2, 54);
                    int compositeKeyHash$iv$iv116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv116 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv116);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv116 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, measurePolicy$iv116, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, localMap$iv$iv116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, Integer.valueOf(compositeKeyHash$iv$iv116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope116 = RowScopeInstance.INSTANCE;
                    if (icon != null) {
                        $composer2.startReplaceGroup(1250777256);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1250866939);
                        $composer2.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                    if (hint != null) {
                        $composer2.startReplaceGroup(733094755);
                        KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1251127835);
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
                    Modifier modifier111113 = modifier;
                    ImageVector imageVector116 = icon;
                    String str116 = hint;
                    boolean z117 = enabled;
                    long j118 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i8 = $dirty;
            i9 = 196608;
            $dirty = i8 | i9;
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(accent)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                }
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        icon = null;
                    }
                    if ((i & 16) != 0) {
                        hint = null;
                    }
                    if ((i & 32) != 0) {
                        enabled = true;
                    }
                    if ((i & 64) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv117 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv117);
                        obj = value$iv117;
                    } else {
                        obj = it$iv;
                    }
                    interactionSource = (MutableInteractionSource) obj;
                    if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State background$delegate117 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    tint = j2;
                    Modifier modifier111114 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate117.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    float f118 = Dp.constructor-impl(14.0f);
                    if (hint != null) {
                        f = Dp.constructor-impl(8.0f);
                    } else {
                        f = Dp.constructor-impl(14.0f);
                    }
                    Modifier modifier$iv117 = PaddingKt.padding-qDBjuR0(modifier111114, f118, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv117 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv117 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv117, verticalAlignment$iv117, $composer2, 54);
                    int compositeKeyHash$iv$iv117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv117 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv117);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv117 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, measurePolicy$iv117, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, localMap$iv$iv117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, Integer.valueOf(compositeKeyHash$iv$iv117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope117 = RowScopeInstance.INSTANCE;
                    if (icon != null) {
                        $composer2.startReplaceGroup(1250777256);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1250866939);
                        $composer2.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                    if (hint != null) {
                        $composer2.startReplaceGroup(733094755);
                        KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1251127835);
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
                    Modifier modifier111115 = modifier;
                    ImageVector imageVector117 = icon;
                    String str117 = hint;
                    boolean z118 = enabled;
                    long j119 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i10 = $dirty;
            i11 = 1572864;
            $dirty = i10 | i11;
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    icon = null;
                }
                if ((i & 16) != 0) {
                    hint = null;
                }
                if ((i & 32) != 0) {
                    enabled = true;
                }
                if ((i & 64) != 0) {
                    accent = Color.Companion.getWhite-0d7_KjU();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv118 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv118);
                    obj = value$iv118;
                } else {
                    obj = it$iv;
                }
                interactionSource = (MutableInteractionSource) obj;
                if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State background$delegate118 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                if (enabled) {
                    j2 = accent;
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                tint = j2;
                Modifier modifier111116 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate118.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                float f119 = Dp.constructor-impl(14.0f);
                if (hint != null) {
                    f = Dp.constructor-impl(8.0f);
                } else {
                    f = Dp.constructor-impl(14.0f);
                }
                Modifier modifier$iv118 = PaddingKt.padding-qDBjuR0(modifier111116, f119, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                Arrangement.Horizontal horizontalArrangement$iv118 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv118 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv118 = RowKt.rowMeasurePolicy(horizontalArrangement$iv118, verticalAlignment$iv118, $composer2, 54);
                int compositeKeyHash$iv$iv118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv118 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv118);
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
                Composer $this$Layout_u24lambda_u240$iv$iv118 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, measurePolicy$iv118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, localMap$iv$iv118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, Integer.valueOf(compositeKeyHash$iv$iv118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, materialized$iv$iv118, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope118 = RowScopeInstance.INSTANCE;
                if (icon != null) {
                    $composer2.startReplaceGroup(1250777256);
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1250866939);
                    $composer2.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                if (hint != null) {
                    $composer2.startReplaceGroup(733094755);
                    KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1251127835);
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
                Modifier modifier111117 = modifier;
                ImageVector imageVector118 = icon;
                String str118 = hint;
                boolean z119 = enabled;
                long j1110 = accent;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i6 = $dirty;
        i7 = 24576;
        $dirty = i6 | i7;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i8 = $dirty;
                if ($composer2.changed(enabled)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
            }
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(accent)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                }
                if (($dirty & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 4) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 8) != 0) {
                        icon = null;
                    }
                    if ((i & 16) != 0) {
                        hint = null;
                    }
                    if ((i & 32) != 0) {
                        enabled = true;
                    }
                    if ((i & 64) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv119 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv119);
                        obj = value$iv119;
                    } else {
                        obj = it$iv;
                    }
                    interactionSource = (MutableInteractionSource) obj;
                    if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    } else {
                        j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    State background$delegate119 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    tint = j2;
                    Modifier modifier111118 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate119.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    float f1110 = Dp.constructor-impl(14.0f);
                    if (hint != null) {
                        f = Dp.constructor-impl(8.0f);
                    } else {
                        f = Dp.constructor-impl(14.0f);
                    }
                    Modifier modifier$iv119 = PaddingKt.padding-qDBjuR0(modifier111118, f1110, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                    Arrangement.Horizontal horizontalArrangement$iv119 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                    Alignment.Vertical verticalAlignment$iv119 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv119, verticalAlignment$iv119, $composer2, 54);
                    int compositeKeyHash$iv$iv119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv119 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv119);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv119 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, measurePolicy$iv119, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, localMap$iv$iv119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, Integer.valueOf(compositeKeyHash$iv$iv119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, materialized$iv$iv119, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope119 = RowScopeInstance.INSTANCE;
                    if (icon != null) {
                        $composer2.startReplaceGroup(1250777256);
                        IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1250866939);
                        $composer2.endReplaceGroup();
                    }
                    TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                    if (hint != null) {
                        $composer2.startReplaceGroup(733094755);
                        KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(1251127835);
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
                    Modifier modifier111119 = modifier;
                    ImageVector imageVector119 = icon;
                    String str119 = hint;
                    boolean z1110 = enabled;
                    long j1111 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                        return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                    });
                }
            }
            i10 = $dirty;
            i11 = 1572864;
            $dirty = i10 | i11;
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    icon = null;
                }
                if ((i & 16) != 0) {
                    hint = null;
                }
                if ((i & 32) != 0) {
                    enabled = true;
                }
                if ((i & 64) != 0) {
                    accent = Color.Companion.getWhite-0d7_KjU();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv1110 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv1110);
                    obj = value$iv1110;
                } else {
                    obj = it$iv;
                }
                interactionSource = (MutableInteractionSource) obj;
                if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State background$delegate1110 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                if (enabled) {
                    j2 = accent;
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                tint = j2;
                Modifier modifier1111110 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate1110.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                float f1111 = Dp.constructor-impl(14.0f);
                if (hint != null) {
                    f = Dp.constructor-impl(8.0f);
                } else {
                    f = Dp.constructor-impl(14.0f);
                }
                Modifier modifier$iv1110 = PaddingKt.padding-qDBjuR0(modifier1111110, f1111, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                Arrangement.Horizontal horizontalArrangement$iv1110 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv1110 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv1110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1110, verticalAlignment$iv1110, $composer2, 54);
                int compositeKeyHash$iv$iv1110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1110 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1110);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1110 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, measurePolicy$iv1110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, localMap$iv$iv1110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, Integer.valueOf(compositeKeyHash$iv$iv1110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, materialized$iv$iv1110, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope1110 = RowScopeInstance.INSTANCE;
                if (icon != null) {
                    $composer2.startReplaceGroup(1250777256);
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1250866939);
                    $composer2.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                if (hint != null) {
                    $composer2.startReplaceGroup(733094755);
                    KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1251127835);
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
                Modifier modifier1111111 = modifier;
                ImageVector imageVector1110 = icon;
                String str1110 = hint;
                boolean z1111 = enabled;
                long j1112 = accent;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i8 = $dirty;
        i9 = 196608;
        $dirty = i8 | i9;
        if ((i & 64) != 0) {
            if (($changed & 1572864) == 0) {
                i10 = $dirty;
                if ($composer2.changed(accent)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
            }
            if (($dirty & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 8) != 0) {
                    icon = null;
                }
                if ((i & 16) != 0) {
                    hint = null;
                }
                if ((i & 32) != 0) {
                    enabled = true;
                }
                if ((i & 64) != 0) {
                    accent = Color.Companion.getWhite-0d7_KjU();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv1111 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv1111);
                    obj = value$iv1111;
                } else {
                    obj = it$iv;
                }
                interactionSource = (MutableInteractionSource) obj;
                if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State background$delegate1111 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                if (enabled) {
                    j2 = accent;
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                tint = j2;
                Modifier modifier1111112 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate1111.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                float f1112 = Dp.constructor-impl(14.0f);
                if (hint != null) {
                    f = Dp.constructor-impl(8.0f);
                } else {
                    f = Dp.constructor-impl(14.0f);
                }
                Modifier modifier$iv1111 = PaddingKt.padding-qDBjuR0(modifier1111112, f1112, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
                Arrangement.Horizontal horizontalArrangement$iv1111 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                Alignment.Vertical verticalAlignment$iv1111 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv1111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1111, verticalAlignment$iv1111, $composer2, 54);
                int compositeKeyHash$iv$iv1111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1111 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1111 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, measurePolicy$iv1111, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, localMap$iv$iv1111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, Integer.valueOf(compositeKeyHash$iv$iv1111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, materialized$iv$iv1111, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope1111 = RowScopeInstance.INSTANCE;
                if (icon != null) {
                    $composer2.startReplaceGroup(1250777256);
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1250866939);
                    $composer2.endReplaceGroup();
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
                if (hint != null) {
                    $composer2.startReplaceGroup(733094755);
                    KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1251127835);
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
                Modifier modifier1111113 = modifier;
                ImageVector imageVector1111 = icon;
                String str1111 = hint;
                boolean z1112 = enabled;
                long j1113 = accent;
                scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                    return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
                });
            }
        }
        i10 = $dirty;
        i11 = 1572864;
        $dirty = i10 | i11;
        if (($dirty & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 8) != 0) {
                icon = null;
            }
            if ((i & 16) != 0) {
                hint = null;
            }
            if ((i & 32) != 0) {
                enabled = true;
            }
            if ((i & 64) != 0) {
                accent = Color.Companion.getWhite-0d7_KjU();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1817760939, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlChip (DesktopScreenControls.kt:89)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv1112 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv1112);
                obj = value$iv1112;
            } else {
                obj = it$iv;
            }
            interactionSource = (MutableInteractionSource) obj;
            if (((Boolean) HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6).getValue()).booleanValue()) {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State background$delegate1112 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
            if (enabled) {
                j2 = accent;
            } else {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            tint = j2;
            Modifier modifier1111114 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate1112.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
            float f1113 = Dp.constructor-impl(14.0f);
            if (hint != null) {
                f = Dp.constructor-impl(8.0f);
            } else {
                f = Dp.constructor-impl(14.0f);
            }
            Modifier modifier$iv1112 = PaddingKt.padding-qDBjuR0(modifier1111114, f1113, Dp.constructor-impl(8.0f), f, Dp.constructor-impl(8.0f));
            Arrangement.Horizontal horizontalArrangement$iv1112 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Alignment.Vertical verticalAlignment$iv1112 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv1112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1112, verticalAlignment$iv1112, $composer2, 54);
            int compositeKeyHash$iv$iv1112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1112 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1112);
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
            Composer $this$Layout_u24lambda_u240$iv$iv1112 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, measurePolicy$iv1112, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, localMap$iv$iv1112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, Integer.valueOf(compositeKeyHash$iv$iv1112), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, materialized$iv$iv1112, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope1112 = RowScopeInstance.INSTANCE;
            if (icon != null) {
                $composer2.startReplaceGroup(1250777256);
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), tint, $composer2, 432 | (14 & ($dirty >> 9)), 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1250866939);
                $composer2.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk(label, (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 27648, 237482);
            if (hint != null) {
                $composer2.startReplaceGroup(733094755);
                KeyCapKt.KeyCap(hint, null, 11.0f, $composer2, 384 | (14 & ($dirty >> 12)), 2);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1251127835);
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
            Modifier modifier1111115 = modifier;
            ImageVector imageVector1112 = icon;
            String str1112 = hint;
            boolean z1113 = enabled;
            long j1114 = accent;
            scopeUpdateScopeEndRestartGroup.updateScope((v9, v10) -> {
                return ControlChip_RFMEUTM$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, r9, v9, v10);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0211  */
    /* JADX WARN: Code duplicated, block: B:103:0x022f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0248  */
    /* JADX WARN: Code duplicated, block: B:109:0x0273  */
    /* JADX WARN: Code duplicated, block: B:112:0x027d  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:117:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:121:0x0390  */
    /* JADX WARN: Code duplicated, block: B:124:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:125:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:128:0x0413  */
    /* JADX WARN: Code duplicated, block: B:129:0x0418  */
    /* JADX WARN: Code duplicated, block: B:133:0x045f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0471  */
    /* JADX WARN: Code duplicated, block: B:139:0x048d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0109  */
    /* JADX WARN: Code duplicated, block: B:51:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x011b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138  */
    /* JADX WARN: Code duplicated, block: B:61:0x013d  */
    /* JADX WARN: Code duplicated, block: B:65:0x014b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:71:0x016d  */
    /* JADX WARN: Code duplicated, block: B:75:0x017e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0182  */
    /* JADX WARN: Code duplicated, block: B:79:0x018f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0197  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01de  */
    /* JADX WARN: Code duplicated, block: B:99:0x01fe  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 886897347, startOffset = 1560, endOffset = 3115)
    @Composable
    /* JADX INFO: renamed from: ControlIconButton-0DZN8_U, reason: not valid java name */
    public static final void m967ControlIconButton0DZN8_U(ImageVector icon, String contentDescription, Function0<Unit> function0, Modifier modifier, float size, float iconSize, boolean enabled, long accent, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        State hovered$delegate;
        long j;
        float f;
        State scale$delegate;
        Modifier modifier2;
        boolean invalid$iv;
        Object obj2;
        Function0 factory$iv$iv$iv;
        long j2;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(886897347);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(contentDescription) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if ((i & 16) != 0) {
                if (($changed & 24576) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(size)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                }
                if ((i & 32) != 0) {
                    if (($changed & 196608) == 0) {
                        i6 = $dirty;
                        if ($composer2.changed(iconSize)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                    }
                    if ((i & 64) != 0) {
                        if (($changed & 1572864) == 0) {
                            i8 = $dirty;
                            if ($composer2.changed(enabled)) {
                                i9 = 1048576;
                            } else {
                                i9 = 524288;
                            }
                        }
                        if ((i & 128) != 0) {
                            if (($changed & User32.WS_CAPTION) == 0) {
                                i10 = $dirty;
                                if ($composer2.changed(accent)) {
                                    i11 = 8388608;
                                } else {
                                    i11 = 4194304;
                                }
                            }
                            if (($dirty & 4793491) != 4793490) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ($composer2.shouldExecute(z, $dirty & 1)) {
                                if ((i & 8) != 0) {
                                    modifier = (Modifier) Modifier.Companion;
                                }
                                if ((i & 16) != 0) {
                                    size = Dp.constructor-impl(44.0f);
                                }
                                if ((i & 32) != 0) {
                                    iconSize = Dp.constructor-impl(24.0f);
                                }
                                if ((i & 64) != 0) {
                                    enabled = true;
                                }
                                if ((i & 128) != 0) {
                                    accent = Color.Companion.getWhite-0d7_KjU();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                                }
                                it$iv = $composer2.rememberedValue();
                                if (it$iv == Composer.Companion.getEmpty()) {
                                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                                    $composer2.updateRememberedValue(value$iv);
                                    obj = value$iv;
                                } else {
                                    obj = it$iv;
                                }
                                InteractionSource interactionSource = (MutableInteractionSource) obj;
                                hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource, $composer2, 6);
                                if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate) || !enabled) {
                                    j = Color.Companion.getTransparent-0d7_KjU();
                                } else {
                                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                                }
                                State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                                if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate) || !enabled) {
                                    f = 1.0f;
                                } else {
                                    f = 1.08f;
                                }
                                scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                                modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                                invalid$iv = $composer2.changed(scale$delegate);
                                Object it$iv2 = $composer2.rememberedValue();
                                if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                                    Object value$iv2 = (v1) -> {
                                        return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                                    };
                                    modifier2 = modifier2;
                                    $composer2.updateRememberedValue(value$iv2);
                                    obj2 = value$iv2;
                                } else {
                                    obj2 = it$iv2;
                                }
                                Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource, false, 2, (Object) null), interactionSource, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
                                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                                if (enabled) {
                                    j2 = accent;
                                } else {
                                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                                }
                                IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                                $composer2.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                }
                            } else {
                                $composer2.skipToGroupEnd();
                            }
                            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                Modifier modifier3 = modifier;
                                float f2 = size;
                                float f3 = iconSize;
                                boolean z2 = enabled;
                                long j3 = accent;
                                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                    return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                                });
                            }
                        }
                        i10 = $dirty;
                        i11 = User32.WS_CAPTION;
                        $dirty = i10 | i11;
                        if (($dirty & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                size = Dp.constructor-impl(44.0f);
                            }
                            if ((i & 32) != 0) {
                                iconSize = Dp.constructor-impl(24.0f);
                            }
                            if ((i & 64) != 0) {
                                enabled = true;
                            }
                            if ((i & 128) != 0) {
                                accent = Color.Companion.getWhite-0d7_KjU();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                            }
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv3 = InteractionSourceKt.MutableInteractionSource();
                                $composer2.updateRememberedValue(value$iv3);
                                obj = value$iv3;
                            } else {
                                obj = it$iv;
                            }
                            InteractionSource interactionSource2 = (MutableInteractionSource) obj;
                            hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource2, $composer2, 6);
                            if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                                j = Color.Companion.getTransparent-0d7_KjU();
                            } else {
                                j = Color.Companion.getTransparent-0d7_KjU();
                            }
                            State background$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                            if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                                f = 1.0f;
                            } else {
                                f = 1.0f;
                            }
                            scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                            modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                            invalid$iv = $composer2.changed(scale$delegate);
                            Object it$iv3 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                Object value$iv4 = (v1) -> {
                                    return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                                };
                                modifier2 = modifier2;
                                $composer2.updateRememberedValue(value$iv4);
                                obj2 = value$iv4;
                            } else {
                                Object value$iv5 = (v1) -> {
                                    return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                                };
                                modifier2 = modifier2;
                                $composer2.updateRememberedValue(value$iv5);
                                obj2 = value$iv5;
                            }
                            Modifier modifier$iv2 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate2.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource2, false, 2, (Object) null), interactionSource2, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getCenter();
                            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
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
                            if (enabled) {
                                j2 = accent;
                            } else {
                                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                            $composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier4 = modifier;
                            float f4 = size;
                            float f5 = iconSize;
                            boolean z3 = enabled;
                            long j4 = accent;
                            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                            });
                        }
                    }
                    i8 = $dirty;
                    i9 = 1572864;
                    $dirty = i8 | i9;
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(accent)) {
                                i11 = 8388608;
                            } else {
                                i11 = 4194304;
                            }
                        }
                        if (($dirty & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                size = Dp.constructor-impl(44.0f);
                            }
                            if ((i & 32) != 0) {
                                iconSize = Dp.constructor-impl(24.0f);
                            }
                            if ((i & 64) != 0) {
                                enabled = true;
                            }
                            if ((i & 128) != 0) {
                                accent = Color.Companion.getWhite-0d7_KjU();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                            }
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv6 = InteractionSourceKt.MutableInteractionSource();
                                $composer2.updateRememberedValue(value$iv6);
                                obj = value$iv6;
                            } else {
                                obj = it$iv;
                            }
                            InteractionSource interactionSource3 = (MutableInteractionSource) obj;
                            hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource3, $composer2, 6);
                            if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                                j = Color.Companion.getTransparent-0d7_KjU();
                            } else {
                                j = Color.Companion.getTransparent-0d7_KjU();
                            }
                            State background$delegate3 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                            if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                                f = 1.0f;
                            } else {
                                f = 1.0f;
                            }
                            scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                            modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                            invalid$iv = $composer2.changed(scale$delegate);
                            Object it$iv4 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                Object value$iv7 = (v1) -> {
                                    return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                                };
                                modifier2 = modifier2;
                                $composer2.updateRememberedValue(value$iv7);
                                obj2 = value$iv7;
                            } else {
                                Object value$iv8 = (v1) -> {
                                    return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                                };
                                modifier2 = modifier2;
                                $composer2.updateRememberedValue(value$iv8);
                                obj2 = value$iv8;
                            }
                            Modifier modifier$iv3 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate3.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource3, false, 2, (Object) null), interactionSource3, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getCenter();
                            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 54);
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
                            if (enabled) {
                                j2 = accent;
                            } else {
                                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                            $composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier5 = modifier;
                            float f6 = size;
                            float f7 = iconSize;
                            boolean z4 = enabled;
                            long j5 = accent;
                            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = User32.WS_CAPTION;
                    $dirty = i10 | i11;
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            size = Dp.constructor-impl(44.0f);
                        }
                        if ((i & 32) != 0) {
                            iconSize = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 64) != 0) {
                            enabled = true;
                        }
                        if ((i & 128) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv9 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv9);
                            obj = value$iv9;
                        } else {
                            obj = it$iv;
                        }
                        InteractionSource interactionSource4 = (MutableInteractionSource) obj;
                        hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource4, $composer2, 6);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        } else {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        }
                        State background$delegate4 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            f = 1.0f;
                        } else {
                            f = 1.0f;
                        }
                        scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                        modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                        invalid$iv = $composer2.changed(scale$delegate);
                        Object it$iv5 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv10 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv10);
                            obj2 = value$iv10;
                        } else {
                            Object value$iv11 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv11);
                            obj2 = value$iv11;
                        }
                        Modifier modifier$iv4 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate4.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource4, false, 2, (Object) null), interactionSource4, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 54);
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
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier6 = modifier;
                        float f8 = size;
                        float f9 = iconSize;
                        boolean z5 = enabled;
                        long j6 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 196608;
                $dirty = i6 | i7;
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(enabled)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                    }
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(accent)) {
                                i11 = 8388608;
                            } else {
                                i11 = 4194304;
                            }
                        }
                        if (($dirty & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                size = Dp.constructor-impl(44.0f);
                            }
                            if ((i & 32) != 0) {
                                iconSize = Dp.constructor-impl(24.0f);
                            }
                            if ((i & 64) != 0) {
                                enabled = true;
                            }
                            if ((i & 128) != 0) {
                                accent = Color.Companion.getWhite-0d7_KjU();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                            }
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv12 = InteractionSourceKt.MutableInteractionSource();
                                $composer2.updateRememberedValue(value$iv12);
                                obj = value$iv12;
                            } else {
                                obj = it$iv;
                            }
                            InteractionSource interactionSource5 = (MutableInteractionSource) obj;
                            hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource5, $composer2, 6);
                            if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                                j = Color.Companion.getTransparent-0d7_KjU();
                            } else {
                                j = Color.Companion.getTransparent-0d7_KjU();
                            }
                            State background$delegate5 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                            if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                                f = 1.0f;
                            } else {
                                f = 1.0f;
                            }
                            scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                            modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                            invalid$iv = $composer2.changed(scale$delegate);
                            Object it$iv6 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                Object value$iv13 = (v1) -> {
                                    return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                                };
                                modifier2 = modifier2;
                                $composer2.updateRememberedValue(value$iv13);
                                obj2 = value$iv13;
                            } else {
                                Object value$iv14 = (v1) -> {
                                    return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                                };
                                modifier2 = modifier2;
                                $composer2.updateRememberedValue(value$iv14);
                                obj2 = value$iv14;
                            }
                            Modifier modifier$iv5 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate5.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource5, false, 2, (Object) null), interactionSource5, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getCenter();
                            Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, 54);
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
                            RowScope rowScope5 = RowScopeInstance.INSTANCE;
                            if (enabled) {
                                j2 = accent;
                            } else {
                                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                            $composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier7 = modifier;
                            float f10 = size;
                            float f11 = iconSize;
                            boolean z6 = enabled;
                            long j7 = accent;
                            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = User32.WS_CAPTION;
                    $dirty = i10 | i11;
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            size = Dp.constructor-impl(44.0f);
                        }
                        if ((i & 32) != 0) {
                            iconSize = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 64) != 0) {
                            enabled = true;
                        }
                        if ((i & 128) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv15 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv15);
                            obj = value$iv15;
                        } else {
                            obj = it$iv;
                        }
                        InteractionSource interactionSource6 = (MutableInteractionSource) obj;
                        hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource6, $composer2, 6);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        } else {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        }
                        State background$delegate6 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            f = 1.0f;
                        } else {
                            f = 1.0f;
                        }
                        scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                        modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                        invalid$iv = $composer2.changed(scale$delegate);
                        Object it$iv7 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv16 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv16);
                            obj2 = value$iv16;
                        } else {
                            Object value$iv17 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv17);
                            obj2 = value$iv17;
                        }
                        Modifier modifier$iv6 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate6.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource6, false, 2, (Object) null), interactionSource6, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, 54);
                        int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope6 = RowScopeInstance.INSTANCE;
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier8 = modifier;
                        float f12 = size;
                        float f13 = iconSize;
                        boolean z7 = enabled;
                        long j8 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 1572864;
                $dirty = i8 | i9;
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(accent)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            size = Dp.constructor-impl(44.0f);
                        }
                        if ((i & 32) != 0) {
                            iconSize = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 64) != 0) {
                            enabled = true;
                        }
                        if ((i & 128) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv18 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv18);
                            obj = value$iv18;
                        } else {
                            obj = it$iv;
                        }
                        InteractionSource interactionSource7 = (MutableInteractionSource) obj;
                        hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource7, $composer2, 6);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        } else {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        }
                        State background$delegate7 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            f = 1.0f;
                        } else {
                            f = 1.0f;
                        }
                        scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                        modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                        invalid$iv = $composer2.changed(scale$delegate);
                        Object it$iv8 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv19 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv19);
                            obj2 = value$iv19;
                        } else {
                            Object value$iv110 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv110);
                            obj2 = value$iv110;
                        }
                        Modifier modifier$iv7 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate7.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource7, false, 2, (Object) null), interactionSource7, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer2, 54);
                        int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope7 = RowScopeInstance.INSTANCE;
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier9 = modifier;
                        float f14 = size;
                        float f15 = iconSize;
                        boolean z8 = enabled;
                        long j9 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        size = Dp.constructor-impl(44.0f);
                    }
                    if ((i & 32) != 0) {
                        iconSize = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 64) != 0) {
                        enabled = true;
                    }
                    if ((i & 128) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv111 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv111);
                        obj = value$iv111;
                    } else {
                        obj = it$iv;
                    }
                    InteractionSource interactionSource8 = (MutableInteractionSource) obj;
                    hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource8, $composer2, 6);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    } else {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    }
                    State background$delegate8 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                    }
                    scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                    modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                    invalid$iv = $composer2.changed(scale$delegate);
                    Object it$iv9 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv112 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv112);
                        obj2 = value$iv112;
                    } else {
                        Object value$iv113 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv113);
                        obj2 = value$iv113;
                    }
                    Modifier modifier$iv8 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate8.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource8, false, 2, (Object) null), interactionSource8, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer2, 54);
                    int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope8 = RowScopeInstance.INSTANCE;
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier10 = modifier;
                    float f16 = size;
                    float f17 = iconSize;
                    boolean z9 = enabled;
                    long j10 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i4 = $dirty;
            i5 = 24576;
            $dirty = i4 | i5;
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(iconSize)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(enabled)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                    }
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(accent)) {
                                i11 = 8388608;
                            } else {
                                i11 = 4194304;
                            }
                        }
                        if (($dirty & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                size = Dp.constructor-impl(44.0f);
                            }
                            if ((i & 32) != 0) {
                                iconSize = Dp.constructor-impl(24.0f);
                            }
                            if ((i & 64) != 0) {
                                enabled = true;
                            }
                            if ((i & 128) != 0) {
                                accent = Color.Companion.getWhite-0d7_KjU();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                            }
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv114 = InteractionSourceKt.MutableInteractionSource();
                                $composer2.updateRememberedValue(value$iv114);
                                obj = value$iv114;
                            } else {
                                obj = it$iv;
                            }
                            InteractionSource interactionSource9 = (MutableInteractionSource) obj;
                            hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource9, $composer2, 6);
                            if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                                j = Color.Companion.getTransparent-0d7_KjU();
                            } else {
                                j = Color.Companion.getTransparent-0d7_KjU();
                            }
                            State background$delegate9 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                            if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                                f = 1.0f;
                            } else {
                                f = 1.0f;
                            }
                            scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                            modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                            invalid$iv = $composer2.changed(scale$delegate);
                            Object it$iv10 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                Object value$iv115 = (v1) -> {
                                    return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                                };
                                modifier2 = modifier2;
                                $composer2.updateRememberedValue(value$iv115);
                                obj2 = value$iv115;
                            } else {
                                Object value$iv116 = (v1) -> {
                                    return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                                };
                                modifier2 = modifier2;
                                $composer2.updateRememberedValue(value$iv116);
                                obj2 = value$iv116;
                            }
                            Modifier modifier$iv9 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate9.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource9, false, 2, (Object) null), interactionSource9, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.getCenter();
                            Alignment.Vertical verticalAlignment$iv9 = Alignment.Companion.getCenterVertically();
                            MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv9, $composer2, 54);
                            int compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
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
                            Composer $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, Integer.valueOf(compositeKeyHash$iv$iv9), ComposeUiNode.Companion.getSetCompositeKeyHash());
                            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv9, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                            RowScope rowScope9 = RowScopeInstance.INSTANCE;
                            if (enabled) {
                                j2 = accent;
                            } else {
                                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                            $composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier11 = modifier;
                            float f18 = size;
                            float f19 = iconSize;
                            boolean z10 = enabled;
                            long j11 = accent;
                            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = User32.WS_CAPTION;
                    $dirty = i10 | i11;
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            size = Dp.constructor-impl(44.0f);
                        }
                        if ((i & 32) != 0) {
                            iconSize = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 64) != 0) {
                            enabled = true;
                        }
                        if ((i & 128) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv117 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv117);
                            obj = value$iv117;
                        } else {
                            obj = it$iv;
                        }
                        InteractionSource interactionSource10 = (MutableInteractionSource) obj;
                        hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource10, $composer2, 6);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        } else {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        }
                        State background$delegate10 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            f = 1.0f;
                        } else {
                            f = 1.0f;
                        }
                        scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                        modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                        invalid$iv = $composer2.changed(scale$delegate);
                        Object it$iv11 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv118 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv118);
                            obj2 = value$iv118;
                        } else {
                            Object value$iv119 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv119);
                            obj2 = value$iv119;
                        }
                        Modifier modifier$iv10 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate10.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource10, false, 2, (Object) null), interactionSource10, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical verticalAlignment$iv10 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv10, $composer2, 54);
                        int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope10 = RowScopeInstance.INSTANCE;
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier12 = modifier;
                        float f110 = size;
                        float f111 = iconSize;
                        boolean z11 = enabled;
                        long j12 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 1572864;
                $dirty = i8 | i9;
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(accent)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            size = Dp.constructor-impl(44.0f);
                        }
                        if ((i & 32) != 0) {
                            iconSize = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 64) != 0) {
                            enabled = true;
                        }
                        if ((i & 128) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv1110 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv1110);
                            obj = value$iv1110;
                        } else {
                            obj = it$iv;
                        }
                        InteractionSource interactionSource11 = (MutableInteractionSource) obj;
                        hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource11, $composer2, 6);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        } else {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        }
                        State background$delegate11 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            f = 1.0f;
                        } else {
                            f = 1.0f;
                        }
                        scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                        modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                        invalid$iv = $composer2.changed(scale$delegate);
                        Object it$iv12 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv1111 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv1111);
                            obj2 = value$iv1111;
                        } else {
                            Object value$iv1112 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv1112);
                            obj2 = value$iv1112;
                        }
                        Modifier modifier$iv11 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate11.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource11, false, 2, (Object) null), interactionSource11, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical verticalAlignment$iv11 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, verticalAlignment$iv11, $composer2, 54);
                        int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope11 = RowScopeInstance.INSTANCE;
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier13 = modifier;
                        float f112 = size;
                        float f113 = iconSize;
                        boolean z12 = enabled;
                        long j13 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        size = Dp.constructor-impl(44.0f);
                    }
                    if ((i & 32) != 0) {
                        iconSize = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 64) != 0) {
                        enabled = true;
                    }
                    if ((i & 128) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv1113 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv1113);
                        obj = value$iv1113;
                    } else {
                        obj = it$iv;
                    }
                    InteractionSource interactionSource12 = (MutableInteractionSource) obj;
                    hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource12, $composer2, 6);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    } else {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    }
                    State background$delegate12 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                    }
                    scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                    modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                    invalid$iv = $composer2.changed(scale$delegate);
                    Object it$iv13 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv1114 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv1114);
                        obj2 = value$iv1114;
                    } else {
                        Object value$iv1115 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv1115);
                        obj2 = value$iv1115;
                    }
                    Modifier modifier$iv12 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate12.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource12, false, 2, (Object) null), interactionSource12, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv12 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv12 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, verticalAlignment$iv12, $composer2, 54);
                    int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope12 = RowScopeInstance.INSTANCE;
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier14 = modifier;
                    float f114 = size;
                    float f115 = iconSize;
                    boolean z13 = enabled;
                    long j14 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(enabled)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(accent)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            size = Dp.constructor-impl(44.0f);
                        }
                        if ((i & 32) != 0) {
                            iconSize = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 64) != 0) {
                            enabled = true;
                        }
                        if ((i & 128) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv1116 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv1116);
                            obj = value$iv1116;
                        } else {
                            obj = it$iv;
                        }
                        InteractionSource interactionSource13 = (MutableInteractionSource) obj;
                        hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource13, $composer2, 6);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        } else {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        }
                        State background$delegate13 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            f = 1.0f;
                        } else {
                            f = 1.0f;
                        }
                        scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                        modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                        invalid$iv = $composer2.changed(scale$delegate);
                        Object it$iv14 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv1117 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv1117);
                            obj2 = value$iv1117;
                        } else {
                            Object value$iv1118 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv1118);
                            obj2 = value$iv1118;
                        }
                        Modifier modifier$iv13 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate13.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource13, false, 2, (Object) null), interactionSource13, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical verticalAlignment$iv13 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, verticalAlignment$iv13, $composer2, 54);
                        int compositeKeyHash$iv$iv13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer2, modifier$iv13);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv13 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, Integer.valueOf(compositeKeyHash$iv$iv13), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv13, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv13, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope13 = RowScopeInstance.INSTANCE;
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier15 = modifier;
                        float f116 = size;
                        float f117 = iconSize;
                        boolean z14 = enabled;
                        long j15 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        size = Dp.constructor-impl(44.0f);
                    }
                    if ((i & 32) != 0) {
                        iconSize = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 64) != 0) {
                        enabled = true;
                    }
                    if ((i & 128) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv1119 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv1119);
                        obj = value$iv1119;
                    } else {
                        obj = it$iv;
                    }
                    InteractionSource interactionSource14 = (MutableInteractionSource) obj;
                    hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource14, $composer2, 6);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    } else {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    }
                    State background$delegate14 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                    }
                    scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                    modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                    invalid$iv = $composer2.changed(scale$delegate);
                    Object it$iv15 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv11110 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv11110);
                        obj2 = value$iv11110;
                    } else {
                        Object value$iv11111 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv11111);
                        obj2 = value$iv11111;
                    }
                    Modifier modifier$iv14 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate14.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource14, false, 2, (Object) null), interactionSource14, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv14 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv14 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv14, verticalAlignment$iv14, $composer2, 54);
                    int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, Integer.valueOf(compositeKeyHash$iv$iv14), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope14 = RowScopeInstance.INSTANCE;
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier16 = modifier;
                    float f118 = size;
                    float f119 = iconSize;
                    boolean z15 = enabled;
                    long j16 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i8 = $dirty;
            i9 = 1572864;
            $dirty = i8 | i9;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(accent)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        size = Dp.constructor-impl(44.0f);
                    }
                    if ((i & 32) != 0) {
                        iconSize = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 64) != 0) {
                        enabled = true;
                    }
                    if ((i & 128) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv11112 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv11112);
                        obj = value$iv11112;
                    } else {
                        obj = it$iv;
                    }
                    InteractionSource interactionSource15 = (MutableInteractionSource) obj;
                    hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource15, $composer2, 6);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    } else {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    }
                    State background$delegate15 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                    }
                    scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                    modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                    invalid$iv = $composer2.changed(scale$delegate);
                    Object it$iv16 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv11113 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv11113);
                        obj2 = value$iv11113;
                    } else {
                        Object value$iv11114 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv11114);
                        obj2 = value$iv11114;
                    }
                    Modifier modifier$iv15 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate15.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource15, false, 2, (Object) null), interactionSource15, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv15 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv15 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalArrangement$iv15, verticalAlignment$iv15, $composer2, 54);
                    int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, Integer.valueOf(compositeKeyHash$iv$iv15), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv15, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope15 = RowScopeInstance.INSTANCE;
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier17 = modifier;
                    float f1110 = size;
                    float f1111 = iconSize;
                    boolean z16 = enabled;
                    long j17 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i10 = $dirty;
            i11 = User32.WS_CAPTION;
            $dirty = i10 | i11;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    size = Dp.constructor-impl(44.0f);
                }
                if ((i & 32) != 0) {
                    iconSize = Dp.constructor-impl(24.0f);
                }
                if ((i & 64) != 0) {
                    enabled = true;
                }
                if ((i & 128) != 0) {
                    accent = Color.Companion.getWhite-0d7_KjU();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv11115 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv11115);
                    obj = value$iv11115;
                } else {
                    obj = it$iv;
                }
                InteractionSource interactionSource16 = (MutableInteractionSource) obj;
                hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource16, $composer2, 6);
                if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                    j = Color.Companion.getTransparent-0d7_KjU();
                } else {
                    j = Color.Companion.getTransparent-0d7_KjU();
                }
                State background$delegate16 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                    f = 1.0f;
                } else {
                    f = 1.0f;
                }
                scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                invalid$iv = $composer2.changed(scale$delegate);
                Object it$iv17 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv11116 = (v1) -> {
                        return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv11116);
                    obj2 = value$iv11116;
                } else {
                    Object value$iv11117 = (v1) -> {
                        return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv11117);
                    obj2 = value$iv11117;
                }
                Modifier modifier$iv16 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate16.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource16, false, 2, (Object) null), interactionSource16, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv16 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv16 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalArrangement$iv16, verticalAlignment$iv16, $composer2, 54);
                int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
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
                Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, Integer.valueOf(compositeKeyHash$iv$iv16), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope16 = RowScopeInstance.INSTANCE;
                if (enabled) {
                    j2 = accent;
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier18 = modifier;
                float f1112 = size;
                float f1113 = iconSize;
                boolean z17 = enabled;
                long j18 = accent;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if ((i & 16) != 0) {
            if (($changed & 24576) == 0) {
                i4 = $dirty;
                if ($composer2.changed(size)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(iconSize)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if ((i & 64) != 0) {
                    if (($changed & 1572864) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(enabled)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                    }
                    if ((i & 128) != 0) {
                        if (($changed & User32.WS_CAPTION) == 0) {
                            i10 = $dirty;
                            if ($composer2.changed(accent)) {
                                i11 = 8388608;
                            } else {
                                i11 = 4194304;
                            }
                        }
                        if (($dirty & 4793491) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            if ((i & 8) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 16) != 0) {
                                size = Dp.constructor-impl(44.0f);
                            }
                            if ((i & 32) != 0) {
                                iconSize = Dp.constructor-impl(24.0f);
                            }
                            if ((i & 64) != 0) {
                                enabled = true;
                            }
                            if ((i & 128) != 0) {
                                accent = Color.Companion.getWhite-0d7_KjU();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                            }
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv11118 = InteractionSourceKt.MutableInteractionSource();
                                $composer2.updateRememberedValue(value$iv11118);
                                obj = value$iv11118;
                            } else {
                                obj = it$iv;
                            }
                            InteractionSource interactionSource17 = (MutableInteractionSource) obj;
                            hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource17, $composer2, 6);
                            if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                                j = Color.Companion.getTransparent-0d7_KjU();
                            } else {
                                j = Color.Companion.getTransparent-0d7_KjU();
                            }
                            State background$delegate17 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                            if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                                f = 1.0f;
                            } else {
                                f = 1.0f;
                            }
                            scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                            modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                            invalid$iv = $composer2.changed(scale$delegate);
                            Object it$iv18 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                Object value$iv11119 = (v1) -> {
                                    return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                                };
                                modifier2 = modifier2;
                                $composer2.updateRememberedValue(value$iv11119);
                                obj2 = value$iv11119;
                            } else {
                                Object value$iv111110 = (v1) -> {
                                    return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                                };
                                modifier2 = modifier2;
                                $composer2.updateRememberedValue(value$iv111110);
                                obj2 = value$iv111110;
                            }
                            Modifier modifier$iv17 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate17.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource17, false, 2, (Object) null), interactionSource17, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv17 = Arrangement.INSTANCE.getCenter();
                            Alignment.Vertical verticalAlignment$iv17 = Alignment.Companion.getCenterVertically();
                            MeasurePolicy measurePolicy$iv17 = RowKt.rowMeasurePolicy(horizontalArrangement$iv17, verticalAlignment$iv17, $composer2, 54);
                            int compositeKeyHash$iv$iv17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv17 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer2, modifier$iv17);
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
                            Composer $this$Layout_u24lambda_u240$iv$iv17 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, Integer.valueOf(compositeKeyHash$iv$iv17), ComposeUiNode.Companion.getSetCompositeKeyHash());
                            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv17, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv17, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                            RowScope rowScope17 = RowScopeInstance.INSTANCE;
                            if (enabled) {
                                j2 = accent;
                            } else {
                                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            }
                            IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                            $composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier19 = modifier;
                            float f1114 = size;
                            float f1115 = iconSize;
                            boolean z18 = enabled;
                            long j19 = accent;
                            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                                return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                            });
                        }
                    }
                    i10 = $dirty;
                    i11 = User32.WS_CAPTION;
                    $dirty = i10 | i11;
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            size = Dp.constructor-impl(44.0f);
                        }
                        if ((i & 32) != 0) {
                            iconSize = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 64) != 0) {
                            enabled = true;
                        }
                        if ((i & 128) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv111111 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv111111);
                            obj = value$iv111111;
                        } else {
                            obj = it$iv;
                        }
                        InteractionSource interactionSource18 = (MutableInteractionSource) obj;
                        hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource18, $composer2, 6);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        } else {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        }
                        State background$delegate18 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            f = 1.0f;
                        } else {
                            f = 1.0f;
                        }
                        scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                        modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                        invalid$iv = $composer2.changed(scale$delegate);
                        Object it$iv19 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv111112 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv111112);
                            obj2 = value$iv111112;
                        } else {
                            Object value$iv111113 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv111113);
                            obj2 = value$iv111113;
                        }
                        Modifier modifier$iv18 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate18.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource18, false, 2, (Object) null), interactionSource18, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv18 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical verticalAlignment$iv18 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv18 = RowKt.rowMeasurePolicy(horizontalArrangement$iv18, verticalAlignment$iv18, $composer2, 54);
                        int compositeKeyHash$iv$iv18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv18 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer2, modifier$iv18);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv18 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, Integer.valueOf(compositeKeyHash$iv$iv18), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv18, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope18 = RowScopeInstance.INSTANCE;
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier110 = modifier;
                        float f1116 = size;
                        float f1117 = iconSize;
                        boolean z19 = enabled;
                        long j110 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 1572864;
                $dirty = i8 | i9;
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(accent)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            size = Dp.constructor-impl(44.0f);
                        }
                        if ((i & 32) != 0) {
                            iconSize = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 64) != 0) {
                            enabled = true;
                        }
                        if ((i & 128) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv111114 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv111114);
                            obj = value$iv111114;
                        } else {
                            obj = it$iv;
                        }
                        InteractionSource interactionSource19 = (MutableInteractionSource) obj;
                        hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource19, $composer2, 6);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        } else {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        }
                        State background$delegate19 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            f = 1.0f;
                        } else {
                            f = 1.0f;
                        }
                        scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                        modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                        invalid$iv = $composer2.changed(scale$delegate);
                        Object it$iv110 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv111115 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv111115);
                            obj2 = value$iv111115;
                        } else {
                            Object value$iv111116 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv111116);
                            obj2 = value$iv111116;
                        }
                        Modifier modifier$iv19 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate19.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource19, false, 2, (Object) null), interactionSource19, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv19 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical verticalAlignment$iv19 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv19 = RowKt.rowMeasurePolicy(horizontalArrangement$iv19, verticalAlignment$iv19, $composer2, 54);
                        int compositeKeyHash$iv$iv19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv19 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer2, modifier$iv19);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv19 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, Integer.valueOf(compositeKeyHash$iv$iv19), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv19, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope19 = RowScopeInstance.INSTANCE;
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier111 = modifier;
                        float f1118 = size;
                        float f1119 = iconSize;
                        boolean z110 = enabled;
                        long j111 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        size = Dp.constructor-impl(44.0f);
                    }
                    if ((i & 32) != 0) {
                        iconSize = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 64) != 0) {
                        enabled = true;
                    }
                    if ((i & 128) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv111117 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv111117);
                        obj = value$iv111117;
                    } else {
                        obj = it$iv;
                    }
                    InteractionSource interactionSource110 = (MutableInteractionSource) obj;
                    hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource110, $composer2, 6);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    } else {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    }
                    State background$delegate110 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                    }
                    scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                    modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                    invalid$iv = $composer2.changed(scale$delegate);
                    Object it$iv111 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv111118 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv111118);
                        obj2 = value$iv111118;
                    } else {
                        Object value$iv111119 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv111119);
                        obj2 = value$iv111119;
                    }
                    Modifier modifier$iv110 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate110.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource110, false, 2, (Object) null), interactionSource110, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv110 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv110 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv110, verticalAlignment$iv110, $composer2, 54);
                    int compositeKeyHash$iv$iv110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv110 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv110);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv110 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, measurePolicy$iv110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, localMap$iv$iv110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, Integer.valueOf(compositeKeyHash$iv$iv110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope110 = RowScopeInstance.INSTANCE;
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier112 = modifier;
                    float f11110 = size;
                    float f11111 = iconSize;
                    boolean z111 = enabled;
                    long j112 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i6 = $dirty;
            i7 = 196608;
            $dirty = i6 | i7;
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(enabled)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(accent)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            size = Dp.constructor-impl(44.0f);
                        }
                        if ((i & 32) != 0) {
                            iconSize = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 64) != 0) {
                            enabled = true;
                        }
                        if ((i & 128) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv1111110 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv1111110);
                            obj = value$iv1111110;
                        } else {
                            obj = it$iv;
                        }
                        InteractionSource interactionSource111 = (MutableInteractionSource) obj;
                        hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource111, $composer2, 6);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        } else {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        }
                        State background$delegate111 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            f = 1.0f;
                        } else {
                            f = 1.0f;
                        }
                        scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                        modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                        invalid$iv = $composer2.changed(scale$delegate);
                        Object it$iv112 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv1111111 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv1111111);
                            obj2 = value$iv1111111;
                        } else {
                            Object value$iv1111112 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv1111112);
                            obj2 = value$iv1111112;
                        }
                        Modifier modifier$iv111 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate111.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource111, false, 2, (Object) null), interactionSource111, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv111 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical verticalAlignment$iv111 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv111, verticalAlignment$iv111, $composer2, 54);
                        int compositeKeyHash$iv$iv111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv111 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv111 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, measurePolicy$iv111, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, localMap$iv$iv111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, Integer.valueOf(compositeKeyHash$iv$iv111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope111 = RowScopeInstance.INSTANCE;
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier113 = modifier;
                        float f11112 = size;
                        float f11113 = iconSize;
                        boolean z112 = enabled;
                        long j113 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        size = Dp.constructor-impl(44.0f);
                    }
                    if ((i & 32) != 0) {
                        iconSize = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 64) != 0) {
                        enabled = true;
                    }
                    if ((i & 128) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv1111113 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv1111113);
                        obj = value$iv1111113;
                    } else {
                        obj = it$iv;
                    }
                    InteractionSource interactionSource112 = (MutableInteractionSource) obj;
                    hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource112, $composer2, 6);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    } else {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    }
                    State background$delegate112 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                    }
                    scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                    modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                    invalid$iv = $composer2.changed(scale$delegate);
                    Object it$iv113 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv1111114 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv1111114);
                        obj2 = value$iv1111114;
                    } else {
                        Object value$iv1111115 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv1111115);
                        obj2 = value$iv1111115;
                    }
                    Modifier modifier$iv112 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate112.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource112, false, 2, (Object) null), interactionSource112, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv112 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv112 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv112, verticalAlignment$iv112, $composer2, 54);
                    int compositeKeyHash$iv$iv112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv112);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv112 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, Integer.valueOf(compositeKeyHash$iv$iv112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope112 = RowScopeInstance.INSTANCE;
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier114 = modifier;
                    float f11114 = size;
                    float f11115 = iconSize;
                    boolean z113 = enabled;
                    long j114 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i8 = $dirty;
            i9 = 1572864;
            $dirty = i8 | i9;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(accent)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        size = Dp.constructor-impl(44.0f);
                    }
                    if ((i & 32) != 0) {
                        iconSize = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 64) != 0) {
                        enabled = true;
                    }
                    if ((i & 128) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv1111116 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv1111116);
                        obj = value$iv1111116;
                    } else {
                        obj = it$iv;
                    }
                    InteractionSource interactionSource113 = (MutableInteractionSource) obj;
                    hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource113, $composer2, 6);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    } else {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    }
                    State background$delegate113 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                    }
                    scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                    modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                    invalid$iv = $composer2.changed(scale$delegate);
                    Object it$iv114 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv1111117 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv1111117);
                        obj2 = value$iv1111117;
                    } else {
                        Object value$iv1111118 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv1111118);
                        obj2 = value$iv1111118;
                    }
                    Modifier modifier$iv113 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate113.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource113, false, 2, (Object) null), interactionSource113, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv113 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv113 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv113 = RowKt.rowMeasurePolicy(horizontalArrangement$iv113, verticalAlignment$iv113, $composer2, 54);
                    int compositeKeyHash$iv$iv113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv113 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv113);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv113 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, measurePolicy$iv113, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, localMap$iv$iv113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, Integer.valueOf(compositeKeyHash$iv$iv113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope113 = RowScopeInstance.INSTANCE;
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier115 = modifier;
                    float f11116 = size;
                    float f11117 = iconSize;
                    boolean z114 = enabled;
                    long j115 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i10 = $dirty;
            i11 = User32.WS_CAPTION;
            $dirty = i10 | i11;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    size = Dp.constructor-impl(44.0f);
                }
                if ((i & 32) != 0) {
                    iconSize = Dp.constructor-impl(24.0f);
                }
                if ((i & 64) != 0) {
                    enabled = true;
                }
                if ((i & 128) != 0) {
                    accent = Color.Companion.getWhite-0d7_KjU();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv1111119 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv1111119);
                    obj = value$iv1111119;
                } else {
                    obj = it$iv;
                }
                InteractionSource interactionSource114 = (MutableInteractionSource) obj;
                hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource114, $composer2, 6);
                if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                    j = Color.Companion.getTransparent-0d7_KjU();
                } else {
                    j = Color.Companion.getTransparent-0d7_KjU();
                }
                State background$delegate114 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                    f = 1.0f;
                } else {
                    f = 1.0f;
                }
                scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                invalid$iv = $composer2.changed(scale$delegate);
                Object it$iv115 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv11111110 = (v1) -> {
                        return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv11111110);
                    obj2 = value$iv11111110;
                } else {
                    Object value$iv11111111 = (v1) -> {
                        return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv11111111);
                    obj2 = value$iv11111111;
                }
                Modifier modifier$iv114 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate114.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource114, false, 2, (Object) null), interactionSource114, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv114 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv114 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv114, verticalAlignment$iv114, $composer2, 54);
                int compositeKeyHash$iv$iv114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv114 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv114);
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
                Composer $this$Layout_u24lambda_u240$iv$iv114 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, measurePolicy$iv114, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, localMap$iv$iv114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, Integer.valueOf(compositeKeyHash$iv$iv114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, materialized$iv$iv114, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope114 = RowScopeInstance.INSTANCE;
                if (enabled) {
                    j2 = accent;
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier116 = modifier;
                float f11118 = size;
                float f11119 = iconSize;
                boolean z115 = enabled;
                long j116 = accent;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i4 = $dirty;
        i5 = 24576;
        $dirty = i4 | i5;
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i6 = $dirty;
                if ($composer2.changed(iconSize)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
            }
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(enabled)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i10 = $dirty;
                        if ($composer2.changed(accent)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                    }
                    if (($dirty & 4793491) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            size = Dp.constructor-impl(44.0f);
                        }
                        if ((i & 32) != 0) {
                            iconSize = Dp.constructor-impl(24.0f);
                        }
                        if ((i & 64) != 0) {
                            enabled = true;
                        }
                        if ((i & 128) != 0) {
                            accent = Color.Companion.getWhite-0d7_KjU();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                        }
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv11111112 = InteractionSourceKt.MutableInteractionSource();
                            $composer2.updateRememberedValue(value$iv11111112);
                            obj = value$iv11111112;
                        } else {
                            obj = it$iv;
                        }
                        InteractionSource interactionSource115 = (MutableInteractionSource) obj;
                        hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource115, $composer2, 6);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        } else {
                            j = Color.Companion.getTransparent-0d7_KjU();
                        }
                        State background$delegate115 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                        if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                            f = 1.0f;
                        } else {
                            f = 1.0f;
                        }
                        scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                        modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                        invalid$iv = $composer2.changed(scale$delegate);
                        Object it$iv116 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            Object value$iv11111113 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv11111113);
                            obj2 = value$iv11111113;
                        } else {
                            Object value$iv11111114 = (v1) -> {
                                return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv11111114);
                            obj2 = value$iv11111114;
                        }
                        Modifier modifier$iv115 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate115.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource115, false, 2, (Object) null), interactionSource115, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv115 = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical verticalAlignment$iv115 = Alignment.Companion.getCenterVertically();
                        MeasurePolicy measurePolicy$iv115 = RowKt.rowMeasurePolicy(horizontalArrangement$iv115, verticalAlignment$iv115, $composer2, 54);
                        int compositeKeyHash$iv$iv115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv115 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv115);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv115 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, measurePolicy$iv115, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, localMap$iv$iv115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, Integer.valueOf(compositeKeyHash$iv$iv115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv115, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope115 = RowScopeInstance.INSTANCE;
                        if (enabled) {
                            j2 = accent;
                        } else {
                            j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        }
                        IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier117 = modifier;
                        float f111110 = size;
                        float f111111 = iconSize;
                        boolean z116 = enabled;
                        long j117 = accent;
                        scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                            return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                        });
                    }
                }
                i10 = $dirty;
                i11 = User32.WS_CAPTION;
                $dirty = i10 | i11;
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        size = Dp.constructor-impl(44.0f);
                    }
                    if ((i & 32) != 0) {
                        iconSize = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 64) != 0) {
                        enabled = true;
                    }
                    if ((i & 128) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv11111115 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv11111115);
                        obj = value$iv11111115;
                    } else {
                        obj = it$iv;
                    }
                    InteractionSource interactionSource116 = (MutableInteractionSource) obj;
                    hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource116, $composer2, 6);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    } else {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    }
                    State background$delegate116 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                    }
                    scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                    modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                    invalid$iv = $composer2.changed(scale$delegate);
                    Object it$iv117 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv11111116 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv11111116);
                        obj2 = value$iv11111116;
                    } else {
                        Object value$iv11111117 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv11111117);
                        obj2 = value$iv11111117;
                    }
                    Modifier modifier$iv116 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate116.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource116, false, 2, (Object) null), interactionSource116, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv116 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv116 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv116 = RowKt.rowMeasurePolicy(horizontalArrangement$iv116, verticalAlignment$iv116, $composer2, 54);
                    int compositeKeyHash$iv$iv116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv116 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv116);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv116 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, measurePolicy$iv116, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, localMap$iv$iv116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, Integer.valueOf(compositeKeyHash$iv$iv116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope116 = RowScopeInstance.INSTANCE;
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier118 = modifier;
                    float f111112 = size;
                    float f111113 = iconSize;
                    boolean z117 = enabled;
                    long j118 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i8 = $dirty;
            i9 = 1572864;
            $dirty = i8 | i9;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(accent)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        size = Dp.constructor-impl(44.0f);
                    }
                    if ((i & 32) != 0) {
                        iconSize = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 64) != 0) {
                        enabled = true;
                    }
                    if ((i & 128) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv11111118 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv11111118);
                        obj = value$iv11111118;
                    } else {
                        obj = it$iv;
                    }
                    InteractionSource interactionSource117 = (MutableInteractionSource) obj;
                    hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource117, $composer2, 6);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    } else {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    }
                    State background$delegate117 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                    }
                    scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                    modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                    invalid$iv = $composer2.changed(scale$delegate);
                    Object it$iv118 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv11111119 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv11111119);
                        obj2 = value$iv11111119;
                    } else {
                        Object value$iv111111110 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv111111110);
                        obj2 = value$iv111111110;
                    }
                    Modifier modifier$iv117 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate117.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource117, false, 2, (Object) null), interactionSource117, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv117 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv117 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv117, verticalAlignment$iv117, $composer2, 54);
                    int compositeKeyHash$iv$iv117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv117 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv117);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv117 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, measurePolicy$iv117, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, localMap$iv$iv117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, Integer.valueOf(compositeKeyHash$iv$iv117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope117 = RowScopeInstance.INSTANCE;
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier119 = modifier;
                    float f111114 = size;
                    float f111115 = iconSize;
                    boolean z118 = enabled;
                    long j119 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i10 = $dirty;
            i11 = User32.WS_CAPTION;
            $dirty = i10 | i11;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    size = Dp.constructor-impl(44.0f);
                }
                if ((i & 32) != 0) {
                    iconSize = Dp.constructor-impl(24.0f);
                }
                if ((i & 64) != 0) {
                    enabled = true;
                }
                if ((i & 128) != 0) {
                    accent = Color.Companion.getWhite-0d7_KjU();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv111111111 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv111111111);
                    obj = value$iv111111111;
                } else {
                    obj = it$iv;
                }
                InteractionSource interactionSource118 = (MutableInteractionSource) obj;
                hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource118, $composer2, 6);
                if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                    j = Color.Companion.getTransparent-0d7_KjU();
                } else {
                    j = Color.Companion.getTransparent-0d7_KjU();
                }
                State background$delegate118 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                    f = 1.0f;
                } else {
                    f = 1.0f;
                }
                scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                invalid$iv = $composer2.changed(scale$delegate);
                Object it$iv119 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv111111112 = (v1) -> {
                        return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv111111112);
                    obj2 = value$iv111111112;
                } else {
                    Object value$iv111111113 = (v1) -> {
                        return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv111111113);
                    obj2 = value$iv111111113;
                }
                Modifier modifier$iv118 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate118.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource118, false, 2, (Object) null), interactionSource118, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv118 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv118 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv118 = RowKt.rowMeasurePolicy(horizontalArrangement$iv118, verticalAlignment$iv118, $composer2, 54);
                int compositeKeyHash$iv$iv118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv118 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv118);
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
                Composer $this$Layout_u24lambda_u240$iv$iv118 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, measurePolicy$iv118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, localMap$iv$iv118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, Integer.valueOf(compositeKeyHash$iv$iv118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, materialized$iv$iv118, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope118 = RowScopeInstance.INSTANCE;
                if (enabled) {
                    j2 = accent;
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier1110 = modifier;
                float f111116 = size;
                float f111117 = iconSize;
                boolean z119 = enabled;
                long j1110 = accent;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i6 = $dirty;
        i7 = 196608;
        $dirty = i6 | i7;
        if ((i & 64) != 0) {
            if (($changed & 1572864) == 0) {
                i8 = $dirty;
                if ($composer2.changed(enabled)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
            }
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i10 = $dirty;
                    if ($composer2.changed(accent)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                }
                if (($dirty & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        size = Dp.constructor-impl(44.0f);
                    }
                    if ((i & 32) != 0) {
                        iconSize = Dp.constructor-impl(24.0f);
                    }
                    if ((i & 64) != 0) {
                        enabled = true;
                    }
                    if ((i & 128) != 0) {
                        accent = Color.Companion.getWhite-0d7_KjU();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                    }
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv111111114 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv111111114);
                        obj = value$iv111111114;
                    } else {
                        obj = it$iv;
                    }
                    InteractionSource interactionSource119 = (MutableInteractionSource) obj;
                    hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource119, $composer2, 6);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    } else {
                        j = Color.Companion.getTransparent-0d7_KjU();
                    }
                    State background$delegate119 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                    if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                    }
                    scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                    modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                    invalid$iv = $composer2.changed(scale$delegate);
                    Object it$iv1110 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv111111115 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv111111115);
                        obj2 = value$iv111111115;
                    } else {
                        Object value$iv111111116 = (v1) -> {
                            return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv111111116);
                        obj2 = value$iv111111116;
                    }
                    Modifier modifier$iv119 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate119.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource119, false, 2, (Object) null), interactionSource119, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv119 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical verticalAlignment$iv119 = Alignment.Companion.getCenterVertically();
                    MeasurePolicy measurePolicy$iv119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv119, verticalAlignment$iv119, $composer2, 54);
                    int compositeKeyHash$iv$iv119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv119 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv119);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv119 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, measurePolicy$iv119, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, localMap$iv$iv119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, Integer.valueOf(compositeKeyHash$iv$iv119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv119, materialized$iv$iv119, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope119 = RowScopeInstance.INSTANCE;
                    if (enabled) {
                        j2 = accent;
                    } else {
                        j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier1111 = modifier;
                    float f111118 = size;
                    float f111119 = iconSize;
                    boolean z1110 = enabled;
                    long j1111 = accent;
                    scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                        return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                    });
                }
            }
            i10 = $dirty;
            i11 = User32.WS_CAPTION;
            $dirty = i10 | i11;
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    size = Dp.constructor-impl(44.0f);
                }
                if ((i & 32) != 0) {
                    iconSize = Dp.constructor-impl(24.0f);
                }
                if ((i & 64) != 0) {
                    enabled = true;
                }
                if ((i & 128) != 0) {
                    accent = Color.Companion.getWhite-0d7_KjU();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv111111117 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv111111117);
                    obj = value$iv111111117;
                } else {
                    obj = it$iv;
                }
                InteractionSource interactionSource1110 = (MutableInteractionSource) obj;
                hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource1110, $composer2, 6);
                if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                    j = Color.Companion.getTransparent-0d7_KjU();
                } else {
                    j = Color.Companion.getTransparent-0d7_KjU();
                }
                State background$delegate1110 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                    f = 1.0f;
                } else {
                    f = 1.0f;
                }
                scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                invalid$iv = $composer2.changed(scale$delegate);
                Object it$iv1111 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv111111118 = (v1) -> {
                        return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv111111118);
                    obj2 = value$iv111111118;
                } else {
                    Object value$iv111111119 = (v1) -> {
                        return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv111111119);
                    obj2 = value$iv111111119;
                }
                Modifier modifier$iv1110 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate1110.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource1110, false, 2, (Object) null), interactionSource1110, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv1110 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv1110 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv1110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1110, verticalAlignment$iv1110, $composer2, 54);
                int compositeKeyHash$iv$iv1110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1110 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1110);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1110 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, measurePolicy$iv1110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, localMap$iv$iv1110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, Integer.valueOf(compositeKeyHash$iv$iv1110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, materialized$iv$iv1110, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope1110 = RowScopeInstance.INSTANCE;
                if (enabled) {
                    j2 = accent;
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier1112 = modifier;
                float f1111110 = size;
                float f1111111 = iconSize;
                boolean z1111 = enabled;
                long j1112 = accent;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i8 = $dirty;
        i9 = 1572864;
        $dirty = i8 | i9;
        if ((i & 128) != 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i10 = $dirty;
                if ($composer2.changed(accent)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
            }
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    size = Dp.constructor-impl(44.0f);
                }
                if ((i & 32) != 0) {
                    iconSize = Dp.constructor-impl(24.0f);
                }
                if ((i & 64) != 0) {
                    enabled = true;
                }
                if ((i & 128) != 0) {
                    accent = Color.Companion.getWhite-0d7_KjU();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv1111111110 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv1111111110);
                    obj = value$iv1111111110;
                } else {
                    obj = it$iv;
                }
                InteractionSource interactionSource1111 = (MutableInteractionSource) obj;
                hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource1111, $composer2, 6);
                if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                    j = Color.Companion.getTransparent-0d7_KjU();
                } else {
                    j = Color.Companion.getTransparent-0d7_KjU();
                }
                State background$delegate1111 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
                if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                    f = 1.0f;
                } else {
                    f = 1.0f;
                }
                scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
                modifier2 = SizeKt.size-3ABfNKs(modifier, size);
                invalid$iv = $composer2.changed(scale$delegate);
                Object it$iv1112 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv1111111111 = (v1) -> {
                        return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv1111111111);
                    obj2 = value$iv1111111111;
                } else {
                    Object value$iv1111111112 = (v1) -> {
                        return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv1111111112);
                    obj2 = value$iv1111111112;
                }
                Modifier modifier$iv1111 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate1111.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource1111, false, 2, (Object) null), interactionSource1111, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv1111 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv1111 = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv1111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1111, verticalAlignment$iv1111, $composer2, 54);
                int compositeKeyHash$iv$iv1111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1111 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111);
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
                Composer $this$Layout_u24lambda_u240$iv$iv1111 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, measurePolicy$iv1111, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, localMap$iv$iv1111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, Integer.valueOf(compositeKeyHash$iv$iv1111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, materialized$iv$iv1111, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope1111 = RowScopeInstance.INSTANCE;
                if (enabled) {
                    j2 = accent;
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier1113 = modifier;
                float f1111112 = size;
                float f1111113 = iconSize;
                boolean z1112 = enabled;
                long j1113 = accent;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i10 = $dirty;
        i11 = User32.WS_CAPTION;
        $dirty = i10 | i11;
        if (($dirty & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 16) != 0) {
                size = Dp.constructor-impl(44.0f);
            }
            if ((i & 32) != 0) {
                iconSize = Dp.constructor-impl(24.0f);
            }
            if ((i & 64) != 0) {
                enabled = true;
            }
            if ((i & 128) != 0) {
                accent = Color.Companion.getWhite-0d7_KjU();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(886897347, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.ControlIconButton (DesktopScreenControls.kt:44)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv1111111113 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv1111111113);
                obj = value$iv1111111113;
            } else {
                obj = it$iv;
            }
            InteractionSource interactionSource1112 = (MutableInteractionSource) obj;
            hovered$delegate = HoverInteractionKt.collectIsHoveredAsState(interactionSource1112, $composer2, 6);
            if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                j = Color.Companion.getTransparent-0d7_KjU();
            } else {
                j = Color.Companion.getTransparent-0d7_KjU();
            }
            State background$delegate1112 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "controlBackground", (Function1) null, $composer2, 432, 8);
            if (ControlIconButton_0DZN8_U$lambda$1(hovered$delegate)) {
                f = 1.0f;
            } else {
                f = 1.0f;
            }
            scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "controlScale", (Function1) null, $composer2, 3072, 20);
            modifier2 = SizeKt.size-3ABfNKs(modifier, size);
            invalid$iv = $composer2.changed(scale$delegate);
            Object it$iv1113 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv1111111114 = (v1) -> {
                    return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv1111111114);
                obj2 = value$iv1111111114;
            } else {
                Object value$iv1111111115 = (v1) -> {
                    return ControlIconButton_0DZN8_U$lambda$4$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv1111111115);
                obj2 = value$iv1111111115;
            }
            Modifier modifier$iv1112 = ClickableKt.clickable-O2vRcR0$default(HoverableKt.hoverable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj2), RoundedCornerShapeKt.getCircleShape()), ((Color) background$delegate1112.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), interactionSource1112, false, 2, (Object) null), interactionSource1112, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv1112 = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical verticalAlignment$iv1112 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv1112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1112, verticalAlignment$iv1112, $composer2, 54);
            int compositeKeyHash$iv$iv1112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1112 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1112);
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
            Composer $this$Layout_u24lambda_u240$iv$iv1112 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, measurePolicy$iv1112, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, localMap$iv$iv1112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, Integer.valueOf(compositeKeyHash$iv$iv1112), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, materialized$iv$iv1112, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope1112 = RowScopeInstance.INSTANCE;
            if (enabled) {
                j2 = accent;
            } else {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            IconKt.Icon-ww6aTOc(icon, contentDescription, SizeKt.size-3ABfNKs(Modifier.Companion, iconSize), j2, $composer2, (14 & $dirty) | (112 & $dirty), 0);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier1114 = modifier;
            float f1111114 = size;
            float f1111115 = iconSize;
            boolean z1113 = enabled;
            long j1114 = accent;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return ControlIconButton_0DZN8_U$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }
}
