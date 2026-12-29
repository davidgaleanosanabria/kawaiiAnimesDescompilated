/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  androidx.navigation3.runtime.NavKey
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.navigation3.runtime.NavKey;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.ui.navigation.AnimeDetailKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.AppNavigatorKt;
import com.darkdeveloper.kawaiianimes.ui.navigation.DebugKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.LanguageSelectionKey;
import com.darkdeveloper.kawaiianimes.ui.navigation.PlayerKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u001a\u0010\u000f\u001a\u00020\t2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0011J\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\n\u00ca\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001f"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;", "", "backStack", "", "Landroidx/navigation3/runtime/NavKey;", "rootKey", "<init>", "(Ljava/util/List;Landroidx/navigation3/runtime/NavKey;)V", "isPlayerActive", "", "()Z", "resetTo", "", "key", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "containsDestination", "predicate", "Lkotlin/Function1;", "navigateTo", "navigateBack", "navigateToAnime", "animeId", "", "pushDetail", "maxDetails", "replaceTop", "replacePlayerWithEpisode", "episodeNumber", "languageCode", "", "navigateToDebug", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nAppNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppNavigator.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n2091#2,3:160\n1745#2:183\n1820#2,3:184\n1745#2:209\n1820#2,3:210\n1745#2:223\n1820#2,3:224\n391#2,7:241\n2118#2,4:248\n71#3,2:163\n73#3:174\n71#3,2:175\n73#3:188\n71#3,2:189\n73#3:200\n71#3,2:201\n73#3:214\n71#3,2:215\n73#3:228\n71#3,2:229\n73#3:240\n31#4,9:165\n31#4,6:177\n39#4:187\n31#4,9:191\n31#4,6:203\n39#4:213\n31#4,6:217\n39#4:227\n31#4,9:231\n1#5:252\n*S KotlinDebug\n*F\n+ 1 AppNavigator.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator\n*L\n51#1:160,3\n57#1:183\n57#1:184,3\n64#1:209\n64#1:210,3\n67#1:223\n67#1:224,3\n83#1:241,7\n89#1:248,4\n55#1:163,2\n55#1:174\n57#1:175,2\n57#1:188\n63#1:189,2\n63#1:200\n64#1:201,2\n64#1:214\n67#1:215,2\n67#1:228\n70#1:229,2\n70#1:240\n55#1:165,9\n57#1:177,6\n57#1:187\n63#1:191,9\n64#1:203,6\n64#1:213\n67#1:217,6\n67#1:227\n70#1:231,9\n*E\n"})
public final class AppNavigator {
    private final List<NavKey> backStack;
    private final NavKey rootKey;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    private AppNavigator(List<NavKey> backStack, NavKey rootKey) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter(backStack, (String)"backStack");
        this.backStack = var1_1;
        this.rootKey = var2_2;
    }

    public /* synthetic */ AppNavigator(List list, NavKey navKey, int n) {
        this(list, null);
    }

    public final boolean isPlayerActive() {
        return CollectionsKt.lastOrNull(this.backStack) instanceof PlayerKey;
    }

    /*
     * WARNING - void declaration
     */
    public final void resetTo(AppNavKey key) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        if (this.backStack.isEmpty()) {
            this.backStack.add(key);
            return;
        }
        this.backStack.set(0, (NavKey)var1_1);
        while (this.backStack.size() > 1) {
            this.backStack.remove(CollectionsKt.getLastIndex(this.backStack));
        }
    }

    /*
     * WARNING - void declaration
     */
    public final boolean containsDestination(Function1<? super NavKey, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, (String)"predicate");
        Iterable $this$any$iv = this.backStack;
        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) {
            Iterator iterator;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                void var3_3;
                Object element$iv = iterator.next();
                if (!((Boolean)predicate.invoke((Object)var3_3)).booleanValue()) continue;
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public final void navigateTo(AppNavKey key) {
        Iterable this_$iv$iv;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Logger $this$iv = AppNavigatorKt.access$getNavLog$p();
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "\ud83d\udccc navigateTo(" + key + ") \u2014 stack size=" + this.backStack.size();
        }
        this.backStack.add(key);
        $this$iv = AppNavigatorKt.access$getNavLog$p();
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            void var1_1;
            Iterator iterator;
            Iterable $this$map$iv;
            this_$iv$iv = $this$map$iv = (Iterable)this.backStack;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                void var3_3;
                Object item$iv$iv = iterator.next();
                item$iv$iv = (NavKey)item$iv$iv;
                Collection collection = destination$iv$iv;
                collection.add(Reflection.getOrCreateKotlinClass(var3_3.getClass()).getSimpleName());
            }
            String cfr_ignored_1 = "\ud83d\udccc after add \u2014 stack=" + (List)var1_1;
        }
    }

    /*
     * WARNING - void declaration
     */
    public final boolean navigateBack() {
        void var3_3;
        void var2_2;
        BaseLogger it;
        Collection collection;
        Iterable $this$map$iv;
        Iterable this_$iv$iv;
        NavKey top = (NavKey)CollectionsKt.lastOrNull(this.backStack);
        Logger $this$iv = AppNavigatorKt.access$getNavLog$p();
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            String cfr_ignored_0 = "\u2b05\ufe0f navigateBack() \u2014 top=" + top + ", stack size=" + this.backStack.size();
        }
        $this$iv = AppNavigatorKt.access$getNavLog$p();
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            void $this$mapTo$iv$iv;
            this_$iv$iv = $this$map$iv = (Iterable)this.backStack;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                severity$iv$iv = (NavKey)item$iv$iv;
                collection = destination$iv$iv;
                collection.add(Reflection.getOrCreateKotlinClass(it.getClass()).getSimpleName());
            }
            String cfr_ignored_1 = "\u2b05\ufe0f stack before=" + (List)destination$iv$iv;
        }
        if (this.backStack.size() > 1 && !Intrinsics.areEqual((Object)CollectionsKt.lastOrNull(this.backStack), (Object)this.rootKey)) {
            Iterable this_$iv$iv2;
            NavKey removed = this.backStack.remove(CollectionsKt.getLastIndex(this.backStack));
            Logger $this$iv2 = AppNavigatorKt.access$getNavLog$p();
            $this$iv2.getTag();
            it = (BaseLogger)$this$iv2;
            Severity severity$iv$iv2 = Severity.Debug;
            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv2) <= 0) {
                Iterator $this$mapTo$iv$iv;
                this_$iv$iv2 = $this$map$iv = (Iterable)this.backStack;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $this$mapTo$iv$iv = $this$mapTo$iv$iv.iterator();
                while ($this$mapTo$iv$iv.hasNext()) {
                    void var1_1;
                    Object item$iv$iv = $this$mapTo$iv$iv.next();
                    $this$map$iv = (NavKey)item$iv$iv;
                    collection = destination$iv$iv;
                    collection.add(Reflection.getOrCreateKotlinClass(var1_1.getClass()).getSimpleName());
                }
                String cfr_ignored_2 = "\u2b05\ufe0f REMOVED: " + removed + " \u2014 stack after=" + (List)destination$iv$iv;
            }
            return true;
        }
        $this$iv = AppNavigatorKt.access$getNavLog$p();
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3);
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public final void navigateToAnime(int animeId) {
        void var1_1;
        this.backStack.add(new AnimeDetailKey((int)var1_1));
    }

    private void pushDetail(int animeId, int maxDetails) {
        int n;
        int existing2;
        int n2;
        AnimeDetailKey key;
        block8: {
            key = new AnimeDetailKey(animeId);
            List<NavKey> $this$indexOfLast$iv = this.backStack;
            ListIterator<NavKey> iterator$iv = $this$indexOfLast$iv.listIterator($this$indexOfLast$iv.size());
            while (iterator$iv.hasPrevious()) {
                NavKey navKey = iterator$iv.previous();
                if (!Intrinsics.areEqual((Object)navKey, (Object)key)) continue;
                n2 = iterator$iv.nextIndex();
                break block8;
            }
            n2 = existing2 = -1;
        }
        if (n2 >= 0) {
            while (this.backStack.size() > existing2 + 1) {
                this.backStack.remove(CollectionsKt.getLastIndex(this.backStack));
            }
            return;
        }
        this.backStack.add(key);
        Object $this$count$iv = this.backStack;
        if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
            n = 0;
        } else {
            int count$iv = 0;
            $this$count$iv = $this$count$iv.iterator();
            while ($this$count$iv.hasNext()) {
                Object existing2 = $this$count$iv.next();
                if (!((existing2 = (NavKey)existing2) instanceof AnimeDetailKey) || ++count$iv >= 0) continue;
                CollectionsKt.throwCountOverflow();
            }
            n = count$iv;
        }
        int details = n;
        int index = 1;
        while (details > RangesKt.coerceAtLeast((int)maxDetails, (int)1) && index < CollectionsKt.getLastIndex(this.backStack)) {
            if (this.backStack.get(index) instanceof AnimeDetailKey) {
                this.backStack.remove(index);
                --details;
                continue;
            }
            ++index;
        }
    }

    public static /* synthetic */ void pushDetail$default$2fb4af10(AppNavigator appNavigator, int n, int n2, int n3) {
        int n4;
        int n5;
        int n6;
        Iterator iterator;
        block8: {
            n2 = 6;
            iterator = new AnimeDetailKey(n);
            Object object = appNavigator.backStack;
            object = object.listIterator(object.size());
            while (object.hasPrevious()) {
                NavKey navKey = (NavKey)object.previous();
                if (!Intrinsics.areEqual((Object)navKey, (Object)iterator)) continue;
                n6 = object.nextIndex();
                break block8;
            }
            n6 = n5 = -1;
        }
        if (n6 >= 0) {
            while (appNavigator.backStack.size() > n5 + 1) {
                appNavigator.backStack.remove(CollectionsKt.getLastIndex(appNavigator.backStack));
            }
            return;
        }
        appNavigator.backStack.add((NavKey)iterator);
        iterator = appNavigator.backStack;
        if (iterator instanceof Collection && ((Collection)((Object)iterator)).isEmpty()) {
            n4 = 0;
        } else {
            int n7 = 0;
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                Object object = iterator.next();
                if (!((object = (NavKey)object) instanceof AnimeDetailKey) || ++n7 >= 0) continue;
                CollectionsKt.throwCountOverflow();
            }
            n4 = n7;
        }
        n5 = n4;
        int n8 = 1;
        while (n5 > RangesKt.coerceAtLeast((int)n2, (int)1) && n8 < CollectionsKt.getLastIndex(appNavigator.backStack)) {
            if (appNavigator.backStack.get(n8) instanceof AnimeDetailKey) {
                appNavigator.backStack.remove(n8);
                --n5;
                continue;
            }
            ++n8;
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void replaceTop(AppNavKey key) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        if (this.backStack.size() > 1) {
            this.backStack.remove(CollectionsKt.getLastIndex(this.backStack));
        }
        this.backStack.add((NavKey)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    public final void replacePlayerWithEpisode(int animeId, int episodeNumber, String languageCode) {
        int p0;
        Integer n;
        void var3_3;
        void var2_2;
        void var1_1;
        List<NavKey> list;
        int it;
        Integer previousPlayerIndex;
        Intrinsics.checkNotNullParameter((Object)languageCode, (String)"languageCode");
        Integer n2 = CollectionsKt.getLastIndex(this.backStack);
        int it2 = ((Number)n2).intValue();
        Integer n3 = previousPlayerIndex = it2 >= 0 && this.backStack.get(it2) instanceof PlayerKey ? n2 : null;
        Integer previousLanguageIndex = n3 != null ? ((it = ((Number)((Object)(list = Integer.valueOf(n3 - 1)))).intValue()) >= 0 && this.backStack.get(it) instanceof LanguageSelectionKey ? list : null) : null;
        this.backStack.add(new LanguageSelectionKey(animeId, episodeNumber));
        this.backStack.add(new PlayerKey((int)var1_1, (int)var2_2, (String)var3_3, null, 8));
        Integer n4 = previousPlayerIndex;
        if (n4 != null) {
            n = n4;
            list = this.backStack;
            p0 = ((Number)n).intValue();
            list.remove(p0);
        }
        Integer n5 = previousLanguageIndex;
        if (n5 != null) {
            n = n5;
            list = this.backStack;
            p0 = ((Number)n).intValue();
            list.remove(p0);
            return;
        }
    }

    public final void navigateToDebug() {
        this.backStack.add(DebugKey.INSTANCE);
    }
}

