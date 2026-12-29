package com.darkdeveloper.kawaiianimes.ui.components;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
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
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CardFocus.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/CardFocusKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\t\u001a\u00020\n*\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007b\u0002\b\u000f¢\u0006\u0004\b\r\u0010\u000e\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010²\u0006\n\u0010\u0011\u001a\u00020\u0006X\u008a\u0084\u0002"}, d2 = {"LocalCardFocused", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "", "getLocalCardFocused", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "RING_WIDTH_DP", "", "GLOW_NEAR_DP", "GLOW_FAR_DP", "cardFocusRing", "Landroidx/compose/ui/Modifier;", "cornerRadius", "Landroidx/compose/ui/unit/Dp;", "cardFocusRing-ziNgDLE", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "KawaiiAnimesKMP:composeApp", "progress"})
@SourceDebugExtension({"SMAP\nCardFocus.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardFocus.kt\ncom/darkdeveloper/kawaiianimes/ui/components/CardFocusKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 10 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,47:1\n75#2:48\n1047#3,6:49\n154#4:55\n30#5:56\n53#6,3:57\n60#6:61\n70#6:64\n53#6,3:66\n53#6,3:71\n57#7:60\n61#7:63\n23#8:62\n33#9:65\n34#10,2:69\n85#11:74\n*S KotlinDebug\n*F\n+ 1 CardFocus.kt\ncom/darkdeveloper/kawaiianimes/ui/components/CardFocusKt\n*L\n26#1:48\n30#1:49,6\n33#1:55\n36#1:56\n36#1:57,3\n37#1:61\n37#1:64\n37#1:66,3\n38#1:71,3\n37#1:60\n37#1:63\n37#1:62\n37#1:65\n38#1:69,2\n27#1:74\n*E\n"})
public final class CardFocusKt {
    private static final ProvidableCompositionLocal<Boolean> LocalCardFocused = CompositionLocalKt.staticCompositionLocalOf(CardFocusKt::LocalCardFocused$lambda$0);
    private static final float RING_WIDTH_DP = 2.5f;
    private static final float GLOW_NEAR_DP = 5.0f;
    private static final float GLOW_FAR_DP = 9.0f;

    public static final ProvidableCompositionLocal<Boolean> getLocalCardFocused() {
        return LocalCardFocused;
    }

    private static final boolean LocalCardFocused$lambda$0() {
        return false;
    }

    @FunctionKeyMeta(key = -527562706, startOffset = 865, endOffset = 1780)
    @Composable
    /* JADX INFO: renamed from: cardFocusRing-ziNgDLE, reason: not valid java name */
    public static final Modifier m945cardFocusRingziNgDLE(Modifier $this$cardFocusRing_u2dziNgDLE, float cornerRadius, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$cardFocusRing_u2dziNgDLE, "$this$cardFocusRing");
        $composer.startReplaceGroup(-527562706);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-527562706, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.cardFocusRing (CardFocus.kt:24)");
        }
        CompositionLocal this_$iv = LocalCardFocused;
        State progress$delegate = AnimateAsStateKt.animateFloatAsState(((Boolean) $composer.consume(this_$iv)).booleanValue() ? 1.0f : 0.0f, AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), 0.0f, "cardFocusRing", (Function1) null, $composer, 3120, 20);
        long color = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getPrimary-0d7_KjU();
        if (cardFocusRing_ziNgDLE$lambda$0(progress$delegate) <= 0.0f) {
            $composer.endReplaceGroup();
            return $this$cardFocusRing_u2dziNgDLE;
        }
        Modifier modifier = $this$cardFocusRing_u2dziNgDLE;
        boolean invalid$iv = (((($changed & 112) ^ 48) > 32 && $composer.changed(cornerRadius)) || ($changed & 48) == 32) | $composer.changed(color) | $composer.changed(progress$delegate);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = (v3) -> {
                return cardFocusRing_ziNgDLE$lambda$1$0(r0, r1, r2, v3);
            };
            modifier = modifier;
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        Modifier modifierDrawBehind = DrawModifierKt.drawBehind(modifier, (Function1) obj);
        $composer.endReplaceGroup();
        return modifierDrawBehind;
    }

    private static final float cardFocusRing_ziNgDLE$lambda$0(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit cardFocusRing_ziNgDLE$lambda$1$0(float $cornerRadius, long $color, State $progress$delegate, DrawScope $this$drawBehind) {
        Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
        float radius = $this$drawBehind.toPx-0680j_4($cornerRadius);
        cardFocusRing_ziNgDLE$lambda$1$0$outline($this$drawBehind, $color, radius, $progress$delegate, GLOW_FAR_DP, 0.14f);
        cardFocusRing_ziNgDLE$lambda$1$0$outline($this$drawBehind, $color, radius, $progress$delegate, GLOW_NEAR_DP, 0.28f);
        cardFocusRing_ziNgDLE$lambda$1$0$outline($this$drawBehind, $color, radius, $progress$delegate, RING_WIDTH_DP, 1.0f);
        return Unit.INSTANCE;
    }

    private static final void cardFocusRing_ziNgDLE$lambda$1$0$outline(DrawScope $this_drawBehind, long color, float radius, State<Float> state, float widthDp, float alpha) {
        float width = $this_drawBehind.toPx-0680j_4(Dp.constructor-impl(widthDp + 0.0f));
        long j = Color.copy-wmQWz5c$default(color, alpha * cardFocusRing_ziNgDLE$lambda$0(state), 0.0f, 0.0f, 0.0f, 14, (Object) null);
        float y$iv = (-width) / 2.0f;
        long v1$iv$iv = Float.floatToRawIntBits((-width) / 2.0f);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        long j2 = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        float width$iv = Float.intBitsToFloat((int) ($this_drawBehind.getSize-NH-jbRc() >> 32)) + width;
        float height$iv = Float.intBitsToFloat((int) $this_drawBehind.getSize-NH-jbRc()) + width;
        long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
        long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
        long j3 = Size.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
        float x$iv = radius + (width / 2.0f);
        long v1$iv$iv3 = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv3 = Float.floatToRawIntBits(x$iv);
        DrawScope.drawRoundRect-u-Aw5IA$default($this_drawBehind, j, j2, j3, CornerRadius.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), new Stroke(width, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), 0.0f, (ColorFilter) null, 0, 224, (Object) null);
    }
}
