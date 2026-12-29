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
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.BoxWithConstraintsKt
 *  androidx.compose.foundation.layout.BoxWithConstraintsScope
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.MaterialTheme
 *  androidx.compose.material3.ProgressIndicatorKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.State
 *  androidx.compose.runtime.Updater
 *  androidx.compose.runtime.internal.ComposableLambdaKt
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  androidx.compose.ui.Alignment
 *  androidx.compose.ui.Alignment$Horizontal
 *  androidx.compose.ui.Alignment$Vertical
 *  androidx.compose.ui.ComposedModifierKt
 *  androidx.compose.ui.Modifier
 *  androidx.compose.ui.Modifier$Companion
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.SolidColor
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.TextStyle
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasDecorKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImageKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.PremiumUserBadgeKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.ProfileUsernameKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ChristmasProfilePalette;
import com.darkdeveloper.kawaiianimes.ui.profile.ChristmasProfilePaletteKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileAction;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfilePointsCardKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfilePremiumCardKt;
import java.lang.invoke.LambdaMetafactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\u001a\u009f\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0001b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u00a2\u0006\u0002\u0010\u0018\u001aE\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u00a2\u0006\u0002\u0010\"\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\u00a8\u0006#\u00b2\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002\u00b2\u0006\n\u0010&\u001a\u00020%X\u008a\u0084\u0002\u00b2\u0006\n\u0010'\u001a\u00020(X\u008a\u0084\u0002"}, d2={"AvatarSize", "Landroidx/compose/ui/unit/Dp;", "F", "ProfileHero", "", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "summary", "", "avatarLoading", "", "actions", "", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileAction;", "focusedAction", "", "onAvatarClick", "Lkotlin/Function0;", "onAction", "Lkotlin/Function1;", "onPoints", "onPremiumBenefit", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Ljava/lang/String;ZLjava/util/List;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ActionPill", "action", "focused", "label", "onClick", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileAction;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "ring", "Landroidx/compose/ui/graphics/Color;", "background", "scale", ""})
@SourceDebugExtension(value={"SMAP\nProfileHero.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileHero.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileHeroKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,152:1\n1047#2,6:153\n1047#2,6:229\n1047#2,6:244\n1047#2,6:252\n1047#2,6:394\n1#3:159\n142#4:160\n142#4:161\n142#4:193\n142#4:250\n142#4:251\n142#4:258\n142#4:259\n142#4:288\n142#4:296\n142#4:297\n142#4:331\n142#4:365\n142#4:431\n142#4:463\n142#4:472\n142#4:506\n142#4:544\n142#4:561\n87#5:162\n85#5,8:163\n94#5:243\n87#5:298\n83#5,10:299\n87#5:473\n83#5,10:474\n94#5:548\n94#5:560\n81#6,6:171\n88#6,6:186\n81#6,6:205\n88#6,6:220\n96#6:238\n96#6:242\n81#6,6:266\n88#6,6:281\n96#6:291\n81#6,6:309\n88#6,6:324\n81#6,6:343\n88#6,6:358\n81#6,6:372\n88#6,6:387\n81#6,6:409\n88#6,6:424\n81#6,6:441\n88#6,6:456\n96#6:466\n96#6:470\n81#6,6:484\n88#6,6:499\n81#6,6:518\n88#6,6:533\n96#6:542\n96#6:547\n96#6:551\n96#6:555\n96#6:559\n402#7,9:177\n411#7:192\n402#7,9:211\n411#7:226\n412#7,2:236\n412#7,2:240\n402#7,9:272\n411#7:287\n412#7,2:289\n402#7,9:315\n411#7:330\n402#7,9:349\n411#7:364\n402#7,9:378\n411#7:393\n402#7,9:415\n411#7:430\n402#7,9:447\n411#7:462\n412#7,2:464\n412#7,2:468\n402#7,9:490\n411#7:505\n402#7,9:524\n411#7,3:539\n412#7,2:545\n412#7,2:549\n412#7,2:553\n412#7,2:557\n99#8:194\n95#8,10:195\n106#8:239\n99#8,6:260\n106#8:292\n99#8:332\n95#8,10:333\n99#8,6:366\n99#8:507\n95#8,10:508\n106#8:543\n106#8:552\n106#8:556\n2208#9,2:227\n2210#9:235\n85#10:293\n85#10:294\n85#10:295\n70#11:400\n68#11,8:401\n70#11:432\n68#11,8:433\n77#11:467\n77#11:471\n*S KotlinDebug\n*F\n+ 1 ProfileHero.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileHeroKt\n*L\n58#1:153,6\n116#1:229,6\n134#1:244,6\n142#1:252,6\n80#1:394,6\n69#1:160\n70#1:161\n114#1:193\n140#1:250\n141#1:251\n143#1:258\n144#1:259\n147#1:288\n73#1:296\n74#1:297\n75#1:331\n76#1:365\n89#1:431\n91#1:463\n94#1:472\n96#1:506\n100#1:544\n46#1:561\n65#1:162\n65#1:163,8\n65#1:243\n74#1:298\n74#1:299,10\n94#1:473\n94#1:474,10\n94#1:548\n74#1:560\n65#1:171,6\n65#1:186,6\n114#1:205,6\n114#1:220,6\n114#1:238\n65#1:242\n132#1:266,6\n132#1:281,6\n132#1:291\n74#1:309,6\n74#1:324,6\n75#1:343,6\n75#1:358,6\n76#1:372,6\n76#1:387,6\n77#1:409,6\n77#1:424,6\n88#1:441,6\n88#1:456,6\n88#1:466\n77#1:470\n94#1:484,6\n94#1:499,6\n96#1:518,6\n96#1:533,6\n96#1:542\n94#1:547\n76#1:551\n75#1:555\n74#1:559\n65#1:177,9\n65#1:192\n114#1:211,9\n114#1:226\n114#1:236,2\n65#1:240,2\n132#1:272,9\n132#1:287\n132#1:289,2\n74#1:315,9\n74#1:330\n75#1:349,9\n75#1:364\n76#1:378,9\n76#1:393\n77#1:415,9\n77#1:430\n88#1:447,9\n88#1:462\n88#1:464,2\n77#1:468,2\n94#1:490,9\n94#1:505\n96#1:524,9\n96#1:539,3\n94#1:545,2\n76#1:549,2\n75#1:553,2\n74#1:557,2\n114#1:194\n114#1:195,10\n114#1:239\n132#1:260,6\n132#1:292\n75#1:332\n75#1:333,10\n76#1:366,6\n96#1:507\n96#1:508,10\n96#1:543\n76#1:552\n75#1:556\n115#1:227,2\n115#1:235\n127#1:293\n130#1:294\n131#1:295\n77#1:400\n77#1:401,8\n88#1:432\n88#1:433,8\n88#1:467\n77#1:471\n*E\n"})
public final class ProfileHeroKt {
    private static final float AvatarSize = Dp.constructor-impl((float)112.0f);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1538762699, startOffset=2255, endOffset=5725)
    public static final void ProfileHero(User user, String summary, boolean avatarLoading, List<? extends ProfileAction> actions2, Integer focusedAction, Function0<Unit> onAvatarClick, Function1<? super ProfileAction, Unit> onAction, Function0<Unit> onPoints, Function1<? super Integer, Unit> onPremiumBenefit, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block42: {
            int n2;
            int n3;
            block41: {
                block40: {
                    block39: {
                        int n4;
                        int n5;
                        block38: {
                            block37: {
                                Intrinsics.checkNotNullParameter((Object)user, (String)"user");
                                Intrinsics.checkNotNullParameter((Object)summary, (String)"summary");
                                Intrinsics.checkNotNullParameter(actions2, (String)"actions");
                                Intrinsics.checkNotNullParameter(onAvatarClick, (String)"onAvatarClick");
                                Intrinsics.checkNotNullParameter(onAction, (String)"onAction");
                                Intrinsics.checkNotNullParameter(onPoints, (String)"onPoints");
                                $composer = $composer.startRestartGroup(1538762699);
                                $dirty = $changed;
                                if (($changed & 6) == 0) {
                                    $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)user) : $composer.changedInstance((Object)user)) ? 4 : 2;
                                }
                                if (($changed & 0x30) == 0) {
                                    $dirty |= $composer.changed((Object)summary) ? 32 : 16;
                                }
                                if (($changed & 0x180) == 0) {
                                    $dirty |= $composer.changed(avatarLoading) ? 256 : 128;
                                }
                                if (($changed & 0xC00) == 0) {
                                    $dirty |= (($changed & 0x1000) == 0 ? $composer.changed(actions2) : $composer.changedInstance(actions2)) ? 2048 : 1024;
                                }
                                if (($changed & 0x6000) == 0) {
                                    $dirty |= $composer.changed((Object)focusedAction) ? 16384 : 8192;
                                }
                                if (($changed & 0x30000) == 0) {
                                    $dirty |= $composer.changedInstance(onAvatarClick) ? 131072 : 65536;
                                }
                                if (($changed & 0x180000) == 0) {
                                    $dirty |= $composer.changedInstance(onAction) ? 0x100000 : 524288;
                                }
                                if (($changed & 0xC00000) == 0) {
                                    $dirty |= $composer.changedInstance(onPoints) ? 0x800000 : 0x400000;
                                }
                                if ((n & 0x100) == 0) break block37;
                                n5 = $dirty;
                                n4 = 0x6000000;
                                break block38;
                            }
                            if (($changed & 0x6000000) != 0) break block39;
                            n5 = $dirty;
                            n4 = $composer.changedInstance(onPremiumBenefit) ? 0x4000000 : 0x2000000;
                        }
                        $dirty = n5 | n4;
                    }
                    if ((n & 0x200) == 0) break block40;
                    n3 = $dirty;
                    n2 = 0x30000000;
                    break block41;
                }
                if (($changed & 0x30000000) != 0) break block42;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 0x20000000 : 0x10000000;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12492493) != 306783378, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalArrangement$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void verticalArrangement$iv;
            Brush brush;
            Arrangement.Vertical it$iv;
            if ((n & 0x100) != 0) {
                Function1 function1;
                Arrangement.Vertical vertical;
                Composer $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Function1 value$iv = ProfileHeroKt::ProfileHero$lambda$0$0;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    vertical = value$iv;
                } else {
                    vertical = it$iv;
                }
                onPremiumBenefit = function1 = (Function1)vertical;
            }
            if ((n & 0x200) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1538762699, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfileHero (ProfileHero.kt:59)");
            }
            boolean premium22 = user.isPremium() > 0;
            ChristmasProfilePalette seasonal = ChristmasProfilePaletteKt.christmasProfilePalette($composer, 0);
            if (seasonal != null) {
                brush = (Brush)new SolidColor(ChristmasProfilePalette.getCard-0d7_KjU(), null);
            } else {
                Arrangement.Vertical vertical = new Color[2];
                it$iv = vertical;
                vertical[0] = Color.box-impl((long)ColorKt.Color((long)4279968832L));
                it$iv[1] = Color.box-impl((long)ColorKt.Color((long)4278782220L));
                brush = Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])it$iv), (float)0.0f, (float)0.0f, (int)0, (int)14, null);
            }
            Brush background = brush;
            background = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (Brush)background, null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)40.0f), (float)Dp.constructor-impl((float)30.0f));
            it$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)24.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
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
            BoxWithConstraintsKt.BoxWithConstraints((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), null, (boolean)false, (Function3)((Function3)ComposableLambdaKt.rememberComposableLambda((int)-1301531009, (boolean)true, (arg_0, arg_1, arg_2) -> ProfileHeroKt.ProfileHero$lambda$2$0(premium22, user, onPremiumBenefit, focusedAction, actions2, onPoints, avatarLoading, onAvatarClick, summary, seasonal, arg_0, arg_1, arg_2), (Composer)$composer3, (int)54)), (Composer)$composer3, (int)3078, (int)6);
            Arrangement.Horizontal premium22 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            $composer$iv2 = $composer3;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv2, (int)6);
            verticalAlignment$iv = modifier$iv;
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
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(1920130768);
            Iterable $this$forEachIndexed$iv = actions2;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                Object object;
                void $this$cache$iv;
                void action;
                if (($this$Layout_u24lambda_u240$iv$iv2 = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (ProfileAction)((Object)item$iv);
                int index22 = $this$Layout_u24lambda_u240$iv$iv2;
                void v7 = action;
                Integer n6 = focusedAction;
                boolean bl = n6 != null && n6 == index22;
                String string2 = action.getLabel();
                void index22 = $composer2;
                boolean invalid$iv = ($dirty & 0x380000) == 0x100000 | $composer.changed(((Enum)action).ordinal());
                Object it$iv22 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv22 == Composer.Companion.getEmpty()) {
                    String string3 = string2;
                    boolean it$iv22 = bl;
                    void var23_33 = v7;
                    Function0 function02 = () -> ProfileHeroKt.ProfileHero$lambda$2$1$0$0$0(onAction, (ProfileAction)action);
                    v7 = var23_33;
                    bl = it$iv22;
                    string2 = string3;
                    Function0 value$iv = function02;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv22;
                }
                Function0 function03 = (Function0)object;
                ProfileHeroKt.ActionPill((ProfileAction)v7, bl, string2, (Function0<Unit>)function03, (Composer)$composer2, 0);
            }
            $composer2.endReplaceGroup();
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
            void var3_3;
            void var2_2;
            void var1_1;
            User user2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfileHeroKt.ProfileHero$lambda$3(user2, (String)var1_1, (boolean)var2_2, (List)var3_3, focusedAction, onAvatarClick, onAction, onPoints, onPremiumBenefit, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1834912081, startOffset=5747, endOffset=7493)
    private static final void ActionPill(ProfileAction action, boolean focused, String label, Function0<Unit> onClick, Composer $composer, int $changed) {
        block17: {
            block16: {
                $composer = $composer.startRestartGroup(1834912081);
                $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed(((Enum)action).ordinal()) != false ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(focused) != false ? 32 : 16;
                }
                if (($changed & 384) == 0) {
                    $dirty |= $composer.changed((Object)label) != false ? 256 : 128;
                }
                if (($changed & 3072) == 0) {
                    $dirty |= $composer.changedInstance(onClick) != false ? 2048 : 1024;
                }
                if (!$composer.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) break block16;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart((int)1834912081, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ActionPill (ProfileHero.kt:122)");
                }
                shape = RoundedCornerShapeKt.RoundedCornerShape((int)50);
                seasonal = ChristmasProfilePaletteKt.christmasProfilePalette($composer, 0);
                download = action == ProfileAction.Downloads;
                ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused != false ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"pillRing", null, (Composer)$composer, (int)432, (int)8);
                var11_14 = seasonal != null ? (focused || download ? ChristmasProfilePalette.getAction-0d7_KjU() : ChristmasProfilePalette.getCard-0d7_KjU()) : Color.copy-wmQWz5c$default((long)action.getAccent-0d7_KjU(), (float)(focused != false ? 0.3f : 0.14f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
                background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)var11_14, (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"pillBackground", null, (Composer)$composer, (int)432, (int)8);
                scale$delegate = AnimateAsStateKt.animateFloatAsState((float)(focused != false ? 1.05f : 1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"pillScale", null, (Composer)$composer, (int)3072, (int)20);
                v0 = (Modifier)Modifier.Companion;
                var13_21 = $composer;
                invalid$iv = $composer.changed((Object)scale$delegate);
                it$iv = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    v0 = invalid$iv = v0;
                    value$iv = (Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, ActionPill$lambda$4$0(androidx.compose.runtime.State androidx.compose.ui.graphics.GraphicsLayerScope ), (Landroidx/compose/ui/graphics/GraphicsLayerScope;)Lkotlin/Unit;)((State)scale$delegate);
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v1 = value$iv;
                } else {
                    v1 = it$iv;
                }
                value$iv = (Function1)v1;
                v2 = BorderKt.border-xT4_qwU((Modifier)BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)v0, (Function1)value$iv), (Shape)((Shape)shape)), (long)ProfileHeroKt.ActionPill$lambda$2((State<Color>)background$delegate), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)ProfileHeroKt.ActionPill$lambda$0((State<Color>)ring$delegate), (Shape)((Shape)shape)), (float)Dp.constructor-impl((float)1.0f), (long)(seasonal != null ? ChristmasProfilePalette.getOutline-0d7_KjU() : Color.copy-wmQWz5c$default((long)action.getAccent-0d7_KjU(), (float)0.35f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), (Shape)((Shape)shape));
                $this$cache$iv = $composer;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    v2 = invalid$iv = v2;
                    value$iv = InteractionSourceKt.MutableInteractionSource();
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    v3 = value$iv;
                } else {
                    v3 = it$iv;
                }
                value$iv = (MutableInteractionSource)v3;
                value$iv = ClickableKt.clickable-O2vRcR0$default((Modifier)v2, (MutableInteractionSource)value$iv, null, (boolean)false, null, null, onClick, (int)28, null);
                value$iv = Dp.constructor-impl((float)16.0f);
                $this$cache$iv = Dp.constructor-impl((float)10.0f);
                invalid$iv = Dp.constructor-impl((float)9.0f);
                ring$delegate = Dp.constructor-impl((float)9.0f);
                value$iv = PaddingKt.padding-qDBjuR0((Modifier)value$iv, (float)value$iv, (float)invalid$iv, (float)$this$cache$iv, (float)ring$delegate);
                value$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)9.0f));
                $this$cache$iv = Alignment.Companion.getCenterVertically();
                $composer$iv = $composer;
                horizontalArrangement$iv = measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
                $composer$iv$iv = $composer$iv;
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv);
                $composer$iv = ComposeUiNode.Companion.getConstructor();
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
                $composer$iv = $composer$iv$iv$iv;
                (RowScope)RowScopeInstance.INSTANCE;
                var11_17 = action.getIcon();
                v4 /* !! */  = seasonal;
                if (v4 /* !! */  == null) ** GOTO lbl-1000
                var12_20 = Color.box-impl((long)ChristmasProfilePalette.getGold-0d7_KjU());
                var12_20.unbox-impl();
                v4 /* !! */  = download != false ? var12_20 : null;
                if (v4 /* !! */  != null) {
                    v5 = v4 /* !! */ .unbox-impl();
                } else lbl-1000:
                // 2 sources

                {
                    v5 = action.getAccent-0d7_KjU();
                }
                var35_30 = v5;
                var9_10 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)19.0f));
                IconKt.Icon-ww6aTOc((ImageVector)var11_17, null, (Modifier)var9_10, (long)var35_30, (Composer)$composer, (int)432, (int)0);
                var39_31 = seasonal != null ? ChristmasProfilePalette.getText-0d7_KjU() : Color.Companion.getWhite-0d7_KjU();
                var41_32 = TextUnitKt.getSp((int)13);
                var8_8 = FontWeight.Companion.getSemiBold();
                TextKt.Text-Nvy7gAk((String)label, null, (long)var39_31, null, (long)var41_32, null, (FontWeight)var8_8, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer, (int)(1597440 | 14 & $dirty >> 6), (int)27648, (int)237482);
                KeyCapKt.KeyCap(action.getKeyLabel(), null, 10.0f, (Composer)$composer, 384, 2);
                $composer$iv$iv$iv.endNode();
                if (ComposerKt.isTraceInProgress()) {
                    // empty if block
                }
                break block17;
            }
            $composer.skipToGroupEnd();
        }
        v6 = $composer.endRestartGroup();
        if (v6 != null) {
            v6.updateScope((Function2)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, ActionPill$lambda$7(com.darkdeveloper.kawaiianimes.ui.profile.ProfileAction boolean java.lang.String kotlin.jvm.functions.Function0 int androidx.compose.runtime.Composer int ), (Landroidx/compose/runtime/Composer;Ljava/lang/Integer;)Lkotlin/Unit;)((ProfileAction)var0, (boolean)var1_1, (String)var2_2, (Function0)var3_3, (int)$changed));
            return;
        }
    }

    private static final long ActionPill$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long ActionPill$lambda$2(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final float ActionPill$lambda$3(State<Float> $scale$delegate) {
        State<Float> state2 = $scale$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final Unit ProfileHero$lambda$0$0(int it) {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1301531009, startOffset=3077, endOffset=5460)
    private static final Unit ProfileHero$lambda$2$0(boolean $premium, User $user, Function1 $onPremiumBenefit, Integer $focusedAction, List $actions, Function0 $onPoints, boolean $avatarLoading, Function0 $onAvatarClick, String $summary, ChristmasProfilePalette $seasonal, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed2) {
        Intrinsics.checkNotNullParameter((Object)$this$BoxWithConstraints, (String)"$this$BoxWithConstraints");
        int $dirty = $changed2;
        if (($changed2 & 6) == 0) {
            $dirty |= $composer.changed((Object)$this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void $composer$iv;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            void verticalArrangement$iv;
            Modifier measurePolicy$iv$iv2;
            Function0 $composer$iv$iv$iv;
            MeasurePolicy $composer$iv$iv;
            Alignment.Vertical modifier$iv;
            Arrangement.Horizontal $composer$iv2;
            void $composer3;
            void $composer$iv3;
            MeasurePolicy measurePolicy$iv$iv3;
            Function0 factory$iv$iv$iv;
            Modifier modifier$iv$iv2;
            Modifier modifier$iv2;
            void contentAlignment$iv;
            MutableInteractionSource mutableInteractionSource;
            Object object;
            void $composer4;
            void $composer$iv4;
            void measurePolicy$iv$iv4;
            void modifier$iv$iv3;
            void verticalAlignment$iv2;
            void horizontalArrangement$iv2;
            void $composer5;
            RowScope measurePolicy$iv$iv5;
            void modifier$iv$iv4;
            void verticalAlignment$iv3;
            void horizontalArrangement$iv3;
            Alignment.Vertical measurePolicy$iv$iv6;
            void modifier$iv$iv5;
            void verticalArrangement$iv2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1301531009, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfileHero.<anonymous>.<anonymous> (ProfileHero.kt:72)");
            }
            boolean sideBySide = Dp.compareTo-0680j_4((float)$this$BoxWithConstraints.getMaxWidth-D9Ej5fM(), (float)Dp.constructor-impl((float)900.0f)) >= 0;
            Arrangement.Vertical $changed2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)24.0f));
            Composer $composer$iv5 = $composer;
            Modifier modifier$iv3 = (Modifier)Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv5, (int)6);
            Composer $composer$iv$iv2 = $composer$iv5;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv5);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                void factory$iv$iv$iv2;
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv6, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv6 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv6 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal compositeKeyHash$iv$iv22 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)28.0f));
            localMap$iv$iv = measurePolicy$iv$iv6;
            Composer $composer$iv7 = $composer;
            Modifier modifier$iv4 = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv3, (Alignment.Vertical)verticalAlignment$iv3, (Composer)$composer$iv7, (int)54);
            Composer $composer$iv$iv3 = $composer$iv7;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv4);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                void factory$iv$iv$iv3;
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv3);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv5, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv8 = $composer$iv$iv$iv3;
            measurePolicy$iv$iv5 = (RowScope)RowScopeInstance.INSTANCE;
            measurePolicy$iv$iv5 = RowScope.weight$default((RowScope)measurePolicy$iv$iv5, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            Alignment.Vertical compositeKeyHash$iv$iv32 = Alignment.Companion.getCenterVertically();
            localMap$iv$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)28.0f));
            localMap$iv$iv2 = (Arrangement.Horizontal)localMap$iv$iv2;
            void $composer$iv9 = $composer5;
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv2, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv9, (int)54);
            void $composer$iv$iv4 = $composer$iv9;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv4, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv4, (Modifier)modifier$iv$iv3);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv4 = $composer$iv$iv4;
            if (!($composer$iv$iv$iv4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv4.startReusableNode();
            if ($composer$iv$iv$iv4.getInserting()) {
                void factory$iv$iv$iv4;
                $composer$iv$iv$iv4.createNode((Function0)factory$iv$iv$iv4);
            } else {
                $composer$iv$iv$iv4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl((Composer)$composer$iv$iv$iv4);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv4, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var67_34 = $composer$iv4 = $composer$iv$iv$iv4;
            RowScope cfr_ignored_1 = (RowScope)RowScopeInstance.INSTANCE;
            Modifier.Companion companion = Modifier.Companion;
            boolean bl = !$avatarLoading;
            void $this$cache$iv = $composer4;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableInteractionSource value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            MutableInteractionSource mutableInteractionSource2 = mutableInteractionSource = (MutableInteractionSource)object;
            companion = ClickableKt.clickable-O2vRcR0$default((Modifier)((Modifier)companion), (MutableInteractionSource)mutableInteractionSource2, null, (boolean)bl, null, null, (Function0)$onAvatarClick, (int)24, null);
            Alignment alignment = Alignment.Companion.getCenter();
            void $composer$iv10 = $composer4;
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            it$iv = modifier$iv2;
            MeasurePolicy measurePolicy = measurePolicy$iv4;
            void $composer$iv$iv5 = $composer$iv10;
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv5, (int)0));
            CompositionLocalMap localMap$iv$iv4 = $composer$iv$iv5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv5, (Modifier)modifier$iv$iv2);
            Function0 function04 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv5 = $composer$iv$iv5;
            if (!($composer$iv$iv$iv5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv5.startReusableNode();
            if ($composer$iv$iv$iv5.getInserting()) {
                $composer$iv$iv$iv5.createNode(factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv5);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var84_52 = $composer$iv3 = $composer$iv$iv$iv5;
            BoxScope cfr_ignored_2 = (BoxScope)BoxScopeInstance.INSTANCE;
            PremiumProfileImageKt.AccountProfileAvatar-TN_CM5M($user.getAvatar(), $premium, AvatarSize, $user.getAppearance(), null, (Composer)$composer3, 0x180 | ProfileAppearance.$stable << 9, 16);
            if ($avatarLoading) {
                void $composer6;
                void $composer$iv11;
                void modifier$iv$iv6;
                void contentAlignment$iv2;
                $composer3.startReplaceGroup(1739712393);
                Modifier modifier = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)72.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getBlack-0d7_KjU(), (float)0.62f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
                Alignment alignment2 = Alignment.Companion.getCenter();
                $composer$iv2 = $composer3;
                MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv2, (boolean)false);
                void var91_57 = modifier$iv;
                MeasurePolicy measurePolicy2 = measurePolicy$iv5;
                $composer$iv$iv = $composer$iv2;
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
                CompositionLocalMap localMap$iv$iv5 = $composer$iv$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv6);
                Function0 function05 = ComposeUiNode.Companion.getConstructor();
                $composer$iv$iv$iv = $composer$iv$iv;
                if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv$iv$iv.startReusableNode();
                if ($composer$iv$iv$iv.getInserting()) {
                    void factory$iv$iv$iv5;
                    $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv5);
                } else {
                    $composer$iv$iv$iv.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)localMap$iv$iv5, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)compositeKeyHash$iv$iv5, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv5, (Object)materialized$iv$iv5, (Function2)ComposeUiNode.Companion.getSetModifier());
                void var105_68 = $composer$iv11 = $composer$iv$iv$iv;
                BoxScope cfr_ignored_3 = (BoxScope)BoxScopeInstance.INSTANCE;
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)30.0f)), (long)Color.Companion.getWhite-0d7_KjU(), (float)Dp.constructor-impl((float)2.0f), (long)0L, (int)0, (float)0.0f, (Composer)$composer6, (int)438, (int)56);
                $composer$iv$iv$iv.endNode();
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(1740048743);
                $composer3.endReplaceGroup();
            }
            $composer$iv$iv$iv5.endNode();
            Arrangement.Vertical $this$dp$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            $composer$iv10 = $composer4;
            modifier$iv2 = (Modifier)Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            measurePolicy$iv4 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv10, (int)6);
            modifier$iv$iv2 = modifier$iv2;
            measurePolicy$iv$iv3 = measurePolicy$iv4;
            $composer$iv$iv5 = $composer$iv10;
            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv5, (int)0));
            localMap$iv$iv4 = $composer$iv$iv5.getCurrentCompositionLocalMap();
            materialized$iv$iv4 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv5, (Modifier)modifier$iv$iv2);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv5 = $composer$iv$iv5;
            if (!($composer$iv$iv$iv5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv5.startReusableNode();
            if ($composer$iv$iv$iv5.getInserting()) {
                $composer$iv$iv$iv5.createNode(factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv5.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl((Composer)$composer$iv$iv$iv5);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)localMap$iv$iv4, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)compositeKeyHash$iv$iv4, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv4, (Object)materialized$iv$iv4, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer3 = $composer$iv3 = $composer$iv$iv$iv5;
            ColumnScope cfr_ignored_4 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            ProfileUsernameKt.ProfileUsername-nW1ISZY($user, TextStyle.copy-p1EtxEg$default((TextStyle)MaterialTheme.INSTANCE.getTypography((Composer)$composer3, 6).getDisplaySmall(), (long)0L, (long)0L, (FontWeight)FontWeight.Companion.getBlack(), null, null, null, null, (long)0L, null, null, null, (long)0L, null, null, null, (int)0, (int)0, (long)0L, null, null, null, (int)0, (int)0, null, (int)0xFFFFFB, null), null, null, 0, (Composer)$composer3, User.$stable, 28);
            modifier$iv = Alignment.Companion.getCenterVertically();
            $composer$iv2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Alignment.Vertical vertical = modifier$iv;
            void $composer$iv12 = $composer3;
            Modifier modifier$iv5 = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv12, (int)54);
            measurePolicy$iv$iv2 = modifier$iv5;
            $composer$iv$iv = measurePolicy$iv6;
            void $composer$iv$iv6 = $composer$iv12;
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv6, (int)0));
            CompositionLocalMap localMap$iv$iv6 = $composer$iv$iv6.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv6, (Modifier)modifier$iv$iv);
            $composer$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv6 = $composer$iv$iv6;
            if (!($composer$iv$iv$iv6.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv6.startReusableNode();
            if ($composer$iv$iv$iv6.getInserting()) {
                void factory$iv$iv$iv6;
                $composer$iv$iv$iv6.createNode((Function0)factory$iv$iv$iv6);
            } else {
                $composer$iv$iv$iv6.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl((Composer)$composer$iv$iv$iv6);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv6, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv6, (Object)localMap$iv$iv6, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv6, (Object)compositeKeyHash$iv$iv6, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv6, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv6, (Object)materialized$iv$iv6, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var106_75 = $composer$iv = $composer$iv$iv$iv6;
            RowScope cfr_ignored_5 = (RowScope)RowScopeInstance.INSTANCE;
            PremiumUserBadgeKt.UserMembershipBadge($premium, null, (Composer)$composer2, 0, 2);
            $composer$iv$iv$iv6.endNode();
            TextKt.Text-Nvy7gAk((String)$summary, null, (long)($seasonal != null ? ChristmasProfilePalette.getMuted-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null)), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)24576, (int)0, (int)262122);
            ChristmasDecorKt.ChristmasProfileNote(PaddingKt.padding-qDBjuR0$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (float)Dp.constructor-impl((float)2.0f), (float)0.0f, (float)0.0f, (int)13, null), (Composer)$composer3, 6, 0);
            $composer$iv$iv$iv5.endNode();
            $composer$iv$iv$iv4.endNode();
            if (sideBySide) {
                $composer5.startReplaceGroup(-2085849517);
                if ($premium) {
                    $composer5.startReplaceGroup(-760021300);
                    ProfilePremiumCardKt.ProfilePremiumCard($user.getAppearance().getAnimationsEnabled(), (Function1<? super Integer, Unit>)$onPremiumBenefit, (Composer)$composer5, 0);
                    $composer5.endReplaceGroup();
                } else {
                    $composer5.startReplaceGroup(-760018299);
                    Integer n = $focusedAction;
                    int n2 = $actions.size();
                    ProfilePointsCardKt.ProfilePointsCard($user.getPointKawaii(), n != null && n == n2, (Function0<Unit>)$onPoints, null, (Composer)$composer5, 0, 8);
                    $composer5.endReplaceGroup();
                }
                $composer5.endReplaceGroup();
            } else {
                $composer5.startReplaceGroup(-2085624643);
                $composer5.endReplaceGroup();
            }
            $composer$iv$iv$iv3.endNode();
            if (!sideBySide) {
                boolean bl2;
                $composer.startReplaceGroup(1332562267);
                if (bl2) {
                    void var2_2;
                    $composer.startReplaceGroup(-511202736);
                    ProfilePremiumCardKt.ProfilePremiumCard($user.getAppearance().getAnimationsEnabled(), (Function1<? super Integer, Unit>)var2_2, $composer, 0);
                    $composer.endReplaceGroup();
                } else {
                    void var1_1;
                    void var3_3;
                    $composer.startReplaceGroup(-511199863);
                    void v2 = var3_3;
                    int n = $actions.size();
                    ProfilePointsCardKt.ProfilePointsCard(var1_1.getPointKawaii(), v2 != null && v2.intValue() == n, (Function0<Unit>)$onPoints, null, $composer, 0, 8);
                    $composer.endReplaceGroup();
                }
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1332775609);
                $composer.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var11_12;
            var11_12.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileHero$lambda$2$1$0$0$0(Function1 $onAction, ProfileAction $action) {
        void var1_1;
        $onAction.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileHero$lambda$3(User $user, String $summary, boolean $avatarLoading, List $actions, Integer $focusedAction, Function0 $onAvatarClick, Function1 $onAction, Function0 $onPoints, Function1 $onPremiumBenefit, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ProfileHeroKt.ProfileHero($user, (String)var1_1, (boolean)var2_2, (List<? extends ProfileAction>)var3_3, $focusedAction, (Function0<Unit>)$onAvatarClick, (Function1<? super ProfileAction, Unit>)$onAction, (Function0<Unit>)$onPoints, (Function1<? super Integer, Unit>)$onPremiumBenefit, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ActionPill$lambda$4$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(ProfileHeroKt.ActionPill$lambda$3((State<Float>)$scale$delegate));
        var1_1.setScaleY(ProfileHeroKt.ActionPill$lambda$3((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ActionPill$lambda$7(ProfileAction $action, boolean $focused, String $label, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ProfileHeroKt.ActionPill($action, (boolean)var1_1, (String)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }
}

