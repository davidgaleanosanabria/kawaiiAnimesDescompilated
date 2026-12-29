/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.ClickableKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.AspectRatioKt
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CloseKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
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
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shadow
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.input.pointer.AwaitPointerEventScope
 *  androidx.compose.ui.input.pointer.PointerEvent
 *  androidx.compose.ui.input.pointer.PointerEventType
 *  androidx.compose.ui.input.pointer.SuspendingPointerInputFilter_skikoKt
 *  androidx.compose.ui.layout.ContentScale
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  coil3.PlatformContext
 *  coil3.compose.LocalPlatformContext_nonAndroidKt
 *  coil3.compose.SingletonAsyncImageKt
 *  coil3.request.ImageRequest
 *  coil3.request.ImageRequest$Builder
 *  coil3.request.ImageRequests_nonAndroidKt
 *  coil3.size.Size
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter_skikoKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import coil3.PlatformContext;
import coil3.compose.LocalPlatformContext_nonAndroidKt;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_nonAndroidKt;
import coil3.size.Size;
import com.darkdeveloper.kawaiianimes.domain.model.KeepWatchingItem;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeepWatchingCardKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\u001aY\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u00a2\u0006\u0002\u0010\u000e\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0004\u00a8\u0006\u0013\u00b2\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0016\u001a\u00020\u0015X\u008a\u008e\u0002\u00b2\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002"}, d2={"TitleShade", "Landroidx/compose/ui/graphics/Shadow;", "ProgressAccent", "Landroidx/compose/ui/graphics/Color;", "J", "DesktopKeepWatchingCard", "", "item", "Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;", "onClick", "Lkotlin/Function1;", "onDelete", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/KeepWatchingItem;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "hovered", "", "confirmDelete", "closeAlpha", ""})
@SourceDebugExtension(value={"SMAP\nDesktopKeepWatchingCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopKeepWatchingCard.kt\ncom/darkdeveloper/kawaiianimes/ui/home/DesktopKeepWatchingCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,174:1\n1047#2,6:175\n1047#2,6:181\n1047#2,6:187\n1047#2,6:193\n1047#2,3:200\n1050#2,3:204\n1047#2,6:209\n1047#2,6:215\n1047#2,6:221\n1047#2,6:335\n1047#2,6:341\n1047#2,6:347\n75#3:199\n1#4:203\n142#5:207\n142#5:208\n142#5:259\n142#5:296\n142#5:333\n142#5:334\n142#5:384\n70#6:227\n67#6,9:228\n70#6:297\n67#6,9:298\n77#6:332\n70#6:353\n68#6,8:354\n77#6:388\n77#6:392\n81#7,6:237\n88#7,6:252\n81#7,6:270\n88#7,6:285\n96#7:294\n81#7,6:307\n88#7,6:322\n96#7:331\n81#7,6:362\n88#7,6:377\n96#7:387\n96#7:391\n402#8,9:243\n411#8:258\n402#8,9:276\n411#8,3:291\n402#8,9:313\n411#8,3:328\n402#8,9:368\n411#8:383\n412#8,2:385\n412#8,2:389\n87#9:260\n84#9,9:261\n94#9:295\n85#10:393\n117#10,2:394\n85#10:396\n117#10,2:397\n85#10:399\n30#11:400\n53#12,3:401\n*S KotlinDebug\n*F\n+ 1 DesktopKeepWatchingCard.kt\ncom/darkdeveloper/kawaiianimes/ui/home/DesktopKeepWatchingCardKt\n*L\n66#1:175,6\n67#1:181,6\n73#1:187,6\n77#1:193,6\n83#1:200,3\n83#1:204,3\n97#1:209,6\n98#1:215,6\n99#1:221,6\n160#1:335,6\n165#1:341,6\n167#1:347,6\n82#1:199\n94#1:207\n95#1:208\n122#1:259\n145#1:296\n158#1:333\n159#1:334\n170#1:384\n91#1:227\n91#1:228,9\n141#1:297\n141#1:298,9\n141#1:332\n155#1:353\n155#1:354,8\n155#1:388\n91#1:392\n91#1:237,6\n91#1:252,6\n118#1:270,6\n118#1:285,6\n118#1:294\n141#1:307,6\n141#1:322,6\n141#1:331\n155#1:362,6\n155#1:377,6\n155#1:387\n91#1:391\n91#1:243,9\n91#1:258\n118#1:276,9\n118#1:291,3\n141#1:313,9\n141#1:328,3\n155#1:368,9\n155#1:383\n155#1:385,2\n91#1:389,2\n118#1:260\n118#1:261,9\n118#1:295\n66#1:393\n66#1:394,2\n67#1:396\n67#1:397,2\n68#1:399\n55#1:400\n55#1:401,3\n*E\n"})
public final class DesktopKeepWatchingCardKt {
    private static final Shadow TitleShade;
    private static final long ProgressAccent;

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=908757, startOffset=2679, endOffset=6741)
    public static final void DesktopKeepWatchingCard(KeepWatchingItem item, Function1<? super KeepWatchingItem, Unit> onClick, Function1<? super KeepWatchingItem, Unit> onDelete, Modifier modifier, Composer $composer, int $changed, int n) {
        ScopeUpdateScope scopeUpdateScope;
        int $dirty;
        block56: {
            int n2;
            int n3;
            block55: {
                block54: {
                    Intrinsics.checkNotNullParameter((Object)item, (String)"item");
                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                    Intrinsics.checkNotNullParameter(onDelete, (String)"onDelete");
                    $composer = $composer.startRestartGroup(908757);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)item) : $composer.changedInstance((Object)item)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onDelete) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block54;
                    n3 = $dirty;
                    n2 = 3072;
                    break block55;
                }
                if (($changed & 0xC00) != 0) break block56;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            void contentAlignment$iv;
            Object object;
            Object object2;
            Object object3;
            Function1 value$iv;
            void $this$cache$iv;
            void factory$iv$iv$iv;
            Modifier $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            MeasurePolicy modifier$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            Object object4;
            Object object5;
            Function2 function2;
            Object object6;
            Function0 value$iv2;
            Object object7;
            Object object8;
            ImageRequest value$iv3;
            ImageRequest it;
            Composer $this$cache$iv2;
            void this_$iv;
            Function0 function0;
            String string2;
            Object it$iv;
            String $this$cache$iv3;
            Object object9;
            Object value$iv4;
            MutableState mutableState;
            Object object10;
            Composer $this$cache$iv4;
            Object it$iv2;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)908757, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.home.DesktopKeepWatchingCard (DesktopKeepWatchingCard.kt:64)");
            }
            if ((it$iv2 = ($this$cache$iv4 = $composer).rememberedValue()) == Composer.Companion.getEmpty()) {
                MutableState value$iv5 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv4.updateRememberedValue((Object)value$iv5);
                object10 = value$iv5;
            } else {
                object10 = it$iv2;
            }
            MutableState hovered$delegate = mutableState = (MutableState)object10;
            Composer $this$cache$iv5 = $composer;
            Object it$iv3 = $this$cache$iv5.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                value$iv4 = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                $this$cache$iv5.updateRememberedValue(value$iv4);
                object9 = value$iv4;
            } else {
                object9 = it$iv3;
            }
            $this$cache$iv4 = (MutableState)object9;
            MutableState confirmDelete$delegate = $this$cache$iv4;
            State closeAlpha$delegate = AnimateAsStateKt.animateFloatAsState((float)(DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$1((MutableState<Boolean>)hovered$delegate) ? 1.0f : 0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)200, (int)0, null, (int)6, null)), (float)0.0f, (String)"keepWatchingClose", null, (Composer)$composer, (int)3120, (int)20);
            MutableState mutableState2 = confirmDelete$delegate;
            State state2 = (State)mutableState2;
            if (((Boolean)state2.getValue()).booleanValue()) {
                Object object11;
                Object object12;
                Function0 value$iv6;
                $composer.startReplaceGroup(1303405270);
                String string3 = item.getAnimeName();
                it$iv3 = $composer;
                boolean invalid$iv = ($dirty & 0x380) == 256 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)item));
                it$iv = $this$cache$iv3.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    string2 = string3;
                    function0 = () -> DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$7$0(onDelete, item, confirmDelete$delegate);
                    string3 = string2;
                    value$iv6 = function0;
                    $this$cache$iv3.updateRememberedValue((Object)value$iv6);
                    object12 = value$iv6;
                } else {
                    object12 = it$iv;
                }
                $this$cache$iv5 = (Function0)object12;
                Function0 function02 = $this$cache$iv5;
                $this$cache$iv3 = $composer;
                it$iv = $this$cache$iv3.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    function0 = function02;
                    string2 = string3;
                    Function0 function03 = () -> DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$8$0(confirmDelete$delegate);
                    string3 = string2;
                    function02 = function0;
                    value$iv6 = function03;
                    $this$cache$iv3.updateRememberedValue((Object)value$iv6);
                    object11 = value$iv6;
                } else {
                    object11 = it$iv;
                }
                $this$cache$iv5 = (Function0)object11;
                KeepWatchingCardKt.DeleteConfirmDialog(string3, (Function0<Unit>)function02, (Function0<Unit>)$this$cache$iv5, $composer, 384);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1303642637);
                $composer.endReplaceGroup();
            }
            String string4 = $this$cache$iv3 = item.getAnimeBanner();
            if ($this$cache$iv3 == null) {
                string4 = item.getAnimePoster();
            }
            String path = string4;
            CompositionLocal invalid$iv = (CompositionLocal)LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
            $this$cache$iv3 = $composer;
            value$iv4 = $this$cache$iv3.consume((CompositionLocal)this_$iv);
            Object context = (PlatformContext)value$iv4;
            it$iv = $composer;
            boolean invalid$iv2 = $composer.changed((Object)path);
            Object it$iv4 = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                String string5;
                Object object13 = new ImageRequest.Builder(context);
                String string6 = path;
                if (string6 != null) {
                    context = string6;
                    path = object13;
                    string5 = "https://image.tmdb.org/t/p/w300" + (String)it;
                    object13 = path;
                } else {
                    string5 = null;
                }
                value$iv3 = ImageRequests_nonAndroidKt.crossfade((ImageRequest.Builder)object13.data(string5).size(Size.ORIGINAL), (int)250).build();
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                object8 = value$iv3;
            } else {
                object8 = it$iv4;
            }
            ImageRequest request2 = it = (ImageRequest)object8;
            Object object14 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)CardFocusKt.cardFocusRing-ziNgDLE(AspectRatioKt.aspectRatio$default((Modifier)modifier, (float)1.7777778f, (boolean)false, (int)2, null), Dp.constructor-impl((float)12.0f), $composer, 48), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f)))), (long)ColorKt.Color((long)4279505948L), null, (int)2, null);
            $this$cache$iv2 = $composer;
            it$iv4 = $this$cache$iv2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                string2 = object14;
                function0 = InteractionSourceKt.MutableInteractionSource();
                object14 = string2;
                value$iv3 = function0;
                $this$cache$iv2.updateRememberedValue((Object)value$iv3);
                object7 = value$iv3;
            } else {
                object7 = it$iv4;
            }
            it = (MutableInteractionSource)object7;
            MutableInteractionSource mutableInteractionSource = it;
            Object v16 = null;
            boolean bl = false;
            Object v18 = null;
            Object v19 = null;
            $this$cache$iv2 = $composer;
            invalid$iv2 = ($dirty & 0x70) == 32 | (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)item));
            it$iv4 = $this$cache$iv2.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                function0 = mutableInteractionSource;
                string2 = object14;
                Function0 function04 = () -> DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$11$0(onClick, item);
                object14 = string2;
                mutableInteractionSource = function0;
                v16 = null;
                bl = false;
                v18 = null;
                v19 = null;
                value$iv2 = function04;
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object6 = value$iv2;
            } else {
                object6 = it$iv4;
            }
            value$iv2 = (Function0)object6;
            Object object15 = ClickableKt.clickable-O2vRcR0$default((Modifier)object14, (MutableInteractionSource)mutableInteractionSource, v16, (boolean)bl, v18, v19, (Function0)value$iv2, (int)28, null);
            int n4 = PointerEventType.Companion.getEnter-7fucELk();
            Object v23 = null;
            $this$cache$iv2 = $composer;
            it$iv4 = $this$cache$iv2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                int n5 = n4;
                string2 = object15;
                function2 = (arg_0, arg_1) -> DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$12$0(hovered$delegate, arg_0, arg_1);
                object15 = string2;
                n4 = n5;
                v23 = null;
                value$iv2 = function2;
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object5 = value$iv2;
            } else {
                object5 = it$iv4;
            }
            value$iv2 = (Function2)object5;
            Object object16 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default((Modifier)object15, (int)n4, v23, (Function2)value$iv2, (int)2, null);
            int n6 = PointerEventType.Companion.getExit-7fucELk();
            Object v27 = null;
            $this$cache$iv2 = $composer;
            it$iv4 = $this$cache$iv2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                int n7 = n6;
                string2 = object16;
                function2 = (arg_0, arg_1) -> DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$13$0(hovered$delegate, arg_0, arg_1);
                object16 = string2;
                n6 = n7;
                v27 = null;
                value$iv2 = function2;
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object4 = value$iv2;
            } else {
                object4 = it$iv4;
            }
            value$iv2 = (Function2)object4;
            value$iv2 = SuspendingPointerInputFilter_skikoKt.onPointerEvent-88W8MhQ$default((Modifier)object16, (int)n6, v27, (Function2)value$iv2, (int)2, null);
            Composer $composer$iv = $composer;
            $this$cache$iv2 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv2, (boolean)false);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            it$iv4 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope $this$DesktopKeepWatchingCard_u24lambda_u2414 = (BoxScope)BoxScopeInstance.INSTANCE;
            Modifier compositeKeyHash$iv$iv22 = item.getAnimeName();
            localMap$iv$iv = ContentScale.Companion.getCrop();
            $this$Layout_u24lambda_u240$iv$iv = SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            SingletonAsyncImageKt.AsyncImage-10Xjiaw((Object)request2, (String)compositeKeyHash$iv$iv22, (Modifier)$this$Layout_u24lambda_u240$iv$iv, null, null, null, (ContentScale)localMap$iv$iv, (float)0.0f, null, (int)0, (boolean)false, (Composer)$composer3, (int)0x180180, (int)0, (int)1976);
            Modifier modifier2 = new Pair[3];
            compositeKeyHash$iv$iv22 = modifier2;
            modifier2[0] = TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU()));
            compositeKeyHash$iv$iv22[1] = TuplesKt.to((Object)Float.valueOf(0.38f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.2f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            compositeKeyHash$iv$iv22[2] = TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Color.box-impl((long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.92f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)));
            BoxKt.Box((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (Pair[])compositeKeyHash$iv$iv22, (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (Composer)$composer3, (int)6);
            compositeKeyHash$iv$iv22 = PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)$this$DesktopKeepWatchingCard_u24lambda_u2414.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomStart()), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)12.0f), (float)0.0f, (float)Dp.constructor-impl((float)12.0f), (float)Dp.constructor-impl((float)14.0f), (int)2, null);
            void $composer$iv3 = $composer3;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)0);
            horizontalAlignment$iv = modifier$iv;
            modifier$iv = measurePolicy$iv2;
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function05 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv3;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv3);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv322 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            String compositeKeyHash$iv$iv32 = item.getAnimeName();
            materialized$iv$iv2 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleSmall(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)TitleShade, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFF, null);
            long l = Color.Companion.getWhite-0d7_KjU();
            localMap$iv$iv2 = FontWeight.Companion.getBold();
            long l2 = TextUnitKt.getSp((int)14);
            int $this$Layout_u24lambda_u240$iv$iv322 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)compositeKeyHash$iv$iv32, null, (long)l, null, (long)l2, null, (FontWeight)localMap$iv$iv2, null, (long)0L, null, null, (long)0L, (int)$this$Layout_u24lambda_u240$iv$iv322, (boolean)false, (int)1, (int)0, null, (TextStyle)materialized$iv$iv2, (Composer)$composer2, (int)1597824, (int)24960, (int)110506);
            compositeKeyHash$iv$iv32 = item.getEpisodeLabel();
            materialized$iv$iv2 = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelMedium(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)TitleShade, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFF, null);
            l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.78f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l3 = TextUnitKt.getSp((int)12);
            TextKt.Text-Nvy7gAk((String)compositeKeyHash$iv$iv32, null, (long)l, null, (long)l3, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, (TextStyle)materialized$iv$iv2, (Composer)$composer2, (int)24960, (int)24576, (int)114666);
            $composer$iv$iv$iv2.endNode();
            $composer2 = BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.fillMaxWidth$default((Modifier)$this$DesktopKeepWatchingCard_u24lambda_u2414.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomStart()), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)4.0f)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.22f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            $composer$iv3 = $composer3;
            compositeKeyHash$iv$iv32 = Alignment.Companion.getTopStart();
            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)compositeKeyHash$iv$iv32, (boolean)false);
            materialized$iv$iv2 = modifier$iv;
            modifier$iv = measurePolicy$iv;
            $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv6222 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 $this$Layout_u24lambda_u240$iv$iv322 = ComposeUiNode.Companion.getConstructor();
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
            $this$Layout_u24lambda_u240$iv$iv322 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)compositeKeyHash$iv$iv6222, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv4 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)SizeKt.fillMaxHeight$default((Modifier)SizeKt.fillMaxWidth((Modifier)((Modifier)Modifier.Companion), (float)RangesKt.coerceIn((float)item.getProgressPercent(), (float)0.0f, (float)1.0f)), (float)0.0f, (int)1, null), (long)ProgressAccent, null, (int)2, null), (Composer)$composer2, (int)0);
            $composer$iv$iv$iv2.endNode();
            Object object17 = SizeKt.size-3ABfNKs((Modifier)PaddingKt.padding-3ABfNKs((Modifier)$this$DesktopKeepWatchingCard_u24lambda_u2414.align((Modifier)Modifier.Companion, Alignment.Companion.getTopEnd()), (float)Dp.constructor-impl((float)8.0f)), (float)Dp.constructor-impl((float)28.0f));
            materialized$iv$iv2 = $composer3;
            boolean invalid$iv22 = $composer3.changed((Object)closeAlpha$delegate);
            it$iv3 = $this$cache$iv.rememberedValue();
            if (invalid$iv22 || it$iv3 == Composer.Companion.getEmpty()) {
                it$iv3 = object17;
                object17 = it$iv3;
                value$iv = arg_0 -> DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$14$2$0(closeAlpha$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object3 = value$iv;
            } else {
                object3 = it$iv3;
            }
            Function1 compositeKeyHash$iv$iv6222 = (Function1)object3;
            value$iv = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)object17, (Function1)compositeKeyHash$iv$iv6222), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.65f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            boolean compositeKeyHash$iv$iv6222 = DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$1((MutableState<Boolean>)hovered$delegate);
            void $this$cache$iv6 = $composer3;
            it$iv4 = $this$cache$iv6.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                MutableInteractionSource value$iv7 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv6.updateRememberedValue((Object)value$iv7);
                object2 = value$iv7;
            } else {
                object2 = it$iv4;
            }
            MutableInteractionSource value$iv7 = (MutableInteractionSource)object2;
            it$iv4 = value$iv7;
            Function1 function1 = value$iv;
            Object object18 = it$iv4;
            Object v35 = null;
            boolean bl2 = compositeKeyHash$iv$iv6222;
            Object v37 = null;
            Object v38 = null;
            $this$cache$iv6 = $composer3;
            it$iv4 = $this$cache$iv6.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                boolean bl3 = bl2;
                Object object19 = object18;
                Function1 function12 = function1;
                Function0 function06 = () -> DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$14$4$0(confirmDelete$delegate);
                function1 = function12;
                object18 = object19;
                v35 = null;
                bl2 = bl3;
                v37 = null;
                v38 = null;
                Function0 value$iv8 = function06;
                $this$cache$iv6.updateRememberedValue((Object)value$iv8);
                object = value$iv8;
            } else {
                object = it$iv4;
            }
            value$iv7 = (Function0)object;
            value$iv = ClickableKt.clickable-O2vRcR0$default((Modifier)function1, (MutableInteractionSource)object18, v35, (boolean)bl2, v37, v38, (Function0)value$iv7, (int)24, null);
            Alignment compositeKeyHash$iv$iv6222 = Alignment.Companion.getCenter();
            $composer$iv = $composer3;
            measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            it$iv4 = modifier$iv;
            modifier$iv = measurePolicy$iv;
            $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            localMap$iv$iv2 = $composer$iv$iv.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv322 = ComposeUiNode.Companion.getConstructor();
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
            $this$Layout_u24lambda_u240$iv$iv322 = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv322, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv4 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_2 = (BoxScope)BoxScopeInstance.INSTANCE;
            ImageVector imageVector = CloseKt.getClose((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l4 = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier3 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)"Quitar de Seguir Viendo", (Modifier)modifier3, (long)l4, (Composer)$composer2, (int)3504, (int)0);
            $composer$iv$iv$iv.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        if ((scopeUpdateScope = $composer.endRestartGroup()) != null) {
            void var3_3;
            void var2_2;
            void var1_1;
            KeepWatchingItem keepWatchingItem;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$15(keepWatchingItem, (Function1)var1_1, (Function1)var2_2, (Modifier)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    private static final boolean DesktopKeepWatchingCard$lambda$1(MutableState<Boolean> $hovered$delegate) {
        State state2 = (State)$hovered$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopKeepWatchingCard$lambda$2(MutableState<Boolean> $hovered$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean DesktopKeepWatchingCard$lambda$4(MutableState<Boolean> $confirmDelete$delegate) {
        State state2 = (State)$confirmDelete$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void DesktopKeepWatchingCard$lambda$5(MutableState<Boolean> $confirmDelete$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final float DesktopKeepWatchingCard$lambda$6(State<Float> $closeAlpha$delegate) {
        State<Float> state2 = $closeAlpha$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopKeepWatchingCard$lambda$7$0(Function1 $onDelete, KeepWatchingItem $item, MutableState $confirmDelete$delegate) {
        void var2_2;
        void var1_1;
        $onDelete.invoke((Object)var1_1);
        DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$5((MutableState<Boolean>)var2_2, false);
        return Unit.INSTANCE;
    }

    private static final Unit DesktopKeepWatchingCard$lambda$8$0(MutableState $confirmDelete$delegate) {
        DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$5((MutableState<Boolean>)$confirmDelete$delegate, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopKeepWatchingCard$lambda$11$0(Function1 $onClick, KeepWatchingItem $item) {
        void var1_1;
        $onClick.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopKeepWatchingCard$lambda$12$0(MutableState $hovered$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        MutableState mutableState;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$onPointerEvent, (String)"$this$onPointerEvent");
        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
        DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$2((MutableState<Boolean>)mutableState, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopKeepWatchingCard$lambda$13$0(MutableState $hovered$delegate, AwaitPointerEventScope $this$onPointerEvent, PointerEvent it) {
        MutableState mutableState;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)$this$onPointerEvent, (String)"$this$onPointerEvent");
        Intrinsics.checkNotNullParameter((Object)var2_2, (String)"it");
        DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$2((MutableState<Boolean>)mutableState, false);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopKeepWatchingCard$lambda$14$2$0(State $closeAlpha$delegate, GraphicsLayerScope $this$graphicsLayer) {
        void var1_1;
        State state2;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        State state3 = state2;
        state2 = state3;
        state2 = state3;
        var1_1.setAlpha(((Number)state3.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    private static final Unit DesktopKeepWatchingCard$lambda$14$4$0(MutableState $confirmDelete$delegate) {
        DesktopKeepWatchingCardKt.DesktopKeepWatchingCard$lambda$5((MutableState<Boolean>)$confirmDelete$delegate, true);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DesktopKeepWatchingCard$lambda$15(KeepWatchingItem $item, Function1 $onClick, Function1 $onDelete, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        DesktopKeepWatchingCardKt.DesktopKeepWatchingCard($item, (Function1<? super KeepWatchingItem, Unit>)var1_1, (Function1<? super KeepWatchingItem, Unit>)var2_2, (Modifier)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void var2_1;
        void var0;
        long v1$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv = Float.floatToRawIntBits(2.0f);
        TitleShade = new Shadow(Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), Offset.constructor-impl((long)(var0 << 32 | var2_1 & 0xFFFFFFFFL)), 10.0f, null);
        ProgressAccent = ColorKt.Color((long)4293212469L);
    }
}

