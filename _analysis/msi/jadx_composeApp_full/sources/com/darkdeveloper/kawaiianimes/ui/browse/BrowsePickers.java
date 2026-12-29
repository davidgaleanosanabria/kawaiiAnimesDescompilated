package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.ui.components.OptionPickerContent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BrowsePickers.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/browse/BrowsePickers.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ&\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowsePickers;", "", "<init>", "()V", "SORT", "", "TYPE", "STATUS", "YEAR", "title", "", "control", "options", "", "choices", "Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseChoices;", "selectedIndex", "filters", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeFilters;", "apply", "index", "content", "Lcom/darkdeveloper/kawaiianimes/ui/components/OptionPickerContent;", "picker", "Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowsePicker;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nBrowsePickers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrowsePickers.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/BrowsePickers\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1745#2:59\n1820#2,3:60\n1745#2:63\n1820#2,3:64\n1745#2:67\n1820#2,3:68\n1745#2:71\n1820#2,3:72\n1#3:75\n*S KotlinDebug\n*F\n+ 1 BrowsePickers.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/BrowsePickers\n*L\n30#1:59\n30#1:60,3\n31#1:63\n31#1:64,3\n32#1:67\n32#1:68,3\n33#1:71\n33#1:72,3\n*E\n"})
public final class BrowsePickers {
    public static final BrowsePickers INSTANCE = new BrowsePickers();
    private static final int SORT = 1;
    private static final int TYPE = 2;
    private static final int STATUS = 3;
    private static final int YEAR = 4;

    @JvmField
    private static int $stable;

    private BrowsePickers() {
    }

    public static String title(int control) {
        switch (control) {
            case 1:
                return "Ordenar por";
            case 2:
                return "Tipo";
            case 3:
                return "Estado";
            default:
                return "Año";
        }
    }

    public static List<String> options(int control, BrowseChoices choices) {
        Intrinsics.checkNotNullParameter(choices, "choices");
        switch (control) {
            case 1:
                Iterable $this$map$iv = choices.getSorts();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    AnimeSort it = (AnimeSort) item$iv$iv;
                    destination$iv$iv.add(it.getLabel());
                }
                return (List) destination$iv$iv;
            case 2:
                Iterable $this$map$iv2 = choices.getTypes();
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                for (Object item$iv$iv2 : $this$map$iv2) {
                    AnimeType it2 = (AnimeType) item$iv$iv2;
                    AnimeListLogic animeListLogic = AnimeListLogic.INSTANCE;
                    destination$iv$iv2.add(AnimeListLogic.typeLabel(it2));
                }
                return (List) destination$iv$iv2;
            case 3:
                Iterable $this$map$iv3 = choices.getStatuses();
                Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                for (Object item$iv$iv3 : $this$map$iv3) {
                    AnimeStatus it3 = (AnimeStatus) item$iv$iv3;
                    AnimeListLogic animeListLogic2 = AnimeListLogic.INSTANCE;
                    destination$iv$iv3.add(AnimeListLogic.statusLabel(it3));
                }
                return (List) destination$iv$iv3;
            default:
                Iterable $this$map$iv4 = choices.getYears();
                Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                for (Object item$iv$iv4 : $this$map$iv4) {
                    String it4 = (String) item$iv$iv4;
                    String str = it4;
                    if (str == null) {
                        str = "Todos";
                    }
                    destination$iv$iv4.add(str);
                }
                return (List) destination$iv$iv4;
        }
    }

    public static int selectedIndex(int control, AnimeFilters filters, BrowseChoices choices) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(choices, "choices");
        switch (control) {
            case 1:
                iIndexOf = choices.getSorts().indexOf(filters.getSort());
                break;
            case 2:
                iIndexOf = choices.getTypes().indexOf(filters.getType());
                break;
            case 3:
                iIndexOf = choices.getStatuses().indexOf(filters.getStatus());
                break;
            default:
                iIndexOf = choices.getYears().indexOf(filters.getYear());
                break;
        }
        return RangesKt.coerceAtLeast(iIndexOf, 0);
    }

    public static AnimeFilters apply(int control, int index, AnimeFilters filters, BrowseChoices choices) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(choices, "choices");
        switch (control) {
            case 1:
                AnimeSort it = (AnimeSort) CollectionsKt.getOrNull(choices.getSorts(), index);
                if (it != null) {
                    AnimeFilters animeFiltersCopy$default$64533c1a = AnimeFilters.copy$default$64533c1a(filters, null, it, null, null, null, 29);
                    if (animeFiltersCopy$default$64533c1a != null) {
                        return animeFiltersCopy$default$64533c1a;
                    }
                }
                break;
            case 2:
                boolean z = index >= 0 && index < choices.getTypes().size();
                return z ? AnimeFilters.copy$default$64533c1a(filters, null, null, choices.getTypes().get(index), null, null, 27) : filters;
            case 3:
                boolean z2 = index >= 0 && index < choices.getStatuses().size();
                return z2 ? AnimeFilters.copy$default$64533c1a(filters, null, null, null, choices.getStatuses().get(index), null, 23) : filters;
            default:
                boolean z3 = index >= 0 && index < choices.getYears().size();
                if (z3) {
                    return AnimeFilters.copy$default$64533c1a(filters, null, null, null, null, choices.getYears().get(index), 15);
                }
                break;
        }
        return filters;
    }

    public final OptionPickerContent content(BrowsePicker picker, AnimeFilters filters, BrowseChoices choices) {
        Intrinsics.checkNotNullParameter(picker, "picker");
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(choices, "choices");
        return new OptionPickerContent(title(picker.getControl()), options(picker.getControl(), choices), SetsKt.setOf(Integer.valueOf(selectedIndex(picker.getControl(), filters, choices))), picker.getCursor(), false);
    }
}
