package com.darkdeveloper.kawaiianimes.ui.explore;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 com.darkdeveloper.kawaiianimes.ui.explore.ExploreCategory[], still in use, count: 1, list:
  (r0v8 com.darkdeveloper.kawaiianimes.ui.explore.ExploreCategory[]) from 0x00b1: INVOKE (r0v8 com.darkdeveloper.kawaiianimes.ui.explore.ExploreCategory[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: ExploreViewModel.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0011\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "", "id", "", "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDisplayName", "EN_EMISION", "ANIMES", "MOVIES", "LATINOS", "CASTELLANOS", "MOST_VIEWED", "POPULARS", "tabCategory", "getTabCategory", "()Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "Companion", "KawaiiAnimesKMP:composeApp"})
public final class ExploreCategory {
    EN_EMISION("en_emision", "En Emisión"),
    ANIMES("animes", "Animes"),
    MOVIES("movies", "Películas"),
    LATINOS("latinos", "Latinos"),
    CASTELLANOS("castellanos", "Castellano"),
    MOST_VIEWED("most_viewed", "Más Vistos"),
    POPULARS("populars", "Populares");

    private final String id;
    private final String displayName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    private static final List<ExploreCategory> tabs = CollectionsKt.listOf(new ExploreCategory[]{EN_EMISION, ANIMES, MOVIES, LATINOS, CASTELLANOS});
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new ExploreCategory[]{EN_EMISION, ANIMES, MOVIES, LATINOS, CASTELLANOS, MOST_VIEWED, POPULARS});

    /* JADX INFO: compiled from: ExploreViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExploreCategory.values().length];
            try {
                iArr[ExploreCategory.MOST_VIEWED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExploreCategory.POPULARS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static ExploreCategory[] values() {
        return (ExploreCategory[]) $VALUES.clone();
    }

    public static ExploreCategory valueOf(String value) {
        return (ExploreCategory) Enum.valueOf(ExploreCategory.class, value);
    }

    public static EnumEntries<ExploreCategory> getEntries() {
        return $ENTRIES;
    }

    private static final /* synthetic */ ExploreCategory[] $values() {
        return new ExploreCategory[]{EN_EMISION, ANIMES, MOVIES, LATINOS, CASTELLANOS, MOST_VIEWED, POPULARS};
    }

    private ExploreCategory(String id, String displayName) {
        super($enum$name, $enum$ordinal);
        this.id = id;
        this.displayName = displayName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final ExploreCategory getTabCategory() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
                return ANIMES;
            default:
                return this;
        }
    }

    /* JADX INFO: compiled from: ExploreViewModel.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory$Companion;", "", "<init>", "()V", "tabs", "", "Lcom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory;", "getTabs", "()Ljava/util/List;", "fromId", "id", "", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nExploreViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n296#2,2:130\n*S KotlinDebug\n*F\n+ 1 ExploreViewModel.kt\ncom/darkdeveloper/kawaiianimes/ui/explore/ExploreCategory$Companion\n*L\n46#1:130,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static List<ExploreCategory> getTabs() {
            return ExploreCategory.tabs;
        }

        public static ExploreCategory fromId(String id) {
            Object obj;
            Intrinsics.checkNotNullParameter(id, "id");
            Iterator it = ExploreCategory.getEntries().iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    if (Intrinsics.areEqual(((ExploreCategory) element$iv).getId(), id)) {
                        obj = element$iv;
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            ExploreCategory exploreCategory = (ExploreCategory) obj;
            return exploreCategory == null ? ExploreCategory.EN_EMISION : exploreCategory;
        }
    }

    static {
    }
}
