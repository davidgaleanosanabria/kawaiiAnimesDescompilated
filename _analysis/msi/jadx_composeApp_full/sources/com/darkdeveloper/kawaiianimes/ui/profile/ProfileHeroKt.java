package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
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
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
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
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.User;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasDecorKt;
import com.darkdeveloper.kawaiianimes.ui.components.KeyCapKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImageKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.PremiumUserBadgeKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.ProfileUsernameKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProfileHero.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileHeroKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\u001a\u009f\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0001b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010\u0018\u001aE\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011H\u0003b\u0002\b\u0019b\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010\"\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006#²\u0006\n\u0010$\u001a\u00020%X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020%X\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020(X\u008a\u0084\u0002"}, d2 = {"AvatarSize", "Landroidx/compose/ui/unit/Dp;", "F", "ProfileHero", "", "user", "Lcom/darkdeveloper/kawaiianimes/domain/model/User;", "summary", "", "avatarLoading", "", "actions", "", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileAction;", "focusedAction", "", "onAvatarClick", "Lkotlin/Function0;", "onAction", "Lkotlin/Function1;", "onPoints", "onPremiumBenefit", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/User;Ljava/lang/String;ZLjava/util/List;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ActionPill", "action", "focused", "label", "onClick", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileAction;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "ring", "Landroidx/compose/ui/graphics/Color;", "background", "scale", ""})
@SourceDebugExtension({"SMAP\nProfileHero.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileHero.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileHeroKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,152:1\n1047#2,6:153\n1047#2,6:229\n1047#2,6:244\n1047#2,6:252\n1047#2,6:394\n1#3:159\n142#4:160\n142#4:161\n142#4:193\n142#4:250\n142#4:251\n142#4:258\n142#4:259\n142#4:288\n142#4:296\n142#4:297\n142#4:331\n142#4:365\n142#4:431\n142#4:463\n142#4:472\n142#4:506\n142#4:544\n142#4:561\n87#5:162\n85#5,8:163\n94#5:243\n87#5:298\n83#5,10:299\n87#5:473\n83#5,10:474\n94#5:548\n94#5:560\n81#6,6:171\n88#6,6:186\n81#6,6:205\n88#6,6:220\n96#6:238\n96#6:242\n81#6,6:266\n88#6,6:281\n96#6:291\n81#6,6:309\n88#6,6:324\n81#6,6:343\n88#6,6:358\n81#6,6:372\n88#6,6:387\n81#6,6:409\n88#6,6:424\n81#6,6:441\n88#6,6:456\n96#6:466\n96#6:470\n81#6,6:484\n88#6,6:499\n81#6,6:518\n88#6,6:533\n96#6:542\n96#6:547\n96#6:551\n96#6:555\n96#6:559\n402#7,9:177\n411#7:192\n402#7,9:211\n411#7:226\n412#7,2:236\n412#7,2:240\n402#7,9:272\n411#7:287\n412#7,2:289\n402#7,9:315\n411#7:330\n402#7,9:349\n411#7:364\n402#7,9:378\n411#7:393\n402#7,9:415\n411#7:430\n402#7,9:447\n411#7:462\n412#7,2:464\n412#7,2:468\n402#7,9:490\n411#7:505\n402#7,9:524\n411#7,3:539\n412#7,2:545\n412#7,2:549\n412#7,2:553\n412#7,2:557\n99#8:194\n95#8,10:195\n106#8:239\n99#8,6:260\n106#8:292\n99#8:332\n95#8,10:333\n99#8,6:366\n99#8:507\n95#8,10:508\n106#8:543\n106#8:552\n106#8:556\n2208#9,2:227\n2210#9:235\n85#10:293\n85#10:294\n85#10:295\n70#11:400\n68#11,8:401\n70#11:432\n68#11,8:433\n77#11:467\n77#11:471\n*S KotlinDebug\n*F\n+ 1 ProfileHero.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileHeroKt\n*L\n58#1:153,6\n116#1:229,6\n134#1:244,6\n142#1:252,6\n80#1:394,6\n69#1:160\n70#1:161\n114#1:193\n140#1:250\n141#1:251\n143#1:258\n144#1:259\n147#1:288\n73#1:296\n74#1:297\n75#1:331\n76#1:365\n89#1:431\n91#1:463\n94#1:472\n96#1:506\n100#1:544\n46#1:561\n65#1:162\n65#1:163,8\n65#1:243\n74#1:298\n74#1:299,10\n94#1:473\n94#1:474,10\n94#1:548\n74#1:560\n65#1:171,6\n65#1:186,6\n114#1:205,6\n114#1:220,6\n114#1:238\n65#1:242\n132#1:266,6\n132#1:281,6\n132#1:291\n74#1:309,6\n74#1:324,6\n75#1:343,6\n75#1:358,6\n76#1:372,6\n76#1:387,6\n77#1:409,6\n77#1:424,6\n88#1:441,6\n88#1:456,6\n88#1:466\n77#1:470\n94#1:484,6\n94#1:499,6\n96#1:518,6\n96#1:533,6\n96#1:542\n94#1:547\n76#1:551\n75#1:555\n74#1:559\n65#1:177,9\n65#1:192\n114#1:211,9\n114#1:226\n114#1:236,2\n65#1:240,2\n132#1:272,9\n132#1:287\n132#1:289,2\n74#1:315,9\n74#1:330\n75#1:349,9\n75#1:364\n76#1:378,9\n76#1:393\n77#1:415,9\n77#1:430\n88#1:447,9\n88#1:462\n88#1:464,2\n77#1:468,2\n94#1:490,9\n94#1:505\n96#1:524,9\n96#1:539,3\n94#1:545,2\n76#1:549,2\n75#1:553,2\n74#1:557,2\n114#1:194\n114#1:195,10\n114#1:239\n132#1:260,6\n132#1:292\n75#1:332\n75#1:333,10\n76#1:366,6\n96#1:507\n96#1:508,10\n96#1:543\n76#1:552\n75#1:556\n115#1:227,2\n115#1:235\n127#1:293\n130#1:294\n131#1:295\n77#1:400\n77#1:401,8\n88#1:432\n88#1:433,8\n88#1:467\n77#1:471\n*E\n"})
public final class ProfileHeroKt {
    private static final float AvatarSize = Dp.constructor-impl(112.0f);

    private static final Unit ProfileHero$lambda$3(User $user, String $summary, boolean $avatarLoading, List $actions, Integer $focusedAction, Function0 $onAvatarClick, Function1 $onAction, Function0 $onPoints, Function1 $onPremiumBenefit, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        ProfileHero($user, $summary, $avatarLoading, $actions, $focusedAction, $onAvatarClick, $onAction, $onPoints, $onPremiumBenefit, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ActionPill$lambda$7(ProfileAction $action, boolean $focused, String $label, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        ActionPill($action, $focused, $label, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ProfileHero$lambda$0$0(int it) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0232  */
    /* JADX WARN: Code duplicated, block: B:105:0x0243  */
    /* JADX WARN: Code duplicated, block: B:106:0x0247  */
    /* JADX WARN: Code duplicated, block: B:109:0x0256  */
    /* JADX WARN: Code duplicated, block: B:110:0x0267  */
    /* JADX WARN: Code duplicated, block: B:113:0x0323  */
    /* JADX WARN: Code duplicated, block: B:116:0x0337  */
    /* JADX WARN: Code duplicated, block: B:117:0x0343  */
    /* JADX WARN: Code duplicated, block: B:120:0x044c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0460  */
    /* JADX WARN: Code duplicated, block: B:124:0x046c  */
    /* JADX WARN: Code duplicated, block: B:128:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:130:0x0503  */
    /* JADX WARN: Code duplicated, block: B:134:0x0521  */
    /* JADX WARN: Code duplicated, block: B:137:0x052d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0541  */
    /* JADX WARN: Code duplicated, block: B:141:0x0545  */
    /* JADX WARN: Code duplicated, block: B:144:0x0566  */
    /* JADX WARN: Code duplicated, block: B:146:0x0571  */
    /* JADX WARN: Code duplicated, block: B:152:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:155:0x05db  */
    /* JADX WARN: Code duplicated, block: B:158:0x05fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x0199  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:90:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x0211  */
    /* JADX WARN: Code duplicated, block: B:99:0x0224  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1538762699, startOffset = 2255, endOffset = 5725)
    @Composable
    public static final void ProfileHero(User user, String summary, boolean avatarLoading, List<? extends ProfileAction> list, Integer focusedAction, Function0<Unit> function0, Function1<? super ProfileAction, Unit> function1, Function0<Unit> function2, Function1<? super Integer, Unit> function3, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z2;
        ChristmasProfilePalette seasonal;
        Brush brush;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        int index$iv;
        int index;
        ProfileAction action;
        ProfileAction profileAction;
        boolean z3;
        String label;
        boolean z4;
        boolean invalid$iv;
        Object obj;
        Object it$iv;
        Object obj2;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(list, "actions");
        Intrinsics.checkNotNullParameter(function0, "onAvatarClick");
        Intrinsics.checkNotNullParameter(function1, "onAction");
        Intrinsics.checkNotNullParameter(function2, "onPoints");
        Composer $composer2 = $composer.startRestartGroup(1538762699);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(user) : $composer2.changedInstance(user) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(summary) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(avatarLoading) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(focusedAction) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 8388608 : 4194304;
        }
        if ((i & 256) == 0) {
            if (($changed & 100663296) == 0) {
                i2 = $dirty;
                i3 = $composer2.changedInstance(function3) ? 67108864 : 33554432;
            }
            if ((i & 512) != 0) {
                if (($changed & 805306368) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i5 = 536870912;
                    } else {
                        i5 = 268435456;
                    }
                }
                if (($dirty & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 256) != 0) {
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = (v0) -> {
                                return ProfileHero$lambda$0$0(v0);
                            };
                            $composer2.updateRememberedValue(value$iv);
                            obj2 = value$iv;
                        } else {
                            obj2 = it$iv;
                        }
                        function3 = (Function1) obj2;
                    }
                    if ((i & 512) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1538762699, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileHero (ProfileHero.kt:59)");
                    }
                    if (user.isPremium() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean premium = z2;
                    seasonal = ChristmasProfilePaletteKt.christmasProfilePalette($composer2, 0);
                    if (seasonal != null) {
                        brush = (Brush) new SolidColor(ChristmasProfilePalette.m1598getCard0d7_KjU(), (DefaultConstructorMarker) null);
                    } else {
                        brush = Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279968832L)), Color.box-impl(ColorKt.Color(4278782220L))}), 0.0f, 0.0f, 0, 14, (Object) null);
                    }
                    Brush background = brush;
                    Modifier modifier$iv = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), background, (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(30.0f));
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(24.0f));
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
                    Function1<? super Integer, Unit> function4 = function3;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1301531009, true, (v10, v11, v12) -> {
                        return ProfileHero$lambda$2$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, v10, v11, v12);
                    }, $composer2, 54), $composer2, 3078, 6);
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                    Modifier modifier$iv2 = Modifier.Companion;
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 6);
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
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    $composer2.startReplaceGroup(1920130768);
                    List<? extends ProfileAction> $this$forEachIndexed$iv = list;
                    index$iv = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        index = index$iv;
                        index$iv++;
                        if (index < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        action = (ProfileAction) item$iv;
                        profileAction = action;
                        if (focusedAction == null && focusedAction.intValue() == index) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        label = action.getLabel();
                        if (($dirty & 3670016) == 1048576) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv = z4 | $composer2.changed(action.ordinal());
                        Object it$iv2 = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv2 = () -> {
                                return ProfileHero$lambda$2$1$0$0$0(r0, r1);
                            };
                            profileAction = profileAction;
                            z3 = z3;
                            label = label;
                            $composer2.updateRememberedValue(value$iv2);
                            obj = value$iv2;
                        } else {
                            obj = it$iv2;
                        }
                        ActionPill(profileAction, z3, label, (Function0) obj, $composer2, 0);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.endNode();
                    $composer2.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Function1<? super Integer, Unit> function5 = function3;
                    Modifier modifier2 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                        return ProfileHero$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                    });
                }
            }
            i4 = $dirty;
            i5 = 805306368;
            $dirty = i4 | i5;
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 256) != 0) {
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv3 = (v0) -> {
                            return ProfileHero$lambda$0$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv3);
                        obj2 = value$iv3;
                    } else {
                        obj2 = it$iv;
                    }
                    function3 = (Function1) obj2;
                }
                if ((i & 512) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1538762699, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileHero (ProfileHero.kt:59)");
                }
                if (user.isPremium() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean premium2 = z2;
                seasonal = ChristmasProfilePaletteKt.christmasProfilePalette($composer2, 0);
                if (seasonal != null) {
                    brush = (Brush) new SolidColor(ChristmasProfilePalette.m1598getCard0d7_KjU(), (DefaultConstructorMarker) null);
                } else {
                    brush = Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279968832L)), Color.box-impl(ColorKt.Color(4278782220L))}), 0.0f, 0.0f, 0, 14, (Object) null);
                }
                Brush background2 = brush;
                Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), background2, (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(30.0f));
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(24.0f));
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 6);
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
                Function1<? super Integer, Unit> function6 = function3;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1301531009, true, (v10, v11, v12) -> {
                    return ProfileHero$lambda$2$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, v10, v11, v12);
                }, $composer2, 54), $composer2, 3078, 6);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                Modifier modifier$iv4 = Modifier.Companion;
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 6);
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
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                $composer2.startReplaceGroup(1920130768);
                List<? extends ProfileAction> $this$forEachIndexed$iv2 = list;
                index$iv = 0;
                while (r0.hasNext()) {
                    index = index$iv;
                    index$iv++;
                    if (index < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    action = (ProfileAction) item$iv;
                    profileAction = action;
                    if (focusedAction == null) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    label = action.getLabel();
                    if (($dirty & 3670016) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z4 | $composer2.changed(action.ordinal());
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv4 = () -> {
                            return ProfileHero$lambda$2$1$0$0$0(r0, r1);
                        };
                        profileAction = profileAction;
                        z3 = z3;
                        label = label;
                        $composer2.updateRememberedValue(value$iv4);
                        obj = value$iv4;
                    } else {
                        Object value$iv5 = () -> {
                            return ProfileHero$lambda$2$1$0$0$0(r0, r1);
                        };
                        profileAction = profileAction;
                        z3 = z3;
                        label = label;
                        $composer2.updateRememberedValue(value$iv5);
                        obj = value$iv5;
                    }
                    ActionPill(profileAction, z3, label, (Function0) obj, $composer2, 0);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function1<? super Integer, Unit> function7 = function3;
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                    return ProfileHero$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                });
            }
        }
        i2 = $dirty;
        i3 = 100663296;
        $dirty = i2 | i3;
        if ((i & 512) != 0) {
            if (($changed & 805306368) == 0) {
                i4 = $dirty;
                if ($composer2.changed(modifier)) {
                    i5 = 536870912;
                } else {
                    i5 = 268435456;
                }
            }
            if (($dirty & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 256) != 0) {
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv6 = (v0) -> {
                            return ProfileHero$lambda$0$0(v0);
                        };
                        $composer2.updateRememberedValue(value$iv6);
                        obj2 = value$iv6;
                    } else {
                        obj2 = it$iv;
                    }
                    function3 = (Function1) obj2;
                }
                if ((i & 512) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1538762699, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileHero (ProfileHero.kt:59)");
                }
                if (user.isPremium() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean premium3 = z2;
                seasonal = ChristmasProfilePaletteKt.christmasProfilePalette($composer2, 0);
                if (seasonal != null) {
                    brush = (Brush) new SolidColor(ChristmasProfilePalette.m1598getCard0d7_KjU(), (DefaultConstructorMarker) null);
                } else {
                    brush = Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279968832L)), Color.box-impl(ColorKt.Color(4278782220L))}), 0.0f, 0.0f, 0, 14, (Object) null);
                }
                Brush background3 = brush;
                Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), background3, (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(30.0f));
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(24.0f));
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
                Function1<? super Integer, Unit> function8 = function3;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1301531009, true, (v10, v11, v12) -> {
                    return ProfileHero$lambda$2$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, v10, v11, v12);
                }, $composer2, 54), $composer2, 3078, 6);
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                Modifier modifier$iv6 = Modifier.Companion;
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, 6);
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
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                $composer2.startReplaceGroup(1920130768);
                List<? extends ProfileAction> $this$forEachIndexed$iv3 = list;
                index$iv = 0;
                while (r0.hasNext()) {
                    index = index$iv;
                    index$iv++;
                    if (index < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    action = (ProfileAction) item$iv;
                    profileAction = action;
                    if (focusedAction == null) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    label = action.getLabel();
                    if (($dirty & 3670016) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z4 | $composer2.changed(action.ordinal());
                    Object it$iv4 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv7 = () -> {
                            return ProfileHero$lambda$2$1$0$0$0(r0, r1);
                        };
                        profileAction = profileAction;
                        z3 = z3;
                        label = label;
                        $composer2.updateRememberedValue(value$iv7);
                        obj = value$iv7;
                    } else {
                        Object value$iv8 = () -> {
                            return ProfileHero$lambda$2$1$0$0$0(r0, r1);
                        };
                        profileAction = profileAction;
                        z3 = z3;
                        label = label;
                        $composer2.updateRememberedValue(value$iv8);
                        obj = value$iv8;
                    }
                    ActionPill(profileAction, z3, label, (Function0) obj, $composer2, 0);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function1<? super Integer, Unit> function9 = function3;
                Modifier modifier4 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                    return ProfileHero$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
                });
            }
        }
        i4 = $dirty;
        i5 = 805306368;
        $dirty = i4 | i5;
        if (($dirty & 306783379) != 306783378) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 256) != 0) {
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv9 = (v0) -> {
                        return ProfileHero$lambda$0$0(v0);
                    };
                    $composer2.updateRememberedValue(value$iv9);
                    obj2 = value$iv9;
                } else {
                    obj2 = it$iv;
                }
                function3 = (Function1) obj2;
            }
            if ((i & 512) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1538762699, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileHero (ProfileHero.kt:59)");
            }
            if (user.isPremium() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean premium4 = z2;
            seasonal = ChristmasProfilePaletteKt.christmasProfilePalette($composer2, 0);
            if (seasonal != null) {
                brush = (Brush) new SolidColor(ChristmasProfilePalette.m1598getCard0d7_KjU(), (DefaultConstructorMarker) null);
            } else {
                brush = Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4279968832L)), Color.box-impl(ColorKt.Color(4278782220L))}), 0.0f, 0.0f, 0, 14, (Object) null);
            }
            Brush background4 = brush;
            Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4(BackgroundKt.background$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), background4, (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(30.0f));
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(24.0f));
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 6);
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
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            Function1<? super Integer, Unit> function10 = function3;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1301531009, true, (v10, v11, v12) -> {
                return ProfileHero$lambda$2$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, v10, v11, v12);
            }, $composer2, 54), $composer2, 3078, 6);
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Modifier modifier$iv8 = Modifier.Companion;
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, 6);
            int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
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
            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(1920130768);
            List<? extends ProfileAction> $this$forEachIndexed$iv4 = list;
            index$iv = 0;
            while (r0.hasNext()) {
                index = index$iv;
                index$iv++;
                if (index < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                action = (ProfileAction) item$iv;
                profileAction = action;
                if (focusedAction == null) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                label = action.getLabel();
                if (($dirty & 3670016) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z4 | $composer2.changed(action.ordinal());
                Object it$iv5 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv10 = () -> {
                        return ProfileHero$lambda$2$1$0$0$0(r0, r1);
                    };
                    profileAction = profileAction;
                    z3 = z3;
                    label = label;
                    $composer2.updateRememberedValue(value$iv10);
                    obj = value$iv10;
                } else {
                    Object value$iv11 = () -> {
                        return ProfileHero$lambda$2$1$0$0$0(r0, r1);
                    };
                    profileAction = profileAction;
                    z3 = z3;
                    label = label;
                    $composer2.updateRememberedValue(value$iv11);
                    obj = value$iv11;
                }
                ActionPill(profileAction, z3, label, (Function0) obj, $composer2, 0);
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function1<? super Integer, Unit> function11 = function3;
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v12, v13) -> {
                return ProfileHero$lambda$3(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, v12, v13);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1301531009, startOffset = 3077, endOffset = 5460)
    @Composable
    private static final Unit ProfileHero$lambda$2$0(boolean $premium, User $user, Function1 $onPremiumBenefit, Integer $focusedAction, List $actions, Function0 $onPoints, boolean $avatarLoading, Function0 $onAvatarClick, String $summary, ChristmasProfilePalette $seasonal, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1301531009, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileHero.<anonymous>.<anonymous> (ProfileHero.kt:72)");
            }
            boolean sideBySide = Dp.compareTo-0680j_4($this$BoxWithConstraints.getMaxWidth-D9Ej5fM(), Dp.constructor-impl(900.0f)) >= 0;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(24.0f));
            Modifier modifier$iv = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 6);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(28.0f));
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 54);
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
            Modifier modifier$iv3 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(28.0f));
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, 54);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            Modifier modifier = Modifier.Companion;
            boolean z = !$avatarLoading;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier$iv4 = ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, z, (String) null, (Role) null, $onAvatarClick, 24, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            PremiumProfileImageKt.m1031AccountProfileAvatarTN_CM5M($user.getAvatar(), $premium, AvatarSize, $user.getAppearance(), null, $composer, 384 | (ProfileAppearance.$stable << 9), 16);
            if ($avatarLoading) {
                $composer.startReplaceGroup(1739712393);
                Modifier modifier$iv5 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(72.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.62f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
                Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(factory$iv$iv$iv5);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(30.0f)), Color.Companion.getWhite-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 438, 56);
                $composer.endNode();
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1740048743);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Modifier modifier$iv6 = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, 6);
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv6);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv6);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            ProfileUsernameKt.m1036ProfileUsernamenW1ISZY($user, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, 6).getDisplaySmall(), 0L, 0L, FontWeight.Companion.getBlack(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), null, null, 0, $composer, User.$stable, 28);
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Modifier modifier$iv7 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer, 54);
            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer, modifier$iv7);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(factory$iv$iv$iv7);
            } else {
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            PremiumUserBadgeKt.UserMembershipBadge($premium, null, $composer, 0, 2);
            $composer.endNode();
            TextKt.Text-Nvy7gAk($summary, (Modifier) null, $seasonal != null ? ChristmasProfilePalette.m1602getMuted0d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24576, 0, 262122);
            ChristmasDecorKt.ChristmasProfileNote(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2.0f), 0.0f, 0.0f, 13, (Object) null), $composer, 6, 0);
            $composer.endNode();
            $composer.endNode();
            if (sideBySide) {
                $composer.startReplaceGroup(-2085849517);
                if ($premium) {
                    $composer.startReplaceGroup(-760021300);
                    ProfilePremiumCardKt.ProfilePremiumCard($user.getAppearance().getAnimationsEnabled(), $onPremiumBenefit, $composer, 0);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-760018299);
                    ProfilePointsCardKt.ProfilePointsCard($user.getPointKawaii(), $focusedAction != null && $focusedAction.intValue() == $actions.size(), $onPoints, null, $composer, 0, 8);
                    $composer.endReplaceGroup();
                }
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-2085624643);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (sideBySide) {
                $composer.startReplaceGroup(1332775609);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1332562267);
                if ($premium) {
                    $composer.startReplaceGroup(-511202736);
                    ProfilePremiumCardKt.ProfilePremiumCard($user.getAppearance().getAnimationsEnabled(), $onPremiumBenefit, $composer, 0);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-511199863);
                    ProfilePointsCardKt.ProfilePointsCard($user.getPointKawaii(), $focusedAction != null && $focusedAction.intValue() == $actions.size(), $onPoints, null, $composer, 0, 8);
                    $composer.endReplaceGroup();
                }
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit ProfileHero$lambda$2$1$0$0$0(Function1 $onAction, ProfileAction $action) {
        $onAction.invoke($action);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x03af  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1834912081, startOffset = 5747, endOffset = 7493)
    @Composable
    private static final void ActionPill(ProfileAction action, boolean focused, String label, Function0<Unit> function0, Composer $composer, int $changed) {
        long jM1600getAction0d7_KjU;
        Object obj;
        Object obj2;
        long jM1653getAccent0d7_KjU;
        Composer $composer2 = $composer.startRestartGroup(1834912081);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(action.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focused) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(label) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if ($composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1834912081, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ActionPill (ProfileHero.kt:122)");
            }
            Shape shapeRoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
            ChristmasProfilePalette seasonal = ChristmasProfilePaletteKt.christmasProfilePalette($composer2, 0);
            boolean download = action == ProfileAction.Downloads;
            String str = "pillRing";
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU(), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "pillRing", (Function1) null, $composer2, 432, 8);
            if (seasonal != null) {
                jM1600getAction0d7_KjU = (focused || download) ? ChristmasProfilePalette.m1600getAction0d7_KjU() : ChristmasProfilePalette.m1598getCard0d7_KjU();
            } else {
                str = null;
                jM1600getAction0d7_KjU = Color.copy-wmQWz5c$default(action.m1653getAccent0d7_KjU(), focused ? 0.3f : 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(jM1600getAction0d7_KjU, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "pillBackground", (Function1) null, $composer2, 432, 8);
            State scale$delegate = AnimateAsStateKt.animateFloatAsState(focused ? 1.05f : 1.0f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "pillScale", (Function1) null, $composer2, 3072, 20);
            Modifier modifier = Modifier.Companion;
            boolean invalid$iv = $composer2.changed(scale$delegate);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v1) -> {
                    return ActionPill$lambda$4$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier2 = BorderKt.border-xT4_qwU(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj), shapeRoundedCornerShape), ActionPill$lambda$2(background$delegate), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.0f), ActionPill$lambda$0(ring$delegate), shapeRoundedCornerShape), Dp.constructor-impl(1.0f), seasonal != null ? ChristmasProfilePalette.m1599getOutline0d7_KjU() : Color.copy-wmQWz5c$default(action.m1653getAccent0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), shapeRoundedCornerShape);
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(ClickableKt.clickable-O2vRcR0$default(modifier2, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(9.0f), Dp.constructor-impl(10.0f), Dp.constructor-impl(9.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(9.0f));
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
            ImageVector icon = action.getIcon();
            if (seasonal != null) {
                Color color = Color.box-impl(ChristmasProfilePalette.m1603getGold0d7_KjU());
                color.unbox-impl();
                Color color2 = download ? color : null;
                if (color2 != null) {
                    jM1653getAccent0d7_KjU = color2.unbox-impl();
                } else {
                    jM1653getAccent0d7_KjU = action.m1653getAccent0d7_KjU();
                }
            } else {
                jM1653getAccent0d7_KjU = action.m1653getAccent0d7_KjU();
            }
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(19.0f)), jM1653getAccent0d7_KjU, $composer2, 432, 0);
            TextKt.Text-Nvy7gAk(label, (Modifier) null, seasonal != null ? ChristmasProfilePalette.m1601getText0d7_KjU() : Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & ($dirty >> 6)), 27648, 237482);
            KeyCapKt.KeyCap(action.getKeyLabel(), null, 10.0f, $composer2, 384, 2);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return ActionPill$lambda$7(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final long ActionPill$lambda$0(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final long ActionPill$lambda$2(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final float ActionPill$lambda$3(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit ActionPill$lambda$4$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(ActionPill$lambda$3($scale$delegate));
        $this$graphicsLayer.setScaleY(ActionPill$lambda$3($scale$delegate));
        return Unit.INSTANCE;
    }
}
