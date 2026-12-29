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
 *  androidx.compose.foundation.TooltipArea_desktopKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.CheckCircleKt
 *  androidx.compose.material.icons.rounded.FileDownloadKt
 *  androidx.compose.material.icons.rounded.LockKt
 *  androidx.compose.material.icons.rounded.PlayArrowKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.MutableLongState
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.SnapshotLongStateKt
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.draw.ShadowKt
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shadow
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.semantics.SemanticsModifierKt
 *  androidx.compose.ui.semantics.SemanticsPropertiesKt
 *  androidx.compose.ui.semantics.SemanticsPropertyReceiver
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  org.jetbrains.compose.resources.StringResource
 *  org.jetbrains.compose.resources.StringResourcesKt
 */
package com.darkdeveloper.kawaiianimes.ui.episodes;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.TooltipArea_desktopKt;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.ui.episodes.DesktopLanguageScreenKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.StringResource;
import org.jetbrains.compose.resources.StringResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001as\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u0005H\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\r\u001a\u001f\u0010\u0012\u001a\u00020\u0001H\u0003b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\u0013\u001a5\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\u0016\u001aG\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\u001a\u001a9\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0001b\u0002\b\u000eb\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u00a2\u0006\u0002\u0010\u001f\u001a\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001dH\u0002\u00a8\u0006#\u00b2\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002\u00b2\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002\u00b2\u0006\n\u0010(\u001a\u00020'X\u008a\u0084\u0002\u00b2\u0006\n\u0010)\u001a\u00020'X\u008a\u0084\u0002"}, d2={"LanguageOption", "", "language", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;", "focused", "", "isPremium", "downloaded", "onFocus", "Lkotlin/Function0;", "onPlay", "onDownload", "preferred", "(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DownloadedBadge", "(Landroidx/compose/runtime/Composer;I)V", "DownloadButton", "onClick", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PlayButton", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeLanguage;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ResumeBanner", "positionMs", "", "durationMs", "(JJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "formatResumeTime", "", "milliseconds", "KawaiiAnimesKMP:composeApp", "borderColor", "Landroidx/compose/ui/graphics/Color;", "scale", "", "animated", "alpha"})
@SourceDebugExtension(value={"SMAP\nLanguageControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageControls.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageControlsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,262:1\n1047#2,6:263\n1047#2,6:273\n1047#2,6:422\n1047#2,6:472\n1047#2,6:478\n1047#2,6:519\n1047#2,6:525\n1047#2,6:531\n1047#2,6:615\n142#3:269\n142#3:270\n148#3:271\n142#3:272\n142#3:279\n142#3:280\n142#3:312\n142#3:346\n142#3:388\n142#3:436\n142#3:437\n142#3:466\n142#3:471\n142#3:484\n142#3:485\n142#3:514\n142#3:565\n142#3:566\n142#3:611\n142#3:612\n142#3:613\n142#3:614\n142#3:652\n87#4:281\n85#4,8:282\n87#4:347\n83#4,10:348\n94#4:383\n94#4:435\n87#4,6:537\n94#4:606\n81#5,6:290\n88#5,6:305\n81#5,6:324\n88#5,6:339\n81#5,6:358\n88#5,6:373\n96#5:382\n96#5:386\n81#5,6:400\n88#5,6:415\n96#5:430\n96#5:434\n81#5,6:444\n88#5,6:459\n96#5:469\n81#5,6:492\n88#5,6:507\n96#5:517\n81#5,6:543\n88#5,6:558\n81#5,6:577\n88#5,6:592\n96#5:601\n96#5:605\n81#5,6:630\n88#5,6:645\n96#5:655\n402#6,9:296\n411#6:311\n402#6,9:330\n411#6:345\n402#6,9:364\n411#6,3:379\n412#6,2:384\n402#6,9:406\n411#6:421\n412#6,2:428\n412#6,2:432\n402#6,9:450\n411#6:465\n412#6,2:467\n402#6,9:498\n411#6:513\n412#6,2:515\n402#6,9:549\n411#6:564\n402#6,9:583\n411#6,3:598\n412#6,2:603\n402#6,9:636\n411#6:651\n412#6,2:653\n99#7:313\n95#7,10:314\n106#7:387\n99#7:389\n95#7,10:390\n106#7:431\n99#7,6:438\n106#7:470\n99#7,6:486\n106#7:518\n70#8:567\n67#8,9:568\n77#8:602\n70#8:621\n68#8,8:622\n77#8:656\n85#9:607\n85#9:608\n85#9:609\n85#9:610\n*S KotlinDebug\n*F\n+ 1 LanguageControls.kt\ncom/darkdeveloper/kawaiianimes/ui/episodes/LanguageControlsKt\n*L\n88#1:263,6\n97#1:273,6\n130#1:422,6\n193#1:472,6\n195#1:478,6\n210#1:519,6\n211#1:525,6\n228#1:531,6\n176#1:615,6\n92#1:269\n93#1:270\n96#1:271\n96#1:272\n101#1:279\n102#1:280\n104#1:312\n105#1:346\n126#1:388\n144#1:436\n145#1:437\n148#1:466\n192#1:471\n196#1:484\n198#1:485\n201#1:514\n239#1:565\n243#1:566\n163#1:611\n165#1:612\n172#1:613\n175#1:614\n183#1:652\n86#1:281\n86#1:282,8\n106#1:347\n106#1:348,10\n106#1:383\n86#1:435\n227#1:537,6\n227#1:606\n86#1:290,6\n86#1:305,6\n104#1:324,6\n104#1:339,6\n106#1:358,6\n106#1:373,6\n106#1:382\n104#1:386\n126#1:400,6\n126#1:415,6\n126#1:430\n86#1:434\n143#1:444,6\n143#1:459,6\n143#1:469\n191#1:492,6\n191#1:507,6\n191#1:517\n227#1:543,6\n227#1:558,6\n240#1:577,6\n240#1:592,6\n240#1:601\n227#1:605\n170#1:630,6\n170#1:645,6\n170#1:655\n86#1:296,9\n86#1:311\n104#1:330,9\n104#1:345\n106#1:364,9\n106#1:379,3\n104#1:384,2\n126#1:406,9\n126#1:421\n126#1:428,2\n86#1:432,2\n143#1:450,9\n143#1:465\n143#1:467,2\n191#1:498,9\n191#1:513\n191#1:515,2\n227#1:549,9\n227#1:564\n240#1:583,9\n240#1:598,3\n227#1:603,2\n170#1:636,9\n170#1:651\n170#1:653,2\n104#1:313\n104#1:314,10\n104#1:387\n126#1:389\n126#1:390,10\n126#1:431\n143#1:438,6\n143#1:470\n191#1:486,6\n191#1:518\n240#1:567\n240#1:568,9\n240#1:602\n170#1:621\n170#1:622,8\n170#1:656\n72#1:607\n81#1:608\n217#1:609\n222#1:610\n*E\n"})
public final class LanguageControlsKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-306215289, startOffset=2858, endOffset=6014)
    public static final void LanguageOption(AnimeLanguage language, boolean focused, boolean isPremium2, boolean downloaded2, Function0<Unit> onFocus, Function0<Unit> onPlay, Function0<Unit> onDownload2, boolean preferred, Composer $composer, int $changed, int n) {
        int $dirty;
        block43: {
            int n2;
            int n3;
            block42: {
                block41: {
                    Intrinsics.checkNotNullParameter((Object)((Object)language), (String)"language");
                    Intrinsics.checkNotNullParameter(onFocus, (String)"onFocus");
                    Intrinsics.checkNotNullParameter(onPlay, (String)"onPlay");
                    Intrinsics.checkNotNullParameter(onDownload2, (String)"onDownload");
                    $composer = $composer.startRestartGroup(-306215289);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(((Enum)language).ordinal()) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(focused) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed(isPremium2) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changed(downloaded2) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changedInstance(onFocus) ? 16384 : 8192;
                    }
                    if (($changed & 0x30000) == 0) {
                        $dirty |= $composer.changedInstance(onPlay) ? 131072 : 65536;
                    }
                    if (($changed & 0x180000) == 0) {
                        $dirty |= $composer.changedInstance(onDownload2) ? 0x100000 : 524288;
                    }
                    if ((n & 0x80) == 0) break block41;
                    n3 = $dirty;
                    n2 = 0xC00000;
                    break block42;
                }
                if (($changed & 0xC00000) != 0) break block43;
                n3 = $dirty;
                n2 = $composer.changed(preferred) ? 0x800000 : 0x400000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x492493) != 0x492492, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            void $composer2;
            void $composer$iv;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void $composer3;
            void modifier$iv$iv3;
            MeasurePolicy verticalAlignment$iv2;
            void horizontalArrangement$iv2;
            MeasurePolicy measurePolicy$iv;
            void $composer4;
            Alignment.Vertical measurePolicy$iv$iv3;
            void modifier$iv$iv4;
            MeasurePolicy verticalArrangement$iv;
            MeasurePolicy measurePolicy$iv2;
            Object object2;
            Object object3;
            State state2;
            Object object4;
            Function1 value$iv;
            Modifier modifier;
            Composer $this$cache$iv2;
            if ((n & 0x80) != 0) {
                preferred = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-306215289, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.LanguageOption (LanguageControls.kt:69)");
            }
            boolean ready = downloaded2;
            State borderColor$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? language.getPrimaryColor-0d7_KjU() : (ready ? Color.copy-wmQWz5c$default((long)language.getPrimaryColor-0d7_KjU(), (float)0.65f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.14f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null))), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)400, (int)0, null, (int)6, null)), (String)"languageBorder", null, (Composer)$composer, (int)432, (int)8);
            State scale$delegate = AnimateAsStateKt.animateFloatAsState((float)(focused ? 1.04f : 1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)260, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"languageScale", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier2 = (Modifier)Modifier.Companion;
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed((Object)scale$delegate);
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                modifier2 = modifier = modifier2;
                value$iv = arg_0 -> LanguageControlsKt.LanguageOption$lambda$2$0(scale$delegate, arg_0);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object4 = value$iv;
            } else {
                object4 = it$iv;
            }
            value$iv = (Function1)object4;
            State state3 = state2 = borderColor$delegate;
            Modifier modifier3 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)ShadowKt.shadow-s4CzXII$default((Modifier)SizeKt.width-3ABfNKs((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier2, (Function1)value$iv), (float)Dp.constructor-impl((float)268.0f)), (float)(focused ? Dp.constructor-impl((float)22.0f) : Dp.constructor-impl((float)0.0f)), (Shape)((Shape)DesktopLanguageScreenKt.getCardShape()), (boolean)false, (long)language.getPrimaryColor-0d7_KjU(), (long)language.getPrimaryColor-0d7_KjU(), (int)4, null), (Shape)((Shape)DesktopLanguageScreenKt.getCardShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.58f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)(focused ? Dp.constructor-impl((float)2.5f) : Dp.constructor-impl((float)1.0f)), (long)((Color)state2.getValue()).unbox-impl(), (Shape)((Shape)DesktopLanguageScreenKt.getCardShape()));
            $this$cache$iv2 = $composer;
            it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                modifier3 = modifier = modifier3;
                MutableInteractionSource value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv2.updateRememberedValue((Object)value$iv2);
                object3 = value$iv2;
            } else {
                object3 = it$iv;
            }
            value$iv = (MutableInteractionSource)object3;
            MutableInteractionSource mutableInteractionSource = value$iv;
            Object v7 = null;
            boolean bl = false;
            Object v9 = null;
            Object v10 = null;
            $this$cache$iv2 = $composer;
            invalid$iv = ($dirty & 0xE000) == 16384 | ($dirty & 0x70000) == 131072;
            it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource;
                modifier = modifier3;
                Function0 function0 = () -> LanguageControlsKt.LanguageOption$lambda$4$0(onFocus, onPlay);
                modifier3 = modifier;
                mutableInteractionSource = mutableInteractionSource2;
                v7 = null;
                bl = false;
                v9 = null;
                v10 = null;
                value$iv = function0;
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            value$iv = (Function0)object2;
            value$iv = PaddingKt.padding-3ABfNKs((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)modifier3, (MutableInteractionSource)mutableInteractionSource, v7, (boolean)bl, v9, v10, (Function0)value$iv, (int)28, null), (float)Dp.constructor-impl((float)20.0f));
            $this$cache$iv2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            Composer $composer$iv2 = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            verticalArrangement$iv = measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv2, (int)6);
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv4);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv3 = Alignment.Companion.getCenterVertically();
            localMap$iv$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            void $composer$iv4 = $composer4;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            verticalAlignment$iv2 = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv2, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv4, (int)54);
            void $composer$iv$iv2 = $composer$iv4;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv3);
            measurePolicy$iv = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv2, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv5 = $composer$iv$iv$iv2;
            RowScope $this$LanguageOption_u24lambda_u245_u240 = (RowScope)RowScopeInstance.INSTANCE;
            LanguageFlagIconKt.LanguageFlagIcon-mkeQTyY(language, null, Dp.constructor-impl((float)34.0f), Dp.constructor-impl((float)24.0f), Dp.constructor-impl((float)4.0f), (Composer)$composer3, 0x6D80 | 0xE & $dirty, 2);
            Function0 $composer$iv6 = $composer3;
            modifier$iv = (Modifier)Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv6, (int)0);
            Modifier modifier4 = modifier$iv;
            MeasurePolicy measurePolicy = measurePolicy$iv3;
            void $composer$iv$iv3 = $composer$iv6;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var76_48 = $composer$iv = $composer$iv$iv$iv3;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            Object object5 = language.getDisplayName();
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getTitleMedium(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)DesktopLanguageScreenKt.getTextShade(), null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFF, null);
            long l = Color.Companion.getWhite-0d7_KjU();
            FontWeight fontWeight = FontWeight.Companion.getBold();
            TextKt.Text-Nvy7gAk((String)object5, null, (long)l, null, (long)0L, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)0x180180, (int)0, (int)131002);
            object5 = preferred ? language.getShortName() + " \u00b7 \u2605 Preferido" : language.getShortName();
            textStyle = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer2, 6).getLabelMedium(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)DesktopLanguageScreenKt.getTextShade(), null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFF, null);
            l = language.getPrimaryColor-0d7_KjU();
            fontWeight = FontWeight.Companion.getBold();
            long l2 = TextUnitKt.getSp((int)1);
            TextKt.Text-Nvy7gAk((String)object5, null, (long)l, null, (long)0L, null, (FontWeight)fontWeight, null, (long)l2, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, (TextStyle)textStyle, (Composer)$composer2, (int)102236160, (int)0, (int)130746);
            $composer$iv$iv$iv3.endNode();
            if (downloaded2) {
                $composer3.startReplaceGroup(1002804216);
                SpacerKt.Spacer((Modifier)RowScope.weight$default((RowScope)$this$LanguageOption_u24lambda_u245_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer3, (int)0);
                LanguageControlsKt.DownloadedBadge((Composer)$composer3, 0);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(1002905121);
                $composer3.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            modifier$iv = Alignment.Companion.getCenterVertically();
            void $composer$iv7 = $composer4;
            Modifier modifier$iv2 = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv7, (int)54);
            verticalArrangement$iv2 = measurePolicy$iv4;
            void $composer$iv$iv4 = $composer$iv7;
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
            localMap$iv$iv = $composer$iv$iv4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv);
            $composer$iv6 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv4 = $composer$iv$iv4;
            if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv4.startReusableNode();
            if ($composer$iv$iv$iv4.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv22 = $composer$iv$iv$iv4;
            RowScope $this$LanguageOption_u24lambda_u245_u241 = (RowScope)RowScopeInstance.INSTANCE;
            Object object6 = language;
            boolean bl2 = downloaded2;
            materialized$iv$iv4 = $composer;
            boolean invalid$iv2 = ($dirty & 0xE000) == 16384 | ($dirty & 0x70000) == 131072;
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                boolean bl3 = bl2;
                it$iv2 = object6;
                Function0 function03 = () -> LanguageControlsKt.LanguageOption$lambda$5$1$0$0(onFocus, onPlay);
                object6 = it$iv2;
                bl2 = bl3;
                Function0 value$iv3 = function03;
                $this$cache$iv.updateRememberedValue((Object)value$iv3);
                object = value$iv3;
            } else {
                object = it$iv2;
            }
            measurePolicy = (Function0)object;
            LanguageControlsKt.PlayButton(object6, bl2, (Function0<Unit>)measurePolicy, RowScope.weight$default((RowScope)$this$LanguageOption_u24lambda_u245_u241, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer, 0xE & $dirty | 0x70 & $dirty >> 6, 0);
            if (!downloaded2) {
                $composer.startReplaceGroup(1525859123);
                LanguageControlsKt.DownloadButton(isPremium2, onDownload2, (Composer)$composer, 0xE & $dirty >> 6 | 0x70 & $dirty >> 15);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(57049258);
                $composer.endReplaceGroup();
            }
            $composer$iv$iv$iv4.endNode();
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
            AnimeLanguage animeLanguage;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageControlsKt.LanguageOption$lambda$6(animeLanguage, (boolean)var1_1, (boolean)var2_2, (boolean)var3_3, onFocus, onPlay, onDownload2, preferred, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1773635424, startOffset=6036, endOffset=6612)
    private static final void DownloadedBadge(Composer $composer, int $changed) {
        Composer composer;
        if (($composer = $composer.startRestartGroup(-1773635424)).shouldExecute($changed != 0, $changed & 1)) {
            void $composer2;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1773635424, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.DownloadedBadge (LanguageControls.kt:141)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)ColorKt.Color((long)4284922730L), (float)0.18f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)9.0f), (float)Dp.constructor-impl((float)4.0f));
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4.0f));
            Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)horizontal, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            horizontal = CheckCircleKt.getCheckCircle((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l = ColorKt.Color((long)4284922730L);
            Modifier modifier2 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)14.0f));
            IconKt.Icon-ww6aTOc((ImageVector)horizontal, null, (Modifier)modifier2, (long)l, (Composer)$composer2, (int)3504, (int)0);
            long l2 = ColorKt.Color((long)4284922730L);
            long l3 = TextUnitKt.getSp((int)11);
            horizontal = FontWeight.Companion.getBold();
            TextKt.Text-Nvy7gAk((String)"Descargado", null, (long)l2, null, (long)l3, null, (FontWeight)horizontal, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)modifier, (int)0x186186, (int)27648, (int)237482);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var1_1;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageControlsKt.DownloadedBadge$lambda$1((int)var1_1, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1924990202, startOffset=6676, endOffset=8068)
    private static void DownloadButton(boolean isPremium2, Function0<Unit> onClick, Composer $composer, int $changed) {
        void var2_2;
        Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
        $composer = $composer.startRestartGroup(-1924990202);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(isPremium2) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1924990202, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.DownloadButton (LanguageControls.kt:154)");
            }
            TooltipArea_desktopKt.TooltipArea((Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)-131527221, (boolean)true, (arg_0, arg_1) -> LanguageControlsKt.DownloadButton$lambda$0(isPremium2, arg_0, arg_1), (Composer)$composer, (int)54)), null, (int)350, null, (Function2)((Function2)ComposableLambdaKt.rememberComposableLambda((int)446111559, (boolean)true, (arg_0, arg_1) -> LanguageControlsKt.DownloadButton$lambda$1(isPremium2, onClick, arg_0, arg_1), (Composer)$composer, (int)54)), (Composer)$composer, (int)24966, (int)10);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var2_2.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_3;
            void var1_1;
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageControlsKt.DownloadButton$lambda$2(bl, (Function0)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1672813065, startOffset=8091, endOffset=9073)
    private static void PlayButton(AnimeLanguage language, boolean downloaded2, Function0<Unit> onClick, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty2;
        block22: {
            int n2;
            int n3;
            block21: {
                block20: {
                    Intrinsics.checkNotNullParameter((Object)((Object)language), (String)"language");
                    Intrinsics.checkNotNullParameter(onClick, (String)"onClick");
                    $composer = $composer.startRestartGroup(-1672813065);
                    $dirty2 = $changed;
                    if (($changed & 6) == 0) {
                        $dirty2 |= $composer.changed(((Enum)language).ordinal()) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty2 |= $composer.changed(downloaded2) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty2 |= $composer.changedInstance(onClick) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block20;
                    n3 = $dirty2;
                    n2 = 3072;
                    break block21;
                }
                if (($changed & 0xC00) != 0) break block22;
                n3 = $dirty2;
                n2 = $composer.changed((Object)modifier) ? 2048 : 1024;
            }
            $dirty2 = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty2 & 0x493) != 1170, $dirty2 & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object;
            Object object2;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1672813065, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.PlayButton (LanguageControls.kt:189)");
            }
            Modifier modifier2 = ClipKt.clip((Modifier)modifier, (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)12.0f))));
            boolean bl = false;
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Modifier $dirty2 = modifier2;
                it$iv = LanguageControlsKt::PlayButton$lambda$0$0;
                modifier2 = $dirty2;
                bl = false;
                Object value$iv = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            it$iv = (Function1)object2;
            Modifier modifier3 = BackgroundKt.background-bw27NRU$default((Modifier)SemanticsModifierKt.semantics$default((Modifier)modifier2, (boolean)bl, (Function1)it$iv, (int)1, null), (long)(downloaded2 ? language.getPrimaryColor-0d7_KjU() : Color.Companion.getWhite-0d7_KjU()), null, (int)2, null);
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Modifier value$iv;
                modifier3 = value$iv = modifier3;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (MutableInteractionSource)object;
            Modifier value$iv = PaddingKt.padding-VpY3zN4$default((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)modifier3, (MutableInteractionSource)it$iv, null, (boolean)false, null, null, onClick, (int)28, null), (float)0.0f, (float)Dp.constructor-impl((float)11.0f), (int)1, null);
            it$iv = Alignment.Companion.getCenterVertically();
            $this$cache$iv = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl((float)6.0f), Alignment.Companion.getCenterHorizontally());
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            long tint = downloaded2 ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getBlack-0d7_KjU();
            Object object3 = PlayArrowKt.getPlayArrow((Icons.Rounded)Icons.Rounded.INSTANCE);
            Modifier modifier4 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)22.0f));
            IconKt.Icon-ww6aTOc((ImageVector)object3, null, (Modifier)modifier4, (long)tint, (Composer)$composer2, (int)432, (int)0);
            object3 = StringResourcesKt.stringResource((StringResource)String0_commonMainKt.getAction_play(Res.string.INSTANCE), (Composer)$composer2, (int)0);
            long l = TextUnitKt.getSp((int)14);
            modifier4 = FontWeight.Companion.getBold();
            TextKt.Text-Nvy7gAk((String)object3, null, (long)tint, null, (long)l, null, (FontWeight)modifier4, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)1597440, (int)27648, (int)237482);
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
            AnimeLanguage animeLanguage;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageControlsKt.PlayButton$lambda$3(animeLanguage, (boolean)var1_1, (Function0)var2_2, (Modifier)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=349810338, startOffset=9096, endOffset=11033)
    public static final void ResumeBanner(long positionMs, long durationMs, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block27: {
            int n2;
            int n3;
            block26: {
                block25: {
                    $composer = $composer.startRestartGroup(349810338);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed(positionMs) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(durationMs) ? 32 : 16;
                    }
                    if ((n & 4) == 0) break block25;
                    n3 = $dirty;
                    n2 = 384;
                    break block26;
                }
                if (($changed & 0x180) != 0) break block27;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 256 : 128;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer3;
            FontWeight measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            Object object;
            Arrangement.HorizontalOrVertical $this$cache$iv;
            Object object2;
            MutableLongState value$iv;
            MutableLongState mutableLongState;
            MutableLongState mutableLongState2;
            if ((n & 4) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)349810338, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.ResumeBanner (LanguageControls.kt:207)");
            }
            boolean visible = positionMs > 0L;
            Composer $this$cache$iv2 = $composer;
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = SnapshotLongStateKt.mutableLongStateOf((long)positionMs);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                mutableLongState2 = value$iv;
            } else {
                mutableLongState2 = value$iv;
            }
            Object shown = mutableLongState = (MutableLongState)mutableLongState2;
            $this$cache$iv2 = $composer;
            Object it$iv2 = $this$cache$iv2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                value$iv = SnapshotLongStateKt.mutableLongStateOf((long)durationMs);
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv2;
            }
            $this$cache$iv2 = (MutableLongState)object2;
            MutableLongState total = $this$cache$iv2;
            if (visible) {
                shown.setLongValue(positionMs);
                total.setLongValue(durationMs);
            }
            float $this$cache$iv22 = total.getLongValue() > 0L ? RangesKt.coerceIn((float)((float)shown.getLongValue() / (float)total.getLongValue()), (float)0.0f, (float)1.0f) : 0.0f;
            State animated$delegate = AnimateAsStateKt.animateFloatAsState((float)$this$cache$iv22, (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)500, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"resumeFraction", null, (Composer)$composer, (int)3072, (int)20);
            State alpha$delegate = AnimateAsStateKt.animateFloatAsState((float)(visible ? 1.0f : 0.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)300, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"resumeAlpha", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier2 = SizeKt.height-3ABfNKs((Modifier)modifier, (float)DesktopLanguageScreenKt.getRESUME_BANNER_HEIGHT());
            value$iv = $composer;
            boolean invalid$iv22 = $composer.changed((Object)alpha$delegate);
            it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv22 || it$iv2 == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv22 = modifier2;
                Function1 value$iv2 = arg_0 -> LanguageControlsKt.ResumeBanner$lambda$4$0(alpha$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv2;
            }
            it$iv2 = (Function1)object;
            Modifier invalid$iv22 = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier2, (Function1)it$iv2);
            it$iv2 = Alignment.Companion.getCenterHorizontally();
            $this$cache$iv = Arrangement.INSTANCE.getCenter();
            $this$cache$iv = (Arrangement.Vertical)$this$cache$iv;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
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
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            shown = "Continuar en " + LanguageControlsKt.formatResumeTime(shown.getLongValue()) + (String)(total.getLongValue() > 0L ? " de " + LanguageControlsKt.formatResumeTime(total.getLongValue()) : "");
            total = TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getTitleSmall(), (long)0L, (long)0L, null, null, null, null, null, (long)0L, null, null, null, (long)0L, null, (Shadow)DesktopLanguageScreenKt.getTextShade(), null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFDFFF, null);
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.9f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            measurePolicy$iv$iv2 = FontWeight.Companion.getMedium();
            TextKt.Text-Nvy7gAk((String)shown, null, (long)l, null, (long)0L, null, (FontWeight)measurePolicy$iv$iv2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, (TextStyle)total, (Composer)$composer3, (int)0x180180, (int)24576, (int)114618);
            SpacerKt.Spacer((Modifier)SizeKt.height-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)10.0f)), (Composer)$composer3, (int)6);
            shown = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.height-3ABfNKs((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)DesktopLanguageScreenKt.getRESUME_BAR_WIDTH()), (float)Dp.constructor-impl((float)4.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.18f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            $composer$iv2 = $composer3;
            total = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)total, (boolean)false);
            Composer $composer$iv$iv2 = $composer$iv2;
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            localMap$iv$iv = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv;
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
            Composer $composer$iv3 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            State state2 = animated$delegate;
            mutableLongState = state2;
            mutableLongState = state2;
            BoxKt.Box((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxHeight$default((Modifier)SizeKt.fillMaxWidth((Modifier)((Modifier)Modifier.Companion), (float)((Number)state2.getValue()).floatValue()), (float)0.0f, (int)1, null), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)MaterialTheme.INSTANCE.getColorScheme((Composer)$composer2, 6).getPrimary-0d7_KjU(), null, (int)2, null), (Composer)$composer2, (int)0);
            $composer$iv$iv$iv2.endNode();
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_1;
            long l;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> LanguageControlsKt.ResumeBanner$lambda$6(l, (long)var2_1, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final String formatResumeTime(long milliseconds) {
        void var2_1;
        long seconds = RangesKt.coerceAtLeast((long)milliseconds, (long)0L) / 1000L;
        return seconds / 60L + ":" + StringsKt.padStart((String)String.valueOf((long)(var2_1 % 60L)), (int)2, (char)'0');
    }

    private static final long LanguageOption$lambda$0(State<Color> $borderColor$delegate) {
        State<Color> state2 = $borderColor$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final float LanguageOption$lambda$1(State<Float> $scale$delegate) {
        State<Float> state2 = $scale$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final float ResumeBanner$lambda$2(State<Float> $animated$delegate) {
        State<Float> state2 = $animated$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final float ResumeBanner$lambda$3(State<Float> $alpha$delegate) {
        State<Float> state2 = $alpha$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LanguageOption$lambda$2$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(LanguageControlsKt.LanguageOption$lambda$1((State<Float>)$scale$delegate));
        var1_1.setScaleY(LanguageControlsKt.LanguageOption$lambda$1((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LanguageOption$lambda$4$0(Function0 $onFocus, Function0 $onPlay) {
        void var1_1;
        $onFocus.invoke();
        var1_1.invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LanguageOption$lambda$5$1$0$0(Function0 $onFocus, Function0 $onPlay) {
        void var1_1;
        $onFocus.invoke();
        var1_1.invoke();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit LanguageOption$lambda$6(AnimeLanguage $language, boolean $focused, boolean $isPremium, boolean $downloaded, Function0 $onFocus, Function0 $onPlay, Function0 $onDownload, boolean $preferred, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        LanguageControlsKt.LanguageOption($language, (boolean)var1_1, (boolean)var2_2, (boolean)var3_3, (Function0<Unit>)$onFocus, (Function0<Unit>)$onPlay, (Function0<Unit>)$onDownload, $preferred, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit DownloadedBadge$lambda$1(int $$changed, Composer $composer, int $force) {
        int n;
        LanguageControlsKt.DownloadedBadge($composer, RecomposeScopeImplKt.updateChangedFlags((int)(n | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-131527221, startOffset=6773, endOffset=7200)
    private static final Unit DownloadButton$lambda$0(boolean $isPremium, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            boolean bl;
            if (ComposerKt.isTraceInProgress()) {
                void var2_3;
                ComposerKt.traceEventStart((int)-131527221, (int)var2_3, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.DownloadButton.<anonymous> (LanguageControls.kt:157)");
            }
            String string2 = bl ? "Descargar y abrir Mis descargas" : "Descargar requiere Premium";
            long l = Color.Companion.getWhite-0d7_KjU();
            long l2 = TextUnitKt.getSp((int)12);
            Modifier modifier = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)8.0f)))), (long)ColorKt.Color((long)4027584536L), null, (int)2, null), (float)Dp.constructor-impl((float)12.0f), (float)Dp.constructor-impl((float)8.0f));
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier, (long)l, null, (long)l2, null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)24960, (int)0, (int)262120);
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var1_2;
            var1_2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=446111559, startOffset=7235, endOffset=8066)
    private static final Unit DownloadButton$lambda$1(boolean $isPremium, Function0 $onClick, Composer $composer, int $changed2) {
        if ($composer.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
            void var1_2;
            boolean bl;
            void var3_6;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void modifier$iv;
            void contentAlignment$iv;
            MutableInteractionSource mutableInteractionSource;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)446111559, (int)$changed2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.episodes.DownloadButton.<anonymous> (LanguageControls.kt:169)");
            }
            Modifier $changed2 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)42.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)($isPremium ? 0.16f : 0.08f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)($isPremium ? 0.28f : 0.14f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape()));
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                mutableInteractionSource = value$iv;
            } else {
                mutableInteractionSource = value$iv;
            }
            value$iv = mutableInteractionSource;
            $changed2 = ClickableKt.clickable-O2vRcR0$default((Modifier)$changed2, (MutableInteractionSource)value$iv, null, (boolean)$isPremium, null, null, (Function0)$onClick, (int)24, null);
            value$iv = Alignment.Companion.getCenter();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            $onClick = modifier$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)((int)var3_6), (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            ImageVector imageVector = $isPremium ? FileDownloadKt.getFileDownload((Icons.Rounded)Icons.Rounded.INSTANCE) : LockKt.getLock((Icons.Rounded)Icons.Rounded.INSTANCE);
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(bl ? 1.0f : 0.55f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, (String)"Descargar", (Modifier)modifier, (long)l, (Composer)var1_2, (int)432, (int)0);
            var2_3.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            var2_3.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DownloadButton$lambda$2(boolean $isPremium, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        LanguageControlsKt.DownloadButton($isPremium, (Function0<Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    private static final Unit PlayButton$lambda$0$0(SemanticsPropertyReceiver $this$semantics) {
        SemanticsPropertyReceiver semanticsPropertyReceiver;
        Intrinsics.checkNotNullParameter((Object)$this$semantics, (String)"$this$semantics");
        SemanticsPropertiesKt.setContentDescription((SemanticsPropertyReceiver)semanticsPropertyReceiver, (String)"Reproducir");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PlayButton$lambda$3(AnimeLanguage $language, boolean $downloaded, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        LanguageControlsKt.PlayButton($language, (boolean)var1_1, (Function0<Unit>)var2_2, (Modifier)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ResumeBanner$lambda$4$0(State $alpha$delegate, GraphicsLayerScope $this$graphicsLayer) {
        void var1_1;
        State state2;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        State state3 = state2;
        state2 = state3;
        state2 = state3;
        var1_1.setAlpha(((Number)state3.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ResumeBanner$lambda$6(long $positionMs, long $durationMs, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var2_1;
        LanguageControlsKt.ResumeBanner($positionMs, (long)var2_1, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }
}

