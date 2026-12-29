/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.animation.core.Easing
 *  androidx.compose.animation.core.EasingKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.HoverableKt
 *  androidx.compose.foundation.interaction.HoverInteractionKt
 *  androidx.compose.foundation.interaction.InteractionSource
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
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
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.draw.DrawModifierKt
 *  androidx.compose.ui.draw.ShadowKt
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.genres;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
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
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aU\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\r\u001a\u0014\u0010\u0012\u001a\u00020\u0003*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007H\u0002\u001a\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0018X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a\u00b2\u0006\n\u0010\u001b\u001a\u00020\u0007X\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002\u00b2\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u0084\u0002\u00b2\u0006\n\u0010 \u001a\u00020\u001dX\u008a\u0084\u0002"}, d2={"TileShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "GenreTile", "", "entry", "Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;", "focused", "", "onFocus", "Lkotlin/Function0;", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/genres/GenreEntry;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "decoration", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "lifted", "countLabel", "", "count", "", "TILE_MS", "KawaiiAnimesKMP:composeApp", "hovered", "scale", "", "ring", "Landroidx/compose/ui/graphics/Color;", "glow"})
@SourceDebugExtension(value={"SMAP\nGenreTile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenreTile.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreTileKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,149:1\n1047#2,6:150\n1047#2,6:156\n1047#2,6:163\n1047#2,6:170\n154#3:162\n142#3:169\n142#3:208\n142#3:240\n142#3:245\n142#3:246\n142#3:315\n70#4:176\n67#4,9:177\n70#4:247\n67#4,9:248\n77#4:282\n77#4:286\n81#5,6:186\n88#5,6:201\n81#5,6:218\n88#5,6:233\n96#5:243\n81#5,6:257\n88#5,6:272\n96#5:281\n96#5:285\n402#6,9:192\n411#6:207\n402#6,9:224\n411#6:239\n412#6,2:241\n402#6,9:263\n411#6,3:278\n412#6,2:283\n87#7:209\n85#7,8:210\n94#7:244\n61#8:287\n57#8:290\n61#8:293\n61#8:299\n57#8:302\n61#8:305\n70#9:288\n60#9:291\n70#9:294\n53#9,3:296\n70#9:300\n60#9:303\n70#9:306\n53#9,3:308\n23#10:289\n23#10:292\n23#10:301\n23#10:304\n30#11:295\n30#11:307\n85#12:311\n85#12:312\n85#12:313\n85#12:314\n*S KotlinDebug\n*F\n+ 1 GenreTile.kt\ncom/darkdeveloper/kawaiianimes/ui/genres/GenreTileKt\n*L\n51#1:150,6\n73#1:156,6\n86#1:163,6\n89#1:170,6\n79#1:162\n87#1:169\n95#1:208\n106#1:240\n118#1:245\n120#1:246\n40#1:315\n71#1:176\n71#1:177,9\n115#1:247\n115#1:248,9\n115#1:282\n71#1:286\n71#1:186,6\n71#1:201,6\n94#1:218,6\n94#1:233,6\n94#1:243\n115#1:257,6\n115#1:272,6\n115#1:281\n71#1:285\n71#1:192,9\n71#1:207\n94#1:224,9\n94#1:239\n94#1:241,2\n115#1:263,9\n115#1:278,3\n71#1:283,2\n94#1:209\n94#1:210,8\n94#1:244\n132#1:287\n133#1:290\n133#1:293\n137#1:299\n138#1:302\n138#1:305\n132#1:288\n133#1:291\n133#1:294\n133#1:296,3\n137#1:300\n138#1:303\n138#1:306\n138#1:308,3\n132#1:289\n133#1:292\n137#1:301\n138#1:304\n133#1:295\n138#1:307\n52#1:311\n54#1:312\n59#1:313\n64#1:314\n*E\n"})
public final class GenreTileKt {
    private static final RoundedCornerShape TileShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)20.0f));
    private static final int TILE_MS = 200;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1560001448, startOffset=1830, endOffset=4732)
    public static final void GenreTile(GenreEntry entry, boolean focused, Function0<Unit> onFocus, Function0<Unit> onClick, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty2;
        block35: {
            int n2;
            int n3;
            block34: {
                block33: {
                    Intrinsics.checkNotNullParameter((Object)entry, (String)"entry");
                    Intrinsics.checkNotNullParameter(onFocus, (String)"onFocus");
                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                    $composer = $composer.startRestartGroup(1560001448);
                    $dirty2 = $changed;
                    if (($changed & 6) == 0) {
                        $dirty2 |= (($changed & 8) == 0 ? $composer.changed((Object)entry) : $composer.changedInstance((Object)entry)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty2 |= $composer.changed(focused) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty2 |= $composer.changedInstance(onFocus) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty2 |= $composer.changedInstance(onClick) ? 2048 : 1024;
                    }
                    if ((n & 0x10) == 0) break block33;
                    n3 = $dirty2;
                    n2 = 24576;
                    break block34;
                }
                if (($changed & 0x6000) != 0) break block35;
                n3 = $dirty2;
                n2 = $composer.changed((Object)modifier) ? 16384 : 8192;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x2493) != 9362, $dirty2 & 1)) {
            Modifier $composer2;
            FontWeight measurePolicy$iv$iv;
            void factory$iv$iv$iv;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            Object object;
            Object object2;
            Object object3;
            Composer $this$cache$iv;
            boolean lifted;
            MutableInteractionSource mutableInteractionSource;
            Object object4;
            MutableInteractionSource value$iv;
            if ((n & 0x10) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1560001448, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.genres.GenreTile (GenreTile.kt:48)");
            }
            Genre genre = entry.getGenre();
            Composer $this$cache$iv2 = $composer;
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            MutableInteractionSource source = mutableInteractionSource = (MutableInteractionSource)object4;
            State hovered$delegate = HoverInteractionKt.collectIsHoveredAsState((InteractionSource)((InteractionSource)mutableInteractionSource), (Composer)$composer, (int)6);
            boolean bl = lifted = focused || GenreTileKt.GenreTile$lambda$1((State<Boolean>)hovered$delegate);
            State scale$delegate = AnimateAsStateKt.animateFloatAsState((float)(focused ? 1.05f : (GenreTileKt.GenreTile$lambda$1((State<Boolean>)hovered$delegate) ? 1.03f : 1.0f)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)200, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"tileScale", null, (Composer)$composer, (int)3072, (int)20);
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(GenreTileKt.GenreTile$lambda$1((State<Boolean>)hovered$delegate) ? 0.35f : 0.1f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)200, (int)0, null, (int)6, null)), (String)"tileRing", null, (Composer)$composer, (int)432, (int)8);
            State glow$delegate = AnimateAsStateKt.animateFloatAsState((float)(focused ? 1.0f : 0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)200, (int)0, null, (int)6, null)), (float)0.0f, (String)"tileGlow", null, (Composer)$composer, (int)3120, (int)20);
            float emptyDim = entry.getCount() == 0 ? 0.55f : 1.0f;
            Modifier modifier2 = modifier;
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed((Object)scale$delegate) | $composer.changed(emptyDim);
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv = modifier2;
                value$iv = arg_0 -> GenreTileKt.GenreTile$lambda$5$0(emptyDim, scale$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv2;
            }
            Function1 function1 = (Function1)object3;
            value$iv = function1;
            State state2 = glow$delegate;
            value$iv = state2;
            value$iv = state2;
            float value$iv32 = 22.0f * ((Number)state2.getValue()).floatValue();
            Function1 function12 = new Color[2];
            Function1 value$iv32 = function12;
            function12[0] = Color.box-impl((long)genre.getColorStart-0d7_KjU());
            value$iv32[1] = Color.box-impl((long)genre.getColorEnd-0d7_KjU());
            Modifier modifier3 = BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)ShadowKt.shadow-s4CzXII$default((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier2, (Function1)function1), (float)Dp.constructor-impl((float)(value$iv32 + 0.0f)), (Shape)((Shape)TileShape), (boolean)false, (long)genre.getColorEnd-0d7_KjU(), (long)genre.getColorEnd-0d7_KjU(), (int)4, null), (Shape)((Shape)TileShape)), (Brush)Brush.Companion.linearGradient-mHitzGk$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])value$iv32), (long)0L, (long)0L, (int)0, (int)14, null), null, (float)0.0f, (int)6, null);
            $this$cache$iv = $composer;
            invalid$iv = $composer.changed(lifted);
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                modifier3 = invalid$iv = modifier3;
                value$iv32 = arg_0 -> GenreTileKt.GenreTile$lambda$6$0(lifted, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv32);
                object2 = value$iv32;
            } else {
                object2 = it$iv2;
            }
            value$iv32 = (Function1)object2;
            Modifier modifier4 = DrawModifierKt.drawBehind((Modifier)modifier3, (Function1)value$iv32);
            State state3 = ring$delegate;
            value$iv32 = state3;
            value$iv32 = state3;
            Modifier modifier5 = HoverableKt.hoverable$default((Modifier)BorderKt.border-xT4_qwU((Modifier)modifier4, (float)(focused ? Dp.constructor-impl((float)3.0f) : Dp.constructor-impl((float)1.0f)), (long)((Color)state3.getValue()).unbox-impl(), (Shape)((Shape)TileShape)), (MutableInteractionSource)source, (boolean)false, (int)2, null);
            MutableInteractionSource mutableInteractionSource2 = source;
            Object v15 = null;
            boolean bl2 = false;
            Object v17 = null;
            Object v18 = null;
            $this$cache$iv = $composer;
            invalid$iv2 = ($dirty2 & 0x380) == 256 | ($dirty2 & 0x1C00) == 2048;
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                MutableInteractionSource $dirty2 = mutableInteractionSource2;
                Modifier invalid$iv2 = modifier5;
                source = () -> GenreTileKt.GenreTile$lambda$7$0(onFocus, onClick);
                modifier5 = invalid$iv2;
                mutableInteractionSource2 = $dirty2;
                v15 = null;
                bl2 = false;
                v17 = null;
                v18 = null;
                value$iv32 = source;
                $this$cache$iv.updateRememberedValue((Object)value$iv32);
                object = value$iv32;
            } else {
                object = it$iv2;
            }
            value$iv32 = (Function0)object;
            value$iv32 = ClickableKt.clickable-O2vRcR0$default((Modifier)modifier5, (MutableInteractionSource)mutableInteractionSource2, v15, (boolean)bl2, v17, v18, (Function0)value$iv32, (int)28, null);
            Composer $composer$iv = $composer;
            $this$cache$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            glow$delegate = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv2;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv2);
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
            BoxScope $this$GenreTile_u24lambda_u248 = (BoxScope)BoxScopeInstance.INSTANCE;
            localMap$iv$iv = PaddingKt.padding-3ABfNKs((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)20.0f));
            materialized$iv$iv = Arrangement.INSTANCE.getBottom();
            void $composer$iv3 = $composer3;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)6);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 invalid$iv2 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            String string2 = genre.getName();
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)22);
            measurePolicy$iv$iv = FontWeight.Companion.getExtraBold();
            compositeKeyHash$iv$iv2 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)string2, null, (long)l, null, (long)l2, null, (FontWeight)measurePolicy$iv$iv, null, (long)0L, null, null, (long)0L, (int)compositeKeyHash$iv$iv2, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)24960, (int)241578);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)2.0f)), (Composer)$composer2, (int)6);
            TextKt.Text-Nvy7gAk((String)GenreTileKt.countLabel(entry.getCount()), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, (FontWeight)FontWeight.Companion.getMedium(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262058);
            $composer$iv$iv$iv2.endNode();
            if (focused) {
                $composer3.startReplaceGroup(844989030);
                $composer2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU((Modifier)PaddingKt.padding-3ABfNKs((Modifier)$this$GenreTile_u24lambda_u248.align((Modifier)Modifier.Companion, Alignment.Companion.getTopEnd()), (float)Dp.constructor-impl((float)14.0f)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.35f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (float)Dp.constructor-impl((float)10.0f), (float)Dp.constructor-impl((float)4.0f));
                $composer$iv3 = $composer3;
                measurePolicy$iv$iv = Alignment.Companion.getTopStart();
                measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)measurePolicy$iv$iv, (boolean)false);
                $composer$iv$iv2 = $composer$iv3;
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
                localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
                materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
                $this$Layout_u24lambda_u240$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv2 = $composer$iv$iv2;
                if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv2.startReusableNode();
                if ($composer$iv$iv$iv2.getInserting()) {
                    $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
                } else {
                    $composer$iv$iv$iv2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv4 = $composer$iv$iv$iv2;
                BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk((String)"Enter", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)11), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
                $composer$iv$iv$iv2.endNode();
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(845402260);
                $composer3.endReplaceGroup();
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
            GenreEntry genreEntry;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> GenreTileKt.GenreTile$lambda$9(genreEntry, (boolean)var1_1, (Function0)var2_2, (Function0)var3_3, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void decoration(DrawScope $this$decoration, boolean lifted) {
        void var3_6;
        DrawScope drawScope;
        void var1_2;
        void val1$iv$iv322;
        void x$iv22;
        long l;
        long l2;
        float boost = lifted ? 1.25f : 1.0f;
        long l3 = l2 = $this$decoration.getSize-NH-jbRc();
        int n = (int)l2;
        int n2 = n;
        l3 = l2 = $this$decoration.getSize-NH-jbRc();
        n2 = (int)(l2 >> 32);
        float f = Float.intBitsToFloat(n2) * 0.95f;
        long l4 = l = $this$decoration.getSize-NH-jbRc();
        int n3 = (int)l;
        float y$iv = Float.intBitsToFloat(n3) * 0.05f;
        void var6_8 = x$iv22;
        float val2$iv$iv22 = y$iv;
        long v1$iv$iv22 = Float.floatToRawIntBits((float)val1$iv$iv322);
        long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv22);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$decoration, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(0.14f * var1_2), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(Float.intBitsToFloat(n) * 0.9f), (long)Offset.constructor-impl((long)(v1$iv$iv22 << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
        long val1$iv$iv322 = x$iv22 = $this$decoration.getSize-NH-jbRc();
        int n4 = (int)x$iv22;
        int v1$iv$iv22 = n4;
        val1$iv$iv322 = x$iv22 = $this$decoration.getSize-NH-jbRc();
        v1$iv$iv22 = (int)(x$iv22 >> 32);
        float x$iv22 = Float.intBitsToFloat(v1$iv$iv22) * 1.05f;
        long val2$iv$iv22 = y$iv = drawScope.getSize-NH-jbRc();
        n3 = (int)y$iv;
        y$iv = Float.intBitsToFloat(n3) * 1.05f;
        void val1$iv$iv322 = var3_6;
        float val2$iv$iv = y$iv;
        long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv322);
        v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$decoration, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(Float.intBitsToFloat(n4) * 0.7f), (long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
    }

    public static final String countLabel(int count) {
        int n;
        switch (count) {
            case 0: {
                return "Sin animes";
            }
            case 1: {
                return "1 anime";
            }
        }
        return n + " animes";
    }

    private static final boolean GenreTile$lambda$1(State<Boolean> $hovered$delegate) {
        State<Boolean> state2 = $hovered$delegate;
        return (Boolean)state2.getValue();
    }

    private static final float GenreTile$lambda$2(State<Float> $scale$delegate) {
        State<Float> state2 = $scale$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final long GenreTile$lambda$3(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final float GenreTile$lambda$4(State<Float> $glow$delegate) {
        State<Float> state2 = $glow$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenreTile$lambda$5$0(float $emptyDim, State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        float f;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(GenreTileKt.GenreTile$lambda$2((State<Float>)$scale$delegate));
        $this$graphicsLayer.setScaleY(GenreTileKt.GenreTile$lambda$2((State<Float>)var1_1));
        var2_2.setAlpha(f);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenreTile$lambda$6$0(boolean $lifted, DrawScope $this$drawBehind) {
        long l;
        long l2;
        long l3;
        long l4;
        void var1_2;
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)$this$drawBehind, (String)"$this$drawBehind");
        boolean bl2 = bl;
        void var0_1 = var1_2;
        float f = bl2 ? 1.25f : 1.0f;
        long l5 = l4 = var0_1.getSize-NH-jbRc();
        int n = (int)l4;
        int n2 = n;
        l5 = l4 = var0_1.getSize-NH-jbRc();
        n2 = (int)(l4 >> 32);
        float f2 = Float.intBitsToFloat(n2) * 0.95f;
        long l6 = l3 = var0_1.getSize-NH-jbRc();
        int n3 = (int)l3;
        float f3 = Float.intBitsToFloat(n3) * 0.05f;
        float f4 = f2;
        float f5 = f3;
        long l7 = Float.floatToRawIntBits(f4);
        long l8 = Float.floatToRawIntBits(f5);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)var0_1, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(0.14f * f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(Float.intBitsToFloat(n) * 0.9f), (long)Offset.constructor-impl((long)(l7 << 32 | l8 & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
        long l9 = l2 = var0_1.getSize-NH-jbRc();
        int n4 = (int)l2;
        int n5 = n4;
        l9 = l2 = var0_1.getSize-NH-jbRc();
        n5 = (int)(l2 >> 32);
        float f6 = Float.intBitsToFloat(n5) * 1.05f;
        long l10 = l = var0_1.getSize-NH-jbRc();
        n3 = (int)l;
        float f7 = Float.intBitsToFloat(n3) * 1.05f;
        float f8 = f6;
        float f9 = f7;
        long l11 = Float.floatToRawIntBits(f8);
        l8 = Float.floatToRawIntBits(f9);
        DrawScope.drawCircle-VaOC9Bg$default((DrawScope)var0_1, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(Float.intBitsToFloat(n4) * 0.7f), (long)Offset.constructor-impl((long)(l11 << 32 | l8 & 0xFFFFFFFFL)), (float)0.0f, null, null, (int)0, (int)120, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenreTile$lambda$7$0(Function0 $onFocus, Function0 $onClick) {
        void var1_1;
        $onFocus.invoke();
        var1_1.invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit GenreTile$lambda$9(GenreEntry $entry, boolean $focused, Function0 $onFocus, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        GenreTileKt.GenreTile($entry, (boolean)var1_1, (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

