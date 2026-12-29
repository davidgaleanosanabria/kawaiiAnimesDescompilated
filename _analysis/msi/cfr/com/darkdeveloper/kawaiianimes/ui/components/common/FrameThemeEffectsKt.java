/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.foundation.CanvasKt
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.geometry.Offset
 *  androidx.compose.ui.geometry.Rect
 *  androidx.compose.ui.geometry.Size
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.ClipOp
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Path
 *  androidx.compose.ui.graphics.Path_nonAndroidKt
 *  androidx.compose.ui.graphics.drawscope.DrawContext
 *  androidx.compose.ui.graphics.drawscope.DrawScope
 *  androidx.compose.ui.graphics.drawscope.DrawStyle
 *  androidx.compose.ui.graphics.drawscope.DrawTransform
 *  androidx.compose.ui.graphics.drawscope.Stroke
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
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
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Path_nonAndroidKt;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Stroke;
import com.darkdeveloper.kawaiianimes.ui.components.common.FrameArtworkPartsKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImageKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b*\u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0001b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u00a2\u0006\u0002\u0010\u000b\u001a5\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\nH\u0002\u00a2\u0006\u0004\b\u0018\u0010\u0019\u001a\u001d\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH\u0002\u00a2\u0006\u0002\u0010\u001c\u001a \u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002\u001a\u0010\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\nH\u0002\u001a+\u0010$\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\b&\u0010'\u001a-\u0010(\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010)\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\b*\u0010'\u001a\u0014\u0010+\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a5\u0010,\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u00152\b\b\u0002\u0010/\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\b0\u00101\u001a#\u00102\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\b3\u00104\u001a\u0014\u00105\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u00106\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u00107\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a#\u00108\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\b9\u00104\u001a\u0014\u0010:\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u0010;\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u001e\u0010<\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\b\b\u0002\u0010(\u001a\u00020\u0005H\u0002\u001a\u0014\u0010=\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a+\u0010%\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\b?\u0010@\u001a\u0014\u0010A\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u0010B\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a%\u0010C\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\bD\u00104\u001a\u0014\u0010E\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u0010F\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u0010G\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u0010H\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u001a\u0014\u0010I\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\nH\u0002\u00a8\u0006J"}, d2={"FrameThemeEffects", "", "frame", "", "animated", "", "modifier", "Landroidx/compose/ui/Modifier;", "sharedClock", "Landroidx/compose/runtime/State;", "", "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "glint", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "point", "Landroidx/compose/ui/geometry/Offset;", "color", "Landroidx/compose/ui/graphics/Color;", "alpha", "radius", "glint-a8Bkb0Q", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJFF)V", "polar", "angle", "(FF)J", "cycle", "phase", "index", "", "count", "fade", "t", "sparks", "fire", "sparks-9LQNqLg", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJZ)V", "petals", "feather", "petals-9LQNqLg", "wandAndSword", "ribbons", "first", "second", "slash", "ribbons-OoHUuok", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJJZ)V", "runes", "runes-mxwnekA", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJ)V", "dragonJade", "slimeWater", "moonlight", "lightning", "lightning-mxwnekA", "pirateSea", "bubbles", "water", "shieldEnergy", "core", "fire-0YGnOg8", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJJ)V", "aura", "antiMagic", "swordSlash", "swordSlash-mxwnekA", "shadowWisps", "magicSeal", "halo", "dragonBreath", "gojoEnergy", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nFrameThemeEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameThemeEffects.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/FrameThemeEffectsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,431:1\n1047#2,3:432\n1050#2,3:436\n1047#2,6:439\n1#3:435\n65#4:445\n69#4:448\n65#4:450\n69#4:453\n65#4:455\n69#4:457\n65#4:459\n69#4:462\n65#4:464\n69#4:466\n65#4:468\n69#4:471\n65#4:473\n69#4:475\n65#4:485\n69#4:488\n65#4:490\n69#4:493\n65#4:495\n69#4:497\n65#4:513\n69#4:516\n65#4:518\n69#4:521\n65#4:523\n69#4:525\n65#4:527\n69#4:529\n65#4:531\n69#4:534\n65#4:536\n69#4:538\n65#4:540\n69#4:542\n65#4:544\n69#4:547\n65#4:553\n69#4:555\n65#4:576\n69#4:579\n65#4:581\n69#4:584\n65#4:586\n69#4:588\n65#4:594\n69#4:597\n60#5:446\n70#5:449\n60#5:451\n70#5:454\n60#5:456\n70#5:458\n60#5:460\n70#5:463\n60#5:465\n70#5:467\n60#5:469\n70#5:472\n60#5:474\n70#5:476\n53#5,3:478\n53#5,3:482\n60#5:486\n70#5:489\n60#5:491\n70#5:494\n60#5:496\n70#5:498\n53#5,3:500\n60#5:514\n70#5:517\n60#5:519\n70#5:522\n60#5:524\n70#5:526\n60#5:528\n70#5:530\n60#5:532\n70#5:535\n60#5:537\n70#5:539\n60#5:541\n70#5:543\n60#5:545\n70#5:548\n53#5,3:550\n60#5:554\n70#5:556\n53#5,3:557\n53#5,3:565\n53#5,3:569\n53#5,3:573\n60#5:577\n70#5:580\n60#5:582\n70#5:585\n60#5:587\n70#5:589\n53#5,3:591\n60#5:595\n70#5:598\n53#5,3:600\n53#5,3:604\n53#5,3:611\n53#5,3:615\n53#5,3:619\n53#5,3:623\n53#5,3:627\n53#5,3:631\n53#5,3:636\n53#5,3:640\n53#5,3:644\n53#5,3:648\n53#5,3:652\n53#5,3:656\n53#5,3:661\n53#5,3:665\n53#5,3:670\n53#5,3:674\n53#5,3:679\n53#5,3:684\n53#5,3:689\n53#5,3:703\n53#5,3:707\n53#5,3:715\n53#5,3:720\n53#5,3:724\n53#5,3:728\n53#5,3:732\n53#5,3:737\n53#5,3:742\n53#5,3:746\n53#5,3:783\n23#6:447\n23#6:452\n23#6:461\n23#6:470\n23#6:487\n23#6:492\n23#6:515\n23#6:520\n23#6:533\n23#6:546\n23#6:578\n23#6:583\n23#6:596\n30#7:477\n30#7:481\n30#7:499\n30#7:549\n30#7:564\n30#7:568\n30#7:572\n30#7:590\n30#7:599\n30#7:603\n30#7:610\n30#7:614\n30#7:618\n30#7:622\n30#7:626\n30#7:630\n30#7:635\n30#7:639\n30#7:643\n30#7:647\n30#7:651\n30#7:655\n30#7:660\n30#7:664\n30#7:669\n30#7:673\n30#7:678\n30#7:683\n30#7:688\n30#7:702\n30#7:706\n30#7:714\n30#7:719\n30#7:723\n30#7:727\n30#7:731\n30#7:736\n30#7:741\n30#7:745\n30#7:782\n145#8:503\n260#8,9:504\n270#8,4:560\n145#8:692\n260#8,9:693\n270#8,4:710\n179#8:749\n260#8,9:750\n235#8:759\n260#8,9:760\n124#8,3:769\n179#8:772\n260#8,9:773\n270#8,4:786\n128#8,3:790\n270#8,4:793\n270#8,4:797\n2208#9,3:607\n33#10:634\n33#10:659\n33#10:668\n33#10:677\n33#10:682\n33#10:687\n33#10:718\n33#10:735\n33#10:740\n*S KotlinDebug\n*F\n+ 1 FrameThemeEffects.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/FrameThemeEffectsKt\n*L\n31#1:432,3\n31#1:436,3\n32#1:439,6\n72#1:445\n72#1:448\n73#1:450\n73#1:453\n73#1:455\n73#1:457\n74#1:459\n74#1:462\n74#1:464\n74#1:466\n75#1:468\n75#1:471\n75#1:473\n75#1:475\n93#1:485\n93#1:488\n94#1:490\n94#1:493\n94#1:495\n94#1:497\n111#1:513\n111#1:516\n112#1:518\n112#1:521\n112#1:523\n112#1:525\n112#1:527\n112#1:529\n113#1:531\n113#1:534\n113#1:536\n113#1:538\n113#1:540\n113#1:542\n116#1:544\n116#1:547\n116#1:553\n116#1:555\n129#1:576\n129#1:579\n130#1:581\n130#1:584\n130#1:586\n130#1:588\n158#1:594\n158#1:597\n72#1:446\n72#1:449\n73#1:451\n73#1:454\n73#1:456\n73#1:458\n74#1:460\n74#1:463\n74#1:465\n74#1:467\n75#1:469\n75#1:472\n75#1:474\n75#1:476\n80#1:478,3\n88#1:482,3\n93#1:486\n93#1:489\n94#1:491\n94#1:494\n94#1:496\n94#1:498\n106#1:500,3\n111#1:514\n111#1:517\n112#1:519\n112#1:522\n112#1:524\n112#1:526\n112#1:528\n112#1:530\n113#1:532\n113#1:535\n113#1:537\n113#1:539\n113#1:541\n113#1:543\n116#1:545\n116#1:548\n116#1:550,3\n116#1:554\n116#1:556\n116#1:557,3\n123#1:565,3\n124#1:569,3\n127#1:573,3\n129#1:577\n129#1:580\n130#1:582\n130#1:585\n130#1:587\n130#1:589\n150#1:591,3\n158#1:595\n158#1:598\n181#1:600,3\n182#1:604,3\n203#1:611,3\n209#1:615,3\n214#1:619,3\n216#1:623,3\n217#1:627,3\n229#1:631,3\n233#1:636,3\n234#1:640,3\n237#1:644,3\n274#1:648,3\n281#1:652,3\n290#1:656,3\n298#1:661,3\n303#1:665,3\n305#1:670,3\n341#1:674,3\n368#1:679,3\n370#1:684,3\n389#1:689,3\n390#1:703,3\n393#1:707,3\n401#1:715,3\n402#1:720,3\n408#1:724,3\n418#1:728,3\n424#1:732,3\n426#1:737,3\n427#1:742,3\n429#1:746,3\n50#1:783,3\n72#1:447\n73#1:452\n74#1:461\n75#1:470\n93#1:487\n94#1:492\n111#1:515\n112#1:520\n113#1:533\n116#1:546\n129#1:578\n130#1:583\n158#1:596\n80#1:477\n88#1:481\n106#1:499\n116#1:549\n123#1:564\n124#1:568\n127#1:572\n150#1:590\n181#1:599\n182#1:603\n203#1:610\n209#1:614\n214#1:618\n216#1:622\n217#1:626\n229#1:630\n233#1:635\n234#1:639\n237#1:643\n274#1:647\n281#1:651\n290#1:655\n298#1:660\n303#1:664\n305#1:669\n341#1:673\n368#1:678\n370#1:683\n389#1:688\n390#1:702\n393#1:706\n401#1:714\n402#1:719\n408#1:723\n418#1:727\n424#1:731\n426#1:736\n427#1:741\n429#1:745\n50#1:782\n108#1:503\n108#1:504,9\n108#1:560,4\n389#1:692\n389#1:693,9\n389#1:710,4\n35#1:749\n35#1:750,9\n36#1:759\n36#1:760,9\n38#1:769,3\n39#1:772\n39#1:773,9\n39#1:786,4\n38#1:790,3\n36#1:793,4\n35#1:797,4\n183#1:607,3\n229#1:634\n290#1:659\n303#1:668\n341#1:677\n368#1:682\n370#1:687\n401#1:718\n424#1:735\n426#1:740\n*E\n"})
public final class FrameThemeEffectsKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=145308598, startOffset=1100, endOffset=3915)
    public static final void FrameThemeEffects(String frame, boolean animated, Modifier modifier, State<Float> sharedClock, Composer $composer, int $changed, int n) {
        int $dirty;
        block23: {
            int n2;
            int n3;
            block22: {
                block21: {
                    Intrinsics.checkNotNullParameter((Object)frame, (String)"frame");
                    Intrinsics.checkNotNullParameter((Object)modifier, (String)"modifier");
                    $composer = $composer.startRestartGroup(145308598);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed((Object)frame) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(animated) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed((Object)modifier) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block21;
                    n3 = $dirty;
                    n2 = 3072;
                    break block22;
                }
                if (($changed & 0xC00) != 0) break block23;
                n3 = $dirty;
                n2 = $composer.changed(sharedClock) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            Object object;
            Object object2;
            Path value$iv;
            Path path;
            if ((n & 8) != 0) {
                sharedClock = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)145308598, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.components.common.FrameThemeEffects (FrameThemeEffects.kt:27)");
            }
            if (!animated) {
                ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
                if (scopeUpdateScope != null) {
                    scopeUpdateScope.updateScope((arg_0, arg_1) -> FrameThemeEffectsKt.FrameThemeEffects$lambda$0(frame, animated, modifier, sharedClock, $changed, n, arg_0, arg_1));
                    return;
                }
                return;
            }
            Path path2 = sharedClock;
            if (path2 == null) {
                $composer.startReplaceGroup(-2092352593);
                path2 = PremiumProfileImageKt.rememberAppearancePhase(true, FrameArtworkPartsKt.frameMotionDuration(frame), $composer, 6);
                $composer.endReplaceGroup();
                path = path2;
            } else {
                $composer.startReplaceGroup(-2092353058);
                $composer.endReplaceGroup();
                path = path2;
            }
            Path clock = path;
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Path path3 = path2 = Path_nonAndroidKt.Path();
                Path.addOval$default((Path)path2, (Rect)new Rect(48.0f, 48.0f, 208.0f, 208.0f), null, (int)2, null);
                value$iv = path2;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            Path aperture = value$iv = (Path)object2;
            Modifier modifier2 = modifier;
            $this$cache$iv = $composer;
            boolean invalid$iv = $composer.changed((Object)clock) | $composer.changedInstance((Object)aperture) | ($dirty & 0xE) == 4;
            it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Modifier modifier3;
                modifier2 = modifier3 = modifier2;
                value$iv = arg_0 -> FrameThemeEffectsKt.FrameThemeEffects$lambda$2$0((State)clock, aperture, frame, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            path2 = (Function1)object;
            CanvasKt.Canvas((Modifier)modifier2, (Function1)path2, (Composer)$composer, (int)(0xE & $dirty >> 6));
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
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> FrameThemeEffectsKt.FrameThemeEffects$lambda$3(string2, (boolean)var1_1, (Modifier)var2_2, (State)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void glint-a8Bkb0Q(DrawScope $this$glint_u2da8Bkb0Q, long point, long color, float alpha, float radius) {
        void var3_2;
        DrawScope drawScope;
        void var1_1;
        long l;
        Path path = new Color[2];
        Path path2 = path;
        path[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)color, (float)(alpha * 0.4f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
        path2[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        DrawScope.drawCircle-V9BoPsw$default((DrawScope)$this$glint_u2da8Bkb0Q, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])path2), (long)point, (float)(radius * 3.0f), (int)0, (int)8, null), (float)(radius * 3.0f), (long)point, (float)0.0f, null, null, (int)0, (int)120, null);
        Path $this$glint_a8Bkb0Q_u24lambda_u240 = path2 = Path_nonAndroidKt.Path();
        long l2 = l = point;
        int n = (int)(l >> 32);
        int n2 = n;
        l2 = l = point;
        n2 = (int)l;
        path2.moveTo(Float.intBitsToFloat(n), Float.intBitsToFloat(n2) - radius);
        l2 = l = point;
        int n3 = (int)(l >> 32);
        n2 = n3;
        l2 = l = point;
        n2 = (int)l;
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat(n3) + radius * 0.3f, Float.intBitsToFloat(n2) - radius * 0.3f);
        l2 = l = point;
        int n4 = (int)(l >> 32);
        n2 = n4;
        l2 = l = point;
        n2 = (int)l;
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat(n4) + radius, Float.intBitsToFloat(n2));
        l2 = l = point;
        int n5 = (int)(l >> 32);
        n2 = n5;
        l2 = l = point;
        n2 = (int)l;
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat(n5) + radius * 0.3f, Float.intBitsToFloat(n2) + radius * 0.3f);
        l2 = l = point;
        int n6 = (int)(l >> 32);
        n2 = n6;
        l2 = l = point;
        n2 = (int)l;
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat(n6), Float.intBitsToFloat(n2) + radius);
        l2 = l = point;
        int n7 = (int)(l >> 32);
        n2 = n7;
        l2 = l = point;
        n2 = (int)l;
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat(n7) - radius * 0.3f, Float.intBitsToFloat(n2) + radius * 0.3f);
        l2 = l = point;
        int n8 = (int)(l >> 32);
        n2 = n8;
        l2 = l = point;
        n2 = (int)l;
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat(n8) - radius, Float.intBitsToFloat(n2));
        l2 = l = point;
        int n9 = (int)(l >> 32);
        n2 = n9;
        l2 = l = var1_1;
        n2 = (int)l;
        $this$glint_a8Bkb0Q_u24lambda_u240.lineTo(Float.intBitsToFloat(n9) - radius * 0.3f, Float.intBitsToFloat(n2) - radius * 0.3f);
        $this$glint_a8Bkb0Q_u24lambda_u240.close();
        Path p = path2;
        DrawScope.drawPath-LG529CI$default((DrawScope)drawScope, (Path)p, (long)Color.copy-wmQWz5c$default((long)var3_2, (float)alpha, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, null, null, (int)0, (int)60, null);
    }

    private static /* synthetic */ void glint-a8Bkb0Q$default$1cb12140(DrawScope drawScope, long l, long l2, float f, float f2, int n) {
        if ((n & 8) != 0) {
            f2 = 2.0f;
        }
        FrameThemeEffectsKt.glint-a8Bkb0Q(drawScope, l, l2, f, f2);
    }

    /*
     * WARNING - void declaration
     */
    private static final long polar(float angle, float radius) {
        float f;
        void var1_1;
        float f2 = 128.0f + (float)Math.cos(angle) * radius;
        float y$iv = 128.0f + (float)Math.sin(angle) * radius;
        radius = f2;
        long v1$iv$iv = Float.floatToRawIntBits((float)var1_1);
        long v2$iv$iv = Float.floatToRawIntBits(f);
        return Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
    }

    /*
     * WARNING - void declaration
     */
    private static final float cycle(float phase, int index, int count) {
        void var2_2;
        void var1_1;
        return (phase + (float)var1_1 / (float)var2_2) % 1.0f;
    }

    private static final float fade(float t) {
        return RangesKt.coerceIn((float)((float)Math.sin((double)t * Math.PI)), (float)0.0f, (float)1.0f);
    }

    /*
     * WARNING - void declaration
     */
    private static final void sparks-9LQNqLg(DrawScope $this$sparks_u2d9LQNqLg, float phase, long color, boolean fire) {
        for (int i = 0; i < 8; ++i) {
            long l;
            Object[] objectArray;
            void val1$iv$iv;
            float y$iv;
            int i2 = i;
            float t = FrameThemeEffectsKt.cycle(phase, i2, 8);
            int side22 = i2 % 2 == 0 ? -1 : 1;
            float side22 = 128.0f + (float)side22 * (93.0f + (float)(i2 % 3) * 7.0f) + (float)Math.sin(t * 6.0f + (float)i2) * 3.0f;
            float val2$iv$iv = y$iv = 208.0f - (float)(i2 / 2) * 31.0f - t * 32.0f;
            long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            long point = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
            if (!fire) {
                FrameThemeEffectsKt.glint-a8Bkb0Q($this$sparks_u2d9LQNqLg, point, color, FrameThemeEffectsKt.fade(t) * 0.65f, 1.8f);
                continue;
            }
            Object[] $this$sparks_9LQNqLg_u24lambda_u240_u240 = objectArray = Path_nonAndroidKt.Path();
            long l2 = l = point;
            int n = (int)(l >> 32);
            int n2 = n;
            l2 = l = point;
            n2 = (int)l;
            objectArray.moveTo(Float.intBitsToFloat(n), Float.intBitsToFloat(n2) - 4.0f);
            l2 = l = point;
            int n3 = (int)(l >> 32);
            n2 = n3;
            l2 = l = point;
            int n4 = (int)l;
            n2 = n4;
            l2 = l = point;
            int n5 = (int)(l >> 32);
            n2 = n5;
            l2 = l = point;
            n2 = (int)l;
            $this$sparks_9LQNqLg_u24lambda_u240_u240.quadraticTo(Float.intBitsToFloat(n3) + 4.0f, Float.intBitsToFloat(n4) + 2.0f, Float.intBitsToFloat(n5), Float.intBitsToFloat(n2) + 3.0f);
            l2 = l = point;
            int n6 = (int)(l >> 32);
            n2 = n6;
            l2 = l = point;
            int n7 = (int)l;
            n2 = n7;
            l2 = l = point;
            int n8 = (int)(l >> 32);
            n2 = n8;
            l2 = l = point;
            n2 = (int)l;
            $this$sparks_9LQNqLg_u24lambda_u240_u240.quadraticTo(Float.intBitsToFloat(n6) - 3.0f, Float.intBitsToFloat(n7) + 1.0f, Float.intBitsToFloat(n8), Float.intBitsToFloat(n2) - 4.0f);
            $this$sparks_9LQNqLg_u24lambda_u240_u240.close();
            Object[] p = objectArray;
            Object[] objectArray2 = new Color[2];
            objectArray = objectArray2;
            objectArray2[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)color, (float)(FrameThemeEffectsKt.fade(t) * 0.3f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            objectArray[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            DrawScope.drawCircle-V9BoPsw$default((DrawScope)$this$sparks_u2d9LQNqLg, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray), (long)point, (float)8.0f, (int)0, (int)8, null), (float)8.0f, (long)point, (float)0.0f, null, null, (int)0, (int)120, null);
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$sparks_u2d9LQNqLg, (Path)p, (long)Color.copy-wmQWz5c$default((long)color, (float)(FrameThemeEffectsKt.fade(t) * 0.85f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, null, null, (int)0, (int)60, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void petals-9LQNqLg(DrawScope $this$petals_u2d9LQNqLg, float phase, long color, boolean feather) {
        for (int i = 0; i < 8; ++i) {
            DrawTransform $this$rotate_u2dRg1IO4c$iv;
            void val1$iv$iv22;
            float y$iv;
            int i2 = i;
            float t = FrameThemeEffectsKt.cycle(phase, i2, 8);
            int side = i2 % 2 == 0 ? -1 : 1;
            float f = 128.0f + (float)side * (97.0f + (float)(i2 % 3) * 5.0f) + (float)Math.sin(t * 6.0f + (float)i2) * 4.0f;
            float val2$iv$iv = y$iv = 28.0f + (float)(i2 / 2) * 38.0f + t * 72.0f;
            long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv22);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            long point = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
            DrawScope val1$iv$iv22 = $this$petals_u2d9LQNqLg;
            val2$iv$iv = (float)Math.sin(t * 6.0f + (float)i2) * 35.0f + (float)side * 25.0f;
            long pivot$iv = point;
            void $this$withTransform$iv$iv = $this$rotate_u2dRg1IO4c$iv;
            DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
            long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
            try {
                void val1$iv$iv422;
                float x$iv;
                long l;
                long l2;
                long l3;
                void degrees$iv;
                $this$rotate_u2dRg1IO4c$iv = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
                $this$rotate_u2dRg1IO4c$iv.rotate-Uv8p0NA((float)degrees$iv, pivot$iv);
                void $this$petals_9LQNqLg_u24lambda_u240_u24222 = $this$withTransform$iv$iv;
                float length = feather ? 10.0f : 7.0f;
                Path $this$petals_9LQNqLg_u24lambda_u240_u240_u240 = degrees$iv = Path_nonAndroidKt.Path();
                long l4 = l3 = point;
                int n = (int)(l3 >> 32);
                int n2 = n;
                l4 = l3 = point;
                n2 = (int)l3;
                degrees$iv.moveTo(Float.intBitsToFloat(n), Float.intBitsToFloat(n2) - length);
                l4 = l3 = point;
                int n3 = (int)(l3 >> 32);
                n2 = n3;
                l4 = l3 = point;
                int n4 = (int)l3;
                n2 = n4;
                l4 = l3 = point;
                int n5 = (int)(l3 >> 32);
                n2 = n5;
                l4 = l3 = point;
                int n6 = (int)l3;
                n2 = n6;
                l4 = l3 = point;
                int n7 = (int)(l3 >> 32);
                n2 = n7;
                l4 = l3 = point;
                n2 = (int)l3;
                $this$petals_9LQNqLg_u24lambda_u240_u240_u240.cubicTo(Float.intBitsToFloat(n3) + 6.0f, Float.intBitsToFloat(n4) - 2.0f, Float.intBitsToFloat(n5) + 3.0f, Float.intBitsToFloat(n6) + length, Float.intBitsToFloat(n7), Float.intBitsToFloat(n2) + length);
                l4 = l3 = point;
                int n8 = (int)(l3 >> 32);
                n2 = n8;
                l4 = l3 = point;
                int n9 = (int)l3;
                n2 = n9;
                l4 = l3 = point;
                int n10 = (int)(l3 >> 32);
                n2 = n10;
                l4 = l3 = point;
                int n11 = (int)l3;
                n2 = n11;
                l4 = l3 = point;
                int n12 = (int)(l3 >> 32);
                n2 = n12;
                l4 = l3 = point;
                n2 = (int)l3;
                $this$petals_9LQNqLg_u24lambda_u240_u240_u240.cubicTo(Float.intBitsToFloat(n8) - 4.0f, Float.intBitsToFloat(n9) + 1.0f, Float.intBitsToFloat(n10) - 3.0f, Float.intBitsToFloat(n11) - 3.0f, Float.intBitsToFloat(n12), Float.intBitsToFloat(n2) - length);
                $this$petals_9LQNqLg_u24lambda_u240_u240_u240.close();
                Path p22 = degrees$iv;
                DrawScope.drawPath-LG529CI$default((DrawScope)$this$petals_9LQNqLg_u24lambda_u240_u24222, (Path)p22, (long)Color.copy-wmQWz5c$default((long)color, (float)(FrameThemeEffectsKt.fade(t) * 0.85f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, null, null, (int)0, (int)60, null);
                if (!feather) continue;
                l3 = l2 = point;
                int $this$petals_9LQNqLg_u24lambda_u240_u24222 = (int)(l2 >> 32);
                float p22 = Float.intBitsToFloat($this$petals_9LQNqLg_u24lambda_u240_u24222);
                long l5 = l = point;
                $this$petals_9LQNqLg_u24lambda_u240_u24222 = (int)l;
                float y$iv2 = Float.intBitsToFloat($this$petals_9LQNqLg_u24lambda_u240_u24222) - length + 2.0f;
                void $this$petals_9LQNqLg_u24lambda_u240_u24222 = x$iv;
                float val2$iv$iv2 = y$iv2;
                long v1$iv$iv2 = Float.floatToRawIntBits((float)val1$iv$iv422);
                long v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv2);
                long l6 = Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL));
                l3 = l2 = point;
                int val1$iv$iv422 = (int)(l2 >> 32);
                x$iv = Float.intBitsToFloat(val1$iv$iv422);
                l5 = l = point;
                val1$iv$iv422 = (int)l;
                y$iv2 = Float.intBitsToFloat(val1$iv$iv422) + length - 1.0f;
                float val1$iv$iv422 = x$iv;
                val2$iv$iv2 = y$iv2;
                v1$iv$iv2 = Float.floatToRawIntBits(val1$iv$iv422);
                v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv2);
                DrawScope.drawLine-NGM6Ib0$default((DrawScope)$this$petals_9LQNqLg_u24lambda_u240_u24222, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(FrameThemeEffectsKt.fade(t) * 0.7f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (long)l6, (long)Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)), (float)0.7f, (int)0, null, (float)0.0f, null, (int)0, (int)496, null);
                continue;
            }
            finally {
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            }
        }
    }

    private static /* synthetic */ void petals-9LQNqLg$default$4e5b3a8e(DrawScope drawScope, float f, long l, boolean bl, int n) {
        FrameThemeEffectsKt.petals-9LQNqLg(drawScope, f, l, false);
    }

    /*
     * WARNING - void declaration
     */
    private static final void wandAndSword(DrawScope $this$wandAndSword, float phase) {
        FrameThemeEffectsKt.swordSlash-mxwnekA($this$wandAndSword, phase, ColorKt.Color((long)4294959791L));
        long v1$iv$iv = Float.floatToRawIntBits(97.0f);
        long v2$iv$iv = Float.floatToRawIntBits(46.0f);
        FrameThemeEffectsKt.glint-a8Bkb0Q($this$wandAndSword, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), ColorKt.Color((long)4294958748L), FrameThemeEffectsKt.fade(phase) * 0.6f, 1.7f);
        v1$iv$iv = Float.floatToRawIntBits(148.0f);
        v2$iv$iv = Float.floatToRawIntBits(46.0f);
        FrameThemeEffectsKt.glint-a8Bkb0Q($this$wandAndSword, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), ColorKt.Color((long)4294958748L), FrameThemeEffectsKt.fade((phase + 0.5f) % 1.0f) * 0.6f, 1.7f);
        int n = 0;
        while (n < 4) {
            void var3_8;
            long l;
            Path path;
            void val1$iv$iv;
            void x$iv22;
            int i22 = n++;
            float t = FrameThemeEffectsKt.cycle(phase, i22, 4);
            float i22 = 219.0f + (float)Math.sin(t * 6.0f + (float)i22) * 10.0f;
            float y$iv = 49.0f + t * 162.0f;
            void v2$iv$iv2 = x$iv22;
            float val2$iv$iv = y$iv;
            long v1$iv$iv2 = Float.floatToRawIntBits((float)val1$iv$iv);
            long v2$iv$iv3 = Float.floatToRawIntBits(val2$iv$iv);
            long p = Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv3 & 0xFFFFFFFFL));
            Path $this$wandAndSword_u24lambda_u240_u240 = path = Path_nonAndroidKt.Path();
            long l2 = l = p;
            int n2 = (int)(l >> 32);
            int x$iv22 = n2;
            l2 = l = p;
            x$iv22 = (int)l;
            path.moveTo(Float.intBitsToFloat(n2), Float.intBitsToFloat(x$iv22) - 4.0f);
            l2 = l = p;
            int n3 = (int)(l >> 32);
            x$iv22 = n3;
            l2 = l = p;
            x$iv22 = (int)l;
            $this$wandAndSword_u24lambda_u240_u240.lineTo(Float.intBitsToFloat(n3) + 2.0f, Float.intBitsToFloat(x$iv22));
            l2 = l = p;
            int n4 = (int)(l >> 32);
            x$iv22 = n4;
            l2 = l = p;
            x$iv22 = (int)l;
            $this$wandAndSword_u24lambda_u240_u240.lineTo(Float.intBitsToFloat(n4), Float.intBitsToFloat(x$iv22) + 4.0f);
            l2 = l = p;
            int n5 = (int)(l >> 32);
            x$iv22 = n5;
            l2 = l = p;
            x$iv22 = (int)l;
            $this$wandAndSword_u24lambda_u240_u240.lineTo(Float.intBitsToFloat(n5) - 2.0f, Float.intBitsToFloat(x$iv22));
            $this$wandAndSword_u24lambda_u240_u240.close();
            Path crystal = path;
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$wandAndSword, (Path)var3_8, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4290835199L), (float)(FrameThemeEffectsKt.fade(t) * 0.75f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, null, null, (int)0, (int)60, null);
            FrameThemeEffectsKt.glint-a8Bkb0Q($this$wandAndSword, p, ColorKt.Color((long)4287815423L), FrameThemeEffectsKt.fade(t) * 0.55f, 1.2f);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void ribbons-OoHUuok(DrawScope $this$ribbons_u2dOoHUuok, float phase, long first, long second, boolean slash) {
        for (int i = 0; i < 2; ++i) {
            void val1$iv$iv;
            void x$iv;
            Object[] objectArray;
            int side = i;
            float flip = side == 0 ? 1.0f : -1.0f;
            float sway = (float)Math.sin(phase * ((float)Math.PI * 2) + (float)side * (float)Math.PI) * 7.0f;
            Object[] $this$ribbons_OoHUuok_u24lambda_u240_u2412 = objectArray = Path_nonAndroidKt.Path();
            objectArray.moveTo(FrameThemeEffectsKt.ribbons_OoHUuok$lambda$0$x(flip, sway + 40.0f), 66.0f);
            $this$ribbons_OoHUuok_u24lambda_u240_u2412.cubicTo(FrameThemeEffectsKt.ribbons_OoHUuok$lambda$0$x(flip, 13.0f), sway + 103.0f, FrameThemeEffectsKt.ribbons_OoHUuok$lambda$0$x(flip, 58.0f), 134.0f - sway, FrameThemeEffectsKt.ribbons_OoHUuok$lambda$0$x(flip, 24.0f), 165.0f);
            $this$ribbons_OoHUuok_u24lambda_u240_u2412.quadraticTo(FrameThemeEffectsKt.ribbons_OoHUuok$lambda$0$x(flip, 18.0f - sway), 188.0f, FrameThemeEffectsKt.ribbons_OoHUuok$lambda$0$x(flip, 49.0f), 208.0f);
            Object[] p = objectArray;
            float alpha = 0.25f + 0.22f * FrameThemeEffectsKt.fade(phase);
            Object[] objectArray2 = new Color[4];
            $this$ribbons_OoHUuok_u24lambda_u240_u2412 = objectArray2;
            objectArray2[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)first, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            $this$ribbons_OoHUuok_u24lambda_u240_u2412[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)first, (float)alpha, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            $this$ribbons_OoHUuok_u24lambda_u240_u2412[2] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)second, (float)alpha, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            $this$ribbons_OoHUuok_u24lambda_u240_u2412[3] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)second, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            DrawScope.drawPath-GBMwjPU$default((DrawScope)$this$ribbons_u2dOoHUuok, (Path)p, (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])$this$ribbons_OoHUuok_u24lambda_u240_u2412), (float)66.0f, (float)208.0f, (int)0, (int)8, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(slash ? 1.5f : 2.8f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
            if (!slash) {
                DrawScope.drawPath-LG529CI$default((DrawScope)$this$ribbons_u2dOoHUuok, (Path)p, (long)Color.copy-wmQWz5c$default((long)first, (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(8.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
            }
            float $this$ribbons_OoHUuok_u24lambda_u240_u2412 = FrameThemeEffectsKt.ribbons_OoHUuok$lambda$0$x(flip, 29.0f + sway * 0.4f);
            float y$iv = 82.0f + FrameThemeEffectsKt.cycle(phase, side, 2) * 114.0f;
            sway = x$iv;
            float val2$iv$iv = y$iv;
            long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            FrameThemeEffectsKt.glint-a8Bkb0Q($this$ribbons_u2dOoHUuok, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), second, FrameThemeEffectsKt.fade(FrameThemeEffectsKt.cycle(phase, side, 2)) * 0.7f, 1.6f);
        }
    }

    private static /* synthetic */ void ribbons-OoHUuok$default$7dc6a42c(DrawScope drawScope, float f, long l, long l2, boolean bl, int n) {
        FrameThemeEffectsKt.ribbons-OoHUuok(drawScope, f, l, l2, false);
    }

    private static final void runes-mxwnekA(DrawScope $this$runes_u2dmxwnekA, float phase, long color) {
        int n = 0;
        while (n < 4) {
            long l;
            int i = n++;
            float t = FrameThemeEffectsKt.cycle(phase, i, 4);
            long p = FrameThemeEffectsKt.polar(((float)i / 4.0f + 0.125f) * ((float)Math.PI * 2), 109.0f + t * 7.0f);
            Path $this$runes_mxwnekA_u24lambda_u240_u240 = i = Path_nonAndroidKt.Path();
            long l2 = l = p;
            int n2 = (int)(l >> 32);
            int n3 = n2;
            l2 = l = p;
            n3 = (int)l;
            i.moveTo(Float.intBitsToFloat(n2), Float.intBitsToFloat(n3) - 5.0f);
            l2 = l = p;
            int n4 = (int)(l >> 32);
            n3 = n4;
            l2 = l = p;
            n3 = (int)l;
            $this$runes_mxwnekA_u24lambda_u240_u240.lineTo(Float.intBitsToFloat(n4) + 2.5f, Float.intBitsToFloat(n3));
            l2 = l = p;
            int n5 = (int)(l >> 32);
            n3 = n5;
            l2 = l = p;
            n3 = (int)l;
            $this$runes_mxwnekA_u24lambda_u240_u240.lineTo(Float.intBitsToFloat(n5), Float.intBitsToFloat(n3) + 5.0f);
            l2 = l = p;
            int n6 = (int)(l >> 32);
            n3 = n6;
            l2 = l = p;
            n3 = (int)l;
            $this$runes_mxwnekA_u24lambda_u240_u240.lineTo(Float.intBitsToFloat(n6) - 2.5f, Float.intBitsToFloat(n3));
            $this$runes_mxwnekA_u24lambda_u240_u240.close();
            Path diamond = i;
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$runes_u2dmxwnekA, (Path)diamond, (long)Color.copy-wmQWz5c$default((long)color, (float)(FrameThemeEffectsKt.fade(t) * 0.7f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(0.9f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
            FrameThemeEffectsKt.glint-a8Bkb0Q($this$runes_u2dmxwnekA, p, color, FrameThemeEffectsKt.fade(t) * 0.65f, 1.3f);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void dragonJade(DrawScope $this$dragonJade, float phase) {
        for (int i = 0; i < 4; ++i) {
            Path path;
            int i2 = i;
            float t = FrameThemeEffectsKt.cycle(phase, i2, 4);
            float f = i2 % 2 == 0 ? 22.0f : 213.0f;
            float y = 93.0f + (float)(i2 / 2) * 77.0f - (float)Math.sin(t * 2.0f * (float)Math.PI) * 5.0f;
            Path $this$dragonJade_u24lambda_u240_u240 = path = Path_nonAndroidKt.Path();
            path.moveTo(f, y + 5.0f);
            $this$dragonJade_u24lambda_u240_u240.cubicTo(f - 8.0f, y - 4.0f, f + 5.0f, y - 13.0f, f + 12.0f, y - 5.0f);
            $this$dragonJade_u24lambda_u240_u240.cubicTo(f + 20.0f, y - 13.0f, f + 28.0f, y + 2.0f, f + 18.0f, y + 5.0f);
            $this$dragonJade_u24lambda_u240_u240.cubicTo(f + 9.0f, y + 9.0f, f + 5.0f, y + 1.0f, f + 12.0f, y);
            Path crest = path;
            float alpha = 0.45f + FrameThemeEffectsKt.fade(t) * 0.5f;
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$dragonJade, (Path)crest, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294953040L), (float)(alpha * 0.35f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(7.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$dragonJade, (Path)crest, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294964942L), (float)alpha, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(2.2f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
        }
        float f = phase;
        DrawScope i2 = $this$dragonJade;
        int n = 0;
        while (n < 3) {
            int n2 = n++;
            float f2 = FrameThemeEffectsKt.cycle(f, n2, 3);
            float f3 = 39.0f - f2 * 24.0f;
            float f32 = 81.0f + (float)Math.sin(f2 * 5.0f) * 6.0f;
            long l = Float.floatToRawIntBits(f3);
            long l2 = Float.floatToRawIntBits(f32);
            long l3 = Offset.constructor-impl((long)(l << 32 | l2 & 0xFFFFFFFFL));
            Object[] objectArray = new Color[2];
            Object[] objectArray2 = objectArray;
            objectArray[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4293263331L), (float)(FrameThemeEffectsKt.fade(f2) * 0.65f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            objectArray2[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            DrawScope.drawCircle-V9BoPsw$default((DrawScope)i2, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (long)l3, (float)(7.0f + f2 * 5.0f), (int)0, (int)8, null), (float)(7.0f + f2 * 5.0f), (long)l3, (float)0.0f, null, null, (int)0, (int)120, null);
        }
        Object[] objectArray = new Offset[5];
        Object[] objectArray2 = objectArray;
        long v1$iv$iv = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv = Float.floatToRawIntBits(199.0f);
        objectArray[0] = Offset.box-impl((long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)));
        v1$iv$iv = Float.floatToRawIntBits(107.0f);
        v2$iv$iv = Float.floatToRawIntBits(202.0f);
        objectArray2[1] = Offset.box-impl((long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)));
        v1$iv$iv = Float.floatToRawIntBits(150.0f);
        v2$iv$iv = Float.floatToRawIntBits(202.0f);
        objectArray2[2] = Offset.box-impl((long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)));
        v1$iv$iv = Float.floatToRawIntBits(186.0f);
        v2$iv$iv = Float.floatToRawIntBits(59.0f);
        objectArray2[3] = Offset.box-impl((long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)));
        v1$iv$iv = Float.floatToRawIntBits(208.0f);
        v2$iv$iv = Float.floatToRawIntBits(118.0f);
        objectArray2[4] = Offset.box-impl((long)Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)));
        List jewels = CollectionsKt.listOf((Object[])objectArray2);
        Iterable $this$forEachIndexed$iv = jewels;
        int index$iv = 0;
        for (Object t : objectArray2) {
            void point;
            int n3;
            if ((n3 = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            long alpha = ((Offset)t).unbox-impl();
            int i = n3;
            float t2 = FrameThemeEffectsKt.cycle(phase, i, jewels.size());
            FrameThemeEffectsKt.glint-a8Bkb0Q($this$dragonJade, (long)point, ColorKt.Color((long)4290117603L), 0.35f + FrameThemeEffectsKt.fade(t2) * 0.6f, i == 0 ? 5.0f : 3.2f);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void slimeWater(DrawScope $this$slimeWater, float phase) {
        void var1_1;
        DrawScope drawScope;
        float val1$iv$iv;
        float y$iv;
        int n = 0;
        while (n < 2) {
            Path path;
            int side = n++;
            float sway = (float)Math.sin((float)((double)(phase * 2.0f) * Math.PI) + (float)side * (float)Math.PI) * 6.0f;
            Path $this$slimeWater_u24lambda_u240_u2412 = path = Path_nonAndroidKt.Path();
            path.moveTo(FrameThemeEffectsKt.slimeWater$lambda$0$x(side, 46.0f), 70.0f);
            $this$slimeWater_u24lambda_u240_u2412.cubicTo(FrameThemeEffectsKt.slimeWater$lambda$0$x(side, 15.0f), sway + 88.0f, FrameThemeEffectsKt.slimeWater$lambda$0$x(side, 49.0f), 113.0f - sway, FrameThemeEffectsKt.slimeWater$lambda$0$x(side, 29.0f), 137.0f);
            $this$slimeWater_u24lambda_u240_u2412.cubicTo(FrameThemeEffectsKt.slimeWater$lambda$0$x(side, 10.0f), sway + 158.0f, FrameThemeEffectsKt.slimeWater$lambda$0$x(side, 51.0f), 184.0f - sway, FrameThemeEffectsKt.slimeWater$lambda$0$x(side, 37.0f), 204.0f);
            $this$slimeWater_u24lambda_u240_u2412.quadraticTo(FrameThemeEffectsKt.slimeWater$lambda$0$x(side, 35.0f), 218.0f, FrameThemeEffectsKt.slimeWater$lambda$0$x(side, 64.0f), 226.0f);
            Path stream = path;
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$slimeWater, (Path)stream, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4280917503L), (float)0.28f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(8.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$slimeWater, (Path)stream, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4288081151L), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(2.4f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
            float t = FrameThemeEffectsKt.cycle(phase, side, 2);
            float $this$slimeWater_u24lambda_u240_u2412 = FrameThemeEffectsKt.slimeWater$lambda$0$x(side, 32.0f + (float)Math.sin(t * 6.0f) * 6.0f);
            float val2$iv$iv = y$iv = 80.0f + t * 132.0f;
            long v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            FrameThemeEffectsKt.glint-a8Bkb0Q($this$slimeWater, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), ColorKt.Color((long)4293262591L), 0.45f + FrameThemeEffectsKt.fade(t) * 0.5f, 3.8f);
        }
        for (n = 0; n < 10; ++n) {
            void var3_3;
            void x$iv;
            void val1$iv$iv2;
            void x$iv2;
            int i22 = n;
            float t = FrameThemeEffectsKt.cycle(phase, i22, 10);
            float f = i22 % 2 == 0 ? 22.0f + (float)(i22 % 3) * 7.0f : 234.0f - (float)(i22 % 3) * 7.0f;
            val1$iv$iv = f + (float)Math.sin(t * 6.0f + (float)i22) * 5.0f;
            y$iv = 228.0f - t * 166.0f;
            void var9_18 = x$iv2;
            float val2$iv$iv = y$iv;
            long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv2);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            long p = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
            float radius = 2.8f + (float)(i22 % 3) * 1.2f;
            float alpha = FrameThemeEffectsKt.fade(t) * 0.9f;
            DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$slimeWater, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4283811839L), (float)(alpha * 0.22f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(radius + 2.0f), (long)p, (float)0.0f, null, null, (int)0, (int)120, null);
            DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$slimeWater, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)0xFFB6F6FFL), (float)alpha, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)radius, (long)p, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.3f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)104, null);
            float stream = -radius * 0.3f;
            float y$iv2 = -radius * 0.4f;
            void i22 = x$iv;
            float val2$iv$iv2 = y$iv2;
            long v1$iv$iv2 = Float.floatToRawIntBits((float)var3_3);
            long v2$iv$iv2 = Float.floatToRawIntBits(val2$iv$iv2);
            DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$slimeWater, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)alpha, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.9f, (long)Offset.plus-MK-Hz9U((long)p, (long)Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL))), (float)0.0f, null, null, (int)0, (int)120, null);
        }
        long v1$iv$iv = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv = Float.floatToRawIntBits(232.0f);
        FrameThemeEffectsKt.glint-a8Bkb0Q($this$slimeWater, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), ColorKt.Color((long)4289983999L), 0.35f + FrameThemeEffectsKt.fade(phase) * 0.6f, 4.0f);
        v1$iv$iv = Float.floatToRawIntBits(195.0f);
        v2$iv$iv = Float.floatToRawIntBits(96.0f);
        FrameThemeEffectsKt.glint-a8Bkb0Q(drawScope, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), ColorKt.Color((long)4292934399L), 0.3f + FrameThemeEffectsKt.fade((float)((var1_1 + 0.5f) % 1.0f)) * 0.65f, 4.0f);
    }

    /*
     * WARNING - void declaration
     */
    private static final void moonlight(DrawScope $this$moonlight, float phase) {
        int n;
        float radius;
        for (int i = 0; i < 8; ++i) {
            void width$iv;
            void val1$iv$iv;
            float x$iv;
            int i2 = i;
            float t = FrameThemeEffectsKt.cycle(phase, i2, 8);
            float angle = (float)((double)(t * 2.0f) * Math.PI);
            radius = 99.0f + (float)Math.sin(angle * 2.0f + (float)i2) * 5.0f;
            long point = FrameThemeEffectsKt.polar(angle, radius);
            long color = i2 % 2 == 0 ? ColorKt.Color((long)4294961571L) : ColorKt.Color((long)4294950623L);
            angle = 128.0f - radius;
            float y$iv = 128.0f - radius;
            void var16_16 = x$iv;
            float val2$iv$iv = y$iv;
            long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            long l = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
            x$iv = radius * 2.0f;
            float height$iv = radius * 2.0f;
            val1$iv$iv = width$iv;
            val2$iv$iv = height$iv;
            v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
            v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            DrawScope.drawArc-yD3GUKo$default((DrawScope)$this$moonlight, (long)Color.copy-wmQWz5c$default((long)color, (float)0.4f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(t * 360.0f - 13.0f), (float)11.0f, (boolean)false, (long)l, (long)Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.6f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
            FrameThemeEffectsKt.glint-a8Bkb0Q($this$moonlight, point, color, 0.55f + FrameThemeEffectsKt.fade(t) * 0.4f, 3.2f + (float)(n % 2));
        }
        float breath = 0.35f + FrameThemeEffectsKt.fade(phase) * 0.55f;
        long v1$iv$iv = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv = Float.floatToRawIntBits(24.0f);
        FrameThemeEffectsKt.glint-a8Bkb0Q($this$moonlight, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), ColorKt.Color((long)0xFFFFF2BFL), breath, 5.0f);
        v1$iv$iv = Float.floatToRawIntBits(128.0f);
        v2$iv$iv = Float.floatToRawIntBits(218.0f);
        FrameThemeEffectsKt.glint-a8Bkb0Q($this$moonlight, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), ColorKt.Color((long)4294946777L), 0.35f + FrameThemeEffectsKt.fade((phase + 0.5f) % 1.0f) * 0.55f, 5.5f);
        for (n = 0; n < 2; ++n) {
            void val1$iv$iv;
            void x$iv;
            void var2_4;
            int side = n;
            float t = FrameThemeEffectsKt.cycle(phase, side, 2);
            radius = var2_4 == false ? 33.0f : 223.0f;
            float y$iv = 184.0f - t * 95.0f;
            void v2$iv$iv2 = x$iv;
            float val2$iv$iv = y$iv;
            long v1$iv$iv2 = Float.floatToRawIntBits((float)val1$iv$iv);
            long v2$iv$iv3 = Float.floatToRawIntBits(val2$iv$iv);
            long point = Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv3 & 0xFFFFFFFFL));
            FrameThemeEffectsKt.glint-a8Bkb0Q($this$moonlight, point, ColorKt.Color((long)4294963928L), FrameThemeEffectsKt.fade(t) * 0.9f, 3.5f);
        }
    }

    private static final void lightning-mxwnekA(DrawScope $this$lightning_u2dmxwnekA, float phase, long color) {
        for (int i = 0; i < 2; ++i) {
            Path path;
            int side = i;
            float t = FrameThemeEffectsKt.cycle(phase, side, 2);
            float x = side == 0 ? 27.0f : 229.0f;
            float dx = side == 0 ? 1.0f : -1.0f;
            float y = 71.0f + t * 80.0f;
            Path $this$lightning_mxwnekA_u24lambda_u240_u240 = path = Path_nonAndroidKt.Path();
            path.moveTo(x, y);
            $this$lightning_mxwnekA_u24lambda_u240_u240.lineTo(x + dx * 8.0f, y + 12.0f);
            $this$lightning_mxwnekA_u24lambda_u240_u240.lineTo(x - dx * 2.0f, y + 19.0f);
            $this$lightning_mxwnekA_u24lambda_u240_u240.lineTo(x + dx * 7.0f, y + 36.0f);
            Path p = path;
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$lightning_u2dmxwnekA, (Path)p, (long)Color.copy-wmQWz5c$default((long)color, (float)(FrameThemeEffectsKt.fade(t) * 0.8f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.6f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void pirateSea(DrawScope $this$pirateSea, float phase) {
        void var1_1;
        DrawScope drawScope;
        float tide = (float)Math.sin(phase * ((float)Math.PI * 2));
        for (int i = 0; i < 2; ++i) {
            Path path;
            int side = i;
            float sway = side == 0 ? tide * 5.0f : -tide * 5.0f;
            Path $this$pirateSea_u24lambda_u240_u240 = path = Path_nonAndroidKt.Path();
            path.moveTo(FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 30.0f), sway + 143.0f);
            $this$pirateSea_u24lambda_u240_u240.cubicTo(FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 8.0f), sway + 159.0f, FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 46.0f), 173.0f - sway, FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 27.0f), 187.0f);
            $this$pirateSea_u24lambda_u240_u240.cubicTo(FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 14.0f), sway + 197.0f, FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 41.0f), 216.0f - sway, FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 59.0f), 218.0f);
            Path wave = path;
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$pirateSea, (Path)wave, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4284995557L), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(3.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
            Path $this$pirateSea_u24lambda_u240_u241 = $this$pirateSea_u24lambda_u240_u240 = Path_nonAndroidKt.Path();
            $this$pirateSea_u24lambda_u240_u240.moveTo(FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 29.0f), sway + 179.0f);
            $this$pirateSea_u24lambda_u240_u241.cubicTo(FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 45.0f), sway + 170.0f, FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 44.0f), sway + 153.0f, FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 30.0f), sway + 157.0f);
            $this$pirateSea_u24lambda_u240_u241.cubicTo(FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 21.0f), sway + 160.0f, FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 30.0f), sway + 170.0f, FrameThemeEffectsKt.pirateSea$lambda$0$x(side, 34.0f), sway + 165.0f);
            Path crest = $this$pirateSea_u24lambda_u240_u240;
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$pirateSea, (Path)crest, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4293000191L), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.7f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
        }
        long v1$iv$iv = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv = Float.floatToRawIntBits(205.0f);
        FrameThemeEffectsKt.glint-a8Bkb0Q(drawScope, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), ColorKt.Color((long)4294958981L), FrameThemeEffectsKt.fade((float)var1_1) * 0.8f, 2.4f);
    }

    /*
     * WARNING - void declaration
     */
    private static final void bubbles(DrawScope $this$bubbles, float phase) {
        for (int i = 0; i < 6; ++i) {
            void var3_3;
            void val1$iv$iv;
            float y$iv;
            int i2 = i;
            float t = FrameThemeEffectsKt.cycle(phase, i2, 6);
            float f = i2 % 2 == 0 ? 29.0f + (float)(i2 % 3) * 5.0f : 227.0f - (float)(i2 % 3) * 5.0f;
            f = f + (float)Math.sin(t * 6.0f + (float)i2) * 4.0f;
            float val2$iv$iv = y$iv = 211.0f - t * 133.0f;
            long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            long p = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
            DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$bubbles, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4287425007L), (float)(FrameThemeEffectsKt.fade(t) * 0.6f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(2.0f + (float)(var3_3 % 3)), (long)p, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(0.8f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)104, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void water(DrawScope $this$water, float phase, boolean petals) {
        void var2_4;
        for (int i = 0; i < 2; ++i) {
            int i2 = i;
            float t = FrameThemeEffectsKt.cycle(phase, i2, 2);
            long v1$iv$iv = Float.floatToRawIntBits(16.0f);
            long v2$iv$iv = Float.floatToRawIntBits(16.0f);
            long l = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
            v1$iv$iv = Float.floatToRawIntBits(224.0f);
            v2$iv$iv = Float.floatToRawIntBits(224.0f);
            DrawScope.drawArc-yD3GUKo$default((DrawScope)$this$water, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4287753450L), (float)(FrameThemeEffectsKt.fade(t) * 0.55f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(i2 == 0 ? 125.0f + t * 38.0f : -55.0f + t * 38.0f), (float)28.0f, (boolean)false, (long)l, (long)Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.8f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
        }
        if (var2_4 != false) {
            void var1_3;
            DrawScope drawScope;
            int n = 4;
            n = 0;
            long l = ColorKt.Color((long)4294087597L);
            DrawScope drawScope2 = drawScope;
            FrameThemeEffectsKt.petals-9LQNqLg(drawScope2, (float)var1_3, l, false);
        }
    }

    private static /* synthetic */ void water$default$23894fec(DrawScope drawScope, float f, boolean bl, int n) {
        bl = true;
        for (n = 0; n < 2; ++n) {
            int n2 = n;
            float f2 = FrameThemeEffectsKt.cycle(f, n2, 2);
            long l = Float.floatToRawIntBits(16.0f);
            long l2 = Float.floatToRawIntBits(16.0f);
            long l3 = Offset.constructor-impl((long)(l << 32 | l2 & 0xFFFFFFFFL));
            l = Float.floatToRawIntBits(224.0f);
            l2 = Float.floatToRawIntBits(224.0f);
            DrawScope.drawArc-yD3GUKo$default((DrawScope)drawScope, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4287753450L), (float)(FrameThemeEffectsKt.fade(f2) * 0.55f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(n2 == 0 ? 125.0f + f2 * 38.0f : -55.0f + f2 * 38.0f), (float)28.0f, (boolean)false, (long)l3, (long)Size.constructor-impl((long)(l << 32 | l2 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.8f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
        }
        if (bl) {
            int n3 = 4;
            n3 = 0;
            long l = ColorKt.Color((long)4294087597L);
            DrawScope drawScope2 = drawScope;
            FrameThemeEffectsKt.petals-9LQNqLg(drawScope2, f, l, false);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void shieldEnergy(DrawScope $this$shieldEnergy, float phase) {
        void var1_1;
        DrawScope drawScope;
        void var2_4;
        FrameThemeEffectsKt.runes-mxwnekA($this$shieldEnergy, phase, ColorKt.Color((long)4288479161L));
        long v1$iv$iv = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv = Float.floatToRawIntBits(41.0f);
        long gem = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
        float pulse = 0.4f + FrameThemeEffectsKt.fade(phase) * 0.5f;
        Object[] objectArray = new Color[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)0xFF79FF97L), (float)(pulse * 0.55f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
        objectArray2[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
        DrawScope.drawCircle-V9BoPsw$default((DrawScope)$this$shieldEnergy, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (long)gem, (float)17.0f, (int)0, (int)8, null), (float)17.0f, (long)gem, (float)0.0f, null, null, (int)0, (int)120, null);
        long v1$iv$iv2 = Float.floatToRawIntBits(11.0f);
        long v2$iv$iv2 = Float.floatToRawIntBits(11.0f);
        long l = Offset.minus-MK-Hz9U((long)gem, (long)Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)));
        v1$iv$iv2 = Float.floatToRawIntBits(22.0f);
        v2$iv$iv2 = Float.floatToRawIntBits(22.0f);
        DrawScope.drawArc-yD3GUKo$default((DrawScope)$this$shieldEnergy, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4290379729L), (float)pulse, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(phase * 360.0f), (float)100.0f, (boolean)false, (long)l, (long)Size.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.8f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
        FrameThemeEffectsKt.glint-a8Bkb0Q($this$shieldEnergy, (long)var2_4, ColorKt.Color((long)4293197798L), pulse, 3.8f);
        v1$iv$iv2 = Float.floatToRawIntBits(128.0f);
        v2$iv$iv2 = Float.floatToRawIntBits(214.0f);
        FrameThemeEffectsKt.glint-a8Bkb0Q(drawScope, Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)), ColorKt.Color((long)4294956426L), 0.3f + FrameThemeEffectsKt.fade((float)((var1_1 + 0.5f) % 1.0f)) * 0.6f, 4.0f);
    }

    private static final void fire-0YGnOg8(DrawScope $this$fire_u2d0YGnOg8, float phase, long first, long core) {
        for (int i = 0; i < 6; ++i) {
            Path path;
            Object[] objectArray;
            int i2 = i;
            float side = i2 % 2 == 0 ? 1.0f : -1.0f;
            float t = FrameThemeEffectsKt.cycle(phase, i2, 6);
            float wave = (float)Math.sin((float)((double)(t * 2.0f) * Math.PI));
            float y = 66.0f + (float)(i2 / 2) * 48.0f;
            float x = side > 0.0f ? 31.0f : 225.0f;
            float reach = 21.0f + wave * 7.0f;
            float tip = x - side * (7.0f + (float)Math.sin(t * 9.0f + (float)i2) * 4.0f);
            Object[] $this$fire_0YGnOg8_u24lambda_u240_u240 = objectArray = Path_nonAndroidKt.Path();
            objectArray.moveTo(x + side * 5.0f, y + 16.0f);
            $this$fire_0YGnOg8_u24lambda_u240_u240.cubicTo(x - side * 12.0f, y + 9.0f, x + side * 5.0f, y - 3.0f, tip, y - reach);
            $this$fire_0YGnOg8_u24lambda_u240_u240.cubicTo(x + side * 18.0f, y - 9.0f, x + side * 14.0f, y + 10.0f, x + side * 5.0f, y + 16.0f);
            $this$fire_0YGnOg8_u24lambda_u240_u240.close();
            Object[] flame = objectArray;
            float alpha = 0.3f + 0.35f * FrameThemeEffectsKt.fade(t);
            Object[] objectArray2 = flame;
            Object[] objectArray3 = new Color[3];
            flame = objectArray3;
            objectArray3[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)core, (float)(0.9f * alpha), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            flame[1] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)first, (float)alpha, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            flame[2] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)first, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            DrawScope.drawPath-GBMwjPU$default((DrawScope)$this$fire_u2d0YGnOg8, (Path)objectArray2, (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])flame), (float)(y - reach), (float)(y + 16.0f), (int)0, (int)8, null), (float)0.0f, null, null, (int)0, (int)60, null);
            Path $this$fire_0YGnOg8_u24lambda_u240_u241 = path = Path_nonAndroidKt.Path();
            path.moveTo(x + side * 5.0f, y + 8.0f);
            $this$fire_0YGnOg8_u24lambda_u240_u241.cubicTo(x - side * 5.0f, y, x + side * 4.0f, y - 6.0f, tip, y - reach + 3.0f);
            Path edge = path;
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$fire_u2d0YGnOg8, (Path)edge, (long)Color.copy-wmQWz5c$default((long)core, (float)(0.65f * alpha), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.2f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void aura(DrawScope $this$aura, float phase) {
        void var1_1;
        DrawScope drawScope;
        for (int i = 0; i < 4; ++i) {
            void var3_3;
            float height$iv;
            float val1$iv$iv;
            float y$iv;
            int i2 = i;
            float t = FrameThemeEffectsKt.cycle(phase, i2, 4);
            float start2 = i2 % 2 == 0 ? 135.0f : -45.0f;
            float f = start2 - t * 65.0f;
            start2 = 9.0f + t * 6.0f;
            float val2$iv$iv = y$iv = 9.0f + t * 6.0f;
            long v1$iv$iv = Float.floatToRawIntBits(val1$iv$iv);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            long l = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
            val1$iv$iv = 238.0f - t * 12.0f;
            val2$iv$iv = height$iv = 238.0f - t * 12.0f;
            v1$iv$iv = Float.floatToRawIntBits((float)var3_3);
            v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            DrawScope.drawArc-yD3GUKo$default((DrawScope)$this$aura, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294955609L), (float)(FrameThemeEffectsKt.fade(t) * 0.32f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)f, (float)50.0f, (boolean)false, (long)l, (long)Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(4.0f - t * 2.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
        }
        FrameThemeEffectsKt.sparks-9LQNqLg(drawScope, (float)var1_1, ColorKt.Color((long)4294959229L), true);
    }

    /*
     * WARNING - void declaration
     */
    private static final void antiMagic(DrawScope $this$antiMagic, float phase) {
        void var1_1;
        DrawScope drawScope;
        for (int i = 0; i < 4; ++i) {
            void var3_3;
            Path path;
            int i2 = i;
            float t = FrameThemeEffectsKt.cycle(phase, i2, 4);
            boolean left = i2 % 2 == 0;
            float x = left ? 24.0f : 232.0f;
            float direction = left ? 1.0f : -1.0f;
            float y = 190.0f - t * 125.0f;
            Path $this$antiMagic_u24lambda_u240_u240 = path = Path_nonAndroidKt.Path();
            path.moveTo(x, y + 27.0f);
            $this$antiMagic_u24lambda_u240_u240.cubicTo(x - direction * 9.0f, y + 14.0f, x + direction * 16.0f, y + 8.0f, x + direction * 2.0f, y - 6.0f);
            $this$antiMagic_u24lambda_u240_u240.lineTo(x + direction * 10.0f, y - 19.0f);
            Path crack = path;
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$antiMagic, (Path)crack, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4281600021L), (float)(FrameThemeEffectsKt.fade(t) * 0.7f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(5.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$antiMagic, (Path)var3_3, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294911045L), (float)(FrameThemeEffectsKt.fade(t) * 0.85f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.4f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
        }
        FrameThemeEffectsKt.swordSlash-mxwnekA(drawScope, (float)var1_1, ColorKt.Color((long)4293865550L));
    }

    /*
     * WARNING - void declaration
     */
    private static final void swordSlash-mxwnekA(DrawScope $this$swordSlash_u2dmxwnekA, float phase, long color) {
        void var1_1;
        void var2_2;
        DrawScope drawScope;
        float t = phase * 3.0f % 1.0f;
        float alpha = FrameThemeEffectsKt.fade(t) * FrameThemeEffectsKt.fade(t);
        long v1$iv$iv = Float.floatToRawIntBits(16.0f);
        long v2$iv$iv = Float.floatToRawIntBits(16.0f);
        long l = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
        v1$iv$iv = Float.floatToRawIntBits(224.0f);
        v2$iv$iv = Float.floatToRawIntBits(224.0f);
        DrawScope.drawArc-yD3GUKo$default((DrawScope)$this$swordSlash_u2dmxwnekA, (long)Color.copy-wmQWz5c$default((long)color, (float)(alpha * 0.65f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(-75.0f + t * 35.0f), (float)42.0f, (boolean)false, (long)l, (long)Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(2.5f * (1.0f - t) + 0.6f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
        v1$iv$iv = Float.floatToRawIntBits(12.0f);
        v2$iv$iv = Float.floatToRawIntBits(12.0f);
        long l2 = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
        v1$iv$iv = Float.floatToRawIntBits(232.0f);
        v2$iv$iv = Float.floatToRawIntBits(232.0f);
        DrawScope.drawArc-yD3GUKo$default((DrawScope)drawScope, (long)Color.copy-wmQWz5c$default((long)var2_2, (float)(alpha * 0.35f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(115.0f + var1_1 * 35.0f), (float)30.0f, (boolean)false, (long)l2, (long)Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.1f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
    }

    private static /* synthetic */ void swordSlash-mxwnekA$default$44d25a04(DrawScope drawScope, float f, long l, int n) {
        l = ColorKt.Color((long)0xFFFFC1CCL);
        FrameThemeEffectsKt.swordSlash-mxwnekA(drawScope, f, l);
    }

    /*
     * WARNING - void declaration
     */
    private static final void shadowWisps(DrawScope $this$shadowWisps, float phase) {
        for (int i = 0; i < 4; ++i) {
            void var3_3;
            Path path;
            int i2 = i;
            float t = FrameThemeEffectsKt.cycle(phase, i2, 4);
            float x = i2 % 2 == 0 ? 37.0f : 219.0f;
            float y = 215.0f - t * 145.0f;
            float drift = (float)Math.sin(t * 8.0f + (float)i2) * 8.0f;
            Path $this$shadowWisps_u24lambda_u240_u240 = path = Path_nonAndroidKt.Path();
            path.moveTo(x, y + 23.0f);
            $this$shadowWisps_u24lambda_u240_u240.cubicTo(x + drift, y + 8.0f, x - drift, y, x + drift * 0.5f, y - 16.0f);
            Path wisp = path;
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$shadowWisps, (Path)wisp, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4285095423L), (float)(FrameThemeEffectsKt.fade(t) * 0.35f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(5.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
            DrawScope.drawPath-LG529CI$default((DrawScope)$this$shadowWisps, (Path)var3_3, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4290037247L), (float)(FrameThemeEffectsKt.fade(t) * 0.65f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.1f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void magicSeal(DrawScope $this$magicSeal, float phase) {
        DrawScope $this$rotate_u2dRg1IO4c$iv;
        phase *= 360.0f;
        long v1$iv$iv = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv = Float.floatToRawIntBits(23.0f);
        long pivot$iv2 = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
        DrawScope $this$withTransform$iv$iv = $this$rotate_u2dRg1IO4c$iv;
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            void var1_2;
            DrawTransform drawTransform = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
            drawTransform.rotate-Uv8p0NA((float)var1_2, pivot$iv2);
            DrawScope $this$magicSeal_u24lambda_u240 = $this$withTransform$iv$iv;
            long v1$iv$iv2 = Float.floatToRawIntBits(128.0f);
            long v2$iv$iv2 = Float.floatToRawIntBits(23.0f);
            DrawScope.drawCircle-VaOC9Bg$default((DrawScope)$this$magicSeal_u24lambda_u240, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4292260351L), (float)0.25f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)16.0f, (long)Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(0.7f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)104, null);
            int n = 0;
            while (n < 3) {
                void var3_13;
                void val1$iv$iv;
                int n2 = n++;
                float a = (float)((double)((float)n2 / 3.0f) * Math.PI * 2.0);
                float pivot$iv2 = 128.0f + (float)Math.cos(a) * 16.0f;
                float y$iv = 23.0f + (float)Math.sin(a) * 16.0f;
                long v1$iv$iv3 = Float.floatToRawIntBits((float)val1$iv$iv);
                long v2$iv$iv3 = Float.floatToRawIntBits((float)var3_13);
                FrameThemeEffectsKt.glint-a8Bkb0Q($this$magicSeal_u24lambda_u240, Offset.constructor-impl((long)(v1$iv$iv3 << 32 | v2$iv$iv3 & 0xFFFFFFFFL)), ColorKt.Color((long)4293314559L), 0.75f, 2.0f);
            }
        }
        catch (Throwable throwable) {
            void var2_8;
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            var2_8.setSize-uvyYCjk(previousSize$iv$iv);
            throw throwable;
        }
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
        $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
    }

    /*
     * WARNING - void declaration
     */
    private static final void halo(DrawScope $this$halo, float phase) {
        void var1_1;
        DrawScope drawScope;
        void var2_2;
        float breath = (float)Math.sin(phase * ((float)Math.PI * 2)) * 2.0f;
        float val2$iv$iv = breath + 14.0f;
        long v1$iv$iv = Float.floatToRawIntBits(100.0f);
        long v2$iv$iv = Float.floatToRawIntBits((float)var2_2);
        long l = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
        v1$iv$iv = Float.floatToRawIntBits(56.0f);
        v2$iv$iv = Float.floatToRawIntBits(15.0f);
        DrawScope.drawArc-yD3GUKo$default((DrawScope)$this$halo, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294962609L), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(phase * 360.0f), (float)105.0f, (boolean)false, (long)l, (long)Size.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.7f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
        v1$iv$iv = Float.floatToRawIntBits(128.0f);
        v2$iv$iv = Float.floatToRawIntBits(32.0f);
        FrameThemeEffectsKt.glint-a8Bkb0Q(drawScope, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), ColorKt.Color((long)4294965467L), 0.3f + FrameThemeEffectsKt.fade((float)var1_1) * 0.6f, 3.3f);
    }

    /*
     * WARNING - void declaration
     */
    private static final void dragonBreath(DrawScope $this$dragonBreath, float phase) {
        int n = 0;
        while (n < 3) {
            void var3_3;
            void val1$iv$iv;
            float y$iv;
            int i = n++;
            float t = FrameThemeEffectsKt.cycle(phase, i, 3);
            float f = 39.0f - t * 24.0f;
            float val2$iv$iv = y$iv = 81.0f + (float)Math.sin(t * 5.0f) * 6.0f;
            long v1$iv$iv = Float.floatToRawIntBits((float)val1$iv$iv);
            long v2$iv$iv = Float.floatToRawIntBits(val2$iv$iv);
            long p = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
            Object[] objectArray = new Color[2];
            Object[] objectArray2 = objectArray;
            objectArray[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4293263331L), (float)(FrameThemeEffectsKt.fade(t) * 0.65f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            objectArray2[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            DrawScope.drawCircle-V9BoPsw$default((DrawScope)$this$dragonBreath, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (long)p, (float)(7.0f + t * 5.0f), (int)0, (int)8, null), (float)(7.0f + var3_3 * 5.0f), (long)p, (float)0.0f, null, null, (int)0, (int)120, null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final void gojoEnergy(DrawScope $this$gojoEnergy, float phase) {
        void var1_1;
        DrawScope drawScope;
        for (int i = 0; i < 2; ++i) {
            void var3_3;
            int side = i;
            float t = FrameThemeEffectsKt.cycle(phase, side, 2);
            float f = side == 0 ? 54.0f : 198.0f;
            float f2 = f;
            long v1$iv$iv = Float.floatToRawIntBits(f);
            long v2$iv$iv = Float.floatToRawIntBits(95.0f);
            long center = Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL));
            long color = ColorKt.Color((long)(var3_3 == false ? 4285052927L : 4294930823L));
            float pulse = 0.4f + FrameThemeEffectsKt.fade(t) * 0.5f;
            Object[] objectArray = new Color[2];
            Object[] objectArray2 = objectArray;
            objectArray[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)color, (float)(pulse * 0.4f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
            objectArray2[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
            DrawScope.drawCircle-V9BoPsw$default((DrawScope)$this$gojoEnergy, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (long)center, (float)25.0f, (int)0, (int)8, null), (float)25.0f, (long)center, (float)0.0f, null, null, (int)0, (int)120, null);
            long v1$iv$iv2 = Float.floatToRawIntBits(23.0f);
            long v2$iv$iv2 = Float.floatToRawIntBits(23.0f);
            long l = Offset.minus-MK-Hz9U((long)center, (long)Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)));
            v1$iv$iv2 = Float.floatToRawIntBits(46.0f);
            v2$iv$iv2 = Float.floatToRawIntBits(46.0f);
            DrawScope.drawArc-yD3GUKo$default((DrawScope)$this$gojoEnergy, (long)Color.copy-wmQWz5c$default((long)color, (float)pulse, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(t * 360.0f), (float)115.0f, (boolean)false, (long)l, (long)Size.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(2.3f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
            v1$iv$iv2 = Float.floatToRawIntBits(18.0f);
            v2$iv$iv2 = Float.floatToRawIntBits(18.0f);
            long l2 = Offset.minus-MK-Hz9U((long)center, (long)Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)));
            v1$iv$iv2 = Float.floatToRawIntBits(36.0f);
            v2$iv$iv2 = Float.floatToRawIntBits(36.0f);
            DrawScope.drawArc-yD3GUKo$default((DrawScope)$this$gojoEnergy, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)0xFFF4EFFFL), (float)(pulse * 0.8f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(-t * 360.0f + 120.0f), (float)50.0f, (boolean)false, (long)l2, (long)Size.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.2f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
            v1$iv$iv2 = Float.floatToRawIntBits(-8.0f);
            v2$iv$iv2 = Float.floatToRawIntBits(-8.0f);
            FrameThemeEffectsKt.glint-a8Bkb0Q($this$gojoEnergy, Offset.plus-MK-Hz9U((long)center, (long)Offset.constructor-impl((long)(v1$iv$iv2 << 32 | v2$iv$iv2 & 0xFFFFFFFFL))), color, pulse, 3.8f);
        }
        long v1$iv$iv = Float.floatToRawIntBits(128.0f);
        long v2$iv$iv = Float.floatToRawIntBits(219.0f);
        FrameThemeEffectsKt.glint-a8Bkb0Q(drawScope, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), ColorKt.Color((long)4291539711L), 0.3f + FrameThemeEffectsKt.fade((float)var1_1) * 0.6f, 4.0f);
    }

    /*
     * WARNING - void declaration
     */
    private static final float ribbons_OoHUuok$lambda$0$x(float flip, float value) {
        void var1_1;
        if (flip == 1.0f) {
            return value;
        }
        return 256.0f - var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private static final float slimeWater$lambda$0$x(int $side, float value) {
        void var1_1;
        if ($side == 0) {
            return value;
        }
        return 256.0f - var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private static final float pirateSea$lambda$0$x(int $side, float value) {
        void var1_1;
        if ($side == 0) {
            return value;
        }
        return 256.0f - var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FrameThemeEffects$lambda$0(String $frame, boolean $animated, Modifier $modifier, State $sharedClock, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        FrameThemeEffectsKt.FrameThemeEffects($frame, (boolean)var1_1, (Modifier)var2_2, (State<Float>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static final Unit FrameThemeEffects$lambda$2$0(State $clock, Path $aperture, String $frame, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter((Object)$this$Canvas, (String)"$this$Canvas");
        phase = ((Number)$clock.getValue()).floatValue();
        var5_13 = unit = Size.getMinDimension-impl((long)$this$Canvas.getSize-NH-jbRc()) / 256.0f;
        pivot$iv = Offset.Companion.getZero-F1C5BW0();
        $this$withTransform$iv$iv = $this$scale_u2dFgt4K4Q$iv;
        $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
        previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            var7_23 = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
            var7_23.scale-0AR0LA0((float)scaleX$iv, (float)scaleY$iv, pivot$iv);
            clipOp$iv = ClipOp.Companion.getDifference-rtfAjoo();
            $this$withTransform$iv$iv = $this$clipPath_u2dKD09W0M$iv;
            $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
            previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
            try {
                var7_23 = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
                var7_23.clipPath-mtrdD-E((Path)path$iv, clipOp$iv);
                $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240 = $this$withTransform$iv$iv;
                placement = FrameArtworkPartsKt.frameArtworkPlacement($frame);
                clipOp$iv = placement.getDx();
                top$iv = placement.getDy();
                $this$translate$iv.getDrawContext().getTransform().translate((float)left$iv, top$iv);
                try {
                    var8_27 = $this$translate$iv;
                    pivot$iv = placement.getScale();
                    placement = placement.getScale();
                    pivot$iv = Offset.Companion.getZero-F1C5BW0();
                    $this$withTransform$iv$iv = $this$scale_u2dFgt4K4Q$iv;
                    $this$withTransform_u24lambda_u240$iv$iv = $this$withTransform$iv$iv.getDrawContext();
                    previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
                    $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
                    try {
                        var11_43 /* !! */  = $this$withTransform_u24lambda_u240$iv$iv.getTransform();
                        var11_43 /* !! */ .scale-0AR0LA0((float)scaleX$iv, (float)scaleY$iv, pivot$iv);
                        $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240 = $this$withTransform$iv$iv;
                        tmp = -1;
                        switch (var2_6.hashCode()) {
                            case -957461138: {
                                if (var2_6.equals("wistoria")) {
                                    tmp = 1;
                                }
                                break;
                            }
                            case -909729689: {
                                if (var2_6.equals("sakura")) {
                                    tmp = 2;
                                }
                                break;
                            }
                            case -848643380: {
                                if (var2_6.equals("sailor_moon")) {
                                    tmp = 3;
                                }
                                break;
                            }
                            case -1669147477: {
                                if (var2_6.equals("dragon_ball")) {
                                    tmp = 4;
                                }
                                break;
                            }
                            case -1323778541: {
                                if (var2_6.equals("dragon")) {
                                    tmp = 5;
                                }
                                break;
                            }
                            case 109526728: {
                                if (var2_6.equals("slime")) {
                                    tmp = 6;
                                }
                                break;
                            }
                            case 1941616597: {
                                if (var2_6.equals("one_piece")) {
                                    tmp = 7;
                                }
                                break;
                            }
                            case -1052666831: {
                                if (var2_6.equals("naruto")) {
                                    tmp = 8;
                                }
                                break;
                            }
                            case -1378877151: {
                                if (var2_6.equals("kimetsu_no_yaiba")) {
                                    tmp = 9;
                                }
                                break;
                            }
                            case -595742321: {
                                if (var2_6.equals("phoenix")) {
                                    tmp = 10;
                                }
                                break;
                            }
                            case -580880877: {
                                if (var2_6.equals("eminence_in_shadow")) {
                                    tmp = 11;
                                }
                                break;
                            }
                            case -1114806978: {
                                if (var2_6.equals("solo_leveling")) {
                                    tmp = 12;
                                }
                                break;
                            }
                            case -1673564821: {
                                if (var2_6.equals("archangel")) {
                                    tmp = 13;
                                }
                                break;
                            }
                            case 1684745469: {
                                if (var2_6.equals("black_clover")) {
                                    tmp = 14;
                                }
                                break;
                            }
                            case -1386464949: {
                                if (var2_6.equals("bleach")) {
                                    tmp = 15;
                                }
                                break;
                            }
                            case -2061876541: {
                                if (var2_6.equals("attack_on_titan")) {
                                    tmp = 16;
                                }
                                break;
                            }
                            case -360196675: {
                                if (var2_6.equals("mushoku_tensei")) {
                                    tmp = 17;
                                }
                                break;
                            }
                            case -307518704: {
                                if (var2_6.equals("shield_hero")) {
                                    tmp = 18;
                                }
                                break;
                            }
                            case -1014309610: {
                                if (var2_6.equals("tonikawa")) {
                                    tmp = 19;
                                }
                                break;
                            }
                            case 3178541: {
                                if (var2_6.equals("gojo")) {
                                    tmp = 20;
                                }
                                break;
                            }
                        }
                        switch (tmp) {
                            case 6: {
                                var8_28 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                var53_56 = 0;
                                while (var53_56 < 2) {
                                    var54_77 = var53_56++;
                                    var9_16 = (float)Math.sin((float)((double)(var8_28 * 2.0f) * 3.141592653589793) + (float)var54_77 * 3.1415927f) * 6.0f;
                                    var11_43 /* !! */  = Path_nonAndroidKt.Path();
                                    var58_90 = var11_43 /* !! */ ;
                                    var11_43 /* !! */ .moveTo(FrameThemeEffectsKt.slimeWater$lambda$0$x(var54_77, 46.0f), 70.0f);
                                    var58_90.cubicTo(FrameThemeEffectsKt.slimeWater$lambda$0$x(var54_77, 15.0f), var9_16 + 88.0f, FrameThemeEffectsKt.slimeWater$lambda$0$x(var54_77, 49.0f), 113.0f - var9_16, FrameThemeEffectsKt.slimeWater$lambda$0$x(var54_77, 29.0f), 137.0f);
                                    var58_90.cubicTo(FrameThemeEffectsKt.slimeWater$lambda$0$x(var54_77, 10.0f), var9_16 + 158.0f, FrameThemeEffectsKt.slimeWater$lambda$0$x(var54_77, 51.0f), 184.0f - var9_16, FrameThemeEffectsKt.slimeWater$lambda$0$x(var54_77, 37.0f), 204.0f);
                                    var58_90.quadraticTo(FrameThemeEffectsKt.slimeWater$lambda$0$x(var54_77, 35.0f), 218.0f, FrameThemeEffectsKt.slimeWater$lambda$0$x(var54_77, 64.0f), 226.0f);
                                    var60_117 = var11_43 /* !! */ ;
                                    DrawScope.drawPath-LG529CI$default((DrawScope)var2_6, (Path)var60_117, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4280917503L), (float)0.28f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(8.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
                                    DrawScope.drawPath-LG529CI$default((DrawScope)var2_6, (Path)var60_117, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4288081151L), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(2.4f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
                                    var11_44 = FrameThemeEffectsKt.cycle(var8_28, var54_77, 2);
                                    var58_89 = FrameThemeEffectsKt.slimeWater$lambda$0$x(var54_77, 32.0f + (float)Math.sin(var11_44 * 6.0f) * 6.0f);
                                    var59_103 = 80.0f + var11_44 * 132.0f;
                                    var62_132 = var58_89;
                                    var63_141 = var59_103;
                                    var65_66 = Float.floatToRawIntBits(var62_132);
                                    var67_73 = Float.floatToRawIntBits(var63_141);
                                    FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var2_6, Offset.constructor-impl((long)(var65_66 << 32 | var67_73 & 0xFFFFFFFFL)), ColorKt.Color((long)4293262591L), 0.45f + FrameThemeEffectsKt.fade(var11_44) * 0.5f, 3.8f);
                                }
                                for (var53_56 = 0; var53_56 < 10; ++var53_56) {
                                    var54_77 = var53_56;
                                    var9_16 = FrameThemeEffectsKt.cycle(var8_28, var54_77, 10);
                                    var11_45 = var54_77 % 2 == 0 ? 22.0f + (float)(var54_77 % 3) * 7.0f : 234.0f - (float)(var54_77 % 3) * 7.0f;
                                    var58_89 = var11_45 + (float)Math.sin(var9_16 * 6.0f + (float)var54_77) * 5.0f;
                                    var59_103 = 228.0f - var9_16 * 166.0f;
                                    var61_168 = var58_89;
                                    var62_132 = var59_103;
                                    var64_148 = Float.floatToRawIntBits(var61_168);
                                    var66_153 = Float.floatToRawIntBits(var62_132);
                                    var68_156 = Offset.constructor-impl((long)(var64_148 << 32 | var66_153 & 0xFFFFFFFFL));
                                    var58_89 = 2.8f + (float)(var54_77 % 3) * 1.2f;
                                    var59_103 = FrameThemeEffectsKt.fade(var9_16) * 0.9f;
                                    DrawScope.drawCircle-VaOC9Bg$default((DrawScope)var2_6, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4283811839L), (float)(var59_103 * 0.22f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(var58_89 + 2.0f), (long)var68_156, (float)0.0f, null, null, (int)0, (int)120, null);
                                    DrawScope.drawCircle-VaOC9Bg$default((DrawScope)var2_6, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)0xFFB6F6FFL), (float)var59_103, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)var58_89, (long)var68_156, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.3f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)104, null);
                                    var60_118 = -var58_89 * 0.3f;
                                    var61_168 = -var58_89 * 0.4f;
                                    var63_141 = var60_118;
                                    var70_161 = var61_168;
                                    var66_153 = Float.floatToRawIntBits(var63_141);
                                    var72_164 = Float.floatToRawIntBits(var70_161);
                                    DrawScope.drawCircle-VaOC9Bg$default((DrawScope)var2_6, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)var59_103, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.9f, (long)Offset.plus-MK-Hz9U((long)var68_156, (long)Offset.constructor-impl((long)(var66_153 << 32 | var72_164 & 0xFFFFFFFFL))), (float)0.0f, null, null, (int)0, (int)120, null);
                                }
                                var58_91 = Float.floatToRawIntBits(128.0f);
                                var60_119 = Float.floatToRawIntBits(232.0f);
                                FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var2_6, Offset.constructor-impl((long)(var58_91 << 32 | var60_119 & 0xFFFFFFFFL)), ColorKt.Color((long)4289983999L), 0.35f + FrameThemeEffectsKt.fade(var8_28) * 0.6f, 4.0f);
                                var58_91 = Float.floatToRawIntBits(195.0f);
                                var60_119 = Float.floatToRawIntBits(96.0f);
                                FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var2_6, Offset.constructor-impl((long)(var58_91 << 32 | var60_119 & 0xFFFFFFFFL)), ColorKt.Color((long)4292934399L), 0.3f + FrameThemeEffectsKt.fade((var8_28 + 0.5f) % 1.0f) * 0.65f, 4.0f);
                                ** break;
lbl198:
                                // 1 sources

                                break;
                            }
                            case 2: {
                                FrameThemeEffectsKt.petals-9LQNqLg$default$4e5b3a8e((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, phase, ColorKt.Color((long)4294945998L), false, 4);
                                ** break;
lbl202:
                                // 1 sources

                                break;
                            }
                            case 1: {
                                var8_29 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                FrameThemeEffectsKt.swordSlash-mxwnekA((DrawScope)var2_6, var8_29, ColorKt.Color((long)4294959791L));
                                var58_92 = Float.floatToRawIntBits(97.0f);
                                var60_120 = Float.floatToRawIntBits(46.0f);
                                FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var2_6, Offset.constructor-impl((long)(var58_92 << 32 | var60_120 & 0xFFFFFFFFL)), ColorKt.Color((long)4294958748L), FrameThemeEffectsKt.fade(var8_29) * 0.6f, 1.7f);
                                var58_92 = Float.floatToRawIntBits(148.0f);
                                var60_120 = Float.floatToRawIntBits(46.0f);
                                FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var2_6, Offset.constructor-impl((long)(var58_92 << 32 | var60_120 & 0xFFFFFFFFL)), ColorKt.Color((long)4294958748L), FrameThemeEffectsKt.fade((var8_29 + 0.5f) % 1.0f) * 0.6f, 1.7f);
                                var53_57 = 0;
                                while (var53_57 < 4) {
                                    var54_78 = var53_57++;
                                    var9_16 = FrameThemeEffectsKt.cycle(var8_29, var54_78, 4);
                                    var11_46 = 219.0f + (float)Math.sin(var9_16 * 6.0f + (float)var54_78) * 10.0f;
                                    var58_93 = 49.0f + var9_16 * 162.0f;
                                    var60_121 = var11_46;
                                    var61_169 = var58_93;
                                    var63_142 = Float.floatToRawIntBits(var60_121);
                                    var65_67 = Float.floatToRawIntBits(var61_169);
                                    var67_74 = Offset.constructor-impl((long)(var63_142 << 32 | var65_67 & 0xFFFFFFFFL));
                                    var59_104 = var58_94 = Path_nonAndroidKt.Path();
                                    var72_165 = var69_181 = var67_74;
                                    v0 = (int)(var69_181 >> 32);
                                    var75_184 = v0;
                                    var72_165 = var69_181 = var67_74;
                                    var75_184 = (int)var69_181;
                                    var58_94.moveTo(Float.intBitsToFloat(v0), Float.intBitsToFloat(var75_184) - 4.0f);
                                    var72_165 = var69_181 = var67_74;
                                    v1 = (int)(var69_181 >> 32);
                                    var75_184 = v1;
                                    var72_165 = var69_181 = var67_74;
                                    var75_184 = (int)var69_181;
                                    var59_104.lineTo(Float.intBitsToFloat(v1) + 2.0f, Float.intBitsToFloat(var75_184));
                                    var72_165 = var69_181 = var67_74;
                                    v2 = (int)(var69_181 >> 32);
                                    var75_184 = v2;
                                    var72_165 = var69_181 = var67_74;
                                    var75_184 = (int)var69_181;
                                    var59_104.lineTo(Float.intBitsToFloat(v2), Float.intBitsToFloat(var75_184) + 4.0f);
                                    var72_165 = var69_181 = var67_74;
                                    v3 = (int)(var69_181 >> 32);
                                    var75_184 = v3;
                                    var72_165 = var69_181 = var67_74;
                                    var75_184 = (int)var69_181;
                                    var59_104.lineTo(Float.intBitsToFloat(v3) - 2.0f, Float.intBitsToFloat(var75_184));
                                    var59_104.close();
                                    var11_43 /* !! */  = var58_94;
                                    DrawScope.drawPath-LG529CI$default((DrawScope)var2_6, (Path)var11_43 /* !! */ , (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4290835199L), (float)(FrameThemeEffectsKt.fade(var9_16) * 0.75f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, null, null, (int)0, (int)60, null);
                                    FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var2_6, var67_74, ColorKt.Color((long)4287815423L), FrameThemeEffectsKt.fade(var9_16) * 0.55f, 1.2f);
                                }
                                break;
                            }
                            case 14: {
                                var8_30 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                for (var53_58 = 0; var53_58 < 4; ++var53_58) {
                                    var54_79 = var53_58;
                                    var9_16 = FrameThemeEffectsKt.cycle(var8_30, var54_79, 4);
                                    var11_47 = var54_79 % 2 == 0;
                                    var58_95 = var11_47 != false ? 24.0f : 232.0f;
                                    var59_105 = var11_47 != false ? 1.0f : -1.0f;
                                    var60_122 = 190.0f - var9_16 * 125.0f;
                                    var62_133 = var61_170 = Path_nonAndroidKt.Path();
                                    var61_170.moveTo(var58_95, var60_122 + 27.0f);
                                    var62_133.cubicTo(var58_95 - var59_105 * 9.0f, var60_122 + 14.0f, var58_95 + var59_105 * 16.0f, var60_122 + 8.0f, var58_95 + var59_105 * 2.0f, var60_122 - 6.0f);
                                    var62_133.lineTo(var58_95 + var59_105 * 10.0f, var60_122 - 19.0f);
                                    var64_149 = var61_170;
                                    DrawScope.drawPath-LG529CI$default((DrawScope)var2_6, (Path)var64_149, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4281600021L), (float)(FrameThemeEffectsKt.fade(var9_16) * 0.7f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(5.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
                                    DrawScope.drawPath-LG529CI$default((DrawScope)var2_6, (Path)var64_149, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294911045L), (float)(FrameThemeEffectsKt.fade(var9_16) * 0.85f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.4f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
                                }
                                FrameThemeEffectsKt.swordSlash-mxwnekA((DrawScope)var2_6, var8_30, ColorKt.Color((long)4293865550L));
                                ** break;
lbl275:
                                // 1 sources

                                break;
                            }
                            case 18: {
                                var8_31 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                FrameThemeEffectsKt.runes-mxwnekA((DrawScope)var2_6, var8_31, ColorKt.Color((long)4288479161L));
                                var60_123 = Float.floatToRawIntBits(128.0f);
                                var62_134 = Float.floatToRawIntBits(41.0f);
                                var52_187 = Offset.constructor-impl((long)(var60_123 << 32 | var62_134 & 0xFFFFFFFFL));
                                var54_80 = 0.4f + FrameThemeEffectsKt.fade(var8_31) * 0.5f;
                                v4 = new Color[2];
                                var55_196 = v4;
                                v4[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)0xFF79FF97L), (float)(var54_80 * 0.55f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
                                var55_196[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
                                DrawScope.drawCircle-V9BoPsw$default((DrawScope)var2_6, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])var55_196), (long)var52_187, (float)17.0f, (int)0, (int)8, null), (float)17.0f, (long)var52_187, (float)0.0f, null, null, (int)0, (int)120, null);
                                var61_171 = Float.floatToRawIntBits(11.0f);
                                var63_143 = Float.floatToRawIntBits(11.0f);
                                v5 = Offset.minus-MK-Hz9U((long)var52_187, (long)Offset.constructor-impl((long)(var61_171 << 32 | var63_143 & 0xFFFFFFFFL)));
                                var61_171 = Float.floatToRawIntBits(22.0f);
                                var63_143 = Float.floatToRawIntBits(22.0f);
                                DrawScope.drawArc-yD3GUKo$default((DrawScope)var2_6, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4290379729L), (float)var54_80, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(var8_31 * 360.0f), (float)100.0f, (boolean)false, (long)v5, (long)Size.constructor-impl((long)(var61_171 << 32 | var63_143 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.8f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
                                FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var2_6, var52_187, ColorKt.Color((long)4293197798L), var54_80, 3.8f);
                                var61_171 = Float.floatToRawIntBits(128.0f);
                                var63_143 = Float.floatToRawIntBits(214.0f);
                                FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var2_6, Offset.constructor-impl((long)(var61_171 << 32 | var63_143 & 0xFFFFFFFFL)), ColorKt.Color((long)4294956426L), 0.3f + FrameThemeEffectsKt.fade((var8_31 + 0.5f) % 1.0f) * 0.6f, 4.0f);
                                ** break;
lbl300:
                                // 1 sources

                                break;
                            }
                            case 5: {
                                var8_32 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                for (var53_59 = 0; var53_59 < 4; ++var53_59) {
                                    var54_81 = var53_59;
                                    var9_16 = FrameThemeEffectsKt.cycle(var8_32, var54_81, 4);
                                    var11_48 = var54_81 % 2 == 0 ? 22.0f : 213.0f;
                                    var58_96 = 93.0f + (float)(var54_81 / 2) * 77.0f - (float)Math.sin(var9_16 * 2.0f * 3.1415927f) * 5.0f;
                                    var60_124 = var59_107 = Path_nonAndroidKt.Path();
                                    var59_107.moveTo(var11_48, var58_96 + 5.0f);
                                    var60_124.cubicTo(var11_48 - 8.0f, var58_96 - 4.0f, var11_48 + 5.0f, var58_96 - 13.0f, var11_48 + 12.0f, var58_96 - 5.0f);
                                    var60_124.cubicTo(var11_48 + 20.0f, var58_96 - 13.0f, var11_48 + 28.0f, var58_96 + 2.0f, var11_48 + 18.0f, var58_96 + 5.0f);
                                    var60_124.cubicTo(var11_48 + 9.0f, var58_96 + 9.0f, var11_48 + 5.0f, var58_96 + 1.0f, var11_48 + 12.0f, var58_96);
                                    var62_135 = var59_107;
                                    var59_106 = 0.45f + FrameThemeEffectsKt.fade(var9_16) * 0.5f;
                                    DrawScope.drawPath-LG529CI$default((DrawScope)var2_6, (Path)var62_135, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294953040L), (float)(var59_106 * 0.35f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(7.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
                                    DrawScope.drawPath-LG529CI$default((DrawScope)var2_6, (Path)var62_135, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294964942L), (float)var59_106, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(2.2f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
                                }
                                var65_68 = var8_32;
                                var64_150 = var2_6;
                                var67_75 = 0;
                                while (var67_75 < 3) {
                                    var68_157 = var67_75++;
                                    var70_162 = FrameThemeEffectsKt.cycle(var65_68, var68_157, 3);
                                    var71_202 = 39.0f - var70_162 * 24.0f;
                                    var72_166 = 81.0f + (float)Math.sin(var70_162 * 5.0f) * 6.0f;
                                    var74_204 = var71_202;
                                    var75_185 = var72_166;
                                    var77_206 = Float.floatToRawIntBits(var74_204);
                                    var79_208 = Float.floatToRawIntBits(var75_185);
                                    var81_210 = Offset.constructor-impl((long)(var77_206 << 32 | var79_208 & 0xFFFFFFFFL));
                                    v6 = new Color[2];
                                    var71_201 = v6;
                                    v6[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4293263331L), (float)(FrameThemeEffectsKt.fade(var70_162) * 0.65f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
                                    var71_201[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
                                    DrawScope.drawCircle-V9BoPsw$default((DrawScope)var64_150, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])var71_201), (long)var81_210, (float)(7.0f + var70_162 * 5.0f), (int)0, (int)8, null), (float)(7.0f + var70_162 * 5.0f), (long)var81_210, (float)0.0f, null, null, (int)0, (int)120, null);
                                }
                                v7 = new Offset[5];
                                var53_60 = v7;
                                var60_125 = Float.floatToRawIntBits(128.0f);
                                var62_136 = Float.floatToRawIntBits(199.0f);
                                v7[0] = Offset.box-impl((long)Offset.constructor-impl((long)(var60_125 << 32 | var62_136 & 0xFFFFFFFFL)));
                                var60_125 = Float.floatToRawIntBits(107.0f);
                                var62_136 = Float.floatToRawIntBits(202.0f);
                                var53_60[1] = Offset.box-impl((long)Offset.constructor-impl((long)(var60_125 << 32 | var62_136 & 0xFFFFFFFFL)));
                                var60_125 = Float.floatToRawIntBits(150.0f);
                                var62_136 = Float.floatToRawIntBits(202.0f);
                                var53_60[2] = Offset.box-impl((long)Offset.constructor-impl((long)(var60_125 << 32 | var62_136 & 0xFFFFFFFFL)));
                                var60_125 = Float.floatToRawIntBits(186.0f);
                                var62_136 = Float.floatToRawIntBits(59.0f);
                                var53_60[3] = Offset.box-impl((long)Offset.constructor-impl((long)(var60_125 << 32 | var62_136 & 0xFFFFFFFFL)));
                                var60_125 = Float.floatToRawIntBits(208.0f);
                                var62_136 = Float.floatToRawIntBits(118.0f);
                                var53_60[4] = Offset.box-impl((long)Offset.constructor-impl((long)(var60_125 << 32 | var62_136 & 0xFFFFFFFFL)));
                                var52_188 = CollectionsKt.listOf((Object[])var53_60);
                                var53_60 = var52_188;
                                var55_197 = 0;
                                var9_17 = var53_60.iterator();
                                while (var9_17.hasNext()) {
                                    var11_43 /* !! */  = var9_17.next();
                                    if ((var58_97 = var55_197++) < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    var59_108 = ((Offset)var11_43 /* !! */ ).unbox-impl();
                                    var61_172 = var58_97;
                                    var63_144 = FrameThemeEffectsKt.cycle(var8_32, var61_172, var52_188.size());
                                    FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var2_6, var59_108, ColorKt.Color((long)4290117603L), 0.35f + FrameThemeEffectsKt.fade(var63_144) * 0.6f, var61_172 == 0 ? 5.0f : 3.2f);
                                }
                                break;
                            }
                            case 10: {
                                FrameThemeEffectsKt.fire-0YGnOg8((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, phase, ColorKt.Color((long)4294929442L), ColorKt.Color((long)4294956401L));
                                FrameThemeEffectsKt.sparks-9LQNqLg((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, phase, ColorKt.Color((long)4294939462L), true);
                                ** break;
lbl373:
                                // 1 sources

                                break;
                            }
                            case 13: {
                                var8_33 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                var52_189 = (float)Math.sin(var8_33 * 6.2831855f) * 2.0f;
                                var11_49 = var54_82 = var52_189 + 14.0f;
                                var59_109 = Float.floatToRawIntBits(100.0f);
                                var61_173 = Float.floatToRawIntBits(var11_49);
                                v8 = Offset.constructor-impl((long)(var59_109 << 32 | var61_173 & 0xFFFFFFFFL));
                                var59_109 = Float.floatToRawIntBits(56.0f);
                                var61_173 = Float.floatToRawIntBits(15.0f);
                                DrawScope.drawArc-yD3GUKo$default((DrawScope)var2_6, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294962609L), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(var8_33 * 360.0f), (float)105.0f, (boolean)false, (long)v8, (long)Size.constructor-impl((long)(var59_109 << 32 | var61_173 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.7f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
                                var59_109 = Float.floatToRawIntBits(128.0f);
                                var61_173 = Float.floatToRawIntBits(32.0f);
                                FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var2_6, Offset.constructor-impl((long)(var59_109 << 32 | var61_173 & 0xFFFFFFFFL)), ColorKt.Color((long)4294965467L), 0.3f + FrameThemeEffectsKt.fade(var8_33) * 0.6f, 3.3f);
                                FrameThemeEffectsKt.petals-9LQNqLg((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, phase, ColorKt.Color((long)4294964183L), true);
                                ** break;
lbl390:
                                // 1 sources

                                break;
                            }
                            case 19: {
                                FrameThemeEffectsKt.petals-9LQNqLg$default$4e5b3a8e((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, phase, ColorKt.Color((long)4293565615L), false, 4);
                                FrameThemeEffectsKt.sparks-9LQNqLg((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, phase, ColorKt.Color((long)4294960305L), false);
                                ** break;
lbl395:
                                // 1 sources

                                break;
                            }
                            case 17: {
                                FrameThemeEffectsKt.runes-mxwnekA((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, phase, ColorKt.Color((long)4285585407L));
                                v1$iv$iv = Float.floatToRawIntBits(53.0f);
                                v2$iv$iv = Float.floatToRawIntBits(55.0f);
                                FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), ColorKt.Color((long)4285585407L), 0.3f + FrameThemeEffectsKt.fade(phase) * 0.5f, 5.0f);
                                v1$iv$iv = Float.floatToRawIntBits(195.0f);
                                v2$iv$iv = Float.floatToRawIntBits(181.0f);
                                FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, Offset.constructor-impl((long)(v1$iv$iv << 32 | v2$iv$iv & 0xFFFFFFFFL)), ColorKt.Color((long)4294945859L), FrameThemeEffectsKt.fade(phase) * 0.6f, 4.0f);
                                ** break;
lbl405:
                                // 1 sources

                                break;
                            }
                            case 8: {
                                FrameThemeEffectsKt.fire-0YGnOg8((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, phase, ColorKt.Color((long)4294942245L), ColorKt.Color((long)4294961045L));
                                FrameThemeEffectsKt.sparks-9LQNqLg((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, phase, ColorKt.Color((long)4294947660L), true);
                                ** break;
lbl410:
                                // 1 sources

                                break;
                            }
                            case 7: {
                                var8_34 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                var52_190 = (float)Math.sin(var8_34 * 6.2831855f);
                                for (var54_83 = 0; var54_83 < 2; ++var54_83) {
                                    var55_198 = var54_83;
                                    var11_50 = var55_198 == 0 ? var52_190 * 5.0f : -var52_190 * 5.0f;
                                    var59_110 = var58_98 = Path_nonAndroidKt.Path();
                                    var58_98.moveTo(FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 30.0f), var11_50 + 143.0f);
                                    var59_110.cubicTo(FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 8.0f), var11_50 + 159.0f, FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 46.0f), 173.0f - var11_50, FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 27.0f), 187.0f);
                                    var59_110.cubicTo(FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 14.0f), var11_50 + 197.0f, FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 41.0f), 216.0f - var11_50, FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 59.0f), 218.0f);
                                    var61_174 = var58_98;
                                    DrawScope.drawPath-LG529CI$default((DrawScope)var2_6, (Path)var61_174, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4284995557L), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(3.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
                                    var60_126 = var59_110 = Path_nonAndroidKt.Path();
                                    var59_110.moveTo(FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 29.0f), var11_50 + 179.0f);
                                    var60_126.cubicTo(FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 45.0f), var11_50 + 170.0f, FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 44.0f), var11_50 + 153.0f, FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 30.0f), var11_50 + 157.0f);
                                    var60_126.cubicTo(FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 21.0f), var11_50 + 160.0f, FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 30.0f), var11_50 + 170.0f, FrameThemeEffectsKt.pirateSea$lambda$0$x(var55_198, 34.0f), var11_50 + 165.0f);
                                    var58_98 = var59_110;
                                    DrawScope.drawPath-LG529CI$default((DrawScope)var2_6, (Path)var58_98, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4293000191L), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.7f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
                                }
                                var59_111 = Float.floatToRawIntBits(128.0f);
                                var61_175 = Float.floatToRawIntBits(205.0f);
                                FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var2_6, Offset.constructor-impl((long)(var59_111 << 32 | var61_175 & 0xFFFFFFFFL)), ColorKt.Color((long)4294958981L), FrameThemeEffectsKt.fade(var8_34) * 0.8f, 2.4f);
                                var8_34 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                for (var53_61 = 0; var53_61 < 6; ++var53_61) {
                                    var54_83 = var53_61;
                                    var9_16 = FrameThemeEffectsKt.cycle(var8_34, var54_83, 6);
                                    var11_51 = var54_83 % 2 == 0 ? 29.0f + (float)(var54_83 % 3) * 5.0f : 227.0f - (float)(var54_83 % 3) * 5.0f;
                                    var58_99 = var11_51 + (float)Math.sin(var9_16 * 6.0f + (float)var54_83) * 4.0f;
                                    var59_112 = 211.0f - var9_16 * 133.0f;
                                    var61_177 = var58_99;
                                    var62_137 = var59_112;
                                    var64_151 = Float.floatToRawIntBits(var61_177);
                                    var66_154 = Float.floatToRawIntBits(var62_137);
                                    var68_158 = Offset.constructor-impl((long)(var64_151 << 32 | var66_154 & 0xFFFFFFFFL));
                                    DrawScope.drawCircle-VaOC9Bg$default((DrawScope)var2_6, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4287425007L), (float)(FrameThemeEffectsKt.fade(var9_16) * 0.6f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(2.0f + (float)(var54_83 % 3)), (long)var68_158, (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(0.8f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)104, null);
                                }
                                break;
                            }
                            case 4: {
                                var8_35 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                for (var53_62 = 0; var53_62 < 4; ++var53_62) {
                                    var54_84 = var53_62;
                                    var9_16 = FrameThemeEffectsKt.cycle(var8_35, var54_84, 4);
                                    var11_52 = var54_84 % 2 == 0 ? 135.0f : -45.0f;
                                    var58_100 = 9.0f + var9_16 * 6.0f;
                                    var59_113 = 9.0f + var9_16 * 6.0f;
                                    var61_178 = var58_100;
                                    var62_138 = var59_113;
                                    var64_152 = Float.floatToRawIntBits(var61_178);
                                    var66_155 = Float.floatToRawIntBits(var62_138);
                                    v9 = Offset.constructor-impl((long)(var64_152 << 32 | var66_155 & 0xFFFFFFFFL));
                                    var58_100 = 238.0f - var9_16 * 12.0f;
                                    var59_113 = 238.0f - var9_16 * 12.0f;
                                    var61_178 = var58_100;
                                    var62_138 = var59_113;
                                    var64_152 = Float.floatToRawIntBits(var61_178);
                                    var66_155 = Float.floatToRawIntBits(var62_138);
                                    DrawScope.drawArc-yD3GUKo$default((DrawScope)var2_6, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4294955609L), (float)(FrameThemeEffectsKt.fade(var9_16) * 0.32f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(var11_52 - var9_16 * 65.0f), (float)50.0f, (boolean)false, (long)v9, (long)Size.constructor-impl((long)(var64_152 << 32 | var66_155 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(4.0f - var9_16 * 2.0f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
                                }
                                FrameThemeEffectsKt.sparks-9LQNqLg((DrawScope)var2_6, var8_35, ColorKt.Color((long)4294959229L), true);
                                var52_191 = ColorKt.Color((long)4290245631L);
                                var8_35 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                for (var55_199 = 0; var55_199 < 2; ++var55_199) {
                                    var9_18 = var55_199;
                                    var58_100 = FrameThemeEffectsKt.cycle(var8_35, var9_18, 2);
                                    var59_113 = var9_18 == 0 ? 27.0f : 229.0f;
                                    var60_127 = var9_18 == 0 ? 1.0f : -1.0f;
                                    var61_178 = 71.0f + var58_100 * 80.0f;
                                    var63_145 = var62_139 = Path_nonAndroidKt.Path();
                                    var62_139.moveTo(var59_113, var61_178);
                                    var63_145.lineTo(var59_113 + var60_127 * 8.0f, var61_178 + 12.0f);
                                    var63_145.lineTo(var59_113 - var60_127 * 2.0f, var61_178 + 19.0f);
                                    var63_145.lineTo(var59_113 + var60_127 * 7.0f, var61_178 + 36.0f);
                                    var65_69 = var62_139;
                                    DrawScope.drawPath-LG529CI$default((DrawScope)var2_6, (Path)var65_69, (long)Color.copy-wmQWz5c$default((long)var52_191, (float)(FrameThemeEffectsKt.fade(var58_100) * 0.8f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.6f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)52, null);
                                }
                                break;
                            }
                            case 9: {
                                var53_63 = 2;
                                var52_192 = false;
                                var8_36 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                var9_19 = true;
                                var55_200 = var8_36;
                                var54_85 = var2_6;
                                for (var58_101 = 0; var58_101 < 2; ++var58_101) {
                                    var59_114 = var58_101;
                                    var61_179 = FrameThemeEffectsKt.cycle(var55_200, var59_114, 2);
                                    var68_159 = Float.floatToRawIntBits(16.0f);
                                    var70_163 = Float.floatToRawIntBits(16.0f);
                                    v10 = Offset.constructor-impl((long)(var68_159 << 32 | var70_163 & 0xFFFFFFFFL));
                                    var68_159 = Float.floatToRawIntBits(224.0f);
                                    var70_163 = Float.floatToRawIntBits(224.0f);
                                    DrawScope.drawArc-yD3GUKo$default((DrawScope)var54_85, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4287753450L), (float)(FrameThemeEffectsKt.fade(var61_179) * 0.55f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(var59_114 == 0 ? 125.0f + var61_179 * 38.0f : -55.0f + var61_179 * 38.0f), (float)28.0f, (boolean)false, (long)v10, (long)Size.constructor-impl((long)(var68_159 << 32 | var70_163 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.8f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
                                }
                                if (var9_19) {
                                    FrameThemeEffectsKt.petals-9LQNqLg$default$4e5b3a8e((DrawScope)var54_85, var55_200, ColorKt.Color((long)4294087597L), false, 4);
                                    ** break;
                                }
lbl512:
                                // 3 sources

                                break;
                            }
                            case 20: {
                                var8_37 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                for (var53_64 = 0; var53_64 < 2; ++var53_64) {
                                    var54_86 = var53_64;
                                    var9_16 = FrameThemeEffectsKt.cycle(var8_37, var54_86, 2);
                                    var11_53 = var54_86 == 0 ? 54.0f : 198.0f;
                                    var60_129 = var11_53;
                                    var63_146 = Float.floatToRawIntBits(var11_53);
                                    var65_70 = Float.floatToRawIntBits(95.0f);
                                    var67_76 = Offset.constructor-impl((long)(var63_146 << 32 | var65_70 & 0xFFFFFFFFL));
                                    var69_182 = ColorKt.Color((long)(var54_86 == 0 ? 4285052927L : 4294930823L));
                                    var59_115 = 0.4f + FrameThemeEffectsKt.fade(var9_16) * 0.5f;
                                    v11 = new Color[2];
                                    var60_128 = v11;
                                    v11[0] = Color.box-impl((long)Color.copy-wmQWz5c$default((long)var69_182, (float)(var59_115 * 0.4f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null));
                                    var60_128[1] = Color.box-impl((long)Color.Companion.getTransparent-0d7_KjU());
                                    DrawScope.drawCircle-V9BoPsw$default((DrawScope)var2_6, (Brush)Brush.Companion.radialGradient-P_Vx-Ks$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])var60_128), (long)var67_76, (float)25.0f, (int)0, (int)8, null), (float)25.0f, (long)var67_76, (float)0.0f, null, null, (int)0, (int)120, null);
                                    var74_205 = Float.floatToRawIntBits(23.0f);
                                    var76_213 = Float.floatToRawIntBits(23.0f);
                                    v12 = Offset.minus-MK-Hz9U((long)var67_76, (long)Offset.constructor-impl((long)(var74_205 << 32 | var76_213 & 0xFFFFFFFFL)));
                                    var74_205 = Float.floatToRawIntBits(46.0f);
                                    var76_213 = Float.floatToRawIntBits(46.0f);
                                    DrawScope.drawArc-yD3GUKo$default((DrawScope)var2_6, (long)Color.copy-wmQWz5c$default((long)var69_182, (float)var59_115, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(var9_16 * 360.0f), (float)115.0f, (boolean)false, (long)v12, (long)Size.constructor-impl((long)(var74_205 << 32 | var76_213 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(2.3f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
                                    var74_205 = Float.floatToRawIntBits(18.0f);
                                    var76_213 = Float.floatToRawIntBits(18.0f);
                                    v13 = Offset.minus-MK-Hz9U((long)var67_76, (long)Offset.constructor-impl((long)(var74_205 << 32 | var76_213 & 0xFFFFFFFFL)));
                                    var74_205 = Float.floatToRawIntBits(36.0f);
                                    var76_213 = Float.floatToRawIntBits(36.0f);
                                    DrawScope.drawArc-yD3GUKo$default((DrawScope)var2_6, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)0xFFF4EFFFL), (float)(var59_115 * 0.8f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)(-var9_16 * 360.0f + 120.0f), (float)50.0f, (boolean)false, (long)v13, (long)Size.constructor-impl((long)(var74_205 << 32 | var76_213 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(1.2f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)832, null);
                                    var74_205 = Float.floatToRawIntBits(-8.0f);
                                    var76_213 = Float.floatToRawIntBits(-8.0f);
                                    FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var2_6, Offset.plus-MK-Hz9U((long)var67_76, (long)Offset.constructor-impl((long)(var74_205 << 32 | var76_213 & 0xFFFFFFFFL))), var69_182, var59_115, 3.8f);
                                }
                                var58_102 = Float.floatToRawIntBits(128.0f);
                                var60_130 = Float.floatToRawIntBits(219.0f);
                                FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var2_6, Offset.constructor-impl((long)(var58_102 << 32 | var60_130 & 0xFFFFFFFFL)), ColorKt.Color((long)4291539711L), 0.3f + FrameThemeEffectsKt.fade(var8_37) * 0.6f, 4.0f);
                                ** break;
lbl551:
                                // 1 sources

                                break;
                            }
                            case 15: {
                                var54_87 = 2;
                                var52_193 = 0L;
                                var8_38 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                var52_193 = ColorKt.Color((long)0xFFFFC1CCL);
                                FrameThemeEffectsKt.swordSlash-mxwnekA((DrawScope)var2_6, var8_38, var52_193);
                                FrameThemeEffectsKt.ribbons-OoHUuok((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, phase, ColorKt.Color((long)4293278544L), ColorKt.Color((long)4294932357L), true);
                                ** break;
lbl561:
                                // 1 sources

                                break;
                            }
                            case 11: {
                                var11_54 = 8;
                                var9_20 = false;
                                var54_88 = ColorKt.Color((long)4292317695L);
                                var52_194 = ColorKt.Color((long)4288302591L);
                                var8_39 = phase;
                                var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                FrameThemeEffectsKt.ribbons-OoHUuok((DrawScope)var2_6, var8_39, var52_194, var54_88, false);
                                var8_39 = phase;
                                var52_195 = var2_6 = $this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240;
                                var53_65 = var8_39 * 360.0f;
                                var60_131 = Float.floatToRawIntBits(128.0f);
                                var62_140 = Float.floatToRawIntBits(23.0f);
                                var54_88 = Offset.constructor-impl((long)(var60_131 << 32 | var62_140 & 0xFFFFFFFFL));
                                var11_55 = var52_195;
                                var59_116 = var11_55.getDrawContext();
                                var61_180 = var59_116.getSize-NH-jbRc();
                                var59_116.getCanvas().save();
                                try {
                                    var63_147 = var59_116.getTransform();
                                    var63_147.rotate-Uv8p0NA(var53_65, var54_88);
                                    var65_71 = var11_55;
                                    var73_214 = Float.floatToRawIntBits(128.0f);
                                    var75_186 = Float.floatToRawIntBits(23.0f);
                                    DrawScope.drawCircle-VaOC9Bg$default((DrawScope)var65_71, (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4292260351L), (float)0.25f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (float)16.0f, (long)Offset.constructor-impl((long)(var73_214 << 32 | var75_186 & 0xFFFFFFFFL)), (float)0.0f, (DrawStyle)((DrawStyle)new Stroke(0.7f, 0.0f, 0, 0, null, 30, null)), null, (int)0, (int)104, null);
                                    var68_160 = 0;
                                    while (var68_160 < 3) {
                                        var69_183 = var68_160++;
                                        var71_203 = (float)((double)((float)var69_183 / 3.0f) * 3.141592653589793 * 2.0);
                                        var72_167 = 128.0f + (float)Math.cos(var71_203) * 16.0f;
                                        var77_207 = 23.0f + (float)Math.sin(var71_203) * 16.0f;
                                        var79_209 = var72_167;
                                        var80_215 = var77_207;
                                        var82_216 = Float.floatToRawIntBits(var79_209);
                                        var84_217 = Float.floatToRawIntBits(var80_215);
                                        FrameThemeEffectsKt.glint-a8Bkb0Q((DrawScope)var65_71, Offset.constructor-impl((long)(var82_216 << 32 | var84_217 & 0xFFFFFFFFL)), ColorKt.Color((long)4293314559L), 0.75f, 2.0f);
                                    }
                                    break;
                                }
                                finally {
                                    var59_116.getCanvas().restore();
                                    var59_116.setSize-uvyYCjk(var61_180);
                                }
                            }
                            case 16: {
                                FrameThemeEffectsKt.petals-9LQNqLg((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, phase, ColorKt.Color((long)4292534995L), true);
                                ** break;
lbl607:
                                // 1 sources

                                break;
                            }
                            case 12: {
                                FrameThemeEffectsKt.fire-0YGnOg8((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, phase, ColorKt.Color((long)4281355258L), ColorKt.Color((long)4289102335L));
                                FrameThemeEffectsKt.shadowWisps((DrawScope)$this$FrameThemeEffects_u24lambda_u242_u240_u240_u240_u240_u240, phase);
                                ** break;
lbl612:
                                // 1 sources

                                break;
                            }
                            case 3: {
                                FrameThemeEffectsKt.moonlight((DrawScope)var3_9, (float)var0_1);
                                break;
                            }
                            ** default:
lbl617:
                            // 1 sources

                            break;
                        }
                    }
                    finally {
                        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                        $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                    }
                }
                catch (Throwable var0_3) {
                    var1_5.getDrawContext().getTransform().translate((float)(-left$iv), -top$iv);
                    throw var0_3;
                }
                $this$translate$iv.getDrawContext().getTransform().translate((float)(-left$iv), -top$iv);
            }
            finally {
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            }
        }
        finally {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit FrameThemeEffects$lambda$3(String $frame, boolean $animated, Modifier $modifier, State $sharedClock, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        FrameThemeEffectsKt.FrameThemeEffects($frame, (boolean)var1_1, (Modifier)var2_2, (State<Float>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

