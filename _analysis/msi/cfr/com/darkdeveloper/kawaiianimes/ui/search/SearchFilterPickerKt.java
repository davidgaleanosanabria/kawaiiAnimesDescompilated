/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.Composable
 *  androidx.compose.runtime.ComposableTarget
 *  androidx.compose.runtime.Composer
 *  androidx.compose.runtime.ComposerKt
 *  androidx.compose.runtime.RecomposeScopeImplKt
 *  androidx.compose.runtime.ScopeUpdateScope
 *  androidx.compose.runtime.internal.FunctionKeyMeta
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.search;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.darkdeveloper.kawaiianimes.ui.components.OptionPickerContent;
import com.darkdeveloper.kawaiianimes.ui.components.OptionPickerModalKt;
import com.darkdeveloper.kawaiianimes.ui.search.FilterOption;
import com.darkdeveloper.kawaiianimes.ui.search.PickerState;
import com.darkdeveloper.kawaiianimes.ui.search.SearchFilters;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u00a2\u0006\u0002\u0010\f\u00a8\u0006\u0011"}, d2={"SearchFilterPicker", "", "picker", "Lcom/darkdeveloper/kawaiianimes/ui/search/PickerState;", "selected", "", "", "onPick", "Lkotlin/Function1;", "", "onDismiss", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/search/PickerState;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nSearchFilterPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchFilterPicker.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchFilterPickerKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,33:1\n1745#2:34\n1820#2,3:35\n777#2:38\n873#2,2:39\n*S KotlinDebug\n*F\n+ 1 SearchFilterPicker.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchFilterPickerKt\n*L\n22#1:34\n22#1:35,3\n23#1:38\n23#1:39,2\n*E\n"})
public final class SearchFilterPickerKt {
    /*
     * WARNING - void declaration
     */
    @Composable
    @ComposableTarget(applier="androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key=-1637118268, startOffset=455, endOffset=1170)
    public static final void SearchFilterPicker(PickerState picker, Set<String> selected, Function1<? super Integer, Unit> onPick, Function0<Unit> onDismiss, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(selected, (String)"selected");
        Intrinsics.checkNotNullParameter(onPick, (String)"onPick");
        Intrinsics.checkNotNullParameter(onDismiss, (String)"onDismiss");
        $composer = $composer.startRestartGroup(-1637118268);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed((Object)picker) ? 4 : 2;
        }
        if (($changed & 0x30) == 0) {
            $dirty |= (($changed & 0x40) == 0 ? $composer.changed(selected) : $composer.changedInstance(selected)) ? 32 : 16;
        }
        if (($changed & 0x180) == 0) {
            $dirty |= $composer.changedInstance(onPick) ? 256 : 128;
        }
        if (($changed & 0xC00) == 0) {
            $dirty |= $composer.changedInstance(onDismiss) ? 2048 : 1024;
        }
        if ($composer.shouldExecute(($dirty & 0x493) != 1170, $dirty & 1)) {
            OptionPickerContent optionPickerContent;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart((int)-1637118268, (int)$dirty, (int)-1, (String)"com.darkdeveloper.kawaiianimes.ui.search.SearchFilterPicker (SearchFilterPicker.kt:16)");
            }
            PickerState pickerState = picker;
            if (pickerState != null) {
                void $this$filterTo$iv$iv;
                void $this$filter$iv;
                Collection collection;
                Iterator $this$mapTo$iv$iv;
                void $this$map$iv;
                PickerState state2 = pickerState;
                List<FilterOption> options = SearchFilters.options(state2.getKind());
                Iterable iterable = options;
                Object object = state2.getKind().getLabel();
                Object object2 = $this$map$iv;
                Iterable destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                while ($this$mapTo$iv$iv.hasNext()) {
                    void it;
                    Object item$iv$iv = $this$mapTo$iv$iv.next();
                    FilterOption filterOption = (FilterOption)item$iv$iv;
                    collection = destination$iv$iv;
                    collection.add(it.getLabel());
                }
                destination$iv$iv = (Iterable)CollectionsKt.getIndices((Collection)options);
                collection = (List)destination$iv$iv;
                $this$mapTo$iv$iv = $this$filter$iv;
                destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    int index = ((Number)element$iv$iv).intValue();
                    String id = options.get(index).getId();
                    if (!(Intrinsics.areEqual((Object)id, (Object)"") && !state2.getKind().getMulti() ? selected.isEmpty() : selected.contains(id))) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                List list = (List)destination$iv$iv;
                String string2 = object;
                boolean bl = state2.getKind().getMulti();
                int n = state2.getCursor();
                iterable = CollectionsKt.toSet((Iterable)list);
                object = collection;
                object2 = string2;
                optionPickerContent = new OptionPickerContent((String)object2, (List<String>)object, (Set<Integer>)iterable, n, bl);
            } else {
                optionPickerContent = null;
            }
            OptionPickerContent optionPickerContent2 = optionPickerContent;
            OptionPickerModalKt.OptionPickerModal(optionPickerContent, onPick, onDismiss, $composer, OptionPickerContent.$stable | 0x70 & $dirty >> 3 | 0x380 & $dirty >> 3);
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
            PickerState pickerState;
            scopeUpdateScope.updateScope((arg_0, arg_1) -> SearchFilterPickerKt.SearchFilterPicker$lambda$1(pickerState, (Set)var1_1, (Function1)var2_2, (Function0)var3_3, $changed, arg_0, arg_1));
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit SearchFilterPicker$lambda$1(PickerState $picker, Set $selected, Function1 $onPick, Function0 $onDismiss, int $$changed, Composer $composer, int $force) {
        void var3_3;
        void var2_2;
        void var1_1;
        SearchFilterPickerKt.SearchFilterPicker($picker, (Set<String>)var1_1, (Function1<? super Integer, Unit>)var2_2, (Function0<Unit>)var3_3, $composer, RecomposeScopeImplKt.updateChangedFlags((int)($$changed | 1)));
        return Unit.INSTANCE;
    }
}

