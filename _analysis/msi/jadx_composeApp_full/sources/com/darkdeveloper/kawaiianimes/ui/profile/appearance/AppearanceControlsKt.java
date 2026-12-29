package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.PhotoLibraryKt;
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
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImageKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppearanceControls.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControlsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002\u001aW\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012H\u0001b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010\u0013\u001aG\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0001b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010\u0019\u001aM\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0001b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010\u001c\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001f¨\u0006 ²\u0006\n\u0010!\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010!\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010!\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2 = {"Strong", "Landroidx/compose/ui/graphics/Color;", "J", "hexColor", "hex", "", "FrameCard", "", "control", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "focused", "", "avatar", "draft", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "modifier", "Landroidx/compose/ui/Modifier;", "onClick", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;ZLjava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ChipControl", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FooterButton", "busy", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "FRAME_PREVIEW", "Landroidx/compose/ui/unit/Dp;", "F", "KawaiiAnimesKMP:composeApp", "ring", "background"})
@SourceDebugExtension({"SMAP\nAppearanceControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppearanceControls.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControlsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,153:1\n1#2:154\n142#3:155\n142#3:156\n142#3:157\n142#3:164\n142#3:165\n142#3:234\n142#3:241\n142#3:242\n142#3:271\n142#3:272\n142#3:273\n142#3:278\n142#3:279\n142#3:286\n142#3:324\n1047#4,6:158\n1047#4,6:235\n1047#4,6:280\n87#5,6:166\n94#5:233\n81#6,6:172\n88#6,6:187\n81#6,6:203\n88#6,6:218\n96#6:228\n96#6:232\n81#6,6:249\n88#6,6:264\n96#6:276\n81#6,6:293\n88#6,6:308\n96#6:317\n402#7,9:178\n411#7:193\n402#7,9:209\n411#7:224\n412#7,2:226\n412#7,2:230\n402#7,9:255\n411#7:270\n412#7,2:274\n402#7,9:299\n411#7,3:314\n70#8:194\n68#8,8:195\n77#8:229\n82#9:225\n99#10,6:243\n106#10:277\n99#10,6:287\n106#10:318\n85#11:319\n85#11:320\n85#11:321\n85#11:322\n85#11:323\n*S KotlinDebug\n*F\n+ 1 AppearanceControls.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControlsKt\n*L\n58#1:155\n73#1:156\n74#1:157\n76#1:164\n78#1:165\n119#1:234\n121#1:241\n122#1:242\n125#1:271\n126#1:272\n128#1:273\n134#1:278\n142#1:279\n144#1:286\n152#1:324\n75#1:158,6\n120#1:235,6\n143#1:280,6\n69#1:166,6\n69#1:233\n69#1:172,6\n69#1:187,6\n80#1:203,6\n80#1:218,6\n80#1:228\n69#1:232\n114#1:249,6\n114#1:264,6\n114#1:276\n137#1:293,6\n137#1:308,6\n137#1:317\n69#1:178,9\n69#1:193\n80#1:209,9\n80#1:224\n80#1:226,2\n69#1:230,2\n114#1:255,9\n114#1:270\n114#1:274,2\n137#1:299,9\n137#1:314,3\n80#1:194\n80#1:195,8\n80#1:229\n84#1:225\n114#1:243,6\n114#1:277\n137#1:287,6\n137#1:318\n59#1:319\n60#1:320\n104#1:321\n105#1:322\n136#1:323\n*E\n"})
public final class AppearanceControlsKt {
    private static final long Strong = ColorKt.Color(4285349846L);
    private static final float FRAME_PREVIEW = Dp.constructor-impl(80.0f);

    private static final Unit FrameCard$lambda$4(AppearanceControl $control, boolean $focused, String $avatar, ProfileAppearance $draft, Modifier $modifier, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        FrameCard($control, $focused, $avatar, $draft, $modifier, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ChipControl$lambda$4(AppearanceControl $control, boolean $focused, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        ChipControl($control, $focused, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit FooterButton$lambda$3(AppearanceControl $control, boolean $focused, boolean $busy, Function0 $onClick, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        FooterButton($control, $focused, $busy, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Color hexColor(String hex) {
        if (hex == null) {
            return null;
        }
        String strRemovePrefix = StringsKt.removePrefix(hex, "#");
        if (strRemovePrefix == null) {
            return null;
        }
        String str = strRemovePrefix.length() == 6 ? strRemovePrefix : null;
        if (str == null) {
            return null;
        }
        Long longOrNull = StringsKt.toLongOrNull(str, 16);
        if (longOrNull == null) {
            return null;
        }
        long value = longOrNull.longValue();
        return Color.box-impl(ColorKt.Color(4278190080L | value));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0460  */
    /* JADX WARN: Code duplicated, block: B:103:0x0469  */
    /* JADX WARN: Code duplicated, block: B:109:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:113:0x050b  */
    /* JADX WARN: Code duplicated, block: B:116:0x051d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0531 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:51:0x0110  */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0140  */
    /* JADX WARN: Code duplicated, block: B:57:0x0144  */
    /* JADX WARN: Code duplicated, block: B:58:0x0158  */
    /* JADX WARN: Code duplicated, block: B:61:0x018e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0192  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x0208  */
    /* JADX WARN: Code duplicated, block: B:69:0x029a  */
    /* JADX WARN: Code duplicated, block: B:72:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:73:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:76:0x0323  */
    /* JADX WARN: Code duplicated, block: B:78:0x032f  */
    /* JADX WARN: Code duplicated, block: B:80:0x033d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0341  */
    /* JADX WARN: Code duplicated, block: B:83:0x0345  */
    /* JADX WARN: Code duplicated, block: B:84:0x034a  */
    /* JADX WARN: Code duplicated, block: B:87:0x034f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0358  */
    /* JADX WARN: Code duplicated, block: B:90:0x035e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0377  */
    /* JADX WARN: Code duplicated, block: B:95:0x038a  */
    /* JADX WARN: Code duplicated, block: B:98:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:99:0x0434  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1052186454, startOffset = 4239, endOffset = 6027)
    @Composable
    public static final void ChipControl(AppearanceControl control, boolean focused, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long j;
        long j2;
        float f;
        Object it$iv;
        Object obj;
        Function0 factory$iv$iv$iv;
        String swatch;
        Color color;
        Color color2;
        FontWeight medium;
        String strRemovePrefix;
        boolean z2;
        String str;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(control, "control");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(1052186454);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(control) : $composer2.changedInstance(control) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focused) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1052186454, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.ChipControl (AppearanceControls.kt:101)");
                }
                Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
                if (focused) {
                    j = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j = Color.Companion.getTransparent-0d7_KjU();
                }
                State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipRing", (Function1) null, $composer2, 432, 8);
                if (control.getSelected()) {
                    j2 = Strong;
                } else if (focused) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
                Modifier modifier2 = modifier;
                if (control.getEnabled()) {
                    f = 1.0f;
                } else {
                    f = 0.4f;
                }
                Modifier modifier3 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(AlphaKt.alpha(modifier2, f), shapeRoundedCornerShape), ((Color) background$delegate.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), ((Color) ring$delegate.getValue()).unbox-impl(), shapeRoundedCornerShape);
                boolean enabled = control.getEnabled();
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier3, (MutableInteractionSource) obj, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null), Dp.constructor-impl(14.0f), Dp.constructor-impl(8.0f));
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(7.0f));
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
                swatch = control.getSwatch();
                if (swatch != null) {
                    strRemovePrefix = StringsKt.removePrefix(swatch, "#");
                    if (strRemovePrefix == null) {
                        color = null;
                    } else {
                        if (strRemovePrefix.length() == 6) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            str = strRemovePrefix;
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            longOrNull = StringsKt.toLongOrNull(str, 16);
                            if (longOrNull != null) {
                                color = Color.box-impl(ColorKt.Color(4278190080L | longOrNull.longValue()));
                            } else {
                                color = null;
                            }
                        } else {
                            color = null;
                        }
                    }
                } else {
                    color = null;
                }
                color2 = color;
                if (color == null) {
                    $composer2.startReplaceGroup(-1611680117);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1611680116);
                    long it = color2.unbox-impl();
                    BoxKt.Box(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), RoundedCornerShapeKt.getCircleShape()), it, (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                if (control.getTarget() == AppearanceTarget.Photo) {
                    $composer2.startReplaceGroup(-1611503571);
                    IconKt.Icon-ww6aTOc(PhotoLibraryKt.getPhotoLibrary(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1611416120);
                    $composer2.endReplaceGroup();
                }
                String label = control.getLabel();
                long j3 = Color.Companion.getWhite-0d7_KjU();
                long sp = TextUnitKt.getSp(13);
                if (control.getSelected()) {
                    medium = FontWeight.Companion.getBold();
                } else {
                    medium = FontWeight.Companion.getMedium();
                }
                TextKt.Text-Nvy7gAk(label, (Modifier) null, j3, (TextAutoSize) null, sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 27648, 237482);
                if (control.getTarget() == AppearanceTarget.Animations || !control.getSelected()) {
                    $composer2.startReplaceGroup(-1611080824);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1611161548);
                    IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(15.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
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
                Modifier modifier4 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return ChipControl$lambda$4(r1, r2, r3, r4, r5, r6, v6, v7);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if (($dirty & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1052186454, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.ChipControl (AppearanceControls.kt:101)");
            }
            Shape shapeRoundedCornerShape2 = RoundedCornerShapeKt.RoundedCornerShape(50);
            if (focused) {
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                j = Color.Companion.getTransparent-0d7_KjU();
            }
            State ring$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipRing", (Function1) null, $composer2, 432, 8);
            if (control.getSelected()) {
                j2 = Strong;
            } else if (focused) {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State background$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(j2, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "chipBackground", (Function1) null, $composer2, 432, 8);
            Modifier modifier5 = modifier;
            if (control.getEnabled()) {
                f = 1.0f;
            } else {
                f = 0.4f;
            }
            Modifier modifier6 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(AlphaKt.alpha(modifier5, f), shapeRoundedCornerShape2), ((Color) background$delegate2.getValue()).unbox-impl(), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), ((Color) ring$delegate2.getValue()).unbox-impl(), shapeRoundedCornerShape2);
            boolean enabled2 = control.getEnabled();
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-O2vRcR0$default(modifier6, (MutableInteractionSource) obj, (Indication) null, enabled2, (String) null, (Role) null, function0, 24, (Object) null), Dp.constructor-impl(14.0f), Dp.constructor-impl(8.0f));
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(7.0f));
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
            swatch = control.getSwatch();
            if (swatch != null) {
                strRemovePrefix = StringsKt.removePrefix(swatch, "#");
                if (strRemovePrefix == null) {
                    color = null;
                } else {
                    if (strRemovePrefix.length() == 6) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        str = strRemovePrefix;
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        longOrNull = StringsKt.toLongOrNull(str, 16);
                        if (longOrNull != null) {
                            color = Color.box-impl(ColorKt.Color(4278190080L | longOrNull.longValue()));
                        } else {
                            color = null;
                        }
                    } else {
                        color = null;
                    }
                }
            } else {
                color = null;
            }
            color2 = color;
            if (color == null) {
                $composer2.startReplaceGroup(-1611680117);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1611680116);
                long it2 = color2.unbox-impl();
                BoxKt.Box(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), RoundedCornerShapeKt.getCircleShape()), it2, (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                $composer2.endReplaceGroup();
            }
            if (control.getTarget() == AppearanceTarget.Photo) {
                $composer2.startReplaceGroup(-1611503571);
                IconKt.Icon-ww6aTOc(PhotoLibraryKt.getPhotoLibrary(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1611416120);
                $composer2.endReplaceGroup();
            }
            String label2 = control.getLabel();
            long j4 = Color.Companion.getWhite-0d7_KjU();
            long sp2 = TextUnitKt.getSp(13);
            if (control.getSelected()) {
                medium = FontWeight.Companion.getBold();
            } else {
                medium = FontWeight.Companion.getMedium();
            }
            TextKt.Text-Nvy7gAk(label2, (Modifier) null, j4, (TextAutoSize) null, sp2, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 24960, 27648, 237482);
            if (control.getTarget() == AppearanceTarget.Animations) {
                $composer2.startReplaceGroup(-1611080824);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1611080824);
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
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return ChipControl$lambda$4(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1871991888, startOffset = 2168, endOffset = 4216)
    @Composable
    public static final void FrameCard(AppearanceControl control, boolean focused, String avatar, ProfileAppearance draft, Modifier modifier, Function0<Unit> function0, Composer $composer, int $changed) {
        long j;
        long jM961getViolet0d7_KjU;
        Object obj;
        Intrinsics.checkNotNullParameter(control, "control");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(-1871991888);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(control) : $composer2.changedInstance(control) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focused) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(avatar) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(draft) : $composer2.changedInstance(draft) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(modifier) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        if ($composer2.shouldExecute(($dirty & 74899) != 74898, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1871991888, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.FrameCard (AppearanceControls.kt:56)");
            }
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f));
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU(), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "frameRing", (Function1) null, $composer2, 432, 8);
            if (control.getSelected()) {
                DesktopColors desktopColors = DesktopColors.INSTANCE;
                j = Color.copy-wmQWz5c$default(DesktopColors.m961getViolet0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j = focused ? Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.05f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(j, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "frameBackground", (Function1) null, $composer2, 432, 8);
            Modifier modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, shape), ((Color) background$delegate.getValue()).unbox-impl(), (Shape) null, 2, (Object) null);
            float f = control.getSelected() ? Dp.constructor-impl(2.0f) : Dp.constructor-impl(1.0f);
            if (focused) {
                jM961getViolet0d7_KjU = Color.Companion.getWhite-0d7_KjU();
            } else if (control.getSelected()) {
                DesktopColors desktopColors2 = DesktopColors.INSTANCE;
                jM961getViolet0d7_KjU = DesktopColors.m961getViolet0d7_KjU();
            } else {
                jM961getViolet0d7_KjU = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            Modifier modifier3 = BorderKt.border-xT4_qwU(BorderKt.border-xT4_qwU(modifier2, f, jM961getViolet0d7_KjU, shape), Dp.constructor-impl(0.0f), ((Color) ring$delegate.getValue()).unbox-impl(), shape);
            boolean enabled = control.getEnabled();
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-O2vRcR0$default(modifier3, (MutableInteractionSource) obj, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null), Dp.constructor-impl(6.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Modifier modifier$iv2 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), FRAME_PREVIEW);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            float arg0$iv = FRAME_PREVIEW;
            float other$iv = Intrinsics.areEqual(control.getId(), "none") ? 0.55f : 1.0f;
            PremiumProfileImageKt.m1032PremiumProfileImageosbwsH8(avatar, true, Dp.constructor-impl((arg0$iv * other$iv) + 0.0f), null, ProfileAppearance.copy$default$42ed7c4f(draft, control.getId(), null, null, null, false, 14), false, $composer2, 48 | (14 & ($dirty >> 6)) | (ProfileAppearance.$stable << 12), 40);
            $composer2.endNode();
            String label = control.getLabel();
            long j2 = Color.Companion.getWhite-0d7_KjU();
            long sp = TextUnitKt.getSp(11);
            TextKt.Text-Nvy7gAk(label, (Modifier) null, j2, (TextAutoSize) null, sp, (FontStyle) null, control.getSelected() ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 2, (Function1) null, (TextStyle) null, $composer2, 24960, 221568, 207786);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return FrameCard$lambda$4(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1987013642, startOffset = 6050, endOffset = 7093)
    @Composable
    public static final void FooterButton(AppearanceControl control, boolean focused, boolean busy, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(control, "control");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer $composer2 = $composer.startRestartGroup(1987013642);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(control) : $composer2.changedInstance(control) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focused) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(busy) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(modifier) ? 16384 : 8192;
        }
        if ($composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1987013642, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.appearance.FooterButton (AppearanceControls.kt:132)");
            }
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f));
            boolean primary = control.getTarget() == AppearanceTarget.Save;
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU(), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "footerRing", (Function1) null, $composer2, 432, 8);
            Modifier modifier2 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(AlphaKt.alpha(modifier, control.getEnabled() ? 1.0f : 0.4f), shape), primary ? Strong : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), ((Color) ring$delegate.getValue()).unbox-impl(), shape);
            boolean enabled = control.getEnabled();
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj, (Indication) null, enabled, (String) null, (Role) null, function0, 24, (Object) null), 0.0f, Dp.constructor-impl(13.0f), 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
            TextKt.Text-Nvy7gAk((primary && busy) ? "Guardando…" : control.getLabel(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return FooterButton$lambda$3(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }
}
