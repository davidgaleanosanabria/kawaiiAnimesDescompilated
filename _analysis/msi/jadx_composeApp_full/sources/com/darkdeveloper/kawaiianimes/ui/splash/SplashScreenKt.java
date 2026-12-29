package com.darkdeveloper.kawaiianimes.ui.splash;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_notMobileKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowStyle;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.compose.resources.ImageResourcesKt;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: SplashScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a_\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\tH\u0007b\u0002\b\u000fb\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012¢\u0006\u0002\u0010\u000e\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\tX\u008a\u0084\u0002"}, d2 = {"ArtworkIntroDurationMillis", "", "WordmarkLetterStops", "", "SplashScreen", "", "onSplashFinished", "Lkotlin/Function0;", "isAppReady", "", "isChristmasSeason", "startAnimation", "snowEnabled", "animatedSnow", "(Lkotlin/jvm/functions/Function0;ZZZZZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "introFinished", "navigationRequested", "idlePhase", "", "glowPhase", "robotOrbitAngle", "robotMotionBlend", "wordmarkSettled", "showShine"})
@SourceDebugExtension({"SMAP\nSplashScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 14 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 15 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,581:1\n75#2:582\n1#3:583\n142#4:584\n142#4:585\n142#4:682\n142#4:683\n142#4:684\n142#4:856\n142#4:858\n142#4:860\n142#4:862\n142#4:864\n142#4:903\n1047#5,6:586\n1047#5,6:592\n1047#5,6:598\n1047#5,6:604\n1047#5,6:610\n1047#5,6:616\n1047#5,6:622\n1047#5,6:628\n1047#5,6:634\n1047#5,6:640\n1047#5,6:646\n1047#5,6:652\n1047#5,6:658\n1047#5,6:664\n1047#5,6:670\n1047#5,6:676\n1047#5,6:685\n1047#5,6:691\n1047#5,6:697\n1047#5,6:735\n1047#5,6:897\n1047#5,6:936\n1047#5,6:974\n1047#5,6:980\n1047#5,6:986\n1047#5,6:996\n1047#5,6:1033\n1047#5,6:1039\n1047#5,6:1045\n70#6:703\n67#6,9:704\n77#6:744\n70#6:865\n68#6,8:866\n70#6:942\n67#6,9:943\n77#6:995\n70#6:1002\n68#6,8:1003\n77#6:1054\n77#6:1062\n81#7,6:713\n88#7,6:728\n96#7:743\n81#7,6:874\n88#7,6:889\n81#7,6:914\n88#7,6:929\n81#7,6:952\n88#7,6:967\n96#7:994\n81#7,6:1011\n88#7,6:1026\n96#7:1053\n96#7:1057\n96#7:1061\n402#8,9:719\n411#8:734\n412#8,2:741\n402#8,9:880\n411#8:895\n402#8,9:920\n411#8:935\n402#8,9:958\n411#8:973\n412#8,2:992\n402#8,9:1017\n411#8:1032\n412#8,2:1051\n412#8,2:1055\n412#8,2:1059\n85#9:745\n117#9,2:746\n85#9:748\n117#9,2:749\n85#9:751\n85#9:752\n85#9:753\n85#9:754\n85#9:755\n85#9:756\n57#10:757\n61#10:760\n61#10:763\n57#10:766\n57#10:769\n61#10:777\n57#10:797\n57#10:800\n61#10:808\n57#10:823\n61#10:831\n60#11:758\n70#11:761\n70#11:764\n60#11:767\n60#11:770\n70#11:778\n60#11:798\n60#11:801\n70#11:809\n60#11:824\n70#11:832\n23#12:759\n23#12:762\n23#12:765\n23#12:768\n23#12:771\n23#12:779\n23#12:799\n23#12:802\n23#12:810\n23#12:825\n23#12:833\n212#13,5:772\n217#13,3:780\n260#13,14:783\n212#13,5:803\n217#13,3:811\n260#13,9:814\n212#13,5:826\n217#13,3:834\n260#13,14:837\n270#13,4:851\n82#14:855\n82#14:857\n82#14:859\n82#14:861\n82#14:863\n82#14:896\n87#15:904\n84#15,9:905\n94#15:1058\n*S KotlinDebug\n*F\n+ 1 SplashScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/splash/SplashScreenKt\n*L\n111#1:582\n112#1:584\n113#1:585\n294#1:682\n295#1:683\n296#1:684\n320#1:856\n322#1:858\n325#1:860\n327#1:862\n333#1:864\n363#1:903\n118#1:586,6\n119#1:592,6\n120#1:598,6\n121#1:604,6\n122#1:610,6\n123#1:616,6\n124#1:622,6\n125#1:628,6\n126#1:634,6\n127#1:640,6\n128#1:646,6\n129#1:652,6\n130#1:658,6\n135#1:664,6\n248#1:670,6\n260#1:676,6\n299#1:685,6\n305#1:691,6\n306#1:697,6\n314#1:735,6\n344#1:897,6\n369#1:936,6\n400#1:974,6\n431#1:980,6\n455#1:986,6\n490#1:996,6\n513#1:1033,6\n531#1:1039,6\n553#1:1045,6\n308#1:703\n308#1:704,9\n308#1:744\n336#1:865\n336#1:866,8\n365#1:942\n365#1:943,9\n365#1:995\n485#1:1002\n485#1:1003,8\n485#1:1054\n336#1:1062\n308#1:713,6\n308#1:728,6\n308#1:743\n336#1:874,6\n336#1:889,6\n361#1:914,6\n361#1:929,6\n365#1:952,6\n365#1:967,6\n365#1:994\n485#1:1011,6\n485#1:1026,6\n485#1:1053\n361#1:1057\n336#1:1061\n308#1:719,9\n308#1:734\n308#1:741,2\n336#1:880,9\n336#1:895\n361#1:920,9\n361#1:935\n365#1:958,9\n365#1:973\n365#1:992,2\n485#1:1017,9\n485#1:1032\n485#1:1051,2\n361#1:1055,2\n336#1:1059,2\n129#1:745\n129#1:746,2\n130#1:748\n130#1:749,2\n267#1:751\n276#1:752\n285#1:753\n299#1:754\n305#1:755\n306#1:756\n471#1:757\n473#1:760\n525#1:763\n533#1:766\n534#1:769\n532#1:777\n554#1:797\n555#1:800\n556#1:808\n561#1:823\n560#1:831\n471#1:758\n473#1:761\n525#1:764\n533#1:767\n534#1:770\n532#1:778\n554#1:798\n555#1:801\n556#1:809\n561#1:824\n560#1:832\n471#1:759\n473#1:762\n525#1:765\n533#1:768\n534#1:771\n532#1:779\n554#1:799\n555#1:802\n556#1:810\n561#1:825\n560#1:833\n532#1:772,5\n532#1:780,3\n532#1:783,14\n556#1:803,5\n556#1:811,3\n556#1:814,9\n560#1:826,5\n560#1:834,3\n560#1:837,14\n556#1:851,4\n320#1:855\n322#1:857\n325#1:859\n327#1:861\n329#1:863\n343#1:896\n361#1:904\n361#1:905,9\n361#1:1058\n*E\n"})
public final class SplashScreenKt {
    private static final int ArtworkIntroDurationMillis = 1050;
    private static final float[] WordmarkLetterStops = {0.0f, 0.129f, 0.229f, 0.338f, 0.431f, 0.472f, 0.506f, 0.616f, 0.71f, 0.749f, 0.854f, 0.936f, 1.0f};

    private static final Unit SplashScreen$lambda$35(Function0 $onSplashFinished, boolean $isAppReady, boolean $isChristmasSeason, boolean $startAnimation, boolean $snowEnabled, boolean $animatedSnow, int $$changed, int $$default, Composer $composer, int $force) {
        SplashScreen($onSplashFinished, $isAppReady, $isChristmasSeason, $startAnimation, $snowEnabled, $animatedSnow, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x029b  */
    /* JADX WARN: Code duplicated, block: B:102:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:105:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:106:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:109:0x030b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0323  */
    /* JADX WARN: Code duplicated, block: B:113:0x0343  */
    /* JADX WARN: Code duplicated, block: B:114:0x035b  */
    /* JADX WARN: Code duplicated, block: B:117:0x037b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0392  */
    /* JADX WARN: Code duplicated, block: B:121:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:122:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:125:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:126:0x0401  */
    /* JADX WARN: Code duplicated, block: B:129:0x0421  */
    /* JADX WARN: Code duplicated, block: B:130:0x0439  */
    /* JADX WARN: Code duplicated, block: B:133:0x0459  */
    /* JADX WARN: Code duplicated, block: B:134:0x0470  */
    /* JADX WARN: Code duplicated, block: B:137:0x0490  */
    /* JADX WARN: Code duplicated, block: B:138:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:141:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:142:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:145:0x0500  */
    /* JADX WARN: Code duplicated, block: B:146:0x0504  */
    /* JADX WARN: Code duplicated, block: B:149:0x058d  */
    /* JADX WARN: Code duplicated, block: B:151:0x0598  */
    /* JADX WARN: Code duplicated, block: B:155:0x060d  */
    /* JADX WARN: Code duplicated, block: B:157:0x0618  */
    /* JADX WARN: Code duplicated, block: B:161:0x0664  */
    /* JADX WARN: Code duplicated, block: B:162:0x0668  */
    /* JADX WARN: Code duplicated, block: B:165:0x0672  */
    /* JADX WARN: Code duplicated, block: B:166:0x0676  */
    /* JADX WARN: Code duplicated, block: B:169:0x0688  */
    /* JADX WARN: Code duplicated, block: B:171:0x0693  */
    /* JADX WARN: Code duplicated, block: B:175:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:176:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:179:0x0801  */
    /* JADX WARN: Code duplicated, block: B:180:0x081b  */
    /* JADX WARN: Code duplicated, block: B:183:0x083b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0855  */
    /* JADX WARN: Code duplicated, block: B:187:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:190:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:191:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:194:0x098a  */
    /* JADX WARN: Code duplicated, block: B:197:0x0996  */
    /* JADX WARN: Code duplicated, block: B:201:0x0a1e  */
    /* JADX WARN: Code duplicated, block: B:206:0x0a2b  */
    /* JADX WARN: Code duplicated, block: B:210:0x0a50  */
    /* JADX WARN: Code duplicated, block: B:213:0x0a62  */
    /* JADX WARN: Code duplicated, block: B:216:0x0a7a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077  */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:55:0x0110  */
    /* JADX WARN: Code duplicated, block: B:59:0x0121  */
    /* JADX WARN: Code duplicated, block: B:60:0x0125  */
    /* JADX WARN: Code duplicated, block: B:63:0x0132  */
    /* JADX WARN: Code duplicated, block: B:65:0x0140  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0151  */
    /* JADX WARN: Code duplicated, block: B:72:0x015a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0164  */
    /* JADX WARN: Code duplicated, block: B:78:0x016e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0180  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:93:0x022b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0243  */
    /* JADX WARN: Code duplicated, block: B:97:0x0263  */
    /* JADX WARN: Code duplicated, block: B:98:0x027b  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1107752759, startOffset = 4388, endOffset = 27675)
    @Composable
    public static final void SplashScreen(Function0<Unit> function0, boolean isAppReady, boolean isChristmasSeason, boolean startAnimation, boolean snowEnabled, boolean animatedSnow, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        String appName;
        float initialOffsetPx;
        float overshootOffsetPx;
        Object it$iv;
        Object obj;
        Animatable artworkAlpha;
        Object it$iv2;
        Object obj2;
        Animatable artworkScale;
        Object it$iv3;
        Object obj3;
        Animatable artworkOffset;
        Object it$iv4;
        Object obj4;
        Animatable artworkRotation;
        Object it$iv5;
        Object obj5;
        Animatable haloScale;
        Object it$iv6;
        Object obj6;
        Animatable robotReveal;
        Object it$iv7;
        Object obj7;
        Animatable robotFlightProgress;
        Object it$iv8;
        Object obj8;
        Animatable hologramReveal;
        Object it$iv9;
        Object obj9;
        Animatable wordmarkProgress;
        Object it$iv10;
        Object obj10;
        Animatable shinePosition;
        Object it$iv11;
        Object obj11;
        Animatable idleBlend;
        Object it$iv12;
        Object obj12;
        MutableState introFinished$delegate;
        Object it$iv13;
        Object obj13;
        MutableState navigationRequested$delegate;
        Boolean boolValueOf;
        boolean z2;
        boolean invalid$iv;
        Object obj14;
        Boolean boolValueOf2;
        boolean invalid$iv2;
        Object obj15;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        boolean z3;
        boolean z4;
        boolean invalid$iv3;
        Object obj16;
        Object objRememberedValue;
        Object obj17;
        Object it$iv14;
        Object obj18;
        Object it$iv15;
        Object obj19;
        Function0 factory$iv$iv$iv;
        Modifier modifierWindowInsetsPadding;
        boolean z5;
        boolean invalid$iv4;
        Object obj20;
        boolean z6;
        int i8;
        int i9;
        Intrinsics.checkNotNullParameter(function0, "onSplashFinished");
        Composer $composer2 = $composer.startRestartGroup(-1107752759);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(isAppReady) ? 32 : 16;
            }
            if ((i & 4) != 0) {
                if (($changed & 384) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(isChristmasSeason)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                }
                if ((i & 8) != 0) {
                    if (($changed & 3072) == 0) {
                        i6 = $dirty;
                        if ($composer2.changed(startAnimation)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                    }
                    if (($changed & 24576) == 0) {
                        int i10 = $dirty;
                        if ((i & 16) == 0 || !$composer2.changed(snowEnabled)) {
                            i9 = 8192;
                        } else {
                            i9 = 16384;
                        }
                        $dirty = i10 | i9;
                    }
                    if (($changed & 196608) == 0) {
                        int i11 = $dirty;
                        if ((i & 32) == 0 || !$composer2.changed(animatedSnow)) {
                            i8 = 65536;
                        } else {
                            i8 = 131072;
                        }
                        $dirty = i11 | i8;
                    }
                    if (($dirty & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        $composer2.skipToGroupEnd();
                    } else {
                        $composer2.startDefaults();
                        if (($changed & 1) != 0 || $composer2.getDefaultsInvalid()) {
                            if ((i & 2) != 0) {
                                isAppReady = true;
                            }
                            if ((i & 4) != 0) {
                                isChristmasSeason = false;
                            }
                            if ((i & 8) != 0) {
                                startAnimation = true;
                            }
                            if ((i & 16) != 0) {
                                snowEnabled = isChristmasSeason;
                                $dirty &= -57345;
                            }
                            if ((i & 32) != 0) {
                                animatedSnow = snowEnabled;
                                $dirty &= -458753;
                            }
                        } else {
                            $composer2.skipToGroupEnd();
                            if ((i & 16) != 0) {
                                $dirty &= -57345;
                            }
                            if ((i & 32) != 0) {
                                $dirty &= -458753;
                            }
                        }
                        $composer2.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1107752759, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreen (SplashScreen.kt:108)");
                        }
                        appName = StringResourcesKt.stringResource(String0_commonMainKt.getCd_app_logo(Res.string.INSTANCE), $composer2, 0);
                        CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
                        Density density = (Density) $composer2.consume(this_$iv);
                        initialOffsetPx = density.toPx-0680j_4(Dp.constructor-impl(52.0f));
                        overshootOffsetPx = density.toPx-0680j_4(Dp.constructor-impl(-7.0f));
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = AnimatableKt.Animatable$default(0.1f, 0.0f, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv);
                            obj = value$iv;
                        } else {
                            obj = it$iv;
                        }
                        artworkAlpha = (Animatable) obj;
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv2 = AnimatableKt.Animatable$default(0.72f, 0.0f, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv2);
                            obj2 = value$iv2;
                        } else {
                            obj2 = it$iv2;
                        }
                        artworkScale = (Animatable) obj2;
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv3 = AnimatableKt.Animatable$default(initialOffsetPx, 0.0f, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv3);
                            obj3 = value$iv3;
                        } else {
                            obj3 = it$iv3;
                        }
                        artworkOffset = (Animatable) obj3;
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv4 = AnimatableKt.Animatable$default(-2.5f, 0.0f, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv4);
                            obj4 = value$iv4;
                        } else {
                            obj4 = it$iv4;
                        }
                        artworkRotation = (Animatable) obj4;
                        it$iv5 = $composer2.rememberedValue();
                        if (it$iv5 == Composer.Companion.getEmpty()) {
                            Object value$iv5 = AnimatableKt.Animatable$default(0.64f, 0.0f, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv5);
                            obj5 = value$iv5;
                        } else {
                            obj5 = it$iv5;
                        }
                        haloScale = (Animatable) obj5;
                        it$iv6 = $composer2.rememberedValue();
                        if (it$iv6 == Composer.Companion.getEmpty()) {
                            Object value$iv6 = AnimatableKt.Animatable$default(0.08f, 0.0f, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv6);
                            obj6 = value$iv6;
                        } else {
                            obj6 = it$iv6;
                        }
                        robotReveal = (Animatable) obj6;
                        it$iv7 = $composer2.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            Object value$iv7 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv7);
                            obj7 = value$iv7;
                        } else {
                            obj7 = it$iv7;
                        }
                        robotFlightProgress = (Animatable) obj7;
                        it$iv8 = $composer2.rememberedValue();
                        if (it$iv8 == Composer.Companion.getEmpty()) {
                            Object value$iv8 = AnimatableKt.Animatable$default(0.05f, 0.0f, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv8);
                            obj8 = value$iv8;
                        } else {
                            obj8 = it$iv8;
                        }
                        hologramReveal = (Animatable) obj8;
                        it$iv9 = $composer2.rememberedValue();
                        if (it$iv9 == Composer.Companion.getEmpty()) {
                            Object value$iv9 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv9);
                            obj9 = value$iv9;
                        } else {
                            obj9 = it$iv9;
                        }
                        wordmarkProgress = (Animatable) obj9;
                        it$iv10 = $composer2.rememberedValue();
                        if (it$iv10 == Composer.Companion.getEmpty()) {
                            Object value$iv10 = AnimatableKt.Animatable$default(-0.25f, 0.0f, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv10);
                            obj10 = value$iv10;
                        } else {
                            obj10 = it$iv10;
                        }
                        shinePosition = (Animatable) obj10;
                        it$iv11 = $composer2.rememberedValue();
                        if (it$iv11 == Composer.Companion.getEmpty()) {
                            Object value$iv11 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv11);
                            obj11 = value$iv11;
                        } else {
                            obj11 = it$iv11;
                        }
                        idleBlend = (Animatable) obj11;
                        it$iv12 = $composer2.rememberedValue();
                        if (it$iv12 == Composer.Companion.getEmpty()) {
                            Object value$iv12 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv12);
                            obj12 = value$iv12;
                        } else {
                            obj12 = it$iv12;
                        }
                        introFinished$delegate = (MutableState) obj12;
                        it$iv13 = $composer2.rememberedValue();
                        if (it$iv13 == Composer.Companion.getEmpty()) {
                            Object value$iv13 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv13);
                            obj13 = value$iv13;
                        } else {
                            obj13 = it$iv13;
                        }
                        navigationRequested$delegate = (MutableState) obj13;
                        boolValueOf = Boolean.valueOf(startAnimation);
                        if (($dirty & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2 | $composer2.changedInstance(artworkAlpha) | $composer2.changedInstance(artworkScale) | $composer2.changedInstance(artworkOffset) | $composer2.changed(initialOffsetPx) | $composer2.changed(overshootOffsetPx) | $composer2.changedInstance(artworkRotation) | $composer2.changedInstance(haloScale) | $composer2.changedInstance(robotReveal) | $composer2.changedInstance(robotFlightProgress) | $composer2.changedInstance(hologramReveal) | $composer2.changedInstance(wordmarkProgress) | $composer2.changedInstance(shinePosition);
                        Object it$iv16 = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv16 == Composer.Companion.getEmpty()) {
                            Object value$iv14 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                            boolValueOf = boolValueOf;
                            $composer2.updateRememberedValue(value$iv14);
                            obj14 = value$iv14;
                        } else {
                            obj14 = it$iv16;
                        }
                        EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj14, $composer2, 14 & ($dirty >> 9));
                        boolValueOf2 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                        invalid$iv2 = $composer2.changedInstance(idleBlend);
                        Object it$iv17 = $composer2.rememberedValue();
                        if (!invalid$iv2 || it$iv17 == Composer.Companion.getEmpty()) {
                            Object value$iv15 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                            boolValueOf2 = boolValueOf2;
                            $composer2.updateRememberedValue(value$iv15);
                            obj15 = value$iv15;
                        } else {
                            obj15 = it$iv17;
                        }
                        EffectsKt.LaunchedEffect(boolValueOf2, (Function2) obj15, $composer2, 0);
                        boolValueOf3 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                        boolValueOf4 = Boolean.valueOf(isAppReady);
                        if (($dirty & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (($dirty & 14) == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv3 = z3 | z4;
                        Object it$iv18 = $composer2.rememberedValue();
                        if (!invalid$iv3 || it$iv18 == Composer.Companion.getEmpty()) {
                            Object value$iv16 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                            boolValueOf3 = boolValueOf3;
                            boolValueOf4 = boolValueOf4;
                            $composer2.updateRememberedValue(value$iv16);
                            obj16 = value$iv16;
                        } else {
                            obj16 = it$iv18;
                        }
                        EffectsKt.LaunchedEffect(boolValueOf3, boolValueOf4, (Function2) obj16, $composer2, 112 & $dirty);
                        InfiniteTransition idleTransition = InfiniteTransitionKt.rememberInfiniteTransition("splash-idle", $composer2, 6, 0);
                        State idlePhase$delegate = InfiniteTransitionKt.animateFloat(idleTransition, -1.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1450, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "mascot-float", $composer2, 24960 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                        State glowPhase$delegate = InfiniteTransitionKt.animateFloat(idleTransition, 0.82f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1100, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "brand-glow", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                        State robotOrbitAngle$delegate = InfiniteTransitionKt.animateFloat(idleTransition, 0.0f, 6.2831855f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2800, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Restart, 0L, 4, (Object) null), "robot-orbit", $composer2, 24624 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                        float idleAmplitudePx = density.toPx-0680j_4(Dp.constructor-impl(4.0f));
                        float robotAmplitudeX = density.toPx-0680j_4(Dp.constructor-impl(5.0f));
                        float robotAmplitudeY = density.toPx-0680j_4(Dp.constructor-impl(7.0f));
                        objRememberedValue = $composer2.rememberedValue();
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                            Object value$iv17 = SnapshotStateKt.derivedStateOf(() -> {
                                return SplashScreen$lambda$28$0(r0, r1);
                            });
                            $composer2.updateRememberedValue(value$iv17);
                            obj17 = value$iv17;
                        } else {
                            obj17 = objRememberedValue;
                        }
                        State robotMotionBlend$delegate = (State) obj17;
                        it$iv14 = $composer2.rememberedValue();
                        if (it$iv14 == Composer.Companion.getEmpty()) {
                            Object value$iv18 = SnapshotStateKt.derivedStateOf(() -> {
                                return SplashScreen$lambda$30$0(r0);
                            });
                            $composer2.updateRememberedValue(value$iv18);
                            obj18 = value$iv18;
                        } else {
                            obj18 = it$iv14;
                        }
                        State wordmarkSettled$delegate = (State) obj18;
                        it$iv15 = $composer2.rememberedValue();
                        if (it$iv15 == Composer.Companion.getEmpty()) {
                            Object value$iv19 = SnapshotStateKt.derivedStateOf(() -> {
                                return SplashScreen$lambda$32$0(r0);
                            });
                            $composer2.updateRememberedValue(value$iv19);
                            obj19 = value$iv19;
                        } else {
                            obj19 = it$iv15;
                        }
                        State showShine$delegate = (State) obj19;
                        Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.Companion.getBlack-0d7_KjU(), (Shape) null, 2, (Object) null);
                        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                        BoxScope $this$SplashScreen_u24lambda_u2434 = BoxScopeInstance.INSTANCE;
                        Alignment center = Alignment.Companion.getCenter();
                        modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), WindowInsets_notMobileKt.getSafeDrawing(WindowInsets.Companion, $composer2, 6));
                        z5 = true;
                        invalid$iv4 = $composer2.changed(appName);
                        Object it$iv19 = $composer2.rememberedValue();
                        if (!invalid$iv4 || it$iv19 == Composer.Companion.getEmpty()) {
                            Object value$iv20 = (v1) -> {
                                return SplashScreen$lambda$34$0$0(r0, v1);
                            };
                            modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                            z5 = true;
                            $composer2.updateRememberedValue(value$iv20);
                            obj20 = value$iv20;
                        } else {
                            obj20 = it$iv19;
                        }
                        boolean z7 = isChristmasSeason;
                        BoxWithConstraintsKt.BoxWithConstraints(SemanticsModifierKt.semantics(modifierWindowInsetsPadding, z5, (Function1) obj20), center, false, ComposableLambdaKt.rememberComposableLambda(-1022703963, true, (v22, v23, v24) -> {
                            return SplashScreen$lambda$34$1(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, v22, v23, v24);
                        }, $composer2, 54), $composer2, 3120, 4);
                        ChristmasSnowStyle christmasSnowStyle = ChristmasSnowStyle.Splash;
                        Modifier modifierMatchParentSize = $this$SplashScreen_u24lambda_u2434.matchParentSize(Modifier.Companion);
                        if (!isChristmasSeason && snowEnabled && startAnimation) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        ChristmasSnowKt.ChristmasSnowLayer(christmasSnowStyle, modifierMatchParentSize, z6, animatedSnow, $composer2, 6 | (7168 & ($dirty >> 6)), 0);
                        $composer2.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        boolean z8 = isAppReady;
                        boolean z9 = isChristmasSeason;
                        boolean z10 = startAnimation;
                        boolean z11 = snowEnabled;
                        boolean z12 = animatedSnow;
                        scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                            return SplashScreen$lambda$35(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 3072;
                $dirty = i6 | i7;
                if (($changed & 24576) == 0) {
                    int i12 = $dirty;
                    if ((i & 16) == 0) {
                        i9 = 8192;
                    } else {
                        i9 = 8192;
                    }
                    $dirty = i12 | i9;
                }
                if (($changed & 196608) == 0) {
                    int i13 = $dirty;
                    if ((i & 32) == 0) {
                        i8 = 65536;
                    } else {
                        i8 = 65536;
                    }
                    $dirty = i13 | i8;
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 2) != 0) {
                            isAppReady = true;
                        }
                        if ((i & 4) != 0) {
                            isChristmasSeason = false;
                        }
                        if ((i & 8) != 0) {
                            startAnimation = true;
                        }
                        if ((i & 16) != 0) {
                            snowEnabled = isChristmasSeason;
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            animatedSnow = snowEnabled;
                            $dirty &= -458753;
                        }
                    } else {
                        if ((i & 2) != 0) {
                            isAppReady = true;
                        }
                        if ((i & 4) != 0) {
                            isChristmasSeason = false;
                        }
                        if ((i & 8) != 0) {
                            startAnimation = true;
                        }
                        if ((i & 16) != 0) {
                            snowEnabled = isChristmasSeason;
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            animatedSnow = snowEnabled;
                            $dirty &= -458753;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1107752759, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreen (SplashScreen.kt:108)");
                    }
                    appName = StringResourcesKt.stringResource(String0_commonMainKt.getCd_app_logo(Res.string.INSTANCE), $composer2, 0);
                    CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalDensity();
                    Density density2 = (Density) $composer2.consume(this_$iv2);
                    initialOffsetPx = density2.toPx-0680j_4(Dp.constructor-impl(52.0f));
                    overshootOffsetPx = density2.toPx-0680j_4(Dp.constructor-impl(-7.0f));
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv21 = AnimatableKt.Animatable$default(0.1f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv21);
                        obj = value$iv21;
                    } else {
                        obj = it$iv;
                    }
                    artworkAlpha = (Animatable) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv22 = AnimatableKt.Animatable$default(0.72f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv22);
                        obj2 = value$iv22;
                    } else {
                        obj2 = it$iv2;
                    }
                    artworkScale = (Animatable) obj2;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv23 = AnimatableKt.Animatable$default(initialOffsetPx, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv23);
                        obj3 = value$iv23;
                    } else {
                        obj3 = it$iv3;
                    }
                    artworkOffset = (Animatable) obj3;
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv24 = AnimatableKt.Animatable$default(-2.5f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv24);
                        obj4 = value$iv24;
                    } else {
                        obj4 = it$iv4;
                    }
                    artworkRotation = (Animatable) obj4;
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv25 = AnimatableKt.Animatable$default(0.64f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv25);
                        obj5 = value$iv25;
                    } else {
                        obj5 = it$iv5;
                    }
                    haloScale = (Animatable) obj5;
                    it$iv6 = $composer2.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv26 = AnimatableKt.Animatable$default(0.08f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv26);
                        obj6 = value$iv26;
                    } else {
                        obj6 = it$iv6;
                    }
                    robotReveal = (Animatable) obj6;
                    it$iv7 = $composer2.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv27 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv27);
                        obj7 = value$iv27;
                    } else {
                        obj7 = it$iv7;
                    }
                    robotFlightProgress = (Animatable) obj7;
                    it$iv8 = $composer2.rememberedValue();
                    if (it$iv8 == Composer.Companion.getEmpty()) {
                        Object value$iv28 = AnimatableKt.Animatable$default(0.05f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv28);
                        obj8 = value$iv28;
                    } else {
                        obj8 = it$iv8;
                    }
                    hologramReveal = (Animatable) obj8;
                    it$iv9 = $composer2.rememberedValue();
                    if (it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv29 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv29);
                        obj9 = value$iv29;
                    } else {
                        obj9 = it$iv9;
                    }
                    wordmarkProgress = (Animatable) obj9;
                    it$iv10 = $composer2.rememberedValue();
                    if (it$iv10 == Composer.Companion.getEmpty()) {
                        Object value$iv110 = AnimatableKt.Animatable$default(-0.25f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv110);
                        obj10 = value$iv110;
                    } else {
                        obj10 = it$iv10;
                    }
                    shinePosition = (Animatable) obj10;
                    it$iv11 = $composer2.rememberedValue();
                    if (it$iv11 == Composer.Companion.getEmpty()) {
                        Object value$iv111 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv111);
                        obj11 = value$iv111;
                    } else {
                        obj11 = it$iv11;
                    }
                    idleBlend = (Animatable) obj11;
                    it$iv12 = $composer2.rememberedValue();
                    if (it$iv12 == Composer.Companion.getEmpty()) {
                        Object value$iv112 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv112);
                        obj12 = value$iv112;
                    } else {
                        obj12 = it$iv12;
                    }
                    introFinished$delegate = (MutableState) obj12;
                    it$iv13 = $composer2.rememberedValue();
                    if (it$iv13 == Composer.Companion.getEmpty()) {
                        Object value$iv113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv113);
                        obj13 = value$iv113;
                    } else {
                        obj13 = it$iv13;
                    }
                    navigationRequested$delegate = (MutableState) obj13;
                    boolValueOf = Boolean.valueOf(startAnimation);
                    if (($dirty & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2 | $composer2.changedInstance(artworkAlpha) | $composer2.changedInstance(artworkScale) | $composer2.changedInstance(artworkOffset) | $composer2.changed(initialOffsetPx) | $composer2.changed(overshootOffsetPx) | $composer2.changedInstance(artworkRotation) | $composer2.changedInstance(haloScale) | $composer2.changedInstance(robotReveal) | $composer2.changedInstance(robotFlightProgress) | $composer2.changedInstance(hologramReveal) | $composer2.changedInstance(wordmarkProgress) | $composer2.changedInstance(shinePosition);
                    Object it$iv110 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv114 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                        boolValueOf = boolValueOf;
                        $composer2.updateRememberedValue(value$iv114);
                        obj14 = value$iv114;
                    } else {
                        Object value$iv115 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                        boolValueOf = boolValueOf;
                        $composer2.updateRememberedValue(value$iv115);
                        obj14 = value$iv115;
                    }
                    EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj14, $composer2, 14 & ($dirty >> 9));
                    boolValueOf2 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                    invalid$iv2 = $composer2.changedInstance(idleBlend);
                    Object it$iv111 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Object value$iv116 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                        boolValueOf2 = boolValueOf2;
                        $composer2.updateRememberedValue(value$iv116);
                        obj15 = value$iv116;
                    } else {
                        Object value$iv117 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                        boolValueOf2 = boolValueOf2;
                        $composer2.updateRememberedValue(value$iv117);
                        obj15 = value$iv117;
                    }
                    EffectsKt.LaunchedEffect(boolValueOf2, (Function2) obj15, $composer2, 0);
                    boolValueOf3 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                    boolValueOf4 = Boolean.valueOf(isAppReady);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (($dirty & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv3 = z3 | z4;
                    Object it$iv112 = $composer2.rememberedValue();
                    if (!invalid$iv3) {
                        Object value$iv118 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                        boolValueOf3 = boolValueOf3;
                        boolValueOf4 = boolValueOf4;
                        $composer2.updateRememberedValue(value$iv118);
                        obj16 = value$iv118;
                    } else {
                        Object value$iv119 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                        boolValueOf3 = boolValueOf3;
                        boolValueOf4 = boolValueOf4;
                        $composer2.updateRememberedValue(value$iv119);
                        obj16 = value$iv119;
                    }
                    EffectsKt.LaunchedEffect(boolValueOf3, boolValueOf4, (Function2) obj16, $composer2, 112 & $dirty);
                    InfiniteTransition idleTransition2 = InfiniteTransitionKt.rememberInfiniteTransition("splash-idle", $composer2, 6, 0);
                    State idlePhase$delegate2 = InfiniteTransitionKt.animateFloat(idleTransition2, -1.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1450, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "mascot-float", $composer2, 24960 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                    State glowPhase$delegate2 = InfiniteTransitionKt.animateFloat(idleTransition2, 0.82f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1100, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "brand-glow", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                    State robotOrbitAngle$delegate2 = InfiniteTransitionKt.animateFloat(idleTransition2, 0.0f, 6.2831855f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2800, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Restart, 0L, 4, (Object) null), "robot-orbit", $composer2, 24624 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                    float idleAmplitudePx2 = density2.toPx-0680j_4(Dp.constructor-impl(4.0f));
                    float robotAmplitudeX2 = density2.toPx-0680j_4(Dp.constructor-impl(5.0f));
                    float robotAmplitudeY2 = density2.toPx-0680j_4(Dp.constructor-impl(7.0f));
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv120 = SnapshotStateKt.derivedStateOf(() -> {
                            return SplashScreen$lambda$28$0(r0, r1);
                        });
                        $composer2.updateRememberedValue(value$iv120);
                        obj17 = value$iv120;
                    } else {
                        obj17 = objRememberedValue;
                    }
                    State robotMotionBlend$delegate2 = (State) obj17;
                    it$iv14 = $composer2.rememberedValue();
                    if (it$iv14 == Composer.Companion.getEmpty()) {
                        Object value$iv121 = SnapshotStateKt.derivedStateOf(() -> {
                            return SplashScreen$lambda$30$0(r0);
                        });
                        $composer2.updateRememberedValue(value$iv121);
                        obj18 = value$iv121;
                    } else {
                        obj18 = it$iv14;
                    }
                    State wordmarkSettled$delegate2 = (State) obj18;
                    it$iv15 = $composer2.rememberedValue();
                    if (it$iv15 == Composer.Companion.getEmpty()) {
                        Object value$iv122 = SnapshotStateKt.derivedStateOf(() -> {
                            return SplashScreen$lambda$32$0(r0);
                        });
                        $composer2.updateRememberedValue(value$iv122);
                        obj19 = value$iv122;
                    } else {
                        obj19 = it$iv15;
                    }
                    State showShine$delegate2 = (State) obj19;
                    Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.Companion.getBlack-0d7_KjU(), (Shape) null, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                    BoxScope $this$SplashScreen_u24lambda_u2435 = BoxScopeInstance.INSTANCE;
                    Alignment center2 = Alignment.Companion.getCenter();
                    modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), WindowInsets_notMobileKt.getSafeDrawing(WindowInsets.Companion, $composer2, 6));
                    z5 = true;
                    invalid$iv4 = $composer2.changed(appName);
                    Object it$iv113 = $composer2.rememberedValue();
                    if (!invalid$iv4) {
                        Object value$iv210 = (v1) -> {
                            return SplashScreen$lambda$34$0$0(r0, v1);
                        };
                        modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                        z5 = true;
                        $composer2.updateRememberedValue(value$iv210);
                        obj20 = value$iv210;
                    } else {
                        Object value$iv211 = (v1) -> {
                            return SplashScreen$lambda$34$0$0(r0, v1);
                        };
                        modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                        z5 = true;
                        $composer2.updateRememberedValue(value$iv211);
                        obj20 = value$iv211;
                    }
                    boolean z13 = isChristmasSeason;
                    BoxWithConstraintsKt.BoxWithConstraints(SemanticsModifierKt.semantics(modifierWindowInsetsPadding, z5, (Function1) obj20), center2, false, ComposableLambdaKt.rememberComposableLambda(-1022703963, true, (v22, v23, v24) -> {
                        return SplashScreen$lambda$34$1(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, v22, v23, v24);
                    }, $composer2, 54), $composer2, 3120, 4);
                    ChristmasSnowStyle christmasSnowStyle2 = ChristmasSnowStyle.Splash;
                    Modifier modifierMatchParentSize2 = $this$SplashScreen_u24lambda_u2435.matchParentSize(Modifier.Companion);
                    if (!isChristmasSeason) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    ChristmasSnowKt.ChristmasSnowLayer(christmasSnowStyle2, modifierMatchParentSize2, z6, animatedSnow, $composer2, 6 | (7168 & ($dirty >> 6)), 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    boolean z14 = isAppReady;
                    boolean z15 = isChristmasSeason;
                    boolean z16 = startAnimation;
                    boolean z17 = snowEnabled;
                    boolean z18 = animatedSnow;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return SplashScreen$lambda$35(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 384;
            $dirty = i4 | i5;
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(startAnimation)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                }
                if (($changed & 24576) == 0) {
                    int i14 = $dirty;
                    if ((i & 16) == 0) {
                        i9 = 8192;
                    } else {
                        i9 = 8192;
                    }
                    $dirty = i14 | i9;
                }
                if (($changed & 196608) == 0) {
                    int i15 = $dirty;
                    if ((i & 32) == 0) {
                        i8 = 65536;
                    } else {
                        i8 = 65536;
                    }
                    $dirty = i15 | i8;
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 2) != 0) {
                            isAppReady = true;
                        }
                        if ((i & 4) != 0) {
                            isChristmasSeason = false;
                        }
                        if ((i & 8) != 0) {
                            startAnimation = true;
                        }
                        if ((i & 16) != 0) {
                            snowEnabled = isChristmasSeason;
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            animatedSnow = snowEnabled;
                            $dirty &= -458753;
                        }
                    } else {
                        if ((i & 2) != 0) {
                            isAppReady = true;
                        }
                        if ((i & 4) != 0) {
                            isChristmasSeason = false;
                        }
                        if ((i & 8) != 0) {
                            startAnimation = true;
                        }
                        if ((i & 16) != 0) {
                            snowEnabled = isChristmasSeason;
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            animatedSnow = snowEnabled;
                            $dirty &= -458753;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1107752759, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreen (SplashScreen.kt:108)");
                    }
                    appName = StringResourcesKt.stringResource(String0_commonMainKt.getCd_app_logo(Res.string.INSTANCE), $composer2, 0);
                    CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalDensity();
                    Density density3 = (Density) $composer2.consume(this_$iv3);
                    initialOffsetPx = density3.toPx-0680j_4(Dp.constructor-impl(52.0f));
                    overshootOffsetPx = density3.toPx-0680j_4(Dp.constructor-impl(-7.0f));
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv212 = AnimatableKt.Animatable$default(0.1f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv212);
                        obj = value$iv212;
                    } else {
                        obj = it$iv;
                    }
                    artworkAlpha = (Animatable) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv213 = AnimatableKt.Animatable$default(0.72f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv213);
                        obj2 = value$iv213;
                    } else {
                        obj2 = it$iv2;
                    }
                    artworkScale = (Animatable) obj2;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv214 = AnimatableKt.Animatable$default(initialOffsetPx, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv214);
                        obj3 = value$iv214;
                    } else {
                        obj3 = it$iv3;
                    }
                    artworkOffset = (Animatable) obj3;
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv215 = AnimatableKt.Animatable$default(-2.5f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv215);
                        obj4 = value$iv215;
                    } else {
                        obj4 = it$iv4;
                    }
                    artworkRotation = (Animatable) obj4;
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv216 = AnimatableKt.Animatable$default(0.64f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv216);
                        obj5 = value$iv216;
                    } else {
                        obj5 = it$iv5;
                    }
                    haloScale = (Animatable) obj5;
                    it$iv6 = $composer2.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv217 = AnimatableKt.Animatable$default(0.08f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv217);
                        obj6 = value$iv217;
                    } else {
                        obj6 = it$iv6;
                    }
                    robotReveal = (Animatable) obj6;
                    it$iv7 = $composer2.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv218 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv218);
                        obj7 = value$iv218;
                    } else {
                        obj7 = it$iv7;
                    }
                    robotFlightProgress = (Animatable) obj7;
                    it$iv8 = $composer2.rememberedValue();
                    if (it$iv8 == Composer.Companion.getEmpty()) {
                        Object value$iv219 = AnimatableKt.Animatable$default(0.05f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv219);
                        obj8 = value$iv219;
                    } else {
                        obj8 = it$iv8;
                    }
                    hologramReveal = (Animatable) obj8;
                    it$iv9 = $composer2.rememberedValue();
                    if (it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv220 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv220);
                        obj9 = value$iv220;
                    } else {
                        obj9 = it$iv9;
                    }
                    wordmarkProgress = (Animatable) obj9;
                    it$iv10 = $composer2.rememberedValue();
                    if (it$iv10 == Composer.Companion.getEmpty()) {
                        Object value$iv1110 = AnimatableKt.Animatable$default(-0.25f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1110);
                        obj10 = value$iv1110;
                    } else {
                        obj10 = it$iv10;
                    }
                    shinePosition = (Animatable) obj10;
                    it$iv11 = $composer2.rememberedValue();
                    if (it$iv11 == Composer.Companion.getEmpty()) {
                        Object value$iv1111 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1111);
                        obj11 = value$iv1111;
                    } else {
                        obj11 = it$iv11;
                    }
                    idleBlend = (Animatable) obj11;
                    it$iv12 = $composer2.rememberedValue();
                    if (it$iv12 == Composer.Companion.getEmpty()) {
                        Object value$iv1112 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1112);
                        obj12 = value$iv1112;
                    } else {
                        obj12 = it$iv12;
                    }
                    introFinished$delegate = (MutableState) obj12;
                    it$iv13 = $composer2.rememberedValue();
                    if (it$iv13 == Composer.Companion.getEmpty()) {
                        Object value$iv1113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1113);
                        obj13 = value$iv1113;
                    } else {
                        obj13 = it$iv13;
                    }
                    navigationRequested$delegate = (MutableState) obj13;
                    boolValueOf = Boolean.valueOf(startAnimation);
                    if (($dirty & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2 | $composer2.changedInstance(artworkAlpha) | $composer2.changedInstance(artworkScale) | $composer2.changedInstance(artworkOffset) | $composer2.changed(initialOffsetPx) | $composer2.changed(overshootOffsetPx) | $composer2.changedInstance(artworkRotation) | $composer2.changedInstance(haloScale) | $composer2.changedInstance(robotReveal) | $composer2.changedInstance(robotFlightProgress) | $composer2.changedInstance(hologramReveal) | $composer2.changedInstance(wordmarkProgress) | $composer2.changedInstance(shinePosition);
                    Object it$iv114 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv1114 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                        boolValueOf = boolValueOf;
                        $composer2.updateRememberedValue(value$iv1114);
                        obj14 = value$iv1114;
                    } else {
                        Object value$iv1115 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                        boolValueOf = boolValueOf;
                        $composer2.updateRememberedValue(value$iv1115);
                        obj14 = value$iv1115;
                    }
                    EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj14, $composer2, 14 & ($dirty >> 9));
                    boolValueOf2 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                    invalid$iv2 = $composer2.changedInstance(idleBlend);
                    Object it$iv115 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Object value$iv1116 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                        boolValueOf2 = boolValueOf2;
                        $composer2.updateRememberedValue(value$iv1116);
                        obj15 = value$iv1116;
                    } else {
                        Object value$iv1117 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                        boolValueOf2 = boolValueOf2;
                        $composer2.updateRememberedValue(value$iv1117);
                        obj15 = value$iv1117;
                    }
                    EffectsKt.LaunchedEffect(boolValueOf2, (Function2) obj15, $composer2, 0);
                    boolValueOf3 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                    boolValueOf4 = Boolean.valueOf(isAppReady);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (($dirty & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv3 = z3 | z4;
                    Object it$iv116 = $composer2.rememberedValue();
                    if (!invalid$iv3) {
                        Object value$iv1118 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                        boolValueOf3 = boolValueOf3;
                        boolValueOf4 = boolValueOf4;
                        $composer2.updateRememberedValue(value$iv1118);
                        obj16 = value$iv1118;
                    } else {
                        Object value$iv1119 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                        boolValueOf3 = boolValueOf3;
                        boolValueOf4 = boolValueOf4;
                        $composer2.updateRememberedValue(value$iv1119);
                        obj16 = value$iv1119;
                    }
                    EffectsKt.LaunchedEffect(boolValueOf3, boolValueOf4, (Function2) obj16, $composer2, 112 & $dirty);
                    InfiniteTransition idleTransition3 = InfiniteTransitionKt.rememberInfiniteTransition("splash-idle", $composer2, 6, 0);
                    State idlePhase$delegate3 = InfiniteTransitionKt.animateFloat(idleTransition3, -1.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1450, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "mascot-float", $composer2, 24960 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                    State glowPhase$delegate3 = InfiniteTransitionKt.animateFloat(idleTransition3, 0.82f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1100, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "brand-glow", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                    State robotOrbitAngle$delegate3 = InfiniteTransitionKt.animateFloat(idleTransition3, 0.0f, 6.2831855f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2800, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Restart, 0L, 4, (Object) null), "robot-orbit", $composer2, 24624 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                    float idleAmplitudePx3 = density3.toPx-0680j_4(Dp.constructor-impl(4.0f));
                    float robotAmplitudeX3 = density3.toPx-0680j_4(Dp.constructor-impl(5.0f));
                    float robotAmplitudeY3 = density3.toPx-0680j_4(Dp.constructor-impl(7.0f));
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv123 = SnapshotStateKt.derivedStateOf(() -> {
                            return SplashScreen$lambda$28$0(r0, r1);
                        });
                        $composer2.updateRememberedValue(value$iv123);
                        obj17 = value$iv123;
                    } else {
                        obj17 = objRememberedValue;
                    }
                    State robotMotionBlend$delegate3 = (State) obj17;
                    it$iv14 = $composer2.rememberedValue();
                    if (it$iv14 == Composer.Companion.getEmpty()) {
                        Object value$iv124 = SnapshotStateKt.derivedStateOf(() -> {
                            return SplashScreen$lambda$30$0(r0);
                        });
                        $composer2.updateRememberedValue(value$iv124);
                        obj18 = value$iv124;
                    } else {
                        obj18 = it$iv14;
                    }
                    State wordmarkSettled$delegate3 = (State) obj18;
                    it$iv15 = $composer2.rememberedValue();
                    if (it$iv15 == Composer.Companion.getEmpty()) {
                        Object value$iv125 = SnapshotStateKt.derivedStateOf(() -> {
                            return SplashScreen$lambda$32$0(r0);
                        });
                        $composer2.updateRememberedValue(value$iv125);
                        obj19 = value$iv125;
                    } else {
                        obj19 = it$iv15;
                    }
                    State showShine$delegate3 = (State) obj19;
                    Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.Companion.getBlack-0d7_KjU(), (Shape) null, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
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
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
                    Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    BoxScope $this$SplashScreen_u24lambda_u2436 = BoxScopeInstance.INSTANCE;
                    Alignment center3 = Alignment.Companion.getCenter();
                    modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), WindowInsets_notMobileKt.getSafeDrawing(WindowInsets.Companion, $composer2, 6));
                    z5 = true;
                    invalid$iv4 = $composer2.changed(appName);
                    Object it$iv117 = $composer2.rememberedValue();
                    if (!invalid$iv4) {
                        Object value$iv2110 = (v1) -> {
                            return SplashScreen$lambda$34$0$0(r0, v1);
                        };
                        modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                        z5 = true;
                        $composer2.updateRememberedValue(value$iv2110);
                        obj20 = value$iv2110;
                    } else {
                        Object value$iv2111 = (v1) -> {
                            return SplashScreen$lambda$34$0$0(r0, v1);
                        };
                        modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                        z5 = true;
                        $composer2.updateRememberedValue(value$iv2111);
                        obj20 = value$iv2111;
                    }
                    boolean z19 = isChristmasSeason;
                    BoxWithConstraintsKt.BoxWithConstraints(SemanticsModifierKt.semantics(modifierWindowInsetsPadding, z5, (Function1) obj20), center3, false, ComposableLambdaKt.rememberComposableLambda(-1022703963, true, (v22, v23, v24) -> {
                        return SplashScreen$lambda$34$1(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, v22, v23, v24);
                    }, $composer2, 54), $composer2, 3120, 4);
                    ChristmasSnowStyle christmasSnowStyle3 = ChristmasSnowStyle.Splash;
                    Modifier modifierMatchParentSize3 = $this$SplashScreen_u24lambda_u2436.matchParentSize(Modifier.Companion);
                    if (!isChristmasSeason) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    ChristmasSnowKt.ChristmasSnowLayer(christmasSnowStyle3, modifierMatchParentSize3, z6, animatedSnow, $composer2, 6 | (7168 & ($dirty >> 6)), 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    boolean z110 = isAppReady;
                    boolean z111 = isChristmasSeason;
                    boolean z112 = startAnimation;
                    boolean z113 = snowEnabled;
                    boolean z114 = animatedSnow;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return SplashScreen$lambda$35(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 3072;
            $dirty = i6 | i7;
            if (($changed & 24576) == 0) {
                int i16 = $dirty;
                if ((i & 16) == 0) {
                    i9 = 8192;
                } else {
                    i9 = 8192;
                }
                $dirty = i16 | i9;
            }
            if (($changed & 196608) == 0) {
                int i17 = $dirty;
                if ((i & 32) == 0) {
                    i8 = 65536;
                } else {
                    i8 = 65536;
                }
                $dirty = i17 | i8;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 2) != 0) {
                        isAppReady = true;
                    }
                    if ((i & 4) != 0) {
                        isChristmasSeason = false;
                    }
                    if ((i & 8) != 0) {
                        startAnimation = true;
                    }
                    if ((i & 16) != 0) {
                        snowEnabled = isChristmasSeason;
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        animatedSnow = snowEnabled;
                        $dirty &= -458753;
                    }
                } else {
                    if ((i & 2) != 0) {
                        isAppReady = true;
                    }
                    if ((i & 4) != 0) {
                        isChristmasSeason = false;
                    }
                    if ((i & 8) != 0) {
                        startAnimation = true;
                    }
                    if ((i & 16) != 0) {
                        snowEnabled = isChristmasSeason;
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        animatedSnow = snowEnabled;
                        $dirty &= -458753;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1107752759, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreen (SplashScreen.kt:108)");
                }
                appName = StringResourcesKt.stringResource(String0_commonMainKt.getCd_app_logo(Res.string.INSTANCE), $composer2, 0);
                CompositionLocal this_$iv4 = CompositionLocalsKt.getLocalDensity();
                Density density4 = (Density) $composer2.consume(this_$iv4);
                initialOffsetPx = density4.toPx-0680j_4(Dp.constructor-impl(52.0f));
                overshootOffsetPx = density4.toPx-0680j_4(Dp.constructor-impl(-7.0f));
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2112 = AnimatableKt.Animatable$default(0.1f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2112);
                    obj = value$iv2112;
                } else {
                    obj = it$iv;
                }
                artworkAlpha = (Animatable) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2113 = AnimatableKt.Animatable$default(0.72f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2113);
                    obj2 = value$iv2113;
                } else {
                    obj2 = it$iv2;
                }
                artworkScale = (Animatable) obj2;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv2114 = AnimatableKt.Animatable$default(initialOffsetPx, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2114);
                    obj3 = value$iv2114;
                } else {
                    obj3 = it$iv3;
                }
                artworkOffset = (Animatable) obj3;
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv2115 = AnimatableKt.Animatable$default(-2.5f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2115);
                    obj4 = value$iv2115;
                } else {
                    obj4 = it$iv4;
                }
                artworkRotation = (Animatable) obj4;
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv2116 = AnimatableKt.Animatable$default(0.64f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2116);
                    obj5 = value$iv2116;
                } else {
                    obj5 = it$iv5;
                }
                haloScale = (Animatable) obj5;
                it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv2117 = AnimatableKt.Animatable$default(0.08f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2117);
                    obj6 = value$iv2117;
                } else {
                    obj6 = it$iv6;
                }
                robotReveal = (Animatable) obj6;
                it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv2118 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2118);
                    obj7 = value$iv2118;
                } else {
                    obj7 = it$iv7;
                }
                robotFlightProgress = (Animatable) obj7;
                it$iv8 = $composer2.rememberedValue();
                if (it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv2119 = AnimatableKt.Animatable$default(0.05f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2119);
                    obj8 = value$iv2119;
                } else {
                    obj8 = it$iv8;
                }
                hologramReveal = (Animatable) obj8;
                it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.Companion.getEmpty()) {
                    Object value$iv221 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv221);
                    obj9 = value$iv221;
                } else {
                    obj9 = it$iv9;
                }
                wordmarkProgress = (Animatable) obj9;
                it$iv10 = $composer2.rememberedValue();
                if (it$iv10 == Composer.Companion.getEmpty()) {
                    Object value$iv11110 = AnimatableKt.Animatable$default(-0.25f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11110);
                    obj10 = value$iv11110;
                } else {
                    obj10 = it$iv10;
                }
                shinePosition = (Animatable) obj10;
                it$iv11 = $composer2.rememberedValue();
                if (it$iv11 == Composer.Companion.getEmpty()) {
                    Object value$iv11111 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11111);
                    obj11 = value$iv11111;
                } else {
                    obj11 = it$iv11;
                }
                idleBlend = (Animatable) obj11;
                it$iv12 = $composer2.rememberedValue();
                if (it$iv12 == Composer.Companion.getEmpty()) {
                    Object value$iv11112 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11112);
                    obj12 = value$iv11112;
                } else {
                    obj12 = it$iv12;
                }
                introFinished$delegate = (MutableState) obj12;
                it$iv13 = $composer2.rememberedValue();
                if (it$iv13 == Composer.Companion.getEmpty()) {
                    Object value$iv11113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11113);
                    obj13 = value$iv11113;
                } else {
                    obj13 = it$iv13;
                }
                navigationRequested$delegate = (MutableState) obj13;
                boolValueOf = Boolean.valueOf(startAnimation);
                if (($dirty & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2 | $composer2.changedInstance(artworkAlpha) | $composer2.changedInstance(artworkScale) | $composer2.changedInstance(artworkOffset) | $composer2.changed(initialOffsetPx) | $composer2.changed(overshootOffsetPx) | $composer2.changedInstance(artworkRotation) | $composer2.changedInstance(haloScale) | $composer2.changedInstance(robotReveal) | $composer2.changedInstance(robotFlightProgress) | $composer2.changedInstance(hologramReveal) | $composer2.changedInstance(wordmarkProgress) | $composer2.changedInstance(shinePosition);
                Object it$iv118 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv11114 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                    boolValueOf = boolValueOf;
                    $composer2.updateRememberedValue(value$iv11114);
                    obj14 = value$iv11114;
                } else {
                    Object value$iv11115 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                    boolValueOf = boolValueOf;
                    $composer2.updateRememberedValue(value$iv11115);
                    obj14 = value$iv11115;
                }
                EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj14, $composer2, 14 & ($dirty >> 9));
                boolValueOf2 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                invalid$iv2 = $composer2.changedInstance(idleBlend);
                Object it$iv119 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv11116 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                    boolValueOf2 = boolValueOf2;
                    $composer2.updateRememberedValue(value$iv11116);
                    obj15 = value$iv11116;
                } else {
                    Object value$iv11117 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                    boolValueOf2 = boolValueOf2;
                    $composer2.updateRememberedValue(value$iv11117);
                    obj15 = value$iv11117;
                }
                EffectsKt.LaunchedEffect(boolValueOf2, (Function2) obj15, $composer2, 0);
                boolValueOf3 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                boolValueOf4 = Boolean.valueOf(isAppReady);
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (($dirty & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv3 = z3 | z4;
                Object it$iv1110 = $composer2.rememberedValue();
                if (!invalid$iv3) {
                    Object value$iv11118 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                    boolValueOf3 = boolValueOf3;
                    boolValueOf4 = boolValueOf4;
                    $composer2.updateRememberedValue(value$iv11118);
                    obj16 = value$iv11118;
                } else {
                    Object value$iv11119 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                    boolValueOf3 = boolValueOf3;
                    boolValueOf4 = boolValueOf4;
                    $composer2.updateRememberedValue(value$iv11119);
                    obj16 = value$iv11119;
                }
                EffectsKt.LaunchedEffect(boolValueOf3, boolValueOf4, (Function2) obj16, $composer2, 112 & $dirty);
                InfiniteTransition idleTransition4 = InfiniteTransitionKt.rememberInfiniteTransition("splash-idle", $composer2, 6, 0);
                State idlePhase$delegate4 = InfiniteTransitionKt.animateFloat(idleTransition4, -1.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1450, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "mascot-float", $composer2, 24960 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                State glowPhase$delegate4 = InfiniteTransitionKt.animateFloat(idleTransition4, 0.82f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1100, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "brand-glow", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                State robotOrbitAngle$delegate4 = InfiniteTransitionKt.animateFloat(idleTransition4, 0.0f, 6.2831855f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2800, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Restart, 0L, 4, (Object) null), "robot-orbit", $composer2, 24624 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                float idleAmplitudePx4 = density4.toPx-0680j_4(Dp.constructor-impl(4.0f));
                float robotAmplitudeX4 = density4.toPx-0680j_4(Dp.constructor-impl(5.0f));
                float robotAmplitudeY4 = density4.toPx-0680j_4(Dp.constructor-impl(7.0f));
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv126 = SnapshotStateKt.derivedStateOf(() -> {
                        return SplashScreen$lambda$28$0(r0, r1);
                    });
                    $composer2.updateRememberedValue(value$iv126);
                    obj17 = value$iv126;
                } else {
                    obj17 = objRememberedValue;
                }
                State robotMotionBlend$delegate4 = (State) obj17;
                it$iv14 = $composer2.rememberedValue();
                if (it$iv14 == Composer.Companion.getEmpty()) {
                    Object value$iv127 = SnapshotStateKt.derivedStateOf(() -> {
                        return SplashScreen$lambda$30$0(r0);
                    });
                    $composer2.updateRememberedValue(value$iv127);
                    obj18 = value$iv127;
                } else {
                    obj18 = it$iv14;
                }
                State wordmarkSettled$delegate4 = (State) obj18;
                it$iv15 = $composer2.rememberedValue();
                if (it$iv15 == Composer.Companion.getEmpty()) {
                    Object value$iv128 = SnapshotStateKt.derivedStateOf(() -> {
                        return SplashScreen$lambda$32$0(r0);
                    });
                    $composer2.updateRememberedValue(value$iv128);
                    obj19 = value$iv128;
                } else {
                    obj19 = it$iv15;
                }
                State showShine$delegate4 = (State) obj19;
                Modifier modifier$iv4 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.Companion.getBlack-0d7_KjU(), (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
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
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$SplashScreen_u24lambda_u2437 = BoxScopeInstance.INSTANCE;
                Alignment center4 = Alignment.Companion.getCenter();
                modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), WindowInsets_notMobileKt.getSafeDrawing(WindowInsets.Companion, $composer2, 6));
                z5 = true;
                invalid$iv4 = $composer2.changed(appName);
                Object it$iv1111 = $composer2.rememberedValue();
                if (!invalid$iv4) {
                    Object value$iv21110 = (v1) -> {
                        return SplashScreen$lambda$34$0$0(r0, v1);
                    };
                    modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                    z5 = true;
                    $composer2.updateRememberedValue(value$iv21110);
                    obj20 = value$iv21110;
                } else {
                    Object value$iv21111 = (v1) -> {
                        return SplashScreen$lambda$34$0$0(r0, v1);
                    };
                    modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                    z5 = true;
                    $composer2.updateRememberedValue(value$iv21111);
                    obj20 = value$iv21111;
                }
                boolean z115 = isChristmasSeason;
                BoxWithConstraintsKt.BoxWithConstraints(SemanticsModifierKt.semantics(modifierWindowInsetsPadding, z5, (Function1) obj20), center4, false, ComposableLambdaKt.rememberComposableLambda(-1022703963, true, (v22, v23, v24) -> {
                    return SplashScreen$lambda$34$1(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, v22, v23, v24);
                }, $composer2, 54), $composer2, 3120, 4);
                ChristmasSnowStyle christmasSnowStyle4 = ChristmasSnowStyle.Splash;
                Modifier modifierMatchParentSize4 = $this$SplashScreen_u24lambda_u2437.matchParentSize(Modifier.Companion);
                if (!isChristmasSeason) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                ChristmasSnowKt.ChristmasSnowLayer(christmasSnowStyle4, modifierMatchParentSize4, z6, animatedSnow, $composer2, 6 | (7168 & ($dirty >> 6)), 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z116 = isAppReady;
                boolean z117 = isChristmasSeason;
                boolean z118 = startAnimation;
                boolean z119 = snowEnabled;
                boolean z1110 = animatedSnow;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return SplashScreen$lambda$35(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if ((i & 4) != 0) {
            if (($changed & 384) == 0) {
                i4 = $dirty;
                if ($composer2.changed(isChristmasSeason)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
            }
            if ((i & 8) != 0) {
                if (($changed & 3072) == 0) {
                    i6 = $dirty;
                    if ($composer2.changed(startAnimation)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                }
                if (($changed & 24576) == 0) {
                    int i18 = $dirty;
                    if ((i & 16) == 0) {
                        i9 = 8192;
                    } else {
                        i9 = 8192;
                    }
                    $dirty = i18 | i9;
                }
                if (($changed & 196608) == 0) {
                    int i19 = $dirty;
                    if ((i & 32) == 0) {
                        i8 = 65536;
                    } else {
                        i8 = 65536;
                    }
                    $dirty = i19 | i8;
                }
                if (($dirty & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    $composer2.startDefaults();
                    if (($changed & 1) != 0) {
                        if ((i & 2) != 0) {
                            isAppReady = true;
                        }
                        if ((i & 4) != 0) {
                            isChristmasSeason = false;
                        }
                        if ((i & 8) != 0) {
                            startAnimation = true;
                        }
                        if ((i & 16) != 0) {
                            snowEnabled = isChristmasSeason;
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            animatedSnow = snowEnabled;
                            $dirty &= -458753;
                        }
                    } else {
                        if ((i & 2) != 0) {
                            isAppReady = true;
                        }
                        if ((i & 4) != 0) {
                            isChristmasSeason = false;
                        }
                        if ((i & 8) != 0) {
                            startAnimation = true;
                        }
                        if ((i & 16) != 0) {
                            snowEnabled = isChristmasSeason;
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            animatedSnow = snowEnabled;
                            $dirty &= -458753;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1107752759, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreen (SplashScreen.kt:108)");
                    }
                    appName = StringResourcesKt.stringResource(String0_commonMainKt.getCd_app_logo(Res.string.INSTANCE), $composer2, 0);
                    CompositionLocal this_$iv5 = CompositionLocalsKt.getLocalDensity();
                    Density density5 = (Density) $composer2.consume(this_$iv5);
                    initialOffsetPx = density5.toPx-0680j_4(Dp.constructor-impl(52.0f));
                    overshootOffsetPx = density5.toPx-0680j_4(Dp.constructor-impl(-7.0f));
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv21112 = AnimatableKt.Animatable$default(0.1f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv21112);
                        obj = value$iv21112;
                    } else {
                        obj = it$iv;
                    }
                    artworkAlpha = (Animatable) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv21113 = AnimatableKt.Animatable$default(0.72f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv21113);
                        obj2 = value$iv21113;
                    } else {
                        obj2 = it$iv2;
                    }
                    artworkScale = (Animatable) obj2;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv21114 = AnimatableKt.Animatable$default(initialOffsetPx, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv21114);
                        obj3 = value$iv21114;
                    } else {
                        obj3 = it$iv3;
                    }
                    artworkOffset = (Animatable) obj3;
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv21115 = AnimatableKt.Animatable$default(-2.5f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv21115);
                        obj4 = value$iv21115;
                    } else {
                        obj4 = it$iv4;
                    }
                    artworkRotation = (Animatable) obj4;
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv21116 = AnimatableKt.Animatable$default(0.64f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv21116);
                        obj5 = value$iv21116;
                    } else {
                        obj5 = it$iv5;
                    }
                    haloScale = (Animatable) obj5;
                    it$iv6 = $composer2.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv21117 = AnimatableKt.Animatable$default(0.08f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv21117);
                        obj6 = value$iv21117;
                    } else {
                        obj6 = it$iv6;
                    }
                    robotReveal = (Animatable) obj6;
                    it$iv7 = $composer2.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv21118 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv21118);
                        obj7 = value$iv21118;
                    } else {
                        obj7 = it$iv7;
                    }
                    robotFlightProgress = (Animatable) obj7;
                    it$iv8 = $composer2.rememberedValue();
                    if (it$iv8 == Composer.Companion.getEmpty()) {
                        Object value$iv21119 = AnimatableKt.Animatable$default(0.05f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv21119);
                        obj8 = value$iv21119;
                    } else {
                        obj8 = it$iv8;
                    }
                    hologramReveal = (Animatable) obj8;
                    it$iv9 = $composer2.rememberedValue();
                    if (it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv222 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv222);
                        obj9 = value$iv222;
                    } else {
                        obj9 = it$iv9;
                    }
                    wordmarkProgress = (Animatable) obj9;
                    it$iv10 = $composer2.rememberedValue();
                    if (it$iv10 == Composer.Companion.getEmpty()) {
                        Object value$iv111110 = AnimatableKt.Animatable$default(-0.25f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv111110);
                        obj10 = value$iv111110;
                    } else {
                        obj10 = it$iv10;
                    }
                    shinePosition = (Animatable) obj10;
                    it$iv11 = $composer2.rememberedValue();
                    if (it$iv11 == Composer.Companion.getEmpty()) {
                        Object value$iv111111 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv111111);
                        obj11 = value$iv111111;
                    } else {
                        obj11 = it$iv11;
                    }
                    idleBlend = (Animatable) obj11;
                    it$iv12 = $composer2.rememberedValue();
                    if (it$iv12 == Composer.Companion.getEmpty()) {
                        Object value$iv111112 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv111112);
                        obj12 = value$iv111112;
                    } else {
                        obj12 = it$iv12;
                    }
                    introFinished$delegate = (MutableState) obj12;
                    it$iv13 = $composer2.rememberedValue();
                    if (it$iv13 == Composer.Companion.getEmpty()) {
                        Object value$iv111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv111113);
                        obj13 = value$iv111113;
                    } else {
                        obj13 = it$iv13;
                    }
                    navigationRequested$delegate = (MutableState) obj13;
                    boolValueOf = Boolean.valueOf(startAnimation);
                    if (($dirty & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2 | $composer2.changedInstance(artworkAlpha) | $composer2.changedInstance(artworkScale) | $composer2.changedInstance(artworkOffset) | $composer2.changed(initialOffsetPx) | $composer2.changed(overshootOffsetPx) | $composer2.changedInstance(artworkRotation) | $composer2.changedInstance(haloScale) | $composer2.changedInstance(robotReveal) | $composer2.changedInstance(robotFlightProgress) | $composer2.changedInstance(hologramReveal) | $composer2.changedInstance(wordmarkProgress) | $composer2.changedInstance(shinePosition);
                    Object it$iv1112 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv111114 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                        boolValueOf = boolValueOf;
                        $composer2.updateRememberedValue(value$iv111114);
                        obj14 = value$iv111114;
                    } else {
                        Object value$iv111115 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                        boolValueOf = boolValueOf;
                        $composer2.updateRememberedValue(value$iv111115);
                        obj14 = value$iv111115;
                    }
                    EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj14, $composer2, 14 & ($dirty >> 9));
                    boolValueOf2 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                    invalid$iv2 = $composer2.changedInstance(idleBlend);
                    Object it$iv1113 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        Object value$iv111116 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                        boolValueOf2 = boolValueOf2;
                        $composer2.updateRememberedValue(value$iv111116);
                        obj15 = value$iv111116;
                    } else {
                        Object value$iv111117 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                        boolValueOf2 = boolValueOf2;
                        $composer2.updateRememberedValue(value$iv111117);
                        obj15 = value$iv111117;
                    }
                    EffectsKt.LaunchedEffect(boolValueOf2, (Function2) obj15, $composer2, 0);
                    boolValueOf3 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                    boolValueOf4 = Boolean.valueOf(isAppReady);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (($dirty & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv3 = z3 | z4;
                    Object it$iv1114 = $composer2.rememberedValue();
                    if (!invalid$iv3) {
                        Object value$iv111118 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                        boolValueOf3 = boolValueOf3;
                        boolValueOf4 = boolValueOf4;
                        $composer2.updateRememberedValue(value$iv111118);
                        obj16 = value$iv111118;
                    } else {
                        Object value$iv111119 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                        boolValueOf3 = boolValueOf3;
                        boolValueOf4 = boolValueOf4;
                        $composer2.updateRememberedValue(value$iv111119);
                        obj16 = value$iv111119;
                    }
                    EffectsKt.LaunchedEffect(boolValueOf3, boolValueOf4, (Function2) obj16, $composer2, 112 & $dirty);
                    InfiniteTransition idleTransition5 = InfiniteTransitionKt.rememberInfiniteTransition("splash-idle", $composer2, 6, 0);
                    State idlePhase$delegate5 = InfiniteTransitionKt.animateFloat(idleTransition5, -1.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1450, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "mascot-float", $composer2, 24960 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                    State glowPhase$delegate5 = InfiniteTransitionKt.animateFloat(idleTransition5, 0.82f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1100, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "brand-glow", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                    State robotOrbitAngle$delegate5 = InfiniteTransitionKt.animateFloat(idleTransition5, 0.0f, 6.2831855f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2800, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Restart, 0L, 4, (Object) null), "robot-orbit", $composer2, 24624 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                    float idleAmplitudePx5 = density5.toPx-0680j_4(Dp.constructor-impl(4.0f));
                    float robotAmplitudeX5 = density5.toPx-0680j_4(Dp.constructor-impl(5.0f));
                    float robotAmplitudeY5 = density5.toPx-0680j_4(Dp.constructor-impl(7.0f));
                    objRememberedValue = $composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object value$iv129 = SnapshotStateKt.derivedStateOf(() -> {
                            return SplashScreen$lambda$28$0(r0, r1);
                        });
                        $composer2.updateRememberedValue(value$iv129);
                        obj17 = value$iv129;
                    } else {
                        obj17 = objRememberedValue;
                    }
                    State robotMotionBlend$delegate5 = (State) obj17;
                    it$iv14 = $composer2.rememberedValue();
                    if (it$iv14 == Composer.Companion.getEmpty()) {
                        Object value$iv1210 = SnapshotStateKt.derivedStateOf(() -> {
                            return SplashScreen$lambda$30$0(r0);
                        });
                        $composer2.updateRememberedValue(value$iv1210);
                        obj18 = value$iv1210;
                    } else {
                        obj18 = it$iv14;
                    }
                    State wordmarkSettled$delegate5 = (State) obj18;
                    it$iv15 = $composer2.rememberedValue();
                    if (it$iv15 == Composer.Companion.getEmpty()) {
                        Object value$iv1211 = SnapshotStateKt.derivedStateOf(() -> {
                            return SplashScreen$lambda$32$0(r0);
                        });
                        $composer2.updateRememberedValue(value$iv1211);
                        obj19 = value$iv1211;
                    } else {
                        obj19 = it$iv15;
                    }
                    State showShine$delegate5 = (State) obj19;
                    Modifier modifier$iv5 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.Companion.getBlack-0d7_KjU(), (Shape) null, 2, (Object) null);
                    MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                    BoxScope $this$SplashScreen_u24lambda_u2438 = BoxScopeInstance.INSTANCE;
                    Alignment center5 = Alignment.Companion.getCenter();
                    modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), WindowInsets_notMobileKt.getSafeDrawing(WindowInsets.Companion, $composer2, 6));
                    z5 = true;
                    invalid$iv4 = $composer2.changed(appName);
                    Object it$iv1115 = $composer2.rememberedValue();
                    if (!invalid$iv4) {
                        Object value$iv211110 = (v1) -> {
                            return SplashScreen$lambda$34$0$0(r0, v1);
                        };
                        modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                        z5 = true;
                        $composer2.updateRememberedValue(value$iv211110);
                        obj20 = value$iv211110;
                    } else {
                        Object value$iv211111 = (v1) -> {
                            return SplashScreen$lambda$34$0$0(r0, v1);
                        };
                        modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                        z5 = true;
                        $composer2.updateRememberedValue(value$iv211111);
                        obj20 = value$iv211111;
                    }
                    boolean z1111 = isChristmasSeason;
                    BoxWithConstraintsKt.BoxWithConstraints(SemanticsModifierKt.semantics(modifierWindowInsetsPadding, z5, (Function1) obj20), center5, false, ComposableLambdaKt.rememberComposableLambda(-1022703963, true, (v22, v23, v24) -> {
                        return SplashScreen$lambda$34$1(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, v22, v23, v24);
                    }, $composer2, 54), $composer2, 3120, 4);
                    ChristmasSnowStyle christmasSnowStyle5 = ChristmasSnowStyle.Splash;
                    Modifier modifierMatchParentSize5 = $this$SplashScreen_u24lambda_u2438.matchParentSize(Modifier.Companion);
                    if (!isChristmasSeason) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    ChristmasSnowKt.ChristmasSnowLayer(christmasSnowStyle5, modifierMatchParentSize5, z6, animatedSnow, $composer2, 6 | (7168 & ($dirty >> 6)), 0);
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    boolean z1112 = isAppReady;
                    boolean z1113 = isChristmasSeason;
                    boolean z1114 = startAnimation;
                    boolean z1115 = snowEnabled;
                    boolean z1116 = animatedSnow;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return SplashScreen$lambda$35(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i6 = $dirty;
            i7 = 3072;
            $dirty = i6 | i7;
            if (($changed & 24576) == 0) {
                int i110 = $dirty;
                if ((i & 16) == 0) {
                    i9 = 8192;
                } else {
                    i9 = 8192;
                }
                $dirty = i110 | i9;
            }
            if (($changed & 196608) == 0) {
                int i111 = $dirty;
                if ((i & 32) == 0) {
                    i8 = 65536;
                } else {
                    i8 = 65536;
                }
                $dirty = i111 | i8;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 2) != 0) {
                        isAppReady = true;
                    }
                    if ((i & 4) != 0) {
                        isChristmasSeason = false;
                    }
                    if ((i & 8) != 0) {
                        startAnimation = true;
                    }
                    if ((i & 16) != 0) {
                        snowEnabled = isChristmasSeason;
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        animatedSnow = snowEnabled;
                        $dirty &= -458753;
                    }
                } else {
                    if ((i & 2) != 0) {
                        isAppReady = true;
                    }
                    if ((i & 4) != 0) {
                        isChristmasSeason = false;
                    }
                    if ((i & 8) != 0) {
                        startAnimation = true;
                    }
                    if ((i & 16) != 0) {
                        snowEnabled = isChristmasSeason;
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        animatedSnow = snowEnabled;
                        $dirty &= -458753;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1107752759, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreen (SplashScreen.kt:108)");
                }
                appName = StringResourcesKt.stringResource(String0_commonMainKt.getCd_app_logo(Res.string.INSTANCE), $composer2, 0);
                CompositionLocal this_$iv6 = CompositionLocalsKt.getLocalDensity();
                Density density6 = (Density) $composer2.consume(this_$iv6);
                initialOffsetPx = density6.toPx-0680j_4(Dp.constructor-impl(52.0f));
                overshootOffsetPx = density6.toPx-0680j_4(Dp.constructor-impl(-7.0f));
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv211112 = AnimatableKt.Animatable$default(0.1f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv211112);
                    obj = value$iv211112;
                } else {
                    obj = it$iv;
                }
                artworkAlpha = (Animatable) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv211113 = AnimatableKt.Animatable$default(0.72f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv211113);
                    obj2 = value$iv211113;
                } else {
                    obj2 = it$iv2;
                }
                artworkScale = (Animatable) obj2;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv211114 = AnimatableKt.Animatable$default(initialOffsetPx, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv211114);
                    obj3 = value$iv211114;
                } else {
                    obj3 = it$iv3;
                }
                artworkOffset = (Animatable) obj3;
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv211115 = AnimatableKt.Animatable$default(-2.5f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv211115);
                    obj4 = value$iv211115;
                } else {
                    obj4 = it$iv4;
                }
                artworkRotation = (Animatable) obj4;
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv211116 = AnimatableKt.Animatable$default(0.64f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv211116);
                    obj5 = value$iv211116;
                } else {
                    obj5 = it$iv5;
                }
                haloScale = (Animatable) obj5;
                it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv211117 = AnimatableKt.Animatable$default(0.08f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv211117);
                    obj6 = value$iv211117;
                } else {
                    obj6 = it$iv6;
                }
                robotReveal = (Animatable) obj6;
                it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv211118 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv211118);
                    obj7 = value$iv211118;
                } else {
                    obj7 = it$iv7;
                }
                robotFlightProgress = (Animatable) obj7;
                it$iv8 = $composer2.rememberedValue();
                if (it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv211119 = AnimatableKt.Animatable$default(0.05f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv211119);
                    obj8 = value$iv211119;
                } else {
                    obj8 = it$iv8;
                }
                hologramReveal = (Animatable) obj8;
                it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.Companion.getEmpty()) {
                    Object value$iv223 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv223);
                    obj9 = value$iv223;
                } else {
                    obj9 = it$iv9;
                }
                wordmarkProgress = (Animatable) obj9;
                it$iv10 = $composer2.rememberedValue();
                if (it$iv10 == Composer.Companion.getEmpty()) {
                    Object value$iv1111110 = AnimatableKt.Animatable$default(-0.25f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv1111110);
                    obj10 = value$iv1111110;
                } else {
                    obj10 = it$iv10;
                }
                shinePosition = (Animatable) obj10;
                it$iv11 = $composer2.rememberedValue();
                if (it$iv11 == Composer.Companion.getEmpty()) {
                    Object value$iv1111111 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv1111111);
                    obj11 = value$iv1111111;
                } else {
                    obj11 = it$iv11;
                }
                idleBlend = (Animatable) obj11;
                it$iv12 = $composer2.rememberedValue();
                if (it$iv12 == Composer.Companion.getEmpty()) {
                    Object value$iv1111112 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv1111112);
                    obj12 = value$iv1111112;
                } else {
                    obj12 = it$iv12;
                }
                introFinished$delegate = (MutableState) obj12;
                it$iv13 = $composer2.rememberedValue();
                if (it$iv13 == Composer.Companion.getEmpty()) {
                    Object value$iv1111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv1111113);
                    obj13 = value$iv1111113;
                } else {
                    obj13 = it$iv13;
                }
                navigationRequested$delegate = (MutableState) obj13;
                boolValueOf = Boolean.valueOf(startAnimation);
                if (($dirty & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2 | $composer2.changedInstance(artworkAlpha) | $composer2.changedInstance(artworkScale) | $composer2.changedInstance(artworkOffset) | $composer2.changed(initialOffsetPx) | $composer2.changed(overshootOffsetPx) | $composer2.changedInstance(artworkRotation) | $composer2.changedInstance(haloScale) | $composer2.changedInstance(robotReveal) | $composer2.changedInstance(robotFlightProgress) | $composer2.changedInstance(hologramReveal) | $composer2.changedInstance(wordmarkProgress) | $composer2.changedInstance(shinePosition);
                Object it$iv1116 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv1111114 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                    boolValueOf = boolValueOf;
                    $composer2.updateRememberedValue(value$iv1111114);
                    obj14 = value$iv1111114;
                } else {
                    Object value$iv1111115 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                    boolValueOf = boolValueOf;
                    $composer2.updateRememberedValue(value$iv1111115);
                    obj14 = value$iv1111115;
                }
                EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj14, $composer2, 14 & ($dirty >> 9));
                boolValueOf2 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                invalid$iv2 = $composer2.changedInstance(idleBlend);
                Object it$iv1117 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv1111116 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                    boolValueOf2 = boolValueOf2;
                    $composer2.updateRememberedValue(value$iv1111116);
                    obj15 = value$iv1111116;
                } else {
                    Object value$iv1111117 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                    boolValueOf2 = boolValueOf2;
                    $composer2.updateRememberedValue(value$iv1111117);
                    obj15 = value$iv1111117;
                }
                EffectsKt.LaunchedEffect(boolValueOf2, (Function2) obj15, $composer2, 0);
                boolValueOf3 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                boolValueOf4 = Boolean.valueOf(isAppReady);
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (($dirty & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv3 = z3 | z4;
                Object it$iv1118 = $composer2.rememberedValue();
                if (!invalid$iv3) {
                    Object value$iv1111118 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                    boolValueOf3 = boolValueOf3;
                    boolValueOf4 = boolValueOf4;
                    $composer2.updateRememberedValue(value$iv1111118);
                    obj16 = value$iv1111118;
                } else {
                    Object value$iv1111119 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                    boolValueOf3 = boolValueOf3;
                    boolValueOf4 = boolValueOf4;
                    $composer2.updateRememberedValue(value$iv1111119);
                    obj16 = value$iv1111119;
                }
                EffectsKt.LaunchedEffect(boolValueOf3, boolValueOf4, (Function2) obj16, $composer2, 112 & $dirty);
                InfiniteTransition idleTransition6 = InfiniteTransitionKt.rememberInfiniteTransition("splash-idle", $composer2, 6, 0);
                State idlePhase$delegate6 = InfiniteTransitionKt.animateFloat(idleTransition6, -1.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1450, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "mascot-float", $composer2, 24960 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                State glowPhase$delegate6 = InfiniteTransitionKt.animateFloat(idleTransition6, 0.82f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1100, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "brand-glow", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                State robotOrbitAngle$delegate6 = InfiniteTransitionKt.animateFloat(idleTransition6, 0.0f, 6.2831855f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2800, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Restart, 0L, 4, (Object) null), "robot-orbit", $composer2, 24624 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                float idleAmplitudePx6 = density6.toPx-0680j_4(Dp.constructor-impl(4.0f));
                float robotAmplitudeX6 = density6.toPx-0680j_4(Dp.constructor-impl(5.0f));
                float robotAmplitudeY6 = density6.toPx-0680j_4(Dp.constructor-impl(7.0f));
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv1212 = SnapshotStateKt.derivedStateOf(() -> {
                        return SplashScreen$lambda$28$0(r0, r1);
                    });
                    $composer2.updateRememberedValue(value$iv1212);
                    obj17 = value$iv1212;
                } else {
                    obj17 = objRememberedValue;
                }
                State robotMotionBlend$delegate6 = (State) obj17;
                it$iv14 = $composer2.rememberedValue();
                if (it$iv14 == Composer.Companion.getEmpty()) {
                    Object value$iv1213 = SnapshotStateKt.derivedStateOf(() -> {
                        return SplashScreen$lambda$30$0(r0);
                    });
                    $composer2.updateRememberedValue(value$iv1213);
                    obj18 = value$iv1213;
                } else {
                    obj18 = it$iv14;
                }
                State wordmarkSettled$delegate6 = (State) obj18;
                it$iv15 = $composer2.rememberedValue();
                if (it$iv15 == Composer.Companion.getEmpty()) {
                    Object value$iv1214 = SnapshotStateKt.derivedStateOf(() -> {
                        return SplashScreen$lambda$32$0(r0);
                    });
                    $composer2.updateRememberedValue(value$iv1214);
                    obj19 = value$iv1214;
                } else {
                    obj19 = it$iv15;
                }
                State showShine$delegate6 = (State) obj19;
                Modifier modifier$iv6 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.Companion.getBlack-0d7_KjU(), (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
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
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$SplashScreen_u24lambda_u2439 = BoxScopeInstance.INSTANCE;
                Alignment center6 = Alignment.Companion.getCenter();
                modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), WindowInsets_notMobileKt.getSafeDrawing(WindowInsets.Companion, $composer2, 6));
                z5 = true;
                invalid$iv4 = $composer2.changed(appName);
                Object it$iv1119 = $composer2.rememberedValue();
                if (!invalid$iv4) {
                    Object value$iv2111110 = (v1) -> {
                        return SplashScreen$lambda$34$0$0(r0, v1);
                    };
                    modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                    z5 = true;
                    $composer2.updateRememberedValue(value$iv2111110);
                    obj20 = value$iv2111110;
                } else {
                    Object value$iv2111111 = (v1) -> {
                        return SplashScreen$lambda$34$0$0(r0, v1);
                    };
                    modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                    z5 = true;
                    $composer2.updateRememberedValue(value$iv2111111);
                    obj20 = value$iv2111111;
                }
                boolean z1117 = isChristmasSeason;
                BoxWithConstraintsKt.BoxWithConstraints(SemanticsModifierKt.semantics(modifierWindowInsetsPadding, z5, (Function1) obj20), center6, false, ComposableLambdaKt.rememberComposableLambda(-1022703963, true, (v22, v23, v24) -> {
                    return SplashScreen$lambda$34$1(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, v22, v23, v24);
                }, $composer2, 54), $composer2, 3120, 4);
                ChristmasSnowStyle christmasSnowStyle6 = ChristmasSnowStyle.Splash;
                Modifier modifierMatchParentSize6 = $this$SplashScreen_u24lambda_u2439.matchParentSize(Modifier.Companion);
                if (!isChristmasSeason) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                ChristmasSnowKt.ChristmasSnowLayer(christmasSnowStyle6, modifierMatchParentSize6, z6, animatedSnow, $composer2, 6 | (7168 & ($dirty >> 6)), 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z1118 = isAppReady;
                boolean z1119 = isChristmasSeason;
                boolean z11110 = startAnimation;
                boolean z11111 = snowEnabled;
                boolean z11112 = animatedSnow;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return SplashScreen$lambda$35(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 384;
        $dirty = i4 | i5;
        if ((i & 8) != 0) {
            if (($changed & 3072) == 0) {
                i6 = $dirty;
                if ($composer2.changed(startAnimation)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
            }
            if (($changed & 24576) == 0) {
                int i112 = $dirty;
                if ((i & 16) == 0) {
                    i9 = 8192;
                } else {
                    i9 = 8192;
                }
                $dirty = i112 | i9;
            }
            if (($changed & 196608) == 0) {
                int i113 = $dirty;
                if ((i & 32) == 0) {
                    i8 = 65536;
                } else {
                    i8 = 65536;
                }
                $dirty = i113 | i8;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                $composer2.startDefaults();
                if (($changed & 1) != 0) {
                    if ((i & 2) != 0) {
                        isAppReady = true;
                    }
                    if ((i & 4) != 0) {
                        isChristmasSeason = false;
                    }
                    if ((i & 8) != 0) {
                        startAnimation = true;
                    }
                    if ((i & 16) != 0) {
                        snowEnabled = isChristmasSeason;
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        animatedSnow = snowEnabled;
                        $dirty &= -458753;
                    }
                } else {
                    if ((i & 2) != 0) {
                        isAppReady = true;
                    }
                    if ((i & 4) != 0) {
                        isChristmasSeason = false;
                    }
                    if ((i & 8) != 0) {
                        startAnimation = true;
                    }
                    if ((i & 16) != 0) {
                        snowEnabled = isChristmasSeason;
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        animatedSnow = snowEnabled;
                        $dirty &= -458753;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1107752759, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreen (SplashScreen.kt:108)");
                }
                appName = StringResourcesKt.stringResource(String0_commonMainKt.getCd_app_logo(Res.string.INSTANCE), $composer2, 0);
                CompositionLocal this_$iv7 = CompositionLocalsKt.getLocalDensity();
                Density density7 = (Density) $composer2.consume(this_$iv7);
                initialOffsetPx = density7.toPx-0680j_4(Dp.constructor-impl(52.0f));
                overshootOffsetPx = density7.toPx-0680j_4(Dp.constructor-impl(-7.0f));
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2111112 = AnimatableKt.Animatable$default(0.1f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2111112);
                    obj = value$iv2111112;
                } else {
                    obj = it$iv;
                }
                artworkAlpha = (Animatable) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2111113 = AnimatableKt.Animatable$default(0.72f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2111113);
                    obj2 = value$iv2111113;
                } else {
                    obj2 = it$iv2;
                }
                artworkScale = (Animatable) obj2;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv2111114 = AnimatableKt.Animatable$default(initialOffsetPx, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2111114);
                    obj3 = value$iv2111114;
                } else {
                    obj3 = it$iv3;
                }
                artworkOffset = (Animatable) obj3;
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv2111115 = AnimatableKt.Animatable$default(-2.5f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2111115);
                    obj4 = value$iv2111115;
                } else {
                    obj4 = it$iv4;
                }
                artworkRotation = (Animatable) obj4;
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv2111116 = AnimatableKt.Animatable$default(0.64f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2111116);
                    obj5 = value$iv2111116;
                } else {
                    obj5 = it$iv5;
                }
                haloScale = (Animatable) obj5;
                it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv2111117 = AnimatableKt.Animatable$default(0.08f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2111117);
                    obj6 = value$iv2111117;
                } else {
                    obj6 = it$iv6;
                }
                robotReveal = (Animatable) obj6;
                it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv2111118 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2111118);
                    obj7 = value$iv2111118;
                } else {
                    obj7 = it$iv7;
                }
                robotFlightProgress = (Animatable) obj7;
                it$iv8 = $composer2.rememberedValue();
                if (it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv2111119 = AnimatableKt.Animatable$default(0.05f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2111119);
                    obj8 = value$iv2111119;
                } else {
                    obj8 = it$iv8;
                }
                hologramReveal = (Animatable) obj8;
                it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.Companion.getEmpty()) {
                    Object value$iv224 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv224);
                    obj9 = value$iv224;
                } else {
                    obj9 = it$iv9;
                }
                wordmarkProgress = (Animatable) obj9;
                it$iv10 = $composer2.rememberedValue();
                if (it$iv10 == Composer.Companion.getEmpty()) {
                    Object value$iv11111110 = AnimatableKt.Animatable$default(-0.25f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11111110);
                    obj10 = value$iv11111110;
                } else {
                    obj10 = it$iv10;
                }
                shinePosition = (Animatable) obj10;
                it$iv11 = $composer2.rememberedValue();
                if (it$iv11 == Composer.Companion.getEmpty()) {
                    Object value$iv11111111 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11111111);
                    obj11 = value$iv11111111;
                } else {
                    obj11 = it$iv11;
                }
                idleBlend = (Animatable) obj11;
                it$iv12 = $composer2.rememberedValue();
                if (it$iv12 == Composer.Companion.getEmpty()) {
                    Object value$iv11111112 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11111112);
                    obj12 = value$iv11111112;
                } else {
                    obj12 = it$iv12;
                }
                introFinished$delegate = (MutableState) obj12;
                it$iv13 = $composer2.rememberedValue();
                if (it$iv13 == Composer.Companion.getEmpty()) {
                    Object value$iv11111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv11111113);
                    obj13 = value$iv11111113;
                } else {
                    obj13 = it$iv13;
                }
                navigationRequested$delegate = (MutableState) obj13;
                boolValueOf = Boolean.valueOf(startAnimation);
                if (($dirty & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2 | $composer2.changedInstance(artworkAlpha) | $composer2.changedInstance(artworkScale) | $composer2.changedInstance(artworkOffset) | $composer2.changed(initialOffsetPx) | $composer2.changed(overshootOffsetPx) | $composer2.changedInstance(artworkRotation) | $composer2.changedInstance(haloScale) | $composer2.changedInstance(robotReveal) | $composer2.changedInstance(robotFlightProgress) | $composer2.changedInstance(hologramReveal) | $composer2.changedInstance(wordmarkProgress) | $composer2.changedInstance(shinePosition);
                Object it$iv11110 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv11111114 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                    boolValueOf = boolValueOf;
                    $composer2.updateRememberedValue(value$iv11111114);
                    obj14 = value$iv11111114;
                } else {
                    Object value$iv11111115 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                    boolValueOf = boolValueOf;
                    $composer2.updateRememberedValue(value$iv11111115);
                    obj14 = value$iv11111115;
                }
                EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj14, $composer2, 14 & ($dirty >> 9));
                boolValueOf2 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                invalid$iv2 = $composer2.changedInstance(idleBlend);
                Object it$iv11111 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    Object value$iv11111116 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                    boolValueOf2 = boolValueOf2;
                    $composer2.updateRememberedValue(value$iv11111116);
                    obj15 = value$iv11111116;
                } else {
                    Object value$iv11111117 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                    boolValueOf2 = boolValueOf2;
                    $composer2.updateRememberedValue(value$iv11111117);
                    obj15 = value$iv11111117;
                }
                EffectsKt.LaunchedEffect(boolValueOf2, (Function2) obj15, $composer2, 0);
                boolValueOf3 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
                boolValueOf4 = Boolean.valueOf(isAppReady);
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (($dirty & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv3 = z3 | z4;
                Object it$iv11112 = $composer2.rememberedValue();
                if (!invalid$iv3) {
                    Object value$iv11111118 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                    boolValueOf3 = boolValueOf3;
                    boolValueOf4 = boolValueOf4;
                    $composer2.updateRememberedValue(value$iv11111118);
                    obj16 = value$iv11111118;
                } else {
                    Object value$iv11111119 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                    boolValueOf3 = boolValueOf3;
                    boolValueOf4 = boolValueOf4;
                    $composer2.updateRememberedValue(value$iv11111119);
                    obj16 = value$iv11111119;
                }
                EffectsKt.LaunchedEffect(boolValueOf3, boolValueOf4, (Function2) obj16, $composer2, 112 & $dirty);
                InfiniteTransition idleTransition7 = InfiniteTransitionKt.rememberInfiniteTransition("splash-idle", $composer2, 6, 0);
                State idlePhase$delegate7 = InfiniteTransitionKt.animateFloat(idleTransition7, -1.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1450, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "mascot-float", $composer2, 24960 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                State glowPhase$delegate7 = InfiniteTransitionKt.animateFloat(idleTransition7, 0.82f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1100, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "brand-glow", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                State robotOrbitAngle$delegate7 = InfiniteTransitionKt.animateFloat(idleTransition7, 0.0f, 6.2831855f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2800, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Restart, 0L, 4, (Object) null), "robot-orbit", $composer2, 24624 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
                float idleAmplitudePx7 = density7.toPx-0680j_4(Dp.constructor-impl(4.0f));
                float robotAmplitudeX7 = density7.toPx-0680j_4(Dp.constructor-impl(5.0f));
                float robotAmplitudeY7 = density7.toPx-0680j_4(Dp.constructor-impl(7.0f));
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv1215 = SnapshotStateKt.derivedStateOf(() -> {
                        return SplashScreen$lambda$28$0(r0, r1);
                    });
                    $composer2.updateRememberedValue(value$iv1215);
                    obj17 = value$iv1215;
                } else {
                    obj17 = objRememberedValue;
                }
                State robotMotionBlend$delegate7 = (State) obj17;
                it$iv14 = $composer2.rememberedValue();
                if (it$iv14 == Composer.Companion.getEmpty()) {
                    Object value$iv1216 = SnapshotStateKt.derivedStateOf(() -> {
                        return SplashScreen$lambda$30$0(r0);
                    });
                    $composer2.updateRememberedValue(value$iv1216);
                    obj18 = value$iv1216;
                } else {
                    obj18 = it$iv14;
                }
                State wordmarkSettled$delegate7 = (State) obj18;
                it$iv15 = $composer2.rememberedValue();
                if (it$iv15 == Composer.Companion.getEmpty()) {
                    Object value$iv1217 = SnapshotStateKt.derivedStateOf(() -> {
                        return SplashScreen$lambda$32$0(r0);
                    });
                    $composer2.updateRememberedValue(value$iv1217);
                    obj19 = value$iv1217;
                } else {
                    obj19 = it$iv15;
                }
                State showShine$delegate7 = (State) obj19;
                Modifier modifier$iv7 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.Companion.getBlack-0d7_KjU(), (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
                int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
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
                Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                BoxScope $this$SplashScreen_u24lambda_u24310 = BoxScopeInstance.INSTANCE;
                Alignment center7 = Alignment.Companion.getCenter();
                modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), WindowInsets_notMobileKt.getSafeDrawing(WindowInsets.Companion, $composer2, 6));
                z5 = true;
                invalid$iv4 = $composer2.changed(appName);
                Object it$iv11113 = $composer2.rememberedValue();
                if (!invalid$iv4) {
                    Object value$iv21111110 = (v1) -> {
                        return SplashScreen$lambda$34$0$0(r0, v1);
                    };
                    modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                    z5 = true;
                    $composer2.updateRememberedValue(value$iv21111110);
                    obj20 = value$iv21111110;
                } else {
                    Object value$iv21111111 = (v1) -> {
                        return SplashScreen$lambda$34$0$0(r0, v1);
                    };
                    modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                    z5 = true;
                    $composer2.updateRememberedValue(value$iv21111111);
                    obj20 = value$iv21111111;
                }
                boolean z11113 = isChristmasSeason;
                BoxWithConstraintsKt.BoxWithConstraints(SemanticsModifierKt.semantics(modifierWindowInsetsPadding, z5, (Function1) obj20), center7, false, ComposableLambdaKt.rememberComposableLambda(-1022703963, true, (v22, v23, v24) -> {
                    return SplashScreen$lambda$34$1(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, v22, v23, v24);
                }, $composer2, 54), $composer2, 3120, 4);
                ChristmasSnowStyle christmasSnowStyle7 = ChristmasSnowStyle.Splash;
                Modifier modifierMatchParentSize7 = $this$SplashScreen_u24lambda_u24310.matchParentSize(Modifier.Companion);
                if (!isChristmasSeason) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                ChristmasSnowKt.ChristmasSnowLayer(christmasSnowStyle7, modifierMatchParentSize7, z6, animatedSnow, $composer2, 6 | (7168 & ($dirty >> 6)), 0);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z11114 = isAppReady;
                boolean z11115 = isChristmasSeason;
                boolean z11116 = startAnimation;
                boolean z11117 = snowEnabled;
                boolean z11118 = animatedSnow;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return SplashScreen$lambda$35(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i6 = $dirty;
        i7 = 3072;
        $dirty = i6 | i7;
        if (($changed & 24576) == 0) {
            int i114 = $dirty;
            if ((i & 16) == 0) {
                i9 = 8192;
            } else {
                i9 = 8192;
            }
            $dirty = i114 | i9;
        }
        if (($changed & 196608) == 0) {
            int i115 = $dirty;
            if ((i & 32) == 0) {
                i8 = 65536;
            } else {
                i8 = 65536;
            }
            $dirty = i115 | i8;
        }
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            $composer2.startDefaults();
            if (($changed & 1) != 0) {
                if ((i & 2) != 0) {
                    isAppReady = true;
                }
                if ((i & 4) != 0) {
                    isChristmasSeason = false;
                }
                if ((i & 8) != 0) {
                    startAnimation = true;
                }
                if ((i & 16) != 0) {
                    snowEnabled = isChristmasSeason;
                    $dirty &= -57345;
                }
                if ((i & 32) != 0) {
                    animatedSnow = snowEnabled;
                    $dirty &= -458753;
                }
            } else {
                if ((i & 2) != 0) {
                    isAppReady = true;
                }
                if ((i & 4) != 0) {
                    isChristmasSeason = false;
                }
                if ((i & 8) != 0) {
                    startAnimation = true;
                }
                if ((i & 16) != 0) {
                    snowEnabled = isChristmasSeason;
                    $dirty &= -57345;
                }
                if ((i & 32) != 0) {
                    animatedSnow = snowEnabled;
                    $dirty &= -458753;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1107752759, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreen (SplashScreen.kt:108)");
            }
            appName = StringResourcesKt.stringResource(String0_commonMainKt.getCd_app_logo(Res.string.INSTANCE), $composer2, 0);
            CompositionLocal this_$iv8 = CompositionLocalsKt.getLocalDensity();
            Density density8 = (Density) $composer2.consume(this_$iv8);
            initialOffsetPx = density8.toPx-0680j_4(Dp.constructor-impl(52.0f));
            overshootOffsetPx = density8.toPx-0680j_4(Dp.constructor-impl(-7.0f));
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv21111112 = AnimatableKt.Animatable$default(0.1f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv21111112);
                obj = value$iv21111112;
            } else {
                obj = it$iv;
            }
            artworkAlpha = (Animatable) obj;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv21111113 = AnimatableKt.Animatable$default(0.72f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv21111113);
                obj2 = value$iv21111113;
            } else {
                obj2 = it$iv2;
            }
            artworkScale = (Animatable) obj2;
            it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv21111114 = AnimatableKt.Animatable$default(initialOffsetPx, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv21111114);
                obj3 = value$iv21111114;
            } else {
                obj3 = it$iv3;
            }
            artworkOffset = (Animatable) obj3;
            it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv21111115 = AnimatableKt.Animatable$default(-2.5f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv21111115);
                obj4 = value$iv21111115;
            } else {
                obj4 = it$iv4;
            }
            artworkRotation = (Animatable) obj4;
            it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv21111116 = AnimatableKt.Animatable$default(0.64f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv21111116);
                obj5 = value$iv21111116;
            } else {
                obj5 = it$iv5;
            }
            haloScale = (Animatable) obj5;
            it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv21111117 = AnimatableKt.Animatable$default(0.08f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv21111117);
                obj6 = value$iv21111117;
            } else {
                obj6 = it$iv6;
            }
            robotReveal = (Animatable) obj6;
            it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv21111118 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv21111118);
                obj7 = value$iv21111118;
            } else {
                obj7 = it$iv7;
            }
            robotFlightProgress = (Animatable) obj7;
            it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv21111119 = AnimatableKt.Animatable$default(0.05f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv21111119);
                obj8 = value$iv21111119;
            } else {
                obj8 = it$iv8;
            }
            hologramReveal = (Animatable) obj8;
            it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv225 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv225);
                obj9 = value$iv225;
            } else {
                obj9 = it$iv9;
            }
            wordmarkProgress = (Animatable) obj9;
            it$iv10 = $composer2.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv111111110 = AnimatableKt.Animatable$default(-0.25f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv111111110);
                obj10 = value$iv111111110;
            } else {
                obj10 = it$iv10;
            }
            shinePosition = (Animatable) obj10;
            it$iv11 = $composer2.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv111111111 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv111111111);
                obj11 = value$iv111111111;
            } else {
                obj11 = it$iv11;
            }
            idleBlend = (Animatable) obj11;
            it$iv12 = $composer2.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv111111112 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv111111112);
                obj12 = value$iv111111112;
            } else {
                obj12 = it$iv12;
            }
            introFinished$delegate = (MutableState) obj12;
            it$iv13 = $composer2.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv111111113 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv111111113);
                obj13 = value$iv111111113;
            } else {
                obj13 = it$iv13;
            }
            navigationRequested$delegate = (MutableState) obj13;
            boolValueOf = Boolean.valueOf(startAnimation);
            if (($dirty & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = z2 | $composer2.changedInstance(artworkAlpha) | $composer2.changedInstance(artworkScale) | $composer2.changedInstance(artworkOffset) | $composer2.changed(initialOffsetPx) | $composer2.changed(overshootOffsetPx) | $composer2.changedInstance(artworkRotation) | $composer2.changedInstance(haloScale) | $composer2.changedInstance(robotReveal) | $composer2.changedInstance(robotFlightProgress) | $composer2.changedInstance(hologramReveal) | $composer2.changedInstance(wordmarkProgress) | $composer2.changedInstance(shinePosition);
            Object it$iv11114 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv111111114 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                boolValueOf = boolValueOf;
                $composer2.updateRememberedValue(value$iv111111114);
                obj14 = value$iv111111114;
            } else {
                Object value$iv111111115 = (Function2) new SplashScreenKt$SplashScreen$1$1(startAnimation, introFinished$delegate, artworkAlpha, artworkScale, artworkOffset, initialOffsetPx, overshootOffsetPx, artworkRotation, haloScale, robotReveal, robotFlightProgress, hologramReveal, wordmarkProgress, shinePosition, null);
                boolValueOf = boolValueOf;
                $composer2.updateRememberedValue(value$iv111111115);
                obj14 = value$iv111111115;
            }
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) obj14, $composer2, 14 & ($dirty >> 9));
            boolValueOf2 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
            invalid$iv2 = $composer2.changedInstance(idleBlend);
            Object it$iv11115 = $composer2.rememberedValue();
            if (!invalid$iv2) {
                Object value$iv111111116 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                boolValueOf2 = boolValueOf2;
                $composer2.updateRememberedValue(value$iv111111116);
                obj15 = value$iv111111116;
            } else {
                Object value$iv111111117 = (Function2) new SplashScreenKt$SplashScreen$2$1(idleBlend, introFinished$delegate, null);
                boolValueOf2 = boolValueOf2;
                $composer2.updateRememberedValue(value$iv111111117);
                obj15 = value$iv111111117;
            }
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2) obj15, $composer2, 0);
            boolValueOf3 = Boolean.valueOf(SplashScreen$lambda$14(introFinished$delegate));
            boolValueOf4 = Boolean.valueOf(isAppReady);
            if (($dirty & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (($dirty & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            invalid$iv3 = z3 | z4;
            Object it$iv11116 = $composer2.rememberedValue();
            if (!invalid$iv3) {
                Object value$iv111111118 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                boolValueOf3 = boolValueOf3;
                boolValueOf4 = boolValueOf4;
                $composer2.updateRememberedValue(value$iv111111118);
                obj16 = value$iv111111118;
            } else {
                Object value$iv111111119 = (Function2) new SplashScreenKt$SplashScreen$3$1(isAppReady, function0, introFinished$delegate, navigationRequested$delegate, null);
                boolValueOf3 = boolValueOf3;
                boolValueOf4 = boolValueOf4;
                $composer2.updateRememberedValue(value$iv111111119);
                obj16 = value$iv111111119;
            }
            EffectsKt.LaunchedEffect(boolValueOf3, boolValueOf4, (Function2) obj16, $composer2, 112 & $dirty);
            InfiniteTransition idleTransition8 = InfiniteTransitionKt.rememberInfiniteTransition("splash-idle", $composer2, 6, 0);
            State idlePhase$delegate8 = InfiniteTransitionKt.animateFloat(idleTransition8, -1.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1450, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "mascot-float", $composer2, 24960 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
            State glowPhase$delegate8 = InfiniteTransitionKt.animateFloat(idleTransition8, 0.82f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(1100, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), RepeatMode.Reverse, 0L, 4, (Object) null), "brand-glow", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
            State robotOrbitAngle$delegate8 = InfiniteTransitionKt.animateFloat(idleTransition8, 0.0f, 6.2831855f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2800, 0, EasingKt.getLinearEasing(), 2, (Object) null), RepeatMode.Restart, 0L, 4, (Object) null), "robot-orbit", $composer2, 24624 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0);
            float idleAmplitudePx8 = density8.toPx-0680j_4(Dp.constructor-impl(4.0f));
            float robotAmplitudeX8 = density8.toPx-0680j_4(Dp.constructor-impl(5.0f));
            float robotAmplitudeY8 = density8.toPx-0680j_4(Dp.constructor-impl(7.0f));
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv1218 = SnapshotStateKt.derivedStateOf(() -> {
                    return SplashScreen$lambda$28$0(r0, r1);
                });
                $composer2.updateRememberedValue(value$iv1218);
                obj17 = value$iv1218;
            } else {
                obj17 = objRememberedValue;
            }
            State robotMotionBlend$delegate8 = (State) obj17;
            it$iv14 = $composer2.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv1219 = SnapshotStateKt.derivedStateOf(() -> {
                    return SplashScreen$lambda$30$0(r0);
                });
                $composer2.updateRememberedValue(value$iv1219);
                obj18 = value$iv1219;
            } else {
                obj18 = it$iv14;
            }
            State wordmarkSettled$delegate8 = (State) obj18;
            it$iv15 = $composer2.rememberedValue();
            if (it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv12110 = SnapshotStateKt.derivedStateOf(() -> {
                    return SplashScreen$lambda$32$0(r0);
                });
                $composer2.updateRememberedValue(value$iv12110);
                obj19 = value$iv12110;
            } else {
                obj19 = it$iv15;
            }
            State showShine$delegate8 = (State) obj19;
            Modifier modifier$iv8 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.Companion.getBlack-0d7_KjU(), (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
            BoxScope $this$SplashScreen_u24lambda_u24311 = BoxScopeInstance.INSTANCE;
            Alignment center8 = Alignment.Companion.getCenter();
            modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), WindowInsets_notMobileKt.getSafeDrawing(WindowInsets.Companion, $composer2, 6));
            z5 = true;
            invalid$iv4 = $composer2.changed(appName);
            Object it$iv11117 = $composer2.rememberedValue();
            if (!invalid$iv4) {
                Object value$iv211111110 = (v1) -> {
                    return SplashScreen$lambda$34$0$0(r0, v1);
                };
                modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                z5 = true;
                $composer2.updateRememberedValue(value$iv211111110);
                obj20 = value$iv211111110;
            } else {
                Object value$iv211111111 = (v1) -> {
                    return SplashScreen$lambda$34$0$0(r0, v1);
                };
                modifierWindowInsetsPadding = modifierWindowInsetsPadding;
                z5 = true;
                $composer2.updateRememberedValue(value$iv211111111);
                obj20 = value$iv211111111;
            }
            boolean z11119 = isChristmasSeason;
            BoxWithConstraintsKt.BoxWithConstraints(SemanticsModifierKt.semantics(modifierWindowInsetsPadding, z5, (Function1) obj20), center8, false, ComposableLambdaKt.rememberComposableLambda(-1022703963, true, (v22, v23, v24) -> {
                return SplashScreen$lambda$34$1(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, v22, v23, v24);
            }, $composer2, 54), $composer2, 3120, 4);
            ChristmasSnowStyle christmasSnowStyle8 = ChristmasSnowStyle.Splash;
            Modifier modifierMatchParentSize8 = $this$SplashScreen_u24lambda_u24311.matchParentSize(Modifier.Companion);
            if (!isChristmasSeason) {
                z6 = false;
            } else {
                z6 = false;
            }
            ChristmasSnowKt.ChristmasSnowLayer(christmasSnowStyle8, modifierMatchParentSize8, z6, animatedSnow, $composer2, 6 | (7168 & ($dirty >> 6)), 0);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z111110 = isAppReady;
            boolean z111111 = isChristmasSeason;
            boolean z111112 = startAnimation;
            boolean z111113 = snowEnabled;
            boolean z111114 = animatedSnow;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return SplashScreen$lambda$35(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SplashScreen$lambda$14(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void SplashScreen$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final void SplashScreen$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final float SplashScreen$lambda$22(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final float SplashScreen$lambda$23(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final float SplashScreen$lambda$24(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final float SplashScreen$lambda$29(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final float SplashScreen$lambda$28$0(Animatable $robotFlightProgress, Animatable $idleBlend) {
        float endOfFlight = RangesKt.coerceIn((((Number) $robotFlightProgress.getValue()).floatValue() - 0.88f) / 0.12f, 0.0f, 1.0f);
        return Math.max(((Number) $idleBlend.getValue()).floatValue(), endOfFlight);
    }

    private static final boolean SplashScreen$lambda$30$0(Animatable $wordmarkProgress) {
        return ((Number) $wordmarkProgress.getValue()).floatValue() >= 1.0f;
    }

    private static final boolean SplashScreen$lambda$32$0(Animatable $shinePosition) {
        float fFloatValue = ((Number) $shinePosition.getValue()).floatValue();
        return -0.06f <= fFloatValue && fFloatValue <= 1.06f;
    }

    private static final Unit SplashScreen$lambda$34$0$0(String $appName, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $appName);
        return Unit.INSTANCE;
    }

    private static final Unit SplashScreen$lambda$34$1$1$0$0(Animatable $artworkAlpha, Animatable $haloScale, State $glowPhase$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha((0.26f + (SplashScreen$lambda$23($glowPhase$delegate) * 0.2f)) * ((Number) $artworkAlpha.getValue()).floatValue());
        $this$graphicsLayer.setScaleX(((Number) $haloScale.getValue()).floatValue());
        $this$graphicsLayer.setScaleY(((Number) $haloScale.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    private static final Unit SplashScreen$lambda$34$1$1$1$0$0(Animatable $artworkAlpha, Animatable $artworkScale, Animatable $artworkOffset, float $idleAmplitudePx, Animatable $idleBlend, Animatable $artworkRotation, State $idlePhase$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number) $artworkAlpha.getValue()).floatValue());
        $this$graphicsLayer.setScaleX(((Number) $artworkScale.getValue()).floatValue());
        $this$graphicsLayer.setScaleY(((Number) $artworkScale.getValue()).floatValue());
        $this$graphicsLayer.setTranslationY(((Number) $artworkOffset.getValue()).floatValue() + ($idleAmplitudePx * SplashScreen$lambda$22($idlePhase$delegate) * ((Number) $idleBlend.getValue()).floatValue()));
        $this$graphicsLayer.setRotationZ(((Number) $artworkRotation.getValue()).floatValue() + (SplashScreen$lambda$22($idlePhase$delegate) * 0.35f * ((Number) $idleBlend.getValue()).floatValue()));
        return Unit.INSTANCE;
    }

    private static final Unit SplashScreen$lambda$34$1$1$1$1$0$0(Animatable $hologramReveal, float $robotAmplitudeY, Animatable $idleBlend, State $glowPhase$delegate, State $robotOrbitAngle$delegate, State $robotMotionBlend$delegate, State $idlePhase$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setCompositingStrategy-aDBOjCE(CompositingStrategy.Companion.getModulateAlpha--NrFUSI());
        $this$graphicsLayer.setAlpha(((Number) $hologramReveal.getValue()).floatValue() * (0.9f + (SplashScreen$lambda$23($glowPhase$delegate) * 0.1f)));
        float revealScale = 0.84f + (((Number) $hologramReveal.getValue()).floatValue() * 0.16f);
        float pulseScale = 1.0f + ((SplashScreen$lambda$23($glowPhase$delegate) - 0.82f) * 0.045f);
        $this$graphicsLayer.setScaleX(revealScale * pulseScale);
        $this$graphicsLayer.setScaleY($this$graphicsLayer.getScaleX());
        $this$graphicsLayer.setTranslationY($robotAmplitudeY * ((float) Math.sin(SplashScreen$lambda$24($robotOrbitAngle$delegate))) * SplashScreen$lambda$29($robotMotionBlend$delegate) * 0.16f);
        $this$graphicsLayer.setRotationZ(SplashScreen$lambda$22($idlePhase$delegate) * 0.35f * ((Number) $idleBlend.getValue()).floatValue());
        $this$graphicsLayer.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin(0.63f, 0.43f));
        return Unit.INSTANCE;
    }

    private static final Unit SplashScreen$lambda$34$1$1$1$1$1$0(Animatable $robotReveal, float $robotAmplitudeX, float $robotAmplitudeY, State $glowPhase$delegate, State $robotOrbitAngle$delegate, State $robotMotionBlend$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setCompositingStrategy-aDBOjCE(CompositingStrategy.Companion.getModulateAlpha--NrFUSI());
        $this$graphicsLayer.setAlpha(((Number) $robotReveal.getValue()).floatValue() * (0.92f + (SplashScreen$lambda$23($glowPhase$delegate) * 0.08f)));
        $this$graphicsLayer.setTranslationX($robotAmplitudeX * ((float) Math.cos(SplashScreen$lambda$24($robotOrbitAngle$delegate))) * SplashScreen$lambda$29($robotMotionBlend$delegate) * 0.72f);
        $this$graphicsLayer.setTranslationY($robotAmplitudeY * ((float) Math.sin(SplashScreen$lambda$24($robotOrbitAngle$delegate))) * SplashScreen$lambda$29($robotMotionBlend$delegate) * 0.72f);
        $this$graphicsLayer.setScaleX(1.0f + ((SplashScreen$lambda$23($glowPhase$delegate) - 0.82f) * 0.035f));
        $this$graphicsLayer.setScaleY($this$graphicsLayer.getScaleX());
        $this$graphicsLayer.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin(0.82f, 0.72f));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Unit SplashScreen$lambda$34$1$1$1$1$2$0(Animatable $robotReveal, Animatable $robotFlightProgress, float $robotAmplitudeX, float $robotAmplitudeY, State $robotOrbitAngle$delegate, State $robotMotionBlend$delegate, State $glowPhase$delegate, GraphicsLayerScope graphicsLayerScope) {
        Intrinsics.checkNotNullParameter(graphicsLayerScope, "$this$graphicsLayer");
        graphicsLayerScope.setCompositingStrategy-aDBOjCE(CompositingStrategy.Companion.getModulateAlpha--NrFUSI());
        graphicsLayerScope.setAlpha(((Number) $robotReveal.getValue()).floatValue());
        float flightProgress = ((Number) $robotFlightProgress.getValue()).floatValue();
        float remainingFlight = 1.0f - flightProgress;
        float flightArcY = (remainingFlight * 0.14f) + (((float) Math.sin(3.1415927f * flightProgress)) * 0.12f);
        float fCos = $robotAmplitudeX * ((float) Math.cos(SplashScreen$lambda$24($robotOrbitAngle$delegate))) * SplashScreen$lambda$29($robotMotionBlend$delegate);
        graphicsLayerScope.getSize-NH-jbRc();
        graphicsLayerScope.setTranslationX(fCos - ((Float.intBitsToFloat((int) (graphicsLayerScope >> 32)) * 0.7f) * remainingFlight));
        float fSin = $robotAmplitudeY * ((float) Math.sin(SplashScreen$lambda$24($robotOrbitAngle$delegate))) * SplashScreen$lambda$29($robotMotionBlend$delegate);
        graphicsLayerScope.getSize-NH-jbRc();
        graphicsLayerScope.setTranslationY(fSin + (Float.intBitsToFloat((int) graphicsLayerScope) * flightArcY));
        float revealScale = 0.9f + (((Number) $robotReveal.getValue()).floatValue() * 0.1f);
        float pulseScale = 1.0f + ((SplashScreen$lambda$23($glowPhase$delegate) - 0.82f) * 0.025f);
        graphicsLayerScope.setScaleX(revealScale * pulseScale);
        graphicsLayerScope.setScaleY(graphicsLayerScope.getScaleX());
        graphicsLayerScope.setRotationZ(((-7.0f) * remainingFlight) + (((float) Math.sin(SplashScreen$lambda$24($robotOrbitAngle$delegate))) * 1.25f * SplashScreen$lambda$29($robotMotionBlend$delegate)));
        graphicsLayerScope.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin(0.82f, 0.66f));
        return Unit.INSTANCE;
    }

    private static final Unit SplashScreen$lambda$34$1$1$1$2$0(float $wordmarkLiftPx, float $idleAmplitudePx, Animatable $idleBlend, State $idlePhase$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setTranslationY($wordmarkLiftPx - ((($idleAmplitudePx * SplashScreen$lambda$22($idlePhase$delegate)) * 0.3f) * ((Number) $idleBlend.getValue()).floatValue()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Unit SplashScreen$lambda$34$1$1$1$3$0$0$0(Animatable $wordmarkProgress, int $index, float $startFraction, float $endFraction, GraphicsLayerScope graphicsLayerScope) {
        float f;
        Intrinsics.checkNotNullParameter(graphicsLayerScope, "$this$graphicsLayer");
        float progress = RangesKt.coerceIn((((Number) $wordmarkProgress.getValue()).floatValue() - ($index * 0.063f)) / 0.27f, 0.0f, 1.0f);
        float eased = EasingKt.getFastOutSlowInEasing().transform(progress);
        if (eased < 0.78f) {
            f = 0.72f + ((eased / 0.78f) * 0.36f);
        } else {
            f = 1.08f - (((eased - 0.78f) / 0.22f) * 0.08f);
        }
        float letterScale = f;
        graphicsLayerScope.setCompositingStrategy-aDBOjCE(CompositingStrategy.Companion.getModulateAlpha--NrFUSI());
        graphicsLayerScope.setAlpha(eased);
        graphicsLayerScope.setScaleX(letterScale);
        graphicsLayerScope.setScaleY(letterScale);
        graphicsLayerScope.getSize-NH-jbRc();
        graphicsLayerScope.setTranslationY(Float.intBitsToFloat((int) graphicsLayerScope) * 0.1f * (1.0f - eased));
        graphicsLayerScope.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin(($startFraction + $endFraction) / 2.0f, 0.58f));
        return Unit.INSTANCE;
    }

    private static final Unit SplashScreen$lambda$34$1$1$1$3$0$1$0(float $startFraction, float $endFraction, ContentDrawScope $this$drawWithContent) {
        Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
        DrawScope $this$clipRect_u2drOu3jXo_u24default$iv = (DrawScope) $this$drawWithContent;
        float left$iv = Float.intBitsToFloat((int) ($this$drawWithContent.getSize-NH-jbRc() >> 32)) * $startFraction;
        float right$iv = Float.intBitsToFloat((int) ($this$drawWithContent.getSize-NH-jbRc() >> 32)) * $endFraction;
        float bottom$iv = Float.intBitsToFloat((int) $this$clipRect_u2drOu3jXo_u24default$iv.getSize-NH-jbRc());
        int clipOp$iv = ClipOp.Companion.getIntersect-rtfAjoo();
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$clipRect_u2drOu3jXo_u24default$iv.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            $this$withTransform_u24lambda_u240$iv$iv.getTransform().clipRect-N_I0leg(left$iv, 0.0f, right$iv, bottom$iv, clipOp$iv);
            $this$drawWithContent.drawContent();
            return Unit.INSTANCE;
        } finally {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
        }
    }

    private static final Unit SplashScreen$lambda$34$1$1$1$3$1$0(Animatable $shinePosition, Animatable $wordmarkProgress, ContentDrawScope $this$drawWithContent) {
        Intrinsics.checkNotNullParameter($this$drawWithContent, "$this$drawWithContent");
        float bandWidth = Float.intBitsToFloat((int) ($this$drawWithContent.getSize-NH-jbRc() >> 32)) * 0.12f;
        float center = Float.intBitsToFloat((int) ($this$drawWithContent.getSize-NH-jbRc() >> 32)) * ((Number) $shinePosition.getValue()).floatValue();
        DrawScope $this$clipRect_u2drOu3jXo_u24default$iv = (DrawScope) $this$drawWithContent;
        float left$iv = center - bandWidth;
        float right$iv = center + bandWidth;
        float bottom$iv = Float.intBitsToFloat((int) $this$clipRect_u2drOu3jXo_u24default$iv.getSize-NH-jbRc());
        int clipOp$iv = ClipOp.Companion.getIntersect-rtfAjoo();
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$clipRect_u2drOu3jXo_u24default$iv.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            $this$withTransform_u24lambda_u240$iv$iv.getTransform().clipRect-N_I0leg(left$iv, 0.0f, right$iv, bottom$iv, clipOp$iv);
            float right$iv2 = Float.intBitsToFloat((int) ($this$clipRect_u2drOu3jXo_u24default$iv.getSize-NH-jbRc() >> 32)) * ((Number) $wordmarkProgress.getValue()).floatValue();
            float bottom$iv2 = Float.intBitsToFloat((int) $this$clipRect_u2drOu3jXo_u24default$iv.getSize-NH-jbRc());
            int clipOp$iv2 = ClipOp.Companion.getIntersect-rtfAjoo();
            $this$withTransform_u24lambda_u240$iv$iv = $this$clipRect_u2drOu3jXo_u24default$iv.getDrawContext();
            previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
            try {
                $this$withTransform_u24lambda_u240$iv$iv.getTransform().clipRect-N_I0leg(0.0f, 0.0f, right$iv2, bottom$iv2, clipOp$iv2);
                $this$drawWithContent.drawContent();
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                return Unit.INSTANCE;
            } finally {
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            }
        } catch (Throwable th) {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            throw th;
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1022703963, startOffset = 12977, endOffset = 27420)
    @Composable
    private static final Unit SplashScreen$lambda$34$1(Density $density, State $glowPhase$delegate, Animatable $artworkAlpha, Animatable $haloScale, Animatable $artworkScale, Animatable $artworkOffset, float $idleAmplitudePx, State $idlePhase$delegate, Animatable $idleBlend, Animatable $artworkRotation, boolean $isChristmasSeason, Animatable $hologramReveal, float $robotAmplitudeY, State $robotOrbitAngle$delegate, Animatable $robotReveal, float $robotAmplitudeX, Animatable $robotFlightProgress, State $robotMotionBlend$delegate, Animatable $shinePosition, Animatable $wordmarkProgress, State $wordmarkSettled$delegate, State $showShine$delegate, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        float f;
        float f2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1022703963, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.splash.SplashScreen.<anonymous>.<anonymous> (SplashScreen.kt:317)");
            }
            boolean z = Dp.compareTo-0680j_4($this$BoxWithConstraints.getMaxHeight-D9Ej5fM(), $this$BoxWithConstraints.getMaxWidth-D9Ej5fM()) >= 0;
            boolean isPortrait = z;
            if (z) {
                f = ComparisonsKt.minOf(Dp.box-impl(Dp.constructor-impl(($this$BoxWithConstraints.getMaxHeight-D9Ej5fM() * 0.66f) + 0.0f)), Dp.box-impl(Dp.constructor-impl(660.0f))).unbox-impl();
            } else {
                f = ComparisonsKt.minOf(Dp.box-impl(Dp.constructor-impl(($this$BoxWithConstraints.getMaxHeight-D9Ej5fM() * 0.68f) + 0.0f)), Dp.box-impl(Dp.constructor-impl(500.0f))).unbox-impl();
            }
            float artworkHeight = f;
            if (isPortrait) {
                f2 = ComparisonsKt.minOf(Dp.box-impl(Dp.constructor-impl(($this$BoxWithConstraints.getMaxWidth-D9Ej5fM() * 0.9f) + 0.0f)), Dp.box-impl(Dp.constructor-impl((artworkHeight * 0.78f) + 0.0f)), Dp.box-impl(Dp.constructor-impl(520.0f))).unbox-impl();
            } else {
                f2 = ComparisonsKt.minOf(Dp.box-impl(Dp.constructor-impl(($this$BoxWithConstraints.getMaxWidth-D9Ej5fM() * 0.72f) + 0.0f)), Dp.box-impl(Dp.constructor-impl((artworkHeight * 0.82f) + 0.0f)), Dp.box-impl(Dp.constructor-impl(620.0f))).unbox-impl();
            }
            float wordmarkWidth = f2;
            float wordmarkHeight = Dp.constructor-impl((f2 * 0.180131f) + 0.0f);
            float wordmarkLiftPx = $density.toPx-0680j_4(isPortrait ? Dp.constructor-impl(-6.0f) : Dp.constructor-impl(-4.0f));
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, Integer.valueOf(compositeKeyHash$iv$iv), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            Modifier modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl((artworkHeight * 0.76f) + 0.0f));
            boolean invalid$iv = $composer.changed($glowPhase$delegate) | $composer.changedInstance($artworkAlpha) | $composer.changedInstance($haloScale);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v3) -> {
                    return SplashScreen$lambda$34$1$1$0$0(r0, r1, r2, v3);
                };
                modifier = modifier;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            BoxKt.Box(BackgroundKt.background$default(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.Color(4294258245L), 0.52f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.Color(4289799897L), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())}), 0L, 0.0f, 0, 14, (Object) null), RoundedCornerShapeKt.getCircleShape(), 0.0f, 4, (Object) null), $composer, 0);
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(18.0f), 0.0f, 2, (Object) null);
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), horizontalAlignment$iv, $composer, 48);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, Integer.valueOf(compositeKeyHash$iv$iv2), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Modifier modifierAspectRatio$default = AspectRatioKt.aspectRatio$default(SizeKt.height-3ABfNKs(Modifier.Companion, artworkHeight), 0.6769231f, false, 2, (Object) null);
            boolean invalid$iv2 = $composer.changedInstance($artworkAlpha) | $composer.changedInstance($artworkScale) | $composer.changedInstance($artworkOffset) | $composer.changed($idleAmplitudePx) | $composer.changed($idlePhase$delegate) | $composer.changedInstance($idleBlend) | $composer.changedInstance($artworkRotation);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v7) -> {
                    return SplashScreen$lambda$34$1$1$1$0$0(r0, r1, r2, r3, r4, r5, r6, v7);
                };
                modifierAspectRatio$default = modifierAspectRatio$default;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifier$iv3 = GraphicsLayerModifierKt.graphicsLayer(modifierAspectRatio$default, (Function1) obj2);
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv3);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, Integer.valueOf(compositeKeyHash$iv$iv3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            ImageKt.Image(ImageResourcesKt.painterResource($isChristmasSeason ? Drawable0_commonMainKt.getSplash_navidad(Res.drawable.INSTANCE) : Drawable0_commonMainKt.getSplash(Res.drawable.INSTANCE), $composer, 0), (String) null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, $composer, 25008 | Painter.$stable, 104);
            Painter painterM1828rememberSplashLayerPainteraW9wM = SplashLayerPainterKt.m1828rememberSplashLayerPainteraW9wM(Drawable0_commonMainKt.getSplash_hologram(Res.drawable.INSTANCE), SplashLayerPainterKt.getSplashHologramOffset(), $composer, 0);
            ContentScale fit = ContentScale.Companion.getFit();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            boolean invalid$iv3 = $composer.changedInstance($hologramReveal) | $composer.changed($glowPhase$delegate) | $composer.changed($robotAmplitudeY) | $composer.changed($robotOrbitAngle$delegate) | $composer.changed($idlePhase$delegate) | $composer.changedInstance($idleBlend);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (v7) -> {
                    return SplashScreen$lambda$34$1$1$1$1$0$0(r0, r1, r2, r3, r4, r5, r6, v7);
                };
                modifierFillMaxSize$default = modifierFillMaxSize$default;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            ImageKt.Image(painterM1828rememberSplashLayerPainteraW9wM, (String) null, GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default, (Function1) obj3), (Alignment) null, fit, 0.0f, (ColorFilter) null, $composer, 24624 | Painter.$stable, 104);
            Painter painterM1828rememberSplashLayerPainteraW9wM2 = SplashLayerPainterKt.m1828rememberSplashLayerPainteraW9wM($isChristmasSeason ? Drawable0_commonMainKt.getSplash_robot_trail_navidad(Res.drawable.INSTANCE) : Drawable0_commonMainKt.getSplash_robot_trail(Res.drawable.INSTANCE), SplashLayerPainterKt.getSplashTrailOffset(), $composer, 0);
            ContentScale fit2 = ContentScale.Companion.getFit();
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            boolean invalid$iv4 = $composer.changedInstance($robotReveal) | $composer.changed($glowPhase$delegate) | $composer.changed($robotAmplitudeX) | $composer.changed($robotOrbitAngle$delegate) | $composer.changed($robotAmplitudeY);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = (v6) -> {
                    return SplashScreen$lambda$34$1$1$1$1$1$0(r0, r1, r2, r3, r4, r5, v6);
                };
                modifierFillMaxSize$default2 = modifierFillMaxSize$default2;
                $composer.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            ImageKt.Image(painterM1828rememberSplashLayerPainteraW9wM2, (String) null, GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default2, (Function1) obj4), (Alignment) null, fit2, 0.0f, (ColorFilter) null, $composer, 24624 | Painter.$stable, 104);
            Painter painterM1828rememberSplashLayerPainteraW9wM3 = SplashLayerPainterKt.m1828rememberSplashLayerPainteraW9wM($isChristmasSeason ? Drawable0_commonMainKt.getSplash_robot_navidad(Res.drawable.INSTANCE) : Drawable0_commonMainKt.getSplash_robot(Res.drawable.INSTANCE), SplashLayerPainterKt.getSplashRobotOffset(), $composer, 0);
            ContentScale fit3 = ContentScale.Companion.getFit();
            Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            boolean invalid$iv5 = $composer.changedInstance($robotReveal) | $composer.changedInstance($robotFlightProgress) | $composer.changed($robotAmplitudeX) | $composer.changed($robotOrbitAngle$delegate) | $composer.changed($robotAmplitudeY) | $composer.changed($glowPhase$delegate);
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = (v7) -> {
                    return SplashScreen$lambda$34$1$1$1$1$2$0(r0, r1, r2, r3, r4, r5, r6, v7);
                };
                modifierFillMaxSize$default3 = modifierFillMaxSize$default3;
                $composer.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            ImageKt.Image(painterM1828rememberSplashLayerPainteraW9wM3, (String) null, GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default3, (Function1) obj5), (Alignment) null, fit3, 0.0f, (ColorFilter) null, $composer, 24624 | Painter.$stable, 104);
            $composer.endNode();
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            Modifier modifier2 = SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, wordmarkWidth), wordmarkHeight);
            boolean invalid$iv6 = $composer.changed(wordmarkLiftPx) | $composer.changed($idleAmplitudePx) | $composer.changed($idlePhase$delegate) | $composer.changedInstance($idleBlend);
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = (v4) -> {
                    return SplashScreen$lambda$34$1$1$1$2$0(r0, r1, r2, r3, v4);
                };
                modifier2 = modifier2;
                $composer.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            Modifier modifier$iv4 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj6);
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv4);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
            Painter wordmark = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getSplash_wordmark(Res.drawable.INSTANCE), $composer, 0);
            if (((Boolean) $wordmarkSettled$delegate.getValue()).booleanValue()) {
                $composer.startReplaceGroup(-387134355);
                ImageKt.Image(wordmark, (String) null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, $composer, 25008 | Painter.$stable, 104);
            } else {
                $composer.startReplaceGroup(-386756403);
                int lastIndex = ArraysKt.getLastIndex(WordmarkLetterStops);
                for (int i = 0; i < lastIndex; i++) {
                    int index = i;
                    float startFraction = WordmarkLetterStops[index];
                    float endFraction = WordmarkLetterStops[index + 1];
                    ContentScale fit4 = ContentScale.Companion.getFit();
                    Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    boolean invalid$iv7 = $composer.changedInstance($wordmarkProgress) | $composer.changed(index) | $composer.changed(startFraction) | $composer.changed(endFraction);
                    Object it$iv7 = $composer.rememberedValue();
                    if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv7 = (v4) -> {
                            return SplashScreen$lambda$34$1$1$1$3$0$0$0(r0, r1, r2, r3, v4);
                        };
                        modifierFillMaxSize$default4 = modifierFillMaxSize$default4;
                        $composer.updateRememberedValue(value$iv7);
                        obj7 = value$iv7;
                    } else {
                        obj7 = it$iv7;
                    }
                    Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default4, (Function1) obj7);
                    boolean invalid$iv8 = $composer.changed(startFraction) | $composer.changed(endFraction);
                    Object it$iv8 = $composer.rememberedValue();
                    if (invalid$iv8 || it$iv8 == Composer.Companion.getEmpty()) {
                        Object value$iv8 = (v2) -> {
                            return SplashScreen$lambda$34$1$1$1$3$0$1$0(r0, r1, v2);
                        };
                        modifierGraphicsLayer = modifierGraphicsLayer;
                        $composer.updateRememberedValue(value$iv8);
                        obj8 = value$iv8;
                    } else {
                        obj8 = it$iv8;
                    }
                    ImageKt.Image(wordmark, (String) null, DrawModifierKt.drawWithContent(modifierGraphicsLayer, (Function1) obj8), (Alignment) null, fit4, 0.0f, (ColorFilter) null, $composer, 24624 | Painter.$stable, 104);
                }
            }
            $composer.endReplaceGroup();
            if (((Boolean) $showShine$delegate.getValue()).booleanValue()) {
                $composer.startReplaceGroup(-384041330);
                ContentScale fit5 = ContentScale.Companion.getFit();
                ColorFilter colorFilter = ColorFilter.Companion.tint-xETnrds$default(ColorFilter.Companion, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.46f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0, 2, (Object) null);
                Modifier modifierFillMaxSize$default5 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                boolean invalid$iv9 = $composer.changedInstance($shinePosition) | $composer.changedInstance($wordmarkProgress);
                Object it$iv9 = $composer.rememberedValue();
                if (invalid$iv9 || it$iv9 == Composer.Companion.getEmpty()) {
                    Object value$iv9 = (v2) -> {
                        return SplashScreen$lambda$34$1$1$1$3$1$0(r0, r1, v2);
                    };
                    modifierFillMaxSize$default5 = modifierFillMaxSize$default5;
                    $composer.updateRememberedValue(value$iv9);
                    obj9 = value$iv9;
                } else {
                    obj9 = it$iv9;
                }
                ImageKt.Image(wordmark, (String) null, DrawModifierKt.drawWithContent(modifierFillMaxSize$default5, (Function1) obj9), (Alignment) null, fit5, 0.0f, colorFilter, $composer, 1597488 | Painter.$stable, 40);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-382795068);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            $composer.endNode();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
