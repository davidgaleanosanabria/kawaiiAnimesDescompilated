package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CastHlsVariants.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J\u001e\u0010\t\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fÊ\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants;", "", "<init>", "()V", "parse", "", "Lcom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants$Variant;", "lines", "", "select", "variants", "maxBandwidth", "", "Variant", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nCastHlsVariants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastHlsVariants.kt\ncom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n1801#2,10:29\n2199#2:39\n296#2,2:40\n2200#2:44\n1811#2:45\n777#2:46\n873#2,2:47\n777#2:49\n873#2,2:50\n2329#2,14:52\n2723#2,14:66\n1#3:42\n1#3:43\n*S KotlinDebug\n*F\n+ 1 CastHlsVariants.kt\ncom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants\n*L\n11#1:29,10\n11#1:39\n14#1:40,2\n11#1:44\n11#1:45\n23#1:46\n23#1:47,2\n24#1:49\n24#1:50,2\n25#1:52,14\n25#1:66,14\n11#1:43\n*E\n"})
public final class CastHlsVariants {
    public static final CastHlsVariants INSTANCE = new CastHlsVariants();

    @JvmField
    private static int $stable;

    /* JADX INFO: compiled from: CastHlsVariants.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants$Variant.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003JB\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010!J\u0014\u0010\"\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000eR\u0011\u0010\u0019\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016Ê\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002¨\u0006&"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants$Variant;", "", "uri", "", "bandwidth", "", "height", "", "codecs", "externalAudio", "", "<init>", "(Ljava/lang/String;JLjava/lang/Integer;Ljava/lang/String;Z)V", "getUri", "()Ljava/lang/String;", "getBandwidth", "()J", "getHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCodecs", "getExternalAudio", "()Z", "label", "getLabel", "broadlyCompatible", "getBroadlyCompatible", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;JLjava/lang/Integer;Ljava/lang/String;Z)Lcom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants$Variant;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @SourceDebugExtension({"SMAP\nCastHlsVariants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastHlsVariants.kt\ncom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants$Variant\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n1#2:29\n*E\n"})
    public static final /* data */ class Variant {
        private final String uri;
        private final long bandwidth;
        private final Integer height;
        private final String codecs;
        private final boolean externalAudio;

        @JvmField
        private static int $stable;

        private String component1() {
            return this.uri;
        }

        private long component2() {
            return this.bandwidth;
        }

        private Integer component3() {
            return this.height;
        }

        private String component4() {
            return this.codecs;
        }

        private boolean component5() {
            return this.externalAudio;
        }

        private static Variant copy(String uri, long bandwidth, Integer height, String codecs, boolean externalAudio) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(codecs, "codecs");
            return new Variant(uri, bandwidth, height, codecs, externalAudio);
        }

        public final String toString() {
            String str = this.uri;
            long j = this.bandwidth;
            Integer num = this.height;
            String str2 = this.codecs;
            boolean z = this.externalAudio;
            return "Variant(uri=" + str + ", bandwidth=" + j + ", height=" + str + ", codecs=" + num + ", externalAudio=" + str2 + ")";
        }

        public final int hashCode() {
            return (((((((this.uri.hashCode() * 31) + Long.hashCode(this.bandwidth)) * 31) + (this.height == null ? 0 : this.height.hashCode())) * 31) + this.codecs.hashCode()) * 31) + Boolean.hashCode(this.externalAudio);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Variant)) {
                return false;
            }
            Variant variant = (Variant) other;
            return Intrinsics.areEqual(this.uri, variant.uri) && this.bandwidth == variant.bandwidth && Intrinsics.areEqual(this.height, variant.height) && Intrinsics.areEqual(this.codecs, variant.codecs) && this.externalAudio == variant.externalAudio;
        }

        public Variant(String uri, long bandwidth, Integer height, String codecs, boolean externalAudio) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(codecs, "codecs");
            this.uri = uri;
            this.bandwidth = bandwidth;
            this.height = height;
            this.codecs = codecs;
            this.externalAudio = externalAudio;
        }

        public final String getUri() {
            return this.uri;
        }

        public final long getBandwidth() {
            return this.bandwidth;
        }

        public final Integer getHeight() {
            return this.height;
        }

        private String getCodecs() {
            return this.codecs;
        }

        public final boolean getExternalAudio() {
            return this.externalAudio;
        }

        public final String getLabel() {
            Integer num = this.height;
            if (num != null) {
                return num.intValue() + "p";
            }
            return null;
        }

        public final boolean getBroadlyCompatible() {
            if (StringsKt.isBlank(this.codecs)) {
                return true;
            }
            return (!StringsKt.contains(this.codecs, "avc1", true) || StringsKt.contains(this.codecs, "hvc1", true) || StringsKt.contains(this.codecs, "hev1", true)) ? false : true;
        }

        private static /* synthetic */ Variant copy$default$2713fa6f(Variant variant, String str, long j, Integer num, String str2, boolean z, int i) {
            if ((i & 1) != 0) {
                str = variant.uri;
            }
            if ((i & 2) != 0) {
                j = variant.bandwidth;
            }
            if ((i & 4) != 0) {
                num = variant.height;
            }
            if ((i & 8) != 0) {
                str2 = variant.codecs;
            }
            if ((i & 16) != 0) {
                z = variant.externalAudio;
            }
            String str3 = str;
            String str4 = str2;
            Intrinsics.checkNotNullParameter(str3, "uri");
            Intrinsics.checkNotNullParameter(str4, "codecs");
            return new Variant(str3, j, num, str4, z);
        }
    }

    private CastHlsVariants() {
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:42:0x010e  */
    public static List<Variant> parse(List<String> lines) {
        Object obj;
        Variant variant;
        long jLongValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(lines, "lines");
        Iterable $this$mapNotNullTo$iv$iv = CollectionsKt.getIndices(lines);
        Collection destination$iv$iv = new ArrayList();
        IntIterator it = $this$mapNotNullTo$iv$iv.iterator();
        while (it.hasNext()) {
            int index = it.nextInt();
            String line = lines.get(index);
            if (StringsKt.startsWith$default(line, "#EXT-X-STREAM-INF:", false, 2, (Object) null)) {
                Iterator it2 = CollectionsKt.drop(lines, index + 1).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object element$iv = it2.next();
                    if (!StringsKt.isBlank((String) element$iv)) {
                        obj = element$iv;
                        break;
                    }
                }
                String str = (String) obj;
                if (str == null) {
                    variant = null;
                } else {
                    String str2 = !StringsKt.startsWith$default(str, '#', false, 2, (Object) null) ? str : null;
                    if (str2 == null) {
                        variant = null;
                    } else {
                        String uri = str2;
                        String str3 = parse$lambda$0$attribute(line, "AVERAGE-BANDWIDTH");
                        if (str3 == null) {
                            str3 = parse$lambda$0$attribute(line, "BANDWIDTH");
                        }
                        if (str3 != null) {
                            Long longOrNull = StringsKt.toLongOrNull(str3);
                            if (longOrNull != null) {
                                jLongValue = longOrNull.longValue();
                            } else {
                                jLongValue = 0;
                            }
                        } else {
                            jLongValue = 0;
                        }
                        String str4 = parse$lambda$0$attribute(line, "RESOLUTION");
                        if (str4 != null) {
                            String strSubstringAfter$default = StringsKt.substringAfter$default(str4, 'x', (String) null, 2, (Object) null);
                            if (strSubstringAfter$default != null) {
                                intOrNull = StringsKt.toIntOrNull(strSubstringAfter$default);
                            } else {
                                intOrNull = null;
                            }
                        } else {
                            intOrNull = null;
                        }
                        String str5 = parse$lambda$0$attribute(line, "CODECS");
                        if (str5 == null) {
                            str5 = "";
                        }
                        variant = new Variant(uri, jLongValue, intOrNull, str5, parse$lambda$0$attribute(line, "AUDIO") != null);
                    }
                }
            } else {
                variant = null;
            }
            if (variant != null) {
                destination$iv$iv.add(variant);
            }
        }
        return (List) destination$iv$iv;
    }

    private static final String parse$lambda$0$attribute(String line, String name) {
        MatchResult matchResultFind$default = Regex.find$default(new Regex("(?:[:,])" + name + "=(\"[^\"]*\"|[^,]*)"), line, 0, 2, (Object) null);
        if (matchResultFind$default == null) {
            return null;
        }
        List groupValues = matchResultFind$default.getGroupValues();
        if (groupValues == null) {
            return null;
        }
        String str = (String) groupValues.get(1);
        if (str != null) {
            return StringsKt.trim(str, new char[]{'\"'});
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00fc  */
    private static Variant select(List<Variant> variants, long maxBandwidth) {
        Object obj;
        Object obj2;
        boolean z;
        Intrinsics.checkNotNullParameter(variants, "variants");
        if (!(!variants.isEmpty())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        List<Variant> $this$filterTo$iv$iv = variants;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (((Variant) element$iv$iv).getBroadlyCompatible()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        ArrayList arrayList = (List) destination$iv$iv;
        Iterable compatible = (List) (arrayList.isEmpty() ? variants : arrayList);
        Iterable $this$filterTo$iv$iv2 = compatible;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
            Variant it = (Variant) element$iv$iv2;
            long bandwidth = it.getBandwidth();
            boolean z2 = 1 <= bandwidth && bandwidth <= maxBandwidth;
            if (z2) {
                Integer height = it.getHeight();
                if ((height != null ? height.intValue() : 0) <= 1080) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterator iterator$iv = ((List) destination$iv$iv2).iterator();
        if (iterator$iv.hasNext()) {
            Object maxElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                Comparable maxValue$iv = Long.valueOf(((Variant) maxElem$iv).getBandwidth());
                do {
                    Object e$iv = iterator$iv.next();
                    Long lValueOf = Long.valueOf(((Variant) e$iv).getBandwidth());
                    if (maxValue$iv.compareTo(lValueOf) < 0) {
                        maxElem$iv = e$iv;
                        maxValue$iv = lValueOf;
                    }
                } while (iterator$iv.hasNext());
                obj = maxElem$iv;
            } else {
                obj = maxElem$iv;
            }
        } else {
            obj = null;
        }
        Variant variant = (Variant) obj;
        if (variant != null) {
            return variant;
        }
        Iterator iterator$iv2 = compatible.iterator();
        if (!iterator$iv2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object minElem$iv = iterator$iv2.next();
        if (iterator$iv2.hasNext()) {
            Long lValueOf2 = Long.valueOf(((Variant) minElem$iv).getBandwidth());
            Long l = (lValueOf2.longValue() > 0L ? 1 : (lValueOf2.longValue() == 0L ? 0 : -1)) > 0 ? lValueOf2 : null;
            Comparable minValue$iv = Long.valueOf(l != null ? l.longValue() : Long.MAX_VALUE);
            do {
                Object e$iv2 = iterator$iv2.next();
                Long lValueOf3 = Long.valueOf(((Variant) e$iv2).getBandwidth());
                Long l2 = (lValueOf3.longValue() > 0L ? 1 : (lValueOf3.longValue() == 0L ? 0 : -1)) > 0 ? lValueOf3 : null;
                Long lValueOf4 = Long.valueOf(l2 != null ? l2.longValue() : Long.MAX_VALUE);
                if (minValue$iv.compareTo(lValueOf4) > 0) {
                    minElem$iv = e$iv2;
                    minValue$iv = lValueOf4;
                }
            } while (iterator$iv2.hasNext());
            obj2 = minElem$iv;
        } else {
            obj2 = minElem$iv;
        }
        return (Variant) obj2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00fa  */
    public static /* synthetic */ Variant select$default$249f0c74(CastHlsVariants castHlsVariants, List list, long j, int i) {
        Object obj;
        Object obj2;
        boolean z;
        Intrinsics.checkNotNullParameter(list, "variants");
        if (!(!list.isEmpty())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            if (((Variant) obj3).getBroadlyCompatible()) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayList2 = arrayList;
        List list2 = arrayList2.isEmpty() ? list : arrayList2;
        List list3 = list2;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : list3) {
            Variant variant = (Variant) obj4;
            long bandwidth = variant.getBandwidth();
            boolean z2 = 1 <= bandwidth && bandwidth <= 6000000;
            if (z2) {
                Integer height = variant.getHeight();
                if ((height != null ? height.intValue() : 0) <= 1080) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                arrayList3.add(obj4);
            }
        }
        Iterator it = arrayList3.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Long lValueOf = Long.valueOf(((Variant) next).getBandwidth());
                do {
                    Object next2 = it.next();
                    Long lValueOf2 = Long.valueOf(((Variant) next2).getBandwidth());
                    if (lValueOf.compareTo(lValueOf2) < 0) {
                        next = next2;
                        lValueOf = lValueOf2;
                    }
                } while (it.hasNext());
                obj = next;
            } else {
                obj = next;
            }
        } else {
            obj = null;
        }
        Variant variant2 = (Variant) obj;
        if (variant2 != null) {
            return variant2;
        }
        Iterator it2 = list2.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next3 = it2.next();
        if (it2.hasNext()) {
            Long lValueOf3 = Long.valueOf(((Variant) next3).getBandwidth());
            Long l = (lValueOf3.longValue() > 0L ? 1 : (lValueOf3.longValue() == 0L ? 0 : -1)) > 0 ? lValueOf3 : null;
            Long lValueOf4 = Long.valueOf(l != null ? l.longValue() : Long.MAX_VALUE);
            do {
                Object next4 = it2.next();
                Long lValueOf5 = Long.valueOf(((Variant) next4).getBandwidth());
                Long l2 = (lValueOf5.longValue() > 0L ? 1 : (lValueOf5.longValue() == 0L ? 0 : -1)) > 0 ? lValueOf5 : null;
                Long lValueOf6 = Long.valueOf(l2 != null ? l2.longValue() : Long.MAX_VALUE);
                if (lValueOf4.compareTo(lValueOf6) > 0) {
                    next3 = next4;
                    lValueOf4 = lValueOf6;
                }
            } while (it2.hasNext());
            obj2 = next3;
        } else {
            obj2 = next3;
        }
        return (Variant) obj2;
    }
}
