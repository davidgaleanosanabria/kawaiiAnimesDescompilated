/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.material.icons.Icons$Rounded
 *  androidx.compose.material.icons.rounded.DownloadKt
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.DownloadKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppTab;
import com.darkdeveloper.kawaiianimes.ui.navigation.DownloadActivity;
import com.darkdeveloper.kawaiianimes.ui.navigation.RailItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f\u00ca\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailItems;", "", "<init>", "()V", "build", "", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailItem;", "tabs", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppTab;", "label", "Lkotlin/Function1;", "", "premium", "", "activity", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nRailModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RailModel.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/RailItems\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1745#2:59\n1820#2,3:60\n363#2,7:63\n1#3:70\n*S KotlinDebug\n*F\n+ 1 RailModel.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/RailItems\n*L\n46#1:59\n46#1:60,3\n54#1:63,7\n*E\n"})
public final class RailItems {
    public static final RailItems INSTANCE = new RailItems();
    @JvmField
    private static int $stable;

    private RailItems() {
    }

    /*
     * WARNING - void declaration
     */
    public static List<RailItem> build(List<? extends AppTab> tabs, Function1<? super AppTab, String> label22, boolean premium, DownloadActivity activity) {
        void var1_2;
        Collection<RailItem> collection;
        int n;
        RailItem downloads;
        Collection<RailItem> base;
        block4: {
            void var3_4;
            void var2_3;
            Collection<RailItem> $this$mapTo$iv$iv;
            Iterable<AppTab> $this$map$iv;
            Intrinsics.checkNotNullParameter(tabs, (String)"tabs");
            Intrinsics.checkNotNullParameter((Object)label22, (String)"label");
            Intrinsics.checkNotNullParameter((Object)activity, (String)"activity");
            tabs = $this$map$iv = tabs;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, (int)10));
            for (Object t : $this$mapTo$iv$iv) {
                AppTab appTab = (AppTab)((Object)t);
                $this$mapTo$iv$iv = destination$iv$iv;
                $this$mapTo$iv$iv.add(new RailItem(appTab.getId(), appTab.getIcon(), (String)label22.invoke((Object)appTab), null, 8));
            }
            base = (List)destination$iv$iv;
            if (var2_3 == false && activity.getTotal() == 0) {
                return base;
            }
            downloads = new RailItem("downloads", DownloadKt.getDownload((Icons.Rounded)Icons.Rounded.INSTANCE), "Descargas", var3_4.getBadge());
            Collection<RailItem> $this$indexOfFirst$iv = base;
            int index$iv = 0;
            for (Object e : $this$indexOfFirst$iv) {
                label22 = (RailItem)e;
                if (Intrinsics.areEqual((Object)((RailItem)label22).getId(), (Object)AppTab.PROFILE.getId())) {
                    n = index$iv;
                    break block4;
                }
                ++index$iv;
            }
            n = -1;
        }
        Integer n2 = n;
        int label22 = ((Number)n2).intValue();
        Integer n3 = label22 >= 0 ? n2 : null;
        int insertAt = n3 != null ? n3.intValue() : base.size();
        return CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)CollectionsKt.take((Iterable)base, (int)insertAt), (Object)downloads), (Iterable)CollectionsKt.drop((Iterable)collection, (int)var1_2));
    }
}

