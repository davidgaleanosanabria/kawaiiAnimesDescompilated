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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HeroSelectionStore.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HeroSelectionStore.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0015\u001a\u00020\fJ$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0015\u001a\u00020\fH\u0002J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0012H\u0002J\u001e\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\u0006\u0010\u001b\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/home/HeroSelectionStore;", "", "node", "Ljava/util/prefs/Preferences;", "clock", "Lkotlin/Function0;", "", "random", "Lkotlin/random/Random;", "<init>", "(Ljava/util/prefs/Preferences;Lkotlin/jvm/functions/Function0;Lkotlin/random/Random;)V", "lastIndex", "", "getLastIndex", "()I", "setLastIndex", "(I)V", "resolve", "", "Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "pool", "size", "pick", "storedIds", "store", "", "ids", "at", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nHeroSelectionStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeroSelectionStore.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HeroSelectionStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1#2:58\n1#2:76\n1#2:97\n1379#3,2:59\n1408#3,4:61\n1801#3,10:65\n2199#3:75\n2200#3:77\n1811#3:78\n1745#3:79\n1820#3,3:80\n777#3:83\n873#3,2:84\n1801#3,10:86\n2199#3:96\n2200#3:98\n1811#3:99\n*S KotlinDebug\n*F\n+ 1 HeroSelectionStore.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HeroSelectionStore\n*L\n20#1:76\n35#1:97\n19#1:59,2\n19#1:61,4\n20#1:65,10\n20#1:75\n20#1:77\n20#1:78\n25#1:79\n25#1:80,3\n30#1:83\n30#1:84,2\n35#1:86,10\n35#1:96\n35#1:98\n35#1:99\n*E\n"})
public final class HeroSelectionStore {
    private static Companion Companion;
    private final Preferences node;
    private final Function0<Long> clock;
    private final Random random;
    private volatile int lastIndex;

    @JvmField
    private static int $stable;
    private static String NODE_PATH = "com/darkdeveloper/kawaiianimes/home";
    private static long VALIDITY_MS = 86400000;
    private static int DEFAULT_SIZE = 5;
    private static final int MIN_KEPT = 3;
    private static final String KEY_IDS = "heroIds";
    private static final String KEY_PICKED_AT = "heroPickedAt";

    public HeroSelectionStore() {
        this(null, null, null, 7);
    }

    static {
        new Companion((byte) 0);
    }

    private HeroSelectionStore(Preferences node, Function0<Long> function0, Random random) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(function0, "clock");
        Intrinsics.checkNotNullParameter(random, "random");
        this.node = node;
        this.clock = function0;
        this.random = random;
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.home.HeroSelectionStore$1, reason: invalid class name */
    /* JADX INFO: compiled from: HeroSelectionStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HeroSelectionStore$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        private static Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final /* bridge */ /* synthetic */ Object m1253invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HeroSelectionStore(Preferences preferences, Function0 function0, Random random, int i) {
        Preferences preferencesNode = Preferences.userRoot().node("com/darkdeveloper/kawaiianimes/home");
        Intrinsics.checkNotNullExpressionValue(preferencesNode, "node(...)");
        this(preferencesNode, AnonymousClass1.INSTANCE, Random.Default);
    }

    public final int getLastIndex() {
        return this.lastIndex;
    }

    public final void setLastIndex(int i) {
        this.lastIndex = i;
    }

    private static /* synthetic */ List resolve$default$51e69439(HeroSelectionStore heroSelectionStore, List list, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 5;
        }
        return heroSelectionStore.resolve(list, i);
    }

    public final List<Anime> resolve(List<Anime> pool, int size) {
        Object obj;
        Intrinsics.checkNotNullParameter(pool, "pool");
        if (pool.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        long now = ((Number) this.clock.invoke()).longValue();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Long.valueOf(this.node.getLong(KEY_PICKED_AT, 0L)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        long storedAt = ((Number) (Result.isFailure-impl(obj2) ? 0L : obj2)).longValue();
        long j = now - storedAt;
        boolean z = 0 <= j && j < 86400001;
        if (z) {
            List<Anime> $this$associateBy$iv = pool;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
            for (Object element$iv$iv : $this$associateBy$iv) {
                Anime it = (Anime) element$iv$iv;
                destination$iv$iv.put(Integer.valueOf(it.getId()), element$iv$iv);
            }
            Iterable $this$mapNotNullTo$iv$iv = storedIds();
            Collection destination$iv$iv2 = new ArrayList();
            Iterator it2 = $this$mapNotNullTo$iv$iv.iterator();
            while (it2.hasNext()) {
                int p0 = ((Number) it2.next()).intValue();
                Anime anime = (Anime) destination$iv$iv.get(Integer.valueOf(p0));
                if (anime != null) {
                    destination$iv$iv2.add(anime);
                }
            }
            List kept = (List) destination$iv$iv2;
            if (kept.size() >= Math.min(3, size)) {
                return kept;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : pool) {
            String banner = ((Anime) obj3).getBanner();
            if (!(banner == null || StringsKt.isBlank(banner))) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayList2 = arrayList;
        List<Anime> listTake = CollectionsKt.take(CollectionsKt.shuffled(arrayList2.isEmpty() ? pool : arrayList2, this.random), size);
        this.lastIndex = 0;
        List<Anime> $this$map$iv = listTake;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Anime it3 = (Anime) item$iv$iv;
            destination$iv$iv3.add(Integer.valueOf(it3.getId()));
        }
        ArrayList arrayList3 = (List) destination$iv$iv3;
        try {
            Result.Companion companion3 = Result.Companion;
            HeroSelectionStore heroSelectionStore = this;
            heroSelectionStore.node.put(KEY_IDS, CollectionsKt.joinToString$default(arrayList3, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            heroSelectionStore.node.putLong(KEY_PICKED_AT, now);
            heroSelectionStore.node.flush();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        return listTake;
    }

    private final List<Anime> pick(List<Anime> pool, int size) {
        List<Anime> $this$filterTo$iv$iv = pool;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            String banner = ((Anime) element$iv$iv).getBanner();
            if (!(banner == null || StringsKt.isBlank(banner))) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        ArrayList arrayList = (List) destination$iv$iv;
        return CollectionsKt.take(CollectionsKt.shuffled(arrayList.isEmpty() ? pool : arrayList, this.random), size);
    }

    private final List<Integer> storedIds() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            String str = this.node.get(KEY_IDS, "");
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            Iterable $this$mapNotNullTo$iv$iv = StringsKt.split$default(str, new char[]{','}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList();
            Iterator it = $this$mapNotNullTo$iv$iv.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((String) it.next()).toString());
                if (intOrNull != null) {
                    destination$iv$iv.add(intOrNull);
                }
            }
            obj = Result.constructor-impl((List) destination$iv$iv);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        return (List) (Result.isFailure-impl(obj2) ? CollectionsKt.emptyList() : obj2);
    }

    private final void store(List<Integer> ids, long at) {
        try {
            Result.Companion companion = Result.Companion;
            HeroSelectionStore $this$store_u24lambda_u240 = this;
            $this$store_u24lambda_u240.node.put(KEY_IDS, CollectionsKt.joinToString$default(ids, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            $this$store_u24lambda_u240.node.putLong(KEY_PICKED_AT, at);
            $this$store_u24lambda_u240.node.flush();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: HeroSelectionStore.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HeroSelectionStore$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/home/HeroSelectionStore$Companion;", "", "<init>", "()V", "NODE_PATH", "", "VALIDITY_MS", "", "DEFAULT_SIZE", "", "MIN_KEPT", "KEY_IDS", "KEY_PICKED_AT", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }
}
