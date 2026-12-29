package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Path_nonAndroidKt;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FrameThemeEffects.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/FrameThemeEffectsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b*\u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0001b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b\u001a5\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001d\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0002\u0010\u001c\u001a \u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002\u001a\u0010\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\nH\u0002\u001a+\u0010$\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010'\u001a-\u0010(\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010'\u001a\u0014\u0010+\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a5\u0010,\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u00152\b\b\u0002\u0010/\u001a\u00020\u0005H\u0002¢\u0006\u0004\b0\u00101\u001a#\u00102\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¢\u0006\u0004\b3\u00104\u001a\u0014\u00105\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u00106\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u00107\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a#\u00108\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¢\u0006\u0004\b9\u00104\u001a\u0014\u0010:\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u0010;\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u001e\u0010<\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\b\b\u0002\u0010(\u001a\u00020\u0005H\u0002\u001a\u0014\u0010=\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a+\u0010%\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u0015H\u0002¢\u0006\u0004\b?\u0010@\u001a\u0014\u0010A\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u0010B\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a%\u0010C\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0002¢\u0006\u0004\bD\u00104\u001a\u0014\u0010E\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u0010F\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u0010G\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u0010H\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u0010I\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002¨\u0006J"}, d2 = {"FrameThemeEffects", "", "frame", "", "animated", "", "modifier", "Landroidx/compose/ui/Modifier;", "sharedClock", "Landroidx/compose/runtime/State;", "", "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "glint", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "point", "Landroidx/compose/ui/geometry/Offset;", "color", "Landroidx/compose/ui/graphics/Color;", "alpha", "radius", "glint-a8Bkb0Q", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJFF)V", "polar", "angle", "(FF)J", "cycle", "phase", "index", "", "count", "fade", "t", "sparks", "fire", "sparks-9LQNqLg", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJZ)V", "petals", "feather", "petals-9LQNqLg", "wandAndSword", "ribbons", "first", "second", "slash", "ribbons-OoHUuok", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJJZ)V", "runes", "runes-mxwnekA", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJ)V", "dragonJade", "slimeWater", "moonlight", "lightning", "lightning-mxwnekA", "pirateSea", "bubbles", "water", "shieldEnergy", "core", "fire-0YGnOg8", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJJ)V", "aura", "antiMagic", "swordSlash", "swordSlash-mxwnekA", "shadowWisps", "magicSeal", "halo", "dragonBreath", "gojoEnergy", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nFrameThemeEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameThemeEffects.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/FrameThemeEffectsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,431:1\n1047#2,3:432\n1050#2,3:436\n1047#2,6:439\n1#3:435\n65#4:445\n69#4:448\n65#4:450\n69#4:453\n65#4:455\n69#4:457\n65#4:459\n69#4:462\n65#4:464\n69#4:466\n65#4:468\n69#4:471\n65#4:473\n69#4:475\n65#4:485\n69#4:488\n65#4:490\n69#4:493\n65#4:495\n69#4:497\n65#4:513\n69#4:516\n65#4:518\n69#4:521\n65#4:523\n69#4:525\n65#4:527\n69#4:529\n65#4:531\n69#4:534\n65#4:536\n69#4:538\n65#4:540\n69#4:542\n65#4:544\n69#4:547\n65#4:553\n69#4:555\n65#4:576\n69#4:579\n65#4:581\n69#4:584\n65#4:586\n69#4:588\n65#4:594\n69#4:597\n60#5:446\n70#5:449\n60#5:451\n70#5:454\n60#5:456\n70#5:458\n60#5:460\n70#5:463\n60#5:465\n70#5:467\n60#5:469\n70#5:472\n60#5:474\n70#5:476\n53#5,3:478\n53#5,3:482\n60#5:486\n70#5:489\n60#5:491\n70#5:494\n60#5:496\n70#5:498\n53#5,3:500\n60#5:514\n70#5:517\n60#5:519\n70#5:522\n60#5:524\n70#5:526\n60#5:528\n70#5:530\n60#5:532\n70#5:535\n60#5:537\n70#5:539\n60#5:541\n70#5:543\n60#5:545\n70#5:548\n53#5,3:550\n60#5:554\n70#5:556\n53#5,3:557\n53#5,3:565\n53#5,3:569\n53#5,3:573\n60#5:577\n70#5:580\n60#5:582\n70#5:585\n60#5:587\n70#5:589\n53#5,3:591\n60#5:595\n70#5:598\n53#5,3:600\n53#5,3:604\n53#5,3:611\n53#5,3:615\n53#5,3:619\n53#5,3:623\n53#5,3:627\n53#5,3:631\n53#5,3:636\n53#5,3:640\n53#5,3:644\n53#5,3:648\n53#5,3:652\n53#5,3:656\n53#5,3:661\n53#5,3:665\n53#5,3:670\n53#5,3:674\n53#5,3:679\n53#5,3:684\n53#5,3:689\n53#5,3:703\n53#5,3:707\n53#5,3:715\n53#5,3:720\n53#5,3:724\n53#5,3:728\n53#5,3:732\n53#5,3:737\n53#5,3:742\n53#5,3:746\n53#5,3:783\n23#6:447\n23#6:452\n23#6:461\n23#6:470\n23#6:487\n23#6:492\n23#6:515\n23#6:520\n23#6:533\n23#6:546\n23#6:578\n23#6:583\n23#6:596\n30#7:477\n30#7:481\n30#7:499\n30#7:549\n30#7:564\n30#7:568\n30#7:572\n30#7:590\n30#7:599\n30#7:603\n30#7:610\n30#7:614\n30#7:618\n30#7:622\n30#7:626\n30#7:630\n30#7:635\n30#7:639\n30#7:643\n30#7:647\n30#7:651\n30#7:655\n30#7:660\n30#7:664\n30#7:669\n30#7:673\n30#7:678\n30#7:683\n30#7:688\n30#7:702\n30#7:706\n30#7:714\n30#7:719\n30#7:723\n30#7:727\n30#7:731\n30#7:736\n30#7:741\n30#7:745\n30#7:782\n145#8:503\n260#8,9:504\n270#8,4:560\n145#8:692\n260#8,9:693\n270#8,4:710\n179#8:749\n260#8,9:750\n235#8:759\n260#8,9:760\n124#8,3:769\n179#8:772\n260#8,9:773\n270#8,4:786\n128#8,3:790\n270#8,4:793\n270#8,4:797\n2208#9,3:607\n33#10:634\n33#10:659\n33#10:668\n33#10:677\n33#10:682\n33#10:687\n33#10:718\n33#10:735\n33#10:740\n*S KotlinDebug\n*F\n+ 1 FrameThemeEffects.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/FrameThemeEffectsKt\n*L\n31#1:432,3\n31#1:436,3\n32#1:439,6\n72#1:445\n72#1:448\n73#1:450\n73#1:453\n73#1:455\n73#1:457\n74#1:459\n74#1:462\n74#1:464\n74#1:466\n75#1:468\n75#1:471\n75#1:473\n75#1:475\n93#1:485\n93#1:488\n94#1:490\n94#1:493\n94#1:495\n94#1:497\n111#1:513\n111#1:516\n112#1:518\n112#1:521\n112#1:523\n112#1:525\n112#1:527\n112#1:529\n113#1:531\n113#1:534\n113#1:536\n113#1:538\n113#1:540\n113#1:542\n116#1:544\n116#1:547\n116#1:553\n116#1:555\n129#1:576\n129#1:579\n130#1:581\n130#1:584\n130#1:586\n130#1:588\n158#1:594\n158#1:597\n72#1:446\n72#1:449\n73#1:451\n73#1:454\n73#1:456\n73#1:458\n74#1:460\n74#1:463\n74#1:465\n74#1:467\n75#1:469\n75#1:472\n75#1:474\n75#1:476\n80#1:478,3\n88#1:482,3\n93#1:486\n93#1:489\n94#1:491\n94#1:494\n94#1:496\n94#1:498\n106#1:500,3\n111#1:514\n111#1:517\n112#1:519\n112#1:522\n112#1:524\n112#1:526\n112#1:528\n112#1:530\n113#1:532\n113#1:535\n113#1:537\n113#1:539\n113#1:541\n113#1:543\n116#1:545\n116#1:548\n116#1:550,3\n116#1:554\n116#1:556\n116#1:557,3\n123#1:565,3\n124#1:569,3\n127#1:573,3\n129#1:577\n129#1:580\n130#1:582\n130#1:585\n130#1:587\n130#1:589\n150#1:591,3\n158#1:595\n158#1:598\n181#1:600,3\n182#1:604,3\n203#1:611,3\n209#1:615,3\n214#1:619,3\n216#1:623,3\n217#1:627,3\n229#1:631,3\n233#1:636,3\n234#1:640,3\n237#1:644,3\n274#1:648,3\n281#1:652,3\n290#1:656,3\n298#1:661,3\n303#1:665,3\n305#1:670,3\n341#1:674,3\n368#1:679,3\n370#1:684,3\n389#1:689,3\n390#1:703,3\n393#1:707,3\n401#1:715,3\n402#1:720,3\n408#1:724,3\n418#1:728,3\n424#1:732,3\n426#1:737,3\n427#1:742,3\n429#1:746,3\n50#1:783,3\n72#1:447\n73#1:452\n74#1:461\n75#1:470\n93#1:487\n94#1:492\n111#1:515\n112#1:520\n113#1:533\n116#1:546\n129#1:578\n130#1:583\n158#1:596\n80#1:477\n88#1:481\n106#1:499\n116#1:549\n123#1:564\n124#1:568\n127#1:572\n150#1:590\n181#1:599\n182#1:603\n203#1:610\n209#1:614\n214#1:618\n216#1:622\n217#1:626\n229#1:630\n233#1:635\n234#1:639\n237#1:643\n274#1:647\n281#1:651\n290#1:655\n298#1:660\n303#1:664\n305#1:669\n341#1:673\n368#1:678\n370#1:683\n389#1:688\n390#1:702\n393#1:706\n401#1:714\n402#1:719\n408#1:723\n418#1:727\n424#1:731\n426#1:736\n427#1:741\n429#1:745\n50#1:782\n108#1:503\n108#1:504,9\n108#1:560,4\n389#1:692\n389#1:693,9\n389#1:710,4\n35#1:749\n35#1:750,9\n36#1:759\n36#1:760,9\n38#1:769,3\n39#1:772\n39#1:773,9\n39#1:786,4\n38#1:790,3\n36#1:793,4\n35#1:797,4\n183#1:607,3\n229#1:634\n290#1:659\n303#1:668\n341#1:677\n368#1:682\n370#1:687\n401#1:718\n424#1:735\n426#1:740\n*E\n"})
public final class FrameThemeEffectsKt {
    private static final Unit FrameThemeEffects$lambda$0(String $frame, boolean $animated, Modifier $modifier, State $sharedClock, int $$changed, int $$default, Composer $composer, int $force) {
        FrameThemeEffects($frame, $animated, $modifier, $sharedClock, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit FrameThemeEffects$lambda$3(String $frame, boolean $animated, Modifier $modifier, State $sharedClock, int $$changed, int $$default, Composer $composer, int $force) {
        FrameThemeEffects($frame, $animated, $modifier, $sharedClock, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:52:0x0107 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    /* JADX WARN: Code duplicated, block: B:55:0x010f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0132  */
    /* JADX WARN: Code duplicated, block: B:59:0x015c  */
    /* JADX WARN: Code duplicated, block: B:60:0x018c  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:64:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x0215  */
    /* JADX WARN: Code duplicated, block: B:77:0x0227  */
    /* JADX WARN: Code duplicated, block: B:80:0x023b A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 145308598, startOffset = 1100, endOffset = 3915)
    @Composable
    public static final void FrameThemeEffects(String frame, boolean animated, Modifier modifier, State<Float> state, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        State<Float> state2;
        State<Float> state3;
        State<Float> state4;
        Object it$iv;
        Object obj;
        Path aperture;
        Modifier modifier2;
        boolean z2;
        boolean invalid$iv;
        Object obj2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer $composer2 = $composer.startRestartGroup(145308598);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(frame) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(animated) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(modifier) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(state) ? 2048 : 1024;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    state = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(145308598, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.FrameThemeEffects (FrameThemeEffects.kt:27)");
                }
                if (!animated) {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        State<Float> state5 = state;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v6, v7) -> {
                            return FrameThemeEffects$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                        });
                        return;
                    }
                    return;
                }
                state2 = state;
                if (state2 == null) {
                    $composer2.startReplaceGroup(-2092352593);
                    State<Float> stateRememberAppearancePhase = PremiumProfileImageKt.rememberAppearancePhase(true, FrameArtworkPartsKt.frameMotionDuration(frame), $composer2, 6);
                    $composer2.endReplaceGroup();
                    state3 = stateRememberAppearancePhase;
                } else {
                    $composer2.startReplaceGroup(-2092353058);
                    $composer2.endReplaceGroup();
                    state3 = state2;
                }
                state4 = state3;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Path Path = Path_nonAndroidKt.Path();
                    Path.addOval$default(Path, new Rect(48.0f, 48.0f, 208.0f, 208.0f), (Path.Direction) null, 2, (Object) null);
                    $composer2.updateRememberedValue(Path);
                    obj = Path;
                } else {
                    obj = it$iv;
                }
                aperture = (Path) obj;
                modifier2 = modifier;
                boolean zChanged = $composer2.changed(state4) | $composer2.changedInstance(aperture);
                if (($dirty & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = zChanged | z2;
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv = (v3) -> {
                        return FrameThemeEffects$lambda$2$0(r0, r1, r2, v3);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv);
                    obj2 = value$iv;
                } else {
                    obj2 = it$iv2;
                }
                CanvasKt.Canvas(modifier2, (Function1) obj2, $composer2, 14 & ($dirty >> 6));
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                State<Float> state6 = state;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return FrameThemeEffects$lambda$3(r1, r2, r3, r4, r5, r6, v6, v7);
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
                state = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(145308598, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.FrameThemeEffects (FrameThemeEffects.kt:27)");
            }
            if (!animated) {
                scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    State<Float> state7 = state;
                    scopeUpdateScopeEndRestartGroup2.updateScope((v6, v7) -> {
                        return FrameThemeEffects$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                    });
                    return;
                }
                return;
            }
            state2 = state;
            if (state2 == null) {
                $composer2.startReplaceGroup(-2092352593);
                State<Float> stateRememberAppearancePhase2 = PremiumProfileImageKt.rememberAppearancePhase(true, FrameArtworkPartsKt.frameMotionDuration(frame), $composer2, 6);
                $composer2.endReplaceGroup();
                state3 = stateRememberAppearancePhase2;
            } else {
                $composer2.startReplaceGroup(-2092353058);
                $composer2.endReplaceGroup();
                state3 = state2;
            }
            state4 = state3;
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Path Path2 = Path_nonAndroidKt.Path();
                Path.addOval$default(Path2, new Rect(48.0f, 48.0f, 208.0f, 208.0f), (Path.Direction) null, 2, (Object) null);
                $composer2.updateRememberedValue(Path2);
                obj = Path2;
            } else {
                obj = it$iv;
            }
            aperture = (Path) obj;
            modifier2 = modifier;
            boolean zChanged2 = $composer2.changed(state4) | $composer2.changedInstance(aperture);
            if (($dirty & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = zChanged2 | z2;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv2 = (v3) -> {
                    return FrameThemeEffects$lambda$2$0(r0, r1, r2, v3);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                Object value$iv3 = (v3) -> {
                    return FrameThemeEffects$lambda$2$0(r0, r1, r2, v3);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv3);
                obj2 = value$iv3;
            }
            CanvasKt.Canvas(modifier2, (Function1) obj2, $composer2, 14 & ($dirty >> 6));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            State<Float> state8 = state;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return FrameThemeEffects$lambda$3(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    /* JADX INFO: renamed from: glint-a8Bkb0Q$default$1cb12140, reason: not valid java name */
    private static /* synthetic */ void m1003glinta8Bkb0Q$default$1cb12140(DrawScope drawScope, long j, long j2, float f, float f2, int i) {
        if ((i & 8) != 0) {
            f2 = 2.0f;
        }
        m1002glinta8Bkb0Q(drawScope, j, j2, f, f2);
    }

    /* JADX INFO: renamed from: glint-a8Bkb0Q, reason: not valid java name */
    private static final void m1002glinta8Bkb0Q(DrawScope $this$glint_u2da8Bkb0Q, long point, long color, float alpha, float radius) {
        DrawScope.drawCircle-V9BoPsw$default($this$glint_u2da8Bkb0Q, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(color, alpha * 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}), point, radius * 3.0f, 0, 8, (Object) null), radius * 3.0f, point, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        Path $this$glint_a8Bkb0Q_u24lambda_u240 = Path_nonAndroidKt.Path();
        $this$glint_a8Bkb0Q_u24lambda_u240.moveTo(Float.intBitsToFloat((int) (point >> 32)), Float.intBitsToFloat((int) point) - radius);
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat((int) (point >> 32)) + (radius * 0.3f), Float.intBitsToFloat((int) point) - (radius * 0.3f));
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat((int) (point >> 32)) + radius, Float.intBitsToFloat((int) point));
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat((int) (point >> 32)) + (radius * 0.3f), Float.intBitsToFloat((int) point) + (radius * 0.3f));
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat((int) (point >> 32)), Float.intBitsToFloat((int) point) + radius);
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat((int) (point >> 32)) - (radius * 0.3f), Float.intBitsToFloat((int) point) + (radius * 0.3f));
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat((int) (point >> 32)) - radius, Float.intBitsToFloat((int) point));
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat((int) (point >> 32)) - (radius * 0.3f), Float.intBitsToFloat((int) point) - (radius * 0.3f));
        $this$glint_a8Bkb0Q_u24lambda_u240.close();
        DrawScope.drawPath-LG529CI$default($this$glint_u2da8Bkb0Q, $this$glint_a8Bkb0Q_u24lambda_u240, Color.copy-wmQWz5c$default(color, alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
    }

    private static final long polar(float angle, float radius) {
        float x$iv = 128.0f + (((float) Math.cos(angle)) * radius);
        float y$iv = 128.0f + (((float) Math.sin(angle)) * radius);
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        return Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
    }

    private static final float cycle(float phase, int index, int count) {
        return (phase + (index / count)) % 1.0f;
    }

    private static final float fade(float t) {
        return RangesKt.coerceIn((float) Math.sin(((double) t) * 3.141592653589793d), 0.0f, 1.0f);
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [androidx.compose.ui.graphics.Path, long] */
    /* JADX WARN: Type inference failed for: r2v33, types: [float, long] */
    /* JADX WARN: Type inference failed for: r3v27, types: [float, long] */
    /* JADX INFO: renamed from: sparks-9LQNqLg, reason: not valid java name */
    private static final void m1004sparks9LQNqLg(DrawScope $this$sparks_u2d9LQNqLg, float phase, long color, boolean fire) {
        for (int i = 0; i < 8; i++) {
            int i2 = i;
            float t = cycle(phase, i2, 8);
            int side = i2 % 2 == 0 ? -1 : 1;
            float x$iv = 128.0f + (side * (93.0f + ((i2 % 3) * 7.0f))) + (((float) Math.sin((t * 6.0f) + i2)) * 3.0f);
            float y$iv = (208.0f - ((i2 / 2) * 31.0f)) - (t * 32.0f);
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            ?? r0 = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            if (fire) {
                Path $this$sparks_9LQNqLg_u24lambda_u240_u240 = Path_nonAndroidKt.Path();
                r0.moveTo(Float.intBitsToFloat((int) (r0 >> 32)), Float.intBitsToFloat((int) r0) - 4.0f);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (r0 >> 32)) + 4.0f;
                ?? IntBitsToFloat = Float.intBitsToFloat((int) r0) + 2.0f;
                $this$sparks_9LQNqLg_u24lambda_u240_u240.quadraticTo(fIntBitsToFloat, (float) IntBitsToFloat, Float.intBitsToFloat((int) (IntBitsToFloat >> 32)), Float.intBitsToFloat((int) IntBitsToFloat) + 3.0f);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (r0 >> 32)) - 3.0f;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) r0) + 1.0f;
                ?? IntBitsToFloat2 = Float.intBitsToFloat((int) (r0 >> 32));
                $this$sparks_9LQNqLg_u24lambda_u240_u240.quadraticTo(fIntBitsToFloat2, fIntBitsToFloat3, (float) IntBitsToFloat2, Float.intBitsToFloat((int) IntBitsToFloat2) - 4.0f);
                $this$sparks_9LQNqLg_u24lambda_u240_u240.close();
                DrawScope.drawCircle-V9BoPsw$default($this$sparks_u2d9LQNqLg, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(color, fade(t) * 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}), (long) r0, 8.0f, 0, 8, (Object) null), 8.0f, (long) r0, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                DrawScope.drawPath-LG529CI$default($this$sparks_u2d9LQNqLg, $this$sparks_9LQNqLg_u24lambda_u240_u240, Color.copy-wmQWz5c$default(color, fade(t) * 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
            } else {
                m1002glinta8Bkb0Q($this$sparks_u2d9LQNqLg, r0, color, fade(t) * 0.65f, 1.8f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v52, types: [androidx.compose.ui.graphics.Path, long] */
    /* JADX WARN: Type inference failed for: r3v29, types: [float, long] */
    /* JADX INFO: renamed from: petals-9LQNqLg, reason: not valid java name */
    public static final void m1005petals9LQNqLg(DrawScope $this$petals_u2d9LQNqLg, float phase, long color, boolean feather) {
        for (int i = 0; i < 8; i++) {
            int i2 = i;
            float t = cycle(phase, i2, 8);
            int side = i2 % 2 == 0 ? -1 : 1;
            float x$iv = 128.0f + (side * (97.0f + ((i2 % 3) * 5.0f))) + (((float) Math.sin((t * 6.0f) + i2)) * 4.0f);
            float y$iv = 28.0f + ((i2 / 2) * 38.0f) + (t * 72.0f);
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            long point = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            float degrees$iv = (((float) Math.sin((t * 6.0f) + i2)) * 35.0f) + (side * 25.0f);
            DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$petals_u2d9LQNqLg.getDrawContext();
            long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
            try {
                $this$withTransform_u24lambda_u240$iv$iv.getTransform().rotate-Uv8p0NA(degrees$iv, point);
                float length = feather ? 10.0f : 7.0f;
                ?? Path = Path_nonAndroidKt.Path();
                Path.moveTo(Float.intBitsToFloat((int) (point >> 32)), Float.intBitsToFloat((int) Path) - length);
                Path.cubicTo(Float.intBitsToFloat((int) (point >> 32)) + 6.0f, Float.intBitsToFloat((int) Path) - 2.0f, Float.intBitsToFloat((int) (Path >> 32)) + 3.0f, Float.intBitsToFloat((int) Path) + length, Float.intBitsToFloat((int) (Path >> 32)), Float.intBitsToFloat((int) Path) + length);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (point >> 32)) - 4.0f;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) point) + 1.0f;
                ?? IntBitsToFloat = Float.intBitsToFloat((int) (point >> 32)) - 3.0f;
                Path.cubicTo(fIntBitsToFloat, fIntBitsToFloat2, (float) IntBitsToFloat, Float.intBitsToFloat((int) IntBitsToFloat) - 3.0f, Float.intBitsToFloat((int) (IntBitsToFloat >> 32)), Float.intBitsToFloat((int) IntBitsToFloat) - length);
                Path.close();
                DrawScope.drawPath-LG529CI$default($this$petals_u2d9LQNqLg, (Path) Path, Color.copy-wmQWz5c$default(color, fade(t) * 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                if (feather) {
                    long j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), fade(t) * 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    float x$iv2 = Float.intBitsToFloat((int) (point >> 32));
                    float y$iv2 = (Float.intBitsToFloat((int) point) - length) + 2.0f;
                    long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
                    long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
                    long j2 = Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
                    float x$iv3 = Float.intBitsToFloat((int) (point >> 32));
                    float y$iv3 = (Float.intBitsToFloat((int) point) + length) - 1.0f;
                    long v1$iv$iv3 = Float.floatToRawIntBits(x$iv3);
                    long v2$iv$iv3 = Float.floatToRawIntBits(y$iv3);
                    DrawScope.drawLine-NGM6Ib0$default($this$petals_u2d9LQNqLg, j, j2, Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 0.7f, 0, (PathEffect) null, 0.0f, (ColorFilter) null, 0, 496, (Object) null);
                }
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            } catch (Throwable th) {
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                throw th;
            }
        }
    }

    private static final void wandAndSword(DrawScope $this$wandAndSword, float phase) {
        m1012swordSlashmxwnekA($this$wandAndSword, phase, ColorKt.Color(4294959791L));
        long v1$iv$iv = Float.floatToRawIntBits(97.0f);
        long v2$iv$iv = Float.floatToRawIntBits(46.0f);
        m1002glinta8Bkb0Q($this$wandAndSword, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), ColorKt.Color(4294958748L), fade(phase) * 0.6f, 1.7f);
        long v1$iv$iv2 = Float.floatToRawIntBits(148.0f);
        long v2$iv$iv2 = Float.floatToRawIntBits(46.0f);
        m1002glinta8Bkb0Q($this$wandAndSword, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), ColorKt.Color(4294958748L), fade((phase + 0.5f) % 1.0f) * 0.6f, 1.7f);
        for (int i = 0; i < 4; i++) {
            int i2 = i;
            float t = cycle(phase, i2, 4);
            float x$iv = 219.0f + (((float) Math.sin((t * 6.0f) + i2)) * 10.0f);
            float y$iv = 49.0f + (t * 162.0f);
            long v1$iv$iv3 = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv3 = Float.floatToRawIntBits(y$iv);
            long p = Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L));
            Path $this$wandAndSword_u24lambda_u240_u240 = Path_nonAndroidKt.Path();
            $this$wandAndSword_u24lambda_u240_u240.moveTo(Float.intBitsToFloat((int) (p >> 32)), Float.intBitsToFloat((int) p) - 4.0f);
            $this$wandAndSword_u24lambda_u240_u240.lineTo(Float.intBitsToFloat((int) (p >> 32)) + 2.0f, Float.intBitsToFloat((int) p));
            $this$wandAndSword_u24lambda_u240_u240.lineTo(Float.intBitsToFloat((int) (p >> 32)), Float.intBitsToFloat((int) p) + 4.0f);
            $this$wandAndSword_u24lambda_u240_u240.lineTo(Float.intBitsToFloat((int) (p >> 32)) - 2.0f, Float.intBitsToFloat((int) p));
            $this$wandAndSword_u24lambda_u240_u240.close();
            DrawScope.drawPath-LG529CI$default($this$wandAndSword, $this$wandAndSword_u24lambda_u240_u240, Color.copy-wmQWz5c$default(ColorKt.Color(4290835199L), fade(t) * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
            m1002glinta8Bkb0Q($this$wandAndSword, p, ColorKt.Color(4287815423L), fade(t) * 0.55f, 1.2f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ribbons-OoHUuok, reason: not valid java name */
    public static final void m1007ribbonsOoHUuok(DrawScope $this$ribbons_u2dOoHUuok, float phase, long first, long second, boolean slash) {
        for (int i = 0; i < 2; i++) {
            int side = i;
            float flip = side == 0 ? 1.0f : -1.0f;
            float sway = ((float) Math.sin((phase * 6.2831855f) + (side * 3.1415927f))) * 7.0f;
            Path $this$ribbons_OoHUuok_u24lambda_u240_u240 = Path_nonAndroidKt.Path();
            $this$ribbons_OoHUuok_u24lambda_u240_u240.moveTo(ribbons_OoHUuok$lambda$0$x(flip, sway + 40.0f), 66.0f);
            $this$ribbons_OoHUuok_u24lambda_u240_u240.cubicTo(ribbons_OoHUuok$lambda$0$x(flip, 13.0f), sway + 103.0f, ribbons_OoHUuok$lambda$0$x(flip, 58.0f), 134.0f - sway, ribbons_OoHUuok$lambda$0$x(flip, 24.0f), 165.0f);
            $this$ribbons_OoHUuok_u24lambda_u240_u240.quadraticTo(ribbons_OoHUuok$lambda$0$x(flip, 18.0f - sway), 188.0f, ribbons_OoHUuok$lambda$0$x(flip, 49.0f), 208.0f);
            float alpha = 0.25f + (0.22f * fade(phase));
            DrawScope.drawPath-GBMwjPU$default($this$ribbons_u2dOoHUuok, $this$ribbons_OoHUuok_u24lambda_u240_u240, Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(first, 0.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(first, alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(second, alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(second, 0.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), 66.0f, 208.0f, 0, 8, (Object) null), 0.0f, new Stroke(slash ? 1.5f : 2.8f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
            if (!slash) {
                DrawScope.drawPath-LG529CI$default($this$ribbons_u2dOoHUuok, $this$ribbons_OoHUuok_u24lambda_u240_u240, Color.copy-wmQWz5c$default(first, 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(8.0f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
            }
            float x$iv = ribbons_OoHUuok$lambda$0$x(flip, 29.0f + (sway * 0.4f));
            float y$iv = 82.0f + (cycle(phase, side, 2) * 114.0f);
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            m1002glinta8Bkb0Q($this$ribbons_u2dOoHUuok, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), second, fade(cycle(phase, side, 2)) * 0.7f, 1.6f);
        }
    }

    private static final float ribbons_OoHUuok$lambda$0$x(float flip, float value) {
        return (flip > 1.0f ? 1 : (flip == 1.0f ? 0 : -1)) == 0 ? value : 256.0f - value;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.compose.ui.graphics.Path, long] */
    /* JADX INFO: renamed from: runes-mxwnekA, reason: not valid java name */
    private static final void m1009runesmxwnekA(DrawScope $this$runes_u2dmxwnekA, float phase, long color) {
        for (int i = 0; i < 4; i++) {
            int i2 = i;
            float t = cycle(phase, i2, 4);
            long p = polar(((i2 / 4.0f) + 0.125f) * 6.2831855f, 109.0f + (t * 7.0f));
            ?? Path = Path_nonAndroidKt.Path();
            Path.moveTo(Float.intBitsToFloat((int) (p >> 32)), Float.intBitsToFloat((int) Path) - 5.0f);
            Path.lineTo(Float.intBitsToFloat((int) (p >> 32)) + 2.5f, Float.intBitsToFloat((int) Path));
            Path.lineTo(Float.intBitsToFloat((int) (p >> 32)), Float.intBitsToFloat((int) Path) + 5.0f);
            Path.lineTo(Float.intBitsToFloat((int) (p >> 32)) - 2.5f, Float.intBitsToFloat((int) Path));
            Path.close();
            DrawScope.drawPath-LG529CI$default($this$runes_u2dmxwnekA, (Path) Path, Color.copy-wmQWz5c$default(color, fade(t) * 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(0.9f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
            m1002glinta8Bkb0Q($this$runes_u2dmxwnekA, p, color, fade(t) * 0.65f, 1.3f);
        }
    }

    private static final void dragonJade(DrawScope $this$dragonJade, float phase) {
        for (int i = 0; i < 4; i++) {
            int i2 = i;
            float t = cycle(phase, i2, 4);
            float x = i2 % 2 == 0 ? 22.0f : 213.0f;
            float y = (93.0f + ((i2 / 2) * 77.0f)) - (((float) Math.sin((t * 2.0f) * 3.1415927f)) * 5.0f);
            Path $this$dragonJade_u24lambda_u240_u240 = Path_nonAndroidKt.Path();
            $this$dragonJade_u24lambda_u240_u240.moveTo(x, y + 5.0f);
            $this$dragonJade_u24lambda_u240_u240.cubicTo(x - 8.0f, y - 4.0f, x + 5.0f, y - 13.0f, x + 12.0f, y - 5.0f);
            $this$dragonJade_u24lambda_u240_u240.cubicTo(x + 20.0f, y - 13.0f, x + 28.0f, y + 2.0f, x + 18.0f, y + 5.0f);
            $this$dragonJade_u24lambda_u240_u240.cubicTo(x + 9.0f, y + 9.0f, x + 5.0f, y + 1.0f, x + 12.0f, y);
            float alpha = 0.45f + (fade(t) * 0.5f);
            DrawScope.drawPath-LG529CI$default($this$dragonJade, $this$dragonJade_u24lambda_u240_u240, Color.copy-wmQWz5c$default(ColorKt.Color(4294953040L), alpha * 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(7.0f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
            DrawScope.drawPath-LG529CI$default($this$dragonJade, $this$dragonJade_u24lambda_u240_u240, Color.copy-wmQWz5c$default(ColorKt.Color(4294964942L), alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(2.2f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
        }
        for (int i3 = 0; i3 < 3; i3++) {
            float fCycle = cycle(phase, i3, 3);
            long j = Offset.constructor-impl((((long) Float.floatToRawIntBits(39.0f - (fCycle * 24.0f))) << 32) | (((long) Float.floatToRawIntBits(81.0f + (((float) Math.sin(fCycle * 5.0f)) * 6.0f))) & 4294967295L));
            DrawScope.drawCircle-V9BoPsw$default($this$dragonJade, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.Color(4293263331L), fade(fCycle) * 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}), j, 7.0f + (fCycle * 5.0f), 0, 8, (Object) null), 7.0f + (fCycle * 5.0f), j, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        }
        long v1$iv$iv = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv = Float.floatToRawIntBits(199.0f);
        long v1$iv$iv2 = Float.floatToRawIntBits(107.0f);
        long v2$iv$iv2 = Float.floatToRawIntBits(202.0f);
        long v1$iv$iv3 = Float.floatToRawIntBits(150.0f);
        long v2$iv$iv3 = Float.floatToRawIntBits(202.0f);
        long v1$iv$iv4 = Float.floatToRawIntBits(186.0f);
        long v2$iv$iv4 = Float.floatToRawIntBits(59.0f);
        long v1$iv$iv5 = Float.floatToRawIntBits(208.0f);
        long v2$iv$iv5 = Float.floatToRawIntBits(118.0f);
        List jewels = CollectionsKt.listOf(new Offset[]{Offset.box-impl(Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L))), Offset.box-impl(Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L))), Offset.box-impl(Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L))), Offset.box-impl(Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L))), Offset.box-impl(Offset.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L)))});
        List $this$forEachIndexed$iv = jewels;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int i4 = index$iv;
            index$iv++;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            long point = ((Offset) item$iv).unbox-impl();
            m1002glinta8Bkb0Q($this$dragonJade, point, ColorKt.Color(4290117603L), 0.35f + (fade(cycle(phase, i4, jewels.size())) * 0.6f), i4 == 0 ? 5.0f : 3.2f);
        }
    }

    private static final void slimeWater(DrawScope $this$slimeWater, float phase) {
        for (int i = 0; i < 2; i++) {
            int side = i;
            float sway = ((float) Math.sin(((float) (((double) (phase * 2.0f)) * 3.141592653589793d)) + (side * 3.1415927f))) * 6.0f;
            Path $this$slimeWater_u24lambda_u240_u240 = Path_nonAndroidKt.Path();
            $this$slimeWater_u24lambda_u240_u240.moveTo(slimeWater$lambda$0$x(side, 46.0f), 70.0f);
            $this$slimeWater_u24lambda_u240_u240.cubicTo(slimeWater$lambda$0$x(side, 15.0f), sway + 88.0f, slimeWater$lambda$0$x(side, 49.0f), 113.0f - sway, slimeWater$lambda$0$x(side, 29.0f), 137.0f);
            $this$slimeWater_u24lambda_u240_u240.cubicTo(slimeWater$lambda$0$x(side, 10.0f), sway + 158.0f, slimeWater$lambda$0$x(side, 51.0f), 184.0f - sway, slimeWater$lambda$0$x(side, 37.0f), 204.0f);
            $this$slimeWater_u24lambda_u240_u240.quadraticTo(slimeWater$lambda$0$x(side, 35.0f), 218.0f, slimeWater$lambda$0$x(side, 64.0f), 226.0f);
            DrawScope.drawPath-LG529CI$default($this$slimeWater, $this$slimeWater_u24lambda_u240_u240, Color.copy-wmQWz5c$default(ColorKt.Color(4280917503L), 0.28f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(8.0f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
            DrawScope.drawPath-LG529CI$default($this$slimeWater, $this$slimeWater_u24lambda_u240_u240, Color.copy-wmQWz5c$default(ColorKt.Color(4288081151L), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(2.4f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
            float t = cycle(phase, side, 2);
            float x$iv = slimeWater$lambda$0$x(side, 32.0f + (((float) Math.sin(t * 6.0f)) * 6.0f));
            float y$iv = 80.0f + (t * 132.0f);
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            m1002glinta8Bkb0Q($this$slimeWater, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), ColorKt.Color(4293262591L), 0.45f + (fade(t) * 0.5f), 3.8f);
        }
        for (int i2 = 0; i2 < 10; i2++) {
            int i3 = i2;
            float t2 = cycle(phase, i3, 10);
            float x$iv2 = (i3 % 2 == 0 ? 22.0f + ((i3 % 3) * 7.0f) : 234.0f - ((i3 % 3) * 7.0f)) + (((float) Math.sin((t2 * 6.0f) + i3)) * 5.0f);
            float y$iv2 = 228.0f - (t2 * 166.0f);
            long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
            long v2$iv$iv2 = Float.floatToRawIntBits(y$iv2);
            long p = Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
            float radius = 2.8f + ((i3 % 3) * 1.2f);
            float alpha = fade(t2) * 0.9f;
            DrawScope.drawCircle-VaOC9Bg$default($this$slimeWater, Color.copy-wmQWz5c$default(ColorKt.Color(4283811839L), alpha * 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null), radius + 2.0f, p, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
            DrawScope.drawCircle-VaOC9Bg$default($this$slimeWater, Color.copy-wmQWz5c$default(ColorKt.Color(4290180863L), alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null), radius, p, 0.0f, new Stroke(1.3f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 104, (Object) null);
            long j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            float x$iv3 = (-radius) * 0.3f;
            float y$iv3 = (-radius) * 0.4f;
            long v1$iv$iv3 = Float.floatToRawIntBits(x$iv3);
            long v2$iv$iv3 = Float.floatToRawIntBits(y$iv3);
            DrawScope.drawCircle-VaOC9Bg$default($this$slimeWater, j, 0.9f, Offset.plus-MK-Hz9U(p, Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L))), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        }
        long v1$iv$iv4 = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv4 = Float.floatToRawIntBits(232.0f);
        m1002glinta8Bkb0Q($this$slimeWater, Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)), ColorKt.Color(4289983999L), 0.35f + (fade(phase) * 0.6f), 4.0f);
        long v1$iv$iv5 = Float.floatToRawIntBits(195.0f);
        long v2$iv$iv5 = Float.floatToRawIntBits(96.0f);
        m1002glinta8Bkb0Q($this$slimeWater, Offset.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L)), ColorKt.Color(4292934399L), 0.3f + (fade((phase + 0.5f) % 1.0f) * 0.65f), 4.0f);
    }

    private static final float slimeWater$lambda$0$x(int $side, float value) {
        return $side == 0 ? value : 256.0f - value;
    }

    private static final void moonlight(DrawScope $this$moonlight, float phase) {
        for (int i = 0; i < 8; i++) {
            int i2 = i;
            float t = cycle(phase, i2, 8);
            float angle = (float) (((double) (t * 2.0f)) * 3.141592653589793d);
            float radius = 99.0f + (((float) Math.sin((angle * 2.0f) + i2)) * 5.0f);
            long point = polar(angle, radius);
            long color = i2 % 2 == 0 ? ColorKt.Color(4294961571L) : ColorKt.Color(4294950623L);
            float x$iv = 128.0f - radius;
            float y$iv = 128.0f - radius;
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            float width$iv = radius * 2.0f;
            float height$iv = radius * 2.0f;
            long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
            long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
            DrawScope.drawArc-yD3GUKo$default($this$moonlight, Color.copy-wmQWz5c$default(color, 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (t * 360.0f) - 13.0f, 11.0f, false, j, Size.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, new Stroke(1.6f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
            m1002glinta8Bkb0Q($this$moonlight, point, color, 0.55f + (fade(t) * 0.4f), 3.2f + (i2 % 2));
        }
        float breath = 0.35f + (fade(phase) * 0.55f);
        long v1$iv$iv3 = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv3 = Float.floatToRawIntBits(24.0f);
        m1002glinta8Bkb0Q($this$moonlight, Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), ColorKt.Color(4294963903L), breath, 5.0f);
        long v1$iv$iv4 = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv4 = Float.floatToRawIntBits(218.0f);
        m1002glinta8Bkb0Q($this$moonlight, Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)), ColorKt.Color(4294946777L), 0.35f + (fade((phase + 0.5f) % 1.0f) * 0.55f), 5.5f);
        for (int i3 = 0; i3 < 2; i3++) {
            int side = i3;
            float t2 = cycle(phase, side, 2);
            float x$iv2 = side == 0 ? 33.0f : 223.0f;
            float y$iv2 = 184.0f - (t2 * 95.0f);
            long v1$iv$iv5 = Float.floatToRawIntBits(x$iv2);
            long v2$iv$iv5 = Float.floatToRawIntBits(y$iv2);
            long point2 = Offset.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L));
            m1002glinta8Bkb0Q($this$moonlight, point2, ColorKt.Color(4294963928L), fade(t2) * 0.9f, 3.5f);
        }
    }

    /* JADX INFO: renamed from: lightning-mxwnekA, reason: not valid java name */
    private static final void m1010lightningmxwnekA(DrawScope $this$lightning_u2dmxwnekA, float phase, long color) {
        for (int i = 0; i < 2; i++) {
            int side = i;
            float t = cycle(phase, side, 2);
            float x = side == 0 ? 27.0f : 229.0f;
            float dx = side == 0 ? 1.0f : -1.0f;
            float y = 71.0f + (t * 80.0f);
            Path $this$lightning_mxwnekA_u24lambda_u240_u240 = Path_nonAndroidKt.Path();
            $this$lightning_mxwnekA_u24lambda_u240_u240.moveTo(x, y);
            $this$lightning_mxwnekA_u24lambda_u240_u240.lineTo(x + (dx * 8.0f), y + 12.0f);
            $this$lightning_mxwnekA_u24lambda_u240_u240.lineTo(x - (dx * 2.0f), y + 19.0f);
            $this$lightning_mxwnekA_u24lambda_u240_u240.lineTo(x + (dx * 7.0f), y + 36.0f);
            DrawScope.drawPath-LG529CI$default($this$lightning_u2dmxwnekA, $this$lightning_mxwnekA_u24lambda_u240_u240, Color.copy-wmQWz5c$default(color, fade(t) * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(1.6f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
        }
    }

    private static final void pirateSea(DrawScope $this$pirateSea, float phase) {
        float tide = (float) Math.sin(phase * 6.2831855f);
        for (int i = 0; i < 2; i++) {
            int side = i;
            float sway = (side == 0 ? tide : -tide) * 5.0f;
            Path $this$pirateSea_u24lambda_u240_u240 = Path_nonAndroidKt.Path();
            $this$pirateSea_u24lambda_u240_u240.moveTo(pirateSea$lambda$0$x(side, 30.0f), sway + 143.0f);
            $this$pirateSea_u24lambda_u240_u240.cubicTo(pirateSea$lambda$0$x(side, 8.0f), sway + 159.0f, pirateSea$lambda$0$x(side, 46.0f), 173.0f - sway, pirateSea$lambda$0$x(side, 27.0f), 187.0f);
            $this$pirateSea_u24lambda_u240_u240.cubicTo(pirateSea$lambda$0$x(side, 14.0f), sway + 197.0f, pirateSea$lambda$0$x(side, 41.0f), 216.0f - sway, pirateSea$lambda$0$x(side, 59.0f), 218.0f);
            DrawScope.drawPath-LG529CI$default($this$pirateSea, $this$pirateSea_u24lambda_u240_u240, Color.copy-wmQWz5c$default(ColorKt.Color(4284995557L), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(3.0f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
            Path $this$pirateSea_u24lambda_u240_u241 = Path_nonAndroidKt.Path();
            $this$pirateSea_u24lambda_u240_u241.moveTo(pirateSea$lambda$0$x(side, 29.0f), sway + 179.0f);
            $this$pirateSea_u24lambda_u240_u241.cubicTo(pirateSea$lambda$0$x(side, 45.0f), sway + 170.0f, pirateSea$lambda$0$x(side, 44.0f), sway + 153.0f, pirateSea$lambda$0$x(side, 30.0f), sway + 157.0f);
            $this$pirateSea_u24lambda_u240_u241.cubicTo(pirateSea$lambda$0$x(side, 21.0f), sway + 160.0f, pirateSea$lambda$0$x(side, 30.0f), sway + 170.0f, pirateSea$lambda$0$x(side, 34.0f), sway + 165.0f);
            DrawScope.drawPath-LG529CI$default($this$pirateSea, $this$pirateSea_u24lambda_u240_u241, Color.copy-wmQWz5c$default(ColorKt.Color(4293000191L), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(1.7f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
        }
        long v1$iv$iv = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv = Float.floatToRawIntBits(205.0f);
        m1002glinta8Bkb0Q($this$pirateSea, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), ColorKt.Color(4294958981L), fade(phase) * 0.8f, 2.4f);
    }

    private static final float pirateSea$lambda$0$x(int $side, float value) {
        return $side == 0 ? value : 256.0f - value;
    }

    private static final void bubbles(DrawScope $this$bubbles, float phase) {
        for (int i = 0; i < 6; i++) {
            int i2 = i;
            float t = cycle(phase, i2, 6);
            float x$iv = (i2 % 2 == 0 ? 29.0f + ((i2 % 3) * 5.0f) : 227.0f - ((i2 % 3) * 5.0f)) + (((float) Math.sin((t * 6.0f) + i2)) * 4.0f);
            float y$iv = 211.0f - (t * 133.0f);
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            long p = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            DrawScope.drawCircle-VaOC9Bg$default($this$bubbles, Color.copy-wmQWz5c$default(ColorKt.Color(4287425007L), fade(t) * 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 2.0f + (i2 % 3), p, 0.0f, new Stroke(0.8f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 104, (Object) null);
        }
    }

    private static final void shieldEnergy(DrawScope $this$shieldEnergy, float phase) {
        m1009runesmxwnekA($this$shieldEnergy, phase, ColorKt.Color(4288479161L));
        long v1$iv$iv = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv = Float.floatToRawIntBits(41.0f);
        long gem = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        float pulse = 0.4f + (fade(phase) * 0.5f);
        DrawScope.drawCircle-V9BoPsw$default($this$shieldEnergy, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.Color(4286185367L), pulse * 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}), gem, 17.0f, 0, 8, (Object) null), 17.0f, gem, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        long v1$iv$iv2 = Float.floatToRawIntBits(11.0f);
        long v2$iv$iv2 = Float.floatToRawIntBits(11.0f);
        long j = Offset.minus-MK-Hz9U(gem, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)));
        long v1$iv$iv3 = Float.floatToRawIntBits(22.0f);
        long v2$iv$iv3 = Float.floatToRawIntBits(22.0f);
        DrawScope.drawArc-yD3GUKo$default($this$shieldEnergy, Color.copy-wmQWz5c$default(ColorKt.Color(4290379729L), pulse, 0.0f, 0.0f, 0.0f, 14, (Object) null), phase * 360.0f, 100.0f, false, j, Size.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 0.0f, new Stroke(1.8f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
        m1002glinta8Bkb0Q($this$shieldEnergy, gem, ColorKt.Color(4293197798L), pulse, 3.8f);
        long v1$iv$iv4 = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv4 = Float.floatToRawIntBits(214.0f);
        m1002glinta8Bkb0Q($this$shieldEnergy, Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)), ColorKt.Color(4294956426L), 0.3f + (fade((phase + 0.5f) % 1.0f) * 0.6f), 4.0f);
    }

    /* JADX INFO: renamed from: fire-0YGnOg8, reason: not valid java name */
    private static final void m1011fire0YGnOg8(DrawScope $this$fire_u2d0YGnOg8, float phase, long first, long core) {
        for (int i = 0; i < 6; i++) {
            int i2 = i;
            float side = i2 % 2 == 0 ? 1.0f : -1.0f;
            float t = cycle(phase, i2, 6);
            float wave = (float) Math.sin((float) (((double) (t * 2.0f)) * 3.141592653589793d));
            float y = 66.0f + ((i2 / 2) * 48.0f);
            float x = side > 0.0f ? 31.0f : 225.0f;
            float reach = 21.0f + (wave * 7.0f);
            float tip = x - (side * (7.0f + (((float) Math.sin((t * 9.0f) + i2)) * 4.0f)));
            Path $this$fire_0YGnOg8_u24lambda_u240_u240 = Path_nonAndroidKt.Path();
            $this$fire_0YGnOg8_u24lambda_u240_u240.moveTo(x + (side * 5.0f), y + 16.0f);
            $this$fire_0YGnOg8_u24lambda_u240_u240.cubicTo(x - (side * 12.0f), y + 9.0f, x + (side * 5.0f), y - 3.0f, tip, y - reach);
            $this$fire_0YGnOg8_u24lambda_u240_u240.cubicTo(x + (side * 18.0f), y - 9.0f, x + (side * 14.0f), y + 10.0f, x + (side * 5.0f), y + 16.0f);
            $this$fire_0YGnOg8_u24lambda_u240_u240.close();
            float alpha = 0.3f + (0.35f * fade(t));
            DrawScope.drawPath-GBMwjPU$default($this$fire_u2d0YGnOg8, $this$fire_0YGnOg8_u24lambda_u240_u240, Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(core, 0.9f * alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(first, alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(first, 0.0f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), y - reach, y + 16.0f, 0, 8, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
            Path $this$fire_0YGnOg8_u24lambda_u240_u241 = Path_nonAndroidKt.Path();
            $this$fire_0YGnOg8_u24lambda_u240_u241.moveTo(x + (side * 5.0f), y + 8.0f);
            $this$fire_0YGnOg8_u24lambda_u240_u241.cubicTo(x - (side * 5.0f), y, x + (side * 4.0f), y - 6.0f, tip, (y - reach) + 3.0f);
            DrawScope.drawPath-LG529CI$default($this$fire_u2d0YGnOg8, $this$fire_0YGnOg8_u24lambda_u240_u241, Color.copy-wmQWz5c$default(core, 0.65f * alpha, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(1.2f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
        }
    }

    private static final void aura(DrawScope $this$aura, float phase) {
        for (int i = 0; i < 4; i++) {
            int i2 = i;
            float t = cycle(phase, i2, 4);
            float start = i2 % 2 == 0 ? 135.0f : -45.0f;
            float x$iv = 9.0f + (t * 6.0f);
            float y$iv = 9.0f + (t * 6.0f);
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            float width$iv = 238.0f - (t * 12.0f);
            float height$iv = 238.0f - (t * 12.0f);
            long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
            long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
            DrawScope.drawArc-yD3GUKo$default($this$aura, Color.copy-wmQWz5c$default(ColorKt.Color(4294955609L), fade(t) * 0.32f, 0.0f, 0.0f, 0.0f, 14, (Object) null), start - (t * 65.0f), 50.0f, false, j, Size.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, new Stroke(4.0f - (t * 2.0f), 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
        }
        m1004sparks9LQNqLg($this$aura, phase, ColorKt.Color(4294959229L), true);
    }

    private static final void antiMagic(DrawScope $this$antiMagic, float phase) {
        for (int i = 0; i < 4; i++) {
            int i2 = i;
            float t = cycle(phase, i2, 4);
            boolean z = i2 % 2 == 0;
            boolean left = z;
            float x = z ? 24.0f : 232.0f;
            float direction = left ? 1.0f : -1.0f;
            float y = 190.0f - (t * 125.0f);
            Path $this$antiMagic_u24lambda_u240_u240 = Path_nonAndroidKt.Path();
            $this$antiMagic_u24lambda_u240_u240.moveTo(x, y + 27.0f);
            $this$antiMagic_u24lambda_u240_u240.cubicTo(x - (direction * 9.0f), y + 14.0f, x + (direction * 16.0f), y + 8.0f, x + (direction * 2.0f), y - 6.0f);
            $this$antiMagic_u24lambda_u240_u240.lineTo(x + (direction * 10.0f), y - 19.0f);
            DrawScope.drawPath-LG529CI$default($this$antiMagic, $this$antiMagic_u24lambda_u240_u240, Color.copy-wmQWz5c$default(ColorKt.Color(4281600021L), fade(t) * 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(5.0f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
            DrawScope.drawPath-LG529CI$default($this$antiMagic, $this$antiMagic_u24lambda_u240_u240, Color.copy-wmQWz5c$default(ColorKt.Color(4294911045L), fade(t) * 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(1.4f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
        }
        m1012swordSlashmxwnekA($this$antiMagic, phase, ColorKt.Color(4293865550L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: swordSlash-mxwnekA, reason: not valid java name */
    public static final void m1012swordSlashmxwnekA(DrawScope $this$swordSlash_u2dmxwnekA, float phase, long color) {
        float t = (phase * 3.0f) % 1.0f;
        float alpha = fade(t) * fade(t);
        long v1$iv$iv = Float.floatToRawIntBits(16.0f);
        long v2$iv$iv = Float.floatToRawIntBits(16.0f);
        long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        long v1$iv$iv2 = Float.floatToRawIntBits(224.0f);
        long v2$iv$iv2 = Float.floatToRawIntBits(224.0f);
        DrawScope.drawArc-yD3GUKo$default($this$swordSlash_u2dmxwnekA, Color.copy-wmQWz5c$default(color, alpha * 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (-75.0f) + (t * 35.0f), 42.0f, false, j, Size.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, new Stroke((2.5f * (1.0f - t)) + 0.6f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
        long v1$iv$iv3 = Float.floatToRawIntBits(12.0f);
        long v2$iv$iv3 = Float.floatToRawIntBits(12.0f);
        long j2 = Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L));
        long v1$iv$iv4 = Float.floatToRawIntBits(232.0f);
        long v2$iv$iv4 = Float.floatToRawIntBits(232.0f);
        DrawScope.drawArc-yD3GUKo$default($this$swordSlash_u2dmxwnekA, Color.copy-wmQWz5c$default(color, alpha * 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 115.0f + (t * 35.0f), 30.0f, false, j2, Size.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)), 0.0f, new Stroke(1.1f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
    }

    private static final void shadowWisps(DrawScope $this$shadowWisps, float phase) {
        for (int i = 0; i < 4; i++) {
            int i2 = i;
            float t = cycle(phase, i2, 4);
            float x = i2 % 2 == 0 ? 37.0f : 219.0f;
            float y = 215.0f - (t * 145.0f);
            float drift = ((float) Math.sin((t * 8.0f) + i2)) * 8.0f;
            Path $this$shadowWisps_u24lambda_u240_u240 = Path_nonAndroidKt.Path();
            $this$shadowWisps_u24lambda_u240_u240.moveTo(x, y + 23.0f);
            $this$shadowWisps_u24lambda_u240_u240.cubicTo(x + drift, y + 8.0f, x - drift, y, x + (drift * 0.5f), y - 16.0f);
            DrawScope.drawPath-LG529CI$default($this$shadowWisps, $this$shadowWisps_u24lambda_u240_u240, Color.copy-wmQWz5c$default(ColorKt.Color(4285095423L), fade(t) * 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(5.0f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
            DrawScope.drawPath-LG529CI$default($this$shadowWisps, $this$shadowWisps_u24lambda_u240_u240, Color.copy-wmQWz5c$default(ColorKt.Color(4290037247L), fade(t) * 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(1.1f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
        }
    }

    private static final void magicSeal(DrawScope $this$magicSeal, float phase) {
        float degrees$iv = phase * 360.0f;
        long v1$iv$iv = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv = Float.floatToRawIntBits(23.0f);
        long pivot$iv = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$magicSeal.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            $this$withTransform_u24lambda_u240$iv$iv.getTransform().rotate-Uv8p0NA(degrees$iv, pivot$iv);
            long j = Color.copy-wmQWz5c$default(ColorKt.Color(4292260351L), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            long v1$iv$iv2 = Float.floatToRawIntBits(128.0f);
            long v2$iv$iv2 = Float.floatToRawIntBits(23.0f);
            DrawScope.drawCircle-VaOC9Bg$default($this$magicSeal, j, 16.0f, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, new Stroke(0.7f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 104, (Object) null);
            for (int i = 0; i < 3; i++) {
                float a = (float) (((double) (i / 3.0f)) * 3.141592653589793d * 2.0d);
                float x$iv = 128.0f + (((float) Math.cos(a)) * 16.0f);
                float y$iv = 23.0f + (((float) Math.sin(a)) * 16.0f);
                long v1$iv$iv3 = Float.floatToRawIntBits(x$iv);
                long v2$iv$iv3 = Float.floatToRawIntBits(y$iv);
                m1002glinta8Bkb0Q($this$magicSeal, Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), ColorKt.Color(4293314559L), 0.75f, 2.0f);
            }
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
        } catch (Throwable th) {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            throw th;
        }
    }

    private static final void halo(DrawScope $this$halo, float phase) {
        float breath = ((float) Math.sin(phase * 6.2831855f)) * 2.0f;
        float val2$iv$iv = breath + 14.0f;
        long v1$iv$iv = Float.floatToRawIntBits(100.0f);
        long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
        long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        long v1$iv$iv2 = Float.floatToRawIntBits(56.0f);
        long v2$iv$iv2 = Float.floatToRawIntBits(15.0f);
        DrawScope.drawArc-yD3GUKo$default($this$halo, Color.copy-wmQWz5c$default(ColorKt.Color(4294962609L), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), phase * 360.0f, 105.0f, false, j, Size.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, new Stroke(1.7f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
        long v1$iv$iv3 = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv3 = Float.floatToRawIntBits(32.0f);
        m1002glinta8Bkb0Q($this$halo, Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), ColorKt.Color(4294965467L), 0.3f + (fade(phase) * 0.6f), 3.3f);
    }

    private static final void dragonBreath(DrawScope $this$dragonBreath, float phase) {
        for (int i = 0; i < 3; i++) {
            int i2 = i;
            float t = cycle(phase, i2, 3);
            float x$iv = 39.0f - (t * 24.0f);
            float y$iv = 81.0f + (((float) Math.sin(t * 5.0f)) * 6.0f);
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            long p = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            DrawScope.drawCircle-V9BoPsw$default($this$dragonBreath, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.Color(4293263331L), fade(t) * 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}), p, 7.0f + (t * 5.0f), 0, 8, (Object) null), 7.0f + (t * 5.0f), p, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        }
    }

    private static final void gojoEnergy(DrawScope $this$gojoEnergy, float phase) {
        for (int i = 0; i < 2; i++) {
            int side = i;
            float t = cycle(phase, side, 2);
            long v1$iv$iv = Float.floatToRawIntBits(side == 0 ? 54.0f : 198.0f);
            long v2$iv$iv = Float.floatToRawIntBits(95.0f);
            long center = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            long color = ColorKt.Color(side == 0 ? 4285052927L : 4294930823L);
            float pulse = 0.4f + (fade(t) * 0.5f);
            DrawScope.drawCircle-V9BoPsw$default($this$gojoEnergy, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(color, pulse * 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}), center, 25.0f, 0, 8, (Object) null), 25.0f, center, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
            long v1$iv$iv2 = Float.floatToRawIntBits(23.0f);
            long v2$iv$iv2 = Float.floatToRawIntBits(23.0f);
            long j = Offset.minus-MK-Hz9U(center, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)));
            long v1$iv$iv3 = Float.floatToRawIntBits(46.0f);
            long v2$iv$iv3 = Float.floatToRawIntBits(46.0f);
            DrawScope.drawArc-yD3GUKo$default($this$gojoEnergy, Color.copy-wmQWz5c$default(color, pulse, 0.0f, 0.0f, 0.0f, 14, (Object) null), t * 360.0f, 115.0f, false, j, Size.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 0.0f, new Stroke(2.3f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
            long v1$iv$iv4 = Float.floatToRawIntBits(18.0f);
            long v2$iv$iv4 = Float.floatToRawIntBits(18.0f);
            long j2 = Offset.minus-MK-Hz9U(center, Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)));
            long v1$iv$iv5 = Float.floatToRawIntBits(36.0f);
            long v2$iv$iv5 = Float.floatToRawIntBits(36.0f);
            DrawScope.drawArc-yD3GUKo$default($this$gojoEnergy, Color.copy-wmQWz5c$default(ColorKt.Color(4294242303L), pulse * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), ((-t) * 360.0f) + 120.0f, 50.0f, false, j2, Size.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L)), 0.0f, new Stroke(1.2f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
            long v1$iv$iv6 = Float.floatToRawIntBits(-8.0f);
            long v2$iv$iv6 = Float.floatToRawIntBits(-8.0f);
            m1002glinta8Bkb0Q($this$gojoEnergy, Offset.plus-MK-Hz9U(center, Offset.constructor-impl((v1$iv$iv6 << 32) | (v2$iv$iv6 & 4294967295L))), color, pulse, 3.8f);
        }
        long v1$iv$iv7 = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv7 = Float.floatToRawIntBits(219.0f);
        m1002glinta8Bkb0Q($this$gojoEnergy, Offset.constructor-impl((v1$iv$iv7 << 32) | (v2$iv$iv7 & 4294967295L)), ColorKt.Color(4291539711L), 0.3f + (fade(phase) * 0.6f), 4.0f);
    }

    private static final void water(DrawScope $this$water, float phase, boolean petals) {
        for (int i = 0; i < 2; i++) {
            int i2 = i;
            float t = cycle(phase, i2, 2);
            long j = Color.copy-wmQWz5c$default(ColorKt.Color(4287753450L), fade(t) * 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            float f = i2 == 0 ? 125.0f : -55.0f;
            long v1$iv$iv = Float.floatToRawIntBits(16.0f);
            long v2$iv$iv = Float.floatToRawIntBits(16.0f);
            long j2 = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            long v1$iv$iv2 = Float.floatToRawIntBits(224.0f);
            long v2$iv$iv2 = Float.floatToRawIntBits(224.0f);
            DrawScope.drawArc-yD3GUKo$default($this$water, j, f + (t * 38.0f), 28.0f, false, j2, Size.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, new Stroke(1.8f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
        }
        if (petals) {
            m1005petals9LQNqLg($this$water, phase, ColorKt.Color(4294087597L), false);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final Unit FrameThemeEffects$lambda$2$0(State $clock, Path $aperture, String $frame, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        float phase = ((Number) $clock.getValue()).floatValue();
        float unit = Size.getMinDimension-impl($this$Canvas.getSize-NH-jbRc()) / 256.0f;
        long pivot$iv = Offset.Companion.getZero-F1C5BW0();
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$Canvas.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            $this$withTransform_u24lambda_u240$iv$iv.getTransform().scale-0AR0LA0(unit, unit, pivot$iv);
            int clipOp$iv = ClipOp.Companion.getDifference-rtfAjoo();
            DrawContext $this$withTransform_u24lambda_u240$iv$iv2 = $this$Canvas.getDrawContext();
            long previousSize$iv$iv2 = $this$withTransform_u24lambda_u240$iv$iv2.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u240$iv$iv2.getCanvas().save();
            try {
                $this$withTransform_u24lambda_u240$iv$iv2.getTransform().clipPath-mtrdD-E($aperture, clipOp$iv);
                FrameArtworkPlacement placement = FrameArtworkPartsKt.frameArtworkPlacement($frame);
                float left$iv = placement.getDx();
                float top$iv = placement.getDy();
                $this$Canvas.getDrawContext().getTransform().translate(left$iv, top$iv);
                try {
                    float scaleX$iv = placement.getScale();
                    float scaleY$iv = placement.getScale();
                    long pivot$iv2 = Offset.Companion.getZero-F1C5BW0();
                    DrawContext $this$withTransform_u24lambda_u240$iv$iv3 = $this$Canvas.getDrawContext();
                    long previousSize$iv$iv3 = $this$withTransform_u24lambda_u240$iv$iv3.getSize-NH-jbRc();
                    $this$withTransform_u24lambda_u240$iv$iv3.getCanvas().save();
                    try {
                        $this$withTransform_u24lambda_u240$iv$iv3.getTransform().scale-0AR0LA0(scaleX$iv, scaleY$iv, pivot$iv2);
                        switch ($frame.hashCode()) {
                            case -2061876541:
                                if ($frame.equals("attack_on_titan")) {
                                    m1005petals9LQNqLg($this$Canvas, phase, ColorKt.Color(4292534995L), true);
                                }
                                break;
                            case -1673564821:
                                if ($frame.equals("archangel")) {
                                    DrawScope.drawArc-yD3GUKo$default($this$Canvas, Color.copy-wmQWz5c$default(ColorKt.Color(4294962609L), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), phase * 360.0f, 105.0f, false, Offset.constructor-impl((((long) Float.floatToRawIntBits(100.0f)) << 32) | (((long) Float.floatToRawIntBits((((float) Math.sin(phase * 6.2831855f)) * 2.0f) + 14.0f)) & 4294967295L)), Size.constructor-impl((((long) Float.floatToRawIntBits(56.0f)) << 32) | (((long) Float.floatToRawIntBits(15.0f)) & 4294967295L)), 0.0f, new Stroke(1.7f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                                    m1002glinta8Bkb0Q($this$Canvas, Offset.constructor-impl((((long) Float.floatToRawIntBits(128.0f)) << 32) | (((long) Float.floatToRawIntBits(32.0f)) & 4294967295L)), ColorKt.Color(4294965467L), 0.3f + (fade(phase) * 0.6f), 3.3f);
                                    m1005petals9LQNqLg($this$Canvas, phase, ColorKt.Color(4294964183L), true);
                                }
                                break;
                            case -1669147477:
                                if ($frame.equals("dragon_ball")) {
                                    for (int i = 0; i < 4; i++) {
                                        int i2 = i;
                                        float fCycle = cycle(phase, i2, 4);
                                        DrawScope.drawArc-yD3GUKo$default($this$Canvas, Color.copy-wmQWz5c$default(ColorKt.Color(4294955609L), fade(fCycle) * 0.32f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (i2 % 2 == 0 ? 135.0f : -45.0f) - (fCycle * 65.0f), 50.0f, false, Offset.constructor-impl((((long) Float.floatToRawIntBits(9.0f + (fCycle * 6.0f))) << 32) | (((long) Float.floatToRawIntBits(9.0f + (fCycle * 6.0f))) & 4294967295L)), Size.constructor-impl((((long) Float.floatToRawIntBits(238.0f - (fCycle * 12.0f))) << 32) | (((long) Float.floatToRawIntBits(238.0f - (fCycle * 12.0f))) & 4294967295L)), 0.0f, new Stroke(4.0f - (fCycle * 2.0f), 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                                    }
                                    m1004sparks9LQNqLg($this$Canvas, phase, ColorKt.Color(4294959229L), true);
                                    long jColor = ColorKt.Color(4290245631L);
                                    for (int i3 = 0; i3 < 2; i3++) {
                                        int i4 = i3;
                                        float fCycle2 = cycle(phase, i4, 2);
                                        float f = i4 == 0 ? 27.0f : 229.0f;
                                        float f2 = i4 == 0 ? 1.0f : -1.0f;
                                        float f3 = 71.0f + (fCycle2 * 80.0f);
                                        Path Path = Path_nonAndroidKt.Path();
                                        Path.moveTo(f, f3);
                                        Path.lineTo(f + (f2 * 8.0f), f3 + 12.0f);
                                        Path.lineTo(f - (f2 * 2.0f), f3 + 19.0f);
                                        Path.lineTo(f + (f2 * 7.0f), f3 + 36.0f);
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, Path, Color.copy-wmQWz5c$default(jColor, fade(fCycle2) * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(1.6f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                    }
                                }
                                break;
                            case -1386464949:
                                if ($frame.equals("bleach")) {
                                    m1012swordSlashmxwnekA($this$Canvas, phase, ColorKt.Color(4294951372L));
                                    m1007ribbonsOoHUuok($this$Canvas, phase, ColorKt.Color(4293278544L), ColorKt.Color(4294932357L), true);
                                }
                                break;
                            case -1378877151:
                                if ($frame.equals("kimetsu_no_yaiba")) {
                                    for (int i5 = 0; i5 < 2; i5++) {
                                        int i6 = i5;
                                        float fCycle3 = cycle(phase, i6, 2);
                                        DrawScope.drawArc-yD3GUKo$default($this$Canvas, Color.copy-wmQWz5c$default(ColorKt.Color(4287753450L), fade(fCycle3) * 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), i6 == 0 ? 125.0f + (fCycle3 * 38.0f) : (-55.0f) + (fCycle3 * 38.0f), 28.0f, false, Offset.constructor-impl((((long) Float.floatToRawIntBits(16.0f)) << 32) | (((long) Float.floatToRawIntBits(16.0f)) & 4294967295L)), Size.constructor-impl((((long) Float.floatToRawIntBits(224.0f)) << 32) | (((long) Float.floatToRawIntBits(224.0f)) & 4294967295L)), 0.0f, new Stroke(1.8f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                                    }
                                    if (1 != 0) {
                                        m1005petals9LQNqLg($this$Canvas, phase, ColorKt.Color(4294087597L), false);
                                    }
                                }
                                break;
                            case -1323778541:
                                if ($frame.equals("dragon")) {
                                    for (int i7 = 0; i7 < 4; i7++) {
                                        int i8 = i7;
                                        float fCycle4 = cycle(phase, i8, 4);
                                        float f4 = i8 % 2 == 0 ? 22.0f : 213.0f;
                                        float fSin = (93.0f + ((i8 / 2) * 77.0f)) - (((float) Math.sin((fCycle4 * 2.0f) * 3.1415927f)) * 5.0f);
                                        Path Path2 = Path_nonAndroidKt.Path();
                                        Path2.moveTo(f4, fSin + 5.0f);
                                        Path2.cubicTo(f4 - 8.0f, fSin - 4.0f, f4 + 5.0f, fSin - 13.0f, f4 + 12.0f, fSin - 5.0f);
                                        Path2.cubicTo(f4 + 20.0f, fSin - 13.0f, f4 + 28.0f, fSin + 2.0f, f4 + 18.0f, fSin + 5.0f);
                                        Path2.cubicTo(f4 + 9.0f, fSin + 9.0f, f4 + 5.0f, fSin + 1.0f, f4 + 12.0f, fSin);
                                        float fFade = 0.45f + (fade(fCycle4) * 0.5f);
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, Path2, Color.copy-wmQWz5c$default(ColorKt.Color(4294953040L), fFade * 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(7.0f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, Path2, Color.copy-wmQWz5c$default(ColorKt.Color(4294964942L), fFade, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(2.2f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                    }
                                    for (int i9 = 0; i9 < 3; i9++) {
                                        float fCycle5 = cycle(phase, i9, 3);
                                        long j = Offset.constructor-impl((((long) Float.floatToRawIntBits(39.0f - (fCycle5 * 24.0f))) << 32) | (((long) Float.floatToRawIntBits(81.0f + (((float) Math.sin(fCycle5 * 5.0f)) * 6.0f))) & 4294967295L));
                                        DrawScope.drawCircle-V9BoPsw$default($this$Canvas, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.Color(4293263331L), fade(fCycle5) * 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}), j, 7.0f + (fCycle5 * 5.0f), 0, 8, (Object) null), 7.0f + (fCycle5 * 5.0f), j, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                    }
                                    List listListOf = CollectionsKt.listOf(new Offset[]{Offset.box-impl(Offset.constructor-impl((((long) Float.floatToRawIntBits(128.0f)) << 32) | (((long) Float.floatToRawIntBits(199.0f)) & 4294967295L))), Offset.box-impl(Offset.constructor-impl((((long) Float.floatToRawIntBits(107.0f)) << 32) | (((long) Float.floatToRawIntBits(202.0f)) & 4294967295L))), Offset.box-impl(Offset.constructor-impl((((long) Float.floatToRawIntBits(150.0f)) << 32) | (((long) Float.floatToRawIntBits(202.0f)) & 4294967295L))), Offset.box-impl(Offset.constructor-impl((((long) Float.floatToRawIntBits(186.0f)) << 32) | (((long) Float.floatToRawIntBits(59.0f)) & 4294967295L))), Offset.box-impl(Offset.constructor-impl((((long) Float.floatToRawIntBits(208.0f)) << 32) | (((long) Float.floatToRawIntBits(118.0f)) & 4294967295L)))});
                                    int i10 = 0;
                                    for (Object obj : listListOf) {
                                        int i11 = i10;
                                        i10++;
                                        if (i11 < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        m1002glinta8Bkb0Q($this$Canvas, ((Offset) obj).unbox-impl(), ColorKt.Color(4290117603L), 0.35f + (fade(cycle(phase, i11, listListOf.size())) * 0.6f), i11 == 0 ? 5.0f : 3.2f);
                                    }
                                }
                                break;
                            case -1114806978:
                                if ($frame.equals("solo_leveling")) {
                                    m1011fire0YGnOg8($this$Canvas, phase, ColorKt.Color(4281355258L), ColorKt.Color(4289102335L));
                                    shadowWisps($this$Canvas, phase);
                                }
                                break;
                            case -1052666831:
                                if ($frame.equals("naruto")) {
                                    m1011fire0YGnOg8($this$Canvas, phase, ColorKt.Color(4294942245L), ColorKt.Color(4294961045L));
                                    m1004sparks9LQNqLg($this$Canvas, phase, ColorKt.Color(4294947660L), true);
                                }
                                break;
                            case -1014309610:
                                if ($frame.equals("tonikawa")) {
                                    m1005petals9LQNqLg($this$Canvas, phase, ColorKt.Color(4293565615L), false);
                                    m1004sparks9LQNqLg($this$Canvas, phase, ColorKt.Color(4294960305L), false);
                                }
                                break;
                            case -957461138:
                                if ($frame.equals("wistoria")) {
                                    m1012swordSlashmxwnekA($this$Canvas, phase, ColorKt.Color(4294959791L));
                                    m1002glinta8Bkb0Q($this$Canvas, Offset.constructor-impl((((long) Float.floatToRawIntBits(97.0f)) << 32) | (((long) Float.floatToRawIntBits(46.0f)) & 4294967295L)), ColorKt.Color(4294958748L), fade(phase) * 0.6f, 1.7f);
                                    m1002glinta8Bkb0Q($this$Canvas, Offset.constructor-impl((((long) Float.floatToRawIntBits(148.0f)) << 32) | (((long) Float.floatToRawIntBits(46.0f)) & 4294967295L)), ColorKt.Color(4294958748L), fade((phase + 0.5f) % 1.0f) * 0.6f, 1.7f);
                                    for (int i12 = 0; i12 < 4; i12++) {
                                        int i13 = i12;
                                        float fCycle6 = cycle(phase, i13, 4);
                                        long j2 = Offset.constructor-impl((((long) Float.floatToRawIntBits(219.0f + (((float) Math.sin((fCycle6 * 6.0f) + i13)) * 10.0f))) << 32) | (((long) Float.floatToRawIntBits(49.0f + (fCycle6 * 162.0f))) & 4294967295L));
                                        Path Path3 = Path_nonAndroidKt.Path();
                                        Path3.moveTo(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) j2) - 4.0f);
                                        Path3.lineTo(Float.intBitsToFloat((int) (j2 >> 32)) + 2.0f, Float.intBitsToFloat((int) j2));
                                        Path3.lineTo(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) j2) + 4.0f);
                                        Path3.lineTo(Float.intBitsToFloat((int) (j2 >> 32)) - 2.0f, Float.intBitsToFloat((int) j2));
                                        Path3.close();
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, Path3, Color.copy-wmQWz5c$default(ColorKt.Color(4290835199L), fade(fCycle6) * 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                                        m1002glinta8Bkb0Q($this$Canvas, j2, ColorKt.Color(4287815423L), fade(fCycle6) * 0.55f, 1.2f);
                                    }
                                }
                                break;
                            case -909729689:
                                if ($frame.equals("sakura")) {
                                    m1005petals9LQNqLg($this$Canvas, phase, ColorKt.Color(4294945998L), false);
                                }
                                break;
                            case -848643380:
                                if ($frame.equals("sailor_moon")) {
                                    moonlight($this$Canvas, phase);
                                }
                                break;
                            case -595742321:
                                if ($frame.equals("phoenix")) {
                                    m1011fire0YGnOg8($this$Canvas, phase, ColorKt.Color(4294929442L), ColorKt.Color(4294956401L));
                                    m1004sparks9LQNqLg($this$Canvas, phase, ColorKt.Color(4294939462L), true);
                                }
                                break;
                            case -580880877:
                                if ($frame.equals("eminence_in_shadow")) {
                                    m1007ribbonsOoHUuok($this$Canvas, phase, ColorKt.Color(4288302591L), ColorKt.Color(4292317695L), false);
                                    float f5 = phase * 360.0f;
                                    long j3 = Offset.constructor-impl((((long) Float.floatToRawIntBits(128.0f)) << 32) | (((long) Float.floatToRawIntBits(23.0f)) & 4294967295L));
                                    DrawContext drawContext = $this$Canvas.getDrawContext();
                                    long j4 = drawContext.getSize-NH-jbRc();
                                    drawContext.getCanvas().save();
                                    try {
                                        drawContext.getTransform().rotate-Uv8p0NA(f5, j3);
                                        DrawScope.drawCircle-VaOC9Bg$default($this$Canvas, Color.copy-wmQWz5c$default(ColorKt.Color(4292260351L), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 16.0f, Offset.constructor-impl((((long) Float.floatToRawIntBits(128.0f)) << 32) | (((long) Float.floatToRawIntBits(23.0f)) & 4294967295L)), 0.0f, new Stroke(0.7f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 104, (Object) null);
                                        for (int i14 = 0; i14 < 3; i14++) {
                                            float f6 = (float) (((double) (i14 / 3.0f)) * 3.141592653589793d * 2.0d);
                                            m1002glinta8Bkb0Q($this$Canvas, Offset.constructor-impl((((long) Float.floatToRawIntBits(128.0f + (((float) Math.cos(f6)) * 16.0f))) << 32) | (((long) Float.floatToRawIntBits(23.0f + (((float) Math.sin(f6)) * 16.0f))) & 4294967295L)), ColorKt.Color(4293314559L), 0.75f, 2.0f);
                                        }
                                        drawContext.getCanvas().restore();
                                        drawContext.setSize-uvyYCjk(j4);
                                    } catch (Throwable th) {
                                        drawContext.getCanvas().restore();
                                        drawContext.setSize-uvyYCjk(j4);
                                        throw th;
                                    }
                                }
                                break;
                            case -360196675:
                                if ($frame.equals("mushoku_tensei")) {
                                    m1009runesmxwnekA($this$Canvas, phase, ColorKt.Color(4285585407L));
                                    long v1$iv$iv = Float.floatToRawIntBits(53.0f);
                                    long v2$iv$iv = Float.floatToRawIntBits(55.0f);
                                    m1002glinta8Bkb0Q($this$Canvas, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), ColorKt.Color(4285585407L), 0.3f + (fade(phase) * 0.5f), 5.0f);
                                    long v1$iv$iv2 = Float.floatToRawIntBits(195.0f);
                                    long v2$iv$iv2 = Float.floatToRawIntBits(181.0f);
                                    m1002glinta8Bkb0Q($this$Canvas, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), ColorKt.Color(4294945859L), fade(phase) * 0.6f, 4.0f);
                                }
                                break;
                            case -307518704:
                                if ($frame.equals("shield_hero")) {
                                    m1009runesmxwnekA($this$Canvas, phase, ColorKt.Color(4288479161L));
                                    long j5 = Offset.constructor-impl((((long) Float.floatToRawIntBits(128.0f)) << 32) | (((long) Float.floatToRawIntBits(41.0f)) & 4294967295L));
                                    float fFade2 = 0.4f + (fade(phase) * 0.5f);
                                    DrawScope.drawCircle-V9BoPsw$default($this$Canvas, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.Color(4286185367L), fFade2 * 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}), j5, 17.0f, 0, 8, (Object) null), 17.0f, j5, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                    DrawScope.drawArc-yD3GUKo$default($this$Canvas, Color.copy-wmQWz5c$default(ColorKt.Color(4290379729L), fFade2, 0.0f, 0.0f, 0.0f, 14, (Object) null), phase * 360.0f, 100.0f, false, Offset.minus-MK-Hz9U(j5, Offset.constructor-impl((((long) Float.floatToRawIntBits(11.0f)) << 32) | (((long) Float.floatToRawIntBits(11.0f)) & 4294967295L))), Size.constructor-impl((((long) Float.floatToRawIntBits(22.0f)) << 32) | (((long) Float.floatToRawIntBits(22.0f)) & 4294967295L)), 0.0f, new Stroke(1.8f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                                    m1002glinta8Bkb0Q($this$Canvas, j5, ColorKt.Color(4293197798L), fFade2, 3.8f);
                                    m1002glinta8Bkb0Q($this$Canvas, Offset.constructor-impl((((long) Float.floatToRawIntBits(128.0f)) << 32) | (((long) Float.floatToRawIntBits(214.0f)) & 4294967295L)), ColorKt.Color(4294956426L), 0.3f + (fade((phase + 0.5f) % 1.0f) * 0.6f), 4.0f);
                                }
                                break;
                            case 3178541:
                                if ($frame.equals("gojo")) {
                                    for (int i15 = 0; i15 < 2; i15++) {
                                        int i16 = i15;
                                        float fCycle7 = cycle(phase, i16, 2);
                                        long j6 = Offset.constructor-impl((((long) Float.floatToRawIntBits(i16 == 0 ? 54.0f : 198.0f)) << 32) | (((long) Float.floatToRawIntBits(95.0f)) & 4294967295L));
                                        long jColor2 = ColorKt.Color(i16 == 0 ? 4285052927L : 4294930823L);
                                        float fFade3 = 0.4f + (fade(fCycle7) * 0.5f);
                                        DrawScope.drawCircle-V9BoPsw$default($this$Canvas, Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(jColor2, fFade3 * 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}), j6, 25.0f, 0, 8, (Object) null), 25.0f, j6, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                        DrawScope.drawArc-yD3GUKo$default($this$Canvas, Color.copy-wmQWz5c$default(jColor2, fFade3, 0.0f, 0.0f, 0.0f, 14, (Object) null), fCycle7 * 360.0f, 115.0f, false, Offset.minus-MK-Hz9U(j6, Offset.constructor-impl((((long) Float.floatToRawIntBits(23.0f)) << 32) | (((long) Float.floatToRawIntBits(23.0f)) & 4294967295L))), Size.constructor-impl((((long) Float.floatToRawIntBits(46.0f)) << 32) | (((long) Float.floatToRawIntBits(46.0f)) & 4294967295L)), 0.0f, new Stroke(2.3f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                                        DrawScope.drawArc-yD3GUKo$default($this$Canvas, Color.copy-wmQWz5c$default(ColorKt.Color(4294242303L), fFade3 * 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), ((-fCycle7) * 360.0f) + 120.0f, 50.0f, false, Offset.minus-MK-Hz9U(j6, Offset.constructor-impl((((long) Float.floatToRawIntBits(18.0f)) << 32) | (((long) Float.floatToRawIntBits(18.0f)) & 4294967295L))), Size.constructor-impl((((long) Float.floatToRawIntBits(36.0f)) << 32) | (((long) Float.floatToRawIntBits(36.0f)) & 4294967295L)), 0.0f, new Stroke(1.2f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
                                        m1002glinta8Bkb0Q($this$Canvas, Offset.plus-MK-Hz9U(j6, Offset.constructor-impl((((long) Float.floatToRawIntBits(-8.0f)) << 32) | (((long) Float.floatToRawIntBits(-8.0f)) & 4294967295L))), jColor2, fFade3, 3.8f);
                                    }
                                    m1002glinta8Bkb0Q($this$Canvas, Offset.constructor-impl((((long) Float.floatToRawIntBits(128.0f)) << 32) | (((long) Float.floatToRawIntBits(219.0f)) & 4294967295L)), ColorKt.Color(4291539711L), 0.3f + (fade(phase) * 0.6f), 4.0f);
                                }
                                break;
                            case 109526728:
                                if ($frame.equals("slime")) {
                                    for (int i17 = 0; i17 < 2; i17++) {
                                        int i18 = i17;
                                        float fSin2 = ((float) Math.sin(((float) (((double) (phase * 2.0f)) * 3.141592653589793d)) + (i18 * 3.1415927f))) * 6.0f;
                                        Path Path4 = Path_nonAndroidKt.Path();
                                        Path4.moveTo(slimeWater$lambda$0$x(i18, 46.0f), 70.0f);
                                        Path4.cubicTo(slimeWater$lambda$0$x(i18, 15.0f), fSin2 + 88.0f, slimeWater$lambda$0$x(i18, 49.0f), 113.0f - fSin2, slimeWater$lambda$0$x(i18, 29.0f), 137.0f);
                                        Path4.cubicTo(slimeWater$lambda$0$x(i18, 10.0f), fSin2 + 158.0f, slimeWater$lambda$0$x(i18, 51.0f), 184.0f - fSin2, slimeWater$lambda$0$x(i18, 37.0f), 204.0f);
                                        Path4.quadraticTo(slimeWater$lambda$0$x(i18, 35.0f), 218.0f, slimeWater$lambda$0$x(i18, 64.0f), 226.0f);
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, Path4, Color.copy-wmQWz5c$default(ColorKt.Color(4280917503L), 0.28f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(8.0f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, Path4, Color.copy-wmQWz5c$default(ColorKt.Color(4288081151L), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(2.4f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                        float fCycle8 = cycle(phase, i18, 2);
                                        m1002glinta8Bkb0Q($this$Canvas, Offset.constructor-impl((((long) Float.floatToRawIntBits(slimeWater$lambda$0$x(i18, 32.0f + (((float) Math.sin(fCycle8 * 6.0f)) * 6.0f)))) << 32) | (((long) Float.floatToRawIntBits(80.0f + (fCycle8 * 132.0f))) & 4294967295L)), ColorKt.Color(4293262591L), 0.45f + (fade(fCycle8) * 0.5f), 3.8f);
                                    }
                                    for (int i19 = 0; i19 < 10; i19++) {
                                        int i20 = i19;
                                        float fCycle9 = cycle(phase, i20, 10);
                                        long j7 = Offset.constructor-impl((((long) Float.floatToRawIntBits((i20 % 2 == 0 ? 22.0f + ((i20 % 3) * 7.0f) : 234.0f - ((i20 % 3) * 7.0f)) + (((float) Math.sin((fCycle9 * 6.0f) + i20)) * 5.0f))) << 32) | (((long) Float.floatToRawIntBits(228.0f - (fCycle9 * 166.0f))) & 4294967295L));
                                        float f7 = 2.8f + ((i20 % 3) * 1.2f);
                                        float fFade4 = fade(fCycle9) * 0.9f;
                                        DrawScope.drawCircle-VaOC9Bg$default($this$Canvas, Color.copy-wmQWz5c$default(ColorKt.Color(4283811839L), fFade4 * 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null), f7 + 2.0f, j7, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                        DrawScope.drawCircle-VaOC9Bg$default($this$Canvas, Color.copy-wmQWz5c$default(ColorKt.Color(4290180863L), fFade4, 0.0f, 0.0f, 0.0f, 14, (Object) null), f7, j7, 0.0f, new Stroke(1.3f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 104, (Object) null);
                                        DrawScope.drawCircle-VaOC9Bg$default($this$Canvas, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), fFade4, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.9f, Offset.plus-MK-Hz9U(j7, Offset.constructor-impl((((long) Float.floatToRawIntBits((-f7) * 0.3f)) << 32) | (((long) Float.floatToRawIntBits((-f7) * 0.4f)) & 4294967295L))), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                                    }
                                    m1002glinta8Bkb0Q($this$Canvas, Offset.constructor-impl((((long) Float.floatToRawIntBits(128.0f)) << 32) | (((long) Float.floatToRawIntBits(232.0f)) & 4294967295L)), ColorKt.Color(4289983999L), 0.35f + (fade(phase) * 0.6f), 4.0f);
                                    m1002glinta8Bkb0Q($this$Canvas, Offset.constructor-impl((((long) Float.floatToRawIntBits(195.0f)) << 32) | (((long) Float.floatToRawIntBits(96.0f)) & 4294967295L)), ColorKt.Color(4292934399L), 0.3f + (fade((phase + 0.5f) % 1.0f) * 0.65f), 4.0f);
                                }
                                break;
                            case 1684745469:
                                if ($frame.equals("black_clover")) {
                                    for (int i21 = 0; i21 < 4; i21++) {
                                        int i22 = i21;
                                        float fCycle10 = cycle(phase, i22, 4);
                                        boolean z = i22 % 2 == 0;
                                        boolean z2 = z;
                                        float f8 = z ? 24.0f : 232.0f;
                                        float f9 = z2 ? 1.0f : -1.0f;
                                        float f10 = 190.0f - (fCycle10 * 125.0f);
                                        Path Path5 = Path_nonAndroidKt.Path();
                                        Path5.moveTo(f8, f10 + 27.0f);
                                        Path5.cubicTo(f8 - (f9 * 9.0f), f10 + 14.0f, f8 + (f9 * 16.0f), f10 + 8.0f, f8 + (f9 * 2.0f), f10 - 6.0f);
                                        Path5.lineTo(f8 + (f9 * 10.0f), f10 - 19.0f);
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, Path5, Color.copy-wmQWz5c$default(ColorKt.Color(4281600021L), fade(fCycle10) * 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(5.0f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, Path5, Color.copy-wmQWz5c$default(ColorKt.Color(4294911045L), fade(fCycle10) * 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(1.4f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                    }
                                    m1012swordSlashmxwnekA($this$Canvas, phase, ColorKt.Color(4293865550L));
                                }
                                break;
                            case 1941616597:
                                if ($frame.equals("one_piece")) {
                                    float fSin3 = (float) Math.sin(phase * 6.2831855f);
                                    for (int i23 = 0; i23 < 2; i23++) {
                                        int i24 = i23;
                                        float f11 = i24 == 0 ? fSin3 * 5.0f : (-fSin3) * 5.0f;
                                        Path Path6 = Path_nonAndroidKt.Path();
                                        Path6.moveTo(pirateSea$lambda$0$x(i24, 30.0f), f11 + 143.0f);
                                        Path6.cubicTo(pirateSea$lambda$0$x(i24, 8.0f), f11 + 159.0f, pirateSea$lambda$0$x(i24, 46.0f), 173.0f - f11, pirateSea$lambda$0$x(i24, 27.0f), 187.0f);
                                        Path6.cubicTo(pirateSea$lambda$0$x(i24, 14.0f), f11 + 197.0f, pirateSea$lambda$0$x(i24, 41.0f), 216.0f - f11, pirateSea$lambda$0$x(i24, 59.0f), 218.0f);
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, Path6, Color.copy-wmQWz5c$default(ColorKt.Color(4284995557L), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(3.0f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                        Path Path7 = Path_nonAndroidKt.Path();
                                        Path7.moveTo(pirateSea$lambda$0$x(i24, 29.0f), f11 + 179.0f);
                                        Path7.cubicTo(pirateSea$lambda$0$x(i24, 45.0f), f11 + 170.0f, pirateSea$lambda$0$x(i24, 44.0f), f11 + 153.0f, pirateSea$lambda$0$x(i24, 30.0f), f11 + 157.0f);
                                        Path7.cubicTo(pirateSea$lambda$0$x(i24, 21.0f), f11 + 160.0f, pirateSea$lambda$0$x(i24, 30.0f), f11 + 170.0f, pirateSea$lambda$0$x(i24, 34.0f), f11 + 165.0f);
                                        DrawScope.drawPath-LG529CI$default($this$Canvas, Path7, Color.copy-wmQWz5c$default(ColorKt.Color(4293000191L), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(1.7f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                                    }
                                    m1002glinta8Bkb0Q($this$Canvas, Offset.constructor-impl((((long) Float.floatToRawIntBits(128.0f)) << 32) | (((long) Float.floatToRawIntBits(205.0f)) & 4294967295L)), ColorKt.Color(4294958981L), fade(phase) * 0.8f, 2.4f);
                                    for (int i25 = 0; i25 < 6; i25++) {
                                        int i26 = i25;
                                        float fCycle11 = cycle(phase, i26, 6);
                                        DrawScope.drawCircle-VaOC9Bg$default($this$Canvas, Color.copy-wmQWz5c$default(ColorKt.Color(4287425007L), fade(fCycle11) * 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 2.0f + (i26 % 3), Offset.constructor-impl((((long) Float.floatToRawIntBits((i26 % 2 == 0 ? 29.0f + ((i26 % 3) * 5.0f) : 227.0f - ((i26 % 3) * 5.0f)) + (((float) Math.sin((fCycle11 * 6.0f) + i26)) * 4.0f))) << 32) | (((long) Float.floatToRawIntBits(211.0f - (fCycle11 * 133.0f))) & 4294967295L)), 0.0f, new Stroke(0.8f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 104, (Object) null);
                                    }
                                }
                                break;
                        }
                        $this$withTransform_u24lambda_u240$iv$iv3.getCanvas().restore();
                        $this$withTransform_u24lambda_u240$iv$iv3.setSize-uvyYCjk(previousSize$iv$iv3);
                        $this$Canvas.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                        $this$withTransform_u24lambda_u240$iv$iv2.getCanvas().restore();
                        $this$withTransform_u24lambda_u240$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv2);
                        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                        $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        $this$withTransform_u24lambda_u240$iv$iv3.getCanvas().restore();
                        $this$withTransform_u24lambda_u240$iv$iv3.setSize-uvyYCjk(previousSize$iv$iv3);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    $this$Canvas.getDrawContext().getTransform().translate(-left$iv, -top$iv);
                    throw th3;
                }
            } catch (Throwable th4) {
                $this$withTransform_u24lambda_u240$iv$iv2.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv2);
                throw th4;
            }
        } catch (Throwable th5) {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            throw th5;
        }
    }

    private static /* synthetic */ void water$default$23894fec(DrawScope drawScope, float f, boolean z, int i) {
        for (int i2 = 0; i2 < 2; i2++) {
            int i3 = i2;
            float fCycle = cycle(f, i3, 2);
            DrawScope.drawArc-yD3GUKo$default(drawScope, Color.copy-wmQWz5c$default(ColorKt.Color(4287753450L), fade(fCycle) * 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (i3 == 0 ? 125.0f : -55.0f) + (fCycle * 38.0f), 28.0f, false, Offset.constructor-impl((((long) Float.floatToRawIntBits(16.0f)) << 32) | (((long) Float.floatToRawIntBits(16.0f)) & 4294967295L)), Size.constructor-impl((((long) Float.floatToRawIntBits(224.0f)) << 32) | (((long) Float.floatToRawIntBits(224.0f)) & 4294967295L)), 0.0f, new Stroke(1.8f, 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
        }
        if (1 != 0) {
            m1005petals9LQNqLg(drawScope, f, ColorKt.Color(4294087597L), false);
        }
    }
}
