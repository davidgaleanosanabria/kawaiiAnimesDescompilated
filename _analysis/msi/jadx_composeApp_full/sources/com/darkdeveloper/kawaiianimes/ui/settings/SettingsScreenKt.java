package com.darkdeveloper.kawaiianimes.ui.settings;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollState;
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
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPadding_skikoKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AcUnitKt;
import androidx.compose.material.icons.filled.ArrowDropDownKt;
import androidx.compose.material.icons.filled.PlayCircleKt;
import androidx.compose.material.icons.filled.StorageKt;
import androidx.compose.material.icons.filled.TuneKt;
import androidx.compose.material.icons.filled.WifiKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.SkikoMenu_skikoKt;
import androidx.compose.material3.SwitchDefaults;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.PopupProperties;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.compose.FlowExtKt;
import com.darkdeveloper.kawaiianimes.data.cache.AppCacheManagerKt;
import com.darkdeveloper.kawaiianimes.data.cache.CacheBudget;
import com.darkdeveloper.kawaiianimes.data.cache.CacheUsage;
import com.darkdeveloper.kawaiianimes.di.PlatformHttpClient_desktopKt;
import com.darkdeveloper.kawaiianimes.domain.model.AppSettings;
import com.darkdeveloper.kawaiianimes.domain.model.EpisodeAdFrequency;
import com.darkdeveloper.kawaiianimes.domain.model.ServerAccessPolicy;
import com.darkdeveloper.kawaiianimes.ui.branding.SeasonalBrandingKt;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel.C04601;
import com.darkdeveloper.kawaiianimes.ui.settings.SettingsViewModel.C04721;
import com.darkdeveloper.kawaiianimes.ui.theme.ColorKt;
import com.darkdeveloper.kawaiianimes.ui.util.KeyboardScrollKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/settings/SettingsScreenKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000d\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a?\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\b\u001aM\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\t¢\u0006\u0002\b\u0015H\u0003b\u0002\b\tb\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\u0002\u0010\u0016\u001aU\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00072\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0013H\u0003b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010\u001f\u001ag\u0010 \u001a\u00020\u0001\"\u0004\b\u0000\u0010!2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0018\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002H!0$0#2\u0006\u0010%\u001a\u0002H!2\b\b\u0002\u0010\u001d\u001a\u00020\u00072\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u0002H!\u0012\u0004\u0012\u00020\u00010\u0013H\u0003b\u0002\b\t¢\u0006\u0002\u0010'\u001aE\u0010(\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00072\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003b\u0002\b\tb\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\u0010*¨\u0006+²\u0006\f\u0010,\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010.X\u008a\u0084\u0002²\u0006\n\u0010/\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\f\u00100\u001a\u0004\u0018\u00010\u000fX\u008a\u0084\u0002²\u0006\n\u00101\u001a\u000202X\u008a\u0084\u0002²\u0006\n\u00103\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u00104\u001a\u00020\u0007X\u008a\u008e\u0002"}, d2 = {"SharedSettingsScreen", "", "onBack", "Lkotlin/Function0;", "viewModel", "Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel;", "showMobilePlayerGestures", "", "(Lkotlin/jvm/functions/Function0;Lcom/darkdeveloper/kawaiianimes/ui/settings/SettingsViewModel;ZLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SettingsSection", "title", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "SettingsSwitchItem", "subtitle", "checked", "enabled", "onCheckedChange", "(Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "SettingsDropdownItem", "T", "options", "", "Lkotlin/Pair;", "selectedValue", "onValueChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Object;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "CacheActionItem", "onClick", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "KawaiiAnimesKMP:composeApp", "clearCacheTarget", "cacheUsage", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheUsage;", "cacheBusy", "cacheMessage", "settings", "Lcom/darkdeveloper/kawaiianimes/domain/model/AppSettings;", "canUsePremiumServer", "expanded"})
@SourceDebugExtension({"SMAP\nSettingsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,512:1\n1047#2,6:513\n1047#2,6:519\n1047#2,6:525\n1047#2,6:531\n1047#2,6:690\n1047#2,6:768\n1047#2,6:808\n1047#2,6:886\n1047#2,6:944\n1047#2,6:950\n1047#2,6:960\n1047#2,6:966\n1047#2,6:972\n1047#2,6:982\n1047#2,6:992\n1047#2,6:998\n1047#2,6:1004\n1047#2,6:1010\n1047#2,6:1020\n1047#2,6:1026\n1047#2,6:1032\n1047#2,6:1038\n1047#2,6:1048\n1047#2,6:1054\n1047#2,6:1060\n1047#2,6:1101\n1047#2,6:1112\n87#3:537\n84#3,9:538\n87#3:569\n84#3,9:570\n94#3:607\n94#3:611\n87#3:613\n84#3,9:614\n94#3:687\n87#3:728\n84#3,9:729\n94#3:763\n87#3:846\n84#3,9:847\n94#3:881\n87#3:897\n84#3,9:898\n94#3:932\n81#4,6:547\n88#4,6:562\n81#4,6:579\n88#4,6:594\n96#4:606\n96#4:610\n81#4,6:623\n88#4,6:638\n81#4,6:656\n88#4,6:671\n96#4:682\n96#4:686\n81#4,6:706\n88#4,6:721\n81#4,6:738\n88#4,6:753\n96#4:762\n96#4:766\n81#4,6:785\n88#4,6:800\n81#4,6:824\n88#4,6:839\n81#4,6:856\n88#4,6:871\n96#4:880\n96#4:884\n96#4:894\n81#4,6:907\n88#4,6:922\n96#4:931\n81#4,6:1079\n88#4,6:1094\n96#4:1109\n402#5,9:553\n411#5:568\n402#5,9:585\n411#5:600\n412#5,2:604\n412#5,2:608\n402#5,9:629\n411#5:644\n402#5,9:662\n411#5:677\n412#5,2:680\n412#5,2:684\n402#5,9:712\n411#5:727\n402#5,9:744\n411#5,3:759\n412#5,2:764\n402#5,9:791\n411#5:806\n402#5,9:830\n411#5:845\n402#5,9:862\n411#5,3:877\n412#5,2:882\n412#5,2:892\n402#5,9:913\n411#5,3:928\n402#5,9:1085\n411#5:1100\n412#5,2:1107\n75#6:601\n142#7:602\n142#7:603\n142#7:612\n142#7:645\n142#7:678\n142#7:679\n142#7:688\n142#7:807\n142#7:896\n142#7:1066\n142#7:1067\n99#8:646\n96#8,9:647\n106#8:683\n99#8:696\n96#8,9:697\n106#8:767\n99#8:814\n96#8,9:815\n106#8:885\n99#8:1068\n95#8,10:1069\n106#8:1110\n1#9:689\n70#10:774\n66#10,10:775\n77#10:895\n85#11:933\n117#11,2:934\n85#11:936\n85#11:937\n85#11:938\n85#11:939\n85#11:940\n85#11:941\n117#11,2:942\n1745#12:956\n1820#12,3:957\n1745#12:978\n1820#12,3:979\n1745#12:988\n1820#12,3:989\n1745#12:1016\n1820#12,3:1017\n1745#12:1044\n1820#12,3:1045\n2199#12:1111\n2200#12:1118\n*S KotlinDebug\n*F\n+ 1 SettingsScreen.kt\ncom/darkdeveloper/kawaiianimes/ui/settings/SettingsScreenKt\n*L\n96#1:513,6\n100#1:519,6\n104#1:525,6\n105#1:531,6\n414#1:690,6\n450#1:768,6\n457#1:808,6\n481#1:886,6\n154#1:944,6\n162#1:950,6\n171#1:960,6\n179#1:966,6\n186#1:972,6\n205#1:982,6\n218#1:992,6\n238#1:998,6\n255#1:1004,6\n277#1:1010,6\n286#1:1020,6\n300#1:1026,6\n307#1:1032,6\n313#1:1038,6\n327#1:1048,6\n333#1:1054,6\n340#1:1060,6\n354#1:1101,6\n487#1:1112,6\n119#1:537\n119#1:538,9\n139#1:569\n139#1:570,9\n139#1:607\n119#1:611\n379#1:613\n379#1:614,9\n379#1:687\n417#1:728\n417#1:729,9\n417#1:763\n460#1:846\n460#1:847,9\n460#1:881\n504#1:897\n504#1:898,9\n504#1:932\n119#1:547,6\n119#1:562,6\n139#1:579,6\n139#1:594,6\n139#1:606\n119#1:610\n379#1:623,6\n379#1:638,6\n380#1:656,6\n380#1:671,6\n380#1:682\n379#1:686\n410#1:706,6\n410#1:721,6\n417#1:738,6\n417#1:753,6\n417#1:762\n410#1:766\n452#1:785,6\n452#1:800,6\n453#1:824,6\n453#1:839,6\n460#1:856,6\n460#1:871,6\n460#1:880\n453#1:884\n452#1:894\n504#1:907,6\n504#1:922,6\n504#1:931\n352#1:1079,6\n352#1:1094,6\n352#1:1109\n119#1:553,9\n119#1:568\n139#1:585,9\n139#1:600\n139#1:604,2\n119#1:608,2\n379#1:629,9\n379#1:644\n380#1:662,9\n380#1:677\n380#1:680,2\n379#1:684,2\n410#1:712,9\n410#1:727\n417#1:744,9\n417#1:759,3\n410#1:764,2\n452#1:791,9\n452#1:806\n453#1:830,9\n453#1:845\n460#1:862,9\n460#1:877,3\n453#1:882,2\n452#1:892,2\n504#1:913,9\n504#1:928,3\n352#1:1085,9\n352#1:1100\n352#1:1107,2\n290#1:601\n363#1:602\n366#1:603\n379#1:612\n382#1:645\n388#1:678\n390#1:679\n413#1:688\n456#1:807\n506#1:896\n344#1:1066\n350#1:1067\n380#1:646\n380#1:647,9\n380#1:683\n410#1:696\n410#1:697,9\n410#1:767\n453#1:814\n453#1:815,9\n453#1:885\n352#1:1068\n352#1:1069,10\n352#1:1110\n452#1:774\n452#1:775,10\n452#1:895\n96#1:933\n96#1:934,2\n97#1:936\n98#1:937\n99#1:938\n111#1:939\n112#1:940\n450#1:941\n450#1:942,2\n169#1:956\n169#1:957,3\n201#1:978\n201#1:979,3\n216#1:988\n216#1:989,3\n284#1:1016\n284#1:1017,3\n324#1:1044\n324#1:1045,3\n484#1:1111\n484#1:1118\n*E\n"})
public final class SettingsScreenKt {
    private static final Unit SettingsSection$lambda$1(String $title, ImageVector $icon, Function3 $content, int $$changed, Composer $composer, int $force) {
        SettingsSection($title, $icon, $content, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    private static final Unit SettingsSwitchItem$lambda$2(String $title, String $subtitle, boolean $checked, boolean $enabled, Function1 $onCheckedChange, int $$changed, int $$default, Composer $composer, int $force) {
        SettingsSwitchItem($title, $subtitle, $checked, $enabled, $onCheckedChange, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit SettingsDropdownItem$lambda$4(String $title, String $subtitle, List $options, Object $selectedValue, boolean $enabled, Function1 $onValueChange, int $$changed, int $$default, Composer $composer, int $force) {
        SettingsDropdownItem($title, $subtitle, $options, $selectedValue, $enabled, $onValueChange, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
        return Unit.INSTANCE;
    }

    private static final Unit CacheActionItem$lambda$1(String $title, String $subtitle, boolean $enabled, Function0 $onClick, int $$changed, Composer $composer, int $force) {
        CacheActionItem($title, $subtitle, $enabled, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0512  */
    /* JADX WARN: Code duplicated, block: B:101:0x051e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0664  */
    /* JADX WARN: Code duplicated, block: B:106:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:110:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:113:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:116:0x07da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:51:0x0152  */
    /* JADX WARN: Code duplicated, block: B:57:0x0172  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:65:0x0218  */
    /* JADX WARN: Code duplicated, block: B:72:0x0247  */
    /* JADX WARN: Code duplicated, block: B:78:0x0268  */
    /* JADX WARN: Code duplicated, block: B:83:0x0310  */
    /* JADX WARN: Code duplicated, block: B:84:0x0315  */
    /* JADX WARN: Code duplicated, block: B:87:0x031b  */
    /* JADX WARN: Code duplicated, block: B:90:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:93:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:94:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:97:0x04fe  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -731009109, startOffset = 3951, endOffset = 17370)
    @Composable
    private static void SharedSettingsScreen(Function0<Unit> function0, SettingsViewModel viewModel, boolean showMobilePlayerGestures, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Object obj;
        State state;
        SettingsViewModel settingsViewModel;
        boolean z2;
        boolean invalid$iv;
        Object obj2;
        Boolean bool;
        boolean episodes;
        Object objRememberedValue2;
        Object obj3;
        Function0 function1;
        boolean z3;
        boolean invalid$iv2;
        Object obj4;
        State settings$delegate;
        List<String> listAvailableSettingOptions;
        String it;
        String str;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        CompositionLocal this_$iv;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer $composer2 = $composer.startRestartGroup(-731009109);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 32 : 16;
        }
        if ((i & 4) == 0) {
            if (($changed & 384) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(showMobilePlayerGestures) ? 256 : 128;
            }
            if (($dirty & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 4) != 0) {
                    showMobilePlayerGestures = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-731009109, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SharedSettingsScreen (SettingsScreen.kt:94)");
                }
                objRememberedValue = $composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = objRememberedValue;
                }
                state = (MutableState) obj;
                State cacheUsage$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCacheUsage(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                State cacheBusy$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCacheBusy(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                State cacheMessage$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCacheMessage(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                settingsViewModel = viewModel;
                if (($dirty & 112) != 32 || (($dirty & 64) != 0 && $composer2.changedInstance(viewModel))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2;
                Object it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv2 = (Function2) new SettingsScreenKt$SharedSettingsScreen$1$1(viewModel, null);
                    settingsViewModel = settingsViewModel;
                    $composer2.updateRememberedValue(value$iv2);
                    obj2 = value$iv2;
                } else {
                    obj2 = it$iv;
                }
                EffectsKt.LaunchedEffect(settingsViewModel, (Function2) obj2, $composer2, SettingsViewModel.$stable | (14 & ($dirty >> 3)));
                bool = (Boolean) state.getValue();
                if (bool == null) {
                    $composer2.startReplaceGroup(-2007655783);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(-2007655782);
                    episodes = bool.booleanValue();
                    objRememberedValue2 = $composer2.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = () -> {
                            return SharedSettingsScreen$lambda$7$0$0(r0);
                        };
                        episodes = episodes;
                        $composer2.updateRememberedValue(value$iv3);
                        obj3 = value$iv3;
                    } else {
                        obj3 = objRememberedValue2;
                    }
                    function1 = (Function0) obj3;
                    boolean zChanged = $composer2.changed(episodes);
                    if (($dirty & 112) != 32 || (($dirty & 64) != 0 && $composer2.changedInstance(viewModel))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    invalid$iv2 = zChanged | z3;
                    Object it$iv2 = $composer2.rememberedValue();
                    if (!invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        boolean z4 = episodes;
                        Object value$iv4 = () -> {
                            return SharedSettingsScreen$lambda$7$1$0(r0, r1, r2);
                        };
                        episodes = z4;
                        function1 = function1;
                        $composer2.updateRememberedValue(value$iv4);
                        obj4 = value$iv4;
                    } else {
                        obj4 = it$iv2;
                    }
                    CacheClearDialogKt.CacheClearDialog(episodes, function1, (Function0) obj4, $composer2, 48);
                    Unit unit = Unit.INSTANCE;
                    $composer2.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                settings$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                State canUsePremiumServer$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCanUsePremiumServer(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
                CacheBudget.Companion companion = CacheBudget.INSTANCE;
                CacheBudget cacheBudget = CacheBudget.Companion.fromMb(SharedSettingsScreen$lambda$8(settings$delegate).getTotalCacheSizeMb());
                ServerAccessPolicy serverAccessPolicy = ServerAccessPolicy.INSTANCE;
                listAvailableSettingOptions = ServerAccessPolicy.availableSettingOptions(((Boolean) canUsePremiumServer$delegate.getValue()).booleanValue());
                it = SharedSettingsScreen$lambda$8(settings$delegate).getPreferredServer();
                if (listAvailableSettingOptions.contains(it)) {
                    str = it;
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                String selectedServer = str;
                Modifier modifier$iv = WindowInsetsPadding_skikoKt.systemBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null));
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
                ComposableSingletons$SettingsScreenKt composableSingletons$SettingsScreenKt = ComposableSingletons$SettingsScreenKt.INSTANCE;
                AppBarKt.TopAppBar-gNPyAyM(ComposableSingletons$SettingsScreenKt.f112lambda$130822051, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-998749413, true, (v1, v2) -> {
                    return SharedSettingsScreen$lambda$11$0(r4, v1, v2);
                }, $composer2, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0L, Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, $composer2, 1576320, 50), (TopAppBarScrollBehavior) null, (PaddingValues) null, $composer2, 390, 442);
                Modifier modifier$iv2 = KeyboardScrollKt.verticalScrollWithKeyboard(WindowInsetsPadding_skikoKt.navigationBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null)), false, null, false, $composer2, 0, 7);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                boolean z5 = showMobilePlayerGestures;
                SettingsSection("Reproductor", PlayCircleKt.getPlayCircle(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-2120726948, true, (v3, v4, v5) -> {
                    return SharedSettingsScreen$lambda$11$1$0(r4, r5, r6, v3, v4, v5);
                }, $composer2, 54), $composer2, 390);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 384, 3);
                SettingsSection("Preferencias", TuneKt.getTune(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-261482861, true, (v4, v5, v6) -> {
                    return SharedSettingsScreen$lambda$11$1$1(r4, r5, r6, r7, v4, v5, v6);
                }, $composer2, 54), $composer2, 390);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 384, 3);
                $composer2.startReplaceGroup(429841387);
                $composer2.endReplaceGroup();
                SettingsSection("Red", WifiKt.getWifi(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(1686247572, true, (v2, v3, v4) -> {
                    return SharedSettingsScreen$lambda$11$1$3(r4, r5, v2, v3, v4);
                }, $composer2, 54), $composer2, 390);
                this_$iv = SeasonalBrandingKt.getLocalChristmasSeason();
                if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                    $composer2.startReplaceGroup(431215741);
                    DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 384, 3);
                    SettingsSection("Temporada navideña", AcUnitKt.getAcUnit(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-683881938, true, (v2, v3, v4) -> {
                        return SharedSettingsScreen$lambda$11$1$4(r4, r5, v2, v3, v4);
                    }, $composer2, 54), $composer2, 390);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2.startReplaceGroup(432613035);
                    $composer2.endReplaceGroup();
                }
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 384, 3);
                SettingsSection("Caché y almacenamiento", StorageKt.getStorage(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-660989291, true, (v7, v8, v9) -> {
                    return SharedSettingsScreen$lambda$11$1$5(r4, r5, r6, r7, r8, r9, r10, v7, v8, v9);
                }, $composer2, 54), $composer2, 390);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 384, 3);
                TextKt.Text-Nvy7gAk("Versión " + viewModel.getAppVersion(), PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 25008, 0, 262120);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer2, 6);
                $composer2.endNode();
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z6 = showMobilePlayerGestures;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return SharedSettingsScreen$lambda$12(r1, r2, r3, r4, r5, v5, v6);
                });
            }
        }
        i2 = $dirty;
        i3 = 384;
        $dirty = i2 | i3;
        if (($dirty & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 4) != 0) {
                showMobilePlayerGestures = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-731009109, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SharedSettingsScreen (SettingsScreen.kt:94)");
            }
            objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv5);
                obj = value$iv5;
            } else {
                obj = objRememberedValue;
            }
            state = (MutableState) obj;
            State cacheUsage$delegate2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCacheUsage(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State cacheBusy$delegate2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCacheBusy(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State cacheMessage$delegate2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCacheMessage(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            settingsViewModel = viewModel;
            if (($dirty & 112) != 32) {
                z2 = true;
            } else {
                z2 = true;
            }
            invalid$iv = z2;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv) {
                Object value$iv6 = (Function2) new SettingsScreenKt$SharedSettingsScreen$1$1(viewModel, null);
                settingsViewModel = settingsViewModel;
                $composer2.updateRememberedValue(value$iv6);
                obj2 = value$iv6;
            } else {
                Object value$iv7 = (Function2) new SettingsScreenKt$SharedSettingsScreen$1$1(viewModel, null);
                settingsViewModel = settingsViewModel;
                $composer2.updateRememberedValue(value$iv7);
                obj2 = value$iv7;
            }
            EffectsKt.LaunchedEffect(settingsViewModel, (Function2) obj2, $composer2, SettingsViewModel.$stable | (14 & ($dirty >> 3)));
            bool = (Boolean) state.getValue();
            if (bool == null) {
                $composer2.startReplaceGroup(-2007655783);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-2007655782);
                episodes = bool.booleanValue();
                objRememberedValue2 = $composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    Object value$iv8 = () -> {
                        return SharedSettingsScreen$lambda$7$0$0(r0);
                    };
                    episodes = episodes;
                    $composer2.updateRememberedValue(value$iv8);
                    obj3 = value$iv8;
                } else {
                    obj3 = objRememberedValue2;
                }
                function1 = (Function0) obj3;
                boolean zChanged2 = $composer2.changed(episodes);
                if (($dirty & 112) != 32) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv2 = zChanged2 | z3;
                Object it$iv4 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    boolean z7 = episodes;
                    Object value$iv9 = () -> {
                        return SharedSettingsScreen$lambda$7$1$0(r0, r1, r2);
                    };
                    episodes = z7;
                    function1 = function1;
                    $composer2.updateRememberedValue(value$iv9);
                    obj4 = value$iv9;
                } else {
                    boolean z8 = episodes;
                    Object value$iv10 = () -> {
                        return SharedSettingsScreen$lambda$7$1$0(r0, r1, r2);
                    };
                    episodes = z8;
                    function1 = function1;
                    $composer2.updateRememberedValue(value$iv10);
                    obj4 = value$iv10;
                }
                CacheClearDialogKt.CacheClearDialog(episodes, function1, (Function0) obj4, $composer2, 48);
                Unit unit3 = Unit.INSTANCE;
                $composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            settings$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State canUsePremiumServer$delegate2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCanUsePremiumServer(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            CacheBudget.Companion companion2 = CacheBudget.INSTANCE;
            CacheBudget cacheBudget2 = CacheBudget.Companion.fromMb(SharedSettingsScreen$lambda$8(settings$delegate).getTotalCacheSizeMb());
            ServerAccessPolicy serverAccessPolicy2 = ServerAccessPolicy.INSTANCE;
            listAvailableSettingOptions = ServerAccessPolicy.availableSettingOptions(((Boolean) canUsePremiumServer$delegate2.getValue()).booleanValue());
            it = SharedSettingsScreen$lambda$8(settings$delegate).getPreferredServer();
            if (listAvailableSettingOptions.contains(it)) {
                str = it;
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            String selectedServer2 = str;
            Modifier modifier$iv3 = WindowInsetsPadding_skikoKt.systemBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null));
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, 0);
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
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            ComposableSingletons$SettingsScreenKt composableSingletons$SettingsScreenKt2 = ComposableSingletons$SettingsScreenKt.INSTANCE;
            AppBarKt.TopAppBar-gNPyAyM(ComposableSingletons$SettingsScreenKt.f112lambda$130822051, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-998749413, true, (v1, v2) -> {
                return SharedSettingsScreen$lambda$11$0(r4, v1, v2);
            }, $composer2, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(MaterialTheme.INSTANCE.getColorScheme($composer2, 6).getBackground-0d7_KjU(), 0L, Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, $composer2, 1576320, 50), (TopAppBarScrollBehavior) null, (PaddingValues) null, $composer2, 390, 442);
            Modifier modifier$iv4 = KeyboardScrollKt.verticalScrollWithKeyboard(WindowInsetsPadding_skikoKt.navigationBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null)), false, null, false, $composer2, 0, 7);
            Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, 0);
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
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            boolean z9 = showMobilePlayerGestures;
            SettingsSection("Reproductor", PlayCircleKt.getPlayCircle(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-2120726948, true, (v3, v4, v5) -> {
                return SharedSettingsScreen$lambda$11$1$0(r4, r5, r6, v3, v4, v5);
            }, $composer2, 54), $composer2, 390);
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 384, 3);
            SettingsSection("Preferencias", TuneKt.getTune(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-261482861, true, (v4, v5, v6) -> {
                return SharedSettingsScreen$lambda$11$1$1(r4, r5, r6, r7, v4, v5, v6);
            }, $composer2, 54), $composer2, 390);
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 384, 3);
            $composer2.startReplaceGroup(429841387);
            $composer2.endReplaceGroup();
            SettingsSection("Red", WifiKt.getWifi(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(1686247572, true, (v2, v3, v4) -> {
                return SharedSettingsScreen$lambda$11$1$3(r4, r5, v2, v3, v4);
            }, $composer2, 54), $composer2, 390);
            this_$iv = SeasonalBrandingKt.getLocalChristmasSeason();
            if (((Boolean) $composer2.consume(this_$iv)).booleanValue()) {
                $composer2.startReplaceGroup(431215741);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 384, 3);
                SettingsSection("Temporada navideña", AcUnitKt.getAcUnit(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-683881938, true, (v2, v3, v4) -> {
                    return SharedSettingsScreen$lambda$11$1$4(r4, r5, v2, v3, v4);
                }, $composer2, 54), $composer2, 390);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(432613035);
                $composer2.endReplaceGroup();
            }
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 384, 3);
            SettingsSection("Caché y almacenamiento", StorageKt.getStorage(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-660989291, true, (v7, v8, v9) -> {
                return SharedSettingsScreen$lambda$11$1$5(r4, r5, r6, r7, r8, r9, r10, v7, v8, v9);
            }, $composer2, 54), $composer2, 390);
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 384, 3);
            TextKt.Text-Nvy7gAk("Versión " + viewModel.getAppVersion(), PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 25008, 0, 262120);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), $composer2, 6);
            $composer2.endNode();
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z10 = showMobilePlayerGestures;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return SharedSettingsScreen$lambda$12(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final Boolean SharedSettingsScreen$lambda$1(MutableState<Boolean> mutableState) {
        return (Boolean) ((State) mutableState).getValue();
    }

    private static final CacheUsage SharedSettingsScreen$lambda$3(State<CacheUsage> state) {
        return (CacheUsage) state.getValue();
    }

    private static final boolean SharedSettingsScreen$lambda$4(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final String SharedSettingsScreen$lambda$5(State<String> state) {
        return (String) state.getValue();
    }

    private static final Unit SharedSettingsScreen$lambda$7$0$0(MutableState $clearCacheTarget$delegate) {
        $clearCacheTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final Unit SharedSettingsScreen$lambda$7$1$0(boolean $episodes, SettingsViewModel $viewModel, MutableState $clearCacheTarget$delegate) {
        $clearCacheTarget$delegate.setValue(null);
        if ($episodes) {
            $viewModel.clearEpisodeCache();
        } else {
            $viewModel.clearAppCache();
        }
        return Unit.INSTANCE;
    }

    private static final AppSettings SharedSettingsScreen$lambda$8(State<AppSettings> state) {
        return (AppSettings) state.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -998749413, startOffset = 5469, endOffset = 5621)
    @Composable
    private static final Unit SharedSettingsScreen$lambda$11$0(Function0 $onBack, Composer $composer, int $changed) {
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-998749413, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SharedSettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:127)");
            }
            ComposableSingletons$SettingsScreenKt composableSingletons$SettingsScreenKt = ComposableSingletons$SettingsScreenKt.INSTANCE;
            IconButtonKt.IconButton($onBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, (Shape) null, ComposableSingletons$SettingsScreenKt.f113lambda$1700324419, $composer, 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2120726948, startOffset = 6257, endOffset = 8366)
    @Composable
    private static final Unit SharedSettingsScreen$lambda$11$1$0(SettingsViewModel $viewModel, boolean $showMobilePlayerGestures, State $settings$delegate, ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2120726948, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SharedSettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:149)");
            }
            String str = "Reproducir siguiente automáticamente";
            String str2 = "Reproduce el siguiente episodio cuando termina el actual";
            boolean autoPlayNextEpisode = SharedSettingsScreen$lambda$8($settings$delegate).getAutoPlayNextEpisode();
            boolean z = false;
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v1) -> {
                    return SharedSettingsScreen$lambda$11$1$0$0$0(r0, v1);
                };
                str = "Reproducir siguiente automáticamente";
                str2 = "Reproduce el siguiente episodio cuando termina el actual";
                autoPlayNextEpisode = autoPlayNextEpisode;
                z = false;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            SettingsSwitchItem(str, str2, autoPlayNextEpisode, z, (Function1) obj, $composer, 54, 8);
            String str3 = "Mostrar cuenta regresiva";
            String str4 = "Muestra la cuenta regresiva antes de reproducir el siguiente episodio";
            boolean showCountdownOverlay = SharedSettingsScreen$lambda$8($settings$delegate).getShowCountdownOverlay();
            boolean autoPlayNextEpisode2 = SharedSettingsScreen$lambda$8($settings$delegate).getAutoPlayNextEpisode();
            boolean invalid$iv2 = $composer.changedInstance($viewModel);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v1) -> {
                    return SharedSettingsScreen$lambda$11$1$0$1$0(r0, v1);
                };
                str3 = "Mostrar cuenta regresiva";
                str4 = "Muestra la cuenta regresiva antes de reproducir el siguiente episodio";
                showCountdownOverlay = showCountdownOverlay;
                autoPlayNextEpisode2 = autoPlayNextEpisode2;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            SettingsSwitchItem(str3, str4, showCountdownOverlay, autoPlayNextEpisode2, (Function1) obj2, $composer, 54, 0);
            String str5 = SharedSettingsScreen$lambda$8($settings$delegate).getCountdownDurationSeconds() + " segundos";
            boolean z2 = SharedSettingsScreen$lambda$8($settings$delegate).getAutoPlayNextEpisode() && SharedSettingsScreen$lambda$8($settings$delegate).getShowCountdownOverlay();
            AppSettings.Companion companion = AppSettings.INSTANCE;
            Iterable $this$map$iv = AppSettings.Companion.getCOUNTDOWN_OPTIONS();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                int it = ((Number) item$iv$iv).intValue();
                destination$iv$iv.add(TuplesKt.to(it + " segundos", Integer.valueOf(it)));
            }
            ArrayList arrayList = (List) destination$iv$iv;
            String str6 = "Duración de cuenta regresiva";
            String str7 = str5;
            ArrayList arrayList2 = arrayList;
            Object it$iv3 = Integer.valueOf(SharedSettingsScreen$lambda$8($settings$delegate).getCountdownDurationSeconds());
            boolean z3 = z2;
            boolean invalid$iv3 = $composer.changedInstance($viewModel);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (v1) -> {
                    return SharedSettingsScreen$lambda$11$1$0$3$0(r0, v1);
                };
                str6 = "Duración de cuenta regresiva";
                str7 = str7;
                arrayList2 = arrayList2;
                it$iv3 = it$iv3;
                z3 = z3;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv4;
            }
            SettingsDropdownItem(str6, str7, arrayList2, it$iv3, z3, (Function1) obj3, $composer, 6, 0);
            if ($showMobilePlayerGestures) {
                $composer.startReplaceGroup(393774745);
                String str8 = "Gesto de brillo";
                String str9 = "Desliza verticalmente en el borde izquierdo del reproductor";
                boolean brightnessGestureEnabled = SharedSettingsScreen$lambda$8($settings$delegate).getBrightnessGestureEnabled();
                boolean z4 = false;
                boolean invalid$iv4 = $composer.changedInstance($viewModel);
                Object it$iv5 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = (v1) -> {
                        return SharedSettingsScreen$lambda$11$1$0$4$0(r0, v1);
                    };
                    str8 = "Gesto de brillo";
                    str9 = "Desliza verticalmente en el borde izquierdo del reproductor";
                    brightnessGestureEnabled = brightnessGestureEnabled;
                    z4 = false;
                    $composer.updateRememberedValue(value$iv4);
                    obj4 = value$iv4;
                } else {
                    obj4 = it$iv5;
                }
                SettingsSwitchItem(str8, str9, brightnessGestureEnabled, z4, (Function1) obj4, $composer, 54, 8);
                String str10 = "Gesto de volumen";
                String str11 = "Desliza verticalmente en el borde derecho del reproductor";
                boolean volumeGestureEnabled = SharedSettingsScreen$lambda$8($settings$delegate).getVolumeGestureEnabled();
                boolean z5 = false;
                boolean invalid$iv5 = $composer.changedInstance($viewModel);
                Object it$iv6 = $composer.rememberedValue();
                if (invalid$iv5 || it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = (v1) -> {
                        return SharedSettingsScreen$lambda$11$1$0$5$0(r0, v1);
                    };
                    str10 = "Gesto de volumen";
                    str11 = "Desliza verticalmente en el borde derecho del reproductor";
                    volumeGestureEnabled = volumeGestureEnabled;
                    z5 = false;
                    $composer.updateRememberedValue(value$iv5);
                    obj5 = value$iv5;
                } else {
                    obj5 = it$iv6;
                }
                SettingsSwitchItem(str10, str11, volumeGestureEnabled, z5, (Function1) obj5, $composer, 54, 8);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(394494534);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedSettingsScreen$lambda$11$1$0$0$0(SettingsViewModel $viewModel, boolean it) {
        $viewModel.setAutoPlayNextEpisode(it);
        return Unit.INSTANCE;
    }

    private static final Unit SharedSettingsScreen$lambda$11$1$0$1$0(SettingsViewModel $viewModel, boolean it) {
        $viewModel.setShowCountdownOverlay(it);
        return Unit.INSTANCE;
    }

    private static final Unit SharedSettingsScreen$lambda$11$1$0$3$0(SettingsViewModel $viewModel, int it) {
        $viewModel.setCountdownDuration(it);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -261482861, startOffset = 8629, endOffset = 9715)
    @Composable
    private static final Unit SharedSettingsScreen$lambda$11$1$1(SettingsViewModel $viewModel, String $selectedServer, List $serverOptions, State $settings$delegate, ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
        Object obj;
        String str;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-261482861, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SharedSettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:197)");
            }
            AppSettings.Companion companion = AppSettings.INSTANCE;
            String strPreferredLanguageLabel = AppSettings.Companion.preferredLanguageLabel(SharedSettingsScreen$lambda$8($settings$delegate).getPreferredLanguage());
            AppSettings.Companion companion2 = AppSettings.INSTANCE;
            Iterable $this$map$iv = AppSettings.Companion.getLANGUAGE_OPTIONS();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String code = (String) item$iv$iv;
                AppSettings.Companion companion3 = AppSettings.INSTANCE;
                destination$iv$iv.add(TuplesKt.to(AppSettings.Companion.preferredLanguageLabel(code), code));
            }
            ArrayList arrayList = (List) destination$iv$iv;
            String str2 = "Idioma preferido";
            String str3 = strPreferredLanguageLabel;
            ArrayList arrayList2 = arrayList;
            String preferredLanguage = SharedSettingsScreen$lambda$8($settings$delegate).getPreferredLanguage();
            boolean z = false;
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object it$iv2 = (KFunction) new SettingsScreenKt$SharedSettingsScreen$3$2$2$2$1($viewModel);
                str2 = str2;
                str3 = str3;
                arrayList2 = arrayList2;
                preferredLanguage = preferredLanguage;
                z = false;
                $composer.updateRememberedValue(it$iv2);
                obj = it$iv2;
            } else {
                obj = it$iv;
            }
            SettingsDropdownItem(str2, str3, arrayList2, preferredLanguage, z, (KFunction) obj, $composer, 6, 16);
            if ($selectedServer.length() == 0) {
                str = "Sin preferencia (automático)";
            } else {
                str = $selectedServer;
            }
            List listListOf = CollectionsKt.listOf(TuplesKt.to("Sin preferencia", ""));
            Iterable $this$map$iv2 = CollectionsKt.drop($serverOptions, 1);
            String str4 = str;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                String it = (String) item$iv$iv2;
                destination$iv$iv2.add(TuplesKt.to(it, it));
            }
            ArrayList arrayList3 = (List) destination$iv$iv2;
            String str5 = "Servidor preferido";
            String str6 = str4;
            List listPlus = CollectionsKt.plus(listListOf, arrayList3);
            String str7 = $selectedServer;
            boolean z2 = false;
            boolean invalid$iv2 = $composer.changedInstance($viewModel);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object it$iv4 = (v1) -> {
                    return SharedSettingsScreen$lambda$11$1$1$3$0(r0, v1);
                };
                str5 = str5;
                str6 = str6;
                listPlus = listPlus;
                str7 = str7;
                z2 = false;
                $composer.updateRememberedValue(it$iv4);
                obj2 = it$iv4;
            } else {
                obj2 = it$iv3;
            }
            SettingsDropdownItem(str5, str6, listPlus, str7, z2, (Function1) obj2, $composer, 6, 16);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedSettingsScreen$lambda$11$1$1$3$0(SettingsViewModel $viewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $viewModel.setPreferredServer(it);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 153691319, startOffset = 10035, endOffset = 11524)
    @Composable
    private static final Unit SharedSettingsScreen$lambda$11$1$2(SettingsViewModel $viewModel, State $settings$delegate, ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
        String str;
        Object obj;
        String str2;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(153691319, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SharedSettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:229)");
            }
            String str3 = "Anuncios personalizados";
            if (SharedSettingsScreen$lambda$8($settings$delegate).getPersonalizedAdsEnabled()) {
                str = "Publicidad seleccionada según intereses y actividad";
            } else {
                str = "Se muestran anuncios contextuales; las recompensas siguen activas";
            }
            boolean personalizedAdsEnabled = SharedSettingsScreen$lambda$8($settings$delegate).getPersonalizedAdsEnabled();
            boolean z = false;
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new SettingsScreenKt$SharedSettingsScreen$3$2$3$1$1($viewModel);
                str3 = "Anuncios personalizados";
                str = str;
                personalizedAdsEnabled = personalizedAdsEnabled;
                z = false;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            SettingsSwitchItem(str3, str, personalizedAdsEnabled, z, (KFunction) obj, $composer, 6, 8);
            String str4 = "Frecuencia de anuncios en capítulos";
            if (SharedSettingsScreen$lambda$8($settings$delegate).getEpisodeAdFrequency() == EpisodeAdFrequency.EVERY_EPISODE) {
                str2 = "Un anuncio al abrir cada capítulo elegible";
            } else {
                str2 = "Un anuncio cada dos capítulos elegibles";
            }
            List listListOf = CollectionsKt.listOf(new Pair[]{TuplesKt.to("Uno cada dos capítulos", EpisodeAdFrequency.EVERY_TWO_EPISODES), TuplesKt.to("Uno por capítulo", EpisodeAdFrequency.EVERY_EPISODE)});
            EpisodeAdFrequency episodeAdFrequency = SharedSettingsScreen$lambda$8($settings$delegate).getEpisodeAdFrequency();
            boolean z2 = false;
            boolean invalid$iv2 = $composer.changedInstance($viewModel);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (KFunction) new SettingsScreenKt$SharedSettingsScreen$3$2$3$2$1($viewModel);
                str4 = "Frecuencia de anuncios en capítulos";
                str2 = str2;
                listListOf = listListOf;
                episodeAdFrequency = episodeAdFrequency;
                z2 = false;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            SettingsDropdownItem(str4, str2, listListOf, episodeAdFrequency, z2, (KFunction) obj2, $composer, 390, 16);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1686247572, startOffset = 11796, endOffset = 12905)
    @Composable
    private static final Unit SharedSettingsScreen$lambda$11$1$3(SettingsViewModel $viewModel, State $settings$delegate, ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1686247572, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SharedSettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:266)");
            }
            String str = "DNS-over-HTTPS (DoH)";
            String str2 = PlatformHttpClient_desktopKt.getPlatformSupportsAppDoh() ? "Evita bloqueos de tu proveedor de internet. Actívalo si algunos servidores no funcionan en WiFi pero sí con datos móviles." : "No disponible en esta plataforma.";
            boolean z = PlatformHttpClient_desktopKt.getPlatformSupportsAppDoh() && SharedSettingsScreen$lambda$8($settings$delegate).getEnableDoH();
            boolean platformSupportsAppDoh = PlatformHttpClient_desktopKt.getPlatformSupportsAppDoh();
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (v1) -> {
                    return SharedSettingsScreen$lambda$11$1$3$0$0(r0, v1);
                };
                str = "DNS-over-HTTPS (DoH)";
                str2 = str2;
                z = z;
                platformSupportsAppDoh = platformSupportsAppDoh;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            SettingsSwitchItem(str, str2, z, platformSupportsAppDoh, (Function1) obj, $composer, 6, 0);
            String dnsProvider = SharedSettingsScreen$lambda$8($settings$delegate).getDnsProvider();
            boolean z2 = PlatformHttpClient_desktopKt.getPlatformSupportsAppDoh() && SharedSettingsScreen$lambda$8($settings$delegate).getEnableDoH();
            AppSettings.Companion companion = AppSettings.INSTANCE;
            Iterable $this$map$iv = AppSettings.Companion.getDNS_PROVIDERS();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it = (String) item$iv$iv;
                destination$iv$iv.add(TuplesKt.to(it, it));
            }
            ArrayList arrayList = (List) destination$iv$iv;
            String str3 = "Proveedor DNS";
            String str4 = dnsProvider;
            ArrayList arrayList2 = arrayList;
            Object it$iv2 = SharedSettingsScreen$lambda$8($settings$delegate).getDnsProvider();
            boolean z3 = z2;
            boolean invalid$iv2 = $composer.changedInstance($viewModel);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (v1) -> {
                    return SharedSettingsScreen$lambda$11$1$3$2$0(r0, v1);
                };
                str3 = "Proveedor DNS";
                str4 = str4;
                arrayList2 = arrayList2;
                it$iv2 = it$iv2;
                z3 = z3;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv3;
            }
            SettingsDropdownItem(str3, str4, arrayList2, it$iv2, z3, (Function1) obj2, $composer, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedSettingsScreen$lambda$11$1$3$0$0(SettingsViewModel $viewModel, boolean it) {
        $viewModel.setEnableDoH(it);
        return Unit.INSTANCE;
    }

    private static final Unit SharedSettingsScreen$lambda$11$1$3$2$0(SettingsViewModel $viewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $viewModel.setDnsProvider(it);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -683881938, startOffset = 13179, endOffset = 14393)
    @Composable
    private static final Unit SharedSettingsScreen$lambda$11$1$4(SettingsViewModel $viewModel, State $settings$delegate, ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-683881938, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SharedSettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:295)");
            }
            String str = "Efectos navideños";
            String str2 = "Nieve, cielo estrellado y detalles de diciembre. Desactívalo si tu dispositivo va lento.";
            boolean christmasEffectsEnabled = SharedSettingsScreen$lambda$8($settings$delegate).getChristmasEffectsEnabled();
            boolean z = false;
            boolean invalid$iv = $composer.changedInstance($viewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = (KFunction) new SettingsScreenKt$SharedSettingsScreen$3$2$5$1$1($viewModel);
                str = "Efectos navideños";
                str2 = "Nieve, cielo estrellado y detalles de diciembre. Desactívalo si tu dispositivo va lento.";
                christmasEffectsEnabled = christmasEffectsEnabled;
                z = false;
                $composer.updateRememberedValue(value$iv);
                obj = value$iv;
            } else {
                obj = it$iv;
            }
            SettingsSwitchItem(str, str2, christmasEffectsEnabled, z, (KFunction) obj, $composer, 54, 8);
            String str3 = "Nieve en movimiento";
            String str4 = "Al desactivarla, los copos quedan quietos.";
            boolean z2 = SharedSettingsScreen$lambda$8($settings$delegate).getChristmasEffectsEnabled() && SharedSettingsScreen$lambda$8($settings$delegate).getChristmasSnowAnimated();
            boolean christmasEffectsEnabled2 = SharedSettingsScreen$lambda$8($settings$delegate).getChristmasEffectsEnabled();
            boolean invalid$iv2 = $composer.changedInstance($viewModel);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (KFunction) new SettingsScreenKt$SharedSettingsScreen$3$2$5$2$1($viewModel);
                str3 = "Nieve en movimiento";
                str4 = "Al desactivarla, los copos quedan quietos.";
                z2 = z2;
                christmasEffectsEnabled2 = christmasEffectsEnabled2;
                $composer.updateRememberedValue(value$iv2);
                obj2 = value$iv2;
            } else {
                obj2 = it$iv2;
            }
            SettingsSwitchItem(str3, str4, z2, christmasEffectsEnabled2, (KFunction) obj2, $composer, 54, 0);
            String str5 = "Mostrar citas bíblicas";
            String str6 = "Versículos y referencias en los saludos de diciembre y en Perfil.";
            boolean showBibleVerses = SharedSettingsScreen$lambda$8($settings$delegate).getShowBibleVerses();
            boolean z3 = false;
            boolean invalid$iv3 = $composer.changedInstance($viewModel);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = (KFunction) new SettingsScreenKt$SharedSettingsScreen$3$2$5$3$1($viewModel);
                str5 = "Mostrar citas bíblicas";
                str6 = "Versículos y referencias en los saludos de diciembre y en Perfil.";
                showBibleVerses = showBibleVerses;
                z3 = false;
                $composer.updateRememberedValue(value$iv3);
                obj3 = value$iv3;
            } else {
                obj3 = it$iv3;
            }
            SettingsSwitchItem(str5, str6, showBibleVerses, z3, (KFunction) obj3, $composer, 54, 8);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x017a A[PHI: r0
  0x017a: PHI (r0v130 java.lang.String) = (r0v129 java.lang.String), (r0v141 java.lang.String) binds: [B:28:0x0156, B:30:0x0176] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x021a A[PHI: r0
  0x021a: PHI (r0v11 java.lang.String) = (r0v10 java.lang.String), (r0v112 java.lang.String) binds: [B:44:0x01f6, B:46:0x0216] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x029a  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -660989291, startOffset = 14571, endOffset = 16995)
    @Composable
    private static final Unit SharedSettingsScreen$lambda$11$1$5(SettingsViewModel $viewModel, State $settings$delegate, State $cacheBusy$delegate, State $cacheUsage$delegate, CacheBudget $cacheBudget, MutableState $clearCacheTarget$delegate, State $cacheMessage$delegate, ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
        String str;
        Object obj;
        String str2;
        Object obj2;
        Object obj3;
        String str3;
        Object obj4;
        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-660989291, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SharedSettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:319)");
            }
            if ($viewModel.getSupportsEpisodeCache()) {
                $composer.startReplaceGroup(893167123);
                String str4 = AppCacheManagerKt.cacheSizeLabel(SharedSettingsScreen$lambda$8($settings$delegate).getTotalCacheSizeMb()) + " compartidos entre vídeo (80 %) e imágenes (20 %).";
                AppSettings.Companion companion = AppSettings.INSTANCE;
                Iterable $this$map$iv = AppSettings.Companion.getCACHE_OPTIONS_MB();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    int it = ((Number) item$iv$iv).intValue();
                    destination$iv$iv.add(TuplesKt.to(AppCacheManagerKt.cacheSizeLabel(it), Integer.valueOf(it)));
                }
                ArrayList arrayList = (List) destination$iv$iv;
                String str5 = "Límite total de caché";
                String str6 = str4;
                ArrayList arrayList2 = arrayList;
                Integer numValueOf = Integer.valueOf(SharedSettingsScreen$lambda$8($settings$delegate).getTotalCacheSizeMb());
                boolean z = !SharedSettingsScreen$lambda$4($cacheBusy$delegate);
                boolean invalid$iv = $composer.changedInstance($viewModel);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (KFunction) new SettingsScreenKt$SharedSettingsScreen$3$2$6$2$1($viewModel);
                    str5 = str5;
                    str6 = str6;
                    arrayList2 = arrayList2;
                    numValueOf = numValueOf;
                    z = z;
                    $composer.updateRememberedValue(value$iv);
                    obj3 = value$iv;
                } else {
                    obj3 = it$iv;
                }
                SettingsDropdownItem(str5, str6, arrayList2, numValueOf, z, (KFunction) obj3, $composer, 6, 0);
                String str7 = "Limpiar caché de episodios";
                CacheUsage it2 = SharedSettingsScreen$lambda$3($cacheUsage$delegate);
                if (it2 != null) {
                    str7 = "Limpiar caché de episodios";
                    str3 = AppCacheManagerKt.cacheUsageLabel(it2.getEpisodeBytes()) + " usados / " + AppCacheManagerKt.cacheUsageLabel($cacheBudget.getVideoBytes());
                    if (str3 == null) {
                        str3 = "Calculando espacio…";
                    }
                } else {
                    str3 = "Calculando espacio…";
                }
                boolean z2 = !SharedSettingsScreen$lambda$4($cacheBusy$delegate);
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    String str8 = str7;
                    Object value$iv2 = () -> {
                        return SharedSettingsScreen$lambda$11$1$5$3$0(r0);
                    };
                    str7 = str8;
                    str3 = str3;
                    z2 = z2;
                    $composer.updateRememberedValue(value$iv2);
                    obj4 = value$iv2;
                } else {
                    obj4 = it$iv2;
                }
                CacheActionItem(str7, str3, z2, (Function0) obj4, $composer, 3078);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(894083917);
                $composer.endReplaceGroup();
            }
            String str9 = "Limpiar caché de imágenes";
            CacheUsage it3 = SharedSettingsScreen$lambda$3($cacheUsage$delegate);
            if (it3 != null) {
                str9 = "Limpiar caché de imágenes";
                str = AppCacheManagerKt.cacheUsageLabel(it3.getAppBytes()) + " usados / " + AppCacheManagerKt.cacheUsageLabel($cacheBudget.getImageBytes());
                if (str == null) {
                    str = "Calculando espacio…";
                }
            } else {
                str = "Calculando espacio…";
            }
            boolean z3 = !SharedSettingsScreen$lambda$4($cacheBusy$delegate);
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                String str10 = str9;
                Object value$iv3 = () -> {
                    return SharedSettingsScreen$lambda$11$1$5$5$0(r0);
                };
                str9 = str10;
                str = str;
                z3 = z3;
                $composer.updateRememberedValue(value$iv3);
                obj = value$iv3;
            } else {
                obj = it$iv3;
            }
            CacheActionItem(str9, str, z3, (Function0) obj, $composer, 3078);
            CacheUsage cacheUsageSharedSettingsScreen$lambda$3 = SharedSettingsScreen$lambda$3($cacheUsage$delegate);
            if (cacheUsageSharedSettingsScreen$lambda$3 != null) {
                str2 = "Caché total usada: " + AppCacheManagerKt.cacheUsageLabel(cacheUsageSharedSettingsScreen$lambda$3.getTotalBytes()) + " de " + AppCacheManagerKt.cacheSizeLabel(SharedSettingsScreen$lambda$8($settings$delegate).getTotalCacheSizeMb());
                if (str2 == null) {
                    str2 = "Calculando caché total…";
                }
            } else {
                str2 = "Calculando caché total…";
            }
            TextKt.Text-Nvy7gAk(str2, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8.0f), 1, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 25008, 0, 262120);
            TextKt.Text-Nvy7gAk("No incluye la instalación, el catálogo ni las descargas. No borra tu cuenta ni historial.", (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24966, 0, 262122);
            if (SharedSettingsScreen$lambda$4($cacheBusy$delegate)) {
                $composer.startReplaceGroup(895032827);
                TextKt.Text-Nvy7gAk("Actualizando caché…", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8.0f), 0.0f, 0.0f, 13, (Object) null), ColorKt.getRed8(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 54, 0, 262136);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(895111629);
                $composer.endReplaceGroup();
            }
            String message = (String) $cacheMessage$delegate.getValue();
            if (message == null) {
                $composer.startReplaceGroup(895152765);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(895152766);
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
                RowScope $this$SharedSettingsScreen_u24lambda_u2411_u241_u245_u247_u240 = RowScopeInstance.INSTANCE;
                TextKt.Text-Nvy7gAk(message, RowScope.weight$default($this$SharedSettingsScreen_u24lambda_u2411_u241_u245_u247_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 24960, 0, 262120);
                boolean invalid$iv2 = $composer.changedInstance($viewModel);
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = (KFunction) new SettingsScreenKt$SharedSettingsScreen$3$2$6$8$1$1$1($viewModel);
                    $composer.updateRememberedValue(value$iv4);
                    obj2 = value$iv4;
                } else {
                    obj2 = it$iv4;
                }
                ComposableSingletons$SettingsScreenKt composableSingletons$SettingsScreenKt = ComposableSingletons$SettingsScreenKt.INSTANCE;
                ButtonKt.TextButton((KFunction) obj2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SettingsScreenKt.f114lambda$984758284, $composer, 805306368, 510);
                $composer.endNode();
                Unit unit = Unit.INSTANCE;
                $composer.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SharedSettingsScreen$lambda$11$1$5$3$0(MutableState $clearCacheTarget$delegate) {
        $clearCacheTarget$delegate.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    private static final Unit SharedSettingsScreen$lambda$11$1$5$5$0(MutableState $clearCacheTarget$delegate) {
        $clearCacheTarget$delegate.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(key = 680005527, startOffset = 17461, endOffset = 18202)
    @Composable
    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    private static final void SettingsSection(String title, ImageVector icon, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(680005527);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(icon) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 256 : 128;
        }
        if (!$composer2.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(680005527, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SettingsSection (SettingsScreen.kt:377)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f));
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
            ColumnScope $this$SettingsSection_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12.0f), 7, (Object) null);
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), ColorKt.getRed8(), $composer2, 432 | (14 & ($dirty >> 3)), 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), $composer2, 6);
            TextKt.Text-Nvy7gAk(title, (Modifier) null, ColorKt.getRed8(), (TextAutoSize) null, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 1597440 | (14 & $dirty), 0, 262058);
            $composer2.endNode();
            function3.invoke($this$SettingsSection_u24lambda_u240, $composer2, Integer.valueOf(6 | (112 & ($dirty >> 3))));
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v4, v5) -> {
                return SettingsSection$lambda$1(r1, r2, r3, r4, v4, v5);
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x04c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:54:0x0121  */
    /* JADX WARN: Code duplicated, block: B:56:0x013f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0143  */
    /* JADX WARN: Code duplicated, block: B:60:0x0150  */
    /* JADX WARN: Code duplicated, block: B:61:0x0154  */
    /* JADX WARN: Code duplicated, block: B:67:0x0175  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:73:0x0230  */
    /* JADX WARN: Code duplicated, block: B:76:0x0244  */
    /* JADX WARN: Code duplicated, block: B:77:0x0250  */
    /* JADX WARN: Code duplicated, block: B:80:0x031f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0333  */
    /* JADX WARN: Code duplicated, block: B:84:0x033f  */
    /* JADX WARN: Code duplicated, block: B:87:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:88:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:91:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:92:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:96:0x049c  */
    /* JADX WARN: Code duplicated, block: B:99:0x04ae  */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1728228813, startOffset = 18224, endOffset = 19386)
    @Composable
    private static final void SettingsSwitchItem(String title, String subtitle, boolean checked, boolean enabled, Function1<? super Boolean, Unit> function1, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier it;
        Modifier modifier;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        long j;
        long j2;
        Modifier modifier2;
        boolean z2;
        String str;
        Role role;
        MutableInteractionSource mutableInteractionSource;
        boolean z3;
        boolean z4;
        boolean invalid$iv;
        Object obj;
        int i4;
        Composer $composer2 = $composer.startRestartGroup(1728228813);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(subtitle) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(checked) ? 256 : 128;
        }
        if ((i & 8) == 0) {
            if (($changed & 3072) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(enabled) ? 2048 : 1024;
            }
            if (($changed & 24576) == 0) {
                int i5 = $dirty;
                if ($composer2.changedInstance(function1)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 8) != 0) {
                    enabled = true;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1728228813, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SettingsSwitchItem (SettingsScreen.kt:408)");
                }
                $composer2.startReplaceGroup(-1324445356);
                it = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8.0f), 1, (Object) null);
                if (enabled) {
                    $composer2.startReplaceGroup(-257668430);
                    modifier2 = it;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    if (($dirty & 57344) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (($dirty & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z3 | z4;
                    Object it$iv = $composer2.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = () -> {
                            return SettingsSwitchItem$lambda$0$0$0(r0, r1);
                        };
                        modifier2 = modifier2;
                        z2 = false;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv);
                        obj = value$iv;
                    } else {
                        obj = it$iv;
                    }
                    Modifier modifier3 = ClickableKt.clickable-oSLSa3U$default(modifier2, z2, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null);
                    $composer2.endReplaceGroup();
                    modifier = modifier3;
                } else {
                    $composer2.startReplaceGroup(-257667027);
                    $composer2.endReplaceGroup();
                    modifier = it;
                }
                Modifier modifier$iv = modifier;
                $composer2.endReplaceGroup();
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
                Modifier modifier$iv2 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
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
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                if (enabled) {
                    j = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                TextKt.Text-Nvy7gAk(title, (Modifier) null, j, (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & $dirty), 0, 262122);
                if (enabled) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                TextKt.Text-Nvy7gAk(subtitle, (Modifier) null, j2, (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & ($dirty >> 3)), 0, 262122);
                $composer2.endNode();
                SwitchKt.Switch(checked, function1, (Modifier) null, (Function2) null, enabled, SwitchDefaults.INSTANCE.colors-V1nXRL4(ColorKt.getRed8(), Color.copy-wmQWz5c$default(ColorKt.getRed8(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 1572864, 65532), (MutableInteractionSource) null, $composer2, (14 & ($dirty >> 6)) | (112 & ($dirty >> 9)) | (57344 & ($dirty << 3)), 76);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z5 = enabled;
                scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                    return SettingsSwitchItem$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
                });
            }
        }
        i2 = $dirty;
        i3 = 3072;
        $dirty = i2 | i3;
        if (($changed & 24576) == 0) {
            int i6 = $dirty;
            if ($composer2.changedInstance(function1)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 8) != 0) {
                enabled = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1728228813, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SettingsSwitchItem (SettingsScreen.kt:408)");
            }
            $composer2.startReplaceGroup(-1324445356);
            it = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8.0f), 1, (Object) null);
            if (enabled) {
                $composer2.startReplaceGroup(-257668430);
                modifier2 = it;
                z2 = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                if (($dirty & 57344) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (($dirty & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z3 | z4;
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv2 = () -> {
                        return SettingsSwitchItem$lambda$0$0$0(r0, r1);
                    };
                    modifier2 = modifier2;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv2);
                    obj = value$iv2;
                } else {
                    Object value$iv3 = () -> {
                        return SettingsSwitchItem$lambda$0$0$0(r0, r1);
                    };
                    modifier2 = modifier2;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv3);
                    obj = value$iv3;
                }
                Modifier modifier4 = ClickableKt.clickable-oSLSa3U$default(modifier2, z2, str, role, mutableInteractionSource, (Function0) obj, 15, (Object) null);
                $composer2.endReplaceGroup();
                modifier = modifier4;
            } else {
                $composer2.startReplaceGroup(-257667027);
                $composer2.endReplaceGroup();
                modifier = it;
            }
            Modifier modifier$iv3 = modifier;
            $composer2.endReplaceGroup();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer2, 48);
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
            Modifier modifier$iv4 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            if (enabled) {
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            TextKt.Text-Nvy7gAk(title, (Modifier) null, j, (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & $dirty), 0, 262122);
            if (enabled) {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            TextKt.Text-Nvy7gAk(subtitle, (Modifier) null, j2, (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & ($dirty >> 3)), 0, 262122);
            $composer2.endNode();
            SwitchKt.Switch(checked, function1, (Modifier) null, (Function2) null, enabled, SwitchDefaults.INSTANCE.colors-V1nXRL4(ColorKt.getRed8(), Color.copy-wmQWz5c$default(ColorKt.getRed8(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer2, 0, 1572864, 65532), (MutableInteractionSource) null, $composer2, (14 & ($dirty >> 6)) | (112 & ($dirty >> 9)) | (57344 & ($dirty << 3)), 76);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z6 = enabled;
            scopeUpdateScopeEndRestartGroup.updateScope((v7, v8) -> {
                return SettingsSwitchItem$lambda$2(r1, r2, r3, r4, r5, r6, r7, v7, v8);
            });
        }
    }

    private static final Unit SettingsSwitchItem$lambda$0$0$0(Function1 $onCheckedChange, boolean $checked) {
        $onCheckedChange.invoke(Boolean.valueOf(!$checked));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:101:0x04db  */
    /* JADX WARN: Code duplicated, block: B:104:0x0517  */
    /* JADX WARN: Code duplicated, block: B:105:0x052b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0579  */
    /* JADX WARN: Code duplicated, block: B:109:0x058d  */
    /* JADX WARN: Code duplicated, block: B:112:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:113:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:117:0x064f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0661  */
    /* JADX WARN: Code duplicated, block: B:123:0x0679 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:50:0x0100  */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:55:0x0116  */
    /* JADX WARN: Code duplicated, block: B:56:0x011a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0127  */
    /* JADX WARN: Code duplicated, block: B:61:0x012f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0138  */
    /* JADX WARN: Code duplicated, block: B:67:0x0158  */
    /* JADX WARN: Code duplicated, block: B:68:0x0171  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:78:0x027b  */
    /* JADX WARN: Code duplicated, block: B:80:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:81:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x035e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0372  */
    /* JADX WARN: Code duplicated, block: B:90:0x037e  */
    /* JADX WARN: Code duplicated, block: B:93:0x044d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0461  */
    /* JADX WARN: Code duplicated, block: B:97:0x046d  */
    @FunctionKeyMeta(key = 682513708, startOffset = 19408, endOffset = 21405)
    @Composable
    private static final <T> void SettingsDropdownItem(String title, String subtitle, List<? extends Pair<String, ? extends T>> list, T t, boolean enabled, Function1<? super T, Unit> function1, Composer $composer, int $changed, int i) {
        int i2;
        int i3;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object it$iv;
        Object obj;
        State state;
        Function0 factory$iv$iv$iv;
        Modifier it;
        Modifier modifier;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        long j;
        long j2;
        long j3;
        boolean zBooleanValue;
        Object it$iv2;
        Object obj2;
        Modifier modifier2;
        boolean z2;
        String str;
        Role role;
        MutableInteractionSource mutableInteractionSource;
        Object it$iv3;
        Object obj3;
        int i4;
        Composer $composer2 = $composer.startRestartGroup(682513708);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(subtitle) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= ($changed & 512) == 0 ? $composer2.changed(list) : $composer2.changedInstance(list) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= ($changed & 4096) == 0 ? $composer2.changed(t) : $composer2.changedInstance(t) ? 2048 : 1024;
        }
        if ((i & 16) == 0) {
            if (($changed & 24576) == 0) {
                i2 = $dirty;
                i3 = $composer2.changed(enabled) ? 16384 : 8192;
            }
            if (($changed & 196608) == 0) {
                int i5 = $dirty;
                if ($composer2.changedInstance(function1)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                $dirty = i5 | i4;
            }
            if (($dirty & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if ($composer2.shouldExecute(z, $dirty & 1)) {
                if ((i & 16) != 0) {
                    enabled = true;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(682513708, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SettingsDropdownItem (SettingsScreen.kt:448)");
                }
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                state = (MutableState) obj;
                Modifier modifier$iv = Modifier.Companion;
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                $composer2.startReplaceGroup(700697827);
                it = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8.0f), 1, (Object) null);
                if (enabled) {
                    $composer2.startReplaceGroup(-383195067);
                    modifier2 = it;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = () -> {
                            return SettingsDropdownItem$lambda$3$0$0$0(r0);
                        };
                        modifier2 = modifier2;
                        z2 = false;
                        str = null;
                        role = null;
                        mutableInteractionSource = null;
                        $composer2.updateRememberedValue(value$iv2);
                        obj3 = value$iv2;
                    } else {
                        obj3 = it$iv3;
                    }
                    Modifier modifier3 = ClickableKt.clickable-oSLSa3U$default(modifier2, z2, str, role, mutableInteractionSource, (Function0) obj3, 15, (Object) null);
                    $composer2.endReplaceGroup();
                    modifier = modifier3;
                } else {
                    $composer2.startReplaceGroup(-383193974);
                    $composer2.endReplaceGroup();
                    modifier = it;
                }
                Modifier modifier$iv2 = modifier;
                $composer2.endReplaceGroup();
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv, $composer2, 48);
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
                Modifier modifier$iv3 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, 0);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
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
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                if (enabled) {
                    j = Color.Companion.getWhite-0d7_KjU();
                } else {
                    j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                TextKt.Text-Nvy7gAk(title, (Modifier) null, j, (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & $dirty), 0, 262122);
                if (enabled) {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                TextKt.Text-Nvy7gAk(subtitle, (Modifier) null, j2, (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & ($dirty >> 3)), 0, 262122);
                $composer2.endNode();
                ImageVector arrowDropDown = ArrowDropDownKt.getArrowDropDown(Icons.INSTANCE.getDefault());
                if (enabled) {
                    j3 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                } else {
                    j3 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                IconKt.Icon-ww6aTOc(arrowDropDown, (String) null, (Modifier) null, j3, $composer2, 48, 4);
                $composer2.endNode();
                zBooleanValue = ((Boolean) state.getValue()).booleanValue();
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = () -> {
                        return SettingsDropdownItem$lambda$3$2$0(r0);
                    };
                    zBooleanValue = zBooleanValue;
                    $composer2.updateRememberedValue(value$iv3);
                    obj2 = value$iv3;
                } else {
                    obj2 = it$iv2;
                }
                SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj2, BackgroundKt.background-bw27NRU$default(Modifier.Companion, androidx.compose.ui.graphics.ColorKt.Color(4280163870L), (Shape) null, 2, (Object) null), 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-903638751, true, (v4, v5, v6) -> {
                    return SettingsDropdownItem$lambda$3$3(r13, r14, r15, r16, v4, v5, v6);
                }, $composer2, 54), $composer2, 432, 48, 2040);
                $composer2.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                $composer2.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z3 = enabled;
                scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                    return SettingsDropdownItem$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
                });
            }
        }
        i2 = $dirty;
        i3 = 24576;
        $dirty = i2 | i3;
        if (($changed & 196608) == 0) {
            int i6 = $dirty;
            if ($composer2.changedInstance(function1)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            $dirty = i6 | i4;
        }
        if (($dirty & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if ($composer2.shouldExecute(z, $dirty & 1)) {
            if ((i & 16) != 0) {
                enabled = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(682513708, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SettingsDropdownItem (SettingsScreen.kt:448)");
            }
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv4);
                obj = value$iv4;
            } else {
                obj = it$iv;
            }
            state = (MutableState) obj;
            Modifier modifier$iv4 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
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
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, Integer.valueOf(compositeKeyHash$iv$iv4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            $composer2.startReplaceGroup(700697827);
            it = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8.0f), 1, (Object) null);
            if (enabled) {
                $composer2.startReplaceGroup(-383195067);
                modifier2 = it;
                z2 = false;
                str = null;
                role = null;
                mutableInteractionSource = null;
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = () -> {
                        return SettingsDropdownItem$lambda$3$0$0$0(r0);
                    };
                    modifier2 = modifier2;
                    z2 = false;
                    str = null;
                    role = null;
                    mutableInteractionSource = null;
                    $composer2.updateRememberedValue(value$iv5);
                    obj3 = value$iv5;
                } else {
                    obj3 = it$iv3;
                }
                Modifier modifier4 = ClickableKt.clickable-oSLSa3U$default(modifier2, z2, str, role, mutableInteractionSource, (Function0) obj3, 15, (Object) null);
                $composer2.endReplaceGroup();
                modifier = modifier4;
            } else {
                $composer2.startReplaceGroup(-383193974);
                $composer2.endReplaceGroup();
                modifier = it;
            }
            Modifier modifier$iv5 = modifier;
            $composer2.endReplaceGroup();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), verticalAlignment$iv2, $composer2, 48);
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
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
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, Integer.valueOf(compositeKeyHash$iv$iv5), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            Modifier modifier$iv6 = RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, 0);
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv3);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, Integer.valueOf(compositeKeyHash$iv$iv6), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl($this$Layout_u24lambda_u240$iv$iv6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            if (enabled) {
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                j = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            TextKt.Text-Nvy7gAk(title, (Modifier) null, j, (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & $dirty), 0, 262122);
            if (enabled) {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j2 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            TextKt.Text-Nvy7gAk(subtitle, (Modifier) null, j2, (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & ($dirty >> 3)), 0, 262122);
            $composer2.endNode();
            ImageVector arrowDropDown2 = ArrowDropDownKt.getArrowDropDown(Icons.INSTANCE.getDefault());
            if (enabled) {
                j3 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                j3 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            }
            IconKt.Icon-ww6aTOc(arrowDropDown2, (String) null, (Modifier) null, j3, $composer2, 48, 4);
            $composer2.endNode();
            zBooleanValue = ((Boolean) state.getValue()).booleanValue();
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv6 = () -> {
                    return SettingsDropdownItem$lambda$3$2$0(r0);
                };
                zBooleanValue = zBooleanValue;
                $composer2.updateRememberedValue(value$iv6);
                obj2 = value$iv6;
            } else {
                obj2 = it$iv2;
            }
            SkikoMenu_skikoKt.DropdownMenu-IlH_yew(zBooleanValue, (Function0) obj2, BackgroundKt.background-bw27NRU$default(Modifier.Companion, androidx.compose.ui.graphics.ColorKt.Color(4280163870L), (Shape) null, 2, (Object) null), 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-903638751, true, (v4, v5, v6) -> {
                return SettingsDropdownItem$lambda$3$3(r13, r14, r15, r16, v4, v5, v6);
            }, $composer2, 54), $composer2, 432, 48, 2040);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z4 = enabled;
            scopeUpdateScopeEndRestartGroup.updateScope((v8, v9) -> {
                return SettingsDropdownItem$lambda$4(r1, r2, r3, r4, r5, r6, r7, r8, v8, v9);
            });
        }
    }

    private static final void SettingsDropdownItem$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Unit SettingsDropdownItem$lambda$3$0$0$0(MutableState $expanded$delegate) {
        SettingsDropdownItem$lambda$2($expanded$delegate, true);
        return Unit.INSTANCE;
    }

    private static final Unit SettingsDropdownItem$lambda$3$2$0(MutableState $expanded$delegate) {
        SettingsDropdownItem$lambda$2($expanded$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -903638751, startOffset = 20848, endOffset = 21397)
    @Composable
    private static final Unit SettingsDropdownItem$lambda$3$3(List $options, Function1 $onValueChange, Object $selectedValue, MutableState $expanded$delegate, ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Object obj;
        Function2<Composer, Integer, Unit> function2;
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-903638751, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SettingsDropdownItem.<anonymous>.<anonymous> (SettingsScreen.kt:483)");
            }
            Iterator it = $options.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String label = (String) pair.component1();
                Object value = pair.component2();
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-2012585046, true, (v1, v2) -> {
                    return SettingsDropdownItem$lambda$3$3$0$0(r2, v1, v2);
                }, $composer, 54);
                boolean invalid$iv = $composer.changed($onValueChange) | $composer.changedInstance(value);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = () -> {
                        return SettingsDropdownItem$lambda$3$3$0$1$0(r0, r1, r2);
                    };
                    function2RememberComposableLambda = function2RememberComposableLambda;
                    $composer.updateRememberedValue(value$iv);
                    obj = value$iv;
                } else {
                    obj = it$iv;
                }
                Function0 function0 = (Function0) obj;
                if (Intrinsics.areEqual(value, $selectedValue)) {
                    ComposableSingletons$SettingsScreenKt composableSingletons$SettingsScreenKt = ComposableSingletons$SettingsScreenKt.INSTANCE;
                    function2 = ComposableSingletons$SettingsScreenKt.f115lambda$925874356;
                } else {
                    function2 = null;
                }
                SkikoMenu_skikoKt.DropdownMenuItem(function2RememberComposableLambda, function0, (Modifier) null, function2, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 500);
            }
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -2012585046, startOffset = 20959, endOffset = 20995)
    @Composable
    private static final Unit SettingsDropdownItem$lambda$3$3$0$0(String $label, Composer $composer, int $changed) {
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2012585046, $changed, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SettingsDropdownItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:485)");
            }
            TextKt.Text-Nvy7gAk($label, (Modifier) null, Color.Companion.getWhite-0d7_KjU(), (TextAutoSize) null, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Unit SettingsDropdownItem$lambda$3$3$0$1$0(Function1 $onValueChange, Object $value, MutableState $expanded$delegate) {
        $onValueChange.invoke($value);
        SettingsDropdownItem$lambda$2($expanded$delegate, false);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = 1846851877, startOffset = 21427, endOffset = 21848)
    @Composable
    private static final void CacheActionItem(String title, String subtitle, boolean enabled, Function0<Unit> function0, Composer $composer, int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1846851877);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(subtitle) ? 32 : 16;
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
                ComposerKt.traceEventStart(1846851877, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.settings.CacheActionItem (SettingsScreen.kt:502)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), enabled, (String) null, (Role) null, (MutableInteractionSource) null, function0, 14, (Object) null), 0.0f, Dp.constructor-impl(12.0f), 1, (Object) null);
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
            TextKt.Text-Nvy7gAk(title, (Modifier) null, enabled ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getGray-0d7_KjU(), (TextAutoSize) null, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24576 | (14 & $dirty), 0, 262122);
            TextKt.Text-Nvy7gAk(subtitle, (Modifier) null, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 24960 | (14 & ($dirty >> 3)), 0, 262122);
            $composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return CacheActionItem$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }

    private static final Unit SharedSettingsScreen$lambda$11$1$0$4$0(SettingsViewModel $viewModel, boolean it) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope($viewModel), (CoroutineContext) null, (CoroutineStart) null, $viewModel.new C04601(it, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    private static final Unit SharedSettingsScreen$lambda$11$1$0$5$0(SettingsViewModel $viewModel, boolean it) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope($viewModel), (CoroutineContext) null, (CoroutineStart) null, $viewModel.new C04721(it, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0527  */
    /* JADX WARN: Code duplicated, block: B:101:0x0533  */
    /* JADX WARN: Code duplicated, block: B:105:0x0679  */
    /* JADX WARN: Code duplicated, block: B:106:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:110:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:113:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:44:0x010d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0167  */
    /* JADX WARN: Code duplicated, block: B:57:0x0187  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:64:0x020e  */
    /* JADX WARN: Code duplicated, block: B:65:0x022d  */
    /* JADX WARN: Code duplicated, block: B:72:0x025c  */
    /* JADX WARN: Code duplicated, block: B:78:0x027d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0325  */
    /* JADX WARN: Code duplicated, block: B:84:0x032a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0330  */
    /* JADX WARN: Code duplicated, block: B:90:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:93:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:94:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:97:0x0513  */
    private static final Unit SharedSettingsScreen$lambda$12(Function0 $onBack, SettingsViewModel $viewModel, boolean $showMobilePlayerGestures, int $$changed, int $$default, Composer $composer, int $force) {
        int i;
        int i2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Object obj;
        State state;
        SettingsViewModel settingsViewModel;
        boolean z2;
        boolean z3;
        Object obj2;
        Boolean bool;
        boolean zBooleanValue;
        Object objRememberedValue2;
        Object obj3;
        Function0 function0;
        boolean z4;
        boolean z5;
        Object obj4;
        State stateCollectAsStateWithLifecycle;
        List<String> listAvailableSettingOptions;
        String preferredServer;
        String str;
        Function0 constructor;
        Function0 constructor2;
        int iUpdateChangedFlags = RecomposeScopeImplKt.updateChangedFlags($$changed | 1);
        boolean z6 = $showMobilePlayerGestures;
        Intrinsics.checkNotNullParameter($onBack, "onBack");
        Intrinsics.checkNotNullParameter($viewModel, "viewModel");
        Composer composerStartRestartGroup = $composer.startRestartGroup(-731009109);
        int i3 = iUpdateChangedFlags;
        if ((iUpdateChangedFlags & 6) == 0) {
            i3 |= composerStartRestartGroup.changedInstance($onBack) ? 4 : 2;
        }
        if ((iUpdateChangedFlags & 48) == 0) {
            i3 |= (iUpdateChangedFlags & 64) == 0 ? composerStartRestartGroup.changed($viewModel) : composerStartRestartGroup.changedInstance($viewModel) ? 32 : 16;
        }
        if (($$default & 4) == 0) {
            if ((iUpdateChangedFlags & 384) == 0) {
                i = i3;
                i2 = composerStartRestartGroup.changed(z6) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (($$default & 4) != 0) {
                    z6 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-731009109, i3, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SharedSettingsScreen (SettingsScreen.kt:94)");
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                    obj = mutableStateMutableStateOf$default;
                } else {
                    obj = objRememberedValue;
                }
                state = (MutableState) obj;
                State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle($viewModel.getCacheUsage(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                State stateCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle($viewModel.getCacheBusy(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                State stateCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle($viewModel.getCacheMessage(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                settingsViewModel = $viewModel;
                if ((i3 & 112) != 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2;
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!z3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                    SettingsScreenKt$SharedSettingsScreen$1$1 settingsScreenKt$SharedSettingsScreen$1$1 = new SettingsScreenKt$SharedSettingsScreen$1$1($viewModel, null);
                    settingsViewModel = settingsViewModel;
                    composerStartRestartGroup.updateRememberedValue(settingsScreenKt$SharedSettingsScreen$1$1);
                    obj2 = settingsScreenKt$SharedSettingsScreen$1$1;
                } else {
                    obj2 = objRememberedValue3;
                }
                EffectsKt.LaunchedEffect(settingsViewModel, (Function2) obj2, composerStartRestartGroup, SettingsViewModel.$stable | (14 & (i3 >> 3)));
                bool = (Boolean) state.getValue();
                if (bool == null) {
                    composerStartRestartGroup.startReplaceGroup(-2007655783);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2007655782);
                    zBooleanValue = bool.booleanValue();
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Function0 function1 = () -> {
                            return SharedSettingsScreen$lambda$7$0$0(r0);
                        };
                        zBooleanValue = zBooleanValue;
                        composerStartRestartGroup.updateRememberedValue(function1);
                        obj3 = function1;
                    } else {
                        obj3 = objRememberedValue2;
                    }
                    function0 = (Function0) obj3;
                    boolean zChanged = composerStartRestartGroup.changed(zBooleanValue);
                    if ((i3 & 112) != 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance($viewModel))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = zChanged | z4;
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!z5 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                        boolean z7 = zBooleanValue;
                        Function0 function2 = () -> {
                            return SharedSettingsScreen$lambda$7$1$0(r0, r1, r2);
                        };
                        zBooleanValue = z7;
                        function0 = function0;
                        composerStartRestartGroup.updateRememberedValue(function2);
                        obj4 = function2;
                    } else {
                        obj4 = objRememberedValue4;
                    }
                    CacheClearDialogKt.CacheClearDialog(zBooleanValue, function0, (Function0) obj4, composerStartRestartGroup, 48);
                    Unit unit = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle($viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                State stateCollectAsStateWithLifecycle5 = FlowExtKt.collectAsStateWithLifecycle($viewModel.getCanUsePremiumServer(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                CacheBudget.Companion companion = CacheBudget.INSTANCE;
                CacheBudget cacheBudgetFromMb = CacheBudget.Companion.fromMb(SharedSettingsScreen$lambda$8(stateCollectAsStateWithLifecycle).getTotalCacheSizeMb());
                ServerAccessPolicy serverAccessPolicy = ServerAccessPolicy.INSTANCE;
                listAvailableSettingOptions = ServerAccessPolicy.availableSettingOptions(((Boolean) stateCollectAsStateWithLifecycle5.getValue()).booleanValue());
                preferredServer = SharedSettingsScreen$lambda$8(stateCollectAsStateWithLifecycle).getPreferredServer();
                if (listAvailableSettingOptions.contains(preferredServer)) {
                    str = preferredServer;
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                Modifier modifierSystemBarsPadding = WindowInsetsPadding_skikoKt.systemBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null));
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSystemBarsPadding);
                constructor = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer, Integer.valueOf(iHashCode), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                ComposableSingletons$SettingsScreenKt composableSingletons$SettingsScreenKt = ComposableSingletons$SettingsScreenKt.INSTANCE;
                AppBarKt.TopAppBar-gNPyAyM(ComposableSingletons$SettingsScreenKt.f112lambda$130822051, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-998749413, true, (v1, v2) -> {
                    return SharedSettingsScreen$lambda$11$0(r4, v1, v2);
                }, composerStartRestartGroup, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), 0L, Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, composerStartRestartGroup, 1576320, 50), (TopAppBarScrollBehavior) null, (PaddingValues) null, composerStartRestartGroup, 390, 442);
                Modifier modifierVerticalScrollWithKeyboard = KeyboardScrollKt.verticalScrollWithKeyboard(WindowInsetsPadding_skikoKt.navigationBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null)), false, null, false, composerStartRestartGroup, 0, 7);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierVerticalScrollWithKeyboard);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
                Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Updater.set-impl(composer2, Integer.valueOf(iHashCode2), ComposeUiNode.Companion.getSetCompositeKeyHash());
                Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
                Updater.set-impl(composer2, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                boolean z8 = z6;
                SettingsSection("Reproductor", PlayCircleKt.getPlayCircle(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-2120726948, true, (v3, v4, v5) -> {
                    return SharedSettingsScreen$lambda$11$1$0(r4, r5, r6, v3, v4, v5);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 390);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composerStartRestartGroup, 384, 3);
                SettingsSection("Preferencias", TuneKt.getTune(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-261482861, true, (v4, v5, v6) -> {
                    return SharedSettingsScreen$lambda$11$1$1(r4, r5, r6, r7, v4, v5, v6);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 390);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composerStartRestartGroup, 384, 3);
                composerStartRestartGroup.startReplaceGroup(429841387);
                composerStartRestartGroup.endReplaceGroup();
                SettingsSection("Red", WifiKt.getWifi(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(1686247572, true, (v2, v3, v4) -> {
                    return SharedSettingsScreen$lambda$11$1$3(r4, r5, v2, v3, v4);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 390);
                if (((Boolean) composerStartRestartGroup.consume(SeasonalBrandingKt.getLocalChristmasSeason())).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(431215741);
                    DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composerStartRestartGroup, 384, 3);
                    SettingsSection("Temporada navideña", AcUnitKt.getAcUnit(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-683881938, true, (v2, v3, v4) -> {
                        return SharedSettingsScreen$lambda$11$1$4(r4, r5, v2, v3, v4);
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 390);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(432613035);
                    composerStartRestartGroup.endReplaceGroup();
                }
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composerStartRestartGroup, 384, 3);
                SettingsSection("Caché y almacenamiento", StorageKt.getStorage(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-660989291, true, (v7, v8, v9) -> {
                    return SharedSettingsScreen$lambda$11$1$5(r4, r5, r6, r7, r8, r9, r10, v7, v8, v9);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 390);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composerStartRestartGroup, 384, 3);
                TextKt.Text-Nvy7gAk("Versión " + $viewModel.getAppVersion(), PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 25008, 0, 262120);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), composerStartRestartGroup, 6);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endNode();
                if (ComposerKt.isTraceInProgress()) {
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                boolean z9 = z6;
                scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                    return SharedSettingsScreen$lambda$12(r1, r2, r3, r4, r5, v5, v6);
                });
            }
            return Unit.INSTANCE;
        }
        i = i3;
        i2 = 384;
        i3 = i | i2;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (($$default & 4) != 0) {
                z6 = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-731009109, i3, -1, "com.darkdeveloper.kawaiianimes.ui.settings.SharedSettingsScreen (SettingsScreen.kt:94)");
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                obj = mutableStateMutableStateOf$default2;
            } else {
                obj = objRememberedValue;
            }
            state = (MutableState) obj;
            State stateCollectAsStateWithLifecycle6 = FlowExtKt.collectAsStateWithLifecycle($viewModel.getCacheUsage(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle7 = FlowExtKt.collectAsStateWithLifecycle($viewModel.getCacheBusy(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle8 = FlowExtKt.collectAsStateWithLifecycle($viewModel.getCacheMessage(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            settingsViewModel = $viewModel;
            if ((i3 & 112) != 32) {
                z2 = true;
            } else {
                z2 = true;
            }
            z3 = z2;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z3) {
                SettingsScreenKt$SharedSettingsScreen$1$1 settingsScreenKt$SharedSettingsScreen$1$2 = new SettingsScreenKt$SharedSettingsScreen$1$1($viewModel, null);
                settingsViewModel = settingsViewModel;
                composerStartRestartGroup.updateRememberedValue(settingsScreenKt$SharedSettingsScreen$1$2);
                obj2 = settingsScreenKt$SharedSettingsScreen$1$2;
            } else {
                SettingsScreenKt$SharedSettingsScreen$1$1 settingsScreenKt$SharedSettingsScreen$1$3 = new SettingsScreenKt$SharedSettingsScreen$1$1($viewModel, null);
                settingsViewModel = settingsViewModel;
                composerStartRestartGroup.updateRememberedValue(settingsScreenKt$SharedSettingsScreen$1$3);
                obj2 = settingsScreenKt$SharedSettingsScreen$1$3;
            }
            EffectsKt.LaunchedEffect(settingsViewModel, (Function2) obj2, composerStartRestartGroup, SettingsViewModel.$stable | (14 & (i3 >> 3)));
            bool = (Boolean) state.getValue();
            if (bool == null) {
                composerStartRestartGroup.startReplaceGroup(-2007655783);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2007655782);
                zBooleanValue = bool.booleanValue();
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    Function0 function3 = () -> {
                        return SharedSettingsScreen$lambda$7$0$0(r0);
                    };
                    zBooleanValue = zBooleanValue;
                    composerStartRestartGroup.updateRememberedValue(function3);
                    obj3 = function3;
                } else {
                    obj3 = objRememberedValue2;
                }
                function0 = (Function0) obj3;
                boolean zChanged2 = composerStartRestartGroup.changed(zBooleanValue);
                if ((i3 & 112) != 32) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                z5 = zChanged2 | z4;
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    boolean z10 = zBooleanValue;
                    Function0 function4 = () -> {
                        return SharedSettingsScreen$lambda$7$1$0(r0, r1, r2);
                    };
                    zBooleanValue = z10;
                    function0 = function0;
                    composerStartRestartGroup.updateRememberedValue(function4);
                    obj4 = function4;
                } else {
                    boolean z11 = zBooleanValue;
                    Function0 function5 = () -> {
                        return SharedSettingsScreen$lambda$7$1$0(r0, r1, r2);
                    };
                    zBooleanValue = z11;
                    function0 = function0;
                    composerStartRestartGroup.updateRememberedValue(function5);
                    obj4 = function5;
                }
                CacheClearDialogKt.CacheClearDialog(zBooleanValue, function0, (Function0) obj4, composerStartRestartGroup, 48);
                Unit unit3 = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle($viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle9 = FlowExtKt.collectAsStateWithLifecycle($viewModel.getCanUsePremiumServer(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            CacheBudget.Companion companion2 = CacheBudget.INSTANCE;
            CacheBudget cacheBudgetFromMb2 = CacheBudget.Companion.fromMb(SharedSettingsScreen$lambda$8(stateCollectAsStateWithLifecycle).getTotalCacheSizeMb());
            ServerAccessPolicy serverAccessPolicy2 = ServerAccessPolicy.INSTANCE;
            listAvailableSettingOptions = ServerAccessPolicy.availableSettingOptions(((Boolean) stateCollectAsStateWithLifecycle9.getValue()).booleanValue());
            preferredServer = SharedSettingsScreen$lambda$8(stateCollectAsStateWithLifecycle).getPreferredServer();
            if (listAvailableSettingOptions.contains(preferredServer)) {
                str = preferredServer;
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            String str3 = str;
            Modifier modifierSystemBarsPadding2 = WindowInsetsPadding_skikoKt.systemBarsPadding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null));
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSystemBarsPadding2);
            constructor = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer3, Integer.valueOf(iHashCode3), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer3, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            ComposableSingletons$SettingsScreenKt composableSingletons$SettingsScreenKt2 = ComposableSingletons$SettingsScreenKt.INSTANCE;
            AppBarKt.TopAppBar-gNPyAyM(ComposableSingletons$SettingsScreenKt.f112lambda$130822051, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-998749413, true, (v1, v2) -> {
                return SharedSettingsScreen$lambda$11$0(r4, v1, v2);
            }, composerStartRestartGroup, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-5tl4gsc(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground-0d7_KjU(), 0L, Color.Companion.getWhite-0d7_KjU(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, composerStartRestartGroup, 1576320, 50), (TopAppBarScrollBehavior) null, (PaddingValues) null, composerStartRestartGroup, 390, 442);
            Modifier modifierVerticalScrollWithKeyboard2 = KeyboardScrollKt.verticalScrollWithKeyboard(WindowInsetsPadding_skikoKt.navigationBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null)), false, null, false, composerStartRestartGroup, 0, 7);
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierVerticalScrollWithKeyboard2);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer4 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(composer4, Integer.valueOf(iHashCode4), ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(composer4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(composer4, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            boolean z12 = z6;
            SettingsSection("Reproductor", PlayCircleKt.getPlayCircle(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-2120726948, true, (v3, v4, v5) -> {
                return SharedSettingsScreen$lambda$11$1$0(r4, r5, r6, v3, v4, v5);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 390);
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composerStartRestartGroup, 384, 3);
            SettingsSection("Preferencias", TuneKt.getTune(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-261482861, true, (v4, v5, v6) -> {
                return SharedSettingsScreen$lambda$11$1$1(r4, r5, r6, r7, v4, v5, v6);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 390);
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composerStartRestartGroup, 384, 3);
            composerStartRestartGroup.startReplaceGroup(429841387);
            composerStartRestartGroup.endReplaceGroup();
            SettingsSection("Red", WifiKt.getWifi(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(1686247572, true, (v2, v3, v4) -> {
                return SharedSettingsScreen$lambda$11$1$3(r4, r5, v2, v3, v4);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 390);
            if (((Boolean) composerStartRestartGroup.consume(SeasonalBrandingKt.getLocalChristmasSeason())).booleanValue()) {
                composerStartRestartGroup.startReplaceGroup(431215741);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composerStartRestartGroup, 384, 3);
                SettingsSection("Temporada navideña", AcUnitKt.getAcUnit(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-683881938, true, (v2, v3, v4) -> {
                    return SharedSettingsScreen$lambda$11$1$4(r4, r5, v2, v3, v4);
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 390);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(432613035);
                composerStartRestartGroup.endReplaceGroup();
            }
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composerStartRestartGroup, 384, 3);
            SettingsSection("Caché y almacenamiento", StorageKt.getStorage(Icons.INSTANCE.getDefault()), ComposableLambdaKt.rememberComposableLambda(-660989291, true, (v7, v8, v9) -> {
                return SharedSettingsScreen$lambda$11$1$5(r4, r5, r6, r7, r8, r9, r10, v7, v8, v9);
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 390);
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composerStartRestartGroup, 384, 3);
            TextKt.Text-Nvy7gAk("Versión " + $viewModel.getAppVersion(), PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (TextAutoSize) null, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composerStartRestartGroup, 25008, 0, 262120);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), composerStartRestartGroup, 6);
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            boolean z13 = z6;
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return SharedSettingsScreen$lambda$12(r1, r2, r3, r4, r5, v5, v6);
            });
        }
        return Unit.INSTANCE;
    }
}
