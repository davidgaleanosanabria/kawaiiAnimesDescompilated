package com.darkdeveloper.kawaiianimes.ui.player.components;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.VolumeUpKt;
import androidx.compose.material.icons.rounded.CheckKt;
import androidx.compose.material.icons.rounded.FastForwardKt;
import androidx.compose.material.icons.rounded.Forward10Kt;
import androidx.compose.material.icons.rounded.PauseKt;
import androidx.compose.material.icons.rounded.PlayArrowKt;
import androidx.compose.material.icons.rounded.Replay10Kt;
import androidx.compose.material.icons.rounded.SkipNextKt;
import androidx.compose.material.icons.rounded.SkipPreviousKt;
import androidx.compose.material.icons.rounded.TvKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SliderState;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPhase;
import com.darkdeveloper.kawaiianimes.domain.cast.CastPlaybackState;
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
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CastOverlay.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/components/CastOverlayKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001aã\u0001\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\f0\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f0\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f\u0018\u00010\u001cH\u0007b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0002\u0010$\u001a?\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010,\u001a\u00020-H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0002\u0010.\u001a;\u0010/\u001a\u00020\f2\u0006\u00100\u001a\u00020\u00152\b\b\u0002\u00101\u001a\u00020\u001f2\b\b\u0002\u0010,\u001a\u00020-H\u0001b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0002\u00102\u001aÓ\u0001\u00103\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\f0\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f0\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\f\u0018\u00010\u001c2\u0006\u0010,\u001a\u00020-H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0002\u00105\u001a'\u00106\u001a\u00020\f2\u0006\u00107\u001a\u00020\u0015H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0002\u00108\u001a/\u00109\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020:2\u0006\u00107\u001a\u00020\u0015H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0002\u0010;\u001aE\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u00152\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\f0\u0018H\u0003b\u0002\b%b\f\b&\u0012\b\b'\u0012\u0004\b\b((¢\u0006\u0002\u0010A\u001a\u0010\u0010B\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020\u001dH\u0000\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0016\u0010\u0007\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\"\u0016\u0010\t\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\n\u0010\u0003¨\u0006D²\u0006\n\u0010E\u001a\u00020\u001fX\u008a\u0084\u0002²\u0006\f\u0010F\u001a\u0004\u0018\u00010\u001fX\u008a\u008e\u0002²\u0006\f\u0010G\u001a\u0004\u0018\u00010\u001fX\u008a\u008e\u0002"}, d2 = {"CastInk", "Landroidx/compose/ui/graphics/Color;", "getCastInk", "()J", "J", "CastViolet", "getCastViolet", "CastMuted", "getCastMuted", "CastPanel", "getCastPanel", "CastOverlay", "", "deviceName", "", "animeName", "episodeNumber", "", "state", "Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;", "hasPrevious", "", "hasNext", "onPlay", "Lkotlin/Function0;", "onPause", "onStop", "onSeekTo", "Lkotlin/Function1;", "", "onVolume", "", "onPrevious", "onNext", "onNavigateBack", "onVolumeChanging", "(Ljava/lang/String;Ljava/lang/String;ILcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "CastDeviceIdentity", "name", "status", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "CastRadar", "active", "progress", "(ZFLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CastRemoteControls", "onSeek", "(Ljava/lang/String;ILcom/darkdeveloper/kawaiianimes/domain/cast/CastPlaybackState;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CastSliderThumb", "enabled", "(ZLandroidx/compose/runtime/Composer;I)V", "CastSliderTrack", "Landroidx/compose/material3/SliderState;", "(Landroidx/compose/material3/SliderState;ZLandroidx/compose/runtime/Composer;I)V", "CastRoundButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "action", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "formatCastTime", "ms", "KawaiiAnimesKMP:composeApp", "value", "scrub", "volume"})
@SourceDebugExtension({"SMAP\nCastOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/components/CastOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 14 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 15 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,259:1\n142#2:260\n142#2:322\n142#2:331\n142#2:350\n142#2:351\n142#2:352\n142#2:485\n142#2:577\n142#2:616\n142#2:623\n142#2:661\n142#2:682\n142#2:683\n142#2:720\n142#2:743\n142#2:744\n142#2:809\n142#2:810\n142#2:815\n142#2:844\n142#2:849\n142#2:878\n142#2:887\n142#2:888\n142#2:889\n142#2:895\n142#2:896\n142#2:897\n142#2:898\n142#2:899\n142#2:900\n87#3,6:261\n94#3:330\n87#3:353\n85#3,8:354\n87#3:417\n84#3,9:418\n94#3:452\n94#3:681\n87#3:745\n84#3,9:746\n87#3,6:850\n94#3:882\n94#3:886\n81#4,6:267\n88#4,6:282\n81#4,6:300\n88#4,6:315\n96#4:325\n96#4:329\n81#4,6:362\n88#4,6:377\n81#4,6:395\n88#4,6:410\n81#4,6:427\n88#4,6:442\n96#4:451\n81#4,6:463\n88#4,6:478\n96#4:488\n96#4:492\n81#4,6:505\n88#4,6:520\n96#4:541\n81#4,6:549\n88#4,6:564\n96#4:586\n81#4,6:594\n88#4,6:609\n96#4:626\n81#4,6:639\n88#4,6:654\n96#4:676\n96#4:680\n81#4,6:694\n88#4,6:709\n96#4:718\n81#4,6:755\n88#4,6:770\n81#4,6:787\n88#4,6:802\n96#4:813\n81#4,6:822\n88#4,6:837\n96#4:847\n81#4,6:856\n88#4,6:871\n96#4:881\n96#4:885\n402#5,9:273\n411#5:288\n402#5,9:306\n411#5:321\n412#5,2:323\n412#5,2:327\n402#5,9:368\n411#5:383\n402#5,9:401\n411#5:416\n402#5,9:433\n411#5,3:448\n402#5,9:469\n411#5:484\n412#5,2:486\n412#5,2:490\n402#5,9:511\n411#5:526\n412#5,2:539\n402#5,9:555\n411#5:570\n412#5,2:584\n402#5,9:600\n411#5:615\n412#5,2:624\n402#5,9:645\n411#5:660\n412#5,2:674\n412#5,2:678\n402#5,9:700\n411#5,3:715\n402#5,9:761\n411#5:776\n402#5,9:793\n411#5:808\n412#5,2:811\n402#5,9:828\n411#5:843\n412#5,2:845\n402#5,9:862\n411#5:877\n412#5,2:879\n412#5,2:883\n70#6:289\n66#6,10:290\n77#6:326\n70#6:453\n67#6,9:454\n77#6:489\n70#6:684\n67#6,9:685\n77#6:719\n1047#7,6:332\n1047#7,6:338\n1047#7,6:344\n1047#7,6:527\n1047#7,6:533\n1047#7,6:571\n1047#7,6:578\n1047#7,6:617\n1047#7,6:662\n1047#7,6:668\n1047#7,6:737\n99#8:384\n95#8,10:385\n106#8:493\n99#8:495\n96#8,9:496\n106#8:542\n99#8,6:543\n106#8:587\n99#8,6:588\n106#8:627\n99#8:628\n95#8,10:629\n106#8:677\n99#8:777\n96#8,9:778\n106#8:814\n99#8,6:816\n106#8:848\n1#9:494\n85#10:721\n85#10:722\n117#10,2:723\n85#10:725\n117#10,2:726\n57#11:728\n61#11:731\n60#12:729\n70#12:732\n53#12,3:734\n53#12,3:891\n23#13:730\n30#14:733\n30#14:890\n33#15:894\n*S KotlinDebug\n*F\n+ 1 CastOverlay.kt\ncom/darkdeveloper/kawaiianimes/ui/player/components/CastOverlayKt\n*L\n115#1:260\n119#1:322\n131#1:331\n159#1:350\n160#1:351\n161#1:352\n170#1:485\n190#1:577\n202#1:616\n209#1:623\n220#1:661\n233#1:682\n239#1:683\n247#1:720\n78#1:743\n79#1:744\n86#1:809\n87#1:810\n93#1:815\n94#1:844\n100#1:849\n101#1:878\n123#1:887\n140#1:888\n141#1:889\n143#1:895\n193#1:896\n195#1:897\n204#1:898\n205#1:899\n248#1:900\n115#1:261,6\n115#1:330\n159#1:353\n159#1:354,8\n163#1:417\n163#1:418,9\n163#1:452\n159#1:681\n79#1:745\n79#1:746,9\n99#1:850,6\n99#1:882\n79#1:886\n115#1:267,6\n115#1:282,6\n116#1:300,6\n116#1:315,6\n116#1:325\n115#1:329\n159#1:362,6\n159#1:377,6\n162#1:395,6\n162#1:410,6\n163#1:427,6\n163#1:442,6\n163#1:451\n168#1:463,6\n168#1:478,6\n168#1:488\n162#1:492\n177#1:505,6\n177#1:520,6\n177#1:541\n186#1:549,6\n186#1:564,6\n186#1:586\n200#1:594,6\n200#1:609,6\n200#1:626\n219#1:639,6\n219#1:654,6\n219#1:676\n159#1:680\n239#1:694,6\n239#1:709,6\n239#1:718\n79#1:755,6\n79#1:770,6\n80#1:787,6\n80#1:802,6\n80#1:813\n92#1:822,6\n92#1:837,6\n92#1:847\n99#1:856,6\n99#1:871,6\n99#1:881\n79#1:885\n115#1:273,9\n115#1:288\n116#1:306,9\n116#1:321\n116#1:323,2\n115#1:327,2\n159#1:368,9\n159#1:383\n162#1:401,9\n162#1:416\n163#1:433,9\n163#1:448,3\n168#1:469,9\n168#1:484\n168#1:486,2\n162#1:490,2\n177#1:511,9\n177#1:526\n177#1:539,2\n186#1:555,9\n186#1:570\n186#1:584,2\n200#1:600,9\n200#1:615\n200#1:624,2\n219#1:645,9\n219#1:660\n219#1:674,2\n159#1:678,2\n239#1:700,9\n239#1:715,3\n79#1:761,9\n79#1:776\n80#1:793,9\n80#1:808\n80#1:811,2\n92#1:828,9\n92#1:843\n92#1:845,2\n99#1:862,9\n99#1:877\n99#1:879,2\n79#1:883,2\n116#1:289\n116#1:290,10\n116#1:326\n168#1:453\n168#1:454,9\n168#1:489\n239#1:684\n239#1:685,9\n239#1:719\n137#1:332,6\n157#1:338,6\n158#1:344,6\n179#1:527,6\n181#1:533,6\n188#1:571,6\n197#1:578,6\n201#1:617,6\n221#1:662,6\n223#1:668,6\n73#1:737,6\n162#1:384\n162#1:385,10\n162#1:493\n177#1:495\n177#1:496,9\n177#1:542\n186#1:543,6\n186#1:587\n200#1:588,6\n200#1:627\n219#1:628\n219#1:629,10\n219#1:677\n80#1:777\n80#1:778,9\n80#1:814\n92#1:816,6\n92#1:848\n134#1:721\n157#1:722\n157#1:723,2\n158#1:725\n158#1:726,2\n75#1:728\n75#1:731\n75#1:729\n75#1:732\n75#1:734,3\n143#1:891,3\n75#1:730\n75#1:733\n143#1:890\n143#1:894\n*E\n"})
public final class CastOverlayKt {
    private static final long CastInk = ColorKt.Color(4279111712L);
    private static final long CastViolet = ColorKt.Color(4294923646L);
    private static final long CastMuted = ColorKt.Color(4291410637L);
    private static final long CastPanel = ColorKt.Color(4280621875L);

    /* JADX INFO: compiled from: CastOverlay.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/components/CastOverlayKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CastPhase.values().length];
            try {
                iArr[CastPhase.PREPARING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CastPhase.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CastPhase.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CastPhase.BUFFERING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CastPhase.RECONNECTING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CastPhase.PLAYING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CastPhase.PAUSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CastPhase.FINISHED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Unit CastOverlay$lambda$1(String $deviceName, String $animeName, int $episodeNumber, CastPlaybackState $state, boolean $hasPrevious, boolean $hasNext, Function0 $onPlay, Function0 $onPause, Function0 $onStop, Function1 $onSeekTo, Function1 $onVolume, Function0 $onPrevious, Function0 $onNext, Function0 $onNavigateBack, Function1 $onVolumeChanging, int $$changed, int $$changed1, int $$default, Composer $composer, int $force) {
        CastOverlay($deviceName, $animeName, $episodeNumber, $state, $hasPrevious, $hasNext, $onPlay, $onPause, $onStop, $onSeekTo, $onVolume, $onPrevious, $onNext, $onNavigateBack, $onVolumeChanging, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), RecomposeScopeImplKt.updateChangedFlags($$changed1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CastDeviceIdentity$lambda$1(String $name, String $status, CastPlaybackState $state, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        CastDeviceIdentity($name, $status, $state, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit CastRadar$lambda$2(boolean $active, float $progress, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        CastRadar($active, $progress, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CastRemoteControls$lambda$7(String $animeName, int $episodeNumber, CastPlaybackState $state, boolean $hasPrevious, boolean $hasNext, Function0 $onPlay, Function0 $onPause, Function0 $onStop, Function1 $onSeek, Function1 $onVolume, Function0 $onPrevious, Function0 $onNext, Function1 $onVolumeChanging, Modifier $modifier, int $$changed, int $$changed1, Composer $composer, int $force) {
        CastRemoteControls($animeName, $episodeNumber, $state, $hasPrevious, $hasNext, $onPlay, $onPause, $onStop, $onSeek, $onVolume, $onPrevious, $onNext, $onVolumeChanging, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), RecomposeScopeImplKt.updateChangedFlags($$changed1));
        return Unit.INSTANCE;
    }

    private static final Unit CastSliderThumb$lambda$0(boolean $enabled, int $$changed, Composer $composer, int $force) {
        CastSliderThumb($enabled, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit CastSliderTrack$lambda$1(SliderState $state, boolean $enabled, int $$changed, Composer $composer, int $force) {
        CastSliderTrack($state, $enabled, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit CastRoundButton$lambda$1(ImageVector $icon, String $label, boolean $enabled, Function0 $action, int $$changed, Composer $composer, int $force) {
        CastRoundButton($icon, $label, $enabled, $action, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static long getCastInk() {
        return CastInk;
    }

    public static final long getCastViolet() {
        return CastViolet;
    }

    public static final long getCastMuted() {
        return CastMuted;
    }

    private static long getCastPanel() {
        return CastPanel;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0284  */
    /* JADX WARN: Code duplicated, block: B:121:0x0295  */
    /* JADX WARN: Code duplicated, block: B:123:0x029e  */
    /* JADX WARN: Code duplicated, block: B:126:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:129:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:130:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:132:0x0304  */
    /* JADX WARN: Code duplicated, block: B:133:0x0309  */
    /* JADX WARN: Code duplicated, block: B:134:0x030e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0313  */
    /* JADX WARN: Code duplicated, block: B:136:0x0318  */
    /* JADX WARN: Code duplicated, block: B:137:0x031d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0322  */
    /* JADX WARN: Code duplicated, block: B:139:0x0327  */
    /* JADX WARN: Code duplicated, block: B:143:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:146:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:149:0x03ff A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 986108314, startOffset = 1688, endOffset = 5566)
    @Composable
    public static final void CastOverlay(String deviceName, String animeName, int episodeNumber, CastPlaybackState state, boolean hasPrevious, boolean hasNext, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function1<? super Long, Unit> function3, Function1<? super Float, Unit> function4, Function0<Unit> function5, Function0<Unit> function6, Function0<Unit> function7, Function1<? super Float, Unit> function8, Composer $composer, int $changed, int $changed1, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        String str;
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(animeName, "animeName");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(function0, "onPlay");
        Intrinsics.checkNotNullParameter(function1, "onPause");
        Intrinsics.checkNotNullParameter(function2, "onStop");
        Intrinsics.checkNotNullParameter(function3, "onSeekTo");
        Intrinsics.checkNotNullParameter(function4, "onVolume");
        Intrinsics.checkNotNullParameter(function5, "onPrevious");
        Intrinsics.checkNotNullParameter(function6, "onNext");
        Intrinsics.checkNotNullParameter(function7, "onNavigateBack");
        Composer $composer2 = $composer.startRestartGroup(986108314);
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(deviceName) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(animeName) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(episodeNumber) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(hasPrevious) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(hasNext) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 1048576 : 524288;
        }
        if (($changed & User32.WS_CAPTION) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 67108864 : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 536870912 : 268435456;
        }
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer2.changedInstance(function4) ? 4 : 2;
        }
        if (($changed1 & 48) == 0) {
            $dirty1 |= $composer2.changedInstance(function5) ? 32 : 16;
        }
        if (($changed1 & 384) == 0) {
            $dirty1 |= $composer2.changedInstance(function6) ? 256 : 128;
        }
        if (($changed1 & 3072) == 0) {
            $dirty1 |= $composer2.changedInstance(function7) ? 2048 : 1024;
        }
        if ((i & 16384) == 0) {
            if (($changed1 & 24576) == 0) {
                i2 = $dirty1;
                i3 = $composer2.changedInstance(function8) ? 16384 : 8192;
            }
            if (($dirty & 306783379) == 306783378 || ($dirty1 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 16384) != 0) {
                    function8 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(986108314, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastOverlay (CastOverlay.kt:56)");
                }
                if (state.getSeekTargetMs() != null) {
                    switch (WhenMappings.$EnumSwitchMapping$0[state.getPhase().ordinal()]) {
                        case 1:
                            str = "Preparando el vídeo…";
                            break;
                        case 2:
                            str = "Conectando…";
                            break;
                        case 3:
                        case 4:
                            str = "Cargando…";
                            break;
                        case 5:
                            str = "Reconectando…";
                            break;
                        case 6:
                            str = "Reproduciendo";
                            break;
                        case 7:
                            str = "En pausa";
                            break;
                        case 8:
                            str = "Episodio terminado";
                            break;
                        default:
                            str = "Transmisión detenida";
                            break;
                    }
                } else {
                    str = "Saltando a " + formatCastTime(state.getSeekTargetMs().longValue()) + "…";
                }
                String status = str;
                Function1<? super Float, Unit> function9 = function8;
                BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background$default(TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), "cast-remote"), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4282126633L)), Color.box-impl(ColorKt.Color(4280030252L)), Color.box-impl(CastInk)}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(1847587844, true, (v16, v17, v18) -> {
                    return CastOverlay$lambda$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, v16, v17, v18);
                }, $composer2, 54), $composer2, 3078, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Function1<? super Float, Unit> function10 = function8;
                scopeUpdateScopeEndRestartGroup.updateScope((v18, v19) -> {
                    return CastOverlay$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, v18, v19);
                });
            }
        }
        i2 = $dirty1;
        i3 = 24576;
        $dirty1 = i2 | i3;
        if (($dirty & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 16384) != 0) {
                function8 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(986108314, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastOverlay (CastOverlay.kt:56)");
            }
            if (state.getSeekTargetMs() != null) {
                switch (WhenMappings.$EnumSwitchMapping$0[state.getPhase().ordinal()]) {
                    case 1:
                        str = "Preparando el vídeo…";
                        break;
                    case 2:
                        str = "Conectando…";
                        break;
                    case 3:
                    case 4:
                        str = "Cargando…";
                        break;
                    case 5:
                        str = "Reconectando…";
                        break;
                    case 6:
                        str = "Reproduciendo";
                        break;
                    case 7:
                        str = "En pausa";
                        break;
                    case 8:
                        str = "Episodio terminado";
                        break;
                    default:
                        str = "Transmisión detenida";
                        break;
                }
            } else {
                str = "Saltando a " + formatCastTime(state.getSeekTargetMs().longValue()) + "…";
            }
            String status2 = str;
            Function1<? super Float, Unit> function11 = function8;
            BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background$default(TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), "cast-remote"), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4282126633L)), Color.box-impl(ColorKt.Color(4280030252L)), Color.box-impl(CastInk)}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(1847587844, true, (v16, v17, v18) -> {
                return CastOverlay$lambda$0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, v16, v17, v18);
            }, $composer2, 54), $composer2, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Function1<? super Float, Unit> function12 = function8;
            scopeUpdateScopeEndRestartGroup.updateScope((v18, v19) -> {
                return CastOverlay$lambda$1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, v18, v19);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1847587844, startOffset = 2881, endOffset = 5564)
    @Composable
    private static final Unit CastOverlay$lambda$0(Function0 $onNavigateBack, CastPlaybackState $state, String $deviceName, String $status, String $animeName, int $episodeNumber, boolean $hasPrevious, boolean $hasNext, Function0 $onPlay, Function0 $onPause, Function0 $onStop, Function1 $onSeekTo, Function1 $onVolume, Function0 $onPrevious, Function0 $onNext, Function1 $onVolumeChanging, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1847587844, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastOverlay.<anonymous> (CastOverlay.kt:72)");
            }
            Modifier modifierMatchParentSize = $this$BoxWithConstraints.matchParentSize(Modifier.Companion);
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = CastOverlayKt::CastOverlay$lambda$0$0$0;
                modifierMatchParentSize = modifierMatchParentSize;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            CanvasKt.Canvas(modifierMatchParentSize, (Function1) obj, $composer, 48);
            boolean landscape = Dp.compareTo-0680j_4($this$BoxWithConstraints.getMaxWidth-D9Ej5fM(), $this$BoxWithConstraints.getMaxHeight-D9Ej5fM()) > 0;
            boolean compact = Dp.compareTo-0680j_4($this$BoxWithConstraints.getMaxWidth-D9Ej5fM(), Dp.constructor-impl(720.0f)) < 0;
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_skikoKt.safeDrawingPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null)), Dp.constructor-impl(18.0f), Dp.constructor-impl(8.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 0);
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
            ColumnScope $this$CastOverlay_u24lambda_u240_u241 = ColumnScopeInstance.INSTANCE;
            if (landscape) {
                $composer.startReplaceGroup(-1574594860);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(641920121);
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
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
                RowScope $this$CastOverlay_u24lambda_u240_u241_u240 = RowScopeInstance.INSTANCE;
                ComposableSingletons$CastOverlayKt composableSingletons$CastOverlayKt = ComposableSingletons$CastOverlayKt.INSTANCE;
                IconButtonKt.IconButton($onNavigateBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$CastOverlayKt.lambda$1996729617, $composer, 1572864, 62);
                TextKt.Text-Nvy7gAk("Transmitiendo a TV", RowScope.weight$default($this$CastOverlay_u24lambda_u240_u241_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), CastMuted, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelLarge(), $composer, 390, 0, 131064);
                if ($state.getPhase() == CastPhase.RECONNECTING) {
                    $composer.startReplaceGroup(2029360785);
                    ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), CastViolet, Dp.constructor-impl(2.0f), 0L, 0, 0.0f, $composer, 438, 56);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer, 6);
                    TextKt.Text-Nvy7gAk("Reconectando", (Modifier) null, ColorKt.Color(4294954890L), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelMedium(), $composer, 390, 0, 131066);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(2029639475);
                    $composer.endReplaceGroup();
                }
                $composer.endNode();
                $composer.endReplaceGroup();
            }
            if (landscape) {
                $composer.startReplaceGroup(-1574532023);
                Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$CastOverlay_u24lambda_u240_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(18.0f));
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer, 54);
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
                RowScope $this$CastOverlay_u24lambda_u240_u241_u241 = RowScopeInstance.INSTANCE;
                Modifier modifier = SizeKt.width-3ABfNKs(Modifier.Companion, compact ? Dp.constructor-impl(150.0f) : Dp.constructor-impl(200.0f));
                int i = CastPlaybackState.$stable;
                CastDeviceIdentity($deviceName, $status, $state, modifier, $composer, 0);
                Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(RowScope.weight$default($this$CastOverlay_u24lambda_u240_u241_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                int i2 = CastPlaybackState.$stable;
                CastRemoteControls($animeName, $episodeNumber, $state, $hasPrevious, $hasNext, $onPlay, $onPause, $onStop, $onSeekTo, $onVolume, $onPrevious, $onNext, $onVolumeChanging, modifierVerticalScroll$default, $composer, 0, 0);
                $composer.endNode();
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1573944046);
                Modifier modifier$iv4 = ScrollKt.verticalScroll$default(ColumnScope.weight$default($this$CastOverlay_u24lambda_u240_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null);
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(24.0f));
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, 54);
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
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                Modifier modifier2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(12.0f), 0.0f, 0.0f, 13, (Object) null);
                int i3 = CastPlaybackState.$stable;
                CastDeviceIdentity($deviceName, $status, $state, modifier2, $composer, 3072);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                int i4 = CastPlaybackState.$stable;
                CastRemoteControls($animeName, $episodeNumber, $state, $hasPrevious, $hasNext, $onPlay, $onPause, $onStop, $onSeekTo, $onVolume, $onPrevious, $onNext, $onVolumeChanging, modifierFillMaxWidth$default, $composer, 0, 3072);
                $composer.endNode();
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            if (landscape) {
                $composer.startReplaceGroup(1710504269);
                Modifier modifierSafeDrawingPadding = WindowInsetsPadding_skikoKt.safeDrawingPadding($this$BoxWithConstraints.align(Modifier.Companion, Alignment.Companion.getTopStart()));
                ComposableSingletons$CastOverlayKt composableSingletons$CastOverlayKt2 = ComposableSingletons$CastOverlayKt.INSTANCE;
                IconButtonKt.IconButton($onNavigateBack, modifierSafeDrawingPadding, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$CastOverlayKt.lambda$366204331, $composer, 1572864, 60);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1486217950);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit CastOverlay$lambda$0$0$0(DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        Brush.Companion companion = Brush.Companion;
        List listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.Color(4292551246L), 0.46f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
        $this$Canvas.getSize-NH-jbRc();
        float x$iv = Float.intBitsToFloat((int) (0 >> 32)) * 0.2f;
        float y$iv = Float.intBitsToFloat((int) $this$Canvas.getSize-NH-jbRc()) * 0.38f;
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        DrawScope.drawRect-AsUm42w$default($this$Canvas, Brush.Companion.radialGradient-P_Vx-Ks$default(companion, listListOf, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), Size.getMaxDimension-impl($this$Canvas.getSize-NH-jbRc()) * 0.56f, 0, 8, (Object) null), 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -705183197, startOffset = 5588, endOffset = 6719)
    @Composable
    private static final void CastDeviceIdentity(String name, String status, CastPlaybackState state, Modifier modifier, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-705183197);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(name) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(status) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(modifier) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-705183197, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDeviceIdentity (CastOverlay.kt:113)");
            }
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            int $changed$iv = 432 | (14 & ($dirty >> 9));
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, (14 & ($changed$iv >> 3)) | (112 & ($changed$iv >> 3)));
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
            CastRadar((!state.getPhase().getOwnsPlayback() || state.getPhase() == CastPhase.PAUSED || state.getPhase() == CastPhase.FINISHED) ? false : true, state.getDurationMs() > 0 ? state.getDisplayedPositionMs() / state.getDurationMs() : 0.0f, null, $composer2, 0, 4);
            IconKt.Icon-ww6aTOc(TvKt.getTv(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(34.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
            $composer2.endNode();
            SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.getCircleShape(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1092573170, true, (v1, v2) -> {
                return CastDeviceIdentity$lambda$0$1(r9, v1, v2);
            }, $composer2, 54), $composer2, 12583296, 121);
            TextKt.Text-Nvy7gAk(name, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 2, 0, (Function1) null, (TextStyle) null, $composer2, 1597824 | (14 & $dirty), 24576, 244650);
            TextKt.Text-Nvy7gAk("Desde este dispositivo", (Modifier) null, CastMuted, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodySmall(), $composer2, 390, 0, 131066);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return CastDeviceIdentity$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1092573170, startOffset = 6294, endOffset = 6477)
    @Composable
    private static final Unit CastDeviceIdentity$lambda$0$1(String $status, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1092573170, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastDeviceIdentity.<anonymous>.<anonymous> (CastOverlay.kt:121)");
            }
            TextKt.Text-Nvy7gAk($status, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(12.0f), Dp.constructor-impl(7.0f)), CastMuted, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getLabelMedium(), $composer, 432, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:47:0x012b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0149  */
    /* JADX WARN: Code duplicated, block: B:51:0x014d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0161  */
    /* JADX WARN: Code duplicated, block: B:55:0x0165  */
    /* JADX WARN: Code duplicated, block: B:58:0x0177  */
    /* JADX WARN: Code duplicated, block: B:60:0x0182  */
    /* JADX WARN: Code duplicated, block: B:65:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e0 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1968469284, startOffset = 6742, endOffset = 7705)
    @Composable
    public static final void CastRadar(boolean active, float progress, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float f;
        float pulse;
        Modifier modifier2;
        boolean z2;
        boolean z3;
        boolean invalid$iv;
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-1968469284);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(active) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(progress) ? 32 : 16;
            }
            if ((i & 4) != 0) {
                if (($changed & 384) == 0) {
                    i4 = $dirty;
                    if ($composer2.changed(modifier)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                }
                if (($dirty & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    $composer2.skipToGroupEnd();
                } else {
                    if ((i & 2) != 0) {
                        progress = 0.0f;
                    }
                    if ((i & 4) != 0) {
                        modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(100.0f));
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1968469284, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastRadar (CastOverlay.kt:130)");
                    }
                    if (active) {
                        $composer2.startReplaceGroup(815152777);
                        float fCastRadar$lambda$0 = CastRadar$lambda$0(InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("cast-radar", $composer2, 6, 0), 0.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2400, 0, EasingKt.getLinearEasing(), 2, (Object) null), (RepeatMode) null, 0L, 6, (Object) null), "pulse", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0));
                        $composer2.endReplaceGroup();
                        f = fCastRadar$lambda$0;
                    } else {
                        $composer2.startReplaceGroup(815371170);
                        $composer2.endReplaceGroup();
                        f = 0.0f;
                    }
                    pulse = f;
                    modifier2 = modifier;
                    if (($dirty & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zChanged = z2 | $composer2.changed(pulse);
                    if (($dirty & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = zChanged | z3;
                    Object it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        float f2 = progress;
                        Object value$iv = (v3) -> {
                            return CastRadar$lambda$1$0(r0, r1, r2, v3);
                        };
                        modifier2 = modifier2;
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    CanvasKt.Canvas(modifier2, (Function1) obj, $composer2, 14 & ($dirty >> 6));
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    float f3 = progress;
                    Modifier modifier3 = modifier;
                    scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                        return CastRadar$lambda$2(r1, r2, r3, r4, r5, v5, v6);
                    });
                }
            }
            i4 = $dirty;
            i5 = 384;
            $dirty = i4 | i5;
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    progress = 0.0f;
                }
                if ((i & 4) != 0) {
                    modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(100.0f));
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1968469284, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastRadar (CastOverlay.kt:130)");
                }
                if (active) {
                    $composer2.startReplaceGroup(815152777);
                    float fCastRadar$lambda$1 = CastRadar$lambda$0(InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("cast-radar", $composer2, 6, 0), 0.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2400, 0, EasingKt.getLinearEasing(), 2, (Object) null), (RepeatMode) null, 0L, 6, (Object) null), "pulse", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0));
                    $composer2.endReplaceGroup();
                    f = fCastRadar$lambda$1;
                } else {
                    $composer2.startReplaceGroup(815371170);
                    $composer2.endReplaceGroup();
                    f = 0.0f;
                }
                pulse = f;
                modifier2 = modifier;
                if (($dirty & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zChanged2 = z2 | $composer2.changed(pulse);
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = zChanged2 | z3;
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    float f4 = progress;
                    Object value$iv2 = (v3) -> {
                        return CastRadar$lambda$1$0(r0, r1, r2, v3);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv2);
                    obj = value$iv2;
                } else {
                    float f5 = progress;
                    Object value$iv3 = (v3) -> {
                        return CastRadar$lambda$1$0(r0, r1, r2, v3);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv3);
                    obj = value$iv3;
                }
                CanvasKt.Canvas(modifier2, (Function1) obj, $composer2, 14 & ($dirty >> 6));
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                float f6 = progress;
                Modifier modifier4 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return CastRadar$lambda$2(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if ((i & 4) != 0) {
            if (($changed & 384) == 0) {
                i4 = $dirty;
                if ($composer2.changed(modifier)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 2) != 0) {
                    progress = 0.0f;
                }
                if ((i & 4) != 0) {
                    modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(100.0f));
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1968469284, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastRadar (CastOverlay.kt:130)");
                }
                if (active) {
                    $composer2.startReplaceGroup(815152777);
                    float fCastRadar$lambda$2 = CastRadar$lambda$0(InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("cast-radar", $composer2, 6, 0), 0.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2400, 0, EasingKt.getLinearEasing(), 2, (Object) null), (RepeatMode) null, 0L, 6, (Object) null), "pulse", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0));
                    $composer2.endReplaceGroup();
                    f = fCastRadar$lambda$2;
                } else {
                    $composer2.startReplaceGroup(815371170);
                    $composer2.endReplaceGroup();
                    f = 0.0f;
                }
                pulse = f;
                modifier2 = modifier;
                if (($dirty & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zChanged3 = z2 | $composer2.changed(pulse);
                if (($dirty & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = zChanged3 | z3;
                Object it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    float f7 = progress;
                    Object value$iv4 = (v3) -> {
                        return CastRadar$lambda$1$0(r0, r1, r2, v3);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv4);
                    obj = value$iv4;
                } else {
                    float f8 = progress;
                    Object value$iv5 = (v3) -> {
                        return CastRadar$lambda$1$0(r0, r1, r2, v3);
                    };
                    modifier2 = modifier2;
                    $composer2.updateRememberedValue(value$iv5);
                    obj = value$iv5;
                }
                CanvasKt.Canvas(modifier2, (Function1) obj, $composer2, 14 & ($dirty >> 6));
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                float f9 = progress;
                Modifier modifier5 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return CastRadar$lambda$2(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i4 = $dirty;
        i5 = 384;
        $dirty = i4 | i5;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 2) != 0) {
                progress = 0.0f;
            }
            if ((i & 4) != 0) {
                modifier = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(100.0f));
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1968469284, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastRadar (CastOverlay.kt:130)");
            }
            if (active) {
                $composer2.startReplaceGroup(815152777);
                float fCastRadar$lambda$3 = CastRadar$lambda$0(InfiniteTransitionKt.animateFloat(InfiniteTransitionKt.rememberInfiniteTransition("cast-radar", $composer2, 6, 0), 0.0f, 1.0f, AnimationSpecKt.infiniteRepeatable-9IiC70o$default(AnimationSpecKt.tween$default(2400, 0, EasingKt.getLinearEasing(), 2, (Object) null), (RepeatMode) null, 0L, 6, (Object) null), "pulse", $composer2, 25008 | InfiniteTransition.$stable | (InfiniteRepeatableSpec.$stable << 9), 0));
                $composer2.endReplaceGroup();
                f = fCastRadar$lambda$3;
            } else {
                $composer2.startReplaceGroup(815371170);
                $composer2.endReplaceGroup();
                f = 0.0f;
            }
            pulse = f;
            modifier2 = modifier;
            if (($dirty & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zChanged4 = z2 | $composer2.changed(pulse);
            if (($dirty & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            invalid$iv = zChanged4 | z3;
            Object it$iv4 = $composer2.rememberedValue();
            if (!invalid$iv) {
                float f10 = progress;
                Object value$iv6 = (v3) -> {
                    return CastRadar$lambda$1$0(r0, r1, r2, v3);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv6);
                obj = value$iv6;
            } else {
                float f11 = progress;
                Object value$iv7 = (v3) -> {
                    return CastRadar$lambda$1$0(r0, r1, r2, v3);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv7);
                obj = value$iv7;
            }
            CanvasKt.Canvas(modifier2, (Function1) obj, $composer2, 14 & ($dirty >> 6));
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            float f12 = progress;
            Modifier modifier6 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return CastRadar$lambda$2(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final float CastRadar$lambda$0(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit CastRadar$lambda$1$0(boolean $active, float $pulse, float $progress, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        float radius = Size.getMinDimension-impl($this$Canvas.getSize-NH-jbRc()) * 0.38f;
        DrawScope.drawCircle-VaOC9Bg$default($this$Canvas, Color.copy-wmQWz5c$default(CastViolet, 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), radius, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 124, (Object) null);
        DrawScope.drawCircle-VaOC9Bg$default($this$Canvas, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), radius, 0L, 0.0f, new Stroke($this$Canvas.toPx-0680j_4(Dp.constructor-impl(3.0f)), 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 108, (Object) null);
        if ($active) {
            DrawScope.drawCircle-VaOC9Bg$default($this$Canvas, Color.copy-wmQWz5c$default(CastViolet, (1.0f - $pulse) * 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), radius * (0.8f + ($pulse * 0.55f)), 0L, 0.0f, new Stroke($this$Canvas.toPx-0680j_4(Dp.constructor-impl(1.0f)), 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 108, (Object) null);
        }
        if ($progress > 0.0f) {
            long j = CastViolet;
            float fCoerceIn = 360.0f * RangesKt.coerceIn($progress, 0.0f, 1.0f);
            long j2 = $this$Canvas.getCenter-F1C5BW0();
            long v1$iv$iv = Float.floatToRawIntBits(radius);
            long v2$iv$iv = Float.floatToRawIntBits(radius);
            long j3 = Offset.minus-MK-Hz9U(j2, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)));
            float width$iv = radius * 2.0f;
            float height$iv = radius * 2.0f;
            long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
            long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
            DrawScope.drawArc-yD3GUKo$default($this$Canvas, j, -90.0f, fCoerceIn, false, j3, Size.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, new Stroke($this$Canvas.toPx-0680j_4(Dp.constructor-impl(3.0f)), 0.0f, 0, 0, (PathEffect) null, 30, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 832, (Object) null);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1048588, startOffset = 7767, endOffset = 14423)
    @Composable
    private static final void CastRemoteControls(String animeName, int episodeNumber, CastPlaybackState state, boolean hasPrevious, boolean hasNext, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function1<? super Long, Unit> function3, Function1<? super Float, Unit> function4, Function0<Unit> function5, Function0<Unit> function6, Function1<? super Float, Unit> function7, Modifier modifier, Composer $composer, int $changed, int $changed1) {
        Object obj;
        Object obj2;
        float displayedPositionMs;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Composer $composer2 = $composer.startRestartGroup(1048588);
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(animeName) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(episodeNumber) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(hasPrevious) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(hasNext) ? 16384 : 8192;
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
        if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 67108864 : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 536870912 : 268435456;
        }
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer2.changedInstance(function5) ? 4 : 2;
        }
        if (($changed1 & 48) == 0) {
            $dirty1 |= $composer2.changedInstance(function6) ? 32 : 16;
        }
        if (($changed1 & 384) == 0) {
            $dirty1 |= $composer2.changedInstance(function7) ? 256 : 128;
        }
        if (($changed1 & 3072) == 0) {
            $dirty1 |= $composer2.changed(modifier) ? 2048 : 1024;
        }
        if ($composer2.shouldExecute((($dirty & 306783379) == 306783378 && ($dirty1 & 1171) == 1170) ? false : true, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1048588, $dirty, $dirty1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls (CastOverlay.kt:153)");
            }
            boolean enabled = state.getPhase().getCanControl();
            boolean seekEnabled = enabled && state.getSeekTargetMs() == null;
            boolean invalid$iv = $composer2.changed(state.getMediaKey());
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            MutableState scrub$delegate = (MutableState) obj;
            boolean invalid$iv2 = $composer2.changed(state.getMediaKey());
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            MutableState volume$delegate = (MutableState) obj2;
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(modifier, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28.0f))), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.065f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28.0f))), Dp.constructor-impl(12.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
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
            Modifier modifier$iv3 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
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
            TextKt.Text-Nvy7gAk("Episodio " + episodeNumber, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
            TextKt.Text-Nvy7gAk(animeName, (Modifier) null, CastMuted, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 384 | (14 & $dirty), 24960, 110586);
            $composer2.endNode();
            Modifier modifier$iv4 = BackgroundKt.background$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.getCircleShape()), Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(CastViolet), Color.box-impl(ColorKt.Color(4285102041L))}), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null);
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            String quality = state.getQuality();
            if (quality == null) {
                quality = "Auto";
            }
            TextKt.Text-Nvy7gAk(quality, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(12.0f), Dp.constructor-impl(6.0f)), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), $composer2, 432, 0, 131064);
            $composer2.endNode();
            $composer2.endNode();
            Float fCastRemoteControls$lambda$1 = CastRemoteControls$lambda$1(scrub$delegate);
            if (fCastRemoteControls$lambda$1 != null) {
                displayedPositionMs = fCastRemoteControls$lambda$1.floatValue();
            } else {
                displayedPositionMs = state.getDurationMs() > 0 ? state.getDisplayedPositionMs() / state.getDurationMs() : 0.0f;
            }
            float fraction = displayedPositionMs;
            Float fCastRemoteControls$lambda$2 = CastRemoteControls$lambda$1(scrub$delegate);
            long shown = fCastRemoteControls$lambda$2 != null ? (long) (fCastRemoteControls$lambda$2.floatValue() * state.getDurationMs()) : state.getDisplayedPositionMs();
            SliderState progressSlider = SliderKt.rememberSliderState(0.0f, 0, (ClosedFloatingPointRange) null, $composer2, 0, 7);
            progressSlider.setValue(RangesKt.coerceIn(fraction, 0.0f, 1.0f));
            Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer2, 48);
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv5);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            RowScope $this$CastRemoteControls_u24lambda_u246_u242 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(formatCastTime(shown), (Modifier) null, CastMuted, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelSmall(), $composer2, 384, 0, 131066);
            boolean z = seekEnabled && state.getDurationMs() > 0;
            SliderColors sliderColors = SliderDefaults.INSTANCE.colors-q0g_0yA(Color.Companion.getWhite-0d7_KjU(), CastViolet, 0L, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.13f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 3126, 6, 1012);
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default($this$CastRemoteControls_u24lambda_u246_u242, Modifier.Companion, 1.0f, false, 2, (Object) null), "cast-progress");
            SliderState sliderState = progressSlider;
            boolean invalid$iv3 = $composer2.changed(scrub$delegate);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (v1) -> {
                    return CastRemoteControls$lambda$6$2$0$0(r0, v1);
                };
                sliderState = sliderState;
                $composer2.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Function1 function8 = (Function1) obj3;
            Modifier modifier2 = modifierTestTag;
            boolean z2 = z;
            boolean invalid$iv4 = $composer2.changed(scrub$delegate) | (($dirty & 234881024) == 67108864) | (($dirty & 896) == 256 || (($dirty & 512) != 0 && $composer2.changedInstance(state)));
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                SliderState sliderState2 = sliderState;
                Object value$iv4 = () -> {
                    return CastRemoteControls$lambda$6$2$1$0(r0, r1, r2);
                };
                sliderState = sliderState2;
                function8 = function8;
                modifier2 = modifier2;
                z2 = z2;
                $composer2.updateRememberedValue(value$iv4);
                obj4 = value$iv4;
            } else {
                obj4 = it$iv4;
            }
            SliderKt.Slider(sliderState, function8, modifier2, z2, (Function0) obj4, sliderColors, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(243734168, true, (v1, v2, v3) -> {
                return CastRemoteControls$lambda$6$2$2(r9, v1, v2, v3);
            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-154978599, true, (v1, v2, v3) -> {
                return CastRemoteControls$lambda$6$2$3(r10, v1, v2, v3);
            }, $composer2, 54), $composer2, 113246208 | SliderState.$stable, 64);
            TextKt.Text-Nvy7gAk(state.getDurationMs() > 0 ? "−" + formatCastTime(RangesKt.coerceAtLeast(state.getDurationMs() - shown, 0L)) : "--:--", (Modifier) null, CastMuted, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelSmall(), $composer2, 384, 0, 131066);
            $composer2.endNode();
            Modifier modifier$iv6 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceEvenly();
            MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv3, $composer2, 54);
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv6);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope = RowScopeInstance.INSTANCE;
            CastRoundButton(SkipPreviousKt.getSkipPrevious(Icons.Rounded.INSTANCE), "Episodio anterior", (enabled || state.isFinished()) && hasPrevious, function5, $composer2, 48 | (7168 & ($dirty1 << 9)));
            ImageVector replay10 = Replay10Kt.getReplay10(Icons.Rounded.INSTANCE);
            String str = "Retroceder 10 segundos";
            boolean z3 = seekEnabled;
            boolean invalid$iv5 = (($dirty & 234881024) == 67108864) | (($dirty & 896) == 256 || (($dirty & 512) != 0 && $composer2.changedInstance(state)));
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = () -> {
                    return CastRemoteControls$lambda$6$3$0$0(r0, r1);
                };
                replay10 = replay10;
                str = "Retroceder 10 segundos";
                z3 = z3;
                $composer2.updateRememberedValue(value$iv5);
                obj5 = value$iv5;
            } else {
                obj5 = it$iv5;
            }
            CastRoundButton(replay10, str, z3, (Function0) obj5, $composer2, 48);
            IconButtonKt.FilledIconButton(state.isPlaying() ? function1 : function0, TestTagKt.testTag(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(64.0f)), "cast-play-pause"), enabled, (Shape) null, IconButtonDefaults.INSTANCE.filledIconButtonColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.13f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, $composer2, 25014, 8), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1463556482, true, (v2, v3) -> {
                return CastRemoteControls$lambda$6$3$1(r8, r9, v2, v3);
            }, $composer2, 54), $composer2, 1572912, 40);
            ImageVector forward10 = Forward10Kt.getForward10(Icons.Rounded.INSTANCE);
            String str2 = "Adelantar 10 segundos";
            boolean z4 = seekEnabled;
            boolean invalid$iv6 = (($dirty & 234881024) == 67108864) | (($dirty & 896) == 256 || (($dirty & 512) != 0 && $composer2.changedInstance(state)));
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = () -> {
                    return CastRemoteControls$lambda$6$3$2$0(r0, r1);
                };
                forward10 = forward10;
                str2 = "Adelantar 10 segundos";
                z4 = z4;
                $composer2.updateRememberedValue(value$iv6);
                obj6 = value$iv6;
            } else {
                obj6 = it$iv6;
            }
            CastRoundButton(forward10, str2, z4, (Function0) obj6, $composer2, 48);
            CastRoundButton(SkipNextKt.getSkipNext(Icons.Rounded.INSTANCE), "Episodio siguiente", (enabled || state.isFinished()) && hasNext, function6, $composer2, 48 | (7168 & ($dirty1 << 6)));
            $composer2.endNode();
            Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceBetween();
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv4, $composer2, 54);
            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv7);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, Integer.valueOf(compositeKeyHash$iv$iv7), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            Shape circleShape = RoundedCornerShapeKt.getCircleShape();
            BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.textButtonColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, $composer2, 24630, 12);
            boolean invalid$iv7 = (($dirty & 234881024) == 67108864) | (($dirty & 896) == 256 || (($dirty & 512) != 0 && $composer2.changedInstance(state)));
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = () -> {
                    return CastRemoteControls$lambda$6$4$0$0(r0, r1);
                };
                $composer2.updateRememberedValue(value$iv7);
                obj7 = value$iv7;
            } else {
                obj7 = it$iv7;
            }
            ButtonKt.TextButton((Function0) obj7, (Modifier) null, seekEnabled, circleShape, buttonColors, (ButtonElevation) null, borderStroke, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1738857764, true, (v1, v2, v3) -> {
                return CastRemoteControls$lambda$6$4$1(r11, v1, v2, v3);
            }, $composer2, 54), $composer2, 806879232, 418);
            Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.Companion, "cast-stop");
            Shape circleShape2 = RoundedCornerShapeKt.getCircleShape();
            BorderStroke borderStroke2 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(CastViolet, 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
            ButtonColors buttonColors2 = ButtonDefaults.INSTANCE.textButtonColors-ro_MJ88(Color.copy-wmQWz5c$default(CastViolet, 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer2, 24582, 14);
            ComposableSingletons$CastOverlayKt composableSingletons$CastOverlayKt = ComposableSingletons$CastOverlayKt.INSTANCE;
            ButtonKt.TextButton(function2, modifierTestTag2, false, circleShape2, buttonColors2, (ButtonElevation) null, borderStroke2, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$CastOverlayKt.f70lambda$638550189, $composer2, 806879280 | (14 & ($dirty >> 21)), 420);
            $composer2.endNode();
            if (state.getVolume() != null) {
                $composer2.startReplaceGroup(-1015530638);
                SliderState volumeSlider = SliderKt.rememberSliderState(0.0f, 0, (ClosedFloatingPointRange) null, $composer2, 0, 7);
                Float fCastRemoteControls$lambda$4 = CastRemoteControls$lambda$4(volume$delegate);
                volumeSlider.setValue(fCastRemoteControls$lambda$4 != null ? fCastRemoteControls$lambda$4.floatValue() : state.getVolume().floatValue());
                Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
                Modifier modifier$iv8 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv5, $composer2, 48);
                int compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv8);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, Integer.valueOf(compositeKeyHash$iv$iv8), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                RowScope $this$CastRemoteControls_u24lambda_u246_u245 = RowScopeInstance.INSTANCE;
                IconKt.Icon-ww6aTOc(VolumeUpKt.getVolumeUp(Icons.AutoMirrored.Rounded.INSTANCE), "Volumen del televisor", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), CastMuted, $composer2, 3504, 0);
                Modifier modifierTestTag3 = TestTagKt.testTag(RowScope.weight$default($this$CastRemoteControls_u24lambda_u246_u245, Modifier.Companion, 1.0f, false, 2, (Object) null), "cast-volume");
                SliderColors sliderColors2 = SliderDefaults.INSTANCE.colors-q0g_0yA(Color.Companion.getWhite-0d7_KjU(), CastViolet, 0L, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.13f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 3126, 6, 1012);
                SliderState sliderState3 = volumeSlider;
                boolean invalid$iv8 = $composer2.changed(volume$delegate) | (($dirty1 & 896) == 256);
                Object it$iv8 = $composer2.rememberedValue();
                if (invalid$iv8 || it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv8 = (v2) -> {
                        return CastRemoteControls$lambda$6$5$0$0(r0, r1, v2);
                    };
                    sliderState3 = sliderState3;
                    $composer2.updateRememberedValue(value$iv8);
                    obj8 = value$iv8;
                } else {
                    obj8 = it$iv8;
                }
                Function1 function9 = (Function1) obj8;
                Modifier modifier3 = modifierTestTag3;
                boolean z5 = enabled;
                boolean invalid$iv9 = $composer2.changed(volume$delegate) | (($dirty & 1879048192) == 536870912);
                Object it$iv9 = $composer2.rememberedValue();
                if (invalid$iv9 || it$iv9 == Composer.Companion.getEmpty()) {
                    SliderState sliderState4 = sliderState3;
                    Object value$iv9 = () -> {
                        return CastRemoteControls$lambda$6$5$1$0(r0, r1);
                    };
                    sliderState3 = sliderState4;
                    function9 = function9;
                    modifier3 = modifier3;
                    z5 = z5;
                    $composer2.updateRememberedValue(value$iv9);
                    obj9 = value$iv9;
                } else {
                    obj9 = it$iv9;
                }
                SliderKt.Slider(sliderState3, function9, modifier3, z5, (Function0) obj9, sliderColors2, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1061217860, true, (v1, v2, v3) -> {
                    return CastRemoteControls$lambda$6$5$2(r9, v1, v2, v3);
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-532977411, true, (v1, v2, v3) -> {
                    return CastRemoteControls$lambda$6$5$3(r10, v1, v2, v3);
                }, $composer2, 54), $composer2, 113246208 | SliderState.$stable, 64);
                Float fCastRemoteControls$lambda$5 = CastRemoteControls$lambda$4(volume$delegate);
                TextKt.Text-Nvy7gAk(String.valueOf((int) ((fCastRemoteControls$lambda$5 != null ? fCastRemoteControls$lambda$5.floatValue() : state.getVolume().floatValue()) * 100.0f)), (Modifier) null, CastMuted, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getLabelMedium(), $composer2, 384, 0, 131066);
                $composer2.endNode();
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1014594624);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v16, v17) -> {
                return CastRemoteControls$lambda$7(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, v16, v17);
            });
        }
    }

    private static final Float CastRemoteControls$lambda$1(MutableState<Float> mutableState) {
        return (Float) ((State) mutableState).getValue();
    }

    private static final Float CastRemoteControls$lambda$4(MutableState<Float> mutableState) {
        return (Float) ((State) mutableState).getValue();
    }

    private static final Unit CastRemoteControls$lambda$6$2$0$0(MutableState $scrub$delegate, float it) {
        $scrub$delegate.setValue(Float.valueOf(it));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 243734168, startOffset = 10020, endOffset = 10052)
    @Composable
    private static final Unit CastRemoteControls$lambda$6$2$2(boolean $seekEnabled, SliderState it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(it, "it");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(243734168, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls.<anonymous>.<anonymous>.<anonymous> (CastOverlay.kt:179)");
            }
            CastSliderThumb($seekEnabled, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -154978599, startOffset = 10062, endOffset = 10098)
    @Composable
    private static final Unit CastRemoteControls$lambda$6$2$3(boolean $seekEnabled, SliderState it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(it, "it");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer.changed(it) : $composer.changedInstance(it) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-154978599, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls.<anonymous>.<anonymous>.<anonymous> (CastOverlay.kt:179)");
            }
            CastSliderTrack(it, $seekEnabled, $composer, SliderState.$stable | (14 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit CastRemoteControls$lambda$6$2$1$0(MutableState $scrub$delegate, Function1 $onSeek, CastPlaybackState $state) {
        Float fCastRemoteControls$lambda$1 = CastRemoteControls$lambda$1($scrub$delegate);
        if (fCastRemoteControls$lambda$1 != null) {
            float it = fCastRemoteControls$lambda$1.floatValue();
            $onSeek.invoke(Long.valueOf((long) (it * $state.getDurationMs())));
        }
        $scrub$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final Unit CastRemoteControls$lambda$6$3$0$0(Function1 $onSeek, CastPlaybackState $state) {
        $onSeek.invoke(Long.valueOf(RangesKt.coerceAtLeast($state.getDisplayedPositionMs() - 10000, 0L)));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1463556482, startOffset = 11473, endOffset = 11903)
    @Composable
    private static final Unit CastRemoteControls$lambda$6$3$1(boolean $enabled, CastPlaybackState $state, Composer $composer, int $changed) {
        ImageVector pause;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1463556482, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls.<anonymous>.<anonymous>.<anonymous> (CastOverlay.kt:192)");
            }
            if ((!$enabled && !$state.isFinished()) || $state.getSeekTargetMs() != null) {
                $composer.startReplaceGroup(-2023470667);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28.0f)), CastViolet, Dp.constructor-impl(3.0f), 0L, 0, 0.0f, $composer, 438, 56);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-2023467042);
                if ($state.isFinished()) {
                    pause = CheckKt.getCheck(Icons.Rounded.INSTANCE);
                } else {
                    pause = $state.isPlaying() ? PauseKt.getPause(Icons.Rounded.INSTANCE) : PlayArrowKt.getPlayArrow(Icons.Rounded.INSTANCE);
                }
                IconKt.Icon-ww6aTOc(pause, $state.isPlaying() ? "Pausar" : "Reproducir", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(38.0f)), 0L, $composer, 384, 8);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit CastRemoteControls$lambda$6$3$2$0(Function1 $onSeek, CastPlaybackState $state) {
        $onSeek.invoke(Long.valueOf($state.getDisplayedPositionMs() + 10000));
        return Unit.INSTANCE;
    }

    private static final Unit CastRemoteControls$lambda$6$4$0$0(Function1 $onSeek, CastPlaybackState $state) {
        $onSeek.invoke(Long.valueOf($state.getDisplayedPositionMs() + 85000));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1738857764, startOffset = 12653, endOffset = 12879)
    @Composable
    private static final Unit CastRemoteControls$lambda$6$4$1(boolean $seekEnabled, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1738857764, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls.<anonymous>.<anonymous>.<anonymous> (CastOverlay.kt:203)");
            }
            IconKt.Icon-ww6aTOc(FastForwardKt.getFastForward(Icons.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), $composer, 6);
            TextKt.Text-Nvy7gAk("Saltar intro", (Modifier) null, $seekEnabled ? Color.Companion.getWhite-0d7_KjU() : CastMuted, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 6, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit CastRemoteControls$lambda$6$5$0$0(Function1 $onVolumeChanging, MutableState $volume$delegate, float it) {
        $volume$delegate.setValue(Float.valueOf(it));
        if ($onVolumeChanging != null) {
            $onVolumeChanging.invoke(Float.valueOf(it));
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1061217860, startOffset = 13938, endOffset = 13966)
    @Composable
    private static final Unit CastRemoteControls$lambda$6$5$2(boolean $enabled, SliderState it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(it, "it");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1061217860, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls.<anonymous>.<anonymous>.<anonymous> (CastOverlay.kt:221)");
            }
            CastSliderThumb($enabled, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -532977411, startOffset = 13976, endOffset = 14008)
    @Composable
    private static final Unit CastRemoteControls$lambda$6$5$3(boolean $enabled, SliderState it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(it, "it");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer.changed(it) : $composer.changedInstance(it) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-532977411, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastRemoteControls.<anonymous>.<anonymous>.<anonymous> (CastOverlay.kt:221)");
            }
            CastSliderTrack(it, $enabled, $composer, SliderState.$stable | (14 & $dirty));
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit CastRemoteControls$lambda$6$5$1$0(Function1 $onVolume, MutableState $volume$delegate) {
        Float fCastRemoteControls$lambda$4 = CastRemoteControls$lambda$4($volume$delegate);
        if (fCastRemoteControls$lambda$4 != null) {
            $onVolume.invoke(fCastRemoteControls$lambda$4);
        }
        $volume$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -846633490, startOffset = 14445, endOffset = 14593)
    @Composable
    private static final void CastSliderThumb(boolean enabled, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-846633490);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(enabled) ? 4 : 2;
        }
        if ($composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-846633490, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastSliderThumb (CastOverlay.kt:231)");
            }
            BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), enabled ? 1.0f : 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v2, v3) -> {
                return CastSliderThumb$lambda$0(r1, r2, v2, v3);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -26142283, startOffset = 14655, endOffset = 15042)
    @Composable
    private static final void CastSliderTrack(SliderState state, boolean enabled, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-26142283);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(state) : $composer2.changedInstance(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(enabled) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-26142283, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastSliderTrack (CastOverlay.kt:237)");
            }
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(3.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.13f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.Companion, RangesKt.coerceIn(state.getValue(), 0.0f, 1.0f)), 0.0f, 1, (Object) null);
            Brush.Companion companion = Brush.Companion;
            Color[] colorArr = new Color[2];
            colorArr[0] = Color.box-impl(Color.copy-wmQWz5c$default(CastViolet, enabled ? 1.0f : 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
            colorArr[1] = Color.box-impl(ColorKt.Color(4287595235L));
            BoxKt.Box(BackgroundKt.background$default(modifierFillMaxHeight$default, Brush.Companion.horizontalGradient-8A-3gB4$default(companion, CollectionsKt.listOf(colorArr), 0.0f, 0.0f, 0, 14, (Object) null), (Shape) null, 0.0f, 6, (Object) null), $composer2, 0);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return CastSliderTrack$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1678284966, startOffset = 15064, endOffset = 15429)
    @Composable
    private static final void CastRoundButton(ImageVector icon, String label, boolean enabled, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1678284966);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(enabled) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1678284966, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastRoundButton (CastOverlay.kt:245)");
            }
            IconButtonKt.IconButton(function0, BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape()), enabled, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableLambdaKt.rememberComposableLambda(741876600, true, (v3, v4) -> {
                return CastRoundButton$lambda$0(r8, r9, r10, v3, v4);
            }, $composer2, 54), $composer2, 1572864 | (14 & ($dirty >> 9)) | (896 & $dirty), 56);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return CastRoundButton$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 741876600, startOffset = 15300, endOffset = 15427)
    @Composable
    private static final Unit CastRoundButton$lambda$0(boolean $enabled, ImageVector $icon, String $label, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(741876600, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.player.components.CastRoundButton.<anonymous> (CastOverlay.kt:247)");
            }
            IconKt.Icon-ww6aTOc($icon, $label, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(25.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), $enabled ? 1.0f : 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static String formatCastTime(long ms) {
        long seconds = RangesKt.coerceAtLeast(ms, 0L) / 1000;
        long minutes = seconds / 60;
        String secondText = StringsKt.padStart(String.valueOf(seconds % 60), 2, '0');
        if (minutes < 60) {
            return StringsKt.padStart(String.valueOf(minutes), 2, '0') + ":" + secondText;
        }
        long j = minutes / 60;
        return j + ":" + j + ":" + StringsKt.padStart(String.valueOf(minutes % 60), 2, '0');
    }
}
