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
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SearchFilterPicker.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/search/SearchFilterPickerKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0001b\u0002\b\rb\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\f¨\u0006\u0011"}, d2 = {"SearchFilterPicker", "", "picker", "Lcom/darkdeveloper/kawaiianimes/ui/search/PickerState;", "selected", "", "", "onPick", "Lkotlin/Function1;", "", "onDismiss", "Lkotlin/Function0;", "(Lcom/darkdeveloper/kawaiianimes/ui/search/PickerState;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nSearchFilterPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchFilterPicker.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchFilterPickerKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,33:1\n1745#2:34\n1820#2,3:35\n777#2:38\n873#2,2:39\n*S KotlinDebug\n*F\n+ 1 SearchFilterPicker.kt\ncom/darkdeveloper/kawaiianimes/ui/search/SearchFilterPickerKt\n*L\n22#1:34\n22#1:35,3\n23#1:38\n23#1:39,2\n*E\n"})
public final class SearchFilterPickerKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final Unit SearchFilterPicker$lambda$1(PickerState $picker, Set $selected, Function1 $onPick, Function0 $onDismiss, int $$changed, Composer $composer, int $force) throws NoWhenBranchMatchedException {
        SearchFilterPicker($picker, $selected, $onPick, $onDismiss, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @FunctionKeyMeta(key = -1637118268, startOffset = 455, endOffset = 1170)
    @Composable
    public static final void SearchFilterPicker(PickerState picker, Set<String> set, Function1<? super Integer, Unit> function1, Function0<Unit> function0, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
        OptionPickerContent optionPickerContent;
        Intrinsics.checkNotNullParameter(set, "selected");
        Intrinsics.checkNotNullParameter(function1, "onPick");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-1637118268);
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(picker) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= ($changed & 64) == 0 ? $composer2.changed(set) : $composer2.changedInstance(set) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (!$composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1637118268, $dirty, -1, "com.darkdeveloper.kawaiianimes.ui.search.SearchFilterPicker (SearchFilterPicker.kt:16)");
            }
            if (picker != null) {
                SearchFilters searchFilters = SearchFilters.INSTANCE;
                List<FilterOption> listOptions = SearchFilters.options(picker.getKind());
                String label = picker.getKind().getLabel();
                List<FilterOption> $this$map$iv = listOptions;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    FilterOption it = (FilterOption) item$iv$iv;
                    destination$iv$iv.add(it.getLabel());
                }
                ArrayList arrayList = (List) destination$iv$iv;
                Iterable $this$filter$iv = CollectionsKt.getIndices(listOptions);
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    int index = ((Number) element$iv$iv).intValue();
                    String id = listOptions.get(index).getId();
                    if ((!Intrinsics.areEqual(id, "") || picker.getKind().getMulti()) ? set.contains(id) : set.isEmpty()) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                }
                optionPickerContent = new OptionPickerContent(label, arrayList, CollectionsKt.toSet((List) destination$iv$iv2), picker.getCursor(), picker.getKind().getMulti());
            } else {
                optionPickerContent = null;
            }
            OptionPickerModalKt.OptionPickerModal(optionPickerContent, function1, function0, $composer2, OptionPickerContent.$stable | (112 & ($dirty >> 3)) | (896 & ($dirty >> 3)));
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope((v5, v6) -> {
                return SearchFilterPicker$lambda$1(r1, r2, r3, r4, r5, v5, v6);
            });
        }
    }
}
