/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.animation.SingleValueAnimationKt
 *  androidx.compose.animation.core.AnimationSpec
 *  androidx.compose.animation.core.AnimationSpecKt
 *  androidx.compose.foundation.BackgroundKt
 *  androidx.compose.foundation.BorderKt
 *  androidx.compose.foundation.ClickableKt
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
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.filled.DesktopWindowsKt
 *  androidx.compose.material.icons.filled.DevicesKt
 *  androidx.compose.material.icons.filled.PhoneAndroidKt
 *  androidx.compose.material.icons.filled.RefreshKt
 *  androidx.compose.material.icons.filled.StarsKt
 *  androidx.compose.material3.IconKt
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
 *  androidx.compose.ui.draw.ClipKt
 *  androidx.compose.ui.draw.ShadowKt
 *  androidx.compose.ui.graphics.Brush
 *  androidx.compose.ui.graphics.Brush$Companion
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextAlign
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DesktopWindowsKt;
import androidx.compose.material.icons.filled.DevicesKt;
import androidx.compose.material.icons.filled.PhoneAndroidKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material.icons.filled.StarsKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumDevice;
import com.darkdeveloper.kawaiianimes.domain.model.PremiumSessionStatus;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopScreenModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.DesktopShapes;
import com.darkdeveloper.kawaiianimes.ui.profile.DeviceRow;
import com.darkdeveloper.kawaiianimes.ui.profile.DevicesCursor;
import com.darkdeveloper.kawaiianimes.ui.profile.DevicesLogic;
import com.darkdeveloper.kawaiianimes.ui.profile.PremiumSessionUiState;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001au\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H\u0001b\u0002\b\u0018b\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u00a2\u0006\u0002\u0010\u0017\u001aQ\u0010\u001c\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020\u00122\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u0011H\u0003b\u0002\b\u0018b\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u00a2\u0006\u0002\u0010!\u001aE\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020$2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H\u0003b\u0002\b\u0018b\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u00a2\u0006\u0002\u0010'\u001aW\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H\u0003b\u0002\b\u0018b\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u00a2\u0006\u0004\b.\u0010/\u001aS\u00100\u001a\u00020\t2\u0006\u0010#\u001a\u00020$2\u0006\u00101\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00142\f\u00102\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H\u0003b\u0002\b\u0018b\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u00a2\u0006\u0002\u00103\u001aW\u00104\u001a\u00020\t2\u0006\u0010)\u001a\u00020*2\u0006\u00105\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u00142\u0006\u00107\u001a\u000208H\u0003b\u0002\b\u0018b\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u00a2\u0006\u0004\b9\u0010:\u001a\u0010\u0010;\u001a\u00020,2\u0006\u0010<\u001a\u00020*H\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\u00a8\u0006=\u00b2\u0006\n\u0010>\u001a\u00020\u0001X\u008a\u0084\u0002\u00b2\u0006\n\u00105\u001a\u00020\u0001X\u008a\u0084\u0002\u00b2\u0006\n\u0010>\u001a\u00020\u0001X\u008a\u0084\u0002\u00b2\u0006\n\u0010>\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2={"Gold", "Landroidx/compose/ui/graphics/Color;", "J", "Danger", "Online", "PanelWidth", "Landroidx/compose/ui/unit/Dp;", "F", "PremiumDevicesModal", "", "visible", "", "state", "Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState;", "cursor", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DevicesCursor;", "onPick", "Lkotlin/Function1;", "", "onConfirm", "Lkotlin/Function0;", "onCancelConfirm", "onDismiss", "(ZLcom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState;Lcom/darkdeveloper/kawaiianimes/ui/profile/DevicesCursor;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DevicesList", "rows", "", "Lcom/darkdeveloper/kawaiianimes/ui/profile/DeviceRow;", "focused", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/PremiumSessionUiState;Ljava/util/List;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "DeviceCard", "device", "Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;", "busy", "onClick", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ActionRow", "label", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "accent", "ActionRow-T042LqI", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ConfirmRevoke", "confirmFocused", "onCancel", "(Lcom/darkdeveloper/kawaiianimes/domain/model/PremiumDevice;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ConfirmButton", "background", "enabled", "modifier", "Landroidx/compose/ui/Modifier;", "ConfirmButton-8V94_ZQ", "(Ljava/lang/String;JZZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "platformIcon", "platform", "KawaiiAnimesKMP:composeApp", "ring"})
@SourceDebugExtension(value={"SMAP\nPremiumDevicesModal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PremiumDevicesModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/PremiumDevicesModalKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,233:1\n1047#2,6:234\n1047#2,6:388\n1047#2,6:394\n1047#2,6:400\n1047#2,6:414\n1047#2,6:533\n1047#2,6:682\n1047#2,6:728\n142#3:240\n142#3:274\n142#3:306\n142#3:311\n142#3:347\n142#3:352\n142#3:412\n142#3:413\n142#3:420\n142#3:421\n142#3:450\n142#3:451\n142#3:483\n142#3:517\n142#3:526\n142#3:531\n142#3:532\n142#3:539\n142#3:540\n142#3:569\n142#3:574\n142#3:603\n142#3:635\n142#3:640\n142#3:680\n142#3:681\n142#3:688\n142#3:689\n142#3:726\n142#3:727\n142#3:734\n142#3:735\n142#3:771\n99#4:241\n95#4,10:242\n106#4:351\n99#4,6:422\n99#4:484\n95#4,10:485\n106#4:521\n106#4:530\n99#4,6:541\n106#4:573\n99#4:641\n97#4,8:642\n106#4:675\n99#4,6:690\n106#4:721\n81#5,6:252\n88#5,6:267\n81#5,6:284\n88#5,6:299\n96#5:309\n81#5,6:321\n88#5,6:336\n96#5:345\n96#5:350\n81#5,6:364\n88#5,6:379\n96#5:409\n81#5,6:428\n88#5,6:443\n81#5,6:461\n88#5,6:476\n81#5,6:495\n88#5,6:510\n96#5:520\n96#5:524\n96#5:529\n81#5,6:547\n88#5,6:562\n96#5:572\n81#5,6:581\n88#5,6:596\n81#5,6:613\n88#5,6:628\n96#5:638\n81#5,6:650\n88#5,6:665\n96#5:674\n96#5:678\n81#5,6:696\n88#5,6:711\n96#5:720\n81#5,6:745\n88#5,6:760\n96#5:769\n402#6,9:258\n411#6:273\n402#6,9:290\n411#6:305\n412#6,2:307\n402#6,9:327\n411#6,3:342\n412#6,2:348\n402#6,9:370\n411#6:385\n412#6,2:407\n402#6,9:434\n411#6:449\n402#6,9:467\n411#6:482\n402#6,9:501\n411#6:516\n412#6,2:518\n412#6,2:522\n412#6,2:527\n402#6,9:553\n411#6:568\n412#6,2:570\n402#6,9:587\n411#6:602\n402#6,9:619\n411#6:634\n412#6,2:636\n402#6,9:656\n411#6,3:671\n412#6,2:676\n402#6,9:702\n411#6,3:717\n402#6,9:751\n411#6,3:766\n70#7:275\n68#7,8:276\n77#7:310\n70#7:604\n68#7,8:605\n77#7:639\n87#8:312\n85#8,8:313\n94#8:346\n87#8:353\n83#8,10:354\n94#8:410\n87#8:452\n85#8,8:453\n94#8:525\n87#8,6:575\n94#8:679\n87#8:736\n85#8,8:737\n94#8:770\n2208#9,2:386\n2210#9:406\n1#10:411\n85#11:722\n85#11:723\n85#11:724\n85#11:725\n*S KotlinDebug\n*F\n+ 1 PremiumDevicesModal.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/PremiumDevicesModalKt\n*L\n64#1:234,6\n107#1:388,6\n108#1:394,6\n109#1:400,6\n127#1:414,6\n181#1:533,6\n216#1:682,6\n73#1:728,6\n89#1:240\n90#1:274\n91#1:306\n93#1:311\n97#1:347\n104#1:352\n118#1:412\n126#1:413\n128#1:420\n129#1:421\n132#1:450\n133#1:451\n134#1:483\n150#1:517\n165#1:526\n173#1:531\n180#1:532\n182#1:539\n183#1:540\n186#1:569\n193#1:574\n194#1:603\n195#1:635\n200#1:640\n209#1:680\n215#1:681\n217#1:688\n218#1:689\n69#1:726\n72#1:727\n74#1:734\n75#1:735\n52#1:771\n89#1:241\n89#1:242,10\n89#1:351\n121#1:422,6\n134#1:484\n134#1:485,10\n134#1:521\n121#1:530\n175#1:541,6\n175#1:573\n200#1:641\n200#1:642,8\n200#1:675\n211#1:690,6\n211#1:721\n89#1:252,6\n89#1:267,6\n90#1:284,6\n90#1:299,6\n90#1:309\n93#1:321,6\n93#1:336,6\n93#1:345\n89#1:350\n104#1:364,6\n104#1:379,6\n104#1:409\n121#1:428,6\n121#1:443,6\n133#1:461,6\n133#1:476,6\n134#1:495,6\n134#1:510,6\n134#1:520\n133#1:524\n121#1:529\n175#1:547,6\n175#1:562,6\n175#1:572\n193#1:581,6\n193#1:596,6\n194#1:613,6\n194#1:628,6\n194#1:638\n200#1:650,6\n200#1:665,6\n200#1:674\n193#1:678\n211#1:696,6\n211#1:711,6\n211#1:720\n66#1:745,6\n66#1:760,6\n66#1:769\n89#1:258,9\n89#1:273\n90#1:290,9\n90#1:305\n90#1:307,2\n93#1:327,9\n93#1:342,3\n89#1:348,2\n104#1:370,9\n104#1:385\n104#1:407,2\n121#1:434,9\n121#1:449\n133#1:467,9\n133#1:482\n134#1:501,9\n134#1:516\n134#1:518,2\n133#1:522,2\n121#1:527,2\n175#1:553,9\n175#1:568\n175#1:570,2\n193#1:587,9\n193#1:602\n194#1:619,9\n194#1:634\n194#1:636,2\n200#1:656,9\n200#1:671,3\n193#1:676,2\n211#1:702,9\n211#1:717,3\n66#1:751,9\n66#1:766,3\n90#1:275\n90#1:276,8\n90#1:310\n194#1:604\n194#1:605,8\n194#1:639\n93#1:312\n93#1:313,8\n93#1:346\n104#1:353\n104#1:354,10\n104#1:410\n133#1:452\n133#1:453,8\n133#1:525\n193#1:575,6\n193#1:679\n66#1:736\n66#1:737,8\n66#1:770\n105#1:386,2\n105#1:406\n119#1:722\n120#1:723\n174#1:724\n210#1:725\n*E\n"})
public final class PremiumDevicesModalKt {
    private static final long Gold = ColorKt.Color((long)4294951175L);
    private static final long Danger = ColorKt.Color((long)4293874512L);
    private static final long Online = ColorKt.Color((long)4284922730L);
    private static final float PanelWidth = Dp.constructor-impl((float)480.0f);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1903840163, startOffset=2440, endOffset=3762)
    public static final void PremiumDevicesModal(boolean visible, PremiumSessionUiState state2, DevicesCursor cursor, Function1<? super Integer, Unit> onPick, Function0<Unit> onConfirm, Function0<Unit> onCancelConfirm, Function0<Unit> onDismiss, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter((Object)state2, (String)"state");
        Intrinsics.checkNotNullParameter((Object)cursor, (String)"cursor");
        Intrinsics.checkNotNullParameter(onPick, (String)"onPick");
        Intrinsics.checkNotNullParameter(onConfirm, (String)"onConfirm");
        Intrinsics.checkNotNullParameter(onCancelConfirm, (String)"onCancelConfirm");
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        $composer = $composer.startRestartGroup(1903840163);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(visible) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= (($changed & 0x200) == 0 ? $composer.changed((Object)cursor) : $composer.changedInstance((Object)cursor)) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onPick) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onConfirm) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onCancelConfirm) ? 131072 : 65536;
        }
        if (($changed & 0x180000) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 0x100000 : 524288;
        }
        if ($composer.shouldExecute(($dirty & 0x92493) != 599186, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1903840163, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.PremiumDevicesModal (PremiumDevicesModal.kt:62)");
            }
            boolean bl = visible;
            Composer composer = $composer;
            boolean invalid$iv = (($dirty & 0x70) == 32 || ($dirty & 0x40) != 0 && $composer.changedInstance((Object)state2)) | ($dirty & 0x380000) == 0x100000;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                invalid$iv = bl;
                it$iv = () -> PremiumDevicesModalKt.PremiumDevicesModal$lambda$0$0(state2, onDismiss);
                bl = invalid$iv;
                Object value$iv = it$iv;
                $this$cache$iv.updateRememberedValue(value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            composer = (Function0)object;
            DesktopScreenModalKt.ModalScrim(bl, (Function0<Unit>)composer, SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Function2<? super Composer, ? super Integer, Unit>)((Function2)ComposableLambdaKt.rememberComposableLambda((int)1116699994, (boolean)true, (arg_0, arg_1) -> PremiumDevicesModalKt.PremiumDevicesModal$lambda$1(state2, cursor, onConfirm, onCancelConfirm, onPick, arg_0, arg_1), (Composer)$composer, (int)54)), $composer, 0xD80 | 0xE & $dirty, 0);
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
            boolean bl;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumDevicesModalKt.PremiumDevicesModal$lambda$2(bl, (PremiumSessionUiState)var1_1, (DevicesCursor)var2_2, (Function1)var3_3, onConfirm, onCancelConfirm, onDismiss, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1920474577, startOffset=3784, endOffset=5555)
    private static final void DevicesList(PremiumSessionUiState state2, List<? extends DeviceRow> rows, int focused, Function1<? super Integer, Unit> onPick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-1920474577);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)state2) : $composer.changedInstance((Object)state2)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed(rows) : $composer.changedInstance(rows)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(focused) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onPick) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            void verticalArrangement$iv;
            void verticalArrangement$iv2;
            Function0 $composer2;
            Modifier measurePolicy$iv$iv;
            void factory$iv$iv$iv;
            void modifier$iv$iv;
            void contentAlignment$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1920474577, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.DevicesList (PremiumDevicesModal.kt:87)");
            }
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            Object object = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            Object localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv2;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$DevicesList_u24lambda_u240 = (RowScope)RowScopeInstance.INSTANCE;
            Modifier compositeKeyHash$iv$iv22 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)52.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Gold, (float)0.18f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            localMap$iv$iv = Alignment.Companion.getCenter();
            void $composer$iv3 = $composer3;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Function0 $composer$iv4 = $composer$iv$iv$iv2;
            void var48_42 = $composer$iv4;
            BoxScope cfr_ignored_0 = (BoxScope)BoxScopeInstance.INSTANCE;
            materialized$iv$iv2 = StarsKt.getStars((Icons.Filled)Icons.INSTANCE.getDefault());
            long l = Gold;
            measurePolicy$iv$iv = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)28.0f));
            IconKt.Icon-ww6aTOc((ImageVector)materialized$iv$iv2, null, (Modifier)measurePolicy$iv$iv, (long)l, (Composer)$composer2, (int)3504, (int)0);
            $composer$iv$iv$iv2.endNode();
            materialized$iv$iv2 = RowScope.weight$default((RowScope)$this$DevicesList_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            measurePolicy$iv$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2.0f));
            $composer$iv = $composer3;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            measurePolicy$iv2 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv2, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            $composer$iv$iv2 = $composer$iv;
            compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            $composer$iv4 = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer2 = $composer$iv4 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_1 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"Tus dispositivos Premium", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)21), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
            PremiumSessionStatus premiumSessionStatus = state2.getStatus();
            TextKt.Text-Nvy7gAk((String)("Hasta " + (premiumSessionStatus != null ? premiumSessionStatus.getLimit() : 2) + " dispositivos en la misma conexi\u00f3n"), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.6f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)24960, (int)0, (int)262122);
            $composer$iv$iv$iv2.endNode();
            if (state2.getLoading()) {
                $composer3.startReplaceGroup(218272111);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)22.0f)), (long)Gold, (float)Dp.constructor-impl((float)2.0f), (long)0L, (int)0, (float)0.0f, (Composer)$composer3, (int)438, (int)56);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-1823410737);
                $composer3.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            TextKt.Text-Nvy7gAk((String)"Si inicias sesi\u00f3n desde otra red, se cierran las sesiones anteriores.", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)12), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)24966, (int)0, (int)262122);
            $this$DevicesList_u24lambda_u240 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            $composer$iv = $composer;
            modifier$iv = (Modifier)Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv2, (Composer)$composer$iv, (int)6);
            $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 compositeKeyHash$iv$iv32 = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv3;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv3);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_2 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            $composer3.startReplaceGroup(-1864590401);
            Iterable $this$forEachIndexed$iv = rows;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                long l2;
                void value$iv22;
                void invalid$iv2;
                Function0 value$iv22;
                Object it$iv;
                void $this$cache$iv;
                void row;
                if (($composer$iv$iv$iv = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                localMap$iv$iv = (DeviceRow)item$iv;
                int index = $composer$iv$iv$iv;
                $composer$iv$iv$iv = row;
                if ($composer$iv$iv$iv instanceof DeviceRow.Device) {
                    Object object2;
                    $composer3.startReplaceGroup(460842449);
                    Object object3 = ((DeviceRow.Device)row).getDevice();
                    boolean bl = focused == index;
                    boolean bl2 = state2.getLoading();
                    row = $composer3;
                    boolean invalid$iv2 = ($dirty & 0x1C00) == 2048 | $composer.changed(index);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                        boolean bl3 = bl2;
                        invalid$iv2 = bl;
                        it$iv = object3;
                        Function0 function03 = () -> PremiumDevicesModalKt.DevicesList$lambda$1$0$0$0(onPick, index);
                        object3 = it$iv;
                        bl = invalid$iv2;
                        bl2 = bl3;
                        Function0 value$iv22 = function03;
                        $this$cache$iv.updateRememberedValue((Object)value$iv22);
                        object2 = value$iv22;
                    } else {
                        object2 = it$iv;
                    }
                    value$iv22 = (Function0)object2;
                    PremiumDevicesModalKt.DeviceCard((PremiumDevice)object3, bl, bl2, (Function0<Unit>)value$iv22, (Composer)$composer3, PremiumDevice.$stable);
                    $composer3.endReplaceGroup();
                    continue;
                }
                if (Intrinsics.areEqual((Object)invalid$iv2, (Object)DeviceRow.ActivateHere.INSTANCE)) {
                    Object object4;
                    $composer3.startReplaceGroup(460846211);
                    Object object5 = "Usar Premium en este dispositivo";
                    ImageVector imageVector = StarsKt.getStars((Icons.Filled)Icons.INSTANCE.getDefault());
                    long l3 = Gold;
                    boolean bl = focused == value$iv22;
                    boolean bl4 = state2.getLoading();
                    $this$cache$iv = $composer3;
                    boolean invalid$iv32 = ($dirty & 0x1C00) == 2048 | $composer.changed((int)value$iv22);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv32 || it$iv == Composer.Companion.getEmpty()) {
                        boolean bl5 = bl4;
                        boolean bl6 = bl;
                        l2 = l3;
                        ImageVector invalid$iv32 = imageVector;
                        it$iv = object5;
                        Function0 value$iv22 = () -> PremiumDevicesModalKt.DevicesList$lambda$1$0$1$0(onPick, (int)value$iv22);
                        object5 = it$iv;
                        imageVector = invalid$iv32;
                        l3 = l2;
                        bl = bl6;
                        bl4 = bl5;
                        $this$cache$iv.updateRememberedValue((Object)value$iv22);
                        object4 = value$iv22;
                    } else {
                        object4 = it$iv;
                    }
                    value$iv22 = (Function0)object4;
                    PremiumDevicesModalKt.ActionRow-T042LqI((String)object5, imageVector, l3, bl, bl4, (Function0<Unit>)value$iv22, (Composer)$composer3, 390);
                    $composer3.endReplaceGroup();
                    continue;
                }
                if (Intrinsics.areEqual((Object)invalid$iv2, (Object)DeviceRow.Refresh.INSTANCE)) {
                    Object object6;
                    $composer3.startReplaceGroup(460851350);
                    Object object7 = "Actualizar";
                    ImageVector imageVector = RefreshKt.getRefresh((Icons.Filled)Icons.INSTANCE.getDefault());
                    long l4 = Color.Companion.getWhite-0d7_KjU();
                    boolean bl = focused == value$iv22;
                    boolean bl7 = state2.getLoading();
                    $this$cache$iv = $composer3;
                    boolean invalid$iv4 = ($dirty & 0x1C00) == 2048 | $composer.changed((int)value$iv22);
                    it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv4 || it$iv == Composer.Companion.getEmpty()) {
                        boolean bl8 = bl7;
                        boolean bl9 = bl;
                        l2 = l4;
                        ImageVector imageVector2 = imageVector;
                        it$iv = object7;
                        Function0 value$iv3 = () -> PremiumDevicesModalKt.DevicesList$lambda$1$0$2$0(onPick, (int)value$iv22);
                        object7 = it$iv;
                        imageVector = imageVector2;
                        l4 = l2;
                        bl = bl9;
                        bl7 = bl8;
                        $this$cache$iv.updateRememberedValue((Object)value$iv3);
                        object6 = value$iv3;
                    } else {
                        object6 = it$iv;
                    }
                    Function0 function04 = (Function0)object6;
                    PremiumDevicesModalKt.ActionRow-T042LqI((String)object7, imageVector, l4, bl, bl7, (Function0<Unit>)function04, (Composer)$composer3, 390);
                    $composer3.endReplaceGroup();
                    continue;
                }
                $composer3.startReplaceGroup(460841165);
                $composer3.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            $composer3.endReplaceGroup();
            $composer$iv$iv$iv.endNode();
            String string2 = state2.getError();
            if (string2 == null) {
                $composer.startReplaceGroup(402933408);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(402933409);
                object = string2;
                TextKt.Text-Nvy7gAk((String)object, null, (long)Danger, null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer, (int)24960, (int)0, (int)262122);
                $composer.endReplaceGroup();
            }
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
            PremiumSessionUiState premiumSessionUiState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumDevicesModalKt.DevicesList$lambda$3(premiumSessionUiState, (List)var1_1, (int)var2_2, (Function1)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1363055145, startOffset=5577, endOffset=8409)
    private static final void DeviceCard(PremiumDevice device, boolean focused, boolean busy, Function0<Unit> onClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(1363055145);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)device) : $composer.changedInstance((Object)device)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(busy) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            Modifier verticalAlignment$iv;
            void horizontalArrangement$iv;
            void $composer3;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void verticalArrangement$iv;
            void $composer4;
            void measurePolicy$iv$iv3;
            void modifier$iv$iv3;
            MeasurePolicy modifier$iv;
            void verticalAlignment$iv2;
            void horizontalArrangement$iv2;
            Object object;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1363055145, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.DeviceCard (PremiumDevicesModal.kt:116)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f));
            State ring$delegate322 = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"deviceRing", null, (Composer)$composer, (int)432, (int)8);
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(focused ? 0.13f : 0.06f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"deviceBackground", null, (Composer)$composer, (int)432, (int)8);
            shape = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)shape)), (long)PremiumDevicesModalKt.DeviceCard$lambda$1((State<Color>)background$delegate), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)PremiumDevicesModalKt.DeviceCard$lambda$0((State<Color>)ring$delegate322), (Shape)((Shape)shape));
            boolean ring$delegate322 = !busy;
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            value$iv = (MutableInteractionSource)object;
            $this$cache$iv = value$iv;
            shape = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)shape, (MutableInteractionSource)$this$cache$iv, null, (boolean)ring$delegate322, null, null, onClick, (int)24, null), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)14.0f));
            Arrangement.Horizontal ring$delegate322 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            $this$cache$iv = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv2, (Alignment.Vertical)verticalAlignment$iv2, (Composer)$composer$iv, (int)54);
            it$iv = modifier$iv;
            modifier$iv = measurePolicy$iv;
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv3);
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
            Composer $composer$iv2 = $composer$iv$iv$iv;
            RowScope $this$DeviceCard_u24lambda_u243 = (RowScope)RowScopeInstance.INSTANCE;
            localMap$iv$iv = PremiumDevicesModalKt.platformIcon(device.getPlatform());
            long l = device.getCurrent() ? Online : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.8f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            materialized$iv$iv = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)28.0f));
            IconKt.Icon-ww6aTOc((ImageVector)localMap$iv$iv, null, (Modifier)materialized$iv$iv, (long)l, (Composer)$composer4, (int)432, (int)0);
            localMap$iv$iv = RowScope.weight$default((RowScope)$this$DeviceCard_u24lambda_u243, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null);
            $this$DeviceCard_u24lambda_u243 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)3.0f));
            void $composer$iv3 = $composer4;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv3, (int)6);
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv2);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv4 = $composer$iv$iv$iv2;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            materialized$iv$iv2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Alignment.Vertical compositeKeyHash$iv$iv22 = Alignment.Companion.getCenterVertically();
            void $composer$iv5 = $composer3;
            Modifier modifier$iv2 = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv5, (int)54);
            verticalAlignment$iv = modifier$iv2;
            void $composer$iv$iv3 = $composer$iv5;
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv);
            Function0 function03 = ComposeUiNode.Companion.getConstructor();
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)compositeKeyHash$iv$iv3, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv3, (Object)materialized$iv$iv3, (Function2)ComposeUiNode.Companion.getSetModifier());
            void $composer$iv6 = $composer$iv$iv$iv3;
            RowScope $this$DeviceCard_u24lambda_u243_u240_u240 = (RowScope)RowScopeInstance.INSTANCE;
            CharSequence charSequence = device.getName();
            String string2 = (String)(StringsKt.isBlank((CharSequence)charSequence) ? device.getPlatform() : charSequence);
            long l2 = Color.Companion.getWhite-0d7_KjU();
            long l3 = TextUnitKt.getSp((int)15);
            FontWeight fontWeight = FontWeight.Companion.getBold();
            int n = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            Modifier modifier = $this$DeviceCard_u24lambda_u243_u240_u240.weight((Modifier)Modifier.Companion, 1.0f, false);
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)modifier, (long)l2, null, (long)l3, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)n, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)24960, (int)241576);
            if (device.getCurrent()) {
                $composer2.startReplaceGroup(1956009652);
                long l4 = Online;
                long l5 = TextUnitKt.getSp((int)9);
                FontWeight fontWeight2 = FontWeight.Companion.getBlack();
                fontWeight = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Online, (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)8.0f), (float)Dp.constructor-impl((float)2.0f));
                TextKt.Text-Nvy7gAk((String)"ESTE EQUIPO", (Modifier)fontWeight, (long)l4, null, (long)l5, null, (FontWeight)fontWeight2, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262056);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1956372507);
                $composer2.endReplaceGroup();
            }
            $composer$iv$iv$iv3.endNode();
            TextKt.Text-Nvy7gAk((String)("ID " + StringsKt.take((String)device.getDeviceId(), (int)12)), null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)11), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)24960, (int)0, (int)262122);
            String string3 = DevicesLogic.lastActive(device);
            if (string3 == null) {
                $composer3.startReplaceGroup(-729107180);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-729107179);
                String string4 = string3;
                TextKt.Text-Nvy7gAk((String)string4, null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.5f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)11), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)24960, (int)0, (int)262122);
                $composer3.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            if (!device.getCurrent()) {
                $composer4.startReplaceGroup(-232407201);
                long l6 = Color.Companion.getWhite-0d7_KjU();
                long l7 = TextUnitKt.getSp((int)12);
                FontWeight fontWeight3 = FontWeight.Companion.getBold();
                Modifier modifier2 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Danger, (float)(focused ? 0.3f : 0.14f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)14.0f), (float)Dp.constructor-impl((float)6.0f));
                TextKt.Text-Nvy7gAk((String)"Cerrar sesi\u00f3n", (Modifier)modifier2, (long)l6, null, (long)l7, null, (FontWeight)fontWeight3, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer4, (int)0x186186, (int)27648, (int)237480);
                $composer4.endReplaceGroup();
            } else {
                $composer4.startReplaceGroup(-232007115);
                $composer4.endReplaceGroup();
            }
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
            PremiumDevice premiumDevice;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumDevicesModalKt.DeviceCard$lambda$4(premiumDevice, (boolean)var1_1, (boolean)var2_2, (Function0)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=615918262, startOffset=8431, endOffset=9461)
    private static final void ActionRow-T042LqI(String label, ImageVector icon, long accent, boolean focused, boolean busy, Function0<Unit> onClick, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(615918262);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed((Object)icon) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(accent) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(focused) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changed(busy) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            MeasurePolicy modifier$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            Object object;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)615918262, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ActionRow (PremiumDevicesModal.kt:171)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f));
            State ring$delegate322 = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"actionRing", null, (Composer)$composer, (int)432, (int)8);
            shape = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (Shape)((Shape)shape)), (long)Color.copy-wmQWz5c$default((long)accent, (float)(focused ? 0.2f : 0.08f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)PremiumDevicesModalKt.ActionRow_T042LqI$lambda$0((State<Color>)ring$delegate322), (Shape)((Shape)shape));
            boolean ring$delegate322 = !busy;
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            value$iv = (MutableInteractionSource)object;
            $this$cache$iv = value$iv;
            shape = PaddingKt.padding-VpY3zN4((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)shape, (MutableInteractionSource)$this$cache$iv, null, (boolean)ring$delegate322, null, null, onClick, (int)24, null), (float)Dp.constructor-impl((float)16.0f), (float)Dp.constructor-impl((float)13.0f));
            Arrangement.Horizontal ring$delegate322 = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl((float)12.0f), Alignment.Companion.getCenterHorizontally());
            $this$cache$iv = Alignment.Companion.getCenterVertically();
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)54);
            it$iv = modifier$iv;
            modifier$iv = measurePolicy$iv;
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
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)20.0f));
            IconKt.Icon-ww6aTOc((ImageVector)icon, null, (Modifier)modifier, (long)accent, (Composer)$composer2, (int)(0x1B0 | 0xE & $dirty >> 3 | 0x1C00 & $dirty << 3), (int)0);
            TextKt.Text-Nvy7gAk((String)label, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getSemiBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)0, (int)262058);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumDevicesModalKt.ActionRow_T042LqI$lambda$3(string2, (ImageVector)var1_1, (long)var2_2, focused, busy, onClick, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1684187929, startOffset=9483, endOffset=10886)
    private static final void ConfirmRevoke(PremiumDevice device, boolean confirmFocused, boolean busy, Function0<Unit> onConfirm, Function0<Unit> onCancel, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(1684187929);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)device) : $composer.changedInstance((Object)device)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(confirmFocused) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(busy) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onConfirm) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onCancel) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty & 0x2493) != 9362, $dirty & 1)) {
            void horizontalArrangement$iv;
            String $composer2;
            void factory$iv$iv$iv;
            void modifier$iv$iv;
            MeasurePolicy modifier$iv;
            void contentAlignment$iv;
            void $composer3;
            Modifier measurePolicy$iv$iv;
            void modifier$iv$iv2;
            void horizontalAlignment$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1684187929, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ConfirmRevoke (PremiumDevicesModal.kt:191)");
            }
            Modifier modifier = SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null);
            Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            horizontalOrVertical = (Arrangement.Vertical)horizontalOrVertical;
            Composer $composer$iv = $composer;
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)54);
            Composer $composer$iv$iv = $composer$iv;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                void factory$iv$iv$iv2;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)64.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)Danger, (float)0.16f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Alignment compositeKeyHash$iv$iv22 = Alignment.Companion.getCenter();
            void $composer$iv3 = $composer3;
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            void var14_21 = modifier$iv;
            modifier$iv = measurePolicy$iv2;
            void $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv22 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv322 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            Function0 function02 = ComposeUiNode.Companion.getConstructor();
            FontWeight $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv22, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv322, (Function2)ComposeUiNode.Companion.getSetModifier());
            FontWeight $composer$iv4 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            ImageVector compositeKeyHash$iv$iv32 = PremiumDevicesModalKt.platformIcon(device.getPlatform());
            long l = Danger;
            localMap$iv$iv22 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)32.0f));
            IconKt.Icon-ww6aTOc((ImageVector)compositeKeyHash$iv$iv32, null, (Modifier)localMap$iv$iv22, (long)l, (Composer)$composer2, (int)3504, (int)0);
            $composer$iv$iv$iv2.endNode();
            TextKt.Text-Nvy7gAk((String)"\u00bfCerrar esta sesi\u00f3n?", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)20), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)TextAlign.Companion.getCenter-e0LSkKk()), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)0x186186, (int)0, (int)261034);
            $composer2 = device.getDescription();
            long l2 = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.85f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l3 = TextUnitKt.getSp((int)14);
            $composer$iv$iv$iv2 = FontWeight.Companion.getSemiBold();
            int localMap$iv$iv22 = TextAlign.Companion.getCenter-e0LSkKk();
            int materialized$iv$iv322 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)$composer2, null, (long)l2, null, (long)l3, null, (FontWeight)$composer$iv$iv$iv2, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)localMap$iv$iv22), (long)0L, (int)materialized$iv$iv322, (boolean)false, (int)2, (int)0, null, null, (Composer)$composer3, (int)1597824, (int)24960, (int)240554);
            TextKt.Text-Nvy7gAk((String)"Su sesi\u00f3n se cerrar\u00e1. Tus listas y tu progreso se conservan.", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, null, null, (long)0L, null, (TextAlign)TextAlign.box-impl((int)TextAlign.Companion.getCenter-e0LSkKk()), (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer3, (int)24966, (int)0, (int)261098);
            $composer2 = PaddingKt.padding-qDBjuR0$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)0.0f, (float)Dp.constructor-impl((float)6.0f), (float)0.0f, (float)0.0f, (int)13, null);
            $composer$iv$iv$iv2 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            $composer$iv = $composer3;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)6);
            MeasurePolicy materialized$iv$iv322 = modifier$iv;
            modifier$iv = measurePolicy$iv;
            $composer$iv$iv2 = $composer$iv;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            CompositionLocalMap localMap$iv$iv3 = $composer$iv$iv2.getCurrentCompositionLocalMap();
            materialized$iv$iv322 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv3, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv322, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer$iv4 = $composer$iv$iv$iv2;
            RowScope $this$ConfirmRevoke_u24lambda_u240_u241 = (RowScope)RowScopeInstance.INSTANCE;
            PremiumDevicesModalKt.ConfirmButton-8V94_ZQ("Cancelar", Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), !confirmFocused, !busy, onCancel, RowScope.weight$default((RowScope)$this$ConfirmRevoke_u24lambda_u240_u241, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, 0x36 | 0xE000 & $dirty);
            PremiumDevicesModalKt.ConfirmButton-8V94_ZQ("Cerrar esa sesi\u00f3n", Danger, confirmFocused, !busy, onConfirm, RowScope.weight$default((RowScope)$this$ConfirmRevoke_u24lambda_u240_u241, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, 0x36 | 0x380 & $dirty << 3 | 0xE000 & $dirty << 3);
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
            PremiumDevice premiumDevice;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumDevicesModalKt.ConfirmRevoke$lambda$1(premiumDevice, (boolean)var1_1, (boolean)var2_2, (Function0)var3_3, onCancel, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-894765037, startOffset=10908, endOffset=11801)
    private static final void ConfirmButton-8V94_ZQ(String label, long background, boolean focused, boolean enabled, Function0<Unit> onClick, Modifier modifier, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-894765037);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)label) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(background) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changed(focused) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changed(enabled) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 16384 : 8192;
        }
        if (($changed & 0x30000) == 0) {
            $dirty |= $composer.changed((Object)modifier) ? 131072 : 65536;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            MutableInteractionSource mutableInteractionSource;
            MutableInteractionSource mutableInteractionSource2;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-894765037, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ConfirmButton (PremiumDevicesModal.kt:207)");
            }
            RoundedCornerShape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)16.0f));
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"revokeRing", null, (Composer)$composer, (int)432, (int)8);
            shape = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)modifier, (Shape)((Shape)shape)), (long)background, null, (int)2, null), (float)Dp.constructor-impl((float)2.0f), (long)PremiumDevicesModalKt.ConfirmButton_8V94_ZQ$lambda$0((State<Color>)ring$delegate), (Shape)((Shape)shape));
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                mutableInteractionSource2 = value$iv;
            } else {
                mutableInteractionSource2 = value$iv;
            }
            value$iv = mutableInteractionSource = (MutableInteractionSource)mutableInteractionSource2;
            shape = PaddingKt.padding-VpY3zN4$default((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)shape, (MutableInteractionSource)value$iv, null, (boolean)enabled, null, null, onClick, (int)24, null), (float)0.0f, (float)Dp.constructor-impl((float)13.0f), (int)1, null);
            value$iv = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl((float)8.0f), Alignment.Companion.getCenterHorizontally());
            mutableInteractionSource = Alignment.Companion.getCenterVertically();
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
            TextKt.Text-Nvy7gAk((String)label, null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)14), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)(0x186180 | 0xE & $dirty), (int)24576, (int)245674);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = $composer.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var3_2;
            void var1_1;
            String string2;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> PremiumDevicesModalKt.ConfirmButton_8V94_ZQ$lambda$3(string2, (long)var1_1, (boolean)var3_2, enabled, onClick, modifier, $changed, arg_0, arg_1));
            return;
        }
    }

    private static final ImageVector platformIcon(String platform) {
        String string2;
        if (StringsKt.contains((CharSequence)platform, (CharSequence)"android", (boolean)true) || StringsKt.contains((CharSequence)platform, (CharSequence)"ios", (boolean)true) || StringsKt.contains((CharSequence)platform, (CharSequence)"tv", (boolean)true)) {
            return PhoneAndroidKt.getPhoneAndroid((Icons.Filled)Icons.INSTANCE.getDefault());
        }
        if (StringsKt.contains((CharSequence)platform, (CharSequence)"windows", (boolean)true) || StringsKt.contains((CharSequence)platform, (CharSequence)"mac", (boolean)true) || StringsKt.contains((CharSequence)platform, (CharSequence)"linux", (boolean)true) || StringsKt.contains((CharSequence)string2, (CharSequence)"desktop", (boolean)true)) {
            return DesktopWindowsKt.getDesktopWindows((Icons.Filled)Icons.INSTANCE.getDefault());
        }
        return DevicesKt.getDevices((Icons.Filled)Icons.INSTANCE.getDefault());
    }

    private static final long DeviceCard$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long DeviceCard$lambda$1(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long ActionRow_T042LqI$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long ConfirmButton_8V94_ZQ$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDevicesModal$lambda$0$0(PremiumSessionUiState $state, Function0 $onDismiss) {
        if (!$state.getLoading()) {
            void var1_1;
            var1_1.invoke();
        }
        return Unit.INSTANCE;
    }

    private static final Unit PremiumDevicesModal$lambda$1$1$0() {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1116699994, startOffset=2784, endOffset=3760)
    private static final Unit PremiumDevicesModal$lambda$1(PremiumSessionUiState $state, DevicesCursor $cursor, Function0 $onConfirm, Function0 $onCancelConfirm, Function1 $onPick, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            MeasurePolicy modifier$iv;
            void verticalArrangement$iv;
            Object object;
            Object object2;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1116699994, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.PremiumDevicesModal.<anonymous> (PremiumDevicesModal.kt:64)");
            }
            List<DeviceRow> rows = DevicesLogic.rows($state.getStatus());
            Object[] objectArray = new Color[2];
            Object[] objectArray2 = objectArray;
            objectArray[0] = Color.box-impl((long)ColorKt.Color((long)4280557330L));
            objectArray2[1] = Color.box-impl((long)ColorKt.Color((long)0xFF111118L));
            Object object3 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background$default((Modifier)ClipKt.clip((Modifier)ShadowKt.shadow-s4CzXII$default((Modifier)SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)PanelWidth), (float)Dp.constructor-impl((float)36.0f), (Shape)((Shape)DesktopShapes.INSTANCE.getModal()), (boolean)false, (long)Color.Companion.getBlack-0d7_KjU(), (long)Gold, (int)4, null), (Shape)((Shape)DesktopShapes.INSTANCE.getModal())), (Brush)Brush.Companion.verticalGradient-8A-3gB4$default((Brush.Companion)Brush.Companion, (List)CollectionsKt.listOf((Object[])objectArray2), (float)0.0f, (float)0.0f, (int)0, (int)14, null), null, (float)0.0f, (int)6, null), (float)Dp.constructor-impl((float)1.0f), (long)Color.copy-wmQWz5c$default((long)Gold, (float)0.25f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), (Shape)((Shape)DesktopShapes.INSTANCE.getModal()));
            Composer $this$cache$iv = $composer;
            Object it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object3;
                object3 = it$iv;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            it$iv = (MutableInteractionSource)object2;
            Object object4 = it$iv;
            Object v4 = null;
            boolean bl = false;
            Object v6 = null;
            Object v7 = null;
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableInteractionSource mutableInteractionSource = object4;
                it$iv = object3;
                value$iv = PremiumDevicesModalKt::PremiumDevicesModal$lambda$1$1$0;
                object3 = it$iv;
                object4 = mutableInteractionSource;
                v4 = null;
                bl = false;
                v6 = null;
                v7 = null;
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object = value$iv;
            } else {
                object = it$iv;
            }
            it$iv = (Function0)object;
            it$iv = PaddingKt.padding-3ABfNKs((Modifier)ClickableKt.clickable-O2vRcR0$default((Modifier)object3, (MutableInteractionSource)object4, v4, (boolean)bl, v6, v7, (Function0)it$iv, (int)28, null), (float)Dp.constructor-impl((float)28.0f));
            $this$cache$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)16.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
            horizontalAlignment$iv = modifier$iv;
            modifier$iv = measurePolicy$iv;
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
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            PremiumDevice confirming = $cursor.getConfirming();
            if (confirming != null) {
                void var3_3;
                void var2_2;
                $composer.startReplaceGroup(-95935965);
                PremiumDevicesModalKt.ConfirmRevoke(confirming, $cursor.getConfirmFocused(), $state.getLoading(), (Function0<Unit>)var2_2, (Function0<Unit>)var3_3, $composer, PremiumDevice.$stable);
                $composer.endReplaceGroup();
            } else {
                void var1_1;
                PremiumSessionUiState premiumSessionUiState;
                $composer.startReplaceGroup(-95809392);
                PremiumDevicesModalKt.DevicesList(premiumSessionUiState, rows, var1_1.getIndex(), (Function1<? super Integer, Unit>)$onPick, $composer, PremiumSessionUiState.$stable);
                $composer.endReplaceGroup();
            }
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            void var5_5;
            var5_5.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PremiumDevicesModal$lambda$2(boolean $visible, PremiumSessionUiState $state, DevicesCursor $cursor, Function1 $onPick, Function0 $onConfirm, Function0 $onCancelConfirm, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PremiumDevicesModalKt.PremiumDevicesModal($visible, (PremiumSessionUiState)var1_1, (DevicesCursor)var2_2, (Function1<? super Integer, Unit>)var3_3, (Function0<Unit>)$onConfirm, (Function0<Unit>)$onCancelConfirm, (Function0<Unit>)$onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DevicesList$lambda$1$0$0$0(Function1 $onPick, int $index) {
        void var1_1;
        $onPick.invoke((Object)((int)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DevicesList$lambda$1$0$1$0(Function1 $onPick, int $index) {
        void var1_1;
        $onPick.invoke((Object)((int)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DevicesList$lambda$1$0$2$0(Function1 $onPick, int $index) {
        void var1_1;
        $onPick.invoke((Object)((int)var1_1));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DevicesList$lambda$3(PremiumSessionUiState $state, List $rows, int $focused, Function1 $onPick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PremiumDevicesModalKt.DevicesList($state, (List<? extends DeviceRow>)var1_1, (int)var2_2, (Function1<? super Integer, Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit DeviceCard$lambda$4(PremiumDevice $device, boolean $focused, boolean $busy, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PremiumDevicesModalKt.DeviceCard($device, (boolean)var1_1, (boolean)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ActionRow_T042LqI$lambda$3(String $label, ImageVector $icon, long $accent, boolean $focused, boolean $busy, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var1_1;
        PremiumDevicesModalKt.ActionRow-T042LqI($label, (ImageVector)var1_1, (long)var2_2, $focused, $busy, (Function0<Unit>)$onClick, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ConfirmRevoke$lambda$1(PremiumDevice $device, boolean $confirmFocused, boolean $busy, Function0 $onConfirm, Function0 $onCancel, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        PremiumDevicesModalKt.ConfirmRevoke($device, (boolean)var1_1, (boolean)var2_2, (Function0<Unit>)var3_3, (Function0<Unit>)$onCancel, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ConfirmButton_8V94_ZQ$lambda$3(String $label, long $background, boolean $focused, boolean $enabled, Function0 $onClick, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        void var3_2;
        void var1_1;
        PremiumDevicesModalKt.ConfirmButton-8V94_ZQ($label, (long)var1_1, (boolean)var3_2, $enabled, (Function0<Unit>)$onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }
}

