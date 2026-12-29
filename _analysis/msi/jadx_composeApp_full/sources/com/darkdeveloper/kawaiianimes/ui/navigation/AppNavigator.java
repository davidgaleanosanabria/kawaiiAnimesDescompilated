package com.darkdeveloper.kawaiianimes.ui.navigation;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.navigation3.runtime.NavKey;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Severity;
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

/* JADX INFO: compiled from: AppNavigator.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u001a\u0010\u000f\u001a\u00020\t2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0011J\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u0013\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0016J\u000e\u0010\u0019\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nÊ\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator;", "", "backStack", "", "Landroidx/navigation3/runtime/NavKey;", "rootKey", "<init>", "(Ljava/util/List;Landroidx/navigation3/runtime/NavKey;)V", "isPlayerActive", "", "()Z", "resetTo", "", "key", "Lcom/darkdeveloper/kawaiianimes/ui/navigation/AppNavKey;", "containsDestination", "predicate", "Lkotlin/Function1;", "navigateTo", "navigateBack", "navigateToAnime", "animeId", "", "pushDetail", "maxDetails", "replaceTop", "replacePlayerWithEpisode", "episodeNumber", "languageCode", "", "navigateToDebug", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nAppNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppNavigator.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n2091#2,3:160\n1745#2:183\n1820#2,3:184\n1745#2:209\n1820#2,3:210\n1745#2:223\n1820#2,3:224\n391#2,7:241\n2118#2,4:248\n71#3,2:163\n73#3:174\n71#3,2:175\n73#3:188\n71#3,2:189\n73#3:200\n71#3,2:201\n73#3:214\n71#3,2:215\n73#3:228\n71#3,2:229\n73#3:240\n31#4,9:165\n31#4,6:177\n39#4:187\n31#4,9:191\n31#4,6:203\n39#4:213\n31#4,6:217\n39#4:227\n31#4,9:231\n1#5:252\n*S KotlinDebug\n*F\n+ 1 AppNavigator.kt\ncom/darkdeveloper/kawaiianimes/ui/navigation/AppNavigator\n*L\n51#1:160,3\n57#1:183\n57#1:184,3\n64#1:209\n64#1:210,3\n67#1:223\n67#1:224,3\n83#1:241,7\n89#1:248,4\n55#1:163,2\n55#1:174\n57#1:175,2\n57#1:188\n63#1:189,2\n63#1:200\n64#1:201,2\n64#1:214\n67#1:215,2\n67#1:228\n70#1:229,2\n70#1:240\n55#1:165,9\n57#1:177,6\n57#1:187\n63#1:191,9\n64#1:203,6\n64#1:213\n67#1:217,6\n67#1:227\n70#1:231,9\n*E\n"})
public final class AppNavigator {
    private final List<NavKey> backStack;
    private final NavKey rootKey;

    @JvmField
    public static final int $stable = 0;

    private AppNavigator(List<NavKey> list, NavKey rootKey) {
        Intrinsics.checkNotNullParameter(list, "backStack");
        this.backStack = list;
        this.rootKey = rootKey;
    }

    public /* synthetic */ AppNavigator(List list, NavKey navKey, int i) {
        this(list, null);
    }

    public final boolean isPlayerActive() {
        return CollectionsKt.lastOrNull(this.backStack) instanceof PlayerKey;
    }

    public final void resetTo(AppNavKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.backStack.isEmpty()) {
            this.backStack.add(key);
            return;
        }
        this.backStack.set(0, key);
        while (this.backStack.size() > 1) {
            this.backStack.remove(CollectionsKt.getLastIndex(this.backStack));
        }
    }

    public final boolean containsDestination(Function1<? super NavKey, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterable $this$any$iv = this.backStack;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                if (((Boolean) predicate.invoke(element$iv)).booleanValue()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void navigateTo(AppNavKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        BaseLogger baseLogger = AppNavigatorKt.navLog;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "📌 navigateTo(" + key + ") — stack size=" + this.backStack.size();
        }
        this.backStack.add(key);
        BaseLogger baseLogger2 = AppNavigatorKt.navLog;
        baseLogger2.getTag();
        BaseLogger this_$iv$iv2 = baseLogger2;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            Iterable $this$map$iv = this.backStack;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                NavKey it = (NavKey) item$iv$iv;
                destination$iv$iv.add(Reflection.getOrCreateKotlinClass(it.getClass()).getSimpleName());
            }
            String str2 = "📌 after add — stack=" + ((List) destination$iv$iv);
        }
    }

    public final boolean navigateBack() {
        NavKey top = (NavKey) CollectionsKt.lastOrNull(this.backStack);
        BaseLogger baseLogger = AppNavigatorKt.navLog;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "⬅️ navigateBack() — top=" + top + ", stack size=" + this.backStack.size();
        }
        BaseLogger baseLogger2 = AppNavigatorKt.navLog;
        baseLogger2.getTag();
        BaseLogger this_$iv$iv2 = baseLogger2;
        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            Iterable $this$map$iv = this.backStack;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                NavKey it = (NavKey) item$iv$iv;
                destination$iv$iv.add(Reflection.getOrCreateKotlinClass(it.getClass()).getSimpleName());
            }
            String str2 = "⬅️ stack before=" + ((List) destination$iv$iv);
        }
        if (this.backStack.size() <= 1 || Intrinsics.areEqual(CollectionsKt.lastOrNull(this.backStack), this.rootKey)) {
            BaseLogger baseLogger3 = AppNavigatorKt.navLog;
            baseLogger3.getTag();
            BaseLogger this_$iv$iv3 = baseLogger3;
            this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug);
            return false;
        }
        NavKey removed = this.backStack.remove(CollectionsKt.getLastIndex(this.backStack));
        BaseLogger baseLogger4 = AppNavigatorKt.navLog;
        baseLogger4.getTag();
        BaseLogger this_$iv$iv4 = baseLogger4;
        if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Debug) > 0) {
            return true;
        }
        Iterable $this$map$iv2 = this.backStack;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            NavKey it2 = (NavKey) item$iv$iv2;
            destination$iv$iv2.add(Reflection.getOrCreateKotlinClass(it2.getClass()).getSimpleName());
        }
        String str3 = "⬅️ REMOVED: " + removed + " — stack after=" + ((List) destination$iv$iv2);
        return true;
    }

    public final void navigateToAnime(int animeId) {
        this.backStack.add(new AnimeDetailKey(animeId));
    }

    private void pushDetail(int animeId, int maxDetails) {
        int iNextIndex;
        int i;
        AnimeDetailKey key = new AnimeDetailKey(animeId);
        List<NavKey> list = this.backStack;
        ListIterator<NavKey> listIterator = list.listIterator(list.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (Intrinsics.areEqual(listIterator.previous(), key)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        int existing = iNextIndex;
        if (iNextIndex >= 0) {
            while (this.backStack.size() > existing + 1) {
                this.backStack.remove(CollectionsKt.getLastIndex(this.backStack));
            }
            return;
        }
        this.backStack.add(key);
        Iterable $this$count$iv = this.backStack;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            i = 0;
        } else {
            int count$iv = 0;
            Iterator it = $this$count$iv.iterator();
            while (it.hasNext()) {
                if (((NavKey) it.next()) instanceof AnimeDetailKey) {
                    count$iv++;
                    if (count$iv < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i = count$iv;
        }
        int details = i;
        int index = 1;
        while (details > RangesKt.coerceAtLeast(maxDetails, 1) && index < CollectionsKt.getLastIndex(this.backStack)) {
            if (this.backStack.get(index) instanceof AnimeDetailKey) {
                this.backStack.remove(index);
                details--;
            } else {
                index++;
            }
        }
    }

    public final void replaceTop(AppNavKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.backStack.size() > 1) {
            this.backStack.remove(CollectionsKt.getLastIndex(this.backStack));
        }
        this.backStack.add(key);
    }

    public final void replacePlayerWithEpisode(int animeId, int episodeNumber, String languageCode) {
        Integer num;
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        Integer numValueOf = Integer.valueOf(CollectionsKt.getLastIndex(this.backStack));
        int it = numValueOf.intValue();
        Integer num2 = it >= 0 && (this.backStack.get(it) instanceof PlayerKey) ? numValueOf : null;
        Integer previousPlayerIndex = num2;
        if (num2 != null) {
            Integer numValueOf2 = Integer.valueOf(num2.intValue() - 1);
            int it2 = numValueOf2.intValue();
            num = it2 >= 0 && (this.backStack.get(it2) instanceof LanguageSelectionKey) ? numValueOf2 : null;
        } else {
            num = null;
        }
        Integer previousLanguageIndex = num;
        this.backStack.add(new LanguageSelectionKey(animeId, episodeNumber));
        this.backStack.add(new PlayerKey(animeId, episodeNumber, languageCode, (String) null, 8));
        if (previousPlayerIndex != null) {
            List<NavKey> list = this.backStack;
            int p0 = previousPlayerIndex.intValue();
            list.remove(p0);
        }
        if (previousLanguageIndex != null) {
            List<NavKey> list2 = this.backStack;
            int p1 = previousLanguageIndex.intValue();
            list2.remove(p1);
        }
    }

    public final void navigateToDebug() {
        this.backStack.add(DebugKey.INSTANCE);
    }

    public static /* synthetic */ void pushDetail$default$2fb4af10(AppNavigator appNavigator, int i, int i2, int i3) {
        int iNextIndex;
        int i4;
        AnimeDetailKey animeDetailKey = new AnimeDetailKey(i);
        List<NavKey> list = appNavigator.backStack;
        ListIterator<NavKey> listIterator = list.listIterator(list.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (Intrinsics.areEqual(listIterator.previous(), animeDetailKey)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        int i5 = iNextIndex;
        if (iNextIndex >= 0) {
            while (appNavigator.backStack.size() > i5 + 1) {
                appNavigator.backStack.remove(CollectionsKt.getLastIndex(appNavigator.backStack));
            }
            return;
        }
        appNavigator.backStack.add(animeDetailKey);
        List<NavKey> list2 = appNavigator.backStack;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            i4 = 0;
        } else {
            int i6 = 0;
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((NavKey) it.next()) instanceof AnimeDetailKey) {
                    i6++;
                    if (i6 < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i4 = i6;
        }
        int i7 = i4;
        int i8 = 1;
        while (i7 > RangesKt.coerceAtLeast(6, 1) && i8 < CollectionsKt.getLastIndex(appNavigator.backStack)) {
            if (appNavigator.backStack.get(i8) instanceof AnimeDetailKey) {
                appNavigator.backStack.remove(i8);
                i7--;
            } else {
                i8++;
            }
        }
    }
}
