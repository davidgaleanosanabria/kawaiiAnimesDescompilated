/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c1\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J\u001e\u0010\t\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f\u00ca\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000e"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants;", "", "<init>", "()V", "parse", "", "Lcom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants$Variant;", "lines", "", "select", "variants", "maxBandwidth", "", "Variant", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nCastHlsVariants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastHlsVariants.kt\ncom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n1801#2,10:29\n2199#2:39\n296#2,2:40\n2200#2:44\n1811#2:45\n777#2:46\n873#2,2:47\n777#2:49\n873#2,2:50\n2329#2,14:52\n2723#2,14:66\n1#3:42\n1#3:43\n*S KotlinDebug\n*F\n+ 1 CastHlsVariants.kt\ncom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants\n*L\n11#1:29,10\n11#1:39\n14#1:40,2\n11#1:44\n11#1:45\n23#1:46\n23#1:47,2\n24#1:49\n24#1:50,2\n25#1:52,14\n25#1:66,14\n11#1:43\n*E\n"})
public final class CastHlsVariants {
    public static final CastHlsVariants INSTANCE = new CastHlsVariants();
    @JvmField
    private static int $stable;

    private CastHlsVariants() {
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static List<Variant> parse(List<String> lines) {
        Intrinsics.checkNotNullParameter(lines, (String)"lines");
        var1_1 = (Iterable)CollectionsKt.getIndices((Collection)lines);
        destination$iv$iv = new ArrayList<E>();
        var1_1 = var1_1.iterator();
        while (var1_1.hasNext()) {
            block8: {
                block6: {
                    block7: {
                        index = var3_3 = ((IntIterator)var1_1).nextInt();
                        index = var3_3;
                        line = lines.get(index);
                        if (StringsKt.startsWith$default((String)line, (String)"#EXT-X-STREAM-INF:", (boolean)false, (int)2, null)) break block7;
                        v0 = null;
                        break block8;
                    }
                    index = CollectionsKt.drop((Iterable)lines, (int)(index + 1));
                    for (T element$iv : index) {
                        var6_8 = (String)element$iv /* !! */ ;
                        if (!(StringsKt.isBlank((CharSequence)var6_8) == false)) continue;
                        v1 = element$iv /* !! */ ;
                        break block6;
                    }
                    v1 = null;
                }
                if ((v2 /* !! */  = (String)v1) == null) ** GOTO lbl-1000
                element$iv /* !! */  = v2 /* !! */ ;
                var5_7 = v2 /* !! */ ;
                if ((v2 /* !! */  = StringsKt.startsWith$default((CharSequence)v2 /* !! */ , (char)'#', (boolean)false, (int)2, null) == false ? element$iv /* !! */  : null) == null) lbl-1000:
                // 2 sources

                {
                    v0 = null;
                } else {
                    uri /* !! */  = v2 /* !! */ ;
                    v3 = CastHlsVariants.parse$lambda$0$attribute(line, "AVERAGE-BANDWIDTH");
                    if (v3 == null) {
                        v3 = v4 = CastHlsVariants.parse$lambda$0$attribute(line, "BANDWIDTH");
                    }
                    v5 = v3 != null && (v4 = StringsKt.toLongOrNull((String)v4)) != null ? v4.longValue() : 0L;
                    v6 = CastHlsVariants.parse$lambda$0$attribute(line, "RESOLUTION");
                    v7 = v6 != null && (v6 = StringsKt.substringAfter$default((String)v6, (char)'x', null, (int)2, null)) != null ? StringsKt.toIntOrNull((String)v6) : null;
                    v8 = CastHlsVariants.parse$lambda$0$attribute(line, "CODECS");
                    if (v8 == null) {
                        v8 = "";
                    }
                    v0 = new Variant(uri /* !! */ , v5, v7, v8, CastHlsVariants.parse$lambda$0$attribute(line, "AUDIO") != null);
                }
            }
            if (v0 == null) continue;
            it$iv$iv = v0;
            destination$iv$iv.add(var3_5);
        }
        return (List)var2_2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static Variant select(List<Variant> variants, long maxBandwidth) {
        Intrinsics.checkNotNullParameter(variants, (String)"variants");
        if (!(((Collection)variants).isEmpty() == false)) {
            var3_2 = "Failed requirement.";
            throw new IllegalArgumentException(var3_2.toString());
        }
        var3_3 = variants;
        destination$iv$iv /* !! */  = new ArrayList<E>();
        for (T element$iv$iv : $this$filterTo$iv$iv /* !! */ ) {
            var7_7 = (Variant)element$iv$iv /* !! */ ;
            if (!var7_7.getBroadlyCompatible()) continue;
            destination$iv$iv /* !! */ .add(element$iv$iv /* !! */ );
        }
        $this$filterTo$iv$iv /* !! */  = (List)destination$iv$iv /* !! */ ;
        compatible = $this$filterTo$iv$iv /* !! */ .isEmpty() != false ? variants : $this$filterTo$iv$iv /* !! */ ;
        destination$iv$iv /* !! */  = $this$filterTo$iv$iv /* !! */  = (Iterable)compatible;
        destination$iv$iv = new ArrayList<E>();
        for (E element$iv$iv : $this$filterTo$iv$iv) {
            it = (Variant)element$iv$iv;
            var14_8 = it.getBandwidth();
            v0 = 1L <= var14_8 ? var14_8 <= maxBandwidth : false;
            if (!v0) ** GOTO lbl-1000
            v1 = it.getHeight();
            if ((v1 != null ? v1 : 0) <= 1080) {
                v2 = true;
            } else lbl-1000:
            // 2 sources

            {
                v2 = false;
            }
            if (!v2) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        destination$iv$iv = (List)destination$iv$iv;
        iterator$iv = (destination$iv$iv = (Iterable)destination$iv$iv).iterator();
        if (!iterator$iv.hasNext()) {
            v3 = null;
        } else {
            maxElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                v3 = maxElem$iv;
            } else {
                element$iv$iv /* !! */  = (Variant)maxElem$iv;
                maxValue$iv = element$iv$iv /* !! */ .getBandwidth();
                do {
                    if (maxValue$iv.compareTo(v$iv = (Comparable)Long.valueOf((it = (Variant)(e$iv = iterator$iv.next())).getBandwidth())) >= 0) continue;
                    maxElem$iv = e$iv;
                    maxValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                v3 = maxElem$iv;
            }
        }
        if ((v4 = (Variant)v3) == null) {
            iterator$iv = var0;
            if (!(iterator$iv = iterator$iv.iterator()).hasNext()) {
                throw new NoSuchElementException();
            }
            minElem$iv = iterator$iv.next();
            if (!iterator$iv.hasNext()) {
                v5 = minElem$iv;
            } else {
                maxValue$iv = (Variant)minElem$iv;
                v$iv = maxValue$iv.getBandwidth();
                var13_9 = ((Number)v$iv).longValue();
                v6 = var13_9 > 0L != false ? v$iv : null;
                minValue$iv = v6 != null ? v6.longValue() : 0x7FFFFFFFFFFFFFFFL;
                do {
                    v7 = (var17_10 = ((Number)(var0 = Long.valueOf((v$iv = (Variant)(e$iv = iterator$iv.next())).getBandwidth()))).longValue()) > 0L != false ? var0 : null;
                    v$iv = v7 != null ? v7.longValue() : 0x7FFFFFFFFFFFFFFFL;
                    if (minValue$iv.compareTo(v$iv) <= 0) continue;
                    minElem$iv = e$iv;
                    minValue$iv = v$iv;
                } while (iterator$iv.hasNext());
                v5 = minElem$iv;
            }
            v4 = (Variant)v5;
        }
        return v4;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static /* synthetic */ Variant select$default$249f0c74(CastHlsVariants var0, List var1_1, long var2_2, int var4_4) {
        var6_7 = 6000000L;
        var0 = var1_1;
        Intrinsics.checkNotNullParameter((Object)var0, (String)"variants");
        if (!(((Collection)var0).isEmpty() == false)) {
            var1_1 = "Failed requirement.";
            throw new IllegalArgumentException(var1_1.toString());
        }
        var1_1 = (Iterable)var0;
        var2_3 = new ArrayList<E>();
        var3_8 = var1_1.iterator();
        while (var3_8.hasNext()) {
            var4_5 = var3_8.next();
            var5_9 /* !! */  = (Variant)var4_5;
            if (!var5_9 /* !! */ .getBroadlyCompatible()) continue;
            var2_3.add(var4_5);
        }
        var1_1 = (List)var2_3;
        var0 = (List)(var1_1.isEmpty() != false ? var0 : var1_1);
        var1_1 = (Iterable)var0;
        var2_3 = var1_1;
        var1_1 = new ArrayList<E>();
        var4_6 = var2_3.iterator();
        while (var4_6.hasNext()) {
            var5_9 /* !! */  = var4_6.next();
            var2_3 = var5_9 /* !! */ ;
            var19_10 = var2_3.getBandwidth();
            v0 = 1L <= var19_10 ? var19_10 <= var6_7 : false;
            if (!v0) ** GOTO lbl-1000
            v1 = var2_3.getHeight();
            if ((v1 != null ? v1 : 0) <= 1080) {
                v2 = true;
            } else lbl-1000:
            // 2 sources

            {
                v2 = false;
            }
            if (!v2) continue;
            var1_1.add((Variant)var5_9 /* !! */ );
        }
        var1_1 = (List)var1_1;
        var1_1 = (Iterable)var1_1;
        if (!(var1_1 = var1_1.iterator()).hasNext()) {
            v3 = null;
        } else {
            var3_8 = var1_1.next();
            if (!var1_1.hasNext()) {
                v3 = var3_8;
            } else {
                var4_6 = (Variant)var3_8;
                var4_6 = var4_6.getBandwidth();
                do {
                    var5_9 /* !! */  = var1_1.next();
                    var2_3 = var5_9 /* !! */ ;
                    if (var4_6.compareTo(var2_3 = (Comparable)Long.valueOf(var2_3.getBandwidth())) >= 0) continue;
                    var3_8 = var5_9 /* !! */ ;
                    var4_6 = var2_3;
                } while (var1_1.hasNext());
                v3 = var3_8;
            }
        }
        if ((v4 = (Variant)v3) == null) {
            var1_1 = (Iterable)var0;
            if (!(var1_1 = var1_1.iterator()).hasNext()) {
                throw new NoSuchElementException();
            }
            var3_8 = var1_1.next();
            if (!var1_1.hasNext()) {
                v5 = var3_8;
            } else {
                var4_6 = (Variant)var3_8;
                var2_3 = var4_6.getBandwidth();
                var18_11 = ((Number)var2_3).longValue();
                v6 = var18_11 > 0L != false ? var2_3 : null;
                var4_6 = v6 != null ? v6.longValue() : 0x7FFFFFFFFFFFFFFFL;
                do {
                    v7 = (var22_12 = ((Number)(var0 = Long.valueOf((var2_3 = (Variant)(var5_9 /* !! */  = var1_1.next())).getBandwidth()))).longValue()) > 0L != false ? var0 : null;
                    var2_3 = v7 != null ? v7.longValue() : 0x7FFFFFFFFFFFFFFFL;
                    if (var4_6.compareTo(var2_3) <= 0) continue;
                    var3_8 = var5_9 /* !! */ ;
                    var4_6 = var2_3;
                } while (var1_1.hasNext());
                v5 = var3_8;
            }
            v4 = (Variant)v5;
        }
        return v4;
    }

    /*
     * WARNING - void declaration
     */
    private static final String parse$lambda$0$attribute(String line, String name) {
        Object object;
        void var1_1;
        Object object2 = Regex.find$default((Regex)new Regex("(?:[:,])" + (String)var1_1 + "=(\"[^\"]*\"|[^,]*)"), (CharSequence)((CharSequence)object), (int)0, (int)2, null);
        if (object2 != null && (object2 = object2.getGroupValues()) != null && (object2 = (String)object2.get(1)) != null) {
            char[] cArray = new char[1];
            object = cArray;
            cArray[0] = 34;
            return StringsKt.trim((String)object2, (char[])object);
        }
        return null;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\nH\u00c6\u0003JB\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001\u00a2\u0006\u0002\u0010!J\u0014\u0010\"\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010$\u001a\u00020\u0007H\u00d6\u0081\u0004J\n\u0010%\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u000eR\u0011\u0010\u0019\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016\u00ca\u0001\f\b'\u0012\b\b(\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006&"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants$Variant;", "", "uri", "", "bandwidth", "", "height", "", "codecs", "externalAudio", "", "<init>", "(Ljava/lang/String;JLjava/lang/Integer;Ljava/lang/String;Z)V", "getUri", "()Ljava/lang/String;", "getBandwidth", "()J", "getHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCodecs", "getExternalAudio", "()Z", "label", "getLabel", "broadlyCompatible", "getBroadlyCompatible", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;JLjava/lang/Integer;Ljava/lang/String;Z)Lcom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants$Variant;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    @SourceDebugExtension(value={"SMAP\nCastHlsVariants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastHlsVariants.kt\ncom/darkdeveloper/kawaiianimes/data/cast/CastHlsVariants$Variant\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n1#2:29\n*E\n"})
    public static final class Variant {
        private final String uri;
        private final long bandwidth;
        private final Integer height;
        private final String codecs;
        private final boolean externalAudio;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Variant(String uri, long bandwidth, Integer height, String codecs, boolean externalAudio) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)uri, (String)"uri");
            Intrinsics.checkNotNullParameter((Object)codecs, (String)"codecs");
            this.uri = var1_1;
            this.bandwidth = var2_2;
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
            Integer n = this.height;
            if (n != null) {
                int n2 = ((Number)n).intValue();
                return n2 + "p";
            }
            return null;
        }

        public final boolean getBroadlyCompatible() {
            return StringsKt.isBlank((CharSequence)this.codecs) || StringsKt.contains((CharSequence)this.codecs, (CharSequence)"avc1", (boolean)true) && !StringsKt.contains((CharSequence)this.codecs, (CharSequence)"hvc1", (boolean)true) && !StringsKt.contains((CharSequence)this.codecs, (CharSequence)"hev1", (boolean)true);
        }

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

        /*
         * WARNING - void declaration
         */
        private static Variant copy(String uri, long bandwidth, Integer height, String codecs, boolean externalAudio) {
            void var3_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)uri, (String)"uri");
            Intrinsics.checkNotNullParameter((Object)codecs, (String)"codecs");
            return new Variant(string2, (long)var1_1, (Integer)var3_2, codecs, externalAudio);
        }

        private static /* synthetic */ Variant copy$default$2713fa6f(Variant object, String object2, long l, Integer n, String string2, boolean bl, int n2) {
            if ((n2 & 1) != 0) {
                object2 = ((Variant)object).uri;
            }
            if ((n2 & 2) != 0) {
                l = ((Variant)object).bandwidth;
            }
            if ((n2 & 4) != 0) {
                n = ((Variant)object).height;
            }
            if ((n2 & 8) != 0) {
                string2 = ((Variant)object).codecs;
            }
            if ((n2 & 0x10) != 0) {
                bl = ((Variant)object).externalAudio;
            }
            String string3 = object2;
            boolean bl2 = bl;
            String string4 = string2;
            object2 = n;
            long l2 = l;
            object = string3;
            Intrinsics.checkNotNullParameter((Object)string3, (String)"uri");
            Intrinsics.checkNotNullParameter((Object)string4, (String)"codecs");
            return new Variant((String)object, l2, (Integer)object2, string4, bl2);
        }

        public final String toString() {
            return "Variant(uri=" + this.uri + ", bandwidth=" + this.bandwidth + ", height=" + this.height + ", codecs=" + this.codecs + ", externalAudio=" + this.externalAudio + ")";
        }

        public final int hashCode() {
            int n = this.uri.hashCode();
            n = n * 31 + Long.hashCode(this.bandwidth);
            n = n * 31 + (this.height == null ? 0 : ((Object)this.height).hashCode());
            n = n * 31 + this.codecs.hashCode();
            n = n * 31 + Boolean.hashCode(this.externalAudio);
            return n;
        }

        public final boolean equals(Object other) {
            Variant variant;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Variant)) {
                return false;
            }
            variant = variant;
            if (!Intrinsics.areEqual((Object)this.uri, (Object)variant.uri)) {
                return false;
            }
            if (this.bandwidth != variant.bandwidth) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.height, (Object)variant.height)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.codecs, (Object)variant.codecs)) {
                return false;
            }
            return this.externalAudio == variant.externalAudio;
        }
    }
}

