/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.download;

import com.darkdeveloper.kawaiianimes.domain.model.ServerPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\u001a0\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00a8\u0006\b"}, d2={"orderDownloadServers", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/ServerPlayer;", "servers", "preferredServer", "", "failedServers", "", "KawaiiAnimesKMP:composeApp"})
@SourceDebugExtension(value={"SMAP\nDownloadServerPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadServerPolicy.kt\ncom/darkdeveloper/kawaiianimes/data/download/DownloadServerPolicyKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1239#2:28\n832#2:29\n862#2:30\n2091#2,3:31\n863#2:34\n1#3:35\n*S KotlinDebug\n*F\n+ 1 DownloadServerPolicy.kt\ncom/darkdeveloper/kawaiianimes/data/download/DownloadServerPolicyKt\n*L\n18#1:28\n22#1:29\n22#1:30\n23#1:31,3\n22#1:34\n*E\n"})
public final class DownloadServerPolicyKt {
    public static final List<ServerPlayer> orderDownloadServers(List<ServerPlayer> servers, String preferredServer, Set<String> failedServers) {
        List<ServerPlayer> list;
        Object object;
        Iterable iterable;
        List list2;
        Intrinsics.checkNotNullParameter(servers, (String)"servers");
        Intrinsics.checkNotNullParameter((Object)preferredServer, (String)"preferredServer");
        Intrinsics.checkNotNullParameter(failedServers, (String)"failedServers");
        if (StringsKt.isBlank((CharSequence)((CharSequence)preferredServer))) {
            list2 = servers;
        } else {
            iterable = servers;
            list2 = CollectionsKt.sortedWith((Iterable)iterable, (Comparator)new Comparator((String)preferredServer){
                private /* synthetic */ String $preferredServer$inlined;
                {
                    this.$preferredServer$inlined = string2;
                }

                /*
                 * WARNING - void declaration
                 */
                public final int compare(T a, T b) {
                    void var2_2;
                    Comparable comparable;
                    b = (ServerPlayer)b;
                    ServerPlayer it = (ServerPlayer)((Object)comparable);
                    comparable = Boolean.valueOf(StringsKt.equals((String)((ServerPlayer)b).getServerName(), (String)this.$preferredServer$inlined, (boolean)true));
                    return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Boolean.valueOf(StringsKt.equals((String)var2_2.getServerName(), (String)this.$preferredServer$inlined, (boolean)true)));
                }
            });
        }
        List<ServerPlayer> ordered = list2;
        preferredServer = list2;
        Collection destination$iv$iv = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            boolean bl;
            Object element$iv$iv = object.next();
            ServerPlayer candidate2 = (ServerPlayer)element$iv$iv;
            Iterable $this$any$iv = failedServers;
            if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
                for (Object object2 : $this$any$iv) {
                    if (!StringsKt.equals((String)(object2 = (String)object2), (String)candidate2.getServerName(), (boolean)true)) continue;
                    bl = true;
                    break;
                }
            } else {
                bl = false;
            }
            if (bl) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        object = (Collection)(iterable = (List)iterable);
        return (List)(object.isEmpty() ? list : object);
    }
}

