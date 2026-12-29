package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotKt;
import com.darkdeveloper.kawaiianimes.ui.branding.StateMascotPose;
import com.darkdeveloper.kawaiianimes.ui.components.KeyboardFocusGuardKt;
import com.darkdeveloper.kawaiianimes.ui.components.OptionPickerContent;
import com.darkdeveloper.kawaiianimes.ui.components.OptionPickerModalKt;
import com.darkdeveloper.kawaiianimes.ui.components.RailFocusKt;
import com.darkdeveloper.kawaiianimes.ui.genres.GenreGrid;
import com.darkdeveloper.kawaiianimes.ui.genres.GridMove;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AnimeBrowser.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/AnimeBrowserKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u0086\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001að\u0001\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162;\u0010\u0017\u001a7\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u000b0\u0018¢\u0006\u0002\b\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f22\b\u0002\u0010 \u001a,\u0012\u0004\u0012\u00020\u000e\u0012\"\u0012 \u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0014j\u0004\u0018\u0001`#¢\u0006\u0002\b\u001d¢\u0006\u0002\b\"0\u00142\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00100\u0014H\u0001b\u0002\b\u001db\f\b'\u0012\b\b(\u0012\u0004\b\b()¢\u0006\u0002\u0010&\u001a/\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0003b\u0002\b\u001db\f\b0\u0012\b\b1\u0012\u0004\b\b(2¢\u0006\u0002\u0010/\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u00063²\u0006\n\u00104\u001a\u000205X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u00108\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\f\u00109\u001a\u0004\u0018\u00010:X\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0010X\u008a\u0084\u0002"}, d2 = {"SEARCH", "", "SORT", "TYPE", "STATUS", "YEAR", "CLEAR", "NO_TOOLBAR", "COLLAPSE_AFTER_PX", "MAX_YEARS", "AnimeBrowser", "", "animes", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "loading", "", "spec", "Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseSpec;", "onAnimeClick", "Lkotlin/Function1;", "onBack", "Lkotlin/Function0;", "header", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "collapsed", "visibleCount", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "badge", "Landroidx/compose/foundation/layout/BoxScope;", "Lkotlin/ExtensionFunctionType;", "Lcom/darkdeveloper/kawaiianimes/ui/browse/CardBadge;", "onExtraKey", "Landroidx/compose/ui/input/key/KeyEvent;", "(Ljava/util/List;ZLcom/darkdeveloper/kawaiianimes/ui/browse/BrowseSpec;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_:[_]]]", "EmptyMessage", "text", "", "pose", "Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/ui/branding/StateMascotPose;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp", "filters", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeFilters;", "toolbarIndex", "focusedIndex", "searchFocused", "picker", "Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowsePicker;"})
@SourceDebugExtension({"SMAP\nAnimeBrowser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimeBrowser.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/AnimeBrowserKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1047#2,6:303\n1047#2,6:309\n1047#2,6:315\n1047#2,6:321\n1047#2,6:327\n1047#2,6:333\n1047#2,6:339\n1047#2,6:345\n1047#2,6:352\n1047#2,3:358\n1050#2,3:367\n1047#2,3:370\n1050#2,3:379\n1047#2,6:382\n1047#2,6:388\n1047#2,6:394\n1047#2,6:490\n1047#2,6:499\n1047#2,6:505\n1047#2,6:514\n1047#2,6:552\n1047#2,6:558\n1047#2,6:564\n1047#2,6:570\n1047#2,6:612\n1047#2,6:626\n1047#2,6:632\n75#3:351\n75#3:496\n777#4:361\n873#4:362\n2091#4,3:363\n874#4:366\n777#4:373\n873#4:374\n2091#4,3:375\n874#4:378\n777#4:511\n873#4,2:512\n70#5:400\n68#5,8:401\n77#5:473\n70#5:576\n67#5,9:577\n77#5:621\n81#6,6:409\n88#6,6:424\n81#6,6:443\n88#6,6:458\n96#6:468\n96#6:472\n81#6,6:530\n88#6,6:545\n81#6,6:586\n88#6,6:601\n96#6:620\n96#6:624\n402#7,9:415\n411#7:430\n402#7,9:449\n411#7:464\n412#7,2:466\n412#7,2:470\n402#7,9:536\n411#7:551\n402#7,9:592\n411#7:607\n412#7,2:618\n412#7,2:622\n142#8:431\n142#8:465\n142#8:498\n154#8:608\n154#8:609\n154#8:610\n142#8:611\n87#9:432\n83#9,10:433\n94#9:469\n87#9:520\n84#9,9:521\n94#9:625\n85#10:474\n117#10,2:475\n85#10:483\n117#10,2:484\n85#10:486\n117#10,2:487\n85#10:489\n78#11:477\n111#11,2:478\n78#11:480\n111#11,2:481\n1#12:497\n*S KotlinDebug\n*F\n+ 1 AnimeBrowser.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/AnimeBrowserKt\n*L\n74#1:303,6\n75#1:309,6\n78#1:315,6\n79#1:321,6\n80#1:327,6\n81#1:333,6\n82#1:339,6\n83#1:345,6\n86#1:352,6\n87#1:358,3\n87#1:367,3\n88#1:370,3\n88#1:379,3\n89#1:382,6\n90#1:388,6\n99#1:394,6\n270#1:490,6\n107#1:499,6\n108#1:505,6\n213#1:514,6\n233#1:552,6\n237#1:558,6\n241#1:564,6\n242#1:570,6\n264#1:612,6\n284#1:626,6\n285#1:632,6\n84#1:351\n105#1:496\n87#1:361\n87#1:362\n87#1:363,3\n87#1:366\n88#1:373\n88#1:374\n88#1:375,3\n88#1:378\n110#1:511\n110#1:512,2\n292#1:400\n292#1:401,8\n292#1:473\n252#1:576\n252#1:577,9\n252#1:621\n292#1:409,6\n292#1:424,6\n293#1:443,6\n293#1:458,6\n293#1:468\n292#1:472\n209#1:530,6\n209#1:545,6\n252#1:586,6\n252#1:601,6\n252#1:620\n209#1:624\n292#1:415,9\n292#1:430\n293#1:449,9\n293#1:464\n293#1:466,2\n292#1:470,2\n209#1:536,9\n209#1:551\n252#1:592,9\n252#1:607\n252#1:618,2\n209#1:622,2\n295#1:431\n297#1:465\n105#1:498\n260#1:608\n261#1:609\n262#1:610\n262#1:611\n293#1:432\n293#1:433,10\n293#1:469\n209#1:520\n209#1:521,9\n209#1:625\n79#1:474\n79#1:475,2\n82#1:483\n82#1:484,2\n83#1:486\n83#1:487,2\n90#1:489\n80#1:477\n80#1:478,2\n81#1:480\n81#1:481,2\n*E\n"})
public final class AnimeBrowserKt {
    private static final int SEARCH = 0;
    private static final int SORT = 1;
    private static final int TYPE = 2;
    private static final int STATUS = 3;
    private static final int YEAR = 4;
    private static final int CLEAR = 5;
    private static final int NO_TOOLBAR = -1;
    private static final int COLLAPSE_AFTER_PX = 40;
    private static final int MAX_YEARS = 15;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit AnimeBrowser$lambda$27(List $animes, boolean $loading, BrowseSpec $spec, Function1 $onAnimeClick, Function0 $onBack, Function4 $header, Modifier $modifier, Function1 $badge, Function1 $onExtraKey, int $$changed, int $$default, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        AnimeBrowser($animes, $loading, $spec, $onAnimeClick, $onBack, $header, $modifier, $badge, $onExtraKey, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit EmptyMessage$lambda$1(String $text, StateMascotPose $pose, int $$changed, Composer $composer, int $force) {
        EmptyMessage($text, $pose, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Function3 AnimeBrowser$lambda$0$0(Anime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x0244  */
    /* JADX WARN: Code duplicated, block: B:105:0x026f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0286  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:110:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:114:0x0301  */
    /* JADX WARN: Code duplicated, block: B:117:0x0321  */
    /* JADX WARN: Code duplicated, block: B:118:0x0335  */
    /* JADX WARN: Code duplicated, block: B:121:0x0355  */
    /* JADX WARN: Code duplicated, block: B:122:0x036e  */
    /* JADX WARN: Code duplicated, block: B:125:0x038e  */
    /* JADX WARN: Code duplicated, block: B:126:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:129:0x03df  */
    /* JADX WARN: Code duplicated, block: B:133:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:137:0x0411  */
    /* JADX WARN: Code duplicated, block: B:139:0x041c  */
    /* JADX WARN: Code duplicated, block: B:143:0x0450  */
    /* JADX WARN: Code duplicated, block: B:147:0x0463  */
    /* JADX WARN: Code duplicated, block: B:151:0x0478  */
    /* JADX WARN: Code duplicated, block: B:153:0x0483  */
    /* JADX WARN: Code duplicated, block: B:156:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:158:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:160:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:163:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:165:0x050b  */
    /* JADX WARN: Code duplicated, block: B:166:0x050f  */
    /* JADX WARN: Code duplicated, block: B:171:0x051b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0527  */
    /* JADX WARN: Code duplicated, block: B:181:0x056d  */
    /* JADX WARN: Code duplicated, block: B:185:0x0580  */
    /* JADX WARN: Code duplicated, block: B:189:0x0595  */
    /* JADX WARN: Code duplicated, block: B:191:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:194:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:196:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:198:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:201:0x0610  */
    /* JADX WARN: Code duplicated, block: B:203:0x0628  */
    /* JADX WARN: Code duplicated, block: B:204:0x062c  */
    /* JADX WARN: Code duplicated, block: B:214:0x067a  */
    /* JADX WARN: Code duplicated, block: B:218:0x068d  */
    /* JADX WARN: Code duplicated, block: B:222:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:224:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:228:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:229:0x0713  */
    /* JADX WARN: Code duplicated, block: B:232:0x0743  */
    /* JADX WARN: Code duplicated, block: B:235:0x077b  */
    /* JADX WARN: Code duplicated, block: B:238:0x0797  */
    /* JADX WARN: Code duplicated, block: B:239:0x079b  */
    /* JADX WARN: Code duplicated, block: B:242:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:244:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:249:0x086b  */
    /* JADX WARN: Code duplicated, block: B:252:0x087d  */
    /* JADX WARN: Code duplicated, block: B:255:0x089b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:257:0x0638 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x05ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0634 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0630 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:? A[LOOP:1: B:199:0x0606->B:265:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x052b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x04ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x0517 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x0513 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:? A[LOOP:3: B:161:0x04e9->B:275:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x013d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0144  */
    /* JADX WARN: Code duplicated, block: B:62:0x014c  */
    /* JADX WARN: Code duplicated, block: B:64:0x015a  */
    /* JADX WARN: Code duplicated, block: B:65:0x015f  */
    /* JADX WARN: Code duplicated, block: B:69:0x016d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0174  */
    /* JADX WARN: Code duplicated, block: B:72:0x017c  */
    /* JADX WARN: Code duplicated, block: B:74:0x018a  */
    /* JADX WARN: Code duplicated, block: B:75:0x018f  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:95:0x0208  */
    /* JADX WARN: Code duplicated, block: B:97:0x021e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0234  */
    @FunctionKeyMeta(key = 456149968, startOffset = 2789, endOffset = 13313)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_:[_]]]")
    public static final void AnimeBrowser(List<Anime> list, boolean loading, BrowseSpec spec, Function1<? super Anime, Unit> function1, Function0<Unit> function0, Function4<? super Boolean, ? super Integer, ? super Composer, ? super Integer, Unit> function4, Modifier modifier, Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function2, Function1<? super KeyEvent, Boolean> function3, Composer $composer, int $changed, int i) throws NoWhenBranchMatchedException {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        LazyGridState gridState;
        Object it$iv;
        Object obj;
        Object it$iv2;
        Object obj2;
        MutableState filters$delegate;
        Object it$iv3;
        Object obj3;
        MutableIntState toolbarIndex$delegate;
        Object it$iv4;
        Object obj4;
        Object it$iv5;
        Object obj5;
        Object it$iv6;
        Object obj6;
        boolean z2;
        boolean invalid$iv;
        Object obj7;
        boolean z3;
        boolean invalid$iv2;
        Collection destination$iv$iv;
        Object obj8;
        AnimeType type;
        List<Anime> $this$any$iv;
        Iterator it;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean invalid$iv3;
        Collection destination$iv$iv2;
        Object obj9;
        AnimeStatus status;
        List<Anime> $this$any$iv2;
        Iterator it2;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean invalid$iv4;
        Object obj10;
        Object it$iv7;
        Object obj11;
        List $this$AnimeBrowser_u24lambda_u2424;
        List controls;
        boolean z11;
        boolean toolbarOpen;
        Object it$iv8;
        boolean invalid$iv5;
        Object obj12;
        Object it$iv9;
        Object obj13;
        Object it$iv10;
        Object obj14;
        Intrinsics.checkNotNullParameter(list, "animes");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(function1, "onAnimeClick");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function4, "header");
        Composer $composer2 = $composer.startRestartGroup(456149968);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(loading) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(spec) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 131072 : 65536;
        }
        if ((i & 64) == 0) {
            if (($changed & 1572864) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(modifier) ? 1048576 : 524288;
            }
            if ((i & 128) != 0) {
                if (($changed & User32.WS_CAPTION) == 0) {
                    i4 = $dirty;
                    if ($composer2.changedInstance(function2)) {
                        i5 = 8388608;
                    } else {
                        i5 = 4194304;
                    }
                }
                if ((i & 256) != 0) {
                    if (($changed & 100663296) == 0) {
                        i6 = $dirty;
                        if ($composer2.changedInstance(function3)) {
                            i7 = 67108864;
                        } else {
                            i7 = 33554432;
                        }
                    }
                    if (($dirty & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ($composer2.shouldExecute(z, $dirty & 1)) {
                        if ((i & 64) != 0) {
                            modifier = (Modifier) Modifier.Companion;
                        }
                        if ((i & 128) != 0) {
                            it$iv10 = $composer2.rememberedValue();
                            if (it$iv10 == Composer.Companion.getEmpty()) {
                                Object value$iv = AnimeBrowserKt::AnimeBrowser$lambda$0$0;
                                $composer2.updateRememberedValue(value$iv);
                                obj14 = value$iv;
                            } else {
                                obj14 = it$iv10;
                            }
                            function2 = (Function1) obj14;
                        }
                        if ((i & 256) != 0) {
                            it$iv9 = $composer2.rememberedValue();
                            if (it$iv9 == Composer.Companion.getEmpty()) {
                                Object value$iv2 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt$AnimeBrowser$2$1
                                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                                    private static Boolean m930invokeZmokQxo(Object it3) {
                                        Intrinsics.checkNotNullParameter(it3, "it");
                                        return Boolean.FALSE;
                                    }

                                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                        Intrinsics.checkNotNullParameter(((KeyEvent) p1).unbox-impl(), "it");
                                        return Boolean.FALSE;
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv2);
                                obj13 = value$iv2;
                            } else {
                                obj13 = it$iv9;
                            }
                            function3 = (Function1) obj13;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(456149968, $dirty, NO_TOOLBAR, "com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowser (AnimeBrowser.kt:75)");
                        }
                        gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.Companion.getEmpty()) {
                            Object value$iv3 = new FocusRequester();
                            $composer2.updateRememberedValue(value$iv3);
                            obj = value$iv3;
                        } else {
                            obj = it$iv;
                        }
                        FocusRequester searchFocus = (FocusRequester) obj;
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv4 = SnapshotStateKt.mutableStateOf$default(new AnimeFilters(null, spec.getDefaultSort(), null, null, null, 29), (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv4);
                            obj2 = value$iv4;
                        } else {
                            obj2 = it$iv2;
                        }
                        filters$delegate = (MutableState) obj2;
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            Object value$iv5 = SnapshotIntStateKt.mutableIntStateOf(NO_TOOLBAR);
                            $composer2.updateRememberedValue(value$iv5);
                            obj3 = value$iv5;
                        } else {
                            obj3 = it$iv3;
                        }
                        toolbarIndex$delegate = (MutableIntState) obj3;
                        it$iv4 = $composer2.rememberedValue();
                        if (it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv6 = SnapshotIntStateKt.mutableIntStateOf(0);
                            $composer2.updateRememberedValue(value$iv6);
                            obj4 = value$iv6;
                        } else {
                            obj4 = it$iv4;
                        }
                        MutableIntState focusedIndex$delegate = (MutableIntState) obj4;
                        it$iv5 = $composer2.rememberedValue();
                        if (it$iv5 == Composer.Companion.getEmpty()) {
                            Object value$iv7 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv7);
                            obj5 = value$iv7;
                        } else {
                            obj5 = it$iv5;
                        }
                        MutableState searchFocused$delegate = (MutableState) obj5;
                        it$iv6 = $composer2.rememberedValue();
                        if (it$iv6 == Composer.Companion.getEmpty()) {
                            Object value$iv8 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                            $composer2.updateRememberedValue(value$iv8);
                            obj6 = value$iv8;
                        } else {
                            obj6 = it$iv6;
                        }
                        MutableState picker$delegate = (MutableState) obj6;
                        CompositionLocal this_$iv = RailFocusKt.getLocalFocusNavigationRail();
                        Function0 leaveToRail = (Function0) $composer2.consume(this_$iv);
                        AnimeFilters animeFiltersAnimeBrowser$lambda$4 = AnimeBrowser$lambda$4(filters$delegate);
                        if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changed(list))) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2 | $composer2.changed(animeFiltersAnimeBrowser$lambda$4);
                        Object it$iv11 = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv11 == Composer.Companion.getEmpty()) {
                            AnimeListLogic animeListLogic = AnimeListLogic.INSTANCE;
                            Object value$iv9 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                            $composer2.updateRememberedValue(value$iv9);
                            obj7 = value$iv9;
                        } else {
                            obj7 = it$iv11;
                        }
                        List results = (List) obj7;
                        if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changed(list))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv2 = z3;
                        Object it$iv12 = $composer2.rememberedValue();
                        if (!invalid$iv2 || it$iv12 == Composer.Companion.getEmpty()) {
                            List listListOf = CollectionsKt.listOf((Object) null);
                            Iterable $this$filter$iv = AnimeType.getEntries();
                            destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filter$iv) {
                                type = (AnimeType) element$iv$iv;
                                $this$any$iv = list;
                                if (!($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                                    z5 = false;
                                    break;
                                }
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (((Anime) it.next()).getType() == type) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                                if (z5 || type == AnimeType.UNKNOWN) {
                                    z6 = false;
                                } else {
                                    z6 = true;
                                }
                                if (z6) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            Object value$iv10 = CollectionsKt.plus(listListOf, (List) destination$iv$iv);
                            $composer2.updateRememberedValue(value$iv10);
                            obj8 = value$iv10;
                        } else {
                            obj8 = it$iv12;
                        }
                        List typeOptions = (List) obj8;
                        if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changed(list))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        invalid$iv3 = z7;
                        Object it$iv13 = $composer2.rememberedValue();
                        if (!invalid$iv3 || it$iv13 == Composer.Companion.getEmpty()) {
                            List listListOf2 = CollectionsKt.listOf((Object) null);
                            Iterable $this$filter$iv2 = AnimeStatus.getEntries();
                            destination$iv$iv2 = new ArrayList();
                            for (Object element$iv$iv2 : $this$filter$iv2) {
                                status = (AnimeStatus) element$iv$iv2;
                                $this$any$iv2 = list;
                                if (!($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
                                    z9 = false;
                                    break;
                                }
                                it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z9 = false;
                                        break;
                                    }
                                    if (((Anime) it2.next()).getStatus() == status) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z9 = true;
                                        break;
                                    }
                                }
                                if (z9) {
                                    destination$iv$iv2.add(element$iv$iv2);
                                }
                            }
                            Object value$iv11 = CollectionsKt.plus(listListOf2, (List) destination$iv$iv2);
                            $composer2.updateRememberedValue(value$iv11);
                            obj9 = value$iv11;
                        } else {
                            obj9 = it$iv13;
                        }
                        List statusOptions = (List) obj9;
                        if (($dirty & 14) != 4 || (($dirty & 8) != 0 && $composer2.changed(list))) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        invalid$iv4 = z10;
                        Object it$iv14 = $composer2.rememberedValue();
                        if (!invalid$iv4 || it$iv14 == Composer.Companion.getEmpty()) {
                            Object value$iv12 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                            $composer2.updateRememberedValue(value$iv12);
                            obj10 = value$iv12;
                        } else {
                            obj10 = it$iv14;
                        }
                        List yearOptions = (List) obj10;
                        it$iv7 = $composer2.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            Object value$iv13 = SnapshotStateKt.derivedStateOf(() -> {
                                return AnimeBrowser$lambda$22$0(r0);
                            });
                            $composer2.updateRememberedValue(value$iv13);
                            obj11 = value$iv13;
                        } else {
                            obj11 = it$iv7;
                        }
                        State collapsed$delegate = (State) obj11;
                        $this$AnimeBrowser_u24lambda_u2424 = CollectionsKt.createListBuilder();
                        $this$AnimeBrowser_u24lambda_u2424.add(0);
                        $this$AnimeBrowser_u24lambda_u2424.add(1);
                        if (spec.getAdvancedFilters()) {
                            $this$AnimeBrowser_u24lambda_u2424.addAll(CollectionsKt.listOf(new Integer[]{2, 3, 4}));
                        }
                        if (AnimeBrowser$lambda$4(filters$delegate).isActive()) {
                            $this$AnimeBrowser_u24lambda_u2424.add(5);
                        }
                        controls = CollectionsKt.build($this$AnimeBrowser_u24lambda_u2424);
                        if (AnimeBrowser$lambda$7(toolbarIndex$delegate) != NO_TOOLBAR) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        toolbarOpen = z11;
                        it$iv8 = controls;
                        invalid$iv5 = $composer2.changed(toolbarOpen) | $composer2.changedInstance(controls);
                        Object it$iv15 = $composer2.rememberedValue();
                        if (!invalid$iv5 || it$iv15 == Composer.Companion.getEmpty()) {
                            Object value$iv14 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                            it$iv8 = it$iv8;
                            $composer2.updateRememberedValue(value$iv14);
                            obj12 = value$iv14;
                        } else {
                            obj12 = it$iv15;
                        }
                        EffectsKt.LaunchedEffect(it$iv8, (Function2) obj12, $composer2, 0);
                        Function1<? super KeyEvent, Boolean> function5 = function3;
                        Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function6 = function2;
                        BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), ColorKt.Color(4278782220L), (Shape) null, 2, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1832335686, true, (v23, v24, v25) -> {
                            return AnimeBrowser$lambda$26(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, v23, v24, v25);
                        }, $composer2, 54), $composer2, 3072, 6);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                    } else {
                        $composer2.skipToGroupEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        Modifier modifier2 = modifier;
                        Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function7 = function2;
                        Function1<? super KeyEvent, Boolean> function8 = function3;
                        scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                            return AnimeBrowser$lambda$27(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                        });
                    }
                }
                i6 = $dirty;
                i7 = 100663296;
                $dirty = i6 | i7;
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 64) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 128) != 0) {
                        it$iv10 = $composer2.rememberedValue();
                        if (it$iv10 == Composer.Companion.getEmpty()) {
                            Object value$iv15 = AnimeBrowserKt::AnimeBrowser$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv15);
                            obj14 = value$iv15;
                        } else {
                            obj14 = it$iv10;
                        }
                        function2 = (Function1) obj14;
                    }
                    if ((i & 256) != 0) {
                        it$iv9 = $composer2.rememberedValue();
                        if (it$iv9 == Composer.Companion.getEmpty()) {
                            Object value$iv16 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt$AnimeBrowser$2$1
                                /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                                private static Boolean m930invokeZmokQxo(Object it3) {
                                    Intrinsics.checkNotNullParameter(it3, "it");
                                    return Boolean.FALSE;
                                }

                                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    Intrinsics.checkNotNullParameter(((KeyEvent) p1).unbox-impl(), "it");
                                    return Boolean.FALSE;
                                }
                            };
                            $composer2.updateRememberedValue(value$iv16);
                            obj13 = value$iv16;
                        } else {
                            obj13 = it$iv9;
                        }
                        function3 = (Function1) obj13;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(456149968, $dirty, NO_TOOLBAR, "com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowser (AnimeBrowser.kt:75)");
                    }
                    gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv17 = new FocusRequester();
                        $composer2.updateRememberedValue(value$iv17);
                        obj = value$iv17;
                    } else {
                        obj = it$iv;
                    }
                    FocusRequester searchFocus2 = (FocusRequester) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv18 = SnapshotStateKt.mutableStateOf$default(new AnimeFilters(null, spec.getDefaultSort(), null, null, null, 29), (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv18);
                        obj2 = value$iv18;
                    } else {
                        obj2 = it$iv2;
                    }
                    filters$delegate = (MutableState) obj2;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv19 = SnapshotIntStateKt.mutableIntStateOf(NO_TOOLBAR);
                        $composer2.updateRememberedValue(value$iv19);
                        obj3 = value$iv19;
                    } else {
                        obj3 = it$iv3;
                    }
                    toolbarIndex$delegate = (MutableIntState) obj3;
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv20 = SnapshotIntStateKt.mutableIntStateOf(0);
                        $composer2.updateRememberedValue(value$iv20);
                        obj4 = value$iv20;
                    } else {
                        obj4 = it$iv4;
                    }
                    MutableIntState focusedIndex$delegate2 = (MutableIntState) obj4;
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv21 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv21);
                        obj5 = value$iv21;
                    } else {
                        obj5 = it$iv5;
                    }
                    MutableState searchFocused$delegate2 = (MutableState) obj5;
                    it$iv6 = $composer2.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv22 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv22);
                        obj6 = value$iv22;
                    } else {
                        obj6 = it$iv6;
                    }
                    MutableState picker$delegate2 = (MutableState) obj6;
                    CompositionLocal this_$iv2 = RailFocusKt.getLocalFocusNavigationRail();
                    Function0 leaveToRail2 = (Function0) $composer2.consume(this_$iv2);
                    AnimeFilters animeFiltersAnimeBrowser$lambda$5 = AnimeBrowser$lambda$4(filters$delegate);
                    if (($dirty & 14) != 4) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    invalid$iv = z2 | $composer2.changed(animeFiltersAnimeBrowser$lambda$5);
                    Object it$iv16 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        AnimeListLogic animeListLogic2 = AnimeListLogic.INSTANCE;
                        Object value$iv23 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                        $composer2.updateRememberedValue(value$iv23);
                        obj7 = value$iv23;
                    } else {
                        AnimeListLogic animeListLogic3 = AnimeListLogic.INSTANCE;
                        Object value$iv24 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                        $composer2.updateRememberedValue(value$iv24);
                        obj7 = value$iv24;
                    }
                    List results2 = (List) obj7;
                    if (($dirty & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    invalid$iv2 = z3;
                    Object it$iv17 = $composer2.rememberedValue();
                    if (invalid$iv2) {
                        List listListOf3 = CollectionsKt.listOf((Object) null);
                        Iterable $this$filter$iv3 = AnimeType.getEntries();
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            type = (AnimeType) element$iv$iv;
                            $this$any$iv = list;
                            if (!($this$any$iv instanceof Collection)) {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (((Anime) it.next()).getType() == type) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            } else {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (((Anime) it.next()).getType() == type) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            }
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Object value$iv110 = CollectionsKt.plus(listListOf3, (List) destination$iv$iv);
                        $composer2.updateRememberedValue(value$iv110);
                        obj8 = value$iv110;
                    } else {
                        List listListOf4 = CollectionsKt.listOf((Object) null);
                        Iterable $this$filter$iv4 = AnimeType.getEntries();
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            type = (AnimeType) element$iv$iv;
                            $this$any$iv = list;
                            if (!($this$any$iv instanceof Collection)) {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (((Anime) it.next()).getType() == type) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            } else {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (((Anime) it.next()).getType() == type) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            }
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Object value$iv111 = CollectionsKt.plus(listListOf4, (List) destination$iv$iv);
                        $composer2.updateRememberedValue(value$iv111);
                        obj8 = value$iv111;
                    }
                    List typeOptions2 = (List) obj8;
                    if (($dirty & 14) != 4) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    invalid$iv3 = z7;
                    Object it$iv18 = $composer2.rememberedValue();
                    if (invalid$iv3) {
                        List listListOf5 = CollectionsKt.listOf((Object) null);
                        Iterable $this$filter$iv5 = AnimeStatus.getEntries();
                        destination$iv$iv2 = new ArrayList();
                        while (r0.hasNext()) {
                            status = (AnimeStatus) element$iv$iv2;
                            $this$any$iv2 = list;
                            if (!($this$any$iv2 instanceof Collection)) {
                                it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z9 = false;
                                        break;
                                    }
                                    if (((Anime) it2.next()).getStatus() == status) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            } else {
                                it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z9 = false;
                                        break;
                                    }
                                    if (((Anime) it2.next()).getStatus() == status) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            }
                            if (z9) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        Object value$iv112 = CollectionsKt.plus(listListOf5, (List) destination$iv$iv2);
                        $composer2.updateRememberedValue(value$iv112);
                        obj9 = value$iv112;
                    } else {
                        List listListOf6 = CollectionsKt.listOf((Object) null);
                        Iterable $this$filter$iv6 = AnimeStatus.getEntries();
                        destination$iv$iv2 = new ArrayList();
                        while (r0.hasNext()) {
                            status = (AnimeStatus) element$iv$iv2;
                            $this$any$iv2 = list;
                            if (!($this$any$iv2 instanceof Collection)) {
                                it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z9 = false;
                                        break;
                                    }
                                    if (((Anime) it2.next()).getStatus() == status) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            } else {
                                it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z9 = false;
                                        break;
                                    }
                                    if (((Anime) it2.next()).getStatus() == status) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            }
                            if (z9) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        Object value$iv113 = CollectionsKt.plus(listListOf6, (List) destination$iv$iv2);
                        $composer2.updateRememberedValue(value$iv113);
                        obj9 = value$iv113;
                    }
                    List statusOptions2 = (List) obj9;
                    if (($dirty & 14) != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    invalid$iv4 = z10;
                    Object it$iv19 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                        Object value$iv114 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                        $composer2.updateRememberedValue(value$iv114);
                        obj10 = value$iv114;
                    } else {
                        Object value$iv115 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                        $composer2.updateRememberedValue(value$iv115);
                        obj10 = value$iv115;
                    }
                    List yearOptions2 = (List) obj10;
                    it$iv7 = $composer2.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv116 = SnapshotStateKt.derivedStateOf(() -> {
                            return AnimeBrowser$lambda$22$0(r0);
                        });
                        $composer2.updateRememberedValue(value$iv116);
                        obj11 = value$iv116;
                    } else {
                        obj11 = it$iv7;
                    }
                    State collapsed$delegate2 = (State) obj11;
                    $this$AnimeBrowser_u24lambda_u2424 = CollectionsKt.createListBuilder();
                    $this$AnimeBrowser_u24lambda_u2424.add(0);
                    $this$AnimeBrowser_u24lambda_u2424.add(1);
                    if (spec.getAdvancedFilters()) {
                        $this$AnimeBrowser_u24lambda_u2424.addAll(CollectionsKt.listOf(new Integer[]{2, 3, 4}));
                    }
                    if (AnimeBrowser$lambda$4(filters$delegate).isActive()) {
                        $this$AnimeBrowser_u24lambda_u2424.add(5);
                    }
                    controls = CollectionsKt.build($this$AnimeBrowser_u24lambda_u2424);
                    if (AnimeBrowser$lambda$7(toolbarIndex$delegate) != NO_TOOLBAR) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    toolbarOpen = z11;
                    it$iv8 = controls;
                    invalid$iv5 = $composer2.changed(toolbarOpen) | $composer2.changedInstance(controls);
                    Object it$iv110 = $composer2.rememberedValue();
                    if (invalid$iv5) {
                        Object value$iv117 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                        it$iv8 = it$iv8;
                        $composer2.updateRememberedValue(value$iv117);
                        obj12 = value$iv117;
                    } else {
                        Object value$iv118 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                        it$iv8 = it$iv8;
                        $composer2.updateRememberedValue(value$iv118);
                        obj12 = value$iv118;
                    }
                    EffectsKt.LaunchedEffect(it$iv8, (Function2) obj12, $composer2, 0);
                    Function1<? super KeyEvent, Boolean> function9 = function3;
                    Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function10 = function2;
                    BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), ColorKt.Color(4278782220L), (Shape) null, 2, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1832335686, true, (v23, v24, v25) -> {
                        return AnimeBrowser$lambda$26(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, v23, v24, v25);
                    }, $composer2, 54), $composer2, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier3 = modifier;
                    Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function11 = function2;
                    Function1<? super KeyEvent, Boolean> function12 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return AnimeBrowser$lambda$27(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i4 = $dirty;
            i5 = User32.WS_CAPTION;
            $dirty = i4 | i5;
            if ((i & 256) != 0) {
                if (($changed & 100663296) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i7 = 67108864;
                    } else {
                        i7 = 33554432;
                    }
                }
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 64) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 128) != 0) {
                        it$iv10 = $composer2.rememberedValue();
                        if (it$iv10 == Composer.Companion.getEmpty()) {
                            Object value$iv119 = AnimeBrowserKt::AnimeBrowser$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv119);
                            obj14 = value$iv119;
                        } else {
                            obj14 = it$iv10;
                        }
                        function2 = (Function1) obj14;
                    }
                    if ((i & 256) != 0) {
                        it$iv9 = $composer2.rememberedValue();
                        if (it$iv9 == Composer.Companion.getEmpty()) {
                            Object value$iv120 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt$AnimeBrowser$2$1
                                /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                                private static Boolean m930invokeZmokQxo(Object it3) {
                                    Intrinsics.checkNotNullParameter(it3, "it");
                                    return Boolean.FALSE;
                                }

                                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    Intrinsics.checkNotNullParameter(((KeyEvent) p1).unbox-impl(), "it");
                                    return Boolean.FALSE;
                                }
                            };
                            $composer2.updateRememberedValue(value$iv120);
                            obj13 = value$iv120;
                        } else {
                            obj13 = it$iv9;
                        }
                        function3 = (Function1) obj13;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(456149968, $dirty, NO_TOOLBAR, "com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowser (AnimeBrowser.kt:75)");
                    }
                    gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv121 = new FocusRequester();
                        $composer2.updateRememberedValue(value$iv121);
                        obj = value$iv121;
                    } else {
                        obj = it$iv;
                    }
                    FocusRequester searchFocus3 = (FocusRequester) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv122 = SnapshotStateKt.mutableStateOf$default(new AnimeFilters(null, spec.getDefaultSort(), null, null, null, 29), (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv122);
                        obj2 = value$iv122;
                    } else {
                        obj2 = it$iv2;
                    }
                    filters$delegate = (MutableState) obj2;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv123 = SnapshotIntStateKt.mutableIntStateOf(NO_TOOLBAR);
                        $composer2.updateRememberedValue(value$iv123);
                        obj3 = value$iv123;
                    } else {
                        obj3 = it$iv3;
                    }
                    toolbarIndex$delegate = (MutableIntState) obj3;
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv25 = SnapshotIntStateKt.mutableIntStateOf(0);
                        $composer2.updateRememberedValue(value$iv25);
                        obj4 = value$iv25;
                    } else {
                        obj4 = it$iv4;
                    }
                    MutableIntState focusedIndex$delegate3 = (MutableIntState) obj4;
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv26 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv26);
                        obj5 = value$iv26;
                    } else {
                        obj5 = it$iv5;
                    }
                    MutableState searchFocused$delegate3 = (MutableState) obj5;
                    it$iv6 = $composer2.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv27 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv27);
                        obj6 = value$iv27;
                    } else {
                        obj6 = it$iv6;
                    }
                    MutableState picker$delegate3 = (MutableState) obj6;
                    CompositionLocal this_$iv3 = RailFocusKt.getLocalFocusNavigationRail();
                    Function0 leaveToRail3 = (Function0) $composer2.consume(this_$iv3);
                    AnimeFilters animeFiltersAnimeBrowser$lambda$6 = AnimeBrowser$lambda$4(filters$delegate);
                    if (($dirty & 14) != 4) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    invalid$iv = z2 | $composer2.changed(animeFiltersAnimeBrowser$lambda$6);
                    Object it$iv111 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        AnimeListLogic animeListLogic4 = AnimeListLogic.INSTANCE;
                        Object value$iv28 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                        $composer2.updateRememberedValue(value$iv28);
                        obj7 = value$iv28;
                    } else {
                        AnimeListLogic animeListLogic5 = AnimeListLogic.INSTANCE;
                        Object value$iv29 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                        $composer2.updateRememberedValue(value$iv29);
                        obj7 = value$iv29;
                    }
                    List results3 = (List) obj7;
                    if (($dirty & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    invalid$iv2 = z3;
                    Object it$iv112 = $composer2.rememberedValue();
                    if (invalid$iv2) {
                        List listListOf7 = CollectionsKt.listOf((Object) null);
                        Iterable $this$filter$iv7 = AnimeType.getEntries();
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            type = (AnimeType) element$iv$iv;
                            $this$any$iv = list;
                            if (!($this$any$iv instanceof Collection)) {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (((Anime) it.next()).getType() == type) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            } else {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (((Anime) it.next()).getType() == type) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            }
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Object value$iv1110 = CollectionsKt.plus(listListOf7, (List) destination$iv$iv);
                        $composer2.updateRememberedValue(value$iv1110);
                        obj8 = value$iv1110;
                    } else {
                        List listListOf8 = CollectionsKt.listOf((Object) null);
                        Iterable $this$filter$iv8 = AnimeType.getEntries();
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            type = (AnimeType) element$iv$iv;
                            $this$any$iv = list;
                            if (!($this$any$iv instanceof Collection)) {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (((Anime) it.next()).getType() == type) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            } else {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (((Anime) it.next()).getType() == type) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            }
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Object value$iv1111 = CollectionsKt.plus(listListOf8, (List) destination$iv$iv);
                        $composer2.updateRememberedValue(value$iv1111);
                        obj8 = value$iv1111;
                    }
                    List typeOptions3 = (List) obj8;
                    if (($dirty & 14) != 4) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    invalid$iv3 = z7;
                    Object it$iv113 = $composer2.rememberedValue();
                    if (invalid$iv3) {
                        List listListOf9 = CollectionsKt.listOf((Object) null);
                        Iterable $this$filter$iv9 = AnimeStatus.getEntries();
                        destination$iv$iv2 = new ArrayList();
                        while (r0.hasNext()) {
                            status = (AnimeStatus) element$iv$iv2;
                            $this$any$iv2 = list;
                            if (!($this$any$iv2 instanceof Collection)) {
                                it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z9 = false;
                                        break;
                                    }
                                    if (((Anime) it2.next()).getStatus() == status) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            } else {
                                it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z9 = false;
                                        break;
                                    }
                                    if (((Anime) it2.next()).getStatus() == status) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            }
                            if (z9) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        Object value$iv1112 = CollectionsKt.plus(listListOf9, (List) destination$iv$iv2);
                        $composer2.updateRememberedValue(value$iv1112);
                        obj9 = value$iv1112;
                    } else {
                        List listListOf10 = CollectionsKt.listOf((Object) null);
                        Iterable $this$filter$iv10 = AnimeStatus.getEntries();
                        destination$iv$iv2 = new ArrayList();
                        while (r0.hasNext()) {
                            status = (AnimeStatus) element$iv$iv2;
                            $this$any$iv2 = list;
                            if (!($this$any$iv2 instanceof Collection)) {
                                it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z9 = false;
                                        break;
                                    }
                                    if (((Anime) it2.next()).getStatus() == status) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            } else {
                                it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z9 = false;
                                        break;
                                    }
                                    if (((Anime) it2.next()).getStatus() == status) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            }
                            if (z9) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        Object value$iv1113 = CollectionsKt.plus(listListOf10, (List) destination$iv$iv2);
                        $composer2.updateRememberedValue(value$iv1113);
                        obj9 = value$iv1113;
                    }
                    List statusOptions3 = (List) obj9;
                    if (($dirty & 14) != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    invalid$iv4 = z10;
                    Object it$iv114 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                        Object value$iv1114 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                        $composer2.updateRememberedValue(value$iv1114);
                        obj10 = value$iv1114;
                    } else {
                        Object value$iv1115 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                        $composer2.updateRememberedValue(value$iv1115);
                        obj10 = value$iv1115;
                    }
                    List yearOptions3 = (List) obj10;
                    it$iv7 = $composer2.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv1116 = SnapshotStateKt.derivedStateOf(() -> {
                            return AnimeBrowser$lambda$22$0(r0);
                        });
                        $composer2.updateRememberedValue(value$iv1116);
                        obj11 = value$iv1116;
                    } else {
                        obj11 = it$iv7;
                    }
                    State collapsed$delegate3 = (State) obj11;
                    $this$AnimeBrowser_u24lambda_u2424 = CollectionsKt.createListBuilder();
                    $this$AnimeBrowser_u24lambda_u2424.add(0);
                    $this$AnimeBrowser_u24lambda_u2424.add(1);
                    if (spec.getAdvancedFilters()) {
                        $this$AnimeBrowser_u24lambda_u2424.addAll(CollectionsKt.listOf(new Integer[]{2, 3, 4}));
                    }
                    if (AnimeBrowser$lambda$4(filters$delegate).isActive()) {
                        $this$AnimeBrowser_u24lambda_u2424.add(5);
                    }
                    controls = CollectionsKt.build($this$AnimeBrowser_u24lambda_u2424);
                    if (AnimeBrowser$lambda$7(toolbarIndex$delegate) != NO_TOOLBAR) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    toolbarOpen = z11;
                    it$iv8 = controls;
                    invalid$iv5 = $composer2.changed(toolbarOpen) | $composer2.changedInstance(controls);
                    Object it$iv115 = $composer2.rememberedValue();
                    if (invalid$iv5) {
                        Object value$iv1117 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                        it$iv8 = it$iv8;
                        $composer2.updateRememberedValue(value$iv1117);
                        obj12 = value$iv1117;
                    } else {
                        Object value$iv1118 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                        it$iv8 = it$iv8;
                        $composer2.updateRememberedValue(value$iv1118);
                        obj12 = value$iv1118;
                    }
                    EffectsKt.LaunchedEffect(it$iv8, (Function2) obj12, $composer2, 0);
                    Function1<? super KeyEvent, Boolean> function13 = function3;
                    Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function14 = function2;
                    BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), ColorKt.Color(4278782220L), (Shape) null, 2, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1832335686, true, (v23, v24, v25) -> {
                        return AnimeBrowser$lambda$26(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, v23, v24, v25);
                    }, $composer2, 54), $composer2, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier4 = modifier;
                    Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function15 = function2;
                    Function1<? super KeyEvent, Boolean> function16 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return AnimeBrowser$lambda$27(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i6 = $dirty;
            i7 = 100663296;
            $dirty = i6 | i7;
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 64) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 128) != 0) {
                    it$iv10 = $composer2.rememberedValue();
                    if (it$iv10 == Composer.Companion.getEmpty()) {
                        Object value$iv1119 = AnimeBrowserKt::AnimeBrowser$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv1119);
                        obj14 = value$iv1119;
                    } else {
                        obj14 = it$iv10;
                    }
                    function2 = (Function1) obj14;
                }
                if ((i & 256) != 0) {
                    it$iv9 = $composer2.rememberedValue();
                    if (it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv124 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt$AnimeBrowser$2$1
                            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                            private static Boolean m930invokeZmokQxo(Object it3) {
                                Intrinsics.checkNotNullParameter(it3, "it");
                                return Boolean.FALSE;
                            }

                            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                Intrinsics.checkNotNullParameter(((KeyEvent) p1).unbox-impl(), "it");
                                return Boolean.FALSE;
                            }
                        };
                        $composer2.updateRememberedValue(value$iv124);
                        obj13 = value$iv124;
                    } else {
                        obj13 = it$iv9;
                    }
                    function3 = (Function1) obj13;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(456149968, $dirty, NO_TOOLBAR, "com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowser (AnimeBrowser.kt:75)");
                }
                gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv125 = new FocusRequester();
                    $composer2.updateRememberedValue(value$iv125);
                    obj = value$iv125;
                } else {
                    obj = it$iv;
                }
                FocusRequester searchFocus4 = (FocusRequester) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv126 = SnapshotStateKt.mutableStateOf$default(new AnimeFilters(null, spec.getDefaultSort(), null, null, null, 29), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv126);
                    obj2 = value$iv126;
                } else {
                    obj2 = it$iv2;
                }
                filters$delegate = (MutableState) obj2;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv127 = SnapshotIntStateKt.mutableIntStateOf(NO_TOOLBAR);
                    $composer2.updateRememberedValue(value$iv127);
                    obj3 = value$iv127;
                } else {
                    obj3 = it$iv3;
                }
                toolbarIndex$delegate = (MutableIntState) obj3;
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv210 = SnapshotIntStateKt.mutableIntStateOf(0);
                    $composer2.updateRememberedValue(value$iv210);
                    obj4 = value$iv210;
                } else {
                    obj4 = it$iv4;
                }
                MutableIntState focusedIndex$delegate4 = (MutableIntState) obj4;
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv211 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv211);
                    obj5 = value$iv211;
                } else {
                    obj5 = it$iv5;
                }
                MutableState searchFocused$delegate4 = (MutableState) obj5;
                it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv212 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv212);
                    obj6 = value$iv212;
                } else {
                    obj6 = it$iv6;
                }
                MutableState picker$delegate4 = (MutableState) obj6;
                CompositionLocal this_$iv4 = RailFocusKt.getLocalFocusNavigationRail();
                Function0 leaveToRail4 = (Function0) $composer2.consume(this_$iv4);
                AnimeFilters animeFiltersAnimeBrowser$lambda$7 = AnimeBrowser$lambda$4(filters$delegate);
                if (($dirty & 14) != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                invalid$iv = z2 | $composer2.changed(animeFiltersAnimeBrowser$lambda$7);
                Object it$iv116 = $composer2.rememberedValue();
                if (invalid$iv) {
                    AnimeListLogic animeListLogic6 = AnimeListLogic.INSTANCE;
                    Object value$iv213 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                    $composer2.updateRememberedValue(value$iv213);
                    obj7 = value$iv213;
                } else {
                    AnimeListLogic animeListLogic7 = AnimeListLogic.INSTANCE;
                    Object value$iv214 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                    $composer2.updateRememberedValue(value$iv214);
                    obj7 = value$iv214;
                }
                List results4 = (List) obj7;
                if (($dirty & 14) != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv2 = z3;
                Object it$iv117 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    List listListOf11 = CollectionsKt.listOf((Object) null);
                    Iterable $this$filter$iv11 = AnimeType.getEntries();
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        type = (AnimeType) element$iv$iv;
                        $this$any$iv = list;
                        if (!($this$any$iv instanceof Collection)) {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (((Anime) it.next()).getType() == type) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z5 = true;
                                    break;
                                }
                            }
                        } else {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (((Anime) it.next()).getType() == type) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z5 = true;
                                    break;
                                }
                            }
                        }
                        if (z5) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Object value$iv11110 = CollectionsKt.plus(listListOf11, (List) destination$iv$iv);
                    $composer2.updateRememberedValue(value$iv11110);
                    obj8 = value$iv11110;
                } else {
                    List listListOf12 = CollectionsKt.listOf((Object) null);
                    Iterable $this$filter$iv12 = AnimeType.getEntries();
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        type = (AnimeType) element$iv$iv;
                        $this$any$iv = list;
                        if (!($this$any$iv instanceof Collection)) {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (((Anime) it.next()).getType() == type) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z5 = true;
                                    break;
                                }
                            }
                        } else {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (((Anime) it.next()).getType() == type) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z5 = true;
                                    break;
                                }
                            }
                        }
                        if (z5) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Object value$iv11111 = CollectionsKt.plus(listListOf12, (List) destination$iv$iv);
                    $composer2.updateRememberedValue(value$iv11111);
                    obj8 = value$iv11111;
                }
                List typeOptions4 = (List) obj8;
                if (($dirty & 14) != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                invalid$iv3 = z7;
                Object it$iv118 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    List listListOf13 = CollectionsKt.listOf((Object) null);
                    Iterable $this$filter$iv13 = AnimeStatus.getEntries();
                    destination$iv$iv2 = new ArrayList();
                    while (r0.hasNext()) {
                        status = (AnimeStatus) element$iv$iv2;
                        $this$any$iv2 = list;
                        if (!($this$any$iv2 instanceof Collection)) {
                            it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z9 = false;
                                    break;
                                }
                                if (((Anime) it2.next()).getStatus() == status) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    z9 = true;
                                    break;
                                }
                            }
                        } else {
                            it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z9 = false;
                                    break;
                                }
                                if (((Anime) it2.next()).getStatus() == status) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    z9 = true;
                                    break;
                                }
                            }
                        }
                        if (z9) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                    }
                    Object value$iv11112 = CollectionsKt.plus(listListOf13, (List) destination$iv$iv2);
                    $composer2.updateRememberedValue(value$iv11112);
                    obj9 = value$iv11112;
                } else {
                    List listListOf14 = CollectionsKt.listOf((Object) null);
                    Iterable $this$filter$iv14 = AnimeStatus.getEntries();
                    destination$iv$iv2 = new ArrayList();
                    while (r0.hasNext()) {
                        status = (AnimeStatus) element$iv$iv2;
                        $this$any$iv2 = list;
                        if (!($this$any$iv2 instanceof Collection)) {
                            it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z9 = false;
                                    break;
                                }
                                if (((Anime) it2.next()).getStatus() == status) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    z9 = true;
                                    break;
                                }
                            }
                        } else {
                            it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z9 = false;
                                    break;
                                }
                                if (((Anime) it2.next()).getStatus() == status) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    z9 = true;
                                    break;
                                }
                            }
                        }
                        if (z9) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                    }
                    Object value$iv11113 = CollectionsKt.plus(listListOf14, (List) destination$iv$iv2);
                    $composer2.updateRememberedValue(value$iv11113);
                    obj9 = value$iv11113;
                }
                List statusOptions4 = (List) obj9;
                if (($dirty & 14) != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                invalid$iv4 = z10;
                Object it$iv119 = $composer2.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv11114 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                    $composer2.updateRememberedValue(value$iv11114);
                    obj10 = value$iv11114;
                } else {
                    Object value$iv11115 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                    $composer2.updateRememberedValue(value$iv11115);
                    obj10 = value$iv11115;
                }
                List yearOptions4 = (List) obj10;
                it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv11116 = SnapshotStateKt.derivedStateOf(() -> {
                        return AnimeBrowser$lambda$22$0(r0);
                    });
                    $composer2.updateRememberedValue(value$iv11116);
                    obj11 = value$iv11116;
                } else {
                    obj11 = it$iv7;
                }
                State collapsed$delegate4 = (State) obj11;
                $this$AnimeBrowser_u24lambda_u2424 = CollectionsKt.createListBuilder();
                $this$AnimeBrowser_u24lambda_u2424.add(0);
                $this$AnimeBrowser_u24lambda_u2424.add(1);
                if (spec.getAdvancedFilters()) {
                    $this$AnimeBrowser_u24lambda_u2424.addAll(CollectionsKt.listOf(new Integer[]{2, 3, 4}));
                }
                if (AnimeBrowser$lambda$4(filters$delegate).isActive()) {
                    $this$AnimeBrowser_u24lambda_u2424.add(5);
                }
                controls = CollectionsKt.build($this$AnimeBrowser_u24lambda_u2424);
                if (AnimeBrowser$lambda$7(toolbarIndex$delegate) != NO_TOOLBAR) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                toolbarOpen = z11;
                it$iv8 = controls;
                invalid$iv5 = $composer2.changed(toolbarOpen) | $composer2.changedInstance(controls);
                Object it$iv1110 = $composer2.rememberedValue();
                if (invalid$iv5) {
                    Object value$iv11117 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                    it$iv8 = it$iv8;
                    $composer2.updateRememberedValue(value$iv11117);
                    obj12 = value$iv11117;
                } else {
                    Object value$iv11118 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                    it$iv8 = it$iv8;
                    $composer2.updateRememberedValue(value$iv11118);
                    obj12 = value$iv11118;
                }
                EffectsKt.LaunchedEffect(it$iv8, (Function2) obj12, $composer2, 0);
                Function1<? super KeyEvent, Boolean> function17 = function3;
                Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function18 = function2;
                BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), ColorKt.Color(4278782220L), (Shape) null, 2, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1832335686, true, (v23, v24, v25) -> {
                    return AnimeBrowser$lambda$26(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, v23, v24, v25);
                }, $composer2, 54), $composer2, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier5 = modifier;
                Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function19 = function2;
                Function1<? super KeyEvent, Boolean> function110 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return AnimeBrowser$lambda$27(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i2 = $dirty;
        i3 = 1572864;
        $dirty = i2 | i3;
        if ((i & 128) != 0) {
            if (($changed & User32.WS_CAPTION) == 0) {
                i4 = $dirty;
                if ($composer2.changedInstance(function2)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
            }
            if ((i & 256) != 0) {
                if (($changed & 100663296) == 0) {
                    i6 = $dirty;
                    if ($composer2.changedInstance(function3)) {
                        i7 = 67108864;
                    } else {
                        i7 = 33554432;
                    }
                }
                if (($dirty & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if ($composer2.shouldExecute(z, $dirty & 1)) {
                    if ((i & 64) != 0) {
                        modifier = (Modifier) Modifier.Companion;
                    }
                    if ((i & 128) != 0) {
                        it$iv10 = $composer2.rememberedValue();
                        if (it$iv10 == Composer.Companion.getEmpty()) {
                            Object value$iv11119 = AnimeBrowserKt::AnimeBrowser$lambda$0$0;
                            $composer2.updateRememberedValue(value$iv11119);
                            obj14 = value$iv11119;
                        } else {
                            obj14 = it$iv10;
                        }
                        function2 = (Function1) obj14;
                    }
                    if ((i & 256) != 0) {
                        it$iv9 = $composer2.rememberedValue();
                        if (it$iv9 == Composer.Companion.getEmpty()) {
                            Object value$iv128 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt$AnimeBrowser$2$1
                                /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                                private static Boolean m930invokeZmokQxo(Object it3) {
                                    Intrinsics.checkNotNullParameter(it3, "it");
                                    return Boolean.FALSE;
                                }

                                public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    Intrinsics.checkNotNullParameter(((KeyEvent) p1).unbox-impl(), "it");
                                    return Boolean.FALSE;
                                }
                            };
                            $composer2.updateRememberedValue(value$iv128);
                            obj13 = value$iv128;
                        } else {
                            obj13 = it$iv9;
                        }
                        function3 = (Function1) obj13;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(456149968, $dirty, NO_TOOLBAR, "com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowser (AnimeBrowser.kt:75)");
                    }
                    gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv129 = new FocusRequester();
                        $composer2.updateRememberedValue(value$iv129);
                        obj = value$iv129;
                    } else {
                        obj = it$iv;
                    }
                    FocusRequester searchFocus5 = (FocusRequester) obj;
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv1210 = SnapshotStateKt.mutableStateOf$default(new AnimeFilters(null, spec.getDefaultSort(), null, null, null, 29), (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv1210);
                        obj2 = value$iv1210;
                    } else {
                        obj2 = it$iv2;
                    }
                    filters$delegate = (MutableState) obj2;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv1211 = SnapshotIntStateKt.mutableIntStateOf(NO_TOOLBAR);
                        $composer2.updateRememberedValue(value$iv1211);
                        obj3 = value$iv1211;
                    } else {
                        obj3 = it$iv3;
                    }
                    toolbarIndex$delegate = (MutableIntState) obj3;
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv215 = SnapshotIntStateKt.mutableIntStateOf(0);
                        $composer2.updateRememberedValue(value$iv215);
                        obj4 = value$iv215;
                    } else {
                        obj4 = it$iv4;
                    }
                    MutableIntState focusedIndex$delegate5 = (MutableIntState) obj4;
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv216 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv216);
                        obj5 = value$iv216;
                    } else {
                        obj5 = it$iv5;
                    }
                    MutableState searchFocused$delegate5 = (MutableState) obj5;
                    it$iv6 = $composer2.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv217 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                        $composer2.updateRememberedValue(value$iv217);
                        obj6 = value$iv217;
                    } else {
                        obj6 = it$iv6;
                    }
                    MutableState picker$delegate5 = (MutableState) obj6;
                    CompositionLocal this_$iv5 = RailFocusKt.getLocalFocusNavigationRail();
                    Function0 leaveToRail5 = (Function0) $composer2.consume(this_$iv5);
                    AnimeFilters animeFiltersAnimeBrowser$lambda$8 = AnimeBrowser$lambda$4(filters$delegate);
                    if (($dirty & 14) != 4) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    invalid$iv = z2 | $composer2.changed(animeFiltersAnimeBrowser$lambda$8);
                    Object it$iv1111 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        AnimeListLogic animeListLogic8 = AnimeListLogic.INSTANCE;
                        Object value$iv218 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                        $composer2.updateRememberedValue(value$iv218);
                        obj7 = value$iv218;
                    } else {
                        AnimeListLogic animeListLogic9 = AnimeListLogic.INSTANCE;
                        Object value$iv219 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                        $composer2.updateRememberedValue(value$iv219);
                        obj7 = value$iv219;
                    }
                    List results5 = (List) obj7;
                    if (($dirty & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    invalid$iv2 = z3;
                    Object it$iv1112 = $composer2.rememberedValue();
                    if (invalid$iv2) {
                        List listListOf15 = CollectionsKt.listOf((Object) null);
                        Iterable $this$filter$iv15 = AnimeType.getEntries();
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            type = (AnimeType) element$iv$iv;
                            $this$any$iv = list;
                            if (!($this$any$iv instanceof Collection)) {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (((Anime) it.next()).getType() == type) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            } else {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (((Anime) it.next()).getType() == type) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            }
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Object value$iv111110 = CollectionsKt.plus(listListOf15, (List) destination$iv$iv);
                        $composer2.updateRememberedValue(value$iv111110);
                        obj8 = value$iv111110;
                    } else {
                        List listListOf16 = CollectionsKt.listOf((Object) null);
                        Iterable $this$filter$iv16 = AnimeType.getEntries();
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            type = (AnimeType) element$iv$iv;
                            $this$any$iv = list;
                            if (!($this$any$iv instanceof Collection)) {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (((Anime) it.next()).getType() == type) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            } else {
                                it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z5 = false;
                                        break;
                                    }
                                    if (((Anime) it.next()).getType() == type) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        z5 = true;
                                        break;
                                    }
                                }
                            }
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Object value$iv111111 = CollectionsKt.plus(listListOf16, (List) destination$iv$iv);
                        $composer2.updateRememberedValue(value$iv111111);
                        obj8 = value$iv111111;
                    }
                    List typeOptions5 = (List) obj8;
                    if (($dirty & 14) != 4) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    invalid$iv3 = z7;
                    Object it$iv1113 = $composer2.rememberedValue();
                    if (invalid$iv3) {
                        List listListOf17 = CollectionsKt.listOf((Object) null);
                        Iterable $this$filter$iv17 = AnimeStatus.getEntries();
                        destination$iv$iv2 = new ArrayList();
                        while (r0.hasNext()) {
                            status = (AnimeStatus) element$iv$iv2;
                            $this$any$iv2 = list;
                            if (!($this$any$iv2 instanceof Collection)) {
                                it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z9 = false;
                                        break;
                                    }
                                    if (((Anime) it2.next()).getStatus() == status) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            } else {
                                it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z9 = false;
                                        break;
                                    }
                                    if (((Anime) it2.next()).getStatus() == status) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            }
                            if (z9) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        Object value$iv111112 = CollectionsKt.plus(listListOf17, (List) destination$iv$iv2);
                        $composer2.updateRememberedValue(value$iv111112);
                        obj9 = value$iv111112;
                    } else {
                        List listListOf18 = CollectionsKt.listOf((Object) null);
                        Iterable $this$filter$iv18 = AnimeStatus.getEntries();
                        destination$iv$iv2 = new ArrayList();
                        while (r0.hasNext()) {
                            status = (AnimeStatus) element$iv$iv2;
                            $this$any$iv2 = list;
                            if (!($this$any$iv2 instanceof Collection)) {
                                it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z9 = false;
                                        break;
                                    }
                                    if (((Anime) it2.next()).getStatus() == status) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            } else {
                                it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z9 = false;
                                        break;
                                    }
                                    if (((Anime) it2.next()).getStatus() == status) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    if (z8) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            }
                            if (z9) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        Object value$iv111113 = CollectionsKt.plus(listListOf18, (List) destination$iv$iv2);
                        $composer2.updateRememberedValue(value$iv111113);
                        obj9 = value$iv111113;
                    }
                    List statusOptions5 = (List) obj9;
                    if (($dirty & 14) != 4) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    invalid$iv4 = z10;
                    Object it$iv1114 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                        Object value$iv111114 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                        $composer2.updateRememberedValue(value$iv111114);
                        obj10 = value$iv111114;
                    } else {
                        Object value$iv111115 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                        $composer2.updateRememberedValue(value$iv111115);
                        obj10 = value$iv111115;
                    }
                    List yearOptions5 = (List) obj10;
                    it$iv7 = $composer2.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv111116 = SnapshotStateKt.derivedStateOf(() -> {
                            return AnimeBrowser$lambda$22$0(r0);
                        });
                        $composer2.updateRememberedValue(value$iv111116);
                        obj11 = value$iv111116;
                    } else {
                        obj11 = it$iv7;
                    }
                    State collapsed$delegate5 = (State) obj11;
                    $this$AnimeBrowser_u24lambda_u2424 = CollectionsKt.createListBuilder();
                    $this$AnimeBrowser_u24lambda_u2424.add(0);
                    $this$AnimeBrowser_u24lambda_u2424.add(1);
                    if (spec.getAdvancedFilters()) {
                        $this$AnimeBrowser_u24lambda_u2424.addAll(CollectionsKt.listOf(new Integer[]{2, 3, 4}));
                    }
                    if (AnimeBrowser$lambda$4(filters$delegate).isActive()) {
                        $this$AnimeBrowser_u24lambda_u2424.add(5);
                    }
                    controls = CollectionsKt.build($this$AnimeBrowser_u24lambda_u2424);
                    if (AnimeBrowser$lambda$7(toolbarIndex$delegate) != NO_TOOLBAR) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    toolbarOpen = z11;
                    it$iv8 = controls;
                    invalid$iv5 = $composer2.changed(toolbarOpen) | $composer2.changedInstance(controls);
                    Object it$iv1115 = $composer2.rememberedValue();
                    if (invalid$iv5) {
                        Object value$iv111117 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                        it$iv8 = it$iv8;
                        $composer2.updateRememberedValue(value$iv111117);
                        obj12 = value$iv111117;
                    } else {
                        Object value$iv111118 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                        it$iv8 = it$iv8;
                        $composer2.updateRememberedValue(value$iv111118);
                        obj12 = value$iv111118;
                    }
                    EffectsKt.LaunchedEffect(it$iv8, (Function2) obj12, $composer2, 0);
                    Function1<? super KeyEvent, Boolean> function111 = function3;
                    Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function112 = function2;
                    BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), ColorKt.Color(4278782220L), (Shape) null, 2, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1832335686, true, (v23, v24, v25) -> {
                        return AnimeBrowser$lambda$26(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, v23, v24, v25);
                    }, $composer2, 54), $composer2, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                } else {
                    $composer2.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    Modifier modifier6 = modifier;
                    Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function113 = function2;
                    Function1<? super KeyEvent, Boolean> function114 = function3;
                    scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                        return AnimeBrowser$lambda$27(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                    });
                }
            }
            i6 = $dirty;
            i7 = 100663296;
            $dirty = i6 | i7;
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 64) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 128) != 0) {
                    it$iv10 = $composer2.rememberedValue();
                    if (it$iv10 == Composer.Companion.getEmpty()) {
                        Object value$iv111119 = AnimeBrowserKt::AnimeBrowser$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv111119);
                        obj14 = value$iv111119;
                    } else {
                        obj14 = it$iv10;
                    }
                    function2 = (Function1) obj14;
                }
                if ((i & 256) != 0) {
                    it$iv9 = $composer2.rememberedValue();
                    if (it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv1212 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt$AnimeBrowser$2$1
                            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                            private static Boolean m930invokeZmokQxo(Object it3) {
                                Intrinsics.checkNotNullParameter(it3, "it");
                                return Boolean.FALSE;
                            }

                            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                Intrinsics.checkNotNullParameter(((KeyEvent) p1).unbox-impl(), "it");
                                return Boolean.FALSE;
                            }
                        };
                        $composer2.updateRememberedValue(value$iv1212);
                        obj13 = value$iv1212;
                    } else {
                        obj13 = it$iv9;
                    }
                    function3 = (Function1) obj13;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(456149968, $dirty, NO_TOOLBAR, "com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowser (AnimeBrowser.kt:75)");
                }
                gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv1213 = new FocusRequester();
                    $composer2.updateRememberedValue(value$iv1213);
                    obj = value$iv1213;
                } else {
                    obj = it$iv;
                }
                FocusRequester searchFocus6 = (FocusRequester) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv1214 = SnapshotStateKt.mutableStateOf$default(new AnimeFilters(null, spec.getDefaultSort(), null, null, null, 29), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv1214);
                    obj2 = value$iv1214;
                } else {
                    obj2 = it$iv2;
                }
                filters$delegate = (MutableState) obj2;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv1215 = SnapshotIntStateKt.mutableIntStateOf(NO_TOOLBAR);
                    $composer2.updateRememberedValue(value$iv1215);
                    obj3 = value$iv1215;
                } else {
                    obj3 = it$iv3;
                }
                toolbarIndex$delegate = (MutableIntState) obj3;
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv2110 = SnapshotIntStateKt.mutableIntStateOf(0);
                    $composer2.updateRememberedValue(value$iv2110);
                    obj4 = value$iv2110;
                } else {
                    obj4 = it$iv4;
                }
                MutableIntState focusedIndex$delegate6 = (MutableIntState) obj4;
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv2111 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2111);
                    obj5 = value$iv2111;
                } else {
                    obj5 = it$iv5;
                }
                MutableState searchFocused$delegate6 = (MutableState) obj5;
                it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv2112 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2112);
                    obj6 = value$iv2112;
                } else {
                    obj6 = it$iv6;
                }
                MutableState picker$delegate6 = (MutableState) obj6;
                CompositionLocal this_$iv6 = RailFocusKt.getLocalFocusNavigationRail();
                Function0 leaveToRail6 = (Function0) $composer2.consume(this_$iv6);
                AnimeFilters animeFiltersAnimeBrowser$lambda$9 = AnimeBrowser$lambda$4(filters$delegate);
                if (($dirty & 14) != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                invalid$iv = z2 | $composer2.changed(animeFiltersAnimeBrowser$lambda$9);
                Object it$iv1116 = $composer2.rememberedValue();
                if (invalid$iv) {
                    AnimeListLogic animeListLogic10 = AnimeListLogic.INSTANCE;
                    Object value$iv2113 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                    $composer2.updateRememberedValue(value$iv2113);
                    obj7 = value$iv2113;
                } else {
                    AnimeListLogic animeListLogic11 = AnimeListLogic.INSTANCE;
                    Object value$iv2114 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                    $composer2.updateRememberedValue(value$iv2114);
                    obj7 = value$iv2114;
                }
                List results6 = (List) obj7;
                if (($dirty & 14) != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv2 = z3;
                Object it$iv1117 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    List listListOf19 = CollectionsKt.listOf((Object) null);
                    Iterable $this$filter$iv19 = AnimeType.getEntries();
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        type = (AnimeType) element$iv$iv;
                        $this$any$iv = list;
                        if (!($this$any$iv instanceof Collection)) {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (((Anime) it.next()).getType() == type) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z5 = true;
                                    break;
                                }
                            }
                        } else {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (((Anime) it.next()).getType() == type) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z5 = true;
                                    break;
                                }
                            }
                        }
                        if (z5) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Object value$iv1111110 = CollectionsKt.plus(listListOf19, (List) destination$iv$iv);
                    $composer2.updateRememberedValue(value$iv1111110);
                    obj8 = value$iv1111110;
                } else {
                    List listListOf110 = CollectionsKt.listOf((Object) null);
                    Iterable $this$filter$iv110 = AnimeType.getEntries();
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        type = (AnimeType) element$iv$iv;
                        $this$any$iv = list;
                        if (!($this$any$iv instanceof Collection)) {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (((Anime) it.next()).getType() == type) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z5 = true;
                                    break;
                                }
                            }
                        } else {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (((Anime) it.next()).getType() == type) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z5 = true;
                                    break;
                                }
                            }
                        }
                        if (z5) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Object value$iv1111111 = CollectionsKt.plus(listListOf110, (List) destination$iv$iv);
                    $composer2.updateRememberedValue(value$iv1111111);
                    obj8 = value$iv1111111;
                }
                List typeOptions6 = (List) obj8;
                if (($dirty & 14) != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                invalid$iv3 = z7;
                Object it$iv1118 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    List listListOf111 = CollectionsKt.listOf((Object) null);
                    Iterable $this$filter$iv111 = AnimeStatus.getEntries();
                    destination$iv$iv2 = new ArrayList();
                    while (r0.hasNext()) {
                        status = (AnimeStatus) element$iv$iv2;
                        $this$any$iv2 = list;
                        if (!($this$any$iv2 instanceof Collection)) {
                            it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z9 = false;
                                    break;
                                }
                                if (((Anime) it2.next()).getStatus() == status) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    z9 = true;
                                    break;
                                }
                            }
                        } else {
                            it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z9 = false;
                                    break;
                                }
                                if (((Anime) it2.next()).getStatus() == status) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    z9 = true;
                                    break;
                                }
                            }
                        }
                        if (z9) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                    }
                    Object value$iv1111112 = CollectionsKt.plus(listListOf111, (List) destination$iv$iv2);
                    $composer2.updateRememberedValue(value$iv1111112);
                    obj9 = value$iv1111112;
                } else {
                    List listListOf112 = CollectionsKt.listOf((Object) null);
                    Iterable $this$filter$iv112 = AnimeStatus.getEntries();
                    destination$iv$iv2 = new ArrayList();
                    while (r0.hasNext()) {
                        status = (AnimeStatus) element$iv$iv2;
                        $this$any$iv2 = list;
                        if (!($this$any$iv2 instanceof Collection)) {
                            it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z9 = false;
                                    break;
                                }
                                if (((Anime) it2.next()).getStatus() == status) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    z9 = true;
                                    break;
                                }
                            }
                        } else {
                            it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z9 = false;
                                    break;
                                }
                                if (((Anime) it2.next()).getStatus() == status) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    z9 = true;
                                    break;
                                }
                            }
                        }
                        if (z9) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                    }
                    Object value$iv1111113 = CollectionsKt.plus(listListOf112, (List) destination$iv$iv2);
                    $composer2.updateRememberedValue(value$iv1111113);
                    obj9 = value$iv1111113;
                }
                List statusOptions6 = (List) obj9;
                if (($dirty & 14) != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                invalid$iv4 = z10;
                Object it$iv1119 = $composer2.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv1111114 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                    $composer2.updateRememberedValue(value$iv1111114);
                    obj10 = value$iv1111114;
                } else {
                    Object value$iv1111115 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                    $composer2.updateRememberedValue(value$iv1111115);
                    obj10 = value$iv1111115;
                }
                List yearOptions6 = (List) obj10;
                it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv1111116 = SnapshotStateKt.derivedStateOf(() -> {
                        return AnimeBrowser$lambda$22$0(r0);
                    });
                    $composer2.updateRememberedValue(value$iv1111116);
                    obj11 = value$iv1111116;
                } else {
                    obj11 = it$iv7;
                }
                State collapsed$delegate6 = (State) obj11;
                $this$AnimeBrowser_u24lambda_u2424 = CollectionsKt.createListBuilder();
                $this$AnimeBrowser_u24lambda_u2424.add(0);
                $this$AnimeBrowser_u24lambda_u2424.add(1);
                if (spec.getAdvancedFilters()) {
                    $this$AnimeBrowser_u24lambda_u2424.addAll(CollectionsKt.listOf(new Integer[]{2, 3, 4}));
                }
                if (AnimeBrowser$lambda$4(filters$delegate).isActive()) {
                    $this$AnimeBrowser_u24lambda_u2424.add(5);
                }
                controls = CollectionsKt.build($this$AnimeBrowser_u24lambda_u2424);
                if (AnimeBrowser$lambda$7(toolbarIndex$delegate) != NO_TOOLBAR) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                toolbarOpen = z11;
                it$iv8 = controls;
                invalid$iv5 = $composer2.changed(toolbarOpen) | $composer2.changedInstance(controls);
                Object it$iv11110 = $composer2.rememberedValue();
                if (invalid$iv5) {
                    Object value$iv1111117 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                    it$iv8 = it$iv8;
                    $composer2.updateRememberedValue(value$iv1111117);
                    obj12 = value$iv1111117;
                } else {
                    Object value$iv1111118 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                    it$iv8 = it$iv8;
                    $composer2.updateRememberedValue(value$iv1111118);
                    obj12 = value$iv1111118;
                }
                EffectsKt.LaunchedEffect(it$iv8, (Function2) obj12, $composer2, 0);
                Function1<? super KeyEvent, Boolean> function115 = function3;
                Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function116 = function2;
                BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), ColorKt.Color(4278782220L), (Shape) null, 2, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1832335686, true, (v23, v24, v25) -> {
                    return AnimeBrowser$lambda$26(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, v23, v24, v25);
                }, $composer2, 54), $composer2, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier7 = modifier;
                Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function117 = function2;
                Function1<? super KeyEvent, Boolean> function118 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return AnimeBrowser$lambda$27(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i4 = $dirty;
        i5 = User32.WS_CAPTION;
        $dirty = i4 | i5;
        if ((i & 256) != 0) {
            if (($changed & 100663296) == 0) {
                i6 = $dirty;
                if ($composer2.changedInstance(function3)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
            }
            if (($dirty & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 64) != 0) {
                    modifier = (Modifier) Modifier.Companion;
                }
                if ((i & 128) != 0) {
                    it$iv10 = $composer2.rememberedValue();
                    if (it$iv10 == Composer.Companion.getEmpty()) {
                        Object value$iv1111119 = AnimeBrowserKt::AnimeBrowser$lambda$0$0;
                        $composer2.updateRememberedValue(value$iv1111119);
                        obj14 = value$iv1111119;
                    } else {
                        obj14 = it$iv10;
                    }
                    function2 = (Function1) obj14;
                }
                if ((i & 256) != 0) {
                    it$iv9 = $composer2.rememberedValue();
                    if (it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv1216 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt$AnimeBrowser$2$1
                            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                            private static Boolean m930invokeZmokQxo(Object it3) {
                                Intrinsics.checkNotNullParameter(it3, "it");
                                return Boolean.FALSE;
                            }

                            public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                Intrinsics.checkNotNullParameter(((KeyEvent) p1).unbox-impl(), "it");
                                return Boolean.FALSE;
                            }
                        };
                        $composer2.updateRememberedValue(value$iv1216);
                        obj13 = value$iv1216;
                    } else {
                        obj13 = it$iv9;
                    }
                    function3 = (Function1) obj13;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(456149968, $dirty, NO_TOOLBAR, "com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowser (AnimeBrowser.kt:75)");
                }
                gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv1217 = new FocusRequester();
                    $composer2.updateRememberedValue(value$iv1217);
                    obj = value$iv1217;
                } else {
                    obj = it$iv;
                }
                FocusRequester searchFocus7 = (FocusRequester) obj;
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv1218 = SnapshotStateKt.mutableStateOf$default(new AnimeFilters(null, spec.getDefaultSort(), null, null, null, 29), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv1218);
                    obj2 = value$iv1218;
                } else {
                    obj2 = it$iv2;
                }
                filters$delegate = (MutableState) obj2;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv1219 = SnapshotIntStateKt.mutableIntStateOf(NO_TOOLBAR);
                    $composer2.updateRememberedValue(value$iv1219);
                    obj3 = value$iv1219;
                } else {
                    obj3 = it$iv3;
                }
                toolbarIndex$delegate = (MutableIntState) obj3;
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv2115 = SnapshotIntStateKt.mutableIntStateOf(0);
                    $composer2.updateRememberedValue(value$iv2115);
                    obj4 = value$iv2115;
                } else {
                    obj4 = it$iv4;
                }
                MutableIntState focusedIndex$delegate7 = (MutableIntState) obj4;
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv2116 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2116);
                    obj5 = value$iv2116;
                } else {
                    obj5 = it$iv5;
                }
                MutableState searchFocused$delegate7 = (MutableState) obj5;
                it$iv6 = $composer2.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv2117 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv2117);
                    obj6 = value$iv2117;
                } else {
                    obj6 = it$iv6;
                }
                MutableState picker$delegate7 = (MutableState) obj6;
                CompositionLocal this_$iv7 = RailFocusKt.getLocalFocusNavigationRail();
                Function0 leaveToRail7 = (Function0) $composer2.consume(this_$iv7);
                AnimeFilters animeFiltersAnimeBrowser$lambda$10 = AnimeBrowser$lambda$4(filters$delegate);
                if (($dirty & 14) != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                invalid$iv = z2 | $composer2.changed(animeFiltersAnimeBrowser$lambda$10);
                Object it$iv11111 = $composer2.rememberedValue();
                if (invalid$iv) {
                    AnimeListLogic animeListLogic12 = AnimeListLogic.INSTANCE;
                    Object value$iv2118 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                    $composer2.updateRememberedValue(value$iv2118);
                    obj7 = value$iv2118;
                } else {
                    AnimeListLogic animeListLogic13 = AnimeListLogic.INSTANCE;
                    Object value$iv2119 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                    $composer2.updateRememberedValue(value$iv2119);
                    obj7 = value$iv2119;
                }
                List results7 = (List) obj7;
                if (($dirty & 14) != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv2 = z3;
                Object it$iv11112 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    List listListOf113 = CollectionsKt.listOf((Object) null);
                    Iterable $this$filter$iv113 = AnimeType.getEntries();
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        type = (AnimeType) element$iv$iv;
                        $this$any$iv = list;
                        if (!($this$any$iv instanceof Collection)) {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (((Anime) it.next()).getType() == type) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z5 = true;
                                    break;
                                }
                            }
                        } else {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (((Anime) it.next()).getType() == type) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z5 = true;
                                    break;
                                }
                            }
                        }
                        if (z5) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Object value$iv11111110 = CollectionsKt.plus(listListOf113, (List) destination$iv$iv);
                    $composer2.updateRememberedValue(value$iv11111110);
                    obj8 = value$iv11111110;
                } else {
                    List listListOf114 = CollectionsKt.listOf((Object) null);
                    Iterable $this$filter$iv114 = AnimeType.getEntries();
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        type = (AnimeType) element$iv$iv;
                        $this$any$iv = list;
                        if (!($this$any$iv instanceof Collection)) {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (((Anime) it.next()).getType() == type) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z5 = true;
                                    break;
                                }
                            }
                        } else {
                            it = $this$any$iv.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z5 = false;
                                    break;
                                }
                                if (((Anime) it.next()).getType() == type) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    z5 = true;
                                    break;
                                }
                            }
                        }
                        if (z5) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Object value$iv11111111 = CollectionsKt.plus(listListOf114, (List) destination$iv$iv);
                    $composer2.updateRememberedValue(value$iv11111111);
                    obj8 = value$iv11111111;
                }
                List typeOptions7 = (List) obj8;
                if (($dirty & 14) != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                invalid$iv3 = z7;
                Object it$iv11113 = $composer2.rememberedValue();
                if (invalid$iv3) {
                    List listListOf115 = CollectionsKt.listOf((Object) null);
                    Iterable $this$filter$iv115 = AnimeStatus.getEntries();
                    destination$iv$iv2 = new ArrayList();
                    while (r0.hasNext()) {
                        status = (AnimeStatus) element$iv$iv2;
                        $this$any$iv2 = list;
                        if (!($this$any$iv2 instanceof Collection)) {
                            it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z9 = false;
                                    break;
                                }
                                if (((Anime) it2.next()).getStatus() == status) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    z9 = true;
                                    break;
                                }
                            }
                        } else {
                            it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z9 = false;
                                    break;
                                }
                                if (((Anime) it2.next()).getStatus() == status) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    z9 = true;
                                    break;
                                }
                            }
                        }
                        if (z9) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                    }
                    Object value$iv11111112 = CollectionsKt.plus(listListOf115, (List) destination$iv$iv2);
                    $composer2.updateRememberedValue(value$iv11111112);
                    obj9 = value$iv11111112;
                } else {
                    List listListOf116 = CollectionsKt.listOf((Object) null);
                    Iterable $this$filter$iv116 = AnimeStatus.getEntries();
                    destination$iv$iv2 = new ArrayList();
                    while (r0.hasNext()) {
                        status = (AnimeStatus) element$iv$iv2;
                        $this$any$iv2 = list;
                        if (!($this$any$iv2 instanceof Collection)) {
                            it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z9 = false;
                                    break;
                                }
                                if (((Anime) it2.next()).getStatus() == status) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    z9 = true;
                                    break;
                                }
                            }
                        } else {
                            it2 = $this$any$iv2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z9 = false;
                                    break;
                                }
                                if (((Anime) it2.next()).getStatus() == status) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (z8) {
                                    z9 = true;
                                    break;
                                }
                            }
                        }
                        if (z9) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                    }
                    Object value$iv11111113 = CollectionsKt.plus(listListOf116, (List) destination$iv$iv2);
                    $composer2.updateRememberedValue(value$iv11111113);
                    obj9 = value$iv11111113;
                }
                List statusOptions7 = (List) obj9;
                if (($dirty & 14) != 4) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                invalid$iv4 = z10;
                Object it$iv11114 = $composer2.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv11111114 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                    $composer2.updateRememberedValue(value$iv11111114);
                    obj10 = value$iv11111114;
                } else {
                    Object value$iv11111115 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                    $composer2.updateRememberedValue(value$iv11111115);
                    obj10 = value$iv11111115;
                }
                List yearOptions7 = (List) obj10;
                it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv11111116 = SnapshotStateKt.derivedStateOf(() -> {
                        return AnimeBrowser$lambda$22$0(r0);
                    });
                    $composer2.updateRememberedValue(value$iv11111116);
                    obj11 = value$iv11111116;
                } else {
                    obj11 = it$iv7;
                }
                State collapsed$delegate7 = (State) obj11;
                $this$AnimeBrowser_u24lambda_u2424 = CollectionsKt.createListBuilder();
                $this$AnimeBrowser_u24lambda_u2424.add(0);
                $this$AnimeBrowser_u24lambda_u2424.add(1);
                if (spec.getAdvancedFilters()) {
                    $this$AnimeBrowser_u24lambda_u2424.addAll(CollectionsKt.listOf(new Integer[]{2, 3, 4}));
                }
                if (AnimeBrowser$lambda$4(filters$delegate).isActive()) {
                    $this$AnimeBrowser_u24lambda_u2424.add(5);
                }
                controls = CollectionsKt.build($this$AnimeBrowser_u24lambda_u2424);
                if (AnimeBrowser$lambda$7(toolbarIndex$delegate) != NO_TOOLBAR) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                toolbarOpen = z11;
                it$iv8 = controls;
                invalid$iv5 = $composer2.changed(toolbarOpen) | $composer2.changedInstance(controls);
                Object it$iv11115 = $composer2.rememberedValue();
                if (invalid$iv5) {
                    Object value$iv11111117 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                    it$iv8 = it$iv8;
                    $composer2.updateRememberedValue(value$iv11111117);
                    obj12 = value$iv11111117;
                } else {
                    Object value$iv11111118 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                    it$iv8 = it$iv8;
                    $composer2.updateRememberedValue(value$iv11111118);
                    obj12 = value$iv11111118;
                }
                EffectsKt.LaunchedEffect(it$iv8, (Function2) obj12, $composer2, 0);
                Function1<? super KeyEvent, Boolean> function119 = function3;
                Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function1110 = function2;
                BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), ColorKt.Color(4278782220L), (Shape) null, 2, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1832335686, true, (v23, v24, v25) -> {
                    return AnimeBrowser$lambda$26(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, v23, v24, v25);
                }, $composer2, 54), $composer2, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                Modifier modifier8 = modifier;
                Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function1111 = function2;
                Function1<? super KeyEvent, Boolean> function1112 = function3;
                scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                    return AnimeBrowser$lambda$27(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
                });
            }
        }
        i6 = $dirty;
        i7 = 100663296;
        $dirty = i6 | i7;
        if (($dirty & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 64) != 0) {
                modifier = (Modifier) Modifier.Companion;
            }
            if ((i & 128) != 0) {
                it$iv10 = $composer2.rememberedValue();
                if (it$iv10 == Composer.Companion.getEmpty()) {
                    Object value$iv11111119 = AnimeBrowserKt::AnimeBrowser$lambda$0$0;
                    $composer2.updateRememberedValue(value$iv11111119);
                    obj14 = value$iv11111119;
                } else {
                    obj14 = it$iv10;
                }
                function2 = (Function1) obj14;
            }
            if ((i & 256) != 0) {
                it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.Companion.getEmpty()) {
                    Object value$iv12110 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt$AnimeBrowser$2$1
                        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                        private static Boolean m930invokeZmokQxo(Object it3) {
                            Intrinsics.checkNotNullParameter(it3, "it");
                            return Boolean.FALSE;
                        }

                        public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            Intrinsics.checkNotNullParameter(((KeyEvent) p1).unbox-impl(), "it");
                            return Boolean.FALSE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv12110);
                    obj13 = value$iv12110;
                } else {
                    obj13 = it$iv9;
                }
                function3 = (Function1) obj13;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(456149968, $dirty, NO_TOOLBAR, "com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowser (AnimeBrowser.kt:75)");
            }
            gridState = LazyGridStateKt.rememberLazyGridState(0, 0, $composer2, 0, 3);
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv12111 = new FocusRequester();
                $composer2.updateRememberedValue(value$iv12111);
                obj = value$iv12111;
            } else {
                obj = it$iv;
            }
            FocusRequester searchFocus8 = (FocusRequester) obj;
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv12112 = SnapshotStateKt.mutableStateOf$default(new AnimeFilters(null, spec.getDefaultSort(), null, null, null, 29), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv12112);
                obj2 = value$iv12112;
            } else {
                obj2 = it$iv2;
            }
            filters$delegate = (MutableState) obj2;
            it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv12113 = SnapshotIntStateKt.mutableIntStateOf(NO_TOOLBAR);
                $composer2.updateRememberedValue(value$iv12113);
                obj3 = value$iv12113;
            } else {
                obj3 = it$iv3;
            }
            toolbarIndex$delegate = (MutableIntState) obj3;
            it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv21110 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv21110);
                obj4 = value$iv21110;
            } else {
                obj4 = it$iv4;
            }
            MutableIntState focusedIndex$delegate8 = (MutableIntState) obj4;
            it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv21111 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv21111);
                obj5 = value$iv21111;
            } else {
                obj5 = it$iv5;
            }
            MutableState searchFocused$delegate8 = (MutableState) obj5;
            it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv21112 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv21112);
                obj6 = value$iv21112;
            } else {
                obj6 = it$iv6;
            }
            MutableState picker$delegate8 = (MutableState) obj6;
            CompositionLocal this_$iv8 = RailFocusKt.getLocalFocusNavigationRail();
            Function0 leaveToRail8 = (Function0) $composer2.consume(this_$iv8);
            AnimeFilters animeFiltersAnimeBrowser$lambda$11 = AnimeBrowser$lambda$4(filters$delegate);
            if (($dirty & 14) != 4) {
                z2 = true;
            } else {
                z2 = true;
            }
            invalid$iv = z2 | $composer2.changed(animeFiltersAnimeBrowser$lambda$11);
            Object it$iv11116 = $composer2.rememberedValue();
            if (invalid$iv) {
                AnimeListLogic animeListLogic14 = AnimeListLogic.INSTANCE;
                Object value$iv21113 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                $composer2.updateRememberedValue(value$iv21113);
                obj7 = value$iv21113;
            } else {
                AnimeListLogic animeListLogic15 = AnimeListLogic.INSTANCE;
                Object value$iv21114 = AnimeListLogic.apply(list, AnimeBrowser$lambda$4(filters$delegate));
                $composer2.updateRememberedValue(value$iv21114);
                obj7 = value$iv21114;
            }
            List results8 = (List) obj7;
            if (($dirty & 14) != 4) {
                z3 = true;
            } else {
                z3 = true;
            }
            invalid$iv2 = z3;
            Object it$iv11117 = $composer2.rememberedValue();
            if (invalid$iv2) {
                List listListOf117 = CollectionsKt.listOf((Object) null);
                Iterable $this$filter$iv117 = AnimeType.getEntries();
                destination$iv$iv = new ArrayList();
                while (r0.hasNext()) {
                    type = (AnimeType) element$iv$iv;
                    $this$any$iv = list;
                    if (!($this$any$iv instanceof Collection)) {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z5 = false;
                                break;
                            }
                            if (((Anime) it.next()).getType() == type) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                z5 = true;
                                break;
                            }
                        }
                    } else {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z5 = false;
                                break;
                            }
                            if (((Anime) it.next()).getType() == type) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                z5 = true;
                                break;
                            }
                        }
                    }
                    if (z5) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Object value$iv111111110 = CollectionsKt.plus(listListOf117, (List) destination$iv$iv);
                $composer2.updateRememberedValue(value$iv111111110);
                obj8 = value$iv111111110;
            } else {
                List listListOf118 = CollectionsKt.listOf((Object) null);
                Iterable $this$filter$iv118 = AnimeType.getEntries();
                destination$iv$iv = new ArrayList();
                while (r0.hasNext()) {
                    type = (AnimeType) element$iv$iv;
                    $this$any$iv = list;
                    if (!($this$any$iv instanceof Collection)) {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z5 = false;
                                break;
                            }
                            if (((Anime) it.next()).getType() == type) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                z5 = true;
                                break;
                            }
                        }
                    } else {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z5 = false;
                                break;
                            }
                            if (((Anime) it.next()).getType() == type) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                z5 = true;
                                break;
                            }
                        }
                    }
                    if (z5) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Object value$iv111111111 = CollectionsKt.plus(listListOf118, (List) destination$iv$iv);
                $composer2.updateRememberedValue(value$iv111111111);
                obj8 = value$iv111111111;
            }
            List typeOptions8 = (List) obj8;
            if (($dirty & 14) != 4) {
                z7 = true;
            } else {
                z7 = true;
            }
            invalid$iv3 = z7;
            Object it$iv11118 = $composer2.rememberedValue();
            if (invalid$iv3) {
                List listListOf119 = CollectionsKt.listOf((Object) null);
                Iterable $this$filter$iv119 = AnimeStatus.getEntries();
                destination$iv$iv2 = new ArrayList();
                while (r0.hasNext()) {
                    status = (AnimeStatus) element$iv$iv2;
                    $this$any$iv2 = list;
                    if (!($this$any$iv2 instanceof Collection)) {
                        it2 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z9 = false;
                                break;
                            }
                            if (((Anime) it2.next()).getStatus() == status) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (z8) {
                                z9 = true;
                                break;
                            }
                        }
                    } else {
                        it2 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z9 = false;
                                break;
                            }
                            if (((Anime) it2.next()).getStatus() == status) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (z8) {
                                z9 = true;
                                break;
                            }
                        }
                    }
                    if (z9) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                }
                Object value$iv111111112 = CollectionsKt.plus(listListOf119, (List) destination$iv$iv2);
                $composer2.updateRememberedValue(value$iv111111112);
                obj9 = value$iv111111112;
            } else {
                List listListOf1110 = CollectionsKt.listOf((Object) null);
                Iterable $this$filter$iv1110 = AnimeStatus.getEntries();
                destination$iv$iv2 = new ArrayList();
                while (r0.hasNext()) {
                    status = (AnimeStatus) element$iv$iv2;
                    $this$any$iv2 = list;
                    if (!($this$any$iv2 instanceof Collection)) {
                        it2 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z9 = false;
                                break;
                            }
                            if (((Anime) it2.next()).getStatus() == status) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (z8) {
                                z9 = true;
                                break;
                            }
                        }
                    } else {
                        it2 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z9 = false;
                                break;
                            }
                            if (((Anime) it2.next()).getStatus() == status) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (z8) {
                                z9 = true;
                                break;
                            }
                        }
                    }
                    if (z9) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                }
                Object value$iv111111113 = CollectionsKt.plus(listListOf1110, (List) destination$iv$iv2);
                $composer2.updateRememberedValue(value$iv111111113);
                obj9 = value$iv111111113;
            }
            List statusOptions8 = (List) obj9;
            if (($dirty & 14) != 4) {
                z10 = true;
            } else {
                z10 = true;
            }
            invalid$iv4 = z10;
            Object it$iv11119 = $composer2.rememberedValue();
            if (invalid$iv4) {
                Object value$iv111111114 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                $composer2.updateRememberedValue(value$iv111111114);
                obj10 = value$iv111111114;
            } else {
                Object value$iv111111115 = CollectionsKt.plus(CollectionsKt.listOf((Object) null), CollectionsKt.take(AnimeListLogic.INSTANCE.years(list), MAX_YEARS));
                $composer2.updateRememberedValue(value$iv111111115);
                obj10 = value$iv111111115;
            }
            List yearOptions8 = (List) obj10;
            it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv111111116 = SnapshotStateKt.derivedStateOf(() -> {
                    return AnimeBrowser$lambda$22$0(r0);
                });
                $composer2.updateRememberedValue(value$iv111111116);
                obj11 = value$iv111111116;
            } else {
                obj11 = it$iv7;
            }
            State collapsed$delegate8 = (State) obj11;
            $this$AnimeBrowser_u24lambda_u2424 = CollectionsKt.createListBuilder();
            $this$AnimeBrowser_u24lambda_u2424.add(0);
            $this$AnimeBrowser_u24lambda_u2424.add(1);
            if (spec.getAdvancedFilters()) {
                $this$AnimeBrowser_u24lambda_u2424.addAll(CollectionsKt.listOf(new Integer[]{2, 3, 4}));
            }
            if (AnimeBrowser$lambda$4(filters$delegate).isActive()) {
                $this$AnimeBrowser_u24lambda_u2424.add(5);
            }
            controls = CollectionsKt.build($this$AnimeBrowser_u24lambda_u2424);
            if (AnimeBrowser$lambda$7(toolbarIndex$delegate) != NO_TOOLBAR) {
                z11 = true;
            } else {
                z11 = false;
            }
            toolbarOpen = z11;
            it$iv8 = controls;
            invalid$iv5 = $composer2.changed(toolbarOpen) | $composer2.changedInstance(controls);
            Object it$iv111110 = $composer2.rememberedValue();
            if (invalid$iv5) {
                Object value$iv111111117 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                it$iv8 = it$iv8;
                $composer2.updateRememberedValue(value$iv111111117);
                obj12 = value$iv111111117;
            } else {
                Object value$iv111111118 = (Function2) new AnimeBrowserKt$AnimeBrowser$3$1(toolbarOpen, controls, toolbarIndex$delegate, null);
                it$iv8 = it$iv8;
                $composer2.updateRememberedValue(value$iv111111118);
                obj12 = value$iv111111118;
            }
            EffectsKt.LaunchedEffect(it$iv8, (Function2) obj12, $composer2, 0);
            Function1<? super KeyEvent, Boolean> function1113 = function3;
            Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function1114 = function2;
            BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, (Object) null), ColorKt.Color(4278782220L), (Shape) null, 2, (Object) null), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-1832335686, true, (v23, v24, v25) -> {
                return AnimeBrowser$lambda$26(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, v23, v24, v25);
            }, $composer2, 54), $composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            Modifier modifier9 = modifier;
            Function1<? super Anime, ? extends Function3<? super BoxScope, ? super Composer, ? super Integer, Unit>> function1115 = function2;
            Function1<? super KeyEvent, Boolean> function1116 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope((v11, v12) -> {
                return AnimeBrowser$lambda$27(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, v11, v12);
            });
        }
    }

    private static final AnimeFilters AnimeBrowser$lambda$4(MutableState<AnimeFilters> mutableState) {
        return (AnimeFilters) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AnimeBrowser$lambda$7(MutableIntState $toolbarIndex$delegate) {
        return ((IntState) $toolbarIndex$delegate).getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AnimeBrowser$lambda$10(MutableIntState $focusedIndex$delegate) {
        return ((IntState) $focusedIndex$delegate).getIntValue();
    }

    private static final void AnimeBrowser$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrowsePicker AnimeBrowser$lambda$16(MutableState<BrowsePicker> mutableState) {
        return (BrowsePicker) ((State) mutableState).getValue();
    }

    private static final boolean AnimeBrowser$lambda$23(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final boolean AnimeBrowser$lambda$22$0(LazyGridState $gridState) {
        return $gridState.getFirstVisibleItemIndex() > 0 || $gridState.getFirstVisibleItemScrollOffset() > COLLAPSE_AFTER_PX;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:91:0x05f4  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1832335686, startOffset = 4734, endOffset = 13311)
    @Composable
    private static final Unit AnimeBrowser$lambda$26(final List $results, LazyGridState $gridState, List $typeOptions, List $statusOptions, List $yearOptions, final Function1 $onExtraKey, final boolean $toolbarOpen, final List $controls, final Function0 $leaveToRail, final Function1 $onAnimeClick, final Function0 $onBack, final MutableIntState $focusedIndex$delegate, State $collapsed$delegate, BrowseSpec $spec, MutableState $searchFocused$delegate, final MutableState $picker$delegate, final MutableState $filters$delegate, final MutableIntState $toolbarIndex$delegate, final FocusRequester $searchFocus, Function4 $header, boolean $loading, List $animes, Function1 $badge, BoxWithConstraintsScope $this$BoxWithConstraints, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        OptionPickerContent optionPickerContent;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Intrinsics.checkNotNullParameter($this$BoxWithConstraints, "$this$BoxWithConstraints");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$BoxWithConstraints) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1832335686, $dirty, NO_TOOLBAR, "com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowser.<anonymous> (AnimeBrowser.kt:103)");
            }
            GenreGrid genreGrid = GenreGrid.INSTANCE;
            final int columns = GenreGrid.columnsFor($this$BoxWithConstraints.getMaxWidth-D9Ej5fM() - 72.0f, 170.0f, 18.0f, 9);
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            int revealMargin = ((Density) $composer.consume(this_$iv)).roundToPx-0680j_4(Dp.constructor-impl(28.0f));
            Integer numValueOf = Integer.valueOf($results.size());
            boolean invalid$iv = $composer.changedInstance($results);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (Function2) new AnimeBrowserKt$AnimeBrowser$4$1$1($results, $focusedIndex$delegate, null);
                numValueOf = numValueOf;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            EffectsKt.LaunchedEffect(numValueOf, (Function2) obj, $composer, 0);
            Integer numValueOf2 = Integer.valueOf(AnimeBrowser$lambda$10($focusedIndex$delegate));
            Integer numValueOf3 = Integer.valueOf(columns);
            Integer numValueOf4 = Integer.valueOf($results.size());
            Boolean boolValueOf = Boolean.valueOf(AnimeBrowser$lambda$23($collapsed$delegate));
            boolean invalid$iv2 = $composer.changed($gridState) | $composer.changed(columns) | $composer.changed(revealMargin);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new AnimeBrowserKt$AnimeBrowser$4$2$1($gridState, columns, revealMargin, $focusedIndex$delegate, null);
                numValueOf2 = numValueOf2;
                numValueOf3 = numValueOf3;
                numValueOf4 = numValueOf4;
                boolValueOf = boolValueOf;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            EffectsKt.LaunchedEffect(numValueOf2, numValueOf3, numValueOf4, boolValueOf, (Function2) obj2, $composer, 0);
            Iterable $this$filterTo$iv$iv = AnimeSort.getEntries();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                if (((AnimeSort) element$iv$iv) != AnimeSort.ListAdded || $spec.getDefaultSort() == AnimeSort.ListAdded) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List sorts = (List) destination$iv$iv;
            final BrowseChoices choices = new BrowseChoices(sorts, $typeOptions, $statusOptions, $yearOptions);
            Modifier modifierKeyboardFocusGuard = KeyboardFocusGuardKt.keyboardFocusGuard(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), null, !((Boolean) ((State) $searchFocused$delegate).getValue()).booleanValue(), $composer, 6, 1);
            boolean invalid$iv3 = $composer.changedInstance(choices) | $composer.changed($onExtraKey) | $composer.changed($toolbarOpen) | $composer.changedInstance($controls) | $composer.changed($leaveToRail) | $composer.changed(columns) | $composer.changedInstance($results) | $composer.changed($onAnimeClick) | $composer.changed($onBack);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowserKt$AnimeBrowser$4$3$1
                    /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
                    private Boolean m932invokeZmokQxo(Object event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(event), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            return Boolean.FALSE;
                        }
                        if (AnimeBrowserKt.AnimeBrowser$lambda$16($picker$delegate) != null) {
                            AnimeBrowserKt.access$AnimeBrowser$lambda$26$handlePicker(choices, $picker$delegate, $filters$delegate, $focusedIndex$delegate, event);
                            return Boolean.TRUE;
                        }
                        if (((Boolean) $onExtraKey.invoke(KeyEvent.box-impl(event))).booleanValue()) {
                            return Boolean.TRUE;
                        }
                        return Boolean.valueOf($toolbarOpen ? AnimeBrowserKt.access$AnimeBrowser$lambda$26$handleToolbar($controls, $leaveToRail, $toolbarIndex$delegate, $searchFocus, $filters$delegate, $focusedIndex$delegate, choices, $picker$delegate, event) : AnimeBrowserKt.access$AnimeBrowser$lambda$26$handleGrid(columns, $leaveToRail, $results, $onAnimeClick, $onBack, $focusedIndex$delegate, $toolbarIndex$delegate, $filters$delegate, $searchFocus, event));
                    }

                    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        boolean zAccess$AnimeBrowser$lambda$26$handleToolbar;
                        Object obj11 = ((KeyEvent) p1).unbox-impl();
                        Intrinsics.checkNotNullParameter(obj11, "event");
                        if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(obj11), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                            zAccess$AnimeBrowser$lambda$26$handleToolbar = false;
                        } else if (AnimeBrowserKt.AnimeBrowser$lambda$16($picker$delegate) != null) {
                            AnimeBrowserKt.access$AnimeBrowser$lambda$26$handlePicker(choices, $picker$delegate, $filters$delegate, $focusedIndex$delegate, obj11);
                            zAccess$AnimeBrowser$lambda$26$handleToolbar = true;
                        } else if (((Boolean) $onExtraKey.invoke(KeyEvent.box-impl(obj11))).booleanValue()) {
                            zAccess$AnimeBrowser$lambda$26$handleToolbar = true;
                        } else {
                            zAccess$AnimeBrowser$lambda$26$handleToolbar = $toolbarOpen ? AnimeBrowserKt.access$AnimeBrowser$lambda$26$handleToolbar($controls, $leaveToRail, $toolbarIndex$delegate, $searchFocus, $filters$delegate, $focusedIndex$delegate, choices, $picker$delegate, obj11) : AnimeBrowserKt.access$AnimeBrowser$lambda$26$handleGrid(columns, $leaveToRail, $results, $onAnimeClick, $onBack, $focusedIndex$delegate, $toolbarIndex$delegate, $filters$delegate, $searchFocus, obj11);
                        }
                        return Boolean.valueOf(zAccess$AnimeBrowser$lambda$26$handleToolbar);
                    }
                };
                modifierKeyboardFocusGuard = modifierKeyboardFocusGuard;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            Modifier modifier$iv = KeyInputModifierKt.onKeyEvent(modifierKeyboardFocusGuard, (Function1) obj3);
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
            ColumnScope $this$AnimeBrowser_u24lambda_u2426_u245 = ColumnScopeInstance.INSTANCE;
            $header.invoke(Boolean.valueOf(AnimeBrowser$lambda$23($collapsed$delegate)), Integer.valueOf($results.size()), $composer, 0);
            if ($loading) {
                $composer.startReplaceGroup(15210238);
                $composer.endReplaceGroup();
            } else if (!$animes.isEmpty()) {
                $composer.startReplaceGroup(14042189);
                AnimeFilters animeFiltersAnimeBrowser$lambda$4 = AnimeBrowser$lambda$4($filters$delegate);
                int iAnimeBrowser$lambda$7 = $toolbarOpen ? AnimeBrowser$lambda$7($toolbarIndex$delegate) : NO_TOOLBAR;
                AnimeListLogic animeListLogic = AnimeListLogic.INSTANCE;
                String strTypeLabel = AnimeListLogic.typeLabel(AnimeBrowser$lambda$4($filters$delegate).getType());
                AnimeListLogic animeListLogic2 = AnimeListLogic.INSTANCE;
                String strStatusLabel = AnimeListLogic.statusLabel(AnimeBrowser$lambda$4($filters$delegate).getStatus());
                String year = AnimeBrowser$lambda$4($filters$delegate).getYear();
                if (year == null) {
                    year = "Todos";
                }
                String str = year;
                boolean advancedFilters = $spec.getAdvancedFilters();
                AnimeFilters animeFilters = animeFiltersAnimeBrowser$lambda$4;
                int i = iAnimeBrowser$lambda$7;
                FocusRequester focusRequester = $searchFocus;
                String str2 = strTypeLabel;
                String str3 = strStatusLabel;
                String str4 = str;
                Object it$iv4 = $composer.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = (v2) -> {
                        return AnimeBrowser$lambda$26$5$0$0(r0, r1, v2);
                    };
                    animeFilters = animeFilters;
                    i = i;
                    focusRequester = focusRequester;
                    str2 = str2;
                    str3 = str3;
                    str4 = str4;
                    $composer.updateRememberedValue(value$iv4);
                    obj7 = value$iv4;
                } else {
                    obj7 = it$iv4;
                }
                Function1 function1 = (Function1) obj7;
                Object it$iv5 = $composer.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    AnimeFilters animeFilters2 = animeFilters;
                    Object value$iv5 = (v2) -> {
                        return AnimeBrowser$lambda$26$5$1$0(r0, r1, v2);
                    };
                    animeFilters = animeFilters2;
                    i = i;
                    focusRequester = focusRequester;
                    str2 = str2;
                    str3 = str3;
                    str4 = str4;
                    function1 = function1;
                    $composer.updateRememberedValue(value$iv5);
                    obj8 = value$iv5;
                } else {
                    obj8 = it$iv5;
                }
                Function1 function2 = (Function1) obj8;
                Object it$iv6 = $composer.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    AnimeFilters animeFilters3 = animeFilters;
                    Object value$iv6 = () -> {
                        return AnimeBrowser$lambda$26$5$2$0(r0);
                    };
                    animeFilters = animeFilters3;
                    i = i;
                    focusRequester = focusRequester;
                    str2 = str2;
                    str3 = str3;
                    str4 = str4;
                    function1 = function1;
                    function2 = function2;
                    $composer.updateRememberedValue(value$iv6);
                    obj9 = value$iv6;
                } else {
                    obj9 = it$iv6;
                }
                Function0 function0 = (Function0) obj9;
                boolean invalid$iv4 = $composer.changedInstance(choices);
                Object it$iv7 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv7 == Composer.Companion.getEmpty()) {
                    AnimeFilters animeFilters4 = animeFilters;
                    Object value$iv7 = (v6) -> {
                        return AnimeBrowser$lambda$26$5$3$0(r0, r1, r2, r3, r4, r5, v6);
                    };
                    animeFilters = animeFilters4;
                    i = i;
                    focusRequester = focusRequester;
                    str2 = str2;
                    str3 = str3;
                    str4 = str4;
                    function1 = function1;
                    function2 = function2;
                    function0 = function0;
                    $composer.updateRememberedValue(value$iv7);
                    obj10 = value$iv7;
                } else {
                    obj10 = it$iv7;
                }
                int i2 = AnimeFilters.$stable;
                ResultsToolbarKt.ResultsToolbar(animeFilters, i, focusRequester, str2, str3, str4, function1, function2, function0, (Function1) obj10, advancedFilters, $composer, 114819456, 0, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(15210238);
                $composer.endReplaceGroup();
            }
            Modifier modifier$iv2 = ColumnScope.weight$default($this$AnimeBrowser_u24lambda_u2426_u245, Modifier.Companion, 1.0f, false, 2, (Object) null);
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
            BoxScope $this$AnimeBrowser_u24lambda_u2426_u245_u244 = BoxScopeInstance.INSTANCE;
            if ($loading) {
                $composer.startReplaceGroup(1841938313);
                ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8($this$AnimeBrowser_u24lambda_u2426_u245_u244.align(Modifier.Companion, Alignment.Companion.getCenter()), Color.Companion.getWhite-0d7_KjU(), 0.0f, 0L, 0, 0.0f, $composer, 48, 60);
                $composer.endReplaceGroup();
            } else if ($animes.isEmpty()) {
                $composer.startReplaceGroup(197968884);
                EmptyMessage($spec.getEmptyText(), StateMascotPose.EmptyBox, $composer, 48);
                $composer.endReplaceGroup();
            } else if ($results.isEmpty()) {
                $composer.startReplaceGroup(197971956);
                EmptyMessage($spec.getNoMatchText(), StateMascotPose.Search, $composer, 48);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1842280801);
                GridCells fixed = new GridCells.Fixed(columns);
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(18.0f));
                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(18.0f));
                PaddingValues paddingValues = PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(36.0f), Dp.constructor-impl(20.0f));
                GridCells gridCells = fixed;
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                LazyGridState lazyGridState = $gridState;
                PaddingValues paddingValues2 = paddingValues;
                boolean z = false;
                Arrangement.Vertical vertical2 = vertical;
                Arrangement.Horizontal horizontal2 = horizontal;
                FlingBehavior flingBehavior = null;
                boolean z2 = false;
                OverscrollEffect overscrollEffect = null;
                LazyLayoutCacheWindow lazyLayoutCacheWindow = null;
                boolean invalid$iv5 = $composer.changedInstance($results) | $composer.changed($toolbarOpen) | $composer.changed($onAnimeClick) | $composer.changed($badge);
                Object it$iv8 = $composer.rememberedValue();
                if (invalid$iv5 || it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv8 = (v6) -> {
                        return AnimeBrowser$lambda$26$5$4$0$0(r0, r1, r2, r3, r4, r5, v6);
                    };
                    gridCells = gridCells;
                    modifierFillMaxSize$default = modifierFillMaxSize$default;
                    lazyGridState = lazyGridState;
                    paddingValues2 = paddingValues2;
                    z = false;
                    vertical2 = vertical2;
                    horizontal2 = horizontal2;
                    flingBehavior = null;
                    z2 = false;
                    overscrollEffect = null;
                    lazyLayoutCacheWindow = null;
                    $composer.updateRememberedValue(value$iv8);
                    obj4 = value$iv8;
                } else {
                    obj4 = it$iv8;
                }
                LazyGridDslKt.LazyVerticalGrid(gridCells, modifierFillMaxSize$default, lazyGridState, paddingValues2, z, vertical2, horizontal2, flingBehavior, z2, overscrollEffect, lazyLayoutCacheWindow, (Function1) obj4, $composer, 1772592, 0, 1936);
                $composer.endReplaceGroup();
            }
            $composer.endNode();
            $composer.endNode();
            BrowsePicker it = AnimeBrowser$lambda$16($picker$delegate);
            if (it != null) {
                BrowsePickers browsePickers = BrowsePickers.INSTANCE;
                AnimeFilters animeFiltersAnimeBrowser$lambda$5 = AnimeBrowser$lambda$4($filters$delegate);
                Intrinsics.checkNotNullParameter(it, "picker");
                Intrinsics.checkNotNullParameter(animeFiltersAnimeBrowser$lambda$5, "filters");
                Intrinsics.checkNotNullParameter(choices, "choices");
                optionPickerContent = new OptionPickerContent(BrowsePickers.title(it.getControl()), BrowsePickers.options(it.getControl(), choices), SetsKt.setOf(Integer.valueOf(BrowsePickers.selectedIndex(it.getControl(), animeFiltersAnimeBrowser$lambda$5, choices))), it.getCursor(), false);
            } else {
                optionPickerContent = null;
            }
            boolean invalid$iv6 = $composer.changedInstance(choices);
            Object it$iv9 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv9 == Composer.Companion.getEmpty()) {
                OptionPickerContent optionPickerContent2 = optionPickerContent;
                Object value$iv9 = (KFunction) new AnimeBrowserKt$AnimeBrowser$4$6$1(choices, $picker$delegate, $filters$delegate, $focusedIndex$delegate);
                optionPickerContent = optionPickerContent2;
                $composer.updateRememberedValue(value$iv9);
                obj5 = value$iv9;
            } else {
                obj5 = it$iv9;
            }
            Function1 function3 = (KFunction) obj5;
            Object it$iv10 = $composer.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                OptionPickerContent optionPickerContent3 = optionPickerContent;
                Object value$iv10 = () -> {
                    return AnimeBrowser$lambda$26$8$0(r0);
                };
                optionPickerContent = optionPickerContent3;
                function3 = function3;
                $composer.updateRememberedValue(value$iv10);
                obj6 = value$iv10;
            } else {
                obj6 = it$iv10;
            }
            int i3 = OptionPickerContent.$stable;
            OptionPickerModalKt.OptionPickerModal(optionPickerContent, function3, (Function0) obj6, $composer, 384);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final void AnimeBrowser$lambda$26$openPicker(BrowseChoices choices, MutableState<AnimeFilters> mutableState, MutableState<BrowsePicker> mutableState2, int control) {
        BrowsePickers browsePickers = BrowsePickers.INSTANCE;
        mutableState2.setValue(new BrowsePicker(control, BrowsePickers.selectedIndex(control, AnimeBrowser$lambda$4(mutableState), choices)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AnimeBrowser$lambda$26$applyPick(BrowseChoices choices, MutableState<BrowsePicker> mutableState, MutableState<AnimeFilters> mutableState2, MutableIntState focusedIndex$delegate, int index) {
        BrowsePicker current = AnimeBrowser$lambda$16(mutableState);
        if (current == null) {
            return;
        }
        BrowsePickers browsePickers = BrowsePickers.INSTANCE;
        mutableState2.setValue(BrowsePickers.apply(current.getControl(), index, AnimeBrowser$lambda$4(mutableState2), choices));
        focusedIndex$delegate.setIntValue(0);
        mutableState.setValue(null);
    }

    private static final void AnimeBrowser$lambda$26$handlePicker(BrowseChoices choices, MutableState<BrowsePicker> mutableState, MutableState<AnimeFilters> mutableState2, MutableIntState focusedIndex$delegate, Object event) {
        BrowsePicker current = AnimeBrowser$lambda$16(mutableState);
        if (current == null) {
            return;
        }
        BrowsePickers browsePickers = BrowsePickers.INSTANCE;
        int size = BrowsePickers.options(current.getControl(), choices).size();
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (!Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
            if (!Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
                if (!Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
                    if (!Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
                        if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getSpacebar-EK5gGoQ())) {
                            AnimeBrowser$lambda$26$applyPick(choices, mutableState, mutableState2, focusedIndex$delegate, current.getCursor());
                            return;
                        } else {
                            if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                                return;
                            }
                            mutableState.setValue(null);
                            return;
                        }
                    }
                    mutableState.setValue(BrowsePicker.copy$default$29e4c024(current, 0, size - 1, 1));
                    return;
                }
                mutableState.setValue(BrowsePicker.copy$default$29e4c024(current, 0, 0, 1));
                return;
            }
            mutableState.setValue(BrowsePicker.copy$default$29e4c024(current, 0, RangesKt.coerceAtMost(current.getCursor() + 1, size - 1), 1));
            return;
        }
        mutableState.setValue(BrowsePicker.copy$default$29e4c024(current, 0, RangesKt.coerceAtLeast(current.getCursor() - 1, 0), 1));
    }

    private static final void AnimeBrowser$lambda$26$clearFilters(MutableState<AnimeFilters> mutableState, MutableIntState toolbarIndex$delegate) {
        mutableState.setValue(new AnimeFilters(null, AnimeBrowser$lambda$4(mutableState).getSort(), null, null, null, 29));
        toolbarIndex$delegate.setIntValue(NO_TOOLBAR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AnimeBrowser$lambda$26$startSearch(FocusRequester searchFocus, MutableState<AnimeFilters> mutableState, MutableIntState focusedIndex$delegate, MutableIntState toolbarIndex$delegate, String initial) {
        if (initial.length() > 0) {
            mutableState.setValue(AnimeFilters.copy$default$64533c1a(AnimeBrowser$lambda$4(mutableState), AnimeBrowser$lambda$4(mutableState).getQuery() + initial, null, null, null, null, 30));
        }
        focusedIndex$delegate.setIntValue(0);
        toolbarIndex$delegate.setIntValue(0);
        FocusRequester.requestFocus-3ESFkO8$default(searchFocus, 0, 1, (Object) null);
    }

    private static final boolean AnimeBrowser$lambda$26$handleToolbar(List<Integer> list, Function0<Unit> function0, MutableIntState toolbarIndex$delegate, FocusRequester searchFocus, MutableState<AnimeFilters> mutableState, MutableIntState focusedIndex$delegate, BrowseChoices choices, MutableState<BrowsePicker> mutableState2, Object event) {
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            int position = list.indexOf(Integer.valueOf(AnimeBrowser$lambda$7(toolbarIndex$delegate)));
            if (position <= 0) {
                function0.invoke();
                return true;
            }
            toolbarIndex$delegate.setIntValue(list.get(position - 1).intValue());
            return true;
        }
        if (!Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            if (!Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                if (!Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
                    if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                        switch (AnimeBrowser$lambda$7(toolbarIndex$delegate)) {
                            case 0:
                                AnimeBrowser$lambda$26$startSearch(searchFocus, mutableState, focusedIndex$delegate, toolbarIndex$delegate, "");
                                return true;
                            case 5:
                                AnimeBrowser$lambda$26$clearFilters(mutableState, toolbarIndex$delegate);
                                return true;
                            default:
                                AnimeBrowser$lambda$26$openPicker(choices, mutableState, mutableState2, AnimeBrowser$lambda$7(toolbarIndex$delegate));
                                return true;
                        }
                    }
                    Character chM943typedCharacterZmokQxo = TypeToSearchKt.m943typedCharacterZmokQxo(event);
                    if (chM943typedCharacterZmokQxo == null) {
                        return false;
                    }
                    char typed = chM943typedCharacterZmokQxo.charValue();
                    AnimeBrowser$lambda$26$startSearch(searchFocus, mutableState, focusedIndex$delegate, toolbarIndex$delegate, String.valueOf(typed));
                    return true;
                }
                return true;
            }
            toolbarIndex$delegate.setIntValue(NO_TOOLBAR);
            return true;
        }
        toolbarIndex$delegate.setIntValue(list.get(RangesKt.coerceAtMost(list.indexOf(Integer.valueOf(AnimeBrowser$lambda$7(toolbarIndex$delegate))) + 1, CollectionsKt.getLastIndex(list))).intValue());
        return true;
    }

    private static final boolean AnimeBrowser$lambda$26$handleGrid(int columns, Function0<Unit> function0, List<Anime> list, Function1<? super Anime, Unit> function1, Function0<Unit> function2, MutableIntState focusedIndex$delegate, MutableIntState toolbarIndex$delegate, MutableState<AnimeFilters> mutableState, FocusRequester searchFocus, Object event) {
        GridMove gridMove;
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            GenreGrid genreGrid = GenreGrid.INSTANCE;
            if (GenreGrid.isFirstColumn(AnimeBrowser$lambda$10(focusedIndex$delegate), columns)) {
                function0.invoke();
                return true;
            }
            gridMove = GridMove.Left;
        } else if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            gridMove = GridMove.Right;
        } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
            gridMove = GridMove.Down;
        } else if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
            if (AnimeBrowser$lambda$10(focusedIndex$delegate) < columns) {
                toolbarIndex$delegate.setIntValue(0);
            }
            gridMove = GridMove.Up;
        } else if (Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
            gridMove = GridMove.Home;
        } else {
            if (!Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
                if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                    Anime anime = (Anime) CollectionsKt.getOrNull(list, AnimeBrowser$lambda$10(focusedIndex$delegate));
                    if (anime != null) {
                        function1.invoke(anime);
                        return true;
                    }
                    return true;
                }
                if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                    if (!(AnimeBrowser$lambda$4(mutableState).getQuery().length() > 0)) {
                        function2.invoke();
                        return true;
                    }
                    mutableState.setValue(AnimeFilters.copy$default$64533c1a(AnimeBrowser$lambda$4(mutableState), "", null, null, null, null, 30));
                    return true;
                }
                if (Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                    if (!(AnimeBrowser$lambda$4(mutableState).getQuery().length() > 0)) {
                        function2.invoke();
                        return true;
                    }
                    mutableState.setValue(AnimeFilters.copy$default$64533c1a(AnimeBrowser$lambda$4(mutableState), StringsKt.dropLast(AnimeBrowser$lambda$4(mutableState).getQuery(), 1), null, null, null, null, 30));
                    return true;
                }
                Character chM943typedCharacterZmokQxo = TypeToSearchKt.m943typedCharacterZmokQxo(event);
                if (chM943typedCharacterZmokQxo == null) {
                    return false;
                }
                char typed = chM943typedCharacterZmokQxo.charValue();
                AnimeBrowser$lambda$26$startSearch(searchFocus, mutableState, focusedIndex$delegate, toolbarIndex$delegate, String.valueOf(typed));
                return true;
            }
            gridMove = GridMove.End;
        }
        GridMove move = gridMove;
        GenreGrid genreGrid2 = GenreGrid.INSTANCE;
        focusedIndex$delegate.setIntValue(GenreGrid.next(AnimeBrowser$lambda$10(focusedIndex$delegate), move, columns, list.size()));
        return true;
    }

    private static final Unit AnimeBrowser$lambda$26$5$0$0(MutableState $filters$delegate, MutableIntState $focusedIndex$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $filters$delegate.setValue(AnimeFilters.copy$default$64533c1a(AnimeBrowser$lambda$4($filters$delegate), it, null, null, null, null, 30));
        $focusedIndex$delegate.setIntValue(0);
        return Unit.INSTANCE;
    }

    private static final Unit AnimeBrowser$lambda$26$5$2$0(MutableIntState $toolbarIndex$delegate) {
        $toolbarIndex$delegate.setIntValue(NO_TOOLBAR);
        return Unit.INSTANCE;
    }

    private static final Unit AnimeBrowser$lambda$26$5$3$0(MutableIntState $toolbarIndex$delegate, FocusRequester $searchFocus, BrowseChoices $choices, MutableState $filters$delegate, MutableIntState $focusedIndex$delegate, MutableState $picker$delegate, int control) {
        $toolbarIndex$delegate.setIntValue(control);
        switch (control) {
            case 0:
                AnimeBrowser$lambda$26$startSearch($searchFocus, $filters$delegate, $focusedIndex$delegate, $toolbarIndex$delegate, "");
                break;
            case 5:
                AnimeBrowser$lambda$26$clearFilters($filters$delegate, $toolbarIndex$delegate);
                break;
            default:
                AnimeBrowser$lambda$26$openPicker($choices, $filters$delegate, $picker$delegate, control);
                break;
        }
        return Unit.INSTANCE;
    }

    private static final Object AnimeBrowser$lambda$26$5$4$0$0$0(List $results, int it) {
        return Integer.valueOf(((Anime) $results.get(it)).getId());
    }

    private static final Unit AnimeBrowser$lambda$26$5$4$0$0(List $results, boolean $toolbarOpen, Function1 $onAnimeClick, Function1 $badge, MutableIntState $focusedIndex$delegate, MutableIntState $toolbarIndex$delegate, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        LazyGridScope.items$default($this$LazyVerticalGrid, $results.size(), (v1) -> {
            return AnimeBrowser$lambda$26$5$4$0$0$0(r2, v1);
        }, (Function2) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-716427113, true, (v6, v7, v8, v9) -> {
            return AnimeBrowser$lambda$26$5$4$0$0$1(r7, r8, r9, r10, r11, r12, v6, v7, v8, v9);
        }), 12, (Object) null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -716427113, startOffset = 12447, endOffset = 13044)
    @Composable
    private static final Unit AnimeBrowser$lambda$26$5$4$0$0$1(List $results, boolean $toolbarOpen, Function1 $onAnimeClick, Function1 $badge, MutableIntState $focusedIndex$delegate, MutableIntState $toolbarIndex$delegate, LazyGridItemScope $this$items, int index, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$items, "$this$items");
        int $dirty = $changed;
        if (($changed & 48) == 0) {
            $dirty |= $composer.changed(index) ? 32 : 16;
        }
        if (!$composer.shouldExecute(($dirty & 145) != 144, $dirty & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-716427113, $dirty, NO_TOOLBAR, "com.darkdeveloper.kawaiianimes.ui.browse.AnimeBrowser.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AnimeBrowser.kt:265)");
            }
            Anime anime = (Anime) $results.get(index);
            boolean z = index == AnimeBrowser$lambda$10($focusedIndex$delegate) && !$toolbarOpen;
            boolean invalid$iv = ($dirty & 112) == 32;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = () -> {
                    return AnimeBrowser$lambda$26$5$4$0$0$1$0$0(r0, r1, r2);
                };
                anime = anime;
                z = z;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            ResultCardKt.ResultCard(anime, z, (Function0) obj, $onAnimeClick, (Function3) $badge.invoke(anime), $composer, Anime.$stable, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit AnimeBrowser$lambda$26$5$4$0$0$1$0$0(int $index, MutableIntState $toolbarIndex$delegate, MutableIntState $focusedIndex$delegate) {
        $toolbarIndex$delegate.setIntValue(NO_TOOLBAR);
        $focusedIndex$delegate.setIntValue($index);
        return Unit.INSTANCE;
    }

    private static final Unit AnimeBrowser$lambda$26$8$0(MutableState $picker$delegate) {
        $picker$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 865547986, startOffset = 13335, endOffset = 13771)
    @Composable
    private static final void EmptyMessage(String text, StateMascotPose pose, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(865547986);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(pose.ordinal()) ? 32 : 16;
        }
        if (!$composer2.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(865547986, $dirty, NO_TOOLBAR, "com.darkdeveloper.kawaiianimes.ui.browse.EmptyMessage (AnimeBrowser.kt:290)");
            }
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            Modifier modifier$iv2 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 54);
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
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            StateMascotKt.m928StateMascot6a0pyJM(pose, null, Dp.constructor-impl(136.0f), $composer2, 384 | (14 & ($dirty >> 3)), 2);
            TextKt.Text-Nvy7gAk(text, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & $dirty), 0, 262122);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v3, v4) -> {
                return EmptyMessage$lambda$1(r1, r2, r3, v3, v4);
            });
        }
    }

    private static final Unit AnimeBrowser$lambda$26$5$1$0(MutableState $searchFocused$delegate, MutableIntState $toolbarIndex$delegate, boolean it) {
        $searchFocused$delegate.setValue(Boolean.valueOf(it));
        if (it) {
            $toolbarIndex$delegate.setIntValue(0);
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$AnimeBrowser$lambda$26$handlePicker(BrowseChoices choices, MutableState picker$delegate, MutableState filters$delegate, MutableIntState focusedIndex$delegate, Object event) {
        BrowsePicker browsePickerAnimeBrowser$lambda$16 = AnimeBrowser$lambda$16(picker$delegate);
        if (browsePickerAnimeBrowser$lambda$16 == null) {
            return;
        }
        BrowsePickers browsePickers = BrowsePickers.INSTANCE;
        int size = BrowsePickers.options(browsePickerAnimeBrowser$lambda$16.getControl(), choices).size();
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
            picker$delegate.setValue(BrowsePicker.copy$default$29e4c024(browsePickerAnimeBrowser$lambda$16, 0, RangesKt.coerceAtLeast(browsePickerAnimeBrowser$lambda$16.getCursor() - 1, 0), 1));
            return;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
            picker$delegate.setValue(BrowsePicker.copy$default$29e4c024(browsePickerAnimeBrowser$lambda$16, 0, RangesKt.coerceAtMost(browsePickerAnimeBrowser$lambda$16.getCursor() + 1, size - 1), 1));
            return;
        }
        if (Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
            picker$delegate.setValue(BrowsePicker.copy$default$29e4c024(browsePickerAnimeBrowser$lambda$16, 0, 0, 1));
            return;
        }
        if (Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
            picker$delegate.setValue(BrowsePicker.copy$default$29e4c024(browsePickerAnimeBrowser$lambda$16, 0, size - 1, 1));
            return;
        }
        if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getSpacebar-EK5gGoQ())) {
            AnimeBrowser$lambda$26$applyPick(choices, picker$delegate, filters$delegate, focusedIndex$delegate, browsePickerAnimeBrowser$lambda$16.getCursor());
        } else {
            if (!Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ()) && !Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                return;
            }
            picker$delegate.setValue(null);
        }
    }

    public static final /* synthetic */ boolean access$AnimeBrowser$lambda$26$handleToolbar(List controls, Function0 leaveToRail, MutableIntState toolbarIndex$delegate, FocusRequester searchFocus, MutableState filters$delegate, MutableIntState focusedIndex$delegate, BrowseChoices choices, MutableState picker$delegate, Object event) {
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            int iIndexOf = controls.indexOf(Integer.valueOf(AnimeBrowser$lambda$7(toolbarIndex$delegate)));
            if (iIndexOf > 0) {
                toolbarIndex$delegate.setIntValue(((Number) controls.get(iIndexOf - 1)).intValue());
                return true;
            }
            leaveToRail.invoke();
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            toolbarIndex$delegate.setIntValue(((Number) controls.get(RangesKt.coerceAtMost(controls.indexOf(Integer.valueOf(AnimeBrowser$lambda$7(toolbarIndex$delegate))) + 1, CollectionsKt.getLastIndex(controls)))).intValue());
            return true;
        }
        if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
            toolbarIndex$delegate.setIntValue(NO_TOOLBAR);
            return true;
        }
        if (!Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
            if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                switch (AnimeBrowser$lambda$7(toolbarIndex$delegate)) {
                    case 0:
                        AnimeBrowser$lambda$26$startSearch(searchFocus, filters$delegate, focusedIndex$delegate, toolbarIndex$delegate, "");
                        return true;
                    case 5:
                        AnimeBrowser$lambda$26$clearFilters(filters$delegate, toolbarIndex$delegate);
                        return true;
                    default:
                        AnimeBrowser$lambda$26$openPicker(choices, filters$delegate, picker$delegate, AnimeBrowser$lambda$7(toolbarIndex$delegate));
                        return true;
                }
            }
            Character chM943typedCharacterZmokQxo = TypeToSearchKt.m943typedCharacterZmokQxo(event);
            if (chM943typedCharacterZmokQxo == null) {
                return false;
            }
            AnimeBrowser$lambda$26$startSearch(searchFocus, filters$delegate, focusedIndex$delegate, toolbarIndex$delegate, String.valueOf(chM943typedCharacterZmokQxo.charValue()));
            return true;
        }
        return true;
    }

    public static final /* synthetic */ boolean access$AnimeBrowser$lambda$26$handleGrid(int columns, Function0 leaveToRail, List results, Function1 $onAnimeClick, Function0 $onBack, MutableIntState focusedIndex$delegate, MutableIntState toolbarIndex$delegate, MutableState filters$delegate, FocusRequester searchFocus, Object event) {
        GridMove gridMove;
        long j = KeyEvent_desktopKt.getKey-ZmokQxo(event);
        if (Key.equals-impl0(j, Key.Companion.getDirectionLeft-EK5gGoQ())) {
            GenreGrid genreGrid = GenreGrid.INSTANCE;
            if (GenreGrid.isFirstColumn(AnimeBrowser$lambda$10(focusedIndex$delegate), columns)) {
                leaveToRail.invoke();
                return true;
            }
            gridMove = GridMove.Left;
        } else if (Key.equals-impl0(j, Key.Companion.getDirectionRight-EK5gGoQ())) {
            gridMove = GridMove.Right;
        } else if (Key.equals-impl0(j, Key.Companion.getDirectionDown-EK5gGoQ())) {
            gridMove = GridMove.Down;
        } else if (Key.equals-impl0(j, Key.Companion.getDirectionUp-EK5gGoQ())) {
            if (AnimeBrowser$lambda$10(focusedIndex$delegate) < columns) {
                toolbarIndex$delegate.setIntValue(0);
            }
            gridMove = GridMove.Up;
        } else if (Key.equals-impl0(j, Key.Companion.getMoveHome-EK5gGoQ())) {
            gridMove = GridMove.Home;
        } else {
            if (!Key.equals-impl0(j, Key.Companion.getMoveEnd-EK5gGoQ())) {
                if (Key.equals-impl0(j, Key.Companion.getEnter-EK5gGoQ()) || Key.equals-impl0(j, Key.Companion.getNumPadEnter-EK5gGoQ())) {
                    Anime anime = (Anime) CollectionsKt.getOrNull(results, AnimeBrowser$lambda$10(focusedIndex$delegate));
                    if (anime != null) {
                        $onAnimeClick.invoke(anime);
                        return true;
                    }
                    return true;
                }
                if (Key.equals-impl0(j, Key.Companion.getEscape-EK5gGoQ())) {
                    if (AnimeBrowser$lambda$4(filters$delegate).getQuery().length() > 0) {
                        filters$delegate.setValue(AnimeFilters.copy$default$64533c1a(AnimeBrowser$lambda$4(filters$delegate), "", null, null, null, null, 30));
                        return true;
                    }
                    $onBack.invoke();
                    return true;
                }
                if (Key.equals-impl0(j, Key.Companion.getBackspace-EK5gGoQ())) {
                    if (AnimeBrowser$lambda$4(filters$delegate).getQuery().length() > 0) {
                        filters$delegate.setValue(AnimeFilters.copy$default$64533c1a(AnimeBrowser$lambda$4(filters$delegate), StringsKt.dropLast(AnimeBrowser$lambda$4(filters$delegate).getQuery(), 1), null, null, null, null, 30));
                        return true;
                    }
                    $onBack.invoke();
                    return true;
                }
                Character chM943typedCharacterZmokQxo = TypeToSearchKt.m943typedCharacterZmokQxo(event);
                if (chM943typedCharacterZmokQxo == null) {
                    return false;
                }
                AnimeBrowser$lambda$26$startSearch(searchFocus, filters$delegate, focusedIndex$delegate, toolbarIndex$delegate, String.valueOf(chM943typedCharacterZmokQxo.charValue()));
                return true;
            }
            gridMove = GridMove.End;
        }
        GenreGrid genreGrid2 = GenreGrid.INSTANCE;
        focusedIndex$delegate.setIntValue(GenreGrid.next(AnimeBrowser$lambda$10(focusedIndex$delegate), gridMove, columns, results.size()));
        return true;
    }
}
