package com.darkdeveloper.kawaiianimes.ui.search.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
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
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowDropDownKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.FilterChipDefaults;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.SelectableChipColors;
import androidx.compose.material3.SelectableChipElevation;
import androidx.compose.material3.SheetDefaultsKt;
import androidx.compose.material3.SheetValue;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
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
import com.darkdeveloper.kawaiianimes.domain.model.AnimeLanguage;
import com.darkdeveloper.kawaiianimes.domain.model.FilterOptions;
import com.darkdeveloper.kawaiianimes.domain.model.Genre;
import com.darkdeveloper.kawaiianimes.domain.model.GenreKt;
import com.darkdeveloper.kawaiianimes.ui.components.common.LanguageFlagIconKt;
import com.darkdeveloper.kawaiianimes.ui.util.DesktopKeyboardScrollKt;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kawaiianimeskmp.composeapp.generated.resources.Res;
import kawaiianimeskmp.composeapp.generated.resources.String0_commonMainKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.compose.resources.StringResourcesKt;

/* JADX INFO: compiled from: SearchFilterPanel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/components/SearchFilterPanelKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aS\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0002\u0010\n\u001aF\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u000bH\u0003b\u0002\b\u000bb\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0004\b\u0015\u0010\u0016\u001aM\u0010\u001a\u001a\u00020\u00012\b\u0010\u001b\u001a\u0004\u0018\u00010\u00112\u0014\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0002\u0010\u001e\u001aG\u0010\u001f\u001a\u00020\u00012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110!2\u0018\u0010\"\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110!\u0012\u0004\u0012\u00020\u00010\u0005H\u0003b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0002\u0010#\u001aG\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0003b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0002\u0010*\u001aS\u0010+\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0002\u0010\n\u001a@\u0010-\u001a\u00020\u00012\u0011\u0010.\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003b\u0002\b\u000bb\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u00100\u001aG\u00101\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u00112\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0004\b5\u00106¨\u00067²\u0006\n\u00108\u001a\u00020(X\u008a\u008e\u0002²\u0006\u0010\u00109\u001a\b\u0012\u0004\u0012\u00020\u00110!X\u008a\u008e\u0002"}, d2 = {"SearchFilterPanel", "", "filters", "Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;", "onFiltersChange", "Lkotlin/Function1;", "onClear", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/darkdeveloper/kawaiianimes/domain/model/FilterOptions;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "FilterSection", "title", "", "bottomPadding", "Landroidx/compose/ui/unit/Dp;", "content", "FilterSection-uFdPcIQ", "(Ljava/lang/String;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "YearSelectorSheet", "currentYear", "onYearSelected", "onDismiss", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GenreFilterGrid", "selectedGenres", "", "onGenresChanged", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "GenreChip", "genre", "Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;", "isSelected", "", "onClick", "(Lcom/darkdeveloper/kawaiianimes/domain/model/Genre;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ActiveFiltersBar", "onClearAll", "RemovableChip", "label", "onRemove", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "GradientRemovableChip", "colorStart", "Landroidx/compose/ui/graphics/Color;", "colorEnd", "GradientRemovableChip-RIQooxk", "(Ljava/lang/String;JJLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "showYearSelector", "localSelectedGenres"})
@SourceDebugExtension({"SMAP\nSearchFilterPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchFilterPanel.kt\ncom/darkdeveloper/kawaiianimes/ui/search/components/SearchFilterPanelKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n+ 10 LazyGridDsl.kt\nandroidx/compose/foundation/lazy/grid/LazyGridDslKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 13 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,657:1\n142#2:658\n142#2:723\n142#2:730\n142#2:731\n142#2:736\n142#2:737\n142#2:786\n142#2:851\n142#2:852\n142#2:853\n142#2:858\n142#2:859\n142#2:860\n142#2:925\n142#2:926\n142#2:956\n142#2:957\n142#2:977\n142#2:978\n142#2:985\n142#2:1024\n142#2:1025\n142#2:1032\n142#2:1033\n142#2:1059\n142#2:1060\n142#2:1085\n142#2:1118\n142#2:1123\n142#2:1124\n142#2:1125\n142#2:1126\n142#2:1133\n142#2:1152\n142#2:1153\n142#2:1154\n142#2:1155\n142#2:1220\n142#2:1221\n142#2:1287\n87#3:659\n84#3,9:660\n94#3:735\n87#3:738\n84#3,9:739\n94#3:773\n87#3:787\n84#3,9:788\n94#3:857\n87#3:861\n84#3,9:862\n94#3:936\n87#3:1086\n84#3,9:1087\n94#3:1137\n81#4,6:669\n88#4,6:684\n81#4,6:697\n88#4,6:712\n96#4:721\n96#4:734\n81#4,6:748\n88#4,6:763\n96#4:772\n81#4,6:797\n88#4,6:812\n81#4,6:825\n88#4,6:840\n96#4:849\n96#4:856\n81#4,6:871\n88#4,6:886\n81#4,6:899\n88#4,6:914\n96#4:923\n96#4:935\n81#4,6:992\n88#4,6:1007\n96#4:1016\n81#4,6:1096\n88#4,6:1111\n96#4:1136\n81#4,6:1165\n88#4,6:1180\n81#4,6:1198\n88#4,6:1213\n96#4:1224\n96#4:1228\n81#4,6:1265\n88#4,6:1280\n96#4:1290\n402#5,9:675\n411#5:690\n402#5,9:703\n411#5,3:718\n412#5,2:732\n402#5,9:754\n411#5,3:769\n402#5,9:803\n411#5:818\n402#5,9:831\n411#5,3:846\n412#5,2:854\n402#5,9:877\n411#5:892\n402#5,9:905\n411#5,3:920\n412#5,2:933\n402#5,9:998\n411#5,3:1013\n402#5,9:1102\n411#5:1117\n412#5,2:1134\n402#5,9:1171\n411#5:1186\n402#5,9:1204\n411#5:1219\n412#5,2:1222\n412#5,2:1226\n402#5,9:1271\n411#5:1286\n412#5,2:1288\n99#6,6:691\n106#6:722\n99#6,6:819\n106#6:850\n99#6,6:893\n106#6:924\n99#6,6:986\n106#6:1017\n99#6:1187\n95#6,10:1188\n106#6:1225\n99#6:1254\n95#6,10:1255\n106#6:1291\n1047#7,6:724\n1047#7,6:774\n1047#7,6:780\n1047#7,6:927\n1047#7,6:958\n1047#7,6:979\n1047#7,6:1018\n1047#7,6:1026\n1047#7,6:1034\n1047#7,6:1040\n1047#7,6:1061\n1047#7,6:1127\n1047#7,6:1139\n1047#7,6:1146\n1047#7,6:1230\n1047#7,6:1236\n1047#7,6:1242\n1047#7,6:1248\n1047#7,6:1292\n85#8:937\n117#8,2:938\n85#8:940\n117#8,2:941\n169#9,13:943\n169#9,13:964\n169#9,13:1046\n669#10,18:1067\n1745#11:1119\n1820#11,3:1120\n2199#11:1138\n2200#11:1145\n2199#11:1298\n2200#11:1300\n2199#11,2:1301\n70#12:1156\n68#12,8:1157\n77#12:1229\n1#13:1299\n*S KotlinDebug\n*F\n+ 1 SearchFilterPanel.kt\ncom/darkdeveloper/kawaiianimes/ui/search/components/SearchFilterPanelKt\n*L\n90#1:658\n163#1:723\n261#1:730\n264#1:731\n273#1:736\n276#1:737\n368#1:786\n393#1:851\n395#1:852\n396#1:853\n450#1:858\n451#1:859\n518#1:860\n538#1:925\n539#1:926\n116#1:956\n117#1:957\n143#1:977\n144#1:978\n182#1:985\n171#1:1024\n172#1:1025\n175#1:1032\n176#1:1033\n218#1:1059\n219#1:1060\n305#1:1085\n310#1:1118\n320#1:1123\n321#1:1124\n322#1:1125\n325#1:1126\n348#1:1133\n430#1:1152\n458#1:1153\n462#1:1154\n463#1:1155\n477#1:1220\n479#1:1221\n600#1:1287\n87#1:659\n87#1:660,9\n87#1:735\n276#1:738\n276#1:739,9\n276#1:773\n368#1:787\n368#1:788,9\n368#1:857\n515#1:861\n515#1:862,9\n515#1:936\n304#1:1086\n304#1:1087,9\n304#1:1137\n87#1:669,6\n87#1:684,6\n93#1:697,6\n93#1:712,6\n93#1:721\n87#1:734\n276#1:748,6\n276#1:763,6\n276#1:772\n368#1:797,6\n368#1:812,6\n369#1:825,6\n369#1:840,6\n369#1:849\n368#1:856\n515#1:871,6\n515#1:886,6\n520#1:899,6\n520#1:914,6\n520#1:923\n515#1:935\n179#1:992,6\n179#1:1007,6\n179#1:1016\n304#1:1096,6\n304#1:1111,6\n304#1:1136\n454#1:1165,6\n454#1:1180,6\n468#1:1198,6\n468#1:1213,6\n468#1:1224\n454#1:1228\n598#1:1265,6\n598#1:1280,6\n598#1:1290\n87#1:675,9\n87#1:690\n93#1:703,9\n93#1:718,3\n87#1:732,2\n276#1:754,9\n276#1:769,3\n368#1:803,9\n368#1:818\n369#1:831,9\n369#1:846,3\n368#1:854,2\n515#1:877,9\n515#1:892\n520#1:905,9\n520#1:920,3\n515#1:933,2\n179#1:998,9\n179#1:1013,3\n304#1:1102,9\n304#1:1117\n304#1:1134,2\n454#1:1171,9\n454#1:1186\n468#1:1204,9\n468#1:1219\n468#1:1222,2\n454#1:1226,2\n598#1:1271,9\n598#1:1286\n598#1:1288,2\n93#1:691,6\n93#1:722\n369#1:819,6\n369#1:850\n520#1:893,6\n520#1:924\n179#1:986,6\n179#1:1017\n468#1:1187\n468#1:1188,10\n468#1:1225\n598#1:1254\n598#1:1255,10\n598#1:1291\n251#1:724,6\n360#1:774,6\n361#1:780,6\n543#1:927,6\n118#1:958,6\n145#1:979,6\n164#1:1018,6\n174#1:1026,6\n202#1:1034,6\n205#1:1040,6\n220#1:1061,6\n326#1:1127,6\n403#1:1139,6\n423#1:1146,6\n554#1:1230,6\n565#1:1236,6\n570#1:1242,6\n583#1:1248,6\n604#1:1292,6\n164#1:937\n164#1:938,2\n361#1:940\n361#1:941,2\n119#1:943,13\n146#1:964,13\n221#1:1046,13\n327#1:1067,18\n314#1:1119\n314#1:1120,3\n398#1:1138\n398#1:1145\n575#1:1298\n575#1:1300\n592#1:1301,2\n454#1:1156\n454#1:1157,8\n454#1:1229\n*E\n"})
public final class SearchFilterPanelKt {
    private static final Unit SearchFilterPanel$lambda$1(FilterOptions $filters, Function1 $onFiltersChange, Function0 $onClear, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        SearchFilterPanel($filters, $onFiltersChange, $onClear, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit FilterSection_uFdPcIQ$lambda$1(String $title, float $bottomPadding, Function2 $content, int $$changed, int $$default, Composer $composer, int $force) {
        m1789FilterSectionuFdPcIQ($title, $bottomPadding, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit YearSelectorSheet$lambda$1(String $currentYear, Function1 $onYearSelected, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        YearSelectorSheet($currentYear, $onYearSelected, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit GenreFilterGrid$lambda$5(List $selectedGenres, Function1 $onGenresChanged, int $$changed, Composer $composer, int $force) {
        GenreFilterGrid($selectedGenres, $onGenresChanged, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit GenreChip$lambda$1(Genre $genre, boolean $isSelected, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        GenreChip($genre, $isSelected, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ActiveFiltersBar$lambda$0(FilterOptions $filters, Function1 $onFiltersChange, Function0 $onClearAll, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        ActiveFiltersBar($filters, $onFiltersChange, $onClearAll, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit ActiveFiltersBar$lambda$2(FilterOptions $filters, Function1 $onFiltersChange, Function0 $onClearAll, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
        ActiveFiltersBar($filters, $onFiltersChange, $onClearAll, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit RemovableChip$lambda$0(Function2 $label, Function0 $onRemove, int $$changed, Composer $composer, int $force) {
        RemovableChip($label, $onRemove, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit GradientRemovableChip_RIQooxk$lambda$1(String $label, long $colorStart, long $colorEnd, Function0 $onRemove, int $$changed, Composer $composer, int $force) {
        m1790GradientRemovableChipRIQooxk($label, $colorStart, $colorEnd, $onRemove, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:50:0x0184  */
    /* JADX WARN: Code duplicated, block: B:53:0x0198  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x0274  */
    /* JADX WARN: Code duplicated, block: B:60:0x0288  */
    /* JADX WARN: Code duplicated, block: B:61:0x0294  */
    /* JADX WARN: Code duplicated, block: B:64:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:72:0x0410  */
    /* JADX WARN: Code duplicated, block: B:78:0x0431  */
    /* JADX WARN: Code duplicated, block: B:83:0x04da  */
    /* JADX WARN: Code duplicated, block: B:86:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:89:0x0500 A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1960516986, startOffset = 3795, endOffset = 11791)
    @Composable
    public static final void SearchFilterPanel(FilterOptions filters, Function1<? super FilterOptions, Unit> function1, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        List<String> genres;
        boolean z2;
        boolean z3;
        boolean invalid$iv;
        Object obj;
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(function1, "onFiltersChange");
        Intrinsics.checkNotNullParameter(function0, "onClear");
        Composer $composer2 = $composer.startRestartGroup(-1960516986);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(filters) : $composer2.changedInstance(filters) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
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
                    ComposerKt.traceEventStart(-1960516986, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanel (SearchFilterPanel.kt:85)");
                }
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(KeyboardScrollKt.verticalScrollWithKeyboard(modifier, false, null, false, $composer2, 14 & ($dirty >> 9), 7), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Filtrar animes", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), $composer2, 6, 0, 131066);
                ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
                ButtonKt.TextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SearchFilterPanelKt.f104lambda$702280803, $composer2, 805306368 | (14 & ($dirty >> 6)), 510);
                $composer2.endNode();
                m1789FilterSectionuFdPcIQ("Tipo", 0.0f, ComposableLambdaKt.rememberComposableLambda(-37579684, true, (v2, v3) -> {
                    return SearchFilterPanel$lambda$0$1(r4, r5, v2, v3);
                }, $composer2, 54), $composer2, 390, 2);
                m1789FilterSectionuFdPcIQ("Estado", 0.0f, ComposableLambdaKt.rememberComposableLambda(371259731, true, (v2, v3) -> {
                    return SearchFilterPanel$lambda$0$2(r4, r5, v2, v3);
                }, $composer2, 54), $composer2, 390, 2);
                m1789FilterSectionuFdPcIQ("Año", Dp.constructor-impl(4.0f), ComposableLambdaKt.rememberComposableLambda(-196712492, true, (v2, v3) -> {
                    return SearchFilterPanel$lambda$0$3(r4, r5, v2, v3);
                }, $composer2, 54), $composer2, 438, 0);
                m1789FilterSectionuFdPcIQ("Idioma", 0.0f, ComposableLambdaKt.rememberComposableLambda(-764684715, true, (v2, v3) -> {
                    return SearchFilterPanel$lambda$0$4(r4, r5, v2, v3);
                }, $composer2, 54), $composer2, 390, 2);
                genres = filters.getGenres();
                if (($dirty & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(filters))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                invalid$iv = z2 | z3;
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (v2) -> {
                        return SearchFilterPanel$lambda$0$5$0(r0, r1, v2);
                    };
                    genres = genres;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                GenreFilterGrid(genres, (Function1) obj, $composer2, 0);
                TextKt.Text-Nvy7gAk("Los filtros se aplican automáticamente", PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8.0f), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurfaceVariant-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 54, 0, 131064);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(60.0f)), $composer2, 6);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier2 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return SearchFilterPanel$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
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
                ComposerKt.traceEventStart(-1960516986, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanel (SearchFilterPanel.kt:85)");
            }
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(KeyboardScrollKt.verticalScrollWithKeyboard(modifier, false, null, false, $composer2, 14 & ($dirty >> 9), 7), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
            Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceBetween();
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
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Filtrar animes", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleLarge(), $composer2, 6, 0, 131066);
            ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt2 = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
            ButtonKt.TextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SearchFilterPanelKt.f104lambda$702280803, $composer2, 805306368 | (14 & ($dirty >> 6)), 510);
            $composer2.endNode();
            m1789FilterSectionuFdPcIQ("Tipo", 0.0f, ComposableLambdaKt.rememberComposableLambda(-37579684, true, (v2, v3) -> {
                return SearchFilterPanel$lambda$0$1(r4, r5, v2, v3);
            }, $composer2, 54), $composer2, 390, 2);
            m1789FilterSectionuFdPcIQ("Estado", 0.0f, ComposableLambdaKt.rememberComposableLambda(371259731, true, (v2, v3) -> {
                return SearchFilterPanel$lambda$0$2(r4, r5, v2, v3);
            }, $composer2, 54), $composer2, 390, 2);
            m1789FilterSectionuFdPcIQ("Año", Dp.constructor-impl(4.0f), ComposableLambdaKt.rememberComposableLambda(-196712492, true, (v2, v3) -> {
                return SearchFilterPanel$lambda$0$3(r4, r5, v2, v3);
            }, $composer2, 54), $composer2, 438, 0);
            m1789FilterSectionuFdPcIQ("Idioma", 0.0f, ComposableLambdaKt.rememberComposableLambda(-764684715, true, (v2, v3) -> {
                return SearchFilterPanel$lambda$0$4(r4, r5, v2, v3);
            }, $composer2, 54), $composer2, 390, 2);
            genres = filters.getGenres();
            if (($dirty & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (($dirty & 14) != 4) {
                z3 = true;
            } else {
                z3 = true;
            }
            invalid$iv = z2 | z3;
            Object it$iv2 = $composer2.rememberedValue();
            if (!invalid$iv) {
                Object value$iv2 = (v2) -> {
                    return SearchFilterPanel$lambda$0$5$0(r0, r1, v2);
                };
                genres = genres;
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                Object value$iv3 = (v2) -> {
                    return SearchFilterPanel$lambda$0$5$0(r0, r1, v2);
                };
                genres = genres;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            }
            GenreFilterGrid(genres, (Function1) obj, $composer2, 0);
            TextKt.Text-Nvy7gAk("Los filtros se aplican automáticamente", PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8.0f), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurfaceVariant-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 54, 0, 131064);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(60.0f)), $composer2, 6);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier3 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return SearchFilterPanel$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -37579684, startOffset = 4777, endOffset = 6025)
    @Composable
    private static final Unit SearchFilterPanel$lambda$0$1(FilterOptions $filters, Function1 $onFiltersChange, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-37579684, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanel.<anonymous>.<anonymous> (SearchFilterPanel.kt:109)");
            }
            List types = CollectionsKt.listOf(new Pair[]{TuplesKt.to("", "Todos"), TuplesKt.to("TV", "TV"), TuplesKt.to("Movie", "Película"), TuplesKt.to("OVA", "OVA"), TuplesKt.to("Special", "Especial"), TuplesKt.to("ONA", "ONA")});
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer, 0, 3);
            Modifier modifierDesktopKeyboardScroll$default$73df9cb3 = DesktopKeyboardScrollKt.desktopKeyboardScroll$default$73df9cb3(Modifier.Companion, listState, types.size(), true, false, 8);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Modifier modifier = modifierDesktopKeyboardScroll$default$73df9cb3;
            LazyListState lazyListState = listState;
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
            boolean z = false;
            Arrangement.Horizontal horizontal2 = horizontal;
            Alignment.Vertical vertical = null;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv = $composer.changedInstance($filters) | $composer.changed($onFiltersChange);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v3) -> {
                    return SearchFilterPanel$lambda$0$1$0$0(r0, r1, r2, v3);
                };
                modifier = modifier;
                lazyListState = lazyListState;
                paddingValues = paddingValues;
                z = false;
                horizontal2 = horizontal2;
                vertical = null;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z, horizontal2, vertical, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer, 100688256, 0, 744);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SearchFilterPanel$lambda$0$1$0$0(final List $types, final FilterOptions $filters, final Function1 $onFiltersChange, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt$SearchFilterPanel$lambda$0$1$0$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyRow.items($types.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt$SearchFilterPanel$lambda$0$1$0$0$$inlined$items$default$3
            private Object invoke(int index) {
                return contentType$iv.invoke($types.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke($types.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt$SearchFilterPanel$lambda$0$1$0$0$$inlined$items$default$4
            @FunctionKeyMeta(key = 802480018, startOffset = 8961, endOffset = 8999)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                Function2<Composer, Integer, Unit> function2;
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
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                }
                Pair pair = (Pair) $types.get(it);
                $composer.startReplaceGroup(1859421304);
                String value = (String) pair.component1();
                String label = (String) pair.component2();
                boolean z = ((value.length() == 0) && $filters.getType() == null) || Intrinsics.areEqual($filters.getType(), value);
                boolean isSelected = z;
                boolean invalid$iv = $composer.changed($onFiltersChange) | $composer.changedInstance($filters) | $composer.changed(value);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    boolean z2 = z;
                    Object value$iv = (Function0) new SearchFilterPanelKt$SearchFilterPanel$1$2$1$1$1$1$1($onFiltersChange, $filters, value);
                    z = z2;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Function0 function0 = (Function0) obj;
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1917651786, true, new SearchFilterPanelKt$SearchFilterPanel$1$2$1$1$1$2(label), $composer, 54);
                if (isSelected) {
                    ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
                    function2 = ComposableSingletons$SearchFilterPanelKt.f105lambda$2142098200;
                } else {
                    function2 = null;
                }
                ChipKt.FilterChip(z, function0, function2RememberComposableLambda, (Modifier) null, false, function2, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 384, 0, 16344);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                Object obj;
                Function2<Composer, Integer, Unit> function2;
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
                        ComposerKt.traceEventStart(802480018, i, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                    }
                    Pair pair = (Pair) $types.get(iIntValue);
                    composer.startReplaceGroup(1859421304);
                    String str = (String) pair.component1();
                    String str2 = (String) pair.component2();
                    boolean z = ((str.length() == 0) && $filters.getType() == null) || Intrinsics.areEqual($filters.getType(), str);
                    boolean z2 = z;
                    boolean zChanged = composer.changed($onFiltersChange) | composer.changedInstance($filters) | composer.changed(str);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        boolean z3 = z;
                        SearchFilterPanelKt$SearchFilterPanel$1$2$1$1$1$1$1 searchFilterPanelKt$SearchFilterPanel$1$2$1$1$1$1$1 = new SearchFilterPanelKt$SearchFilterPanel$1$2$1$1$1$1$1($onFiltersChange, $filters, str);
                        z = z3;
                        composer.updateRememberedValue(searchFilterPanelKt$SearchFilterPanel$1$2$1$1$1$1$1);
                        obj = searchFilterPanelKt$SearchFilterPanel$1$2$1$1$1$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    Function0 function0 = (Function0) obj;
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1917651786, true, new SearchFilterPanelKt$SearchFilterPanel$1$2$1$1$1$2(str2), composer, 54);
                    if (z2) {
                        ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
                        function2 = ComposableSingletons$SearchFilterPanelKt.f105lambda$2142098200;
                    } else {
                        function2 = null;
                    }
                    ChipKt.FilterChip(z, function0, function2RememberComposableLambda, (Modifier) null, false, function2, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, composer, 384, 0, 16344);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 371259731, startOffset = 6136, endOffset = 7367)
    @Composable
    private static final Unit SearchFilterPanel$lambda$0$2(FilterOptions $filters, Function1 $onFiltersChange, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(371259731, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanel.<anonymous>.<anonymous> (SearchFilterPanel.kt:136)");
            }
            List statuses = CollectionsKt.listOf(new Pair[]{TuplesKt.to(-1, "Todos"), TuplesKt.to(1, "En emisión"), TuplesKt.to(0, "Finalizado"), TuplesKt.to(2, "Pausado")});
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer, 0, 3);
            Modifier modifierDesktopKeyboardScroll$default$73df9cb3 = DesktopKeyboardScrollKt.desktopKeyboardScroll$default$73df9cb3(Modifier.Companion, listState, statuses.size(), true, false, 8);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Modifier modifier = modifierDesktopKeyboardScroll$default$73df9cb3;
            LazyListState lazyListState = listState;
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
            boolean z = false;
            Arrangement.Horizontal horizontal2 = horizontal;
            Alignment.Vertical vertical = null;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv = $composer.changedInstance($filters) | $composer.changed($onFiltersChange);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v3) -> {
                    return SearchFilterPanel$lambda$0$2$0$0(r0, r1, r2, v3);
                };
                modifier = modifier;
                lazyListState = lazyListState;
                paddingValues = paddingValues;
                z = false;
                horizontal2 = horizontal2;
                vertical = null;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z, horizontal2, vertical, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer, 100688256, 0, 744);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SearchFilterPanel$lambda$0$2$0$0(final List $statuses, final FilterOptions $filters, final Function1 $onFiltersChange, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt$SearchFilterPanel$lambda$0$2$0$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyRow.items($statuses.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt$SearchFilterPanel$lambda$0$2$0$0$$inlined$items$default$3
            private Object invoke(int index) {
                return contentType$iv.invoke($statuses.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke($statuses.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt$SearchFilterPanel$lambda$0$2$0$0$$inlined$items$default$4
            @FunctionKeyMeta(key = 802480018, startOffset = 8961, endOffset = 8999)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                boolean z;
                Object obj;
                Function2<Composer, Integer, Unit> function2;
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
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                }
                Pair pair = (Pair) $statuses.get(it);
                $composer.startReplaceGroup(-1175473005);
                int value = ((Number) pair.component1()).intValue();
                String label = (String) pair.component2();
                if (value == -1) {
                    z = $filters.getStatus() == null;
                } else {
                    Integer status = $filters.getStatus();
                    z = status != null && status.intValue() == value;
                }
                boolean isSelected = z;
                boolean invalid$iv = $composer.changed($onFiltersChange) | $composer.changedInstance($filters) | $composer.changed(value);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    boolean z2 = z;
                    Object value$iv = (Function0) new SearchFilterPanelKt$SearchFilterPanel$1$3$1$1$1$1$1($onFiltersChange, $filters, value);
                    z = z2;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Function0 function0 = (Function0) obj;
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1846973247, true, new SearchFilterPanelKt$SearchFilterPanel$1$3$1$1$1$2(label), $composer, 54);
                if (isSelected) {
                    ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
                    function2 = ComposableSingletons$SearchFilterPanelKt.lambda$858562271;
                } else {
                    function2 = null;
                }
                ChipKt.FilterChip(z, function0, function2RememberComposableLambda, (Modifier) null, false, function2, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 384, 0, 16344);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                boolean z;
                Object obj;
                Function2<Composer, Integer, Unit> function2;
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
                        ComposerKt.traceEventStart(802480018, i, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                    }
                    Pair pair = (Pair) $statuses.get(iIntValue);
                    composer.startReplaceGroup(-1175473005);
                    int iIntValue3 = ((Number) pair.component1()).intValue();
                    String str = (String) pair.component2();
                    if (iIntValue3 == -1) {
                        z = $filters.getStatus() == null;
                    } else {
                        Integer status = $filters.getStatus();
                        z = status != null && status.intValue() == iIntValue3;
                    }
                    boolean z2 = z;
                    boolean zChanged = composer.changed($onFiltersChange) | composer.changedInstance($filters) | composer.changed(iIntValue3);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        boolean z3 = z;
                        SearchFilterPanelKt$SearchFilterPanel$1$3$1$1$1$1$1 searchFilterPanelKt$SearchFilterPanel$1$3$1$1$1$1$1 = new SearchFilterPanelKt$SearchFilterPanel$1$3$1$1$1$1$1($onFiltersChange, $filters, iIntValue3);
                        z = z3;
                        composer.updateRememberedValue(searchFilterPanelKt$SearchFilterPanel$1$3$1$1$1$1$1);
                        obj = searchFilterPanelKt$SearchFilterPanel$1$3$1$1$1$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    Function0 function0 = (Function0) obj;
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1846973247, true, new SearchFilterPanelKt$SearchFilterPanel$1$3$1$1$1$2(str), composer, 54);
                    if (z2) {
                        ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
                        function2 = ComposableSingletons$SearchFilterPanelKt.lambda$858562271;
                    } else {
                        function2 = null;
                    }
                    ChipKt.FilterChip(z, function0, function2RememberComposableLambda, (Modifier) null, false, function2, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, composer, 384, 0, 16344);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    private static final void SearchFilterPanel$lambda$0$3$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -196712492, startOffset = 7497, endOffset = 9334)
    @Composable
    private static final Unit SearchFilterPanel$lambda$0$3(FilterOptions $filters, Function1 $onFiltersChange, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-196712492, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanel.<anonymous>.<anonymous> (SearchFilterPanel.kt:163)");
            }
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = objRememberedValue;
            }
            State state = (MutableState) obj;
            String year = $filters.getYear();
            if (year == null) {
                year = "Todos";
            }
            String selectedYearText = year;
            Modifier modifierBorder = BorderKt.border(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1.0f), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU()), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f)));
            boolean z = false;
            String str = null;
            Role role = null;
            MutableInteractionSource mutableInteractionSource = null;
            Object objRememberedValue2 = $composer.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = () -> {
                    return SearchFilterPanel$lambda$0$3$3$0(r0);
                };
                modifierBorder = modifierBorder;
                z = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = objRememberedValue2;
            }
            SurfaceKt.Surface-T9BRK9s(PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(modifierBorder, z, str, role, mutableInteractionSource, (Function0) obj2, 15, (Object) null), 0.0f, Dp.constructor-impl(2.0f), 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f)), MaterialTheme.INSTANCE.getColorScheme($composer, 6).getSurface-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1863868199, true, (v1, v2) -> {
                return SearchFilterPanel$lambda$0$3$4(r9, v1, v2);
            }, $composer, 54), $composer, User32.WS_CAPTION, 120);
            if (((Boolean) state.getValue()).booleanValue()) {
                $composer.startReplaceGroup(-1924947757);
                String year2 = $filters.getYear();
                boolean invalid$iv = $composer.changed($onFiltersChange) | $composer.changedInstance($filters);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv3 = (v2) -> {
                        return SearchFilterPanel$lambda$0$3$5$0(r0, r1, v2);
                    };
                    year2 = year2;
                    $composer.updateRememberedValue(value$iv3);
                    obj3 = value$iv3;
                } else {
                    obj3 = it$iv;
                }
                Function1 function1 = (Function1) obj3;
                Object objRememberedValue3 = $composer.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    String str2 = year2;
                    Object value$iv4 = () -> {
                        return SearchFilterPanel$lambda$0$3$6$0(r0);
                    };
                    year2 = str2;
                    function1 = function1;
                    $composer.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = objRememberedValue3;
                }
                YearSelectorSheet(year2, function1, (Function0) obj4, $composer, 384);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1924645042);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SearchFilterPanel$lambda$0$3$3$0(MutableState $showYearSelector$delegate) {
        SearchFilterPanel$lambda$0$3$2($showYearSelector$delegate, true);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1863868199, startOffset = 8151, endOffset = 8925)
    @Composable
    private static final Unit SearchFilterPanel$lambda$0$3$4(String $selectedYearText, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1863868199, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanel.<anonymous>.<anonymous>.<anonymous> (SearchFilterPanel.kt:178)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(10.0f));
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 54);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk($selectedYearText, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262138);
            IconKt.Icon-ww6aTOc(ArrowDropDownKt.getArrowDropDown(Icons.INSTANCE.getDefault()), StringResourcesKt.stringResource(String0_commonMainKt.getAction_select_year(Res.string.INSTANCE), $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU(), $composer, 0, 4);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SearchFilterPanel$lambda$0$3$5$0(Function1 $onFiltersChange, FilterOptions $filters, String year) {
        $onFiltersChange.invoke(FilterOptions.copy$default$22fbc995($filters, null, null, null, year, null, null, 55));
        return Unit.INSTANCE;
    }

    private static final Unit SearchFilterPanel$lambda$0$3$6$0(MutableState $showYearSelector$delegate) {
        SearchFilterPanel$lambda$0$3$2($showYearSelector$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -764684715, startOffset = 9445, endOffset = 11140)
    @Composable
    private static final Unit SearchFilterPanel$lambda$0$4(FilterOptions $filters, Function1 $onFiltersChange, Composer $composer, int $changed) {
        Object obj;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-764684715, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanel.<anonymous>.<anonymous> (SearchFilterPanel.kt:211)");
            }
            List languages = CollectionsKt.toList(AnimeLanguage.getEntries());
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer, 0, 3);
            Modifier modifierDesktopKeyboardScroll$default$73df9cb3 = DesktopKeyboardScrollKt.desktopKeyboardScroll$default$73df9cb3(Modifier.Companion, listState, languages.size(), true, false, 8);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Modifier modifier = modifierDesktopKeyboardScroll$default$73df9cb3;
            LazyListState lazyListState = listState;
            PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
            boolean z = false;
            Arrangement.Horizontal horizontal2 = horizontal;
            Alignment.Vertical vertical = null;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv = $composer.changedInstance(languages) | $composer.changedInstance($filters) | $composer.changed($onFiltersChange);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v3) -> {
                    return SearchFilterPanel$lambda$0$4$0$0(r0, r1, r2, v3);
                };
                modifier = modifier;
                lazyListState = lazyListState;
                paddingValues = paddingValues;
                z = false;
                horizontal2 = horizontal2;
                vertical = null;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LazyDslKt.LazyRow(modifier, lazyListState, paddingValues, z, horizontal2, vertical, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer, 100688256, 0, 744);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SearchFilterPanel$lambda$0$4$0$0(final List $languages, final FilterOptions $filters, final Function1 $onFiltersChange, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt$SearchFilterPanel$lambda$0$4$0$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyRow.items($languages.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt$SearchFilterPanel$lambda$0$4$0$0$$inlined$items$default$3
            private Object invoke(int index) {
                return contentType$iv.invoke($languages.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke($languages.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt$SearchFilterPanel$lambda$0$4$0$0$$inlined$items$default$4
            @FunctionKeyMeta(key = 802480018, startOffset = 8961, endOffset = 8999)
            @Composable
            private void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                Function2<Composer, Integer, Unit> function2;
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
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                }
                int $changed2 = 14 & $dirty;
                AnimeLanguage lang = (AnimeLanguage) $languages.get(it);
                $composer.startReplaceGroup(-516266585);
                boolean isSelected = $filters.getLanguages().contains(lang.getCode());
                boolean invalid$iv = $composer.changed(isSelected) | $composer.changedInstance($filters) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(lang.ordinal())) || ($changed2 & 48) == 32) | $composer.changed($onFiltersChange);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object it$iv2 = (Function0) new SearchFilterPanelKt$SearchFilterPanel$1$5$1$1$1$1$1(isSelected, $filters, lang, $onFiltersChange);
                    isSelected = isSelected;
                    $composer.updateRememberedValue(it$iv2);
                    obj = it$iv2;
                } else {
                    obj = it$iv;
                }
                Function0 function0 = (Function0) obj;
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-961159837, true, new SearchFilterPanelKt$SearchFilterPanel$1$5$1$1$1$2(lang), $composer, 54);
                if (isSelected) {
                    ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
                    function2 = ComposableSingletons$SearchFilterPanelKt.f106lambda$645518075;
                } else {
                    function2 = null;
                }
                ChipKt.FilterChip(isSelected, function0, function2RememberComposableLambda, (Modifier) null, false, function2, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 384, 0, 16344);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                Object obj;
                Function2<Composer, Integer, Unit> function2;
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
                        ComposerKt.traceEventStart(802480018, i, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:179)");
                    }
                    Object obj2 = $languages.get(iIntValue);
                    int i2 = 14 & i;
                    AnimeLanguage animeLanguage = (AnimeLanguage) obj2;
                    composer.startReplaceGroup(-516266585);
                    boolean zContains = $filters.getLanguages().contains(animeLanguage.getCode());
                    boolean zChanged = composer.changed(zContains) | composer.changedInstance($filters) | ((((i2 & 112) ^ 48) > 32 && composer.changed(animeLanguage.ordinal())) || (i2 & 48) == 32) | composer.changed($onFiltersChange);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        SearchFilterPanelKt$SearchFilterPanel$1$5$1$1$1$1$1 searchFilterPanelKt$SearchFilterPanel$1$5$1$1$1$1$1 = new SearchFilterPanelKt$SearchFilterPanel$1$5$1$1$1$1$1(zContains, $filters, animeLanguage, $onFiltersChange);
                        zContains = zContains;
                        composer.updateRememberedValue(searchFilterPanelKt$SearchFilterPanel$1$5$1$1$1$1$1);
                        obj = searchFilterPanelKt$SearchFilterPanel$1$5$1$1$1$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    Function0 function0 = (Function0) obj;
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-961159837, true, new SearchFilterPanelKt$SearchFilterPanel$1$5$1$1$1$2(animeLanguage), composer, 54);
                    if (zContains) {
                        ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
                        function2 = ComposableSingletons$SearchFilterPanelKt.f106lambda$645518075;
                    } else {
                        function2 = null;
                    }
                    ChipKt.FilterChip(zContains, function0, function2RememberComposableLambda, (Modifier) null, false, function2, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, composer, 384, 0, 16344);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    private static final Unit SearchFilterPanel$lambda$0$5$0(Function1 $onFiltersChange, FilterOptions $filters, List newGenres) {
        Intrinsics.checkNotNullParameter(newGenres, "newGenres");
        $onFiltersChange.invoke(FilterOptions.copy$default$22fbc995($filters, null, null, null, null, newGenres, null, 47));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x0087  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x0125  */
    /* JADX WARN: Code duplicated, block: B:43:0x0139  */
    /* JADX WARN: Code duplicated, block: B:44:0x0145  */
    /* JADX WARN: Code duplicated, block: B:48:0x0219  */
    /* JADX WARN: Code duplicated, block: B:51:0x0229  */
    /* JADX WARN: Code duplicated, block: B:54:0x023c A[RETURN] */
    @FunctionKeyMeta(key = 637212959, startOffset = 11879, endOffset = 12297)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    /* JADX INFO: renamed from: FilterSection-uFdPcIQ, reason: not valid java name */
    private static final void m1789FilterSectionuFdPcIQ(String title, float bottomPadding, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0 factory$iv$iv$iv;
        int i4;
        Composer $composer2 = $composer.startRestartGroup(637212959);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if ((i & 2) == 0) {
            if (($changed & 48) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(bottomPadding) ? 32 : 16;
            }
            if (($changed & 384) == 0) {
                int i5 = $dirty;
                if ($composer2.changedInstance(function2)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                $dirty = i5 | i4;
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
                    bottomPadding = Dp.constructor-impl(0.0f);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(637212959, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.FilterSection (SearchFilterPanel.kt:274)");
                }
                Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8.0f), 0.0f, 0.0f, 13, (Object) null);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
                TextKt.Text-Nvy7gAk(title, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, bottomPadding, 7, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 14 & $dirty, 0, 131064);
                function2.invoke($composer2, Integer.valueOf(14 & ($dirty >> 6)));
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                float f = bottomPadding;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return FilterSection_uFdPcIQ$lambda$1(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 48;
        $dirty = i2 | i3;
        if (($changed & 384) == 0) {
            int i6 = $dirty;
            if ($composer2.changedInstance(function2)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            $dirty = i6 | i4;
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
                bottomPadding = Dp.constructor-impl(0.0f);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(637212959, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.FilterSection (SearchFilterPanel.kt:274)");
            }
            Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8.0f), 0.0f, 0.0f, 13, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk(title, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, bottomPadding, 7, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 14 & $dirty, 0, 131064);
            function2.invoke($composer2, Integer.valueOf(14 & ($dirty >> 6)));
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            float f2 = bottomPadding;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return FilterSection_uFdPcIQ$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2056699745, startOffset = 12425, endOffset = 14720)
    @Composable
    private static final void YearSelectorSheet(String currentYear, Function1<? super String, Unit> function1, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-2056699745);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(currentYear) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2056699745, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.YearSelectorSheet (SearchFilterPanel.kt:294)");
            }
            ModalBottomSheetKt.ModalBottomSheet-YbuCTN8(function0, (Modifier) null, SheetDefaultsKt.rememberBottomSheetState(SheetValue.Hidden, SetsKt.setOf(new SheetValue[]{SheetValue.Hidden, SheetValue.Expanded}), (Function1) null, $composer2, 54, 4), 0.0f, false, (Shape) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU(), 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(-474159491, true, (v3, v4, v5) -> {
                return YearSelectorSheet$lambda$0(r15, r16, r17, v3, v4, v5);
            }, $composer2, 54), $composer2, 14 & ($dirty >> 6), 3072, 8122);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return YearSelectorSheet$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -474159491, startOffset = 12849, endOffset = 14718)
    @Composable
    private static final Unit YearSelectorSheet$lambda$0(String $currentYear, Function1 $onYearSelected, Function0 $onDismiss, ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-474159491, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.YearSelectorSheet.<anonymous> (SearchFilterPanel.kt:303)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Seleccionar año", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12.0f), 7, (Object) null), 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getTitleMedium(), $composer, 54, 0, 131068);
            List listListOf = CollectionsKt.listOf((Object) null);
            Iterable $this$map$iv = RangesKt.downTo(2026, 1990);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            IntIterator it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = it.nextInt();
                destination$iv$iv.add(String.valueOf(item$iv$iv));
            }
            List years = CollectionsKt.plus(listListOf, (List) destination$iv$iv);
            LazyGridState gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer, 0, 3);
            GridCells adaptive = new GridCells.Adaptive(Dp.constructor-impl(80.0f), (DefaultConstructorMarker) null);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            Modifier modifier = SizeKt.heightIn-VpY3zN4$default(DesktopKeyboardScrollKt.desktopKeyboardScroll(Modifier.Companion, gridState, years.size(), true), 0.0f, Dp.constructor-impl(400.0f), 1, (Object) null);
            GridCells gridCells = adaptive;
            Modifier modifier2 = modifier;
            LazyGridState lazyGridState = gridState;
            PaddingValues paddingValues = null;
            boolean z = false;
            Arrangement.Vertical vertical2 = vertical;
            Arrangement.Horizontal horizontal2 = horizontal;
            FlingBehavior flingBehavior = null;
            boolean z2 = false;
            OverscrollEffect overscrollEffect = null;
            LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
            boolean invalid$iv = $composer.changedInstance(years) | $composer.changed($currentYear) | $composer.changed($onYearSelected) | $composer.changed($onDismiss);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v4) -> {
                    return YearSelectorSheet$lambda$0$0$1$0(r0, r1, r2, r3, v4);
                };
                gridCells = gridCells;
                modifier2 = modifier2;
                lazyGridState = lazyGridState;
                paddingValues = null;
                z = false;
                vertical2 = vertical2;
                horizontal2 = horizontal2;
                flingBehavior = null;
                z2 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            LazyGridDslKt.LazyVerticalGrid(gridCells, modifier2, lazyGridState, paddingValues, z, vertical2, horizontal2, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer, 807075840, 0, 1432);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer, 6);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit YearSelectorSheet$lambda$0$0$1$0(final List $years, final String $currentYear, final Function1 $onYearSelected, final Function0 $onDismiss, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        final Function1 contentType$iv = new Function1() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt$YearSelectorSheet$lambda$0$0$1$0$$inlined$items$default$1
            private static Void invoke$177114cc() {
                return null;
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return null;
            }
        };
        $this$LazyVerticalGrid.items($years.size(), (Function1) null, (Function2) null, new Function1<Integer, Object>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt$YearSelectorSheet$lambda$0$0$1$0$$inlined$items$default$4
            private Object invoke(int index) {
                return contentType$iv.invoke($years.get(index));
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return contentType$iv.invoke($years.get(((Number) p1).intValue()));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1117249557, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.darkdeveloper.kawaiianimes.ui.search.components.SearchFilterPanelKt$YearSelectorSheet$lambda$0$0$1$0$$inlined$items$default$5
            @FunctionKeyMeta(key = -1117249557, startOffset = 31394, endOffset = 31432)
            @Composable
            private void invoke(LazyGridItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                Function2<Composer, Integer, Unit> function2;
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
                    ComposerKt.traceEventStart(-1117249557, $dirty, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                }
                int $changed2 = 14 & $dirty;
                String year = (String) $years.get(it);
                $composer.startReplaceGroup(-1954863121);
                boolean isSelected = Intrinsics.areEqual($currentYear, year);
                boolean invalid$iv = $composer.changed($onYearSelected) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(year)) || ($changed2 & 48) == 32) | $composer.changed($onDismiss);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object it$iv2 = (Function0) new SearchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$1$1($onYearSelected, year, $onDismiss);
                    isSelected = isSelected;
                    $composer.updateRememberedValue(it$iv2);
                    obj = it$iv2;
                } else {
                    obj = it$iv;
                }
                Function0 function0 = (Function0) obj;
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-67195564, true, new SearchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$2(year), $composer, 54);
                if (isSelected) {
                    ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
                    function2 = ComposableSingletons$SearchFilterPanelKt.f107lambda$1996858378;
                } else {
                    function2 = null;
                }
                ChipKt.FilterChip(isSelected, function0, function2RememberComposableLambda, (Modifier) null, false, function2, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 384, 0, 16344);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                }
            }

            public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                Object obj;
                Function2<Composer, Integer, Unit> function2;
                LazyGridItemScope lazyGridItemScope = (LazyGridItemScope) p1;
                int iIntValue = ((Number) p2).intValue();
                Composer composer = (Composer) p3;
                int iIntValue2 = ((Number) p4).intValue();
                int i = iIntValue2;
                if ((iIntValue2 & 6) == 0) {
                    i |= composer.changed(lazyGridItemScope) ? 4 : 2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= composer.changed(iIntValue) ? 32 : 16;
                }
                if (!composer.shouldExecute((i & 147) != 146, i & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1117249557, i, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:684)");
                    }
                    Object obj2 = $years.get(iIntValue);
                    int i2 = 14 & i;
                    String str = (String) obj2;
                    composer.startReplaceGroup(-1954863121);
                    boolean zAreEqual = Intrinsics.areEqual($currentYear, str);
                    boolean zChanged = composer.changed($onYearSelected) | ((((i2 & 112) ^ 48) > 32 && composer.changed(str)) || (i2 & 48) == 32) | composer.changed($onDismiss);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        SearchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$1$1 searchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$1$1 = new SearchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$1$1($onYearSelected, str, $onDismiss);
                        zAreEqual = zAreEqual;
                        composer.updateRememberedValue(searchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$1$1);
                        obj = searchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$1$1;
                    } else {
                        obj = objRememberedValue;
                    }
                    Function0 function0 = (Function0) obj;
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-67195564, true, new SearchFilterPanelKt$YearSelectorSheet$1$1$1$1$1$2(str), composer, 54);
                    if (zAreEqual) {
                        ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
                        function2 = ComposableSingletons$SearchFilterPanelKt.f107lambda$1996858378;
                    } else {
                        function2 = null;
                    }
                    ChipKt.FilterChip(zAreEqual, function0, function2RememberComposableLambda, (Modifier) null, false, function2, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, composer, 384, 0, 16344);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1120054524, startOffset = 14808, endOffset = 18031)
    @Composable
    private static final void GenreFilterGrid(List<String> list, Function1<? super List<String>, Unit> function1, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Composer $composer2 = $composer.startRestartGroup(1120054524);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1120054524, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.GenreFilterGrid (SearchFilterPanel.kt:358)");
            }
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = GenreKt.getGeneros();
                $composer2.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            List allGenres = (List) obj;
            boolean invalid$iv = ($dirty & 14) == 4 || (($dirty & 8) != 0 && $composer2.changed(list));
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(list, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            MutableState localSelectedGenres$delegate = (MutableState) obj2;
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8.0f), 0.0f, 0.0f, 13, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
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
            TextKt.Text-Nvy7gAk("Género", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnSurface-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getTitleMedium(), $composer2, 6, 0, 131066);
            if (!GenreFilterGrid$lambda$2(localSelectedGenres$delegate).isEmpty()) {
                $composer2.startReplaceGroup(-2137513025);
                TextKt.Text-Nvy7gAk(GenreFilterGrid$lambda$2(localSelectedGenres$delegate).size() + " seleccionado" + (GenreFilterGrid$lambda$2(localSelectedGenres$delegate).size() > 1 ? "s" : ""), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getPrimary-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodySmall(), $composer2, 0, 0, 131066);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-2137240628);
                $composer2.endReplaceGroup();
            }
            $composer2.endNode();
            FlowLayoutKt.FlowRow(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4.0f), 1, (Object) null), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f)), (Alignment.Vertical) null, 3, 0, ComposableLambdaKt.rememberComposableLambda(1155503063, true, (v3, v4, v5) -> {
                return GenreFilterGrid$lambda$4$1(r8, r9, r10, v3, v4, v5);
            }, $composer2, 54), $composer2, 1597878, 40);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return GenreFilterGrid$lambda$5(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final List<String> GenreFilterGrid$lambda$2(MutableState<List<String>> mutableState) {
        return (List) ((State) mutableState).getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1155503063, startOffset = 16441, endOffset = 18023)
    @Composable
    private static final Unit GenreFilterGrid$lambda$4$1(List $allGenres, MutableState $localSelectedGenres$delegate, Function1 $onGenresChanged, FlowRowScope $this$FlowRow, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$FlowRow) ? 4 : 2;
        }
        if (!$composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1155503063, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.GenreFilterGrid.<anonymous>.<anonymous> (SearchFilterPanel.kt:397)");
            }
            $composer.startReplaceGroup(-1958084546);
            Iterator it = $allGenres.iterator();
            while (it.hasNext()) {
                Genre genre = (Genre) it.next();
                boolean isSelected = GenreFilterGrid$lambda$2($localSelectedGenres$delegate).contains(genre.getSlug());
                Genre genre2 = genre;
                boolean z = isSelected;
                boolean invalid$iv = $composer.changed($localSelectedGenres$delegate) | $composer.changedInstance(genre) | $composer.changed($onGenresChanged);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return GenreFilterGrid$lambda$4$1$0$0$0(r0, r1, r2);
                    };
                    genre2 = genre2;
                    z = z;
                    $composer.updateRememberedValue(value$iv);
                    obj2 = value$iv;
                } else {
                    obj2 = it$iv;
                }
                GenreChip(genre2, z, (Function0) obj2, RowScope.weight$default((RowScope) $this$FlowRow, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, Genre.$stable, 0);
            }
            $composer.endReplaceGroup();
            if (!GenreFilterGrid$lambda$2($localSelectedGenres$delegate).isEmpty()) {
                $composer.startReplaceGroup(-570073822);
                Genre genre3 = new Genre(0, "Limpiar", "", Color.Companion.getGray-0d7_KjU(), Color.Companion.getDarkGray-0d7_KjU(), (byte) 0);
                boolean z2 = false;
                boolean invalid$iv2 = $composer.changed($localSelectedGenres$delegate) | $composer.changed($onGenresChanged);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = () -> {
                        return GenreFilterGrid$lambda$4$1$1$0(r0, r1);
                    };
                    genre3 = genre3;
                    z2 = false;
                    $composer.updateRememberedValue(value$iv2);
                    obj = value$iv2;
                } else {
                    obj = it$iv2;
                }
                Modifier modifierWeight$default = RowScope.weight$default((RowScope) $this$FlowRow, Modifier.Companion, 1.0f, false, 2, (Object) null);
                int i = Genre.$stable;
                GenreChip(genre3, z2, (Function0) obj, modifierWeight$default, $composer, 48, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-569788405);
                $composer.endReplaceGroup();
            }
            int itemCount = $allGenres.size() + (!GenreFilterGrid$lambda$2($localSelectedGenres$delegate).isEmpty() ? 1 : 0);
            int i2 = (3 - (itemCount % 3)) % 3;
            for (int i3 = 0; i3 < i2; i3++) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(RowScope.weight$default((RowScope) $this$FlowRow, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(44.0f)), $composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit GenreFilterGrid$lambda$4$1$0$0$0(Genre $genre, MutableState $localSelectedGenres$delegate, Function1 $onGenresChanged) {
        List listPlus;
        if (GenreFilterGrid$lambda$2($localSelectedGenres$delegate).contains($genre.getSlug())) {
            listPlus = CollectionsKt.minus(GenreFilterGrid$lambda$2($localSelectedGenres$delegate), $genre.getSlug());
        } else {
            listPlus = CollectionsKt.plus(GenreFilterGrid$lambda$2($localSelectedGenres$delegate), $genre.getSlug());
        }
        List newGenres = listPlus;
        GenreFilterGrid$updateSelection($onGenresChanged, $localSelectedGenres$delegate, newGenres);
        return Unit.INSTANCE;
    }

    private static final Unit GenreFilterGrid$lambda$4$1$1$0(Function1 $onGenresChanged, MutableState $localSelectedGenres$delegate) {
        GenreFilterGrid$updateSelection($onGenresChanged, $localSelectedGenres$delegate, CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:50:0x0141  */
    /* JADX WARN: Code duplicated, block: B:51:0x015a  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:61:0x01cd A[RETURN] */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1021561955, startOffset = 18053, endOffset = 19922)
    @Composable
    private static final void GenreChip(Genre genre, boolean isSelected, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long j;
        Composer $composer2 = $composer.startRestartGroup(-1021561955);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(genre) : $composer2.changedInstance(genre) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isSelected) ? 32 : 16;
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
                    ComposerKt.traceEventStart(-1021561955, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.GenreChip (SearchFilterPanel.kt:441)");
                }
                Brush brush = Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(genre.m573getColorStart0d7_KjU()), Color.box-impl(genre.m574getColorEnd0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null);
                Modifier modifier2 = SizeKt.height-3ABfNKs(ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(44.0f));
                Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f));
                if (isSelected) {
                    $composer2.startReplaceGroup(1826485544);
                    $composer2.endReplaceGroup();
                    j = Color.Companion.getTransparent-0d7_KjU();
                } else {
                    $composer2.startReplaceGroup(1826486916);
                    long j2 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU();
                    $composer2.endReplaceGroup();
                    j = j2;
                }
                SurfaceKt.Surface-T9BRK9s(modifier2, shape, j, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-10551240, true, (v3, v4) -> {
                    return GenreChip$lambda$0(r9, r10, r11, v3, v4);
                }, $composer2, 54), $composer2, User32.WS_CAPTION, 120);
                if (ComposerKt.isTraceInProgress()) {
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return GenreChip$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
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
                ComposerKt.traceEventStart(-1021561955, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.GenreChip (SearchFilterPanel.kt:441)");
            }
            Brush brush2 = Brush.Companion.horizontalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(genre.m573getColorStart0d7_KjU()), Color.box-impl(genre.m574getColorEnd0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null);
            Modifier modifier4 = SizeKt.height-3ABfNKs(ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(44.0f));
            Shape shape2 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f));
            if (isSelected) {
                $composer2.startReplaceGroup(1826485544);
                $composer2.endReplaceGroup();
                j = Color.Companion.getTransparent-0d7_KjU();
            } else {
                $composer2.startReplaceGroup(1826486916);
                long j3 = MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getSurface-0d7_KjU();
                $composer2.endReplaceGroup();
                j = j3;
            }
            SurfaceKt.Surface-T9BRK9s(modifier4, shape2, j, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-10551240, true, (v3, v4) -> {
                return GenreChip$lambda$0(r9, r10, r11, v3, v4);
            }, $composer2, 54), $composer2, User32.WS_CAPTION, 120);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return GenreChip$lambda$1(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -10551240, startOffset = 18533, endOffset = 19920)
    @Composable
    private static final Unit GenreChip$lambda$0(boolean $isSelected, Brush $brush, Genre $genre, Composer $composer, int $changed) {
        Modifier modifierFillMaxSize$default;
        long j;
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-10551240, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.GenreChip.<anonymous> (SearchFilterPanel.kt:453)");
            }
            if ($isSelected) {
                modifierFillMaxSize$default = SizeKt.fillMaxSize$default(PaddingKt.padding-VpY3zN4$default(BackgroundKt.background$default(Modifier.Companion, $brush, (Shape) null, 0.0f, 6, (Object) null), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null), 0.0f, 1, (Object) null);
            } else {
                modifierFillMaxSize$default = SizeKt.fillMaxSize$default(PaddingKt.padding-VpY3zN4$default(BorderKt.border-ziNgDLE(Modifier.Companion, Dp.constructor-impl(1.0f), $brush, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f))), Dp.constructor-impl(12.0f), 0.0f, 2, (Object) null), 0.0f, 1, (Object) null);
            }
            Modifier modifier$iv = modifierFillMaxSize$default;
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
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            if (!$isSelected) {
                $composer.startReplaceGroup(-2138629420);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-2138953277);
                IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.Companion.getWhite-0d7_KjU(), $composer, 3504, 0);
                SpacerKt.Spacer(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer, 6);
                $composer.endReplaceGroup();
            }
            String name = $genre.getName();
            if ($isSelected) {
                $composer.startReplaceGroup(-207531789);
                $composer.endReplaceGroup();
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                $composer.startReplaceGroup(-207530601);
                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, 6).getOnSurface-0d7_KjU();
                $composer.endReplaceGroup();
                j = j2;
            }
            TextKt.Text-Nvy7gAk(name, (Modifier) null, j, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, 6).getBodySmall(), $composer, 0, 24960, 110586);
            $composer.endNode();
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:107:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:110:0x04cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:50:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x0114  */
    /* JADX WARN: Code duplicated, block: B:55:0x0128 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0129  */
    /* JADX WARN: Code duplicated, block: B:58:0x0130  */
    /* JADX WARN: Code duplicated, block: B:59:0x0134  */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0140  */
    /* JADX WARN: Code duplicated, block: B:66:0x0149  */
    /* JADX WARN: Code duplicated, block: B:67:0x014d  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:74:0x0206  */
    /* JADX WARN: Code duplicated, block: B:77:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:81:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x041b  */
    /* JADX WARN: Code duplicated, block: B:92:0x042a  */
    /* JADX WARN: Code duplicated, block: B:93:0x042e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0450  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1581412284, startOffset = 20070, endOffset = 24273)
    @Composable
    public static final void ActiveFiltersBar(FilterOptions filters, Function1<? super FilterOptions, Unit> function1, Function0<Unit> function0, Modifier modifier, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i4;
        int i5;
        int i6;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Modifier modifierFillMaxWidth$default;
        LazyListState lazyListState;
        PaddingValues paddingValues;
        boolean z2;
        Arrangement.Horizontal horizontal;
        Alignment.Vertical vertical;
        FlingBehavior flingBehavior;
        boolean z3;
        OverscrollEffect overscrollEffect;
        LazyLayoutCacheWindow lazyLayoutCacheWindow;
        boolean z4;
        boolean z5;
        boolean invalid$iv;
        Object obj;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(function1, "onFiltersChange");
        Intrinsics.checkNotNullParameter(function0, "onClearAll");
        Composer $composer2 = $composer.startRestartGroup(1581412284);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(filters) : $composer2.changedInstance(filters) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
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
                if ((i & 8) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1581412284, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ActiveFiltersBar (SearchFilterPanel.kt:503)");
                }
                if (!filters.getHasActiveFilters()) {
                    scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        Modifier modifier2 = modifier;
                        scopeUpdateScopeEndRestartGroup2.updateScope((v6, v7) -> {
                            return ActiveFiltersBar$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                        });
                        return;
                    }
                    return;
                }
                if (filters.getType() != null) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                if (filters.getStatus() != null) {
                    i5 = 1;
                } else {
                    i5 = 0;
                }
                int i7 = i4 + i5;
                if (filters.getYear() != null) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                int activeFilterCount = i7 + i6 + filters.getGenres().size() + filters.getLanguages().size();
                LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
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
                RowScope rowScope = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk("Filtros activos:", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 6, 0, 131066);
                ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
                ButtonKt.TextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SearchFilterPanelKt.f108lambda$1564588091, $composer2, 805306368 | (14 & ($dirty >> 6)), 510);
                $composer2.endNode();
                Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
                PaddingValues paddingValues2 = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
                modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(DesktopKeyboardScrollKt.desktopKeyboardScroll$default$73df9cb3(Modifier.Companion, listState, activeFilterCount, true, false, 8), 0.0f, 1, (Object) null);
                lazyListState = listState;
                paddingValues = paddingValues2;
                z2 = false;
                horizontal = horizontal2;
                vertical = null;
                flingBehavior = null;
                z3 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changedInstance(filters))) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (($dirty & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv = z4 | z5;
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (v2) -> {
                        return ActiveFiltersBar$lambda$1$1$0(r0, r1, v2);
                    };
                    modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                    lazyListState = lazyListState;
                    paddingValues = paddingValues;
                    z2 = false;
                    horizontal = horizontal;
                    vertical = null;
                    flingBehavior = null;
                    z3 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                LazyDslKt.LazyRow(modifierFillMaxWidth$default, lazyListState, paddingValues, z2, horizontal, vertical, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 100688256, 0, 744);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier3 = modifier;
                scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                    return ActiveFiltersBar$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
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
                modifier = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1581412284, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ActiveFiltersBar (SearchFilterPanel.kt:503)");
            }
            if (!filters.getHasActiveFilters()) {
                scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    Modifier modifier4 = modifier;
                    scopeUpdateScopeEndRestartGroup2.updateScope((v6, v7) -> {
                        return ActiveFiltersBar$lambda$0(r1, r2, r3, r4, r5, r6, v6, v7);
                    });
                    return;
                }
                return;
            }
            if (filters.getType() != null) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            if (filters.getStatus() != null) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            int i8 = i4 + i5;
            if (filters.getYear() != null) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            int activeFilterCount2 = i8 + i6 + filters.getGenres().size() + filters.getLanguages().size();
            LazyListState listState2 = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, (Object) null), Dp.constructor-impl(16.0f), Dp.constructor-impl(8.0f));
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
            Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceBetween();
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
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            TextKt.Text-Nvy7gAk("Filtros activos:", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getOnBackground-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, 6).getBodyMedium(), $composer2, 6, 0, 131066);
            ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt2 = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
            ButtonKt.TextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SearchFilterPanelKt.f108lambda$1564588091, $composer2, 805306368 | (14 & ($dirty >> 6)), 510);
            $composer2.endNode();
            Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
            PaddingValues paddingValues3 = PaddingKt.PaddingValues-YgX7TsA$default(0.0f, Dp.constructor-impl(4.0f), 1, (Object) null);
            modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(DesktopKeyboardScrollKt.desktopKeyboardScroll$default$73df9cb3(Modifier.Companion, listState2, activeFilterCount2, true, false, 8), 0.0f, 1, (Object) null);
            lazyListState = listState2;
            paddingValues = paddingValues3;
            z2 = false;
            horizontal = horizontal3;
            vertical = null;
            flingBehavior = null;
            z3 = false;
            overscrollEffect = null;
            lazyLayoutCacheWindow = null;
            if (($dirty & 14) != 4) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (($dirty & 112) == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            invalid$iv = z4 | z5;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv2 = (v2) -> {
                    return ActiveFiltersBar$lambda$1$1$0(r0, r1, v2);
                };
                modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                lazyListState = lazyListState;
                paddingValues = paddingValues;
                z2 = false;
                horizontal = horizontal;
                vertical = null;
                flingBehavior = null;
                z3 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv2);
                obj = value$iv2;
            } else {
                Object value$iv3 = (v2) -> {
                    return ActiveFiltersBar$lambda$1$1$0(r0, r1, v2);
                };
                modifierFillMaxWidth$default = modifierFillMaxWidth$default;
                lazyListState = lazyListState;
                paddingValues = paddingValues;
                z2 = false;
                horizontal = horizontal;
                vertical = null;
                flingBehavior = null;
                z3 = false;
                overscrollEffect = null;
                lazyLayoutCacheWindow = null;
                $composer2.updateRememberedValue(value$iv3);
                obj = value$iv3;
            }
            LazyDslKt.LazyRow(modifierFillMaxWidth$default, lazyListState, paddingValues, z2, horizontal, vertical, flingBehavior, z3, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj, $composer2, 100688256, 0, 744);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier5 = modifier;
            scopeUpdateScopeEndRestartGroup.updateScope((v6, v7) -> {
                return ActiveFiltersBar$lambda$2(r1, r2, r3, r4, r5, r6, v6, v7);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0219  */
    private static final Unit ActiveFiltersBar$lambda$1$1$0(FilterOptions $filters, Function1 $onFiltersChange, LazyListScope $this$LazyRow) {
        String displayName;
        Object obj;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        String type = $filters.getType();
        if (type != null) {
            switch (type) {
                case "Special":
                    str2 = "Especial";
                    break;
                case "TV":
                    str2 = "TV";
                    break;
                case "ONA":
                    str2 = "ONA";
                    break;
                case "OVA":
                    str2 = "OVA";
                    break;
                case "Movie":
                    str2 = "Película";
                    break;
                default:
                    str2 = type;
                    break;
            }
            String labelText = str2;
            LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1095215219, true, (v3, v4, v5) -> {
                return ActiveFiltersBar$lambda$1$1$0$0$0(r5, r6, r7, v3, v4, v5);
            }), 3, (Object) null);
        }
        Integer status = $filters.getStatus();
        if (status != null) {
            int status2 = status.intValue();
            switch (status2) {
                case 0:
                    str = "Finalizado";
                    break;
                case 1:
                    str = "En emisión";
                    break;
                case 2:
                    str = "Pausado";
                    break;
                default:
                    str = "Estado: " + status2;
                    break;
            }
            String labelText2 = str;
            LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1236435980, true, (v3, v4, v5) -> {
                return ActiveFiltersBar$lambda$1$1$0$1$0(r5, r6, r7, v3, v4, v5);
            }), 3, (Object) null);
        }
        String year = $filters.getYear();
        if (year != null) {
            LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-2142336683, true, (v3, v4, v5) -> {
                return ActiveFiltersBar$lambda$1$1$0$2$0(r5, r6, r7, v3, v4, v5);
            }), 3, (Object) null);
        }
        List<Genre> generos = GenreKt.getGeneros();
        for (String genreSlug : $filters.getGenres()) {
            Iterator<T> it = generos.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (Intrinsics.areEqual(((Genre) next).getSlug(), genreSlug)) {
                        obj = next;
                    }
                } else {
                    obj = null;
                }
            }
            Genre genre = (Genre) obj;
            if (genre != null) {
                LazyListScope.item$default($this$LazyRow, genreSlug, (Object) null, ComposableLambdaKt.composableLambdaInstance(-297505958, true, (v4, v5, v6) -> {
                    return ActiveFiltersBar$lambda$1$1$0$3$1(r5, r6, r7, r8, v4, v5, v6);
                }), 2, (Object) null);
            }
        }
        for (String langCode : $filters.getLanguages()) {
            AnimeLanguage.Companion companion = AnimeLanguage.INSTANCE;
            AnimeLanguage lang = AnimeLanguage.Companion.fromCode(langCode);
            if (lang != null) {
                displayName = lang.getDisplayName();
                if (displayName == null) {
                    displayName = langCode;
                }
            } else {
                displayName = langCode;
            }
            String labelText3 = displayName;
            LazyListScope.item$default($this$LazyRow, "lang_" + langCode, (Object) null, ComposableLambdaKt.composableLambdaInstance(1594969000, true, (v5, v6, v7) -> {
                return ActiveFiltersBar$lambda$1$1$0$4$0(r5, r6, r7, r8, r9, v5, v6, v7);
            }), 2, (Object) null);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1853327575, startOffset = 21974, endOffset = 22002)
    @Composable
    private static final Unit ActiveFiltersBar$lambda$1$1$0$0$0$0(String $labelText, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1853327575, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ActiveFiltersBar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchFilterPanel.kt:553)");
            }
            TextKt.Text-Nvy7gAk("Tipo: " + $labelText, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit ActiveFiltersBar$lambda$1$1$0$0$0$1$0(Function1 $onFiltersChange, FilterOptions $filters) {
        $onFiltersChange.invoke(FilterOptions.copy$default$22fbc995($filters, null, null, null, null, null, null, 61));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1095215219, startOffset = 21950, endOffset = 22064)
    @Composable
    private static final Unit ActiveFiltersBar$lambda$1$1$0$0$0(Function1 $onFiltersChange, FilterOptions $filters, String $labelText, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1095215219, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ActiveFiltersBar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchFilterPanel.kt:553)");
            }
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1853327575, true, (v1, v2) -> {
                return ActiveFiltersBar$lambda$1$1$0$0$0$0(r2, v1, v2);
            }, $composer, 54);
            boolean invalid$iv = $composer.changed($onFiltersChange) | $composer.changedInstance($filters);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return ActiveFiltersBar$lambda$1$1$0$0$0$1$0(r0, r1);
                };
                function2RememberComposableLambda = function2RememberComposableLambda;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            RemovableChip(function2RememberComposableLambda, (Function0) obj, $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1697513232, startOffset = 22414, endOffset = 22433)
    @Composable
    private static final Unit ActiveFiltersBar$lambda$1$1$0$1$0$0(String $labelText, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1697513232, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ActiveFiltersBar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchFilterPanel.kt:564)");
            }
            TextKt.Text-Nvy7gAk($labelText, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit ActiveFiltersBar$lambda$1$1$0$1$0$1$0(Function1 $onFiltersChange, FilterOptions $filters) {
        $onFiltersChange.invoke(FilterOptions.copy$default$22fbc995($filters, null, null, null, null, null, null, 59));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1236435980, startOffset = 22390, endOffset = 22497)
    @Composable
    private static final Unit ActiveFiltersBar$lambda$1$1$0$1$0(Function1 $onFiltersChange, FilterOptions $filters, String $labelText, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1236435980, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ActiveFiltersBar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchFilterPanel.kt:564)");
            }
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1697513232, true, (v1, v2) -> {
                return ActiveFiltersBar$lambda$1$1$0$1$0$0(r2, v1, v2);
            }, $composer, 54);
            boolean invalid$iv = $composer.changed($onFiltersChange) | $composer.changedInstance($filters);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return ActiveFiltersBar$lambda$1$1$0$1$0$1$0(r0, r1);
                };
                function2RememberComposableLambda = function2RememberComposableLambda;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            RemovableChip(function2RememberComposableLambda, (Function0) obj, $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -543870479, startOffset = 22617, endOffset = 22639)
    @Composable
    private static final Unit ActiveFiltersBar$lambda$1$1$0$2$0$0(String $year, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-543870479, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ActiveFiltersBar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchFilterPanel.kt:569)");
            }
            TextKt.Text-Nvy7gAk("Año: " + $year, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit ActiveFiltersBar$lambda$1$1$0$2$0$1$0(Function1 $onFiltersChange, FilterOptions $filters) {
        $onFiltersChange.invoke(FilterOptions.copy$default$22fbc995($filters, null, null, null, null, null, null, 55));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2142336683, startOffset = 22593, endOffset = 22701)
    @Composable
    private static final Unit ActiveFiltersBar$lambda$1$1$0$2$0(Function1 $onFiltersChange, FilterOptions $filters, String $year, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2142336683, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ActiveFiltersBar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchFilterPanel.kt:569)");
            }
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-543870479, true, (v1, v2) -> {
                return ActiveFiltersBar$lambda$1$1$0$2$0$0(r2, v1, v2);
            }, $composer, 54);
            boolean invalid$iv = $composer.changed($onFiltersChange) | $composer.changedInstance($filters);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return ActiveFiltersBar$lambda$1$1$0$2$0$1$0(r0, r1);
                };
                function2RememberComposableLambda = function2RememberComposableLambda;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            RemovableChip(function2RememberComposableLambda, (Function0) obj, $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -297505958, startOffset = 22992, endOffset = 23421)
    @Composable
    private static final Unit ActiveFiltersBar$lambda$1$1$0$3$1(Genre $genre, Function1 $onFiltersChange, FilterOptions $filters, String $genreSlug, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-297505958, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ActiveFiltersBar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchFilterPanel.kt:578)");
            }
            String name = $genre.getName();
            long jM573getColorStart0d7_KjU = $genre.m573getColorStart0d7_KjU();
            long jM574getColorEnd0d7_KjU = $genre.m574getColorEnd0d7_KjU();
            boolean invalid$iv = $composer.changed($onFiltersChange) | $composer.changedInstance($filters) | $composer.changed($genreSlug);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return ActiveFiltersBar$lambda$1$1$0$3$1$0$0(r0, r1, r2);
                };
                name = name;
                jM573getColorStart0d7_KjU = jM573getColorStart0d7_KjU;
                jM574getColorEnd0d7_KjU = jM574getColorEnd0d7_KjU;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            m1790GradientRemovableChipRIQooxk(name, jM573getColorStart0d7_KjU, jM574getColorEnd0d7_KjU, (Function0) obj, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit ActiveFiltersBar$lambda$1$1$0$3$1$0$0(Function1 $onFiltersChange, FilterOptions $filters, String $genreSlug) {
        $onFiltersChange.invoke(FilterOptions.copy$default$22fbc995($filters, null, null, null, null, CollectionsKt.minus($filters.getGenres(), $genreSlug), null, 47));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1594969000, startOffset = 23697, endOffset = 24241)
    @Composable
    private static final Unit ActiveFiltersBar$lambda$1$1$0$4$0(Function1 $onFiltersChange, FilterOptions $filters, String $langCode, AnimeLanguage $lang, String $labelText, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1594969000, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ActiveFiltersBar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchFilterPanel.kt:595)");
            }
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1069967036, true, (v2, v3) -> {
                return ActiveFiltersBar$lambda$1$1$0$4$0$0(r2, r3, v2, v3);
            }, $composer, 54);
            boolean invalid$iv = $composer.changed($onFiltersChange) | $composer.changedInstance($filters) | $composer.changed($langCode);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return ActiveFiltersBar$lambda$1$1$0$4$0$1$0(r0, r1, r2);
                };
                function2RememberComposableLambda = function2RememberComposableLambda;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            RemovableChip(function2RememberComposableLambda, (Function0) obj, $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1069967036, startOffset = 23766, endOffset = 24088)
    @Composable
    private static final Unit ActiveFiltersBar$lambda$1$1$0$4$0$0(AnimeLanguage $lang, String $labelText, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1069967036, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.ActiveFiltersBar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SearchFilterPanel.kt:597)");
            }
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer, 48);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            LanguageFlagIconKt.m1014LanguageFlagIconmkeQTyY($lang, null, 0.0f, 0.0f, 0.0f, $composer, 0, 30);
            if ($lang != null) {
                $composer.startReplaceGroup(-1543020324);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), $composer, 6);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-588962878);
                $composer.endReplaceGroup();
            }
            TextKt.Text-Nvy7gAk($labelText, (Modifier) null, 0L, (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 262142);
            $composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit ActiveFiltersBar$lambda$1$1$0$4$0$1$0(Function1 $onFiltersChange, FilterOptions $filters, String $langCode) {
        $onFiltersChange.invoke(FilterOptions.copy$default$22fbc995($filters, null, null, null, null, null, CollectionsKt.minus($filters.getLanguages(), $langCode), 31));
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(key = -1548312876, startOffset = 24295, endOffset = 24732)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    private static final void RemovableChip(Function2<? super Composer, ? super Integer, Unit> function2, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1548312876);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1548312876, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.RemovableChip (SearchFilterPanel.kt:615)");
            }
            ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
            ChipKt.FilterChip(true, function0, function2, (Modifier) null, false, (Function2) null, ComposableSingletons$SearchFilterPanelKt.lambda$1957845629, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 1572870 | (112 & $dirty) | (896 & ($dirty << 6)), 0, 16312);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return RemovableChip$lambda$0(r1, r2, r3, v3, v4);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 103183954, startOffset = 24754, endOffset = 25507)
    @Composable
    /* JADX INFO: renamed from: GradientRemovableChip-RIQooxk, reason: not valid java name */
    private static final void m1790GradientRemovableChipRIQooxk(String label, long colorStart, long colorEnd, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(103183954);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(colorStart) ? 32 : 16;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1043) != 1042, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(103183954, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.GradientRemovableChip (SearchFilterPanel.kt:636)");
            }
            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-190178939, true, (v1, v2) -> {
                return GradientRemovableChip_RIQooxk$lambda$0(r4, v1, v2);
            }, $composer2, 54);
            ComposableSingletons$SearchFilterPanelKt composableSingletons$SearchFilterPanelKt = ComposableSingletons$SearchFilterPanelKt.INSTANCE;
            ChipKt.FilterChip(true, function0, function2RememberComposableLambda, (Modifier) null, false, (Function2) null, ComposableSingletons$SearchFilterPanelKt.lambda$1144584841, (Shape) null, FilterChipDefaults.INSTANCE.filterChipColors-XqyqHi0(0L, 0L, 0L, 0L, 0L, 0L, 0L, colorStart, 0L, Color.Companion.getWhite-0d7_KjU(), 0L, Color.Companion.getWhite-0d7_KjU(), $composer2, 805306368 | (29360128 & ($dirty << 18)), 432, 1407), (SelectableChipElevation) null, (BorderStroke) null, (Arrangement.Horizontal) null, (PaddingValues) null, (MutableInteractionSource) null, $composer2, 1573254 | (112 & ($dirty >> 6)), 0, 16056);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return GradientRemovableChip_RIQooxk$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -190178939, startOffset = 24959, endOffset = 24995)
    @Composable
    private static final Unit GradientRemovableChip_RIQooxk$lambda$0(String $label, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-190178939, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.search.components.GradientRemovableChip.<anonymous> (SearchFilterPanel.kt:640)");
            }
            TextKt.Text-Nvy7gAk($label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final void GenreFilterGrid$updateSelection(Function1<? super List<String>, Unit> function1, MutableState<List<String>> mutableState, List<String> list) {
        mutableState.setValue(list);
        function1.invoke(list);
    }
}
