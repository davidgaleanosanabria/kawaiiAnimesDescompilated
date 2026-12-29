/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.random.Random
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.Anime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.prefs.Preferences;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nJ$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0015\u001a\u00020\fJ$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0015\u001a\u00020\fH\u0002J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0012H\u0002J\u001e\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\u0006\u0010\u001b\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/home/HeroSelectionStore;", "", "node", "Ljava/util/prefs/Preferences;", "clock", "Lkotlin/Function0;", "", "random", "Lkotlin/random/Random;", "<init>", "(Ljava/util/prefs/Preferences;Lkotlin/jvm/functions/Function0;Lkotlin/random/Random;)V", "lastIndex", "", "getLastIndex", "()I", "setLastIndex", "(I)V", "resolve", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "pool", "size", "pick", "storedIds", "store", "", "ids", "at", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nHeroSelectionStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeroSelectionStore.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HeroSelectionStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1#2:58\n1#2:76\n1#2:97\n1379#3,2:59\n1408#3,4:61\n1801#3,10:65\n2199#3:75\n2200#3:77\n1811#3:78\n1745#3:79\n1820#3,3:80\n777#3:83\n873#3,2:84\n1801#3,10:86\n2199#3:96\n2200#3:98\n1811#3:99\n*S KotlinDebug\n*F\n+ 1 HeroSelectionStore.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HeroSelectionStore\n*L\n20#1:76\n35#1:97\n19#1:59,2\n19#1:61,4\n20#1:65,10\n20#1:75\n20#1:77\n20#1:78\n25#1:79\n25#1:80,3\n30#1:83\n30#1:84,2\n35#1:86,10\n35#1:96\n35#1:98\n35#1:99\n*E\n"})
public final class HeroSelectionStore {
    private static Companion Companion;
    private final Preferences node;
    private final Function0<Long> clock;
    private final Random random;
    private volatile int lastIndex;
    @JvmField
    private static int $stable;
    private static String NODE_PATH = "com/darkdeveloper/kawaiianimes/home";
    private static long VALIDITY_MS = 86400000L;
    private static int DEFAULT_SIZE = 5;
    private static final int MIN_KEPT = 3;
    private static final String KEY_IDS = "heroIds";
    private static final String KEY_PICKED_AT = "heroPickedAt";

    /*
     * WARNING - void declaration
     */
    private HeroSelectionStore(Preferences node, Function0<Long> clock, Random random) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)node, (String)"node");
        Intrinsics.checkNotNullParameter(clock, (String)"clock");
        Intrinsics.checkNotNullParameter((Object)random, (String)"random");
        this.node = var1_1;
        this.clock = var2_2;
        this.random = var3_3;
    }

    public /* synthetic */ HeroSelectionStore(Preferences preferences, Function0 function0, Random random, int n) {
        Preferences preferences2 = Preferences.userRoot().node("com/darkdeveloper/kawaiianimes/home");
        Intrinsics.checkNotNullExpressionValue((Object)preferences2, (String)"node(...)");
        preferences = preferences2;
        function0 = 1.INSTANCE;
        random = (Random)Random.Default;
        this(preferences, (Function0<Long>)function0, random);
    }

    public final int getLastIndex() {
        return this.lastIndex;
    }

    /*
     * WARNING - void declaration
     */
    public final void setLastIndex(int n) {
        void var1_1;
        this.lastIndex = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final List<Anime> resolve(List<Anime> pool, int size) {
        void var3_4;
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        Object object;
        void var2_2;
        Object kept;
        Object $this$mapNotNullTo$iv$iv;
        Object object2;
        Object element$iv$iv;
        Object object3;
        Intrinsics.checkNotNullParameter(pool, (String)"pool");
        if (pool.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        long now = ((Number)this.clock.invoke()).longValue();
        Object object4 = this;
        try {
            object3 = object4;
            object3 = Result.constructor-impl((Object)((HeroSelectionStore)object3).node.getLong(KEY_PICKED_AT, 0L));
        }
        catch (Throwable throwable) {
            object3 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object4 = object3;
        object3 = 0L;
        long storedAt = ((Number)(Result.isFailure-impl((Object)object4) ? object3 : object4)).longValue();
        long l = now - storedAt;
        boolean bl = 0L <= l ? l < 86400001L : false;
        if (bl) {
            Iterable it;
            Anime $this$associateByTo$iv$iv;
            Object $this$associateBy$iv = pool;
            int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
            Iterable iterable = $this$associateBy$iv;
            Object destination$iv$iv = new LinkedHashMap(capacity$iv);
            $this$associateBy$iv = $this$associateByTo$iv$iv.iterator();
            while ($this$associateBy$iv.hasNext()) {
                element$iv$iv = $this$associateBy$iv.next();
                $this$associateByTo$iv$iv = (Anime)element$iv$iv;
                object2 = destination$iv$iv;
                object2.put(((Anime)((Object)it)).getId(), element$iv$iv);
            }
            Map byId = destination$iv$iv;
            destination$iv$iv = this.storedIds();
            it = destination$iv$iv;
            destination$iv$iv = new ArrayList();
            $this$associateBy$iv = $this$mapNotNullTo$iv$iv;
            $this$mapNotNullTo$iv$iv = $this$associateBy$iv.iterator();
            while ($this$mapNotNullTo$iv$iv.hasNext()) {
                Anime it$iv$iv;
                Object e = $this$mapNotNullTo$iv$iv.next();
                $this$associateBy$iv = e;
                $this$associateBy$iv = e;
                int p0 = ((Number)e).intValue();
                if ((Anime)byId.get(p0) == null) continue;
                destination$iv$iv.add(it$iv$iv);
            }
            kept = (List)destination$iv$iv;
            if (kept.size() >= Math.min(3, size)) {
                return kept;
            }
        }
        void var25_22 = var2_2;
        Collection<Integer> collection = object;
        object = this;
        Object destination$iv$iv = collection;
        $this$mapNotNullTo$iv$iv = new ArrayList();
        destination$iv$iv = destination$iv$iv.iterator();
        while (destination$iv$iv.hasNext()) {
            Object byId = destination$iv$iv.next();
            kept = (Anime)byId;
            if (!(!((kept = (CharSequence)((Anime)kept).getBanner()) == null || StringsKt.isBlank((CharSequence)kept)))) continue;
            $this$mapNotNullTo$iv$iv.add(byId);
        }
        List list = (List)$this$mapNotNullTo$iv$iv;
        destination$iv$iv = list;
        List fresh = CollectionsKt.take((Iterable)CollectionsKt.shuffled((Iterable)((Iterable)(destination$iv$iv.isEmpty() ? collection : destination$iv$iv)), (Random)((HeroSelectionStore)object).random), (int)var25_22);
        this.lastIndex = 0;
        kept = fresh;
        object2 = this;
        destination$iv$iv = $this$map$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        object = $this$mapTo$iv$iv.iterator();
        while (object.hasNext()) {
            void it;
            Object item$iv$iv = object.next();
            element$iv$iv = (Anime)item$iv$iv;
            collection = destination$iv$iv2;
            collection.add(it.getId());
        }
        void var25_23 = var3_4;
        collection = (List)destination$iv$iv2;
        Object object5 = object = object2;
        try {
            object = (HeroSelectionStore)object5;
            ((HeroSelectionStore)object).node.put(KEY_IDS, CollectionsKt.joinToString$default((Iterable)collection, (CharSequence)",", null, null, (int)0, null, null, (int)62, null));
            ((HeroSelectionStore)object).node.putLong(KEY_PICKED_AT, (long)var25_23);
            ((HeroSelectionStore)object).node.flush();
            Result.constructor-impl((Object)Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        return fresh;
    }

    private static /* synthetic */ List resolve$default$51e69439(HeroSelectionStore heroSelectionStore, List list, int n, int n2) {
        if ((n2 & 2) != 0) {
            n = 5;
        }
        return heroSelectionStore.resolve(list, n);
    }

    /*
     * WARNING - void declaration
     */
    private final List<Anime> pick(List<Anime> pool, int size) {
        void var2_2;
        void var1_1;
        Object object = pool;
        Collection destination$iv$iv = new ArrayList();
        object = object.iterator();
        while (object.hasNext()) {
            Object element$iv$iv = object.next();
            Object object2 = (Anime)element$iv$iv;
            if (!(!((object2 = (CharSequence)((Anime)object2).getBanner()) == null || StringsKt.isBlank((CharSequence)object2)))) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        object = (List)destination$iv$iv;
        return CollectionsKt.take((Iterable)CollectionsKt.shuffled((Iterable)((Iterable)((object = (Collection)object).isEmpty() ? var1_1 : object)), (Random)this.random), (int)var2_2);
    }

    private final List<Integer> storedIds() {
        Object object;
        Iterator iterator = this;
        try {
            object = iterator;
            String string2 = ((HeroSelectionStore)object).node.get(KEY_IDS, "");
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"get(...)");
            char[] cArray = new char[1];
            iterator = (Iterator)cArray;
            cArray[0] = 44;
            iterator = StringsKt.split$default((CharSequence)string2, (char[])iterator, (boolean)false, (int)0, (int)6, null);
            Collection destination$iv$iv = new ArrayList();
            iterator = iterator.iterator();
            while (iterator.hasNext()) {
                Object t = iterator.next();
                Object object2 = t;
                object2 = t;
                object2 = (String)t;
                if (StringsKt.toIntOrNull((String)((Object)StringsKt.trim((CharSequence)((CharSequence)object2))).toString()) == null) continue;
                destination$iv$iv.add(object2);
            }
            object = Result.constructor-impl((Object)((List)object));
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        iterator = object;
        object = CollectionsKt.emptyList();
        return (List)(Result.isFailure-impl((Object)iterator) ? object : iterator);
    }

    /*
     * WARNING - void declaration
     */
    private final void store(List<Integer> ids, long at) {
        HeroSelectionStore heroSelectionStore = this;
        try {
            void var2_3;
            void var1_1;
            HeroSelectionStore $this$store_u24lambda_u240 = heroSelectionStore;
            $this$store_u24lambda_u240.node.put(KEY_IDS, CollectionsKt.joinToString$default((Iterable)((Iterable)var1_1), (CharSequence)",", null, null, (int)0, null, null, (int)62, null));
            $this$store_u24lambda_u240.node.putLong(KEY_PICKED_AT, (long)var2_3);
            $this$store_u24lambda_u240.node.flush();
            Result.constructor-impl((Object)Unit.INSTANCE);
            return;
        }
        catch (Throwable throwable) {
            Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            return;
        }
    }

    public HeroSelectionStore() {
        this(null, null, null, 7);
    }

    static {
        new Companion(0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/home/HeroSelectionStore$Companion;", "", "<init>", "()V", "NODE_PATH", "", "VALIDITY_MS", "", "DEFAULT_SIZE", "", "MIN_KEPT", "KEY_IDS", "KEY_PICKED_AT", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

