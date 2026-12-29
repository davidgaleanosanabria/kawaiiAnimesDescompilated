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
 *  androidx.compose.foundation.ImageKt
 *  androidx.compose.foundation.interaction.InteractionSourceKt
 *  androidx.compose.foundation.interaction.MutableInteractionSource
 *  androidx.compose.foundation.layout.Arrangement
 *  androidx.compose.foundation.layout.Arrangement$Horizontal
 *  androidx.compose.foundation.layout.Arrangement$Vertical
 *  androidx.compose.foundation.layout.BoxKt
 *  androidx.compose.foundation.layout.BoxScope
 *  androidx.compose.foundation.layout.BoxScopeInstance
 *  androidx.compose.foundation.layout.ColumnKt
 *  androidx.compose.foundation.layout.ColumnScope
 *  androidx.compose.foundation.layout.ColumnScopeInstance
 *  androidx.compose.foundation.layout.PaddingKt
 *  androidx.compose.foundation.layout.PaddingValues
 *  androidx.compose.foundation.layout.RowKt
 *  androidx.compose.foundation.layout.RowScope
 *  androidx.compose.foundation.layout.RowScopeInstance
 *  androidx.compose.foundation.layout.SizeKt
 *  androidx.compose.foundation.layout.SpacerKt
 *  androidx.compose.foundation.lazy.LazyDslKt
 *  androidx.compose.foundation.lazy.LazyItemScope
 *  androidx.compose.foundation.lazy.LazyListScope
 *  androidx.compose.foundation.lazy.LazyListState
 *  androidx.compose.foundation.lazy.LazyListStateKt
 *  androidx.compose.foundation.shape.RoundedCornerShape
 *  androidx.compose.foundation.shape.RoundedCornerShapeKt
 *  androidx.compose.material.icons.Icons
 *  androidx.compose.material.icons.Icons$AutoMirrored$Rounded
 *  androidx.compose.material.icons.Icons$Filled
 *  androidx.compose.material.icons.automirrored.rounded.ArrowForwardKt
 *  androidx.compose.material.icons.filled.CheckKt
 *  androidx.compose.material.icons.filled.FavoriteKt
 *  androidx.compose.material.icons.filled.PlayArrowKt
 *  androidx.compose.material.icons.filled.ScheduleKt
 *  androidx.compose.material3.IconKt
 *  androidx.compose.material3.TextKt
 *  androidx.compose.runtime.Applier
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.ComposablesKt
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.CompositionLocalMap
 *  androidx.compose.runtime.EffectsKt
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
 *  androidx.compose.ui.graphics.Color
 *  androidx.compose.ui.graphics.ColorKt
 *  androidx.compose.ui.graphics.GraphicsLayerModifierKt
 *  androidx.compose.ui.graphics.GraphicsLayerScope
 *  androidx.compose.ui.graphics.Shape
 *  androidx.compose.ui.graphics.painter.Painter
 *  androidx.compose.ui.graphics.vector.ImageVector
 *  androidx.compose.ui.layout.ContentScale
 *  androidx.compose.ui.layout.MeasurePolicy
 *  androidx.compose.ui.node.ComposeUiNode
 *  androidx.compose.ui.text.font.FontWeight
 *  androidx.compose.ui.text.style.TextOverflow
 *  androidx.compose.ui.unit.Dp
 *  androidx.compose.ui.unit.TextUnitKt
 *  coil3.compose.SingletonAsyncImageKt
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.compose.resources.DrawableResource
 *  org.jetbrains.compose.resources.ImageResourcesKt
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
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.ArrowForwardKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.FavoriteKt;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material.icons.filled.ScheduleKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import coil3.compose.SingletonAsyncImageKt;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import com.darkdeveloper.kawaiianimes.ui.profile.ChristmasProfilePalette;
import com.darkdeveloper.kawaiianimes.ui.profile.ChristmasProfilePaletteKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileLibrary;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListMascotKt;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileListType;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileShelf;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000p\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\u001aO\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0001b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u0002\u0010\u0013\u001aM\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0003b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u0002\u0010\u001f\u001ae\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001c2\b\u0010$\u001a\u0004\u0018\u00010\r2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u001e2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0001b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u0002\u0010'\u001a=\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020*2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001eH\u0003b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u0002\u0010+\u001a5\u0010,\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001eH\u0003b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u0002\u0010-\u001a\u001f\u0010.\u001a\u00020\tH\u0001b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00a2\u0006\u0002\u0010/\u001a\u0015\u00100\u001a\u0002012\u0006\u0010\u0019\u001a\u00020\u0010H\u0002\u00a2\u0006\u0002\u00102\u001a\u0010\u00103\u001a\u0002042\u0006\u0010\u0019\u001a\u00020\u0010H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0010\u0010\u0006\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0007\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0004\u00a8\u00065\u00b2\u0006\n\u00106\u001a\u000201X\u008a\u0084\u0002\u00b2\u0006\n\u00107\u001a\u000201X\u008a\u0084\u0002\u00b2\u0006\n\u00108\u001a\u000209X\u008a\u0084\u0002\u00b2\u0006\n\u00106\u001a\u000201X\u008a\u0084\u0002\u00b2\u0006\n\u00108\u001a\u000209X\u008a\u0084\u0002\u00b2\u0006\n\u00106\u001a\u000201X\u008a\u0084\u0002\u00b2\u0006\n\u00107\u001a\u000201X\u008a\u0084\u0002"}, d2={"CardShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "CardHeight", "Landroidx/compose/ui/unit/Dp;", "F", "PosterShape", "PosterWidth", "PosterHeight", "ProfileListCards", "", "library", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibrary;", "focusedIndex", "", "onOpen", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibrary;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ListCard", "type", "count", "focused", "", "onClick", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;IZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "ProfileShelfRow", "shelf", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf;", "headerFocused", "focusedCol", "onAnime", "onMore", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf;ZLjava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PosterTile", "item", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SeeAllLink", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ProfileEmptyLibrary", "(Landroidx/compose/runtime/Composer;I)V", "accentOf", "Landroidx/compose/ui/graphics/Color;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;)J", "iconOf", "Landroidx/compose/ui/graphics/vector/ImageVector;", "KawaiiAnimesKMP:composeApp", "ring", "background", "scale", ""})
@SourceDebugExtension(value={"SMAP\nProfileLibrary.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileLibrary.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibraryKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,247:1\n142#2:248\n142#2:249\n142#2:301\n142#2:340\n142#2:341\n142#2:370\n142#2:402\n142#2:407\n142#2:457\n142#2:489\n142#2:490\n142#2:519\n142#2:524\n142#2:525\n142#2:548\n148#2:580\n142#2:621\n142#2:628\n142#2:629\n142#2:658\n142#2:663\n142#2:664\n142#2:720\n142#2:721\n142#2:722\n142#2:723\n142#2:724\n99#3:250\n97#3,8:251\n106#3:293\n99#3,6:342\n106#3:446\n99#3,6:491\n106#3:523\n99#3,6:630\n106#3:662\n81#4,6:259\n88#4,6:274\n96#4:292\n81#4,6:318\n88#4,6:333\n81#4,6:348\n88#4,6:363\n81#4,6:380\n88#4,6:395\n96#4:405\n81#4,6:417\n88#4,6:432\n96#4:441\n96#4:445\n96#4:449\n81#4,6:467\n88#4,6:482\n81#4,6:497\n88#4,6:512\n96#4:522\n96#4:534\n81#4,6:558\n88#4,6:573\n81#4,6:591\n88#4,6:606\n96#4:615\n96#4:619\n81#4,6:636\n88#4,6:651\n96#4:661\n81#4,6:674\n88#4,6:689\n96#4:698\n402#5,9:265\n411#5:280\n412#5,2:290\n402#5,9:324\n411#5:339\n402#5,9:354\n411#5:369\n402#5,9:386\n411#5:401\n412#5,2:403\n402#5,9:423\n411#5,3:438\n412#5,2:443\n412#5,2:447\n402#5,9:473\n411#5:488\n402#5,9:503\n411#5:518\n412#5,2:520\n412#5,2:532\n402#5,9:564\n411#5:579\n402#5,9:597\n411#5,3:612\n412#5,2:617\n402#5,9:642\n411#5:657\n412#5,2:659\n402#5,9:680\n411#5,3:695\n2208#6,2:281\n2210#6:289\n1047#7,6:283\n1047#7,6:295\n1047#7,6:302\n1047#7,6:451\n1047#7,6:526\n1047#7,6:536\n1047#7,6:542\n1047#7,6:622\n1#8:294\n70#9:308\n67#9,9:309\n70#9:371\n68#9,8:372\n77#9:406\n77#9:450\n70#9:581\n67#9,9:582\n77#9:616\n87#10:408\n85#10,8:409\n94#10:442\n87#10:458\n85#10,8:459\n94#10:535\n87#10:549\n85#10,8:550\n94#10:620\n87#10:665\n85#10,8:666\n94#10:699\n85#11:700\n85#11:701\n85#11:702\n85#11:703\n85#11:704\n85#11:705\n85#11:706\n205#12,13:707\n*S KotlinDebug\n*F\n+ 1 ProfileLibrary.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibraryKt\n*L\n73#1:248\n74#1:249\n106#1:301\n116#1:340\n117#1:341\n120#1:370\n121#1:402\n123#1:407\n144#1:457\n146#1:489\n147#1:490\n156#1:519\n163#1:524\n164#1:525\n186#1:548\n193#1:580\n212#1:621\n214#1:628\n215#1:629\n219#1:658\n226#1:663\n227#1:664\n59#1:720\n60#1:721\n61#1:722\n62#1:723\n63#1:724\n72#1:250\n72#1:251,8\n72#1:293\n115#1:342,6\n115#1:446\n145#1:491,6\n145#1:523\n208#1:630,6\n208#1:662\n72#1:259,6\n72#1:274,6\n72#1:292\n97#1:318,6\n97#1:333,6\n115#1:348,6\n115#1:363,6\n120#1:380,6\n120#1:395,6\n120#1:405\n123#1:417,6\n123#1:432,6\n123#1:441\n115#1:445\n97#1:449\n144#1:467,6\n144#1:482,6\n145#1:497,6\n145#1:512,6\n145#1:522\n144#1:534\n178#1:558,6\n178#1:573,6\n188#1:591,6\n188#1:606,6\n188#1:615\n178#1:619\n208#1:636,6\n208#1:651,6\n208#1:661\n225#1:674,6\n225#1:689,6\n225#1:698\n72#1:265,9\n72#1:280\n72#1:290,2\n97#1:324,9\n97#1:339\n115#1:354,9\n115#1:369\n120#1:386,9\n120#1:401\n120#1:403,2\n123#1:423,9\n123#1:438,3\n115#1:443,2\n97#1:447,2\n144#1:473,9\n144#1:488\n145#1:503,9\n145#1:518\n145#1:520,2\n144#1:532,2\n178#1:564,9\n178#1:579\n188#1:597,9\n188#1:612,3\n178#1:617,2\n208#1:642,9\n208#1:657\n208#1:659,2\n225#1:680,9\n225#1:695,3\n76#1:281,2\n76#1:289\n81#1:283,6\n100#1:295,6\n107#1:302,6\n141#1:451,6\n165#1:526,6\n181#1:536,6\n185#1:542,6\n213#1:622,6\n97#1:308\n97#1:309,9\n120#1:371\n120#1:372,8\n120#1:406\n97#1:450\n188#1:581\n188#1:582,9\n188#1:616\n123#1:408\n123#1:409,8\n123#1:442\n144#1:458\n144#1:459,8\n144#1:535\n178#1:549\n178#1:550,8\n178#1:620\n225#1:665\n225#1:666,8\n225#1:699\n92#1:700\n95#1:701\n96#1:702\n175#1:703\n176#1:704\n204#1:705\n207#1:706\n166#1:707,13\n*E\n"})
public final class ProfileLibraryKt {
    private static final RoundedCornerShape CardShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)20.0f));
    private static final float CardHeight = Dp.constructor-impl((float)112.0f);
    private static final RoundedCornerShape PosterShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4((float)Dp.constructor-impl((float)14.0f));
    private static final float PosterWidth = Dp.constructor-impl((float)132.0f);
    private static final float PosterHeight = Dp.constructor-impl((float)190.0f);

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=299235698, startOffset=3010, endOffset=3650)
    public static final void ProfileListCards(ProfileLibrary library, Integer focusedIndex, Function1<? super ProfileListType, Unit> onOpen, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block22: {
            int n2;
            int n3;
            block21: {
                block20: {
                    Intrinsics.checkNotNullParameter((Object)library, (String)"library");
                    Intrinsics.checkNotNullParameter(onOpen, (String)"onOpen");
                    $composer = $composer.startRestartGroup(299235698);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)library) : $composer.changedInstance((Object)library)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed((Object)focusedIndex) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changedInstance(onOpen) ? 256 : 128;
                    }
                    if ((n & 8) == 0) break block20;
                    n3 = $dirty;
                    n2 = 3072;
                    break block21;
                }
                if (($changed & 0xC00) != 0) break block22;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 2048 : 1024;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void horizontalArrangement$iv;
            if ((n & 8) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)299235698, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfileListCards (ProfileLibrary.kt:70)");
            }
            Modifier modifier2 = PaddingKt.padding-VpY3zN4$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)40.0f), (float)0.0f, (int)2, null);
            Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            Composer $composer$iv = $composer;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv, (int)6);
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
            RowScope $this$ProfileListCards_u24lambda_u240 = (RowScope)RowScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(-834423689);
            Iterable $this$forEachIndexed$iv = (Iterable)ProfileListType.getEntries();
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                Object object;
                void $this$cache$iv;
                Function0 type;
                int n4;
                if ((n4 = index$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                item$iv = (ProfileListType)((Object)item$iv);
                int index22 = n4;
                void v2 = type;
                int n5 = library.items((ProfileListType)type).size();
                Integer n6 = focusedIndex;
                boolean bl = n6 != null && n6 == index22;
                void index22 = $composer2;
                boolean invalid$iv = ($dirty & 0x380) == 256 | $composer.changed(((Enum)type).ordinal());
                Object it$iv2 = $this$cache$iv.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    boolean bl2 = bl;
                    int it$iv2 = n5;
                    void var17_22 = v2;
                    type = () -> ProfileLibraryKt.ProfileListCards$lambda$0$0$0$0(onOpen, (ProfileListType)type);
                    v2 = var17_22;
                    n5 = it$iv2;
                    bl = bl2;
                    Function0 value$iv = type;
                    $this$cache$iv.updateRememberedValue((Object)value$iv);
                    object = value$iv;
                } else {
                    object = it$iv2;
                }
                Function0 function02 = (Function0)object;
                ProfileLibraryKt.ListCard((ProfileListType)v2, n5, bl, (Function0<Unit>)function02, RowScope.weight$default((RowScope)$this$ProfileListCards_u24lambda_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, 0);
            }
            $composer2.endReplaceGroup();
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
            ProfileLibrary profileLibrary;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfileLibraryKt.ProfileListCards$lambda$1(profileLibrary, (Integer)var1_1, (Function1)var2_2, (Modifier)var3_3, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-774204334, startOffset=3672, endOffset=6067)
    private static final void ListCard(ProfileListType type, int count, boolean focused, Function0<Unit> onClick, Modifier modifier, Composer $composer, int $changed) {
        $composer = $composer.startRestartGroup(-774204334);
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer.changed(((Enum)type).ordinal()) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty2 |= $composer.changed(count) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty2 |= $composer.changed(focused) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty2 |= $composer.changedInstance(onClick) ? 2048 : 1024;
        }
        if (($changed & 0x6000) == 0) {
            $dirty2 |= $composer.changed((Object)modifier) ? 16384 : 8192;
        }
        if ($composer.shouldExecute(($dirty2 & 0x2493) != 9362, $dirty2 & 1)) {
            void verticalArrangement$iv;
            void $composer2;
            void $composer$iv;
            Arrangement.Vertical measurePolicy$iv$iv;
            void factory$iv$iv$iv;
            void contentAlignment$iv;
            void $composer3;
            Modifier measurePolicy$iv$iv2;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            void $composer4;
            void measurePolicy$iv$iv3;
            void factory$iv$iv$iv2;
            void modifier$iv$iv2;
            Object object;
            Object object2;
            Function1 value$iv;
            Modifier modifier2;
            Composer $this$cache$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-774204334, (int)$dirty2, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ListCard (ProfileLibrary.kt:88)");
            }
            long accent = ProfileLibraryKt.accentOf(type);
            ChristmasProfilePalette seasonal = ChristmasProfilePaletteKt.christmasProfilePalette($composer, 0);
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : (seasonal != null ? ChristmasProfilePalette.getOutline-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU())), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"listRing", null, (Composer)$composer, (int)432, (int)8);
            long l = seasonal != null ? (focused ? ChristmasProfilePalette.getAction-0d7_KjU() : ChristmasProfilePalette.getCard-0d7_KjU()) : Color.copy-wmQWz5c$default((long)accent, (float)(focused ? 0.26f : 0.13f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)l, (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"listBackground", null, (Composer)$composer, (int)432, (int)8);
            State scale$delegate = AnimateAsStateKt.animateFloatAsState((float)(focused ? 1.03f : 1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"listScale", null, (Composer)$composer, (int)3072, (int)20);
            Modifier modifier3 = SizeKt.height-3ABfNKs((Modifier)modifier, (float)CardHeight);
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed((Object)scale$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                modifier3 = modifier2 = modifier3;
                value$iv = arg_0 -> ProfileLibraryKt.ListCard$lambda$4$0(scale$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            value$iv = (Function1)object2;
            Modifier modifier4 = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier3, (Function1)value$iv), (Shape)((Shape)CardShape)), (long)ProfileLibraryKt.ListCard$lambda$2((State<Color>)background$delegate), null, (int)2, null), (float)(focused || seasonal == null ? Dp.constructor-impl((float)2.0f) : Dp.constructor-impl((float)1.0f)), (long)ProfileLibraryKt.ListCard$lambda$0((State<Color>)ring$delegate), (Shape)((Shape)CardShape));
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                modifier4 = modifier2 = modifier4;
                MutableInteractionSource value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv;
            }
            value$iv = (MutableInteractionSource)object;
            value$iv = ClickableKt.clickable-O2vRcR0$default((Modifier)modifier4, (MutableInteractionSource)value$iv, null, (boolean)false, null, null, onClick, (int)28, null);
            Composer $composer$iv2 = $composer;
            $this$cache$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)$this$cache$iv, (boolean)false);
            Composer $composer$iv$iv = $composer$iv2;
            int compositeKeyHash$iv$iv22 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv, (int)0));
            CompositionLocalMap localMap$iv$iv = $composer$iv$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv, (Modifier)modifier$iv$iv2);
            it$iv = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv = $composer$iv$iv;
            if (!($composer$iv$iv$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv.startReusableNode();
            if ($composer$iv$iv$iv.getInserting()) {
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv3, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv22, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv3 = $composer$iv$iv$iv;
            BoxScope $this$ListCard_u24lambda_u246 = (BoxScope)BoxScopeInstance.INSTANCE;
            Painter $dirty2 = ImageResourcesKt.painterResource((DrawableResource)ProfileListMascotKt.profileListMascot(type, (Composer)$composer4, 0xE & $dirty2), (Composer)$composer4, (int)0);
            ContentScale compositeKeyHash$iv$iv22 = ContentScale.Companion.getFit();
            $this$ListCard_u24lambda_u246 = SizeKt.fillMaxWidth((Modifier)SizeKt.fillMaxHeight((Modifier)$this$ListCard_u24lambda_u246.align((Modifier)Modifier.Companion, Alignment.Companion.getBottomEnd()), (float)0.96f), (float)0.42f);
            ImageKt.Image((Painter)$dirty2, null, (Modifier)$this$ListCard_u24lambda_u246, null, (ContentScale)compositeKeyHash$iv$iv22, (float)0.0f, null, (Composer)$composer4, (int)(0x6030 | Painter.$stable), (int)104);
            $dirty2 = PaddingKt.padding-VpY3zN4$default((Modifier)SizeKt.fillMaxSize$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)20.0f), (float)0.0f, (int)2, null);
            compositeKeyHash$iv$iv22 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            $this$ListCard_u24lambda_u246 = Alignment.Companion.getCenterVertically();
            $composer$iv3 = $composer4;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
            Composer $composer$iv$iv2 = $composer$iv3;
            int compositeKeyHash$iv$iv32 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv2, (int)0));
            localMap$iv$iv = $composer$iv$iv2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv2, (Modifier)modifier$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv = ComposeUiNode.Companion.getConstructor();
            Composer $composer$iv$iv$iv2 = $composer$iv$iv2;
            if (!($composer$iv$iv$iv2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv2.startReusableNode();
            if ($composer$iv$iv$iv2.getInserting()) {
                $composer$iv$iv$iv2.createNode((Function0)factory$iv$iv$iv2);
            } else {
                $composer$iv$iv$iv2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl((Composer)$composer$iv$iv$iv2);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)measurePolicy$iv$iv2, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv32, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv2, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv4 = $composer$iv$iv$iv2;
            RowScope cfr_ignored_0 = (RowScope)RowScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)44.0f)), (Shape)((Shape)RoundedCornerShapeKt.getCircleShape())), (long)Color.copy-wmQWz5c$default((long)accent, (float)0.22f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null);
            Alignment compositeKeyHash$iv$iv32 = Alignment.Companion.getCenter();
            void $composer$iv5 = $composer3;
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)contentAlignment$iv, (boolean)false);
            void $composer$iv$iv3 = $composer$iv5;
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            CompositionLocalMap localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
            Function0 function0 = ComposeUiNode.Companion.getConstructor();
            void $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            void var65_28 = $composer$iv = $composer$iv$iv$iv3;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            Object object3 = ProfileLibraryKt.iconOf(type);
            Modifier modifier5 = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)24.0f));
            IconKt.Icon-ww6aTOc((ImageVector)object3, null, (Modifier)modifier5, (long)accent, (Composer)$composer2, (int)432, (int)0);
            $composer$iv$iv$iv3.endNode();
            materialized$iv$iv = SizeKt.fillMaxWidth((Modifier)((Modifier)Modifier.Companion), (float)0.55f);
            measurePolicy$iv$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)2.0f));
            $composer$iv5 = $composer3;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            measurePolicy$iv3 = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv5, (int)6);
            $composer$iv$iv3 = $composer$iv5;
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode((Composer)$composer$iv$iv3, (int)0));
            localMap$iv$iv2 = $composer$iv$iv3.getCurrentCompositionLocalMap();
            materialized$iv$iv = ComposedModifierKt.materializeModifier((Composer)$composer$iv$iv3, (Modifier)modifier$iv$iv2);
            $this$Layout_u24lambda_u240$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            $composer$iv$iv$iv3 = $composer$iv$iv3;
            if (!($composer$iv$iv$iv3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv$iv$iv3.startReusableNode();
            if ($composer$iv$iv$iv3.getInserting()) {
                $composer$iv$iv$iv3.createNode((Function0)factory$iv$iv$iv);
            } else {
                $composer$iv$iv$iv3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl((Composer)$composer$iv$iv$iv3);
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)measurePolicy$iv$iv, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)localMap$iv$iv2, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv2, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            $composer2 = $composer$iv = $composer$iv$iv$iv3;
            ColumnScope cfr_ignored_2 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)String.valueOf(count), null, (long)(seasonal != null ? ChristmasProfilePalette.getText-0d7_KjU() : Color.Companion.getWhite-0d7_KjU()), null, (long)TextUnitKt.getSp((int)26), null, (FontWeight)FontWeight.Companion.getBlack(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)1597440, (int)24576, (int)245674);
            object3 = type.getTitle();
            long l2 = seasonal != null ? ChristmasProfilePalette.getMuted-0d7_KjU() : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.65f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l3 = TextUnitKt.getSp((int)13);
            FontWeight fontWeight = FontWeight.Companion.getSemiBold();
            int n = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-Nvy7gAk((String)object3, null, (long)l2, null, (long)l3, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)n, (boolean)false, (int)1, (int)0, null, null, (Composer)$composer2, (int)1597440, (int)24960, (int)241578);
            $composer$iv$iv$iv3.endNode();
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
            ProfileListType profileListType;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfileLibraryKt.ListCard$lambda$7(profileListType, (int)var1_1, (boolean)var2_2, (Function0)var3_3, modifier, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1370888772, startOffset=6090, endOffset=7787)
    public static final void ProfileShelfRow(ProfileShelf shelf, boolean headerFocused, Integer focusedCol, Function1<? super Integer, Unit> onAnime, Function0<Unit> onMore, Modifier modifier, Composer $composer, int $changed, int n) {
        int $dirty;
        block27: {
            int n2;
            int n3;
            block26: {
                block25: {
                    Intrinsics.checkNotNullParameter((Object)shelf, (String)"shelf");
                    Intrinsics.checkNotNullParameter(onAnime, (String)"onAnime");
                    Intrinsics.checkNotNullParameter(onMore, (String)"onMore");
                    $composer = $composer.startRestartGroup(-1370888772);
                    $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)shelf) : $composer.changedInstance((Object)shelf)) ? 4 : 2;
                    }
                    if (($changed & 0x30) == 0) {
                        $dirty |= $composer.changed(headerFocused) ? 32 : 16;
                    }
                    if (($changed & 0x180) == 0) {
                        $dirty |= $composer.changed((Object)focusedCol) ? 256 : 128;
                    }
                    if (($changed & 0xC00) == 0) {
                        $dirty |= $composer.changedInstance(onAnime) ? 2048 : 1024;
                    }
                    if (($changed & 0x6000) == 0) {
                        $dirty |= $composer.changedInstance(onMore) ? 16384 : 8192;
                    }
                    if ((n & 0x20) == 0) break block25;
                    n3 = $dirty;
                    n2 = 196608;
                    break block26;
                }
                if (($changed & 0x30000) != 0) break block27;
                n3 = $dirty;
                n2 = $composer.changed((Object)modifier) ? 131072 : 65536;
            }
            $dirty = n3 | n2;
        }
        if ($composer.shouldExecute(($dirty & 0x12493) != 74898, $dirty & 1)) {
            Object object;
            void $this$cache$iv;
            LazyListState $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            void $composer3;
            Modifier measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            void verticalArrangement$iv;
            Function2 function2;
            Function2 value$iv;
            Arrangement.Vertical $this$cache$iv2;
            if ((n & 0x20) != 0) {
                modifier = (Modifier)Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1370888772, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfileShelfRow (ProfileLibrary.kt:138)");
            }
            LazyListState listState = LazyListStateKt.rememberLazyListState((int)0, (int)0, (Composer)$composer, (int)0, (int)3);
            Object object2 = focusedCol;
            Composer composer = $composer;
            boolean invalid$iv = ($dirty & 0x380) == 256 | $composer.changed((Object)listState);
            Object it$iv = $this$cache$iv2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                object2 = it$iv = object2;
                value$iv = (Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(focusedCol, listState, null){
                    private int label;
                    private /* synthetic */ Integer $focusedCol;
                    private /* synthetic */ LazyListState $listState;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.$focusedCol = var1_1;
                        this.$listState = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                if (this.$focusedCol == null) return Unit.INSTANCE;
                                this.label = 1;
                                if (LazyListState.animateScrollToItem$default((LazyListState)this.$listState, (int)RangesKt.coerceAtLeast((int)(this.$focusedCol - 1), (int)0), (int)0, (Continuation)((Continuation)this), (int)2, null) != object) return Unit.INSTANCE;
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)var1_1);
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        void var2_2;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                };
                $this$cache$iv2.updateRememberedValue((Object)value$iv);
                function2 = value$iv;
            } else {
                function2 = value$iv;
            }
            value$iv = function2;
            EffectsKt.LaunchedEffect((Object)object2, (Function2)value$iv, (Composer)$composer, (int)(0xE & $dirty >> 6));
            value$iv = SizeKt.fillMaxWidth$default((Modifier)modifier, (float)0.0f, (int)1, null);
            $this$cache$iv2 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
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
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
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
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            measurePolicy$iv$iv2 = PaddingKt.padding-VpY3zN4$default((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)40.0f), (float)0.0f, (int)2, null);
            Arrangement.Horizontal compositeKeyHash$iv$iv22 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10.0f));
            localMap$iv$iv = Alignment.Companion.getCenterVertically();
            void $composer$iv3 = $composer3;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy((Arrangement.Horizontal)horizontalArrangement$iv, (Alignment.Vertical)verticalAlignment$iv, (Composer)$composer$iv3, (int)54);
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
                void factory$iv$iv$iv;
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
            void $composer$iv4 = $composer$iv$iv$iv2;
            RowScope $this$ProfileShelfRow_u24lambda_u241_u240 = (RowScope)RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)shelf.getType().getTitle(), null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)20), null, (FontWeight)FontWeight.Companion.getExtraBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262058);
            String string2 = String.valueOf(shelf.getTotal());
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.7f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)12);
            FontWeight fontWeight = FontWeight.Companion.getBold();
            function02 = PaddingKt.padding-VpY3zN4((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.1f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)10.0f), (float)Dp.constructor-impl((float)3.0f));
            TextKt.Text-Nvy7gAk((String)string2, (Modifier)function02, (long)l, null, (long)l2, null, (FontWeight)fontWeight, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597824, (int)0, (int)262056);
            SpacerKt.Spacer((Modifier)RowScope.weight$default((RowScope)$this$ProfileShelfRow_u24lambda_u241_u240, (Modifier)((Modifier)Modifier.Companion), (float)1.0f, (boolean)false, (int)2, null), (Composer)$composer2, (int)0);
            ProfileLibraryKt.SeeAllLink(headerFocused, onMore, (Composer)$composer2, 0xE & $dirty >> 3 | 0x70 & $dirty >> 9);
            $composer$iv$iv$iv2.endNode();
            Object v4 = null;
            LazyListState lazyListState = listState;
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA((float)Dp.constructor-impl((float)40.0f), (float)Dp.constructor-impl((float)8.0f));
            boolean bl = false;
            Object object3 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14.0f));
            Object v9 = null;
            Object v10 = null;
            boolean bl2 = false;
            Object v12 = null;
            Object v13 = null;
            $this$ProfileShelfRow_u24lambda_u241_u240 = $composer3;
            boolean invalid$iv2 = (($dirty & 0xE) == 4 || ($dirty & 8) != 0 && $composer.changedInstance((Object)shelf)) | ($dirty & 0x380) == 256 | ($dirty & 0x1C00) == 2048;
            Object it$iv2 = $this$cache$iv.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                it$iv2 = object3;
                PaddingValues paddingValues2 = paddingValues;
                $composer2 = lazyListState;
                Function1 function1 = arg_0 -> ProfileLibraryKt.ProfileShelfRow$lambda$1$1$0(shelf, focusedCol, onAnime, arg_0);
                v4 = null;
                lazyListState = $composer2;
                paddingValues = paddingValues2;
                bl = false;
                object3 = it$iv2;
                v9 = null;
                v10 = null;
                bl2 = false;
                v12 = null;
                v13 = null;
                Function1 value$iv2 = function1;
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv2;
            }
            composer = (Function1)object;
            LazyDslKt.LazyRow(v4, (LazyListState)lazyListState, (PaddingValues)paddingValues, (boolean)bl, (Arrangement.Horizontal)object3, v9, v10, (boolean)bl2, v12, v13, (Function1)composer, (Composer)$composer3, (int)24960, (int)0, (int)1001);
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
            ProfileShelf profileShelf;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfileLibraryKt.ProfileShelfRow$lambda$2(profileShelf, (boolean)var1_1, (Integer)var2_2, (Function1)var3_3, onMore, modifier, $changed, n, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1588069004, startOffset=7809, endOffset=9257)
    private static final void PosterTile(ProfileAnimeItem item, boolean focused, Function0<Unit> onClick, Composer $composer, int $changed) {
        void var3_3;
        $composer = $composer.startRestartGroup(-1588069004);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= (($changed & 8) == 0 ? $composer.changed((Object)item) : $composer.changedInstance((Object)item)) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changed(focused) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
        }
        if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
            String string2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void $composer2;
            void measurePolicy$iv$iv2;
            void modifier$iv$iv2;
            MeasurePolicy verticalArrangement$iv;
            MeasurePolicy measurePolicy$iv;
            Object object;
            Object object2;
            Function1 value$iv;
            Composer $this$cache$iv;
            Object object3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1588069004, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.PosterTile (ProfileLibrary.kt:173)");
            }
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU()), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"posterRing", null, (Composer)$composer, (int)432, (int)8);
            State scale$delegate = AnimateAsStateKt.animateFloatAsState((float)(focused ? 1.06f : 1.0f), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, (Easing)EasingKt.getFastOutSlowInEasing(), (int)2, null)), (float)0.0f, (String)"posterScale", null, (Composer)$composer, (int)3072, (int)20);
            String string3 = item.getPoster();
            if (string3 != null) {
                String it = string3;
                object3 = StringsKt.startsWith$default((String)string3, (String)"http", (boolean)false, (int)2, null) ? it : "https://image.tmdb.org/t/p/w154" + it;
            } else {
                object3 = null;
            }
            String url = object3;
            Modifier modifier = SizeKt.width-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)PosterWidth);
            Composer composer = $composer;
            boolean invalid$iv = $composer.changed((Object)scale$delegate);
            Object it$iv = $this$cache$iv.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                modifier = invalid$iv = modifier;
                value$iv = arg_0 -> ProfileLibraryKt.PosterTile$lambda$3$0(scale$delegate, arg_0);
                $this$cache$iv.updateRememberedValue((Object)value$iv);
                object2 = value$iv;
            } else {
                object2 = it$iv;
            }
            value$iv = (Function1)object2;
            Modifier modifier2 = GraphicsLayerModifierKt.graphicsLayer((Modifier)modifier, (Function1)value$iv);
            $this$cache$iv = $composer;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                modifier2 = invalid$iv = modifier2;
                MutableInteractionSource value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv.updateRememberedValue((Object)value$iv2);
                object = value$iv2;
            } else {
                object = it$iv;
            }
            value$iv = (MutableInteractionSource)object;
            value$iv = ClickableKt.clickable-O2vRcR0$default((Modifier)modifier2, (MutableInteractionSource)value$iv, null, (boolean)false, null, null, onClick, (int)28, null);
            $this$cache$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8.0f));
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            verticalArrangement$iv = measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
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
                void factory$iv$iv$iv;
                $composer$iv$iv$iv.createNode((Function0)factory$iv$iv$iv);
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
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            State state2 = ring$delegate;
            ring$delegate = state2;
            ring$delegate = state2;
            ring$delegate = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)SizeKt.size-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)PosterWidth, (float)PosterHeight), (Shape)((Shape)PosterShape)), (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.08f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (int)2, null), (float)Dp.constructor-impl((float)2.5f), (long)((Color)state2.getValue()).unbox-impl(), (Shape)((Shape)PosterShape));
            void $composer$iv3 = $composer2;
            Alignment compositeKeyHash$iv$iv22 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)compositeKeyHash$iv$iv22, (boolean)false);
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
                void factory$iv$iv$iv;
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
            void $composer$iv4 = $composer$iv$iv$iv2;
            BoxScope cfr_ignored_1 = (BoxScope)BoxScopeInstance.INSTANCE;
            if (url != null) {
                $composer.startReplaceGroup(396211556);
                String string4 = url;
                string2 = item.getName();
                ContentScale contentScale = ContentScale.Companion.getCrop();
                function0 = SizeKt.size-VpY3zN4((Modifier)((Modifier)Modifier.Companion), (float)PosterWidth, (float)PosterHeight);
                SingletonAsyncImageKt.AsyncImage-10Xjiaw((Object)string4, (String)string2, (Modifier)function0, null, null, null, (ContentScale)contentScale, (float)0.0f, null, (int)0, (boolean)false, (Composer)$composer, (int)0x180180, (int)0, (int)1976);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(396348018);
                $composer.endReplaceGroup();
            }
            $composer$iv$iv$iv2.endNode();
            String string5 = item.getName();
            long l = Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(focused ? 1.0f : 0.8f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            long l2 = TextUnitKt.getSp((int)12);
            int n = TextOverflow.Companion.getEllipsis-gIe3tQ8();
            string2 = FontWeight.Companion.getMedium();
            TextKt.Text-Nvy7gAk((String)string5, null, (long)l, null, (long)l2, null, (FontWeight)string2, null, (long)0L, null, null, (long)0L, (int)n, (boolean)false, (int)2, (int)0, null, null, (Composer)$composer2, (int)1597440, (int)24960, (int)241578);
            $composer$iv$iv$iv.endNode();
            if (ComposerKt.isTraceInProgress()) {
                // empty if block
            }
        } else {
            $composer.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScope = var3_3.endRestartGroup();
        if (scopeUpdateScope != null) {
            void var2_2;
            void var1_1;
            ProfileAnimeItem profileAnimeItem;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfileLibraryKt.PosterTile$lambda$6(profileAnimeItem, (boolean)var1_1, (Function0)var2_2, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=1208052849, startOffset=9279, endOffset=10575)
    private static final void SeeAllLink(boolean focused, Function0<Unit> onClick, Composer $composer, int $changed) {
        void var2_2;
        $composer = $composer.startRestartGroup(1208052849);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(focused) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
        }
        if ($composer.shouldExecute(($dirty & 0x13) != 18, $dirty & 1)) {
            void $composer2;
            void measurePolicy$iv$iv;
            void modifier$iv$iv;
            void verticalAlignment$iv;
            void horizontalArrangement$iv;
            MutableInteractionSource mutableInteractionSource;
            MutableInteractionSource value$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)1208052849, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.SeeAllLink (ProfileLibrary.kt:201)");
            }
            ChristmasProfilePalette seasonal = ChristmasProfilePaletteKt.christmasProfilePalette($composer, 0);
            State ring$delegate322 = SingleValueAnimationKt.animateColorAsState-euL9pac((long)(focused ? Color.Companion.getWhite-0d7_KjU() : (seasonal != null ? ChristmasProfilePalette.getOutline-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU())), (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"seeAllRing", null, (Composer)$composer, (int)432, (int)8);
            long l = seasonal != null ? (focused ? ChristmasProfilePalette.getAction-0d7_KjU() : ChristmasProfilePalette.getCard-0d7_KjU()) : Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(focused ? 0.16f : 0.07f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null);
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac((long)l, (AnimationSpec)((AnimationSpec)AnimationSpecKt.tween$default((int)150, (int)0, null, (int)6, null)), (String)"seeAllBackground", null, (Composer)$composer, (int)432, (int)8);
            Object object = BorderKt.border-xT4_qwU((Modifier)BackgroundKt.background-bw27NRU$default((Modifier)ClipKt.clip((Modifier)((Modifier)Modifier.Companion), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50))), (long)ProfileLibraryKt.SeeAllLink$lambda$2((State<Color>)background$delegate), null, (int)2, null), (float)(focused || seasonal == null ? Dp.constructor-impl((float)2.0f) : Dp.constructor-impl((float)1.0f)), (long)ProfileLibraryKt.SeeAllLink$lambda$0((State<Color>)ring$delegate322), (Shape)((Shape)RoundedCornerShapeKt.RoundedCornerShape((int)50)));
            Composer $this$cache$iv322 = $composer;
            Object it$iv = $this$cache$iv322.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                it$iv = object;
                object = it$iv;
                value$iv = InteractionSourceKt.MutableInteractionSource();
                $this$cache$iv322.updateRememberedValue((Object)value$iv);
                mutableInteractionSource = value$iv;
            } else {
                mutableInteractionSource = value$iv;
            }
            ring$delegate322 = mutableInteractionSource;
            value$iv = ClickableKt.clickable-O2vRcR0$default((Modifier)object, (MutableInteractionSource)ring$delegate322, null, (boolean)false, null, null, onClick, (int)28, null);
            float ring$delegate322 = Dp.constructor-impl((float)16.0f);
            float $this$cache$iv322 = Dp.constructor-impl((float)10.0f);
            float f = Dp.constructor-impl((float)6.0f);
            float f2 = Dp.constructor-impl((float)6.0f);
            value$iv = PaddingKt.padding-qDBjuR0((Modifier)value$iv, (float)ring$delegate322, (float)f, (float)$this$cache$iv322, (float)f2);
            Arrangement.Horizontal ring$delegate322 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6.0f));
            Alignment.Vertical $this$cache$iv322 = Alignment.Companion.getCenterVertically();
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
            TextKt.Text-Nvy7gAk((String)"Ver todos", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)(focused ? 1.0f : 0.85f), (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)13), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)1597446, (int)0, (int)262058);
            ImageVector imageVector = ArrowForwardKt.getArrowForward((Icons.AutoMirrored.Rounded)Icons.AutoMirrored.Rounded.INSTANCE);
            long l2 = Color.Companion.getWhite-0d7_KjU();
            Modifier modifier = SizeKt.size-3ABfNKs((Modifier)((Modifier)Modifier.Companion), (float)Dp.constructor-impl((float)16.0f));
            IconKt.Icon-ww6aTOc((ImageVector)imageVector, null, (Modifier)modifier, (long)l2, (Composer)$composer2, (int)3504, (int)0);
            $composer$iv$iv$iv.endNode();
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfileLibraryKt.SeeAllLink$lambda$5(bl, (Function0)var1_1, (int)var3_3, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=487243630, startOffset=10598, endOffset=11105)
    public static final void ProfileEmptyLibrary(Composer $composer, int $changed) {
        Composer composer;
        if (($composer = $composer.startRestartGroup(487243630)).shouldExecute($changed != 0, $changed & 1)) {
            void $composer2;
            void modifier$iv$iv;
            void verticalArrangement$iv;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)487243630, (int)$changed, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.profile.ProfileEmptyLibrary (ProfileLibrary.kt:223)");
            }
            Modifier modifier = SizeKt.height-3ABfNKs((Modifier)PaddingKt.padding-VpY3zN4((Modifier)SizeKt.fillMaxWidth$default((Modifier)((Modifier)Modifier.Companion), (float)0.0f, (int)1, null), (float)Dp.constructor-impl((float)40.0f), (float)Dp.constructor-impl((float)40.0f)), (float)Dp.constructor-impl((float)160.0f));
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl((float)6.0f), Alignment.Companion.getCenterVertically());
            Composer $composer$iv = $composer;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy((Arrangement.Vertical)verticalArrangement$iv, (Alignment.Horizontal)horizontalAlignment$iv, (Composer)$composer$iv, (int)6);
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
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)vertical, (Function2)ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)localMap$iv$iv, (Function2)ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)compositeKeyHash$iv$iv, (Function2)ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Function1)ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl((Composer)$this$Layout_u24lambda_u240$iv$iv, (Object)materialized$iv$iv, (Function2)ComposeUiNode.Companion.getSetModifier());
            Composer $composer$iv2 = $composer$iv$iv$iv;
            ColumnScope cfr_ignored_0 = (ColumnScope)ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk((String)"Tu biblioteca est\u00e1 vac\u00eda", null, (long)Color.Companion.getWhite-0d7_KjU(), null, (long)TextUnitKt.getSp((int)20), null, (FontWeight)FontWeight.Companion.getBold(), null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)$composer2, (int)0x186186, (int)0, (int)262058);
            TextKt.Text-Nvy7gAk((String)"Marca animes como favoritos, vi\u00e9ndolos o para ver despu\u00e9s y aparecer\u00e1n aqu\u00ed", null, (long)Color.copy-wmQWz5c$default((long)Color.Companion.getWhite-0d7_KjU(), (float)0.55f, (float)0.0f, (float)0.0f, (float)0.0f, (int)14, null), null, (long)TextUnitKt.getSp((int)14), null, null, null, (long)0L, null, null, (long)0L, (int)0, (boolean)false, (int)0, (int)0, null, null, (Composer)modifier, (int)24966, (int)0, (int)262122);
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
            scopeUpdateScope.updateScope((arg_0, arg_1) -> ProfileLibraryKt.ProfileEmptyLibrary$lambda$1((int)var1_1, arg_0, arg_1));
            return;
        }
    }

    private static final long accentOf(ProfileListType type) {
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1: {
                return ColorKt.Color((long)4293212469L);
            }
            case 2: {
                return ColorKt.Color((long)4283215696L);
            }
            case 3: {
                return ColorKt.Color((long)4294951175L);
            }
            case 4: {
                return ColorKt.Color((long)4278238420L);
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final ImageVector iconOf(ProfileListType type) {
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1: {
                return FavoriteKt.getFavorite((Icons.Filled)Icons.INSTANCE.getDefault());
            }
            case 2: {
                return PlayArrowKt.getPlayArrow((Icons.Filled)Icons.INSTANCE.getDefault());
            }
            case 3: {
                return CheckKt.getCheck((Icons.Filled)Icons.INSTANCE.getDefault());
            }
            case 4: {
                return ScheduleKt.getSchedule((Icons.Filled)Icons.INSTANCE.getDefault());
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final long ListCard$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long ListCard$lambda$2(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final float ListCard$lambda$3(State<Float> $scale$delegate) {
        State<Float> state2 = $scale$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final long PosterTile$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final float PosterTile$lambda$1(State<Float> $scale$delegate) {
        State<Float> state2 = $scale$delegate;
        return ((Number)state2.getValue()).floatValue();
    }

    private static final long SeeAllLink$lambda$0(State<Color> $ring$delegate) {
        State<Color> state2 = $ring$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    private static final long SeeAllLink$lambda$2(State<Color> $background$delegate) {
        State<Color> state2 = $background$delegate;
        return ((Color)state2.getValue()).unbox-impl();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileListCards$lambda$0$0$0$0(Function1 $onOpen, ProfileListType $type) {
        void var1_1;
        $onOpen.invoke((Object)var1_1);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileListCards$lambda$1(ProfileLibrary $library, Integer $focusedIndex, Function1 $onOpen, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ProfileLibraryKt.ProfileListCards($library, (Integer)var1_1, (Function1<? super ProfileListType, Unit>)var2_2, (Modifier)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ListCard$lambda$4$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(ProfileLibraryKt.ListCard$lambda$3((State<Float>)$scale$delegate));
        var1_1.setScaleY(ProfileLibraryKt.ListCard$lambda$3((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ListCard$lambda$7(ProfileListType $type, int $count, boolean $focused, Function0 $onClick, Modifier $modifier, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ProfileLibraryKt.ListCard($type, (int)var1_1, (boolean)var2_2, (Function0<Unit>)var3_3, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Object ProfileShelfRow$lambda$1$1$0$0(int n, ProfileAnimeItem item) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)item, (String)"item");
        return var1_1.getAnimeId();
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileShelfRow$lambda$1$1$0(ProfileShelf $shelf, Integer $focusedCol, Function1 $onAnime, LazyListScope $this$LazyRow) {
        void var2_2;
        void var1_1;
        ProfileShelf profileShelf;
        ProfileShelf items$iv;
        void var3_3;
        Intrinsics.checkNotNullParameter((Object)$this$LazyRow, (String)"$this$LazyRow");
        $shelf = ((ProfileShelf)$shelf).getShown();
        Function2 key$iv = ProfileLibraryKt::ProfileShelfRow$lambda$1$1$0$0;
        var3_3.items(items$iv.size(), key$iv != null ? (Function1)new Function1<Integer, Object>(key$iv, (List)((Object)items$iv)){
            private /* synthetic */ Function2 $key;
            private /* synthetic */ List $items;
            {
                void var2_2;
                void var1_1;
                this.$key = var1_1;
                this.$items = var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                return this.$key.invoke((Object)index, this.$items.get((int)var1_1));
            }
        } : null, (Function1)new Function1<Integer, Object>((List)((Object)items$iv)){
            private /* synthetic */ List $items;
            {
                void var1_1;
                this.$items = var1_1;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(int index) {
                void var1_1;
                this.$items.get((int)var1_1);
                return null;
            }
        }, (Function4)ComposableLambdaKt.composableLambdaInstance((int)2039820996, (boolean)true, (Object)new Function4<LazyItemScope, Integer, Composer, Integer, Unit>((List)((Object)profileShelf), (Integer)var1_1, (Function1)var2_2){
            private /* synthetic */ List $items;
            private /* synthetic */ Integer $focusedCol$inlined;
            private /* synthetic */ Function1 $onAnime$inlined;
            {
                void var1_1;
                this.$items = var1_1;
                this.$focusedCol$inlined = n;
                this.$onAnime$inlined = function1;
            }

            /*
             * WARNING - void declaration
             */
            @Composable
            @FunctionKeyMeta(key=2039820996, startOffset=10821, endOffset=10863)
            private void invoke(LazyItemScope $this$items2, int it2, Composer $composer, int $changed) {
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed((Object)$this$items2) ? 4 : 2;
                }
                if (($changed & 0x30) == 0) {
                    $dirty |= $composer.changed(it2) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 0x93) != 146, $dirty & 1)) {
                    void var2_4;
                    void var1_2;
                    Object object;
                    void $this$cache$iv;
                    void $changed2;
                    Function0 item;
                    void $composer2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart((int)2039820996, (int)$dirty, (int)-1, (String)"androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                    }
                    int $this$items2 = 0xE & $dirty | 0x70 & $dirty;
                    Composer it2 = $composer;
                    $composer = (ProfileAnimeItem)this.$items.get(it2);
                    int index22 = it2;
                    $composer2.startReplaceGroup(1997395307);
                    Object object2 = item;
                    Integer n = this.$focusedCol$inlined;
                    boolean bl = n != null && n == index22;
                    void index22 = $composer2;
                    boolean invalid$iv = $composer2.changed((Object)this.$onAnime$inlined) | (($changed2 & 0x380 ^ 0x180) > 256 && $composer2.changedInstance((Object)item) || ($changed2 & 0x180) == 256);
                    Object it$iv = $this$cache$iv.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        void value$iv;
                        boolean bl2 = bl;
                        it$iv = object2;
                        item = (Function0)new Function0<Unit>((Function1<? super Integer, Unit>)this.$onAnime$inlined, (ProfileAnimeItem)item){
                            private /* synthetic */ Function1<Integer, Unit> $onAnime;
                            private /* synthetic */ ProfileAnimeItem $item;
                            {
                                void var2_2;
                                void var1_1;
                                this.$onAnime = var1_1;
                                this.$item = var2_2;
                            }

                            private void invoke() {
                                this.$onAnime.invoke((Object)this.$item.getAnimeId());
                            }
                        };
                        object2 = it$iv;
                        bl = bl2;
                        $this$cache$iv.updateRememberedValue((Object)value$iv);
                        object = var3_5;
                    } else {
                        object = it$iv;
                    }
                    Function0 function0 = (Function0)object;
                    ProfileLibraryKt.access$PosterTile((ProfileAnimeItem)object2, bl, function0, (Composer)$composer2, ProfileAnimeItem.$stable | 0xE & var1_2 >> 6);
                    var2_4.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        return;
                    }
                } else {
                    var3_5.skipToGroupEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit ProfileShelfRow$lambda$2(ProfileShelf $shelf, boolean $headerFocused, Integer $focusedCol, Function1 $onAnime, Function0 $onMore, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ProfileLibraryKt.ProfileShelfRow($shelf, (boolean)var1_1, (Integer)var2_2, (Function1<? super Integer, Unit>)var3_3, (Function0<Unit>)$onMore, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)), $$default);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PosterTile$lambda$3$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        State state2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$graphicsLayer, (String)"$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(ProfileLibraryKt.PosterTile$lambda$1((State<Float>)$scale$delegate));
        var1_1.setScaleY(ProfileLibraryKt.PosterTile$lambda$1((State<Float>)state2));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit PosterTile$lambda$6(ProfileAnimeItem $item, boolean $focused, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        ProfileLibraryKt.PosterTile($item, (boolean)var1_1, (Function0<Unit>)var2_2, $composer, RecomposeScopeImplKt.updateChangedFlags((int)(var3_3 | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SeeAllLink$lambda$5(boolean $focused, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        void var2_2;
        void var3_3;
        void var1_1;
        ProfileLibraryKt.SeeAllLink($focused, (Function0<Unit>)var1_1, (Composer)var3_3, RecomposeScopeImplKt.updateChangedFlags((int)(var2_2 | 1)));
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEmptyLibrary$lambda$1(int $$changed, Composer $composer, int $force) {
        int n;
        ProfileLibraryKt.ProfileEmptyLibrary($composer, RecomposeScopeImplKt.updateChangedFlags((int)(n | 1)));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$PosterTile(ProfileAnimeItem item, boolean focused, Function0 onClick, Composer $composer, int $changed) {
        void var3_3;
        void var2_2;
        void var1_1;
        ProfileLibraryKt.PosterTile(item, (boolean)var1_1, (Function0<Unit>)var2_2, (Composer)var3_3, $changed);
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ProfileListType.values().length];
            try {
                nArray[ProfileListType.FAVORITES.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.WATCHING.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.COMPLETED.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[ProfileListType.WATCH_LATER.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

