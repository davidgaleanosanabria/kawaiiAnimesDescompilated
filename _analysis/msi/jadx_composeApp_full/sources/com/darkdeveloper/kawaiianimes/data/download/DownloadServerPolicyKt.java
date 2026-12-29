package com.darkdeveloper.kawaiianimes.data.download;

import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DownloadServerPolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/DownloadServerPolicyKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\u001a0\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¨\u0006\b"}, d2 = {"orderDownloadServers", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;", "servers", "preferredServer", "", "failedServers", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension({"SMAP\nDownloadServerPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadServerPolicy.kt\ncom/darkdeveloper/kawaiianimes/data/download/DownloadServerPolicyKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1239#2:28\n832#2:29\n862#2:30\n2091#2,3:31\n863#2:34\n1#3:35\n*S KotlinDebug\n*F\n+ 1 DownloadServerPolicy.kt\ncom/darkdeveloper/kawaiianimes/data/download/DownloadServerPolicyKt\n*L\n18#1:28\n22#1:29\n22#1:30\n23#1:31,3\n22#1:34\n*E\n"})
public final class DownloadServerPolicyKt {
    public static final List<ServerPlayer> orderDownloadServers(List<ServerPlayer> list, final String preferredServer, Set<String> set) {
        Iterable iterableSortedWith;
        boolean z;
        Intrinsics.checkNotNullParameter(list, "servers");
        Intrinsics.checkNotNullParameter(preferredServer, "preferredServer");
        Intrinsics.checkNotNullParameter(set, "failedServers");
        if (StringsKt.isBlank(preferredServer)) {
            iterableSortedWith = list;
        } else {
            iterableSortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.darkdeveloper.kawaiianimes.data.download.DownloadServerPolicyKt$orderDownloadServers$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    ServerPlayer it = (ServerPlayer) t;
                    return ComparisonsKt.compareValues(Boolean.valueOf(StringsKt.equals(((ServerPlayer) t2).getServerName(), preferredServer, true)), Boolean.valueOf(StringsKt.equals(it.getServerName(), preferredServer, true)));
                }
            });
        }
        Iterable iterable = iterableSortedWith;
        Iterable $this$filterNotTo$iv$iv = iterableSortedWith;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
            ServerPlayer candidate = (ServerPlayer) element$iv$iv;
            Set<String> $this$any$iv = set;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (StringsKt.equals((String) it.next(), candidate.getServerName(), true)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (!z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        ArrayList arrayList = (List) destination$iv$iv;
        return (List) (arrayList.isEmpty() ? iterable : arrayList);
    }
}
