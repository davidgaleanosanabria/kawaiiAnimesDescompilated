/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 */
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005J'\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00112\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0002\u0010\"J\u001c\u0010#\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110%J\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110'J\u0006\u0010(\u001a\u00020\u001fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R*\u0010\u0019\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u001aj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011`\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R*\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u001aj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011`\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006*"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/home/HomeFocusMemory;", "", "<init>", "()V", "sectionId", "", "getSectionId", "()Ljava/lang/String;", "setSectionId", "(Ljava/lang/String;)V", "keyboardMode", "", "getKeyboardMode", "()Z", "setKeyboardMode", "(Z)V", "scrollIndex", "", "getScrollIndex", "()I", "setScrollIndex", "(I)V", "scrollOffset", "getScrollOffset", "setScrollOffset", "indexes", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "itemIds", "indexOf", "setIndex", "", "index", "itemId", "(Ljava/lang/String;ILjava/lang/Integer;)V", "resolve", "currentIds", "", "indexSnapshot", "", "clear", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nHomeFocusMemory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeFocusMemory.kt\ncom/darkdeveloper/kawaiianimes/ui/home/HomeFocusMemory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,42:1\n1#2:43\n*E\n"})
public final class HomeFocusMemory {
    private static Companion Companion;
    private String sectionId = "hero";
    private boolean keyboardMode;
    private int scrollIndex;
    private int scrollOffset;
    private final HashMap<String, Integer> indexes = new HashMap();
    private final HashMap<String, Integer> itemIds = new HashMap();
    @JvmField
    private static int $stable;
    private static String HERO_SECTION_ID = "hero";

    public final String getSectionId() {
        return this.sectionId;
    }

    /*
     * WARNING - void declaration
     */
    public final void setSectionId(String string2) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"<set-?>");
        this.sectionId = var1_1;
    }

    public final boolean getKeyboardMode() {
        return this.keyboardMode;
    }

    /*
     * WARNING - void declaration
     */
    public final void setKeyboardMode(boolean bl) {
        void var1_1;
        this.keyboardMode = var1_1;
    }

    public final int getScrollIndex() {
        return this.scrollIndex;
    }

    /*
     * WARNING - void declaration
     */
    public final void setScrollIndex(int n) {
        void var1_1;
        this.scrollIndex = var1_1;
    }

    public final int getScrollOffset() {
        return this.scrollOffset;
    }

    /*
     * WARNING - void declaration
     */
    public final void setScrollOffset(int n) {
        void var1_1;
        this.scrollOffset = var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private int indexOf(String sectionId) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)sectionId, (String)"sectionId");
        Integer n = this.indexes.get(var1_1);
        if (n != null) {
            return n;
        }
        return 0;
    }

    /*
     * WARNING - void declaration
     */
    public final void setIndex(String sectionId, int index, Integer itemId) {
        void var1_1;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)sectionId, (String)"sectionId");
        ((Map)this.indexes).put(sectionId, (int)var2_2);
        if (itemId != null) {
            void var3_3;
            ((Map)this.itemIds).put(sectionId, var3_3);
            return;
        }
        this.itemIds.remove(var1_1);
    }

    private static /* synthetic */ void setIndex$default$3dd05625(HomeFocusMemory homeFocusMemory, String string2, int n, Integer n2, int n3) {
        if ((n3 & 4) != 0) {
            n2 = null;
        }
        homeFocusMemory.setIndex(string2, n, n2);
    }

    /*
     * WARNING - void declaration
     */
    public final int resolve(String sectionId, List<Integer> currentIds) {
        void var2_2;
        HomeFocusMemory homeFocusMemory;
        int p0;
        int n;
        Intrinsics.checkNotNullParameter((Object)sectionId, (String)"sectionId");
        Intrinsics.checkNotNullParameter(currentIds, (String)"currentIds");
        if (currentIds.isEmpty()) {
            return 0;
        }
        Integer n2 = this.itemIds.get(sectionId);
        Integer n3 = n2 != null ? ((n = ((Number)(n2 = Integer.valueOf(currentIds.indexOf(p0 = ((Number)n2).intValue())))).intValue()) >= 0 ? n2 : null) : (n2 = null);
        if (n3 != null) {
            return n3;
        }
        n2 = homeFocusMemory;
        homeFocusMemory = this;
        Intrinsics.checkNotNullParameter((Object)n2, (String)"sectionId");
        Integer n4 = homeFocusMemory.indexes.get(n2);
        return RangesKt.coerceIn((int)(n4 != null ? n4 : 0), (int)0, (int)CollectionsKt.getLastIndex((List)var2_2));
    }

    private Map<String, Integer> indexSnapshot() {
        return MapsKt.toMap((Map)this.indexes);
    }

    private void clear() {
        this.sectionId = "hero";
        this.keyboardMode = false;
        this.scrollIndex = 0;
        this.scrollOffset = 0;
        this.indexes.clear();
        this.itemIds.clear();
    }

    static {
        new Companion(0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/home/HomeFocusMemory$Companion;", "", "<init>", "()V", "HERO_SECTION_ID", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

