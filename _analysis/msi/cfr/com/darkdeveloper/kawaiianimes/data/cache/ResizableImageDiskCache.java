/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  coil3.disk.DiskCache
 *  coil3.disk.DiskCache$Builder
 *  coil3.disk.DiskCache$Editor
 *  coil3.disk.DiskCache$Snapshot
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  okio.FileSystem
 *  okio.Path
 */
package com.darkdeveloper.kawaiianimes.data.cache;

import androidx.compose.runtime.internal.StabilityInferred;
import coil3.disk.DiskCache;
import com.darkdeveloper.kawaiianimes.data.cache.CacheLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.FileSystem;
import okio.Path;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001:\u0002*+B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u0005J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\b\u0010 \u001a\u00020\u001eH\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0012\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010'\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010(\u001a\u00020\u001eH\u0016J\b\u0010)\u001a\u00020\u001eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0001X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018\u00ca\u0001\f\b-\u0012\b\b.\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006,"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache;", "Lcoil3/disk/DiskCache;", "directory", "Lokio/Path;", "initialMaxBytes", "", "<init>", "(Lokio/Path;J)V", "getDirectory", "()Lokio/Path;", "lock", "Lcom/darkdeveloper/kawaiianimes/data/cache/CacheLock;", "requestedMaxBytes", "delegate", "handles", "", "closed", "", "fileSystem", "Lokio/FileSystem;", "getFileSystem", "()Lokio/FileSystem;", "size", "getSize", "()J", "maxSize", "getMaxSize", "build", "bytes", "resize", "", "applyPendingLimit", "finished", "openSnapshot", "Lcoil3/disk/DiskCache$Snapshot;", "key", "", "openEditor", "Lcoil3/disk/DiskCache$Editor;", "remove", "clear", "shutdown", "Snapshot", "Editor", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nResizableImageDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResizableImageDiskCache.kt\ncom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
public final class ResizableImageDiskCache
implements DiskCache {
    private final Path directory;
    private final CacheLock lock;
    private long requestedMaxBytes;
    private DiskCache delegate;
    private int handles;
    private boolean closed;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ResizableImageDiskCache(Path directory, long initialMaxBytes) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)directory, (String)"directory");
        this.directory = var1_1;
        this.lock = new CacheLock();
        this.requestedMaxBytes = initialMaxBytes;
        this.delegate = this.build((long)var2_2);
    }

    public final Path getDirectory() {
        return this.directory;
    }

    public final FileSystem getFileSystem() {
        return this.delegate.getFileSystem();
    }

    public final long getSize() {
        return ((Number)this.lock.withLock(() -> ResizableImageDiskCache._get_size_$lambda$0(this))).longValue();
    }

    public final long getMaxSize() {
        return ((Number)this.lock.withLock(() -> ResizableImageDiskCache._get_maxSize_$lambda$0(this))).longValue();
    }

    /*
     * WARNING - void declaration
     */
    private final DiskCache build(long bytes) {
        void var1_1;
        return new DiskCache.Builder().directory(this.getDirectory()).maxSizeBytes((long)var1_1).build();
    }

    /*
     * WARNING - void declaration
     */
    public final void resize(long bytes) {
        void var1_1;
        this.lock.withLock(() -> ResizableImageDiskCache.resize$lambda$0((long)var1_1, this));
    }

    private final void applyPendingLimit() {
        if (this.closed || this.handles != 0 || this.delegate.getMaxSize() == this.requestedMaxBytes) {
            return;
        }
        if (this.requestedMaxBytes < this.delegate.getMaxSize()) {
            this.delegate.clear();
        }
        this.delegate.shutdown();
        this.delegate = this.build(this.requestedMaxBytes);
    }

    private final void finished() {
        int n = this.handles;
        this.handles = n + -1;
        if (!(this.handles >= 0)) {
            throw new IllegalStateException("Check failed.");
        }
        this.applyPendingLimit();
    }

    /*
     * WARNING - void declaration
     */
    public final DiskCache.Snapshot openSnapshot(String key) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        return (DiskCache.Snapshot)this.lock.withLock(() -> ResizableImageDiskCache.openSnapshot$lambda$0(this, (String)var1_1));
    }

    /*
     * WARNING - void declaration
     */
    public final DiskCache.Editor openEditor(String key) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        return (DiskCache.Editor)this.lock.withLock(() -> ResizableImageDiskCache.openEditor$lambda$0(this, (String)var1_1));
    }

    /*
     * WARNING - void declaration
     */
    public final boolean remove(String key) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        return (Boolean)this.lock.withLock(() -> ResizableImageDiskCache.remove$lambda$0(this, (String)var1_1));
    }

    public final void clear() {
        this.lock.withLock(() -> ResizableImageDiskCache.clear$lambda$0(this));
    }

    public final void shutdown() {
        this.lock.withLock(() -> ResizableImageDiskCache.shutdown$lambda$0(this));
    }

    private static final long _get_size_$lambda$0(ResizableImageDiskCache this$0) {
        return this$0.delegate.getSize();
    }

    private static final long _get_maxSize_$lambda$0(ResizableImageDiskCache this$0) {
        return this$0.requestedMaxBytes;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit resize$lambda$0(long $bytes2, ResizableImageDiskCache this$0) {
        void var2_2;
        long l;
        if (!($bytes2 > 0L)) {
            String $bytes2 = "Failed requirement.";
            throw new IllegalArgumentException($bytes2.toString());
        }
        this$0.requestedMaxBytes = l;
        super.applyPendingLimit();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Snapshot openSnapshot$lambda$0(ResizableImageDiskCache this$0, String $key) {
        if (this$0.closed) {
            return null;
        }
        this$0.applyPendingLimit();
        if (this$0.delegate.getMaxSize() != this$0.requestedMaxBytes) {
            return null;
        }
        DiskCache.Snapshot snapshot = this$0.delegate.openSnapshot($key);
        if (snapshot != null) {
            void var1_1;
            ResizableImageDiskCache resizableImageDiskCache;
            DiskCache.Snapshot it = snapshot;
            int n = this$0.handles;
            this$0.handles = n + 1;
            return new Snapshot(resizableImageDiskCache, (DiskCache.Snapshot)var1_1);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static final Editor openEditor$lambda$0(ResizableImageDiskCache this$0, String $key) {
        if (this$0.closed) {
            return null;
        }
        this$0.applyPendingLimit();
        if (this$0.delegate.getMaxSize() != this$0.requestedMaxBytes) {
            return null;
        }
        DiskCache.Editor editor = this$0.delegate.openEditor($key);
        if (editor != null) {
            void var1_1;
            ResizableImageDiskCache resizableImageDiskCache;
            DiskCache.Editor it = editor;
            int n = this$0.handles;
            this$0.handles = n + 1;
            return new Editor(resizableImageDiskCache, (DiskCache.Editor)var1_1);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean remove$lambda$0(ResizableImageDiskCache this$0, String $key) {
        void var1_1;
        ResizableImageDiskCache resizableImageDiskCache;
        return !this$0.closed && resizableImageDiskCache.delegate.remove((String)var1_1);
    }

    private static final Unit clear$lambda$0(ResizableImageDiskCache this$0) {
        if (!this$0.closed) {
            ResizableImageDiskCache resizableImageDiskCache;
            resizableImageDiskCache.delegate.clear();
        }
        return Unit.INSTANCE;
    }

    private static final Unit shutdown$lambda$0(ResizableImageDiskCache this$0) {
        ResizableImageDiskCache resizableImageDiskCache;
        this$0.closed = true;
        resizableImageDiskCache.delegate.shutdown();
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$finished(ResizableImageDiskCache $this) {
        ResizableImageDiskCache resizableImageDiskCache = $this;
        int n = resizableImageDiskCache.handles;
        resizableImageDiskCache.handles = n + -1;
        if (!(resizableImageDiskCache.handles >= 0)) {
            throw new IllegalStateException("Check failed.");
        }
        resizableImageDiskCache.applyPendingLimit();
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\n\u00a8\u0006\u0012"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache$Editor;", "Lcoil3/disk/DiskCache$Editor;", "editor", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache;Lcoil3/disk/DiskCache$Editor;)V", "done", "", "metadata", "Lokio/Path;", "getMetadata", "()Lokio/Path;", "data", "getData", "commit", "", "abort", "commitAndOpenSnapshot", "Lcoil3/disk/DiskCache$Snapshot;", "KawaiiAnimesKMP:composeApp"})
    private final class Editor
    implements DiskCache.Editor {
        private final DiskCache.Editor editor;
        private boolean done;
        private /* synthetic */ ResizableImageDiskCache this$0;

        /*
         * WARNING - void declaration
         */
        public Editor(ResizableImageDiskCache this$0, DiskCache.Editor editor) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)editor, (String)"editor");
            this.this$0 = var1_1;
            this.editor = var2_2;
        }

        public final Path getMetadata() {
            return this.editor.getMetadata();
        }

        public final Path getData() {
            return this.editor.getData();
        }

        public final void commit() {
            Editor editor = this;
            this.this$0.lock.withLock(() -> Editor.commit$lambda$0(editor, editor.this$0));
        }

        public final void abort() {
            Editor editor = this;
            this.this$0.lock.withLock(() -> Editor.abort$lambda$0(editor, editor.this$0));
        }

        public final DiskCache.Snapshot commitAndOpenSnapshot() {
            Editor editor = this;
            return (DiskCache.Snapshot)this.this$0.lock.withLock(() -> Editor.commitAndOpenSnapshot$lambda$0(editor, editor.this$0));
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit commit$lambda$0(Editor this$0, ResizableImageDiskCache this$1) {
            if (!(!this$0.done)) {
                throw new IllegalStateException("Check failed.");
            }
            this$0.done = true;
            try {
                Editor editor;
                editor.editor.commit();
            }
            catch (Throwable throwable) {
                void var1_2;
                ResizableImageDiskCache.access$finished((ResizableImageDiskCache)var1_2);
                throw throwable;
            }
            ResizableImageDiskCache.access$finished(this$1);
            return Unit.INSTANCE;
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit abort$lambda$0(Editor this$0, ResizableImageDiskCache this$1) {
            if (!this$0.done) {
                this$0.done = true;
                try {
                    Editor editor;
                    editor.editor.abort();
                }
                catch (Throwable throwable) {
                    void var1_2;
                    ResizableImageDiskCache.access$finished((ResizableImageDiskCache)var1_2);
                    throw throwable;
                }
                ResizableImageDiskCache.access$finished(this$1);
            }
            return Unit.INSTANCE;
        }

        /*
         * WARNING - void declaration
         */
        private static final Snapshot commitAndOpenSnapshot$lambda$0(Editor this$0, ResizableImageDiskCache this$1) {
            void var1_2;
            if (!(!this$0.done)) {
                throw new IllegalStateException("Check failed.");
            }
            this$0.done = true;
            try {
                this$0 = this$0.editor.commitAndOpenSnapshot();
            }
            catch (Exception e) {
                ResizableImageDiskCache.access$finished(this$1);
                throw e;
            }
            Editor next = e;
            if (next != null) {
                Editor editor;
                return new Snapshot(this$1, (DiskCache.Snapshot)editor);
            }
            ResizableImageDiskCache.access$finished((ResizableImageDiskCache)var1_2);
            return null;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\n\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache$Snapshot;", "Lcoil3/disk/DiskCache$Snapshot;", "snapshot", "<init>", "(Lcom/darkdeveloper/kawaiianimes/data/cache/ResizableImageDiskCache;Lcoil3/disk/DiskCache$Snapshot;)V", "done", "", "metadata", "Lokio/Path;", "getMetadata", "()Lokio/Path;", "data", "getData", "close", "", "closeAndOpenEditor", "Lcoil3/disk/DiskCache$Editor;", "KawaiiAnimesKMP:composeApp"})
    private final class Snapshot
    implements DiskCache.Snapshot {
        private final DiskCache.Snapshot snapshot;
        private boolean done;
        private /* synthetic */ ResizableImageDiskCache this$0;

        /*
         * WARNING - void declaration
         */
        public Snapshot(ResizableImageDiskCache this$0, DiskCache.Snapshot snapshot) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)snapshot, (String)"snapshot");
            this.this$0 = var1_1;
            this.snapshot = var2_2;
        }

        public final Path getMetadata() {
            return this.snapshot.getMetadata();
        }

        public final Path getData() {
            return this.snapshot.getData();
        }

        public final void close() {
            Snapshot snapshot = this;
            this.this$0.lock.withLock(() -> Snapshot.close$lambda$0(snapshot, snapshot.this$0));
        }

        public final DiskCache.Editor closeAndOpenEditor() {
            Snapshot snapshot = this;
            return (DiskCache.Editor)this.this$0.lock.withLock(() -> Snapshot.closeAndOpenEditor$lambda$0(snapshot, snapshot.this$0));
        }

        /*
         * WARNING - void declaration
         */
        private static final Unit close$lambda$0(Snapshot this$0, ResizableImageDiskCache this$1) {
            if (!this$0.done) {
                this$0.done = true;
                try {
                    Snapshot snapshot;
                    snapshot.snapshot.close();
                }
                catch (Throwable throwable) {
                    void var1_2;
                    ResizableImageDiskCache.access$finished((ResizableImageDiskCache)var1_2);
                    throw throwable;
                }
                ResizableImageDiskCache.access$finished(this$1);
            }
            return Unit.INSTANCE;
        }

        /*
         * WARNING - void declaration
         */
        private static final Editor closeAndOpenEditor$lambda$0(Snapshot this$0, ResizableImageDiskCache this$1) {
            void var1_2;
            if (!(!this$0.done)) {
                throw new IllegalStateException("Check failed.");
            }
            this$0.done = true;
            try {
                this$0 = this$0.snapshot.closeAndOpenEditor();
            }
            catch (Exception e) {
                ResizableImageDiskCache.access$finished(this$1);
                throw e;
            }
            Snapshot next = e;
            if (next != null) {
                Snapshot snapshot;
                return new Editor(this$1, (DiskCache.Editor)snapshot);
            }
            ResizableImageDiskCache.access$finished((ResizableImageDiskCache)var1_2);
            return null;
        }
    }
}

