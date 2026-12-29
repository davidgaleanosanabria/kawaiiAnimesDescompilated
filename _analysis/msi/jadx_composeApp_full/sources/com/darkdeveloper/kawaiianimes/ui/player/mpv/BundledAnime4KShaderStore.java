package com.darkdeveloper.kawaiianimes.ui.player.mpv;

import androidx.compose.runtime.internal.StabilityInferred;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.AtomicMoveNotSupportedException;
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

/* JADX INFO: compiled from: BundledAnime4KShaderStore.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/mpv/BundledAnime4KShaderStore.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0018R\u001c\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012Ê\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001a"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/mpv/BundledAnime4KShaderStore;", "", "resource", "Lkotlin/Function1;", "", "Ljava/io/InputStream;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "payloads", "", "", "getPayloads", "()Ljava/util/Map;", "payloads$delegate", "Lkotlin/Lazy;", "shaderNames", "", "getShaderNames", "()Ljava/util/Set;", "install", "", "directory", "Ljava/io/File;", "requiredNames", "", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nBundledAnime4KShaderStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BundledAnime4KShaderStore.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/BundledAnime4KShaderStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1945#2,3:77\n2199#2,2:81\n777#2:83\n873#2,2:84\n1745#2:86\n1820#2,3:87\n1745#2:90\n1820#2,3:91\n1364#2,2:94\n1441#2,4:96\n1#3:80\n*S KotlinDebug\n*F\n+ 1 BundledAnime4KShaderStore.kt\ncom/darkdeveloper/kawaiianimes/ui/player/mpv/BundledAnime4KShaderStore\n*L\n53#1:77,3\n55#1:81,2\n24#1:83\n24#1:84,2\n25#1:86\n25#1:87,3\n33#1:90\n33#1:91,3\n36#1:94,2\n36#1:96,4\n*E\n"})
public final class BundledAnime4KShaderStore {
    private final Function1<String, InputStream> resource;

    /* JADX INFO: renamed from: payloads$delegate, reason: from kotlin metadata */
    private final Lazy payloads;
    public static final String REVISION = "7684e9586f8dcc738af08a1cdceb024cc184f426";
    public static final String RESOURCE_ROOT = "/shaders/anime4k";

    @JvmField
    public static final int $stable = 8;

    public BundledAnime4KShaderStore() {
        this(null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BundledAnime4KShaderStore(Function1<? super String, ? extends InputStream> function1) {
        Intrinsics.checkNotNullParameter(function1, "resource");
        this.resource = function1;
        this.payloads = LazyKt.lazy(() -> {
            return payloads_delegate$lambda$0(r1);
        });
    }

    public /* synthetic */ BundledAnime4KShaderStore(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? BundledAnime4KShaderStore::_init_$lambda$0 : function1);
    }

    private static final InputStream _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return BundledAnime4KShaderStore.class.getResourceAsStream(it);
    }

    private final Map<String, byte[]> getPayloads() {
        return (Map) this.payloads.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0168  */
    /* JADX WARN: Code duplicated, block: B:51:0x021f  */
    private static final Map payloads_delegate$lambda$0(BundledAnime4KShaderStore this$0) {
        boolean z;
        boolean z2;
        Object objInvoke = this$0.resource.invoke("/shaders/anime4k/SHA256SUMS");
        if (objInvoke == null) {
            throw new IllegalStateException("Missing bundled Anime4K checksum manifest".toString());
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream) objInvoke, Charsets.UTF_8), 8192);
        Throwable th = null;
        try {
            try {
                Iterable lines = TextStreamsKt.readLines(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                Iterable $this$filterTo$iv$iv = lines;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    if (!StringsKt.isBlank((String) element$iv$iv)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable $this$map$iv = (List) destination$iv$iv;
                Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    String line = (String) item$iv$iv;
                    List fields = new Regex("\\s+").split(StringsKt.trim(line).toString(), 0);
                    if (fields.size() != 2) {
                        z2 = false;
                    } else if (!new Regex("[0-9a-f]{64}").matches((CharSequence) fields.get(0))) {
                        z2 = false;
                    } else if (new Regex("Anime4K_[A-Za-z0-9_]+\\.glsl").matches((CharSequence) fields.get(1))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        throw new IllegalStateException("Invalid bundled Anime4K manifest entry".toString());
                    }
                    destination$iv$iv2.add(TuplesKt.to(fields.get(1), fields.get(0)));
                }
                List entries = (List) destination$iv$iv2;
                if (!entries.isEmpty()) {
                    List $this$map$iv2 = entries;
                    Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        Pair it = (Pair) item$iv$iv2;
                        destination$iv$iv3.add((String) it.getFirst());
                    }
                    if (CollectionsKt.distinct((List) destination$iv$iv3).size() == entries.size()) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    throw new IllegalStateException("Empty or duplicate bundled Anime4K manifest".toString());
                }
                List<Pair> $this$associate$iv = entries;
                int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
                Map destination$iv$iv4 = new LinkedHashMap(capacity$iv);
                for (Pair pair : $this$associate$iv) {
                    String name = (String) pair.component1();
                    String expectedHash = (String) pair.component2();
                    Object objInvoke2 = this$0.resource.invoke("/shaders/anime4k/" + name);
                    if (objInvoke2 == null) {
                        throw new IllegalStateException(("Missing bundled Anime4K shader: " + name).toString());
                    }
                    Closeable closeable = (Closeable) objInvoke2;
                    Throwable th2 = null;
                    try {
                        try {
                            byte[] bytes = ByteStreamsKt.readBytes((InputStream) closeable);
                            CloseableKt.closeFinally(closeable, (Throwable) null);
                            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
                            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                            if (!Intrinsics.areEqual(ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (v0) -> {
                                return payloads_delegate$lambda$0$6$2(v0);
                            }, 30, (Object) null), expectedHash)) {
                                throw new IllegalStateException(("Invalid bundled Anime4K shader checksum: " + name).toString());
                            }
                            Pair pair2 = TuplesKt.to(name, bytes);
                            destination$iv$iv4.put(pair2.getFirst(), pair2.getSecond());
                        } catch (Throwable th3) {
                            th2 = null;
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(closeable, th2);
                        throw th4;
                    }
                }
                return destination$iv$iv4;
            } catch (Throwable th5) {
                th = null;
                throw th5;
            }
        } catch (Throwable th6) {
            CloseableKt.closeFinally(bufferedReader, th);
            throw th6;
        }
    }

    private static final CharSequence payloads_delegate$lambda$0$6$2(byte it) {
        Object[] objArr = {Byte.valueOf(it)};
        String str = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final Set<String> getShaderNames() {
        return getPayloads().keySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void install$default(BundledAnime4KShaderStore bundledAnime4KShaderStore, File file, Collection collection, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            collection = bundledAnime4KShaderStore.getShaderNames();
        }
        bundledAnime4KShaderStore.install(file, collection);
    }

    public final synchronized void install(File directory, Collection<String> requiredNames) throws IOException {
        boolean z;
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(requiredNames, "requiredNames");
        Map<String, byte[]> payloads = getPayloads();
        Collection<String> $this$all$iv = requiredNames;
        if ($this$all$iv.isEmpty()) {
            z = true;
            break;
        }
        Iterator it = $this$all$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = true;
                break;
            }
            String it2 = (String) it.next();
            if (!payloads.containsKey(it2)) {
                z = false;
                break;
            }
        }
        if (!z) {
            throw new IllegalStateException("Shader preset is absent from the bundled Anime4K version".toString());
        }
        Files.createDirectories(directory.toPath(), new FileAttribute[0]);
        for (String name : CollectionsKt.distinct(requiredNames)) {
            byte[] bytes = (byte[]) MapsKt.getValue(payloads, name);
            File output = new File(directory, name);
            if (!output.isFile() || output.length() != bytes.length || !Arrays.equals(FilesKt.readBytes(output), bytes)) {
                Path temporary = Files.createTempFile(directory.toPath(), "." + name + "-", ".tmp", new FileAttribute[0]);
                try {
                    Files.write(temporary, bytes, new OpenOption[0]);
                    try {
                        Files.move(temporary, output.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                    } catch (AtomicMoveNotSupportedException unused) {
                        Files.move(temporary, output.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    }
                    Files.deleteIfExists(temporary);
                } catch (Throwable th) {
                    Files.deleteIfExists(temporary);
                    throw th;
                }
            }
        }
    }
}
