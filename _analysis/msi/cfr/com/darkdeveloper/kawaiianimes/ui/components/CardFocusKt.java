/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.core.AnimateAsStateKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocal
 *  androidx.compose.runtime.CompositionLocalKt
 *  androidx.compose.runtime.ProvidableCompositionLocal
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.DrawModifierKt
 *  androidx.compose.ui.geometry.CornerRadius
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.geometry.Size
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.drawscope.DrawStyle
 *  androidx.compose.ui.graphics.drawscope.Stroke
 *  androidx.compose.ui.unit.Dp
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\t\u001a\u00020\n*\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007b\u0002\b\u000f\u00a2\u0006\u0004\b\r\u0010\u000e\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010\u00b2\u0006\n\u0010\u0011\u001a\u00020\u0006X\u008a\u0084\u0002"}, d2={"LocalCardFocused", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalCardFocused", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "RING_WIDTH_DP", "", "GLOW_NEAR_DP", "GLOW_FAR_DP", "cardFocusRing", "Landroidx/compose/ui/Modifier;", "cornerRadius", "Landroidx/compose/ui/unit/Dp;", "cardFocusRing-ziNgDLE", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp", "progress"})
@SourceDebugExtension(value={"SMAP\nCardFocus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardFocus.kt\ncom/darkdeveloper/kawaiianimes/ui/components/CardFocusKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 10 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,47:1\n75#2:48\n1047#3,6:49\n154#4:55\n30#5:56\n53#6,3:57\n60#6:61\n70#6:64\n53#6,3:66\n53#6,3:71\n57#7:60\n61#7:63\n23#8:62\n33#9:65\n34#10,2:69\n85#11:74\n*S KotlinDebug\n*F\n+ 1 CardFocus.kt\ncom/darkdeveloper/kawaiianimes/ui/components/CardFocusKt\n*L\n26#1:48\n30#1:49,6\n33#1:55\n36#1:56\n36#1:57,3\n37#1:61\n37#1:64\n37#1:66,3\n38#1:71,3\n37#1:60\n37#1:63\n37#1:62\n37#1:65\n38#1:69,2\n27#1:74\n*E\n"})
public final class CardFocusKt {
    private static final ProvidableCompositionLocal<Boolean> LocalCardFocused = CompositionLocalKt.staticCompositionLocalOf(CardFocusKt::LocalCardFocused$lambda$0);
    private static final float RING_WIDTH_DP = 2.5f;
    private static final float GLOW_NEAR_DP = 5.0f;
    private static final float GLOW_FAR_DP = 9.0f;

    public static final ProvidableCompositionLocal<Boolean> getLocalCardFocused() {
        return LocalCardFocused;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @FunctionKeyMeta(key=-527562706, startOffset=865, endOffset=1780)
    public static final Modifier cardFocusRing-ziNgDLE(Modifier $this$cardFocusRing_u2dziNgDLE, float cornerRadius, Composer $composer, int $changed) {
        void var2_3;
        Object object;
        Modifier modifier;
        void var3_4;
        Modifier $this$cache$iv;
        Object this_$iv22;
        Intrinsics.checkNotNullParameter((Object)$this$cardFocusRing_u2dziNgDLE, (String)"$this$cardFocusRing");
        $composer.startReplaceGroup(-527562706);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart((int)-527562706, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.cardFocusRing (CardFocus.kt:24)");
        }
        CompositionLocal compositionLocal = (CompositionLocal)LocalCardFocused;
        Composer composer = $composer;
        boolean this_$iv22 = (Boolean)(this_$iv22 = composer.consume((CompositionLocal)this_$iv22));
        State progress$delegate = AnimateAsStateKt.animateFloatAsState((float)(this_$iv22 ? 1.0f : 0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)180, (int)0, null, (int)6, null)), (float)0.0f, (String)"cardFocusRing", null, (Composer)$composer, (int)3120, (int)20);
        long color = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
        if (CardFocusKt.cardFocusRing_ziNgDLE$lambda$0((State<Float>)progress$delegate) <= 0.0f) {
            $composer.endReplaceGroup();
            return $this$cardFocusRing_u2dziNgDLE;
        }
        Modifier modifier2 = $this$cardFocusRing_u2dziNgDLE;
        $this$cardFocusRing_u2dziNgDLE = $composer;
        boolean invalid$iv = (($changed & 0x70 ^ 0x30) > 32 && $composer.changed(cornerRadius) || ($changed & 0x30) == 32) | $composer.changed(color) | $composer.changed((Object)progress$delegate);
        Object it$iv = $this$cache$iv.rememberedValue();
        if (var3_4 != false || it$iv == Composer.Companion.getEmpty()) {
            void var1_2;
            Modifier modifier3;
            modifier2 = modifier3 = modifier2;
            Function1 value$iv = arg_0 -> CardFocusKt.cardFocusRing_ziNgDLE$lambda$1$0(cornerRadius, color, progress$delegate, arg_0);
            modifier.updateRememberedValue((Object)value$iv);
            object = var1_2;
        } else {
            object = it$iv;
        }
        Function1 function1 = (Function1)object;
        modifier = DrawModifierKt.drawBehind((Modifier)modifier2, (Function1)function1);
        var2_3.endReplaceGroup();
        return modifier;
    }

    /*
     * WARNING - void declaration
     */
    private static final void cardFocusRing_ziNgDLE$lambda$1$0$outline(DrawScope $this_drawBehind, long color, float radius, State<Float> progress$delegate, float widthDp, float alpha) {
        void var1_1;
        void var3_2;
        void width$iv;
        DrawScope drawScope;
        void val1$iv$iv322;
        void x$iv22;
        float f = widthDp;
        float width = $this_drawBehind.toPx-0680j_4(Dp.constructor-impl((float)(f + 0.0f)));
        f = -width / 2.0f;
        float y$iv = -width / 2.0f;
        void var11_12 = x$iv22;
        float val2$iv$iv22 = y$iv;
        long v1$iv$iv22 = Float.floatToRawIntBits((float)val1$iv$iv322);
        long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv22);
        long l = Offset.constructor-impl((long)(v1$iv$iv22 << 32 | v2$iv$iv & 0xFFFFFFFFL));
        long val1$iv$iv322 = x$iv22 = $this_drawBehind.getSize-NH-jbRc();
        int v1$iv$iv22 = (int)(x$iv22 >> 32);
        float x$iv22 = Float.intBitsToFloat(v1$iv$iv22) + width;
        long val2$iv$iv22 = y$iv = drawScope.getSize-NH-jbRc();
        int n = (int)y$iv;
        float height$iv = Float.intBitsToFloat(n) + width;
        float val1$iv$iv322 = width$iv;
        float val2$iv$iv = height$iv;
        long v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv322);
        v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
        long l2 = Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
        x$iv22 = var3_2 + width / 2.0f;
        void y$iv2 = x$iv22;
        val1$iv$iv322 = x$iv22;
        val2$iv$iv = y$iv2;
        v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv322);
        v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
        DrawScope.drawRoundRect-u-Aw5IA$default((DrawScope)$this_drawBehind, (long)Color.copy-wmQWz5c$default((long)var1_1, (float)(alpha * CardFocusKt.cardFocusRing_ziNgDLE$lambda$0(progress$delegate)), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)l, (long)l2, (long)CornerRadius.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (DrawStyle)((DrawStyle)new Stroke(width, 0.0f, 0, 0, null, 30, null)), (float)0.0f, null, (int)0, (int)224, null);
    }

    private static final float cardFocusRing_ziNgDLE$lambda$0(State<Float> $progress$delegate) {
        State<Float> state2 = $progress$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final boolean LocalCardFocused$lambda$0() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit cardFocusRing_ziNgDLE$lambda$1$0(float $cornerRadius, long $color, State $progress$delegate, DrawScope $this$drawBehind) {
        void var3_2;
        float f;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$drawBehind, (String)"$this$drawBehind");
        float radius = $this$drawBehind.toPx-0680j_4($cornerRadius);
        CardFocusKt.cardFocusRing_ziNgDLE$lambda$1$0$outline($this$drawBehind, $color, radius, (State<Float>)$progress$delegate, 9.0f, 0.14f);
        CardFocusKt.cardFocusRing_ziNgDLE$lambda$1$0$outline($this$drawBehind, $color, radius, (State<Float>)$progress$delegate, 5.0f, 0.28f);
        CardFocusKt.cardFocusRing_ziNgDLE$lambda$1$0$outline($this$drawBehind, (long)var1_1, f, (State<Float>)var3_2, 2.5f, 1.0f);
        return Unit.INSTANCE;
    }
}

