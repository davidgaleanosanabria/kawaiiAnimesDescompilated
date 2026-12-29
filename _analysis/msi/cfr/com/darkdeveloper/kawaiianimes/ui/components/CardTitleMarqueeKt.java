/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.BasicMarqueeKt
 *  androidx.compose.foundation.HoverableKt
 *  androidx.compose.foundation.interaction.HoverInteractionKt
 *  androidx.compose.foundation.interaction.InteractionSource
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.MutableState
 *  androidx.compose.runtime.SnapshotStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.focus.FocusChangedModifierKt
 *  androidx.compose.ui.focus.FocusState
 *  androidx.compose.ui.layout.LayoutCoordinates
 *  androidx.compose.ui.layout.LayoutCoordinatesKt
 *  androidx.compose.ui.layout.OnGloballyPositionedModifierKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.math.MathKt
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import com.darkdeveloper.kawaiianimes.ui.components.CardFocusKt;
import com.darkdeveloper.kawaiianimes.ui.components.CardTitleModifiers;
import com.darkdeveloper.kawaiianimes.ui.theme.AdaptivePlatform;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens_desktopKt;
import java.lang.invoke.LambdaMetafactory;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\"\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0007H\u0001b\u0002\b\t\u00a2\u0006\u0002\u0010\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n\u00b2\u0006\n\u0010\u000b\u001a\u00020\u0005X\u008a\u0084\u0002\u00b2\u0006\n\u0010\f\u001a\u00020\u0005X\u008a\u008e\u0002\u00b2\u0006\n\u0010\r\u001a\u00020\u0005X\u008a\u008e\u0002\u00b2\u0006\n\u0010\f\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2={"MarqueeDelayMillis", "", "cardTitleMarquee", "Landroidx/compose/ui/Modifier;", "active", "", "rememberCardTitleModifiers", "Lcom/darkdeveloper/kawaiianimes/ui/components/CardTitleModifiers;", "(Landroidx/compose/runtime/Composer;I)Lcom/darkdeveloper/kawaiianimes/ui/components/CardTitleModifiers;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp", "hovered", "focused", "visible"})
@SourceDebugExtension(value={"SMAP\nCardTitleMarquee.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardTitleMarquee.kt\ncom/darkdeveloper/kawaiianimes/ui/components/CardTitleMarqueeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,61:1\n1047#2,6:62\n1047#2,6:68\n1047#2,6:74\n1047#2,6:81\n1047#2,6:87\n1047#2,6:93\n1047#2,6:99\n75#3:80\n85#4:105\n85#4:106\n117#4,2:107\n85#4:109\n117#4,2:110\n85#4:112\n117#4,2:113\n57#5:115\n62#5:118\n55#6:116\n60#6:119\n85#7:117\n90#7:120\n*S KotlinDebug\n*F\n+ 1 CardTitleMarquee.kt\ncom/darkdeveloper/kawaiianimes/ui/components/CardTitleMarqueeKt\n*L\n32#1:62,6\n34#1:68,6\n36#1:74,6\n41#1:81,6\n44#1:87,6\n53#1:93,6\n55#1:99,6\n37#1:80\n33#1:105\n34#1:106\n34#1:107,2\n41#1:109\n41#1:110,2\n53#1:112\n53#1:113,2\n47#1:115\n48#1:118\n47#1:116\n48#1:119\n47#1:117\n48#1:120\n*E\n"})
public final class CardTitleMarqueeKt {
    private static final int MarqueeDelayMillis = 700;

    /*
     * WARNING - void declaration
     */
    private static Modifier cardTitleMarquee(Modifier $this$cardTitleMarquee, boolean active) {
        Modifier modifier;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$cardTitleMarquee, (String)"<this>");
        if (var1_1 != false) {
            return BasicMarqueeKt.basicMarquee-1Mj1MLw$default((Modifier)$this$cardTitleMarquee, (int)1, (int)0, (int)0, (int)700, null, (float)0.0f, (int)54, null);
        }
        return modifier;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @FunctionKeyMeta(key=-1525350201, startOffset=1244, endOffset=2721)
    public static final CardTitleModifiers rememberCardTitleModifiers(Composer $composer, int $changed) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-1525350201, (int)0, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.rememberCardTitleModifiers (CardTitleMarquee.kt:28)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[Dimens_desktopKt.currentAdaptivePlatform($composer, 0).ordinal()]) {
            case 1: {
                $composer.startReplaceGroup(-953696455);
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = InteractionSourceKt.MutableInteractionSource();
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v0 = value$iv;
                } else {
                    v0 = it$iv;
                }
                it$iv = (MutableInteractionSource)v0;
                interaction /* !! */  = it$iv;
                hovered$delegate /* !! */  = HoverInteractionKt.collectIsHoveredAsState((InteractionSource)((InteractionSource)it$iv), (Composer)$composer, (int)6);
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v1 = value$iv;
                } else {
                    v1 = it$iv;
                }
                $this$cache$iv = (MutableState)v1;
                focused$delegate = $this$cache$iv;
                v2 /* !! */  = (Modifier)Modifier.Companion;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v2 /* !! */ ;
                    v2 /* !! */  = it$iv;
                    value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, rememberCardTitleModifiers$lambda$5$0(androidx.compose.runtime.MutableState androidx.compose.ui.focus.FocusState ), (Landroidx/compose/ui/focus/FocusState;)Lkotlin/Unit;)((MutableState)focused$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v3 = value$iv;
                } else {
                    v3 = value$iv;
                }
                $this$cache$iv = (Function1)v3;
                v4 = HoverableKt.hoverable$default((Modifier)FocusChangedModifierKt.onFocusChanged((Modifier)v2 /* !! */ , (Function1)$this$cache$iv), (MutableInteractionSource)interaction /* !! */ , (boolean)false, (int)2, null);
                v5 = (Modifier)Modifier.Companion;
                interaction /* !! */  = focused$delegate;
                interaction /* !! */  = (State)interaction /* !! */ ;
                if (((Boolean)interaction /* !! */ .getValue()).booleanValue()) ** GOTO lbl-1000
                interaction /* !! */  = hovered$delegate /* !! */ ;
                interaction /* !! */  = interaction /* !! */ ;
                if (((Boolean)v6.getValue()).booleanValue()) lbl-1000:
                // 2 sources

                {
                    $composer.startReplaceGroup(-953333642);
                    $composer.endReplaceGroup();
                    v7 = true;
                } else {
                    $composer.startReplaceGroup(-1277677490);
                    $this$cache$iv = (CompositionLocal)CardFocusKt.getLocalCardFocused();
                    hovered$delegate /* !! */  = $composer;
                    hovered$delegate /* !! */  = hovered$delegate /* !! */ .consume((CompositionLocal)this_$iv);
                    var4_15 = (Boolean)hovered$delegate /* !! */ ;
                    $composer.endReplaceGroup();
                    v7 = var4_15;
                }
                interaction /* !! */  = CardTitleMarqueeKt.cardTitleMarquee(v5, v7);
                hovered$delegate /* !! */  = v4;
                interaction /* !! */  = new CardTitleModifiers((Modifier)hovered$delegate /* !! */ , (Modifier)interaction /* !! */ );
                $composer.endReplaceGroup();
                v8 /* !! */  = interaction /* !! */ ;
                break;
            }
            case 2: {
                $composer.startReplaceGroup(-953211150);
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v9 = value$iv;
                } else {
                    v9 = it$iv;
                }
                it$iv = (MutableState)v9;
                visible$delegate /* !! */  = it$iv;
                v10 = (Modifier)Modifier.Companion;
                v11 /* !! */  = (Modifier)Modifier.Companion;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    it$iv = v11 /* !! */ ;
                    value$iv = v10;
                    var4_16 = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, rememberCardTitleModifiers$lambda$9$0(androidx.compose.runtime.MutableState androidx.compose.ui.layout.LayoutCoordinates ), (Landroidx/compose/ui/layout/LayoutCoordinates;)Lkotlin/Unit;)((MutableState)visible$delegate /* !! */ );
                    v10 = value$iv;
                    v11 /* !! */  = it$iv;
                    value$iv = var4_16;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v12 = value$iv;
                } else {
                    v12 = value$iv;
                }
                value$iv = v12;
                visible$delegate /* !! */  = (State)visible$delegate /* !! */ ;
                visible$delegate /* !! */  = CardTitleMarqueeKt.cardTitleMarquee(OnGloballyPositionedModifierKt.onGloballyPositioned((Modifier)v11 /* !! */ , (Function1)value$iv), (Boolean)visible$delegate /* !! */ .getValue());
                value$iv = v10;
                visible$delegate /* !! */  = new CardTitleModifiers((Modifier)value$iv, (Modifier)visible$delegate /* !! */ );
                $composer.endReplaceGroup();
                v8 /* !! */  = visible$delegate /* !! */ ;
                break;
            }
            case 3: {
                $composer.startReplaceGroup(-952632194);
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    value$iv = SnapshotStateKt.mutableStateOf$default((Object)Boolean.FALSE, null, (int)2, null);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v13 = value$iv;
                } else {
                    v13 = it$iv;
                }
                it$iv = (MutableState)v13;
                focused$delegate = it$iv;
                v14 = (Modifier)Modifier.Companion;
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    v14 = var5_13 = v14;
                    value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, rememberCardTitleModifiers$lambda$13$0(androidx.compose.runtime.MutableState androidx.compose.ui.focus.FocusState ), (Landroidx/compose/ui/focus/FocusState;)Lkotlin/Unit;)((MutableState)focused$delegate);
                    var3_7.updateRememberedValue((Object)value$iv);
                    v15 = var2_10;
                } else {
                    v15 = var2_10;
                }
                var2_10 = v15;
                var1_4 /* !! */  = var1_4 /* !! */ ;
                var1_4 /* !! */  = CardTitleMarqueeKt.cardTitleMarquee((Modifier)Modifier.Companion, (Boolean)var1_4 /* !! */ .getValue());
                var2_10 = FocusChangedModifierKt.onFocusChanged((Modifier)v14, (Function1)var2_10);
                var1_4 /* !! */  = new CardTitleModifiers((Modifier)var2_10, (Modifier)var1_4 /* !! */ );
                $composer.endReplaceGroup();
                v8 /* !! */  = var1_4 /* !! */ ;
                break;
            }
            default: {
                $composer.startReplaceGroup(-1277691704);
                var0.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
        }
        var0 = v8 /* !! */ ;
        return v8 /* !! */ ;
    }

    private static final boolean rememberCardTitleModifiers$lambda$1(State<Boolean> $hovered$delegate) {
        State<Boolean> state2 = $hovered$delegate;
        return (Boolean)state2.getValue();
    }

    private static final boolean rememberCardTitleModifiers$lambda$3(MutableState<Boolean> $focused$delegate) {
        State state2 = (State)$focused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void rememberCardTitleModifiers$lambda$4(MutableState<Boolean> $focused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean rememberCardTitleModifiers$lambda$7(MutableState<Boolean> $visible$delegate) {
        State state2 = (State)$visible$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void rememberCardTitleModifiers$lambda$8(MutableState<Boolean> $visible$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    private static final boolean rememberCardTitleModifiers$lambda$11(MutableState<Boolean> $focused$delegate) {
        State state2 = (State)$focused$delegate;
        return (Boolean)state2.getValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final void rememberCardTitleModifiers$lambda$12(MutableState<Boolean> $focused$delegate, boolean bl) {
        void var1_2;
        MutableState<Boolean> mutableState;
        Boolean value$iv = bl;
        mutableState.setValue((Object)var1_2);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit rememberCardTitleModifiers$lambda$5$0(MutableState $focused$delegate, FocusState it) {
        MutableState mutableState;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        boolean bl = var1_1.getHasFocus();
        Boolean bl2 = bl;
        mutableState.setValue((Object)bl2);
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private static final Unit rememberCardTitleModifiers$lambda$9$0(MutableState $visible$delegate, LayoutCoordinates coordinates) {
        Intrinsics.checkNotNullParameter((Object)coordinates, (String)"coordinates");
        bounds = LayoutCoordinatesKt.boundsInWindow((LayoutCoordinates)coordinates, (boolean)true);
        if (bounds.isEmpty()) ** GOTO lbl-1000
        this_$iv = bounds;
        var5_8 = this_$iv = coordinates.getSize-YbymL2g();
        if (MathKt.roundToInt((float)(this_$iv.getRight() - this_$iv.getLeft())) < (int)(this_$iv >> 32)) ** GOTO lbl-1000
        this_$iv = var2_4;
        var5_8 = var3_6 = var1_1.getSize-YbymL2g();
        if (MathKt.roundToInt((float)(this_$iv.getBottom() - var3_7.getTop())) >= (int)var3_6) {
            v0 = true;
        } else lbl-1000:
        // 3 sources

        {
            v0 = false;
        }
        var1_2 = v0;
        var1_3 = var1_2;
        var0.setValue((Object)var1_3);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit rememberCardTitleModifiers$lambda$13$0(MutableState $focused$delegate, FocusState it) {
        MutableState mutableState;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        boolean bl = var1_1.getHasFocus();
        Boolean bl2 = bl;
        mutableState.setValue((Object)bl2);
        return Unit.INSTANCE;
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[AdaptivePlatform.values().length];
            try {
                nArray[AdaptivePlatform.DESKTOP.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AdaptivePlatform.MOBILE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[AdaptivePlatform.TELEVISION.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

