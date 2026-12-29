package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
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
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.Paint_nonAndroidKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Path_nonAndroidKt;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import coil3.PlatformContext;
import coil3.compose.LocalPlatformContext_nonAndroidKt;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_nonAndroidKt;
import com.darkdeveloper.kawaiianimes.data.repository.LocalProfileFrame;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameEffect;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAppearance;
import com.darkdeveloper.kawaiianimes.domain.model.RemoteProfileFrameIdsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffects;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasEffectsKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowKt;
import com.darkdeveloper.kawaiianimes.ui.branding.ChristmasSnowStyle;
import com.darkdeveloper.kawaiianimes.ui.branding.SeasonalBrandingKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kawaiianimeskmp.composeapp.generated.resources.Drawable0_commonMainKt;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: PremiumProfileImage.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/PremiumProfileImageKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000 \u0001\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\u001aM\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\u0004\b\u000e\u0010\u000f\u001aY\u0010\u0014\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u0007H\u0007b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\u0004\b\u0017\u0010\u0018\u001a=\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d2\u0006\u0010\f\u001a\u00020\rH\u0003b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\u0002\u0010\u001e\u001a\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u0005H\u0002\u001aI\u0010!\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001dH\u0001b\u0002\b\u0010b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\u0002\u0010$\u001aL\u0010%\u001a\u00020\u0003*\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020\u0001H\u0000\u001a3\u00104\u001a\u00020\u0003*\u00020&2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020-2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;H\u0002¢\u0006\u0004\b<\u0010=\u001a\u001f\u0010>\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b?\u0010@\u001a\u0010\u0010A\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001a\u0019\u0010B\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0001b\u0002\b\u0010¢\u0006\u0002\u0010C\u001a#\u0010D\u001a\u00020\u00012\u0006\u0010E\u001a\u00020\u00072\b\b\u0002\u0010F\u001a\u00020GH\u0001b\u0002\b\u0010¢\u0006\u0002\u0010H\u001a'\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d2\u0006\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020GH\u0001b\u0002\b\u0010¢\u0006\u0002\u0010J\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006K²\u0006\u0016\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0MX\u008a\u0084\u0002²\u0006\n\u0010N\u001a\u00020OX\u008a\u0084\u0002"}, d2 = {"FRAMED_AVATAR_FRACTION", "", "AccountProfileAvatar", "", "imageUrl", "", "isPremium", "", "avatarSize", "Landroidx/compose/ui/unit/Dp;", "appearance", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;", "modifier", "Landroidx/compose/ui/Modifier;", "AccountProfileAvatar-TN_CM5M", "(Ljava/lang/String;ZFLcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PremiumProfileImage", "size", "christmasFrame", "PremiumProfileImage-osbwsH8", "(Ljava/lang/String;ZFLandroidx/compose/ui/Modifier;Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;ZLandroidx/compose/runtime/Composer;II)V", "RemoteFrameMotion", "frame", "Lcom/darkdeveloper/kawaiianimes/data/repository/LocalProfileFrame;", "clock", "Landroidx/compose/runtime/State;", "(Lcom/darkdeveloper/kawaiianimes/data/repository/LocalProfileFrame;Landroidx/compose/runtime/State;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "illustratedFrameResource", "Lorg/jetbrains/compose/resources/DrawableResource;", "IllustratedFrameArt", "animated", "sharedClock", "(Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;II)V", "replaceFrameArtworkRegion", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "artwork", "Landroidx/compose/ui/graphics/painter/Painter;", "part", "Lcom/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPart;", "wave", "mask", "Landroidx/compose/ui/graphics/Brush;", "aperture", "Landroidx/compose/ui/graphics/Path;", "removalPaint", "Landroidx/compose/ui/graphics/Paint;", "replacementPaint", "frameSide", "frameArtworkMask", "bounds", "Landroidx/compose/ui/geometry/Rect;", "brush", "mode", "Landroidx/compose/ui/graphics/BlendMode;", "frameSize", "Landroidx/compose/ui/geometry/Size;", "frameArtworkMask-n_YweuI", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/graphics/Brush;IJ)V", "premiumFrameSize", "premiumFrameSize-D5KLDUw", "(FLcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;)F", "avatarFrameFraction", "appearanceMotionEnabled", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAppearance;Landroidx/compose/runtime/Composer;I)Z", "appearancePhase", "enabled", "durationMillis", "", "(ZILandroidx/compose/runtime/Composer;II)F", "rememberAppearancePhase", "(ZILandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "KawaiiAnimesKMP:composeApp", "cached", "", "lifecycle", "Landroidx/lifecycle/Lifecycle$State;"})
@SourceDebugExtension({"SMAP\nPremiumProfileImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumProfileImage.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/PremiumProfileImageKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Inject.kt\norg/koin/compose/InjectKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 11 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 13 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 14 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 15 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 16 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 17 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 18 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 19 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 20 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 21 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,363:1\n1047#2,6:364\n1128#2,3:378\n1131#2,3:382\n1047#2,6:385\n1047#2,3:392\n1050#2,3:399\n1047#2,6:402\n1047#2,6:408\n1047#2,6:414\n1047#2,6:420\n1047#2,6:426\n1047#2,6:432\n1047#2,6:438\n1047#2,6:444\n1047#2,6:450\n1047#2,6:456\n1047#2,3:571\n1050#2,3:575\n1047#2,6:578\n1047#2,6:584\n1047#2,6:624\n75#3:370\n75#3:391\n75#3:563\n75#3:630\n72#4:371\n72#4:562\n82#4:592\n1#5:372\n90#6:373\n88#6,4:374\n92#6:381\n1745#7:395\n1820#7,3:396\n2208#7,2:685\n2210#7:705\n33#8:462\n33#8:551\n53#9,3:463\n60#9:520\n70#9:523\n60#9:538\n70#9:541\n53#9,3:543\n60#9:547\n70#9:550\n53#9,3:552\n179#10:466\n260#10,14:467\n145#10:481\n260#10,9:482\n124#10,7:491\n270#10,4:498\n179#10:502\n260#10,14:503\n124#10,3:524\n179#10:527\n260#10,9:528\n270#10,4:555\n128#10,3:559\n195#10:635\n260#10,9:636\n212#10,8:645\n260#10,9:653\n235#10:662\n260#10,14:663\n270#10,4:677\n270#10,4:681\n179#10:690\n260#10,14:691\n57#11:517\n62#11:518\n62#11:687\n62#11:688\n62#11:689\n65#12:519\n69#12:522\n65#12:537\n69#12:540\n23#13:521\n23#13:539\n23#13:548\n30#14:542\n57#15:546\n61#15:549\n869#16:564\n866#16,6:565\n867#17:574\n85#18:590\n85#18:591\n70#19:593\n68#19,8:594\n77#19:634\n81#20,6:602\n88#20,6:617\n96#20:633\n402#21,9:608\n411#21:623\n412#21,2:631\n*S KotlinDebug\n*F\n+ 1 PremiumProfileImage.kt\ncom/darkdeveloper/kawaiianimes/ui/components/common/PremiumProfileImageKt\n*L\n75#1:364,6\n101#1:378,3\n101#1:382,3\n103#1:385,6\n161#1:392,3\n161#1:399,3\n168#1:402,6\n169#1:408,6\n170#1:414,6\n224#1:420,6\n225#1:426,6\n226#1:432,6\n230#1:438,6\n231#1:444,6\n232#1:450,6\n233#1:456,6\n333#1:571,3\n333#1:575,3\n343#1:578,6\n345#1:584,6\n133#1:624,6\n76#1:370\n107#1:391\n332#1:563\n138#1:630\n80#1:371\n325#1:562\n114#1:592\n101#1:373\n101#1:374,4\n101#1:381\n162#1:395\n162#1:396,3\n245#1:685,2\n245#1:705\n287#1:462\n318#1:551\n287#1:463,3\n312#1:520\n312#1:523\n317#1:538\n317#1:541\n317#1:543,3\n318#1:547\n318#1:550\n318#1:552,3\n296#1:466\n296#1:467,14\n299#1:481\n299#1:482,9\n300#1:491,7\n299#1:498,4\n305#1:502\n305#1:503,14\n312#1:524,3\n313#1:527\n313#1:528,9\n313#1:555,4\n312#1:559,3\n171#1:635\n171#1:636,9\n172#1:645,8\n172#1:653,9\n173#1:662\n173#1:663,14\n172#1:677,4\n171#1:681,4\n260#1:690\n260#1:691,14\n310#1:517\n311#1:518\n253#1:687\n254#1:688\n255#1:689\n312#1:519\n312#1:522\n317#1:537\n317#1:540\n312#1:521\n317#1:539\n318#1:548\n317#1:542\n318#1:546\n318#1:549\n333#1:564\n333#1:565,6\n333#1:574\n102#1:590\n332#1:591\n123#1:593\n123#1:594,8\n123#1:634\n123#1:602,6\n123#1:617,6\n123#1:633\n123#1:608,9\n123#1:623\n123#1:631,2\n*E\n"})
public final class PremiumProfileImageKt {
    private static final float FRAMED_AVATAR_FRACTION = 0.55f;

    private static final Unit AccountProfileAvatar_TN_CM5M$lambda$1(String $imageUrl, boolean $isPremium, float $avatarSize, ProfileAppearance $appearance, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        m1031AccountProfileAvatarTN_CM5M($imageUrl, $isPremium, $avatarSize, $appearance, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit PremiumProfileImage_osbwsH8$lambda$4(String $imageUrl, boolean $isPremium, float $size, Modifier $modifier, ProfileAppearance $appearance, boolean $christmasFrame, int $$changed, int $$default, Composer $composer, int $force) {
        m1032PremiumProfileImageosbwsH8($imageUrl, $isPremium, $size, $modifier, $appearance, $christmasFrame, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit RemoteFrameMotion$lambda$1(LocalProfileFrame $frame, State $clock, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        RemoteFrameMotion($frame, $clock, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit RemoteFrameMotion$lambda$5(LocalProfileFrame $frame, State $clock, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        RemoteFrameMotion($frame, $clock, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit IllustratedFrameArt$lambda$7(String $frame, boolean $animated, Modifier $modifier, State $sharedClock, int $$changed, int $$default, Composer $composer, int $force) {
        IllustratedFrameArt($frame, $animated, $modifier, $sharedClock, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:51:0x0103  */
    /* JADX WARN: Code duplicated, block: B:54:0x0111  */
    /* JADX WARN: Code duplicated, block: B:61:0x013f  */
    /* JADX WARN: Code duplicated, block: B:65:0x014e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:71:0x016f  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:86:0x020e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0220  */
    /* JADX WARN: Code duplicated, block: B:92:0x0236 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1531925310, startOffset = 3115, endOffset = 3808)
    @Composable
    /* JADX INFO: renamed from: AccountProfileAvatar-TN_CM5M, reason: not valid java name */
    public static final void m1031AccountProfileAvatarTN_CM5M(String imageUrl, boolean isPremium, float avatarSize, ProfileAppearance appearance, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z2;
        boolean z3;
        boolean invalid$iv;
        Object obj;
        ProfileAppearance visibleAppearance;
        CompositionLocal this_$iv;
        boolean z4;
        boolean christmasFrame;
        float fM1034premiumFrameSizeD5KLDUw;
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        Composer $composer2 = $composer.startRestartGroup(-1531925310);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(imageUrl) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isPremium) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(avatarSize) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(appearance) : $composer2.changedInstance(appearance) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 16384 : 8192;
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1531925310, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.AccountProfileAvatar (PremiumProfileImage.kt:73)");
                }
                if (($dirty & 7168) != 2048 || (($dirty & 4096) != 0 && $composer2.changed(appearance))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z2 | z3;
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = appearance.forMembership(isPremium);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                visibleAppearance = (ProfileAppearance) obj;
                this_$iv = SeasonalBrandingKt.getLocalChristmasSeason();
                if (((Boolean) $composer2.consume(this_$iv)).booleanValue() || !Intrinsics.areEqual(visibleAppearance.getAvatarFrameId(), "none")) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                christmasFrame = z4;
                if (christmasFrame) {
                    fM1034premiumFrameSizeD5KLDUw = Dp.constructor-impl((avatarSize / FRAMED_AVATAR_FRACTION) + 0.0f);
                } else {
                    fM1034premiumFrameSizeD5KLDUw = m1034premiumFrameSizeD5KLDUw(avatarSize, visibleAppearance);
                }
                m1032PremiumProfileImageosbwsH8(imageUrl, isPremium, fM1034premiumFrameSizeD5KLDUw, modifier, visibleAppearance, christmasFrame, $composer2, (14 & $dirty) | (112 & $dirty) | (7168 & ($dirty >> 3)) | (ProfileAppearance.$stable << 12), 0);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return AccountProfileAvatar_TN_CM5M$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 16) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1531925310, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.AccountProfileAvatar (PremiumProfileImage.kt:73)");
            }
            if (($dirty & 7168) != 2048) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (($dirty & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            invalid$iv = z2 | z3;
            Object it$iv2 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv2 = appearance.forMembership(isPremium);
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                Object value$iv3 = appearance.forMembership(isPremium);
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            }
            visibleAppearance = (ProfileAppearance) obj;
            this_$iv = SeasonalBrandingKt.getLocalChristmasSeason();
            if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                z4 = false;
            } else {
                z4 = false;
            }
            christmasFrame = z4;
            if (christmasFrame) {
                fM1034premiumFrameSizeD5KLDUw = Dp.constructor-impl((avatarSize / FRAMED_AVATAR_FRACTION) + 0.0f);
            } else {
                fM1034premiumFrameSizeD5KLDUw = m1034premiumFrameSizeD5KLDUw(avatarSize, visibleAppearance);
            }
            m1032PremiumProfileImageosbwsH8(imageUrl, isPremium, fM1034premiumFrameSizeD5KLDUw, modifier, visibleAppearance, christmasFrame, $composer2, (14 & $dirty) | (112 & $dirty) | (7168 & ($dirty >> 3)) | (ProfileAppearance.$stable << 12), 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return AccountProfileAvatar_TN_CM5M$lambda$1(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0219  */
    /* JADX WARN: Code duplicated, block: B:107:0x022a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0231  */
    /* JADX WARN: Code duplicated, block: B:112:0x026b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0276  */
    /* JADX WARN: Code duplicated, block: B:118:0x02db  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:123:0x033e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0380  */
    /* JADX WARN: Code duplicated, block: B:133:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:137:0x041c  */
    /* JADX WARN: Code duplicated, block: B:140:0x042e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0446 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:52:0x0103  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:58:0x011d  */
    /* JADX WARN: Code duplicated, block: B:61:0x012a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0138  */
    /* JADX WARN: Code duplicated, block: B:65:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0159  */
    /* JADX WARN: Code duplicated, block: B:73:0x0178  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01db  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fd  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -751519588, startOffset = 3916, endOffset = 7585)
    @Composable
    /* JADX INFO: renamed from: PremiumProfileImage-osbwsH8, reason: not valid java name */
    public static final void m1032PremiumProfileImageosbwsH8(String imageUrl, boolean isPremium, float size, Modifier modifier, ProfileAppearance appearance, boolean christmasFrame, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        String it;
        boolean z2;
        String str;
        String frame;
        boolean z3;
        boolean framed;
        boolean z4;
        LocalProfileFrame localProfileFrame;
        boolean z5;
        Scope scope$iv;
        boolean invalid$iv$iv;
        Object obj;
        RemoteProfileFrames frames;
        RemoteProfileFrames remoteProfileFrames;
        String str2;
        boolean invalid$iv;
        Object obj2;
        int i6;
        boolean zChangedInstance;
        Composer $composer2 = $composer.startRestartGroup(-751519588);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(imageUrl) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isPremium) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(size) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 2048 : 1024;
            }
            if (($changed & 24576) == 0) {
                int i7 = $dirty;
                if ((i & 16) != 0) {
                    i6 = 8192;
                } else {
                    if (($changed & 32768) == 0) {
                        zChangedInstance = $composer2.changed(appearance);
                    } else {
                        zChangedInstance = $composer2.changedInstance(appearance);
                    }
                    if (zChangedInstance) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                }
                $dirty = i7 | i6;
            }
            if ((i & 32) != 0) {
                if (($changed & 196608) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(christmasFrame)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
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
                        if ((i & 8) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 16) != 0) {
                            appearance = new ProfileAppearance((String) null, (String) null, (List) null, (String) null, false, 31);
                            $dirty &= -57345;
                        }
                        if ((i & 32) != 0) {
                            christmasFrame = false;
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                        if ((i & 16) != 0) {
                            $dirty &= -57345;
                        }
                    }
                    $composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-751519588, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImage (PremiumProfileImage.kt:95)");
                    }
                    it = appearance.getAvatarFrameId();
                    ProfileAppearance.Companion companion = ProfileAppearance.INSTANCE;
                    if (!ProfileAppearance.Companion.getFRAME_IDS().contains(it) || RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(it)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        str = it;
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        str = "gold";
                    }
                    frame = str;
                    if (christmasFrame) {
                        z3 = true;
                    } else {
                        if (!Intrinsics.areEqual(frame, "none")) {
                            if (!isPremium) {
                                ProfileAppearance.Companion companion2 = ProfileAppearance.INSTANCE;
                                if (ProfileAppearance.Companion.getFREE_FRAME_IDS().contains(frame)) {
                                }
                            }
                            z3 = true;
                        }
                        z3 = false;
                    }
                    framed = z3;
                    if (z3 || !RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(frame)) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    boolean remote = z4;
                    if (z4) {
                        $composer2.startReplaceGroup(1145220001);
                        $composer2.endReplaceGroup();
                        localProfileFrame = null;
                    } else {
                        $composer2.startReplaceGroup(1145017882);
                        scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                        invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                        Object it$iv$iv = $composer2.rememberedValue();
                        if (!invalid$iv$iv || it$iv$iv == Composer.Companion.getEmpty()) {
                            Object value$iv$iv = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                            $composer2.updateRememberedValue(value$iv$iv);
                            obj = value$iv$iv;
                        } else {
                            obj = it$iv$iv;
                        }
                        frames = (RemoteProfileFrames) obj;
                        State cached$delegate = SnapshotStateKt.collectAsState(frames.getCached$KawaiiAnimesKMP_composeApp(), (CoroutineContext) null, (SnapshotMutationPolicy) null, $composer2, 0, 3);
                        remoteProfileFrames = frames;
                        str2 = frame;
                        invalid$iv = $composer2.changedInstance(frames) | $composer2.changed(frame);
                        Object it$iv = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv = (Function2) new PremiumProfileImageKt$PremiumProfileImage$downloaded$1$1(frames, frame, null);
                            remoteProfileFrames = remoteProfileFrames;
                            str2 = str2;
                            $composer2.updateRememberedValue(value$iv);
                            obj2 = value$iv;
                        } else {
                            obj2 = it$iv;
                        }
                        EffectsKt.LaunchedEffect(remoteProfileFrames, str2, (Function2) obj2, $composer2, RemoteProfileFrames.$stable);
                        LocalProfileFrame localProfileFrame2 = PremiumProfileImage_osbwsH8$lambda$1(cached$delegate).get(frame);
                        $composer2.endReplaceGroup();
                        localProfileFrame = localProfileFrame2;
                    }
                    LocalProfileFrame downloaded = localProfileFrame;
                    Painter placeholder = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getProfile_avatar_placeholder(Res.drawable.INSTANCE), $composer2, 0);
                    CompositionLocal this_$iv = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                    PlatformContext context = (PlatformContext) $composer2.consume(this_$iv);
                    if (framed || christmasFrame || !isPremium) {
                        $composer2.startReplaceGroup(1145456310);
                        $composer2.endReplaceGroup();
                        z5 = false;
                    } else {
                        ProfileAppearance.Companion companion3 = ProfileAppearance.INSTANCE;
                        if (ProfileAppearance.Companion.getFREE_FRAME_IDS().contains(frame)) {
                            $composer2.startReplaceGroup(1145456310);
                            $composer2.endReplaceGroup();
                            z5 = false;
                        } else {
                            $composer2.startReplaceGroup(-655786497);
                            boolean zAppearanceMotionEnabled = appearanceMotionEnabled(appearance, $composer2, ProfileAppearance.$stable | (14 & ($dirty >> 12)));
                            $composer2.endReplaceGroup();
                            z5 = zAppearanceMotionEnabled;
                        }
                    }
                    boolean motion = z5;
                    boolean z6 = christmasFrame;
                    ProfileAppearance profileAppearance = appearance;
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.size-3ABfNKs(modifier, size), Alignment.Companion.getCenter(), false, ComposableLambdaKt.rememberComposableLambda(938936050, true, (v12, v13, v14) -> {
                        return PremiumProfileImage_osbwsH8$lambda$3(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, v12, v13, v14);
                    }, $composer2, 54), $composer2, 3120, 4);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier2 = modifier;
                    ProfileAppearance profileAppearance2 = appearance;
                    boolean z7 = christmasFrame;
                    scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                        return PremiumProfileImage_osbwsH8$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                    });
                }
            }
            i4 = $dirty;
            i5 = 196608;
            $dirty = i4 | i5;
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
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        appearance = new ProfileAppearance((String) null, (String) null, (List) null, (String) null, false, 31);
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        christmasFrame = false;
                    }
                } else {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        appearance = new ProfileAppearance((String) null, (String) null, (List) null, (String) null, false, 31);
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        christmasFrame = false;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-751519588, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImage (PremiumProfileImage.kt:95)");
                }
                it = appearance.getAvatarFrameId();
                ProfileAppearance.Companion companion4 = ProfileAppearance.INSTANCE;
                if (ProfileAppearance.Companion.getFRAME_IDS().contains(it)) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (z2) {
                    str = it;
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "gold";
                }
                frame = str;
                if (christmasFrame) {
                    z3 = true;
                } else {
                    if (!Intrinsics.areEqual(frame, "none")) {
                        if (!isPremium) {
                            ProfileAppearance.Companion companion5 = ProfileAppearance.INSTANCE;
                            if (ProfileAppearance.Companion.getFREE_FRAME_IDS().contains(frame)) {
                            }
                        }
                        z3 = true;
                    }
                    z3 = false;
                }
                framed = z3;
                if (z3) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                boolean remote2 = z4;
                if (z4) {
                    $composer2.startReplaceGroup(1145220001);
                    $composer2.endReplaceGroup();
                    localProfileFrame = null;
                } else {
                    $composer2.startReplaceGroup(1145017882);
                    scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                    invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                    Object it$iv$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv$iv) {
                        Object value$iv$iv2 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                        $composer2.updateRememberedValue(value$iv$iv2);
                        obj = value$iv$iv2;
                    } else {
                        Object value$iv$iv3 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                        $composer2.updateRememberedValue(value$iv$iv3);
                        obj = value$iv$iv3;
                    }
                    frames = (RemoteProfileFrames) obj;
                    State cached$delegate2 = SnapshotStateKt.collectAsState(frames.getCached$KawaiiAnimesKMP_composeApp(), (CoroutineContext) null, (SnapshotMutationPolicy) null, $composer2, 0, 3);
                    remoteProfileFrames = frames;
                    str2 = frame;
                    invalid$iv = $composer2.changedInstance(frames) | $composer2.changed(frame);
                    Object it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv2 = (Function2) new PremiumProfileImageKt$PremiumProfileImage$downloaded$1$1(frames, frame, null);
                        remoteProfileFrames = remoteProfileFrames;
                        str2 = str2;
                        $composer2.updateRememberedValue(value$iv2);
                        obj2 = value$iv2;
                    } else {
                        Object value$iv3 = (Function2) new PremiumProfileImageKt$PremiumProfileImage$downloaded$1$1(frames, frame, null);
                        remoteProfileFrames = remoteProfileFrames;
                        str2 = str2;
                        $composer2.updateRememberedValue(value$iv3);
                        obj2 = value$iv3;
                    }
                    EffectsKt.LaunchedEffect(remoteProfileFrames, str2, (Function2) obj2, $composer2, RemoteProfileFrames.$stable);
                    LocalProfileFrame localProfileFrame3 = PremiumProfileImage_osbwsH8$lambda$1(cached$delegate2).get(frame);
                    $composer2.endReplaceGroup();
                    localProfileFrame = localProfileFrame3;
                }
                LocalProfileFrame downloaded2 = localProfileFrame;
                Painter placeholder2 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getProfile_avatar_placeholder(Res.drawable.INSTANCE), $composer2, 0);
                CompositionLocal this_$iv2 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                PlatformContext context2 = (PlatformContext) $composer2.consume(this_$iv2);
                if (framed) {
                    $composer2.startReplaceGroup(1145456310);
                    $composer2.endReplaceGroup();
                    z5 = false;
                } else {
                    $composer2.startReplaceGroup(1145456310);
                    $composer2.endReplaceGroup();
                    z5 = false;
                }
                boolean motion2 = z5;
                boolean z8 = christmasFrame;
                ProfileAppearance profileAppearance3 = appearance;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.size-3ABfNKs(modifier, size), Alignment.Companion.getCenter(), false, ComposableLambdaKt.rememberComposableLambda(938936050, true, (v12, v13, v14) -> {
                    return PremiumProfileImage_osbwsH8$lambda$3(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, v12, v13, v14);
                }, $composer2, 54), $composer2, 3120, 4);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                ProfileAppearance profileAppearance4 = appearance;
                boolean z9 = christmasFrame;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return PremiumProfileImage_osbwsH8$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if (($changed & 24576) == 0) {
            int i8 = $dirty;
            if ((i & 16) != 0) {
                i6 = 8192;
            } else {
                if (($changed & 32768) == 0) {
                    zChangedInstance = $composer2.changed(appearance);
                } else {
                    zChangedInstance = $composer2.changedInstance(appearance);
                }
                if (zChangedInstance) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
            }
            $dirty = i8 | i6;
        }
        if ((i & 32) != 0) {
            if (($changed & 196608) == 0) {
                i4 = $dirty;
                if ($composer2.changed(christmasFrame)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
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
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        appearance = new ProfileAppearance((String) null, (String) null, (List) null, (String) null, false, 31);
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        christmasFrame = false;
                    }
                } else {
                    if ((i & 8) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 16) != 0) {
                        appearance = new ProfileAppearance((String) null, (String) null, (List) null, (String) null, false, 31);
                        $dirty &= -57345;
                    }
                    if ((i & 32) != 0) {
                        christmasFrame = false;
                    }
                }
                $composer2.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-751519588, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImage (PremiumProfileImage.kt:95)");
                }
                it = appearance.getAvatarFrameId();
                ProfileAppearance.Companion companion6 = ProfileAppearance.INSTANCE;
                if (ProfileAppearance.Companion.getFRAME_IDS().contains(it)) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (z2) {
                    str = it;
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "gold";
                }
                frame = str;
                if (christmasFrame) {
                    z3 = true;
                } else {
                    if (!Intrinsics.areEqual(frame, "none")) {
                        if (!isPremium) {
                            ProfileAppearance.Companion companion7 = ProfileAppearance.INSTANCE;
                            if (ProfileAppearance.Companion.getFREE_FRAME_IDS().contains(frame)) {
                            }
                        }
                        z3 = true;
                    }
                    z3 = false;
                }
                framed = z3;
                if (z3) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                boolean remote3 = z4;
                if (z4) {
                    $composer2.startReplaceGroup(1145220001);
                    $composer2.endReplaceGroup();
                    localProfileFrame = null;
                } else {
                    $composer2.startReplaceGroup(1145017882);
                    scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                    invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                    Object it$iv$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv$iv) {
                        Object value$iv$iv4 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                        $composer2.updateRememberedValue(value$iv$iv4);
                        obj = value$iv$iv4;
                    } else {
                        Object value$iv$iv5 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                        $composer2.updateRememberedValue(value$iv$iv5);
                        obj = value$iv$iv5;
                    }
                    frames = (RemoteProfileFrames) obj;
                    State cached$delegate3 = SnapshotStateKt.collectAsState(frames.getCached$KawaiiAnimesKMP_composeApp(), (CoroutineContext) null, (SnapshotMutationPolicy) null, $composer2, 0, 3);
                    remoteProfileFrames = frames;
                    str2 = frame;
                    invalid$iv = $composer2.changedInstance(frames) | $composer2.changed(frame);
                    Object it$iv3 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                        Object value$iv4 = (Function2) new PremiumProfileImageKt$PremiumProfileImage$downloaded$1$1(frames, frame, null);
                        remoteProfileFrames = remoteProfileFrames;
                        str2 = str2;
                        $composer2.updateRememberedValue(value$iv4);
                        obj2 = value$iv4;
                    } else {
                        Object value$iv5 = (Function2) new PremiumProfileImageKt$PremiumProfileImage$downloaded$1$1(frames, frame, null);
                        remoteProfileFrames = remoteProfileFrames;
                        str2 = str2;
                        $composer2.updateRememberedValue(value$iv5);
                        obj2 = value$iv5;
                    }
                    EffectsKt.LaunchedEffect(remoteProfileFrames, str2, (Function2) obj2, $composer2, RemoteProfileFrames.$stable);
                    LocalProfileFrame localProfileFrame4 = PremiumProfileImage_osbwsH8$lambda$1(cached$delegate3).get(frame);
                    $composer2.endReplaceGroup();
                    localProfileFrame = localProfileFrame4;
                }
                LocalProfileFrame downloaded3 = localProfileFrame;
                Painter placeholder3 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getProfile_avatar_placeholder(Res.drawable.INSTANCE), $composer2, 0);
                CompositionLocal this_$iv3 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
                PlatformContext context3 = (PlatformContext) $composer2.consume(this_$iv3);
                if (framed) {
                    $composer2.startReplaceGroup(1145456310);
                    $composer2.endReplaceGroup();
                    z5 = false;
                } else {
                    $composer2.startReplaceGroup(1145456310);
                    $composer2.endReplaceGroup();
                    z5 = false;
                }
                boolean motion3 = z5;
                boolean z10 = christmasFrame;
                ProfileAppearance profileAppearance5 = appearance;
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.size-3ABfNKs(modifier, size), Alignment.Companion.getCenter(), false, ComposableLambdaKt.rememberComposableLambda(938936050, true, (v12, v13, v14) -> {
                    return PremiumProfileImage_osbwsH8$lambda$3(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, v12, v13, v14);
                }, $composer2, 54), $composer2, 3120, 4);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier4 = modifier;
                ProfileAppearance profileAppearance6 = appearance;
                boolean z11 = christmasFrame;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return PremiumProfileImage_osbwsH8$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i4 = $dirty;
        i5 = 196608;
        $dirty = i4 | i5;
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
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    appearance = new ProfileAppearance((String) null, (String) null, (List) null, (String) null, false, 31);
                    $dirty &= -57345;
                }
                if ((i & 32) != 0) {
                    christmasFrame = false;
                }
            } else {
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 16) != 0) {
                    appearance = new ProfileAppearance((String) null, (String) null, (List) null, (String) null, false, 31);
                    $dirty &= -57345;
                }
                if ((i & 32) != 0) {
                    christmasFrame = false;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-751519588, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImage (PremiumProfileImage.kt:95)");
            }
            it = appearance.getAvatarFrameId();
            ProfileAppearance.Companion companion8 = ProfileAppearance.INSTANCE;
            if (ProfileAppearance.Companion.getFRAME_IDS().contains(it)) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (z2) {
                str = it;
            } else {
                str = null;
            }
            if (str == null) {
                str = "gold";
            }
            frame = str;
            if (christmasFrame) {
                z3 = true;
            } else {
                if (!Intrinsics.areEqual(frame, "none")) {
                    if (!isPremium) {
                        ProfileAppearance.Companion companion9 = ProfileAppearance.INSTANCE;
                        if (ProfileAppearance.Companion.getFREE_FRAME_IDS().contains(frame)) {
                        }
                    }
                    z3 = true;
                }
                z3 = false;
            }
            framed = z3;
            if (z3) {
                z4 = false;
            } else {
                z4 = false;
            }
            boolean remote4 = z4;
            if (z4) {
                $composer2.startReplaceGroup(1145220001);
                $composer2.endReplaceGroup();
                localProfileFrame = null;
            } else {
                $composer2.startReplaceGroup(1145017882);
                scope$iv = KoinApplicationKt.currentKoinScope($composer2, 0);
                invalid$iv$iv = $composer2.changed((Object) null) | $composer2.changed(scope$iv);
                Object it$iv$iv4 = $composer2.rememberedValue();
                if (!invalid$iv$iv) {
                    Object value$iv$iv6 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv6);
                    obj = value$iv$iv6;
                } else {
                    Object value$iv$iv7 = Scope.get$default(scope$iv, Reflection.getOrCreateKotlinClass(RemoteProfileFrames.class), (Qualifier) null, (Function0) null, 4, (Object) null);
                    $composer2.updateRememberedValue(value$iv$iv7);
                    obj = value$iv$iv7;
                }
                frames = (RemoteProfileFrames) obj;
                State cached$delegate4 = SnapshotStateKt.collectAsState(frames.getCached$KawaiiAnimesKMP_composeApp(), (CoroutineContext) null, (SnapshotMutationPolicy) null, $composer2, 0, 3);
                remoteProfileFrames = frames;
                str2 = frame;
                invalid$iv = $composer2.changedInstance(frames) | $composer2.changed(frame);
                Object it$iv4 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv6 = (Function2) new PremiumProfileImageKt$PremiumProfileImage$downloaded$1$1(frames, frame, null);
                    remoteProfileFrames = remoteProfileFrames;
                    str2 = str2;
                    $composer2.updateRememberedValue(value$iv6);
                    obj2 = value$iv6;
                } else {
                    Object value$iv7 = (Function2) new PremiumProfileImageKt$PremiumProfileImage$downloaded$1$1(frames, frame, null);
                    remoteProfileFrames = remoteProfileFrames;
                    str2 = str2;
                    $composer2.updateRememberedValue(value$iv7);
                    obj2 = value$iv7;
                }
                EffectsKt.LaunchedEffect(remoteProfileFrames, str2, (Function2) obj2, $composer2, RemoteProfileFrames.$stable);
                LocalProfileFrame localProfileFrame5 = PremiumProfileImage_osbwsH8$lambda$1(cached$delegate4).get(frame);
                $composer2.endReplaceGroup();
                localProfileFrame = localProfileFrame5;
            }
            LocalProfileFrame downloaded4 = localProfileFrame;
            Painter placeholder4 = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getProfile_avatar_placeholder(Res.drawable.INSTANCE), $composer2, 0);
            CompositionLocal this_$iv4 = LocalPlatformContext_nonAndroidKt.getLocalPlatformContext();
            PlatformContext context4 = (PlatformContext) $composer2.consume(this_$iv4);
            if (framed) {
                $composer2.startReplaceGroup(1145456310);
                $composer2.endReplaceGroup();
                z5 = false;
            } else {
                $composer2.startReplaceGroup(1145456310);
                $composer2.endReplaceGroup();
                z5 = false;
            }
            boolean motion4 = z5;
            boolean z12 = christmasFrame;
            ProfileAppearance profileAppearance7 = appearance;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.size-3ABfNKs(modifier, size), Alignment.Companion.getCenter(), false, ComposableLambdaKt.rememberComposableLambda(938936050, true, (v12, v13, v14) -> {
                return PremiumProfileImage_osbwsH8$lambda$3(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, v12, v13, v14);
            }, $composer2, 54), $composer2, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            ProfileAppearance profileAppearance8 = appearance;
            boolean z13 = christmasFrame;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return PremiumProfileImage_osbwsH8$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Map<String, LocalProfileFrame> PremiumProfileImage_osbwsH8$lambda$1(State<? extends Map<String, LocalProfileFrame>> state) {
        return (Map) state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 938936050, startOffset = 5028, endOffset = 7583)
    @Composable
    private static final Unit PremiumProfileImage_osbwsH8$lambda$3(float $size, boolean $framed, boolean $motion, boolean $remote, LocalProfileFrame $downloaded, String $frame, PlatformContext $context, String $imageUrl, Painter $placeholder, boolean $christmasFrame, boolean $isPremium, ProfileAppearance $appearance, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        int iFrameMotionDuration;
        Object obj;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(938936050, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.PremiumProfileImage.<anonymous> (PremiumProfileImage.kt:112)");
            }
            float side = ComparisonsKt.minOf(Dp.box-impl($size), Dp.box-impl($this$BoxWithConstraints.getMaxWidth-D9Ej5fM()), Dp.box-impl($this$BoxWithConstraints.getMaxHeight-D9Ej5fM())).unbox-impl();
            float avatarSize = $framed ? Dp.constructor-impl((side * FRAMED_AVATAR_FRACTION) + 0.0f) : side;
            boolean z = $motion && !($remote && $downloaded == null);
            if ($remote) {
                iFrameMotionDuration = 6000;
            } else {
                iFrameMotionDuration = Intrinsics.areEqual($frame, "gold") ? 12000 : FrameArtworkPartsKt.frameMotionDuration($frame);
            }
            State<Float> stateRememberAppearancePhase = rememberAppearancePhase(z, iFrameMotionDuration, $composer, 0);
            Modifier modifier$iv = TestTagKt.testTag(SizeKt.size-3ABfNKs(Modifier.Companion, side), "profile-frame-surface");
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
            if (!$framed || (!Intrinsics.areEqual($frame, "gold") && (!$remote || $downloaded != null))) {
                $composer.startReplaceGroup(1032261482);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1490723322);
                LegacyGoldFrameKt.LegacyGoldFrame(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), stateRememberAppearancePhase, $composer, 6);
                $composer.endReplaceGroup();
            }
            SingletonAsyncImageKt.AsyncImage-x1rPTaM(ImageRequests_nonAndroidKt.crossfade(new ImageRequest.Builder($context).data($imageUrl), 300).build(), "Avatar", TestTagKt.testTag(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, avatarSize), RoundedCornerShapeKt.getCircleShape()), "profile-avatar-photo"), $placeholder, $placeholder, (Painter) null, (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer, 48 | (Painter.$stable << 9) | (Painter.$stable << 12), 6, 31712);
            if (!$christmasFrame) {
                if ($downloaded == null) {
                    if (!$framed || Intrinsics.areEqual($frame, "gold") || $remote) {
                        $composer.startReplaceGroup(1033995498);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(1033825401);
                        IllustratedFrameArt($frame, $motion, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), stateRememberAppearancePhase, $composer, 384, 0);
                        FrameThemeEffectsKt.FrameThemeEffects($frame, $motion, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), stateRememberAppearancePhase, $composer, 384, 0);
                        $composer.endReplaceGroup();
                    }
                } else {
                    $composer.startReplaceGroup(1033514750);
                    SingletonAsyncImageKt.AsyncImage-10Xjiaw($downloaded.getFile().toString(), (String) null, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, 0, false, $composer, 432, 0, 2040);
                    if ($motion) {
                        $composer.startReplaceGroup(-1490675468);
                        RemoteFrameMotion($downloaded, stateRememberAppearancePhase, SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), $composer, 384 | LocalProfileFrame.$stable);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(1033758410);
                        $composer.endReplaceGroup();
                    }
                    $composer.endReplaceGroup();
                }
            } else {
                $composer.startReplaceGroup(1032722297);
                Painter artwork = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getProfile_frame_christmas(Res.drawable.INSTANCE), $composer, 0);
                Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), "christmas-profile-frame");
                boolean invalid$iv = $composer.changedInstance(artwork);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (v1) -> {
                        return PremiumProfileImage_osbwsH8$lambda$3$0$0$0(r0, v1);
                    };
                    modifierTestTag = modifierTestTag;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                CanvasKt.Canvas(modifierTestTag, (Function1) obj, $composer, 6);
                if (!$isPremium || !$appearance.getAnimationsEnabled()) {
                    $composer.startReplaceGroup(1033462794);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(1033063018);
                    CompositionLocal this_$iv = ChristmasEffectsKt.getLocalChristmasEffects();
                    ChristmasEffects effects = (ChristmasEffects) $composer.consume(this_$iv);
                    ChristmasSnowKt.ChristmasSnowLayer(ChristmasSnowStyle.Profile, TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), "christmas-profile-frame-snow"), effects.getDecorations(), effects.getAnimatedSnow(), $composer, 54, 0);
                    $composer.endReplaceGroup();
                }
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit PremiumProfileImage_osbwsH8$lambda$3$0$0$0(Painter $artwork, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        long artworkSize = $this$Canvas.getSize-NH-jbRc();
        Painter.draw-x_KDEd0$default($artwork, $this$Canvas, artworkSize, 0.0f, (ColorFilter) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1154789386, startOffset = 7607, endOffset = 8404)
    @Composable
    private static final void RemoteFrameMotion(LocalProfileFrame frame, State<Float> state, Modifier modifier, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Composer $composer2 = $composer.startRestartGroup(-1154789386);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(frame) : $composer2.changedInstance(frame) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(state) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(modifier) ? 256 : 128;
        }
        if ($composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1154789386, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.RemoteFrameMotion (PremiumProfileImage.kt:159)");
            }
            boolean invalid$iv = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changed(frame));
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Iterable $this$map$iv = frame.getEffects();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    RemoteFrameEffect it = (RemoteFrameEffect) item$iv$iv;
                    destination$iv$iv.add(new NativeFrameEffect(it.getKind(), it.getX() * 256.0f, it.getY() * 256.0f, ColorKt.Color(it.getArgb()), it.getRadius() * 256.0f, (it.getAngle() * 180.0f) / 3.1415927f, it.getPhase(), (byte) 0));
                }
                Object value$iv = (List) destination$iv$iv;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            List effects = (List) obj;
            if (effects.isEmpty()) {
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                        return RemoteFrameMotion$lambda$1(r1, r2, r3, r4, v4, v5);
                    });
                    return;
                }
                return;
            }
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Path Path = Path_nonAndroidKt.Path();
                Path.addOval$default(Path, new Rect(56.6f, 56.6f, 199.4f, 199.4f), (Path.Direction) null, 2, (Object) null);
                $composer2.updateRememberedValue(Path);
                obj2 = Path;
            } else {
                obj2 = objRememberedValue;
            }
            Path aperture = (Path) obj2;
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = Path_nonAndroidKt.Path();
                $composer2.updateRememberedValue(value$iv2);
                obj3 = value$iv2;
            } else {
                obj3 = it$iv2;
            }
            Path path = (Path) obj3;
            Modifier modifierTestTag = TestTagKt.testTag(modifier, "remote-profile-frame-motion");
            boolean invalid$iv2 = $composer2.changedInstance(aperture) | $composer2.changedInstance(effects) | (($dirty & 112) == 32) | $composer2.changedInstance(path);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (v4) -> {
                    return RemoteFrameMotion$lambda$4$0(r0, r1, r2, r3, v4);
                };
                modifierTestTag = modifierTestTag;
                $composer2.updateRememberedValue(value$iv3);
                obj4 = value$iv3;
            } else {
                obj4 = it$iv3;
            }
            CanvasKt.Canvas(modifierTestTag, (Function1) obj4, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope((v4, v5) -> {
                return RemoteFrameMotion$lambda$5(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final Unit RemoteFrameMotion$lambda$4$0(Path $aperture, List $effects, State $clock, Path $path, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        float scale$iv = Size.getMinDimension-impl($this$Canvas.getSize-NH-jbRc()) / 256.0f;
        long pivot$iv = Offset.Companion.getZero-F1C5BW0();
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$Canvas.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            $this$withTransform_u24lambda_u240$iv$iv.getTransform().scale-0AR0LA0(scale$iv, scale$iv, pivot$iv);
            int clipOp$iv = ClipOp.Companion.getIntersect-rtfAjoo();
            DrawContext $this$withTransform_u24lambda_u240$iv$iv2 = $this$Canvas.getDrawContext();
            long previousSize$iv$iv2 = $this$withTransform_u24lambda_u240$iv$iv2.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u240$iv$iv2.getCanvas().save();
            try {
                $this$withTransform_u24lambda_u240$iv$iv2.getTransform().clipRect-N_I0leg(0.0f, 0.0f, 256.0f, 256.0f, clipOp$iv);
                int clipOp$iv2 = ClipOp.Companion.getDifference-rtfAjoo();
                $this$withTransform_u24lambda_u240$iv$iv = $this$Canvas.getDrawContext();
                previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
                try {
                    $this$withTransform_u24lambda_u240$iv$iv.getTransform().clipPath-mtrdD-E($aperture, clipOp$iv2);
                    NewPremiumFrameMotionKt.drawNewPremiumEffects($this$Canvas, $effects, ((Number) $clock.getValue()).floatValue(), $path);
                    $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                    $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                    $this$withTransform_u24lambda_u240$iv$iv2.getCanvas().restore();
                    $this$withTransform_u24lambda_u240$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv2);
                    return Unit.INSTANCE;
                } finally {
                    $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                    $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                }
            } catch (Throwable th) {
                $this$withTransform_u24lambda_u240$iv$iv2.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv2);
                throw th;
            }
        } catch (Throwable th2) {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            throw th2;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final DrawableResource illustratedFrameResource(String frame) {
        switch (frame.hashCode()) {
            case -2130486888:
                if (frame.equals("basic_sakura")) {
                    return Drawable0_commonMainKt.getProfile_frame_basic_sakura(Res.drawable.INSTANCE);
                }
                break;
            case -2061876541:
                if (frame.equals("attack_on_titan")) {
                    return Drawable0_commonMainKt.getProfile_frame_attack_on_titan_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -1698843207:
                if (frame.equals("basic_air")) {
                    return Drawable0_commonMainKt.getProfile_frame_basic_air(Res.drawable.INSTANCE);
                }
                break;
            case -1673564821:
                if (frame.equals("archangel")) {
                    return Drawable0_commonMainKt.getProfile_frame_archangel_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -1669147477:
                if (frame.equals("dragon_ball")) {
                    return Drawable0_commonMainKt.getProfile_frame_dragon_ball_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -1386464949:
                if (frame.equals("bleach")) {
                    return Drawable0_commonMainKt.getProfile_frame_bleach_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -1378877151:
                if (frame.equals("kimetsu_no_yaiba")) {
                    return Drawable0_commonMainKt.getProfile_frame_kimetsu_no_yaiba_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -1323778541:
                if (frame.equals("dragon")) {
                    return Drawable0_commonMainKt.getProfile_frame_dragon_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -1124382809:
                if (frame.equals("basic_fire")) {
                    return Drawable0_commonMainKt.getProfile_frame_basic_fire(Res.drawable.INSTANCE);
                }
                break;
            case -1124208433:
                if (frame.equals("basic_leaf")) {
                    return Drawable0_commonMainKt.getProfile_frame_basic_bosque_en_flor(Res.drawable.INSTANCE);
                }
                break;
            case -1123883926:
                if (frame.equals("basic_wave")) {
                    return Drawable0_commonMainKt.getProfile_frame_basic_wave(Res.drawable.INSTANCE);
                }
                break;
            case -1114806978:
                if (frame.equals("solo_leveling")) {
                    return Drawable0_commonMainKt.getProfile_frame_solo_leveling_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -1052666831:
                if (frame.equals("naruto")) {
                    return Drawable0_commonMainKt.getProfile_frame_naruto_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -1014309610:
                if (frame.equals("tonikawa")) {
                    return Drawable0_commonMainKt.getProfile_frame_tonikawa_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -957461138:
                if (frame.equals("wistoria")) {
                    return Drawable0_commonMainKt.getProfile_frame_wistoria_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -909729689:
                if (frame.equals("sakura")) {
                    return Drawable0_commonMainKt.getProfile_frame_sakura_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -851887877:
                if (frame.equals("basic_electro")) {
                    return Drawable0_commonMainKt.getProfile_frame_basic_cristal_electrico(Res.drawable.INSTANCE);
                }
                break;
            case -848643380:
                if (frame.equals("sailor_moon")) {
                    return Drawable0_commonMainKt.getProfile_frame_sailor_moon_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -580880877:
                if (frame.equals("eminence_in_shadow")) {
                    return Drawable0_commonMainKt.getProfile_frame_eminence_in_shadow_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -497289991:
                if (frame.equals("basic_earth")) {
                    return Drawable0_commonMainKt.getProfile_frame_basic_earth(Res.drawable.INSTANCE);
                }
                break;
            case -490597947:
                if (frame.equals("basic_light")) {
                    return Drawable0_commonMainKt.getProfile_frame_basic_corona_solar(Res.drawable.INSTANCE);
                }
                break;
            case -487564039:
                if (frame.equals("basic_orbit")) {
                    return Drawable0_commonMainKt.getProfile_frame_basic_orbita_de_amatista(Res.drawable.INSTANCE);
                }
                break;
            case -483811056:
                if (frame.equals("basic_stars")) {
                    return Drawable0_commonMainKt.getProfile_frame_basic_zafiro_estelar(Res.drawable.INSTANCE);
                }
                break;
            case -360196675:
                if (frame.equals("mushoku_tensei")) {
                    return Drawable0_commonMainKt.getProfile_frame_mushoku_tensei_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case -307518704:
                if (frame.equals("shield_hero")) {
                    return Drawable0_commonMainKt.getProfile_frame_shield_hero_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case 3178541:
                if (frame.equals("gojo")) {
                    return Drawable0_commonMainKt.getProfile_frame_gojo_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case 109526728:
                if (frame.equals("slime")) {
                    return Drawable0_commonMainKt.getProfile_frame_slime_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case 1684745469:
                if (frame.equals("black_clover")) {
                    return Drawable0_commonMainKt.getProfile_frame_black_clover_illustrated(Res.drawable.INSTANCE);
                }
                break;
            case 1941616597:
                if (frame.equals("one_piece")) {
                    return Drawable0_commonMainKt.getProfile_frame_one_piece_illustrated(Res.drawable.INSTANCE);
                }
                break;
        }
        return Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
    }

    private static final Unit IllustratedFrameArt$lambda$6$0(boolean $animated, Painter $artwork, State $clock, Paint $layerPaint, List $parts, Brush $mask, Path $aperture, Paint $removalPaint, Paint $replacementPaint, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        if (!$animated) {
            Painter.draw-x_KDEd0$default($artwork, $this$Canvas, $this$Canvas.getSize-NH-jbRc(), 0.0f, (ColorFilter) null, 6, (Object) null);
            return Unit.INSTANCE;
        }
        float phase = ((Number) $clock.getValue()).floatValue();
        long frameSize = $this$Canvas.getSize-NH-jbRc();
        float factor = Size.getMinDimension-impl(frameSize) / 256.0f;
        $this$Canvas.getDrawContext().getCanvas().saveLayer(RectKt.Rect-tz77jQw(Offset.Companion.getZero-F1C5BW0(), frameSize), $layerPaint);
        Painter.draw-x_KDEd0$default($artwork, $this$Canvas, frameSize, 0.0f, (ColorFilter) null, 6, (Object) null);
        List $this$forEachIndexed$iv = $parts;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index = index$iv;
            index$iv++;
            if (index < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            FrameArtworkPart part = (FrameArtworkPart) item$iv;
            float local = (phase + (index * 0.19f)) % 1.0f;
            float wave = (float) Math.sin(((double) (local * 2.0f)) * 3.141592653589793d);
            if (part.getMoves()) {
                float f = Size.getMinDimension-impl(frameSize);
                Intrinsics.checkNotNullParameter($this$Canvas, "<this>");
                Intrinsics.checkNotNullParameter($artwork, "artwork");
                Intrinsics.checkNotNullParameter(part, "part");
                Intrinsics.checkNotNullParameter($mask, "mask");
                Intrinsics.checkNotNullParameter($aperture, "aperture");
                Intrinsics.checkNotNullParameter($removalPaint, "removalPaint");
                Intrinsics.checkNotNullParameter($replacementPaint, "replacementPaint");
                long j = Size.constructor-impl((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
                float f2 = f / 256.0f;
                Rect rect = new Rect(part.getBounds().getLeft() * f2, part.getBounds().getTop() * f2, part.getBounds().getRight() * f2, part.getBounds().getBottom() * f2);
                long j2 = Offset.times-tuRUvjQ(part.m994getPivotF1C5BW0(), f2);
                $this$Canvas.getDrawContext().getCanvas().saveLayer(rect, $removalPaint);
                m1033frameArtworkMaskn_YweuI($this$Canvas, rect, $mask, BlendMode.Companion.getSrcOver-0nO6VwU(), j);
                long j3 = Offset.Companion.getZero-F1C5BW0();
                DrawContext drawContext = $this$Canvas.getDrawContext();
                long j4 = drawContext.getSize-NH-jbRc();
                drawContext.getCanvas().save();
                try {
                    drawContext.getTransform().scale-0AR0LA0(f2, f2, j3);
                    DrawScope.drawPath-LG529CI$default($this$Canvas, $aperture, Color.Companion.getBlack-0d7_KjU(), 0.0f, (DrawStyle) null, (ColorFilter) null, BlendMode.Companion.getDstOut-0nO6VwU(), 28, (Object) null);
                    drawContext.getCanvas().restore();
                    drawContext.setSize-uvyYCjk(j4);
                    $this$Canvas.getDrawContext().getCanvas().restore();
                    $this$Canvas.getDrawContext().getCanvas().saveLayer(rect, $replacementPaint);
                    float angle = wave * part.getAngle();
                    DrawContext drawContext2 = $this$Canvas.getDrawContext();
                    long j5 = drawContext2.getSize-NH-jbRc();
                    drawContext2.getCanvas().save();
                    try {
                        drawContext2.getTransform().rotate-Uv8p0NA(angle, j2);
                        float lift = wave * part.getLift() * f2;
                        $this$Canvas.getDrawContext().getTransform().translate(0.0f, lift);
                        try {
                            Painter.draw-x_KDEd0$default($artwork, $this$Canvas, j, 0.0f, (ColorFilter) null, 6, (Object) null);
                            $this$Canvas.getDrawContext().getTransform().translate(-0.0f, -lift);
                            drawContext2.getCanvas().restore();
                            drawContext2.setSize-uvyYCjk(j5);
                            m1033frameArtworkMaskn_YweuI($this$Canvas, rect, $mask, BlendMode.Companion.getDstIn-0nO6VwU(), j);
                            long j6 = Offset.Companion.getZero-F1C5BW0();
                            DrawContext drawContext3 = $this$Canvas.getDrawContext();
                            long j7 = drawContext3.getSize-NH-jbRc();
                            drawContext3.getCanvas().save();
                            try {
                                drawContext3.getTransform().scale-0AR0LA0(f2, f2, j6);
                                DrawScope.drawPath-LG529CI$default($this$Canvas, $aperture, Color.Companion.getBlack-0d7_KjU(), 0.0f, (DrawStyle) null, (ColorFilter) null, BlendMode.Companion.getDstOut-0nO6VwU(), 28, (Object) null);
                                drawContext3.getCanvas().restore();
                                drawContext3.setSize-uvyYCjk(j7);
                                $this$Canvas.getDrawContext().getCanvas().restore();
                            } catch (Throwable th) {
                                drawContext3.getCanvas().restore();
                                drawContext3.setSize-uvyYCjk(j7);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            $this$Canvas.getDrawContext().getTransform().translate(-0.0f, -lift);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        drawContext2.getCanvas().restore();
                        drawContext2.setSize-uvyYCjk(j5);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    drawContext.getCanvas().restore();
                    drawContext.setSize-uvyYCjk(j4);
                    throw th4;
                }
            }
            if (!Color.equals-impl0(part.m995getTint0d7_KjU(), Color.Companion.getTransparent-0d7_KjU())) {
                float top = part.getBounds().getTop();
                Rect this_$iv = part.getBounds();
                float lightY = (top + ((this_$iv.getBottom() - this_$iv.getTop()) * local)) * factor;
                float left = part.getBounds().getLeft() * factor;
                Rect this_$iv2 = part.getBounds();
                float bottom = lightY - (((this_$iv2.getBottom() - this_$iv2.getTop()) * factor) * 0.28f);
                float right = part.getBounds().getRight() * factor;
                Rect this_$iv3 = part.getBounds();
                Rect light = new Rect(left, bottom, right, lightY + ((this_$iv3.getBottom() - this_$iv3.getTop()) * factor * 0.28f));
                $this$Canvas.getDrawContext().getCanvas().saveLayer(light, $layerPaint);
                $artwork.draw-x_KDEd0($this$Canvas, frameSize, 0.3f, ColorFilter.Companion.tint-xETnrds(part.m995getTint0d7_KjU(), BlendMode.Companion.getSrcIn-0nO6VwU()));
                m1033frameArtworkMaskn_YweuI($this$Canvas, light, $mask, BlendMode.Companion.getDstIn-0nO6VwU(), frameSize);
                long pivot$iv = Offset.Companion.getZero-F1C5BW0();
                DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$Canvas.getDrawContext();
                long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
                try {
                    $this$withTransform_u24lambda_u240$iv$iv.getTransform().scale-0AR0LA0(factor, factor, pivot$iv);
                    DrawScope.drawPath-LG529CI$default($this$Canvas, $aperture, Color.Companion.getBlack-0d7_KjU(), 0.0f, (DrawStyle) null, (ColorFilter) null, BlendMode.Companion.getDstOut-0nO6VwU(), 28, (Object) null);
                    $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                    $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                    $this$Canvas.getDrawContext().getCanvas().restore();
                } catch (Throwable th5) {
                    $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                    $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                    throw th5;
                }
            }
        }
        $this$Canvas.getDrawContext().getCanvas().restore();
        return Unit.INSTANCE;
    }

    private static void replaceFrameArtworkRegion(DrawScope $this$replaceFrameArtworkRegion, Painter artwork, FrameArtworkPart part, float wave, Brush mask, Path aperture, Paint removalPaint, Paint replacementPaint, float frameSide) {
        Intrinsics.checkNotNullParameter($this$replaceFrameArtworkRegion, "<this>");
        Intrinsics.checkNotNullParameter(artwork, "artwork");
        Intrinsics.checkNotNullParameter(part, "part");
        Intrinsics.checkNotNullParameter(mask, "mask");
        Intrinsics.checkNotNullParameter(aperture, "aperture");
        Intrinsics.checkNotNullParameter(removalPaint, "removalPaint");
        Intrinsics.checkNotNullParameter(replacementPaint, "replacementPaint");
        long v1$iv$iv = Float.floatToRawIntBits(frameSide);
        long v2$iv$iv = Float.floatToRawIntBits(frameSide);
        long frameSize = Size.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        float factor = frameSide / 256.0f;
        Rect bounds = new Rect(part.getBounds().getLeft() * factor, part.getBounds().getTop() * factor, part.getBounds().getRight() * factor, part.getBounds().getBottom() * factor);
        long pivot = Offset.times-tuRUvjQ(part.m994getPivotF1C5BW0(), factor);
        $this$replaceFrameArtworkRegion.getDrawContext().getCanvas().saveLayer(bounds, removalPaint);
        m1033frameArtworkMaskn_YweuI($this$replaceFrameArtworkRegion, bounds, mask, BlendMode.Companion.getSrcOver-0nO6VwU(), frameSize);
        long pivot$iv = Offset.Companion.getZero-F1C5BW0();
        DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$replaceFrameArtworkRegion.getDrawContext();
        long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
        $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
        try {
            $this$withTransform_u24lambda_u240$iv$iv.getTransform().scale-0AR0LA0(factor, factor, pivot$iv);
            DrawScope.drawPath-LG529CI$default($this$replaceFrameArtworkRegion, aperture, Color.Companion.getBlack-0d7_KjU(), 0.0f, (DrawStyle) null, (ColorFilter) null, BlendMode.Companion.getDstOut-0nO6VwU(), 28, (Object) null);
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            $this$replaceFrameArtworkRegion.getDrawContext().getCanvas().restore();
            $this$replaceFrameArtworkRegion.getDrawContext().getCanvas().saveLayer(bounds, replacementPaint);
            float degrees$iv = wave * part.getAngle();
            DrawContext $this$withTransform_u24lambda_u240$iv$iv2 = $this$replaceFrameArtworkRegion.getDrawContext();
            long previousSize$iv$iv2 = $this$withTransform_u24lambda_u240$iv$iv2.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u240$iv$iv2.getCanvas().save();
            try {
                $this$withTransform_u24lambda_u240$iv$iv2.getTransform().rotate-Uv8p0NA(degrees$iv, pivot);
                float top$iv = wave * part.getLift() * factor;
                $this$replaceFrameArtworkRegion.getDrawContext().getTransform().translate(0.0f, top$iv);
                try {
                    Painter.draw-x_KDEd0$default(artwork, $this$replaceFrameArtworkRegion, frameSize, 0.0f, (ColorFilter) null, 6, (Object) null);
                    $this$replaceFrameArtworkRegion.getDrawContext().getTransform().translate(-0.0f, -top$iv);
                    $this$withTransform_u24lambda_u240$iv$iv2.getCanvas().restore();
                    $this$withTransform_u24lambda_u240$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv2);
                    m1033frameArtworkMaskn_YweuI($this$replaceFrameArtworkRegion, bounds, mask, BlendMode.Companion.getDstIn-0nO6VwU(), frameSize);
                    long pivot$iv2 = Offset.Companion.getZero-F1C5BW0();
                    DrawContext $this$withTransform_u24lambda_u240$iv$iv3 = $this$replaceFrameArtworkRegion.getDrawContext();
                    long previousSize$iv$iv3 = $this$withTransform_u24lambda_u240$iv$iv3.getSize-NH-jbRc();
                    $this$withTransform_u24lambda_u240$iv$iv3.getCanvas().save();
                    try {
                        $this$withTransform_u24lambda_u240$iv$iv3.getTransform().scale-0AR0LA0(factor, factor, pivot$iv2);
                        DrawScope.drawPath-LG529CI$default($this$replaceFrameArtworkRegion, aperture, Color.Companion.getBlack-0d7_KjU(), 0.0f, (DrawStyle) null, (ColorFilter) null, BlendMode.Companion.getDstOut-0nO6VwU(), 28, (Object) null);
                        $this$withTransform_u24lambda_u240$iv$iv3.getCanvas().restore();
                        $this$withTransform_u24lambda_u240$iv$iv3.setSize-uvyYCjk(previousSize$iv$iv3);
                        $this$replaceFrameArtworkRegion.getDrawContext().getCanvas().restore();
                    } catch (Throwable th) {
                        $this$withTransform_u24lambda_u240$iv$iv3.getCanvas().restore();
                        $this$withTransform_u24lambda_u240$iv$iv3.setSize-uvyYCjk(previousSize$iv$iv3);
                        throw th;
                    }
                } catch (Throwable th2) {
                    $this$replaceFrameArtworkRegion.getDrawContext().getTransform().translate(-0.0f, -top$iv);
                    throw th2;
                }
            } catch (Throwable th3) {
                $this$withTransform_u24lambda_u240$iv$iv2.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv2.setSize-uvyYCjk(previousSize$iv$iv2);
                throw th3;
            }
        } catch (Throwable th4) {
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
            $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
            throw th4;
        }
    }

    /* JADX INFO: renamed from: frameArtworkMask-n_YweuI, reason: not valid java name */
    private static final void m1033frameArtworkMaskn_YweuI(DrawScope $this$frameArtworkMask_u2dn_YweuI, Rect bounds, Brush brush, int mode, long frameSize) {
        float rx = (bounds.getRight() - bounds.getLeft()) / 2.0f;
        float ry = (bounds.getBottom() - bounds.getTop()) / 2.0f;
        float left$iv = Float.intBitsToFloat((int) (bounds.getCenter-F1C5BW0() >> 32));
        float top$iv = Float.intBitsToFloat((int) bounds.getCenter-F1C5BW0());
        $this$frameArtworkMask_u2dn_YweuI.getDrawContext().getTransform().translate(left$iv, top$iv);
        try {
            long pivot$iv = Offset.Companion.getZero-F1C5BW0();
            DrawContext $this$withTransform_u24lambda_u240$iv$iv = $this$frameArtworkMask_u2dn_YweuI.getDrawContext();
            long previousSize$iv$iv = $this$withTransform_u24lambda_u240$iv$iv.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u240$iv$iv.getCanvas().save();
            try {
                $this$withTransform_u24lambda_u240$iv$iv.getTransform().scale-0AR0LA0(rx, ry, pivot$iv);
                float x$iv = (-Float.intBitsToFloat((int) (bounds.getCenter-F1C5BW0() >> 32))) / rx;
                float y$iv = (-Float.intBitsToFloat((int) bounds.getCenter-F1C5BW0())) / ry;
                long v1$iv$iv = Float.floatToRawIntBits(x$iv);
                long v2$iv$iv = Float.floatToRawIntBits(y$iv);
                long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                float width$iv = Float.intBitsToFloat((int) (frameSize >> 32)) / rx;
                float height$iv = Float.intBitsToFloat((int) frameSize) / ry;
                long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
                long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
                DrawScope.drawRect-AsUm42w$default($this$frameArtworkMask_u2dn_YweuI, brush, j, Size.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, mode, 56, (Object) null);
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                $this$frameArtworkMask_u2dn_YweuI.getDrawContext().getTransform().translate(-left$iv, -top$iv);
            } catch (Throwable th) {
                $this$withTransform_u24lambda_u240$iv$iv.getCanvas().restore();
                $this$withTransform_u24lambda_u240$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                throw th;
            }
        } catch (Throwable th2) {
            $this$frameArtworkMask_u2dn_YweuI.getDrawContext().getTransform().translate(-left$iv, -top$iv);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: premiumFrameSize-D5KLDUw$default$3b6dc244, reason: not valid java name */
    private static /* synthetic */ float m1035premiumFrameSizeD5KLDUw$default$3b6dc244(float f, ProfileAppearance profileAppearance, int i) {
        if ((i & 2) != 0) {
            profileAppearance = new ProfileAppearance((String) null, (String) null, (List) null, (String) null, false, 31);
        }
        return m1034premiumFrameSizeD5KLDUw(f, profileAppearance);
    }

    /* JADX INFO: renamed from: premiumFrameSize-D5KLDUw, reason: not valid java name */
    private static float m1034premiumFrameSizeD5KLDUw(float avatarSize, ProfileAppearance appearance) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        if (Intrinsics.areEqual(appearance.getAvatarFrameId(), "none")) {
            return avatarSize;
        }
        float other$iv = avatarFrameFraction(appearance);
        return Dp.constructor-impl((avatarSize / other$iv) + 0.0f);
    }

    private static float avatarFrameFraction(ProfileAppearance appearance) {
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        if (Intrinsics.areEqual(appearance.getAvatarFrameId(), "none")) {
            return 1.0f;
        }
        return FRAMED_AVATAR_FRACTION;
    }

    @FunctionKeyMeta(key = 75703726, startOffset = 16386, endOffset = 16754)
    @Composable
    public static final boolean appearanceMotionEnabled(ProfileAppearance appearance, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(75703726, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.appearanceMotionEnabled (PremiumProfileImage.kt:330)");
        }
        CompositionLocal this_$iv = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
        State lifecycle$delegate = LifecycleExtKt.currentStateAsState(((LifecycleOwner) $composer.consume(this_$iv)).getLifecycle(), $composer, 0);
        Object it$iv$iv = $composer.rememberedValue();
        if (it$iv$iv == Composer.Companion.getEmpty()) {
            Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer);
            $composer.updateRememberedValue(value$iv$iv);
            obj = value$iv$iv;
        } else {
            obj = it$iv$iv;
        }
        MotionDurationScale motionDurationScale = ((CoroutineScope) obj).getCoroutineContext().get(MotionDurationScale.Key);
        float durationScale = motionDurationScale != null ? motionDurationScale.getScaleFactor() : 1.0f;
        return appearance.getAnimationsEnabled() && durationScale > 0.0f && appearanceMotionEnabled$lambda$0(lifecycle$delegate).isAtLeast(Lifecycle.State.STARTED);
    }

    private static final Lifecycle.State appearanceMotionEnabled$lambda$0(State<? extends Lifecycle.State> state) {
        return (Lifecycle.State) state.getValue();
    }

    @FunctionKeyMeta(key = 1875110032, startOffset = 16777, endOffset = 16910)
    @Composable
    public static final float appearancePhase(boolean enabled, int durationMillis, Composer $composer, int $changed, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1875110032, 0, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.appearancePhase (PremiumProfileImage.kt:338)");
        }
        return ((Number) rememberAppearancePhase(enabled, durationMillis, $composer, 0).getValue()).floatValue();
    }

    @FunctionKeyMeta(key = 47133624, startOffset = 16933, endOffset = 17847)
    @Composable
    public static final State<Float> rememberAppearancePhase(boolean enabled, int durationMillis, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        $composer.startReplaceGroup(47133624);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(47133624, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.rememberAppearancePhase (PremiumProfileImage.kt:341)");
        }
        boolean invalid$iv = ((($changed & 112) ^ 48) > 32 && $composer.changed(durationMillis)) || ($changed & 48) == 32;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.25f);
            $composer.updateRememberedValue(value$iv);
            obj = value$iv;
        } else {
            obj = it$iv;
        }
        State<Float> state = (MutableFloatState) obj;
        if (enabled) {
            Integer numValueOf = Integer.valueOf(durationMillis);
            boolean invalid$iv2 = (((($changed & 112) ^ 48) > 32 && $composer.changed(durationMillis)) || ($changed & 48) == 32) | $composer.changed(state);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new PremiumProfileImageKt$rememberAppearancePhase$1$1(durationMillis, state, null);
                numValueOf = numValueOf;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            EffectsKt.LaunchedEffect(numValueOf, (Function2) obj2, $composer, 14 & ($changed >> 3));
            $composer.endReplaceGroup();
            return state;
        }
        $composer.endReplaceGroup();
        return state;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:104:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:107:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:110:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:113:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:116:0x030b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0318  */
    /* JADX WARN: Code duplicated, block: B:122:0x0325  */
    /* JADX WARN: Code duplicated, block: B:125:0x0332  */
    /* JADX WARN: Code duplicated, block: B:128:0x033f  */
    /* JADX WARN: Code duplicated, block: B:131:0x034c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0359  */
    /* JADX WARN: Code duplicated, block: B:135:0x0362  */
    /* JADX WARN: Code duplicated, block: B:136:0x036b  */
    /* JADX WARN: Code duplicated, block: B:137:0x0374  */
    /* JADX WARN: Code duplicated, block: B:138:0x037d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0386  */
    /* JADX WARN: Code duplicated, block: B:140:0x038f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0398  */
    /* JADX WARN: Code duplicated, block: B:142:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:143:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:144:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:145:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:146:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:147:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:148:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:149:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:150:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:151:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:152:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:153:0x0404  */
    /* JADX WARN: Code duplicated, block: B:154:0x040d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0416  */
    /* JADX WARN: Code duplicated, block: B:156:0x041f  */
    /* JADX WARN: Code duplicated, block: B:157:0x0428  */
    /* JADX WARN: Code duplicated, block: B:158:0x0431  */
    /* JADX WARN: Code duplicated, block: B:159:0x043a  */
    /* JADX WARN: Code duplicated, block: B:160:0x0443  */
    /* JADX WARN: Code duplicated, block: B:161:0x044c  */
    /* JADX WARN: Code duplicated, block: B:162:0x0455  */
    /* JADX WARN: Code duplicated, block: B:163:0x045e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0473  */
    /* JADX WARN: Code duplicated, block: B:167:0x049b  */
    /* JADX WARN: Code duplicated, block: B:170:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:171:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:176:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:180:0x0510  */
    /* JADX WARN: Code duplicated, block: B:181:0x0540  */
    /* JADX WARN: Code duplicated, block: B:184:0x0560  */
    /* JADX WARN: Code duplicated, block: B:185:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:188:0x0605  */
    /* JADX WARN: Code duplicated, block: B:189:0x0618  */
    /* JADX WARN: Code duplicated, block: B:192:0x0638  */
    /* JADX WARN: Code duplicated, block: B:193:0x065e  */
    /* JADX WARN: Code duplicated, block: B:196:0x067e  */
    /* JADX WARN: Code duplicated, block: B:197:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:200:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:201:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:206:0x0723  */
    /* JADX WARN: Code duplicated, block: B:211:0x076c  */
    /* JADX WARN: Code duplicated, block: B:214:0x077e  */
    /* JADX WARN: Code duplicated, block: B:217:0x0792 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Code duplicated, block: B:47:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:50:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:53:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:56:0x0207  */
    /* JADX WARN: Code duplicated, block: B:59:0x0214  */
    /* JADX WARN: Code duplicated, block: B:62:0x0221  */
    /* JADX WARN: Code duplicated, block: B:65:0x022e  */
    /* JADX WARN: Code duplicated, block: B:68:0x023b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0248  */
    /* JADX WARN: Code duplicated, block: B:74:0x0255  */
    /* JADX WARN: Code duplicated, block: B:77:0x0262  */
    /* JADX WARN: Code duplicated, block: B:80:0x026f  */
    /* JADX WARN: Code duplicated, block: B:83:0x027c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0289  */
    /* JADX WARN: Code duplicated, block: B:89:0x0296  */
    /* JADX WARN: Code duplicated, block: B:92:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:95:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:98:0x02bd  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -851807252, startOffset = 10726, endOffset = 13427)
    @Composable
    private static void IllustratedFrameArt(String frame, boolean animated, Modifier modifier, State<Float> state, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        DrawableResource profile_frame_phoenix_illustrated;
        Painter artwork;
        State<Float> state2;
        State<Float> state3;
        State<Float> state4;
        boolean z2;
        boolean invalid$iv;
        Object obj;
        List parts;
        Object it$iv;
        Object obj2;
        Path aperture;
        Object objRememberedValue;
        Object obj3;
        Brush mask;
        Object it$iv2;
        Object obj4;
        Paint layerPaint;
        Object it$iv3;
        Object obj5;
        Paint replacementPaint;
        Object it$iv4;
        Object obj6;
        Paint removalPaint;
        Modifier modifier2;
        boolean z3;
        boolean invalid$iv2;
        Object obj7;
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer $composer2 = $composer.startRestartGroup(-851807252);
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
                    ComposerKt.traceEventStart(-851807252, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.IllustratedFrameArt (PremiumProfileImage.kt:220)");
                }
                switch (frame) {
                    case "basic_sakura":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_sakura(Res.drawable.INSTANCE);
                        break;
                    case "attack_on_titan":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_attack_on_titan_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "basic_air":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_air(Res.drawable.INSTANCE);
                        break;
                    case "archangel":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_archangel_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "dragon_ball":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_dragon_ball_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "bleach":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_bleach_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "kimetsu_no_yaiba":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_kimetsu_no_yaiba_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "dragon":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_dragon_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "basic_fire":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_fire(Res.drawable.INSTANCE);
                        break;
                    case "basic_leaf":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_bosque_en_flor(Res.drawable.INSTANCE);
                        break;
                    case "basic_wave":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_wave(Res.drawable.INSTANCE);
                        break;
                    case "solo_leveling":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_solo_leveling_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "naruto":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_naruto_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "tonikawa":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_tonikawa_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "wistoria":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_wistoria_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "sakura":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_sakura_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "basic_electro":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_cristal_electrico(Res.drawable.INSTANCE);
                        break;
                    case "sailor_moon":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_sailor_moon_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "eminence_in_shadow":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_eminence_in_shadow_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "basic_earth":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_earth(Res.drawable.INSTANCE);
                        break;
                    case "basic_light":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_corona_solar(Res.drawable.INSTANCE);
                        break;
                    case "basic_orbit":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_orbita_de_amatista(Res.drawable.INSTANCE);
                        break;
                    case "basic_stars":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_zafiro_estelar(Res.drawable.INSTANCE);
                        break;
                    case "mushoku_tensei":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_mushoku_tensei_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "shield_hero":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_shield_hero_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "gojo":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_gojo_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "slime":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_slime_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "black_clover":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_black_clover_illustrated(Res.drawable.INSTANCE);
                        break;
                    case "one_piece":
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_one_piece_illustrated(Res.drawable.INSTANCE);
                        break;
                    default:
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                        break;
                }
                artwork = ImageResourcesKt.painterResource(profile_frame_phoenix_illustrated, $composer2, 0);
                state2 = state;
                if (state2 == null) {
                    $composer2.startReplaceGroup(1751991849);
                    State<Float> stateRememberAppearancePhase = rememberAppearancePhase(animated, FrameArtworkPartsKt.frameMotionDuration(frame), $composer2, 14 & ($dirty >> 3));
                    $composer2.endReplaceGroup();
                    state3 = stateRememberAppearancePhase;
                } else {
                    $composer2.startReplaceGroup(1751991384);
                    $composer2.endReplaceGroup();
                    state3 = state2;
                }
                state4 = state3;
                if (($dirty & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2;
                Object it$iv5 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv = FrameArtworkPartsKt.thematicArtworkParts(frame);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv5;
                }
                parts = (List) obj;
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Path Path = Path_nonAndroidKt.Path();
                    Path.addOval$default(Path, new Rect(48.0f, 48.0f, 208.0f, 208.0f), (Path.Direction) null, 2, (Object) null);
                    $composer2.updateRememberedValue(Path);
                    obj2 = Path;
                } else {
                    obj2 = it$iv;
                }
                aperture = (Path) obj2;
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv2 = Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.Companion.getWhite-0d7_KjU())), TuplesKt.to(Float.valueOf(FRAMED_AVATAR_FRACTION), Color.box-impl(Color.Companion.getWhite-0d7_KjU())), TuplesKt.to(Float.valueOf(0.82f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU()))}, Offset.Companion.getZero-F1C5BW0(), 1.0f, 0, 8, (Object) null);
                    $composer2.updateRememberedValue(value$iv2);
                    obj3 = value$iv2;
                } else {
                    obj3 = objRememberedValue;
                }
                mask = (Brush) obj3;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = Paint_nonAndroidKt.Paint();
                    $composer2.updateRememberedValue(value$iv3);
                    obj4 = value$iv3;
                } else {
                    obj4 = it$iv2;
                }
                layerPaint = (Paint) obj4;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Paint Paint = Paint_nonAndroidKt.Paint();
                    Paint.setBlendMode-s9anfk8(BlendMode.Companion.getPlus-0nO6VwU());
                    $composer2.updateRememberedValue(Paint);
                    obj5 = Paint;
                } else {
                    obj5 = it$iv3;
                }
                replacementPaint = (Paint) obj5;
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Paint Paint2 = Paint_nonAndroidKt.Paint();
                    Paint2.setBlendMode-s9anfk8(BlendMode.Companion.getDstOut-0nO6VwU());
                    $composer2.updateRememberedValue(Paint2);
                    obj6 = Paint2;
                } else {
                    obj6 = it$iv4;
                }
                removalPaint = (Paint) obj6;
                modifier2 = modifier;
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv2 = z3 | $composer2.changedInstance(artwork) | $composer2.changed(state4) | $composer2.changedInstance(layerPaint) | $composer2.changedInstance(parts) | $composer2.changedInstance(aperture) | $composer2.changedInstance(removalPaint) | $composer2.changedInstance(replacementPaint);
                Object it$iv6 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = (v9) -> {
                        return IllustratedFrameArt$lambda$6$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, v9);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv4);
                    obj7 = value$iv4;
                } else {
                    obj7 = it$iv6;
                }
                CanvasKt.Canvas(modifier2, (Function1) obj7, $composer2, 14 & ($dirty >> 6));
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                State<Float> state5 = state;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return IllustratedFrameArt$lambda$7(r1, r2, r3, r4, r5, r6, v6, v7);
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
                ComposerKt.traceEventStart(-851807252, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.components.common.IllustratedFrameArt (PremiumProfileImage.kt:220)");
            }
            switch (frame) {
                case -2130486888:
                    if (!frame.equals("basic_sakura")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_sakura(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -2061876541:
                    if (!frame.equals("attack_on_titan")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_attack_on_titan_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -1698843207:
                    if (!frame.equals("basic_air")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_air(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -1673564821:
                    if (!frame.equals("archangel")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_archangel_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -1669147477:
                    if (!frame.equals("dragon_ball")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_dragon_ball_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -1386464949:
                    if (!frame.equals("bleach")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_bleach_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -1378877151:
                    if (!frame.equals("kimetsu_no_yaiba")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_kimetsu_no_yaiba_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -1323778541:
                    if (!frame.equals("dragon")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_dragon_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -1124382809:
                    if (!frame.equals("basic_fire")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_fire(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -1124208433:
                    if (!frame.equals("basic_leaf")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_bosque_en_flor(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -1123883926:
                    if (!frame.equals("basic_wave")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_wave(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -1114806978:
                    if (!frame.equals("solo_leveling")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_solo_leveling_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -1052666831:
                    if (!frame.equals("naruto")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_naruto_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -1014309610:
                    if (!frame.equals("tonikawa")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_tonikawa_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -957461138:
                    if (!frame.equals("wistoria")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_wistoria_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -909729689:
                    if (!frame.equals("sakura")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_sakura_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -851887877:
                    if (!frame.equals("basic_electro")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_cristal_electrico(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -848643380:
                    if (!frame.equals("sailor_moon")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_sailor_moon_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -580880877:
                    if (!frame.equals("eminence_in_shadow")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_eminence_in_shadow_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -497289991:
                    if (!frame.equals("basic_earth")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_earth(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -490597947:
                    if (!frame.equals("basic_light")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_corona_solar(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -487564039:
                    if (!frame.equals("basic_orbit")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_orbita_de_amatista(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -483811056:
                    if (!frame.equals("basic_stars")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_basic_zafiro_estelar(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -360196675:
                    if (!frame.equals("mushoku_tensei")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_mushoku_tensei_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case -307518704:
                    if (!frame.equals("shield_hero")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_shield_hero_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case 3178541:
                    if (!frame.equals("gojo")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_gojo_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case 109526728:
                    if (!frame.equals("slime")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_slime_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case 1684745469:
                    if (!frame.equals("black_clover")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_black_clover_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                case 1941616597:
                    if (!frame.equals("one_piece")) {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_one_piece_illustrated(Res.drawable.INSTANCE);
                    } else {
                        profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    }
                    break;
                default:
                    profile_frame_phoenix_illustrated = Drawable0_commonMainKt.getProfile_frame_phoenix_illustrated(Res.drawable.INSTANCE);
                    break;
            }
            artwork = ImageResourcesKt.painterResource(profile_frame_phoenix_illustrated, $composer2, 0);
            state2 = state;
            if (state2 == null) {
                $composer2.startReplaceGroup(1751991849);
                State<Float> stateRememberAppearancePhase2 = rememberAppearancePhase(animated, FrameArtworkPartsKt.frameMotionDuration(frame), $composer2, 14 & ($dirty >> 3));
                $composer2.endReplaceGroup();
                state3 = stateRememberAppearancePhase2;
            } else {
                $composer2.startReplaceGroup(1751991384);
                $composer2.endReplaceGroup();
                state3 = state2;
            }
            state4 = state3;
            if (($dirty & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = z2;
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv5 = FrameArtworkPartsKt.thematicArtworkParts(frame);
                $composer2.updateRememberedValue(value$iv5);
                obj = value$iv5;
            } else {
                Object value$iv6 = FrameArtworkPartsKt.thematicArtworkParts(frame);
                $composer2.updateRememberedValue(value$iv6);
                obj = value$iv6;
            }
            parts = (List) obj;
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Path Path2 = Path_nonAndroidKt.Path();
                Path.addOval$default(Path2, new Rect(48.0f, 48.0f, 208.0f, 208.0f), (Path.Direction) null, 2, (Object) null);
                $composer2.updateRememberedValue(Path2);
                obj2 = Path2;
            } else {
                obj2 = it$iv;
            }
            aperture = (Path) obj2;
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv7 = Brush.Companion.radialGradient-P_Vx-Ks$default(Brush.Companion, new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.box-impl(Color.Companion.getWhite-0d7_KjU())), TuplesKt.to(Float.valueOf(FRAMED_AVATAR_FRACTION), Color.box-impl(Color.Companion.getWhite-0d7_KjU())), TuplesKt.to(Float.valueOf(0.82f), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null))), TuplesKt.to(Float.valueOf(1.0f), Color.box-impl(Color.Companion.getTransparent-0d7_KjU()))}, Offset.Companion.getZero-F1C5BW0(), 1.0f, 0, 8, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                obj3 = value$iv7;
            } else {
                obj3 = objRememberedValue;
            }
            mask = (Brush) obj3;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv8 = Paint_nonAndroidKt.Paint();
                $composer2.updateRememberedValue(value$iv8);
                obj4 = value$iv8;
            } else {
                obj4 = it$iv2;
            }
            layerPaint = (Paint) obj4;
            it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Paint Paint3 = Paint_nonAndroidKt.Paint();
                Paint3.setBlendMode-s9anfk8(BlendMode.Companion.getPlus-0nO6VwU());
                $composer2.updateRememberedValue(Paint3);
                obj5 = Paint3;
            } else {
                obj5 = it$iv3;
            }
            replacementPaint = (Paint) obj5;
            it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Paint Paint4 = Paint_nonAndroidKt.Paint();
                Paint4.setBlendMode-s9anfk8(BlendMode.Companion.getDstOut-0nO6VwU());
                $composer2.updateRememberedValue(Paint4);
                obj6 = Paint4;
            } else {
                obj6 = it$iv4;
            }
            removalPaint = (Paint) obj6;
            modifier2 = modifier;
            if (($dirty & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            invalid$iv2 = z3 | $composer2.changedInstance(artwork) | $composer2.changed(state4) | $composer2.changedInstance(layerPaint) | $composer2.changedInstance(parts) | $composer2.changedInstance(aperture) | $composer2.changedInstance(removalPaint) | $composer2.changedInstance(replacementPaint);
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv2) {
                Object value$iv9 = (v9) -> {
                    return IllustratedFrameArt$lambda$6$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, v9);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv9);
                obj7 = value$iv9;
            } else {
                Object value$iv10 = (v9) -> {
                    return IllustratedFrameArt$lambda$6$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, v9);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv10);
                obj7 = value$iv10;
            }
            CanvasKt.Canvas(modifier2, (Function1) obj7, $composer2, 14 & ($dirty >> 6));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            State<Float> state6 = state;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return IllustratedFrameArt$lambda$7(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }
}
