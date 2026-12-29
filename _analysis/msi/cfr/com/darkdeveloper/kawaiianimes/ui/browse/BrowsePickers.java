/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.browse;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeFilters;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeListLogic;
import com.darkdeveloper.kawaiianimes.ui.browse.AnimeSort;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowseChoices;
import com.darkdeveloper.kawaiianimes.ui.browse.BrowsePicker;
import com.darkdeveloper.kawaiianimes.ui.components.OptionPickerContent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ&\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowsePickers;", "", "<init>", "()V", "SORT", "", "TYPE", "STATUS", "YEAR", "title", "", "control", "options", "", "choices", "Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowseChoices;", "selectedIndex", "filters", "Lcom/darkdeveloper/kawaiianimes/ui/browse/AnimeFilters;", "apply", "index", "content", "Lcom/darkdeveloper/kawaiianimes/ui/components/OptionPickerContent;", "picker", "Lcom/darkdeveloper/kawaiianimes/ui/browse/BrowsePicker;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nBrowsePickers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrowsePickers.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/BrowsePickers\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1745#2:59\n1820#2,3:60\n1745#2:63\n1820#2,3:64\n1745#2:67\n1820#2,3:68\n1745#2:71\n1820#2,3:72\n1#3:75\n*S KotlinDebug\n*F\n+ 1 BrowsePickers.kt\ncom/darkdeveloper/kawaiianimes/ui/browse/BrowsePickers\n*L\n30#1:59\n30#1:60,3\n31#1:63\n31#1:64,3\n32#1:67\n32#1:68,3\n33#1:71\n33#1:72,3\n*E\n"})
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
            case 1: {
                return "Ordenar por";
            }
            case 2: {
                return "Tipo";
            }
            case 3: {
                return "Estado";
            }
        }
        return "A\u00f1o";
    }

    /*
     * WARNING - void declaration
     */
    public static List<String> options(int control, BrowseChoices choices) {
        void var0_4;
        Iterator iterator;
        Iterator $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)choices, (String)"choices");
        switch (control) {
            case 1: {
                Iterable $this$map$iv = ((BrowseChoices)choices).getSorts();
                choices = $this$map$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                while ($this$mapTo$iv$iv.hasNext()) {
                    Object item$iv$iv = $this$mapTo$iv$iv.next();
                    AnimeSort it = (AnimeSort)((Object)item$iv$iv);
                    Collection collection = destination$iv$iv;
                    collection.add(it.getLabel());
                }
                return (List)destination$iv$iv;
            }
            case 2: {
                Iterable $this$map$iv = ((BrowseChoices)((Object)$this$mapTo$iv$iv)).getTypes();
                $this$mapTo$iv$iv = $this$map$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                while ($this$mapTo$iv$iv.hasNext()) {
                    Object item$iv$iv = $this$mapTo$iv$iv.next();
                    AnimeType it = (AnimeType)((Object)item$iv$iv);
                    Collection collection = destination$iv$iv;
                    collection.add(AnimeListLogic.typeLabel(it));
                }
                return (List)destination$iv$iv;
            }
            case 3: {
                Iterable $this$map$iv = ((BrowseChoices)((Object)$this$mapTo$iv$iv)).getStatuses();
                $this$mapTo$iv$iv = $this$map$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                while ($this$mapTo$iv$iv.hasNext()) {
                    Object item$iv$iv = $this$mapTo$iv$iv.next();
                    AnimeStatus it = (AnimeStatus)((Object)item$iv$iv);
                    Collection collection = destination$iv$iv;
                    collection.add(AnimeListLogic.statusLabel(it));
                }
                return (List)destination$iv$iv;
            }
        }
        Iterable $this$map$iv = ((BrowseChoices)((Object)$this$mapTo$iv$iv)).getYears();
        $this$mapTo$iv$iv = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void var2_9;
            Object item$iv$iv = iterator.next();
            String it = (String)item$iv$iv;
            Collection collection = destination$iv$iv;
            String string2 = var2_9;
            if (string2 == null) {
                string2 = "Todos";
            }
            collection.add(string2);
        }
        return (List)var0_4;
    }

    public static int selectedIndex(int control, AnimeFilters filters, BrowseChoices choices) {
        int n;
        Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
        Intrinsics.checkNotNullParameter((Object)choices, (String)"choices");
        return RangesKt.coerceAtLeast((int)(switch (n) {
            case 1 -> choices.getSorts().indexOf((Object)filters.getSort());
            case 2 -> choices.getTypes().indexOf((Object)filters.getType());
            case 3 -> choices.getStatuses().indexOf((Object)filters.getStatus());
            default -> {
                void var1_1;
                void var2_2;
                yield var2_2.getYears().indexOf(var1_1.getYear());
            }
        }), (int)0);
    }

    /*
     * WARNING - void declaration
     */
    public static AnimeFilters apply(int control, int index, AnimeFilters filters, BrowseChoices choices) {
        Object object;
        block8: {
            void var2_3;
            Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
            Intrinsics.checkNotNullParameter((Object)choices, (String)"choices");
            switch (control) {
                case 1: {
                    void var0_1;
                    object = (AnimeSort)((Object)CollectionsKt.getOrNull(choices.getSorts(), (int)index));
                    if (object == null) break;
                    AnimeSort it = object;
                    object = AnimeFilters.copy$default$64533c1a(filters, null, (AnimeSort)var0_1, null, null, null, 29);
                    if (object == null) {
                        break;
                    }
                    break block8;
                }
                case 2: {
                    boolean bl = index >= 0 ? index < ((Collection)choices.getTypes()).size() : false;
                    if (bl) {
                        return AnimeFilters.copy$default$64533c1a(filters, null, null, choices.getTypes().get(index), null, null, 27);
                    }
                    return filters;
                }
                case 3: {
                    boolean bl = index >= 0 ? index < ((Collection)choices.getStatuses()).size() : false;
                    if (bl) {
                        return AnimeFilters.copy$default$64533c1a(filters, null, null, null, choices.getStatuses().get(index), null, 23);
                    }
                    return filters;
                }
                default: {
                    void var1_2;
                    void var3_4;
                    boolean bl = index >= 0 ? index < ((Collection)choices.getYears()).size() : false;
                    if (!bl) break;
                    return AnimeFilters.copy$default$64533c1a(filters, null, null, null, null, var3_4.getYears().get((int)var1_2), 15);
                }
            }
            object = var2_3;
        }
        return object;
    }

    /*
     * WARNING - void declaration
     */
    public final OptionPickerContent content(BrowsePicker picker, AnimeFilters filters, BrowseChoices choices) {
        void var1_1;
        void var3_3;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)picker, (String)"picker");
        Intrinsics.checkNotNullParameter((Object)filters, (String)"filters");
        Intrinsics.checkNotNullParameter((Object)choices, (String)"choices");
        return new OptionPickerContent(BrowsePickers.title(picker.getControl()), BrowsePickers.options(picker.getControl(), choices), SetsKt.setOf((Object)BrowsePickers.selectedIndex(picker.getControl(), (AnimeFilters)var2_2, (BrowseChoices)var3_3)), var1_1.getCursor(), false);
    }
}

