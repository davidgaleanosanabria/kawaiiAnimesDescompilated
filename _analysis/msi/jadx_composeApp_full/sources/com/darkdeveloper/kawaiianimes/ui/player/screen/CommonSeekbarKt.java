package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.FloatState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.theme.Dimens;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CommonSeekbar.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a\u0087\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u0011\u001aE\u0010\u0016\u001a\u00020\u0001*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u001a\u001a\u00020\u0007H\u0007b\u0002\b\u0012b\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\u0002\u0010\u001b\u001a\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0003H\u0000¨\u0006\u001e²\u0006\n\u0010\u001f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\u0010X\u008a\u008e\u0002²\u0006\u0016\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\tX\u008a\u0084\u0002²\u0006\u0016\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\tX\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020%X\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020(X\u008a\u008e\u0002"}, d2 = {"CommonSeekbar", "", "positionMs", "", "durationMs", "bufferedPositionMs", "selectedLanguage", "", "onSeekTo", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "showPointerTime", "", "onScrubbingChanged", "controlScale", "", "(JJJLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;FLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SeekTargetTime", "Landroidx/compose/foundation/layout/BoxScope;", "targetMs", "barWidthPx", "label", "(Landroidx/compose/foundation/layout/BoxScope;JJFLjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "formatDuration", "ms", "KawaiiAnimesKMP:composeApp", "isDragging", "dragValue", "hoveredFraction", "seek", "notifyScrubbing", "trackHeight", "Landroidx/compose/ui/unit/Dp;", "thumbSize", "labelSize", "Landroidx/compose/ui/unit/IntSize;"})
@SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 10 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 14 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 15 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 16 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 17 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,271:1\n1047#2,6:272\n1047#2,6:278\n1047#2,6:284\n1047#2,6:290\n1047#2,6:296\n1047#2,6:308\n1047#2,6:349\n1047#2,6:355\n1047#2,6:361\n1047#2,6:367\n1047#2,6:492\n1047#2,6:498\n1047#2,6:504\n82#3:302\n82#3:303\n61#3:305\n61#3:307\n85#3:346\n61#3:348\n75#3:404\n75#3:442\n64#3:443\n64#3:445\n142#4:304\n142#4:306\n142#4:347\n142#4:444\n142#4:452\n142#4:510\n142#4:511\n142#4:544\n87#5:314\n84#5,9:315\n94#5:491\n81#6,6:324\n88#6,6:339\n81#6,6:382\n88#6,6:397\n81#6,6:415\n88#6,6:430\n96#6:439\n96#6:448\n81#6,6:462\n88#6,6:477\n96#6:486\n96#6:490\n402#7,9:330\n411#7:345\n402#7,9:388\n411#7:403\n402#7,9:421\n411#7,3:436\n412#7,2:446\n402#7,9:468\n411#7,3:483\n412#7,2:488\n70#8:373\n68#8,8:374\n70#8:405\n67#8,9:406\n77#8:440\n77#8:449\n75#9:441\n152#10,2:450\n99#11:453\n97#11,8:454\n106#11:487\n85#12:512\n117#12,2:513\n85#12:518\n117#12,2:519\n85#12:521\n85#12:522\n85#12:523\n85#12:524\n85#12:528\n117#12,2:529\n80#13:515\n113#13,2:516\n80#13:525\n113#13,2:526\n237#14,5:531\n55#15:536\n55#15:538\n55#15:540\n60#15:542\n85#16:537\n85#16:539\n85#16:541\n90#16:543\n80#16:546\n32#17:545\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt\n*L\n69#1:272,6\n74#1:278,6\n75#1:284,6\n76#1:290,6\n79#1:296,6\n106#1:308,6\n113#1:349,6\n117#1:355,6\n134#1:361,6\n143#1:367,6\n238#1:492,6\n245#1:498,6\n246#1:504,6\n97#1:302\n98#1:303\n100#1:305\n101#1:307\n112#1:346\n112#1:348\n177#1:404\n207#1:442\n207#1:443\n208#1:445\n100#1:304\n101#1:306\n112#1:347\n208#1:444\n219#1:452\n251#1:510\n252#1:511\n249#1:544\n108#1:314\n108#1:315,9\n108#1:491\n108#1:324,6\n108#1:339,6\n109#1:382,6\n109#1:397,6\n173#1:415,6\n173#1:430,6\n173#1:439\n109#1:448\n218#1:462,6\n218#1:477,6\n218#1:486\n108#1:490\n108#1:330,9\n108#1:345\n109#1:388,9\n109#1:403\n173#1:421,9\n173#1:436,3\n109#1:446,2\n218#1:468,9\n218#1:483,3\n108#1:488,2\n109#1:373\n109#1:374,8\n173#1:405\n173#1:406,9\n173#1:440\n109#1:449\n206#1:441\n217#1:450,2\n218#1:453\n218#1:454,8\n218#1:487\n74#1:512\n74#1:513,2\n76#1:518\n76#1:519,2\n77#1:521\n78#1:522\n100#1:523\n101#1:524\n238#1:528\n238#1:529,2\n75#1:515\n75#1:516,2\n106#1:525\n106#1:526,2\n80#1:531,5\n114#1:536\n247#1:538\n248#1:540\n249#1:542\n114#1:537\n247#1:539\n248#1:541\n249#1:543\n249#1:546\n249#1:545\n*E\n"})
public final class CommonSeekbarKt {
    private static final Unit CommonSeekbar$lambda$19(long $positionMs, long $durationMs, long $bufferedPositionMs, String $selectedLanguage, Function1 $onSeekTo, Modifier $modifier, boolean $showPointerTime, Function1 $onScrubbingChanged, float $controlScale, int $$changed, int $$default, Composer $composer, int $force) {
        CommonSeekbar($positionMs, $durationMs, $bufferedPositionMs, $selectedLanguage, $onSeekTo, $modifier, $showPointerTime, $onScrubbingChanged, $controlScale, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SeekTargetTime$lambda$0(BoxScope $this_SeekTargetTime, long $targetMs, long $durationMs, float $barWidthPx, String $label, int $$changed, int $$default, Composer $composer, int $force) {
        SeekTargetTime($this_SeekTargetTime, $targetMs, $durationMs, $barWidthPx, $label, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SeekTargetTime$lambda$6(BoxScope $this_SeekTargetTime, long $targetMs, long $durationMs, float $barWidthPx, String $label, int $$changed, int $$default, Composer $composer, int $force) {
        SeekTargetTime($this_SeekTargetTime, $targetMs, $durationMs, $barWidthPx, $label, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CommonSeekbar$lambda$0$0(boolean it) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0208  */
    /* JADX WARN: Code duplicated, block: B:104:0x0223  */
    /* JADX WARN: Code duplicated, block: B:107:0x023e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0257  */
    /* JADX WARN: Code duplicated, block: B:111:0x0277  */
    /* JADX WARN: Code duplicated, block: B:112:0x028b  */
    /* JADX WARN: Code duplicated, block: B:115:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:119:0x030e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0319  */
    /* JADX WARN: Code duplicated, block: B:125:0x0351  */
    /* JADX WARN: Code duplicated, block: B:126:0x0359  */
    /* JADX WARN: Code duplicated, block: B:128:0x035f  */
    /* JADX WARN: Code duplicated, block: B:129:0x036c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0375  */
    /* JADX WARN: Code duplicated, block: B:133:0x0383  */
    /* JADX WARN: Code duplicated, block: B:136:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:141:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:144:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:145:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:148:0x041f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0427  */
    /* JADX WARN: Code duplicated, block: B:152:0x0490  */
    /* JADX WARN: Code duplicated, block: B:153:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:156:0x052a  */
    /* JADX WARN: Code duplicated, block: B:159:0x053e  */
    /* JADX WARN: Code duplicated, block: B:160:0x054a  */
    /* JADX WARN: Code duplicated, block: B:163:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:164:0x0608  */
    /* JADX WARN: Code duplicated, block: B:167:0x0618  */
    /* JADX WARN: Code duplicated, block: B:169:0x0640  */
    /* JADX WARN: Code duplicated, block: B:170:0x066c  */
    /* JADX WARN: Code duplicated, block: B:172:0x0685  */
    /* JADX WARN: Code duplicated, block: B:175:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:176:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:179:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:181:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:185:0x0722  */
    /* JADX WARN: Code duplicated, block: B:186:0x0726  */
    /* JADX WARN: Code duplicated, block: B:189:0x074b  */
    /* JADX WARN: Code duplicated, block: B:191:0x0756  */
    /* JADX WARN: Code duplicated, block: B:195:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:198:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:199:0x0806  */
    /* JADX WARN: Code duplicated, block: B:202:0x086d  */
    /* JADX WARN: Code duplicated, block: B:203:0x0878  */
    /* JADX WARN: Code duplicated, block: B:206:0x0883  */
    /* JADX WARN: Code duplicated, block: B:209:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:212:0x0959  */
    /* JADX WARN: Code duplicated, block: B:215:0x096d  */
    /* JADX WARN: Code duplicated, block: B:216:0x0979  */
    /* JADX WARN: Code duplicated, block: B:219:0x09de  */
    /* JADX WARN: Code duplicated, block: B:220:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:223:0x0a27  */
    /* JADX WARN: Code duplicated, block: B:224:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:227:0x0a77  */
    /* JADX WARN: Code duplicated, block: B:229:0x0a7f  */
    /* JADX WARN: Code duplicated, block: B:233:0x0c14  */
    /* JADX WARN: Code duplicated, block: B:236:0x0c28  */
    /* JADX WARN: Code duplicated, block: B:237:0x0c34  */
    /* JADX WARN: Code duplicated, block: B:241:0x0d00  */
    /* JADX WARN: Code duplicated, block: B:244:0x0d15  */
    /* JADX WARN: Code duplicated, block: B:247:0x0d35 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:50:0x0100  */
    /* JADX WARN: Code duplicated, block: B:52:0x0108  */
    /* JADX WARN: Code duplicated, block: B:54:0x0116  */
    /* JADX WARN: Code duplicated, block: B:55:0x011b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    /* JADX WARN: Code duplicated, block: B:60:0x0130  */
    /* JADX WARN: Code duplicated, block: B:62:0x0138  */
    /* JADX WARN: Code duplicated, block: B:64:0x0146  */
    /* JADX WARN: Code duplicated, block: B:65:0x014b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0159  */
    /* JADX WARN: Code duplicated, block: B:70:0x0160  */
    /* JADX WARN: Code duplicated, block: B:72:0x0168  */
    /* JADX WARN: Code duplicated, block: B:74:0x0176  */
    /* JADX WARN: Code duplicated, block: B:75:0x017b  */
    /* JADX WARN: Code duplicated, block: B:79:0x018c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0190  */
    /* JADX WARN: Code duplicated, block: B:83:0x019d  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ff  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1660489287, startOffset = 2655, endOffset = 9570)
    @Composable
    public static final void CommonSeekbar(long positionMs, final long durationMs, long bufferedPositionMs, String selectedLanguage, Function1<? super Long, Unit> function1, Modifier modifier, boolean showPointerTime, Function1<? super Boolean, Unit> function2, float controlScale, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        AnimeLanguage animeLanguageFromCode;
        Object it$iv;
        Object obj;
        final MutableState isDragging$delegate;
        Object it$iv2;
        Object obj2;
        final MutableFloatState dragValue$delegate;
        Object it$iv3;
        Object obj3;
        final MutableState hoveredFraction$delegate;
        final State seek$delegate;
        final State notifyScrubbing$delegate;
        Unit unit;
        boolean invalid$iv;
        Object obj4;
        float fCoerceIn;
        float progressFraction;
        float fCoerceIn2;
        float bufferedFraction;
        boolean z2;
        boolean active;
        float f;
        float f2;
        State thumbSize$delegate;
        long accentColor;
        long bufferColor;
        Object it$iv4;
        Object obj5;
        MutableFloatState barWidthPx$delegate;
        Function0 factory$iv$iv$iv;
        Modifier modifier2;
        Object it$iv5;
        Object obj6;
        Modifier modifierOnGloballyPositioned;
        Modifier modifier3;
        Modifier modifierThen;
        Long lValueOf;
        boolean z3;
        boolean invalid$iv2;
        Object obj7;
        Modifier modifierPointerInput;
        Long lValueOf2;
        boolean z4;
        boolean invalid$iv3;
        Object obj8;
        Function0 factory$iv$iv$iv2;
        BoxScope $this$CommonSeekbar_u24lambda_u2418_u244;
        Float fCommonSeekbar$lambda$8;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Modifier modifier4;
        Unit unit2;
        Object it$iv6;
        Object obj9;
        Object it$iv7;
        Object obj10;
        Intrinsics.checkNotNullParameter(selectedLanguage, "selectedLanguage");
        Intrinsics.checkNotNullParameter(function1, "onSeekTo");
        Composer $composer2 = $composer.startRestartGroup(-1660489287);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(positionMs) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(durationMs) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(bufferedPositionMs) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(selectedLanguage) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if (($changed & 196608) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 131072 : 65536;
            }
            if ((i & 64) != 0) {
                if (($changed & 1572864) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(showPointerTime)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                }
                if ((i & 128) != 0) {
                    if (($changed & User32.WS_CAPTION) == 0) {
                        i6 = $dirty;
                        if ($composer2.changedInstance(function2)) {
                            i7 = 8388608;
                        } else {
                            i7 = 4194304;
                        }
                    }
                    if ((i & 256) != 0) {
                        if (($changed & 100663296) == 0) {
                            i8 = $dirty;
                            if ($composer2.changed(controlScale)) {
                                i9 = 67108864;
                            } else {
                                i9 = 33554432;
                            }
                        }
                        if (($dirty & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if ($composer2.shouldExecute(z, $dirty & 1)) {
                            $composer2.skipToGroupEnd();
                        } else {
                            if ((i & 32) != 0) {
                                modifier = (Modifier) Modifier.Companion;
                            }
                            if ((i & 64) != 0) {
                                showPointerTime = false;
                            }
                            if ((i & 128) != 0) {
                                it$iv7 = $composer2.rememberedValue();
                                if (it$iv7 == Composer.Companion.getEmpty()) {
                                    Object value$iv = (v0) -> {
                                        return CommonSeekbar$lambda$0$0(v0);
                                    };
                                    $composer2.updateRememberedValue(value$iv);
                                    obj10 = value$iv;
                                } else {
                                    obj10 = it$iv7;
                                }
                                function2 = (Function1) obj10;
                            }
                            if ((i & 256) != 0) {
                                controlScale = 1.0f;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                            }
                            AnimeLanguage.Companion companion = AnimeLanguage.INSTANCE;
                            animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                            if (animeLanguageFromCode == null) {
                                animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                            }
                            AnimeLanguage lang = animeLanguageFromCode;
                            it$iv = $composer2.rememberedValue();
                            if (it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                                $composer2.updateRememberedValue(value$iv2);
                                obj = value$iv2;
                            } else {
                                obj = it$iv;
                            }
                            isDragging$delegate = (MutableState) obj;
                            it$iv2 = $composer2.rememberedValue();
                            if (it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv3 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                                $composer2.updateRememberedValue(value$iv3);
                                obj2 = value$iv3;
                            } else {
                                obj2 = it$iv2;
                            }
                            dragValue$delegate = (MutableFloatState) obj2;
                            it$iv3 = $composer2.rememberedValue();
                            if (it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                                $composer2.updateRememberedValue(value$iv4);
                                obj3 = value$iv4;
                            } else {
                                obj3 = it$iv3;
                            }
                            hoveredFraction$delegate = (MutableState) obj3;
                            seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                            notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                            unit = Unit.INSTANCE;
                            invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                            Object it$iv8 = $composer2.rememberedValue();
                            if (!invalid$iv || it$iv8 == Composer.Companion.getEmpty()) {
                                Object value$iv5 = (v2) -> {
                                    return CommonSeekbar$lambda$12$0(r0, r1, v2);
                                };
                                unit = unit;
                                $composer2.updateRememberedValue(value$iv5);
                                obj4 = value$iv5;
                            } else {
                                obj4 = it$iv8;
                            }
                            EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                            if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                                fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                            } else if (durationMs > 0) {
                                fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                            } else {
                                fCoerceIn = 0.0f;
                            }
                            progressFraction = fCoerceIn;
                            if (durationMs > 0) {
                                fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                            } else {
                                fCoerceIn2 = 0.0f;
                            }
                            bufferedFraction = fCoerceIn2;
                            float arg0$iv = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                            float other$iv = controlScale;
                            float baseTrackHeight = Dp.constructor-impl((arg0$iv * other$iv) + 0.0f);
                            float arg0$iv2 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                            float other$iv2 = controlScale;
                            float baseThumbSize = Dp.constructor-impl((arg0$iv2 * other$iv2) + 0.0f);
                            if (durationMs > 0 || (CommonSeekbar$lambda$8(hoveredFraction$delegate) == null && !CommonSeekbar$lambda$2(isDragging$delegate))) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            active = z2;
                            if (active) {
                                f = Dp.constructor-impl(2.0f);
                            } else {
                                f = Dp.constructor-impl(0.0f);
                            }
                            float other$iv3 = f;
                            State trackHeight$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight + other$iv3 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                            if (active) {
                                f2 = Dp.constructor-impl(4.0f);
                            } else {
                                f2 = Dp.constructor-impl(0.0f);
                            }
                            float other$iv4 = f2;
                            thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize + other$iv4 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                            accentColor = lang.m548getPrimaryColor0d7_KjU();
                            bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            long trackColor = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                            it$iv4 = $composer2.rememberedValue();
                            if (it$iv4 == Composer.Companion.getEmpty()) {
                                Object value$iv6 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                                $composer2.updateRememberedValue(value$iv6);
                                obj5 = value$iv6;
                            } else {
                                obj5 = it$iv4;
                            }
                            barWidthPx$delegate = (MutableFloatState) obj5;
                            Modifier modifier$iv = modifier;
                            int $changed$iv = 14 & ($dirty >> 15);
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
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
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            float arg0$iv3 = Dp.constructor-impl((baseThumbSize * 2.0f) + 0.0f);
                            float other$iv5 = Dp.constructor-impl(8.0f);
                            modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default, Dp.constructor-impl(arg0$iv3 + other$iv5 + 0.0f));
                            it$iv5 = $composer2.rememberedValue();
                            if (it$iv5 == Composer.Companion.getEmpty()) {
                                Object value$iv7 = (v1) -> {
                                    return CommonSeekbar$lambda$18$0$0(r0, v1);
                                };
                                modifier2 = modifier2;
                                $composer2.updateRememberedValue(value$iv7);
                                obj6 = value$iv7;
                            } else {
                                obj6 = it$iv5;
                            }
                            modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                            if (showPointerTime) {
                                $composer2.startReplaceGroup(-655884265);
                                $composer2.endReplaceGroup();
                                modifier3 = Modifier.Companion;
                            } else {
                                $composer2.startReplaceGroup(-655912055);
                                modifier4 = Modifier.Companion;
                                unit2 = Unit.INSTANCE;
                                it$iv6 = $composer2.rememberedValue();
                                if (it$iv6 == Composer.Companion.getEmpty()) {
                                    Object value$iv8 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                                        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                                        /* JADX INFO: compiled from: CommonSeekbar.kt */
                                        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                                        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                                        @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                                        @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                                        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                            private int label;
                                            private /* synthetic */ Object L$0;
                                            private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                                super(2, continuation);
                                                this.$hoveredFraction$delegate = mutableState;
                                            }

                                            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                                Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                                anonymousClass1.L$0 = value;
                                                return anonymousClass1;
                                            }

                                            private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                            }

                                            /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                            /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                            /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                                                */
                                            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                                /*
                                                    Method dump skipped, instruction units count: 295
                                                    To view this dump add '--comments-level debug' option
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                            }

                                            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                                return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                            }
                                        }

                                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                            Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                            return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                                        }
                                    };
                                    modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                                    modifier4 = modifier4;
                                    unit2 = unit2;
                                    $composer2.updateRememberedValue(value$iv8);
                                    obj9 = value$iv8;
                                } else {
                                    obj9 = it$iv6;
                                }
                                Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                                $composer2.endReplaceGroup();
                                modifier3 = modifierPointerInput2;
                            }
                            modifierThen = modifierOnGloballyPositioned.then(modifier3);
                            lValueOf = Long.valueOf(durationMs);
                            if (($dirty & 112) == 32) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                            Object it$iv9 = $composer2.rememberedValue();
                            if (!invalid$iv2 || it$iv9 == Composer.Companion.getEmpty()) {
                                Object value$iv9 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                        if (durationMs <= 0) {
                                            return Unit.INSTANCE;
                                        }
                                        long j = durationMs;
                                        State<Function1<Long, Unit>> state = seek$delegate;
                                        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                            return invoke$lambda$0(r4, r5, r6, v3);
                                        }, continuation, 7, (Object) null);
                                        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                                    }

                                    /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                                    private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                        ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                        $this_pointerInput.getSize-YbymL2g();
                                        float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                        CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                        return Unit.INSTANCE;
                                    }
                                };
                                modifierThen = modifierThen;
                                lValueOf = lValueOf;
                                $composer2.updateRememberedValue(value$iv9);
                                obj7 = value$iv9;
                            } else {
                                obj7 = it$iv9;
                            }
                            modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                            lValueOf2 = Long.valueOf(durationMs);
                            if (($dirty & 112) == 32) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                            Object it$iv10 = $composer2.rememberedValue();
                            if (!invalid$iv3 || it$iv10 == Composer.Companion.getEmpty()) {
                                Object value$iv10 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                        if (durationMs <= 0) {
                                            return Unit.INSTANCE;
                                        }
                                        MutableState<Boolean> mutableState = isDragging$delegate;
                                        MutableFloatState mutableFloatState = dragValue$delegate;
                                        State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                        Function1 function3 = (v4) -> {
                                            return invoke$lambda$0(r1, r2, r3, r4, v4);
                                        };
                                        long j = durationMs;
                                        MutableState<Boolean> mutableState2 = isDragging$delegate;
                                        State<Function1<Long, Unit>> state2 = seek$delegate;
                                        MutableFloatState mutableFloatState2 = dragValue$delegate;
                                        State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                        Function0 function0 = () -> {
                                            return invoke$lambda$1(r2, r3, r4, r5, r6);
                                        };
                                        MutableState<Boolean> mutableState3 = isDragging$delegate;
                                        State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                        Function0 function4 = () -> {
                                            return invoke$lambda$2(r3, r4);
                                        };
                                        MutableFloatState mutableFloatState3 = dragValue$delegate;
                                        Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function3, function0, function4, (v2, v3) -> {
                                            return invoke$lambda$3(r4, r5, v2, v3);
                                        }, continuation);
                                        return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                        $isDragging$delegate.setValue(Boolean.valueOf(true));
                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                        $this_pointerInput.getSize-YbymL2g();
                                        mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                        CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                        return Unit.INSTANCE;
                                    }

                                    private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                        $isDragging$delegate.setValue(Boolean.valueOf(false));
                                        CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                        CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                        return Unit.INSTANCE;
                                    }

                                    private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                        $isDragging$delegate.setValue(Boolean.valueOf(false));
                                        CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f3) {
                                        Intrinsics.checkNotNullParameter(change, "change");
                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                        $this_pointerInput.getSize-YbymL2g();
                                        mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                        return Unit.INSTANCE;
                                    }
                                };
                                modifierPointerInput = modifierPointerInput;
                                lValueOf2 = lValueOf2;
                                $composer2.updateRememberedValue(value$iv10);
                                obj8 = value$iv10;
                            } else {
                                obj8 = it$iv10;
                            }
                            Modifier modifier$iv2 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
                            $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                            if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                                fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                            } else {
                                fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                            }
                            Float previewFraction = fCommonSeekbar$lambda$8;
                            if (fCommonSeekbar$lambda$8 != null || durationMs <= 0) {
                                $composer2.startReplaceGroup(-1280948467);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(-1281055138);
                                SeekTargetTime($this$CommonSeekbar_u24lambda_u2418_u244, (long) (previewFraction.floatValue() * durationMs), durationMs, CommonSeekbar$lambda$16(barWidthPx$delegate), null, $composer2, 6 | (896 & ($dirty << 3)), 8);
                                $composer2.endReplaceGroup();
                            }
                            Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate) / 2.0f) + 0.0f))), trackColor, (Shape) null, 2, (Object) null);
                            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                $composer2.createNode(factory$iv$iv$iv3);
                            } else {
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                            BoxScope boxScope = BoxScopeInstance.INSTANCE;
                            if (bufferedFraction > 0.0f) {
                                $composer2.startReplaceGroup(7859431);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(7600922);
                                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                                $composer2.endReplaceGroup();
                            }
                            if (progressFraction > 0.0f) {
                                $composer2.startReplaceGroup(8197703);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(7939194);
                                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                                $composer2.endReplaceGroup();
                            }
                            $composer2.endNode();
                            if (progressFraction > 0.0f && !CommonSeekbar$lambda$2(isDragging$delegate)) {
                                $composer2.startReplaceGroup(-1279284883);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(-1279874937);
                                Modifier modifierAlign = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                                CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
                                Density $this$CommonSeekbar_u24lambda_u2418_u244_u241 = (Density) $composer2.consume(this_$iv);
                                float arg0$iv4 = $this$CommonSeekbar_u24lambda_u2418_u244_u241.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                                float other$iv6 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                                Dp dp = Dp.box-impl(Dp.constructor-impl((arg0$iv4 - other$iv6) + 0.0f));
                                Dp dp2 = Dp.box-impl(Dp.constructor-impl(0.0f));
                                float arg0$iv5 = $this$CommonSeekbar_u24lambda_u2418_u244_u241.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                                float other$iv7 = CommonSeekbar$lambda$14(thumbSize$delegate);
                                BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign, Dp.box-impl(RangesKt.coerceIn(dp, dp2, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv5 - other$iv7) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                                $composer2.endReplaceGroup();
                            }
                            $composer2.endNode();
                            long arg0$iv6 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                            float other$iv8 = controlScale;
                            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv6);
                            long timeSize = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv6), TextUnit.getValue-impl(arg0$iv6) * other$iv8);
                            Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
                            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 6);
                            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                $composer2.createNode(factory$iv$iv$iv4);
                            } else {
                                $composer2.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                            RowScope rowScope = RowScopeInstance.INSTANCE;
                            TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                            TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                            $composer2.endNode();
                            $composer2.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                            }
                        }
                        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            Modifier modifier5 = modifier;
                            boolean z5 = showPointerTime;
                            Function1<? super Boolean, Unit> function3 = function2;
                            float f3 = controlScale;
                            scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                                return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                            });
                        }
                    }
                    i8 = $dirty;
                    i9 = 100663296;
                    $dirty = i8 | i9;
                    if (($dirty & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            showPointerTime = false;
                        }
                        if ((i & 128) != 0) {
                            it$iv7 = $composer2.rememberedValue();
                            if (it$iv7 == Composer.Companion.getEmpty()) {
                                Object value$iv11 = (v0) -> {
                                    return CommonSeekbar$lambda$0$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv11);
                                obj10 = value$iv11;
                            } else {
                                obj10 = it$iv7;
                            }
                            function2 = (Function1) obj10;
                        }
                        if ((i & 256) != 0) {
                            controlScale = 1.0f;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                        }
                        AnimeLanguage.Companion companion2 = AnimeLanguage.INSTANCE;
                        animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                        if (animeLanguageFromCode == null) {
                            animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                        }
                        AnimeLanguage lang2 = animeLanguageFromCode;
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv12 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv12);
                            obj = value$iv12;
                        } else {
                            obj = it$iv;
                        }
                        isDragging$delegate = (MutableState) obj;
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv13 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                            $composer2.updateRememberedValue(value$iv13);
                            obj2 = value$iv13;
                        } else {
                            obj2 = it$iv2;
                        }
                        dragValue$delegate = (MutableFloatState) obj2;
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv14 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv14);
                            obj3 = value$iv14;
                        } else {
                            obj3 = it$iv3;
                        }
                        hoveredFraction$delegate = (MutableState) obj3;
                        seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                        notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                        unit = Unit.INSTANCE;
                        invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                        Object it$iv11 = $composer2.rememberedValue();
                        if (!invalid$iv) {
                            Object value$iv15 = (v2) -> {
                                return CommonSeekbar$lambda$12$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv15);
                            obj4 = value$iv15;
                        } else {
                            Object value$iv16 = (v2) -> {
                                return CommonSeekbar$lambda$12$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv16);
                            obj4 = value$iv16;
                        }
                        EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                        if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                            fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                        } else if (durationMs > 0) {
                            fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                        } else {
                            fCoerceIn = 0.0f;
                        }
                        progressFraction = fCoerceIn;
                        if (durationMs > 0) {
                            fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                        } else {
                            fCoerceIn2 = 0.0f;
                        }
                        bufferedFraction = fCoerceIn2;
                        float arg0$iv7 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                        float other$iv9 = controlScale;
                        float baseTrackHeight2 = Dp.constructor-impl((arg0$iv7 * other$iv9) + 0.0f);
                        float arg0$iv8 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                        float other$iv10 = controlScale;
                        float baseThumbSize2 = Dp.constructor-impl((arg0$iv8 * other$iv10) + 0.0f);
                        if (durationMs > 0) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        active = z2;
                        if (active) {
                            f = Dp.constructor-impl(2.0f);
                        } else {
                            f = Dp.constructor-impl(0.0f);
                        }
                        float other$iv11 = f;
                        State trackHeight$delegate2 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight2 + other$iv11 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                        if (active) {
                            f2 = Dp.constructor-impl(4.0f);
                        } else {
                            f2 = Dp.constructor-impl(0.0f);
                        }
                        float other$iv12 = f2;
                        thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize2 + other$iv12 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                        accentColor = lang2.m548getPrimaryColor0d7_KjU();
                        bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        long trackColor2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv17 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                            $composer2.updateRememberedValue(value$iv17);
                            obj5 = value$iv17;
                        } else {
                            obj5 = it$iv4;
                        }
                        barWidthPx$delegate = (MutableFloatState) obj5;
                        Modifier modifier$iv5 = modifier;
                        int $changed$iv2 = 14 & ($dirty >> 15);
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, (14 & ($changed$iv2 >> 3)) | (112 & ($changed$iv2 >> 3)));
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
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        float arg0$iv9 = Dp.constructor-impl((baseThumbSize2 * 2.0f) + 0.0f);
                        float other$iv13 = Dp.constructor-impl(8.0f);
                        modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default2, Dp.constructor-impl(arg0$iv9 + other$iv13 + 0.0f));
                        it$iv5 = $composer2.rememberedValue();
                        if (it$iv5 == Composer.Companion.getEmpty()) {
                            Object value$iv18 = (v1) -> {
                                return CommonSeekbar$lambda$18$0$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv18);
                            obj6 = value$iv18;
                        } else {
                            obj6 = it$iv5;
                        }
                        modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                        if (showPointerTime) {
                            $composer2.startReplaceGroup(-655884265);
                            $composer2.endReplaceGroup();
                            modifier3 = Modifier.Companion;
                        } else {
                            $composer2.startReplaceGroup(-655912055);
                            modifier4 = Modifier.Companion;
                            unit2 = Unit.INSTANCE;
                            it$iv6 = $composer2.rememberedValue();
                            if (it$iv6 == Composer.Companion.getEmpty()) {
                                Object value$iv19 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                                    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: CommonSeekbar.kt */
                                    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                                    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                                    @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                                    @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                                    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                        private int label;
                                        private /* synthetic */ Object L$0;
                                        private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$hoveredFraction$delegate = mutableState;
                                        }

                                        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                            Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                            anonymousClass1.L$0 = value;
                                            return anonymousClass1;
                                        }

                                        private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                        /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                        /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                            */
                                        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                            /*
                                                Method dump skipped, instruction units count: 295
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                        }

                                        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                            return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                        }
                                    }

                                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                        Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                        return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                                    }
                                };
                                modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                                modifier4 = modifier4;
                                unit2 = unit2;
                                $composer2.updateRememberedValue(value$iv19);
                                obj9 = value$iv19;
                            } else {
                                obj9 = it$iv6;
                            }
                            Modifier modifierPointerInput3 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                            $composer2.endReplaceGroup();
                            modifier3 = modifierPointerInput3;
                        }
                        modifierThen = modifierOnGloballyPositioned.then(modifier3);
                        lValueOf = Long.valueOf(durationMs);
                        if (($dirty & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                        Object it$iv12 = $composer2.rememberedValue();
                        if (!invalid$iv2) {
                            Object value$iv20 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    long j = durationMs;
                                    State<Function1<Long, Unit>> state = seek$delegate;
                                    Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                        return invoke$lambda$0(r4, r5, r6, v3);
                                    }, continuation, 7, (Object) null);
                                    return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                                }

                                /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                    ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierThen = modifierThen;
                            lValueOf = lValueOf;
                            $composer2.updateRememberedValue(value$iv20);
                            obj7 = value$iv20;
                        } else {
                            Object value$iv21 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    long j = durationMs;
                                    State<Function1<Long, Unit>> state = seek$delegate;
                                    Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                        return invoke$lambda$0(r4, r5, r6, v3);
                                    }, continuation, 7, (Object) null);
                                    return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                                }

                                /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                    ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierThen = modifierThen;
                            lValueOf = lValueOf;
                            $composer2.updateRememberedValue(value$iv21);
                            obj7 = value$iv21;
                        }
                        modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                        lValueOf2 = Long.valueOf(durationMs);
                        if (($dirty & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                        Object it$iv13 = $composer2.rememberedValue();
                        if (!invalid$iv3) {
                            Object value$iv110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    MutableState<Boolean> mutableState = isDragging$delegate;
                                    MutableFloatState mutableFloatState = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                    Function1 function4 = (v4) -> {
                                        return invoke$lambda$0(r1, r2, r3, r4, v4);
                                    };
                                    long j = durationMs;
                                    MutableState<Boolean> mutableState2 = isDragging$delegate;
                                    State<Function1<Long, Unit>> state2 = seek$delegate;
                                    MutableFloatState mutableFloatState2 = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                    Function0 function0 = () -> {
                                        return invoke$lambda$1(r2, r3, r4, r5, r6);
                                    };
                                    MutableState<Boolean> mutableState3 = isDragging$delegate;
                                    State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                    Function0 function5 = () -> {
                                        return invoke$lambda$2(r3, r4);
                                    };
                                    MutableFloatState mutableFloatState3 = dragValue$delegate;
                                    Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function4, function0, function5, (v2, v3) -> {
                                        return invoke$lambda$3(r4, r5, v2, v3);
                                    }, continuation);
                                    return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(true));
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f4) {
                                    Intrinsics.checkNotNullParameter(change, "change");
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierPointerInput = modifierPointerInput;
                            lValueOf2 = lValueOf2;
                            $composer2.updateRememberedValue(value$iv110);
                            obj8 = value$iv110;
                        } else {
                            Object value$iv111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    MutableState<Boolean> mutableState = isDragging$delegate;
                                    MutableFloatState mutableFloatState = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                    Function1 function4 = (v4) -> {
                                        return invoke$lambda$0(r1, r2, r3, r4, v4);
                                    };
                                    long j = durationMs;
                                    MutableState<Boolean> mutableState2 = isDragging$delegate;
                                    State<Function1<Long, Unit>> state2 = seek$delegate;
                                    MutableFloatState mutableFloatState2 = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                    Function0 function0 = () -> {
                                        return invoke$lambda$1(r2, r3, r4, r5, r6);
                                    };
                                    MutableState<Boolean> mutableState3 = isDragging$delegate;
                                    State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                    Function0 function5 = () -> {
                                        return invoke$lambda$2(r3, r4);
                                    };
                                    MutableFloatState mutableFloatState3 = dragValue$delegate;
                                    Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function4, function0, function5, (v2, v3) -> {
                                        return invoke$lambda$3(r4, r5, v2, v3);
                                    }, continuation);
                                    return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(true));
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f4) {
                                    Intrinsics.checkNotNullParameter(change, "change");
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierPointerInput = modifierPointerInput;
                            lValueOf2 = lValueOf2;
                            $composer2.updateRememberedValue(value$iv111);
                            obj8 = value$iv111;
                        }
                        Modifier modifier$iv6 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                        Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                        MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                        factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv2);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                        $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                        if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                            fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                        } else {
                            fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                        }
                        Float previewFraction2 = fCommonSeekbar$lambda$8;
                        if (fCommonSeekbar$lambda$8 != null) {
                            $composer2.startReplaceGroup(-1280948467);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1280948467);
                            $composer2.endReplaceGroup();
                        }
                        Modifier modifier$iv7 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate2)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate2) / 2.0f) + 0.0f))), trackColor2, (Shape) null, 2, (Object) null);
                        MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
                        factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv3);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        if (bufferedFraction > 0.0f) {
                            $composer2.startReplaceGroup(7859431);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(7600922);
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        if (progressFraction > 0.0f) {
                            $composer2.startReplaceGroup(8197703);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(7939194);
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        if (progressFraction > 0.0f) {
                            $composer2.startReplaceGroup(-1279874937);
                            Modifier modifierAlign2 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                            CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalDensity();
                            Density $this$CommonSeekbar_u24lambda_u2418_u244_u242 = (Density) $composer2.consume(this_$iv2);
                            float arg0$iv10 = $this$CommonSeekbar_u24lambda_u2418_u244_u242.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                            float other$iv14 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                            Dp dp3 = Dp.box-impl(Dp.constructor-impl((arg0$iv10 - other$iv14) + 0.0f));
                            Dp dp4 = Dp.box-impl(Dp.constructor-impl(0.0f));
                            float arg0$iv11 = $this$CommonSeekbar_u24lambda_u2418_u244_u242.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                            float other$iv15 = CommonSeekbar$lambda$14(thumbSize$delegate);
                            BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign2, Dp.box-impl(RangesKt.coerceIn(dp3, dp4, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv11 - other$iv15) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1279874937);
                            Modifier modifierAlign3 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                            CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalDensity();
                            Density $this$CommonSeekbar_u24lambda_u2418_u244_u243 = (Density) $composer2.consume(this_$iv3);
                            float arg0$iv12 = $this$CommonSeekbar_u24lambda_u2418_u244_u243.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                            float other$iv16 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                            Dp dp5 = Dp.box-impl(Dp.constructor-impl((arg0$iv12 - other$iv16) + 0.0f));
                            Dp dp6 = Dp.box-impl(Dp.constructor-impl(0.0f));
                            float arg0$iv13 = $this$CommonSeekbar_u24lambda_u2418_u244_u243.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                            float other$iv17 = CommonSeekbar$lambda$14(thumbSize$delegate);
                            BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign3, Dp.box-impl(RangesKt.coerceIn(dp5, dp6, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv13 - other$iv17) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        long arg0$iv14 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                        float other$iv18 = controlScale;
                        TextUnitKt.checkArithmetic--R2X_6o(arg0$iv14);
                        long timeSize2 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv14), TextUnit.getValue-impl(arg0$iv14) * other$iv18);
                        Modifier modifier$iv8 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 6);
                        int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                        factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv4);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                        TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                        $composer2.endNode();
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier6 = modifier;
                        boolean z6 = showPointerTime;
                        Function1<? super Boolean, Unit> function4 = function2;
                        float f4 = controlScale;
                        scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                            return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                        });
                    }
                }
                i6 = $dirty;
                i7 = User32.WS_CAPTION;
                $dirty = i6 | i7;
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(controlScale)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                    }
                    if (($dirty & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            showPointerTime = false;
                        }
                        if ((i & 128) != 0) {
                            it$iv7 = $composer2.rememberedValue();
                            if (it$iv7 == Composer.Companion.getEmpty()) {
                                Object value$iv112 = (v0) -> {
                                    return CommonSeekbar$lambda$0$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv112);
                                obj10 = value$iv112;
                            } else {
                                obj10 = it$iv7;
                            }
                            function2 = (Function1) obj10;
                        }
                        if ((i & 256) != 0) {
                            controlScale = 1.0f;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                        }
                        AnimeLanguage.Companion companion3 = AnimeLanguage.INSTANCE;
                        animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                        if (animeLanguageFromCode == null) {
                            animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                        }
                        AnimeLanguage lang3 = animeLanguageFromCode;
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv113);
                            obj = value$iv113;
                        } else {
                            obj = it$iv;
                        }
                        isDragging$delegate = (MutableState) obj;
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                            $composer2.updateRememberedValue(value$iv114);
                            obj2 = value$iv114;
                        } else {
                            obj2 = it$iv2;
                        }
                        dragValue$delegate = (MutableFloatState) obj2;
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv115);
                            obj3 = value$iv115;
                        } else {
                            obj3 = it$iv3;
                        }
                        hoveredFraction$delegate = (MutableState) obj3;
                        seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                        notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                        unit = Unit.INSTANCE;
                        invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                        Object it$iv14 = $composer2.rememberedValue();
                        if (!invalid$iv) {
                            Object value$iv116 = (v2) -> {
                                return CommonSeekbar$lambda$12$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv116);
                            obj4 = value$iv116;
                        } else {
                            Object value$iv117 = (v2) -> {
                                return CommonSeekbar$lambda$12$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv117);
                            obj4 = value$iv117;
                        }
                        EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                        if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                            fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                        } else if (durationMs > 0) {
                            fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                        } else {
                            fCoerceIn = 0.0f;
                        }
                        progressFraction = fCoerceIn;
                        if (durationMs > 0) {
                            fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                        } else {
                            fCoerceIn2 = 0.0f;
                        }
                        bufferedFraction = fCoerceIn2;
                        float arg0$iv15 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                        float other$iv19 = controlScale;
                        float baseTrackHeight3 = Dp.constructor-impl((arg0$iv15 * other$iv19) + 0.0f);
                        float arg0$iv16 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                        float other$iv110 = controlScale;
                        float baseThumbSize3 = Dp.constructor-impl((arg0$iv16 * other$iv110) + 0.0f);
                        if (durationMs > 0) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        active = z2;
                        if (active) {
                            f = Dp.constructor-impl(2.0f);
                        } else {
                            f = Dp.constructor-impl(0.0f);
                        }
                        float other$iv111 = f;
                        State trackHeight$delegate3 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight3 + other$iv111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                        if (active) {
                            f2 = Dp.constructor-impl(4.0f);
                        } else {
                            f2 = Dp.constructor-impl(0.0f);
                        }
                        float other$iv112 = f2;
                        thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize3 + other$iv112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                        accentColor = lang3.m548getPrimaryColor0d7_KjU();
                        bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        long trackColor3 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                            $composer2.updateRememberedValue(value$iv118);
                            obj5 = value$iv118;
                        } else {
                            obj5 = it$iv4;
                        }
                        barWidthPx$delegate = (MutableFloatState) obj5;
                        Modifier modifier$iv9 = modifier;
                        int $changed$iv3 = 14 & ($dirty >> 15);
                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, (14 & ($changed$iv3 >> 3)) | (112 & ($changed$iv3 >> 3)));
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
                        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                        Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        float arg0$iv17 = Dp.constructor-impl((baseThumbSize3 * 2.0f) + 0.0f);
                        float other$iv113 = Dp.constructor-impl(8.0f);
                        modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default3, Dp.constructor-impl(arg0$iv17 + other$iv113 + 0.0f));
                        it$iv5 = $composer2.rememberedValue();
                        if (it$iv5 == Composer.Companion.getEmpty()) {
                            Object value$iv119 = (v1) -> {
                                return CommonSeekbar$lambda$18$0$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv119);
                            obj6 = value$iv119;
                        } else {
                            obj6 = it$iv5;
                        }
                        modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                        if (showPointerTime) {
                            $composer2.startReplaceGroup(-655884265);
                            $composer2.endReplaceGroup();
                            modifier3 = Modifier.Companion;
                        } else {
                            $composer2.startReplaceGroup(-655912055);
                            modifier4 = Modifier.Companion;
                            unit2 = Unit.INSTANCE;
                            it$iv6 = $composer2.rememberedValue();
                            if (it$iv6 == Composer.Companion.getEmpty()) {
                                Object value$iv120 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                                    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: CommonSeekbar.kt */
                                    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                                    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                                    @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                                    @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                                    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                        private int label;
                                        private /* synthetic */ Object L$0;
                                        private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$hoveredFraction$delegate = mutableState;
                                        }

                                        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                            Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                            anonymousClass1.L$0 = value;
                                            return anonymousClass1;
                                        }

                                        private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                        /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                        /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                            */
                                        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                            /*
                                                Method dump skipped, instruction units count: 295
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                        }

                                        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                            return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                        }
                                    }

                                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                        Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                        return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                                    }
                                };
                                modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                                modifier4 = modifier4;
                                unit2 = unit2;
                                $composer2.updateRememberedValue(value$iv120);
                                obj9 = value$iv120;
                            } else {
                                obj9 = it$iv6;
                            }
                            Modifier modifierPointerInput4 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                            $composer2.endReplaceGroup();
                            modifier3 = modifierPointerInput4;
                        }
                        modifierThen = modifierOnGloballyPositioned.then(modifier3);
                        lValueOf = Long.valueOf(durationMs);
                        if (($dirty & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                        Object it$iv15 = $composer2.rememberedValue();
                        if (!invalid$iv2) {
                            Object value$iv22 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    long j = durationMs;
                                    State<Function1<Long, Unit>> state = seek$delegate;
                                    Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                        return invoke$lambda$0(r4, r5, r6, v3);
                                    }, continuation, 7, (Object) null);
                                    return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                                }

                                /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                    ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierThen = modifierThen;
                            lValueOf = lValueOf;
                            $composer2.updateRememberedValue(value$iv22);
                            obj7 = value$iv22;
                        } else {
                            Object value$iv23 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    long j = durationMs;
                                    State<Function1<Long, Unit>> state = seek$delegate;
                                    Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                        return invoke$lambda$0(r4, r5, r6, v3);
                                    }, continuation, 7, (Object) null);
                                    return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                                }

                                /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                    ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierThen = modifierThen;
                            lValueOf = lValueOf;
                            $composer2.updateRememberedValue(value$iv23);
                            obj7 = value$iv23;
                        }
                        modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                        lValueOf2 = Long.valueOf(durationMs);
                        if (($dirty & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                        Object it$iv16 = $composer2.rememberedValue();
                        if (!invalid$iv3) {
                            Object value$iv1110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    MutableState<Boolean> mutableState = isDragging$delegate;
                                    MutableFloatState mutableFloatState = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                    Function1 function5 = (v4) -> {
                                        return invoke$lambda$0(r1, r2, r3, r4, v4);
                                    };
                                    long j = durationMs;
                                    MutableState<Boolean> mutableState2 = isDragging$delegate;
                                    State<Function1<Long, Unit>> state2 = seek$delegate;
                                    MutableFloatState mutableFloatState2 = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                    Function0 function0 = () -> {
                                        return invoke$lambda$1(r2, r3, r4, r5, r6);
                                    };
                                    MutableState<Boolean> mutableState3 = isDragging$delegate;
                                    State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                    Function0 function6 = () -> {
                                        return invoke$lambda$2(r3, r4);
                                    };
                                    MutableFloatState mutableFloatState3 = dragValue$delegate;
                                    Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function5, function0, function6, (v2, v3) -> {
                                        return invoke$lambda$3(r4, r5, v2, v3);
                                    }, continuation);
                                    return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(true));
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f5) {
                                    Intrinsics.checkNotNullParameter(change, "change");
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierPointerInput = modifierPointerInput;
                            lValueOf2 = lValueOf2;
                            $composer2.updateRememberedValue(value$iv1110);
                            obj8 = value$iv1110;
                        } else {
                            Object value$iv1111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    MutableState<Boolean> mutableState = isDragging$delegate;
                                    MutableFloatState mutableFloatState = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                    Function1 function5 = (v4) -> {
                                        return invoke$lambda$0(r1, r2, r3, r4, v4);
                                    };
                                    long j = durationMs;
                                    MutableState<Boolean> mutableState2 = isDragging$delegate;
                                    State<Function1<Long, Unit>> state2 = seek$delegate;
                                    MutableFloatState mutableFloatState2 = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                    Function0 function0 = () -> {
                                        return invoke$lambda$1(r2, r3, r4, r5, r6);
                                    };
                                    MutableState<Boolean> mutableState3 = isDragging$delegate;
                                    State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                    Function0 function6 = () -> {
                                        return invoke$lambda$2(r3, r4);
                                    };
                                    MutableFloatState mutableFloatState3 = dragValue$delegate;
                                    Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function5, function0, function6, (v2, v3) -> {
                                        return invoke$lambda$3(r4, r5, v2, v3);
                                    }, continuation);
                                    return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(true));
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f5) {
                                    Intrinsics.checkNotNullParameter(change, "change");
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierPointerInput = modifierPointerInput;
                            lValueOf2 = lValueOf2;
                            $composer2.updateRememberedValue(value$iv1111);
                            obj8 = value$iv1111;
                        }
                        Modifier modifier$iv10 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                        Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                        MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                        int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
                        factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv2);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, Integer.valueOf(compositeKeyHash$iv$iv10), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv10, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                        $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                        if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                            fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                        } else {
                            fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                        }
                        Float previewFraction3 = fCommonSeekbar$lambda$8;
                        if (fCommonSeekbar$lambda$8 != null) {
                            $composer2.startReplaceGroup(-1280948467);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1280948467);
                            $composer2.endReplaceGroup();
                        }
                        Modifier modifier$iv11 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate3)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate3) / 2.0f) + 0.0f))), trackColor3, (Shape) null, 2, (Object) null);
                        MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
                        factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv3);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv11 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, Integer.valueOf(compositeKeyHash$iv$iv11), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                        if (bufferedFraction > 0.0f) {
                            $composer2.startReplaceGroup(7859431);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(7600922);
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        if (progressFraction > 0.0f) {
                            $composer2.startReplaceGroup(8197703);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(7939194);
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        if (progressFraction > 0.0f) {
                            $composer2.startReplaceGroup(-1279874937);
                            Modifier modifierAlign4 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                            CompositionLocal this_$iv4 = CompositionLocalsKt.getLocalDensity();
                            Density $this$CommonSeekbar_u24lambda_u2418_u244_u244 = (Density) $composer2.consume(this_$iv4);
                            float arg0$iv18 = $this$CommonSeekbar_u24lambda_u2418_u244_u244.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                            float other$iv114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                            Dp dp7 = Dp.box-impl(Dp.constructor-impl((arg0$iv18 - other$iv114) + 0.0f));
                            Dp dp8 = Dp.box-impl(Dp.constructor-impl(0.0f));
                            float arg0$iv19 = $this$CommonSeekbar_u24lambda_u2418_u244_u244.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                            float other$iv115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                            BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign4, Dp.box-impl(RangesKt.coerceIn(dp7, dp8, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv19 - other$iv115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1279874937);
                            Modifier modifierAlign5 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                            CompositionLocal this_$iv5 = CompositionLocalsKt.getLocalDensity();
                            Density $this$CommonSeekbar_u24lambda_u2418_u244_u245 = (Density) $composer2.consume(this_$iv5);
                            float arg0$iv110 = $this$CommonSeekbar_u24lambda_u2418_u244_u245.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                            float other$iv116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                            Dp dp9 = Dp.box-impl(Dp.constructor-impl((arg0$iv110 - other$iv116) + 0.0f));
                            Dp dp10 = Dp.box-impl(Dp.constructor-impl(0.0f));
                            float arg0$iv111 = $this$CommonSeekbar_u24lambda_u2418_u244_u245.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                            float other$iv117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                            BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign5, Dp.box-impl(RangesKt.coerceIn(dp9, dp10, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv111 - other$iv117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        long arg0$iv112 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                        float other$iv118 = controlScale;
                        TextUnitKt.checkArithmetic--R2X_6o(arg0$iv112);
                        long timeSize3 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv112), TextUnit.getValue-impl(arg0$iv112) * other$iv118);
                        Modifier modifier$iv12 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 6);
                        int compositeKeyHash$iv$iv12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer2, modifier$iv12);
                        factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv4);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv12 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, Integer.valueOf(compositeKeyHash$iv$iv12), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv12, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv12, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope3 = RowScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                        TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                        $composer2.endNode();
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier7 = modifier;
                        boolean z7 = showPointerTime;
                        Function1<? super Boolean, Unit> function5 = function2;
                        float f5 = controlScale;
                        scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                            return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 100663296;
                $dirty = i8 | i9;
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        showPointerTime = false;
                    }
                    if ((i & 128) != 0) {
                        it$iv7 = $composer2.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            Object value$iv1112 = (v0) -> {
                                return CommonSeekbar$lambda$0$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv1112);
                            obj10 = value$iv1112;
                        } else {
                            obj10 = it$iv7;
                        }
                        function2 = (Function1) obj10;
                    }
                    if ((i & 256) != 0) {
                        controlScale = 1.0f;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                    }
                    AnimeLanguage.Companion companion4 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    AnimeLanguage lang4 = animeLanguageFromCode;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv1113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1113);
                        obj = value$iv1113;
                    } else {
                        obj = it$iv;
                    }
                    isDragging$delegate = (MutableState) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv1114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                        $composer2.updateRememberedValue(value$iv1114);
                        obj2 = value$iv1114;
                    } else {
                        obj2 = it$iv2;
                    }
                    dragValue$delegate = (MutableFloatState) obj2;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv1115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1115);
                        obj3 = value$iv1115;
                    } else {
                        obj3 = it$iv3;
                    }
                    hoveredFraction$delegate = (MutableState) obj3;
                    seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                    notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                    unit = Unit.INSTANCE;
                    invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                    Object it$iv17 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv1116 = (v2) -> {
                            return CommonSeekbar$lambda$12$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv1116);
                        obj4 = value$iv1116;
                    } else {
                        Object value$iv1117 = (v2) -> {
                            return CommonSeekbar$lambda$12$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv1117);
                        obj4 = value$iv1117;
                    }
                    EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                    if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                        fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                    } else if (durationMs > 0) {
                        fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                    } else {
                        fCoerceIn = 0.0f;
                    }
                    progressFraction = fCoerceIn;
                    if (durationMs > 0) {
                        fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                    } else {
                        fCoerceIn2 = 0.0f;
                    }
                    bufferedFraction = fCoerceIn2;
                    float arg0$iv113 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                    float other$iv119 = controlScale;
                    float baseTrackHeight4 = Dp.constructor-impl((arg0$iv113 * other$iv119) + 0.0f);
                    float arg0$iv114 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                    float other$iv1110 = controlScale;
                    float baseThumbSize4 = Dp.constructor-impl((arg0$iv114 * other$iv1110) + 0.0f);
                    if (durationMs > 0) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    active = z2;
                    if (active) {
                        f = Dp.constructor-impl(2.0f);
                    } else {
                        f = Dp.constructor-impl(0.0f);
                    }
                    float other$iv1111 = f;
                    State trackHeight$delegate4 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight4 + other$iv1111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                    if (active) {
                        f2 = Dp.constructor-impl(4.0f);
                    } else {
                        f2 = Dp.constructor-impl(0.0f);
                    }
                    float other$iv1112 = f2;
                    thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize4 + other$iv1112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                    accentColor = lang4.m548getPrimaryColor0d7_KjU();
                    bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    long trackColor4 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv1118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                        $composer2.updateRememberedValue(value$iv1118);
                        obj5 = value$iv1118;
                    } else {
                        obj5 = it$iv4;
                    }
                    barWidthPx$delegate = (MutableFloatState) obj5;
                    Modifier modifier$iv13 = modifier;
                    int $changed$iv4 = 14 & ($dirty >> 15);
                    Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, (14 & ($changed$iv4 >> 3)) | (112 & ($changed$iv4 >> 3)));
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
                    ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                    Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    float arg0$iv115 = Dp.constructor-impl((baseThumbSize4 * 2.0f) + 0.0f);
                    float other$iv1113 = Dp.constructor-impl(8.0f);
                    modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default4, Dp.constructor-impl(arg0$iv115 + other$iv1113 + 0.0f));
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv1119 = (v1) -> {
                            return CommonSeekbar$lambda$18$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv1119);
                        obj6 = value$iv1119;
                    } else {
                        obj6 = it$iv5;
                    }
                    modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                    if (showPointerTime) {
                        $composer2.startReplaceGroup(-655884265);
                        $composer2.endReplaceGroup();
                        modifier3 = Modifier.Companion;
                    } else {
                        $composer2.startReplaceGroup(-655912055);
                        modifier4 = Modifier.Companion;
                        unit2 = Unit.INSTANCE;
                        it$iv6 = $composer2.rememberedValue();
                        if (it$iv6 == Composer.Companion.getEmpty()) {
                            Object value$iv121 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: CommonSeekbar.kt */
                                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                                @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                                @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                                static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                    private int label;
                                    private /* synthetic */ Object L$0;
                                    private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$hoveredFraction$delegate = mutableState;
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                        Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                        anonymousClass1.L$0 = value;
                                        return anonymousClass1;
                                    }

                                    private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                    /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                    /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                        */
                                    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                        /*
                                            Method dump skipped, instruction units count: 295
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                    }

                                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                    }
                                }

                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                    return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                                }
                            };
                            modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                            modifier4 = modifier4;
                            unit2 = unit2;
                            $composer2.updateRememberedValue(value$iv121);
                            obj9 = value$iv121;
                        } else {
                            obj9 = it$iv6;
                        }
                        Modifier modifierPointerInput5 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                        $composer2.endReplaceGroup();
                        modifier3 = modifierPointerInput5;
                    }
                    modifierThen = modifierOnGloballyPositioned.then(modifier3);
                    lValueOf = Long.valueOf(durationMs);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                    Object it$iv18 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Object value$iv24 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                long j = durationMs;
                                State<Function1<Long, Unit>> state = seek$delegate;
                                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                    return invoke$lambda$0(r4, r5, r6, v3);
                                }, continuation, 7, (Object) null);
                                return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierThen = modifierThen;
                        lValueOf = lValueOf;
                        $composer2.updateRememberedValue(value$iv24);
                        obj7 = value$iv24;
                    } else {
                        Object value$iv25 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                long j = durationMs;
                                State<Function1<Long, Unit>> state = seek$delegate;
                                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                    return invoke$lambda$0(r4, r5, r6, v3);
                                }, continuation, 7, (Object) null);
                                return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierThen = modifierThen;
                        lValueOf = lValueOf;
                        $composer2.updateRememberedValue(value$iv25);
                        obj7 = value$iv25;
                    }
                    modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                    lValueOf2 = Long.valueOf(durationMs);
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                    Object it$iv19 = $composer2.rememberedValue();
                    if (!invalid$iv3) {
                        Object value$iv11110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                MutableState<Boolean> mutableState = isDragging$delegate;
                                MutableFloatState mutableFloatState = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                Function1 function6 = (v4) -> {
                                    return invoke$lambda$0(r1, r2, r3, r4, v4);
                                };
                                long j = durationMs;
                                MutableState<Boolean> mutableState2 = isDragging$delegate;
                                State<Function1<Long, Unit>> state2 = seek$delegate;
                                MutableFloatState mutableFloatState2 = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                Function0 function0 = () -> {
                                    return invoke$lambda$1(r2, r3, r4, r5, r6);
                                };
                                MutableState<Boolean> mutableState3 = isDragging$delegate;
                                State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                Function0 function7 = () -> {
                                    return invoke$lambda$2(r3, r4);
                                };
                                MutableFloatState mutableFloatState3 = dragValue$delegate;
                                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function6, function0, function7, (v2, v3) -> {
                                    return invoke$lambda$3(r4, r5, v2, v3);
                                }, continuation);
                                return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                $isDragging$delegate.setValue(Boolean.valueOf(true));
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f6) {
                                Intrinsics.checkNotNullParameter(change, "change");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierPointerInput = modifierPointerInput;
                        lValueOf2 = lValueOf2;
                        $composer2.updateRememberedValue(value$iv11110);
                        obj8 = value$iv11110;
                    } else {
                        Object value$iv11111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                MutableState<Boolean> mutableState = isDragging$delegate;
                                MutableFloatState mutableFloatState = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                Function1 function6 = (v4) -> {
                                    return invoke$lambda$0(r1, r2, r3, r4, v4);
                                };
                                long j = durationMs;
                                MutableState<Boolean> mutableState2 = isDragging$delegate;
                                State<Function1<Long, Unit>> state2 = seek$delegate;
                                MutableFloatState mutableFloatState2 = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                Function0 function0 = () -> {
                                    return invoke$lambda$1(r2, r3, r4, r5, r6);
                                };
                                MutableState<Boolean> mutableState3 = isDragging$delegate;
                                State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                Function0 function7 = () -> {
                                    return invoke$lambda$2(r3, r4);
                                };
                                MutableFloatState mutableFloatState3 = dragValue$delegate;
                                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function6, function0, function7, (v2, v3) -> {
                                    return invoke$lambda$3(r4, r5, v2, v3);
                                }, continuation);
                                return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                $isDragging$delegate.setValue(Boolean.valueOf(true));
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f6) {
                                Intrinsics.checkNotNullParameter(change, "change");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierPointerInput = modifierPointerInput;
                        lValueOf2 = lValueOf2;
                        $composer2.updateRememberedValue(value$iv11111);
                        obj8 = value$iv11111;
                    }
                    Modifier modifier$iv14 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                    Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                    MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                    int compositeKeyHash$iv$iv14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer2, modifier$iv14);
                    factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv2);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv14 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, Integer.valueOf(compositeKeyHash$iv$iv14), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv14, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv14, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                    $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                    if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                        fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                    } else {
                        fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                    }
                    Float previewFraction4 = fCommonSeekbar$lambda$8;
                    if (fCommonSeekbar$lambda$8 != null) {
                        $composer2.startReplaceGroup(-1280948467);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1280948467);
                        $composer2.endReplaceGroup();
                    }
                    Modifier modifier$iv15 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate4)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate4) / 2.0f) + 0.0f))), trackColor4, (Shape) null, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer2, modifier$iv15);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv15 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, Integer.valueOf(compositeKeyHash$iv$iv15), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv15, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv15, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                    if (bufferedFraction > 0.0f) {
                        $composer2.startReplaceGroup(7859431);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(7600922);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    if (progressFraction > 0.0f) {
                        $composer2.startReplaceGroup(8197703);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(7939194);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (progressFraction > 0.0f) {
                        $composer2.startReplaceGroup(-1279874937);
                        Modifier modifierAlign6 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                        CompositionLocal this_$iv6 = CompositionLocalsKt.getLocalDensity();
                        Density $this$CommonSeekbar_u24lambda_u2418_u244_u246 = (Density) $composer2.consume(this_$iv6);
                        float arg0$iv116 = $this$CommonSeekbar_u24lambda_u2418_u244_u246.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                        float other$iv1114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                        Dp dp11 = Dp.box-impl(Dp.constructor-impl((arg0$iv116 - other$iv1114) + 0.0f));
                        Dp dp12 = Dp.box-impl(Dp.constructor-impl(0.0f));
                        float arg0$iv117 = $this$CommonSeekbar_u24lambda_u2418_u244_u246.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                        float other$iv1115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                        BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign6, Dp.box-impl(RangesKt.coerceIn(dp11, dp12, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv117 - other$iv1115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1279874937);
                        Modifier modifierAlign7 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                        CompositionLocal this_$iv7 = CompositionLocalsKt.getLocalDensity();
                        Density $this$CommonSeekbar_u24lambda_u2418_u244_u247 = (Density) $composer2.consume(this_$iv7);
                        float arg0$iv118 = $this$CommonSeekbar_u24lambda_u2418_u244_u247.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                        float other$iv1116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                        Dp dp13 = Dp.box-impl(Dp.constructor-impl((arg0$iv118 - other$iv1116) + 0.0f));
                        Dp dp14 = Dp.box-impl(Dp.constructor-impl(0.0f));
                        float arg0$iv119 = $this$CommonSeekbar_u24lambda_u2418_u244_u247.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                        float other$iv1117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                        BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign7, Dp.box-impl(RangesKt.coerceIn(dp13, dp14, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv119 - other$iv1117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    long arg0$iv1110 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                    float other$iv1118 = controlScale;
                    TextUnitKt.checkArithmetic--R2X_6o(arg0$iv1110);
                    long timeSize4 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv1110), TextUnit.getValue-impl(arg0$iv1110) * other$iv1118);
                    Modifier modifier$iv16 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 6);
                    int compositeKeyHash$iv$iv16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer2, modifier$iv16);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv16 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, Integer.valueOf(compositeKeyHash$iv$iv16), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv16, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv16, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope4 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize4, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                    TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize4, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier8 = modifier;
                    boolean z8 = showPointerTime;
                    Function1<? super Boolean, Unit> function6 = function2;
                    float f6 = controlScale;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i4 = $dirty;
            i5 = 1572864;
            $dirty = i4 | i5;
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function2)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                }
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(controlScale)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                    }
                    if (($dirty & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            showPointerTime = false;
                        }
                        if ((i & 128) != 0) {
                            it$iv7 = $composer2.rememberedValue();
                            if (it$iv7 == Composer.Companion.getEmpty()) {
                                Object value$iv11112 = (v0) -> {
                                    return CommonSeekbar$lambda$0$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv11112);
                                obj10 = value$iv11112;
                            } else {
                                obj10 = it$iv7;
                            }
                            function2 = (Function1) obj10;
                        }
                        if ((i & 256) != 0) {
                            controlScale = 1.0f;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                        }
                        AnimeLanguage.Companion companion5 = AnimeLanguage.INSTANCE;
                        animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                        if (animeLanguageFromCode == null) {
                            animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                        }
                        AnimeLanguage lang5 = animeLanguageFromCode;
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv11113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv11113);
                            obj = value$iv11113;
                        } else {
                            obj = it$iv;
                        }
                        isDragging$delegate = (MutableState) obj;
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv11114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                            $composer2.updateRememberedValue(value$iv11114);
                            obj2 = value$iv11114;
                        } else {
                            obj2 = it$iv2;
                        }
                        dragValue$delegate = (MutableFloatState) obj2;
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv11115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv11115);
                            obj3 = value$iv11115;
                        } else {
                            obj3 = it$iv3;
                        }
                        hoveredFraction$delegate = (MutableState) obj3;
                        seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                        notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                        unit = Unit.INSTANCE;
                        invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                        Object it$iv110 = $composer2.rememberedValue();
                        if (!invalid$iv) {
                            Object value$iv11116 = (v2) -> {
                                return CommonSeekbar$lambda$12$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv11116);
                            obj4 = value$iv11116;
                        } else {
                            Object value$iv11117 = (v2) -> {
                                return CommonSeekbar$lambda$12$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv11117);
                            obj4 = value$iv11117;
                        }
                        EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                        if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                            fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                        } else if (durationMs > 0) {
                            fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                        } else {
                            fCoerceIn = 0.0f;
                        }
                        progressFraction = fCoerceIn;
                        if (durationMs > 0) {
                            fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                        } else {
                            fCoerceIn2 = 0.0f;
                        }
                        bufferedFraction = fCoerceIn2;
                        float arg0$iv1111 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                        float other$iv1119 = controlScale;
                        float baseTrackHeight5 = Dp.constructor-impl((arg0$iv1111 * other$iv1119) + 0.0f);
                        float arg0$iv1112 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                        float other$iv11110 = controlScale;
                        float baseThumbSize5 = Dp.constructor-impl((arg0$iv1112 * other$iv11110) + 0.0f);
                        if (durationMs > 0) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        active = z2;
                        if (active) {
                            f = Dp.constructor-impl(2.0f);
                        } else {
                            f = Dp.constructor-impl(0.0f);
                        }
                        float other$iv11111 = f;
                        State trackHeight$delegate5 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight5 + other$iv11111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                        if (active) {
                            f2 = Dp.constructor-impl(4.0f);
                        } else {
                            f2 = Dp.constructor-impl(0.0f);
                        }
                        float other$iv11112 = f2;
                        thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize5 + other$iv11112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                        accentColor = lang5.m548getPrimaryColor0d7_KjU();
                        bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        long trackColor5 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv11118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                            $composer2.updateRememberedValue(value$iv11118);
                            obj5 = value$iv11118;
                        } else {
                            obj5 = it$iv4;
                        }
                        barWidthPx$delegate = (MutableFloatState) obj5;
                        Modifier modifier$iv17 = modifier;
                        int $changed$iv5 = 14 & ($dirty >> 15);
                        Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv17 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, (14 & ($changed$iv5 >> 3)) | (112 & ($changed$iv5 >> 3)));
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
                        ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                        Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        float arg0$iv1113 = Dp.constructor-impl((baseThumbSize5 * 2.0f) + 0.0f);
                        float other$iv11113 = Dp.constructor-impl(8.0f);
                        modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default5, Dp.constructor-impl(arg0$iv1113 + other$iv11113 + 0.0f));
                        it$iv5 = $composer2.rememberedValue();
                        if (it$iv5 == Composer.Companion.getEmpty()) {
                            Object value$iv11119 = (v1) -> {
                                return CommonSeekbar$lambda$18$0$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv11119);
                            obj6 = value$iv11119;
                        } else {
                            obj6 = it$iv5;
                        }
                        modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                        if (showPointerTime) {
                            $composer2.startReplaceGroup(-655884265);
                            $composer2.endReplaceGroup();
                            modifier3 = Modifier.Companion;
                        } else {
                            $composer2.startReplaceGroup(-655912055);
                            modifier4 = Modifier.Companion;
                            unit2 = Unit.INSTANCE;
                            it$iv6 = $composer2.rememberedValue();
                            if (it$iv6 == Composer.Companion.getEmpty()) {
                                Object value$iv122 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                                    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: CommonSeekbar.kt */
                                    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                                    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                                    @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                                    @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                                    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                        private int label;
                                        private /* synthetic */ Object L$0;
                                        private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$hoveredFraction$delegate = mutableState;
                                        }

                                        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                            Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                            anonymousClass1.L$0 = value;
                                            return anonymousClass1;
                                        }

                                        private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                        /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                        /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                            */
                                        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                            /*
                                                Method dump skipped, instruction units count: 295
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                        }

                                        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                            return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                        }
                                    }

                                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                        Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                        return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                                    }
                                };
                                modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                                modifier4 = modifier4;
                                unit2 = unit2;
                                $composer2.updateRememberedValue(value$iv122);
                                obj9 = value$iv122;
                            } else {
                                obj9 = it$iv6;
                            }
                            Modifier modifierPointerInput6 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                            $composer2.endReplaceGroup();
                            modifier3 = modifierPointerInput6;
                        }
                        modifierThen = modifierOnGloballyPositioned.then(modifier3);
                        lValueOf = Long.valueOf(durationMs);
                        if (($dirty & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                        Object it$iv111 = $composer2.rememberedValue();
                        if (!invalid$iv2) {
                            Object value$iv26 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    long j = durationMs;
                                    State<Function1<Long, Unit>> state = seek$delegate;
                                    Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                        return invoke$lambda$0(r4, r5, r6, v3);
                                    }, continuation, 7, (Object) null);
                                    return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                                }

                                /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                    ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierThen = modifierThen;
                            lValueOf = lValueOf;
                            $composer2.updateRememberedValue(value$iv26);
                            obj7 = value$iv26;
                        } else {
                            Object value$iv27 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    long j = durationMs;
                                    State<Function1<Long, Unit>> state = seek$delegate;
                                    Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                        return invoke$lambda$0(r4, r5, r6, v3);
                                    }, continuation, 7, (Object) null);
                                    return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                                }

                                /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                    ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierThen = modifierThen;
                            lValueOf = lValueOf;
                            $composer2.updateRememberedValue(value$iv27);
                            obj7 = value$iv27;
                        }
                        modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                        lValueOf2 = Long.valueOf(durationMs);
                        if (($dirty & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                        Object it$iv112 = $composer2.rememberedValue();
                        if (!invalid$iv3) {
                            Object value$iv111110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    MutableState<Boolean> mutableState = isDragging$delegate;
                                    MutableFloatState mutableFloatState = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                    Function1 function7 = (v4) -> {
                                        return invoke$lambda$0(r1, r2, r3, r4, v4);
                                    };
                                    long j = durationMs;
                                    MutableState<Boolean> mutableState2 = isDragging$delegate;
                                    State<Function1<Long, Unit>> state2 = seek$delegate;
                                    MutableFloatState mutableFloatState2 = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                    Function0 function0 = () -> {
                                        return invoke$lambda$1(r2, r3, r4, r5, r6);
                                    };
                                    MutableState<Boolean> mutableState3 = isDragging$delegate;
                                    State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                    Function0 function8 = () -> {
                                        return invoke$lambda$2(r3, r4);
                                    };
                                    MutableFloatState mutableFloatState3 = dragValue$delegate;
                                    Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function7, function0, function8, (v2, v3) -> {
                                        return invoke$lambda$3(r4, r5, v2, v3);
                                    }, continuation);
                                    return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(true));
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f7) {
                                    Intrinsics.checkNotNullParameter(change, "change");
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierPointerInput = modifierPointerInput;
                            lValueOf2 = lValueOf2;
                            $composer2.updateRememberedValue(value$iv111110);
                            obj8 = value$iv111110;
                        } else {
                            Object value$iv111111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    MutableState<Boolean> mutableState = isDragging$delegate;
                                    MutableFloatState mutableFloatState = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                    Function1 function7 = (v4) -> {
                                        return invoke$lambda$0(r1, r2, r3, r4, v4);
                                    };
                                    long j = durationMs;
                                    MutableState<Boolean> mutableState2 = isDragging$delegate;
                                    State<Function1<Long, Unit>> state2 = seek$delegate;
                                    MutableFloatState mutableFloatState2 = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                    Function0 function0 = () -> {
                                        return invoke$lambda$1(r2, r3, r4, r5, r6);
                                    };
                                    MutableState<Boolean> mutableState3 = isDragging$delegate;
                                    State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                    Function0 function8 = () -> {
                                        return invoke$lambda$2(r3, r4);
                                    };
                                    MutableFloatState mutableFloatState3 = dragValue$delegate;
                                    Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function7, function0, function8, (v2, v3) -> {
                                        return invoke$lambda$3(r4, r5, v2, v3);
                                    }, continuation);
                                    return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(true));
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f7) {
                                    Intrinsics.checkNotNullParameter(change, "change");
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierPointerInput = modifierPointerInput;
                            lValueOf2 = lValueOf2;
                            $composer2.updateRememberedValue(value$iv111111);
                            obj8 = value$iv111111;
                        }
                        Modifier modifier$iv18 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                        Alignment contentAlignment$iv5 = Alignment.Companion.getCenter();
                        MeasurePolicy measurePolicy$iv18 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                        int compositeKeyHash$iv$iv18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv18 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer2, modifier$iv18);
                        factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv2);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv18 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, Integer.valueOf(compositeKeyHash$iv$iv18), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv18, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv18, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                        $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                        if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                            fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                        } else {
                            fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                        }
                        Float previewFraction5 = fCommonSeekbar$lambda$8;
                        if (fCommonSeekbar$lambda$8 != null) {
                            $composer2.startReplaceGroup(-1280948467);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1280948467);
                            $composer2.endReplaceGroup();
                        }
                        Modifier modifier$iv19 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate5)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate5) / 2.0f) + 0.0f))), trackColor5, (Shape) null, 2, (Object) null);
                        MeasurePolicy measurePolicy$iv19 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv19 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer2, modifier$iv19);
                        factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv3);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv19 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, Integer.valueOf(compositeKeyHash$iv$iv19), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv19, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv19, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                        if (bufferedFraction > 0.0f) {
                            $composer2.startReplaceGroup(7859431);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(7600922);
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        if (progressFraction > 0.0f) {
                            $composer2.startReplaceGroup(8197703);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(7939194);
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        if (progressFraction > 0.0f) {
                            $composer2.startReplaceGroup(-1279874937);
                            Modifier modifierAlign8 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                            CompositionLocal this_$iv8 = CompositionLocalsKt.getLocalDensity();
                            Density $this$CommonSeekbar_u24lambda_u2418_u244_u248 = (Density) $composer2.consume(this_$iv8);
                            float arg0$iv1114 = $this$CommonSeekbar_u24lambda_u2418_u244_u248.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                            float other$iv11114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                            Dp dp15 = Dp.box-impl(Dp.constructor-impl((arg0$iv1114 - other$iv11114) + 0.0f));
                            Dp dp16 = Dp.box-impl(Dp.constructor-impl(0.0f));
                            float arg0$iv1115 = $this$CommonSeekbar_u24lambda_u2418_u244_u248.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                            float other$iv11115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                            BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign8, Dp.box-impl(RangesKt.coerceIn(dp15, dp16, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv1115 - other$iv11115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1279874937);
                            Modifier modifierAlign9 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                            CompositionLocal this_$iv9 = CompositionLocalsKt.getLocalDensity();
                            Density $this$CommonSeekbar_u24lambda_u2418_u244_u249 = (Density) $composer2.consume(this_$iv9);
                            float arg0$iv1116 = $this$CommonSeekbar_u24lambda_u2418_u244_u249.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                            float other$iv11116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                            Dp dp17 = Dp.box-impl(Dp.constructor-impl((arg0$iv1116 - other$iv11116) + 0.0f));
                            Dp dp18 = Dp.box-impl(Dp.constructor-impl(0.0f));
                            float arg0$iv1117 = $this$CommonSeekbar_u24lambda_u2418_u244_u249.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                            float other$iv11117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                            BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign9, Dp.box-impl(RangesKt.coerceIn(dp17, dp18, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv1117 - other$iv11117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        long arg0$iv1118 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                        float other$iv11118 = controlScale;
                        TextUnitKt.checkArithmetic--R2X_6o(arg0$iv1118);
                        long timeSize5 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv1118), TextUnit.getValue-impl(arg0$iv1118) * other$iv11118);
                        Modifier modifier$iv110 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, 6);
                        int compositeKeyHash$iv$iv110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv110 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv110);
                        factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv4);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv110 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, measurePolicy$iv110, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, localMap$iv$iv110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, Integer.valueOf(compositeKeyHash$iv$iv110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv110, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope5 = RowScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize5, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                        TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize5, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                        $composer2.endNode();
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier9 = modifier;
                        boolean z9 = showPointerTime;
                        Function1<? super Boolean, Unit> function7 = function2;
                        float f7 = controlScale;
                        scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                            return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 100663296;
                $dirty = i8 | i9;
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        showPointerTime = false;
                    }
                    if ((i & 128) != 0) {
                        it$iv7 = $composer2.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            Object value$iv111112 = (v0) -> {
                                return CommonSeekbar$lambda$0$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv111112);
                            obj10 = value$iv111112;
                        } else {
                            obj10 = it$iv7;
                        }
                        function2 = (Function1) obj10;
                    }
                    if ((i & 256) != 0) {
                        controlScale = 1.0f;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                    }
                    AnimeLanguage.Companion companion6 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    AnimeLanguage lang6 = animeLanguageFromCode;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv111113);
                        obj = value$iv111113;
                    } else {
                        obj = it$iv;
                    }
                    isDragging$delegate = (MutableState) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv111114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                        $composer2.updateRememberedValue(value$iv111114);
                        obj2 = value$iv111114;
                    } else {
                        obj2 = it$iv2;
                    }
                    dragValue$delegate = (MutableFloatState) obj2;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv111115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv111115);
                        obj3 = value$iv111115;
                    } else {
                        obj3 = it$iv3;
                    }
                    hoveredFraction$delegate = (MutableState) obj3;
                    seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                    notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                    unit = Unit.INSTANCE;
                    invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                    Object it$iv113 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv111116 = (v2) -> {
                            return CommonSeekbar$lambda$12$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv111116);
                        obj4 = value$iv111116;
                    } else {
                        Object value$iv111117 = (v2) -> {
                            return CommonSeekbar$lambda$12$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv111117);
                        obj4 = value$iv111117;
                    }
                    EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                    if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                        fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                    } else if (durationMs > 0) {
                        fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                    } else {
                        fCoerceIn = 0.0f;
                    }
                    progressFraction = fCoerceIn;
                    if (durationMs > 0) {
                        fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                    } else {
                        fCoerceIn2 = 0.0f;
                    }
                    bufferedFraction = fCoerceIn2;
                    float arg0$iv1119 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                    float other$iv11119 = controlScale;
                    float baseTrackHeight6 = Dp.constructor-impl((arg0$iv1119 * other$iv11119) + 0.0f);
                    float arg0$iv11110 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                    float other$iv111110 = controlScale;
                    float baseThumbSize6 = Dp.constructor-impl((arg0$iv11110 * other$iv111110) + 0.0f);
                    if (durationMs > 0) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    active = z2;
                    if (active) {
                        f = Dp.constructor-impl(2.0f);
                    } else {
                        f = Dp.constructor-impl(0.0f);
                    }
                    float other$iv111111 = f;
                    State trackHeight$delegate6 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight6 + other$iv111111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                    if (active) {
                        f2 = Dp.constructor-impl(4.0f);
                    } else {
                        f2 = Dp.constructor-impl(0.0f);
                    }
                    float other$iv111112 = f2;
                    thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize6 + other$iv111112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                    accentColor = lang6.m548getPrimaryColor0d7_KjU();
                    bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    long trackColor6 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv111118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                        $composer2.updateRememberedValue(value$iv111118);
                        obj5 = value$iv111118;
                    } else {
                        obj5 = it$iv4;
                    }
                    barWidthPx$delegate = (MutableFloatState) obj5;
                    Modifier modifier$iv111 = modifier;
                    int $changed$iv6 = 14 & ($dirty >> 15);
                    Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer2, (14 & ($changed$iv6 >> 3)) | (112 & ($changed$iv6 >> 3)));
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
                    ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                    Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    float arg0$iv11111 = Dp.constructor-impl((baseThumbSize6 * 2.0f) + 0.0f);
                    float other$iv111113 = Dp.constructor-impl(8.0f);
                    modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default6, Dp.constructor-impl(arg0$iv11111 + other$iv111113 + 0.0f));
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv111119 = (v1) -> {
                            return CommonSeekbar$lambda$18$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv111119);
                        obj6 = value$iv111119;
                    } else {
                        obj6 = it$iv5;
                    }
                    modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                    if (showPointerTime) {
                        $composer2.startReplaceGroup(-655884265);
                        $composer2.endReplaceGroup();
                        modifier3 = Modifier.Companion;
                    } else {
                        $composer2.startReplaceGroup(-655912055);
                        modifier4 = Modifier.Companion;
                        unit2 = Unit.INSTANCE;
                        it$iv6 = $composer2.rememberedValue();
                        if (it$iv6 == Composer.Companion.getEmpty()) {
                            Object value$iv123 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: CommonSeekbar.kt */
                                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                                @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                                @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                                static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                    private int label;
                                    private /* synthetic */ Object L$0;
                                    private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$hoveredFraction$delegate = mutableState;
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                        Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                        anonymousClass1.L$0 = value;
                                        return anonymousClass1;
                                    }

                                    private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                    /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                    /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                        */
                                    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                        /*
                                            Method dump skipped, instruction units count: 295
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                    }

                                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                    }
                                }

                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                    return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                                }
                            };
                            modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                            modifier4 = modifier4;
                            unit2 = unit2;
                            $composer2.updateRememberedValue(value$iv123);
                            obj9 = value$iv123;
                        } else {
                            obj9 = it$iv6;
                        }
                        Modifier modifierPointerInput7 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                        $composer2.endReplaceGroup();
                        modifier3 = modifierPointerInput7;
                    }
                    modifierThen = modifierOnGloballyPositioned.then(modifier3);
                    lValueOf = Long.valueOf(durationMs);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                    Object it$iv114 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Object value$iv28 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                long j = durationMs;
                                State<Function1<Long, Unit>> state = seek$delegate;
                                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                    return invoke$lambda$0(r4, r5, r6, v3);
                                }, continuation, 7, (Object) null);
                                return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierThen = modifierThen;
                        lValueOf = lValueOf;
                        $composer2.updateRememberedValue(value$iv28);
                        obj7 = value$iv28;
                    } else {
                        Object value$iv29 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                long j = durationMs;
                                State<Function1<Long, Unit>> state = seek$delegate;
                                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                    return invoke$lambda$0(r4, r5, r6, v3);
                                }, continuation, 7, (Object) null);
                                return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierThen = modifierThen;
                        lValueOf = lValueOf;
                        $composer2.updateRememberedValue(value$iv29);
                        obj7 = value$iv29;
                    }
                    modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                    lValueOf2 = Long.valueOf(durationMs);
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                    Object it$iv115 = $composer2.rememberedValue();
                    if (!invalid$iv3) {
                        Object value$iv1111110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                MutableState<Boolean> mutableState = isDragging$delegate;
                                MutableFloatState mutableFloatState = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                Function1 function8 = (v4) -> {
                                    return invoke$lambda$0(r1, r2, r3, r4, v4);
                                };
                                long j = durationMs;
                                MutableState<Boolean> mutableState2 = isDragging$delegate;
                                State<Function1<Long, Unit>> state2 = seek$delegate;
                                MutableFloatState mutableFloatState2 = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                Function0 function0 = () -> {
                                    return invoke$lambda$1(r2, r3, r4, r5, r6);
                                };
                                MutableState<Boolean> mutableState3 = isDragging$delegate;
                                State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                Function0 function9 = () -> {
                                    return invoke$lambda$2(r3, r4);
                                };
                                MutableFloatState mutableFloatState3 = dragValue$delegate;
                                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function8, function0, function9, (v2, v3) -> {
                                    return invoke$lambda$3(r4, r5, v2, v3);
                                }, continuation);
                                return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                $isDragging$delegate.setValue(Boolean.valueOf(true));
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f8) {
                                Intrinsics.checkNotNullParameter(change, "change");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierPointerInput = modifierPointerInput;
                        lValueOf2 = lValueOf2;
                        $composer2.updateRememberedValue(value$iv1111110);
                        obj8 = value$iv1111110;
                    } else {
                        Object value$iv1111111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                MutableState<Boolean> mutableState = isDragging$delegate;
                                MutableFloatState mutableFloatState = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                Function1 function8 = (v4) -> {
                                    return invoke$lambda$0(r1, r2, r3, r4, v4);
                                };
                                long j = durationMs;
                                MutableState<Boolean> mutableState2 = isDragging$delegate;
                                State<Function1<Long, Unit>> state2 = seek$delegate;
                                MutableFloatState mutableFloatState2 = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                Function0 function0 = () -> {
                                    return invoke$lambda$1(r2, r3, r4, r5, r6);
                                };
                                MutableState<Boolean> mutableState3 = isDragging$delegate;
                                State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                Function0 function9 = () -> {
                                    return invoke$lambda$2(r3, r4);
                                };
                                MutableFloatState mutableFloatState3 = dragValue$delegate;
                                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function8, function0, function9, (v2, v3) -> {
                                    return invoke$lambda$3(r4, r5, v2, v3);
                                }, continuation);
                                return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                $isDragging$delegate.setValue(Boolean.valueOf(true));
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f8) {
                                Intrinsics.checkNotNullParameter(change, "change");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierPointerInput = modifierPointerInput;
                        lValueOf2 = lValueOf2;
                        $composer2.updateRememberedValue(value$iv1111111);
                        obj8 = value$iv1111111;
                    }
                    Modifier modifier$iv112 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                    Alignment contentAlignment$iv6 = Alignment.Companion.getCenter();
                    MeasurePolicy measurePolicy$iv112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                    int compositeKeyHash$iv$iv112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv112);
                    factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv2);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv112 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, Integer.valueOf(compositeKeyHash$iv$iv112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv112, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
                    $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                    if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                        fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                    } else {
                        fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                    }
                    Float previewFraction6 = fCommonSeekbar$lambda$8;
                    if (fCommonSeekbar$lambda$8 != null) {
                        $composer2.startReplaceGroup(-1280948467);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1280948467);
                        $composer2.endReplaceGroup();
                    }
                    Modifier modifier$iv113 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate6)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate6) / 2.0f) + 0.0f))), trackColor6, (Shape) null, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv113 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv113 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv113);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv113 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, measurePolicy$iv113, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, localMap$iv$iv113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, Integer.valueOf(compositeKeyHash$iv$iv113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv113, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                    if (bufferedFraction > 0.0f) {
                        $composer2.startReplaceGroup(7859431);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(7600922);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    if (progressFraction > 0.0f) {
                        $composer2.startReplaceGroup(8197703);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(7939194);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (progressFraction > 0.0f) {
                        $composer2.startReplaceGroup(-1279874937);
                        Modifier modifierAlign10 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                        CompositionLocal this_$iv10 = CompositionLocalsKt.getLocalDensity();
                        Density $this$CommonSeekbar_u24lambda_u2418_u244_u2410 = (Density) $composer2.consume(this_$iv10);
                        float arg0$iv11112 = $this$CommonSeekbar_u24lambda_u2418_u244_u2410.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                        float other$iv111114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                        Dp dp19 = Dp.box-impl(Dp.constructor-impl((arg0$iv11112 - other$iv111114) + 0.0f));
                        Dp dp110 = Dp.box-impl(Dp.constructor-impl(0.0f));
                        float arg0$iv11113 = $this$CommonSeekbar_u24lambda_u2418_u244_u2410.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                        float other$iv111115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                        BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign10, Dp.box-impl(RangesKt.coerceIn(dp19, dp110, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv11113 - other$iv111115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1279874937);
                        Modifier modifierAlign11 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                        CompositionLocal this_$iv11 = CompositionLocalsKt.getLocalDensity();
                        Density $this$CommonSeekbar_u24lambda_u2418_u244_u2411 = (Density) $composer2.consume(this_$iv11);
                        float arg0$iv11114 = $this$CommonSeekbar_u24lambda_u2418_u244_u2411.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                        float other$iv111116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                        Dp dp111 = Dp.box-impl(Dp.constructor-impl((arg0$iv11114 - other$iv111116) + 0.0f));
                        Dp dp112 = Dp.box-impl(Dp.constructor-impl(0.0f));
                        float arg0$iv11115 = $this$CommonSeekbar_u24lambda_u2418_u244_u2411.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                        float other$iv111117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                        BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign11, Dp.box-impl(RangesKt.coerceIn(dp111, dp112, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv11115 - other$iv111117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    long arg0$iv11116 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                    float other$iv111118 = controlScale;
                    TextUnitKt.checkArithmetic--R2X_6o(arg0$iv11116);
                    long timeSize6 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv11116), TextUnit.getValue-impl(arg0$iv11116) * other$iv111118);
                    Modifier modifier$iv114 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, 6);
                    int compositeKeyHash$iv$iv114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv114 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv114);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv114 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, measurePolicy$iv114, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, localMap$iv$iv114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, Integer.valueOf(compositeKeyHash$iv$iv114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv114, materialized$iv$iv114, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope6 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize6, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                    TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize6, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier10 = modifier;
                    boolean z10 = showPointerTime;
                    Function1<? super Boolean, Unit> function8 = function2;
                    float f8 = controlScale;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i6 = $dirty;
            i7 = User32.WS_CAPTION;
            $dirty = i6 | i7;
            if ((i & 256) != 0) {
                if (($changed & 100663296) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(controlScale)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                }
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        showPointerTime = false;
                    }
                    if ((i & 128) != 0) {
                        it$iv7 = $composer2.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            Object value$iv1111112 = (v0) -> {
                                return CommonSeekbar$lambda$0$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv1111112);
                            obj10 = value$iv1111112;
                        } else {
                            obj10 = it$iv7;
                        }
                        function2 = (Function1) obj10;
                    }
                    if ((i & 256) != 0) {
                        controlScale = 1.0f;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                    }
                    AnimeLanguage.Companion companion7 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    AnimeLanguage lang7 = animeLanguageFromCode;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv1111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1111113);
                        obj = value$iv1111113;
                    } else {
                        obj = it$iv;
                    }
                    isDragging$delegate = (MutableState) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv1111114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                        $composer2.updateRememberedValue(value$iv1111114);
                        obj2 = value$iv1111114;
                    } else {
                        obj2 = it$iv2;
                    }
                    dragValue$delegate = (MutableFloatState) obj2;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv1111115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1111115);
                        obj3 = value$iv1111115;
                    } else {
                        obj3 = it$iv3;
                    }
                    hoveredFraction$delegate = (MutableState) obj3;
                    seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                    notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                    unit = Unit.INSTANCE;
                    invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                    Object it$iv116 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv1111116 = (v2) -> {
                            return CommonSeekbar$lambda$12$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv1111116);
                        obj4 = value$iv1111116;
                    } else {
                        Object value$iv1111117 = (v2) -> {
                            return CommonSeekbar$lambda$12$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv1111117);
                        obj4 = value$iv1111117;
                    }
                    EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                    if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                        fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                    } else if (durationMs > 0) {
                        fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                    } else {
                        fCoerceIn = 0.0f;
                    }
                    progressFraction = fCoerceIn;
                    if (durationMs > 0) {
                        fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                    } else {
                        fCoerceIn2 = 0.0f;
                    }
                    bufferedFraction = fCoerceIn2;
                    float arg0$iv11117 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                    float other$iv111119 = controlScale;
                    float baseTrackHeight7 = Dp.constructor-impl((arg0$iv11117 * other$iv111119) + 0.0f);
                    float arg0$iv11118 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                    float other$iv1111110 = controlScale;
                    float baseThumbSize7 = Dp.constructor-impl((arg0$iv11118 * other$iv1111110) + 0.0f);
                    if (durationMs > 0) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    active = z2;
                    if (active) {
                        f = Dp.constructor-impl(2.0f);
                    } else {
                        f = Dp.constructor-impl(0.0f);
                    }
                    float other$iv1111111 = f;
                    State trackHeight$delegate7 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight7 + other$iv1111111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                    if (active) {
                        f2 = Dp.constructor-impl(4.0f);
                    } else {
                        f2 = Dp.constructor-impl(0.0f);
                    }
                    float other$iv1111112 = f2;
                    thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize7 + other$iv1111112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                    accentColor = lang7.m548getPrimaryColor0d7_KjU();
                    bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    long trackColor7 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv1111118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                        $composer2.updateRememberedValue(value$iv1111118);
                        obj5 = value$iv1111118;
                    } else {
                        obj5 = it$iv4;
                    }
                    barWidthPx$delegate = (MutableFloatState) obj5;
                    Modifier modifier$iv115 = modifier;
                    int $changed$iv7 = 14 & ($dirty >> 15);
                    Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv115 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer2, (14 & ($changed$iv7 >> 3)) | (112 & ($changed$iv7 >> 3)));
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
                    ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                    Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    float arg0$iv11119 = Dp.constructor-impl((baseThumbSize7 * 2.0f) + 0.0f);
                    float other$iv1111113 = Dp.constructor-impl(8.0f);
                    modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default7, Dp.constructor-impl(arg0$iv11119 + other$iv1111113 + 0.0f));
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv1111119 = (v1) -> {
                            return CommonSeekbar$lambda$18$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv1111119);
                        obj6 = value$iv1111119;
                    } else {
                        obj6 = it$iv5;
                    }
                    modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                    if (showPointerTime) {
                        $composer2.startReplaceGroup(-655884265);
                        $composer2.endReplaceGroup();
                        modifier3 = Modifier.Companion;
                    } else {
                        $composer2.startReplaceGroup(-655912055);
                        modifier4 = Modifier.Companion;
                        unit2 = Unit.INSTANCE;
                        it$iv6 = $composer2.rememberedValue();
                        if (it$iv6 == Composer.Companion.getEmpty()) {
                            Object value$iv124 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: CommonSeekbar.kt */
                                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                                @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                                @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                                static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                    private int label;
                                    private /* synthetic */ Object L$0;
                                    private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$hoveredFraction$delegate = mutableState;
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                        Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                        anonymousClass1.L$0 = value;
                                        return anonymousClass1;
                                    }

                                    private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                    /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                    /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                        */
                                    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                        /*
                                            Method dump skipped, instruction units count: 295
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                    }

                                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                    }
                                }

                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                    return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                                }
                            };
                            modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                            modifier4 = modifier4;
                            unit2 = unit2;
                            $composer2.updateRememberedValue(value$iv124);
                            obj9 = value$iv124;
                        } else {
                            obj9 = it$iv6;
                        }
                        Modifier modifierPointerInput8 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                        $composer2.endReplaceGroup();
                        modifier3 = modifierPointerInput8;
                    }
                    modifierThen = modifierOnGloballyPositioned.then(modifier3);
                    lValueOf = Long.valueOf(durationMs);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                    Object it$iv117 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Object value$iv210 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                long j = durationMs;
                                State<Function1<Long, Unit>> state = seek$delegate;
                                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                    return invoke$lambda$0(r4, r5, r6, v3);
                                }, continuation, 7, (Object) null);
                                return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierThen = modifierThen;
                        lValueOf = lValueOf;
                        $composer2.updateRememberedValue(value$iv210);
                        obj7 = value$iv210;
                    } else {
                        Object value$iv211 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                long j = durationMs;
                                State<Function1<Long, Unit>> state = seek$delegate;
                                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                    return invoke$lambda$0(r4, r5, r6, v3);
                                }, continuation, 7, (Object) null);
                                return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierThen = modifierThen;
                        lValueOf = lValueOf;
                        $composer2.updateRememberedValue(value$iv211);
                        obj7 = value$iv211;
                    }
                    modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                    lValueOf2 = Long.valueOf(durationMs);
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                    Object it$iv118 = $composer2.rememberedValue();
                    if (!invalid$iv3) {
                        Object value$iv11111110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                MutableState<Boolean> mutableState = isDragging$delegate;
                                MutableFloatState mutableFloatState = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                Function1 function9 = (v4) -> {
                                    return invoke$lambda$0(r1, r2, r3, r4, v4);
                                };
                                long j = durationMs;
                                MutableState<Boolean> mutableState2 = isDragging$delegate;
                                State<Function1<Long, Unit>> state2 = seek$delegate;
                                MutableFloatState mutableFloatState2 = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                Function0 function0 = () -> {
                                    return invoke$lambda$1(r2, r3, r4, r5, r6);
                                };
                                MutableState<Boolean> mutableState3 = isDragging$delegate;
                                State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                Function0 function10 = () -> {
                                    return invoke$lambda$2(r3, r4);
                                };
                                MutableFloatState mutableFloatState3 = dragValue$delegate;
                                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function9, function0, function10, (v2, v3) -> {
                                    return invoke$lambda$3(r4, r5, v2, v3);
                                }, continuation);
                                return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                $isDragging$delegate.setValue(Boolean.valueOf(true));
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f9) {
                                Intrinsics.checkNotNullParameter(change, "change");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierPointerInput = modifierPointerInput;
                        lValueOf2 = lValueOf2;
                        $composer2.updateRememberedValue(value$iv11111110);
                        obj8 = value$iv11111110;
                    } else {
                        Object value$iv11111111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                MutableState<Boolean> mutableState = isDragging$delegate;
                                MutableFloatState mutableFloatState = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                Function1 function9 = (v4) -> {
                                    return invoke$lambda$0(r1, r2, r3, r4, v4);
                                };
                                long j = durationMs;
                                MutableState<Boolean> mutableState2 = isDragging$delegate;
                                State<Function1<Long, Unit>> state2 = seek$delegate;
                                MutableFloatState mutableFloatState2 = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                Function0 function0 = () -> {
                                    return invoke$lambda$1(r2, r3, r4, r5, r6);
                                };
                                MutableState<Boolean> mutableState3 = isDragging$delegate;
                                State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                Function0 function10 = () -> {
                                    return invoke$lambda$2(r3, r4);
                                };
                                MutableFloatState mutableFloatState3 = dragValue$delegate;
                                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function9, function0, function10, (v2, v3) -> {
                                    return invoke$lambda$3(r4, r5, v2, v3);
                                }, continuation);
                                return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                $isDragging$delegate.setValue(Boolean.valueOf(true));
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f9) {
                                Intrinsics.checkNotNullParameter(change, "change");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierPointerInput = modifierPointerInput;
                        lValueOf2 = lValueOf2;
                        $composer2.updateRememberedValue(value$iv11111111);
                        obj8 = value$iv11111111;
                    }
                    Modifier modifier$iv116 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                    Alignment contentAlignment$iv7 = Alignment.Companion.getCenter();
                    MeasurePolicy measurePolicy$iv116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                    int compositeKeyHash$iv$iv116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv116 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv116);
                    factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv2);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv116 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, measurePolicy$iv116, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, localMap$iv$iv116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, Integer.valueOf(compositeKeyHash$iv$iv116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv116, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
                    $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                    if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                        fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                    } else {
                        fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                    }
                    Float previewFraction7 = fCommonSeekbar$lambda$8;
                    if (fCommonSeekbar$lambda$8 != null) {
                        $composer2.startReplaceGroup(-1280948467);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1280948467);
                        $composer2.endReplaceGroup();
                    }
                    Modifier modifier$iv117 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate7)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate7) / 2.0f) + 0.0f))), trackColor7, (Shape) null, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv117 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv117 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv117);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv117 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, measurePolicy$iv117, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, localMap$iv$iv117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, Integer.valueOf(compositeKeyHash$iv$iv117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv117, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                    if (bufferedFraction > 0.0f) {
                        $composer2.startReplaceGroup(7859431);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(7600922);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    if (progressFraction > 0.0f) {
                        $composer2.startReplaceGroup(8197703);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(7939194);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (progressFraction > 0.0f) {
                        $composer2.startReplaceGroup(-1279874937);
                        Modifier modifierAlign12 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                        CompositionLocal this_$iv12 = CompositionLocalsKt.getLocalDensity();
                        Density $this$CommonSeekbar_u24lambda_u2418_u244_u2412 = (Density) $composer2.consume(this_$iv12);
                        float arg0$iv111110 = $this$CommonSeekbar_u24lambda_u2418_u244_u2412.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                        float other$iv1111114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                        Dp dp113 = Dp.box-impl(Dp.constructor-impl((arg0$iv111110 - other$iv1111114) + 0.0f));
                        Dp dp114 = Dp.box-impl(Dp.constructor-impl(0.0f));
                        float arg0$iv111111 = $this$CommonSeekbar_u24lambda_u2418_u244_u2412.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                        float other$iv1111115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                        BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign12, Dp.box-impl(RangesKt.coerceIn(dp113, dp114, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv111111 - other$iv1111115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1279874937);
                        Modifier modifierAlign13 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                        CompositionLocal this_$iv13 = CompositionLocalsKt.getLocalDensity();
                        Density $this$CommonSeekbar_u24lambda_u2418_u244_u2413 = (Density) $composer2.consume(this_$iv13);
                        float arg0$iv111112 = $this$CommonSeekbar_u24lambda_u2418_u244_u2413.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                        float other$iv1111116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                        Dp dp115 = Dp.box-impl(Dp.constructor-impl((arg0$iv111112 - other$iv1111116) + 0.0f));
                        Dp dp116 = Dp.box-impl(Dp.constructor-impl(0.0f));
                        float arg0$iv111113 = $this$CommonSeekbar_u24lambda_u2418_u244_u2413.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                        float other$iv1111117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                        BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign13, Dp.box-impl(RangesKt.coerceIn(dp115, dp116, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv111113 - other$iv1111117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    long arg0$iv111114 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                    float other$iv1111118 = controlScale;
                    TextUnitKt.checkArithmetic--R2X_6o(arg0$iv111114);
                    long timeSize7 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv111114), TextUnit.getValue-impl(arg0$iv111114) * other$iv1111118);
                    Modifier modifier$iv118 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv118 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer2, 6);
                    int compositeKeyHash$iv$iv118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv118 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv118);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv118 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, measurePolicy$iv118, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, localMap$iv$iv118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, Integer.valueOf(compositeKeyHash$iv$iv118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv118, materialized$iv$iv118, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope7 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize7, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                    TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize7, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier11 = modifier;
                    boolean z11 = showPointerTime;
                    Function1<? super Boolean, Unit> function9 = function2;
                    float f9 = controlScale;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i8 = $dirty;
            i9 = 100663296;
            $dirty = i8 | i9;
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    showPointerTime = false;
                }
                if ((i & 128) != 0) {
                    it$iv7 = $composer2.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv11111112 = (v0) -> {
                            return CommonSeekbar$lambda$0$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv11111112);
                        obj10 = value$iv11111112;
                    } else {
                        obj10 = it$iv7;
                    }
                    function2 = (Function1) obj10;
                }
                if ((i & 256) != 0) {
                    controlScale = 1.0f;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                }
                AnimeLanguage.Companion companion8 = AnimeLanguage.INSTANCE;
                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                AnimeLanguage lang8 = animeLanguageFromCode;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv11111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11111113);
                    obj = value$iv11111113;
                } else {
                    obj = it$iv;
                }
                isDragging$delegate = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv11111114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                    $composer2.updateRememberedValue(value$iv11111114);
                    obj2 = value$iv11111114;
                } else {
                    obj2 = it$iv2;
                }
                dragValue$delegate = (MutableFloatState) obj2;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv11111115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11111115);
                    obj3 = value$iv11111115;
                } else {
                    obj3 = it$iv3;
                }
                hoveredFraction$delegate = (MutableState) obj3;
                seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                unit = Unit.INSTANCE;
                invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                Object it$iv119 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv11111116 = (v2) -> {
                        return CommonSeekbar$lambda$12$0(r0, r1, v2);
                    };
                    unit = unit;
                    $composer2.updateRememberedValue(value$iv11111116);
                    obj4 = value$iv11111116;
                } else {
                    Object value$iv11111117 = (v2) -> {
                        return CommonSeekbar$lambda$12$0(r0, r1, v2);
                    };
                    unit = unit;
                    $composer2.updateRememberedValue(value$iv11111117);
                    obj4 = value$iv11111117;
                }
                EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                    fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                } else if (durationMs > 0) {
                    fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                } else {
                    fCoerceIn = 0.0f;
                }
                progressFraction = fCoerceIn;
                if (durationMs > 0) {
                    fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                } else {
                    fCoerceIn2 = 0.0f;
                }
                bufferedFraction = fCoerceIn2;
                float arg0$iv111115 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                float other$iv1111119 = controlScale;
                float baseTrackHeight8 = Dp.constructor-impl((arg0$iv111115 * other$iv1111119) + 0.0f);
                float arg0$iv111116 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                float other$iv11111110 = controlScale;
                float baseThumbSize8 = Dp.constructor-impl((arg0$iv111116 * other$iv11111110) + 0.0f);
                if (durationMs > 0) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                active = z2;
                if (active) {
                    f = Dp.constructor-impl(2.0f);
                } else {
                    f = Dp.constructor-impl(0.0f);
                }
                float other$iv11111111 = f;
                State trackHeight$delegate8 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight8 + other$iv11111111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                if (active) {
                    f2 = Dp.constructor-impl(4.0f);
                } else {
                    f2 = Dp.constructor-impl(0.0f);
                }
                float other$iv11111112 = f2;
                thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize8 + other$iv11111112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                accentColor = lang8.m548getPrimaryColor0d7_KjU();
                bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                long trackColor8 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv11111118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                    $composer2.updateRememberedValue(value$iv11111118);
                    obj5 = value$iv11111118;
                } else {
                    obj5 = it$iv4;
                }
                barWidthPx$delegate = (MutableFloatState) obj5;
                Modifier modifier$iv119 = modifier;
                int $changed$iv8 = 14 & ($dirty >> 15);
                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv8 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv119 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer2, (14 & ($changed$iv8 >> 3)) | (112 & ($changed$iv8 >> 3)));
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
                ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                Modifier modifierFillMaxWidth$default8 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                float arg0$iv111117 = Dp.constructor-impl((baseThumbSize8 * 2.0f) + 0.0f);
                float other$iv11111113 = Dp.constructor-impl(8.0f);
                modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default8, Dp.constructor-impl(arg0$iv111117 + other$iv11111113 + 0.0f));
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv11111119 = (v1) -> {
                        return CommonSeekbar$lambda$18$0$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv11111119);
                    obj6 = value$iv11111119;
                } else {
                    obj6 = it$iv5;
                }
                modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                if (showPointerTime) {
                    $composer2.startReplaceGroup(-655884265);
                    $composer2.endReplaceGroup();
                    modifier3 = Modifier.Companion;
                } else {
                    $composer2.startReplaceGroup(-655912055);
                    modifier4 = Modifier.Companion;
                    unit2 = Unit.INSTANCE;
                    it$iv6 = $composer2.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv125 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: CommonSeekbar.kt */
                            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                            @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                            @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                            @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                            static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                private int label;
                                private /* synthetic */ Object L$0;
                                private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$hoveredFraction$delegate = mutableState;
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                    Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                    anonymousClass1.L$0 = value;
                                    return anonymousClass1;
                                }

                                private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                    return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                }

                                /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                    */
                                public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                    /*
                                        Method dump skipped, instruction units count: 295
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                }

                                public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                }
                            }

                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                            }
                        };
                        modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                        modifier4 = modifier4;
                        unit2 = unit2;
                        $composer2.updateRememberedValue(value$iv125);
                        obj9 = value$iv125;
                    } else {
                        obj9 = it$iv6;
                    }
                    Modifier modifierPointerInput9 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                    $composer2.endReplaceGroup();
                    modifier3 = modifierPointerInput9;
                }
                modifierThen = modifierOnGloballyPositioned.then(modifier3);
                lValueOf = Long.valueOf(durationMs);
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                Object it$iv1110 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv212 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            long j = durationMs;
                            State<Function1<Long, Unit>> state = seek$delegate;
                            Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                return invoke$lambda$0(r4, r5, r6, v3);
                            }, continuation, 7, (Object) null);
                            return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                            ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierThen = modifierThen;
                    lValueOf = lValueOf;
                    $composer2.updateRememberedValue(value$iv212);
                    obj7 = value$iv212;
                } else {
                    Object value$iv213 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            long j = durationMs;
                            State<Function1<Long, Unit>> state = seek$delegate;
                            Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                return invoke$lambda$0(r4, r5, r6, v3);
                            }, continuation, 7, (Object) null);
                            return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                            ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierThen = modifierThen;
                    lValueOf = lValueOf;
                    $composer2.updateRememberedValue(value$iv213);
                    obj7 = value$iv213;
                }
                modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                lValueOf2 = Long.valueOf(durationMs);
                if (($dirty & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                Object it$iv1111 = $composer2.rememberedValue();
                if (!invalid$iv3) {
                    Object value$iv111111110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            MutableState<Boolean> mutableState = isDragging$delegate;
                            MutableFloatState mutableFloatState = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                            Function1 function10 = (v4) -> {
                                return invoke$lambda$0(r1, r2, r3, r4, v4);
                            };
                            long j = durationMs;
                            MutableState<Boolean> mutableState2 = isDragging$delegate;
                            State<Function1<Long, Unit>> state2 = seek$delegate;
                            MutableFloatState mutableFloatState2 = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                            Function0 function0 = () -> {
                                return invoke$lambda$1(r2, r3, r4, r5, r6);
                            };
                            MutableState<Boolean> mutableState3 = isDragging$delegate;
                            State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                            Function0 function11 = () -> {
                                return invoke$lambda$2(r3, r4);
                            };
                            MutableFloatState mutableFloatState3 = dragValue$delegate;
                            Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function10, function0, function11, (v2, v3) -> {
                                return invoke$lambda$3(r4, r5, v2, v3);
                            }, continuation);
                            return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                            $isDragging$delegate.setValue(Boolean.valueOf(true));
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f10) {
                            Intrinsics.checkNotNullParameter(change, "change");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierPointerInput = modifierPointerInput;
                    lValueOf2 = lValueOf2;
                    $composer2.updateRememberedValue(value$iv111111110);
                    obj8 = value$iv111111110;
                } else {
                    Object value$iv111111111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            MutableState<Boolean> mutableState = isDragging$delegate;
                            MutableFloatState mutableFloatState = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                            Function1 function10 = (v4) -> {
                                return invoke$lambda$0(r1, r2, r3, r4, v4);
                            };
                            long j = durationMs;
                            MutableState<Boolean> mutableState2 = isDragging$delegate;
                            State<Function1<Long, Unit>> state2 = seek$delegate;
                            MutableFloatState mutableFloatState2 = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                            Function0 function0 = () -> {
                                return invoke$lambda$1(r2, r3, r4, r5, r6);
                            };
                            MutableState<Boolean> mutableState3 = isDragging$delegate;
                            State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                            Function0 function11 = () -> {
                                return invoke$lambda$2(r3, r4);
                            };
                            MutableFloatState mutableFloatState3 = dragValue$delegate;
                            Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function10, function0, function11, (v2, v3) -> {
                                return invoke$lambda$3(r4, r5, v2, v3);
                            }, continuation);
                            return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                            $isDragging$delegate.setValue(Boolean.valueOf(true));
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f10) {
                            Intrinsics.checkNotNullParameter(change, "change");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierPointerInput = modifierPointerInput;
                    lValueOf2 = lValueOf2;
                    $composer2.updateRememberedValue(value$iv111111111);
                    obj8 = value$iv111111111;
                }
                Modifier modifier$iv1110 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                Alignment contentAlignment$iv8 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv1110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                int compositeKeyHash$iv$iv1110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1110 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1110);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv1110 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, measurePolicy$iv1110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, localMap$iv$iv1110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, Integer.valueOf(compositeKeyHash$iv$iv1110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1110, materialized$iv$iv1110, ComposeUiNode.Companion.getSetModifier());
                $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                    fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                } else {
                    fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                }
                Float previewFraction8 = fCommonSeekbar$lambda$8;
                if (fCommonSeekbar$lambda$8 != null) {
                    $composer2.startReplaceGroup(-1280948467);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1280948467);
                    $composer2.endReplaceGroup();
                }
                Modifier modifier$iv1111 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate8)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate8) / 2.0f) + 0.0f))), trackColor8, (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicy$iv1111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv1111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1111 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv1111 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, measurePolicy$iv1111, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, localMap$iv$iv1111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, Integer.valueOf(compositeKeyHash$iv$iv1111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111, materialized$iv$iv1111, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                if (bufferedFraction > 0.0f) {
                    $composer2.startReplaceGroup(7859431);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(7600922);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                if (progressFraction > 0.0f) {
                    $composer2.startReplaceGroup(8197703);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(7939194);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (progressFraction > 0.0f) {
                    $composer2.startReplaceGroup(-1279874937);
                    Modifier modifierAlign14 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                    CompositionLocal this_$iv14 = CompositionLocalsKt.getLocalDensity();
                    Density $this$CommonSeekbar_u24lambda_u2418_u244_u2414 = (Density) $composer2.consume(this_$iv14);
                    float arg0$iv111118 = $this$CommonSeekbar_u24lambda_u2418_u244_u2414.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                    float other$iv11111114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                    Dp dp117 = Dp.box-impl(Dp.constructor-impl((arg0$iv111118 - other$iv11111114) + 0.0f));
                    Dp dp118 = Dp.box-impl(Dp.constructor-impl(0.0f));
                    float arg0$iv111119 = $this$CommonSeekbar_u24lambda_u2418_u244_u2414.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                    float other$iv11111115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                    BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign14, Dp.box-impl(RangesKt.coerceIn(dp117, dp118, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv111119 - other$iv11111115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1279874937);
                    Modifier modifierAlign15 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                    CompositionLocal this_$iv15 = CompositionLocalsKt.getLocalDensity();
                    Density $this$CommonSeekbar_u24lambda_u2418_u244_u2415 = (Density) $composer2.consume(this_$iv15);
                    float arg0$iv1111110 = $this$CommonSeekbar_u24lambda_u2418_u244_u2415.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                    float other$iv11111116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                    Dp dp119 = Dp.box-impl(Dp.constructor-impl((arg0$iv1111110 - other$iv11111116) + 0.0f));
                    Dp dp1110 = Dp.box-impl(Dp.constructor-impl(0.0f));
                    float arg0$iv1111111 = $this$CommonSeekbar_u24lambda_u2418_u244_u2415.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                    float other$iv11111117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                    BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign15, Dp.box-impl(RangesKt.coerceIn(dp119, dp1110, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv1111111 - other$iv11111117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                long arg0$iv1111112 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                float other$iv11111118 = controlScale;
                TextUnitKt.checkArithmetic--R2X_6o(arg0$iv1111112);
                long timeSize8 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv1111112), TextUnit.getValue-impl(arg0$iv1111112) * other$iv11111118);
                Modifier modifier$iv1112 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv1112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer2, 6);
                int compositeKeyHash$iv$iv1112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1112 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1112);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv1112 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, measurePolicy$iv1112, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, localMap$iv$iv1112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, Integer.valueOf(compositeKeyHash$iv$iv1112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1112, materialized$iv$iv1112, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope8 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize8, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize8, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier12 = modifier;
                boolean z12 = showPointerTime;
                Function1<? super Boolean, Unit> function10 = function2;
                float f10 = controlScale;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i2 = $dirty;
        i3 = 196608;
        $dirty = i2 | i3;
        if ((i & 64) != 0) {
            if (($changed & 1572864) == 0) {
                i4 = $dirty;
                if ($composer2.changed(showPointerTime)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
            }
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function2)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                }
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i8 = $dirty;
                        if ($composer2.changed(controlScale)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                    }
                    if (($dirty & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        if ((i & 32) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 64) != 0) {
                            showPointerTime = false;
                        }
                        if ((i & 128) != 0) {
                            it$iv7 = $composer2.rememberedValue();
                            if (it$iv7 == Composer.Companion.getEmpty()) {
                                Object value$iv111111112 = (v0) -> {
                                    return CommonSeekbar$lambda$0$0(v0);
                                };
                                $composer2.updateRememberedValue(value$iv111111112);
                                obj10 = value$iv111111112;
                            } else {
                                obj10 = it$iv7;
                            }
                            function2 = (Function1) obj10;
                        }
                        if ((i & 256) != 0) {
                            controlScale = 1.0f;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                        }
                        AnimeLanguage.Companion companion9 = AnimeLanguage.INSTANCE;
                        animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                        if (animeLanguageFromCode == null) {
                            animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                        }
                        AnimeLanguage lang9 = animeLanguageFromCode;
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv111111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv111111113);
                            obj = value$iv111111113;
                        } else {
                            obj = it$iv;
                        }
                        isDragging$delegate = (MutableState) obj;
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv111111114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                            $composer2.updateRememberedValue(value$iv111111114);
                            obj2 = value$iv111111114;
                        } else {
                            obj2 = it$iv2;
                        }
                        dragValue$delegate = (MutableFloatState) obj2;
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv111111115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv111111115);
                            obj3 = value$iv111111115;
                        } else {
                            obj3 = it$iv3;
                        }
                        hoveredFraction$delegate = (MutableState) obj3;
                        seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                        notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                        unit = Unit.INSTANCE;
                        invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                        Object it$iv1112 = $composer2.rememberedValue();
                        if (!invalid$iv) {
                            Object value$iv111111116 = (v2) -> {
                                return CommonSeekbar$lambda$12$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv111111116);
                            obj4 = value$iv111111116;
                        } else {
                            Object value$iv111111117 = (v2) -> {
                                return CommonSeekbar$lambda$12$0(r0, r1, v2);
                            };
                            unit = unit;
                            $composer2.updateRememberedValue(value$iv111111117);
                            obj4 = value$iv111111117;
                        }
                        EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                        if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                            fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                        } else if (durationMs > 0) {
                            fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                        } else {
                            fCoerceIn = 0.0f;
                        }
                        progressFraction = fCoerceIn;
                        if (durationMs > 0) {
                            fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                        } else {
                            fCoerceIn2 = 0.0f;
                        }
                        bufferedFraction = fCoerceIn2;
                        float arg0$iv1111113 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                        float other$iv11111119 = controlScale;
                        float baseTrackHeight9 = Dp.constructor-impl((arg0$iv1111113 * other$iv11111119) + 0.0f);
                        float arg0$iv1111114 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                        float other$iv111111110 = controlScale;
                        float baseThumbSize9 = Dp.constructor-impl((arg0$iv1111114 * other$iv111111110) + 0.0f);
                        if (durationMs > 0) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        active = z2;
                        if (active) {
                            f = Dp.constructor-impl(2.0f);
                        } else {
                            f = Dp.constructor-impl(0.0f);
                        }
                        float other$iv111111111 = f;
                        State trackHeight$delegate9 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight9 + other$iv111111111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                        if (active) {
                            f2 = Dp.constructor-impl(4.0f);
                        } else {
                            f2 = Dp.constructor-impl(0.0f);
                        }
                        float other$iv111111112 = f2;
                        thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize9 + other$iv111111112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                        accentColor = lang9.m548getPrimaryColor0d7_KjU();
                        bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        long trackColor9 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv111111118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                            $composer2.updateRememberedValue(value$iv111111118);
                            obj5 = value$iv111111118;
                        } else {
                            obj5 = it$iv4;
                        }
                        barWidthPx$delegate = (MutableFloatState) obj5;
                        Modifier modifier$iv1113 = modifier;
                        int $changed$iv9 = 14 & ($dirty >> 15);
                        Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv9 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv1113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer2, (14 & ($changed$iv9 >> 3)) | (112 & ($changed$iv9 >> 3)));
                        int compositeKeyHash$iv$iv1113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv1113 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1113);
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
                        Composer $this$Layout_u24lambda_u240$iv$iv1113 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1113, measurePolicy$iv1113, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1113, localMap$iv$iv1113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1113, Integer.valueOf(compositeKeyHash$iv$iv1113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1113, materialized$iv$iv1113, ComposeUiNode.Companion.getSetModifier());
                        ColumnScope columnScope9 = ColumnScopeInstance.INSTANCE;
                        Modifier modifierFillMaxWidth$default9 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        float arg0$iv1111115 = Dp.constructor-impl((baseThumbSize9 * 2.0f) + 0.0f);
                        float other$iv111111113 = Dp.constructor-impl(8.0f);
                        modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default9, Dp.constructor-impl(arg0$iv1111115 + other$iv111111113 + 0.0f));
                        it$iv5 = $composer2.rememberedValue();
                        if (it$iv5 == Composer.Companion.getEmpty()) {
                            Object value$iv111111119 = (v1) -> {
                                return CommonSeekbar$lambda$18$0$0(r0, v1);
                            };
                            modifier2 = modifier2;
                            $composer2.updateRememberedValue(value$iv111111119);
                            obj6 = value$iv111111119;
                        } else {
                            obj6 = it$iv5;
                        }
                        modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                        if (showPointerTime) {
                            $composer2.startReplaceGroup(-655884265);
                            $composer2.endReplaceGroup();
                            modifier3 = Modifier.Companion;
                        } else {
                            $composer2.startReplaceGroup(-655912055);
                            modifier4 = Modifier.Companion;
                            unit2 = Unit.INSTANCE;
                            it$iv6 = $composer2.rememberedValue();
                            if (it$iv6 == Composer.Companion.getEmpty()) {
                                Object value$iv126 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                                    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                                    /* JADX INFO: compiled from: CommonSeekbar.kt */
                                    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                                    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                                    @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                                    @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                                    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                        private int label;
                                        private /* synthetic */ Object L$0;
                                        private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                            super(2, continuation);
                                            this.$hoveredFraction$delegate = mutableState;
                                        }

                                        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                            Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                            anonymousClass1.L$0 = value;
                                            return anonymousClass1;
                                        }

                                        private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                        }

                                        /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                        /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                        /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                            */
                                        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                            /*
                                                Method dump skipped, instruction units count: 295
                                                To view this dump add '--comments-level debug' option
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                        }

                                        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                            return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                        }
                                    }

                                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                        Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                        return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                                    }
                                };
                                modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                                modifier4 = modifier4;
                                unit2 = unit2;
                                $composer2.updateRememberedValue(value$iv126);
                                obj9 = value$iv126;
                            } else {
                                obj9 = it$iv6;
                            }
                            Modifier modifierPointerInput10 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                            $composer2.endReplaceGroup();
                            modifier3 = modifierPointerInput10;
                        }
                        modifierThen = modifierOnGloballyPositioned.then(modifier3);
                        lValueOf = Long.valueOf(durationMs);
                        if (($dirty & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                        Object it$iv1113 = $composer2.rememberedValue();
                        if (!invalid$iv2) {
                            Object value$iv214 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    long j = durationMs;
                                    State<Function1<Long, Unit>> state = seek$delegate;
                                    Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                        return invoke$lambda$0(r4, r5, r6, v3);
                                    }, continuation, 7, (Object) null);
                                    return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                                }

                                /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                    ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierThen = modifierThen;
                            lValueOf = lValueOf;
                            $composer2.updateRememberedValue(value$iv214);
                            obj7 = value$iv214;
                        } else {
                            Object value$iv215 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    long j = durationMs;
                                    State<Function1<Long, Unit>> state = seek$delegate;
                                    Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                        return invoke$lambda$0(r4, r5, r6, v3);
                                    }, continuation, 7, (Object) null);
                                    return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                                }

                                /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                    ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierThen = modifierThen;
                            lValueOf = lValueOf;
                            $composer2.updateRememberedValue(value$iv215);
                            obj7 = value$iv215;
                        }
                        modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                        lValueOf2 = Long.valueOf(durationMs);
                        if (($dirty & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                        Object it$iv1114 = $composer2.rememberedValue();
                        if (!invalid$iv3) {
                            Object value$iv1111111110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    MutableState<Boolean> mutableState = isDragging$delegate;
                                    MutableFloatState mutableFloatState = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                    Function1 function11 = (v4) -> {
                                        return invoke$lambda$0(r1, r2, r3, r4, v4);
                                    };
                                    long j = durationMs;
                                    MutableState<Boolean> mutableState2 = isDragging$delegate;
                                    State<Function1<Long, Unit>> state2 = seek$delegate;
                                    MutableFloatState mutableFloatState2 = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                    Function0 function0 = () -> {
                                        return invoke$lambda$1(r2, r3, r4, r5, r6);
                                    };
                                    MutableState<Boolean> mutableState3 = isDragging$delegate;
                                    State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                    Function0 function12 = () -> {
                                        return invoke$lambda$2(r3, r4);
                                    };
                                    MutableFloatState mutableFloatState3 = dragValue$delegate;
                                    Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function11, function0, function12, (v2, v3) -> {
                                        return invoke$lambda$3(r4, r5, v2, v3);
                                    }, continuation);
                                    return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(true));
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f11) {
                                    Intrinsics.checkNotNullParameter(change, "change");
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierPointerInput = modifierPointerInput;
                            lValueOf2 = lValueOf2;
                            $composer2.updateRememberedValue(value$iv1111111110);
                            obj8 = value$iv1111111110;
                        } else {
                            Object value$iv1111111111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    if (durationMs <= 0) {
                                        return Unit.INSTANCE;
                                    }
                                    MutableState<Boolean> mutableState = isDragging$delegate;
                                    MutableFloatState mutableFloatState = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                    Function1 function11 = (v4) -> {
                                        return invoke$lambda$0(r1, r2, r3, r4, v4);
                                    };
                                    long j = durationMs;
                                    MutableState<Boolean> mutableState2 = isDragging$delegate;
                                    State<Function1<Long, Unit>> state2 = seek$delegate;
                                    MutableFloatState mutableFloatState2 = dragValue$delegate;
                                    State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                    Function0 function0 = () -> {
                                        return invoke$lambda$1(r2, r3, r4, r5, r6);
                                    };
                                    MutableState<Boolean> mutableState3 = isDragging$delegate;
                                    State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                    Function0 function12 = () -> {
                                        return invoke$lambda$2(r3, r4);
                                    };
                                    MutableFloatState mutableFloatState3 = dragValue$delegate;
                                    Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function11, function0, function12, (v2, v3) -> {
                                        return invoke$lambda$3(r4, r5, v2, v3);
                                    }, continuation);
                                    return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(true));
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                    $isDragging$delegate.setValue(Boolean.valueOf(false));
                                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f11) {
                                    Intrinsics.checkNotNullParameter(change, "change");
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                    $this_pointerInput.getSize-YbymL2g();
                                    mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                    return Unit.INSTANCE;
                                }
                            };
                            modifierPointerInput = modifierPointerInput;
                            lValueOf2 = lValueOf2;
                            $composer2.updateRememberedValue(value$iv1111111111);
                            obj8 = value$iv1111111111;
                        }
                        Modifier modifier$iv1114 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                        Alignment contentAlignment$iv9 = Alignment.Companion.getCenter();
                        MeasurePolicy measurePolicy$iv1114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                        int compositeKeyHash$iv$iv1114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv1114 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1114);
                        factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv2);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv1114 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1114, measurePolicy$iv1114, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1114, localMap$iv$iv1114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1114, Integer.valueOf(compositeKeyHash$iv$iv1114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1114, materialized$iv$iv1114, ComposeUiNode.Companion.getSetModifier());
                        $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                        if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                            fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                        } else {
                            fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                        }
                        Float previewFraction9 = fCommonSeekbar$lambda$8;
                        if (fCommonSeekbar$lambda$8 != null) {
                            $composer2.startReplaceGroup(-1280948467);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1280948467);
                            $composer2.endReplaceGroup();
                        }
                        Modifier modifier$iv1115 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate9)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate9) / 2.0f) + 0.0f))), trackColor9, (Shape) null, 2, (Object) null);
                        MeasurePolicy measurePolicy$iv1115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                        int compositeKeyHash$iv$iv1115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv1115 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1115);
                        factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv3);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv1115 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1115, measurePolicy$iv1115, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1115, localMap$iv$iv1115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1115, Integer.valueOf(compositeKeyHash$iv$iv1115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1115, materialized$iv$iv1115, ComposeUiNode.Companion.getSetModifier());
                        BoxScope boxScope9 = BoxScopeInstance.INSTANCE;
                        if (bufferedFraction > 0.0f) {
                            $composer2.startReplaceGroup(7859431);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(7600922);
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        if (progressFraction > 0.0f) {
                            $composer2.startReplaceGroup(8197703);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(7939194);
                            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        if (progressFraction > 0.0f) {
                            $composer2.startReplaceGroup(-1279874937);
                            Modifier modifierAlign16 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                            CompositionLocal this_$iv16 = CompositionLocalsKt.getLocalDensity();
                            Density $this$CommonSeekbar_u24lambda_u2418_u244_u2416 = (Density) $composer2.consume(this_$iv16);
                            float arg0$iv1111116 = $this$CommonSeekbar_u24lambda_u2418_u244_u2416.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                            float other$iv111111114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                            Dp dp1111 = Dp.box-impl(Dp.constructor-impl((arg0$iv1111116 - other$iv111111114) + 0.0f));
                            Dp dp1112 = Dp.box-impl(Dp.constructor-impl(0.0f));
                            float arg0$iv1111117 = $this$CommonSeekbar_u24lambda_u2418_u244_u2416.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                            float other$iv111111115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                            BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign16, Dp.box-impl(RangesKt.coerceIn(dp1111, dp1112, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv1111117 - other$iv111111115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-1279874937);
                            Modifier modifierAlign17 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                            CompositionLocal this_$iv17 = CompositionLocalsKt.getLocalDensity();
                            Density $this$CommonSeekbar_u24lambda_u2418_u244_u2417 = (Density) $composer2.consume(this_$iv17);
                            float arg0$iv1111118 = $this$CommonSeekbar_u24lambda_u2418_u244_u2417.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                            float other$iv111111116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                            Dp dp1113 = Dp.box-impl(Dp.constructor-impl((arg0$iv1111118 - other$iv111111116) + 0.0f));
                            Dp dp1114 = Dp.box-impl(Dp.constructor-impl(0.0f));
                            float arg0$iv1111119 = $this$CommonSeekbar_u24lambda_u2418_u244_u2417.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                            float other$iv111111117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                            BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign17, Dp.box-impl(RangesKt.coerceIn(dp1113, dp1114, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv1111119 - other$iv111111117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endNode();
                        long arg0$iv11111110 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                        float other$iv111111118 = controlScale;
                        TextUnitKt.checkArithmetic--R2X_6o(arg0$iv11111110);
                        long timeSize9 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv11111110), TextUnit.getValue-impl(arg0$iv11111110) * other$iv111111118);
                        Modifier modifier$iv1116 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                        Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical verticalAlignment$iv9 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv1116 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv9, $composer2, 6);
                        int compositeKeyHash$iv$iv1116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv1116 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1116);
                        factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(factory$iv$iv$iv4);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv1116 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1116, measurePolicy$iv1116, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1116, localMap$iv$iv1116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1116, Integer.valueOf(compositeKeyHash$iv$iv1116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                        Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1116, materialized$iv$iv1116, ComposeUiNode.Companion.getSetModifier());
                        RowScope rowScope9 = RowScopeInstance.INSTANCE;
                        TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize9, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                        TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize9, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                        $composer2.endNode();
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier13 = modifier;
                        boolean z13 = showPointerTime;
                        Function1<? super Boolean, Unit> function11 = function2;
                        float f11 = controlScale;
                        scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                            return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                        });
                    }
                }
                i8 = $dirty;
                i9 = 100663296;
                $dirty = i8 | i9;
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        showPointerTime = false;
                    }
                    if ((i & 128) != 0) {
                        it$iv7 = $composer2.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111112 = (v0) -> {
                                return CommonSeekbar$lambda$0$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv1111111112);
                            obj10 = value$iv1111111112;
                        } else {
                            obj10 = it$iv7;
                        }
                        function2 = (Function1) obj10;
                    }
                    if ((i & 256) != 0) {
                        controlScale = 1.0f;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                    }
                    AnimeLanguage.Companion companion10 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    AnimeLanguage lang10 = animeLanguageFromCode;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv1111111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1111111113);
                        obj = value$iv1111111113;
                    } else {
                        obj = it$iv;
                    }
                    isDragging$delegate = (MutableState) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                        $composer2.updateRememberedValue(value$iv1111111114);
                        obj2 = value$iv1111111114;
                    } else {
                        obj2 = it$iv2;
                    }
                    dragValue$delegate = (MutableFloatState) obj2;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1111111115);
                        obj3 = value$iv1111111115;
                    } else {
                        obj3 = it$iv3;
                    }
                    hoveredFraction$delegate = (MutableState) obj3;
                    seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                    notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                    unit = Unit.INSTANCE;
                    invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                    Object it$iv1115 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv1111111116 = (v2) -> {
                            return CommonSeekbar$lambda$12$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv1111111116);
                        obj4 = value$iv1111111116;
                    } else {
                        Object value$iv1111111117 = (v2) -> {
                            return CommonSeekbar$lambda$12$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv1111111117);
                        obj4 = value$iv1111111117;
                    }
                    EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                    if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                        fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                    } else if (durationMs > 0) {
                        fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                    } else {
                        fCoerceIn = 0.0f;
                    }
                    progressFraction = fCoerceIn;
                    if (durationMs > 0) {
                        fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                    } else {
                        fCoerceIn2 = 0.0f;
                    }
                    bufferedFraction = fCoerceIn2;
                    float arg0$iv11111111 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                    float other$iv111111119 = controlScale;
                    float baseTrackHeight10 = Dp.constructor-impl((arg0$iv11111111 * other$iv111111119) + 0.0f);
                    float arg0$iv11111112 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                    float other$iv1111111110 = controlScale;
                    float baseThumbSize10 = Dp.constructor-impl((arg0$iv11111112 * other$iv1111111110) + 0.0f);
                    if (durationMs > 0) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    active = z2;
                    if (active) {
                        f = Dp.constructor-impl(2.0f);
                    } else {
                        f = Dp.constructor-impl(0.0f);
                    }
                    float other$iv1111111111 = f;
                    State trackHeight$delegate10 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight10 + other$iv1111111111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                    if (active) {
                        f2 = Dp.constructor-impl(4.0f);
                    } else {
                        f2 = Dp.constructor-impl(0.0f);
                    }
                    float other$iv1111111112 = f2;
                    thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize10 + other$iv1111111112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                    accentColor = lang10.m548getPrimaryColor0d7_KjU();
                    bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    long trackColor10 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                        $composer2.updateRememberedValue(value$iv1111111118);
                        obj5 = value$iv1111111118;
                    } else {
                        obj5 = it$iv4;
                    }
                    barWidthPx$delegate = (MutableFloatState) obj5;
                    Modifier modifier$iv1117 = modifier;
                    int $changed$iv10 = 14 & ($dirty >> 15);
                    Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv10 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv1117 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv10, $composer2, (14 & ($changed$iv10 >> 3)) | (112 & ($changed$iv10 >> 3)));
                    int compositeKeyHash$iv$iv1117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1117 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1117);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv1117 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1117, measurePolicy$iv1117, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1117, localMap$iv$iv1117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1117, Integer.valueOf(compositeKeyHash$iv$iv1117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1117, materialized$iv$iv1117, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope10 = ColumnScopeInstance.INSTANCE;
                    Modifier modifierFillMaxWidth$default10 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    float arg0$iv11111113 = Dp.constructor-impl((baseThumbSize10 * 2.0f) + 0.0f);
                    float other$iv1111111113 = Dp.constructor-impl(8.0f);
                    modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default10, Dp.constructor-impl(arg0$iv11111113 + other$iv1111111113 + 0.0f));
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111119 = (v1) -> {
                            return CommonSeekbar$lambda$18$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv1111111119);
                        obj6 = value$iv1111111119;
                    } else {
                        obj6 = it$iv5;
                    }
                    modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                    if (showPointerTime) {
                        $composer2.startReplaceGroup(-655884265);
                        $composer2.endReplaceGroup();
                        modifier3 = Modifier.Companion;
                    } else {
                        $composer2.startReplaceGroup(-655912055);
                        modifier4 = Modifier.Companion;
                        unit2 = Unit.INSTANCE;
                        it$iv6 = $composer2.rememberedValue();
                        if (it$iv6 == Composer.Companion.getEmpty()) {
                            Object value$iv127 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: CommonSeekbar.kt */
                                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                                @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                                @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                                static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                    private int label;
                                    private /* synthetic */ Object L$0;
                                    private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$hoveredFraction$delegate = mutableState;
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                        Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                        anonymousClass1.L$0 = value;
                                        return anonymousClass1;
                                    }

                                    private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                    /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                    /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                        */
                                    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                        /*
                                            Method dump skipped, instruction units count: 295
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                    }

                                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                    }
                                }

                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                    return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                                }
                            };
                            modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                            modifier4 = modifier4;
                            unit2 = unit2;
                            $composer2.updateRememberedValue(value$iv127);
                            obj9 = value$iv127;
                        } else {
                            obj9 = it$iv6;
                        }
                        Modifier modifierPointerInput11 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                        $composer2.endReplaceGroup();
                        modifier3 = modifierPointerInput11;
                    }
                    modifierThen = modifierOnGloballyPositioned.then(modifier3);
                    lValueOf = Long.valueOf(durationMs);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                    Object it$iv1116 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Object value$iv216 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                long j = durationMs;
                                State<Function1<Long, Unit>> state = seek$delegate;
                                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                    return invoke$lambda$0(r4, r5, r6, v3);
                                }, continuation, 7, (Object) null);
                                return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierThen = modifierThen;
                        lValueOf = lValueOf;
                        $composer2.updateRememberedValue(value$iv216);
                        obj7 = value$iv216;
                    } else {
                        Object value$iv217 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                long j = durationMs;
                                State<Function1<Long, Unit>> state = seek$delegate;
                                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                    return invoke$lambda$0(r4, r5, r6, v3);
                                }, continuation, 7, (Object) null);
                                return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierThen = modifierThen;
                        lValueOf = lValueOf;
                        $composer2.updateRememberedValue(value$iv217);
                        obj7 = value$iv217;
                    }
                    modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                    lValueOf2 = Long.valueOf(durationMs);
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                    Object it$iv1117 = $composer2.rememberedValue();
                    if (!invalid$iv3) {
                        Object value$iv11111111110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                MutableState<Boolean> mutableState = isDragging$delegate;
                                MutableFloatState mutableFloatState = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                Function1 function12 = (v4) -> {
                                    return invoke$lambda$0(r1, r2, r3, r4, v4);
                                };
                                long j = durationMs;
                                MutableState<Boolean> mutableState2 = isDragging$delegate;
                                State<Function1<Long, Unit>> state2 = seek$delegate;
                                MutableFloatState mutableFloatState2 = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                Function0 function0 = () -> {
                                    return invoke$lambda$1(r2, r3, r4, r5, r6);
                                };
                                MutableState<Boolean> mutableState3 = isDragging$delegate;
                                State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                Function0 function13 = () -> {
                                    return invoke$lambda$2(r3, r4);
                                };
                                MutableFloatState mutableFloatState3 = dragValue$delegate;
                                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function12, function0, function13, (v2, v3) -> {
                                    return invoke$lambda$3(r4, r5, v2, v3);
                                }, continuation);
                                return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                $isDragging$delegate.setValue(Boolean.valueOf(true));
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f12) {
                                Intrinsics.checkNotNullParameter(change, "change");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierPointerInput = modifierPointerInput;
                        lValueOf2 = lValueOf2;
                        $composer2.updateRememberedValue(value$iv11111111110);
                        obj8 = value$iv11111111110;
                    } else {
                        Object value$iv11111111111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                MutableState<Boolean> mutableState = isDragging$delegate;
                                MutableFloatState mutableFloatState = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                Function1 function12 = (v4) -> {
                                    return invoke$lambda$0(r1, r2, r3, r4, v4);
                                };
                                long j = durationMs;
                                MutableState<Boolean> mutableState2 = isDragging$delegate;
                                State<Function1<Long, Unit>> state2 = seek$delegate;
                                MutableFloatState mutableFloatState2 = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                Function0 function0 = () -> {
                                    return invoke$lambda$1(r2, r3, r4, r5, r6);
                                };
                                MutableState<Boolean> mutableState3 = isDragging$delegate;
                                State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                Function0 function13 = () -> {
                                    return invoke$lambda$2(r3, r4);
                                };
                                MutableFloatState mutableFloatState3 = dragValue$delegate;
                                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function12, function0, function13, (v2, v3) -> {
                                    return invoke$lambda$3(r4, r5, v2, v3);
                                }, continuation);
                                return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                $isDragging$delegate.setValue(Boolean.valueOf(true));
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f12) {
                                Intrinsics.checkNotNullParameter(change, "change");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierPointerInput = modifierPointerInput;
                        lValueOf2 = lValueOf2;
                        $composer2.updateRememberedValue(value$iv11111111111);
                        obj8 = value$iv11111111111;
                    }
                    Modifier modifier$iv1118 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                    Alignment contentAlignment$iv10 = Alignment.Companion.getCenter();
                    MeasurePolicy measurePolicy$iv1118 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
                    int compositeKeyHash$iv$iv1118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1118 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1118);
                    factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv2);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv1118 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1118, measurePolicy$iv1118, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1118, localMap$iv$iv1118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1118, Integer.valueOf(compositeKeyHash$iv$iv1118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1118, materialized$iv$iv1118, ComposeUiNode.Companion.getSetModifier());
                    $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                    if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                        fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                    } else {
                        fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                    }
                    Float previewFraction10 = fCommonSeekbar$lambda$8;
                    if (fCommonSeekbar$lambda$8 != null) {
                        $composer2.startReplaceGroup(-1280948467);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1280948467);
                        $composer2.endReplaceGroup();
                    }
                    Modifier modifier$iv1119 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate10)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate10) / 2.0f) + 0.0f))), trackColor10, (Shape) null, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv1119 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv1119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv1119 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1119);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv1119 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1119, measurePolicy$iv1119, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1119, localMap$iv$iv1119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1119, Integer.valueOf(compositeKeyHash$iv$iv1119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1119, materialized$iv$iv1119, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope10 = BoxScopeInstance.INSTANCE;
                    if (bufferedFraction > 0.0f) {
                        $composer2.startReplaceGroup(7859431);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(7600922);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    if (progressFraction > 0.0f) {
                        $composer2.startReplaceGroup(8197703);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(7939194);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (progressFraction > 0.0f) {
                        $composer2.startReplaceGroup(-1279874937);
                        Modifier modifierAlign18 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                        CompositionLocal this_$iv18 = CompositionLocalsKt.getLocalDensity();
                        Density $this$CommonSeekbar_u24lambda_u2418_u244_u2418 = (Density) $composer2.consume(this_$iv18);
                        float arg0$iv11111114 = $this$CommonSeekbar_u24lambda_u2418_u244_u2418.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                        float other$iv1111111114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                        Dp dp1115 = Dp.box-impl(Dp.constructor-impl((arg0$iv11111114 - other$iv1111111114) + 0.0f));
                        Dp dp1116 = Dp.box-impl(Dp.constructor-impl(0.0f));
                        float arg0$iv11111115 = $this$CommonSeekbar_u24lambda_u2418_u244_u2418.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                        float other$iv1111111115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                        BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign18, Dp.box-impl(RangesKt.coerceIn(dp1115, dp1116, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv11111115 - other$iv1111111115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1279874937);
                        Modifier modifierAlign19 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                        CompositionLocal this_$iv19 = CompositionLocalsKt.getLocalDensity();
                        Density $this$CommonSeekbar_u24lambda_u2418_u244_u2419 = (Density) $composer2.consume(this_$iv19);
                        float arg0$iv11111116 = $this$CommonSeekbar_u24lambda_u2418_u244_u2419.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                        float other$iv1111111116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                        Dp dp1117 = Dp.box-impl(Dp.constructor-impl((arg0$iv11111116 - other$iv1111111116) + 0.0f));
                        Dp dp1118 = Dp.box-impl(Dp.constructor-impl(0.0f));
                        float arg0$iv11111117 = $this$CommonSeekbar_u24lambda_u2418_u244_u2419.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                        float other$iv1111111117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                        BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign19, Dp.box-impl(RangesKt.coerceIn(dp1117, dp1118, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv11111117 - other$iv1111111117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    long arg0$iv11111118 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                    float other$iv1111111118 = controlScale;
                    TextUnitKt.checkArithmetic--R2X_6o(arg0$iv11111118);
                    long timeSize10 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv11111118), TextUnit.getValue-impl(arg0$iv11111118) * other$iv1111111118);
                    Modifier modifier$iv11110 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical verticalAlignment$iv10 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv11110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv10, $composer2, 6);
                    int compositeKeyHash$iv$iv11110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11110 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11110);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv11110 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11110, measurePolicy$iv11110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11110, localMap$iv$iv11110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11110, Integer.valueOf(compositeKeyHash$iv$iv11110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11110, materialized$iv$iv11110, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope10 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize10, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                    TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize10, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier14 = modifier;
                    boolean z14 = showPointerTime;
                    Function1<? super Boolean, Unit> function12 = function2;
                    float f12 = controlScale;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i6 = $dirty;
            i7 = User32.WS_CAPTION;
            $dirty = i6 | i7;
            if ((i & 256) != 0) {
                if (($changed & 100663296) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(controlScale)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                }
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        showPointerTime = false;
                    }
                    if ((i & 128) != 0) {
                        it$iv7 = $composer2.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            Object value$iv11111111112 = (v0) -> {
                                return CommonSeekbar$lambda$0$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv11111111112);
                            obj10 = value$iv11111111112;
                        } else {
                            obj10 = it$iv7;
                        }
                        function2 = (Function1) obj10;
                    }
                    if ((i & 256) != 0) {
                        controlScale = 1.0f;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                    }
                    AnimeLanguage.Companion companion11 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    AnimeLanguage lang11 = animeLanguageFromCode;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv11111111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv11111111113);
                        obj = value$iv11111111113;
                    } else {
                        obj = it$iv;
                    }
                    isDragging$delegate = (MutableState) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv11111111114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                        $composer2.updateRememberedValue(value$iv11111111114);
                        obj2 = value$iv11111111114;
                    } else {
                        obj2 = it$iv2;
                    }
                    dragValue$delegate = (MutableFloatState) obj2;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv11111111115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv11111111115);
                        obj3 = value$iv11111111115;
                    } else {
                        obj3 = it$iv3;
                    }
                    hoveredFraction$delegate = (MutableState) obj3;
                    seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                    notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                    unit = Unit.INSTANCE;
                    invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                    Object it$iv1118 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv11111111116 = (v2) -> {
                            return CommonSeekbar$lambda$12$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv11111111116);
                        obj4 = value$iv11111111116;
                    } else {
                        Object value$iv11111111117 = (v2) -> {
                            return CommonSeekbar$lambda$12$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv11111111117);
                        obj4 = value$iv11111111117;
                    }
                    EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                    if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                        fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                    } else if (durationMs > 0) {
                        fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                    } else {
                        fCoerceIn = 0.0f;
                    }
                    progressFraction = fCoerceIn;
                    if (durationMs > 0) {
                        fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                    } else {
                        fCoerceIn2 = 0.0f;
                    }
                    bufferedFraction = fCoerceIn2;
                    float arg0$iv11111119 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                    float other$iv1111111119 = controlScale;
                    float baseTrackHeight11 = Dp.constructor-impl((arg0$iv11111119 * other$iv1111111119) + 0.0f);
                    float arg0$iv111111110 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                    float other$iv11111111110 = controlScale;
                    float baseThumbSize11 = Dp.constructor-impl((arg0$iv111111110 * other$iv11111111110) + 0.0f);
                    if (durationMs > 0) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    active = z2;
                    if (active) {
                        f = Dp.constructor-impl(2.0f);
                    } else {
                        f = Dp.constructor-impl(0.0f);
                    }
                    float other$iv11111111111 = f;
                    State trackHeight$delegate11 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight11 + other$iv11111111111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                    if (active) {
                        f2 = Dp.constructor-impl(4.0f);
                    } else {
                        f2 = Dp.constructor-impl(0.0f);
                    }
                    float other$iv11111111112 = f2;
                    thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize11 + other$iv11111111112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                    accentColor = lang11.m548getPrimaryColor0d7_KjU();
                    bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    long trackColor11 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv11111111118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                        $composer2.updateRememberedValue(value$iv11111111118);
                        obj5 = value$iv11111111118;
                    } else {
                        obj5 = it$iv4;
                    }
                    barWidthPx$delegate = (MutableFloatState) obj5;
                    Modifier modifier$iv11111 = modifier;
                    int $changed$iv11 = 14 & ($dirty >> 15);
                    Arrangement.Vertical verticalArrangement$iv11 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv11 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv11111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11, horizontalAlignment$iv11, $composer2, (14 & ($changed$iv11 >> 3)) | (112 & ($changed$iv11 >> 3)));
                    int compositeKeyHash$iv$iv11111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11111 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11111);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv11111 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111, measurePolicy$iv11111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111, localMap$iv$iv11111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111, Integer.valueOf(compositeKeyHash$iv$iv11111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11111, materialized$iv$iv11111, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope11 = ColumnScopeInstance.INSTANCE;
                    Modifier modifierFillMaxWidth$default11 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    float arg0$iv111111111 = Dp.constructor-impl((baseThumbSize11 * 2.0f) + 0.0f);
                    float other$iv11111111113 = Dp.constructor-impl(8.0f);
                    modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default11, Dp.constructor-impl(arg0$iv111111111 + other$iv11111111113 + 0.0f));
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv11111111119 = (v1) -> {
                            return CommonSeekbar$lambda$18$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv11111111119);
                        obj6 = value$iv11111111119;
                    } else {
                        obj6 = it$iv5;
                    }
                    modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                    if (showPointerTime) {
                        $composer2.startReplaceGroup(-655884265);
                        $composer2.endReplaceGroup();
                        modifier3 = Modifier.Companion;
                    } else {
                        $composer2.startReplaceGroup(-655912055);
                        modifier4 = Modifier.Companion;
                        unit2 = Unit.INSTANCE;
                        it$iv6 = $composer2.rememberedValue();
                        if (it$iv6 == Composer.Companion.getEmpty()) {
                            Object value$iv128 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: CommonSeekbar.kt */
                                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                                @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                                @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                                static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                    private int label;
                                    private /* synthetic */ Object L$0;
                                    private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$hoveredFraction$delegate = mutableState;
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                        Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                        anonymousClass1.L$0 = value;
                                        return anonymousClass1;
                                    }

                                    private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                    /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                    /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                        */
                                    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                        /*
                                            Method dump skipped, instruction units count: 295
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                    }

                                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                    }
                                }

                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                    return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                                }
                            };
                            modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                            modifier4 = modifier4;
                            unit2 = unit2;
                            $composer2.updateRememberedValue(value$iv128);
                            obj9 = value$iv128;
                        } else {
                            obj9 = it$iv6;
                        }
                        Modifier modifierPointerInput12 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                        $composer2.endReplaceGroup();
                        modifier3 = modifierPointerInput12;
                    }
                    modifierThen = modifierOnGloballyPositioned.then(modifier3);
                    lValueOf = Long.valueOf(durationMs);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                    Object it$iv1119 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Object value$iv218 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                long j = durationMs;
                                State<Function1<Long, Unit>> state = seek$delegate;
                                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                    return invoke$lambda$0(r4, r5, r6, v3);
                                }, continuation, 7, (Object) null);
                                return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierThen = modifierThen;
                        lValueOf = lValueOf;
                        $composer2.updateRememberedValue(value$iv218);
                        obj7 = value$iv218;
                    } else {
                        Object value$iv219 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                long j = durationMs;
                                State<Function1<Long, Unit>> state = seek$delegate;
                                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                    return invoke$lambda$0(r4, r5, r6, v3);
                                }, continuation, 7, (Object) null);
                                return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierThen = modifierThen;
                        lValueOf = lValueOf;
                        $composer2.updateRememberedValue(value$iv219);
                        obj7 = value$iv219;
                    }
                    modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                    lValueOf2 = Long.valueOf(durationMs);
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                    Object it$iv11110 = $composer2.rememberedValue();
                    if (!invalid$iv3) {
                        Object value$iv111111111110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                MutableState<Boolean> mutableState = isDragging$delegate;
                                MutableFloatState mutableFloatState = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                Function1 function13 = (v4) -> {
                                    return invoke$lambda$0(r1, r2, r3, r4, v4);
                                };
                                long j = durationMs;
                                MutableState<Boolean> mutableState2 = isDragging$delegate;
                                State<Function1<Long, Unit>> state2 = seek$delegate;
                                MutableFloatState mutableFloatState2 = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                Function0 function0 = () -> {
                                    return invoke$lambda$1(r2, r3, r4, r5, r6);
                                };
                                MutableState<Boolean> mutableState3 = isDragging$delegate;
                                State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                Function0 function14 = () -> {
                                    return invoke$lambda$2(r3, r4);
                                };
                                MutableFloatState mutableFloatState3 = dragValue$delegate;
                                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function13, function0, function14, (v2, v3) -> {
                                    return invoke$lambda$3(r4, r5, v2, v3);
                                }, continuation);
                                return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                $isDragging$delegate.setValue(Boolean.valueOf(true));
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f13) {
                                Intrinsics.checkNotNullParameter(change, "change");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierPointerInput = modifierPointerInput;
                        lValueOf2 = lValueOf2;
                        $composer2.updateRememberedValue(value$iv111111111110);
                        obj8 = value$iv111111111110;
                    } else {
                        Object value$iv111111111111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                MutableState<Boolean> mutableState = isDragging$delegate;
                                MutableFloatState mutableFloatState = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                Function1 function13 = (v4) -> {
                                    return invoke$lambda$0(r1, r2, r3, r4, v4);
                                };
                                long j = durationMs;
                                MutableState<Boolean> mutableState2 = isDragging$delegate;
                                State<Function1<Long, Unit>> state2 = seek$delegate;
                                MutableFloatState mutableFloatState2 = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                Function0 function0 = () -> {
                                    return invoke$lambda$1(r2, r3, r4, r5, r6);
                                };
                                MutableState<Boolean> mutableState3 = isDragging$delegate;
                                State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                Function0 function14 = () -> {
                                    return invoke$lambda$2(r3, r4);
                                };
                                MutableFloatState mutableFloatState3 = dragValue$delegate;
                                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function13, function0, function14, (v2, v3) -> {
                                    return invoke$lambda$3(r4, r5, v2, v3);
                                }, continuation);
                                return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                $isDragging$delegate.setValue(Boolean.valueOf(true));
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f13) {
                                Intrinsics.checkNotNullParameter(change, "change");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierPointerInput = modifierPointerInput;
                        lValueOf2 = lValueOf2;
                        $composer2.updateRememberedValue(value$iv111111111111);
                        obj8 = value$iv111111111111;
                    }
                    Modifier modifier$iv11112 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                    Alignment contentAlignment$iv11 = Alignment.Companion.getCenter();
                    MeasurePolicy measurePolicy$iv11112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv11, false);
                    int compositeKeyHash$iv$iv11112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11112);
                    factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv2);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv11112 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11112, measurePolicy$iv11112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11112, localMap$iv$iv11112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11112, Integer.valueOf(compositeKeyHash$iv$iv11112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11112, materialized$iv$iv11112, ComposeUiNode.Companion.getSetModifier());
                    $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                    if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                        fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                    } else {
                        fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                    }
                    Float previewFraction11 = fCommonSeekbar$lambda$8;
                    if (fCommonSeekbar$lambda$8 != null) {
                        $composer2.startReplaceGroup(-1280948467);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1280948467);
                        $composer2.endReplaceGroup();
                    }
                    Modifier modifier$iv11113 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate11)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate11) / 2.0f) + 0.0f))), trackColor11, (Shape) null, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv11113 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv11113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11113 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11113);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv11113 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11113, measurePolicy$iv11113, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11113, localMap$iv$iv11113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11113, Integer.valueOf(compositeKeyHash$iv$iv11113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11113, materialized$iv$iv11113, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope11 = BoxScopeInstance.INSTANCE;
                    if (bufferedFraction > 0.0f) {
                        $composer2.startReplaceGroup(7859431);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(7600922);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    if (progressFraction > 0.0f) {
                        $composer2.startReplaceGroup(8197703);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(7939194);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (progressFraction > 0.0f) {
                        $composer2.startReplaceGroup(-1279874937);
                        Modifier modifierAlign110 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                        CompositionLocal this_$iv110 = CompositionLocalsKt.getLocalDensity();
                        Density $this$CommonSeekbar_u24lambda_u2418_u244_u24110 = (Density) $composer2.consume(this_$iv110);
                        float arg0$iv111111112 = $this$CommonSeekbar_u24lambda_u2418_u244_u24110.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                        float other$iv11111111114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                        Dp dp1119 = Dp.box-impl(Dp.constructor-impl((arg0$iv111111112 - other$iv11111111114) + 0.0f));
                        Dp dp11110 = Dp.box-impl(Dp.constructor-impl(0.0f));
                        float arg0$iv111111113 = $this$CommonSeekbar_u24lambda_u2418_u244_u24110.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                        float other$iv11111111115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                        BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign110, Dp.box-impl(RangesKt.coerceIn(dp1119, dp11110, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv111111113 - other$iv11111111115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1279874937);
                        Modifier modifierAlign111 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                        CompositionLocal this_$iv111 = CompositionLocalsKt.getLocalDensity();
                        Density $this$CommonSeekbar_u24lambda_u2418_u244_u24111 = (Density) $composer2.consume(this_$iv111);
                        float arg0$iv111111114 = $this$CommonSeekbar_u24lambda_u2418_u244_u24111.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                        float other$iv11111111116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                        Dp dp11111 = Dp.box-impl(Dp.constructor-impl((arg0$iv111111114 - other$iv11111111116) + 0.0f));
                        Dp dp11112 = Dp.box-impl(Dp.constructor-impl(0.0f));
                        float arg0$iv111111115 = $this$CommonSeekbar_u24lambda_u2418_u244_u24111.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                        float other$iv11111111117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                        BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign111, Dp.box-impl(RangesKt.coerceIn(dp11111, dp11112, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv111111115 - other$iv11111111117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    long arg0$iv111111116 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                    float other$iv11111111118 = controlScale;
                    TextUnitKt.checkArithmetic--R2X_6o(arg0$iv111111116);
                    long timeSize11 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv111111116), TextUnit.getValue-impl(arg0$iv111111116) * other$iv11111111118);
                    Modifier modifier$iv11114 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical verticalAlignment$iv11 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv11114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, verticalAlignment$iv11, $composer2, 6);
                    int compositeKeyHash$iv$iv11114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11114 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11114);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv11114 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11114, measurePolicy$iv11114, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11114, localMap$iv$iv11114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11114, Integer.valueOf(compositeKeyHash$iv$iv11114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11114, materialized$iv$iv11114, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope11 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize11, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                    TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize11, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier15 = modifier;
                    boolean z15 = showPointerTime;
                    Function1<? super Boolean, Unit> function13 = function2;
                    float f13 = controlScale;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i8 = $dirty;
            i9 = 100663296;
            $dirty = i8 | i9;
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    showPointerTime = false;
                }
                if ((i & 128) != 0) {
                    it$iv7 = $composer2.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv111111111112 = (v0) -> {
                            return CommonSeekbar$lambda$0$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv111111111112);
                        obj10 = value$iv111111111112;
                    } else {
                        obj10 = it$iv7;
                    }
                    function2 = (Function1) obj10;
                }
                if ((i & 256) != 0) {
                    controlScale = 1.0f;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                }
                AnimeLanguage.Companion companion12 = AnimeLanguage.INSTANCE;
                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                AnimeLanguage lang12 = animeLanguageFromCode;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv111111111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv111111111113);
                    obj = value$iv111111111113;
                } else {
                    obj = it$iv;
                }
                isDragging$delegate = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv111111111114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                    $composer2.updateRememberedValue(value$iv111111111114);
                    obj2 = value$iv111111111114;
                } else {
                    obj2 = it$iv2;
                }
                dragValue$delegate = (MutableFloatState) obj2;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv111111111115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv111111111115);
                    obj3 = value$iv111111111115;
                } else {
                    obj3 = it$iv3;
                }
                hoveredFraction$delegate = (MutableState) obj3;
                seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                unit = Unit.INSTANCE;
                invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                Object it$iv11111 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv111111111116 = (v2) -> {
                        return CommonSeekbar$lambda$12$0(r0, r1, v2);
                    };
                    unit = unit;
                    $composer2.updateRememberedValue(value$iv111111111116);
                    obj4 = value$iv111111111116;
                } else {
                    Object value$iv111111111117 = (v2) -> {
                        return CommonSeekbar$lambda$12$0(r0, r1, v2);
                    };
                    unit = unit;
                    $composer2.updateRememberedValue(value$iv111111111117);
                    obj4 = value$iv111111111117;
                }
                EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                    fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                } else if (durationMs > 0) {
                    fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                } else {
                    fCoerceIn = 0.0f;
                }
                progressFraction = fCoerceIn;
                if (durationMs > 0) {
                    fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                } else {
                    fCoerceIn2 = 0.0f;
                }
                bufferedFraction = fCoerceIn2;
                float arg0$iv111111117 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                float other$iv11111111119 = controlScale;
                float baseTrackHeight12 = Dp.constructor-impl((arg0$iv111111117 * other$iv11111111119) + 0.0f);
                float arg0$iv111111118 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                float other$iv111111111110 = controlScale;
                float baseThumbSize12 = Dp.constructor-impl((arg0$iv111111118 * other$iv111111111110) + 0.0f);
                if (durationMs > 0) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                active = z2;
                if (active) {
                    f = Dp.constructor-impl(2.0f);
                } else {
                    f = Dp.constructor-impl(0.0f);
                }
                float other$iv111111111111 = f;
                State trackHeight$delegate12 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight12 + other$iv111111111111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                if (active) {
                    f2 = Dp.constructor-impl(4.0f);
                } else {
                    f2 = Dp.constructor-impl(0.0f);
                }
                float other$iv111111111112 = f2;
                thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize12 + other$iv111111111112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                accentColor = lang12.m548getPrimaryColor0d7_KjU();
                bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                long trackColor12 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv111111111118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                    $composer2.updateRememberedValue(value$iv111111111118);
                    obj5 = value$iv111111111118;
                } else {
                    obj5 = it$iv4;
                }
                barWidthPx$delegate = (MutableFloatState) obj5;
                Modifier modifier$iv11115 = modifier;
                int $changed$iv12 = 14 & ($dirty >> 15);
                Arrangement.Vertical verticalArrangement$iv12 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv12 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv11115 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv12, horizontalAlignment$iv12, $composer2, (14 & ($changed$iv12 >> 3)) | (112 & ($changed$iv12 >> 3)));
                int compositeKeyHash$iv$iv11115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11115 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11115);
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
                Composer $this$Layout_u24lambda_u240$iv$iv11115 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11115, measurePolicy$iv11115, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11115, localMap$iv$iv11115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11115, Integer.valueOf(compositeKeyHash$iv$iv11115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11115, materialized$iv$iv11115, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope12 = ColumnScopeInstance.INSTANCE;
                Modifier modifierFillMaxWidth$default12 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                float arg0$iv111111119 = Dp.constructor-impl((baseThumbSize12 * 2.0f) + 0.0f);
                float other$iv111111111113 = Dp.constructor-impl(8.0f);
                modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default12, Dp.constructor-impl(arg0$iv111111119 + other$iv111111111113 + 0.0f));
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv111111111119 = (v1) -> {
                        return CommonSeekbar$lambda$18$0$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv111111111119);
                    obj6 = value$iv111111111119;
                } else {
                    obj6 = it$iv5;
                }
                modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                if (showPointerTime) {
                    $composer2.startReplaceGroup(-655884265);
                    $composer2.endReplaceGroup();
                    modifier3 = Modifier.Companion;
                } else {
                    $composer2.startReplaceGroup(-655912055);
                    modifier4 = Modifier.Companion;
                    unit2 = Unit.INSTANCE;
                    it$iv6 = $composer2.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv129 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: CommonSeekbar.kt */
                            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                            @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                            @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                            @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                            static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                private int label;
                                private /* synthetic */ Object L$0;
                                private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$hoveredFraction$delegate = mutableState;
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                    Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                    anonymousClass1.L$0 = value;
                                    return anonymousClass1;
                                }

                                private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                    return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                }

                                /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                    */
                                public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                    /*
                                        Method dump skipped, instruction units count: 295
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                }

                                public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                }
                            }

                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                            }
                        };
                        modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                        modifier4 = modifier4;
                        unit2 = unit2;
                        $composer2.updateRememberedValue(value$iv129);
                        obj9 = value$iv129;
                    } else {
                        obj9 = it$iv6;
                    }
                    Modifier modifierPointerInput13 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                    $composer2.endReplaceGroup();
                    modifier3 = modifierPointerInput13;
                }
                modifierThen = modifierOnGloballyPositioned.then(modifier3);
                lValueOf = Long.valueOf(durationMs);
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                Object it$iv11112 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv2110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            long j = durationMs;
                            State<Function1<Long, Unit>> state = seek$delegate;
                            Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                return invoke$lambda$0(r4, r5, r6, v3);
                            }, continuation, 7, (Object) null);
                            return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                            ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierThen = modifierThen;
                    lValueOf = lValueOf;
                    $composer2.updateRememberedValue(value$iv2110);
                    obj7 = value$iv2110;
                } else {
                    Object value$iv2111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            long j = durationMs;
                            State<Function1<Long, Unit>> state = seek$delegate;
                            Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                return invoke$lambda$0(r4, r5, r6, v3);
                            }, continuation, 7, (Object) null);
                            return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                            ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierThen = modifierThen;
                    lValueOf = lValueOf;
                    $composer2.updateRememberedValue(value$iv2111);
                    obj7 = value$iv2111;
                }
                modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                lValueOf2 = Long.valueOf(durationMs);
                if (($dirty & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                Object it$iv11113 = $composer2.rememberedValue();
                if (!invalid$iv3) {
                    Object value$iv1111111111110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            MutableState<Boolean> mutableState = isDragging$delegate;
                            MutableFloatState mutableFloatState = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                            Function1 function14 = (v4) -> {
                                return invoke$lambda$0(r1, r2, r3, r4, v4);
                            };
                            long j = durationMs;
                            MutableState<Boolean> mutableState2 = isDragging$delegate;
                            State<Function1<Long, Unit>> state2 = seek$delegate;
                            MutableFloatState mutableFloatState2 = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                            Function0 function0 = () -> {
                                return invoke$lambda$1(r2, r3, r4, r5, r6);
                            };
                            MutableState<Boolean> mutableState3 = isDragging$delegate;
                            State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                            Function0 function15 = () -> {
                                return invoke$lambda$2(r3, r4);
                            };
                            MutableFloatState mutableFloatState3 = dragValue$delegate;
                            Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function14, function0, function15, (v2, v3) -> {
                                return invoke$lambda$3(r4, r5, v2, v3);
                            }, continuation);
                            return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                            $isDragging$delegate.setValue(Boolean.valueOf(true));
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f14) {
                            Intrinsics.checkNotNullParameter(change, "change");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierPointerInput = modifierPointerInput;
                    lValueOf2 = lValueOf2;
                    $composer2.updateRememberedValue(value$iv1111111111110);
                    obj8 = value$iv1111111111110;
                } else {
                    Object value$iv1111111111111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            MutableState<Boolean> mutableState = isDragging$delegate;
                            MutableFloatState mutableFloatState = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                            Function1 function14 = (v4) -> {
                                return invoke$lambda$0(r1, r2, r3, r4, v4);
                            };
                            long j = durationMs;
                            MutableState<Boolean> mutableState2 = isDragging$delegate;
                            State<Function1<Long, Unit>> state2 = seek$delegate;
                            MutableFloatState mutableFloatState2 = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                            Function0 function0 = () -> {
                                return invoke$lambda$1(r2, r3, r4, r5, r6);
                            };
                            MutableState<Boolean> mutableState3 = isDragging$delegate;
                            State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                            Function0 function15 = () -> {
                                return invoke$lambda$2(r3, r4);
                            };
                            MutableFloatState mutableFloatState3 = dragValue$delegate;
                            Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function14, function0, function15, (v2, v3) -> {
                                return invoke$lambda$3(r4, r5, v2, v3);
                            }, continuation);
                            return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                            $isDragging$delegate.setValue(Boolean.valueOf(true));
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f14) {
                            Intrinsics.checkNotNullParameter(change, "change");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierPointerInput = modifierPointerInput;
                    lValueOf2 = lValueOf2;
                    $composer2.updateRememberedValue(value$iv1111111111111);
                    obj8 = value$iv1111111111111;
                }
                Modifier modifier$iv11116 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                Alignment contentAlignment$iv12 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv11116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv12, false);
                int compositeKeyHash$iv$iv11116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11116 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11116);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv11116 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11116, measurePolicy$iv11116, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11116, localMap$iv$iv11116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11116, Integer.valueOf(compositeKeyHash$iv$iv11116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11116, materialized$iv$iv11116, ComposeUiNode.Companion.getSetModifier());
                $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                    fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                } else {
                    fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                }
                Float previewFraction12 = fCommonSeekbar$lambda$8;
                if (fCommonSeekbar$lambda$8 != null) {
                    $composer2.startReplaceGroup(-1280948467);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1280948467);
                    $composer2.endReplaceGroup();
                }
                Modifier modifier$iv11117 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate12)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate12) / 2.0f) + 0.0f))), trackColor12, (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicy$iv11117 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv11117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11117 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11117);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv11117 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11117, measurePolicy$iv11117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11117, localMap$iv$iv11117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11117, Integer.valueOf(compositeKeyHash$iv$iv11117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11117, materialized$iv$iv11117, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope12 = BoxScopeInstance.INSTANCE;
                if (bufferedFraction > 0.0f) {
                    $composer2.startReplaceGroup(7859431);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(7600922);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                if (progressFraction > 0.0f) {
                    $composer2.startReplaceGroup(8197703);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(7939194);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (progressFraction > 0.0f) {
                    $composer2.startReplaceGroup(-1279874937);
                    Modifier modifierAlign112 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                    CompositionLocal this_$iv112 = CompositionLocalsKt.getLocalDensity();
                    Density $this$CommonSeekbar_u24lambda_u2418_u244_u24112 = (Density) $composer2.consume(this_$iv112);
                    float arg0$iv1111111110 = $this$CommonSeekbar_u24lambda_u2418_u244_u24112.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                    float other$iv111111111114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                    Dp dp11113 = Dp.box-impl(Dp.constructor-impl((arg0$iv1111111110 - other$iv111111111114) + 0.0f));
                    Dp dp11114 = Dp.box-impl(Dp.constructor-impl(0.0f));
                    float arg0$iv1111111111 = $this$CommonSeekbar_u24lambda_u2418_u244_u24112.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                    float other$iv111111111115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                    BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign112, Dp.box-impl(RangesKt.coerceIn(dp11113, dp11114, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv1111111111 - other$iv111111111115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1279874937);
                    Modifier modifierAlign113 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                    CompositionLocal this_$iv113 = CompositionLocalsKt.getLocalDensity();
                    Density $this$CommonSeekbar_u24lambda_u2418_u244_u24113 = (Density) $composer2.consume(this_$iv113);
                    float arg0$iv1111111112 = $this$CommonSeekbar_u24lambda_u2418_u244_u24113.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                    float other$iv111111111116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                    Dp dp11115 = Dp.box-impl(Dp.constructor-impl((arg0$iv1111111112 - other$iv111111111116) + 0.0f));
                    Dp dp11116 = Dp.box-impl(Dp.constructor-impl(0.0f));
                    float arg0$iv1111111113 = $this$CommonSeekbar_u24lambda_u2418_u244_u24113.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                    float other$iv111111111117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                    BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign113, Dp.box-impl(RangesKt.coerceIn(dp11115, dp11116, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv1111111113 - other$iv111111111117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                long arg0$iv1111111114 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                float other$iv111111111118 = controlScale;
                TextUnitKt.checkArithmetic--R2X_6o(arg0$iv1111111114);
                long timeSize12 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv1111111114), TextUnit.getValue-impl(arg0$iv1111111114) * other$iv111111111118);
                Modifier modifier$iv11118 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv12 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical verticalAlignment$iv12 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv11118 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, verticalAlignment$iv12, $composer2, 6);
                int compositeKeyHash$iv$iv11118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv11118 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11118);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv11118 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11118, measurePolicy$iv11118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11118, localMap$iv$iv11118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11118, Integer.valueOf(compositeKeyHash$iv$iv11118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11118, materialized$iv$iv11118, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope12 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize12, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize12, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier16 = modifier;
                boolean z16 = showPointerTime;
                Function1<? super Boolean, Unit> function14 = function2;
                float f14 = controlScale;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i4 = $dirty;
        i5 = 1572864;
        $dirty = i4 | i5;
        if ((i & 128) != 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i6 = $dirty;
                if ($composer2.changedInstance(function2)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
            }
            if ((i & 256) != 0) {
                if (($changed & 100663296) == 0) {
                    i8 = $dirty;
                    if ($composer2.changed(controlScale)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                }
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 32) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 64) != 0) {
                        showPointerTime = false;
                    }
                    if ((i & 128) != 0) {
                        it$iv7 = $composer2.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            Object value$iv1111111111112 = (v0) -> {
                                return CommonSeekbar$lambda$0$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv1111111111112);
                            obj10 = value$iv1111111111112;
                        } else {
                            obj10 = it$iv7;
                        }
                        function2 = (Function1) obj10;
                    }
                    if ((i & 256) != 0) {
                        controlScale = 1.0f;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                    }
                    AnimeLanguage.Companion companion13 = AnimeLanguage.INSTANCE;
                    animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                    if (animeLanguageFromCode == null) {
                        animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                    }
                    AnimeLanguage lang13 = animeLanguageFromCode;
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1111111111113);
                        obj = value$iv1111111111113;
                    } else {
                        obj = it$iv;
                    }
                    isDragging$delegate = (MutableState) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                        $composer2.updateRememberedValue(value$iv1111111111114);
                        obj2 = value$iv1111111111114;
                    } else {
                        obj2 = it$iv2;
                    }
                    dragValue$delegate = (MutableFloatState) obj2;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1111111111115);
                        obj3 = value$iv1111111111115;
                    } else {
                        obj3 = it$iv3;
                    }
                    hoveredFraction$delegate = (MutableState) obj3;
                    seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                    notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                    unit = Unit.INSTANCE;
                    invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                    Object it$iv11114 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv1111111111116 = (v2) -> {
                            return CommonSeekbar$lambda$12$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv1111111111116);
                        obj4 = value$iv1111111111116;
                    } else {
                        Object value$iv1111111111117 = (v2) -> {
                            return CommonSeekbar$lambda$12$0(r0, r1, v2);
                        };
                        unit = unit;
                        $composer2.updateRememberedValue(value$iv1111111111117);
                        obj4 = value$iv1111111111117;
                    }
                    EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                    if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                        fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                    } else if (durationMs > 0) {
                        fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                    } else {
                        fCoerceIn = 0.0f;
                    }
                    progressFraction = fCoerceIn;
                    if (durationMs > 0) {
                        fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                    } else {
                        fCoerceIn2 = 0.0f;
                    }
                    bufferedFraction = fCoerceIn2;
                    float arg0$iv1111111115 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                    float other$iv111111111119 = controlScale;
                    float baseTrackHeight13 = Dp.constructor-impl((arg0$iv1111111115 * other$iv111111111119) + 0.0f);
                    float arg0$iv1111111116 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                    float other$iv1111111111110 = controlScale;
                    float baseThumbSize13 = Dp.constructor-impl((arg0$iv1111111116 * other$iv1111111111110) + 0.0f);
                    if (durationMs > 0) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    active = z2;
                    if (active) {
                        f = Dp.constructor-impl(2.0f);
                    } else {
                        f = Dp.constructor-impl(0.0f);
                    }
                    float other$iv1111111111111 = f;
                    State trackHeight$delegate13 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight13 + other$iv1111111111111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                    if (active) {
                        f2 = Dp.constructor-impl(4.0f);
                    } else {
                        f2 = Dp.constructor-impl(0.0f);
                    }
                    float other$iv1111111111112 = f2;
                    thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize13 + other$iv1111111111112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                    accentColor = lang13.m548getPrimaryColor0d7_KjU();
                    bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    long trackColor13 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                        $composer2.updateRememberedValue(value$iv1111111111118);
                        obj5 = value$iv1111111111118;
                    } else {
                        obj5 = it$iv4;
                    }
                    barWidthPx$delegate = (MutableFloatState) obj5;
                    Modifier modifier$iv11119 = modifier;
                    int $changed$iv13 = 14 & ($dirty >> 15);
                    Arrangement.Vertical verticalArrangement$iv13 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv13 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv11119 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv13, horizontalAlignment$iv13, $composer2, (14 & ($changed$iv13 >> 3)) | (112 & ($changed$iv13 >> 3)));
                    int compositeKeyHash$iv$iv11119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11119 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11119);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv11119 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11119, measurePolicy$iv11119, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11119, localMap$iv$iv11119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11119, Integer.valueOf(compositeKeyHash$iv$iv11119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv11119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv11119, materialized$iv$iv11119, ComposeUiNode.Companion.getSetModifier());
                    ColumnScope columnScope13 = ColumnScopeInstance.INSTANCE;
                    Modifier modifierFillMaxWidth$default13 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    float arg0$iv1111111117 = Dp.constructor-impl((baseThumbSize13 * 2.0f) + 0.0f);
                    float other$iv1111111111113 = Dp.constructor-impl(8.0f);
                    modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default13, Dp.constructor-impl(arg0$iv1111111117 + other$iv1111111111113 + 0.0f));
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv1111111111119 = (v1) -> {
                            return CommonSeekbar$lambda$18$0$0(r0, v1);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv1111111111119);
                        obj6 = value$iv1111111111119;
                    } else {
                        obj6 = it$iv5;
                    }
                    modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                    if (showPointerTime) {
                        $composer2.startReplaceGroup(-655884265);
                        $composer2.endReplaceGroup();
                        modifier3 = Modifier.Companion;
                    } else {
                        $composer2.startReplaceGroup(-655912055);
                        modifier4 = Modifier.Companion;
                        unit2 = Unit.INSTANCE;
                        it$iv6 = $composer2.rememberedValue();
                        if (it$iv6 == Composer.Companion.getEmpty()) {
                            Object value$iv1210 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                                /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                                /* JADX INFO: compiled from: CommonSeekbar.kt */
                                /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                                @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                                @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                                @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                                static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                    private int label;
                                    private /* synthetic */ Object L$0;
                                    private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$hoveredFraction$delegate = mutableState;
                                    }

                                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                        Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                        anonymousClass1.L$0 = value;
                                        return anonymousClass1;
                                    }

                                    private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                    }

                                    /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                    /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                    /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                        */
                                    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                        /*
                                            Method dump skipped, instruction units count: 295
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                    }

                                    public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                    }
                                }

                                public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                    Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                    return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                                }
                            };
                            modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                            modifier4 = modifier4;
                            unit2 = unit2;
                            $composer2.updateRememberedValue(value$iv1210);
                            obj9 = value$iv1210;
                        } else {
                            obj9 = it$iv6;
                        }
                        Modifier modifierPointerInput14 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                        $composer2.endReplaceGroup();
                        modifier3 = modifierPointerInput14;
                    }
                    modifierThen = modifierOnGloballyPositioned.then(modifier3);
                    lValueOf = Long.valueOf(durationMs);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                    Object it$iv11115 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Object value$iv2112 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                long j = durationMs;
                                State<Function1<Long, Unit>> state = seek$delegate;
                                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                    return invoke$lambda$0(r4, r5, r6, v3);
                                }, continuation, 7, (Object) null);
                                return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierThen = modifierThen;
                        lValueOf = lValueOf;
                        $composer2.updateRememberedValue(value$iv2112);
                        obj7 = value$iv2112;
                    } else {
                        Object value$iv2113 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                long j = durationMs;
                                State<Function1<Long, Unit>> state = seek$delegate;
                                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                    return invoke$lambda$0(r4, r5, r6, v3);
                                }, continuation, 7, (Object) null);
                                return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                            }

                            /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                                ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierThen = modifierThen;
                        lValueOf = lValueOf;
                        $composer2.updateRememberedValue(value$iv2113);
                        obj7 = value$iv2113;
                    }
                    modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                    lValueOf2 = Long.valueOf(durationMs);
                    if (($dirty & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                    Object it$iv11116 = $composer2.rememberedValue();
                    if (!invalid$iv3) {
                        Object value$iv11111111111110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                MutableState<Boolean> mutableState = isDragging$delegate;
                                MutableFloatState mutableFloatState = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                Function1 function15 = (v4) -> {
                                    return invoke$lambda$0(r1, r2, r3, r4, v4);
                                };
                                long j = durationMs;
                                MutableState<Boolean> mutableState2 = isDragging$delegate;
                                State<Function1<Long, Unit>> state2 = seek$delegate;
                                MutableFloatState mutableFloatState2 = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                Function0 function0 = () -> {
                                    return invoke$lambda$1(r2, r3, r4, r5, r6);
                                };
                                MutableState<Boolean> mutableState3 = isDragging$delegate;
                                State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                Function0 function16 = () -> {
                                    return invoke$lambda$2(r3, r4);
                                };
                                MutableFloatState mutableFloatState3 = dragValue$delegate;
                                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function15, function0, function16, (v2, v3) -> {
                                    return invoke$lambda$3(r4, r5, v2, v3);
                                }, continuation);
                                return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                $isDragging$delegate.setValue(Boolean.valueOf(true));
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f15) {
                                Intrinsics.checkNotNullParameter(change, "change");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierPointerInput = modifierPointerInput;
                        lValueOf2 = lValueOf2;
                        $composer2.updateRememberedValue(value$iv11111111111110);
                        obj8 = value$iv11111111111110;
                    } else {
                        Object value$iv11111111111111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                if (durationMs <= 0) {
                                    return Unit.INSTANCE;
                                }
                                MutableState<Boolean> mutableState = isDragging$delegate;
                                MutableFloatState mutableFloatState = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                                Function1 function15 = (v4) -> {
                                    return invoke$lambda$0(r1, r2, r3, r4, v4);
                                };
                                long j = durationMs;
                                MutableState<Boolean> mutableState2 = isDragging$delegate;
                                State<Function1<Long, Unit>> state2 = seek$delegate;
                                MutableFloatState mutableFloatState2 = dragValue$delegate;
                                State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                                Function0 function0 = () -> {
                                    return invoke$lambda$1(r2, r3, r4, r5, r6);
                                };
                                MutableState<Boolean> mutableState3 = isDragging$delegate;
                                State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                                Function0 function16 = () -> {
                                    return invoke$lambda$2(r3, r4);
                                };
                                MutableFloatState mutableFloatState3 = dragValue$delegate;
                                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function15, function0, function16, (v2, v3) -> {
                                    return invoke$lambda$3(r4, r5, v2, v3);
                                }, continuation);
                                return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                                $isDragging$delegate.setValue(Boolean.valueOf(true));
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                                $isDragging$delegate.setValue(Boolean.valueOf(false));
                                CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f15) {
                                Intrinsics.checkNotNullParameter(change, "change");
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                                $this_pointerInput.getSize-YbymL2g();
                                mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                                return Unit.INSTANCE;
                            }
                        };
                        modifierPointerInput = modifierPointerInput;
                        lValueOf2 = lValueOf2;
                        $composer2.updateRememberedValue(value$iv11111111111111);
                        obj8 = value$iv11111111111111;
                    }
                    Modifier modifier$iv111110 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                    Alignment contentAlignment$iv13 = Alignment.Companion.getCenter();
                    MeasurePolicy measurePolicy$iv111110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv13, false);
                    int compositeKeyHash$iv$iv111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111110 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111110);
                    factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv2);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv111110 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111110, measurePolicy$iv111110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111110, localMap$iv$iv111110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111110, Integer.valueOf(compositeKeyHash$iv$iv111110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111110, materialized$iv$iv111110, ComposeUiNode.Companion.getSetModifier());
                    $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                    if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                        fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                    } else {
                        fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                    }
                    Float previewFraction13 = fCommonSeekbar$lambda$8;
                    if (fCommonSeekbar$lambda$8 != null) {
                        $composer2.startReplaceGroup(-1280948467);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1280948467);
                        $composer2.endReplaceGroup();
                    }
                    Modifier modifier$iv111111 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate13)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate13) / 2.0f) + 0.0f))), trackColor13, (Shape) null, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv111111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111111 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111111);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv3);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv111111 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111, measurePolicy$iv111111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111, localMap$iv$iv111111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111, Integer.valueOf(compositeKeyHash$iv$iv111111), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111111, materialized$iv$iv111111, ComposeUiNode.Companion.getSetModifier());
                    BoxScope boxScope13 = BoxScopeInstance.INSTANCE;
                    if (bufferedFraction > 0.0f) {
                        $composer2.startReplaceGroup(7859431);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(7600922);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    if (progressFraction > 0.0f) {
                        $composer2.startReplaceGroup(8197703);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(7939194);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    if (progressFraction > 0.0f) {
                        $composer2.startReplaceGroup(-1279874937);
                        Modifier modifierAlign114 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                        CompositionLocal this_$iv114 = CompositionLocalsKt.getLocalDensity();
                        Density $this$CommonSeekbar_u24lambda_u2418_u244_u24114 = (Density) $composer2.consume(this_$iv114);
                        float arg0$iv1111111118 = $this$CommonSeekbar_u24lambda_u2418_u244_u24114.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                        float other$iv1111111111114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                        Dp dp11117 = Dp.box-impl(Dp.constructor-impl((arg0$iv1111111118 - other$iv1111111111114) + 0.0f));
                        Dp dp11118 = Dp.box-impl(Dp.constructor-impl(0.0f));
                        float arg0$iv1111111119 = $this$CommonSeekbar_u24lambda_u2418_u244_u24114.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                        float other$iv1111111111115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                        BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign114, Dp.box-impl(RangesKt.coerceIn(dp11117, dp11118, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv1111111119 - other$iv1111111111115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $composer2.startReplaceGroup(-1279874937);
                        Modifier modifierAlign115 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                        CompositionLocal this_$iv115 = CompositionLocalsKt.getLocalDensity();
                        Density $this$CommonSeekbar_u24lambda_u2418_u244_u24115 = (Density) $composer2.consume(this_$iv115);
                        float arg0$iv11111111110 = $this$CommonSeekbar_u24lambda_u2418_u244_u24115.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                        float other$iv1111111111116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                        Dp dp11119 = Dp.box-impl(Dp.constructor-impl((arg0$iv11111111110 - other$iv1111111111116) + 0.0f));
                        Dp dp111110 = Dp.box-impl(Dp.constructor-impl(0.0f));
                        float arg0$iv11111111111 = $this$CommonSeekbar_u24lambda_u2418_u244_u24115.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                        float other$iv1111111111117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                        BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign115, Dp.box-impl(RangesKt.coerceIn(dp11119, dp111110, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv11111111111 - other$iv1111111111117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endNode();
                    long arg0$iv11111111112 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                    float other$iv1111111111118 = controlScale;
                    TextUnitKt.checkArithmetic--R2X_6o(arg0$iv11111111112);
                    long timeSize13 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv11111111112), TextUnit.getValue-impl(arg0$iv11111111112) * other$iv1111111111118);
                    Modifier modifier$iv111112 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                    Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical verticalAlignment$iv13 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv111112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, verticalAlignment$iv13, $composer2, 6);
                    int compositeKeyHash$iv$iv111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv111112 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111112);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv111112 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111112, measurePolicy$iv111112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111112, localMap$iv$iv111112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111112, Integer.valueOf(compositeKeyHash$iv$iv111112), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111112, materialized$iv$iv111112, ComposeUiNode.Companion.getSetModifier());
                    RowScope rowScope13 = RowScopeInstance.INSTANCE;
                    TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize13, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                    TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize13, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier17 = modifier;
                    boolean z17 = showPointerTime;
                    Function1<? super Boolean, Unit> function15 = function2;
                    float f15 = controlScale;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i8 = $dirty;
            i9 = 100663296;
            $dirty = i8 | i9;
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    showPointerTime = false;
                }
                if ((i & 128) != 0) {
                    it$iv7 = $composer2.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv11111111111112 = (v0) -> {
                            return CommonSeekbar$lambda$0$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv11111111111112);
                        obj10 = value$iv11111111111112;
                    } else {
                        obj10 = it$iv7;
                    }
                    function2 = (Function1) obj10;
                }
                if ((i & 256) != 0) {
                    controlScale = 1.0f;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                }
                AnimeLanguage.Companion companion14 = AnimeLanguage.INSTANCE;
                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                AnimeLanguage lang14 = animeLanguageFromCode;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv11111111111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11111111111113);
                    obj = value$iv11111111111113;
                } else {
                    obj = it$iv;
                }
                isDragging$delegate = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv11111111111114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                    $composer2.updateRememberedValue(value$iv11111111111114);
                    obj2 = value$iv11111111111114;
                } else {
                    obj2 = it$iv2;
                }
                dragValue$delegate = (MutableFloatState) obj2;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv11111111111115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11111111111115);
                    obj3 = value$iv11111111111115;
                } else {
                    obj3 = it$iv3;
                }
                hoveredFraction$delegate = (MutableState) obj3;
                seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                unit = Unit.INSTANCE;
                invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                Object it$iv11117 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv11111111111116 = (v2) -> {
                        return CommonSeekbar$lambda$12$0(r0, r1, v2);
                    };
                    unit = unit;
                    $composer2.updateRememberedValue(value$iv11111111111116);
                    obj4 = value$iv11111111111116;
                } else {
                    Object value$iv11111111111117 = (v2) -> {
                        return CommonSeekbar$lambda$12$0(r0, r1, v2);
                    };
                    unit = unit;
                    $composer2.updateRememberedValue(value$iv11111111111117);
                    obj4 = value$iv11111111111117;
                }
                EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                    fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                } else if (durationMs > 0) {
                    fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                } else {
                    fCoerceIn = 0.0f;
                }
                progressFraction = fCoerceIn;
                if (durationMs > 0) {
                    fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                } else {
                    fCoerceIn2 = 0.0f;
                }
                bufferedFraction = fCoerceIn2;
                float arg0$iv11111111113 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                float other$iv1111111111119 = controlScale;
                float baseTrackHeight14 = Dp.constructor-impl((arg0$iv11111111113 * other$iv1111111111119) + 0.0f);
                float arg0$iv11111111114 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                float other$iv11111111111110 = controlScale;
                float baseThumbSize14 = Dp.constructor-impl((arg0$iv11111111114 * other$iv11111111111110) + 0.0f);
                if (durationMs > 0) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                active = z2;
                if (active) {
                    f = Dp.constructor-impl(2.0f);
                } else {
                    f = Dp.constructor-impl(0.0f);
                }
                float other$iv11111111111111 = f;
                State trackHeight$delegate14 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight14 + other$iv11111111111111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                if (active) {
                    f2 = Dp.constructor-impl(4.0f);
                } else {
                    f2 = Dp.constructor-impl(0.0f);
                }
                float other$iv11111111111112 = f2;
                thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize14 + other$iv11111111111112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                accentColor = lang14.m548getPrimaryColor0d7_KjU();
                bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                long trackColor14 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv11111111111118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                    $composer2.updateRememberedValue(value$iv11111111111118);
                    obj5 = value$iv11111111111118;
                } else {
                    obj5 = it$iv4;
                }
                barWidthPx$delegate = (MutableFloatState) obj5;
                Modifier modifier$iv111113 = modifier;
                int $changed$iv14 = 14 & ($dirty >> 15);
                Arrangement.Vertical verticalArrangement$iv14 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv14 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv111113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv14, horizontalAlignment$iv14, $composer2, (14 & ($changed$iv14 >> 3)) | (112 & ($changed$iv14 >> 3)));
                int compositeKeyHash$iv$iv111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111113 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111113);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111113 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111113, measurePolicy$iv111113, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111113, localMap$iv$iv111113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111113, Integer.valueOf(compositeKeyHash$iv$iv111113), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111113, materialized$iv$iv111113, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope14 = ColumnScopeInstance.INSTANCE;
                Modifier modifierFillMaxWidth$default14 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                float arg0$iv11111111115 = Dp.constructor-impl((baseThumbSize14 * 2.0f) + 0.0f);
                float other$iv11111111111113 = Dp.constructor-impl(8.0f);
                modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default14, Dp.constructor-impl(arg0$iv11111111115 + other$iv11111111111113 + 0.0f));
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv11111111111119 = (v1) -> {
                        return CommonSeekbar$lambda$18$0$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv11111111111119);
                    obj6 = value$iv11111111111119;
                } else {
                    obj6 = it$iv5;
                }
                modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                if (showPointerTime) {
                    $composer2.startReplaceGroup(-655884265);
                    $composer2.endReplaceGroup();
                    modifier3 = Modifier.Companion;
                } else {
                    $composer2.startReplaceGroup(-655912055);
                    modifier4 = Modifier.Companion;
                    unit2 = Unit.INSTANCE;
                    it$iv6 = $composer2.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv1211 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: CommonSeekbar.kt */
                            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                            @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                            @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                            @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                            static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                private int label;
                                private /* synthetic */ Object L$0;
                                private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$hoveredFraction$delegate = mutableState;
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                    Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                    anonymousClass1.L$0 = value;
                                    return anonymousClass1;
                                }

                                private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                    return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                }

                                /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                    */
                                public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                    /*
                                        Method dump skipped, instruction units count: 295
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                }

                                public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                }
                            }

                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                            }
                        };
                        modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                        modifier4 = modifier4;
                        unit2 = unit2;
                        $composer2.updateRememberedValue(value$iv1211);
                        obj9 = value$iv1211;
                    } else {
                        obj9 = it$iv6;
                    }
                    Modifier modifierPointerInput15 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                    $composer2.endReplaceGroup();
                    modifier3 = modifierPointerInput15;
                }
                modifierThen = modifierOnGloballyPositioned.then(modifier3);
                lValueOf = Long.valueOf(durationMs);
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                Object it$iv11118 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv2114 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            long j = durationMs;
                            State<Function1<Long, Unit>> state = seek$delegate;
                            Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                return invoke$lambda$0(r4, r5, r6, v3);
                            }, continuation, 7, (Object) null);
                            return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                            ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierThen = modifierThen;
                    lValueOf = lValueOf;
                    $composer2.updateRememberedValue(value$iv2114);
                    obj7 = value$iv2114;
                } else {
                    Object value$iv2115 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            long j = durationMs;
                            State<Function1<Long, Unit>> state = seek$delegate;
                            Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                return invoke$lambda$0(r4, r5, r6, v3);
                            }, continuation, 7, (Object) null);
                            return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                            ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierThen = modifierThen;
                    lValueOf = lValueOf;
                    $composer2.updateRememberedValue(value$iv2115);
                    obj7 = value$iv2115;
                }
                modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                lValueOf2 = Long.valueOf(durationMs);
                if (($dirty & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                Object it$iv11119 = $composer2.rememberedValue();
                if (!invalid$iv3) {
                    Object value$iv111111111111110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            MutableState<Boolean> mutableState = isDragging$delegate;
                            MutableFloatState mutableFloatState = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                            Function1 function16 = (v4) -> {
                                return invoke$lambda$0(r1, r2, r3, r4, v4);
                            };
                            long j = durationMs;
                            MutableState<Boolean> mutableState2 = isDragging$delegate;
                            State<Function1<Long, Unit>> state2 = seek$delegate;
                            MutableFloatState mutableFloatState2 = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                            Function0 function0 = () -> {
                                return invoke$lambda$1(r2, r3, r4, r5, r6);
                            };
                            MutableState<Boolean> mutableState3 = isDragging$delegate;
                            State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                            Function0 function17 = () -> {
                                return invoke$lambda$2(r3, r4);
                            };
                            MutableFloatState mutableFloatState3 = dragValue$delegate;
                            Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function16, function0, function17, (v2, v3) -> {
                                return invoke$lambda$3(r4, r5, v2, v3);
                            }, continuation);
                            return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                            $isDragging$delegate.setValue(Boolean.valueOf(true));
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f16) {
                            Intrinsics.checkNotNullParameter(change, "change");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierPointerInput = modifierPointerInput;
                    lValueOf2 = lValueOf2;
                    $composer2.updateRememberedValue(value$iv111111111111110);
                    obj8 = value$iv111111111111110;
                } else {
                    Object value$iv111111111111111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            MutableState<Boolean> mutableState = isDragging$delegate;
                            MutableFloatState mutableFloatState = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                            Function1 function16 = (v4) -> {
                                return invoke$lambda$0(r1, r2, r3, r4, v4);
                            };
                            long j = durationMs;
                            MutableState<Boolean> mutableState2 = isDragging$delegate;
                            State<Function1<Long, Unit>> state2 = seek$delegate;
                            MutableFloatState mutableFloatState2 = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                            Function0 function0 = () -> {
                                return invoke$lambda$1(r2, r3, r4, r5, r6);
                            };
                            MutableState<Boolean> mutableState3 = isDragging$delegate;
                            State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                            Function0 function17 = () -> {
                                return invoke$lambda$2(r3, r4);
                            };
                            MutableFloatState mutableFloatState3 = dragValue$delegate;
                            Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function16, function0, function17, (v2, v3) -> {
                                return invoke$lambda$3(r4, r5, v2, v3);
                            }, continuation);
                            return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                            $isDragging$delegate.setValue(Boolean.valueOf(true));
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f16) {
                            Intrinsics.checkNotNullParameter(change, "change");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierPointerInput = modifierPointerInput;
                    lValueOf2 = lValueOf2;
                    $composer2.updateRememberedValue(value$iv111111111111111);
                    obj8 = value$iv111111111111111;
                }
                Modifier modifier$iv111114 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                Alignment contentAlignment$iv14 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv111114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv14, false);
                int compositeKeyHash$iv$iv111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111114 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111114);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv111114 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111114, measurePolicy$iv111114, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111114, localMap$iv$iv111114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111114, Integer.valueOf(compositeKeyHash$iv$iv111114), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111114, materialized$iv$iv111114, ComposeUiNode.Companion.getSetModifier());
                $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                    fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                } else {
                    fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                }
                Float previewFraction14 = fCommonSeekbar$lambda$8;
                if (fCommonSeekbar$lambda$8 != null) {
                    $composer2.startReplaceGroup(-1280948467);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1280948467);
                    $composer2.endReplaceGroup();
                }
                Modifier modifier$iv111115 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate14)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate14) / 2.0f) + 0.0f))), trackColor14, (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicy$iv111115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv111115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111115 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111115 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111115);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv111115 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111115, measurePolicy$iv111115, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111115, localMap$iv$iv111115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111115, Integer.valueOf(compositeKeyHash$iv$iv111115), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111115, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111115, materialized$iv$iv111115, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope14 = BoxScopeInstance.INSTANCE;
                if (bufferedFraction > 0.0f) {
                    $composer2.startReplaceGroup(7859431);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(7600922);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                if (progressFraction > 0.0f) {
                    $composer2.startReplaceGroup(8197703);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(7939194);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (progressFraction > 0.0f) {
                    $composer2.startReplaceGroup(-1279874937);
                    Modifier modifierAlign116 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                    CompositionLocal this_$iv116 = CompositionLocalsKt.getLocalDensity();
                    Density $this$CommonSeekbar_u24lambda_u2418_u244_u24116 = (Density) $composer2.consume(this_$iv116);
                    float arg0$iv11111111116 = $this$CommonSeekbar_u24lambda_u2418_u244_u24116.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                    float other$iv11111111111114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                    Dp dp111111 = Dp.box-impl(Dp.constructor-impl((arg0$iv11111111116 - other$iv11111111111114) + 0.0f));
                    Dp dp111112 = Dp.box-impl(Dp.constructor-impl(0.0f));
                    float arg0$iv11111111117 = $this$CommonSeekbar_u24lambda_u2418_u244_u24116.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                    float other$iv11111111111115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                    BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign116, Dp.box-impl(RangesKt.coerceIn(dp111111, dp111112, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv11111111117 - other$iv11111111111115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1279874937);
                    Modifier modifierAlign117 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                    CompositionLocal this_$iv117 = CompositionLocalsKt.getLocalDensity();
                    Density $this$CommonSeekbar_u24lambda_u2418_u244_u24117 = (Density) $composer2.consume(this_$iv117);
                    float arg0$iv11111111118 = $this$CommonSeekbar_u24lambda_u2418_u244_u24117.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                    float other$iv11111111111116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                    Dp dp111113 = Dp.box-impl(Dp.constructor-impl((arg0$iv11111111118 - other$iv11111111111116) + 0.0f));
                    Dp dp111114 = Dp.box-impl(Dp.constructor-impl(0.0f));
                    float arg0$iv11111111119 = $this$CommonSeekbar_u24lambda_u2418_u244_u24117.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                    float other$iv11111111111117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                    BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign117, Dp.box-impl(RangesKt.coerceIn(dp111113, dp111114, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv11111111119 - other$iv11111111111117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                long arg0$iv111111111110 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                float other$iv11111111111118 = controlScale;
                TextUnitKt.checkArithmetic--R2X_6o(arg0$iv111111111110);
                long timeSize14 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv111111111110), TextUnit.getValue-impl(arg0$iv111111111110) * other$iv11111111111118);
                Modifier modifier$iv111116 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv14 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical verticalAlignment$iv14 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv111116 = RowKt.rowMeasurePolicy(horizontalArrangement$iv14, verticalAlignment$iv14, $composer2, 6);
                int compositeKeyHash$iv$iv111116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111116 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111116 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111116);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv111116 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111116, measurePolicy$iv111116, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111116, localMap$iv$iv111116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111116, Integer.valueOf(compositeKeyHash$iv$iv111116), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111116, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111116, materialized$iv$iv111116, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope14 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize14, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize14, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier18 = modifier;
                boolean z18 = showPointerTime;
                Function1<? super Boolean, Unit> function16 = function2;
                float f16 = controlScale;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i6 = $dirty;
        i7 = User32.WS_CAPTION;
        $dirty = i6 | i7;
        if ((i & 256) != 0) {
            if (($changed & 100663296) == 0) {
                i8 = $dirty;
                if ($composer2.changed(controlScale)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
            }
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 64) != 0) {
                    showPointerTime = false;
                }
                if ((i & 128) != 0) {
                    it$iv7 = $composer2.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv111111111111112 = (v0) -> {
                            return CommonSeekbar$lambda$0$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv111111111111112);
                        obj10 = value$iv111111111111112;
                    } else {
                        obj10 = it$iv7;
                    }
                    function2 = (Function1) obj10;
                }
                if ((i & 256) != 0) {
                    controlScale = 1.0f;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
                }
                AnimeLanguage.Companion companion15 = AnimeLanguage.INSTANCE;
                animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
                if (animeLanguageFromCode == null) {
                    animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
                }
                AnimeLanguage lang15 = animeLanguageFromCode;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv111111111111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv111111111111113);
                    obj = value$iv111111111111113;
                } else {
                    obj = it$iv;
                }
                isDragging$delegate = (MutableState) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv111111111111114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                    $composer2.updateRememberedValue(value$iv111111111111114);
                    obj2 = value$iv111111111111114;
                } else {
                    obj2 = it$iv2;
                }
                dragValue$delegate = (MutableFloatState) obj2;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv111111111111115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv111111111111115);
                    obj3 = value$iv111111111111115;
                } else {
                    obj3 = it$iv3;
                }
                hoveredFraction$delegate = (MutableState) obj3;
                seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
                notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
                unit = Unit.INSTANCE;
                invalid$iv = $composer2.changed(notifyScrubbing$delegate);
                Object it$iv111110 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv111111111111116 = (v2) -> {
                        return CommonSeekbar$lambda$12$0(r0, r1, v2);
                    };
                    unit = unit;
                    $composer2.updateRememberedValue(value$iv111111111111116);
                    obj4 = value$iv111111111111116;
                } else {
                    Object value$iv111111111111117 = (v2) -> {
                        return CommonSeekbar$lambda$12$0(r0, r1, v2);
                    };
                    unit = unit;
                    $composer2.updateRememberedValue(value$iv111111111111117);
                    obj4 = value$iv111111111111117;
                }
                EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
                if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                    fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
                } else if (durationMs > 0) {
                    fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
                } else {
                    fCoerceIn = 0.0f;
                }
                progressFraction = fCoerceIn;
                if (durationMs > 0) {
                    fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
                } else {
                    fCoerceIn2 = 0.0f;
                }
                bufferedFraction = fCoerceIn2;
                float arg0$iv111111111111 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
                float other$iv11111111111119 = controlScale;
                float baseTrackHeight15 = Dp.constructor-impl((arg0$iv111111111111 * other$iv11111111111119) + 0.0f);
                float arg0$iv111111111112 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
                float other$iv111111111111110 = controlScale;
                float baseThumbSize15 = Dp.constructor-impl((arg0$iv111111111112 * other$iv111111111111110) + 0.0f);
                if (durationMs > 0) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                active = z2;
                if (active) {
                    f = Dp.constructor-impl(2.0f);
                } else {
                    f = Dp.constructor-impl(0.0f);
                }
                float other$iv111111111111111 = f;
                State trackHeight$delegate15 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight15 + other$iv111111111111111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                if (active) {
                    f2 = Dp.constructor-impl(4.0f);
                } else {
                    f2 = Dp.constructor-impl(0.0f);
                }
                float other$iv111111111111112 = f2;
                thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize15 + other$iv111111111111112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
                accentColor = lang15.m548getPrimaryColor0d7_KjU();
                bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                long trackColor15 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv111111111111118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                    $composer2.updateRememberedValue(value$iv111111111111118);
                    obj5 = value$iv111111111111118;
                } else {
                    obj5 = it$iv4;
                }
                barWidthPx$delegate = (MutableFloatState) obj5;
                Modifier modifier$iv111117 = modifier;
                int $changed$iv15 = 14 & ($dirty >> 15);
                Arrangement.Vertical verticalArrangement$iv15 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv15 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv111117 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv15, horizontalAlignment$iv15, $composer2, (14 & ($changed$iv15 >> 3)) | (112 & ($changed$iv15 >> 3)));
                int compositeKeyHash$iv$iv111117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111117 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111117 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111117);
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
                Composer $this$Layout_u24lambda_u240$iv$iv111117 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111117, measurePolicy$iv111117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111117, localMap$iv$iv111117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111117, Integer.valueOf(compositeKeyHash$iv$iv111117), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111117, materialized$iv$iv111117, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope15 = ColumnScopeInstance.INSTANCE;
                Modifier modifierFillMaxWidth$default15 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                float arg0$iv111111111113 = Dp.constructor-impl((baseThumbSize15 * 2.0f) + 0.0f);
                float other$iv111111111111113 = Dp.constructor-impl(8.0f);
                modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default15, Dp.constructor-impl(arg0$iv111111111113 + other$iv111111111111113 + 0.0f));
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv111111111111119 = (v1) -> {
                        return CommonSeekbar$lambda$18$0$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv111111111111119);
                    obj6 = value$iv111111111111119;
                } else {
                    obj6 = it$iv5;
                }
                modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
                if (showPointerTime) {
                    $composer2.startReplaceGroup(-655884265);
                    $composer2.endReplaceGroup();
                    modifier3 = Modifier.Companion;
                } else {
                    $composer2.startReplaceGroup(-655912055);
                    modifier4 = Modifier.Companion;
                    unit2 = Unit.INSTANCE;
                    it$iv6 = $composer2.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv1212 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                            /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                            /* JADX INFO: compiled from: CommonSeekbar.kt */
                            /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                            @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                            @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                            @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                            static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                                private int label;
                                private /* synthetic */ Object L$0;
                                private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$hoveredFraction$delegate = mutableState;
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                    Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                    anonymousClass1.L$0 = value;
                                    return anonymousClass1;
                                }

                                private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                    return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                                }

                                /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                                /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                    */
                                public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                    /*
                                        Method dump skipped, instruction units count: 295
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                                }

                                public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                                }
                            }

                            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                                Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                                return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                            }
                        };
                        modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                        modifier4 = modifier4;
                        unit2 = unit2;
                        $composer2.updateRememberedValue(value$iv1212);
                        obj9 = value$iv1212;
                    } else {
                        obj9 = it$iv6;
                    }
                    Modifier modifierPointerInput16 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                    $composer2.endReplaceGroup();
                    modifier3 = modifierPointerInput16;
                }
                modifierThen = modifierOnGloballyPositioned.then(modifier3);
                lValueOf = Long.valueOf(durationMs);
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv2 = z3 | $composer2.changed(seek$delegate);
                Object it$iv111111 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv2116 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            long j = durationMs;
                            State<Function1<Long, Unit>> state = seek$delegate;
                            Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                return invoke$lambda$0(r4, r5, r6, v3);
                            }, continuation, 7, (Object) null);
                            return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                            ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierThen = modifierThen;
                    lValueOf = lValueOf;
                    $composer2.updateRememberedValue(value$iv2116);
                    obj7 = value$iv2116;
                } else {
                    Object value$iv2117 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            long j = durationMs;
                            State<Function1<Long, Unit>> state = seek$delegate;
                            Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                                return invoke$lambda$0(r4, r5, r6, v3);
                            }, continuation, 7, (Object) null);
                            return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                            ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierThen = modifierThen;
                    lValueOf = lValueOf;
                    $composer2.updateRememberedValue(value$iv2117);
                    obj7 = value$iv2117;
                }
                modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
                lValueOf2 = Long.valueOf(durationMs);
                if (($dirty & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
                Object it$iv111112 = $composer2.rememberedValue();
                if (!invalid$iv3) {
                    Object value$iv1111111111111110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            MutableState<Boolean> mutableState = isDragging$delegate;
                            MutableFloatState mutableFloatState = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                            Function1 function17 = (v4) -> {
                                return invoke$lambda$0(r1, r2, r3, r4, v4);
                            };
                            long j = durationMs;
                            MutableState<Boolean> mutableState2 = isDragging$delegate;
                            State<Function1<Long, Unit>> state2 = seek$delegate;
                            MutableFloatState mutableFloatState2 = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                            Function0 function0 = () -> {
                                return invoke$lambda$1(r2, r3, r4, r5, r6);
                            };
                            MutableState<Boolean> mutableState3 = isDragging$delegate;
                            State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                            Function0 function18 = () -> {
                                return invoke$lambda$2(r3, r4);
                            };
                            MutableFloatState mutableFloatState3 = dragValue$delegate;
                            Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function17, function0, function18, (v2, v3) -> {
                                return invoke$lambda$3(r4, r5, v2, v3);
                            }, continuation);
                            return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                            $isDragging$delegate.setValue(Boolean.valueOf(true));
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f17) {
                            Intrinsics.checkNotNullParameter(change, "change");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierPointerInput = modifierPointerInput;
                    lValueOf2 = lValueOf2;
                    $composer2.updateRememberedValue(value$iv1111111111111110);
                    obj8 = value$iv1111111111111110;
                } else {
                    Object value$iv1111111111111111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            if (durationMs <= 0) {
                                return Unit.INSTANCE;
                            }
                            MutableState<Boolean> mutableState = isDragging$delegate;
                            MutableFloatState mutableFloatState = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                            Function1 function17 = (v4) -> {
                                return invoke$lambda$0(r1, r2, r3, r4, v4);
                            };
                            long j = durationMs;
                            MutableState<Boolean> mutableState2 = isDragging$delegate;
                            State<Function1<Long, Unit>> state2 = seek$delegate;
                            MutableFloatState mutableFloatState2 = dragValue$delegate;
                            State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                            Function0 function0 = () -> {
                                return invoke$lambda$1(r2, r3, r4, r5, r6);
                            };
                            MutableState<Boolean> mutableState3 = isDragging$delegate;
                            State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                            Function0 function18 = () -> {
                                return invoke$lambda$2(r3, r4);
                            };
                            MutableFloatState mutableFloatState3 = dragValue$delegate;
                            Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function17, function0, function18, (v2, v3) -> {
                                return invoke$lambda$3(r4, r5, v2, v3);
                            }, continuation);
                            return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                            $isDragging$delegate.setValue(Boolean.valueOf(true));
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                            $isDragging$delegate.setValue(Boolean.valueOf(false));
                            CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f17) {
                            Intrinsics.checkNotNullParameter(change, "change");
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                            $this_pointerInput.getSize-YbymL2g();
                            mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                            return Unit.INSTANCE;
                        }
                    };
                    modifierPointerInput = modifierPointerInput;
                    lValueOf2 = lValueOf2;
                    $composer2.updateRememberedValue(value$iv1111111111111111);
                    obj8 = value$iv1111111111111111;
                }
                Modifier modifier$iv111118 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
                Alignment contentAlignment$iv15 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv111118 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv15, false);
                int compositeKeyHash$iv$iv111118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111118 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111118);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv111118 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111118, measurePolicy$iv111118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111118, localMap$iv$iv111118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111118, Integer.valueOf(compositeKeyHash$iv$iv111118), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111118, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111118, materialized$iv$iv111118, ComposeUiNode.Companion.getSetModifier());
                $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
                if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                    fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
                } else {
                    fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
                }
                Float previewFraction15 = fCommonSeekbar$lambda$8;
                if (fCommonSeekbar$lambda$8 != null) {
                    $composer2.startReplaceGroup(-1280948467);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1280948467);
                    $composer2.endReplaceGroup();
                }
                Modifier modifier$iv111119 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate15)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate15) / 2.0f) + 0.0f))), trackColor15, (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicy$iv111119 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv111119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv111119 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv111119 = ComposedModifierKt.materializeModifier($composer2, modifier$iv111119);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv111119 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111119, measurePolicy$iv111119, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111119, localMap$iv$iv111119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111119, Integer.valueOf(compositeKeyHash$iv$iv111119), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv111119, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv111119, materialized$iv$iv111119, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope15 = BoxScopeInstance.INSTANCE;
                if (bufferedFraction > 0.0f) {
                    $composer2.startReplaceGroup(7859431);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(7600922);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                if (progressFraction > 0.0f) {
                    $composer2.startReplaceGroup(8197703);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(7939194);
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                if (progressFraction > 0.0f) {
                    $composer2.startReplaceGroup(-1279874937);
                    Modifier modifierAlign118 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                    CompositionLocal this_$iv118 = CompositionLocalsKt.getLocalDensity();
                    Density $this$CommonSeekbar_u24lambda_u2418_u244_u24118 = (Density) $composer2.consume(this_$iv118);
                    float arg0$iv111111111114 = $this$CommonSeekbar_u24lambda_u2418_u244_u24118.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                    float other$iv111111111111114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                    Dp dp111115 = Dp.box-impl(Dp.constructor-impl((arg0$iv111111111114 - other$iv111111111111114) + 0.0f));
                    Dp dp111116 = Dp.box-impl(Dp.constructor-impl(0.0f));
                    float arg0$iv111111111115 = $this$CommonSeekbar_u24lambda_u2418_u244_u24118.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                    float other$iv111111111111115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                    BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign118, Dp.box-impl(RangesKt.coerceIn(dp111115, dp111116, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv111111111115 - other$iv111111111111115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-1279874937);
                    Modifier modifierAlign119 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                    CompositionLocal this_$iv119 = CompositionLocalsKt.getLocalDensity();
                    Density $this$CommonSeekbar_u24lambda_u2418_u244_u24119 = (Density) $composer2.consume(this_$iv119);
                    float arg0$iv111111111116 = $this$CommonSeekbar_u24lambda_u2418_u244_u24119.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                    float other$iv111111111111116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                    Dp dp111117 = Dp.box-impl(Dp.constructor-impl((arg0$iv111111111116 - other$iv111111111111116) + 0.0f));
                    Dp dp111118 = Dp.box-impl(Dp.constructor-impl(0.0f));
                    float arg0$iv111111111117 = $this$CommonSeekbar_u24lambda_u2418_u244_u24119.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                    float other$iv111111111111117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                    BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign119, Dp.box-impl(RangesKt.coerceIn(dp111117, dp111118, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv111111111117 - other$iv111111111111117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                long arg0$iv111111111118 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
                float other$iv111111111111118 = controlScale;
                TextUnitKt.checkArithmetic--R2X_6o(arg0$iv111111111118);
                long timeSize15 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv111111111118), TextUnit.getValue-impl(arg0$iv111111111118) * other$iv111111111111118);
                Modifier modifier$iv1111110 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv15 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical verticalAlignment$iv15 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv1111110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv15, verticalAlignment$iv15, $composer2, 6);
                int compositeKeyHash$iv$iv1111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1111110 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111110 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111110);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv1111110 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111110, measurePolicy$iv1111110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111110, localMap$iv$iv1111110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111110, Integer.valueOf(compositeKeyHash$iv$iv1111110), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111110, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111110, materialized$iv$iv1111110, ComposeUiNode.Companion.getSetModifier());
                RowScope rowScope15 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize15, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize15, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier19 = modifier;
                boolean z19 = showPointerTime;
                Function1<? super Boolean, Unit> function17 = function2;
                float f17 = controlScale;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i8 = $dirty;
        i9 = 100663296;
        $dirty = i8 | i9;
        if (($dirty & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 64) != 0) {
                showPointerTime = false;
            }
            if ((i & 128) != 0) {
                it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv1111111111111112 = (v0) -> {
                        return CommonSeekbar$lambda$0$0(v0);
                    };
                    $composer2.updateRememberedValue(value$iv1111111111111112);
                    obj10 = value$iv1111111111111112;
                } else {
                    obj10 = it$iv7;
                }
                function2 = (Function1) obj10;
            }
            if ((i & 256) != 0) {
                controlScale = 1.0f;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1660489287, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbar (CommonSeekbar.kt:70)");
            }
            AnimeLanguage.Companion companion16 = AnimeLanguage.INSTANCE;
            animeLanguageFromCode = AnimeLanguage.Companion.fromCode(selectedLanguage);
            if (animeLanguageFromCode == null) {
                animeLanguageFromCode = AnimeLanguage.SUBTITULADO;
            }
            AnimeLanguage lang16 = animeLanguageFromCode;
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv1111111111111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv1111111111111113);
                obj = value$iv1111111111111113;
            } else {
                obj = it$iv;
            }
            isDragging$delegate = (MutableState) obj;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv1111111111111114 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                $composer2.updateRememberedValue(value$iv1111111111111114);
                obj2 = value$iv1111111111111114;
            } else {
                obj2 = it$iv2;
            }
            dragValue$delegate = (MutableFloatState) obj2;
            it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv1111111111111115 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv1111111111111115);
                obj3 = value$iv1111111111111115;
            } else {
                obj3 = it$iv3;
            }
            hoveredFraction$delegate = (MutableState) obj3;
            seek$delegate = SnapshotStateKt.rememberUpdatedState(function1, $composer2, 14 & ($dirty >> 12));
            notifyScrubbing$delegate = SnapshotStateKt.rememberUpdatedState(function2, $composer2, 14 & ($dirty >> 21));
            unit = Unit.INSTANCE;
            invalid$iv = $composer2.changed(notifyScrubbing$delegate);
            Object it$iv111113 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv1111111111111116 = (v2) -> {
                    return CommonSeekbar$lambda$12$0(r0, r1, v2);
                };
                unit = unit;
                $composer2.updateRememberedValue(value$iv1111111111111116);
                obj4 = value$iv1111111111111116;
            } else {
                Object value$iv1111111111111117 = (v2) -> {
                    return CommonSeekbar$lambda$12$0(r0, r1, v2);
                };
                unit = unit;
                $composer2.updateRememberedValue(value$iv1111111111111117);
                obj4 = value$iv1111111111111117;
            }
            EffectsKt.DisposableEffect(unit, (Function1) obj4, $composer2, 6);
            if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                fCoerceIn = CommonSeekbar$lambda$5(dragValue$delegate);
            } else if (durationMs > 0) {
                fCoerceIn = RangesKt.coerceIn(positionMs / durationMs, 0.0f, 1.0f);
            } else {
                fCoerceIn = 0.0f;
            }
            progressFraction = fCoerceIn;
            if (durationMs > 0) {
                fCoerceIn2 = RangesKt.coerceIn(bufferedPositionMs / durationMs, 0.0f, 1.0f);
            } else {
                fCoerceIn2 = 0.0f;
            }
            bufferedFraction = fCoerceIn2;
            float arg0$iv111111111119 = Dimens.INSTANCE.m1878seekbarTrackHeightchRvn1I($composer2, 6);
            float other$iv111111111111119 = controlScale;
            float baseTrackHeight16 = Dp.constructor-impl((arg0$iv111111111119 * other$iv111111111111119) + 0.0f);
            float arg0$iv1111111111110 = Dimens.INSTANCE.m1877seekbarThumbSizechRvn1I($composer2, 6);
            float other$iv1111111111111110 = controlScale;
            float baseThumbSize16 = Dp.constructor-impl((arg0$iv1111111111110 * other$iv1111111111111110) + 0.0f);
            if (durationMs > 0) {
                z2 = false;
            } else {
                z2 = false;
            }
            active = z2;
            if (active) {
                f = Dp.constructor-impl(2.0f);
            } else {
                f = Dp.constructor-impl(0.0f);
            }
            float other$iv1111111111111111 = f;
            State trackHeight$delegate16 = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseTrackHeight16 + other$iv1111111111111111 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
            if (active) {
                f2 = Dp.constructor-impl(4.0f);
            } else {
                f2 = Dp.constructor-impl(0.0f);
            }
            float other$iv1111111111111112 = f2;
            thumbSize$delegate = AnimateAsStateKt.animateDpAsState-AjpBEmI(Dp.constructor-impl(baseThumbSize16 + other$iv1111111111111112 + 0.0f), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), (String) null, (Function1) null, $composer2, 48, 12);
            accentColor = lang16.m548getPrimaryColor0d7_KjU();
            bufferColor = Color.copy-wmQWz5c$default(accentColor, 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            long trackColor16 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv1111111111111118 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                $composer2.updateRememberedValue(value$iv1111111111111118);
                obj5 = value$iv1111111111111118;
            } else {
                obj5 = it$iv4;
            }
            barWidthPx$delegate = (MutableFloatState) obj5;
            Modifier modifier$iv1111111 = modifier;
            int $changed$iv16 = 14 & ($dirty >> 15);
            Arrangement.Vertical verticalArrangement$iv16 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv16 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv1111111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv16, horizontalAlignment$iv16, $composer2, (14 & ($changed$iv16 >> 3)) | (112 & ($changed$iv16 >> 3)));
            int compositeKeyHash$iv$iv1111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1111111 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1111111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111111);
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
            Composer $this$Layout_u24lambda_u240$iv$iv1111111 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111111, measurePolicy$iv1111111, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111111, localMap$iv$iv1111111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111111, Integer.valueOf(compositeKeyHash$iv$iv1111111), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111111, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111111, materialized$iv$iv1111111, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope16 = ColumnScopeInstance.INSTANCE;
            Modifier modifierFillMaxWidth$default16 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            float arg0$iv1111111111111 = Dp.constructor-impl((baseThumbSize16 * 2.0f) + 0.0f);
            float other$iv1111111111111113 = Dp.constructor-impl(8.0f);
            modifier2 = SizeKt.height-3ABfNKs(modifierFillMaxWidth$default16, Dp.constructor-impl(arg0$iv1111111111111 + other$iv1111111111111113 + 0.0f));
            it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv1111111111111119 = (v1) -> {
                    return CommonSeekbar$lambda$18$0$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv1111111111111119);
                obj6 = value$iv1111111111111119;
            } else {
                obj6 = it$iv5;
            }
            modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier2, (Function1) obj6);
            if (showPointerTime) {
                $composer2.startReplaceGroup(-655884265);
                $composer2.endReplaceGroup();
                modifier3 = Modifier.Companion;
            } else {
                $composer2.startReplaceGroup(-655912055);
                modifier4 = Modifier.Companion;
                unit2 = Unit.INSTANCE;
                it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv1213 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1

                        /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: CommonSeekbar.kt */
                        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1.class */
                        @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"})
                        @DebugMetadata(f = "CommonSeekbar.kt", l = {120}, nl = {121}, i = {0}, s = {"L$0"}, n = {"$this$awaitPointerEventScope"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1$1", v = 2)
                        @SourceDebugExtension({"SMAP\nCommonSeekbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,271:1\n296#2,2:272\n55#3:274\n55#3:279\n85#4:275\n60#4:277\n85#4:280\n65#5:276\n23#6:278\n*S KotlinDebug\n*F\n+ 1 CommonSeekbar.kt\ncom/darkdeveloper/kawaiianimes/ui/player/screen/CommonSeekbarKt$CommonSeekbar$3$2$1$1\n*L\n121#1:272,2\n125#1:274\n126#1:279\n125#1:275\n126#1:277\n126#1:280\n126#1:276\n126#1:278\n*E\n"})
                        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                            private int label;
                            private /* synthetic */ Object L$0;
                            private /* synthetic */ MutableState<Float> $hoveredFraction$delegate;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass1(MutableState<Float> mutableState, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$hoveredFraction$delegate = mutableState;
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                                Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.$hoveredFraction$delegate, continuation);
                                anonymousClass1.L$0 = value;
                                return anonymousClass1;
                            }

                            private Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> continuation) {
                                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX WARN: Code duplicated, block: B:13:0x006e  */
                            /* JADX WARN: Code duplicated, block: B:32:0x008c A[SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:11:0x0064->B:33:?, LOOP_END, SYNTHETIC] */
                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a8 -> B:5:0x002c). Please report as a decompilation issue!!! */
                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00cc -> B:5:0x002c). Please report as a decompilation issue!!! */
                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d0 -> B:5:0x002c). Please report as a decompilation issue!!! */
                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e3 -> B:5:0x002c). Please report as a decompilation issue!!! */
                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e6 -> B:5:0x002c). Please report as a decompilation issue!!! */
                            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                */
                            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                /*
                                    Method dump skipped, instruction units count: 295
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                            }

                            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                return create((AwaitPointerEventScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
                            }
                        }

                        public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                            Object objAwaitPointerEventScope = $this$invoke.awaitPointerEventScope(new AnonymousClass1(hoveredFraction$delegate, null), continuation);
                            return objAwaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
                        }
                    };
                    modifierOnGloballyPositioned = modifierOnGloballyPositioned;
                    modifier4 = modifier4;
                    unit2 = unit2;
                    $composer2.updateRememberedValue(value$iv1213);
                    obj9 = value$iv1213;
                } else {
                    obj9 = it$iv6;
                }
                Modifier modifierPointerInput17 = SuspendingPointerInputFilterKt.pointerInput(modifier4, unit2, (PointerInputEventHandler) obj9);
                $composer2.endReplaceGroup();
                modifier3 = modifierPointerInput17;
            }
            modifierThen = modifierOnGloballyPositioned.then(modifier3);
            lValueOf = Long.valueOf(durationMs);
            if (($dirty & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            invalid$iv2 = z3 | $composer2.changed(seek$delegate);
            Object it$iv111114 = $composer2.rememberedValue();
            if (!invalid$iv2) {
                Object value$iv2118 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                        if (durationMs <= 0) {
                            return Unit.INSTANCE;
                        }
                        long j = durationMs;
                        State<Function1<Long, Unit>> state = seek$delegate;
                        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                            return invoke$lambda$0(r4, r5, r6, v3);
                        }, continuation, 7, (Object) null);
                        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                    }

                    /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                    private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                        ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                        $this_pointerInput.getSize-YbymL2g();
                        float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                        CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                        return Unit.INSTANCE;
                    }
                };
                modifierThen = modifierThen;
                lValueOf = lValueOf;
                $composer2.updateRememberedValue(value$iv2118);
                obj7 = value$iv2118;
            } else {
                Object value$iv2119 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$3$1
                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                        if (durationMs <= 0) {
                            return Unit.INSTANCE;
                        }
                        long j = durationMs;
                        State<Function1<Long, Unit>> state = seek$delegate;
                        Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default($this$invoke, (Function1) null, (Function1) null, (Function3) null, (v3) -> {
                            return invoke$lambda$0(r4, r5, r6, v3);
                        }, continuation, 7, (Object) null);
                        return objDetectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectTapGestures$default : Unit.INSTANCE;
                    }

                    /* JADX WARN: Type inference failed for: r0v6, types: [float, long] */
                    private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, long $durationMs, State $seek$delegate, Offset offset) {
                        ?? IntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                        $this_pointerInput.getSize-YbymL2g();
                        float fraction = RangesKt.coerceIn(IntBitsToFloat / ((int) (IntBitsToFloat >> 32)), 0.0f, 1.0f);
                        CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (fraction * $durationMs)));
                        return Unit.INSTANCE;
                    }
                };
                modifierThen = modifierThen;
                lValueOf = lValueOf;
                $composer2.updateRememberedValue(value$iv2119);
                obj7 = value$iv2119;
            }
            modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierThen, lValueOf, (PointerInputEventHandler) obj7);
            lValueOf2 = Long.valueOf(durationMs);
            if (($dirty & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            invalid$iv3 = z4 | $composer2.changed(notifyScrubbing$delegate) | $composer2.changed(seek$delegate);
            Object it$iv111115 = $composer2.rememberedValue();
            if (!invalid$iv3) {
                Object value$iv11111111111111110 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                        if (durationMs <= 0) {
                            return Unit.INSTANCE;
                        }
                        MutableState<Boolean> mutableState = isDragging$delegate;
                        MutableFloatState mutableFloatState = dragValue$delegate;
                        State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                        Function1 function18 = (v4) -> {
                            return invoke$lambda$0(r1, r2, r3, r4, v4);
                        };
                        long j = durationMs;
                        MutableState<Boolean> mutableState2 = isDragging$delegate;
                        State<Function1<Long, Unit>> state2 = seek$delegate;
                        MutableFloatState mutableFloatState2 = dragValue$delegate;
                        State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                        Function0 function0 = () -> {
                            return invoke$lambda$1(r2, r3, r4, r5, r6);
                        };
                        MutableState<Boolean> mutableState3 = isDragging$delegate;
                        State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                        Function0 function19 = () -> {
                            return invoke$lambda$2(r3, r4);
                        };
                        MutableFloatState mutableFloatState3 = dragValue$delegate;
                        Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function18, function0, function19, (v2, v3) -> {
                            return invoke$lambda$3(r4, r5, v2, v3);
                        }, continuation);
                        return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                        $isDragging$delegate.setValue(Boolean.valueOf(true));
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                        $this_pointerInput.getSize-YbymL2g();
                        mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                        CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                        return Unit.INSTANCE;
                    }

                    private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                        $isDragging$delegate.setValue(Boolean.valueOf(false));
                        CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                        CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                        return Unit.INSTANCE;
                    }

                    private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                        $isDragging$delegate.setValue(Boolean.valueOf(false));
                        CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f18) {
                        Intrinsics.checkNotNullParameter(change, "change");
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                        $this_pointerInput.getSize-YbymL2g();
                        mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                        return Unit.INSTANCE;
                    }
                };
                modifierPointerInput = modifierPointerInput;
                lValueOf2 = lValueOf2;
                $composer2.updateRememberedValue(value$iv11111111111111110);
                obj8 = value$iv11111111111111110;
            } else {
                Object value$iv11111111111111111 = (PointerInputEventHandler) new PointerInputEventHandler() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$3$4$1
                    public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> continuation) {
                        if (durationMs <= 0) {
                            return Unit.INSTANCE;
                        }
                        MutableState<Boolean> mutableState = isDragging$delegate;
                        MutableFloatState mutableFloatState = dragValue$delegate;
                        State<Function1<Boolean, Unit>> state = notifyScrubbing$delegate;
                        Function1 function18 = (v4) -> {
                            return invoke$lambda$0(r1, r2, r3, r4, v4);
                        };
                        long j = durationMs;
                        MutableState<Boolean> mutableState2 = isDragging$delegate;
                        State<Function1<Long, Unit>> state2 = seek$delegate;
                        MutableFloatState mutableFloatState2 = dragValue$delegate;
                        State<Function1<Boolean, Unit>> state3 = notifyScrubbing$delegate;
                        Function0 function0 = () -> {
                            return invoke$lambda$1(r2, r3, r4, r5, r6);
                        };
                        MutableState<Boolean> mutableState3 = isDragging$delegate;
                        State<Function1<Boolean, Unit>> state4 = notifyScrubbing$delegate;
                        Function0 function19 = () -> {
                            return invoke$lambda$2(r3, r4);
                        };
                        MutableFloatState mutableFloatState3 = dragValue$delegate;
                        Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures($this$invoke, function18, function0, function19, (v2, v3) -> {
                            return invoke$lambda$3(r4, r5, v2, v3);
                        }, continuation);
                        return objDetectHorizontalDragGestures == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectHorizontalDragGestures : Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    private static final Unit invoke$lambda$0(PointerInputScope $this_pointerInput, MutableState $isDragging$delegate, MutableFloatState mutableFloatState, State $notifyScrubbing$delegate, Offset offset) {
                        $isDragging$delegate.setValue(Boolean.valueOf(true));
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.unbox-impl() >> 32));
                        $this_pointerInput.getSize-YbymL2g();
                        mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                        CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.TRUE);
                        return Unit.INSTANCE;
                    }

                    private static final Unit invoke$lambda$1(long $durationMs, MutableState $isDragging$delegate, State $seek$delegate, MutableFloatState $dragValue$delegate, State $notifyScrubbing$delegate) {
                        $isDragging$delegate.setValue(Boolean.valueOf(false));
                        CommonSeekbarKt.access$CommonSeekbar$lambda$10($seek$delegate).invoke(Long.valueOf((long) (CommonSeekbarKt.CommonSeekbar$lambda$5($dragValue$delegate) * $durationMs)));
                        CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                        return Unit.INSTANCE;
                    }

                    private static final Unit invoke$lambda$2(MutableState $isDragging$delegate, State $notifyScrubbing$delegate) {
                        $isDragging$delegate.setValue(Boolean.valueOf(false));
                        CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    private static final Unit invoke$lambda$3(PointerInputScope $this_pointerInput, MutableFloatState mutableFloatState, PointerInputChange change, float f18) {
                        Intrinsics.checkNotNullParameter(change, "change");
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (change.getPosition-F1C5BW0() >> 32));
                        $this_pointerInput.getSize-YbymL2g();
                        mutableFloatState.setFloatValue(RangesKt.coerceIn(fIntBitsToFloat / ((int) (mutableFloatState >> 32)), 0.0f, 1.0f));
                        return Unit.INSTANCE;
                    }
                };
                modifierPointerInput = modifierPointerInput;
                lValueOf2 = lValueOf2;
                $composer2.updateRememberedValue(value$iv11111111111111111);
                obj8 = value$iv11111111111111111;
            }
            Modifier modifier$iv1111112 = SuspendingPointerInputFilterKt.pointerInput(modifierPointerInput, lValueOf2, (PointerInputEventHandler) obj8);
            Alignment contentAlignment$iv16 = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv1111112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv16, false);
            int compositeKeyHash$iv$iv1111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1111112 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1111112 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111112);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv1111112 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111112, measurePolicy$iv1111112, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111112, localMap$iv$iv1111112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111112, Integer.valueOf(compositeKeyHash$iv$iv1111112), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111112, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111112, materialized$iv$iv1111112, ComposeUiNode.Companion.getSetModifier());
            $this$CommonSeekbar_u24lambda_u2418_u244 = BoxScopeInstance.INSTANCE;
            if (CommonSeekbar$lambda$2(isDragging$delegate)) {
                fCommonSeekbar$lambda$8 = Float.valueOf(CommonSeekbar$lambda$5(dragValue$delegate));
            } else {
                fCommonSeekbar$lambda$8 = CommonSeekbar$lambda$8(hoveredFraction$delegate);
            }
            Float previewFraction16 = fCommonSeekbar$lambda$8;
            if (fCommonSeekbar$lambda$8 != null) {
                $composer2.startReplaceGroup(-1280948467);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1280948467);
                $composer2.endReplaceGroup();
            }
            Modifier modifier$iv1111113 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), CommonSeekbar$lambda$13(trackHeight$delegate16)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((CommonSeekbar$lambda$13(trackHeight$delegate16) / 2.0f) + 0.0f))), trackColor16, (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicy$iv1111113 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv1111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1111113 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1111113 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111113);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv1111113 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111113, measurePolicy$iv1111113, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111113, localMap$iv$iv1111113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111113, Integer.valueOf(compositeKeyHash$iv$iv1111113), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111113, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111113, materialized$iv$iv1111113, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope16 = BoxScopeInstance.INSTANCE;
            if (bufferedFraction > 0.0f) {
                $composer2.startReplaceGroup(7859431);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(7600922);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, bufferedFraction), 0.0f, 1, (Object) null), bufferColor, (Shape) null, 2, (Object) null), $composer2, 0);
                $composer2.endReplaceGroup();
            }
            if (progressFraction > 0.0f) {
                $composer2.startReplaceGroup(8197703);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(7939194);
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, progressFraction), 0.0f, 1, (Object) null), accentColor, (Shape) null, 2, (Object) null), $composer2, 0);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (progressFraction > 0.0f) {
                $composer2.startReplaceGroup(-1279874937);
                Modifier modifierAlign1110 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                CompositionLocal this_$iv1110 = CompositionLocalsKt.getLocalDensity();
                Density $this$CommonSeekbar_u24lambda_u2418_u244_u241110 = (Density) $composer2.consume(this_$iv1110);
                float arg0$iv1111111111112 = $this$CommonSeekbar_u24lambda_u2418_u244_u241110.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                float other$iv1111111111111114 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                Dp dp111119 = Dp.box-impl(Dp.constructor-impl((arg0$iv1111111111112 - other$iv1111111111111114) + 0.0f));
                Dp dp1111110 = Dp.box-impl(Dp.constructor-impl(0.0f));
                float arg0$iv1111111111113 = $this$CommonSeekbar_u24lambda_u2418_u244_u241110.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                float other$iv1111111111111115 = CommonSeekbar$lambda$14(thumbSize$delegate);
                BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign1110, Dp.box-impl(RangesKt.coerceIn(dp111119, dp1111110, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv1111111111113 - other$iv1111111111111115) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1279874937);
                Modifier modifierAlign1111 = $this$CommonSeekbar_u24lambda_u2418_u244.align(Modifier.Companion, Alignment.Companion.getCenterStart());
                CompositionLocal this_$iv1111 = CompositionLocalsKt.getLocalDensity();
                Density $this$CommonSeekbar_u24lambda_u2418_u244_u241111 = (Density) $composer2.consume(this_$iv1111);
                float arg0$iv1111111111114 = $this$CommonSeekbar_u24lambda_u2418_u244_u241111.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate) * progressFraction);
                float other$iv1111111111111116 = Dp.constructor-impl((CommonSeekbar$lambda$14(thumbSize$delegate) / 2.0f) + 0.0f);
                Dp dp1111111 = Dp.box-impl(Dp.constructor-impl((arg0$iv1111111111114 - other$iv1111111111111116) + 0.0f));
                Dp dp1111112 = Dp.box-impl(Dp.constructor-impl(0.0f));
                float arg0$iv1111111111115 = $this$CommonSeekbar_u24lambda_u2418_u244_u241111.toDp-u2uoSUM(CommonSeekbar$lambda$16(barWidthPx$delegate));
                float other$iv1111111111111117 = CommonSeekbar$lambda$14(thumbSize$delegate);
                BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4$default(modifierAlign1111, Dp.box-impl(RangesKt.coerceIn(dp1111111, dp1111112, RangesKt.coerceAtLeast(Dp.box-impl(Dp.constructor-impl((arg0$iv1111111111115 - other$iv1111111111111117) + 0.0f)), Dp.box-impl(Dp.constructor-impl(0.0f)))).unbox-impl()).unbox-impl(), 0.0f, 2, (Object) null), CommonSeekbar$lambda$14(thumbSize$delegate)), accentColor, RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            long arg0$iv1111111111116 = Dimens.INSTANCE.m1870playerTimeSize5XXgJZs($composer2, 6);
            float other$iv1111111111111118 = controlScale;
            TextUnitKt.checkArithmetic--R2X_6o(arg0$iv1111111111116);
            long timeSize16 = TextUnitKt.pack(TextUnit.getRawType-impl(arg0$iv1111111111116), TextUnit.getValue-impl(arg0$iv1111111111116) * other$iv1111111111111118);
            Modifier modifier$iv1111114 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4.0f), 0.0f, 2, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv16 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical verticalAlignment$iv16 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv1111114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv16, verticalAlignment$iv16, $composer2, 6);
            int compositeKeyHash$iv$iv1111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1111114 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1111114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv1111114);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv4);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv1111114 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111114, measurePolicy$iv1111114, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111114, localMap$iv$iv1111114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111114, Integer.valueOf(compositeKeyHash$iv$iv1111114), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv1111114, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv1111114, materialized$iv$iv1111114, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope16 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(formatDuration(positionMs), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, timeSize16, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
            TextKt.Text-Nvy7gAk(formatDuration(durationMs), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, timeSize16, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 384, 0, 262122);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier110 = modifier;
            boolean z110 = showPointerTime;
            Function1<? super Boolean, Unit> function18 = function2;
            float f18 = controlScale;
            scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                return CommonSeekbar$lambda$19(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CommonSeekbar$lambda$2(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void CommonSeekbar$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float CommonSeekbar$lambda$5(MutableFloatState $dragValue$delegate) {
        return ((FloatState) $dragValue$delegate).getFloatValue();
    }

    private static final Float CommonSeekbar$lambda$8(MutableState<Float> mutableState) {
        return (Float) ((State) mutableState).getValue();
    }

    private static final Function1<Long, Unit> CommonSeekbar$lambda$10(State<? extends Function1<? super Long, Unit>> state) {
        return (Function1) state.getValue();
    }

    private static final Function1<Boolean, Unit> CommonSeekbar$lambda$11(State<? extends Function1<? super Boolean, Unit>> state) {
        return (Function1) state.getValue();
    }

    private static final float CommonSeekbar$lambda$13(State<Dp> state) {
        return ((Dp) state.getValue()).unbox-impl();
    }

    private static final float CommonSeekbar$lambda$14(State<Dp> state) {
        return ((Dp) state.getValue()).unbox-impl();
    }

    private static final float CommonSeekbar$lambda$16(MutableFloatState $barWidthPx$delegate) {
        return ((FloatState) $barWidthPx$delegate).getFloatValue();
    }

    private static final Unit CommonSeekbar$lambda$18$0$0(MutableFloatState $barWidthPx$delegate, LayoutCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        $barWidthPx$delegate.setFloatValue((int) (coordinates.getSize-YbymL2g() >> 32));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1967127727, startOffset = 9661, endOffset = 10635)
    @Composable
    private static void SeekTargetTime(BoxScope $this$SeekTargetTime, long targetMs, long durationMs, float barWidthPx, String label, Composer $composer, int $changed, int i) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$SeekTargetTime, "<this>");
        Composer $composer2 = $composer.startRestartGroup(-1967127727);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed($this$SeekTargetTime) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(targetMs) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(durationMs) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(barWidthPx) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= ((i & 8) == 0 && $composer2.changed(label)) ? 16384 : 8192;
        }
        if ($composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            $composer2.startDefaults();
            if (($changed & 1) != 0 && !$composer2.getDefaultsInvalid()) {
                $composer2.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty &= -57345;
                }
            } else if ((i & 8) != 0) {
                label = formatDuration(targetMs);
                $dirty &= -57345;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1967127727, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.screen.SeekTargetTime (CommonSeekbar.kt:234)");
            }
            if (durationMs > 0 && barWidthPx > 0.0f) {
                float fraction = RangesKt.coerceIn(targetMs, 0L, durationMs) / durationMs;
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateOf$default(IntSize.box-impl(IntSize.Companion.getZero-YbymL2g()), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                MutableState labelSize$delegate = (MutableState) obj;
                long j = Color.Companion.getWhite-0d7_KjU();
                long sp = TextUnitKt.getSp(12);
                Modifier modifierAlign = $this$SeekTargetTime.align(Modifier.Companion, Alignment.Companion.getTopStart());
                Object it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (v1) -> {
                        return SeekTargetTime$lambda$4$0(r0, v1);
                    };
                    modifierAlign = modifierAlign;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv2;
                }
                Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierAlign, (Function1) obj2);
                boolean invalid$iv = (($dirty & 7168) == 2048) | $composer2.changed(fraction);
                Object it$iv3 = $composer2.rememberedValue();
                if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = (v3) -> {
                        return SeekTargetTime$lambda$5$0(r0, r1, r2, v3);
                    };
                    modifierOnSizeChanged = modifierOnSizeChanged;
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                TextKt.Text-Nvy7gAk(label, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(OffsetKt.offset(modifierOnSizeChanged, (Function1) obj3), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.86f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(5.0f))), Dp.constructor-impl(7.0f), Dp.constructor-impl(3.0f)), j, (TextAutoSize) null, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 12)), 0, 262120);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    String str = label;
                    scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                        return SeekTargetTime$lambda$0(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                    });
                    return;
                }
                return;
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            String str2 = label;
            scopeUpdateScopeEndRestartGroup2.updateScope((v7, v8) -> {
                return SeekTargetTime$lambda$6(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final long SeekTargetTime$lambda$2(MutableState<IntSize> mutableState) {
        return ((IntSize) ((State) mutableState).getValue()).unbox-impl();
    }

    private static final void SeekTargetTime$lambda$3(MutableState<IntSize> mutableState, long j) {
        Object value$iv = IntSize.box-impl(j);
        mutableState.setValue(value$iv);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [float, long] */
    private static final IntOffset SeekTargetTime$lambda$5$0(float $barWidthPx, float $fraction, MutableState $labelSize$delegate, Density $this$offset) {
        Intrinsics.checkNotNullParameter($this$offset, "$this$offset");
        int maxX = RangesKt.coerceAtLeast(MathKt.roundToInt($barWidthPx) - ((int) (SeekTargetTime$lambda$2($labelSize$delegate) >> 32)), 0);
        ?? r0 = $barWidthPx * $fraction;
        SeekTargetTime$lambda$2($labelSize$delegate);
        int x$iv = RangesKt.coerceIn(MathKt.roundToInt(r0 - (((int) (r0 >> 32)) / 2.0f)), 0, maxX);
        int y$iv = (-((int) SeekTargetTime$lambda$2($labelSize$delegate))) - $this$offset.roundToPx-0680j_4(Dp.constructor-impl(4.0f));
        return IntOffset.box-impl(IntOffset.constructor-impl((((long) x$iv) << 32) | (((long) y$iv) & 4294967295L)));
    }

    private static String formatDuration(long ms) {
        if (ms <= 0) {
            return "0:00";
        }
        long totalSeconds = ms / 1000;
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        StringsKt.padStart(String.valueOf(totalSeconds % 60), 2, '0');
        String min = StringsKt.padStart(String.valueOf(minutes), 2, '0');
        if (hours > 0) {
            return hours + ":" + hours + ":" + min;
        }
        return minutes + ":" + minutes;
    }

    private static final DisposableEffectResult CommonSeekbar$lambda$12$0(final MutableState $isDragging$delegate, final State $notifyScrubbing$delegate, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.darkdeveloper.kawaiianimes.ui.player.screen.CommonSeekbarKt$CommonSeekbar$lambda$12$0$$inlined$onDispose$1
            public final void dispose() {
                if (CommonSeekbarKt.CommonSeekbar$lambda$2($isDragging$delegate)) {
                    CommonSeekbarKt.access$CommonSeekbar$lambda$11($notifyScrubbing$delegate).invoke(Boolean.FALSE);
                }
            }
        };
    }

    private static final Unit SeekTargetTime$lambda$4$0(MutableState $labelSize$delegate, IntSize it) {
        $labelSize$delegate.setValue(IntSize.box-impl(it.unbox-impl()));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Function1 access$CommonSeekbar$lambda$10(State $seek$delegate) {
        return (Function1) $seek$delegate.getValue();
    }

    public static final /* synthetic */ Function1 access$CommonSeekbar$lambda$11(State $notifyScrubbing$delegate) {
        return (Function1) $notifyScrubbing$delegate.getValue();
    }
}
