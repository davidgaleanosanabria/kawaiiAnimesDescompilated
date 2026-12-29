package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.DownloadKt;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RailModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/RailItems.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fÊ\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailItems;", "", "<init>", "()V", "build", "", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/RailItem;", "tabs", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppTab;", "label", "Lkotlin/Function1;", "", "premium", "", "activity", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/DownloadActivity;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nRailModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RailModel.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/RailItems\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1745#2:59\n1820#2,3:60\n363#2,7:63\n1#3:70\n*S KotlinDebug\n*F\n+ 1 RailModel.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/RailItems\n*L\n46#1:59\n46#1:60,3\n54#1:63,7\n*E\n"})
public final class RailItems {
    public static final RailItems INSTANCE = new RailItems();

    @JvmField
    private static int $stable;

    private RailItems() {
    }

    public static List<RailItem> build(List<? extends AppTab> tabs, Function1<? super AppTab, String> label, boolean premium, DownloadActivity activity) {
        int i;
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(activity, "activity");
        List<? extends AppTab> $this$map$iv = tabs;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AppTab it = (AppTab) item$iv$iv;
            destination$iv$iv.add(new RailItem(it.getId(), it.getIcon(), (String) label.invoke(it), null, 8));
        }
        List base = (List) destination$iv$iv;
        if (!premium && activity.getTotal() == 0) {
            return base;
        }
        RailItem downloads = new RailItem("downloads", DownloadKt.getDownload(Icons.Rounded.INSTANCE), "Descargas", activity.getBadge());
        int index$iv = 0;
        Iterator it2 = base.iterator();
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(((RailItem) it2.next()).getId(), AppTab.PROFILE.getId())) {
                i = index$iv;
                break;
            }
            index$iv++;
        }
        Integer numValueOf = Integer.valueOf(i);
        Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
        int insertAt = num != null ? num.intValue() : base.size();
        return CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.take(base, insertAt), downloads), CollectionsKt.drop(base, insertAt));
    }
}
