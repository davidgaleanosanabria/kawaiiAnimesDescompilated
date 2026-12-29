package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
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
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import coil3.compose.SingletonAsyncImageKt;
import com.darkdeveloper.kawaiianimes.domain.model.ProfileAnimeItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.ImageResourcesKt;

/* JADX INFO: compiled from: ProfileLibrary.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileLibraryKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000p\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\u001aO\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0001b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010\u0013\u001aM\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0003b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010\u001f\u001ae\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001c2\b\u0010$\u001a\u0004\u0018\u00010\r2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u000f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u001e2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0001b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010'\u001a=\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020*2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001eH\u0003b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010+\u001a5\u0010,\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001eH\u0003b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010-\u001a\u001f\u0010.\u001a\u00020\tH\u0001b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010/\u001a\u0015\u00100\u001a\u0002012\u0006\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0002\u00102\u001a\u0010\u00103\u001a\u0002042\u0006\u0010\u0019\u001a\u00020\u0010H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004¨\u00065²\u0006\n\u00106\u001a\u000201X\u008a\u0084\u0002²\u0006\n\u00107\u001a\u000201X\u008a\u0084\u0002²\u0006\n\u00108\u001a\u000209X\u008a\u0084\u0002²\u0006\n\u00106\u001a\u000201X\u008a\u0084\u0002²\u0006\n\u00108\u001a\u000209X\u008a\u0084\u0002²\u0006\n\u00106\u001a\u000201X\u008a\u0084\u0002²\u0006\n\u00107\u001a\u000201X\u008a\u0084\u0002"}, d2 = {"CardShape", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "CardHeight", "Landroidx/compose/ui/unit/Dp;", "F", "PosterShape", "PosterWidth", "PosterHeight", "ProfileListCards", "", "library", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibrary;", "focusedIndex", "", "onOpen", "Lkotlin/Function1;", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibrary;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ListCard", "type", "count", "focused", "", "onClick", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;IZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "ProfileShelfRow", "shelf", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf;", "headerFocused", "focusedCol", "onAnime", "onMore", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileShelf;ZLjava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PosterTile", "item", "Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/ProfileAnimeItem;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SeeAllLink", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ProfileEmptyLibrary", "(Landroidx/compose/runtime/Composer;I)V", "accentOf", "Landroidx/compose/ui/graphics/Color;", "(Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileListType;)J", "iconOf", "Landroidx/compose/ui/graphics/vector/ImageVector;", "KawaiiAnimesKMP:composeApp", "ring", "background", "scale", ""})
@SourceDebugExtension({"SMAP\nProfileLibrary.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileLibrary.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibraryKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,247:1\n142#2:248\n142#2:249\n142#2:301\n142#2:340\n142#2:341\n142#2:370\n142#2:402\n142#2:407\n142#2:457\n142#2:489\n142#2:490\n142#2:519\n142#2:524\n142#2:525\n142#2:548\n148#2:580\n142#2:621\n142#2:628\n142#2:629\n142#2:658\n142#2:663\n142#2:664\n142#2:720\n142#2:721\n142#2:722\n142#2:723\n142#2:724\n99#3:250\n97#3,8:251\n106#3:293\n99#3,6:342\n106#3:446\n99#3,6:491\n106#3:523\n99#3,6:630\n106#3:662\n81#4,6:259\n88#4,6:274\n96#4:292\n81#4,6:318\n88#4,6:333\n81#4,6:348\n88#4,6:363\n81#4,6:380\n88#4,6:395\n96#4:405\n81#4,6:417\n88#4,6:432\n96#4:441\n96#4:445\n96#4:449\n81#4,6:467\n88#4,6:482\n81#4,6:497\n88#4,6:512\n96#4:522\n96#4:534\n81#4,6:558\n88#4,6:573\n81#4,6:591\n88#4,6:606\n96#4:615\n96#4:619\n81#4,6:636\n88#4,6:651\n96#4:661\n81#4,6:674\n88#4,6:689\n96#4:698\n402#5,9:265\n411#5:280\n412#5,2:290\n402#5,9:324\n411#5:339\n402#5,9:354\n411#5:369\n402#5,9:386\n411#5:401\n412#5,2:403\n402#5,9:423\n411#5,3:438\n412#5,2:443\n412#5,2:447\n402#5,9:473\n411#5:488\n402#5,9:503\n411#5:518\n412#5,2:520\n412#5,2:532\n402#5,9:564\n411#5:579\n402#5,9:597\n411#5,3:612\n412#5,2:617\n402#5,9:642\n411#5:657\n412#5,2:659\n402#5,9:680\n411#5,3:695\n2208#6,2:281\n2210#6:289\n1047#7,6:283\n1047#7,6:295\n1047#7,6:302\n1047#7,6:451\n1047#7,6:526\n1047#7,6:536\n1047#7,6:542\n1047#7,6:622\n1#8:294\n70#9:308\n67#9,9:309\n70#9:371\n68#9,8:372\n77#9:406\n77#9:450\n70#9:581\n67#9,9:582\n77#9:616\n87#10:408\n85#10,8:409\n94#10:442\n87#10:458\n85#10,8:459\n94#10:535\n87#10:549\n85#10,8:550\n94#10:620\n87#10:665\n85#10,8:666\n94#10:699\n85#11:700\n85#11:701\n85#11:702\n85#11:703\n85#11:704\n85#11:705\n85#11:706\n205#12,13:707\n*S KotlinDebug\n*F\n+ 1 ProfileLibrary.kt\ncom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibraryKt\n*L\n73#1:248\n74#1:249\n106#1:301\n116#1:340\n117#1:341\n120#1:370\n121#1:402\n123#1:407\n144#1:457\n146#1:489\n147#1:490\n156#1:519\n163#1:524\n164#1:525\n186#1:548\n193#1:580\n212#1:621\n214#1:628\n215#1:629\n219#1:658\n226#1:663\n227#1:664\n59#1:720\n60#1:721\n61#1:722\n62#1:723\n63#1:724\n72#1:250\n72#1:251,8\n72#1:293\n115#1:342,6\n115#1:446\n145#1:491,6\n145#1:523\n208#1:630,6\n208#1:662\n72#1:259,6\n72#1:274,6\n72#1:292\n97#1:318,6\n97#1:333,6\n115#1:348,6\n115#1:363,6\n120#1:380,6\n120#1:395,6\n120#1:405\n123#1:417,6\n123#1:432,6\n123#1:441\n115#1:445\n97#1:449\n144#1:467,6\n144#1:482,6\n145#1:497,6\n145#1:512,6\n145#1:522\n144#1:534\n178#1:558,6\n178#1:573,6\n188#1:591,6\n188#1:606,6\n188#1:615\n178#1:619\n208#1:636,6\n208#1:651,6\n208#1:661\n225#1:674,6\n225#1:689,6\n225#1:698\n72#1:265,9\n72#1:280\n72#1:290,2\n97#1:324,9\n97#1:339\n115#1:354,9\n115#1:369\n120#1:386,9\n120#1:401\n120#1:403,2\n123#1:423,9\n123#1:438,3\n115#1:443,2\n97#1:447,2\n144#1:473,9\n144#1:488\n145#1:503,9\n145#1:518\n145#1:520,2\n144#1:532,2\n178#1:564,9\n178#1:579\n188#1:597,9\n188#1:612,3\n178#1:617,2\n208#1:642,9\n208#1:657\n208#1:659,2\n225#1:680,9\n225#1:695,3\n76#1:281,2\n76#1:289\n81#1:283,6\n100#1:295,6\n107#1:302,6\n141#1:451,6\n165#1:526,6\n181#1:536,6\n185#1:542,6\n213#1:622,6\n97#1:308\n97#1:309,9\n120#1:371\n120#1:372,8\n120#1:406\n97#1:450\n188#1:581\n188#1:582,9\n188#1:616\n123#1:408\n123#1:409,8\n123#1:442\n144#1:458\n144#1:459,8\n144#1:535\n178#1:549\n178#1:550,8\n178#1:620\n225#1:665\n225#1:666,8\n225#1:699\n92#1:700\n95#1:701\n96#1:702\n175#1:703\n176#1:704\n204#1:705\n207#1:706\n166#1:707,13\n*E\n"})
public final class ProfileLibraryKt {
    private static final RoundedCornerShape CardShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20.0f));
    private static final float CardHeight = Dp.constructor-impl(112.0f);
    private static final RoundedCornerShape PosterShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f));
    private static final float PosterWidth = Dp.constructor-impl(132.0f);
    private static final float PosterHeight = Dp.constructor-impl(190.0f);

    /* JADX INFO: compiled from: ProfileLibrary.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileLibraryKt$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProfileListType.values().length];
            try {
                iArr[ProfileListType.FAVORITES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProfileListType.WATCHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProfileListType.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProfileListType.WATCH_LATER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit ProfileListCards$lambda$1(ProfileLibrary $library, Integer $focusedIndex, Function1 $onOpen, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        ProfileListCards($library, $focusedIndex, $onOpen, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit ListCard$lambda$7(ProfileListType $type, int $count, boolean $focused, Function0 $onClick, Modifier $modifier, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        ListCard($type, $count, $focused, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ProfileShelfRow$lambda$2(ProfileShelf $shelf, boolean $headerFocused, Integer $focusedCol, Function1 $onAnime, Function0 $onMore, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        ProfileShelfRow($shelf, $headerFocused, $focusedCol, $onAnime, $onMore, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit PosterTile$lambda$6(ProfileAnimeItem $item, boolean $focused, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        PosterTile($item, $focused, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit SeeAllLink$lambda$5(boolean $focused, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        SeeAllLink($focused, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit ProfileEmptyLibrary$lambda$1(int $$changed, Composer $composer, int $force) {
        ProfileEmptyLibrary($composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:50:0x0179  */
    /* JADX WARN: Code duplicated, block: B:53:0x018d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0199  */
    /* JADX WARN: Code duplicated, block: B:58:0x021f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0233  */
    /* JADX WARN: Code duplicated, block: B:67:0x0267  */
    /* JADX WARN: Code duplicated, block: B:70:0x0278  */
    /* JADX WARN: Code duplicated, block: B:71:0x027c  */
    /* JADX WARN: Code duplicated, block: B:76:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:82:0x0307  */
    /* JADX WARN: Code duplicated, block: B:85:0x0319  */
    /* JADX WARN: Code duplicated, block: B:88:0x032d A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 299235698, startOffset = 3010, endOffset = 3650)
    @Composable
    public static final void ProfileListCards(ProfileLibrary library, Integer focusedIndex, Function1<? super ProfileListType, Unit> function1, Modifier modifier, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        RowScope $this$ProfileListCards_u24lambda_u240;
        int index$iv;
        int index;
        ProfileListType type;
        ProfileListType profileListType;
        int size;
        boolean z2;
        boolean z3;
        boolean invalid$iv;
        Object obj;
        Intrinsics.checkNotNullParameter(library, "library");
        Intrinsics.checkNotNullParameter(function1, "onOpen");
        Composer $composer2 = $composer.startRestartGroup(299235698);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(library) : $composer2.changedInstance(library) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focusedIndex) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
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
                    ComposerKt.traceEventStart(299235698, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileListCards (ProfileLibrary.kt:70)");
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(40.0f), 0.0f, 2, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 6);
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
                $this$ProfileListCards_u24lambda_u240 = RowScopeInstance.INSTANCE;
                $composer2.startReplaceGroup(-834423689);
                Iterable $this$forEachIndexed$iv = ProfileListType.getEntries();
                index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    index = index$iv;
                    index$iv++;
                    if (index < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    type = (ProfileListType) item$iv;
                    profileListType = type;
                    size = library.items(type).size();
                    if (focusedIndex == null && focusedIndex.intValue() == index) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (($dirty & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv = z3 | $composer2.changed(type.ordinal());
                    Object it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = () -> {
                            return ProfileListCards$lambda$0$0$0$0(r0, r1);
                        };
                        profileListType = profileListType;
                        size = size;
                        z2 = z2;
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    ListCard(profileListType, size, z2, (Function0) obj, RowScope.weight$default($this$ProfileListCards_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                }
                $composer2.endReplaceGroup();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return ProfileListCards$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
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
                ComposerKt.traceEventStart(299235698, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileListCards (ProfileLibrary.kt:70)");
            }
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(40.0f), 0.0f, 2, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 6);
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
            $this$ProfileListCards_u24lambda_u240 = RowScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(-834423689);
            Iterable $this$forEachIndexed$iv2 = ProfileListType.getEntries();
            index$iv = 0;
            while (r0.hasNext()) {
                index = index$iv;
                index$iv++;
                if (index < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                type = (ProfileListType) item$iv;
                profileListType = type;
                size = library.items(type).size();
                if (focusedIndex == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (($dirty & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z3 | $composer2.changed(type.ordinal());
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv) {
                    Object value$iv2 = () -> {
                        return ProfileListCards$lambda$0$0$0$0(r0, r1);
                    };
                    profileListType = profileListType;
                    size = size;
                    z2 = z2;
                    $composer2.updateRememberedValue(value$iv2);
                    obj = value$iv2;
                } else {
                    Object value$iv3 = () -> {
                        return ProfileListCards$lambda$0$0$0$0(r0, r1);
                    };
                    profileListType = profileListType;
                    size = size;
                    z2 = z2;
                    $composer2.updateRememberedValue(value$iv3);
                    obj = value$iv3;
                }
                ListCard(profileListType, size, z2, (Function0) obj, RowScope.weight$default($this$ProfileListCards_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
            }
            $composer2.endReplaceGroup();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return ProfileListCards$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final Unit ProfileListCards$lambda$0$0$0$0(Function1 $onOpen, ProfileListType $type) {
        $onOpen.invoke($type);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -774204334, startOffset = 3672, endOffset = 6067)
    @Composable
    private static final void ListCard(ProfileListType type, int count, boolean focused, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        long jM1599getOutline0d7_KjU;
        long jM1600getAction0d7_KjU;
        Object obj;
        Object obj2;
        Composer $composer2 = $composer.startRestartGroup(-774204334);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(type.ordinal()) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(count) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(focused) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(modifier) ? 16384 : 8192;
        }
        if (!$composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-774204334, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ListCard (ProfileLibrary.kt:88)");
            }
            long accent = accentOf(type);
            ChristmasProfilePalette seasonal = ChristmasProfilePaletteKt.christmasProfilePalette($composer2, 0);
            if (focused) {
                jM1599getOutline0d7_KjU = Color.Companion.getWhite-0d7_KjU();
            } else {
                jM1599getOutline0d7_KjU = seasonal != null ? ChristmasProfilePalette.m1599getOutline0d7_KjU() : Color.Companion.getTransparent-0d7_KjU();
            }
            String str = "listRing";
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(jM1599getOutline0d7_KjU, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "listRing", (Function1) null, $composer2, 432, 8);
            if (seasonal != null) {
                jM1600getAction0d7_KjU = focused ? ChristmasProfilePalette.m1600getAction0d7_KjU() : ChristmasProfilePalette.m1598getCard0d7_KjU();
            } else {
                str = null;
                jM1600getAction0d7_KjU = Color.copy-wmQWz5c$default(accent, focused ? 0.26f : 0.13f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(jM1600getAction0d7_KjU, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "listBackground", (Function1) null, $composer2, 432, 8);
            State scale$delegate = AnimateAsStateKt.animateFloatAsState(focused ? 1.03f : 1.0f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "listScale", (Function1) null, $composer2, 3072, 20);
            Modifier modifier2 = SizeKt.height-3ABfNKs(modifier, CardHeight);
            boolean invalid$iv = $composer2.changed(scale$delegate);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v1) -> {
                    return ListCard$lambda$4$0(r0, v1);
                };
                modifier2 = modifier2;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifier3 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifier2, (Function1) obj), CardShape), ListCard$lambda$2(background$delegate), (Shape) null, 2, (Object) null), (focused || seasonal == null) ? Dp.constructor-impl(2.0f) : Dp.constructor-impl(1.0f), ListCard$lambda$0(ring$delegate), CardShape);
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                modifier3 = modifier3;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(modifier3, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null);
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
            BoxScope $this$ListCard_u24lambda_u246 = BoxScopeInstance.INSTANCE;
            ImageKt.Image(ImageResourcesKt.painterResource(ProfileListMascotKt.profileListMascot(type, $composer2, 14 & $dirty), $composer2, 0), (String) null, SizeKt.fillMaxWidth(SizeKt.fillMaxHeight($this$ListCard_u24lambda_u246.align(Modifier.Companion, Alignment.Companion.getBottomEnd()), 0.96f), 0.42f), (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, $composer2, 24624 | Painter.$stable, 104);
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(20.0f), 0.0f, 2, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, 54);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(44.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(accent, 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(iconOf(type), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), accent, $composer2, 432, 0);
            $composer2.endNode();
            Modifier modifier$iv4 = SizeKt.fillMaxWidth(Modifier.Companion, 0.55f);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2.0f));
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 6);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(String.valueOf(count), (Modifier) null, seasonal != null ? ChristmasProfilePalette.m1601getText0d7_KjU() : Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(26), (FontStyle) null, FontWeight.Companion.getBlack(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440, 24576, 245674);
            TextKt.Text-Nvy7gAk(type.getTitle(), (Modifier) null, seasonal != null ? ChristmasProfilePalette.m1602getMuted0d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 1597440, 24960, 241578);
            $composer2.endNode();
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return ListCard$lambda$7(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    private static final long ListCard$lambda$0(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final long ListCard$lambda$2(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final float ListCard$lambda$3(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    private static final Unit ListCard$lambda$4$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(ListCard$lambda$3($scale$delegate));
        $this$graphicsLayer.setScaleY(ListCard$lambda$3($scale$delegate));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0502  */
    /* JADX WARN: Code duplicated, block: B:101:0x0506  */
    /* JADX WARN: Code duplicated, block: B:107:0x0528  */
    /* JADX WARN: Code duplicated, block: B:112:0x057d  */
    /* JADX WARN: Code duplicated, block: B:115:0x058f  */
    /* JADX WARN: Code duplicated, block: B:118:0x05a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0113  */
    /* JADX WARN: Code duplicated, block: B:53:0x0117  */
    /* JADX WARN: Code duplicated, block: B:56:0x0124  */
    /* JADX WARN: Code duplicated, block: B:58:0x012c  */
    /* JADX WARN: Code duplicated, block: B:61:0x013a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0160  */
    /* JADX WARN: Code duplicated, block: B:65:0x0164  */
    /* JADX WARN: Code duplicated, block: B:70:0x018a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0235  */
    /* JADX WARN: Code duplicated, block: B:77:0x0249  */
    /* JADX WARN: Code duplicated, block: B:78:0x0255  */
    /* JADX WARN: Code duplicated, block: B:81:0x0335  */
    /* JADX WARN: Code duplicated, block: B:84:0x0349  */
    /* JADX WARN: Code duplicated, block: B:85:0x0355  */
    /* JADX WARN: Code duplicated, block: B:92:0x04df  */
    /* JADX WARN: Code duplicated, block: B:96:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:97:0x04f4  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1370888772, startOffset = 6090, endOffset = 7787)
    @Composable
    public static final void ProfileShelfRow(ProfileShelf shelf, boolean headerFocused, Integer focusedCol, Function1<? super Integer, Unit> function1, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        LazyListState listState;
        Object it$iv;
        boolean z2;
        boolean invalid$iv;
        Object obj;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Modifier modifier2;
        LazyListState lazyListState;
        PaddingValues paddingValues;
        boolean z3;
        Arrangement.Horizontal horizontal;
        Alignment.Vertical vertical;
        FlingBehavior flingBehavior;
        boolean z4;
        OverscrollEffect overscrollEffect;
        LazyLayoutCacheWindow lazyLayoutCacheWindow;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean invalid$iv2;
        Object obj2;
        Intrinsics.checkNotNullParameter(shelf, "shelf");
        Intrinsics.checkNotNullParameter(function1, "onAnime");
        Intrinsics.checkNotNullParameter(function0, "onMore");
        Composer $composer2 = $composer.startRestartGroup(-1370888772);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(shelf) : $composer2.changedInstance(shelf) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(headerFocused) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(focusedCol) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if ((i & 32) == 0) {
            if (($changed & 196608) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 131072 : 65536;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                $composer2.skipToGroupEnd();
            } else {
                if ((i & 32) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1370888772, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileShelfRow (ProfileLibrary.kt:138)");
                }
                listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                it$iv = focusedCol;
                if (($dirty & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2 | $composer2.changed(listState);
                Object it$iv2 = $composer2.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function2) new ProfileLibraryKt$ProfileShelfRow$1$1(focusedCol, listState, null);
                    it$iv = it$iv;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv2;
                }
                EffectsKt.LaunchedEffect(it$iv, (Function2) obj, $composer2, 14 & ($dirty >> 6));
                Modifier modifier$iv = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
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
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(40.0f), 0.0f, 2, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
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
                RowScope $this$ProfileShelfRow_u24lambda_u241_u240 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(shelf.getType().getTitle(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
                TextKt.Text-Nvy7gAk(String.valueOf(shelf.getTotal()), PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(10.0f), Dp.constructor-impl(3.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262056);
                SpacerKt.Spacer(RowScope.weight$default($this$ProfileShelfRow_u24lambda_u241_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
                SeeAllLink(headerFocused, function0, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 9)));
                $composer2.endNode();
                modifier2 = null;
                lazyListState = listState;
                paddingValues = PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(40.0f), Dp.constructor-impl(8.0f));
                z3 = false;
                horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                vertical = null;
                flingBehavior = null;
                z4 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(shelf))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (($dirty & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z8 = z5 | z6;
                if (($dirty & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                invalid$iv2 = z8 | z7;
                Object it$iv3 = $composer2.rememberedValue();
                if (!invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (v3) -> {
                        return ProfileShelfRow$lambda$1$1$0(r0, r1, r2, v3);
                    };
                    modifier2 = null;
                    lazyListState = lazyListState;
                    paddingValues = paddingValues;
                    z3 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z4 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv3;
                }
                LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z3, horizontal, vertical, flingBehavior, z4, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, $composer2, 24960, 0, 1001);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return ProfileShelfRow$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 196608;
        $dirty = i2 | i3;
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if ((i & 32) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1370888772, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileShelfRow (ProfileLibrary.kt:138)");
            }
            listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            it$iv = focusedCol;
            if (($dirty & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            invalid$iv = z2 | $composer2.changed(listState);
            Object it$iv4 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv3 = (Function2) new ProfileLibraryKt$ProfileShelfRow$1$1(focusedCol, listState, null);
                it$iv = it$iv;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            } else {
                Object value$iv4 = (Function2) new ProfileLibraryKt$ProfileShelfRow$1$1(focusedCol, listState, null);
                it$iv = it$iv;
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            }
            EffectsKt.LaunchedEffect(it$iv, (Function2) obj, $composer2, 14 & ($dirty >> 6));
            Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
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
            Modifier modifier$iv4 = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(40.0f), 0.0f, 2, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, 54);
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
            RowScope $this$ProfileShelfRow_u24lambda_u241_u241 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(shelf.getType().getTitle(), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262058);
            TextKt.Text-Nvy7gAk(String.valueOf(shelf.getTotal()), PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(10.0f), Dp.constructor-impl(3.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597824, 0, 262056);
            SpacerKt.Spacer(RowScope.weight$default($this$ProfileShelfRow_u24lambda_u241_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer2, 0);
            SeeAllLink(headerFocused, function0, $composer2, (14 & ($dirty >> 3)) | (112 & ($dirty >> 9)));
            $composer2.endNode();
            modifier2 = null;
            lazyListState = listState;
            paddingValues = PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(40.0f), Dp.constructor-impl(8.0f));
            z3 = false;
            horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            vertical = null;
            flingBehavior = null;
            z4 = false;
            overscrollEffect = null;
            lazyLayoutCacheWindow = null;
            if (($dirty & 14) != 4) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (($dirty & 896) == 256) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z9 = z5 | z6;
            if (($dirty & 7168) == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            invalid$iv2 = z9 | z7;
            Object it$iv5 = $composer2.rememberedValue();
            if (!invalid$iv2) {
                Object value$iv5 = (v3) -> {
                    return ProfileShelfRow$lambda$1$1$0(r0, r1, r2, v3);
                };
                modifier2 = null;
                lazyListState = lazyListState;
                paddingValues = paddingValues;
                z3 = false;
                horizontal = horizontal;
                vertical = null;
                flingBehavior = null;
                z4 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv5);
                obj2 = value$iv5;
            } else {
                Object value$iv6 = (v3) -> {
                    return ProfileShelfRow$lambda$1$1$0(r0, r1, r2, v3);
                };
                modifier2 = null;
                lazyListState = lazyListState;
                paddingValues = paddingValues;
                z3 = false;
                horizontal = horizontal;
                vertical = null;
                flingBehavior = null;
                z4 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv6);
                obj2 = value$iv6;
            }
            LazyDslKt.LazyRow(modifier2, lazyListState, paddingValues, z3, horizontal, vertical, flingBehavior, z4, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj2, $composer2, 24960, 0, 1001);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier4 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return ProfileShelfRow$lambda$2(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final Object ProfileShelfRow$lambda$1$1$0$0(int i, ProfileAnimeItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Integer.valueOf(item.getAnimeId());
    }

    private static final Unit ProfileShelfRow$lambda$1$1$0(ProfileShelf $shelf, final Integer $focusedCol, final Function1 $onAnime, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final List<ProfileAnimeItem> shown = $shelf.getShown();
        final Function2 key$iv = (v0, v1) -> {
            return ProfileShelfRow$lambda$1$1$0$0(v0, v1);
        };
        $this$LazyRow.items(shown.size(), key$iv != null ? new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.profile.ProfileLibraryKt$ProfileShelfRow$lambda$1$1$0$$inlined$itemsIndexed$default$1
            private Object invoke(int index) {
                return key$iv.invoke(Integer.valueOf(index), shown.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                int iIntValue = ((Number) p1).intValue();
                return key$iv.invoke(Integer.valueOf(iIntValue), shown.get(iIntValue));
            }
        } : null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.profile.ProfileLibraryKt$ProfileShelfRow$lambda$1$1$0$$inlined$itemsIndexed$default$2
            private Object invoke(int index) {
                shown.get(index);
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                shown.get(((Number) p1).intValue());
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.profile.ProfileLibraryKt$ProfileShelfRow$lambda$1$1$0$$inlined$itemsIndexed$default$3
            @FunctionKeyMeta(key = 2039820996, startOffset = 10821, endOffset = 10863)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                }
                int $changed2 = (14 & $dirty) | (112 & $dirty);
                ProfileAnimeItem item = (ProfileAnimeItem) shown.get(it);
                $composer.startReplaceGroup(1997395307);
                ProfileAnimeItem profileAnimeItem = item;
                Integer num = $focusedCol;
                boolean z = num != null && num.intValue() == it;
                boolean invalid$iv = $composer.changed($onAnime) | (((($changed2 & 896) ^ 384) > 256 && $composer.changedInstance(item)) || ($changed2 & 384) == 256);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function0) new ProfileLibraryKt$ProfileShelfRow$2$2$1$2$1$1($onAnime, item);
                    profileAnimeItem = profileAnimeItem;
                    z = z;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                ProfileLibraryKt.PosterTile(profileAnimeItem, z, (Function0) obj, $composer, ProfileAnimeItem.$stable | (14 & ($changed2 >> 6)));
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                Object obj;
                LazyItemScope lazyItemScope = (LazyItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2039820996, i, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:215)");
                    }
                    int i2 = (14 & i) | (112 & i);
                    ProfileAnimeItem profileAnimeItem = (ProfileAnimeItem) shown.get(iIntValue);
                    composer.startReplaceGroup(1997395307);
                    ProfileAnimeItem profileAnimeItem2 = profileAnimeItem;
                    Integer num = $focusedCol;
                    boolean z = num != null && num.intValue() == iIntValue;
                    boolean zChanged = composer.changed($onAnime) | ((((i2 & 896) ^ 384) > 256 && composer.changedInstance(profileAnimeItem)) || (i2 & 384) == 256);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        ProfileLibraryKt$ProfileShelfRow$2$2$1$2$1$1 profileLibraryKt$ProfileShelfRow$2$2$1$2$1$1 = new ProfileLibraryKt$ProfileShelfRow$2$2$1$2$1$1($onAnime, profileAnimeItem);
                        profileAnimeItem2 = profileAnimeItem2;
                        z = z;
                        composer.updateRememberedValue(profileLibraryKt$ProfileShelfRow$2$2$1$2$1$1);
                        obj = profileLibraryKt$ProfileShelfRow$2$2$1$2$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    ProfileLibraryKt.PosterTile(profileAnimeItem2, z, (Function0) obj, composer, ProfileAnimeItem.$stable | (14 & (i2 >> 6)));
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    private static final float PosterTile$lambda$1(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1588069004, startOffset = 7809, endOffset = 9257)
    @Composable
    public static final void PosterTile(ProfileAnimeItem item, boolean focused, Function0<Unit> function0, Composer $composer, int $changed) {
        String str;
        Object obj;
        Object obj2;
        Composer $composer2 = $composer.startRestartGroup(-1588069004);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(item) : $composer2.changedInstance(item) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(focused) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if ($composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1588069004, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.PosterTile (ProfileLibrary.kt:173)");
            }
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(focused ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getTransparent-0d7_KjU(), AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "posterRing", (Function1) null, $composer2, 432, 8);
            State scale$delegate = AnimateAsStateKt.animateFloatAsState(focused ? 1.06f : 1.0f, AnimationSpecKt.tween$default(150, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "posterScale", (Function1) null, $composer2, 3072, 20);
            String it = item.getPoster();
            if (it != null) {
                str = StringsKt.startsWith$default(it, "http", false, 2, (Object) null) ? it : "https://image.tmdb.org/t/p/w154" + it;
            } else {
                str = null;
            }
            String url = str;
            Modifier modifier = SizeKt.width-3ABfNKs(Modifier.Companion, PosterWidth);
            boolean invalid$iv = $composer2.changed(scale$delegate);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v1) -> {
                    return PosterTile$lambda$3$0(r0, v1);
                };
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) obj);
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                modifierGraphicsLayer = modifierGraphicsLayer;
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            Modifier modifier$iv = ClickableKt.clickable-O2vRcR0$default(modifierGraphicsLayer, (MutableInteractionSource) obj2, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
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
            Modifier modifier$iv2 = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-VpY3zN4(Modifier.Companion, PosterWidth, PosterHeight), PosterShape), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(2.5f), ((Color) ring$delegate.getValue()).unbox-impl(), PosterShape);
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            if (url != null) {
                $composer2.startReplaceGroup(396211556);
                SingletonAsyncImageKt.AsyncImage-10Xjiaw(url, item.getName(), SizeKt.size-VpY3zN4(Modifier.Companion, PosterWidth, PosterHeight), (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getCrop(), 0.0f, (ColorFilter) null, 0, false, $composer2, 1573248, 0, 1976);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(396348018);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            TextKt.Text-Nvy7gAk(item.getName(), (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), focused ? 1.0f : 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer2, 1597440, 24960, 241578);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return PosterTile$lambda$6(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    private static final Unit PosterTile$lambda$3$0(State $scale$delegate, GraphicsLayerScope $this$graphicsLayer) {
        Intrinsics.checkNotNullParameter($this$graphicsLayer, "$this$graphicsLayer");
        $this$graphicsLayer.setScaleX(PosterTile$lambda$1($scale$delegate));
        $this$graphicsLayer.setScaleY(PosterTile$lambda$1($scale$delegate));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1208052849, startOffset = 9279, endOffset = 10575)
    @Composable
    private static final void SeeAllLink(boolean focused, Function0<Unit> function0, Composer $composer, int $changed) {
        long jM1599getOutline0d7_KjU;
        long jM1600getAction0d7_KjU;
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(1208052849);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(focused) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if ($composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1208052849, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.profile.SeeAllLink (ProfileLibrary.kt:201)");
            }
            ChristmasProfilePalette seasonal = ChristmasProfilePaletteKt.christmasProfilePalette($composer2, 0);
            if (focused) {
                jM1599getOutline0d7_KjU = Color.Companion.getWhite-0d7_KjU();
            } else {
                jM1599getOutline0d7_KjU = seasonal != null ? ChristmasProfilePalette.m1599getOutline0d7_KjU() : Color.Companion.getTransparent-0d7_KjU();
            }
            String str = "seeAllRing";
            State ring$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(jM1599getOutline0d7_KjU, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "seeAllRing", (Function1) null, $composer2, 432, 8);
            if (seasonal != null) {
                jM1600getAction0d7_KjU = focused ? ChristmasProfilePalette.m1600getAction0d7_KjU() : ChristmasProfilePalette.m1598getCard0d7_KjU();
            } else {
                str = null;
                jM1600getAction0d7_KjU = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), focused ? 0.16f : 0.07f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            State background$delegate = SingleValueAnimationKt.animateColorAsState-euL9pac(jM1600getAction0d7_KjU, AnimationSpecKt.tween$default(150, 0, (Easing) null, 6, (Object) null), "seeAllBackground", (Function1) null, $composer2, 432, 8);
            Modifier modifier = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), SeeAllLink$lambda$2(background$delegate), (Shape) null, 2, (Object) null), (focused || seasonal == null) ? Dp.constructor-impl(2.0f) : Dp.constructor-impl(1.0f), SeeAllLink$lambda$0(ring$delegate), RoundedCornerShapeKt.RoundedCornerShape(50));
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                modifier = modifier;
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(ClickableKt.clickable-O2vRcR0$default(modifier, (MutableInteractionSource) obj, (Indication) null, false, (String) null, (Role) null, function0, 28, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(6.0f), Dp.constructor-impl(10.0f), Dp.constructor-impl(6.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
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
            TextKt.Text-Nvy7gAk("Ver todos", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), focused ? 1.0f : 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597446, 0, 262058);
            IconKt.Icon-ww6aTOc(ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Rounded.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), $composer2, 3504, 0);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return SeeAllLink$lambda$5(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final long SeeAllLink$lambda$0(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final long SeeAllLink$lambda$2(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 487243630, startOffset = 10598, endOffset = 11105)
    @Composable
    public static final void ProfileEmptyLibrary(Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(487243630);
        if (!$composer2.shouldExecute($changed != 0, $changed & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(487243630, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.profile.ProfileEmptyLibrary (ProfileLibrary.kt:223)");
            }
            Modifier modifier$iv = SizeKt.height-3ABfNKs(PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(40.0f), Dp.constructor-impl(40.0f)), Dp.constructor-impl(160.0f));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-D5KLDUw(Dp.constructor-impl(6.0f), Alignment.Companion.getCenterVertically());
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
            TextKt.Text-Nvy7gAk("Tu biblioteca está vacía", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597830, 0, 262058);
            TextKt.Text-Nvy7gAk("Marca animes como favoritos, viéndolos o para ver después y aparecerán aquí", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24966, 0, 262122);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v1, v2) -> {
                return ProfileEmptyLibrary$lambda$1(r1, v1, v2);
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final long accentOf(ProfileListType type) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return ColorKt.Color(4293212469L);
            case 2:
                return ColorKt.Color(4283215696L);
            case 3:
                return ColorKt.Color(4294951175L);
            case 4:
                return ColorKt.Color(4278238420L);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final ImageVector iconOf(ProfileListType type) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return FavoriteKt.getFavorite(Icons.INSTANCE.getDefault());
            case 2:
                return PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault());
            case 3:
                return CheckKt.getCheck(Icons.INSTANCE.getDefault());
            case 4:
                return ScheduleKt.getSchedule(Icons.INSTANCE.getDefault());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
