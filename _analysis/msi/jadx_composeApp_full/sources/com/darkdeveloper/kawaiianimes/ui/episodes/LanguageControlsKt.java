package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.TooltipArea_desktopKt;
import androidx.compose.foundation.TooltipPlacement;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.CheckCircleKt;
import androidx.compose.material.icons.rounded.FileDownloadKt;
import androidx.compose.material.icons.rounded.LockKt;
import androidx.compose.material.icons.rounded.PlayArrowKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: LanguageControls.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/episodes/LanguageControlsKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001as\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u0005H\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\r\u001a\u001f\u0010\u0012\u001a\u00020\u0001H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u0013\u001a5\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u0016\u001aG\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u001a\u001a9\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u001f\u001a\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001dH\u0002¨\u0006#²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020'X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020'X\u008a\u0084\u0002"}, d2 = {"LanguageOption", "", "language", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "focused", "", "isPremium", "downloaded", "onFocus", "Lkotlin/Function0;", "onPlay", "onDownload", "preferred", "(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DownloadedBadge", "(Landroidx/compose/runtime/Composer;I)V", "DownloadButton", "onClick", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PlayButton", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ResumeBanner", "positionMs", "", "durationMs", "(JJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "formatResumeTime", "", "milliseconds", "KawaiiAnimesKMP:composeApp", "borderColor", "Landroidx/compose/ui/graphics/Color;", "scale", "", "animated", "alpha"})
@SourceDebugExtension({"SMAP\nLanguageControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageControls.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageControlsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,262:1\n1047#2,6:263\n1047#2,6:273\n1047#2,6:422\n1047#2,6:472\n1047#2,6:478\n1047#2,6:519\n1047#2,6:525\n1047#2,6:531\n1047#2,6:615\n142#3:269\n142#3:270\n148#3:271\n142#3:272\n142#3:279\n142#3:280\n142#3:312\n142#3:346\n142#3:388\n142#3:436\n142#3:437\n142#3:466\n142#3:471\n142#3:484\n142#3:485\n142#3:514\n142#3:565\n142#3:566\n142#3:611\n142#3:612\n142#3:613\n142#3:614\n142#3:652\n87#4:281\n85#4,8:282\n87#4:347\n83#4,10:348\n94#4:383\n94#4:435\n87#4,6:537\n94#4:606\n81#5,6:290\n88#5,6:305\n81#5,6:324\n88#5,6:339\n81#5,6:358\n88#5,6:373\n96#5:382\n96#5:386\n81#5,6:400\n88#5,6:415\n96#5:430\n96#5:434\n81#5,6:444\n88#5,6:459\n96#5:469\n81#5,6:492\n88#5,6:507\n96#5:517\n81#5,6:543\n88#5,6:558\n81#5,6:577\n88#5,6:592\n96#5:601\n96#5:605\n81#5,6:630\n88#5,6:645\n96#5:655\n402#6,9:296\n411#6:311\n402#6,9:330\n411#6:345\n402#6,9:364\n411#6,3:379\n412#6,2:384\n402#6,9:406\n411#6:421\n412#6,2:428\n412#6,2:432\n402#6,9:450\n411#6:465\n412#6,2:467\n402#6,9:498\n411#6:513\n412#6,2:515\n402#6,9:549\n411#6:564\n402#6,9:583\n411#6,3:598\n412#6,2:603\n402#6,9:636\n411#6:651\n412#6,2:653\n99#7:313\n95#7,10:314\n106#7:387\n99#7:389\n95#7,10:390\n106#7:431\n99#7,6:438\n106#7:470\n99#7,6:486\n106#7:518\n70#8:567\n67#8,9:568\n77#8:602\n70#8:621\n68#8,8:622\n77#8:656\n85#9:607\n85#9:608\n85#9:609\n85#9:610\n*S KotlinDebug\n*F\n+ 1 LanguageControls.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageControlsKt\n*L\n88#1:263,6\n97#1:273,6\n130#1:422,6\n193#1:472,6\n195#1:478,6\n210#1:519,6\n211#1:525,6\n228#1:531,6\n176#1:615,6\n92#1:269\n93#1:270\n96#1:271\n96#1:272\n101#1:279\n102#1:280\n104#1:312\n105#1:346\n126#1:388\n144#1:436\n145#1:437\n148#1:466\n192#1:471\n196#1:484\n198#1:485\n201#1:514\n239#1:565\n243#1:566\n163#1:611\n165#1:612\n172#1:613\n175#1:614\n183#1:652\n86#1:281\n86#1:282,8\n106#1:347\n106#1:348,10\n106#1:383\n86#1:435\n227#1:537,6\n227#1:606\n86#1:290,6\n86#1:305,6\n104#1:324,6\n104#1:339,6\n106#1:358,6\n106#1:373,6\n106#1:382\n104#1:386\n126#1:400,6\n126#1:415,6\n126#1:430\n86#1:434\n143#1:444,6\n143#1:459,6\n143#1:469\n191#1:492,6\n191#1:507,6\n191#1:517\n227#1:543,6\n227#1:558,6\n240#1:577,6\n240#1:592,6\n240#1:601\n227#1:605\n170#1:630,6\n170#1:645,6\n170#1:655\n86#1:296,9\n86#1:311\n104#1:330,9\n104#1:345\n106#1:364,9\n106#1:379,3\n104#1:384,2\n126#1:406,9\n126#1:421\n126#1:428,2\n86#1:432,2\n143#1:450,9\n143#1:465\n143#1:467,2\n191#1:498,9\n191#1:513\n191#1:515,2\n227#1:549,9\n227#1:564\n240#1:583,9\n240#1:598,3\n227#1:603,2\n170#1:636,9\n170#1:651\n170#1:653,2\n104#1:313\n104#1:314,10\n104#1:387\n126#1:389\n126#1:390,10\n126#1:431\n143#1:438,6\n143#1:470\n191#1:486,6\n191#1:518\n240#1:567\n240#1:568,9\n240#1:602\n170#1:621\n170#1:622,8\n170#1:656\n72#1:607\n81#1:608\n217#1:609\n222#1:610\n*E\n"})
public final class LanguageControlsKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit LanguageOption$lambda$6(AnimeLanguage $language, boolean $focused, boolean $isPremium, boolean $downloaded, Function0 $onFocus, Function0 $onPlay, Function0 $onDownload, boolean $preferred, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        LanguageOption($language, $focused, $isPremium, $downloaded, $onFocus, $onPlay, $onDownload, $preferred, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit DownloadedBadge$lambda$1(int $$changed, Composer $composer, int $force) {
        DownloadedBadge($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit DownloadButton$lambda$2(boolean $isPremium, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        DownloadButton($isPremium, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit PlayButton$lambda$3(AnimeLanguage $language, boolean $downloaded, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        PlayButton($language, $downloaded, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ResumeBanner$lambda$6(long $positionMs, long $durationMs, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        ResumeBanner($positionMs, $durationMs, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x02db  */
    /* JADX WARN: Code duplicated, block: B:101:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:104:0x030e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0312  */
    /* JADX WARN: Code duplicated, block: B:108:0x031d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0321  */
    /* JADX WARN: Code duplicated, block: B:115:0x0342  */
    /* JADX WARN: Code duplicated, block: B:119:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:122:0x0400  */
    /* JADX WARN: Code duplicated, block: B:123:0x040c  */
    /* JADX WARN: Code duplicated, block: B:126:0x04df  */
    /* JADX WARN: Code duplicated, block: B:129:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:130:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:133:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:136:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:137:0x0606  */
    /* JADX WARN: Code duplicated, block: B:140:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:141:0x06da  */
    /* JADX WARN: Code duplicated, block: B:144:0x074f  */
    /* JADX WARN: Code duplicated, block: B:145:0x077d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0805  */
    /* JADX WARN: Code duplicated, block: B:151:0x0819  */
    /* JADX WARN: Code duplicated, block: B:152:0x0825  */
    /* JADX WARN: Code duplicated, block: B:155:0x0895  */
    /* JADX WARN: Code duplicated, block: B:156:0x0899  */
    /* JADX WARN: Code duplicated, block: B:159:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:160:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:165:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:169:0x0919  */
    /* JADX WARN: Code duplicated, block: B:170:0x0945  */
    /* JADX WARN: Code duplicated, block: B:174:0x096c  */
    /* JADX WARN: Code duplicated, block: B:177:0x097e  */
    /* JADX WARN: Code duplicated, block: B:180:0x099a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x014f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0153  */
    /* JADX WARN: Code duplicated, block: B:67:0x0160  */
    /* JADX WARN: Code duplicated, block: B:69:0x0169  */
    /* JADX WARN: Code duplicated, block: B:72:0x0172  */
    /* JADX WARN: Code duplicated, block: B:75:0x0183  */
    /* JADX WARN: Code duplicated, block: B:76:0x018a  */
    /* JADX WARN: Code duplicated, block: B:78:0x018f  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:88:0x0226  */
    /* JADX WARN: Code duplicated, block: B:92:0x0259  */
    /* JADX WARN: Code duplicated, block: B:93:0x0261  */
    /* JADX WARN: Code duplicated, block: B:96:0x029d  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a5  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -306215289, startOffset = 2858, endOffset = 6014)
    @Composable
    public static final void LanguageOption(AnimeLanguage language, boolean focused, boolean isPremium, boolean downloaded, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, boolean preferred, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long jM548getPrimaryColor0d7_KjU;
        float f;
        State scale$delegate;
        Modifier modifier;
        boolean invalid$iv;
        Object obj;
        float f2;
        float f3;
        Modifier modifier2;
        Object it$iv;
        Object obj2;
        MutableInteractionSource mutableInteractionSource;
        Indication indication;
        boolean z2;
        String str;
        Role role;
        boolean z3;
        boolean z4;
        boolean invalid$iv2;
        Object obj3;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        RowScope $this$LanguageOption_u24lambda_u245_u240;
        Function0 factory$iv$iv$iv3;
        String shortName;
        Function0 factory$iv$iv$iv4;
        AnimeLanguage animeLanguage;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean invalid$iv3;
        Object obj4;
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(function0, "onFocus");
        Intrinsics.checkNotNullParameter(function1, "onPlay");
        Intrinsics.checkNotNullParameter(function2, "onDownload");
        Composer $composer2 = $composer.startRestartGroup(-306215289);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(language.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focused) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(isPremium) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(downloaded) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
        }
        if ((i & 128) == 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(preferred) ? 8388608 : 4194304;
            }
            if (($dirty & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 128) != 0) {
                    preferred = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-306215289, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageOption (LanguageControls.kt:69)");
                }
                if (focused) {
                    jM548getPrimaryColor0d7_KjU = language.m548getPrimaryColor0d7_KjU();
                } else if (downloaded) {
                    jM548getPrimaryColor0d7_KjU = Color.copy-wmQWz5c$default(language.m548getPrimaryColor0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    jM548getPrimaryColor0d7_KjU = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                State borderColor$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(jM548getPrimaryColor0d7_KjU, AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), "languageBorder", (Function1) null, $composer2, 432, 8);
                if (focused) {
                    f = 1.04f;
                } else {
                    f = 1.0f;
                }
                scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(260, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "languageScale", (Function1) null, $composer2, 3072, 20);
                modifier = Modifier.Companion;
                invalid$iv = $composer2.changed(scale$delegate);
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv = (v1) -> {
                        return LanguageOption$lambda$2$0(r0, v1);
                    };
                    modifier = modifier;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv2;
                }
                Modifier modifier3 = SizeKt.width-3ABfNKs(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), Dp.constructor-impl(268.0f));
                if (focused) {
                    f2 = Dp.constructor-impl(22.0f);
                } else {
                    f2 = Dp.constructor-impl(0.0f);
                }
                Modifier modifier4 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(modifier3, f2, DesktopLanguageScreenKt.getCardShape(), false, language.m548getPrimaryColor0d7_KjU(), language.m548getPrimaryColor0d7_KjU(), 4, (Object) null), DesktopLanguageScreenKt.getCardShape()), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.58f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                if (focused) {
                    f3 = Dp.constructor-impl(2.5f);
                } else {
                    f3 = Dp.constructor-impl(1.0f);
                }
                modifier2 = BorderKt.border-xT4_qwU(modifier4, f3, ((Color) borderColor$delegate.getValue()).unbox-impl(), DesktopLanguageScreenKt.getCardShape());
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv;
                }
                mutableInteractionSource = (MutableInteractionSource) obj2;
                indication = null;
                z2 = false;
                str = null;
                role = null;
                if (($dirty & 57344) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (($dirty & 458752) == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv2 = z3 | z4;
                Object it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    Modifier modifier5 = modifier2;
                    Object value$iv3 = () -> {
                        return LanguageOption$lambda$4$0(r0, r1);
                    };
                    modifier2 = modifier5;
                    mutableInteractionSource = mutableInteractionSource;
                    indication = null;
                    z2 = false;
                    str = null;
                    role = null;
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv3;
                }
                Modifier modifier$iv = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-O2vRcR0$default(modifier2, mutableInteractionSource, indication, z2, str, role, (Function0) obj3, 28, (Object) null), Dp.constructor-impl(20.0f));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
                Modifier modifier$iv2 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                $this$LanguageOption_u24lambda_u245_u240 = RowScopeInstance.INSTANCE;
                LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY(language, null, Dp.constructor-impl(34.0f), Dp.constructor-impl(24.0f), Dp.constructor-impl(4.0f), $composer2, 28032 | (14 & $dirty), 2);
                Modifier modifier$iv3 = Modifier.Companion;
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(language.getDisplayName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, DesktopLanguageScreenKt.getTextShade(), (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 1573248, 0, 131002);
                if (preferred) {
                    shortName = language.getShortName() + " · ★ Preferido";
                } else {
                    shortName = language.getShortName();
                }
                TextKt.Text-Nvy7gAk(shortName, (Modifier) null, language.m548getPrimaryColor0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, DesktopLanguageScreenKt.getTextShade(), (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 102236160, 0, 130746);
                $composer2.endNode();
                if (downloaded) {
                    $composer2.startReplaceGroup(1002804216);
                    SpacerKt.Spacer(RowScope.weight$default($this$LanguageOption_u24lambda_u245_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                    DownloadedBadge($composer2, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(1002905121);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv4 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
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
                RowScope $this$LanguageOption_u24lambda_u245_u241 = RowScopeInstance.INSTANCE;
                animeLanguage = language;
                z5 = downloaded;
                if (($dirty & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (($dirty & 458752) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                invalid$iv3 = z6 | z7;
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = () -> {
                        return LanguageOption$lambda$5$1$0$0(r0, r1);
                    };
                    animeLanguage = animeLanguage;
                    z5 = z5;
                    $composer2.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv4;
                }
                PlayButton(animeLanguage, z5, (Function0) obj4, RowScope.weight$default($this$LanguageOption_u24lambda_u245_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, (14 & $dirty) | (112 & ($dirty >> 6)), 0);
                if (!downloaded) {
                    $composer2.startReplaceGroup(1525859123);
                    DownloadButton(isPremium, function2, $composer2, (14 & ($dirty >> 6)) | (112 & ($dirty >> 15)));
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(57049258);
                    $composer2.endReplaceGroup();
                }
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z8 = preferred;
                scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                    return LanguageOption$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
                });
            }
        }
        i2 = $dirty;
        i3 = User32.WS_CAPTION;
        $dirty = i2 | i3;
        if (($dirty & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 128) != 0) {
                preferred = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-306215289, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.LanguageOption (LanguageControls.kt:69)");
            }
            if (focused) {
                jM548getPrimaryColor0d7_KjU = language.m548getPrimaryColor0d7_KjU();
            } else if (downloaded) {
                jM548getPrimaryColor0d7_KjU = Color.copy-wmQWz5c$default(language.m548getPrimaryColor0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                jM548getPrimaryColor0d7_KjU = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State borderColor$delegate2 = SingleValueAnimationKt.animateColorAsState-euL9pac(jM548getPrimaryColor0d7_KjU, AnimationSpecKt.tween$default(400, 0, (Easing) null, 6, (Object) null), "languageBorder", (Function1) null, $composer2, 432, 8);
            if (focused) {
                f = 1.04f;
            } else {
                f = 1.0f;
            }
            scale$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(260, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "languageScale", (Function1) null, $composer2, 3072, 20);
            modifier = Modifier.Companion;
            invalid$iv = $composer2.changed(scale$delegate);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv5 = (v1) -> {
                    return LanguageOption$lambda$2$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv5);
                obj = value$iv5;
            } else {
                Object value$iv6 = (v1) -> {
                    return LanguageOption$lambda$2$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv6);
                obj = value$iv6;
            }
            Modifier modifier6 = SizeKt.width-3ABfNKs(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), Dp.constructor-impl(268.0f));
            if (focused) {
                f2 = Dp.constructor-impl(22.0f);
            } else {
                f2 = Dp.constructor-impl(0.0f);
            }
            Modifier modifier7 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(ShadowKt.shadow-s4CzXII$default(modifier6, f2, DesktopLanguageScreenKt.getCardShape(), false, language.m548getPrimaryColor0d7_KjU(), language.m548getPrimaryColor0d7_KjU(), 4, (Object) null), DesktopLanguageScreenKt.getCardShape()), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.58f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            if (focused) {
                f3 = Dp.constructor-impl(2.5f);
            } else {
                f3 = Dp.constructor-impl(1.0f);
            }
            modifier2 = BorderKt.border-xT4_qwU(modifier7, f3, ((Color) borderColor$delegate2.getValue()).unbox-impl(), DesktopLanguageScreenKt.getCardShape());
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv7 = InteractionSourceKt.MutableInteractionSource();
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv7);
                obj2 = value$iv7;
            } else {
                obj2 = it$iv;
            }
            mutableInteractionSource = (MutableInteractionSource) obj2;
            indication = null;
            z2 = false;
            str = null;
            role = null;
            if (($dirty & 57344) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (($dirty & 458752) == 131072) {
                z4 = true;
            } else {
                z4 = false;
            }
            invalid$iv2 = z3 | z4;
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Modifier modifier8 = modifier2;
                Object value$iv8 = () -> {
                    return LanguageOption$lambda$4$0(r0, r1);
                };
                modifier2 = modifier8;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z2 = false;
                str = null;
                role = null;
                $composer2.updateRememberedValue(value$iv8);
                obj3 = value$iv8;
            } else {
                Modifier modifier9 = modifier2;
                Object value$iv9 = () -> {
                    return LanguageOption$lambda$4$0(r0, r1);
                };
                modifier2 = modifier9;
                mutableInteractionSource = mutableInteractionSource;
                indication = null;
                z2 = false;
                str = null;
                role = null;
                $composer2.updateRememberedValue(value$iv9);
                obj3 = value$iv9;
            }
            Modifier modifier$iv5 = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-O2vRcR0$default(modifier2, mutableInteractionSource, indication, z2, str, role, (Function0) obj3, 28, (Object) null), Dp.constructor-impl(20.0f));
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 6);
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
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Modifier modifier$iv6 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 54);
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
            $this$LanguageOption_u24lambda_u245_u240 = RowScopeInstance.INSTANCE;
            LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY(language, null, Dp.constructor-impl(34.0f), Dp.constructor-impl(24.0f), Dp.constructor-impl(4.0f), $composer2, 28032 | (14 & $dirty), 2);
            Modifier modifier$iv7 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 0);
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
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(language.getDisplayName(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, DesktopLanguageScreenKt.getTextShade(), (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 1573248, 0, 131002);
            if (preferred) {
                shortName = language.getShortName() + " · ★ Preferido";
            } else {
                shortName = language.getShortName();
            }
            TextKt.Text-Nvy7gAk(shortName, (Modifier) null, language.m548getPrimaryColor0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, TextUnitKt.getSp(1), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, DesktopLanguageScreenKt.getTextShade(), (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 102236160, 0, 130746);
            $composer2.endNode();
            if (downloaded) {
                $composer2.startReplaceGroup(1002804216);
                SpacerKt.Spacer(RowScope.weight$default($this$LanguageOption_u24lambda_u245_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                DownloadedBadge($composer2, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1002905121);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv8 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 54);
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
            RowScope $this$LanguageOption_u24lambda_u245_u242 = RowScopeInstance.INSTANCE;
            animeLanguage = language;
            z5 = downloaded;
            if (($dirty & 57344) == 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (($dirty & 458752) == 131072) {
                z7 = true;
            } else {
                z7 = false;
            }
            invalid$iv3 = z6 | z7;
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv3) {
                Object value$iv10 = () -> {
                    return LanguageOption$lambda$5$1$0$0(r0, r1);
                };
                animeLanguage = animeLanguage;
                z5 = z5;
                $composer2.updateRememberedValue(value$iv10);
                obj4 = value$iv10;
            } else {
                Object value$iv11 = () -> {
                    return LanguageOption$lambda$5$1$0$0(r0, r1);
                };
                animeLanguage = animeLanguage;
                z5 = z5;
                $composer2.updateRememberedValue(value$iv11);
                obj4 = value$iv11;
            }
            PlayButton(animeLanguage, z5, (Function0) obj4, RowScope.weight$default($this$LanguageOption_u24lambda_u245_u242, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, (14 & $dirty) | (112 & ($dirty >> 6)), 0);
            if (!downloaded) {
                $composer2.startReplaceGroup(1525859123);
                DownloadButton(isPremium, function2, $composer2, (14 & ($dirty >> 6)) | (112 & ($dirty >> 15)));
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(57049258);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z9 = preferred;
            scopeUpdateScopeEndRestartGroup.updateScope((v10, v11) -> {
                return LanguageOption$lambda$6(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, v10, v11);
            });
        }
    }

    private static final float LanguageOption$lambda$1(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit LanguageOption$lambda$2$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(LanguageOption$lambda$1($scale$delegate));
        $this$graphicsLayer.setScaleY(LanguageOption$lambda$1($scale$delegate));
        return Unit.INSTANCE;
    }

    private static final Unit LanguageOption$lambda$4$0(Function0 $onFocus, Function0 $onPlay) {
        $onFocus.invoke();
        $onPlay.invoke();
        return Unit.INSTANCE;
    }

    private static final Unit LanguageOption$lambda$5$1$0$0(Function0 $onFocus, Function0 $onPlay) {
        $onFocus.invoke();
        $onPlay.invoke();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1773635424, startOffset = 6036, endOffset = 6612)
    @Composable
    private static final void DownloadedBadge(Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1773635424);
        if (!$composer2.shouldExecute($changed != 0, $changed & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1773635424, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DownloadedBadge (LanguageControls.kt:141)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(ColorKt.Color(4284922730L), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(9.0f), Dp.constructor-impl(4.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), ColorKt.Color(4284922730L), $composer2, 3504, 0);
            TextKt.Text-Nvy7gAk("Descargado", (Modifier) null, ColorKt.Color(4284922730L), (TextAutoSize) null, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 27648, 237482);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v1, v2) -> {
                return DownloadedBadge$lambda$1(r1, v1, v2);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1924990202, startOffset = 6676, endOffset = 8068)
    @Composable
    private static void DownloadButton(boolean isPremium, Function0<Unit> function0, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(-1924990202);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(isPremium) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1924990202, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DownloadButton (LanguageControls.kt:154)");
            }
            TooltipArea_desktopKt.TooltipArea(ComposableLambdaKt.rememberComposableLambda(-131527221, true, (v1, v2) -> {
                return DownloadButton$lambda$0(r2, v1, v2);
            }, $composer2, 54), (Modifier) null, 350, (TooltipPlacement) null, ComposableLambdaKt.rememberComposableLambda(446111559, true, (v2, v3) -> {
                return DownloadButton$lambda$1(r6, r7, v2, v3);
            }, $composer2, 54), $composer2, 24966, 10);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return DownloadButton$lambda$2(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -131527221, startOffset = 6773, endOffset = 7200)
    @Composable
    private static final Unit DownloadButton$lambda$0(boolean $isPremium, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-131527221, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DownloadButton.<anonymous> (LanguageControls.kt:157)");
            }
            TextKt.Text-Nvy7gAk($isPremium ? "Descargar y abrir Mis descargas" : "Descargar requiere Premium", PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f))), ColorKt.Color(4027584536L), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f), Dp.constructor-impl(8.0f)), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262120);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 446111559, startOffset = 7235, endOffset = 8066)
    @Composable
    private static final Unit DownloadButton$lambda$1(boolean $isPremium, Function0 $onClick, Composer $composer, int $changed) {
        Object obj;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(446111559, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.DownloadButton.<anonymous> (LanguageControls.kt:169)");
            }
            Modifier modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), $isPremium ? 0.16f : 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), $isPremium ? 0.28f : 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape());
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, $isPremium, (String) null, (Role) null, $onClick, 24, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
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
            IconKt.Icon-ww6aTOc($isPremium ? FileDownloadKt.getFileDownload(Icons.Rounded.INSTANCE) : LockKt.getLock(Icons.Rounded.INSTANCE), "Descargar", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), $isPremium ? 1.0f : 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 432, 0);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x0116  */
    /* JADX WARN: Code duplicated, block: B:48:0x0134  */
    /* JADX WARN: Code duplicated, block: B:51:0x0145  */
    /* JADX WARN: Code duplicated, block: B:52:0x014c  */
    /* JADX WARN: Code duplicated, block: B:55:0x016e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0186  */
    /* JADX WARN: Code duplicated, block: B:59:0x021e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0232  */
    /* JADX WARN: Code duplicated, block: B:63:0x023e  */
    /* JADX WARN: Code duplicated, block: B:66:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:67:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:71:0x0328  */
    /* JADX WARN: Code duplicated, block: B:74:0x033a  */
    /* JADX WARN: Code duplicated, block: B:77:0x034e A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1672813065, startOffset = 8091, endOffset = 9073)
    @Composable
    private static void PlayButton(AnimeLanguage language, boolean downloaded, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifierClip;
        boolean z2;
        Object it$iv;
        Object obj;
        long jM548getPrimaryColor0d7_KjU;
        Modifier modifier2;
        Object it$iv2;
        Object obj2;
        Function0 factory$iv$iv$iv;
        long j;
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer2 = $composer.startRestartGroup(-1672813065);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(language.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(downloaded) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if (($dirty & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1672813065, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.PlayButton (LanguageControls.kt:189)");
                }
                modifierClip = ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
                z2 = false;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object it$iv3 = LanguageControlsKt::PlayButton$lambda$0$0;
                    modifierClip = modifierClip;
                    z2 = false;
                    $composer2.updateRememberedValue(it$iv3);
                    obj = it$iv3;
                } else {
                    obj = it$iv;
                }
                Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierClip, z2, (Function1) obj, 1, (Object) null);
                if (downloaded) {
                    jM548getPrimaryColor0d7_KjU = language.m548getPrimaryColor0d7_KjU();
                } else {
                    jM548getPrimaryColor0d7_KjU = Color.Companion.getWhite-0d7_KjU();
                }
                modifier2 = BackgroundKt.background-bw27NRU$default(modifierSemantics$default, jM548getPrimaryColor0d7_KjU, (Shape) null, 2, (Object) null);
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv = InteractionSourceKt.MutableInteractionSource();
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv);
                    obj2 = value$iv;
                } else {
                    obj2 = it$iv2;
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), 0.0f, Dp.constructor-impl(11.0f), 1, (Object) null);
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(6.0f), Alignment.Companion.getCenterHorizontally());
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                if (downloaded) {
                    j = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j = Color.Companion.getBlack-0d7_KjU();
                }
                long tint = j;
                IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), tint, $composer2, 432, 0);
                TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getAction_play(Res.string.INSTANCE), $composer2, 0), (Modifier) null, tint, (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440, 27648, 237482);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return PlayButton$lambda$3(r1, r2, r3, r4, r5, r6, v6, v7);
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
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 8) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1672813065, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.PlayButton (LanguageControls.kt:189)");
            }
            modifierClip = ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
            z2 = false;
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object it$iv4 = LanguageControlsKt::PlayButton$lambda$0$0;
                modifierClip = modifierClip;
                z2 = false;
                $composer2.updateRememberedValue(it$iv4);
                obj = it$iv4;
            } else {
                obj = it$iv;
            }
            Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierClip, z2, (Function1) obj, 1, (Object) null);
            if (downloaded) {
                jM548getPrimaryColor0d7_KjU = language.m548getPrimaryColor0d7_KjU();
            } else {
                jM548getPrimaryColor0d7_KjU = Color.Companion.getWhite-0d7_KjU();
            }
            modifier2 = BackgroundKt.background-bw27NRU$default(modifierSemantics$default2, jM548getPrimaryColor0d7_KjU, (Shape) null, 2, (Object) null);
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), 0.0f, Dp.constructor-impl(11.0f), 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(6.0f), Alignment.Companion.getCenterHorizontally());
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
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
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            if (downloaded) {
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                j = Color.Companion.getBlack-0d7_KjU();
            }
            long tint2 = j;
            IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), tint2, $composer2, 432, 0);
            TextKt.Text-Nvy7gAk(StringResourcesKt.stringResource(String0_commonMainKt.getAction_play(Res.string.INSTANCE), $composer2, 0), (Modifier) null, tint2, (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440, 27648, 237482);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier4 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return PlayButton$lambda$3(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final Unit PlayButton$lambda$0$0(SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, "Reproducir");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:48:0x0112  */
    /* JADX WARN: Code duplicated, block: B:49:0x0126  */
    /* JADX WARN: Code duplicated, block: B:52:0x0135  */
    /* JADX WARN: Code duplicated, block: B:55:0x0151  */
    /* JADX WARN: Code duplicated, block: B:56:0x016a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0192  */
    /* JADX WARN: Code duplicated, block: B:60:0x0196  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:69:0x027f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0293  */
    /* JADX WARN: Code duplicated, block: B:73:0x029f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0313  */
    /* JADX WARN: Code duplicated, block: B:77:0x0325  */
    /* JADX WARN: Code duplicated, block: B:80:0x0438  */
    /* JADX WARN: Code duplicated, block: B:83:0x044c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0458  */
    /* JADX WARN: Code duplicated, block: B:88:0x0511  */
    /* JADX WARN: Code duplicated, block: B:91:0x0523  */
    /* JADX WARN: Code duplicated, block: B:94:0x0537 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 349810338, startOffset = 9096, endOffset = 11033)
    @Composable
    public static final void ResumeBanner(long positionMs, long durationMs, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z2;
        boolean visible;
        Object objRememberedValue;
        Object obj;
        MutableLongState shown;
        Object it$iv;
        Object obj2;
        MutableLongState total;
        float fCoerceIn;
        float f;
        State alpha$delegate;
        Modifier modifier2;
        boolean invalid$iv;
        Object obj3;
        Function0 factory$iv$iv$iv;
        String str;
        Function0 factory$iv$iv$iv2;
        Composer $composer2 = $composer.startRestartGroup(349810338);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(positionMs) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(durationMs) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 256 : 128;
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(349810338, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ResumeBanner (LanguageControls.kt:207)");
                }
                if (positionMs > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                visible = z2;
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotLongStateKt.mutableLongStateOf(positionMs);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = objRememberedValue;
                }
                shown = (MutableLongState) obj;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = SnapshotLongStateKt.mutableLongStateOf(durationMs);
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv;
                }
                total = (MutableLongState) obj2;
                if (visible) {
                    shown.setLongValue(positionMs);
                    total.setLongValue(durationMs);
                }
                if (total.getLongValue() > 0) {
                    fCoerceIn = RangesKt.coerceIn(shown.getLongValue() / total.getLongValue(), 0.0f, 1.0f);
                } else {
                    fCoerceIn = 0.0f;
                }
                State animated$delegate = AnimateAsStateKt.animateFloatAsState(fCoerceIn, AnimationSpecKt.tween$default(500, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "resumeFraction", (Function1) null, $composer2, 3072, 20);
                if (visible) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                alpha$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(300, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "resumeAlpha", (Function1) null, $composer2, 3072, 20);
                modifier2 = SizeKt.height-3ABfNKs(modifier, DesktopLanguageScreenKt.getRESUME_BANNER_HEIGHT());
                invalid$iv = $composer2.changed(alpha$delegate);
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = (v1) -> {
                        return ResumeBanner$lambda$4$0(r0, v1);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv2;
                }
                Modifier modifier$iv = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj3);
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getCenter();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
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
                String resumeTime = formatResumeTime(shown.getLongValue());
                if (total.getLongValue() > 0) {
                    str = " de " + formatResumeTime(total.getLongValue());
                } else {
                    str = "";
                }
                TextKt.Text-Nvy7gAk("Continuar en " + resumeTime + str, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, DesktopLanguageScreenKt.getTextShade(), (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 1573248, 24576, 114618);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10.0f)), $composer2, 6);
                Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, DesktopLanguageScreenKt.getRESUME_BAR_WIDTH()), Dp.constructor-impl(4.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, ((Number) animated$delegate.getValue()).floatValue()), 0.0f, 1, (Object) null), RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), (Shape) null, 2, (Object) null), $composer2, 0);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return ResumeBanner$lambda$6(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 4) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(349810338, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.episodes.ResumeBanner (LanguageControls.kt:207)");
            }
            if (positionMs > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            visible = z2;
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotLongStateKt.mutableLongStateOf(positionMs);
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            } else {
                obj = objRememberedValue;
            }
            shown = (MutableLongState) obj;
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotLongStateKt.mutableLongStateOf(durationMs);
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                obj2 = it$iv;
            }
            total = (MutableLongState) obj2;
            if (visible) {
                shown.setLongValue(positionMs);
                total.setLongValue(durationMs);
            }
            if (total.getLongValue() > 0) {
                fCoerceIn = RangesKt.coerceIn(shown.getLongValue() / total.getLongValue(), 0.0f, 1.0f);
            } else {
                fCoerceIn = 0.0f;
            }
            State animated$delegate2 = AnimateAsStateKt.animateFloatAsState(fCoerceIn, AnimationSpecKt.tween$default(500, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "resumeFraction", (Function1) null, $composer2, 3072, 20);
            if (visible) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            alpha$delegate = AnimateAsStateKt.animateFloatAsState(f, AnimationSpecKt.tween$default(300, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "resumeAlpha", (Function1) null, $composer2, 3072, 20);
            modifier2 = SizeKt.height-3ABfNKs(modifier, DesktopLanguageScreenKt.getRESUME_BANNER_HEIGHT());
            invalid$iv = $composer2.changed(alpha$delegate);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv6 = (v1) -> {
                    return ResumeBanner$lambda$4$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv6);
                obj3 = value$iv6;
            } else {
                Object value$iv7 = (v1) -> {
                    return ResumeBanner$lambda$4$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv7);
                obj3 = value$iv7;
            }
            Modifier modifier$iv3 = GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj3);
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getCenter();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 54);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            String resumeTime2 = formatResumeTime(shown.getLongValue());
            if (total.getLongValue() > 0) {
                str = " de " + formatResumeTime(total.getLongValue());
            } else {
                str = "";
            }
            TextKt.Text-Nvy7gAk("Continuar en " + resumeTime2 + str, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleSmall(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, DesktopLanguageScreenKt.getTextShade(), (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16769023, (Object) null), $composer2, 1573248, 24576, 114618);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10.0f)), $composer2, 6);
            Modifier modifier$iv4 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, DesktopLanguageScreenKt.getRESUME_BAR_WIDTH()), Dp.constructor-impl(4.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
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
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, ((Number) animated$delegate2.getValue()).floatValue()), 0.0f, 1, (Object) null), RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), (Shape) null, 2, (Object) null), $composer2, 0);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier4 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return ResumeBanner$lambda$6(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final String formatResumeTime(long milliseconds) {
        long seconds = RangesKt.coerceAtLeast(milliseconds, 0L) / 1000;
        long j = seconds / 60;
        StringsKt.padStart(String.valueOf(seconds % 60), 2, '0');
        return j + ":" + j;
    }

    private static final Unit ResumeBanner$lambda$4$0(State $alpha$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setAlpha(((Number) $alpha$delegate.getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
