package com.darkdeveloper.kawaiianimes.ui.home;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyDsl.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/home/HomeCarouselSectionKt$DesktopCarouselSection$lambda$13$4$0$0$$inlined$itemsIndexed$default$1.class */
@Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
@SourceDebugExtension({"SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$2\n*L\n1#1,669:1\n*E\n"})
public final class HomeCarouselSectionKt$DesktopCarouselSection$lambda$13$4$0$0$$inlined$itemsIndexed$default$1 implements Function1<Integer, Object> {
    private /* synthetic */ Function2 $key;
    private /* synthetic */ List $items;

    private HomeCarouselSectionKt$DesktopCarouselSection$lambda$13$4$0$0$$inlined$itemsIndexed$default$1(Function2 $key, List $items) {
        this.$key = $key;
        this.$items = $items;
    }

    private Object invoke(int index) {
        return this.$key.invoke(Integer.valueOf(index), this.$items.get(index));
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object p1) {
        int iIntValue = ((Number) p1).intValue();
        return this.$key.invoke(Integer.valueOf(iIntValue), this.$items.get(iIntValue));
    }
}
