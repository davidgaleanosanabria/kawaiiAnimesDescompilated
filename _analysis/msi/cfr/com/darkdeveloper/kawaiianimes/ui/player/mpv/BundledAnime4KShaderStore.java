/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.io.ByteStreamsKt
 *  kotlin.io.CloseableKt
 *  kotlin.io.FilesKt
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.Charsets
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.invoke.LambdaMetafactory;
import java.nio.charset.Charset;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0018R\u001c\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R'\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108F\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u00ca\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001a"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/BundledAnime4KShaderStore;", "", "resource", "Lkotlin/Function1;", "", "Ljava/io/InputStream;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "payloads", "", "", "getPayloads", "()Ljava/util/Map;", "payloads$delegate", "Lkotlin/Lazy;", "shaderNames", "", "getShaderNames", "()Ljava/util/Set;", "install", "", "directory", "Ljava/io/File;", "requiredNames", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nBundledAnime4KShaderStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BundledAnime4KShaderStore.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/BundledAnime4KShaderStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1945#2,3:77\n2199#2,2:81\n777#2:83\n873#2,2:84\n1745#2:86\n1820#2,3:87\n1745#2:90\n1820#2,3:91\n1364#2,2:94\n1441#2,4:96\n1#3:80\n*S KotlinDebug\n*F\n+ 1 BundledAnime4KShaderStore.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/BundledAnime4KShaderStore\n*L\n53#1:77,3\n55#1:81,2\n24#1:83\n24#1:84,2\n25#1:86\n25#1:87,3\n33#1:90\n33#1:91,3\n36#1:94,2\n36#1:96,4\n*E\n"})
public final class BundledAnime4KShaderStore {
    public static final Companion Companion = new Companion(null);
    private final Function1<String, InputStream> resource;
    private final Lazy payloads$delegate;
    @JvmField
    public static final int $stable = 8;
    public static final String REVISION = "7684e9586f8dcc738af08a1cdceb024cc184f426";
    public static final String RESOURCE_ROOT = "/shaders/anime4k";

    /*
     * WARNING - void declaration
     */
    public BundledAnime4KShaderStore(Function1<? super String, ? extends InputStream> resource) {
        void var1_1;
        Intrinsics.checkNotNullParameter(resource, (String)"resource");
        this.resource = var1_1;
        this.payloads$delegate = LazyKt.lazy(() -> BundledAnime4KShaderStore.payloads_delegate$lambda$0(this));
    }

    public /* synthetic */ BundledAnime4KShaderStore(Function1 function1, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            function1 = BundledAnime4KShaderStore::_init_$lambda$0;
        }
        this((Function1<? super String, ? extends InputStream>)function1);
    }

    private final Map<String, byte[]> getPayloads() {
        Lazy lazy = this.payloads$delegate;
        return (Map)lazy.getValue();
    }

    public final Set<String> getShaderNames() {
        return this.getPayloads().keySet();
    }

    public final synchronized void install(File directory, Collection<String> requiredNames) {
        boolean bl;
        String it;
        Intrinsics.checkNotNullParameter((Object)directory, (String)"directory");
        Intrinsics.checkNotNullParameter(requiredNames, (String)"requiredNames");
        Map<String, byte[]> bundle = this.getPayloads();
        Iterable $this$all$iv = requiredNames;
        if (!((Collection)$this$all$iv).isEmpty()) {
            for (Object t : $this$all$iv) {
                it = (String)t;
                if (bundle.containsKey(it)) continue;
                bl = false;
                break;
            }
        } else {
            bl = true;
        }
        if (!bl) {
            directory = "Shader preset is absent from the bundled Anime4K version";
            throw new IllegalStateException(directory.toString());
        }
        Files.createDirectories(((File)directory).toPath(), new FileAttribute[0]);
        Iterator iterator = CollectionsKt.distinct((Iterable)requiredNames);
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            it = iterator.next();
            String name = it;
            byte[] bytes = (byte[])MapsKt.getValue(bundle, (Object)name);
            File output = new File((File)directory, name);
            if (output.isFile() && output.length() == (long)bytes.length && Arrays.equals(FilesKt.readBytes((File)output), bytes)) continue;
            Path temporary = Files.createTempFile(((File)directory).toPath(), "." + name + "-", ".tmp", new FileAttribute[0]);
            try {
                CopyOption[] copyOptionArray;
                Files.write(temporary, (byte[])copyOptionArray, new OpenOption[0]);
                try {
                    CopyOption[] copyOptionArray2 = new CopyOption[2];
                    copyOptionArray = copyOptionArray2;
                    copyOptionArray2[0] = StandardCopyOption.ATOMIC_MOVE;
                    copyOptionArray[1] = StandardCopyOption.REPLACE_EXISTING;
                    Files.move(temporary, output.toPath(), copyOptionArray);
                }
                catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                    CopyOption[] copyOptionArray3 = new CopyOption[1];
                    copyOptionArray = copyOptionArray3;
                    copyOptionArray3[0] = StandardCopyOption.REPLACE_EXISTING;
                    Files.move(temporary, output.toPath(), copyOptionArray);
                }
            }
            finally {
                Files.deleteIfExists(temporary);
            }
        }
    }

    public static /* synthetic */ void install$default(BundledAnime4KShaderStore bundledAnime4KShaderStore, File file, Collection collection, int n, Object object) {
        if ((n & 2) != 0) {
            collection = bundledAnime4KShaderStore.getShaderNames();
        }
        bundledAnime4KShaderStore.install(file, collection);
    }

    public BundledAnime4KShaderStore() {
        this(null, 1, null);
    }

    private static final InputStream _init_$lambda$0(String it) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return BundledAnime4KShaderStore.class.getResourceAsStream(string2);
    }

    private static final CharSequence payloads_delegate$lambda$0$6$2(byte it) {
        byte by;
        String string2 = "%02x";
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = objectArray;
        objectArray[0] = by;
        String string3 = String.format(string2, Arrays.copyOf(objectArray2, objectArray2.length));
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"format(...)");
        return string3;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static final Map payloads_delegate$lambda$0(BundledAnime4KShaderStore this$0) {
        v0 = this$0.resource.invoke((Object)"/shaders/anime4k/SHA256SUMS");
        if (v0 == null) {
            var2_2 = "Missing bundled Anime4K checksum manifest";
            throw new IllegalStateException(var2_2.toString());
        }
        var1_4 = (InputStream)v0;
        var2_3 = Charsets.UTF_8;
        var3_5 = new InputStreamReader((InputStream)var1_4, (Charset)var2_3);
        var1_4 = new BufferedReader((Reader)var3_5, 8192);
        var2_3 = null;
        try {
            var3_5 = (BufferedReader)var1_4;
            var3_5 = TextStreamsKt.readLines((Reader)((Reader)var3_5));
        }
        catch (Throwable v1) {
            try {
                var4_6 = v1;
                var2_3 = v1;
                throw var4_6;
            }
            catch (Throwable var4_7) {
                CloseableKt.closeFinally((Closeable)var1_4, (Throwable)var2_3);
                throw var4_7;
            }
        }
        CloseableKt.closeFinally((Closeable)var1_4, null);
        var3_5 = var1_4 = (Iterable)var3_5;
        destination$iv$iv = new ArrayList<E>();
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            var5_11 = (String)element$iv$iv /* !! */ ;
            if (!(StringsKt.isBlank((CharSequence)((CharSequence)var5_11)) == false)) continue;
            destination$iv$iv.add(element$iv$iv /* !! */ );
        }
        var1_4 = (List)destination$iv$iv;
        $this$map$iv = (Iterable)var1_4;
        destination$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        element$iv$iv /* !! */  = $this$mapTo$iv$iv.iterator();
        while (element$iv$iv /* !! */ .hasNext()) {
            item$iv$iv = element$iv$iv /* !! */ .next();
            $this$mapTo$iv$iv = (String)item$iv$iv;
            item$iv$iv = destination$iv$iv;
            var1_4 = new Regex("\\s+");
            fields = var1_4.split((CharSequence)(line = (CharSequence)StringsKt.trim((CharSequence)((CharSequence)line)).toString()), 0);
            if (!(fields.size() == 2 && new Regex("[0-9a-f]{64}").matches((CharSequence)(line = (CharSequence)fields.get(0))) != false && new Regex("Anime4K_[A-Za-z0-9_]+\\.glsl").matches((CharSequence)(line = (CharSequence)fields.get(1))) != false)) {
                var1_4 = "Invalid bundled Anime4K manifest entry";
                throw new IllegalStateException(var1_4.toString());
            }
            item$iv$iv.add((Pair)TuplesKt.to(fields.get(1), fields.get(0)));
        }
        entries = (List)destination$iv$iv;
        if (!(((Collection)entries).isEmpty() == false)) ** GOTO lbl-1000
        $this$map$iv = entries;
        line = $this$map$iv;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        element$iv$iv /* !! */  = $this$mapTo$iv$iv.iterator();
        while (element$iv$iv /* !! */ .hasNext()) {
            item$iv$iv = element$iv$iv /* !! */ .next();
            $this$mapTo$iv$iv = (Pair)item$iv$iv;
            var5_11 = destination$iv$iv;
            var5_11.add((String)it.getFirst());
        }
        if (CollectionsKt.distinct((Iterable)((List)destination$iv$iv)).size() == entries.size()) {
            v2 = true;
        } else lbl-1000:
        // 2 sources

        {
            v2 = false;
        }
        if (!v2) {
            element$iv$iv /* !! */  = "Empty or duplicate bundled Anime4K manifest";
            throw new IllegalStateException(element$iv$iv /* !! */ .toString());
        }
        $this$associate$iv = entries;
        capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
        var5_11 = var2_3.iterator();
        while (var5_11.hasNext()) {
            element$iv$iv = var5_11.next();
            var2_3 = destination$iv$iv;
            element$iv$iv = (Pair)element$iv$iv;
            name = (String)element$iv$iv.component1();
            expectedHash = (String)element$iv$iv.component2();
            v3 = this$0.resource.invoke((Object)("/shaders/anime4k/" + name));
            if (v3 == null) {
                element$iv$iv = "Missing bundled Anime4K shader: " + name;
                throw new IllegalStateException(element$iv$iv.toString());
            }
            var7_13 = (Closeable)v3;
            element$iv$iv = null;
            try {
                var8_14 = (InputStream)var7_13;
                var8_14 = ByteStreamsKt.readBytes((InputStream)var8_14);
            }
            catch (Throwable v4) {
                try {
                    this$0 = v4;
                    element$iv$iv = v4;
                    throw this$0;
                }
                catch (Throwable this$0) {
                    CloseableKt.closeFinally((Closeable)var7_13, (Throwable)element$iv$iv);
                    throw this$0;
                }
            }
            CloseableKt.closeFinally((Closeable)var7_13, null);
            bytes = var8_14;
            v5 = MessageDigest.getInstance("SHA-256").digest((byte[])bytes);
            Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"digest(...)");
            var7_13 = ArraysKt.joinToString$default((byte[])v5, (CharSequence)"", null, null, (int)0, null, (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, payloads_delegate$lambda$0$6$2(byte ), (Ljava/lang/Byte;)Ljava/lang/CharSequence;)(), (int)30, null);
            if (!Intrinsics.areEqual((Object)var7_13, (Object)expectedHash)) {
                var8_14 = "Invalid bundled Anime4K shader checksum: " + name;
                throw new IllegalStateException(var8_14.toString());
            }
            var4_10 = TuplesKt.to((Object)var3_5, (Object)bytes);
            var2_3.put(var4_10.getFirst(), var4_10.getSecond());
        }
        return var1_4;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/BundledAnime4KShaderStore$Companion;", "", "<init>", "()V", "REVISION", "", "RESOURCE_ROOT", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

