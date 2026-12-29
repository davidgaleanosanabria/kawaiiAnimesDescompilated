/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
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
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.CheckKt
 *  androidx.compose.material.icons.filled.PhotoLibraryKt
 *  androidx.compose.material3.IconKt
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
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.AlphaKt
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.profile.appearance;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopColors;
import com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImageKt;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceControl;
import com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceTarget;
import java.lang.invoke.LambdaMetafactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002\u001aW\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012H\u0001b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u0002\u0010\u0013\u001aG\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0001b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u0002\u0010\u0019\u001aM\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0001b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u0002\u0010\u001c\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u001d\u001a\u00020\u001eX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u001f\u00a8\u0006 \u00b2\u0006\n\u0010!\u001a\u00020\u0001X\u008a\u0084\u0002\u00b2\u0006\n\u0010\"\u001a\u00020\u0001X\u008a\u0084\u0002\u00b2\u0006\n\u0010!\u001a\u00020\u0001X\u008a\u0084\u0002\u00b2\u0006\n\u0010\"\u001a\u00020\u0001X\u008a\u0084\u0002\u00b2\u0006\n\u0010!\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2={"Strong", "Landroidx/compose/ui/graphics/Color;", "J", "hexColor", "hex", "", "FrameCard", "", "control", "Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;", "focused", "", "avatar", "draft", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "modifier", "Landroidx/compose/ui/Modifier;", "onClick", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;ZLjava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ChipControl", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FooterButton", "busy", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControl;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "FRAME_PREVIEW", "Landroidx/compose/ui/unit/Dp;", "F", "KawaiiAnimesKMP:composeApp", "ring", "background"})
@SourceDebugExtension(value={"SMAP\nAppearanceControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppearanceControls.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControlsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,153:1\n1#2:154\n142#3:155\n142#3:156\n142#3:157\n142#3:164\n142#3:165\n142#3:234\n142#3:241\n142#3:242\n142#3:271\n142#3:272\n142#3:273\n142#3:278\n142#3:279\n142#3:286\n142#3:324\n1047#4,6:158\n1047#4,6:235\n1047#4,6:280\n87#5,6:166\n94#5:233\n81#6,6:172\n88#6,6:187\n81#6,6:203\n88#6,6:218\n96#6:228\n96#6:232\n81#6,6:249\n88#6,6:264\n96#6:276\n81#6,6:293\n88#6,6:308\n96#6:317\n402#7,9:178\n411#7:193\n402#7,9:209\n411#7:224\n412#7,2:226\n412#7,2:230\n402#7,9:255\n411#7:270\n412#7,2:274\n402#7,9:299\n411#7,3:314\n70#8:194\n68#8,8:195\n77#8:229\n82#9:225\n99#10,6:243\n106#10:277\n99#10,6:287\n106#10:318\n85#11:319\n85#11:320\n85#11:321\n85#11:322\n85#11:323\n*S KotlinDebug\n*F\n+ 1 AppearanceControls.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/appearance/AppearanceControlsKt\n*L\n58#1:155\n73#1:156\n74#1:157\n76#1:164\n78#1:165\n119#1:234\n121#1:241\n122#1:242\n125#1:271\n126#1:272\n128#1:273\n134#1:278\n142#1:279\n144#1:286\n152#1:324\n75#1:158,6\n120#1:235,6\n143#1:280,6\n69#1:166,6\n69#1:233\n69#1:172,6\n69#1:187,6\n80#1:203,6\n80#1:218,6\n80#1:228\n69#1:232\n114#1:249,6\n114#1:264,6\n114#1:276\n137#1:293,6\n137#1:308,6\n137#1:317\n69#1:178,9\n69#1:193\n80#1:209,9\n80#1:224\n80#1:226,2\n69#1:230,2\n114#1:255,9\n114#1:270\n114#1:274,2\n137#1:299,9\n137#1:314,3\n80#1:194\n80#1:195,8\n80#1:229\n84#1:225\n114#1:243,6\n114#1:277\n137#1:287,6\n137#1:318\n59#1:319\n60#1:320\n104#1:321\n105#1:322\n136#1:323\n*E\n"})
public final class AppearanceControlsKt {
    private static final long Strong = ColorKt.Color((long)4285349846L);
    private static final float FRAME_PREVIEW = Dp.constructor-impl((float)80.0f);

    /*
     * WARNING - void declaration
     */
    private static final Color hexColor(String hex) {
        void var1_2;
        Object object;
        block3: {
            block2: {
                object = hex;
                if (object == null || (object = StringsKt.removePrefix((String)object, (CharSequence)"#")) == null) break block2;
                String string2 = object;
                String string3 = object;
                if ((object = ((String)object).length() == 6 ? string2 : null) != null && (object = StringsKt.toLongOrNull((String)object, (int)16)) != null) break block3;
            }
            return null;
        }
        long value = (Long)object;
        return Color.box-impl((long)ColorKt.Color((long)(0xFF000000L | var1_2)));
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1871991888, startOffset=2168, endOffset=4216)
    public static final void FrameCard(AppearanceControl control, boolean focused, String avatar, ProfileAppearance draft, Modifier modifier, Function0<Unit> onClick, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)control, (String)"control");
        Intrinsics.checkNotNullParameter((Object)draft, (String)"draft");
        Intrinsics.checkNotNullParameter((Object)modifier, (String)"modifier");
        Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
        $composer = $composer.startRestartGroup(-1871991888);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)control) : $composer.changedInstance((Object)control)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed((Object)avatar) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= (($changed & 0x1000) == 0 ? $composer.changed((Object)draft) : $composer.changedInstance((Object)draft)) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed((Object)modifier) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void $composer2;
            void arg0$iv;
            void modifier$iv$iv;
            MeasurePolicy modifier$iv;
            void contentAlignment$iv;
            void $composer3;
            Modifier measurePolicy$iv$iv;
            void modifier$iv$iv2;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            MutableInteractionSource mutableInteractionSource;
            MutableInteractionSource mutableInteractionSource2;
            MutableInteractionSource value$iv;
            State background$delegate322;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1871991888, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.appearance.FrameCard (AppearanceControls.kt:56)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f));
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"frameRing", null, (Composer)$composer, (int)432, (int)8);
            State state2 = background$delegate322 = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(control.getSelected() ? Color.copy-wmQWz5c$default((long)DesktopColors.INSTANCE.getViolet-0d7_KjU(), (float)0.22f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : (focused ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.12f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.05f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"frameBackground", null, (Composer)$composer, (int)432, (int)8);
            background$delegate322 = state2;
            background$delegate322 = state2;
            State state3 = ring$delegate;
            background$delegate322 = state3;
            background$delegate322 = state3;
            ring$delegate = BorderKt.border-xT4_qwU((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)modifier, (Shape)((Shape)shape)), (long)((Color)state2.getValue()).unbox-impl(), null, (int)2, null), (float)(control.getSelected() ? Dp.constructor-impl((float)2.0f) : Dp.constructor-impl((float)1.0f)), (long)(focused ? Color.Companion.getWhite-0d7_KjU() : (control.getSelected() ? DesktopColors.INSTANCE.getViolet-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))), (Shape)((Shape)shape)), (float)Dp.constructor-impl((float)0.0f), (long)((Color)state3.getValue()).unbox-impl(), (Shape)((Shape)shape));
            boolean background$delegate322 = control.getEnabled();
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                mutableInteractionSource2 = value$iv;
            } else {
                mutableInteractionSource2 = value$iv;
            }
            value$iv = mutableInteractionSource = (MutableInteractionSource)mutableInteractionSource2;
            value$iv = PaddingKt.padding-3ABfNKs((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)ring$delegate, (MutableInteractionSource)value$iv, null, (boolean)background$delegate322, null, null, onClick, (int)24, null), (float)Dp.constructor-impl((float)6.0f));
            ring$delegate = Alignment.Companion.getCenterHorizontally();
            Arrangement.HorizontalOrVertical background$delegate322 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
            mutableInteractionSource = (Arrangement.Vertical)background$delegate322;
            $this$cache$iv = ring$delegate;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv = SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)FRAME_PREVIEW);
            Alignment compositeKeyHash$iv$iv22 = Alignment.Companion.getCenter();
            void $composer$iv3 = $composer3;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            $this$Layout_u24lambda_u240$iv$iv = modifier$iv;
            modifier$iv = measurePolicy$iv2;
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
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
            void $composer$iv4 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            float compositeKeyHash$iv$iv32 = FRAME_PREVIEW;
            float other$iv = Intrinsics.areEqual((Object)control.getId(), (Object)"none") ? 0.55f : 1.0f;
            PremiumProfileImageKt.PremiumProfileImage-osbwsH8(avatar, true, Dp.constructor-impl((float)(arg0$iv * other$iv + 0.0f)), null, ProfileAppearance.copy$default$42ed7c4f(draft, control.getId(), null, null, null, false, 14), false, (Composer)$composer2, 0x30 | 0xE & $dirty >> 6 | ProfileAppearance.$stable << 12, 40);
            $composer$iv$iv$iv2.endNode();
            String string2 = control.getLabel();
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)11);
            FontWeight fontWeight = control.getSelected() ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium();
            int n = TextAlign.Companion.getCenter-e0LSkKk();
            int n2 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)string2, null, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)n), (long)0L, (int)n2, (boolean)false, (int)2, (int)2, null, null, (Composer)$composer3, (int)24960, (int)221568, (int)207786);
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
            AppearanceControl appearanceControl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppearanceControlsKt.FrameCard$lambda$4(appearanceControl, (boolean)var1_1, (String)var2_2, (ProfileAppearance)var3_3, modifier, onClick, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1052186454, startOffset=4239, endOffset=6027)
    public static final void ChipControl(AppearanceControl control, boolean focused, Function0<Unit> onClick, Modifier modifier, Composer $composer, int $changed, int var6_6) {
        block28: {
            block27: {
                block26: {
                    block25: {
                        block24: {
                            Intrinsics.checkNotNullParameter((Object)control, (String)"control");
                            Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                            $composer = $composer.startRestartGroup(1052186454);
                            $dirty = $changed;
                            if (($changed & 6) == 0) {
                                $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)control) : $composer.changedInstance((Object)control)) != false ? 4 : 2;
                            }
                            if (($changed & 48) == 0) {
                                $dirty |= $composer.changed(focused) != false ? 32 : 16;
                            }
                            if (($changed & 384) == 0) {
                                $dirty |= $composer.changedInstance(onClick) != false ? 256 : 128;
                            }
                            if ((var6_6 & 8) == 0) break block24;
                            v0 = $dirty;
                            v1 = 3072;
                            break block25;
                        }
                        if (($changed & 3072) != 0) break block26;
                        v0 = $dirty;
                        v1 = $composer.changed((Object)modifier) != false ? 2048 : 1024;
                    }
                    $dirty = v0 | v1;
                }
                if (!$composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) break block27;
                if ((var6_6 & 8) != 0) {
                    modifier = (Modifier)Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1052186454, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.appearance.ChipControl (AppearanceControls.kt:101)");
                }
                shape = RoundedCornerShapeKt.RoundedCornerShape((int)50);
                ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused != false ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"chipRing", null, (Composer)$composer, (int)432, (int)8);
                background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(control.getSelected() != false ? AppearanceControlsKt.Strong : (focused != false ? Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"chipBackground", null, (Composer)$composer, (int)432, (int)8);
                v2 = background$delegate;
                background$delegate = v2;
                var38_16 = v2;
                var38_16 = background$delegate = ring$delegate;
                shape = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)AlphaKt.alpha((Modifier)modifier, (float)(control.getEnabled() != false ? 1.0f : 0.4f)), (Shape)((Shape)shape)), (long)((Color)v2.getValue()).unbox-impl(), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)((Color)background$delegate.getValue()).unbox-impl(), (Shape)((Shape)shape));
                ring$delegate = control.getEnabled();
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = InteractionSourceKt.MutableInteractionSource();
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v3 = value$iv;
                } else {
                    v3 = it$iv;
                }
                value$iv = (MutableInteractionSource)v3;
                $this$cache$iv = value$iv;
                shape = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)shape, (MutableInteractionSource)$this$cache$iv, null, (boolean)ring$delegate, null, null, onClick, (int)24, null), (float)Dp.constructor-impl((float)14.0f), (float)Dp.constructor-impl((float)8.0f));
                ring$delegate = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)7.0f));
                $this$cache$iv = Alignment.Companion.getCenterVertically();
                $composer$iv = $composer;
                measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
                it$iv = modifier$iv;
                modifier$iv = measurePolicy$iv;
                $composer$iv$iv = $composer$iv;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                var12_20 = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv;
                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv.startReusableNode();
                if ($composer$iv$iv$iv.getInserting()) {
                    $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv = $composer$iv$iv$iv;
                (RowScope)RowScopeInstance.INSTANCE;
                var9_15 = control.getSwatch();
                v4 = var9_15;
                if (var9_15 == null || (v4 = StringsKt.removePrefix((String)v4, (CharSequence)"#")) == null) ** GOTO lbl-1000
                var8_13 = v4;
                var9_15 = v4;
                if ((v4 = v4.length() == 6 != false ? var8_13 : null) == null || (v4 = StringsKt.toLongOrNull((String)v4, (int)16)) == null) lbl-1000:
                // 2 sources

                {
                    v5 = null;
                } else {
                    var38_17 = v4.longValue();
                    v5 = var8_14 /* !! */  = Color.box-impl((long)ColorKt.Color((long)(0xFF000000L | var38_17)));
                }
                if (v5 == null) {
                    $composer.startReplaceGroup(-1611680117);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1611680116);
                    it = var8_14 /* !! */ .unbox-impl();
                    BoxKt.Box((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)14.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)it, null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.4f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (Composer)$composer, (int)0);
                    $composer.endReplaceGroup();
                }
                if (control.getTarget() == AppearanceTarget.Photo) {
                    $composer.startReplaceGroup(-1611503571);
                    var8_14 /* !! */  = PhotoLibraryKt.getPhotoLibrary((Icons.Filled)Icons.INSTANCE.getDefault());
                    var32_22 = Color.Companion.getWhite-0d7_KjU();
                    var9_15 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f));
                    IconKt.Icon-ww6aTOc((ImageVector)var8_14 /* !! */ , null, (Modifier)var9_15, (long)var32_22, (Composer)$composer, (int)3504, (int)0);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1611416120);
                    $composer.endReplaceGroup();
                }
                var8_14 /* !! */  = control.getLabel();
                var32_22 = Color.Companion.getWhite-0d7_KjU();
                var35_23 = TextUnitKt.getSp((int)13);
                var9_15 = control.getSelected() != false ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium();
                TextKt.Text-Nvy7gAk((String)var8_14 /* !! */ , null, (long)var32_22, null, (long)var35_23, null, (FontWeight)var9_15, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer, (int)24960, (int)27648, (int)237482);
                if (control.getTarget() == AppearanceTarget.Animations && control.getSelected()) {
                    $composer.startReplaceGroup(-1611161548);
                    var8_14 /* !! */  = CheckKt.getCheck((Icons.Filled)Icons.INSTANCE.getDefault());
                    var32_22 = Color.Companion.getWhite-0d7_KjU();
                    var9_15 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)15.0f));
                    IconKt.Icon-ww6aTOc((ImageVector)var8_14 /* !! */ , null, (Modifier)var9_15, (long)var32_22, (Composer)$composer, (int)3504, (int)0);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1611080824);
                    $composer.endReplaceGroup();
                }
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block28;
            }
            $composer.skipToGroupEnd();
        }
        v6 = $composer.endRestartGroup();
        if (v6 != null) {
            v6.updateScope((Function2)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, ChipControl$lambda$4(com.darkdeveloper.kawaiianimes.ui.profile.appearance.AppearanceControl boolean kotlin.jvm.functions.Function0 androidx.compose.ui.Modifier int int androidx.compose.runtime.Composer int ), (Landroidx/compose/runtime/Composer;Ljava/lang/Integer;)Lkotlin/Unit;)((AppearanceControl)var0, (boolean)var1_1, (Function0)var2_2, (Modifier)var3_3, (int)$changed, (int)var6_6));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1987013642, startOffset=6050, endOffset=7093)
    public static final void FooterButton(AppearanceControl control, boolean focused, boolean busy, Function0<Unit> onClick, Modifier modifier, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)control, (String)"control");
        Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
        Intrinsics.checkNotNullParameter((Object)modifier, (String)"modifier");
        $composer = $composer.startRestartGroup(1987013642);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)control) : $composer.changedInstance((Object)control)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(busy) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed((Object)modifier) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            MeasurePolicy modifier$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1987013642, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.appearance.FooterButton (AppearanceControls.kt:132)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f));
            boolean primary = control.getTarget() == AppearanceTarget.Save;
            State ring$delegate322 = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"footerRing", null, (Composer)$composer, (int)432, (int)8);
            State state2 = ring$delegate322;
            ring$delegate322 = state2;
            ring$delegate322 = state2;
            shape = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)AlphaKt.alpha((Modifier)modifier, (float)(control.getEnabled() ? 1.0f : 0.4f)), (Shape)((Shape)shape)), (long)(primary ? Strong : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)((Color)state2.getValue()).unbox-impl(), (Shape)((Shape)shape));
            boolean ring$delegate322 = control.getEnabled();
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            value$iv = (MutableInteractionSource)object;
            $this$cache$iv = value$iv;
            shape = PaddingKt.padding-VpY3zN4$default((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)shape, (MutableInteractionSource)$this$cache$iv, null, (boolean)ring$delegate322, null, null, onClick, (int)24, null), (float)0.0f, (float)Dp.constructor-impl((float)13.0f), (int)1, null);
            Arrangement.Horizontal ring$delegate322 = (Arrangement.Horizontal)Arrangement.INSTANCE.getCenter();
            $this$cache$iv = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            it$iv = modifier$iv;
            modifier$iv = measurePolicy$iv;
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
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)(primary && busy ? "Guardando\u2026" : control.getLabel()), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262058);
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
            AppearanceControl appearanceControl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> AppearanceControlsKt.FooterButton$lambda$3(appearanceControl, (boolean)var1_1, (boolean)var2_2, (Function0)var3_3, modifier, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final long FrameCard$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long FrameCard$lambda$1(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long ChipControl$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long ChipControl$lambda$1(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long FooterButton$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FrameCard$lambda$4(AppearanceControl $control, boolean $focused, String $avatar, ProfileAppearance $draft, Modifier $modifier, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AppearanceControlsKt.FrameCard($control, (boolean)var1_1, (String)var2_2, (ProfileAppearance)var3_3, $modifier, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ChipControl$lambda$4(AppearanceControl $control, boolean $focused, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AppearanceControlsKt.ChipControl($control, (boolean)var1_1, (Function0<Unit>)var2_2, (Modifier)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FooterButton$lambda$3(AppearanceControl $control, boolean $focused, boolean $busy, Function0 $onClick, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        AppearanceControlsKt.FooterButton($control, (boolean)var1_1, (boolean)var2_2, (Function0<Unit>)var3_3, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }
}

