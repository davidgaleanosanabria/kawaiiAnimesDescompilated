package com.darkdeveloper.kawaiianimes.ui.home;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: HomeFocusMemory.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeFocusMemory.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005J'\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00112\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\"J\u001c\u0010#\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110%J\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110'J\u0006\u0010(\u001a\u00020\u001fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R*\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u001aj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u001aj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0000¨\u0006*"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/home/HomeFocusMemory;", "", "<init>", "()V", "sectionId", "", "getSectionId", "()Ljava/lang/String;", "setSectionId", "(Ljava/lang/String;)V", "keyboardMode", "", "getKeyboardMode", "()Z", "setKeyboardMode", "(Z)V", "scrollIndex", "", "getScrollIndex", "()I", "setScrollIndex", "(I)V", "scrollOffset", "getScrollOffset", "setScrollOffset", "indexes", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "itemIds", "indexOf", "setIndex", "", "index", "itemId", "(Ljava/lang/String;ILjava/lang/Integer;)V", "resolve", "currentIds", "", "indexSnapshot", "", "clear", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nHomeFocusMemory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeFocusMemory.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeFocusMemory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,42:1\n1#2:43\n*E\n"})
public final class HomeFocusMemory {
    private static Companion Companion;
    private boolean keyboardMode;
    private int scrollIndex;
    private int scrollOffset;

    @JvmField
    private static int $stable;
    private static String HERO_SECTION_ID = "hero";
    private String sectionId = "hero";
    private final HashMap<String, Integer> indexes = new HashMap<>();
    private final HashMap<String, Integer> itemIds = new HashMap<>();

    static {
        new Companion((byte) 0);
    }

    public final String getSectionId() {
        return this.sectionId;
    }

    public final void setSectionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sectionId = str;
    }

    public final boolean getKeyboardMode() {
        return this.keyboardMode;
    }

    public final void setKeyboardMode(boolean z) {
        this.keyboardMode = z;
    }

    public final int getScrollIndex() {
        return this.scrollIndex;
    }

    public final void setScrollIndex(int i) {
        this.scrollIndex = i;
    }

    public final int getScrollOffset() {
        return this.scrollOffset;
    }

    public final void setScrollOffset(int i) {
        this.scrollOffset = i;
    }

    private int indexOf(String sectionId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Integer num = this.indexes.get(sectionId);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private static /* synthetic */ void setIndex$default$3dd05625(HomeFocusMemory homeFocusMemory, String str, int i, Integer num, int i2) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        homeFocusMemory.setIndex(str, i, num);
    }

    public final void setIndex(String sectionId, int index, Integer itemId) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        this.indexes.put(sectionId, Integer.valueOf(index));
        if (itemId != null) {
            this.itemIds.put(sectionId, itemId);
        } else {
            this.itemIds.remove(sectionId);
        }
    }

    public final int resolve(String sectionId, List<Integer> currentIds) {
        Integer num;
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(currentIds, "currentIds");
        if (currentIds.isEmpty()) {
            return 0;
        }
        Integer num2 = this.itemIds.get(sectionId);
        if (num2 != null) {
            int p0 = num2.intValue();
            Integer numValueOf = Integer.valueOf(currentIds.indexOf(Integer.valueOf(p0)));
            num = numValueOf.intValue() >= 0 ? numValueOf : null;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Integer num3 = this.indexes.get(sectionId);
        return RangesKt.coerceIn(num3 != null ? num3.intValue() : 0, 0, CollectionsKt.getLastIndex(currentIds));
    }

    private Map<String, Integer> indexSnapshot() {
        return MapsKt.toMap(this.indexes);
    }

    private void clear() {
        this.sectionId = "hero";
        this.keyboardMode = false;
        this.scrollIndex = 0;
        this.scrollOffset = 0;
        this.indexes.clear();
        this.itemIds.clear();
    }

    /* JADX INFO: compiled from: HomeFocusMemory.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeFocusMemory$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/home/HomeFocusMemory$Companion;", "", "<init>", "()V", "HERO_SECTION_ID", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }
}
